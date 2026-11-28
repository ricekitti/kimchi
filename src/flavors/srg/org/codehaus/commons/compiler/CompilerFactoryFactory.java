package org.codehaus.commons.compiler;

import java.util.ArrayList;
import java.util.ServiceLoader;
import org.codehaus.commons.nullanalysis.Nullable;

public final class CompilerFactoryFactory {
   @Nullable
   private static ICompilerFactory defaultCompilerFactory;

   private CompilerFactoryFactory() {
   }

   @Deprecated
   public static ICompilerFactory getDefaultCompilerFactory() throws Exception {
      return getDefaultCompilerFactory(Thread.currentThread().getContextClassLoader());
   }

   public static ICompilerFactory getDefaultCompilerFactory(ClassLoader var0) throws Exception {
      if (defaultCompilerFactory != null) {
         return defaultCompilerFactory;
      }

      ICompilerFactory[] var1 = getAllCompilerFactories(var0);
      if (var1.length == 0) {
         throw new ClassNotFoundException(
            "No implementation of org.codehaus.commons.compiler could be loaded. Typically, you'd have  \"janino.jar\", or \"commons-compiler-jdk.jar\", or both on the classpath, and use the \"ClassLoader.getSystemClassLoader\" to load them."
         );
      }

      ICompilerFactory var2 = var1[0];
      return defaultCompilerFactory = var1[0];
   }

   @Deprecated
   public static ICompilerFactory[] getAllCompilerFactories() throws Exception {
      return getAllCompilerFactories(Thread.currentThread().getContextClassLoader());
   }

   public static ICompilerFactory[] getAllCompilerFactories(ClassLoader var0) throws Exception {
      ArrayList var1 = new ArrayList();

      for (ICompilerFactory var3 : ServiceLoader.load(ICompilerFactory.class, var0)) {
         var1.add(var3);
      }

      return var1.toArray(new ICompilerFactory[var1.size()]);
   }

   @Deprecated
   public static ICompilerFactory getCompilerFactory(String var0) throws Exception {
      return getCompilerFactory(var0, Thread.currentThread().getContextClassLoader());
   }

   public static ICompilerFactory getCompilerFactory(String var0, ClassLoader var1) throws Exception {
      return (ICompilerFactory)var1.loadClass(var0).newInstance();
   }

   public static String getSpecificationVersion() {
      return CompilerFactoryFactory.class.getPackage().getSpecificationVersion();
   }
}
