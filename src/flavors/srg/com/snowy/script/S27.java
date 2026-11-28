package com.snowy.script;

import java.util.List;

public class S27 extends SPacket {
   public float strength;
   public Vec3 position;
   public Vec3 motion;
   public List<Vec3> affectedBlockPositions;

   public S27(float var1, Vec3 var2, Vec3 var3, List<Vec3> var4) {
      this.strength = var1;
      this.position = var2;
      this.motion = var3;
      this.affectedBlockPositions = var4;
   }
}
