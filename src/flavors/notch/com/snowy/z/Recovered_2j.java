package com.snowy.z;

import com.snowy.core.event.ClientChatReceivedEvent;
import com.snowy.core.event.SubscribeEvent;

public final class Recovered_2j {
   private final Recovered_3y overlayManager;

   public Recovered_2j(Recovered_3y var1) {
      this.overlayManager = var1;
   }

   @SubscribeEvent
   public void onChat(ClientChatReceivedEvent var1) {
      if (var1.type == 0) {
         this.overlayManager.handleChat(var1.message.d());
      }
   }
}
