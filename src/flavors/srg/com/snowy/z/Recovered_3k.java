package com.snowy.z;

import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import net.minecraft.client.Minecraft;

public final class Recovered_3k {
   private final Recovered_3x overlayManager;

   public Recovered_3k(Recovered_3x var1) {
      this.overlayManager = var1;
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END) {
         if (Minecraft.func_71410_x().field_71439_g != null && Minecraft.func_71410_x().field_71441_e != null) {
            this.overlayManager.tick();
         }
      }
   }
}
