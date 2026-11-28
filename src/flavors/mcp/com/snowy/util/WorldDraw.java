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
      return var0 & 16777215 | MathHelper.clamp_int(var1, 0, 255) << 24;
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
      GlStateManager.pushMatrix();
      GlStateManager.disableTexture2D();
      GlStateManager.disableLighting();
      GlStateManager.enableBlend();
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      if (var0) {
         GlStateManager.disableDepth();
      }

      GlStateManager.depthMask(false);
      GlStateManager.disableCull();
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      GL11.glShadeModel(7425);
      GL11.glEnable(2848);
      GL11.glHint(3154, 4354);
   }

   public static void end() {
      GL11.glDisable(2848);
      GL11.glShadeModel(7424);
      GlStateManager.enableCull();
      GL11.glLineWidth(1.0F);
      GlStateManager.depthMask(true);
      GlStateManager.enableDepth();
      GlStateManager.disableBlend();
      GlStateManager.enableTexture2D();
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.popMatrix();
   }

   public static double[] at(Entity var0, float var1) {
      RenderManager var2 = Minecraft.getMinecraft().getRenderManager();
      return new double[]{
         var0.lastTickPosX + (var0.posX - var0.lastTickPosX) * var1 - var2.viewerPosX,
         var0.lastTickPosY + (var0.posY - var0.lastTickPosY) * var1 - var2.viewerPosY,
         var0.lastTickPosZ + (var0.posZ - var0.lastTickPosZ) * var1 - var2.viewerPosZ
      };
   }

   public static void atInto(Entity var0, float var1, double[] var2) {
      RenderManager var3 = Minecraft.getMinecraft().getRenderManager();
      var2[0] = var0.lastTickPosX + (var0.posX - var0.lastTickPosX) * var1 - var3.viewerPosX;
      var2[1] = var0.lastTickPosY + (var0.posY - var0.lastTickPosY) * var1 - var3.viewerPosY;
      var2[2] = var0.lastTickPosZ + (var0.posZ - var0.lastTickPosZ) * var1 - var3.viewerPosZ;
   }

   public static AxisAlignedBB box(Entity var0, float var1, double var2) {
      double[] var4 = at(var0, var1);
      AxisAlignedBB var5 = var0.getEntityBoundingBox();
      return new AxisAlignedBB(
         var5.minX - var0.posX + var4[0] - var2,
         var5.minY - var0.posY + var4[1] - var2 * 0.5,
         var5.minZ - var0.posZ + var4[2] - var2,
         var5.maxX - var0.posX + var4[0] + var2,
         var5.maxY - var0.posY + var4[1] + var2,
         var5.maxZ - var0.posZ + var4[2] + var2
      );
   }

   public static AxisAlignedBB relative(AxisAlignedBB var0) {
      RenderManager var1 = Minecraft.getMinecraft().getRenderManager();
      return var0.offset(-var1.viewerPosX, -var1.viewerPosY, -var1.viewerPosZ);
   }

   public static float widthScale(AxisAlignedBB var0) {
      double var1 = (var0.minX + var0.maxX) / 2.0;
      double var3 = (var0.minY + var0.maxY) / 2.0;
      double var5 = (var0.minZ + var0.maxZ) / 2.0;
      double var7 = Math.sqrt(var1 * var1 + var3 * var3 + var5 * var5);
      return MathHelper.clamp_float((float)(8.0 / Math.max(var7, 0.001)), 0.25F, 1.0F);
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
      Tessellator var4 = Tessellator.getInstance();
      WorldRenderer var5 = var4.getWorldRenderer();
      var5.begin(1, DefaultVertexFormats.POSITION_COLOR);
      edge(var5, var0.minX, var0.minY, var0.minZ, var0.maxX, var0.minY, var0.minZ, var2, var2);
      edge(var5, var0.maxX, var0.minY, var0.minZ, var0.maxX, var0.minY, var0.maxZ, var2, var2);
      edge(var5, var0.maxX, var0.minY, var0.maxZ, var0.minX, var0.minY, var0.maxZ, var2, var2);
      edge(var5, var0.minX, var0.minY, var0.maxZ, var0.minX, var0.minY, var0.minZ, var2, var2);
      edge(var5, var0.minX, var0.maxY, var0.minZ, var0.maxX, var0.maxY, var0.minZ, var1, var1);
      edge(var5, var0.maxX, var0.maxY, var0.minZ, var0.maxX, var0.maxY, var0.maxZ, var1, var1);
      edge(var5, var0.maxX, var0.maxY, var0.maxZ, var0.minX, var0.maxY, var0.maxZ, var1, var1);
      edge(var5, var0.minX, var0.maxY, var0.maxZ, var0.minX, var0.maxY, var0.minZ, var1, var1);
      edge(var5, var0.minX, var0.minY, var0.minZ, var0.minX, var0.maxY, var0.minZ, var2, var1);
      edge(var5, var0.maxX, var0.minY, var0.minZ, var0.maxX, var0.maxY, var0.minZ, var2, var1);
      edge(var5, var0.maxX, var0.minY, var0.maxZ, var0.maxX, var0.maxY, var0.maxZ, var2, var1);
      edge(var5, var0.minX, var0.minY, var0.maxZ, var0.minX, var0.maxY, var0.maxZ, var2, var1);
      var4.draw();
   }

   public static void fill(AxisAlignedBB var0, int var1, int var2) {
      GlStateManager.enableCull();
      Tessellator var3 = Tessellator.getInstance();
      WorldRenderer var4 = var3.getWorldRenderer();
      var4.begin(7, DefaultVertexFormats.POSITION_COLOR);
      col(var4, var0.minX, var0.minY, var0.minZ, var2);
      col(var4, var0.maxX, var0.minY, var0.minZ, var2);
      col(var4, var0.maxX, var0.minY, var0.maxZ, var2);
      col(var4, var0.minX, var0.minY, var0.maxZ, var2);
      col(var4, var0.minX, var0.maxY, var0.maxZ, var1);
      col(var4, var0.maxX, var0.maxY, var0.maxZ, var1);
      col(var4, var0.maxX, var0.maxY, var0.minZ, var1);
      col(var4, var0.minX, var0.maxY, var0.minZ, var1);
      col(var4, var0.minX, var0.minY, var0.minZ, var2);
      col(var4, var0.minX, var0.maxY, var0.minZ, var1);
      col(var4, var0.maxX, var0.maxY, var0.minZ, var1);
      col(var4, var0.maxX, var0.minY, var0.minZ, var2);
      col(var4, var0.minX, var0.minY, var0.maxZ, var2);
      col(var4, var0.maxX, var0.minY, var0.maxZ, var2);
      col(var4, var0.maxX, var0.maxY, var0.maxZ, var1);
      col(var4, var0.minX, var0.maxY, var0.maxZ, var1);
      col(var4, var0.minX, var0.minY, var0.minZ, var2);
      col(var4, var0.minX, var0.minY, var0.maxZ, var2);
      col(var4, var0.minX, var0.maxY, var0.maxZ, var1);
      col(var4, var0.minX, var0.maxY, var0.minZ, var1);
      col(var4, var0.maxX, var0.minY, var0.minZ, var2);
      col(var4, var0.maxX, var0.maxY, var0.minZ, var1);
      col(var4, var0.maxX, var0.maxY, var0.maxZ, var1);
      col(var4, var0.maxX, var0.minY, var0.maxZ, var2);
      var3.draw();
      GlStateManager.disableCull();
   }

   public static void ring(double var0, double var2, double var4, double var6, int var8, float var9) {
      ring(var0, var2, var4, var6, var8, var9, true);
   }

   public static void ring(double var0, double var2, double var4, double var6, int var8, float var9, boolean var10) {
      float var11 = MathHelper.clamp_float((float)(8.0 / Math.max(Math.sqrt(var0 * var0 + var2 * var2 + var4 * var4), 0.001)), 0.25F, 1.0F);

      for (int var12 = var10 ? 0 : 1; var12 < 2; var12++) {
         GL11.glLineWidth((var12 == 0 ? 5.0F : 1.6F) * var11);
         int var13 = withAlpha(var8, Math.round((var12 == 0 ? 64 : 242) * var9));
         Tessellator var14 = Tessellator.getInstance();
         WorldRenderer var15 = var14.getWorldRenderer();
         var15.begin(2, DefaultVertexFormats.POSITION_COLOR);

         for (int var16 = 0; var16 < 48; var16++) {
            double var17 = var16 * Math.PI * 2.0 / 48.0;
            col(var15, var0 + Math.cos(var17) * var6, var2, var4 + Math.sin(var17) * var6, var13);
         }

         var14.draw();
      }
   }

   public static void path(double[][] var0, int[] var1, float var2) {
      if (var0.length >= 2) {
         for (int var3 = 0; var3 < 2; var3++) {
            GL11.glLineWidth(var3 == 0 ? 5.0F : 1.8F);
            Tessellator var4 = Tessellator.getInstance();
            WorldRenderer var5 = var4.getWorldRenderer();
            var5.begin(3, DefaultVertexFormats.POSITION_COLOR);

            for (int var6 = 0; var6 < var0.length; var6++) {
               int var7 = withAlpha(var1[var6], Math.round((var3 == 0 ? 56 : 240) * var2 * (var1[var6] >>> 24) / 255.0F));
               col(var5, var0[var6][0], var0[var6][1], var0[var6][2], var7);
            }

            var4.draw();
         }
      }
   }

   private static void edge(WorldRenderer var0, double var1, double var3, double var5, double var7, double var9, double var11, int var13, int var14) {
      col(var0, var1, var3, var5, var13);
      col(var0, var7, var9, var11, var14);
   }

   public static void col(WorldRenderer var0, double var1, double var3, double var5, int var7) {
      var0.pos(var1, var3, var5).color(var7 >> 16 & 0xFF, var7 >> 8 & 0xFF, var7 & 0xFF, var7 >>> 24).endVertex();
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
      ScaledResolution var0 = new ScaledResolution(Minecraft.getMinecraft());
      scaleFactor = var0.getScaleFactor();
      scaledHeight = var0.getScaledHeight();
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
      double[] var5 = new double[]{var0.minX, var0.maxX};
      double[] var6 = new double[]{var0.minY, var0.maxY};
      double[] var7 = new double[]{var0.minZ, var0.maxZ};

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
         double var8 = (var7 & 1) == 0 ? var0.minX : var0.maxX;
         double var10 = (var7 & 2) == 0 ? var0.minY : var0.maxY;
         double var12 = (var7 & 4) == 0 ? var0.minZ : var0.maxZ;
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
