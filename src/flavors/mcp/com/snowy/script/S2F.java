package com.snowy.script;

public class S2F extends SPacket {
   public int windowId;
   public int slot;
   public ItemStack itemStack;

   public S2F(int var1, int var2, ItemStack var3) {
      this.windowId = var1;
      this.slot = var2;
      this.itemStack = var3;
   }
}
