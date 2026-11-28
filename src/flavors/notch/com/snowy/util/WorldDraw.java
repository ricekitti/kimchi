package com.snowy.util;

import com.snowy.gui.Theme;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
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
      return var0 & 16777215 | ns.a(var1, 0, 255) << 24;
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
      bfl.E();
      bfl.x();
      bfl.f();
      bfl.l();
      bfl.a(770, 771, 1, 0);
      if (var0) {
         bfl.i();
      }

      bfl.a(false);
      bfl.p();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      GL11.glShadeModel(7425);
      GL11.glEnable(2848);
      GL11.glHint(3154, 4354);
   }

   public static void end() {
      GL11.glDisable(2848);
      GL11.glShadeModel(7424);
      bfl.o();
      GL11.glLineWidth(1.0F);
      bfl.a(true);
      bfl.j();
      bfl.k();
      bfl.w();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      bfl.F();
   }

   public static double[] at(pk var0, float var1) {
      biu var2 = ave.A().af();
      return new double[]{var0.P + (var0.s - var0.P) * var1 - var2.h, var0.Q + (var0.t - var0.Q) * var1 - var2.i, var0.R + (var0.u - var0.R) * var1 - var2.j};
   }

   public static void atInto(pk var0, float var1, double[] var2) {
      biu var3 = ave.A().af();
      var2[0] = var0.P + (var0.s - var0.P) * var1 - var3.h;
      var2[1] = var0.Q + (var0.t - var0.Q) * var1 - var3.i;
      var2[2] = var0.R + (var0.u - var0.R) * var1 - var3.j;
   }

   public static aug box(pk var0, float var1, double var2) {
      double[] var4 = at(var0, var1);
      aug var5 = var0.aR();
      return new aug(
         var5.a - var0.s + var4[0] - var2,
         var5.b - var0.t + var4[1] - var2 * 0.5,
         var5.c - var0.u + var4[2] - var2,
         var5.d - var0.s + var4[0] + var2,
         var5.e - var0.t + var4[1] + var2,
         var5.f - var0.u + var4[2] + var2
      );
   }

   public static aug relative(aug var0) {
      biu var1 = ave.A().af();
      return var0.c(-var1.h, -var1.i, -var1.j);
   }

   public static float widthScale(aug var0) {
      double var1 = (var0.a + var0.d) / 2.0;
      double var3 = (var0.b + var0.e) / 2.0;
      double var5 = (var0.c + var0.f) / 2.0;
      double var7 = Math.sqrt(var1 * var1 + var3 * var3 + var5 * var5);
      return ns.a((float)(8.0 / Math.max(var7, 0.001)), 0.25F, 1.0F);
   }

   public static void glowBox(aug var0, int var1, int var2, float var3) {
      box(var0, var1, var2, var3, true);
   }

   public static void box(aug var0, int var1, int var2, float var3, boolean var4) {
      float var5 = widthScale(var0);
      if (var4) {
         outline(var0, withAlpha(var1, Math.round(64.0F * var3)), withAlpha(var2, Math.round(64.0F * var3)), 5.0F * var5);
      }

      outline(var0, withAlpha(var1, Math.round(242.0F * var3)), withAlpha(var2, Math.round(242.0F * var3)), (var4 ? 1.6F : 2.0F) * var5);
   }

   public static void outline(aug var0, int var1, int var2, float var3) {
      GL11.glLineWidth(var3);
      bfx var4 = bfx.a();
      bfd var5 = var4.c();
      var5.a(1, bms.f);
      edge(var5, var0.a, var0.b, var0.c, var0.d, var0.b, var0.c, var2, var2);
      edge(var5, var0.d, var0.b, var0.c, var0.d, var0.b, var0.f, var2, var2);
      edge(var5, var0.d, var0.b, var0.f, var0.a, var0.b, var0.f, var2, var2);
      edge(var5, var0.a, var0.b, var0.f, var0.a, var0.b, var0.c, var2, var2);
      edge(var5, var0.a, var0.e, var0.c, var0.d, var0.e, var0.c, var1, var1);
      edge(var5, var0.d, var0.e, var0.c, var0.d, var0.e, var0.f, var1, var1);
      edge(var5, var0.d, var0.e, var0.f, var0.a, var0.e, var0.f, var1, var1);
      edge(var5, var0.a, var0.e, var0.f, var0.a, var0.e, var0.c, var1, var1);
      edge(var5, var0.a, var0.b, var0.c, var0.a, var0.e, var0.c, var2, var1);
      edge(var5, var0.d, var0.b, var0.c, var0.d, var0.e, var0.c, var2, var1);
      edge(var5, var0.d, var0.b, var0.f, var0.d, var0.e, var0.f, var2, var1);
      edge(var5, var0.a, var0.b, var0.f, var0.a, var0.e, var0.f, var2, var1);
      var4.b();
   }

   public static void fill(aug var0, int var1, int var2) {
      bfl.o();
      bfx var3 = bfx.a();
      bfd var4 = var3.c();
      var4.a(7, bms.f);
      col(var4, var0.a, var0.b, var0.c, var2);
      col(var4, var0.d, var0.b, var0.c, var2);
      col(var4, var0.d, var0.b, var0.f, var2);
      col(var4, var0.a, var0.b, var0.f, var2);
      col(var4, var0.a, var0.e, var0.f, var1);
      col(var4, var0.d, var0.e, var0.f, var1);
      col(var4, var0.d, var0.e, var0.c, var1);
      col(var4, var0.a, var0.e, var0.c, var1);
      col(var4, var0.a, var0.b, var0.c, var2);
      col(var4, var0.a, var0.e, var0.c, var1);
      col(var4, var0.d, var0.e, var0.c, var1);
      col(var4, var0.d, var0.b, var0.c, var2);
      col(var4, var0.a, var0.b, var0.f, var2);
      col(var4, var0.d, var0.b, var0.f, var2);
      col(var4, var0.d, var0.e, var0.f, var1);
      col(var4, var0.a, var0.e, var0.f, var1);
      col(var4, var0.a, var0.b, var0.c, var2);
      col(var4, var0.a, var0.b, var0.f, var2);
      col(var4, var0.a, var0.e, var0.f, var1);
      col(var4, var0.a, var0.e, var0.c, var1);
      col(var4, var0.d, var0.b, var0.c, var2);
      col(var4, var0.d, var0.e, var0.c, var1);
      col(var4, var0.d, var0.e, var0.f, var1);
      col(var4, var0.d, var0.b, var0.f, var2);
      var3.b();
      bfl.p();
   }

   public static void ring(double var0, double var2, double var4, double var6, int var8, float var9) {
      ring(var0, var2, var4, var6, var8, var9, true);
   }

   public static void ring(double var0, double var2, double var4, double var6, int var8, float var9, boolean var10) {
      float var11 = ns.a((float)(8.0 / Math.max(Math.sqrt(var0 * var0 + var2 * var2 + var4 * var4), 0.001)), 0.25F, 1.0F);

      for (int var12 = var10 ? 0 : 1; var12 < 2; var12++) {
         GL11.glLineWidth((var12 == 0 ? 5.0F : 1.6F) * var11);
         int var13 = withAlpha(var8, Math.round((var12 == 0 ? 64 : 242) * var9));
         bfx var14 = bfx.a();
         bfd var15 = var14.c();
         var15.a(2, bms.f);

         for (int var16 = 0; var16 < 48; var16++) {
            double var17 = var16 * Math.PI * 2.0 / 48.0;
            col(var15, var0 + Math.cos(var17) * var6, var2, var4 + Math.sin(var17) * var6, var13);
         }

         var14.b();
      }
   }

   public static void path(double[][] var0, int[] var1, float var2) {
      if (var0.length >= 2) {
         for (int var3 = 0; var3 < 2; var3++) {
            GL11.glLineWidth(var3 == 0 ? 5.0F : 1.8F);
            bfx var4 = bfx.a();
            bfd var5 = var4.c();
            var5.a(3, bms.f);

            for (int var6 = 0; var6 < var0.length; var6++) {
               int var7 = withAlpha(var1[var6], Math.round((var3 == 0 ? 56 : 240) * var2 * (var1[var6] >>> 24) / 255.0F));
               col(var5, var0[var6][0], var0[var6][1], var0[var6][2], var7);
            }

            var4.b();
         }
      }
   }

   private static void edge(bfd var0, double var1, double var3, double var5, double var7, double var9, double var11, int var13, int var14) {
      col(var0, var1, var3, var5, var13);
      col(var0, var7, var9, var11, var14);
   }

   public static void col(bfd var0, double var1, double var3, double var5, int var7) {
      var0.b(var1, var3, var5).b(var7 >> 16 & 0xFF, var7 >> 8 & 0xFF, var7 & 0xFF, var7 >>> 24).d();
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
      avr var0 = new avr(ave.A());
      scaleFactor = var0.e();
      scaledHeight = var0.b();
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

   public static float[] projectBox(aug var0) {
      float var1 = Float.MAX_VALUE;
      float var2 = Float.MAX_VALUE;
      float var3 = -Float.MAX_VALUE;
      float var4 = -Float.MAX_VALUE;
      double[] var5 = new double[]{var0.a, var0.d};
      double[] var6 = new double[]{var0.b, var0.e};
      double[] var7 = new double[]{var0.c, var0.f};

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

   public static boolean projectBoxInto(aug var0, float[] var1) {
      float var2 = Float.MAX_VALUE;
      float var3 = Float.MAX_VALUE;
      float var4 = -Float.MAX_VALUE;
      float var5 = -Float.MAX_VALUE;
      float[] var6 = PROJECT_TMP;

      for (int var7 = 0; var7 < 8; var7++) {
         double var8 = (var7 & 1) == 0 ? var0.a : var0.d;
         double var10 = (var7 & 2) == 0 ? var0.b : var0.e;
         double var12 = (var7 & 4) == 0 ? var0.c : var0.f;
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
