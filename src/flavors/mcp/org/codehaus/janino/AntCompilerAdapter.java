package org.codehaus.janino;

import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import org.apache.tools.ant.taskdefs.compilers.DefaultCompilerAdapter;
import org.apache.tools.ant.types.Path;
import org.codehaus.commons.compiler.CompileException;
import org.codehaus.commons.nullanalysis.Nullable;

public class AntCompilerAdapter extends DefaultCompilerAdapter {
   public boolean execute() {
      File[] var1 = this.compileList;
      File var2 = this.destDir;
      File[] var3 = pathToFiles(this.compileSourcepath != null ? this.compileSourcepath : this.src);
      File[] var4 = pathToFiles(this.compileClasspath, new File[]{new File(".")});
      File[] var5 = pathToFiles(this.extdirs);
      File[] var6 = pathToFiles(this.bootclasspath);
      Charset var7 = Charset.forName(this.encoding);
      boolean var8 = this.verbose;
      boolean var9;
      boolean var10;
      boolean var11;
      if (!this.debug) {
         var9 = false;
         var10 = false;
         var11 = false;
      } else {
         String var12 = this.attributes.getDebugLevel();
         if (var12 == null) {
            var9 = true;
            var10 = true;
            var11 = false;
         } else {
            var9 = var12.contains("source");
            var10 = var12.contains("lines");
            var11 = var12.contains("vars");
         }
      }

      try {
         Compiler var15 = new Compiler();
         var15.setSourcePath(var3);
         var15.setClassPath(var4);
         var15.setExtensionDirectories(var5);
         var15.setBootClassPath(var6);
         var15.setDestinationDirectory(var2, false);
         var15.setEncoding(var7);
         var15.setVerbose(var8);
         var15.setDebugSource(var9);
         var15.setDebugLines(var10);
         var15.setDebugVars(var11);
         var15.compile(var1);
         return true;
      } catch (CompileException var13) {
         System.out.println(var13.getMessage());
         return false;
      } catch (IOException var14) {
         System.out.println(var14.getMessage());
         return false;
      }
   }

   private static File[] pathToFiles(@Nullable Path var0) {
      if (var0 == null) {
         return new File[0];
      }

      String[] var1 = var0.list();
      File[] var2 = new File[var1.length];

      for (int var3 = 0; var3 < var1.length; var3++) {
         var2[var3] = new File(var1[var3]);
      }

      return var2;
   }

   private static File[] pathToFiles(@Nullable Path var0, File[] var1) {
      if (var0 == null) {
         return var1;
      }

      File[] var2 = pathToFiles(var0);
      assert var2 != null;
      return var2;
   }
}
