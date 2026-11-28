package com.snowy.script;

public class S23 extends SPacket {
   public Vec3 position;
   public Block block;

   public S23(Vec3 var1, alz var2) {
      this.position = var1;
      this.block = new Block(var1, var2);
   }
}
