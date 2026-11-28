package com.snowy.script;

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
      ave var6 = ave.A();
      this.action = var6.h == null ? 0 : var6.h.bk.a(var6.h.bi);
   }

   @Override
   ff<?> toMinecraft() {
      return new ik(this.windowId, this.slot, this.button, this.mode, this.itemStack == null ? null : this.itemStack.stack, this.action);
   }
}
