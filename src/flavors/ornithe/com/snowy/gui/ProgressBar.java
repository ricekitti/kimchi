package com.snowy.gui;

import com.snowy.Snowy;
import com.snowy.util.Gradient;
import net.minecraft.unmapped.C_23014920;
import net.minecraft.unmapped.C_43718703;

public final class ProgressBar {
   private static final float W = 100.0F;
   private static final float H = 4.0F;
   private static final float STEP = 16.0F;
   private static int drawn;

   private ProgressBar() {
   }

   public static void newFrame() {
      drawn = 0;
   }

   public static void draw(C_43718703 var0, String var1, float var2) {
      var2 = Math.max(0.0F, Math.min(1.0F, var2));
      Theme.refresh();
      int[] var3 = Theme.stops();
      float var4 = var0.m_39119333() / 2.0F - 50.0F;
      float var5 = var0.m_16103615() / 2.0F + 16.0F + 16.0F * drawn++;
      boolean var6 = Snowy.instance.getGuiConfig().glow();
      if (var6) {
         Draw.glow(var4, var5, 100.0F, 4.0F, 2.0F, 6.0F, 1610612736, null);
      }

      Draw.round(var4, var5, 100.0F, 4.0F, 2.0F, -1879048192);
      if (var2 > 0.0F) {
         if (var6) {
            Draw.glow(var4, var5, Math.max(4.0F, 100.0F * var2), 4.0F, 2.0F, 4.0F, 1627389951, var3);
         }

         Draw.roundGradient(var4, var5, Math.max(4.0F, 100.0F * var2), 4.0F, 2.0F, var3, 255);
      }

      C_23014920 var7 = Snowy.instance.getGuiConfig().noticeFont();
      int var8 = 0xFF000000 | Gradient.at(var3, var2) & 16777215;
      var7.m_27673420(var1, var0.m_39119333() / 2.0F - var7.m_09235706(var1) / 2.0F, var5 + 6.0F, var8);
   }
}
