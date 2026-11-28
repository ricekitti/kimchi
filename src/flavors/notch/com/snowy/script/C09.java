package com.snowy.script;

public class C09 extends CPacket {
   public int slot;

   public C09(int var1) {
      this.slot = var1;
   }

   @Override
   ff<?> toMinecraft() {
      return new iv(this.slot);
   }
}
