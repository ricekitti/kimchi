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
import net.minecraft.unmapped.C_22168528;
import net.minecraft.unmapped.C_23014920;
import net.minecraft.unmapped.C_37925375;
import net.minecraft.unmapped.C_66554568;
import net.minecraft.unmapped.C_90362304;
import net.minecraft.unmapped.C_93396801;
import net.minecraft.unmapped.C_96603444;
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
   private static final Map<String, C_22168528> PICTURES;
   private static final Set<C_22168528> MIPMAPPED;
   private static Graphics2D canvas;
   private static final int ICON_PX = 128;
   private static final int ICON_PAD = 16;
   private static final Map<String, int[]> ICONS;

   private Draw() {
   }

   private static void begin() {
      C_37925375.m_52015173();
      C_37925375.m_94088189();
      C_37925375.m_34926523();
      C_37925375.m_96682108();
      C_37925375.m_55656894(770, 771, 1, 0);
      C_37925375.m_10475227(7425);
   }

   private static void end() {
      C_37925375.m_10475227(7424);
      C_37925375.m_15324905();
      C_37925375.m_65692258();
      C_37925375.m_72824863();
      C_37925375.m_33736929();
      C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
   }

   private static void colour(C_93396801 var0, float var1, float var2, int var3) {
      var0.m_07150154(var1, var2, 0.0)
         .m_01677209((var3 >> 16 & 0xFF) / 255.0F, (var3 >> 8 & 0xFF) / 255.0F, (var3 & 0xFF) / 255.0F, (var3 >>> 24) / 255.0F)
         .m_27858740();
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
            C_96603444 var6 = C_96603444.m_23865043();
            C_93396801 var7 = var6.m_74061400();
            var7.m_90389466(6, C_90362304.f_58409821);
            colour(var7, var0 + var2 / 2.0F, var1 + var3 / 2.0F, var5);
            int var8 = outline(PTS, var0, var1, var2, var3, var4);

            for (int var9 = 0; var9 < var8; var9++) {
               colour(var7, PTS[var9 * 2], PTS[var9 * 2 + 1], var5);
            }

            colour(var7, PTS[0], PTS[1], var5);
            var6.m_70070273();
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
         C_96603444 var11 = C_96603444.m_23865043();
         C_93396801 var12 = var11.m_74061400();
         var12.m_90389466(6, C_90362304.f_58409821);
         colour(var12, var0 + var2 / 2.0F, var1 + var3 / 2.0F, at(var5, var6, var7, var8, var9, var10, var0 + var2 / 2.0F, var1 + var3 / 2.0F));
         int var13 = outline(PTS, var0, var1, var2, var3, var4);

         for (int var14 = 0; var14 < var13; var14++) {
            colour(var12, PTS[var14 * 2], PTS[var14 * 2 + 1], at(var5, var6, var7, var8, var9, var10, PTS[var14 * 2], PTS[var14 * 2 + 1]));
         }

         colour(var12, PTS[0], PTS[1], at(var5, var6, var7, var8, var9, var10, PTS[0], PTS[1]));
         var11.m_70070273();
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
               C_96603444 var8 = C_96603444.m_23865043();
               C_93396801 var9 = var8.m_74061400();
               int var10 = outline(PTS, var0, var1, var2, var3, var4);
               int var11 = outline(PTS2, var0 + var5, var1 + var5, var2 - var5 * 2.0F, var3 - var5 * 2.0F, Math.max(0.0F, var4 - var5));
               var9.m_90389466(5, C_90362304.f_58409821);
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

               var8.m_70070273();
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
         C_96603444 var11 = C_96603444.m_23865043();
         C_93396801 var12 = var11.m_74061400();

         for (int var13 = 0; var13 < var8.length - 1; var13++) {
            float var14 = var8[var13] * var5;
            float var15 = var8[var13 + 1] * var5;
            int var16 = Math.round(var10 * var9[var13]);
            int var17 = Math.round(var10 * var9[var13 + 1]);
            int var18 = outline(PTS, var0 - var14, var1 - var14, var2 + var14 * 2.0F, var3 + var14 * 2.0F, var4 + var14);
            int var19 = outline(PTS2, var0 - var15, var1 - var15, var2 + var15 * 2.0F, var3 + var15 * 2.0F, var4 + var15);
            var12.m_90389466(5, C_90362304.f_58409821);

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

            var11.m_70070273();
         }

         end();
      }
   }

   public static void textGlow(C_23014920 var0, String var1, float var2, float var3, int var4) {
      if (var0 != null && var1 != null && var4 >>> 24 != 0) {
         if (var0 instanceof SmoothFont) {
            ((SmoothFont)var0).drawGlow(var1, var2, var3, var4);
         } else {
            String var5 = stripColours(var1);
            if (!var5.isEmpty()) {
               if (!MinecraftGlow.draw(var0, var5, var2, var3, var4)) {
                  C_23014920 var6 = Fonts.get(S.d("ZBB2cBDKz7Qt/g==", 1702443479));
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
                              var0.m_11445413(var5, var2 + (float)(Math.cos(var17) * var15), var3 + (float)(Math.sin(var17) * var15), var14, false);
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
         C_96603444 var8 = C_96603444.m_23865043();
         C_93396801 var9 = var8.m_74061400();
         byte var10 = 28;

         for (int var11 = 0; var11 < var4.length - 1; var11++) {
            float var12 = var4[var11] * var2;
            float var13 = var4[var11 + 1] * var2;
            int var14 = Math.round(var6 * var5[var11]) << 24 | var7;
            int var15 = Math.round(var6 * var5[var11 + 1]) << 24 | var7;
            var9.m_90389466(5, C_90362304.f_58409821);

            for (int var16 = 0; var16 <= var10; var16++) {
               double var17 = var16 * Math.PI * 2.0 / var10;
               float var19 = (float)Math.cos(var17);
               float var20 = (float)Math.sin(var17);
               colour(var9, var0 + var19 * var12, var1 + var20 * var12, var14);
               colour(var9, var0 + var19 * var13, var1 + var20 * var13, var15);
            }

            var8.m_70070273();
         }

         end();
      }
   }

   public static void roundVertical(float var0, float var1, float var2, float var3, float var4, int var5, int var6) {
      if (!GuiRender.tryGradient(var0, var1, var2, var3, var4, var5, var6, false)) {
         if (!(var2 <= 0.0F) && !(var3 <= 0.0F)) {
            begin();
            C_96603444 var7 = C_96603444.m_23865043();
            C_93396801 var8 = var7.m_74061400();
            var8.m_90389466(6, C_90362304.f_58409821);
            colour(var8, var0 + var2 / 2.0F, var1 + var3 / 2.0F, lerp(var5, var6, 0.5F));
            int var9 = outline(PTS, var0, var1, var2, var3, var4);

            for (int var10 = 0; var10 < var9; var10++) {
               colour(var8, PTS[var10 * 2], PTS[var10 * 2 + 1], lerp(var5, var6, (PTS[var10 * 2 + 1] - var1) / var3));
            }

            colour(var8, PTS[0], PTS[1], lerp(var5, var6, (PTS[1] - var1) / var3));
            var7.m_70070273();
            end();
         }
      }
   }

   public static void ridge(float[] var0, float[] var1, float var2, int var3, int var4) {
      begin();
      C_96603444 var5 = C_96603444.m_23865043();
      C_93396801 var6 = var5.m_74061400();
      var6.m_90389466(5, C_90362304.f_58409821);

      for (int var7 = 0; var7 < var0.length; var7++) {
         colour(var6, var0[var7], var1[var7], var3);
         colour(var6, var0[var7], var2, var4);
      }

      var5.m_70070273();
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
         C_96603444 var7 = C_96603444.m_23865043();
         C_93396801 var8 = var7.m_74061400();
         var8.m_90389466(4, C_90362304.f_58409821);
         colour(var8, var0, var1, var6);
         colour(var8, var2, var3, var6);
         colour(var8, var4, var5, var6);
         var7.m_70070273();
         end();
      }
   }

   public static void roundHorizontal(float var0, float var1, float var2, float var3, float var4, int var5, int var6) {
      if (!GuiRender.tryGradient(var0, var1, var2, var3, var4, var5, var6, true)) {
         if (!(var2 <= 0.0F) && !(var3 <= 0.0F)) {
            begin();
            C_96603444 var7 = C_96603444.m_23865043();
            C_93396801 var8 = var7.m_74061400();
            var8.m_90389466(6, C_90362304.f_58409821);
            colour(var8, var0 + var2 / 2.0F, var1 + var3 / 2.0F, lerp(var5, var6, 0.5F));
            int var9 = outline(PTS, var0, var1, var2, var3, var4);

            for (int var10 = 0; var10 < var9; var10++) {
               colour(var8, PTS[var10 * 2], PTS[var10 * 2 + 1], lerp(var5, var6, (PTS[var10 * 2] - var0) / var2));
            }

            colour(var8, PTS[0], PTS[1], lerp(var5, var6, (PTS[0] - var0) / var2));
            var7.m_70070273();
            end();
         }
      }
   }

   public static void petal(float var0, float var1, float var2, float var3, float var4, int var5) {
      begin();
      C_96603444 var6 = C_96603444.m_23865043();
      C_93396801 var7 = var6.m_74061400();
      var7.m_90389466(6, C_90362304.f_58409821);
      colour(var7, var0, var1, var5);
      float var8 = (float)Math.cos(var4);
      float var9 = (float)Math.sin(var4);

      for (int var10 = 0; var10 <= 16; var10++) {
         double var11 = var10 * Math.PI * 2.0 / 16.0;
         float var13 = (float)Math.cos(var11) * var2 * (Math.cos(var11) > 0.0 ? 1.0F : 0.8F);
         float var14 = (float)Math.sin(var11) * var3;
         colour(var7, var0 + var13 * var8 - var14 * var9, var1 + var13 * var9 + var14 * var8, var5);
      }

      var6.m_70070273();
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
      if (S.d("BA/yBoKTKtlmMHF+Clw=", -1697576099).equals(var0)) {
         return S.d("a2t9mqmqLks=", 1752656282);
      }

      for (String[] var4 : MODULE_ICONS) {
         if (var4[0].equals(var0)) {
            return var4[1];
         }
      }

      return S.d("pvR1hTpDEEW+9A==", 2146954783);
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
      if (var1.contains(S.d("YvnyuiMo27T6SqKO", -2041491119))
         || var1.contains(S.d("p2W6RvMJ7lNxwHTc", -837794295))
         || var1.contains(S.d("XA2nh+Acaa7dRA==", -1539802185))
         || var1.contains(S.d("wAHAyEn19Vs=", 491614415))
         || var1.contains(S.d("QguQ1Enp/l4rlQ==", 699259570))) {
         return S.d("7VQjvCbs4BUuaiZZ1a8=", 2111559424);
      } else if (var1.contains(S.d("6pjrWvUGRzw=", -282408914)) || var1.contains(S.d("WTztcNFiDxs=", -115123369))) {
         return S.d("tkKfnDjMiPY=", 1028066937);
      } else if (var1.contains(S.d("0NGr3yA+BLiV/2T/lz78cg==", -1170454451))
         || var1.contains(S.d("eBp+vKaAHY44/g==", 609346787))
         || var1.contains(S.d("i36DIHSU", 745028863))) {
         return S.d("6iRHCovl", -1233400148);
      } else if (var1.contains(S.d("g/9MzPli", 562602731)) || var1.contains(S.d("hJNPc3gz3/A=", -651932284))) {
         return S.d("hqTVjV1U", -968222698);
      } else {
         return !var1.contains(S.d("XsnYTi2C0HsvqvwbVbaCSQmU", -1778569681)) && !var1.contains(S.d("EacZqwT2VK4=", 628393355))
            ? S.d("OCWPJ/CUEfxY5fxpoAA=", 90267741)
            : S.d("Np+QAyFyNTul9g==", 1638870274);
      }
   }

   public static C_22168528 picture(String var0) {
      C_22168528 var1 = PICTURES.get(var0);
      if (var1 != null) {
         return var1;
      }

      BufferedImage var2 = null;
      InputStream var3 = Draw.class.getResourceAsStream(S.d("Na0Qs6XR6bDozv6RsyZoWSHcRQFrdNKXPnD98Q==", 467310937) + var0);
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

      C_66554568 var4 = new C_66554568(var2);
      var1 = Minecraft.m_20213497()
         .m_65924382()
         .m_87114534(S.d("ksL9tXP9Q3X4O3rQ", -517839981) + var0.replaceAll(S.d("I8WalA9zXalo3eZ6hGS9yeHm++c=", -358036932), S.d("5Z4=", 1294138277)), var4);

      try {
         if (GLContext.getCapabilities().OpenGL30) {
            C_37925375.m_20466433(var4.m_94041999());
            GL30.glGenerateMipmap(3553);
            MIPMAPPED.add(var1);
         }
      } catch (Throwable var14) {
      }

      PICTURES.put(var0, var1);
      return var1;
   }

   public static void picture(
      C_22168528 var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, int var10
   ) {
      picture(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, new int[]{var10, var10});
   }

   public static void picture(
      C_22168528 var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, int[] var10
   ) {
      if (!(var3 <= 0.0F) && !(var4 <= 0.0F)) {
         Minecraft.m_20213497().m_65924382().m_69671809(var0);
         C_37925375.m_33736929();
         C_37925375.m_94088189();
         C_37925375.m_34926523();
         C_37925375.m_96682108();
         C_37925375.m_55656894(770, 771, 1, 0);
         GL11.glTexParameteri(3553, 10241, MIPMAPPED.contains(var0) ? 9987 : 9729);
         GL11.glTexParameteri(3553, 10240, 9729);
         GL11.glTexParameteri(3553, 10242, 33071);
         GL11.glTexParameteri(3553, 10243, 33071);
         C_37925375.m_10475227(7425);
         C_96603444 var11 = C_96603444.m_23865043();
         C_93396801 var12 = var11.m_74061400();
         var12.m_90389466(6, C_90362304.f_70949019);
         tinted(var12, var1 + var3 / 2.0F, var2 + var4 / 2.0F, (var6 + var8) / 2.0F, (var7 + var9) / 2.0F, var10, 0.5F);
         int var13 = outline(PTS, var1, var2, var3, var4, var5);

         for (int var14 = 0; var14 <= var13; var14++) {
            float var15 = PTS[var14 % var13 * 2];
            float var16 = PTS[var14 % var13 * 2 + 1];
            float var17 = var6 + (var15 - var1) / var3 * (var8 - var6);
            float var18 = var7 + (var16 - var2) / var4 * (var9 - var7);
            tinted(var12, var15, var16, var17, var18, var10, (var15 - var1) / var3);
         }

         var11.m_70070273();
         C_37925375.m_10475227(7424);
         C_37925375.m_15324905();
         C_37925375.m_65692258();
         C_37925375.m_72824863();
         C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   private static void tinted(C_93396801 var0, float var1, float var2, float var3, float var4, int[] var5, float var6) {
      int var7 = Gradient.at(var5, Math.max(0.0F, Math.min(1.0F, var6)));
      int var8 = var5[0] >>> 24;
      var0.m_07150154(var1, var2, 0.0)
         .m_37170459(var3, var4)
         .m_01677209((var7 >> 16 & 0xFF) / 255.0F, (var7 >> 8 & 0xFF) / 255.0F, (var7 & 0xFF) / 255.0F, var8 / 255.0F)
         .m_27858740();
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
         C_96603444 var4 = C_96603444.m_23865043();
         C_93396801 var5 = var4.m_74061400();
         var5.m_90389466(6, C_90362304.f_58409821);
         colour(var5, var0, var1, var3);
         byte var6 = 20;

         for (int var7 = 0; var7 <= var6; var7++) {
            double var8 = var7 * Math.PI * 2.0 / var6;
            colour(var5, var0 + (float)Math.cos(var8) * var2, var1 + (float)Math.sin(var8) * var2, var3);
         }

         var4.m_70070273();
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
         C_96603444 var5 = C_96603444.m_23865043();
         C_93396801 var6 = var5.m_74061400();
         var6.m_90389466(5, C_90362304.f_58409821);
         byte var7 = 24;

         for (int var8 = 0; var8 <= var7; var8++) {
            double var9 = var8 * Math.PI * 2.0 / var7;
            colour(var6, var0 + (float)Math.cos(var9) * var2, var1 + (float)Math.sin(var9) * var2, var4);
            colour(var6, var0 + (float)Math.cos(var9) * (var2 - var3), var1 + (float)Math.sin(var9) * (var2 - var3), var4);
         }

         var5.m_70070273();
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
            C_96603444 var11 = C_96603444.m_23865043();
            C_93396801 var12 = var11.m_74061400();
            var12.m_90389466(7, C_90362304.f_58409821);
            colour(var12, var0 + var9, var1 + var10, var5);
            colour(var12, var0 - var9, var1 - var10, var5);
            colour(var12, var2 - var9, var3 - var10, var5);
            colour(var12, var2 + var9, var3 + var10, var5);
            var11.m_70070273();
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

            C_37925375.m_33736929();
            C_37925375.m_94088189();
            C_37925375.m_34926523();
            C_37925375.m_55656894(770, 771, 1, 0);
            C_37925375.m_20466433(var5[0]);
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
            C_96603444 var15 = C_96603444.m_23865043();
            C_93396801 var16 = var15.m_74061400();
            var16.m_90389466(7, C_90362304.f_70949019);
            var16.m_07150154(var7, var10, 0.0).m_37170459(0.0, 1.0).m_01677209(var12, var13, var14, var11).m_27858740();
            var16.m_07150154(var9, var10, 0.0).m_37170459(1.0, 1.0).m_01677209(var12, var13, var14, var11).m_27858740();
            var16.m_07150154(var9, var8, 0.0).m_37170459(1.0, 0.0).m_01677209(var12, var13, var14, var11).m_27858740();
            var16.m_07150154(var7, var8, 0.0).m_37170459(0.0, 0.0).m_01677209(var12, var13, var14, var11).m_27858740();
            var15.m_70070273();
            C_37925375.m_65692258();
            C_37925375.m_72824863();
            C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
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

         C_37925375.m_33736929();
         C_37925375.m_94088189();
         C_37925375.m_34926523();
         C_37925375.m_10475227(7425);
         C_37925375.m_55656894(770, 771, 1, 0);
         C_37925375.m_20466433(var6[0]);
         GL11.glTexParameteri(3553, 10241, var6[1] == 1 ? 9987 : 9729);
         GL11.glTexParameteri(3553, 10240, 9729);
         float var7 = var3 * 16.0F / 128.0F;
         float var8 = var1 - var7;
         float var9 = var2 - var7;
         float var10 = var1 + var3 + var7;
         float var11 = var2 + var3 + var7;
         C_96603444 var12 = C_96603444.m_23865043();
         C_93396801 var13 = var12.m_74061400();
         var13.m_90389466(7, C_90362304.f_70949019);
         var13.m_07150154(var8, var11, 0.0)
            .m_37170459(0.0, 1.0)
            .m_01677209((var5 >> 16 & 0xFF) / 255.0F, (var5 >> 8 & 0xFF) / 255.0F, (var5 & 0xFF) / 255.0F, (var5 >>> 24) / 255.0F)
            .m_27858740();
         var13.m_07150154(var10, var11, 0.0)
            .m_37170459(1.0, 1.0)
            .m_01677209((var5 >> 16 & 0xFF) / 255.0F, (var5 >> 8 & 0xFF) / 255.0F, (var5 & 0xFF) / 255.0F, (var5 >>> 24) / 255.0F)
            .m_27858740();
         var13.m_07150154(var10, var9, 0.0)
            .m_37170459(1.0, 0.0)
            .m_01677209((var4 >> 16 & 0xFF) / 255.0F, (var4 >> 8 & 0xFF) / 255.0F, (var4 & 0xFF) / 255.0F, (var4 >>> 24) / 255.0F)
            .m_27858740();
         var13.m_07150154(var8, var9, 0.0)
            .m_37170459(0.0, 0.0)
            .m_01677209((var4 >> 16 & 0xFF) / 255.0F, (var4 >> 8 & 0xFF) / 255.0F, (var4 & 0xFF) / 255.0F, (var4 >>> 24) / 255.0F)
            .m_27858740();
         var12.m_70070273();
         C_37925375.m_10475227(7424);
         C_37925375.m_65692258();
         C_37925375.m_72824863();
         C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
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

      C_66554568 var4 = new C_66554568(var2);
      byte var5 = 0;

      try {
         if (GLContext.getCapabilities().OpenGL30) {
            C_37925375.m_20466433(var4.m_94041999());
            GL30.glGenerateMipmap(3553);
            var5 = 1;
         }
      } catch (Throwable var9) {
      }

      return new int[]{var4.m_94041999(), var5};
   }

   private static BasicStroke stroke(float var0) {
      return new BasicStroke(var0, 1, 1);
   }

   private static void paintIcon(String var0, float var1, float var2, float var3, int var4) {
      float var5 = Math.max(1.0F, var3 / 9.0F);
      float var6 = var1 + var3 / 2.0F;
      float var7 = var2 + var3 / 2.0F;
      if (S.d("sJhIdr0Q/LmLtmlW", -2066779196).equals(var0)) {
         line(var1 + var3 * 0.15F, var2 + var3 * 0.15F, var1 + var3 * 0.85F, var2 + var3 * 0.85F, var5, var4);
         line(var1 + var3 * 0.85F, var2 + var3 * 0.15F, var1 + var3 * 0.15F, var2 + var3 * 0.85F, var5, var4);
         line(var1 + var3 * 0.55F, var2 + var3 * 0.85F, var1 + var3 * 0.85F, var2 + var3 * 0.55F, var5, var4);
         line(var1 + var3 * 0.45F, var2 + var3 * 0.85F, var1 + var3 * 0.15F, var2 + var3 * 0.55F, var5, var4);
      } else if (S.d("knFCpfi81hkCVw==", -965988246).equals(var0)) {
         line(var1 + var3 * 0.28F, var2 + var3 * 0.72F, var1 + var3 * 0.84F, var2 + var3 * 0.16F, var5, var4);
         line(var1 + var3 * 0.18F, var2 + var3 * 0.62F, var1 + var3 * 0.4F, var2 + var3 * 0.84F, var5, var4);
         line(var1 + var3 * 0.28F, var2 + var3 * 0.72F, var1 + var3 * 0.15F, var2 + var3 * 0.85F, var5, var4);
         circle(var1 + var3 * 0.15F, var2 + var3 * 0.85F, var3 * 0.06F, var4);
      } else if (S.d("kaHuCOrnA58=", 1710263293).equals(var0)) {
         roundOutline(var1 + var3 * 0.1F, var2 + var3 * 0.16F, var3 * 0.8F, var3 * 0.52F, var3 * 0.14F, var5, var4, null);
         line(var1 + var3 * 0.3F, var2 + var3 * 0.66F, var1 + var3 * 0.22F, var2 + var3 * 0.86F, var5, var4);
         line(var1 + var3 * 0.22F, var2 + var3 * 0.86F, var1 + var3 * 0.46F, var2 + var3 * 0.66F, var5, var4);
         circle(var1 + var3 * 0.34F, var2 + var3 * 0.42F, var3 * 0.055F, var4);
         circle(var1 + var3 * 0.5F, var2 + var3 * 0.42F, var3 * 0.055F, var4);
         circle(var1 + var3 * 0.66F, var2 + var3 * 0.42F, var3 * 0.055F, var4);
      } else if (S.d("deNseNl/6oRseQ==", 417278133).equals(var0)) {
         line(var1 + var3 * 0.5F, var2 + var3 * 0.18F, var1 + var3 * 0.24F, var2 + var3 * 0.54F, var5, var4);
         line(var1 + var3 * 0.5F, var2 + var3 * 0.18F, var1 + var3 * 0.76F, var2 + var3 * 0.54F, var5, var4);
         line(var1 + var3 * 0.24F, var2 + var3 * 0.54F, var1 + var3 * 0.76F, var2 + var3 * 0.54F, var5, var4);
         line(var1 + var3 * 0.24F, var2 + var3 * 0.8F, var1 + var3 * 0.76F, var2 + var3 * 0.8F, var5 * 1.2F, var4);
      } else if (S.d("XL3TGUNBKrRZvxS6", 376192868).equals(var0)) {
         roundOutline(var1 + var3 * 0.08F, var2 + var3 * 0.12F, var3 * 0.84F, var3 * 0.58F, var3 * 0.08F, var5, var4, null);
         line(var6, var2 + var3 * 0.7F, var6, var2 + var3 * 0.86F, var5, var4);
         line(var1 + var3 * 0.3F, var2 + var3 * 0.88F, var1 + var3 * 0.7F, var2 + var3 * 0.88F, var5, var4);
      } else if (S.d("5M+po8IKS55OLI43tmk=", 586480370).equals(var0)) {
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
      } else if (S.d("HKgR8lA5x/msqhLZQs14ACkX", -629749720).equals(var0)) {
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
      } else if (S.d("mfXtCBBW8QmHVvTONSc=", 1636659314).equals(var0)) {
         roundOutline(var1 + var3 * 0.18F, var2 + var3 * 0.08F, var3 * 0.64F, var3 * 0.84F, var3 * 0.08F, var5, var4, null);

         for (int var21 = 0; var21 < 3; var21++) {
            line(var1 + var3 * 0.32F, var2 + var3 * (0.32F + var21 * 0.18F), var1 + var3 * 0.68F, var2 + var3 * (0.32F + var21 * 0.18F), var5, var4);
         }
      } else if (S.d("BdXuE6xHjFVFrAkj", 918724826).equals(var0)) {
         ring(var6, var2 + var3 * 0.32F, var3 * 0.2F, var5, var4);
         line(var1 + var3 * 0.18F, var2 + var3 * 0.9F, var1 + var3 * 0.3F, var2 + var3 * 0.62F, var5, var4);
         line(var1 + var3 * 0.3F, var2 + var3 * 0.62F, var1 + var3 * 0.7F, var2 + var3 * 0.62F, var5, var4);
         line(var1 + var3 * 0.7F, var2 + var3 * 0.62F, var1 + var3 * 0.82F, var2 + var3 * 0.9F, var5, var4);
      } else if (S.d("8uf/6AGZg9HFvcKQ", -1782956715).equals(var0)) {
         ring(var1 + var3 * 0.42F, var2 + var3 * 0.42F, var3 * 0.3F, var5, var4);
         line(var1 + var3 * 0.64F, var2 + var3 * 0.64F, var1 + var3 * 0.9F, var2 + var3 * 0.9F, var5 * 1.2F, var4);
      } else if (S.d("XJDdyIeTDjB3ZA==", -2122984910).equals(var0)) {
         line(var1 + var3 * 0.2F, var2 + var3 * 0.2F, var1 + var3 * 0.8F, var2 + var3 * 0.8F, var5 * 1.2F, var4);
         line(var1 + var3 * 0.8F, var2 + var3 * 0.2F, var1 + var3 * 0.2F, var2 + var3 * 0.8F, var5 * 1.2F, var4);
      } else if (S.d("VJv3ztrGRoGHKwgrGI8=", 1023673657).equals(var0)) {
         line(var1 + var3 * 0.2F, var2 + var3 * 0.38F, var6, var2 + var3 * 0.65F, var5 * 1.2F, var4);
         line(var6, var2 + var3 * 0.65F, var1 + var3 * 0.8F, var2 + var3 * 0.38F, var5 * 1.2F, var4);
      } else if (S.d("p2oqIsRq", -1629694710).equals(var0)) {
         line(var1 + var3 * 0.05F, var7, var1 + var3 * 0.5F, var2 + var3 * 0.22F, var5, var4);
         line(var1 + var3 * 0.5F, var2 + var3 * 0.22F, var1 + var3 * 0.95F, var7, var5, var4);
         line(var1 + var3 * 0.05F, var7, var1 + var3 * 0.5F, var2 + var3 * 0.78F, var5, var4);
         line(var1 + var3 * 0.5F, var2 + var3 * 0.78F, var1 + var3 * 0.95F, var7, var5, var4);
         circle(var6, var7, var3 * 0.14F, var4);
      } else if (!S.d("rIFJBPPBV0f9+A==", -1677466364).equals(var0) && !S.d("o9GrxJ76zy2Q8Fc6sH4ecFEq", 1267268815).equals(var0)) {
         if (S.d("2XDSiZ7kI+9ZcQ==", 180251626).equals(var0)) {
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
         } else if (S.d("XdQNoQG4SMwpbA==", 1023301373).equals(var0)) {
            line(var1 + var3 * 0.1F, var2 + var3 * 0.45F, var1 + var3 * 0.9F, var2 + var3 * 0.12F, var5, var4);
            line(var1 + var3 * 0.9F, var2 + var3 * 0.12F, var1 + var3 * 0.6F, var2 + var3 * 0.9F, var5, var4);
            line(var1 + var3 * 0.6F, var2 + var3 * 0.9F, var1 + var3 * 0.45F, var2 + var3 * 0.55F, var5, var4);
            line(var1 + var3 * 0.45F, var2 + var3 * 0.55F, var1 + var3 * 0.1F, var2 + var3 * 0.45F, var5, var4);
            line(var1 + var3 * 0.45F, var2 + var3 * 0.55F, var1 + var3 * 0.9F, var2 + var3 * 0.12F, var5, var4);
         } else if (S.d("YFveCVaU/Gk=", 935690991).equals(var0)) {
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
         } else if (S.d("khN47YimAbU=", 1696845564).equals(var0)) {
            line(var1 + var3 * 0.2F, var2 + var3 * 0.72F, var1 + var3 * 0.8F, var2 + var3 * 0.72F, var5, var4);
            line(var1 + var3 * 0.2F, var2 + var3 * 0.72F, var1 + var3 * 0.28F, var2 + var3 * 0.4F, var5, var4);
            line(var1 + var3 * 0.8F, var2 + var3 * 0.72F, var1 + var3 * 0.72F, var2 + var3 * 0.4F, var5, var4);
            line(var1 + var3 * 0.28F, var2 + var3 * 0.4F, var6, var2 + var3 * 0.14F, var5, var4);
            line(var1 + var3 * 0.72F, var2 + var3 * 0.4F, var6, var2 + var3 * 0.14F, var5, var4);
            circle(var6, var2 + var3 * 0.84F, var3 * 0.08F, var4);
         } else if (S.d("ownudOaUF8rR/g==", -684368739).equals(var0)) {
            float[] var25 = new float[]{0.04F, 0.3F, 0.4F, 0.55F, 0.66F, 0.96F};
            float[] var38 = new float[]{0.55F, 0.55F, 0.18F, 0.88F, 0.55F, 0.55F};

            for (int var46 = 0; var46 < var25.length - 1; var46++) {
               line(var1 + var3 * var25[var46], var2 + var3 * var38[var46], var1 + var3 * var25[var46 + 1], var2 + var3 * var38[var46 + 1], var5, var4);
            }
         } else if (S.d("qUD01AR4/teiNCc/", -298191796).equals(var0)) {
            ring(var6, var7, var3 * 0.38F, var5, var4);
            ring(var6, var7, var3 * 0.16F, var5, var4);
            line(var6, var2, var6, var2 + var3 * 0.18F, var5, var4);
            line(var6, var2 + var3 * 0.82F, var6, var2 + var3, var5, var4);
            line(var1, var7, var1 + var3 * 0.18F, var7, var5, var4);
            line(var1 + var3 * 0.82F, var7, var1 + var3, var7, var5, var4);
         } else if (S.d("UgmfyTDRtoY6vwB1", -792425493).equals(var0)) {
            line(var6, var2 + var3 * 0.06F, var1 + var3 * 0.85F, var2 + var3 * 0.22F, var5, var4);
            line(var1 + var3 * 0.85F, var2 + var3 * 0.22F, var1 + var3 * 0.8F, var2 + var3 * 0.6F, var5, var4);
            line(var1 + var3 * 0.8F, var2 + var3 * 0.6F, var6, var2 + var3 * 0.94F, var5, var4);
            line(var6, var2 + var3 * 0.94F, var1 + var3 * 0.2F, var2 + var3 * 0.6F, var5, var4);
            line(var1 + var3 * 0.2F, var2 + var3 * 0.6F, var1 + var3 * 0.15F, var2 + var3 * 0.22F, var5, var4);
            line(var1 + var3 * 0.15F, var2 + var3 * 0.22F, var6, var2 + var3 * 0.06F, var5, var4);
         } else if (S.d("ZSig8bNSMYU6+w==", 329361971).equals(var0)) {
            ring(var6, var7, var3 * 0.42F, var5, var4);
            line(var6, var7, var6, var2 + var3 * 0.24F, var5, var4);
            line(var6, var7, var1 + var3 * 0.7F, var2 + var3 * 0.62F, var5, var4);
         } else if (S.d("B/Bq8fQV", -761280833).equals(var0)) {
            roundOutline(var1 + var3 * 0.1F, var2 + var3 * 0.3F, var3 * 0.8F, var3 * 0.6F, var3 * 0.06F, var5, var4, null);
            line(var1 + var3 * 0.06F, var2 + var3 * 0.3F, var1 + var3 * 0.2F, var2 + var3 * 0.1F, var5, var4);
            line(var1 + var3 * 0.2F, var2 + var3 * 0.1F, var1 + var3 * 0.8F, var2 + var3 * 0.1F, var5, var4);
            line(var1 + var3 * 0.8F, var2 + var3 * 0.1F, var1 + var3 * 0.94F, var2 + var3 * 0.3F, var5, var4);
            line(var1 + var3 * 0.4F, var2 + var3 * 0.5F, var1 + var3 * 0.6F, var2 + var3 * 0.5F, var5, var4);
         } else if (S.d("CVQyDWaL774=", 889184979).equals(var0)) {
            for (int var26 = 0; var26 < 3; var26++) {
               float var39 = var2 + var3 * (0.22F + var26 * 0.28F);
               circle(var1 + var3 * 0.14F, var39, var3 * 0.07F, var4);
               line(var1 + var3 * 0.32F, var39, var1 + var3 * 0.92F, var39, var5, var4);
            }
         } else if (S.d("7xepj1ujIx1HkBPdkdM=", 382516987).equals(var0)) {
            ring(var6, var7, var3 * 0.42F, var5, var4);
            circle(var1 + var3 * 0.32F, var2 + var3 * 0.38F, var3 * 0.08F, var4);
            circle(var1 + var3 * 0.52F, var2 + var3 * 0.26F, var3 * 0.08F, var4);
            circle(var1 + var3 * 0.7F, var2 + var3 * 0.4F, var3 * 0.08F, var4);
            circle(var1 + var3 * 0.4F, var2 + var3 * 0.66F, var3 * 0.1F, var4);
         } else if (S.d("ZyPHUCl/", -492199562).equals(var0)) {
            ring(var6, var2 + var3 * 0.38F, var3 * 0.3F, var5, var4);
            circle(var6, var2 + var3 * 0.38F, var3 * 0.1F, var4);
            line(var1 + var3 * 0.24F, var2 + var3 * 0.56F, var6, var2 + var3 * 0.96F, var5, var4);
            line(var1 + var3 * 0.76F, var2 + var3 * 0.56F, var6, var2 + var3 * 0.96F, var5, var4);
         } else if (S.d("du4MXBiYt8ZL6QfCUxM=", -1019480830).equals(var0)) {
            for (int var27 = 0; var27 < 3; var27++) {
               float var40 = var2 + var3 * (0.2F + var27 * 0.3F);
               line(var1 + var3 * 0.06F, var40, var1 + var3 * 0.94F, var40, var5, var4);
               circle(var1 + var3 * (var27 == 1 ? 0.66F : 0.32F), var40, var3 * 0.12F, var4);
            }
         } else if (S.d("3D5DLxSq", 1898192460).equals(var0)) {
            ring(var1 + var3 * 0.3F, var7, var3 * 0.22F, var5, var4);
            line(var1 + var3 * 0.52F, var7, var1 + var3 * 0.94F, var7, var5, var4);
            line(var1 + var3 * 0.8F, var7, var1 + var3 * 0.8F, var7 + var3 * 0.2F, var5, var4);
         } else if (S.d("dF9eevOSqcC78g==", -1103291925).equals(var0)) {
            ring(var6, var7, var3 * 0.42F, var5, var4);
            line(var1 + var3 * 0.3F, var2 + var3 * 0.52F, var1 + var3 * 0.45F, var2 + var3 * 0.66F, var5 * 1.2F, var4);
            line(var1 + var3 * 0.45F, var2 + var3 * 0.66F, var1 + var3 * 0.72F, var2 + var3 * 0.36F, var5 * 1.2F, var4);
         } else if (S.d("GRnlhT2D3DMf7ftyDC0=", 412399672).equals(var0)) {
            ring(var6, var7, var3 * 0.4F, var5, var4);
            circle(var1 + var3 * 0.4F, var2 + var3 * 0.4F, var3 * 0.1F, var4);
            line(var1 + var3 * 0.2F, var2 + var3 * 0.8F, var1 + var3 * 0.8F, var2 + var3 * 0.2F, var5 * 1.1F, var4);
         } else if (S.d("EZdfCPhhLb96G74U", 1088255225).equals(var0)) {
            line(var1 + var3 * 0.08F, var7, var1 + var3 * 0.92F, var7, var5, var4);
            path(var1, var2, var3, var5, var4, false, 0.28F, 0.3F, 0.08F, 0.5F, 0.28F, 0.7F);
            path(var1, var2, var3, var5, var4, false, 0.72F, 0.3F, 0.92F, 0.5F, 0.72F, 0.7F);
         } else if (S.d("J9KFATDs3PM=", 301536655).equals(var0)) {
            line(var1 + var3 * 0.62F, var2 + var3 * 0.06F, var1 + var3 * 0.62F, var2 + var3 * 0.62F, var5, var4);
            arc(var1 + var3 * 0.44F, var2 + var3 * 0.62F, var3 * 0.18F, 0.0, Math.PI, var5, var4);
            path(var1, var2, var3, var5, var4, false, 0.26F, 0.62F, 0.26F, 0.44F, 0.36F, 0.54F);
            circle(var1 + var3 * 0.62F, var2 + var3 * 0.08F, var3 * 0.07F, var4);
         } else if (S.d("qw8w3vkrthxAIoXSs4GHPdTB", -1925054706).equals(var0)) {
            line(var1 + var3 * 0.2F, var2 + var3 * 0.1F, var1 + var3 * 0.8F, var2 + var3 * 0.1F, var5, var4);
            line(var1 + var3 * 0.2F, var2 + var3 * 0.9F, var1 + var3 * 0.8F, var2 + var3 * 0.9F, var5, var4);
            path(var1, var2, var3, var5, var4, false, 0.28F, 0.1F, 0.72F, 0.9F);
            path(var1, var2, var3, var5, var4, false, 0.72F, 0.1F, 0.28F, 0.9F);
            triangle(var6, var2 + var3 * 0.62F, var1 + var3 * 0.36F, var2 + var3 * 0.86F, var1 + var3 * 0.64F, var2 + var3 * 0.86F, var4);
         } else if (S.d("iryNn+nk0pPygr4/", 1320174339).equals(var0)) {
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
         } else if (S.d("1Gkll7bPkGsQkAM2", 37443635).equals(var0)) {
            line(var6, var2 + var3 * 0.06F, var6, var2 + var3 * 0.44F, var5, var4);
            path(var1, var2, var3, var5, var4, false, 0.32F, 0.28F, 0.5F, 0.46F, 0.68F, 0.28F);
            roundOutline(var1 + var3 * 0.22F, var2 + var3 * 0.6F, var3 * 0.56F, var3 * 0.32F, var3 * 0.06F, var5, var4, null);
         } else if (S.d("J4SF2UZ4OsP6Q1MH9lbO9QwW", 629757968).equals(var0)) {
            roundOutline(var1 + var3 * 0.2F, var2 + var3 * 0.62F, var3 * 0.6F, var3 * 0.2F, var3 * 0.04F, var5, var4, null);
            line(var1 + var3 * 0.24F, var2 + var3 * 0.82F, var1 + var3 * 0.24F, var2 + var3 * 0.92F, var5, var4);
            line(var1 + var3 * 0.76F, var2 + var3 * 0.82F, var1 + var3 * 0.76F, var2 + var3 * 0.92F, var5, var4);
            arc(var6, var2 + var3 * 0.84F, var3 * 0.44F, Math.PI, Math.PI * 2, var5, var4);
            line(var1 + var3 * 0.06F, var2 + var3 * 0.84F, var1 + var3 * 0.94F, var2 + var3 * 0.84F, var5, var4);
         } else if (S.d("naB6daxh9aSbnASAgqw=", -1762087310).equals(var0)) {
            ring(var6, var7, var3 * 0.13F, var5, var4);
            float var29 = var3 * 0.2F;
            line(var1 + var3 * 0.4F, var2 + var3 * 0.12F, var1 + var3 * 0.6F, var2 + var3 * 0.12F, var29, var4);
            line(var1 + var3 * 0.4F, var2 + var3 * 0.88F, var1 + var3 * 0.6F, var2 + var3 * 0.88F, var29, var4);
            line(var1 + var3 * 0.12F, var2 + var3 * 0.4F, var1 + var3 * 0.12F, var2 + var3 * 0.6F, var29, var4);
            line(var1 + var3 * 0.88F, var2 + var3 * 0.4F, var1 + var3 * 0.88F, var2 + var3 * 0.6F, var29, var4);
         } else if (S.d("E7nO+qXQO8lnKVqF", 1378695835).equals(var0)) {
            arc(var6, var7, var3 * 0.42F, -Math.PI / 4, Math.PI * 3.0 / 2.0, var5, var4);
            float var30 = var6 + (float)Math.cos(-Math.PI / 4) * var3 * 0.42F;
            float var41 = var7 + (float)Math.sin(-Math.PI / 4) * var3 * 0.42F;
            line(var30, var41, var30 - var3 * 0.18F, var41 - var3 * 0.04F, var5, var4);
            line(var30, var41, var30 + var3 * 0.04F, var41 + var3 * 0.18F, var5, var4);
            path(var1, var2, var3, var5, var4, true, 0.42F, 0.34F, 0.66F, 0.5F, 0.42F, 0.66F);
         } else if (S.d("2aE0f2ipCLxkTw==", -2068254068).equals(var0)) {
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
         } else if (S.d("JmyZyAyK/ITFcpn8", 1904220076).equals(var0)) {
            ring(var1 + var3 * 0.42F, var2 + var3 * 0.3F, var3 * 0.17F, var5, var4);
            arc(var1 + var3 * 0.42F, var2 + var3 * 0.92F, var3 * 0.34F, Math.PI, Math.PI * 2, var5, var4);
            circle(var1 + var3 * 0.82F, var2 + var3 * 0.78F, var3 * 0.11F, var4);
         } else if (S.d("vTJlHFUPyaM=", 1404345941).equals(var0)) {
            path(var1, var2, var3, var5, var4, true, 0.06F, 0.36F, 0.94F, 0.36F, 0.9F, 0.6F, 0.64F, 0.66F, 0.5F, 0.56F, 0.36F, 0.66F, 0.1F, 0.6F);
            circle(var1 + var3 * 0.3F, var2 + var3 * 0.48F, var3 * 0.07F, var4);
            circle(var1 + var3 * 0.7F, var2 + var3 * 0.48F, var3 * 0.07F, var4);
         } else if (S.d("25HLb5srTK90so2eL8xVpkAAbZ0=", -368108188).equals(var0)) {
            roundOutline(var1 + var3 * 0.08F, var2 + var3 * 0.14F, var3 * 0.72F, var3 * 0.72F, var3 * 0.08F, var5, var4, null);
            path(var1, var2, var3, var5 * 1.2F, var4, false, 0.3F, 0.5F, 0.46F, 0.66F, 0.94F, 0.18F);
         } else if (S.d("qlFn7y7Rj80=", 1909172671).equals(var0) || S.d("j1Pxm4XLRZ1kQcyytGM=", -864976220).equals(var0)) {
            path(var1, var2, var3, var5, var4, true, 0.2F, 0.06F, 0.62F, 0.06F, 0.82F, 0.26F, 0.82F, 0.94F, 0.2F, 0.94F);
            path(var1, var2, var3, var5, var4, false, 0.62F, 0.06F, 0.62F, 0.26F, 0.82F, 0.26F);
            if (S.d("XsAnEzsay9+6wyXmw3o=", 425551574).equals(var0)) {
               line(var1 + var3 * 0.36F, var2 + var3 * 0.6F, var1 + var3 * 0.66F, var2 + var3 * 0.6F, var5, var4);
               line(var1 + var3 * 0.51F, var2 + var3 * 0.45F, var1 + var3 * 0.51F, var2 + var3 * 0.75F, var5, var4);
            } else {
               line(var1 + var3 * 0.34F, var2 + var3 * 0.5F, var1 + var3 * 0.68F, var2 + var3 * 0.5F, var5, var4);
               line(var1 + var3 * 0.34F, var2 + var3 * 0.68F, var1 + var3 * 0.68F, var2 + var3 * 0.68F, var5, var4);
            }
         } else if (S.d("JhkMcXe0GkJfmw==", -623049984).equals(var0)) {
            ring(var6, var7, var3 * 0.42F, var5, var4);
            line(var1 + var3 * 0.4F, var2 + var3 * 0.32F, var1 + var3 * 0.4F, var2 + var3 * 0.68F, var5 * 1.3F, var4);
            line(var1 + var3 * 0.6F, var2 + var3 * 0.32F, var1 + var3 * 0.6F, var2 + var3 * 0.68F, var5 * 1.3F, var4);
         } else if (S.d("x3rfkXtt", -1674204610).equals(var0)) {
            roundOutline(var1 + var3 * 0.08F, var2 + var3 * 0.42F, var3 * 0.84F, var3 * 0.3F, var3 * 0.05F, var5, var4, null);
            line(var1 + var3 * 0.12F, var2 + var3 * 0.72F, var1 + var3 * 0.12F, var2 + var3 * 0.88F, var5, var4);
            line(var1 + var3 * 0.88F, var2 + var3 * 0.72F, var1 + var3 * 0.88F, var2 + var3 * 0.88F, var5, var4);
            roundOutline(var1 + var3 * 0.14F, var2 + var3 * 0.28F, var3 * 0.24F, var3 * 0.14F, var3 * 0.04F, var5, var4, null);
            path(var1, var2, var3, var5, var4, false, 0.56F, 0.1F, 0.62F, 0.22F, 0.56F, 0.3F, 0.64F, 0.38F);
         } else if (S.d("IcnM8IOYkTk27019EG8vIQ==", 968899049).equals(var0)) {
            line(var1 + var3 * 0.3F, var2 + var3 * 0.88F, var1 + var3 * 0.72F, var2 + var3 * 0.4F, var5 * 1.2F, var4);
            arc(var1 + var3 * 0.36F, var2 + var3 * 0.78F, var3 * 0.56F, -1.4765485471872026, -0.09424777960769379, var5 * 1.2F, var4);
            line(var1 + var3 * 0.04F, var2 + var3 * 0.5F, var1 + var3 * 0.2F, var2 + var3 * 0.5F, var5, var4);
            line(var1 + var3 * 0.04F, var2 + var3 * 0.66F, var1 + var3 * 0.16F, var2 + var3 * 0.66F, var5, var4);
         } else if (S.d("0Oqv6e+LGfNq9sJWe4E=", 588461295).equals(var0)) {
            line(var1 + var3 * 0.18F, var2 + var3 * 0.88F, var1 + var3 * 0.64F, var2 + var3 * 0.34F, var5 * 1.2F, var4);
            arc(var1 + var3 * 0.26F, var2 + var3 * 0.74F, var3 * 0.62F, -1.4765485471872026, -0.09424777960769379, var5 * 1.2F, var4);
         } else if (S.d("8wCYtM+3", 2011022908).equals(var0)) {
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
         } else if (S.d("BS+BN3nrKqCs9Q==", 980849989).equals(var0)) {
            line(var1 + var3 * 0.1F, var2 + var3 * 0.12F, var1 + var3 * 0.9F, var2 + var3 * 0.12F, var5 * 1.2F, var4);
            line(var6, var2 + var3 * 0.9F, var6, var2 + var3 * 0.3F, var5, var4);
            path(var1, var2, var3, var5, var4, false, 0.32F, 0.48F, 0.5F, 0.3F, 0.68F, 0.48F);
            line(var1 + var3 * 0.3F, var2 + var3 * 0.9F, var1 + var3 * 0.7F, var2 + var3 * 0.9F, var5, var4);
         } else if (S.d("yLBsy/rdZ4/18nIL", -630364263).equals(var0)) {
            roundOutline(var1 + var3 * 0.28F, var2 + var3 * 0.66F, var3 * 0.44F, var3 * 0.28F, var3 * 0.05F, var5, var4, null);
            line(var1 + var3 * 0.42F, var2 + var3 * 0.66F, var1 + var3 * 0.36F, var2 + var3 * 0.06F, var5, var4);
            line(var1 + var3 * 0.58F, var2 + var3 * 0.66F, var1 + var3 * 0.64F, var2 + var3 * 0.06F, var5, var4);
            line(var6, var2 + var3 * 0.6F, var6, var2 + var3 * 0.14F, var5 * 0.8F, var4);
         } else if (S.d("K6zSBpj7BuKM4g==", 1202911394).equals(var0)) {
            ring(var6, var7, var3 * 0.42F, var5, var4);
            ring(var6, var7, var3 * 0.22F, var5, var4);
            line(var6, var7, var1 + var3 * 0.82F, var2 + var3 * 0.2F, var5, var4);
            circle(var1 + var3 * 0.66F, var2 + var3 * 0.62F, var3 * 0.07F, var4);
         } else if (S.d("C88Sc32agsYWGg==", -892180180).equals(var0)) {
            roundOutline(var1 + var3 * 0.06F, var2 + var3 * 0.14F, var3 * 0.88F, var3 * 0.72F, var3 * 0.08F, var5, var4, null);
            line(var1 + var3 * 0.06F, var2 + var3 * 0.38F, var1 + var3 * 0.94F, var2 + var3 * 0.38F, var5, var4);
            line(var1 + var3 * 0.06F, var2 + var3 * 0.62F, var1 + var3 * 0.94F, var2 + var3 * 0.62F, var5, var4);
            line(var1 + var3 * 0.4F, var2 + var3 * 0.14F, var1 + var3 * 0.4F, var2 + var3 * 0.86F, var5, var4);
         } else if (S.d("HZZtSaUCKfvpQeLlWKc=", -800031700).equals(var0)) {
            path(var1, var2, var3, var5, var4, true, 0.5F, 0.08F, 0.94F, 0.88F, 0.06F, 0.88F);
            line(var6, var2 + var3 * 0.36F, var6, var2 + var3 * 0.62F, var5 * 1.2F, var4);
            circle(var6, var2 + var3 * 0.75F, var3 * 0.06F, var4);
         } else if (S.d("0V6pAn4AoZkHI+v9VLw=", 1576352201).equals(var0)) {
            path(var1, var2, var3, var5 * 1.2F, var4, false, 0.18F, 0.5F, 0.5F, 0.18F, 0.82F, 0.5F);
            path(var1, var2, var3, var5 * 1.2F, var4, false, 0.18F, 0.82F, 0.5F, 0.5F, 0.82F, 0.82F);
         } else if (S.d("p1lmybZc", 1119011442).equals(var0)) {
            path(var1, var2, var3, var5, var4, true, 0.2F, 0.36F, 0.36F, 0.14F, 0.64F, 0.14F, 0.8F, 0.36F, 0.5F, 0.88F);
            line(var1 + var3 * 0.2F, var2 + var3 * 0.36F, var1 + var3 * 0.8F, var2 + var3 * 0.36F, var5, var4);
            path(var1, var2, var3, var5 * 0.8F, var4, false, 0.38F, 0.36F, 0.5F, 0.88F, 0.62F, 0.36F);
         } else if (S.d("XAimRaeldqE=", 1420826515).equals(var0)) {
            path(var1, var2, var3, var5, var4, false, 0.5F, 0.24F, 0.5F, 0.1F, 0.12F, 0.1F, 0.12F, 0.9F, 0.5F, 0.9F, 0.5F, 0.76F);
            line(var1 + var3 * 0.34F, var7, var1 + var3 * 0.92F, var7, var5, var4);
            path(var1, var2, var3, var5, var4, false, 0.74F, 0.32F, 0.92F, 0.5F, 0.74F, 0.68F);
         } else if (S.d("XVbgKoKlCuIWWWDRxHM=", 1213250812).equals(var0)) {
            arc(var6, var7, var3 * 0.36F, -1.0995574287564276, 4.5553093477052, var5, var4);
            float var32 = var6 + (float)Math.cos(-1.0995574287564276) * var3 * 0.36F;
            float var43 = var7 + (float)Math.sin(-1.0995574287564276) * var3 * 0.36F;
            line(var32, var43, var32 - var3 * 0.2F, var43 - var3 * 0.02F, var5, var4);
            line(var32, var43, var32 + var3 * 0.02F, var43 + var3 * 0.2F, var5, var4);
         } else if (S.d("y/90sOHEwUU=", -2010004091).equals(var0)) {
            path(var1, var2, var3, var5, var4, true, 0.5F, 0.06F, 0.66F, 0.22F, 0.5F, 0.38F, 0.34F, 0.22F);
            line(var6, var2 + var3 * 0.44F, var6, var2 + var3 * 0.72F, var5, var4);
            path(var1, var2, var3, var5, var4, false, 0.38F, 0.6F, 0.5F, 0.72F, 0.62F, 0.6F);
            line(var1 + var3 * 0.08F, var2 + var3 * 0.88F, var1 + var3 * 0.3F, var2 + var3 * 0.88F, var5, var4);
            line(var1 + var3 * 0.7F, var2 + var3 * 0.88F, var1 + var3 * 0.92F, var2 + var3 * 0.88F, var5, var4);
         } else if (S.d("38E1LVdWHOUtpw==", 1298269204).equals(var0)) {
            path(var1, var2, var3, var5, var4, true, 0.1F, 0.8F, 0.1F, 0.3F, 0.32F, 0.54F, 0.5F, 0.18F, 0.68F, 0.54F, 0.9F, 0.3F, 0.9F, 0.8F);
         } else if (S.d("X8oyYLXI2HY=", -972199031).equals(var0)) {
            arc(var6, var7, var3 * 0.42F, 1.0995574287564276, 5.183627878423159, var5, var4);
            arc(var1 + var3 * 0.68F, var2 + var3 * 0.42F, var3 * 0.3F, 1.9477874452256718, 4.1469023027385274, var5, var4);
         } else if (S.d("nD4f5X4EWYDqlXp3", 624006213).equals(var0)) {
            path(var1, var2, var3, var5, var4, true, 0.24F, 0.08F, 0.24F, 0.8F, 0.42F, 0.64F, 0.56F, 0.92F, 0.68F, 0.86F, 0.54F, 0.6F, 0.78F, 0.58F);
         } else if (S.d("75uJ2KPz9lY=", 677025300).equals(var0)) {
            roundOutline(var1 + var3 * 0.16F, var2 + var3 * 0.44F, var3 * 0.68F, var3 * 0.48F, var3 * 0.08F, var5, var4, null);
            arc(var6, var2 + var3 * 0.44F, var3 * 0.2F, Math.PI, Math.PI * 2, var5, var4);
            line(var1 + var3 * 0.3F, var2 + var3 * 0.44F, var1 + var3 * 0.3F, var2 + var3 * 0.38F, var5, var4);
            line(var1 + var3 * 0.7F, var2 + var3 * 0.44F, var1 + var3 * 0.7F, var2 + var3 * 0.38F, var5, var4);
            circle(var6, var2 + var3 * 0.66F, var3 * 0.07F, var4);
         } else if (S.d("6pgTO715DoY=", -283072410).equals(var0)) {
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
         } else if (S.d("C9lNh0r6pndeDA==", -754132905).equals(var0)) {
            path(var1, var2, var3, var5, var4, false, 0.46F, 0.42F, 0.08F, 0.16F, 0.12F, 0.46F, 0.04F, 0.6F, 0.24F, 0.74F, 0.46F, 0.56F);
            path(var1, var2, var3, var5, var4, false, 0.54F, 0.42F, 0.92F, 0.16F, 0.88F, 0.46F, 0.96F, 0.6F, 0.76F, 0.74F, 0.54F, 0.56F);
         } else if (S.d("QQ/B04+aiiw=", -1696434130).equals(var0)) {
            path(var1, var2, var3, var5, var4, false, 0.1F, 0.8F, 0.2F, 0.14F, 0.44F, 0.5F);
            path(var1, var2, var3, var5, var4, false, 0.9F, 0.8F, 0.8F, 0.14F, 0.56F, 0.5F);
            arc(var6, var2 + var3 * 1.1F, var3 * 0.44F, 3.6128315516282616, 5.811946409141117, var5, var4);
         } else if (S.d("uHI1low6", -1848152961).equals(var0)) {
            circle(var6, var2 + var3 * 0.66F, var3 * 0.2F, var4);
            circle(var1 + var3 * 0.2F, var2 + var3 * 0.42F, var3 * 0.09F, var4);
            circle(var1 + var3 * 0.38F, var2 + var3 * 0.22F, var3 * 0.09F, var4);
            circle(var1 + var3 * 0.62F, var2 + var3 * 0.22F, var3 * 0.09F, var4);
            circle(var1 + var3 * 0.8F, var2 + var3 * 0.42F, var3 * 0.09F, var4);
         } else if (S.d("f4Cd1saxopA=", -858048864).equals(var0)) {
            path(var1, var2, var3, var5, var4, false, 0.3F, 0.24F, 0.08F, 0.5F, 0.3F, 0.76F);
            path(var1, var2, var3, var5, var4, false, 0.7F, 0.24F, 0.92F, 0.5F, 0.7F, 0.76F);
            line(var1 + var3 * 0.58F, var2 + var3 * 0.16F, var1 + var3 * 0.42F, var2 + var3 * 0.84F, var5, var4);
         } else if (S.d("DjfbJY+z+T6H7yFG", -1631035483).equals(var0)) {
            roundOutline(var1 + var3 * 0.06F, var2 + var3 * 0.12F, var3 * 0.88F, var3 * 0.76F, var3 * 0.1F, var5, var4, null);
            line(var1 + var3 * 0.06F, var2 + var3 * 0.34F, var1 + var3 * 0.94F, var2 + var3 * 0.34F, var5, var4);
            circle(var1 + var3 * 0.2F, var2 + var3 * 0.23F, var3 * 0.05F, var4);
            circle(var1 + var3 * 0.32F, var2 + var3 * 0.23F, var3 * 0.05F, var4);
            line(var1 + var3 * 0.36F, var2 + var3 * 0.34F, var1 + var3 * 0.36F, var2 + var3 * 0.88F, var5, var4);
         } else if (S.d("xsbXkyeN0wsmBmoEQwU=", 1163038925).equals(var0)) {
            ring(var1 + var3 * 0.36F, var2 + var3 * 0.28F, var3 * 0.16F, var5, var4);
            arc(var1 + var3 * 0.36F, var2 + var3 * 0.92F, var3 * 0.3F, 3.392920065876977, 5.089380098815465, var5, var4);
            line(var1 + var3 * 0.06F, var2 + var3 * 0.92F, var1 + var3 * 0.4F, var2 + var3 * 0.92F, var5, var4);
            ring(var1 + var3 * 0.7F, var2 + var3 * 0.7F, var3 * 0.2F, var5, var4);
            line(var1 + var3 * 0.56F, var2 + var3 * 0.84F, var1 + var3 * 0.84F, var2 + var3 * 0.56F, var5, var4);
         } else if (S.d("tG9eeLr6ZUs=", 503378772).equals(var0)) {
            for (int var34 = 0; var34 < 3; var34++) {
               for (int var45 = 0; var45 < 3; var45++) {
                  roundOutline(
                     var1 + var3 * (0.06F + var34 * 0.31F), var2 + var3 * (0.06F + var45 * 0.31F), var3 * 0.26F, var3 * 0.26F, var3 * 0.05F, var5, var4, null
                  );
               }
            }

            circle(var1 + var3 * 0.5F, var2 + var3 * 0.5F, var3 * 0.06F, var4);
         } else if (S.d("r/8VvGCp4xs=", -1169591096).equals(var0)) {
            path(var1, var2, var3, var5 * 1.4F, var4, false, 0.12F, 0.54F, 0.4F, 0.8F, 0.9F, 0.22F);
         } else if (S.d("zpjREWWFsgIjEcWT", -1277102889).equals(var0)) {
            line(var1 + var3 * 0.38F, var2 + var3 * 0.1F, var1 + var3 * 0.62F, var2 + var3 * 0.1F, var5 * 1.2F, var4);
            line(var1 + var3 * 0.42F, var2 + var3 * 0.12F, var1 + var3 * 0.44F, var2 + var3 * 0.38F, var5, var4);
            line(var1 + var3 * 0.58F, var2 + var3 * 0.12F, var1 + var3 * 0.56F, var2 + var3 * 0.38F, var5, var4);
            ring(var6, var2 + var3 * 0.62F, var3 * 0.3F, var5, var4);
            line(var1 + var3 * 0.34F, var2 + var3 * 0.66F, var1 + var3 * 0.66F, var2 + var3 * 0.66F, var5, var4);
         } else if (S.d("XIqk91SCTM5Fzg==", 687464889).equals(var0)) {
            line(var1 + var3 * 0.1F, var2 + var3 * 0.9F, var1 + var3 * 0.9F, var2 + var3 * 0.9F, var5, var4);
            line(var1 + var3 * 0.26F, var2 + var3 * 0.9F, var1 + var3 * 0.26F, var2 + var3 * 0.58F, var5 * 1.7F, var4);
            line(var1 + var3 * 0.5F, var2 + var3 * 0.9F, var1 + var3 * 0.5F, var2 + var3 * 0.34F, var5 * 1.7F, var4);
            line(var1 + var3 * 0.74F, var2 + var3 * 0.9F, var1 + var3 * 0.74F, var2 + var3 * 0.2F, var5 * 1.7F, var4);
         } else if (S.d("eUYBwpMXhwV/YMtHzGfpCvGH", 1314024103).equals(var0) || S.d("M6Di2TIPvybFUX58nRioCVPat+4=", -179290773).equals(var0)) {
            path(var1, var2, var3, var5, var4, false, 0.5F, 0.16F, 0.84F, 0.24F, 0.84F, 0.54F, 0.5F, 0.88F, 0.16F, 0.54F, 0.16F, 0.24F, 0.38F, 0.18F);
            circle(var1 + var3 * 0.44F, var2 + var3 * 0.17F, var3 * 0.045F, var4);
         } else if (S.d("+FR8OmTZ9C/eNg==", 1293300403).equals(var0)) {
            arc(var6, var2 + var3 * 0.46F, var3 * 0.3F, Math.PI, Math.PI * 2, var5, var4);
            line(var1 + var3 * 0.2F, var2 + var3 * 0.46F, var1 + var3 * 0.2F, var2 + var3 * 0.8F, var5, var4);
            line(var1 + var3 * 0.8F, var2 + var3 * 0.46F, var1 + var3 * 0.8F, var2 + var3 * 0.8F, var5, var4);
            path(var1, var2, var3, var5, var4, false, 0.2F, 0.8F, 0.35F, 0.9F, 0.5F, 0.8F, 0.65F, 0.9F, 0.8F, 0.8F);
            circle(var1 + var3 * 0.4F, var2 + var3 * 0.44F, var3 * 0.045F, var4);
            circle(var1 + var3 * 0.6F, var2 + var3 * 0.44F, var3 * 0.045F, var4);
         } else if (S.d("ODpp+yjVLcvojA==", -1814890276).equals(var0)) {
            path(var1, var2, var3, var5, var4, true, 0.5F, 0.06F, 0.6F, 0.4F, 0.94F, 0.5F, 0.6F, 0.6F, 0.5F, 0.94F, 0.4F, 0.6F, 0.06F, 0.5F, 0.4F, 0.4F);
         } else if (S.d("bYhjV6Fp+u0=", -314863527).equals(var0)) {
            line(var6, var2 + var3 * 0.1F, var6, var2 + var3 * 0.6F, var5 * 1.1F, var4);
            path(var1, var2, var3, var5 * 1.1F, var4, false, 0.32F, 0.42F, 0.5F, 0.62F, 0.68F, 0.42F);
            path(var1, var2, var3, var5, var4, false, 0.16F, 0.7F, 0.16F, 0.88F, 0.84F, 0.88F, 0.84F, 0.7F);
         } else if (S.d("dqim4teiYZg=", -859931511).equals(var0)) {
            path(var1, var2, var3, var5, var4, true, 0.14F, 0.14F, 0.72F, 0.14F, 0.86F, 0.28F, 0.86F, 0.86F, 0.14F, 0.86F);
            roundOutline(var1 + var3 * 0.3F, var2 + var3 * 0.52F, var3 * 0.4F, var3 * 0.3F, var3 * 0.03F, var5, var4, null);
            line(var1 + var3 * 0.3F, var2 + var3 * 0.14F, var1 + var3 * 0.3F, var2 + var3 * 0.34F, var5, var4);
            line(var1 + var3 * 0.62F, var2 + var3 * 0.14F, var1 + var3 * 0.62F, var2 + var3 * 0.34F, var5, var4);
            line(var1 + var3 * 0.3F, var2 + var3 * 0.34F, var1 + var3 * 0.62F, var2 + var3 * 0.34F, var5, var4);
         } else if (S.d("SEK+hIkQXh9aUIhL", -403617978).equals(var0) || S.d("VeoNuRfnbE9jFnVx", 1312831117).equals(var0)) {
            line(var1 + var3 * 0.3F, var2 + var3 * 0.6F, var1 + var3 * 0.72F, var2 + var3 * 0.18F, var5 * 1.3F, var4);
            line(var1 + var3 * 0.72F, var2 + var3 * 0.18F, var1 + var3 * 0.84F, var2 + var3 * 0.3F, var5 * 1.3F, var4);
            path(var1, var2, var3, var5, var4, true, 0.3F, 0.6F, 0.4F, 0.7F, 0.18F, 0.82F);
         } else if (!S.d("MXP+rTmXaH26eJRK", -1460516708).equals(var0) && !S.d("CvIOHn6qpgFFOg==", -1163360304).equals(var0)) {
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
         if (S.d("BCA6PwN7lTdamrDVSb6feLh1", -566545265).equals(var0)) {
            canvas.fill(var36);
         } else {
            canvas.setStroke(stroke(Math.max(1.0F, var3 / 8.0F)));
            canvas.draw(var36);
         }
      }
   }

   public static String categoryIcon(String var0) {
      String var1 = var0.toLowerCase(Locale.ROOT);
      if (var1.contains(S.d("tIGma2m2KYfzlOzSD9ia4g==", -153601528)) || var1.contains(S.d("BDHsu0bQj/fhzh0jDKYb+MOj", -1619721507))) {
         return S.d("GmBPR68XJbjByNIQATbZ1yZa", 2073545397);
      } else if (var1.contains(S.d("IKU4esj34BehYhyE", 1596212749))) {
         return S.d("4W6hXvY9HbCTQMsw", -1517490114);
      } else if (var1.contains(S.d("bUYzr/OvMpKNaFuQ", -643005392)) || var1.contains(S.d("Qe3SVFVTyL3I3mF2", 788354564))) {
         return S.d("QUiMCaPqGvj2xHEs", -1386489377);
      } else if (var1.contains(S.d("bdzivHrnJQJ73MmI", 1164809119))) {
         return S.d("rEkIyTOUmiyZKKKkpuA=", 620538639);
      } else if (var1.contains(S.d("VYIC9VFQn/OvHWBFa6xbyw==", 345027393))) {
         return S.d("NthJiObccToBrfLD08mTlNH/", -636238931);
      } else if (var1.contains(S.d("EDGHOz0JgR3PSOA7", 1140997946))) {
         return S.d("T27A3Q6GUZwrL4AzzUc=", -584210627);
      } else {
         return !var1.contains(S.d("AgtqSARPw57nYXCs", -742849016)) && !var1.contains(S.d("uuXvb6lupITt+RpF", 991735513))
            ? S.d("Y0ekEqAf", 753605127)
            : S.d("VZCZO8/KFQEbn96R", -792848746);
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
         {S.d("WRo0SZ6y0jcDrEXaMwdmMA==", -294604138), S.d("Enwpw64P/8a09pvo", -906469835)},
         {S.d("x/XrS0cPNzQiFlEiRG367AYt", 1016605466), S.d("MpSzg7efMiY3o6GKy/8=", 1344641504)},
         {S.d("AjpzIVqU4MLBW/bT", 1165056980), S.d("4mg0oLE/U7LPnqQ0", -1803785291)},
         {S.d("02YgWWAuc9/+4HtUE2HxGnj9g04=", -108866641), S.d("wXmlz8q7VJ4=", -1781507284)},
         {S.d("JRfHbo/qOIt1hHv301Yiog==", -1223475819), S.d("x1Wqcl03IZSmfaTI", 1001705318)},
         {S.d("CREN/D+yki1cBi16H8S2gSWz", 655252131), S.d("6oBy8DL+dNA=", 1871712860)},
         {S.d("Li8an7PDiAsYP9jfVtgrCiRax9Cvrw==", -1370396900), S.d("hzfP+V6WjweDwnj1Lk4+1SFO", 250831263)},
         {S.d("9BX8iggf8q/ZlMvj/3zevk7NOu8DMA==", 653141456), S.d("T54oQX0bL9cLblfk", -1985125574)},
         {S.d("zkzL/ghjlrNQCDV4WlXF7iq3Gk7lN6dZUfo=", -1636263456), S.d("4cOb2+MQb7t8aEcF", 639159413)},
         {S.d("aYgmNZwQ6ngEJyL5", -2048541443), S.d("qFAMRfAxuQLj9g==", -2014416507)},
         {S.d("cK//zGPH", -2078355310), S.d("rrMsyIuTv4tdBw==", -1644781453)},
         {S.d("BTQJVkRT0qC/GJESx5LaQp4E", -32157053), S.d("IjIG3QwNrX4mExskMGtjVg==", -232757568)},
         {S.d("Ru6G5Xu1KCfEeikEsjMIORRK", 1633530462), S.d("9BtsHVlM", 997294218)},
         {S.d("LQPpfsS0iZvE1RNuni35pPFgxF9JAnzc", -1124879821), S.d("Zx0b6uGy", 2119369030)},
         {S.d("OxZ9MBE33N02fHRxxiC3JCshizM=", -1708493199), S.d("N2QaqlHr", -385509050)},
         {S.d("3wf9qL51Vs1AOv4nO+wL7oKZnCauXg==", -742540681), S.d("v9hAJtLWnRx+iw==", -61505374)},
         {S.d("CW5Iu5AfEiqszg0sFUtyKtVB", 709491643), S.d("TV5PUpBUO8Y=", -574695613)},
         {S.d("8u97NR3RJkQV8V9+9fLnr5MlYFELMCfDqik=", -1694383178), S.d("+iBoAqBR1f4=", -14318819)},
         {S.d("WJGxQFTyNVDBzY9hTTrpcNQKsMxxfKW5d6UpkSR6LnCovWhd", 17307893), S.d("CClz9TpDcdxjeA==", -1747349282)},
         {S.d("2nUS4+zIsyYqUcgDLv/prE27mlMpbH70J0HkudvP2IfYqO9t", 1265605117), S.d("PjcIpMufPOsfwall", 586524823)},
         {S.d("EqUmSxRXQFGyOGOleaWDs0Ejx10R1qDYGf1XU66hzBrSuVMJwydkg6aa5IU=", -1144690459), S.d("cKjyY9AJ8UDsbg==", -145254610)},
         {S.d("e0xWEg7ocngSOVeLa0Y=", 1971055835), S.d("XCzCLhv9fQbs/A==", -1300558182)},
         {S.d("M/7bseMVSXUsPZ2k9rm2SsHv", 1608455904), S.d("9mk8kGTbuc4sqanrpSg=", -1457462731)},
         {S.d("/Z3XC1nl+oAYpichl8yw/RpR7UjC+LL0D8I=", -789554805), S.d("D4MLPdYHMW048FMP3YE=", 26081708)},
         {S.d("81FjZwXEJMyO7HXOv+rxztuXX2FBDDTWjLEd2jfK49I=", 984117136), S.d("43bcfciq", 688278610)},
         {S.d("4FEJamsQ/q4x0OTTgaEMikC0Y8GTdLs8TeqeYRqJIjc=", -210799784), S.d("uaHQ9m77rUtnQA==", 924532708)},
         {S.d("S/DF0sKs7hrtDEFMVUJ+zwZEidQ=", 1533426167), S.d("V4XFjHDc", 191893754)},
         {S.d("znhKQ+otKp3sS30obcsiRiCZJpCCNg==", 1535536701), S.d("t3lVqb5g/EtFavz8U8E=", 1781090495)},
         {S.d("n73yIG/24cHFNqWlgM0mYru4LhtISA==", 465050803), S.d("uByAsOEBMdw=", 367592103)},
         {S.d("7KGuJhG44cwNcrEA", 1264340939), S.d("noMy7S4RfJ4rFtT9PMM=", -292768205)},
         {S.d("X8k9YaawxwNm8VuDSOTi811bobKGh3gVubdLHA==", 1323078531), S.d("WaNMO/Yvj48=", 995273743)},
         {S.d("L290Ufjdz1WrVAwZAfNAzD+sLXY0JA==", -1264006577), S.d("nXsZZyHqr5cpGg==", -753530108)},
         {S.d("ukrRLPxOabYy4uE6KYHCEX/8gnnyK56Ccyc=", 738212105), S.d("quXVq7nw48Y=", -1801596775)},
         {S.d("ZzBQpLB44IafpHN3w/bGg7TA8h0s9XamhXB5s6Sw0dSRqQ==", -442816973), S.d("8sRG2vu9wnT46UI+", -708648361)},
         {S.d("T9k7K0gRabtSyCdLR54nneMCoT/Y5Q==", 328296657), S.d("YRintUhnCJs=", 1554382860)},
         {S.d("XNOC4WYb91DBrA==", 1308351908), S.d("btN1yMfU7c0=", 940739716)},
         {S.d("LCPyDqc/Y5E=", 1738374546), S.d("gwehd9iuuc0=", 881209737)},
         {S.d("84JDwJih+rrVWxw55gkCpjBERHjIHg==", 190434933), S.d("jG3m3YMjgzFEWg==", -1085856464)},
         {S.d("iPGQtNYPIKkrbFdUpaUwog==", -741527630), S.d("D+Xrt0m5aZ4=", 547854779)},
         {S.d("62VlI0rI", -1933695422), S.d("+WFexQsw", -145131879)},
         {S.d("BzRiMpqXURGr4QaHyorTJu7wLjohWNyWBF7RqA==", 1458165775), S.d("Coy1Eniii2Q=", -718589876)},
         {S.d("WSNlW79bOQO3K7o32wPXmA==", -2005898024), S.d("cm74K3dY51M+a/RW", 1157054003)},
         {S.d("sWjhFjqZLeS8sGcwVUdvcULFN19vymhU", -299001092), S.d("NQF5nrsxW6ZOFtLe22t0ytKL", -849241958)},
         {S.d("nXdJmiQkvbX+p/iqA5wPAg==", 1392922836), S.d("NDfbzYQTg9VjJBXQ+zQ=", 138978932)},
         {S.d("baWKVWKVlPFDF8pYFSJCfWKX2ZM=", -163790967), S.d("iNQRJPbM+3l+mJgu", 84697514)},
         {S.d("F82Bd8iu1QSO0oCg6f3J2UZBJ7w=", -326034807), S.d("gohA3KxroG4ykg==", -1330443796)},
         {S.d("jC0wCy3gtl0P9dQCddhk/R3hWwXCRIbBnRFa6g==", -1094273273), S.d("1WXxTSNnBN+SCJ4d", -429993636)},
         {S.d("JScYP6sqNvPzeNMbYjHHEUr7b2U=", 2037704998), S.d("1BY8uL0xX8I=", 647779223)},
         {S.d("BilgHG7FijJdGA6pZrwph+gyZuvc2XUVjx/FFHlaSiY=", -1062102838), S.d("liWEQhMrb8CDYHpheAowC6DZf0w=", 2086907616)},
         {S.d("jF4iwBSzlwn/ElgSJxhvpdR4Ves=", 1720983064), S.d("awM9oxapYr0FSw==", -325873546)},
         {S.d("Lw/5drSTCpNT0ThIsWcdZPtE", -1147464144), S.d("1KjAkMVqFDnfjQ==", 1238417512)},
         {S.d("JE1gqK3OsnfoYGla", -566519123), S.d("zjJLphI3pb1FJTutSCDqf5pI", 846759515)},
         {S.d("usksKDqPbkE0vOr0myuhWK+jNXk=", 1386621666), S.d("C+lOHy8poKWtmknk", 1336406047)},
         {S.d("GZvZsvHID82IQUnFaB6rZIWTQ4k=", 182629369), S.d("WlNasNmdP9jwBF0f8ynMloaQ", 1149592581)},
         {S.d("z8lrzNhVZ5ikDp+v3lNld1s3rco=", -1304621735), S.d("DwujqMwTxX+QEgucxVK0tQ==", 277957720)},
         {S.d("08fXGovns6yjhgThTRo28aB6ceSnljif", -1466171139), S.d("ZQgw3/O37HSfZA==", 314236524)},
         {S.d("wWc+g7uBlh7EjBU8d3v+Q0n+ydk=", 1021518756), S.d("dTXhuXT5Ge0uNmUMmb8=", 1691899658)},
         {S.d("TK9zocZUXDSlhtNKmn1b+6pcTfiS51lN6vGfWGfI", -1270716668), S.d("n7sIJ+YE", 1684033372)},
         {S.d("hkAP/d/fC6HyROft", 480968807), S.d("aaXW1bHXoh4OyEPC", 581589116)},
         {S.d("COH9FITdbHsrJcyULKmHSsFDgHZsUqrxRgE=", 1648363600), S.d("GaOIf9H+PctxRoP60RkKX/x42Ag8oQ==", -598824632)},
         {S.d("GKv9yF7J6BoHbJTPndrkDA==", 228633638), S.d("8alcPZR1aQZux/i4Z2Q=", 1306175804)},
         {S.d("F5GLNUl23Gkx9w==", -1803355914), S.d("AaLaIMD964CSbQ==", -2032774057)},
         {S.d("qsNITxBQ1FqfEHdpAWtqGVVuexE=", 1941487299), S.d("01Z4EvDKutBLpANYrgbI1ewk", 1028466517)},
         {S.d("87pKGytgnxul0mN9G42BLlrE", -1844584954), S.d("y4Z97EMLNfaYTgcdN2G1Bg==", -562214717)},
         {S.d("gp/dN1JUwt9OOTgiQVH2NCp149VXuQ==", 1222184261), S.d("ew0zN4bmEHhYgfCRWYMK5208CX4=", -378123584)},
         {S.d("ELxLS+vuLp64KfGGxA40Lm6kNt4=", -120530194), S.d("/Y3yXuP1DE02HUG3SFBb5P54", 986970723)},
         {S.d("EzK+n+rUhK1p07NqYLUA6OeAwzOYI2Sa", 496496602), S.d("fc3A3J0p1l+hqdrhKnAnlNanhpqf0w==", 442731802)},
         {S.d("2HAwqOj9keZMUfcfnUWkrkBV", -1772523233), S.d("9pkHPAsqOsMwIjT27bG+Mv/K", 2037705093)},
         {S.d("59Sgb8eXVWyo7KtdzmCCFDaCgEnfpJ0YbU4=", 94069790), S.d("6TYtAhcreLGEp9j8bk85O7rgtgMSLM9V", 330700951)},
         {S.d("GGRxubYh", -1146210832), S.d("6j92/XpZ", 2116807937)},
         {S.d("55S8snrB9l2sYg==", 391221149), S.d("lByaBi0jqesAOA==", -2061176266)},
         {S.d("ZYu11rAr5fUdTQ3S7xPAmg==", -1768586557), S.d("eedC9zMW5IMSeVf2hdE=", 1367312778)},
         {S.d("FFCUaGF6Y9ASO0erPXd1bxqg", 709912214), S.d("/P2ogKulLD7T2ASRYhRJ3g==", 1035670326)},
         {S.d("0aOvrR1N5/Q9o6++zBVZta4C5dk=", 1557431142), S.d("Df4vRYWQamJqqhBI4Spn/QM2", 765979207)},
         {S.d("WHSXv/NgbV3LpF+FqtKPT35V", -1069384958), S.d("u2aZVMyNmkgkgYZkoEWShQ==", 1784227271)},
         {S.d("1ZC8eyZRReE9MhoyrWpqqA==", -2031728966), S.d("qIFC2uJkSt3F/WNpvbc=", -2036052319)},
         {S.d("75KM1R4fhVae9J6aOLvNm4d27NKDjFAWC7U=", -836552748), S.d("X4c1/7dYnkUNa9t/3dTqFFK4f79fLASk", -62269179)},
         {S.d("oy8YrD03NEXZat9eBiS3gg==", -1115638375), S.d("AOJ6Ewo5u7z9Em4YM6PPoA==", -203882146)},
         {S.d("xeqJttFG+UcsQIExf30SAbCAWPz9yg==", 1055722625), S.d("k2q5boEJkH+mWcUEHbw=", 1580400673)},
         {S.d("nmfxLqBcUYJ7MskeOK8pUU/dSrOnVtk9G7rPYw0p", 1647809525), S.d("NGMlriqNxeduQGCO", 363670766)},
         {S.d("EKXj+n39aA/SrsFLZVTFgt22wYwo0Wxd", 436227265), S.d("zuKWh0P7PhQN2GWSX8g=", 2073882849)},
         {S.d("c2Kd8ohWOv9PHCX5mivOtKCDhFE=", 233566268), S.d("KQcJaYDiUl4R5A==", -247389947)},
         {S.d("ZwxaxrOPQUjKFYLlPnE8bh+H", -827209577), S.d("lAnujNwNYHs=", -1527982774)},
         {S.d("RZXxUDyH8CUICFto9O6IZQ==", -239557373), S.d("ITdUrprU", 1825234281)},
         {S.d("wa6UFd2PN6MVZKGAWmvsqC1d", 534536335), S.d("l0byv6n6BLI=", 1313203354)},
         {S.d("Q28pMyRl2euII70alAayLjrUPbAiVRHkFb25UFiF", -1896689438), S.d("0w7V4ziplMn7xw==", 1370486284)},
         {S.d("9cgYUYTUKu1Io8CEu/c=", -431941050), S.d("6Zq6zQOHjLuZOg==", -2037336197)},
         {S.d("/p3CnfaR0IFn+/96oABkxOep7MZPuA==", -1293981540), S.d("9QN33NZoo1o=", -1957616547)},
         {S.d("x54tX2pkqsvzing/FEE1LQ==", -2093647569), S.d("V4EUtZcByL+GKw==", 1009199990)}
      };
      PICTURES = new HashMap<>();
      MIPMAPPED = new HashSet<>();
      ICONS = new HashMap<>();
   }
}
