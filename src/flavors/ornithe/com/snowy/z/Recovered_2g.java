package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderGameOverlayEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.gui.ProgressBar;
import com.snowy.util.InboundPackets;
import com.snowy.util.Knockback;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_04411667;
import net.minecraft.unmapped.C_20099658;
import net.minecraft.unmapped.C_24866764;
import net.minecraft.unmapped.C_27971442;
import net.minecraft.unmapped.C_40996800;
import net.minecraft.unmapped.C_54206210;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_94584382;
import net.minecraft.unmapped.C_20099658.C_04602016;
import net.minecraft.unmapped.C_20099658.C_12465969;
import net.minecraft.unmapped.C_20099658.C_80598010;

public final class Recovered_2g {
   public static final String CAT = S.d("Qo8GKJFiQC6L8SuW", 31329240);
   private static final String NAME = S.d("crqZUNigfOXOJR5K", -421306751);
   private static final int MAX_HOLD_TICKS = 280;
   private static final long MAX_HOLD_MS = 14000L;
   private static final int LOCK_TICKS = 2;
   private static final double EPSILON = 1.0E-6;
   private static Recovered_2g instance;
   private final Property enabled;
   private final Property hypixelMode;
   public static final String JADE = S.d("vL6Yjqi+dRdCRAuXnXluoW0Qq+INz+OS", 106948626);
   public static final String B4 = S.d("Mh2MFExkMVs7Fw==", -489281023);
   private final Property mode;
   private final Property pulse;
   private boolean wasEnabled;
   private boolean b4WasOn;
   private volatile boolean b4Frozen;
   private int b4Delay;
   private int b4FrozenAt;
   private double b4MotionX;
   private double b4MotionY;
   private double b4MotionZ;
   private volatile boolean active;
   private boolean frozenOnGround;
   private volatile boolean resyncPosition;
   private boolean knockbackPending;
   private volatile boolean holdingPackets;
   private boolean packetsWereHeld;
   private volatile boolean releasingPackets;
   private volatile InboundPackets.Hold hold;
   private int knockbackTicks;
   private int heldTicks;
   private int ticksSincePositionSync;
   private long holdStartMs;
   private double frozenX;
   private double frozenY;
   private double frozenZ;
   private double savedMotionX;
   private double savedMotionY;
   private double savedMotionZ;
   private boolean motionSaved;
   private int lockedTicks;
   private volatile boolean lookOwed;

   public Recovered_2g(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("Fpd6klS8B2Xqw4lq", 2016470708),
         S.d("6/6jphPM/lf8OnOPBck=", 431698169),
         false,
         S.d("3Q8i3kb04NwWhnH9QM+B9zmvkvUAsB1zb+7Ju+ubpnnWytILPetDKB/lu1F0BDhUcYZHufK4DzKbr5WskrVQhQsJYq81P4llJ0ntAg==", -91812132)
      );
      var1.getCategory(S.d("PdUk11OL5C90zGA+", 185336572)).remove(S.d("5aEuVVkOPEaIUbwdU+9XaB/1Fkaqx1vh9h6te2M66WqdOiiU6VKCVw==", 1266991376));
      this.hypixelMode = var1.get(
         S.d("iKp57SoPFEYwl7/I", 383079244),
         S.d("MusFYhE2dIYJV5AoCjx5AWBMSOZFJQXF", -1003734119),
         true,
         S.d("fs05Z3UmX50vT6+ruIt15ltBVXNN5zMXptH+PQ+kGT6z3SL1KQNjvQIh1mfjFpKjsisxNQDmKd9fx666/rg3zzGIzOy1hPP2FMGzAt0Sjo7S7J4DYGww12yn", 111183006)
      );
      this.hypixelMode.set(true);
      var1.getCategory(S.d("9bft1/tmnb4AaClY", 657624013)).remove(S.d("jWGYiNiycLephQpUE7HqCa2qx7Nwtw4nHr4emwBHeqjKffMYIl0ugSbSZyblzU6Eljs=", -1537270004));
      Property var2 = var1.getCategory(S.d("gcrjWNIDiO2yL3zN", 1299301115)).remove(S.d("TEEJ7xjfQpmVgg==", 1951490985));
      this.mode = var1.get(
         S.d("Pc7XMdeGDxGacliz", 1683864287),
         S.d("su7GxwDHHlY=", -2097631969),
         S.d("LkOgDir2NkV9S9B3my/2CaaM8Jjxo+y2", 570506473),
         S.d(
            "+XzvqvUg31M/YAwDrpR+IPOo7HRpytaf8ofxyiI8jOnec0GivVc5toabowmMyXH0gDZwklGQ70/VQQ3so5acxR/EmNgnJeTLK385zjwrUeKXrtkncG8CE+CYCUlf5yZRP3ofzl9+jSDwxO3Syu6wRaIycX7cNClF0XH7Qq5P8hPvrtOi5xdjYHPMKfwJgUcUw5owofZFseUicKtnEgTs0RHz9NIEg2s2vGERjoTyfobPv1t2ISXXlwmH0qgY0fI6MmkU7aS9pvMdbcvM+CJ1OPQWZVOzmVrkReCMpRWZWRCf1A==",
            423838463
         ),
         new String[]{S.d("YX5boPAQmeNopPvG2E1ArzQuhYatWsvK", -710408985), S.d("XsNkLWB12o7brQ==", -1826414164)}
      );
      if (S.d("/3ule3LrJa8=", 1658871508).equals(this.mode.getString())) {
         this.mode.set(S.d("uIrhe7lF0t1XCkK8PWwZ5dlPPbudfYFy", -823062783));
      } else if (S.d("x4QoSA==", -128263991).equals(this.mode.getString())) {
         this.mode.set(S.d("gJTGKigbRc92BQ==", -1074088923));
      }

      this.pulse = var1.get(
         S.d("WEzA1lkwU1l1oQmw", -1232470669),
         S.d("bJQAnmhsehf8QZRHlZLRdH/Zh41sWg==", -548835535),
         60,
         S.d("mB6n18k68Ly/IsJodm1qIYsnshA3UaT2QNkeh21NSkV6L0LXLH0tVfdUizRPZaBBD1LPDztjPjCdTqAPYC3oDI/ST3s=", -1673914245),
         2,
         85
      );
      if (var2 != null && !var2.isList()) {
         this.pulse.set(var2.getInt(60));
      }

      if (this.pulse.getInt(60) == 65
         && !var1.getCategory(S.d("cBvsXRYI6TGE/yE1", -616909945)).containsKey(S.d("ix/dWRL3ik4uNftJCb7OLgJhueaM11kadYj465EnbmQ=", 2032727478))) {
         this.pulse.set(60);
      }

      var1.get(S.d("aTmJDyA62kogO0Bl", -738251240), S.d("GbJYAhIAsoE/qJjmAdgdQ/jbs703fdBQ/ctk/KVLab0=", -465097440), true, "").set(true);
      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(C_03562565<?> var1) {
            Recovered_2g.this.onPacketReceive(var1);
         }
      });
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property hypixelModeProp() {
      return this.hypixelMode;
   }

   public Property modeProp() {
      return this.mode;
   }

   public Property pulseProp() {
      return this.pulse;
   }

   private boolean b4() {
      return S.d("Z2Dg5B1E7Eufxw==", 247925472).equals(this.mode.getString());
   }

   private static boolean onHypixel(Minecraft var0) {
      return var0.m_73689431() != null
         && var0.m_73689431().f_01631523 != null
         && var0.m_73689431().f_01631523.toLowerCase(Locale.ROOT).contains(S.d("Ruh1WH0hLzg7DGTcTzM=", 1122250995));
   }

   private void b4Freeze(Minecraft var1, boolean var2) {
      if (var1.f_28396371 == null) {
         this.b4Frozen = false;
      } else {
         if (var2) {
            this.b4MotionX = var1.f_28396371.f_24826402;
            this.b4MotionY = var1.f_28396371.f_35148123;
            this.b4MotionZ = var1.f_28396371.f_21201587;
            this.b4FrozenAt = var1.f_28396371.f_41909716;
         } else if (this.b4Frozen) {
            var1.f_28396371.f_24826402 = this.b4MotionX;
            var1.f_28396371.f_35148123 = this.b4MotionY;
            var1.f_28396371.f_21201587 = this.b4MotionZ;
         }

         this.b4Frozen = var2;
      }
   }

   public static boolean isFrozen() {
      Recovered_2g var0 = instance;
      return var0 != null && (var0.active || var0.b4Frozen);
   }

   public static double[] serverPosition() {
      Recovered_2g var0 = instance;
      return var0 != null && var0.active && !var0.resyncPosition ? new double[]{var0.frozenX, var0.frozenY, var0.frozenZ} : null;
   }

   public static C_94584382 serverEyes(C_40996800 var0) {
      double[] var1 = serverPosition();
      return var1 == null ? var0.m_53162711(1.0F) : new C_94584382(var1[0], var1[1] + var0.m_75246573(), var1[2]);
   }

   public static boolean handlesKnockback() {
      Recovered_2g var0 = instance;
      return var0 != null && var0.active;
   }

   private static boolean inWorld(Minecraft var0) {
      return var0.f_28396371 != null && var0.f_26407825 != null;
   }

   private void onEnable(Minecraft var1) {
      this.lockedTicks = 0;
      if (!inWorld(var1)) {
         this.active = false;
      } else {
         this.saveMotion(var1);
         this.frozenOnGround = var1.f_28396371.f_47825615;
         this.captureFrozenPosition(var1);
         this.resyncPosition = false;
         this.knockbackPending = false;
         this.holdingPackets = false;
         this.packetsWereHeld = false;
         this.releasingPackets = false;
         this.knockbackTicks = 0;
         this.heldTicks = 0;
         this.ticksSincePositionSync = 0;
         this.holdStartMs = 0L;
         this.active = true;
      }
   }

   private void onDisable(Minecraft var1) {
      boolean var2 = this.active && inWorld(var1);
      boolean var3 = inWorld(var1) && this.motionSaved && !this.packetsWereHeld;
      this.releaseHeldPackets(var1);
      if (var3) {
         this.restoreMotion(var1);
      }

      this.active = false;
      this.frozenOnGround = false;
      this.resyncPosition = false;
      this.knockbackPending = false;
      this.holdingPackets = false;
      this.packetsWereHeld = false;
      this.knockbackTicks = 0;
      this.heldTicks = 0;
      this.ticksSincePositionSync = 0;
      this.holdStartMs = 0L;
      this.motionSaved = false;
      if (var2) {
         this.lockedTicks = 2;
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.START) {
         Minecraft var2 = Minecraft.m_20213497();
         boolean var3 = this.enabled.getBoolean() && this.b4();
         if (var3 != this.b4WasOn) {
            this.b4WasOn = var3;
            if (var3) {
               this.b4Delay = 2;
            } else {
               this.b4Freeze(var2, false);
               this.b4Delay = 0;
            }
         }

         boolean var4 = this.enabled.getBoolean() && !this.b4();
         if (var4 != this.wasEnabled) {
            this.wasEnabled = var4;
            if (var4) {
               this.onEnable(var2);
            } else {
               this.onDisable(var2);
            }
         }

         if (this.hold != null && !this.hold.isActive() && !this.releasingPackets) {
            this.discardHeldPackets();
         }

         if (this.active && this.holdingPackets) {
            if (!inWorld(var2) || var2.f_28396371.f_42219270) {
               this.discardHeldPackets();
            } else if (this.hold != null && this.hold.size() != 0) {
               this.heldTicks++;
               if (this.holdExpired()) {
                  this.releaseHeldPackets(var2);
               }
            } else {
               this.discardHeldPackets();
            }
         }
      }
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.f_28396371) {
         if (this.active && inWorld(var2) && !this.resyncPosition && !this.knockbackPending) {
            this.freezePlayer(var2);
         }

         if (this.b4WasOn && inWorld(var2)) {
            if (this.b4Delay > 0 && --this.b4Delay == 0) {
               this.b4Freeze(var2, true);
            }

            if (this.b4Frozen) {
               var2.f_28396371.f_24826402 = 0.0;
               var2.f_28396371.f_35148123 = 0.0;
               var2.f_28396371.f_21201587 = 0.0;
               int var3 = this.pulse.getInt(60);
               if (var3 > 2 && var2.f_28396371.f_41909716 - this.b4FrozenAt >= var3) {
                  this.b4Freeze(var2, false);
                  this.b4Delay = 1;
               }
            }
         }
      }
   }

   public static void afterMovementPacket() {
      Recovered_2g var0 = instance;
      Minecraft var1 = Minecraft.m_20213497();
      if (var0 != null && var0.active && inWorld(var1)) {
         if (var0.resyncPosition) {
            var0.captureFrozenPosition(var1);
            var0.resyncPosition = false;
         } else if (var0.knockbackPending) {
            if (++var0.knockbackTicks >= 2) {
               var0.captureFrozenPosition(var1);
               var0.knockbackPending = false;
               var0.knockbackTicks = 0;
               var0.freezePlayer(var1);
            }
         } else {
            var0.freezePlayer(var1);
         }
      }
   }

   public static void onVelocityHandled(C_27971442 var0) {
      Recovered_2g var1 = instance;
      Minecraft var2 = Minecraft.m_20213497();
      if (!Knockback.isEnvironmental(var0)) {
         if (var1 != null && var1.b4Frozen && inWorld(var2) && var0.m_74342766() == var2.f_28396371.m_27036738()) {
            var1.b4Freeze(var2, false);
            var1.b4Delay = 4;
         } else if (var1 != null && var1.active && inWorld(var2)) {
            if ((!var1.hypixelMode.getBoolean() || var1.releasingPackets) && var0.m_74342766() == var2.f_28396371.m_27036738()) {
               var1.knockbackPending = true;
               var1.knockbackTicks = 0;
            }
         }
      }
   }

   public static void adjustInput(C_54206210 var0) {
      Recovered_2g var1 = instance;
      if (var1 != null) {
         if (var1.b4Frozen || var1.b4WasOn && var1.b4Delay == 1) {
            var0.f_81168741 = 0.0F;
            var0.f_54482307 = 0.0F;
         }

         if (var1.active) {
            var0.f_81168741 = 0.0F;
            var0.f_54482307 = 0.0F;
            var0.f_92317429 = false;
            var0.f_28813338 = false;
         } else if (var1.lockedTicks > 0) {
            var0.f_81168741 = 0.0F;
            var0.f_54482307 = 0.0F;
            var0.f_92317429 = false;
            var0.f_28813338 = false;
            var1.lockedTicks--;
         }
      }
   }

   public static void adjustMovement(C_57778754 var0) {
      Recovered_2g var1 = instance;
      if (var1 != null && var1.active) {
         var0.f_21699669 = 0.0F;
         var0.f_33223369 = 0.0F;
         var0.m_31683081(false);
      }
   }

   private void onPacketReceive(C_03562565<?> var1) {
      final Minecraft var2 = Minecraft.m_20213497();
      if (var1 instanceof C_24866764 && this.b4Frozen) {
         var2.m_78135006(new Runnable() {
            @Override
            public void run() {
               Recovered_2g.this.b4Freeze(var2, false);
               Recovered_2g.this.b4Delay = 3;
            }
         });
      }

      if (this.active && inWorld(var2)) {
         if (var1 instanceof C_24866764) {
            if (!this.hypixelMode.getBoolean() || !this.holdingPackets) {
               this.resyncPosition = true;
            }
         } else {
            if (this.hypixelMode.getBoolean() && !this.holdingPackets && (isSelfKnockback(var2, var1) || isExplosionKnockback(var1))) {
               this.startHolding();
               this.hold = InboundPackets.hold(S.d("beouA/p9gvJ51XM5", -392316055), new InboundPackets.Rule() {
                  @Override
                  public boolean matches(C_03562565<?> var1) {
                     return !Recovered_35.isPassthrough(var1) && !Recovered_35.isTracked(var1);
                  }
               });
            }
         }
      }
   }

   public static boolean onPacketSend(C_03562565<?> var0) {
      Recovered_2g var1 = instance;
      Minecraft var2 = Minecraft.m_20213497();
      if (var1 != null && var1.b4Frozen && inWorld(var2) && var0 instanceof C_20099658 && !(var0 instanceof C_04602016) && onHypixel(var2)) {
         send(var2, new C_04602016(var2.f_28396371.f_80130373, var2.f_28396371.f_03549461, var2.f_28396371.f_47825615));
         return true;
      }

      if (var1 != null && var1.lookOwed && !var1.releasingPackets && inWorld(var2) && var0 instanceof C_20099658) {
         var1.lookOwed = false;
         C_20099658 var3 = (C_20099658)var0;
         if (!var3.m_03809661()) {
            float var7 = var2.f_28396371.f_80130373;
            float var5 = var2.f_28396371.f_03549461;
            if (var1.active && !var1.resyncPosition && !var1.knockbackPending) {
               if (var1.ticksSincePositionSync >= 20) {
                  send(var2, new C_12465969(var1.frozenX, var1.frozenY, var1.frozenZ, var7, var5, var1.frozenOnGround));
                  var1.ticksSincePositionSync = 0;
               } else {
                  send(var2, new C_04602016(var7, var5, var1.frozenOnGround));
                  var1.ticksSincePositionSync++;
               }
            } else if (var3.m_30439642()) {
               send(var2, new C_12465969(var3.m_45198588(), var3.m_73525502(), var3.m_66475275(), var7, var5, var3.m_65644426()));
            } else {
               send(var2, new C_04602016(var7, var5, var3.m_65644426()));
            }

            return true;
         }
      }

      if (var1 != null && var1.active && inWorld(var2) && !var1.resyncPosition && !var1.knockbackPending && var0 instanceof C_20099658) {
         C_20099658 var6 = (C_20099658)var0;
         boolean var4 = var0 instanceof C_80598010 || var0 instanceof C_12465969;
         if (var1.ticksSincePositionSync >= 20) {
            var1.sendFrozenPosition(var2, var6);
            var1.ticksSincePositionSync = 0;
            return true;
         }

         var1.ticksSincePositionSync++;
         if (!var4) {
            return false;
         }

         var1.sendStationaryPacket(var2, var6);
         return true;
      } else {
         return false;
      }
   }

   private void sendFrozenPosition(Minecraft var1, C_20099658 var2) {
      if (var2.m_03809661()) {
         send(var1, new C_12465969(this.frozenX, this.frozenY, this.frozenZ, yaw(var2), pitch(var2), this.frozenOnGround));
      } else {
         send(var1, new C_80598010(this.frozenX, this.frozenY, this.frozenZ, this.frozenOnGround));
      }
   }

   private void sendStationaryPacket(Minecraft var1, C_20099658 var2) {
      if (var2.m_03809661()) {
         send(var1, new C_04602016(yaw(var2), pitch(var2), this.frozenOnGround));
      } else {
         send(var1, new C_20099658(this.frozenOnGround));
      }
   }

   private static float yaw(C_20099658 var0) {
      return var0.m_37512315();
   }

   private static float pitch(C_20099658 var0) {
      return var0.m_64854918();
   }

   private static void send(Minecraft var0, C_03562565<?> var1) {
      if (var0.m_55181026() != null) {
         var0.m_55181026().m_35397109().m_48086380(var1);
      }
   }

   private void freezePlayer(Minecraft var1) {
      if (!inWorld(var1)) {
         this.active = false;
      } else {
         C_57778754 var2 = var1.f_28396371;
         var2.f_24826402 = 0.0;
         var2.f_35148123 = 0.0;
         var2.f_21201587 = 0.0;
         var2.f_80036488 = 0.0F;
         var2.m_70517412(this.frozenX, this.frozenY, this.frozenZ);
         var2.f_47825615 = this.frozenOnGround;
      }
   }

   private void captureFrozenPosition(Minecraft var1) {
      if (!inWorld(var1)) {
         this.active = false;
      } else {
         this.frozenX = var1.f_28396371.f_78826675;
         this.frozenY = var1.f_28396371.m_41837471().f_80314167;
         this.frozenZ = var1.f_28396371.f_97691941;
         this.frozenOnGround = var1.f_28396371.f_47825615;
      }
   }

   private void saveMotion(Minecraft var1) {
      this.savedMotionX = var1.f_28396371.f_24826402;
      this.savedMotionY = var1.f_28396371.f_35148123;
      this.savedMotionZ = var1.f_28396371.f_21201587;
      this.motionSaved = true;
   }

   private void restoreMotion(Minecraft var1) {
      var1.f_28396371.f_24826402 = this.savedMotionX;
      var1.f_28396371.f_35148123 = this.savedMotionY;
      var1.f_28396371.f_21201587 = this.savedMotionZ;
   }

   private void startHolding() {
      this.holdingPackets = true;
      this.packetsWereHeld = true;
      this.heldTicks = 0;
      this.holdStartMs = System.currentTimeMillis();
   }

   private void releaseHeldPackets(Minecraft var1) {
      InboundPackets.Hold var2 = this.hold;
      this.hold = null;
      this.heldTicks = 0;
      this.holdStartMs = 0L;
      this.holdingPackets = false;
      if (var2 != null) {
         this.releasingPackets = true;
         this.lookOwed = true;
         var2.release();
         var1.m_78135006(new Runnable() {
            @Override
            public void run() {
               Recovered_2g.this.releasingPackets = false;
            }
         });
      }
   }

   private void discardHeldPackets() {
      InboundPackets.Hold var1 = this.hold;
      this.hold = null;
      if (var1 != null) {
         var1.drop();
      }

      this.holdingPackets = false;
      this.heldTicks = 0;
      this.holdStartMs = 0L;
   }

   private boolean holdExpired() {
      return this.heldTicks >= 280 || this.holdStartMs > 0L && System.currentTimeMillis() - this.holdStartMs >= 14000L;
   }

   private static boolean isSelfKnockback(Minecraft var0, C_03562565<?> var1) {
      if (var1 instanceof C_27971442 && var0.f_28396371 != null) {
         C_27971442 var2 = (C_27971442)var1;
         return var2.m_74342766() == var0.f_28396371.m_27036738()
            && (var2.m_07745354() != 0 || var2.m_20197962() != 0 || var2.m_21923455() != 0)
            && !Knockback.isEnvironmental(var2);
      } else {
         return false;
      }
   }

   private static boolean isExplosionKnockback(C_03562565<?> var0) {
      if (!(var0 instanceof C_04411667)) {
         return false;
      }

      C_04411667 var1 = (C_04411667)var0;
      double var2 = var1.m_40370179();
      double var4 = var1.m_03717471();
      double var6 = var1.m_62577504();
      return var2 * var2 + var4 * var4 + var6 * var6 > 1.0E-6;
   }

   @SubscribeEvent
   public void onRender(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL && var2.f_28396371 != null && var2.f_70816363 == null && !var2.f_58088711.f_63869242) {
         if (this.active && this.holdingPackets) {
            ProgressBar.draw(var1.resolution, S.d("twmU2V0G6CHuF9WxZOM=", 2006501460) + this.heldTicks + S.d("m6Y=", -1851061743), this.heldTicks / 280.0F);
         } else if (this.b4Frozen) {
            int var3 = this.pulse.getInt(60);
            int var4 = var2.f_28396371.f_41909716 - this.b4FrozenAt;
            if (var3 > 2) {
               ProgressBar.draw(
                  var1.resolution,
                  S.d("OyAuh7q7EEs+gQjeZr46wZJ8U+GVnsjEDmU1Ej7TMPE=", -311805850) + Math.max(0, var3 - var4) + S.d("TqM=", 1415654501),
                  (float)var4 / var3
               );
            } else {
               ProgressBar.draw(var1.resolution, S.d("WuVhDZFeslnMytj9PYI=", 383575753) + var4 + S.d("rrc=", -684362027), 1.0F);
            }
         }
      }
   }
}
