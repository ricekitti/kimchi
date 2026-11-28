package com.snowy.script;

import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_88033048;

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
      Minecraft var6 = Minecraft.m_20213497();
      this.action = var6.f_28396371 == null ? 0 : var6.f_28396371.f_25936683.m_70406153(var6.f_28396371.f_29439708);
   }

   @Override
   C_03562565<?> toMinecraft() {
      return new C_88033048(this.windowId, this.slot, this.button, this.mode, this.itemStack == null ? null : this.itemStack.stack, this.action);
   }
}
