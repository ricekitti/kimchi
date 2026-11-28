package com.snowy.core.event;

import net.minecraft.util.IChatComponent;

public final class ClientChatReceivedEvent extends Event {
   public IChatComponent message;
   public final byte type;

   public ClientChatReceivedEvent(byte var1, IChatComponent var2) {
      this.type = var1;
      this.message = var2;
   }

   @Override
   public boolean isCancelable() {
      return true;
   }
}
