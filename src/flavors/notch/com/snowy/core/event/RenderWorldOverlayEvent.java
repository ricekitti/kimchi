package com.snowy.core.event;

public final class RenderWorldOverlayEvent extends Event {
   public final float partialTicks;
   public final avr resolution;

   public RenderWorldOverlayEvent(float var1, avr var2) {
      this.partialTicks = var1;
      this.resolution = var2;
   }
}
