package com.snowy.util;

import com.snowy.z.Recovered_1f;
import com.snowy.z.h;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.network.play.client.C0BPacketEntityAction.Action;
import net.minecraft.potion.Potion;

public final class ServerSprint {
   private static boolean spent;
   private static boolean stopThisTick;
   private static boolean startThisTick;
   private static int stoppedAt = Integer.MIN_VALUE;
   private static int landedOn = -1;
   private static int landedAt = Integer.MIN_VALUE;
   private static boolean landedCrit;

   private ServerSprint() {
   }

   static void sent(Packet<?> var0) {
      if (var0 instanceof C0BPacketEntityAction) {
         Action var7 = ((C0BPacketEntityAction)var0).getAction();
         if (var7 == Action.START_SPRINTING || var7 == Action.STOP_SPRINTING) {
            spent = false;
         }
      } else if (var0 instanceof C02PacketUseEntity
         && ((C02PacketUseEntity)var0).getAction() == net.minecraft.network.play.client.C02PacketUseEntity.Action.ATTACK) {
         Minecraft var1 = Minecraft.getMinecraft();
         EntityPlayerSP var2 = var1.thePlayer;
         if (var2 != null && var1.theWorld != null) {
            Entity var3 = ((C02PacketUseEntity)var0).getEntityFromWorld(var1.theWorld);
            if (var3 instanceof EntityLivingBase && !(var3 instanceof EntityArmorStand)) {
               EntityLivingBase var4 = (EntityLivingBase)var3;
               double var5 = var2.canEntityBeSeen(var4) ? 36.0 : 9.0;
               if (!(var4.getHealth() <= 0.0F)
                  && var4.deathTime <= 0
                  && !(var2.getDistanceSqToEntity(var4) >= var5)
                  && (!(var4 instanceof EntityPlayer) || !Teams.isTeammate(var1, (EntityPlayer)var4))) {
                  if (lands(var2, var4) && !spent && GameAccess.serverSprinting(var2)) {
                     spent = true;
                  }
               }
            }
         }
      }
   }

   private static boolean lands(EntityPlayerSP var0, EntityLivingBase var1) {
      int var2 = var0.ticksExisted;
      boolean var3 = var0.fallDistance > 0.0F
         && !var0.onGround
         && !var0.isOnLadder()
         && !var0.isInWater()
         && !var0.isPotionActive(Potion.blindness)
         && var0.ridingEntity == null;
      if (var1.getEntityId() != landedOn || var2 - landedAt < 0 || var2 - landedAt >= 10) {
         landedOn = var1.getEntityId();
         landedAt = var2;
         landedCrit = var3;
         return true;
      } else if (var3 && !landedCrit) {
         landedCrit = true;
         return true;
      } else {
         return false;
      }
   }

   private static int roundTripTicks(Minecraft var0) {
      int var1 = h.roundTripTicks();
      if (var1 >= 0) {
         return var1;
      }

      NetworkPlayerInfo var2 = var0.getNetHandler() == null ? null : var0.getNetHandler().getPlayerInfo(var0.thePlayer.getUniqueID());
      return var2 == null ? 0 : Math.max(0, Math.round(var2.getResponseTime() / 50.0F)) + 1;
   }

   public static boolean sprinting(EntityPlayerSP var0) {
      return var0 != null && GameAccess.serverSprinting(var0) && !spent;
   }

   public static boolean spent() {
      return spent;
   }

   public static boolean prepareStart(EntityPlayerSP var0) {
      if (var0 != null && !var0.isSprinting() && canStart(var0) && !Recovered_1f.blocksSprint()) {
         startThisTick = true;
         return true;
      } else {
         return false;
      }
   }

   public static void requestStop() {
      stopThisTick = true;
   }

   public static boolean stoppedThisTick(EntityPlayerSP var0) {
      return var0 != null && stoppedAt == var0.ticksExisted;
   }

   public static void beforeMove(EntityPlayerSP var0) {
      if (stopThisTick) {
         var0.setSprinting(false);
         stoppedAt = var0.ticksExisted;
      } else if (startThisTick && !var0.isSprinting() && canStart(var0) && var0.moveForward >= 0.8F && !Recovered_1f.blocksSprint()) {
         var0.setSprinting(true);
      }

      stopThisTick = false;
      startThisTick = false;
   }

   public static boolean canStart(EntityPlayerSP var0) {
      return (var0.getFoodStats().getFoodLevel() > 6 || var0.capabilities.allowFlying)
         && !var0.isUsingItem()
         && !var0.isPotionActive(Potion.blindness)
         && !var0.isSneaking()
         && !var0.isCollidedHorizontally;
   }
}
