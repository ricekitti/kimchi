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
   private static final Map<String, jy> PICTURES;
   private static final Set<jy> MIPMAPPED;
   private static Graphics2D canvas;
   private static final int ICON_PX = 128;
   private static final int ICON_PAD = 16;
   private static final Map<String, int[]> ICONS;

   private Draw() {
   }

   private static void begin() {
      bfl.x();
      bfl.l();
      bfl.c();
      bfl.p();
      bfl.a(770, 771, 1, 0);
      bfl.j(7425);
   }

   private static void end() {
      bfl.j(7424);
      bfl.o();
      bfl.d();
      bfl.k();
      bfl.w();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
   }

   private static void colour(bfd var0, float var1, float var2, int var3) {
      var0.b(var1, var2, 0.0).a((var3 >> 16 & 0xFF) / 255.0F, (var3 >> 8 & 0xFF) / 255.0F, (var3 & 0xFF) / 255.0F, (var3 >>> 24) / 255.0F).d();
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
            bfx var6 = bfx.a();
            bfd var7 = var6.c();
            var7.a(6, bms.f);
            colour(var7, var0 + var2 / 2.0F, var1 + var3 / 2.0F, var5);
            int var8 = outline(PTS, var0, var1, var2, var3, var4);

            for (int var9 = 0; var9 < var8; var9++) {
               colour(var7, PTS[var9 * 2], PTS[var9 * 2 + 1], var5);
            }

            colour(var7, PTS[0], PTS[1], var5);
            var6.b();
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
         bfx var11 = bfx.a();
         bfd var12 = var11.c();
         var12.a(6, bms.f);
         colour(var12, var0 + var2 / 2.0F, var1 + var3 / 2.0F, at(var5, var6, var7, var8, var9, var10, var0 + var2 / 2.0F, var1 + var3 / 2.0F));
         int var13 = outline(PTS, var0, var1, var2, var3, var4);

         for (int var14 = 0; var14 < var13; var14++) {
            colour(var12, PTS[var14 * 2], PTS[var14 * 2 + 1], at(var5, var6, var7, var8, var9, var10, PTS[var14 * 2], PTS[var14 * 2 + 1]));
         }

         colour(var12, PTS[0], PTS[1], at(var5, var6, var7, var8, var9, var10, PTS[0], PTS[1]));
         var11.b();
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
               bfx var8 = bfx.a();
               bfd var9 = var8.c();
               int var10 = outline(PTS, var0, var1, var2, var3, var4);
               int var11 = outline(PTS2, var0 + var5, var1 + var5, var2 - var5 * 2.0F, var3 - var5 * 2.0F, Math.max(0.0F, var4 - var5));
               var9.a(5, bms.f);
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

               var8.b();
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
         bfx var11 = bfx.a();
         bfd var12 = var11.c();

         for (int var13 = 0; var13 < var8.length - 1; var13++) {
            float var14 = var8[var13] * var5;
            float var15 = var8[var13 + 1] * var5;
            int var16 = Math.round(var10 * var9[var13]);
            int var17 = Math.round(var10 * var9[var13 + 1]);
            int var18 = outline(PTS, var0 - var14, var1 - var14, var2 + var14 * 2.0F, var3 + var14 * 2.0F, var4 + var14);
            int var19 = outline(PTS2, var0 - var15, var1 - var15, var2 + var15 * 2.0F, var3 + var15 * 2.0F, var4 + var15);
            var12.a(5, bms.f);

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

            var11.b();
         }

         end();
      }
   }

   public static void textGlow(avn var0, String var1, float var2, float var3, int var4) {
      if (var0 != null && var1 != null && var4 >>> 24 != 0) {
         if (var0 instanceof SmoothFont) {
            ((SmoothFont)var0).drawGlow(var1, var2, var3, var4);
         } else {
            String var5 = stripColours(var1);
            if (!var5.isEmpty()) {
               if (!MinecraftGlow.draw(var0, var5, var2, var3, var4)) {
                  avn var6 = Fonts.get(S.d("EgdtFMlZwF4osw==", -489903343));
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
                              var0.a(var5, var2 + (float)(Math.cos(var17) * var15), var3 + (float)(Math.sin(var17) * var15), var14, false);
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
         bfx var8 = bfx.a();
         bfd var9 = var8.c();
         byte var10 = 28;

         for (int var11 = 0; var11 < var4.length - 1; var11++) {
            float var12 = var4[var11] * var2;
            float var13 = var4[var11 + 1] * var2;
            int var14 = Math.round(var6 * var5[var11]) << 24 | var7;
            int var15 = Math.round(var6 * var5[var11 + 1]) << 24 | var7;
            var9.a(5, bms.f);

            for (int var16 = 0; var16 <= var10; var16++) {
               double var17 = var16 * Math.PI * 2.0 / var10;
               float var19 = (float)Math.cos(var17);
               float var20 = (float)Math.sin(var17);
               colour(var9, var0 + var19 * var12, var1 + var20 * var12, var14);
               colour(var9, var0 + var19 * var13, var1 + var20 * var13, var15);
            }

            var8.b();
         }

         end();
      }
   }

   public static void roundVertical(float var0, float var1, float var2, float var3, float var4, int var5, int var6) {
      if (!GuiRender.tryGradient(var0, var1, var2, var3, var4, var5, var6, false)) {
         if (!(var2 <= 0.0F) && !(var3 <= 0.0F)) {
            begin();
            bfx var7 = bfx.a();
            bfd var8 = var7.c();
            var8.a(6, bms.f);
            colour(var8, var0 + var2 / 2.0F, var1 + var3 / 2.0F, lerp(var5, var6, 0.5F));
            int var9 = outline(PTS, var0, var1, var2, var3, var4);

            for (int var10 = 0; var10 < var9; var10++) {
               colour(var8, PTS[var10 * 2], PTS[var10 * 2 + 1], lerp(var5, var6, (PTS[var10 * 2 + 1] - var1) / var3));
            }

            colour(var8, PTS[0], PTS[1], lerp(var5, var6, (PTS[1] - var1) / var3));
            var7.b();
            end();
         }
      }
   }

   public static void ridge(float[] var0, float[] var1, float var2, int var3, int var4) {
      begin();
      bfx var5 = bfx.a();
      bfd var6 = var5.c();
      var6.a(5, bms.f);

      for (int var7 = 0; var7 < var0.length; var7++) {
         colour(var6, var0[var7], var1[var7], var3);
         colour(var6, var0[var7], var2, var4);
      }

      var5.b();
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
         bfx var7 = bfx.a();
         bfd var8 = var7.c();
         var8.a(4, bms.f);
         colour(var8, var0, var1, var6);
         colour(var8, var2, var3, var6);
         colour(var8, var4, var5, var6);
         var7.b();
         end();
      }
   }

   public static void roundHorizontal(float var0, float var1, float var2, float var3, float var4, int var5, int var6) {
      if (!GuiRender.tryGradient(var0, var1, var2, var3, var4, var5, var6, true)) {
         if (!(var2 <= 0.0F) && !(var3 <= 0.0F)) {
            begin();
            bfx var7 = bfx.a();
            bfd var8 = var7.c();
            var8.a(6, bms.f);
            colour(var8, var0 + var2 / 2.0F, var1 + var3 / 2.0F, lerp(var5, var6, 0.5F));
            int var9 = outline(PTS, var0, var1, var2, var3, var4);

            for (int var10 = 0; var10 < var9; var10++) {
               colour(var8, PTS[var10 * 2], PTS[var10 * 2 + 1], lerp(var5, var6, (PTS[var10 * 2] - var0) / var2));
            }

            colour(var8, PTS[0], PTS[1], lerp(var5, var6, (PTS[0] - var0) / var2));
            var7.b();
            end();
         }
      }
   }

   public static void petal(float var0, float var1, float var2, float var3, float var4, int var5) {
      begin();
      bfx var6 = bfx.a();
      bfd var7 = var6.c();
      var7.a(6, bms.f);
      colour(var7, var0, var1, var5);
      float var8 = (float)Math.cos(var4);
      float var9 = (float)Math.sin(var4);

      for (int var10 = 0; var10 <= 16; var10++) {
         double var11 = var10 * Math.PI * 2.0 / 16.0;
         float var13 = (float)Math.cos(var11) * var2 * (Math.cos(var11) > 0.0 ? 1.0F : 0.8F);
         float var14 = (float)Math.sin(var11) * var3;
         colour(var7, var0 + var13 * var8 - var14 * var9, var1 + var13 * var9 + var14 * var8, var5);
      }

      var6.b();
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
      if (S.d("noGOmFfCn5UoqZk4GV8=", 230897483).equals(var0)) {
         return S.d("K6WiZi9wnZ0=", -1203263781);
      }

      for (String[] var4 : MODULE_ICONS) {
         if (var4[0].equals(var0)) {
            return var4[1];
         }
      }

      return S.d("xJiPsEPo9sA2eA==", 298797854);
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
      if (var1.contains(S.d("ZJMV/s/AWuowSq9S", 370462560))
         || var1.contains(S.d("8L3ZKBAoDXzxqOaK", -1693380141))
         || var1.contains(S.d("NLSBNlDFP6A4hQ==", 1299850283))
         || var1.contains(S.d("k2JJbFPe2r4=", -512066133))
         || var1.contains(S.d("yLBaWJvKUn8u6Q==", -1131504336))) {
         return S.d("H0dNGluyAkLdYEEcYHM=", 1848275149);
      } else if (var1.contains(S.d("xqNi2g/rmwU=", 788703351)) || var1.contains(S.d("xDl3qqJb3eg=", 1917228913))) {
         return S.d("kUbS4ikyUB0=", 596662815);
      } else if (var1.contains(S.d("O03CWZEXAtupj+Rl2IUE/A==", 926400942))
         || var1.contains(S.d("4jzqcXNNIdE1kw==", -1374984562))
         || var1.contains(S.d("K6y9hWwS", 1051233534))) {
         return S.d("FBuSSawS", -1497335862);
      } else if (var1.contains(S.d("5RV2sjB4", -1397469708)) || var1.contains(S.d("qr9wc1jG6/U=", 2110827076))) {
         return S.d("PCpvV6OW", -440277824);
      } else {
         return !var1.contains(S.d("IaDVSlPwePtdGempBXtBYacF", 979618470)) && !var1.contains(S.d("mBK5CBrw8rU=", 393087848))
            ? S.d("S2LQIVTheRCOfwtVl48=", 2129644267)
            : S.d("gG+39ab029MWgQ==", 458857826);
      }
   }

   public static jy picture(String var0) {
      jy var1 = PICTURES.get(var0);
      if (var1 != null) {
         return var1;
      }

      BufferedImage var2 = null;
      InputStream var3 = Draw.class.getResourceAsStream(S.d("mOqMiDMnyHgBsmfEgXwPYBl0UwE29abQGXxYQA==", -1722295792) + var0);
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

      blz var4 = new blz(var2);
      var1 = ave.A()
         .P()
         .a(S.d("Tbh6QFMR5irJXqs7", -193221468) + var0.replaceAll(S.d("hxi3xUZ+GcOUg+1nxw6XTC7T4Yw=", -2017204258), S.d("iw4=", -1512243296)), var4);

      try {
         if (GLContext.getCapabilities().OpenGL30) {
            bfl.i(var4.b());
            GL30.glGenerateMipmap(3553);
            MIPMAPPED.add(var1);
         }
      } catch (Throwable var14) {
      }

      PICTURES.put(var0, var1);
      return var1;
   }

   public static void picture(jy var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, int var10) {
      picture(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, new int[]{var10, var10});
   }

   public static void picture(jy var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, int[] var10) {
      if (!(var3 <= 0.0F) && !(var4 <= 0.0F)) {
         ave.A().P().a(var0);
         bfl.w();
         bfl.l();
         bfl.c();
         bfl.p();
         bfl.a(770, 771, 1, 0);
         GL11.glTexParameteri(3553, 10241, MIPMAPPED.contains(var0) ? 9987 : 9729);
         GL11.glTexParameteri(3553, 10240, 9729);
         GL11.glTexParameteri(3553, 10242, 33071);
         GL11.glTexParameteri(3553, 10243, 33071);
         bfl.j(7425);
         bfx var11 = bfx.a();
         bfd var12 = var11.c();
         var12.a(6, bms.i);
         tinted(var12, var1 + var3 / 2.0F, var2 + var4 / 2.0F, (var6 + var8) / 2.0F, (var7 + var9) / 2.0F, var10, 0.5F);
         int var13 = outline(PTS, var1, var2, var3, var4, var5);

         for (int var14 = 0; var14 <= var13; var14++) {
            float var15 = PTS[var14 % var13 * 2];
            float var16 = PTS[var14 % var13 * 2 + 1];
            float var17 = var6 + (var15 - var1) / var3 * (var8 - var6);
            float var18 = var7 + (var16 - var2) / var4 * (var9 - var7);
            tinted(var12, var15, var16, var17, var18, var10, (var15 - var1) / var3);
         }

         var11.b();
         bfl.j(7424);
         bfl.o();
         bfl.d();
         bfl.k();
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   private static void tinted(bfd var0, float var1, float var2, float var3, float var4, int[] var5, float var6) {
      int var7 = Gradient.at(var5, Math.max(0.0F, Math.min(1.0F, var6)));
      int var8 = var5[0] >>> 24;
      var0.b(var1, var2, 0.0).a(var3, var4).a((var7 >> 16 & 0xFF) / 255.0F, (var7 >> 8 & 0xFF) / 255.0F, (var7 & 0xFF) / 255.0F, var8 / 255.0F).d();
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
         bfx var4 = bfx.a();
         bfd var5 = var4.c();
         var5.a(6, bms.f);
         colour(var5, var0, var1, var3);
         byte var6 = 20;

         for (int var7 = 0; var7 <= var6; var7++) {
            double var8 = var7 * Math.PI * 2.0 / var6;
            colour(var5, var0 + (float)Math.cos(var8) * var2, var1 + (float)Math.sin(var8) * var2, var3);
         }

         var4.b();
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
         bfx var5 = bfx.a();
         bfd var6 = var5.c();
         var6.a(5, bms.f);
         byte var7 = 24;

         for (int var8 = 0; var8 <= var7; var8++) {
            double var9 = var8 * Math.PI * 2.0 / var7;
            colour(var6, var0 + (float)Math.cos(var9) * var2, var1 + (float)Math.sin(var9) * var2, var4);
            colour(var6, var0 + (float)Math.cos(var9) * (var2 - var3), var1 + (float)Math.sin(var9) * (var2 - var3), var4);
         }

         var5.b();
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
            bfx var11 = bfx.a();
            bfd var12 = var11.c();
            var12.a(7, bms.f);
            colour(var12, var0 + var9, var1 + var10, var5);
            colour(var12, var0 - var9, var1 - var10, var5);
            colour(var12, var2 - var9, var3 - var10, var5);
            colour(var12, var2 + var9, var3 + var10, var5);
            var11.b();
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

            bfl.w();
            bfl.l();
            bfl.c();
            bfl.a(770, 771, 1, 0);
            bfl.i(var5[0]);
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
            bfx var15 = bfx.a();
            bfd var16 = var15.c();
            var16.a(7, bms.i);
            var16.b(var7, var10, 0.0).a(0.0, 1.0).a(var12, var13, var14, var11).d();
            var16.b(var9, var10, 0.0).a(1.0, 1.0).a(var12, var13, var14, var11).d();
            var16.b(var9, var8, 0.0).a(1.0, 0.0).a(var12, var13, var14, var11).d();
            var16.b(var7, var8, 0.0).a(0.0, 0.0).a(var12, var13, var14, var11).d();
            var15.b();
            bfl.d();
            bfl.k();
            bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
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

         bfl.w();
         bfl.l();
         bfl.c();
         bfl.j(7425);
         bfl.a(770, 771, 1, 0);
         bfl.i(var6[0]);
         GL11.glTexParameteri(3553, 10241, var6[1] == 1 ? 9987 : 9729);
         GL11.glTexParameteri(3553, 10240, 9729);
         float var7 = var3 * 16.0F / 128.0F;
         float var8 = var1 - var7;
         float var9 = var2 - var7;
         float var10 = var1 + var3 + var7;
         float var11 = var2 + var3 + var7;
         bfx var12 = bfx.a();
         bfd var13 = var12.c();
         var13.a(7, bms.i);
         var13.b(var8, var11, 0.0).a(0.0, 1.0).a((var5 >> 16 & 0xFF) / 255.0F, (var5 >> 8 & 0xFF) / 255.0F, (var5 & 0xFF) / 255.0F, (var5 >>> 24) / 255.0F).d();
         var13.b(var10, var11, 0.0)
            .a(1.0, 1.0)
            .a((var5 >> 16 & 0xFF) / 255.0F, (var5 >> 8 & 0xFF) / 255.0F, (var5 & 0xFF) / 255.0F, (var5 >>> 24) / 255.0F)
            .d();
         var13.b(var10, var9, 0.0).a(1.0, 0.0).a((var4 >> 16 & 0xFF) / 255.0F, (var4 >> 8 & 0xFF) / 255.0F, (var4 & 0xFF) / 255.0F, (var4 >>> 24) / 255.0F).d();
         var13.b(var8, var9, 0.0).a(0.0, 0.0).a((var4 >> 16 & 0xFF) / 255.0F, (var4 >> 8 & 0xFF) / 255.0F, (var4 & 0xFF) / 255.0F, (var4 >>> 24) / 255.0F).d();
         var12.b();
         bfl.j(7424);
         bfl.d();
         bfl.k();
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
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

      blz var4 = new blz(var2);
      byte var5 = 0;

      try {
         if (GLContext.getCapabilities().OpenGL30) {
            bfl.i(var4.b());
            GL30.glGenerateMipmap(3553);
            var5 = 1;
         }
      } catch (Throwable var9) {
      }

      return new int[]{var4.b(), var5};
   }

   private static BasicStroke stroke(float var0) {
      return new BasicStroke(var0, 1, 1);
   }

   private static void paintIcon(String var0, float var1, float var2, float var3, int var4) {
      float var5 = Math.max(1.0F, var3 / 9.0F);
      float var6 = var1 + var3 / 2.0F;
      float var7 = var2 + var3 / 2.0F;
      if (S.d("knXofh76SjH0JCpS", 1171889570).equals(var0)) {
         line(var1 + var3 * 0.15F, var2 + var3 * 0.15F, var1 + var3 * 0.85F, var2 + var3 * 0.85F, var5, var4);
         line(var1 + var3 * 0.85F, var2 + var3 * 0.15F, var1 + var3 * 0.15F, var2 + var3 * 0.85F, var5, var4);
         line(var1 + var3 * 0.55F, var2 + var3 * 0.85F, var1 + var3 * 0.85F, var2 + var3 * 0.55F, var5, var4);
         line(var1 + var3 * 0.45F, var2 + var3 * 0.85F, var1 + var3 * 0.15F, var2 + var3 * 0.55F, var5, var4);
      } else if (S.d("xj4D73d7z+0B8g==", 962901460).equals(var0)) {
         line(var1 + var3 * 0.28F, var2 + var3 * 0.72F, var1 + var3 * 0.84F, var2 + var3 * 0.16F, var5, var4);
         line(var1 + var3 * 0.18F, var2 + var3 * 0.62F, var1 + var3 * 0.4F, var2 + var3 * 0.84F, var5, var4);
         line(var1 + var3 * 0.28F, var2 + var3 * 0.72F, var1 + var3 * 0.15F, var2 + var3 * 0.85F, var5, var4);
         circle(var1 + var3 * 0.15F, var2 + var3 * 0.85F, var3 * 0.06F, var4);
      } else if (S.d("AKm+XjIxm98=", 1823252299).equals(var0)) {
         roundOutline(var1 + var3 * 0.1F, var2 + var3 * 0.16F, var3 * 0.8F, var3 * 0.52F, var3 * 0.14F, var5, var4, null);
         line(var1 + var3 * 0.3F, var2 + var3 * 0.66F, var1 + var3 * 0.22F, var2 + var3 * 0.86F, var5, var4);
         line(var1 + var3 * 0.22F, var2 + var3 * 0.86F, var1 + var3 * 0.46F, var2 + var3 * 0.66F, var5, var4);
         circle(var1 + var3 * 0.34F, var2 + var3 * 0.42F, var3 * 0.055F, var4);
         circle(var1 + var3 * 0.5F, var2 + var3 * 0.42F, var3 * 0.055F, var4);
         circle(var1 + var3 * 0.66F, var2 + var3 * 0.42F, var3 * 0.055F, var4);
      } else if (S.d("Cas2vaMNWWZAlw==", -1723727029).equals(var0)) {
         line(var1 + var3 * 0.5F, var2 + var3 * 0.18F, var1 + var3 * 0.24F, var2 + var3 * 0.54F, var5, var4);
         line(var1 + var3 * 0.5F, var2 + var3 * 0.18F, var1 + var3 * 0.76F, var2 + var3 * 0.54F, var5, var4);
         line(var1 + var3 * 0.24F, var2 + var3 * 0.54F, var1 + var3 * 0.76F, var2 + var3 * 0.54F, var5, var4);
         line(var1 + var3 * 0.24F, var2 + var3 * 0.8F, var1 + var3 * 0.76F, var2 + var3 * 0.8F, var5 * 1.2F, var4);
      } else if (S.d("TOdBghDdco4LmJJx", -311804985).equals(var0)) {
         roundOutline(var1 + var3 * 0.08F, var2 + var3 * 0.12F, var3 * 0.84F, var3 * 0.58F, var3 * 0.08F, var5, var4, null);
         line(var6, var2 + var3 * 0.7F, var6, var2 + var3 * 0.86F, var5, var4);
         line(var1 + var3 * 0.3F, var2 + var3 * 0.88F, var1 + var3 * 0.7F, var2 + var3 * 0.88F, var5, var4);
      } else if (S.d("1YLpvKJ9zeuvKyWtPxQ=", 1747950016).equals(var0)) {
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
      } else if (S.d("CKqA/Mw7atiFd5BGayVZ/3B2", -1946928750).equals(var0)) {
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
      } else if (S.d("bbAddQDm39AG8xm1DIs=", -1286527668).equals(var0)) {
         roundOutline(var1 + var3 * 0.18F, var2 + var3 * 0.08F, var3 * 0.64F, var3 * 0.84F, var3 * 0.08F, var5, var4, null);

         for (int var21 = 0; var21 < 3; var21++) {
            line(var1 + var3 * 0.32F, var2 + var3 * (0.32F + var21 * 0.18F), var1 + var3 * 0.68F, var2 + var3 * (0.32F + var21 * 0.18F), var5, var4);
         }
      } else if (S.d("1RRx/OTR3RPmnLIa", 2066259345).equals(var0)) {
         ring(var6, var2 + var3 * 0.32F, var3 * 0.2F, var5, var4);
         line(var1 + var3 * 0.18F, var2 + var3 * 0.9F, var1 + var3 * 0.3F, var2 + var3 * 0.62F, var5, var4);
         line(var1 + var3 * 0.3F, var2 + var3 * 0.62F, var1 + var3 * 0.7F, var2 + var3 * 0.62F, var5, var4);
         line(var1 + var3 * 0.7F, var2 + var3 * 0.62F, var1 + var3 * 0.82F, var2 + var3 * 0.9F, var5, var4);
      } else if (S.d("sx23xbwDjiUmkacC", -104455415).equals(var0)) {
         ring(var1 + var3 * 0.42F, var2 + var3 * 0.42F, var3 * 0.3F, var5, var4);
         line(var1 + var3 * 0.64F, var2 + var3 * 0.64F, var1 + var3 * 0.9F, var2 + var3 * 0.9F, var5 * 1.2F, var4);
      } else if (S.d("hVNaOxW98vFjiQ==", 1170372322).equals(var0)) {
         line(var1 + var3 * 0.2F, var2 + var3 * 0.2F, var1 + var3 * 0.8F, var2 + var3 * 0.8F, var5 * 1.2F, var4);
         line(var1 + var3 * 0.8F, var2 + var3 * 0.2F, var1 + var3 * 0.2F, var2 + var3 * 0.8F, var5 * 1.2F, var4);
      } else if (S.d("Q0CMhJpqqDUY7ztw+PA=", 1115838681).equals(var0)) {
         line(var1 + var3 * 0.2F, var2 + var3 * 0.38F, var6, var2 + var3 * 0.65F, var5 * 1.2F, var4);
         line(var6, var2 + var3 * 0.65F, var1 + var3 * 0.8F, var2 + var3 * 0.38F, var5 * 1.2F, var4);
      } else if (S.d("51mPiYfC", -2112885815).equals(var0)) {
         line(var1 + var3 * 0.05F, var7, var1 + var3 * 0.5F, var2 + var3 * 0.22F, var5, var4);
         line(var1 + var3 * 0.5F, var2 + var3 * 0.22F, var1 + var3 * 0.95F, var7, var5, var4);
         line(var1 + var3 * 0.05F, var7, var1 + var3 * 0.5F, var2 + var3 * 0.78F, var5, var4);
         line(var1 + var3 * 0.5F, var2 + var3 * 0.78F, var1 + var3 * 0.95F, var7, var5, var4);
         circle(var6, var7, var3 * 0.14F, var4);
      } else if (!S.d("hMD9eiJkQZ+aXw==", 1700834738).equals(var0) && !S.d("9A/CTmGjh12sSFjf5HrL2TeC", -1802864923).equals(var0)) {
         if (S.d("bxA/lf702sdkcg==", 1190676807).equals(var0)) {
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
         } else if (S.d("r2HHi5d549cjwA==", -1481837342).equals(var0)) {
            line(var1 + var3 * 0.1F, var2 + var3 * 0.45F, var1 + var3 * 0.9F, var2 + var3 * 0.12F, var5, var4);
            line(var1 + var3 * 0.9F, var2 + var3 * 0.12F, var1 + var3 * 0.6F, var2 + var3 * 0.9F, var5, var4);
            line(var1 + var3 * 0.6F, var2 + var3 * 0.9F, var1 + var3 * 0.45F, var2 + var3 * 0.55F, var5, var4);
            line(var1 + var3 * 0.45F, var2 + var3 * 0.55F, var1 + var3 * 0.1F, var2 + var3 * 0.45F, var5, var4);
            line(var1 + var3 * 0.45F, var2 + var3 * 0.55F, var1 + var3 * 0.9F, var2 + var3 * 0.12F, var5, var4);
         } else if (S.d("dOhcpps/odY=", 505310515).equals(var0)) {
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
         } else if (S.d("UZ3zfrjlTFE=", -1147421259).equals(var0)) {
            line(var1 + var3 * 0.2F, var2 + var3 * 0.72F, var1 + var3 * 0.8F, var2 + var3 * 0.72F, var5, var4);
            line(var1 + var3 * 0.2F, var2 + var3 * 0.72F, var1 + var3 * 0.28F, var2 + var3 * 0.4F, var5, var4);
            line(var1 + var3 * 0.8F, var2 + var3 * 0.72F, var1 + var3 * 0.72F, var2 + var3 * 0.4F, var5, var4);
            line(var1 + var3 * 0.28F, var2 + var3 * 0.4F, var6, var2 + var3 * 0.14F, var5, var4);
            line(var1 + var3 * 0.72F, var2 + var3 * 0.4F, var6, var2 + var3 * 0.14F, var5, var4);
            circle(var6, var2 + var3 * 0.84F, var3 * 0.08F, var4);
         } else if (S.d("JO8Xiwzhdjtmjw==", -1036493180).equals(var0)) {
            float[] var25 = new float[]{0.04F, 0.3F, 0.4F, 0.55F, 0.66F, 0.96F};
            float[] var38 = new float[]{0.55F, 0.55F, 0.18F, 0.88F, 0.55F, 0.55F};

            for (int var46 = 0; var46 < var25.length - 1; var46++) {
               line(var1 + var3 * var25[var46], var2 + var3 * var38[var46], var1 + var3 * var25[var46 + 1], var2 + var3 * var38[var46 + 1], var5, var4);
            }
         } else if (S.d("ZYBVF1KO23HM2u/7", 476936423).equals(var0)) {
            ring(var6, var7, var3 * 0.38F, var5, var4);
            ring(var6, var7, var3 * 0.16F, var5, var4);
            line(var6, var2, var6, var2 + var3 * 0.18F, var5, var4);
            line(var6, var2 + var3 * 0.82F, var6, var2 + var3, var5, var4);
            line(var1, var7, var1 + var3 * 0.18F, var7, var5, var4);
            line(var1 + var3 * 0.82F, var7, var1 + var3, var7, var5, var4);
         } else if (S.d("8jaA/U2aeIMySdrA", -1780111093).equals(var0)) {
            line(var6, var2 + var3 * 0.06F, var1 + var3 * 0.85F, var2 + var3 * 0.22F, var5, var4);
            line(var1 + var3 * 0.85F, var2 + var3 * 0.22F, var1 + var3 * 0.8F, var2 + var3 * 0.6F, var5, var4);
            line(var1 + var3 * 0.8F, var2 + var3 * 0.6F, var6, var2 + var3 * 0.94F, var5, var4);
            line(var6, var2 + var3 * 0.94F, var1 + var3 * 0.2F, var2 + var3 * 0.6F, var5, var4);
            line(var1 + var3 * 0.2F, var2 + var3 * 0.6F, var1 + var3 * 0.15F, var2 + var3 * 0.22F, var5, var4);
            line(var1 + var3 * 0.15F, var2 + var3 * 0.22F, var6, var2 + var3 * 0.06F, var5, var4);
         } else if (S.d("pk5KUfAwvbUqAA==", 1789520931).equals(var0)) {
            ring(var6, var7, var3 * 0.42F, var5, var4);
            line(var6, var7, var6, var2 + var3 * 0.24F, var5, var4);
            line(var6, var7, var1 + var3 * 0.7F, var2 + var3 * 0.62F, var5, var4);
         } else if (S.d("NHldhkrx", 2006682221).equals(var0)) {
            roundOutline(var1 + var3 * 0.1F, var2 + var3 * 0.3F, var3 * 0.8F, var3 * 0.6F, var3 * 0.06F, var5, var4, null);
            line(var1 + var3 * 0.06F, var2 + var3 * 0.3F, var1 + var3 * 0.2F, var2 + var3 * 0.1F, var5, var4);
            line(var1 + var3 * 0.2F, var2 + var3 * 0.1F, var1 + var3 * 0.8F, var2 + var3 * 0.1F, var5, var4);
            line(var1 + var3 * 0.8F, var2 + var3 * 0.1F, var1 + var3 * 0.94F, var2 + var3 * 0.3F, var5, var4);
            line(var1 + var3 * 0.4F, var2 + var3 * 0.5F, var1 + var3 * 0.6F, var2 + var3 * 0.5F, var5, var4);
         } else if (S.d("NGiZ6KPWUGA=", 2107294078).equals(var0)) {
            for (int var26 = 0; var26 < 3; var26++) {
               float var39 = var2 + var3 * (0.22F + var26 * 0.28F);
               circle(var1 + var3 * 0.14F, var39, var3 * 0.07F, var4);
               line(var1 + var3 * 0.32F, var39, var1 + var3 * 0.92F, var39, var5, var4);
            }
         } else if (S.d("hDovzIfdlfh07NZ9wxE=", 1312744512).equals(var0)) {
            ring(var6, var7, var3 * 0.42F, var5, var4);
            circle(var1 + var3 * 0.32F, var2 + var3 * 0.38F, var3 * 0.08F, var4);
            circle(var1 + var3 * 0.52F, var2 + var3 * 0.26F, var3 * 0.08F, var4);
            circle(var1 + var3 * 0.7F, var2 + var3 * 0.4F, var3 * 0.08F, var4);
            circle(var1 + var3 * 0.4F, var2 + var3 * 0.66F, var3 * 0.1F, var4);
         } else if (S.d("CndRGr+I", 1102969828).equals(var0)) {
            ring(var6, var2 + var3 * 0.38F, var3 * 0.3F, var5, var4);
            circle(var6, var2 + var3 * 0.38F, var3 * 0.1F, var4);
            line(var1 + var3 * 0.24F, var2 + var3 * 0.56F, var6, var2 + var3 * 0.96F, var5, var4);
            line(var1 + var3 * 0.76F, var2 + var3 * 0.56F, var6, var2 + var3 * 0.96F, var5, var4);
         } else if (S.d("18/TqfQraxyq0l04ox0=", 441044089).equals(var0)) {
            for (int var27 = 0; var27 < 3; var27++) {
               float var40 = var2 + var3 * (0.2F + var27 * 0.3F);
               line(var1 + var3 * 0.06F, var40, var1 + var3 * 0.94F, var40, var5, var4);
               circle(var1 + var3 * (var27 == 1 ? 0.66F : 0.32F), var40, var3 * 0.12F, var4);
            }
         } else if (S.d("HmQfz/S3", 736100433).equals(var0)) {
            ring(var1 + var3 * 0.3F, var7, var3 * 0.22F, var5, var4);
            line(var1 + var3 * 0.52F, var7, var1 + var3 * 0.94F, var7, var5, var4);
            line(var1 + var3 * 0.8F, var7, var1 + var3 * 0.8F, var7 + var3 * 0.2F, var5, var4);
         } else if (S.d("L6UJJliK2c/6Aw==", 1497632112).equals(var0)) {
            ring(var6, var7, var3 * 0.42F, var5, var4);
            line(var1 + var3 * 0.3F, var2 + var3 * 0.52F, var1 + var3 * 0.45F, var2 + var3 * 0.66F, var5 * 1.2F, var4);
            line(var1 + var3 * 0.45F, var2 + var3 * 0.66F, var1 + var3 * 0.72F, var2 + var3 * 0.36F, var5 * 1.2F, var4);
         } else if (S.d("32Q5U8vtNTeVKJg+i7M=", 1344372599).equals(var0)) {
            ring(var6, var7, var3 * 0.4F, var5, var4);
            circle(var1 + var3 * 0.4F, var2 + var3 * 0.4F, var3 * 0.1F, var4);
            line(var1 + var3 * 0.2F, var2 + var3 * 0.8F, var1 + var3 * 0.8F, var2 + var3 * 0.2F, var5 * 1.1F, var4);
         } else if (S.d("eikdnQPu0nd8MW0D", 108772349).equals(var0)) {
            line(var1 + var3 * 0.08F, var7, var1 + var3 * 0.92F, var7, var5, var4);
            path(var1, var2, var3, var5, var4, false, 0.28F, 0.3F, 0.08F, 0.5F, 0.28F, 0.7F);
            path(var1, var2, var3, var5, var4, false, 0.72F, 0.3F, 0.92F, 0.5F, 0.72F, 0.7F);
         } else if (S.d("CVihv4vGJ+o=", -1981753408).equals(var0)) {
            line(var1 + var3 * 0.62F, var2 + var3 * 0.06F, var1 + var3 * 0.62F, var2 + var3 * 0.62F, var5, var4);
            arc(var1 + var3 * 0.44F, var2 + var3 * 0.62F, var3 * 0.18F, 0.0, Math.PI, var5, var4);
            path(var1, var2, var3, var5, var4, false, 0.26F, 0.62F, 0.26F, 0.44F, 0.36F, 0.54F);
            circle(var1 + var3 * 0.62F, var2 + var3 * 0.08F, var3 * 0.07F, var4);
         } else if (S.d("6Uij48VALm6V5A0UEMqJ5L+8", 1254359420).equals(var0)) {
            line(var1 + var3 * 0.2F, var2 + var3 * 0.1F, var1 + var3 * 0.8F, var2 + var3 * 0.1F, var5, var4);
            line(var1 + var3 * 0.2F, var2 + var3 * 0.9F, var1 + var3 * 0.8F, var2 + var3 * 0.9F, var5, var4);
            path(var1, var2, var3, var5, var4, false, 0.28F, 0.1F, 0.72F, 0.9F);
            path(var1, var2, var3, var5, var4, false, 0.72F, 0.1F, 0.28F, 0.9F);
            triangle(var6, var2 + var3 * 0.62F, var1 + var3 * 0.36F, var2 + var3 * 0.86F, var1 + var3 * 0.64F, var2 + var3 * 0.86F, var4);
         } else if (S.d("nIshtZVpM7ziE/bc", 688082381).equals(var0)) {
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
         } else if (S.d("oXqpRfeo7tZcDITK", -1381621570).equals(var0)) {
            line(var6, var2 + var3 * 0.06F, var6, var2 + var3 * 0.44F, var5, var4);
            path(var1, var2, var3, var5, var4, false, 0.32F, 0.28F, 0.5F, 0.46F, 0.68F, 0.28F);
            roundOutline(var1 + var3 * 0.22F, var2 + var3 * 0.6F, var3 * 0.56F, var3 * 0.32F, var3 * 0.06F, var5, var4, null);
         } else if (S.d("eNR8YMPPKsSFhMIUxTYjgoKF", 911100387).equals(var0)) {
            roundOutline(var1 + var3 * 0.2F, var2 + var3 * 0.62F, var3 * 0.6F, var3 * 0.2F, var3 * 0.04F, var5, var4, null);
            line(var1 + var3 * 0.24F, var2 + var3 * 0.82F, var1 + var3 * 0.24F, var2 + var3 * 0.92F, var5, var4);
            line(var1 + var3 * 0.76F, var2 + var3 * 0.82F, var1 + var3 * 0.76F, var2 + var3 * 0.92F, var5, var4);
            arc(var6, var2 + var3 * 0.84F, var3 * 0.44F, Math.PI, Math.PI * 2, var5, var4);
            line(var1 + var3 * 0.06F, var2 + var3 * 0.84F, var1 + var3 * 0.94F, var2 + var3 * 0.84F, var5, var4);
         } else if (S.d("2nHIBIIm1tY1BfneGec=", -1852184525).equals(var0)) {
            ring(var6, var7, var3 * 0.13F, var5, var4);
            float var29 = var3 * 0.2F;
            line(var1 + var3 * 0.4F, var2 + var3 * 0.12F, var1 + var3 * 0.6F, var2 + var3 * 0.12F, var29, var4);
            line(var1 + var3 * 0.4F, var2 + var3 * 0.88F, var1 + var3 * 0.6F, var2 + var3 * 0.88F, var29, var4);
            line(var1 + var3 * 0.12F, var2 + var3 * 0.4F, var1 + var3 * 0.12F, var2 + var3 * 0.6F, var29, var4);
            line(var1 + var3 * 0.88F, var2 + var3 * 0.4F, var1 + var3 * 0.88F, var2 + var3 * 0.6F, var29, var4);
         } else if (S.d("t0KluQA+uJ2dxtV4", -119295257).equals(var0)) {
            arc(var6, var7, var3 * 0.42F, -Math.PI / 4, Math.PI * 3.0 / 2.0, var5, var4);
            float var30 = var6 + (float)Math.cos(-Math.PI / 4) * var3 * 0.42F;
            float var41 = var7 + (float)Math.sin(-Math.PI / 4) * var3 * 0.42F;
            line(var30, var41, var30 - var3 * 0.18F, var41 - var3 * 0.04F, var5, var4);
            line(var30, var41, var30 + var3 * 0.04F, var41 + var3 * 0.18F, var5, var4);
            path(var1, var2, var3, var5, var4, true, 0.42F, 0.34F, 0.66F, 0.5F, 0.42F, 0.66F);
         } else if (S.d("WVevspUpQ8MxEw==", -127008569).equals(var0)) {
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
         } else if (S.d("RQIr5h9pKHvl2jg1", -1666378801).equals(var0)) {
            ring(var1 + var3 * 0.42F, var2 + var3 * 0.3F, var3 * 0.17F, var5, var4);
            arc(var1 + var3 * 0.42F, var2 + var3 * 0.92F, var3 * 0.34F, Math.PI, Math.PI * 2, var5, var4);
            circle(var1 + var3 * 0.82F, var2 + var3 * 0.78F, var3 * 0.11F, var4);
         } else if (S.d("iJKVy9YE6CQ=", 1825646672).equals(var0)) {
            path(var1, var2, var3, var5, var4, true, 0.06F, 0.36F, 0.94F, 0.36F, 0.9F, 0.6F, 0.64F, 0.66F, 0.5F, 0.56F, 0.36F, 0.66F, 0.1F, 0.6F);
            circle(var1 + var3 * 0.3F, var2 + var3 * 0.48F, var3 * 0.07F, var4);
            circle(var1 + var3 * 0.7F, var2 + var3 * 0.48F, var3 * 0.07F, var4);
         } else if (S.d("C8asjHlKd7UaF9vt6PSCGBRWp6o=", -1342142787).equals(var0)) {
            roundOutline(var1 + var3 * 0.08F, var2 + var3 * 0.14F, var3 * 0.72F, var3 * 0.72F, var3 * 0.08F, var5, var4, null);
            path(var1, var2, var3, var5 * 1.2F, var4, false, 0.3F, 0.5F, 0.46F, 0.66F, 0.94F, 0.18F);
         } else if (S.d("27bObMeTui0=", 1164916605).equals(var0) || S.d("y18djwzziLIb+jN+Rb8=", 2047867161).equals(var0)) {
            path(var1, var2, var3, var5, var4, true, 0.2F, 0.06F, 0.62F, 0.06F, 0.82F, 0.26F, 0.82F, 0.94F, 0.2F, 0.94F);
            path(var1, var2, var3, var5, var4, false, 0.62F, 0.06F, 0.62F, 0.26F, 0.82F, 0.26F);
            if (S.d("nj+BSdFKQi/eIiAFl/U=", -461363546).equals(var0)) {
               line(var1 + var3 * 0.36F, var2 + var3 * 0.6F, var1 + var3 * 0.66F, var2 + var3 * 0.6F, var5, var4);
               line(var1 + var3 * 0.51F, var2 + var3 * 0.45F, var1 + var3 * 0.51F, var2 + var3 * 0.75F, var5, var4);
            } else {
               line(var1 + var3 * 0.34F, var2 + var3 * 0.5F, var1 + var3 * 0.68F, var2 + var3 * 0.5F, var5, var4);
               line(var1 + var3 * 0.34F, var2 + var3 * 0.68F, var1 + var3 * 0.68F, var2 + var3 * 0.68F, var5, var4);
            }
         } else if (S.d("n20ogj02NerS2A==", -617525663).equals(var0)) {
            ring(var6, var7, var3 * 0.42F, var5, var4);
            line(var1 + var3 * 0.4F, var2 + var3 * 0.32F, var1 + var3 * 0.4F, var2 + var3 * 0.68F, var5 * 1.3F, var4);
            line(var1 + var3 * 0.6F, var2 + var3 * 0.32F, var1 + var3 * 0.6F, var2 + var3 * 0.68F, var5 * 1.3F, var4);
         } else if (S.d("OjPFIplX", 1240263152).equals(var0)) {
            roundOutline(var1 + var3 * 0.08F, var2 + var3 * 0.42F, var3 * 0.84F, var3 * 0.3F, var3 * 0.05F, var5, var4, null);
            line(var1 + var3 * 0.12F, var2 + var3 * 0.72F, var1 + var3 * 0.12F, var2 + var3 * 0.88F, var5, var4);
            line(var1 + var3 * 0.88F, var2 + var3 * 0.72F, var1 + var3 * 0.88F, var2 + var3 * 0.88F, var5, var4);
            roundOutline(var1 + var3 * 0.14F, var2 + var3 * 0.28F, var3 * 0.24F, var3 * 0.14F, var3 * 0.04F, var5, var4, null);
            path(var1, var2, var3, var5, var4, false, 0.56F, 0.1F, 0.62F, 0.22F, 0.56F, 0.3F, 0.64F, 0.38F);
         } else if (S.d("qewW9tAUj7sIKZCF4N7PXQ==", 640467863).equals(var0)) {
            line(var1 + var3 * 0.3F, var2 + var3 * 0.88F, var1 + var3 * 0.72F, var2 + var3 * 0.4F, var5 * 1.2F, var4);
            arc(var1 + var3 * 0.36F, var2 + var3 * 0.78F, var3 * 0.56F, -1.4765485471872026, -0.09424777960769379, var5 * 1.2F, var4);
            line(var1 + var3 * 0.04F, var2 + var3 * 0.5F, var1 + var3 * 0.2F, var2 + var3 * 0.5F, var5, var4);
            line(var1 + var3 * 0.04F, var2 + var3 * 0.66F, var1 + var3 * 0.16F, var2 + var3 * 0.66F, var5, var4);
         } else if (S.d("Q62nbkWY3S4Ugj1raxY=", -2043460455).equals(var0)) {
            line(var1 + var3 * 0.18F, var2 + var3 * 0.88F, var1 + var3 * 0.64F, var2 + var3 * 0.34F, var5 * 1.2F, var4);
            arc(var1 + var3 * 0.26F, var2 + var3 * 0.74F, var3 * 0.62F, -1.4765485471872026, -0.09424777960769379, var5 * 1.2F, var4);
         } else if (S.d("z0H+vFBS", 687983460).equals(var0)) {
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
         } else if (S.d("rxseBezfmLyd4A==", -2094764941).equals(var0)) {
            line(var1 + var3 * 0.1F, var2 + var3 * 0.12F, var1 + var3 * 0.9F, var2 + var3 * 0.12F, var5 * 1.2F, var4);
            line(var6, var2 + var3 * 0.9F, var6, var2 + var3 * 0.3F, var5, var4);
            path(var1, var2, var3, var5, var4, false, 0.32F, 0.48F, 0.5F, 0.3F, 0.68F, 0.48F);
            line(var1 + var3 * 0.3F, var2 + var3 * 0.9F, var1 + var3 * 0.7F, var2 + var3 * 0.9F, var5, var4);
         } else if (S.d("CptgpZmpzV8z9mbI", 1247476589).equals(var0)) {
            roundOutline(var1 + var3 * 0.28F, var2 + var3 * 0.66F, var3 * 0.44F, var3 * 0.28F, var3 * 0.05F, var5, var4, null);
            line(var1 + var3 * 0.42F, var2 + var3 * 0.66F, var1 + var3 * 0.36F, var2 + var3 * 0.06F, var5, var4);
            line(var1 + var3 * 0.58F, var2 + var3 * 0.66F, var1 + var3 * 0.64F, var2 + var3 * 0.06F, var5, var4);
            line(var6, var2 + var3 * 0.6F, var6, var2 + var3 * 0.14F, var5 * 0.8F, var4);
         } else if (S.d("YiEkrYGx96fe7g==", 1147458000).equals(var0)) {
            ring(var6, var7, var3 * 0.42F, var5, var4);
            ring(var6, var7, var3 * 0.22F, var5, var4);
            line(var6, var7, var1 + var3 * 0.82F, var2 + var3 * 0.2F, var5, var4);
            circle(var1 + var3 * 0.66F, var2 + var3 * 0.62F, var3 * 0.07F, var4);
         } else if (S.d("uPhKTe1EUqb1aA==", 1021025656).equals(var0)) {
            roundOutline(var1 + var3 * 0.06F, var2 + var3 * 0.14F, var3 * 0.88F, var3 * 0.72F, var3 * 0.08F, var5, var4, null);
            line(var1 + var3 * 0.06F, var2 + var3 * 0.38F, var1 + var3 * 0.94F, var2 + var3 * 0.38F, var5, var4);
            line(var1 + var3 * 0.06F, var2 + var3 * 0.62F, var1 + var3 * 0.94F, var2 + var3 * 0.62F, var5, var4);
            line(var1 + var3 * 0.4F, var2 + var3 * 0.14F, var1 + var3 * 0.4F, var2 + var3 * 0.86F, var5, var4);
         } else if (S.d("qhMroVeV9Ic6rgoeXAA=", -1049596562).equals(var0)) {
            path(var1, var2, var3, var5, var4, true, 0.5F, 0.08F, 0.94F, 0.88F, 0.06F, 0.88F);
            line(var6, var2 + var3 * 0.36F, var6, var2 + var3 * 0.62F, var5 * 1.2F, var4);
            circle(var6, var2 + var3 * 0.75F, var3 * 0.06F, var4);
         } else if (S.d("DmiiqSoNk1LnRgchRTI=", 192387911).equals(var0)) {
            path(var1, var2, var3, var5 * 1.2F, var4, false, 0.18F, 0.5F, 0.5F, 0.18F, 0.82F, 0.5F);
            path(var1, var2, var3, var5 * 1.2F, var4, false, 0.18F, 0.82F, 0.5F, 0.5F, 0.82F, 0.82F);
         } else if (S.d("YfaVbtfb", 118875432).equals(var0)) {
            path(var1, var2, var3, var5, var4, true, 0.2F, 0.36F, 0.36F, 0.14F, 0.64F, 0.14F, 0.8F, 0.36F, 0.5F, 0.88F);
            line(var1 + var3 * 0.2F, var2 + var3 * 0.36F, var1 + var3 * 0.8F, var2 + var3 * 0.36F, var5, var4);
            path(var1, var2, var3, var5 * 0.8F, var4, false, 0.38F, 0.36F, 0.5F, 0.88F, 0.62F, 0.36F);
         } else if (S.d("OLloj7E40CA=", 737532502).equals(var0)) {
            path(var1, var2, var3, var5, var4, false, 0.5F, 0.24F, 0.5F, 0.1F, 0.12F, 0.1F, 0.12F, 0.9F, 0.5F, 0.9F, 0.5F, 0.76F);
            line(var1 + var3 * 0.34F, var7, var1 + var3 * 0.92F, var7, var5, var4);
            path(var1, var2, var3, var5, var4, false, 0.74F, 0.32F, 0.92F, 0.5F, 0.74F, 0.68F);
         } else if (S.d("wZD1WjbTXOR5c/Nuja8=", 1525905778).equals(var0)) {
            arc(var6, var7, var3 * 0.36F, -1.0995574287564276, 4.5553093477052, var5, var4);
            float var32 = var6 + (float)Math.cos(-1.0995574287564276) * var3 * 0.36F;
            float var43 = var7 + (float)Math.sin(-1.0995574287564276) * var3 * 0.36F;
            line(var32, var43, var32 - var3 * 0.2F, var43 - var3 * 0.02F, var5, var4);
            line(var32, var43, var32 + var3 * 0.02F, var43 + var3 * 0.2F, var5, var4);
         } else if (S.d("21/4lswIjpM=", -375831325).equals(var0)) {
            path(var1, var2, var3, var5, var4, true, 0.5F, 0.06F, 0.66F, 0.22F, 0.5F, 0.38F, 0.34F, 0.22F);
            line(var6, var2 + var3 * 0.44F, var6, var2 + var3 * 0.72F, var5, var4);
            path(var1, var2, var3, var5, var4, false, 0.38F, 0.6F, 0.5F, 0.72F, 0.62F, 0.6F);
            line(var1 + var3 * 0.08F, var2 + var3 * 0.88F, var1 + var3 * 0.3F, var2 + var3 * 0.88F, var5, var4);
            line(var1 + var3 * 0.7F, var2 + var3 * 0.88F, var1 + var3 * 0.92F, var2 + var3 * 0.88F, var5, var4);
         } else if (S.d("9w5mVDr76+/Bmg==", -1268297493).equals(var0)) {
            path(var1, var2, var3, var5, var4, true, 0.1F, 0.8F, 0.1F, 0.3F, 0.32F, 0.54F, 0.5F, 0.18F, 0.68F, 0.54F, 0.9F, 0.3F, 0.9F, 0.8F);
         } else if (S.d("lwbcZB8y5Js=", -909393950).equals(var0)) {
            arc(var6, var7, var3 * 0.42F, 1.0995574287564276, 5.183627878423159, var5, var4);
            arc(var1 + var3 * 0.68F, var2 + var3 * 0.42F, var3 * 0.3F, 1.9477874452256718, 4.1469023027385274, var5, var4);
         } else if (S.d("39S3S6gq4uaV3YWz", -815911795).equals(var0)) {
            path(var1, var2, var3, var5, var4, true, 0.24F, 0.08F, 0.24F, 0.8F, 0.42F, 0.64F, 0.56F, 0.92F, 0.68F, 0.86F, 0.54F, 0.6F, 0.78F, 0.58F);
         } else if (S.d("Q6iCu2s7SLo=", -583747118).equals(var0)) {
            roundOutline(var1 + var3 * 0.16F, var2 + var3 * 0.44F, var3 * 0.68F, var3 * 0.48F, var3 * 0.08F, var5, var4, null);
            arc(var6, var2 + var3 * 0.44F, var3 * 0.2F, Math.PI, Math.PI * 2, var5, var4);
            line(var1 + var3 * 0.3F, var2 + var3 * 0.44F, var1 + var3 * 0.3F, var2 + var3 * 0.38F, var5, var4);
            line(var1 + var3 * 0.7F, var2 + var3 * 0.44F, var1 + var3 * 0.7F, var2 + var3 * 0.38F, var5, var4);
            circle(var6, var2 + var3 * 0.66F, var3 * 0.07F, var4);
         } else if (S.d("FjeP3dD5tZM=", -1437522367).equals(var0)) {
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
         } else if (S.d("4G/o1xYSTVxzbA==", 575267980).equals(var0)) {
            path(var1, var2, var3, var5, var4, false, 0.46F, 0.42F, 0.08F, 0.16F, 0.12F, 0.46F, 0.04F, 0.6F, 0.24F, 0.74F, 0.46F, 0.56F);
            path(var1, var2, var3, var5, var4, false, 0.54F, 0.42F, 0.92F, 0.16F, 0.88F, 0.46F, 0.96F, 0.6F, 0.76F, 0.74F, 0.54F, 0.56F);
         } else if (S.d("deiIhhVdWiA=", -1160338209).equals(var0)) {
            path(var1, var2, var3, var5, var4, false, 0.1F, 0.8F, 0.2F, 0.14F, 0.44F, 0.5F);
            path(var1, var2, var3, var5, var4, false, 0.9F, 0.8F, 0.8F, 0.14F, 0.56F, 0.5F);
            arc(var6, var2 + var3 * 1.1F, var3 * 0.44F, 3.6128315516282616, 5.811946409141117, var5, var4);
         } else if (S.d("LfGYWXmE", -1391879042).equals(var0)) {
            circle(var6, var2 + var3 * 0.66F, var3 * 0.2F, var4);
            circle(var1 + var3 * 0.2F, var2 + var3 * 0.42F, var3 * 0.09F, var4);
            circle(var1 + var3 * 0.38F, var2 + var3 * 0.22F, var3 * 0.09F, var4);
            circle(var1 + var3 * 0.62F, var2 + var3 * 0.22F, var3 * 0.09F, var4);
            circle(var1 + var3 * 0.8F, var2 + var3 * 0.42F, var3 * 0.09F, var4);
         } else if (S.d("vGd2mmOknOE=", 1904901094).equals(var0)) {
            path(var1, var2, var3, var5, var4, false, 0.3F, 0.24F, 0.08F, 0.5F, 0.3F, 0.76F);
            path(var1, var2, var3, var5, var4, false, 0.7F, 0.24F, 0.92F, 0.5F, 0.7F, 0.76F);
            line(var1 + var3 * 0.58F, var2 + var3 * 0.16F, var1 + var3 * 0.42F, var2 + var3 * 0.84F, var5, var4);
         } else if (S.d("5L4C3lYPhUM0wgmB", 687049208).equals(var0)) {
            roundOutline(var1 + var3 * 0.06F, var2 + var3 * 0.12F, var3 * 0.88F, var3 * 0.76F, var3 * 0.1F, var5, var4, null);
            line(var1 + var3 * 0.06F, var2 + var3 * 0.34F, var1 + var3 * 0.94F, var2 + var3 * 0.34F, var5, var4);
            circle(var1 + var3 * 0.2F, var2 + var3 * 0.23F, var3 * 0.05F, var4);
            circle(var1 + var3 * 0.32F, var2 + var3 * 0.23F, var3 * 0.05F, var4);
            line(var1 + var3 * 0.36F, var2 + var3 * 0.34F, var1 + var3 * 0.36F, var2 + var3 * 0.88F, var5, var4);
         } else if (S.d("RJM6Spn2bXgZH7wnV1M=", 1481378413).equals(var0)) {
            ring(var1 + var3 * 0.36F, var2 + var3 * 0.28F, var3 * 0.16F, var5, var4);
            arc(var1 + var3 * 0.36F, var2 + var3 * 0.92F, var3 * 0.3F, 3.392920065876977, 5.089380098815465, var5, var4);
            line(var1 + var3 * 0.06F, var2 + var3 * 0.92F, var1 + var3 * 0.4F, var2 + var3 * 0.92F, var5, var4);
            ring(var1 + var3 * 0.7F, var2 + var3 * 0.7F, var3 * 0.2F, var5, var4);
            line(var1 + var3 * 0.56F, var2 + var3 * 0.84F, var1 + var3 * 0.84F, var2 + var3 * 0.56F, var5, var4);
         } else if (S.d("urcoffzFzak=", -2027176594).equals(var0)) {
            for (int var34 = 0; var34 < 3; var34++) {
               for (int var45 = 0; var45 < 3; var45++) {
                  roundOutline(
                     var1 + var3 * (0.06F + var34 * 0.31F), var2 + var3 * (0.06F + var45 * 0.31F), var3 * 0.26F, var3 * 0.26F, var3 * 0.05F, var5, var4, null
                  );
               }
            }

            circle(var1 + var3 * 0.5F, var2 + var3 * 0.5F, var3 * 0.06F, var4);
         } else if (S.d("U7ycszg5v7I=", 1956277276).equals(var0)) {
            path(var1, var2, var3, var5 * 1.4F, var4, false, 0.12F, 0.54F, 0.4F, 0.8F, 0.9F, 0.22F);
         } else if (S.d("txqbEkeFbcnK7j3c", -1539836448).equals(var0)) {
            line(var1 + var3 * 0.38F, var2 + var3 * 0.1F, var1 + var3 * 0.62F, var2 + var3 * 0.1F, var5 * 1.2F, var4);
            line(var1 + var3 * 0.42F, var2 + var3 * 0.12F, var1 + var3 * 0.44F, var2 + var3 * 0.38F, var5, var4);
            line(var1 + var3 * 0.58F, var2 + var3 * 0.12F, var1 + var3 * 0.56F, var2 + var3 * 0.38F, var5, var4);
            ring(var6, var2 + var3 * 0.62F, var3 * 0.3F, var5, var4);
            line(var1 + var3 * 0.34F, var2 + var3 * 0.66F, var1 + var3 * 0.66F, var2 + var3 * 0.66F, var5, var4);
         } else if (S.d("qGNr4eerggVh+Q==", 215629876).equals(var0)) {
            line(var1 + var3 * 0.1F, var2 + var3 * 0.9F, var1 + var3 * 0.9F, var2 + var3 * 0.9F, var5, var4);
            line(var1 + var3 * 0.26F, var2 + var3 * 0.9F, var1 + var3 * 0.26F, var2 + var3 * 0.58F, var5 * 1.7F, var4);
            line(var1 + var3 * 0.5F, var2 + var3 * 0.9F, var1 + var3 * 0.5F, var2 + var3 * 0.34F, var5 * 1.7F, var4);
            line(var1 + var3 * 0.74F, var2 + var3 * 0.9F, var1 + var3 * 0.74F, var2 + var3 * 0.2F, var5 * 1.7F, var4);
         } else if (S.d("8Rn6GQmHOvE4ymjQvwL/znPO", -2114094904).equals(var0) || S.d("aHok6KrxdG9cJ5udIS4ERQiKv7k=", -2010743325).equals(var0)) {
            path(var1, var2, var3, var5, var4, false, 0.5F, 0.16F, 0.84F, 0.24F, 0.84F, 0.54F, 0.5F, 0.88F, 0.16F, 0.54F, 0.16F, 0.24F, 0.38F, 0.18F);
            circle(var1 + var3 * 0.44F, var2 + var3 * 0.17F, var3 * 0.045F, var4);
         } else if (S.d("wP0GKAESF+AsZA==", -1119226567).equals(var0)) {
            arc(var6, var2 + var3 * 0.46F, var3 * 0.3F, Math.PI, Math.PI * 2, var5, var4);
            line(var1 + var3 * 0.2F, var2 + var3 * 0.46F, var1 + var3 * 0.2F, var2 + var3 * 0.8F, var5, var4);
            line(var1 + var3 * 0.8F, var2 + var3 * 0.46F, var1 + var3 * 0.8F, var2 + var3 * 0.8F, var5, var4);
            path(var1, var2, var3, var5, var4, false, 0.2F, 0.8F, 0.35F, 0.9F, 0.5F, 0.8F, 0.65F, 0.9F, 0.8F, 0.8F);
            circle(var1 + var3 * 0.4F, var2 + var3 * 0.44F, var3 * 0.045F, var4);
            circle(var1 + var3 * 0.6F, var2 + var3 * 0.44F, var3 * 0.045F, var4);
         } else if (S.d("iGEooxrjuYSrbw==", 1670320769).equals(var0)) {
            path(var1, var2, var3, var5, var4, true, 0.5F, 0.06F, 0.6F, 0.4F, 0.94F, 0.5F, 0.6F, 0.6F, 0.5F, 0.94F, 0.4F, 0.6F, 0.06F, 0.5F, 0.4F, 0.4F);
         } else if (S.d("30K0kOp2htw=", -2076973033).equals(var0)) {
            line(var6, var2 + var3 * 0.1F, var6, var2 + var3 * 0.6F, var5 * 1.1F, var4);
            path(var1, var2, var3, var5 * 1.1F, var4, false, 0.32F, 0.42F, 0.5F, 0.62F, 0.68F, 0.42F);
            path(var1, var2, var3, var5, var4, false, 0.16F, 0.7F, 0.16F, 0.88F, 0.84F, 0.88F, 0.84F, 0.7F);
         } else if (S.d("PeUCPz7uxVU=", 1377955176).equals(var0)) {
            path(var1, var2, var3, var5, var4, true, 0.14F, 0.14F, 0.72F, 0.14F, 0.86F, 0.28F, 0.86F, 0.86F, 0.14F, 0.86F);
            roundOutline(var1 + var3 * 0.3F, var2 + var3 * 0.52F, var3 * 0.4F, var3 * 0.3F, var3 * 0.03F, var5, var4, null);
            line(var1 + var3 * 0.3F, var2 + var3 * 0.14F, var1 + var3 * 0.3F, var2 + var3 * 0.34F, var5, var4);
            line(var1 + var3 * 0.62F, var2 + var3 * 0.14F, var1 + var3 * 0.62F, var2 + var3 * 0.34F, var5, var4);
            line(var1 + var3 * 0.3F, var2 + var3 * 0.34F, var1 + var3 * 0.62F, var2 + var3 * 0.34F, var5, var4);
         } else if (S.d("emMrOjnE4Hi61Yho", -850793068).equals(var0) || S.d("5JhiIDtqPZakx1Dy", -199002497).equals(var0)) {
            line(var1 + var3 * 0.3F, var2 + var3 * 0.6F, var1 + var3 * 0.72F, var2 + var3 * 0.18F, var5 * 1.3F, var4);
            line(var1 + var3 * 0.72F, var2 + var3 * 0.18F, var1 + var3 * 0.84F, var2 + var3 * 0.3F, var5 * 1.3F, var4);
            path(var1, var2, var3, var5, var4, true, 0.3F, 0.6F, 0.4F, 0.7F, 0.18F, 0.82F);
         } else if (!S.d("4ohdIEwTTvnkwiJg", -448402354).equals(var0) && !S.d("H80XVH+7dbwbLg==", 264538042).equals(var0)) {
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
         if (S.d("NoxGlbCmfjQBqxtlYovH2TRF", 642577442).equals(var0)) {
            canvas.fill(var36);
         } else {
            canvas.setStroke(stroke(Math.max(1.0F, var3 / 8.0F)));
            canvas.draw(var36);
         }
      }
   }

   public static String categoryIcon(String var0) {
      String var1 = var0.toLowerCase(Locale.ROOT);
      if (var1.contains(S.d("O/i0eykINZwH801OCCe0gQ==", 313860295)) || var1.contains(S.d("r3jzbU5Od/B8JakM8nVX7dmN", 760262417))) {
         return S.d("gp/YIqY1vTjtVUcmX/tTFxwQ", -567061491);
      } else if (var1.contains(S.d("+YY1nuGnH5R8YfHz", -983102013))) {
         return S.d("iLYs6NDkhKFXE2zI", -468515124);
      } else if (var1.contains(S.d("xYbbE0lPdmePMSE1", 1033005793)) || var1.contains(S.d("vdu50pC8gymH1DDW", 497132066))) {
         return S.d("oJHKawZAt/0/Ie9r", -1563536779);
      } else if (var1.contains(S.d("0Alr5MX7UmDuCEqt", -788274712))) {
         return S.d("qDo/UawIz+aGVN6s3Qg=", 144977849);
      } else if (var1.contains(S.d("xZvPCVpk949uoeRTsWTqJg==", -970966959))) {
         return S.d("MTEToaJE7Bc28wDRZlqHZ2lU", -380794813);
      } else if (var1.contains(S.d("WWbsQVH0F+Q5fEzX", 1868689679))) {
         return S.d("cOfdldNhfPACOrKqO0I=", 2115610385);
      } else {
         return !var1.contains(S.d("6gsa/H0poYtKc/mN", 306047576)) && !var1.contains(S.d("1T9nDioq8X/L/xAZ", 716927442))
            ? S.d("ELFatqHO", -749297688)
            : S.d("dOzxwOrXlnEqQ8pE", 1901651078);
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
         {S.d("2py/924QCgR2CWQSUUnZew==", 1547058477), S.d("LMqGULlY66HxudCa", 2143119856)},
         {S.d("TDNxAKY/upt9dNB0YNFkLf+P", 426604746), S.d("XJ/UD1pdej09HYYtrx0=", 1109711319)},
         {S.d("nZkZko/l4R/N1g/d", 1721554569), S.d("2oFoTcghT14byii6", -995723580)},
         {S.d("yKx+NehNMrmtrwj5+A7yudn15uo=", 1554602928), S.d("rH+bftZ3AdI=", 2054352226)},
         {S.d("w0VOSl7h7WAkIz5e0yZ60w==", 1423040681), S.d("y1g3mP1ZSXW85oDV", -447226809)},
         {S.d("NFAYFGtWzd/v/2FqeI8nSruX", -1883390003), S.d("5w3EL7Lwqqc=", 44623249)},
         {S.d("JI86s7pFM9hBRCA8evwJZteIiIUy4A==", -1653447085), S.d("lK62sGg9rDLjBelN5sf6K0ui", 1433657842)},
         {S.d("jpfBf6DL1ZtplWDj1TsluvIPoyUxig==", -1942928873), S.d("cycHp/xNZnGVdxJ1", 867458751)},
         {S.d("mhWeO+/L9NnDyWfYOKyIQbgJdo3GjWp2R5E=", -2103186666), S.d("GpyVpJEDVxs1hZ8Z", -1979007047)},
         {S.d("PRyESjPo5Ro6eNfb", -455866932), S.d("RzQP+WolWMG62g==", 1303854769)},
         {S.d("ioLJBqOD", -464862250), S.d("X9N68U/2Xps+AA==", 1609885239)},
         {S.d("FHYyGh8Vhd38Ei8jKOZGvIcf", 1056909970), S.d("26O2epGHNKW2pqcTpYRmVw==", -1654564375)},
         {S.d("tNs11ObC2ZyfatuX4U+DOLNG", -215026809), S.d("1RqUZh1B", -41085399)},
         {S.d("uCiqzF+kL4+PZWgZJd2V/9qKm2diKc7u", -690814753), S.d("FvswZ3c3", -1313957316)},
         {S.d("AAMSv0uvGUeKKI/eTskEfGwQWFM=", -770994120), S.d("7j7pdEa1", -760218848)},
         {S.d("hgnI0Qu8aqKA91tv6LYAoLoaAZSD3w==", -637951846), S.d("qSbAqH3hjR8HCw==", -347571550)},
         {S.d("n44wV1PuErnnZ4R++EhkdKgi", 918615123), S.d("ogmi+hiEID4=", -1240580750)},
         {S.d("f208khWCJRZSd5Da3MpzIOHnV0eoeWS0p0U=", -995506686), S.d("vHBOMp6CMc8=", 56814668)},
         {S.d("DkqF8UfVjpdnmenE8C7OWVIe+HK+8IV4KhAblmRuCpiMlF5Y", -761118686), S.d("US+Oa+1l/CNcfg==", -835109007)},
         {S.d("H+vVZyY/FJwz6Too6uiEe/lWNza+eXxeGUX09vtss//4TGND", -1845487410), S.d("C/mXAiZ8H+KrGj2v", -1529218820)},
         {S.d("oQR+XzIToMetTOECOLZeFByOfArHImS6/uQk2FUKYqyx13ro7ypjFUsuzAE=", -1587875947), S.d("qOxbWuFg9qLyqg==", 1990326751)},
         {S.d("rIAH0GXt0UcMheOjNxc=", 159596950), S.d("8xEbpXaQGUfeFA==", -1999194480)},
         {S.d("C1/Zo9ggTqFS1iNteSJROM5h", 846301250), S.d("pOuHGFdbmP8E878lzvI=", -666588256)},
         {S.d("lB+2xplOKYrSHQKuZZZdPIFlhtWmVb/yCA8=", 302608753), S.d("oNJzYwRdx3WPE54LsbI=", 1033330654)},
         {S.d("cHwfdstN9ZEbVuOcFOBvnOHyQDC2Tbtqdxj7qwF5KZQ=", -835148884), S.d("1P7warWk", -1573695311)},
         {S.d("tTu9CkDyrscq7pQ+jUK/rY7rN3rE8Rgj0GIQ02w/F5s=", -327401506), S.d("lkPPxGhYl5guSA==", 1801430727)},
         {S.d("rqOFAK1EZ0T2gFkerHCkCwqurCE=", -1135617593), S.d("0oP7vxUL", -1965288359)},
         {S.d("DWOWbX6PZBGJCj6DlGsSV/iTiOCu+Q==", -379452697), S.d("8G9qP/pZ0e86LM4CUBg=", -28077178)},
         {S.d("K9bCtfPq///JoOLeoF/kAAvwBoUWHQ==", 1944735675), S.d("wVHuppd8QcY=", -687328611)},
         {S.d("JYVnPVOGP10mPJMU", 1356989827), S.d("dmgkAiLii3X8Io+KFI4=", -1789885111)},
         {S.d("eFj526ptI4gbo2s2CA9b+sA4EAJY3bhJ0RCoLQ==", -1524044056), S.d("cJ0e8Z+fHAU=", -1839006472)},
         {S.d("i/5qb0Py33pdRLotlHU4X5Zqo6o0qg==", 812335164), S.d("fzuYdBcHa/GKJw==", 1258104834)},
         {S.d("5h0dIFLmE0vvC6jD35RL6fic/8HX8yMANqw=", -1556969430), S.d("RXlANODniX0=", -434112949)},
         {S.d("UY4nBQ6LmC43/O7XHEuAQUqyCUNN5WEChZkpYb16UiyIrg==", -646219759), S.d("JUEQ9H8M99rkVEBo", -930974850)},
         {S.d("pHuOWFY63Y2X7GPaHu7o96f8kjhpLg==", 278161245), S.d("JkIirBvR0/w=", -1202570734)},
         {S.d("ekpzJALv7HGRYA==", 2088691612), S.d("C3smvChdRj4=", 1307379637)},
         {S.d("GZ63xGMmMME=", -551937245), S.d("TfEnR8U2Zp4=", -1728666920)},
         {S.d("pIgt3dKqWaULUgeamwWoSnVLyrkDEg==", 1067374199), S.d("B3IgAZakAoUM2Q==", 1280801380)},
         {S.d("o5lI8G9ACUKceu5e0jQPOA==", -772573980), S.d("m9i0jLW5lr4=", -875207700)},
         {S.d("46Gqsx5Z", -304626980), S.d("6Du+JiXC", 1995663833)},
         {S.d("Vp3YlRbFHGp0lXNHDiPcUVDZo9/cGeV+bJvsAQ==", 418120982), S.d("Y9g0c5rAumQ=", -1082717611)},
         {S.d("qUcuyW42icBekaoohi6iJw==", 890634635), S.d("fsNrle5tByaTHOtz", 185624845)},
         {S.d("VGMvdDRJNq89tag9gV3vXQM7e71yQ435", 770152382), S.d("UcnFagU74ZyNokvow5h0V23T", 1957959938)},
         {S.d("6tZwd1yhXffSGDJIy68dpQ==", -593365008), S.d("GCNj1uazOKum6OoKKfY=", 161290487)},
         {S.d("mA7R3ndlREK0B3xbR6O7/ggy+bE=", 2131457333), S.d("Z+OXphZJGoxSRfXw", -1356483515)},
         {S.d("RsLcNNGv7thLwaEayx8sz28mWkc=", 1175671940), S.d("wgTX0usNcoY+TQ==", 1469055774)},
         {S.d("Tu2ckGmOwMWrUstxhvV/w74LpLJqy6yzV7sRBA==", 1211394863), S.d("IUASdfXkYzPXORIv", 1613828226)},
         {S.d("kUF0KAUXZO69urQC3LXH5OivDiU=", 1821698419), S.d("jOagx31owRI=", 728435056)},
         {S.d("I75NecbH5NGbG2m7du+tcirBkQfPn3O5IC0wYjLh+xY=", 970318329), S.d("78VKvVTKV11oajIAcJ30uOeu/DU=", -1278306269)},
         {S.d("7ky+LNJgLK147qec4UoQXAT0MJM=", -692515458), S.d("8MU589Wpzu980w==", -572162222)},
         {S.d("JR6QW9JYim+JwOrxFIZcy11c", -1705082367), S.d("uP8vw0wCb3PpEQ==", -1027015474)},
         {S.d("MbZW/8C6eslCgoMS", 414754594), S.d("YWU/USEpPbA6N2Hi7LN+NKj3", 2146844664)},
         {S.d("cBNvBIY1rdllphIrKPbYKpThDq8=", -1509741157), S.d("ctuHHHL/kJoLI6iE", -247486502)},
         {S.d("6MN7K/2t4V8jtrQ+H+CHXHxqk/s=", -2047523335), S.d("x+wq/J8Dc2m2mduKxufCLApC", 1916294645)},
         {S.d("/guGEOJnTUYtLYxSfoVm56Dmft0=", 1201230593), S.d("xKAZwhb1HBWAJSJPr93+8w==", -587514370)},
         {S.d("IqwqzxDwzjB58m+RKoi/oyC/HNHi/HWA", 456715873), S.d("IxRVovXkDlOjUQ==", 1715079189)},
         {S.d("EY6NjjfkzZjEHBs69zvI1PslC7E=", 1479924380), S.d("R2uDDtIcpjCkztNUsO4=", -589682101)},
         {S.d("cj5m8ZE1WJSa793zORM9WmekafnBWulW91gTBWMv", -172721317), S.d("cV5wJpg/", -1964023958)},
         {S.d("+xTcdm3Q5sDWmJii", 1658205569), S.d("i/PZ38ooqStAADBp", 210134108)},
         {S.d("oE12xCzZoeScTvz7ModS46JwokuvEXYgaDA=", 1869068980), S.d("CX7MDpDvFHALCVfD3lLxPrH3rIFt7g==", 1467906724)},
         {S.d("oZsm/8VksUGai5TXo7yULw==", 967659581), S.d("WjOz591pxEaV1ISmJ48=", -989534773)},
         {S.d("hg73ygbtSBF9DA==", 917284713), S.d("ciqqszRV5x7G4A==", 875381414)},
         {S.d("TK4tzS9TiH4ME1B63O6o/Z/hXwg=", 1141272021), S.d("t1S8fE69oF1GkgTHSQq8SNKZ", -155024666)},
         {S.d("4u++Pp+LN+HaOAeTBYdtj9jF", 240215623), S.d("bLuE0Q2RZk5oOA3baQeY2A==", -1113762731)},
         {S.d("oBaZ63ew5RLLeXd6KAoqAD2iHKBX7Q==", 1514942215), S.d("C1o6IC2MRxvGrqvxsmDX4w4oy78=", -741795167)},
         {S.d("fBd+nG5Ph9wTijL/2n1FZGmDhQI=", -599594798), S.d("NBNH8KBIr9nAc3YKGjfqAuDI", 872166322)},
         {S.d("1WRqBJv7n8OBZSFO6ZZJG02y9ZtU4Wge", -639481386), S.d("ZxRYJZMV57WG7ZJ84eBjrObh94g6YA==", -2080157233)},
         {S.d("Hp/5QvWrkRu6jVzF+uF3E1UW", -259761561), S.d("fw+eGcob/izlazBCDiLAOBc8", -744809430)},
         {S.d("W0GEkdu8M9wRdP+mtdwokrmfjsQP5Z3P5iY=", -1469795003), S.d("Er+HdP5ks4+mw1RspXZISTOpkhUbXlgd", -1725674100)},
         {S.d("dQJTH8BV", 189643684), S.d("kZxzo4vo", -406650324)},
         {S.d("jF6bpdgdEa/g9g==", 2110213474), S.d("5RZs9i5QOHz2Ig==", -1221844738)},
         {S.d("14eyAXDZ7rHsI1UjU5ce0g==", 1374572551), S.d("7+aAh38HNHxNXzVpQwA=", -925984260)},
         {S.d("GZFsKbR2p18RJ81xEzjoW4MQ", -1694682235), S.d("ygs5xQXtXtRHRGT/w+n1qA==", 1893261884)},
         {S.d("lW6e8lT1XIxl9EvQt5Qx30ZM930=", -1397374507), S.d("hyPIWc2D/ywvdAd9nIUWf0c+", 484276166)},
         {S.d("ILAWaKXTxygnHYOjVjnh+gAD", 796880601), S.d("sRME/KvHrEe5Cia8ukqHZQ==", -404776307)},
         {S.d("3bKV3jui2k5iAjT2zdZL7Q==", -1359929284), S.d("/gY2A9x66VanUVb3k+4=", 1813028086)},
         {S.d("aVjjUBihGo8B5divyAjSFsRFbxrNCYE8N5c=", -8482533), S.d("JXEsoMcraJfEfxhyekH6qE8oUzMpTLdD", 113739221)},
         {S.d("pQC+lgZLetgptDgSt2geAg==", 1261902779), S.d("c37zZcPPIAzr8IzaWjGXLA==", -948828474)},
         {S.d("28nNbz+kiZz1IJX07NktIoyBScPKbA==", 1191404450), S.d("PHUIZxZSuHhjdQunZ64=", -1997187765)},
         {S.d("qAr1g/U9Jb4BYJQH8AUvorg0Jzagy1r4tB6M+nyJ", -200203071), S.d("kWDyOmAxzcZ2Dg9C", 430838296)},
         {S.d("HVs43bxoYeN+Bwj3WAqABaxvAr6R0sUd", -2013339490), S.d("BlE38yeWFBeZULaAoe8=", -736401041)},
         {S.d("nIP/8WbX66lW8oQOhU5IMO6St88=", 163926164), S.d("kAHlOOUJX+/E2A==", 64931973)},
         {S.d("aCMZ/rNXyj8cXnMeoraKgZjr", -1702232924), S.d("UpIY/QDUoMM=", 1881093947)},
         {S.d("V5MKAEJSfjGg0fmjsp8hlQ==", 1675569268), S.d("jtng24dJ", -2078905675)},
         {S.d("wOkdRQSJQTCmM8XmX1IJpLEf", 1805255785), S.d("9ysJKAJH15Q=", -1361884008)},
         {S.d("yvfDtgIy3x8aQWAyp2M0COFoi6nvhtl99td/mPxv", -1907112193), S.d("VcZqPXWlbl3TGQ==", 1079495664)},
         {S.d("tsqvgMkHPK+4qvLQ+CY=", -814312755), S.d("NbHk323/Bb9bmQ==", -2031572973)},
         {S.d("3U7KtHMmdm2LRgyfc6NY7Xs06U/16g==", -922753065), S.d("SN0dPytCSXc=", 880825077)},
         {S.d("a1N/zEXCiX2je3cjMZeoPw==", 1720345371), S.d("UVK5oa8Z+qMvuA==", 1819367376)}
      };
      PICTURES = new HashMap<>();
      MIPMAPPED = new HashSet<>();
      ICONS = new HashMap<>();
   }
}
