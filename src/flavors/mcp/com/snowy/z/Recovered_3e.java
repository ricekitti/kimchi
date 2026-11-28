package com.snowy.z;

import com.snowy.core.event.ClientChatReceivedEvent;
import com.snowy.core.event.SubscribeEvent;

public final class Recovered_3e {
   private final Recovered_3b overlayManager;

   public Recovered_3e(Recovered_3b var1) {
      this.overlayManager = var1;
   }

   @SubscribeEvent
   public void onChat(ClientChatReceivedEvent var1) {
      if (var1.type == 0) {
         this.overlayManager.handleChat(var1.message.getFormattedText());
      }
   }
}
