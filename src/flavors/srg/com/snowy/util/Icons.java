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
   public static final String GAP = S.d("zdyR1Q==", -1099928844);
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
         emerald = new ItemStack(Items.field_151166_bC);
         diamond = new ItemStack(Items.field_151045_i);
         clock = new ItemStack(Items.field_151113_aN);
         chestplate = new ItemStack(Items.field_151030_Z);
         feather = new ItemStack(Items.field_151008_G);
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

      return var2 + var0.func_78256_a(var3.toString());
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
               var0.func_175063_a(var11, var8, var3, var4);
               var8 += var0.func_78256_a(var11);
               var7 = FontRenderer.func_78282_e(var11);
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
         GlStateManager.func_179094_E();
         GlStateManager.func_179109_b(var1, var2, 0.0F);
         GlStateManager.func_179152_a(0.5F, 0.5F, 1.0F);
         HudStyle.beforeItems();
         RenderHelper.func_74520_c();
         Minecraft.func_71410_x().func_175599_af().func_180450_b(var0, 0, 0);
         RenderHelper.func_74518_a();
         HudStyle.afterItems();
         GlStateManager.func_179121_F();
         GlStateManager.func_179141_d();
         GlStateManager.func_179147_l();
         GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }
}
