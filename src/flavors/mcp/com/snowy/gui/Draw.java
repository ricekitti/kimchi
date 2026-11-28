package com.snowy.gui;

import com.snowy.auth.S;
import com.snowy.gui.render.GuiRender;
import com.snowy.gui.render.Icons;
import com.snowy.util.Gradient;
import com.snowy.util.font.Fonts;
import com.snowy.util.font.MinecraftGlow;
import com.snowy.util.font.SmoothFont;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Arc2D.Double;
import java.awt.geom.RoundRectangle2D.Float;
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

public final class Draw {
   private static final int ARC = 6;
   private static final float[] ARC_COS = new float[28];
   private static final float[] ARC_SIN = new float[28];
   private static final float[] PTS;
   private static final float[] PTS2;
   private static final float GLOW_BOOST = 1.5F;
   private static final float[] GLOW_AT;
   private static final float[] GLOW_OF;
   private static final float[][] TEXT_GLOW;
   private static final String[][] MODULE_ICONS;
   private static final Map<String, ResourceLocation> PICTURES;
   private static final Set<ResourceLocation> MIPMAPPED;
   private static Graphics2D canvas;
   private static final int ICON_PX = 128;
   private static final int ICON_PAD = 16;
   private static final Map<String, int[]> ICONS;

   private Draw() {
   }

   private static void begin() {
      GlStateManager.disableTexture2D();
      GlStateManager.enableBlend();
      GlStateManager.disableAlpha();
      GlStateManager.disableCull();
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      GlStateManager.shadeModel(7425);
   }

   private static void end() {
      GlStateManager.shadeModel(7424);
      GlStateManager.enableCull();
      GlStateManager.enableAlpha();
      GlStateManager.disableBlend();
      GlStateManager.enableTexture2D();
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
   }

   private static void colour(WorldRenderer var0, float var1, float var2, int var3) {
      var0.pos(var1, var2, 0.0).color((var3 >> 16 & 0xFF) / 255.0F, (var3 >> 8 & 0xFF) / 255.0F, (var3 & 0xFF) / 255.0F, (var3 >>> 24) / 255.0F).endVertex();
   }

   private static int outline(float[] var0, float var1, float var2, float var3, float var4, float var5) {
      var5 = Math.max(0.0F, Math.min(var5, Math.min(var3, var4) / 2.0F));
      if (var5 <= 0.0F) {
         var0[0] = var1;
         var0[1] = var2;
         var0[2] = var1 + var3;
         var0[3] = var2;
         var0[4] = var1 + var3;
         var0[5] = var2 + var4;
         var0[6] = var1;
         var0[7] = var2 + var4;
         return 4;
      }

      int var6 = 0;

      for (int var7 = 0; var7 < 4; var7++) {
         float var8 = var7 != 0 && var7 != 3 ? var1 + var3 - var5 : var1 + var5;
         float var9 = var7 < 2 ? var2 + var5 : var2 + var4 - var5;

         for (int var10 = 0; var10 <= 6; var10++) {
            int var11 = var7 * 7 + var10;
            var0[var6 * 2] = var8 + ARC_COS[var11] * var5;
            var0[var6 * 2 + 1] = var9 + ARC_SIN[var11] * var5;
            var6++;
         }
      }

      return var6;
   }

   public static void round(float var0, float var1, float var2, float var3, float var4, int var5) {
      if (!GuiRender.tryFill(var0, var1, var2, var3, var4, var5)) {
         if (!(var2 <= 0.0F) && !(var3 <= 0.0F) && var5 >>> 24 != 0) {
            begin();
            Tessellator var6 = Tessellator.getInstance();
            WorldRenderer var7 = var6.getWorldRenderer();
            var7.begin(6, DefaultVertexFormats.POSITION_COLOR);
            colour(var7, var0 + var2 / 2.0F, var1 + var3 / 2.0F, var5);
            int var8 = outline(PTS, var0, var1, var2, var3, var4);

            for (int var9 = 0; var9 < var8; var9++) {
               colour(var7, PTS[var9 * 2], PTS[var9 * 2 + 1], var5);
            }

            colour(var7, PTS[0], PTS[1], var5);
            var6.draw();
            end();
         }
      }
   }

   public static void roundGradient(float var0, float var1, float var2, float var3, float var4, int[] var5, int var6) {
      roundGradient(var0, var1, var2, var3, var4, var5, var6, var0, var1, var0 + var2, var1 + var3);
   }

   public static void roundGradient(
      float var0, float var1, float var2, float var3, float var4, int[] var5, int var6, float var7, float var8, float var9, float var10
   ) {
      if (!(var2 <= 0.0F) && !(var3 <= 0.0F)) {
         begin();
         Tessellator var11 = Tessellator.getInstance();
         WorldRenderer var12 = var11.getWorldRenderer();
         var12.begin(6, DefaultVertexFormats.POSITION_COLOR);
         colour(var12, var0 + var2 / 2.0F, var1 + var3 / 2.0F, at(var5, var6, var7, var8, var9, var10, var0 + var2 / 2.0F, var1 + var3 / 2.0F));
         int var13 = outline(PTS, var0, var1, var2, var3, var4);

         for (int var14 = 0; var14 < var13; var14++) {
            colour(var12, PTS[var14 * 2], PTS[var14 * 2 + 1], at(var5, var6, var7, var8, var9, var10, PTS[var14 * 2], PTS[var14 * 2 + 1]));
         }

         colour(var12, PTS[0], PTS[1], at(var5, var6, var7, var8, var9, var10, PTS[0], PTS[1]));
         var11.draw();
         end();
      }
   }

   private static int at(int[] var0, int var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      int var8 = Gradient.at(var0, Gradient.along(var2, var3, var4, var5, var6, var7));
      return var8 & 16777215 | (var1 & 0xFF) << 24;
   }

   public static void roundOutline(float var0, float var1, float var2, float var3, float var4, float var5, int var6, int[] var7) {
      if (var7 != null || !GuiRender.tryBorder(var0, var1, var2, var3, var4, var5, var6)) {
         if (!(var2 <= 0.0F) && !(var3 <= 0.0F)) {
            if (canvas != null) {
               float var16 = var5 / 2.0F;
               canvas.setStroke(stroke(var5));
               canvas.draw(
                  new Float(var0 + var16, var1 + var16, var2 - var5, var3 - var5, Math.max(0.0F, (var4 - var16) * 2.0F), Math.max(0.0F, (var4 - var16) * 2.0F))
               );
            } else {
               begin();
               Tessellator var8 = Tessellator.getInstance();
               WorldRenderer var9 = var8.getWorldRenderer();
               int var10 = outline(PTS, var0, var1, var2, var3, var4);
               int var11 = outline(PTS2, var0 + var5, var1 + var5, var2 - var5 * 2.0F, var3 - var5 * 2.0F, Math.max(0.0F, var4 - var5));
               var9.begin(5, DefaultVertexFormats.POSITION_COLOR);
               int var12 = var6 >>> 24;

               for (int var13 = 0; var13 <= var10; var13++) {
                  int var14 = var13 % var10 * 2;
                  int var15 = var13 % var11 * 2;
                  colour(
                     var9, PTS[var14], PTS[var14 + 1], var7 == null ? var6 : at(var7, var12, var0, var1, var0 + var2, var1 + var3, PTS[var14], PTS[var14 + 1])
                  );
                  colour(
                     var9,
                     PTS2[var15],
                     PTS2[var15 + 1],
                     var7 == null ? var6 : at(var7, var12, var0, var1, var0 + var2, var1 + var3, PTS2[var15], PTS2[var15 + 1])
                  );
               }

               var8.draw();
               end();
            }
         }
      }
   }

   public static void glow(float var0, float var1, float var2, float var3, float var4, float var5, int var6, int[] var7) {
      float[] var8 = GLOW_AT;
      float[] var9 = GLOW_OF;
      int var10 = var6 >>> 24;
      if (var10 != 0) {
         if ((var6 & 16777215) != 0 || var7 != null) {
            var10 = Math.min(255, Math.round(var10 * 1.5F));
         }

         begin();
         Tessellator var11 = Tessellator.getInstance();
         WorldRenderer var12 = var11.getWorldRenderer();

         for (int var13 = 0; var13 < var8.length - 1; var13++) {
            float var14 = var8[var13] * var5;
            float var15 = var8[var13 + 1] * var5;
            int var16 = Math.round(var10 * var9[var13]);
            int var17 = Math.round(var10 * var9[var13 + 1]);
            int var18 = outline(PTS, var0 - var14, var1 - var14, var2 + var14 * 2.0F, var3 + var14 * 2.0F, var4 + var14);
            int var19 = outline(PTS2, var0 - var15, var1 - var15, var2 + var15 * 2.0F, var3 + var15 * 2.0F, var4 + var15);
            var12.begin(5, DefaultVertexFormats.POSITION_COLOR);

            for (int var20 = 0; var20 <= var18; var20++) {
               int var21 = var20 % var18 * 2;
               int var22 = var20 % var19 * 2;
               colour(
                  var12,
                  PTS[var21],
                  PTS[var21 + 1],
                  var7 == null ? var16 << 24 | var6 & 16777215 : at(var7, var16, var0, var1, var0 + var2, var1 + var3, PTS[var21], PTS[var21 + 1])
               );
               colour(
                  var12,
                  PTS2[var22],
                  PTS2[var22 + 1],
                  var7 == null ? var17 << 24 | var6 & 16777215 : at(var7, var17, var0, var1, var0 + var2, var1 + var3, PTS2[var22], PTS2[var22 + 1])
               );
            }

            var11.draw();
         }

         end();
      }
   }

   public static void textGlow(FontRenderer var0, String var1, float var2, float var3, int var4) {
      if (var0 != null && var1 != null && var4 >>> 24 != 0) {
         if (var0 instanceof SmoothFont) {
            ((SmoothFont)var0).drawGlow(var1, var2, var3, var4);
         } else {
            String var5 = stripColours(var1);
            if (!var5.isEmpty()) {
               if (!MinecraftGlow.draw(var0, var5, var2, var3, var4)) {
                  FontRenderer var6 = Fonts.get(S.d("7CLCo1BESx2S/g==", -982860878));
                  if (var6 instanceof SmoothFont) {
                     ((SmoothFont)var6).drawGlow(var5, var2, var3, var4, var0);
                  } else {
                     int var7 = var4 >>> 24;
                     int var8 = var4 & 16777215;

                     for (float[] var12 : TEXT_GLOW) {
                        int var13 = Math.round(var7 * var12[1]);
                        if (var13 > 0) {
                           int var14 = var13 << 24 | var8;
                           float var15 = var12[0];

                           for (int var16 = 0; var16 < 8; var16++) {
                              double var17 = (Math.PI / 4) * var16;
                              var0.drawString(var5, var2 + (float)(Math.cos(var17) * var15), var3 + (float)(Math.sin(var17) * var15), var14, false);
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static String stripColours(String var0) {
      if (var0.indexOf(167) < 0) {
         return var0;
      }

      StringBuilder var1 = new StringBuilder(var0.length());

      for (int var2 = 0; var2 < var0.length(); var2++) {
         char var3 = var0.charAt(var2);
         if (var3 == 167 && var2 + 1 < var0.length()) {
            var2++;
         } else {
            var1.append(var3);
         }
      }

      return var1.toString();
   }

   public static void softCircle(float var0, float var1, float var2, int var3) {
      if (var3 >>> 24 != 0 && !(var2 <= 0.0F)) {
         float[] var4 = new float[]{0.0F, 0.35F, 0.7F, 1.0F};
         float[] var5 = new float[]{1.0F, 0.55F, 0.16F, 0.0F};
         int var6 = var3 >>> 24;
         int var7 = var3 & 16777215;
         begin();
         Tessellator var8 = Tessellator.getInstance();
         WorldRenderer var9 = var8.getWorldRenderer();
         byte var10 = 28;

         for (int var11 = 0; var11 < var4.length - 1; var11++) {
            float var12 = var4[var11] * var2;
            float var13 = var4[var11 + 1] * var2;
            int var14 = Math.round(var6 * var5[var11]) << 24 | var7;
            int var15 = Math.round(var6 * var5[var11 + 1]) << 24 | var7;
            var9.begin(5, DefaultVertexFormats.POSITION_COLOR);

            for (int var16 = 0; var16 <= var10; var16++) {
               double var17 = var16 * Math.PI * 2.0 / var10;
               float var19 = (float)Math.cos(var17);
               float var20 = (float)Math.sin(var17);
               colour(var9, var0 + var19 * var12, var1 + var20 * var12, var14);
               colour(var9, var0 + var19 * var13, var1 + var20 * var13, var15);
            }

            var8.draw();
         }

         end();
      }
   }

   public static void roundVertical(float var0, float var1, float var2, float var3, float var4, int var5, int var6) {
      if (!GuiRender.tryGradient(var0, var1, var2, var3, var4, var5, var6, false)) {
         if (!(var2 <= 0.0F) && !(var3 <= 0.0F)) {
            begin();
            Tessellator var7 = Tessellator.getInstance();
            WorldRenderer var8 = var7.getWorldRenderer();
            var8.begin(6, DefaultVertexFormats.POSITION_COLOR);
            colour(var8, var0 + var2 / 2.0F, var1 + var3 / 2.0F, lerp(var5, var6, 0.5F));
            int var9 = outline(PTS, var0, var1, var2, var3, var4);

            for (int var10 = 0; var10 < var9; var10++) {
               colour(var8, PTS[var10 * 2], PTS[var10 * 2 + 1], lerp(var5, var6, (PTS[var10 * 2 + 1] - var1) / var3));
            }

            colour(var8, PTS[0], PTS[1], lerp(var5, var6, (PTS[1] - var1) / var3));
            var7.draw();
            end();
         }
      }
   }

   public static void ridge(float[] var0, float[] var1, float var2, int var3, int var4) {
      begin();
      Tessellator var5 = Tessellator.getInstance();
      WorldRenderer var6 = var5.getWorldRenderer();
      var6.begin(5, DefaultVertexFormats.POSITION_COLOR);

      for (int var7 = 0; var7 < var0.length; var7++) {
         colour(var6, var0[var7], var1[var7], var3);
         colour(var6, var0[var7], var2, var4);
      }

      var5.draw();
      end();
   }

   public static void triangle(float var0, float var1, float var2, float var3, float var4, float var5, int var6) {
      if (canvas != null) {
         java.awt.geom.Path2D.Float var9 = new java.awt.geom.Path2D.Float();
         var9.moveTo(var0, var1);
         var9.lineTo(var2, var3);
         var9.lineTo(var4, var5);
         var9.closePath();
         canvas.fill(var9);
      } else {
         begin();
         Tessellator var7 = Tessellator.getInstance();
         WorldRenderer var8 = var7.getWorldRenderer();
         var8.begin(4, DefaultVertexFormats.POSITION_COLOR);
         colour(var8, var0, var1, var6);
         colour(var8, var2, var3, var6);
         colour(var8, var4, var5, var6);
         var7.draw();
         end();
      }
   }

   public static void roundHorizontal(float var0, float var1, float var2, float var3, float var4, int var5, int var6) {
      if (!GuiRender.tryGradient(var0, var1, var2, var3, var4, var5, var6, true)) {
         if (!(var2 <= 0.0F) && !(var3 <= 0.0F)) {
            begin();
            Tessellator var7 = Tessellator.getInstance();
            WorldRenderer var8 = var7.getWorldRenderer();
            var8.begin(6, DefaultVertexFormats.POSITION_COLOR);
            colour(var8, var0 + var2 / 2.0F, var1 + var3 / 2.0F, lerp(var5, var6, 0.5F));
            int var9 = outline(PTS, var0, var1, var2, var3, var4);

            for (int var10 = 0; var10 < var9; var10++) {
               colour(var8, PTS[var10 * 2], PTS[var10 * 2 + 1], lerp(var5, var6, (PTS[var10 * 2] - var0) / var2));
            }

            colour(var8, PTS[0], PTS[1], lerp(var5, var6, (PTS[0] - var0) / var2));
            var7.draw();
            end();
         }
      }
   }

   public static void petal(float var0, float var1, float var2, float var3, float var4, int var5) {
      begin();
      Tessellator var6 = Tessellator.getInstance();
      WorldRenderer var7 = var6.getWorldRenderer();
      var7.begin(6, DefaultVertexFormats.POSITION_COLOR);
      colour(var7, var0, var1, var5);
      float var8 = (float)Math.cos(var4);
      float var9 = (float)Math.sin(var4);

      for (int var10 = 0; var10 <= 16; var10++) {
         double var11 = var10 * Math.PI * 2.0 / 16.0;
         float var13 = (float)Math.cos(var11) * var2 * (Math.cos(var11) > 0.0 ? 1.0F : 0.8F);
         float var14 = (float)Math.sin(var11) * var3;
         colour(var7, var0 + var13 * var8 - var14 * var9, var1 + var13 * var9 + var14 * var8, var5);
      }

      var6.draw();
      end();
   }

   static String[] iconModules() {
      String[] var0 = new String[MODULE_ICONS.length];

      for (int var1 = 0; var1 < var0.length; var1++) {
         var0[var1] = MODULE_ICONS[var1][0];
      }

      return var0;
   }

   public static String moduleIcon(String var0) {
      if (S.d("AOqzmlQHlXQz5Q+rt+0=", -1862909242).equals(var0)) {
         return S.d("SLLeg68uwm4=", -1190390378);
      }

      for (String[] var4 : MODULE_ICONS) {
         if (var4[0].equals(var0)) {
            return var4[1];
         }
      }

      return S.d("E37XB1pbUCiF7Q==", -716426456);
   }

   public static void arc(float var0, float var1, float var2, double var3, double var5, float var7, int var8) {
      if (canvas != null) {
         double var17 = -Math.toDegrees(var3);
         double var18 = -Math.toDegrees(var5 - var3);
         canvas.setStroke(stroke(var7));
         canvas.draw(new Double(var0 - var2, var1 - var2, var2 * 2.0F, var2 * 2.0F, var17, var18, 0));
      } else {
         int var9 = Math.max(6, (int)Math.ceil(Math.abs(var5 - var3) / (Math.PI / 14)));
         float var10 = var0 + (float)Math.cos(var3) * var2;
         float var11 = var1 + (float)Math.sin(var3) * var2;

         for (int var12 = 1; var12 <= var9; var12++) {
            double var13 = var3 + (var5 - var3) * var12 / var9;
            float var15 = var0 + (float)Math.cos(var13) * var2;
            float var16 = var1 + (float)Math.sin(var13) * var2;
            line(var10, var11, var15, var16, var7, var8);
            var10 = var15;
            var11 = var16;
         }
      }
   }

   private static void path(float var0, float var1, float var2, float var3, int var4, boolean var5, float... var6) {
      int var7 = var6.length / 2;
      if (canvas == null) {
         for (int var10 = 0; var10 < (var5 ? var7 : var7 - 1); var10++) {
            int var11 = (var10 + 1) % var7;
            line(var0 + var6[var10 * 2] * var2, var1 + var6[var10 * 2 + 1] * var2, var0 + var6[var11 * 2] * var2, var1 + var6[var11 * 2 + 1] * var2, var3, var4);
         }
      } else {
         java.awt.geom.Path2D.Float var8 = new java.awt.geom.Path2D.Float();
         var8.moveTo(var0 + var6[0] * var2, var1 + var6[1] * var2);

         for (int var9 = 1; var9 < var7; var9++) {
            var8.lineTo(var0 + var6[var9 * 2] * var2, var1 + var6[var9 * 2 + 1] * var2);
         }

         if (var5) {
            var8.closePath();
         }

         canvas.setStroke(stroke(var3));
         canvas.draw(var8);
      }
   }

   public static String sectionIcon(String var0) {
      String var1 = var0 == null ? "" : var0.toLowerCase(Locale.ROOT);
      if (var1.contains(S.d("LHoZMVDYMxmf7AcM", 594220382))
         || var1.contains(S.d("iLSMzbB+dPglQC2T", 375850643))
         || var1.contains(S.d("RMeaOQr2rXmVYg==", -17998697))
         || var1.contains(S.d("rkQfaChXIvk=", -948115583))
         || var1.contains(S.d("NSaoV3SMdGatLw==", 1806212835))) {
         return S.d("4H7GR9NuGApeFl6clCI=", -1865267975);
      } else if (var1.contains(S.d("UGPh6r9q2yU=", -296727382)) || var1.contains(S.d("AfXS6rMuc5s=", 650548716))) {
         return S.d("fCQpF5Y9kMY=", 1870104118);
      } else if (var1.contains(S.d("in6asxHNScyhOrzfktjcGQ==", -1935784113))
         || var1.contains(S.d("+3GQSL7OjEbF8w==", 1670962141))
         || var1.contains(S.d("XbEEePWp", 862863467))) {
         return S.d("QXOLcaej", 1084347433);
      } else if (var1.contains(S.d("PtRgZJUA", -309565387)) || var1.contains(S.d("8LlPIyUsqrk=", 900095768))) {
         return S.d("/lbWAaSz", 611829687);
      } else {
         return !var1.contains(S.d("WPmoelhkYQ8NMFBiWEyKqUmC", -1265117713)) && !var1.contains(S.d("B/ewkS+8EY0=", 114464965))
            ? S.d("lng6Vrj0uIwQogLNTLQ=", -1932421736)
            : S.d("IGTgjxltWfezTg==", 1246624057);
      }
   }

   public static ResourceLocation picture(String var0) {
      ResourceLocation var1 = PICTURES.get(var0);
      if (var1 != null) {
         return var1;
      }

      BufferedImage var2 = null;
      InputStream var3 = Draw.class.getResourceAsStream(S.d("OulJM5hGswSRRcqHAc4FXIRBhod3rWsNI1I+Ag==", -1870718241) + var0);
      if (var3 != null) {
         try {
            var2 = ImageIO.read(var3);
         } catch (IOException var15) {
         } finally {
            try {
               var3.close();
            } catch (IOException var13) {
            }
         }
      }

      if (var2 == null) {
         var2 = new BufferedImage(1, 1, 2);
      }

      DynamicTexture var4 = new DynamicTexture(var2);
      var1 = Minecraft.getMinecraft()
         .getTextureManager()
         .getDynamicTextureLocation(
            S.d("Lxs6v7bC82+lFwMy", -1104444152) + var0.replaceAll(S.d("8vazb6NN5ADASvTnZNTrz/ctTgA=", 938104960), S.d("W+g=", -1713366921)), var4
         );

      try {
         if (GLContext.getCapabilities().OpenGL30) {
            GlStateManager.bindTexture(var4.getGlTextureId());
            GL30.glGenerateMipmap(3553);
            MIPMAPPED.add(var1);
         }
      } catch (Throwable var14) {
      }

      PICTURES.put(var0, var1);
      return var1;
   }

   public static void picture(
      ResourceLocation var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, int var10
   ) {
      picture(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, new int[]{var10, var10});
   }

   public static void picture(
      ResourceLocation var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, int[] var10
   ) {
      if (!(var3 <= 0.0F) && !(var4 <= 0.0F)) {
         Minecraft.getMinecraft().getTextureManager().bindTexture(var0);
         GlStateManager.enableTexture2D();
         GlStateManager.enableBlend();
         GlStateManager.disableAlpha();
         GlStateManager.disableCull();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         GL11.glTexParameteri(3553, 10241, MIPMAPPED.contains(var0) ? 9987 : 9729);
         GL11.glTexParameteri(3553, 10240, 9729);
         GL11.glTexParameteri(3553, 10242, 33071);
         GL11.glTexParameteri(3553, 10243, 33071);
         GlStateManager.shadeModel(7425);
         Tessellator var11 = Tessellator.getInstance();
         WorldRenderer var12 = var11.getWorldRenderer();
         var12.begin(6, DefaultVertexFormats.POSITION_TEX_COLOR);
         tinted(var12, var1 + var3 / 2.0F, var2 + var4 / 2.0F, (var6 + var8) / 2.0F, (var7 + var9) / 2.0F, var10, 0.5F);
         int var13 = outline(PTS, var1, var2, var3, var4, var5);

         for (int var14 = 0; var14 <= var13; var14++) {
            float var15 = PTS[var14 % var13 * 2];
            float var16 = PTS[var14 % var13 * 2 + 1];
            float var17 = var6 + (var15 - var1) / var3 * (var8 - var6);
            float var18 = var7 + (var16 - var2) / var4 * (var9 - var7);
            tinted(var12, var15, var16, var17, var18, var10, (var15 - var1) / var3);
         }

         var11.draw();
         GlStateManager.shadeModel(7424);
         GlStateManager.enableCull();
         GlStateManager.enableAlpha();
         GlStateManager.disableBlend();
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   private static void tinted(WorldRenderer var0, float var1, float var2, float var3, float var4, int[] var5, float var6) {
      int var7 = Gradient.at(var5, Math.max(0.0F, Math.min(1.0F, var6)));
      int var8 = var5[0] >>> 24;
      var0.pos(var1, var2, 0.0)
         .tex(var3, var4)
         .color((var7 >> 16 & 0xFF) / 255.0F, (var7 >> 8 & 0xFF) / 255.0F, (var7 & 0xFF) / 255.0F, var8 / 255.0F)
         .endVertex();
   }

   public static int lerp(int var0, int var1, float var2) {
      var2 = Math.max(0.0F, Math.min(1.0F, var2));
      int var3 = var0 >>> 24;
      int var4 = var0 >> 16 & 0xFF;
      int var5 = var0 >> 8 & 0xFF;
      int var6 = var0 & 0xFF;
      int var7 = var1 >>> 24;
      int var8 = var1 >> 16 & 0xFF;
      int var9 = var1 >> 8 & 0xFF;
      int var10 = var1 & 0xFF;
      return Math.round(var3 + (var7 - var3) * var2) << 24
         | Math.round(var4 + (var8 - var4) * var2) << 16
         | Math.round(var5 + (var9 - var5) * var2) << 8
         | Math.round(var6 + (var10 - var6) * var2);
   }

   public static void circle(float var0, float var1, float var2, int var3) {
      if (canvas != null) {
         canvas.fill(new java.awt.geom.Ellipse2D.Float(var0 - var2, var1 - var2, var2 * 2.0F, var2 * 2.0F));
      } else {
         begin();
         Tessellator var4 = Tessellator.getInstance();
         WorldRenderer var5 = var4.getWorldRenderer();
         var5.begin(6, DefaultVertexFormats.POSITION_COLOR);
         colour(var5, var0, var1, var3);
         byte var6 = 20;

         for (int var7 = 0; var7 <= var6; var7++) {
            double var8 = var7 * Math.PI * 2.0 / var6;
            colour(var5, var0 + (float)Math.cos(var8) * var2, var1 + (float)Math.sin(var8) * var2, var3);
         }

         var4.draw();
         end();
      }
   }

   public static void ring(float var0, float var1, float var2, float var3, int var4) {
      if (canvas != null) {
         float var11 = var2 - var3 / 2.0F;
         canvas.setStroke(stroke(var3));
         canvas.draw(new java.awt.geom.Ellipse2D.Float(var0 - var11, var1 - var11, var11 * 2.0F, var11 * 2.0F));
      } else {
         begin();
         Tessellator var5 = Tessellator.getInstance();
         WorldRenderer var6 = var5.getWorldRenderer();
         var6.begin(5, DefaultVertexFormats.POSITION_COLOR);
         byte var7 = 24;

         for (int var8 = 0; var8 <= var7; var8++) {
            double var9 = var8 * Math.PI * 2.0 / var7;
            colour(var6, var0 + (float)Math.cos(var9) * var2, var1 + (float)Math.sin(var9) * var2, var4);
            colour(var6, var0 + (float)Math.cos(var9) * (var2 - var3), var1 + (float)Math.sin(var9) * (var2 - var3), var4);
         }

         var5.draw();
         end();
      }
   }

   public static void line(float var0, float var1, float var2, float var3, float var4, int var5) {
      if (canvas != null) {
         canvas.setStroke(stroke(var4));
         canvas.draw(new java.awt.geom.Line2D.Float(var0, var1, var2, var3));
      } else {
         float var6 = var2 - var0;
         float var7 = var3 - var1;
         float var8 = (float)Math.sqrt(var6 * var6 + var7 * var7);
         if (!(var8 <= 0.0F)) {
            float var9 = -var7 / var8 * var4 / 2.0F;
            float var10 = var6 / var8 * var4 / 2.0F;
            begin();
            Tessellator var11 = Tessellator.getInstance();
            WorldRenderer var12 = var11.getWorldRenderer();
            var12.begin(7, DefaultVertexFormats.POSITION_COLOR);
            colour(var12, var0 + var9, var1 + var10, var5);
            colour(var12, var0 - var9, var1 - var10, var5);
            colour(var12, var2 - var9, var3 - var10, var5);
            colour(var12, var2 + var9, var3 + var10, var5);
            var11.draw();
            end();
         }
      }
   }

   public static void icon(String var0, float var1, float var2, float var3, int var4) {
      if (!Icons.draw(var0, var1, var2, var3, var4)) {
         if (canvas != null) {
            paintIcon(var0, var1, var2, var3, var4);
         } else {
            int[] var5 = ICONS.get(var0);
            if (var5 == null) {
               var5 = iconPicture(var0);
               ICONS.put(var0, var5);
            }

            GlStateManager.enableTexture2D();
            GlStateManager.enableBlend();
            GlStateManager.disableAlpha();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            GlStateManager.bindTexture(var5[0]);
            GL11.glTexParameteri(3553, 10241, var5[1] == 1 ? 9987 : 9729);
            GL11.glTexParameteri(3553, 10240, 9729);
            float var6 = var3 * 16.0F / 128.0F;
            float var7 = var1 - var6;
            float var8 = var2 - var6;
            float var9 = var1 + var3 + var6;
            float var10 = var2 + var3 + var6;
            float var11 = (var4 >>> 24) / 255.0F;
            float var12 = (var4 >> 16 & 0xFF) / 255.0F;
            float var13 = (var4 >> 8 & 0xFF) / 255.0F;
            float var14 = (var4 & 0xFF) / 255.0F;
            Tessellator var15 = Tessellator.getInstance();
            WorldRenderer var16 = var15.getWorldRenderer();
            var16.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
            var16.pos(var7, var10, 0.0).tex(0.0, 1.0).color(var12, var13, var14, var11).endVertex();
            var16.pos(var9, var10, 0.0).tex(1.0, 1.0).color(var12, var13, var14, var11).endVertex();
            var16.pos(var9, var8, 0.0).tex(1.0, 0.0).color(var12, var13, var14, var11).endVertex();
            var16.pos(var7, var8, 0.0).tex(0.0, 0.0).color(var12, var13, var14, var11).endVertex();
            var15.draw();
            GlStateManager.enableAlpha();
            GlStateManager.disableBlend();
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         }
      }
   }

   public static void icon(String var0, float var1, float var2, float var3, int var4, int var5) {
      if (!Icons.draw(var0, var1, var2, var3, var4, var5)) {
         int[] var6 = ICONS.get(var0);
         if (var6 == null) {
            var6 = iconPicture(var0);
            ICONS.put(var0, var6);
         }

         GlStateManager.enableTexture2D();
         GlStateManager.enableBlend();
         GlStateManager.disableAlpha();
         GlStateManager.shadeModel(7425);
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         GlStateManager.bindTexture(var6[0]);
         GL11.glTexParameteri(3553, 10241, var6[1] == 1 ? 9987 : 9729);
         GL11.glTexParameteri(3553, 10240, 9729);
         float var7 = var3 * 16.0F / 128.0F;
         float var8 = var1 - var7;
         float var9 = var2 - var7;
         float var10 = var1 + var3 + var7;
         float var11 = var2 + var3 + var7;
         Tessellator var12 = Tessellator.getInstance();
         WorldRenderer var13 = var12.getWorldRenderer();
         var13.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
         var13.pos(var8, var11, 0.0)
            .tex(0.0, 1.0)
            .color((var5 >> 16 & 0xFF) / 255.0F, (var5 >> 8 & 0xFF) / 255.0F, (var5 & 0xFF) / 255.0F, (var5 >>> 24) / 255.0F)
            .endVertex();
         var13.pos(var10, var11, 0.0)
            .tex(1.0, 1.0)
            .color((var5 >> 16 & 0xFF) / 255.0F, (var5 >> 8 & 0xFF) / 255.0F, (var5 & 0xFF) / 255.0F, (var5 >>> 24) / 255.0F)
            .endVertex();
         var13.pos(var10, var9, 0.0)
            .tex(1.0, 0.0)
            .color((var4 >> 16 & 0xFF) / 255.0F, (var4 >> 8 & 0xFF) / 255.0F, (var4 & 0xFF) / 255.0F, (var4 >>> 24) / 255.0F)
            .endVertex();
         var13.pos(var8, var9, 0.0)
            .tex(0.0, 0.0)
            .color((var4 >> 16 & 0xFF) / 255.0F, (var4 >> 8 & 0xFF) / 255.0F, (var4 & 0xFF) / 255.0F, (var4 >>> 24) / 255.0F)
            .endVertex();
         var12.draw();
         GlStateManager.shadeModel(7424);
         GlStateManager.enableAlpha();
         GlStateManager.disableBlend();
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   private static int[] iconPicture(String var0) {
      short var1 = 160;
      BufferedImage var2 = new BufferedImage(var1, var1, 2);
      Graphics2D var3 = var2.createGraphics();
      var3.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
      var3.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
      var3.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
      var3.setColor(Color.WHITE);
      canvas = var3;

      try {
         paintIcon(var0, 16.0F, 16.0F, 128.0F, -1);
      } finally {
         canvas = null;
         var3.dispose();
      }

      DynamicTexture var4 = new DynamicTexture(var2);
      byte var5 = 0;

      try {
         if (GLContext.getCapabilities().OpenGL30) {
            GlStateManager.bindTexture(var4.getGlTextureId());
            GL30.glGenerateMipmap(3553);
            var5 = 1;
         }
      } catch (Throwable var9) {
      }

      return new int[]{var4.getGlTextureId(), var5};
   }

   private static BasicStroke stroke(float var0) {
      return new BasicStroke(var0, 1, 1);
   }

   private static void paintIcon(String var0, float var1, float var2, float var3, int var4) {
      float var5 = Math.max(1.0F, var3 / 9.0F);
      float var6 = var1 + var3 / 2.0F;
      float var7 = var2 + var3 / 2.0F;
      if (S.d("0wabzQCb+x+1aj8u", -1072887176).equals(var0)) {
         line(var1 + var3 * 0.15F, var2 + var3 * 0.15F, var1 + var3 * 0.85F, var2 + var3 * 0.85F, var5, var4);
         line(var1 + var3 * 0.85F, var2 + var3 * 0.15F, var1 + var3 * 0.15F, var2 + var3 * 0.85F, var5, var4);
         line(var1 + var3 * 0.55F, var2 + var3 * 0.85F, var1 + var3 * 0.85F, var2 + var3 * 0.55F, var5, var4);
         line(var1 + var3 * 0.45F, var2 + var3 * 0.85F, var1 + var3 * 0.15F, var2 + var3 * 0.55F, var5, var4);
      } else if (S.d("WYqTgsa3djRKbw==", 224398252).equals(var0)) {
         line(var1 + var3 * 0.28F, var2 + var3 * 0.72F, var1 + var3 * 0.84F, var2 + var3 * 0.16F, var5, var4);
         line(var1 + var3 * 0.18F, var2 + var3 * 0.62F, var1 + var3 * 0.4F, var2 + var3 * 0.84F, var5, var4);
         line(var1 + var3 * 0.28F, var2 + var3 * 0.72F, var1 + var3 * 0.15F, var2 + var3 * 0.85F, var5, var4);
         circle(var1 + var3 * 0.15F, var2 + var3 * 0.85F, var3 * 0.06F, var4);
      } else if (S.d("jK6GE6CdRfo=", 1616864814).equals(var0)) {
         roundOutline(var1 + var3 * 0.1F, var2 + var3 * 0.16F, var3 * 0.8F, var3 * 0.52F, var3 * 0.14F, var5, var4, null);
         line(var1 + var3 * 0.3F, var2 + var3 * 0.66F, var1 + var3 * 0.22F, var2 + var3 * 0.86F, var5, var4);
         line(var1 + var3 * 0.22F, var2 + var3 * 0.86F, var1 + var3 * 0.46F, var2 + var3 * 0.66F, var5, var4);
         circle(var1 + var3 * 0.34F, var2 + var3 * 0.42F, var3 * 0.055F, var4);
         circle(var1 + var3 * 0.5F, var2 + var3 * 0.42F, var3 * 0.055F, var4);
         circle(var1 + var3 * 0.66F, var2 + var3 * 0.42F, var3 * 0.055F, var4);
      } else if (S.d("36UVD2PLYY8vHw==", 118285361).equals(var0)) {
         line(var1 + var3 * 0.5F, var2 + var3 * 0.18F, var1 + var3 * 0.24F, var2 + var3 * 0.54F, var5, var4);
         line(var1 + var3 * 0.5F, var2 + var3 * 0.18F, var1 + var3 * 0.76F, var2 + var3 * 0.54F, var5, var4);
         line(var1 + var3 * 0.24F, var2 + var3 * 0.54F, var1 + var3 * 0.76F, var2 + var3 * 0.54F, var5, var4);
         line(var1 + var3 * 0.24F, var2 + var3 * 0.8F, var1 + var3 * 0.76F, var2 + var3 * 0.8F, var5 * 1.2F, var4);
      } else if (S.d("fAOAW6Rd/YnwjVid", -1134143836).equals(var0)) {
         roundOutline(var1 + var3 * 0.08F, var2 + var3 * 0.12F, var3 * 0.84F, var3 * 0.58F, var3 * 0.08F, var5, var4, null);
         line(var6, var2 + var3 * 0.7F, var6, var2 + var3 * 0.86F, var5, var4);
         line(var1 + var3 * 0.3F, var2 + var3 * 0.88F, var1 + var3 * 0.7F, var2 + var3 * 0.88F, var5, var4);
      } else if (S.d("tFk4v6Zb69lCj6hShME=", -557581069).equals(var0)) {
         ring(var6, var7, var3 * 0.3F, var5, var4);

         for (int var8 = 0; var8 < 8; var8++) {
            double var9 = var8 * Math.PI / 4.0;
            line(
               var6 + (float)Math.cos(var9) * var3 * 0.3F,
               var7 + (float)Math.sin(var9) * var3 * 0.3F,
               var6 + (float)Math.cos(var9) * var3 * 0.45F,
               var7 + (float)Math.sin(var9) * var3 * 0.45F,
               var5 * 1.4F,
               var4
            );
         }
      } else if (S.d("c0icju9lpbzqZW3eyk0t7LkB", -2034840472).equals(var0)) {
         for (int var20 = 0; var20 < 5; var20++) {
            double var35 = (-Math.PI / 2) + var20 * Math.PI * 2.0 / 5.0;
            double var11 = (-Math.PI / 2) + (var20 + 2) * Math.PI * 2.0 / 5.0;
            line(
               var6 + (float)Math.cos(var35) * var3 * 0.42F,
               var7 + (float)Math.sin(var35) * var3 * 0.42F,
               var6 + (float)Math.cos(var11) * var3 * 0.42F,
               var7 + (float)Math.sin(var11) * var3 * 0.42F,
               var5,
               var4
            );
         }
      } else if (S.d("Q1lHsMTbWtZP5b877Yg=", -1746498515).equals(var0)) {
         roundOutline(var1 + var3 * 0.18F, var2 + var3 * 0.08F, var3 * 0.64F, var3 * 0.84F, var3 * 0.08F, var5, var4, null);

         for (int var21 = 0; var21 < 3; var21++) {
            line(var1 + var3 * 0.32F, var2 + var3 * (0.32F + var21 * 0.18F), var1 + var3 * 0.68F, var2 + var3 * (0.32F + var21 * 0.18F), var5, var4);
         }
      } else if (S.d("OFw7YcP5gOf+C7dL", -1945317823).equals(var0)) {
         ring(var6, var2 + var3 * 0.32F, var3 * 0.2F, var5, var4);
         line(var1 + var3 * 0.18F, var2 + var3 * 0.9F, var1 + var3 * 0.3F, var2 + var3 * 0.62F, var5, var4);
         line(var1 + var3 * 0.3F, var2 + var3 * 0.62F, var1 + var3 * 0.7F, var2 + var3 * 0.62F, var5, var4);
         line(var1 + var3 * 0.7F, var2 + var3 * 0.62F, var1 + var3 * 0.82F, var2 + var3 * 0.9F, var5, var4);
      } else if (S.d("XLlsxrqVY+dz+FzE", 978015469).equals(var0)) {
         ring(var1 + var3 * 0.42F, var2 + var3 * 0.42F, var3 * 0.3F, var5, var4);
         line(var1 + var3 * 0.64F, var2 + var3 * 0.64F, var1 + var3 * 0.9F, var2 + var3 * 0.9F, var5 * 1.2F, var4);
      } else if (S.d("MCLYBUdPUqninA==", -748390816).equals(var0)) {
         line(var1 + var3 * 0.2F, var2 + var3 * 0.2F, var1 + var3 * 0.8F, var2 + var3 * 0.8F, var5 * 1.2F, var4);
         line(var1 + var3 * 0.8F, var2 + var3 * 0.2F, var1 + var3 * 0.2F, var2 + var3 * 0.8F, var5 * 1.2F, var4);
      } else if (S.d("hYh+Hni0aDEUqqxdFmM=", -845444432).equals(var0)) {
         line(var1 + var3 * 0.2F, var2 + var3 * 0.38F, var6, var2 + var3 * 0.65F, var5 * 1.2F, var4);
         line(var6, var2 + var3 * 0.65F, var1 + var3 * 0.8F, var2 + var3 * 0.38F, var5 * 1.2F, var4);
      } else if (S.d("mUwYZFdX", -1921428516).equals(var0)) {
         line(var1 + var3 * 0.05F, var7, var1 + var3 * 0.5F, var2 + var3 * 0.22F, var5, var4);
         line(var1 + var3 * 0.5F, var2 + var3 * 0.22F, var1 + var3 * 0.95F, var7, var5, var4);
         line(var1 + var3 * 0.05F, var7, var1 + var3 * 0.5F, var2 + var3 * 0.78F, var5, var4);
         line(var1 + var3 * 0.5F, var2 + var3 * 0.78F, var1 + var3 * 0.95F, var7, var5, var4);
         circle(var6, var7, var3 * 0.14F, var4);
      } else if (!S.d("tVjRkrBBH3RfXg==", 1367106792).equals(var0) && !S.d("8VGlO9h/xLujVKc7ppqmZWfd", 1250979509).equals(var0)) {
         if (S.d("6z+WA7gU6BZwCw==", -1818755905).equals(var0)) {
            float var23 = var3 * 0.46F;
            float var37 = var3 * 0.12F;

            for (int var10 = 0; var10 < 6; var10++) {
               double var49 = (-Math.PI / 2) + var10 * Math.PI / 3.0;
               float var13 = (float)Math.cos(var49);
               float var14 = (float)Math.sin(var49);
               line(var6, var7, var6 + var13 * var23, var7 + var14 * var23, var37, var4);
               float var15 = var6 + var13 * var23 * 0.56F;
               float var16 = var7 + var14 * var23 * 0.56F;

               for (byte var17 = -1; var17 <= 1; var17 += 2) {
                  double var18 = var49 + var17 * Math.PI / 4.0;
                  line(var15, var16, var15 + (float)Math.cos(var18) * var23 * 0.36F, var16 + (float)Math.sin(var18) * var23 * 0.36F, var37, var4);
               }
            }
         } else if (S.d("K5giV01KJDkI+g==", 869703719).equals(var0)) {
            line(var1 + var3 * 0.1F, var2 + var3 * 0.45F, var1 + var3 * 0.9F, var2 + var3 * 0.12F, var5, var4);
            line(var1 + var3 * 0.9F, var2 + var3 * 0.12F, var1 + var3 * 0.6F, var2 + var3 * 0.9F, var5, var4);
            line(var1 + var3 * 0.6F, var2 + var3 * 0.9F, var1 + var3 * 0.45F, var2 + var3 * 0.55F, var5, var4);
            line(var1 + var3 * 0.45F, var2 + var3 * 0.55F, var1 + var3 * 0.1F, var2 + var3 * 0.45F, var5, var4);
            line(var1 + var3 * 0.45F, var2 + var3 * 0.55F, var1 + var3 * 0.9F, var2 + var3 * 0.12F, var5, var4);
         } else if (S.d("GZITMnlYOS0=", -977944550).equals(var0)) {
            float var24 = var3 * 0.22F;
            line(var6, var2 + var3 * 0.08F, var1 + var3 * 0.9F, var2 + var24 + var3 * 0.08F, var5, var4);
            line(var1 + var3 * 0.9F, var2 + var24 + var3 * 0.08F, var6, var2 + 2.0F * var24 + var3 * 0.08F, var5, var4);
            line(var6, var2 + 2.0F * var24 + var3 * 0.08F, var1 + var3 * 0.1F, var2 + var24 + var3 * 0.08F, var5, var4);
            line(var1 + var3 * 0.1F, var2 + var24 + var3 * 0.08F, var6, var2 + var3 * 0.08F, var5, var4);
            line(var1 + var3 * 0.1F, var2 + var24 + var3 * 0.08F, var1 + var3 * 0.1F, var2 + var3 * 0.72F, var5, var4);
            line(var1 + var3 * 0.9F, var2 + var24 + var3 * 0.08F, var1 + var3 * 0.9F, var2 + var3 * 0.72F, var5, var4);
            line(var6, var2 + 2.0F * var24 + var3 * 0.08F, var6, var2 + var3 * 0.94F, var5, var4);
            line(var1 + var3 * 0.1F, var2 + var3 * 0.72F, var6, var2 + var3 * 0.94F, var5, var4);
            line(var1 + var3 * 0.9F, var2 + var3 * 0.72F, var6, var2 + var3 * 0.94F, var5, var4);
         } else if (S.d("GpS34ySvZbc=", -1957585051).equals(var0)) {
            line(var1 + var3 * 0.2F, var2 + var3 * 0.72F, var1 + var3 * 0.8F, var2 + var3 * 0.72F, var5, var4);
            line(var1 + var3 * 0.2F, var2 + var3 * 0.72F, var1 + var3 * 0.28F, var2 + var3 * 0.4F, var5, var4);
            line(var1 + var3 * 0.8F, var2 + var3 * 0.72F, var1 + var3 * 0.72F, var2 + var3 * 0.4F, var5, var4);
            line(var1 + var3 * 0.28F, var2 + var3 * 0.4F, var6, var2 + var3 * 0.14F, var5, var4);
            line(var1 + var3 * 0.72F, var2 + var3 * 0.4F, var6, var2 + var3 * 0.14F, var5, var4);
            circle(var6, var2 + var3 * 0.84F, var3 * 0.08F, var4);
         } else if (S.d("woBrtd9bSx1GZw==", 171482157).equals(var0)) {
            float[] var25 = new float[]{0.04F, 0.3F, 0.4F, 0.55F, 0.66F, 0.96F};
            float[] var38 = new float[]{0.55F, 0.55F, 0.18F, 0.88F, 0.55F, 0.55F};

            for (int var46 = 0; var46 < var25.length - 1; var46++) {
               line(var1 + var3 * var25[var46], var2 + var3 * var38[var46], var1 + var3 * var25[var46 + 1], var2 + var3 * var38[var46 + 1], var5, var4);
            }
         } else if (S.d("JCillsehRa8oHzYV", -896729133).equals(var0)) {
            ring(var6, var7, var3 * 0.38F, var5, var4);
            ring(var6, var7, var3 * 0.16F, var5, var4);
            line(var6, var2, var6, var2 + var3 * 0.18F, var5, var4);
            line(var6, var2 + var3 * 0.82F, var6, var2 + var3, var5, var4);
            line(var1, var7, var1 + var3 * 0.18F, var7, var5, var4);
            line(var1 + var3 * 0.82F, var7, var1 + var3, var7, var5, var4);
         } else if (S.d("rluVLyKEi37JawoO", 1421622326).equals(var0)) {
            line(var6, var2 + var3 * 0.06F, var1 + var3 * 0.85F, var2 + var3 * 0.22F, var5, var4);
            line(var1 + var3 * 0.85F, var2 + var3 * 0.22F, var1 + var3 * 0.8F, var2 + var3 * 0.6F, var5, var4);
            line(var1 + var3 * 0.8F, var2 + var3 * 0.6F, var6, var2 + var3 * 0.94F, var5, var4);
            line(var6, var2 + var3 * 0.94F, var1 + var3 * 0.2F, var2 + var3 * 0.6F, var5, var4);
            line(var1 + var3 * 0.2F, var2 + var3 * 0.6F, var1 + var3 * 0.15F, var2 + var3 * 0.22F, var5, var4);
            line(var1 + var3 * 0.15F, var2 + var3 * 0.22F, var6, var2 + var3 * 0.06F, var5, var4);
         } else if (S.d("lh1o0bjWv1eYXg==", -1294182425).equals(var0)) {
            ring(var6, var7, var3 * 0.42F, var5, var4);
            line(var6, var7, var6, var2 + var3 * 0.24F, var5, var4);
            line(var6, var7, var1 + var3 * 0.7F, var2 + var3 * 0.62F, var5, var4);
         } else if (S.d("6JTsAdsj", -1327087893).equals(var0)) {
            roundOutline(var1 + var3 * 0.1F, var2 + var3 * 0.3F, var3 * 0.8F, var3 * 0.6F, var3 * 0.06F, var5, var4, null);
            line(var1 + var3 * 0.06F, var2 + var3 * 0.3F, var1 + var3 * 0.2F, var2 + var3 * 0.1F, var5, var4);
            line(var1 + var3 * 0.2F, var2 + var3 * 0.1F, var1 + var3 * 0.8F, var2 + var3 * 0.1F, var5, var4);
            line(var1 + var3 * 0.8F, var2 + var3 * 0.1F, var1 + var3 * 0.94F, var2 + var3 * 0.3F, var5, var4);
            line(var1 + var3 * 0.4F, var2 + var3 * 0.5F, var1 + var3 * 0.6F, var2 + var3 * 0.5F, var5, var4);
         } else if (S.d("Gz4sPnLZdcU=", 1424896558).equals(var0)) {
            for (int var26 = 0; var26 < 3; var26++) {
               float var39 = var2 + var3 * (0.22F + var26 * 0.28F);
               circle(var1 + var3 * 0.14F, var39, var3 * 0.07F, var4);
               line(var1 + var3 * 0.32F, var39, var1 + var3 * 0.92F, var39, var5, var4);
            }
         } else if (S.d("kMBTMHlLjpztY5hv93o=", 1823296715).equals(var0)) {
            ring(var6, var7, var3 * 0.42F, var5, var4);
            circle(var1 + var3 * 0.32F, var2 + var3 * 0.38F, var3 * 0.08F, var4);
            circle(var1 + var3 * 0.52F, var2 + var3 * 0.26F, var3 * 0.08F, var4);
            circle(var1 + var3 * 0.7F, var2 + var3 * 0.4F, var3 * 0.08F, var4);
            circle(var1 + var3 * 0.4F, var2 + var3 * 0.66F, var3 * 0.1F, var4);
         } else if (S.d("C2+9ohZ9", -1388079372).equals(var0)) {
            ring(var6, var2 + var3 * 0.38F, var3 * 0.3F, var5, var4);
            circle(var6, var2 + var3 * 0.38F, var3 * 0.1F, var4);
            line(var1 + var3 * 0.24F, var2 + var3 * 0.56F, var6, var2 + var3 * 0.96F, var5, var4);
            line(var1 + var3 * 0.76F, var2 + var3 * 0.56F, var6, var2 + var3 * 0.96F, var5, var4);
         } else if (S.d("3Hz4+K5BW0DJLPGu3gg=", -1866704126).equals(var0)) {
            for (int var27 = 0; var27 < 3; var27++) {
               float var40 = var2 + var3 * (0.2F + var27 * 0.3F);
               line(var1 + var3 * 0.06F, var40, var1 + var3 * 0.94F, var40, var5, var4);
               circle(var1 + var3 * (var27 == 1 ? 0.66F : 0.32F), var40, var3 * 0.12F, var4);
            }
         } else if (S.d("7Bo7YH1t", -1648097010).equals(var0)) {
            ring(var1 + var3 * 0.3F, var7, var3 * 0.22F, var5, var4);
            line(var1 + var3 * 0.52F, var7, var1 + var3 * 0.94F, var7, var5, var4);
            line(var1 + var3 * 0.8F, var7, var1 + var3 * 0.8F, var7 + var3 * 0.2F, var5, var4);
         } else if (S.d("1T19xNLvzw/18w==", -914214119).equals(var0)) {
            ring(var6, var7, var3 * 0.42F, var5, var4);
            line(var1 + var3 * 0.3F, var2 + var3 * 0.52F, var1 + var3 * 0.45F, var2 + var3 * 0.66F, var5 * 1.2F, var4);
            line(var1 + var3 * 0.45F, var2 + var3 * 0.66F, var1 + var3 * 0.72F, var2 + var3 * 0.36F, var5 * 1.2F, var4);
         } else if (S.d("P1vNPV4YwpPNbgyjI+0=", 1717317329).equals(var0)) {
            ring(var6, var7, var3 * 0.4F, var5, var4);
            circle(var1 + var3 * 0.4F, var2 + var3 * 0.4F, var3 * 0.1F, var4);
            line(var1 + var3 * 0.2F, var2 + var3 * 0.8F, var1 + var3 * 0.8F, var2 + var3 * 0.2F, var5 * 1.1F, var4);
         } else if (S.d("KsbGme6box93e0p/", -1107773501).equals(var0)) {
            line(var1 + var3 * 0.08F, var7, var1 + var3 * 0.92F, var7, var5, var4);
            path(var1, var2, var3, var5, var4, false, 0.28F, 0.3F, 0.08F, 0.5F, 0.28F, 0.7F);
            path(var1, var2, var3, var5, var4, false, 0.72F, 0.3F, 0.92F, 0.5F, 0.72F, 0.7F);
         } else if (S.d("ktmnSsJdMa4=", -661202040).equals(var0)) {
            line(var1 + var3 * 0.62F, var2 + var3 * 0.06F, var1 + var3 * 0.62F, var2 + var3 * 0.62F, var5, var4);
            arc(var1 + var3 * 0.44F, var2 + var3 * 0.62F, var3 * 0.18F, 0.0, Math.PI, var5, var4);
            path(var1, var2, var3, var5, var4, false, 0.26F, 0.62F, 0.26F, 0.44F, 0.36F, 0.54F);
            circle(var1 + var3 * 0.62F, var2 + var3 * 0.08F, var3 * 0.07F, var4);
         } else if (S.d("iihbgFLpoFWTHY6Z1NJp5hiY", 1468815748).equals(var0)) {
            line(var1 + var3 * 0.2F, var2 + var3 * 0.1F, var1 + var3 * 0.8F, var2 + var3 * 0.1F, var5, var4);
            line(var1 + var3 * 0.2F, var2 + var3 * 0.9F, var1 + var3 * 0.8F, var2 + var3 * 0.9F, var5, var4);
            path(var1, var2, var3, var5, var4, false, 0.28F, 0.1F, 0.72F, 0.9F);
            path(var1, var2, var3, var5, var4, false, 0.72F, 0.1F, 0.28F, 0.9F);
            triangle(var6, var2 + var3 * 0.62F, var1 + var3 * 0.36F, var2 + var3 * 0.86F, var1 + var3 * 0.64F, var2 + var3 * 0.86F, var4);
         } else if (S.d("wI5nt6uzaROodpB2", 1938569941).equals(var0)) {
            for (int var28 = 0; var28 < 3; var28++) {
               path(
                  var1,
                  var2,
                  var3,
                  var5,
                  var4,
                  true,
                  0.5F,
                  0.12F + var28 * 0.2F,
                  0.9F,
                  0.3F + var28 * 0.2F,
                  0.5F,
                  0.48F + var28 * 0.2F,
                  0.1F,
                  0.3F + var28 * 0.2F
               );
            }
         } else if (S.d("CcZfzFxSqY0Y02pJ", 343233035).equals(var0)) {
            line(var6, var2 + var3 * 0.06F, var6, var2 + var3 * 0.44F, var5, var4);
            path(var1, var2, var3, var5, var4, false, 0.32F, 0.28F, 0.5F, 0.46F, 0.68F, 0.28F);
            roundOutline(var1 + var3 * 0.22F, var2 + var3 * 0.6F, var3 * 0.56F, var3 * 0.32F, var3 * 0.06F, var5, var4, null);
         } else if (S.d("KBrkDfo7+oJf2VKV9fM/sVZf", -883372310).equals(var0)) {
            roundOutline(var1 + var3 * 0.2F, var2 + var3 * 0.62F, var3 * 0.6F, var3 * 0.2F, var3 * 0.04F, var5, var4, null);
            line(var1 + var3 * 0.24F, var2 + var3 * 0.82F, var1 + var3 * 0.24F, var2 + var3 * 0.92F, var5, var4);
            line(var1 + var3 * 0.76F, var2 + var3 * 0.82F, var1 + var3 * 0.76F, var2 + var3 * 0.92F, var5, var4);
            arc(var6, var2 + var3 * 0.84F, var3 * 0.44F, Math.PI, Math.PI * 2, var5, var4);
            line(var1 + var3 * 0.06F, var2 + var3 * 0.84F, var1 + var3 * 0.94F, var2 + var3 * 0.84F, var5, var4);
         } else if (S.d("5M6LC6Rg97T2Md9IwEI=", -1377920140).equals(var0)) {
            ring(var6, var7, var3 * 0.13F, var5, var4);
            float var29 = var3 * 0.2F;
            line(var1 + var3 * 0.4F, var2 + var3 * 0.12F, var1 + var3 * 0.6F, var2 + var3 * 0.12F, var29, var4);
            line(var1 + var3 * 0.4F, var2 + var3 * 0.88F, var1 + var3 * 0.6F, var2 + var3 * 0.88F, var29, var4);
            line(var1 + var3 * 0.12F, var2 + var3 * 0.4F, var1 + var3 * 0.12F, var2 + var3 * 0.6F, var29, var4);
            line(var1 + var3 * 0.88F, var2 + var3 * 0.4F, var1 + var3 * 0.88F, var2 + var3 * 0.6F, var29, var4);
         } else if (S.d("iq5Kz0lzJSsrRoKH", -949644415).equals(var0)) {
            arc(var6, var7, var3 * 0.42F, -Math.PI / 4, Math.PI * 3.0 / 2.0, var5, var4);
            float var30 = var6 + (float)Math.cos(-Math.PI / 4) * var3 * 0.42F;
            float var41 = var7 + (float)Math.sin(-Math.PI / 4) * var3 * 0.42F;
            line(var30, var41, var30 - var3 * 0.18F, var41 - var3 * 0.04F, var5, var4);
            line(var30, var41, var30 + var3 * 0.04F, var41 + var3 * 0.18F, var5, var4);
            path(var1, var2, var3, var5, var4, true, 0.42F, 0.34F, 0.66F, 0.5F, 0.42F, 0.66F);
         } else if (S.d("UjSQgD9hnL6sNA==", -819609400).equals(var0)) {
            path(
               var1,
               var2,
               var3,
               var5,
               var4,
               true,
               0.3F,
               0.78F,
               0.09F,
               0.56F,
               0.05F,
               0.43F,
               0.08F,
               0.31F,
               0.16F,
               0.25F,
               0.25F,
               0.26F,
               0.3F,
               0.32F,
               0.35F,
               0.26F,
               0.44F,
               0.25F,
               0.52F,
               0.31F,
               0.55F,
               0.43F,
               0.51F,
               0.56F
            );
            line(var1 + var3 * 0.62F, var2 + var3 * 0.5F, var1 + var3 * 0.96F, var2 + var3 * 0.5F, var5, var4);
            path(var1, var2, var3, var5, var4, false, 0.8F, 0.34F, 0.96F, 0.5F, 0.8F, 0.66F);
         } else if (S.d("e33CgNdf0A56NWar", 415775471).equals(var0)) {
            ring(var1 + var3 * 0.42F, var2 + var3 * 0.3F, var3 * 0.17F, var5, var4);
            arc(var1 + var3 * 0.42F, var2 + var3 * 0.92F, var3 * 0.34F, Math.PI, Math.PI * 2, var5, var4);
            circle(var1 + var3 * 0.82F, var2 + var3 * 0.78F, var3 * 0.11F, var4);
         } else if (S.d("XVPt3I7c8Z4=", -1742166148).equals(var0)) {
            path(var1, var2, var3, var5, var4, true, 0.06F, 0.36F, 0.94F, 0.36F, 0.9F, 0.6F, 0.64F, 0.66F, 0.5F, 0.56F, 0.36F, 0.66F, 0.1F, 0.6F);
            circle(var1 + var3 * 0.3F, var2 + var3 * 0.48F, var3 * 0.07F, var4);
            circle(var1 + var3 * 0.7F, var2 + var3 * 0.48F, var3 * 0.07F, var4);
         } else if (S.d("65iJLbpmONOAQxR3mYh2Bj9lNUU=", 795537363).equals(var0)) {
            roundOutline(var1 + var3 * 0.08F, var2 + var3 * 0.14F, var3 * 0.72F, var3 * 0.72F, var3 * 0.08F, var5, var4, null);
            path(var1, var2, var3, var5 * 1.2F, var4, false, 0.3F, 0.5F, 0.46F, 0.66F, 0.94F, 0.18F);
         } else if (S.d("SDiyOf6zsUo=", -1033380421).equals(var0) || S.d("sctBFpFB0PFCW1iPCRQ=", 420977965).equals(var0)) {
            path(var1, var2, var3, var5, var4, true, 0.2F, 0.06F, 0.62F, 0.06F, 0.82F, 0.26F, 0.82F, 0.94F, 0.2F, 0.94F);
            path(var1, var2, var3, var5, var4, false, 0.62F, 0.06F, 0.62F, 0.26F, 0.82F, 0.26F);
            if (S.d("dVvH16gxrVBp4tre0mI=", 1105452989).equals(var0)) {
               line(var1 + var3 * 0.36F, var2 + var3 * 0.6F, var1 + var3 * 0.66F, var2 + var3 * 0.6F, var5, var4);
               line(var1 + var3 * 0.51F, var2 + var3 * 0.45F, var1 + var3 * 0.51F, var2 + var3 * 0.75F, var5, var4);
            } else {
               line(var1 + var3 * 0.34F, var2 + var3 * 0.5F, var1 + var3 * 0.68F, var2 + var3 * 0.5F, var5, var4);
               line(var1 + var3 * 0.34F, var2 + var3 * 0.68F, var1 + var3 * 0.68F, var2 + var3 * 0.68F, var5, var4);
            }
         } else if (S.d("1P82C4RgB3YY9w==", -1678424101).equals(var0)) {
            ring(var6, var7, var3 * 0.42F, var5, var4);
            line(var1 + var3 * 0.4F, var2 + var3 * 0.32F, var1 + var3 * 0.4F, var2 + var3 * 0.68F, var5 * 1.3F, var4);
            line(var1 + var3 * 0.6F, var2 + var3 * 0.32F, var1 + var3 * 0.6F, var2 + var3 * 0.68F, var5 * 1.3F, var4);
         } else if (S.d("ODTlHOyF", 1202697855).equals(var0)) {
            roundOutline(var1 + var3 * 0.08F, var2 + var3 * 0.42F, var3 * 0.84F, var3 * 0.3F, var3 * 0.05F, var5, var4, null);
            line(var1 + var3 * 0.12F, var2 + var3 * 0.72F, var1 + var3 * 0.12F, var2 + var3 * 0.88F, var5, var4);
            line(var1 + var3 * 0.88F, var2 + var3 * 0.72F, var1 + var3 * 0.88F, var2 + var3 * 0.88F, var5, var4);
            roundOutline(var1 + var3 * 0.14F, var2 + var3 * 0.28F, var3 * 0.24F, var3 * 0.14F, var3 * 0.04F, var5, var4, null);
            path(var1, var2, var3, var5, var4, false, 0.56F, 0.1F, 0.62F, 0.22F, 0.56F, 0.3F, 0.64F, 0.38F);
         } else if (S.d("u00iqDt1fAvKyDS/Ob6Z8Q==", 1415368657).equals(var0)) {
            line(var1 + var3 * 0.3F, var2 + var3 * 0.88F, var1 + var3 * 0.72F, var2 + var3 * 0.4F, var5 * 1.2F, var4);
            arc(var1 + var3 * 0.36F, var2 + var3 * 0.78F, var3 * 0.56F, -1.4765485471872026, -0.09424777960769379, var5 * 1.2F, var4);
            line(var1 + var3 * 0.04F, var2 + var3 * 0.5F, var1 + var3 * 0.2F, var2 + var3 * 0.5F, var5, var4);
            line(var1 + var3 * 0.04F, var2 + var3 * 0.66F, var1 + var3 * 0.16F, var2 + var3 * 0.66F, var5, var4);
         } else if (S.d("fV8dwdVcWJxMryqNdfE=", -926720884).equals(var0)) {
            line(var1 + var3 * 0.18F, var2 + var3 * 0.88F, var1 + var3 * 0.64F, var2 + var3 * 0.34F, var5 * 1.2F, var4);
            arc(var1 + var3 * 0.26F, var2 + var3 * 0.74F, var3 * 0.62F, -1.4765485471872026, -0.09424777960769379, var5 * 1.2F, var4);
         } else if (S.d("v8d6Jdwt", -1015788402).equals(var0)) {
            float var31 = var1 + var3 * 0.08F;
            float var42 = var2 + var3 * 0.86F;

            for (int var47 = 1; var47 <= 12; var47++) {
               float var50 = var47 / 12.0F;
               float var12 = var1 + var3 * (0.08F + 0.74F * var50);
               float var52 = var2 + var3 * (0.86F - 2.6F * var50 * (1.0F - var50) * 0.95F + 0.0F * var50);
               if (var47 % 2 == 1) {
                  line(var31, var42, var12, var52, var5, var4);
               }

               var31 = var12;
               var42 = var52;
            }

            circle(var1 + var3 * 0.82F, var2 + var3 * 0.86F, var3 * 0.1F, var4);
         } else if (S.d("lpDr5AN2fHqGtQ==", -82638391).equals(var0)) {
            line(var1 + var3 * 0.1F, var2 + var3 * 0.12F, var1 + var3 * 0.9F, var2 + var3 * 0.12F, var5 * 1.2F, var4);
            line(var6, var2 + var3 * 0.9F, var6, var2 + var3 * 0.3F, var5, var4);
            path(var1, var2, var3, var5, var4, false, 0.32F, 0.48F, 0.5F, 0.3F, 0.68F, 0.48F);
            line(var1 + var3 * 0.3F, var2 + var3 * 0.9F, var1 + var3 * 0.7F, var2 + var3 * 0.9F, var5, var4);
         } else if (S.d("RPtUSwT9Q2z9IvG5", -63932529).equals(var0)) {
            roundOutline(var1 + var3 * 0.28F, var2 + var3 * 0.66F, var3 * 0.44F, var3 * 0.28F, var3 * 0.05F, var5, var4, null);
            line(var1 + var3 * 0.42F, var2 + var3 * 0.66F, var1 + var3 * 0.36F, var2 + var3 * 0.06F, var5, var4);
            line(var1 + var3 * 0.58F, var2 + var3 * 0.66F, var1 + var3 * 0.64F, var2 + var3 * 0.06F, var5, var4);
            line(var6, var2 + var3 * 0.6F, var6, var2 + var3 * 0.14F, var5 * 0.8F, var4);
         } else if (S.d("Bd/xctqcrOBF8A==", 927921490).equals(var0)) {
            ring(var6, var7, var3 * 0.42F, var5, var4);
            ring(var6, var7, var3 * 0.22F, var5, var4);
            line(var6, var7, var1 + var3 * 0.82F, var2 + var3 * 0.2F, var5, var4);
            circle(var1 + var3 * 0.66F, var2 + var3 * 0.62F, var3 * 0.07F, var4);
         } else if (S.d("3S7yNmlnWsBKYg==", 178129113).equals(var0)) {
            roundOutline(var1 + var3 * 0.06F, var2 + var3 * 0.14F, var3 * 0.88F, var3 * 0.72F, var3 * 0.08F, var5, var4, null);
            line(var1 + var3 * 0.06F, var2 + var3 * 0.38F, var1 + var3 * 0.94F, var2 + var3 * 0.38F, var5, var4);
            line(var1 + var3 * 0.06F, var2 + var3 * 0.62F, var1 + var3 * 0.94F, var2 + var3 * 0.62F, var5, var4);
            line(var1 + var3 * 0.4F, var2 + var3 * 0.14F, var1 + var3 * 0.4F, var2 + var3 * 0.86F, var5, var4);
         } else if (S.d("w4c12zoDIvOoSVB4Y/8=", 951637232).equals(var0)) {
            path(var1, var2, var3, var5, var4, true, 0.5F, 0.08F, 0.94F, 0.88F, 0.06F, 0.88F);
            line(var6, var2 + var3 * 0.36F, var6, var2 + var3 * 0.62F, var5 * 1.2F, var4);
            circle(var6, var2 + var3 * 0.75F, var3 * 0.06F, var4);
         } else if (S.d("sVp3euD3v36h8GdE5yE=", 2063719635).equals(var0)) {
            path(var1, var2, var3, var5 * 1.2F, var4, false, 0.18F, 0.5F, 0.5F, 0.18F, 0.82F, 0.5F);
            path(var1, var2, var3, var5 * 1.2F, var4, false, 0.18F, 0.82F, 0.5F, 0.5F, 0.82F, 0.82F);
         } else if (S.d("zbaDx+PA", 883651508).equals(var0)) {
            path(var1, var2, var3, var5, var4, true, 0.2F, 0.36F, 0.36F, 0.14F, 0.64F, 0.14F, 0.8F, 0.36F, 0.5F, 0.88F);
            line(var1 + var3 * 0.2F, var2 + var3 * 0.36F, var1 + var3 * 0.8F, var2 + var3 * 0.36F, var5, var4);
            path(var1, var2, var3, var5 * 0.8F, var4, false, 0.38F, 0.36F, 0.5F, 0.88F, 0.62F, 0.36F);
         } else if (S.d("PAjMUGhtPE0=", -1748041735).equals(var0)) {
            path(var1, var2, var3, var5, var4, false, 0.5F, 0.24F, 0.5F, 0.1F, 0.12F, 0.1F, 0.12F, 0.9F, 0.5F, 0.9F, 0.5F, 0.76F);
            line(var1 + var3 * 0.34F, var7, var1 + var3 * 0.92F, var7, var5, var4);
            path(var1, var2, var3, var5, var4, false, 0.74F, 0.32F, 0.92F, 0.5F, 0.74F, 0.68F);
         } else if (S.d("3PPkwCEz1YPuLRmPMBQ=", -2055883344).equals(var0)) {
            arc(var6, var7, var3 * 0.36F, -1.0995574287564276, 4.5553093477052, var5, var4);
            float var32 = var6 + (float)Math.cos(-1.0995574287564276) * var3 * 0.36F;
            float var43 = var7 + (float)Math.sin(-1.0995574287564276) * var3 * 0.36F;
            line(var32, var43, var32 - var3 * 0.2F, var43 - var3 * 0.02F, var5, var4);
            line(var32, var43, var32 + var3 * 0.02F, var43 + var3 * 0.2F, var5, var4);
         } else if (S.d("BY0Atz3eabc=", -1758288836).equals(var0)) {
            path(var1, var2, var3, var5, var4, true, 0.5F, 0.06F, 0.66F, 0.22F, 0.5F, 0.38F, 0.34F, 0.22F);
            line(var6, var2 + var3 * 0.44F, var6, var2 + var3 * 0.72F, var5, var4);
            path(var1, var2, var3, var5, var4, false, 0.38F, 0.6F, 0.5F, 0.72F, 0.62F, 0.6F);
            line(var1 + var3 * 0.08F, var2 + var3 * 0.88F, var1 + var3 * 0.3F, var2 + var3 * 0.88F, var5, var4);
            line(var1 + var3 * 0.7F, var2 + var3 * 0.88F, var1 + var3 * 0.92F, var2 + var3 * 0.88F, var5, var4);
         } else if (S.d("CTqTULrdvZQSsw==", -2112858893).equals(var0)) {
            path(var1, var2, var3, var5, var4, true, 0.1F, 0.8F, 0.1F, 0.3F, 0.32F, 0.54F, 0.5F, 0.18F, 0.68F, 0.54F, 0.9F, 0.3F, 0.9F, 0.8F);
         } else if (S.d("Qnop2kqTmWU=", -1977787127).equals(var0)) {
            arc(var6, var7, var3 * 0.42F, 1.0995574287564276, 5.183627878423159, var5, var4);
            arc(var1 + var3 * 0.68F, var2 + var3 * 0.42F, var3 * 0.3F, 1.9477874452256718, 4.1469023027385274, var5, var4);
         } else if (S.d("g5h4VS/wR8xtc2HE", 1931879466).equals(var0)) {
            path(var1, var2, var3, var5, var4, true, 0.24F, 0.08F, 0.24F, 0.8F, 0.42F, 0.64F, 0.56F, 0.92F, 0.68F, 0.86F, 0.54F, 0.6F, 0.78F, 0.58F);
         } else if (S.d("Oir9ktd9eRQ=", -1320084918).equals(var0)) {
            roundOutline(var1 + var3 * 0.16F, var2 + var3 * 0.44F, var3 * 0.68F, var3 * 0.48F, var3 * 0.08F, var5, var4, null);
            arc(var6, var2 + var3 * 0.44F, var3 * 0.2F, Math.PI, Math.PI * 2, var5, var4);
            line(var1 + var3 * 0.3F, var2 + var3 * 0.44F, var1 + var3 * 0.3F, var2 + var3 * 0.38F, var5, var4);
            line(var1 + var3 * 0.7F, var2 + var3 * 0.44F, var1 + var3 * 0.7F, var2 + var3 * 0.38F, var5, var4);
            circle(var6, var2 + var3 * 0.66F, var3 * 0.07F, var4);
         } else if (S.d("no3lc6auOz4=", -1148338796).equals(var0)) {
            float var33 = var6 + var3 * 0.4F;
            float var44 = var2 + var3 * 0.22F;

            for (int var48 = 1; var48 <= 20; var48++) {
               double var51 = var48 * Math.PI * 2.0 / 20.0;
               float var53 = var6 + (float)Math.cos(var51) * var3 * 0.4F;
               float var54 = var2 + var3 * 0.22F + (float)Math.sin(var51) * var3 * 0.12F;
               line(var33, var44, var53, var54, var5, var4);
               var33 = var53;
               var44 = var54;
            }

            ring(var6, var2 + var3 * 0.68F, var3 * 0.2F, var5, var4);
         } else if (S.d("gcayFZsAtMcSrw==", -1179187236).equals(var0)) {
            path(var1, var2, var3, var5, var4, false, 0.46F, 0.42F, 0.08F, 0.16F, 0.12F, 0.46F, 0.04F, 0.6F, 0.24F, 0.74F, 0.46F, 0.56F);
            path(var1, var2, var3, var5, var4, false, 0.54F, 0.42F, 0.92F, 0.16F, 0.88F, 0.46F, 0.96F, 0.6F, 0.76F, 0.74F, 0.54F, 0.56F);
         } else if (S.d("nDLpir3deeg=", 451135790).equals(var0)) {
            path(var1, var2, var3, var5, var4, false, 0.1F, 0.8F, 0.2F, 0.14F, 0.44F, 0.5F);
            path(var1, var2, var3, var5, var4, false, 0.9F, 0.8F, 0.8F, 0.14F, 0.56F, 0.5F);
            arc(var6, var2 + var3 * 1.1F, var3 * 0.44F, 3.6128315516282616, 5.811946409141117, var5, var4);
         } else if (S.d("05DWrEs9", 922682965).equals(var0)) {
            circle(var6, var2 + var3 * 0.66F, var3 * 0.2F, var4);
            circle(var1 + var3 * 0.2F, var2 + var3 * 0.42F, var3 * 0.09F, var4);
            circle(var1 + var3 * 0.38F, var2 + var3 * 0.22F, var3 * 0.09F, var4);
            circle(var1 + var3 * 0.62F, var2 + var3 * 0.22F, var3 * 0.09F, var4);
            circle(var1 + var3 * 0.8F, var2 + var3 * 0.42F, var3 * 0.09F, var4);
         } else if (S.d("RczRSWtvyGE=", -1228176573).equals(var0)) {
            path(var1, var2, var3, var5, var4, false, 0.3F, 0.24F, 0.08F, 0.5F, 0.3F, 0.76F);
            path(var1, var2, var3, var5, var4, false, 0.7F, 0.24F, 0.92F, 0.5F, 0.7F, 0.76F);
            line(var1 + var3 * 0.58F, var2 + var3 * 0.16F, var1 + var3 * 0.42F, var2 + var3 * 0.84F, var5, var4);
         } else if (S.d("p093NHzVyuETG83z", -2008304884).equals(var0)) {
            roundOutline(var1 + var3 * 0.06F, var2 + var3 * 0.12F, var3 * 0.88F, var3 * 0.76F, var3 * 0.1F, var5, var4, null);
            line(var1 + var3 * 0.06F, var2 + var3 * 0.34F, var1 + var3 * 0.94F, var2 + var3 * 0.34F, var5, var4);
            circle(var1 + var3 * 0.2F, var2 + var3 * 0.23F, var3 * 0.05F, var4);
            circle(var1 + var3 * 0.32F, var2 + var3 * 0.23F, var3 * 0.05F, var4);
            line(var1 + var3 * 0.36F, var2 + var3 * 0.34F, var1 + var3 * 0.36F, var2 + var3 * 0.88F, var5, var4);
         } else if (S.d("67TzE8TTMrDq7JMsfNM=", 1967355069).equals(var0)) {
            ring(var1 + var3 * 0.36F, var2 + var3 * 0.28F, var3 * 0.16F, var5, var4);
            arc(var1 + var3 * 0.36F, var2 + var3 * 0.92F, var3 * 0.3F, 3.392920065876977, 5.089380098815465, var5, var4);
            line(var1 + var3 * 0.06F, var2 + var3 * 0.92F, var1 + var3 * 0.4F, var2 + var3 * 0.92F, var5, var4);
            ring(var1 + var3 * 0.7F, var2 + var3 * 0.7F, var3 * 0.2F, var5, var4);
            line(var1 + var3 * 0.56F, var2 + var3 * 0.84F, var1 + var3 * 0.84F, var2 + var3 * 0.56F, var5, var4);
         } else if (S.d("D7kWyotM1jA=", -1703003968).equals(var0)) {
            for (int var34 = 0; var34 < 3; var34++) {
               for (int var45 = 0; var45 < 3; var45++) {
                  roundOutline(
                     var1 + var3 * (0.06F + var34 * 0.31F), var2 + var3 * (0.06F + var45 * 0.31F), var3 * 0.26F, var3 * 0.26F, var3 * 0.05F, var5, var4, null
                  );
               }
            }

            circle(var1 + var3 * 0.5F, var2 + var3 * 0.5F, var3 * 0.06F, var4);
         } else if (S.d("Ubl4zg4y+nQ=", 1637118196).equals(var0)) {
            path(var1, var2, var3, var5 * 1.4F, var4, false, 0.12F, 0.54F, 0.4F, 0.8F, 0.9F, 0.22F);
         } else if (S.d("30duis3fNrRSkKXq", -893307053).equals(var0)) {
            line(var1 + var3 * 0.38F, var2 + var3 * 0.1F, var1 + var3 * 0.62F, var2 + var3 * 0.1F, var5 * 1.2F, var4);
            line(var1 + var3 * 0.42F, var2 + var3 * 0.12F, var1 + var3 * 0.44F, var2 + var3 * 0.38F, var5, var4);
            line(var1 + var3 * 0.58F, var2 + var3 * 0.12F, var1 + var3 * 0.56F, var2 + var3 * 0.38F, var5, var4);
            ring(var6, var2 + var3 * 0.62F, var3 * 0.3F, var5, var4);
            line(var1 + var3 * 0.34F, var2 + var3 * 0.66F, var1 + var3 * 0.66F, var2 + var3 * 0.66F, var5, var4);
         } else if (S.d("y49JIW5dIZH7vg==", -274892599).equals(var0)) {
            line(var1 + var3 * 0.1F, var2 + var3 * 0.9F, var1 + var3 * 0.9F, var2 + var3 * 0.9F, var5, var4);
            line(var1 + var3 * 0.26F, var2 + var3 * 0.9F, var1 + var3 * 0.26F, var2 + var3 * 0.58F, var5 * 1.7F, var4);
            line(var1 + var3 * 0.5F, var2 + var3 * 0.9F, var1 + var3 * 0.5F, var2 + var3 * 0.34F, var5 * 1.7F, var4);
            line(var1 + var3 * 0.74F, var2 + var3 * 0.9F, var1 + var3 * 0.74F, var2 + var3 * 0.2F, var5 * 1.7F, var4);
         } else if (S.d("ZSHq/ky1F9rX7O2trs/oDMrd", -2000992145).equals(var0) || S.d("rC6mcWcr/6EqGE9e+MnNKOTeo+4=", -1450235574).equals(var0)) {
            path(var1, var2, var3, var5, var4, false, 0.5F, 0.16F, 0.84F, 0.24F, 0.84F, 0.54F, 0.5F, 0.88F, 0.16F, 0.54F, 0.16F, 0.24F, 0.38F, 0.18F);
            circle(var1 + var3 * 0.44F, var2 + var3 * 0.17F, var3 * 0.045F, var4);
         } else if (S.d("c4oBzk8FCieOuw==", -92155879).equals(var0)) {
            arc(var6, var2 + var3 * 0.46F, var3 * 0.3F, Math.PI, Math.PI * 2, var5, var4);
            line(var1 + var3 * 0.2F, var2 + var3 * 0.46F, var1 + var3 * 0.2F, var2 + var3 * 0.8F, var5, var4);
            line(var1 + var3 * 0.8F, var2 + var3 * 0.46F, var1 + var3 * 0.8F, var2 + var3 * 0.8F, var5, var4);
            path(var1, var2, var3, var5, var4, false, 0.2F, 0.8F, 0.35F, 0.9F, 0.5F, 0.8F, 0.65F, 0.9F, 0.8F, 0.8F);
            circle(var1 + var3 * 0.4F, var2 + var3 * 0.44F, var3 * 0.045F, var4);
            circle(var1 + var3 * 0.6F, var2 + var3 * 0.44F, var3 * 0.045F, var4);
         } else if (S.d("nJgk3pi5GyC+oQ==", -449156034).equals(var0)) {
            path(var1, var2, var3, var5, var4, true, 0.5F, 0.06F, 0.6F, 0.4F, 0.94F, 0.5F, 0.6F, 0.6F, 0.5F, 0.94F, 0.4F, 0.6F, 0.06F, 0.5F, 0.4F, 0.4F);
         } else if (S.d("gH7nBu6Ihj8=", -129879179).equals(var0)) {
            line(var6, var2 + var3 * 0.1F, var6, var2 + var3 * 0.6F, var5 * 1.1F, var4);
            path(var1, var2, var3, var5 * 1.1F, var4, false, 0.32F, 0.42F, 0.5F, 0.62F, 0.68F, 0.42F);
            path(var1, var2, var3, var5, var4, false, 0.16F, 0.7F, 0.16F, 0.88F, 0.84F, 0.88F, 0.84F, 0.7F);
         } else if (S.d("OULL+gAaAJY=", -524793028).equals(var0)) {
            path(var1, var2, var3, var5, var4, true, 0.14F, 0.14F, 0.72F, 0.14F, 0.86F, 0.28F, 0.86F, 0.86F, 0.14F, 0.86F);
            roundOutline(var1 + var3 * 0.3F, var2 + var3 * 0.52F, var3 * 0.4F, var3 * 0.3F, var3 * 0.03F, var5, var4, null);
            line(var1 + var3 * 0.3F, var2 + var3 * 0.14F, var1 + var3 * 0.3F, var2 + var3 * 0.34F, var5, var4);
            line(var1 + var3 * 0.62F, var2 + var3 * 0.14F, var1 + var3 * 0.62F, var2 + var3 * 0.34F, var5, var4);
            line(var1 + var3 * 0.3F, var2 + var3 * 0.34F, var1 + var3 * 0.62F, var2 + var3 * 0.34F, var5, var4);
         } else if (S.d("16QlVcvTF83Q2KEt", -1181151923).equals(var0) || S.d("Z+2vgrtxZwOlzyJJ", -1470457275).equals(var0)) {
            line(var1 + var3 * 0.3F, var2 + var3 * 0.6F, var1 + var3 * 0.72F, var2 + var3 * 0.18F, var5 * 1.3F, var4);
            line(var1 + var3 * 0.72F, var2 + var3 * 0.18F, var1 + var3 * 0.84F, var2 + var3 * 0.3F, var5 * 1.3F, var4);
            path(var1, var2, var3, var5, var4, true, 0.3F, 0.6F, 0.4F, 0.7F, 0.18F, 0.82F);
         } else if (!S.d("8R4ZIUYEsaxFUUSv", 974116626).equals(var0) && !S.d("/iC8Gor/VOxauQ==", 1162329333).equals(var0)) {
            circle(var6, var7, var3 * 0.18F, var4);
         } else {
            line(var1 + var3 * 0.16F, var2 + var3 * 0.26F, var1 + var3 * 0.84F, var2 + var3 * 0.26F, var5 * 1.1F, var4);
            path(var1, var2, var3, var5, var4, false, 0.4F, 0.26F, 0.4F, 0.14F, 0.6F, 0.14F, 0.6F, 0.26F);
            path(var1, var2, var3, var5, var4, false, 0.24F, 0.26F, 0.3F, 0.88F, 0.7F, 0.88F, 0.76F, 0.26F);
            line(var1 + var3 * 0.42F, var2 + var3 * 0.4F, var1 + var3 * 0.44F, var2 + var3 * 0.76F, var5 * 0.85F, var4);
            line(var1 + var3 * 0.58F, var2 + var3 * 0.4F, var1 + var3 * 0.56F, var2 + var3 * 0.76F, var5 * 0.85F, var4);
         }
      } else if (canvas != null) {
         float var22 = var2 + var3 * 0.3F;
         java.awt.geom.Path2D.Float var36 = new java.awt.geom.Path2D.Float();
         var36.moveTo(var6, var2 + var3 * 0.9F);
         var36.curveTo(var1 + var3 * 0.46F, var2 + var3 * 0.7F, var1 + var3 * 0.04F, var2 + var3 * 0.54F, var1 + var3 * 0.04F, var22);
         var36.curveTo(var1 + var3 * 0.04F, var2 + var3 * 0.08F, var1 + var3 * 0.4F, var2 + var3 * 0.05F, var6, var2 + var3 * 0.28F);
         var36.curveTo(var1 + var3 * 0.6F, var2 + var3 * 0.05F, var1 + var3 * 0.96F, var2 + var3 * 0.08F, var1 + var3 * 0.96F, var22);
         var36.curveTo(var1 + var3 * 0.96F, var2 + var3 * 0.54F, var1 + var3 * 0.54F, var2 + var3 * 0.7F, var6, var2 + var3 * 0.9F);
         var36.closePath();
         if (S.d("UTEcGlSMK/pu5NVTLeTwZeSh", 1584122223).equals(var0)) {
            canvas.fill(var36);
         } else {
            canvas.setStroke(stroke(Math.max(1.0F, var3 / 8.0F)));
            canvas.draw(var36);
         }
      }
   }

   public static String categoryIcon(String var0) {
      String var1 = var0.toLowerCase(Locale.ROOT);
      if (var1.contains(S.d("hiibZ39Jj5JD83phqE2OEA==", 1926073975)) || var1.contains(S.d("PCy+g4++uZtKpTaBp8uhwE65", -1716608570))) {
         return S.d("GgOM8MiXblHNshW2LDeiNcNR", -588352804);
      } else if (var1.contains(S.d("jQojdWjymzCQUpyn", -102416132))) {
         return S.d("Zy/fR74ORP5NNNpq", -80553202);
      } else if (var1.contains(S.d("VJyMZp1+KyWX+1ju", 1094453551)) || var1.contains(S.d("KUWKxQ/XZkGT9Ycv", -734352581))) {
         return S.d("lEr1QIjkgD9u7u2o", 1655617941);
      } else if (var1.contains(S.d("YyvBmbArVKDeFAaK", -1500517370))) {
         return S.d("Zhww8Dt+EpU5tIB8VRs=", 1242614388);
      } else if (var1.contains(S.d("Y4k2doA3loeQ0givHIxZFw==", 2127675161))) {
         return S.d("v2XKEiLzzI9MAktIUrEFBHDt", -1227571610);
      } else if (var1.contains(S.d("GYt7io9SEF9KedTb", 548158125))) {
         return S.d("muV6wCYGhTk8U0DY3u8=", -959112362);
      } else {
         return !var1.contains(S.d("lpNSvfQqy09mLhJu", 1774249178)) && !var1.contains(S.d("w/v5lHymhvE5COrB", -1145542564))
            ? S.d("gkvvE6fh", -528812570)
            : S.d("iL7/WCMKv/UaFsny", -1939969865);
      }
   }

   public static int fade(int var0, float var1) {
      int var2 = Math.round((var0 >>> 24) * Math.max(0.0F, Math.min(1.0F, var1)));
      return var0 & 16777215 | var2 << 24;
   }

   static {
      int var0 = 0;

      for (int var1 = 0; var1 < 4; var1++) {
         double var2 = Math.PI + var1 * Math.PI / 2.0;

         for (int var4 = 0; var4 <= 6; var4++) {
            double var5 = var2 + var4 * (Math.PI / 2) / 6.0;
            ARC_COS[var0] = (float)Math.cos(var5);
            ARC_SIN[var0] = (float)Math.sin(var5);
            var0++;
         }
      }

      PTS = new float[56];
      PTS2 = new float[56];
      GLOW_AT = new float[]{0.0F, 0.18F, 0.42F, 0.7F, 1.0F};
      GLOW_OF = new float[]{1.0F, 0.6F, 0.28F, 0.08F, 0.0F};
      TEXT_GLOW = new float[][]{{1.2F, 0.5F}, {2.6F, 0.22F}};
      MODULE_ICONS = new String[][]{
         {S.d("rNcN/aDVlwg/FJiIGLhsiA==", -1218903414), S.d("0qSNvWSHj2V8K4AB", 1203730383)},
         {S.d("/cE59SCdgAS9XwCby3KINst9", 861197719), S.d("owSxLx1FwILmIppbxFI=", 1715414348)},
         {S.d("Zo37IsySZHPs+0KQ", 499725653), S.d("ardly3RqpZYrasOk", -155043613)},
         {S.d("ms/SrykiLflU7g7snj8H0xyHef0=", 1480701199), S.d("ZgWF/+nqKu0=", 254270148)},
         {S.d("JqbhSg6FxnBRhEgAkNfNLw==", 1536547899), S.d("srt68qYpDuoEheYx", -1438070222)},
         {S.d("OJZg2IROMNaUei4YX4FiuzuJ", 899250954), S.d("2FZtAQhvxM4=", 1164513001)},
         {S.d("eXdZUCt/Ur10YLQ7A15BOff7PUCpaQ==", -1553393149), S.d("5KKotcW/kaPni9Xo9vSz++UX", 721660327)},
         {S.d("TZoQOZHORkrdONHNPVk4b0p/EbBKpQ==", -1498697559), S.d("gsqJCSwBkMAjWehr", 1003959094)},
         {S.d("U+HW8W7KRHbcZdb428t3QLMdgKcYA1Kyzh8=", -418053520), S.d("sCiNzMF0xC7UYjf9", -783963220)},
         {S.d("6AJUr4ulBX7Ii0Vs", -2067036517), S.d("eX1ZFeSSxwjyfg==", -921372728)},
         {S.d("y+MxcnAM", -1838225742), S.d("L0oN+uAhjZdqIQ==", 771997831)},
         {S.d("oGnlG+GT5eDA79vqexVU0vnJ", 398375089), S.d("glplT+2OWgvvNWmQzEZCXA==", 196159848)},
         {S.d("7aTSOO22BkwlDJUCWBa2ik8D", 1697543455), S.d("sON5/Gr1", -1757336575)},
         {S.d("Vwg4n2voFsLN4TOEGhkPEQnEQpN6cfja", -1661036880), S.d("AvtlFnQp", 1781918665)},
         {S.d("gzpxegdfgguN4xjumf6EUp6qwoU=", -697130974), S.d("lRODzUFE", 1880429384)},
         {S.d("0oryOVi365kuj+es74SlttbiOKIM2w==", 1975535209), S.d("MqdjoR64rJPoLA==", -629484531)},
         {S.d("zPddULjer/QSkoT8BhBFdd+0", 540639347), S.d("NnyUWARlKyM=", 1608549654)},
         {S.d("9ra62QEDhRiVDiu7s+HHpmjMrV69zphFE+I=", -310996217), S.d("byVN6OdT2Eo=", 10463117)},
         {S.d("n1hnpTo8VCBPv5IJiOMKruy3dClzyfMIvk2t7P26K3D2j+b9", -1942509944), S.d("Mn3yhOBdtWDp+A==", 739926033)},
         {S.d("XR13jjArWg8GUc+5Au4gOkvpjK+lrt7kiWJ0CibMmQFTA2xe", 1120984487), S.d("IO0YuiXqqD2Duih0", 808305369)},
         {S.d("GtrZLzraC2U4Qe4nG/Rk18jJY7+oIqPSfg3AHfWI0+Z0gEsyKhiXVpFM6ws=", 1632538442), S.d("AIZW4eASyl62IQ==", -293029003)},
         {S.d("bzw78wgbY0mp6Iq+h4A=", 23069485), S.d("ixJ7nmlOk8KaiQ==", 1966763261)},
         {S.d("JgfX7dbLkO0TLf3hP/Ws57a5", 1487482892), S.d("FXLiCnPakMFNFYKbZHY=", 890615279)},
         {S.d("qkTSoifsmi0nppBv46rcTbgIf7uXYV+LaR4=", 860048213), S.d("smZdUZMnuFYvO0iI7rc=", -666592506)},
         {S.d("l3WBWKjH0trDr22eRI9NzyDILZ7Cdnc239yT6H3SEdw=", 1988152760), S.d("dFe7y3lh", -1561866548)},
         {S.d("wL3IqgwmPitcxGZzy9YDvqOKIJHdqVY3MOktSu8u+a8=", 1036825864), S.d("cvE0ibtvLGlmsw==", 573368260)},
         {S.d("f6i9HKMW3jkatUL297mdunlaEkI=", -1543793845), S.d("TRKqwVbO", -1169937070)},
         {S.d("9GkWx9dFpjkhnEp1tYSmoudx5v7T/g==", -1423100944), S.d("RkTQjCzKc/af/jJA5zc=", -1773222960)},
         {S.d("YuSiFR9q7xK2mfyjafr3S6g8bIy/lA==", 1220123522), S.d("c+Pb+WumElY=", -29132178)},
         {S.d("tPGARMypP+3rxcD9", -617696434), S.d("VVu+H0zsE+lK/J0E4Q0=", -1011998256)},
         {S.d("PDCnsGf0Kf6vZHUn576NvU3yDGaCksdQzL1buQ==", 716988885), S.d("WXj2Y2JeCgI=", -255315826)},
         {S.d("zqt0Itc0hVU51FNHd3znK6nSZXTPiA==", -821366262), S.d("eq2IktdNW2a8ig==", -1818418439)},
         {S.d("4zC6F5v6ozPkBKLDNdYmgxdp6SWGco3wy3Y=", 94359204), S.d("5F2strR1RNo=", 246384080)},
         {S.d("XN11B8rCoEmHQq6Zq7ktxbEGmNg7AoDW2gsMemwOJGipzg==", -1916040181), S.d("WTB0PsHAXFjL3Ytg", -1066301483)},
         {S.d("2OW+mwpECB3hpkMna0AVPSD61+6A6Q==", 98259632), S.d("7d28OdmBINI=", -1339796388)},
         {S.d("5R9mbsODFAi4zQ==", 412140745), S.d("ra/Mj2PlOqo=", -1978013370)},
         {S.d("Uy29z4iHBq0=", -986397236), S.d("/vhqOiFPepE=", 529376525)},
         {S.d("cg4kFrRVAgKypyli5BVsttEful6WfQ==", -2048792801), S.d("nP6HudTYXQA3nQ==", -1126236726)},
         {S.d("be8OjelbZ77U+revGf4Pxg==", -1577714477), S.d("MEdey938eGc=", -1257717674)},
         {S.d("HFyfJ/ej", -1442623899), S.d("8nlH+7MQ", 1620930303)},
         {S.d("3+omcmAcaJxsIW7KOzztJyXZ06peYKTP8PkgTg==", -1643033892), S.d("/N6q6dwJOxY=", -654775965)},
         {S.d("C/pzgtGHU669evQiqTdzCg==", 226192574), S.d("1G1FBs0xZ5e4Ygqr", -527891607)},
         {S.d("1RuQfjhR4GGte6tklxXdB7gLHRPPPBaC", 493904300), S.d("xPQmChl+IxcR3ZZn8owPqiuS", 1815422846)},
         {S.d("izAq0wgVhF6r1HwXsjdjsA==", -877567315), S.d("AcLXAlsO4RE01B670jc=", 1699881075)},
         {S.d("iyEkC+k1wG29JOiFU5ZgYUskWiA=", 1315718508), S.d("sPbXghM6Ue31A5KD", -906051148)},
         {S.d("xXXLrNHxcnPzhQwPPF2J0gcshxs=", 254082030), S.d("j5pga508znV1sQ==", -242030413)},
         {S.d("EET5lYsA4CnLlilGaWY0PZuNRBegYf7ToPDC6w==", 740575131), S.d("m9a8eBQcnAO81AHi", -579776328)},
         {S.d("hXO8lGa38lf2iVt4NtdB7Ls5voQ=", 409544067), S.d("TPhgWWGSKFc=", -1829143950)},
         {S.d("dNU7llm4IdqPAmCY1PmJMBnnKdYUCF0FTcn7BqQ3ncc=", 2069183813), S.d("4jMxGn2qVzvuE1gfv94JYnAZaxM=", 868715270)},
         {S.d("829dAKC9OyfimwUoy7bSwbLWDHg=", 1040658700), S.d("eMzrVoKhcjE3bg==", 1845039722)},
         {S.d("OYW5xBfg5x4KcMwsZJX19r8H", -290364300), S.d("FJJaepyTmxVDVw==", -1931595957)},
         {S.d("tegub9C8QM+pKr7Z", -553485989), S.d("U1U0j+JjBvUpyoQnbQIug+ah", 1445205713)},
         {S.d("yCp0T5pxr6S2K/fUPpzVci0oqBM=", -1966297881), S.d("3NsfeGDS4bwv+6gt", -837766909)},
         {S.d("CJy/TXs9+sDMEvuz0za/P060uy8=", 1830370375), S.d("bdfp94srQqMGM4I3RneY6aQE", 384650902)},
         {S.d("tOxQw2HoqSqI33C/b7dmQuSsCLc=", 582506497), S.d("RnXvFbFNNl8VR1GtvWZKSw==", -283014301)},
         {S.d("digLcb1AsKlPD4NstSvFFJ482uZpC2Sr", 676904384), S.d("TCw2kjOEkgvGiQ==", 397330666)},
         {S.d("vAqaBMNOIkmg1yhImXONaW0AEok=", 1218716676), S.d("OVW///aR1beizmdw1TM=", 664428154)},
         {S.d("cUpcRm4R4UeuhibyhXfsMRsbh/QWbBm8QfM4WsVj", -530053084), S.d("PGH2zb1E", -155633407)},
         {S.d("d2/lu9JjqYVAt0Hf", -1333102978), S.d("16T5MDUcmLGvIsH5", 1529756306)},
         {S.d("Mz/RCLjQGhCadi5/r03RccaHSQmBcwQ8duU=", -1571955248), S.d("w5JwlwUpJ0cRlUJHEu3xc9UF89fDzA==", 1779878425)},
         {S.d("5l0lslGQlvkS0pX/U+pBsQ==", -649053693), S.d("iZvrPTEtMw5dqPyzrSc=", 929742300)},
         {S.d("Jub5LxfJdzYVmw==", 145469432), S.d("h5O+cBiFmQtD0Q==", -975654981)},
         {S.d("LBO3fMfX0YQJwaJsLVqijyzzClo=", -501718245), S.d("YK+3sHcd1Rj2v0lgDUHdU7Uu", 984279115)},
         {S.d("cIZ72+My1vOjt+Sodxt/qT4Q", 1773186747), S.d("uMZ2IYu/Ii6uNd/f3XIFAw==", 393672256)},
         {S.d("KqFWn0deRxCaBHHthjxTYQEpalhB/Q==", -115978114), S.d("12s6aCbaDEUdf9nrlsi1bzW+5xo=", -1375155777)},
         {S.d("LVNoQK9wIoCKdn2XGy/NRxa4IWg=", 648365681), S.d("uaygmoUM867NOVhgJApyzwBs", -1203873898)},
         {S.d("Psy1WQBWHeVe8YRnyfyBm1arRAtfou+v", 2116647550), S.d("r7L2p6yI0i0x0H1SHSmdYsi1eYHPaw==", -1741066650)},
         {S.d("US6lEzj2O2FSvZz+Tfn09SWC", 1310760519), S.d("19I7rCYG0yoNHX/ZxoItqfr4", 1983912003)},
         {S.d("MyDtCWcbQqgIoDSNEKogCsOwRybDsBqfcx0=", 692069828), S.d("s1smJgCQTpbi0hbGefHkiNQLvrgYEo35", -1743737505)},
         {S.d("g0Yn/bke", -922817522), S.d("AGK3RBjF", 670314666)},
         {S.d("9EjTyesT2GM78w==", -1708782274), S.d("v9U9Q3XGr5cxsA==", 287358367)},
         {S.d("bJG/7skgT1aEhFvPXqoe2A==", -1270304433), S.d("500Eilxo4W67gbq2/q0=", 1526613645)},
         {S.d("T7QbqDWlDbG6LUaLVLU1Tmrq", 943667031), S.d("PgepmdQ7gzVaek9mcnWH4w==", -305941224)},
         {S.d("xlCpoYKU9AyoDRi/76EFC/9lQc8=", -190302814), S.d("8zD9zHEtE5RyCGCVaYvJvUEz", 1183464147)},
         {S.d("fLrjfCQNxFWMGJ8qGS74gH14", 872311401), S.d("EKS017BOHF6jUxFBPE0igQ==", -1642375657)},
         {S.d("a/G8XuH52459DnBahy/u8Q==", -1408511425), S.d("AseRkP31IZTo8Ubymcg=", -1245884534)},
         {S.d("NU6jeFKOuVWv10lZv45s/Svt4DBvAQrpQO4=", -2065042321), S.d("QswLdkyNfWk/sCfWJPcCEtKVKmLPVyQz", -1116352787)},
         {S.d("y3nbSiCcbtZ4LcGA2xfIkQ==", 216589013), S.d("SJaANXRGMdY6DJMZUwXgKg==", -83547602)},
         {S.d("54w2g2+enF0WLwoggNuGi7v8ZYjLFA==", -1929856513), S.d("bTpLaQE+V5pSDX/ZNpg=", -1655943215)},
         {S.d("1gTHYMODy/I7jHpFnJk2fgwRlZlEyRpg/lPmVYFC", 696020890), S.d("wB7nIygE396ePiYE", 1776170539)},
         {S.d("afGowRZzmhgInqn/U3BG2xmI+HDR5JVy", 2017247350), S.d("5V8tt1sZET+Sfr9/FZU=", -1191535867)},
         {S.d("rcEFZDlZnOULkXcwhECfSQuHVjA=", 1034151075), S.d("K5IyOr9f31t1/g==", 1446980512)},
         {S.d("zuO55iuFc0KxINElsT3M/+pY", -848320652), S.d("fnTyco4plbo=", 94171958)},
         {S.d("++0GQ6Og0c7MvdiNZ7C62w==", -1866896779), S.d("LnsmbpuL", 930070117)},
         {S.d("V4bc/SYRapcRaI+NpypD73gn", -196557429), S.d("rAOI3LlXjKg=", 276040744)},
         {S.d("gKoN/QtpNVBvfEe7mkgqbH6A2Eb9+GIexfuysCua", 1065661403), S.d("1PSrSbv2IqNhdQ==", -1813202609)},
         {S.d("UnVszuceZSXrQlD1CSI=", -1328817102), S.d("rpVRfxdLVCEz8w==", -1308302958)},
         {S.d("B1zJeUoIml8eNySFylvqbBp5s57QtQ==", -301312775), S.d("hrkuEihb6ps=", -1654912590)},
         {S.d("RdQTfh80f9nYFAOMT7hmRg==", -499476737), S.d("8KjdFi2L0g+wVA==", -1356556218)}
      };
      PICTURES = new HashMap<>();
      MIPMAPPED = new HashSet<>();
      ICONS = new HashMap<>();
   }
}
