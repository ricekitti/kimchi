package com.snowy.script;

public class PlayerState {
   public double x;
   public double y;
   public double z;
   public float yaw;
   public float pitch;
   public boolean onGround;
   public boolean isSprinting;
   public boolean isSneaking;

   public PlayerState(double var1, double var3, double var5, float var7, float var8, boolean var9, boolean var10, boolean var11) {
      this.x = var1;
      this.y = var3;
      this.z = var5;
      this.yaw = var7;
      this.pitch = var8;
      this.onGround = var9;
      this.isSprinting = var10;
      this.isSneaking = var11;
   }

   public PlayerState(Object[] var1) {
      this(
         ((Number)var1[0]).doubleValue(),
         ((Number)var1[1]).doubleValue(),
         ((Number)var1[2]).doubleValue(),
         ((Number)var1[3]).floatValue(),
         ((Number)var1[4]).floatValue(),
         (Boolean)var1[5],
         (Boolean)var1[6],
         (Boolean)var1[7]
      );
   }

   public Object[] asArray() {
      return new Object[]{this.x, this.y, this.z, this.yaw, this.pitch, this.onGround, this.isSprinting, this.isSneaking};
   }

   public boolean equals(PlayerState var1) {
      return var1 != null
         && var1.x == this.x
         && var1.y == this.y
         && var1.z == this.z
         && var1.yaw == this.yaw
         && var1.pitch == this.pitch
         && var1.onGround == this.onGround
         && var1.isSprinting == this.isSprinting
         && var1.isSneaking == this.isSneaking;
   }
}
