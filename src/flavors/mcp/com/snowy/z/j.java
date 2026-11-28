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

public final class j {
   private static final Logger LOGGER = LogManager.getLogger(S.d("YOH4NGVUmy+9rA==", -858904321));
   private static final String NAME = S.d("leedlFz3byP+Ax9EhkmNH33DUQzl+80j08c0OTXY3aifsYreZgQ=", -1040047463);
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
   private static final j.Handler HANDLER = new j.Handler();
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

   private j() {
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
            j.forceYaw = var0;
            j.forcePitch = var1;
            j.restoreYaw = var2;
            j.restorePitch = var3;
            j.pendingForce = true;
         }
      });
      return true;
   }

   private static Channel channel() {
      NetHandlerPlayClient var0 = Minecraft.getMinecraft().getNetHandler();
      if (var0 != null && var0.getNetworkManager() != null) {
         Channel var1 = GameAccess.channel(var0.getNetworkManager());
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
            if (var1.get(S.d("Gr/GfdFLF0xxljwt1JsLf002Yz6AdTRmJPdKWPaCkrZ/eEbuGjk=", 818445268)) != null) {
               var1.remove(S.d("WHVhV+lGJ9VMsxWPc3o+K6TbSyEpDdWfjD53H0pZXnxnk4ZtJmE=", -1345755536));
            }
         } catch (Throwable var2) {
            LOGGER.debug(
               S.d("GujS7lEOcEJB1KT03WZWVk1tz1czond8ioWaWxF2WUBfVBTbFypQtZIpDFhYWAiH2PkbkcHgRGutL/cZopS0gjb/VjQQ9A+uo20qcsGB5QEDFaum", 1103444747), var2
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
            int var3 = var2.indexOf(S.d("cT6uINRakt1EVzQ+LKg4/jSXhohe491d87MCrje75C85USzN0f4=", 637438692));
            int var4 = var2.indexOf(S.d("TxcTS2J3ARsE2I+Ru2I=", -1202714453));
            int var5 = var4 >= 0 ? var4 + 1 : 0;
            if (var3 == var5) {
               return;
            }

            if (var3 >= 0) {
               var1.remove(S.d("zJu/XnXl5lMwtvSCiz+inCWmFpJAvHZ1H1kvPM/rbJuhqDExkOM=", -176545964));
            }

            if (var4 >= 0) {
               var1.addAfter(S.d("xPibFMhImi87XtXNCXU=", -548940107), S.d("GtdXpATPJqOjwEBcvoSCNpKb2QYXUepy6NkTnluYsNmxPJsgl3s=", 1700671582), HANDLER);
            } else {
               var1.addFirst(S.d("A7c9KjSR+cxD0WViu8hhXvF5u+X+vWQhh+kclFoWtvMk3HzRtQU=", -112079739), HANDLER);
            }
         } catch (Throwable var6) {
            LOGGER.debug(
               S.d("XPQ6cFBo6mXajcMIYMRUbWrJRyTd7hj7mzntPStO25m/e7agOiRg5huqJ19DN2FWxLYxtDj2KH28haw+76oRVaB5Tn5okOGBqMNUdCZUpD+clg==", -2055645164), var6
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
            Action var4 = ((C0BPacketEntityAction)var2).getAction();
            if (var4 == Action.START_SNEAKING) {
               j.wireSneaking = true;
            } else if (var4 == Action.STOP_SNEAKING) {
               j.wireSneaking = false;
            }

            if (var4 == Action.START_SPRINTING) {
               j.wireSprinting = true;
            } else if (var4 == Action.STOP_SPRINTING) {
               j.wireSprinting = false;
            }
         }

         if (var2 instanceof C0FPacketConfirmTransaction) {
            j.transactionReplies.incrementAndGet();
         } else if (var2 instanceof C00PacketKeepAlive) {
            j.keepAliveReplies.incrementAndGet();
         }

         if (var2 instanceof C02PacketUseEntity && ((C02PacketUseEntity)var2).getAction() == net.minecraft.network.play.client.C02PacketUseEntity.Action.ATTACK
            )
          {
            j.lastAttackSprinting = j.wireSprinting;
            j.lastAttackOnWire = System.nanoTime();
         }

         if (var2 instanceof C08PacketPlayerBlockPlacement && ((C08PacketPlayerBlockPlacement)var2).getPlacedBlockDirection() != 255) {
            j.placements.incrementAndGet();
            j.placementPending = true;
            C08PacketPlayerBlockPlacement var16 = (C08PacketPlayerBlockPlacement)var2;
            j.pendingBlock = j.wirePosKnown ? var16.getPosition() : null;
            j.pendingFace = var16.getPlacedBlockDirection();
            j.clickX = j.wireX;
            j.clickY = j.wireY;
            j.clickZ = j.wireZ;
            j.clickSneaking = j.wireSneaking;
            j.pendingKnown = j.placementLookKnown;
            j.pendingYaw = j.placementYaw;
            j.pendingPitch = j.placementPitch;
            j.placementLookKnown = false;
         }

         if (var2 instanceof C03PacketPlayer) {
            try {
               var2 = this.rewrite((C03PacketPlayer)var2);
            } catch (Throwable var15) {
               j.LOGGER.debug(S.d("b9gZsAqYqn1/CHfzlk8s5nAukReEdy/P8SIzaRGkRqLfb0fxkTP1GA==", -304413109), var15);
            }

            if (j.placementPending && j.pendingBlock != null && j.wireKnown) {
               double var17 = j.clickY + (j.clickSneaking ? 1.54 : 1.62);
               float var6 = j.wireYaw;
               float var7 = j.wirePitch;
               float var8 = MathHelper.cos(-var6 * (float) (Math.PI / 180.0) - (float) Math.PI);
               float var9 = MathHelper.sin(-var6 * (float) (Math.PI / 180.0) - (float) Math.PI);
               float var10 = -MathHelper.cos(-var7 * (float) (Math.PI / 180.0));
               float var11 = MathHelper.sin(-var7 * (float) (Math.PI / 180.0));
               Vec3 var12 = new Vec3(j.clickX, var17, j.clickZ);
               Vec3 var13 = var12.addVector(var9 * var10 * 6.0, var11 * 6.0, var8 * var10 * 6.0);
               MovingObjectPosition var14 = new AxisAlignedBB(j.pendingBlock, j.pendingBlock.add(1, 1, 1)).calculateIntercept(var12, var13);
               if (var14 == null || var14.sideHit == null || var14.sideHit.getIndex() != j.pendingFace) {
                  j.serverMisses.incrementAndGet();
               }
            }

            if (var2 instanceof C03PacketPlayer && ((C03PacketPlayer)var2).isMoving()) {
               C03PacketPlayer var18 = (C03PacketPlayer)var2;
               j.wirePosKnown = true;
               j.wireX = var18.getPositionX();
               j.wireY = var18.getPositionY();
               j.wireZ = var18.getPositionZ();
            }

            j.pendingBlock = null;
            if (j.placementPending) {
               j.placementPending = false;
               if (j.pendingKnown && j.wireKnown && (j.wireYaw != j.pendingYaw || j.wirePitch != j.pendingPitch)) {
                  j.turnedAfterPlacement.incrementAndGet();
               }
            }
         }

         super.write(var1, var2, var3);
      }

      private C03PacketPlayer rewrite(C03PacketPlayer var1) {
         C03PacketPlayer var2 = var1;
         if (j.pendingForce) {
            j.pendingForce = false;
            boolean var3 = var1.getRotating();
            float var4 = !Float.isNaN(j.forcePitch) ? j.forcePitch : (var3 ? var1.getPitch() : (j.wireKnown ? j.wirePitch : var1.getPitch()));
            if (!var3 && j.wireKnown && j.forceYaw == j.wireYaw && var4 == j.wirePitch) {
               j.lastForcedYaw = j.forceYaw;
            } else {
               j.pendingRestore = true;
               var2 = withLook(var1, j.forceYaw, var4);
               j.lastForcedYaw = var2.getYaw();
            }
         } else if (j.pendingRestore) {
            j.pendingRestore = false;
            if (!var1.getRotating() && (!j.wireKnown || j.restoreYaw != j.wireYaw || j.restorePitch != j.wirePitch)) {
               var2 = withLook(var1, j.restoreYaw, j.restorePitch);
               j.restored.incrementAndGet();
            }
         }

         if (var2.getRotating() && j.wireKnown && var2.getYaw() == j.wireYaw && var2.getPitch() == j.wirePitch) {
            j.sameLookAgain.incrementAndGet();
         }

         if (var2.getRotating()) {
            j.wireKnown = true;
            j.wireYaw = var2.getYaw();
            j.wirePitch = var2.getPitch();
         }

         return var2;
      }

      private static C03PacketPlayer withLook(C03PacketPlayer var0, float var1, float var2) {
         if (var0.getRotating() && PacketRotation.apply(var0, var1, var2)) {
            return var0;
         } else {
            return (C03PacketPlayer)(var0.isMoving()
               ? new C06PacketPlayerPosLook(var0.getPositionX(), var0.getPositionY(), var0.getPositionZ(), var1, var2, var0.isOnGround())
               : new C05PacketPlayerLook(var1, var2, var0.isOnGround()));
         }
      }
   }
}
