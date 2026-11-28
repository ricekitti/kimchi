package com.snowy.util;

import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_04694721;
import net.minecraft.unmapped.C_27971442;
import net.minecraft.unmapped.C_42699272;
import net.minecraft.unmapped.C_47909326;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_61027059.C_95179189;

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
            public void seen(C_03562565<?> var1) {
               Knockback.noteServerPacket(var1);
            }
         });
      }
   }

   private static void noteServerPacket(C_03562565<?> var0) {
      if (var0 instanceof C_04694721 || var0 instanceof C_47909326) {
         serverBurning = false;
      } else if (var0 instanceof C_42699272) {
         C_42699272 var1 = (C_42699272)var0;
         C_57778754 var2 = Minecraft.m_20213497().f_28396371;
         List var3 = var1.m_11915367();
         if (var2 != null && var1.m_15683224() == var2.m_27036738() && var3 != null) {
            for (Object var5 : var3) {
               C_95179189 var6 = (C_95179189)var5;
               if (var6.m_34487317() == 0 && var6.m_25249027() instanceof Byte) {
                  serverBurning = ((Byte)var6.m_25249027() & 1) != 0;
               }
            }
         }
      }
   }

   public static boolean onFire(C_57778754 var0) {
      return var0 != null && (var0.m_52552341() || serverBurning || var0.m_16897760());
   }

   public static boolean selfOnFire() {
      return onFire(Minecraft.m_20213497().f_28396371);
   }

   public static boolean isEnvironmental(C_27971442 var0) {
      C_57778754 var1 = Minecraft.m_20213497().f_28396371;
      if (var1 != null && var0.m_74342766() == var1.m_27036738() && onFire(var1)) {
         double var2 = Math.hypot(var0.m_07745354(), var0.m_21923455()) / 8000.0;
         double var4 = var0.m_20197962() / 8000.0;
         return var2 < 0.1 && var4 < 0.2;
      } else {
         return false;
      }
   }

   public static void onVelocityHandled(C_27971442 var0) {
      C_57778754 var1 = Minecraft.m_20213497().f_28396371;
      if (var1 != null
         && var0.m_74342766() == var1.m_27036738()
         && !isEnvironmental(var0)
         && (var0.m_07745354() != 0 || var0.m_20197962() != 0 || var0.m_21923455() != 0)) {
         lastRealPushAt = System.currentTimeMillis();
         double var2 = Math.hypot(var0.m_07745354(), var0.m_21923455()) / 8000.0;
         double var4 = var0.m_20197962() / 8000.0;
         if (var2 >= 0.1 || var4 >= 0.2) {
            lastPushSideways = var2;
            lastPushUp = var4;
            lastPushX = var0.m_07745354() / 8000.0;
            lastPushZ = var0.m_21923455() / 8000.0;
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

   public static boolean hurtByEnvironment(C_57778754 var0) {
      return onFire(var0) && System.currentTimeMillis() - lastRealPushAt > 400L;
   }
}
