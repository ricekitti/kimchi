package com.snowy.script;

import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_43232316;
import net.minecraft.unmapped.C_43232316.C_83211847;

public class C16 extends CPacket {
   public String status;

   public C16(String var1) {
      this.status = var1;
   }

   @Override
   C_03562565<?> toMinecraft() {
      return new C_43232316(C_83211847.valueOf(this.status));
   }
}
