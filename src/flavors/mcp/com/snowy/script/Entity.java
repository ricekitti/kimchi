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
      this.entityId = var1.getEntityId();
      this.isLiving = var1 instanceof EntityLivingBase;
      this.isPlayer = var1 instanceof EntityPlayer;
      this.isUser = var1 == Minecraft.getMinecraft().thePlayer;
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
      return this.player() != null && this.player().capabilities.allowEdit;
   }

   public double distanceTo(Vec3 var1) {
      return Math.sqrt(this.distanceToSq(var1));
   }

   public double distanceToSq(Vec3 var1) {
      return this.entity.getDistanceSq(var1.x, var1.y, var1.z);
   }

   public double distanceToGround() {
      AxisAlignedBB var1 = this.entity.getEntityBoundingBox();

      for (double var2 = 0.0; var2 < this.entity.posY; var2 += 0.1) {
         if (!this.entity.worldObj.getCollidingBoundingBoxes(this.entity, var1.offset(0.0, -var2, 0.0)).isEmpty()) {
            return var2;
         }
      }

      return this.entity.posY;
   }

   public boolean isHoldingBlock() {
      net.minecraft.item.ItemStack var1 = this.living() == null ? null : this.living().getHeldItem();
      return var1 != null && var1.getItem() instanceof ItemBlock;
   }

   public boolean isHoldingWeapon() {
      net.minecraft.item.ItemStack var1 = this.living() == null ? null : this.living().getHeldItem();
      return Weapons.isWeapon(var1);
   }

   public float getAbsorption() {
      return this.living() == null ? 0.0F : this.living().getAbsorptionAmount();
   }

   public Vec3 getBlockPosition() {
      return Vec3.of(new BlockPos(this.entity));
   }

   public String getDisplayName() {
      return this.entity.getDisplayName().getFormattedText();
   }

   public Entity getRidingEntity() {
      return of(this.entity.ridingEntity);
   }

   public Entity getRiddenByEntity() {
      return of(this.entity.riddenByEntity);
   }

   public Vec3 getServerPosition() {
      return new Vec3(this.entity.serverPosX / 32.0, this.entity.serverPosY / 32.0, this.entity.serverPosZ / 32.0);
   }

   public int getExperienceLevel() {
      return this.player() == null ? 0 : this.player().experienceLevel;
   }

   public float getExperience() {
      return this.player() == null ? 0.0F : this.player().experience;
   }

   public float getFallDistance() {
      return this.entity.fallDistance;
   }

   public String getUUID() {
      return this.entity.getUniqueID().toString();
   }

   public String getCustomNameTag() {
      return this.entity.getCustomNameTag();
   }

   public double getBPS() {
      return Math.hypot(this.entity.posX - this.entity.prevPosX, this.entity.posZ - this.entity.prevPosZ) * 20.0;
   }

   public String getFacing() {
      return this.entity.getHorizontalFacing().getName();
   }

   public float getHealth() {
      return this.living() == null ? 0.0F : this.living().getHealth();
   }

   public boolean isSleeping() {
      return this.player() != null && this.player().isPlayerSleeping();
   }

   public float getEyeHeight() {
      return this.entity.getEyeHeight();
   }

   public float getHeight() {
      return this.entity.height;
   }

   public float getWidth() {
      return this.entity.width;
   }

   public boolean isBurning() {
      return this.entity.isBurning();
   }

   public ItemStack getHeldItem() {
      return this.living() == null ? null : ItemStack.of(this.living().getHeldItem());
   }

   public int getHurtTime() {
      return this.living() == null ? 0 : this.living().hurtTime;
   }

   public boolean isConsuming() {
      return this.player() != null && this.player().isUsingItem();
   }

   public Vec3 getLastPosition() {
      return new Vec3(this.entity.lastTickPosX, this.entity.lastTickPosY, this.entity.lastTickPosZ);
   }

   public float getMaxHealth() {
      return this.living() == null ? 0.0F : this.living().getMaxHealth();
   }

   public int getMaxHurtTime() {
      return this.living() == null ? 0 : this.living().maxHurtTime;
   }

   public String getName() {
      return this.entity.getName();
   }

   public NetworkPlayer getNetworkPlayer() {
      if (this.player() != null && Minecraft.getMinecraft().getNetHandler() != null) {
         NetworkPlayerInfo var1 = Minecraft.getMinecraft().getNetHandler().getPlayerInfo(this.entity.getUniqueID());
         return var1 == null ? null : new NetworkPlayer(var1);
      } else {
         return null;
      }
   }

   public float getPitch() {
      return this.entity.rotationPitch;
   }

   public Vec3 getPosition() {
      return new Vec3(this.entity.posX, this.entity.posY, this.entity.posZ);
   }

   public List<Object[]> getPotionEffects() {
      ArrayList var1 = new ArrayList();
      if (this.living() != null) {
         for (PotionEffect var3 : this.living().getActivePotionEffects()) {
            var1.add(new Object[]{Potion.potionTypes[var3.getPotionID()].getName(), var3.getAmplifier(), var3.getDuration()});
         }
      }

      return var1;
   }

   public ItemStack getArmorInSlot(int var1) {
      return this.living() == null ? null : ItemStack.of(this.living().getCurrentArmor(var1));
   }

   public double getSpeed() {
      return Math.hypot(this.entity.motionX, this.entity.motionZ);
   }

   public int getSwingProgress() {
      return this.living() == null ? 0 : this.living().swingProgressInt;
   }

   public float getPrevSwingProgress() {
      return this.living() == null ? 0.0F : this.living().prevSwingProgress;
   }

   public int getTicksExisted() {
      return this.entity.ticksExisted;
   }

   public float getYaw() {
      return this.entity.rotationYaw;
   }

   public int getFireResistance() {
      return this.entity.fireResistance;
   }

   public float getPrevYaw() {
      return this.entity.prevRotationYaw;
   }

   public float getPrevPitch() {
      return this.entity.prevRotationPitch;
   }

   public boolean isCreative() {
      return this.player() != null && this.player().capabilities.isCreativeMode;
   }

   public boolean isCollided() {
      return this.entity.isCollided;
   }

   public boolean isCollidedHorizontally() {
      return this.entity.isCollidedHorizontally;
   }

   public boolean isCollidedVertically() {
      return this.entity.isCollidedVertically;
   }

   public boolean isDead() {
      return this.entity.isDead || this.living() != null && this.living().getHealth() <= 0.0F;
   }

   public int getHunger() {
      return this.player() == null ? 0 : this.player().getFoodStats().getFoodLevel();
   }

   public float getSaturation() {
      return this.player() == null ? 0.0F : this.player().getFoodStats().getSaturationLevel();
   }

   public float getAir() {
      return this.entity.getAir();
   }

   public boolean isInvisible() {
      return this.entity.isInvisible();
   }

   public boolean isInWater() {
      return this.entity.isInWater();
   }

   public boolean isInLava() {
      return this.entity.isInLava();
   }

   public boolean isInLiquid() {
      return this.entity.isInWater() || this.entity.isInLava();
   }

   public Entity getFisher() {
      return this.entity instanceof EntityFishHook ? of(((EntityFishHook)this.entity).angler) : null;
   }

   public boolean isOnLadder() {
      return this.living() != null && this.living().isOnLadder();
   }

   public boolean isOnEdge() {
      return this.entity.onGround
         && this.entity
            .worldObj
            .getCollidingBoundingBoxes(this.entity, this.entity.getEntityBoundingBox().offset(this.entity.motionX, -1.0, this.entity.motionZ))
            .isEmpty();
   }

   public boolean isSprinting() {
      return this.entity.isSprinting();
   }

   public boolean isSneaking() {
      return this.entity.isSneaking();
   }

   public boolean isUsingItem() {
      return this.player() != null && this.player().isUsingItem();
   }

   public boolean onGround() {
      return this.entity.onGround;
   }

   public void setMotion(double var1, double var3, double var5) {
      this.entity.motionX = var1;
      this.entity.motionY = var3;
      this.entity.motionZ = var5;
   }

   public Vec3 getMotion() {
      return new Vec3(this.entity.motionX, this.entity.motionY, this.entity.motionZ);
   }

   public void setPitch(float var1) {
      this.entity.rotationPitch = var1;
   }

   public void setYaw(float var1) {
      this.entity.rotationYaw = var1;
   }

   public void setPosition(Vec3 var1) {
      this.entity.setPosition(var1.x, var1.y, var1.z);
   }

   public void setPosition(double var1, double var3, double var5) {
      this.entity.setPosition(var1, var3, var5);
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
