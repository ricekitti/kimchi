package com.snowy.util;

import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.DataWatcher.WatchableObject;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S01PacketJoinGame;
import net.minecraft.network.play.server.S07PacketRespawn;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.network.play.server.S1CPacketEntityMetadata;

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
            public void seen(Packet<?> var1) {
               Knockback.noteServerPacket(var1);
            }
         });
      }
   }

   private static void noteServerPacket(Packet<?> var0) {
      if (var0 instanceof S07PacketRespawn || var0 instanceof S01PacketJoinGame) {
         serverBurning = false;
      } else if (var0 instanceof S1CPacketEntityMetadata) {
         S1CPacketEntityMetadata var1 = (S1CPacketEntityMetadata)var0;
         EntityPlayerSP var2 = Minecraft.func_71410_x().field_71439_g;
         List var3 = var1.func_149376_c();
         if (var2 != null && var1.func_149375_d() == var2.func_145782_y() && var3 != null) {
            for (Object var5 : var3) {
               WatchableObject var6 = (WatchableObject)var5;
               if (var6.func_75672_a() == 0 && var6.func_75669_b() instanceof Byte) {
                  serverBurning = ((Byte)var6.func_75669_b() & 1) != 0;
               }
            }
         }
      }
   }

   public static boolean onFire(EntityPlayerSP var0) {
      return var0 != null && (var0.func_70027_ad() || serverBurning || var0.func_180799_ab());
   }

   public static boolean selfOnFire() {
      return onFire(Minecraft.func_71410_x().field_71439_g);
   }

   public static boolean isEnvironmental(S12PacketEntityVelocity var0) {
      EntityPlayerSP var1 = Minecraft.func_71410_x().field_71439_g;
      if (var1 != null && var0.func_149412_c() == var1.func_145782_y() && onFire(var1)) {
         double var2 = Math.hypot(var0.func_149411_d(), var0.func_149409_f()) / 8000.0;
         double var4 = var0.func_149410_e() / 8000.0;
         return var2 < 0.1 && var4 < 0.2;
      } else {
         return false;
      }
   }

   public static void onVelocityHandled(S12PacketEntityVelocity var0) {
      EntityPlayerSP var1 = Minecraft.func_71410_x().field_71439_g;
      if (var1 != null
         && var0.func_149412_c() == var1.func_145782_y()
         && !isEnvironmental(var0)
         && (var0.func_149411_d() != 0 || var0.func_149410_e() != 0 || var0.func_149409_f() != 0)) {
         lastRealPushAt = System.currentTimeMillis();
         double var2 = Math.hypot(var0.func_149411_d(), var0.func_149409_f()) / 8000.0;
         double var4 = var0.func_149410_e() / 8000.0;
         if (var2 >= 0.1 || var4 >= 0.2) {
            lastPushSideways = var2;
            lastPushUp = var4;
            lastPushX = var0.func_149411_d() / 8000.0;
            lastPushZ = var0.func_149409_f() / 8000.0;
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

   public static boolean hurtByEnvironment(EntityPlayerSP var0) {
      return onFire(var0) && System.currentTimeMillis() - lastRealPushAt > 400L;
   }
}
