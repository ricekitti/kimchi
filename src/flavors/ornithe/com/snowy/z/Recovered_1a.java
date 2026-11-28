package com.snowy.z;

import com.snowy.auth.S;
import java.awt.Color;

final class Recovered_1a {
   static final String[] HALO_COLOURS = new String[]{
      S.d("4QKlAuJqELo=", 1280402901),
      S.d("y43TZYDJsO9+eQ==", 1809320665),
      S.d("lzhL/rOLQ5k=", -1574747481),
      S.d("GDajasK5blfWIWUJbs0NTApjP94=", 309091980),
      S.d("1Wjv9+lWsawrTmmkoxQ=", -2040587716)
   };
   static final String[] WING_COLOURS = new String[]{
      S.d("zYWVK0dbvaHqhw==", -1481198546),
      S.d("a7onTq07f58IPw==", -132119586),
      S.d("j1HiGxnjxuA=", 725134817),
      S.d("VrBsGFGR5RY=", -1835461779),
      S.d("jqE71aTojNJjCWY2PZ2VUNaS0+o=", 2064054589)
   };
   static final String[] EAR_COLOURS = new String[]{
      S.d("H2fAmbjkuQrPKw==", -769567306),
      S.d("mCtM0G+6xuYBNw==", -378389897),
      S.d("9kaDoR+FwbzHYRiu", -565848398),
      S.d("AIXMfZV+8ak=", -1596278638),
      S.d("LtQjcMx8VPYbmA==", 915952988),
      S.d("48qYajNqms0=", 1073231583)
   };
   static final String[] CAT_BREEDS = new String[]{
      S.d("nt6s7Lg6JiRNwhmU", -544628166),
      S.d("Xj2Ny6rctcPg3oQdI+4=", -739448802),
      S.d("hi7qn39J/OEggSqBFS0=", 764920031),
      S.d("8sl3lIaJtaDXquoYhnVSPikyMFuFdQc/", -1392082449),
      S.d("4SjMtGry1f1O6HV6", 643076581),
      S.d("bY0QmUp1LfL4dg==", -997344383),
      S.d("DveAfVoFwormuA==", -546219479),
      S.d("DzW/Ml1lXpogoX3rvB1DoMQv3hqGkwi4y8iHOyWblS/sZg==", 2064646304)
   };
   static final String[] BUNNY_BREEDS = new String[]{
      S.d("diJhB3bF2m6rxQZP6+//ZtuFzNR7lw==", -1135755938),
      S.d("qOg3UraSNpXWVA==", 1060399755),
      S.d("j6ffxSZ4t4HnnQ==", 1926366508),
      S.d("5GPJEGBU0nE=", -2050346438),
      S.d("uToV0JqCr6XTIA==", 990487406),
      S.d("IJZQAqLggsA=", 1334336512)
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
         return S.d("mzg=", -1357828885);
      }
   };

   private Recovered_1a() {
   }

   static int haloSwatch(String var0) {
      if (S.d("1X7Ur33DUtyh2m0+bcI=", 1392380554).equals(var0)) {
         return 0;
      } else {
         return S.d("lWdCm5pdLtrlpg==", 790688754).equals(var0)
            ? -526
            : (S.d("B8sdWdE1Kbc=", 1414531895).equals(var0) ? -15654 : (S.d("3PFHv2KyT0vOtmB84Bwgz5dBnko=", 878059064).equals(var0) ? -3872513 : -10138));
      }
   }

   static int wingSwatch(String var0) {
      if (S.d("aV+SpeEmiyj6dQ==", -871630864).equals(var0)) {
         return -13882829;
      } else if (S.d("Ahr/XqQ1j7c=", -878193494).equals(var0)) {
         return -667541;
      } else if (S.d("Yj+nwvliLjc=", -1930468015).equals(var0)) {
         return -15655;
      } else {
         return S.d("jROT0GDnMROyYJWpGAaZ8aW5jHw=", -302204435).equals(var0) ? -4923649 : -460548;
      }
   }

   static int earSwatch(String var0) {
      if (S.d("spUt68TzBKmxEA==", -444316660).equals(var0)) {
         return -592655;
      } else if (S.d("uFPzbI7x6xGrpHna", 710091793).equals(var0)) {
         return -1336758;
      } else if (S.d("hBUYJx1QTBM=", -5718672).equals(var0)) {
         return -6446163;
      } else if (S.d("YecgABDP/wfuYQ==", -254819742).equals(var0)) {
         return -7445948;
      } else {
         return S.d("C4ZMZZizD40=", -1681798747).equals(var0) ? -16428 : -13751245;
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
      return scale(var0, 0.95F + 0.09F * hash(var1 + S.d("DSE=", -320500496), var2, var3, var4, 1.0F));
   }

   private static Recovered_2e.Part root(String var0) {
      Recovered_2e.Part var1 = new Recovered_2e.Part(var0, 0.0F, 0.0F, 0.0F);
      var1.scale = 0.5F;
      var1.ao = S.d("mnzey9J6", -912970552).equals(var0) || S.d("SIeDY9UHSgw8sQ==", -1147230220).equals(var0);
      return var1;
   }

   static Recovered_2e.Part halo() {
      Recovered_2e.Part var0 = root(S.d("E+aUcFcK4lk=", -47091627));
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
            if (S.d("xmRyH5DegbSqZU9Ro6A=", 1771527322).equals(var0)) {
               float var7 = (float)(Math.atan2(var5, var3) / (Math.PI * 2)) + (float)(System.currentTimeMillis() % 4000L) / 4000.0F;
               return Color.HSBtoRGB(var7 - (float)Math.floor(var7), 0.45F, 1.0F) | 0xFF000000;
            } else {
               int var6 = S.d("5KZ6ijnwpdUGzA==", -869600168).equals(var0)
                  ? -526
                  : (S.d("1oy6gKZnghE=", -1236463066).equals(var0) ? -15654 : (S.d("J+cNlyvX2CMDMtEE0joqH3LS044=", 910411558).equals(var0) ? -3872513 : -10138));
               return var2 == 0 ? Recovered_1a.mix(var6, -1, 0.45F) : (var2 == 1 ? Recovered_1a.scale(var6, 0.9F) : var6);
            }
         }

         @Override
         public String key() {
            return S.d("E9t/y1O75m3y9R87/vs=", 29962339).equals(var0) ? null : S.d("ZQPA4WlzUskaEQ==", 655284450) + var0;
         }
      };
   }

   static Recovered_2e.Part wing(boolean var0) {
      Recovered_2e.Part var1 = root(S.d("DBxlzpmcOAk=", 1171212349));
      var1.px = var0 ? -1.5F : 1.5F;
      var1.py = 2.5F;
      var1.pz = 2.2F;
      float var2 = var0 ? -1.0F : 1.0F;
      Recovered_2e.Part var3 = var1.child(new Recovered_2e.Part(S.d("hBQN2KieuNhwpP1hXSY=", 1624060026), 0.0F, 0.0F, 0.0F));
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
         Recovered_2e.Part var10 = var3.child(new Recovered_2e.Part(S.d("CzigDsGcpSO9F9bZDro=", -1523721409), var2 * var14, 4.5F, 0.0F));
         var10.rz = var2 * var9;
         var10.box(-2.2F, 0.0F, 0.3F, 4.4F, var15, 1.2F);
         var10.box(-1.4F, var15, 0.3F, 2.8F, 1.0F, 1.2F);
         if (var13 < var12 - 1) {
            Recovered_2e.Part var11 = var3.child(new Recovered_2e.Part(S.d("2aiLbxdj1kQxL4BLCt0=", -1077984949), var2 * (var14 + 1.6F), 4.5F, 0.0F));
            var11.rz = var2 * (var9 - 2.75F);
            var11.box(-2.0F, 0.0F, 1.3F, 4.0F, var15 * 0.85F, 0.8F);
         }
      }

      return var1;
   }

   static Recovered_2e.Painter wingPainter(final String var0) {
      final int var1;
      final int var2;
      if (S.d("xo0UbJNkWwlqiQ==", -1258812277).equals(var0)) {
         var1 = -13882829;
         var2 = -11188610;
      } else if (S.d("a4nC+lqE2C4=", -1166682638).equals(var0)) {
         var1 = -667541;
         var2 = -3132;
      } else if (S.d("Gu5mjDYKOTA=", -1981510739).equals(var0)) {
         var1 = -15655;
         var2 = -5390;
      } else if (S.d("w7QMe+MF6fqAvVIXQDfL+8kBxp8=", 1434027083).equals(var0)) {
         var1 = -4923649;
         var2 = -1378561;
      } else {
         var1 = -460548;
         var2 = -2694401;
      }

      return new Recovered_2e.Painter() {
         @Override
         public int colour(String var1x, int var2x, float var3, float var4, float var5) {
            if (S.d("g2w/eEV2DF/S5PeW3VI=", -1978936100).equals(var1x)) {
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
            return S.d("JsCGcpd6A/xnxA==", -2000859965) + var0;
         }
      };
   }

   static Recovered_2e.Part catEars() {
      Recovered_2e.Part var0 = root(S.d("d6Z2lZOg4Jg=", -1795948349));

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
      if (S.d("M7D0opZcZj7dqg==", -766916208).equals(var0)) {
         var1 = -592655;
      } else if (S.d("halIRVgjAOBAw8XO", 1535064912).equals(var0)) {
         var1 = -1336758;
      } else if (S.d("BN/MhqgFSS0=", -1411766023).equals(var0)) {
         var1 = -6446163;
      } else if (S.d("mD5nwKx6x24COQ==", -2071419372).equals(var0)) {
         var1 = -7445948;
      } else if (S.d("xVbv8+DavQ4=", 1196567433).equals(var0)) {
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
            return S.d("dep9nMfHmnE=", -1431974066) + var0;
         }
      };
   }

   private static Recovered_2e.Part catHead(float var0, float var1, float var2) {
      Recovered_2e.Part var3 = new Recovered_2e.Part(S.d("TM/B04YCugg=", -449365006), var0, var1, var2);
      var3.box(-6.5F, -9.0F, -5.5F, 13.0F, 9.0F, 10.0F);
      var3.box(-5.5F, -10.0F, -4.5F, 11.0F, 1.0F, 8.0F);
      var3.box(-7.5F, -5.0F, -4.5F, 15.0F, 4.0F, 8.0F);
      Recovered_2e.Part var4 = var3.child(new Recovered_2e.Part(S.d("UNAk6O7P", -781778857), 0.0F, 0.0F, 0.0F));

      for (byte var5 = -1; var5 <= 1; var5 += 2) {
         float var6 = var5 * 4.0F;
         var4.box(var6 - 2.5F, -12.0F, -2.5F, 5.0F, 2.0F, 3.0F);
         var4.box(var6 - 1.75F, -13.5F, -2.5F, 3.5F, 1.5F, 3.0F);
         var4.box(var6 - 1.0F, -14.5F, -2.5F, 2.0F, 1.0F, 3.0F);
      }

      var3.child(new Recovered_2e.Part(S.d("JJmctPtdZW4l6tAW", 1564601640), 0.0F, 0.0F, 0.0F)).box(-2.0F, -3.0F, -6.5F, 4.0F, 2.0F, 1.0F);
      return var3;
   }

   static Recovered_2e.Part cat() {
      Recovered_2e.Part var0 = root(S.d("UXAlHP5E", -295874801));
      var0.child(new Recovered_2e.Part(S.d("XTTBVCUOHbQt4A==", 1161587049), 0.0F, 0.0F, 0.0F)).box(-4.0F, -9.0F, -2.0F, 8.0F, 9.0F, 6.0F);
      var0.child(new Recovered_2e.Part(S.d("+wjiXTHNG6M=", -1453487476), 0.0F, 0.0F, 0.0F))
         .box(-5.0F, -4.0F, -1.0F, 10.0F, 4.0F, 6.0F)
         .box(-3.5F, -7.0F, -3.0F, 2.0F, 7.0F, 2.0F)
         .box(1.5F, -7.0F, -3.0F, 2.0F, 7.0F, 2.0F);
      var0.child(catHead(0.0F, -9.0F, 0.5F));
      Recovered_2e.Part var1 = var0.child(new Recovered_2e.Part(S.d("ZwPMFtuhDcU=", -1222186345), 0.0F, -1.5F, 5.0F));
      var1.box(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 4.0F);
      tailChain(var1.child(new Recovered_2e.Part(S.d("Bmv3EA+LeZI=", 855623600), 0.0F, 0.0F, 3.0F)), 3, 2.6F);
      return var0;
   }

   private static void tailChain(Recovered_2e.Part var0, int var1, float var2) {
      Recovered_2e.Part var3 = var0;

      for (int var4 = 0; var4 < var1; var4++) {
         var3.box(-1.0F, -var2, 0.0F, 2.0F, var2, 2.0F);
         if (var4 < var1 - 1) {
            var3 = var3.child(new Recovered_2e.Part(S.d("mNW2R9s6Jyw=", 1012905262), 0.0F, -var2, 0.0F));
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
      Recovered_2e.Part var0 = root(S.d("qg4ovSnL", 354901223));
      var0.glow = true;

      for (int var1 = 0; var1 < 3; var1++) {
         Recovered_2e.Part var2 = var0.child(new Recovered_2e.Part(S.d("A8o=", -1499406688), 0.0F, 0.0F, 0.0F));
         var2.box(0.0F, 0.0F, 0.0F, 4.0F, 1.0F, 1.0F)
            .box(2.0F, 1.0F, 0.0F, 1.0F, 1.0F, 1.0F)
            .box(1.0F, 2.0F, 0.0F, 1.0F, 1.0F, 1.0F)
            .box(0.0F, 3.0F, 0.0F, 4.0F, 1.0F, 1.0F);
      }

      return var0;
   }

   static Recovered_2e.Part walkingCat() {
      Recovered_2e.Part var0 = root(S.d("eNRYZi7Z", -1244763909));
      var0.child(new Recovered_2e.Part(S.d("P93yHWfqtjmXCg==", -1952295120), 0.0F, 0.0F, 0.0F)).box(-4.0F, -10.0F, -6.0F, 8.0F, 6.0F, 12.0F);
      float[][] var1 = new float[][]{{-2.5F, -4.5F}, {2.5F, -4.5F}, {-2.5F, 4.5F}, {2.5F, 4.5F}};

      for (int var2 = 0; var2 < 4; var2++) {
         var0.child(new Recovered_2e.Part(S.d("55LZG56T", 1268802594) + var2, var1[var2][0], -4.0F, var1[var2][1])).box(-1.25F, 0.0F, -1.25F, 2.5F, 4.0F, 2.5F);
      }

      var0.child(catHead(0.0F, -9.0F, -8.0F));
      Recovered_2e.Part var3 = var0.child(new Recovered_2e.Part(S.d("n69pYkfLrH4=", 329155606), 0.0F, -9.5F, 5.5F));
      var3.rx = -20.0F;
      tailChain(var3, 3, 3.0F);
      return var0;
   }

   static Recovered_2e.Painter catPainter(final String var0) {
      return new Recovered_2e.Painter() {
         @Override
         public int colour(String var1, int var2, float var3, float var4, float var5) {
            if (var1.startsWith(S.d("kQ+LYwz8", -2001066720))) {
               var1 = S.d("KuOFSxLOtPE=", -491215156);
            }

            boolean var6 = S.d("KupsXZcCtW4=", -351189612).equals(var1);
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

            if (S.d("67mX1mtR79uhOoWO", -1396628207).equals(var1)) {
               return var7 && Recovered_1a.near(var4, -2.5F) && Math.abs(var3) < 1.1F ? -886120 : Recovered_1a.muzzle(var0);
            } else {
               return S.d("G1BsODu+", -1940887914).equals(var1) && var7 && Recovered_1a.in(Math.abs(var3), 2.4F, 5.6F) && var4 > -13.6F
                  ? -546370
                  : Recovered_1a.fur(Recovered_1a.coat(var0, var1, var2, var3, var4, var5), var1, var3, var4, var5);
            }
         }

         @Override
         public String key() {
            return S.d("ElTyMvFneC0=", 1202115122) + var0 + S.d("M90=", -83098925) + Recovered_1a.eyes;
         }
      };
   }

   private static int coat(String var0, String var1, int var2, float var3, float var4, float var5) {
      boolean var6 = S.d("lbmy4YEvR84=", -2142888856).equals(var1);
      boolean var7 = S.d("EDaMz6qgd88=", 1044821990).equals(var1);
      boolean var8 = S.d("xMv0Rce7Hod1Ow==", -1224177942).equals(var1) && (var2 == 2 || var2 == 1);
      if (S.d("EdxqYMMwb2pnhS6E", -1691821417).equals(var0)) {
         if (!var7 && !var8) {
            float var10 = hash(var1, var3, var4, var5, 4.5F);
            return var10 < 0.3F ? -1732798 : (var10 < 0.5F ? -12962764 : -264208);
         } else {
            return -264208;
         }
      } else if (S.d("V4HMDPrg9WDyOdjLcWk=", 1052815737).equals(var0)) {
         if (!var7 && !var8) {
            if (S.d("TX5Bo0Md", 1664968611).equals(var1) || S.d("6CchvYkNEG8=", -1475449698).equals(var1)) {
               return -8758198;
            } else if (var6 && var2 == 2 && Math.abs(var3) > 1.5F && var4 < -2.5F) {
               return -6522010;
            } else {
               return var6 ? -1648958 : -726051;
            }
         } else {
            return -132105;
         }
      } else if (S.d("DThLZwb/7Gt4Ato9y5A=", -1371676668).equals(var0)) {
         if (S.d("zc/V9zxr", 1965296668).equals(var1) || S.d("LgKNDZxPalk=", 1536800557).equals(var1) || var7) {
            return -11650771;
         } else {
            return var6 && var2 == 2 && Math.abs(var3) < 4.5F ? -10599114 : -989742;
         }
      } else if (!S.d("mWszdcOeoIrl108ykU5aWC0Wn0VkaC0U", 2130275415).equals(var0)) {
         if (S.d("hpGqLhKbNrJu+8KO", -1793528532).equals(var0)) {
            if (!var7 && !var8) {
               return var6 && var2 == 2 && Math.abs(var3) < 1.2F && var4 < -6.0F ? -592138 : -14013904;
            } else {
               return -592138;
            }
         } else if (S.d("GpEYXTFH2vr5pw==", 1978357075).equals(var0)) {
            return -14343125;
         } else {
            return S.d("wgJcjjyRd4StCw==", 1516160399).equals(var0) ? -526605 : -7365976;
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
      if (S.d("AVfZYFVDkYV8ww==", -405477336).equals(var0)) {
         return -13356486;
      } else if (S.d("3F/nHo8YgJYhjWAeBtZfPbAPCGScHo7tAkKY4X4G/lB+vQ==", 475507146).equals(var0)) {
         return -5721409;
      } else {
         return S.d("Ym5i3KPwu/1dI8VSpEY=", -889187818).equals(var0) ? -9810370 : -132105;
      }
   }

   private static int eyes(String var0) {
      if (S.d("iVtFvSs1+5PwNDkujW4=", -441510099).equals(var0)
         || S.d("Wdt+5tXJkmWiZeGbeXk=", 1004509350).equals(var0)
         || S.d("/Py611Q1oN8SGw==", 619039665).equals(var0)) {
         return -11559958;
      } else if (S.d("n470DU8SqruRAzkamBbKkJiDU+1CTSADkzTslEaGnrrCIg==", -1496103817).equals(var0)) {
         return -1531840;
      } else {
         return S.d("2Ds0+8GgH2g0z9xw5TUCBAfjeg+5j9H8", 1467353625).equals(var0) ? -7026370 : -995526;
      }
   }

   static Recovered_2e.Part bunny(boolean var0) {
      Recovered_2e.Part var1 = root(S.d("UR/byiAqadfc6Q==", -1650094934));
      var1.child(new Recovered_2e.Part(S.d("nMIkiaq7+Fw=", -1215752891), 0.0F, 0.0F, 0.0F))
         .box(-5.0F, -7.0F, -3.0F, 10.0F, 7.0F, 9.0F)
         .box(-4.0F, -8.0F, -2.0F, 8.0F, 1.0F, 7.0F);
      var1.child(new Recovered_2e.Part(S.d("0R2trpX0r6s=", 679803655), 0.0F, 0.0F, 0.0F))
         .box(-5.0F, -2.0F, -6.0F, 3.0F, 2.0F, 4.0F)
         .box(2.0F, -2.0F, -6.0F, 3.0F, 2.0F, 4.0F)
         .box(-2.5F, -3.0F, -5.0F, 2.0F, 3.0F, 2.0F)
         .box(0.5F, -3.0F, -5.0F, 2.0F, 3.0F, 2.0F);
      var1.child(new Recovered_2e.Part(S.d("IkxCErf/XfQ=", 1430502309), 0.0F, 0.0F, 0.0F)).box(-2.0F, -6.0F, 6.0F, 4.0F, 4.0F, 3.0F);
      Recovered_2e.Part var2 = var1.child(new Recovered_2e.Part(S.d("s2Sl8dJZnog=", -1907105451), 0.0F, -7.0F, -1.0F));
      var2.box(-5.5F, -9.0F, -4.5F, 11.0F, 9.0F, 9.0F);
      var2.box(-4.5F, -10.0F, -3.5F, 9.0F, 1.0F, 7.0F);
      var2.box(-6.5F, -4.0F, -3.5F, 13.0F, 3.0F, 7.0F);

      for (byte var3 = -1; var3 <= 1; var3 += 2) {
         if (var0) {
            Recovered_2e.Part var4 = var2.child(new Recovered_2e.Part(S.d("3nWWTPfh", -326482131), var3 * 6.5F, -8.5F, -0.5F));
            var4.rz = -var3 * 14.0F;
            var4.box(-1.75F, 0.0F, -1.0F, 3.5F, 11.0F, 2.0F);
         } else {
            Recovered_2e.Part var5 = var2.child(new Recovered_2e.Part(S.d("F0jhK021", -1310002568), var3 * 2.5F, -10.0F, 0.0F));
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
            boolean var6 = S.d("MCMlanPAftw=", 2002150713).equals(var1);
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

                  return S.d("T4XGvZdms/xigQ==", -235454744).equals(var0) ? -3588510 : -14016998;
               }

               if (Recovered_1a.in(var7, 2.4F, 4.6F) && Recovered_1a.near(var4, -2.5F)) {
                  return -25164;
               }

               if (Recovered_1a.near(var3, 0.0F) && Recovered_1a.near(var4, -3.5F)) {
                  return -886120;
               }
            }

            if (S.d("qSjLttZr", 186972131).equals(var1) && var2 == 2 && Recovered_1a.near(var3, 0.0F) && Recovered_1a.in(var4, -10.6F, 9.6F)) {
               return Recovered_1a.inner(var0);
            } else {
               return S.d("8UTmlWF2/kk=", -340115039).equals(var1)
                  ? Recovered_1a.fur(-1, var1, var3, var4, var5)
                  : Recovered_1a.fur(Recovered_1a.bunnyCoat(var0, var1, var2, var3, var4, var5), var1, var3, var4, var5);
            }
         }

         @Override
         public String key() {
            return S.d("D4/hYQnM4tcqJywD", -1750366080) + var0 + S.d("ND4=", -859793686) + Recovered_1a.eyes;
         }
      };
   }

   private static int inner(String var0) {
      return S.d("GV3FzVXZPQdq9A==", -1584843975).equals(var0) ? -1465421 : -543548;
   }

   private static int bunnyCoat(String var0, String var1, int var2, float var3, float var4, float var5) {
      boolean var6 = S.d("CBtLtERIE6g=", 1715566163).equals(var1) && (var2 == 2 || var2 == 1);
      if (!S.d("BmCuwao+QPbR/Q==", 915339590).equals(var0)) {
         int var11;
         int var12;
         if (S.d("rwKjAB3mITsSKA==", -394031398).equals(var0)) {
            var11 = -461069;
            var12 = -1;
         } else if (S.d("etPK9AneUDg=", 297379595).equals(var0)) {
            var11 = -5855316;
            var12 = -2565668;
         } else if (S.d("QOOUQLSUadk2fA==", -1706759622).equals(var0)) {
            var11 = -6657467;
            var12 = -3299709;
         } else if (S.d("t2xUH0Mcwco=", -1094833128).equals(var0)) {
            var11 = -14632;
            var12 = -6418;
         } else {
            var11 = -1855886;
            var12 = -664134;
         }

         if (var6 || S.d("y461EhMaVlE=", 280214033).equals(var1)) {
            return var12;
         } else {
            return S.d("tM7oYdEArjE=", 1287553666).equals(var1) && var2 == 2 && var4 > -3.2F ? var12 : var11;
         }
      } else {
         int var7 = -13685709;
         int var8 = -328966;
         if (S.d("Ebxc0mS2", 405613955).equals(var1)) {
            return var7;
         }

         if (!S.d("EW7kKPmAiPE=", 1022092902).equals(var1)) {
            if (S.d("G2wb6A/CIz0=", -1466424732).equals(var1)) {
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
