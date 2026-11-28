package com.snowy.util;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;

public final class Tooltips {
   private Tooltips() {
   }

   public static void draw(List<String> var0, int var1, int var2, int var3, int var4, int var5, FontRenderer var6) {
      if (!var0.isEmpty()) {
         ArrayList var7 = new ArrayList();

         for (String var9 : var0) {
            if (var5 > 0 && var6.getStringWidth(var9) > var5) {
               var7.addAll(var6.listFormattedStringToWidth(var9, var5));
            } else {
               var7.add(var9);
            }
         }

         int var16 = 0;

         for (String var10 : var7) {
            var16 = Math.max(var16, var6.getStringWidth(var10));
         }

         int var18 = var7.size() == 1 ? 8 : 8 + (var7.size() - 1) * 10 + 2;
         int var19 = var1 + 12;
         int var11 = var2 - 12;
         if (var19 + var16 + 4 > var3) {
            var19 = var1 - 16 - var16;
            if (var19 < 4) {
               var19 = 4;
            }
         }

         if (var11 + var18 + 4 > var4) {
            var11 = var4 - var18 - 4;
         }

         if (var11 < 4) {
            var11 = 4;
         }

         GlStateManager.disableRescaleNormal();
         RenderHelper.disableStandardItemLighting();
         GlStateManager.disableLighting();
         GlStateManager.disableDepth();
         int var12 = -267386864;
         int var13 = 1347420415;
         int var14 = (var13 & 16711422) >> 1 | var13 & 0xFF000000;
         gradient(var19 - 3, var11 - 4, var19 + var16 + 3, var11 - 3, var12, var12);
         gradient(var19 - 3, var11 + var18 + 3, var19 + var16 + 3, var11 + var18 + 4, var12, var12);
         gradient(var19 - 3, var11 - 3, var19 + var16 + 3, var11 + var18 + 3, var12, var12);
         gradient(var19 - 4, var11 - 3, var19 - 3, var11 + var18 + 3, var12, var12);
         gradient(var19 + var16 + 3, var11 - 3, var19 + var16 + 4, var11 + var18 + 3, var12, var12);
         gradient(var19 - 3, var11 - 3 + 1, var19 - 3 + 1, var11 + var18 + 3 - 1, var13, var14);
         gradient(var19 + var16 + 2, var11 - 3 + 1, var19 + var16 + 3, var11 + var18 + 3 - 1, var13, var14);
         gradient(var19 - 3, var11 - 3, var19 + var16 + 3, var11 - 3 + 1, var13, var13);
         gradient(var19 - 3, var11 + var18 + 2, var19 + var16 + 3, var11 + var18 + 3, var14, var14);

         for (int var15 = 0; var15 < var7.size(); var15++) {
            var6.drawStringWithShadow((String)var7.get(var15), var19, var11, -1);
            var11 += var15 == 0 ? 12 : 10;
         }

         GlStateManager.enableLighting();
         GlStateManager.enableDepth();
         RenderHelper.enableStandardItemLighting();
         GlStateManager.enableRescaleNormal();
      }
   }

   private static void gradient(int var0, int var1, int var2, int var3, int var4, int var5) {
      Tooltips.GuiAccess.INSTANCE.gradient(var0, var1, var2, var3, var4, var5);
   }

   private static final class GuiAccess extends Gui {
      static final Tooltips.GuiAccess INSTANCE = new Tooltips.GuiAccess();

      void gradient(int var1, int var2, int var3, int var4, int var5, int var6) {
         this.drawGradientRect(var1, var2, var3, var4, var5, var6);
      }
   }
}
