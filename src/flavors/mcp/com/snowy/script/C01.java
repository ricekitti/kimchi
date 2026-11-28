package com.snowy.script;

import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C01PacketChatMessage;

public class C01 extends CPacket {
   public String message;

   public C01(String var1) {
      this.message = var1;
   }

   @Override
   Packet<?> toMinecraft() {
      return new C01PacketChatMessage(this.message);
   }
}
