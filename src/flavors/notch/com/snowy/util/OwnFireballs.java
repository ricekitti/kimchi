package com.snowy.util;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public final class OwnFireballs {
   private static final long CLAIM_MS = 700L;
   private static final double CLAIM_RANGE = 4.0;
   private static final long GONE_MS = 500L;
   private static final double NEAR = 6.0;
   private static long thrownAt;
   private static final Map<Integer, double[]> ours = new HashMap<>();

   private OwnFireballs() {
   }

   public static void onSend(ff<?> var0) {
      if (var0 instanceof ja) {
         zx var1 = ((ja)var0).c();
         if (var1 != null && var1.b() == zy.bL) {
            thrownAt = System.currentTimeMillis();
         }
      }
   }

   public static void tick() {
      ave var0 = ave.A();
      long var1 = System.currentTimeMillis();
      if (var0.h != null && var0.f != null) {
         for (pk var4 : var0.f.f) {
            if (var4 instanceof ws) {
               double[] var5 = ours.get(var4.F());
               if (var5 != null) {
                  if (!var4.I) {
                     var5[0] = var4.s;
                     var5[1] = var4.t;
                     var5[2] = var4.u;
                     var5[3] = var1;
                  }
               } else if (var1 - thrownAt <= 700L && var4.W <= 5 && var0.h.g(var4) <= 4.0) {
                  ours.put(var4.F(), new double[]{var4.s, var4.t, var4.u, var1});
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

   public static boolean isOurs(pk var0) {
      return var0 != null && ours.containsKey(var0.F());
   }

   public static boolean pushingUs() {
      bew var0 = ave.A().h;
      if (var0 == null) {
         return false;
      }

      long var1 = System.currentTimeMillis();
      if (var1 - thrownAt <= 300L) {
         return true;
      }

      for (double[] var4 : ours.values()) {
         double var5 = var4[0] - var0.s;
         double var7 = var4[1] - var0.t;
         double var9 = var4[2] - var0.u;
         if (var1 - var4[3] <= 500.0 && var5 * var5 + var7 * var7 + var9 * var9 <= 36.0) {
            return true;
         }
      }

      return false;
   }
}
