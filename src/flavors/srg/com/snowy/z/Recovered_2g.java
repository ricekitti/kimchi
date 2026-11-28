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
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C03PacketPlayer.C04PacketPlayerPosition;
import net.minecraft.network.play.client.C03PacketPlayer.C05PacketPlayerLook;
import net.minecraft.network.play.client.C03PacketPlayer.C06PacketPlayerPosLook;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.network.play.server.S27PacketExplosion;
import net.minecraft.util.MovementInput;
import net.minecraft.util.Vec3;

public final class Recovered_2g {
   public static final String CAT = S.d("X3Z8VLBLd7+BhwxS", 233988382);
   private static final String NAME = S.d("htSpLdoGWLdj0o1h", -1437892708);
   private static final int MAX_HOLD_TICKS = 280;
   private static final long MAX_HOLD_MS = 14000L;
   private static final int LOCK_TICKS = 2;
   private static final double EPSILON = 1.0E-6;
   private static Recovered_2g instance;
   private final Property enabled;
   private final Property hypixelMode;
   public static final String JADE = S.d("hr6nz0gU7Ju2iLrj0jsF5bKcNS4/oxOB", 1798846097);
   public static final String B4 = S.d("pkNEzUIEZgLI9g==", 2015790941);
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
         S.d("Lbkak7LzgIInKEQT", 490749009),
         S.d("MQ4fK5qy3RA1f5DOhn4=", 751434844),
         false,
         S.d("O3E0Sj3kx8QeVLS11uOMGvEo20bX7Ibd92BwRipqGXlwFurFKAEv9oDOEQh05SnxvGlZi5Ikh/W7t0L8rcDfB0/UweVOCG0ESYwQcQ==", 504053622)
      );
      var1.getCategory(S.d("PTVqHOghXXRDMsOU", 223940453)).remove(S.d("cCk8O+F1RaQ+F1IAysbNvyGkJf9Dr+z/EFkh9S5Hcky9FGXF1xg1jA==", -118285000));
      this.hypixelMode = var1.get(
         S.d("WspDE2Ll7iAazmJj", -1144953543),
         S.d("K6eEqGSUEUkerMTtPBz2JIw66RrQDng6", 420501667),
         true,
         S.d("r5gxAvM27mUxfXx6qp+DbFInq3B3QBQZoVYnZsu94kIkoiyvhXyQ4xYFIPF0AvJtjnGerSv2LATnUs9MmScWDsM75bG0iLMZhedMybdPjKv/D8YQhvTYeBwK", -224990666)
      );
      this.hypixelMode.set(true);
      var1.getCategory(S.d("l+BEx3wbUP+XMXo5", -13624067)).remove(S.d("zHxKLYysGoG4nmLn4/JPqwcI+3VxnXBBsluakDsN+siHVbziAarp0uMBT2tz7Fye50c=", 1642556989));
      Property var2 = var1.getCategory(S.d("ffYxG3s7bOSynvJq", -594780490)).remove(S.d("1vYSFBAJ4WIguA==", -1996118116));
      this.mode = var1.get(
         S.d("zCs+cLsv8AVhIEGk", -1489591012),
         S.d("GB2Chfl1wEQ=", -866735723),
         S.d("BD/LiXM3MWR5mNoRoNk5+AGRhn5e1cFR", -1295914878),
         S.d(
            "WVMrhles2J4SaqEBthzS3wu2tANNK/aGEITupb00LpJbey9EnQ1vQXaFUJ0NpMtOFWAV7Ow3wNKFFAwKtWPN7PIg8KTMihVWoYS4F1wHUZrx5vHyfLYt3S37MHbVnuEUNInNLBJtLNCaMDHznt7zNid7rQKmg/llrp14n9WqQM10aJ70xIR4F++J0PLF7xncjsoMuwEHHAgqNOTh0PLYxwT9XTp2SZ9iBTfxf6caAxAoewsYnQqyMGmWPRJAIU22zRUsv5+pBjvZBPRa8WF4v7slra6Dkbl07q5++0bATVDXvQ==",
            1552192762
         ),
         new String[]{S.d("uKvH4ApUBbIRNaSX2cma6ek3ao251Yvq", 469253316), S.d("++qJQfLMYUBc2w==", 593182897)}
      );
      if (S.d("oeV4Lu/ulX0=", 1875035717).equals(this.mode.getString())) {
         this.mode.set(S.d("AudAc7PyndyQmheYv9jRFs9XrzU5f6ye", -1595244250));
      } else if (S.d("PmCpSg==", 888883165).equals(this.mode.getString())) {
         this.mode.set(S.d("myh4VMViAAB19A==", 1246486770));
      }

      this.pulse = var1.get(
         S.d("2eZtKDvnuoE95NG+", -748256686),
         S.d("Jzzwq84A6l9F0tK2K7eDA9DQQMFdrg==", 784194107),
         60,
         S.d("a+77uR9OjsN1Szq5cuha2ooX2SSSRm1wMSzAGkzqmHL0+AC4DM/YUapK8uaFPRNydEgTc0Iwtm6JAb3iRUv6JMRKXNc=", -755223988),
         2,
         85
      );
      if (var2 != null && !var2.isList()) {
         this.pulse.set(var2.getInt(60));
      }

      if (this.pulse.getInt(60) == 65
         && !var1.getCategory(S.d("LEEJQdUtVo6QEHip", -138920031)).containsKey(S.d("1fu5hEnz7845xvSO5iW5p3dm9fLgbXLykSnTWHPqlwk=", -594163729))) {
         this.pulse.set(60);
      }

      var1.get(S.d("nhE9Jqv/UqUxnZzS", 1257264302), S.d("tqTwHmGYTGIT9lP22KlLCCi4B65rGQ8ZIRmXWx90UrM=", -513832075), true, "").set(true);
      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(Packet<?> var1) {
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
      return S.d("UsxqJ73LyVjThQ==", -1385731805).equals(this.mode.getString());
   }

   private static boolean onHypixel(Minecraft var0) {
      return var0.func_147104_D() != null
         && var0.func_147104_D().field_78845_b != null
         && var0.func_147104_D().field_78845_b.toLowerCase(Locale.ROOT).contains(S.d("bvJjhVq9ECnDbrmUr/U=", -139799424));
   }

   private void b4Freeze(Minecraft var1, boolean var2) {
      if (var1.field_71439_g == null) {
         this.b4Frozen = false;
      } else {
         if (var2) {
            this.b4MotionX = var1.field_71439_g.field_70159_w;
            this.b4MotionY = var1.field_71439_g.field_70181_x;
            this.b4MotionZ = var1.field_71439_g.field_70179_y;
            this.b4FrozenAt = var1.field_71439_g.field_70173_aa;
         } else if (this.b4Frozen) {
            var1.field_71439_g.field_70159_w = this.b4MotionX;
            var1.field_71439_g.field_70181_x = this.b4MotionY;
            var1.field_71439_g.field_70179_y = this.b4MotionZ;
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

   public static Vec3 serverEyes(EntityPlayer var0) {
      double[] var1 = serverPosition();
      return var1 == null ? var0.func_174824_e(1.0F) : new Vec3(var1[0], var1[1] + var0.func_70047_e(), var1[2]);
   }

   public static boolean handlesKnockback() {
      Recovered_2g var0 = instance;
      return var0 != null && var0.active;
   }

   private static boolean inWorld(Minecraft var0) {
      return var0.field_71439_g != null && var0.field_71441_e != null;
   }

   private void onEnable(Minecraft var1) {
      this.lockedTicks = 0;
      if (!inWorld(var1)) {
         this.active = false;
      } else {
         this.saveMotion(var1);
         this.frozenOnGround = var1.field_71439_g.field_70122_E;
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
         Minecraft var2 = Minecraft.func_71410_x();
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
            if (!inWorld(var2) || var2.field_71439_g.field_70128_L) {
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
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.field_71439_g) {
         if (this.active && inWorld(var2) && !this.resyncPosition && !this.knockbackPending) {
            this.freezePlayer(var2);
         }

         if (this.b4WasOn && inWorld(var2)) {
            if (this.b4Delay > 0 && --this.b4Delay == 0) {
               this.b4Freeze(var2, true);
            }

            if (this.b4Frozen) {
               var2.field_71439_g.field_70159_w = 0.0;
               var2.field_71439_g.field_70181_x = 0.0;
               var2.field_71439_g.field_70179_y = 0.0;
               int var3 = this.pulse.getInt(60);
               if (var3 > 2 && var2.field_71439_g.field_70173_aa - this.b4FrozenAt >= var3) {
                  this.b4Freeze(var2, false);
                  this.b4Delay = 1;
               }
            }
         }
      }
   }

   public static void afterMovementPacket() {
      Recovered_2g var0 = instance;
      Minecraft var1 = Minecraft.func_71410_x();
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

   public static void onVelocityHandled(S12PacketEntityVelocity var0) {
      Recovered_2g var1 = instance;
      Minecraft var2 = Minecraft.func_71410_x();
      if (!Knockback.isEnvironmental(var0)) {
         if (var1 != null && var1.b4Frozen && inWorld(var2) && var0.func_149412_c() == var2.field_71439_g.func_145782_y()) {
            var1.b4Freeze(var2, false);
            var1.b4Delay = 4;
         } else if (var1 != null && var1.active && inWorld(var2)) {
            if ((!var1.hypixelMode.getBoolean() || var1.releasingPackets) && var0.func_149412_c() == var2.field_71439_g.func_145782_y()) {
               var1.knockbackPending = true;
               var1.knockbackTicks = 0;
            }
         }
      }
   }

   public static void adjustInput(MovementInput var0) {
      Recovered_2g var1 = instance;
      if (var1 != null) {
         if (var1.b4Frozen || var1.b4WasOn && var1.b4Delay == 1) {
            var0.field_78900_b = 0.0F;
            var0.field_78902_a = 0.0F;
         }

         if (var1.active) {
            var0.field_78900_b = 0.0F;
            var0.field_78902_a = 0.0F;
            var0.field_78901_c = false;
            var0.field_78899_d = false;
         } else if (var1.lockedTicks > 0) {
            var0.field_78900_b = 0.0F;
            var0.field_78902_a = 0.0F;
            var0.field_78901_c = false;
            var0.field_78899_d = false;
            var1.lockedTicks--;
         }
      }
   }

   public static void adjustMovement(EntityPlayerSP var0) {
      Recovered_2g var1 = instance;
      if (var1 != null && var1.active) {
         var0.field_70701_bs = 0.0F;
         var0.field_70702_br = 0.0F;
         var0.func_70637_d(false);
      }
   }

   private void onPacketReceive(Packet<?> var1) {
      final Minecraft var2 = Minecraft.func_71410_x();
      if (var1 instanceof S08PacketPlayerPosLook && this.b4Frozen) {
         var2.func_152344_a(new Runnable() {
            @Override
            public void run() {
               Recovered_2g.this.b4Freeze(var2, false);
               Recovered_2g.this.b4Delay = 3;
            }
         });
      }

      if (this.active && inWorld(var2)) {
         if (var1 instanceof S08PacketPlayerPosLook) {
            if (!this.hypixelMode.getBoolean() || !this.holdingPackets) {
               this.resyncPosition = true;
            }
         } else {
            if (this.hypixelMode.getBoolean() && !this.holdingPackets && (isSelfKnockback(var2, var1) || isExplosionKnockback(var1))) {
               this.startHolding();
               this.hold = InboundPackets.hold(S.d("2msDtIVQGiJVp4P2", -1866109025), new InboundPackets.Rule() {
                  @Override
                  public boolean matches(Packet<?> var1) {
                     return !Recovered_35.isPassthrough(var1) && !Recovered_35.isTracked(var1);
                  }
               });
            }
         }
      }
   }

   public static boolean onPacketSend(Packet<?> var0) {
      Recovered_2g var1 = instance;
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1 != null && var1.b4Frozen && inWorld(var2) && var0 instanceof C03PacketPlayer && !(var0 instanceof C05PacketPlayerLook) && onHypixel(var2)) {
         send(var2, new C05PacketPlayerLook(var2.field_71439_g.field_70177_z, var2.field_71439_g.field_70125_A, var2.field_71439_g.field_70122_E));
         return true;
      }

      if (var1 != null && var1.lookOwed && !var1.releasingPackets && inWorld(var2) && var0 instanceof C03PacketPlayer) {
         var1.lookOwed = false;
         C03PacketPlayer var3 = (C03PacketPlayer)var0;
         if (!var3.func_149463_k()) {
            float var7 = var2.field_71439_g.field_70177_z;
            float var5 = var2.field_71439_g.field_70125_A;
            if (var1.active && !var1.resyncPosition && !var1.knockbackPending) {
               if (var1.ticksSincePositionSync >= 20) {
                  send(var2, new C06PacketPlayerPosLook(var1.frozenX, var1.frozenY, var1.frozenZ, var7, var5, var1.frozenOnGround));
                  var1.ticksSincePositionSync = 0;
               } else {
                  send(var2, new C05PacketPlayerLook(var7, var5, var1.frozenOnGround));
                  var1.ticksSincePositionSync++;
               }
            } else if (var3.func_149466_j()) {
               send(var2, new C06PacketPlayerPosLook(var3.func_149464_c(), var3.func_149467_d(), var3.func_149472_e(), var7, var5, var3.func_149465_i()));
            } else {
               send(var2, new C05PacketPlayerLook(var7, var5, var3.func_149465_i()));
            }

            return true;
         }
      }

      if (var1 != null && var1.active && inWorld(var2) && !var1.resyncPosition && !var1.knockbackPending && var0 instanceof C03PacketPlayer) {
         C03PacketPlayer var6 = (C03PacketPlayer)var0;
         boolean var4 = var0 instanceof C04PacketPlayerPosition || var0 instanceof C06PacketPlayerPosLook;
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

   private void sendFrozenPosition(Minecraft var1, C03PacketPlayer var2) {
      if (var2.func_149463_k()) {
         send(var1, new C06PacketPlayerPosLook(this.frozenX, this.frozenY, this.frozenZ, yaw(var2), pitch(var2), this.frozenOnGround));
      } else {
         send(var1, new C04PacketPlayerPosition(this.frozenX, this.frozenY, this.frozenZ, this.frozenOnGround));
      }
   }

   private void sendStationaryPacket(Minecraft var1, C03PacketPlayer var2) {
      if (var2.func_149463_k()) {
         send(var1, new C05PacketPlayerLook(yaw(var2), pitch(var2), this.frozenOnGround));
      } else {
         send(var1, new C03PacketPlayer(this.frozenOnGround));
      }
   }

   private static float yaw(C03PacketPlayer var0) {
      return var0.func_149462_g();
   }

   private static float pitch(C03PacketPlayer var0) {
      return var0.func_149470_h();
   }

   private static void send(Minecraft var0, Packet<?> var1) {
      if (var0.func_147114_u() != null) {
         var0.func_147114_u().func_147298_b().func_179290_a(var1);
      }
   }

   private void freezePlayer(Minecraft var1) {
      if (!inWorld(var1)) {
         this.active = false;
      } else {
         EntityPlayerSP var2 = var1.field_71439_g;
         var2.field_70159_w = 0.0;
         var2.field_70181_x = 0.0;
         var2.field_70179_y = 0.0;
         var2.field_70143_R = 0.0F;
         var2.func_70107_b(this.frozenX, this.frozenY, this.frozenZ);
         var2.field_70122_E = this.frozenOnGround;
      }
   }

   private void captureFrozenPosition(Minecraft var1) {
      if (!inWorld(var1)) {
         this.active = false;
      } else {
         this.frozenX = var1.field_71439_g.field_70165_t;
         this.frozenY = var1.field_71439_g.func_174813_aQ().field_72338_b;
         this.frozenZ = var1.field_71439_g.field_70161_v;
         this.frozenOnGround = var1.field_71439_g.field_70122_E;
      }
   }

   private void saveMotion(Minecraft var1) {
      this.savedMotionX = var1.field_71439_g.field_70159_w;
      this.savedMotionY = var1.field_71439_g.field_70181_x;
      this.savedMotionZ = var1.field_71439_g.field_70179_y;
      this.motionSaved = true;
   }

   private void restoreMotion(Minecraft var1) {
      var1.field_71439_g.field_70159_w = this.savedMotionX;
      var1.field_71439_g.field_70181_x = this.savedMotionY;
      var1.field_71439_g.field_70179_y = this.savedMotionZ;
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
         var1.func_152344_a(new Runnable() {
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

   private static boolean isSelfKnockback(Minecraft var0, Packet<?> var1) {
      if (var1 instanceof S12PacketEntityVelocity && var0.field_71439_g != null) {
         S12PacketEntityVelocity var2 = (S12PacketEntityVelocity)var1;
         return var2.func_149412_c() == var0.field_71439_g.func_145782_y()
            && (var2.func_149411_d() != 0 || var2.func_149410_e() != 0 || var2.func_149409_f() != 0)
            && !Knockback.isEnvironmental(var2);
      } else {
         return false;
      }
   }

   private static boolean isExplosionKnockback(Packet<?> var0) {
      if (!(var0 instanceof S27PacketExplosion)) {
         return false;
      }

      S27PacketExplosion var1 = (S27PacketExplosion)var0;
      double var2 = var1.func_149149_c();
      double var4 = var1.func_149144_d();
      double var6 = var1.func_149147_e();
      return var2 * var2 + var4 * var4 + var6 * var6 > 1.0E-6;
   }

   @SubscribeEvent
   public void onRender(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL && var2.field_71439_g != null && var2.field_71462_r == null && !var2.field_71474_y.field_74330_P) {
         if (this.active && this.holdingPackets) {
            ProgressBar.draw(var1.resolution, S.d("r9i+jEdOhl1h9ZxzgUI=", -575941119) + this.heldTicks + S.d("XmQ=", 1485786986), this.heldTicks / 280.0F);
         } else if (this.b4Frozen) {
            int var3 = this.pulse.getInt(60);
            int var4 = var2.field_71439_g.field_70173_aa - this.b4FrozenAt;
            if (var3 > 2) {
               ProgressBar.draw(
                  var1.resolution,
                  S.d("AXaUMdp1MkJcoCdIjwuerZqU921xM9uOMp0/m78cpGE=", 184899300) + Math.max(0, var3 - var4) + S.d("MM4=", -810784143),
                  (float)var4 / var3
               );
            } else {
               ProgressBar.draw(var1.resolution, S.d("VuEzUVS/OvRFZqmTRAw=", -597028895) + var4 + S.d("qSM=", -78492753), 1.0F);
            }
         }
      }
   }
}
