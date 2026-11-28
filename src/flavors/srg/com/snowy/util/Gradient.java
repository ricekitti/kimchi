package com.snowy.util;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;

public final class Gradient {
   private static final float LEAN = 0.5F;

   private Gradient() {
   }

   public static int at(int[] var0, float var1) {
      if (var0.length == 1) {
         return var0[0] | 0xFF000000;
      }

      var1 = Math.max(0.0F, Math.min(1.0F, var1));
      float var2 = var1 * (var0.length - 1);
      int var3 = Math.min(var0.length - 2, (int)var2);
      float var4 = var2 - var3;
      var4 = var4 * var4 * (3.0F - 2.0F * var4);
      return mix(var0[var3], var0[var3 + 1], var4);
   }

   public static float along(float var0, float var1, float var2, float var3, float var4, float var5) {
      float var6 = var2 - var0 + (var3 - var1) * 0.5F;
      return var6 <= 0.0F ? 0.0F : (var4 - var0 + (var5 - var1) * 0.5F) / var6;
   }

   public static void rect(float var0, float var1, float var2, float var3, int[] var4, int var5) {
      rect(var0, var1, var2, var3, var0, var1, var2, var3, var4, var5);
   }

   public static void rect(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, int[] var8, int var9) {
      if (!(var2 <= var0) && !(var3 <= var1)) {
         begin();
         Tessellator var10 = Tessellator.func_178181_a();
         WorldRenderer var11 = var10.func_178180_c();
         var11.func_181668_a(7, DefaultVertexFormats.field_181706_f);
         int var12 = Math.max(1, Math.min(48, Math.round((var2 - var0) / 6.0F)));

         for (int var13 = 0; var13 < var12; var13++) {
            float var14 = var0 + (var2 - var0) * var13 / var12;
            float var15 = var0 + (var2 - var0) * (var13 + 1) / var12;
            vertex(var11, var14, var3, colour(var8, var9, var4, var5, var6, var7, var14, var3));
            vertex(var11, var15, var3, colour(var8, var9, var4, var5, var6, var7, var15, var3));
            vertex(var11, var15, var1, colour(var8, var9, var4, var5, var6, var7, var15, var1));
            vertex(var11, var14, var1, colour(var8, var9, var4, var5, var6, var7, var14, var1));
         }

         var10.func_78381_a();
         end();
      }
   }

   public static void frame(float var0, float var1, float var2, float var3, float var4, int[] var5, int var6) {
      float var7 = var0 - var4;
      float var8 = var1 - var4;
      float var9 = var2 + var4;
      float var10 = var3 + var4;
      rect(var7, var8, var9, var1, var7, var8, var9, var10, var5, var6);
      rect(var7, var3, var9, var10, var7, var8, var9, var10, var5, var6);
      rect(var7, var1, var0, var3, var7, var8, var9, var10, var5, var6);
      rect(var2, var1, var9, var3, var7, var8, var9, var10, var5, var6);
   }

   private static int colour(int[] var0, int var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      return at(var0, along(var2, var3, var4, var5, var6, var7)) & 16777215 | var1 << 24;
   }

   private static void vertex(WorldRenderer var0, float var1, float var2, int var3) {
      var0.func_181662_b(var1, var2, 0.0)
         .func_181666_a((var3 >> 16 & 0xFF) / 255.0F, (var3 >> 8 & 0xFF) / 255.0F, (var3 & 0xFF) / 255.0F, (var3 >>> 24) / 255.0F)
         .func_181675_d();
   }

   private static void begin() {
      GlStateManager.func_179090_x();
      GlStateManager.func_179147_l();
      GlStateManager.func_179118_c();
      GlStateManager.func_179120_a(770, 771, 1, 0);
      GlStateManager.func_179103_j(7425);
   }

   private static void end() {
      GlStateManager.func_179103_j(7424);
      GlStateManager.func_179084_k();
      GlStateManager.func_179141_d();
      GlStateManager.func_179098_w();
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
   }

   public static int mix(int var0, int var1, float var2) {
      int var3 = Math.round((var0 >> 16 & 0xFF) + ((var1 >> 16 & 0xFF) - (var0 >> 16 & 0xFF)) * var2);
      int var4 = Math.round((var0 >> 8 & 0xFF) + ((var1 >> 8 & 0xFF) - (var0 >> 8 & 0xFF)) * var2);
      int var5 = Math.round((var0 & 0xFF) + ((var1 & 0xFF) - (var0 & 0xFF)) * var2);
      return 0xFF000000 | var3 << 16 | var4 << 8 | var5;
   }
}
