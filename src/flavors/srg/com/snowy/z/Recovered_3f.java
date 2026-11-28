package com.snowy.z;

import com.snowy.core.event.RenderGameOverlayEvent;
import com.snowy.core.event.SubscribeEvent;

public final class Recovered_3f {
   private final Recovered_3x overlayManager;

   public Recovered_3f(Recovered_3x var1) {
      this.overlayManager = var1;
   }

   @SubscribeEvent(priority = -1000)
   public void onRenderOverlay(RenderGameOverlayEvent.Post var1) {
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL) {
         g.render(this.overlayManager);
      }
   }
}
