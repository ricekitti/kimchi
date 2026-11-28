package com.snowy.script;

public class S45 extends SPacket {
   public String type;
   public String message;
   public int fadeIn;
   public int stay;
   public int fadeOut;

   public S45(String var1, String var2, int var3, int var4, int var5) {
      this.type = var1;
      this.message = var2;
      this.fadeIn = var3;
      this.stay = var4;
      this.fadeOut = var5;
   }
}
