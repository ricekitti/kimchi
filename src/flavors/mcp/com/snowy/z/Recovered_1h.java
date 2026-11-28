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

public final class Recovered_1h {
   public static final String CAT = S.d("hJ0q0gE2svWT4gK0", 943788315);
   private static final String NAME = S.d("lVhgZXYHd9TTGGBy", 1198248141);
   private static final int MAX_HOLD_TICKS = 280;
   private static final long MAX_HOLD_MS = 14000L;
   private static final int LOCK_TICKS = 2;
   private static final double EPSILON = 1.0E-6;
   private static Recovered_1h instance;
   private final Property enabled;
   private final Property hypixelMode;
   public static final String JADE = S.d("w1Bor5ScSTWxu6X1/sBHpYDkc7q2kpoB", 1900269693);
   public static final String B4 = S.d("fS5jNWcTwnEuTw==", 1826960841);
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

   public Recovered_1h(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("zv/xKMJwUqivi48g", -1456638134),
         S.d("DEkCdtZ0RYwJWwg7bq4=", -1953885820),
         false,
         S.d("EtSZ10YsOdS65fh1DhTiOW5wby7sDbmxGlE+IhbkLzNoedaAHod/MDjurrx9v1MN3yt1xsHtscJVld4JKjIVT4BlR06Ha/Q9gSPGtA==", -70211071)
      );
      var1.getCategory(S.d("e+UZLbk12oTZW3K6", 1665201190)).remove(S.d("VvEnoiUJ2rHmPJFNo+9qStiX4QVuDrwWGSxR4289BCctrXJcadCVAQ==", 1550771848));
      this.hypixelMode = var1.get(
         S.d("rFOeDn+JH0H98ZqI", 307285993),
         S.d("WLsBfxJlZ3VGKMgOk1N9rtz8Jw0s+f7H", -1320721265),
         true,
         S.d("v5Vt8IOtSLIVMPOrG4cv9IVVKKdsq7/rg8C6ymAnVkWMDahg8obPyupO2xjostKn6MMb2GYLWyQVPD/2YlzV0/oaFaBa4jmQEFvEd5zcdYtUdZPh7VjJNHBq", 624200032)
      );
      this.hypixelMode.set(true);
      var1.getCategory(S.d("Sei6PaRS2ZjZbTAD", -255736443)).remove(S.d("3iYcZLuhUdNlS7Hm1kHP/Xt9u6DplxntOURmL7QTVSYH+RKZ+K7090HdfL6a/uNEHtM=", 2107886658));
      Property var2 = var1.getCategory(S.d("lML94gDDpYcLBzhf", 379323790)).remove(S.d("Sov9h1xK2Unl6Q==", 1087295932));
      this.mode = var1.get(
         S.d("+Eb/DFpxrVlNnDkk", -1882724223),
         S.d("Shfe+PWPlRE=", 504237216),
         S.d("42fEUp1fv2qLB3g6dGblJhJ+l4VHsAyd", 108699803),
         S.d(
            "YsU7rXxcKuiEOGGih5/CtfWswkPE/us5SxLpAq5EGiEbFTPiFHDUl6hO+DDviQ7AEqJm/qdMbjay8ADzJ907xeMpu3RBSZCd5Z6i7holFZt2ugmNREMCXS/s71NX1hNPPe+cpLA8K7mgzpHJ95vFf1G8tsiIBboTRiEo8T5/jNTYkGRvY/j22gyUVrX7Pr1oZ5DK2BAXbccG5Vv6uXvrqlGRcLzQ8Zh3lQasiqJ4JHc0ZNbyMmqvgFrxzkxp2L2xK4ymY5I0xi1O3EpOhG4YQkl4cZlW2+6VDQmbm2nL+8X1FA==",
            1475701736
         ),
         new String[]{S.d("H8D0mfFI5doaY0ObcyZBnIb88Umzaeez", -1351153469), S.d("/b7DQjZ7ePtzKQ==", 855632739)}
      );
      if (S.d("8J+VI1/DXto=", -813538668).equals(this.mode.getString())) {
         this.mode.set(S.d("LjImIVHNdJ7DR9nh2XF95ko4smu+jx2w", 1419813777));
      } else if (S.d("g3EIeA==", 265201814).equals(this.mode.getString())) {
         this.mode.set(S.d("XofFyEqJAz+Vfw==", 130860270));
      }

      this.pulse = var1.get(
         S.d("2fPR/+SXKLEu65S8", -1337442504),
         S.d("g/EyqF4tVg3j7YwL9o+i6PrVb5WBGQ==", -382683076),
         60,
         S.d("JJAYjEGab82LQNDJhAyBboOuyYwNOueigZzHs3vve80b0z4hnAeMhbyJx8PF/omqOpcoZnqEU2fgiBPZZOT42usj7to=", 540652436),
         2,
         85
      );
      if (var2 != null && !var2.isList()) {
         this.pulse.set(var2.getInt(60));
      }

      if (this.pulse.getInt(60) == 65
         && !var1.getCategory(S.d("3ri8xyKwy41RxQrW", -1964421991)).containsKey(S.d("tdoB92rqVq6JqUfC7lsRJF5fDrGPlKXRONJ8bg+UDfQ=", 639915273))) {
         this.pulse.set(60);
      }

      var1.get(S.d("+0oyGIA3KFyMoZaz", 1943027030), S.d("XviXvHEtvXgT2fzNJy3O/upvaB9wws6hy9uszDRauWI=", 489905958), true, "").set(true);
      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(Packet<?> var1) {
            Recovered_1h.this.onPacketReceive(var1);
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
      return S.d("hRp4cz6Ag5NNng==", -2138718997).equals(this.mode.getString());
   }

   private static boolean onHypixel(Minecraft var0) {
      return var0.getCurrentServerData() != null
         && var0.getCurrentServerData().serverIP != null
         && var0.getCurrentServerData().serverIP.toLowerCase(Locale.ROOT).contains(S.d("RAa9ZqS9AqtCuZtl4/I=", -2011747463));
   }

   private void b4Freeze(Minecraft var1, boolean var2) {
      if (var1.thePlayer == null) {
         this.b4Frozen = false;
      } else {
         if (var2) {
            this.b4MotionX = var1.thePlayer.motionX;
            this.b4MotionY = var1.thePlayer.motionY;
            this.b4MotionZ = var1.thePlayer.motionZ;
            this.b4FrozenAt = var1.thePlayer.ticksExisted;
         } else if (this.b4Frozen) {
            var1.thePlayer.motionX = this.b4MotionX;
            var1.thePlayer.motionY = this.b4MotionY;
            var1.thePlayer.motionZ = this.b4MotionZ;
         }

         this.b4Frozen = var2;
      }
   }

   public static boolean isFrozen() {
      Recovered_1h var0 = instance;
      return var0 != null && (var0.active || var0.b4Frozen);
   }

   public static double[] serverPosition() {
      Recovered_1h var0 = instance;
      return var0 != null && var0.active && !var0.resyncPosition ? new double[]{var0.frozenX, var0.frozenY, var0.frozenZ} : null;
   }

   public static Vec3 serverEyes(EntityPlayer var0) {
      double[] var1 = serverPosition();
      return var1 == null ? var0.getPositionEyes(1.0F) : new Vec3(var1[0], var1[1] + var0.getEyeHeight(), var1[2]);
   }

   public static boolean handlesKnockback() {
      Recovered_1h var0 = instance;
      return var0 != null && var0.active;
   }

   private static boolean inWorld(Minecraft var0) {
      return var0.thePlayer != null && var0.theWorld != null;
   }

   private void onEnable(Minecraft var1) {
      this.lockedTicks = 0;
      if (!inWorld(var1)) {
         this.active = false;
      } else {
         this.saveMotion(var1);
         this.frozenOnGround = var1.thePlayer.onGround;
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
         Minecraft var2 = Minecraft.getMinecraft();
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
            if (!inWorld(var2) || var2.thePlayer.isDead) {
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
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.thePlayer) {
         if (this.active && inWorld(var2) && !this.resyncPosition && !this.knockbackPending) {
            this.freezePlayer(var2);
         }

         if (this.b4WasOn && inWorld(var2)) {
            if (this.b4Delay > 0 && --this.b4Delay == 0) {
               this.b4Freeze(var2, true);
            }

            if (this.b4Frozen) {
               var2.thePlayer.motionX = 0.0;
               var2.thePlayer.motionY = 0.0;
               var2.thePlayer.motionZ = 0.0;
               int var3 = this.pulse.getInt(60);
               if (var3 > 2 && var2.thePlayer.ticksExisted - this.b4FrozenAt >= var3) {
                  this.b4Freeze(var2, false);
                  this.b4Delay = 1;
               }
            }
         }
      }
   }

   public static void afterMovementPacket() {
      Recovered_1h var0 = instance;
      Minecraft var1 = Minecraft.getMinecraft();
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
      Recovered_1h var1 = instance;
      Minecraft var2 = Minecraft.getMinecraft();
      if (!Knockback.isEnvironmental(var0)) {
         if (var1 != null && var1.b4Frozen && inWorld(var2) && var0.getEntityID() == var2.thePlayer.getEntityId()) {
            var1.b4Freeze(var2, false);
            var1.b4Delay = 4;
         } else if (var1 != null && var1.active && inWorld(var2)) {
            if ((!var1.hypixelMode.getBoolean() || var1.releasingPackets) && var0.getEntityID() == var2.thePlayer.getEntityId()) {
               var1.knockbackPending = true;
               var1.knockbackTicks = 0;
            }
         }
      }
   }

   public static void adjustInput(MovementInput var0) {
      Recovered_1h var1 = instance;
      if (var1 != null) {
         if (var1.b4Frozen || var1.b4WasOn && var1.b4Delay == 1) {
            var0.moveForward = 0.0F;
            var0.moveStrafe = 0.0F;
         }

         if (var1.active) {
            var0.moveForward = 0.0F;
            var0.moveStrafe = 0.0F;
            var0.jump = false;
            var0.sneak = false;
         } else if (var1.lockedTicks > 0) {
            var0.moveForward = 0.0F;
            var0.moveStrafe = 0.0F;
            var0.jump = false;
            var0.sneak = false;
            var1.lockedTicks--;
         }
      }
   }

   public static void adjustMovement(EntityPlayerSP var0) {
      Recovered_1h var1 = instance;
      if (var1 != null && var1.active) {
         var0.moveForward = 0.0F;
         var0.moveStrafing = 0.0F;
         var0.setJumping(false);
      }
   }

   private void onPacketReceive(Packet<?> var1) {
      final Minecraft var2 = Minecraft.getMinecraft();
      if (var1 instanceof S08PacketPlayerPosLook && this.b4Frozen) {
         var2.addScheduledTask(new Runnable() {
            @Override
            public void run() {
               Recovered_1h.this.b4Freeze(var2, false);
               Recovered_1h.this.b4Delay = 3;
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
               this.hold = InboundPackets.hold(S.d("26Bosllyg9pv97vn", 1762912137), new InboundPackets.Rule() {
                  @Override
                  public boolean matches(Packet<?> var1) {
                     return !f.isPassthrough(var1) && !f.isTracked(var1);
                  }
               });
            }
         }
      }
   }

   public static boolean onPacketSend(Packet<?> var0) {
      Recovered_1h var1 = instance;
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1 != null && var1.b4Frozen && inWorld(var2) && var0 instanceof C03PacketPlayer && !(var0 instanceof C05PacketPlayerLook) && onHypixel(var2)) {
         send(var2, new C05PacketPlayerLook(var2.thePlayer.rotationYaw, var2.thePlayer.rotationPitch, var2.thePlayer.onGround));
         return true;
      }

      if (var1 != null && var1.lookOwed && !var1.releasingPackets && inWorld(var2) && var0 instanceof C03PacketPlayer) {
         var1.lookOwed = false;
         C03PacketPlayer var3 = (C03PacketPlayer)var0;
         if (!var3.getRotating()) {
            float var7 = var2.thePlayer.rotationYaw;
            float var5 = var2.thePlayer.rotationPitch;
            if (var1.active && !var1.resyncPosition && !var1.knockbackPending) {
               if (var1.ticksSincePositionSync >= 20) {
                  send(var2, new C06PacketPlayerPosLook(var1.frozenX, var1.frozenY, var1.frozenZ, var7, var5, var1.frozenOnGround));
                  var1.ticksSincePositionSync = 0;
               } else {
                  send(var2, new C05PacketPlayerLook(var7, var5, var1.frozenOnGround));
                  var1.ticksSincePositionSync++;
               }
            } else if (var3.isMoving()) {
               send(var2, new C06PacketPlayerPosLook(var3.getPositionX(), var3.getPositionY(), var3.getPositionZ(), var7, var5, var3.isOnGround()));
            } else {
               send(var2, new C05PacketPlayerLook(var7, var5, var3.isOnGround()));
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
      if (var2.getRotating()) {
         send(var1, new C06PacketPlayerPosLook(this.frozenX, this.frozenY, this.frozenZ, yaw(var2), pitch(var2), this.frozenOnGround));
      } else {
         send(var1, new C04PacketPlayerPosition(this.frozenX, this.frozenY, this.frozenZ, this.frozenOnGround));
      }
   }

   private void sendStationaryPacket(Minecraft var1, C03PacketPlayer var2) {
      if (var2.getRotating()) {
         send(var1, new C05PacketPlayerLook(yaw(var2), pitch(var2), this.frozenOnGround));
      } else {
         send(var1, new C03PacketPlayer(this.frozenOnGround));
      }
   }

   private static float yaw(C03PacketPlayer var0) {
      return var0.getYaw();
   }

   private static float pitch(C03PacketPlayer var0) {
      return var0.getPitch();
   }

   private static void send(Minecraft var0, Packet<?> var1) {
      if (var0.getNetHandler() != null) {
         var0.getNetHandler().getNetworkManager().sendPacket(var1);
      }
   }

   private void freezePlayer(Minecraft var1) {
      if (!inWorld(var1)) {
         this.active = false;
      } else {
         EntityPlayerSP var2 = var1.thePlayer;
         var2.motionX = 0.0;
         var2.motionY = 0.0;
         var2.motionZ = 0.0;
         var2.fallDistance = 0.0F;
         var2.setPosition(this.frozenX, this.frozenY, this.frozenZ);
         var2.onGround = this.frozenOnGround;
      }
   }

   private void captureFrozenPosition(Minecraft var1) {
      if (!inWorld(var1)) {
         this.active = false;
      } else {
         this.frozenX = var1.thePlayer.posX;
         this.frozenY = var1.thePlayer.getEntityBoundingBox().minY;
         this.frozenZ = var1.thePlayer.posZ;
         this.frozenOnGround = var1.thePlayer.onGround;
      }
   }

   private void saveMotion(Minecraft var1) {
      this.savedMotionX = var1.thePlayer.motionX;
      this.savedMotionY = var1.thePlayer.motionY;
      this.savedMotionZ = var1.thePlayer.motionZ;
      this.motionSaved = true;
   }

   private void restoreMotion(Minecraft var1) {
      var1.thePlayer.motionX = this.savedMotionX;
      var1.thePlayer.motionY = this.savedMotionY;
      var1.thePlayer.motionZ = this.savedMotionZ;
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
         var1.addScheduledTask(new Runnable() {
            @Override
            public void run() {
               Recovered_1h.this.releasingPackets = false;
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
      if (var1 instanceof S12PacketEntityVelocity && var0.thePlayer != null) {
         S12PacketEntityVelocity var2 = (S12PacketEntityVelocity)var1;
         return var2.getEntityID() == var0.thePlayer.getEntityId()
            && (var2.getMotionX() != 0 || var2.getMotionY() != 0 || var2.getMotionZ() != 0)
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
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL && var2.thePlayer != null && var2.currentScreen == null && !var2.gameSettings.showDebugInfo) {
         if (this.active && this.holdingPackets) {
            ProgressBar.draw(var1.resolution, S.d("dwBcNYLOTYCyuKc962Q=", 708513610) + this.heldTicks + S.d("XOQ=", -1952557304), this.heldTicks / 280.0F);
         } else if (this.b4Frozen) {
            int var3 = this.pulse.getInt(60);
            int var4 = var2.thePlayer.ticksExisted - this.b4FrozenAt;
            if (var3 > 2) {
               ProgressBar.draw(
                  var1.resolution,
                  S.d("U3Xco4WvyKnALaHo+UTSN94DlLp6wgvkKkGAFNQnSpk=", -868077755) + Math.max(0, var3 - var4) + S.d("6JI=", 205085520),
                  (float)var4 / var3
               );
            } else {
               ProgressBar.draw(var1.resolution, S.d("U513vk/1c7WbxcWGLeo=", -90487913) + var4 + S.d("NSA=", -1152391832), 1.0F);
            }
         }
      }
   }
}
