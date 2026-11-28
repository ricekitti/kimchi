package com.snowy.z;

import com.snowy.core.event.ClientChatReceivedEvent;
import com.snowy.core.event.SubscribeEvent;

public final class Recovered_2k {
   private final Recovered_3x overlayManager;

   public Recovered_2k(Recovered_3x var1) {
      this.overlayManager = var1;
   }

   @SubscribeEvent
   public void onChat(ClientChatReceivedEvent var1) {
      if (var1.type == 0) {
         this.overlayManager.handleChat(var1.message.func_150254_d());
      }
   }
}
