package com.snowy.z;

import com.snowy.auth.S;
import java.awt.Color;
import java.util.LinkedHashMap;
import java.util.Map;

public final class Recovered_3w {
   public static final char COLOR_SYMBOL = '§';
   private static final String CODE_CHARS = S.d("a8oPAWoh5eOkoVMyYriBdBhSQq7HGLvdMFfElhKQwzxo1HbfCyas+07WRfE=", 232726543);
   private static final String[] TIER_COLORS = new String[]{
      S.d("0VkA/g==", -1954711927),
      S.d("NJIp5Q==", 712512140),
      S.d("KAyxjQ==", -1822747170),
      S.d("9PnzTQ==", 411399660),
      S.d("dGAtjQ==", 1456899219),
      S.d("3H40SA==", 258951042),
      S.d("he2veQ==", -2100015439),
      S.d("QlQLIQ==", 875184694),
      S.d("doz1mg==", 1465071890),
      S.d("3qg7dQ==", -1550690222)
   };
   private static final double[] FKDR_THRESHOLDS = new double[]{100.0, 50.0, 30.0, 20.0, 10.0, 7.0, 5.0, 3.0, 1.0, 0.0};
   private static final double[] WLR_THRESHOLDS = new double[]{30.0, 15.0, 9.0, 6.0, 3.0, 2.1, 1.5, 0.9, 0.3, 0.0};
   private static final double[] WS_THRESHOLDS = new double[]{500.0, 300.0, 200.0, 100.0, 75.0, 50.0, 25.0, 10.0, 5.0, 0.0};
   public static final String RAINBOW = S.d("qgXZYAW2fI3Qudz2aWw=", -1318290228);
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
            && S.d("f85kAxHe7IkhkmAOPbxJf7I+z0ihWlNf0TybWrsId+ep00JxodoVsMMhBnU=", -190165187).indexOf(Character.toLowerCase(var1[var2 + 1])) > -1) {
            var1[var2] = 167;
            var1[var2 + 1] = Character.toLowerCase(var1[var2 + 1]);
         }
      }

      return new String(var1);
   }

   public static String strip(String var0) {
      return var0 == null ? null : var0.replaceAll(S.d("k+wbK365W7QrSJahdZAzUYc98GivB2oLLxcJv/NbCYyS1Q==", -90139215), "");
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
         return color(S.d("CE+MOg==", 2108938896)) + var4;
      } else if (var5 > 14400000L) {
         return color(S.d("XWoEWA==", 1742796723)) + var4;
      } else if (var5 > 9000000L) {
         return color(S.d("UzlvLA==", -160884291)) + var4;
      } else if (var5 > 7200000L) {
         return color(S.d("lBbC2A==", -1617220842)) + var4;
      } else if (var5 > 1200000L) {
         return color(S.d("csqReQ==", -524470157)) + var4;
      } else if (var5 > 600000L) {
         return color(S.d("Yw3Xtg==", 1808590953)) + var4;
      } else if (var5 > 300000L) {
         return color(S.d("qgBSQA==", 649258399)) + var4;
      } else {
         return var5 > 150000L ? color(S.d("83I6rA==", -1659722639)) + var4 : color(S.d("g7bKWg==", -1475635717)) + var4;
      }
   }

   public static String getPingColor(String var0) {
      if (var0.isEmpty()) {
         return "";
      } else {
         int var1 = Integer.parseInt(var0);
         if (var1 > 300) {
            return S.d("RIyCAg==", 526492725) + var1;
         } else if (var1 > 200) {
            return S.d("DyZNEA==", -1184933789) + var1;
         } else if (var1 > 170) {
            return S.d("r+5BrA==", 2123282852) + var1;
         } else {
            return var1 > 120 ? S.d("1+U0Xw==", -1138077794) + var1 : S.d("AyiPzA==", 1077671759) + var1;
         }
      }
   }

   public static String getGapColor(String var0) {
      int var1 = Recovered_3k.parseGapDays(var0);
      if (var1 <= 10) {
         return S.d("YnpPCw==", 175206780);
      } else if (var1 <= 30) {
         return S.d("T1l6dA==", -645340911);
      } else if (var1 <= 60) {
         return S.d("0aUxRA==", -1450692226);
      } else {
         return var1 <= 100 ? S.d("H1McyQ==", -95893344) : S.d("+xQDQA==", -152449705);
      }
   }

   public static String getSeenColor(int var0) {
      if (var0 > 5) {
         return S.d("/OPX6w==", 1188589648) + var0;
      } else if (var0 > 3) {
         return S.d("iZY//g==", 919804945) + var0;
      } else {
         return var0 > 1 ? S.d("9jckmw==", 1105562520) + var0 : S.d("G2o/hA==", 709596316) + var0;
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
      if (var2.equals(S.d("27f5l9GJtXd44tcEoJM=", 1576244252))) {
         return getChroma(1L, var1);
      }

      int[] var3 = GRADIENTS.get(var2);
      if (var3 != null) {
         return var1 << 24 | var3[0];
      }

      if (var2.startsWith(S.d("f7I=", -346632444))) {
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
      if (var0 != null && var0.trim().equalsIgnoreCase(S.d("9mvTSKU+O9dn1YxYk3M=", -155878594))) {
         return S.d("f1YsdgKvzo5vFFdQRbw=", 1424661427);
      }

      if (gradient(var0) != null) {
         return var0.trim().toLowerCase();
      }

      Integer var1 = parseColour(var0, 0);
      return var1 == null ? null : String.format(S.d("Y0ktFlMbWBrq1g==", -1976347763), var1 & 16777215);
   }

   public static String hueToColour(int var0) {
      return var0 >= 360 ? S.d("rqaPTdVHI8uettWUjC8=", 63110748) : String.format(S.d("7FMCOjvDFZ4JNQ==", -936971640), getHueRGB(var0, 0) & 16777215);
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
      GRADIENTS.put(S.d("WwpE/JAumsI73A==", -615711935), new int[]{6016762, 16099768, 16777215, 16099768, 6016762});
      GRADIENTS.put(S.d("yFWgn/xFw+hgGQ==", 421950620), new int[]{16758731, 16774648, 16758731});
      GRADIENTS.put(S.d("01b/em0rqdytbi38GiOzjw==", 1925260185), new int[]{11832575, 15590399, 11832575});
      GRADIENTS.put(S.d("DbICAsUtmuA=", -1929260407), new int[]{7270594, 15269878, 7270594});
      GRADIENTS.put(S.d("TTgiwzaUjnydcHJm", -1928188571), new int[]{16765562, 16747109, 16740241});
   }
}
