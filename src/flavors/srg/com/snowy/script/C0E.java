package com.snowy.script;

import net.minecraft.client.Minecraft;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C0EPacketClickWindow;

public class C0E extends CPacket {
   public int windowId;
   public int slot;
   public int button;
   public int mode;
   public short action;
   public ItemStack itemStack;

   public C0E(int var1, int var2, int var3, int var4, ItemStack var5) {
      this.windowId = var1;
      this.slot = var2;
      this.button = var3;
      this.mode = var4;
      this.itemStack = var5;
      Minecraft var6 = Minecraft.func_71410_x();
      this.action = var6.field_71439_g == null ? 0 : var6.field_71439_g.field_71070_bA.func_75136_a(var6.field_71439_g.field_71071_by);
   }

   @Override
   Packet<?> toMinecraft() {
      return new C0EPacketClickWindow(this.windowId, this.slot, this.button, this.mode, this.itemStack == null ? null : this.itemStack.stack, this.action);
   }
}
