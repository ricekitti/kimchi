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
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_03839261;
import net.minecraft.unmapped.C_13709197;
import net.minecraft.unmapped.C_19120995;
import net.minecraft.unmapped.C_23969718;
import net.minecraft.unmapped.C_24654288;
import net.minecraft.unmapped.C_26934808;
import net.minecraft.unmapped.C_28786548;
import net.minecraft.unmapped.C_32594356;
import net.minecraft.unmapped.C_36401657;
import net.minecraft.unmapped.C_41649100;
import net.minecraft.unmapped.C_45510667;
import net.minecraft.unmapped.C_53524147;
import net.minecraft.unmapped.C_54206210;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_64041439;
import net.minecraft.unmapped.C_66522575;
import net.minecraft.unmapped.C_69835601;
import net.minecraft.unmapped.C_70629407;
import net.minecraft.unmapped.C_71827890;
import net.minecraft.unmapped.C_73452336;
import net.minecraft.unmapped.C_75957563;
import net.minecraft.unmapped.C_77418302;
import net.minecraft.unmapped.C_81592558;
import net.minecraft.unmapped.C_82690114;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_89604096;
import net.minecraft.unmapped.C_94584382;
import net.minecraft.unmapped.C_24654288.C_25850426;
import net.minecraft.unmapped.C_28786548.C_08529626;
import org.lwjgl.input.Mouse;

public final class Recovered_1o extends Mod {
   private static final double REACH = 4.5;
   private static final int LOOKAHEAD = 100;
   private static final double[] POINTS = new double[]{0.5, 0.3, 0.7, 0.85, 0.15};
   private static final C_28786548[] SIDES = new C_28786548[]{C_28786548.f_85894169, C_28786548.f_69435489, C_28786548.f_22873477, C_28786548.f_13837784};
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
   private C_32594356 placedCell;
   private C_28786548 placedSide;
   private int previousSlot = -1;
   private boolean startedHolding;
   private boolean falling;
   private boolean holdKeys;
   private C_32594356 steerCell;
   private C_82690114 steerAt;
   private C_28786548 steerSide;
   private boolean steerLate;
   private C_32594356 lastAgainst;
   private C_28786548 lastFace;
   private int userClickTick = Integer.MIN_VALUE;
   private float fallBase;
   private String planWhy = "";
   private String simWhy = "";
   private String lastTraced = "";
   private C_64041439 lastWorld;
   private double lastX;
   private double lastY;
   private double lastZ;

   public Recovered_1o(Configuration var1) {
      super(
         var1,
         S.d("vGUrIwQgDxsdggj2Nw9dpHk6lOUzfw==", -1742463727),
         S.d("P6IcTDmbjNnHgOIH", 916114671),
         S.d("W8tfzOEC6ARactDcjRE47q7IqW2Iv8hOiaHFjEmEwop/Rd9GdaMho9j/IRqS9QJXGZAulDsQ/T6T+fCuqs6C0ZYKV+U3MH7ODvKsKQiogFPQhPCHWP1a8d3B29ER8sj9", -236928385)
      );
      this.damageOver = this.num(
         S.d("1VH/Rfa8A8M=", 906478642),
         S.d("oGhyAO5xkAzDv9GbhLPEzz1j+vCViQ==", -1582016746),
         2,
         0,
         20,
         S.d("/aSm71MH", 1592001499),
         S.d(
            "H9AVcU2LOP0e491AJJ5YipRpVHeWn6r0Ycy7u06+T96U/OPrcYReBq3s4Y9nNQlzfGMwkoBjW76rb82SDuwFvOD0bF6IL4l8V898CSd9Wz6yiHKhkojkdQ0332TynebeRnuuX48fXDf0PLkpIpWuWhEjaIktQtLvFChCVu/w052Veot/GdQpJYYz4ChXjUuHzoCyZARD3bF8QuYPWljkAHMzmMliqoTjo+HO9mW1RMhRW/8cNH/y+7FvwPiTWlFqPNhxYM+XQxB1jF6aajZhL03plJWdmLoCGfS1/9uOrPdM1bT8YabSKaZn",
            -880431631
         )
      );
      var1.getCategory(this.cat).remove(S.d("asKUfA/GoCwWzn8RCSmJig==", 1785483851));
      this.onlyHolding = this.bool(
         S.d("Oe/CJep7fcs=", -78288998),
         S.d("od0ePGyzuQloN3J9wRa06u/JhHYdu/4qFh5ZFYR5sUSmm4dKPYM=", -2133327333),
         false,
         S.d("jPjHWvFMMoivcZuWqAIOLEa1NRu1RmsJ8nBFI/mKL92ZXaPEE84jZf1Y3uSMfbUbb+p8KDAG5G1n8nOfcX9nzLydF9jVIXSltG50Wc8hTI0QvR89kBF83/rxHOEpkyawAOU=", -73323089)
      );
      this.onlyRightClick = this.bool(
         S.d("XYaQYzsZTcE=", 1721738596),
         S.d("OBa3P038AAhCDgy6NQgyqrtiZnU3RDQ319cQdkz9dYCxd6olUmSQAtcw67gceCuS", 1996988942),
         false,
         S.d(
            "muXMNEQyVSNYXfMQzBQRHbopRUQFlIpJIH+7vH/NZ7CMG7+vnO9Tr2O3EDqIsiGGaRm4PAdEH2g2GCMjwK/kM70ok7Kk/fCZyJBP2uEP6fH7rZnxPKzfnAvxNEglQBnGt20M1Ej9CGOvymtymbTxP4pIeMN5yKEZWyxsDW8+ee0WnQ==",
            -1511438251
         )
      );
      this.buildWall = this.bool(
         S.d("k+WjZRVEkaBG82S9tXA=", 634997558),
         S.d("ZkI58lGdCWzqe1ygFRWlIYapUug7S0eU", 511868848),
         true,
         S.d(
            "y1QsmOmjT8i25y4qFRYVqLNplG8yVjsLcgo3VxEgns/KZUVdgSYt278Zm9IJh6EJ+pxGhrV9zdUQvw4f+hy5Bh0aooNoBymwvgV/1JTekODn/2ruwW46u450Wa2zoJh2DUcx5xNFKt4e8dArYU7reVn0W8f2dPbxUYqDL6tLo5YYqmzSRhl/rlo2szLczDk5qeGdkIoQmfIQ6na7md2dZGx2Bi0=",
            136397763
         )
      );
      this.turnSpeed = this.num(
         S.d("6hObchq9AchqUqrEhPY=", 120389344),
         S.d("7P9Ao+KK/8Im/lKcf4YmVqA0VRs=", 667674913),
         180,
         30,
         180,
         S.d("S3o=", -2064563515),
         S.d("SUSyaQRCiCkrl5HJtcuSBQcQ2zuZwQsdbmMmUdhlnOpLwQu+nop5QniROQZOcMwWhhq6QKTNMDUgU0lXjv9gQBIq", -948713996)
      );
      this.switchBack = this.bool(
         S.d("jn3RqRgOwj1HV1ssoEU=", 1822325107),
         S.d("deXuFx1tORgHeTEXlk2O5FgKZ5KiyQ==", -753824053),
         true,
         S.d("E3OJMcZXY8XGgFxci2/D2LEP1ORghSSs7us89lQK8fhl+eR63OZIp69owBXYEFU5fsj0os5M+B3svjMW4KPKy7MkxSI82R0WSO3tvoAHXCU=", 890895468)
      );
      this.centerBlock = this.bool(
         S.d("cJSVhny8n0r1QvxWGlc=", 132500489),
         S.d("pL8rxME01Vv1u1HAr1WyS9iuhL8A75RkoI8Su0yX", -580206049),
         true,
         S.d(
            "IYFRj/J+JRh9Vi7XOcTaCd7MSpQ6z9jBLy0r0gW3ndFjHlqlqtcMK0RqIKkrbDmQIQdyGkuNTZC6Qyv4sJNIjP2R13eg5BKR6r+5lvAzVpzuUwN4UnabEK6u8dGqTE8sMjSLgZmq6azwqOGrKoaD+QM34O8cqIAcZ2b79TuYZ36VulQFYBxJex7lhtFobEiChfdP5IgG19xqX8chAcPWzypP8uOJjzGXFk7+Wwv7kRD+CmKgWYTYyRSH3YdzLjKm",
            -1926313416
         )
      );
      Claims.register(
         this,
         93,
         new Claims.Holder() {
            @Override
            public boolean holds(Claims.Resource var1) {
               return var1 == Claims.Resource.CLICKS
                  ? Recovered_1o.this.working || Recovered_1o.this.claimNext || Recovered_1o.this.returning
                  : (Recovered_1o.this.working || Recovered_1o.this.claimNext) && (var1 == Claims.Resource.LOOK || var1 == Claims.Resource.SLOT);
            }
         }
      );
   }

   @Override
   protected void onDisable() {
      this.endFall(Minecraft.m_20213497());
      this.working = false;
      this.returning = false;
   }

   @Override
   protected boolean onUseClick(Minecraft var1) {
      this.userClickTick = var1.f_28396371.f_41909716;
      return false;
   }

   @Override
   protected boolean onAttackClick(Minecraft var1) {
      this.userClickTick = var1.f_28396371.f_41909716;
      return false;
   }

   private static boolean holdingUse(Minecraft var0) {
      return var0.f_92501186 && (var0.f_58088711.f_49149367.m_70603120() || Mouse.isButtonDown(1));
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.f_28396371 && var2.f_26407825 != null) {
         this.working = false;
         this.holdKeys = false;
         this.steerCell = null;
         this.steerAt = null;
         this.steerSide = null;
         this.steerLate = false;
         if (!this.on()) {
            this.claimNext = false;
         } else {
            C_57778754 var3 = var2.f_28396371;
            this.noteTeleport(var2, var3);
            if (!var3.f_47825615 && !var3.m_05676876() && !var3.m_26067036() && !var3.m_16897760()) {
               if (!this.falling) {
                  this.falling = true;
                  this.startedHolding = isLadder(var3.m_68650840());
               }

               if (var2.f_70816363 == null
                  && !var3.f_77844715.f_77637162
                  && var3.f_03824457 == null
                  && !Mods.on(Recovered_6.class)
                  && (!this.onlyHolding.getBoolean() || this.startedHolding)
                  && (!this.onlyRightClick.getBoolean() || holdingUse(var2))) {
                  if (this.placedCell == null && var3.f_80036488 - this.fallBase < 3.0F) {
                     this.claimNext = false;
                     this.turnBack(var2, var3);
                  } else if (this.placedCell != null && this.followLadder(var2, var3)) {
                     this.holdKeys = true;
                     this.turnBack(var2, var3);
                  } else {
                     boolean var4 = this.engaged || this.claimNext;
                     this.holdKeys = this.engaged;
                     if (!var4) {
                        Recovered_1o.Fall var5 = this.simulate(var2, var3, false, Integer.MAX_VALUE);
                        if (var5 == null || !this.harmful(var3, var5)) {
                           this.trace(
                              var5 == null
                                 ? S.d("FBPZ4C/IM3IHAwMm1F+jsTPhh2Tzs+5dDjLKEt0Zq/s=", 1617292471) + this.simWhy
                                 : S.d(
                                    "wgIObXCyDAEmGtte1w3LV6xxFQefghgJzjVU0MBs0qoOQBDedCtcoRUw7pRwOaLAb1H23jZSvybDltzRS827I46fj36O5qWAHXxwgysnbbrA6p4Pkew=",
                                    1673998874
                                 )
                           );
                           this.claimNext = false;
                           this.turnBack(var2, var3);
                           return;
                        }
                     }

                     Recovered_1o.Plan var8 = this.plan(var2, var3, 0);
                     if (var8 == null) {
                        this.trace(this.planWhy);
                        this.claimNext = false;
                        this.turnBack(var2, var3);
                     } else {
                        if (!this.engaged && !this.claimNext && ladderTick(var8) > this.leadTicks(var3, var8)) {
                           if (ladderTick(var8) > this.leadTicks(var3, var8) + 1) {
                              this.trace(
                                 this.planWhy
                                    + S.d("7ilzzQSHsr9S5OEv10p4j9ehoYc9qdHWh0jAFUUzDSv9atWySPvQYXSN+zsb6kr+NBWejk3OOf3AmQ==", -1418371202)
                                    + var8.k
                                    + S.d("eecL+Go6XMRIiq3KGD99pfxxzgPCpIp4zuQQ422HxaQUdq0NWg0PT56a+E0ZOg==", 1361005620)
                                    + this.leadTicks(var3, var8)
                              );
                              this.turnBack(var2, var3);
                              return;
                           }

                           String var6 = this.planWhy;
                           Recovered_1o.Plan var7 = var3.f_21699669 == 0.0F && var3.f_33223369 == 0.0F ? var8 : this.plan(var2, var3, 1);
                           this.planWhy = var6;
                           if (var7 != null && (var7.low || !var8.low && var7.after <= var8.after) && ladderTick(var7) - 1 >= this.leadTicks(var3, var7)) {
                              this.trace(
                                 this.planWhy
                                    + S.d("n60Njh/GvU6jUJ0iOBOZGNDjAUwesNPvK8n5pAFCL1Q3o6ZBjwtKZODWIJZG6Uj0z30jVwc2+Ge4yw==", -1691559591)
                                    + var8.k
                                    + S.d("EaAP6cGPc4gAmR7Xe5zS3NUrO1qTBQv1uRf/fsh+MA+IHtIs4sX7fwO2Zbtm9A==", -1418133583)
                                    + this.leadTicks(var3, var8)
                              );
                              this.turnBack(var2, var3);
                              return;
                           }

                           this.trace(
                              S.d(
                                    "AoNoAilRBd9d6F7T4kVwxYqgiwh3HfmxeZxe0rD6FtAwGRZ1srgT0vedr67GyRY7Y7rKP4RPGDClzLCo5Z/DoNyfUFn3bUsCNZRLyjIqnBuYWLk8Qg3xx1f/ycip71PaSJvcdI/RgmVRhuMKhJWoryye2wZaFli9",
                                    -1180251604
                                 )
                                 + (
                                    var7 == null
                                       ? S.d("/2DhF2keFTJ7k36A5lXXUHJE", -80469316)
                                       : S.d("AOVlLnGn6QGfwIf6Svmtu6fnzI0Qu/QSiO2BpkaOCAyH/Jmj", 1593426481)
                                          + var7.k
                                          + S.d("W8KAn5bHJlLNR+t7CTaR3b2AzGXNAYtXzsBRRPDHtOmXs6Bp1E7Vig4z6mgKgQ==", -413449517)
                                          + this.leadTicks(var3, var7)
                                 )
                                 + S.d("2d4=", 1621640566)
                           );
                        }

                        this.trace(
                           this.planWhy
                              + S.d("2D0lWuRCDPsHdKb0gJ7R8pytQ+/oqg==", 1336980893)
                              + (var8.ladder ? S.d("jAe3wd7BUuT4yPLy", 93178663) : S.d("w+dFDzBS5PX4GWzHBllE23Dsp4Y=", 1032787777))
                              + (
                                 var8.late
                                    ? S.d(
                                       "oH7G/Z6IAi73JvBWA+a9mP/Ao6nwq3sqTsmSst1q4iLj8ZXSpdbqZIca6EHl84U+qvW/WmB3LX3JWidVXwOdA7mqi/GMyn2svG8W8k3yFbARnw/jl8G78nrkU06+c1ILZUKQjCPxckw=",
                                       1069027153
                                    )
                                    : ""
                              )
                              + S.d("rltWhbgmUwI=", 1428711771)
                              + var8.cell
                              + S.d("RmAioVGFl5M=", 1162309435)
                              + var8.k
                              + S.d("JC2GKzEQ5WxbXhoD", 272326139)
                              + (
                                 var8.reachable
                                    ? ""
                                    : S.d("7d5czgcSJY/DAXXteBkk94Sd5dHbLmv/uCK0daffluAz6QCBHKVEy0AyoppK4JOEmwjrxT8wHkdhoAmDZG0W+JZEQIE=", -2105795698)
                              )
                        );
                        RotationManager var9 = RotationManager.get();
                        if (!this.engaged && !this.claimNext && (this.userClickTick == var3.f_41909716 || var9.isActive() && !var9.isOwner(this))) {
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
                              u.ensurePlaced();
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

   private void click(Minecraft var1, C_57778754 var2, Recovered_1o.Plan var3, float[] var4) {
      if (var3.reachable) {
         C_24654288 var5 = trace(var1, var2.m_53162711(1.0F), var4[0], var4[1]);
         if (!hits(var5, var3.against, var3.face)) {
            this.trace(S.d("j2qve+MgE3DPD1ZguR/QC2vmcAk2EcCLBlcJKLq9BN5cTkMys2YR0TfBuFWa24pTdP81SQ0ebG6XpZ6xUfmwEuJ1eZxOdzmXwr1J+RDpEHcboObl", 257494100));
         } else {
            C_32594356 var6 = var3.against.m_39481470(var3.face);
            C_82690114 var7 = var2.m_41837471();
            if (!var7.m_39770760(new C_82690114(var6, var6.m_78204897(1, 1, 1))) || var3.ladder && clearOfPlates(var7, var6)) {
               if (var2.m_14571956()) {
                  var1.f_17639899.m_19215196(var2);
               } else if (GameAccess.hittingBlock(var1.f_17639899)) {
                  var1.f_17639899.m_43278352();
               } else if (this.equip(var1, var2, var3.ladder)) {
                  u.notePlacementLook(var4[0], var4[1]);
                  boolean var8 = var1.f_17639899.m_10759796(var2, var1.f_26407825, var2.m_68650840(), var3.against, var3.face, var5.f_94083482);
                  this.trace(
                     (var3.ladder ? S.d("/AQs8AbcMKIT7o58", 275304010) : S.d("t5Hb6RMA8eA=", 1952215587))
                        + (
                           var8
                              ? S.d("tSYFB8gfJ8DTBtV09MDRikUaVQG5aQ==", 1407007604)
                              : S.d("ONKkeQxqP0ErMYa0BFTYT7BXpOR3SczFpAToOCqEXYOwXRp9bR/jUez+Icg=", 90382188)
                        )
                        + var6
                  );
                  if (var8) {
                     var2.m_68509015();
                     PlaceWatch.placed(S.d("oWIcED/jrIjNdIN9Ju6nqcSnfUpb6A==", -910923350), var6);
                     if (var3.ladder && var1.f_26407825.m_77852500(var6).m_41958956() == C_53524147.f_29789050) {
                        this.placedCell = var6;
                        this.placedSide = var3.side;
                     }
                  }
               }
            } else {
               this.trace(
                  S.d("cAtYtlWNn2zcFjawImJXf+BYUhNmuWHj73aWGvWHuiGZ+C7Y8FM2n2suxoskwNtkRxMHZ9S+i8OohkzR3M5cSp+6", -748597029)
                     + (var3.ladder ? S.d("hKyWDFvpTLpk+iclCiKfvARBm71TiANoKtPR/FwAyNMRXTSkfpfZNaUot3cK/NhE", 1726408965) : "")
               );
            }
         }
      }
   }

   private boolean followLadder(Minecraft var1, C_57778754 var2) {
      if (var1.f_26407825.m_77852500(this.placedCell).m_41958956() != C_53524147.f_29789050) {
         this.placedCell = null;
         return false;
      }

      Recovered_1o.Fall var3 = this.simulate(var1, var2, true, 0);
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
   protected void onInput(C_54206210 var1) {
      Minecraft var2 = Minecraft.m_20213497();
      C_32594356 var3 = this.steerCell;
      C_82690114 var4 = this.steerAt;
      C_28786548 var5 = this.steerSide;
      if (var2.f_28396371 != null && !var2.f_28396371.f_47825615) {
         if (var3 != null && var4 != null && var5 != null) {
            double var6 = var3.m_32364273() + 0.5 - (var4.f_87518512 + var4.f_89130367) / 2.0;
            double var8 = var3.m_23514936() + 0.5 - (var4.f_85940458 + var4.f_24562106) / 2.0;
            double var10 = -(var6 * var5.m_48689500() + var8 * var5.m_22521050());
            double var12 = var5.m_25426570() == C_08529626.f_01109032 ? var8 : var6;
            if (this.steerLate
               ? !(Math.abs(var6) < 0.06000000000000002) || !(Math.abs(var8) < 0.06000000000000002)
               : !(var10 < 0.05) || !(var10 > -0.12) || !(Math.abs(var12) < 0.12)) {
               float var14 = var2.f_28396371.f_80130373 * (float) Math.PI / 180.0F;
               double var15 = C_45510667.m_61414107(var14);
               double var17 = C_45510667.m_64246150(var14);
               double var19 = -var6 * var15 + var8 * var17;
               double var21 = var6 * var17 + var8 * var15;
               double var23 = Math.max(Math.abs(var19), Math.abs(var21));
               var1.f_81168741 = Math.abs(var19) > var23 * 0.35 ? (float)Math.signum(var19) : 0.0F;
               var1.f_54482307 = Math.abs(var21) > var23 * 0.35 ? (float)Math.signum(var21) : 0.0F;
            } else {
               this.letGo(var1);
            }
         } else {
            this.letGo(var1);
         }
      }
   }

   private void letGo(C_54206210 var1) {
      if (this.holdKeys) {
         var1.f_81168741 = 0.0F;
         var1.f_54482307 = 0.0F;
      }
   }

   private static boolean clearOfPlates(C_82690114 var0, C_32594356 var1) {
      return var0.f_87518512 >= var1.m_32364273() + 0.125
         && var0.f_89130367 <= var1.m_32364273() + 1.0 - 0.125
         && var0.f_85940458 >= var1.m_23514936() + 0.125
         && var0.f_24562106 <= var1.m_23514936() + 1.0 - 0.125;
   }

   private void trace(String var1) {
      if (CombatTrace.on() && var1 != null && !var1.equals(this.lastTraced)) {
         this.lastTraced = var1;
         CombatTrace.event(S.d("mgx4L0/lMu12T3L4NAA=", 1322115401) + var1);
      }
   }

   private void endFall(Minecraft var1) {
      if (this.falling) {
         this.trace(S.d("cLeCA/d9EGw4Dl9bbg9pc3KL", -1893389750));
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

   private void noteTeleport(Minecraft var1, C_57778754 var2) {
      if (this.lastWorld == var1.f_26407825) {
         double var3 = var2.f_78826675 - this.lastX;
         double var5 = var2.f_31030949 - this.lastY;
         double var7 = var2.f_97691941 - this.lastZ;
         if (var3 * var3 + var5 * var5 + var7 * var7 > 25.0) {
            this.fallBase = var2.f_80036488;
         }
      } else {
         this.fallBase = 0.0F;
      }

      this.lastWorld = var1.f_26407825;
      this.lastX = var2.f_78826675;
      this.lastY = var2.f_31030949;
      this.lastZ = var2.f_97691941;
   }

   private void turnBack(Minecraft var1, C_57778754 var2) {
      if (this.returning) {
         RotationManager var3 = RotationManager.get();
         float var4 = var3.getSentYaw();
         float var5 = var3.getSentPitch();
         float var6 = var2.f_80130373 - var4;
         float var7 = var2.f_03549461 - var5;
         if (!(Math.abs(var6) + Math.abs(var7) < 2.0F) && !var3.takenOver(this)) {
            float var8 = this.turnSpeed.getInt(180) * (1.0F - (float)Math.random() * 0.15F);
            float var9 = Math.abs(var6) + Math.abs(var7);
            float var10 = var9 > var8 ? var8 / var9 : 1.0F;
            float var11 = var1.f_58088711.f_92231362;
            float var12 = AngleUtils.quantize(var4 + var6 * var10, var4, var11, true);
            float var13 = AngleUtils.clampPitch(AngleUtils.quantize(var5 + var7 * var10, var5, var11, false));
            if (var3.aim(this, 10, var12, var13, true)) {
               u.ensurePlaced();
            }
         } else {
            this.returning = false;
         }
      }
   }

   private Recovered_1o.Fall simulate(Minecraft var1, C_57778754 var2, boolean var3, int var4) {
      this.simWhy = S.d("C5CFGmroSQwYhS3PfBeT16NuqbTZ7hV6xSifRxacrvJIO8Ib+ziA+Qe9dp4UxGWC7gD5alKvPMWFw6XvRS8=", 284056971);
      Recovered_1o.Fall var5 = new Recovered_1o.Fall();
      C_82690114 var6 = var2.m_41837471();
      double var7 = var2.f_24826402;
      double var9 = var2.f_35148123;
      double var11 = var2.f_21201587;
      float var13 = Math.max(0.0F, var2.f_80036488 - this.fallBase);
      float var14 = var2.f_33223369;
      float var15 = var2.f_21699669;
      float var16 = var2.m_27780286() ? 0.026F : 0.02F;
      float var17 = RotationManager.get().lastMoveYaw(var2.f_80130373) * (float) Math.PI / 180.0F;
      float var18 = C_45510667.m_61414107(var17);
      float var19 = C_45510667.m_64246150(var17);

      for (int var20 = 0; var20 < 100; var20++) {
         var5.starts.add(var6);
         if (var20 > 0 && !var3 && atLadder(var1, var6)) {
            this.simWhy = S.d("zlZ9WUYMPc0FuQVVlFUob31nOE35mZGslMycj5qiWyXzOxGjtRRhkyQrX6SGgiPrzavzrlcUSPO9JWnEnA8=", 1881613000);
            return null;
         }

         float var21 = var14 * var14 + var15 * var15;
         if (var20 < var4 && var21 >= 1.0E-4F) {
            var21 = Math.max(1.0F, C_45510667.m_51290972(var21));
            float var22 = var14 * var16 / var21;
            float var23 = var15 * var16 / var21;
            var7 += var22 * var19 - var23 * var18;
            var11 += var23 * var19 + var22 * var18;
         }

         C_82690114 var35 = var6;
         List var36 = var1.f_26407825.m_96987242(var2, var6.m_92810883(var7, var9, var11));
         double var24 = var9;

         for (C_82690114 var27 : var36) {
            var24 = var27.m_08070438(var6, var24);
         }

         var6 = var6.m_64578311(0.0, var24, 0.0);
         double var37 = var7;

         for (C_82690114 var29 : var36) {
            var37 = var29.m_02398608(var6, var37);
         }

         var6 = var6.m_64578311(var37, 0.0, 0.0);
         double var38 = var11;

         for (C_82690114 var31 : var36) {
            var38 = var31.m_03668526(var6, var38);
         }

         var6 = var6.m_64578311(0.0, 0.0, var38);
         C_82690114 var39 = new C_82690114(
               Math.min(var35.f_87518512, var6.f_87518512),
               Math.min(var35.f_80314167, var6.f_80314167),
               Math.min(var35.f_85940458, var6.f_85940458),
               Math.max(var35.f_89130367, var6.f_89130367),
               Math.max(var35.f_98553650, var6.f_98553650),
               Math.max(var35.f_24562106, var6.f_24562106)
            )
            .m_06884845(0.001, 0.001, 0.001);
         if (var1.f_26407825.m_03186652(var39, C_89604096.f_99458234) || var1.f_26407825.m_03186652(var39, C_89604096.f_39748349)) {
            this.simWhy = S.d("3z+M9TNryZl1hbfk+Vw/Irk6xb7rH8+AP9F80+zJznpCMFAXTIAUmzK8EJQoFfMr1Qw0516JUEbH9RPZFeY=", 975582986);
            return null;
         }

         if (var9 < 0.0 && var24 != var9) {
            C_81592558 var40 = var1.f_26407825
               .m_77852500(
                  new C_32594356(
                     C_45510667.m_80489169((var6.f_87518512 + var6.f_89130367) / 2.0),
                     C_45510667.m_80489169(var6.f_80314167 - 0.2),
                     C_45510667.m_80489169((var6.f_85940458 + var6.f_24562106) / 2.0)
                  )
               )
               .m_41958956();
            if (var40 == C_53524147.f_53963839 && !var2.m_40164672()) {
               this.simWhy = S.d("5BB8TVYpR1RZBX1zB3+wxRAtd6X9AsOMQm4Y/VG4RyLrsgyWRjOcEli+KB/6+wSnxCM=", 2075486348);
               return null;
            }

            if (var40 == C_53524147.f_84539217) {
               var5.multiplier = 0.2F;
            }

            var5.distance = var13;
            var5.ground = var6.f_80314167;
            return var5;
         }

         if (var24 < 0.0) {
            var13 -= (float)var24;
         }

         if (var6.f_80314167 < 0.0) {
            this.simWhy = S.d("4Sn6nLFHumvdjNp3d3C3IDzj87+NirQSb+vf2tHAP9tzMj9HUKQV/wR4hho=", -253389430);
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

   private static boolean atLadder(Minecraft var0, C_82690114 var1) {
      C_81592558 var2 = var0.f_26407825.m_77852500(feetCell(var1)).m_41958956();
      return var2 == C_53524147.f_29789050 || var2 == C_53524147.f_30632547;
   }

   private static C_32594356 feetCell(C_82690114 var0) {
      return new C_32594356(
         C_45510667.m_80489169((var0.f_87518512 + var0.f_89130367) / 2.0),
         C_45510667.m_80489169(var0.f_80314167),
         C_45510667.m_80489169((var0.f_85940458 + var0.f_24562106) / 2.0)
      );
   }

   private Recovered_1o.Plan plan(Minecraft var1, C_57778754 var2, int var3) {
      if (ladderSlot(var2) < 0) {
         this.planWhy = S.d("IocbtnGubZpvbuQhyt0dJ/WpkC7WBiAi3cu8oIut/IVlehOXOHpf0ltLdXDKeAtu", 1520636392);
         return null;
      }

      Recovered_1o.Fall var4 = this.simulate(var1, var2, false, var3);
      if (var4 == null) {
         this.planWhy = this.simWhy;
         return null;
      }

      float[] var5 = FallDamage.of(var2, var4.distance, var4.multiplier);
      float var6 = var2.m_09697920() + var2.m_25185826();
      double var7 = Math.max(0, this.damageOver.getInt(2));
      if (!(var5[1] <= 0.0F) && (!(var5[1] <= var7) || !(var5[1] < var6))) {
         int var9 = 0;
         int var10 = 0;
         int var11 = 0;
         int var12 = 0;
         int var13 = 0;
         int var14 = var2.m_27258118(C_26934808.f_92758341) ? var2.m_71815087(C_26934808.f_92758341).m_93377630() + 1 : 0;
         boolean var15 = this.buildWall.getBoolean() && wallSlot(var2) >= 0;
         C_82690114 var16 = var2.m_41837471();
         C_94584382 var17 = var2.m_53162711(1.0F);
         float var18 = var2.m_75246573();
         float var19 = RotationManager.get().getSentYaw();
         float var20 = RotationManager.get().getSentPitch();
         Recovered_1o.Plan[] var21 = new Recovered_1o.Plan[2];
         HashSet var22 = new HashSet();
         ArrayList var23 = new ArrayList();
         if (var2.f_35148123 < 0.0) {
            var22.add(feetCell(var4.starts.get(0)));
            var23.add(0);
         }

         for (int var24 = 1; var24 < var4.starts.size(); var24++) {
            if (!(var4.starts.get(var24).f_80314167 >= var4.starts.get(var24 - 1).f_80314167) && var22.add(feetCell(var4.starts.get(var24)))) {
               var23.add(var24);
            }
         }

         for (int var54 = var23.size() - 1; var54 >= 0; var54--) {
            int var25 = (Integer)var23.get(var54);
            C_82690114 var26 = var4.starts.get(var25);
            C_32594356 var27 = feetCell(var26);
            double var28 = var26.f_80314167 - var4.ground;
            if (!(var28 < 0.0) && open(var1, var27)) {
               float var30 = FallDamage.of(var2, (float)var28, var4.multiplier)[1];
               if (!(var30 >= var6)) {
                  boolean var31 = var30 <= var7;
                  if (!var31 && (var21[0] != null || var21[1] != null)) {
                     break;
                  }

                  double var32 = Math.max(
                     Math.abs((var26.f_87518512 + var26.f_89130367) / 2.0 - (var27.m_32364273() + 0.5)),
                     Math.abs((var26.f_85940458 + var26.f_24562106) / 2.0 - (var27.m_23514936() + 0.5))
                  );
                  double var34 = var28 <= 3.0 + var14 ? 0.0 : var30 * 4.0;
                  if (var31) {
                     var9++;
                  }

                  float var36 = var2.m_27780286() ? 0.026F : 0.02F;
                  C_94584382 var37 = var25 >= 1 ? eyesAt(var4.starts.get(var25 - 1), var18) : null;
                  C_94584382 var38 = eyesAt(var26, var18);
                  double var39 = var32 - 0.06500000000000002;
                  boolean var41 = var39 <= 0.0 || var25 >= 2 && this.centerBlock.getBoolean() && centerTicks(var39, var36) <= var25 - 1;

                  for (C_28786548 var45 : SIDES) {
                     C_32594356 var46 = var27.m_39481470(var45);
                     C_28786548 var47 = var45.m_12506097();
                     boolean var48 = var25 >= 1 && !ladderBlocked(var4, var25, var27, var45, var16, this.centerBlock.getBoolean(), var36);
                     if (!var48 && !var41) {
                        var10++;
                     } else {
                        C_81592558 var49 = var1.f_26407825.m_77852500(var46).m_41958956();
                        double var50 = var34 + var25 * 0.05 + var32 * 3.0;
                        if (var49.m_64429939() && support(var1, var46)) {
                           Recovered_1o.Plan var57 = null;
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
                        } else if (var15
                           && var25 >= 1
                           && open(var1, var46)
                           && !inTheWay(var4, var4.starts.size(), new C_82690114(var46, var46.m_78204897(1, 1, 1)))) {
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

         Recovered_1o.Plan var55 = var21[0];
         Recovered_1o.Plan var56 = var21[1];
         if (var55 == null && var56 != null) {
            this.planWhy = S.d(
               "UxbmR+u/tpYwSrrJYPTSahNJPMZigplTjexlvGQEblkc+aKV8glH8YrgKEG0Jdz6qRXNUYbiiCdKXFqvU+040AB7A7I8ZX5t2cO0kfP/ymJZHHlpPPNyRu762gP5JI0drD3PoHnaUiA2f6zG8fSB2PnIi/9MexlzModBTlq6ReTcYEVL",
               1212051950
            );
            return var56;
         } else {
            this.planWhy = var55 != null
               ? S.d("8NLH9waZgJJ6u6IZ9D4LjtWbqOA=", -654167962)
               : S.d("WmHxqicsioQn+s44Rxbi4mcvraGHIRcw7p1cXtn4l2Y=", 216785098)
                  + var9
                  + S.d("ShJk0FpOHA6BBKQPyDlA627OphD/e7LfceM5sC4t4/PJAP7yGAKtf68BWrc/+PqYHDb87mb4thIyJhgjRn0CcqvfdRE=", 2081394104)
                  + var10
                  + S.d("ivH0Cp2h5JcUdP8DvKLIMcZaDlN0fxOtAOT4qZs9", -159522028)
                  + var11
                  + S.d("vNVNlh22brdTaPyk87fX1t1I763A3LC9G7pmCnEGdg6d43GA6S7/WJyTO2wwVkh4M2iz54eq6gYLTnl0eFaPt1eu", -336246033)
                  + var12
                  + S.d("wQyZKCl6HrYsUcSj6F+hoJvkTJUIGKlyZa9oZ7zmUsd8aBOs8YIZHY9pWWvfhX1FPcixSju2DdiK8D7TmJYgKrmnHwSChsA6/40fJ8G+", -799796510)
                  + var13
                  + S.d("eYBfWO2McIIaI/P7OLFLr1+ORaKPHr9ycYOgWv2pZ4FCxkA1phGfYWSyjVPYTuJH", -383625360)
                  + String.format(Locale.ROOT, S.d("wcXB1+9+4gM=", -589060905), var4.starts.get(var4.starts.size() - 1).f_80314167 - var4.ground)
                  + S.d(
                     "HgyGhIJxuQDMnvG3DjPy8vyzXmVASvd0A4vA31C3cL3AHG8UZC2+ofxfPv+zYvGlEA8wPh9W9AsH0HVzHo8VSEiCf+0gupiTEJgtQsIlKtgkS7WwbUrL8v0ENG8xYlPs3yFMPMCSs5UQDIF1R17btdDBgx71tUz6XHdTrJOyvmMffgtkPfu7GrLtBC7iveyXcXzuhdoxrvnoNiIm",
                     1113013621
                  )
                  + Math.round(var4.distance)
                  + S.d("3T35Mn718Y/YpYMwZS+s1hmTPO4Qzmp3jQZd71VH", -871680634)
                  + String.format(Locale.ROOT, S.d("Uxmmfr5iiE8=", -1411976991), -var2.f_35148123)
                  + S.d("poQ9XC5Z6yqmMPhp", 702806834);
            return var55;
         }
      } else {
         this.planWhy = S.d("uQR0B0MWT9FRbCE3kKjK39GPdvI=", -1118050924)
            + Math.round(var4.distance)
            + S.d("sPTBCAyQp7sMQ/zuwBvhHOEyinMnnInX0jtpXZNi77HY0M/hs75JGO1pdlE=", -742383966)
            + var5[1]
            + S.d("1DmHqLs5dDj74xc7aDNgsKhVXIBOHg+lIKGI8nwEf1ZQOF2QQTleSbdjZSn1+ge+NOU=", 399569959);
         return null;
      }
   }

   private boolean harmful(C_57778754 var1, Recovered_1o.Fall var2) {
      float var3 = FallDamage.of(var1, var2.distance, var2.multiplier)[1];
      float var4 = var1.m_09697920() + var1.m_25185826();
      return var3 > 0.0F && (var3 > Math.max(0, this.damageOver.getInt(2)) || var3 >= var4);
   }

   private static C_94584382 eyesAt(C_82690114 var0, float var1) {
      return new C_94584382((var0.f_87518512 + var0.f_89130367) / 2.0, var0.f_80314167 + var1, (var0.f_85940458 + var0.f_24562106) / 2.0);
   }

   private static boolean inReach(C_94584382 var0, C_32594356 var1, C_28786548 var2) {
      for (double var6 : POINTS) {
         for (double var11 : POINTS) {
            if (facePoint(var1, var2, var6, var11).m_07468360(var0) <= 20.25) {
               return true;
            }
         }
      }

      return false;
   }

   private static boolean ladderBlocked(Recovered_1o.Fall var0, int var1, C_32594356 var2, C_28786548 var3, C_82690114 var4, boolean var5, float var6) {
      double var7 = var2.m_32364273();
      double var9 = var2.m_23514936();
      double var11 = var7 + 1.0;
      double var13 = var9 + 1.0;
      switch (var3) {
         case f_85894169:
            var13 = var9 + 0.125;
            break;
         case f_69435489:
            var9 = var13 - 0.125;
            break;
         case f_22873477:
            var11 = var7 + 0.125;
            break;
         default:
            var7 = var11 - 0.125;
      }

      C_82690114 var15 = new C_82690114(var7, var2.m_62825721(), var9, var11, var2.m_62825721() + 1.0, var13);
      if (!var4.m_39770760(var15) && !inTheWay(var0, var1, var15)) {
         C_82690114 var16 = var0.starts.get(var1);
         C_82690114 var17 = var0.starts.get(var1 - 1);
         C_82690114 var18 = var17.m_92810883(0.0, var16.f_80314167 - var17.f_80314167, 0.0);
         if (!var16.m_39770760(var15) && !var18.m_39770760(var15)) {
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

   private static double intoPlate(C_82690114 var0, C_82690114 var1, C_28786548 var2) {
      switch (var2) {
         case f_85894169:
            return var1.f_24562106 - var0.f_85940458;
         case f_69435489:
            return var0.f_24562106 - var1.f_85940458;
         case f_22873477:
            return var1.f_89130367 - var0.f_87518512;
         default:
            return var0.f_89130367 - var1.f_87518512;
      }
   }

   private static boolean inTheWay(Recovered_1o.Fall var0, int var1, C_82690114 var2) {
      for (int var3 = 0; var3 < var1 && var3 < var0.starts.size(); var3++) {
         if (var0.starts.get(var3).m_39770760(var2)) {
            return true;
         }
      }

      return false;
   }

   private static Recovered_1o.Plan aimAt(Minecraft var0, C_94584382 var1, float var2, float var3, C_32594356 var4, C_28786548 var5, boolean var6, double var7) {
      Recovered_1o.Plan var9 = null;

      for (double var13 : POINTS) {
         for (double var18 : POINTS) {
            C_94584382 var20 = facePoint(var4, var5, var13, var18);
            double var21 = var20.f_96140729 - var1.f_96140729;
            double var23 = var20.f_95060918 - var1.f_95060918;
            double var25 = var20.f_88390642 - var1.f_88390642;
            double var27 = Math.sqrt(var21 * var21 + var25 * var25);
            float var29 = var27 < 1.0E-4 ? var2 : var2 + C_45510667.m_83449261((float)Math.toDegrees(Math.atan2(var25, var21)) - 90.0F - var2);
            float var30 = C_45510667.m_08389758((float)(-Math.toDegrees(Math.atan2(var23, var27))), -90.0F, 90.0F);
            boolean var31 = var21 * var21 + var23 * var23 + var25 * var25 <= 20.25;
            boolean var32 = var31 && hits(trace(var0, var1, var29, var30), var4, var5);
            if (!var31 || var32) {
               double var33 = Math.abs(C_45510667.m_83449261(var29 - var2)) + Math.abs(var30 - var3);
               double var35 = var7 + var33 * 0.02 + (var32 ? 0.0 : 5.0);
               if (var9 == null || var35 < var9.cost) {
                  var9 = new Recovered_1o.Plan();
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

   private static void keep(Recovered_1o.Plan[] var0, Recovered_1o.Plan var1, boolean var2) {
      int var3 = var2 ? 0 : 1;
      var0[var3] = better(var0[var3], var1);
   }

   private boolean wallFrom(
      Minecraft var1,
      Recovered_1o.Plan[] var2,
      C_94584382 var3,
      C_94584382 var4,
      float var5,
      float var6,
      C_32594356 var7,
      C_28786548 var8,
      double var9,
      boolean var11,
      C_32594356 var12,
      C_82690114 var13,
      int var14,
      boolean var15,
      float var16
   ) {
      boolean var17 = false;

      for (C_28786548 var21 : new C_28786548[]{C_28786548.f_49145803, var8.m_30207776(), var8.m_85115006(), var8}) {
         C_32594356 var22 = var7.m_39481470(var21);
         if (support(var1, var22) && inReach(var3, var22, var21.m_12506097())) {
            Recovered_1o.Plan var23 = aimAt(var1, var4, var5, var6, var22, var21.m_12506097(), false, var9);
            if (var23 != null) {
               var23.late = var11;
               keep(var2, this.sticky(at(var23, var12, var13, var8, var14, var15, var16)), var15);
               var17 = true;
            }
         }
      }

      return var17;
   }

   private static Recovered_1o.Plan at(Recovered_1o.Plan var0, C_32594356 var1, C_82690114 var2, C_28786548 var3, int var4, boolean var5, float var6) {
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

   private Recovered_1o.Plan sticky(Recovered_1o.Plan var1) {
      if (var1 != null && this.lastAgainst != null && var1.against.equals(this.lastAgainst) && var1.face == this.lastFace) {
         var1.cost -= 2.0;
      }

      return var1;
   }

   private static Recovered_1o.Plan better(Recovered_1o.Plan var0, Recovered_1o.Plan var1) {
      if (var1 == null) {
         return var0;
      } else {
         return var0 != null && !(var1.cost < var0.cost) ? var0 : var1;
      }
   }

   private static int ladderTick(Recovered_1o.Plan var0) {
      return var0.late ? var0.k : var0.k - 1;
   }

   private int leadTicks(C_57778754 var1, Recovered_1o.Plan var2) {
      RotationManager var3 = RotationManager.get();
      float var4 = Math.max(1, this.turnSpeed.getInt(180)) * 0.85F;
      float var5 = Math.abs(C_45510667.m_83449261(var2.yaw - var3.getSentYaw())) + Math.abs(var2.pitch - var3.getSentPitch());
      int var6 = (int)Math.ceil(var5 / var4);
      if (!var2.ladder) {
         var6 += 1 + (int)Math.ceil(90.0F / var4);
      }

      if (this.centerBlock.getBoolean() && var2.at != null && var2.cell != null) {
         double var7 = Math.max(
               Math.abs((var2.at.f_87518512 + var2.at.f_89130367) / 2.0 - (var2.cell.m_32364273() + 0.5)),
               Math.abs((var2.at.f_85940458 + var2.at.f_24562106) / 2.0 - (var2.cell.m_23514936() + 0.5))
            )
            - (var2.late ? 0.06500000000000002 : 0.075);
         if (var7 > 0.0) {
            var6 = Math.max(var6, centerTicks(var7, var1.m_27780286() ? 0.026F : 0.02F));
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

   private float[] step(Minecraft var1, float var2, float var3, float var4, float var5) {
      float var6 = C_45510667.m_83449261(var2 - var4);
      float var7 = var3 - var5;
      float var8 = Math.abs(var6) + Math.abs(var7);
      float var9 = this.turnSpeed.getInt(180) * (1.0F - (float)Math.random() * 0.15F);
      float var10 = var8 > var9 && var8 > 0.0F ? var9 / var8 : 1.0F;
      float var11 = var1.f_58088711.f_92231362;
      float var12 = AngleUtils.quantize(var4 + var6 * var10, var4, var11, true);
      float var13 = AngleUtils.clampPitch(AngleUtils.quantize(var5 + var7 * var10, var5, var11, false));
      return new float[]{var12, var13};
   }

   private static boolean open(Minecraft var0, C_32594356 var1) {
      C_81592558 var2 = var0.f_26407825.m_77852500(var1).m_41958956();
      return !(var2 instanceof C_13709197) && (var2.m_80029306() == C_89604096.f_74758574 || var2.m_46234029(var0.f_26407825, var1));
   }

   private static boolean support(Minecraft var0, C_32594356 var1) {
      C_81592558 var2 = var0.f_26407825.m_77852500(var1).m_41958956();
      return var2.m_80029306() != C_89604096.f_74758574 && !var2.m_46234029(var0.f_26407825, var1) && !(var2 instanceof C_13709197) && !interactive(var2);
   }

   private static boolean interactive(C_81592558 var0) {
      return var0 instanceof C_73452336
         || var0 instanceof C_70629407
         || var0 instanceof C_75957563
         || var0 instanceof C_23969718
         || var0 instanceof C_69835601
         || var0 instanceof C_19120995
         || var0 instanceof C_66522575
         || var0 instanceof C_03839261
         || var0 instanceof C_41649100;
   }

   private static C_94584382 facePoint(C_32594356 var0, C_28786548 var1, double var2, double var4) {
      double var6 = var0.m_32364273() + 0.5 + var1.m_48689500() * 0.5;
      double var8 = var0.m_62825721() + 0.5 + var1.m_29389506() * 0.5;
      double var10 = var0.m_23514936() + 0.5 + var1.m_22521050() * 0.5;
      if (var1.m_25426570() == C_08529626.f_23042298) {
         var6 = var0.m_32364273() + var2;
         var10 = var0.m_23514936() + var4;
      } else if (var1.m_25426570() == C_08529626.f_01109032) {
         var8 = var0.m_62825721() + var2;
         var10 = var0.m_23514936() + var4;
      } else {
         var6 = var0.m_32364273() + var2;
         var8 = var0.m_62825721() + var4;
      }

      return new C_94584382(var6, var8, var10);
   }

   private static C_24654288 trace(Minecraft var0, C_94584382 var1, float var2, float var3) {
      float var4 = C_45510667.m_64246150(-var2 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var5 = C_45510667.m_61414107(-var2 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var6 = -C_45510667.m_64246150(-var3 * (float) (Math.PI / 180.0));
      float var7 = C_45510667.m_61414107(-var3 * (float) (Math.PI / 180.0));
      C_94584382 var8 = var1.m_88858529(var5 * var6 * 4.5, var7 * 4.5, var4 * var6 * 4.5);
      return var0.f_26407825.m_39818017(var1, var8, false, false, false);
   }

   private static boolean hits(C_24654288 var0, C_32594356 var1, C_28786548 var2) {
      return var0 != null && var0.f_92820457 == C_25850426.f_13890456 && var1.equals(var0.m_76126067()) && var0.f_72698539 == var2;
   }

   private boolean equip(Minecraft var1, C_57778754 var2, boolean var3) {
      int var4 = var3 ? ladderSlot(var2) : wallSlot(var2);
      if (var4 < 0) {
         return false;
      }

      if (var2.f_29439708.f_13682807 != var4) {
         if (this.previousSlot == -1) {
            this.previousSlot = var2.f_29439708.f_13682807;
         }

         var2.f_29439708.f_13682807 = var4;
         GameAccess.syncHeldItem(var1.f_17639899);
      }

      C_88708284 var5 = var2.m_68650840();
      return var3 ? isLadder(var5) : wallBlock(var5);
   }

   private void restoreSlot(Minecraft var1) {
      if (this.previousSlot >= 0 && this.previousSlot <= 8 && var1.f_28396371 != null && var1.f_28396371.f_29439708.f_13682807 != this.previousSlot) {
         var1.f_28396371.f_29439708.f_13682807 = this.previousSlot;
         GameAccess.syncHeldItem(var1.f_17639899);
      }

      this.previousSlot = -1;
   }

   private static int ladderSlot(C_57778754 var0) {
      for (int var1 = 0; var1 < 9; var1++) {
         if (isLadder(var0.f_29439708.f_35249023[var1])) {
            return var1;
         }
      }

      return -1;
   }

   private static int wallSlot(C_57778754 var0) {
      int var1 = -1;

      for (int var2 = 0; var2 < 9; var2++) {
         C_88708284 var3 = var0.f_29439708.f_35249023[var2];
         if (wallBlock(var3) && (var1 < 0 || var3.f_60602012 > var0.f_29439708.f_35249023[var1].f_60602012)) {
            var1 = var2;
         }
      }

      return var1;
   }

   private static boolean isLadder(C_88708284 var0) {
      return var0 != null
         && var0.f_60602012 > 0
         && var0.m_23235460() instanceof C_71827890
         && ((C_71827890)var0.m_23235460()).m_96251309() == C_53524147.f_29789050;
   }

   private static boolean wallBlock(C_88708284 var0) {
      if (var0 != null && var0.f_60602012 > 0 && var0.m_23235460() instanceof C_71827890) {
         C_81592558 var1 = ((C_71827890)var0.m_23235460()).m_96251309();
         return var1.m_64429939() && !(var1 instanceof C_36401657) && !(var1 instanceof C_77418302) && !interactive(var1);
      } else {
         return false;
      }
   }

   private static final class Fall {
      final List<C_82690114> starts = new ArrayList<>();
      float distance;
      double ground;
      float multiplier = 1.0F;

      private Fall() {
      }
   }

   private static final class Plan {
      C_32594356 against;
      C_28786548 face;
      boolean ladder;
      float yaw;
      float pitch;
      boolean reachable;
      boolean late;
      boolean low;
      float after;
      double cost;
      C_32594356 cell;
      C_82690114 at;
      C_28786548 side;
      int k;

      private Plan() {
      }
   }
}
