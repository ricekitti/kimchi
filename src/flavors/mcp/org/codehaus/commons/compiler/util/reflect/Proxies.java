package org.codehaus.commons.compiler.util.reflect;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import org.codehaus.commons.nullanalysis.NotNullByDefault;

public final class Proxies {
   private Proxies() {
   }

   public static <T> T newInstance(final Object var0, final Method... var1) {
      Class var2 = var1[0].getDeclaringClass();
      assert var2.isInterface();

      for (byte var3 = 0; var3 < var1.length; var3 += 2) {
         Method var4 = var1[var3];
         Method var5 = var1[var3 + 1];
         assert var4.getDeclaringClass().equals(var2);
         var5.setAccessible(true);
         assert var4.getReturnType().equals(var5.getReturnType());
         assert Arrays.equals(var4.getParameterTypes(), var5.getParameterTypes());
      }

      return (T)Proxy.newProxyInstance(ClassLoader.getSystemClassLoader(), new Class[]{var2}, new InvocationHandler() {
         @NotNullByDefault(false)
         @Override
         public Object invoke(Object var1x, Method var2x, Object[] var3) throws Throwable {
            for (byte var5 = 0; var5 < var1.length; var5 += 2) {
               Method var6 = var1[var5];
               Method var4 = var1[var5 + 1];
               if (var2x.equals(var6)) {
                  return var4.invoke(var0, var3);
               }
            }

            Object var8 = "Expected invocation of [";

            for (byte var10 = 2; var10 < var1.length; var10 += 2) {
               Method var7 = var1[var10];
               if (var10 > 0) {
                  var8 = var8 + ", ";
               }

               var8 = var8 + var7;
            }

            var8 = var8 + "], but was " + var2x;
            throw new AssertionError(var8);
         }
      });
   }
}
