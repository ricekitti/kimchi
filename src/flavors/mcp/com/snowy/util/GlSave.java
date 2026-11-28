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
         GlStateManager.enableLighting();
      } else {
         GlStateManager.disableLighting();
      }

      if (this.blend) {
         GlStateManager.enableBlend();
      } else {
         GlStateManager.disableBlend();
      }

      if (this.depth) {
         GlStateManager.enableDepth();
      } else {
         GlStateManager.disableDepth();
      }

      GlStateManager.depthMask(this.depthMask);
      if (this.texture) {
         GlStateManager.enableTexture2D();
      } else {
         GlStateManager.disableTexture2D();
      }

      if (this.cull) {
         GlStateManager.enableCull();
      } else {
         GlStateManager.disableCull();
      }

      if (this.alpha) {
         GlStateManager.enableAlpha();
      } else {
         GlStateManager.disableAlpha();
      }

      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
   }
}
