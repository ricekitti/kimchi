package com.snowy.script;

import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_77068734;

public class C0F extends CPacket {
   public int windowId;
   public short uid;

   public C0F(int var1, short var2) {
      this.windowId = var1;
      this.uid = var2;
   }

   @Override
   C_03562565<?> toMinecraft() {
      return new C_77068734(this.windowId, this.uid, true);
   }
}
