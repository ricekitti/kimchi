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

public final class Recovered_2g {
   public static final String CAT = S.d("qyVfBYMSYBZ3TBYF", 2097998915);
   private static final String NAME = S.d("Yf861jD9Fw7PcB9x", -2129711408);
   private static final int MAX_HOLD_TICKS = 280;
   private static final long MAX_HOLD_MS = 14000L;
   private static final int LOCK_TICKS = 2;
   private static final double EPSILON = 1.0E-6;
   private static Recovered_2g instance;
   private final Property enabled;
   private final Property hypixelMode;
   public static final String JADE = S.d("qVj821JRCZd2chGOdMS+wLWhzcGrTzwh", 761212512);
   public static final String B4 = S.d("EXu2kyROmmon6A==", -664866380);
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
         S.d("TrfZU9INGHKOmdPG", 1461775468),
         S.d("kNwlcL933n4tgpdP8Ls=", 517340624),
         false,
         S.d("qPbnDWFIR1C5voWv9fa+sC0iFJBl9KLTcfB15byNVq2xAsObxgj7GnbVIgqfe1vz61OgzbBQ1MTYf80VYBNFxRp+dXHdxIgY2JmHdA==", 288191084)
      );
      var1.getCategory(S.d("j8eRxil/w7t0tIsm", 1387610151)).remove(S.d("wuqRT3UMe0BxEb0SGECQjIAYwVloL6pyrQl4Mqgur1iOI/NOchfdvQ==", 1443800457));
      this.hypixelMode = var1.get(
         S.d("tra9hIza/llplkCo", 619132878),
         S.d("BgjIla8M3MrnQWrl1G+f3MO7FwMcM1cD", -1372183635),
         true,
         S.d("T+mCufjxwl4E3XGOvSkO0FQ6aZBNVt64EFGadOZSChyHT1v0LvEy/oZPOz7LkdAEhOc9XsTQoWC0RJ+UqAqJDWcGjjPrOARn0GyR5OFImFCi3+DmOctWZyVW", 1495943244)
      );
      this.hypixelMode.set(true);
      var1.getCategory(S.d("eXnJ/KWfhKE0f516", 1736938995)).remove(S.d("oQjTJ5kD1o1V9yQfS1AEuZTPfA+1F9tJ9x5nCMBXqYGyjNFQq7XXHA3VsTnxBRFnmqM=", -492212804));
      Property var2 = var1.getCategory(S.d("+r+FPu0YniKIWgz2", 1467254819)).remove(S.d("mJ4G+MGo7glrpA==", -212755680));
      this.mode = var1.get(
         S.d("+xqlzJig2lFRMIG7", 1969147263),
         S.d("6NVkRS/q170=", -1927253903),
         S.d("v1bqd+F7PB0FUw84hBCtq3gdVKq5Mb8l", 206560296),
         S.d(
            "Ss/nL35AsQDe11YsDEZCpz+J+W71+xxjq3Ci9ZYPVYiAQF9EXdnpTS2ohZiR4JyXdBmSL6gTdEKLtlqoLM16mp1f+C4DQVHYKUtfngTBbXQvmqMdoEXkRKq1lUumPwAW4NvX4t214V5Sq0celTEIOTrSV6NQVOODhYDZjiz79W0eUQLqWQbEyreOdSCu4L51QZJ6P46eqIZSR1CKfZtctXwlIWZ08RzReURgLJ+XZvTcnbqtIRdQ0P/6pSHcbCurkz9Rffp70Wosaf6lPhTZx2yJAzlOi+JcS2ASSuIpEjdcpQ==",
            1602604079
         ),
         new String[]{S.d("i39F7wxJ1D9MNZ7WsJblyaGohiAM8un0", -1945428580), S.d("G8HVU5CdGMhGJA==", 1400096826)}
      );
      if (S.d("gDPZhvoulXM=", -1830688232).equals(this.mode.getString())) {
         this.mode.set(S.d("J490ON7ay/Mjl4OO42wR4j/FrzVLf981", 1653225526));
      } else if (S.d("ch6Bog==", -377254420).equals(this.mode.getString())) {
         this.mode.set(S.d("o6QlAqKqOHpyMQ==", -1812377639));
      }

      this.pulse = var1.get(
         S.d("fLZd2+5Uxwcbi9xT", -193944832),
         S.d("f/a+qf5Yl94KnYnOEqy9GzoQiY/GkA==", 1685242305),
         60,
         S.d("tPgjrGGOsVXkkaglyS+Yb1XyZsc+UkJGXENo7KcQxW20W1H8+e6Rkiy9hOaI915dOI1qZocO+ybdwnh2ss/6lKc6WrY=", -1634335210),
         2,
         85
      );
      if (var2 != null && !var2.isList()) {
         this.pulse.set(var2.getInt(60));
      }

      if (this.pulse.getInt(60) == 65
         && !var1.getCategory(S.d("hJuTUVu7SYD6BBqi", -769655857)).containsKey(S.d("crwVgUmBUpfRZSGGmjRI2qgtclhiAonHS0FO90w8k7k=", -870576491))) {
         this.pulse.set(60);
      }

      var1.get(S.d("RuceOIum2hOGotcP", 54014998), S.d("fMO+/GiDxrVDCC7EGtbGI7UcvTrudxJ+yDV3WQtP+wI=", 723402970), true, "").set(true);
      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(ff<?> var1) {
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
      return S.d("G6TukY9v6wakig==", 111759837).equals(this.mode.getString());
   }

   private static boolean onHypixel(ave var0) {
      return var0.D() != null && var0.D().b != null && var0.D().b.toLowerCase(Locale.ROOT).contains(S.d("b8JwbSE9kw5mDJP3wIE=", -1234778522));
   }

   private void b4Freeze(ave var1, boolean var2) {
      if (var1.h == null) {
         this.b4Frozen = false;
      } else {
         if (var2) {
            this.b4MotionX = var1.h.v;
            this.b4MotionY = var1.h.w;
            this.b4MotionZ = var1.h.x;
            this.b4FrozenAt = var1.h.W;
         } else if (this.b4Frozen) {
            var1.h.v = this.b4MotionX;
            var1.h.w = this.b4MotionY;
            var1.h.x = this.b4MotionZ;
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

   public static aui serverEyes(wn var0) {
      double[] var1 = serverPosition();
      return var1 == null ? var0.e(1.0F) : new aui(var1[0], var1[1] + var0.aS(), var1[2]);
   }

   public static boolean handlesKnockback() {
      Recovered_2g var0 = instance;
      return var0 != null && var0.active;
   }

   private static boolean inWorld(ave var0) {
      return var0.h != null && var0.f != null;
   }

   private void onEnable(ave var1) {
      this.lockedTicks = 0;
      if (!inWorld(var1)) {
         this.active = false;
      } else {
         this.saveMotion(var1);
         this.frozenOnGround = var1.h.C;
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

   private void onDisable(ave var1) {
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
         ave var2 = ave.A();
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
            if (!inWorld(var2) || var2.h.I) {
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
      ave var2 = ave.A();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.h) {
         if (this.active && inWorld(var2) && !this.resyncPosition && !this.knockbackPending) {
            this.freezePlayer(var2);
         }

         if (this.b4WasOn && inWorld(var2)) {
            if (this.b4Delay > 0 && --this.b4Delay == 0) {
               this.b4Freeze(var2, true);
            }

            if (this.b4Frozen) {
               var2.h.v = 0.0;
               var2.h.w = 0.0;
               var2.h.x = 0.0;
               int var3 = this.pulse.getInt(60);
               if (var3 > 2 && var2.h.W - this.b4FrozenAt >= var3) {
                  this.b4Freeze(var2, false);
                  this.b4Delay = 1;
               }
            }
         }
      }
   }

   public static void afterMovementPacket() {
      Recovered_2g var0 = instance;
      ave var1 = ave.A();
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

   public static void onVelocityHandled(hm var0) {
      Recovered_2g var1 = instance;
      ave var2 = ave.A();
      if (!Knockback.isEnvironmental(var0)) {
         if (var1 != null && var1.b4Frozen && inWorld(var2) && var0.a() == var2.h.F()) {
            var1.b4Freeze(var2, false);
            var1.b4Delay = 4;
         } else if (var1 != null && var1.active && inWorld(var2)) {
            if ((!var1.hypixelMode.getBoolean() || var1.releasingPackets) && var0.a() == var2.h.F()) {
               var1.knockbackPending = true;
               var1.knockbackTicks = 0;
            }
         }
      }
   }

   public static void adjustInput(beu var0) {
      Recovered_2g var1 = instance;
      if (var1 != null) {
         if (var1.b4Frozen || var1.b4WasOn && var1.b4Delay == 1) {
            var0.b = 0.0F;
            var0.a = 0.0F;
         }

         if (var1.active) {
            var0.b = 0.0F;
            var0.a = 0.0F;
            var0.c = false;
            var0.d = false;
         } else if (var1.lockedTicks > 0) {
            var0.b = 0.0F;
            var0.a = 0.0F;
            var0.c = false;
            var0.d = false;
            var1.lockedTicks--;
         }
      }
   }

   public static void adjustMovement(bew var0) {
      Recovered_2g var1 = instance;
      if (var1 != null && var1.active) {
         var0.ba = 0.0F;
         var0.aZ = 0.0F;
         var0.i(false);
      }
   }

   private void onPacketReceive(ff<?> var1) {
      final ave var2 = ave.A();
      if (var1 instanceof fi && this.b4Frozen) {
         var2.a(new Runnable() {
            @Override
            public void run() {
               Recovered_2g.this.b4Freeze(var2, false);
               Recovered_2g.this.b4Delay = 3;
            }
         });
      }

      if (this.active && inWorld(var2)) {
         if (var1 instanceof fi) {
            if (!this.hypixelMode.getBoolean() || !this.holdingPackets) {
               this.resyncPosition = true;
            }
         } else {
            if (this.hypixelMode.getBoolean() && !this.holdingPackets && (isSelfKnockback(var2, var1) || isExplosionKnockback(var1))) {
               this.startHolding();
               this.hold = InboundPackets.hold(S.d("u6j9o8uIX2hhFErL", -629837743), new InboundPackets.Rule() {
                  @Override
                  public boolean matches(ff<?> var1) {
                     return !Recovered_35.isPassthrough(var1) && !Recovered_35.isTracked(var1);
                  }
               });
            }
         }
      }
   }

   public static boolean onPacketSend(ff<?> var0) {
      Recovered_2g var1 = instance;
      ave var2 = ave.A();
      if (var1 != null && var1.b4Frozen && inWorld(var2) && var0 instanceof ip && !(var0 instanceof ip.c) && onHypixel(var2)) {
         send(var2, new ip.c(var2.h.y, var2.h.z, var2.h.C));
         return true;
      }

      if (var1 != null && var1.lookOwed && !var1.releasingPackets && inWorld(var2) && var0 instanceof ip) {
         var1.lookOwed = false;
         ip var3 = (ip)var0;
         if (!var3.h()) {
            float var7 = var2.h.y;
            float var5 = var2.h.z;
            if (var1.active && !var1.resyncPosition && !var1.knockbackPending) {
               if (var1.ticksSincePositionSync >= 20) {
                  send(var2, new ip.b(var1.frozenX, var1.frozenY, var1.frozenZ, var7, var5, var1.frozenOnGround));
                  var1.ticksSincePositionSync = 0;
               } else {
                  send(var2, new ip.c(var7, var5, var1.frozenOnGround));
                  var1.ticksSincePositionSync++;
               }
            } else if (var3.g()) {
               send(var2, new ip.b(var3.a(), var3.b(), var3.c(), var7, var5, var3.f()));
            } else {
               send(var2, new ip.c(var7, var5, var3.f()));
            }

            return true;
         }
      }

      if (var1 != null && var1.active && inWorld(var2) && !var1.resyncPosition && !var1.knockbackPending && var0 instanceof ip) {
         ip var6 = (ip)var0;
         boolean var4 = var0 instanceof ip.a || var0 instanceof ip.b;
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

   private void sendFrozenPosition(ave var1, ip var2) {
      if (var2.h()) {
         send(var1, new ip.b(this.frozenX, this.frozenY, this.frozenZ, yaw(var2), pitch(var2), this.frozenOnGround));
      } else {
         send(var1, new ip.a(this.frozenX, this.frozenY, this.frozenZ, this.frozenOnGround));
      }
   }

   private void sendStationaryPacket(ave var1, ip var2) {
      if (var2.h()) {
         send(var1, new ip.c(yaw(var2), pitch(var2), this.frozenOnGround));
      } else {
         send(var1, new ip(this.frozenOnGround));
      }
   }

   private static float yaw(ip var0) {
      return var0.d();
   }

   private static float pitch(ip var0) {
      return var0.e();
   }

   private static void send(ave var0, ff<?> var1) {
      if (var0.u() != null) {
         var0.u().a().a(var1);
      }
   }

   private void freezePlayer(ave var1) {
      if (!inWorld(var1)) {
         this.active = false;
      } else {
         bew var2 = var1.h;
         var2.v = 0.0;
         var2.w = 0.0;
         var2.x = 0.0;
         var2.O = 0.0F;
         var2.b(this.frozenX, this.frozenY, this.frozenZ);
         var2.C = this.frozenOnGround;
      }
   }

   private void captureFrozenPosition(ave var1) {
      if (!inWorld(var1)) {
         this.active = false;
      } else {
         this.frozenX = var1.h.s;
         this.frozenY = var1.h.aR().b;
         this.frozenZ = var1.h.u;
         this.frozenOnGround = var1.h.C;
      }
   }

   private void saveMotion(ave var1) {
      this.savedMotionX = var1.h.v;
      this.savedMotionY = var1.h.w;
      this.savedMotionZ = var1.h.x;
      this.motionSaved = true;
   }

   private void restoreMotion(ave var1) {
      var1.h.v = this.savedMotionX;
      var1.h.w = this.savedMotionY;
      var1.h.x = this.savedMotionZ;
   }

   private void startHolding() {
      this.holdingPackets = true;
      this.packetsWereHeld = true;
      this.heldTicks = 0;
      this.holdStartMs = System.currentTimeMillis();
   }

   private void releaseHeldPackets(ave var1) {
      InboundPackets.Hold var2 = this.hold;
      this.hold = null;
      this.heldTicks = 0;
      this.holdStartMs = 0L;
      this.holdingPackets = false;
      if (var2 != null) {
         this.releasingPackets = true;
         this.lookOwed = true;
         var2.release();
         var1.a(new Runnable() {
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

   private static boolean isSelfKnockback(ave var0, ff<?> var1) {
      if (var1 instanceof hm && var0.h != null) {
         hm var2 = (hm)var1;
         return var2.a() == var0.h.F() && (var2.b() != 0 || var2.c() != 0 || var2.d() != 0) && !Knockback.isEnvironmental(var2);
      } else {
         return false;
      }
   }

   private static boolean isExplosionKnockback(ff<?> var0) {
      if (!(var0 instanceof gk)) {
         return false;
      }

      gk var1 = (gk)var0;
      double var2 = var1.a();
      double var4 = var1.b();
      double var6 = var1.c();
      return var2 * var2 + var4 * var4 + var6 * var6 > 1.0E-6;
   }

   @SubscribeEvent
   public void onRender(RenderGameOverlayEvent.Post var1) {
      ave var2 = ave.A();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL && var2.h != null && var2.m == null && !var2.t.aC) {
         if (this.active && this.holdingPackets) {
            ProgressBar.draw(var1.resolution, S.d("vQMDJlVizNjIl+s1R2c=", 1431329893) + this.heldTicks + S.d("Rek=", 763647176), this.heldTicks / 280.0F);
         } else if (this.b4Frozen) {
            int var3 = this.pulse.getInt(60);
            int var4 = var2.h.W - this.b4FrozenAt;
            if (var3 > 2) {
               ProgressBar.draw(
                  var1.resolution,
                  S.d("VDpr5cJl1C1rO/iCpsKaO1YNnpvNUBBTIeID7SE9OJo=", -1209110443) + Math.max(0, var3 - var4) + S.d("pps=", 2028456144),
                  (float)var4 / var3
               );
            } else {
               ProgressBar.draw(var1.resolution, S.d("HqjCwFPSbjU6aozfgMs=", -72639514) + var4 + S.d("6KM=", -1870337955), 1.0F);
            }
         }
      }
   }
}
