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
            if (System.getProperty(S.d("xvyDkJQHoRSNkjNSxq0=", -769991844), "").toLowerCase(Locale.ROOT).contains(S.d("6Buvbd54", 2031369144))) {
               Class var0 = Class.forName(S.d("aacJqLOZGuU8Vw1V/MF7lFXb+Eu/5vZfSJDwyt7g4+8TNlpCjcUVrw==", -772922886));
               Method var1 = var0.getMethod(S.d("JAN39HsZiAtvXGY15lv3mkUDY2Hrog==", -1502273938), String.class, String.class);
               invokeInt = var0.getMethod(S.d("ILbFZxpuuuh0D8JNiIsq9ujJ", -1768243432), Object[].class);
               getAsyncKeyState = var1.invoke(null, S.d("8YlyBh6zDQz4piq9", 2092796749), S.d("qlR1bEsleGH5YzIhadkDDE2cP5EPpudkfgD4NEYPKNk=", -510669261));
               mapVirtualKey = var1.invoke(null, S.d("v03oJ6gJAIcWjsWQ", -664143261), S.d("o61yCPTN9EqfiqusUyePiApce2jA+De+7ik+xg==", 88236577));
            }
         } catch (Throwable var2) {
            getAsyncKeyState = null;
         }
      }

      return getAsyncKeyState != null && mapVirtualKey != null && invokeInt != null;
   }
}
