package com.snowy.z;

import com.snowy.core.event.RenderGameOverlayEvent;
import com.snowy.core.event.SubscribeEvent;

public final class Recovered_3g {
   private final Recovered_3b overlayManager;

   public Recovered_3g(Recovered_3b var1) {
      this.overlayManager = var1;
   }

   @SubscribeEvent(priority = -1000)
   public void onRenderOverlay(RenderGameOverlayEvent.Post var1) {
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL) {
         Recovered_3p.render(this.overlayManager);
      }
   }
}
