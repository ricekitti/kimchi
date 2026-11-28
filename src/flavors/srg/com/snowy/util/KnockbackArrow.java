package com.snowy.util;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import org.lwjgl.opengl.GL11;

public final class KnockbackArrow {
   private static final double DISTANCE = 34.0;

   private KnockbackArrow() {
   }

   public static void draw(Minecraft var0, double var1, double var3, double var5, double var7, int var9) {
      double var10 = Math.hypot(var5, var7);
      if (!(var10 <= 1.0E-6)) {
         var5 /= var10;
         var7 /= var10;
         Object var12 = var0.func_175606_aa() != null ? var0.func_175606_aa() : var0.field_71439_g;
         double var13 = Math.toRadians(((Entity)var12).field_70177_z);
         double var15 = -Math.sin(var13);
         double var17 = Math.cos(var13);
         double var19 = -(var5 * var17 - var7 * var15);
         double var21 = -(var5 * var15 + var7 * var17);
         double var23 = Math.hypot(var19, var21);
         if (!(var23 <= 1.0E-6)) {
            var19 /= var23;
            var21 /= var23;
            float var25 = (float)(Math.toDegrees(Math.atan2(var21, var19)) + 90.0);
            GlSave var26 = GlSave.capture();
            GlStateManager.func_179094_E();

            try {
               GlStateManager.func_179137_b(var1 + var19 * 34.0, var3 + var21 * 34.0, 0.0);
               GlStateManager.func_179114_b(var25, 0.0F, 0.0F, 1.0F);
               GlStateManager.func_179090_x();
               GL11.glDisable(3553);
               GlStateManager.func_179140_f();
               GL11.glDisable(2896);
               GlStateManager.func_179129_p();
               GL11.glDisable(2884);
               GlStateManager.func_179097_i();
               GL11.glDisable(2929);
               GlStateManager.func_179147_l();
               GlStateManager.func_179120_a(770, 771, 1, 0);
               GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
               GL11.glEnable(2848);
               int var27 = -1879048192;
               chevron(0.6, 0.6, -4.0, 3.2F, var27);
               chevron(0.6, 0.6, 2.0, 3.2F, var27);
               chevron(0.0, 0.0, -4.0, 2.0F, var9);
               chevron(0.0, 0.0, 2.0, 2.0F, Math.round((var9 >>> 24) * 0.55F) << 24 | var9 & 16777215);
            } finally {
               GL11.glLineWidth(1.0F);
               GL11.glDisable(2848);
               GlStateManager.func_179121_F();
               var26.restore();
            }
         }
      }
   }

   private static void chevron(double var0, double var2, double var4, float var6, int var7) {
      float var8 = (var7 >>> 24) / 255.0F;
      float var9 = (var7 >> 16 & 0xFF) / 255.0F;
      float var10 = (var7 >> 8 & 0xFF) / 255.0F;
      float var11 = (var7 & 0xFF) / 255.0F;
      Tessellator var12 = Tessellator.func_178181_a();
      WorldRenderer var13 = var12.func_178180_c();
      GL11.glLineWidth(var6);
      var13.func_181668_a(3, DefaultVertexFormats.field_181706_f);
      var13.func_181662_b(var0 - 4.5, var2 + var4 + 5.0, 0.0).func_181666_a(var9, var10, var11, var8).func_181675_d();
      var13.func_181662_b(var0, var2 + var4, 0.0).func_181666_a(var9, var10, var11, var8).func_181675_d();
      var13.func_181662_b(var0 + 4.5, var2 + var4 + 5.0, 0.0).func_181666_a(var9, var10, var11, var8).func_181675_d();
      var12.func_78381_a();
   }
}
