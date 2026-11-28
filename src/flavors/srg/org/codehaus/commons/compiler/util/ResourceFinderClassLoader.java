package org.codehaus.commons.compiler.util;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import org.codehaus.commons.compiler.util.resource.Resource;
import org.codehaus.commons.compiler.util.resource.ResourceFinder;
import org.codehaus.commons.nullanalysis.Nullable;

public class ResourceFinderClassLoader extends ClassLoader {
   private final ResourceFinder resourceFinder;

   public ResourceFinderClassLoader(ResourceFinder var1, ClassLoader var2) {
      super(var2);
      this.resourceFinder = var1;
   }

   public ResourceFinder getResourceFinder() {
      return this.resourceFinder;
   }

   @Override
   protected Class<?> findClass(@Nullable String var1) throws ClassNotFoundException {
      assert var1 != null;
      Resource var2 = this.resourceFinder.findResource(var1.replace('.', '/') + ".class");
      if (var2 == null) {
         throw new ClassNotFoundException(var1);
      }

      InputStream var3;
      try {
         var3 = var2.open();
      } catch (IOException var15) {
         throw new ClassNotFoundException("Opening class file resource \"" + var2.getFileName() + "\": " + var15.getMessage(), var15);
      }

      ByteArrayOutputStream var4 = new ByteArrayOutputStream();

      try {
         byte[] var5 = new byte[4096];

         while (true) {
            int var6 = var3.read(var5);
            if (var6 == -1) {
               break;
            }

            var4.write(var5, 0, var6);
         }
      } catch (IOException var16) {
         throw new ClassNotFoundException("Reading class file from \"" + var2 + "\"", var16);
      } finally {
         try {
            var3.close();
         } catch (IOException var14) {
         }
      }

      byte[] var18 = var4.toByteArray();
      Class var19 = super.defineClass(null, var18, 0, var18.length);
      if (!var19.getName().equals(var1)) {
         throw new ClassNotFoundException(var1);
      } else {
         return var19;
      }
   }
}
