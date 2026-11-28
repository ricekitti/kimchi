package com.snowy.util.font;

import com.snowy.auth.S;
import com.snowy.util.GlCache;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import javax.imageio.ImageIO;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.IReloadableResourceManager;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public final class MinecraftGlow {
   private static final ResourceLocation ASCII = new ResourceLocation(S.d("xju5OcAUGd0o66WyG59GSjJ9ytmsis0L1/I45LR8WOln8Lca1Dfxd7X7lxndsw==", -751866044));
   private static final float SIGMA = 1.1F;
   private static final float GAIN = 2.2F;
   private static DynamicTexture sheet;
   private static int cell;
   private static int pad;
   private static boolean failed;
   private static boolean listening;

   private MinecraftGlow() {
   }

   public static boolean draw(FontRenderer var0, String var1, float var2, float var3, int var4) {
      if (var0 != null && !var0.getUnicodeFlag() && ready()) {
         float var5 = 8.0F / cell;
         int var6 = cell + pad * 2;
         float var7 = var6 * 16.0F;
         float var8 = var6 * var5;
         float var9 = pad * var5;
         boolean var10 = GlCache.alphaTest();
         GlStateManager.disableAlpha();
         GlStateManager.enableBlend();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         GlStateManager.enableTexture2D();
         GlStateManager.bindTexture(sheet.getGlTextureId());
         GL11.glTexParameteri(3553, 10241, 9729);
         GL11.glTexParameteri(3553, 10240, 9729);
         GlStateManager.color((var4 >> 16 & 0xFF) / 255.0F, (var4 >> 8 & 0xFF) / 255.0F, (var4 & 0xFF) / 255.0F, (var4 >>> 24) / 255.0F);
         Tessellator var11 = Tessellator.getInstance();
         WorldRenderer var12 = var11.getWorldRenderer();
         var12.begin(7, DefaultVertexFormats.POSITION_TEX);
         float var13 = var2;

         for (int var14 = 0; var14 < var1.length(); var14++) {
            char var15 = var1.charAt(var14);
            if (var15 > ' ' && var15 < 127) {
               float var16 = var15 % 16 * var6 / var7;
               float var17 = var15 / 16 * var6 / var7;
               float var18 = var16 + var6 / var7;
               float var19 = var17 + var6 / var7;
               float var20 = var13 - var9;
               float var21 = var3 - var9;
               var12.pos(var20, var21 + var8, 0.0).tex(var16, var19).endVertex();
               var12.pos(var20 + var8, var21 + var8, 0.0).tex(var18, var19).endVertex();
               var12.pos(var20 + var8, var21, 0.0).tex(var18, var17).endVertex();
               var12.pos(var20, var21, 0.0).tex(var16, var17).endVertex();
            }

            var13 += var0.getCharWidth(var15);
         }

         var11.draw();
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         if (var10) {
            GlStateManager.enableAlpha();
         }

         return true;
      } else {
         return false;
      }
   }

   private static boolean ready() {
      if (sheet != null) {
         return true;
      }

      if (failed) {
         return false;
      }

      Minecraft var0 = Minecraft.getMinecraft();
      if (!listening && var0.getResourceManager() instanceof IReloadableResourceManager) {
         listening = true;
         ((IReloadableResourceManager)var0.getResourceManager()).registerReloadListener(new IResourceManagerReloadListener() {
            public void onResourceManagerReload(IResourceManager var1) {
               if (MinecraftGlow.sheet != null) {
                  MinecraftGlow.sheet.deleteGlTexture();
                  MinecraftGlow.sheet = null;
               }

               MinecraftGlow.failed = false;
            }
         });
      }

      try {
         InputStream var2 = var0.getResourceManager().getResource(ASCII).getInputStream();

         BufferedImage var1;
         try {
            var1 = ImageIO.read(var2);
         } finally {
            var2.close();
         }

         sheet = new DynamicTexture(blur(var1));
         return true;
      } catch (Throwable var7) {
         failed = true;
         return false;
      }
   }

   private static BufferedImage blur(BufferedImage var0) {
      cell = Math.max(1, var0.getWidth() / 16);
      float var1 = 1.1F * cell / 8.0F;
      int var2 = (int)Math.ceil(var1 * 3.0F);
      pad = var2 + 1;
      int var3 = cell + pad * 2;
      int var4 = var3 * 16;
      float[] var5 = new float[var4 * var4];

      for (int var6 = 0; var6 < 16; var6++) {
         for (int var7 = 0; var7 < 16; var7++) {
            for (int var8 = 0; var8 < cell; var8++) {
               for (int var9 = 0; var9 < cell; var9++) {
                  int var10 = var7 * cell + var9;
                  int var11 = var6 * cell + var8;
                  if (var10 < var0.getWidth() && var11 < var0.getHeight()) {
                     var5[(var6 * var3 + pad + var8) * var4 + var7 * var3 + pad + var9] = (var0.getRGB(var10, var11) >>> 24) / 255.0F;
                  }
               }
            }
         }
      }

      float[] var15 = new float[var2 * 2 + 1];
      float var16 = 0.0F;

      for (int var17 = -var2; var17 <= var2; var17++) {
         var15[var17 + var2] = (float)Math.exp(-(var17 * var17) / (2.0F * var1 * var1));
         var16 += var15[var17 + var2];
      }

      for (int var18 = 0; var18 < var15.length; var18++) {
         var15[var18] /= var16;
      }

      float[] var19 = new float[var4 * var4];

      for (int var20 = 0; var20 < var4; var20++) {
         for (int var22 = 0; var22 < var4; var22++) {
            float var24 = 0.0F;

            for (int var12 = -var2; var12 <= var2; var12++) {
               int var13 = var22 + var12;
               if (var13 >= 0 && var13 < var4) {
                  var24 += var5[var20 * var4 + var13] * var15[var12 + var2];
               }
            }

            var19[var20 * var4 + var22] = var24;
         }
      }

      BufferedImage var21 = new BufferedImage(var4, var4, 2);

      for (int var23 = 0; var23 < var4; var23++) {
         for (int var25 = 0; var25 < var4; var25++) {
            float var26 = 0.0F;

            for (int var27 = -var2; var27 <= var2; var27++) {
               int var14 = var23 + var27;
               if (var14 >= 0 && var14 < var4) {
                  var26 += var19[var14 * var4 + var25] * var15[var27 + var2];
               }
            }

            int var28 = Math.min(255, Math.round(var26 * 255.0F * 2.2F));
            var21.setRGB(var25, var23, var28 << 24 | 16777215);
         }
      }

      return var21;
   }
}
