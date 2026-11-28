package com.snowy.util;

import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_40996800;

public final class Bots {
   private static final double MOVED = 1.0;
   private static final Map<C_40996800, double[]> FIRST_SEEN = new WeakHashMap<>();

   private Bots() {
   }

   public static boolean isBot(Minecraft var0, C_40996800 var1) {
      try {
         if (hasMoved(var1)) {
            return false;
         } else if (var0.m_55181026() != null && var0.m_55181026().m_00890679(var1.m_90846921()) != null) {
            UUID var2 = var1.m_90846921();
            return var2 != null && var2.version() == 2;
         } else {
            return true;
         }
      } catch (Throwable var3) {
         return false;
      }
   }

   private static boolean hasMoved(C_40996800 var0) {
      double[] var1 = FIRST_SEEN.get(var0);
      if (var1 == null) {
         FIRST_SEEN.put(var0, new double[]{var0.f_78826675, var0.f_97691941, 0.0});
         return false;
      } else if (var1[2] != 0.0) {
         return true;
      } else {
         double var2 = var0.f_78826675 - var1[0];
         double var4 = var0.f_97691941 - var1[1];
         if (var2 * var2 + var4 * var4 > 1.0) {
            var1[2] = 1.0;
            return true;
         } else {
            return false;
         }
      }
   }
}
