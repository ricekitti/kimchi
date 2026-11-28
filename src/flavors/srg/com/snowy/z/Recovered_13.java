package com.snowy.z;

import com.snowy.auth.S;
import java.util.HashMap;
import java.util.Map;

public final class Recovered_13 {
   private static final Map<String, String> LABEL_COLORS = new HashMap<>();

   private Recovered_13() {
   }

   public static String capitalizeWords(String var0) {
      String[] var1 = var0.split(S.d("kJA=", 365783144));
      StringBuilder var2 = new StringBuilder();

      for (String var6 : var1) {
         if (var6.length() > 0) {
            var2.append(Character.toUpperCase(var6.charAt(0)));
            var2.append(var6.substring(1));
            var2.append(S.d("CMA=", -669060616));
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
         if (var8.startsWith(S.d("2r8=", -116357214))) {
            var8 = var8.substring(1).trim();
         }

         if (var7.startsWith(S.d("ZUfUi5BYTwEx7PmGFgvQymFN", -483181866))) {
            String[] var9 = var7.substring(9).trim().split(S.d("GeV4H+OT", 242456570));
            if (var9.length >= 3 && S.d("SLP5gxm9", 784225649).equalsIgnoreCase(var9[var9.length - 1])) {
               var4 = var9[0];
               var5 = var9[1];
            }
         } else if (var7.startsWith(S.d("15+HvQWMglZjD46A", 1383879430))) {
            String var13 = var7.substring(6).trim();
            if (var13.contains(S.d("uawGbhpZ", 198882839))) {
               String[] var10 = var13.split(S.d("M2VKnBV1", 610049752), 2);
               String[] var11 = var10[0].trim().split(S.d("FQD9yChO", 271274163));
               if (var11.length >= 2 && S.d("UVb5ML6I", -786235971).equalsIgnoreCase(var11[1])) {
                  var5 = var11[0];
               }

               var6 = var10[1].trim();
            } else {
               String[] var14 = var13.split(S.d("QX2UxvAa", 1903102538));
               if (var14.length >= 2 && S.d("FAWr/Wzp", -896414912).equalsIgnoreCase(var14[1])) {
                  var5 = var14[0];
               }
            }
         }

         if (!var8.isEmpty()) {
            var6 = var6.isEmpty() ? var8 : var6 + S.d("qCRan/YG", -522901367) + var8;
         }
      }

      String var12 = LABEL_COLORS.getOrDefault(var3, S.d("7aWhPA==", 415598121));
      return (var12
            + var3
            + S.d("0HO1Jg==", 1648806395)
            + (var4.isEmpty() ? "" : S.d("pXMPquMdCQTOMPiOGEooRg==", 1336464196) + var4)
            + (var6.isEmpty() ? "" : S.d("5acCcooC6732HP7q1QE=", -1402533735) + var6)
            + (var5.isEmpty() ? "" : S.d("tE3OdoYvGT+hisyB", -2107520197) + var5 + S.d("nytyMeL7", -1475939892)))
         .trim();
   }

   static {
      LABEL_COLORS.put(S.d("95B3Ckdht6QwaJaS", -213051955), S.d("ainXRg==", 156387873));
      LABEL_COLORS.put(S.d("nwjCLIsNxGQQYtH5wHILt79K2o9nn41gAh+DWPBf", 2139643672), S.d("GJH6gg==", 1436348480));
      LABEL_COLORS.put(S.d("FyZi8+5+++7OYYweQTYDJpOXjDfzMTBp", 1278044129), S.d("AXC1LQ==", 1479143906));
      LABEL_COLORS.put(S.d("CN/B2Bqu4PWOW5YaHB0BQA3q8LrylFuD4CGIo+jJbbU+Ow==", 2087346169), S.d("qT/DAA==", 573626070));
      LABEL_COLORS.put(S.d("GGh/30Epv9J6r4WaFND247r9rXDLMRIRiWr/Q18s", 799207976), S.d("6gQggw==", -27027109));
      LABEL_COLORS.put(S.d("UR6R+ZJcONr/EcOtniDlmyif2tHIxybHyDq90g==", 1232173906), S.d("lyWoAA==", 249628761));
      LABEL_COLORS.put(S.d("5HhqrP6q+MY2wkbxKsM=", 1856627372), S.d("sUmCRQ==", 614545210));
      LABEL_COLORS.put(S.d("MKAJlhHsJ87wWh8Kyw4=", -843940042), S.d("mXSS7w==", 274331766));
      LABEL_COLORS.put(S.d("FV+pFTUfAYc=", 1443690207), S.d("TablHw==", 451574543));
   }
}
