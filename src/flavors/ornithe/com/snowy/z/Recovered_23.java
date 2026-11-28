package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.gui.HudStyle;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_14999373;
import net.minecraft.unmapped.C_23014920;
import net.minecraft.unmapped.C_37925375;
import net.minecraft.unmapped.C_43718703;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_88708284;

public final class Recovered_23 {
   private float shown;
   private long lastFrame;

   public void draw(Minecraft var1, C_43718703 var2, boolean var3, boolean var4) {
      long var5 = System.currentTimeMillis();
      float var7 = this.lastFrame == 0L ? 0.0F : Math.min(0.1F, (float)(var5 - this.lastFrame) / 1000.0F);
      this.lastFrame = var5;
      this.shown = Math.max(0.0F, Math.min(1.0F, this.shown + (var3 ? var7 * 7.0F : -var7 * 5.0F)));
      C_57778754 var8 = var1.f_28396371;
      if (!(this.shown <= 0.0F) && var8 != null && var1.f_70816363 == null) {
         int var9 = Recovered_1g.count(var8);
         int var10 = Recovered_1g.biggestSlot(var8);
         C_88708284 var11 = var10 >= 0 ? var8.f_29439708.f_35249023[var10] : null;
         C_23014920 var12 = HudStyle.font();
         String var13 = String.valueOf(var9);
         String var14 = var9 == 1 ? S.d("nJ/o/X0vZ0UxVo/y", -427333275) : S.d("mv6ZD4vsi7XVrWjKFFQ=", 1979313160);
         int var15 = var9 <= 16 ? -41105 : (var9 <= 32 ? -11654 : HudStyle.text());
         int var16 = 22 + var12.m_09235706(var13) + var12.m_09235706(var14) + 7;
         byte var17 = 16;
         float var18 = 1.0F - (1.0F - this.shown) * (1.0F - this.shown);
         float var19 = var2.m_39119333() / 2.0F - var16 / 2.0F;
         float var20 = var2.m_16103615() / 2.0F + 14.0F + (1.0F - var18) * 6.0F;
         HudStyle.card(var19, var20, var16, var17, 5.0F, var18, var4);
         if (var11 != null) {
            C_37925375.m_55305366();
            C_37925375.m_36201038(var19 + 5.0F, var20 + 2.0F, 0.0F);
            C_37925375.m_77345436(0.75F, 0.75F, 1.0F);
            HudStyle.beforeItems();
            C_14999373.m_28358909();
            var1.m_84598725().m_28591838(var11, 0, 0);
            C_14999373.m_94129982();
            HudStyle.afterItems();
            C_37925375.m_23590488();
         }

         C_37925375.m_94088189();
         float var21 = var19 + 6.0F + 12.0F + 4.0F;
         var12.m_27673420(var13, var21, var20 + 4.5F, fade(var15, var18));
         var12.m_27673420(var14, var21 + var12.m_09235706(var13), var20 + 4.5F, fade(HudStyle.textDim(), var18));
         C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   private static int fade(int var0, float var1) {
      return Math.max(4, Math.round((var0 >>> 24) * var1)) << 24 | var0 & 16777215;
   }
}
