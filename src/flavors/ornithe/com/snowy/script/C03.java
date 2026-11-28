package com.snowy.script;

import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_20099658;
import net.minecraft.unmapped.C_20099658.C_04602016;
import net.minecraft.unmapped.C_20099658.C_12465969;
import net.minecraft.unmapped.C_20099658.C_80598010;

public class C03 extends CPacket {
   public Vec3 position;
   public float yaw = Float.NaN;
   public float pitch = Float.NaN;
   public boolean ground;

   public C03(boolean var1) {
      this.ground = var1;
   }

   public C03(Vec3 var1, boolean var2) {
      this.position = var1;
      this.ground = var2;
   }

   public C03(float var1, float var2, boolean var3) {
      this.yaw = var1;
      this.pitch = var2;
      this.ground = var3;
   }

   public C03(Vec3 var1, float var2, float var3, boolean var4) {
      this.position = var1;
      this.yaw = var2;
      this.pitch = var3;
      this.ground = var4;
   }

   @Override
   C_03562565<?> toMinecraft() {
      boolean var1 = !Float.isNaN(this.yaw) && !Float.isNaN(this.pitch);
      if (this.position != null && var1) {
         return new C_12465969(this.position.x, this.position.y, this.position.z, this.yaw, this.pitch, this.ground);
      } else if (this.position != null) {
         return new C_80598010(this.position.x, this.position.y, this.position.z, this.ground);
      } else {
         return (C_03562565<?>)(var1 ? new C_04602016(this.yaw, this.pitch, this.ground) : new C_20099658(this.ground));
      }
   }
}
