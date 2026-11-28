package org.codehaus.commons.compiler.util.reflect;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.codehaus.commons.nullanalysis.Nullable;

public final class Methods {
   private Methods() {
   }

   public static <R, EX extends Throwable> R invoke(Method var0, @Nullable Object var1, Object... var2) throws EX {
      try {
         return (R)var0.invoke(var1, var2);
      } catch (InvocationTargetException var5) {
         Throwable var4 = var5.getTargetException();
         throw var4;
      } catch (Exception var6) {
         throw new AssertionError(var6);
      }
   }
}
