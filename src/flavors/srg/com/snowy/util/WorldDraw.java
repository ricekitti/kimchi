package com.snowy.util;

import com.snowy.gui.Theme;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MathHelper;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.glu.GLU;

public final class WorldDraw {
   private static final FloatBuffer MODELVIEW = BufferUtils.createFloatBuffer(16);
   private static final FloatBuffer PROJECTION = BufferUtils.createFloatBuffer(16);
   private static final IntBuffer VIEWPORT = BufferUtils.createIntBuffer(16);
   private static final FloatBuffer SCREEN = BufferUtils.createFloatBuffer(3);
   private static final float[] MV = new float[16];
   private static int scaleFactor = 1;
   private static int scaledHeight = 1;
   private static Object capturedPass;
   private static final float[] PROJECT_TMP = new float[2];

   private WorldDraw() {
   }

   public static int themeTop() {
      int[] var0 = Theme.stops();
      return var0.length > 0 ? var0[0] | 0xFF000000 : -36904;
   }

   public static int themeBottom() {
      int[] var0 = Theme.stops();
      return var0.length > 1 ? var0[var0.length / 2] | 0xFF000000 : -9447169;
   }

   public static int withAlpha(int var0, int var1) {
      return var0 & 16777215 | MathHelper.func_76125_a(var1, 0, 255) << 24;
   }

   public static int lighten(int var0, float var1) {
      int var2 = var0 >> 16 & 0xFF;
      int var3 = var0 >> 8 & 0xFF;
      int var4 = var0 & 0xFF;
      var2 = Math.round(var2 + (255 - var2) * var1);
      var3 = Math.round(var3 + (255 - var3) * var1);
      var4 = Math.round(var4 + (255 - var4) * var1);
      return var0 & 0xFF000000 | var2 << 16 | var3 << 8 | var4;
   }

   public static int mix(int var0, int var1, float var2) {
      var2 = Math.max(0.0F, Math.min(1.0F, var2));
      int var3 = var0 >> 16 & 0xFF;
      int var4 = var0 >> 8 & 0xFF;
      int var5 = var0 & 0xFF;
      int var6 = var0 >>> 24;
      int var7 = var1 >> 16 & 0xFF;
      int var8 = var1 >> 8 & 0xFF;
      int var9 = var1 & 0xFF;
      int var10 = var1 >>> 24;
      return Math.round(var6 + (var10 - var6) * var2) << 24
         | Math.round(var3 + (var7 - var3) * var2) << 16
         | Math.round(var4 + (var8 - var4) * var2) << 8
         | Math.round(var5 + (var9 - var5) * var2);
   }

   public static void begin(boolean var0) {
      GlStateManager.func_179094_E();
      GlStateManager.func_179090_x();
      GlStateManager.func_179140_f();
      GlStateManager.func_179147_l();
      GlStateManager.func_179120_a(770, 771, 1, 0);
      if (var0) {
         GlStateManager.func_179097_i();
      }

      GlStateManager.func_179132_a(false);
      GlStateManager.func_179129_p();
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
      GL11.glShadeModel(7425);
      GL11.glEnable(2848);
      GL11.glHint(3154, 4354);
   }

   public static void end() {
      GL11.glDisable(2848);
      GL11.glShadeModel(7424);
      GlStateManager.func_179089_o();
      GL11.glLineWidth(1.0F);
      GlStateManager.func_179132_a(true);
      GlStateManager.func_179126_j();
      GlStateManager.func_179084_k();
      GlStateManager.func_179098_w();
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.func_179121_F();
   }

   public static double[] at(Entity var0, float var1) {
      RenderManager var2 = Minecraft.func_71410_x().func_175598_ae();
      return new double[]{
         var0.field_70142_S + (var0.field_70165_t - var0.field_70142_S) * var1 - var2.field_78730_l,
         var0.field_70137_T + (var0.field_70163_u - var0.field_70137_T) * var1 - var2.field_78731_m,
         var0.field_70136_U + (var0.field_70161_v - var0.field_70136_U) * var1 - var2.field_78728_n
      };
   }

   public static void atInto(Entity var0, float var1, double[] var2) {
      RenderManager var3 = Minecraft.func_71410_x().func_175598_ae();
      var2[0] = var0.field_70142_S + (var0.field_70165_t - var0.field_70142_S) * var1 - var3.field_78730_l;
      var2[1] = var0.field_70137_T + (var0.field_70163_u - var0.field_70137_T) * var1 - var3.field_78731_m;
      var2[2] = var0.field_70136_U + (var0.field_70161_v - var0.field_70136_U) * var1 - var3.field_78728_n;
   }

   public static AxisAlignedBB box(Entity var0, float var1, double var2) {
      double[] var4 = at(var0, var1);
      AxisAlignedBB var5 = var0.func_174813_aQ();
      return new AxisAlignedBB(
         var5.field_72340_a - var0.field_70165_t + var4[0] - var2,
         var5.field_72338_b - var0.field_70163_u + var4[1] - var2 * 0.5,
         var5.field_72339_c - var0.field_70161_v + var4[2] - var2,
         var5.field_72336_d - var0.field_70165_t + var4[0] + var2,
         var5.field_72337_e - var0.field_70163_u + var4[1] + var2,
         var5.field_72334_f - var0.field_70161_v + var4[2] + var2
      );
   }

   public static AxisAlignedBB relative(AxisAlignedBB var0) {
      RenderManager var1 = Minecraft.func_71410_x().func_175598_ae();
      return var0.func_72317_d(-var1.field_78730_l, -var1.field_78731_m, -var1.field_78728_n);
   }

   public static float widthScale(AxisAlignedBB var0) {
      double var1 = (var0.field_72340_a + var0.field_72336_d) / 2.0;
      double var3 = (var0.field_72338_b + var0.field_72337_e) / 2.0;
      double var5 = (var0.field_72339_c + var0.field_72334_f) / 2.0;
      double var7 = Math.sqrt(var1 * var1 + var3 * var3 + var5 * var5);
      return MathHelper.func_76131_a((float)(8.0 / Math.max(var7, 0.001)), 0.25F, 1.0F);
   }

   public static void glowBox(AxisAlignedBB var0, int var1, int var2, float var3) {
      box(var0, var1, var2, var3, true);
   }

   public static void box(AxisAlignedBB var0, int var1, int var2, float var3, boolean var4) {
      float var5 = widthScale(var0);
      if (var4) {
         outline(var0, withAlpha(var1, Math.round(64.0F * var3)), withAlpha(var2, Math.round(64.0F * var3)), 5.0F * var5);
      }

      outline(var0, withAlpha(var1, Math.round(242.0F * var3)), withAlpha(var2, Math.round(242.0F * var3)), (var4 ? 1.6F : 2.0F) * var5);
   }

   public static void outline(AxisAlignedBB var0, int var1, int var2, float var3) {
      GL11.glLineWidth(var3);
      Tessellator var4 = Tessellator.func_178181_a();
      WorldRenderer var5 = var4.func_178180_c();
      var5.func_181668_a(1, DefaultVertexFormats.field_181706_f);
      edge(var5, var0.field_72340_a, var0.field_72338_b, var0.field_72339_c, var0.field_72336_d, var0.field_72338_b, var0.field_72339_c, var2, var2);
      edge(var5, var0.field_72336_d, var0.field_72338_b, var0.field_72339_c, var0.field_72336_d, var0.field_72338_b, var0.field_72334_f, var2, var2);
      edge(var5, var0.field_72336_d, var0.field_72338_b, var0.field_72334_f, var0.field_72340_a, var0.field_72338_b, var0.field_72334_f, var2, var2);
      edge(var5, var0.field_72340_a, var0.field_72338_b, var0.field_72334_f, var0.field_72340_a, var0.field_72338_b, var0.field_72339_c, var2, var2);
      edge(var5, var0.field_72340_a, var0.field_72337_e, var0.field_72339_c, var0.field_72336_d, var0.field_72337_e, var0.field_72339_c, var1, var1);
      edge(var5, var0.field_72336_d, var0.field_72337_e, var0.field_72339_c, var0.field_72336_d, var0.field_72337_e, var0.field_72334_f, var1, var1);
      edge(var5, var0.field_72336_d, var0.field_72337_e, var0.field_72334_f, var0.field_72340_a, var0.field_72337_e, var0.field_72334_f, var1, var1);
      edge(var5, var0.field_72340_a, var0.field_72337_e, var0.field_72334_f, var0.field_72340_a, var0.field_72337_e, var0.field_72339_c, var1, var1);
      edge(var5, var0.field_72340_a, var0.field_72338_b, var0.field_72339_c, var0.field_72340_a, var0.field_72337_e, var0.field_72339_c, var2, var1);
      edge(var5, var0.field_72336_d, var0.field_72338_b, var0.field_72339_c, var0.field_72336_d, var0.field_72337_e, var0.field_72339_c, var2, var1);
      edge(var5, var0.field_72336_d, var0.field_72338_b, var0.field_72334_f, var0.field_72336_d, var0.field_72337_e, var0.field_72334_f, var2, var1);
      edge(var5, var0.field_72340_a, var0.field_72338_b, var0.field_72334_f, var0.field_72340_a, var0.field_72337_e, var0.field_72334_f, var2, var1);
      var4.func_78381_a();
   }

   public static void fill(AxisAlignedBB var0, int var1, int var2) {
      GlStateManager.func_179089_o();
      Tessellator var3 = Tessellator.func_178181_a();
      WorldRenderer var4 = var3.func_178180_c();
      var4.func_181668_a(7, DefaultVertexFormats.field_181706_f);
      col(var4, var0.field_72340_a, var0.field_72338_b, var0.field_72339_c, var2);
      col(var4, var0.field_72336_d, var0.field_72338_b, var0.field_72339_c, var2);
      col(var4, var0.field_72336_d, var0.field_72338_b, var0.field_72334_f, var2);
      col(var4, var0.field_72340_a, var0.field_72338_b, var0.field_72334_f, var2);
      col(var4, var0.field_72340_a, var0.field_72337_e, var0.field_72334_f, var1);
      col(var4, var0.field_72336_d, var0.field_72337_e, var0.field_72334_f, var1);
      col(var4, var0.field_72336_d, var0.field_72337_e, var0.field_72339_c, var1);
      col(var4, var0.field_72340_a, var0.field_72337_e, var0.field_72339_c, var1);
      col(var4, var0.field_72340_a, var0.field_72338_b, var0.field_72339_c, var2);
      col(var4, var0.field_72340_a, var0.field_72337_e, var0.field_72339_c, var1);
      col(var4, var0.field_72336_d, var0.field_72337_e, var0.field_72339_c, var1);
      col(var4, var0.field_72336_d, var0.field_72338_b, var0.field_72339_c, var2);
      col(var4, var0.field_72340_a, var0.field_72338_b, var0.field_72334_f, var2);
      col(var4, var0.field_72336_d, var0.field_72338_b, var0.field_72334_f, var2);
      col(var4, var0.field_72336_d, var0.field_72337_e, var0.field_72334_f, var1);
      col(var4, var0.field_72340_a, var0.field_72337_e, var0.field_72334_f, var1);
      col(var4, var0.field_72340_a, var0.field_72338_b, var0.field_72339_c, var2);
      col(var4, var0.field_72340_a, var0.field_72338_b, var0.field_72334_f, var2);
      col(var4, var0.field_72340_a, var0.field_72337_e, var0.field_72334_f, var1);
      col(var4, var0.field_72340_a, var0.field_72337_e, var0.field_72339_c, var1);
      col(var4, var0.field_72336_d, var0.field_72338_b, var0.field_72339_c, var2);
      col(var4, var0.field_72336_d, var0.field_72337_e, var0.field_72339_c, var1);
      col(var4, var0.field_72336_d, var0.field_72337_e, var0.field_72334_f, var1);
      col(var4, var0.field_72336_d, var0.field_72338_b, var0.field_72334_f, var2);
      var3.func_78381_a();
      GlStateManager.func_179129_p();
   }

   public static void ring(double var0, double var2, double var4, double var6, int var8, float var9) {
      ring(var0, var2, var4, var6, var8, var9, true);
   }

   public static void ring(double var0, double var2, double var4, double var6, int var8, float var9, boolean var10) {
      float var11 = MathHelper.func_76131_a((float)(8.0 / Math.max(Math.sqrt(var0 * var0 + var2 * var2 + var4 * var4), 0.001)), 0.25F, 1.0F);

      for (int var12 = var10 ? 0 : 1; var12 < 2; var12++) {
         GL11.glLineWidth((var12 == 0 ? 5.0F : 1.6F) * var11);
         int var13 = withAlpha(var8, Math.round((var12 == 0 ? 64 : 242) * var9));
         Tessellator var14 = Tessellator.func_178181_a();
         WorldRenderer var15 = var14.func_178180_c();
         var15.func_181668_a(2, DefaultVertexFormats.field_181706_f);

         for (int var16 = 0; var16 < 48; var16++) {
            double var17 = var16 * Math.PI * 2.0 / 48.0;
            col(var15, var0 + Math.cos(var17) * var6, var2, var4 + Math.sin(var17) * var6, var13);
         }

         var14.func_78381_a();
      }
   }

   public static void path(double[][] var0, int[] var1, float var2) {
      if (var0.length >= 2) {
         for (int var3 = 0; var3 < 2; var3++) {
            GL11.glLineWidth(var3 == 0 ? 5.0F : 1.8F);
            Tessellator var4 = Tessellator.func_178181_a();
            WorldRenderer var5 = var4.func_178180_c();
            var5.func_181668_a(3, DefaultVertexFormats.field_181706_f);

            for (int var6 = 0; var6 < var0.length; var6++) {
               int var7 = withAlpha(var1[var6], Math.round((var3 == 0 ? 56 : 240) * var2 * (var1[var6] >>> 24) / 255.0F));
               col(var5, var0[var6][0], var0[var6][1], var0[var6][2], var7);
            }

            var4.func_78381_a();
         }
      }
   }

   private static void edge(WorldRenderer var0, double var1, double var3, double var5, double var7, double var9, double var11, int var13, int var14) {
      col(var0, var1, var3, var5, var13);
      col(var0, var7, var9, var11, var14);
   }

   public static void col(WorldRenderer var0, double var1, double var3, double var5, int var7) {
      var0.func_181662_b(var1, var3, var5).func_181669_b(var7 >> 16 & 0xFF, var7 >> 8 & 0xFF, var7 & 0xFF, var7 >>> 24).func_181675_d();
   }

   public static void capture(Object var0) {
      if (var0 == null || var0 != capturedPass) {
         capture();
         capturedPass = var0;
      }
   }

   public static void matricesInto(Object var0, FloatBuffer var1, FloatBuffer var2, IntBuffer var3) {
      capture(var0);
      ((Buffer)var1).clear();
      ((Buffer)var2).clear();
      ((Buffer)var3).clear();

      for (int var4 = 0; var4 < 16; var4++) {
         var1.put(var4, MODELVIEW.get(var4));
         var2.put(var4, PROJECTION.get(var4));
         var3.put(var4, VIEWPORT.get(var4));
      }
   }

   public static void capture() {
      capturedPass = null;
      ((Buffer)MODELVIEW).clear();
      ((Buffer)PROJECTION).clear();
      ((Buffer)VIEWPORT).clear();
      if (!GameMatrices.copyInto(MODELVIEW, PROJECTION, VIEWPORT)) {
         GL11.glGetFloat(2982, MODELVIEW);
         GL11.glGetFloat(2983, PROJECTION);
         GL11.glGetInteger(2978, VIEWPORT);
      }

      MODELVIEW.get(MV);
      ((Buffer)MODELVIEW).rewind();
      ScaledResolution var0 = new ScaledResolution(Minecraft.func_71410_x());
      scaleFactor = var0.func_78325_e();
      scaledHeight = var0.func_78328_b();
   }

   public static float[] project(double var0, double var2, double var4) {
      double var6 = MV[2] * var0 + MV[6] * var2 + MV[10] * var4 + MV[14];
      if (var6 >= -0.05) {
         return null;
      }

      ((Buffer)SCREEN).clear();
      return !GLU.gluProject((float)var0, (float)var2, (float)var4, MODELVIEW, PROJECTION, VIEWPORT, SCREEN)
         ? null
         : new float[]{SCREEN.get(0) / scaleFactor, scaledHeight - SCREEN.get(1) / scaleFactor};
   }

   public static float[] projectBox(AxisAlignedBB var0) {
      float var1 = Float.MAX_VALUE;
      float var2 = Float.MAX_VALUE;
      float var3 = -Float.MAX_VALUE;
      float var4 = -Float.MAX_VALUE;
      double[] var5 = new double[]{var0.field_72340_a, var0.field_72336_d};
      double[] var6 = new double[]{var0.field_72338_b, var0.field_72337_e};
      double[] var7 = new double[]{var0.field_72339_c, var0.field_72334_f};

      for (double var11 : var5) {
         for (double var16 : var6) {
            for (double var21 : var7) {
               float[] var23 = project(var11, var16, var21);
               if (var23 == null) {
                  return null;
               }

               var1 = Math.min(var1, var23[0]);
               var2 = Math.min(var2, var23[1]);
               var3 = Math.max(var3, var23[0]);
               var4 = Math.max(var4, var23[1]);
            }
         }
      }

      return new float[]{var1, var2, var3, var4};
   }

   public static boolean projectInto(double var0, double var2, double var4, float[] var6) {
      double var7 = MV[2] * var0 + MV[6] * var2 + MV[10] * var4 + MV[14];
      if (var7 >= -0.05) {
         return false;
      }

      ((Buffer)SCREEN).clear();
      if (!GLU.gluProject((float)var0, (float)var2, (float)var4, MODELVIEW, PROJECTION, VIEWPORT, SCREEN)) {
         return false;
      }

      var6[0] = SCREEN.get(0) / scaleFactor;
      var6[1] = scaledHeight - SCREEN.get(1) / scaleFactor;
      return true;
   }

   public static boolean projectBoxInto(AxisAlignedBB var0, float[] var1) {
      float var2 = Float.MAX_VALUE;
      float var3 = Float.MAX_VALUE;
      float var4 = -Float.MAX_VALUE;
      float var5 = -Float.MAX_VALUE;
      float[] var6 = PROJECT_TMP;

      for (int var7 = 0; var7 < 8; var7++) {
         double var8 = (var7 & 1) == 0 ? var0.field_72340_a : var0.field_72336_d;
         double var10 = (var7 & 2) == 0 ? var0.field_72338_b : var0.field_72337_e;
         double var12 = (var7 & 4) == 0 ? var0.field_72339_c : var0.field_72334_f;
         if (!projectInto(var8, var10, var12, var6)) {
            return false;
         }

         if (var6[0] < var2) {
            var2 = var6[0];
         }

         if (var6[1] < var3) {
            var3 = var6[1];
         }

         if (var6[0] > var4) {
            var4 = var6[0];
         }

         if (var6[1] > var5) {
            var5 = var6[1];
         }
      }

      var1[0] = var2;
      var1[1] = var3;
      var1[2] = var4;
      var1[3] = var5;
      return true;
   }
}
