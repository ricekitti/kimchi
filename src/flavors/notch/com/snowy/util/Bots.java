package com.snowy.util;

import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;

public final class Bots {
   private static final double MOVED = 1.0;
   private static final Map<wn, double[]> FIRST_SEEN = new WeakHashMap<>();

   private Bots() {
   }

   public static boolean isBot(ave var0, wn var1) {
      try {
         if (hasMoved(var1)) {
            return false;
         } else if (var0.u() != null && var0.u().a(var1.aK()) != null) {
            UUID var2 = var1.aK();
            return var2 != null && var2.version() == 2;
         } else {
            return true;
         }
      } catch (Throwable var3) {
         return false;
      }
   }

   private static boolean hasMoved(wn var0) {
      double[] var1 = FIRST_SEEN.get(var0);
      if (var1 == null) {
         FIRST_SEEN.put(var0, new double[]{var0.s, var0.u, 0.0});
         return false;
      } else if (var1[2] != 0.0) {
         return true;
      } else {
         double var2 = var0.s - var1[0];
         double var4 = var0.u - var1[1];
         if (var2 * var2 + var4 * var4 > 1.0) {
            var1[2] = 1.0;
            return true;
         } else {
            return false;
         }
      }
   }
}
