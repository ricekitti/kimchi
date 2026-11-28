package com.snowy.core.event;

public final class ClientChatReceivedEvent extends Event {
   public eu message;
   public final byte type;

   public ClientChatReceivedEvent(byte var1, eu var2) {
      this.type = var1;
      this.message = var2;
   }

   @Override
   public boolean isCancelable() {
      return true;
   }
}
