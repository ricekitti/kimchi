package com.snowy.script;

public class C0F extends CPacket {
   public int windowId;
   public short uid;

   public C0F(int var1, short var2) {
      this.windowId = var1;
      this.uid = var2;
   }

   @Override
   ff<?> toMinecraft() {
      return new ii(this.windowId, this.uid, true);
   }
}
