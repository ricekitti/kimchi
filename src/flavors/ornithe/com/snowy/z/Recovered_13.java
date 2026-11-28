package com.snowy.z;

import com.snowy.auth.S;
import java.util.HashMap;
import java.util.Map;

public final class Recovered_13 {
   private static final Map<String, String> LABEL_COLORS = new HashMap<>();

   private Recovered_13() {
   }

   public static String capitalizeWords(String var0) {
      String[] var1 = var0.split(S.d("Kdg=", -1100339757));
      StringBuilder var2 = new StringBuilder();

      for (String var6 : var1) {
         if (var6.length() > 0) {
            var2.append(Character.toUpperCase(var6.charAt(0)));
            var2.append(var6.substring(1));
            var2.append(S.d("tnc=", 527273339));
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
         if (var8.startsWith(S.d("mcA=", 1762336307))) {
            var8 = var8.substring(1).trim();
         }

         if (var7.startsWith(S.d("dPLT+CG/YlYpxEns+/W8UeMQ", 176877190))) {
            String[] var9 = var7.substring(9).trim().split(S.d("x8D4Ry89", -1745032404));
            if (var9.length >= 3 && S.d("ejjZOOCR", -1422607758).equalsIgnoreCase(var9[var9.length - 1])) {
               var4 = var9[0];
               var5 = var9[1];
            }
         } else if (var7.startsWith(S.d("LbFNzi2LUUMp9ezB", 1286386222))) {
            String var13 = var7.substring(6).trim();
            if (var13.contains(S.d("5i5XzQgM", 1307198822))) {
               String[] var10 = var13.split(S.d("lphfQ+N/", 1447568247), 2);
               String[] var11 = var10[0].trim().split(S.d("k6X8AfE5", -2009152297));
               if (var11.length >= 2 && S.d("cioeYLA5", -713856531).equalsIgnoreCase(var11[1])) {
                  var5 = var11[0];
               }

               var6 = var10[1].trim();
            } else {
               String[] var14 = var13.split(S.d("cL+BQwpi", -1204980491));
               if (var14.length >= 2 && S.d("JzXGKfPY", 1398999969).equalsIgnoreCase(var14[1])) {
                  var5 = var14[0];
               }
            }
         }

         if (!var8.isEmpty()) {
            var6 = var6.isEmpty() ? var8 : var6 + S.d("sWbqkT7H", 2029980679) + var8;
         }
      }

      String var12 = LABEL_COLORS.getOrDefault(var3, S.d("do4/0w==", 1203378593));
      return (var12
            + var3
            + S.d("KObw0A==", -38553277)
            + (var4.isEmpty() ? "" : S.d("YR0D/0XeRHD6uYNxljTccg==", 1785074182) + var4)
            + (var6.isEmpty() ? "" : S.d("cvlILBHmlU5PpUFoWN8=", -283296779) + var6)
            + (var5.isEmpty() ? "" : S.d("cuB4l/ThocIzNE5V", -2099309215) + var5 + S.d("7GYk5oT0", -872046361)))
         .trim();
   }

   static {
      LABEL_COLORS.put(S.d("0iVruzVbCZZ0+GTX", 154147057), S.d("cRYocw==", -1612368030));
      LABEL_COLORS.put(S.d("R9Iwed9/rgyPH9cJrWyQuX+g3odMSmG/G7uyi0Wc", -1052401330), S.d("2do53Q==", 1851925588));
      LABEL_COLORS.put(S.d("Vz12IitUAmK/NcmxbptuPd6/Dt5g+Bmi", 1558109539), S.d("WJcKoA==", 1418654028));
      LABEL_COLORS.put(S.d("nT4HGrOcRNdr5XxETZ0K4rh1nEB3uLlBss87+pBjaJboVg==", -482623497), S.d("X1l1CQ==", 624254576));
      LABEL_COLORS.put(S.d("E32x4NJmMPg1ZkHGdcYp77UfsM16Hkn5jYDJit5s", -1180662253), S.d("xyS9tA==", -1264195165));
      LABEL_COLORS.put(S.d("xl9JutyLXICJ6hG2ArbXI465LL3it1Beg6EAWg==", -1526463745), S.d("sdgBvA==", -1997948313));
      LABEL_COLORS.put(S.d("ZN7GbbIH7TX10V02IY0=", -1268736330), S.d("+IX/5g==", 958349634));
      LABEL_COLORS.put(S.d("fOJ4g03KAFA4zHKyOMQ=", -233225731), S.d("OmdRFA==", 641575611));
      LABEL_COLORS.put(S.d("AF9ONysxXco=", -734854272), S.d("GfaMAA==", 1546164508));
   }
}
