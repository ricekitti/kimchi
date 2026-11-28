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

public final class Recovered_13 {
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
   private final Recovered_1h bedTracker;
   private final b bedWars = new b();
   private final Recovered_3g pearlTracker;
   private int tick;
   private int lastFireballTick = -9999;
   private boolean pearlThrownUp;
   private int selfUpPending = -1;
   private aui lockedPoint;
   private int lockedTargetId = -1;
   private double lockedLeft;
   private int lockTick = -9999;
   private float lockedYaw;
   private float lockedPitch;
   private float armedYaw;
   private float armedPitch;
   private int armedTick = -9999;
   private String aimReadout = S.d("yRo=", -13014154);
   private int previousSlot = -1;
   private int borrowedSlot = -1;
   private boolean borrowed;
   private String gate = S.d("AM8=", -2129141882);
   private String status = S.d("lwyQ28X6yBU=", 769218222);
   private int statusColor = -5592406;
   private final Map<String, Long> alerts = new HashMap<>();
   private final Set<Integer> cantReachAlerted = new HashSet<>();
   private final Map<String, Integer> holdReasons = new LinkedHashMap<>();
   private final Map<String, Integer> passReasons = new LinkedHashMap<>();
   private int holdTarget = -1;
   private int targetedAtAge = -1;
   private static final String GATE_FIRING_POST = S.d("ZO3yrY4p1m9Ti8seLdMOpCvHiDRvRgdaXFzb9PWEEIm1s5dKxH72HmwSkNueSd1zA4dPSLJ5BI0=", -1573735104);
   private boolean pendingPost;
   private double postDistance;
   private double postNeed;
   private double postLeft;
   private static Recovered_13 instance;
   private int lastWalkingTicks = -1;
   private boolean walkingAlive;
   private static final double FIREBALL_HALF_WIDTH = 0.5;

   private boolean sameTick() {
      return this.config.fireSameTick() && this.walkingAlive;
   }

   public Recovered_13(Recovered_2o var1) {
      Claims.register(this, 100, new Claims.Holder() {
         @Override
         public boolean holds(Claims.Resource var1) {
            return RotationManager.get().isEngaged();
         }
      });
      instance = this;
      this.config = var1;
      this.model = new Recovered_3s(var1);
      this.bedTracker = new Recovered_1h();
      this.pearlTracker = new Recovered_3g(var1, this.model);
   }

   public Recovered_3g getPearlTracker() {
      return this.pearlTracker;
   }

   public Recovered_1h getBedTracker() {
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
      ave var1 = ave.A();
      if (var1.h == null) {
         return -1;
      }

      for (int var2 = 0; var2 < 9; var2++) {
         if (this.isFireball(var1.h.bi.a(var2))) {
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
      this.aimReadout = S.d("uZc=", 906410349);
      this.tick = 0;
      this.gate = S.d("SlE=", -605580801);
      this.status = S.d("tKNnlRwK9Q8=", -981487762);
      this.statusColor = -5592406;
   }

   @SubscribeEvent
   public void onWorldJoin(EntityJoinWorldEvent var1) {
      ave var2 = ave.A();
      if (var1.entity == var2.h) {
         this.restoreSlot();
         this.reset();
      } else {
         if (var1.entity instanceof ws && var2.h != null) {
            double var3 = var1.entity.s - var2.h.s;
            double var5 = var1.entity.t - (var2.h.t + var2.h.aS());
            double var7 = var1.entity.u - var2.h.u;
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
      ave var2 = ave.A();
      if (var1.phase == TickEvent.Phase.START && var2.h != null && var2.f != null && var1.player == var2.h) {
         if (!this.config.enabled()) {
            if (this.lockedPoint != null || this.borrowed) {
               this.releaseLock();
               this.restoreSlot();
            }

            RotationManager.get().setEngaged(false);
         } else {
            this.tick++;
            aui var3 = new aui(var2.h.s, var2.h.t + var2.h.aS(), var2.h.u);
            this.warnIfMixinMissing();
            this.bedWars.tick(this.tick);
            if (this.bedWars.inGame()) {
               s.ensurePlaced();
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
               this.gate = S.d("0GcsjHArbt8C+w385br4GcNtcKT4IUoRc7o=", -1145940094);
               this.status = this.config.debug() ? S.d("3bmeLls1TV9fdA3aPbM=", -575362143) + this.bedWars.getReason() : S.d("5b3OGOO5Mp8=", 844785126);
               this.statusColor = -5592406;
            }
         }
      }
   }

   private void noteTiming(ave var1) {
      int var2 = this.pearlTracker.getTargetId();
      if (var2 == -1) {
         this.holdTarget = -1;
         if (this.pearlTracker.getPearlsSeen() > 0 && !S.d("73c=", 1915410117).equals(this.pearlTracker.getLastReject())) {
            count(this.passReasons, reasonOf(this.pearlTracker.getLastReject()));
         }
      } else {
         if (var2 != this.holdTarget) {
            this.holdTarget = var2;
            this.holdReasons.clear();
            pk var3 = var1.f.a(var2);
            this.targetedAtAge = var3 != null ? var3.W : -1;
         }

         if (!S.d("gPFX9yeWZr4Tlw==", 1649422776).equals(this.gate)
            && !S.d("tC/l0F47VBZnGxp2rqbiWyCQ6ugDJ4gmiSy9T7Gmhmm7WcgQUZbiLBJdbGKuZJD/gwXQqcezt0o=", -741734607).equals(this.gate)) {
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

      for (String var5 : var0.split(S.d("lTU=", 91623856))) {
         if (var5.contains(S.d("lkQ=", -1221410354)) || !var5.isEmpty() && Character.isDigit(var5.charAt(0))) {
            break;
         }

         var1.append(var1.length() == 0 ? "" : S.d("DgA=", 354096395)).append(var5);
      }

      return var1.length() == 0 ? var0 : var1.toString();
   }

   private static String summary(Map<String, Integer> var0) {
      if (var0.isEmpty()) {
         return S.d("rdlZTpTtt7g=", -40218342);
      }

      StringBuilder var1 = new StringBuilder();

      for (Entry var3 : var0.entrySet()) {
         var1.append(var1.length() == 0 ? "" : S.d("Ibfr5A==", 1457056644))
            .append((String)var3.getKey())
            .append(S.d("nqWTGA==", -329094778))
            .append(var3.getValue());
      }

      return var1.toString();
   }

   private void reportTiming(ave var1) {
      if (this.config.debug()) {
         pk var2 = var1.f.a(this.lockedTargetId);
         String var3 = var2 != null ? var2.W + S.d("A94=", -1868343187) : S.d("Njk=", -419227735);
         message(
            S.d("CXo+mdRAFrif7SMEMG4WV+Ej+5s=", -436623635)
               + var3
               + S.d("cHNmIfvL27RFgHUz/TgHmtSQ0si7lGK3u9ALjrRkaZj53p9tlaWBg/7mJhJ6Bh9mm6xM0uwQsJi7foGhYMaO1NoP8euGivD8ZeuP2QEuJYFXg5b9wZc=", -361260003)
               + (this.targetedAtAge >= 0 ? this.targetedAtAge + S.d("R2g=", 1702202227) : S.d("j/E=", -1501089271))
               + S.d("LpN/p4lXuNGjWCfVNuW2urfKLhblAJ3S/dcC4oVqZ0g=", -1085251874)
               + summary(this.holdReasons)
               + S.d("/7l6yMT8HcbIhV2lBEh4Gora+vIJXcg9UMA4ESr9IWi0viA0Sxxfl19taSzq1O6SjchMgQ==", -1840523103)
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
                     "XwgFcekADxDGNjypzJ+qjVxlaHTsAfEbpIKkftE24YZdy9haQRrO14gi6+EVYli8xXrLbiqlg+TzO4u0XVpMvkc78oL/mP5vdNRmuMHjgmK4VG4qAUEkwJgXto719Jrf6lfx5/CuvtjOmb4vKi5uW2IIJm6f3+tccB8ktH0X",
                     -606881297
                  )
                  + aimDiagnosis(var1)
            );
         } else {
            if (!var1.isMixinAlive()) {
               MixinProbe.reportPlayer(ave.A().h);
               if (var1.getRidingTicks() > 0) {
                  message(
                     S.d(
                        "7yPwkgWyNppxTsU/nZHNEw+3oDFv0EPd/T/fNUUosSDNxRAr09GS/QuQ85CgY+LK1chvPIPvTV1ocu1oi/79zFzPaXVz7OzUMVi7SkpN5qblraR/jL0BpDg1foXCrYgbgy4BGL9eoBsa0AumlmIjA07VHSi0uwAOXPrhvSLqu73HOyNuUjS8lMRQuZRWV6KOCGlz4eMz+ZPsasawdKQRe+pKYaSEkNbhY3muuAJZhuluTGVzEC4xSC+IJZZVdSN8H85TmCKPDPSYrz4MrMrn6deJnNQpEzNarXIiDWO9xx5TOnb2JNRtCXDTRDF97KzXMOlmzRv35m53cGYE5ALyedb+DPDIAdb6",
                        -651827939
                     )
                  );
               } else {
                  message(
                     S.d(
                           "5DkeuiaTEDkIL67ACZ3jGaQbBN2L3S1549ZGVTR7PPlDqiK73zQL5+3145LFCwCLe7ax8v7HlzUnTXxBamlo23nEpwaSKTYJsP9lx9i0sdkG4OA/Yx5ypZ8ECwq9/G3EaFaNeUBZvT5U6qEmjckmk+RAQbKd1QWIvN4TUB1LPVYxUPrHZBn9m/TINtKsbXaUpv7Ig/q16WHGCW6aERFuJPQrZFRwSRtPwoTRHg3T4R4kmCwjJfrU3KxwNtu1p7PPzP3PY4LdsBpC391z+7WP9ohJAQJZWDkTjsAq7NTlKt4=",
                           -1921532938
                        )
                        + var1.getUpdateTicks()
                        + S.d("frOcqjQ/7om3PWigRm0q8CKLaTuqStZ5", 1594012156)
                        + var1.getRidingTicks()
                        + S.d("hvodchjDQYTbQiO41u2hz6ufKWqxUSumjnvZuEbc0k4OuD2E", -1353923106)
                  );
               }
            }
         }
      }
   }

   private void act(ave var1, aui var2) {
      this.pendingPost = false;
      if (!this.config.throwFireball()) {
         this.gate = S.d("KBRyyF+DQMamcr4c9XOpokJb8kI=", 314507664);
         this.releaseLock();
      } else if (var1.m != null) {
         this.gate = S.d("OJ/pkyXROVRG+xV5CC0OG8D5dak/fw==", 2034481925);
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

   private void acquireLock(ave var1, aui var2) {
      if (Claims.blocked(this, Claims.Resource.LOOK)) {
         this.gate = S.d("6w9VUcw19MmSGkJAHa16ifQ2ZB5wQh3uqlZsv1jmoT4LOJgFmgI/v/pZmjczUUPCOwP02zsZ", -1077482208);
      } else {
         aui var3 = this.pearlTracker.getInterceptPoint();
         if (var3 == null || this.pearlTracker.getTicksToIntercept() < 0.0) {
            this.gate = S.d("fJl+Ig0/gqq6LsPka/Q3p8xf", 492108676);
            this.status = S.d("nKcZ45Kgmx5BsaEhO9jPiA==", -212709591);
            this.statusColor = -5592406;
            this.aimReadout = S.d("CHI=", -106965041);
         } else if (!this.pearlTracker.isStable()) {
            this.gate = S.d("rdGTeT4h+mC34+bSldmLTgBrYIZfBFizzK8h2nUL", -1736520064) + this.pearlTracker.getAgreement();
         } else {
            int var4 = this.fireballSlot();
            if (var4 < 0) {
               this.gate = S.d("hiVCwTevwBFlJdaWN1aWCjpT6R5u1g==", -1366211627);
               this.status = S.d("jYeCLceIF+wWaDgDBkB91DFAx8kBukIWdDjRS2MXyOMuosTfik3wUBGopyAk/wmlg8c=", -1753622173);
               this.statusColor = -43691;
               this.alert(
                  S.d("NfdtPWBCJUvjSUzP", -1998675953), S.d("JC6PhFKejxqvywgqZDTpP5OcjU3lkbmQz+44ESVIxNkzI8ZNPObymL5AZfptAoi43Q94q4VrIX+agg==", -227325247)
               );
            } else {
               double var5 = this.pearlTracker.getTicksToIntercept();
               double var7 = this.model.leadFlightTicksToExact(var2, var3);
               if (var5 > var7 + this.config.fireWindow() + 3.0) {
                  this.gate = S.d("BYUFMpi46NlgRH/Ssqr6xNUjPQYjcyv8h8F8XTQ4", -1581737705) + format(var5) + S.d("dtVyBjcIb0KG1+JH", 1751380284) + format(var7);
               } else if (this.pathBlocked(var1, this.model.launchOrigin(this.predictedEye(var1, var2)), var3)) {
                  this.gate = S.d("X/vPDeusLaUh+w1481HqumAb7jOzAMLU", 1463874238);
               } else {
                  this.lockedPoint = var3;
                  this.lockedTargetId = this.pearlTracker.getTargetId();
                  this.lockedLeft = var5;
                  this.lockTick = this.tick;
                  this.updateAim(var1, var2);
                  if (var1.h.bi.c != var4) {
                     if (this.previousSlot == -1 || var1.h.bi.c != this.previousSlot) {
                        this.previousSlot = var1.h.bi.c;
                     }

                     var1.h.bi.c = var4;
                     this.borrowedSlot = var4;
                     this.borrowed = true;
                  }

                  this.gate = S.d("74mKReP6OlOt6WNP3lpW+Wz24fAcgE/i", -848490831) + format(var5) + S.d("DfitSepe1Tj53lGc", -150625852) + format(var7);
                  this.status = S.d("GtMClM1tyOMHgL/8", -1903495091);
                  this.statusColor = -171;
                  if (this.sameTick()) {
                     this.tryFire(var1, var2);
                  }
               }
            }
         }
      }
   }

   private void tryFire(ave var1, aui var2) {
      if (this.tick - this.lastFireballTick < 10) {
         this.updateAim(var1, var2);
         this.gate = S.d("0llSZbaXnt/0dJq0lsmxLX8I/a0FNcmKsWqryBzJuTno/srn", -769953900)
            + (10 - (this.tick - this.lastFireballTick))
            + S.d("EwE=", -1836739977);
      } else {
         int var3 = this.fireballSlot();
         if (var3 < 0) {
            this.gate = S.d("w47g6SaYoTyPW98ibPp01zLBh+JM4A==", -160655948);
            this.releaseLock();
         } else {
            this.updateAim(var1, var2);
            this.updateAimReadout(var1, var2);
            double var4 = this.currentLeft();
            double var6 = this.model.launchDistance(var2, this.lockedPoint);
            double var8 = this.model.leadFlightTicksExact(var6);
            if (var4 - var8 > this.config.fireWindow() + 0.5) {
               this.gate = S.d("XWqar+UOsGl6NmNX8ONOrzgM+vrsaPsaaqI=", -139048678) + format(var4) + S.d("K4XsVwQHj5yX/Lvl", 140827343) + format(var8);
            } else if (!this.spoofReachingServer()) {
               RotationManager var11 = RotationManager.get();
               if (!var11.isMixinApplied()) {
                  this.gate = S.d("3hBFd+1Tzt/We99Wc9kFrjZGl31as+mz++Kzy6WcV/qlmg==", -1021727732);
                  this.status = S.d("T3/thtO4xkzx2jyptFG9OYd7IS0RzSjPlc39N3MWLl02qbdwx4fQy11gOo5qyG9kCBr4axgSbOTM7ZI55Lnojyh69CotuoIgK41bDTvE", 929550715);
               } else {
                  this.gate = S.d("z7HsSpuN/u6q2ZCO/h7pEXFReIgClnuh7aaSeqrza1kdJgt2", 229691563);
                  this.status = S.d("sIA10dfSDtf6ksTh+on829Ylocp27z+14+pqos/HkcObKHMs+nvsgyask5MdfnAbyCSiDjyArB8BC8fR1lJG68KXCbif8f4nnyHZbLSaTXk=", 1893759282);
               }

               this.statusColor = -43691;
            } else if (!this.sameTick() && !this.serverSeesAim(var2)) {
               if (this.armedTick != this.tick - 1) {
                  this.gate = S.d("g+CBitMxsXEMxG74k3Ese84Jk3WiqOqem+qXsd5HV20=", -1288809239);
               } else {
                  float[] var10 = this.aimError(var2);
                  this.gate = S.d("Lo4uPCv5mDQ/YLM3RxKf3eIBEnCPQA==", -512771056)
                     + format(var10[0])
                     + S.d("pSpACF3QfBI=", -858313381)
                     + format(var10[1])
                     + S.d("r+yk+4zJ/9KpMD0M", 2009311312)
                     + (this.tick - this.lockTick)
                     + S.d("emE=", -160459006);
               }
            } else if (var1.h.bi.c == var3 && this.isFireball(var1.h.bi.a(var3))) {
               if (this.pathBlocked(var1, this.model.launchOrigin(var2), this.lockedPoint)) {
                  this.gate = S.d("kTp9Wviwrp4eFmyE7rWiQpoJla5uJzJS", -647469329);
               } else if (this.sameTick()) {
                  this.pendingPost = true;
                  this.postDistance = var6;
                  this.postNeed = var8;
                  this.postLeft = var4;
                  this.gate = S.d("eyl05jOHloIqYG0pJbseZmcqyjedxmcAjBh2zKvRBCE6k+0IO+L/ITpS9b3Dm0aw5eRqNtgvevQ=", 568735498);
               } else {
                  this.fire(var1, var2, var6, var8, var4);
               }
            } else {
               this.gate = S.d("CfPn3JNHw/x9ecvx63VNNIqx2b3HMqMyFs8=", 643359406);
            }
         }
      }
   }

   public static void afterMovementPacket() {
      Recovered_13 var0 = instance;
      if (var0 != null && var0.pendingPost) {
         var0.pendingPost = false;
         ave var1 = ave.A();
         RotationManager var2 = RotationManager.get();
         if (var0.lockedPoint != null && var1.h != null && var2.isActive() && var2.getYaw() == var0.lockedYaw && var2.getPitch() == var0.lockedPitch) {
            aui var3 = new aui(var1.h.s, var1.h.t + var1.h.aS(), var1.h.u);
            var0.fire(var1, var3, var0.postDistance, var0.postNeed, var0.postLeft);
         } else {
            var0.gate = S.d("KE8ymmM5fm4KbJ3EsdfDsDNgrbNBILN+AFweb4hyQSNf2JOYXbZ6eE5aqffhpSEMSvPoytLT9XtSpJwQcyFLWIAFrCJ4kg==", 1560073458);
         }
      }
   }

   private double currentLeft() {
      return this.lockedLeft - (this.tick - this.lockTick);
   }

   private boolean lockStillValid(aui var1) {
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

   private aui predictedEye(ave var1, aui var2) {
      return var2.b(step(var1.h.s - var1.h.p), step(var1.h.t - var1.h.q), step(var1.h.u - var1.h.r));
   }

   private static double step(double var0) {
      if (var0 > 0.8) {
         return 0.8;
      } else {
         return var0 < -0.8 ? -0.8 : var0;
      }
   }

   private static aui aimPoint(aui var0) {
      return var0;
   }

   private void updateAim(ave var1, aui var2) {
      float[] var3 = this.rotationsTo(this.model.launchOrigin(this.predictedEye(var1, var2)), aimPoint(this.lockedPoint));
      float var4 = this.armedTick == this.tick - 1 ? this.armedYaw : var1.h.y;
      this.lockedYaw = var4 + ns.g(var3[0] - var4);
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

   private boolean serverSeesAim(aui var1) {
      if (this.armedTick != this.tick - 1) {
         return false;
      }

      float[] var2 = this.aimError(var1);
      return var2[0] <= 3.0F && var2[1] <= 3.0F;
   }

   private float[] aimError(aui var1) {
      float[] var2 = this.rotationsTo(this.model.launchOrigin(var1), aimPoint(this.lockedPoint));
      return new float[]{Math.abs(ns.g(var2[0] - this.armedYaw)), Math.abs(var2[1] - this.armedPitch)};
   }

   private void updateAimReadout(ave var1, aui var2) {
      if (this.config.debug()) {
         RotationManager var3 = RotationManager.get();
         float[] var4 = this.rotationsTo(this.model.launchOrigin(var2), aimPoint(this.lockedPoint));
         this.aimReadout = S.d("Wzl4YyIMn3r8Lw==", 371027710)
            + degrees(var4[0], var4[1])
            + S.d("AI5MnOl4XLMrXHPhMprs4w==", -845048855)
            + degrees(this.armedYaw, this.armedPitch)
            + S.d("y1Ankx1/r0aYLKNLF/k=", 1719747157)
            + degrees(var3.getSentYaw(), var3.getSentPitch())
            + S.d("WC8kl7tjB+mVK94WGFU=", 548725111)
            + degrees(var1.h.y, var1.h.z);
      }
   }

   private static String degrees(float var0, float var1) {
      return format(ns.g(var0)) + S.d("SGA=", 2084920181) + format(var1);
   }

   public String getAimReadout() {
      return this.aimReadout;
   }

   public String getMixinReadout() {
      RotationManager var1 = RotationManager.get();
      return S.d("SuAMF2Rm96M5bk14", 576585758)
         + (var1.isMixinApplied() ? S.d("D5k4RvUeE9qAZ9wU25c=", 108567104) : S.d("YHTtZV8AvcEEIKxcyL8=", 401054239))
         + S.d("PyaxZeugZzEZQDsAOAloWf8qOwU=", -1133311493)
         + var1.getWalkingTicks()
         + (var1.getRidingTicks() > 0 ? S.d("ep8IphbJ8t/EKBnL6p+hzA==", 2105190534) + var1.getRidingTicks() : "")
         + S.d("KnFhOyyJ9Vz8w35GiDEwvw==", 1298592565)
         + var1.getRecordedTicks()
         + S.d("Xsn/K/125SKDU152jewIFMoS+C0=", 1048181059)
         + var1.getSpoofedTicks()
         + S.d("lU+Bh0hxLOZOymcmfgTB3S/lkUc=", -1009770291)
         + (PacketRotation.isUsable() ? S.d("9XASJg==", -1512759213) : S.d("bEOQ27fg6LN/k5mbdqoFHe9mJ3Is6g==", 2103797630));
   }

   private boolean pathBlocked(ave var1, aui var2, aui var3) {
      if (!this.config.requireClearPath()) {
         return false;
      }

      aui var4 = var3.d(var2).a();
      aui var5 = var4.c(new aui(0.0, 1.0, 0.0));
      if (var5.b() < 1.0E-6) {
         var5 = new aui(1.0, 0.0, 0.0);
      }

      var5 = var5.a();
      aui var6 = var5.c(var4).a();
      double var7 = var2.f(var3) - 1.0;

      for (int var9 = -1; var9 < 8; var9++) {
         double var10 = var9 < 0 ? 0.0 : var9 * Math.PI / 4.0;
         double var12 = var9 < 0 ? 0.0 : 0.5;
         aui var14 = new aui(
            var5.a * Math.cos(var10) * var12 + var6.a * Math.sin(var10) * var12,
            var5.b * Math.cos(var10) * var12 + var6.b * Math.sin(var10) * var12,
            var5.c * Math.cos(var10) * var12 + var6.c * Math.sin(var10) * var12
         );
         aui var15 = var2.e(var14);
         auh var16 = var1.f.a(var15, var3.e(var14), false, true, false);
         if (var16 != null && var16.c != null && var15.f(var16.c) < var7) {
            this.status = S.d("SRn54s5EyyFvWprbiyMv9JeI3oXF7lS4", -1243294924);
            this.statusColor = -21965;
            return true;
         }
      }

      return false;
   }

   private void fire(ave var1, aui var2, double var3, double var5, double var7) {
      if (var1.h.v()) {
         this.gate = S.d("cnSHBb236+ewQAQzEssYkfor", 1785778595);
         this.releaseLock();
      } else {
         var1.c.a(var1.h, var1.f, var1.h.bi.h());
         this.lastFireballTick = this.tick;
         this.gate = S.d("mwNSrgP5o6W+fA==", -106220732);
         this.reportTiming(var1);
         this.pearlTracker.markAnswered(this.lockedTargetId);
         this.status = S.d("VDPYOSMZ7bhsdvBo1gB1gXj2HVPBBW+MdQUXBLKSTlY=", -1626665717)
            + Math.round(var3)
            + S.d("xHuEgJIEuVlYKo0GhOV7iZttNMXeBrff2NZzzGzz4xQ=", -28986700)
            + format(var5)
            + S.d("ElLCzQ==", -1199444204);
         this.statusColor = -11141121;
         if (this.config.chatAlerts()) {
            message(
               S.d("F+Sx0HhRLSY4MZiRuIIBeJ3wHmsGV6Q+WO1yB6kxKIetZhzvevdc8aeHyfMFSTO7EZ6/Lhsv1MZnrQ6ujioF+467vZ1ha5Z1Q/b6Qw==", -1163798214)
                  + format(var7)
                  + S.d("EEjhmZFaXmMM6wKx5r197GIhRebhzOtM+PxHZbwdBe3QO6Ju", 61449073)
                  + format(var5)
                  + S.d("FEkqjts6UcloI5viqO4=", -767784792)
                  + format(var3)
                  + S.d("YPP1s1DbIZwmZ8Y1Glbl0jUmJzU=", -1049070535)
            );
         }

         if (this.config.measureFireballs()) {
            this.model.beginMeasuring(this.tick, var2, this.lockedYaw, this.lockedPitch);
         }

         this.releaseLock();
      }
   }

   private void handleSelfUp(ave var1) {
      if (this.selfUpPending >= 0) {
         if (this.tick - this.selfUpPending > 10) {
            this.selfUpPending = -1;
         } else {
            for (Object var3 : var1.f.f) {
               if (var3 instanceof xa) {
                  pk var4 = (pk)var3;
                  if (var4.W <= 4 && var1.h.h(var4) < 9.0) {
                     this.pearlTracker.markAnswered(var4.F());
                     this.selfUpPending = -1;
                     break;
                  }
               }
            }
         }
      }

      boolean var5 = this.pearlThrownUp;
      this.pearlThrownUp = false;
      if (var5 && this.config.self() && var1.m == null && !(var1.h.z > -85.0F)) {
         if (this.tick - this.lastFireballTick >= 10) {
            int var6 = this.fireballSlot();
            if (var6 < 0) {
               this.alert(
                  S.d("iePMjmIHoYKul2cp", 1477398283), S.d("10I0g0126v58oTnAY705rS8MamyOusNvHtZOE0T5h3K9ji6FUWOzuwsmDwcOCy2tgncH0slqBjRVNQ==", 882417206)
               );
            } else {
               int var7 = var1.h.bi.c;
               var1.h.bi.c = var6;
               var1.c.a(var1.h, var1.f, var1.h.bi.h());
               var1.h.bi.c = var7;
               this.lastFireballTick = this.tick;
               this.selfUpPending = this.tick;
               if (this.config.chatAlerts()) {
                  message(
                     S.d(
                        "e3bMkAD3U5zHP92Mwr/4aw4oTkWS9VHpfywOQ6OP6VcVT5EkVLPhAVEhmn8+TzwwbAfkExS2nlv+z4S5tf5hllWu8Bxy2zF9QKDghVOFUZl8LCObuGmeabeWkhbqYRWEn58N+9jybgMXRgs1NYI/L2ULLr3FMMtQPvbr/oUb+uc6fA==",
                        -473423094
                     )
                  );
               }
            }
         }
      }
   }

   public static void onPacketSent(ff<?> var0) {
      Recovered_13 var1 = instance;
      if (var1 != null && var1.config != null && var1.config.enabled() && var1.config.self() && var1.inBedWarsGame() && var0 instanceof ja) {
         ja var2 = (ja)var0;
         zx var3 = var2.c();
         if (var2.b() == 255 && var3 != null && var3.b() == zy.bu) {
            var1.pearlThrownUp = true;
         }
      }
   }

   private void returnSlot(ave var1) {
      if (this.borrowed && this.lockedPoint == null) {
         if (this.previousSlot >= 0 && var1.h.bi.c == this.borrowedSlot) {
            var1.h.bi.c = this.previousSlot;
         }

         this.previousSlot = -1;
         this.borrowedSlot = -1;
         this.borrowed = false;
      }
   }

   public void restoreSlot() {
      ave var1 = ave.A();
      if (this.borrowed && this.previousSlot >= 0 && var1.h != null && var1.h.bi.c == this.borrowedSlot) {
         var1.h.bi.c = this.previousSlot;
      }

      this.previousSlot = -1;
      this.borrowedSlot = -1;
      this.borrowed = false;
   }

   private boolean isFireball(zx var1) {
      return var1 != null && var1.b > 0 && var1.b() == zy.bL;
   }

   private float[] rotationsTo(aui var1, aui var2) {
      double var3 = var2.a - var1.a;
      double var5 = var2.b - var1.b;
      double var7 = var2.c - var1.c;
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

   private void alertCantReach(ave var1) {
      if (this.config.chatAlerts()) {
         Iterator var2 = this.cantReachAlerted.iterator();

         while (var2.hasNext()) {
            if (var1.f.a((Integer)var2.next()) == null) {
               var2.remove();
            }
         }

         for (Entry var4 : this.pearlTracker.cantReach().entrySet()) {
            if (this.cantReachAlerted.add((Integer)var4.getKey())) {
               String var5 = var4.getValue() == null
                  ? S.d("cKWr55dP3yJzupRpERrJmffDOxx5cquieO4rJ+RofHgvmg==", 1639932561)
                  : S.d("Uae4Mw==", -1383241579) + (String)var4.getValue() + S.d("pKd0yHYDM75EUelu+OjNa15nVCQ=", 263196491);
               message(
                  S.d("d0+q0yv+RBCP1oMaUXwgJ5fINygzRk6m2iKzatcvFTZqooNh", 352231204)
                     + var5
                     + S.d("thIknZxGFG7YgsW8x7Ef5ibQsLAAjQtrkZMUAkBi3NQg5vkma5RzRmgijrc=", 2076908068)
               );
            }
         }
      }
   }

   public static void message(String var0) {
      ave var1 = ave.A();
      if (var1.h != null) {
         var1.h.a(new fa(Conditions.prefix(S.d("Rzx8VxABw1SRRPT2GVdC7aeb", -560566250)) + var0));
      }
   }

   private static String aimDiagnosis(RotationManager var0) {
      ave var1 = ave.A();
      if (var1.h == null) {
         return "";
      }

      Class var2 = var1.h.getClass();
      boolean var3 = var2 == bew.class;
      return S.d("yvLbvVMq/v8WHwDGc1nJcdLZPrfEMLybcKU=", -215403047)
         + var2.getName()
         + (var3 ? "" : S.d("Ivd5wWDFctxmggrHR7aUtokdpedYIs2Q86reEdsAqOJ2QrxSdNzweJ39FvogxAZK51b7bz80Qi7xteXSnzo=", 2073971450))
         + S.d("zT+LLGOUY4L3ACMgxNcVHckSDJePyW58SC27ZbZvw1mj4xrAfVY=", 373788650)
         + var0.getUpdateTicks()
         + S.d("/pUbLTf/9ku2Liz1Nss6Xxtm", -1858066757);
   }
}
