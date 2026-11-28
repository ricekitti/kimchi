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
import net.minecraft.unmapped.C_18902094;
import net.minecraft.unmapped.C_20099658;
import net.minecraft.unmapped.C_24654288;
import net.minecraft.unmapped.C_32594356;
import net.minecraft.unmapped.C_39385348;
import net.minecraft.unmapped.C_40940240;
import net.minecraft.unmapped.C_45510667;
import net.minecraft.unmapped.C_77068734;
import net.minecraft.unmapped.C_82690114;
import net.minecraft.unmapped.C_88014908;
import net.minecraft.unmapped.C_94584382;
import net.minecraft.unmapped.C_94816707;
import net.minecraft.unmapped.C_20099658.C_04602016;
import net.minecraft.unmapped.C_20099658.C_12465969;
import net.minecraft.unmapped.C_39385348.C_47412649;
import net.minecraft.unmapped.C_94816707.C_11587539;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class u {
   private static final Logger LOGGER = LogManager.getLogger(S.d("EKfnOq9aOukR3sLF", 538043465));
   private static final String NAME = S.d("qT3srHTDwSdYHT/tewm3Bb9+ElcqZYlyxqw0XM8T1Qzciy3M92E=", -378399297);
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
   private static final u.Handler HANDLER = new u.Handler();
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
   private static C_32594356 pendingBlock;
   private static int pendingFace;
   private static double clickX;
   private static double clickY;
   private static double clickZ;
   private static boolean clickSneaking;
   private static volatile boolean wireSprinting;
   private static volatile boolean lastAttackSprinting;
   private static final AtomicInteger transactionReplies = new AtomicInteger();
   private static final AtomicInteger keepAliveReplies = new AtomicInteger();

   private u() {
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
            u.forceYaw = var0;
            u.forcePitch = var1;
            u.restoreYaw = var2;
            u.restorePitch = var3;
            u.pendingForce = true;
         }
      });
      return true;
   }

   private static Channel channel() {
      C_88014908 var0 = Minecraft.m_20213497().m_55181026();
      if (var0 != null && var0.m_35397109() != null) {
         Channel var1 = GameAccess.channel(var0.m_35397109());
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
            if (var1.get(S.d("EaC1DcgWxJE3nz/iDl+T74gyL4d3COAO/5gS271eA4I/BHhzJSs=", 1386942815)) != null) {
               var1.remove(S.d("kn+U5uHmK0a+aR9VFTaDSvBSpa82wSCaSkSo87m7LtcTaur8Bug=", -486077933));
            }
         } catch (Throwable var2) {
            LOGGER.debug(
               S.d("jxFTnN3r+jZTWSPv2ftxSe81ROMRwKfXi38O+gagL8blzZBNTgrglhJhS3+Ik9IUYRnT35KmXd3nGjKRi1mu1+iWG7tLAkEEEHetfAi5UZrBwiJ4", 1281456358), var2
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
            int var3 = var2.indexOf(S.d("BBZLG1xN3Jo1HD9rIT39rx5eDvB6Y+3ECjtvAmYxgACN+mFiR4E=", 890179278));
            int var4 = var2.indexOf(S.d("7oPaWbgZWHtK3/xLu7U=", -1997691903));
            int var5 = var4 >= 0 ? var4 + 1 : 0;
            if (var3 == var5) {
               return;
            }

            if (var3 >= 0) {
               var1.remove(S.d("d6Il04ippYRM+qX3il5hT5fPz9pBT65pcMDIkBOdQXAZRgUzCBc=", 260996855));
            }

            if (var4 >= 0) {
               var1.addAfter(S.d("1buUyrR1shACxXr5wFc=", -49690137), S.d("q+KlvVST9HC7alHZtmVMs4edg4BJwG/3zy8EBAWY52lz37KWhTw=", -36003798), HANDLER);
            } else {
               var1.addFirst(S.d("CYED1d0bMqBZhYC4+us858+mZ9gOg9qtvcvwyKryFR4R+mgdoSc=", 1041977314), HANDLER);
            }
         } catch (Throwable var6) {
            LOGGER.debug(
               S.d("Xec6YCnezgLf1kTxjndG6q/eVzsXNtYnqr7s8ZIffaGK0byVz+H2BlIx+jezEaw2dNBwYcTZxNBQkrNg+pBmnFe/QvE/VHFigNw1tvfnfXelRg==", -1262743398), var6
            );
         }
      }
   }

   @Sharable
   private static final class Handler extends ChannelOutboundHandlerAdapter {
      private Handler() {
      }

      public void write(ChannelHandlerContext var1, Object var2, ChannelPromise var3) throws Exception {
         if (var2 instanceof C_39385348) {
            C_47412649 var4 = ((C_39385348)var2).m_16305494();
            if (var4 == C_47412649.f_38620522) {
               u.wireSneaking = true;
            } else if (var4 == C_47412649.f_34422704) {
               u.wireSneaking = false;
            }

            if (var4 == C_47412649.f_67198469) {
               u.wireSprinting = true;
            } else if (var4 == C_47412649.f_88255035) {
               u.wireSprinting = false;
            }
         }

         if (var2 instanceof C_77068734) {
            u.transactionReplies.incrementAndGet();
         } else if (var2 instanceof C_40940240) {
            u.keepAliveReplies.incrementAndGet();
         }

         if (var2 instanceof C_94816707 && ((C_94816707)var2).m_62746061() == C_11587539.f_13181237) {
            u.lastAttackSprinting = u.wireSprinting;
            u.lastAttackOnWire = System.nanoTime();
         }

         if (var2 instanceof C_18902094 && ((C_18902094)var2).m_16292275() != 255) {
            u.placements.incrementAndGet();
            u.placementPending = true;
            C_18902094 var16 = (C_18902094)var2;
            u.pendingBlock = u.wirePosKnown ? var16.m_75135913() : null;
            u.pendingFace = var16.m_16292275();
            u.clickX = u.wireX;
            u.clickY = u.wireY;
            u.clickZ = u.wireZ;
            u.clickSneaking = u.wireSneaking;
            u.pendingKnown = u.placementLookKnown;
            u.pendingYaw = u.placementYaw;
            u.pendingPitch = u.placementPitch;
            u.placementLookKnown = false;
         }

         if (var2 instanceof C_20099658) {
            try {
               var2 = this.rewrite((C_20099658)var2);
            } catch (Throwable var15) {
               u.LOGGER.debug(S.d("xTfPbjqzLfTrDa8dUOD0ifd7dAzSS10T8zNUDOAIBZTUgvTsJfLomA==", -1287834701), var15);
            }

            if (u.placementPending && u.pendingBlock != null && u.wireKnown) {
               double var17 = u.clickY + (u.clickSneaking ? 1.54 : 1.62);
               float var6 = u.wireYaw;
               float var7 = u.wirePitch;
               float var8 = C_45510667.m_64246150(-var6 * (float) (Math.PI / 180.0) - (float) Math.PI);
               float var9 = C_45510667.m_61414107(-var6 * (float) (Math.PI / 180.0) - (float) Math.PI);
               float var10 = -C_45510667.m_64246150(-var7 * (float) (Math.PI / 180.0));
               float var11 = C_45510667.m_61414107(-var7 * (float) (Math.PI / 180.0));
               C_94584382 var12 = new C_94584382(u.clickX, var17, u.clickZ);
               C_94584382 var13 = var12.m_88858529(var9 * var10 * 6.0, var11 * 6.0, var8 * var10 * 6.0);
               C_24654288 var14 = new C_82690114(u.pendingBlock, u.pendingBlock.m_78204897(1, 1, 1)).m_06512568(var12, var13);
               if (var14 == null || var14.f_72698539 == null || var14.f_72698539.m_56607180() != u.pendingFace) {
                  u.serverMisses.incrementAndGet();
               }
            }

            if (var2 instanceof C_20099658 && ((C_20099658)var2).m_30439642()) {
               C_20099658 var18 = (C_20099658)var2;
               u.wirePosKnown = true;
               u.wireX = var18.m_45198588();
               u.wireY = var18.m_73525502();
               u.wireZ = var18.m_66475275();
            }

            u.pendingBlock = null;
            if (u.placementPending) {
               u.placementPending = false;
               if (u.pendingKnown && u.wireKnown && (u.wireYaw != u.pendingYaw || u.wirePitch != u.pendingPitch)) {
                  u.turnedAfterPlacement.incrementAndGet();
               }
            }
         }

         super.write(var1, var2, var3);
      }

      private C_20099658 rewrite(C_20099658 var1) {
         C_20099658 var2 = var1;
         if (u.pendingForce) {
            u.pendingForce = false;
            boolean var3 = var1.m_03809661();
            float var4 = !Float.isNaN(u.forcePitch) ? u.forcePitch : (var3 ? var1.m_64854918() : (u.wireKnown ? u.wirePitch : var1.m_64854918()));
            if (!var3 && u.wireKnown && u.forceYaw == u.wireYaw && var4 == u.wirePitch) {
               u.lastForcedYaw = u.forceYaw;
            } else {
               u.pendingRestore = true;
               var2 = withLook(var1, u.forceYaw, var4);
               u.lastForcedYaw = var2.m_37512315();
            }
         } else if (u.pendingRestore) {
            u.pendingRestore = false;
            if (!var1.m_03809661() && (!u.wireKnown || u.restoreYaw != u.wireYaw || u.restorePitch != u.wirePitch)) {
               var2 = withLook(var1, u.restoreYaw, u.restorePitch);
               u.restored.incrementAndGet();
            }
         }

         if (var2.m_03809661() && u.wireKnown && var2.m_37512315() == u.wireYaw && var2.m_64854918() == u.wirePitch) {
            u.sameLookAgain.incrementAndGet();
         }

         if (var2.m_03809661()) {
            u.wireKnown = true;
            u.wireYaw = var2.m_37512315();
            u.wirePitch = var2.m_64854918();
         }

         return var2;
      }

      private static C_20099658 withLook(C_20099658 var0, float var1, float var2) {
         if (var0.m_03809661() && PacketRotation.apply(var0, var1, var2)) {
            return var0;
         } else {
            return (C_20099658)(var0.m_30439642()
               ? new C_12465969(var0.m_45198588(), var0.m_73525502(), var0.m_66475275(), var1, var2, var0.m_65644426())
               : new C_04602016(var1, var2, var0.m_65644426()));
         }
      }
   }
}
