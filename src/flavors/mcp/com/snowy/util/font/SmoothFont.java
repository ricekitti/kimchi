package com.snowy.util.font;

import com.snowy.auth.S;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.font.FontRenderContext;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GLContext;

public final class SmoothFont extends FontRenderer {
   private static final int[] CODE_COLOURS = new int[32];
   private static final int OVER = 4;
   private static final int PAD = 14;
   private static final float GLOW_SIGMA = 4.5F;
   private final Font font;
   private final DynamicTexture[] pages = new DynamicTexture[256];
   private final int[][] glyphX = new int[256][];
   private final int[][] glyphY = new int[256][];
   private final int[][] pageSize = new int[256][];
   private final boolean[] mipmapped = new boolean[256];
   private final BufferedImage[] images = new BufferedImage[256];
   private final DynamicTexture[] glowPages = new DynamicTexture[256];
   private final boolean[] glowMipmapped = new boolean[256];
   private final int[][] glyphW = new int[256][];
   private final boolean[][] has = new boolean[256][];
   private int cellHeight;
   private int ascent;

   public SmoothFont(Font var1) {
      super(
         Minecraft.getMinecraft().gameSettings,
         new ResourceLocation(S.d("sd2CSzIONJZ3lzE1vaPmCeqynTBZ8xmn4dNoRuCAu786+N++W7x7dFFcHzYy6A==", 107871166)),
         Minecraft.getMinecraft().getTextureManager(),
         false
      );
      this.font = var1;
      this.FONT_HEIGHT = 9;
   }

   public static Font sized(String var0) {
      return sized(new Font(var0, 0, 12));
   }

   public static Font sized(Font var0) {
      BufferedImage var1 = new BufferedImage(1, 1, 2);
      Graphics2D var2 = var1.createGraphics();
      FontRenderContext var3 = var2.getFontRenderContext();
      Font var4 = var0.deriveFont(32.0F);

      for (int var5 = 20; var5 <= 72; var5++) {
         Font var6 = var0.deriveFont((float)var5);
         double var7 = var6.createGlyphVector(var3, S.d("RN0=", -1689260134)).getVisualBounds().getHeight();
         if (var7 > 28.8) {
            break;
         }

         var4 = var6;
      }

      var2.dispose();
      return var4;
   }

   private void page(int var1) {
      if (this.pages[var1] == null) {
         BufferedImage var2 = new BufferedImage(1, 1, 2);
         Graphics2D var3 = var2.createGraphics();
         FontMetrics var4 = var3.getFontMetrics(this.font);
         var3.dispose();
         this.cellHeight = var4.getAscent() + var4.getDescent() + 2 + 28;
         this.ascent = var4.getAscent();
         int[] var5 = new int[256];
         boolean[] var6 = new boolean[256];
         int var7 = 1;

         for (int var8 = 0; var8 < 256; var8++) {
            char var9 = (char)(var1 << 8 | var8);
            var6[var8] = this.font.canDisplay(var9) && !Character.isISOControl(var9);
            var5[var8] = var6[var8] ? Math.max(1, var4.charWidth(var9)) : 0;
            var7 = Math.max(var7, var5[var8]);
         }

         int var15 = var7 + 28;
         int[] var16 = new int[256];
         int[] var10 = new int[256];

         for (int var11 = 0; var11 < 256; var11++) {
            var16[var11] = var11 % 16 * var15;
            var10[var11] = var11 / 16 * this.cellHeight;
         }

         BufferedImage var17 = new BufferedImage(var15 * 16, this.cellHeight * 16, 2);
         Graphics2D var12 = var17.createGraphics();
         var12.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
         var12.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
         var12.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
         var12.setFont(this.font);
         var12.setColor(Color.WHITE);

         for (int var13 = 0; var13 < 256; var13++) {
            if (var6[var13]) {
               var12.drawString(String.valueOf((char)(var1 << 8 | var13)), var16[var13] + 14, var10[var13] + 14 + this.ascent + 1);
            }
         }

         var12.dispose();
         this.pages[var1] = new DynamicTexture(var17);
         this.images[var1] = var17;

         try {
            if (GLContext.getCapabilities().OpenGL30) {
               GlStateManager.bindTexture(this.pages[var1].getGlTextureId());
               GL30.glGenerateMipmap(3553);
               this.mipmapped[var1] = true;
            }
         } catch (Throwable var14) {
            this.mipmapped[var1] = false;
         }

         this.glyphX[var1] = var16;
         this.glyphY[var1] = var10;
         this.glyphW[var1] = var5;
         this.pageSize[var1] = new int[]{var15 * 16, this.cellHeight * 16};
         this.has[var1] = var6;
      }
   }

   private boolean drawable(char var1) {
      int var2 = var1 >> '\b';
      this.page(var2);
      return this.has[var2][var1 & 0xFF];
   }

   private float width(char var1) {
      return !this.drawable(var1) ? Minecraft.getMinecraft().fontRendererObj.getCharWidth(var1) : this.glyphW[var1 >> '\b'][var1 & 0xFF] / 4.0F;
   }

   public int getCharWidth(char var1) {
      if (var1 == 167) {
         return -1;
      } else {
         return var1 == 32 ? Math.round(this.width((char)32)) : Math.round(this.width(var1));
      }
   }

   public float getCharWidthFloat(char var1) {
      return var1 == 167 ? -1.0F : this.width(var1);
   }

   public String trimStringToWidth(String var1, int var2) {
      return this.trimStringToWidth(var1, var2, false);
   }

   public String trimStringToWidth(String var1, int var2, boolean var3) {
      if (var1 == null) {
         return "";
      }

      StringBuilder var4 = new StringBuilder();
      float var5 = 0.0F;
      boolean var6 = false;
      int var7 = var1.length();

      for (int var8 = 0; var8 < var7; var8++) {
         int var9 = var3 ? var7 - 1 - var8 : var8;
         char var10 = var1.charAt(var9);
         boolean var11 = !var3 && var10 == 167 && var9 + 1 < var7;
         if (var11) {
            char var12 = Character.toLowerCase(var1.charAt(var9 + 1));
            var6 = var12 == 'l' || var6 && var12 != 'r' && S.d("8WZekl4sDiqr3CTQM3EpAKrhdNmwQWTTx2+tsGkewmE=", -1278598333).indexOf(var12) < 0;
            var4.append(var10).append(var1.charAt(var9 + 1));
            var8++;
         } else {
            float var13 = var10 == 167 ? 0.0F : this.width(var10) + (var6 ? 0.5F : 0.0F);
            if (var5 + var13 > var2) {
               break;
            }

            var5 += var13;
            if (var3) {
               var4.insert(0, var10);
            } else {
               var4.append(var10);
            }
         }
      }

      return var4.toString();
   }

   public List<String> listFormattedStringToWidth(String var1, int var2) {
      ArrayList var3 = new ArrayList();
      if (var1 == null) {
         return var3;
      }

      for (String var7 : var1.split(S.d("Kus=", -2051537827), -1)) {
         StringBuilder var8 = new StringBuilder();

         for (String var12 : var7.split(S.d("IqQ=", -1052386031), -1)) {
            String var13 = var8.length() == 0 ? var12 : var8 + S.d("j0w=", 2055717823) + var12;
            if (var8.length() > 0 && this.getStringWidth(var13) > var2) {
               var3.add(var8.toString());
               var8 = new StringBuilder(var12);
            } else {
               var8 = new StringBuilder(var13);
            }

            while (this.getStringWidth(var8.toString()) > var2 && var8.length() > 1) {
               String var14 = this.trimStringToWidth(var8.toString(), var2);
               if (var14.isEmpty()) {
                  var14 = var8.substring(0, 1);
               }

               var3.add(var14);
               var8 = new StringBuilder(var8.substring(var14.length()));
            }
         }

         var3.add(var8.toString());
      }

      return var3;
   }

   public float exactWidth(String var1) {
      float var2 = 0.0F;

      for (int var3 = 0; var3 < var1.length(); var3++) {
         char var4 = var1.charAt(var3);
         if (var4 == 167 && var3 + 1 < var1.length()) {
            var3++;
         } else {
            var2 += this.width(var4);
         }
      }

      return var2;
   }

   public int getStringWidth(String var1) {
      if (var1 == null) {
         return 0;
      }

      float var2 = 0.0F;
      boolean var3 = false;

      for (int var4 = 0; var4 < var1.length(); var4++) {
         char var5 = var1.charAt(var4);
         if (var5 == 167 && var4 + 1 < var1.length()) {
            char var6 = Character.toLowerCase(var1.charAt(++var4));
            if (var6 == 'l') {
               var3 = true;
            } else if (var6 == 'r' || S.d("KcWHLInM9USP5EWzndpb1PHj0aA2OwkO+GlUpMv7WHs=", 1093959420).indexOf(var6) >= 0) {
               var3 = false;
            }
         } else {
            var2 += this.width(var5) + (var3 ? 0.5F : 0.0F);
         }
      }

      return (int)Math.ceil(var2);
   }

   public int drawString(String var1, float var2, float var3, int var4, boolean var5) {
      if (var1 == null) {
         return 0;
      }

      if ((var4 & -67108864) == 0) {
         var4 |= -16777216;
      }

      GlStateManager.enableBlend();
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      if (var5) {
         int var7 = Math.round((var4 >>> 24) * 0.55F) << 24 | var4 & 16777215;
         this.render(var1, var2 + 0.35F, var3 + 0.45F, var7, true);
      }

      float var6 = this.render(var1, var2, var3, var4, false);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      return (int)var6;
   }

   private float render(String var1, float var2, float var3, int var4, boolean var5) {
      float var6 = (var4 >>> 24) / 255.0F;
      int var7 = var5 ? (var4 & 16579836) >> 2 : var4 & 16777215;
      int var8 = var7;
      boolean var9 = false;
      float var10 = var2;

      for (int var11 = 0; var11 < var1.length(); var11++) {
         char var12 = var1.charAt(var11);
         if (var12 == 167 && var11 + 1 < var1.length()) {
            char var15 = Character.toLowerCase(var1.charAt(++var11));
            int var16 = S.d("c8WTffnWE0afnoMCpEoZ6vXyaJ2DfsVYSaV7G8fFthk=", -1662448512).indexOf(var15);
            if (var16 >= 0) {
               var8 = CODE_COLOURS[var16 + (var5 ? 16 : 0)];
               var9 = false;
            } else if (var15 == 'l') {
               var9 = true;
            } else if (var15 == 'r') {
               var8 = var7;
               var9 = false;
            }
         } else if (!this.drawable(var12)) {
            FontRenderer var13 = Minecraft.getMinecraft().fontRendererObj;
            int var14 = Math.round(var6 * 255.0F) << 24 | var8;
            var13.drawString(String.valueOf(var12), var10, var3, var14, false);
            var10 += var13.getCharWidth(var12);
         } else {
            this.glyph(var12, var10, var3, var8, var6);
            if (var9) {
               this.glyph(var12, var10 + 0.5F, var3, var8, var6);
            }

            var10 += this.width(var12) + (var9 ? 0.5F : 0.0F);
         }
      }

      return var10;
   }

   public void drawGlow(String var1, float var2, float var3, int var4) {
      this.drawGlow(var1, var2, var3, var4, null);
   }

   public void drawGlow(String var1, float var2, float var3, int var4, FontRenderer var5) {
      if (var1 != null) {
         GlStateManager.enableBlend();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         float var6 = (var4 >>> 24) / 255.0F;
         float var7 = var2;
         boolean var8 = false;

         for (int var9 = 0; var9 < var1.length(); var9++) {
            char var10 = var1.charAt(var9);
            if (var10 == 167 && var9 + 1 < var1.length()) {
               char var11 = Character.toLowerCase(var1.charAt(++var9));
               var8 = var11 == 'l' || var8 && var11 != 'r' && S.d("F3Tf6T/nUpYWQmwe3CdTPaNsAPZoeTQIpi3936VuwPU=", 229344266).indexOf(var11) < 0;
            } else {
               if (this.drawable(var10)) {
                  this.glowPage(var10 >> '\b');
                  this.glyphFrom(this.glowPages[var10 >> '\b'], this.glowMipmapped[var10 >> '\b'], var10, var7, var3, var4 & 16777215, var6);
               }

               if (var5 != null) {
                  var7 += var5.getCharWidth(var10);
               } else if (this.drawable(var10)) {
                  var7 += this.width(var10) + (var8 ? 0.5F : 0.0F);
               } else {
                  var7 += Minecraft.getMinecraft().fontRendererObj.getCharWidth(var10);
               }
            }
         }

         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   private void glowPage(int var1) {
      if (this.glowPages[var1] == null && this.images[var1] != null) {
         BufferedImage var2 = this.images[var1];
         int var3 = var2.getWidth();
         int var4 = var2.getHeight();
         float[] var5 = new float[var3 * var4];

         for (int var6 = 0; var6 < var4; var6++) {
            for (int var7 = 0; var7 < var3; var7++) {
               var5[var6 * var3 + var7] = (var2.getRGB(var7, var6) >>> 24) / 255.0F;
            }
         }

         int var17 = (int)Math.ceil(13.5);
         float[] var18 = new float[var17 * 2 + 1];
         float var8 = 0.0F;

         for (int var9 = -var17; var9 <= var17; var9++) {
            var18[var9 + var17] = (float)Math.exp(-(var9 * var9) / 40.5F);
            var8 += var18[var9 + var17];
         }

         for (int var19 = 0; var19 < var18.length; var19++) {
            var18[var19] /= var8;
         }

         float[] var20 = new float[var3 * var4];

         for (int var10 = 0; var10 < var4; var10++) {
            for (int var11 = 0; var11 < var3; var11++) {
               float var12 = 0.0F;

               for (int var13 = -var17; var13 <= var17; var13++) {
                  int var14 = Math.max(0, Math.min(var3 - 1, var11 + var13));
                  var12 += var5[var10 * var3 + var14] * var18[var13 + var17];
               }

               var20[var10 * var3 + var11] = var12;
            }
         }

         BufferedImage var21 = new BufferedImage(var3, var4, 2);

         for (int var22 = 0; var22 < var4; var22++) {
            for (int var23 = 0; var23 < var3; var23++) {
               float var24 = 0.0F;

               for (int var25 = -var17; var25 <= var17; var25++) {
                  int var15 = Math.max(0, Math.min(var4 - 1, var22 + var25));
                  var24 += var20[var15 * var3 + var23] * var18[var25 + var17];
               }

               int var26 = Math.min(255, Math.round(var24 * 255.0F * 1.9F));
               var21.setRGB(var23, var22, var26 << 24 | 16777215);
            }
         }

         this.glowPages[var1] = new DynamicTexture(var21);

         try {
            if (GLContext.getCapabilities().OpenGL30) {
               GlStateManager.bindTexture(this.glowPages[var1].getGlTextureId());
               GL30.glGenerateMipmap(3553);
               this.glowMipmapped[var1] = true;
            }
         } catch (Throwable var16) {
            this.glowMipmapped[var1] = false;
         }
      }
   }

   private void glyph(char var1, float var2, float var3, int var4, float var5) {
      this.glyphFrom(this.pages[var1 >> '\b'], this.mipmapped[var1 >> '\b'], var1, var2, var3, var4, var5);
   }

   private void glyphFrom(DynamicTexture var1, boolean var2, char var3, float var4, float var5, int var6, float var7) {
      int var8 = var3 >> '\b';
      int var9 = var3 & 255;
      GlStateManager.enableTexture2D();
      GlStateManager.bindTexture(var1.getGlTextureId());
      GL11.glTexParameteri(3553, 10241, var2 ? 9987 : 9729);
      GL11.glTexParameteri(3553, 10240, 9729);
      GlStateManager.color((var6 >> 16 & 0xFF) / 255.0F, (var6 >> 8 & 0xFF) / 255.0F, (var6 & 0xFF) / 255.0F, var7);
      float var10 = this.pageSize[var8][0];
      float var11 = this.pageSize[var8][1];
      float var12 = this.glyphX[var8][var9] / var10;
      float var13 = (this.glyphX[var8][var9] + this.glyphW[var8][var9] + 28) / var10;
      float var14 = this.glyphY[var8][var9] / var11;
      float var15 = (this.glyphY[var8][var9] + this.cellHeight) / var11;
      float var16 = (this.glyphW[var8][var9] + 28) / 4.0F;
      float var17 = this.cellHeight / 4.0F;
      float var18 = var4 - 3.5F;
      float var19 = var5 + 7.0F - (14 + this.ascent + 1) / 4.0F;
      Tessellator var20 = Tessellator.getInstance();
      WorldRenderer var21 = var20.getWorldRenderer();
      var21.begin(7, DefaultVertexFormats.POSITION_TEX);
      var21.pos(var18, var19 + var17, 0.0).tex(var12, var15).endVertex();
      var21.pos(var18 + var16, var19 + var17, 0.0).tex(var13, var15).endVertex();
      var21.pos(var18 + var16, var19, 0.0).tex(var13, var14).endVertex();
      var21.pos(var18, var19, 0.0).tex(var12, var14).endVertex();
      var20.draw();
   }

   static {
      for (int var0 = 0; var0 < 32; var0++) {
         int var1 = (var0 >> 3 & 1) * 85;
         int var2 = (var0 >> 2 & 1) * 170 + var1;
         int var3 = (var0 >> 1 & 1) * 170 + var1;
         int var4 = (var0 & 1) * 170 + var1;
         if (var0 == 6) {
            var2 += 85;
         }

         if (var0 >= 16) {
            var2 /= 4;
            var3 /= 4;
            var4 /= 4;
         }

         CODE_COLOURS[var0] = (var2 & 0xFF) << 16 | (var3 & 0xFF) << 8 | var4 & 0xFF;
      }
   }
}
