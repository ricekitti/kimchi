package org.codehaus.commons.compiler;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.StringReader;

public abstract class MultiCookable extends Cookable implements IMultiCookable {
   @Override
   public final void cook(InputStream... var1) throws CompileException, IOException {
      this.cook(new String[var1.length], var1);
   }

   @Override
   public final void cook(String[] var1) throws CompileException {
      this.cook(new String[var1.length], var1);
   }

   @Override
   public final void cook(String[] var1, InputStream[] var2) throws CompileException, IOException {
      this.cook(var1, var2, new String[var1.length]);
   }

   @Override
   public final void cook(InputStream[] var1, String[] var2) throws CompileException, IOException {
      this.cook(new String[var1.length], var1, var2);
   }

   @Override
   public final void cook(String[] var1, InputStream[] var2, String[] var3) throws CompileException, IOException {
      int var4 = var1.length;
      Reader[] var5 = new Reader[var4];

      for (int var6 = 0; var6 < var4; var6++) {
         var5[var6] = var3[var6] == null ? new InputStreamReader(var2[var6]) : new InputStreamReader(var2[var6], var3[var6]);
      }

      this.cook(var1, var5);
   }

   @Override
   public final void cook(String[] var1, String[] var2) throws CompileException {
      int var3 = var1.length;
      Reader[] var4 = new Reader[var3];

      for (int var5 = 0; var5 < var3; var5++) {
         var4[var5] = new StringReader(var2[var5]);
      }

      try {
         this.cook(var1, var4);
      } catch (IOException var6) {
         throw new InternalCompilerException("SNO: IOException despite StringReader", var6);
      }
   }

   @Override
   public abstract void cook(String[] var1, Reader[] var2) throws CompileException, IOException;

   @Override
   public final void cookFiles(File[] var1) throws CompileException, IOException {
      this.cookFiles(var1, new String[var1.length]);
   }

   @Override
   public final void cookFiles(File[] var1, String[] var2) throws CompileException, IOException {
      int var3 = var1.length;
      String[] var4 = new String[var3];
      InputStream[] var5 = new InputStream[var3];

      try {
         for (int var6 = 0; var6 < var3; var6++) {
            File var7 = var1[var6];
            var4[var6] = var7.getPath();
            var5[var6] = new FileInputStream(var7);
         }

         this.cook(var5, var2);

         for (int var18 = 0; var18 < var3; var18++) {
            var5[var18].close();
         }
      } finally {
         int var10 = 0;

         while (true) {
            if (var10 >= var3) {
               ;
            } else {
               InputStream var11 = var5[var10];
               if (var11 != null) {
                  try {
                     var11.close();
                  } catch (Exception var16) {
                  }
               }

               var10++;
            }
         }
      }
   }

   @Override
   public final void cookFiles(String[] var1) throws CompileException, IOException {
      this.cook(var1, new String[var1.length]);
   }

   @Override
   public final void cookFiles(String[] var1, String[] var2) throws CompileException, IOException {
      int var3 = var1.length;
      File[] var4 = new File[var3];

      for (int var5 = 0; var5 < var3; var5++) {
         var4[var5] = new File(var1[var5]);
      }

      this.cookFiles(var4, var2);
   }

   @Override
   public final void cook(Reader... var1) throws CompileException, IOException {
      this.cook(new String[var1.length], var1);
   }
}
