package org.codehaus.commons.compiler.util.reflect;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import org.codehaus.commons.nullanalysis.NotNullByDefault;

public final class ApiLog {
   private ApiLog() {
   }

   public static Object logMethodInvocations(final Object var0) {
      if (!Boolean.getBoolean(ApiLog.class.getName() + ".enable")) {
         return var0;
      }

      Class var1 = var0.getClass();
      return Proxy.newProxyInstance(
         var1.getClassLoader(),
         getAllInterfaces(var1),
         new InvocationHandler() {
            @NotNullByDefault(false)
            @Override
            public Object invoke(Object var1, Method var2, Object[] var3) throws Throwable {
               Object var4;
               try {
                  var4 = var2.invoke(var0, var3);
               } catch (InvocationTargetException var7) {
                  Throwable var6 = var7.getTargetException();
                  System.err.printf("%s.%s(%s) throws %s%n", var0.getClass().getSimpleName(), var2.getName(), ApiLog.truncate(Arrays.deepToString(var3)), var6);
                  throw var6;
               }

               System.err
                  .printf(
                     "%s.%s(%s) => %s%n",
                     var0.getClass().getSimpleName(),
                     var2.getName(),
                     ApiLog.truncate(Arrays.deepToString(var3)),
                     ApiLog.truncate(String.valueOf(var4))
                  );
               return var4;
            }
         }
      );
   }

   protected static String truncate(String var0) {
      return var0.length() < 200 ? var0 : var0.substring(0, 100) + "...";
   }

   private static Class<?>[] getAllInterfaces(Class<?> var0) {
      HashSet var1 = new HashSet();
      getAllInterfaces(var0, var1);
      return var1.toArray(new Class[var1.size()]);
   }

   private static void getAllInterfaces(Class<?> var0, Set<Class<?>> var1) {
      if (var0.isInterface()) {
         var1.add(var0);
      }

      for (Class var5 : var0.getInterfaces()) {
         getAllInterfaces(var5, var1);
      }

      Class var6 = var0.getSuperclass();
      if (var6 != null) {
         getAllInterfaces(var6, var1);
      }
   }
}
