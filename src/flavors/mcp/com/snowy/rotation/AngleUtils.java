package com.snowy.rotation;

import java.util.Random;
import net.minecraft.util.MathHelper;

public final class AngleUtils {
   private AngleUtils() {
   }

   public static float[] step(float var0, float var1, float var2, float var3, int var4, float var5, int var6, Random var7) {
      if (var4 >= 30) {
         return new float[]{var0 + MathHelper.wrapAngleTo180_float(var2 - var0), var3};
      }

      float var8 = MathHelper.wrapAngleTo180_float(var2 - var0);
      float var9 = var3 - var1;
      float var10 = (float)Math.sqrt(var8 * var8 + var9 * var9);
      if (var10 < 0.001F) {
         return new float[]{var0, var1};
      }

      float var11 = var4 / 30.0F;
      float var12 = var11 * var11 * 180.0F;
      float var13 = var6;
      float var14 = 0.6F * (var13 / 100.0F);
      if (var14 > 0.001F && var7 != null) {
         var12 *= 1.0F - var14 / 2.0F + (float)(var7.nextDouble() * var14);
      }

      float var15 = Math.min(1.0F, var10 / 180.0F);
      float var16 = (float)Math.pow(var15, 0.7);
      float var17 = var13 / 100.0F;
      float var18 = Math.max(0.8F, 1.0F - var17 * (1.0F - var16));
      float var19 = Math.min(var12 * var18 * var5, var10) / var10;
      return new float[]{var0 + var8 * var19, var1 + var9 * var19};
   }

   public static float quantize(float var0, float var1, float var2, boolean var3) {
      float var4 = var3 ? var1 + MathHelper.wrapAngleTo180_float(var0 - var1) : var0;
      float var5 = var2 * 0.6F + 0.2F;
      double var6 = var5 * var5 * var5 * 1.2;
      return var6 <= 0.0 ? var4 : var1 + (float)(Math.round((var4 - var1) / var6) * var6);
   }

   public static float clampPitch(float var0) {
      return MathHelper.clamp_float(var0, -90.0F, 90.0F);
   }

   public static float between(float var0, float var1, float var2, float var3) {
      double var4 = Math.toRadians(var0);
      double var6 = Math.toRadians(var1);
      double var8 = Math.toRadians(var2);
      double var10 = Math.toRadians(var3);
      double var12 = Math.cos(var6) * Math.cos(var10) * Math.cos(var4 - var8) + Math.sin(var6) * Math.sin(var10);
      return (float)Math.toDegrees(Math.acos(Math.max(-1.0, Math.min(1.0, var12))));
   }

   public static boolean inFov(float var0, float var1, float var2, float var3, float var4) {
      return var0 >= 360.0F || between(var3, var4, var1, var2) <= var0 / 2.0F;
   }
}
