package org.codehaus.commons.compiler.samples;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.StringTokenizer;

public class DemoBase {
   protected DemoBase() {
   }

   public static Object createObject(Class<?> var0, String var1) throws NoSuchMethodException, InstantiationException, InvocationTargetException, IllegalAccessException {
      if (var0.isPrimitive()) {
         var0 = var0 == boolean.class
            ? Boolean.class
            : (
               var0 == char.class
                  ? Character.class
                  : (
                     var0 == byte.class
                        ? Byte.class
                        : (
                           var0 == short.class
                              ? Short.class
                              : (
                                 var0 == int.class
                                    ? Integer.class
                                    : (
                                       var0 == long.class
                                          ? Long.class
                                          : (var0 == float.class ? Float.class : (var0 == double.class ? Double.class : void.class))
                                    )
                              )
                        )
                  )
            );
      }

      return "".equals(var1) ? var0.getConstructor().newInstance() : var0.getConstructor(String.class).newInstance(var1);
   }

   public static String[] explode(String var0) {
      StringTokenizer var1 = new StringTokenizer(var0, ",");
      ArrayList var2 = new ArrayList();

      while (var1.hasMoreTokens()) {
         var2.add(var1.nextToken());
      }

      return var2.toArray(new String[var2.size()]);
   }

   public static Class<?> stringToType(String var0) {
      int var1 = 0;

      while (var0.endsWith("[]")) {
         var1++;
         var0 = var0.substring(0, var0.length() - 2);
      }

      if (var1 == 0) {
         if ("void".equals(var0)) {
            return void.class;
         }

         if ("boolean".equals(var0)) {
            return boolean.class;
         }

         if ("char".equals(var0)) {
            return char.class;
         }

         if ("byte".equals(var0)) {
            return byte.class;
         }

         if ("short".equals(var0)) {
            return short.class;
         }

         if ("int".equals(var0)) {
            return int.class;
         }

         if ("long".equals(var0)) {
            return long.class;
         }

         if ("float".equals(var0)) {
            return float.class;
         }

         if ("double".equals(var0)) {
            return double.class;
         }
      }

      if ("void".equals(var0)) {
         var0 = "V";
      } else if ("boolean".equals(var0)) {
         var0 = "Z";
      } else if ("char".equals(var0)) {
         var0 = "C";
      } else if ("byte".equals(var0)) {
         var0 = "B";
      } else if ("short".equals(var0)) {
         var0 = "S";
      } else if ("int".equals(var0)) {
         var0 = "I";
      } else if ("long".equals(var0)) {
         var0 = "J";
      } else if ("float".equals(var0)) {
         var0 = "F";
      } else if ("double".equals(var0)) {
         var0 = "D";
      }

      while (--var1 >= 0) {
         var0 = '[' + var0;
      }

      try {
         return Class.forName(var0);
      } catch (ClassNotFoundException var3) {
         var3.printStackTrace();
         System.exit(1);
         throw new RuntimeException();
      }
   }

   public static Class<?>[] stringToTypes(String var0) {
      StringTokenizer var1 = new StringTokenizer(var0, ",");
      ArrayList var2 = new ArrayList();

      while (var1.hasMoreTokens()) {
         var2.add(stringToType(var1.nextToken()));
      }

      Class[] var3 = new Class[var2.size()];
      var2.toArray(var3);
      return var3;
   }
}
