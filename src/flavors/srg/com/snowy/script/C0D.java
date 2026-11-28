package com.snowy.script;

import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C0DPacketCloseWindow;

public class C0D extends CPacket {
   public int windowId;

   public C0D(int var1) {
      this.windowId = var1;
   }

   @Override
   Packet<?> toMinecraft() {
      return new C0DPacketCloseWindow(this.windowId);
   }
}
