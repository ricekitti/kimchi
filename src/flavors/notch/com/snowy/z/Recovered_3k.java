package com.snowy.z;

import com.snowy.auth.S;

public final class Recovered_3k {
   private Recovered_3k() {
   }

   public static String calculateRelativeTimestamp(long var0, long var2) {
      long var4 = (var2 - var0) / 1000L;
      long var6 = var4;
      long var8 = var6 / 31557600L;
      var6 %= 31557600L;
      long var10 = var6 / 2629800L;
      var6 %= 2629800L;
      long var12 = var6 / 86400L;
      var6 %= 86400L;
      long var14 = var6 / 3600L;
      var6 %= 3600L;
      long var16 = var6 / 60L;
      long var18 = var6 % 60L;
      StringBuilder var20 = new StringBuilder();
      int var21 = 0;
      if (var8 > 0L && var21 < 2) {
         var20.append(var8).append(S.d("bGI=", 239647172));
         var21++;
      }

      if (var10 > 0L && var21 < 2) {
         var20.append(var10).append(S.d("b98XTA==", -1527786782));
         var21++;
      }

      if (var12 > 0L && var21 < 2) {
         var20.append(var12).append(S.d("ur0=", -1853808784));
         var21++;
      }

      if (var14 > 0L && var21 < 2) {
         var20.append(var14).append(S.d("ToY=", -951934874));
         var21++;
      }

      if (var16 > 0L && var21 < 2) {
         var20.append(var16).append(S.d("+Wk=", 1882946278));
         var21++;
      }

      if (var18 > 0L && var21 < 2 || var4 == 0L) {
         var20.append(var18).append(S.d("XZw=", 388381566));
         var21++;
      }

      return var20.toString();
   }

   public static int parseGapDays(String var0) {
      try {
         int var1 = 0;
         String var2 = var0.toLowerCase();
         if (var2.contains(S.d("+Qv64w==", 1400038653))) {
            String var3 = var2.substring(0, var2.indexOf(S.d("g45m6g==", -1169192866)));
            if (var3.contains(S.d("ScE=", -349968409))) {
               var3 = var3.substring(0, var3.lastIndexOf(S.d("/G4=", -512862281)));
            }

            int var4 = Integer.parseInt(var3.replaceAll(S.d("gOX9s5afN2LwSuTa", 1837204863), ""));
            var1 += var4 * 30;
            var2 = var2.substring(var2.indexOf(S.d("ELR+mg==", 1366158653)) + 2);
         }

         if (var2.contains(S.d("4d4=", -1727004924))) {
            String var6 = var2.substring(0, var2.indexOf(S.d("7zU=", 1863923159)));
            int var7 = Integer.parseInt(var6.replaceAll(S.d("JQaYucf1/pA6c++r", -1142289689), ""));
            var1 += var7;
         }

         return var1;
      } catch (Exception var5) {
         return 0;
      }
   }
}
