package com.snowy.script;

public class S12 extends SPacket {
   public int entityId;
   public Vec3 motion;

   public S12(int var1, Vec3 var2) {
      this.entityId = var1;
      this.motion = var2;
   }
}
