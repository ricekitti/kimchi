package com.snowy.util;

import com.snowy.auth.S;
import java.lang.reflect.Method;
import java.util.Locale;

public final class PhysicalKeys {
   private static final int MAPVK_VSC_TO_VK_EX = 3;
   private static volatile boolean tried;
   private static Object getAsyncKeyState;
   private static Object mapVirtualKey;
   private static Method invokeInt;
   private static final int[] VK = new int[256];

   private PhysicalKeys() {
   }

   public static boolean mayBeDown(int var0) {
      if (var0 > 0 && var0 < VK.length && ready()) {
         try {
            int var1 = VK[var0];
            if (var1 == 0) {
               int var2 = var0 < 128 ? var0 : 57344 | var0 & 127;
               int var4 = call(mapVirtualKey, var2, 3);
               VK[var0] = var1 = var4 == 0 ? -1 : var4;
            }

            return var1 < 0 ? true : (call(getAsyncKeyState, var1) & 32768) != 0;
         } catch (Throwable var3) {
            getAsyncKeyState = null;
            return true;
         }
      } else {
         return true;
      }
   }

   private static int call(Object var0, int... var1) throws Exception {
      Object[] var2 = new Object[var1.length];

      for (int var3 = 0; var3 < var1.length; var3++) {
         var2[var3] = var1[var3];
      }

      return (Integer)invokeInt.invoke(var0, (Object)var2);
   }

   private static boolean ready() {
      if (!tried) {
         tried = true;

         try {
            if (System.getProperty(S.d("L4GpZ85n9zP33li1bzY=", -941152246), "").toLowerCase(Locale.ROOT).contains(S.d("5NH7pmmo", 1001366327))) {
               Class var0 = Class.forName(S.d("6MT37FNLxHiEvtNM6pi+A2l0xnFRK0vjjH4F+CU3FY/O5XH6c613vw==", -129364054));
               Method var1 = var0.getMethod(S.d("ugBgEB7ynLpGlAcSa9TC2FvhkzHDbA==", -2030960380), String.class, String.class);
               invokeInt = var0.getMethod(S.d("67ZejTSa/ksCkGE2Y+XF7f/6", -808715167), Object[].class);
               getAsyncKeyState = var1.invoke(null, S.d("gVFFIM8R9ojj3tCm", -209692315), S.d("RXIvbJh84JAR8FYxEuNbt2dFOiByW/7CtjShfNxHrfQ=", 1161644228));
               mapVirtualKey = var1.invoke(null, S.d("fCG8h+RMi78jdX8m", -189667118), S.d("fTVStgHK/rvyRl5gIdOfTYffM17GFlN2ih4uXg==", 2052313685));
            }
         } catch (Throwable var2) {
            getAsyncKeyState = null;
         }
      }

      return getAsyncKeyState != null && mapVirtualKey != null && invokeInt != null;
   }
}
