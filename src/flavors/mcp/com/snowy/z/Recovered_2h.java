package com.snowy.z;

import com.snowy.auth.S;

final class Recovered_2h {
   static final int IN_OUT = 0;
   static final int IN = 1;
   static final int OUT = 2;
   static final int BACK = 3;

   private Recovered_2h() {
   }

   static float clamp01(float var0) {
      return var0 < 0.0F ? 0.0F : (var0 > 1.0F ? 1.0F : var0);
   }

   static float easeInOutSine(float var0) {
      return (float)(-(Math.cos(Math.PI * clamp01(var0)) - 1.0) / 2.0);
   }

   static float easeInQuad(float var0) {
      var0 = clamp01(var0);
      return var0 * var0;
   }

   static float easeOutQuad(float var0) {
      var0 = clamp01(var0);
      return 1.0F - (1.0F - var0) * (1.0F - var0);
   }

   static float easeOutBack(float var0) {
      var0 = clamp01(var0);
      float var1 = 1.70158F;
      return 1.0F + (var1 + 1.0F) * (float)Math.pow(var0 - 1.0F, 3.0) + var1 * (float)Math.pow(var0 - 1.0F, 2.0);
   }

   private static float ease(int var0, float var1) {
      switch (var0) {
         case 1:
            return easeInQuad(var1);
         case 2:
            return easeOutQuad(var1);
         case 3:
            return easeOutBack(var1);
         default:
            return easeInOutSine(var1);
      }
   }

   static float track(float var0, float[] var1, float[] var2, int[] var3) {
      var0 -= (float)Math.floor(var0);

      for (int var4 = 1; var4 < var1.length; var4++) {
         if (var0 <= var1[var4]) {
            float var5 = var1[var4] - var1[var4 - 1];
            float var6 = var5 <= 0.0F ? 1.0F : (var0 - var1[var4 - 1]) / var5;
            return var2[var4 - 1] + (var2[var4] - var2[var4 - 1]) * ease(var3[var4], var6);
         }
      }

      return var2[var2.length - 1];
   }

   static float lerp(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   static float[] flap(float var0) {
      float var1 = track(var0, new float[]{0.0F, 0.32F, 1.0F}, new float[]{28.0F, -26.0F, 28.0F}, new int[]{0, 1, 0});
      float var2 = track(var0, new float[]{0.0F, 0.32F, 0.7F, 1.0F}, new float[]{30.0F, 18.0F, 44.0F, 30.0F}, new int[]{0, 2, 0, 0});
      return new float[]{var2, var1};
   }

   static float[] idleWings(float var0) {
      float var1 = easeInOutSine((float)(Math.sin(var0 * 1.6F) * 0.5 + 0.5));
      return new float[]{lerp(48.0F, 40.0F, var1), lerp(-2.0F, 4.0F, var1)};
   }

   static float[] glideWings(float var0) {
      return new float[]{8.0F, 8.0F + (float)Math.sin(var0 * 3.0F) * 2.5F};
   }

   static float[] foldedWings() {
      return new float[]{80.0F, -6.0F};
   }

   static void applyWings(Recovered_2i.Part var0, Recovered_2i.Part var1, float var2, float var3) {
      var0.ry = -var2;
      var1.ry = var2;
      var0.rz = -var3;
      var1.rz = var3;
   }

   static void tailWhip(Recovered_2i.Part var0, float var1, float var2, float var3) {
      int var4 = 0;

      for (Recovered_2i.Part var5 = var0; var5 != null; var4++) {
         if (var4 != 0) {
            var5.rz = (float)Math.sin(var1 * var3 - var4 * 0.8F) * var2;
         }

         var5 = nextTail(var5);
      }
   }

   private static Recovered_2i.Part nextTail(Recovered_2i.Part var0) {
      for (Recovered_2i.Part var2 : var0.children) {
         if (S.d("XBHkBlE7mqc=", -1049209023).equals(var2.name)) {
            return var2;
         }
      }

      return null;
   }

   static Recovered_2i.Part child(Recovered_2i.Part var0, String var1) {
      for (Recovered_2i.Part var3 : var0.children) {
         if (var1.equals(var3.name)) {
            return var3;
         }
      }

      return null;
   }

   static void sitting(Recovered_2i.Part var0, float var1, boolean var2) {
      var0.sx = var0.sy = var0.sz = 1.0F;
      var0.rx = 0.0F;
      Recovered_2i.Part var3 = child(var0, S.d("VSNzbNu/3RA=", -1913949589));
      if (var3 != null) {
         var3.rz = 0.0F;
         float var4 = (float)Math.floor(var1 / 3.0F);
         float var5 = easeInOutSine(var1 / 3.0F - var4);
         var3.ry = lerp(lookAt(var4 - 1.0F), lookAt(var4), var5);
         var3.rx = lerp(nod(var4 - 1.0F), nod(var4), var5);
         float var6 = var1 % 4.3F / 4.3F;

         for (Recovered_2i.Part var8 : var3.children) {
            if (S.d("93gdNKHS", -1731739536).equals(var8.name)) {
               var8.rx = var6 > 0.92F ? (float)Math.sin((var6 - 0.92F) / 0.08F * Math.PI * 2.0) * (var2 ? 16.0F : 10.0F) : 0.0F;
               if (var2 && var8.py <= -10.0F) {
                  var8.rz = var8.px < 0.0F ? -8.0F : 8.0F;
               }
            }
         }
      }

      Recovered_2i.Part var9 = child(var0, S.d("vtHGIFztCbs=", -1248485545));
      if (var9 != null && !var2) {
         tailWhip(var9, var1, 14.0F, 2.2F);
      }
   }

   private static float lookAt(float var0) {
      float var1 = (float)Math.sin(var0 * 12.9898F) * 43758.547F;
      var1 -= (float)Math.floor(var1);
      return (var1 - 0.5F) * 50.0F;
   }

   private static float nod(float var0) {
      float var1 = (float)Math.sin(var0 * 78.233F) * 12345.678F;
      var1 -= (float)Math.floor(var1);
      return (var1 - 0.5F) * 14.0F;
   }

   static boolean blink(float var0) {
      return var0 % 3.7F < 0.13F;
   }

   static void drowsy(Recovered_2i.Part var0, float var1) {
      Recovered_2i.Part var2 = child(var0, S.d("4U05mB0KUws=", 2028338572));
      if (var2 != null) {
         var2.rx = var2.rx + lerp(0.0F, 24.0F, easeInOutSine(var1));
         var2.ry *= 1.0F - var1;
      }

      squash(var0, lerp(1.0F, 0.9F, easeInOutSine(var1)));
   }

   static float catLying(Recovered_2i.Part var0, float var1, float var2) {
      float var3 = easeInOutSine(var1);

      for (Recovered_2i.Part var5 : var0.children) {
         if (var5.name.startsWith(S.d("JNUBiPV3", 2090322439))) {
            var5.rx = 0.0F;
            var5.sy = lerp(1.0F, 0.2F, var3);
         } else if (S.d("kMbPIQLGgso=", 1948949763).equals(var5.name)) {
            var5.rx = lerp(0.0F, 14.0F, var3);
            var5.ry = 0.0F;
            var5.py = lerp(-9.0F, -6.5F, var3);
         } else if (S.d("7PSW/gRIhm8=", -1293834754).equals(var5.name)) {
            var5.rx = lerp(-20.0F, 80.0F, var3);
            tailWhip(var5, var2, 3.0F, 0.8F);
            int var6 = 0;

            for (Recovered_2i.Part var7 = nextTail(var5); var7 != null; var6++) {
               var7.rz += 22.0F * var3;
               var7 = nextTail(var7);
            }
         }
      }

      float var8 = (float)Math.sin(var2 * 2.2F) * 0.03F * var3;
      var0.sy = 1.0F + var8;
      var0.sx = var0.sz = 1.0F - var8 * 0.5F;
      var0.rx = 0.0F;
      return lerp(0.0F, 2.0F, var3);
   }

   static void bunnySleep(Recovered_2i.Part var0, float var1, float var2, boolean var3) {
      float var4 = easeInOutSine(var1);
      float var5 = (float)Math.sin(var2 * 2.4F) * 0.03F * var4;
      var0.sy = lerp(1.0F, 0.84F, var4) + var5;
      var0.sx = var0.sz = lerp(1.0F, 1.1F, var4) - var5 * 0.5F;
      Recovered_2i.Part var6 = child(var0, S.d("Tmjp1zDFppY=", -193768935));
      if (var6 != null) {
         var6.rx += 16.0F * var4;
         var6.ry *= 1.0F - var4;
         if (!var3) {
            for (Recovered_2i.Part var8 : var6.children) {
               if (S.d("kFTXODmB", -1047909025).equals(var8.name)) {
                  float var9 = var8.px < 0.0F ? -1.0F : 1.0F;
                  var8.rx = lerp(var8.rx, -40.0F, var4);
                  var8.rz = lerp(var9 * 8.0F, var9 * 28.0F, var4);
               }
            }
         }
      }
   }

   static float happy(Recovered_2i.Part var0, float var1, boolean var2, float var3) {
      Recovered_2i.Part var4 = child(var0, S.d("/9sq/IeI1ho=", -1729453837));
      if (var2) {
         float var6 = Math.abs((float)Math.sin(var1 * Math.PI * 2.0));
         squash(var0, 1.0F + (var6 - 0.3F) * 0.12F);
         return var6 * 1.5F;
      }

      if (var4 != null) {
         var4.rz = (float)Math.sin(var1 * Math.PI) * 12.0F;
      }

      Recovered_2i.Part var5 = child(var0, S.d("JTlH8+1r9WQ=", 716310279));
      if (var5 != null) {
         tailWhip(var5, var3, 24.0F, 10.0F);
      }

      return 0.0F;
   }

   private static void squash(Recovered_2i.Part var0, float var1) {
      var0.sy = var1;
      var0.sx = var0.sz = 1.0F / (float)Math.sqrt(var1);
   }

   static void zzz(Recovered_2i.Part var0, float var1, float var2) {
      int var3 = 0;

      for (Recovered_2i.Part var5 : var0.children) {
         float var6 = (var1 / 2.4F + var3 / 3.0F) % 1.0F;
         var5.px = var3 * 2.5F + (float)Math.sin(var6 * 6.0F) * 1.5F;
         var5.py = -var6 * 12.0F;
         var5.scale = (var6 > 0.92F ? 0.0F : lerp(0.5F, 1.1F, var6)) * var2;
         var3++;
      }
   }

   static void catWalk(Recovered_2i.Part var0, float var1, float var2) {
      float var3 = track(var1, new float[]{0.0F, 0.5F, 1.0F}, new float[]{32.0F, -32.0F, 32.0F}, new int[]{0, 0, 0});

      for (Recovered_2i.Part var5 : var0.children) {
         if (var5.name.startsWith(S.d("l2AYnSUt", 1475032812))) {
            var5.sy = 1.0F;
         }

         if (S.d("SyZphQfxRYo=", 839415534).equals(var5.name) || S.d("0yhGBdy2TFQ=", 1139679293).equals(var5.name)) {
            var5.rx = var3;
         } else if (S.d("T5iEouIjKQ0=", -415123758).equals(var5.name) || S.d("iDMsVakO5M8=", -722234249).equals(var5.name)) {
            var5.rx = -var3;
         } else if (S.d("pKLfUQTBZic=", 193206396).equals(var5.name)) {
            var5.rx = (float)Math.sin(var1 * Math.PI * 4.0) * 3.0F;
            var5.ry = 0.0F;
            var5.py = -9.0F;
         } else if (S.d("0l/nFAK2uo4=", 829912426).equals(var5.name)) {
            var5.rx = -20.0F;
            tailWhip(var5, var2, 9.0F, 4.0F);
         }
      }

      var0.sx = var0.sy = var0.sz = 1.0F;
      var0.py = -Math.abs((float)Math.sin(var1 * Math.PI * 2.0)) * 0.25F;
   }

   static float bunnyHop(Recovered_2i.Part var0, float var1) {
      float var2 = track(
         var1, new float[]{0.0F, 0.15F, 0.3F, 0.68F, 0.8F, 1.0F}, new float[]{1.0F, 0.82F, 1.18F, 1.02F, 0.8F, 1.0F}, new int[]{0, 2, 2, 0, 1, 3}
      );
      var0.sy = var2;
      var0.sx = var0.sz = 1.0F / (float)Math.sqrt(var2);
      var0.rx = track(var1, new float[]{0.0F, 0.15F, 0.3F, 0.68F, 0.8F, 1.0F}, new float[]{0.0F, 6.0F, 16.0F, -6.0F, -10.0F, 0.0F}, new int[]{0, 2, 2, 0, 1, 3});
      Recovered_2i.Part var3 = child(var0, S.d("381pWOKSBBw=", -976377828));
      if (var3 != null) {
         float var4 = track(var1, new float[]{0.0F, 0.3F, 0.68F, 0.85F, 1.0F}, new float[]{0.0F, -22.0F, -10.0F, 18.0F, 0.0F}, new int[]{0, 2, 0, 1, 3});

         for (Recovered_2i.Part var6 : var3.children) {
            if (S.d("TzbDQylI", 453666916).equals(var6.name)) {
               var6.rx = var4;
            }
         }
      }

      if (!(var1 < 0.15F) && !(var1 > 0.68F)) {
         float var7 = (var1 - 0.15F) / 0.53F;
         return 4.0F * var7 * (1.0F - var7);
      } else {
         return 0.0F;
      }
   }

   static void reset(Recovered_2i.Part var0) {
      var0.sx = var0.sy = var0.sz = 1.0F;
      var0.rx = 0.0F;
      var0.py = 0.0F;
   }
}
