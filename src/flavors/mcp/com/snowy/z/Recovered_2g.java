package com.snowy.z;

import com.snowy.auth.S;
import java.awt.Color;

final class Recovered_2g {
   static final String[] HALO_COLOURS = new String[]{
      S.d("AKKc291G2Rs=", 817291141),
      S.d("FJu9k7syIMKqOQ==", -206693804),
      S.d("mTwqLfz/1fs=", -1213393609),
      S.d("CGDhM2mHtH9BOHgKstnlQzZWJNQ=", -1000797477),
      S.d("XPIIzHk1hiFoxwMYBBE=", -254087755)
   };
   static final String[] WING_COLOURS = new String[]{
      S.d("3sLbqg3/470Qzw==", 1886960886),
      S.d("mlx+TTN9Ako58g==", 1510928180),
      S.d("KzncnPii9TA=", 550702243),
      S.d("qFzwqTnlrCk=", -1172202581),
      S.d("Ibva+nB8vEBvAf4PviOn8ZR+tVM=", -1938308122)
   };
   static final String[] EAR_COLOURS = new String[]{
      S.d("A0czDbOMY00F/Q==", 2087639580),
      S.d("lzRvqMZZPxVgKQ==", 700264060),
      S.d("9PRmShkR6Kk9JHVy", 2138766241),
      S.d("6zWdLPsexuQ=", -1968610127),
      S.d("ya8c0AgJArOluw==", -252695397),
      S.d("MngYJ3HS+aQ=", 486177196)
   };
   static final String[] CAT_BREEDS = new String[]{
      S.d("xSduc5tUkBRAV668", 2054806711),
      S.d("rxa5aKzj4Cm+nDd2d1w=", -1961064772),
      S.d("vM+RZmOgSf3YcwBf0MI=", -944862037),
      S.d("/axKrG1qd7iNe4dHNlcrilbtMngmiREu", 741424234),
      S.d("hCtUK8Dd12tNOcct", 1547341523),
      S.d("1PVq1L7rVsdUCA==", -10419372),
      S.d("dNYESr3MmRtevg==", 646656022),
      S.d("kxUByflclFttUEfom9jcWOU5mWQZsMzS/IpH0DgpA2SUmg==", -1193928163)
   };
   static final String[] BUNNY_BREEDS = new String[]{
      S.d("PAEt0idF4KBAWosIMGfIoEcHvUJZjw==", -694714174),
      S.d("9Q1XI5QYGiSqvA==", 1563644674),
      S.d("k+Mi8q0Fw2zWHg==", 997138745),
      S.d("6aK6mlvZQpE=", 1624992457),
      S.d("PKgqnCIC27ZTnA==", 696720547),
      S.d("164nn1yq7PM=", -2019214301)
   };
   private static final int EYE_SHINE = -1;
   private static final int BLUSH = -25164;
   private static final int NOSE = -886120;
   static final int EYES_OPEN = 0;
   static final int EYES_BLINK = 1;
   static final int EYES_HAPPY = 2;
   static final int EYES_SLEEP = 3;
   static int eyes = 0;
   static final Recovered_2i.Painter Z_PAINTER = new Recovered_2i.Painter() {
      @Override
      public int colour(String var1, int var2, float var3, float var4, float var5) {
         return -1772801;
      }

      @Override
      public String key() {
         return S.d("8Tk=", -2058036884);
      }
   };

   private Recovered_2g() {
   }

   static int haloSwatch(String var0) {
      if (S.d("Km2t2mqz3qfpTDZMM1Y=", -1892751756).equals(var0)) {
         return 0;
      } else {
         return S.d("qW4E8JKNLxbt9Q==", -998337563).equals(var0)
            ? -526
            : (S.d("W39PiHAfLPU=", 254334804).equals(var0) ? -15654 : (S.d("tl2AjdL+c375HBUBIVSDG+HOcf4=", -813661132).equals(var0) ? -3872513 : -10138));
      }
   }

   static int wingSwatch(String var0) {
      if (S.d("l71t6HzvtMzmnQ==", -300491359).equals(var0)) {
         return -13882829;
      } else if (S.d("PBNbiBsaaXE=", -2073705084).equals(var0)) {
         return -667541;
      } else if (S.d("zWSDVenUJjE=", 1332880420).equals(var0)) {
         return -15655;
      } else {
         return S.d("sM1aYub/kSjjvUFI1m3tp2dxeVA=", 621472210).equals(var0) ? -4923649 : -460548;
      }
   }

   static int earSwatch(String var0) {
      if (S.d("ouXX+u3Pa6iQZA==", -1962431237).equals(var0)) {
         return -592655;
      } else if (S.d("oArlnGPBSjUvGl6q", -1763929493).equals(var0)) {
         return -1336758;
      } else if (S.d("/dzn/4SsUm4=", 1296618244).equals(var0)) {
         return -6446163;
      } else if (S.d("slIW/R4+m/nkgw==", -1179098467).equals(var0)) {
         return -7445948;
      } else {
         return S.d("q/iGwAozit8=", 401218433).equals(var0) ? -16428 : -13751245;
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
      return scale(var0, 0.95F + 0.09F * hash(var1 + S.d("QIs=", -381202131), var2, var3, var4, 1.0F));
   }

   private static Recovered_2i.Part root(String var0) {
      Recovered_2i.Part var1 = new Recovered_2i.Part(var0, 0.0F, 0.0F, 0.0F);
      var1.scale = 0.5F;
      var1.ao = S.d("fkLuEe6n", -1834747554).equals(var0) || S.d("Ds6edYQUYRxcZQ==", -2026654658).equals(var0);
      return var1;
   }

   static Recovered_2i.Part halo() {
      Recovered_2i.Part var0 = root(S.d("8QCTJadV3Pc=", -382764913));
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

   static Recovered_2i.Painter haloPainter(final String var0) {
      return new Recovered_2i.Painter() {
         @Override
         public int colour(String var1, int var2, float var3, float var4, float var5) {
            if (S.d("rCxuA9LBl3mPoSFc4fM=", 842938985).equals(var0)) {
               float var7 = (float)(Math.atan2(var5, var3) / (Math.PI * 2)) + (float)(System.currentTimeMillis() % 4000L) / 4000.0F;
               return Color.HSBtoRGB(var7 - (float)Math.floor(var7), 0.45F, 1.0F) | 0xFF000000;
            } else {
               int var6 = S.d("JYdrK3OAS+vjOg==", -286546043).equals(var0)
                  ? -526
                  : (S.d("f0qIvfhGiaI=", 713262184).equals(var0) ? -15654 : (S.d("ahObFzL6QexlR8TEl1CSzGsvyJk=", 1019531169).equals(var0) ? -3872513 : -10138));
               return var2 == 0 ? Recovered_2g.mix(var6, -1, 0.45F) : (var2 == 1 ? Recovered_2g.scale(var6, 0.9F) : var6);
            }
         }

         @Override
         public String key() {
            return S.d("fq/OpELQTTRDLXWz6RI=", -1604225941).equals(var0) ? null : S.d("hAcdiJYIGaqmpA==", -720475133) + var0;
         }
      };
   }

   static Recovered_2i.Part wing(boolean var0) {
      Recovered_2i.Part var1 = root(S.d("jZdNVew+xKQ=", 455552914));
      var1.px = var0 ? -1.5F : 1.5F;
      var1.py = 2.5F;
      var1.pz = 2.2F;
      float var2 = var0 ? -1.0F : 1.0F;
      Recovered_2i.Part var3 = var1.child(new Recovered_2i.Part(S.d("S6GaAp+V7gXMhDr32vM=", 1556496214), 0.0F, 0.0F, 0.0F));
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
         Recovered_2i.Part var10 = var3.child(new Recovered_2i.Part(S.d("Agek+kfhe7advRAmGsc=", 637268811), var2 * var14, 4.5F, 0.0F));
         var10.rz = var2 * var9;
         var10.box(-2.2F, 0.0F, 0.3F, 4.4F, var15, 1.2F);
         var10.box(-1.4F, var15, 0.3F, 2.8F, 1.0F, 1.2F);
         if (var13 < var12 - 1) {
            Recovered_2i.Part var11 = var3.child(new Recovered_2i.Part(S.d("zjsvUBPXfOx4KD8xuZc=", 1371257971), var2 * (var14 + 1.6F), 4.5F, 0.0F));
            var11.rz = var2 * (var9 - 2.75F);
            var11.box(-2.0F, 0.0F, 1.3F, 4.0F, var15 * 0.85F, 0.8F);
         }
      }

      return var1;
   }

   static Recovered_2i.Painter wingPainter(final String var0) {
      final int var1;
      final int var2;
      if (S.d("/b9EhOVcg9ZM4A==", 1518274969).equals(var0)) {
         var1 = -13882829;
         var2 = -11188610;
      } else if (S.d("hbEkYq8ZJ4U=", -1140128632).equals(var0)) {
         var1 = -667541;
         var2 = -3132;
      } else if (S.d("/RjHNJAD8bc=", -1801004049).equals(var0)) {
         var1 = -15655;
         var2 = -5390;
      } else if (S.d("i81s62k3mj/9u/0RhdoFRaKvGHQ=", 83402303).equals(var0)) {
         var1 = -4923649;
         var2 = -1378561;
      } else {
         var1 = -460548;
         var2 = -2694401;
      }

      return new Recovered_2i.Painter() {
         @Override
         public int colour(String var1x, int var2x, float var3, float var4, float var5) {
            if (S.d("WA8p5LF0SXho33xnjW8=", 205458869).equals(var1x)) {
               int var6 = Recovered_2g.mix(var1, var2, var4 / 24.0F);
               return var3 < -1.5F ? Recovered_2g.scale(var6, 0.84F) : var6;
            } else if (!(var4 > 1.0F)) {
               return var2x == 0 ? Recovered_2g.mix(var1, -1, 0.3F) : var1;
            } else {
               return (Math.abs(var3) + 1.5F) % 3.0F < 0.9F && var4 > 3.5F ? Recovered_2g.scale(var1, 0.9F) : var1;
            }
         }

         @Override
         public String key() {
            return S.d("KTQH0UJdcXGj5A==", 1087390136) + var0;
         }
      };
   }

   static Recovered_2i.Part catEars() {
      Recovered_2i.Part var0 = root(S.d("XKUx8n8GKBM=", 1124084927));

      for (byte var1 = -1; var1 <= 1; var1 += 2) {
         float var2 = var1 * 4.5F;

         for (int var3 = 0; var3 < 6; var3++) {
            float var4 = 6.5F - 1.1F * var3;
            var0.box(var2 - var4 / 2.0F, -17 - var3, -1.5F, var4, 1.0F, 2.5F);
         }
      }

      return var0;
   }

   static Recovered_2i.Painter earPainter(final String var0) {
      final int var1;
      if (S.d("NTjw30woYkCjjA==", -871064589).equals(var0)) {
         var1 = -592655;
      } else if (S.d("Ap1dsliWmmier/5g", -1973579574).equals(var0)) {
         var1 = -1336758;
      } else if (S.d("BGKya9J//OM=", -73157920).equals(var0)) {
         var1 = -6446163;
      } else if (S.d("vo8sDbDmBt3WjQ==", 2015988609).equals(var0)) {
         var1 = -7445948;
      } else if (S.d("XPrDSZoNeV4=", 1359860532).equals(var0)) {
         var1 = -16428;
      } else {
         var1 = -13751245;
      }

      return new Recovered_2i.Painter() {
         @Override
         public int colour(String var1x, int var2, float var3, float var4, float var5) {
            int var6 = Math.round(-16.5F - var4);
            float var7 = (6.5F - 1.1F * var6) / 2.0F;
            float var8 = var3 < 0.0F ? -4.5F : 4.5F;
            return var2 == 2 && var6 <= 3 && Math.abs(var3 - var8) < var7 - 1.1F
               ? Recovered_2g.mix(-22078, var1, var6 * 0.12F)
               : Recovered_2g.fur(var1, var1x, var3, var4, var5);
         }

         @Override
         public String key() {
            return S.d("5D+dIOtz70c=", -68051233) + var0;
         }
      };
   }

   private static Recovered_2i.Part catHead(float var0, float var1, float var2) {
      Recovered_2i.Part var3 = new Recovered_2i.Part(S.d("MmL6VzBlirQ=", 120316950), var0, var1, var2);
      var3.box(-6.5F, -9.0F, -5.5F, 13.0F, 9.0F, 10.0F);
      var3.box(-5.5F, -10.0F, -4.5F, 11.0F, 1.0F, 8.0F);
      var3.box(-7.5F, -5.0F, -4.5F, 15.0F, 4.0F, 8.0F);
      Recovered_2i.Part var4 = var3.child(new Recovered_2i.Part(S.d("+ooHa58a", -965285521), 0.0F, 0.0F, 0.0F));

      for (byte var5 = -1; var5 <= 1; var5 += 2) {
         float var6 = var5 * 4.0F;
         var4.box(var6 - 2.5F, -12.0F, -2.5F, 5.0F, 2.0F, 3.0F);
         var4.box(var6 - 1.75F, -13.5F, -2.5F, 3.5F, 1.5F, 3.0F);
         var4.box(var6 - 1.0F, -14.5F, -2.5F, 2.0F, 1.0F, 3.0F);
      }

      var3.child(new Recovered_2i.Part(S.d("p9jYUUcJrR1Gafm7", -1406655200), 0.0F, 0.0F, 0.0F)).box(-2.0F, -3.0F, -6.5F, 4.0F, 2.0F, 1.0F);
      return var3;
   }

   static Recovered_2i.Part cat() {
      Recovered_2i.Part var0 = root(S.d("ie1pJp4t", -484427530));
      var0.child(new Recovered_2i.Part(S.d("uGNidDx0fqw8vw==", -1550282998), 0.0F, 0.0F, 0.0F)).box(-4.0F, -9.0F, -2.0F, 8.0F, 9.0F, 6.0F);
      var0.child(new Recovered_2i.Part(S.d("jr3KrwewH+g=", -68421433), 0.0F, 0.0F, 0.0F))
         .box(-5.0F, -4.0F, -1.0F, 10.0F, 4.0F, 6.0F)
         .box(-3.5F, -7.0F, -3.0F, 2.0F, 7.0F, 2.0F)
         .box(1.5F, -7.0F, -3.0F, 2.0F, 7.0F, 2.0F);
      var0.child(catHead(0.0F, -9.0F, 0.5F));
      Recovered_2i.Part var1 = var0.child(new Recovered_2i.Part(S.d("+FbIhT/vT7E=", 1290773923), 0.0F, -1.5F, 5.0F));
      var1.box(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 4.0F);
      tailChain(var1.child(new Recovered_2i.Part(S.d("ViTKXQbQQCg=", -1117530456), 0.0F, 0.0F, 3.0F)), 3, 2.6F);
      return var0;
   }

   private static void tailChain(Recovered_2i.Part var0, int var1, float var2) {
      Recovered_2i.Part var3 = var0;

      for (int var4 = 0; var4 < var1; var4++) {
         var3.box(-1.0F, -var2, 0.0F, 2.0F, var2, 2.0F);
         if (var4 < var1 - 1) {
            var3 = var3.child(new Recovered_2i.Part(S.d("gq601JoHa3o=", 1467939714), 0.0F, -var2, 0.0F));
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

   static Recovered_2i.Part zzz() {
      Recovered_2i.Part var0 = root(S.d("xxLh5CZl", -1454337449));
      var0.glow = true;

      for (int var1 = 0; var1 < 3; var1++) {
         Recovered_2i.Part var2 = var0.child(new Recovered_2i.Part(S.d("1eQ=", -2098298334), 0.0F, 0.0F, 0.0F));
         var2.box(0.0F, 0.0F, 0.0F, 4.0F, 1.0F, 1.0F)
            .box(2.0F, 1.0F, 0.0F, 1.0F, 1.0F, 1.0F)
            .box(1.0F, 2.0F, 0.0F, 1.0F, 1.0F, 1.0F)
            .box(0.0F, 3.0F, 0.0F, 4.0F, 1.0F, 1.0F);
      }

      return var0;
   }

   static Recovered_2i.Part walkingCat() {
      Recovered_2i.Part var0 = root(S.d("Q9uVgPD0", 144986481));
      var0.child(new Recovered_2i.Part(S.d("1K2ZWfHYxTX2ow==", 1686733791), 0.0F, 0.0F, 0.0F)).box(-4.0F, -10.0F, -6.0F, 8.0F, 6.0F, 12.0F);
      float[][] var1 = new float[][]{{-2.5F, -4.5F}, {2.5F, -4.5F}, {-2.5F, 4.5F}, {2.5F, 4.5F}};

      for (int var2 = 0; var2 < 4; var2++) {
         var0.child(new Recovered_2i.Part(S.d("taoCNoau", -1670746568) + var2, var1[var2][0], -4.0F, var1[var2][1]))
            .box(-1.25F, 0.0F, -1.25F, 2.5F, 4.0F, 2.5F);
      }

      var0.child(catHead(0.0F, -9.0F, -8.0F));
      Recovered_2i.Part var3 = var0.child(new Recovered_2i.Part(S.d("qpC8lgaG+IM=", 1764824384), 0.0F, -9.5F, 5.5F));
      var3.rx = -20.0F;
      tailChain(var3, 3, 3.0F);
      return var0;
   }

   static Recovered_2i.Painter catPainter(final String var0) {
      return new Recovered_2i.Painter() {
         @Override
         public int colour(String var1, int var2, float var3, float var4, float var5) {
            if (var1.startsWith(S.d("71a9/GfP", -191680502))) {
               var1 = S.d("GgVnkUbh0sU=", -1920867623);
            }

            boolean var6 = S.d("X8PqCSgQ46k=", 1459163063).equals(var1);
            boolean var7 = var2 == 2;
            if (var6 && var7 && var5 < -5.0F) {
               float var8 = Math.abs(var3);
               if (Recovered_2g.in(var8, 2.5F, 5.5F) && Recovered_2g.in(var4, -6.0F, -3.0F)) {
                  if (Recovered_2g.eyes != 0) {
                     int var9 = Recovered_2g.expression(var8, var4, 4.0F, -14804446);
                     return var9 != 0 ? var9 : Recovered_2g.fur(Recovered_2g.coat(var0, var1, var2, var3, var4, var5), var1, var3, var4, var5);
                  }

                  if (Recovered_2g.near(var3, var3 < 0.0F ? -5.0F : 3.0F) && Recovered_2g.near(var4, -5.5F)) {
                     return -1;
                  }

                  if (Recovered_2g.near(var8, 4.0F)) {
                     return -14804446;
                  }

                  return Recovered_2g.eyes(var0);
               }

               if (Recovered_2g.in(var8, 4.5F, 6.6F) && Recovered_2g.near(var4, -2.5F)) {
                  return -25164;
               }
            }

            if (S.d("jHnce7lJANjUoFjF", 1061521935).equals(var1)) {
               return var7 && Recovered_2g.near(var4, -2.5F) && Math.abs(var3) < 1.1F ? -886120 : Recovered_2g.muzzle(var0);
            } else {
               return S.d("zDkK/uVR", 1765387987).equals(var1) && var7 && Recovered_2g.in(Math.abs(var3), 2.4F, 5.6F) && var4 > -13.6F
                  ? -546370
                  : Recovered_2g.fur(Recovered_2g.coat(var0, var1, var2, var3, var4, var5), var1, var3, var4, var5);
            }
         }

         @Override
         public String key() {
            return S.d("UEAeHq0nHVs=", 299478008) + var0 + S.d("w28=", 1655773470) + Recovered_2g.eyes;
         }
      };
   }

   private static int coat(String var0, String var1, int var2, float var3, float var4, float var5) {
      boolean var6 = S.d("9A3BtU8We4w=", 262317664).equals(var1);
      boolean var7 = S.d("11UIP5y8Iek=", 1026903340).equals(var1);
      boolean var8 = S.d("yXLuoIQc4iMfeQ==", -2025356159).equals(var1) && (var2 == 2 || var2 == 1);
      if (S.d("b1W5dV7RSWnlQWHb", 301694969).equals(var0)) {
         if (!var7 && !var8) {
            float var10 = hash(var1, var3, var4, var5, 4.5F);
            return var10 < 0.3F ? -1732798 : (var10 < 0.5F ? -12962764 : -264208);
         } else {
            return -264208;
         }
      } else if (S.d("DJHH7lkUb70JahV/5Tk=", -1590037016).equals(var0)) {
         if (!var7 && !var8) {
            if (S.d("om+bphTc", -2076762239).equals(var1) || S.d("yb8hSyLXB3c=", -1933047846).equals(var1)) {
               return -8758198;
            } else if (var6 && var2 == 2 && Math.abs(var3) > 1.5F && var4 < -2.5F) {
               return -6522010;
            } else {
               return var6 ? -1648958 : -726051;
            }
         } else {
            return -132105;
         }
      } else if (S.d("SUyQWQhymJkqSRx99UU=", -1390783843).equals(var0)) {
         if (S.d("5liCFzqL", 541135499).equals(var1) || S.d("fYvuRysJZqQ=", 464183468).equals(var1) || var7) {
            return -11650771;
         } else {
            return var6 && var2 == 2 && Math.abs(var3) < 4.5F ? -10599114 : -989742;
         }
      } else if (!S.d("4p0ItnbyuOmLpdN7Xw3F28WfOOvhmbzF", -1489701553).equals(var0)) {
         if (S.d("DFnJ6peNKmVHZ7Rn", -358202853).equals(var0)) {
            if (!var7 && !var8) {
               return var6 && var2 == 2 && Math.abs(var3) < 1.2F && var4 < -6.0F ? -592138 : -14013904;
            } else {
               return -592138;
            }
         } else if (S.d("BSxPJc+bDji8bA==", 2020198100).equals(var0)) {
            return -14343125;
         } else {
            return S.d("1XqblxzccG9V6w==", 367891725).equals(var0) ? -526605 : -7365976;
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
      if (S.d("7pv589tYVImGoQ==", -1676718746).equals(var0)) {
         return -13356486;
      } else if (S.d("ajnmcUb7PgBHpxbr7nrSAiPrRwvHmIuPWduXvgXNotCimQ==", -302551678).equals(var0)) {
         return -5721409;
      } else {
         return S.d("qpJSNJTjrKsVaH5KS3M=", -1376123255).equals(var0) ? -9810370 : -132105;
      }
   }

   private static int eyes(String var0) {
      if (S.d("mffWH+933uSUzxPMV0g=", -1113847104).equals(var0)
         || S.d("HgErgFiPmc2r9xY5E7A=", 779176562).equals(var0)
         || S.d("lu/LU8ux1YJoww==", 88668101).equals(var0)) {
         return -11559958;
      } else if (S.d("geYYlQglLv5PZkgIAtlrBoFTrc0KnDvYTxZTf+uIa4JMfw==", -1018527967).equals(var0)) {
         return -1531840;
      } else {
         return S.d("gfm5AtD9T0MJeJ520UT+eNiLDmYYTkBU", -986803455).equals(var0) ? -7026370 : -995526;
      }
   }

   static Recovered_2i.Part bunny(boolean var0) {
      Recovered_2i.Part var1 = root(S.d("f2cfjTEIJaAb5Q==", -316921815));
      var1.child(new Recovered_2i.Part(S.d("jdt7o1kXusQ=", 458619326), 0.0F, 0.0F, 0.0F))
         .box(-5.0F, -7.0F, -3.0F, 10.0F, 7.0F, 9.0F)
         .box(-4.0F, -8.0F, -2.0F, 8.0F, 1.0F, 7.0F);
      var1.child(new Recovered_2i.Part(S.d("zOv1Apa99cA=", -1380369549), 0.0F, 0.0F, 0.0F))
         .box(-5.0F, -2.0F, -6.0F, 3.0F, 2.0F, 4.0F)
         .box(2.0F, -2.0F, -6.0F, 3.0F, 2.0F, 4.0F)
         .box(-2.5F, -3.0F, -5.0F, 2.0F, 3.0F, 2.0F)
         .box(0.5F, -3.0F, -5.0F, 2.0F, 3.0F, 2.0F);
      var1.child(new Recovered_2i.Part(S.d("edYtJJq4RUM=", -1823707700), 0.0F, 0.0F, 0.0F)).box(-2.0F, -6.0F, 6.0F, 4.0F, 4.0F, 3.0F);
      Recovered_2i.Part var2 = var1.child(new Recovered_2i.Part(S.d("WvQmHcodXb0=", 400707700), 0.0F, -7.0F, -1.0F));
      var2.box(-5.5F, -9.0F, -4.5F, 11.0F, 9.0F, 9.0F);
      var2.box(-4.5F, -10.0F, -3.5F, 9.0F, 1.0F, 7.0F);
      var2.box(-6.5F, -4.0F, -3.5F, 13.0F, 3.0F, 7.0F);

      for (byte var3 = -1; var3 <= 1; var3 += 2) {
         if (var0) {
            Recovered_2i.Part var4 = var2.child(new Recovered_2i.Part(S.d("kkuGZTyM", -180023179), var3 * 6.5F, -8.5F, -0.5F));
            var4.rz = -var3 * 14.0F;
            var4.box(-1.75F, 0.0F, -1.0F, 3.5F, 11.0F, 2.0F);
         } else {
            Recovered_2i.Part var5 = var2.child(new Recovered_2i.Part(S.d("ajBfvQ9i", 1937133232), var3 * 2.5F, -10.0F, 0.0F));
            var5.rz = var3 * 8.0F;
            var5.box(-1.5F, -11.0F, -1.0F, 3.0F, 11.0F, 2.0F);
         }
      }

      return var1;
   }

   static Recovered_2i.Painter bunnyPainter(final String var0) {
      return new Recovered_2i.Painter() {
         @Override
         public int colour(String var1, int var2, float var3, float var4, float var5) {
            boolean var6 = S.d("f3A3gqCK7fo=", 1909694076).equals(var1);
            if (var6 && var2 == 2 && var5 < -4.0F) {
               float var7 = Math.abs(var3);
               if (Recovered_2g.eyes != 0 && Recovered_2g.in(var7, 1.6F, 4.6F) && Recovered_2g.in(var4, -6.0F, -3.0F)) {
                  int var8 = Recovered_2g.expression(var7, var4, 3.0F, -14016998);
                  if (var8 != 0) {
                     return var8;
                  }

                  if (Recovered_2g.in(var7, 2.4F, 4.6F)) {
                     return Recovered_2g.fur(Recovered_2g.bunnyCoat(var0, var1, var2, var3, var4, var5), var1, var3, var4, var5);
                  }
               }

               if (Recovered_2g.in(var7, 2.4F, 4.6F) && Recovered_2g.in(var4, -6.0F, -3.0F)) {
                  if (Recovered_2g.near(var3, var3 < 0.0F ? -4.0F : 3.0F) && Recovered_2g.near(var4, -5.5F)) {
                     return -1;
                  }

                  return S.d("DMeQOmHfpxZ6gg==", -589993114).equals(var0) ? -3588510 : -14016998;
               }

               if (Recovered_2g.in(var7, 2.4F, 4.6F) && Recovered_2g.near(var4, -2.5F)) {
                  return -25164;
               }

               if (Recovered_2g.near(var3, 0.0F) && Recovered_2g.near(var4, -3.5F)) {
                  return -886120;
               }
            }

            if (S.d("+2dcXjed", 99507210).equals(var1) && var2 == 2 && Recovered_2g.near(var3, 0.0F) && Recovered_2g.in(var4, -10.6F, 9.6F)) {
               return Recovered_2g.inner(var0);
            } else {
               return S.d("D1oL2tgkp/A=", -51384830).equals(var1)
                  ? Recovered_2g.fur(-1, var1, var3, var4, var5)
                  : Recovered_2g.fur(Recovered_2g.bunnyCoat(var0, var1, var2, var3, var4, var5), var1, var3, var4, var5);
            }
         }

         @Override
         public String key() {
            return S.d("BT2ZSBonHnbXbjwB", 707420460) + var0 + S.d("pz8=", 732780976) + Recovered_2g.eyes;
         }
      };
   }

   private static int inner(String var0) {
      return S.d("FWmm0nT1FM/ccA==", 91737028).equals(var0) ? -1465421 : -543548;
   }

   private static int bunnyCoat(String var0, String var1, int var2, float var3, float var4, float var5) {
      boolean var6 = S.d("t8Z9xa4gA1o=", -2100887162).equals(var1) && (var2 == 2 || var2 == 1);
      if (!S.d("S7AyyD8CiHqqYw==", -926413919).equals(var0)) {
         int var11;
         int var12;
         if (S.d("u00nSUGPGqqwNQ==", 1353285742).equals(var0)) {
            var11 = -461069;
            var12 = -1;
         } else if (S.d("huIrjzBpXts=", -530512682).equals(var0)) {
            var11 = -5855316;
            var12 = -2565668;
         } else if (S.d("3BzmYHkfKihJAw==", -1004401124).equals(var0)) {
            var11 = -6657467;
            var12 = -3299709;
         } else if (S.d("RwXbGRzJcIA=", 31797618).equals(var0)) {
            var11 = -14632;
            var12 = -6418;
         } else {
            var11 = -1855886;
            var12 = -664134;
         }

         if (var6 || S.d("nXV3wV3YdYM=", 156910720).equals(var1)) {
            return var12;
         } else {
            return S.d("y9aEwjkDUcw=", -53596185).equals(var1) && var2 == 2 && var4 > -3.2F ? var12 : var11;
         }
      } else {
         int var7 = -13685709;
         int var8 = -328966;
         if (S.d("OUYVhlvw", -411321709).equals(var1)) {
            return var7;
         }

         if (!S.d("+f5XpRRl2lM=", -2124576171).equals(var1)) {
            if (S.d("qy4m8P34Gvw=", 1093255472).equals(var1)) {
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
