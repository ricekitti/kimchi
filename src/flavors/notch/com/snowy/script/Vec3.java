package com.snowy.script;

import com.snowy.auth.S;

public class Vec3 {
   public double x;
   public double y;
   public double z;

   public Vec3(double var1, double var3, double var5) {
      this.x = var1;
      this.y = var3;
      this.z = var5;
   }

   static Vec3 of(aui var0) {
      return var0 == null ? null : new Vec3(var0.a, var0.b, var0.c);
   }

   static Vec3 of(cj var0) {
      return var0 == null ? null : new Vec3(var0.n(), var0.o(), var0.p());
   }

   cj blockPos() {
      return new cj(Math.floor(this.x), Math.floor(this.y), Math.floor(this.z));
   }

   aui vec() {
      return new aui(this.x, this.y, this.z);
   }

   public boolean equals(Vec3 var1) {
      return var1 != null && var1.x == this.x && var1.y == this.y && var1.z == this.z;
   }

   public Vec3 offset(Vec3 var1) {
      return this.offset(var1.x, var1.y, var1.z);
   }

   public Vec3 offset(double var1, double var3, double var5) {
      return new Vec3(this.x + var1, this.y + var3, this.z + var5);
   }

   public Vec3 translate(Vec3 var1) {
      return this.offset(var1);
   }

   public Vec3 translate(double var1, double var3, double var5) {
      return this.offset(var1, var3, var5);
   }

   public Vec3 ceil() {
      return new Vec3(Math.ceil(this.x), Math.ceil(this.y), Math.ceil(this.z));
   }

   public Vec3 floor() {
      return new Vec3(Math.floor(this.x), Math.floor(this.y), Math.floor(this.z));
   }

   public Vec3 inverse() {
      return new Vec3(-this.x, -this.y, -this.z);
   }

   public double distanceTo(Vec3 var1) {
      return Math.sqrt(this.distanceToSq(var1));
   }

   public double distanceToSq(Vec3 var1) {
      double var2 = var1.x - this.x;
      double var4 = var1.y - this.y;
      double var6 = var1.z - this.z;
      return var2 * var2 + var4 * var4 + var6 * var6;
   }

   @Override
   public String toString() {
      return this.x + S.d("zJ14wg==", 1143949439) + this.y + S.d("CIqiIA==", -228267286) + this.z;
   }
}
