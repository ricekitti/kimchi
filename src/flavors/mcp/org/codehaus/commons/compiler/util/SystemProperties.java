package org.codehaus.commons.compiler.util;

import org.codehaus.commons.nullanalysis.Nullable;

public final class SystemProperties {
   private SystemProperties() {
   }

   public static boolean getBooleanClassProperty(Class<?> var0, String var1) {
      return getBooleanClassProperty(var0, var1, false);
   }

   public static boolean getBooleanClassProperty(Class<?> var0, String var1, boolean var2) {
      String var3 = getClassProperty(var0, var1);
      return var3 != null ? Boolean.parseBoolean(var3) : var2;
   }

   public static int getIntegerClassProperty(Class<?> var0, String var1, int var2) {
      String var3 = getClassProperty(var0, var1);
      return var3 != null ? Integer.parseInt(var3) : var2;
   }

   @Nullable
   public static String getClassProperty(Class<?> var0, String var1) {
      return getClassProperty(var0, var1, null);
   }

   @Nullable
   public static String getClassProperty(Class<?> var0, String var1, @Nullable String var2) {
      try {
         String var3 = System.getProperty(var0.getName() + "." + var1);
         if (var3 != null) {
            return var3;
         }
      } catch (SecurityException var5) {
      }

      try {
         String var6 = System.getProperty(var0.getSimpleName() + "." + var1);
         if (var6 != null) {
            return var6;
         }
      } catch (SecurityException var4) {
      }

      return var2;
   }
}
