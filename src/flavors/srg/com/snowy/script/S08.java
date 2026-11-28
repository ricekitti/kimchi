package com.snowy.script;

import java.util.Set;

public class S08 extends SPacket {
   public Vec3 position;
   public float yaw;
   public float pitch;
   public Set<String> enumFlags;

   public S08(Vec3 var1, float var2, float var3, Set<String> var4) {
      this.position = var1;
      this.yaw = var2;
      this.pitch = var3;
      this.enumFlags = var4;
   }
}
