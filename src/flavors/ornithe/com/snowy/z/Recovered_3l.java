package com.snowy.z;

import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import net.minecraft.client.Minecraft;

public final class Recovered_3l {
   private final Recovered_41 overlayManager;

   public Recovered_3l(Recovered_41 var1) {
      this.overlayManager = var1;
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END) {
         if (Minecraft.m_20213497().f_28396371 != null && Minecraft.m_20213497().f_26407825 != null) {
            this.overlayManager.tick();
         }
      }
   }
}
