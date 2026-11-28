package com.snowy.gui.render;

import com.snowy.auth.S;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import javax.imageio.ImageIO;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public final class Icons {
   private static final Map<String, ResourceLocation> FOUND = new HashMap<>();
   private static final Set<String> MISSING = new HashSet<>();

   private Icons() {
   }

   public static boolean draw(String var0, float var1, float var2, float var3, int var4) {
      if (!bind(var0)) {
         return false;
      }

      int var5 = var4 >>> 24;
      if (var5 == 0) {
         var5 = 255;
      }

      GlStateManager.func_179131_c((var4 >> 16 & 0xFF) / 255.0F, (var4 >> 8 & 0xFF) / 255.0F, (var4 & 0xFF) / 255.0F, var5 / 255.0F);
      Tessellator var6 = Tessellator.func_178181_a();
      WorldRenderer var7 = var6.func_178180_c();
      var7.func_181668_a(7, DefaultVertexFormats.field_181707_g);
      var7.func_181662_b(var1, var2 + var3, 0.0).func_181673_a(0.0, 1.0).func_181675_d();
      var7.func_181662_b(var1 + var3, var2 + var3, 0.0).func_181673_a(1.0, 1.0).func_181675_d();
      var7.func_181662_b(var1 + var3, var2, 0.0).func_181673_a(1.0, 0.0).func_181675_d();
      var7.func_181662_b(var1, var2, 0.0).func_181673_a(0.0, 0.0).func_181675_d();
      var6.func_78381_a();
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
      return true;
   }

   public static boolean draw(String var0, float var1, float var2, float var3, int var4, int var5) {
      if (!bind(var0)) {
         return false;
      }

      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
      int var6 = var4 >>> 24;
      int var7 = var5 >>> 24;
      if (var6 == 0) {
         var6 = 255;
      }

      if (var7 == 0) {
         var7 = 255;
      }

      Tessellator var8 = Tessellator.func_178181_a();
      WorldRenderer var9 = var8.func_178180_c();
      var9.func_181668_a(7, DefaultVertexFormats.field_181709_i);
      var9.func_181662_b(var1, var2 + var3, 0.0).func_181673_a(0.0, 1.0).func_181669_b(var5 >> 16 & 0xFF, var5 >> 8 & 0xFF, var5 & 0xFF, var7).func_181675_d();
      var9.func_181662_b(var1 + var3, var2 + var3, 0.0)
         .func_181673_a(1.0, 1.0)
         .func_181669_b(var5 >> 16 & 0xFF, var5 >> 8 & 0xFF, var5 & 0xFF, var7)
         .func_181675_d();
      var9.func_181662_b(var1 + var3, var2, 0.0).func_181673_a(1.0, 0.0).func_181669_b(var4 >> 16 & 0xFF, var4 >> 8 & 0xFF, var4 & 0xFF, var6).func_181675_d();
      var9.func_181662_b(var1, var2, 0.0).func_181673_a(0.0, 0.0).func_181669_b(var4 >> 16 & 0xFF, var4 >> 8 & 0xFF, var4 & 0xFF, var6).func_181675_d();
      var8.func_78381_a();
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
      return true;
   }

   private static boolean bind(String var0) {
      ResourceLocation var1 = resource(var0);
      if (var1 == null) {
         return false;
      }

      try {
         Minecraft.func_71410_x().func_110434_K().func_110577_a(var1);
      } catch (Throwable var3) {
         MISSING.add(slug(var0));
         return false;
      }

      GL11.glTexParameteri(3553, 10241, 9729);
      GL11.glTexParameteri(3553, 10240, 9729);
      GlStateManager.func_179098_w();
      GlStateManager.func_179147_l();
      GlStateManager.func_179120_a(770, 771, 1, 0);
      return true;
   }

   private static ResourceLocation resource(String var0) {
      if (var0 == null) {
         return null;
      }

      String var1 = slug(var0);
      if (MISSING.contains(var1)) {
         return null;
      }

      ResourceLocation var2 = FOUND.get(var1);
      if (var2 != null) {
         return var2;
      }

      InputStream var3 = Icons.class
         .getResourceAsStream(
            S.d("apkF28TBwqyOFrGzrMxarec9/On/bY1ctPGQkIcAJle1Dgufsy+9Iw46mGE+QcVo9fxoRwvV+9yJLA==", -1714814867) + var1 + S.d("jQf7j4VK1Tg=", 1639107389)
         );
      if (var3 == null) {
         MISSING.add(var1);
         return null;
      }

      BufferedImage var4;
      try {
         var4 = ImageIO.read(var3);
      } catch (Throwable var16) {
         MISSING.add(var1);
         return null;
      } finally {
         try {
            var3.close();
         } catch (IOException var15) {
         }
      }

      if (var4 == null) {
         MISSING.add(var1);
         return null;
      } else {
         DynamicTexture var5 = new DynamicTexture(var4);
         var2 = Minecraft.func_71410_x().func_110434_K().func_110578_a(S.d("IekXcnTYimsjNW0HIoDlOMf+IiMNrg==", 647306627) + var1, var5);
         GlStateManager.func_179144_i(var5.func_110552_b());
         GL11.glTexParameteri(3553, 10241, 9729);
         GL11.glTexParameteri(3553, 10240, 9729);
         FOUND.put(var1, var2);
         return var2;
      }
   }

   private static String slug(String var0) {
      return var0.toLowerCase(Locale.ROOT).replaceAll(S.d("QIV2tQkxDC2yTyH3hyFtbjfm", -1025735517), "");
   }

   public static void clearCache() {
      FOUND.clear();
      MISSING.clear();
   }
}
