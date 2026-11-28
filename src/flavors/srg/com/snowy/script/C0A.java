package com.snowy.script;

import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C0APacketAnimation;

public class C0A extends CPacket {
   @Override
   Packet<?> toMinecraft() {
      return new C0APacketAnimation();
   }
}
