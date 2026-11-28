package com.snowy.util;

import com.snowy.auth.S;
import com.snowy.gui.HudStyle;
import java.io.Serializable;
import java.util.ArrayList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

public final class Icons {
   public static final char EMERALD = '\ue000';
   public static final char DIAMOND = '\ue001';
   public static final char CLOCK = '\ue002';
   public static final char CHESTPLATE = '\ue003';
   public static final char FEATHER = '\ue004';
   public static final int SIZE = 8;
   public static final String GAP = S.d("TWvK/Q==", 1821267609);
   private static ItemStack emerald;
   private static ItemStack diamond;
   private static ItemStack clock;
   private static ItemStack chestplate;
   private static ItemStack feather;

   private Icons() {
   }

   public static boolean isIcon(char var0) {
      return var0 >= '\ue000' && var0 <= '\ue004';
   }

   public static ItemStack stack(char var0) {
      if (emerald == null) {
         emerald = new ItemStack(Items.emerald);
         diamond = new ItemStack(Items.diamond);
         clock = new ItemStack(Items.clock);
         chestplate = new ItemStack(Items.iron_chestplate);
         feather = new ItemStack(Items.feather);
      }

      switch (var0) {
         case '\ue000':
            return emerald;
         case '\ue001':
            return diamond;
         case '\ue002':
            return clock;
         case '\ue003':
            return chestplate;
         case '\ue004':
            return feather;
         default:
            return null;
      }
   }

   public static int width(FontRenderer var0, String var1) {
      byte var2 = 0;
      StringBuilder var3 = new StringBuilder();

      for (int var4 = 0; var4 < var1.length(); var4++) {
         char var5 = var1.charAt(var4);
         if (isIcon(var5)) {
            var2 += 8;
         } else {
            var3.append(var5);
         }
      }

      return var2 + var0.getStringWidth(var3.toString());
   }

   public static void draw(FontRenderer var0, String var1, int var2, int var3, int var4) {
      ArrayList var5 = new ArrayList();
      StringBuilder var6 = new StringBuilder();
      Serializable var7 = "";
      int var8 = var2;

      for (int var9 = 0; var9 <= var1.length(); var9++) {
         char var10 = var9 < var1.length() ? var1.charAt(var9) : '\u0000';
         if (var9 < var1.length() && !isIcon(var10)) {
            var6.append(var10);
         } else {
            if (var6.length() > 0) {
               String var11 = var7 + var6;
               var0.drawStringWithShadow(var11, var8, var3, var4);
               var8 += var0.getStringWidth(var11);
               var7 = FontRenderer.getFormatFromString(var11);
               var6.setLength(0);
            }

            if (var9 < var1.length()) {
               var5.add(new int[]{var10, var8});
               var8 += 8;
            }
         }
      }

      for (int[] var13 : var5) {
         drawItem(stack((char)var13[0]), var13[1], var3);
      }
   }

   public static void drawItem(ItemStack var0, float var1, float var2) {
      if (var0 != null) {
         GlStateManager.pushMatrix();
         GlStateManager.translate(var1, var2, 0.0F);
         GlStateManager.scale(0.5F, 0.5F, 1.0F);
         HudStyle.beforeItems();
         RenderHelper.enableGUIStandardItemLighting();
         Minecraft.getMinecraft().getRenderItem().renderItemAndEffectIntoGUI(var0, 0, 0);
         RenderHelper.disableStandardItemLighting();
         HudStyle.afterItems();
         GlStateManager.popMatrix();
         GlStateManager.enableAlpha();
         GlStateManager.enableBlend();
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }
}
