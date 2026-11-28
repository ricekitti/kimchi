package com.snowy.gui.render;

import java.nio.Buffer;
import java.nio.IntBuffer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.shader.Framebuffer;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public final class Fbo {
   private static final int FRAMEBUFFER_BINDING = 36006;
   private static final IntBuffer VIEWPORT = BufferUtils.createIntBuffer(16);
   private Framebuffer fb;
   private int width;
   private int height;
   private boolean depth;

   public static int[] target() {
      ((Buffer)VIEWPORT).clear();
      GL11.glGetInteger(2978, VIEWPORT);
      return new int[]{GL11.glGetInteger(36006), VIEWPORT.get(0), VIEWPORT.get(1), VIEWPORT.get(2), VIEWPORT.get(3)};
   }

   public static void restore(int[] var0) {
      OpenGlHelper.glBindFramebuffer(OpenGlHelper.GL_FRAMEBUFFER, var0[0]);
      GlStateManager.viewport(var0[1], var0[2], var0[3], var0[4]);
   }

   public void resize(int var1, int var2) {
      this.resize(var1, var2, false);
   }

   public void resize(int var1, int var2, boolean var3) {
      var1 = Math.max(1, var1);
      var2 = Math.max(1, var2);
      if (this.fb == null || this.depth != var3 || this.width != var1 || this.height != var2) {
         int[] var4 = target();

         try {
            if (this.fb != null && this.depth == var3) {
               this.fb.createBindFramebuffer(var1, var2);
               this.fb.setFramebufferFilter(9729);
               this.width = var1;
               this.height = var2;
            } else {
               if (this.fb != null) {
                  this.fb.deleteFramebuffer();
               }

               this.fb = new Framebuffer(var1, var2, var3);
               this.fb.setFramebufferFilter(9729);
               this.width = var1;
               this.height = var2;
               this.depth = var3;
            }
         } finally {
            restore(var4);
         }
      }
   }

   public void bind(boolean var1) {
      this.fb.bindFramebuffer(true);
      if (var1) {
         GL11.glClearColor(0.0F, 0.0F, 0.0F, 0.0F);
         GL11.glClear(16384 | (this.depth ? 256 : 0));
      }
   }

   public int texture() {
      return this.fb.framebufferTexture;
   }

   public int width() {
      return this.width;
   }

   public int height() {
      return this.height;
   }

   public boolean exists() {
      return this.fb != null;
   }

   public void delete() {
      if (this.fb != null) {
         int[] var1 = target();

         try {
            this.fb.deleteFramebuffer();
         } finally {
            restore(var1);
         }

         this.fb = null;
      }

      this.width = 0;
      this.height = 0;
   }
}
