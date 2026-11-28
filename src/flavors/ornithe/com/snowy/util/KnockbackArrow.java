package com.snowy.util;

import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_37925375;
import net.minecraft.unmapped.C_42232651;
import net.minecraft.unmapped.C_90362304;
import net.minecraft.unmapped.C_93396801;
import net.minecraft.unmapped.C_96603444;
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
         Object var12 = var0.m_67314413() != null ? var0.m_67314413() : var0.f_28396371;
         double var13 = Math.toRadians(((C_42232651)var12).f_80130373);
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
            C_37925375.m_55305366();

            try {
               C_37925375.m_89474766(var1 + var19 * 34.0, var3 + var21 * 34.0, 0.0);
               C_37925375.m_51248307(var25, 0.0F, 0.0F, 1.0F);
               C_37925375.m_52015173();
               GL11.glDisable(3553);
               C_37925375.m_04437956();
               GL11.glDisable(2896);
               C_37925375.m_96682108();
               GL11.glDisable(2884);
               C_37925375.m_21251773();
               GL11.glDisable(2929);
               C_37925375.m_94088189();
               C_37925375.m_55656894(770, 771, 1, 0);
               C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
               GL11.glEnable(2848);
               int var27 = -1879048192;
               chevron(0.6, 0.6, -4.0, 3.2F, var27);
               chevron(0.6, 0.6, 2.0, 3.2F, var27);
               chevron(0.0, 0.0, -4.0, 2.0F, var9);
               chevron(0.0, 0.0, 2.0, 2.0F, Math.round((var9 >>> 24) * 0.55F) << 24 | var9 & 16777215);
            } finally {
               GL11.glLineWidth(1.0F);
               GL11.glDisable(2848);
               C_37925375.m_23590488();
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
      C_96603444 var12 = C_96603444.m_23865043();
      C_93396801 var13 = var12.m_74061400();
      GL11.glLineWidth(var6);
      var13.m_90389466(3, C_90362304.f_58409821);
      var13.m_07150154(var0 - 4.5, var2 + var4 + 5.0, 0.0).m_01677209(var9, var10, var11, var8).m_27858740();
      var13.m_07150154(var0, var2 + var4, 0.0).m_01677209(var9, var10, var11, var8).m_27858740();
      var13.m_07150154(var0 + 4.5, var2 + var4 + 5.0, 0.0).m_01677209(var9, var10, var11, var8).m_27858740();
      var12.m_70070273();
   }
}
