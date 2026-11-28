package com.snowy.z;

import com.snowy.auth.S;
import java.awt.Color;

final class Recovered_19 {
   static final String[] HALO_COLOURS = new String[]{
      S.d("OGt7lPWGeTc=", -293037246),
      S.d("jItpDZJjrz9hVg==", 1289419176),
      S.d("KVazMhFATGI=", 1004884687),
      S.d("yP4/02b4NEvpcyzOUrMtDKhPPS4=", -1287939184),
      S.d("MUgyZXIUd1FYeEkRs+8=", 1686690827)
   };
   static final String[] WING_COLOURS = new String[]{
      S.d("kVLYgBSpB4MbkQ==", -614489481),
      S.d("eXtdHdbU1h0pAg==", -826340530),
      S.d("y1ZDS6Aucks=", 1261879781),
      S.d("6knGvtxN17s=", 1792352098),
      S.d("BCI0m/nJ7+cuM8iywnsW45N3Tgg=", -841291910)
   };
   static final String[] EAR_COLOURS = new String[]{
      S.d("0Q3Qs+X3oIiO0w==", -590029515),
      S.d("7RVng+0hLzynng==", 1858480181),
      S.d("BR8fbR/J0oaR+8OI", 1545865933),
      S.d("1TtgVuoPO/k=", -955119430),
      S.d("YIJ00L7z9Raa8Q==", -1268294587),
      S.d("ocr7ejjPeEU=", 2138755001)
   };
   static final String[] CAT_BREEDS = new String[]{
      S.d("kGdb2mzk37gRsgB1", -748464438),
      S.d("/tNncMptAFJqb0R6IeU=", 529549788),
      S.d("E0LAGwRyYXKdupQoIEI=", 2139332861),
      S.d("a1dZEh0AJSoHbn48fj/YlJfEq0jbg4U2", 844724453),
      S.d("LNsDPMOdWoG++HXX", -20284123),
      S.d("l1Yu3VP5SShoIg==", -1700092950),
      S.d("YfHZV+IuaZ1W0g==", -2130964213),
      S.d("UU1qD8UhpreJryi65YQhAEp9P7sMGxE1TmfDh/70sn/FTg==", 1825584332)
   };
   static final String[] BUNNY_BREEDS = new String[]{
      S.d("Zf1QweaUtJwi28rUglQWNJAIHYrK/w==", 356087944),
      S.d("e7wOTILinhnfzQ==", 1952862041),
      S.d("XGf+/aGbctGtKw==", -750732545),
      S.d("XPSFwOr15Ww=", -1960236862),
      S.d("wXF//l3LNiQZYQ==", 67856728),
      S.d("+NLZT3nzD7M=", 1873766983)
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
         return S.d("nKQ=", -2053448111);
      }
   };

   private Recovered_19() {
   }

   static int haloSwatch(String var0) {
      if (S.d("kiMiPtm9yiojuyAxCy8=", 145852276).equals(var0)) {
         return 0;
      } else {
         return S.d("Q45zS/luX85JCg==", 19055591).equals(var0)
            ? -526
            : (S.d("SgEE6NZPUEg=", -801324953).equals(var0) ? -15654 : (S.d("qP/tbQJ9cXEWWujhq2aAftEGDIU=", 941565917).equals(var0) ? -3872513 : -10138));
      }
   }

   static int wingSwatch(String var0) {
      if (S.d("mjj/AzWLTXugXQ==", 1935673611).equals(var0)) {
         return -13882829;
      } else if (S.d("C5dC1/qoaYo=", -1579266096).equals(var0)) {
         return -667541;
      } else if (S.d("SiQUxiqP9UE=", -1092414641).equals(var0)) {
         return -15655;
      } else {
         return S.d("PoO499Iu3XOYMqs2ZvT3P2oYH68=", 1542582691).equals(var0) ? -4923649 : -460548;
      }
   }

   static int earSwatch(String var0) {
      if (S.d("vFw99c1y0xuHog==", 1124941964).equals(var0)) {
         return -592655;
      } else if (S.d("65tWGXU8ohlTTdeE", -2133998899).equals(var0)) {
         return -1336758;
      } else if (S.d("CnaBCvcHTNI=", 664291241).equals(var0)) {
         return -6446163;
      } else if (S.d("BwyIPk7FAz3UzA==", 135169119).equals(var0)) {
         return -7445948;
      } else {
         return S.d("18zPddyNOUk=", 1662008045).equals(var0) ? -16428 : -13751245;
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
      return scale(var0, 0.95F + 0.09F * hash(var1 + S.d("gCE=", 255998254), var2, var3, var4, 1.0F));
   }

   private static Recovered_2e.Part root(String var0) {
      Recovered_2e.Part var1 = new Recovered_2e.Part(var0, 0.0F, 0.0F, 0.0F);
      var1.scale = 0.5F;
      var1.ao = S.d("m5PyBqW4", 1831583106).equals(var0) || S.d("Wt7BkPkCdqiH+Q==", -584050896).equals(var0);
      return var1;
   }

   static Recovered_2e.Part halo() {
      Recovered_2e.Part var0 = root(S.d("RDAtqrbKOVY=", -1355982549));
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
            if (S.d("iNDmpwPjvbe2eu+S/Qc=", -1095444173).equals(var0)) {
               float var7 = (float)(Math.atan2(var5, var3) / (Math.PI * 2)) + (float)(System.currentTimeMillis() % 4000L) / 4000.0F;
               return Color.HSBtoRGB(var7 - (float)Math.floor(var7), 0.45F, 1.0F) | 0xFF000000;
            } else {
               int var6 = S.d("QPS+KY/zglu7Aw==", 1426626524).equals(var0)
                  ? -526
                  : (S.d("KXLmvTIGXRo=", -734909501).equals(var0) ? -15654 : (S.d("CVNOdn7F68aLJqwtEgIAyQLRxoY=", -668017271).equals(var0) ? -3872513 : -10138));
               return var2 == 0 ? Recovered_19.mix(var6, -1, 0.45F) : (var2 == 1 ? Recovered_19.scale(var6, 0.9F) : var6);
            }
         }

         @Override
         public String key() {
            return S.d("jcIY9hQ2fLt0SnLW5U4=", -1058856285).equals(var0) ? null : S.d("tl5/abYkupE8rA==", -778420927) + var0;
         }
      };
   }

   static Recovered_2e.Part wing(boolean var0) {
      Recovered_2e.Part var1 = root(S.d("qyddLk9TLts=", 900988997));
      var1.px = var0 ? -1.5F : 1.5F;
      var1.py = 2.5F;
      var1.pz = 2.2F;
      float var2 = var0 ? -1.0F : 1.0F;
      Recovered_2e.Part var3 = var1.child(new Recovered_2e.Part(S.d("CnngWZ35RDxJQJczjQc=", 614768327), 0.0F, 0.0F, 0.0F));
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
         Recovered_2e.Part var10 = var3.child(new Recovered_2e.Part(S.d("z7bWsWjUaVYH6OAi5mg=", -1924719607), var2 * var14, 4.5F, 0.0F));
         var10.rz = var2 * var9;
         var10.box(-2.2F, 0.0F, 0.3F, 4.4F, var15, 1.2F);
         var10.box(-1.4F, var15, 0.3F, 2.8F, 1.0F, 1.2F);
         if (var13 < var12 - 1) {
            Recovered_2e.Part var11 = var3.child(new Recovered_2e.Part(S.d("N4oCPXzD1y76V0hyp2I=", -1815764850), var2 * (var14 + 1.6F), 4.5F, 0.0F));
            var11.rz = var2 * (var9 - 2.75F);
            var11.box(-2.0F, 0.0F, 1.3F, 4.0F, var15 * 0.85F, 0.8F);
         }
      }

      return var1;
   }

   static Recovered_2e.Painter wingPainter(final String var0) {
      final int var1;
      final int var2;
      if (S.d("BW7NJTtURvMVDA==", 11852637).equals(var0)) {
         var1 = -13882829;
         var2 = -11188610;
      } else if (S.d("Wd5nhu/fFu0=", -1957924050).equals(var0)) {
         var1 = -667541;
         var2 = -3132;
      } else if (S.d("kM+H4NnRcdQ=", -1391915064).equals(var0)) {
         var1 = -15655;
         var2 = -5390;
      } else if (S.d("eYOTkcGQXIuEE/dL5l8Hxq8/UEo=", -1485550799).equals(var0)) {
         var1 = -4923649;
         var2 = -1378561;
      } else {
         var1 = -460548;
         var2 = -2694401;
      }

      return new Recovered_2e.Painter() {
         @Override
         public int colour(String var1x, int var2x, float var3, float var4, float var5) {
            if (S.d("FsotNGSLCVI7ydU7mpg=", 1278121519).equals(var1x)) {
               int var6 = Recovered_19.mix(var1, var2, var4 / 24.0F);
               return var3 < -1.5F ? Recovered_19.scale(var6, 0.84F) : var6;
            } else if (!(var4 > 1.0F)) {
               return var2x == 0 ? Recovered_19.mix(var1, -1, 0.3F) : var1;
            } else {
               return (Math.abs(var3) + 1.5F) % 3.0F < 0.9F && var4 > 3.5F ? Recovered_19.scale(var1, 0.9F) : var1;
            }
         }

         @Override
         public String key() {
            return S.d("YYTZNgmQRA4mPw==", -1773893304) + var0;
         }
      };
   }

   static Recovered_2e.Part catEars() {
      Recovered_2e.Part var0 = root(S.d("IGyXyZ3Q+7A=", 1250763754));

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
      if (S.d("Z7iFbYyMCgGcOQ==", -1317761450).equals(var0)) {
         var1 = -592655;
      } else if (S.d("npD8fozzepe9/utS", 203732871).equals(var0)) {
         var1 = -1336758;
      } else if (S.d("Q2R44EIi86s=", -1982440255).equals(var0)) {
         var1 = -6446163;
      } else if (S.d("mbB/n2Bs+TfRUw==", 42875137).equals(var0)) {
         var1 = -7445948;
      } else if (S.d("z7kCz2f3UH8=", 1067564077).equals(var0)) {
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
               ? Recovered_19.mix(-22078, var1, var6 * 0.12F)
               : Recovered_19.fur(var1, var1x, var3, var4, var5);
         }

         @Override
         public String key() {
            return S.d("qXkpmHLL5qY=", -1890399082) + var0;
         }
      };
   }

   private static Recovered_2e.Part catHead(float var0, float var1, float var2) {
      Recovered_2e.Part var3 = new Recovered_2e.Part(S.d("8j6rNeDdjJ8=", -1980997838), var0, var1, var2);
      var3.box(-6.5F, -9.0F, -5.5F, 13.0F, 9.0F, 10.0F);
      var3.box(-5.5F, -10.0F, -4.5F, 11.0F, 1.0F, 8.0F);
      var3.box(-7.5F, -5.0F, -4.5F, 15.0F, 4.0F, 8.0F);
      Recovered_2e.Part var4 = var3.child(new Recovered_2e.Part(S.d("hKxu8bjq", 1823489924), 0.0F, 0.0F, 0.0F));

      for (byte var5 = -1; var5 <= 1; var5 += 2) {
         float var6 = var5 * 4.0F;
         var4.box(var6 - 2.5F, -12.0F, -2.5F, 5.0F, 2.0F, 3.0F);
         var4.box(var6 - 1.75F, -13.5F, -2.5F, 3.5F, 1.5F, 3.0F);
         var4.box(var6 - 1.0F, -14.5F, -2.5F, 2.0F, 1.0F, 3.0F);
      }

      var3.child(new Recovered_2e.Part(S.d("BgAgOjKOWVMSryNy", -1797787127), 0.0F, 0.0F, 0.0F)).box(-2.0F, -3.0F, -6.5F, 4.0F, 2.0F, 1.0F);
      return var3;
   }

   static Recovered_2e.Part cat() {
      Recovered_2e.Part var0 = root(S.d("oIRDZ9zT", -526659695));
      var0.child(new Recovered_2e.Part(S.d("Ev4FORtd20uETw==", -280171174), 0.0F, 0.0F, 0.0F)).box(-4.0F, -9.0F, -2.0F, 8.0F, 9.0F, 6.0F);
      var0.child(new Recovered_2e.Part(S.d("kCMb4gFSegk=", -43930211), 0.0F, 0.0F, 0.0F))
         .box(-5.0F, -4.0F, -1.0F, 10.0F, 4.0F, 6.0F)
         .box(-3.5F, -7.0F, -3.0F, 2.0F, 7.0F, 2.0F)
         .box(1.5F, -7.0F, -3.0F, 2.0F, 7.0F, 2.0F);
      var0.child(catHead(0.0F, -9.0F, 0.5F));
      Recovered_2e.Part var1 = var0.child(new Recovered_2e.Part(S.d("ojDOXo2nxLk=", 1995835571), 0.0F, -1.5F, 5.0F));
      var1.box(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 4.0F);
      tailChain(var1.child(new Recovered_2e.Part(S.d("M1n4pfwOxDM=", -761989319), 0.0F, 0.0F, 3.0F)), 3, 2.6F);
      return var0;
   }

   private static void tailChain(Recovered_2e.Part var0, int var1, float var2) {
      Recovered_2e.Part var3 = var0;

      for (int var4 = 0; var4 < var1; var4++) {
         var3.box(-1.0F, -var2, 0.0F, 2.0F, var2, 2.0F);
         if (var4 < var1 - 1) {
            var3 = var3.child(new Recovered_2e.Part(S.d("09uKm7EyGgU=", 218226759), 0.0F, -var2, 0.0F));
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
      Recovered_2e.Part var0 = root(S.d("Z04RFu6M", -1663538547));
      var0.glow = true;

      for (int var1 = 0; var1 < 3; var1++) {
         Recovered_2e.Part var2 = var0.child(new Recovered_2e.Part(S.d("TxU=", -1969902041), 0.0F, 0.0F, 0.0F));
         var2.box(0.0F, 0.0F, 0.0F, 4.0F, 1.0F, 1.0F)
            .box(2.0F, 1.0F, 0.0F, 1.0F, 1.0F, 1.0F)
            .box(1.0F, 2.0F, 0.0F, 1.0F, 1.0F, 1.0F)
            .box(0.0F, 3.0F, 0.0F, 4.0F, 1.0F, 1.0F);
      }

      return var0;
   }

   static Recovered_2e.Part walkingCat() {
      Recovered_2e.Part var0 = root(S.d("ugWR6Jt1", -1233716010));
      var0.child(new Recovered_2e.Part(S.d("b9R37guMcD+1oQ==", -748451757), 0.0F, 0.0F, 0.0F)).box(-4.0F, -10.0F, -6.0F, 8.0F, 6.0F, 12.0F);
      float[][] var1 = new float[][]{{-2.5F, -4.5F}, {2.5F, -4.5F}, {-2.5F, 4.5F}, {2.5F, 4.5F}};

      for (int var2 = 0; var2 < 4; var2++) {
         var0.child(new Recovered_2e.Part(S.d("FmXPe6Bt", 1748406525) + var2, var1[var2][0], -4.0F, var1[var2][1])).box(-1.25F, 0.0F, -1.25F, 2.5F, 4.0F, 2.5F);
      }

      var0.child(catHead(0.0F, -9.0F, -8.0F));
      Recovered_2e.Part var3 = var0.child(new Recovered_2e.Part(S.d("Jgi+g8R3jgs=", -555565185), 0.0F, -9.5F, 5.5F));
      var3.rx = -20.0F;
      tailChain(var3, 3, 3.0F);
      return var0;
   }

   static Recovered_2e.Painter catPainter(final String var0) {
      return new Recovered_2e.Painter() {
         @Override
         public int colour(String var1, int var2, float var3, float var4, float var5) {
            if (var1.startsWith(S.d("nVUALbRt", 1340382195))) {
               var1 = S.d("2c2PAoNjfRU=", -109916353);
            }

            boolean var6 = S.d("27L1axR6tko=", 1953025810).equals(var1);
            boolean var7 = var2 == 2;
            if (var6 && var7 && var5 < -5.0F) {
               float var8 = Math.abs(var3);
               if (Recovered_19.in(var8, 2.5F, 5.5F) && Recovered_19.in(var4, -6.0F, -3.0F)) {
                  if (Recovered_19.eyes != 0) {
                     int var9 = Recovered_19.expression(var8, var4, 4.0F, -14804446);
                     return var9 != 0 ? var9 : Recovered_19.fur(Recovered_19.coat(var0, var1, var2, var3, var4, var5), var1, var3, var4, var5);
                  }

                  if (Recovered_19.near(var3, var3 < 0.0F ? -5.0F : 3.0F) && Recovered_19.near(var4, -5.5F)) {
                     return -1;
                  }

                  if (Recovered_19.near(var8, 4.0F)) {
                     return -14804446;
                  }

                  return Recovered_19.eyes(var0);
               }

               if (Recovered_19.in(var8, 4.5F, 6.6F) && Recovered_19.near(var4, -2.5F)) {
                  return -25164;
               }
            }

            if (S.d("rWYCBIBsh/nUCUVy", 740238383).equals(var1)) {
               return var7 && Recovered_19.near(var4, -2.5F) && Math.abs(var3) < 1.1F ? -886120 : Recovered_19.muzzle(var0);
            } else {
               return S.d("u9NSgNNT", 1274404544).equals(var1) && var7 && Recovered_19.in(Math.abs(var3), 2.4F, 5.6F) && var4 > -13.6F
                  ? -546370
                  : Recovered_19.fur(Recovered_19.coat(var0, var1, var2, var3, var4, var5), var1, var3, var4, var5);
            }
         }

         @Override
         public String key() {
            return S.d("n620WPVdSks=", -1632653980) + var0 + S.d("GGE=", 1043979068) + Recovered_19.eyes;
         }
      };
   }

   private static int coat(String var0, String var1, int var2, float var3, float var4, float var5) {
      boolean var6 = S.d("hRHR+fHFxjo=", -1801268619).equals(var1);
      boolean var7 = S.d("yQ4IFjj9CwI=", -2127686795).equals(var1);
      boolean var8 = S.d("AERWmXhXwxZigQ==", -60196678).equals(var1) && (var2 == 2 || var2 == 1);
      if (S.d("pK0EUU6Uj9nohmmR", 236932472).equals(var0)) {
         if (!var7 && !var8) {
            float var10 = hash(var1, var3, var4, var5, 4.5F);
            return var10 < 0.3F ? -1732798 : (var10 < 0.5F ? -12962764 : -264208);
         } else {
            return -264208;
         }
      } else if (S.d("LUWA5ne6Z6mFZGxqVD8=", 206639654).equals(var0)) {
         if (!var7 && !var8) {
            if (S.d("QHw+ollc", 1702182428).equals(var1) || S.d("Tb8U4LRKXHg=", -684033792).equals(var1)) {
               return -8758198;
            } else if (var6 && var2 == 2 && Math.abs(var3) > 1.5F && var4 < -2.5F) {
               return -6522010;
            } else {
               return var6 ? -1648958 : -726051;
            }
         } else {
            return -132105;
         }
      } else if (S.d("Fm2DJI+bdMBcml2wS/U=", -1358992538).equals(var0)) {
         if (S.d("nR0ryalA", 1955091426).equals(var1) || S.d("ekBhWz4aM5Y=", 534887741).equals(var1) || var7) {
            return -11650771;
         } else {
            return var6 && var2 == 2 && Math.abs(var3) < 4.5F ? -10599114 : -989742;
         }
      } else if (!S.d("s7rPnn7v4APRDqqVD3YKBwn4BCz4roJx", 20122362).equals(var0)) {
         if (S.d("S1Pk4c4naQu5yPeq", -344032920).equals(var0)) {
            if (!var7 && !var8) {
               return var6 && var2 == 2 && Math.abs(var3) < 1.2F && var4 < -6.0F ? -592138 : -14013904;
            } else {
               return -592138;
            }
         } else if (S.d("Bsdm2ru/RoxALw==", 898137513).equals(var0)) {
            return -14343125;
         } else {
            return S.d("JDFf2ByWvtk6qw==", 915584431).equals(var0) ? -526605 : -7365976;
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
      if (S.d("spD8/JWQzBUMow==", 1229066377).equals(var0)) {
         return -13356486;
      } else if (S.d("Fv4HurTLEmjKcd1kZOBFc7V2JUHJvO0MWOP033MHMzeYJg==", -1736286755).equals(var0)) {
         return -5721409;
      } else {
         return S.d("UbAyLH41Z4yol+y406Y=", 232288747).equals(var0) ? -9810370 : -132105;
      }
   }

   private static int eyes(String var0) {
      if (S.d("Yh7Q91OdeiVQ/bvTPBc=", 1137628342).equals(var0)
         || S.d("LhNo6Rtt7LJykrIzKls=", -710393020).equals(var0)
         || S.d("rcoi+Ys2E1jCyw==", 636772886).equals(var0)) {
         return -11559958;
      } else if (S.d("PPhlxFHhwkVpdHkJkzEvL6cxsXmV48cW3R66d4rdFT935g==", 823509032).equals(var0)) {
         return -1531840;
      } else {
         return S.d("JR6+LtwOaZGdEHPunWXUbzvKsPu5Hmud", -1135223332).equals(var0) ? -7026370 : -995526;
      }
   }

   static Recovered_2e.Part bunny(boolean var0) {
      Recovered_2e.Part var1 = root(S.d("YQqIG7dSjXrQ4w==", 1905135551));
      var1.child(new Recovered_2e.Part(S.d("HGulW7+L6NQ=", 1698604620), 0.0F, 0.0F, 0.0F))
         .box(-5.0F, -7.0F, -3.0F, 10.0F, 7.0F, 9.0F)
         .box(-4.0F, -8.0F, -2.0F, 8.0F, 1.0F, 7.0F);
      var1.child(new Recovered_2e.Part(S.d("t2LF2IaK6pg=", -25412646), 0.0F, 0.0F, 0.0F))
         .box(-5.0F, -2.0F, -6.0F, 3.0F, 2.0F, 4.0F)
         .box(2.0F, -2.0F, -6.0F, 3.0F, 2.0F, 4.0F)
         .box(-2.5F, -3.0F, -5.0F, 2.0F, 3.0F, 2.0F)
         .box(0.5F, -3.0F, -5.0F, 2.0F, 3.0F, 2.0F);
      var1.child(new Recovered_2e.Part(S.d("iM2TXguB9QY=", 1255981575), 0.0F, 0.0F, 0.0F)).box(-2.0F, -6.0F, 6.0F, 4.0F, 4.0F, 3.0F);
      Recovered_2e.Part var2 = var1.child(new Recovered_2e.Part(S.d("i6oqKM4LGOM=", -1677369072), 0.0F, -7.0F, -1.0F));
      var2.box(-5.5F, -9.0F, -4.5F, 11.0F, 9.0F, 9.0F);
      var2.box(-4.5F, -10.0F, -3.5F, 9.0F, 1.0F, 7.0F);
      var2.box(-6.5F, -4.0F, -3.5F, 13.0F, 3.0F, 7.0F);

      for (byte var3 = -1; var3 <= 1; var3 += 2) {
         if (var0) {
            Recovered_2e.Part var4 = var2.child(new Recovered_2e.Part(S.d("2utMpbWB", -1617403692), var3 * 6.5F, -8.5F, -0.5F));
            var4.rz = -var3 * 14.0F;
            var4.box(-1.75F, 0.0F, -1.0F, 3.5F, 11.0F, 2.0F);
         } else {
            Recovered_2e.Part var5 = var2.child(new Recovered_2e.Part(S.d("6Xui+8/C", 1544920466), var3 * 2.5F, -10.0F, 0.0F));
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
            boolean var6 = S.d("44Lm9VzTPx4=", 805346654).equals(var1);
            if (var6 && var2 == 2 && var5 < -4.0F) {
               float var7 = Math.abs(var3);
               if (Recovered_19.eyes != 0 && Recovered_19.in(var7, 1.6F, 4.6F) && Recovered_19.in(var4, -6.0F, -3.0F)) {
                  int var8 = Recovered_19.expression(var7, var4, 3.0F, -14016998);
                  if (var8 != 0) {
                     return var8;
                  }

                  if (Recovered_19.in(var7, 2.4F, 4.6F)) {
                     return Recovered_19.fur(Recovered_19.bunnyCoat(var0, var1, var2, var3, var4, var5), var1, var3, var4, var5);
                  }
               }

               if (Recovered_19.in(var7, 2.4F, 4.6F) && Recovered_19.in(var4, -6.0F, -3.0F)) {
                  if (Recovered_19.near(var3, var3 < 0.0F ? -4.0F : 3.0F) && Recovered_19.near(var4, -5.5F)) {
                     return -1;
                  }

                  return S.d("E/csot7zRFm72A==", 229182108).equals(var0) ? -3588510 : -14016998;
               }

               if (Recovered_19.in(var7, 2.4F, 4.6F) && Recovered_19.near(var4, -2.5F)) {
                  return -25164;
               }

               if (Recovered_19.near(var3, 0.0F) && Recovered_19.near(var4, -3.5F)) {
                  return -886120;
               }
            }

            if (S.d("hmBpDtdp", 2068022468).equals(var1) && var2 == 2 && Recovered_19.near(var3, 0.0F) && Recovered_19.in(var4, -10.6F, 9.6F)) {
               return Recovered_19.inner(var0);
            } else {
               return S.d("uFSdU+9+KSo=", -447399923).equals(var1)
                  ? Recovered_19.fur(-1, var1, var3, var4, var5)
                  : Recovered_19.fur(Recovered_19.bunnyCoat(var0, var1, var2, var3, var4, var5), var1, var3, var4, var5);
            }
         }

         @Override
         public String key() {
            return S.d("13B1TTkhVnzJ9VJY", 370484672) + var0 + S.d("L6I=", 665020521) + Recovered_19.eyes;
         }
      };
   }

   private static int inner(String var0) {
      return S.d("c8J9SQcvAnce7Q==", 860591048).equals(var0) ? -1465421 : -543548;
   }

   private static int bunnyCoat(String var0, String var1, int var2, float var3, float var4, float var5) {
      boolean var6 = S.d("VeGt44ifSII=", -2007097202).equals(var1) && (var2 == 2 || var2 == 1);
      if (!S.d("/YByddeKivTC0Q==", 1702517905).equals(var0)) {
         int var11;
         int var12;
         if (S.d("8rgrk5nn5EcQRQ==", 943221417).equals(var0)) {
            var11 = -461069;
            var12 = -1;
         } else if (S.d("SkdiBPFZp6k=", -868688521).equals(var0)) {
            var11 = -5855316;
            var12 = -2565668;
         } else if (S.d("Qv8Urbrm+QvzDw==", -42231447).equals(var0)) {
            var11 = -6657467;
            var12 = -3299709;
         } else if (S.d("QUerCuV8Yu4=", -263466203).equals(var0)) {
            var11 = -14632;
            var12 = -6418;
         } else {
            var11 = -1855886;
            var12 = -664134;
         }

         if (var6 || S.d("SyL6L2CYfHE=", -179061894).equals(var1)) {
            return var12;
         } else {
            return S.d("e/bA2Z1RXq0=", 1456238609).equals(var1) && var2 == 2 && var4 > -3.2F ? var12 : var11;
         }
      } else {
         int var7 = -13685709;
         int var8 = -328966;
         if (S.d("vWCZU3cB", -538996128).equals(var1)) {
            return var7;
         }

         if (!S.d("YHkx81GFxUk=", -235541264).equals(var1)) {
            if (S.d("o5UNIYdDf4I=", -1864602148).equals(var1)) {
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
