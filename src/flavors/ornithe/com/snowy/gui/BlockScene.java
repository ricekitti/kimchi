package com.snowy.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_14999373;
import net.minecraft.unmapped.C_15815210;
import net.minecraft.unmapped.C_28786548;
import net.minecraft.unmapped.C_37925375;
import net.minecraft.unmapped.C_53524147;
import net.minecraft.unmapped.C_75957563;
import net.minecraft.unmapped.C_83717615;
import net.minecraft.unmapped.C_75957563.C_68309369;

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
      C_37925375.m_10221654(256);
      C_37925375.m_55305366();
      C_37925375.m_62426402();
      C_37925375.m_94091499(true);
      C_37925375.m_94088189();
      C_37925375.m_55656894(770, 771, 1, 0);
      C_37925375.m_64123799();
      C_37925375.m_36201038(this.sx, this.sy, 150.0F);
      C_37925375.m_77345436(this.scale, -this.scale, this.scale);
      C_37925375.m_51248307(28.0F, 1.0F, 0.0F, 0.0F);
      C_37925375.m_51248307(142.0F, 0.0F, 1.0F, 0.0F);
      C_37925375.m_36201038(-this.cx, -this.cy, -this.cz);
      C_14999373.m_00064778();
      C_37925375.m_33736929();
      C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
      Minecraft.m_20213497().m_65924382().m_69671809(C_83717615.f_81085627);
   }

   void end() {
      C_14999373.m_94129982();
      C_37925375.m_73776498();
      C_37925375.m_23590488();
      C_37925375.m_10221654(256);
      C_37925375.m_04437956();
      C_37925375.m_33736929();
      C_37925375.m_94088189();
      C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
   }

   void block(C_15815210 var1, float var2, float var3, float var4, float var5) {
      C_37925375.m_55305366();
      C_37925375.m_36201038(var2, var3, var4);
      if (var5 < 1.0F) {
         C_37925375.m_36201038(0.5F, 0.5F, 0.5F);
         C_37925375.m_77345436(var5, var5, var5);
         C_37925375.m_36201038(-0.5F, -0.5F, -0.5F);
      }

      C_37925375.m_51248307(-90.0F, 0.0F, 1.0F, 0.0F);
      Minecraft.m_20213497().m_01427411().m_16994135(var1, 1.0F);
      C_37925375.m_23590488();
   }

   void bed() {
      C_15815210 var1 = C_53524147.f_43394770
         .m_52891069()
         .m_58033855(C_75957563.f_65057992, C_68309369.f_03685706)
         .m_58033855(C_75957563.f_65472434, Boolean.FALSE)
         .m_58033855(C_75957563.f_68133861, C_28786548.f_13837784);
      this.block(var1, 0.0F, 0.0F, 0.0F, 1.0F);
      this.block(var1.m_58033855(C_75957563.f_65057992, C_68309369.f_16643053), 1.0F, 0.0F, 0.0F, 1.0F);
      C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
   }
}
