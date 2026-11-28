package org.codehaus.commons.compiler.samples;

import java.io.File;
import java.nio.charset.Charset;
import org.codehaus.commons.compiler.CompilerFactoryFactory;
import org.codehaus.commons.compiler.ICompiler;
import org.codehaus.commons.compiler.util.StringUtil;

public final class CompilerDemo {
   private static final String USAGE = "A drop-in replacement for the JAVAC compiler, see the documentation for JAVAC.Usage:%n%n  java "
      + CompilerDemo.class.getName()
      + " [ <option> ] ... <source-file> ...%n%nSupported <option>s are:%n  -d <output-dir>           Where to save class files%n  -sourcepath <dirlist>     Where to look for other source files%n  -classpath <dirlist>      Where to look for other class files%n  -extdirs <dirlist>        Where to look for other class files%n  -bootclasspath <dirlist>  Where to look for other class files%n  -encoding <encoding>      Encoding of source files, e.g. \"UTF-8\" or \"ISO-8859-1\"%n  -verbose%n  -g                        Generate all debugging info%n  -g:none                   Generate no debugging info (the default)%n  -g:{source,lines,vars}    Generate only some debugging info%n  -rebuild                  Compile all source files, even if the class files%n                            seem up-to-date%n  -help%n%nThe default encoding in this environment is \""
      + Charset.defaultCharset()
      + "\".%n";

   private CompilerDemo() {
   }

   public static void main(String[] var0) throws Exception {
      File var1 = ICompiler.NO_DESTINATION_DIRECTORY;
      File[] var2 = new File[0];
      File[] var3 = new File[]{new File(".")};
      File[] var4 = new File[0];
      File[] var5 = null;
      Charset var6 = Charset.defaultCharset();
      boolean var7 = false;
      boolean var8 = true;
      boolean var9 = true;
      boolean var10 = false;
      boolean var11 = false;

      int var12;
      for (var12 = 0; var12 < var0.length; var12++) {
         String var13 = var0[var12];
         if (var13.charAt(0) != '-') {
            break;
         }

         if ("-d".equals(var13)) {
            var1 = new File(var0[++var12]);
         } else if ("-sourcepath".equals(var13)) {
            var2 = StringUtil.parsePath(var0[++var12]);
         } else if ("-classpath".equals(var13)) {
            var3 = StringUtil.parsePath(var0[++var12]);
         } else if ("-extdirs".equals(var13)) {
            var4 = StringUtil.parsePath(var0[++var12]);
         } else if ("-bootclasspath".equals(var13)) {
            var5 = StringUtil.parsePath(var0[++var12]);
         } else if ("-encoding".equals(var13)) {
            var6 = Charset.forName(var0[++var12]);
         } else if ("-verbose".equals(var13)) {
            var7 = true;
         } else if ("-g".equals(var13)) {
            var8 = true;
            var9 = true;
            var10 = true;
         } else if (var13.startsWith("-g:")) {
            if (var13.indexOf("none") != -1) {
               var10 = false;
               var9 = false;
               var8 = false;
            }

            if (var13.indexOf("source") != -1) {
               var8 = true;
            }

            if (var13.indexOf("lines") != -1) {
               var9 = true;
            }

            if (var13.indexOf("vars") != -1) {
               var10 = true;
            }
         } else if ("-rebuild".equals(var13)) {
            var11 = true;
         } else if ("-help".equals(var13)) {
            System.out.printf(USAGE, (Object[])null);
            System.exit(1);
         } else {
            System.err.println("Unrecognized command line option \"" + var13 + "\"; try \"-help\".");
            System.exit(1);
         }
      }

      if (var12 == var0.length) {
         System.err.println("No source files given on command line; try \"-help\".");
         System.exit(1);
      }

      File[] var17 = new File[var0.length - var12];

      for (int var14 = var12; var14 < var0.length; var14++) {
         var17[var14 - var12] = new File(var0[var14]);
      }

      ICompiler var18 = CompilerFactoryFactory.getDefaultCompilerFactory(CompilerDemo.class.getClassLoader()).newCompiler();
      var18.setSourcePath(var2);
      var18.setClassPath(var3);
      var18.setExtensionDirectories(var4);
      if (var5 != null) {
         var18.setBootClassPath(var5);
      }

      var18.setDestinationDirectory(var1, var11);
      var18.setEncoding(var6);
      var18.setVerbose(var7);
      var18.setDebugSource(var8);
      var18.setDebugLines(var9);
      var18.setDebugVars(var10);

      try {
         var18.compile(var17);
      } catch (Exception var16) {
         if (var7) {
            var16.printStackTrace();
         } else {
            System.err.println(var16.toString());
         }

         System.exit(1);
      }
   }
}
