package com.snowy.script;

import com.snowy.util.Weapons;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_26934808;
import net.minecraft.unmapped.C_30281404;
import net.minecraft.unmapped.C_32594356;
import net.minecraft.unmapped.C_40996800;
import net.minecraft.unmapped.C_42232651;
import net.minecraft.unmapped.C_71021207;
import net.minecraft.unmapped.C_71827890;
import net.minecraft.unmapped.C_74425583;
import net.minecraft.unmapped.C_82690114;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_97147141;

public class Entity {
   public String type;
   public int entityId;
   public boolean isLiving;
   public boolean isPlayer;
   public boolean isUser;
   final C_42232651 entity;

   Entity(C_42232651 var1) {
      this.entity = var1;
      this.type = var1.getClass().getSimpleName();
      this.entityId = var1.m_27036738();
      this.isLiving = var1 instanceof C_74425583;
      this.isPlayer = var1 instanceof C_40996800;
      this.isUser = var1 == Minecraft.m_20213497().f_28396371;
   }

   static Entity of(C_42232651 var0) {
      return var0 == null ? null : new Entity(var0);
   }

   public static void clearCache() {
   }

   private C_74425583 living() {
      return this.entity instanceof C_74425583 ? (C_74425583)this.entity : null;
   }

   private C_40996800 player() {
      return this.entity instanceof C_40996800 ? (C_40996800)this.entity : null;
   }

   public boolean allowEditing() {
      return this.player() != null && this.player().f_77844715.f_90521408;
   }

   public double distanceTo(Vec3 var1) {
      return Math.sqrt(this.distanceToSq(var1));
   }

   public double distanceToSq(Vec3 var1) {
      return this.entity.m_84092620(var1.x, var1.y, var1.z);
   }

   public double distanceToGround() {
      C_82690114 var1 = this.entity.m_41837471();

      for (double var2 = 0.0; var2 < this.entity.f_31030949; var2 += 0.1) {
         if (!this.entity.f_94306729.m_96987242(this.entity, var1.m_64578311(0.0, -var2, 0.0)).isEmpty()) {
            return var2;
         }
      }

      return this.entity.f_31030949;
   }

   public boolean isHoldingBlock() {
      C_88708284 var1 = this.living() == null ? null : this.living().m_68650840();
      return var1 != null && var1.m_23235460() instanceof C_71827890;
   }

   public boolean isHoldingWeapon() {
      C_88708284 var1 = this.living() == null ? null : this.living().m_68650840();
      return Weapons.isWeapon(var1);
   }

   public float getAbsorption() {
      return this.living() == null ? 0.0F : this.living().m_25185826();
   }

   public Vec3 getBlockPosition() {
      return Vec3.of(new C_32594356(this.entity));
   }

   public String getDisplayName() {
      return this.entity.m_33641726().m_42269114();
   }

   public Entity getRidingEntity() {
      return of(this.entity.f_03824457);
   }

   public Entity getRiddenByEntity() {
      return of(this.entity.f_31600557);
   }

   public Vec3 getServerPosition() {
      return new Vec3(this.entity.f_16319839 / 32.0, this.entity.f_59722398 / 32.0, this.entity.f_79826809 / 32.0);
   }

   public int getExperienceLevel() {
      return this.player() == null ? 0 : this.player().f_48390255;
   }

   public float getExperience() {
      return this.player() == null ? 0.0F : this.player().f_61630801;
   }

   public float getFallDistance() {
      return this.entity.f_80036488;
   }

   public String getUUID() {
      return this.entity.m_90846921().toString();
   }

   public String getCustomNameTag() {
      return this.entity.m_76362430();
   }

   public double getBPS() {
      return Math.hypot(this.entity.f_78826675 - this.entity.f_59999765, this.entity.f_97691941 - this.entity.f_88346412) * 20.0;
   }

   public String getFacing() {
      return this.entity.m_84238342().m_50212521();
   }

   public float getHealth() {
      return this.living() == null ? 0.0F : this.living().m_09697920();
   }

   public boolean isSleeping() {
      return this.player() != null && this.player().m_18110524();
   }

   public float getEyeHeight() {
      return this.entity.m_75246573();
   }

   public float getHeight() {
      return this.entity.f_80245663;
   }

   public float getWidth() {
      return this.entity.f_89295741;
   }

   public boolean isBurning() {
      return this.entity.m_52552341();
   }

   public ItemStack getHeldItem() {
      return this.living() == null ? null : ItemStack.of(this.living().m_68650840());
   }

   public int getHurtTime() {
      return this.living() == null ? 0 : this.living().f_51635995;
   }

   public boolean isConsuming() {
      return this.player() != null && this.player().m_14571956();
   }

   public Vec3 getLastPosition() {
      return new Vec3(this.entity.f_09368719, this.entity.f_93723721, this.entity.f_84066837);
   }

   public float getMaxHealth() {
      return this.living() == null ? 0.0F : this.living().m_42484344();
   }

   public int getMaxHurtTime() {
      return this.living() == null ? 0 : this.living().f_08273840;
   }

   public String getName() {
      return this.entity.m_98997855();
   }

   public NetworkPlayer getNetworkPlayer() {
      if (this.player() != null && Minecraft.m_20213497().m_55181026() != null) {
         C_97147141 var1 = Minecraft.m_20213497().m_55181026().m_00890679(this.entity.m_90846921());
         return var1 == null ? null : new NetworkPlayer(var1);
      } else {
         return null;
      }
   }

   public float getPitch() {
      return this.entity.f_03549461;
   }

   public Vec3 getPosition() {
      return new Vec3(this.entity.f_78826675, this.entity.f_31030949, this.entity.f_97691941);
   }

   public List<Object[]> getPotionEffects() {
      ArrayList var1 = new ArrayList();
      if (this.living() != null) {
         for (C_30281404 var3 : this.living().m_90679760()) {
            var1.add(new Object[]{C_26934808.f_21633586[var3.m_18765928()].m_14916878(), var3.m_93377630(), var3.m_58936292()});
         }
      }

      return var1;
   }

   public ItemStack getArmorInSlot(int var1) {
      return this.living() == null ? null : ItemStack.of(this.living().m_37372558(var1));
   }

   public double getSpeed() {
      return Math.hypot(this.entity.f_24826402, this.entity.f_21201587);
   }

   public int getSwingProgress() {
      return this.living() == null ? 0 : this.living().f_06061990;
   }

   public float getPrevSwingProgress() {
      return this.living() == null ? 0.0F : this.living().f_67244135;
   }

   public int getTicksExisted() {
      return this.entity.f_41909716;
   }

   public float getYaw() {
      return this.entity.f_80130373;
   }

   public int getFireResistance() {
      return this.entity.f_46415554;
   }

   public float getPrevYaw() {
      return this.entity.f_74900774;
   }

   public float getPrevPitch() {
      return this.entity.f_45219594;
   }

   public boolean isCreative() {
      return this.player() != null && this.player().f_77844715.f_63336874;
   }

   public boolean isCollided() {
      return this.entity.f_86800074;
   }

   public boolean isCollidedHorizontally() {
      return this.entity.f_76585361;
   }

   public boolean isCollidedVertically() {
      return this.entity.f_09676126;
   }

   public boolean isDead() {
      return this.entity.f_42219270 || this.living() != null && this.living().m_09697920() <= 0.0F;
   }

   public int getHunger() {
      return this.player() == null ? 0 : this.player().m_78327552().m_29515665();
   }

   public float getSaturation() {
      return this.player() == null ? 0.0F : this.player().m_78327552().m_46919241();
   }

   public float getAir() {
      return this.entity.m_57296419();
   }

   public boolean isInvisible() {
      return this.entity.m_69151229();
   }

   public boolean isInWater() {
      return this.entity.m_26067036();
   }

   public boolean isInLava() {
      return this.entity.m_16897760();
   }

   public boolean isInLiquid() {
      return this.entity.m_26067036() || this.entity.m_16897760();
   }

   public Entity getFisher() {
      return this.entity instanceof C_71021207 ? of(((C_71021207)this.entity).f_79785162) : null;
   }

   public boolean isOnLadder() {
      return this.living() != null && this.living().m_05676876();
   }

   public boolean isOnEdge() {
      return this.entity.f_47825615
         && this.entity.f_94306729.m_96987242(this.entity, this.entity.m_41837471().m_64578311(this.entity.f_24826402, -1.0, this.entity.f_21201587)).isEmpty();
   }

   public boolean isSprinting() {
      return this.entity.m_27780286();
   }

   public boolean isSneaking() {
      return this.entity.m_40164672();
   }

   public boolean isUsingItem() {
      return this.player() != null && this.player().m_14571956();
   }

   public boolean onGround() {
      return this.entity.f_47825615;
   }

   public void setMotion(double var1, double var3, double var5) {
      this.entity.f_24826402 = var1;
      this.entity.f_35148123 = var3;
      this.entity.f_21201587 = var5;
   }

   public Vec3 getMotion() {
      return new Vec3(this.entity.f_24826402, this.entity.f_35148123, this.entity.f_21201587);
   }

   public void setPitch(float var1) {
      this.entity.f_03549461 = var1;
   }

   public void setYaw(float var1) {
      this.entity.f_80130373 = var1;
   }

   public void setPosition(Vec3 var1) {
      this.entity.m_70517412(var1.x, var1.y, var1.z);
   }

   public void setPosition(double var1, double var3, double var5) {
      this.entity.m_70517412(var1, var3, var5);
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
