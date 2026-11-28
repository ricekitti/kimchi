package com.snowy.script;

public class C0D extends CPacket {
   public int windowId;

   public C0D(int var1) {
      this.windowId = var1;
   }

   @Override
   ff<?> toMinecraft() {
      return new il(this.windowId);
   }
}
