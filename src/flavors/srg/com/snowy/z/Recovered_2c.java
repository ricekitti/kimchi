package com.snowy.z;

import com.snowy.core.event.EntityJoinWorldEvent;
import com.snowy.core.event.SubscribeEvent;
import net.minecraft.client.entity.EntityPlayerSP;

public final class Recovered_2c {
   private final Recovered_3x overlayManager;

   public Recovered_2c(Recovered_3x var1) {
      this.overlayManager = var1;
   }

   @SubscribeEvent
   public void onEntityJoinWorld(EntityJoinWorldEvent var1) {
      if (var1.entity instanceof EntityPlayerSP) {
         this.overlayManager.onWorldJoin();
         this.overlayManager.onEnable();
      }
   }
}
