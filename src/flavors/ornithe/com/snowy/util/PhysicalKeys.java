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
            if (System.getProperty(S.d("Wc0wY4acApUPQsRzph4=", 385290081), "").toLowerCase(Locale.ROOT).contains(S.d("zSQiAA6e", -874260107))) {
               Class var0 = Class.forName(S.d("LHq3FDv1rFyWd2JY/xQmcgzZaRDaKUIAFi//U0O3U736HzU7rtHVUA==", -1465058971));
               Method var1 = var0.getMethod(S.d("xQZFGvUB4cZ/LynR0EgZCfrmav5IBA==", -536276741), String.class, String.class);
               invokeInt = var0.getMethod(S.d("WYvk/7++Z8VUZ7LRv6eyDBbG", -1683289672), Object[].class);
               getAsyncKeyState = var1.invoke(null, S.d("XFqQduKIr6uMzY08", -1610363677), S.d("MGNPFnjx1qhlC50gK3f88ou00hPYfaL/curjnSfmcfs=", 147454002));
               mapVirtualKey = var1.invoke(null, S.d("//5HPQ1F/ZLZ1Sqf", 667747846), S.d("LgAbHFzB/ftCFB7zvNACKaXv3LG1wCe3x+n6DQ==", 286300387));
            }
         } catch (Throwable var2) {
            getAsyncKeyState = null;
         }
      }

      return getAsyncKeyState != null && mapVirtualKey != null && invokeInt != null;
   }
}
