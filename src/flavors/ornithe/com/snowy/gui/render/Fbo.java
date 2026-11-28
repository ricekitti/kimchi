package com.snowy.gui.render;

import java.nio.Buffer;
import java.nio.IntBuffer;
import net.minecraft.unmapped.C_06196994;
import net.minecraft.unmapped.C_16155876;
import net.minecraft.unmapped.C_37925375;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public final class Fbo {
   private static final int FRAMEBUFFER_BINDING = 36006;
   private static final IntBuffer VIEWPORT = BufferUtils.createIntBuffer(16);
   private C_06196994 fb;
   private int width;
   private int height;
   private boolean depth;

   public static int[] target() {
      ((Buffer)VIEWPORT).clear();
      GL11.glGetInteger(2978, VIEWPORT);
      return new int[]{GL11.glGetInteger(36006), VIEWPORT.get(0), VIEWPORT.get(1), VIEWPORT.get(2), VIEWPORT.get(3)};
   }

   public static void restore(int[] var0) {
      C_16155876.m_06725793(C_16155876.f_84571442, var0[0]);
      C_37925375.m_22122865(var0[1], var0[2], var0[3], var0[4]);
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
               this.fb.m_30370457(var1, var2);
               this.fb.m_03839693(9729);
               this.width = var1;
               this.height = var2;
            } else {
               if (this.fb != null) {
                  this.fb.m_31065883();
               }

               this.fb = new C_06196994(var1, var2, var3);
               this.fb.m_03839693(9729);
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
      this.fb.m_33031986(true);
      if (var1) {
         GL11.glClearColor(0.0F, 0.0F, 0.0F, 0.0F);
         GL11.glClear(16384 | (this.depth ? 256 : 0));
      }
   }

   public int texture() {
      return this.fb.f_20238287;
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
            this.fb.m_31065883();
         } finally {
            restore(var1);
         }

         this.fb = null;
      }

      this.width = 0;
      this.height = 0;
   }
}
