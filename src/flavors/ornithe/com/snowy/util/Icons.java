package com.snowy.util;

import com.snowy.auth.S;
import com.snowy.gui.HudStyle;
import java.io.Serializable;
import java.util.ArrayList;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_14999373;
import net.minecraft.unmapped.C_23014920;
import net.minecraft.unmapped.C_37925375;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_97448347;

public final class Icons {
   public static final char EMERALD = '\ue000';
   public static final char DIAMOND = '\ue001';
   public static final char CLOCK = '\ue002';
   public static final char CHESTPLATE = '\ue003';
   public static final char FEATHER = '\ue004';
   public static final int SIZE = 8;
   public static final String GAP = S.d("t6KJnQ==", 274518626);
   private static C_88708284 emerald;
   private static C_88708284 diamond;
   private static C_88708284 clock;
   private static C_88708284 chestplate;
   private static C_88708284 feather;

   private Icons() {
   }

   public static boolean isIcon(char var0) {
      return var0 >= '\ue000' && var0 <= '\ue004';
   }

   public static C_88708284 stack(char var0) {
      if (emerald == null) {
         emerald = new C_88708284(C_97448347.f_23360342);
         diamond = new C_88708284(C_97448347.f_74174800);
         clock = new C_88708284(C_97448347.f_97447813);
         chestplate = new C_88708284(C_97448347.f_58688586);
         feather = new C_88708284(C_97448347.f_23583657);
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

   public static int width(C_23014920 var0, String var1) {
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

      return var2 + var0.m_09235706(var3.toString());
   }

   public static void draw(C_23014920 var0, String var1, int var2, int var3, int var4) {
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
               var0.m_27673420(var11, var8, var3, var4);
               var8 += var0.m_09235706(var11);
               var7 = C_23014920.m_68052299(var11);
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

   public static void drawItem(C_88708284 var0, float var1, float var2) {
      if (var0 != null) {
         C_37925375.m_55305366();
         C_37925375.m_36201038(var1, var2, 0.0F);
         C_37925375.m_77345436(0.5F, 0.5F, 1.0F);
         HudStyle.beforeItems();
         C_14999373.m_28358909();
         Minecraft.m_20213497().m_84598725().m_28591838(var0, 0, 0);
         C_14999373.m_94129982();
         HudStyle.afterItems();
         C_37925375.m_23590488();
         C_37925375.m_65692258();
         C_37925375.m_94088189();
         C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }
}
