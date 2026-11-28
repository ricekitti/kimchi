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
import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_05003382;
import net.minecraft.unmapped.C_18902094;
import net.minecraft.unmapped.C_24654288;
import net.minecraft.unmapped.C_34253829;
import net.minecraft.unmapped.C_42232651;
import net.minecraft.unmapped.C_45510667;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_69136080;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_94584382;
import net.minecraft.unmapped.C_97448347;

public final class Recovered_12 {
   private static final float AIM_TOLERANCE_DEGREES = 3.0F;
   private static final double MAX_STEP_PREDICTION = 0.8;
   private static final int MIXIN_GRACE_TICKS = 60;
   private static final int MAX_LOCK_TICKS = 6;
   private static final int FIREBALL_COOLDOWN_TICKS = 10;
   private static final long ALERT_COOLDOWN_MS = 3000L;
   private static final float SELF_UP_PITCH = -85.0F;
   private static final int SELF_UP_WINDOW = 10;
   private final Recovered_2o config;
   private final Recovered_3s model;
   private final Recovered_1k bedTracker;
   private final Recovered_8 bedWars = new Recovered_8();
   private final Recovered_3i pearlTracker;
   private int tick;
   private int lastFireballTick = -9999;
   private boolean pearlThrownUp;
   private int selfUpPending = -1;
   private C_94584382 lockedPoint;
   private int lockedTargetId = -1;
   private double lockedLeft;
   private int lockTick = -9999;
   private float lockedYaw;
   private float lockedPitch;
   private float armedYaw;
   private float armedPitch;
   private int armedTick = -9999;
   private String aimReadout = S.d("YAg=", -1931108423);
   private int previousSlot = -1;
   private int borrowedSlot = -1;
   private boolean borrowed;
   private String gate = S.d("Ed0=", -831062531);
   private String status = S.d("+BtZY3PHJNE=", -1003182045);
   private int statusColor = -5592406;
   private final Map<String, Long> alerts = new HashMap<>();
   private final Set<Integer> cantReachAlerted = new HashSet<>();
   private final Map<String, Integer> holdReasons = new LinkedHashMap<>();
   private final Map<String, Integer> passReasons = new LinkedHashMap<>();
   private int holdTarget = -1;
   private int targetedAtAge = -1;
   private static final String GATE_FIRING_POST = S.d("uI6tc+0iR81oyIGqPi7+kAEPJ+BI9oyMdQYb+ke6WXBRVZFWBukgYvCOBlDLKTD+W+3p2jdo7a8=", -1763060733);
   private boolean pendingPost;
   private double postDistance;
   private double postNeed;
   private double postLeft;
   private static Recovered_12 instance;
   private int lastWalkingTicks = -1;
   private boolean walkingAlive;
   private static final double FIREBALL_HALF_WIDTH = 0.5;

   private boolean sameTick() {
      return this.config.fireSameTick() && this.walkingAlive;
   }

   public Recovered_12(Recovered_2o var1) {
      Claims.register(this, 100, new Claims.Holder() {
         @Override
         public boolean holds(Claims.Resource var1) {
            return RotationManager.get().isEngaged();
         }
      });
      instance = this;
      this.config = var1;
      this.model = new Recovered_3s(var1);
      this.bedTracker = new Recovered_1k();
      this.pearlTracker = new Recovered_3i(var1, this.model);
   }

   public Recovered_3i getPearlTracker() {
      return this.pearlTracker;
   }

   public Recovered_1k getBedTracker() {
      return this.bedTracker;
   }

   public boolean inBedWarsGame() {
      return this.bedWars.inGame();
   }

   public Recovered_3s getModel() {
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
      Minecraft var1 = Minecraft.m_20213497();
      if (var1.f_28396371 == null) {
         return -1;
      }

      for (int var2 = 0; var2 < 9; var2++) {
         if (this.isFireball(var1.f_28396371.f_29439708.m_87969967(var2))) {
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
      this.aimReadout = S.d("Fyo=", -621620719);
      this.tick = 0;
      this.gate = S.d("XeU=", 2031446967);
      this.status = S.d("Tb2xZdKEf7w=", -1220065459);
      this.statusColor = -5592406;
   }

   @SubscribeEvent
   public void onWorldJoin(EntityJoinWorldEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.entity == var2.f_28396371) {
         this.restoreSlot();
         this.reset();
      } else {
         if (var1.entity instanceof C_34253829 && var2.f_28396371 != null) {
            double var3 = var1.entity.f_78826675 - var2.f_28396371.f_78826675;
            double var5 = var1.entity.f_31030949 - (var2.f_28396371.f_31030949 + var2.f_28396371.m_75246573());
            double var7 = var1.entity.f_97691941 - var2.f_28396371.f_97691941;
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
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.phase == TickEvent.Phase.START && var2.f_28396371 != null && var2.f_26407825 != null && var1.player == var2.f_28396371) {
         if (!this.config.enabled()) {
            if (this.lockedPoint != null || this.borrowed) {
               this.releaseLock();
               this.restoreSlot();
            }

            RotationManager.get().setEngaged(false);
         } else {
            this.tick++;
            C_94584382 var3 = new C_94584382(var2.f_28396371.f_78826675, var2.f_28396371.f_31030949 + var2.f_28396371.m_75246573(), var2.f_28396371.f_97691941);
            this.warnIfMixinMissing();
            this.bedWars.tick(this.tick);
            if (this.bedWars.inGame()) {
               u.ensurePlaced();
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
               this.gate = S.d("n25KzZ6fqawnH1EGDNMTuDvUE7N0ZGQPP+A=", -2082384988);
               this.status = this.config.debug() ? S.d("aAzMeY7bq+LFHnrSJnc=", 1430511243) + this.bedWars.getReason() : S.d("4oe9+qlZVlc=", 1196312581);
               this.statusColor = -5592406;
            }
         }
      }
   }

   private void noteTiming(Minecraft var1) {
      int var2 = this.pearlTracker.getTargetId();
      if (var2 == -1) {
         this.holdTarget = -1;
         if (this.pearlTracker.getPearlsSeen() > 0 && !S.d("Qrk=", 66859499).equals(this.pearlTracker.getLastReject())) {
            count(this.passReasons, reasonOf(this.pearlTracker.getLastReject()));
         }
      } else {
         if (var2 != this.holdTarget) {
            this.holdTarget = var2;
            this.holdReasons.clear();
            C_42232651 var3 = var1.f_26407825.m_99124674(var2);
            this.targetedAtAge = var3 != null ? var3.f_41909716 : -1;
         }

         if (!S.d("u6V+1bdxX8xPYQ==", 117501978).equals(this.gate)
            && !S.d("SbC0LBlCH0hdtWPAP5Vv/Ip+0fIEs6YIVYC26TZDSAv5n7zIgNFDjRe6m6XdpBG6Qr96Ior8Pxc=", -1116053516).equals(this.gate)) {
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

      for (String var5 : var0.split(S.d("otM=", 585588480))) {
         if (var5.contains(S.d("hJo=", -590848966)) || !var5.isEmpty() && Character.isDigit(var5.charAt(0))) {
            break;
         }

         var1.append(var1.length() == 0 ? "" : S.d("NBY=", -1100679163)).append(var5);
      }

      return var1.length() == 0 ? var0 : var1.toString();
   }

   private static String summary(Map<String, Integer> var0) {
      if (var0.isEmpty()) {
         return S.d("ewJHm7bHFjs=", -1703635561);
      }

      StringBuilder var1 = new StringBuilder();

      for (Entry var3 : var0.entrySet()) {
         var1.append(var1.length() == 0 ? "" : S.d("jOukWw==", -589664763))
            .append((String)var3.getKey())
            .append(S.d("zbQyQg==", -68930252))
            .append(var3.getValue());
      }

      return var1.toString();
   }

   private void reportTiming(Minecraft var1) {
      if (this.config.debug()) {
         C_42232651 var2 = var1.f_26407825.m_99124674(this.lockedTargetId);
         String var3 = var2 != null ? var2.f_41909716 + S.d("aHM=", -1318898818) : S.d("vd0=", -187605266);
         message(
            S.d("eetPoY6OtFf5KW4X957xh38HsFA=", -1136325323)
               + var3
               + S.d("336BSCHnnvApzjxARBtURPymxUpoB06y2eds1q/Dwzod4t78Za9mJ1BrdPmac1m+QhD17ZUzwIoYbjD/wvoQGEJSQfWVUhjHN4F3mVTbdDBbP2cMG6g=", -1144806682)
               + (this.targetedAtAge >= 0 ? this.targetedAtAge + S.d("OtU=", -920006753) : S.d("6Mw=", 1056049460))
               + S.d("K+BjPXOu+qqpN1Y7OB8/MhcbG4fHmL7YndrIqxMmnS8=", -1034932361)
               + summary(this.holdReasons)
               + S.d("43C3v/4unBbAhjrLWZnmo9Onk70CgUunplHhrTK2fEVx0UCMe6W8XSHKUyt4XiwfxTu9RQ==", 2036014110)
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
                     "ao5cJ3D+WUsCUnGTHJ1+iOCpyQ/93iCU452BOUk4VbzMiCLiwp/2IJVzJyPWOZmFxzv2E4kqwk0xlWMLdnCf1RaVRFLTXIaB+4bKRrz2qj8Os8auSbcNclH8t5Z2qnpR28IloCeLyU0Q2zulH1oxGxbrgfA6Z7WkbHenJpN6",
                     -2026698719
                  )
                  + aimDiagnosis(var1)
            );
         } else {
            if (!var1.isMixinAlive()) {
               MixinProbe.reportPlayer(Minecraft.m_20213497().f_28396371);
               if (var1.getRidingTicks() > 0) {
                  message(
                     S.d(
                        "VVh6HHpLIA6S+H3D8Si8k/cfSaCyzcTwK67gNyJRxotYKVawHG8Hi6/lCuvDekvqhwVesQZ3ILqQUfzTYhog/I4tLiLVN6sLDDhF/9Yb4/AN5ZVrFmsieoY7Lk684cikQV+l7te0o0cS8kmzNTpLeRnc8nhOpecMSMHPoPXZzlGTqUsoKfDj1JinBZZK2GuH5FDCE5tWOSqzG9TjZYLhAhj+o8rNguVeAdzdvccCw6uf5dSYyjb8lHSpj9equeRS5BMkfXvkrHhPCBMMrdKUaDUepXn5IbR2aXrJTeqCpjicA2h4oRnGhGOss6c/eUVsxhqcFZIbOaO6re3qrrgWvQAVKtuwd4CN",
                        -1982668231
                     )
                  );
               } else {
                  message(
                     S.d(
                           "1tFpKXfNmVSnd9ZnxOrGEoRuTOTCL8zQf07v32oQLacUtzhp9gsr5wUME8mhtOQ2PtJFjjz6synTJazOD1OVL86C3sxocDWrhyhkLrdvBVHernuyAPD/jQaBzIVEwyySsj7q6ucW24zc20uUsgI6yt0CR2XH146IDFJHFX7QaN8fHkzk4ANvW58M5OQ34WT53lfAYpL6M/2F1q2mqfQypOG9dsueoTeffVm9CunGtAZcS0p3eEeLaj3pOvex5AX9eNSRx9XaNS9AyT1X3EaaRs5w3Os+aTVWZhKkyQdug98=",
                           -239001918
                        )
                        + var1.getUpdateTicks()
                        + S.d("1yw8E484x654H2NTgjyIIePSVDpBSaaN", -701486751)
                        + var1.getRidingTicks()
                        + S.d("Z0aY8J0GziTnKXjNHIbWEvcaG88daWrUy2j+B7sqawEjWTyg", 1930905413)
                  );
               }
            }
         }
      }
   }

   private void act(Minecraft var1, C_94584382 var2) {
      this.pendingPost = false;
      if (!this.config.throwFireball()) {
         this.gate = S.d("jAlbOtvwkiSWuxcJ3hWxt/OTP8w=", 777626740);
         this.releaseLock();
      } else if (var1.f_70816363 != null) {
         this.gate = S.d("AHusU4iT4JExgYQM3HtMNokZAmaQWw==", -723027812);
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

   private void acquireLock(Minecraft var1, C_94584382 var2) {
      if (Claims.blocked(this, Claims.Resource.LOOK)) {
         this.gate = S.d("Lo3rIQDF2NKX2uRSKI18jw/jvFbw+uLyay9pqzuahOuysY+3A6scok1ZK0pHNQ2cfLuQla/M", -784563934);
      } else {
         C_94584382 var3 = this.pearlTracker.getInterceptPoint();
         if (var3 == null || this.pearlTracker.getTicksToIntercept() < 0.0) {
            this.gate = S.d("zZ0RJBAUV22oO8ptwB8ab4g3", -695803912);
            this.status = S.d("L/K0wgzhu8VI+TBrScwwBw==", 85332062);
            this.statusColor = -5592406;
            this.aimReadout = S.d("F4I=", 1976561373);
         } else if (!this.pearlTracker.isStable()) {
            this.gate = S.d("5YZfmnfFI6+4WX7U42qkX9QgfAhE72pCd8cibIFp", -1167445199) + this.pearlTracker.getAgreement();
         } else {
            int var4 = this.fireballSlot();
            if (var4 < 0) {
               this.gate = S.d("XzWVtRVBUVpgkTUO+QT6SwcDrA+6uw==", -1625110991);
               this.status = S.d("xYs9j08+5CiKP0d7aAqPNDO/EyBW44FDbCrAWszXnCNJVWT2BuTGQBdHY5vtgmYQxoM=", -110999811);
               this.statusColor = -43691;
               this.alert(
                  S.d("g18YcaLqSsBmCFEv", -321138504), S.d("X7uZ7aP/e83qfrNqGSsr9PPyOmjuwqF7g5K48x2WOACs8vGXr3lN2LWYON3wLhoOEFDqkfLUymXXeA==", -706570383)
               );
            } else {
               double var5 = this.pearlTracker.getTicksToIntercept();
               double var7 = this.model.leadFlightTicksToExact(var2, var3);
               if (var5 > var7 + this.config.fireWindow() + 3.0) {
                  this.gate = S.d("BHK5xRRM01KwCk5YeAkuV4IWBJ4ZSV8/ChOVKGrK", -142743139) + format(var5) + S.d("OEoqwdO/ahlpqyep", 764787134) + format(var7);
               } else if (this.pathBlocked(var1, this.model.launchOrigin(this.predictedEye(var1, var2)), var3)) {
                  this.gate = S.d("9P9R0GkmjH0ZNdBgK53EtQmPBWzFd/tI", 2103025659);
               } else {
                  this.lockedPoint = var3;
                  this.lockedTargetId = this.pearlTracker.getTargetId();
                  this.lockedLeft = var5;
                  this.lockTick = this.tick;
                  this.updateAim(var1, var2);
                  if (var1.f_28396371.f_29439708.f_13682807 != var4) {
                     if (this.previousSlot == -1 || var1.f_28396371.f_29439708.f_13682807 != this.previousSlot) {
                        this.previousSlot = var1.f_28396371.f_29439708.f_13682807;
                     }

                     var1.f_28396371.f_29439708.f_13682807 = var4;
                     this.borrowedSlot = var4;
                     this.borrowed = true;
                  }

                  this.gate = S.d("ucv3Y04v7iTpLCXtINHrCXUYGwf4BFHY", 835777486) + format(var5) + S.d("YKvc5PqBQNHs5d2N", -1056500098) + format(var7);
                  this.status = S.d("i+2sBy0ZMAAJbeHX", 232178568);
                  this.statusColor = -171;
                  if (this.sameTick()) {
                     this.tryFire(var1, var2);
                  }
               }
            }
         }
      }
   }

   private void tryFire(Minecraft var1, C_94584382 var2) {
      if (this.tick - this.lastFireballTick < 10) {
         this.updateAim(var1, var2);
         this.gate = S.d("v2d+vebZ5b9APg01zBPIU5d3AD86qV1JrN5nf8HkfckaA6gW", 1589327509) + (10 - (this.tick - this.lastFireballTick)) + S.d("JPM=", 97848685);
      } else {
         int var3 = this.fireballSlot();
         if (var3 < 0) {
            this.gate = S.d("UGfvitmESvdnEqZoX1yIgcReLle3Fg==", 439714000);
            this.releaseLock();
         } else {
            this.updateAim(var1, var2);
            this.updateAimReadout(var1, var2);
            double var4 = this.currentLeft();
            double var6 = this.model.launchDistance(var2, this.lockedPoint);
            double var8 = this.model.leadFlightTicksExact(var6);
            if (var4 - var8 > this.config.fireWindow() + 0.5) {
               this.gate = S.d("zDfGoxsb2YeR4/cj9g33wZJJ2ownsuPQApY=", -213631219) + format(var4) + S.d("vPS600ycEneFE+PS", -3522471) + format(var8);
            } else if (!this.spoofReachingServer()) {
               RotationManager var11 = RotationManager.get();
               if (!var11.isMixinApplied()) {
                  this.gate = S.d("zXPK2Ji70JS1vBYi3tDM+tuusAzHC6lPidEqUVruPUm+pA==", -1368319708);
                  this.status = S.d("uftau98csHVGv+ssADU3QJ0OCBOXfPY2Hk+226mhG+eO7noxVqb7ZztTcUULEaFymHV/2ijPKvrDM8tx3itvbfRRt4zGXFzMeYiesyul", 1968201133);
               } else {
                  this.gate = S.d("u4I7EJElCbtCXMbaPCJksz7PcWM91toTE4BGV71wG2yOX4hD", 1257352802);
                  this.status = S.d("yOclwK8prEMdmh10piRYlxgbUCuxvtAzhTU7UinvtisLT0HDoTH7fOv4dQnmMVWeR43RbShY+6SwiX8yM1eS+DVYIFGqZ5GjeQJ/CfN0wDg=", 265472);
               }

               this.statusColor = -43691;
            } else if (!this.sameTick() && !this.serverSeesAim(var2)) {
               if (this.armedTick != this.tick - 1) {
                  this.gate = S.d("DLzhstGO4dI1LWhL/vwkf3Ybdk6CuU5U+8XmNUwkP+Y=", 1803665195);
               } else {
                  float[] var10 = this.aimError(var2);
                  this.gate = S.d("hYGTEOAaCQOGOit5mAIyzs35IXkmLA==", 114044657)
                     + format(var10[0])
                     + S.d("RgElqUyneDI=", 1489356753)
                     + format(var10[1])
                     + S.d("l2n1OjHX+N9PIopn", -967704972)
                     + (this.tick - this.lockTick)
                     + S.d("tbk=", -561633772);
               }
            } else if (var1.f_28396371.f_29439708.f_13682807 == var3 && this.isFireball(var1.f_28396371.f_29439708.m_87969967(var3))) {
               if (this.pathBlocked(var1, this.model.launchOrigin(var2), this.lockedPoint)) {
                  this.gate = S.d("Ob08z8mUhyGOecEKqSMMGMGdFHHnU0o0", 2129951726);
               } else if (this.sameTick()) {
                  this.pendingPost = true;
                  this.postDistance = var6;
                  this.postNeed = var8;
                  this.postLeft = var4;
                  this.gate = S.d("ahzbS6PsHrthzuL09qgMuA2gYvPLqvNQVDksw18R/2Fd1rt6DLmih6fHI/ptStPMThWdZp1C8Q4=", -2082203829);
               } else {
                  this.fire(var1, var2, var6, var8, var4);
               }
            } else {
               this.gate = S.d("WzeDJPTS+nOuFbXlCfXXQdxZ63xVeIOcdgc=", -188832479);
            }
         }
      }
   }

   public static void afterMovementPacket() {
      Recovered_12 var0 = instance;
      if (var0 != null && var0.pendingPost) {
         var0.pendingPost = false;
         Minecraft var1 = Minecraft.m_20213497();
         RotationManager var2 = RotationManager.get();
         if (var0.lockedPoint != null && var1.f_28396371 != null && var2.isActive() && var2.getYaw() == var0.lockedYaw && var2.getPitch() == var0.lockedPitch) {
            C_94584382 var3 = new C_94584382(var1.f_28396371.f_78826675, var1.f_28396371.f_31030949 + var1.f_28396371.m_75246573(), var1.f_28396371.f_97691941);
            var0.fire(var1, var3, var0.postDistance, var0.postNeed, var0.postLeft);
         } else {
            var0.gate = S.d("ohJlcanyCghQbyEp7Il5qP1+1w4A+ufLPUseCbeZPk8wKphoK8/KFUqmEql8Vjklg7LX5cefApcJ6+HMKDYDOeKFJcZLvg==", 2003384568);
         }
      }
   }

   private double currentLeft() {
      return this.lockedLeft - (this.tick - this.lockTick);
   }

   private boolean lockStillValid(C_94584382 var1) {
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

   private C_94584382 predictedEye(Minecraft var1, C_94584382 var2) {
      return var2.m_88858529(
         step(var1.f_28396371.f_78826675 - var1.f_28396371.f_59999765),
         step(var1.f_28396371.f_31030949 - var1.f_28396371.f_90348373),
         step(var1.f_28396371.f_97691941 - var1.f_28396371.f_88346412)
      );
   }

   private static double step(double var0) {
      if (var0 > 0.8) {
         return 0.8;
      } else {
         return var0 < -0.8 ? -0.8 : var0;
      }
   }

   private static C_94584382 aimPoint(C_94584382 var0) {
      return var0;
   }

   private void updateAim(Minecraft var1, C_94584382 var2) {
      float[] var3 = this.rotationsTo(this.model.launchOrigin(this.predictedEye(var1, var2)), aimPoint(this.lockedPoint));
      float var4 = this.armedTick == this.tick - 1 ? this.armedYaw : var1.f_28396371.f_80130373;
      this.lockedYaw = var4 + C_45510667.m_83449261(var3[0] - var4);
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

   private boolean serverSeesAim(C_94584382 var1) {
      if (this.armedTick != this.tick - 1) {
         return false;
      }

      float[] var2 = this.aimError(var1);
      return var2[0] <= 3.0F && var2[1] <= 3.0F;
   }

   private float[] aimError(C_94584382 var1) {
      float[] var2 = this.rotationsTo(this.model.launchOrigin(var1), aimPoint(this.lockedPoint));
      return new float[]{Math.abs(C_45510667.m_83449261(var2[0] - this.armedYaw)), Math.abs(var2[1] - this.armedPitch)};
   }

   private void updateAimReadout(Minecraft var1, C_94584382 var2) {
      if (this.config.debug()) {
         RotationManager var3 = RotationManager.get();
         float[] var4 = this.rotationsTo(this.model.launchOrigin(var2), aimPoint(this.lockedPoint));
         this.aimReadout = S.d("kjh6PqfzllgLwQ==", 1301560200)
            + degrees(var4[0], var4[1])
            + S.d("dj7VYmttw07ta/EDuC9GZg==", -1664431897)
            + degrees(this.armedYaw, this.armedPitch)
            + S.d("u+6jDKJkfkppilTEknk=", 1514630545)
            + degrees(var3.getSentYaw(), var3.getSentPitch())
            + S.d("sUvpSlxKm39uSInhp8w=", -1680040718)
            + degrees(var1.f_28396371.f_80130373, var1.f_28396371.f_03549461);
      }
   }

   private static String degrees(float var0, float var1) {
      return format(C_45510667.m_83449261(var0)) + S.d("j8Y=", 1631646371) + format(var1);
   }

   public String getAimReadout() {
      return this.aimReadout;
   }

   public String getMixinReadout() {
      RotationManager var1 = RotationManager.get();
      return S.d("Q23kL64BCBVUxDjM", 1544810272)
         + (var1.isMixinApplied() ? S.d("KHPcqOlp/j69KgPLLB8=", 220890570) : S.d("Ad/TLyNL4kcIDILosrM=", 560531921))
         + S.d("w0mHMahQPonFZNZ4cDxqWMBTY8w=", 1205324990)
         + var1.getWalkingTicks()
         + (var1.getRidingTicks() > 0 ? S.d("R0PPO2wzhmpXxhzUQ8WwGA==", -1195058433) + var1.getRidingTicks() : "")
         + S.d("/J+zmXAhrUYaf0j0cUYagg==", 786291254)
         + var1.getRecordedTicks()
         + S.d("K5kJsOyU+fWNleHVaOAjmyFhLDA=", 1683945992)
         + var1.getSpoofedTicks()
         + S.d("qb/1jI+bOoD3zT19weo7UnlC/xs=", -1324683042)
         + (PacketRotation.isUsable() ? S.d("y5m16A==", 1544804355) : S.d("ud73o/FpR7tp7UMp3YmwfCTo+42sSA==", -1564536234));
   }

   private boolean pathBlocked(Minecraft var1, C_94584382 var2, C_94584382 var3) {
      if (!this.config.requireClearPath()) {
         return false;
      }

      C_94584382 var4 = var3.m_70240096(var2).m_46481716();
      C_94584382 var5 = var4.m_19123419(new C_94584382(0.0, 1.0, 0.0));
      if (var5.m_31856005() < 1.0E-6) {
         var5 = new C_94584382(1.0, 0.0, 0.0);
      }

      var5 = var5.m_46481716();
      C_94584382 var6 = var5.m_19123419(var4).m_46481716();
      double var7 = var2.m_74339345(var3) - 1.0;

      for (int var9 = -1; var9 < 8; var9++) {
         double var10 = var9 < 0 ? 0.0 : var9 * Math.PI / 4.0;
         double var12 = var9 < 0 ? 0.0 : 0.5;
         C_94584382 var14 = new C_94584382(
            var5.f_96140729 * Math.cos(var10) * var12 + var6.f_96140729 * Math.sin(var10) * var12,
            var5.f_95060918 * Math.cos(var10) * var12 + var6.f_95060918 * Math.sin(var10) * var12,
            var5.f_88390642 * Math.cos(var10) * var12 + var6.f_88390642 * Math.sin(var10) * var12
         );
         C_94584382 var15 = var2.m_88217972(var14);
         C_24654288 var16 = var1.f_26407825.m_39818017(var15, var3.m_88217972(var14), false, true, false);
         if (var16 != null && var16.f_94083482 != null && var15.m_74339345(var16.f_94083482) < var7) {
            this.status = S.d("7fSAiB0+J3L99Lvgd/6hTMgLhwpORHUz", -921836055);
            this.statusColor = -21965;
            return true;
         }
      }

      return false;
   }

   private void fire(Minecraft var1, C_94584382 var2, double var3, double var5, double var7) {
      if (var1.f_28396371.m_13836848()) {
         this.gate = S.d("sxkyV9/O0b7fpJmZkWxvPt9N", 869308385);
         this.releaseLock();
      } else {
         var1.f_17639899.m_85917970(var1.f_28396371, var1.f_26407825, var1.f_28396371.f_29439708.m_27760697());
         this.lastFireballTick = this.tick;
         this.gate = S.d("Y96mrvoOQ8adlw==", -2014322405);
         this.reportTiming(var1);
         this.pearlTracker.markAnswered(this.lockedTargetId);
         this.status = S.d("W3uylLTpCB72vTAX8LD3wXPNJwI0pNH58xl/U9CBcDI=", -157176145)
            + Math.round(var3)
            + S.d("ORs25x+1FZn1p6A6nTqXc1FoybPDDaRoYXeL01Rbgys=", 676822546)
            + format(var5)
            + S.d("BvZz9Q==", 1250371556);
         this.statusColor = -11141121;
         if (this.config.chatAlerts()) {
            message(
               S.d("m0uYdKscH2Rr3xOUFPvxY4P2aof2mS0S1okatkwoNT7ebttHbJHbAohrwZeDGF31MhTNyyHm2SEFVzT/kGNQR7ySnjP2mhqLmhUyrA==", -617864651)
                  + format(var7)
                  + S.d("d9bxjIuiUR/ZXp5+sY+Lpum6oHXLNKZa++k+++vcA4Rr6ayy", -869258035)
                  + format(var5)
                  + S.d("C547DeXXw4j7KWV0lgM=", -1609066201)
                  + format(var3)
                  + S.d("BajtiAtOouTA0qPQqOOVTRxBzBI=", -1464524316)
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
            for (Object var3 : var1.f_26407825.f_97717459) {
               if (var3 instanceof C_05003382) {
                  C_42232651 var4 = (C_42232651)var3;
                  if (var4.f_41909716 <= 4 && var1.f_28396371.m_10588239(var4) < 9.0) {
                     this.pearlTracker.markAnswered(var4.m_27036738());
                     this.selfUpPending = -1;
                     break;
                  }
               }
            }
         }
      }

      boolean var5 = this.pearlThrownUp;
      this.pearlThrownUp = false;
      if (var5 && this.config.self() && var1.f_70816363 == null && !(var1.f_28396371.f_03549461 > -85.0F)) {
         if (this.tick - this.lastFireballTick >= 10) {
            int var6 = this.fireballSlot();
            if (var6 < 0) {
               this.alert(
                  S.d("YfOL49E+CYKGI7CG", -1897300204), S.d("260vnV3ElVyyNZ8o5sRvmwt/vyXkEB8469HbJJc/jSWxGvRyqJitZmge8AXwaFi3ghRbAidX4FZd+g==", -244521078)
               );
            } else {
               int var7 = var1.f_28396371.f_29439708.f_13682807;
               var1.f_28396371.f_29439708.f_13682807 = var6;
               var1.f_17639899.m_85917970(var1.f_28396371, var1.f_26407825, var1.f_28396371.f_29439708.m_27760697());
               var1.f_28396371.f_29439708.f_13682807 = var7;
               this.lastFireballTick = this.tick;
               this.selfUpPending = this.tick;
               if (this.config.chatAlerts()) {
                  message(
                     S.d(
                        "IMqct1qXTJ709rec2ONeqjIu1WSmAEcdZ3Bw8eJfPxwolWUJN8bC3j6EqZVrP+kYxYI9oYQvhe6BAtUr51pJITuhm4qki14QDs8LQj6+VvFiQjgKSvp+DBIXtElgs2fDesHkRw3MqC0uCXRWYDtLANJWr/qx6WHS5fNBmutOxkM89Q==",
                        -2110732095
                     )
                  );
               }
            }
         }
      }
   }

   public static void onPacketSent(C_03562565<?> var0) {
      Recovered_12 var1 = instance;
      if (var1 != null && var1.config != null && var1.config.enabled() && var1.config.self() && var1.inBedWarsGame() && var0 instanceof C_18902094) {
         C_18902094 var2 = (C_18902094)var0;
         C_88708284 var3 = var2.m_52538235();
         if (var2.m_16292275() == 255 && var3 != null && var3.m_23235460() == C_97448347.f_77023302) {
            var1.pearlThrownUp = true;
         }
      }
   }

   private void returnSlot(Minecraft var1) {
      if (this.borrowed && this.lockedPoint == null) {
         if (this.previousSlot >= 0 && var1.f_28396371.f_29439708.f_13682807 == this.borrowedSlot) {
            var1.f_28396371.f_29439708.f_13682807 = this.previousSlot;
         }

         this.previousSlot = -1;
         this.borrowedSlot = -1;
         this.borrowed = false;
      }
   }

   public void restoreSlot() {
      Minecraft var1 = Minecraft.m_20213497();
      if (this.borrowed && this.previousSlot >= 0 && var1.f_28396371 != null && var1.f_28396371.f_29439708.f_13682807 == this.borrowedSlot) {
         var1.f_28396371.f_29439708.f_13682807 = this.previousSlot;
      }

      this.previousSlot = -1;
      this.borrowedSlot = -1;
      this.borrowed = false;
   }

   private boolean isFireball(C_88708284 var1) {
      return var1 != null && var1.f_60602012 > 0 && var1.m_23235460() == C_97448347.f_46810376;
   }

   private float[] rotationsTo(C_94584382 var1, C_94584382 var2) {
      double var3 = var2.f_96140729 - var1.f_96140729;
      double var5 = var2.f_95060918 - var1.f_95060918;
      double var7 = var2.f_88390642 - var1.f_88390642;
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
            if (var1.f_26407825.m_99124674((Integer)var2.next()) == null) {
               var2.remove();
            }
         }

         for (Entry var4 : this.pearlTracker.cantReach().entrySet()) {
            if (this.cantReachAlerted.add((Integer)var4.getKey())) {
               String var5 = var4.getValue() == null
                  ? S.d("vyG6wlPUc1CY7zPLj6C0m2WxgqmpBsIuo73VqjjrOJx2ig==", 975685031)
                  : S.d("rNt6Yg==", 1813066598) + (String)var4.getValue() + S.d("TybQOdUSQ+2GRbEkS77/Cgp1iRA=", -64342129);
               message(
                  S.d("a0UwPKUOXoO7Ty/u3r3aaAvhNbAXx5Id4kNC6umlfDvxtY/w", -442971739)
                     + var5
                     + S.d("hq7/+0PmuBkSPzvvXNnxk9mexq7ZArP97olClvpIyuTVQIGyNquD7T6HfBw=", -1711435812)
               );
            }
         }
      }
   }

   public static void message(String var0) {
      Minecraft var1 = Minecraft.m_20213497();
      if (var1.f_28396371 != null) {
         var1.f_28396371.m_28323918(new C_69136080(Conditions.prefix(S.d("pvvScECmdp/A8F8sjLu5ZgC2", 1766907925)) + var0));
      }
   }

   private static String aimDiagnosis(RotationManager var0) {
      Minecraft var1 = Minecraft.m_20213497();
      if (var1.f_28396371 == null) {
         return "";
      }

      Class var2 = var1.f_28396371.getClass();
      boolean var3 = var2 == C_57778754.class;
      return S.d("jt/oCYjt5+9W9zkHS9tlSPOLG8JwkE8akd8=", 600152091)
         + var2.getName()
         + (var3 ? "" : S.d("VVwu2N4XIwusmBgHszF7bqrFSJuyp4S16tWRUbyANLKacoPKVLOoJehQu0RFU79FMnQgS5c7dm57H6rX1fk=", 1522484024))
         + S.d("G2L4nSRd93E/gPEmoWjbgzbEgQHKIPDNAZ06Wa4xnjuyEY9rIOc=", 1230501505)
         + var0.getUpdateTicks()
         + S.d("N0J/zVWwuaolw+JRDHxgB2gr", 137992669);
   }
}
