package com.snowy.core.event;

import net.minecraft.unmapped.C_95231345;

public final class ClientChatReceivedEvent extends Event {
   public C_95231345 message;
   public final byte type;

   public ClientChatReceivedEvent(byte var1, C_95231345 var2) {
      this.type = var1;
      this.message = var2;
   }

   @Override
   public boolean isCancelable() {
      return true;
   }
}
