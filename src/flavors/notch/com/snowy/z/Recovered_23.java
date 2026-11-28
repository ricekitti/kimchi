package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.gui.HudStyle;

public final class Recovered_23 {
   private float shown;
   private long lastFrame;

   public void draw(ave var1, avr var2, boolean var3, boolean var4) {
      long var5 = System.currentTimeMillis();
      float var7 = this.lastFrame == 0L ? 0.0F : Math.min(0.1F, (float)(var5 - this.lastFrame) / 1000.0F);
      this.lastFrame = var5;
      this.shown = Math.max(0.0F, Math.min(1.0F, this.shown + (var3 ? var7 * 7.0F : -var7 * 5.0F)));
      bew var8 = var1.h;
      if (!(this.shown <= 0.0F) && var8 != null && var1.m == null) {
         int var9 = Recovered_1g.count(var8);
         int var10 = Recovered_1g.biggestSlot(var8);
         zx var11 = var10 >= 0 ? var8.bi.a[var10] : null;
         avn var12 = HudStyle.font();
         String var13 = String.valueOf(var9);
         String var14 = var9 == 1 ? S.d("hNClvluPqYKwoFzy", -1965509930) : S.d("kVaC/KtnkKwEKwIpfBg=", -253838417);
         int var15 = var9 <= 16 ? -41105 : (var9 <= 32 ? -11654 : HudStyle.text());
         int var16 = 22 + var12.a(var13) + var12.a(var14) + 7;
         byte var17 = 16;
         float var18 = 1.0F - (1.0F - this.shown) * (1.0F - this.shown);
         float var19 = var2.a() / 2.0F - var16 / 2.0F;
         float var20 = var2.b() / 2.0F + 14.0F + (1.0F - var18) * 6.0F;
         HudStyle.card(var19, var20, var16, var17, 5.0F, var18, var4);
         if (var11 != null) {
            bfl.E();
            bfl.b(var19 + 5.0F, var20 + 2.0F, 0.0F);
            bfl.a(0.75F, 0.75F, 1.0F);
            HudStyle.beforeItems();
            avc.c();
            var1.ag().b(var11, 0, 0);
            avc.a();
            HudStyle.afterItems();
            bfl.F();
         }

         bfl.l();
         float var21 = var19 + 6.0F + 12.0F + 4.0F;
         var12.a(var13, var21, var20 + 4.5F, fade(var15, var18));
         var12.a(var14, var21 + var12.a(var13), var20 + 4.5F, fade(HudStyle.textDim(), var18));
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   private static int fade(int var0, float var1) {
      return Math.max(4, Math.round((var0 >>> 24) * var1)) << 24 | var0 & 16777215;
   }
}
