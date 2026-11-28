package com.snowy.script;

public class C08 extends CPacket {
   public ItemStack itemStack;
   public Vec3 position;
   public int direction;
   public Vec3 offset;

   public C08(ItemStack var1, Vec3 var2, int var3, Vec3 var4) {
      this.itemStack = var1;
      this.position = var2;
      this.direction = var3;
      this.offset = var4;
   }

   @Override
   ff<?> toMinecraft() {
      zx var1 = this.itemStack == null ? null : this.itemStack.stack;
      return this.position == null
         ? new ja(var1)
         : new ja(
            this.position.blockPos(),
            this.direction,
            var1,
            this.offset == null ? 0.0F : (float)this.offset.x,
            this.offset == null ? 0.0F : (float)this.offset.y,
            this.offset == null ? 0.0F : (float)this.offset.z
         );
   }
}
