package org.codehaus.janino;

import java.io.IOException;
import java.io.InputStream;
import org.codehaus.commons.compiler.util.resource.Resource;
import org.codehaus.commons.compiler.util.resource.ResourceFinder;
import org.codehaus.commons.nullanalysis.Nullable;
import org.codehaus.janino.util.ClassFile;

public class ResourceFinderIClassLoader extends IClassLoader {
   private final ResourceFinder resourceFinder;

   public ResourceFinderIClassLoader(ResourceFinder var1, @Nullable IClassLoader var2) {
      super(var2);
      this.resourceFinder = var1;
      this.postConstruct();
   }

   @Nullable
   @Override
   protected IClass findIClass(String var1) throws ClassNotFoundException {
      String var2 = Descriptor.toClassName(var1);
      Resource var3 = this.resourceFinder.findResource(ClassFile.getClassFileResourceName(var2));
      if (var3 == null) {
         return null;
      }

      InputStream var4;
      try {
         var4 = var3.open();
      } catch (IOException var17) {
         throw new ClassNotFoundException("Opening resource \"" + var3.getFileName() + "\"", var17);
      }

      ClassFile var5;
      try {
         var5 = new ClassFile(var4);
      } catch (IOException var15) {
         throw new ClassNotFoundException("Reading resource \"" + var3.getFileName() + "\"", var15);
      } finally {
         try {
            var4.close();
         } catch (IOException var14) {
         }
      }

      ClassFileIClass var6 = new ClassFileIClass(var5, this);
      this.defineIClass(var6);
      return var6;
   }
}
