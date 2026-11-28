package com.snowy.util;

import org.lwjgl.opengl.GL11;

public final class KnockbackArrow {
   private static final double DISTANCE = 34.0;

   private KnockbackArrow() {
   }

   public static void draw(ave var0, double var1, double var3, double var5, double var7, int var9) {
      double var10 = Math.hypot(var5, var7);
      if (!(var10 <= 1.0E-6)) {
         var5 /= var10;
         var7 /= var10;
         Object var12 = var0.ac() != null ? var0.ac() : var0.h;
         double var13 = Math.toRadians(((pk)var12).y);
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
            bfl.E();

            try {
               bfl.b(var1 + var19 * 34.0, var3 + var21 * 34.0, 0.0);
               bfl.b(var25, 0.0F, 0.0F, 1.0F);
               bfl.x();
               GL11.glDisable(3553);
               bfl.f();
               GL11.glDisable(2896);
               bfl.p();
               GL11.glDisable(2884);
               bfl.i();
               GL11.glDisable(2929);
               bfl.l();
               bfl.a(770, 771, 1, 0);
               bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
               GL11.glEnable(2848);
               int var27 = -1879048192;
               chevron(0.6, 0.6, -4.0, 3.2F, var27);
               chevron(0.6, 0.6, 2.0, 3.2F, var27);
               chevron(0.0, 0.0, -4.0, 2.0F, var9);
               chevron(0.0, 0.0, 2.0, 2.0F, Math.round((var9 >>> 24) * 0.55F) << 24 | var9 & 16777215);
            } finally {
               GL11.glLineWidth(1.0F);
               GL11.glDisable(2848);
               bfl.F();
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
      bfx var12 = bfx.a();
      bfd var13 = var12.c();
      GL11.glLineWidth(var6);
      var13.a(3, bms.f);
      var13.b(var0 - 4.5, var2 + var4 + 5.0, 0.0).a(var9, var10, var11, var8).d();
      var13.b(var0, var2 + var4, 0.0).a(var9, var10, var11, var8).d();
      var13.b(var0 + 4.5, var2 + var4 + 5.0, 0.0).a(var9, var10, var11, var8).d();
      var12.b();
   }
}
