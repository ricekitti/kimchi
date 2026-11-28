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
      GlStateManager.func_179090_x();
      GlStateManager.func_179147_l();
      GlStateManager.func_179118_c();
      GlStateManager.func_179129_p();
      GlStateManager.func_179120_a(770, 771, 1, 0);
      GlStateManager.func_179103_j(7425);
   }

   private static void end() {
      GlStateManager.func_179103_j(7424);
      GlStateManager.func_179089_o();
      GlStateManager.func_179141_d();
      GlStateManager.func_179084_k();
      GlStateManager.func_179098_w();
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
   }

   private static void colour(WorldRenderer var0, float var1, float var2, int var3) {
      var0.func_181662_b(var1, var2, 0.0)
         .func_181666_a((var3 >> 16 & 0xFF) / 255.0F, (var3 >> 8 & 0xFF) / 255.0F, (var3 & 0xFF) / 255.0F, (var3 >>> 24) / 255.0F)
         .func_181675_d();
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
            Tessellator var6 = Tessellator.func_178181_a();
            WorldRenderer var7 = var6.func_178180_c();
            var7.func_181668_a(6, DefaultVertexFormats.field_181706_f);
            colour(var7, var0 + var2 / 2.0F, var1 + var3 / 2.0F, var5);
            int var8 = outline(PTS, var0, var1, var2, var3, var4);

            for (int var9 = 0; var9 < var8; var9++) {
               colour(var7, PTS[var9 * 2], PTS[var9 * 2 + 1], var5);
            }

            colour(var7, PTS[0], PTS[1], var5);
            var6.func_78381_a();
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
         Tessellator var11 = Tessellator.func_178181_a();
         WorldRenderer var12 = var11.func_178180_c();
         var12.func_181668_a(6, DefaultVertexFormats.field_181706_f);
         colour(var12, var0 + var2 / 2.0F, var1 + var3 / 2.0F, at(var5, var6, var7, var8, var9, var10, var0 + var2 / 2.0F, var1 + var3 / 2.0F));
         int var13 = outline(PTS, var0, var1, var2, var3, var4);

         for (int var14 = 0; var14 < var13; var14++) {
            colour(var12, PTS[var14 * 2], PTS[var14 * 2 + 1], at(var5, var6, var7, var8, var9, var10, PTS[var14 * 2], PTS[var14 * 2 + 1]));
         }

         colour(var12, PTS[0], PTS[1], at(var5, var6, var7, var8, var9, var10, PTS[0], PTS[1]));
         var11.func_78381_a();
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
               Tessellator var8 = Tessellator.func_178181_a();
               WorldRenderer var9 = var8.func_178180_c();
               int var10 = outline(PTS, var0, var1, var2, var3, var4);
               int var11 = outline(PTS2, var0 + var5, var1 + var5, var2 - var5 * 2.0F, var3 - var5 * 2.0F, Math.max(0.0F, var4 - var5));
               var9.func_181668_a(5, DefaultVertexFormats.field_181706_f);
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

               var8.func_78381_a();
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
         Tessellator var11 = Tessellator.func_178181_a();
         WorldRenderer var12 = var11.func_178180_c();

         for (int var13 = 0; var13 < var8.length - 1; var13++) {
            float var14 = var8[var13] * var5;
            float var15 = var8[var13 + 1] * var5;
            int var16 = Math.round(var10 * var9[var13]);
            int var17 = Math.round(var10 * var9[var13 + 1]);
            int var18 = outline(PTS, var0 - var14, var1 - var14, var2 + var14 * 2.0F, var3 + var14 * 2.0F, var4 + var14);
            int var19 = outline(PTS2, var0 - var15, var1 - var15, var2 + var15 * 2.0F, var3 + var15 * 2.0F, var4 + var15);
            var12.func_181668_a(5, DefaultVertexFormats.field_181706_f);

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

            var11.func_78381_a();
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
                  FontRenderer var6 = Fonts.get(S.d("B6eshH7WIPU6DQ==", -572767812));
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
                              var0.func_175065_a(var5, var2 + (float)(Math.cos(var17) * var15), var3 + (float)(Math.sin(var17) * var15), var14, false);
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
         Tessellator var8 = Tessellator.func_178181_a();
         WorldRenderer var9 = var8.func_178180_c();
         byte var10 = 28;

         for (int var11 = 0; var11 < var4.length - 1; var11++) {
            float var12 = var4[var11] * var2;
            float var13 = var4[var11 + 1] * var2;
            int var14 = Math.round(var6 * var5[var11]) << 24 | var7;
            int var15 = Math.round(var6 * var5[var11 + 1]) << 24 | var7;
            var9.func_181668_a(5, DefaultVertexFormats.field_181706_f);

            for (int var16 = 0; var16 <= var10; var16++) {
               double var17 = var16 * Math.PI * 2.0 / var10;
               float var19 = (float)Math.cos(var17);
               float var20 = (float)Math.sin(var17);
               colour(var9, var0 + var19 * var12, var1 + var20 * var12, var14);
               colour(var9, var0 + var19 * var13, var1 + var20 * var13, var15);
            }

            var8.func_78381_a();
         }

         end();
      }
   }

   public static void roundVertical(float var0, float var1, float var2, float var3, float var4, int var5, int var6) {
      if (!GuiRender.tryGradient(var0, var1, var2, var3, var4, var5, var6, false)) {
         if (!(var2 <= 0.0F) && !(var3 <= 0.0F)) {
            begin();
            Tessellator var7 = Tessellator.func_178181_a();
            WorldRenderer var8 = var7.func_178180_c();
            var8.func_181668_a(6, DefaultVertexFormats.field_181706_f);
            colour(var8, var0 + var2 / 2.0F, var1 + var3 / 2.0F, lerp(var5, var6, 0.5F));
            int var9 = outline(PTS, var0, var1, var2, var3, var4);

            for (int var10 = 0; var10 < var9; var10++) {
               colour(var8, PTS[var10 * 2], PTS[var10 * 2 + 1], lerp(var5, var6, (PTS[var10 * 2 + 1] - var1) / var3));
            }

            colour(var8, PTS[0], PTS[1], lerp(var5, var6, (PTS[1] - var1) / var3));
            var7.func_78381_a();
            end();
         }
      }
   }

   public static void ridge(float[] var0, float[] var1, float var2, int var3, int var4) {
      begin();
      Tessellator var5 = Tessellator.func_178181_a();
      WorldRenderer var6 = var5.func_178180_c();
      var6.func_181668_a(5, DefaultVertexFormats.field_181706_f);

      for (int var7 = 0; var7 < var0.length; var7++) {
         colour(var6, var0[var7], var1[var7], var3);
         colour(var6, var0[var7], var2, var4);
      }

      var5.func_78381_a();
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
         Tessellator var7 = Tessellator.func_178181_a();
         WorldRenderer var8 = var7.func_178180_c();
         var8.func_181668_a(4, DefaultVertexFormats.field_181706_f);
         colour(var8, var0, var1, var6);
         colour(var8, var2, var3, var6);
         colour(var8, var4, var5, var6);
         var7.func_78381_a();
         end();
      }
   }

   public static void roundHorizontal(float var0, float var1, float var2, float var3, float var4, int var5, int var6) {
      if (!GuiRender.tryGradient(var0, var1, var2, var3, var4, var5, var6, true)) {
         if (!(var2 <= 0.0F) && !(var3 <= 0.0F)) {
            begin();
            Tessellator var7 = Tessellator.func_178181_a();
            WorldRenderer var8 = var7.func_178180_c();
            var8.func_181668_a(6, DefaultVertexFormats.field_181706_f);
            colour(var8, var0 + var2 / 2.0F, var1 + var3 / 2.0F, lerp(var5, var6, 0.5F));
            int var9 = outline(PTS, var0, var1, var2, var3, var4);

            for (int var10 = 0; var10 < var9; var10++) {
               colour(var8, PTS[var10 * 2], PTS[var10 * 2 + 1], lerp(var5, var6, (PTS[var10 * 2] - var0) / var2));
            }

            colour(var8, PTS[0], PTS[1], lerp(var5, var6, (PTS[0] - var0) / var2));
            var7.func_78381_a();
            end();
         }
      }
   }

   public static void petal(float var0, float var1, float var2, float var3, float var4, int var5) {
      begin();
      Tessellator var6 = Tessellator.func_178181_a();
      WorldRenderer var7 = var6.func_178180_c();
      var7.func_181668_a(6, DefaultVertexFormats.field_181706_f);
      colour(var7, var0, var1, var5);
      float var8 = (float)Math.cos(var4);
      float var9 = (float)Math.sin(var4);

      for (int var10 = 0; var10 <= 16; var10++) {
         double var11 = var10 * Math.PI * 2.0 / 16.0;
         float var13 = (float)Math.cos(var11) * var2 * (Math.cos(var11) > 0.0 ? 1.0F : 0.8F);
         float var14 = (float)Math.sin(var11) * var3;
         colour(var7, var0 + var13 * var8 - var14 * var9, var1 + var13 * var9 + var14 * var8, var5);
      }

      var6.func_78381_a();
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
      if (S.d("tkN+WRKt68AOjY+DylU=", 1626147894).equals(var0)) {
         return S.d("nV+FQ5Wt2R4=", 265456394);
      }

      for (String[] var4 : MODULE_ICONS) {
         if (var4[0].equals(var0)) {
            return var4[1];
         }
      }

      return S.d("fLACbYSbawMcKg==", 929202183);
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
      if (var1.contains(S.d("6CpGylPnUVSU6k9W", -692271069))
         || var1.contains(S.d("3Ame78qaHxC6Bq6P", -78968026))
         || var1.contains(S.d("/FoDAB6MJWsjPw==", 1413688777))
         || var1.contains(S.d("jnfjkMvMslY=", -1293471440))
         || var1.contains(S.d("PLkew9TMpKKgAA==", -881011953))) {
         return S.d("13XCR9K6w6w40s9onuY=", 1286355130);
      } else if (var1.contains(S.d("yYUiU6/evKQ=", 708603458)) || var1.contains(S.d("TwuXL+GP5l4=", -1388537347))) {
         return S.d("43+OG1pmlFQ=", 986100356);
      } else if (var1.contains(S.d("BprQq/AI24c3bMvotq0Xaw==", -246672826))
         || var1.contains(S.d("Du12xQ0jk6q3/Q==", 1652740935))
         || var1.contains(S.d("AOiLuGf+", 2105146934))) {
         return S.d("l4avlBsB", 1629444888);
      } else if (var1.contains(S.d("JazNDVqm", -674054131)) || var1.contains(S.d("i+kL03DJ4u8=", 1510868307))) {
         return S.d("6LnSSp3p", 154004642);
      } else {
         return !var1.contains(S.d("/3sLgLENGXjZykdpPVGgIk6q", 1345140406)) && !var1.contains(S.d("U5tblhpMrRQ=", 918294703))
            ? S.d("kzjHcE9dYjPkg1jeCc4=", 1290660248)
            : S.d("mqV4QmSVlXnXxQ==", 1673271023);
      }
   }

   public static ResourceLocation picture(String var0) {
      ResourceLocation var1 = PICTURES.get(var0);
      if (var1 != null) {
         return var1;
      }

      BufferedImage var2 = null;
      InputStream var3 = Draw.class.getResourceAsStream(S.d("hloPKX6EO+b/8kTEqj0Wy1iJut0jyjGLyA1IBw==", -1080771170) + var0);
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
      var1 = Minecraft.func_71410_x()
         .func_110434_K()
         .func_110578_a(S.d("sAXLiqHqINAPLJZ0", 862861279) + var0.replaceAll(S.d("HPIentuHoi1Q27K/lBFjL+ZsFNo=", 1111912279), S.d("6fo=", -610423082)), var4);

      try {
         if (GLContext.getCapabilities().OpenGL30) {
            GlStateManager.func_179144_i(var4.func_110552_b());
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
         Minecraft.func_71410_x().func_110434_K().func_110577_a(var0);
         GlStateManager.func_179098_w();
         GlStateManager.func_179147_l();
         GlStateManager.func_179118_c();
         GlStateManager.func_179129_p();
         GlStateManager.func_179120_a(770, 771, 1, 0);
         GL11.glTexParameteri(3553, 10241, MIPMAPPED.contains(var0) ? 9987 : 9729);
         GL11.glTexParameteri(3553, 10240, 9729);
         GL11.glTexParameteri(3553, 10242, 33071);
         GL11.glTexParameteri(3553, 10243, 33071);
         GlStateManager.func_179103_j(7425);
         Tessellator var11 = Tessellator.func_178181_a();
         WorldRenderer var12 = var11.func_178180_c();
         var12.func_181668_a(6, DefaultVertexFormats.field_181709_i);
         tinted(var12, var1 + var3 / 2.0F, var2 + var4 / 2.0F, (var6 + var8) / 2.0F, (var7 + var9) / 2.0F, var10, 0.5F);
         int var13 = outline(PTS, var1, var2, var3, var4, var5);

         for (int var14 = 0; var14 <= var13; var14++) {
            float var15 = PTS[var14 % var13 * 2];
            float var16 = PTS[var14 % var13 * 2 + 1];
            float var17 = var6 + (var15 - var1) / var3 * (var8 - var6);
            float var18 = var7 + (var16 - var2) / var4 * (var9 - var7);
            tinted(var12, var15, var16, var17, var18, var10, (var15 - var1) / var3);
         }

         var11.func_78381_a();
         GlStateManager.func_179103_j(7424);
         GlStateManager.func_179089_o();
         GlStateManager.func_179141_d();
         GlStateManager.func_179084_k();
         GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   private static void tinted(WorldRenderer var0, float var1, float var2, float var3, float var4, int[] var5, float var6) {
      int var7 = Gradient.at(var5, Math.max(0.0F, Math.min(1.0F, var6)));
      int var8 = var5[0] >>> 24;
      var0.func_181662_b(var1, var2, 0.0)
         .func_181673_a(var3, var4)
         .func_181666_a((var7 >> 16 & 0xFF) / 255.0F, (var7 >> 8 & 0xFF) / 255.0F, (var7 & 0xFF) / 255.0F, var8 / 255.0F)
         .func_181675_d();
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
         Tessellator var4 = Tessellator.func_178181_a();
         WorldRenderer var5 = var4.func_178180_c();
         var5.func_181668_a(6, DefaultVertexFormats.field_181706_f);
         colour(var5, var0, var1, var3);
         byte var6 = 20;

         for (int var7 = 0; var7 <= var6; var7++) {
            double var8 = var7 * Math.PI * 2.0 / var6;
            colour(var5, var0 + (float)Math.cos(var8) * var2, var1 + (float)Math.sin(var8) * var2, var3);
         }

         var4.func_78381_a();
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
         Tessellator var5 = Tessellator.func_178181_a();
         WorldRenderer var6 = var5.func_178180_c();
         var6.func_181668_a(5, DefaultVertexFormats.field_181706_f);
         byte var7 = 24;

         for (int var8 = 0; var8 <= var7; var8++) {
            double var9 = var8 * Math.PI * 2.0 / var7;
            colour(var6, var0 + (float)Math.cos(var9) * var2, var1 + (float)Math.sin(var9) * var2, var4);
            colour(var6, var0 + (float)Math.cos(var9) * (var2 - var3), var1 + (float)Math.sin(var9) * (var2 - var3), var4);
         }

         var5.func_78381_a();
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
            Tessellator var11 = Tessellator.func_178181_a();
            WorldRenderer var12 = var11.func_178180_c();
            var12.func_181668_a(7, DefaultVertexFormats.field_181706_f);
            colour(var12, var0 + var9, var1 + var10, var5);
            colour(var12, var0 - var9, var1 - var10, var5);
            colour(var12, var2 - var9, var3 - var10, var5);
            colour(var12, var2 + var9, var3 + var10, var5);
            var11.func_78381_a();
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

            GlStateManager.func_179098_w();
            GlStateManager.func_179147_l();
            GlStateManager.func_179118_c();
            GlStateManager.func_179120_a(770, 771, 1, 0);
            GlStateManager.func_179144_i(var5[0]);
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
            Tessellator var15 = Tessellator.func_178181_a();
            WorldRenderer var16 = var15.func_178180_c();
            var16.func_181668_a(7, DefaultVertexFormats.field_181709_i);
            var16.func_181662_b(var7, var10, 0.0).func_181673_a(0.0, 1.0).func_181666_a(var12, var13, var14, var11).func_181675_d();
            var16.func_181662_b(var9, var10, 0.0).func_181673_a(1.0, 1.0).func_181666_a(var12, var13, var14, var11).func_181675_d();
            var16.func_181662_b(var9, var8, 0.0).func_181673_a(1.0, 0.0).func_181666_a(var12, var13, var14, var11).func_181675_d();
            var16.func_181662_b(var7, var8, 0.0).func_181673_a(0.0, 0.0).func_181666_a(var12, var13, var14, var11).func_181675_d();
            var15.func_78381_a();
            GlStateManager.func_179141_d();
            GlStateManager.func_179084_k();
            GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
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

         GlStateManager.func_179098_w();
         GlStateManager.func_179147_l();
         GlStateManager.func_179118_c();
         GlStateManager.func_179103_j(7425);
         GlStateManager.func_179120_a(770, 771, 1, 0);
         GlStateManager.func_179144_i(var6[0]);
         GL11.glTexParameteri(3553, 10241, var6[1] == 1 ? 9987 : 9729);
         GL11.glTexParameteri(3553, 10240, 9729);
         float var7 = var3 * 16.0F / 128.0F;
         float var8 = var1 - var7;
         float var9 = var2 - var7;
         float var10 = var1 + var3 + var7;
         float var11 = var2 + var3 + var7;
         Tessellator var12 = Tessellator.func_178181_a();
         WorldRenderer var13 = var12.func_178180_c();
         var13.func_181668_a(7, DefaultVertexFormats.field_181709_i);
         var13.func_181662_b(var8, var11, 0.0)
            .func_181673_a(0.0, 1.0)
            .func_181666_a((var5 >> 16 & 0xFF) / 255.0F, (var5 >> 8 & 0xFF) / 255.0F, (var5 & 0xFF) / 255.0F, (var5 >>> 24) / 255.0F)
            .func_181675_d();
         var13.func_181662_b(var10, var11, 0.0)
            .func_181673_a(1.0, 1.0)
            .func_181666_a((var5 >> 16 & 0xFF) / 255.0F, (var5 >> 8 & 0xFF) / 255.0F, (var5 & 0xFF) / 255.0F, (var5 >>> 24) / 255.0F)
            .func_181675_d();
         var13.func_181662_b(var10, var9, 0.0)
            .func_181673_a(1.0, 0.0)
            .func_181666_a((var4 >> 16 & 0xFF) / 255.0F, (var4 >> 8 & 0xFF) / 255.0F, (var4 & 0xFF) / 255.0F, (var4 >>> 24) / 255.0F)
            .func_181675_d();
         var13.func_181662_b(var8, var9, 0.0)
            .func_181673_a(0.0, 0.0)
            .func_181666_a((var4 >> 16 & 0xFF) / 255.0F, (var4 >> 8 & 0xFF) / 255.0F, (var4 & 0xFF) / 255.0F, (var4 >>> 24) / 255.0F)
            .func_181675_d();
         var12.func_78381_a();
         GlStateManager.func_179103_j(7424);
         GlStateManager.func_179141_d();
         GlStateManager.func_179084_k();
         GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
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
            GlStateManager.func_179144_i(var4.func_110552_b());
            GL30.glGenerateMipmap(3553);
            var5 = 1;
         }
      } catch (Throwable var9) {
      }

      return new int[]{var4.func_110552_b(), var5};
   }

   private static BasicStroke stroke(float var0) {
      return new BasicStroke(var0, 1, 1);
   }

   private static void paintIcon(String var0, float var1, float var2, float var3, int var4) {
      float var5 = Math.max(1.0F, var3 / 9.0F);
      float var6 = var1 + var3 / 2.0F;
      float var7 = var2 + var3 / 2.0F;
      if (S.d("WWVHJrYf8B54yGYl", -250143825).equals(var0)) {
         line(var1 + var3 * 0.15F, var2 + var3 * 0.15F, var1 + var3 * 0.85F, var2 + var3 * 0.85F, var5, var4);
         line(var1 + var3 * 0.85F, var2 + var3 * 0.15F, var1 + var3 * 0.15F, var2 + var3 * 0.85F, var5, var4);
         line(var1 + var3 * 0.55F, var2 + var3 * 0.85F, var1 + var3 * 0.85F, var2 + var3 * 0.55F, var5, var4);
         line(var1 + var3 * 0.45F, var2 + var3 * 0.85F, var1 + var3 * 0.15F, var2 + var3 * 0.55F, var5, var4);
      } else if (S.d("X1oW/TFkHcPfgA==", -563002280).equals(var0)) {
         line(var1 + var3 * 0.28F, var2 + var3 * 0.72F, var1 + var3 * 0.84F, var2 + var3 * 0.16F, var5, var4);
         line(var1 + var3 * 0.18F, var2 + var3 * 0.62F, var1 + var3 * 0.4F, var2 + var3 * 0.84F, var5, var4);
         line(var1 + var3 * 0.28F, var2 + var3 * 0.72F, var1 + var3 * 0.15F, var2 + var3 * 0.85F, var5, var4);
         circle(var1 + var3 * 0.15F, var2 + var3 * 0.85F, var3 * 0.06F, var4);
      } else if (S.d("SNBWQ7bCTFk=", -1261946019).equals(var0)) {
         roundOutline(var1 + var3 * 0.1F, var2 + var3 * 0.16F, var3 * 0.8F, var3 * 0.52F, var3 * 0.14F, var5, var4, null);
         line(var1 + var3 * 0.3F, var2 + var3 * 0.66F, var1 + var3 * 0.22F, var2 + var3 * 0.86F, var5, var4);
         line(var1 + var3 * 0.22F, var2 + var3 * 0.86F, var1 + var3 * 0.46F, var2 + var3 * 0.66F, var5, var4);
         circle(var1 + var3 * 0.34F, var2 + var3 * 0.42F, var3 * 0.055F, var4);
         circle(var1 + var3 * 0.5F, var2 + var3 * 0.42F, var3 * 0.055F, var4);
         circle(var1 + var3 * 0.66F, var2 + var3 * 0.42F, var3 * 0.055F, var4);
      } else if (S.d("qZWtrhyzHF+PgQ==", 1196037264).equals(var0)) {
         line(var1 + var3 * 0.5F, var2 + var3 * 0.18F, var1 + var3 * 0.24F, var2 + var3 * 0.54F, var5, var4);
         line(var1 + var3 * 0.5F, var2 + var3 * 0.18F, var1 + var3 * 0.76F, var2 + var3 * 0.54F, var5, var4);
         line(var1 + var3 * 0.24F, var2 + var3 * 0.54F, var1 + var3 * 0.76F, var2 + var3 * 0.54F, var5, var4);
         line(var1 + var3 * 0.24F, var2 + var3 * 0.8F, var1 + var3 * 0.76F, var2 + var3 * 0.8F, var5 * 1.2F, var4);
      } else if (S.d("9Cu3dX+sMYEpRddy", 966747624).equals(var0)) {
         roundOutline(var1 + var3 * 0.08F, var2 + var3 * 0.12F, var3 * 0.84F, var3 * 0.58F, var3 * 0.08F, var5, var4, null);
         line(var6, var2 + var3 * 0.7F, var6, var2 + var3 * 0.86F, var5, var4);
         line(var1 + var3 * 0.3F, var2 + var3 * 0.88F, var1 + var3 * 0.7F, var2 + var3 * 0.88F, var5, var4);
      } else if (S.d("lZz7hstYWHYF6SFWiVw=", 970162449).equals(var0)) {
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
      } else if (S.d("vVeNWQ3hIfGQ2bpJJx1K4UUL", 314607756).equals(var0)) {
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
      } else if (S.d("odx6S7VrZwWIZPKbE0Q=", -1348405300).equals(var0)) {
         roundOutline(var1 + var3 * 0.18F, var2 + var3 * 0.08F, var3 * 0.64F, var3 * 0.84F, var3 * 0.08F, var5, var4, null);

         for (int var21 = 0; var21 < 3; var21++) {
            line(var1 + var3 * 0.32F, var2 + var3 * (0.32F + var21 * 0.18F), var1 + var3 * 0.68F, var2 + var3 * (0.32F + var21 * 0.18F), var5, var4);
         }
      } else if (S.d("esG9bVgpCDyKMF7g", -1867570132).equals(var0)) {
         ring(var6, var2 + var3 * 0.32F, var3 * 0.2F, var5, var4);
         line(var1 + var3 * 0.18F, var2 + var3 * 0.9F, var1 + var3 * 0.3F, var2 + var3 * 0.62F, var5, var4);
         line(var1 + var3 * 0.3F, var2 + var3 * 0.62F, var1 + var3 * 0.7F, var2 + var3 * 0.62F, var5, var4);
         line(var1 + var3 * 0.7F, var2 + var3 * 0.62F, var1 + var3 * 0.82F, var2 + var3 * 0.9F, var5, var4);
      } else if (S.d("J2wpc2r89BjQDyti", -959040081).equals(var0)) {
         ring(var1 + var3 * 0.42F, var2 + var3 * 0.42F, var3 * 0.3F, var5, var4);
         line(var1 + var3 * 0.64F, var2 + var3 * 0.64F, var1 + var3 * 0.9F, var2 + var3 * 0.9F, var5 * 1.2F, var4);
      } else if (S.d("AuT7KVZUW92zhg==", -696750449).equals(var0)) {
         line(var1 + var3 * 0.2F, var2 + var3 * 0.2F, var1 + var3 * 0.8F, var2 + var3 * 0.8F, var5 * 1.2F, var4);
         line(var1 + var3 * 0.8F, var2 + var3 * 0.2F, var1 + var3 * 0.2F, var2 + var3 * 0.8F, var5 * 1.2F, var4);
      } else if (S.d("iqPmzWAl1rGM+G9KFkU=", 1490072044).equals(var0)) {
         line(var1 + var3 * 0.2F, var2 + var3 * 0.38F, var6, var2 + var3 * 0.65F, var5 * 1.2F, var4);
         line(var6, var2 + var3 * 0.65F, var1 + var3 * 0.8F, var2 + var3 * 0.38F, var5 * 1.2F, var4);
      } else if (S.d("mGMzcj0o", 660812613).equals(var0)) {
         line(var1 + var3 * 0.05F, var7, var1 + var3 * 0.5F, var2 + var3 * 0.22F, var5, var4);
         line(var1 + var3 * 0.5F, var2 + var3 * 0.22F, var1 + var3 * 0.95F, var7, var5, var4);
         line(var1 + var3 * 0.05F, var7, var1 + var3 * 0.5F, var2 + var3 * 0.78F, var5, var4);
         line(var1 + var3 * 0.5F, var2 + var3 * 0.78F, var1 + var3 * 0.95F, var7, var5, var4);
         circle(var6, var7, var3 * 0.14F, var4);
      } else if (!S.d("N3lIYzJCr/FDlQ==", 163674682).equals(var0) && !S.d("xvOR0XdrCLHnmXJea7INZC7e", 1347939028).equals(var0)) {
         if (S.d("1SMWKeI2D3EWKQ==", -195673302).equals(var0)) {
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
         } else if (S.d("hS9P/vhsunCfmg==", -176877037).equals(var0)) {
            line(var1 + var3 * 0.1F, var2 + var3 * 0.45F, var1 + var3 * 0.9F, var2 + var3 * 0.12F, var5, var4);
            line(var1 + var3 * 0.9F, var2 + var3 * 0.12F, var1 + var3 * 0.6F, var2 + var3 * 0.9F, var5, var4);
            line(var1 + var3 * 0.6F, var2 + var3 * 0.9F, var1 + var3 * 0.45F, var2 + var3 * 0.55F, var5, var4);
            line(var1 + var3 * 0.45F, var2 + var3 * 0.55F, var1 + var3 * 0.1F, var2 + var3 * 0.45F, var5, var4);
            line(var1 + var3 * 0.45F, var2 + var3 * 0.55F, var1 + var3 * 0.9F, var2 + var3 * 0.12F, var5, var4);
         } else if (S.d("UIz1u7Iwpsg=", 154817132).equals(var0)) {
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
         } else if (S.d("2D0f2RWDUeA=", 565191821).equals(var0)) {
            line(var1 + var3 * 0.2F, var2 + var3 * 0.72F, var1 + var3 * 0.8F, var2 + var3 * 0.72F, var5, var4);
            line(var1 + var3 * 0.2F, var2 + var3 * 0.72F, var1 + var3 * 0.28F, var2 + var3 * 0.4F, var5, var4);
            line(var1 + var3 * 0.8F, var2 + var3 * 0.72F, var1 + var3 * 0.72F, var2 + var3 * 0.4F, var5, var4);
            line(var1 + var3 * 0.28F, var2 + var3 * 0.4F, var6, var2 + var3 * 0.14F, var5, var4);
            line(var1 + var3 * 0.72F, var2 + var3 * 0.4F, var6, var2 + var3 * 0.14F, var5, var4);
            circle(var6, var2 + var3 * 0.84F, var3 * 0.08F, var4);
         } else if (S.d("fm9qsLmOTr7TMQ==", 1513518468).equals(var0)) {
            float[] var25 = new float[]{0.04F, 0.3F, 0.4F, 0.55F, 0.66F, 0.96F};
            float[] var38 = new float[]{0.55F, 0.55F, 0.18F, 0.88F, 0.55F, 0.55F};

            for (int var46 = 0; var46 < var25.length - 1; var46++) {
               line(var1 + var3 * var25[var46], var2 + var3 * var38[var46], var1 + var3 * var25[var46 + 1], var2 + var3 * var38[var46 + 1], var5, var4);
            }
         } else if (S.d("o85ZB787p5/wl97g", -550010331).equals(var0)) {
            ring(var6, var7, var3 * 0.38F, var5, var4);
            ring(var6, var7, var3 * 0.16F, var5, var4);
            line(var6, var2, var6, var2 + var3 * 0.18F, var5, var4);
            line(var6, var2 + var3 * 0.82F, var6, var2 + var3, var5, var4);
            line(var1, var7, var1 + var3 * 0.18F, var7, var5, var4);
            line(var1 + var3 * 0.82F, var7, var1 + var3, var7, var5, var4);
         } else if (S.d("ckzIjXtceHSBx/s3", 796753460).equals(var0)) {
            line(var6, var2 + var3 * 0.06F, var1 + var3 * 0.85F, var2 + var3 * 0.22F, var5, var4);
            line(var1 + var3 * 0.85F, var2 + var3 * 0.22F, var1 + var3 * 0.8F, var2 + var3 * 0.6F, var5, var4);
            line(var1 + var3 * 0.8F, var2 + var3 * 0.6F, var6, var2 + var3 * 0.94F, var5, var4);
            line(var6, var2 + var3 * 0.94F, var1 + var3 * 0.2F, var2 + var3 * 0.6F, var5, var4);
            line(var1 + var3 * 0.2F, var2 + var3 * 0.6F, var1 + var3 * 0.15F, var2 + var3 * 0.22F, var5, var4);
            line(var1 + var3 * 0.15F, var2 + var3 * 0.22F, var6, var2 + var3 * 0.06F, var5, var4);
         } else if (S.d("te6QhWlxjuWSvA==", 1278571378).equals(var0)) {
            ring(var6, var7, var3 * 0.42F, var5, var4);
            line(var6, var7, var6, var2 + var3 * 0.24F, var5, var4);
            line(var6, var7, var1 + var3 * 0.7F, var2 + var3 * 0.62F, var5, var4);
         } else if (S.d("X02GIPP7", 1480056942).equals(var0)) {
            roundOutline(var1 + var3 * 0.1F, var2 + var3 * 0.3F, var3 * 0.8F, var3 * 0.6F, var3 * 0.06F, var5, var4, null);
            line(var1 + var3 * 0.06F, var2 + var3 * 0.3F, var1 + var3 * 0.2F, var2 + var3 * 0.1F, var5, var4);
            line(var1 + var3 * 0.2F, var2 + var3 * 0.1F, var1 + var3 * 0.8F, var2 + var3 * 0.1F, var5, var4);
            line(var1 + var3 * 0.8F, var2 + var3 * 0.1F, var1 + var3 * 0.94F, var2 + var3 * 0.3F, var5, var4);
            line(var1 + var3 * 0.4F, var2 + var3 * 0.5F, var1 + var3 * 0.6F, var2 + var3 * 0.5F, var5, var4);
         } else if (S.d("FHWY23QvDB4=", -2052860325).equals(var0)) {
            for (int var26 = 0; var26 < 3; var26++) {
               float var39 = var2 + var3 * (0.22F + var26 * 0.28F);
               circle(var1 + var3 * 0.14F, var39, var3 * 0.07F, var4);
               line(var1 + var3 * 0.32F, var39, var1 + var3 * 0.92F, var39, var5, var4);
            }
         } else if (S.d("8ergmKcpT6WSvSujGOI=", -929753799).equals(var0)) {
            ring(var6, var7, var3 * 0.42F, var5, var4);
            circle(var1 + var3 * 0.32F, var2 + var3 * 0.38F, var3 * 0.08F, var4);
            circle(var1 + var3 * 0.52F, var2 + var3 * 0.26F, var3 * 0.08F, var4);
            circle(var1 + var3 * 0.7F, var2 + var3 * 0.4F, var3 * 0.08F, var4);
            circle(var1 + var3 * 0.4F, var2 + var3 * 0.66F, var3 * 0.1F, var4);
         } else if (S.d("pnKZWmBE", -2075562518).equals(var0)) {
            ring(var6, var2 + var3 * 0.38F, var3 * 0.3F, var5, var4);
            circle(var6, var2 + var3 * 0.38F, var3 * 0.1F, var4);
            line(var1 + var3 * 0.24F, var2 + var3 * 0.56F, var6, var2 + var3 * 0.96F, var5, var4);
            line(var1 + var3 * 0.76F, var2 + var3 * 0.56F, var6, var2 + var3 * 0.96F, var5, var4);
         } else if (S.d("DKD1M+5l6CcP4+7ov+A=", -706348676).equals(var0)) {
            for (int var27 = 0; var27 < 3; var27++) {
               float var40 = var2 + var3 * (0.2F + var27 * 0.3F);
               line(var1 + var3 * 0.06F, var40, var1 + var3 * 0.94F, var40, var5, var4);
               circle(var1 + var3 * (var27 == 1 ? 0.66F : 0.32F), var40, var3 * 0.12F, var4);
            }
         } else if (S.d("y+z9nNmV", -1633039791).equals(var0)) {
            ring(var1 + var3 * 0.3F, var7, var3 * 0.22F, var5, var4);
            line(var1 + var3 * 0.52F, var7, var1 + var3 * 0.94F, var7, var5, var4);
            line(var1 + var3 * 0.8F, var7, var1 + var3 * 0.8F, var7 + var3 * 0.2F, var5, var4);
         } else if (S.d("Sxux39q2/kQeIg==", -375547560).equals(var0)) {
            ring(var6, var7, var3 * 0.42F, var5, var4);
            line(var1 + var3 * 0.3F, var2 + var3 * 0.52F, var1 + var3 * 0.45F, var2 + var3 * 0.66F, var5 * 1.2F, var4);
            line(var1 + var3 * 0.45F, var2 + var3 * 0.66F, var1 + var3 * 0.72F, var2 + var3 * 0.36F, var5 * 1.2F, var4);
         } else if (S.d("GMZ3eofHXencTe4IGaI=", -2075676499).equals(var0)) {
            ring(var6, var7, var3 * 0.4F, var5, var4);
            circle(var1 + var3 * 0.4F, var2 + var3 * 0.4F, var3 * 0.1F, var4);
            line(var1 + var3 * 0.2F, var2 + var3 * 0.8F, var1 + var3 * 0.8F, var2 + var3 * 0.2F, var5 * 1.1F, var4);
         } else if (S.d("T8LU9GzSREZ9SAM+", -1552798465).equals(var0)) {
            line(var1 + var3 * 0.08F, var7, var1 + var3 * 0.92F, var7, var5, var4);
            path(var1, var2, var3, var5, var4, false, 0.28F, 0.3F, 0.08F, 0.5F, 0.28F, 0.7F);
            path(var1, var2, var3, var5, var4, false, 0.72F, 0.3F, 0.92F, 0.5F, 0.72F, 0.7F);
         } else if (S.d("UtvkyISiC9w=", -6600371).equals(var0)) {
            line(var1 + var3 * 0.62F, var2 + var3 * 0.06F, var1 + var3 * 0.62F, var2 + var3 * 0.62F, var5, var4);
            arc(var1 + var3 * 0.44F, var2 + var3 * 0.62F, var3 * 0.18F, 0.0, Math.PI, var5, var4);
            path(var1, var2, var3, var5, var4, false, 0.26F, 0.62F, 0.26F, 0.44F, 0.36F, 0.54F);
            circle(var1 + var3 * 0.62F, var2 + var3 * 0.08F, var3 * 0.07F, var4);
         } else if (S.d("WIcqAU81DVhDhiuaSZwSH0BD", 1929452069).equals(var0)) {
            line(var1 + var3 * 0.2F, var2 + var3 * 0.1F, var1 + var3 * 0.8F, var2 + var3 * 0.1F, var5, var4);
            line(var1 + var3 * 0.2F, var2 + var3 * 0.9F, var1 + var3 * 0.8F, var2 + var3 * 0.9F, var5, var4);
            path(var1, var2, var3, var5, var4, false, 0.28F, 0.1F, 0.72F, 0.9F);
            path(var1, var2, var3, var5, var4, false, 0.72F, 0.1F, 0.28F, 0.9F);
            triangle(var6, var2 + var3 * 0.62F, var1 + var3 * 0.36F, var2 + var3 * 0.86F, var1 + var3 * 0.64F, var2 + var3 * 0.86F, var4);
         } else if (S.d("xjpMW+IjlDBlBcpb", 862317707).equals(var0)) {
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
         } else if (S.d("XtABqqZVuOCIwQ7E", 1153312134).equals(var0)) {
            line(var6, var2 + var3 * 0.06F, var6, var2 + var3 * 0.44F, var5, var4);
            path(var1, var2, var3, var5, var4, false, 0.32F, 0.28F, 0.5F, 0.46F, 0.68F, 0.28F);
            roundOutline(var1 + var3 * 0.22F, var2 + var3 * 0.6F, var3 * 0.56F, var3 * 0.32F, var3 * 0.06F, var5, var4, null);
         } else if (S.d("sTdjVcM2CyGSFQby0uHwwfjo", -1300399760).equals(var0)) {
            roundOutline(var1 + var3 * 0.2F, var2 + var3 * 0.62F, var3 * 0.6F, var3 * 0.2F, var3 * 0.04F, var5, var4, null);
            line(var1 + var3 * 0.24F, var2 + var3 * 0.82F, var1 + var3 * 0.24F, var2 + var3 * 0.92F, var5, var4);
            line(var1 + var3 * 0.76F, var2 + var3 * 0.82F, var1 + var3 * 0.76F, var2 + var3 * 0.92F, var5, var4);
            arc(var6, var2 + var3 * 0.84F, var3 * 0.44F, Math.PI, Math.PI * 2, var5, var4);
            line(var1 + var3 * 0.06F, var2 + var3 * 0.84F, var1 + var3 * 0.94F, var2 + var3 * 0.84F, var5, var4);
         } else if (S.d("0NFAxhwdAcOFcaR4i24=", 1610199566).equals(var0)) {
            ring(var6, var7, var3 * 0.13F, var5, var4);
            float var29 = var3 * 0.2F;
            line(var1 + var3 * 0.4F, var2 + var3 * 0.12F, var1 + var3 * 0.6F, var2 + var3 * 0.12F, var29, var4);
            line(var1 + var3 * 0.4F, var2 + var3 * 0.88F, var1 + var3 * 0.6F, var2 + var3 * 0.88F, var29, var4);
            line(var1 + var3 * 0.12F, var2 + var3 * 0.4F, var1 + var3 * 0.12F, var2 + var3 * 0.6F, var29, var4);
            line(var1 + var3 * 0.88F, var2 + var3 * 0.4F, var1 + var3 * 0.88F, var2 + var3 * 0.6F, var29, var4);
         } else if (S.d("PFHozzFGqMSMvEoP", 1373734593).equals(var0)) {
            arc(var6, var7, var3 * 0.42F, -Math.PI / 4, Math.PI * 3.0 / 2.0, var5, var4);
            float var30 = var6 + (float)Math.cos(-Math.PI / 4) * var3 * 0.42F;
            float var41 = var7 + (float)Math.sin(-Math.PI / 4) * var3 * 0.42F;
            line(var30, var41, var30 - var3 * 0.18F, var41 - var3 * 0.04F, var5, var4);
            line(var30, var41, var30 + var3 * 0.04F, var41 + var3 * 0.18F, var5, var4);
            path(var1, var2, var3, var5, var4, true, 0.42F, 0.34F, 0.66F, 0.5F, 0.42F, 0.66F);
         } else if (S.d("S1rFImW8SFC4pA==", -465270874).equals(var0)) {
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
         } else if (S.d("g8atj9PgDyZ+70H7", -1937586648).equals(var0)) {
            ring(var1 + var3 * 0.42F, var2 + var3 * 0.3F, var3 * 0.17F, var5, var4);
            arc(var1 + var3 * 0.42F, var2 + var3 * 0.92F, var3 * 0.34F, Math.PI, Math.PI * 2, var5, var4);
            circle(var1 + var3 * 0.82F, var2 + var3 * 0.78F, var3 * 0.11F, var4);
         } else if (S.d("yQHmFi982FE=", -1193528897).equals(var0)) {
            path(var1, var2, var3, var5, var4, true, 0.06F, 0.36F, 0.94F, 0.36F, 0.9F, 0.6F, 0.64F, 0.66F, 0.5F, 0.56F, 0.36F, 0.66F, 0.1F, 0.6F);
            circle(var1 + var3 * 0.3F, var2 + var3 * 0.48F, var3 * 0.07F, var4);
            circle(var1 + var3 * 0.7F, var2 + var3 * 0.48F, var3 * 0.07F, var4);
         } else if (S.d("Nxh8sJJ4h8gyOVJEX267Wai1qi4=", 1895197326).equals(var0)) {
            roundOutline(var1 + var3 * 0.08F, var2 + var3 * 0.14F, var3 * 0.72F, var3 * 0.72F, var3 * 0.08F, var5, var4, null);
            path(var1, var2, var3, var5 * 1.2F, var4, false, 0.3F, 0.5F, 0.46F, 0.66F, 0.94F, 0.18F);
         } else if (S.d("TEoS+s+K8Kk=", 871048702).equals(var0) || S.d("RFyXqMd25daDYx6AeA8=", 771137000).equals(var0)) {
            path(var1, var2, var3, var5, var4, true, 0.2F, 0.06F, 0.62F, 0.06F, 0.82F, 0.26F, 0.82F, 0.94F, 0.2F, 0.94F);
            path(var1, var2, var3, var5, var4, false, 0.62F, 0.06F, 0.62F, 0.26F, 0.82F, 0.26F);
            if (S.d("E9k348o5oBZ9lkro2og=", 1356307910).equals(var0)) {
               line(var1 + var3 * 0.36F, var2 + var3 * 0.6F, var1 + var3 * 0.66F, var2 + var3 * 0.6F, var5, var4);
               line(var1 + var3 * 0.51F, var2 + var3 * 0.45F, var1 + var3 * 0.51F, var2 + var3 * 0.75F, var5, var4);
            } else {
               line(var1 + var3 * 0.34F, var2 + var3 * 0.5F, var1 + var3 * 0.68F, var2 + var3 * 0.5F, var5, var4);
               line(var1 + var3 * 0.34F, var2 + var3 * 0.68F, var1 + var3 * 0.68F, var2 + var3 * 0.68F, var5, var4);
            }
         } else if (S.d("fZcTS8KHkLESwQ==", -747053051).equals(var0)) {
            ring(var6, var7, var3 * 0.42F, var5, var4);
            line(var1 + var3 * 0.4F, var2 + var3 * 0.32F, var1 + var3 * 0.4F, var2 + var3 * 0.68F, var5 * 1.3F, var4);
            line(var1 + var3 * 0.6F, var2 + var3 * 0.32F, var1 + var3 * 0.6F, var2 + var3 * 0.68F, var5 * 1.3F, var4);
         } else if (S.d("vAdbBhtR", 687206773).equals(var0)) {
            roundOutline(var1 + var3 * 0.08F, var2 + var3 * 0.42F, var3 * 0.84F, var3 * 0.3F, var3 * 0.05F, var5, var4, null);
            line(var1 + var3 * 0.12F, var2 + var3 * 0.72F, var1 + var3 * 0.12F, var2 + var3 * 0.88F, var5, var4);
            line(var1 + var3 * 0.88F, var2 + var3 * 0.72F, var1 + var3 * 0.88F, var2 + var3 * 0.88F, var5, var4);
            roundOutline(var1 + var3 * 0.14F, var2 + var3 * 0.28F, var3 * 0.24F, var3 * 0.14F, var3 * 0.04F, var5, var4, null);
            path(var1, var2, var3, var5, var4, false, 0.56F, 0.1F, 0.62F, 0.22F, 0.56F, 0.3F, 0.64F, 0.38F);
         } else if (S.d("XDtmyhqy8GnN0mbiMiocxA==", -1019554021).equals(var0)) {
            line(var1 + var3 * 0.3F, var2 + var3 * 0.88F, var1 + var3 * 0.72F, var2 + var3 * 0.4F, var5 * 1.2F, var4);
            arc(var1 + var3 * 0.36F, var2 + var3 * 0.78F, var3 * 0.56F, -1.4765485471872026, -0.09424777960769379, var5 * 1.2F, var4);
            line(var1 + var3 * 0.04F, var2 + var3 * 0.5F, var1 + var3 * 0.2F, var2 + var3 * 0.5F, var5, var4);
            line(var1 + var3 * 0.04F, var2 + var3 * 0.66F, var1 + var3 * 0.16F, var2 + var3 * 0.66F, var5, var4);
         } else if (S.d("WKS29egJo1lpa/ygAfk=", 1132225146).equals(var0)) {
            line(var1 + var3 * 0.18F, var2 + var3 * 0.88F, var1 + var3 * 0.64F, var2 + var3 * 0.34F, var5 * 1.2F, var4);
            arc(var1 + var3 * 0.26F, var2 + var3 * 0.74F, var3 * 0.62F, -1.4765485471872026, -0.09424777960769379, var5 * 1.2F, var4);
         } else if (S.d("OPbs8oH+", -415925212).equals(var0)) {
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
         } else if (S.d("0xsQGXBvOnTOjA==", -2046678587).equals(var0)) {
            line(var1 + var3 * 0.1F, var2 + var3 * 0.12F, var1 + var3 * 0.9F, var2 + var3 * 0.12F, var5 * 1.2F, var4);
            line(var6, var2 + var3 * 0.9F, var6, var2 + var3 * 0.3F, var5, var4);
            path(var1, var2, var3, var5, var4, false, 0.32F, 0.48F, 0.5F, 0.3F, 0.68F, 0.48F);
            line(var1 + var3 * 0.3F, var2 + var3 * 0.9F, var1 + var3 * 0.7F, var2 + var3 * 0.9F, var5, var4);
         } else if (S.d("YFl3tVQZc5pMbg4y", -1543376811).equals(var0)) {
            roundOutline(var1 + var3 * 0.28F, var2 + var3 * 0.66F, var3 * 0.44F, var3 * 0.28F, var3 * 0.05F, var5, var4, null);
            line(var1 + var3 * 0.42F, var2 + var3 * 0.66F, var1 + var3 * 0.36F, var2 + var3 * 0.06F, var5, var4);
            line(var1 + var3 * 0.58F, var2 + var3 * 0.66F, var1 + var3 * 0.64F, var2 + var3 * 0.06F, var5, var4);
            line(var6, var2 + var3 * 0.6F, var6, var2 + var3 * 0.14F, var5 * 0.8F, var4);
         } else if (S.d("iPFGBSKDkyyvqQ==", 1579704857).equals(var0)) {
            ring(var6, var7, var3 * 0.42F, var5, var4);
            ring(var6, var7, var3 * 0.22F, var5, var4);
            line(var6, var7, var1 + var3 * 0.82F, var2 + var3 * 0.2F, var5, var4);
            circle(var1 + var3 * 0.66F, var2 + var3 * 0.62F, var3 * 0.07F, var4);
         } else if (S.d("0aGOVK2oUUB3IQ==", 2111274534).equals(var0)) {
            roundOutline(var1 + var3 * 0.06F, var2 + var3 * 0.14F, var3 * 0.88F, var3 * 0.72F, var3 * 0.08F, var5, var4, null);
            line(var1 + var3 * 0.06F, var2 + var3 * 0.38F, var1 + var3 * 0.94F, var2 + var3 * 0.38F, var5, var4);
            line(var1 + var3 * 0.06F, var2 + var3 * 0.62F, var1 + var3 * 0.94F, var2 + var3 * 0.62F, var5, var4);
            line(var1 + var3 * 0.4F, var2 + var3 * 0.14F, var1 + var3 * 0.4F, var2 + var3 * 0.86F, var5, var4);
         } else if (S.d("v4MiQ1UDOIYdmPOw2Wg=", -295333315).equals(var0)) {
            path(var1, var2, var3, var5, var4, true, 0.5F, 0.08F, 0.94F, 0.88F, 0.06F, 0.88F);
            line(var6, var2 + var3 * 0.36F, var6, var2 + var3 * 0.62F, var5 * 1.2F, var4);
            circle(var6, var2 + var3 * 0.75F, var3 * 0.06F, var4);
         } else if (S.d("dYYjCwdsDXD2gQHlvms=", -1192190005).equals(var0)) {
            path(var1, var2, var3, var5 * 1.2F, var4, false, 0.18F, 0.5F, 0.5F, 0.18F, 0.82F, 0.5F);
            path(var1, var2, var3, var5 * 1.2F, var4, false, 0.18F, 0.82F, 0.5F, 0.5F, 0.82F, 0.82F);
         } else if (S.d("XPYuekiz", 1671643440).equals(var0)) {
            path(var1, var2, var3, var5, var4, true, 0.2F, 0.36F, 0.36F, 0.14F, 0.64F, 0.14F, 0.8F, 0.36F, 0.5F, 0.88F);
            line(var1 + var3 * 0.2F, var2 + var3 * 0.36F, var1 + var3 * 0.8F, var2 + var3 * 0.36F, var5, var4);
            path(var1, var2, var3, var5 * 0.8F, var4, false, 0.38F, 0.36F, 0.5F, 0.88F, 0.62F, 0.36F);
         } else if (S.d("NpFCNuglv7E=", 658976277).equals(var0)) {
            path(var1, var2, var3, var5, var4, false, 0.5F, 0.24F, 0.5F, 0.1F, 0.12F, 0.1F, 0.12F, 0.9F, 0.5F, 0.9F, 0.5F, 0.76F);
            line(var1 + var3 * 0.34F, var7, var1 + var3 * 0.92F, var7, var5, var4);
            path(var1, var2, var3, var5, var4, false, 0.74F, 0.32F, 0.92F, 0.5F, 0.74F, 0.68F);
         } else if (S.d("mLs4qqhjh+2+7sJ899w=", -1312444734).equals(var0)) {
            arc(var6, var7, var3 * 0.36F, -1.0995574287564276, 4.5553093477052, var5, var4);
            float var32 = var6 + (float)Math.cos(-1.0995574287564276) * var3 * 0.36F;
            float var43 = var7 + (float)Math.sin(-1.0995574287564276) * var3 * 0.36F;
            line(var32, var43, var32 - var3 * 0.2F, var43 - var3 * 0.02F, var5, var4);
            line(var32, var43, var32 + var3 * 0.02F, var43 + var3 * 0.2F, var5, var4);
         } else if (S.d("Fhk5HlL+mdE=", -1014733307).equals(var0)) {
            path(var1, var2, var3, var5, var4, true, 0.5F, 0.06F, 0.66F, 0.22F, 0.5F, 0.38F, 0.34F, 0.22F);
            line(var6, var2 + var3 * 0.44F, var6, var2 + var3 * 0.72F, var5, var4);
            path(var1, var2, var3, var5, var4, false, 0.38F, 0.6F, 0.5F, 0.72F, 0.62F, 0.6F);
            line(var1 + var3 * 0.08F, var2 + var3 * 0.88F, var1 + var3 * 0.3F, var2 + var3 * 0.88F, var5, var4);
            line(var1 + var3 * 0.7F, var2 + var3 * 0.88F, var1 + var3 * 0.92F, var2 + var3 * 0.88F, var5, var4);
         } else if (S.d("pQUDpobK0W7Mag==", 654873919).equals(var0)) {
            path(var1, var2, var3, var5, var4, true, 0.1F, 0.8F, 0.1F, 0.3F, 0.32F, 0.54F, 0.5F, 0.18F, 0.68F, 0.54F, 0.9F, 0.3F, 0.9F, 0.8F);
         } else if (S.d("3TzLgTC3B8M=", 1148653730).equals(var0)) {
            arc(var6, var7, var3 * 0.42F, 1.0995574287564276, 5.183627878423159, var5, var4);
            arc(var1 + var3 * 0.68F, var2 + var3 * 0.42F, var3 * 0.3F, 1.9477874452256718, 4.1469023027385274, var5, var4);
         } else if (S.d("ZuAGrR1pda+aUWD4", -914928362).equals(var0)) {
            path(var1, var2, var3, var5, var4, true, 0.24F, 0.08F, 0.24F, 0.8F, 0.42F, 0.64F, 0.56F, 0.92F, 0.68F, 0.86F, 0.54F, 0.6F, 0.78F, 0.58F);
         } else if (S.d("dQ9iOWc7PCI=", -1748756527).equals(var0)) {
            roundOutline(var1 + var3 * 0.16F, var2 + var3 * 0.44F, var3 * 0.68F, var3 * 0.48F, var3 * 0.08F, var5, var4, null);
            arc(var6, var2 + var3 * 0.44F, var3 * 0.2F, Math.PI, Math.PI * 2, var5, var4);
            line(var1 + var3 * 0.3F, var2 + var3 * 0.44F, var1 + var3 * 0.3F, var2 + var3 * 0.38F, var5, var4);
            line(var1 + var3 * 0.7F, var2 + var3 * 0.44F, var1 + var3 * 0.7F, var2 + var3 * 0.38F, var5, var4);
            circle(var6, var2 + var3 * 0.66F, var3 * 0.07F, var4);
         } else if (S.d("0Cvc0PFyqNY=", 2094258588).equals(var0)) {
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
         } else if (S.d("zZt9S60tEMHbNQ==", -508558280).equals(var0)) {
            path(var1, var2, var3, var5, var4, false, 0.46F, 0.42F, 0.08F, 0.16F, 0.12F, 0.46F, 0.04F, 0.6F, 0.24F, 0.74F, 0.46F, 0.56F);
            path(var1, var2, var3, var5, var4, false, 0.54F, 0.42F, 0.92F, 0.16F, 0.88F, 0.46F, 0.96F, 0.6F, 0.76F, 0.74F, 0.54F, 0.56F);
         } else if (S.d("fBb5Ij2M4Bk=", 1400299100).equals(var0)) {
            path(var1, var2, var3, var5, var4, false, 0.1F, 0.8F, 0.2F, 0.14F, 0.44F, 0.5F);
            path(var1, var2, var3, var5, var4, false, 0.9F, 0.8F, 0.8F, 0.14F, 0.56F, 0.5F);
            arc(var6, var2 + var3 * 1.1F, var3 * 0.44F, 3.6128315516282616, 5.811946409141117, var5, var4);
         } else if (S.d("pwyrp3WE", -1776643206).equals(var0)) {
            circle(var6, var2 + var3 * 0.66F, var3 * 0.2F, var4);
            circle(var1 + var3 * 0.2F, var2 + var3 * 0.42F, var3 * 0.09F, var4);
            circle(var1 + var3 * 0.38F, var2 + var3 * 0.22F, var3 * 0.09F, var4);
            circle(var1 + var3 * 0.62F, var2 + var3 * 0.22F, var3 * 0.09F, var4);
            circle(var1 + var3 * 0.8F, var2 + var3 * 0.42F, var3 * 0.09F, var4);
         } else if (S.d("3RroJXEzVKo=", -1078178153).equals(var0)) {
            path(var1, var2, var3, var5, var4, false, 0.3F, 0.24F, 0.08F, 0.5F, 0.3F, 0.76F);
            path(var1, var2, var3, var5, var4, false, 0.7F, 0.24F, 0.92F, 0.5F, 0.7F, 0.76F);
            line(var1 + var3 * 0.58F, var2 + var3 * 0.16F, var1 + var3 * 0.42F, var2 + var3 * 0.84F, var5, var4);
         } else if (S.d("9lCQLRB5UXU7rYL7", -1076257970).equals(var0)) {
            roundOutline(var1 + var3 * 0.06F, var2 + var3 * 0.12F, var3 * 0.88F, var3 * 0.76F, var3 * 0.1F, var5, var4, null);
            line(var1 + var3 * 0.06F, var2 + var3 * 0.34F, var1 + var3 * 0.94F, var2 + var3 * 0.34F, var5, var4);
            circle(var1 + var3 * 0.2F, var2 + var3 * 0.23F, var3 * 0.05F, var4);
            circle(var1 + var3 * 0.32F, var2 + var3 * 0.23F, var3 * 0.05F, var4);
            line(var1 + var3 * 0.36F, var2 + var3 * 0.34F, var1 + var3 * 0.36F, var2 + var3 * 0.88F, var5, var4);
         } else if (S.d("QSZJWBj4pAF/yaNIVfk=", -1529977637).equals(var0)) {
            ring(var1 + var3 * 0.36F, var2 + var3 * 0.28F, var3 * 0.16F, var5, var4);
            arc(var1 + var3 * 0.36F, var2 + var3 * 0.92F, var3 * 0.3F, 3.392920065876977, 5.089380098815465, var5, var4);
            line(var1 + var3 * 0.06F, var2 + var3 * 0.92F, var1 + var3 * 0.4F, var2 + var3 * 0.92F, var5, var4);
            ring(var1 + var3 * 0.7F, var2 + var3 * 0.7F, var3 * 0.2F, var5, var4);
            line(var1 + var3 * 0.56F, var2 + var3 * 0.84F, var1 + var3 * 0.84F, var2 + var3 * 0.56F, var5, var4);
         } else if (S.d("CV54Ka2YBVo=", 1024136506).equals(var0)) {
            for (int var34 = 0; var34 < 3; var34++) {
               for (int var45 = 0; var45 < 3; var45++) {
                  roundOutline(
                     var1 + var3 * (0.06F + var34 * 0.31F), var2 + var3 * (0.06F + var45 * 0.31F), var3 * 0.26F, var3 * 0.26F, var3 * 0.05F, var5, var4, null
                  );
               }
            }

            circle(var1 + var3 * 0.5F, var2 + var3 * 0.5F, var3 * 0.06F, var4);
         } else if (S.d("IepFffndYrw=", 1364010718).equals(var0)) {
            path(var1, var2, var3, var5 * 1.4F, var4, false, 0.12F, 0.54F, 0.4F, 0.8F, 0.9F, 0.22F);
         } else if (S.d("M7JcNCEnpvNbGXzg", 1581074428).equals(var0)) {
            line(var1 + var3 * 0.38F, var2 + var3 * 0.1F, var1 + var3 * 0.62F, var2 + var3 * 0.1F, var5 * 1.2F, var4);
            line(var1 + var3 * 0.42F, var2 + var3 * 0.12F, var1 + var3 * 0.44F, var2 + var3 * 0.38F, var5, var4);
            line(var1 + var3 * 0.58F, var2 + var3 * 0.12F, var1 + var3 * 0.56F, var2 + var3 * 0.38F, var5, var4);
            ring(var6, var2 + var3 * 0.62F, var3 * 0.3F, var5, var4);
            line(var1 + var3 * 0.34F, var2 + var3 * 0.66F, var1 + var3 * 0.66F, var2 + var3 * 0.66F, var5, var4);
         } else if (S.d("vlGQC0tyxrIAqw==", 1329986050).equals(var0)) {
            line(var1 + var3 * 0.1F, var2 + var3 * 0.9F, var1 + var3 * 0.9F, var2 + var3 * 0.9F, var5, var4);
            line(var1 + var3 * 0.26F, var2 + var3 * 0.9F, var1 + var3 * 0.26F, var2 + var3 * 0.58F, var5 * 1.7F, var4);
            line(var1 + var3 * 0.5F, var2 + var3 * 0.9F, var1 + var3 * 0.5F, var2 + var3 * 0.34F, var5 * 1.7F, var4);
            line(var1 + var3 * 0.74F, var2 + var3 * 0.9F, var1 + var3 * 0.74F, var2 + var3 * 0.2F, var5 * 1.7F, var4);
         } else if (S.d("bq0uDk+FiWTEdKRV6eV4+s0g", 829546220).equals(var0) || S.d("N2yIdPH2WBw2x8nutmSEb62Gnz4=", -435640541).equals(var0)) {
            path(var1, var2, var3, var5, var4, false, 0.5F, 0.16F, 0.84F, 0.24F, 0.84F, 0.54F, 0.5F, 0.88F, 0.16F, 0.54F, 0.16F, 0.24F, 0.38F, 0.18F);
            circle(var1 + var3 * 0.44F, var2 + var3 * 0.17F, var3 * 0.045F, var4);
         } else if (S.d("GxEji/CXoZHI5Q==", 1461202129).equals(var0)) {
            arc(var6, var2 + var3 * 0.46F, var3 * 0.3F, Math.PI, Math.PI * 2, var5, var4);
            line(var1 + var3 * 0.2F, var2 + var3 * 0.46F, var1 + var3 * 0.2F, var2 + var3 * 0.8F, var5, var4);
            line(var1 + var3 * 0.8F, var2 + var3 * 0.46F, var1 + var3 * 0.8F, var2 + var3 * 0.8F, var5, var4);
            path(var1, var2, var3, var5, var4, false, 0.2F, 0.8F, 0.35F, 0.9F, 0.5F, 0.8F, 0.65F, 0.9F, 0.8F, 0.8F);
            circle(var1 + var3 * 0.4F, var2 + var3 * 0.44F, var3 * 0.045F, var4);
            circle(var1 + var3 * 0.6F, var2 + var3 * 0.44F, var3 * 0.045F, var4);
         } else if (S.d("wkPrjHnoxz8nQA==", -393727829).equals(var0)) {
            path(var1, var2, var3, var5, var4, true, 0.5F, 0.06F, 0.6F, 0.4F, 0.94F, 0.5F, 0.6F, 0.6F, 0.5F, 0.94F, 0.4F, 0.6F, 0.06F, 0.5F, 0.4F, 0.4F);
         } else if (S.d("WBwpXYo3GWI=", 1207641861).equals(var0)) {
            line(var6, var2 + var3 * 0.1F, var6, var2 + var3 * 0.6F, var5 * 1.1F, var4);
            path(var1, var2, var3, var5 * 1.1F, var4, false, 0.32F, 0.42F, 0.5F, 0.62F, 0.68F, 0.42F);
            path(var1, var2, var3, var5, var4, false, 0.16F, 0.7F, 0.16F, 0.88F, 0.84F, 0.88F, 0.84F, 0.7F);
         } else if (S.d("mZaf7dO6LDg=", 1219173371).equals(var0)) {
            path(var1, var2, var3, var5, var4, true, 0.14F, 0.14F, 0.72F, 0.14F, 0.86F, 0.28F, 0.86F, 0.86F, 0.14F, 0.86F);
            roundOutline(var1 + var3 * 0.3F, var2 + var3 * 0.52F, var3 * 0.4F, var3 * 0.3F, var3 * 0.03F, var5, var4, null);
            line(var1 + var3 * 0.3F, var2 + var3 * 0.14F, var1 + var3 * 0.3F, var2 + var3 * 0.34F, var5, var4);
            line(var1 + var3 * 0.62F, var2 + var3 * 0.14F, var1 + var3 * 0.62F, var2 + var3 * 0.34F, var5, var4);
            line(var1 + var3 * 0.3F, var2 + var3 * 0.34F, var1 + var3 * 0.62F, var2 + var3 * 0.34F, var5, var4);
         } else if (S.d("ICbH5cpM9odg/i6P", 305702627).equals(var0) || S.d("JJ4CknPcj27FZgui", 1135859619).equals(var0)) {
            line(var1 + var3 * 0.3F, var2 + var3 * 0.6F, var1 + var3 * 0.72F, var2 + var3 * 0.18F, var5 * 1.3F, var4);
            line(var1 + var3 * 0.72F, var2 + var3 * 0.18F, var1 + var3 * 0.84F, var2 + var3 * 0.3F, var5 * 1.3F, var4);
            path(var1, var2, var3, var5, var4, true, 0.3F, 0.6F, 0.4F, 0.7F, 0.18F, 0.82F);
         } else if (!S.d("3y6EV22MNKLzuWzI", -962231612).equals(var0) && !S.d("w4CFpk0wHtNdoA==", 1779223049).equals(var0)) {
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
         if (S.d("92MijQ77cmunS36PiRVrrjzB", -147917428).equals(var0)) {
            canvas.fill(var36);
         } else {
            canvas.setStroke(stroke(Math.max(1.0F, var3 / 8.0F)));
            canvas.draw(var36);
         }
      }
   }

   public static String categoryIcon(String var0) {
      String var1 = var0.toLowerCase(Locale.ROOT);
      if (var1.contains(S.d("lY/aiLQ827KleG7C/XfwOQ==", 522315046)) || var1.contains(S.d("mrbpcMImZ6n6kbY9afXs9a/d", 636018794))) {
         return S.d("cSIOkEtU4HaQQue2yFv7l0IK", -1866186840);
      } else if (var1.contains(S.d("xMVIjxqRdPRfKs90", 1232092251))) {
         return S.d("cW2wh6QtxnEPz1rY", 1963008257);
      } else if (var1.contains(S.d("9W/FRSMNUua+80hk", 1391881782)) || var1.contains(S.d("BdVygfEkBGlP6pi6", 1044996130))) {
         return S.d("Ktq7u5aVqsSGAla9", 1711052051);
      } else if (var1.contains(S.d("sJ2qMj4YTJrKvrXU", 929385502))) {
         return S.d("5CQO8AJ75neJq12HUGU=", 1831620925);
      } else if (var1.contains(S.d("tIXtrdWyAhDLE6RmTzC5Tw==", 929443724))) {
         return S.d("h8JqP85WdRpet82ZKnL1ClOn", -1007041463);
      } else if (var1.contains(S.d("YmKA7U3ww+Wl9oDD", 1550010241))) {
         return S.d("z0/YGBzI8ia4mv8SnBo=", 1521644084);
      } else {
         return !var1.contains(S.d("4SpVeI35D2PRhp2Q", -83058343)) && !var1.contains(S.d("YtaaHl2NRikuchhF", 157206832))
            ? S.d("j7oGSGe8", 1206710802)
            : S.d("gXPevqUAoIjl+Xg6", -388106276);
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
         {S.d("SiRSvqgOXJiDwg0L4zWltQ==", 1489694604), S.d("gyxqW/KZKGqfdVKP", 463495543)},
         {S.d("OVEJzSYlQgPdxvM3vpP5MvpA", 994757408), S.d("FZvuryhYaza8IacxSnE=", -1986264551)},
         {S.d("hjKpdJkhsf0zaMWK", -266458002), S.d("MMJNiDqlcN44m/A+", -290403599)},
         {S.d("FcuJk1gX1ajWoXwldRh2/Wjm5AY=", -1312783529), S.d("qz2d+IDatU0=", 1859303446)},
         {S.d("qYKygpU3CEzQI3IZx7WW5g==", -1066118), S.d("fkXlfsctJji1MkPN", -1324909705)},
         {S.d("WTTmqf3d3rZUIdlTBIJOTGnN", -1767417168), S.d("tnOpCzMTWfE=", -489659674)},
         {S.d("FaD9lxUHgaWsdMAwnvBBz29iH8efXA==", -205724260), S.d("+++2RXS8p2QxmlZAOh2KRyHA", 747762445)},
         {S.d("Fkd9RR3mSm4hsZDsKnQVXFSAWIVV6g==", -1254173477), S.d("gmq4LxW0tmBfmpRh", -1250155716)},
         {S.d("4mybtOUmqB/hCjmMJo0Vv5nelczudWv1ImM=", 405208218), S.d("1DgMehMQpqXqht1C", 1859980355)},
         {S.d("hVDtbtv6v3SPoJh2", -442576489), S.d("auBTl3g6cqv54g==", -1493513054)},
         {S.d("t2MqtZfc", 429769170), S.d("WSbvWtTVTzVq+Q==", -1780977955)},
         {S.d("kYsz/Nd7Qv1neCuXU6yXG1RH", -1138838392), S.d("VEzzBUzikcMM7rBvcK8BBQ==", 1406358205)},
         {S.d("g8iO6MOjqGwuY3q/rN6hh/AX", -54721499), S.d("rdi0COBF", -527693643)},
         {S.d("1R3cBe1zLaa/cmvby10vmYOXuu55CBff", -614025651), S.d("1u0IzuM5", -879343916)},
         {S.d("su4dvYQPwwFCaMmqzwFwogKtOZI=", -334386893), S.d("mod/3+t4", -432951072)},
         {S.d("KVgwXTUt0MPoLqLGbIqNm+aVXawotg==", 270316242), S.d("b6aNlP6vIegRaw==", -1472124526)},
         {S.d("xE5deLguhX14n7ak3EUXjnNU", -1047947832), S.d("DB2j/kc1OFk=", -2002560752)},
         {S.d("n6PX6IHKGuAXwpeuMY8cM5FXjnnPf4QZTiM=", -899741471), S.d("W81JTk6OLFs=", -1596025589)},
         {S.d("dMbFPtCbakvBGZMf+dapoGE0Kjz4LkejUgTXtl85UwYYXYrI", -1911215723), S.d("jS/2kpKpnOvP/w==", -349146824)},
         {S.d("Y/wGZseR3pAU9SMNbyQrBXEtvznzY+WuyltfLpME07CdfkPr", 22372095), S.d("FRpRjp8SADXRKzQU", -898596100)},
         {S.d("F/uhly903UebNe1mqfD7QEq4U5oUTXTRzkEW3540oHAKq2VgGael+cC5EIA=", 2000175650), S.d("WGGcvZuon/hqCw==", 1660117365)},
         {S.d("3uQBO2IkmKcfibofb+k=", 1766351221), S.d("MDqg+0U1DDRoeQ==", -2025704618)},
         {S.d("17Dyak3zpjB9hv+BDHWc8WoI", 733214979), S.d("gbYld4GmiXgoD+RxK3g=", 334118444)},
         {S.d("DLXQDwITFyE126les62RhFqgWgKV8Zpt5qw=", -768684628), S.d("iBBLveNe3AnU2TQ4gFw=", -896305411)},
         {S.d("n+6bJx7vRKhuix4JUF/uSByzTCjOKB9RY/RmWXk1YDA=", 2102497609), S.d("ST7g4tBK", 1017387631)},
         {S.d("h3Rs1UoFUZC93MHUjqV57vRj3SsAs5ajH9cR/EmCHFk=", -995139906), S.d("Hg5gLZLa16uObA==", 493314764)},
         {S.d("yUeZboKRdwCmMmqZvZNWpQ9obcs=", -1586870213), S.d("kKnHFPXL", 864459940)},
         {S.d("G4lK76ntYUwzl6ketNPqA8mfuVln8w==", 461139784), S.d("sDIgpz3MMMWMhTLDudw=", 1163701980)},
         {S.d("NSfJ7HV3rdhusYffNkoKIHJwz7yqbA==", 1800338758), S.d("oXbP/4vGetg=", -758793880)},
         {S.d("ZTURGll5ecBc4VGt", -1880660859), S.d("GvurFdy3rQw+KY/yKxo=", -1609153018)},
         {S.d("Klh7kHm6vdHQnhjBQFJcuEo4Pbo3t9mVi8j92A==", -294787791), S.d("NTOF8wmcXIA=", -1386104656)},
         {S.d("V726z6vlTBpOzYKFu27/uqbhqB9ZcA==", 2010592920), S.d("KsMWpRsFpGt5ww==", 153012645)},
         {S.d("AzoOVJMhzX/GkJ9s+XK/yWBjNe/OzzE6MCA=", 960740500), S.d("wZROk8+wP1M=", 1981671729)},
         {S.d("W3Ot1MhEqwNZnROCqmUkjEWDfoW62HHHcxlli/0XwrWvuQ==", 1513007656), S.d("cKH6X/uVrLiGetLm", 1301941664)},
         {S.d("iy1nAjqy0RXL+IYc2zGB9g58sfOuew==", -653709942), S.d("Dse72/xOaXc=", -1281055230)},
         {S.d("n892/OGZEcfQZg==", 1784942386), S.d("ZY3q2ZpNAfI=", -456929113)},
         {S.d("T6zr87qb/7c=", 400841893), S.d("jDKLSQYUF8Y=", 1228116606)},
         {S.d("slSw3LbYPQI/Au9VrawDfGMF3QJQdQ==", 1708497177), S.d("vQxq1XZbzomgSQ==", 2120955068)},
         {S.d("0ATeeL5H+rD1VeE9mIUApw==", 661770530), S.d("cfaGlMow7YY=", -1149947794)},
         {S.d("qN+R1XZw", 42116097), S.d("7ro8L1Q9", 1569635316)},
         {S.d("1Jt7hgO2SZtJgJBPttq+uiAejmpMJp8h9uXJRw==", -688444323), S.d("hOdf6BRQc0o=", 198915176)},
         {S.d("yEbT3IlNgfrJr+QpmNHpTA==", 8616798), S.d("ZN8bs03t77ZpKLXp", -852177538)},
         {S.d("3Ix5YcNRuocbdRnKaD89XhwnQKWUAqiJ", -221944697), S.d("htpn+jc7zBPzW7a1Ljjk3mgh", -870368143)},
         {S.d("NofYpFresNRT9gYZYNXh8A==", -1289849401), S.d("+7w1AIGF2NKmfcalZeY=", -187103516)},
         {S.d("2LQYpzxAFXnbSZQE8ic32FpLgaY=", -797477227), S.d("r5loYY06MaLNHBX6", -842674967)},
         {S.d("tH31gAEmag9ghrxxL+N3mToav6s=", 1156741648), S.d("5NoWiHA/s/TMMw==", 411491729)},
         {S.d("Dnb3A1AkvBoTQGWlRPl4UO9htQNgbZDIBafBLw==", -451558533), S.d("HwNb9WNrfSHObtbu", -656820312)},
         {S.d("s/QaYVdfqMPFrL4U3xFqxNIZMHs=", 832323990), S.d("NNDgQzS9RMk=", -616672110)},
         {S.d("o2sXKwF5Zf9E+Ba4f6+1HnesVPLFxipuajm252COFZI=", 234196121), S.d("z1JRgNugr7lEu5ETy0XwPyEU1mo=", -808169117)},
         {S.d("Qyd6w3P0158uBhqAzQPNXZqXM14=", 532474844), S.d("LfpE2ibNr7hswg==", 1623706272)},
         {S.d("M6OqEwByzRTRIrCHpR2lpmIY", -1498463371), S.d("fG3FkXrt+4kPLg==", -418834092)},
         {S.d("Q/RgPlVZ2GLTCQvY", -174213290), S.d("eDyVymWnlpgSrD0pO9S0yASJ", 1793598557)},
         {S.d("9KIuRgjx68N+y8v9brmLUdJ8IrU=", -990011221), S.d("bzCH3EpP2WipVKNx", 1378989850)},
         {S.d("20iF5LOzmg2ruBdmgLsaBTkAabw=", 1242952581), S.d("N0sZjRtjXFw3NZwAdm0euoba", -2060003618)},
         {S.d("8C/PS+88AkXlrPdv3hWpITGM/WA=", 1510127137), S.d("1r6viCjOJtkfZ45TzswGdw==", 1562473181)},
         {S.d("JpOHF5HhsuLC9NITzmQgIAkEVpGKelKF", 538280003), S.d("zPNivzZVUzm4Hw==", -2031380887)},
         {S.d("o7D/hlGW7+q7M+PJ/nqd74fozUo=", 1452241022), S.d("nmi0xoiIwlLz9K7K9aY=", 192252853)},
         {S.d("EID+48ijCsSKriAsg6w/od8cHXlRlDu19t8ECxJ8", -1366856097), S.d("iI3uOlwS", -1424904833)},
         {S.d("gA7TGbqOElPl9PuN", -925025316), S.d("s9+Ks3e22D/93EA3", 2022314060)},
         {S.d("5Rd/zZCD7PX8pQMO6nZqXnVHeGhNwyw3b+Q=", 627414380), S.d("fEwT/udAUpBV8Pd1FA71IBQ6v3hIrA==", 166412316)},
         {S.d("OYEBG2Y7hX9srFFshgcDpQ==", -1259290693), S.d("VMZxjPpdhJPW3MDn/2A=", -1957618239)},
         {S.d("CSt99AmQnAPhgg==", 1427059414), S.d("ubTeJf87E38Lsw==", -1439760580)},
         {S.d("ZDXekDGiCqT2aYqFT+YcuENjCFc=", -791157191), S.d("M1DXBbfX/+lG1PZWZmHAZBwq", -1826314033)},
         {S.d("9dgKI28QID6EmENUL2wbGB2h", -1820203467), S.d("dE2iHDlNeXVW1IHDdLXF5Q==", -1032908639)},
         {S.d("UIkH4YrBL7Nnk9cLXnnznLDpelCneg==", 1919197823), S.d("gLQPjo/lQ9zgQv7YOwoEVYgIT5E=", -645319378)},
         {S.d("YUrUNZoYMPaGWDp/7agoNSF8V1k=", -2060083483), S.d("QkJoNpKt0myUezdxWYcJGkmY", 849358547)},
         {S.d("TYBa0fscObfG2pLDs298G0lc0hyRrCwa", -1339479426), S.d("WC26gbOA66pAwG7ksL8Quy3Q+v13gg==", -1822810312)},
         {S.d("Qax0J/eUji5FdyIqtqzJX1uI", -1303294250), S.d("9cf1Miwxbh2r0PXBKZsGiYZz", 396641640)},
         {S.d("7EggZxAuANperxJEpcmyzb7PkgsuCIoP93Q=", -1030645797), S.d("lpqt0XNmzJZ1pwayg3POcwJFsneosyHV", 943610832)},
         {S.d("awpE2ddX", 1173845664), S.d("van1fyjU", 2133593477)},
         {S.d("6jVHziSDWGLZpQ==", 255992871), S.d("mIckPLVgWUJr6Q==", -1680944513)},
         {S.d("rP1rnC4ZU5dvHjv5QXdV6w==", -1983455527), S.d("5YSTH8aWjRilg2Ja9b4=", 1433890468)},
         {S.d("SRFteV6Hv+hjQItLfkjdQHhZ", 1738568787), S.d("KGhjQX11IxZy/WLhBRA7gQ==", 247838175)},
         {S.d("ZptshV4TtgLgpL8O7hPk+U4vCVM=", -996339030), S.d("GvZDap+OJlDyH09XVgcF2R0S", 1354016663)},
         {S.d("irjStulA5/iRGT5to95p2UCE", 115451746), S.d("AzJhQL5BqOcsYHjtq0ssjQ==", -769622468)},
         {S.d("Tvz9WPCGcpX+B6myvaDNpg==", 242053024), S.d("Jbm2Y2OiIPDJkNeiXJc=", -885357620)},
         {S.d("CDSq9nU9SCdSvD1KWi/12is0M0Pnyo/0Cqw=", -614589344), S.d("SN1viAv3ZnI29YLNQbKaj0IlheL+N1FW", -1466668425)},
         {S.d("oyAcSAz5qjEqgwB+LPrlAg==", 1960369855), S.d("rsM7LK+WjJ3ac3oB/CwWmA==", -1629871919)},
         {S.d("A6aFrmVgECFjwbJGJDBtUvKzttXbuQ==", -309910638), S.d("qiPxN0U5kRtiexAQj6o=", -565204179)},
         {S.d("ny7tG9tZjsPgFNbK8MD30/ve1BuggxqA1ZaugnEr", -765490468), S.d("cVygJKxBgs7xyzNr", 1548290074)},
         {S.d("KouNIcxSc+qEUB2q3v2Ng59Ii/JI5zn/", 65670894), S.d("5pIdyrhhMmptRC8oYbQ=", -1577083879)},
         {S.d("9IbQ/BF1RIb0z2TaBJFRlnvhLaw=", -305715156), S.d("xjmhzathVXvr5A==", -496197374)},
         {S.d("zIoFZeEPvqhf42BiF/CYaENQ", 1785681357), S.d("9GE7shcYgQ4=", -1766412362)},
         {S.d("4UXnOET144xkXmxlm+4RFg==", -1645895401), S.d("f26kRuTs", -564379889)},
         {S.d("UVtTGaMzuZ3VtBBuK8lexwPr", 1790689246), S.d("C2Z1leVhMpk=", -1831669464)},
         {S.d("mRpDJxamS5rmBfzvIWCBNFJ6gJozFvLplflFVV5Z", -1599521710), S.d("JnKZLpMBx4iWHg==", 511660153)},
         {S.d("4bHWGV8OXxIaAwVu9Uo=", 663014238), S.d("OeL67OMgz7M1/w==", 649085020)},
         {S.d("1FI3AxzpU6V0Tx9hdFFfMk3s7rPuxA==", -1070297044), S.d("1nTvctLjkc8=", -1518243603)},
         {S.d("6SAvZk9BJUi9RV9+NrOPuA==", 1007207045), S.d("zB6pWNFlRS4V3g==", -989877139)}
      };
      PICTURES = new HashMap<>();
      MIPMAPPED = new HashSet<>();
      ICONS = new HashMap<>();
   }
}
