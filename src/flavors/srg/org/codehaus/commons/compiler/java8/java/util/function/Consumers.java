package org.codehaus.commons.compiler.java8.java.util.function;

import org.codehaus.commons.compiler.util.reflect.Classes;
import org.codehaus.commons.compiler.util.reflect.Methods;
import org.codehaus.commons.compiler.util.reflect.Proxies;

public final class Consumers {
   private Consumers() {
   }

   public static <T> Consumer<T> from(final Object var0) {
      return new Consumer<T>() {
         @Override
         public void accept(T var1) {
            Methods.invoke(Consumer.METHOD_accept__T, var0, var1);
         }
      };
   }

   public static <T> Object from(Consumer<T> var0) {
      return Proxies.newInstance(var0, Consumer.METHOD_accept__T, Classes.getDeclaredMethod(var0.getClass(), "accept", Object.class));
   }
}
