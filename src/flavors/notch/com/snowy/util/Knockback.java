package com.snowy.util;

import java.util.List;
import pz.a;

public final class Knockback {
   private static final double WEAK_SIDEWAYS = 0.1;
   private static final double WEAK_UP = 0.2;
   private static final long HIT_HURT_MS = 400L;
   private static volatile long lastRealPushAt;
   private static volatile int hitPushes;
   private static volatile boolean serverBurning;
   private static boolean watching;
   private static volatile double lastPushSideways;
   private static volatile double lastPushUp;
   private static volatile double lastPushX;
   private static volatile double lastPushZ;

   private Knockback() {
   }

   public static synchronized void init() {
      if (!watching) {
         watching = true;
         InboundPackets.watch(new InboundPackets.Watcher() {
            @Override
            public void seen(ff<?> var1) {
               Knockback.noteServerPacket(var1);
            }
         });
      }
   }

   private static void noteServerPacket(ff<?> var0) {
      if (var0 instanceof he || var0 instanceof gt) {
         serverBurning = false;
      } else if (var0 instanceof hk) {
         hk var1 = (hk)var0;
         bew var2 = ave.A().h;
         List var3 = var1.a();
         if (var2 != null && var1.b() == var2.F() && var3 != null) {
            for (Object var5 : var3) {
               a var6 = (a)var5;
               if (var6.a() == 0 && var6.b() instanceof Byte) {
                  serverBurning = ((Byte)var6.b() & 1) != 0;
               }
            }
         }
      }
   }

   public static boolean onFire(bew var0) {
      return var0 != null && (var0.at() || serverBurning || var0.ab());
   }

   public static boolean selfOnFire() {
      return onFire(ave.A().h);
   }

   public static boolean isEnvironmental(hm var0) {
      bew var1 = ave.A().h;
      if (var1 != null && var0.a() == var1.F() && onFire(var1)) {
         double var2 = Math.hypot(var0.b(), var0.d()) / 8000.0;
         double var4 = var0.c() / 8000.0;
         return var2 < 0.1 && var4 < 0.2;
      } else {
         return false;
      }
   }

   public static void onVelocityHandled(hm var0) {
      bew var1 = ave.A().h;
      if (var1 != null && var0.a() == var1.F() && !isEnvironmental(var0) && (var0.b() != 0 || var0.c() != 0 || var0.d() != 0)) {
         lastRealPushAt = System.currentTimeMillis();
         double var2 = Math.hypot(var0.b(), var0.d()) / 8000.0;
         double var4 = var0.c() / 8000.0;
         if (var2 >= 0.1 || var4 >= 0.2) {
            lastPushSideways = var2;
            lastPushUp = var4;
            lastPushX = var0.b() / 8000.0;
            lastPushZ = var0.d() / 8000.0;
            hitPushes++;
         }
      }
   }

   public static int hitPushes() {
      return hitPushes;
   }

   public static double lastPushSideways() {
      return lastPushSideways;
   }

   public static double lastPushUp() {
      return lastPushUp;
   }

   public static double lastPushX() {
      return lastPushX;
   }

   public static double lastPushZ() {
      return lastPushZ;
   }

   public static boolean hurtByEnvironment(bew var0) {
      return onFire(var0) && System.currentTimeMillis() - lastRealPushAt > 400L;
   }
}
