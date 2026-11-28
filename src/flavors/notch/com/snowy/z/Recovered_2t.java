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
import org.lwjgl.input.Mouse;

public final class Recovered_2t {
   public static final String CAT = S.d("QXyVQkxPXfNgpkEou9s5dyDc", -1507467747);
   public static final String HURT_TIME = S.d("P23JlvCObXHdgTkbklvELeSC", 1655589794);
   public static final String SPAM = S.d("eq5I4KItGnA=", -1595370079);
   public static final String HIT_WINDOW = S.d("N0khtNmuLyax/yGyjei63HPMbhw=", -836614591);
   private static final int HIT_WINDOW_TICKS = 10;
   private static final long REBLOCK_MS = 500L;
   private static Recovered_2t instance;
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

   public Recovered_2t(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("1hTiORQzTwsDzz7I0wFTdz3O", 368414974),
         S.d("bPEjroAXP6dOnPVdBJ0=", -36395842),
         false,
         S.d("VXE857/1+spW6Gu39d0uVM+k2FWf6vkF/JkVbSQ5uA+rNHYeDxaWi+3MPTLrA0cTIcllEXu+UzF1Vlwnsms=", 622930272)
      );
      this.mode = var1.get(
         S.d("OlgB6O7k6NnAhf9YFlGXkA57", 301360072),
         S.d("C8tv5pIA9u4=", 930612731),
         S.d("ij8GhzqqG20xjqsIwXqDVlAo", 801633655),
         S.d(
            "qwesyvACXWyIv+/YctRs+44uGkVBdu73GTG9Cs5mHAyLNzrgU23AneJEiI83Zc8BEws8qpMTEFBrKUZnUNnDXulCSYptHMj5b8wgS9ForCPdmQ47D0+3cYuHkEze5g+LBh10T3+Ar2mzefowuTtVI6OJfcNhOZQJ/HbHIOszCaxwZXJzp/ZfE53XUa8XT6etuH7217+yb5JrICHD6B6vbTyttEcUYdgncBsMgo4gtnP+y4JdLuHkOpc5GlAAj/A6sReh/z2r9DLBYGiNpysnyBNubjwFeUQzG4lBuieslyf+jWFsSCjvdwji1wSn/a1Of2HwSl8B5gFw8FuPi7JEPJBaRy9Ddb9kvfDpdvJyng8zVc+yNPRsqUf4rtd7H0baUfPMMG2qivUEgTdC+b+4aGVZAGve8oVMn9OCjjW4oXiMa7GN",
            -1151125578
         ),
         new String[]{S.d("XOWb2MXT+FPnCSY6qipEK+ij", -1727149273), S.d("psGSjFk4G2I=", 889228783), S.d("o0n9fkyTbGZDcrJpwN8Swrkv+Yg=", 2063210850)}
      );
      if (!S.d("8pC0w/lD8y7W1U6Oqki3ECJv", -433959974).equals(this.mode.getString())
         && !S.d("AV9EKc4NxaU=", -1096320236).equals(this.mode.getString())
         && !S.d("3wnklRI1t8c9vZn479ygVnsDoTs=", -404627241).equals(this.mode.getString())) {
         this.mode.set(S.d("3dATgIt+SePNL5i384ZO0V8X", -466487910));
      }

      this.range = var1.get(
         S.d("iX7NZ89WcHs2EqhD8DPdPHb1", 251476359),
         S.d("8znRhf/OVI+XVA==", 2087585318),
         4.0,
         S.d("7Fg95HIErOQXvqwoMDWkSj3R6bJVo+WTCbkq2RGYbAe6PJxmhpbkWrKTx8EFwmm5p08qHADsO9Bycfs2UklvUFMhCVeYsWkx2JBE2eK3", -1650222221),
         2.0,
         8.0
      );
      this.maxHurtTime = var1.get(
         S.d("xM1kddAkQIbqkpw/9TMQvDPP", -995153844),
         S.d("qDDfow35dytEZj5c8jIzn95HiP3nndUm", 550261621),
         300,
         S.d("y/qw5kt4+LM1CcuUPqdVgqpPZfqy4e3RsNd7E4ETxu7ewGpGAOJAnSgPiiJAmLPM+5AN/Y+mySqGdgFLUelzz3ykoZxPdks0cgtt+15TrRrEbxYhPg/yT4N/gN+dCA==", 1199734457),
         0,
         500
      );
      this.duration = var1.get(
         S.d("L2pNLcXgM/cRjg3hasNEErlT", 1202741068),
         S.d("8AkI9U5hLd1Uv/vQJdtNxg==", -2084486554),
         400,
         S.d("I9C1wyfN1cgA2HWSvh1D60osDuMcanBbyI54E6VQmq1PiyqqcKIa+8b/k7S9lbxucZF2dhOWLwMXQJJSpbs=", -1261652738),
         50,
         500
      );
      this.blockTime = var1.get(
         S.d("qJaNJAMObN18xV2YKL/0gKkL", 1262758333),
         S.d("jJr/+ahqAt9NIJYtEN3BlpIoaNQ=", -1602785544),
         100,
         S.d("mI1rw/vXa2l2tCAny4zBWtND8crX2G2FpJki/xuOxYR86zy+gwp+HMm3zuIGmDfS9DeVhC3gCFN1Zw==", -1624479602),
         50,
         2000
      );
      this.releaseTime = var1.get(
         S.d("qrH+DfTlXqVZFeIEqEOPm8pi", 117703173),
         S.d("beg9VJ9ImWuCKDGaozRAERpCUpa4vsED", -1268774198),
         100,
         S.d("Cqkj0f97A9eoainVFpsJ8COz20PdK9KDA3Ogv9Dn57CVw5XMptdBDpgtVRUV7SgA3NJ/sCeIwAPSYY2vBjI=", -1823126884),
         50,
         2000
      );
      this.spamRange = var1.get(
         S.d("RqwrZiJPjUW0gRrPRAZxC2Ln", -1484615851),
         S.d("4LtoaNGo0Tr68/OQy66bxI7BjHQ=", 742768915),
         3.0,
         S.d(
            "SMj8EV5lLjO9KUDKJFFlVcymEqgMz9IbfO6BcSFkGawLw5pUYtAb0qsC0IjUgnBReO+kdOK8OjyY9yGfyo4MhJMDWbXiDr4iwAGHqkBAtTRJex23CI6Rcf9HuSTFYB/szmq+4Eov",
            -784032394
         ),
         2.0,
         8.0
      );
      this.holdingLeft = var1.get(
         S.d("5uhsPVXXhV2vRyTywo2GOBLc", -1211428687),
         S.d("KK7i9wLDtu3e+loI1fpXnwBc3sZxYZD1", -1537751380),
         false,
         S.d("vNaV4AHC9epDOagVZxyzyrssRCe4I+G6GHQFnRkTba/73yBmvFX5CYKLgfRHIANq0ycgFm94qdHKEshSZzc=", -550390846)
      );
      this.holdingRight = var1.get(
         S.d("oCxLef+EKJhTu9n5xtyXGwqW", 302469099),
         S.d("NQUqZdQvFDORaFRqezmRW40vJ6y9HYdMk8g=", -893081845),
         false,
         S.d("Q3ua81JmH4psyQtFwVboNF20NoYNa1sFRJyoYJZkqIs5rdLUH+3b+YjbP6oODKLkUnTagICwMTKxnvopyARUFg==", 128665750)
      );
      this.damaged = var1.get(
         S.d("GijI2HpbL3QGzoq3zCZahj5e", 756339038),
         S.d("ZxCQj7/C0loDaPseibw=", 210670259),
         false,
         S.d("HlEkCuePo4bxTpKn/2yIHkXBOcEDImq1/uiTm+jhK/gRPwTWlDDO1f94CXReuTFN28hcpw==", -1372983273)
      );
      this.ignoreTeammates = var1.get(
         S.d("1+IpsExZ8Ad0EhTcWgNHBlnB", 122044191),
         S.d("BPM5y70fMowas+Sh00e8CMz5ucIyrYNdUqqL5CsCRrQ=", -1106458680),
         true,
         S.d("KVxAquLwOEc+12/yczyfYXmiy20fxfrMAJcv5kbbJF4ANkmDxDRvJF61WWSQvS7uLviN2Xz5", -1548971563)
      );
      this.notChasing = var1.get(
         S.d("qaqnFsE7cpnXFEl6Bunkf6MQ", 133664868),
         S.d("/4luf+7XG3oXu3PlEXGoZ1pHCHufHEoal6RYswpVVCUeCA==", 694973836),
         true,
         S.d("V/njcS9rrElYNHHHu3eUEGqrezmN28f+UQj9fcB4nQw7vShc6fOBzVBQi6LLi8e1tf9Z9eNQlPv9QBmboYQ9W2DUG1LpegUo5nxxJsK7nqFATBKkDQlJBg==", -278387043)
      );
      this.onlyWhenTargeting = var1.get(
         S.d("M1OJ8vB5mYawPkSUpLfs/vtq", -1509692634),
         S.d("y9m/4bnah3LH9iu9rsN2nbBHuku1QnbG7m/5opDioBtJesu2I9A=", 1390413924),
         false,
         S.d("dBh5TZiQ2xiAiHybqDI4jbxldF5W+0/mi5qT98W1yHmo1qf0bEqQwEHWJbgOCY16INacN2gjcXyM3eAbYGnDFxhWtu5V6A==", -817207085)
      );
      this.randomHold = var1.get(
         S.d("VkRc3hLDcravLTW+tZyKsX3B", 1782290584),
         S.d("AxKo0ULBH+F6wHHIiEdERHikQ5CKLQ==", -1655638568),
         0,
         S.d(
            "nsaGaguj5Emkeg7Eg7jTiueapKHGUipy1NhH+aP/Tjn9+8duReaPeMDKjudABUGDwr+BvwYPya8y9nauoRYti1X1shKSS1dj5BnrJ0iswpfNtoCZBQQOXSb38lMfwPtWDPVa2IH/Y0Y=",
            1262364274
         ),
         0,
         300
      );
      this.notWhenKb = var1.get(
         S.d("yt7weOApHXuCtxTDzXgLhSxM", -28349619),
         S.d("epQA2YMJLWv9WQsSHAJ2mS8s/exZZ0+6+Mbk32B1DP2tIxvi", -590950604),
         false,
         S.d(
            "VNeH3eLBF0wUvv+Zo4BaIb4QO+95wIDmxFnEMBfJQw+Y03d4DpztFvq1PgFYYPYphfO/irUyPMxGDwIBJUN8pfakJDLOhfwgwEfNoRpNt6FfVZzCX9QVtUpsLWD+aNDQ5SUK81kBblFEL0WGv2ju5g==",
            -582521002
         )
      );
      this.notWhileBreaking = var1.get(
         S.d("xBKt8IJaj7NdeY7j8P36H2aH", -1741810410),
         S.d("pD9+5aiR731qHjunBdD/9aXLBxBRalnCFV3qvtVGl/Zlxbxe", 22663081),
         true,
         S.d(
            "VHDhUvAQmL2pR3RMQQQSpQpcs4X1PN9aM0QLuI+nYrIzAYQdkq600JDT/4aEBymt+yJCpC70cLFVfn6q1A4ytMQVBTlYfnSePWadfI104jopyraW8/mxQVPvKvyDU2m2BBXywcaXkNNa07U7wiZxYbxF5+AgN9YA+yI7es1hcNhUs0KJR/tkDX0geWfXy65jUiH+WJdziDv4AYwpJDJbbCx2T03qlWFClgxUNUozqJ8a5g==",
            2043282581
         )
      );
      this.forceAnimation = var1.get(
         S.d("KgqXW4l4+ZZPV/Db0u/9L0HV", 64856404),
         S.d("1MJnlVty7MNmQK+Ym/gT0mT6e5ii2BkZhFiwQHPuLizibea/yQuPM2hF", 1647479176),
         false,
         S.d(
            "vqYu6eLmwWdPqqZfE+V9KPrtGXTTc8udYvJYX5ECy8IuSha6/wIsJerN4bxYASfy6HTV4VU32v1abZI6Wl+dhImompAV9mj1DfeQee63GhCo+Umu8qDhqG6svQhkM8IAe/1b89ofympiL/vy90sRBJlqOdzO+yO4/HTuH2z97crrJ/l5zq5PTri3cXb0UAdafkltAcJEEQ3nnnwneYPPyjSD",
            1317424931
         )
      );
      this.wallHold = var1.get(
         S.d("nSvjwQk/qSJonRTBeBojp1it", 2006398888),
         S.d("9nR39Gt6Pday57e9BFs9sWe3YORvPowilos=", 953898273),
         400,
         S.d(
            "MKdZ/o1h+XulPCgxWdd3sMO1kov1tkgP6cYuHz86v0PGl7JI/T7JgaI0oF88h3xtt/bZccCD/+Ja01NRM7lXVbFjcmlrk+QJD53GpYbNdE22vuOTAx+wMzVIxM+K99fqRPIw3mPpSUGhm7Au8uGyTg6nLzsUUSRYtPIlGejkjxoFLwHRLmJ+A6v9Myiq3KtBGS7zaLPFx1lNtrdrXt9ZBtOGCTpAssC4RmrryX6ZMGawkAuA9l2v08a96hMHzaCoQ5Pnbj3HFtWavKQHStncUCgWfpsvpcH0Yp53wxe05w3og5p4aHoGdsaC8hb/AOaDJiAK1ZN0yfTzzaFFY9ZBCXf96pEdWPRca7Tqvi69SI3JhucSYHJm5dz0mcESJFWFXxaOZxi63NE1zXJ7",
            -81799566
         ),
         50,
         500
      );
      ConfigCategory var2 = var1.getCategory(S.d("AErJxw+53TVsC8v4wC64jn61", 2110988022));
      var2.remove(S.d("OxxQw+/uU1+q7j7U26L3Tjwc8vNqmD5qu0Pd6A==", -138901880));
      var2.remove(S.d("+8qscM8eYRH3MJMZEY0ev8RJoqp+1R1UuxFtsq6qZU5fzg==", 1360275519));
      var2.remove(S.d("2QBzkHC4npdqgaIEcluUQmLqUq0HMAlEUvY=", -1772165382));
      var2.remove(S.d("uy1s7s3IVGxgXbHyoaNAiA==", -891655921));
      var2.remove(S.d("oqh3mQEOfYLdYkJ4Hp0IK5ZAE40zl6TTLnK5pQrGRXXSLra1", 699878179));
      var2.remove(S.d("1Lx1/JTlyd9wameIaWoj9jtM", 538580532));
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
      Recovered_2t var0 = instance;
      ave var1 = ave.A();
      bew var2 = var1.h;
      if (var0 != null && var2 != null && var0.enabled.getBoolean() && var0.forceAnimation.getBoolean() && var0.engaged && !var2.bS() && holdingSword(var2)) {
         zx var3 = var2.bA();
         var2.a(var3, var3.l());
         animating = true;
      }
   }

   public static void afterFirstPerson() {
      if (animating) {
         animating = false;
         bew var0 = ave.A().h;
         if (var0 != null) {
            var0.bV();
         }
      }
   }

   public static void onVelocityHandled(hm var0) {
      Recovered_2t var1 = instance;
      ave var2 = ave.A();
      if (var1 != null
         && var1.enabled.getBoolean()
         && var1.notWhenKb.getBoolean()
         && var2.h != null
         && var0.a() == var2.h.F()
         && !OwnFireballs.pushingUs()
         && !Knockback.isEnvironmental(var0)) {
         var1.kbTicks = 5;
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.START) {
         this.tick++;
         ave var2 = ave.A();
         if (this.confirmTick < 0 && this.landedId >= 0 && this.tick > this.landedTick && var2.f != null) {
            pk var3 = var2.f.a(this.landedId);
            if (var3 instanceof wn && ((wn)var3).av > 0 && ((wn)var3).au == ((wn)var3).av) {
               this.confirmTick = this.tick;
            }
         }
      }
   }

   public static void onAttackSent(in var0) {
      Recovered_2t var1 = instance;
      ave var2 = ave.A();
      if (var1 != null && var2.f != null && var0.a() == in.a.b) {
         pk var3 = var0.a(var2.f);
         if (var3 instanceof wn) {
            if (var3.F() != var1.landedId || var1.tick - var1.landedTick >= 10) {
               var1.landedId = var3.F();
               var1.landedTick = var1.tick;
               var1.confirmTick = -1;
               var1.windowBlockFrom = -1;
            }
         }
      }
   }

   private boolean hitWindow(ave var1, bew var2) {
      if (this.landedId < 0) {
         return false;
      }

      pk var3 = var1.f.a(this.landedId);
      if (var3 instanceof wn && !var3.I) {
         int var4 = this.landedTick + 10 - 2;
         if (this.tick >= var4 || this.confirmTick < 0) {
            return false;
         }

         if (this.enemyNear(var1, var2, this.range.getDouble(4.0)) && (!this.damaged.getBoolean() || var2.au != 0 && !Knockback.hurtByEnvironment(var2))) {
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
      ave var2 = ave.A();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.h) {
         bew var3 = var2.h;
         boolean var4 = this.kbTicks > 0;
         if (this.kbTicks > 0) {
            this.kbTicks--;
         }

         if (this.enabled.getBoolean()
            && var2.f != null
            && var2.m == null
            && holdingSword(var3)
            && (!this.holdingLeft.getBoolean() || Mouse.isButtonDown(0))
            && (!this.holdingRight.getBoolean() || Mouse.isButtonDown(1))
            && (!this.notWhileBreaking.getBoolean() || !breakingBlock(var2))
            && (!this.onlyWhenTargeting.getBoolean() || Recovered_20.hasTarget())) {
            long var5 = System.currentTimeMillis();
            boolean var7;
            if (S.d("7aJ5JJabHtY=", 1630955007).equals(this.mode.getString())) {
               boolean var8 = this.enemyNear(var2, var3, this.spamRange.getDouble(3.0));
               boolean var9 = !this.damaged.getBoolean() || var3.au > 0 && !Knockback.hurtByEnvironment(var3);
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
            } else if (S.d("lFGtxoEc5r6mRWhh0L6vzWNRN18=", 1341070338).equals(this.mode.getString())) {
               var7 = this.hitWindow(var2, var3);
            } else {
               var7 = this.hurtTime(var2, var3, var5);
            }

            if (x.blocksSwordBlock()) {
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
            if (this.enabled.getBoolean() && var2.f != null && var2.m == null) {
               this.keepUseUpWhileBothHeld(var2, var3);
            }
         }
      }
   }

   public static boolean blocksRightClick() {
      Recovered_2t var0 = instance;
      if (var0 != null && var0.enabled.getBoolean()) {
         ave var1 = ave.A();
         return var1.h != null && var1.m == null && holdingSword(var1.h) && bothClicksHeld() && !var0.blockingNow;
      } else {
         return false;
      }
   }

   private static boolean bothClicksHeld() {
      return Mouse.isButtonDown(0) && Mouse.isButtonDown(1);
   }

   private void keepUseUpWhileBothHeld(ave var1, bew var2) {
      int var3 = var1.t.ag.i();
      if (!bothClicksHeld() || !var2.bW() && !this.useForcedUp) {
         if (this.useForcedUp) {
            this.useForcedUp = false;
            avb.a(var3, avh.a(var1.t.ag));
         }
      } else {
         avb.a(var3, false);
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

   private boolean hurtTime(ave var1, bew var2, long var3) {
      int var5 = var2.au;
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

   private boolean enemyNear(ave var1, bew var2, double var3) {
      wn var5 = this.nearestEnemy(var1, var2, var3);
      return var5 != null && (!this.notChasing.getBoolean() || !runningAway(var2, var5));
   }

   private boolean againstWall(ave var1, bew var2) {
      wn var3 = this.nearestEnemy(var1, var2, this.range.getDouble(4.0));
      if (var3 == null) {
         return false;
      }

      double var4 = var3.s - var2.s;
      double var6 = var3.u - var2.u;
      double var8 = Math.sqrt(var4 * var4 + var6 * var6);
      if (var8 < 0.001) {
         return false;
      }

      var4 /= var8;
      var6 /= var8;
      float var10 = var2.y * (float) (Math.PI / 180.0);
      if (-ns.a(var10) * var4 + ns.b(var10) * var6 <= 0.0) {
         return false;
      }

      int var11 = ns.c(var2.t + var2.aS());

      for (double var15 : WALL_STEPS) {
         cj var17 = new cj(ns.c(var2.s - var4 * var15), var11, ns.c(var2.u - var6 * var15));
         if (var1.f.p(var17).c().t().c()) {
            double var18 = Math.max(var17.n(), Math.min(var3.s, var17.n() + 1.0)) - var3.s;
            double var20 = Math.max(var17.p(), Math.min(var3.u, var17.p() + 1.0)) - var3.u;
            return Math.sqrt(var18 * var18 + var20 * var20) < 4.0;
         }
      }

      return false;
   }

   private wn nearestEnemy(ave var1, bew var2, double var3) {
      wn var5 = null;
      double var6 = Double.MAX_VALUE;

      for (Object var9 : var1.f.j) {
         wn var10 = (wn)var9;
         if (var10 != var2
            && !var10.I
            && !(var10.bn() <= 0.0F)
            && !Bots.isBot(var1, var10)
            && (!this.ignoreTeammates.getBoolean() || !Teams.isTeammate(var1, var10))) {
            double var11 = var2.g(var10);
            if (var11 <= var3 && var11 < var6) {
               var5 = var10;
               var6 = var11;
            }
         }
      }

      return var5;
   }

   private static boolean runningAway(bew var0, wn var1) {
      double var2 = var1.s - var0.s;
      double var4 = var1.u - var0.u;
      double var6 = Math.sqrt(var2 * var2 + var4 * var4);
      if (var6 < 0.001) {
         return false;
      }

      double var8 = ((var1.s - var1.P) * var2 + (var1.u - var1.R) * var4) / var6;
      return var8 > 0.12;
   }

   private static boolean holdingSword(bew var0) {
      zx var1 = var0.bA();
      return var1 != null && var1.b() instanceof aay;
   }

   private static boolean breakingBlock(ave var0) {
      return Mouse.isButtonDown(0) && var0.s != null && var0.s.a == auh.a.b;
   }

   private void drive(ave var1, boolean var2) {
      avb.a(var1.t.ag.i(), var2);
      this.holding = true;
   }

   private void stop(ave var1) {
      if (this.holding) {
         avb.a(var1.t.ag.i(), avh.a(var1.t.ag));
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
