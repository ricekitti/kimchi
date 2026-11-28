package com.snowy.script;

import com.snowy.auth.S;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C02PacketUseEntity.Action;

public class C02 extends CPacket {
   public Entity entity;
   public String action;
   public Vec3 hitVec;

   public C02(Entity var1, String var2, Vec3 var3) {
      this.entity = var1;
      this.action = var2;
      this.hitVec = var3;
   }

   @Override
   Packet<?> toMinecraft() {
      if (this.entity == null) {
         return null;
      } else {
         return S.d("iWYd1i2bXrBRq22og+9KrCUSqP654Q==", 1377934618).equals(this.action) && this.hitVec != null
            ? new C02PacketUseEntity(this.entity.entity, this.hitVec.vec())
            : new C02PacketUseEntity(this.entity.entity, Action.valueOf(this.action));
      }
   }
}
