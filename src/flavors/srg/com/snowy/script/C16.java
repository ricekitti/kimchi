package com.snowy.script;

import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C16PacketClientStatus;
import net.minecraft.network.play.client.C16PacketClientStatus.EnumState;

public class C16 extends CPacket {
   public String status;

   public C16(String var1) {
      this.status = var1;
   }

   @Override
   Packet<?> toMinecraft() {
      return new C16PacketClientStatus(EnumState.valueOf(this.status));
   }
}
