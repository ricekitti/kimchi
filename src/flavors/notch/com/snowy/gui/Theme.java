package com.snowy.gui;

import com.snowy.Snowy;
import com.snowy.auth.S;
import com.snowy.util.Gradient;
import java.awt.Color;
import java.util.Arrays;

public final class Theme {
   static final int BASE_HUE = 210;
   static final String SNOW = S.d("K+J3MF2myBw=", 1228899199);
   static final String BLUSH = S.d("YwLxMLcBWQrLSg==", 82359564);
   static final String TRANS = S.d("6VG4U3V73E6Qew==", -1424147171);
   static final String LAVENDER = S.d("LODUckqXZyBDoRoPlEUCRA==", 621667504);
   static final String MINT = S.d("SyGbUDxhkbk=", -2106457375);
   static final String SUNSET = S.d("VrveurSGzTE7aBlY", -606383358);
   static final String DREAM = S.d("Rlgz4ZxxE3mLhA==", -1758829694);
   static final String NIGHT = S.d("NLd3cm/+Ytl3lA==", -1666224285);
   static final String CUSTOM = S.d("M3OlZNXYkTpOn+YL", -178552178);
   static final String[] NAMES = new String[]{
      S.d("1wqjfRVAiLE=", 154981267),
      S.d("VeZe/04liGBZhw==", 1570350992),
      S.d("iMy1pQDLmo+qRQ==", 1133996795),
      S.d("ag90V0OQ1O6KPp0G+PDqvw==", -1717849744),
      S.d("6hcp431DxkI=", -780049831),
      S.d("Odn5K9vREvbBMlCN", -2030573494),
      S.d("nCPfHRqSuBdPhg==", -863715872),
      S.d("0N1sNtejFypexg==", 276270519),
      S.d("gpe7IysFHTrfynUc", 1168847506)
   };
   private static int[] customStops = new int[]{-10701825, -7353345, -36975};
   private static final int FLAG_BLUE = -10760454;
   private static final int FLAG_PINK = -677448;
   private static final int FLAG_WHITE = -1;
   private static final int[] FLAG = new int[]{-10760454, -677448, -1, -677448, -10760454};
   private static final int BLUSH_PINK = -18485;
   private static final int BLUSH_WHITE = -2568;
   private static final int[] SNOW_PALETTE = new int[]{
      1879048192,
      -12742698,
      -1,
      -401532896,
      -14997709,
      -5646593,
      -13865818,
      587202559,
      -1510918,
      -8549738,
      -10701825,
      -7353345,
      -13023918,
      -722433,
      -16052202,
      -267380704,
      -233431512,
      -14009780,
      -15920358,
      -15064274,
      -14471364,
      -14932431,
      -14405313,
      -722433
   };
   private static final int[] BLUSH_PALETTE = new int[]{
      1879048192,
      -739640,
      -12966864,
      -400813032,
      -14016988,
      -11812,
      -2520413,
      587202559,
      -2568,
      -5729381,
      -18485,
      -13864,
      -12701642,
      -1,
      -15594481,
      -266726890,
      -233040872,
      -739640,
      -15462895,
      -14411233,
      -13753816,
      -14542560,
      -13885401,
      -1
   };
   private static final int[] LAVENDER_PALETTE = new int[]{
      1879048192,
      -4944641,
      -14805712,
      -401206496,
      -14541520,
      -2504705,
      -8758332,
      587202559,
      -725249,
      -6910040,
      -4944641,
      -3296257,
      -13225914,
      -1,
      -15856618,
      -266988768,
      -233303004,
      -10860912,
      -15725288,
      -14673362,
      -14015936,
      -14804436,
      -14147016,
      -1
   };
   private static final int[] MINT_PALETTE = new int[]{
      1879048192,
      -10493003,
      -15848928,
      -401663465,
      -15325665,
      -5704232,
      -13722504,
      587202559,
      -1048584,
      -8019818,
      -9506622,
      -6359594,
      -13746632,
      -1,
      -16117232,
      -267445737,
      -233825256,
      -13734312,
      -16051183,
      -15326177,
      -14798806,
      -15391970,
      -14864857,
      -1
   };
   private static final int[] SUNSET_PALETTE = new int[]{
      1879048192,
      -30107,
      -14019570,
      -400813552,
      -14018026,
      -13917,
      -2531254,
      587202559,
      -2836,
      -5729654,
      -36975,
      -24396,
      -12702166,
      -1,
      -15594742,
      -266595824,
      -232909806,
      -7717328,
      -15463413,
      -14280683,
      -13623268,
      -14412012,
      -13754854,
      -1
   };
   private static final int[] TRANS_PALETTE = new int[]{
      1879048192,
      -10760454,
      -15458258,
      -401335772,
      -14801358,
      -677448,
      -12677192,
      587202559,
      -1,
      -7563613,
      -677448,
      -677448,
      -12958896,
      -1,
      -15986408,
      -267249630,
      -233432026,
      -12947832,
      -15854822,
      -14932944,
      -14274498,
      -14932944,
      -14274496,
      -1
   };
   private static final int[] DREAM_PALETTE = new int[]{
      1913917472,
      -21036,
      -13753280,
      -401140954,
      -14410444,
      -1582337,
      -7703864,
      587202559,
      -659201,
      -6383950,
      -3557633,
      -5317377,
      -13095350,
      -1,
      -15791592,
      -266923226,
      -233303256,
      -11648908,
      -15660002,
      -14542030,
      -13884606,
      -14804942,
      -14147272,
      -1
   };
   private static final int[] NIGHT_PALETTE = new int[]{
      2047478036,
      -8491084,
      -15002074,
      -401929966,
      -15396322,
      -4344622,
      -11121794,
      553648127,
      -1645584,
      -8093802,
      -7635516,
      -5332264,
      -14278348,
      -1053194,
      -16317168,
      -267712238,
      -234026218,
      -13357494,
      -16251375,
      -15462115,
      -14936024,
      -15593440,
      -15067610,
      -1
   };
   static int SCREEN_TINT;
   static int HEADER;
   static int HEADER_TEXT;
   static int BODY;
   static int SECTION;
   static int SECTION_TEXT;
   static int MODULE_ON;
   static int HOVER;
   static int TEXT;
   static int TEXT_DIM;
   static int ACCENT;
   static int ACCENT_TEXT;
   static int OFF;
   static int KNOB;
   static int FIELD;
   static int TOOLTIP_BG;
   static int WINDOW;
   static int WINDOW_BORDER;
   static int TAB_BAR;
   static int TAB;
   static int TAB_HOVER;
   static int CARD;
   static int CARD_HEADER;
   static final int CLASH = -10166;
   static int TITLE;
   private static String appliedTheme;
   private static int appliedHue = Integer.MIN_VALUE;
   private static final double FLOW_LENGTH = 160.0;
   private static final double FLOW_TIME = 5600.0;
   private static float spanX0;
   private static float spanY0;
   private static float spanX1 = 1.0F;
   private static float spanY1 = 1.0F;
   private static final long BLEND_MS = 350L;
   private static int[] fromGui;
   private static int[] fromEdge;
   private static int fromWindow;
   private static long changedAt;
   private static int[] cachedGui;
   private static int[] cachedEdge;
   private static int cachedGuiKey;
   private static int cachedEdgeKey;

   private Theme() {
   }

   static void apply(GuiConfig var0) {
      apply(var0.theme(), var0.hue(), var0.customColours());
   }

   static void apply(String var0, int var1) {
      apply(var0, var1, customStops);
   }

   static void apply(String var0, int var1, int[] var2) {
      boolean var3 = S.d("uv9tAfCWYCU3OkY5", 535821593).equals(var0) && var2 != null && !Arrays.equals(var2, customStops);
      if (!var0.equals(appliedTheme) || S.d("z2GVz6AIpoM=", 1655340222).equals(var0) && var1 != appliedHue || var3) {
         if (var2 != null && var2.length > 0) {
            customStops = var2;
         }

         if (appliedTheme != null) {
            fromGui = blendNow(guiStopsRaw(), fromGui);
            fromEdge = blendNow(edgeStopsRaw(), fromEdge);
            fromWindow = guiWindow();
            changedAt = System.currentTimeMillis();
         }

         appliedTheme = var0;
         appliedHue = var1;
         int[] var4;
         if (S.d("GIpHCcw1YVmLGg==", -925484671).equals(var0)) {
            var4 = BLUSH_PALETTE;
         } else if (S.d("JcdukX0XRoYjFw==", -650854529).equals(var0)) {
            var4 = TRANS_PALETTE;
         } else if (S.d("p5C8up5rsWFVjV+Xep466A==", 879160728).equals(var0)) {
            var4 = LAVENDER_PALETTE;
         } else if (S.d("fGaV6K+DX78=", 318739282).equals(var0)) {
            var4 = MINT_PALETTE;
         } else if (S.d("4geNd3gInWMey9f5", -1013242475).equals(var0)) {
            var4 = SUNSET_PALETTE;
         } else if (S.d("Wyj5bPxRNapLqA==", 77822637).equals(var0)) {
            var4 = DREAM_PALETTE;
         } else if (S.d("2Y8df/k/7kPqvg==", -408684499).equals(var0)) {
            var4 = NIGHT_PALETTE;
         } else if (S.d("ryTQ5snttv2nhMXO", -618870146).equals(var0)) {
            var4 = (int[])SNOW_PALETTE.clone();
            int var5 = customStops[0] | 0xFF000000;
            int var6 = (customStops.length > 1 ? customStops[1] : customStops[0]) | 0xFF000000;
            var4[1] = var5;
            var4[5] = var6;
            var4[6] = mix(var5, -16777216, 0.25F);
            var4[10] = var5;
            var4[11] = var6;
         } else {
            float var7 = (var1 - 210) / 360.0F;
            var4 = new int[SNOW_PALETTE.length];

            for (int var8 = 0; var8 < var4.length; var8++) {
               var4[var8] = var8 == var4.length - 1 ? SNOW_PALETTE[var8] : turn(SNOW_PALETTE[var8], var7);
            }
         }

         SCREEN_TINT = var4[0];
         HEADER = var4[1];
         HEADER_TEXT = var4[2];
         BODY = var4[3];
         SECTION = var4[4];
         SECTION_TEXT = var4[5];
         MODULE_ON = var4[6];
         HOVER = var4[7];
         TEXT = var4[8];
         TEXT_DIM = var4[9];
         ACCENT = var4[10];
         ACCENT_TEXT = var4[11];
         OFF = var4[12];
         KNOB = var4[13];
         FIELD = var4[14];
         TOOLTIP_BG = var4[15];
         WINDOW = var4[16];
         WINDOW_BORDER = var4[17];
         TAB_BAR = var4[18];
         TAB = var4[19];
         TAB_HOVER = var4[20];
         CARD = var4[21];
         CARD_HEADER = var4[22];
         TITLE = var4[23];
      }
   }

   static int flow(double var0, long var2) {
      double var4 = var0 / 160.0 - var2 / 5600.0;
      var4 -= Math.floor(var4);
      if (S.d("U7g0oUnqDu57Pg==", 1297693474).equals(appliedTheme)) {
         int[] var8 = new int[]{-10760454, -677448, -1, -677448};
         return cycle(var8, var4);
      }

      if (S.d("bQ9qo6FMW4K7TGKv", 1400195125).equals(appliedTheme)) {
         return cycle(customStops, var4);
      }

      int[] var6 = S.d("qxZ//4XmT9bdkQ==", 1246435736).equals(appliedTheme)
         ? new int[]{-2568, -18485}
         : (
            S.d("NLXZ7vSj1clrTOTDhe0mJg==", -823230360).equals(appliedTheme)
               ? new int[]{-1186817, -4944641}
               : (
                  S.d("tTCbcJqLQrU=", -1848369186).equals(appliedTheme)
                     ? new int[]{-1507338, -9506622}
                     : (
                        S.d("AjU6H2RYY9NQADRa", -1156733809).equals(appliedTheme)
                           ? new int[]{-11654, -36975}
                           : (
                              S.d("LEyMqX/EtUE3Mw==", -179184499).equals(appliedTheme)
                                 ? new int[]{-4988673, -3296001}
                                 : (
                                    S.d("+BFBSNesSIUzsQ==", 1062139312).equals(appliedTheme)
                                       ? new int[]{-3160340, -5925154}
                                       : new int[]{ACCENT_TEXT | 0xFF000000, ACCENT | 0xFF000000}
                                 )
                           )
                     )
               )
         );
      return mix(var6[0], var6[1], (float)(0.5 - 0.5 * Math.cos(var4 * Math.PI * 2.0)));
   }

   static int listText(int var0, long var1) {
      if (!S.d("iHfLri4/Fhw8gQ==", -832160469).equals(appliedTheme) && !S.d("XGD5TZpWSg7p/uMG", -504173851).equals(appliedTheme)) {
         int[] var3 = S.d("ri7NQlN2QldRQg==", -2105484105).equals(appliedTheme)
            ? new int[]{-2568, -18485}
            : (
               S.d("me4JDMw9GWcZuHdC05Tm3w==", -1534022100).equals(appliedTheme)
                  ? new int[]{-1186817, -4944641}
                  : (
                     S.d("38GEyahAACM=", -1078090560).equals(appliedTheme)
                        ? new int[]{-1507338, -9506622}
                        : (
                           S.d("YzRUvZFUaXGgDI6Y", -1915287835).equals(appliedTheme)
                              ? new int[]{-11654, -36975}
                              : (
                                 S.d("3ceWwo+a1TqKZg==", -44304897).equals(appliedTheme)
                                    ? new int[]{-4988673, -3296001}
                                    : (S.d("pwnWWPDaQ1Itkg==", -696145702).equals(appliedTheme) ? new int[]{-3160340, -5925154} : null)
                              )
                        )
                  )
            );
         if (var3 != null) {
            double var4 = 0.5 + 0.5 * Math.sin(var1 / 900.0 - var0 * 0.45);
            return mix(var3[0], var3[1], (float)var4);
         } else {
            return ACCENT | 0xFF000000;
         }
      } else {
         return flow(var0 * 18.0, var1);
      }
   }

   static void span(float var0, float var1, float var2, float var3) {
      spanX0 = var0;
      spanY0 = var1;
      spanX1 = var2;
      spanY1 = var3;
   }

   public static int[] stops() {
      if (S.d("9AoS1D3YpLDjUw==", -1938809976).equals(appliedTheme)) {
         return new int[]{-10760454, -677448, -1, -677448, -10760454};
      } else if (S.d("aML+dJ1A0KY12YJs", 1217982423).equals(appliedTheme)) {
         return loop(customStops);
      } else if (S.d("m7epRmw4Iyf/7g==", 1204265997).equals(appliedTheme)) {
         return new int[]{-18485, -2568, -18485};
      } else if (S.d("K0HUjwUBhYKZt8CMcu9IJA==", 5612306).equals(appliedTheme)) {
         return new int[]{-4944641, -1186817, -4944641};
      } else if (S.d("Lb7OzQLYeH8=", 604663497).equals(appliedTheme)) {
         return new int[]{-9506622, -1507338, -9506622};
      } else {
         return S.d("JdxI0Bpn2M9oX7TT", 1434075377).equals(appliedTheme)
            ? new int[]{-11654, -30107, -36975}
            : new int[]{ACCENT_TEXT | 0xFF000000, ACCENT | 0xFF000000, ACCENT_TEXT | 0xFF000000};
      }
   }

   static boolean trans() {
      return S.d("l9RPWJ0bAwP/YQ==", -299477490).equals(appliedTheme);
   }

   private static float blendT() {
      float var0 = Math.min(1.0F, (float)(System.currentTimeMillis() - changedAt) / 350.0F);
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   private static int[] blendNow(int[] var0, int[] var1) {
      float var2 = blendT();
      if (var1 != null && !(var2 >= 1.0F)) {
         int[] var3 = new int[var0.length];

         for (int var4 = 0; var4 < var0.length; var4++) {
            float var5 = var0.length == 1 ? 0.0F : (float)var4 / (var0.length - 1);
            var3[var4] = Gradient.mix(Gradient.at(var1, var5) | 0xFF000000, var0[var4] | 0xFF000000, var2);
         }

         return var3;
      } else {
         return var0;
      }
   }

   private static int stateKey() {
      int var0 = appliedTheme == null ? 0 : appliedTheme.hashCode();
      var0 = var0 * 31 + appliedHue;
      var0 = var0 * 31 + System.identityHashCode(customStops);
      return var0 * 31 + (int)changedAt;
   }

   private static boolean animating() {
      return System.currentTimeMillis() - changedAt < 350L;
   }

   static int[] previewStops(String var0) {
      if (S.d("7MzwIGdPlMoCFw==", 2064964347).equals(var0)) {
         return new int[]{-10760454, -677448, -1, -677448, -10760454};
      } else if (!S.d("Vb+vHrnrh3pzCgOB", -1646430327).equals(var0)) {
         int[] var4 = paletteFor(var0);
         return new int[]{var4[1] | 0xFF000000, var4[10] | 0xFF000000, var4[11] | 0xFF000000};
      } else {
         int[] var1 = customStops;
         int var2 = (var1 != null && var1.length > 0 ? var1[0] : -18485) | 0xFF000000;
         int var3 = (var1 != null && var1.length > 1 ? var1[1] : (var1 != null && var1.length > 0 ? var1[0] : -2568)) | 0xFF000000;
         return new int[]{var2, var3};
      }
   }

   private static int[] paletteFor(String var0) {
      if (S.d("uHJadV0ec1Axvg==", 396722922).equals(var0)) {
         return BLUSH_PALETTE;
      } else if (S.d("qk0morZwHL3+VbIN0UpyPg==", -1592739145).equals(var0)) {
         return LAVENDER_PALETTE;
      } else if (S.d("70gig8c8TUQ=", -1055914689).equals(var0)) {
         return MINT_PALETTE;
      } else if (S.d("2H2CgZUMz3+s0LTf", -1441959892).equals(var0)) {
         return SUNSET_PALETTE;
      } else if (S.d("R04MylujPyFXUg==", 668400332).equals(var0)) {
         return DREAM_PALETTE;
      } else if (S.d("qFciolhbN38aqA==", -1686615926).equals(var0)) {
         return NIGHT_PALETTE;
      } else {
         return S.d("3lm45BGatOrNyw==", -2018416126).equals(var0) ? TRANS_PALETTE : SNOW_PALETTE;
      }
   }

   static int[] guiStops() {
      if (cachedGui == null || animating() || cachedGuiKey != stateKey()) {
         cachedGui = blendNow(guiStopsRaw(), fromGui);
         cachedGuiKey = stateKey();
      }

      return cachedGui;
   }

   static int[] edgeStops() {
      if (cachedEdge == null || animating() || cachedEdgeKey != stateKey()) {
         cachedEdge = blendNow(edgeStopsRaw(), fromEdge);
         cachedEdgeKey = stateKey();
      }

      return cachedEdge;
   }

   private static int[] guiStopsRaw() {
      if (S.d("Li+Sda8FSixRWw==", -1198620575).equals(appliedTheme)) {
         return new int[]{-8403988, -1471560};
      } else {
         return S.d("/gG7POol3gqUFia1", -2117922290).equals(appliedTheme) ? loop(customStops) : stops();
      }
   }

   private static int[] edgeStopsRaw() {
      return S.d("hdFqDdejkbXKBQ==", 1127450200).equals(appliedTheme) ? new int[]{-8403988, -1471560, -593160, -1471560, -8403988} : stops();
   }

   static int sceneTint() {
      if (S.d("71UFWm1/++iaBw==", 1980652815).equals(appliedTheme)) {
         return 0;
      }

      int[] var0 = stops();
      int var1 = S.d("7ZreTQtAD0zTHY64", 1325638463).equals(appliedTheme) ? var0[1] : ACCENT;
      return mix(var1 | 0xFF000000, -1, 0.2F);
   }

   static int guiWindow() {
      int var0 = S.d("7Ns904J09dn9nw==", -1208833055).equals(appliedTheme) ? -15330768 : WINDOW | 0xFF000000;
      float var1 = blendT();
      return fromWindow != 0 && !(var1 >= 1.0F) ? Gradient.mix(fromWindow | 0xFF000000, var0, var1) : var0;
   }

   static void fill(int var0, int var1, int var2, int var3) {
      Gradient.rect(var0, var1, var2, var3, spanX0, spanY0, spanX1, spanY1, stops(), 255);
   }

   static int accentAt(float var0, float var1) {
      return Gradient.at(stops(), Gradient.along(spanX0, spanY0, spanX1, spanY1, var0, var1));
   }

   public static int window() {
      return WINDOW;
   }

   public static int accent() {
      return ACCENT | 0xFF000000;
   }

   public static int text() {
      return TEXT;
   }

   public static int textDim() {
      return TEXT_DIM;
   }

   public static void refresh() {
      Snowy var0 = Snowy.instance;
      if (var0 != null && var0.getGuiConfig() != null) {
         apply(var0.getGuiConfig());
      }
   }

   static int listEdge(int var0, long var1) {
      if (S.d("Z/nth2MQtMpt7w==", -1276651514).equals(appliedTheme)) {
         return -18485;
      } else {
         return !S.d("C8T2d4ZK7VwQDqzHfkYEXg==", 354125140).equals(appliedTheme)
               && !S.d("Y7kQynhnpTw=", -1104983126).equals(appliedTheme)
               && !S.d("rYpkyMX2ozCgZNfX", -545326134).equals(appliedTheme)
            ? listText(var0, var1)
            : ACCENT | 0xFF000000;
      }
   }

   private static int cycle(int[] var0, double var1) {
      if (var0.length <= 1) {
         return var0[0] | 0xFF000000;
      }

      double var3 = var1 * var0.length;
      int var5 = (int)var3;
      float var6 = (float)(var3 - var5);
      var6 = var6 * var6 * (3.0F - 2.0F * var6);
      return mix(var0[var5 % var0.length] | 0xFF000000, var0[(var5 + 1) % var0.length] | 0xFF000000, var6);
   }

   private static int[] loop(int[] var0) {
      if (var0.length == 1) {
         return new int[]{var0[0] | 0xFF000000, var0[0] | 0xFF000000};
      }

      int[] var1 = new int[var0.length + 1];

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1[var2] = var0[var2] | 0xFF000000;
      }

      var1[var0.length] = var0[0] | 0xFF000000;
      return var1;
   }

   private static int mix(int var0, int var1, float var2) {
      int var3 = Math.round((var0 >> 16 & 0xFF) + ((var1 >> 16 & 0xFF) - (var0 >> 16 & 0xFF)) * var2);
      int var4 = Math.round((var0 >> 8 & 0xFF) + ((var1 >> 8 & 0xFF) - (var0 >> 8 & 0xFF)) * var2);
      int var5 = Math.round((var0 & 0xFF) + ((var1 & 0xFF) - (var0 & 0xFF)) * var2);
      return 0xFF000000 | var3 << 16 | var4 << 8 | var5;
   }

   private static int turn(int var0, float var1) {
      float[] var2 = Color.RGBtoHSB(var0 >> 16 & 0xFF, var0 >> 8 & 0xFF, var0 & 0xFF, null);
      float var3 = var2[0] + var1;
      var3 -= (float)Math.floor(var3);
      int var4 = Color.HSBtoRGB(var3, var2[1], var2[2]) & 16777215;
      return var0 & 0xFF000000 | var4;
   }

   static {
      apply(S.d("iwVyhJtgESk=", 2093201668), 210);
   }
}
