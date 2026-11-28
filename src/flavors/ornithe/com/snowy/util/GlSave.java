package com.snowy.util;

import net.minecraft.unmapped.C_37925375;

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
         C_37925375.m_58735801();
      } else {
         C_37925375.m_04437956();
      }

      if (this.blend) {
         C_37925375.m_94088189();
      } else {
         C_37925375.m_72824863();
      }

      if (this.depth) {
         C_37925375.m_62426402();
      } else {
         C_37925375.m_21251773();
      }

      C_37925375.m_94091499(this.depthMask);
      if (this.texture) {
         C_37925375.m_33736929();
      } else {
         C_37925375.m_52015173();
      }

      if (this.cull) {
         C_37925375.m_15324905();
      } else {
         C_37925375.m_96682108();
      }

      if (this.alpha) {
         C_37925375.m_65692258();
      } else {
         C_37925375.m_34926523();
      }

      C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
   }
}
