package com.snowy.script;

public class S29 extends SPacket {
   public String sound;
   public Vec3 position;
   public float volume;
   public float pitch;

   public S29(String var1, Vec3 var2, float var3, float var4) {
      this.sound = var1;
      this.position = var2;
      this.volume = var3;
      this.pitch = var4;
   }
}
