package com.snowy.script;

import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C0FPacketConfirmTransaction;

public class C0F extends CPacket {
   public int windowId;
   public short uid;

   public C0F(int var1, short var2) {
      this.windowId = var1;
      this.uid = var2;
   }

   @Override
   Packet<?> toMinecraft() {
      return new C0FPacketConfirmTransaction(this.windowId, this.uid, true);
   }
}
