package com.snowy.z;

import com.snowy.auth.S;
import java.awt.Color;
import java.util.LinkedHashMap;
import java.util.Map;

public final class Recovered_3w {
   public static final char COLOR_SYMBOL = '§';
   private static final String CODE_CHARS = S.d("diH7dWyEXbkuqp6JG9Q8+j1IP8YaG3iCY6ZUDn4+yImrk7OA4AcAD9fxgqA=", -266900625);
   private static final String[] TIER_COLORS = new String[]{
      S.d("hlctMg==", 1102936696),
      S.d("K2Y98Q==", 1752678146),
      S.d("5SfCEQ==", 1071822177),
      S.d("vt1c7w==", 1838191709),
      S.d("IQbLaA==", 567944543),
      S.d("rMqQQg==", 1608404873),
      S.d("/Nz73w==", -265688140),
      S.d("Y7bY/w==", 775093517),
      S.d("4N9vlA==", 1037050844),
      S.d("H9KNEg==", -287169600)
   };
   private static final double[] FKDR_THRESHOLDS = new double[]{100.0, 50.0, 30.0, 20.0, 10.0, 7.0, 5.0, 3.0, 1.0, 0.0};
   private static final double[] WLR_THRESHOLDS = new double[]{30.0, 15.0, 9.0, 6.0, 3.0, 2.1, 1.5, 0.9, 0.3, 0.0};
   private static final double[] WS_THRESHOLDS = new double[]{500.0, 300.0, 200.0, 100.0, 75.0, 50.0, 25.0, 10.0, 5.0, 0.0};
   public static final String RAINBOW = S.d("H67hAnNvQO21x0Xom0M=", -1245824441);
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
            && S.d("hAu5g1c5ZSUO2rm9XHlVxnxmxJarzDUHvogMjlTLRtuPhchnm69L4srMaY0=", 544191108).indexOf(Character.toLowerCase(var1[var2 + 1])) > -1) {
            var1[var2] = 167;
            var1[var2 + 1] = Character.toLowerCase(var1[var2 + 1]);
         }
      }

      return new String(var1);
   }

   public static String strip(String var0) {
      return var0 == null ? null : var0.replaceAll(S.d("gYPfgfuWXpzmdgn8ZyhpqGXiUG3VGOku4/rebBtgOvDvvA==", -195000624), "");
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
         return color(S.d("nNPGVw==", 751485189)) + var4;
      } else if (var5 > 14400000L) {
         return color(S.d("GmkG2Q==", -950692612)) + var4;
      } else if (var5 > 9000000L) {
         return color(S.d("IYFIjg==", -2024928895)) + var4;
      } else if (var5 > 7200000L) {
         return color(S.d("6P1lig==", -266311555)) + var4;
      } else if (var5 > 1200000L) {
         return color(S.d("Npu5/Q==", -166747871)) + var4;
      } else if (var5 > 600000L) {
         return color(S.d("XjYYAQ==", -636353421)) + var4;
      } else if (var5 > 300000L) {
         return color(S.d("XsxNfA==", -1981299367)) + var4;
      } else {
         return var5 > 150000L ? color(S.d("uJs6Vg==", 903550535)) + var4 : color(S.d("QT/mPg==", -1305635247)) + var4;
      }
   }

   public static String getPingColor(String var0) {
      if (var0.isEmpty()) {
         return "";
      } else {
         int var1 = Integer.parseInt(var0);
         if (var1 > 300) {
            return S.d("Kr9klA==", 1079740223) + var1;
         } else if (var1 > 200) {
            return S.d("NlblWA==", 1229177161) + var1;
         } else if (var1 > 170) {
            return S.d("0U7pQw==", -215944938) + var1;
         } else {
            return var1 > 120 ? S.d("2fjhzw==", -550612446) + var1 : S.d("PFm8iA==", -2007080543) + var1;
         }
      }
   }

   public static String getGapColor(String var0) {
      int var1 = Recovered_3l.parseGapDays(var0);
      if (var1 <= 10) {
         return S.d("ums3nA==", -1311712406);
      } else if (var1 <= 30) {
         return S.d("vfBP8Q==", -1046737717);
      } else if (var1 <= 60) {
         return S.d("zHe1zA==", 972650141);
      } else {
         return var1 <= 100 ? S.d("z1RuCQ==", 1594298728) : S.d("cYiTlg==", 1195530876);
      }
   }

   public static String getSeenColor(int var0) {
      if (var0 > 5) {
         return S.d("KUFLxA==", 1074109623) + var0;
      } else if (var0 > 3) {
         return S.d("aDBOAw==", -248251480) + var0;
      } else {
         return var0 > 1 ? S.d("+f2dIA==", 510153093) + var0 : S.d("e00evg==", 296119268) + var0;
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
      if (var2.equals(S.d("XvnOd5qLYWs4UdpGAvM=", -576638128))) {
         return getChroma(1L, var1);
      }

      int[] var3 = GRADIENTS.get(var2);
      if (var3 != null) {
         return var1 << 24 | var3[0];
      }

      if (var2.startsWith(S.d("Cdc=", -706345301))) {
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
      if (var0 != null && var0.trim().equalsIgnoreCase(S.d("mReYMkLdW3pxqhtTYWU=", -2025504034))) {
         return S.d("2U8t3y7qx04CMooVFCM=", 962067959);
      }

      if (gradient(var0) != null) {
         return var0.trim().toLowerCase();
      }

      Integer var1 = parseColour(var0, 0);
      return var1 == null ? null : String.format(S.d("RzDSrtHmtccfUw==", -1191196383), var1 & 16777215);
   }

   public static String hueToColour(int var0) {
      return var0 >= 360 ? S.d("wS3473vf4YgFUO9Ahac=", 1840519285) : String.format(S.d("uZSYZocxfE2yUw==", -388706718), getHueRGB(var0, 0) & 16777215);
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
      GRADIENTS.put(S.d("bVQY1Bui7eNJdA==", 449862729), new int[]{6016762, 16099768, 16777215, 16099768, 6016762});
      GRADIENTS.put(S.d("tXabWViXG0Z6Vg==", 1647132276), new int[]{16758731, 16774648, 16758731});
      GRADIENTS.put(S.d("ck7Cd1gPlj/D7JuMUkjuAw==", 1238200218), new int[]{11832575, 15590399, 11832575});
      GRADIENTS.put(S.d("8TFfcWtdTjw=", -47317225), new int[]{7270594, 15269878, 7270594});
      GRADIENTS.put(S.d("mBXaur3ZqQsB707Y", -1294227089), new int[]{16765562, 16747109, 16740241});
   }
}
