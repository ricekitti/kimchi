package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.ConfigCategory;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.module.Mod;
import com.snowy.util.Bots;
import com.snowy.util.CombatTrace;
import com.snowy.util.Conditions;
import com.snowy.util.GameAccess;
import com.snowy.util.Knockback;
import com.snowy.util.ServerSprint;
import com.snowy.util.Teams;
import com.snowy.util.Weapons;
import java.util.ArrayList;
import java.util.Random;

public final class Recovered_1q extends Mod {
   public static final String PAUSE = S.d("9YWdQBBSYOcTVg==", 317916763);
   public static final String ADAPTIVE = S.d("+CftrOV05db3GEkqD5lwnw==", -1473688369);
   public static final String MID_TRADE = S.d("NATEcBj88lXJPM1pg1yrHfOM", 618003031);
   public static final String CRITICALS = S.d("3jGARZw0wcZ3/YWgbyMw0aFc", -1105036098);
   private static final double TARGET_RANGE = 6.0;
   private static final int LONG_AGO = 1001;
   private static final int SWING_HALF = 3;
   private final Property mode;
   private final Property pauseDuration;
   private final Property waitForDamage;
   private final Property tradesDelay;
   private final Property useServerTime;
   private final Property fakeSwing;
   private final Property critsAllowReduce;
   private final Property requireDamage;
   private final Property cancelRate;
   private final Property cancelRateAir;
   private final Property requireSprint;
   private final Property requireWeapon;
   private final Property critsThrough;
   private final Property damaged;
   private final Property shadowTrace;
   private final Property maxSelectDelay;
   private final Property maxHoldDuration;
   private final Property tradeWindow;
   private final Recovered_11 rhythm = new Recovered_11();
   private final Recovered_1f midTrade = new Recovered_1f();
   private Recovered_11.Decision lastRhythm;
   private Recovered_1f.Decision lastMid;
   private boolean sprintBefore;
   private int lastDecisionTick = -1;
   private int clientTick;
   private adm rhythmWorld;
   private boolean knockedBack;
   private int knockbackTicksLeft;
   private static final int KNOCKBACK_TICKS = 5;
   private int seenPushes = Knockback.hitPushes();
   private final Random random = new Random();
   private boolean decided;
   private boolean cancelThisTick;
   private int unhurtTicks;
   private int sinceHit = 1001;
   private int targetId = Integer.MIN_VALUE;
   private int openingClicks;
   private boolean newHurt;
   private boolean attacked;
   private boolean traceFailed;
   private final int[] clickTicks = new int[21];
   private int clickCount;
   private boolean clickedThisTick;

   public Recovered_1q(Configuration var1) {
      super(
         var1,
         S.d("8CjNoepCEJ90HEih+sH9a4Ugifo=", 1652713588),
         S.d("t8hKGM2VVaHYaoD6", 1683704745),
         S.d(
            "83TDrGHSFmQqencBbEzm8AyJBleenSKuVUD5cT4YulNH+8a0cPsAPSv45rLQACv6Cc8TU7TVuifTrZKFEygp1kGiJGnKK0mU/adLlLWU+gayMZkmoqRaNWhNyJU+40K4g8dP5o3S/vBktcb+cqI=",
            -1610346238
         )
      );

      for (String var5 : new String[]{
         S.d("12vg+myNrdkpZQ==", -1999004512),
         S.d("7M8Znll3p/CAD2UNumFcbu4IuvwfksSNZhsJ8eoKtQuPYIS8", -523421584),
         S.d("2nMikSAWVTjHGVN8Tp0VrB2/xc7A6ORv", 619716787),
         S.d("YZ8sgSYVarZ+n19VHdLH4iBgJjPJ5cHr", -1783663051)
      }) {
         var1.getCategory(this.cat).remove(var5);
      }

      double var8 = tickValue(var1, this.cat, S.d("kNmFNHc7wRTZb3VG22pMgQB6seMrCZls8fpYHA==", -2066199389), 10.0);
      double var9 = tickValue(var1, this.cat, S.d("qlLyCBrKcAozndr0/pjtap739l0M5Mq+", 1995673226), 5.0);
      Property var6 = var1.getCategory(this.cat).get(S.d("9TgQxcOhUbU=", 740736247));
      if (var6 != null && S.d("LnmCYOBfTNi+JNXb", 867478269).equals(var6.getString())) {
         var6.set(S.d("9N5TFjYRSvtmXA==", 57975230));
      }

      this.mode = this.mode(
         S.d("oomEhQaXyyw=", -1986249114),
         S.d("20LzjiJ3SN8=", -469861370),
         S.d("5wn4UUM2pYut1g==", 240537847),
         new String[]{
            S.d("aO2FQK4t1EkHrg==", 703754382),
            S.d("n44iEJqordg/M27Jnq39pQ==", 202974529),
            S.d("1foNOgCxyK8rXjFbgThx6Li7", -1149816194),
            S.d("Y3Z/Wr5F9+jAOuaTvbDyg9PO", 1677071701)
         },
         S.d(
            "dZOz7CeEFzwNyE9ArAzbrCErVwFjSL44B+yK6x/X27Dtqz6oyAiBijyoOXwFrsi+VL8RSgH+jB9TRBFgyXCP1PesX8nNz2MoKGgMpEbB+78ZIlllEvB/gGwG1I5iXFmYPLKsuQyFRk98QwT+KQ3Ja3nLyZD7iAUdzudprOzeyQ8Y0LvPuHkl0VZw0Jm99nN5wH8unzoGZAcxHmKD83xJ2GbfAXgqnfJPRfvPEygdwis82crlI+yngjB0yuiOZEtF0bTpqZ8Tmi2SvIPMAAy/Q9RM4mwfdn1rk/XGQpjvlCFuDonyNVAYQVpbeZRwbzxAH48YgvXD4JFiYiDWCacUa37bG7lK0i1EZVUjl5//HKQOymXz/8Bj+NlDwNo32OZooW6LO0KqdD4JYYaHUUi9HRcgUjtUoX96ldqXYUyN71vGp2YKzBx0HzDOZ9GPGh/qD6+V6AJaj7JCx7A89ufyC0TWOO+ZcAZ21jULPR8ZueE3RZoGyE0cUIrL8n68EsKjqV7AuDVVuNIZRRWfNQhIHL/f0eKy69EiVKy88FoNlS9JJK6ARL0X+n3+L19roSXXS+OAO84F42vq/U4CQ3TdLPjQdOMjPvO0P16xYu/IccbDFV1rqIUo4wrZKTMjQxtagA0X9W9vyK733puD6aHtb2nlKr4v8/afHavMGY43N+ShoQrFw3KYo6HY39rUagOgk8NHditc7pTM5MyY9iuhGrlnatrfDMNWu8adK6I41Zhcc1PEHnq2fMJ6nO3Iu+ei0EBa0N75Q7OvEv3c1U9ythIWGYwJHBD7mSwHqex0xg7RKt6n1EHK5stpZSd0QM85Qa02kyVO2ICi7d/8/aZ83h+TG5b8FP1cX5E4YrT/Xj4mwpzuSrMh2V+ivKTbRyoDHX51xD07cMx040uLOPMyreQjHNhgZXa1NA9JfKj0rt7Z0hkDSHjyFETiwTEm42S775lqysqPBdJIMIXhtXAcUF587qnL/jv0jeYyWVWAEdbqd3kb6zhiyw==",
            -1422296534
         )
      );
      this.pauseDuration = this.num(
         S.d("jBWPTmDOaxE=", -331104391),
         S.d("THjHJ5Dr9JyzLgo34aOe+3qWVrrCeX0GIaXV1w==", -1887342798),
         400,
         0,
         500,
         S.d("K0Tc2HPt", -639292413),
         S.d("XZS5oDE5JKvg6e67rGrUx7NZh35SIWKKoVIuQ7A1SxxdAiFxcrDUrtNoOk5rbO81vQFCDHnlshf7woOAx/gr7734CTc75AN1JOrmI5QHv3JHxzfWBRAFRX9Z+7wT5UNEm/c=", 946614900)
      );
      this.waitForDamage = this.dec(
         S.d("4KiZi7BoSt8=", 642716242),
         S.d("RyqL4Ds01HC9G5E+nEG4PStWx6BzeI/csvwRHyD4", 739580842),
         0.0,
         0.0,
         5.0,
         S.d("yi2hbHRM3dGBSDANfK8=", 1243535626),
         S.d(
            "faAF4jYzi4Na2YK9w5qJivE08r6bEQni4mv+O5wknVDx5hC0ECts0+r2zWOSvm/bx9FgG7jp0eXKvwpFotjNRq5DosjvYK4n3254xcGstQtbcBBhcIlYYhJfxHnthq3vwHbFFg==",
            284432306
         )
      );
      this.tradesDelay = this.num(
         S.d("0US+8HzcA3Y=", 1160244726),
         S.d("RqJDYQkTTTjA9ajUpXFrdQxW5pi7fSO9", -1003671603),
         50,
         0,
         250,
         S.d("j73fImUo", -1093161927),
         S.d(
            "9gH9g7sghX32uKMEVGGTci4l3gAgieBJiYwj4wfhfRN0LaX73BFbR3VU8HnBDNQmabFMNJA5MwDLnPQepvBWGhwnAdmCWUaHQO2h7eQPsEc3fy6chmudKxEnpuNdyHycPwml6kvoEa4=",
            21196636
         )
      );
      if (var8 >= 0.0) {
         this.pauseDuration.set((int)Math.round(var8 * 50.0));
      }

      if (var9 >= 0.0) {
         this.tradesDelay.set((int)Math.round(var9 * 50.0));
      }

      this.useServerTime = this.bool(
         S.d("3/rz0sXbcbY=", -704066627),
         S.d("tj3zcJ90PQ5VYB5Mgpe6IVPKQhB1f1OcpEihzV19", -534876964),
         false,
         S.d("O++t2zXOeYQKiO7PeRQgf5BO3DdbbWKw1I387rdxO/pJRms9L8XinHHwn9K9KbR7f0rYlNrQ/LT6yuO7PeXFK82Q1/h9BP1sDO2p2CgU4MvDGAJ6an8K9ae9", -900574463)
      );
      this.fakeSwing = this.bool(
         S.d("GRzyYbncMOU=", 859143223),
         S.d("pbCBFV9q8TsumHckflYxUpBLU20=", -998847313),
         true,
         S.d("BQrobLDbJTNVcxeYG+AksTcyk4OFvSwBKWLNgXzEJY7JvRJyAuW4qkcw8I0xYE4yAs918zuahJhNoHHFfVqlZZQO", -290827358)
      );
      this.critsAllowReduce = this.bool(
         S.d("nui08TSE0Ac=", 1695884448),
         S.d("mDqIg8ntqSYVaVqJ6W9w7AvGL02On3mE4EqfRgQij22GrwAWEru7t0cFLgM=", 1341358498),
         false,
         S.d("uVYJkA9s1/GRXYs8AGb24Gau1ur8UB+auR7VKwBbAP+okYezv6E9a2z4tQCQJQ==", 1932631110)
      );
      this.requireDamage = this.bool(
         S.d("TPPfw4Gx+9Y=", 1838074345),
         S.d("n7nta5dphEEhEqxElri94UJv76IjzgZKMoelpQ==", 1621740674),
         false,
         S.d("HHPWc5dxbq6WRR9nzEPFeMhg3XruyGoF+7tFw4O7/34XrgcG4sD/AsNSV5BtaZojF99htMJDzgOGKs9BIfvF2KhSXKDb5sezCH3QwDYh5w/y9g==", 1523984431)
      );
      this.cancelRate = this.num(
         S.d("PrEqupY4olDX4mv0UGS2c5QoR8G92w==", 2130197367),
         S.d("oQTh+XSQjaj+qQRgvoC614gVNeh1dQ==", 1164321584),
         100,
         0,
         100,
         S.d("tng=", -339560733),
         S.d("ksoTAZh2hwHO0btZoKD4cyIDNllY2oQBzsqHl3zCwTiaAKzTOfsDmA50nkkFgTIfRMtksQV2pZgr0SuXArE=", -199223435)
      );
      this.cancelRateAir = this.num(
         S.d("OtZYdDMRZlXbmTCxS31XxohiS8Y7Vw==", 1973483507),
         S.d("ZC6mCHFfxxqGMOvEeuo0WN8F4TKqu6HbPCDuJ+UK", 833781914),
         0,
         0,
         100,
         S.d("3ws=", 607658936),
         S.d("6wwEk60BOTjI8qiVF+EaZWt9Z5q0yyuA+9HTPy/yTD8fVUcey/ugBChtGQxaxBfexbbwEAz4d0RZ+QEHw9+SJl3Ej6gkKmBG", 48748835)
      );
      this.requireSprint = this.bool(
         S.d("vEIcYVzRbKR3/zRrC9hyXOOLTkM=", -14478423),
         S.d("1b0WiAZCCJtMaoDbMQkNo2gxRB/5VoFtmPIzbA==", -869614552),
         false,
         S.d("KSZ+6SxB34nE1Cma0h+4cXrtalkO438sspqd9PX6jjmcw7Mc3ipB+mQOYF8=", -301399089)
      );
      this.requireWeapon = this.bool(
         S.d("qvysQaeXDcO/1sBN5d34WQKGTwI=", 475289944),
         S.d("IWvqNkbByI1dxFLkIYmavAxMnndN/ZmtDVIQ2Q==", 1393877135),
         false,
         S.d("cFGOMSUNKIzNWwF7SI/C8StKZsJ79xfWB3Wxow5aekSr8pLyJK1NfJobpK6yeCf1xOnklZftLAEZhchd2WoPpbz3h2C9ovVo9rQbzQ==", 1896764202)
      );
      this.damaged = this.bool(
         S.d("jWPb79ezg/dSLvwdjn4fDu6Ne8Y=", 1252656181),
         S.d("kFliE33V8CooPWX90gA=", -323971022),
         false,
         S.d("9OdNCGIKnjIBpdLZT+q3R9SJdUeZ56AgQz98NPhf8v77MT3nd/3bbWuK2Z8cUXSgNwiyng==", -1274456926)
      );
      var1.getCategory(this.cat).remove(S.d("X2l4arhHILt6+BXLYDZpwJtC", -995556366));
      var1.getCategory(this.cat).remove(S.d("glPbde66Qv5KUvpYCZNofAzmdNQ=", -340825129));
      var1.getCategory(this.cat).remove(S.d("VcUH2EmJR7clyg==", -770678619));
      this.critsThrough = this.bool(
         S.d("b+o0DCVrMV8=", -1486595541),
         S.d("Ms6vNujPrWf8T4m830vdzdRMmviz1/YwM5M=", 797315787),
         true,
         S.d(
            "msGE/jo7aNUTc1+BDmEXrD8JfWfxG9HnOdkCtEg6BpUSDvBsFdcnzO24EoRHUHrY++TRWZfZADuTTR3wCJbexks0Axfb6vzvNag6+vAXk994sknW7pPnRaOqAD8gXgWTp3gkQZz2NVXrJmf4rF4vCRaf6fV03yHNjDf572hET4VENQRctXw4sWCue+jHGSWiBwXOAEbcm/KB8PSX1qfGo7yxN9UP/hsijvNNSLfs5DUCNQ+iFawv+KOQRKk=",
            1300541291
         )
      );
      this.maxSelectDelay = this.num(
         S.d("AvYMLcJ1rFQ=", 965286029),
         S.d("cM4DsrrjWc56LJEy6zdf6gr1oJ+/+C6yV22di9XxkGE=", -605200318),
         100,
         0,
         100,
         S.d("tJnka6nu", 1784572457),
         S.d(
            "Ykx4L10bkN3/yFXskjNMZFIE+BH20vofK/ZUYC6545QHOOjIwPXYzlifaHlAQ53fVT5/mQzcCsyha8UfkBikcoC9GNVUoZJ5w29DaCSAQqYK+vc6vSAbCR7aif5iIt/viTtzjM6Oaqu4r9rkf6v9wTPb2MG6p49NePP2XNXNAw1rSUt6mMH9iRPBwXlPYybt+pKi5xvwHoLtc/OblbQozpH6IKLmb2mXyBA7Mkq2TWiDutjo5pPMYKEORvGzUZGRsaEBbfEoNLhtGk/wuZinXRpPYwvr0WzerZ8kxLYMNehGlOV1VRqJncv8",
            78569360
         )
      );
      this.tradeWindow = this.num(
         S.d("IiXPSnldXM0=", -190906875),
         S.d("v5EGn2AU4FqHWfXwfVT88vWsH7KpJZFg", 266071959),
         2000,
         500,
         5000,
         S.d("z0TKclbx", -607385055),
         S.d(
            "3xWo651BQirUfsGH96BhK4POlXIc5JDJ+TEaI+74H/5m+vUfs5z1Dg0z3rMK+epxk/q7KAT4NTYV8/P/k12E36wgxPOjveT+2GrMTss9Crn0/PgwqOrP63wCCsN0V3BVDdJjdgsGEnw6Me68o1bQYhWV2RkhjWBrhwEWZHxW4Y4=",
            809850163
         )
      );
      this.shownWhen(this.maxSelectDelay, this.whenMode(this.mode, S.d("wwlMe1kDRbR9gMom0VIX0SSu", 95970809)));
      this.shownWhen(this.tradeWindow, this.whenMode(this.mode, S.d("MnH765KltruAKlgpWu6/wcsQ", -1332590736)));
      this.shadowTrace = this.bool(
         S.d("8HwIqwcON/hSsw==", 2072017691),
         S.d("cNkB9TtIIWs8XgAfXd/8Lzyekrz/8KfI", -115457995),
         false,
         S.d(
            "Z+H4dnVHKnwfLCxgK9CQt4wZXQ712qFw9f9D5D1C7kBWplTs7szb1zvdY4P9K+9Q9IZTHmgwHv+G5iRsZnbyz1fI1hDhaZGge75tgPaE+TmQtcsdhRyzLxAdLNSU0Rl/BrMeU8QIr75lvIkyx4S7pYrj2xLNFkW8PIXzrp/vG1Kp3JucqdJnnq/87yCQWkRvPF9NluBaTJj0yNUDc27mVIQ8v6HCUr/26bdCzVJVdB2ycxacFMY8mlgJ0TczaYXQZ2hZUTxotPyd6GGlAWp+ZJ5+pqK+CJG/c6+FTO18Fqldn8oDJ4t4knB2/mwl3CKAgjzqqKmnQy5YHN8VcBu4oGmaFcxmSrajhHwBohAtTrQNUVOEo8fQfmZ22ynaB7+5BtlM7Xld",
            -2056400903
         )
      );
      this.shownWhen(this.pauseDuration, this.whenMode(this.mode, S.d("FTpCsnc/xIvosA==", -1896462611), S.d("ID3LX6pSFwqGG2gF6ZKqkx+U", -2140981307)));
      this.shownWhen(this.waitForDamage, this.whenMode(this.mode, S.d("c41r4sLmp7ukWg==", 1289944138)));
      this.shownWhen(this.tradesDelay, this.whenMode(this.mode, S.d("aHY1BGtpkLkriw==", -2002328752)));
      this.shownWhen(this.useServerTime, this.whenMode(this.mode, S.d("xpOOmxOZRx5HQQ==", -1952897389), S.d("haOBfBP0DA2ho3Hsjx7OvDyf", -606584246)));
      this.shownWhen(this.cancelRate, this.whenMode(this.mode, S.d("UymuLAb1Qx96Bg==", 1763332132), S.d("7tFZaKCahuMRNRTsUnGfe0Ts", -169760427)));
      var1.getCategory(this.cat).remove(S.d("kTHJ/hzM8N4SCvkfZZZgir3mvP8=", 31639047));
      var1.getCategory(this.cat).remove(S.d("z9x+WjYXblXbMaNpoJsxopxHIxA/6SfUS2xEmWYFBGTN4Uaf", 1807636675));
      boolean var7 = var1.getCategory(this.cat).get(S.d("C4SMwotNQ0+Wn4FEO4WXsNOJxXIYJjY4/K+WH/pLoAGghg==", 2054486735)) == null;
      this.maxHoldDuration = this.num(
         S.d("Ki1avmc7hG4=", 805476608),
         S.d("zddw3ijVVCMoqP+Cp7EaomeZlIF3F8HYnPpFxusaLKJwOQ==", 1904054809),
         500,
         0,
         500,
         S.d("oDUfTZrD", -1850245907),
         S.d(
            "W6xHkz6ibGoAvZvNwJlzmAtGUHuSN7Ok3KKI4EEGmOzZFYPyWwYPCdxMPq/TIw9Z35w5BYFZ1qBPUFRv8qT8KYx1a+9tziops4/17E4DZFZh3CiJgjqNBrrt4wEHE/8MrMXkIH7SAGvLr+MGInNlZqbDE2w0sDa2m7HUfxY/Pv2PIVymlRugKF16/Wyjlg7lyyjZylaLL0dZnnHQ1Q2Fd0i/D9f+lguktauBpn3sbVeHJyRaBZA73ni7JzgY5TH984zEnhJO",
            1653289822
         )
      );
      if (var7) {
         this.maxHoldDuration.set(this.pauseDuration.getInt(500));
      }

      this.shownWhen(this.maxHoldDuration, this.whenMode(this.mode, S.d("4c6mZumC0JMaER6fg3uWCQ==", 1809926079)));
      this.shownWhen(this.critsThrough, this.whenMode(this.mode, S.d("ljlxozACdQjIS6XMVQBXcA==", 764167940), S.d("8ici0pizr9tkO2FIKe8krDeM", 675660572)));
      this.shownWhen(this.critsAllowReduce, this.whenMode(this.mode, S.d("Sa7Y3SSwXwRh3FvXnCRcho+E", 1476394695)));
      this.shownWhen(this.requireDamage, this.whenMode(this.mode, S.d("Z3Qg0J31dMyjjCxENhVThBNV", -2068917366)));
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      ave var2 = ave.A();
      if (var1.phase == TickEvent.Phase.START) {
         this.decided = false;
         this.unhurtTicks = var2.h != null && var2.h.au == 0 ? this.unhurtTicks + 1 : 0;
         if (var2.h != null && var2.f != null) {
            this.clientTick++;
            CombatTrace.setTick(this.clientTick);
            this.sprintBefore = ServerSprint.sprinting(var2.h);
            if (this.rhythmWorld != var2.f) {
               this.rhythmWorld = var2.f;
               this.rhythm.reset();
               this.midTrade.reset();
            }

            if (this.clientTick % 100 == 0) {
               this.rhythm.prune(this.clientTick);
            }

            boolean var3 = this.traceTick(var2);
            this.clickedThisTick = false;
            boolean var4 = this.rhythmMode() || var3;
            if (var4) {
               this.midTrade.tick(this.clientTick, (int)Math.round(this.tradeWindow.getInt(2000) / 50.0));

               for (wn var6 : var2.f.j) {
                  if (var6 != var2.h) {
                     if (var6.I || var6.bn() <= 0.0F) {
                        this.midTrade.forget(var6.F());
                     } else if (var6.av > 0 && var6.au == var6.av) {
                        this.rhythm.flinched(var6.F(), this.clientTick);
                        boolean var7 = someoneElseNear(var2, var6);
                        this.midTrade.flinch(var6.F(), this.clientTick, var7);
                        int var8 = this.rhythm.sinceCounted(var6.F(), this.clientTick);
                        if (var3 && var8 >= 0) {
                           this.trace(
                              S.d("tcsSWpiqVXk90gBwOaE=", -234679565)
                                 + var6.e_()
                                 + S.d("A7yENg==", 2020711535)
                                 + var6.F()
                                 + S.d("Y4AIPQ==", 1693024267)
                                 + var8
                                 + S.d("VAE3s5s4XuWq/DtOF0ls9t8n1Oet7ObnF9hdUutraoFNDhB5UINnlSNHcTAk2PWdOigUtJBhua3HCg==", -1617929676)
                                 + (
                                    var7
                                       ? S.d(
                                          "b8pYnWf4cKZfM8zYJ6K0umOR1Xbtd9841Vxyb5SmD3AjdVOLyBe4auBoftC37Oto427SApNKdWsHc1oLD98zUog9krggxPaBQ/ybFsHjivbERPfAh6qrN6EG3PYpo2J0bj8=",
                                          756145351
                                       )
                                       : ""
                                 )
                           );
                        }
                     }
                  }
               }
            }

            int var13 = Knockback.hitPushes();
            boolean var14 = var13 != this.seenPushes;
            if (var14) {
               this.seenPushes = var13;
               this.knockedBack = true;
               this.knockbackTicksLeft = 4;
               if (var3) {
                  this.trace(
                     S.d("amIXAqPUkwzptxVMVgV5AKwU+yddS2Ib0y09FA==", 743313477)
                        + CombatTrace.f2(Knockback.lastPushSideways())
                        + S.d("OUd8yRp7BTw=", 61580953)
                        + CombatTrace.f2(Knockback.lastPushUp())
                        + S.d("i/m/YWv324UtNYf6QHh7xA==", -375844348)
                        + bit(var2.h.aw())
                  );
               }
            } else if (!var2.h.C && this.knockbackTicksLeft > 0) {
               this.knockbackTicksLeft--;
            } else {
               this.knockedBack = false;
               this.knockbackTicksLeft = 0;
            }

            boolean var15 = var2.h.av > 0 && var2.h.au == var2.h.av;
            if (var3 && var15) {
               this.trace(
                  S.d("VbLty+hV1nb/tBmuscJtZ6HZxnO9EtIO", -1792691433)
                     + CombatTrace.f2(var2.h.bn())
                     + S.d("RgZh3imPIOTauQ==", 1191352559)
                     + bit(Knockback.hurtByEnvironment(var2.h))
               );
            }

            if (var4 && (var14 || var15 && hitByPlayer(var2.h))) {
               this.noteIncoming(var2, var14, var3);
            }

            if (var3) {
               String var16 = this.midTrade.takeTransitions();
               if (var16 != null) {
                  for (String var12 : var16.split(S.d("gfA=", 627367668))) {
                     this.trace(var12);
                  }
               }
            }

            wn var17 = target(var2);
            if (this.useServerTime.getBoolean()) {
               if (var17 != null && var17.au == 10) {
                  this.sinceHit = 0;
                  this.newHurt = true;
               } else {
                  this.sinceHit++;
               }
            } else {
               int var18 = var17 == null ? Integer.MIN_VALUE : var17.F();
               if (var18 == this.targetId) {
                  this.sinceHit++;
               } else {
                  this.targetId = var18;
                  this.sinceHit = 1001;
               }

               if (this.sinceHit >= 10 && this.attacked) {
                  this.sinceHit = 0;
               }
            }

            this.attacked = false;
         } else {
            this.attacked = false;
         }
      }
   }

   @Override
   protected boolean onSend(ff<?> var1) {
      if (var1 instanceof in && ((in)var1).a() == in.a.b) {
         this.attacked = true;
         if (this.rhythmMode() || CombatTrace.on()) {
            this.noteAttack((in)var1);
         }
      } else if (var1 instanceof is && CombatTrace.on()) {
         is.a var2 = ((is)var1).b();
         if (var2 == is.a.d || var2 == is.a.e) {
            this.trace(S.d("WCsNEyGFdww=", 167040900) + var2.name());
            bew var3 = ave.A().h;
            this.sprintBefore = var3 != null && ServerSprint.sprinting(var3);
         }
      }

      return false;
   }

   private void noteAttack(in var1) {
      ave var2 = ave.A();
      if (var2.f != null && var2.h != null) {
         pk var3 = var1.a(var2.f);
         if (var3 != null) {
            double var4 = hitboxDistance(var2.h, var3);
            boolean var6 = this.rhythm.attacked(var3.F(), this.clientTick, critical(var2.h));
            this.midTrade.attackSent(var3.F(), this.clientTick, var6);
            if (CombatTrace.on()) {
               String var7 = var6 ? this.midTrade.takeSprintShadow(var3.F(), this.clientTick) : null;
               this.trace(
                  S.d("4D90mKPOji0=", -1746688136)
                     + var3.e_()
                     + S.d("cWymB3j9", -515270746)
                     + CombatTrace.f2(var4)
                     + S.d("5n+vytvCsIGbx45WkD1E/w==", -1931302509)
                     + bit(var2.h.aw())
                     + S.d("U8Ny8KhHkI7OwQ==", 1842168984)
                     + bit(this.sprintBefore)
                     + S.d("im/9FpqghWR0dDL0", 467638781)
                     + bit(critical(var2.h))
                     + (var6 ? S.d("upfIECX0/BqGHJTfmdvcTmWKKjKgONFzU+nVSiNAzZIxHL4/wyxUvjcR9G7gGqRVQleiJ5fV1dajuA==", -187853889) : "")
                     + (
                        var7 == null
                           ? ""
                           : S.d("Jnexnn/f", -2012333049)
                              + var7
                              + S.d("ljmTutbcAiqvcp8wc7+21ku5n+lyiA==", -1719622447)
                              + (this.sprintBefore ? S.d("Aqb53UWy", -1980385023) : S.d("l0h4cx5Jke39um80", -2134984419))
                              + S.d("I2HnY0035TdvYd/TdbmT1BR1oQxYDfuKXVaacFJSpj5LbQ==", -31485853)
                     )
               );
            }

            this.sprintBefore = ServerSprint.sprinting(var2.h);
         }
      }
   }

   @Override
   protected boolean onAttackClick(ave var1) {
      if (!this.decided) {
         boolean var2 = this.decideClick(var1);
         if (CombatTrace.on()) {
            this.traceClick(var1, var2);
         }

         return var2;
      } else {
         return this.cancelThisTick && this.hold(var1);
      }
   }

   private boolean decideClick(ave var1) {
      bew var2 = var1.h;
      if (this.requireSprint.getBoolean() && !var2.aw()) {
         return this.allow();
      }

      if (this.requireWeapon.getBoolean() && !holdingWeapon(var2)) {
         return this.allow();
      }

      if (this.damaged.getBoolean() && !hitByPlayer(var2)) {
         return this.allow();
      }

      auh var3 = var1.s;
      boolean var4 = true;
      if (var3 != null) {
         if (var3.a == auh.a.b) {
            return this.allow();
         }

         if (var3.a == auh.a.a && this.chance(this.cancelRateAir.getInt(0))) {
            return this.alwaysHold(var1);
         }

         if (var3.a == auh.a.c) {
            var4 = var3.d == null;
         }
      }

      if (this.rhythmMode()) {
         return this.adaptive(var1, var3, S.d("V+u2TduwhB+gEGEo9/Rb6QtB", -60597501).equals(this.mode.getString()));
      }

      int var5 = this.roundedCount(this.pauseDuration.getInt(400) / 50.0);
      boolean var6 = var2.C;
      boolean var7 = (!var6 || var2.w > 0.0) && target(var1) != null;
      if (S.d("AjD638TalBW1BQ==", -1269450461).equals(this.mode.getString())) {
         if (var7) {
            return this.allow();
         }

         if (this.sinceHit < 15) {
            this.openingClicks = 0;
         } else if (!var4) {
            this.openingClicks++;
            if (this.openingClicks <= this.roundedCount(this.waitForDamage.getDouble(0.0))) {
               return this.alwaysHold(var1);
            }
         }

         if (this.unhurtTicks <= 9) {
            var5 += this.roundedCount(this.tradesDelay.getInt(50) / 50.0);
         }

         if (this.newHurt) {
            this.newHurt = false;
            return this.allow();
         }
      } else {
         boolean var8 = this.sinceHit < 2 || this.sinceHit > 8 || this.useServerTime.getBoolean();
         boolean var9 = false;
         if (!var6) {
            var9 = var2.O > 0.0F;
            if (var9 && var8) {
               return this.allow();
            }
         }

         if (var7 && (!var8 || this.critsAllowReduce.getBoolean())) {
            return this.allow();
         }

         cj var10 = new cj(ns.c(var2.s), ns.c(var2.t), ns.c(var2.u));
         if (afh.a(var1.f.p(var10).c()) != 0) {
            return this.allow();
         }

         if (!var6 && !var9 && (!this.requireDamage.getBoolean() || var2.au != 0 && !Knockback.hurtByEnvironment(var2))) {
            return this.alwaysHold(var1);
         }
      }

      if (var5 <= this.sinceHit + 1) {
         return this.allow();
      }

      this.cancelThisTick = this.chance(this.cancelRate.getInt(100));
      this.decided = true;
      return this.cancelThisTick && this.hold(var1);
   }

   private boolean rhythmMode() {
      String var1 = this.mode.getString();
      return S.d("b4ua3eEHgXDFndHiLPrReg==", 429738470).equals(var1) || S.d("DaotDQV3qh7biaqAre78OdHS", 1961330391).equals(var1);
   }

   private boolean adaptive(ave var1, auh var2, boolean var3) {
      bew var4 = var1.h;
      if (var2 != null && var2.a == auh.a.c && var2.d instanceof wn) {
         wn var5 = (wn)var2.d;
         double var6 = hitboxDistance(var4, var5);
         double var8 = var6 + radialSpeed(var4, var5) * 50.0;
         Recovered_11.Decision var10 = this.rhythm
            .decide(
               var5.F(),
               this.clientTick,
               var6,
               var8,
               critical(var4),
               this.critsThrough.getBoolean(),
               this.knockedBack,
               var3 ? 10 : this.holdTicks(),
               var3 ? this.selectTicks() : 10,
               true,
               0
            );
         Recovered_1f.Decision var11 = null;
         if (var3 && !var10.hold && var10.ticksLeft <= 0) {
            var11 = this.midTrade.decide(var5.F(), this.clientTick, var6, var8, this.knockedBack, this.selectTicks(), var1.h.C);
         }

         this.lastRhythm = var10;
         this.lastMid = var11;
         this.lastDecisionTick = this.clientTick;
         if (var10.hold || var11 != null && var11.hold) {
            this.cancelThisTick = true;
            this.decided = true;
            return this.hold(var1);
         } else {
            return this.allow();
         }
      } else {
         return this.allow();
      }
   }

   private void noteIncoming(ave var1, boolean var2, boolean var3) {
      bew var4 = var1.h;
      double var5 = Knockback.lastPushX();
      double var7 = Knockback.lastPushZ();
      double var9 = Math.sqrt(var5 * var5 + var7 * var7);
      ArrayList var11 = new ArrayList();
      wn var12 = null;
      double var13 = -2.0;
      double var15 = -2.0;

      for (wn var18 : var1.f.j) {
         if (var18 != var4 && !var18.I && !Bots.isBot(var1, var18) && !Teams.isTeammate(var1, var18) && !(var4.h(var18) > 36.0)) {
            var11.add(var18.F());
            double var19 = var4.s - var18.s;
            double var21 = var4.u - var18.u;
            double var23 = Math.sqrt(var19 * var19 + var21 * var21);
            double var25 = var2 && var9 > 0.001 && var23 > 0.001 ? (var5 * var19 + var7 * var21) / (var9 * var23) : -2.0;
            if (var25 > var13) {
               var15 = var13;
               var13 = var25;
               var12 = var18;
            } else if (var25 > var15) {
               var15 = var25;
            }
         }
      }

      int[] var27 = new int[var11.size()];

      for (int var28 = 0; var28 < var27.length; var28++) {
         var27[var28] = (Integer)var11.get(var28);
      }

      boolean var29 = var12 != null && var13 >= 0.7 && var15 < 0.7;
      this.midTrade.incoming(var29 ? var12.F() : -1, this.clientTick, var27);
      if (var3) {
         this.trace(
            S.d("tfs9TizJ2UU+74Tqbm4Ac6Pr", 112823316)
               + (
                  var29
                     ? S.d("SnDxLLGp0A2CeA==", -725939823)
                        + var12.e_()
                        + S.d("SJI2Gg==", -858982536)
                        + var12.F()
                        + S.d("27e/bWzVkYQS8nVb", -244843106)
                        + CombatTrace.f2(var13)
                        + S.d("gv4=", 773858071)
                     : S.d("n2piuQxhn6nnOMHO/iOmfA==", -516061047)
                        + (
                           var2
                              ? S.d("8HWJL9hB/eUpB6H4jkqntDTK", -1588570466)
                                 + CombatTrace.f2(var13)
                                 + S.d("tMr/yoxJkxOIoMCogDU=", 1778058010)
                                 + CombatTrace.f2(var15)
                              : S.d("qhoD8pXNxngHCmTQCrE=", 813269656)
                        )
                        + S.d("PHNsMA==", 64650269)
                        + var27.length
                        + S.d("CDWSeTha0yj/NzJxjft1CMwvvzpkn090/VZhp7YDvzUChidP", -649403650)
               )
         );
      }
   }

   private static boolean someoneElseNear(ave var0, wn var1) {
      for (wn var3 : var0.f.j) {
         if (var3 != var0.h && var3 != var1 && !var3.I && !Bots.isBot(var0, var3) && var1.h(var3) < 20.25) {
            return true;
         }
      }

      return false;
   }

   private static boolean critical(bew var0) {
      return var0.O > 0.0F && !var0.C && !var0.k_() && !var0.V() && !var0.a(pe.q) && var0.m == null;
   }

   private static double hitboxDistance(bew var0, pk var1) {
      aui var2 = var0.e(1.0F);
      double var3 = var1.ao();
      aug var5 = var1.aR().b(var3, var3, var3);
      double var6 = Math.max(var5.a, Math.min(var2.a, var5.d));
      double var8 = Math.max(var5.b, Math.min(var2.b, var5.e));
      double var10 = Math.max(var5.c, Math.min(var2.c, var5.f));
      return var2.f(new aui(var6, var8, var10));
   }

   private boolean traceTick(ave var1) {
      boolean var2 = this.shadowTrace.getBoolean();
      if (var2 && !CombatTrace.on() && !this.traceFailed) {
         String var3 = S.d(
               "rgOomwzQyAvGQCU+W8PkNVrzwbrhE/4HMz59MFZuyz/6f2YD6covGFi+THeILdoSN2lSnxOfmx/v+bJhkehlpKcVX1rZNnBj5YtUFtH5WGoKB2KkY6Dn1p68y6M=", 1085834812
            )
            + this.mode.getString()
            + S.d("Ag2iQs57OyG6vGvlHt0=", -505186503)
            + this.pauseDuration.getInt(400)
            + S.d("VtwTtIZxZd67dPaRz+ToV0dSDUA=", 1015927606)
            + this.tradesDelay.getInt(50)
            + S.d("UVTAxBFPilOjXXIMPsew/z6l12M=", 249251286)
            + this.maxSelectDelay.getInt(100)
            + S.d("LvoFp1vUIWkhKp25gJWXZY5q1p5uIw4H4ikBukV7", -304338647)
            + this.tradeWindow.getInt(2000)
            + S.d("sxIeLFBJLiY+kb7qz+HV6A==", -1669251203)
            + this.maxHoldDuration.getInt(500)
            + S.d("pCayVBeq/YZjSGdRDEBAPbzwsIqiVUD+ITW1GH/iOCk=", -1932528934)
            + bit(this.critsThrough.getBoolean())
            + S.d("17GU9VftsZmU5DSk0RtmXjnb", -238627865)
            + bit(this.damaged.getBoolean())
            + S.d("jIIEFEY7vdQJyKL5", -1981605350)
            + ping(var1)
            + S.d(
               "si7r31y4JvGI3xAYYwWG0CkD7EEnvryBlnX3myDX2Uio681fy1cvC2wrRe+PVgJlgLH2l2pDrsBf3UoCE8gO1+DqlMlo/0frk8RrweEs7GqLs4V9l3rH3Z7KnJevqSb2aMGGv2eIE1A4jHpJmNK/AQGWwdbhb3spf1lxHmP0FPoPULmTPDOaRtxCuZ6/sMehem2fdfwPQbHL7GjvN5yIfJej9PsAuS6k3+u3loZjA9AwTOzRGzfxhhZc0Z1ICIcMXZHa9U8acDkGSsaghscMsTzwRJ96WIcvSv0E/xmFHNzdyvO/L7TQ6CNq+0iD0jmiZrgEEYZo1sdUquxkE8JhdaqlD2mtm2JBd5My21jth0dh6T7do36WyEVQ3fl284TfQK4Mfz6ey5kB2WvWNa7Wy4wzK4tFEvPRyTP6JrTkzBJxziiWE1e1YrSwqPigTo8/a3eKesqoA5fnAvltGmMWnG0adaWSaJxu7HlBL2TGt5cbwSoFHaBY2fZIdr2wmnPcfb5wMxcHsc2e3V472MLk+CjVI4y6kq1/OhI0w+c5wiXYQf/wwRXXSCn8sDFuB8gs1aWEbGuQrByMqPrW8xzrJEyey8hIXzH4IeereQLR1OpCRhIapR1GaBY9agPp2QUIaeZuZs6BQfsG5/VHinUQsltQFhBfSK1xBR1w2qdelcLKGNbKTL0AiR86O4tQon0Ydg2rw0wEQJ3IM/xuX2G2IgCUp8ftRXYr8A2NiTYywuKDIzSfgPbto8KH",
               -1975665437
            );
         if (CombatTrace.start(var1.v, var3)) {
            Conditions.message(
               S.d("8aByY1nN6ZJlNUmsDzHjB10EIZs=", 1842123697),
               S.d("ei2zflSkIS+nRmmndtjGxSzWuBdwim9tI3zEzvkKl1Mjfw==", -1786087760) + CombatTrace.file().getAbsolutePath()
            );
         } else {
            this.traceFailed = true;
            Conditions.message(
               S.d("doik8A4jbPxeXbXRz1raI5TphzM=", 1345590915),
               S.d("wzEVN2AqvbOXSjK76vCnQ+vLP1I5KrI3g8M+PeK7bGnY6/8/yYjAWLjc5W79OC52sOe0AW0Gp4tj1ZET5nfJUilNBRSMezWWPgybW5K1aZpQ4P3epqOvbMLd", 1448550966)
            );
         }
      } else if (!var2 && CombatTrace.on()) {
         this.traceSummary();
         CombatTrace.stop();
         Conditions.message(S.d("LS9ZLIJbMbjVQuKjOQmPnxRJQVs=", 1961587653), S.d("h2DuBxv0N9bmzyI85q+ncuOJVzOLbtf3bi2bx2hxePoBMA==", 670332127));
      }

      if (!var2) {
         this.traceFailed = false;
      }

      if (!CombatTrace.on()) {
         return false;
      }

      if (this.clientTick % 20 == 0) {
         CombatTrace.flush();
      }

      if (this.clientTick % 200 == 0) {
         this.trace(S.d("SwAdDjkCVa8RlA==", -341705609) + ping(var1) + S.d("632GBg==", -809061597));
      }

      if (this.clientTick % 1200 == 0) {
         this.traceSummary();
      }

      return true;
   }

   private double expectedNextClick(int var1) {
      int var2 = Math.min(this.clickCount, this.clickTicks.length);
      if (var2 < 3) {
         return var1 + 1.0;
      }

      int[] var3 = new int[var2];

      for (int var4 = 0; var4 < var2; var4++) {
         var3[var4] = this.clickTicks[(this.clickCount - var2 + var4) % this.clickTicks.length];
      }

      double var12 = 0.0;
      int var6 = 0;

      for (int var7 = 1; var7 < var2; var7++) {
         int var8 = 0;
         boolean var9 = true;

         for (int var10 = var7; var10 < var2 && var8 < var1; var10++) {
            int var11 = var3[var10] - var3[var10 - 1];
            var9 &= var11 <= 20;
            var8 += var11;
         }

         if (var9 && var8 >= var1) {
            var12 += var8;
            var6++;
         }
      }

      return var6 == 0 ? var1 + 1.0 : var12 / var6;
   }

   private void traceSummary() {
      this.trace(S.d("SGP1QcGXRYlr5EsrpyJCDt1sVvR5Mj2TeeknZJ+cG4Bc5gzKUHzy4F8ZegRhKIDblTdDCg==", -1534336888) + this.midTrade.takeStats());
   }

   private void trace(String var1) {
      CombatTrace.event(var1);
   }

   private void traceClick(ave var1, boolean var2) {
      auh var3 = var1.s;
      if (var3 != null && var3.a == auh.a.c && var3.d instanceof wn) {
         if (!this.clickedThisTick) {
            this.clickedThisTick = true;
            this.clickTicks[this.clickCount % this.clickTicks.length] = this.clientTick;
            this.clickCount++;
         }

         bew var4 = var1.h;
         wn var5 = (wn)var3.d;
         int var6 = var5.F();
         double var7 = hitboxDistance(var4, var5);
         double var9 = var7 + radialSpeed(var4, var5) * 50.0;
         boolean var11 = this.lastDecisionTick == this.clientTick && this.lastRhythm != null;
         String var12 = this.mode.getString();
         Recovered_11.Decision var13 = var11 && S.d("iTwoajZtjpW6emE2Cb2T6g==", -2102538748).equals(var12)
            ? this.lastRhythm
            : this.rhythm
               .decide(var6, this.clientTick, var7, var9, critical(var4), this.critsThrough.getBoolean(), this.knockedBack, this.holdTicks(), 10, true, 0);
         Recovered_11.Decision var14;
         Recovered_1f.Decision var15;
         if (var11 && S.d("cWQ/c2WP8ZGwD3kRVMv9PEPz", 2017168970).equals(var12)) {
            var14 = this.lastRhythm;
            var15 = this.lastMid;
         } else {
            var14 = this.rhythm
               .decide(var6, this.clientTick, var7, var9, critical(var4), this.critsThrough.getBoolean(), this.knockedBack, 10, this.selectTicks(), true, 0);
            var15 = !var14.hold && var14.ticksLeft <= 0
               ? this.midTrade.decide(var6, this.clientTick, var7, var9, this.knockedBack, this.selectTicks(), var1.h.C)
               : null;
         }

         String var16 = (var13.hold ? S.d("P6z5eh3VZRs=", -341022453) : S.d("0iLQNVLKmnY4fA==", -178234085))
            + S.d("8wUyUA==", 1028726151)
            + var13.reason
            + S.d("78c=", -1746842505);
         String var17 = var15 == null
            ? ""
            : S.d("otObAcSPJxaGTqm8it+ISlpw", -1055944422)
               + this.midTrade
                  .shadowScore(
                     var6, this.clientTick, var7, var9, sprintRecovery(var1, var4), this.expectedNextClick(1), this.expectedNextClick(2), this.selectTicks()
                  )
                  .text;
         String var18 = (!var14.hold && (var15 == null || !var15.hold) ? S.d("CdB6YYdL+tVMMA==", -854050596) : S.d("n+7jidA50Wc=", -1477973811))
            + S.d("/G6/IQ==", -616265276)
            + (
               var15 != null
                  ? S.d("GCQxenTvqGpZSbS6oDG+lzpDdmmra/du9MQ=", 851621784)
                     + var15.state
                     + S.d("oPAowA==", 693545441)
                     + var15.reason
                     + (var15.candidates.isEmpty() ? "" : S.d("zBH9mg==", 1778973940) + var15.candidates + S.d("5C8=", -1786700381))
                  : var14.reason
            )
            + S.d("gyg=", 1246393471);
         String var19 = this.shadowPause(var4);
         this.trace(
            S.d("qSDCNPPhNtQroCtZ", 337117331)
               + var5.e_()
               + S.d("NwJPSA==", 589102838)
               + var6
               + S.d("LZ5Xik92", 397760731)
               + CombatTrace.f2(var7)
               + S.d("3L6Oy6aMuD8=", -594809524)
               + CombatTrace.f2(var9)
               + S.d("9usC6kFf0KG+e9l8Jdo=", -1641003427)
               + this.rhythm.sinceCounted(var6, this.clientTick)
               + S.d("rlH6lTw8IUuc1iun", -93907922)
               + bit(this.rhythm.confirmed(var6))
               + S.d("+z8xo4+PfNucg1vy4J3EzvhY", 1376919655)
               + var4.au
               + S.d("LBPvPb4Wtio=", 402726938)
               + bit(this.knockedBack)
               + S.d("+05aERHdZWBt2utwRb20Tg==", -1352352394)
               + bit(var4.C)
               + S.d("lqfdxEEPKwDt5+vSg6DqCA==", 2062869829)
               + bit(var4.aw())
               + S.d("BijjrZigmd0KdtvC", 454513310)
               + bit(critical(var4))
               + S.d("6Jot1CVm47NirHu5K7/iJWcoeNJAWw==", -1853994005)
               + var5.au
               + S.d("RW+zy1TzN2Ukwecj47E=", -1300990822)
               + this.midTrade.state(var6)
               + S.d("f0Kst8R5efknZdemJE+qvmisdNrTSLlg", -614858573)
               + var16
               + S.d("GXu/6y20ZLPNIuZ7Y0S0qfD+aBCSDSgpcUc=", 1917770387)
               + var18
               + var17
               + S.d("jfGNCzWfseScc7z9B/Jpr3uN", 1500842569)
               + var19
               + S.d("1ICYGFPpkevvv2f02qec6A==", -669703408)
               + this.mode.getString()
               + S.d("RTY=", -55238544)
               + (var2 ? S.d("O78oVTuLWcE=", 739972542) : S.d("8oMo0hdWiXCXSg==", 2102849037))
         );
      }
   }

   private String shadowPause(bew var1) {
      if (var1.C && !(var1.w > 0.0)) {
         int var2 = (int)Math.round(this.pauseDuration.getInt(400) / 50.0);
         if (this.unhurtTicks <= 9) {
            var2 += (int)Math.round(this.tradesDelay.getInt(50) / 50.0);
         }

         return var2 <= this.sinceHit + 1
            ? S.d("/bwGSpl2F8LcPSB9EToArW1QPXwlZ9LokiLhycO8I4o=", -170420495) + this.sinceHit + S.d("M9s=", -1504481317)
            : S.d("DFuyqBO0QRggPLp0l7dhs8HWhFDy2bTA/nlJovTP", 277003134) + this.sinceHit + S.d("0uZAMLzo", -316350587) + (var2 - 1) + S.d("lq8=", 406984530);
      } else {
         return S.d("o3BelbYCa89uCanbEeGkan0+ZCKo2i3/CmuB9ZhgdxE/gFrS", 202588393);
      }
   }

   private static String bit(boolean var0) {
      return var0 ? S.d("kw0=", -1414244078) : S.d("4bA=", -1153135203);
   }

   private static int ping(ave var0) {
      try {
         bdc var1 = var0.u() == null ? null : var0.u().a(var0.h.aK());
         return var1 == null ? -1 : var1.c();
      } catch (RuntimeException var2) {
         return -1;
      }
   }

   private static int sprintRecovery(ave var0, bew var1) {
      if (ServerSprint.sprinting(var1)) {
         return 0;
      }

      int var2 = x.ticksUntilSprintBack();
      if (var2 >= 0) {
         return var2 + 1;
      }

      if (GameAccess.serverSprinting(var1)) {
         return -1;
      }

      boolean var3 = var1.aw() || var0.t.Y.d() && var0.t.ae.d() && ServerSprint.canStart(var1);
      return var3 ? 1 : -1;
   }

   private int holdTicks() {
      return (int)Math.round(this.maxHoldDuration.getInt(500) / 50.0);
   }

   private int selectTicks() {
      return (int)Math.round(this.maxSelectDelay.getInt(100) / 50.0);
   }

   private static boolean hitByPlayer(bew var0) {
      return var0.au > 0 && !Knockback.hurtByEnvironment(var0);
   }

   private static double radialSpeed(bew var0, pk var1) {
      double var2 = var1.s - var0.s;
      double var4 = var1.u - var0.u;
      double var6 = Math.sqrt(var2 * var2 + var4 * var4);
      if (var6 < 1.0E-4) {
         return 0.0;
      }

      double var8 = var1.s - var1.P - (var0.s - var0.P);
      double var10 = var1.u - var1.R - (var0.u - var0.R);
      return (var8 * var2 + var10 * var4) / var6 / 50.0;
   }

   private boolean allow() {
      this.cancelThisTick = false;
      this.decided = true;
      return false;
   }

   private boolean alwaysHold(ave var1) {
      this.cancelThisTick = true;
      this.decided = true;
      return this.hold(var1);
   }

   private boolean hold(ave var1) {
      bew var2 = var1.h;
      if (this.fakeSwing.getBoolean() && var2 != null && !var2.bS() && (!var2.ar || var2.as >= 3 || var2.as < 0)) {
         var2.as = -1;
         var2.ar = true;
      }

      return true;
   }

   private static double tickValue(Configuration var0, String var1, String var2, double var3) {
      ConfigCategory var5 = var0.getCategory(var1);
      Property var6 = var5.get(var2);
      if (var6 == null) {
         return -1.0;
      } else {
         double var7 = var6.getDouble(-1.0);
         if (!(var7 < 0.0) && !(var7 > var3)) {
            var5.remove(var2);
            return var7;
         } else {
            return -1.0;
         }
      }
   }

   private int roundedCount(double var1) {
      int var3 = (int)var1;
      return var3 + (this.random.nextDouble() < var1 - var3 ? 1 : 0);
   }

   private boolean chance(int var1) {
      return var1 > 0 && this.random.nextInt(100) < var1;
   }

   private static wn target(ave var0) {
      wn var1 = null;
      double var2 = 36.0;

      for (wn var5 : var0.f.j) {
         if (var5 != var0.h && !var5.I && !(var5.bn() <= 0.0F) && !Bots.isBot(var0, var5) && !Teams.isTeammate(var0, var5)) {
            double var6 = var0.h.h(var5);
            if (var6 <= var2) {
               var2 = var6;
               var1 = var5;
            }
         }
      }

      return var1;
   }

   private static boolean holdingWeapon(bew var0) {
      zx var1 = var0.bA();
      return Weapons.isWeapon(var1);
   }

   @Override
   protected void onDisable() {
      if (CombatTrace.on()) {
         this.traceSummary();
      }

      CombatTrace.stop();
      this.rhythm.reset();
      this.midTrade.reset();
      this.knockedBack = false;
      this.knockbackTicksLeft = 0;
      this.seenPushes = Knockback.hitPushes();
      this.decided = false;
      this.sinceHit = 1001;
      this.targetId = Integer.MIN_VALUE;
      this.openingClicks = 0;
      this.newHurt = false;
   }
}
