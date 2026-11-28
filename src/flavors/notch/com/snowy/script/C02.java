package com.snowy.script;

import com.snowy.auth.S;
import in.a;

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
   ff<?> toMinecraft() {
      if (this.entity == null) {
         return null;
      } else {
         return S.d("w+Q1k9fF0wabxqxgvPNqyEbJT9lhWQ==", 1898635881).equals(this.action) && this.hitVec != null
            ? new in(this.entity.entity, this.hitVec.vec())
            : new in(this.entity.entity, a.valueOf(this.action));
      }
   }
}
