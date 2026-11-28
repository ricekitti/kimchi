package com.snowy.script;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class gl {
   private gl() {
   }

   public static void push() {
      GlStateManager.pushMatrix();
   }

   public static void pop() {
      GlStateManager.popMatrix();
   }

   public static void translate(float var0, float var1, float var2) {
      GlStateManager.translate(var0, var1, var2);
   }

   public static void scale(float var0, float var1, float var2) {
      GlStateManager.scale(var0, var1, var2);
   }

   public static void rotate(float var0, float var1, float var2, float var3) {
      GlStateManager.rotate(var0, var1, var2, var3);
   }

   public static void color(float var0, float var1, float var2, float var3) {
      GlStateManager.color(var0, var1, var2, var3);
   }

   public static void resetColor() {
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
   }

   public static void texture2d(boolean var0) {
      if (var0) {
         GlStateManager.enableTexture2D();
      } else {
         GlStateManager.disableTexture2D();
      }
   }

   public static void blend(boolean var0) {
      if (var0) {
         GlStateManager.enableBlend();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      } else {
         GlStateManager.disableBlend();
      }
   }

   public static void alpha(boolean var0) {
      if (var0) {
         GlStateManager.enableAlpha();
      } else {
         GlStateManager.disableAlpha();
      }
   }

   public static void depth(boolean var0) {
      if (var0) {
         GlStateManager.enableDepth();
      } else {
         GlStateManager.disableDepth();
      }
   }

   public static void depthMask(boolean var0) {
      GlStateManager.depthMask(var0);
   }

   public static void cull(boolean var0) {
      if (var0) {
         GlStateManager.enableCull();
      } else {
         GlStateManager.disableCull();
      }
   }

   public static void lighting(boolean var0) {
      if (var0) {
         GlStateManager.enableLighting();
      } else {
         GlStateManager.disableLighting();
      }
   }

   public static void lineSmooth(boolean var0) {
      if (var0) {
         GL11.glEnable(2848);
      } else {
         GL11.glDisable(2848);
      }
   }

   public static void lineWidth(float var0) {
      GL11.glLineWidth(var0);
   }

   public static void enable(int var0) {
      GL11.glEnable(var0);
   }

   public static void disable(int var0) {
      GL11.glDisable(var0);
   }

   public static void enableItemLighting(boolean var0) {
      if (var0) {
         RenderHelper.enableGUIStandardItemLighting();
      } else {
         RenderHelper.enableStandardItemLighting();
      }
   }

   public static void disableItemLighting() {
      RenderHelper.disableStandardItemLighting();
   }

   public static void scissor(boolean var0) {
      if (var0) {
         GL11.glEnable(3089);
      } else {
         GL11.glDisable(3089);
      }
   }

   public static void scissor(int var0, int var1, int var2, int var3) {
      GL11.glScissor(var0, var1, var2, var3);
   }

   public static void bindTexture(String var0) {
      Minecraft.getMinecraft().getTextureManager().bindTexture(new ResourceLocation(var0));
   }

   public static void begin(int var0) {
      GL11.glBegin(var0);
   }

   public static void end() {
      GL11.glEnd();
   }

   public static void vertex2(float var0, float var1) {
      GL11.glVertex2f(var0, var1);
   }

   public static void vertex3(float var0, float var1, float var2) {
      GL11.glVertex3f(var0, var1, var2);
   }

   public static void texCoord2(float var0, float var1) {
      GL11.glTexCoord2f(var0, var1);
   }

   public static void normal(float var0, float var1, float var2) {
      GL11.glNormal3f(var0, var1, var2);
   }
}
