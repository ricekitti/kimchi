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
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.play.client.C00PacketKeepAlive;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.network.play.client.C0FPacketConfirmTransaction;
import net.minecraft.network.play.client.C03PacketPlayer.C05PacketPlayerLook;
import net.minecraft.network.play.client.C03PacketPlayer.C06PacketPlayerPosLook;
import net.minecraft.network.play.client.C0BPacketEntityAction.Action;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class t {
   private static final Logger LOGGER = LogManager.getLogger(S.d("LYrQpJIKIpiHinSQ", -1616116970));
   private static final String NAME = S.d("CZHyhS6M1LQNujotRF98AubM6EXL/11IwHn7TXNq4MvimEVolNg=", 925427341);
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
   private static final t.Handler HANDLER = new t.Handler();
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
   private static BlockPos pendingBlock;
   private static int pendingFace;
   private static double clickX;
   private static double clickY;
   private static double clickZ;
   private static boolean clickSneaking;
   private static volatile boolean wireSprinting;
   private static volatile boolean lastAttackSprinting;
   private static final AtomicInteger transactionReplies = new AtomicInteger();
   private static final AtomicInteger keepAliveReplies = new AtomicInteger();

   private t() {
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
            t.forceYaw = var0;
            t.forcePitch = var1;
            t.restoreYaw = var2;
            t.restorePitch = var3;
            t.pendingForce = true;
         }
      });
      return true;
   }

   private static Channel channel() {
      NetHandlerPlayClient var0 = Minecraft.func_71410_x().func_147114_u();
      if (var0 != null && var0.func_147298_b() != null) {
         Channel var1 = GameAccess.channel(var0.func_147298_b());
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
            if (var1.get(S.d("wTHKVfKkLTivQ41wf1ke9NyrMH1bkjW21h18CcOQH3zixA/jlOA=", -1394524751)) != null) {
               var1.remove(S.d("wIRLYkGeLJ2VKFyPRIcWhVffOcbc5eTfkh2ZHmS1+LZLzSHUbvw=", -1589868383));
            }
         } catch (Throwable var2) {
            LOGGER.debug(
               S.d("HsMdkZ9D1zEdG/VSevv8Z9xk/EkVDMv4HDhaTett/4hcXxvBARtEh0Pzz+U9OpPKALOXik0boH7E2YdNPY269MeEj3xJfYG9vBuoIY8qP60RoB6G", -435153379), var2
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
            int var3 = var2.indexOf(S.d("4xiS2OU/Jy6GXYnxSMTwrWf+kz2mKHnFtncoybmo1ICSS6aeWRE=", 1680792632));
            int var4 = var2.indexOf(S.d("8p9yImdRDqx0yqVX/Ow=", 2144678116));
            int var5 = var4 >= 0 ? var4 + 1 : 0;
            if (var3 == var5) {
               return;
            }

            if (var3 >= 0) {
               var1.remove(S.d("xL19vPTTIq8u1P2q2JEnBi0sJDaHWRuqa9HAwVIiarij6LazHzY=", 1883889873));
            }

            if (var4 >= 0) {
               var1.addAfter(S.d("zBX0nf+opbHio1pO/BE=", 901925549), S.d("Vi2QaLXrBSFb74LOCe25a76CTvg5Qeld2CF49Pn0lpLK57ohLEo=", -530736393), HANDLER);
            } else {
               var1.addFirst(S.d("5WiyMRiKhWsO3hsVuvZiEgJUHWmS2On4++oMxJ0v7t/WSn7yXi0=", 960902114), HANDLER);
            }
         } catch (Throwable var6) {
            LOGGER.debug(
               S.d("z0V7OYBtoZSBFpkM+dNPfVOc8a/j0X5M1XiC7g6r78Syuu/TKmgfNuQxUSFZduNvbP63M1YIG/5pSrS2mdNerF4SbV1JkwQsNej+yBxx8fVttg==", 1577352926), var6
            );
         }
      }
   }

   @Sharable
   private static final class Handler extends ChannelOutboundHandlerAdapter {
      private Handler() {
      }

      public void write(ChannelHandlerContext var1, Object var2, ChannelPromise var3) throws Exception {
         if (var2 instanceof C0BPacketEntityAction) {
            Action var4 = ((C0BPacketEntityAction)var2).func_180764_b();
            if (var4 == Action.START_SNEAKING) {
               t.wireSneaking = true;
            } else if (var4 == Action.STOP_SNEAKING) {
               t.wireSneaking = false;
            }

            if (var4 == Action.START_SPRINTING) {
               t.wireSprinting = true;
            } else if (var4 == Action.STOP_SPRINTING) {
               t.wireSprinting = false;
            }
         }

         if (var2 instanceof C0FPacketConfirmTransaction) {
            t.transactionReplies.incrementAndGet();
         } else if (var2 instanceof C00PacketKeepAlive) {
            t.keepAliveReplies.incrementAndGet();
         }

         if (var2 instanceof C02PacketUseEntity
            && ((C02PacketUseEntity)var2).func_149565_c() == net.minecraft.network.play.client.C02PacketUseEntity.Action.ATTACK) {
            t.lastAttackSprinting = t.wireSprinting;
            t.lastAttackOnWire = System.nanoTime();
         }

         if (var2 instanceof C08PacketPlayerBlockPlacement && ((C08PacketPlayerBlockPlacement)var2).func_149568_f() != 255) {
            t.placements.incrementAndGet();
            t.placementPending = true;
            C08PacketPlayerBlockPlacement var16 = (C08PacketPlayerBlockPlacement)var2;
            t.pendingBlock = t.wirePosKnown ? var16.func_179724_a() : null;
            t.pendingFace = var16.func_149568_f();
            t.clickX = t.wireX;
            t.clickY = t.wireY;
            t.clickZ = t.wireZ;
            t.clickSneaking = t.wireSneaking;
            t.pendingKnown = t.placementLookKnown;
            t.pendingYaw = t.placementYaw;
            t.pendingPitch = t.placementPitch;
            t.placementLookKnown = false;
         }

         if (var2 instanceof C03PacketPlayer) {
            try {
               var2 = this.rewrite((C03PacketPlayer)var2);
            } catch (Throwable var15) {
               t.LOGGER.debug(S.d("0BSUw4/C/N5YCCWPCm4MqVf6N7WHiaxuf8Tl/kstpXhZK3NSgc7Rpg==", 721611959), var15);
            }

            if (t.placementPending && t.pendingBlock != null && t.wireKnown) {
               double var17 = t.clickY + (t.clickSneaking ? 1.54 : 1.62);
               float var6 = t.wireYaw;
               float var7 = t.wirePitch;
               float var8 = MathHelper.func_76134_b(-var6 * (float) (Math.PI / 180.0) - (float) Math.PI);
               float var9 = MathHelper.func_76126_a(-var6 * (float) (Math.PI / 180.0) - (float) Math.PI);
               float var10 = -MathHelper.func_76134_b(-var7 * (float) (Math.PI / 180.0));
               float var11 = MathHelper.func_76126_a(-var7 * (float) (Math.PI / 180.0));
               Vec3 var12 = new Vec3(t.clickX, var17, t.clickZ);
               Vec3 var13 = var12.func_72441_c(var9 * var10 * 6.0, var11 * 6.0, var8 * var10 * 6.0);
               MovingObjectPosition var14 = new AxisAlignedBB(t.pendingBlock, t.pendingBlock.func_177982_a(1, 1, 1)).func_72327_a(var12, var13);
               if (var14 == null || var14.field_178784_b == null || var14.field_178784_b.func_176745_a() != t.pendingFace) {
                  t.serverMisses.incrementAndGet();
               }
            }

            if (var2 instanceof C03PacketPlayer && ((C03PacketPlayer)var2).func_149466_j()) {
               C03PacketPlayer var18 = (C03PacketPlayer)var2;
               t.wirePosKnown = true;
               t.wireX = var18.func_149464_c();
               t.wireY = var18.func_149467_d();
               t.wireZ = var18.func_149472_e();
            }

            t.pendingBlock = null;
            if (t.placementPending) {
               t.placementPending = false;
               if (t.pendingKnown && t.wireKnown && (t.wireYaw != t.pendingYaw || t.wirePitch != t.pendingPitch)) {
                  t.turnedAfterPlacement.incrementAndGet();
               }
            }
         }

         super.write(var1, var2, var3);
      }

      private C03PacketPlayer rewrite(C03PacketPlayer var1) {
         C03PacketPlayer var2 = var1;
         if (t.pendingForce) {
            t.pendingForce = false;
            boolean var3 = var1.func_149463_k();
            float var4 = !Float.isNaN(t.forcePitch) ? t.forcePitch : (var3 ? var1.func_149470_h() : (t.wireKnown ? t.wirePitch : var1.func_149470_h()));
            if (!var3 && t.wireKnown && t.forceYaw == t.wireYaw && var4 == t.wirePitch) {
               t.lastForcedYaw = t.forceYaw;
            } else {
               t.pendingRestore = true;
               var2 = withLook(var1, t.forceYaw, var4);
               t.lastForcedYaw = var2.func_149462_g();
            }
         } else if (t.pendingRestore) {
            t.pendingRestore = false;
            if (!var1.func_149463_k() && (!t.wireKnown || t.restoreYaw != t.wireYaw || t.restorePitch != t.wirePitch)) {
               var2 = withLook(var1, t.restoreYaw, t.restorePitch);
               t.restored.incrementAndGet();
            }
         }

         if (var2.func_149463_k() && t.wireKnown && var2.func_149462_g() == t.wireYaw && var2.func_149470_h() == t.wirePitch) {
            t.sameLookAgain.incrementAndGet();
         }

         if (var2.func_149463_k()) {
            t.wireKnown = true;
            t.wireYaw = var2.func_149462_g();
            t.wirePitch = var2.func_149470_h();
         }

         return var2;
      }

      private static C03PacketPlayer withLook(C03PacketPlayer var0, float var1, float var2) {
         if (var0.func_149463_k() && PacketRotation.apply(var0, var1, var2)) {
            return var0;
         } else {
            return (C03PacketPlayer)(var0.func_149466_j()
               ? new C06PacketPlayerPosLook(var0.func_149464_c(), var0.func_149467_d(), var0.func_149472_e(), var1, var2, var0.func_149465_i())
               : new C05PacketPlayerLook(var1, var2, var0.func_149465_i()));
         }
      }
   }
}
