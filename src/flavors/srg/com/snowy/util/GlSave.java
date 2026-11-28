package com.snowy.util;

import net.minecraft.client.renderer.GlStateManager;

public final class GlSave {
   private final boolean lighting = GlCache.lighting();
   private final boolean blend = GlCache.blend();
   private final boolean depth = GlCache.depthTest();
   private final boolean depthMask = GlCache.depthMask();
   private final boolean texture = GlCache.texture2D();
   private final boolean cull = GlCache.cull();
   private final boolean alpha = GlCache.alphaTest();

   private GlSave() {
   }

   public static GlSave capture() {
      return new GlSave();
   }

   public void restore() {
      if (this.lighting) {
         GlStateManager.func_179145_e();
      } else {
         GlStateManager.func_179140_f();
      }

      if (this.blend) {
         GlStateManager.func_179147_l();
      } else {
         GlStateManager.func_179084_k();
      }

      if (this.depth) {
         GlStateManager.func_179126_j();
      } else {
         GlStateManager.func_179097_i();
      }

      GlStateManager.func_179132_a(this.depthMask);
      if (this.texture) {
         GlStateManager.func_179098_w();
      } else {
         GlStateManager.func_179090_x();
      }

      if (this.cull) {
         GlStateManager.func_179089_o();
      } else {
         GlStateManager.func_179129_p();
      }

      if (this.alpha) {
         GlStateManager.func_179141_d();
      } else {
         GlStateManager.func_179118_c();
      }

      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
   }
}
