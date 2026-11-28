package org.objectweb.asm.xml;

import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;
import javax.xml.transform.Source;
import javax.xml.transform.Templates;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.sax.SAXResult;
import javax.xml.transform.sax.SAXTransformerFactory;
import javax.xml.transform.sax.TransformerHandler;
import javax.xml.transform.stream.StreamSource;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import org.xml.sax.ext.LexicalHandler;
import org.xml.sax.helpers.AttributesImpl;
import org.xml.sax.helpers.DefaultHandler;
import org.xml.sax.helpers.XMLReaderFactory;

public class Processor {
   public static final int BYTECODE = 1;
   public static final int MULTI_XML = 2;
   public static final int SINGLE_XML = 3;
   private static final String SINGLE_XML_NAME = "classes.xml";
   private final int inRepresentation;
   private final int outRepresentation;
   private final InputStream input;
   private final OutputStream output;
   private final Source xslt;
   private int n = 0;

   public Processor(int var1, int var2, InputStream var3, OutputStream var4, Source var5) {
      this.inRepresentation = var1;
      this.outRepresentation = var2;
      this.input = var3;
      this.output = var4;
      this.xslt = var5;
   }

   public int process() throws TransformerException, IOException, SAXException {
      ZipInputStream var1 = new ZipInputStream(this.input);
      ZipOutputStream var2 = new ZipOutputStream(this.output);
      OutputStreamWriter var3 = new OutputStreamWriter(var2);
      Thread.currentThread().setContextClassLoader(this.getClass().getClassLoader());
      TransformerFactory var4 = TransformerFactory.newInstance();
      if (var4.getFeature("http://javax.xml.transform.sax.SAXSource/feature") && var4.getFeature("http://javax.xml.transform.sax.SAXResult/feature")) {
         SAXTransformerFactory var5 = (SAXTransformerFactory)var4;
         Templates var6 = null;
         if (this.xslt != null) {
            var6 = var5.newTemplates(this.xslt);
         }

         Processor.EntryElement var7 = this.getEntryElement(var2);
         DefaultHandler var8 = null;
         switch (this.outRepresentation) {
            case 1:
               var8 = new Processor.OutputSlicingHandler(new Processor.ASMContentHandlerFactory(var2), var7, false);
               break;
            case 2:
               var8 = new Processor.OutputSlicingHandler(new Processor.SAXWriterFactory(var3, true), var7, true);
               break;
            case 3:
               ZipEntry var9 = new ZipEntry("classes.xml");
               var2.putNextEntry(var9);
               var8 = new Processor.SAXWriter(var3, false);
         }

         DefaultHandler var14;
         if (var6 == null) {
            var14 = var8;
         } else {
            var14 = new Processor.InputSlicingHandler("class", var8, new Processor.TransformerHandlerFactory(var5, var6, var8));
         }

         Processor.SubdocumentHandlerFactory var10 = new Processor.SubdocumentHandlerFactory(var14);
         if (var14 != null && this.inRepresentation != 3) {
            var14.startDocument();
            var14.startElement("", "classes", "classes", new AttributesImpl());
         }

         int var11;
         ZipEntry var12;
         for (var11 = 0; (var12 = var1.getNextEntry()) != null; var11++) {
            this.update(var12.getName(), this.n++);
            if (this.isClassEntry(var12)) {
               this.processEntry(var1, var12, var10);
            } else {
               OutputStream var13 = var7.openEntry(this.getName(var12));
               this.copyEntry(var1, var13);
               var7.closeEntry();
            }
         }

         if (var14 != null && this.inRepresentation != 3) {
            var14.endElement("", "classes", "classes");
            var14.endDocument();
         }

         if (this.outRepresentation == 3) {
            var2.closeEntry();
         }

         var2.flush();
         var2.close();
         return var11;
      } else {
         return 0;
      }
   }

   private void copyEntry(InputStream var1, OutputStream var2) throws IOException {
      if (this.outRepresentation != 3) {
         byte[] var3 = new byte[2048];

         int var4;
         while ((var4 = var1.read(var3)) != -1) {
            var2.write(var3, 0, var4);
         }
      }
   }

   private boolean isClassEntry(ZipEntry var1) {
      String var2 = var1.getName();
      return this.inRepresentation == 3 && var2.equals("classes.xml") || var2.endsWith(".class") || var2.endsWith(".class.xml");
   }

   private void processEntry(ZipInputStream var1, ZipEntry var2, Processor.ContentHandlerFactory var3) {
      ContentHandler var4 = var3.createContentHandler();

      try {
         boolean var5 = this.inRepresentation == 3;
         if (this.inRepresentation == 1) {
            ClassReader var6 = new ClassReader(readEntry(var1, var2));
            var6.accept(new SAXClassAdapter(var4, var5), 0);
         } else {
            XMLReader var8 = XMLReaderFactory.createXMLReader();
            var8.setContentHandler(var4);
            var8.parse(new InputSource(var5 ? new Processor.ProtectedInputStream(var1) : new ByteArrayInputStream(readEntry(var1, var2))));
         }
      } catch (Exception var7) {
         this.update(var2.getName(), 0);
         this.update(var7, 0);
      }
   }

   private Processor.EntryElement getEntryElement(ZipOutputStream var1) {
      return this.outRepresentation == 3 ? new Processor.SingleDocElement(var1) : new Processor.ZipEntryElement(var1);
   }

   private String getName(ZipEntry var1) {
      String var2 = var1.getName();
      if (this.isClassEntry(var1)) {
         if (this.inRepresentation != 1 && this.outRepresentation == 1) {
            var2 = var2.substring(0, var2.length() - 4);
         } else if (this.inRepresentation == 1 && this.outRepresentation != 1) {
            var2 = var2 + ".xml";
         }
      }

      return var2;
   }

   private static byte[] readEntry(InputStream var0, ZipEntry var1) throws IOException {
      long var2 = var1.getSize();
      if (var2 > -1L) {
         byte[] var7 = new byte[(int)var2];
         int var8 = 0;

         int var9;
         while ((var9 = var0.read(var7, var8, var7.length - var8)) > 0) {
            var8 += var9;
         }

         return var7;
      } else {
         ByteArrayOutputStream var4 = new ByteArrayOutputStream();
         byte[] var5 = new byte[4096];

         int var6;
         while ((var6 = var0.read(var5)) != -1) {
            var4.write(var5, 0, var6);
         }

         return var4.toByteArray();
      }
   }

   protected void update(Object var1, int var2) {
      if (var1 instanceof Throwable) {
         ((Throwable)var1).printStackTrace();
      } else if (var2 % 100 == 0) {
         System.err.println(var2 + " " + var1);
      }
   }

   public static void main(String[] var0) throws Exception {
      if (var0.length < 2) {
         showUsage();
      } else {
         int var1 = getRepresentation(var0[0]);
         int var2 = getRepresentation(var0[1]);
         InputStream var3 = System.in;
         BufferedOutputStream var4 = new BufferedOutputStream(System.out);
         StreamSource var5 = null;

         for (int var6 = 2; var6 < var0.length; var6++) {
            if ("-in".equals(var0[var6])) {
               var3 = new FileInputStream(var0[++var6]);
            } else if ("-out".equals(var0[var6])) {
               var4 = new BufferedOutputStream(new FileOutputStream(var0[++var6]));
            } else {
               if (!"-xslt".equals(var0[var6])) {
                  showUsage();
                  return;
               }

               var5 = new StreamSource(new FileInputStream(var0[++var6]));
            }
         }

         if (var1 != 0 && var2 != 0) {
            Processor var13 = new Processor(var1, var2, var3, var4, var5);
            long var7 = System.currentTimeMillis();
            int var9 = var13.process();
            long var10 = System.currentTimeMillis();
            System.err.println(var9);
            System.err.println(var10 - var7 + "ms  " + 1000.0F * var9 / (float)(var10 - var7) + " resources/sec");
         } else {
            showUsage();
         }
      }
   }

   private static int getRepresentation(String var0) {
      if ("code".equals(var0)) {
         return 1;
      } else if ("xml".equals(var0)) {
         return 2;
      } else {
         return "singlexml".equals(var0) ? 3 : 0;
      }
   }

   private static void showUsage() {
      System.err.println("Usage: Main <in format> <out format> [-in <input jar>] [-out <output jar>] [-xslt <xslt fiel>]");
      System.err.println("  when -in or -out is omitted sysin and sysout would be used");
      System.err.println("  <in format> and <out format> - code | xml | singlexml");
   }

   private static final class ASMContentHandlerFactory implements Processor.ContentHandlerFactory {
      final OutputStream os;

      ASMContentHandlerFactory(OutputStream var1) {
         this.os = var1;
      }

      @Override
      public final ContentHandler createContentHandler() {
         final ClassWriter var1 = new ClassWriter(1);
         return new ASMContentHandler(var1) {
            @Override
            public void endDocument() throws SAXException {
               try {
                  ASMContentHandlerFactory.this.os.write(var1.toByteArray());
               } catch (IOException var2) {
                  throw new SAXException(var2);
               }
            }
         };
      }
   }

   private interface ContentHandlerFactory {
      ContentHandler createContentHandler();
   }

   private interface EntryElement {
      OutputStream openEntry(String var1) throws IOException;

      void closeEntry() throws IOException;
   }

   private static final class InputSlicingHandler extends DefaultHandler {
      private String subdocumentRoot;
      private final ContentHandler rootHandler;
      private Processor.ContentHandlerFactory subdocumentHandlerFactory;
      private boolean subdocument = false;
      private ContentHandler subdocumentHandler;

      InputSlicingHandler(String var1, ContentHandler var2, Processor.ContentHandlerFactory var3) {
         this.subdocumentRoot = var1;
         this.rootHandler = var2;
         this.subdocumentHandlerFactory = var3;
      }

      @Override
      public final void startElement(String var1, String var2, String var3, Attributes var4) throws SAXException {
         if (this.subdocument) {
            this.subdocumentHandler.startElement(var1, var2, var3, var4);
         } else if (var2.equals(this.subdocumentRoot)) {
            this.subdocumentHandler = this.subdocumentHandlerFactory.createContentHandler();
            this.subdocumentHandler.startDocument();
            this.subdocumentHandler.startElement(var1, var2, var3, var4);
            this.subdocument = true;
         } else if (this.rootHandler != null) {
            this.rootHandler.startElement(var1, var2, var3, var4);
         }
      }

      @Override
      public final void endElement(String var1, String var2, String var3) throws SAXException {
         if (this.subdocument) {
            this.subdocumentHandler.endElement(var1, var2, var3);
            if (var2.equals(this.subdocumentRoot)) {
               this.subdocumentHandler.endDocument();
               this.subdocument = false;
            }
         } else if (this.rootHandler != null) {
            this.rootHandler.endElement(var1, var2, var3);
         }
      }

      @Override
      public final void startDocument() throws SAXException {
         if (this.rootHandler != null) {
            this.rootHandler.startDocument();
         }
      }

      @Override
      public final void endDocument() throws SAXException {
         if (this.rootHandler != null) {
            this.rootHandler.endDocument();
         }
      }

      @Override
      public final void characters(char[] var1, int var2, int var3) throws SAXException {
         if (this.subdocument) {
            this.subdocumentHandler.characters(var1, var2, var3);
         } else if (this.rootHandler != null) {
            this.rootHandler.characters(var1, var2, var3);
         }
      }
   }

   private static final class OutputSlicingHandler extends DefaultHandler {
      private final String subdocumentRoot;
      private Processor.ContentHandlerFactory subdocumentHandlerFactory;
      private final Processor.EntryElement entryElement;
      private boolean isXml;
      private boolean subdocument = false;
      private ContentHandler subdocumentHandler;

      OutputSlicingHandler(Processor.ContentHandlerFactory var1, Processor.EntryElement var2, boolean var3) {
         this.subdocumentRoot = "class";
         this.subdocumentHandlerFactory = var1;
         this.entryElement = var2;
         this.isXml = var3;
      }

      @Override
      public final void startElement(String var1, String var2, String var3, Attributes var4) throws SAXException {
         if (this.subdocument) {
            this.subdocumentHandler.startElement(var1, var2, var3, var4);
         } else if (var2.equals(this.subdocumentRoot)) {
            String var5 = var4.getValue("name");
            if (var5 == null || var5.length() == 0) {
               throw new SAXException("Class element without name attribute.");
            }

            try {
               this.entryElement.openEntry(this.isXml ? var5 + ".class.xml" : var5 + ".class");
            } catch (IOException var7) {
               throw new SAXException(var7.toString(), var7);
            }

            this.subdocumentHandler = this.subdocumentHandlerFactory.createContentHandler();
            this.subdocumentHandler.startDocument();
            this.subdocumentHandler.startElement(var1, var2, var3, var4);
            this.subdocument = true;
         }
      }

      @Override
      public final void endElement(String var1, String var2, String var3) throws SAXException {
         if (this.subdocument) {
            this.subdocumentHandler.endElement(var1, var2, var3);
            if (var2.equals(this.subdocumentRoot)) {
               this.subdocumentHandler.endDocument();
               this.subdocument = false;

               try {
                  this.entryElement.closeEntry();
               } catch (IOException var5) {
                  throw new SAXException(var5.toString(), var5);
               }
            }
         }
      }

      @Override
      public final void startDocument() throws SAXException {
      }

      @Override
      public final void endDocument() throws SAXException {
      }

      @Override
      public final void characters(char[] var1, int var2, int var3) throws SAXException {
         if (this.subdocument) {
            this.subdocumentHandler.characters(var1, var2, var3);
         }
      }
   }

   private static final class ProtectedInputStream extends InputStream {
      private final InputStream is;

      ProtectedInputStream(InputStream var1) {
         this.is = var1;
      }

      @Override
      public final void close() throws IOException {
      }

      @Override
      public final int read() throws IOException {
         return this.is.read();
      }

      @Override
      public final int read(byte[] var1, int var2, int var3) throws IOException {
         return this.is.read(var1, var2, var3);
      }

      @Override
      public final int available() throws IOException {
         return this.is.available();
      }
   }

   private static final class SAXWriter extends DefaultHandler implements LexicalHandler {
      private static final char[] OFF = "                                                                                                        "
         .toCharArray();
      private Writer w;
      private final boolean optimizeEmptyElements;
      private boolean openElement = false;
      private int ident = 0;

      SAXWriter(Writer var1, boolean var2) {
         this.w = var1;
         this.optimizeEmptyElements = var2;
      }

      @Override
      public final void startElement(String var1, String var2, String var3, Attributes var4) throws SAXException {
         try {
            this.closeElement();
            this.writeIdent();
            this.w.write('<' + var3);
            if (var4 != null && var4.getLength() > 0) {
               this.writeAttributes(var4);
            }

            if (this.optimizeEmptyElements) {
               this.openElement = true;
            } else {
               this.w.write(">\n");
            }

            this.ident += 2;
         } catch (IOException var6) {
            throw new SAXException(var6);
         }
      }

      @Override
      public final void endElement(String var1, String var2, String var3) throws SAXException {
         this.ident -= 2;

         try {
            if (this.openElement) {
               this.w.write("/>\n");
               this.openElement = false;
            } else {
               this.writeIdent();
               this.w.write("</" + var3 + ">\n");
            }
         } catch (IOException var5) {
            throw new SAXException(var5);
         }
      }

      @Override
      public final void endDocument() throws SAXException {
         try {
            this.w.flush();
         } catch (IOException var2) {
            throw new SAXException(var2);
         }
      }

      @Override
      public final void comment(char[] var1, int var2, int var3) throws SAXException {
         try {
            this.closeElement();
            this.writeIdent();
            this.w.write("<!-- ");
            this.w.write(var1, var2, var3);
            this.w.write(" -->\n");
         } catch (IOException var5) {
            throw new SAXException(var5);
         }
      }

      @Override
      public final void startDTD(String var1, String var2, String var3) throws SAXException {
      }

      @Override
      public final void endDTD() throws SAXException {
      }

      @Override
      public final void startEntity(String var1) throws SAXException {
      }

      @Override
      public final void endEntity(String var1) throws SAXException {
      }

      @Override
      public final void startCDATA() throws SAXException {
      }

      @Override
      public final void endCDATA() throws SAXException {
      }

      private final void writeAttributes(Attributes var1) throws IOException {
         StringBuffer var2 = new StringBuffer();
         int var3 = var1.getLength();

         for (int var4 = 0; var4 < var3; var4++) {
            var2.append(' ').append(var1.getLocalName(var4)).append("=\"").append(esc(var1.getValue(var4))).append('"');
         }

         this.w.write(var2.toString());
      }

      private static final String esc(String var0) {
         StringBuffer var1 = new StringBuffer(var0.length());

         for (int var2 = 0; var2 < var0.length(); var2++) {
            char var3 = var0.charAt(var2);
            switch (var3) {
               case '"':
                  var1.append("&quot;");
                  break;
               case '&':
                  var1.append("&amp;");
                  break;
               case '<':
                  var1.append("&lt;");
                  break;
               case '>':
                  var1.append("&gt;");
                  break;
               default:
                  if (var3 > 127) {
                     var1.append("&#").append(Integer.toString(var3)).append(';');
                  } else {
                     var1.append(var3);
                  }
            }
         }

         return var1.toString();
      }

      private final void writeIdent() throws IOException {
         int var1 = this.ident;

         while (var1 > 0) {
            if (var1 > OFF.length) {
               this.w.write(OFF);
               var1 -= OFF.length;
            } else {
               this.w.write(OFF, 0, var1);
               var1 = 0;
            }
         }
      }

      private final void closeElement() throws IOException {
         if (this.openElement) {
            this.w.write(">\n");
         }

         this.openElement = false;
      }
   }

   private static final class SAXWriterFactory implements Processor.ContentHandlerFactory {
      private final Writer w;
      private final boolean optimizeEmptyElements;

      SAXWriterFactory(Writer var1, boolean var2) {
         this.w = var1;
         this.optimizeEmptyElements = var2;
      }

      @Override
      public final ContentHandler createContentHandler() {
         return new Processor.SAXWriter(this.w, this.optimizeEmptyElements);
      }
   }

   private static final class SingleDocElement implements Processor.EntryElement {
      private final OutputStream os;

      SingleDocElement(OutputStream var1) {
         this.os = var1;
      }

      @Override
      public OutputStream openEntry(String var1) throws IOException {
         return this.os;
      }

      @Override
      public void closeEntry() throws IOException {
         this.os.flush();
      }
   }

   private static final class SubdocumentHandlerFactory implements Processor.ContentHandlerFactory {
      private final ContentHandler subdocumentHandler;

      SubdocumentHandlerFactory(ContentHandler var1) {
         this.subdocumentHandler = var1;
      }

      @Override
      public final ContentHandler createContentHandler() {
         return this.subdocumentHandler;
      }
   }

   private static final class TransformerHandlerFactory implements Processor.ContentHandlerFactory {
      private SAXTransformerFactory saxtf;
      private final Templates templates;
      private ContentHandler outputHandler;

      TransformerHandlerFactory(SAXTransformerFactory var1, Templates var2, ContentHandler var3) {
         this.saxtf = var1;
         this.templates = var2;
         this.outputHandler = var3;
      }

      @Override
      public final ContentHandler createContentHandler() {
         try {
            TransformerHandler var1 = this.saxtf.newTransformerHandler(this.templates);
            var1.setResult(new SAXResult(this.outputHandler));
            return var1;
         } catch (TransformerConfigurationException var2) {
            throw new RuntimeException(var2.toString());
         }
      }
   }

   private static final class ZipEntryElement implements Processor.EntryElement {
      private ZipOutputStream zos;

      ZipEntryElement(ZipOutputStream var1) {
         this.zos = var1;
      }

      @Override
      public OutputStream openEntry(String var1) throws IOException {
         ZipEntry var2 = new ZipEntry(var1);
         this.zos.putNextEntry(var2);
         return this.zos;
      }

      @Override
      public void closeEntry() throws IOException {
         this.zos.flush();
         this.zos.closeEntry();
      }
   }
}
