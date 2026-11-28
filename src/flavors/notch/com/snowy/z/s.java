package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.rotation.PacketRotation;
import com.snowy.util.GameAccess;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelOutboundHandlerAdapter;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.ChannelPromise;
import io.netty.channel.ChannelHandler.Sharable;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class s {
   private static final Logger LOGGER = LogManager.getLogger(S.d("vpO5k+if+lCZaA==", 957532969));
   private static final String NAME = S.d("b5Qsg3lqM7hktk2Z4QLZtZAgxv+0cpIbbExrdFbZdTpV5hSZFjM=", -1694312895);
   private static boolean pendingForce;
   private static float forceYaw;
   private static float forcePitch = Float.NaN;
   private static boolean pendingRestore;
   private static float restoreYaw;
   private static float restorePitch;
   private static boolean wireKnown;
   private static float wireYaw;
   private static float wirePitch;
   private static volatile Float lastForcedYaw;
   private static final s.Handler HANDLER = new s.Handler();
   private static volatile long lastAttackOnWire;
   private static final AtomicInteger placements = new AtomicInteger();
   private static final AtomicInteger turnedAfterPlacement = new AtomicInteger();
   private static boolean placementPending;
   private static volatile float placementYaw;
   private static volatile float placementPitch;
   private static volatile boolean placementLookKnown;
   private static boolean pendingKnown;
   private static float pendingYaw;
   private static float pendingPitch;
   private static final AtomicInteger serverMisses = new AtomicInteger();
   private static final AtomicInteger sameLookAgain = new AtomicInteger();
   private static final AtomicInteger restored = new AtomicInteger();
   private static boolean wirePosKnown;
   private static double wireX;
   private static double wireY;
   private static double wireZ;
   private static boolean wireSneaking;
   private static cj pendingBlock;
   private static int pendingFace;
   private static double clickX;
   private static double clickY;
   private static double clickZ;
   private static boolean clickSneaking;
   private static volatile boolean wireSprinting;
   private static volatile boolean lastAttackSprinting;
   private static final AtomicInteger transactionReplies = new AtomicInteger();
   private static final AtomicInteger keepAliveReplies = new AtomicInteger();

   private s() {
   }

   public static void notePlacementLook(float var0, float var1) {
      placementYaw = var0;
      placementPitch = var1;
      placementLookKnown = true;
   }

   public static int sameLookAgain() {
      return sameLookAgain.get();
   }

   public static int restored() {
      return restored.get();
   }

   public static int serverMisses() {
      return serverMisses.get();
   }

   public static int placements() {
      return placements.get();
   }

   public static int turnedAfterPlacement() {
      return turnedAfterPlacement.get();
   }

   public static long lastAttackOnWire() {
      return lastAttackOnWire;
   }

   public static boolean lastAttackSprinting() {
      return lastAttackSprinting;
   }

   public static boolean serverSprinting() {
      return wireSprinting;
   }

   public static Float lastForcedYaw() {
      return lastForcedYaw;
   }

   public static int transactionReplies() {
      return transactionReplies.get();
   }

   public static int keepAliveReplies() {
      return keepAliveReplies.get();
   }

   public static boolean forceNextMovementYaw(float var0, float var1, float var2) {
      return forceNextMovementLook(var0, Float.NaN, var1, var2);
   }

   public static boolean forceNextMovementLook(final float var0, final float var1, final float var2, final float var3) {
      lastForcedYaw = null;
      Channel var4 = channel();
      if (var4 == null) {
         return false;
      }

      var4.eventLoop().execute(new Runnable() {
         @Override
         public void run() {
            s.forceYaw = var0;
            s.forcePitch = var1;
            s.restoreYaw = var2;
            s.restorePitch = var3;
            s.pendingForce = true;
         }
      });
      return true;
   }

   private static Channel channel() {
      bcy var0 = ave.A().u();
      if (var0 != null && var0.a() != null) {
         Channel var1 = GameAccess.channel(var0.a());
         return var1 != null && var1.isOpen() ? var1 : null;
      } else {
         return null;
      }
   }

   public static void remove() {
      Channel var0 = channel();
      if (var0 != null) {
         try {
            ChannelPipeline var1 = var0.pipeline();
            if (var1.get(S.d("2jKOxsdXjhiIzgCZCwwVA01T9A5Mq2gIVzGtLdN7eQk/qTX5mXU=", 454873512)) != null) {
               var1.remove(S.d("U8Ooth8MBU+d1JoEcwPUGMmPdsk6CsCrYlhWOmGp9Ug9NuZVvlA=", -307478768));
            }
         } catch (Throwable var2) {
            LOGGER.debug(
               S.d("rzWVv8YJFgHXHjkM8UsvaJxeeCwCmFd6PLkM+wtWa5RLpw60Ecph56JFLS6GOUpUSVNW8pEShNh7hNkRqTchI9DqdKBF/r2mRV3kP7xGFsqXpexs", -412177135), var2
            );
         }
      }
   }

   public static void ensurePlaced() {
      Channel var0 = channel();
      if (var0 != null) {
         try {
            ChannelPipeline var1 = var0.pipeline();
            List var2 = var1.names();
            int var3 = var2.indexOf(S.d("Yvio7rf6C+YrUh7+mlVzjT1uPMTR0eN+ovLR1wZgzhcAogRsBn8=", -198959326));
            int var4 = var2.indexOf(S.d("h/5P0WnOO36gq8BZuAo=", -382421204));
            int var5 = var4 >= 0 ? var4 + 1 : 0;
            if (var3 == var5) {
               return;
            }

            if (var3 >= 0) {
               var1.remove(S.d("cFzpxmkE9NH9TT1tvzX51lI9WUuaxuCr5H7O7qGf6N7yII9EfjM=", -238476584));
            }

            if (var4 >= 0) {
               var1.addAfter(S.d("oUhjJwlp8atTiXefh0A=", -62353088), S.d("kZ2SnmOeUb9mbaK/qXii84TVIA81aQM1wEUGFjUBrxbtK5RuhAM=", -33640324), HANDLER);
            } else {
               var1.addFirst(S.d("L7yTxOzC/U3f1stLhPdlDUG+dCXvdf8Q9WaGPdAFdR3KCu/HfgA=", 945298036), HANDLER);
            }
         } catch (Throwable var6) {
            LOGGER.debug(
               S.d("wd5aZKwotXcmo7EgD0TCikQlTRcFYUaWHuf0P3wa1DaJiuhDi/a8igL98BwgzQV5CiioW1OGT9BX9EQEUcvEAKZRqToM6Kt4B/HR+YVSTkDhlw==", 1407700352), var6
            );
         }
      }
   }

   @Sharable
   private static final class Handler extends ChannelOutboundHandlerAdapter {
      private Handler() {
      }

      public void write(ChannelHandlerContext var1, Object var2, ChannelPromise var3) throws Exception {
         if (var2 instanceof is) {
            is.a var4 = ((is)var2).b();
            if (var4 == is.a.a) {
               s.wireSneaking = true;
            } else if (var4 == is.a.b) {
               s.wireSneaking = false;
            }

            if (var4 == is.a.d) {
               s.wireSprinting = true;
            } else if (var4 == is.a.e) {
               s.wireSprinting = false;
            }
         }

         if (var2 instanceof ii) {
            s.transactionReplies.incrementAndGet();
         } else if (var2 instanceof io) {
            s.keepAliveReplies.incrementAndGet();
         }

         if (var2 instanceof in && ((in)var2).a() == in.a.b) {
            s.lastAttackSprinting = s.wireSprinting;
            s.lastAttackOnWire = System.nanoTime();
         }

         if (var2 instanceof ja && ((ja)var2).b() != 255) {
            s.placements.incrementAndGet();
            s.placementPending = true;
            ja var16 = (ja)var2;
            s.pendingBlock = s.wirePosKnown ? var16.a() : null;
            s.pendingFace = var16.b();
            s.clickX = s.wireX;
            s.clickY = s.wireY;
            s.clickZ = s.wireZ;
            s.clickSneaking = s.wireSneaking;
            s.pendingKnown = s.placementLookKnown;
            s.pendingYaw = s.placementYaw;
            s.pendingPitch = s.placementPitch;
            s.placementLookKnown = false;
         }

         if (var2 instanceof ip) {
            try {
               var2 = this.rewrite((ip)var2);
            } catch (Throwable var15) {
               s.LOGGER.debug(S.d("jZm/AUXSuznOfh9tHhdo5XVT6mGyE3xp1JkWSZfU0W+WorNqQjsmRw==", -1889811508), var15);
            }

            if (s.placementPending && s.pendingBlock != null && s.wireKnown) {
               double var17 = s.clickY + (s.clickSneaking ? 1.54 : 1.62);
               float var6 = s.wireYaw;
               float var7 = s.wirePitch;
               float var8 = ns.b(-var6 * (float) (Math.PI / 180.0) - (float) Math.PI);
               float var9 = ns.a(-var6 * (float) (Math.PI / 180.0) - (float) Math.PI);
               float var10 = -ns.b(-var7 * (float) (Math.PI / 180.0));
               float var11 = ns.a(-var7 * (float) (Math.PI / 180.0));
               aui var12 = new aui(s.clickX, var17, s.clickZ);
               aui var13 = var12.b(var9 * var10 * 6.0, var11 * 6.0, var8 * var10 * 6.0);
               auh var14 = new aug(s.pendingBlock, s.pendingBlock.a(1, 1, 1)).a(var12, var13);
               if (var14 == null || var14.b == null || var14.b.a() != s.pendingFace) {
                  s.serverMisses.incrementAndGet();
               }
            }

            if (var2 instanceof ip && ((ip)var2).g()) {
               ip var18 = (ip)var2;
               s.wirePosKnown = true;
               s.wireX = var18.a();
               s.wireY = var18.b();
               s.wireZ = var18.c();
            }

            s.pendingBlock = null;
            if (s.placementPending) {
               s.placementPending = false;
               if (s.pendingKnown && s.wireKnown && (s.wireYaw != s.pendingYaw || s.wirePitch != s.pendingPitch)) {
                  s.turnedAfterPlacement.incrementAndGet();
               }
            }
         }

         super.write(var1, var2, var3);
      }

      private ip rewrite(ip var1) {
         ip var2 = var1;
         if (s.pendingForce) {
            s.pendingForce = false;
            boolean var3 = var1.h();
            float var4 = !Float.isNaN(s.forcePitch) ? s.forcePitch : (var3 ? var1.e() : (s.wireKnown ? s.wirePitch : var1.e()));
            if (!var3 && s.wireKnown && s.forceYaw == s.wireYaw && var4 == s.wirePitch) {
               s.lastForcedYaw = s.forceYaw;
            } else {
               s.pendingRestore = true;
               var2 = withLook(var1, s.forceYaw, var4);
               s.lastForcedYaw = var2.d();
            }
         } else if (s.pendingRestore) {
            s.pendingRestore = false;
            if (!var1.h() && (!s.wireKnown || s.restoreYaw != s.wireYaw || s.restorePitch != s.wirePitch)) {
               var2 = withLook(var1, s.restoreYaw, s.restorePitch);
               s.restored.incrementAndGet();
            }
         }

         if (var2.h() && s.wireKnown && var2.d() == s.wireYaw && var2.e() == s.wirePitch) {
            s.sameLookAgain.incrementAndGet();
         }

         if (var2.h()) {
            s.wireKnown = true;
            s.wireYaw = var2.d();
            s.wirePitch = var2.e();
         }

         return var2;
      }

      private static ip withLook(ip var0, float var1, float var2) {
         if (var0.h() && PacketRotation.apply(var0, var1, var2)) {
            return var0;
         } else {
            return (ip)(var0.g() ? new ip.b(var0.a(), var0.b(), var0.c(), var1, var2, var0.f()) : new ip.c(var1, var2, var0.f()));
         }
      }
   }
}
