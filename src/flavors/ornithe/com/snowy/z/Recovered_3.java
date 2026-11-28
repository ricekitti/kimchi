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
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_24654288;
import net.minecraft.unmapped.C_26934808;
import net.minecraft.unmapped.C_27971442;
import net.minecraft.unmapped.C_29057998;
import net.minecraft.unmapped.C_30281404;
import net.minecraft.unmapped.C_35876374;
import net.minecraft.unmapped.C_37925375;
import net.minecraft.unmapped.C_40996800;
import net.minecraft.unmapped.C_42232651;
import net.minecraft.unmapped.C_45510667;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_76154632;
import net.minecraft.unmapped.C_82690114;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_90362304;
import net.minecraft.unmapped.C_93396801;
import net.minecraft.unmapped.C_94584382;
import net.minecraft.unmapped.C_96603444;
import net.minecraft.unmapped.C_97147141;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

public final class Recovered_3 {
   public static final String CAT = S.d("vF6sraJN5G/zH8zx", 174602804);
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
   private final p tracker = new p();
   private final Set<Integer> seen = new HashSet<>();
   private C_40996800 target;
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
         S.d("iSNxQWvEYKEk+Zza", 981046907),
         S.d("SC/BbFIQgKypvuSA5h4=", 1465013384),
         false,
         S.d(
            "dT5Y7riovsL1HJx+/aPlyS7IY++xWGzftSwpjaXPRRfD+BkXRw592uQjArommHioBT/xI9WUh6SIJtoUi3l8ZOkGk6iIIQptI7EL0Ifyozz0q+33Q1sW43B0X1AOeALGhKThUw==",
            976508179
         )
      );
      this.fov = var1.get(
         S.d("9P4ieFC9iF6iVGCL", 1177328782),
         S.d("095gAPDV", -1520375225),
         16,
         S.d(
            "UGbhwk08rWlKhrBvdyCmu8pUZ90znZTP1OjJBjVJb1SU7TkzkyXMlxgtvrmkr80XtuSPVClUC0iyx/uRjHGUn7AGpK5p4J+hYEgAFve4agOPvH+9GlWXR+W16H9BRHM/sZO1Ee+23PJzRspja/YwxIh4rqQL+CyI3e60H82g70M058/RzzAZ/foPL3O4HB6YEe1sirVf534u1dHIcIPyb4a1MlyEdlPNHQ7xe4fk",
            1643841422
         ),
         0,
         360
      );
      this.range = var1.get(
         S.d("6qnIJjp5Px3EIGAd", -2093354563),
         S.d("8NTmeZm1+va1ZQ==", 433530334),
         80,
         S.d("RT+tXUueuAO9/KG+20UA6XLZZtot5O0VkShXGsTInl+8qHlEbU+l30+X2UfiLPP1rybTPUDTP5yXZQ==", 1082438285),
         8,
         160
      );
      var1.getCategory(S.d("PQ/2l6kA4Z8edKPU", -795557749)).remove(S.d("KnkszlIOJ/Uv1TBNC8qecZTKIyI=", -1681215663));
      this.adaptiveDraw = var1.get(
         S.d("hhpwvZ+NMFqo1LQ0", 1639155356),
         S.d("BTGSui9nkPr0qWONUiCqqJzAwARTlnD4g20=", 867331488),
         true,
         S.d("ArcPfD6LndIIA4mfU6ZwKfWpO7BXrfnEv1Zg+uqd8zqY8tec7HS5sd4OaYYROBTaSuoURGZMs7yZT0ha+x3FBGQMZqmjnHrQYWu7akJ/LSAqXUlrIuiYw4xy+ujjLTrh", -600856572)
      );
      this.minimumConfidence = var1.get(
         S.d("GsYcnJdOq60vU0Zq", 1739592089),
         S.d("L/r/YrJyrCo70tvlC5aU5Lyp2Lp0yJKJKKPVljQZZinloU5/", 1928004055),
         40,
         S.d("EYFMZzw8YC9Xt6Io4ypG0KlQtjU0xtBfEQEh0kmdESs34pcsZE+i2ZjEMeUKYRtl60BP+JligVosdxLPJOsggB36", -412836244),
         20,
         95
      );
      this.ignoreTeammates = var1.get(
         S.d("2+StXePp7REY1hJX", -1187627389),
         S.d("LYp8BgfoiGh4UOckKev4NMejHuFXnNhjG1wNBYYYHfg=", -1418683656),
         true,
         S.d("k0DyvKTu0CCkG1ZnSPc91zIS0fzVeKJ8Pf5AkiIsiee17hWz5kE96i+T", 1574780436)
      );
      this.requireLeftClick = var1.get(
         S.d("DnuENTYhTHUEAtI9", 1893995009),
         S.d("E2bFlCWuwj4uoEpiNy3MyEXpDSNRs0lbBx4iDZOTIfstFaq5", 331124175),
         false,
         S.d("Y02btmK+xzmNnxIarXBweHahYQJDKskV0pK1CLBRjCUuwL+V+7ENo7dyH6b9FeVI9JAmlWyQUSjJ/WS0ShQ=", -1809025142)
      );
      this.visualise = var1.get(
         S.d("bvA9GrULSNGNWtte", 101153703),
         S.d("OnSvdxZf89rPin0rx2Rybq9P", 1744402770),
         false,
         S.d("fibAp6wm9zC9+63xNaFU2O4YPuyEq+K+XdawW/55HUGaTOREON5PDfDj0IaoWoXIRkDElty2AJE42APpdYmml2KZKOWRZt5zBFI2IyP89lY069v4svk=", 1425324380)
      );
      var1.getCategory(S.d("+A02KFz5nJDNIQa+", -956877175)).remove(S.d("LRjpyjRLdGss0B5bkVOa+0FsDJX/xA==", -403153852));
      var1.getCategory(S.d("1+B4xoEJ8Hcq9mZT", -1988601031)).remove(S.d("WYv3UY+x4VIf6UOIhZyGggpp31v9NeNe", 1098359300));
      this.turnSpeed = var1.get(
         S.d("Ykvo3Zj3/et2Ha7N", 180958706),
         S.d("+WWVK92vblYbDVMNhTNQJmm05/U=", -822079531),
         45,
         S.d("IEP/tZ9fY4KeXMUf8ORPcMfijNzHCbJFAopxzPPhSzxdWz5vhzbMiXB6nX8VUtqw", -2030525763),
         20,
         100
      );
      var1.getCategory(S.d("OTFXkdikTMGijHo7", 1070043383)).remove(S.d("ohG08sKUHCinYg==", -458644376));
      var1.getCategory(S.d("PlZftT2Z9OLra2tY", -2030699891)).remove(S.d("DXIMJUp99THpltk2FA11h8zH", -1113305705));
      this.debug = Property.alwaysOff(S.d("sy14qFVnu0Y+hQ==", 1381899760));
      this.logShots = Property.alwaysOff(S.d("kdc1LAcitmHXIFX1i4a3TlE7", -597934761));
      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(C_03562565<?> var1) {
            if (var1 instanceof C_27971442) {
               final C_27971442 var2 = (C_27971442)var1;
               Minecraft.m_20213497().m_78135006(new Runnable() {
                  @Override
                  public void run() {
                     Recovered_3.this.tracker.knocked(var2.m_74342766(), var2.m_07745354() / 8000.0, var2.m_20197962() / 8000.0, var2.m_21923455() / 8000.0);
                  }
               });
            } else if (var1 instanceof C_35876374 && ((C_35876374)var1).m_03269312() == 6) {
               Minecraft.m_20213497().m_78135006(new Runnable() {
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
      double var2 = Math.abs(C_45510667.m_83449261(var1.yaw - this.easedYaw)) + Math.abs(var1.pitch - this.easedPitch);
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
      String var1 = S.d("BmQ=", -630577092);
      int var2 = 0;

      for (Entry var4 : this.waits.entrySet()) {
         if ((Integer)var4.getValue() > var2) {
            var2 = (Integer)var4.getValue();
            var1 = (String)var4.getKey();
         }
      }

      return var2 == 0 ? S.d("TeA=", 139656946) : var1 + S.d("sDfCaQ==", -1745501015) + var2;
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
      File var1 = new File(
         new File(Minecraft.m_20213497().f_25803373, S.d("EIOCfwenVSNU9A==", -1762909349)),
         S.d("aEyStr0isiqg6bfFEETyc5IzjcWwMSBB9YyOxwF9cn+hkwiPcO4=", -1406525212)
      );
      boolean var2 = !var1.exists();
      var1.getParentFile().mkdirs();

      try (FileWriter var3 = new FileWriter(var1, true)) {
         if (var2) {
            var3.write(
               S.d(
                  "WBF9/3RsUb4UpBhfI9C5mbB0PefAAn23gMSZXcTQDOoipCqkRUq3X78txJ4UiKLJds00nSHELit+dhO2TFoaAijJ2AsNXDtfvEaahGxcBdNaOkj+5mYyThaeaMZt4bHFMiceoeXLK8gW1LUG2m0QDyasyM6y6R4Ep+L+t4FeUZ9NDL7Rj0cslhuZTMNkjtyMt7M1l8Nzzbb+VSfJGqBiKrMP54ToQTOVKizMipXAUDfRmGvbLz2sq7NJ",
                  1149598323
               )
            );
         }

         var3.write(
            String.format(
               Locale.ROOT,
               S.d(
                  "ZjczHzREEXlD+ldbyybn4Y8hvil3JkYM2Pag2OLPl7gZ5DmSVOVYoS2gsErXFwj+UPYbTQLd82gEastew9cLCw1hKtieXGZeMxykrHkc8qw0hMtocRQC9qld7tpTEHdq1DE=",
                  -1160585839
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
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.f_28396371) {
         C_57778754 var3 = var2.f_28396371;
         if (this.enabled.getBoolean() && var3 != null && var2.f_26407825 != null && !var3.f_42219270) {
            if (this.releasePending) {
               this.releasePending = false;
               if (!RotationManager.get().sentBy(this)) {
                  this.hitStreak = 0;
               } else if (drawingBow(var2) && var3.m_14571956() && arrowSpeed(var3.m_42839784()) > 0.0 && this.target != null) {
                  int var4 = var3.m_42839784();
                  var2.f_17639899.m_19215196(var3);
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
            boolean var29 = var2.f_70816363 == null
               && var2.f_92501186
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
               C_40996800 var5 = this.target;
               this.target = this.pickTarget(var2, this.target);
               if (this.target != var5) {
                  this.solution = null;
                  this.hitStreak = 0;
               }

               if (this.target == null) {
                  this.easeBack(var3);
               } else {
                  int var6 = var3.m_14571956() ? var3.m_42839784() : 0;
                  int var7 = var6 + 1;
                  boolean var8 = this.adaptiveDraw.getBoolean();
                  double var9 = var8 ? arrowSpeed(var7) : 3.0;
                  this.solution = var9 > 0.0 ? this.solve(var2, var3, this.target, var9) : null;
                  if (this.solution != null && this.solution.hit) {
                     this.hitStreak++;
                  } else {
                     this.hitStreak = 0;
                  }

                  double var11 = var3.m_22973163(this.target);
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
                           S.d("6i6ZS9PhIDx0W1iZgw+XIghkuo5vnFS1z9uQGJhY0cr0+Slyq6LOD/X2ZmDDB5uGDAuXSw==", 639597795),
                           this.solution.prediction.confidence * 100.0,
                           var26 * 100.0
                        );
                     } else if (!var19) {
                        var18 = S.d("9V27DPrX6zAAGh8O5iJkGC27", 1231417997)
                           + var6
                           + S.d("CdbjWZY7NsiTmiRmLr6lGveI6kU=", 2054114168)
                           + this.solution.ticks
                           + S.d("sefE8w==", -740889157);
                     } else if (!var22) {
                        var18 = S.d("oRMl2WWxMvaM66PboovFrjIudEV5NJaczpkYu9/8nnRfkNygZMtvvwfBQJDrK6elv4vy62PmJYiUA+nbfX1ZNBiJOTUhig6iTOIIJIfp4rQ=", 1584772881);
                     } else if (this.hitStreak < (!var13 && !var25 ? 2 : 1)) {
                        var18 = S.d("hHVq5KsYGbZmowkjgq3BdfKZFnMd4MLXl3TCkkkTI3CHzlB7uTsKROKQsRwynvPFg3NnEhKGhW0BcKRC", -650410923);
                     } else {
                        this.releasePending = true;
                        this.pendingShot = new Recovered_3.Shot(
                           this.solution.prediction.confidence,
                           var11,
                           this.solution.ticks,
                           this.target.f_47825615 ? S.d("UYKc/E5e9p4YDLV8", 1985813667) : S.d("jXmIi+Ca", -748387816)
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
                              ? S.d("bRpBayTrFID0hv9Q2AK/GzFx/9gDzUfqglptNa57i879Vv4mODnHqsEI+lwBtA==", 1661768420)
                              : S.d("pjiTigQ8upakG3AnEBQpRe5HPGgnvQmMjymCnsxyuebd++DC8nI=", 205227722)
                        )
                        : (
                           !this.solution.hit
                              ? S.d("pfhju3UoShWzB1ZSjw9n/HauJqC4TUX4Fvz/KOQ0EcWUV1vQA5yiOsVHurp3Lc1rcRg=", 1504347033)
                              : S.d("GV8Yq5eWyLxKepAkOCxLbcsoG6e7qm+Qgk3CQ3SzK91eAbkf2UUWvKwa", -540472856)
                        );
                  }

                  if (var18 != null) {
                     String var30 = var18.replaceAll(S.d("Yyf1lnowPDomw2KVI28=", -303669095), S.d("xXs=", 1943836027));
                     Integer var31 = this.waits.get(var30);
                     this.waits.put(var30, var31 == null ? 1 : var31 + 1);
                  }

                  if (var18 != null && this.debug.getBoolean() && var3.f_41909716 - this.lastDebugTick >= 10) {
                     this.lastDebugTick = var3.f_41909716;
                     Conditions.message(
                        S.d("oJzFVPbb5fGAyEyc", -1822276346),
                        String.format(
                           S.d("XpR2telnovcAAf4x11+Bux50a4zKfc9HKQNOKixJWPZN7pnj1e0lXxvGBKy8Nivx", 1514497133), var18, this.target.m_98997855(), var11
                        )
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

   private void followArrow(Minecraft var1) {
      Recovered_3.ArrowCheck var2 = this.arrowCheck;
      if (var2 != null) {
         if (var2.arrow == null) {
            for (C_42232651 var4 : var1.f_26407825.f_97717459) {
               if (var4 instanceof C_29057998 && ((C_29057998)var4).f_51018179 == var1.f_28396371 && var4.f_41909716 <= 3) {
                  var2.arrow = (C_29057998)var4;
                  break;
               }
            }
         }

         C_29057998 var23 = var2.arrow;
         boolean var24 = System.currentTimeMillis() > var2.until
            || var2.target.f_42219270
            || var23 != null
               && (
                  var23.f_42219270
                     || var23.f_41909716 > 2
                        && var23.f_78826675 == var23.f_59999765
                        && var23.f_31030949 == var23.f_90348373
                        && var23.f_97691941 == var23.f_88346412
               );
         if (var23 != null && !var23.f_42219270) {
            double var5 = var2.target.f_16319839 / 32.0;
            double var7 = var2.target.f_79826809 / 32.0;
            double var9 = var23.f_78826675 - var5;
            double var11 = var23.f_97691941 - var7;
            double var13 = var23.f_31030949 - (var2.target.f_59722398 / 32.0 + var2.target.f_80245663 * 0.5);
            double var15 = Math.sqrt(var9 * var9 + var11 * var11 + var13 * var13);
            if (var15 < var2.closest) {
               double var17 = var2.target.f_78826675 - var2.target.f_59999765;
               double var19 = var2.target.f_97691941 - var2.target.f_88346412;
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
                  S.d("cBr3CSoplMvVVnZM", -573698739),
                  String.format(
                     S.d("Y53I01dLEvlo/xAYH55VFV7ZYFAe8RlxSY4HSwTmj5qjFka0cybRWd4OvKjGzCYRuDy0+vRvbwQUOp0wyYS+CSqqXEx6XILtfq1v9QvS/8s=", -1677304372),
                     Math.abs(var2.along),
                     var2.along < 0.0 ? S.d("XBOA5rpiJuFpNgdZ", 1758483684) : S.d("0e1IvNlFZizwIA==", 1747260898),
                     Math.abs(var2.side),
                     var2.side < 0.0 ? S.d("P8SZbi1E4pU=", -675551513) : S.d("iaKEo+jfgvA+Ow==", -1725440246),
                     Math.abs(var2.up),
                     var2.up < 0.0 ? S.d("+1BHHvTnACZZwA==", -587393283) : S.d("r1wYdXnZd1PTJw==", 803166122)
                  )
               );
            }
         }
      }
   }

   private void trackPlayers(Minecraft var1) {
      this.followArrow(var1);
      HashSet var2 = new HashSet();

      for (C_40996800 var4 : var1.f_26407825.f_51003174) {
         if (var4 != var1.f_28396371 && !var4.f_42219270 && !(var4.m_09697920() <= 0.0F)) {
            var2.add(var4.m_27036738());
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
      C_97147141 var7 = var1.m_55181026() == null ? null : var1.m_55181026().m_00890679(var1.f_28396371.m_90846921());
      if (var7 != null && var7.m_77971615() >= 0) {
         double var9 = Math.min(1000.0, var7.m_77971615());
         this.latencyMillis = this.latencyMillis == 0.0 ? var9 : this.latencyMillis * 0.85 + var9 * 0.15;
      }
   }

   private C_40996800 pickTarget(Minecraft var1, C_40996800 var2) {
      double var3 = this.fov.getInt(16) >= 360 ? 180.0 : this.fov.getInt(16) / 2.0;
      boolean var5 = var2 != null && this.valid(var1, var2, var3);
      double var6 = var5 ? crosshairAngle(var1, var2) : Double.MAX_VALUE;
      C_40996800 var8 = null;
      double var9 = var3;

      for (C_40996800 var12 : var1.f_26407825.f_51003174) {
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

   private boolean valid(Minecraft var1, C_40996800 var2, double var3) {
      if (var2 == null
         || var2 == var1.f_28396371
         || var2.f_42219270
         || var2.f_74213954 != 0
         || var2.m_09697920() <= 0.0F
         || var1.f_26407825.m_99124674(var2.m_27036738()) != var2) {
         return false;
      }

      if (Bots.isBot(var1, var2)) {
         return false;
      }

      if (this.ignoreTeammates.getBoolean() && Teams.isTeammate(var1, var2)) {
         return false;
      }

      double var5 = this.range.getInt(80);
      return var1.f_28396371.m_10588239(var2) <= var5 * var5 && var1.f_28396371.m_52308176(var2) && crosshairAngle(var1, var2) <= var3;
   }

   private static double crosshairAngle(Minecraft var0, C_40996800 var1) {
      double var2 = var1.f_78826675 - var0.f_28396371.f_78826675;
      double var4 = var1.f_97691941 - var0.f_28396371.f_97691941;
      double var6 = var1.f_31030949 + var1.m_75246573() * 0.8 - (var0.f_28396371.f_31030949 + var0.f_28396371.m_75246573());
      float var8 = (float)Math.toDegrees(Math.atan2(var4, var2)) - 90.0F;
      float var9 = (float)(-Math.toDegrees(Math.atan2(var6, Math.sqrt(var2 * var2 + var4 * var4))));
      return AngleUtils.between(var0.f_28396371.f_80130373, var0.f_28396371.f_03549461, var8, var9);
   }

   private Recovered_3.Solution solve(Minecraft var1, C_57778754 var2, C_40996800 var3, double var4) {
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

      p.Prediction var34 = this.tracker.predict(var3, var1.f_26407825, var6 + var15);
      double var18 = Math.sqrt(var14[0] * var14[0] + var14[2] * var14[2]);
      float var35 = (float)Math.toDegrees(Math.atan2(var14[2], var14[0])) - 90.0F;
      float var21 = (float)(-Math.toDegrees(Math.atan2(var14[1], var18)));
      int var36 = (int)Math.ceil(var15);
      boolean var23 = this.traceHits(var1, var2, var3, var35, var21, var6, var36, var4);
      return new Recovered_3.Solution(var35, var21, var36, var34, var23, var34 != null && var34.confidence >= var8);
   }

   private double[] launchFor(Minecraft var1, C_57778754 var2, C_40996800 var3, double var4, double var6) {
      p.Prediction var8 = this.tracker.predict(var3, var1.f_26407825, var4 + var6);
      if (var8 == null) {
         return null;
      }

      double var9 = aimHeight(var1, var3, var8);
      double[] var11 = origin(var2);
      double var12 = Math.atan2(var8.z - var11[2], var8.x - var11[0]) - (Math.PI / 2);
      double var14 = var11[0] - Math.cos(var12) * 0.16;
      double var16 = var11[1] + var2.m_75246573() - 0.10000000149;
      double var18 = var11[2] - Math.sin(var12) * 0.16;
      double var20 = 0.99;
      double var22 = (1.0 - Math.pow(var20, var6)) / (1.0 - var20);
      double var24 = 0.05 / (1.0 - var20) * (var6 - var22);
      double var26 = (var8.x - var14) / var22;
      double var28 = (var9 - var16 + var24) / var22;
      double var30 = (var8.z - var18) / var22;
      return new double[]{var26, var28, var30, Math.sqrt(var26 * var26 + var28 * var28 + var30 * var30)};
   }

   private static double aimHeight(Minecraft var0, C_40996800 var1, p.Prediction var2) {
      double var3 = var2.y + var1.f_80245663 * 0.58;
      if (!var2.airborne) {
         return var3;
      }

      double var5 = var1.f_89295741 * 0.5;
      C_82690114 var7 = new C_82690114(var2.x - var5, var2.y - 2.0, var2.z - var5, var2.x + var5, var2.y + 0.01, var2.z + var5);
      double var8 = Double.NaN;

      for (C_82690114 var11 : var0.f_26407825.m_96987242(var1, var7)) {
         if (var11.f_98553650 <= var2.y + 0.01 && (Double.isNaN(var8) || var11.f_98553650 > var8)) {
            var8 = var11.f_98553650;
         }
      }

      double var12 = Double.isNaN(var8) ? Double.MAX_VALUE : var2.y - var8;
      return var12 > var1.f_80245663 - 0.4 ? var3 : var2.y + (var1.f_80245663 - Math.max(0.0, var12)) * 0.5;
   }

   private static double[] origin(C_57778754 var0) {
      double[] var1 = Recovered_2g.serverPosition();
      return var1 != null ? var1 : new double[]{var0.f_78826675, var0.f_31030949, var0.f_97691941};
   }

   private boolean traceHits(Minecraft var1, C_57778754 var2, C_40996800 var3, float var4, float var5, double var6, int var8, double var9) {
      double var11 = Math.toRadians(var4);
      double var13 = Math.toRadians(var5);
      double[] var15 = origin(var2);
      double var16 = var15[0] - Math.cos(var11) * 0.16;
      double var18 = var15[1] + var2.m_75246573() - 0.10000000149;
      double var20 = var15[2] - Math.sin(var11) * 0.16;
      double var22 = -Math.sin(var11) * Math.cos(var13) * var9;
      double var24 = -Math.sin(var13) * var9;
      double var26 = Math.cos(var11) * Math.cos(var13) * var9;
      double var28 = var3.f_89295741 * 0.5;

      for (int var30 = 1; var30 <= var8 + 2; var30++) {
         C_94584382 var31 = new C_94584382(var16, var18, var20);
         C_94584382 var32 = new C_94584382(var16 + var22, var18 + var24, var20 + var26);
         C_24654288 var33 = var1.f_26407825.m_39818017(var31, var32, false, true, false);
         p.Prediction var34 = this.tracker.predict(var3, var1.f_26407825, var6 + var30 - 1.0);
         p.Prediction var35 = this.tracker.predict(var3, var1.f_26407825, var6 + var30);
         if (var34 == null || var35 == null) {
            return false;
         }

         C_82690114 var36 = new C_82690114(
               Math.min(var34.x, var35.x) - var28,
               Math.min(var34.y, var35.y),
               Math.min(var34.z, var35.z) - var28,
               Math.max(var34.x, var35.x) + var28,
               Math.max(var34.y, var35.y) + var3.f_80245663,
               Math.max(var34.z, var35.z) + var28
            )
            .m_76425512(0.3, 0.3, 0.3);
         if (var36.m_95858943(var31)) {
            return true;
         }

         C_24654288 var37 = var36.m_06512568(var31, var32);
         double var38 = var33 == null ? Double.MAX_VALUE : var31.m_07468360(var33.f_94083482);
         if (var37 != null && var31.m_07468360(var37.f_94083482) <= var38) {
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

   private static boolean reachable(Recovered_3.Solution var0, C_40996800 var1) {
      p.Prediction var2 = var0.prediction;
      if (var2 == null) {
         return false;
      }

      if (var2.airborne) {
         return true;
      }

      double var3 = var2.y - var1.f_59722398 / 32.0;
      C_30281404 var5 = var1.m_71815087(C_26934808.f_92758341);
      double var6 = 1.5 + (var5 == null ? 0.0 : (var5.m_93377630() + 1) * 0.75);
      return var3 >= -1.5 && var3 <= var6;
   }

   private static boolean drawingBow(Minecraft var0) {
      C_88708284 var1 = var0.f_28396371.m_68650840();
      return Mouse.isButtonDown(1) && var1 != null && var1.m_23235460() instanceof C_76154632;
   }

   static double arrowSpeed(int var0) {
      double var1 = var0 / 20.0;
      double var3 = Math.min(1.0, (var1 * var1 + var1 * 2.0) / 3.0);
      return var3 < 0.1 ? 0.0 : var3 * 3.0;
   }

   private void easeToward(C_57778754 var1, float var2, float var3) {
      if (!this.easing || !RotationManager.get().sentBy(this)) {
         this.easedYaw = RotationManager.get().getSentYaw();
         this.easedPitch = RotationManager.get().getSentPitch();
         this.easing = true;
      }

      float var4 = this.turnRate;
      this.easedYaw = this.easedYaw + step(C_45510667.m_83449261(var2 - this.easedYaw), 40.0F * var4 / 0.45F, var4);
      this.easedPitch = C_45510667.m_08389758(this.easedPitch + step(var3 - this.easedPitch, 15.0F * var4 / 0.45F, var4), -90.0F, 90.0F);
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

   private void easeBack(C_57778754 var1) {
      if (this.easing) {
         if (RotationManager.get().takenOver(this)) {
            this.easing = false;
         } else {
            this.easedYaw = RotationManager.get().getSentYaw();
            this.easedPitch = RotationManager.get().getSentPitch();
            float var2 = var1.f_80130373 - this.easedYaw;
            float var3 = var1.f_03549461 - this.easedPitch;
            if (Math.abs(var2) < 1.0F && Math.abs(var3) < 1.0F) {
               this.easing = false;
            } else {
               this.easedYaw = this.easedYaw + step(var2, 40.0F);
               this.easedPitch = C_45510667.m_08389758(this.easedPitch + step(var3, 15.0F), -90.0F, 90.0F);
               RotationManager.get().aim(this, 10, this.easedYaw, this.easedPitch, true);
            }
         }
      }
   }

   private static float step(float var0, float var1) {
      return step(var0, var1, 0.45F);
   }

   private static float step(float var0, float var1, float var2) {
      return Math.abs(var0) <= 0.08F ? var0 : C_45510667.m_08389758(var0 * var2, -var1, var1);
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (this.enabled.getBoolean()
         && this.visualise.getBoolean()
         && this.target != null
         && this.solution != null
         && this.solution.prediction != null
         && var2.f_26407825 != null) {
         p.Prediction var3 = this.solution.prediction;
         double var4 = this.target.f_89295741 * 0.5;
         double var6 = var2.m_64046137().f_38088493;
         double var8 = var2.m_64046137().f_85335818;
         double var10 = var2.m_64046137().f_51446732;
         C_82690114 var12 = new C_82690114(
            var3.x - var4 - var6, var3.y - var8, var3.z - var4 - var10, var3.x + var4 - var6, var3.y + this.target.f_80245663 - var8, var3.z + var4 - var10
         );
         C_82690114 var13 = new C_82690114(
            var3.x - 0.14 - var6,
            var3.y + this.target.f_80245663 * 0.58 - 0.14 - var8,
            var3.z - 0.14 - var10,
            var3.x + 0.14 - var6,
            var3.y + this.target.f_80245663 * 0.58 + 0.14 - var8,
            var3.z + 0.14 - var10
         );
         C_37925375.m_55305366();
         C_37925375.m_52015173();
         GL11.glDisable(3553);
         C_37925375.m_04437956();
         C_37925375.m_21251773();
         C_37925375.m_94091499(false);
         C_37925375.m_94088189();
         C_37925375.m_55656894(770, 771, 1, 0);
         GL11.glLineWidth(2.0F);

         try {
            float var14 = 1.0F;
            float var15 = 0.85F;
            float var16 = 0.25F;
            brackets(var12, var14, var15, var16);
            cross(var13, var14, var15, var16);
         } finally {
            GL11.glLineWidth(1.0F);
            C_37925375.m_94091499(true);
            C_37925375.m_62426402();
            C_37925375.m_33736929();
            C_37925375.m_72824863();
            C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
            C_37925375.m_23590488();
         }
      }
   }

   private static void brackets(C_82690114 var0, float var1, float var2, float var3) {
      C_96603444 var4 = C_96603444.m_23865043();
      C_93396801 var5 = var4.m_74061400();
      double[] var6 = new double[]{var0.f_87518512, var0.f_89130367};
      double[] var7 = new double[]{var0.f_80314167, var0.f_98553650};
      double[] var8 = new double[]{var0.f_85940458, var0.f_24562106};
      double var9 = 0.2;
      var5.m_90389466(1, C_90362304.f_58409821);

      for (int var11 = 0; var11 < 2; var11++) {
         for (int var12 = 0; var12 < 2; var12++) {
            for (int var13 = 0; var13 < 2; var13++) {
               double var14 = var6[var11];
               double var16 = var7[var12];
               double var18 = var8[var13];
               double var20 = var11 == 0 ? var9 : -var9;
               double var22 = var12 == 0 ? var9 : -var9;
               double var24 = var13 == 0 ? var9 : -var9;
               var5.m_07150154(var14, var16, var18).m_01677209(var1, var2, var3, 1.0F).m_27858740();
               var5.m_07150154(var14 + var20, var16, var18).m_01677209(var1, var2, var3, 1.0F).m_27858740();
               var5.m_07150154(var14, var16, var18).m_01677209(var1, var2, var3, 1.0F).m_27858740();
               var5.m_07150154(var14, var16 + var22, var18).m_01677209(var1, var2, var3, 1.0F).m_27858740();
               var5.m_07150154(var14, var16, var18).m_01677209(var1, var2, var3, 1.0F).m_27858740();
               var5.m_07150154(var14, var16, var18 + var24).m_01677209(var1, var2, var3, 1.0F).m_27858740();
            }
         }
      }

      var4.m_70070273();
   }

   private static void cross(C_82690114 var0, float var1, float var2, float var3) {
      C_96603444 var4 = C_96603444.m_23865043();
      C_93396801 var5 = var4.m_74061400();
      double var6 = (var0.f_87518512 + var0.f_89130367) / 2.0;
      double var8 = (var0.f_80314167 + var0.f_98553650) / 2.0;
      double var10 = (var0.f_85940458 + var0.f_24562106) / 2.0;
      double var12 = (var0.f_89130367 - var0.f_87518512) / 2.0;
      var5.m_90389466(1, C_90362304.f_58409821);
      var5.m_07150154(var6 - var12, var8, var10).m_01677209(var1, var2, var3, 1.0F).m_27858740();
      var5.m_07150154(var6 + var12, var8, var10).m_01677209(var1, var2, var3, 1.0F).m_27858740();
      var5.m_07150154(var6, var8 - var12, var10).m_01677209(var1, var2, var3, 1.0F).m_27858740();
      var5.m_07150154(var6, var8 + var12, var10).m_01677209(var1, var2, var3, 1.0F).m_27858740();
      var5.m_07150154(var6, var8, var10 - var12).m_01677209(var1, var2, var3, 1.0F).m_27858740();
      var5.m_07150154(var6, var8, var10 + var12).m_01677209(var1, var2, var3, 1.0F).m_27858740();
      var4.m_70070273();
   }

   private static final class ArrowCheck {
      final C_40996800 target;
      final long until;
      C_29057998 arrow;
      double closest = Double.MAX_VALUE;
      double along;
      double side;
      double up;
      double speed;
      Recovered_3.Shot shot;

      ArrowCheck(C_40996800 var1, long var2) {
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
      String waited = S.d("V5c=", 1569574488);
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
      final p.Prediction prediction;
      final boolean hit;
      final boolean sure;

      Solution(float var1, float var2, int var3, p.Prediction var4, boolean var5, boolean var6) {
         this.yaw = var1;
         this.pitch = var2;
         this.ticks = var3;
         this.prediction = var4;
         this.hit = var5;
         this.sure = var6;
      }
   }
}
