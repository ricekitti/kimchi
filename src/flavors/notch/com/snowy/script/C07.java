package com.snowy.script;

import com.snowy.auth.S;
import ir.a;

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
   ff<?> toMinecraft() {
      return new ir(
         a.valueOf(this.status),
         this.position == null ? cj.a : this.position.blockPos(),
         cq.valueOf(this.facing == null ? S.d("vaTPiOMHxMk=", -1551317586) : this.facing.toUpperCase())
      );
   }
}
