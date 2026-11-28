package com.snowy.script;

import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_21412062;

public class C09 extends CPacket {
   public int slot;

   public C09(int var1) {
      this.slot = var1;
   }

   @Override
   C_03562565<?> toMinecraft() {
      return new C_21412062(this.slot);
   }
}
