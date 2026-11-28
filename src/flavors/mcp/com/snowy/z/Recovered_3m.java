package com.snowy.z;

import com.snowy.auth.S;

public final class Recovered_3m {
   private Recovered_3m() {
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
         var20.append(var8).append(S.d("x0Y=", 843606187));
         var21++;
      }

      if (var10 > 0L && var21 < 2) {
         var20.append(var10).append(S.d("rVjvsQ==", 1329186702));
         var21++;
      }

      if (var12 > 0L && var21 < 2) {
         var20.append(var12).append(S.d("Ths=", -1687867980));
         var21++;
      }

      if (var14 > 0L && var21 < 2) {
         var20.append(var14).append(S.d("unM=", 618191215));
         var21++;
      }

      if (var16 > 0L && var21 < 2) {
         var20.append(var16).append(S.d("32g=", 1063179599));
         var21++;
      }

      if (var18 > 0L && var21 < 2 || var4 == 0L) {
         var20.append(var18).append(S.d("Kqc=", -816691935));
         var21++;
      }

      return var20.toString();
   }

   public static int parseGapDays(String var0) {
      try {
         int var1 = 0;
         String var2 = var0.toLowerCase();
         if (var2.contains(S.d("HZcmSA==", 592320074))) {
            String var3 = var2.substring(0, var2.indexOf(S.d("VT/k8g==", -375159865)));
            if (var3.contains(S.d("TG4=", 2018105161))) {
               var3 = var3.substring(0, var3.lastIndexOf(S.d("gYk=", -794318150)));
            }

            int var4 = Integer.parseInt(var3.replaceAll(S.d("4e3hT7VJqYWB14hQ", -1402819751), ""));
            var1 += var4 * 30;
            var2 = var2.substring(var2.indexOf(S.d("8ne0zw==", 1507117846)) + 2);
         }

         if (var2.contains(S.d("aTQ=", 1140994500))) {
            String var6 = var2.substring(0, var2.indexOf(S.d("fVQ=", 1590629395)));
            int var7 = Integer.parseInt(var6.replaceAll(S.d("e9nPb7JN7xoAQqoC", -1601949827), ""));
            var1 += var7;
         }

         return var1;
      } catch (Exception var5) {
         return 0;
      }
   }
}
