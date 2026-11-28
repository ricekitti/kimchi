package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.core.event.EntityJoinWorldEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.rotation.MixinProbe;
import com.snowy.rotation.PacketRotation;
import com.snowy.rotation.RotationManager;
import com.snowy.util.Claims;
import com.snowy.util.Conditions;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityEnderPearl;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;

public final class Recovered_6 {
   private static final float AIM_TOLERANCE_DEGREES = 3.0F;
   private static final double MAX_STEP_PREDICTION = 0.8;
   private static final int MIXIN_GRACE_TICKS = 60;
   private static final int MAX_LOCK_TICKS = 6;
   private static final int FIREBALL_COOLDOWN_TICKS = 10;
   private static final long ALERT_COOLDOWN_MS = 3000L;
   private static final float SELF_UP_PITCH = -85.0F;
   private static final int SELF_UP_WINDOW = 10;
   private final Recovered_4 config;
   private final a model;
   private final Recovered_8 bedTracker;
   private final Recovered_9 bedWars = new Recovered_9();
   private final b pearlTracker;
   private int tick;
   private int lastFireballTick = -9999;
   private boolean pearlThrownUp;
   private int selfUpPending = -1;
   private Vec3 lockedPoint;
   private int lockedTargetId = -1;
   private double lockedLeft;
   private int lockTick = -9999;
   private float lockedYaw;
   private float lockedPitch;
   private float armedYaw;
   private float armedPitch;
   private int armedTick = -9999;
   private String aimReadout = S.d("FsM=", -1503593639);
   private int previousSlot = -1;
   private int borrowedSlot = -1;
   private boolean borrowed;
   private String gate = S.d("dK0=", -1421407046);
   private String status = S.d("nTA0BSE2YXs=", 784468302);
   private int statusColor = -5592406;
   private final Map<String, Long> alerts = new HashMap<>();
   private final Set<Integer> cantReachAlerted = new HashSet<>();
   private final Map<String, Integer> holdReasons = new LinkedHashMap<>();
   private final Map<String, Integer> passReasons = new LinkedHashMap<>();
   private int holdTarget = -1;
   private int targetedAtAge = -1;
   private static final String GATE_FIRING_POST = S.d("3gTf1d032al7C3m8nIb3cn7g9ZTKuBRrmA6YYA8BiZ7i3RaehcreIkzK/hJldR29tHWGAE41Yjk=", 218783065);
   private boolean pendingPost;
   private double postDistance;
   private double postNeed;
   private double postLeft;
   private static Recovered_6 instance;
   private int lastWalkingTicks = -1;
   private boolean walkingAlive;
   private static final double FIREBALL_HALF_WIDTH = 0.5;

   private boolean sameTick() {
      return this.config.fireSameTick() && this.walkingAlive;
   }

   public Recovered_6(Recovered_4 var1) {
      Claims.register(this, 100, new Claims.Holder() {
         @Override
         public boolean holds(Claims.Resource var1) {
            return RotationManager.get().isEngaged();
         }
      });
      instance = this;
      this.config = var1;
      this.model = new a(var1);
      this.bedTracker = new Recovered_8();
      this.pearlTracker = new b(var1, this.model);
   }

   public b getPearlTracker() {
      return this.pearlTracker;
   }

   public Recovered_8 getBedTracker() {
      return this.bedTracker;
   }

   public boolean inBedWarsGame() {
      return this.bedWars.inGame();
   }

   public a getModel() {
      return this.model;
   }

   public String getStatus() {
      return this.status;
   }

   public int getStatusColor() {
      return this.statusColor;
   }

   public String getGate() {
      return this.gate;
   }

   public int fireballSlot() {
      Minecraft var1 = Minecraft.getMinecraft();
      if (var1.thePlayer == null) {
         return -1;
      }

      for (int var2 = 0; var2 < 9; var2++) {
         if (this.isFireball(var1.thePlayer.inventory.getStackInSlot(var2))) {
            return var2;
         }
      }

      return -1;
   }

   public void reset() {
      this.pearlTracker.reset();
      this.bedTracker.reset();
      this.bedWars.reset();
      this.model.restore();
      this.alerts.clear();
      this.cantReachAlerted.clear();
      this.releaseLock();
      RotationManager.get().setEngaged(false);
      this.armedTick = -9999;
      this.lastFireballTick = -9999;
      this.pearlThrownUp = false;
      this.selfUpPending = -1;
      this.aimReadout = S.d("x8U=", -1218240004);
      this.tick = 0;
      this.gate = S.d("hpg=", -1324869369);
      this.status = S.d("zQ+i9Ulzlwc=", 1316840192);
      this.statusColor = -5592406;
   }

   @SubscribeEvent
   public void onWorldJoin(EntityJoinWorldEvent var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.entity == var2.thePlayer) {
         this.restoreSlot();
         this.reset();
      } else {
         if (var1.entity instanceof EntityFireball && var2.thePlayer != null) {
            double var3 = var1.entity.posX - var2.thePlayer.posX;
            double var5 = var1.entity.posY - (var2.thePlayer.posY + var2.thePlayer.getEyeHeight());
            double var7 = var1.entity.posZ - var2.thePlayer.posZ;
            if (var3 * var3 + var5 * var5 + var7 * var7 <= 9.0) {
               this.lastFireballTick = this.tick;
            }
         }
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.START) {
         RotationManager.get().startTick();
      } else {
         RotationManager.get().endTick();
      }
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.phase == TickEvent.Phase.START && var2.thePlayer != null && var2.theWorld != null && var1.player == var2.thePlayer) {
         if (!this.config.enabled()) {
            if (this.lockedPoint != null || this.borrowed) {
               this.releaseLock();
               this.restoreSlot();
            }

            RotationManager.get().setEngaged(false);
         } else {
            this.tick++;
            Vec3 var3 = new Vec3(var2.thePlayer.posX, var2.thePlayer.posY + var2.thePlayer.getEyeHeight(), var2.thePlayer.posZ);
            this.warnIfMixinMissing();
            this.bedWars.tick(this.tick);
            if (this.bedWars.inGame()) {
               j.ensurePlaced();
               int var4 = RotationManager.get().getWalkingTicks();
               this.walkingAlive = var4 != this.lastWalkingTicks;
               this.lastWalkingTicks = var4;
               this.pearlTracker.setLaunchDelay(this.sameTick() ? 0 : 1);
               this.model.sample(this.tick);
               this.bedTracker.tick(this.tick);
               this.pearlTracker.tick(var3);
               this.alertCantReach(var2);
               this.handleSelfUp(var2);
               this.act(var2, var3);
               this.noteTiming(var2);
               this.returnSlot(var2);
               RotationManager.get().setEngaged(this.lockedPoint != null);
               if (this.lockedPoint != null && RotationManager.get().aim(this, 100, this.lockedYaw, this.lockedPitch, true)) {
                  this.armedYaw = this.lockedYaw;
                  this.armedPitch = this.lockedPitch;
                  this.armedTick = this.tick;
               }
            } else {
               if (this.lockedPoint != null || this.borrowed) {
                  this.releaseLock();
                  this.restoreSlot();
               }

               this.pearlTracker.clearTarget();
               RotationManager.get().setEngaged(false);
               this.gate = S.d("Zwjd+awy0kl21v2GFyLv/om/V5zzqaXSCDU=", 1508811373);
               this.status = this.config.debug() ? S.d("qR+hMDs0MsO8Ku8HWXI=", -978049542) + this.bedWars.getReason() : S.d("MTk9vO8KQ3s=", 688031608);
               this.statusColor = -5592406;
            }
         }
      }
   }

   private void noteTiming(Minecraft var1) {
      int var2 = this.pearlTracker.getTargetId();
      if (var2 == -1) {
         this.holdTarget = -1;
         if (this.pearlTracker.getPearlsSeen() > 0 && !S.d("2CQ=", -1958299440).equals(this.pearlTracker.getLastReject())) {
            count(this.passReasons, reasonOf(this.pearlTracker.getLastReject()));
         }
      } else {
         if (var2 != this.holdTarget) {
            this.holdTarget = var2;
            this.holdReasons.clear();
            Entity var3 = var1.theWorld.getEntityByID(var2);
            this.targetedAtAge = var3 != null ? var3.ticksExisted : -1;
         }

         if (!S.d("auFti3+XBBAnvQ==", -1574343335).equals(this.gate)
            && !S.d("rIeX+VVemjD5KVfqGiYQVAx8tGXWLwP7kF96cNrqfiJ4q8XczM1NJ2U6O9eZPNmErXDSU9pwOtg=", -1165984413).equals(this.gate)) {
            count(this.holdReasons, reasonOf(this.gate));
         }
      }
   }

   private static void count(Map<String, Integer> var0, String var1) {
      Integer var2 = (Integer)var0.get(var1);
      var0.put(var1, var2 == null ? 1 : var2 + 1);
   }

   private static String reasonOf(String var0) {
      StringBuilder var1 = new StringBuilder();

      for (String var5 : var0.split(S.d("qV8=", 1391239348))) {
         if (var5.contains(S.d("LRY=", -308392145)) || !var5.isEmpty() && Character.isDigit(var5.charAt(0))) {
            break;
         }

         var1.append(var1.length() == 0 ? "" : S.d("M2c=", 1699162821)).append(var5);
      }

      return var1.length() == 0 ? var0 : var1.toString();
   }

   private static String summary(Map<String, Integer> var0) {
      if (var0.isEmpty()) {
         return S.d("Zm/BnlmA1C8=", 1469675627);
      }

      StringBuilder var1 = new StringBuilder();

      for (Entry var3 : var0.entrySet()) {
         var1.append(var1.length() == 0 ? "" : S.d("FIGZJQ==", 923526772))
            .append((String)var3.getKey())
            .append(S.d("wQgEVg==", -686453480))
            .append(var3.getValue());
      }

      return var1.toString();
   }

   private void reportTiming(Minecraft var1) {
      if (this.config.debug()) {
         Entity var2 = var1.theWorld.getEntityByID(this.lockedTargetId);
         String var3 = var2 != null ? var2.ticksExisted + S.d("zd0=", 1619185559) : S.d("Vek=", -1594250088);
         message(
            S.d("X1/1mJ/pDca27OZdxmaOdDBv+K4=", -1730984969)
               + var3
               + S.d("lijINfeWsnKbcpOu95TTYUTHPxvXDgQkaFbdBO0WAmhx4jRSiSkdU7QtvVNk3ozhZY81Ikqi61Bmu15CXR4a0OQp+2uEICuBSdsWfixKNXiZiIMCvDM=", 1018724036)
               + (this.targetedAtAge >= 0 ? this.targetedAtAge + S.d("GKU=", 533646555) : S.d("f5A=", 905301925))
               + S.d("GqiWRkVMiorHQC0fEhrQWFnYsbEvzjuv6bZ+qSYz4nc=", 1468602646)
               + summary(this.holdReasons)
               + S.d("GWpEjvv7RS0dCqo71X7VvImVBnRVBCVQm1BLokWxTLVq5sG77S3YLgN8MXuPwiIzCumejw==", -1977318100)
               + summary(this.passReasons)
         );
         this.holdReasons.clear();
         this.passReasons.clear();
      }
   }

   private void warnIfMixinMissing() {
      if (this.tick == 60) {
         RotationManager var1 = RotationManager.get();
         if (!var1.isMixinApplied()) {
            message(
               S.d(
                     "NLBJzGufkmBGvCKJjQT0M8Lx8UssDYfGcuCASoMMEe0Mw63fH1tOugcIWxCFQLTbvxGqID5yjFzJVLYNmzJBjHKKyLhTKmaxiaBhtMivMaRqjZTEc3Fy+816rXvy09dndyHXweqPoyfdaWeCVq8MNxHEgXglwd4nPTE6pgjA",
                     1440637689
                  )
                  + aimDiagnosis(var1)
            );
         } else {
            if (!var1.isMixinAlive()) {
               MixinProbe.reportPlayer(Minecraft.getMinecraft().thePlayer);
               if (var1.getRidingTicks() > 0) {
                  message(
                     S.d(
                        "RCM1tQUUngrPjCgmIiRWAwqg+1fn58lyo5nqRHED1b2HIMrHar8msTpMjzLnAlwz6QrI+jYT7k0Gl3gEDMH5ceLovVF8r61wKuJymO6q2GqW4aALyHBZGbFndGJFF+tOT/fJND5KZukx+XrdFPh6StkmKuHzaCAUHC3cJWP9kpbqjRHBAvXj0r+9tGNboWhO7A7qvKWWfqZbPhJOuxK615IcZAVffN7kZcmaXHc4VODZNMIy7zFA4f70NRmQXzBudNYTFY/ArxK03fmtWvAMtWRyzeHd2R/fPYoctx0cUpZKkWV67ITIvRtB7NkPbhqNTvFRVITdrQODKof6E3zjNhQOg4okySNl",
                        -102376280
                     )
                  );
               } else {
                  message(
                     S.d(
                           "Nx6ygn6L0UAPhGBy4j6PnPG2kGmpR8zb1hHDwli5uqPyrb7faUj3rNtoAb7Oa2oUY4VZ2HOmFdkygPMx9gyQwOcUeX4eC7qgBO9ZzeRCzjbsoObR7uALsaofehnh5H/aNiM9mJ0TE8DgCGLsiU5unVQT9cspZhbgCfuniEsWbDGQ3BGlxSeGR3MX5kSYPXbAFRzr/XV8yxiXmvuiv2IAT+nDYpoNXax/sTTpKwGSOfAOS0y+WC2vubX/WytxAZnAX7ChuJUHS0re+dQyXFGg9nZH9X4g0WGs34MSFRJMJTA=",
                           -1428528490
                        )
                        + var1.getUpdateTicks()
                        + S.d("aBQI/HMP3f+wSkMxi0V8c9VrUHyHq4v0", -1478755892)
                        + var1.getRidingTicks()
                        + S.d("kvQK7lmJmUAMr64fh3f6uHowj2Ixouvwsv5IA39ikHEhkErW", -1550552022)
                  );
               }
            }
         }
      }
   }

   private void act(Minecraft var1, Vec3 var2) {
      this.pendingPost = false;
      if (!this.config.throwFireball()) {
         this.gate = S.d("8PxF19pZOApB8oIKFC/GSK9eC5E=", 710469494);
         this.releaseLock();
      } else if (var1.currentScreen != null) {
         this.gate = S.d("F85I/dg/LlgsK9t/u+6JYkJqnI8mAA==", -1090022467);
         this.releaseLock();
      } else {
         if (this.lockedPoint != null && !this.lockStillValid(var2)) {
            this.releaseLock();
         }

         if (this.lockedPoint == null) {
            this.acquireLock(var1, var2);
         } else {
            this.tryFire(var1, var2);
         }
      }
   }

   private void acquireLock(Minecraft var1, Vec3 var2) {
      if (Claims.blocked(this, Claims.Resource.LOOK)) {
         this.gate = S.d("s3arX6zL+O8dbJCSoDc+nycmZJNqT0tWkezDFZzdVEJN5vhB/7EpwveKkMXcBq8TRLBmh34T", -1303786840);
      } else {
         Vec3 var3 = this.pearlTracker.getInterceptPoint();
         if (var3 == null || this.pearlTracker.getTicksToIntercept() < 0.0) {
            this.gate = S.d("VQY1gCC00Rsne3a6vSlDB9qv", 241732136);
            this.status = S.d("nhlfrR1/jqXfZfVgqUeAMg==", -450346426);
            this.statusColor = -5592406;
            this.aimReadout = S.d("iBY=", -368249561);
         } else if (!this.pearlTracker.isStable()) {
            this.gate = S.d("cK/6H2czt2fjiYxDYvWxsHY15FgkzW2kkNIMxKqJ", 613700243) + this.pearlTracker.getAgreement();
         } else {
            int var4 = this.fireballSlot();
            if (var4 < 0) {
               this.gate = S.d("LJitX4oYT7ya4fHCbTaH63AcvMnkYQ==", 19530532);
               this.status = S.d("b/NQquIbvWgnb5XY0fq20f5TRiRKPwNMYvyszVNB7J//py9XAEsm+QDKzeFWvjLRgGg=", -555427436);
               this.statusColor = -43691;
               this.alert(
                  S.d("jc/8zJ1by7syJmSr", 116497625), S.d("2pUapLW0V/i1cVoDChOXFXw4qWOScXoZhOZEibUOSCJGAdUG7XlVnuhtaCh5VB70hU4U/QWma2aR6g==", -1232146002)
               );
            } else {
               double var5 = this.pearlTracker.getTicksToIntercept();
               double var7 = this.model.leadFlightTicksToExact(var2, var3);
               if (var5 > var7 + this.config.fireWindow() + 3.0) {
                  this.gate = S.d("ouLFOgj0DWK4opKNqoo+9KkQnWppCYikuAZhK3Ue", -325805571) + format(var5) + S.d("hTlsK9dBb+GCRGUg", -597431737) + format(var7);
               } else if (this.pathBlocked(var1, this.model.launchOrigin(this.predictedEye(var1, var2)), var3)) {
                  this.gate = S.d("+KR0WqO1CSPn94kaYsGGU64RfTdGiA54", -1014672490);
               } else {
                  this.lockedPoint = var3;
                  this.lockedTargetId = this.pearlTracker.getTargetId();
                  this.lockedLeft = var5;
                  this.lockTick = this.tick;
                  this.updateAim(var1, var2);
                  if (var1.thePlayer.inventory.currentItem != var4) {
                     if (this.previousSlot == -1 || var1.thePlayer.inventory.currentItem != this.previousSlot) {
                        this.previousSlot = var1.thePlayer.inventory.currentItem;
                     }

                     var1.thePlayer.inventory.currentItem = var4;
                     this.borrowedSlot = var4;
                     this.borrowed = true;
                  }

                  this.gate = S.d("40gAvIzfxiQm1Ih05Xz3HpUapHqcr+vb", 1410214447) + format(var5) + S.d("8cNMNAHaF4Z21n/7", -1532445266) + format(var7);
                  this.status = S.d("Bt6QcplwvOr4dXrB", 115242517);
                  this.statusColor = -171;
                  if (this.sameTick()) {
                     this.tryFire(var1, var2);
                  }
               }
            }
         }
      }
   }

   private void tryFire(Minecraft var1, Vec3 var2) {
      if (this.tick - this.lastFireballTick < 10) {
         this.updateAim(var1, var2);
         this.gate = S.d("D1JctQU864ThFDFpbFAD2W2dddvNXfgPppN61Qe4/3yaFo3W", -1199113359)
            + (10 - (this.tick - this.lastFireballTick))
            + S.d("WdU=", -841333405);
      } else {
         int var3 = this.fireballSlot();
         if (var3 < 0) {
            this.gate = S.d("r0p9fiYTLmN6/OFhtuiRPHw6HEuN5A==", 1340959751);
            this.releaseLock();
         } else {
            this.updateAim(var1, var2);
            this.updateAimReadout(var1, var2);
            double var4 = this.currentLeft();
            double var6 = this.model.launchDistance(var2, this.lockedPoint);
            double var8 = this.model.leadFlightTicksExact(var6);
            if (var4 - var8 > this.config.fireWindow() + 0.5) {
               this.gate = S.d("KuPEU9DsKN75VKFlZoNcA2kL42YwfebwkTk=", -1419175386) + format(var4) + S.d("PjvX3QvfMxaVXYjQ", -1313715293) + format(var8);
            } else if (!this.spoofReachingServer()) {
               RotationManager var11 = RotationManager.get();
               if (!var11.isMixinApplied()) {
                  this.gate = S.d("HQhBMHIwVmS8e8fvEUFvgesfEbUz0sueKNoDDOvqIOqrdw==", -575093515);
                  this.status = S.d("5/+Za/S5HDFjLePZ4QCV2cBZI/cSQZxnNMQ1wA1qUH+Vjn3oN5VDiNypOnB5BvnOvBoriHa8vL7Ps8gW1W/inlMrB+eHQ9T4wS9v3uxS", -35093601);
               } else {
                  this.gate = S.d("NxsW8VVJczqhTr9TFD/qiNH4nYm0Y6PoTLBHE1BzgocKdjCC", -1967117321);
                  this.status = S.d("U7CbnBDkdn1UxBFeTZNjqr4ihbBiHksa7KLyK+wBnZVOMifqoNWd6FAJMtwDvB6IYOjtgdVjgZavIYeYFQt3M7RY6stbrSEKDfyymOXK6P0=", 1674376606);
               }

               this.statusColor = -43691;
            } else if (!this.sameTick() && !this.serverSeesAim(var2)) {
               if (this.armedTick != this.tick - 1) {
                  this.gate = S.d("7OH/m5WBRuGTWcZQSRVbWjkzIHYTy13fAGn0HoXDM3U=", -3857296);
               } else {
                  float[] var10 = this.aimError(var2);
                  this.gate = S.d("++z+LVcIVJ4hQGzRq64r5UlYv9w1ng==", -847920888)
                     + format(var10[0])
                     + S.d("X6L8x2a+Pbc=", -675397503)
                     + format(var10[1])
                     + S.d("iZPfuA2GCQjoV0h9", 263751521)
                     + (this.tick - this.lockTick)
                     + S.d("IaA=", 1876274945);
               }
            } else if (var1.thePlayer.inventory.currentItem == var3 && this.isFireball(var1.thePlayer.inventory.getStackInSlot(var3))) {
               if (this.pathBlocked(var1, this.model.launchOrigin(var2), this.lockedPoint)) {
                  this.gate = S.d("k9Pvp0E/GadVQ+up2/OYQErsd8VcJzjM", 261194137);
               } else if (this.sameTick()) {
                  this.pendingPost = true;
                  this.postDistance = var6;
                  this.postNeed = var8;
                  this.postLeft = var4;
                  this.gate = S.d("EmJERo6jDh9Qq/x3e/wKocqjvFyq1tSV7FeuXPyj20E04UAHGC3ZuoBJzBpCxJojnQ5Xz/1TeRQ=", -334520562);
               } else {
                  this.fire(var1, var2, var6, var8, var4);
               }
            } else {
               this.gate = S.d("gAHOAdXsZANdVoB7vlHjTQJsdG/dmrQzI9g=", 1903418180);
            }
         }
      }
   }

   public static void afterMovementPacket() {
      Recovered_6 var0 = instance;
      if (var0 != null && var0.pendingPost) {
         var0.pendingPost = false;
         Minecraft var1 = Minecraft.getMinecraft();
         RotationManager var2 = RotationManager.get();
         if (var0.lockedPoint != null && var1.thePlayer != null && var2.isActive() && var2.getYaw() == var0.lockedYaw && var2.getPitch() == var0.lockedPitch) {
            Vec3 var3 = new Vec3(var1.thePlayer.posX, var1.thePlayer.posY + var1.thePlayer.getEyeHeight(), var1.thePlayer.posZ);
            var0.fire(var1, var3, var0.postDistance, var0.postNeed, var0.postLeft);
         } else {
            var0.gate = S.d("QcFMMLCU77li8QMEX3BsNfT79TjbzREbPY4tF2u58L5Huzi6iymfXlibWWnRWHUOEHq59yh8cE3EoG5r+4pHW+ZZzqUpRw==", 1110535553);
         }
      }
   }

   private double currentLeft() {
      return this.lockedLeft - (this.tick - this.lockTick);
   }

   private boolean lockStillValid(Vec3 var1) {
      if (this.pearlTracker.getTargetId() != this.lockedTargetId) {
         return false;
      } else {
         return this.tick - this.lockTick > 6 ? false : this.currentLeft() >= this.model.leadFlightTicksToExact(var1, this.lockedPoint) - 2.0;
      }
   }

   private void releaseLock() {
      this.lockedPoint = null;
      this.lockedTargetId = -1;
      this.lockedLeft = 0.0;
      this.lockTick = -9999;
   }

   private Vec3 predictedEye(Minecraft var1, Vec3 var2) {
      return var2.addVector(
         step(var1.thePlayer.posX - var1.thePlayer.prevPosX),
         step(var1.thePlayer.posY - var1.thePlayer.prevPosY),
         step(var1.thePlayer.posZ - var1.thePlayer.prevPosZ)
      );
   }

   private static double step(double var0) {
      if (var0 > 0.8) {
         return 0.8;
      } else {
         return var0 < -0.8 ? -0.8 : var0;
      }
   }

   private static Vec3 aimPoint(Vec3 var0) {
      return var0;
   }

   private void updateAim(Minecraft var1, Vec3 var2) {
      float[] var3 = this.rotationsTo(this.model.launchOrigin(this.predictedEye(var1, var2)), aimPoint(this.lockedPoint));
      float var4 = this.armedTick == this.tick - 1 ? this.armedYaw : var1.thePlayer.rotationYaw;
      this.lockedYaw = var4 + MathHelper.wrapAngleTo180_float(var3[0] - var4);
      this.lockedPitch = var3[1];
   }

   private boolean spoofReachingServer() {
      RotationManager var1 = RotationManager.get();
      if (!var1.isMixinApplied()) {
         return false;
      } else {
         return var1.getWalkingTicks() <= 0 && !PacketRotation.isUsable() ? this.tick < 60 : true;
      }
   }

   private boolean serverSeesAim(Vec3 var1) {
      if (this.armedTick != this.tick - 1) {
         return false;
      }

      float[] var2 = this.aimError(var1);
      return var2[0] <= 3.0F && var2[1] <= 3.0F;
   }

   private float[] aimError(Vec3 var1) {
      float[] var2 = this.rotationsTo(this.model.launchOrigin(var1), aimPoint(this.lockedPoint));
      return new float[]{Math.abs(MathHelper.wrapAngleTo180_float(var2[0] - this.armedYaw)), Math.abs(var2[1] - this.armedPitch)};
   }

   private void updateAimReadout(Minecraft var1, Vec3 var2) {
      if (this.config.debug()) {
         RotationManager var3 = RotationManager.get();
         float[] var4 = this.rotationsTo(this.model.launchOrigin(var2), aimPoint(this.lockedPoint));
         this.aimReadout = S.d("tJWF7CAn2ay+SQ==", 230847352)
            + degrees(var4[0], var4[1])
            + S.d("O3zCFeEoOXLJwAwdY0ulZg==", 1227257241)
            + degrees(this.armedYaw, this.armedPitch)
            + S.d("Y2HGUCLG5wbTa+IioPI=", 673858489)
            + degrees(var3.getSentYaw(), var3.getSentPitch())
            + S.d("90WuunquaIu2OX9j/to=", 1336438963)
            + degrees(var1.thePlayer.rotationYaw, var1.thePlayer.rotationPitch);
      }
   }

   private static String degrees(float var0, float var1) {
      return format(MathHelper.wrapAngleTo180_float(var0)) + S.d("0iU=", -16593953) + format(var1);
   }

   public String getAimReadout() {
      return this.aimReadout;
   }

   public String getMixinReadout() {
      RotationManager var1 = RotationManager.get();
      return S.d("gpKr+CwtMbsds/lP", -1484448448)
         + (var1.isMixinApplied() ? S.d("UPBaO92OstdMKat4/ow=", -1932626046) : S.d("eZV0hIDft71l3r2UqMA=", 1181744073))
         + S.d("ponUzgaRSa1+5XmqvdbOsCaO2yw=", -2143782399)
         + var1.getWalkingTicks()
         + (var1.getRidingTicks() > 0 ? S.d("bT3P+viYHQNWt8QFXrukKw==", -1622701098) + var1.getRidingTicks() : "")
         + S.d("nzwIpBsXgfpvJKzWOkGbDQ==", 361715429)
         + var1.getRecordedTicks()
         + S.d("OBOhBy/cI6EPNCsIN4FG9frVLYU=", 658002733)
         + var1.getSpoofedTicks()
         + S.d("ugWwfLUFvTDmgp68lzvEeafrqXU=", 428247075)
         + (PacketRotation.isUsable() ? S.d("hUXswQ==", 2015321491) : S.d("NdWMolQUVM3OlKzPttvkLIh+xxsqcQ==", -617719472));
   }

   private boolean pathBlocked(Minecraft var1, Vec3 var2, Vec3 var3) {
      if (!this.config.requireClearPath()) {
         return false;
      }

      Vec3 var4 = var3.subtract(var2).normalize();
      Vec3 var5 = var4.crossProduct(new Vec3(0.0, 1.0, 0.0));
      if (var5.lengthVector() < 1.0E-6) {
         var5 = new Vec3(1.0, 0.0, 0.0);
      }

      var5 = var5.normalize();
      Vec3 var6 = var5.crossProduct(var4).normalize();
      double var7 = var2.distanceTo(var3) - 1.0;

      for (int var9 = -1; var9 < 8; var9++) {
         double var10 = var9 < 0 ? 0.0 : var9 * Math.PI / 4.0;
         double var12 = var9 < 0 ? 0.0 : 0.5;
         Vec3 var14 = new Vec3(
            var5.xCoord * Math.cos(var10) * var12 + var6.xCoord * Math.sin(var10) * var12,
            var5.yCoord * Math.cos(var10) * var12 + var6.yCoord * Math.sin(var10) * var12,
            var5.zCoord * Math.cos(var10) * var12 + var6.zCoord * Math.sin(var10) * var12
         );
         Vec3 var15 = var2.add(var14);
         MovingObjectPosition var16 = var1.theWorld.rayTraceBlocks(var15, var3.add(var14), false, true, false);
         if (var16 != null && var16.hitVec != null && var15.distanceTo(var16.hitVec) < var7) {
            this.status = S.d("aPn9RY6WiAEvfQbeMso4rbMzFjvgFq6X", 1359623037);
            this.statusColor = -21965;
            return true;
         }
      }

      return false;
   }

   private void fire(Minecraft var1, Vec3 var2, double var3, double var5, double var7) {
      if (var1.thePlayer.isSpectator()) {
         this.gate = S.d("tY4OScqYyaD78l0/2vmoqT7K", -703022591);
         this.releaseLock();
      } else {
         var1.playerController.sendUseItem(var1.thePlayer, var1.theWorld, var1.thePlayer.inventory.getCurrentItem());
         this.lastFireballTick = this.tick;
         this.gate = S.d("/Sud9+Iz+gJ8Nw==", 1121038401);
         this.reportTiming(var1);
         this.pearlTracker.markAnswered(this.lockedTargetId);
         this.status = S.d("XIcLP18mnJORWVgrXmMstIks41qyh88zet6s7XZ7AdI=", -1602779403)
            + Math.round(var3)
            + S.d("ZOAHAycRCwWrZtC1egocsEVYo2dWPB32amNSmVcp90A=", -891931434)
            + format(var5)
            + S.d("Krmj8Q==", -468719430);
         this.statusColor = -11141121;
         if (this.config.chatAlerts()) {
            message(
               S.d("0AJ0Zro9Y4nWElqqzX8ojTlRxQPS5mLWRzKX5cyn+lv1PV7G36DnwijWB0AFxylEqKa56LhG/eufuQuTTdqvqhrvduyVMQRnFeAYcw==", -1469611488)
                  + format(var7)
                  + S.d("pngQOhTuNQFyg8x7n3gCx88Fbp2t94+MBzR6F1VQ524Z6FYR", -1320503327)
                  + format(var5)
                  + S.d("02OV2PB4+fTicYY+WIw=", 125869652)
                  + format(var3)
                  + S.d("Fj/gX57pMi798XpLTFYCkAk/URg=", 591637003)
            );
         }

         if (this.config.measureFireballs()) {
            this.model.beginMeasuring(this.tick, var2, this.lockedYaw, this.lockedPitch);
         }

         this.releaseLock();
      }
   }

   private void handleSelfUp(Minecraft var1) {
      if (this.selfUpPending >= 0) {
         if (this.tick - this.selfUpPending > 10) {
            this.selfUpPending = -1;
         } else {
            for (Object var3 : var1.theWorld.loadedEntityList) {
               if (var3 instanceof EntityEnderPearl) {
                  Entity var4 = (Entity)var3;
                  if (var4.ticksExisted <= 4 && var1.thePlayer.getDistanceSqToEntity(var4) < 9.0) {
                     this.pearlTracker.markAnswered(var4.getEntityId());
                     this.selfUpPending = -1;
                     break;
                  }
               }
            }
         }
      }

      boolean var5 = this.pearlThrownUp;
      this.pearlThrownUp = false;
      if (var5 && this.config.self() && var1.currentScreen == null && !(var1.thePlayer.rotationPitch > -85.0F)) {
         if (this.tick - this.lastFireballTick >= 10) {
            int var6 = this.fireballSlot();
            if (var6 < 0) {
               this.alert(
                  S.d("w4ocM0iL/GkGD3fr", -355820791), S.d("2DASy0UxLKjqMqYpsx2Flvua6YnztVdiQGIzGkQEAgd03sY4kFFBkd1o9FaF2KBzjjH0190dbPXQdQ==", 1141977165)
               );
            } else {
               int var7 = var1.thePlayer.inventory.currentItem;
               var1.thePlayer.inventory.currentItem = var6;
               var1.playerController.sendUseItem(var1.thePlayer, var1.theWorld, var1.thePlayer.inventory.getCurrentItem());
               var1.thePlayer.inventory.currentItem = var7;
               this.lastFireballTick = this.tick;
               this.selfUpPending = this.tick;
               if (this.config.chatAlerts()) {
                  message(
                     S.d(
                        "CeDS3RCbVF6v1zp5ssJwqjAHKiV8ZD3ou5W+XDBB20omXk+5fUi4eTkVu0hRmkCBCh/TyqHq/ucWRyqgxh+PcvZrUVJvIVEU5NBvteOV/ET44htlHLouI86T+2L04Tq/NVJluFf4EwoB7bGmEzUiL3CTkGm9w6efC6o0NGExRWrWCQ==",
                        81292761
                     )
                  );
               }
            }
         }
      }
   }

   public static void onPacketSent(Packet<?> var0) {
      Recovered_6 var1 = instance;
      if (var1 != null
         && var1.config != null
         && var1.config.enabled()
         && var1.config.self()
         && var1.inBedWarsGame()
         && var0 instanceof C08PacketPlayerBlockPlacement) {
         C08PacketPlayerBlockPlacement var2 = (C08PacketPlayerBlockPlacement)var0;
         ItemStack var3 = var2.getStack();
         if (var2.getPlacedBlockDirection() == 255 && var3 != null && var3.getItem() == Items.ender_pearl) {
            var1.pearlThrownUp = true;
         }
      }
   }

   private void returnSlot(Minecraft var1) {
      if (this.borrowed && this.lockedPoint == null) {
         if (this.previousSlot >= 0 && var1.thePlayer.inventory.currentItem == this.borrowedSlot) {
            var1.thePlayer.inventory.currentItem = this.previousSlot;
         }

         this.previousSlot = -1;
         this.borrowedSlot = -1;
         this.borrowed = false;
      }
   }

   public void restoreSlot() {
      Minecraft var1 = Minecraft.getMinecraft();
      if (this.borrowed && this.previousSlot >= 0 && var1.thePlayer != null && var1.thePlayer.inventory.currentItem == this.borrowedSlot) {
         var1.thePlayer.inventory.currentItem = this.previousSlot;
      }

      this.previousSlot = -1;
      this.borrowedSlot = -1;
      this.borrowed = false;
   }

   private boolean isFireball(ItemStack var1) {
      return var1 != null && var1.stackSize > 0 && var1.getItem() == Items.fire_charge;
   }

   private float[] rotationsTo(Vec3 var1, Vec3 var2) {
      double var3 = var2.xCoord - var1.xCoord;
      double var5 = var2.yCoord - var1.yCoord;
      double var7 = var2.zCoord - var1.zCoord;
      float var9 = (float)Math.toDegrees(Math.atan2(var7, var3)) - 90.0F;
      float var10 = (float)Math.toDegrees(-Math.atan2(var5, Math.sqrt(var3 * var3 + var7 * var7)));
      return new float[]{var9, var10};
   }

   public static String format(double var0) {
      double var2 = Math.round(var0 * 10.0) / 10.0;
      return var2 == Math.floor(var2) ? String.valueOf((int)var2) : String.valueOf(var2);
   }

   private void alert(String var1, String var2) {
      if (this.config.chatAlerts()) {
         long var3 = System.currentTimeMillis();
         Long var5 = this.alerts.get(var1);
         if (var5 == null || var3 - var5 >= 3000L) {
            this.alerts.put(var1, var3);
            message(var2);
         }
      }
   }

   private void alertCantReach(Minecraft var1) {
      if (this.config.chatAlerts()) {
         Iterator var2 = this.cantReachAlerted.iterator();

         while (var2.hasNext()) {
            if (var1.theWorld.getEntityByID((Integer)var2.next()) == null) {
               var2.remove();
            }
         }

         for (Entry var4 : this.pearlTracker.cantReach().entrySet()) {
            if (this.cantReachAlerted.add((Integer)var4.getKey())) {
               String var5 = var4.getValue() == null
                  ? S.d("EMeZjC4kLfVY28T3nAFhrNVqfIBzdINe77I6G2oS33B2MA==", 1713026751)
                  : S.d("LsvDEw==", -135961643) + (String)var4.getValue() + S.d("NnqsD5hQLSxP3I3qqDR9jPt4afo=", -2113917388);
               message(
                  S.d("kJJDvzS7CwLaYWX0cx+aLTqNGztEQGWN2Py6PZsZ4NLaQ9y3", 2005964814)
                     + var5
                     + S.d("kdOPb7BgdGtk47DJgfcZwmc2ddFNcIPKyIz/+BmWiIg/FyjA/eKf+2BNZTE=", -1780562842)
               );
            }
         }
      }
   }

   public static void message(String var0) {
      Minecraft var1 = Minecraft.getMinecraft();
      if (var1.thePlayer != null) {
         var1.thePlayer.addChatMessage(new ChatComponentText(Conditions.prefix(S.d("9kbuXySWWToO5Kufduo3XfAM", 14569471)) + var0));
      }
   }

   private static String aimDiagnosis(RotationManager var0) {
      Minecraft var1 = Minecraft.getMinecraft();
      if (var1.thePlayer == null) {
         return "";
      }

      Class var2 = var1.thePlayer.getClass();
      boolean var3 = var2 == EntityPlayerSP.class;
      return S.d("+AeCQhHNf7aKk0mNiRp0ZyAcK21flScp7WU=", -411157467)
         + var2.getName()
         + (var3 ? "" : S.d("V0Q/O4YrgTMTr4iBFaXU0ZUcvmyfjPA4BmF6dUdBjw16jpw8IMSnRh2zC6oKQOd3bUIlcDE5DIPNdh+FIyg=", 306103463))
         + S.d("28qDfccE7XssL1Li+7DuRxrr5fnRzLpvDeZvdZYVjenDl14rnFM=", 1359464004)
         + var0.getUpdateTicks()
         + S.d("kP3hLNAnxNZbqRF3m6cj8k7u", -177357433);
   }
}
