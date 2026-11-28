package com.snowy.gui;

import net.minecraft.block.BlockBed;
import net.minecraft.block.BlockBed.EnumPartType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;

final class BlockScene {
   static final float PITCH = 28.0F;
   static final float YAW = 142.0F;
   private final float sx;
   private final float sy;
   private final float scale;
   private final float cx;
   private final float cy;
   private final float cz;

   BlockScene(float var1, float var2, float var3, float var4, float var5, float var6) {
      this.sx = var1;
      this.sy = var2;
      this.scale = var3;
      this.cx = var4;
      this.cy = var5;
      this.cz = var6;
   }

   static BlockScene centred(float var0, float var1, float var2, float[] var3) {
      return new BlockScene(var0, var1, var2, (var3[0] + var3[1]) / 2.0F, (var3[2] + var3[3]) / 2.0F, (var3[4] + var3[5]) / 2.0F);
   }

   static float fit(float[] var0, float var1, float var2) {
      float var3 = var0[1] - var0[0];
      float var4 = var0[3] - var0[2];
      float var5 = var0[5] - var0[4];
      double var6 = Math.toRadians(142.0);
      double var8 = Math.toRadians(28.0);
      float var10 = (float)Math.abs(Math.cos(var6));
      float var11 = (float)Math.abs(Math.sin(var6));
      float var12 = var3 * var10 + var5 * var11;
      float var13 = var3 * var11 + var5 * var10;
      float var14 = var4 * (float)Math.cos(var8) + var13 * (float)Math.sin(var8);
      return Math.min(var1 / Math.max(0.5F, var12), var2 / Math.max(0.5F, var14));
   }

   float[] project(float var1, float var2, float var3) {
      double var4 = Math.toRadians(142.0);
      double var6 = Math.toRadians(28.0);
      float var8 = var1 - this.cx;
      float var9 = var2 - this.cy;
      float var10 = var3 - this.cz;
      float var11 = (float)(var8 * Math.cos(var4) + var10 * Math.sin(var4));
      float var12 = (float)(-var8 * Math.sin(var4) + var10 * Math.cos(var4));
      float var13 = (float)(var9 * Math.cos(var6) - var12 * Math.sin(var6));
      return new float[]{this.sx + this.scale * var11, this.sy - this.scale * var13};
   }

   BlockScene pinned(float var1, float var2, float var3, float var4, float var5) {
      float[] var6 = this.project(var1, var2, var3);
      return new BlockScene(this.sx + var4 - var6[0], this.sy + var5 - var6[1], this.scale, this.cx, this.cy, this.cz);
   }

   void begin() {
      GlStateManager.func_179086_m(256);
      GlStateManager.func_179094_E();
      GlStateManager.func_179126_j();
      GlStateManager.func_179132_a(true);
      GlStateManager.func_179147_l();
      GlStateManager.func_179120_a(770, 771, 1, 0);
      GlStateManager.func_179091_B();
      GlStateManager.func_179109_b(this.sx, this.sy, 150.0F);
      GlStateManager.func_179152_a(this.scale, -this.scale, this.scale);
      GlStateManager.func_179114_b(28.0F, 1.0F, 0.0F, 0.0F);
      GlStateManager.func_179114_b(142.0F, 0.0F, 1.0F, 0.0F);
      GlStateManager.func_179109_b(-this.cx, -this.cy, -this.cz);
      RenderHelper.func_74519_b();
      GlStateManager.func_179098_w();
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
      Minecraft.func_71410_x().func_110434_K().func_110577_a(TextureMap.field_110575_b);
   }

   void end() {
      RenderHelper.func_74518_a();
      GlStateManager.func_179101_C();
      GlStateManager.func_179121_F();
      GlStateManager.func_179086_m(256);
      GlStateManager.func_179140_f();
      GlStateManager.func_179098_w();
      GlStateManager.func_179147_l();
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
   }

   void block(IBlockState var1, float var2, float var3, float var4, float var5) {
      GlStateManager.func_179094_E();
      GlStateManager.func_179109_b(var2, var3, var4);
      if (var5 < 1.0F) {
         GlStateManager.func_179109_b(0.5F, 0.5F, 0.5F);
         GlStateManager.func_179152_a(var5, var5, var5);
         GlStateManager.func_179109_b(-0.5F, -0.5F, -0.5F);
      }

      GlStateManager.func_179114_b(-90.0F, 0.0F, 1.0F, 0.0F);
      Minecraft.func_71410_x().func_175602_ab().func_175016_a(var1, 1.0F);
      GlStateManager.func_179121_F();
   }

   void bed() {
      IBlockState var1 = Blocks.field_150324_C
         .func_176223_P()
         .func_177226_a(BlockBed.field_176472_a, EnumPartType.FOOT)
         .func_177226_a(BlockBed.field_176471_b, Boolean.FALSE)
         .func_177226_a(BlockBed.field_176387_N, EnumFacing.EAST);
      this.block(var1, 0.0F, 0.0F, 0.0F, 1.0F);
      this.block(var1.func_177226_a(BlockBed.field_176472_a, EnumPartType.HEAD), 1.0F, 0.0F, 0.0F, 1.0F);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
   }
}
