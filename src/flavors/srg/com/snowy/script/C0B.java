package com.snowy.script;

import net.minecraft.client.Minecraft;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.network.play.client.C0BPacketEntityAction.Action;

public class C0B extends CPacket {
   public String action;
   public int horsePower;

   public C0B(String var1, int var2) {
      this.action = var1;
      this.horsePower = var2;
   }

   @Override
   Packet<?> toMinecraft() {
      return new C0BPacketEntityAction(Minecraft.func_71410_x().field_71439_g, Action.valueOf(this.action), this.horsePower);
   }
}
