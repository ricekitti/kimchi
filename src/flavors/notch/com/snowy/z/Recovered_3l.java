package com.snowy.z;

import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;

public final class Recovered_3l {
   private final Recovered_3y overlayManager;

   public Recovered_3l(Recovered_3y var1) {
      this.overlayManager = var1;
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END) {
         if (ave.A().h != null && ave.A().f != null) {
            this.overlayManager.tick();
         }
      }
   }
}
