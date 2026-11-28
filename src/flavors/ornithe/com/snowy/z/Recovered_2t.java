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
import net.minecraft.unmapped.C_23708450;
import net.minecraft.unmapped.C_27971442;
import net.minecraft.unmapped.C_32594356;
import net.minecraft.unmapped.C_40996800;
import net.minecraft.unmapped.C_42232651;
import net.minecraft.unmapped.C_45510667;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_64104387;
import net.minecraft.unmapped.C_76792751;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_94816707;
import net.minecraft.unmapped.C_24654288.C_25850426;
import net.minecraft.unmapped.C_94816707.C_11587539;
import org.lwjgl.input.Mouse;

public final class Recovered_2t {
   public static final String CAT = S.d("pHvC2wqf/eEoRQN02LFZuhSc", 2084936877);
   public static final String HURT_TIME = S.d("nvVwd86dVG+lKO7ZRjpv/6rw", -1880836797);
   public static final String SPAM = S.d("fGzaqMp1G2s=", -2028480410);
   public static final String HIT_WINDOW = S.d("ByKcqd240P8zkDagGIx5YECXMPk=", -1748467475);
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
         S.d("YBVmZF2kcI9yluFii8b0MCGz", -1464425952),
         S.d("SIeHDx6mC4UVEEY4FCE=", 829711608),
         false,
         S.d("rsQkaDJ7kjeQ2IOkRG+ofL4EtucE/k1jkbHLvJD2dKES1bz/KdanALLjMt7JKDUYz5TqwBj+J/o66WR5GnA=", 1941155249)
      );
      this.mode = var1.get(
         S.d("0oYpi1Dyi/8C6ORJe7Jd7Kqh", 1066476753),
         S.d("aZ13fH7lPc4=", -1346152527),
         S.d("epc4Q63udcKgSDxQL4jP//WS", 1366478388),
         S.d(
            "6Y4sOXS0PF4AUW88akP5RLxm9YtS7uWA+DqIUkmny0du22q6ay1kq3oStzX4e+W5M9Wrq9vuFerzSqhNwY4soh86ld/h1xW93E3h5VyvptwrgZwCJKNVXWONWhDSso/5zYJ6KccSlebiAV+8qAVlGth1sdh+P1kQmjSWeL9oUdFWQfKagtwHd2Z0ZQZzRyifp6gPSpHBkEDyMA8PZGd1NFvweFbP7D/ArYXZDGiHvRokCiLPbM7nYfg8+D97y/dDRIRtQjBabi2nl71lZnzqfplfeJRX2/3HK2ZhZwNAIbpku1qP4Yhwx9njUL5WS5YqwzaNZl5875Mcnnv9AT4UYaeLIXI+0to45Pv9stqYzChjHNFnJxLQwXxyzkQUj+kNPQxZi9SVgyOamOO90ch0lX2JUL1WmbjtQsYiYsGkMKBkA2Lt",
            -1834839607
         ),
         new String[]{S.d("6jVy/J34R1pKJp8z9s/zhRs8", -1692490882), S.d("rreoi+RXZC0=", -2133659343), S.d("Uk2xFdICdJybsRdn+orDO11pIyo=", -619207320)}
      );
      if (!S.d("dzhJYn9RiXswJY64IpMcBB9E", 1787451593).equals(this.mode.getString())
         && !S.d("WlTDYucGySM=", 772742953).equals(this.mode.getString())
         && !S.d("6XQsykkD6v9m919FMFGXbIia83I=", -629112989).equals(this.mode.getString())) {
         this.mode.set(S.d("mBu7mDRGuI/mCptOcoiBQidl", 1685269711));
      }

      this.range = var1.get(
         S.d("Gxx87TagPLW7zhe8YuNGD/Ou", 1286996848),
         S.d("94JDJjG79gwHig==", -1515218446),
         4.0,
         S.d("CUpAFng7TmBNkye5IBUHjoJmQIuodCWumgmDcXthSezFC26jZ7f9rWv0Pl3bbgmvinp/aJnKAVzg4vENnAtG9L54RaHVU1AQdPbcVQJn", 41698681),
         2.0,
         8.0
      );
      this.maxHurtTime = var1.get(
         S.d("BKeOvXZXtQmaV6YFti48BwTU", 703068657),
         S.d("z1KpaggOpIITp3shq4tpoMXan+A5RjMk", -1657625338),
         300,
         S.d("ZB1RIjpPU6sHzP3LUinS/eGbOaXRVJALng3lYuudw70Ygelq9vT1CpHBboYXwL6XnFJVxmugAlGobtT8qoXguFQ+v//VExP2ohQ/+tcKa6UkPpQ2+Di9Lgu7bcTyyA==", 1133129813),
         0,
         500
      );
      this.duration = var1.get(
         S.d("mcDYK6ziN9Ze28iyTdj1lv2X", -1381922851),
         S.d("U3u4HGeAgTx5UdrFqsDVwQ==", 199759635),
         400,
         S.d("IY2DSuK6QQWKARFydFFrs8SRWq0557mLxBDV6NYZXhsmgclvcWjfYH+2fqq4dp5smFNJWzn8CBJsk7Mh+c4=", 928307651),
         50,
         500
      );
      this.blockTime = var1.get(
         S.d("zCt0uHEnOt9XDG9pDQKGeqt+", 1858558400),
         S.d("7H9yhxrpwmbDXaF/x9AcRsfvN5Q=", 651428653),
         100,
         S.d("FMww3Qtd+NwjjfJMfR0YhgQYxXDLg6C32bJgOK4vxwDpfg+1+wGEJJognTTlRur8F3TcJxTjiSK34Q==", 1138640881),
         50,
         2000
      );
      this.releaseTime = var1.get(
         S.d("ID0fcJ4XIlf8VW0NXrDZzQhn", 1991556977),
         S.d("uIGYFztNXvEAy+pSMVAYEs34BrLLhAcO", 1477058149),
         100,
         S.d("SayKzy7RHBbBQXVyvT9rAEZLA9a1s7DFiG+8DCpn53c6PZnW2Q2ZYXfUGkEMS7+Bmgq+fznhaV/AdSnJaBc=", 1670336390),
         50,
         2000
      );
      this.spamRange = var1.get(
         S.d("BE/fpZX8V/z80an8I7qsdaUb", 1931109802),
         S.d("9N91+RhQ1L4SXmt26JKk5BJ6Yx0=", 1230918736),
         3.0,
         S.d(
            "dc6H0323j8dVkGwPRQZFu7nyBO/1x9+0lRC+60K7yNvY+LWXDH9+B15kESuiYvevHi5fTKWHsNoBQ0aJLcpRR2+W4ZUWIrMFBFWh5DzvYgu35DmUC5EWf3oXfGLJpLLTRIoXrZZ9",
            1601787473
         ),
         2.0,
         8.0
      );
      this.holdingLeft = var1.get(
         S.d("ZPvuVmLhINnR5jc2cTUWmgPm", 1123202052),
         S.d("DzIsTzUqRZgB6S0LgASkMTB/FbmarILf", -1869412869),
         false,
         S.d("9w9txC4qw4A8Yk/xqjJFxY4DUTWbACiZdt8PcZ+F+f0sbEduf18b+D3c2KvrI3zNial6Ce3CUEip2rpW8MY=", -1553047495)
      );
      this.holdingRight = var1.get(
         S.d("dSkwBBh0Wx8aKFp4m79vkjCT", 1832207805),
         S.d("HuDXimmZlnRx47SDTDEL363ifl5jmuRQbLg=", -675795319),
         false,
         S.d("rGXCy95h1dtdrIbDYBHNmaucGP7+Z5bapCbzJAH0dJ25gTdEq9JZxFrcE+ZknqFflWHebHuKpjUd/evnIDuTUQ==", 2025709999)
      );
      this.damaged = var1.get(
         S.d("74x46xYUL4MzRfkTnrnQaQCQ", 892488709),
         S.d("RvQV+U974xZ8aurWLpo=", 1620716196),
         false,
         S.d("DM1X19QbZaCs6HhDzVhaiMqOC8JDMTt2onPpXPOhjWUcmV6KPBqvLnRTJVYXor/nqwM9Gg==", 1865266110)
      );
      this.ignoreTeammates = var1.get(
         S.d("WCgTqTGHm3p2bsRybBpgA4XP", 1357098582),
         S.d("vheUcbhhax1V88T8/Owk8yKswsj4WCIEQNTlg+wQXk4=", -714896593),
         true,
         S.d("ADTS4vfQFZPkMEQ6onbCpPC7aAymNNKWC4Vy7LLXYIHTdDBDjLDiJHzp4q/CykoWtjx++fLe", 1202032533)
      );
      this.notChasing = var1.get(
         S.d("hpqQRwPWAwwvTPYhTnB4hY4S", 1664346967),
         S.d("ZEg1goyvMc+MlAGTiszdULnWE1U9GwCw1l7o8ee3+D7hDw==", 1416322868),
         true,
         S.d("3onGBiztY9sWs8ngBOG10/xX++HMLLWx7tQCMBpMYi+BJbJZvoBkx8cTzFh2VdxP+rvq0lHwuvywYitFKoyDiefSkml2sVQmYYt1V5bqXr6v/c6vYq/l6A==", -8553545)
      );
      this.onlyWhenTargeting = var1.get(
         S.d("tTqq0QYgO9g7nssNqn6JNEAp", 1860007881),
         S.d("7eT4zHUyt1+/25DJd4eczt0OwUGR/vCn2t8kJqF00MFJrlHyHMA=", -1951011686),
         false,
         S.d("IN90lO2oStmur2HXazjbQogBzVgiA6uCyPVfZ87DCQkVsY8f5LhwO8zUcl+SLzatAnZIkS2nre6TGeziQIG/fIfU0AUVKQ==", -102497924)
      );
      this.randomHold = var1.get(
         S.d("eBnyBZLmhaJpaEp3hn0mgA9b", -1934172087),
         S.d("lrGku4a5incmZcseAcMRZHTrbkPI1g==", 410368120),
         0,
         S.d(
            "0PMDOptSBfc9BO1J2jl1JV0fMFou+Tf20rpmC3UbSn9jN7JETNNw3VbhQ8L8gBof2tF11fhT0MR4Wh+IxfzAY9t2zPiUfSjJA3BxZOSmLmJwGTsrV40r7wnMOVREN+P3vF99O//zX2Y=",
            -113131743
         ),
         0,
         300
      );
      this.notWhenKb = var1.get(
         S.d("e7w9rPyV33+R4W0jhTbqkOr8", 374581182),
         S.d("Ful+MlwjeoDNZ/T5fR9W8hZrZGm48T7SIMmSVPBj8LmjeXsv", 1259755678),
         false,
         S.d(
            "ErQ6DFpAkdgEewPf3jASPpx9OK/ImWl9n+uOav72zwvw83XRxnZStRqmSApvmmbDpi8fF1Hj7t/wQSofjC+RM2og6q8E7dfjMuHlCl3fOcijbS8GxJAMrjqAqgUQqpKCS9BxJ68H//nMz35kyY+OTA==",
            -396291225
         )
      );
      this.notWhileBreaking = var1.get(
         S.d("fRH3y5gDaWlyreijR0PPCJGk", 782345182),
         S.d("PgH1o9abUOSllJl0dySfZ/RABHKSOQkbhqS6nvRAS6G6rxHn", -490399587),
         true,
         S.d(
            "EaFZsy+OlJdXYrprlLrLn1xcfJ0ZzVNgeiIfAgX9TWUR1IHu4FzsnMMrVnWfcnTVOnit8Gn2Ti807P1OlSZRekS7sIFIUuMFy7nLcsvPeZ5xVBYS0n+hAlVhhM9fWUHy6ga+X5GWFvDQwqz0ybSvM/DBaeIkpXrRub+WtlL+JvzLl1r+YYTPoHOMEYY1ELr7RA/1hk6YvbEDHP3hsmEZ8ZfkvCyzE/CKjtAqhDTpF3JmTA==",
            -877954014
         )
      );
      this.forceAnimation = var1.get(
         S.d("oBvLgYMbHqpMzPIalN9F1zVq", -943659323),
         S.d("TfmQ3MDWuOA9R8P9ygXod2eGRCtjT3FmTvJwjGIcul/SQ3JEKny6W+3f", 1053977183),
         false,
         S.d(
            "UNefEOKfM1XHtF+sqAPN6YsowKIekGdN/IwDDCxcjwGcJOEANAsmeA/zteOAAXRADV+LI02YKeTrN95Qf2isCOLjDrG1dV2mfOjxek/IJlP1FaJPE5Bc2/0x4h4bjrF21FKjeE3hyMMA+xZw9E3DyqFwGF2la/h/qqt0vdmgWuDhOaE8BmXbgB/N6gRpDmuCZzFPGV04FTaboMcs2Ob8SJfT",
            -1586154300
         )
      );
      this.wallHold = var1.get(
         S.d("obZCnB/8bfAq41Ls8jWgZu7V", 359430871),
         S.d("7IzRZfjHK/Jbwqvqt4bc5809w2zeKch6Tlc=", 905938488),
         400,
         S.d(
            "cDxGE/mNgm1eG/4FxsAUt8gkIrgWPbfpLAZAJUa8yy2cZ9PsE2rVqKbEJEdSAWQDA3NykjdvqCw2bIEZGglGdADOpYD8wxwjuH8q2dYvycgpkhEI5P/XHO/DobvBFkJjO8wxOSFygS6TGR3A4Xnu52CAQdhmEFFvPovb3KWTjpwRV0tgf8VPnyimkSvM+BGTMxLxBX4eDLzyxRrmJXGhmnImVsmC6FJt91tQUFA2zeM83QV+UP5StwBmFDPjvKJ8YpyYwdf2bvg/UOZN5cZPIVY2dyBM5bIeGXksl+pyuRdScS4WPMGczRrGbHKVsTQf1CG0KKckZhm/RqNjZlTEQ1gR8JyRWW3Msd9EbTbsPNrlpy5W7hTdU7oB6mLwKRzS3PAPikBNt9B/aJ26",
            2008241746
         ),
         50,
         500
      );
      ConfigCategory var2 = var1.getCategory(S.d("tUQ5lZI+AA4SgxeZ2pV6U739", 1620854809));
      var2.remove(S.d("yQaBFF1CiPdV+4Zm/jb6CRVhJXyLoj2SryHT/A==", 1741842552));
      var2.remove(S.d("rJeueJf4k5Au2OnJEnOiandE7h3+fwztZF0ZLFYbXCsXGQ==", 235835697));
      var2.remove(S.d("kkraNCzE7H3H7dBaKfPwCy5jXS89rhf9NL8=", -862955189));
      var2.remove(S.d("cUwgz2M0lrrgYKFv+b+VQQ==", -1075922381));
      var2.remove(S.d("bvejjGdNkSu2fy77savA8EFJ0vnjTFh2pC1XfNVL830cYBF7", -850618911));
      var2.remove(S.d("d7vhOfSH/ZHeGd/17/vPRex9", -1543251321));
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
      Minecraft var1 = Minecraft.m_20213497();
      C_57778754 var2 = var1.f_28396371;
      if (var0 != null
         && var2 != null
         && var0.enabled.getBoolean()
         && var0.forceAnimation.getBoolean()
         && var0.engaged
         && !var2.m_14571956()
         && holdingSword(var2)) {
         C_88708284 var3 = var2.m_68650840();
         var2.m_66233697(var3, var3.m_56605398());
         animating = true;
      }
   }

   public static void afterFirstPerson() {
      if (animating) {
         animating = false;
         C_57778754 var0 = Minecraft.m_20213497().f_28396371;
         if (var0 != null) {
            var0.m_76118449();
         }
      }
   }

   public static void onVelocityHandled(C_27971442 var0) {
      Recovered_2t var1 = instance;
      Minecraft var2 = Minecraft.m_20213497();
      if (var1 != null
         && var1.enabled.getBoolean()
         && var1.notWhenKb.getBoolean()
         && var2.f_28396371 != null
         && var0.m_74342766() == var2.f_28396371.m_27036738()
         && !OwnFireballs.pushingUs()
         && !Knockback.isEnvironmental(var0)) {
         var1.kbTicks = 5;
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.START) {
         this.tick++;
         Minecraft var2 = Minecraft.m_20213497();
         if (this.confirmTick < 0 && this.landedId >= 0 && this.tick > this.landedTick && var2.f_26407825 != null) {
            C_42232651 var3 = var2.f_26407825.m_99124674(this.landedId);
            if (var3 instanceof C_40996800 && ((C_40996800)var3).f_08273840 > 0 && ((C_40996800)var3).f_51635995 == ((C_40996800)var3).f_08273840) {
               this.confirmTick = this.tick;
            }
         }
      }
   }

   public static void onAttackSent(C_94816707 var0) {
      Recovered_2t var1 = instance;
      Minecraft var2 = Minecraft.m_20213497();
      if (var1 != null && var2.f_26407825 != null && var0.m_62746061() == C_11587539.f_13181237) {
         C_42232651 var3 = var0.m_22189017(var2.f_26407825);
         if (var3 instanceof C_40996800) {
            if (var3.m_27036738() != var1.landedId || var1.tick - var1.landedTick >= 10) {
               var1.landedId = var3.m_27036738();
               var1.landedTick = var1.tick;
               var1.confirmTick = -1;
               var1.windowBlockFrom = -1;
            }
         }
      }
   }

   private boolean hitWindow(Minecraft var1, C_57778754 var2) {
      if (this.landedId < 0) {
         return false;
      }

      C_42232651 var3 = var1.f_26407825.m_99124674(this.landedId);
      if (var3 instanceof C_40996800 && !var3.f_42219270) {
         int var4 = this.landedTick + 10 - 2;
         if (this.tick >= var4 || this.confirmTick < 0) {
            return false;
         }

         if (this.enemyNear(var1, var2, this.range.getDouble(4.0))
            && (!this.damaged.getBoolean() || var2.f_51635995 != 0 && !Knockback.hurtByEnvironment(var2))) {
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
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.f_28396371) {
         C_57778754 var3 = var2.f_28396371;
         boolean var4 = this.kbTicks > 0;
         if (this.kbTicks > 0) {
            this.kbTicks--;
         }

         if (this.enabled.getBoolean()
            && var2.f_26407825 != null
            && var2.f_70816363 == null
            && holdingSword(var3)
            && (!this.holdingLeft.getBoolean() || Mouse.isButtonDown(0))
            && (!this.holdingRight.getBoolean() || Mouse.isButtonDown(1))
            && (!this.notWhileBreaking.getBoolean() || !breakingBlock(var2))
            && (!this.onlyWhenTargeting.getBoolean() || Recovered_22.hasTarget())) {
            long var5 = System.currentTimeMillis();
            boolean var7;
            if (S.d("Y1lOo0TUbIc=", 1047504069).equals(this.mode.getString())) {
               boolean var8 = this.enemyNear(var2, var3, this.spamRange.getDouble(3.0));
               boolean var9 = !this.damaged.getBoolean() || var3.f_51635995 > 0 && !Knockback.hurtByEnvironment(var3);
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
            } else if (S.d("W8lIpX/gRAyJBKkXyp9pzNM6U/E=", 506712586).equals(this.mode.getString())) {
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
            if (this.enabled.getBoolean() && var2.f_26407825 != null && var2.f_70816363 == null) {
               this.keepUseUpWhileBothHeld(var2, var3);
            }
         }
      }
   }

   public static boolean blocksRightClick() {
      Recovered_2t var0 = instance;
      if (var0 != null && var0.enabled.getBoolean()) {
         Minecraft var1 = Minecraft.m_20213497();
         return var1.f_28396371 != null && var1.f_70816363 == null && holdingSword(var1.f_28396371) && bothClicksHeld() && !var0.blockingNow;
      } else {
         return false;
      }
   }

   private static boolean bothClicksHeld() {
      return Mouse.isButtonDown(0) && Mouse.isButtonDown(1);
   }

   private void keepUseUpWhileBothHeld(Minecraft var1, C_57778754 var2) {
      int var3 = var1.f_58088711.f_49149367.m_31350030();
      if (!bothClicksHeld() || !var2.m_12809585() && !this.useForcedUp) {
         if (this.useForcedUp) {
            this.useForcedUp = false;
            C_23708450.m_57566831(var3, C_76792751.m_40094820(var1.f_58088711.f_49149367));
         }
      } else {
         C_23708450.m_57566831(var3, false);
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

   private boolean hurtTime(Minecraft var1, C_57778754 var2, long var3) {
      int var5 = var2.f_51635995;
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

   private boolean enemyNear(Minecraft var1, C_57778754 var2, double var3) {
      C_40996800 var5 = this.nearestEnemy(var1, var2, var3);
      return var5 != null && (!this.notChasing.getBoolean() || !runningAway(var2, var5));
   }

   private boolean againstWall(Minecraft var1, C_57778754 var2) {
      C_40996800 var3 = this.nearestEnemy(var1, var2, this.range.getDouble(4.0));
      if (var3 == null) {
         return false;
      }

      double var4 = var3.f_78826675 - var2.f_78826675;
      double var6 = var3.f_97691941 - var2.f_97691941;
      double var8 = Math.sqrt(var4 * var4 + var6 * var6);
      if (var8 < 0.001) {
         return false;
      }

      var4 /= var8;
      var6 /= var8;
      float var10 = var2.f_80130373 * (float) (Math.PI / 180.0);
      if (-C_45510667.m_61414107(var10) * var4 + C_45510667.m_64246150(var10) * var6 <= 0.0) {
         return false;
      }

      int var11 = C_45510667.m_80489169(var2.f_31030949 + var2.m_75246573());

      for (double var15 : WALL_STEPS) {
         C_32594356 var17 = new C_32594356(C_45510667.m_80489169(var2.f_78826675 - var4 * var15), var11, C_45510667.m_80489169(var2.f_97691941 - var6 * var15));
         if (var1.f_26407825.m_77852500(var17).m_41958956().m_80029306().m_99009358()) {
            double var18 = Math.max(var17.m_32364273(), Math.min(var3.f_78826675, var17.m_32364273() + 1.0)) - var3.f_78826675;
            double var20 = Math.max(var17.m_23514936(), Math.min(var3.f_97691941, var17.m_23514936() + 1.0)) - var3.f_97691941;
            return Math.sqrt(var18 * var18 + var20 * var20) < 4.0;
         }
      }

      return false;
   }

   private C_40996800 nearestEnemy(Minecraft var1, C_57778754 var2, double var3) {
      C_40996800 var5 = null;
      double var6 = Double.MAX_VALUE;

      for (Object var9 : var1.f_26407825.f_51003174) {
         C_40996800 var10 = (C_40996800)var9;
         if (var10 != var2
            && !var10.f_42219270
            && !(var10.m_09697920() <= 0.0F)
            && !Bots.isBot(var1, var10)
            && (!this.ignoreTeammates.getBoolean() || !Teams.isTeammate(var1, var10))) {
            double var11 = var2.m_22973163(var10);
            if (var11 <= var3 && var11 < var6) {
               var5 = var10;
               var6 = var11;
            }
         }
      }

      return var5;
   }

   private static boolean runningAway(C_57778754 var0, C_40996800 var1) {
      double var2 = var1.f_78826675 - var0.f_78826675;
      double var4 = var1.f_97691941 - var0.f_97691941;
      double var6 = Math.sqrt(var2 * var2 + var4 * var4);
      if (var6 < 0.001) {
         return false;
      }

      double var8 = ((var1.f_78826675 - var1.f_09368719) * var2 + (var1.f_97691941 - var1.f_84066837) * var4) / var6;
      return var8 > 0.12;
   }

   private static boolean holdingSword(C_57778754 var0) {
      C_88708284 var1 = var0.m_68650840();
      return var1 != null && var1.m_23235460() instanceof C_64104387;
   }

   private static boolean breakingBlock(Minecraft var0) {
      return Mouse.isButtonDown(0) && var0.f_81460813 != null && var0.f_81460813.f_92820457 == C_25850426.f_13890456;
   }

   private void drive(Minecraft var1, boolean var2) {
      C_23708450.m_57566831(var1.f_58088711.f_49149367.m_31350030(), var2);
      this.holding = true;
   }

   private void stop(Minecraft var1) {
      if (this.holding) {
         C_23708450.m_57566831(var1.f_58088711.f_49149367.m_31350030(), C_76792751.m_40094820(var1.f_58088711.f_49149367));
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
