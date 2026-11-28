package com.snowy.script;

import net.minecraft.unmapped.C_03562565;

public class CPacket {
   public String name = this.getClass().getSimpleName();
   C_03562565<?> original;

   C_03562565<?> toMinecraft() {
      return this.original;
   }
}
