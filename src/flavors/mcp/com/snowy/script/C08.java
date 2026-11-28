package com.snowy.script;

import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;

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
   Packet<?> toMinecraft() {
      net.minecraft.item.ItemStack var1 = this.itemStack == null ? null : this.itemStack.stack;
      return this.position == null
         ? new C08PacketPlayerBlockPlacement(var1)
         : new C08PacketPlayerBlockPlacement(
            this.position.blockPos(),
            this.direction,
            var1,
            this.offset == null ? 0.0F : (float)this.offset.x,
            this.offset == null ? 0.0F : (float)this.offset.y,
            this.offset == null ? 0.0F : (float)this.offset.z
         );
   }
}
