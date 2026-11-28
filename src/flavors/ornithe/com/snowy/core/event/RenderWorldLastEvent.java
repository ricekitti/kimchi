package com.snowy.core.event;

public final class RenderWorldLastEvent extends Event {
   public final float partialTicks;

   public RenderWorldLastEvent(float var1) {
      this.partialTicks = var1;
   }
}
