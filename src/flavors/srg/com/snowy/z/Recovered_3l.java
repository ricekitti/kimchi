package com.snowy.z;

import com.snowy.auth.S;

public final class Recovered_3l {
   private Recovered_3l() {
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
         var20.append(var8).append(S.d("dBw=", 1479316030));
         var21++;
      }

      if (var10 > 0L && var21 < 2) {
         var20.append(var10).append(S.d("c9l15g==", -1710323405));
         var21++;
      }

      if (var12 > 0L && var21 < 2) {
         var20.append(var12).append(S.d("u4s=", -57728111));
         var21++;
      }

      if (var14 > 0L && var21 < 2) {
         var20.append(var14).append(S.d("Y2E=", -351777134));
         var21++;
      }

      if (var16 > 0L && var21 < 2) {
         var20.append(var16).append(S.d("Gd4=", 1698418384));
         var21++;
      }

      if (var18 > 0L && var21 < 2 || var4 == 0L) {
         var20.append(var18).append(S.d("rHk=", -1915595441));
         var21++;
      }

      return var20.toString();
   }

   public static int parseGapDays(String var0) {
      try {
         int var1 = 0;
         String var2 = var0.toLowerCase();
         if (var2.contains(S.d("UtBiuw==", 984916723))) {
            String var3 = var2.substring(0, var2.indexOf(S.d("UiFAAA==", 861802658)));
            if (var3.contains(S.d("t0s=", 179509622))) {
               var3 = var3.substring(0, var3.lastIndexOf(S.d("LvM=", 856547747)));
            }

            int var4 = Integer.parseInt(var3.replaceAll(S.d("2qiQkGSecpIkywoV", -797695635), ""));
            var1 += var4 * 30;
            var2 = var2.substring(var2.indexOf(S.d("35A5AA==", -171311857)) + 2);
         }

         if (var2.contains(S.d("Dpo=", -400345717))) {
            String var6 = var2.substring(0, var2.indexOf(S.d("k+s=", 1751665858)));
            int var7 = Integer.parseInt(var6.replaceAll(S.d("xZ8WLU59kbH7Z41K", 726586866), ""));
            var1 += var7;
         }

         return var1;
      } catch (Exception var5) {
         return 0;
      }
   }
}
