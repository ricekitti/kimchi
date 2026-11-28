package com.snowy.gui;

import com.snowy.Snowy;
import com.snowy.auth.S;
import com.snowy.util.GlCache;
import com.snowy.util.font.Fonts;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.EntityPlayer;
import org.lwjgl.opengl.GL11;

public final class HudStyle {
   private static final Map<EntityPlayer, String> NAMES = new HashMap<>();
   private static long namesAt = Long.MIN_VALUE;
   private static boolean itemsDepthWas;
   private static boolean itemsBegun;
   public static final int ABSORPTION = -22016;

   private HudStyle() {
   }

   public static int[] stops() {
      return Theme.stops();
   }

   public static int text() {
      return Theme.TEXT | 0xFF000000;
   }

   public static int textDim() {
      return Theme.TEXT_DIM | 0xFF000000;
   }

   public static FontRenderer font() {
      return Snowy.instance.getGuiConfig().noticeFont();
   }

   public static FontRenderer font(String var0) {
      return Fonts.get(var0);
   }

   public static String[] fonts() {
      return Fonts.NAMES;
   }

   public static String health(float var0, boolean var1) {
      float var2 = var1 ? var0 / 2.0F : var0;
      float var3 = Math.round(var2 * 10.0F) / 10.0F;
      return var3 == (int)var3 ? String.valueOf((int)var3) : String.valueOf(var3);
   }

   public static String displayName(EntityPlayer var0) {
      long var1 = System.currentTimeMillis() / 500L;
      if (var1 != namesAt) {
         NAMES.clear();
         namesAt = var1;
      }

      String var3 = NAMES.get(var0);
      if (var3 == null) {
         var3 = var0.func_145748_c_().func_150254_d();
         NAMES.put(var0, var3);
      }

      return var3;
   }

   public static String oneDecimal(float var0) {
      int var1 = Math.round(Math.abs(var0) * 10.0F);
      return (var0 < 0.0F && var1 > 0 ? S.d("SNU=", 2123348974) : "") + var1 / 10 + S.d("Tr4=", 790979457) + var1 % 10;
   }

   public static boolean glow() {
      return Snowy.instance.getGuiConfig().glow();
   }

   public static void card(float var0, float var1, float var2, float var3, float var4, float var5) {
      card(var0, var1, var2, var3, var4, var5, glow());
   }

   public static void minecraft(float var0, float var1, float var2, float var3) {
      Gui.func_73734_a(Math.round(var0), Math.round(var1), Math.round(var0 + var2), Math.round(var1 + var3), Integer.MIN_VALUE);
   }

   public static void card(float var0, float var1, float var2, float var3, float var4, float var5, boolean var6) {
      int[] var7 = Theme.stops();
      int var8 = Math.round(230.0F * var5);
      if (var6) {
         Draw.glow(var0, var1, var2, var3, var4, 7.0F, Math.round(96.0F * var5) << 24, null);
         Draw.glow(var0, var1, var2, var3, var4, 4.0F, Math.round(96.0F * var5) << 24 | 16777215, var7);
         Draw.round(var0, var1, var2, var3, var4, Theme.window() & 16777215 | var8 << 24);
         Draw.roundGradient(var0, var1, var2, var3, var4, var7, Math.round(32.0F * var5));
         Draw.roundVertical(var0, var1, var2, var3, var4, Math.round(28.0F * var5) << 24 | 16777215, 16777215);
         Draw.roundOutline(var0, var1, var2, var3, var4, 1.0F, Math.round(176.0F * var5) << 24 | 16777215, var7);
      } else {
         Draw.round(var0, var1, var2, var3, var4, Theme.window() & 16777215 | Math.round(192.0F * var5) << 24);
         Draw.roundGradient(var0, var1, var2, var3, var4, var7, Math.round(24.0F * var5));
      }
   }

   public static void bar(float var0, float var1, float var2, float var3, float var4, float var5) {
      int[] var6 = Theme.stops();
      var4 = Math.max(0.0F, Math.min(1.0F, var4));
      Draw.round(var0, var1, var2, var3, var3 / 2.0F, Math.round(64.0F * var5) << 24);
      if (!(var4 <= 0.0F)) {
         float var7 = Math.max(var3, var2 * var4);
         if (glow()) {
            Draw.glow(var0, var1, var7, var3, var3 / 2.0F, 3.0F, Math.round(144.0F * var5) << 24 | 16777215, var6);
         }

         Draw.roundGradient(var0, var1, var7, var3, var3 / 2.0F, var6, Math.round(255.0F * var5), var0, var1, var0 + var2, var1 + var3);
      }
   }

   public static void bar(float var0, float var1, float var2, float var3, float var4, int var5, float var6) {
      bar(var0, var1, var2, var3, var4, var5, var6, glow());
   }

   public static void bar(float var0, float var1, float var2, float var3, float var4, int var5, float var6, boolean var7) {
      var4 = Math.max(0.0F, Math.min(1.0F, var4));
      Draw.round(var0, var1, var2, var3, var3 / 2.0F, Math.round(64.0F * var6) << 24);
      if (!(var4 <= 0.0F)) {
         float var8 = Math.max(var3, var2 * var4);
         int var9 = Math.round((var5 >>> 24) * var6);
         if (var7) {
            Draw.glow(var0, var1, var8, var3, var3 / 2.0F, 3.0F, Math.round(144.0F * var6) << 24 | var5 & 16777215, null);
         }

         Draw.round(var0, var1, var8, var3, var3 / 2.0F, var9 << 24 | var5 & 16777215);
      }
   }

   public static void beforeItems() {
      itemsDepthWas = GlCache.depthTest();
      itemsBegun = true;
      GlStateManager.func_179086_m(256);
      GL11.glEnable(2929);
      GlStateManager.func_179126_j();
      GlStateManager.func_179143_c(515);
      GlStateManager.func_179132_a(true);
   }

   public static void afterItems() {
      GlStateManager.func_179086_m(256);
      if (itemsBegun) {
         itemsBegun = false;
         if (!itemsDepthWas) {
            GlStateManager.func_179097_i();
            GL11.glDisable(2929);
         }
      }
   }

   public static int healthBlend(float var0) {
      if (var0 >= 0.9F) {
         return -16711936;
      } else if (var0 >= 0.55F) {
         return Draw.lerp(-256, -16711936, (var0 - 0.55F) / 0.35F);
      } else if (var0 >= 0.45F) {
         return -256;
      } else {
         return var0 >= 0.1F ? Draw.lerp(-65536, -256, (var0 - 0.1F) / 0.35F) : -65536;
      }
   }

   public static void healthBar(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, boolean var8) {
      var5 = Math.max(0.0F, var5);
      float var9 = var6 + var5;
      float var10 = var9 <= 0.0F ? 0.0F : Math.max(0.0F, Math.min(1.0F, var4 / var9));
      float var11 = var9 <= 0.0F ? 0.0F : Math.max(0.0F, Math.min(1.0F, (var4 + var5) / var9));
      int var12 = healthBlend(var6 <= 0.0F ? 0.0F : var4 / var6);
      if (!(var5 <= 0.0F) && !(var11 <= var10)) {
         bar(var0, var1, var2, var3, var11, -22016, var7, var8);
         if (var10 > 0.0F) {
            float var13 = Math.max(var3, var2 * var10);
            if (var8) {
               Draw.glow(var0, var1, var13, var3, var3 / 2.0F, 3.0F, Math.round(144.0F * var7) << 24 | var12 & 16777215, null);
            }

            Draw.round(var0, var1, var13, var3, var3 / 2.0F, Math.round((var12 >>> 24) * var7) << 24 | var12 & 16777215);
         }
      } else {
         bar(var0, var1, var2, var3, var10, var12, var7, var8);
      }
   }
}
