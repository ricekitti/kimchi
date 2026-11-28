package com.snowy.script;

import com.snowy.util.Weapons;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityFishHook;
import net.minecraft.item.ItemBlock;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;

public class Entity {
   public String type;
   public int entityId;
   public boolean isLiving;
   public boolean isPlayer;
   public boolean isUser;
   final net.minecraft.entity.Entity entity;

   Entity(net.minecraft.entity.Entity var1) {
      this.entity = var1;
      this.type = var1.getClass().getSimpleName();
      this.entityId = var1.func_145782_y();
      this.isLiving = var1 instanceof EntityLivingBase;
      this.isPlayer = var1 instanceof EntityPlayer;
      this.isUser = var1 == Minecraft.func_71410_x().field_71439_g;
   }

   static Entity of(net.minecraft.entity.Entity var0) {
      return var0 == null ? null : new Entity(var0);
   }

   public static void clearCache() {
   }

   private EntityLivingBase living() {
      return this.entity instanceof EntityLivingBase ? (EntityLivingBase)this.entity : null;
   }

   private EntityPlayer player() {
      return this.entity instanceof EntityPlayer ? (EntityPlayer)this.entity : null;
   }

   public boolean allowEditing() {
      return this.player() != null && this.player().field_71075_bZ.field_75099_e;
   }

   public double distanceTo(Vec3 var1) {
      return Math.sqrt(this.distanceToSq(var1));
   }

   public double distanceToSq(Vec3 var1) {
      return this.entity.func_70092_e(var1.x, var1.y, var1.z);
   }

   public double distanceToGround() {
      AxisAlignedBB var1 = this.entity.func_174813_aQ();

      for (double var2 = 0.0; var2 < this.entity.field_70163_u; var2 += 0.1) {
         if (!this.entity.field_70170_p.func_72945_a(this.entity, var1.func_72317_d(0.0, -var2, 0.0)).isEmpty()) {
            return var2;
         }
      }

      return this.entity.field_70163_u;
   }

   public boolean isHoldingBlock() {
      net.minecraft.item.ItemStack var1 = this.living() == null ? null : this.living().func_70694_bm();
      return var1 != null && var1.func_77973_b() instanceof ItemBlock;
   }

   public boolean isHoldingWeapon() {
      net.minecraft.item.ItemStack var1 = this.living() == null ? null : this.living().func_70694_bm();
      return Weapons.isWeapon(var1);
   }

   public float getAbsorption() {
      return this.living() == null ? 0.0F : this.living().func_110139_bj();
   }

   public Vec3 getBlockPosition() {
      return Vec3.of(new BlockPos(this.entity));
   }

   public String getDisplayName() {
      return this.entity.func_145748_c_().func_150254_d();
   }

   public Entity getRidingEntity() {
      return of(this.entity.field_70154_o);
   }

   public Entity getRiddenByEntity() {
      return of(this.entity.field_70153_n);
   }

   public Vec3 getServerPosition() {
      return new Vec3(this.entity.field_70118_ct / 32.0, this.entity.field_70117_cu / 32.0, this.entity.field_70116_cv / 32.0);
   }

   public int getExperienceLevel() {
      return this.player() == null ? 0 : this.player().field_71068_ca;
   }

   public float getExperience() {
      return this.player() == null ? 0.0F : this.player().field_71106_cc;
   }

   public float getFallDistance() {
      return this.entity.field_70143_R;
   }

   public String getUUID() {
      return this.entity.func_110124_au().toString();
   }

   public String getCustomNameTag() {
      return this.entity.func_95999_t();
   }

   public double getBPS() {
      return Math.hypot(this.entity.field_70165_t - this.entity.field_70169_q, this.entity.field_70161_v - this.entity.field_70166_s) * 20.0;
   }

   public String getFacing() {
      return this.entity.func_174811_aO().func_176610_l();
   }

   public float getHealth() {
      return this.living() == null ? 0.0F : this.living().func_110143_aJ();
   }

   public boolean isSleeping() {
      return this.player() != null && this.player().func_70608_bn();
   }

   public float getEyeHeight() {
      return this.entity.func_70047_e();
   }

   public float getHeight() {
      return this.entity.field_70131_O;
   }

   public float getWidth() {
      return this.entity.field_70130_N;
   }

   public boolean isBurning() {
      return this.entity.func_70027_ad();
   }

   public ItemStack getHeldItem() {
      return this.living() == null ? null : ItemStack.of(this.living().func_70694_bm());
   }

   public int getHurtTime() {
      return this.living() == null ? 0 : this.living().field_70737_aN;
   }

   public boolean isConsuming() {
      return this.player() != null && this.player().func_71039_bw();
   }

   public Vec3 getLastPosition() {
      return new Vec3(this.entity.field_70142_S, this.entity.field_70137_T, this.entity.field_70136_U);
   }

   public float getMaxHealth() {
      return this.living() == null ? 0.0F : this.living().func_110138_aP();
   }

   public int getMaxHurtTime() {
      return this.living() == null ? 0 : this.living().field_70738_aO;
   }

   public String getName() {
      return this.entity.func_70005_c_();
   }

   public NetworkPlayer getNetworkPlayer() {
      if (this.player() != null && Minecraft.func_71410_x().func_147114_u() != null) {
         NetworkPlayerInfo var1 = Minecraft.func_71410_x().func_147114_u().func_175102_a(this.entity.func_110124_au());
         return var1 == null ? null : new NetworkPlayer(var1);
      } else {
         return null;
      }
   }

   public float getPitch() {
      return this.entity.field_70125_A;
   }

   public Vec3 getPosition() {
      return new Vec3(this.entity.field_70165_t, this.entity.field_70163_u, this.entity.field_70161_v);
   }

   public List<Object[]> getPotionEffects() {
      ArrayList var1 = new ArrayList();
      if (this.living() != null) {
         for (PotionEffect var3 : this.living().func_70651_bq()) {
            var1.add(new Object[]{Potion.field_76425_a[var3.func_76456_a()].func_76393_a(), var3.func_76458_c(), var3.func_76459_b()});
         }
      }

      return var1;
   }

   public ItemStack getArmorInSlot(int var1) {
      return this.living() == null ? null : ItemStack.of(this.living().func_82169_q(var1));
   }

   public double getSpeed() {
      return Math.hypot(this.entity.field_70159_w, this.entity.field_70179_y);
   }

   public int getSwingProgress() {
      return this.living() == null ? 0 : this.living().field_110158_av;
   }

   public float getPrevSwingProgress() {
      return this.living() == null ? 0.0F : this.living().field_70732_aI;
   }

   public int getTicksExisted() {
      return this.entity.field_70173_aa;
   }

   public float getYaw() {
      return this.entity.field_70177_z;
   }

   public int getFireResistance() {
      return this.entity.field_70174_ab;
   }

   public float getPrevYaw() {
      return this.entity.field_70126_B;
   }

   public float getPrevPitch() {
      return this.entity.field_70127_C;
   }

   public boolean isCreative() {
      return this.player() != null && this.player().field_71075_bZ.field_75098_d;
   }

   public boolean isCollided() {
      return this.entity.field_70132_H;
   }

   public boolean isCollidedHorizontally() {
      return this.entity.field_70123_F;
   }

   public boolean isCollidedVertically() {
      return this.entity.field_70124_G;
   }

   public boolean isDead() {
      return this.entity.field_70128_L || this.living() != null && this.living().func_110143_aJ() <= 0.0F;
   }

   public int getHunger() {
      return this.player() == null ? 0 : this.player().func_71024_bL().func_75116_a();
   }

   public float getSaturation() {
      return this.player() == null ? 0.0F : this.player().func_71024_bL().func_75115_e();
   }

   public float getAir() {
      return this.entity.func_70086_ai();
   }

   public boolean isInvisible() {
      return this.entity.func_82150_aj();
   }

   public boolean isInWater() {
      return this.entity.func_70090_H();
   }

   public boolean isInLava() {
      return this.entity.func_180799_ab();
   }

   public boolean isInLiquid() {
      return this.entity.func_70090_H() || this.entity.func_180799_ab();
   }

   public Entity getFisher() {
      return this.entity instanceof EntityFishHook ? of(((EntityFishHook)this.entity).field_146042_b) : null;
   }

   public boolean isOnLadder() {
      return this.living() != null && this.living().func_70617_f_();
   }

   public boolean isOnEdge() {
      return this.entity.field_70122_E
         && this.entity
            .field_70170_p
            .func_72945_a(this.entity, this.entity.func_174813_aQ().func_72317_d(this.entity.field_70159_w, -1.0, this.entity.field_70179_y))
            .isEmpty();
   }

   public boolean isSprinting() {
      return this.entity.func_70051_ag();
   }

   public boolean isSneaking() {
      return this.entity.func_70093_af();
   }

   public boolean isUsingItem() {
      return this.player() != null && this.player().func_71039_bw();
   }

   public boolean onGround() {
      return this.entity.field_70122_E;
   }

   public void setMotion(double var1, double var3, double var5) {
      this.entity.field_70159_w = var1;
      this.entity.field_70181_x = var3;
      this.entity.field_70179_y = var5;
   }

   public Vec3 getMotion() {
      return new Vec3(this.entity.field_70159_w, this.entity.field_70181_x, this.entity.field_70179_y);
   }

   public void setPitch(float var1) {
      this.entity.field_70125_A = var1;
   }

   public void setYaw(float var1) {
      this.entity.field_70177_z = var1;
   }

   public void setPosition(Vec3 var1) {
      this.entity.func_70107_b(var1.x, var1.y, var1.z);
   }

   public void setPosition(double var1, double var3, double var5) {
      this.entity.func_70107_b(var1, var3, var5);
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
