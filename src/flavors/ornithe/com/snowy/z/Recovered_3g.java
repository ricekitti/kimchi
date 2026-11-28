package com.snowy.z;

import com.snowy.core.event.RenderGameOverlayEvent;
import com.snowy.core.event.SubscribeEvent;

public final class Recovered_3g {
   private final Recovered_41 overlayManager;

   public Recovered_3g(Recovered_41 var1) {
      this.overlayManager = var1;
   }

   @SubscribeEvent(priority = -1000)
   public void onRenderOverlay(RenderGameOverlayEvent.Post var1) {
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL) {
         h.render(this.overlayManager);
      }
   }
}
