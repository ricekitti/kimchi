package com.snowy.script;

public class C01 extends CPacket {
   public String message;

   public C01(String var1) {
      this.message = var1;
   }

   @Override
   ff<?> toMinecraft() {
      return new ie(this.message);
   }
}
