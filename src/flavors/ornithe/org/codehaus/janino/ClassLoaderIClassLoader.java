package org.codehaus.janino;

import java.util.logging.Level;
import java.util.logging.Logger;
import org.codehaus.commons.nullanalysis.Nullable;

public class ClassLoaderIClassLoader extends IClassLoader {
   private static final Logger LOGGER = Logger.getLogger(ClassLoaderIClassLoader.class.getName());
   private final ClassLoader classLoader;

   public ClassLoaderIClassLoader(ClassLoader var1) {
      super(null);
      this.classLoader = var1;
      super.postConstruct();
   }

   public ClassLoaderIClassLoader() {
      this(Thread.currentThread().getContextClassLoader());
   }

   public ClassLoader getClassLoader() {
      return this.classLoader;
   }

   @Nullable
   @Override
   protected IClass findIClass(String var1) throws ClassNotFoundException {
      LOGGER.entering(null, "findIClass", var1);

      Class var2;
      try {
         var2 = this.classLoader.loadClass(Descriptor.toClassName(var1));
      } catch (NoClassDefFoundError var5) {
         if (var5.getMessage().contains("wrong name")) {
            return null;
         }

         throw var5;
      } catch (ClassNotFoundException var6) {
         Throwable var4 = var6.getCause();

         while (var4 instanceof ClassNotFoundException) {
            var4 = var4.getCause();
         }

         if (var4 == null) {
            return null;
         }

         throw var6;
      }

      LOGGER.log(Level.FINE, "clazz={0}", var2);
      ReflectionIClass var3 = new ReflectionIClass(var2, this);
      this.defineIClass(var3);
      return var3;
   }
}
