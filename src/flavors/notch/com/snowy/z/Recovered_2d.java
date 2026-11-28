package com.snowy.z;

import com.snowy.core.event.EntityJoinWorldEvent;
import com.snowy.core.event.SubscribeEvent;

public final class Recovered_2d {
   private final Recovered_3y overlayManager;

   public Recovered_2d(Recovered_3y var1) {
      this.overlayManager = var1;
   }

   @SubscribeEvent
   public void onEntityJoinWorld(EntityJoinWorldEvent var1) {
      if (var1.entity instanceof bew) {
         this.overlayManager.onWorldJoin();
         this.overlayManager.onEnable();
      }
   }
}
