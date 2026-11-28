package org.codehaus.janino;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import org.codehaus.commons.compiler.util.resource.DirectoryResourceCreator;
import org.codehaus.commons.compiler.util.resource.DirectoryResourceFinder;
import org.codehaus.commons.compiler.util.resource.PathResourceFinder;
import org.codehaus.commons.compiler.util.resource.Resource;
import org.codehaus.commons.compiler.util.resource.ResourceCreator;
import org.codehaus.commons.compiler.util.resource.ResourceFinder;
import org.codehaus.commons.nullanalysis.Nullable;
import org.codehaus.janino.util.ClassFile;

public class CachingJavaSourceClassLoader extends JavaSourceClassLoader {
   private final ResourceFinder classFileCacheResourceFinder;
   private final ResourceCreator classFileCacheResourceCreator;
   private final ResourceFinder sourceFinder;

   public CachingJavaSourceClassLoader(ClassLoader var1, @Nullable File[] var2, @Nullable String var3, File var4) {
      this(
         var1,
         var2 == null ? new DirectoryResourceFinder(new File(".")) : new PathResourceFinder(var2),
         var3,
         new DirectoryResourceFinder(var4),
         new DirectoryResourceCreator(var4)
      );
   }

   public CachingJavaSourceClassLoader(ClassLoader var1, ResourceFinder var2, @Nullable String var3, ResourceFinder var4, ResourceCreator var5) {
      super(var1, var2, var3);
      this.classFileCacheResourceFinder = var4;
      this.classFileCacheResourceCreator = var5;
      this.sourceFinder = var2;
   }

   @Nullable
   @Override
   protected Map<String, byte[]> generateBytecodes(String var1) throws ClassNotFoundException {
      Resource var2 = this.classFileCacheResourceFinder.findResource(ClassFile.getClassFileResourceName(var1));
      if (var2 != null) {
         Resource var3 = this.sourceFinder.findResource(ClassFile.getSourceResourceName(var1));
         if (var3 == null) {
            return null;
         }

         if (var3.lastModified() < var2.lastModified()) {
            byte[] var12;
            try {
               var12 = readResource(var2);
            } catch (IOException var8) {
               throw new ClassNotFoundException("Reading class file from \"" + var2 + "\"", var8);
            }

            HashMap var13 = new HashMap();
            var13.put(var1, var12);
            return var13;
         }
      }

      Map var10 = super.generateBytecodes(var1);
      if (var10 == null) {
         return null;
      }

      for (Entry var4 : var10.entrySet()) {
         String var5 = (String)var4.getKey();
         byte[] var6 = (byte[])var4.getValue();

         try {
            writeResource(this.classFileCacheResourceCreator, ClassFile.getClassFileResourceName(var5), var6);
         } catch (IOException var9) {
            throw new ClassNotFoundException("Writing class file to \"" + ClassFile.getClassFileResourceName(var5) + "\"", var9);
         }
      }

      return var10;
   }

   private static byte[] readResource(Resource var0) throws IOException {
      ByteArrayOutputStream var1 = new ByteArrayOutputStream();
      byte[] var2 = new byte[4096];
      InputStream var3 = var0.open();

      try {
         while (true) {
            int var4 = var3.read(var2);
            if (var4 == -1) {
               return var1.toByteArray();
            }

            var1.write(var2, 0, var4);
         }
      } finally {
         try {
            var3.close();
         } catch (IOException var10) {
         }
      }
   }

   private static void writeResource(ResourceCreator var0, String var1, byte[] var2) throws IOException {
      OutputStream var3 = var0.createResource(var1);

      try {
         var3.write(var2);
      } finally {
         try {
            var3.close();
         } catch (IOException var10) {
         }
      }
   }
}
