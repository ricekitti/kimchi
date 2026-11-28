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
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_24654288;
import net.minecraft.unmapped.C_26934808;
import net.minecraft.unmapped.C_32594356;
import net.minecraft.unmapped.C_39385348;
import net.minecraft.unmapped.C_40996800;
import net.minecraft.unmapped.C_42232651;
import net.minecraft.unmapped.C_45510667;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_64041439;
import net.minecraft.unmapped.C_81592558;
import net.minecraft.unmapped.C_82690114;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_94584382;
import net.minecraft.unmapped.C_94816707;
import net.minecraft.unmapped.C_97147141;
import net.minecraft.unmapped.C_24654288.C_25850426;
import net.minecraft.unmapped.C_39385348.C_47412649;
import net.minecraft.unmapped.C_94816707.C_11587539;

public final class Recovered_1m extends Mod {
   public static final String PAUSE = S.d("u3qkqBaCHtKB9w==", 2079972556);
   public static final String ADAPTIVE = S.d("0NmButl6+hlHTdqx0ygwvw==", -1913455907);
   public static final String MID_TRADE = S.d("oGMWA/mGStP2/OGCAvV0CP3m", 397076983);
   public static final String CRITICALS = S.d("/AOMs8l5mmgT2WED769Ofwrd", 1383040049);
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
   private final Recovered_1d midTrade = new Recovered_1d();
   private Recovered_11.Decision lastRhythm;
   private Recovered_1d.Decision lastMid;
   private boolean sprintBefore;
   private int lastDecisionTick = -1;
   private int clientTick;
   private C_64041439 rhythmWorld;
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

   public Recovered_1m(Configuration var1) {
      super(
         var1,
         S.d("rPGQ3q1Xf/irbFpLZj9VZzUzv3Q=", -166730968),
         S.d("vSaiMCxnztZZ5s1s", -338663407),
         S.d(
            "N9Sf9AKwAv+Jl8rSAt+pFDO4YbC8xAYJ38ML3s4m/XF0hxB24giiXwOt9XaN9YiWHJ5CU1T/lXSSfEC2RrX/2hhsF0IOzBcaLz6d7Ivriv8fnmlnt6aSJstl+mDURKRa1I1U990r7y6d1iGFvK4=",
            -1941447464
         )
      );

      for (String var5 : new String[]{
         S.d("mZu7umoe1kU+uA==", 1325498264),
         S.d("kb/ixdJoahNOjzyWoeKPKgcRKYqcQfvS3PBoEy9alzO/fiC5", 2140605616),
         S.d("y8dRVrOfJhMnZwv/ttM1QQEUGhoT94Xm", 1662230329),
         S.d("wOpl01JSjMK2DULW9EopS1SgqnWz4w+k", 2020330665)
      }) {
         var1.getCategory(this.cat).remove(var5);
      }

      double var8 = tickValue(var1, this.cat, S.d("qjHXhh7MDIZ7HclImjceQHSfEBS9/OAaAL/dGg==", 828951663), 10.0);
      double var9 = tickValue(var1, this.cat, S.d("HyLbFQNl/p4Z8m4+V/5b+yMXiF9pNPp5", 62681595), 5.0);
      Property var6 = var1.getCategory(this.cat).get(S.d("nSdo7nh2Ta8=", -1680211328));
      if (var6 != null && S.d("DdxVNivd0Gc63MJh", -363509632).equals(var6.getString())) {
         var6.set(S.d("/rOqVrkUyKyiwA==", -1968276039));
      }

      this.mode = this.mode(
         S.d("rQxkd/rZgTY=", 544386266),
         S.d("pXsyA6g+odk=", -1831474397),
         S.d("bliAyKhYjRm99w==", -1868094437),
         new String[]{
            S.d("hrd50kFm3oNy0w==", 1306462166),
            S.d("6rMsKpm8i5tsWaC1w/3qUw==", 1723048186),
            S.d("3K8OxWUuoaInj16ba/gLt21u", 83120988),
            S.d("WCEcWbzzYy2suW5J6chGClEo", -2091124263)
         },
         S.d(
            "ud9Ird28P+dmd5sDFU8ssP8wyannT+DVUJNdB02MErmoifC8bSQ95PHytQHnzXhX7Qo/e+vYJy2cIAhMEz57ifkx3yxO3tj8SQNBF6/xsBJ5xa+VQ23obvwqySzFPslYgU8SC2N54Hqhg7P/TH0h2M2ypCnL35y6ZcpLfU+MPUAS9YbQ2z9pySDtB8H1UlmpAQQaf3oPZeL9Xw3i1kVPVXHnBZ4bUVHCK5bN83Jf3iy1uUZnf1zCgT+oo0B+kE3/U0W98i3TnpZ0miG52uJOatPqhrTf2MtvVePqa2ULeTy8/kUl0gTlGKXuE5kfqqMVaRvayV/PMVG4ftTvdAnKfUKxEOBFa7afS96rD/hO4BSQ3mAE11EHQw7VsJXuR+QolLLT0ogfCZMsR1RLYTn+L6X83MCshrVVK4gcAE/ny/nMnTVrkOeenxQ1sMJVPb9oTmT+OSSYo9/u77honoPKknNpB6VvKzF6KntX3j0nv8KlF5mAEWCNodUSXlCQQ/Y8ALN+zfwyBES0DriVa8lOIRPFnDnhg9RkoACrPOhfjN1F3h8UDNWWEup6Cte3O3zJHi9avXjQFCyRJSM1qtrxUnRt8zCierRnKOvnmBh6SskrPZyUO5e+N4olnCMv4hnc+z1icj37PYYhCz5Qp+RBo4d+jGpayHpVwDutaFpLpa9DOY4VRyyguiZhCyqlII6R23d/EBufh0SnwxGX2c+8tqb7WU+2xGm+xWunyOv0K0MW9CXLzzEVbrODH4voZv0/VopL5/BZ//6sEC+8jBRXVa8FrXlKMpS+95EAcm+26fQZFabg2zFFe3J/xP2LK70b+1ETIQhHWS2Fg9aLUopHZrZMdlS91jzNi3pRpFj9ojL24e0gVR4aXPj2lbxGPHEoYd2KyRkrEEQDKdftbcbSNdJeSB7sulEicNv3p+0GpNXFcLUaZXLHOcxW0zwGMk01aY2eddK4gvhk9zAxRzdD1td7dYyUFaovOqpNWMd5l3EAv8prEzFEzg==",
            494201535
         )
      );
      this.pauseDuration = this.num(
         S.d("X4uTbwEP5Ag=", -1384925133),
         S.d("ezmvTKmfTtemHlQ6zOqyU22ZlNkbynAXl00WSQ==", -1097794002),
         400,
         0,
         500,
         S.d("1qcS6ipv", 2036674852),
         S.d(
            "rFlaMrhyp7WyCxdfv8YH+D89cocwCAwpfRJRSQIgUXwxMjdEYsr5OXg+aWTidphxFU0C5eg37mW0v3aTY6YkwCfd3o0r2yi7s60G+bvDfmzzQB+pPZnU2IF/BNI7IWJ8jLc=", -1966429843
         )
      );
      this.waitForDamage = this.dec(
         S.d("VUpAf2+RFNU=", 1100746786),
         S.d("BP8gv8J3/DcnQErWr0ZwJ/l6uxBES4xkSTFe6J13", 710858594),
         0.0,
         0.0,
         5.0,
         S.d("CW8uEOTkG8wgj8Lim+I=", 1670346795),
         S.d(
            "BcYDhAuqEq6reoQyMlHcBZUkoKzDPJwb++AH5Mlh2O1IlpcIN49OV7Kih4FmssGa/KO/c8HIRqzLA7YVEqLfTxTCBLRN/HLa1x60nyJBn6HfUvpdjq3AABgnp0ck12Mu2BCdJg==",
            -1733667973
         )
      );
      this.tradesDelay = this.num(
         S.d("1C1DC0rTqMo=", -1912509196),
         S.d("vqmwPlOz5YfaYWlOb9d2j23A6kMOlgDY", 1730662348),
         50,
         0,
         250,
         S.d("LkBMWIaP", 365470932),
         S.d(
            "lfP0VTFq4xTKTWytb4DnPPaJ9lrjQJ1I/j1uC3jqa34pvt6S1mbsfVjDmcFS7VQLHOvi4ItisWgbT7ZF5zvLt0bHHfyh3CW3AIHlS4n4gKwBktksKU+RQzXShmTYRAQ+5Q+YMa1Ubbc=",
            -1894152950
         )
      );
      if (var8 >= 0.0) {
         this.pauseDuration.set((int)Math.round(var8 * 50.0));
      }

      if (var9 >= 0.0) {
         this.tradesDelay.set((int)Math.round(var9 * 50.0));
      }

      this.useServerTime = this.bool(
         S.d("H0IH2kZ8QBU=", 794232196),
         S.d("+JxE/zXJT0ePKbw0bOIX08f/+kEOa/VEFewA092v", 1677179346),
         false,
         S.d("hGCoPb0EWkNJBveGwC7LnLT1SuG1MQC0BFXRs+ZwXvEivv+A3SD58IES5wt9ZuRzJzV7P9IKxrcsfEkM7Qu0BY8xx/1fU1rl6wdSdtlIUn0yBsiCK4cvXe81", -1993461519)
      );
      this.fakeSwing = this.bool(
         S.d("kvjQH5MEhqs=", -1224015644),
         S.d("qyCyfmMhEzyGOP5JCaZr1cdhYq4=", -1065780056),
         true,
         S.d("hMkMZwPd6wf1hUfTbwi6whMZk68liU1PG88WfqQns8DKcysN+BLpYLy5ZRcb3prG2CnB2ms/cC1mb5HEqHGwdUaB", -377886162)
      );
      this.critsAllowReduce = this.bool(
         S.d("MXxL0bRVY58=", 604685745),
         S.d("cgSYRVRPODy7DQn++1arVu0HqKD2Vo2K3r2zwOBv/AChGrhi1T5c7q74J7Q=", -208844573),
         false,
         S.d("crZNJi51R50RNaMlmjXMbvxLkQeEO699Ulp8KRoNlyhnoS1iVEoipK8i7oJjFg==", 610245576)
      );
      this.requireDamage = this.bool(
         S.d("tJSvJWm2b38=", -1249271566),
         S.d("5bocCuZbFpfnLiRcJXLN4JIrhpc93XFbW2mySw==", 2086439512),
         false,
         S.d("EBugn4anBkbsaEJy6F7qi36Y8rqCpiujNv96dfMwZoIfqr3Qx52+D2SYQAzqQNhPL6w1hy11WCnb2gnXQbbeJ9ra4Xw7wi9ZCFXNjvSVndegnw==", -442509165)
      );
      this.cancelRate = this.num(
         S.d("YfLqRBh9d/ZshMF5to1prFgbFSch+g==", -1581014353),
         S.d("mHRz4nSvrel2EsYKsYy/hpflP9KdqQ==", -814645556),
         100,
         0,
         100,
         S.d("uaM=", 1290086962),
         S.d("Z08F2OVejwWJgSIjEsC9zWnh/lW3Q0EjptvyEV1zdv5Q5VMi6FpROaiy/RX9XIFu+ZyDCbV+gsCGL9Z9X1g=", -1102125546)
      );
      this.cancelRateAir = this.num(
         S.d("bg6V2NOM3ZI0SFGWu303e5iyejlxwg==", -764329819),
         S.d("Zx0P0s4maWoT1tN6bCC3dhvmTUCq7xTH8ZacHh2z", 1884719755),
         0,
         0,
         100,
         S.d("b7I=", 526370245),
         S.d("H7jGdbnbi73sxSsnO+oW9N/dXzJD2hR6FScS5bh7mD3FYpo/E4EdPKrPdTLmqUgKpoQyaPfg6e6m+gCELnGZfVocmITcbw+G", -1571828408)
      );
      this.requireSprint = this.bool(
         S.d("+Bxlh38SKrZQWtWMnmdxxhCZETg=", -1840149827),
         S.d("CSYDqzzZeu6gGuUsBK3ZcqX9Fuu9Rn/TUFDSnQ==", 2014284514),
         false,
         S.d("PJo/sH8AH24kE0f73CaFrNo3E7BVk5U2+u6TPk/sCC/NlRsvKEl4JKKi7Fs=", 1065894725)
      );
      this.requireWeapon = this.bool(
         S.d("SUgz3U8+ZUcDIDQdvR8m40mAKdQ=", 2035714338),
         S.d("Z/QBVqMGBBr2W9B5/2qwAH6TZ5g/s22pavBN9g==", -1307606166),
         false,
         S.d("xaHnYyjvyMqtjveqUTTBArjViSNLODDHv69EHS10ZD/erHOA3FSepqnV9Jr6h7pzZwTixHHhWRo9vnubLFh74Dyh1qE1LmL2sMRgtw==", -1552828310)
      );
      this.damaged = this.bool(
         S.d("WapHTVQAJgpNSzOmqIbMl0iebyM=", 1432531532),
         S.d("qjyPa2wmUsYxew10zsw=", -1006706845),
         false,
         S.d("Cqun+mJJEQBOoctP+o/4CIWGtokvuDpkG4gObki96dldzRrvT2CvmptEHzE1hdFU0Xxq7w==", -70973608)
      );
      var1.getCategory(this.cat).remove(S.d("xug6J9v3l4YFAmV185VtWJ+A", 304614381));
      var1.getCategory(this.cat).remove(S.d("1tnIUpBDq+RTREfy1sE0ctF2CLc=", -253184310));
      var1.getCategory(this.cat).remove(S.d("dKAszc7TowWMfw==", 329917036));
      this.critsThrough = this.bool(
         S.d("HOzMiWu8J/s=", -288803975),
         S.d("a1sgRgCQon1LKyAcOb9b3XvFvmDpBSj4qV0=", 532327649),
         true,
         S.d(
            "xx9IDbLWMVXuTDqJ7/2U+T3UGVCvXkLB5UuRX6oMLuK4XiIXOAU402pDAtR1nLXNatc09DaRYQgihlXq9NyFYFm8lPNMCGqC4w091IC8Xl/M3XsU2Rj/9wpZPJr7T8nQ32HsWvl7cSnORyC6Xp5z6DZWtGmljdS4cOTm5iQiqhzsUXXKEWK9kwT2SbyZjfm9a32vJBBIznyFpTDKXoiPtShYsq0GrN2KT/BiDBmOCdGRqGmR11Xq5TESG6s=",
            -114413767
         )
      );
      this.maxSelectDelay = this.num(
         S.d("bkqHxm9z3Mc=", -1705202325),
         S.d("URPE5T4xd7vYV1T2xJIPl4DUpHy+QV+RNgxEZh9q++Y=", -1481205667),
         100,
         0,
         100,
         S.d("h006A4F6", -373275599),
         S.d(
            "Nsrb5V0Br75aztfWdH8sxIiNdj00kW9oFvkK6L0oCGpmqWmRjgQTHJDD5nEvgZgnArv4k/rSFb2WjS0tfNaPo/tAcga3lixyVkMOCcOaX+yx7qvwn9lxwMoVDTrn9oi/9qtvEG35ZzSond36Ha/XtNIwwJyyQi0x+hqLf142u6bw85xeqQHqG3yTIP6WRq0Nm+hvMvUTdowPyYu2+H/hWmBtH3BUw9J0zLQJX5xgSWrNVRNYwheo5FUmZtOQQQpOuYm7Re8brVjMhba6PK1DsId/1/hGZJeXOXRckysVvJ4e6tmLFal0leiA",
            1684900373
         )
      );
      this.tradeWindow = this.num(
         S.d("0KO93oWirFA=", -72057156),
         S.d("AmR/vfYz4nhjojzPDuHXn+RQQjKDWKrQ", 1951452870),
         2000,
         500,
         5000,
         S.d("fJ2W/7MA", -594856125),
         S.d(
            "9kjf65G7LOk3n8y9XktpSlqLmQBgHIid4BE0J+RjvtcwC553eKh9/N25m7HUd/CFMniqDiRYhK7NESiCBS68zdo+hgeAyT4VW4mB7DfLY5xe4LbtVLT+svhcO7OY/JaYYoJQtj9EvP0fXIxfxXwwJsSD2j47kH6Zf4CZXn3Y3rw=",
            -1602257269
         )
      );
      this.shownWhen(this.maxSelectDelay, this.whenMode(this.mode, S.d("Wdfc58CipNVgMd4RrDSEe+M0", -1245408117)));
      this.shownWhen(this.tradeWindow, this.whenMode(this.mode, S.d("wC/bnJBaUmz/EwWk4aO1uG0/", 760627579)));
      this.shadowTrace = this.bool(
         S.d("jgQBFDNxdfpORw==", 1413549878),
         S.d("uGyqSzCTrCqwChOV+PLgNPJ97R9zEIIR", 1531518064),
         false,
         S.d(
            "yaGDAbFQexAUnuiIn4Zqg1EKaxDEH7LejeXUSWpEjc0AqQua2Q7YttK1tJv6GcoNjhQr5OPu6FUd+MVaTKg4FL8+6cqBYslXNKdgHOLWqn7glgbFso/dzeJu9mACRSqg7tQnAkqP7AMP3pEP57z/MU2RRSWzyywJWFOtlLl8LBF8gibPuNomJJEV3UXfRpKQXZgzwWkHCdGRu/9keyvn8kPqAtqcGfYaUdTJVzm/5XfY1NwfTNYZDVWLCw7MtTzMBgw1HnC1qOrKQnUFx2PKd/iZnk0SJbmg28Dq3CRA+WkgG6LIZ40fZAOHisInDkWITK+Tm/WzHyEACBAuP6IL/uoVNp9EL2tjg5tZNkZyowAlEiQUUI/bUSWvDk/Ee3WkxyydSn+h",
            -1489571907
         )
      );
      this.shownWhen(this.pauseDuration, this.whenMode(this.mode, S.d("IsIlPT9n3zFHzg==", 1136935004), S.d("EmT5dolPA/xOhjL7btrqknsK", 1516933227)));
      this.shownWhen(this.waitForDamage, this.whenMode(this.mode, S.d("3An0zXq+y3oJUA==", -739874956)));
      this.shownWhen(this.tradesDelay, this.whenMode(this.mode, S.d("CZKoICXy99y2Pw==", 298934544)));
      this.shownWhen(this.useServerTime, this.whenMode(this.mode, S.d("0P0iO4XxxcxYAQ==", 2027991222), S.d("b9da/TxsEvHOJ+lvB8ut9Pod", 468665927)));
      this.shownWhen(this.cancelRate, this.whenMode(this.mode, S.d("OhSP/DhVQZGYKg==", -418975338), S.d("CR+N/AedSXwN8q12lQ/dGhI4", 194479232)));
      var1.getCategory(this.cat).remove(S.d("vmDyRQe58kRk4u8eqQwHDeoHHUQ=", 163442392));
      var1.getCategory(this.cat).remove(S.d("t17+sU7Zf7/SxTFUJMuLsRHBQCnAd608P8Dz2iHAZ/LC4fBe", 962037558));
      boolean var7 = var1.getCategory(this.cat).get(S.d("riZOuSwG6TJ2E5mvF9Xv7qs7m+qXHRBSeGk9pwcZ/mDtnQ==", -1235932966)) == null;
      this.maxHoldDuration = this.num(
         S.d("4IquvKjxVCc=", 1334218476),
         S.d("X8/UqCx6ApoiHDLhsSuBP9VVGkNWj2XE0wsctCk7YHdRXQ==", 354596070),
         500,
         0,
         500,
         S.d("Dxnip2bG", 660354290),
         S.d(
            "SydDNQP2d+6FoFulUFxUzPxG2QtOxzJIXXS1w0w/7W3e4GDm4vkri4Q31yEWifKplZ1GkOg5wvPwoOPzxiaVsIJVVEiFcoilZKXbRqG1qKq5QQauu+JgZoHCzC5v0RoP85cS6Pol1mc8P9TGGQbFVqzGCfgtOWbBKZXmlOQ+JdqMQjEM+XX6xDJRfofFD4JXc/UOqDOSo4rvadpTsoTA5cdefVHPktZqzx5q0UtWfM7xKP4muf63mgJ3Myt17v8GFZXZpOtY",
            588794938
         )
      );
      if (var7) {
         this.maxHoldDuration.set(this.pauseDuration.getInt(500));
      }

      this.shownWhen(this.maxHoldDuration, this.whenMode(this.mode, S.d("1iL4HWtPiEJEmDKhLXkV3A==", 1603129849)));
      this.shownWhen(this.critsThrough, this.whenMode(this.mode, S.d("MmpMevueqamTwZylWX3juA==", -1492575508), S.d("dJlPpcxrFbdX2LsV8r4WU5IH", -1736721148)));
      this.shownWhen(this.critsAllowReduce, this.whenMode(this.mode, S.d("l65ZBpUmnkEtKJecnOfK945g", -1832109095)));
      this.shownWhen(this.requireDamage, this.whenMode(this.mode, S.d("fORTFTkmuI/Jq6ajA3uE+IbK", -1506731466)));
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.phase == TickEvent.Phase.START) {
         this.decided = false;
         this.unhurtTicks = var2.f_28396371 != null && var2.f_28396371.f_51635995 == 0 ? this.unhurtTicks + 1 : 0;
         if (var2.f_28396371 != null && var2.f_26407825 != null) {
            this.clientTick++;
            CombatTrace.setTick(this.clientTick);
            this.sprintBefore = ServerSprint.sprinting(var2.f_28396371);
            if (this.rhythmWorld != var2.f_26407825) {
               this.rhythmWorld = var2.f_26407825;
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

               for (C_40996800 var6 : var2.f_26407825.f_51003174) {
                  if (var6 != var2.f_28396371) {
                     if (var6.f_42219270 || var6.m_09697920() <= 0.0F) {
                        this.midTrade.forget(var6.m_27036738());
                     } else if (var6.f_08273840 > 0 && var6.f_51635995 == var6.f_08273840) {
                        this.rhythm.flinched(var6.m_27036738(), this.clientTick);
                        boolean var7 = someoneElseNear(var2, var6);
                        this.midTrade.flinch(var6.m_27036738(), this.clientTick, var7);
                        int var8 = this.rhythm.sinceCounted(var6.m_27036738(), this.clientTick);
                        if (var3 && var8 >= 0) {
                           this.trace(
                              S.d("5xqYR1KvzzqdsDvlpSo=", -326826955)
                                 + var6.m_98997855()
                                 + S.d("JXz13g==", 1036000650)
                                 + var6.m_27036738()
                                 + S.d("9YgxVg==", 1214879870)
                                 + var8
                                 + S.d("eOHFcsQNr0LrllhIFheAWRjwdim9mndfhhuHCI4HXRzICnm8yB7piire9F7Mga4oqNA81zGX3v8mxw==", -579843199)
                                 + (
                                    var7
                                       ? S.d(
                                          "8m2WF+eg21XW6BsEYiLj3gBae6eHAyWkGAhWunkbq/1IXrfPrV+Efo8+sHbwnJBISOpAPaiaGcOxYAjauUFAiAS6Y8E8+YeiwYFxEWtGziDTyPzV4l5NKS3JNyZG7Ez8mfI=",
                                          -15495715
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
                     S.d("tySJFihPc6BGUIllWfQKCLH5KhPpF/k7pJjqbQ==", -44436933)
                        + CombatTrace.f2(Knockback.lastPushSideways())
                        + S.d("niGox2Uhwf0=", 1774970431)
                        + CombatTrace.f2(Knockback.lastPushUp())
                        + S.d("q6bbG//8NXrXiHhaZe8wtg==", 878829480)
                        + bit(var2.f_28396371.m_27780286())
                  );
               }
            } else if (!var2.f_28396371.f_47825615 && this.knockbackTicksLeft > 0) {
               this.knockbackTicksLeft--;
            } else {
               this.knockedBack = false;
               this.knockbackTicksLeft = 0;
            }

            boolean var15 = var2.f_28396371.f_08273840 > 0 && var2.f_28396371.f_51635995 == var2.f_28396371.f_08273840;
            if (var3 && var15) {
               this.trace(
                  S.d("4ieONxBmwixm8O/E2k3T8EkHd/dEno33", -1403366747)
                     + CombatTrace.f2(var2.f_28396371.m_09697920())
                     + S.d("kM/47zAUDwkKpg==", 896585128)
                     + bit(Knockback.hurtByEnvironment(var2.f_28396371))
               );
            }

            if (var4 && (var14 || var15 && hitByPlayer(var2.f_28396371))) {
               this.noteIncoming(var2, var14, var3);
            }

            if (var3) {
               String var16 = this.midTrade.takeTransitions();
               if (var16 != null) {
                  for (String var12 : var16.split(S.d("Qog=", -448092548))) {
                     this.trace(var12);
                  }
               }
            }

            C_40996800 var17 = target(var2);
            if (this.useServerTime.getBoolean()) {
               if (var17 != null && var17.f_51635995 == 10) {
                  this.sinceHit = 0;
                  this.newHurt = true;
               } else {
                  this.sinceHit++;
               }
            } else {
               int var18 = var17 == null ? Integer.MIN_VALUE : var17.m_27036738();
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
   protected boolean onSend(C_03562565<?> var1) {
      if (var1 instanceof C_94816707 && ((C_94816707)var1).m_62746061() == C_11587539.f_13181237) {
         this.attacked = true;
         if (this.rhythmMode() || CombatTrace.on()) {
            this.noteAttack((C_94816707)var1);
         }
      } else if (var1 instanceof C_39385348 && CombatTrace.on()) {
         C_47412649 var2 = ((C_39385348)var1).m_16305494();
         if (var2 == C_47412649.f_67198469 || var2 == C_47412649.f_88255035) {
            this.trace(S.d("t+EIaIo+5yo=", 597961554) + var2.name());
            C_57778754 var3 = Minecraft.m_20213497().f_28396371;
            this.sprintBefore = var3 != null && ServerSprint.sprinting(var3);
         }
      }

      return false;
   }

   private void noteAttack(C_94816707 var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (var2.f_26407825 != null && var2.f_28396371 != null) {
         C_42232651 var3 = var1.m_22189017(var2.f_26407825);
         if (var3 != null) {
            double var4 = hitboxDistance(var2.f_28396371, var3);
            boolean var6 = this.rhythm.attacked(var3.m_27036738(), this.clientTick, critical(var2.f_28396371));
            this.midTrade.attackSent(var3.m_27036738(), this.clientTick, var6);
            if (CombatTrace.on()) {
               String var7 = var6 ? this.midTrade.takeSprintShadow(var3.m_27036738(), this.clientTick) : null;
               this.trace(
                  S.d("BR0auzizn5U=", -394881018)
                     + var3.m_98997855()
                     + S.d("BobBdj2W", 1892246212)
                     + CombatTrace.f2(var4)
                     + S.d("TFhWarIciU3EmuALIcbx3g==", 1668652303)
                     + bit(var2.f_28396371.m_27780286())
                     + S.d("ALGcK2lXrk9iTw==", 1688440096)
                     + bit(this.sprintBefore)
                     + S.d("kgyxQObc0yh92Bbr", -764823416)
                     + bit(critical(var2.f_28396371))
                     + (var6 ? S.d("vx0ouhoCXns92uhQMEAob2IfY3aCFLTQxWocz9KDLhw6a2SgMioisL10oPmbdi2kDVHw+S56M2Y0fg==", -1914289498) : "")
                     + (
                        var7 == null
                           ? ""
                           : S.d("meWUWNWZ", 1127462081)
                              + var7
                              + S.d("Vw0TFL4DCcjpPX1I111Mhpptidu8Yg==", 1056041742)
                              + (this.sprintBefore ? S.d("3uohONPp", -1926144173) : S.d("3kc1rMokQbE8PIGa", 944779916))
                              + S.d("fV/4ZNddvfdB1XTg5mJi+q1tJcrku/HGnwXTGphgrc6gWA==", -24692993)
                     )
               );
            }

            this.sprintBefore = ServerSprint.sprinting(var2.f_28396371);
         }
      }
   }

   @Override
   protected boolean onAttackClick(Minecraft var1) {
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

   private boolean decideClick(Minecraft var1) {
      C_57778754 var2 = var1.f_28396371;
      if (this.requireSprint.getBoolean() && !var2.m_27780286()) {
         return this.allow();
      }

      if (this.requireWeapon.getBoolean() && !holdingWeapon(var2)) {
         return this.allow();
      }

      if (this.damaged.getBoolean() && !hitByPlayer(var2)) {
         return this.allow();
      }

      C_24654288 var3 = var1.f_81460813;
      boolean var4 = true;
      if (var3 != null) {
         if (var3.f_92820457 == C_25850426.f_13890456) {
            return this.allow();
         }

         if (var3.f_92820457 == C_25850426.f_05942551 && this.chance(this.cancelRateAir.getInt(0))) {
            return this.alwaysHold(var1);
         }

         if (var3.f_92820457 == C_25850426.f_19478796) {
            var4 = var3.f_38514196 == null;
         }
      }

      if (this.rhythmMode()) {
         return this.adaptive(var1, var3, S.d("JpcFN1qh5X2JfvAN3qUfNeEn", 734929439).equals(this.mode.getString()));
      }

      int var5 = this.roundedCount(this.pauseDuration.getInt(400) / 50.0);
      boolean var6 = var2.f_47825615;
      boolean var7 = (!var6 || var2.f_35148123 > 0.0) && target(var1) != null;
      if (S.d("sMHFYu8fG0MrYQ==", -1309710074).equals(this.mode.getString())) {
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
            var9 = var2.f_80036488 > 0.0F;
            if (var9 && var8) {
               return this.allow();
            }
         }

         if (var7 && (!var8 || this.critsAllowReduce.getBoolean())) {
            return this.allow();
         }

         C_32594356 var10 = new C_32594356(
            C_45510667.m_80489169(var2.f_78826675), C_45510667.m_80489169(var2.f_31030949), C_45510667.m_80489169(var2.f_97691941)
         );
         if (C_81592558.m_63461719(var1.f_26407825.m_77852500(var10).m_41958956()) != 0) {
            return this.allow();
         }

         if (!var6 && !var9 && (!this.requireDamage.getBoolean() || var2.f_51635995 != 0 && !Knockback.hurtByEnvironment(var2))) {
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
      return S.d("UJZFAYr46whv4++HBXjDFg==", 1929338403).equals(var1) || S.d("rctcryUPCWNF7Vypho+wYd3n", -349091123).equals(var1);
   }

   private boolean adaptive(Minecraft var1, C_24654288 var2, boolean var3) {
      C_57778754 var4 = var1.f_28396371;
      if (var2 != null && var2.f_92820457 == C_25850426.f_19478796 && var2.f_38514196 instanceof C_40996800) {
         C_40996800 var5 = (C_40996800)var2.f_38514196;
         double var6 = hitboxDistance(var4, var5);
         double var8 = var6 + radialSpeed(var4, var5) * 50.0;
         Recovered_11.Decision var10 = this.rhythm
            .decide(
               var5.m_27036738(),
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
         Recovered_1d.Decision var11 = null;
         if (var3 && !var10.hold && var10.ticksLeft <= 0) {
            var11 = this.midTrade.decide(var5.m_27036738(), this.clientTick, var6, var8, this.knockedBack, this.selectTicks(), var1.f_28396371.f_47825615);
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

   private void noteIncoming(Minecraft var1, boolean var2, boolean var3) {
      C_57778754 var4 = var1.f_28396371;
      double var5 = Knockback.lastPushX();
      double var7 = Knockback.lastPushZ();
      double var9 = Math.sqrt(var5 * var5 + var7 * var7);
      ArrayList var11 = new ArrayList();
      C_40996800 var12 = null;
      double var13 = -2.0;
      double var15 = -2.0;

      for (C_40996800 var18 : var1.f_26407825.f_51003174) {
         if (var18 != var4 && !var18.f_42219270 && !Bots.isBot(var1, var18) && !Teams.isTeammate(var1, var18) && !(var4.m_10588239(var18) > 36.0)) {
            var11.add(var18.m_27036738());
            double var19 = var4.f_78826675 - var18.f_78826675;
            double var21 = var4.f_97691941 - var18.f_97691941;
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
      this.midTrade.incoming(var29 ? var12.m_27036738() : -1, this.clientTick, var27);
      if (var3) {
         this.trace(
            S.d("PjnoSmO1tJKZItYAMMQen80w", 1623215161)
               + (
                  var29
                     ? S.d("e6SX98mr/sz+mw==", -512852537)
                        + var12.m_98997855()
                        + S.d("n5Sg8g==", 313453060)
                        + var12.m_27036738()
                        + S.d("tRZGvY/ezx3PbvX6", -275124487)
                        + CombatTrace.f2(var13)
                        + S.d("kv8=", 18481229)
                     : S.d("OH4+2/4Pxg7YcY9tZbZEFg==", 1787672730)
                        + (
                           var2
                              ? S.d("7FLZFWFeMoa6YU8xaZOWkVQ/", 1803070082)
                                 + CombatTrace.f2(var13)
                                 + S.d("X8c05oURwAXRLcxl8A8=", -922688620)
                                 + CombatTrace.f2(var15)
                              : S.d("89MM3DIPwBQzi2neDtc=", -1049104198)
                        )
                        + S.d("zh5cww==", 418312182)
                        + var27.length
                        + S.d("aayM0RUBH7uGa+Ux02avZafoDitM4P9U/EttOfaEJSzuOD+U", 649003682)
               )
         );
      }
   }

   private static boolean someoneElseNear(Minecraft var0, C_40996800 var1) {
      for (C_40996800 var3 : var0.f_26407825.f_51003174) {
         if (var3 != var0.f_28396371 && var3 != var1 && !var3.f_42219270 && !Bots.isBot(var0, var3) && var1.m_10588239(var3) < 20.25) {
            return true;
         }
      }

      return false;
   }

   private static boolean critical(C_57778754 var0) {
      return var0.f_80036488 > 0.0F
         && !var0.f_47825615
         && !var0.m_05676876()
         && !var0.m_26067036()
         && !var0.m_27258118(C_26934808.f_80991810)
         && var0.f_03824457 == null;
   }

   private static double hitboxDistance(C_57778754 var0, C_42232651 var1) {
      C_94584382 var2 = var0.m_53162711(1.0F);
      double var3 = var1.m_27118460();
      C_82690114 var5 = var1.m_41837471().m_76425512(var3, var3, var3);
      double var6 = Math.max(var5.f_87518512, Math.min(var2.f_96140729, var5.f_89130367));
      double var8 = Math.max(var5.f_80314167, Math.min(var2.f_95060918, var5.f_98553650));
      double var10 = Math.max(var5.f_85940458, Math.min(var2.f_88390642, var5.f_24562106));
      return var2.m_74339345(new C_94584382(var6, var8, var10));
   }

   private boolean traceTick(Minecraft var1) {
      boolean var2 = this.shadowTrace.getBoolean();
      if (var2 && !CombatTrace.on() && !this.traceFailed) {
         String var3 = S.d(
               "rbf0tUZ+5mTe4CZucig/zLyRyWldbQ6E1+stInVHkspaq9v82e2g2fn9mCW518y3JlnloHmgJ6c4gPs/wrhsjmeHDgeOrXJWcHp5GnLIgLiLJtSDlrObtc6bQAg=", -414239074
            )
            + this.mode.getString()
            + S.d("EeQCPI4AAHpjOqzvmCw=", -1839952909)
            + this.pauseDuration.getInt(400)
            + S.d("h4zOyFseVT4D0+QowZxI5Ory3kI=", -521636971)
            + this.tradesDelay.getInt(50)
            + S.d("LCKvbh2AR78wojCjs+MD5jXuf6I=", -2134429846)
            + this.maxSelectDelay.getInt(100)
            + S.d("DlEElmkG6RW6S9Fm69SQzrr55rL1VPDc3tmR5aeL", -1540855808)
            + this.tradeWindow.getInt(2000)
            + S.d("XzZj2gYKvlixbeGlJDr1QA==", 898728798)
            + this.maxHoldDuration.getInt(500)
            + S.d("sWLdA4SudKl44QFbT/78Aa9IWGIAk0cHE0hIQFYDep4=", 745821067)
            + bit(this.critsThrough.getBoolean())
            + S.d("4ZPQdYhttlDaPMcHPV4N9OPX", -477723810)
            + bit(this.damaged.getBoolean())
            + S.d("41bA3tHBO54hED5n", -514500418)
            + ping(var1)
            + S.d(
               "ZSvogVxvg5kTDhH5j+eQf2qPz8LzPAEKgYXVsx8Pl2U2FpT+N5JpAXlAsWFHA7dddonkzw4DOgoU/sPV6t4fIZhVv0ZZGaXaYf0wxLznETzMumVnZS24SAWwp1AcdRKf9D6p6T4qPJv59y0IkAU6JcOpuSgwYP81PBFJdjxmZDgZkS/7YHQ2OftuQUvFdOhQuJdUk9Vxuhizatq65+0iMkjm+XHOa9JDri0MR8xNHaMmJnw9G27y6q+pZ5mg8KF3YvyXM0W4RrIWw78qj6ThKzgA4cnGJn8z8w5+IINa51GXtjCEejVyst1GD+VZAk3rdDIK003RKIOt0dkgHr7QzuanbLz0ROTnSDs36TEqvC7M7Z1BTZVOZ4QRyx3+m/zVhfiFM1b3HvegLYLl+Wv80nqE/lWMYpb7JHeSO/661uL/NKU9vUqkDWCYSBBaddbXP0EHja4Xv/2rYOK91N9Grp/3DiToh2zr2MJDAM1+7Carw7lkBhmX7uLGZMkOho5xew1rv4vuMUJornmxFO/Tl+A8ZnKSUqGD2FHuhLBeRiPYjSxNkhiWAVkjtPm5Faivo9DenLxbnNQAKgckuj3q4IOKrT8UsF/rB6j8vtliKElSJ2KuV/3+PV2EowDV8/9R/3nAt7wMDbEE4LKH12vbIG69ymGipDDxN+AIdmAVanugrSI4hnDhYuGpqP4EHeQcI8jKvicS3FaL+xYK3Psi+L2eE450oFmV9Qn2YTPtzhcT3suiRA74rOlE",
               1624792191
            );
         if (CombatTrace.start(var1.f_25803373, var3)) {
            Conditions.message(
               S.d("QYgbWW4xG8DWqmuiKrkI2r4GM3I=", 1172604058),
               S.d("LqZqjsniix9JuLzvvQ3tktMw/URMblaceQGTjxI7xqr73A==", -2100734393) + CombatTrace.file().getAbsolutePath()
            );
         } else {
            this.traceFailed = true;
            Conditions.message(
               S.d("aaRKYzSNbY0b5KkCmkNooZsn7BA=", -2053998228),
               S.d("u9PKWG4lj+ZfgXd0wmxjXGpM0OS/XUwKPAwVvMMU/vW0r8Br9ycIaxWbqZ/HJJt9buaLBtQnzSKycFG5WPPAjHXQ4cP19Afa9T7A5pl1n9hycXPXm0ovbgwn", -1978634155)
            );
         }
      } else if (!var2 && CombatTrace.on()) {
         this.traceSummary();
         CombatTrace.stop();
         Conditions.message(S.d("VAiSb9ZtNWGrqXVnqXG9AVkIBS4=", -1849395772), S.d("DKOGb3kCQZj/U6dNsk6m3QnjMtGNos8eQRgX2NJWg8w2yQ==", -362631882));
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
         this.trace(S.d("Qrq1ZUv7uZK2KQ==", 829287393) + ping(var1) + S.d("lrMRmw==", -1507132156));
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
      this.trace(S.d("W9+R5gAectpYOqykScZ2lMnLQ/xk056Roi0Adaz6LT7Kpd1DPISFSHy6gdiSD7DXvmblRA==", -1631196384) + this.midTrade.takeStats());
   }

   private void trace(String var1) {
      CombatTrace.event(var1);
   }

   private void traceClick(Minecraft var1, boolean var2) {
      C_24654288 var3 = var1.f_81460813;
      if (var3 != null && var3.f_92820457 == C_25850426.f_19478796 && var3.f_38514196 instanceof C_40996800) {
         if (!this.clickedThisTick) {
            this.clickedThisTick = true;
            this.clickTicks[this.clickCount % this.clickTicks.length] = this.clientTick;
            this.clickCount++;
         }

         C_57778754 var4 = var1.f_28396371;
         C_40996800 var5 = (C_40996800)var3.f_38514196;
         int var6 = var5.m_27036738();
         double var7 = hitboxDistance(var4, var5);
         double var9 = var7 + radialSpeed(var4, var5) * 50.0;
         boolean var11 = this.lastDecisionTick == this.clientTick && this.lastRhythm != null;
         String var12 = this.mode.getString();
         Recovered_11.Decision var13 = var11 && S.d("QOn1uEDtJJ9g/wvadY/ESA==", 637525704).equals(var12)
            ? this.lastRhythm
            : this.rhythm
               .decide(var6, this.clientTick, var7, var9, critical(var4), this.critsThrough.getBoolean(), this.knockedBack, this.holdTicks(), 10, true, 0);
         Recovered_11.Decision var14;
         Recovered_1d.Decision var15;
         if (var11 && S.d("WQbh6+Jad48uHwaptVspc6Au", 662277162).equals(var12)) {
            var14 = this.lastRhythm;
            var15 = this.lastMid;
         } else {
            var14 = this.rhythm
               .decide(var6, this.clientTick, var7, var9, critical(var4), this.critsThrough.getBoolean(), this.knockedBack, 10, this.selectTicks(), true, 0);
            var15 = !var14.hold && var14.ticksLeft <= 0
               ? this.midTrade.decide(var6, this.clientTick, var7, var9, this.knockedBack, this.selectTicks(), var1.f_28396371.f_47825615)
               : null;
         }

         String var16 = (var13.hold ? S.d("JBTCOBzzgKc=", -747885133) : S.d("mXLmUCAugL1Lcg==", 1109406193))
            + S.d("ok+sGg==", -1192511574)
            + var13.reason
            + S.d("G1s=", 1054872769);
         String var17 = var15 == null
            ? ""
            : S.d("uPddcnzpaBxjhpbOQs/Xb/Cy", 425868471)
               + this.midTrade
                  .shadowScore(
                     var6, this.clientTick, var7, var9, sprintRecovery(var1, var4), this.expectedNextClick(1), this.expectedNextClick(2), this.selectTicks()
                  )
                  .text;
         String var18 = (!var14.hold && (var15 == null || !var15.hold) ? S.d("94RmxmUknqCTGA==", 524346207) : S.d("+zQljbRoeeY=", 228983284))
            + S.d("wOHzmQ==", -1129590273)
            + (
               var15 != null
                  ? S.d("E+mu77HzLZ9tdy8r/491DUrUmrepWaujhAg=", 2016023536)
                     + var15.state
                     + S.d("T50HUA==", 206020600)
                     + var15.reason
                     + (var15.candidates.isEmpty() ? "" : S.d("ymiISg==", 886283584) + var15.candidates + S.d("EAg=", -1040148274))
                  : var14.reason
            )
            + S.d("T9o=", 1890783091);
         String var19 = this.shadowPause(var4);
         this.trace(
            S.d("08FeWhan41vAhA3V", 1325143476)
               + var5.m_98997855()
               + S.d("R/cWCA==", 202829252)
               + var6
               + S.d("cmFvssmp", 863106210)
               + CombatTrace.f2(var7)
               + S.d("pfCPe9SiDXw=", -425081239)
               + CombatTrace.f2(var9)
               + S.d("swPr6WRzuDNsqA4hpRg=", -127561004)
               + this.rhythm.sinceCounted(var6, this.clientTick)
               + S.d("4QOtXar7B0Mnyo/G", 1757542401)
               + bit(this.rhythm.confirmed(var6))
               + S.d("dNbsr07eb/ATmhj20hRrAi7z", 1656340649)
               + var4.f_51635995
               + S.d("6mDynP3+/PA=", -993264074)
               + bit(this.knockedBack)
               + S.d("V3ELEU0mb6K0F7plKZIo7Q==", -30258348)
               + bit(var4.f_47825615)
               + S.d("o0rxxTwq04by0Ga8hxtjEg==", -348251278)
               + bit(var4.m_27780286())
               + S.d("rIHh9zGdV+MVRs+X", -1750949824)
               + bit(critical(var4))
               + S.d("kOXIpTFarOcc/4BmAdEu8XYmXj7F4A==", -1813632035)
               + var5.f_51635995
               + S.d("bSmnepNjVG8BvUkGuVI=", 897345297)
               + this.midTrade.state(var6)
               + S.d("uNCy0sDwN/ERn4wVj8gtoglveJ9crjNQ", -1154552326)
               + var16
               + S.d("uafzX41/U9Is0Tdsvd2Qmz5/kSi5lJzrl6U=", -901969239)
               + var18
               + var17
               + S.d("Bi3I/V9/OXaYYkU+GuPdEUNW", 1306339234)
               + var19
               + S.d("ksuph/p/gG70hzNW19TUNQ==", -1199516003)
               + this.mode.getString()
               + S.d("FeQ=", 619794985)
               + (var2 ? S.d("5bqUoSBCqI8=", 1588387323) : S.d("7iLkrsDLzC7YAA==", 388822768))
         );
      }
   }

   private String shadowPause(C_57778754 var1) {
      if (var1.f_47825615 && !(var1.f_35148123 > 0.0)) {
         int var2 = (int)Math.round(this.pauseDuration.getInt(400) / 50.0);
         if (this.unhurtTicks <= 9) {
            var2 += (int)Math.round(this.tradesDelay.getInt(50) / 50.0);
         }

         return var2 <= this.sinceHit + 1
            ? S.d("sYKWLujfUbFwbFJN+EuGdYS/bEh/wTXMgFzpjqDXHzc=", -1476448835) + this.sinceHit + S.d("Qcw=", -1790399143)
            : S.d("7105h91IKwDxhU/UhSETXfVPNVbrNWFJ14Z2sq47", 1282396285) + this.sinceHit + S.d("ROTxRHV/", 579436713) + (var2 - 1) + S.d("AIk=", -1493597078);
      } else {
         return S.d("wkQJUhFp9AfWkvEBdE5WxC047S70tB0LWiKbBE2Vx524uL8i", -1590812334);
      }
   }

   private static String bit(boolean var0) {
      return var0 ? S.d("Jfk=", 933445222) : S.d("jdM=", -183583061);
   }

   private static int ping(Minecraft var0) {
      try {
         C_97147141 var1 = var0.m_55181026() == null ? null : var0.m_55181026().m_00890679(var0.f_28396371.m_90846921());
         return var1 == null ? -1 : var1.m_77971615();
      } catch (RuntimeException var2) {
         return -1;
      }
   }

   private static int sprintRecovery(Minecraft var0, C_57778754 var1) {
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

      boolean var3 = var1.m_27780286() || var0.f_58088711.f_15607202.m_70603120() && var0.f_58088711.f_50204069.m_70603120() && ServerSprint.canStart(var1);
      return var3 ? 1 : -1;
   }

   private int holdTicks() {
      return (int)Math.round(this.maxHoldDuration.getInt(500) / 50.0);
   }

   private int selectTicks() {
      return (int)Math.round(this.maxSelectDelay.getInt(100) / 50.0);
   }

   private static boolean hitByPlayer(C_57778754 var0) {
      return var0.f_51635995 > 0 && !Knockback.hurtByEnvironment(var0);
   }

   private static double radialSpeed(C_57778754 var0, C_42232651 var1) {
      double var2 = var1.f_78826675 - var0.f_78826675;
      double var4 = var1.f_97691941 - var0.f_97691941;
      double var6 = Math.sqrt(var2 * var2 + var4 * var4);
      if (var6 < 1.0E-4) {
         return 0.0;
      }

      double var8 = var1.f_78826675 - var1.f_09368719 - (var0.f_78826675 - var0.f_09368719);
      double var10 = var1.f_97691941 - var1.f_84066837 - (var0.f_97691941 - var0.f_84066837);
      return (var8 * var2 + var10 * var4) / var6 / 50.0;
   }

   private boolean allow() {
      this.cancelThisTick = false;
      this.decided = true;
      return false;
   }

   private boolean alwaysHold(Minecraft var1) {
      this.cancelThisTick = true;
      this.decided = true;
      return this.hold(var1);
   }

   private boolean hold(Minecraft var1) {
      C_57778754 var2 = var1.f_28396371;
      if (this.fakeSwing.getBoolean() && var2 != null && !var2.m_14571956() && (!var2.f_02492148 || var2.f_06061990 >= 3 || var2.f_06061990 < 0)) {
         var2.f_06061990 = -1;
         var2.f_02492148 = true;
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

   private static C_40996800 target(Minecraft var0) {
      C_40996800 var1 = null;
      double var2 = 36.0;

      for (C_40996800 var5 : var0.f_26407825.f_51003174) {
         if (var5 != var0.f_28396371 && !var5.f_42219270 && !(var5.m_09697920() <= 0.0F) && !Bots.isBot(var0, var5) && !Teams.isTeammate(var0, var5)) {
            double var6 = var0.f_28396371.m_10588239(var5);
            if (var6 <= var2) {
               var2 = var6;
               var1 = var5;
            }
         }
      }

      return var1;
   }

   private static boolean holdingWeapon(C_57778754 var0) {
      C_88708284 var1 = var0.m_68650840();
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
