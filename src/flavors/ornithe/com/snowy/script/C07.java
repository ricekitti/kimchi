package com.snowy.script;

import com.snowy.auth.S;
import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_28786548;
import net.minecraft.unmapped.C_32594356;
import net.minecraft.unmapped.C_98608386;
import net.minecraft.unmapped.C_98608386.C_61305662;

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
   C_03562565<?> toMinecraft() {
      return new C_98608386(
         C_61305662.valueOf(this.status),
         this.position == null ? C_32594356.f_39884733 : this.position.blockPos(),
         C_28786548.valueOf(this.facing == null ? S.d("rDlNBh1jKzY=", 539507034) : this.facing.toUpperCase())
      );
   }
}
