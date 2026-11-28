package com.snowy.z;

import com.snowy.auth.S;
import java.util.HashMap;
import java.util.Map;

public final class Recovered_12 {
   private static final Map<String, String> LABEL_COLORS = new HashMap<>();

   private Recovered_12() {
   }

   public static String capitalizeWords(String var0) {
      String[] var1 = var0.split(S.d("HgA=", -145143664));
      StringBuilder var2 = new StringBuilder();

      for (String var6 : var1) {
         if (var6.length() > 0) {
            var2.append(Character.toUpperCase(var6.charAt(0)));
            var2.append(var6.substring(1));
            var2.append(S.d("0jQ=", 731256209));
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
         if (var8.startsWith(S.d("eVQ=", -816676640))) {
            var8 = var8.substring(1).trim();
         }

         if (var7.startsWith(S.d("NhHaI12v241SyVJ2SphjU81K", -16463689))) {
            String[] var9 = var7.substring(9).trim().split(S.d("OLsKGfUQ", -1535808689));
            if (var9.length >= 3 && S.d("qnAXOeeO", 971941385).equalsIgnoreCase(var9[var9.length - 1])) {
               var4 = var9[0];
               var5 = var9[1];
            }
         } else if (var7.startsWith(S.d("b0rT36tcUPCg0z5W", -933038620))) {
            String var13 = var7.substring(6).trim();
            if (var13.contains(S.d("2LO73+jo", 671751558))) {
               String[] var10 = var13.split(S.d("C71OL7gN", 887090144), 2);
               String[] var11 = var10[0].trim().split(S.d("Nu7Hztwh", -691055678));
               if (var11.length >= 2 && S.d("dpW5wdyv", -1631799113).equalsIgnoreCase(var11[1])) {
                  var5 = var11[0];
               }

               var6 = var10[1].trim();
            } else {
               String[] var14 = var13.split(S.d("gWuFMee0", -1161119612));
               if (var14.length >= 2 && S.d("1cDxPaZ3", 1134415202).equalsIgnoreCase(var14[1])) {
                  var5 = var14[0];
               }
            }
         }

         if (!var8.isEmpty()) {
            var6 = var6.isEmpty() ? var8 : var6 + S.d("P0BGWNAG", 2135628317) + var8;
         }
      }

      String var12 = LABEL_COLORS.getOrDefault(var3, S.d("fkhglw==", -543245102));
      return (var12
            + var3
            + S.d("2Ew4Rw==", -799739654)
            + (var4.isEmpty() ? "" : S.d("fi5nvuGrfa1bfR+GkdQg6w==", 556865615) + var4)
            + (var6.isEmpty() ? "" : S.d("yvvKTijrvbWFrnmJrNw=", 2047614528) + var6)
            + (var5.isEmpty() ? "" : S.d("weWJJH7YyYOk9z6e", 1247593219) + var5 + S.d("IYyL2nFW", -602863254)))
         .trim();
   }

   static {
      LABEL_COLORS.put(S.d("OiuJ4PFafate+wJd", 503409666), S.d("nuHNMw==", 373701709));
      LABEL_COLORS.put(S.d("bQhFdSGe5OJRmIaESC6jOn/0gcYvKoA4VyJnN00d", -864931695), S.d("6ibzDQ==", 2051088868));
      LABEL_COLORS.put(S.d("vxSRd+bDs6klEPhs0MTr9qIoKWYC0PLV", -1476549512), S.d("OxaOlw==", 1294513109));
      LABEL_COLORS.put(S.d("n/D5VBq/TIkvvP62mVAuCEOpZ9rbt9kYyBRlgx1NRxTPeg==", -221727582), S.d("BY36Lw==", 1407024023));
      LABEL_COLORS.put(S.d("/I4ukMvfKpNCy7jk3Bl1deqyCpwgX+/owSKvm9GD", -661940134), S.d("7sRDzw==", 962176911));
      LABEL_COLORS.put(S.d("sZGj9SbSR5aPWK8t0k91R6SbgfSsf0I9WhNXHA==", -1879482399), S.d("XSL+Jw==", 1723392426));
      LABEL_COLORS.put(S.d("jUUthl2yw24n2M6h27w=", 1571238714), S.d("CH3NPQ==", 2038260804));
      LABEL_COLORS.put(S.d("0WhcEP+OwuGKJnZOA6o=", 982848091), S.d("Vr+6bg==", -482194612));
      LABEL_COLORS.put(S.d("ax+gLtBQSuE=", -1620938723), S.d("A11rbw==", -1938382067));
   }
}
