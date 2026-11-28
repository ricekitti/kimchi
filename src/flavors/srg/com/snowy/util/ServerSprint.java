package com.snowy.util;

import com.snowy.z.Recovered_7;
import com.snowy.z.f;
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
         Action var7 = ((C0BPacketEntityAction)var0).func_180764_b();
         if (var7 == Action.START_SPRINTING || var7 == Action.STOP_SPRINTING) {
            spent = false;
         }
      } else if (var0 instanceof C02PacketUseEntity
         && ((C02PacketUseEntity)var0).func_149565_c() == net.minecraft.network.play.client.C02PacketUseEntity.Action.ATTACK) {
         Minecraft var1 = Minecraft.func_71410_x();
         EntityPlayerSP var2 = var1.field_71439_g;
         if (var2 != null && var1.field_71441_e != null) {
            Entity var3 = ((C02PacketUseEntity)var0).func_149564_a(var1.field_71441_e);
            if (var3 instanceof EntityLivingBase && !(var3 instanceof EntityArmorStand)) {
               EntityLivingBase var4 = (EntityLivingBase)var3;
               double var5 = var2.func_70685_l(var4) ? 36.0 : 9.0;
               if (!(var4.func_110143_aJ() <= 0.0F)
                  && var4.field_70725_aQ <= 0
                  && !(var2.func_70068_e(var4) >= var5)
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
      int var2 = var0.field_70173_aa;
      boolean var3 = var0.field_70143_R > 0.0F
         && !var0.field_70122_E
         && !var0.func_70617_f_()
         && !var0.func_70090_H()
         && !var0.func_70644_a(Potion.field_76440_q)
         && var0.field_70154_o == null;
      if (var1.func_145782_y() != landedOn || var2 - landedAt < 0 || var2 - landedAt >= 10) {
         landedOn = var1.func_145782_y();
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
      int var1 = f.roundTripTicks();
      if (var1 >= 0) {
         return var1;
      }

      NetworkPlayerInfo var2 = var0.func_147114_u() == null ? null : var0.func_147114_u().func_175102_a(var0.field_71439_g.func_110124_au());
      return var2 == null ? 0 : Math.max(0, Math.round(var2.func_178853_c() / 50.0F)) + 1;
   }

   public static boolean sprinting(EntityPlayerSP var0) {
      return var0 != null && GameAccess.serverSprinting(var0) && !spent;
   }

   public static boolean spent() {
      return spent;
   }

   public static boolean prepareStart(EntityPlayerSP var0) {
      if (var0 != null && !var0.func_70051_ag() && canStart(var0) && !Recovered_7.blocksSprint()) {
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
      return var0 != null && stoppedAt == var0.field_70173_aa;
   }

   public static void beforeMove(EntityPlayerSP var0) {
      if (stopThisTick) {
         var0.func_70031_b(false);
         stoppedAt = var0.field_70173_aa;
      } else if (startThisTick && !var0.func_70051_ag() && canStart(var0) && var0.field_70701_bs >= 0.8F && !Recovered_7.blocksSprint()) {
         var0.func_70031_b(true);
      }

      stopThisTick = false;
      startThisTick = false;
   }

   public static boolean canStart(EntityPlayerSP var0) {
      return (var0.func_71024_bL().func_75116_a() > 6 || var0.field_71075_bZ.field_75101_c)
         && !var0.func_71039_bw()
         && !var0.func_70644_a(Potion.field_76440_q)
         && !var0.func_70093_af()
         && !var0.field_70123_F;
   }
}
