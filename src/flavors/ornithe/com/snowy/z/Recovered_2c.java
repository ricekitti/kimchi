package com.snowy.z;

import com.snowy.core.event.EntityJoinWorldEvent;
import com.snowy.core.event.SubscribeEvent;
import net.minecraft.unmapped.C_57778754;

public final class Recovered_2c {
   private final Recovered_41 overlayManager;

   public Recovered_2c(Recovered_41 var1) {
      this.overlayManager = var1;
   }

   @SubscribeEvent
   public void onEntityJoinWorld(EntityJoinWorldEvent var1) {
      if (var1.entity instanceof C_57778754) {
         this.overlayManager.onWorldJoin();
         this.overlayManager.onEnable();
      }
   }
}
