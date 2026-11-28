package com.snowy.script;

public class S04 extends SPacket {
   public int entityId;
   public int slot;
   public ItemStack item;

   public S04(int var1, int var2, ItemStack var3) {
      this.entityId = var1;
      this.slot = var2;
      this.item = var3;
   }
}
