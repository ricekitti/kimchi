package org.codehaus.janino.util;

import java.io.FilterWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.codehaus.commons.nullanalysis.Nullable;

public class AutoIndentWriter extends FilterWriter {
   public static final char TABULATOR = '\uffff';
   public static final char CLEAR_TABULATORS = '\ufffe';
   public static final char INDENT = '�';
   public static final char UNINDENT = '￼';
   private final StringBuilder lineBuffer = new StringBuilder();
   private int indentation;
   @Nullable
   private List<StringBuilder> tabulatorBuffer;
   private int tabulatorIndentation;

   public AutoIndentWriter(Writer var1) {
      super(var1);
   }

   @Override
   public void write(@Nullable char[] var1, int var2, int var3) throws IOException {
      assert var1 != null;

      while (var3 > 0) {
         this.write(var1[var2++]);
         var3--;
      }
   }

   @Override
   public void write(@Nullable String var1, int var2, int var3) throws IOException {
      assert var1 != null;

      while (var3 > 0) {
         this.write(var1.charAt(var2++));
         var3--;
      }
   }

   @Override
   public void write(int var1) throws IOException {
      if (var1 == 10) {
         this.lineBuffer.append('\n');
         this.line(this.lineBuffer.toString());
         this.lineBuffer.setLength(0);
      } else if (this.lineBuffer.length() > 0 && this.lineBuffer.charAt(this.lineBuffer.length() - 1) == '\r') {
         this.line(this.lineBuffer.toString());
         this.lineBuffer.setCharAt(0, (char)var1);
         this.lineBuffer.setLength(1);
      } else {
         this.lineBuffer.append((char)var1);
      }
   }

   private void line(String var1) throws IOException {
      if (this.tabulatorBuffer != null) {
         this.tabulatorBuffer.add(new StringBuilder(var1.length()).append(var1));
         if (var1.charAt(0) == '�') {
            this.indentation++;
            var1 = var1.substring(1);
         }

         if (var1.charAt(0) == '￼' && --this.indentation < this.tabulatorIndentation) {
            this.flushTabulatorBuffer();
         }
      } else if (var1.indexOf(65535) != -1) {
         if (var1.charAt(0) == '�') {
            this.indentation++;
            var1 = var1.substring(1);
         }

         if (var1.charAt(0) == '￼') {
            this.indentation--;
            var1 = var1.substring(1);
         }

         this.tabulatorBuffer = new ArrayList<>();
         this.tabulatorBuffer.add(new StringBuilder(var1.length()).append(var1));
         this.tabulatorIndentation = this.indentation;
      } else {
         if (var1.charAt(0) == '\ufffe') {
            var1 = var1.substring(1);
         }

         if (var1.charAt(0) == '�') {
            this.indentation++;
            var1 = var1.substring(1);
         }

         if (var1.charAt(0) == '￼') {
            this.indentation--;
            var1 = var1.substring(1);
         }

         if ("\r\n".indexOf(var1.charAt(0)) == -1) {
            for (int var2 = 0; var2 < this.indentation; var2++) {
               this.out.write("    ");
            }
         }

         this.out.write(var1);
      }
   }

   private void flushTabulatorBuffer() throws IOException {
      ArrayList var1 = new ArrayList();
      var1.add(new ArrayList());
      List var2 = this.tabulatorBuffer;
      assert var2 != null;

      for (StringBuilder var4 : var2) {
         int var5 = 0;
         if (var4.charAt(0) == '�') {
            var1.add(new ArrayList());
            var5++;
         }

         if (var4.charAt(var5) == '￼') {
            resolveTabs((List<StringBuilder>)var1.remove(var1.size() - 1));
            var5++;
         }

         if (var4.charAt(var5) == '\ufffe') {
            List var6 = (List)var1.get(var1.size() - 1);
            resolveTabs(var6);
            var6.clear();
            var4.deleteCharAt(var5);
         }

         for (int var13 = 0; var13 < var4.length(); var13++) {
            if (var4.charAt(var13) == '\uffff') {
               ((List)var1.get(var1.size() - 1)).add(var4);
            }
         }
      }

      for (List var10 : var1) {
         resolveTabs(var10);
      }

      int var9 = this.tabulatorIndentation;

      for (StringBuilder var12 : var2) {
         String var14 = var12.toString();
         if (var14.charAt(0) == '�') {
            var9++;
            var14 = var14.substring(1);
         }

         if (var14.charAt(0) == '￼') {
            var9--;
            var14 = var14.substring(1);
         }

         if ("\r\n".indexOf(var14.charAt(0)) == -1) {
            for (int var7 = 0; var7 < var9; var7++) {
               this.out.write("    ");
            }
         }

         this.out.write(var14.toString());
      }

      this.tabulatorBuffer = null;
   }

   private static void resolveTabs(List<StringBuilder> var0) {
      ArrayList var1 = new ArrayList();

      for (StringBuilder var3 : var0) {
         int var4 = 0;
         if (var3.charAt(var4) == '�') {
            var4++;
         }

         if (var3.charAt(var4) == '￼') {
            var4++;
         }

         int var5 = 0;

         for (int var6 = var4; var6 < var3.length(); var6++) {
            if (var3.charAt(var6) == '\uffff') {
               int var7 = var6 - var4;
               var4 = var6;
               if (var5 >= var1.size()) {
                  var1.add(var7);
               } else if (var7 > (Integer)var1.get(var5)) {
                  var1.set(var5, var7);
               }

               var5++;
            }
         }
      }

      for (StringBuilder var10 : var0) {
         int var11 = 0;
         int var12 = 0;
         if (var10.charAt(var12) == '�') {
            var12++;
         }

         if (var10.charAt(var12) == '￼') {
            var12++;
         }

         for (int var13 = var12; var13 < var10.length(); var13++) {
            if (var10.charAt(var13) == '\uffff') {
               int var14 = var13 - var12;
               int var8 = (Integer)var1.get(var11++) - var14;
               var10.replace(var13, var13 + 1, spaces(var8));
               var13 += var8 - 1;
               var12 = var13;
            }
         }
      }
   }

   private static String spaces(int var0) {
      if (var0 < 30) {
         return "                              ".substring(0, var0);
      }

      char[] var1 = new char[var0];
      Arrays.fill(var1, ' ');
      return String.valueOf(var1);
   }

   @Override
   public void close() throws IOException {
      if (this.lineBuffer.length() > 0) {
         this.line(this.lineBuffer.toString());
         this.lineBuffer.setLength(0);
      }

      if (this.tabulatorBuffer != null) {
         this.flushTabulatorBuffer();
      }

      this.out.close();
   }

   @Override
   public void flush() throws IOException {
      if (this.lineBuffer.length() > 0) {
         this.line(this.lineBuffer.toString());
         this.lineBuffer.setLength(0);
      }

      if (this.tabulatorBuffer != null) {
         this.flushTabulatorBuffer();
      }

      this.out.flush();
   }
}
