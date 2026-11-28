package com.snowy.script;

import net.minecraft.block.state.IBlockState;

public class S23 extends SPacket {
   public Vec3 position;
   public Block block;

   public S23(Vec3 var1, IBlockState var2) {
      this.position = var1;
      this.block = new Block(var1, var2);
   }
}
