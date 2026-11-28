package org.codehaus.commons.compiler;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.StringReader;
import org.codehaus.commons.nullanalysis.Nullable;

public abstract class Cookable implements ICookable {
   @Override
   public abstract void cook(@Nullable String var1, Reader var2) throws CompileException, IOException;

   @Override
   public final void cook(Reader var1) throws CompileException, IOException {
      this.cook(null, var1);
   }

   @Override
   public final void cook(InputStream var1) throws CompileException, IOException {
      this.cook(null, var1);
   }

   @Override
   public final void cook(@Nullable String var1, InputStream var2) throws CompileException, IOException {
      this.cook(var1, var2, null);
   }

   @Override
   public final void cook(InputStream var1, @Nullable String var2) throws CompileException, IOException {
      this.cook(var2 == null ? new InputStreamReader(var1) : new InputStreamReader(var1, var2));
   }

   @Override
   public final void cook(@Nullable String var1, InputStream var2, @Nullable String var3) throws CompileException, IOException {
      this.cook(var1, var3 == null ? new InputStreamReader(var2) : new InputStreamReader(var2, var3));
   }

   @Override
   public final void cook(String var1) throws CompileException {
      this.cook((String)null, var1);
   }

   @Override
   public final void cook(@Nullable String var1, String var2) throws CompileException {
      try {
         this.cook(var1, new StringReader(var2));
      } catch (IOException var4) {
         var4.printStackTrace();
         throw new RuntimeException("SNO: StringReader throws IOException");
      }
   }

   @Override
   public final void cookFile(File var1) throws CompileException, IOException {
      this.cookFile(var1, null);
   }

   @Override
   public final void cookFile(File var1, @Nullable String var2) throws CompileException, IOException {
      FileInputStream var3 = new FileInputStream(var1);

      try {
         this.cook(var1.getAbsolutePath(), var2 == null ? new InputStreamReader(var3) : new InputStreamReader(var3, var2));
         var3.close();
         var3 = null;
      } finally {
         if (var3 != null) {
            try {
               var3.close();
            } catch (IOException var10) {
            }
         }
      }
   }

   @Override
   public final void cookFile(String var1) throws CompileException, IOException {
      this.cookFile(var1, null);
   }

   @Override
   public final void cookFile(String var1, @Nullable String var2) throws CompileException, IOException {
      this.cookFile(new File(var1), var2);
   }
}
