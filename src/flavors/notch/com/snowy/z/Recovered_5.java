package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderGameOverlayEvent;
import com.snowy.core.event.RenderWorldLastEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.module.Mod;
import com.snowy.rotation.AngleUtils;
import com.snowy.rotation.RotationManager;
import com.snowy.util.Claims;
import com.snowy.util.GameAccess;
import com.snowy.util.PlaceWatch;
import com.snowy.util.WorldDraw;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import org.lwjgl.input.Mouse;

public final class Recovered_5 extends Mod {
   public static final int PRIORITY = 80;
   public static final String DEFAULT = S.d("hTJ3eUdqedOpWw8NURc=", -1891707340);
   public static final String BACKWARDS = S.d("oZTFkHqBp5PPvbBLB6nLzA4z", -799442515);
   public static final String SIDEWAYS = S.d("wJS6SqUOgywUbuDn/gBfDA==", 1458580641);
   private static final double[] INNER = new double[]{0.21875, 0.28125, 0.34375, 0.40625, 0.46875, 0.53125, 0.59375, 0.65625, 0.71875, 0.78125};
   private static final double MARGIN = 0.15;
   private static final double CLICK_MARGIN = 0.1;
   private static final float YAW_DRIFT = 2.0F;
   private static final float PITCH_DRIFT = 4.5F;
   private final Property rotation;
   private final Property keepY;
   private final Property keepYOnUse;
   private final Property tower;
   private final Property multiPlace;
   private final Property swing;
   private final Property autoSwitch;
   private final Property sprint;
   private final Property counter;
   private final Property showTarget;
   private final Property glow;
   private final Recovered_23 blocks = new Recovered_23();
   private final Random random = new Random();
   private float yaw;
   private float pitch;
   private boolean looked;
   private boolean found;
   private int rotationDelay;
   private int startY;
   private double lastX;
   private double lastZ;
   private int stage;
   private boolean tellying;
   private float tellyPitch;
   private boolean aiming;
   private static Recovered_5 instance;
   private int returnLeft;
   private int previousSlot = -1;
   private int heldSlot = -1;
   private boolean swapArmed;
   private boolean placedThisTick;
   private cj spot;
   private float driftYaw;
   private float driftPitch;
   private float driftYawTo;
   private float driftPitchTo;
   private int driftLeft;

   public static boolean blocksSprint() {
      Recovered_5 var0 = instance;
      return var0 != null && var0.aiming && !var0.sprint.getBoolean() && !var0.tellying;
   }

   public Recovered_5(Configuration var1) {
      super(
         var1,
         S.d("/gtr2X78lWjeFU6MnbkRbA==", 609308449),
         S.d("9iUeeA4G0BbvaW5A", 669048307),
         S.d("orhLvm/fR9hyxGtF7J3cVLle1zrUfy4NF+1FyUuPR4W2jHFsbpnSknJpvvZKcRtrgkonmZkW8RbrqTuOChrVCo2QihLPjBMf", 455692703)
      );
      instance = this;
      Claims.register(this, 80, new Claims.Holder() {
         @Override
         public boolean holds(Claims.Resource var1) {
            return Recovered_5.this.aiming && var1 != Claims.Resource.ATTACK;
         }
      });
      var1.getCategory(this.cat).remove(S.d("rqmLaKcyQTS7quDgjUybuGXY8cM=", -755786646));
      var1.getCategory(this.cat).remove(S.d("Gfvdn19nU0wT7g==", 1462591494));
      var1.getCategory(this.cat).remove(S.d("FC1mC2HKiMnnyg==", 831660039));
      this.rotation = this.mode(
         S.d("Csh5dIArfi6ppagdJqlaqQ==", 1894497034),
         S.d("piebsoHfusI=", -1897227653),
         S.d("ttZZx8qC8FGc/T2WDvybINO9", 1158866405),
         new String[]{S.d("SmOB4CSMoFCmx5L2s0c=", -1315139955), S.d("32S3rlL9L0Othwx2nNGdyPA0", 1167553372), S.d("BPiuDpEpyZ6EmiaZMd8xWw==", -448786550)},
         S.d(
            "DIC4ZtYafpX5MW3aovpfUSpA1+VOK/d87X8+AymKvUN565Z0zjd/iDxytk7PUgtgfJuE3V3monFAvY2lEvBS4v471DyFr6hGP/a8CwcrzSkqfV2TmHYKL5okoInfUrVl/wbq3hh0f2CX1Ri0CQExHOAcb9EZeaWgXIRjgZ1YG+leZQNXWfQWItBKiCeDn48ZB/yb2IPgbTgAm45xaLDpCs7BUz7cGlvpwkYmXq54nocfa0D31lU1wWTC68dX0u7RCcfsrGYxXf16Le7jn0yCFkQQ9UQFzBrV8PlAR0TfFSquiFBeRtH9v9QtiC4AEY3Nie5fvxmueIizT3nIL9RlnPdePkguf08k",
            1095969702
         )
      );
      this.keepY = this.bool(
         S.d("qwyNPPR3PNRqsGm+INh3bQ==", -2142948887),
         S.d("NI9qXBq/gY3b1Erj", -1404910616),
         false,
         S.d(
            "zX0wEHk4bZIAtJEyMmR1UPDUFrUDx6KvUbU7RO3SURe2Cg/aLj05NTpuC9njoX1BUPaJAXgjHykf0QLeqmri0deJQvSArIO2bUIc/Ofdk/CpNCUZ1vL9o5Kolk8x+qB0U+ku7I5i189RU18PkueNUo+0",
            -1815364429
         )
      );
      this.keepYOnUse = this.bool(
         S.d("c1Jum5v3x95nULQoEw16zg==", 1692202028),
         S.d("HjYyJ98pBh/PWbKWCHHcUdYuYTVolqP+XIwegg8fxP/qbq4dnvBP64T4", -1347106204),
         false,
         S.d("9GaQntSeZ5iGeP1c2kzJli0S51REuAw8Gs+sdEPODdfduDb6s26ncFHBYfoV0N//lx0X7chAVZNP45LhAGly4iD7764/k7qHsu5+zQ==", 1205995252)
      );
      this.shownWhen(this.keepYOnUse, this.whenOn(this.keepY));
      this.tower = this.bool(
         S.d("fg3hspW+47WV3+1RC5ZfCQ==", -1951213208),
         S.d("OAl4nBC2UNwoKw==", -122317348),
         false,
         S.d("oUbaJ4+sFHE6V8hlAow8Q306zweKj40wEqhTA9BT72R8B+1fkVR6FuVmi35x516Lj+irjvHnwOfUY0bd", -2047795359)
      );
      this.multiPlace = this.bool(
         S.d("VqRnItZEvK2o8Q+rwwW3cg==", -746120988),
         S.d("GbORuZah0NPXx/xd7CMqh9EIOukKSg==", 2034341836),
         true,
         S.d("KS7eT7m5WI5BWJai8TsftPkLKPX66iAgnuxBfd/j2jou9pq7oQ+jjmAQZbK6YUpcoJzCtgXuMi21F57rY+Ks9CcqlezLIHwvqcbM/lNEGhmBNEXi", -1880503714)
      );
      this.swing = this.bool(
         S.d("69SZmM+vkt5XHELGFj0=", 1673498067),
         S.d("TNcFgHUIwd1bMg==", -406571113),
         true,
         S.d("KQQRe31R7z7d7G8xo9PfiDNp2nItZT/2/mv8QAvI3R4ZBp/RvHCC+2dn27kaQBnRQ+VQDZT/6uzrRshgUeZJFxfII/78rA==", 1273502273)
      );
      this.autoSwitch = this.bool(
         S.d("isl+y94s853GlwVgl+M=", -279628123),
         S.d("GpkRP2rAkgBtFqNdlWOCkLiTCeXUiw==", -1803712014),
         true,
         S.d("hzbDSmeyQUkqRYQKlMaCbiGne5M4CTFdzHT3WHS9FtwNY6F+IULyZjW2gKubZbEpp+8RYeEUuF0liURiCavUD5VgWGPycRGUG99TiusppBeZ3ob9Ke/nJQh9BW3L6w==", -1470958576)
      );
      this.sprint = this.bool(
         S.d("e4SfWQdt8c4bEku84gn4wg==", 513322559),
         S.d("//zNXczPk1IJPILU", -1173622995),
         false,
         S.d("84UgmFTF/Zj8z9exokV9uBl0hue9cgPI2BrQr+e9Z8+WAP64NVoPC7h5o4K6i74fsqdt1gH5MnxQcyvF6/nA18cNjr2XI2A0Pa2HYvz4cE0CcpdfUbdL3A==", 1788020780)
      );
      this.counter = this.bool(
         S.d("1LCGXr+gCo/BTutE0ng=", 67508825),
         S.d("NmhvOrqI1BGEaklUzbQZggatUTY6eg==", 1179541607),
         true,
         S.d("Gu8e21bQpxyAWdFCHZ4k9iktG7GcGggBx5CsbhgyiyHXTYqq+T0mhAAaIIRknXnyX63vWULoPArojfqM4SgiDvXrR0x+16v3+yOO/meAhiO3KLVPYoQ=", 1679916163)
      );
      this.showTarget = this.bool(
         S.d("Uh5DjFdX0tu4I+L+T4s=", 233701721),
         S.d("vWKIZbUP4e+gMSiVtaMcekbXu1lGgg==", -1877494877),
         true,
         S.d("pFb19UvhQ0qv3iEwTq9/1wZCBppcHnVh41QTJZPv7LPNNsxstDMvHWFQDcfgX9rCUK8OKyM2pbyjcozSx9draQ==", -111133225)
      );
      this.glow = this.bool(
         S.d("V6Gs0rzMQP+uoHBCQXw=", 1329406986),
         S.d("4IAfoG0g5EQ=", -315259341),
         true,
         S.d("fYXRAO/M2t804Enoyv6C0jHvY9xrZW6hACNMNMAN5eE09M/xicaRGrKz/78zfJRBLuCGqEsLHWkbmw==", 626165426)
      );
   }

   @Override
   public String suffix() {
      return this.rotation.getString();
   }

   @Override
   protected void onEnable() {
      ave var1 = ave.A();
      this.startY = var1.h != null ? ns.c(var1.h.t) : 256;
      this.lastX = var1.h != null ? var1.h.s : 0.0;
      this.lastZ = var1.h != null ? var1.h.u : 0.0;
      this.previousSlot = -1;
      this.heldSlot = -1;
      this.swapArmed = false;
      this.placedThisTick = false;
      this.driftLeft = 0;
      this.returnLeft = 0;
      this.rotationDelay = 3;
      this.stage = 0;
      this.looked = false;
      this.found = false;
      this.tellying = false;
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      ave var2 = ave.A();
      bew var3 = var2.h;
      if (var1.phase == TickEvent.Phase.START && var1.player == var3 && var3 != null && var2.f != null) {
         boolean var4 = this.aiming;
         this.aiming = false;
         this.spot = null;
         this.placedThisTick = false;
         RotationManager var5 = RotationManager.get();
         if (this.on()
            && var2.m == null
            && !Claims.blocked(this, Claims.Resource.LOOK)
            && !var3.bA.b
            && Recovered_1g.count(var3) > 0
            && this.holdBlocks(var2, var3)) {
            this.returnLeft = 0;
            if (this.rotationDelay > 0) {
               this.rotationDelay--;
            }

            float var6 = var5.getSentYaw();
            float var7 = var5.getSentPitch();
            boolean var8 = moveKeys(var2);
            boolean var9 = var2.t.ac.d();
            if (var3.C) {
               if (this.stage > 0) {
                  this.stage--;
               }

               if (this.stage == 0 && this.keepY.getBoolean() && !var9 && (!this.keepYOnUse.getBoolean() || Mouse.isButtonDown(1) || var2.t.ag.d())) {
                  this.stage = 1;
               }

               this.startY = ns.c(var3.t);
            }

            int var10 = ns.c(var3.t);
            int var11 = (this.stage > 0 ? Math.min(this.startY, var10) : var10) - 1;
            boolean var12 = var3.C && var8 && hasHeadroom(var2, var3) && (this.stage > 0 || this.tower.getBoolean() && var9);
            boolean var13 = this.tellying && !var3.C;
            double var14 = var3.s + (var3.s - this.lastX);
            double var16 = var3.u + (var3.u - this.lastZ);
            double var18 = var3.t + (var3.C ? 0.0 : var3.w);
            this.lastX = var3.s;
            this.lastZ = var3.u;
            double var20 = var2.c.d();
            boolean var22 = false;
            Recovered_5.Target var23 = null;
            cj var24 = openSpot(var2, var3.s, var3.u, var11);
            if (var24 != null && this.rotationDelay <= 0 && !var12 && !var13 && var4) {
               auh var25 = Recovered_1g.trace(var2, var3.e(1.0F), var6, var7, var20);

               for (Recovered_5.Target var27 : locate(var2, var24, var3.s, var3.t, var3.u)) {
                  if (landsInside(var25, var27, 0.1)) {
                     var27.hit = var25.c;
                     var22 = this.place(var2, var3, var27);
                     var23 = var22 ? var27 : null;
                     break;
                  }
               }
            }

            if (var22 && this.multiPlace.getBoolean()) {
               cj var42 = new cj(ns.c(var14), var11, ns.c(var16));
               if (Recovered_1g.open(var2, var42)) {
                  auh var44 = Recovered_1g.trace(var2, var3.e(1.0F), var6, var7, var20);
                  if (var44 != null && var44.a == auh.a.b && var42.equals(var44.a().a(var44.b)) && var44.b != cq.a) {
                     Recovered_5.Target var46 = new Recovered_5.Target(var44.a(), var44.b);
                     var46.hit = var44.c;
                     this.place(var2, var3, var46);
                  }
               }
            }

            aui var43 = var13 ? var3.e(1.0F) : new aui(var14, var18 + var3.aS(), var16);
            cj var45 = var13 ? var24 : openSpot(var2, var14, var16, var11);
            if (var45 == null && !var13) {
               var45 = openSpot(var2, var3.s, var3.u, var11);
            }

            String var47 = this.rotation.getString();
            float var28 = movementYaw(var2, var3);
            float var29 = near(var28 - 180.0F, var6);
            float var30 = diagonal(var28) ? var29 : near(var28 - 135.0F * ((var28 + 180.0F) % 90.0F < 45.0F ? 1.0F : -1.0F), var6);
            float var31 = S.d("3mzhGy4VqUwKkkxW1GSsOVUF", -1749625153).equals(var47) ? var29 : var30;
            if (!this.looked) {
               this.yaw = var31;
               this.pitch = 85.0F;
               this.looked = true;
            } else if (!this.found) {
               this.yaw = var31;
            }

            Recovered_5.Target var32 = null;
            if (var45 != null) {
               for (Recovered_5.Target var34 : var13 ? locate(var2, var45, var3.s, var3.t, var3.u) : locate(var2, var45, var14, var18, var16)) {
                  var32 = this.aim(
                     var2, var34, var43, near(this.yaw, var6), this.pitch, S.d("2p00noZ16nt1PfKq8BE=", 1428388091).equals(var47) ? var28 : Float.NaN
                  );
                  if (var32 != null) {
                     break;
                  }
               }
            }

            boolean var48 = var23 != null && !this.tellying;
            if (var32 != null && var48 && !onFace(var3.e(1.0F), var32.yaw, var32.pitch, var20, var23)) {
               var32 = null;
            }

            if (var32 != null) {
               this.yaw = var32.yaw;
               this.pitch = var32.pitch;
               this.found = true;
               boolean var49 = var3.b != null && (var3.b.b != 0.0F || var3.b.a != 0.0F);
               if (var49
                  && !S.d("Ijn7WpQVlzZqR1dh3H4=", 2052462085).equals(var47)
                  && Math.abs(ns.g(var31 - this.yaw)) < 90.0F
                  && landsInside(Recovered_1g.trace(var2, var43, var31, this.pitch, var20), var32, 0.15)) {
                  this.yaw = var31;
               }
            } else if (var22) {
               this.yaw = var6;
               this.pitch = var7;
            }

            this.spot = var32 != null ? var32.spot() : var24;
            float var50 = near(this.yaw, var6);
            float var35 = this.pitch;
            if (var12) {
               if (!this.tellying) {
                  this.tellyPitch = 30.0F + this.random.nextFloat() * 50.0F;
               }

               var50 = var6 + ns.g(var3.y - var6) * (0.98F + this.random.nextFloat() * 0.01F);
               var35 = this.tellyPitch;
               this.rotationDelay = 3;
               this.tellying = true;
            } else if (this.tellying && (var3.w > 0.0 || var3.t > this.startY + 1)) {
               float var36 = ns.g(var50 - var6);
               float var37 = this.rotationDelay >= 2 ? 90.0F + this.random.nextFloat() * 5.0F : 30.0F + this.random.nextFloat() * 5.0F;
               if (Math.abs(var36) > var37) {
                  var50 = var6 + ns.a(var36, -var37, var37);
                  this.rotationDelay = Math.max(this.rotationDelay, 1);
               }
            } else if (var3.C) {
               this.tellying = false;
            }

            if (var32 != null && !var13 && !this.tellying && var3.C) {
               this.stepDrift();
               float var51 = near(var50 + this.driftYaw, var6);
               float var53 = AngleUtils.clampPitch(var35 + this.driftPitch);
               boolean var38 = landsInside(Recovered_1g.trace(var2, var43, var51, var53, var20), var32, 0.15)
                  && (!var48 || onFace(var3.e(1.0F), var51, var53, var20, var23));
               if (var38) {
                  var50 = var51;
                  var35 = var53;
               }
            }

            float var52 = var2.t.a;
            float var54 = AngleUtils.quantize(var50, var6, var52, true);
            float var55 = AngleUtils.clampPitch(AngleUtils.quantize(var35, var7, var52, false));
            if (var48 && !onFace(var3.e(1.0F), var54, var55, var20, var23)) {
               var54 = var6;
               var55 = var7;
            }

            if (var5.aim(this, 80, var54, var55, true)) {
               this.aiming = true;
               s.ensurePlaced();
               if (var13 && var24 != null && this.rotationDelay <= 0) {
                  auh var39 = Recovered_1g.trace(var2, var3.e(1.0F), var54, var55, var20);

                  for (Recovered_5.Target var41 : locate(var2, var24, var3.s, var3.t, var3.u)) {
                     if (landsInside(var39, var41, 0.1)) {
                        var41.hit = var39.c;
                        this.place(var2, var3, var41);
                        break;
                     }
                  }
               }
            }
         } else {
            this.turnBack(var3, var5, var4);
         }
      }
   }

   private boolean holdBlocks(ave var1, bew var2) {
      if (this.heldSlot >= 0 && var2.bi.c != this.heldSlot) {
         this.previousSlot = var2.bi.c;
         var2.bi.c = this.heldSlot;
      }

      if (Recovered_1g.building(var2.bA())) {
         this.heldSlot = var2.bi.c;
         return true;
      } else {
         return !this.autoSwitch.getBoolean() ? false : Recovered_1g.biggestSlot(var2) >= 0;
      }
   }

   @SubscribeEvent
   public void onBuildTick(TickEvent.ClientTickEvent var1) {
      ave var2 = ave.A();
      bew var3 = var2.h;
      if (var1.phase == TickEvent.Phase.END && this.on() && this.aiming && var3 != null && var2.f != null && var2.m == null && this.autoSwitch.getBoolean()) {
         if (this.swapArmed && this.placedThisTick) {
            this.switchToBlocks(var2, var3);
            this.swapArmed = false;
         }

         zx var4 = var3.bA();
         if (Recovered_1g.building(var4)) {
            if (var4.b <= 1) {
               this.swapArmed = true;
            }
         } else if (Recovered_1g.biggestSlot(var3) >= 0) {
            this.switchToBlocks(var2, var3);
            this.swapArmed = false;
         }
      } else {
         this.swapArmed = false;
      }
   }

   private void switchToBlocks(ave var1, bew var2) {
      int var3 = Recovered_1g.biggestSlot(var2);
      if (var3 >= 0 && var3 != var2.bi.c) {
         if (this.previousSlot < 0) {
            this.previousSlot = var2.bi.c;
         }

         var2.bi.c = var3;
         GameAccess.syncHeldItem(var1.c);
         this.heldSlot = var3;
      }
   }

   private static boolean onFace(aui var0, float var1, float var2, double var3, Recovered_5.Target var5) {
      float var6 = ns.b(-var1 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var7 = ns.a(-var1 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var8 = -ns.b(-var2 * (float) (Math.PI / 180.0));
      float var9 = ns.a(-var2 * (float) (Math.PI / 180.0));
      aui var10 = var0.b(var7 * var8 * var3, var9 * var3, var6 * var8 * var3);
      auh var11 = new aug(var5.against, var5.against.a(1, 1, 1)).a(var0, var10);
      return var11 != null && var11.b == var5.face && inside(var11.c, var5.against, var5.face, 0.1);
   }

   private static boolean landsInside(auh var0, Recovered_5.Target var1, double var2) {
      return Recovered_1g.hits(var0, var1.against, var1.face) && inside(var0.c, var1.against, var1.face, var2);
   }

   private static boolean inside(aui var0, cj var1, cq var2, double var3) {
      double var5 = var0.a - var1.n();
      double var7 = var0.b - var1.o();
      double var9 = var0.c - var1.p();
      double var11;
      double var13;
      switch (var2.k()) {
         case a:
            var11 = var7;
            var13 = var9;
            break;
         case b:
            var11 = var5;
            var13 = var9;
            break;
         default:
            var11 = var5;
            var13 = var7;
      }

      return var11 >= var3 && var11 <= 1.0 - var3 && var13 >= var3 && var13 <= 1.0 - var3;
   }

   private static float movementYaw(ave var0, bew var1) {
      float var2 = var1.y;
      float var3 = (var0.t.Y.d() ? 1 : 0) - (var0.t.aa.d() ? 1 : 0);
      float var4 = (var0.t.Z.d() ? 1 : 0) - (var0.t.ab.d() ? 1 : 0);
      if (var3 < 0.0F) {
         var2 += 180.0F;
      }

      float var5 = var3 < 0.0F ? -0.5F : (var3 > 0.0F ? 0.5F : 1.0F);
      if (var4 > 0.0F) {
         var2 -= 90.0F * var5;
      } else if (var4 < 0.0F) {
         var2 += 90.0F * var5;
      }

      return ns.g(var2);
   }

   private static boolean moveKeys(ave var0) {
      return var0.t.Y.d() != var0.t.aa.d() || var0.t.Z.d() != var0.t.ab.d();
   }

   private static boolean diagonal(float var0) {
      float var1 = Math.abs(var0 % 90.0F);
      return var1 > 20.0F && var1 < 70.0F;
   }

   private static float near(float var0, float var1) {
      return var1 + ns.g(var0 - var1);
   }

   private static boolean hasHeadroom(ave var0, bew var1) {
      return var0.f.a(var1, var1.aR().c(0.0, 1.0, 0.0)).isEmpty();
   }

   private static cj openSpot(ave var0, double var1, double var3, int var5) {
      cj var6 = new cj(ns.c(var1), var5, ns.c(var3));
      return Recovered_1g.open(var0, var6) ? var6 : null;
   }

   private static List<Recovered_5.Target> locate(ave var0, final cj var1, double var2, double var4, double var6) {
      double var8 = var0.c.d();
      ArrayList var10 = new ArrayList();

      for (int var11 = -4; var11 <= 4; var11++) {
         for (int var12 = -4; var12 <= 0; var12++) {
            for (int var13 = -4; var13 <= 4; var13++) {
               cj var14 = var1.a(var11, var12, var13);
               double var15 = var14.n() + 0.5 - var2;
               double var17 = var14.o() + 0.5 - var4;
               double var19 = var14.p() + 0.5 - var6;
               if (Recovered_1g.support(var0, var14) && !(Math.sqrt(var15 * var15 + var17 * var17 + var19 * var19) > var8)) {
                  for (cq var24 : cq.values()) {
                     if (var24 != cq.a && Recovered_1g.open(var0, var14.a(var24))) {
                        var10.add(var14);
                        break;
                     }
                  }
               }
            }
         }
      }

      Collections.sort(var10, new Comparator<cj>() {
         public int compare(cj var1x, cj var2x) {
            return Double.compare(var1x.d(var1.n() + 0.5, var1.o() + 0.5, var1.p() + 0.5), var2x.d(var1.n() + 0.5, var1.o() + 0.5, var1.p() + 0.5));
         }
      });
      ArrayList var25 = new ArrayList();

      for (cj var27 : var10) {
         cq var28 = bestFace(var27, var1);
         if (var28 != null) {
            var25.add(new Recovered_5.Target(var27, var28));
         }

         if (var25.size() >= 4) {
            break;
         }
      }

      return var25;
   }

   private static cq bestFace(cj var0, cj var1) {
      cq var2 = null;
      double var3 = 0.0;

      for (cq var8 : cq.values()) {
         if (var8 != cq.a) {
            cj var9 = var0.a(var8);
            if (var9.o() <= var1.o()) {
               double var10 = var9.d(var1.n() + 0.5, var1.o() + 0.5, var1.p() + 0.5);
               if (var2 == null || var10 < var3 || var10 == var3 && var8 == cq.b) {
                  var2 = var8;
                  var3 = var10;
               }
            }
         }
      }

      return var2;
   }

   private Recovered_5.Target aim(ave var1, Recovered_5.Target var2, aui var3, float var4, float var5, float var6) {
      if (!Float.isNaN(var6)) {
         Recovered_5.Target var7 = this.aimAt(var1, var2, var3, var4, var5, var6);
         if (var7 != null) {
            return var7;
         }
      }

      return this.aimAt(var1, var2, var3, var4, var5, Float.NaN);
   }

   private Recovered_5.Target aimAt(ave var1, Recovered_5.Target var2, aui var3, float var4, float var5, float var6) {
      cj var7 = var2.against;
      cq var8 = var2.face;
      double[] var9 = INNER;
      double[] var10 = INNER;
      double[] var11 = INNER;
      switch (var8) {
         case c:
            var11 = new double[]{0.0};
            break;
         case d:
            var11 = new double[]{1.0};
            break;
         case e:
            var9 = new double[]{0.0};
            break;
         case f:
            var9 = new double[]{1.0};
            break;
         case b:
            var10 = new double[]{1.0};
            break;
         default:
            var10 = new double[]{0.0};
      }

      double var12 = var1.c.d();
      Recovered_5.Target var14 = null;
      float var15 = 0.0F;

      for (double var19 : var9) {
         for (double var24 : var10) {
            for (double var29 : var11) {
               float[] var31 = this.turn(var7.n() + var19 - var3.a, var7.o() + var24 - var3.b, var7.p() + var29 - var3.c, var4, var5);
               if (!Float.isNaN(var6)) {
                  var31[0] = near(var6 + Math.round(ns.g(var31[0] - var6) / 45.0F) * 45.0F, var4);
               }

               auh var32 = Recovered_1g.trace(var1, var3, var31[0], var31[1], var12);
               if (landsInside(var32, var2, 0.15)) {
                  float var33 = Math.abs(var31[0] - var4) + Math.abs(var31[1] - var5);
                  if (var14 == null || var33 < var15) {
                     var15 = var33;
                     var14 = new Recovered_5.Target(var7, var8);
                     var14.hit = var32.c;
                     var14.yaw = var31[0];
                     var14.pitch = var31[1];
                  }
               }
            }
         }
      }

      return var14;
   }

   private float[] turn(double var1, double var3, double var5, float var7, float var8) {
      double var9 = Math.sqrt(var1 * var1 + var5 * var5);
      float var11 = ns.g((float)(Math.atan2(var5, var1) * 180.0 / Math.PI) - 90.0F - var7);
      float var12 = ns.g((float)(-Math.atan2(var3, var9) * 180.0 / Math.PI) - var8);
      var11 = Math.abs(var11) <= 1.0F ? 0.0F : var11 * this.share();
      var12 = Math.abs(var12) <= 1.0F ? 0.0F : var12 * this.share();
      return new float[]{grid(var7 + var11), grid(var8 + var12)};
   }

   private float share() {
      return 0.5F + 0.5F * (1.0F - ns.a(this.random.nextFloat() * 0.2F - 0.1F, 0.0F, 1.0F));
   }

   private static float grid(float var0) {
      return (float)(var0 - var0 % 0.0096F);
   }

   private void stepDrift() {
      if (this.driftLeft <= 0) {
         this.driftYawTo = (this.random.nextFloat() * 2.0F - 1.0F) * 2.0F;
         this.driftPitchTo = (this.random.nextFloat() * 2.0F - 1.0F) * 4.5F;
         this.driftLeft = 16 + this.random.nextInt(24);
      }

      this.driftLeft--;
      this.driftYaw = this.driftYaw + (this.driftYawTo - this.driftYaw) * 0.12F;
      this.driftPitch = this.driftPitch + (this.driftPitchTo - this.driftPitch) * 0.12F;
   }

   private boolean place(ave var1, bew var2, Recovered_5.Target var3) {
      if (Recovered_1g.building(var2.bA()) && Recovered_1g.open(var1, var3.against.a(var3.face))) {
         if (GameAccess.hittingBlock(var1.c)) {
            var1.c.c();
         }

         s.notePlacementLook(RotationManager.get().getYaw(), RotationManager.get().getPitch());
         if (!var1.c.a(var2, var1.f, var2.bA(), var3.against, var3.face, var3.hit)) {
            return false;
         }

         if (this.swing.getBoolean()) {
            var2.bw();
         } else {
            var1.u().a(new iy());
         }

         PlaceWatch.placed(S.d("TrqcRdcMo8/oEmpiL21oRA==", 1135131255), var3.against.a(var3.face));
         Recovered_35.notePlacedBlock();
         this.placedThisTick = true;
         return true;
      } else {
         return false;
      }
   }

   private void turnBack(bew var1, RotationManager var2, boolean var3) {
      if (var3) {
         this.returnLeft = 3;
         this.restoreSlot(ave.A());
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

   private void restoreSlot(ave var1) {
      if (this.previousSlot >= 0 && var1.h != null) {
         var1.h.bi.c = this.previousSlot;
         GameAccess.syncHeldItem(var1.c);
      }

      this.previousSlot = -1;
      this.heldSlot = -1;
   }

   @Override
   protected void onInput(beu var1) {
      bew var2 = ave.A().h;
      if (var2 != null && this.aiming && this.stage > 0 && var2.C && (var1.b != 0.0F || var1.a != 0.0F)) {
         var1.c = true;
      }
   }

   @Override
   protected void onPreMove(bew var1) {
      if (this.aiming && !this.sprint.getBoolean() && !this.tellying && var1.aw()) {
         var1.d(false);
      }
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      cj var2 = this.spot;
      if (this.on() && this.showTarget.getBoolean() && var2 != null) {
         aug var3 = WorldDraw.relative(new aug(var2, var2.a(1, 1, 1)));
         int var4 = WorldDraw.themeTop();
         int var5 = WorldDraw.themeBottom();
         WorldDraw.begin(false);
         WorldDraw.fill(var3, WorldDraw.withAlpha(var4, 48), WorldDraw.withAlpha(var5, 24));
         WorldDraw.box(var3, var4, var5, 0.9F, this.glow.getBoolean());
         WorldDraw.end();
      }
   }

   @SubscribeEvent
   public void onOverlay(RenderGameOverlayEvent.Post var1) {
      ave var2 = ave.A();
      if (var2.h != null && !var2.t.aA) {
         this.blocks.draw(var2, var1.resolution, this.on() && this.counter.getBoolean(), this.glow.getBoolean());
      }
   }

   @Override
   protected void onDisable() {
      this.spot = null;
      this.restoreSlot(ave.A());
   }

   private static final class Target {
      final cj against;
      final cq face;
      aui hit;
      float yaw;
      float pitch;

      Target(cj var1, cq var2) {
         this.against = var1;
         this.face = var2;
      }

      cj spot() {
         return this.against.a(this.face);
      }
   }
}
