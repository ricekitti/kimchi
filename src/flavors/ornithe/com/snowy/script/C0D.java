package com.snowy.script;

import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_07273679;

public class C0D extends CPacket {
   public int windowId;

   public C0D(int var1) {
      this.windowId = var1;
   }

   @Override
   C_03562565<?> toMinecraft() {
      return new C_07273679(this.windowId);
   }
}
