package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.module.Mod;
import com.snowy.module.Mods;
import com.snowy.rotation.AngleUtils;
import com.snowy.rotation.RotationManager;
import com.snowy.util.Claims;
import com.snowy.util.CombatTrace;
import com.snowy.util.FallDamage;
import com.snowy.util.GameAccess;
import com.snowy.util.PlaceWatch;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import org.lwjgl.input.Mouse;

public final class Recovered_1n extends Mod {
   private static final double REACH = 4.5;
   private static final int LOOKAHEAD = 100;
   private static final double[] POINTS = new double[]{0.5, 0.3, 0.7, 0.85, 0.15};
   private static final cq[] SIDES = new cq[]{cq.c, cq.d, cq.e, cq.f};
   private static final double LADDER_DEPTH = 0.125;
   private static final double PLATE_CLEAR = 0.06500000000000002;
   private static final double LATE_COST = 3.0;
   private static final float FALL_MIN = 3.0F;
   private final Property damageOver;
   private final Property centerBlock;
   private final Property buildWall;
   private final Property onlyHolding;
   private final Property onlyRightClick;
   private final Property turnSpeed;
   private final Property switchBack;
   private boolean working;
   private boolean claimNext;
   private boolean engaged;
   private boolean returning;
   private cj placedCell;
   private cq placedSide;
   private int previousSlot = -1;
   private boolean startedHolding;
   private boolean falling;
   private boolean holdKeys;
   private cj steerCell;
   private aug steerAt;
   private cq steerSide;
   private boolean steerLate;
   private cj lastAgainst;
   private cq lastFace;
   private int userClickTick = Integer.MIN_VALUE;
   private float fallBase;
   private String planWhy = "";
   private String simWhy = "";
   private String lastTraced = "";
   private adm lastWorld;
   private double lastX;
   private double lastY;
   private double lastZ;

   public Recovered_1n(Configuration var1) {
      super(
         var1,
         S.d("tRw1hpkf0CuUAUjPWHTkzF5952aV0w==", 1589714722),
         S.d("oSlFoIW+FeTQ/9Nr", 1231601876),
         S.d("FgrD94WtlSCU2ztImYG5xcz1CQSuhPVzsxs0K2th69pHM1pJ8dY+H1yAvSHIIy9jAmlEbqQvRwQW5yVtsgmjbImLYN9RT2YMqY++XEmrwQhw3Klv6+Exv1Avf7R35aIj", -2024714793)
      );
      this.damageOver = this.num(
         S.d("WMvxj8SJWVU=", 1748579853),
         S.d("MMlvMRIMxHtPEoACWPQLzW7MWvQ57Q==", -1616758638),
         2,
         0,
         20,
         S.d("6QhLZjSr", 110998860),
         S.d(
            "gh1A9g0DKyCTPyNWJTC584Zzx4k5+EXPt/X1FkKQlOc2GOMae4jFX+dzVuwgco6R/oI+Z77+qumzYO8dLpN2h2ML3mU89agqp1Fo1r+UJMfuJ8fpVp3On6EANpb/uGB1XjZw24mW3w3M8SGz9qBB0coaD/kPEtfyCsqh+nBuPkAGYSJRKzZA67m8qntBH8dGzZxpryCufZHdNNnyzNvT5tWW/XLkTm9/h2LzVb2EX29pDlj26BHX4k8kSHQ7+CFLfye9w12Cw9pzZhljZ8OCluDfkxM653MYOxgOCfp3PLGdLVfZpWKa3iGr",
            -1524483946
         )
      );
      var1.getCategory(this.cat).remove(S.d("r6BSF0YAenv8FbjVfbuA2g==", 2072316292));
      this.onlyHolding = this.bool(
         S.d("jPqK38ONrk4=", 1688103878),
         S.d("WGFIzNbXIxW8RBqTQjoVDaW3F30CIQspMDXUl+m08fljoHLqhC0=", -1117972927),
         false,
         S.d("e/gt2QGXMzDHVN1znebiQBAv5ZIYyxHKMsMkpqZ4axwSJIi8f+HpG0AeH9DMVrdUJtvouWyaIhKLiV5riZs/bN6f3lSQDUQzBeo0z9pw0oL1xTpSW2tSMiA7gpIXGxuayZI=", 1970960297)
      );
      this.onlyRightClick = this.bool(
         S.d("QQkj5L7YfSY=", -2034864494),
         S.d("3x9GfnjGOiJ1GyVO+ROTiyldSpE5buSJrFNOLIkU/UICHbe+IdzR1qG7w/94vRtc", 2080986835),
         false,
         S.d(
            "vmG4HEGRQLZRfbpgMaAjFsSnhTPiRyQ7qCC3LwfbAGRjvBbEnUtJ22fSH4CWtOp12crzaB6PSrMORGvEhUcV1XxJiLXklw/Y3WheYJfcCTDsrP+qK1zjBEX6I8fKsjisJo47tN80Rg8PwegKsLOLTF83uW7RZH4gHAXhc24E1YCndg==",
            149821291
         )
      );
      this.buildWall = this.bool(
         S.d("vkT57uW20fwWNX8aVT8=", -465818616),
         S.d("HWg/GfLC90XHuC9rfNV9jLQxlraKU0UI", -218999396),
         true,
         S.d(
            "gWKNZNXjgt8x0JGQrf9RblR3F0Ef6QGuZ6PZdhbRV+dGeXn2jSHDUc38ES9R9MXhWoPB6mIbOTI+A00itJW/Sdo4EJSCO+HFs6OmFnN5Ypxrb75dU5EZpkfe9JVnATx3geCRqZdpWkqr4iuvzxirmTwP7rnUzWTNCcT6yJ0zuJZXVH2p6bEKYNSjC9GGWJW8+TbahkA+vvtbdfSsfSL3Y2XwILc=",
            -1540247986
         )
      );
      this.turnSpeed = this.num(
         S.d("RyGoAsiWi5kjUc/FjYo=", 2121448094),
         S.d("g4iMQGsrGHvNc8g1D5ukj0aif/E=", -1220627515),
         180,
         30,
         180,
         S.d("3VA=", -1553905484),
         S.d("6nJOl7euAZqVDs/M+NVc1OyYZNreujHPYe6/8GZ7LQ5o4qogD8cT7VKtIaklNrTDy1qlDuIF/bjO7zz28Ez/Bp+T", -197706482)
      );
      this.switchBack = this.bool(
         S.d("OQrXWavQcwfEFQkkQ+M=", 1417662014),
         S.d("hJ/WcmqAcPc1rRLVCdmATHWgjE+Ikg==", -1550698127),
         true,
         S.d("B+9hUNNdb3a7bH0+j06Cv68p2RqAoQakLnVt7ZtdsWN9fAc+qv8m3bcV/grKlbrT5jXHbBfqwB+2xhkrIj4kuRB6/nHnY7+vYczsotf/KkY=", -1644736212)
      );
      this.centerBlock = this.bool(
         S.d("3C78HH78h0HXKYiOpDQ=", 1306172468),
         S.d("lUWNB9XBFx4uzBKxHtJaXQVR8m1aIqm8lfqKR/w8", -1819156751),
         true,
         S.d(
            "TARgVJH2EEzPC0qmMVy5gtLKybRBXYSfLz2DpTuYQbXOp6HLoXCQRKP9TC02EupLqxRe724JEb2jvMHktv3PAQMe3Qss/Yuja4fT0sdKG7qZp9lFquk0sgDPltV7kU4FEbuGOLh+d+gh9SapqwlOcbErys02sflBOM9NSLgqa4O/ViIQ9YZU013NIaORVZzSfD/zROamznEdzVEJmkZeVkVMEYjW0jB4zsk2Z/Lj+z414WxyGt4h81MRIqHprTeH",
            -362654274
         )
      );
      Claims.register(
         this,
         93,
         new Claims.Holder() {
            @Override
            public boolean holds(Claims.Resource var1) {
               return var1 == Claims.Resource.CLICKS
                  ? Recovered_1n.this.working || Recovered_1n.this.claimNext || Recovered_1n.this.returning
                  : (Recovered_1n.this.working || Recovered_1n.this.claimNext) && (var1 == Claims.Resource.LOOK || var1 == Claims.Resource.SLOT);
            }
         }
      );
   }

   @Override
   protected void onDisable() {
      this.endFall(ave.A());
      this.working = false;
      this.returning = false;
   }

   @Override
   protected boolean onUseClick(ave var1) {
      this.userClickTick = var1.h.W;
      return false;
   }

   @Override
   protected boolean onAttackClick(ave var1) {
      this.userClickTick = var1.h.W;
      return false;
   }

   private static boolean holdingUse(ave var0) {
      return var0.w && (var0.t.ag.d() || Mouse.isButtonDown(1));
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      ave var2 = ave.A();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.h && var2.f != null) {
         this.working = false;
         this.holdKeys = false;
         this.steerCell = null;
         this.steerAt = null;
         this.steerSide = null;
         this.steerLate = false;
         if (!this.on()) {
            this.claimNext = false;
         } else {
            bew var3 = var2.h;
            this.noteTeleport(var2, var3);
            if (!var3.C && !var3.k_() && !var3.V() && !var3.ab()) {
               if (!this.falling) {
                  this.falling = true;
                  this.startedHolding = isLadder(var3.bA());
               }

               if (var2.m == null
                  && !var3.bA.c
                  && var3.m == null
                  && !Mods.on(Recovered_5.class)
                  && (!this.onlyHolding.getBoolean() || this.startedHolding)
                  && (!this.onlyRightClick.getBoolean() || holdingUse(var2))) {
                  if (this.placedCell == null && var3.O - this.fallBase < 3.0F) {
                     this.claimNext = false;
                     this.turnBack(var2, var3);
                  } else if (this.placedCell != null && this.followLadder(var2, var3)) {
                     this.holdKeys = true;
                     this.turnBack(var2, var3);
                  } else {
                     boolean var4 = this.engaged || this.claimNext;
                     this.holdKeys = this.engaged;
                     if (!var4) {
                        Recovered_1n.Fall var5 = this.simulate(var2, var3, false, Integer.MAX_VALUE);
                        if (var5 == null || !this.harmful(var3, var5)) {
                           this.trace(
                              var5 == null
                                 ? S.d("WeoF/PRSDCZ+fSntrMBfYMbdpyWsR+wq6RKNPsbG8pM=", -1336139156) + this.simWhy
                                 : S.d(
                                    "AklMeJOoRQULEmlEdWlNsHNuNe7IE7d54BXAbg8vYPew6K7EX1fwPZPwloHB1+IpUAo+b4UV+EMAMsNhG4v8ksSRQiHvCiLN5/YJLHZ35dxpRPMvvhM=",
                                    2118248303
                                 )
                           );
                           this.claimNext = false;
                           this.turnBack(var2, var3);
                           return;
                        }
                     }

                     Recovered_1n.Plan var8 = this.plan(var2, var3, 0);
                     if (var8 == null) {
                        this.trace(this.planWhy);
                        this.claimNext = false;
                        this.turnBack(var2, var3);
                     } else {
                        if (!this.engaged && !this.claimNext && ladderTick(var8) > this.leadTicks(var3, var8)) {
                           if (ladderTick(var8) > this.leadTicks(var3, var8) + 1) {
                              this.trace(
                                 this.planWhy
                                    + S.d("xr/aaJodsT8nKdQIwurg71TagtT/bg7UNjLk5nTwqlPsMhuUSerGHfsZCUhPJiiJsfq03nHX3p+6AA==", -361557865)
                                    + var8.k
                                    + S.d("XEqZ+t3rcIE0znQhGcP3r1iAu5CaJjcqUJA8svjfA7pOPHlvUdNyQBq4QmLIhQ==", -500258971)
                                    + this.leadTicks(var3, var8)
                              );
                              this.turnBack(var2, var3);
                              return;
                           }

                           String var6 = this.planWhy;
                           Recovered_1n.Plan var7 = var3.ba == 0.0F && var3.aZ == 0.0F ? var8 : this.plan(var2, var3, 1);
                           this.planWhy = var6;
                           if (var7 != null && (var7.low || !var8.low && var7.after <= var8.after) && ladderTick(var7) - 1 >= this.leadTicks(var3, var7)) {
                              this.trace(
                                 this.planWhy
                                    + S.d("nIj8BQM2pAWvqE5kJqnHG8VEXCX6gT0oVsd4MM2Y6Kq9Xbf+2XYdNxPujxfSEZBdx1fl4UBcozHyhw==", 1940561413)
                                    + var8.k
                                    + S.d("eDXb1a9iMzgGszGhyzXoTyRWCtIkBn1avf9RwM6GJl2U2Me8uuqHBmkhpKR2sg==", 27128188)
                                    + this.leadTicks(var3, var8)
                              );
                              this.turnBack(var2, var3);
                              return;
                           }

                           this.trace(
                              S.d(
                                    "hpBkUObn/bPNh7ZwSIdhEstrEpMkBth5/qRRqZkst5ArH7nm1KzLkmu+/+mqPXRfTH+53kuFidnRhAeRDKucPRHSe/gnjRmWUVrD+CYGwqF2SwoOA86BHVuxW+zDWHB1NgPogHEMTMzmre/jbwYV+MDORgvs4Fvk",
                                    1248924278
                                 )
                                 + (
                                    var7 == null
                                       ? S.d("CyoOufKV7YLkSuseRYZPRo/4", 723158345)
                                       : S.d("3FZbb2X5ybl8fTwn9rVbr8xQyC4Gpsf2zI6Q+VXQa3djE9yS", -1650719483)
                                          + var7.k
                                          + S.d("76cFPvW7UvuufThZWk+tt1gz1YgbdK/hv21pw8JLobHPuldut3C/F3Z8e6KwxA==", -1303397140)
                                          + this.leadTicks(var3, var7)
                                 )
                                 + S.d("pG8=", 1904321209)
                           );
                        }

                        this.trace(
                           this.planWhy
                              + S.d("NN3AwPGNxk8sGlvjWPzZjb7Yli2Ybw==", 360918748)
                              + (var8.ladder ? S.d("ieVBzwcTT6/Ud6ul", -232494452) : S.d("tJB9ZDnjYLYQqO5Y/ytIyiXUSy8=", 803618089))
                              + (
                                 var8.late
                                    ? S.d(
                                       "Io9GLi5sUKqn0u33jZG2HovrHsjzGbZsjCgpeG8WqCfNbiuE61D73ZU9b0uWC8OqOTUhzSeKwHz6+19JVyyDzLiiL9CZM2asZJX7jUG1nXByQ8pLzXlhJvUCLpq5S5OksQEw+ww9Bzs=",
                                       661083419
                                    )
                                    : ""
                              )
                              + S.d("0Jo/mZk2jko=", -81912127)
                              + var8.cell
                              + S.d("1imi+akF4e8=", -624215137)
                              + var8.k
                              + S.d("sc2NxVMlQnXL7OO9", -381115462)
                              + (
                                 var8.reachable
                                    ? ""
                                    : S.d("rUS0Lpif4NAdNe90iAf9iT0HZEFn8N9BLcYgnZuK50TyMyjd08pwVd4SZRr1c3bJhMXinSQcCMxw1Lt9lKaGgZlfNN8=", -976252705)
                              )
                        );
                        RotationManager var9 = RotationManager.get();
                        if (!this.engaged && !this.claimNext && (this.userClickTick == var3.W || var9.isActive() && !var9.isOwner(this))) {
                           this.claimNext = true;
                           this.holdKeys = true;
                        } else if (!Claims.blocked(this, Claims.Resource.LOOK) && !Claims.blocked(this, Claims.Resource.SLOT)) {
                           this.engaged = true;
                           this.claimNext = false;
                           this.holdKeys = true;
                           if (this.centerBlock.getBoolean()) {
                              this.steerCell = var8.cell;
                              this.steerAt = var8.at;
                              this.steerSide = var8.side;
                              this.steerLate = var8.late;
                           }

                           float[] var10 = this.step(var2, var8.yaw, var8.pitch, var9.getSentYaw(), var9.getSentPitch());
                           if (var9.aim(this, 93, var10[0], var10[1], true)) {
                              this.working = true;
                              this.returning = true;
                              this.lastAgainst = var8.against;
                              this.lastFace = var8.face;
                              s.ensurePlaced();
                              this.click(var2, var3, var8, var10);
                           }
                        } else {
                           this.claimNext = false;
                        }
                     }
                  }
               } else {
                  this.claimNext = false;
                  this.turnBack(var2, var3);
               }
            } else {
               this.endFall(var2);
               this.turnBack(var2, var3);
            }
         }
      }
   }

   private void click(ave var1, bew var2, Recovered_1n.Plan var3, float[] var4) {
      if (var3.reachable) {
         auh var5 = trace(var1, var2.e(1.0F), var4[0], var4[1]);
         if (!hits(var5, var3.against, var3.face)) {
            this.trace(S.d("M4337BpfELVPt4TyY8Vh+cZGAex2GOJf63siNuijVaf0g6p57jVWSXxrKtd5Rr5oYEz/2yK7+RX5zoBBDUIFnPr/VB9zQclFEvGeW4JFXpxQb+se", -623418445));
         } else {
            cj var6 = var3.against.a(var3.face);
            aug var7 = var2.aR();
            if (!var7.b(new aug(var6, var6.a(1, 1, 1))) || var3.ladder && clearOfPlates(var7, var6)) {
               if (var2.bS()) {
                  var1.c.c(var2);
               } else if (GameAccess.hittingBlock(var1.c)) {
                  var1.c.c();
               } else if (this.equip(var1, var2, var3.ladder)) {
                  s.notePlacementLook(var4[0], var4[1]);
                  boolean var8 = var1.c.a(var2, var1.f, var2.bA(), var3.against, var3.face, var5.c);
                  this.trace(
                     (var3.ladder ? S.d("WuayNVKIvzyZhmGd", 1971190275) : S.d("G0DC7+hMe2o=", 2025989028))
                        + (
                           var8
                              ? S.d("2FrmwqbX+a0nzmG04jJIwH6KcEchDA==", 293091757)
                              : S.d("zGt5DXXhWvjJM91CtpCZWlnaikb6yh4YYqfwRFV34aLrQkpi+F6J56i9D3Y=", 602219989)
                        )
                        + var6
                  );
                  if (var8) {
                     var2.bw();
                     PlaceWatch.placed(S.d("TFe2IEv+20eHQc+375XJnL8aUlT0dA==", -1691829836), var6);
                     if (var3.ladder && var1.f.p(var6).c() == afi.au) {
                        this.placedCell = var6;
                        this.placedSide = var3.side;
                     }
                  }
               }
            } else {
               this.trace(
                  S.d("8AQZoU4zmsCdWqX+58Z9ENrPKI3zwzkIBj4Kuj99n4VNDoiNQ+FSylUDlNg1OzJul4hWnAi5DhOnIdnzD7jn12gJ", 845410363)
                     + (var3.ladder ? S.d("K+RW/xL1q04oxaGvL8LG4rgouPhJxZlFj9mye+NMt6kBp3RvRWUdDorcvl+75o53", 1608629701) : "")
               );
            }
         }
      }
   }

   private boolean followLadder(ave var1, bew var2) {
      if (var1.f.p(this.placedCell).c() != afi.au) {
         this.placedCell = null;
         return false;
      }

      Recovered_1n.Fall var3 = this.simulate(var1, var2, true, 0);
      if (var3 == null) {
         return true;
      }

      for (int var4 = 0; var4 < var3.starts.size(); var4++) {
         if (feetCell(var3.starts.get(var4)).equals(this.placedCell)) {
            if (this.centerBlock.getBoolean()) {
               this.steerCell = this.placedCell;
               this.steerAt = var3.starts.get(var4);
               this.steerSide = this.placedSide;
            }

            return true;
         }
      }

      this.placedCell = null;
      return false;
   }

   @Override
   protected void onInput(beu var1) {
      ave var2 = ave.A();
      cj var3 = this.steerCell;
      aug var4 = this.steerAt;
      cq var5 = this.steerSide;
      if (var2.h != null && !var2.h.C) {
         if (var3 != null && var4 != null && var5 != null) {
            double var6 = var3.n() + 0.5 - (var4.a + var4.d) / 2.0;
            double var8 = var3.p() + 0.5 - (var4.c + var4.f) / 2.0;
            double var10 = -(var6 * var5.g() + var8 * var5.i());
            double var12 = var5.k() == cq.a.a ? var8 : var6;
            if (this.steerLate
               ? !(Math.abs(var6) < 0.06000000000000002) || !(Math.abs(var8) < 0.06000000000000002)
               : !(var10 < 0.05) || !(var10 > -0.12) || !(Math.abs(var12) < 0.12)) {
               float var14 = var2.h.y * (float) Math.PI / 180.0F;
               double var15 = ns.a(var14);
               double var17 = ns.b(var14);
               double var19 = -var6 * var15 + var8 * var17;
               double var21 = var6 * var17 + var8 * var15;
               double var23 = Math.max(Math.abs(var19), Math.abs(var21));
               var1.b = Math.abs(var19) > var23 * 0.35 ? (float)Math.signum(var19) : 0.0F;
               var1.a = Math.abs(var21) > var23 * 0.35 ? (float)Math.signum(var21) : 0.0F;
            } else {
               this.letGo(var1);
            }
         } else {
            this.letGo(var1);
         }
      }
   }

   private void letGo(beu var1) {
      if (this.holdKeys) {
         var1.b = 0.0F;
         var1.a = 0.0F;
      }
   }

   private static boolean clearOfPlates(aug var0, cj var1) {
      return var0.a >= var1.n() + 0.125 && var0.d <= var1.n() + 1.0 - 0.125 && var0.c >= var1.p() + 0.125 && var0.f <= var1.p() + 1.0 - 0.125;
   }

   private void trace(String var1) {
      if (CombatTrace.on() && var1 != null && !var1.equals(this.lastTraced)) {
         this.lastTraced = var1;
         CombatTrace.event(S.d("l8AX5u3xzZDM9luFAmI=", 65776937) + var1);
      }
   }

   private void endFall(ave var1) {
      if (this.falling) {
         this.trace(S.d("FU9KCPZDUrEaCV1R07JsqY5c", -889830880));
      }

      this.falling = false;
      this.engaged = false;
      this.claimNext = false;
      this.holdKeys = false;
      this.placedCell = null;
      this.placedSide = null;
      this.lastAgainst = null;
      this.lastFace = null;
      this.fallBase = 0.0F;
      if (this.switchBack.getBoolean()) {
         this.restoreSlot(var1);
      } else {
         this.previousSlot = -1;
      }
   }

   private void noteTeleport(ave var1, bew var2) {
      if (this.lastWorld == var1.f) {
         double var3 = var2.s - this.lastX;
         double var5 = var2.t - this.lastY;
         double var7 = var2.u - this.lastZ;
         if (var3 * var3 + var5 * var5 + var7 * var7 > 25.0) {
            this.fallBase = var2.O;
         }
      } else {
         this.fallBase = 0.0F;
      }

      this.lastWorld = var1.f;
      this.lastX = var2.s;
      this.lastY = var2.t;
      this.lastZ = var2.u;
   }

   private void turnBack(ave var1, bew var2) {
      if (this.returning) {
         RotationManager var3 = RotationManager.get();
         float var4 = var3.getSentYaw();
         float var5 = var3.getSentPitch();
         float var6 = var2.y - var4;
         float var7 = var2.z - var5;
         if (!(Math.abs(var6) + Math.abs(var7) < 2.0F) && !var3.takenOver(this)) {
            float var8 = this.turnSpeed.getInt(180) * (1.0F - (float)Math.random() * 0.15F);
            float var9 = Math.abs(var6) + Math.abs(var7);
            float var10 = var9 > var8 ? var8 / var9 : 1.0F;
            float var11 = var1.t.a;
            float var12 = AngleUtils.quantize(var4 + var6 * var10, var4, var11, true);
            float var13 = AngleUtils.clampPitch(AngleUtils.quantize(var5 + var7 * var10, var5, var11, false));
            if (var3.aim(this, 10, var12, var13, true)) {
               s.ensurePlaced();
            }
         } else {
            this.returning = false;
         }
      }
   }

   private Recovered_1n.Fall simulate(ave var1, bew var2, boolean var3, int var4) {
      this.simWhy = S.d("n33ZUSDh412sG+qcIn6c+5hauYi8cDzj6NDeV+yre/Yi1iEaO1GaNi4P8ChxeaPhhdgw5vdGiwMW2Dk4xEI=", -334541347);
      Recovered_1n.Fall var5 = new Recovered_1n.Fall();
      aug var6 = var2.aR();
      double var7 = var2.v;
      double var9 = var2.w;
      double var11 = var2.x;
      float var13 = Math.max(0.0F, var2.O - this.fallBase);
      float var14 = var2.aZ;
      float var15 = var2.ba;
      float var16 = var2.aw() ? 0.026F : 0.02F;
      float var17 = RotationManager.get().lastMoveYaw(var2.y) * (float) Math.PI / 180.0F;
      float var18 = ns.a(var17);
      float var19 = ns.b(var17);

      for (int var20 = 0; var20 < 100; var20++) {
         var5.starts.add(var6);
         if (var20 > 0 && !var3 && atLadder(var1, var6)) {
            this.simWhy = S.d("mkWirNooFrRLSjIGbHUVLvZYMSGEK3QEIhBj1t5cLCMhG2IZ3x/67BEyvUk94E+nHfSt7asxO8aX0ZcsGuw=", 820795908);
            return null;
         }

         float var21 = var14 * var14 + var15 * var15;
         if (var20 < var4 && var21 >= 1.0E-4F) {
            var21 = Math.max(1.0F, ns.c(var21));
            float var22 = var14 * var16 / var21;
            float var23 = var15 * var16 / var21;
            var7 += var22 * var19 - var23 * var18;
            var11 += var23 * var19 + var22 * var18;
         }

         aug var35 = var6;
         List var36 = var1.f.a(var2, var6.a(var7, var9, var11));
         double var24 = var9;

         for (aug var27 : var36) {
            var24 = var27.b(var6, var24);
         }

         var6 = var6.c(0.0, var24, 0.0);
         double var37 = var7;

         for (aug var29 : var36) {
            var37 = var29.a(var6, var37);
         }

         var6 = var6.c(var37, 0.0, 0.0);
         double var38 = var11;

         for (aug var31 : var36) {
            var38 = var31.c(var6, var38);
         }

         var6 = var6.c(0.0, 0.0, var38);
         aug var39 = new aug(
               Math.min(var35.a, var6.a),
               Math.min(var35.b, var6.b),
               Math.min(var35.c, var6.c),
               Math.max(var35.d, var6.d),
               Math.max(var35.e, var6.e),
               Math.max(var35.f, var6.f)
            )
            .d(0.001, 0.001, 0.001);
         if (var1.f.a(var39, arm.h) || var1.f.a(var39, arm.G)) {
            this.simWhy = S.d("iN9Z9bIiDgbsB5K7JXkZFe/X9zdJZMVaWJDkcdoWcyQR6OI+6wNoHTAGaP0gkEXhHoFhIQ8tftLAyk0deu4=", -435963116);
            return null;
         }

         if (var9 < 0.0 && var24 != var9) {
            afh var40 = var1.f.p(new cj(ns.c((var6.a + var6.d) / 2.0), ns.c(var6.b - 0.2), ns.c((var6.c + var6.f) / 2.0))).c();
            if (var40 == afi.cE && !var2.av()) {
               this.simWhy = S.d("+AangRWvHAZUrWqQXMw3xkxIOin3ITJ6b7CiprG77PDMDu+bmnVXg4n+nsEK4I/TDVs=", 382390647);
               return null;
            }

            if (var40 == afi.cx) {
               var5.multiplier = 0.2F;
            }

            var5.distance = var13;
            var5.ground = var6.b;
            return var5;
         }

         if (var24 < 0.0) {
            var13 -= (float)var24;
         }

         if (var6.b < 0.0) {
            this.simWhy = S.d("OOiA9zE4S2Ojciif85mHzOXviRrDhTqgiNu9DAcY05bdHvCUUdWlj18rhj4=", 30254461);
            return null;
         }

         if (var37 != var7) {
            var7 = 0.0;
         }

         if (var38 != var11) {
            var11 = 0.0;
         }

         var9 = (var9 - 0.08) * 0.98F;
         var7 *= 0.91F;
         var11 *= 0.91F;
      }

      return null;
   }

   private static boolean atLadder(ave var0, aug var1) {
      afh var2 = var0.f.p(feetCell(var1)).c();
      return var2 == afi.au || var2 == afi.bn;
   }

   private static cj feetCell(aug var0) {
      return new cj(ns.c((var0.a + var0.d) / 2.0), ns.c(var0.b), ns.c((var0.c + var0.f) / 2.0));
   }

   private Recovered_1n.Plan plan(ave var1, bew var2, int var3) {
      if (ladderSlot(var2) < 0) {
         this.planWhy = S.d("WLdTt9NeCqb0iJbEKQMqrTxrbkfGeArkm+P2GNY0VZxUyBvxhOfCMc2rSHwZ9L7o", 611657946);
         return null;
      }

      Recovered_1n.Fall var4 = this.simulate(var1, var2, false, var3);
      if (var4 == null) {
         this.planWhy = this.simWhy;
         return null;
      }

      float[] var5 = FallDamage.of(var2, var4.distance, var4.multiplier);
      float var6 = var2.bn() + var2.bN();
      double var7 = Math.max(0, this.damageOver.getInt(2));
      if (!(var5[1] <= 0.0F) && (!(var5[1] <= var7) || !(var5[1] < var6))) {
         int var9 = 0;
         int var10 = 0;
         int var11 = 0;
         int var12 = 0;
         int var13 = 0;
         int var14 = var2.a(pe.j) ? var2.b(pe.j).c() + 1 : 0;
         boolean var15 = this.buildWall.getBoolean() && wallSlot(var2) >= 0;
         aug var16 = var2.aR();
         aui var17 = var2.e(1.0F);
         float var18 = var2.aS();
         float var19 = RotationManager.get().getSentYaw();
         float var20 = RotationManager.get().getSentPitch();
         Recovered_1n.Plan[] var21 = new Recovered_1n.Plan[2];
         HashSet var22 = new HashSet();
         ArrayList var23 = new ArrayList();
         if (var2.w < 0.0) {
            var22.add(feetCell(var4.starts.get(0)));
            var23.add(0);
         }

         for (int var24 = 1; var24 < var4.starts.size(); var24++) {
            if (!(var4.starts.get(var24).b >= var4.starts.get(var24 - 1).b) && var22.add(feetCell(var4.starts.get(var24)))) {
               var23.add(var24);
            }
         }

         for (int var54 = var23.size() - 1; var54 >= 0; var54--) {
            int var25 = (Integer)var23.get(var54);
            aug var26 = var4.starts.get(var25);
            cj var27 = feetCell(var26);
            double var28 = var26.b - var4.ground;
            if (!(var28 < 0.0) && open(var1, var27)) {
               float var30 = FallDamage.of(var2, (float)var28, var4.multiplier)[1];
               if (!(var30 >= var6)) {
                  boolean var31 = var30 <= var7;
                  if (!var31 && (var21[0] != null || var21[1] != null)) {
                     break;
                  }

                  double var32 = Math.max(Math.abs((var26.a + var26.d) / 2.0 - (var27.n() + 0.5)), Math.abs((var26.c + var26.f) / 2.0 - (var27.p() + 0.5)));
                  double var34 = var28 <= 3.0 + var14 ? 0.0 : var30 * 4.0;
                  if (var31) {
                     var9++;
                  }

                  float var36 = var2.aw() ? 0.026F : 0.02F;
                  aui var37 = var25 >= 1 ? eyesAt(var4.starts.get(var25 - 1), var18) : null;
                  aui var38 = eyesAt(var26, var18);
                  double var39 = var32 - 0.06500000000000002;
                  boolean var41 = var39 <= 0.0 || var25 >= 2 && this.centerBlock.getBoolean() && centerTicks(var39, var36) <= var25 - 1;

                  for (cq var45 : SIDES) {
                     cj var46 = var27.a(var45);
                     cq var47 = var45.d();
                     boolean var48 = var25 >= 1 && !ladderBlocked(var4, var25, var27, var45, var16, this.centerBlock.getBoolean(), var36);
                     if (!var48 && !var41) {
                        var10++;
                     } else {
                        afh var49 = var1.f.p(var46).c();
                        double var50 = var34 + var25 * 0.05 + var32 * 3.0;
                        if (var49.v() && support(var1, var46)) {
                           Recovered_1n.Plan var57 = null;
                           if (var48 && inReach(var37, var46, var47)) {
                              var57 = aimAt(var1, var17, var19, var20, var46, var47, true, var50);
                           } else if (var41 && inReach(var38, var46, var47)) {
                              var57 = aimAt(var1, var17, var19, var20, var46, var47, true, var50 + 3.0);
                              if (var57 != null) {
                                 var57.late = true;
                              }
                           }

                           if (var57 == null) {
                              var11++;
                           } else {
                              keep(var21, this.sticky(at(var57, var27, var26, var45, var25, var31, var30)), var31);
                           }
                        } else if (var15 && var25 >= 1 && open(var1, var46) && !inTheWay(var4, var4.starts.size(), new aug(var46, var46.a(1, 1, 1)))) {
                           boolean var52 = false;
                           boolean var53 = false;
                           if (var48 && var25 >= 2 && inReach(var37, var46, var47)) {
                              var52 = true;
                              var53 = this.wallFrom(
                                 var1,
                                 var21,
                                 eyesAt(var4.starts.get(var25 - 2), var18),
                                 var17,
                                 var19,
                                 var20,
                                 var46,
                                 var45,
                                 var50 + 30.0,
                                 false,
                                 var27,
                                 var26,
                                 var25,
                                 var31,
                                 var30
                              );
                           }

                           if (!var53 && var41 && inReach(var38, var46, var47)) {
                              var52 = true;
                              var53 = this.wallFrom(
                                 var1,
                                 var21,
                                 eyesAt(var4.starts.get(var25 - 1), var18),
                                 var17,
                                 var19,
                                 var20,
                                 var46,
                                 var45,
                                 var50 + 30.0 + 3.0,
                                 true,
                                 var27,
                                 var26,
                                 var25,
                                 var31,
                                 var30
                              );
                           }

                           if (!var53) {
                              if (var52) {
                                 var13++;
                              } else {
                                 var11++;
                              }
                           }
                        } else {
                           var12++;
                        }
                     }
                  }
               }
            }
         }

         Recovered_1n.Plan var55 = var21[0];
         Recovered_1n.Plan var56 = var21[1];
         if (var55 == null && var56 != null) {
            this.planWhy = S.d(
               "yNkclB8nvHKXMvyR8ckQUOyZ9HdyDRkNk0EeJ9o2eaRz46xo+Q8s85Ha2NZO7LAadIp+N1DsJw8hDS9c33By4Oo+k4KA8dDPyi9sdOPvTxvR+yMukFSXu/sZ3vw8yVjjM2w7Gg1j4L6QJa4nEqXEbXOmnXlTUJ/gdrA94CmagTdLXIW6",
               1634162217
            );
            return var56;
         } else {
            this.planWhy = var55 != null
               ? S.d("0pHo8sN4TNWbogfPdd3ZJRvw7Ek=", -643710377)
               : S.d("vwjisbR9qGLXL+OrFzwb2PHXy6WBdYqAj5eRlc2HaVA=", 20560537)
                  + var9
                  + S.d("D82DH7zhW3g6HlYNVM5oRJUeE0US3OFTmzvCZABXjYSgTK0vM0MdVxBGP7kIZcUFQQ3q2/MC94cTOKUTpfT4Mu5kpJQ=", 347840947)
                  + var10
                  + S.d("EIy/DPWeL2mHztFIwH5DfUJp0IqIRdths+YYhWIk", -2106703517)
                  + var11
                  + S.d("RRub83PqteMpLeDf3jHviBJZ3BolNf+fnbXBA8cHdFocCyES1k87lWXR9O3lZHjV/iqyX0RdylOCJbAboR3rtt0i", 927203047)
                  + var12
                  + S.d("KCRdAw3Eipw2yjWZ2RCAjqmzSFl2mZMDbSxH1i6RXPz+hgR7qnu4PZLM81NGMHubMqHa/UJzv1Y0Yuzc0M3qnlMANuIaBjOwDUhA06Ps", 307158438)
                  + var13
                  + S.d("SoJ+IfReEa5oev8NkNAtO6YnCs4fORSng0NynJO+kFCxQXeVH/5zgILaTKrCFuip", 1492520395)
                  + String.format(Locale.ROOT, S.d("Xu7m6GhiC1M=", 2096015920), var4.starts.get(var4.starts.size() - 1).b - var4.ground)
                  + S.d(
                     "PDaMTPlXUGULapPSraEUgZ6tFzULM8weCbJlQzF0OfUC52F5npxZn/5+uBYqGk0a6m1KVEoggUgZIWarj6lSoY1AlkA3q35Uew8Hog4XU3/atgLpjExb6M+H/qPDJ2VnRZ36msg57J6nFyV08dg+VM45jZmuNlOIrfruteXjpmnzPNnFvTMPerlJWP1j1VzldD8/TQ9/tH2gK4sX",
                     -693637800
                  )
                  + Math.round(var4.distance)
                  + S.d("CThBc1gFGXZly6sxdNaoi3d8c5dHjsA8B9BMkMAH", -1543870334)
                  + String.format(Locale.ROOT, S.d("TYDmVuMFYIs=", -1479603519), -var2.w)
                  + S.d("w4KSQIGfWLy8oDbO", 853456987);
            return var55;
         }
      } else {
         this.planWhy = S.d("r5W6Biasavj8U0WhPPHcjesTqBw=", -623718814)
            + Math.round(var4.distance)
            + S.d("3rvpDldw7ertkEr2xJuW4oMEeRGKXclF5FKbFSWGfdL2518zSUO5zvt5YeM=", -96965795)
            + var5[1]
            + S.d("hRD3d5WciHKKjnxIEM4VZ3669ZZd4ukVg3pQfDozN/TUZbNL7Qq8Ywdxn5hWVlE8dkQ=", -2050203517);
         return null;
      }
   }

   private boolean harmful(bew var1, Recovered_1n.Fall var2) {
      float var3 = FallDamage.of(var1, var2.distance, var2.multiplier)[1];
      float var4 = var1.bn() + var1.bN();
      return var3 > 0.0F && (var3 > Math.max(0, this.damageOver.getInt(2)) || var3 >= var4);
   }

   private static aui eyesAt(aug var0, float var1) {
      return new aui((var0.a + var0.d) / 2.0, var0.b + var1, (var0.c + var0.f) / 2.0);
   }

   private static boolean inReach(aui var0, cj var1, cq var2) {
      for (double var6 : POINTS) {
         for (double var11 : POINTS) {
            if (facePoint(var1, var2, var6, var11).g(var0) <= 20.25) {
               return true;
            }
         }
      }

      return false;
   }

   private static boolean ladderBlocked(Recovered_1n.Fall var0, int var1, cj var2, cq var3, aug var4, boolean var5, float var6) {
      double var7 = var2.n();
      double var9 = var2.p();
      double var11 = var7 + 1.0;
      double var13 = var9 + 1.0;
      switch (var3) {
         case c:
            var13 = var9 + 0.125;
            break;
         case d:
            var9 = var13 - 0.125;
            break;
         case e:
            var11 = var7 + 0.125;
            break;
         default:
            var7 = var11 - 0.125;
      }

      aug var15 = new aug(var7, var2.o(), var9, var11, var2.o() + 1.0, var13);
      if (!var4.b(var15) && !inTheWay(var0, var1, var15)) {
         aug var16 = var0.starts.get(var1);
         aug var17 = var0.starts.get(var1 - 1);
         aug var18 = var17.a(0.0, var16.b - var17.b, 0.0);
         if (!var16.b(var15) && !var18.b(var15)) {
            return false;
         }

         if (!var5) {
            return true;
         }

         double var19 = Math.max(intoPlate(var16, var15, var3), intoPlate(var18, var15, var3)) + 0.02;
         return centerTicks(var19, var6) > var1 - 2;
      } else {
         return true;
      }
   }

   private static double intoPlate(aug var0, aug var1, cq var2) {
      switch (var2) {
         case c:
            return var1.f - var0.c;
         case d:
            return var0.f - var1.c;
         case e:
            return var1.d - var0.a;
         default:
            return var0.d - var1.a;
      }
   }

   private static boolean inTheWay(Recovered_1n.Fall var0, int var1, aug var2) {
      for (int var3 = 0; var3 < var1 && var3 < var0.starts.size(); var3++) {
         if (var0.starts.get(var3).b(var2)) {
            return true;
         }
      }

      return false;
   }

   private static Recovered_1n.Plan aimAt(ave var0, aui var1, float var2, float var3, cj var4, cq var5, boolean var6, double var7) {
      Recovered_1n.Plan var9 = null;

      for (double var13 : POINTS) {
         for (double var18 : POINTS) {
            aui var20 = facePoint(var4, var5, var13, var18);
            double var21 = var20.a - var1.a;
            double var23 = var20.b - var1.b;
            double var25 = var20.c - var1.c;
            double var27 = Math.sqrt(var21 * var21 + var25 * var25);
            float var29 = var27 < 1.0E-4 ? var2 : var2 + ns.g((float)Math.toDegrees(Math.atan2(var25, var21)) - 90.0F - var2);
            float var30 = ns.a((float)(-Math.toDegrees(Math.atan2(var23, var27))), -90.0F, 90.0F);
            boolean var31 = var21 * var21 + var23 * var23 + var25 * var25 <= 20.25;
            boolean var32 = var31 && hits(trace(var0, var1, var29, var30), var4, var5);
            if (!var31 || var32) {
               double var33 = Math.abs(ns.g(var29 - var2)) + Math.abs(var30 - var3);
               double var35 = var7 + var33 * 0.02 + (var32 ? 0.0 : 5.0);
               if (var9 == null || var35 < var9.cost) {
                  var9 = new Recovered_1n.Plan();
                  var9.against = var4;
                  var9.face = var5;
                  var9.ladder = var6;
                  var9.yaw = var29;
                  var9.pitch = var30;
                  var9.reachable = var32;
                  var9.cost = var35;
               }
            }
         }
      }

      return var9;
   }

   private static void keep(Recovered_1n.Plan[] var0, Recovered_1n.Plan var1, boolean var2) {
      int var3 = var2 ? 0 : 1;
      var0[var3] = better(var0[var3], var1);
   }

   private boolean wallFrom(
      ave var1,
      Recovered_1n.Plan[] var2,
      aui var3,
      aui var4,
      float var5,
      float var6,
      cj var7,
      cq var8,
      double var9,
      boolean var11,
      cj var12,
      aug var13,
      int var14,
      boolean var15,
      float var16
   ) {
      boolean var17 = false;

      for (cq var21 : new cq[]{cq.a, var8.e(), var8.f(), var8}) {
         cj var22 = var7.a(var21);
         if (support(var1, var22) && inReach(var3, var22, var21.d())) {
            Recovered_1n.Plan var23 = aimAt(var1, var4, var5, var6, var22, var21.d(), false, var9);
            if (var23 != null) {
               var23.late = var11;
               keep(var2, this.sticky(at(var23, var12, var13, var8, var14, var15, var16)), var15);
               var17 = true;
            }
         }
      }

      return var17;
   }

   private static Recovered_1n.Plan at(Recovered_1n.Plan var0, cj var1, aug var2, cq var3, int var4, boolean var5, float var6) {
      if (var0 != null) {
         var0.cell = var1;
         var0.at = var2;
         var0.side = var3;
         var0.k = var4;
         var0.low = var5;
         var0.after = var6;
      }

      return var0;
   }

   private Recovered_1n.Plan sticky(Recovered_1n.Plan var1) {
      if (var1 != null && this.lastAgainst != null && var1.against.equals(this.lastAgainst) && var1.face == this.lastFace) {
         var1.cost -= 2.0;
      }

      return var1;
   }

   private static Recovered_1n.Plan better(Recovered_1n.Plan var0, Recovered_1n.Plan var1) {
      if (var1 == null) {
         return var0;
      } else {
         return var0 != null && !(var1.cost < var0.cost) ? var0 : var1;
      }
   }

   private static int ladderTick(Recovered_1n.Plan var0) {
      return var0.late ? var0.k : var0.k - 1;
   }

   private int leadTicks(bew var1, Recovered_1n.Plan var2) {
      RotationManager var3 = RotationManager.get();
      float var4 = Math.max(1, this.turnSpeed.getInt(180)) * 0.85F;
      float var5 = Math.abs(ns.g(var2.yaw - var3.getSentYaw())) + Math.abs(var2.pitch - var3.getSentPitch());
      int var6 = (int)Math.ceil(var5 / var4);
      if (!var2.ladder) {
         var6 += 1 + (int)Math.ceil(90.0F / var4);
      }

      if (this.centerBlock.getBoolean() && var2.at != null && var2.cell != null) {
         double var7 = Math.max(
               Math.abs((var2.at.a + var2.at.d) / 2.0 - (var2.cell.n() + 0.5)), Math.abs((var2.at.c + var2.at.f) / 2.0 - (var2.cell.p() + 0.5))
            )
            - (var2.late ? 0.06500000000000002 : 0.075);
         if (var7 > 0.0) {
            var6 = Math.max(var6, centerTicks(var7, var1.aw() ? 0.026F : 0.02F));
         }
      }

      return var6 + 2;
   }

   private static int centerTicks(double var0, float var2) {
      double var3 = var2 * 0.7;
      double var5 = 0.0;
      double var7 = 0.0;

      for (int var9 = 1; var9 <= 40; var9++) {
         var5 += var3;
         var7 += var5;
         var5 *= 0.91;
         if (var7 >= var0) {
            return var9;
         }
      }

      return 40;
   }

   private float[] step(ave var1, float var2, float var3, float var4, float var5) {
      float var6 = ns.g(var2 - var4);
      float var7 = var3 - var5;
      float var8 = Math.abs(var6) + Math.abs(var7);
      float var9 = this.turnSpeed.getInt(180) * (1.0F - (float)Math.random() * 0.15F);
      float var10 = var8 > var9 && var8 > 0.0F ? var9 / var8 : 1.0F;
      float var11 = var1.t.a;
      float var12 = AngleUtils.quantize(var4 + var6 * var10, var4, var11, true);
      float var13 = AngleUtils.clampPitch(AngleUtils.quantize(var5 + var7 * var10, var5, var11, false));
      return new float[]{var12, var13};
   }

   private static boolean open(ave var0, cj var1) {
      afh var2 = var0.f.p(var1).c();
      return !(var2 instanceof ahv) && (var2.t() == arm.a || var2.a(var0.f, var1));
   }

   private static boolean support(ave var0, cj var1) {
      afh var2 = var0.f.p(var1).c();
      return var2.t() != arm.a && !var2.a(var0.f, var1) && !(var2 instanceof ahv) && !interactive(var2);
   }

   private static boolean interactive(afh var0) {
      return var0 instanceof afc
         || var0 instanceof afy
         || var0 instanceof afg
         || var0 instanceof agh
         || var0 instanceof akh
         || var0 instanceof agu
         || var0 instanceof afn
         || var0 instanceof ahu
         || var0 instanceof aez;
   }

   private static aui facePoint(cj var0, cq var1, double var2, double var4) {
      double var6 = var0.n() + 0.5 + var1.g() * 0.5;
      double var8 = var0.o() + 0.5 + var1.h() * 0.5;
      double var10 = var0.p() + 0.5 + var1.i() * 0.5;
      if (var1.k() == cq.a.b) {
         var6 = var0.n() + var2;
         var10 = var0.p() + var4;
      } else if (var1.k() == cq.a.a) {
         var8 = var0.o() + var2;
         var10 = var0.p() + var4;
      } else {
         var6 = var0.n() + var2;
         var8 = var0.o() + var4;
      }

      return new aui(var6, var8, var10);
   }

   private static auh trace(ave var0, aui var1, float var2, float var3) {
      float var4 = ns.b(-var2 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var5 = ns.a(-var2 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var6 = -ns.b(-var3 * (float) (Math.PI / 180.0));
      float var7 = ns.a(-var3 * (float) (Math.PI / 180.0));
      aui var8 = var1.b(var5 * var6 * 4.5, var7 * 4.5, var4 * var6 * 4.5);
      return var0.f.a(var1, var8, false, false, false);
   }

   private static boolean hits(auh var0, cj var1, cq var2) {
      return var0 != null && var0.a == auh.a.b && var1.equals(var0.a()) && var0.b == var2;
   }

   private boolean equip(ave var1, bew var2, boolean var3) {
      int var4 = var3 ? ladderSlot(var2) : wallSlot(var2);
      if (var4 < 0) {
         return false;
      }

      if (var2.bi.c != var4) {
         if (this.previousSlot == -1) {
            this.previousSlot = var2.bi.c;
         }

         var2.bi.c = var4;
         GameAccess.syncHeldItem(var1.c);
      }

      zx var5 = var2.bA();
      return var3 ? isLadder(var5) : wallBlock(var5);
   }

   private void restoreSlot(ave var1) {
      if (this.previousSlot >= 0 && this.previousSlot <= 8 && var1.h != null && var1.h.bi.c != this.previousSlot) {
         var1.h.bi.c = this.previousSlot;
         GameAccess.syncHeldItem(var1.c);
      }

      this.previousSlot = -1;
   }

   private static int ladderSlot(bew var0) {
      for (int var1 = 0; var1 < 9; var1++) {
         if (isLadder(var0.bi.a[var1])) {
            return var1;
         }
      }

      return -1;
   }

   private static int wallSlot(bew var0) {
      int var1 = -1;

      for (int var2 = 0; var2 < 9; var2++) {
         zx var3 = var0.bi.a[var2];
         if (wallBlock(var3) && (var1 < 0 || var3.b > var0.bi.a[var1].b)) {
            var1 = var2;
         }
      }

      return var1;
   }

   private static boolean isLadder(zx var0) {
      return var0 != null && var0.b > 0 && var0.b() instanceof yo && ((yo)var0.b()).d() == afi.au;
   }

   private static boolean wallBlock(zx var0) {
      if (var0 != null && var0.b > 0 && var0.b() instanceof yo) {
         afh var1 = ((yo)var0.b()).d();
         return var1.v() && !(var1 instanceof ake) && !(var1 instanceof agr) && !interactive(var1);
      } else {
         return false;
      }
   }

   private static final class Fall {
      final List<aug> starts = new ArrayList<>();
      float distance;
      double ground;
      float multiplier = 1.0F;

      private Fall() {
      }
   }

   private static final class Plan {
      cj against;
      cq face;
      boolean ladder;
      float yaw;
      float pitch;
      boolean reachable;
      boolean late;
      boolean low;
      float after;
      double cost;
      cj cell;
      aug at;
      cq side;
      int k;

      private Plan() {
      }
   }
}
