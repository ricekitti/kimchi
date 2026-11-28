package com.snowy.script;

import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_16198061;

public class C01 extends CPacket {
   public String message;

   public C01(String var1) {
      this.message = var1;
   }

   @Override
   C_03562565<?> toMinecraft() {
      return new C_16198061(this.message);
   }
}
