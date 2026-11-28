package com.snowy.z;

import com.snowy.core.event.EntityJoinWorldEvent;
import com.snowy.core.event.SubscribeEvent;
import net.minecraft.client.entity.EntityPlayerSP;

public final class Recovered_3i {
   private final Recovered_3b overlayManager;

   public Recovered_3i(Recovered_3b var1) {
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
