package com.snowy.script;

import org.lwjgl.opengl.GL11;

public class gl {
   private gl() {
   }

   public static void push() {
      bfl.E();
   }

   public static void pop() {
      bfl.F();
   }

   public static void translate(float var0, float var1, float var2) {
      bfl.b(var0, var1, var2);
   }

   public static void scale(float var0, float var1, float var2) {
      bfl.a(var0, var1, var2);
   }

   public static void rotate(float var0, float var1, float var2, float var3) {
      bfl.b(var0, var1, var2, var3);
   }

   public static void color(float var0, float var1, float var2, float var3) {
      bfl.c(var0, var1, var2, var3);
   }

   public static void resetColor() {
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
   }

   public static void texture2d(boolean var0) {
      if (var0) {
         bfl.w();
      } else {
         bfl.x();
      }
   }

   public static void blend(boolean var0) {
      if (var0) {
         bfl.l();
         bfl.a(770, 771, 1, 0);
      } else {
         bfl.k();
      }
   }

   public static void alpha(boolean var0) {
      if (var0) {
         bfl.d();
      } else {
         bfl.c();
      }
   }

   public static void depth(boolean var0) {
      if (var0) {
         bfl.j();
      } else {
         bfl.i();
      }
   }

   public static void depthMask(boolean var0) {
      bfl.a(var0);
   }

   public static void cull(boolean var0) {
      if (var0) {
         bfl.o();
      } else {
         bfl.p();
      }
   }

   public static void lighting(boolean var0) {
      if (var0) {
         bfl.e();
      } else {
         bfl.f();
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
         avc.c();
      } else {
         avc.b();
      }
   }

   public static void disableItemLighting() {
      avc.a();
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
      ave.A().P().a(new jy(var0));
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
