package com.snowy.script;

import is.a;

public class C0B extends CPacket {
   public String action;
   public int horsePower;

   public C0B(String var1, int var2) {
      this.action = var1;
      this.horsePower = var2;
   }

   @Override
   ff<?> toMinecraft() {
      return new is(ave.A().h, a.valueOf(this.action), this.horsePower);
   }
}
