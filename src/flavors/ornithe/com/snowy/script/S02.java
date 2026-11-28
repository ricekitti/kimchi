package com.snowy.script;

public class S02 extends SPacket {
   public byte type;
   public String message;

   public S02(byte var1, String var2) {
      this.type = var1;
      this.message = var2;
   }
}
