package com.snowy.z;

import com.snowy.auth.S;
import java.awt.Color;
import java.util.LinkedHashMap;
import java.util.Map;

public final class Recovered_3w {
   public static final char COLOR_SYMBOL = '§';
   private static final String CODE_CHARS = S.d("+Y8sprx9puD6SD+Z3Mg0v7lcAMVEIu5gu54sBSXrQepswb/CFgmwNhvj4uk=", 585000925);
   private static final String[] TIER_COLORS = new String[]{
      S.d("gyNTUg==", 193009368),
      S.d("nbUQxQ==", 1737395891),
      S.d("DbiFTA==", -2078179382),
      S.d("mCm2fA==", -413560550),
      S.d("bvGTPg==", -1818879178),
      S.d("bP2wyA==", 679479335),
      S.d("9lLtCQ==", -706673470),
      S.d("5funSA==", 1835500633),
      S.d("ukRifw==", -1150045187),
      S.d("yceZDw==", 500907321)
   };
   private static final double[] FKDR_THRESHOLDS = new double[]{100.0, 50.0, 30.0, 20.0, 10.0, 7.0, 5.0, 3.0, 1.0, 0.0};
   private static final double[] WLR_THRESHOLDS = new double[]{30.0, 15.0, 9.0, 6.0, 3.0, 2.1, 1.5, 0.9, 0.3, 0.0};
   private static final double[] WS_THRESHOLDS = new double[]{500.0, 300.0, 200.0, 100.0, 75.0, 50.0, 25.0, 10.0, 5.0, 0.0};
   public static final String RAINBOW = S.d("Y5k7PZVK81wp8SZ+B/M=", -1141403304);
   private static final Map<String, int[]> GRADIENTS = new LinkedHashMap<>();

   private Recovered_3w() {
   }

   public static String color(String var0) {
      if (var0 == null) {
         return null;
      }

      char[] var1 = var0.toCharArray();

      for (int var2 = 0; var2 < var1.length - 1; var2++) {
         if (var1[var2] == '&'
            && S.d("XRyOMDcH/LOH+FmyaftxtFcWAxgn/QE5pXfPuFExb9l6ZwP6gPou7LpO9Zo=", -35819051).indexOf(Character.toLowerCase(var1[var2 + 1])) > -1) {
            var1[var2] = 167;
            var1[var2 + 1] = Character.toLowerCase(var1[var2 + 1]);
         }
      }

      return new String(var1);
   }

   public static String strip(String var0) {
      return var0 == null ? null : var0.replaceAll(S.d("1CRKRXgnQx9axRo9YCBsRG53rlcFn1s+x4h84qJuiRIKLw==", -994131089), "");
   }

   public static String formatDoubleStr(double var0) {
      return var0 % 1.0 == 0.0 ? String.valueOf((int)var0) : String.valueOf(var0);
   }

   public static String getFkdrColor(String var0) {
      return tierColor(Double.parseDouble(var0), FKDR_THRESHOLDS, var0);
   }

   public static String getWlrColor(String var0) {
      return tierColor(Double.parseDouble(var0), WLR_THRESHOLDS, var0);
   }

   private static String tierColor(double var0, double[] var2, String var3) {
      for (int var4 = 0; var4 < var2.length; var4++) {
         if (var0 >= var2[var4]) {
            return color(TIER_COLORS[var4]) + var3;
         }
      }

      return color(TIER_COLORS[TIER_COLORS.length - 1]) + var3;
   }

   public static String getWinstreakColor(String var0) {
      if (var0.isEmpty()) {
         return "";
      }

      int var1 = Integer.parseInt(var0);
      return tierColor(var1, WS_THRESHOLDS, String.valueOf(var1));
   }

   public static String getSessionColor(long var0, long var2, String var4) {
      long var5 = var2 - var0;
      if (var5 > 21600000L) {
         return color(S.d("V4qcBA==", 1514737292)) + var4;
      } else if (var5 > 14400000L) {
         return color(S.d("+oQk8w==", -1802950800)) + var4;
      } else if (var5 > 9000000L) {
         return color(S.d("Jx4W5g==", 384581430)) + var4;
      } else if (var5 > 7200000L) {
         return color(S.d("ZX/vCQ==", 500350819)) + var4;
      } else if (var5 > 1200000L) {
         return color(S.d("Ign5eA==", -1393005620)) + var4;
      } else if (var5 > 600000L) {
         return color(S.d("C4O8Uw==", 208460274)) + var4;
      } else if (var5 > 300000L) {
         return color(S.d("2VbDNQ==", -1599561801)) + var4;
      } else {
         return var5 > 150000L ? color(S.d("4C76PQ==", 822691036)) + var4 : color(S.d("onjsgA==", -930230908)) + var4;
      }
   }

   public static String getPingColor(String var0) {
      if (var0.isEmpty()) {
         return "";
      } else {
         int var1 = Integer.parseInt(var0);
         if (var1 > 300) {
            return S.d("279z7Q==", 1563312703) + var1;
         } else if (var1 > 200) {
            return S.d("fhGGmA==", -112741925) + var1;
         } else if (var1 > 170) {
            return S.d("16Xd7Q==", 1253513440) + var1;
         } else {
            return var1 > 120 ? S.d("IXzh1g==", -1159501707) + var1 : S.d("YRFWcw==", -278008176) + var1;
         }
      }
   }

   public static String getGapColor(String var0) {
      int var1 = Recovered_3k.parseGapDays(var0);
      if (var1 <= 10) {
         return S.d("7PtfpQ==", -1308346591);
      } else if (var1 <= 30) {
         return S.d("F4/qbg==", 608850967);
      } else if (var1 <= 60) {
         return S.d("kKSKyg==", 368641566);
      } else {
         return var1 <= 100 ? S.d("/uxtag==", -242484135) : S.d("MJru3Q==", 1988772436);
      }
   }

   public static String getSeenColor(int var0) {
      if (var0 > 5) {
         return S.d("UuxBOA==", -1187834741) + var0;
      } else if (var0 > 3) {
         return S.d("I+8CfA==", 2137902381) + var0;
      } else {
         return var0 > 1 ? S.d("6SDYIg==", 998943149) + var0 : S.d("Wo/ntQ==", 1665070881) + var0;
      }
   }

   public static int getChroma(long var0, int var2) {
      float var3 = (float)(System.currentTimeMillis() % (15000L / var0)) / (15000.0F / (float)var0);
      Color var4 = Color.getHSBColor(var3, 1.0F, 1.0F);
      return var2 << 24 | var4.getRed() << 16 | var4.getGreen() << 8 | var4.getBlue();
   }

   public static int[] gradient(String var0) {
      return var0 == null ? null : GRADIENTS.get(var0.trim().toLowerCase());
   }

   public static Integer parseColour(String var0, int var1) {
      if (var0 == null) {
         return null;
      }

      String var2 = var0.trim().toLowerCase();
      if (var2.equals(S.d("3n5YfyZAZGjCVZSQjKQ=", 1845430190))) {
         return getChroma(1L, var1);
      }

      int[] var3 = GRADIENTS.get(var2);
      if (var3 != null) {
         return var1 << 24 | var3[0];
      }

      if (var2.startsWith(S.d("m4c=", -924213966))) {
         var2 = var2.substring(1);
      }

      if (var2.length() == 3) {
         var2 = "" + var2.charAt(0) + var2.charAt(0) + var2.charAt(1) + var2.charAt(1) + var2.charAt(2) + var2.charAt(2);
      }

      if (var2.length() != 6) {
         return null;
      }

      try {
         return var1 << 24 | Integer.parseInt(var2, 16);
      } catch (NumberFormatException var5) {
         return null;
      }
   }

   public static String normaliseColour(String var0) {
      if (var0 != null && var0.trim().equalsIgnoreCase(S.d("3/l3wSiSVPUi8cmIICo=", -29484832))) {
         return S.d("Wy56s6Yp+INFgUjwk0Q=", 428617449);
      }

      if (gradient(var0) != null) {
         return var0.trim().toLowerCase();
      }

      Integer var1 = parseColour(var0, 0);
      return var1 == null ? null : String.format(S.d("srxL4pdiqbAWBA==", 1981092001), var1 & 16777215);
   }

   public static String hueToColour(int var0) {
      return var0 >= 360 ? S.d("q/e9UrOXDsX4qMlD0nc=", 387182997) : String.format(S.d("SuMl3T1A9jXhzQ==", -79549843), getHueRGB(var0, 0) & 16777215);
   }

   public static int getHueRGB(float var0, int var1) {
      if (var0 == 0.0F) {
         return new Color(0, 0, 0, var1).getRGB();
      }

      if (var0 == 360.0F) {
         return getChroma(1L, var1);
      }

      Color var2 = Color.getHSBColor(var0 / 360.0F, 1.0F, 1.0F);
      return var1 << 24 | var2.getRed() << 16 | var2.getGreen() << 8 | var2.getBlue();
   }

   static {
      GRADIENTS.put(S.d("qtlsVoSMlgyWEg==", -1866271324), new int[]{6016762, 16099768, 16777215, 16099768, 6016762});
      GRADIENTS.put(S.d("cX6tmCrWi9Rhmg==", 795325681), new int[]{16758731, 16774648, 16758731});
      GRADIENTS.put(S.d("XC/8HsUPakkNoEH2iyNRAQ==", 713090730), new int[]{11832575, 15590399, 11832575});
      GRADIENTS.put(S.d("EsEjKn72N9E=", 1311827811), new int[]{7270594, 15269878, 7270594});
      GRADIENTS.put(S.d("K9MCz51s1S9sysDX", 551487420), new int[]{16765562, 16747109, 16740241});
   }
}
