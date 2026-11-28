package com.snowy.core.event;

import net.minecraft.unmapped.C_43718703;

public final class RenderWorldOverlayEvent extends Event {
   public final float partialTicks;
   public final C_43718703 resolution;

   public RenderWorldOverlayEvent(float var1, C_43718703 var2) {
      this.partialTicks = var1;
      this.resolution = var2;
   }
}
