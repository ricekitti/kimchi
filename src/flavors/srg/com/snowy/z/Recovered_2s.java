package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.ConfigCategory;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.util.Bots;
import com.snowy.util.Knockback;
import com.snowy.util.OwnFireballs;
import com.snowy.util.Teams;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C02PacketUseEntity.Action;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;
import org.lwjgl.input.Mouse;

public final class Recovered_2s {
   public static final String CAT = S.d("ePjKSpLco86yb+rQFNFLMqF1", -2055307531);
   public static final String HURT_TIME = S.d("w+/AODNaWvm8rG4JPyJF7GJN", 1391049928);
   public static final String SPAM = S.d("KJzqHHHjfMM=", 223174977);
   public static final String HIT_WINDOW = S.d("SNFBcifexwnq/KaNQq4fS7tO190=", 788241490);
   private static final int HIT_WINDOW_TICKS = 10;
   private static final long REBLOCK_MS = 500L;
   private static Recovered_2s instance;
   private final Property enabled;
   private final Property mode;
   private final Property range;
   private final Property maxHurtTime;
   private final Property duration;
   private final Property blockTime;
   private final Property releaseTime;
   private final Property spamRange;
   private final Property holdingLeft;
   private final Property holdingRight;
   private final Property damaged;
   private final Property ignoreTeammates;
   private final Property notChasing;
   private final Property onlyWhenTargeting;
   private final Property randomHold;
   private final Property notWhenKb;
   private final Property notWhileBreaking;
   private final Property forceAnimation;
   private final Property wallHold;
   private final Random random = new Random();
   private int holdTicks;
   private boolean holding;
   private boolean blockPhase = true;
   private boolean phaseRunning;
   private int phaseTicks;
   private boolean blockHeld;
   private long reblockReadyMs;
   private int lastHurt;
   private boolean wasEligible;
   private boolean wasInSpamRange;
   private boolean active;
   private boolean blockingNow;
   private boolean engaged;
   private static boolean animating;
   private int kbTicks;
   private int tick;
   private int landedId = -1;
   private int landedTick = -1073741824;
   private int confirmTick = -1;
   private int windowBlockFrom = -1;
   private int windowBlockTicks;
   private static final int KB_TICKS = 5;
   private boolean useForcedUp;
   private static final double[] WALL_STEPS = new double[]{0.5, 1.0, 1.3};
   private static final double WALL_ENEMY_DISTANCE = 4.0;

   public Recovered_2s(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("1aaVrLJjowxf6TPN554kpMEL", -859542682),
         S.d("PhFbwHDYqiwqQgdKDOo=", -1760720510),
         false,
         S.d("kN9VKk1yBn1H0xFmQmydur0LXw6BGdMQMVWud1yvTLfqZITLew/Zco8AOnkxz4rVmesQEMgeM17Zk/OhgK0=", -1307492724)
      );
      this.mode = var1.get(
         S.d("/piHmHLFFWnUFgp+m/CTWmk6", -35307811),
         S.d("8KeKWe6xI5k=", 1334148304),
         S.d("53ow+NahuQwmB7FycB0sFU23", 176536782),
         S.d(
            "12jIbLv64SZ7xo9CGkEWg2qRVAT9KUn9PiZ05INtXfYemIEv7TOMEJxyFqRMIkinPuDidPOGNcw2myXgAdfKAhST3KSxqTJ+hyRVdjC+tTMcx0LWTU7Iqi1sQp7CyyHX+sPGxzZAWfcNtylaTQqs/c5NObJ+OCIo54eJXWZMB2gKgAW3zvXUDbmI5QruwptGWXk+jGqJhfUVBasVS5rYLPzO+Br+um+Z2GfDnfi9TLsMmqzh8rImTf6EvZhCPkieMphcgc+dDlyNMa7S1Bo8dBofQBclMnTq0byT3ToFMHNBU+PzotraFTbB4DhA3o76JztKSDIl9rXiNtlYMuuJU2E2hTMm7gkL13aOyMK8lsI0iQPJm6g4/wEY3382/UDn7VBPmk7ix/qEwAYa0k1jS/tEkgOal3OdPFAMP+ojW5TVX5Y6",
            -2055892761
         ),
         new String[]{S.d("W6oSGVe/uOMITIVTuUyfq7hM", -1258196582), S.d("EVS06lgohZY=", -1322848757), S.d("dhi9ozsTkLZvUlTxkTVxiHQ+1Gg=", 429078785)}
      );
      if (!S.d("ZSsXrEoce90w0ZcBc8p2Mccx", -2050470491).equals(this.mode.getString())
         && !S.d("qWfIO3RT/+8=", 611527061).equals(this.mode.getString())
         && !S.d("RvI/jMNR7M0PlvIHcThZYiqcrq0=", 305629827).equals(this.mode.getString())) {
         this.mode.set(S.d("TqQvRpqt1LGbDGeq8pJt22gH", -1866455784));
      }

      this.range = var1.get(
         S.d("5m0a9kQNzqlSdocmNZWzz9xk", 1747229920),
         S.d("r06J+/2w13lngw==", 1105969545),
         4.0,
         S.d("buzcfnlmcBrBsIwi6AEDSBLAqewrNqjTRwUpCLt4bcbdENDd8Ve4kmFipGSG8hk95G2qh2gsF9PqQCjqXfe7BOWf3x56ihNUL09p/kwg", 697262032),
         2.0,
         8.0
      );
      this.maxHurtTime = var1.get(
         S.d("Lz4sChNY35zh7GywysXr525o", -1972142893),
         S.d("uaxj14H0x6sevdDTiD9VfI3HYIi1+GUU", 71274437),
         300,
         S.d("KfpuUT98NaS8wmmzQlVOfszPSq2NrNPNsefaLt3sILaYGl1mb3ln8hiBT6hOAHFvLwX5Of0tw1tJCYjCVSqvq6yZmF/m3hHZJsHNR1z7phscU55mHet+cLYOGqMFmg==", 1503101742),
         0,
         500
      );
      this.duration = var1.get(
         S.d("nB86BrAJiHVCmQg6Nq06lFWa", 16362318),
         S.d("0jboFyc0hxwgC/SEFcXrdQ==", -886165317),
         400,
         S.d("q10wr2c98KseDR05Sune+JSe8+1l9FCZhVcGikLZ2GSSxMB+0fSHrA80UeN2eddsDebanMTz6yTSMlfMUNo=", -2132649406),
         50,
         500
      );
      this.blockTime = var1.get(
         S.d("gE7Tg4iYbI3hVsybRFifAdYx", 401600735),
         S.d("11cG8OtwGekGYk7Z7HqtMy4YMII=", 756518125),
         100,
         S.d("RolH2T4QIwcTrgWrYTTxFa9Jkid3NFNCaN5nfWQbbpSv7sqhBKG5hXOnrrXHw+JFwYy6Ya1x5fFzog==", -315899290),
         50,
         2000
      );
      this.releaseTime = var1.get(
         S.d("Cx8hx8d1jj7Djv+Q2oVqXuqt", 979497981),
         S.d("w9HpblYPrFlxuSi02awxQ2hV/jwHXkmy", 506889596),
         100,
         S.d("18QEkJhhPrKg3ZgtECW26sqpytVKSLPM0e/Dd2OV6C6yLpW0solcehH7mR9/h0L9GmUR5FGMhUnQlbToj4o=", -331705532),
         50,
         2000
      );
      this.spamRange = var1.get(
         S.d("8+0yfWDSQUu3S4XLoJIVBV5J", 1471799544),
         S.d("q4FBY5aXxwdR8DXjtgcNfCgD3F8=", -1959046009),
         3.0,
         S.d(
            "KOpC4suvsbepKb6p2wrFr45e2EtIWMumv7plRUr2TbtXaeoGI51yy7BFQlE5atFb2e6y8rtditKLDrQpEADgRUvvvxjgL7SRo6YKrm5CTPD/3TPul9HPnkhQG10qfXHtQrDFn8di",
            1661013649
         ),
         2.0,
         8.0
      );
      this.holdingLeft = var1.get(
         S.d("GoIFml6//mceKnFcZ6V27uhH", -1403816724),
         S.d("VaovH1fa7Js9QWjp45P4frkCcDDjN88I", 1909377517),
         false,
         S.d("dSlSpBWOJai2/PvP9Lp99HjMqqQrmBNv24VaP3dxxwwmawFhjbgq8QXKTUv3lk4T+yGfqyygg6Pr61vh0oM=", -1648705839)
      );
      this.holdingRight = var1.get(
         S.d("Xt9us/V3L7zXpDjJ/Yiyhyw8", -349240137),
         S.d("gRDRxvw1riC3yPZpsYXTANt/MU7d9mr8aP8=", 1828883211),
         false,
         S.d("biwWqQ5bRRmhN9FmxxTPmoIavXBCrYCj1wCCJpojLmYbzW7wqgd6DFEX0xPxPPY758PnYQFtrXrjc0oCBfo8CQ==", -1986104810)
      );
      this.damaged = var1.get(
         S.d("ShGc4i71W2/2kPbUAYM+xfPG", 1359466462),
         S.d("tNcbMkK+LjNa42aSPFI=", -885946822),
         false,
         S.d("3jtGgRwhl3h3Of+63qEx4ZcBfg5gGUsyEZzlnYu0OGJ9YRSNdho6KAPz/WytbT/71Susng==", 1033691438)
      );
      this.ignoreTeammates = var1.get(
         S.d("WUsQC4Q4RMvUDLP5DCyCNZxI", 2020260577),
         S.d("mm94YEiOM3Lw4Iw+uO2BUh7Zk0AeCeZ6z92GMVuCuGE=", 458704058),
         true,
         S.d("xlRRZ7wOe5lHZwOhfstDrpFD9ynNpXw575e3Fu0kuGIQYNxTz0JGat/FrZT75MrV+qGoyPyS", 1124456444)
      );
      this.notChasing = var1.get(
         S.d("xNGkOEd2QIdgvj8ZR2wcoHf6", -1059983780),
         S.d("/bgZaiyqcapsGgnsaNBE99GXp4b1RPiDOPTR2utD27b/Ng==", -1966393379),
         true,
         S.d("cE05JOjDGMO+vTt2t3+1JBfWA0wSd2QbPA2QrDId+ng09CaswJ3jojp6wN1FhEiPuhk/6xmkFe8KOLd1ya7H2sov+ygksP0OCmDfp3bSIJyWZG57ZJEsKg==", -107041878)
      );
      this.onlyWhenTargeting = var1.get(
         S.d("uOxnqLMO+yx3xgXDiIcY683W", -1294167912),
         S.d("PNusIfy1h8oZ7Wf52R3MqagX0wbvUCxZjFu4yrS0Tm6g63O9iPU=", -2050274457),
         false,
         S.d("iwlMMTPwA/4p8R82rHRB0e2XziVHLTp/iy+pH4Vd0X5coKfmPjjk9kmqKHsa1zFMdlDRozc/1FlbbS3KZ+yQNk+xpVL1UA==", -563263364)
      );
      this.randomHold = var1.get(
         S.d("UzaQZ3DpOb/w510Y211O2yJX", -1439337308),
         S.d("ZntNsFXpp7OiAkPx9OTMrnAHGPLJVA==", 157667785),
         0,
         S.d(
            "J2tYEW5aIfLsx8gkAYG0Q1vPb1KObH0e9iOg/WnDyl1CKcx3Ym/nZozelnrALfhCxzoUznLUn77bL2QGnSTdHLYERW46Rl/l5BDCfGMrHEMxJyJUXX2WLAGXTO7+Ecx3GnlsN6IZrYo=",
            442563205
         ),
         0,
         300
      );
      this.notWhenKb = var1.get(
         S.d("uZ+RGCZlsOwl6Mc3ytCejALB", 1863682585),
         S.d("2QPgQrZPvS+ZvNZFap2IB8HBy+Z0iyN1YjCIIdYcCZ0ZfCIY", 378672385),
         false,
         S.d(
            "Tvas9MosZJeK1gT2ykDZgqvff0LL/caBIQZweoCCU2amF/5kXznASCKut3VVEOZzpagfZ4bNnyKwUi7sQp5GPLoV38Vr1MoLyhJPudOYdHb0NLKirDwOWNSz12UUAzp8CtOVrzIEXJpjo7Dke1yaJA==",
            -1185074163
         )
      );
      this.notWhileBreaking = var1.get(
         S.d("dqItqnVfqdaHmPC9mk74rXI7", -1064168418),
         S.d("hBwmA7AaxU7S7mR5wo6VxHoKd9+JenKCjnuVLpgsgWKa+Wi1", -239606212),
         true,
         S.d(
            "DH9S2LSMB+scC21v4/IbW4a/eKeEYd5SC5cTBsx57p2DOGBPK+P8U8NVInIfGCF+O08QkP71AjpwahcXjwYu9yGcZm+djvetKtBfPuvfNXH1lGtX2UmLqVLt2BZQiA/RdC1D1+Y3EBw/a3TlzvmLrMgATicgQDlTLvA+4BKVvgb86bFbB+fsCEXjQ+yMKABsNg7DyJq/WZVAR2m4FeCHxFKk3Yk/MnWj+FCawkInXtlhMw==",
            1476997744
         )
      );
      this.forceAnimation = var1.get(
         S.d("Kuok1kjBdhdpIWIQl68O4fxq", -1334425467),
         S.d("uBFxMJmW4BnSA0ENcvE/86YiCk3XyINwWWXQbOTvKPdop6YE3zdlD7R0", -2078610201),
         false,
         S.d(
            "tx8fRKcFiugIJ4okZi+9gzJ6rtf9EN9Icw94u5xBzFULNXIcTWvtSw+0oS2FRHXPc7/rgzvGipEmOZlt4LMIGZZDXSPFNNRJBXbFri9r5LpjCAxz9w423PhRPYGRhzaBHdSTCs4/h+/3qcdMeQW+A85hmhIZ/Bq/0N2Ucb+HtSXPZQt4q5uFDG+0XS3IwxssbN1uhks0tt3ZY4ZhvhWu29t8",
            1577828637
         )
      );
      this.wallHold = var1.get(
         S.d("W9K8N68f5MREdHoK22dRurjF", -950007506),
         S.d("9SHJibjgt3a3+LFk2cSAwK/ZGsSRCqs9cSg=", -797649633),
         400,
         S.d(
            "KOGVT/urkhD0RBEpdEtsF+qKX3VcE7wiO1gGWjcyPndcEO+RtKF0jB8qXBKa2F5yFCjnXqC7G/B/z9tw54SCnnpYBitArobAVbwNJJLMn2EDC3EA60fq4yOc5salN3Yk4NjSipVb0p3uEPFL1IYEBHFhzRdD5zEbIEKThb59f0WlwiPtQ4Oqi+XcpUzyls4qnpni3ge2BIKdwpRqL2SzXqhndMjxmvDKdbo0AE13MZfIXug2n7BzEE285V7qTjMUXQzxnIQJxLV/6HMyG3wmEy6T9dZ73ElTylOe4ARlHgfjNCkFNpzkW43W1Igkk8tmWK0QLy7/5juGFTBuQZWiZ5Eowdt8t6FeSPIMVrWgdSVW1z8JnIEUc4czwN/TLtdERh2v34dyt6fjB66g",
            956238126
         ),
         50,
         500
      );
      ConfigCategory var2 = var1.getCategory(S.d("WHJwox3XFYUaMyvwtCIGP+UK", 1767246950));
      var2.remove(S.d("iVhYjAmp64Zm15lnSlTFzn4c+DlD0thDAxNAKw==", 375554419));
      var2.remove(S.d("7wxqwSjLMnGtH0fqBvVIFqJF3/ZthF10Z2K4Hn8UrrVZHg==", 172633846));
      var2.remove(S.d("RBSCFtuJQdn9DD4PzEMvF8gktvSUyUTtrXE=", 1919840631));
      var2.remove(S.d("OEYbJxFoO+TIKn3LH820Iw==", 8077885));
      var2.remove(S.d("bFOGMukgjSLmYcH5X8WPZeU2ycQztRGSnqMa6Roorz7jYWx4", 1354803247));
      var2.remove(S.d("y6gTIQHU39n+XUJ+AKYNXmrm", 348346104));
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property modeProp() {
      return this.mode;
   }

   public Property rangeProp() {
      return this.range;
   }

   public Property maxHurtTimeProp() {
      return this.maxHurtTime;
   }

   public Property durationProp() {
      return this.duration;
   }

   public Property blockTimeProp() {
      return this.blockTime;
   }

   public Property releaseTimeProp() {
      return this.releaseTime;
   }

   public Property spamRangeProp() {
      return this.spamRange;
   }

   public Property holdingLeftProp() {
      return this.holdingLeft;
   }

   public Property holdingRightProp() {
      return this.holdingRight;
   }

   public Property damagedProp() {
      return this.damaged;
   }

   public Property ignoreTeammatesProp() {
      return this.ignoreTeammates;
   }

   public Property notChasingProp() {
      return this.notChasing;
   }

   public Property onlyWhenTargetingProp() {
      return this.onlyWhenTargeting;
   }

   public Property randomHoldProp() {
      return this.randomHold;
   }

   public Property notWhenKbProp() {
      return this.notWhenKb;
   }

   public Property notWhileBreakingProp() {
      return this.notWhileBreaking;
   }

   public Property forceAnimationProp() {
      return this.forceAnimation;
   }

   public Property wallHoldProp() {
      return this.wallHold;
   }

   public static void beforeFirstPerson() {
      Recovered_2s var0 = instance;
      Minecraft var1 = Minecraft.func_71410_x();
      EntityPlayerSP var2 = var1.field_71439_g;
      if (var0 != null
         && var2 != null
         && var0.enabled.getBoolean()
         && var0.forceAnimation.getBoolean()
         && var0.engaged
         && !var2.func_71039_bw()
         && holdingSword(var2)) {
         ItemStack var3 = var2.func_70694_bm();
         var2.func_71008_a(var3, var3.func_77988_m());
         animating = true;
      }
   }

   public static void afterFirstPerson() {
      if (animating) {
         animating = false;
         EntityPlayerSP var0 = Minecraft.func_71410_x().field_71439_g;
         if (var0 != null) {
            var0.func_71041_bz();
         }
      }
   }

   public static void onVelocityHandled(S12PacketEntityVelocity var0) {
      Recovered_2s var1 = instance;
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1 != null
         && var1.enabled.getBoolean()
         && var1.notWhenKb.getBoolean()
         && var2.field_71439_g != null
         && var0.func_149412_c() == var2.field_71439_g.func_145782_y()
         && !OwnFireballs.pushingUs()
         && !Knockback.isEnvironmental(var0)) {
         var1.kbTicks = 5;
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.START) {
         this.tick++;
         Minecraft var2 = Minecraft.func_71410_x();
         if (this.confirmTick < 0 && this.landedId >= 0 && this.tick > this.landedTick && var2.field_71441_e != null) {
            Entity var3 = var2.field_71441_e.func_73045_a(this.landedId);
            if (var3 instanceof EntityPlayer
               && ((EntityPlayer)var3).field_70738_aO > 0
               && ((EntityPlayer)var3).field_70737_aN == ((EntityPlayer)var3).field_70738_aO) {
               this.confirmTick = this.tick;
            }
         }
      }
   }

   public static void onAttackSent(C02PacketUseEntity var0) {
      Recovered_2s var1 = instance;
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1 != null && var2.field_71441_e != null && var0.func_149565_c() == Action.ATTACK) {
         Entity var3 = var0.func_149564_a(var2.field_71441_e);
         if (var3 instanceof EntityPlayer) {
            if (var3.func_145782_y() != var1.landedId || var1.tick - var1.landedTick >= 10) {
               var1.landedId = var3.func_145782_y();
               var1.landedTick = var1.tick;
               var1.confirmTick = -1;
               var1.windowBlockFrom = -1;
            }
         }
      }
   }

   private boolean hitWindow(Minecraft var1, EntityPlayerSP var2) {
      if (this.landedId < 0) {
         return false;
      }

      Entity var3 = var1.field_71441_e.func_73045_a(this.landedId);
      if (var3 instanceof EntityPlayer && !var3.field_70128_L) {
         int var4 = this.landedTick + 10 - 2;
         if (this.tick >= var4 || this.confirmTick < 0) {
            return false;
         }

         if (this.enemyNear(var1, var2, this.range.getDouble(4.0))
            && (!this.damaged.getBoolean() || var2.field_70737_aN != 0 && !Knockback.hurtByEnvironment(var2))) {
            if (this.windowBlockFrom < 0) {
               this.windowBlockFrom = this.tick;
               int var5 = this.randomHold.getInt(0);
               int var6 = this.againstWall(var1, var2) ? this.wallHold.getInt(400) : this.duration.getInt(400);
               this.windowBlockTicks = ticks(var6 + (var5 > 0 ? Math.min(this.random.nextInt(var5 + 1), this.random.nextInt(var5 + 1)) : 0));
            }

            return this.tick < this.windowBlockFrom + this.windowBlockTicks;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.field_71439_g) {
         EntityPlayerSP var3 = var2.field_71439_g;
         boolean var4 = this.kbTicks > 0;
         if (this.kbTicks > 0) {
            this.kbTicks--;
         }

         if (this.enabled.getBoolean()
            && var2.field_71441_e != null
            && var2.field_71462_r == null
            && holdingSword(var3)
            && (!this.holdingLeft.getBoolean() || Mouse.isButtonDown(0))
            && (!this.holdingRight.getBoolean() || Mouse.isButtonDown(1))
            && (!this.notWhileBreaking.getBoolean() || !breakingBlock(var2))
            && (!this.onlyWhenTargeting.getBoolean() || Recovered_25.hasTarget())) {
            long var5 = System.currentTimeMillis();
            boolean var7;
            if (S.d("KtvqhJMzy94=", 1473461320).equals(this.mode.getString())) {
               boolean var8 = this.enemyNear(var2, var3, this.spamRange.getDouble(3.0));
               boolean var9 = !this.damaged.getBoolean() || var3.field_70737_aN > 0 && !Knockback.hurtByEnvironment(var3);
               if (var8 && var9) {
                  if (!this.wasInSpamRange) {
                     this.phaseRunning = false;
                     this.blockPhase = true;
                  }

                  this.wasInSpamRange = true;
                  var7 = this.spam();
               } else {
                  if (this.wasInSpamRange) {
                     this.wasEligible = false;
                  }

                  this.wasInSpamRange = false;
                  var7 = this.hurtTime(var2, var3, var5);
               }
            } else if (S.d("FUBJn6TCtjtuVK+uBT6OHHE6WK4=", 268930177).equals(this.mode.getString())) {
               var7 = this.hitWindow(var2, var3);
            } else {
               var7 = this.hurtTime(var2, var3, var5);
            }

            if (Recovered_11.blocksSwordBlock()) {
               var7 = false;
            }

            if (var4 && this.notWhenKb.getBoolean()) {
               var7 = false;
            }

            this.useForcedUp = false;
            this.drive(var2, var7);
            this.active = true;
            this.blockingNow = var7;
            this.engaged = var7 || this.enemyNear(var2, var3, this.range.getDouble(4.0));
         } else {
            this.stop(var2);
            this.active = false;
            this.engaged = false;
            if (this.enabled.getBoolean() && var2.field_71441_e != null && var2.field_71462_r == null) {
               this.keepUseUpWhileBothHeld(var2, var3);
            }
         }
      }
   }

   public static boolean blocksRightClick() {
      Recovered_2s var0 = instance;
      if (var0 != null && var0.enabled.getBoolean()) {
         Minecraft var1 = Minecraft.func_71410_x();
         return var1.field_71439_g != null && var1.field_71462_r == null && holdingSword(var1.field_71439_g) && bothClicksHeld() && !var0.blockingNow;
      } else {
         return false;
      }
   }

   private static boolean bothClicksHeld() {
      return Mouse.isButtonDown(0) && Mouse.isButtonDown(1);
   }

   private void keepUseUpWhileBothHeld(Minecraft var1, EntityPlayerSP var2) {
      int var3 = var1.field_71474_y.field_74313_G.func_151463_i();
      if (!bothClicksHeld() || !var2.func_70632_aY() && !this.useForcedUp) {
         if (this.useForcedUp) {
            this.useForcedUp = false;
            KeyBinding.func_74510_a(var3, GameSettings.func_100015_a(var1.field_71474_y.field_74313_G));
         }
      } else {
         KeyBinding.func_74510_a(var3, false);
         this.useForcedUp = true;
      }
   }

   private boolean spam() {
      if (!this.phaseRunning) {
         this.phaseRunning = true;
         this.blockPhase = true;
         this.phaseTicks = ticks(this.blockTime.getInt(100));
      } else if (--this.phaseTicks <= 0) {
         this.blockPhase = !this.blockPhase;
         this.phaseTicks = ticks(this.blockPhase ? this.blockTime.getInt(100) : this.releaseTime.getInt(100));
      }

      return this.blockPhase;
   }

   private static int ticks(int var0) {
      return Math.max(1, (var0 + 25) / 50);
   }

   private boolean hurtTime(Minecraft var1, EntityPlayerSP var2, long var3) {
      int var5 = var2.field_70737_aN;
      if (var5 > this.lastHurt) {
         this.reblockReadyMs = var3;
      }

      this.lastHurt = var5;
      boolean var6 = this.enemyNear(var1, var2, this.range.getDouble(4.0))
         && var5 * 50 <= this.maxHurtTime.getInt(300)
         && (var5 != 0 && !Knockback.hurtByEnvironment(var2) || !this.damaged.getBoolean());
      if (var6 && !this.wasEligible) {
         this.reblockReadyMs = 0L;
         this.blockHeld = false;
      }

      this.wasEligible = var6;
      if (this.blockHeld) {
         if (var6 && --this.holdTicks > 0) {
            return true;
         }

         this.blockHeld = false;
         return false;
      } else if (var6 && var3 >= this.reblockReadyMs) {
         this.blockHeld = true;
         int var7 = this.randomHold.getInt(0);
         int var8 = this.againstWall(var1, var2) ? this.wallHold.getInt(400) : this.duration.getInt(400);
         this.holdTicks = ticks(var8 + (var7 > 0 ? Math.min(this.random.nextInt(var7 + 1), this.random.nextInt(var7 + 1)) : 0));
         this.reblockReadyMs = var3 + 500L;
         return true;
      } else {
         return false;
      }
   }

   private boolean enemyNear(Minecraft var1, EntityPlayerSP var2, double var3) {
      EntityPlayer var5 = this.nearestEnemy(var1, var2, var3);
      return var5 != null && (!this.notChasing.getBoolean() || !runningAway(var2, var5));
   }

   private boolean againstWall(Minecraft var1, EntityPlayerSP var2) {
      EntityPlayer var3 = this.nearestEnemy(var1, var2, this.range.getDouble(4.0));
      if (var3 == null) {
         return false;
      }

      double var4 = var3.field_70165_t - var2.field_70165_t;
      double var6 = var3.field_70161_v - var2.field_70161_v;
      double var8 = Math.sqrt(var4 * var4 + var6 * var6);
      if (var8 < 0.001) {
         return false;
      }

      var4 /= var8;
      var6 /= var8;
      float var10 = var2.field_70177_z * (float) (Math.PI / 180.0);
      if (-MathHelper.func_76126_a(var10) * var4 + MathHelper.func_76134_b(var10) * var6 <= 0.0) {
         return false;
      }

      int var11 = MathHelper.func_76128_c(var2.field_70163_u + var2.func_70047_e());

      for (double var15 : WALL_STEPS) {
         BlockPos var17 = new BlockPos(
            MathHelper.func_76128_c(var2.field_70165_t - var4 * var15), var11, MathHelper.func_76128_c(var2.field_70161_v - var6 * var15)
         );
         if (var1.field_71441_e.func_180495_p(var17).func_177230_c().func_149688_o().func_76230_c()) {
            double var18 = Math.max(var17.func_177958_n(), Math.min(var3.field_70165_t, var17.func_177958_n() + 1.0)) - var3.field_70165_t;
            double var20 = Math.max(var17.func_177952_p(), Math.min(var3.field_70161_v, var17.func_177952_p() + 1.0)) - var3.field_70161_v;
            return Math.sqrt(var18 * var18 + var20 * var20) < 4.0;
         }
      }

      return false;
   }

   private EntityPlayer nearestEnemy(Minecraft var1, EntityPlayerSP var2, double var3) {
      EntityPlayer var5 = null;
      double var6 = Double.MAX_VALUE;

      for (Object var9 : var1.field_71441_e.field_73010_i) {
         EntityPlayer var10 = (EntityPlayer)var9;
         if (var10 != var2
            && !var10.field_70128_L
            && !(var10.func_110143_aJ() <= 0.0F)
            && !Bots.isBot(var1, var10)
            && (!this.ignoreTeammates.getBoolean() || !Teams.isTeammate(var1, var10))) {
            double var11 = var2.func_70032_d(var10);
            if (var11 <= var3 && var11 < var6) {
               var5 = var10;
               var6 = var11;
            }
         }
      }

      return var5;
   }

   private static boolean runningAway(EntityPlayerSP var0, EntityPlayer var1) {
      double var2 = var1.field_70165_t - var0.field_70165_t;
      double var4 = var1.field_70161_v - var0.field_70161_v;
      double var6 = Math.sqrt(var2 * var2 + var4 * var4);
      if (var6 < 0.001) {
         return false;
      }

      double var8 = ((var1.field_70165_t - var1.field_70142_S) * var2 + (var1.field_70161_v - var1.field_70136_U) * var4) / var6;
      return var8 > 0.12;
   }

   private static boolean holdingSword(EntityPlayerSP var0) {
      ItemStack var1 = var0.func_70694_bm();
      return var1 != null && var1.func_77973_b() instanceof ItemSword;
   }

   private static boolean breakingBlock(Minecraft var0) {
      return Mouse.isButtonDown(0) && var0.field_71476_x != null && var0.field_71476_x.field_72313_a == MovingObjectType.BLOCK;
   }

   private void drive(Minecraft var1, boolean var2) {
      KeyBinding.func_74510_a(var1.field_71474_y.field_74313_G.func_151463_i(), var2);
      this.holding = true;
   }

   private void stop(Minecraft var1) {
      if (this.holding) {
         KeyBinding.func_74510_a(var1.field_71474_y.field_74313_G.func_151463_i(), GameSettings.func_100015_a(var1.field_71474_y.field_74313_G));
         this.holding = false;
      }

      this.phaseRunning = false;
      this.blockPhase = true;
      this.blockHeld = false;
      this.holdTicks = 0;
      this.reblockReadyMs = 0L;
      this.lastHurt = 0;
      this.wasEligible = false;
      this.wasInSpamRange = false;
      this.blockingNow = false;
   }
}
