package com.snowy.script;

import com.snowy.auth.S;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C07PacketPlayerDigging.Action;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;

public class C07 extends CPacket {
   public Vec3 position;
   public String status;
   public String facing;

   public C07(Vec3 var1, String var2, String var3) {
      this.position = var1;
      this.status = var2;
      this.facing = var3;
   }

   @Override
   Packet<?> toMinecraft() {
      return new C07PacketPlayerDigging(
         Action.valueOf(this.status),
         this.position == null ? BlockPos.field_177992_a : this.position.blockPos(),
         EnumFacing.valueOf(this.facing == null ? S.d("JvmfPTxfqZE=", 47222807) : this.facing.toUpperCase())
      );
   }
}
