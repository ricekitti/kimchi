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

public final class z {
   private static final float AIM_TOLERANCE_DEGREES = 3.0F;
   private static final double MAX_STEP_PREDICTION = 0.8;
   private static final int MIXIN_GRACE_TICKS = 60;
   private static final int MAX_LOCK_TICKS = 6;
   private static final int FIREBALL_COOLDOWN_TICKS = 10;
   private static final long ALERT_COOLDOWN_MS = 3000L;
   private static final float SELF_UP_PITCH = -85.0F;
   private static final int SELF_UP_WINDOW = 10;
   private final Recovered_2o config;
   private final Recovered_3q model;
   private final Recovered_1f bedTracker;
   private final Recovered_8 bedWars = new Recovered_8();
   private final Recovered_3i pearlTracker;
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
   private String aimReadout = S.d("qPY=", 1019453943);
   private int previousSlot = -1;
   private int borrowedSlot = -1;
   private boolean borrowed;
   private String gate = S.d("lds=", -1457388001);
   private String status = S.d("CMUH77w6o+A=", -1970776647);
   private int statusColor = -5592406;
   private final Map<String, Long> alerts = new HashMap<>();
   private final Set<Integer> cantReachAlerted = new HashSet<>();
   private final Map<String, Integer> holdReasons = new LinkedHashMap<>();
   private final Map<String, Integer> passReasons = new LinkedHashMap<>();
   private int holdTarget = -1;
   private int targetedAtAge = -1;
   private static final String GATE_FIRING_POST = S.d("XY5qoEw4C7vP4qymW8SaEko/bPbX7CtJSujkNBBqkHrjZ4ijiYHGsSzzMx4mrNT5t+2AA3ix0IY=", 1438149151);
   private boolean pendingPost;
   private double postDistance;
   private double postNeed;
   private double postLeft;
   private static z instance;
   private int lastWalkingTicks = -1;
   private boolean walkingAlive;
   private static final double FIREBALL_HALF_WIDTH = 0.5;

   private boolean sameTick() {
      return this.config.fireSameTick() && this.walkingAlive;
   }

   public z(Recovered_2o var1) {
      Claims.register(this, 100, new Claims.Holder() {
         @Override
         public boolean holds(Claims.Resource var1) {
            return RotationManager.get().isEngaged();
         }
      });
      instance = this;
      this.config = var1;
      this.model = new Recovered_3q(var1);
      this.bedTracker = new Recovered_1f();
      this.pearlTracker = new Recovered_3i(var1, this.model);
   }

   public Recovered_3i getPearlTracker() {
      return this.pearlTracker;
   }

   public Recovered_1f getBedTracker() {
      return this.bedTracker;
   }

   public boolean inBedWarsGame() {
      return this.bedWars.inGame();
   }

   public Recovered_3q getModel() {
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
      Minecraft var1 = Minecraft.func_71410_x();
      if (var1.field_71439_g == null) {
         return -1;
      }

      for (int var2 = 0; var2 < 9; var2++) {
         if (this.isFireball(var1.field_71439_g.field_71071_by.func_70301_a(var2))) {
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
      this.aimReadout = S.d("s+U=", 514404321);
      this.tick = 0;
      this.gate = S.d("lP8=", -525939453);
      this.status = S.d("9VuQ7TSGSsk=", -2042334238);
      this.statusColor = -5592406;
   }

   @SubscribeEvent
   public void onWorldJoin(EntityJoinWorldEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.entity == var2.field_71439_g) {
         this.restoreSlot();
         this.reset();
      } else {
         if (var1.entity instanceof EntityFireball && var2.field_71439_g != null) {
            double var3 = var1.entity.field_70165_t - var2.field_71439_g.field_70165_t;
            double var5 = var1.entity.field_70163_u - (var2.field_71439_g.field_70163_u + var2.field_71439_g.func_70047_e());
            double var7 = var1.entity.field_70161_v - var2.field_71439_g.field_70161_v;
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
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.phase == TickEvent.Phase.START && var2.field_71439_g != null && var2.field_71441_e != null && var1.player == var2.field_71439_g) {
         if (!this.config.enabled()) {
            if (this.lockedPoint != null || this.borrowed) {
               this.releaseLock();
               this.restoreSlot();
            }

            RotationManager.get().setEngaged(false);
         } else {
            this.tick++;
            Vec3 var3 = new Vec3(
               var2.field_71439_g.field_70165_t, var2.field_71439_g.field_70163_u + var2.field_71439_g.func_70047_e(), var2.field_71439_g.field_70161_v
            );
            this.warnIfMixinMissing();
            this.bedWars.tick(this.tick);
            if (this.bedWars.inGame()) {
               t.ensurePlaced();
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
               this.gate = S.d("NtVhEtsgcA6Fo/4Lcy0+yI1kRoQTGjt6vIk=", 272275191);
               this.status = this.config.debug() ? S.d("YFZs3st9m33jXjsGLxg=", 415503123) + this.bedWars.getReason() : S.d("1Vfowqi2oyI=", -1311002155);
               this.statusColor = -5592406;
            }
         }
      }
   }

   private void noteTiming(Minecraft var1) {
      int var2 = this.pearlTracker.getTargetId();
      if (var2 == -1) {
         this.holdTarget = -1;
         if (this.pearlTracker.getPearlsSeen() > 0 && !S.d("pN4=", 1441547716).equals(this.pearlTracker.getLastReject())) {
            count(this.passReasons, reasonOf(this.pearlTracker.getLastReject()));
         }
      } else {
         if (var2 != this.holdTarget) {
            this.holdTarget = var2;
            this.holdReasons.clear();
            Entity var3 = var1.field_71441_e.func_73045_a(var2);
            this.targetedAtAge = var3 != null ? var3.field_70173_aa : -1;
         }

         if (!S.d("5VpVFmRbP9PCfg==", 1385454421).equals(this.gate)
            && !S.d("i3Ush/XH23UrM6FPiwNtWK6bxloS5UJ/c0Us5/z7CJ3cdGQu/9dWBkWksLS85Ei6vY3NiYpcUD4=", -307300466).equals(this.gate)) {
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

      for (String var5 : var0.split(S.d("4bU=", -1527577173))) {
         if (var5.contains(S.d("IdY=", 203224370)) || !var5.isEmpty() && Character.isDigit(var5.charAt(0))) {
            break;
         }

         var1.append(var1.length() == 0 ? "" : S.d("WZc=", 242610134)).append(var5);
      }

      return var1.length() == 0 ? var0 : var1.toString();
   }

   private static String summary(Map<String, Integer> var0) {
      if (var0.isEmpty()) {
         return S.d("TeQlC96/T4c=", 1290299889);
      }

      StringBuilder var1 = new StringBuilder();

      for (Entry var3 : var0.entrySet()) {
         var1.append(var1.length() == 0 ? "" : S.d("AYrBjQ==", -931404750))
            .append((String)var3.getKey())
            .append(S.d("wRQKfw==", -914630352))
            .append(var3.getValue());
      }

      return var1.toString();
   }

   private void reportTiming(Minecraft var1) {
      if (this.config.debug()) {
         Entity var2 = var1.field_71441_e.func_73045_a(this.lockedTargetId);
         String var3 = var2 != null ? var2.field_70173_aa + S.d("yTI=", 531619424) : S.d("kj4=", -122502558);
         message(
            S.d("pvLuFyKJjPAXyympo6bi6tOV5ss=", -112762365)
               + var3
               + S.d("Ir9rcceL+aRpdU3KSirXp4cwygOts+VVt5EC8L5+RYT1SMOydGRRSIGA7XN0TPDDA5nYM4eDErovIyhTKR52wK05w56m//WzGn2cN/bxJMjQbQddzrA=", -613932916)
               + (this.targetedAtAge >= 0 ? this.targetedAtAge + S.d("yaI=", -705483292) : S.d("qKo=", 590334949))
               + S.d("BvXqfgTvqQ7g3uEBLNvv2ZDaF6p1rtq5RUUYPpm5lD8=", 2029273969)
               + summary(this.holdReasons)
               + S.d("cvWuDX3vVRwMyxBQOUGe40lD2Kq29qtHugr04gq2qUC75npc3StTglAUqGC8CrQDkQq2ag==", -799294633)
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
                     "oTOgwFB8rWF9zdevFvUK3cipbA7A8UjI3+Xs5wdtWEckfIS0iwFAfNEr6uW28NWQjwQn8Qg/5vtRqkim8Uk/HpX4KzXjToE2IWR0/3MkxMdHndSEUlmNcFwT/sFv0pE1cBDrv4InQF7NsYN7Wdwc0Xu+E7y6vFooZ8x9k6ML",
                     -2101149503
                  )
                  + aimDiagnosis(var1)
            );
         } else {
            if (!var1.isMixinAlive()) {
               MixinProbe.reportPlayer(Minecraft.func_71410_x().field_71439_g);
               if (var1.getRidingTicks() > 0) {
                  message(
                     S.d(
                        "vJ1Ruc1FPFd3N4YhTz5egZRNIAum4zArFdbWo7+BiSvMzgSO6rgpiyCBVFFWNe9TRpDWZJlfHrvp4kbgu6HpX4MMWabQdZ0dz+CygZDZGBW9wttomCMZPmeE37QLPD7c98Jb1qHtbTDHrUqgs/Gz3xCVmaTt1R3c8fUaU5ClxvPBIQyi2XfDYGsZOqfj8gK8E1zPKY10DgWaInIQCMyOUNffRfNprg/UhAe3+L5tQo0COIkYe83KAXo4o9+Vb7oq0Hb9Pd6MpkH67UEj9257JDce6p1lkejZTmDVyctsD/ko7Yv8eoV6f2JueJCWmbCqagWzm+qjAUkUp3Xb7ov/Q1+IOLAmJ0w5",
                        -1363211023
                     )
                  );
               } else {
                  message(
                     S.d(
                           "ZB/BzfLq+bM44162DSqbZGr963q3/Mnb/8hNA0/xUPBAfK+SBk+yXkGoVOlXEHrdGynNOes06HqOrn+KHQSXCsT3+HLk0Auo2fUukyyU2MEBUHv5prYwscd6TgeIlU8WaW1svmsKDOAVfVRWeA9nPNx+9kjNDQHU8wNDXJSsP1dBjW9LiY6qPLDtPQsapEly54T3lmElhVsvtDbFUQCQI5Mt/lgk95nUVwaVGiKcQDHt8u2eZL35/P3qe4eDNVn5mHuMlmQE6+4Cyy+kfo8AWdPiFVMZY6vPd7Uw6BebDs4=",
                           1270406017
                        )
                        + var1.getUpdateTicks()
                        + S.d("c9aohkTYYc7fMcRutoyISPtxr0HnRD5s", -722671727)
                        + var1.getRidingTicks()
                        + S.d("RcjefVRYvdt0BwDO5L/7wA+ocpFaZXv/YE9giCQrgvwWhWNA", 1165440362)
                  );
               }
            }
         }
      }
   }

   private void act(Minecraft var1, Vec3 var2) {
      this.pendingPost = false;
      if (!this.config.throwFireball()) {
         this.gate = S.d("DivSGwHueAIdzUVqDgSFJr5wyGk=", -1231059648);
         this.releaseLock();
      } else if (var1.field_71462_r != null) {
         this.gate = S.d("7ziqPzXbrLtO0VGEBD6e8HXdXs7HEw==", -1925359815);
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
         this.gate = S.d("ks6mns2soWYQiuCGphYgArHzYZGHCNDAoPWTR6Nf4LFCBcoqIen885bOlBRYwHxdC8zkzXNc", 1326404899);
      } else {
         Vec3 var3 = this.pearlTracker.getInterceptPoint();
         if (var3 == null || this.pearlTracker.getTicksToIntercept() < 0.0) {
            this.gate = S.d("bF0Jdf4YJraq5wInhHwkNrrL", 1765141829);
            this.status = S.d("zNx5qh7+QN8F7wqFJVP8Eg==", -745605914);
            this.statusColor = -5592406;
            this.aimReadout = S.d("GFc=", -1598490339);
         } else if (!this.pearlTracker.isStable()) {
            this.gate = S.d("izOw77ACnXRb7JlyZ9vd1HcKL001aBfAbHjnSzBF", -206629615) + this.pearlTracker.getAgreement();
         } else {
            int var4 = this.fireballSlot();
            if (var4 < 0) {
               this.gate = S.d("5A7uA/MJsVw3y+3OPfJTHhLRsWt8PA==", 1724128726);
               this.status = S.d("DCRNF4HFmu/JVGMIbTBZZuP8PsjbpZMpgwHXK81TvQ1XimUzUc6n3CqohZkL2xyuhyk=", 1227751589);
               this.statusColor = -43691;
               this.alert(
                  S.d("iDhGKUHalmwt/5aa", -760674058), S.d("K4m2Me9fDI6Kc8Y4pHaJpx1fD3iunbqFF6V02eCbBov201zg2ZCly6+uZ3yxDcf5k5yUvbF2JbxScA==", -38877201)
               );
            } else {
               double var5 = this.pearlTracker.getTicksToIntercept();
               double var7 = this.model.leadFlightTicksToExact(var2, var3);
               if (var5 > var7 + this.config.fireWindow() + 3.0) {
                  this.gate = S.d("OB0ZAxWynWU8gyhxJR8WwxmtPT1n8qjhMWTg+fT7", 392925212) + format(var5) + S.d("No4aJsj/+TqJO7LJ", 2106705791) + format(var7);
               } else if (this.pathBlocked(var1, this.model.launchOrigin(this.predictedEye(var1, var2)), var3)) {
                  this.gate = S.d("oD1nbMwL5VxsmxGfl+8Y5FXGmjlvpxd9", 1252031445);
               } else {
                  this.lockedPoint = var3;
                  this.lockedTargetId = this.pearlTracker.getTargetId();
                  this.lockedLeft = var5;
                  this.lockTick = this.tick;
                  this.updateAim(var1, var2);
                  if (var1.field_71439_g.field_71071_by.field_70461_c != var4) {
                     if (this.previousSlot == -1 || var1.field_71439_g.field_71071_by.field_70461_c != this.previousSlot) {
                        this.previousSlot = var1.field_71439_g.field_71071_by.field_70461_c;
                     }

                     var1.field_71439_g.field_71071_by.field_70461_c = var4;
                     this.borrowedSlot = var4;
                     this.borrowed = true;
                  }

                  this.gate = S.d("7r8ej7VBZc9nOvSf/PHxtgAccYM+B5ip", 267763604) + format(var5) + S.d("PyR84mLgunNM5vdG", -784928197) + format(var7);
                  this.status = S.d("nphr5HdrZ0TrjjJu", 1910553995);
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
         this.gate = S.d("NGV0R1WTSH+CZ2SQHSbRHCdfeSuBSZynm1M+X2RzlIYl9oKI", -434399145) + (10 - (this.tick - this.lastFireballTick)) + S.d("hnw=", -305002483);
      } else {
         int var3 = this.fireballSlot();
         if (var3 < 0) {
            this.gate = S.d("OEoicbAENDpsfB3ZQ4OOG9z4EWSfwA==", -710221990);
            this.releaseLock();
         } else {
            this.updateAim(var1, var2);
            this.updateAimReadout(var1, var2);
            double var4 = this.currentLeft();
            double var6 = this.model.launchDistance(var2, this.lockedPoint);
            double var8 = this.model.leadFlightTicksExact(var6);
            if (var4 - var8 > this.config.fireWindow() + 0.5) {
               this.gate = S.d("UA4KnoqcVpeanURlTupJLov3DiuhrsXJd5M=", 576839692) + format(var4) + S.d("xNueDhYIcoME1m7S", 573774633) + format(var8);
            } else if (!this.spoofReachingServer()) {
               RotationManager var11 = RotationManager.get();
               if (!var11.isMixinApplied()) {
                  this.gate = S.d("+VOLRApqEedtjiLvkBIxBJ7GWt/LMZ6C1sxRPv8A1Ua7eQ==", 280857556);
                  this.status = S.d("YcRprpVJWk8qlLJj55IlIDNDCxQcaH4Vl9lLz2tZHsKxOZ7otSPsVIl23Ve5GSy++0a5em0CIpOGqzUy/qmvZu12a5/gqLGz+3MzUxSo", -1389559346);
               } else {
                  this.gate = S.d("XVS44bBSSmmRFp5H6E0ylH0nu+xGtWv7aJQbhV90BzSoovBq", -884828481);
                  this.status = S.d("bTlGdb1DZMPDIA7xF750Bg53nFwdy865XVbWb8L+tzt4TfWBQf+uhkTh1zQaiDpdhVaaOuy/sMfSCII+pjlS3B1g8zy36M3lNGgmAjGzrew=", -1111580722);
               }

               this.statusColor = -43691;
            } else if (!this.sameTick() && !this.serverSeesAim(var2)) {
               if (this.armedTick != this.tick - 1) {
                  this.gate = S.d("sp0OfeU+lFdV5TqfOiriZHSyPkW0h7OL8GDqWPFUlkw=", 668256066);
               } else {
                  float[] var10 = this.aimError(var2);
                  this.gate = S.d("2bl2M3oJvCu7TVeeZxddNxblHzITJg==", 414757751)
                     + format(var10[0])
                     + S.d("jGa+O8J8HmE=", -1362569613)
                     + format(var10[1])
                     + S.d("yFFsZzA10P2bUaa4", 1613648287)
                     + (this.tick - this.lockTick)
                     + S.d("Ufk=", 1598078785);
               }
            } else if (var1.field_71439_g.field_71071_by.field_70461_c == var3 && this.isFireball(var1.field_71439_g.field_71071_by.func_70301_a(var3))) {
               if (this.pathBlocked(var1, this.model.launchOrigin(var2), this.lockedPoint)) {
                  this.gate = S.d("xaBi5REmBkWHot/yeCviSRn1F3S6pGup", -1762895649);
               } else if (this.sameTick()) {
                  this.pendingPost = true;
                  this.postDistance = var6;
                  this.postNeed = var8;
                  this.postLeft = var4;
                  this.gate = S.d("evcrD15m9vZjDt2p6Rr2Nvj/bY9i+GYtEofHAAehvzL8ghYzKFxbNO/utuVXyUIpNCPhnO0paZU=", -1084217069);
               } else {
                  this.fire(var1, var2, var6, var8, var4);
               }
            } else {
               this.gate = S.d("rzbmpZxzCGSe/EdXvJ31bJpQfBJqsouOs90=", 865255530);
            }
         }
      }
   }

   public static void afterMovementPacket() {
      z var0 = instance;
      if (var0 != null && var0.pendingPost) {
         var0.pendingPost = false;
         Minecraft var1 = Minecraft.func_71410_x();
         RotationManager var2 = RotationManager.get();
         if (var0.lockedPoint != null
            && var1.field_71439_g != null
            && var2.isActive()
            && var2.getYaw() == var0.lockedYaw
            && var2.getPitch() == var0.lockedPitch) {
            Vec3 var3 = new Vec3(
               var1.field_71439_g.field_70165_t, var1.field_71439_g.field_70163_u + var1.field_71439_g.func_70047_e(), var1.field_71439_g.field_70161_v
            );
            var0.fire(var1, var3, var0.postDistance, var0.postNeed, var0.postLeft);
         } else {
            var0.gate = S.d("/ySi1yUrSPlGSd5Ey4Q9CUyUZjPLQFDE791LOWVHgT+Ez2biC25h7f3HOQA9ZyLHeZkyZ9/pRKOFTfRceC3wJRw02gg64A==", -2084753595);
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
      return var2.func_72441_c(
         step(var1.field_71439_g.field_70165_t - var1.field_71439_g.field_70169_q),
         step(var1.field_71439_g.field_70163_u - var1.field_71439_g.field_70167_r),
         step(var1.field_71439_g.field_70161_v - var1.field_71439_g.field_70166_s)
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
      float var4 = this.armedTick == this.tick - 1 ? this.armedYaw : var1.field_71439_g.field_70177_z;
      this.lockedYaw = var4 + MathHelper.func_76142_g(var3[0] - var4);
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
      return new float[]{Math.abs(MathHelper.func_76142_g(var2[0] - this.armedYaw)), Math.abs(var2[1] - this.armedPitch)};
   }

   private void updateAimReadout(Minecraft var1, Vec3 var2) {
      if (this.config.debug()) {
         RotationManager var3 = RotationManager.get();
         float[] var4 = this.rotationsTo(this.model.launchOrigin(var2), aimPoint(this.lockedPoint));
         this.aimReadout = S.d("i0NwVfk6hZw5GQ==", 363081680)
            + degrees(var4[0], var4[1])
            + S.d("AuUHQf0z0o5DH8RExNCpWg==", 1890254255)
            + degrees(this.armedYaw, this.armedPitch)
            + S.d("loJCY76Ji4czceIK9JE=", 1748318528)
            + degrees(var3.getSentYaw(), var3.getSentPitch())
            + S.d("lPVZEtg9e+WSeR/ErOg=", 2071929468)
            + degrees(var1.field_71439_g.field_70177_z, var1.field_71439_g.field_70125_A);
      }
   }

   private static String degrees(float var0, float var1) {
      return format(MathHelper.func_76142_g(var0)) + S.d("BNc=", -818006259) + format(var1);
   }

   public String getAimReadout() {
      return this.aimReadout;
   }

   public String getMixinReadout() {
      RotationManager var1 = RotationManager.get();
      return S.d("MSneZCPPvcDq271O", -400971553)
         + (var1.isMixinApplied() ? S.d("Bi57E0CUiMqA+8zS75Y=", 653250977) : S.d("CZYm259GfrlQBhHq8b4=", 1632595011))
         + S.d("z6qPQWmQALgKKlcvymqHzMM6dAI=", 1585953572)
         + var1.getWalkingTicks()
         + (var1.getRidingTicks() > 0 ? S.d("E98/fPgLJ4zmgN9/EN+84w==", 1249129036) + var1.getRidingTicks() : "")
         + S.d("LnHez6rOVdBkLmBRoQSFEg==", -844400615)
         + var1.getRecordedTicks()
         + S.d("3gl5KORfee89sffwIdJBO16sRG0=", -1007701028)
         + var1.getSpoofedTicks()
         + S.d("iMvlOjLF8sHeSEWOJT7JSGt8vG8=", 1475806297)
         + (PacketRotation.isUsable() ? S.d("HtnpZw==", 1820605064) : S.d("TtxqFUx3SBIjx39iwZ+rWS8/Svj4pQ==", -1127481544));
   }

   private boolean pathBlocked(Minecraft var1, Vec3 var2, Vec3 var3) {
      if (!this.config.requireClearPath()) {
         return false;
      }

      Vec3 var4 = var3.func_178788_d(var2).func_72432_b();
      Vec3 var5 = var4.func_72431_c(new Vec3(0.0, 1.0, 0.0));
      if (var5.func_72433_c() < 1.0E-6) {
         var5 = new Vec3(1.0, 0.0, 0.0);
      }

      var5 = var5.func_72432_b();
      Vec3 var6 = var5.func_72431_c(var4).func_72432_b();
      double var7 = var2.func_72438_d(var3) - 1.0;

      for (int var9 = -1; var9 < 8; var9++) {
         double var10 = var9 < 0 ? 0.0 : var9 * Math.PI / 4.0;
         double var12 = var9 < 0 ? 0.0 : 0.5;
         Vec3 var14 = new Vec3(
            var5.field_72450_a * Math.cos(var10) * var12 + var6.field_72450_a * Math.sin(var10) * var12,
            var5.field_72448_b * Math.cos(var10) * var12 + var6.field_72448_b * Math.sin(var10) * var12,
            var5.field_72449_c * Math.cos(var10) * var12 + var6.field_72449_c * Math.sin(var10) * var12
         );
         Vec3 var15 = var2.func_178787_e(var14);
         MovingObjectPosition var16 = var1.field_71441_e.func_147447_a(var15, var3.func_178787_e(var14), false, true, false);
         if (var16 != null && var16.field_72307_f != null && var15.func_72438_d(var16.field_72307_f) < var7) {
            this.status = S.d("Jub2kYhTlTtwYgnB2vxa7a3BMH3EzXj3", 169346910);
            this.statusColor = -21965;
            return true;
         }
      }

      return false;
   }

   private void fire(Minecraft var1, Vec3 var2, double var3, double var5, double var7) {
      if (var1.field_71439_g.func_175149_v()) {
         this.gate = S.d("A+Nw1uKEwKtB3JkIQ5HetNJm", 1547733015);
         this.releaseLock();
      } else {
         var1.field_71442_b.func_78769_a(var1.field_71439_g, var1.field_71441_e, var1.field_71439_g.field_71071_by.func_70448_g());
         this.lastFireballTick = this.tick;
         this.gate = S.d("xnLCRhiRt6iB/A==", 1088420077);
         this.reportTiming(var1);
         this.pearlTracker.markAnswered(this.lockedTargetId);
         this.status = S.d("skoDpjTa2cr2SU6acPist072U5qdGUnKIAAJZOVYTxY=", -1689174852)
            + Math.round(var3)
            + S.d("8f4wA4195BalObdLbkdjfPXoutgqbUCLou/nGOQYiCg=", -574215700)
            + format(var5)
            + S.d("j6x7Hg==", 961408276);
         this.statusColor = -11141121;
         if (this.config.chatAlerts()) {
            message(
               S.d("zgZBBD95ro4nDJlUWj/orJZiQe+jeNNSPdImmudKtvBDdeAh0LQtWIPXs3Uos8apFDyHIKJX1gwK7CsTKMMP+UuYEMFFsViKMyx4Lg==", -671131916)
                  + format(var7)
                  + S.d("H5LVo8slanWEK02Bin3TEdHRrn2gtOIotxLy4O5sH/CPu7/F", 1607541849)
                  + format(var5)
                  + S.d("rK2vJ+7H2Xrevcy8d74=", 1467420969)
                  + format(var3)
                  + S.d("7OjxLkp0+PCKXbmALc9XGfYbTyw=", 928951730)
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
            for (Object var3 : var1.field_71441_e.field_72996_f) {
               if (var3 instanceof EntityEnderPearl) {
                  Entity var4 = (Entity)var3;
                  if (var4.field_70173_aa <= 4 && var1.field_71439_g.func_70068_e(var4) < 9.0) {
                     this.pearlTracker.markAnswered(var4.func_145782_y());
                     this.selfUpPending = -1;
                     break;
                  }
               }
            }
         }
      }

      boolean var5 = this.pearlThrownUp;
      this.pearlThrownUp = false;
      if (var5 && this.config.self() && var1.field_71462_r == null && !(var1.field_71439_g.field_70125_A > -85.0F)) {
         if (this.tick - this.lastFireballTick >= 10) {
            int var6 = this.fireballSlot();
            if (var6 < 0) {
               this.alert(
                  S.d("YVFufLWBBEt1ML30", -180949817), S.d("TRWHj4D81yEe2q3NAJbZZmRo4fQmRFlqH4AwExuvMAPJuHrRsHV/nohFHv654Yz6M6Xz3V+DAhhUsA==", 1857178300)
               );
            } else {
               int var7 = var1.field_71439_g.field_71071_by.field_70461_c;
               var1.field_71439_g.field_71071_by.field_70461_c = var6;
               var1.field_71442_b.func_78769_a(var1.field_71439_g, var1.field_71441_e, var1.field_71439_g.field_71071_by.func_70448_g());
               var1.field_71439_g.field_71071_by.field_70461_c = var7;
               this.lastFireballTick = this.tick;
               this.selfUpPending = this.tick;
               if (this.config.chatAlerts()) {
                  message(
                     S.d(
                        "/oEP59Zi9+a4/EOv455/6TLhOnI3nK4E928LjM4j+cMJxPKYBYOmeg1pqG5ldTsNVKDrz6hKfjGUui9RqHP7fPQtPdJc6JZ+5sLvQ6641WDNHhyFyDSd9CZcdhbljLwSge0mAlkk0uS4zlb+mImBuNOzzbY4zjSnPyjMlrbyywnpPw==",
                        -1367980566
                     )
                  );
               }
            }
         }
      }
   }

   public static void onPacketSent(Packet<?> var0) {
      z var1 = instance;
      if (var1 != null
         && var1.config != null
         && var1.config.enabled()
         && var1.config.self()
         && var1.inBedWarsGame()
         && var0 instanceof C08PacketPlayerBlockPlacement) {
         C08PacketPlayerBlockPlacement var2 = (C08PacketPlayerBlockPlacement)var0;
         ItemStack var3 = var2.func_149574_g();
         if (var2.func_149568_f() == 255 && var3 != null && var3.func_77973_b() == Items.field_151079_bi) {
            var1.pearlThrownUp = true;
         }
      }
   }

   private void returnSlot(Minecraft var1) {
      if (this.borrowed && this.lockedPoint == null) {
         if (this.previousSlot >= 0 && var1.field_71439_g.field_71071_by.field_70461_c == this.borrowedSlot) {
            var1.field_71439_g.field_71071_by.field_70461_c = this.previousSlot;
         }

         this.previousSlot = -1;
         this.borrowedSlot = -1;
         this.borrowed = false;
      }
   }

   public void restoreSlot() {
      Minecraft var1 = Minecraft.func_71410_x();
      if (this.borrowed && this.previousSlot >= 0 && var1.field_71439_g != null && var1.field_71439_g.field_71071_by.field_70461_c == this.borrowedSlot) {
         var1.field_71439_g.field_71071_by.field_70461_c = this.previousSlot;
      }

      this.previousSlot = -1;
      this.borrowedSlot = -1;
      this.borrowed = false;
   }

   private boolean isFireball(ItemStack var1) {
      return var1 != null && var1.field_77994_a > 0 && var1.func_77973_b() == Items.field_151059_bz;
   }

   private float[] rotationsTo(Vec3 var1, Vec3 var2) {
      double var3 = var2.field_72450_a - var1.field_72450_a;
      double var5 = var2.field_72448_b - var1.field_72448_b;
      double var7 = var2.field_72449_c - var1.field_72449_c;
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
            if (var1.field_71441_e.func_73045_a((Integer)var2.next()) == null) {
               var2.remove();
            }
         }

         for (Entry var4 : this.pearlTracker.cantReach().entrySet()) {
            if (this.cantReachAlerted.add((Integer)var4.getKey())) {
               String var5 = var4.getValue() == null
                  ? S.d("Gh0ioUJYWF2Mz9UGMgBiypGzLA660tJQ4l5iWr3KqJIE/g==", -1180304216)
                  : S.d("4J8xYw==", 1284354836) + (String)var4.getValue() + S.d("3eGV7ahbmbDieSB0UduLD3hfIY0=", -1285745459);
               message(
                  S.d("6iRPrT3wVXDCdC5eInTGBVbzZCH+LZYuuUCtZj/xR4TEFgNj", -1376379859)
                     + var5
                     + S.d("/Iv1/lSZ87haRD5eCVLxoazvUe3wzDMnHJF3ymQhIzWGmgpE6nu7l/YrKVQ=", 147836897)
               );
            }
         }
      }
   }

   public static void message(String var0) {
      Minecraft var1 = Minecraft.func_71410_x();
      if (var1.field_71439_g != null) {
         var1.field_71439_g.func_145747_a(new ChatComponentText(Conditions.prefix(S.d("u3YBzZN23elnjYAwosmJYut/", 123436579)) + var0));
      }
   }

   private static String aimDiagnosis(RotationManager var0) {
      Minecraft var1 = Minecraft.func_71410_x();
      if (var1.field_71439_g == null) {
         return "";
      }

      Class var2 = var1.field_71439_g.getClass();
      boolean var3 = var2 == EntityPlayerSP.class;
      return S.d("lHHzVkg/htLtx1gz7UTlS3+6TCM+7C3PwTY=", 1220155188)
         + var2.getName()
         + (var3 ? "" : S.d("ycFO0ydxqdlzQ/4M4SKmkZw8tNFR9Jn4CtH7grFs7emo9LCa4L4amf7ldidhxlM90eUWubLxw6M7T975imA=", -2107705782))
         + S.d("AIJOyRgtc8ub1fYUtz6vyLADRcqYus5sfhUz8WMm2YbleUV39K4=", 1127843)
         + var0.getUpdateTicks()
         + S.d("t4tyrFJ3W5rabP8go11A0JdH", -705980886);
   }
}
