package org.codehaus.commons.compiler.util.reflect;

import java.lang.reflect.Method;

public final class Classes {
   private Classes() {
   }

   public static Class<?> load(String var0) {
      return load(ClassLoader.getSystemClassLoader(), var0);
   }

   public static Class<?> load(ClassLoader var0, String var1) {
      try {
         return var0.loadClass(var1);
      } catch (Exception var3) {
         throw new AssertionError(var3);
      }
   }

   public static Method getDeclaredMethod(Class<?> var0, String var1, Class<?>... var2) {
      try {
         return var0.getDeclaredMethod(var1, var2);
      } catch (Exception var4) {
         throw new AssertionError(var4);
      }
   }
}
