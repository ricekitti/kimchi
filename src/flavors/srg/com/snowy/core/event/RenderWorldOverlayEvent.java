package com.snowy.core.event;

import net.minecraft.client.gui.ScaledResolution;

public final class RenderWorldOverlayEvent extends Event {
   public final float partialTicks;
   public final ScaledResolution resolution;

   public RenderWorldOverlayEvent(float var1, ScaledResolution var2) {
      this.partialTicks = var1;
      this.resolution = var2;
   }
}
