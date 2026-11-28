package com.snowy.script;

import ig.a;

public class C16 extends CPacket {
   public String status;

   public C16(String var1) {
      this.status = var1;
   }

   @Override
   ff<?> toMinecraft() {
      return new ig(a.valueOf(this.status));
   }
}
