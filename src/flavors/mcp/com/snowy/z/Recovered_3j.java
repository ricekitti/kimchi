package com.snowy.z;

import com.snowy.auth.S;
import java.awt.Color;
import java.util.LinkedHashMap;
import java.util.Map;

public final class Recovered_3j {
   public static final char COLOR_SYMBOL = '§';
   private static final String CODE_CHARS = S.d("ZsnTyebEhcw7jAopIixat3orzM577tK3Le6Cp+9QMVeyR4bI1d87l/AG/jw=", 184681276);
   private static final String[] TIER_COLORS = new String[]{
      S.d("u6Lr+w==", -136391962),
      S.d("QXlHZQ==", -1926222528),
      S.d("/JWDtg==", -2144910288),
      S.d("DAR/pQ==", 1116845170),
      S.d("/iDS2A==", -1089715562),
      S.d("5HZ+/w==", -570113512),
      S.d("qFgV6w==", -1468283180),
      S.d("p+d9bA==", 568943855),
      S.d("wbET5g==", -909562933),
      S.d("SLVZ+Q==", 826222331)
   };
   private static final double[] FKDR_THRESHOLDS = new double[]{100.0, 50.0, 30.0, 20.0, 10.0, 7.0, 5.0, 3.0, 1.0, 0.0};
   private static final double[] WLR_THRESHOLDS = new double[]{30.0, 15.0, 9.0, 6.0, 3.0, 2.1, 1.5, 0.9, 0.3, 0.0};
   private static final double[] WS_THRESHOLDS = new double[]{500.0, 300.0, 200.0, 100.0, 75.0, 50.0, 25.0, 10.0, 5.0, 0.0};
   public static final String RAINBOW = S.d("7/zkaa/QwxD5D5oEBCs=", 1079596164);
   private static final Map<String, int[]> GRADIENTS = new LinkedHashMap<>();

   private Recovered_3j() {
   }

   public static String color(String var0) {
      if (var0 == null) {
         return null;
      }

      char[] var1 = var0.toCharArray();

      for (int var2 = 0; var2 < var1.length - 1; var2++) {
         if (var1[var2] == '&'
            && S.d("oyq8Qc7WxYD7bO6jBh6QxUPcMc7ERZ3Bs8rq3npRzrzDB0o/N4T7+J3YonU=", -413894310).indexOf(Character.toLowerCase(var1[var2 + 1])) > -1) {
            var1[var2] = 167;
            var1[var2 + 1] = Character.toLowerCase(var1[var2 + 1]);
         }
      }

      return new String(var1);
   }

   public static String strip(String var0) {
      return var0 == null ? null : var0.replaceAll(S.d("jOLhyVVvHgKIrTmShpT+rwHeAq74ITY2tzyiNRkp0CAJLQ==", -1035731777), "");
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
         return color(S.d("iD1PLw==", 1931471868)) + var4;
      } else if (var5 > 14400000L) {
         return color(S.d("57xbFQ==", 2124219053)) + var4;
      } else if (var5 > 9000000L) {
         return color(S.d("TuZP6A==", 861666191)) + var4;
      } else if (var5 > 7200000L) {
         return color(S.d("lMOWDQ==", 399118441)) + var4;
      } else if (var5 > 1200000L) {
         return color(S.d("eUReyw==", -1715964457)) + var4;
      } else if (var5 > 600000L) {
         return color(S.d("3/vvgw==", 1073097777)) + var4;
      } else if (var5 > 300000L) {
         return color(S.d("0SEWUw==", -1826405339)) + var4;
      } else {
         return var5 > 150000L ? color(S.d("qFACAA==", 1060347753)) + var4 : color(S.d("z638Cw==", 2031665979)) + var4;
      }
   }

   public static String getPingColor(String var0) {
      if (var0.isEmpty()) {
         return "";
      } else {
         int var1 = Integer.parseInt(var0);
         if (var1 > 300) {
            return S.d("jlNJHA==", 850525613) + var1;
         } else if (var1 > 200) {
            return S.d("XLi+/g==", -157125266) + var1;
         } else if (var1 > 170) {
            return S.d("qOLECg==", 999961355) + var1;
         } else {
            return var1 > 120 ? S.d("tgfgrw==", -557869376) + var1 : S.d("P1vNhg==", -517321775) + var1;
         }
      }
   }

   public static String getGapColor(String var0) {
      int var1 = Recovered_3m.parseGapDays(var0);
      if (var1 <= 10) {
         return S.d("nz0nsQ==", 1483654864);
      } else if (var1 <= 30) {
         return S.d("vq0cVQ==", -199983170);
      } else if (var1 <= 60) {
         return S.d("sNywOQ==", 973349579);
      } else {
         return var1 <= 100 ? S.d("SUCFeg==", 1626788771) : S.d("u6Nzlg==", 2073647561);
      }
   }

   public static String getSeenColor(int var0) {
      if (var0 > 5) {
         return S.d("W7295g==", 380153791) + var0;
      } else if (var0 > 3) {
         return S.d("FFSbOg==", -498233292) + var0;
      } else {
         return var0 > 1 ? S.d("ttI4Og==", 1924720203) + var0 : S.d("PFMoVA==", -1321739470) + var0;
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
      if (var2.equals(S.d("1MDOaToVpRdetfK5OaU=", -1760811753))) {
         return getChroma(1L, var1);
      }

      int[] var3 = GRADIENTS.get(var2);
      if (var3 != null) {
         return var1 << 24 | var3[0];
      }

      if (var2.startsWith(S.d("TB4=", -1142306008))) {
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
      if (var0 != null && var0.trim().equalsIgnoreCase(S.d("9fc93qD7bZc64beZMV0=", 1205173803))) {
         return S.d("+I0HoEefOY4Xs8iLjTA=", -33590073);
      }

      if (gradient(var0) != null) {
         return var0.trim().toLowerCase();
      }

      Integer var1 = parseColour(var0, 0);
      return var1 == null ? null : String.format(S.d("DWClkofOaQfpuw==", 71886535), var1 & 16777215);
   }

   public static String hueToColour(int var0) {
      return var0 >= 360 ? S.d("STIqH4IdrXwHbMmEgIc=", 327793231) : String.format(S.d("6C/Sq2DlCsPmWg==", -1659694798), getHueRGB(var0, 0) & 16777215);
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
      GRADIENTS.put(S.d("dF1u0PFwGNV6Xw==", 578020777), new int[]{6016762, 16099768, 16777215, 16099768, 6016762});
      GRADIENTS.put(S.d("nfIS1zvB2mkJAA==", -207386183), new int[]{16758731, 16774648, 16758731});
      GRADIENTS.put(S.d("H0daC/G78Ya8c7wWNss10g==", -1771279385), new int[]{11832575, 15590399, 11832575});
      GRADIENTS.put(S.d("/XYbCUS14Gk=", 1425586143), new int[]{7270594, 15269878, 7270594});
      GRADIENTS.put(S.d("GGI/YODkM3rYSMGz", -1569205847), new int[]{16765562, 16747109, 16740241});
   }
}
