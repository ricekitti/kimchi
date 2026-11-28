package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.gui.HudStyle;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.item.ItemStack;

public final class Recovered_22 {
   private float shown;
   private long lastFrame;

   public void draw(Minecraft var1, ScaledResolution var2, boolean var3, boolean var4) {
      long var5 = System.currentTimeMillis();
      float var7 = this.lastFrame == 0L ? 0.0F : Math.min(0.1F, (float)(var5 - this.lastFrame) / 1000.0F);
      this.lastFrame = var5;
      this.shown = Math.max(0.0F, Math.min(1.0F, this.shown + (var3 ? var7 * 7.0F : -var7 * 5.0F)));
      EntityPlayerSP var8 = var1.field_71439_g;
      if (!(this.shown <= 0.0F) && var8 != null && var1.field_71462_r == null) {
         int var9 = Recovered_1g.count(var8);
         int var10 = Recovered_1g.biggestSlot(var8);
         ItemStack var11 = var10 >= 0 ? var8.field_71071_by.field_70462_a[var10] : null;
         FontRenderer var12 = HudStyle.font();
         String var13 = String.valueOf(var9);
         String var14 = var9 == 1 ? S.d("v6RKhfhHwSBsj7D+", 487854744) : S.d("vFk5iK8RCCOW7QA8tAc=", 1958834805);
         int var15 = var9 <= 16 ? -41105 : (var9 <= 32 ? -11654 : HudStyle.text());
         int var16 = 22 + var12.func_78256_a(var13) + var12.func_78256_a(var14) + 7;
         byte var17 = 16;
         float var18 = 1.0F - (1.0F - this.shown) * (1.0F - this.shown);
         float var19 = var2.func_78326_a() / 2.0F - var16 / 2.0F;
         float var20 = var2.func_78328_b() / 2.0F + 14.0F + (1.0F - var18) * 6.0F;
         HudStyle.card(var19, var20, var16, var17, 5.0F, var18, var4);
         if (var11 != null) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(var19 + 5.0F, var20 + 2.0F, 0.0F);
            GlStateManager.func_179152_a(0.75F, 0.75F, 1.0F);
            HudStyle.beforeItems();
            RenderHelper.func_74520_c();
            var1.func_175599_af().func_180450_b(var11, 0, 0);
            RenderHelper.func_74518_a();
            HudStyle.afterItems();
            GlStateManager.func_179121_F();
         }

         GlStateManager.func_179147_l();
         float var21 = var19 + 6.0F + 12.0F + 4.0F;
         var12.func_175063_a(var13, var21, var20 + 4.5F, fade(var15, var18));
         var12.func_175063_a(var14, var21 + var12.func_78256_a(var13), var20 + 4.5F, fade(HudStyle.textDim(), var18));
         GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   private static int fade(int var0, float var1) {
      return Math.max(4, Math.round((var0 >>> 24) * var1)) << 24 | var0 & 16777215;
   }
}
