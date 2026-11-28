package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderGameOverlayEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.module.Mod;
import com.snowy.util.GameAccess;
import java.util.Random;

public final class Recovered_3v extends Mod {
   public static final String SELECT_NONE = S.d("TuPKkPpqswg=", -49122230);
   public static final String SELECT_DEPLETION = S.d("Iy9VGXTi1dUuoC9OW1KwE/QAp6yXV4nq", -918177781);
   public static final String SELECT_ALWAYS = S.d("Z7qLV2mbdD5yok7g", -1032203096);
   private static final float TICK_MS = 50.0F;
   private static final float LOOKING_DOWN = 70.0F;
   private static final double DIAGONAL_FROM = 20.0;
   private final Property edgeOffset;
   private final Property unsneakDelay;
   private final Property speedCheck;
   private final Property selectBlocks;
   private static final double SPEED_EDGE = 0.1;
   private static final int SPEED_UNSNEAK_MS = 150;
   private final Property randomize;
   private final Property sneakOnJump;
   private final Property avoidDoubleSneak;
   private final Property requireSneak;
   private final Property holdingBlocks;
   private final Property lookingDown;
   private final Property notForward;
   private final Property counter;
   private final Property glow;
   private final Recovered_23 blocks = new Recovered_23();
   private final Random random = new Random();
   private boolean sneakOwned;
   private float unsneakCountdown;
   private int placementCooldown;
   private int heldBlockGrace;
   private boolean wasHoldingBlocks;
   private int lastClickTick = Integer.MIN_VALUE;
   private int depletedTick = Integer.MIN_VALUE;
   private boolean swapArmed;
   private int remaining = -1;
   private int remainingSlot = -1;
   private int preSlot = -1;
   private int preSize = -1;
   private static Recovered_3v instance;
   private boolean inputGate;
   private boolean actionGate;
   private float edgeRandom;
   private float delayRandom;

   public Recovered_3v(Configuration var1) {
      super(
         var1,
         S.d("YNywaX+sM/FVmrTs+LzSkv1t8tq3eAwDjKY=", 1674580036),
         S.d("XIG596CXp/7Fofw6", 1430974527),
         S.d("1pn4DHCBqBXSqcWF7P7T9vGVyI5RW0JuEgpBU+a/pW6vEfF4mHYJs+wT9yXSE4eU6YQG7t8/oUXAORgyk6jrNrKHeT0pUBB1", 406857870)
      );
      instance = this;
      var1.getCategory(this.cat).remove(S.d("Pz++wDhGzGTUo4z+5x/Dau5VblCPiii4uCDDjsTWLjEynjPXODQ=", -1961438715));
      var1.getCategory(this.cat).remove(S.d("2kMDDeMxvPjPFU3pxLEars4b/RPfUIZKms4aKg==", -1331386943));
      this.edgeOffset = this.dec(
         S.d("4oKQLieWWy8=", -704776832),
         S.d("evj7OvF1lyke718fxuMQiInlxSttdA==", 1635133220),
         0.0,
         0.0,
         0.3,
         S.d("92+xfOc2FWpXxRVKON0=", 1665160519),
         S.d("QsPtv3Q8rTm3iunR/8g95CCxjKrEHMU10HKjWs8AX1hN+DWszSqorbyPdI6dQzPZPGdK894CypjjjNuWRBbYnYZYv4U1FEf30/qXinm3NymIrfYGbzgtIbHtBxF/3TmS", 2019726199)
      );
      this.unsneakDelay = this.num(
         S.d("txIRaUoyBbo=", -2083858575),
         S.d("CEziD4D15qsAO16ZS+HdV9EpGrYGEqD1PuA=", -730422641),
         50,
         50,
         500,
         S.d("GLwGJw==", -1532663432),
         S.d("ils+536P4fdPzdTcIzM8sZUvpzC5ZswbX4KwWrwbJRPmrPtxyYktgekKyEeuP99JOSqUcAX+yLZlu/Ni5LzcTg==", 1625482614)
      );
      if (this.unsneakDelay.getInt(50) < 50) {
         this.unsneakDelay.set(50);
      }

      this.speedCheck = this.bool(
         S.d("q5Y0OfT4Mrc=", 2053077324),
         S.d("/RC5EJHXRez6kqdCjaz3m3cMEK4zpw==", -1042696871),
         false,
         S.d(
            "rrELUoNMlrGvEFPGKhenHeySvcCMt/otbll0XOruW2Fu8HgXEi0vWmLAy0UoXfAwnNs+vDr7PJ2EJ2NAuR9MvhiD2a0n9YJXXSbOv9B57yXh23qlPVbLvmU5A28oWtx6NejP++q4572xDOK9aSAAkXOeymh9Kgn6kWEBesQUDpfDu7zcROL1eGGq3XUTW+aS4R5FDF5e4wRbnAJncMJ+RiPErPa93XJwWpkA2PYbwf+R/XoC3imFnLgl48/Ya3opQf+v7Ugg",
            -128707453
         )
      );
      this.selectBlocks = this.mode(
         S.d("uIT+fJKwx7I=", -1022930536),
         S.d("TQKAwqHNI6lDJLmYX8HqnZoORhflAy7Lj38=", 1153364496),
         S.d("khMAV3iW9GU=", -1216417876),
         new String[]{S.d("dU8Mwm8gNfI=", -1215678489), S.d("9q07IZym0U/I0Q4LgAFVQ2IjoorM3ymV", 376513473), S.d("/fWt9FHkfWcQBU00", -652657293)},
         S.d(
            "1YTb5MqCykSm6MOtQ19mV+xhHYXnYi2lieX9d6eah46laEVMf+V49rVqUBTouWM5nZIQ13Fb84BYO1RjP1A7H9ZlAUX64eUQsJxeb/3kCpxVeeD8W4XyzRrpb3aBmxLxkt4+dU5OGfHOkLsW3mr3tQAcGDxyNsK8bTy7L0SvwiluGxyMgC/38IP6URKGyHEUhDmQiIueWx9AtBoZP86IYq2n4Z0PN84tbzDkGLxxXw7h0OYgj+MUl3efhwfFFfzzcfYWxNy9yXHgJPq7tywxx2IvQrN3h0irZb+Rc7mVadL/KlSk1mUIoap0YQhxyugIaJfB9NL5qmKo4VEjYBvVmCRyJXKyrR1y8L23rqzhybbUPnzkBpx9VTnz",
            1028581176
         )
      );
      this.randomize = this.bool(
         S.d("RS0jqd3tEbM=", -1885950771),
         S.d("VnJqQ/p1Zkwb2VMrwwgCc4Is", 839133799),
         false,
         S.d("SXyza+nTt9zcZUTtOcAxgtBOoZNqTBDQldf+sqxeuQ9fd/KcrETyr9s9izjFWECfFTIIaaqaSVGsA9SynAkoUfgGLYtV2A==", 850954262)
      );
      this.sneakOnJump = this.bool(
         S.d("YKNv3yJeBCQ=", -374644392),
         S.d("vFsP4gcXbUsHwjUFCFRgju3azua247BMG98=", 212307293),
         false,
         S.d("I6wvTonhuvh/ZDXnhw09F6iIHgVzHIeHmGB45Ard4nttg1ehIc8T1dbb5NJaUVkgw9EwiqwCZyvm4Olxpse1fwcmRZ0Ysg==", 755853140)
      );
      this.avoidDoubleSneak = this.bool(
         S.d("VrldBefbhgQ=", -554005766),
         S.d("I1dJNG/nkvVTLBbeAbi4yGGoBUVn2H9H1PLZU4ecgLbhmKOj", 1454734199),
         false,
         S.d(
            "7s+wyrRmR18WsTimU5Oo8pueAsw5Fw+Pd8seO2sydCLdVF3KqPGivc/jQIeHP1WaH1E/r5Ea31B+rY0NVDnS4duxLtQwg736GU4vsbJ9eymt6nyx+x63Xm20/2sQJmnMQptLDroR1DwkOA==",
            86196044
         )
      );
      this.requireSneak = this.bool(
         S.d("TwgriMQuMMHwBbHUJ8ESWk7L25Y=", 740133034),
         S.d("O4l1hmJ2w8ekI7Du5fwrfyR1bJF45z+zezs=", -2034259406),
         false,
         S.d("1oLMRov1zvTNXVyfFQ4vXTMZslQf8qiMUXauR+/tMRTnnZtHUZugMs3akWQwtcl1/CK7129u8+HUK2E7ExH0P5Lr6c6DlBR7", -500992592)
      );
      this.holdingBlocks = this.bool(
         S.d("VEN0qnaaruqlyC8nWz9yxS1fHns=", 1659835321),
         S.d("3/FX3939oVMV+VD5KMUSzqXozepA+kN98HcFrQ==", -1222414808),
         true,
         S.d("OyimRVVnYXNxrM6KaQBehQYzLx4icmMypKgq8gRl+kEHCxqb0Uqk6kogFgK9i5/C6NEY6w==", 1042336474)
      );
      this.lookingDown = this.bool(
         S.d("1tYYn6v0+ESqx/7SKMqzphnkAgk=", -791280716),
         S.d("fOt2d59wvRouGjFc4JiX+YaY6Q/yLL0c", -1159753671),
         true,
         S.d("VBM5Y0Vp1zVY2h2iTRZZfEX2WmOvSANJDQ+Qo4T4smzBzbihLPxdwzfUsSvrc7d6", -866959701)
      );
      this.notForward = this.bool(
         S.d("ivdv6KPwqlhIv0aKmUD05jQDhok=", 2077758535),
         S.d("qDw3x10hwVJvbMvoEzW+Uv3NoHKsTLbPX+lTMlKDRZs9Kkog", -134789136),
         false,
         S.d("7KWEKLmdy+22KdapThPbviDQw0txJu7OUlk0n883flfLiR8Bdwh3N0Ho9Ow+0p2zhvB9Ig==", -507792080)
      );
      this.counter = this.bool(
         S.d("HaKuLdg6uowF9MwpSrg=", -248851978),
         S.d("sPUaj7PJPJEfKsXyx5JCvDgnNzz8Eg==", -942141313),
         true,
         S.d("cTZIW6om24vLYSjAwu5OzX/wIuL+5oCRSC/wTTUZD0A/OENh/ChwGJ81k9Q4jQqTaEBcDN12JWLTWNhL6Vlc3xfDhQClUcd+bHIj2SpG4fDBybPyhIY=", 1567349999)
      );
      this.glow = this.bool(
         S.d("PNV36lG+9LVsV/qg/Q8=", 721278306),
         S.d("Id2yApZRRBU=", 1085043381),
         true,
         S.d("9I6jtYr9LZtlq2HlMPV+255lD9wjKr9zUY66MSMu5te4rDP9WypqvCQq9KY=", -397418517)
      );
      this.shownWhen(this.glow, this.whenOn(this.counter));
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      ave var2 = ave.A();
      bew var3 = var2.h;
      if (var1.phase == TickEvent.Phase.START && var1.player == var3 && var3 != null && var2.f != null) {
         this.inputGate = false;
         this.actionGate = false;
         if (this.on() && var2.m == null) {
            if (this.placementCooldown > 0) {
               this.placementCooldown--;
            }

            avb var4 = var2.t.ad;
            boolean var5 = physicallyDown(var4.i());
            if (this.requireSneak.getBoolean() != var5) {
               this.reject(var4, var5);
            } else if (this.lookingDown.getBoolean() && var3.z < 70.0F) {
               this.reject(var4, var5);
            } else if (this.notForward.getBoolean() && var3.b != null && var3.b.b > 0.0F) {
               this.reject(var4, var5);
            } else {
               this.actionGate = !S.d("IxuIq58d2bk=", -352284420).equals(this.selectBlocks.getString());
               boolean var6 = this.selectSlot(var3) >= 0;
               if (this.holdingBlocks.getBoolean()) {
                  zx var7 = var3.bA();
                  if ((var7 == null || !(var7.b() instanceof yo)) && !var6) {
                     if (this.heldBlockGrace-- <= 0) {
                        this.reject(var4, var5);
                        return;
                     }
                  } else {
                     this.heldBlockGrace = 2;
                  }
               }

               this.sneakOwned = true;
               boolean var10 = var4.d();
               if (!var10) {
                  if (var3.C || this.sneakOnJump.getBoolean() && !(var3.w < 0.0)) {
                     if (this.footprintIsAir(var2, var3)) {
                        avb.a(var4.i(), true);
                        this.inputGate = this.avoidDoubleSneak.getBoolean();
                     }
                  }
               } else {
                  boolean var8 = false;
                  if (this.requireSneak.getBoolean()) {
                     float var9 = var3.b != null ? var3.b.b : 0.0F;
                     if (var9 >= 0.0F || this.placementCooldown <= 0) {
                        this.inputGate = this.avoidDoubleSneak.getBoolean();
                        return;
                     }
                  } else if (!var3.C) {
                     var8 = !this.sneakOnJump.getBoolean() || var3.w < 0.0;
                  }

                  if (!var8 && this.footprintIsAir(var2, var3)) {
                     this.inputGate = this.avoidDoubleSneak.getBoolean();
                  } else {
                     this.unsneak(var4);
                  }
               }
            }
         }
      }
   }

   private void unsneak(avb var1) {
      this.unsneakCountdown -= 50.0F;
      if (this.unsneakCountdown > 0.0F) {
         this.inputGate = this.avoidDoubleSneak.getBoolean();
      } else {
         avb.a(var1.i(), false);
         float var2;
         if (this.speedForced(ave.A().h)) {
            var2 = 150.0F;
         } else {
            var2 = Math.max(50, this.unsneakDelay.getInt(50));
            if (this.randomize.getBoolean()) {
               this.delayRandom = this.delayRandom + (this.random.nextFloat() * 40.0F - this.delayRandom) * 0.35F;
               var2 += this.delayRandom;
               if (this.random.nextFloat() < 0.15F) {
                  var2 += this.random.nextFloat() * 60.0F;
               }
            }
         }

         this.unsneakCountdown += var2;
      }
   }

   private boolean speedForced(bew var1) {
      return this.speedCheck.getBoolean() && var1 != null && var1.a(pe.c);
   }

   private void reject(avb var1, boolean var2) {
      if (this.sneakOwned) {
         avb.a(var1.i(), var2);
      }

      this.sneakOwned = false;
   }

   private boolean footprintIsAir(ave var1, bew var2) {
      aug var3 = var2.aR();
      double var4 = (var3.a + var3.d) * 0.5;
      double var6 = var3.b - 0.5;
      double var8 = (var3.c + var3.f) * 0.5;
      double var10;
      if (this.speedForced(var2)) {
         var10 = 0.1;
      } else {
         var10 = this.edgeOffset.getDouble(0.0);
         if (this.randomize.getBoolean()) {
            this.edgeRandom = this.edgeRandom + (this.random.nextFloat() * 0.06F - this.edgeRandom) * 0.25F;
            var10 = Math.max(0.0, var10 - this.edgeRandom);
         }
      }

      float var12 = (var1.t.Y.d() ? 1.0F : 0.0F) - (var1.t.aa.d() ? 1.0F : 0.0F);
      float var13 = (var1.t.Z.d() ? 1.0F : 0.0F) - (var1.t.ab.d() ? 1.0F : 0.0F);
      float var14 = var2.C ? var2.bI() : var2.aM;
      double var15 = var2.v;
      double var17 = var2.x;
      float var19 = var13 * var13 + var12 * var12;
      if (var19 >= 1.0E-4F) {
         var19 = Math.max(1.0F, ns.c(var19));
         float var20 = var13 * var14 / var19;
         float var21 = var12 * var14 / var19;
         float var22 = var2.y * (float) Math.PI / 180.0F;
         var15 += var20 * ns.b(var22) - var21 * ns.a(var22);
         var17 += var21 * ns.b(var22) + var20 * ns.a(var22);
      }

      var4 += var15;
      var8 += var17;
      int var30 = ns.c(var6);
      int var31 = ns.c(var4 - var10);
      int var32 = ns.c(var4 + var10);
      int var23 = ns.c(var8 - var10);
      int var24 = ns.c(var8 + var10);

      for (int var25 = var31; var25 <= var32; var25++) {
         for (int var26 = var23; var26 <= var24; var26++) {
            if (!var1.f.d(new cj(var25, var30, var26))) {
               return false;
            }
         }
      }

      return true;
   }

   private void selectForPlacement(ave var1, bew var2) {
      boolean var3 = this.lastClickTick != var2.W;
      this.lastClickTick = var2.W;
      if (this.swapArmed && var3) {
         this.depletionSwap(var1, var2);
      } else {
         int var4 = this.selectSlot(var2);
         if (var4 >= 0 && var3) {
            var2.bi.c = var4;
            GameAccess.syncHeldItem(var1.c);
            this.remaining = -1;
            this.remainingSlot = -1;
         } else if (var3) {
            this.recordBeforePlace(var2);
         }
      }
   }

   private void recordBeforePlace(bew var1) {
      this.preSlot = -1;
      this.preSize = -1;
      zx var2 = var1.bA();
      if (S.d("0t9pgxq0VjsTGRGnwJDnCYZaFzFvFjTu", -49163575).equals(this.selectBlocks.getString()) && var2 != null && Recovered_1g.building(var2)) {
         int var3 = var1.bi.c;
         if (var3 != this.remainingSlot) {
            this.remaining = var2.b;
            this.remainingSlot = var3;
         }

         this.preSlot = var3;
         this.preSize = var2.b;
      } else {
         this.remaining = -1;
         this.remainingSlot = -1;
      }
   }

   public static void afterPlacement() {
      Recovered_3v var0 = instance;
      if (var0 != null) {
         int var1 = var0.preSlot;
         int var2 = var0.preSize;
         var0.preSlot = -1;
         var0.preSize = -1;
         ave var3 = ave.A();
         if (var2 >= 0 && var0.remaining >= 0 && var0.on() && var3.h != null && var3.m == null) {
            bew var4 = var3.h;
            zx var5 = var1 >= 0 && var1 < 9 ? var4.bi.a[var1] : null;
            int var6 = var5 != null && Recovered_1g.building(var5) ? var5.b : 0;
            int var7 = var2 - var6;
            if (var7 > 0) {
               var0.remaining -= var7;
               if (var0.remaining <= 0) {
                  var0.remaining = -1;
                  var0.remainingSlot = -1;
                  var0.swapArmed = true;
                  var0.depletedTick = var4.W;
               }
            }
         }
      }
   }

   private void depletionSwap(ave var1, bew var2) {
      this.swapArmed = false;
      this.depletedTick = Integer.MIN_VALUE;
      this.remaining = -1;
      this.remainingSlot = -1;
      int var3 = Recovered_1g.cheapestSlot(var2);
      if (var3 >= 0 && var3 != var2.bi.c) {
         var2.bi.c = var3;
         GameAccess.syncHeldItem(var1.c);
      }

      this.recordBeforePlace(var2);
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      ave var2 = ave.A();
      bew var3 = var2.h;
      if (var1.phase == TickEvent.Phase.END && this.on() && var3 != null && var2.f != null && var2.m == null) {
         if (this.swapArmed) {
            if (var3.W > this.depletedTick) {
               this.depletionSwap(var2, var3);
            }
         } else {
            int var4 = this.selectSlot(var3);
            if (var4 < 0) {
               this.depletedTick = Integer.MIN_VALUE;
            } else if (this.depletedTick == Integer.MIN_VALUE) {
               this.depletedTick = var3.W;
            } else if (var3.W > this.depletedTick) {
               var3.bi.c = var4;
               GameAccess.syncHeldItem(var2.c);
               this.depletedTick = Integer.MIN_VALUE;
               this.remaining = -1;
               this.remainingSlot = -1;
            }
         }
      }
   }

   private int selectSlot(bew var1) {
      if (!this.actionGate) {
         return -1;
      }

      zx var2 = var1.bA();
      boolean var3 = var2 != null && var2.b() instanceof yo;
      if (Recovered_1g.building(var2)) {
         this.wasHoldingBlocks = true;
         return -1;
      }

      if (S.d("G+/R0kuPbroJuf3deLNGCPp2fDDlurcn", 1609907390).equals(this.selectBlocks.getString())) {
         if (var3) {
            this.wasHoldingBlocks = true;
            return -1;
         }

         if (var2 != null) {
            this.wasHoldingBlocks = false;
            return -1;
         }

         if (!this.wasHoldingBlocks) {
            return -1;
         }
      }

      int var4 = Recovered_1g.cheapestSlot(var1);
      return var4 >= 0 && var4 != var1.bi.c ? var4 : -1;
   }

   @Override
   protected boolean onUseClick(ave var1) {
      this.selectForPlacement(var1, var1.h);
      if (this.placementCooldown == 20) {
         return false;
      }

      if (this.inputGate && doubleSneak(var1)) {
         return true;
      }

      zx var2 = var1.h.bA();
      if (var2 != null && var2.b() instanceof yo) {
         this.placementCooldown = 20;
      }

      return false;
   }

   private static boolean doubleSneak(ave var0) {
      bew var1 = var0.h;
      auh var2 = var0.s;
      boolean var3 = var0.t.Y.d();
      boolean var4 = var0.t.aa.d();
      if (var1 != null
         && var2 != null
         && var2.a == auh.a.b
         && var2.b != cq.b
         && var2.b != cq.a
         && var2.c != null
         && var1.C
         && var3 != var4
         && !var0.t.Z.d()
         && !var0.t.ab.d()) {
         double var5 = Math.abs(Math.IEEEremainder(var1.y, 90.0));
         if (var5 < 20.0) {
            return false;
         } else {
            cj var7 = var2.a();
            double var8 = var2.c.a - var1.s;
            double var10 = var2.c.b - var1.t;
            double var12 = var2.c.c - var1.u;
            if (!(Math.abs(var8) > 1.0) && !(Math.abs(var12) > 1.0) && !(var10 > 0.0) && !(var10 < -1.5)) {
               boolean var14 = var7.n() < var1.s && var1.s < var7.n() + 1 && var7.p() < var1.u && var1.u < var7.p() + 1;
               double var15 = var14 ? 0.1 : 0.3;
               double var17 = var2.b.k() == cq.a.a ? var2.c.c - var7.p() : var2.c.a - var7.n();
               return var17 >= var15 && var17 <= 1.0 - var15;
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   private static boolean physicallyDown(int var0) {
      return Recovered_3n.physicallyDown(var0);
   }

   @SubscribeEvent
   public void onOverlay(RenderGameOverlayEvent.Post var1) {
      ave var2 = ave.A();
      if (var2.h != null && !var2.t.aA) {
         zx var3 = var2.h.bA();
         boolean var4 = this.on() && this.sneakOwned && var3 != null && var3.b() instanceof yo;
         this.blocks.draw(var2, var1.resolution, this.counter.getBoolean() && var4, this.glow.getBoolean());
      }
   }

   @Override
   protected void onDisable() {
      ave var1 = ave.A();
      if (this.sneakOwned) {
         int var2 = var1.t.ad.i();
         avb.a(var2, physicallyDown(var2));
      }

      this.sneakOwned = false;
      this.unsneakCountdown = 0.0F;
      this.swapArmed = false;
      this.depletedTick = Integer.MIN_VALUE;
      this.remaining = -1;
      this.remainingSlot = -1;
   }
}
