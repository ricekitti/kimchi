package com.snowy.util;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;

public final class OwnFireballs {
   private static final long CLAIM_MS = 700L;
   private static final double CLAIM_RANGE = 4.0;
   private static final long GONE_MS = 500L;
   private static final double NEAR = 6.0;
   private static long thrownAt;
   private static final Map<Integer, double[]> ours = new HashMap<>();

   private OwnFireballs() {
   }

   public static void onSend(Packet<?> var0) {
      if (var0 instanceof C08PacketPlayerBlockPlacement) {
         ItemStack var1 = ((C08PacketPlayerBlockPlacement)var0).getStack();
         if (var1 != null && var1.getItem() == Items.fire_charge) {
            thrownAt = System.currentTimeMillis();
         }
      }
   }

   public static void tick() {
      Minecraft var0 = Minecraft.getMinecraft();
      long var1 = System.currentTimeMillis();
      if (var0.thePlayer != null && var0.theWorld != null) {
         for (Entity var4 : var0.theWorld.loadedEntityList) {
            if (var4 instanceof EntityFireball) {
               double[] var5 = ours.get(var4.getEntityId());
               if (var5 != null) {
                  if (!var4.isDead) {
                     var5[0] = var4.posX;
                     var5[1] = var4.posY;
                     var5[2] = var4.posZ;
                     var5[3] = var1;
                  }
               } else if (var1 - thrownAt <= 700L && var4.ticksExisted <= 5 && var0.thePlayer.getDistanceToEntity(var4) <= 4.0) {
                  ours.put(var4.getEntityId(), new double[]{var4.posX, var4.posY, var4.posZ, var1});
               }
            }
         }

         Iterator var6 = ours.values().iterator();

         while (var6.hasNext()) {
            if (var1 - ((double[])var6.next())[3] > 3000.0) {
               var6.remove();
            }
         }
      } else {
         ours.clear();
      }
   }

   public static boolean isOurs(Entity var0) {
      return var0 != null && ours.containsKey(var0.getEntityId());
   }

   public static boolean pushingUs() {
      EntityPlayerSP var0 = Minecraft.getMinecraft().thePlayer;
      if (var0 == null) {
         return false;
      }

      long var1 = System.currentTimeMillis();
      if (var1 - thrownAt <= 300L) {
         return true;
      }

      for (double[] var4 : ours.values()) {
         double var5 = var4[0] - var0.posX;
         double var7 = var4[1] - var0.posY;
         double var9 = var4[2] - var0.posZ;
         if (var1 - var4[3] <= 500.0 && var5 * var5 + var7 * var7 + var9 * var9 <= 36.0) {
            return true;
         }
      }

      return false;
   }
}
