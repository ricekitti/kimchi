package com.snowy.z;

import com.snowy.core.event.RenderGameOverlayEvent;
import com.snowy.core.event.SubscribeEvent;

public final class Recovered_3h {
   private final Recovered_3y overlayManager;

   public Recovered_3h(Recovered_3y var1) {
      this.overlayManager = var1;
   }

   @SubscribeEvent(priority = -1000)
   public void onRenderOverlay(RenderGameOverlayEvent.Post var1) {
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL) {
         j.render(this.overlayManager);
      }
   }
}
