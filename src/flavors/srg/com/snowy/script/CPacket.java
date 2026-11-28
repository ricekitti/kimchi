package com.snowy.script;

import net.minecraft.network.Packet;

public class CPacket {
   public String name = this.getClass().getSimpleName();
   Packet<?> original;

   Packet<?> toMinecraft() {
      return this.original;
   }
}
