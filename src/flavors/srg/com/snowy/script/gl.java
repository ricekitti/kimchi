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
      GlStateManager.func_179094_E();
   }

   public static void pop() {
      GlStateManager.func_179121_F();
   }

   public static void translate(float var0, float var1, float var2) {
      GlStateManager.func_179109_b(var0, var1, var2);
   }

   public static void scale(float var0, float var1, float var2) {
      GlStateManager.func_179152_a(var0, var1, var2);
   }

   public static void rotate(float var0, float var1, float var2, float var3) {
      GlStateManager.func_179114_b(var0, var1, var2, var3);
   }

   public static void color(float var0, float var1, float var2, float var3) {
      GlStateManager.func_179131_c(var0, var1, var2, var3);
   }

   public static void resetColor() {
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
   }

   public static void texture2d(boolean var0) {
      if (var0) {
         GlStateManager.func_179098_w();
      } else {
         GlStateManager.func_179090_x();
      }
   }

   public static void blend(boolean var0) {
      if (var0) {
         GlStateManager.func_179147_l();
         GlStateManager.func_179120_a(770, 771, 1, 0);
      } else {
         GlStateManager.func_179084_k();
      }
   }

   public static void alpha(boolean var0) {
      if (var0) {
         GlStateManager.func_179141_d();
      } else {
         GlStateManager.func_179118_c();
      }
   }

   public static void depth(boolean var0) {
      if (var0) {
         GlStateManager.func_179126_j();
      } else {
         GlStateManager.func_179097_i();
      }
   }

   public static void depthMask(boolean var0) {
      GlStateManager.func_179132_a(var0);
   }

   public static void cull(boolean var0) {
      if (var0) {
         GlStateManager.func_179089_o();
      } else {
         GlStateManager.func_179129_p();
      }
   }

   public static void lighting(boolean var0) {
      if (var0) {
         GlStateManager.func_179145_e();
      } else {
         GlStateManager.func_179140_f();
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
         RenderHelper.func_74520_c();
      } else {
         RenderHelper.func_74519_b();
      }
   }

   public static void disableItemLighting() {
      RenderHelper.func_74518_a();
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
      Minecraft.func_71410_x().func_110434_K().func_110577_a(new ResourceLocation(var0));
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
