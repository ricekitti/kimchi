package com.snowy.z;

import com.snowy.auth.S;
import java.awt.Color;

final class Recovered_1a {
   static final String[] HALO_COLOURS = new String[]{
      S.d("T0HJ44ZE2kE=", -1085905577),
      S.d("+3LfDfLKvDBv6A==", -1390620461),
      S.d("jXIsO/1f90Y=", -1812115457),
      S.d("YuukZHWKLMdxBdrg4wDqoH0ahpc=", -1114910823),
      S.d("0Z5lWLllNpCD2WJcGzE=", -1936474706)
   };
   static final String[] WING_COLOURS = new String[]{
      S.d("Bupw1KOEkKAvog==", 1277053833),
      S.d("XKkFudAILFoO5w==", 6053429),
      S.d("UyZXZf50PJM=", 375740377),
      S.d("3ACBuBhokN8=", 349576137),
      S.d("ZdzvBzLHM/+kAULA7szzMxvG0ls=", -594880507)
   };
   static final String[] EAR_COLOURS = new String[]{
      S.d("3Sojt5Bh0/I72Q==", -821860835),
      S.d("qfktTkXJpocTVg==", -7703951),
      S.d("skxa9tHSe126xa1S", 364027189),
      S.d("D6BHGH7pRsU=", 1872968526),
      S.d("sxm8RCFF2NBQuQ==", 46827870),
      S.d("a+J09lTShzs=", 681561970)
   };
   static final String[] CAT_BREEDS = new String[]{
      S.d("B++wifF2/h4tUhdL", 1906508476),
      S.d("kcRShklNWSTw+QL+yUY=", -1445870844),
      S.d("eJ5cEZl86ZiF12qOh8A=", 1343832637),
      S.d("OZ2bgoVJfAUHVjjTOZq3wJJrCEptv8wq", -1321144777),
      S.d("NjU8uXF+k7O/2Y/Y", -1390764294),
      S.d("fz6K1oruqxK0jA==", -2110991779),
      S.d("GRgns/jnkETaaQ==", 1776158287),
      S.d("p3HBj6+gKSWsX1ycaFGa2BMQTKfuUcqV8QrwklkgD+DuKA==", -2138170350)
   };
   static final String[] BUNNY_BREEDS = new String[]{
      S.d("4MafuiW8XeXFNzP7VBCm5lIk6jjf+A==", -1074587089),
      S.d("LbUd/DYHG9ZO+Q==", -2061059223),
      S.d("5GBu63N/GXCjRg==", -1504649098),
      S.d("P2sTMUHbPqE=", -951502552),
      S.d("0Q3gthk4oEEfHg==", -1899946155),
      S.d("BM2hTYGzzHc=", 2005624989)
   };
   private static final int EYE_SHINE = -1;
   private static final int BLUSH = -25164;
   private static final int NOSE = -886120;
   static final int EYES_OPEN = 0;
   static final int EYES_BLINK = 1;
   static final int EYES_HAPPY = 2;
   static final int EYES_SLEEP = 3;
   static int eyes = 0;
   static final Recovered_2e.Painter Z_PAINTER = new Recovered_2e.Painter() {
      @Override
      public int colour(String var1, int var2, float var3, float var4, float var5) {
         return -1772801;
      }

      @Override
      public String key() {
         return S.d("ozo=", -1772163119);
      }
   };

   private Recovered_1a() {
   }

   static int haloSwatch(String var0) {
      if (S.d("6df7XXInZ0AWP7YvSfA=", 1401172422).equals(var0)) {
         return 0;
      } else {
         return S.d("UCKNAfeFhFTcMw==", 1023380882).equals(var0)
            ? -526
            : (S.d("0SVW24dw6+w=", 158715661).equals(var0) ? -15654 : (S.d("mSboLPN4IUKggLxjf6M1cXOaBFU=", 1063494349).equals(var0) ? -3872513 : -10138));
      }
   }

   static int wingSwatch(String var0) {
      if (S.d("z6m2N2yFUFlrTA==", 694464135).equals(var0)) {
         return -13882829;
      } else if (S.d("dJRJ8nQQtGQ=", 83815705).equals(var0)) {
         return -667541;
      } else if (S.d("r1wBn/qViRM=", 341837535).equals(var0)) {
         return -15655;
      } else {
         return S.d("JlvCjrepWNd+Gt5T64o51ACfOtQ=", 110641747).equals(var0) ? -4923649 : -460548;
      }
   }

   static int earSwatch(String var0) {
      if (S.d("VCPtja+hTf5PaA==", -701045857).equals(var0)) {
         return -592655;
      } else if (S.d("WHnmiEvKceEn5beW", -2131482396).equals(var0)) {
         return -1336758;
      } else if (S.d("IVKMMErCokg=", 606655986).equals(var0)) {
         return -6446163;
      } else if (S.d("4BCwbRH0/N6kQw==", -1608675341).equals(var0)) {
         return -7445948;
      } else {
         return S.d("A5JyhtyRoFI=", 660735054).equals(var0) ? -16428 : -13751245;
      }
   }

   private static int scale(int var0, float var1) {
      return var0 & 0xFF000000
         | Math.min(255, Math.round((var0 >> 16 & 0xFF) * var1)) << 16
         | Math.min(255, Math.round((var0 >> 8 & 0xFF) * var1)) << 8
         | Math.min(255, Math.round((var0 & 0xFF) * var1));
   }

   private static int mix(int var0, int var1, float var2) {
      var2 = Math.max(0.0F, Math.min(1.0F, var2));
      int var3 = Math.round((var0 >> 16 & 0xFF) * (1.0F - var2) + (var1 >> 16 & 0xFF) * var2);
      int var4 = Math.round((var0 >> 8 & 0xFF) * (1.0F - var2) + (var1 >> 8 & 0xFF) * var2);
      int var5 = Math.round((var0 & 0xFF) * (1.0F - var2) + (var1 & 0xFF) * var2);
      return 0xFF000000 | var3 << 16 | var4 << 8 | var5;
   }

   private static boolean near(float var0, float var1) {
      return Math.abs(var0 - var1) < 0.3F;
   }

   private static boolean in(float var0, float var1, float var2) {
      return var0 > var1 && var0 < var2;
   }

   private static float hash(String var0, float var1, float var2, float var3, float var4) {
      int var5 = (int)Math.floor(var1 / var4) * 73856093 ^ (int)Math.floor(var2 / var4) * 19349663 ^ (int)Math.floor(var3 / var4) * 83492791 ^ var0.hashCode();
      var5 ^= var5 >>> 13;
      var5 *= 1540483477;
      var5 ^= var5 >>> 15;
      return (var5 & 65535) / 65535.0F;
   }

   private static int fur(int var0, String var1, float var2, float var3, float var4) {
      return scale(var0, 0.95F + 0.09F * hash(var1 + S.d("COk=", -1269348660), var2, var3, var4, 1.0F));
   }

   private static Recovered_2e.Part root(String var0) {
      Recovered_2e.Part var1 = new Recovered_2e.Part(var0, 0.0F, 0.0F, 0.0F);
      var1.scale = 0.5F;
      var1.ao = S.d("/SFzRjq0", 989217200).equals(var0) || S.d("56eEaEYqhnjnLg==", -325324032).equals(var0);
      return var1;
   }

   static Recovered_2e.Part halo() {
      Recovered_2e.Part var0 = root(S.d("3IyETFcqO4k=", 1235347792));
      var0.glow = true;
      byte var1 = 28;
      float var2 = 9.5F;

      for (int var3 = 0; var3 < var1; var3++) {
         double var4 = (Math.PI * 2) * var3 / var1;
         float var6 = (float)(Math.cos(var4) * var2);
         float var7 = (float)(Math.sin(var4) * var2);
         var0.box(var6 - 1.3F, -1.0F, var7 - 1.3F, 2.6F, 2.0F, 2.6F);
      }

      return var0;
   }

   static Recovered_2e.Painter haloPainter(final String var0) {
      return new Recovered_2e.Painter() {
         @Override
         public int colour(String var1, int var2, float var3, float var4, float var5) {
            if (S.d("iVb6VPSOcF4Gog4cIVA=", -173957911).equals(var0)) {
               float var7 = (float)(Math.atan2(var5, var3) / (Math.PI * 2)) + (float)(System.currentTimeMillis() % 4000L) / 4000.0F;
               return Color.HSBtoRGB(var7 - (float)Math.floor(var7), 0.45F, 1.0F) | 0xFF000000;
            } else {
               int var6 = S.d("XuZy43Y4gaxGNA==", 1201196829).equals(var0)
                  ? -526
                  : (
                     S.d("EJRUS9nBE1o=", -1635574165).equals(var0)
                        ? -15654
                        : (S.d("Aahzl3PlxfgGkSzEiDQDvkMm7t4=", 1948575013).equals(var0) ? -3872513 : -10138)
                  );
               return var2 == 0 ? Recovered_1a.mix(var6, -1, 0.45F) : (var2 == 1 ? Recovered_1a.scale(var6, 0.9F) : var6);
            }
         }

         @Override
         public String key() {
            return S.d("kJPBNdcZo82N6Bv3tdY=", 1194833894).equals(var0) ? null : S.d("Cc+ix0Q28eipqQ==", 440451755) + var0;
         }
      };
   }

   static Recovered_2e.Part wing(boolean var0) {
      Recovered_2e.Part var1 = root(S.d("vfg3okmmSiM=", -731683823));
      var1.px = var0 ? -1.5F : 1.5F;
      var1.py = 2.5F;
      var1.pz = 2.2F;
      float var2 = var0 ? -1.0F : 1.0F;
      Recovered_2e.Part var3 = var1.child(new Recovered_2e.Part(S.d("CTR+xcDw/5coFFDX3Ds=", 783616504), 0.0F, 0.0F, 0.0F));
      var3.rz = -22.0F * var2;
      float[][] var4 = new float[][]{
         {0.0F, -3.0F, 0.0F, 22.0F, 4.0F, 2.0F},
         {-1.0F, 1.0F, 0.25F, 23.0F, 5.0F, 1.5F},
         {19.0F, -6.0F, 0.0F, 4.0F, 4.0F, 2.0F},
         {21.0F, -8.0F, 0.0F, 3.0F, 3.0F, 2.0F}
      };

      for (float[] var8 : var4) {
         var3.box(var0 ? -var8[0] - var8[3] : var8[0], var8[1], var8[2], var8[3], var8[4], var8[5]);
      }

      byte var12 = 7;

      for (int var13 = 0; var13 < var12; var13++) {
         float var14 = 1.5F + var13 * 3.2F;
         float var15 = 11.0F + var13 * 2.3F;
         float var9 = 22.0F - var13 * 5.5F;
         Recovered_2e.Part var10 = var3.child(new Recovered_2e.Part(S.d("ZBXBKTLYYFDKSfvWjqU=", 878867621), var2 * var14, 4.5F, 0.0F));
         var10.rz = var2 * var9;
         var10.box(-2.2F, 0.0F, 0.3F, 4.4F, var15, 1.2F);
         var10.box(-1.4F, var15, 0.3F, 2.8F, 1.0F, 1.2F);
         if (var13 < var12 - 1) {
            Recovered_2e.Part var11 = var3.child(new Recovered_2e.Part(S.d("3NSuEAEI7BddE1G/NKk=", 450200673), var2 * (var14 + 1.6F), 4.5F, 0.0F));
            var11.rz = var2 * (var9 - 2.75F);
            var11.box(-2.0F, 0.0F, 1.3F, 4.0F, var15 * 0.85F, 0.8F);
         }
      }

      return var1;
   }

   static Recovered_2e.Painter wingPainter(final String var0) {
      final int var1;
      final int var2;
      if (S.d("IKeNyJ0MI1ch9Q==", -1904837488).equals(var0)) {
         var1 = -13882829;
         var2 = -11188610;
      } else if (S.d("3SgiLvNlgI0=", 1758016068).equals(var0)) {
         var1 = -667541;
         var2 = -3132;
      } else if (S.d("EPPrGLJN0nI=", 100105276).equals(var0)) {
         var1 = -15655;
         var2 = -5390;
      } else if (S.d("R/CkvrqxbHC5uv1lknAnaXwbC9w=", 1816299522).equals(var0)) {
         var1 = -4923649;
         var2 = -1378561;
      } else {
         var1 = -460548;
         var2 = -2694401;
      }

      return new Recovered_2e.Painter() {
         @Override
         public int colour(String var1x, int var2x, float var3, float var4, float var5) {
            if (S.d("HXcebKs5c8OfDWvC3Iw=", -198445550).equals(var1x)) {
               int var6 = Recovered_1a.mix(var1, var2, var4 / 24.0F);
               return var3 < -1.5F ? Recovered_1a.scale(var6, 0.84F) : var6;
            } else if (!(var4 > 1.0F)) {
               return var2x == 0 ? Recovered_1a.mix(var1, -1, 0.3F) : var1;
            } else {
               return (Math.abs(var3) + 1.5F) % 3.0F < 0.9F && var4 > 3.5F ? Recovered_1a.scale(var1, 0.9F) : var1;
            }
         }

         @Override
         public String key() {
            return S.d("YaglSHP1XcQaJA==", 548475276) + var0;
         }
      };
   }

   static Recovered_2e.Part catEars() {
      Recovered_2e.Part var0 = root(S.d("sUbjZZUpMFw=", -1471549131));

      for (byte var1 = -1; var1 <= 1; var1 += 2) {
         float var2 = var1 * 4.5F;

         for (int var3 = 0; var3 < 6; var3++) {
            float var4 = 6.5F - 1.1F * var3;
            var0.box(var2 - var4 / 2.0F, -17 - var3, -1.5F, var4, 1.0F, 2.5F);
         }
      }

      return var0;
   }

   static Recovered_2e.Painter earPainter(final String var0) {
      final int var1;
      if (S.d("IW94ZJPMQ1Ccog==", 1910208782).equals(var0)) {
         var1 = -592655;
      } else if (S.d("diDsieMbc7aV//dA", 503872736).equals(var0)) {
         var1 = -1336758;
      } else if (S.d("FNtFR0ljnsM=", 1980057469).equals(var0)) {
         var1 = -6446163;
      } else if (S.d("qlVQ0mJJGGPOwg==", -1517780563).equals(var0)) {
         var1 = -7445948;
      } else if (S.d("KkZyJABgZ80=", 2063360367).equals(var0)) {
         var1 = -16428;
      } else {
         var1 = -13751245;
      }

      return new Recovered_2e.Painter() {
         @Override
         public int colour(String var1x, int var2, float var3, float var4, float var5) {
            int var6 = Math.round(-16.5F - var4);
            float var7 = (6.5F - 1.1F * var6) / 2.0F;
            float var8 = var3 < 0.0F ? -4.5F : 4.5F;
            return var2 == 2 && var6 <= 3 && Math.abs(var3 - var8) < var7 - 1.1F
               ? Recovered_1a.mix(-22078, var1, var6 * 0.12F)
               : Recovered_1a.fur(var1, var1x, var3, var4, var5);
         }

         @Override
         public String key() {
            return S.d("cF6GQoyMIlQ=", 1811198100) + var0;
         }
      };
   }

   private static Recovered_2e.Part catHead(float var0, float var1, float var2) {
      Recovered_2e.Part var3 = new Recovered_2e.Part(S.d("cAO5l33uVdg=", 1630431296), var0, var1, var2);
      var3.box(-6.5F, -9.0F, -5.5F, 13.0F, 9.0F, 10.0F);
      var3.box(-5.5F, -10.0F, -4.5F, 11.0F, 1.0F, 8.0F);
      var3.box(-7.5F, -5.0F, -4.5F, 15.0F, 4.0F, 8.0F);
      Recovered_2e.Part var4 = var3.child(new Recovered_2e.Part(S.d("mX0rITYc", 1649414951), 0.0F, 0.0F, 0.0F));

      for (byte var5 = -1; var5 <= 1; var5 += 2) {
         float var6 = var5 * 4.0F;
         var4.box(var6 - 2.5F, -12.0F, -2.5F, 5.0F, 2.0F, 3.0F);
         var4.box(var6 - 1.75F, -13.5F, -2.5F, 3.5F, 1.5F, 3.0F);
         var4.box(var6 - 1.0F, -14.5F, -2.5F, 2.0F, 1.0F, 3.0F);
      }

      var3.child(new Recovered_2e.Part(S.d("btRZDVJZMZA5GSrd", 90025312), 0.0F, 0.0F, 0.0F)).box(-2.0F, -3.0F, -6.5F, 4.0F, 2.0F, 1.0F);
      return var3;
   }

   static Recovered_2e.Part cat() {
      Recovered_2e.Part var0 = root(S.d("epRKSGiy", 1572582153));
      var0.child(new Recovered_2e.Part(S.d("5eIKF2s1tYnlHA==", -1593443658), 0.0F, 0.0F, 0.0F)).box(-4.0F, -9.0F, -2.0F, 8.0F, 9.0F, 6.0F);
      var0.child(new Recovered_2e.Part(S.d("yvVLuftCTE4=", -2020764443), 0.0F, 0.0F, 0.0F))
         .box(-5.0F, -4.0F, -1.0F, 10.0F, 4.0F, 6.0F)
         .box(-3.5F, -7.0F, -3.0F, 2.0F, 7.0F, 2.0F)
         .box(1.5F, -7.0F, -3.0F, 2.0F, 7.0F, 2.0F);
      var0.child(catHead(0.0F, -9.0F, 0.5F));
      Recovered_2e.Part var1 = var0.child(new Recovered_2e.Part(S.d("h0ttMxBCPjA=", -1545228386), 0.0F, -1.5F, 5.0F));
      var1.box(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 4.0F);
      tailChain(var1.child(new Recovered_2e.Part(S.d("G+Zn172pcBM=", 1297978407), 0.0F, 0.0F, 3.0F)), 3, 2.6F);
      return var0;
   }

   private static void tailChain(Recovered_2e.Part var0, int var1, float var2) {
      Recovered_2e.Part var3 = var0;

      for (int var4 = 0; var4 < var1; var4++) {
         var3.box(-1.0F, -var2, 0.0F, 2.0F, var2, 2.0F);
         if (var4 < var1 - 1) {
            var3 = var3.child(new Recovered_2e.Part(S.d("ahP4OM+qRto=", 376976535), 0.0F, -var2, 0.0F));
         }
      }
   }

   private static int expression(float var0, float var1, float var2, int var3) {
      boolean var4;
      switch (eyes) {
         case 1:
            var4 = near(var1, -4.5F) && var0 > var2 - 1.6F;
            break;
         case 2:
            var4 = near(var1, -4.5F) && (near(var0, var2 - 1.0F) || near(var0, var2 + 1.0F)) || near(var1, -5.5F) && near(var0, var2);
            break;
         default:
            var4 = near(var1, -4.5F) && (near(var0, var2 - 1.0F) || near(var0, var2 + 1.0F)) || near(var1, -3.5F) && near(var0, var2);
      }

      return var4 ? var3 : 0;
   }

   static Recovered_2e.Part zzz() {
      Recovered_2e.Part var0 = root(S.d("IRbnulsa", 1202581744));
      var0.glow = true;

      for (int var1 = 0; var1 < 3; var1++) {
         Recovered_2e.Part var2 = var0.child(new Recovered_2e.Part(S.d("xKU=", 1176800023), 0.0F, 0.0F, 0.0F));
         var2.box(0.0F, 0.0F, 0.0F, 4.0F, 1.0F, 1.0F)
            .box(2.0F, 1.0F, 0.0F, 1.0F, 1.0F, 1.0F)
            .box(1.0F, 2.0F, 0.0F, 1.0F, 1.0F, 1.0F)
            .box(0.0F, 3.0F, 0.0F, 4.0F, 1.0F, 1.0F);
      }

      return var0;
   }

   static Recovered_2e.Part walkingCat() {
      Recovered_2e.Part var0 = root(S.d("LpJIT3l3", -1975213534));
      var0.child(new Recovered_2e.Part(S.d("2h5Ia6aJc2bltQ==", 1275106508), 0.0F, 0.0F, 0.0F)).box(-4.0F, -10.0F, -6.0F, 8.0F, 6.0F, 12.0F);
      float[][] var1 = new float[][]{{-2.5F, -4.5F}, {2.5F, -4.5F}, {-2.5F, 4.5F}, {2.5F, 4.5F}};

      for (int var2 = 0; var2 < 4; var2++) {
         var0.child(new Recovered_2e.Part(S.d("d2dOOgX5", 1092529884) + var2, var1[var2][0], -4.0F, var1[var2][1])).box(-1.25F, 0.0F, -1.25F, 2.5F, 4.0F, 2.5F);
      }

      var0.child(catHead(0.0F, -9.0F, -8.0F));
      Recovered_2e.Part var3 = var0.child(new Recovered_2e.Part(S.d("2dwVOe1QU+A=", 1990056080), 0.0F, -9.5F, 5.5F));
      var3.rx = -20.0F;
      tailChain(var3, 3, 3.0F);
      return var0;
   }

   static Recovered_2e.Painter catPainter(final String var0) {
      return new Recovered_2e.Painter() {
         @Override
         public int colour(String var1, int var2, float var3, float var4, float var5) {
            if (var1.startsWith(S.d("lAyKyr2h", -1279364493))) {
               var1 = S.d("4zThPunbkbo=", 2018684314);
            }

            boolean var6 = S.d("1eb35FkZY9w=", 1509801030).equals(var1);
            boolean var7 = var2 == 2;
            if (var6 && var7 && var5 < -5.0F) {
               float var8 = Math.abs(var3);
               if (Recovered_1a.in(var8, 2.5F, 5.5F) && Recovered_1a.in(var4, -6.0F, -3.0F)) {
                  if (Recovered_1a.eyes != 0) {
                     int var9 = Recovered_1a.expression(var8, var4, 4.0F, -14804446);
                     return var9 != 0 ? var9 : Recovered_1a.fur(Recovered_1a.coat(var0, var1, var2, var3, var4, var5), var1, var3, var4, var5);
                  }

                  if (Recovered_1a.near(var3, var3 < 0.0F ? -5.0F : 3.0F) && Recovered_1a.near(var4, -5.5F)) {
                     return -1;
                  }

                  if (Recovered_1a.near(var8, 4.0F)) {
                     return -14804446;
                  }

                  return Recovered_1a.eyes(var0);
               }

               if (Recovered_1a.in(var8, 4.5F, 6.6F) && Recovered_1a.near(var4, -2.5F)) {
                  return -25164;
               }
            }

            if (S.d("yr0OeBPt+bAAL3Rr", 460921032).equals(var1)) {
               return var7 && Recovered_1a.near(var4, -2.5F) && Math.abs(var3) < 1.1F ? -886120 : Recovered_1a.muzzle(var0);
            } else {
               return S.d("c+Z9XNEJ", 1283171314).equals(var1) && var7 && Recovered_1a.in(Math.abs(var3), 2.4F, 5.6F) && var4 > -13.6F
                  ? -546370
                  : Recovered_1a.fur(Recovered_1a.coat(var0, var1, var2, var3, var4, var5), var1, var3, var4, var5);
            }
         }

         @Override
         public String key() {
            return S.d("jJwX1EKYexY=", -1364284844) + var0 + S.d("B3Q=", -1973051426) + Recovered_1a.eyes;
         }
      };
   }

   private static int coat(String var0, String var1, int var2, float var3, float var4, float var5) {
      boolean var6 = S.d("jM+XYiyrgHI=", 1480240134).equals(var1);
      boolean var7 = S.d("uGHBLgYUlJk=", -1719408479).equals(var1);
      boolean var8 = S.d("8WcqAMlL2Pw+xQ==", 2003414741).equals(var1) && (var2 == 2 || var2 == 1);
      if (S.d("SCdt3nTk9lbHPYy/", -1274131244).equals(var0)) {
         if (!var7 && !var8) {
            float var10 = hash(var1, var3, var4, var5, 4.5F);
            return var10 < 0.3F ? -1732798 : (var10 < 0.5F ? -12962764 : -264208);
         } else {
            return -264208;
         }
      } else if (S.d("TJ+EZTZnjuz4TUetkO0=", -1497894028).equals(var0)) {
         if (!var7 && !var8) {
            if (S.d("gmxDmG2j", 1495516380).equals(var1) || S.d("P4yk4RtTKck=", -965234900).equals(var1)) {
               return -8758198;
            } else if (var6 && var2 == 2 && Math.abs(var3) > 1.5F && var4 < -2.5F) {
               return -6522010;
            } else {
               return var6 ? -1648958 : -726051;
            }
         } else {
            return -132105;
         }
      } else if (S.d("5N6XLlF52I/svczkKak=", -698144280).equals(var0)) {
         if (S.d("pH9POBDT", -773646391).equals(var1) || S.d("kiabaLiOQZw=", -22545391).equals(var1) || var7) {
            return -11650771;
         } else {
            return var6 && var2 == 2 && Math.abs(var3) < 4.5F ? -10599114 : -989742;
         }
      } else if (!S.d("waM0C/SzHQbPUDuEKj+gFvqMSh6xsFZA", -2009651695).equals(var0)) {
         if (S.d("YFxa5Zw71QH5X+Wo", 924520321).equals(var0)) {
            if (!var7 && !var8) {
               return var6 && var2 == 2 && Math.abs(var3) < 1.2F && var4 < -6.0F ? -592138 : -14013904;
            } else {
               return -592138;
            }
         } else if (S.d("Swc5dBpwY4sDuw==", -1845358721).equals(var0)) {
            return -14343125;
         } else {
            return S.d("yDg+gsEZrSxn6A==", 718841396).equals(var0) ? -526605 : -7365976;
         }
      } else if (!var7 && !var8) {
         boolean var9;
         if (var6) {
            var9 = var2 == 0 ? (int)Math.floor((var3 + 100.0F) / 1.5F) % 2 == 0 : var2 != 2 && (int)Math.floor((var4 + 100.0F) / 1.5F) % 2 == 0;
         } else {
            var9 = (int)Math.floor((var4 + 100.0F) / 1.5F) % 2 == 0;
         }

         return var9 ? -3577554 : -1205684;
      } else {
         return -471140;
      }
   }

   private static int muzzle(String var0) {
      if (S.d("KBB7WmN49DE4Uw==", 154170274).equals(var0)) {
         return -13356486;
      } else if (S.d("wBq/a+seliOEBR2NXDXSQXpeKZVBsfpRhI2l6UkyehvVsg==", 218029754).equals(var0)) {
         return -5721409;
      } else {
         return S.d("aI8QaD7SB4np2pmVpEk=", 666293203).equals(var0) ? -9810370 : -132105;
      }
   }

   private static int eyes(String var0) {
      if (S.d("ZN+EhG0w3vkJFn2f5C8=", 1991806320).equals(var0)
         || S.d("UKRRBciE5QAXHdtQS1c=", -1180913628).equals(var0)
         || S.d("iSoBcgR06L7VlQ==", -287791871).equals(var0)) {
         return -11559958;
      } else if (S.d("5qozdH0q3tpo+Z6Nv0zOKpJIBe1JiztJ9ewHhIZ5wpUw5Q==", -1947688280).equals(var0)) {
         return -1531840;
      } else {
         return S.d("LgIGFv1ZrUG44PBQ2OT4zecp8ACsxAH8", -516352970).equals(var0) ? -7026370 : -995526;
      }
   }

   static Recovered_2e.Part bunny(boolean var0) {
      Recovered_2e.Part var1 = root(S.d("33OoHE+QzioT5Q==", -165373297));
      var1.child(new Recovered_2e.Part(S.d("P2aDjsa+In8=", 817480274), 0.0F, 0.0F, 0.0F))
         .box(-5.0F, -7.0F, -3.0F, 10.0F, 7.0F, 9.0F)
         .box(-4.0F, -8.0F, -2.0F, 8.0F, 1.0F, 7.0F);
      var1.child(new Recovered_2e.Part(S.d("4W8DB3dl1z8=", 2095381163), 0.0F, 0.0F, 0.0F))
         .box(-5.0F, -2.0F, -6.0F, 3.0F, 2.0F, 4.0F)
         .box(2.0F, -2.0F, -6.0F, 3.0F, 2.0F, 4.0F)
         .box(-2.5F, -3.0F, -5.0F, 2.0F, 3.0F, 2.0F)
         .box(0.5F, -3.0F, -5.0F, 2.0F, 3.0F, 2.0F);
      var1.child(new Recovered_2e.Part(S.d("CE+CaptgnJo=", -1308759912), 0.0F, 0.0F, 0.0F)).box(-2.0F, -6.0F, 6.0F, 4.0F, 4.0F, 3.0F);
      Recovered_2e.Part var2 = var1.child(new Recovered_2e.Part(S.d("R1Efh6SoYZA=", -1849595057), 0.0F, -7.0F, -1.0F));
      var2.box(-5.5F, -9.0F, -4.5F, 11.0F, 9.0F, 9.0F);
      var2.box(-4.5F, -10.0F, -3.5F, 9.0F, 1.0F, 7.0F);
      var2.box(-6.5F, -4.0F, -3.5F, 13.0F, 3.0F, 7.0F);

      for (byte var3 = -1; var3 <= 1; var3 += 2) {
         if (var0) {
            Recovered_2e.Part var4 = var2.child(new Recovered_2e.Part(S.d("vQI1akx2", -624902488), var3 * 6.5F, -8.5F, -0.5F));
            var4.rz = -var3 * 14.0F;
            var4.box(-1.75F, 0.0F, -1.0F, 3.5F, 11.0F, 2.0F);
         } else {
            Recovered_2e.Part var5 = var2.child(new Recovered_2e.Part(S.d("AjnJJgoZ", -1387153994), var3 * 2.5F, -10.0F, 0.0F));
            var5.rz = var3 * 8.0F;
            var5.box(-1.5F, -11.0F, -1.0F, 3.0F, 11.0F, 2.0F);
         }
      }

      return var1;
   }

   static Recovered_2e.Painter bunnyPainter(final String var0) {
      return new Recovered_2e.Painter() {
         @Override
         public int colour(String var1, int var2, float var3, float var4, float var5) {
            boolean var6 = S.d("gv2iHRj1z5k=", 1674815960).equals(var1);
            if (var6 && var2 == 2 && var5 < -4.0F) {
               float var7 = Math.abs(var3);
               if (Recovered_1a.eyes != 0 && Recovered_1a.in(var7, 1.6F, 4.6F) && Recovered_1a.in(var4, -6.0F, -3.0F)) {
                  int var8 = Recovered_1a.expression(var7, var4, 3.0F, -14016998);
                  if (var8 != 0) {
                     return var8;
                  }

                  if (Recovered_1a.in(var7, 2.4F, 4.6F)) {
                     return Recovered_1a.fur(Recovered_1a.bunnyCoat(var0, var1, var2, var3, var4, var5), var1, var3, var4, var5);
                  }
               }

               if (Recovered_1a.in(var7, 2.4F, 4.6F) && Recovered_1a.in(var4, -6.0F, -3.0F)) {
                  if (Recovered_1a.near(var3, var3 < 0.0F ? -4.0F : 3.0F) && Recovered_1a.near(var4, -5.5F)) {
                     return -1;
                  }

                  return S.d("QPgUx8EecUSjNA==", -423021501).equals(var0) ? -3588510 : -14016998;
               }

               if (Recovered_1a.in(var7, 2.4F, 4.6F) && Recovered_1a.near(var4, -2.5F)) {
                  return -25164;
               }

               if (Recovered_1a.near(var3, 0.0F) && Recovered_1a.near(var4, -3.5F)) {
                  return -886120;
               }
            }

            if (S.d("BFglIaCv", 1810747443).equals(var1) && var2 == 2 && Recovered_1a.near(var3, 0.0F) && Recovered_1a.in(var4, -10.6F, 9.6F)) {
               return Recovered_1a.inner(var0);
            } else {
               return S.d("CgaE/qbGM/o=", -1265465339).equals(var1)
                  ? Recovered_1a.fur(-1, var1, var3, var4, var5)
                  : Recovered_1a.fur(Recovered_1a.bunnyCoat(var0, var1, var2, var3, var4, var5), var1, var3, var4, var5);
            }
         }

         @Override
         public String key() {
            return S.d("38RD/GGRY/+yOA/N", -443483055) + var0 + S.d("Sgo=", -246212596) + Recovered_1a.eyes;
         }
      };
   }

   private static int inner(String var0) {
      return S.d("r36f7Agq/wpZ2w==", 106436822).equals(var0) ? -1465421 : -543548;
   }

   private static int bunnyCoat(String var0, String var1, int var2, float var3, float var4, float var5) {
      boolean var6 = S.d("giH93CLysgA=", -1047425207).equals(var1) && (var2 == 2 || var2 == 1);
      if (!S.d("chvAYBGUVI/yGw==", 308445871).equals(var0)) {
         int var11;
         int var12;
         if (S.d("uypRJO6rTc+bTw==", -1354635331).equals(var0)) {
            var11 = -461069;
            var12 = -1;
         } else if (S.d("XRt5Yvz91rw=", -1675274665).equals(var0)) {
            var11 = -5855316;
            var12 = -2565668;
         } else if (S.d("MgSoUNsaATIUpQ==", 951692063).equals(var0)) {
            var11 = -6657467;
            var12 = -3299709;
         } else if (S.d("jB2aDvxiyu8=", -1355176280).equals(var0)) {
            var11 = -14632;
            var12 = -6418;
         } else {
            var11 = -1855886;
            var12 = -664134;
         }

         if (var6 || S.d("ZZW0UzV2buQ=", 1172034307).equals(var1)) {
            return var12;
         } else {
            return S.d("Fy+bySnL8bI=", -861086579).equals(var1) && var2 == 2 && var4 > -3.2F ? var12 : var11;
         }
      } else {
         int var7 = -13685709;
         int var8 = -328966;
         if (S.d("GrmHsRt6", -1086593671).equals(var1)) {
            return var7;
         }

         if (!S.d("RuffIFC711w=", -1341825735).equals(var1)) {
            if (S.d("OE62FxnB6W0=", -1206939877).equals(var1)) {
               return var8;
            } else {
               return var5 > 1.5F ? var7 : var8;
            }
         } else {
            boolean var9 = Math.abs(var3) < 1.6F && (var2 == 2 || var2 == 0);
            boolean var10 = var2 == 2 && var4 > -3.2F;
            return !var9 && !var10 ? var7 : var8;
         }
      }
   }
}
