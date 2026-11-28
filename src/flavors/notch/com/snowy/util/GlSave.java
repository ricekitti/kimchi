package com.snowy.util;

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
         bfl.e();
      } else {
         bfl.f();
      }

      if (this.blend) {
         bfl.l();
      } else {
         bfl.k();
      }

      if (this.depth) {
         bfl.j();
      } else {
         bfl.i();
      }

      bfl.a(this.depthMask);
      if (this.texture) {
         bfl.w();
      } else {
         bfl.x();
      }

      if (this.cull) {
         bfl.o();
      } else {
         bfl.p();
      }

      if (this.alpha) {
         bfl.d();
      } else {
         bfl.c();
      }

      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
   }
}
