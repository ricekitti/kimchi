package com.snowy.gui.render;

import net.minecraft.client.renderer.OpenGlHelper;
import org.lwjgl.opengl.ContextCapabilities;
import org.lwjgl.opengl.GLContext;

public final class RenderSupport {
   private static Boolean shaders;
   private static Boolean framebuffers;

   private RenderSupport() {
   }

   public static boolean shaders() {
      if (shaders == null) {
         shaders = probeShaders();
      }

      return shaders;
   }

   public static boolean framebuffers() {
      if (framebuffers == null) {
         framebuffers = probeFramebuffers();
      }

      return framebuffers;
   }

   public static boolean available() {
      return shaders() && framebuffers();
   }

   private static boolean probeShaders() {
      try {
         if (!OpenGlHelper.shadersSupported) {
            return false;
         }

         ContextCapabilities var0 = GLContext.getCapabilities();
         return var0.OpenGL20 || var0.GL_ARB_shader_objects && var0.GL_ARB_vertex_shader && var0.GL_ARB_fragment_shader;
      } catch (Throwable var1) {
         return false;
      }
   }

   private static boolean probeFramebuffers() {
      try {
         if (!OpenGlHelper.isFramebufferEnabled()) {
            return false;
         }

         ContextCapabilities var0 = GLContext.getCapabilities();
         return var0.OpenGL30 || var0.GL_ARB_framebuffer_object || var0.GL_EXT_framebuffer_object;
      } catch (Throwable var1) {
         return false;
      }
   }
}
