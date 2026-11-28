package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderWorldLastEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.rotation.AngleUtils;
import com.snowy.rotation.RotationManager;
import com.snowy.util.Bots;
import com.snowy.util.Claims;
import com.snowy.util.Conditions;
import com.snowy.util.InboundPackets;
import com.snowy.util.Teams;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

public final class Recovered_3 {
   public static final String CAT = S.d("6rPVp0RcyIhTHZ39", -1397521492);
   private static final double ARROW_SPEED = 3.0;
   private static final int SHORT_FLIGHT = 8;
   private static final int MIN_DRAW = 6;
   private static final double NEAR = 12.0;
   private static final double CLOSE = 8.0;
   private static final double FAR = 20.0;
   private static final int PATIENCE = 30;
   private static final double ARROW_DRAG = 0.99;
   private static final double ARROW_GRAVITY = 0.05;
   private static final int MAX_FLIGHT = 70;
   private static final double SWITCH_MARGIN = 1.25;
   private final Property enabled;
   private final Property fov;
   private final Property range;
   private final Property adaptiveDraw;
   private final Property minimumConfidence;
   private final Property ignoreTeammates;
   private final Property requireLeftClick;
   private final Property visualise;
   private final Property logShots;
   private final Property debug;
   private Recovered_3.ArrowCheck arrowCheck;
   private int lastDebugTick;
   private float turnRate = 0.45F;
   private final Property turnSpeed;
   private double lagBoost;
   private double lastGap = -1.0;
   private int fallingBehind;
   private final Map<String, Integer> waits = new HashMap<>();
   private Recovered_3.Shot pendingShot;
   private final List<Recovered_3.Shot> shots = new ArrayList<>();
   private final q tracker = new q();
   private final Set<Integer> seen = new HashSet<>();
   private wn target;
   private Recovered_3.Solution solution;
   private int hitStreak;
   private boolean releasePending;
   private boolean easing;
   private float easedYaw;
   private float easedPitch;
   private double latencyMillis;

   public Recovered_3(Configuration var1) {
      Claims.register(this, 50, new Claims.Holder() {
         @Override
         public boolean holds(Claims.Resource var1) {
            return var1 == Claims.Resource.LOOK && Recovered_3.this.target != null;
         }
      });
      this.enabled = var1.get(
         S.d("gTHMzrYTbiEUGBHx", -1017807342),
         S.d("hLxmk27zMoSMubigaKA=", -683055696),
         false,
         S.d(
            "/iiz3jEqS3tcYwTfCbCxwDtJhNt9nEEJjZcTGdbEQs3Geoq+NQ2sF/zPAoWyfTqVv4/KAavmdhe1EEiuDFXHoGyTqeqQWoGblhmgtX4Kf5c+u/OMhqYEyX9sxD+aQwyHdiw5FA==",
            97382596
         )
      );
      this.fov = var1.get(
         S.d("LVbOywLvYuAyacyE", -631113648),
         S.d("zIrsh8vj", -397866122),
         16,
         S.d(
            "YKAYT+DtTIiLxjcC+S3wYzpFAm5XjuPw9vpr5li9z6nSMpPVM+LrtLPSn40WQ3lGN8u1hJdtFiIyMEe+KidinY3o0/Vk/xhkV/exzeb4wOzH/6QrM9gsu9guVS1LJq07Lr75jIXZyhRZWeV6ZoUObrog6JX6TNMim/tcXrb4kGGQdQ56J4v09CC6mvTwD+z6liSHkRKr9AnryefXdzn78UeAC244/KL/70aJXDAl",
            -1992943379
         ),
         0,
         360
      );
      this.range = var1.get(
         S.d("qXZ1UTYwx6FIkaM+", -1749139859),
         S.d("CcG24+LiJ8/tew==", 2135026316),
         80,
         S.d("1HlC8OsUB04yW95mSJUGyWkSYX9QYuNAS1z6npo9MxHHvU8DHu13kf4YRKypznGfjDSSQgmwYjulKg==", -1180437026),
         8,
         160
      );
      var1.getCategory(S.d("vY5KBZcMzVyLlRas", -1827211419)).remove(S.d("rkE3LPdXpvVq/FiU8vqsce2ZPug=", 494195774));
      this.adaptiveDraw = var1.get(
         S.d("kQYwFdJzyT9bCrDM", -65568325),
         S.d("Xz161dzaqpjZEPJO/VZyr890PX0MVu0+TRs=", -181944737),
         true,
         S.d("oWXlZhZjuEwH1EbuWl0pG5alapkdC9UNfU0UYt0rSQxUXqpu4+GHt14u47ZwlQNyqvumZxnDPDqJvkHSxPJDvKmsk++ZuiaFcYiW2dVrsMbgiFcFEzgtkBv1NLOK2ryG", 1158633225)
      );
      this.minimumConfidence = var1.get(
         S.d("vFVm0D2UdwV85ZwA", -1269696860),
         S.d("WP8RxxxmepD4FoprFW0lHzNZY2hHUCRpGq1bNGc1cwM+pCFF", 471723285),
         40,
         S.d("KVCoOIwJFD1z4hz3rc76N/CrMk40RX7Y5ymN1PHRhMiGvY/nYCMuSme9L7ADKzyKk/EHytdNtzwDs8DWCa4lx2ez", 1535130060),
         20,
         95
      );
      this.ignoreTeammates = var1.get(
         S.d("FUiPbsNixPh+TQ74", 1144732897),
         S.d("CIzm5V1Lo2xmeGLakFl5zJmfI667hIKgJNb3PInqPOA=", 1259317035),
         true,
         S.d("+peNBJYFZfbM6qI98FSS8yTUqsrASlyZSbgOLEfw8IcHbIXyAfuzjSk/", 536802718)
      );
      this.requireLeftClick = var1.get(
         S.d("QEa0b2aWDAJ7TWeI", -247265464),
         S.d("pCV2n/HMDiv6Ni83BQs8YJStWJEnN/j5JwJPb+SkHNzUWtfo", 1684918793),
         false,
         S.d("XkIRHt1ML4D6B+2fNKo97dYc4yina3rjxnH5QU9VQv8m8YDvBeTsc3qWv51EdjIorIvM2aABnLnKU4M81ww=", -861204684)
      );
      this.visualise = var1.get(
         S.d("+8RAJDpU/cqZh7VU", 788735184),
         S.d("wh2xnraFjwbJFKkOaynAz9E1", 1247239196),
         false,
         S.d("d04JnArAb4ODEgWf7OIRHlwACwvxp34CGPrkltmTv/nMP3kzNlQ/szDLNYcXlxonf7tI0n9JQizEASLmJOs4vCwzw+QNyuIngyoAfyEaP12h+QKGslA=", -1007442692)
      );
      var1.getCategory(S.d("IHVtOAfoi5Yphhx4", -1687330331)).remove(S.d("s1H4nqSANZi97qwLfb/VTPSUgOzbVg==", -1714736778));
      var1.getCategory(S.d("IA1bM5O02p8CQYz3", -1527891766)).remove(S.d("CyYqyPxsr0mv/jRdUApJt7iSNU24zYmL", -1923007724));
      this.turnSpeed = var1.get(
         S.d("+Uv8bZSgI5l4kDLg", 1246521696),
         S.d("2BcyWWlROV2nlViLvUE5obckEIo=", -885467430),
         45,
         S.d("occHc+h5OHuw1+d+H7TwbftuuUN2msiwSjOg3WaIPS4stEQ4p1m/C5U3CUrQYUU8", 991976290),
         20,
         100
      );
      var1.getCategory(S.d("PlXBbaJLY0NoSp0c", -587549103)).remove(S.d("JHc5GTu+hug3cg==", 833237814));
      var1.getCategory(S.d("StoWbqRtWJeNz56x", 1709931042)).remove(S.d("YvDTM1VKYKEqNh1T42dKHHYB", -37190893));
      this.debug = Property.alwaysOff(S.d("PW18waGDM+NtIg==", 214537049));
      this.logShots = Property.alwaysOff(S.d("VYjz34hVWNAyoL5X8aLRGnIa", 16683037));
      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(ff<?> var1) {
            if (var1 instanceof hm) {
               final hm var2 = (hm)var1;
               ave.A().a(new Runnable() {
                  @Override
                  public void run() {
                     Recovered_3.this.tracker.knocked(var2.a(), var2.b() / 8000.0, var2.c() / 8000.0, var2.d() / 8000.0);
                  }
               });
            } else if (var1 instanceof gm && ((gm)var1).a() == 6) {
               ave.A().a(new Runnable() {
                  @Override
                  public void run() {
                     Recovered_3.this.shotLanded();
                  }
               });
            }
         }
      });
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property fovProp() {
      return this.fov;
   }

   public Property rangeProp() {
      return this.range;
   }

   public Property adaptiveDrawProp() {
      return this.adaptiveDraw;
   }

   public Property minimumConfidenceProp() {
      return this.minimumConfidence;
   }

   public Property ignoreTeammatesProp() {
      return this.ignoreTeammates;
   }

   public Property requireLeftClickProp() {
      return this.requireLeftClick;
   }

   public Property visualiseProp() {
      return this.visualise;
   }

   public Property logShotsProp() {
      return this.logShots;
   }

   public Property debugProp() {
      return this.debug;
   }

   public Property turnSpeedProp() {
      return this.turnSpeed;
   }

   private static int minDraw(double var0) {
      return (int)Math.max(6.0, Math.min(20.0, Math.ceil(6.0 + (var0 - 3.0) * 1.5)));
   }

   private void noteLag(Recovered_3.Solution var1) {
      double var2 = Math.abs(ns.g(var1.yaw - this.easedYaw)) + Math.abs(var1.pitch - this.easedPitch);
      if (var2 < 2.0) {
         this.fallingBehind = 0;
         this.lagBoost = Math.max(0.0, this.lagBoost - 0.1);
      } else if (this.lastGap >= 0.0 && var2 >= this.lastGap - 0.5 && ++this.fallingBehind >= 3) {
         this.lagBoost = Math.min(0.5, this.lagBoost + 0.15);
         this.fallingBehind = 0;
      }

      this.lastGap = var2;
   }

   private String mainWait() {
      String var1 = S.d("MDc=", 1679245814);
      int var2 = 0;

      for (Entry var4 : this.waits.entrySet()) {
         if ((Integer)var4.getValue() > var2) {
            var2 = (Integer)var4.getValue();
            var1 = (String)var4.getKey();
         }
      }

      return var2 == 0 ? S.d("H4c=", 1703270660) : var1 + S.d("MQ0vZg==", 1480704959) + var2;
   }

   private void shotLanded() {
      long var1 = System.currentTimeMillis();

      for (Recovered_3.Shot var4 : this.shots) {
         if (!var4.hit && var1 <= var4.expires) {
            var4.hit = true;
            return;
         }
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END && !this.shots.isEmpty()) {
         long var2 = System.currentTimeMillis();

         for (int var4 = this.shots.size() - 1; var4 >= 0; var4--) {
            Recovered_3.Shot var5 = this.shots.get(var4);
            if (var2 > var5.expires && (var5.checked || var2 > var5.expires + 2000L)) {
               write(this.shots.remove(var4));
            }
         }
      }
   }

   private static void write(Recovered_3.Shot var0) {
      File var1 = new File(new File(ave.A().v, S.d("lTP4Anigbh+TkQ==", -261334303)), S.d("lqUOYPFhc8M0rtSG1qMssUe/95EgsTwoODZIpynqrfCK8q/LgV0=", 1388545126));
      boolean var2 = !var1.exists();
      var1.getParentFile().mkdirs();

      try (FileWriter var3 = new FileWriter(var1, true)) {
         if (var2) {
            var3.write(
               S.d(
                  "IdjLGBcZxxsGYp8gZLOplOFJTmZqCNICDxgG1hXusyUv0HztEgrtyDMAuMgj04snfAwMv4s+he9cuKjBzDqQEJ3drSuryG9/5dIP5Vgq1+oWl9aVkiuK7Oct0F5ZDJEUtV3a8eZhlMY90jdEFdKLqa66p6rBOPgtxM66FIeoAC0QhSGU2oTYI9+JzQX9mmyz8ZSPePwerMmyG7S0ebJJMMPfxXetOSei2aV42sckomFhmF2kdk1ZbVRk",
                  -918842780
               )
            );
         }

         var3.write(
            String.format(
               Locale.ROOT,
               S.d(
                  "omCTdzcxbsLRuI7ig+oyD4xHvEfhSDFh36JYCI6YlF+4B9IkA2CMflSnqE2R5/I9/u27VDq72MrQPF2F+dpyUXNg8D4f+v85N3x6rSdeAAv5aHf6vzSY7qFZuvsBU+dL1Is=",
                  514304135
               ),
               var0.at,
               var0.confidence,
               var0.distance,
               var0.flight,
               var0.draw,
               var0.target,
               var0.hit ? 1 : 0,
               var0.closest,
               var0.along,
               var0.side,
               var0.up,
               var0.waited.replace(',', ';')
            )
         );
      } catch (IOException var16) {
      }
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      ave var2 = ave.A();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.h) {
         bew var3 = var2.h;
         if (this.enabled.getBoolean() && var3 != null && var2.f != null && !var3.I) {
            if (this.releasePending) {
               this.releasePending = false;
               if (!RotationManager.get().sentBy(this)) {
                  this.hitStreak = 0;
               } else if (drawingBow(var2) && var3.bS() && arrowSpeed(var3.bT()) > 0.0 && this.target != null) {
                  int var4 = var3.bT();
                  var2.c.c(var3);
                  if (this.arrowCheck != null && this.arrowCheck.shot != null) {
                     this.arrowCheck.shot.checked = true;
                  }

                  this.arrowCheck = new Recovered_3.ArrowCheck(
                     this.target, System.currentTimeMillis() + (this.solution != null ? this.solution.ticks : 20) * 50L + 800L
                  );
                  this.hitStreak = 0;
                  this.waits.clear();
                  if (this.logShots.getBoolean() && this.pendingShot != null) {
                     this.pendingShot.draw = var4;
                     this.pendingShot.at = System.currentTimeMillis();
                     this.pendingShot.expires = this.pendingShot.at + (this.pendingShot.flight + 10) * 50L;
                     this.shots.add(this.pendingShot);
                     this.arrowCheck.shot = this.pendingShot;
                  }
               }

               this.pendingShot = null;
            }

            this.trackPlayers(var2);
            boolean var29 = var2.m == null
               && var2.w
               && drawingBow(var2)
               && (!this.requireLeftClick.getBoolean() || Mouse.isButtonDown(0))
               && !Claims.blocked(this, Claims.Resource.LOOK);
            if (!var29) {
               this.target = null;
               this.solution = null;
               this.hitStreak = 0;
               this.waits.clear();
               this.easeBack(var3);
            } else {
               wn var5 = this.target;
               this.target = this.pickTarget(var2, this.target);
               if (this.target != var5) {
                  this.solution = null;
                  this.hitStreak = 0;
               }

               if (this.target == null) {
                  this.easeBack(var3);
               } else {
                  int var6 = var3.bS() ? var3.bT() : 0;
                  int var7 = var6 + 1;
                  boolean var8 = this.adaptiveDraw.getBoolean();
                  double var9 = var8 ? arrowSpeed(var7) : 3.0;
                  this.solution = var9 > 0.0 ? this.solve(var2, var3, this.target, var9) : null;
                  if (this.solution != null && this.solution.hit) {
                     this.hitStreak++;
                  } else {
                     this.hitStreak = 0;
                  }

                  double var11 = var3.g(this.target);
                  boolean var13 = var11 <= 12.0;
                  double var14 = this.turnSpeed.getInt(45) / 100.0;
                  double var16 = var13 ? (12.0 - var11) / 12.0 * 0.45 : 0.0;
                  this.turnRate = (float)Math.min(1.0, var14 + var16 + this.lagBoost);
                  String var18 = null;
                  if (this.solution != null) {
                     this.easeToward(var3, this.solution.yaw, this.solution.pitch);
                     this.noteLag(this.solution);
                  }

                  if (this.solution != null && this.solution.hit && reachable(this.solution, this.target)) {
                     boolean var19 = !var8 ? var6 >= 20 : this.solution.ticks <= 8 && var7 >= minDraw(var11) || var7 >= 20;
                     double var20 = this.lead();
                     boolean var22 = this.traceHits(var2, var3, this.target, this.easedYaw, this.easedPitch, var20, this.solution.ticks, var9);
                     if (var22 && var8 && var7 < 20) {
                        double var23 = arrowSpeed(var7 - 1);
                        var22 = (var23 <= 0.0 || this.traceHits(var2, var3, this.target, this.easedYaw, this.easedPitch, var20, this.solution.ticks + 2, var23))
                           && this.traceHits(var2, var3, this.target, this.easedYaw, this.easedPitch, var20, this.solution.ticks, arrowSpeed(var7 + 1));
                     }

                     double var32 = Math.max(0.0, Math.min(1.0, (var11 - 8.0) / 12.0));
                     boolean var25 = var6 >= 30;
                     double var26 = var25 ? 0.0 : this.minimumConfidence.getInt(40) / 100.0 * var32;
                     boolean var28 = this.solution.prediction != null && this.solution.prediction.confidence >= var26;
                     if (!var28) {
                        var18 = String.format(
                           S.d("IIZE1dQ1rycQPitYVQIMAB/ymwUI+8kikt3Qs4YSe6h8m8nOfmgNv8j+6r1PfHFptiO2fw==", 250591896),
                           this.solution.prediction.confidence * 100.0,
                           var26 * 100.0
                        );
                     } else if (!var19) {
                        var18 = S.d("MivfDGLW7zk+R/pN6q6a5ocj", 1256697611)
                           + var6
                           + S.d("kOnJLxDOLOArAC4j+11FhyUXlLc=", -1591730241)
                           + this.solution.ticks
                           + S.d("LpS3Hg==", -1904430871);
                     } else if (!var22) {
                        var18 = S.d("akFDvIoKDz1EBS78cG0eQFWDRF3za+dAtJgwvIhsIFWgT9wFGz8u/CIGct/RxD3e/RVZujmmQDzp0MroKgRqgEgUy+krC1HNGRkvbHQXWMo=", 720491545);
                     } else if (this.hitStreak < (!var13 && !var25 ? 2 : 1)) {
                        var18 = S.d("rnAYU3Esixu3e24DvMq1cSEyEXxt7WkxrjuOjVaQaUFM+IRfMBXwz+GfToxd82VHudHyHio3Cmh0bUSc", -659813013);
                     } else {
                        this.releasePending = true;
                        this.pendingShot = new Recovered_3.Shot(
                           this.solution.prediction.confidence,
                           var11,
                           this.solution.ticks,
                           this.target.C ? S.d("gEruDRkQmg76f379", -876642925) : S.d("qdL79nWp", -1135566507)
                        );
                        this.pendingShot.waited = this.mainWait();
                     }
                  } else {
                     if (this.solution == null) {
                        this.holdEased();
                     }

                     var18 = this.solution == null
                        ? (
                           var9 <= 0.0
                              ? S.d("bwaf8E69VD8T2VwpvaeDIkDL1lkmpgL9Y8LoMTkRWUE0Ai38K8l6wQ7yGsymPA==", 2128715438)
                              : S.d("6O2fIrs0HxbVN9rYe4AwqcmEmXLne2X1sxyVFh53M9tBRk3HmdM=", -175763039)
                        )
                        : (
                           !this.solution.hit
                              ? S.d("R4HNNvw5eY/W0AqqeBEtJQFmRz90w7UzlvE7NEETyXP/h2i6wgSQeQ7duVUnhJYuuxg=", -1535542749)
                              : S.d("hAPl4nMEfPdGTHEQJWPF9QOoNbb9v/wxwvTHzSDPNHXVZE7cQsUqwhVL", -525220169)
                        );
                  }

                  if (var18 != null) {
                     String var30 = var18.replaceAll(S.d("waADnrjq1ei+TvVcksk=", 423153672), S.d("+z0=", -616692931));
                     Integer var31 = this.waits.get(var30);
                     this.waits.put(var30, var31 == null ? 1 : var31 + 1);
                  }

                  if (var18 != null && this.debug.getBoolean() && var3.W - this.lastDebugTick >= 10) {
                     this.lastDebugTick = var3.W;
                     Conditions.message(
                        S.d("gEJjMdGlc+MGO9ab", -365034358),
                        String.format(S.d("xkUM4o2dNmNm3aqS0URQgYvP5T1vae8UoYH2rTPrNJAWSbtKiF5or4MVaszEfUYz", 64395771), var18, this.target.e_(), var11)
                     );
                  }
               }
            }
         } else {
            this.reset();
         }
      }
   }

   private void reset() {
      this.target = null;
      this.solution = null;
      this.hitStreak = 0;
      this.releasePending = false;
      this.easing = false;
   }

   private double lead() {
      return this.latencyMillis / 50.0 + 1.5;
   }

   private void followArrow(ave var1) {
      Recovered_3.ArrowCheck var2 = this.arrowCheck;
      if (var2 != null) {
         if (var2.arrow == null) {
            for (pk var4 : var1.f.f) {
               if (var4 instanceof wq && ((wq)var4).c == var1.h && var4.W <= 3) {
                  var2.arrow = (wq)var4;
                  break;
               }
            }
         }

         wq var23 = var2.arrow;
         boolean var24 = System.currentTimeMillis() > var2.until
            || var2.target.I
            || var23 != null && (var23.I || var23.W > 2 && var23.s == var23.p && var23.t == var23.q && var23.u == var23.r);
         if (var23 != null && !var23.I) {
            double var5 = var2.target.bW / 32.0;
            double var7 = var2.target.bY / 32.0;
            double var9 = var23.s - var5;
            double var11 = var23.u - var7;
            double var13 = var23.t - (var2.target.bX / 32.0 + var2.target.K * 0.5);
            double var15 = Math.sqrt(var9 * var9 + var11 * var11 + var13 * var13);
            if (var15 < var2.closest) {
               double var17 = var2.target.s - var2.target.p;
               double var19 = var2.target.u - var2.target.r;
               double var21 = Math.sqrt(var17 * var17 + var19 * var19);
               var2.closest = var15;
               var2.speed = var21;
               var2.along = var21 > 1.0E-4 ? (var9 * var17 + var11 * var19) / var21 : 0.0;
               var2.side = var21 > 1.0E-4 ? (var9 * -var19 + var11 * var17) / var21 : 0.0;
               var2.up = var13;
            }
         }

         if (var24) {
            this.arrowCheck = null;
            if (var2.shot != null) {
               var2.shot.checked = true;
               if (var23 != null && var2.closest < Double.MAX_VALUE) {
                  var2.shot.closest = var2.closest;
                  var2.shot.along = var2.along;
                  var2.shot.side = var2.side;
                  var2.shot.up = var2.up;
               }
            }

            if (this.debug.getBoolean() && var23 != null && var2.closest < Double.MAX_VALUE) {
               Conditions.message(
                  S.d("SOqkTjXIBJ9+90Yt", -1840311437),
                  String.format(
                     S.d("UlK0S+cqWQpnNFoFUCXpNGAyOEke1mP+wACm5eoc2rOyEhvy6sITHC/yAQDeOP7PNbm5VSCfDuhAc7jW54VBgnTIiiPOvdyvwWOy29XeAqQ=", 778451049),
                     Math.abs(var2.along),
                     var2.along < 0.0 ? S.d("kML9zvWit2hHPH+d", -690562798) : S.d("egcKn98qS8xPlg==", -834693165),
                     Math.abs(var2.side),
                     var2.side < 0.0 ? S.d("d/c+i/m86G4=", 701300810) : S.d("nDgjZXOYSH3GGw==", -1666564788),
                     Math.abs(var2.up),
                     var2.up < 0.0 ? S.d("fOcmNwHvl/9Kxg==", -1406198074) : S.d("yAOGtVCLYeAlsw==", -1539813193)
                  )
               );
            }
         }
      }
   }

   private void trackPlayers(ave var1) {
      this.followArrow(var1);
      HashSet var2 = new HashSet();

      for (wn var4 : var1.f.j) {
         if (var4 != var1.h && !var4.I && !(var4.bn() <= 0.0F)) {
            var2.add(var4.F());
            this.tracker.update(var4);
         }
      }

      for (Integer var8 : this.seen) {
         if (!var2.contains(var8)) {
            this.tracker.forget(var8);
         }
      }

      this.seen.clear();
      this.seen.addAll(var2);
      bdc var7 = var1.u() == null ? null : var1.u().a(var1.h.aK());
      if (var7 != null && var7.c() >= 0) {
         double var9 = Math.min(1000.0, var7.c());
         this.latencyMillis = this.latencyMillis == 0.0 ? var9 : this.latencyMillis * 0.85 + var9 * 0.15;
      }
   }

   private wn pickTarget(ave var1, wn var2) {
      double var3 = this.fov.getInt(16) >= 360 ? 180.0 : this.fov.getInt(16) / 2.0;
      boolean var5 = var2 != null && this.valid(var1, var2, var3);
      double var6 = var5 ? crosshairAngle(var1, var2) : Double.MAX_VALUE;
      wn var8 = null;
      double var9 = var3;

      for (wn var12 : var1.f.j) {
         if (this.valid(var1, var12, var3)) {
            double var13 = crosshairAngle(var1, var12);
            if (var13 < var9) {
               var9 = var13;
               var8 = var12;
            }
         }
      }

      return var5 && var8 != var2 && !(var9 + 1.25 < var6) ? var2 : var8;
   }

   private boolean valid(ave var1, wn var2, double var3) {
      if (var2 == null || var2 == var1.h || var2.I || var2.ax != 0 || var2.bn() <= 0.0F || var1.f.a(var2.F()) != var2) {
         return false;
      }

      if (Bots.isBot(var1, var2)) {
         return false;
      }

      if (this.ignoreTeammates.getBoolean() && Teams.isTeammate(var1, var2)) {
         return false;
      }

      double var5 = this.range.getInt(80);
      return var1.h.h(var2) <= var5 * var5 && var1.h.t(var2) && crosshairAngle(var1, var2) <= var3;
   }

   private static double crosshairAngle(ave var0, wn var1) {
      double var2 = var1.s - var0.h.s;
      double var4 = var1.u - var0.h.u;
      double var6 = var1.t + var1.aS() * 0.8 - (var0.h.t + var0.h.aS());
      float var8 = (float)Math.toDegrees(Math.atan2(var4, var2)) - 90.0F;
      float var9 = (float)(-Math.toDegrees(Math.atan2(var6, Math.sqrt(var2 * var2 + var4 * var4))));
      return AngleUtils.between(var0.h.y, var0.h.z, var8, var9);
   }

   private Recovered_3.Solution solve(ave var1, bew var2, wn var3, double var4) {
      double var6 = this.lead();
      double var8 = this.minimumConfidence.getInt(40) / 100.0;
      double var10 = -1.0;
      double var12 = 0.0;
      double[] var14 = null;
      double var15 = -1.0;

      for (double var17 = 0.5; var17 <= 70.0; var17 += 0.5) {
         double[] var19 = this.launchFor(var1, var2, var3, var6, var17);
         if (var19 != null) {
            double var20 = var19[3] - var4;
            if (var10 >= 0.0 && (var20 == 0.0 || var20 < 0.0 != var12 < 0.0)) {
               double var22 = var10;
               double var24 = var17;
               double var26 = var12;

               for (int var28 = 0; var28 < 12; var28++) {
                  double var29 = (var22 + var24) * 0.5;
                  double[] var31 = this.launchFor(var1, var2, var3, var6, var29);
                  if (var31 == null) {
                     break;
                  }

                  double var32 = var31[3] - var4;
                  if (var32 < 0.0 == var26 < 0.0) {
                     var22 = var29;
                     var26 = var32;
                  } else {
                     var24 = var29;
                  }
               }

               var15 = (var22 + var24) * 0.5;
               var14 = this.launchFor(var1, var2, var3, var6, var15);
               break;
            }

            var10 = var17;
            var12 = var20;
         }
      }

      if (var14 == null) {
         return null;
      }

      q.Prediction var34 = this.tracker.predict(var3, var1.f, var6 + var15);
      double var18 = Math.sqrt(var14[0] * var14[0] + var14[2] * var14[2]);
      float var35 = (float)Math.toDegrees(Math.atan2(var14[2], var14[0])) - 90.0F;
      float var21 = (float)(-Math.toDegrees(Math.atan2(var14[1], var18)));
      int var36 = (int)Math.ceil(var15);
      boolean var23 = this.traceHits(var1, var2, var3, var35, var21, var6, var36, var4);
      return new Recovered_3.Solution(var35, var21, var36, var34, var23, var34 != null && var34.confidence >= var8);
   }

   private double[] launchFor(ave var1, bew var2, wn var3, double var4, double var6) {
      q.Prediction var8 = this.tracker.predict(var3, var1.f, var4 + var6);
      if (var8 == null) {
         return null;
      }

      double var9 = aimHeight(var1, var3, var8);
      double[] var11 = origin(var2);
      double var12 = Math.atan2(var8.z - var11[2], var8.x - var11[0]) - (Math.PI / 2);
      double var14 = var11[0] - Math.cos(var12) * 0.16;
      double var16 = var11[1] + var2.aS() - 0.10000000149;
      double var18 = var11[2] - Math.sin(var12) * 0.16;
      double var20 = 0.99;
      double var22 = (1.0 - Math.pow(var20, var6)) / (1.0 - var20);
      double var24 = 0.05 / (1.0 - var20) * (var6 - var22);
      double var26 = (var8.x - var14) / var22;
      double var28 = (var9 - var16 + var24) / var22;
      double var30 = (var8.z - var18) / var22;
      return new double[]{var26, var28, var30, Math.sqrt(var26 * var26 + var28 * var28 + var30 * var30)};
   }

   private static double aimHeight(ave var0, wn var1, q.Prediction var2) {
      double var3 = var2.y + var1.K * 0.58;
      if (!var2.airborne) {
         return var3;
      }

      double var5 = var1.J * 0.5;
      aug var7 = new aug(var2.x - var5, var2.y - 2.0, var2.z - var5, var2.x + var5, var2.y + 0.01, var2.z + var5);
      double var8 = Double.NaN;

      for (aug var11 : var0.f.a(var1, var7)) {
         if (var11.e <= var2.y + 0.01 && (Double.isNaN(var8) || var11.e > var8)) {
            var8 = var11.e;
         }
      }

      double var12 = Double.isNaN(var8) ? Double.MAX_VALUE : var2.y - var8;
      return var12 > var1.K - 0.4 ? var3 : var2.y + (var1.K - Math.max(0.0, var12)) * 0.5;
   }

   private static double[] origin(bew var0) {
      double[] var1 = Recovered_2g.serverPosition();
      return var1 != null ? var1 : new double[]{var0.s, var0.t, var0.u};
   }

   private boolean traceHits(ave var1, bew var2, wn var3, float var4, float var5, double var6, int var8, double var9) {
      double var11 = Math.toRadians(var4);
      double var13 = Math.toRadians(var5);
      double[] var15 = origin(var2);
      double var16 = var15[0] - Math.cos(var11) * 0.16;
      double var18 = var15[1] + var2.aS() - 0.10000000149;
      double var20 = var15[2] - Math.sin(var11) * 0.16;
      double var22 = -Math.sin(var11) * Math.cos(var13) * var9;
      double var24 = -Math.sin(var13) * var9;
      double var26 = Math.cos(var11) * Math.cos(var13) * var9;
      double var28 = var3.J * 0.5;

      for (int var30 = 1; var30 <= var8 + 2; var30++) {
         aui var31 = new aui(var16, var18, var20);
         aui var32 = new aui(var16 + var22, var18 + var24, var20 + var26);
         auh var33 = var1.f.a(var31, var32, false, true, false);
         q.Prediction var34 = this.tracker.predict(var3, var1.f, var6 + var30 - 1.0);
         q.Prediction var35 = this.tracker.predict(var3, var1.f, var6 + var30);
         if (var34 == null || var35 == null) {
            return false;
         }

         aug var36 = new aug(
               Math.min(var34.x, var35.x) - var28,
               Math.min(var34.y, var35.y),
               Math.min(var34.z, var35.z) - var28,
               Math.max(var34.x, var35.x) + var28,
               Math.max(var34.y, var35.y) + var3.K,
               Math.max(var34.z, var35.z) + var28
            )
            .b(0.3, 0.3, 0.3);
         if (var36.a(var31)) {
            return true;
         }

         auh var37 = var36.a(var31, var32);
         double var38 = var33 == null ? Double.MAX_VALUE : var31.g(var33.c);
         if (var37 != null && var31.g(var37.c) <= var38) {
            return true;
         }

         if (var33 != null) {
            return false;
         }

         var16 += var22;
         var18 += var24;
         var20 += var26;
         var22 *= 0.99;
         var24 = var24 * 0.99 - 0.05;
         var26 *= 0.99;
      }

      return false;
   }

   private static boolean reachable(Recovered_3.Solution var0, wn var1) {
      q.Prediction var2 = var0.prediction;
      if (var2 == null) {
         return false;
      }

      if (var2.airborne) {
         return true;
      }

      double var3 = var2.y - var1.bX / 32.0;
      pf var5 = var1.b(pe.j);
      double var6 = 1.5 + (var5 == null ? 0.0 : (var5.c() + 1) * 0.75);
      return var3 >= -1.5 && var3 <= var6;
   }

   private static boolean drawingBow(ave var0) {
      zx var1 = var0.h.bA();
      return Mouse.isButtonDown(1) && var1 != null && var1.b() instanceof yt;
   }

   static double arrowSpeed(int var0) {
      double var1 = var0 / 20.0;
      double var3 = Math.min(1.0, (var1 * var1 + var1 * 2.0) / 3.0);
      return var3 < 0.1 ? 0.0 : var3 * 3.0;
   }

   private void easeToward(bew var1, float var2, float var3) {
      if (!this.easing || !RotationManager.get().sentBy(this)) {
         this.easedYaw = RotationManager.get().getSentYaw();
         this.easedPitch = RotationManager.get().getSentPitch();
         this.easing = true;
      }

      float var4 = this.turnRate;
      this.easedYaw = this.easedYaw + step(ns.g(var2 - this.easedYaw), 40.0F * var4 / 0.45F, var4);
      this.easedPitch = ns.a(this.easedPitch + step(var3 - this.easedPitch, 15.0F * var4 / 0.45F, var4), -90.0F, 90.0F);
      RotationManager.get().aim(this, 50, this.easedYaw, this.easedPitch, true);
   }

   private void holdEased() {
      if (this.easing) {
         if (!RotationManager.get().sentBy(this)) {
            this.easedYaw = RotationManager.get().getSentYaw();
            this.easedPitch = RotationManager.get().getSentPitch();
         }

         RotationManager.get().aim(this, 50, this.easedYaw, this.easedPitch, true);
      }
   }

   private void easeBack(bew var1) {
      if (this.easing) {
         if (RotationManager.get().takenOver(this)) {
            this.easing = false;
         } else {
            this.easedYaw = RotationManager.get().getSentYaw();
            this.easedPitch = RotationManager.get().getSentPitch();
            float var2 = var1.y - this.easedYaw;
            float var3 = var1.z - this.easedPitch;
            if (Math.abs(var2) < 1.0F && Math.abs(var3) < 1.0F) {
               this.easing = false;
            } else {
               this.easedYaw = this.easedYaw + step(var2, 40.0F);
               this.easedPitch = ns.a(this.easedPitch + step(var3, 15.0F), -90.0F, 90.0F);
               RotationManager.get().aim(this, 10, this.easedYaw, this.easedPitch, true);
            }
         }
      }
   }

   private static float step(float var0, float var1) {
      return step(var0, var1, 0.45F);
   }

   private static float step(float var0, float var1, float var2) {
      return Math.abs(var0) <= 0.08F ? var0 : ns.a(var0 * var2, -var1, var1);
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      ave var2 = ave.A();
      if (this.enabled.getBoolean()
         && this.visualise.getBoolean()
         && this.target != null
         && this.solution != null
         && this.solution.prediction != null
         && var2.f != null) {
         q.Prediction var3 = this.solution.prediction;
         double var4 = this.target.J * 0.5;
         double var6 = var2.af().h;
         double var8 = var2.af().i;
         double var10 = var2.af().j;
         aug var12 = new aug(
            var3.x - var4 - var6, var3.y - var8, var3.z - var4 - var10, var3.x + var4 - var6, var3.y + this.target.K - var8, var3.z + var4 - var10
         );
         aug var13 = new aug(
            var3.x - 0.14 - var6,
            var3.y + this.target.K * 0.58 - 0.14 - var8,
            var3.z - 0.14 - var10,
            var3.x + 0.14 - var6,
            var3.y + this.target.K * 0.58 + 0.14 - var8,
            var3.z + 0.14 - var10
         );
         bfl.E();
         bfl.x();
         GL11.glDisable(3553);
         bfl.f();
         bfl.i();
         bfl.a(false);
         bfl.l();
         bfl.a(770, 771, 1, 0);
         GL11.glLineWidth(2.0F);

         try {
            float var14 = 1.0F;
            float var15 = 0.85F;
            float var16 = 0.25F;
            brackets(var12, var14, var15, var16);
            cross(var13, var14, var15, var16);
         } finally {
            GL11.glLineWidth(1.0F);
            bfl.a(true);
            bfl.j();
            bfl.w();
            bfl.k();
            bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
            bfl.F();
         }
      }
   }

   private static void brackets(aug var0, float var1, float var2, float var3) {
      bfx var4 = bfx.a();
      bfd var5 = var4.c();
      double[] var6 = new double[]{var0.a, var0.d};
      double[] var7 = new double[]{var0.b, var0.e};
      double[] var8 = new double[]{var0.c, var0.f};
      double var9 = 0.2;
      var5.a(1, bms.f);

      for (int var11 = 0; var11 < 2; var11++) {
         for (int var12 = 0; var12 < 2; var12++) {
            for (int var13 = 0; var13 < 2; var13++) {
               double var14 = var6[var11];
               double var16 = var7[var12];
               double var18 = var8[var13];
               double var20 = var11 == 0 ? var9 : -var9;
               double var22 = var12 == 0 ? var9 : -var9;
               double var24 = var13 == 0 ? var9 : -var9;
               var5.b(var14, var16, var18).a(var1, var2, var3, 1.0F).d();
               var5.b(var14 + var20, var16, var18).a(var1, var2, var3, 1.0F).d();
               var5.b(var14, var16, var18).a(var1, var2, var3, 1.0F).d();
               var5.b(var14, var16 + var22, var18).a(var1, var2, var3, 1.0F).d();
               var5.b(var14, var16, var18).a(var1, var2, var3, 1.0F).d();
               var5.b(var14, var16, var18 + var24).a(var1, var2, var3, 1.0F).d();
            }
         }
      }

      var4.b();
   }

   private static void cross(aug var0, float var1, float var2, float var3) {
      bfx var4 = bfx.a();
      bfd var5 = var4.c();
      double var6 = (var0.a + var0.d) / 2.0;
      double var8 = (var0.b + var0.e) / 2.0;
      double var10 = (var0.c + var0.f) / 2.0;
      double var12 = (var0.d - var0.a) / 2.0;
      var5.a(1, bms.f);
      var5.b(var6 - var12, var8, var10).a(var1, var2, var3, 1.0F).d();
      var5.b(var6 + var12, var8, var10).a(var1, var2, var3, 1.0F).d();
      var5.b(var6, var8 - var12, var10).a(var1, var2, var3, 1.0F).d();
      var5.b(var6, var8 + var12, var10).a(var1, var2, var3, 1.0F).d();
      var5.b(var6, var8, var10 - var12).a(var1, var2, var3, 1.0F).d();
      var5.b(var6, var8, var10 + var12).a(var1, var2, var3, 1.0F).d();
      var4.b();
   }

   private static final class ArrowCheck {
      final wn target;
      final long until;
      wq arrow;
      double closest = Double.MAX_VALUE;
      double along;
      double side;
      double up;
      double speed;
      Recovered_3.Shot shot;

      ArrowCheck(wn var1, long var2) {
         this.target = var1;
         this.until = var2;
      }
   }

   private static final class Shot {
      final double confidence;
      final double distance;
      final int flight;
      final String target;
      int draw;
      long at;
      long expires;
      String waited = S.d("Vog=", 600123613);
      boolean hit;
      boolean checked;
      double closest = -1.0;
      double along;
      double side;
      double up;

      Shot(double var1, double var3, int var5, String var6) {
         this.confidence = var1;
         this.distance = var3;
         this.flight = var5;
         this.target = var6;
      }
   }

   private static final class Solution {
      final float yaw;
      final float pitch;
      final int ticks;
      final q.Prediction prediction;
      final boolean hit;
      final boolean sure;

      Solution(float var1, float var2, int var3, q.Prediction var4, boolean var5, boolean var6) {
         this.yaw = var1;
         this.pitch = var2;
         this.ticks = var3;
         this.prediction = var4;
         this.hit = var5;
         this.sure = var6;
      }
   }
}
