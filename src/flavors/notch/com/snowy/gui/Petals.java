package com.snowy.gui;

import java.util.Random;

final class Petals {
   private static final int COUNT = 14;
   private final float[][] petals = new float[14][];
   private final Random random = new Random();
   private long last;
   private float clock;

   void draw(float var1, float var2, float var3, float var4, int var5) {
      long var6 = System.nanoTime();
      float var8 = this.last == 0L ? 0.0F : Math.min(0.05F, (float)(var6 - this.last) / 1.0E9F);
      this.last = var6;
      this.clock += var8;

      for (int var9 = 0; var9 < 14; var9++) {
         float[] var10 = this.petals[var9];
         if (var10 == null) {
            var10 = this.petals[var9] = this.spawn(this.random.nextFloat());
         }

         var10[1] += var10[2] * var8;
         var10[0] += (float)Math.sin(this.clock * 0.9F + var10[3]) * 0.012F * var8 + 0.006F * var8;
         if (var10[1] > 1.05F || var10[0] > 1.05F) {
            this.petals[var9] = var10 = this.spawn(-0.05F);
         }

         float var11 = var1 + var10[0] * var3;
         float var12 = var2 + var10[1] * var4;
         float var13 = var10[4];
         float var14 = var10[3] + this.clock * var10[5];
         float var15 = Math.min(1.0F, Math.min((var10[1] + 0.05F) * 6.0F, (1.05F - var10[1]) * 4.0F));
         int var16 = var5 & 16777215;
         Draw.softCircle(var11, var12, var13 * 3.4F, Math.round(38.0F * var15) << 24 | var16);
         Draw.petal(var11, var12, var13 * 1.5F, var13 * 0.75F, var14, Math.round(140.0F * var15) << 24 | Draw.lerp(var5 | 0xFF000000, -1, 0.35F) & 16777215);
      }
   }

   private float[] spawn(float var1) {
      return new float[]{
         this.random.nextFloat() * 1.05F - 0.05F,
         var1,
         0.022F + this.random.nextFloat() * 0.03F,
         this.random.nextFloat() * 6.28F,
         1.1F + this.random.nextFloat() * 1.3F,
         (this.random.nextFloat() - 0.5F) * 2.4F
      };
   }
}
