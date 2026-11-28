package com.snowy.script;

import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_14999373;
import net.minecraft.unmapped.C_22168528;
import net.minecraft.unmapped.C_37925375;
import org.lwjgl.opengl.GL11;

public class gl {
   private gl() {
   }

   public static void push() {
      C_37925375.m_55305366();
   }

   public static void pop() {
      C_37925375.m_23590488();
   }

   public static void translate(float var0, float var1, float var2) {
      C_37925375.m_36201038(var0, var1, var2);
   }

   public static void scale(float var0, float var1, float var2) {
      C_37925375.m_77345436(var0, var1, var2);
   }

   public static void rotate(float var0, float var1, float var2, float var3) {
      C_37925375.m_51248307(var0, var1, var2, var3);
   }

   public static void color(float var0, float var1, float var2, float var3) {
      C_37925375.m_64365553(var0, var1, var2, var3);
   }

   public static void resetColor() {
      C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
   }

   public static void texture2d(boolean var0) {
      if (var0) {
         C_37925375.m_33736929();
      } else {
         C_37925375.m_52015173();
      }
   }

   public static void blend(boolean var0) {
      if (var0) {
         C_37925375.m_94088189();
         C_37925375.m_55656894(770, 771, 1, 0);
      } else {
         C_37925375.m_72824863();
      }
   }

   public static void alpha(boolean var0) {
      if (var0) {
         C_37925375.m_65692258();
      } else {
         C_37925375.m_34926523();
      }
   }

   public static void depth(boolean var0) {
      if (var0) {
         C_37925375.m_62426402();
      } else {
         C_37925375.m_21251773();
      }
   }

   public static void depthMask(boolean var0) {
      C_37925375.m_94091499(var0);
   }

   public static void cull(boolean var0) {
      if (var0) {
         C_37925375.m_15324905();
      } else {
         C_37925375.m_96682108();
      }
   }

   public static void lighting(boolean var0) {
      if (var0) {
         C_37925375.m_58735801();
      } else {
         C_37925375.m_04437956();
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
         C_14999373.m_28358909();
      } else {
         C_14999373.m_00064778();
      }
   }

   public static void disableItemLighting() {
      C_14999373.m_94129982();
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
      Minecraft.m_20213497().m_65924382().m_69671809(new C_22168528(var0));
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
