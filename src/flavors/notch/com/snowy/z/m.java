package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.EntityJoinWorldEvent;
import com.snowy.core.event.RenderWorldLastEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.module.Mod;
import com.snowy.rotation.AngleUtils;
import com.snowy.rotation.RotationManager;
import com.snowy.util.Bots;
import com.snowy.util.Claims;
import com.snowy.util.GameAccess;
import com.snowy.util.OwnFireballs;
import com.snowy.util.Teams;
import com.snowy.util.TickActions;
import com.snowy.util.WorldDraw;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;
import org.lwjgl.input.Mouse;

public final class m extends Mod {
   public static final int PRIORITY = 92;
   private static final double FIRST_SEEN = 3.0;
   private static final double LOOK_AHEAD = 3.0;
   private static final double INSET = 0.1;
   private final Property range;
   private final Property fov;
   private final Property speed;
   private final Property toEnemies;
   private final Property once;
   private final Property withBlocks;
   private final Property withProjectiles;
   private final Property sneak;
   private final Property showTarget;
   private final Property glow;
   private final Set<Integer> far = new HashSet<>();
   private final Set<Integer> near = new HashSet<>();
   private final Set<Integer> present = new HashSet<>();
   private final Random random = new Random();
   private ws target;
   private boolean aiming;
   private int returnLeft;
   private int hitInReach = -1;

   public m(Configuration var1) {
      super(
         var1,
         S.d("qwUbS9iMMinnhOJtZiCZdmvuOdiI0QmzVaQ=", -747100109),
         S.d("2iUCFNWzS+IeHXqe", -998945081),
         S.d(
            "7r4pB2FOsBrHbmzjiwrctB6Ys8jPZFF7rTF3EnDfECQPRZ5JoOWZ6/ULwG4r3Cv1tqqqj0QNz0WwypbzVsRAl4czYAemMHSH+sSghozThBd4ff3qedUvxlm6wn/dOiDc3cwfhGr5+TepAdVeEcqLVM5GGR48fqNjcUY=",
            -1833736574
         )
      );
      Claims.register(this, 92, new Claims.Holder() {
         @Override
         public boolean holds(Claims.Resource var1) {
            return m.this.aiming && (var1 == Claims.Resource.LOOK || var1 == Claims.Resource.CLICKS);
         }
      });
      this.range = this.dec(
         S.d("yspEQv9ma1wAbw+qn5k=", 658949394),
         S.d("+KFq9/7O5ovq8A==", -801106987),
         5.0,
         3.0,
         8.0,
         S.d("kL5Nnbuko0Rf3G4X354=", 133769371),
         S.d("CbzZiZzo6ngV0G7c3MQ+wLCBzuLdAe79X+AtiLx0tsY5N98ffVwmKghhCA6oz3Rz0lq7Vx+R4RHMlyCNfDiLmGA/vUtiXQj2YyRpFfFPM/VqIAxlnFODruig0E+6xH+5jNI=", 2058174977)
      );
      this.fov = this.num(
         S.d("XLbsmpcxeU37r/BPZHY=", 532114470),
         S.d("AOHFJIYW", -834237620),
         360,
         1,
         360,
         S.d("ubc=", -1572672065),
         S.d("gd32i+DJ0nB6/4wE/zAw5hgFuz7XwWdWjjQy4HABXILQUqLV6Xes5FuM38Ho960tilN9mEQJEDano2zn2TioPZbFXTCLstu3zUeihCkD3APXoCllvC9wQyyheqE=", -1278124011)
      );
      this.speed = this.num(
         S.d("fVhewQ7t1C57PMFb6Cc=", 2037607862),
         S.d("JRdg7mLOvj0GYyM0eNEvWyPS1W0=", 1700168105),
         30,
         1,
         30,
         "",
         S.d("W06NZF0GZyzia28OvU6vsJTkw1hk4M7O+jbUCv9mXm2Y7reAXRKdDOvz0q3AbEZya9QSUg==", 1950684682)
      );
      this.toEnemies = this.bool(
         S.d("JI2pJ2GLTp3rkR9SMWE=", 185441506),
         S.d("ZQeKfiQJqSgIq+VQHHl1elBvGHStUGZRA5VyWE0f", 1471140825),
         true,
         S.d("oRKP2zX7KJvBYBSDHOkxTDcYD9LToN06K0g0MC5mAv5BkehIaLuL0Y5PTd7RTIa8CvuEKh+V5cexQo3Y0sqSP27rvJwi/7sbmrA+zElEGXk9Z3RQ0jbBjQqDvHTpkWwn", 1441143688)
      );
      this.once = this.bool(
         S.d("ZdR2A6SN8honfI6WV58=", 186987402),
         S.d("pzIo0/T5GKZB6sH8jqHATtMd8JMToo0K5/I=", -586243697),
         false,
         S.d(
            "e7GObS6HEgLM4438MlxvdujU1iSVAv3Mf9ayTA/hzADDVsF0+n8TD7R/IlNKTsiTNZepcNe5CXLGB62l7mZQcWv5qpNASnSLiwlXGbnoPSWkwvOfij7KnI+PxXr6jGHwiSqSsvO+hZUtnrrL6Pp0tq9xUCHwmkaKst41SCePfPfi2SRTnEzwjbLbNpy7rsYze56D57UdJ9NEpaZo",
            727028175
         )
      );
      this.withBlocks = this.bool(
         S.d("+gWFUKfP2UUIsMC7EcvEiLwo8G8=", 285725593),
         S.d("Ep0of+0KgKucUwSRQbfgAFcbKwXnaDXJKAGjyg==", 1248270007),
         false,
         S.d("dw4JM5M9n/Fpi10MNk+AFytJDJIClIv/wp7lE5ANx3xGx4pApbYGqvFG7XBFNGi6SKi1/N8WF7Inx0mu+TrpKG9czRm1yZnLVVGKe/31NRTb7Rlb", -988477839)
      );
      this.withProjectiles = this.bool(
         S.d("l+qEFApo7+UVNl+AFssQRBZwTn0=", 1369269592),
         S.d("WiPh9Zy1HZjdtapV+g8YEKEeIrLYzClo1MlYSkiO7/M=", -559226020),
         false,
         S.d(
            "egrIarttQJAaLbZR5xa7B+luUD3s43ffkTqG48bKj/zEnDkigvffpCSgbQI8hTNnX765Ve2xD88LnF8qkvwc4DBnL6Ka/QpUKY1xn1q5Pao9PyffUpOHOIlAwH2lBskglOiDYbylFmg=",
            539591146
         )
      );
      this.sneak = this.bool(
         S.d("C6Cl5NGaI61f1Ez8GBp48iuQVVg=", -352849048),
         S.d("CawulwFBSz2F4A==", 997718339),
         false,
         S.d(
            "3V9p6xzOEGcHZxWx0AFXCA+sh0wVf5L9w2fv6iFrG6n2XD9d9M/3MPCVaZ5+wlvWQoO5vUTNr7d4I2c5+WYHXuFjXu7A+5+DHrUUTs75mHfus+6uH36whv5oKkddhl6mlASPsWSdN4QXpxdGe65smPir",
            1819472939
         )
      );
      this.showTarget = this.bool(
         S.d("L2zsNSzXj2MVIjsJSBw=", -944365553),
         S.d("Gh1ygLjqDyPJLUeLl3dMONTGY/r/5A==", 939975305),
         true,
         S.d("1kg2GdV1WKoAG0k8AkftLagOZqByOi/mhhOwVlmvjmwVC30QdSBiLg6gECT3tDKgEcUeelQ3pAA/hbR3ec0=", 1841110340)
      );
      this.glow = this.bool(
         S.d("ub3YK12K54evD/2rmw4=", -1653908355), S.d("/xLxBmO3Hps=", -1265782119), true, S.d("Z/bksTSc36+WC5TlUX8qes4C/o+G6J13EYh1mA==", 1366452477)
      );
      this.shownWhen(this.glow, this.whenOn(this.showTarget));
   }

   @SubscribeEvent
   public void onJoin(EntityJoinWorldEvent var1) {
      if (var1.entity == ave.A().h) {
         this.far.clear();
         this.near.clear();
         this.hitInReach = -1;
      }
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      ave var2 = ave.A();
      bew var3 = var2.h;
      if (var1.phase == TickEvent.Phase.START && var1.player == var3 && var3 != null && this.on()) {
         this.sort(var2, var3);
         boolean var4 = this.aiming;
         this.aiming = false;
         this.target = var2.m == null && this.allowed(var3) ? this.find(var2, var3) : null;
         RotationManager var5 = RotationManager.get();
         if (this.target == null) {
            this.hitInReach = -1;
            this.turnBack(var3, var5, var4);
         } else {
            if (turns(var3) && !Claims.blocked(this, Claims.Resource.LOOK)) {
               this.returnLeft = 0;
               float var6 = var5.getSentYaw();
               float var7 = var5.getSentPitch();
               float[] var8 = this.aim(var2, var3, this.target, var6, var7);
               float[] var9 = AngleUtils.step(var6, var7, var8[0], var8[1], this.speed.getInt(30), 1.0F, 0, null);
               float var10 = var2.t.a;
               float var11 = AngleUtils.quantize(var9[0], var6, var10, true);
               float var12 = AngleUtils.clampPitch(AngleUtils.quantize(var9[1], var7, var10, false));
               this.aiming = var5.aim(this, 92, var11, var12, true);
            } else {
               this.turnBack(var3, var5, var4);
            }

            if (!TickActions.busy()) {
               if (this.once.getBoolean()) {
                  if (pointedAt(var2, var3, var5.getSentYaw(), var5.getSentPitch()) != this.target) {
                     this.hitInReach = -1;
                  } else if (this.hitInReach != this.target.F()) {
                     var3.bw();
                     var2.c.a(var3, this.target);
                     this.hitInReach = this.target.F();
                  }
               } else {
                  var3.bw();
                  if (distance(var3, this.target) <= this.range.getDouble(5.0)) {
                     var2.c.a(var3, this.target);
                  }
               }
            }
         }
      }
   }

   private void sort(ave var1, bew var2) {
      this.present.clear();

      for (pk var4 : var1.f.f) {
         if (var4 instanceof ws) {
            Integer var5 = var4.F();
            this.present.add(var5);
            if (!this.far.contains(var5) && !this.near.contains(var5)) {
               (distance(var2, var4) > 3.0 ? this.far : this.near).add(var5);
            }
         }
      }

      this.far.retainAll(this.present);
      this.near.retainAll(this.present);
   }

   private void turnBack(bew var1, RotationManager var2, boolean var3) {
      if (var3) {
         this.returnLeft = 3;
      }

      if (this.returnLeft > 0 && !var2.takenOver(this)) {
         float var4 = var2.getSentYaw();
         float var5 = var2.getSentPitch();
         float var6 = 1.0F / this.returnLeft--;
         float var7 = var4 + (var1.y - var4) * var6;
         float var8 = var5 + (var1.z - var5) * var6;
         if (this.returnLeft > 0) {
            var2.aim(this, 10, var7, var8, true);
         }
      } else {
         this.returnLeft = 0;
      }
   }

   private boolean allowed(bew var1) {
      if (var1.v()) {
         return false;
      }

      zx var2 = var1.bA();
      if (var2 != null) {
         if (!this.withBlocks.getBoolean() && var2.b() instanceof yo && Mouse.isButtonDown(1)) {
            return false;
         }

         if (!this.withProjectiles.getBoolean()
            && (var2.b() instanceof yt || var2.b() instanceof aaw || var2.b() instanceof zg || var2.b() instanceof zk || var2.b() instanceof zm)) {
            return false;
         }
      }

      return !var1.bS();
   }

   private static boolean turns(bew var0) {
      zx var1 = var0.bA();
      return var1 == null || var1.b < 1 || !(var1.b() instanceof yo) && !(var1.b() instanceof yt) && !(var1.b() instanceof zm);
   }

   private ws find(ave var1, bew var2) {
      if (var2.bA.c) {
         return null;
      }

      double var3 = this.range.getDouble(5.0) + 3.0;
      int var5 = this.fov.getInt(360);
      ws var6 = null;
      double var7 = Double.MAX_VALUE;

      for (pk var10 : var1.f.f) {
         if (var10 instanceof ws && this.far.contains(var10.F()) && !OwnFireballs.isOurs(var10) && !hasNaN(var10.aR())) {
            double var11 = distance(var2, var10);
            if (!(var11 > var3) && !(var11 >= var7) && !(angleTo(var2, var10) > var5)) {
               var6 = (ws)var10;
               var7 = var11;
            }
         }
      }

      return var6;
   }

   private float[] aim(ave var1, bew var2, ws var3, float var4, float var5) {
      if (this.toEnemies.getBoolean()) {
         ArrayList var6 = new ArrayList();

         for (wn var8 : var1.f.j) {
            if (var8 != var2 && var8.ax == 0 && !var8.ax() && !Teams.isTeammate(var1, var8) && !Bots.isBot(var1, var8)) {
               var6.add(var8);
            }
         }

         final bew var19 = var2;
         Collections.sort(var6, new Comparator<wn>() {
            public int compare(wn var1, wn var2x) {
               return Double.compare(var19.h(var1), var19.h(var2x));
            }
         });

         for (wn var9 : var6) {
            float[] var10 = lookAt(var2, var9.s, var9.t + var9.aS() * 0.6, var9.u, var4);
            if (this.reaches(var1, var2, var3, var10[0], var10[1])) {
               return var10;
            }
         }
      }

      aui var18 = var2.e(1.0F);
      aug var20 = grown(var3);
      if (var20.a(var18)) {
         return new float[]{var4, var5};
      }

      double var22 = clamp(var18.a, var20.a + 0.1, var20.d - 0.1);
      double var23 = clamp(var18.b, var20.b + 0.1, var20.e - 0.1);
      double var12 = clamp(var18.c, var20.c + 0.1, var20.f - 0.1);
      float[] var14 = lookAt(var2, var22, var23, var12, var4);
      float var15 = var14[0] - var4;
      float var16 = var14[1] - var5;
      float var17 = 1.0F - 0.5F * Math.max(0.0F, this.random.nextFloat() * 0.2F - 0.1F);
      var15 = Math.abs(var15) <= 1.0F ? 0.0F : var15 * var17;
      var16 = Math.abs(var16) <= 1.0F ? 0.0F : var16 * var17;
      return new float[]{var4 + var15, ns.a(var5 + var16, -90.0F, 90.0F)};
   }

   private boolean reaches(ave var1, bew var2, ws var3, float var4, float var5) {
      if (this.once.getBoolean()) {
         return pointedAt(var1, var2, var4, var5) == var3;
      }

      aui var6 = var2.e(1.0F);
      double var7 = this.range.getDouble(5.0);
      aug var9 = grown(var3);
      return var9.a(var6) || var9.a(var6, var6.b(lookX(var4, var5) * var7, lookY(var5) * var7, lookZ(var4, var5) * var7)) != null;
   }

   private static pk pointedAt(ave var0, bew var1, float var2, float var3) {
      double var4 = var0.c.d();
      boolean var6 = var0.c.i();
      aui var7 = var1.e(1.0F);
      double var8 = lookX(var2, var3);
      double var10 = lookY(var3);
      double var12 = lookZ(var2, var3);
      auh var14 = var0.f.a(var7, var7.b(var8 * var4, var10 * var4, var12 * var4), false, false, true);
      double var15 = var6 ? 6.0 : var4;
      double var17 = var14 != null ? var14.c.f(var7) : var15;
      aui var19 = var7.b(var8 * var15, var10 * var15, var12 * var15);
      pk var20 = null;
      aui var21 = null;
      double var22 = var17;

      for (pk var26 : var0.f.b(var1, var1.aR().a(var8 * var15, var10 * var15, var12 * var15).b(1.0, 1.0, 1.0))) {
         if (var26.ad() && (!(var26 instanceof wn) || !((wn)var26).v())) {
            float var27 = var26.ao();
            aug var28 = var26.aR().b(var27, var27, var27);
            auh var29 = var28.a(var7, var19);
            if (var28.a(var7)) {
               if (var22 >= 0.0) {
                  var20 = var26;
                  var21 = var29 == null ? var7 : var29.c;
                  var22 = 0.0;
               }
            } else if (var29 != null) {
               double var30 = var7.f(var29.c);
               if (var30 < var22 || var22 == 0.0) {
                  if (var26 != var1.m || var1.canRiderInteract()) {
                     var20 = var26;
                     var21 = var29.c;
                     var22 = var30;
                  } else if (var22 == 0.0) {
                     var20 = var26;
                     var21 = var29.c;
                  }
               }
            }
         }
      }

      if (var20 != null && !var6 && var4 > 3.0 && var7.f(var21) > 3.0) {
         return null;
      } else {
         return var20 == null || !(var22 < var17) && var14 != null ? null : var20;
      }
   }

   private static double lookX(float var0, float var1) {
      return ns.a(-var0 * (float) (Math.PI / 180.0) - (float) Math.PI) * -ns.b(-var1 * (float) (Math.PI / 180.0));
   }

   private static double lookY(float var0) {
      return ns.a(-var0 * (float) (Math.PI / 180.0));
   }

   private static double lookZ(float var0, float var1) {
      return ns.b(-var0 * (float) (Math.PI / 180.0) - (float) Math.PI) * -ns.b(-var1 * (float) (Math.PI / 180.0));
   }

   private static aug grown(pk var0) {
      float var1 = var0.ao();
      return var0.aR().b(var1, var1, var1);
   }

   private static double distance(bew var0, pk var1) {
      aui var2 = var0.e(1.0F);
      aug var3 = grown(var1);
      if (var3.a(var2)) {
         return 0.0;
      }

      double var4 = clamp(var2.a, var3.a, var3.d) - var2.a;
      double var6 = clamp(var2.b, var3.b, var3.e) - var2.b;
      double var8 = clamp(var2.c, var3.c, var3.f) - var2.c;
      return Math.sqrt(var4 * var4 + var6 * var6 + var8 * var8);
   }

   private static float angleTo(bew var0, pk var1) {
      aui var2 = var0.e(1.0F);
      if (grown(var1).a(var2)) {
         return 0.0F;
      }

      float var3 = (float)Math.toDegrees(Math.atan2(var1.u - var2.c, var1.s - var2.a)) - 90.0F;
      return Math.abs(ns.g(var3 - var0.y)) * 2.0F;
   }

   private static boolean hasNaN(aug var0) {
      return Double.isNaN(var0.a) || Double.isNaN(var0.b) || Double.isNaN(var0.c) || Double.isNaN(var0.d) || Double.isNaN(var0.e) || Double.isNaN(var0.f);
   }

   private static double clamp(double var0, double var2, double var4) {
      return var0 < var2 ? var2 : (var0 > var4 ? var4 : var0);
   }

   private static float[] lookAt(bew var0, double var1, double var3, double var5, float var7) {
      aui var8 = var0.e(1.0F);
      double var9 = var1 - var8.a;
      double var11 = var3 - var8.b;
      double var13 = var5 - var8.c;
      double var15 = Math.sqrt(var9 * var9 + var13 * var13);
      float var17 = (float)Math.toDegrees(Math.atan2(var13, var9)) - 90.0F;
      float var18 = (float)(-Math.toDegrees(Math.atan2(var11, var15)));
      return new float[]{var7 + ns.g(var17 - var7), ns.a(var18, -90.0F, 90.0F)};
   }

   @Override
   protected void onInput(beu var1) {
      if (this.aiming && this.sneak.getBoolean() && !var1.d) {
         var1.d = true;
         var1.b *= 0.3F;
         var1.a *= 0.3F;
      }
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      ws var2 = this.target;
      if (this.on() && this.showTarget.getBoolean() && var2 != null && !var2.I) {
         float var3 = GameAccess.renderPartialTicks();
         aug var4 = WorldDraw.box(var2, var3, 0.1);
         int var5 = WorldDraw.themeTop();
         int var6 = WorldDraw.themeBottom();
         WorldDraw.begin(true);
         WorldDraw.fill(var4, WorldDraw.withAlpha(var5, 42), WorldDraw.withAlpha(var6, 20));
         WorldDraw.box(var4, var5, var6, 1.0F, this.glow.getBoolean());
         WorldDraw.end();
      }
   }

   @Override
   protected void onDisable() {
      this.aiming = false;
      this.target = null;
      this.far.clear();
      this.near.clear();
      this.hitInReach = -1;
   }
}
