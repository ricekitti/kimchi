package com.snowy.script;

import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C09PacketHeldItemChange;

public class C09 extends CPacket {
   public int slot;

   public C09(int var1) {
      this.slot = var1;
   }

   @Override
   Packet<?> toMinecraft() {
      return new C09PacketHeldItemChange(this.slot);
   }
}
