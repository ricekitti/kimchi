package com.snowy.z;

import com.snowy.auth.S;
import java.util.HashMap;
import java.util.Map;

public final class Recovered_3n {
   private static final Map<String, String> LABEL_COLORS = new HashMap<>();

   private Recovered_3n() {
   }

   public static String capitalizeWords(String var0) {
      String[] var1 = var0.split(S.d("V5c=", -1669986694));
      StringBuilder var2 = new StringBuilder();

      for (String var6 : var1) {
         if (var6.length() > 0) {
            var2.append(Character.toUpperCase(var6.charAt(0)));
            var2.append(var6.substring(1));
            var2.append(S.d("UZw=", -1292011329));
         }
      }

      return var2.toString().trim();
   }

   public static String parseTooltip(String var0) {
      int var1 = var0.indexOf(40);
      int var2 = var1 != -1 ? var0.indexOf(41, var1) : -1;
      String var3 = var0;
      String var4 = "";
      String var5 = "";
      String var6 = "";
      if (var1 != -1 && var2 > var1) {
         var3 = var0.substring(0, var1).trim();
         String var7 = var0.substring(var1 + 1, var2).trim();
         String var8 = var0.substring(var2 + 1).trim();
         if (var8.startsWith(S.d("3i4=", -2028044108))) {
            var8 = var8.substring(1).trim();
         }

         if (var7.startsWith(S.d("TKVeCobLvz1Y0oIepAvNrxCC", -2102341176))) {
            String[] var9 = var7.substring(9).trim().split(S.d("8ep/uAR2", 973356115));
            if (var9.length >= 3 && S.d("X8pznf9C", -1697164607).equalsIgnoreCase(var9[var9.length - 1])) {
               var4 = var9[0];
               var5 = var9[1];
            }
         } else if (var7.startsWith(S.d("hBgcoizoP+XTn6X4", 1774766065))) {
            String var13 = var7.substring(6).trim();
            if (var13.contains(S.d("dQBchZZW", -1955403080))) {
               String[] var10 = var13.split(S.d("0XgjItm9", 319726538), 2);
               String[] var11 = var10[0].trim().split(S.d("R2yvYhun", 226978367));
               if (var11.length >= 2 && S.d("NAt11A9s", 149759405).equalsIgnoreCase(var11[1])) {
                  var5 = var11[0];
               }

               var6 = var10[1].trim();
            } else {
               String[] var14 = var13.split(S.d("CsB1Cu2x", 275824832));
               if (var14.length >= 2 && S.d("0qlRB+OI", 435982591).equalsIgnoreCase(var14[1])) {
                  var5 = var14[0];
               }
            }
         }

         if (!var8.isEmpty()) {
            var6 = var6.isEmpty() ? var8 : var6 + S.d("CM7WqFtd", 1796437928) + var8;
         }
      }

      String var12 = LABEL_COLORS.getOrDefault(var3, S.d("5ccjeA==", -1019748250));
      return (var12
            + var3
            + S.d("Tx5cEw==", 1004198893)
            + (var4.isEmpty() ? "" : S.d("wSwhVjSj+yN7sgx7l0OOzg==", 2127911702) + var4)
            + (var6.isEmpty() ? "" : S.d("DUMKLcPuDjFTvH9JN9k=", -893170245) + var6)
            + (var5.isEmpty() ? "" : S.d("f2vfSvR6f4zP7IN4", -1666406952) + var5 + S.d("c44gLsi+", -1916950707)))
         .trim();
   }

   static {
      LABEL_COLORS.put(S.d("m40m52zGkzFRmBKN", 685383741), S.d("gO/Qxw==", 325379900));
      LABEL_COLORS.put(S.d("mIp6OuSEXQoe1JYf1Qk0sy3J4S6fj0ZcY4IhmcOC", 1910511778), S.d("DJBQ5w==", 737417158));
      LABEL_COLORS.put(S.d("dbv4XSJfgMK95rtSJ9bFpbuJKcXcN+pH", 1713980908), S.d("Dj6BBA==", -539550748));
      LABEL_COLORS.put(S.d("7Rzl0jFnaFEWOFpJdjo47TfZq0C1filYrNU0rfQQM20rCQ==", 1317671976), S.d("O3hb7A==", 1973251107));
      LABEL_COLORS.put(S.d("a2Bh01riMMJDLc8kqdb2K/Z9kTawQByb2RAA0Q/c", -370984594), S.d("iTfWUQ==", -1420414824));
      LABEL_COLORS.put(S.d("3rSXBMPaC5Sh0PHUOYMrD4tlA/BBW4LUpnCgiw==", 463325883), S.d("eWDvmQ==", -811181457));
      LABEL_COLORS.put(S.d("55IJNkL3EzFkEpVXot4=", -1027853151), S.d("WvAJiQ==", 553957086));
      LABEL_COLORS.put(S.d("WVvwkedIIw39rxr2xNU=", 205726199), S.d("a6nK2Q==", -131645818));
      LABEL_COLORS.put(S.d("VUbVO/kLQek=", -1067513095), S.d("Ps39vg==", -2099351668));
   }
}
