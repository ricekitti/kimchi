package com.snowy.z;

import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import net.minecraft.client.Minecraft;

public final class Recovered_3f {
   private final Recovered_3b overlayManager;

   public Recovered_3f(Recovered_3b var1) {
      this.overlayManager = var1;
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END) {
         if (Minecraft.getMinecraft().thePlayer != null && Minecraft.getMinecraft().theWorld != null) {
            this.overlayManager.tick();
         }
      }
   }
}
