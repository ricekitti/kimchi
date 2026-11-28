package com.snowy.util;

import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;

public final class Bots {
   private static final double MOVED = 1.0;
   private static final Map<EntityPlayer, double[]> FIRST_SEEN = new WeakHashMap<>();

   private Bots() {
   }

   public static boolean isBot(Minecraft var0, EntityPlayer var1) {
      try {
         if (hasMoved(var1)) {
            return false;
         } else if (var0.getNetHandler() != null && var0.getNetHandler().getPlayerInfo(var1.getUniqueID()) != null) {
            UUID var2 = var1.getUniqueID();
            return var2 != null && var2.version() == 2;
         } else {
            return true;
         }
      } catch (Throwable var3) {
         return false;
      }
   }

   private static boolean hasMoved(EntityPlayer var0) {
      double[] var1 = FIRST_SEEN.get(var0);
      if (var1 == null) {
         FIRST_SEEN.put(var0, new double[]{var0.posX, var0.posZ, 0.0});
         return false;
      } else if (var1[2] != 0.0) {
         return true;
      } else {
         double var2 = var0.posX - var1[0];
         double var4 = var0.posZ - var1[1];
         if (var2 * var2 + var4 * var4 > 1.0) {
            var1[2] = 1.0;
            return true;
         } else {
            return false;
         }
      }
   }
}
