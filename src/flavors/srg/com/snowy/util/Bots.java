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
         } else if (var0.func_147114_u() != null && var0.func_147114_u().func_175102_a(var1.func_110124_au()) != null) {
            UUID var2 = var1.func_110124_au();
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
         FIRST_SEEN.put(var0, new double[]{var0.field_70165_t, var0.field_70161_v, 0.0});
         return false;
      } else if (var1[2] != 0.0) {
         return true;
      } else {
         double var2 = var0.field_70165_t - var1[0];
         double var4 = var0.field_70161_v - var1[1];
         if (var2 * var2 + var4 * var4 > 1.0) {
            var1[2] = 1.0;
            return true;
         } else {
            return false;
         }
      }
   }
}
