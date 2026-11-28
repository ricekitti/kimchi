package com.snowy.gui;

import afg.a;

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
      bfl.m(256);
      bfl.E();
      bfl.j();
      bfl.a(true);
      bfl.l();
      bfl.a(770, 771, 1, 0);
      bfl.B();
      bfl.b(this.sx, this.sy, 150.0F);
      bfl.a(this.scale, -this.scale, this.scale);
      bfl.b(28.0F, 1.0F, 0.0F, 0.0F);
      bfl.b(142.0F, 0.0F, 1.0F, 0.0F);
      bfl.b(-this.cx, -this.cy, -this.cz);
      avc.b();
      bfl.w();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      ave.A().P().a(bmh.g);
   }

   void end() {
      avc.a();
      bfl.C();
      bfl.F();
      bfl.m(256);
      bfl.f();
      bfl.w();
      bfl.l();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
   }

   void block(alz var1, float var2, float var3, float var4, float var5) {
      bfl.E();
      bfl.b(var2, var3, var4);
      if (var5 < 1.0F) {
         bfl.b(0.5F, 0.5F, 0.5F);
         bfl.a(var5, var5, var5);
         bfl.b(-0.5F, -0.5F, -0.5F);
      }

      bfl.b(-90.0F, 0.0F, 1.0F, 0.0F);
      ave.A().ae().a(var1, 1.0F);
      bfl.F();
   }

   void bed() {
      alz var1 = afi.C.Q().a(afg.a, a.b).a(afg.b, Boolean.FALSE).a(afg.O, cq.f);
      this.block(var1, 0.0F, 0.0F, 0.0F, 1.0F);
      this.block(var1.a(afg.a, a.a), 1.0F, 0.0F, 0.0F, 1.0F);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
   }
}
