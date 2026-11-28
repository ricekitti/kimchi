package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.module.Mod;
import com.snowy.util.CombatTrace;
import com.snowy.util.Knockback;
import com.snowy.util.ServerSprint;
import com.snowy.util.Weapons;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;

public final class x extends Mod {
   public static final String W_TAP = S.d("jCxnK0vV2whsrQ==", -1191042530);
   public static final String S_TAP = S.d("h6yTYsWyHR6bWg==", -2070504825);
   public static final String SHIFT_TAP = S.d("04U8PcSf0xTAYcoI0aaLR0z9", -948009621);
   public static final String SPRINT = S.d("RjBDnE4s3w0cm3uw", -903189998);
   private final Property mode;
   private final Property delay;
   private final Property duration;
   private final Property between;
   private final Property chance;
   private final Property randomize;
   private final Property playersOnly;
   private final Property landingOnly;
   private final Property weaponOnly;
   private final Property damagedOnly;
   private final Property zestTap;
   private final Property disableBlockhit;
   private boolean useHeldUp;
   private static final int COMBO_GAP = 20;
   private int comboTarget = -1;
   private int comboHits;
   private int comboLastTick;
   private final Random random = new Random();
   private static x instance;
   private final Recovered_18 plan = new Recovered_18();
   private static final int LAND_WINDOW = 10;
   private int tick;
   private final Map<Integer, Integer> lastLanding = new HashMap<>();
   private adm landingWorld;
   private int seenPushes = Knockback.hitPushes();

   public x(Configuration var1) {
      super(
         var1,
         S.d("bChVpO981pWjSm94yzK640PSNa9y/mJR", -248893837),
         S.d("ozzew5pbZujeKFVs", -1565901933),
         S.d(
            "er2hWniDT277Cua35phcG87yopoOmO5nZDrYu7Scpx890zvK+iJZdN8YIaAqUTlgbOFhvXk5eQ+z9al0lGRV+096xCJQVmtMHJ/6AydNZBSbKedAUoXG7A31+Uo08akgpFuWUMC21eCdWg==",
            -1648160495
         )
      );
      instance = this;
      this.mode = this.mode(
         S.d("ttf1QyPgWYb/Rw==", -497300820),
         S.d("8LIHxCsrUuQ=", -1607064284),
         S.d("dPF2/7Lb4S48TQ==", 1211780163),
         new String[]{
            S.d("QfAWXOTLucLq6A==", 2071269939),
            S.d("Y56KppjQbAZHqA==", 1165225532),
            S.d("LFp8+KFEWHxVFd4GNHVCkjsP", -782715707),
            S.d("y1F1543Ltr21zi+v", 1171102913)
         },
         S.d(
            "01ptg+LV/KSA7ogkeCuZ0uUHFWAw5WpjAWeiYkQcv2ojMpRM0Ds4Xtsew/lyOh0CLmQqkXQIlC9KqWt/N7SiuzOjAW87otIi8cVcPgZcHcRLoRL4fO/hxC9vf4BQ6ij0GkIg20NTPkLA3DXGFcW1GUi4L8kKlfq5TUS6LlT1EUg0nYdagod0cbmqhASKV48aZQG8L7qiNbXsENC+hUX5HteH2i/kmA/va64IewuIiQ+fDxPEQF25tazLNL2cyzfY7dQR9aS5R1kk9SW2qT6L/eTVBRNHqaO5qeE4KxvLb8R5JSWUNuC0WZ4noT5C4YONPyMTapYZU65u1avNhunwMl+LIZstLjASeJo=",
            1266303789
         )
      );
      this.delay = this.num(
         S.d("RcVvuIg+LyjW0g==", 267027712),
         S.d("msoNGkBe2hbLog==", -1089523799),
         50,
         0,
         500,
         S.d("YRV+GA==", 2011704528),
         S.d("xShFYa7CjNCU6RYAoY8u7oy/Ujxku0Zfz6Ke7drmd7E8mPXuF45WgaodVTOMXJMm/frOJg4G", 900345347)
      );
      this.duration = this.num(
         S.d("ASNng+iV7biJlA==", -27488702),
         S.d("1POoPwnFhJukyVTRNvFkCQ==", -809839843),
         2,
         1,
         5,
         S.d("g5W9jGEngCpNjwKb", 1418662246),
         S.d("CS2LUMUnYsCK8YPrMje5XYNvgdknvIgOufhM6bqVlTw=", -207786230)
      );
      this.shownWhen(this.duration, new Mod.Shown() {
         @Override
         public boolean shown() {
            return !S.d("WcUr/+bx/wRnn6U8", -273987427).equals(x.this.mode.getString());
         }
      });
      this.between = this.num(
         S.d("1/gDtmR6Vlni1g==", -899367984),
         S.d("5h2l5dvEI2IaqMaWO24=", 1887213224),
         300,
         0,
         1000,
         S.d("kfYywA==", -1580807009),
         S.d("XUXhSGuReF72YzbMt6zc/aO93bA3+lWJzllwTmQCUE99zX3juqCUOZ1FTQUbPRfvRSRSvN9Q", -1267834929)
      );
      this.chance = this.num(
         S.d("rd05CNCGU2ITaQ==", 2136804627),
         S.d("LGmIqSEU78LkrLV7", 1801989012),
         100,
         0,
         100,
         S.d("IyM=", 9089268),
         S.d("oPLcPE5Yj1jnmQvqt6r4ZoCWR0VcRw7Dj/qRl0pBbCch27y7JBMBf+PHho/hHzuC0sX4HSkTj1jc1YRTHihjnQ==", 387910711)
      );
      this.randomize = this.bool(
         S.d("XafXvteo+DcAOQ==", -415856801),
         S.d("icNcEdW9/srzKHp4OaWQyvxqycLJs/a4ZOZjXV3MxGU=", -731320147),
         false,
         S.d("3/GDKq05gYtuXM5qZKV1xS1CBESjSSoPGHAdo5Mei1B8oaG+Bzx05BtUahTr7+lO7J4=", 771408812)
      );
      this.playersOnly = this.bool(
         S.d("+wnUuSzDKTU9jV6+PXbMsSnAEx8=", 2139543015),
         S.d("NvWsFbsWL1b7DVxLbHNClgqbXlkO9oVX", -1935433845),
         true,
         S.d("SV2wFtl2CyFx+1lNMYTlPtmTir1yU73BYI4u7sQ0I1igYPHqHbaOp/i5tRZaSg==", -1130635704)
      );
      this.landingOnly = this.bool(
         S.d("KX/zdOOKH6cn4Ut0NSIVJladWhw=", 912315026),
         S.d("3+gPmgD/nnoil2ez6zgYnWjK2b2sidCwHBVV+13eRBiby/ZTrIA=", 2062313957),
         true,
         S.d(
            "fz2WSUQwnwnzj7ccDV8CqpHBFsTzuxbfkXXnizkTnlDUNxgce352mHQDaHRh77hqevpBttsowAbIizX6AA6saNNvDRdK8WuSdHZs9AvXcjc0HVT3mlfoHSmzvuhD9G5f4CchZ7nbfZG61eAC7rVRH2uTcjBJj/e3AfE8ywQze8oF4vLrZspB/NMF2HoXD4LgR8H8f5LK",
            -1903744828
         )
      );
      this.weaponOnly = this.bool(
         S.d("QOuNgEnBkyNVlynw19z3+lh0Deo=", -426922362),
         S.d("3M3sEUkp/+nnubf0GdU/+EIHsjFH+ufNf7kj/f/uJTc=", 579121383),
         false,
         S.d("FoMafg5yQnLp4qyclikD6KslyOQ0vQIaWLkQw1fRdQv/UNneJboVlHPMu3Ex7ToTKCRajzUojowwYHg/p3CSBmIsVEirhBt7dD9dUgDcBmQy7Kowq8fGXJV1D/g=", 76999807)
      );
      this.damagedOnly = this.bool(
         S.d("1mQA2KNh3IsMZn4YG9jSpU+2faI=", 1835195550),
         S.d("vBHImb8UZhaLXLelzHdteuV66oVZ8uYlgM8Vf6oUAwErXoF0ngyM2Q==", 1459406297),
         false,
         S.d("KHHchBYw0cjraoHkYbfgVPlrdBcjxMtUFFJ9Q+29HiIoOby53q2wK5QZPRYgoprhegYV07x7MvlP1107bRtpfeiC", -1563242598)
      );
      this.zestTap = this.bool(
         S.d("qZLDw4k6OCXljujEAKKLyQ==", 2045476715),
         S.d("KwfhLzh/glTxBmvRrSD7rw==", 1671286891),
         false,
         S.d(
            "1WaWCF7cZrqx46R2+nVqiHqILRA5MiXhp1BdVyNEVjMx9N53sPvWBAGeOYMM0sGhiS5soSROxm6d8R/MWMbhwE0ODGdzg0FxC0eoUZFgpH7r3ugrYFu6dCCFWJWwHmmsIPIU5r0NUUnzFyh2p5e3zwbpQbnkv5f2YK+gOKce8a0lPH+raxe/av1vfQeqOjzJr21mS8EKH3Ib3NUzPdUlwgYXrKby82d14Adlwg8Ap+Ts5NYVjH9azd0t0oPkaBVQQi0+zP7Q6F4vpsNTK8tJsOxlkoBH+/gsGyODocoj89ol/rBniMINmCKnt7zPx7VX83KwCPiAyTQjI2uYl80OABM7w9MZBDsx",
            968007623
         )
      );
      this.disableBlockhit = this.bool(
         S.d("hwPvWGWzelCPsWm8WRkBIA==", 341288118),
         S.d("gcbGW6HWusZASdmlCpLHR4/siJ9lZ2x5t6AVJk1hg4A=", -1889892817),
         false,
         S.d(
            "je02TGo+ZdTcMW03Zb9Wnopt+zuY9Uw/IGkdJwiQIOymx1Ts1KJa6lojIFAWjJP8/wFlEdW9GnjkpdxeoAnuPZFuXNf3Lkd6Gq+8+695aGYSXsqTiwNrhHD8KFYmCE4EJbQAgtTNrQwGy0Fv9eoCIU6LRYMSUJabyMlCgXCQ8UDDjvIlLiLR8iMwrX7pbdvU5Quzi+wxCfTVZxsvs02B5gEtX+lEi+NMu1tw06YsBTs7BPsMlGtcq6Jf/IA/Z0L2PY6kgpcsi9kSsOPFk95PR8hSzGWik7iUdPYZZSDNZiLpxPoZkK4=",
            -1641255984
         )
      );
      this.shownWhen(this.disableBlockhit, new Mod.Shown() {
         @Override
         public boolean shown() {
            return x.this.zestTap.getBoolean();
         }
      });
   }

   @Override
   protected boolean onSend(ff<?> var1) {
      if (var1 instanceof in && ((in)var1).a() == in.a.b) {
         ave var2 = ave.A();
         bew var3 = var2.h;
         if (var3 != null && var2.f != null) {
            pk var4 = ((in)var1).a(var2.f);
            if (var4 instanceof pr && ((pr)var4).ax == 0) {
               Integer var5 = this.lastLanding.get(var4.F());
               boolean var6 = var5 == null || this.tick - var5 >= 10;
               if (var6) {
                  this.lastLanding.put(var4.F(), this.tick);
                  if (var4.F() == this.comboTarget && this.comboHits > 0 && this.tick - this.comboLastTick <= 20) {
                     this.comboHits++;
                  } else {
                     this.comboTarget = var4.F();
                     this.comboHits = 1;
                  }

                  this.comboLastTick = this.tick;
               }

               if (this.playersOnly.getBoolean() && !(var4 instanceof wn)) {
                  return false;
               }

               if (!var3.aw()) {
                  trace(S.d("gSaWZbA6Chi30ljyyo+UQBt2kplMdCfgx3QuJu2hqLBcL0Bb9Ypf3U2CWfw9R2TbIcFgdTP/Cl7aOlJui6Q=", -1862220818));
                  return false;
               }

               if (this.landingOnly.getBoolean() && !var6) {
                  trace(
                     S.d("hSLjHEZRPTmpSx2+kbq59qUctvI=", -725248485)
                        + (this.tick - var5)
                        + S.d(
                           "pH/w1tp50oBE0RPyaejv50gI7u4SECuLlONgTbjGABMKG7q8CsklDvY1vFoAeZYWz+aBoarRymcf2HtJTItO2vDXb/h9tO4zxAfJIhu+rBRHsr03prRxQvjAxMRj1xUgV+E=",
                           -575517501
                        )
                  );
                  return false;
               }

               if (this.weaponOnly.getBoolean() && !weapon(var3.bA())) {
                  trace(S.d("ulbmVF8CrTosnLC6ywRz1rcOuKXVBcI+kRHL/Z2InZ5wDdul5vY=", -2119650156));
                  return false;
               }

               if (!this.damagedOnly.getBoolean() || var3.au > 0 && !Knockback.hurtByEnvironment(var3)) {
                  if (this.plan.waiting() || this.plan.running()) {
                     trace(
                        S.d("2nYTK/yFKm/iXfq3TEhDpR4Eh2fk6YA/yTmEs3uIo15UwMzj0p4rGZpkWVM=", 199383920)
                           + (this.plan.running() ? S.d("7MHGmgfeVMzmOYSgxRg=", -794626956) : S.d("fAr/IIB1mhXsJNn31dU=", -645725253))
                     );
                     return false;
                  }

                  if (this.random.nextInt(100) >= this.chance.getInt(100)) {
                     trace(S.d("Ow3BJydnqWlFRrYi+arPcj1nJu+vnwietsb99ADMMoY=", -222487122));
                     return false;
                  }

                  long var7 = this.delay.getInt(50);
                  if (this.randomize.getBoolean()) {
                     var7 = Math.max(0L, var7 + this.random.nextInt(51) - 25L);
                  }

                  trace(
                     S.d("J1Yib3LYsA4=", -451671209)
                        + this.plan.hit(this.tick, (int)Math.round(var7 / 50.0), (int)Math.round(this.between.getInt(300) / 50.0), this.tapLength())
                        + S.d("hzpLIg==", 630835978)
                        + this.mode.getString()
                        + S.d("cgo=", 2027976659)
                  );
                  return false;
               } else {
                  trace(S.d("bMjbF2NlimUgrbmsJ9CIqNIyrEURXsEUA3Am9E2e/z0UKjoDT1oGDBZ3", 883525447));
                  return false;
               }
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      ave var2 = ave.A();
      if (var1.phase == TickEvent.Phase.START && this.on() && var2.h != null && var2.f != null) {
         this.tick++;
         this.holdUseUp(var2);
         if (this.landingWorld != var2.f) {
            this.landingWorld = var2.f;
            this.lastLanding.clear();
         } else if (this.tick % 200 == 0) {
            Iterator var3 = this.lastLanding.values().iterator();

            while (var3.hasNext()) {
               if (this.tick - (Integer)var3.next() > 200) {
                  var3.remove();
               }
            }
         }

         int var6 = Knockback.hitPushes();
         if (var6 != this.seenPushes) {
            this.seenPushes = var6;
            this.comboHits = 0;
            String var4 = this.plan.knockback(this.tick);
            if (var4 != null) {
               trace(S.d("mvVhmi/jPUE=", 645382049) + var4);
            }
         }

         boolean var7 = (!this.landingOnly.getBoolean() || ServerSprint.spent()) && !this.inZestNonSprintWindow();
         String var5 = this.plan.startOfTick(this.tick, var7);
         if (var5 != null) {
            trace(S.d("01lr+V+jKjo=", 714426339) + var5 + S.d("POT5oA==", 1943564332) + this.mode.getString() + S.d("L6k=", 675133581));
         }

         if (this.plan.running() && S.d("kqRoGKd3fUhGNHQM", -961157049).equals(this.mode.getString())) {
            ServerSprint.requestStop();
            this.plan.applied();
            this.plan.ran();
         }
      }
   }

   @Override
   protected void onInput(beu var1) {
      if (this.plan.running() && !S.d("j4v506ou6tF/tC5d", -2141503930).equals(this.mode.getString())) {
         String var2 = this.mode.getString();
         if (var1.b > 0.0F) {
            if (S.d("aTmsZx3gZ7fHTQ==", -1240568573).equals(var2)) {
               var1.b = 0.0F;
            } else if (S.d("stAKJ+tlhVvmBQ==", 1027727246).equals(var2)) {
               var1.b = -1.0F;
            } else if (S.d("2RINqpSaz9i9Cu03ywrdqbIy", 56618932).equals(var2) && !var1.d) {
               var1.d = true;
               var1.b *= 0.3F;
               var1.a *= 0.3F;
            }

            this.plan.applied();
         }

         this.plan.ran();
      }
   }

   public static int ticksUntilSprintBack() {
      x var0 = instance;
      return var0 != null && var0.on() ? var0.plan.ticksUntilStart(var0.tick) : -1;
   }

   public static boolean blocksSwordBlock() {
      x var0 = instance;
      ave var1 = ave.A();
      return var0 != null && var0.on() && var0.disableBlockhit.getBoolean() && var0.inZestNonSprintWindow();
   }

   private static boolean knockbackItem(bew var0) {
      return ack.a(var0) > 0;
   }

   private void holdUseUp(ave var1) {
      int var2 = var1.t.ag.i();
      if (blocksSwordBlock() && var1.h.bA() != null && var1.h.bA().b() instanceof aay) {
         if (var1.h.bW() || this.useHeldUp) {
            avb.a(var2, false);
            this.useHeldUp = true;
         }
      } else if (this.useHeldUp) {
         this.useHeldUp = false;
         avb.a(var2, avh.a(var1.t.ag));
      }
   }

   public static boolean blocksRightClick() {
      ave var0 = ave.A();
      if (blocksSwordBlock() && var0.h != null) {
         zx var1 = var0.h.bA();
         boolean var2 = var0.s != null && var0.s.a == auh.a.b;
         return var1 != null && var1.b() instanceof aay && !var2;
      } else {
         return false;
      }
   }

   private boolean inZestNonSprintWindow() {
      bew var1 = ave.A().h;
      return this.zestTap.getBoolean() && var1 != null && !knockbackItem(var1) && this.comboHits > 0 && this.skipsReset(this.comboHits + 1);
   }

   private boolean skipsReset(int var1) {
      return var1 >= 2 && var1 % 3 != 1;
   }

   private static void trace(String var0) {
      CombatTrace.event(var0);
   }

   private int tapLength() {
      return S.d("4YVkYctIcYEGytdL", 1177513422).equals(this.mode.getString()) ? 1 : this.duration.getInt(2);
   }

   private static boolean weapon(zx var0) {
      return Weapons.isWeapon(var0);
   }

   @Override
   protected void onDisable() {
      this.plan.reset();
      this.lastLanding.clear();
      this.comboHits = 0;
      this.comboTarget = -1;
      this.seenPushes = Knockback.hitPushes();
   }
}
