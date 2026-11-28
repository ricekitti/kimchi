package com.snowy.script;

import com.snowy.auth.S;
import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_94816707;
import net.minecraft.unmapped.C_94816707.C_11587539;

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
   C_03562565<?> toMinecraft() {
      if (this.entity == null) {
         return null;
      } else {
         return S.d("Lxz+St8l32l8ajBQ2VXnXQ9ZDEWi8w==", 1350980887).equals(this.action) && this.hitVec != null
            ? new C_94816707(this.entity.entity, this.hitVec.vec())
            : new C_94816707(this.entity.entity, C_11587539.valueOf(this.action));
      }
   }
}
