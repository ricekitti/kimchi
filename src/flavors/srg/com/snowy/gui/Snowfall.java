package com.snowy.gui;

import com.snowy.auth.S;
import java.util.Random;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;

final class Snowfall {
   private static final int FLAKES = 140;
   private static final float GLYPH_SHARE = 0.05F;
   private static final String GLYPH = S.d("6jY=", -181395166);
   private final Random random = new Random();
   private final float[] x = new float[140];
   private final float[] y = new float[140];
   private final float[] speed = new float[140];
   private final float[] swayPhase = new float[140];
   private final float[] swayWidth = new float[140];
   private final int[] size = new int[140];
   private final float[] glyphScale = new float[140];
   private final float[] angle = new float[140];
   private final float[] spin = new float[140];
   private final int[] alpha = new int[140];
   private int width = -1;
   private int height = -1;
   private long lastNanos;

   void draw(FontRenderer var1, int var2, int var3) {
      if (var2 != this.width || var3 != this.height) {
         this.width = var2;
         this.height = var3;

         for (int var4 = 0; var4 < 140; var4++) {
            this.spawn(var4, this.random.nextFloat() * this.height);
         }

         this.lastNanos = System.nanoTime();
      }

      long var14 = System.nanoTime();
      float var6 = Math.min(0.1F, (float)(var14 - this.lastNanos) / 1.0E9F);
      this.lastNanos = var14;
      double var7 = var14 / 1.0E9;
      int var9 = var1.func_78256_a(S.d("/o8=", -1638767393)) / 2;

      for (int var10 = 0; var10 < 140; var10++) {
         this.y[var10] = this.y[var10] + this.speed[var10] * var6;
         if (this.y[var10] > this.height + 8) {
            this.spawn(var10, -8.0F - this.random.nextFloat() * 20.0F);
         }

         float var11 = this.x[var10] + (float)Math.sin(var7 * 0.9 + this.swayPhase[var10]) * this.swayWidth[var10];
         if (this.size[var10] > 0) {
            int var12 = Math.round(var11);
            int var13 = Math.round(this.y[var10]);
            Gui.func_73734_a(var12, var13, var12 + this.size[var10], var13 + this.size[var10], this.alpha[var10] << 24 | 16777215);
         } else {
            this.angle[var10] = this.angle[var10] + this.spin[var10] * var6;
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(var11, this.y[var10], 0.0F);
            GlStateManager.func_179114_b(this.angle[var10], 0.0F, 0.0F, 1.0F);
            GlStateManager.func_179152_a(this.glyphScale[var10], this.glyphScale[var10], 1.0F);
            GlStateManager.func_179147_l();
            GlStateManager.func_179120_a(770, 771, 1, 0);
            var1.func_78276_b(S.d("JRQ=", 1902433596), -var9, -4, this.alpha[var10] << 24 | 16777215);
            GlStateManager.func_179121_F();
         }
      }
   }

   private void spawn(int var1, float var2) {
      this.x[var1] = this.random.nextFloat() * this.width;
      this.y[var1] = var2;
      this.swayPhase[var1] = this.random.nextFloat() * 6.2832F;
      this.swayWidth[var1] = 2.0F + this.random.nextFloat() * 6.0F;
      if (this.random.nextFloat() < 0.05F) {
         this.size[var1] = 0;
         this.glyphScale[var1] = 0.55F + this.random.nextFloat() * 0.3F;
         this.angle[var1] = this.random.nextFloat() * 360.0F;
         this.spin[var1] = (this.random.nextBoolean() ? 1 : -1) * (15.0F + this.random.nextFloat() * 30.0F);
         this.speed[var1] = 16.0F + this.random.nextFloat() * 12.0F;
         this.alpha[var1] = 170 + this.random.nextInt(60);
      } else {
         this.size[var1] = this.random.nextFloat() < 0.25F ? 2 : 1;
         this.speed[var1] = (this.size[var1] == 2 ? 22 : 12) + this.random.nextFloat() * 14.0F;
         this.alpha[var1] = (this.size[var1] == 2 ? 200 : 120) + this.random.nextInt(50);
      }
   }
}
