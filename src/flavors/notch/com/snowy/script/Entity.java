package com.snowy.script;

import com.snowy.util.Weapons;
import java.util.ArrayList;
import java.util.List;

public class Entity {
   public String type;
   public int entityId;
   public boolean isLiving;
   public boolean isPlayer;
   public boolean isUser;
   final pk entity;

   Entity(pk var1) {
      this.entity = var1;
      this.type = var1.getClass().getSimpleName();
      this.entityId = var1.F();
      this.isLiving = var1 instanceof pr;
      this.isPlayer = var1 instanceof wn;
      this.isUser = var1 == ave.A().h;
   }

   static Entity of(pk var0) {
      return var0 == null ? null : new Entity(var0);
   }

   public static void clearCache() {
   }

   private pr living() {
      return this.entity instanceof pr ? (pr)this.entity : null;
   }

   private wn player() {
      return this.entity instanceof wn ? (wn)this.entity : null;
   }

   public boolean allowEditing() {
      return this.player() != null && this.player().bA.e;
   }

   public double distanceTo(Vec3 var1) {
      return Math.sqrt(this.distanceToSq(var1));
   }

   public double distanceToSq(Vec3 var1) {
      return this.entity.e(var1.x, var1.y, var1.z);
   }

   public double distanceToGround() {
      aug var1 = this.entity.aR();

      for (double var2 = 0.0; var2 < this.entity.t; var2 += 0.1) {
         if (!this.entity.o.a(this.entity, var1.c(0.0, -var2, 0.0)).isEmpty()) {
            return var2;
         }
      }

      return this.entity.t;
   }

   public boolean isHoldingBlock() {
      zx var1 = this.living() == null ? null : this.living().bA();
      return var1 != null && var1.b() instanceof yo;
   }

   public boolean isHoldingWeapon() {
      zx var1 = this.living() == null ? null : this.living().bA();
      return Weapons.isWeapon(var1);
   }

   public float getAbsorption() {
      return this.living() == null ? 0.0F : this.living().bN();
   }

   public Vec3 getBlockPosition() {
      return Vec3.of(new cj(this.entity));
   }

   public String getDisplayName() {
      return this.entity.f_().d();
   }

   public Entity getRidingEntity() {
      return of(this.entity.m);
   }

   public Entity getRiddenByEntity() {
      return of(this.entity.l);
   }

   public Vec3 getServerPosition() {
      return new Vec3(this.entity.bW / 32.0, this.entity.bX / 32.0, this.entity.bY / 32.0);
   }

   public int getExperienceLevel() {
      return this.player() == null ? 0 : this.player().bB;
   }

   public float getExperience() {
      return this.player() == null ? 0.0F : this.player().bD;
   }

   public float getFallDistance() {
      return this.entity.O;
   }

   public String getUUID() {
      return this.entity.aK().toString();
   }

   public String getCustomNameTag() {
      return this.entity.aM();
   }

   public double getBPS() {
      return Math.hypot(this.entity.s - this.entity.p, this.entity.u - this.entity.r) * 20.0;
   }

   public String getFacing() {
      return this.entity.aP().l();
   }

   public float getHealth() {
      return this.living() == null ? 0.0F : this.living().bn();
   }

   public boolean isSleeping() {
      return this.player() != null && this.player().bJ();
   }

   public float getEyeHeight() {
      return this.entity.aS();
   }

   public float getHeight() {
      return this.entity.K;
   }

   public float getWidth() {
      return this.entity.J;
   }

   public boolean isBurning() {
      return this.entity.at();
   }

   public ItemStack getHeldItem() {
      return this.living() == null ? null : ItemStack.of(this.living().bA());
   }

   public int getHurtTime() {
      return this.living() == null ? 0 : this.living().au;
   }

   public boolean isConsuming() {
      return this.player() != null && this.player().bS();
   }

   public Vec3 getLastPosition() {
      return new Vec3(this.entity.P, this.entity.Q, this.entity.R);
   }

   public float getMaxHealth() {
      return this.living() == null ? 0.0F : this.living().bu();
   }

   public int getMaxHurtTime() {
      return this.living() == null ? 0 : this.living().av;
   }

   public String getName() {
      return this.entity.e_();
   }

   public NetworkPlayer getNetworkPlayer() {
      if (this.player() != null && ave.A().u() != null) {
         bdc var1 = ave.A().u().a(this.entity.aK());
         return var1 == null ? null : new NetworkPlayer(var1);
      } else {
         return null;
      }
   }

   public float getPitch() {
      return this.entity.z;
   }

   public Vec3 getPosition() {
      return new Vec3(this.entity.s, this.entity.t, this.entity.u);
   }

   public List<Object[]> getPotionEffects() {
      ArrayList var1 = new ArrayList();
      if (this.living() != null) {
         for (pf var3 : this.living().bl()) {
            var1.add(new Object[]{pe.a[var3.a()].a(), var3.c(), var3.b()});
         }
      }

      return var1;
   }

   public ItemStack getArmorInSlot(int var1) {
      return this.living() == null ? null : ItemStack.of(this.living().q(var1));
   }

   public double getSpeed() {
      return Math.hypot(this.entity.v, this.entity.x);
   }

   public int getSwingProgress() {
      return this.living() == null ? 0 : this.living().as;
   }

   public float getPrevSwingProgress() {
      return this.living() == null ? 0.0F : this.living().ay;
   }

   public int getTicksExisted() {
      return this.entity.W;
   }

   public float getYaw() {
      return this.entity.y;
   }

   public int getFireResistance() {
      return this.entity.X;
   }

   public float getPrevYaw() {
      return this.entity.A;
   }

   public float getPrevPitch() {
      return this.entity.B;
   }

   public boolean isCreative() {
      return this.player() != null && this.player().bA.d;
   }

   public boolean isCollided() {
      return this.entity.F;
   }

   public boolean isCollidedHorizontally() {
      return this.entity.D;
   }

   public boolean isCollidedVertically() {
      return this.entity.E;
   }

   public boolean isDead() {
      return this.entity.I || this.living() != null && this.living().bn() <= 0.0F;
   }

   public int getHunger() {
      return this.player() == null ? 0 : this.player().cl().a();
   }

   public float getSaturation() {
      return this.player() == null ? 0.0F : this.player().cl().e();
   }

   public float getAir() {
      return this.entity.az();
   }

   public boolean isInvisible() {
      return this.entity.ax();
   }

   public boolean isInWater() {
      return this.entity.V();
   }

   public boolean isInLava() {
      return this.entity.ab();
   }

   public boolean isInLiquid() {
      return this.entity.V() || this.entity.ab();
   }

   public Entity getFisher() {
      return this.entity instanceof ur ? of(((ur)this.entity).b) : null;
   }

   public boolean isOnLadder() {
      return this.living() != null && this.living().k_();
   }

   public boolean isOnEdge() {
      return this.entity.C && this.entity.o.a(this.entity, this.entity.aR().c(this.entity.v, -1.0, this.entity.x)).isEmpty();
   }

   public boolean isSprinting() {
      return this.entity.aw();
   }

   public boolean isSneaking() {
      return this.entity.av();
   }

   public boolean isUsingItem() {
      return this.player() != null && this.player().bS();
   }

   public boolean onGround() {
      return this.entity.C;
   }

   public void setMotion(double var1, double var3, double var5) {
      this.entity.v = var1;
      this.entity.w = var3;
      this.entity.x = var5;
   }

   public Vec3 getMotion() {
      return new Vec3(this.entity.v, this.entity.w, this.entity.x);
   }

   public void setPitch(float var1) {
      this.entity.z = var1;
   }

   public void setYaw(float var1) {
      this.entity.y = var1;
   }

   public void setPosition(Vec3 var1) {
      this.entity.b(var1.x, var1.y, var1.z);
   }

   public void setPosition(double var1, double var3, double var5) {
      this.entity.b(var1, var3, var5);
   }

   @Override
   public boolean equals(Object var1) {
      return var1 instanceof Entity && ((Entity)var1).entity == this.entity;
   }

   @Override
   public int hashCode() {
      return this.entityId;
   }
}
