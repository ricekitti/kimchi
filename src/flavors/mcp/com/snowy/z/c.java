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

public final class c {
   public static final String CAT = S.d("3vhil3CwEsmgH73kFzHgqK7U", 188150743);
   public static final String HURT_TIME = S.d("b7a7G8zVJzTWssm0aulzxVkA", 1732944302);
   public static final String SPAM = S.d("Q7E4Sf8G9dI=", -745954056);
   public static final String HIT_WINDOW = S.d("T1nEWfGMGHTAvM7Q9JkY6336nCg=", -478670770);
   private static final int HIT_WINDOW_TICKS = 10;
   private static final long REBLOCK_MS = 500L;
   private static c instance;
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

   public c(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("kzhn2nnwuI+XhD1mzkElN4e7", 980373093),
         S.d("TjniLOHv/3yR26eBXkM=", 306455686),
         false,
         S.d("RLXK/aUcQnTBCneKkoAXjZ3oDV60R0m23g1ug8goPe7Gv3l9M25C5aSuzMB20ffhjfniWAb+U6qQB36GTZk=", 1951321464)
      );
      this.mode = var1.get(
         S.d("DzcA9O9FZqZgc9IUZn5dnGLl", -1264510004),
         S.d("MnCyeLmyhrA=", 1261237057),
         S.d("OGONYNzd3VTZbWAuSz+slboo", 576268650),
         S.d(
            "KJ3olUjN9adJ9TcZd/nn2wolxAfMmue5lXqOLF+nVMyrjXTWauXXjZ+VPUEqjOZL3lf+HCSe/uS15hdkirKwpRV5EC//AtTeTksc26QbJ6dJJhqlxEMs0RVLV7C2NCB1jsRmXnr5UFA7UZE5GNY3BUtKxex+WGVpbeGDi+VZ6LhwV42Cq/oQB/rb3fSuOVQeirLJsiVddiy75AYqtHKLqlMqE4+vgfK7BeXLm6C7E1uTuo8EyHKZmbIKDD032a3oul4KPD31ypJdcjM+eL76tNWg7eB0/t2lzFzcwqU407ZC9PTYJZRPC+KDdfRO4APZMzFvHsDoLny2SYIZ+SOMAeL3ZpzebVWAohwc1xIFgyIG5VACJHjb6AdQVcDB3WxVzLacJwYYbbQc8/wPYNpPnQlE1ayR3Ybm6LNnzHnisFzNJHF9",
            744491791
         ),
         new String[]{S.d("/wVQ83fJR6gnjAbAjHRF2kx8", 1928730490), S.d("p15HU8t3W6I=", 681705975), S.d("xJLFsdoLCh5+iDjr6nRXNrv9LP8=", 1225650017)}
      );
      if (!S.d("ia4CoqaQGR0fE0co/DCEoKkr", 1893030101).equals(this.mode.getString())
         && !S.d("+aZ06bSsdjU=", -940495514).equals(this.mode.getString())
         && !S.d("w2jWoyDpSzOR32tP1NTrHF9F1p4=", -1331928480).equals(this.mode.getString())) {
         this.mode.set(S.d("3eh9SuhGXSjxth/o1HJARKzz", -1051864846));
      }

      this.range = var1.get(
         S.d("xx5UELVuO7OdK7Typ+cZQ8qO", -1198870136),
         S.d("lBOWivMSNVK6aw==", 683630199),
         4.0,
         S.d("MjSZp2/PoQuIlxC1t5DFJhInqqbq5+NivWkpgE4PfHqkeiHsVVvTCFx9cu1yYEnfRFmgimcxTKuK17x8l7kQlEsgMz1I8qwu31dKNRYV", -1596531591),
         2.0,
         8.0
      );
      this.maxHurtTime = var1.get(
         S.d("9mA6iF858JD0zSprBfH0ba0Y", -1143028916),
         S.d("X+MJHWWqrVd/g2Xyt441cDhtugM0VTbU", -279080214),
         300,
         S.d("1lXeB1PIRVRvzkTRbyDkXuNWuhPWObeSMqVhiVszjohvsYu2q157geh3Qvjsn3Nd5V3bNPZAGbNxXG+E7eLqoVFLDn87aBPTWn6nsa47rYqcvL/iM6V7lnPqakRdRw==", 830044427),
         0,
         500
      );
      this.duration = var1.get(
         S.d("2mjqoXGnlJ/amHqyyhtHvrm2", 2040597166),
         S.d("VJxUN6a8peFPsu1N/g7gyw==", 322737458),
         400,
         S.d("yx0HvOnfuHF30cxSbjgBt2OLpZlN/jQJMf1r+0D35+ZuZ8rr8hls0CUluFwlNqIRxth/2T7CPr7cfMuhGmo=", -1509555296),
         50,
         500
      );
      this.blockTime = var1.get(
         S.d("lW6n/QGxbDmVeOebwu1zCCBp", 637956874),
         S.d("5j1JQF+pJHkCN5KMLkzIR9K29aU=", 496872539),
         100,
         S.d("uljInQffIQpaEYEwgOr9Xe1/r959E+NkeSv0agAlPU6him1eUHce7+sI3HHdoyfMLSnlaL+xfwJCMg==", -680220366),
         50,
         2000
      );
      this.releaseTime = var1.get(
         S.d("JTE23hsA7ycbi9eGiGYkxlDF", -941649059),
         S.d("ax/IxyoHv1cbTMDgILbWMBuOzVde//YJ", 1208013111),
         100,
         S.d("o9IJmD4apk5RLRBspNjYhWBiYui1/1to9S+RGrk3HZSv4VQc5Ub0ODcdrVWKC8r0CS3PjEIgPYxVAkz/OXA=", -1732961137),
         50,
         2000
      );
      this.spamRange = var1.get(
         S.d("Mnzx7uS/9t6hX1GJhTzROzj1", 1321639708),
         S.d("k1h9cA6ad/tRP6/QQnpEKvdPs/Y=", 109033791),
         3.0,
         S.d(
            "Mdr3bGb3NJo8UJPVh/QFcKmru9QB3N2ofgvJZzGu6bl4Lja550fXmHUdj3PeK61pgpeGjBMZ+v3iALlUQM10PjT0KljAtw0nu+7Z2XIldENhuyrv1f5W5w6E4FJxb9sDW7FwpG6y",
            2059055049
         ),
         2.0,
         8.0
      );
      this.holdingLeft = var1.get(
         S.d("tG1kCxVdF8kM5fwQdFa182u0", -705564398),
         S.d("0nCwoxCyayhoWBxIvR7a8SG+Zew/cyLF", -1423859534),
         false,
         S.d("MihL49xgZtCqCAX4bE1N3/GTt20FVi2wJwPisHrg1qT2n4yQIfYGnoV7ZIShNUs1diN6TPYQBPh5sR9QwME=", -2132200328)
      );
      this.holdingRight = var1.get(
         S.d("GVFrbk9ezctBq0LqwMBoxaDw", -333365190),
         S.d("+CT+OjZttmTG8sZDedpH9PgAkOYpbrCzb04=", -1025899096),
         false,
         S.d("RPR2RaQZ2mxcvsBdTotwRIpe/s/xMpz+okb7g3Ofbv0fPLxU/UFNtN5Ix5eVd/sSBvLQjWxRjZkkfobxjCkrpg==", 1910326684)
      );
      this.damaged = var1.get(
         S.d("M1QM5T7NKvBFRuBi216rAE11", -956148943),
         S.d("K4DJ7kF4CaEW8cueBUA=", -470167458),
         false,
         S.d("PQCdjJVKjyrYfig4zi/yWqyJ1vtLYsid7yVuvScp5ha9+3LhcfQldkRyzF7c2ScXA5qZrA==", 1060534167)
      );
      this.ignoreTeammates = var1.get(
         S.d("aN5aUDIpBb8Ts0kf9VVdJEUC", -1786232162),
         S.d("INvGIv26L0mwzhAZoNZbQeKmaLAKHqm5zhgYntdn9zI=", 602817450),
         true,
         S.d("rjrAHcbBDUDghlJTQjfN5fFJe7CIyV71b9kIUnVeV8GnJqxoVHCFNxgEe5QzyuGvKvbkgTGD", -1342198090)
      );
      this.notChasing = var1.get(
         S.d("Zr/asVm+/oeBaPTORvVS4kDb", -698264217),
         S.d("IcXY82lKju2DVFkjOqXBrpJoRkNbCODLa5e7gjyeudlu8w==", 680941580),
         true,
         S.d("8x2cEOza/Lwa2PwA3Znb03HjeKnXfobOuJDNWjuB6VjNN3a5zbzK842l1UW9t4fK261XL+KFXa7eXL1C8kdob8h7YvpExCb5u498HX2sBG3nuQg6cw1xEg==", 1632097189)
      );
      this.onlyWhenTargeting = var1.get(
         S.d("QLPszvK/dG4Kq8qlHPO6MgAm", -1274314747),
         S.d("RtoI9U+rYo8xMEX7NzcAi2my/nHjKJRTZqUVJIkdtK6CiTxdDy4=", 861406952),
         false,
         S.d("0awX4s4FIBioDK3lVwqR8CC9dPiOjVwp3OAzoj1fxlp15ibW0QvcYIncMPynq7qZCu6ypduUOgal+y9mkWpkzVPV8QZiHQ==", -1369820292)
      );
      this.randomHold = var1.get(
         S.d("qv5ZLVlHDH+h2PNj+RBgyfk1", -331464188),
         S.d("OwwClwbBfd0n0EB1AExtDi/tuDMXkA==", -1763583452),
         0,
         S.d(
            "atfMLNvDO41l8fFq0Rsg0As8z8/+EWyV83qO8A+6jYty4Lu7W22pB2ezHOtwNhCpto0eDSqps/mdbt6VZXm0JGjPaMji5LcSuL7yI5+tSw4Bbqa0iFyASeWQ1JfOaCXWyCPCkr4Fais=",
            1732096377
         ),
         0,
         300
      );
      this.notWhenKb = var1.get(
         S.d("xAFP1OjifZiWGYLEiDKm5koQ", -1387317059),
         S.d("iJU2NUphYN3sWBrPly10XW9S0aQDtuinfSyEn19c1GKxYG1R", 1115358897),
         false,
         S.d(
            "+zzO2Px/ljRKH7C9Xr/eBx3oYwx6LXOyjfZQP/iydJU4m44TrlcoQai2PruJmNWIVOv97vLAG1OZ1XINWQqn1xwOExQ11n6+sFuNC630BtufrNbdLnSWcVGBXl0/5Wm95xLU58fg94UReibsjXiBUw==",
            265304082
         )
      );
      this.notWhileBreaking = var1.get(
         S.d("O7GamsL9gCqiKBpqcLQGEdd+", -756474746),
         S.d("cWNhr8kuuywaK9hU1r2q6OSJlVZBJFygn73G7K0DTt/2L4ER", -1115527672),
         true,
         S.d(
            "4UGMBBaHny1NkgNl6m7eeNeSGDwQcdpJIixqSK76mbF/9xWue0cXevi7kpRpUWFiJbY4xnZW0VLr1wwwa0TrUao4tj/XFVImUeRrLwcgcbjUGLPjM8D8cFg5Hdn4RHbLuEcSOYb3E3p1EWYT5bd8zT+DvMlm3sSKYtOd7Eg1WBtZCs8gBoNBuO0fT9NhbD/squlF3+8pHuBmvcRJMW3Clo1rI5fKljUGK2HfbT/m7k32wg==",
            -910052163
         )
      );
      this.forceAnimation = var1.get(
         S.d("QnIdJqRPm2km24wOSDbrI2mM", 203201359),
         S.d("j/B99c7hCPH7cIiIN1z6kcdgjqyuUXsgHEpe5P9wOd22h0H07J/E8gLq", -204613038),
         false,
         S.d(
            "hlaqeF1juecY5RhlH6sXUtruvN7AKxuo+Lw+jYqTF/tdN3KGsQRWMp4LLrpaj1ATF0NNLSzSh8eKsVc4pyImEsSXdKt3hPnlrVRa9LDEUCH5Vvp2Ea2TeUfpThnJGyZvG2wdRRodEZs7UgOgtKfQ+yNPRcOVblC6PW90u36Ui4tz+L+xzAZTNLrwX7NGGcoO3I5PMNIfQC9gkonrvUtj95HJ",
            -819411083
         )
      );
      this.wallHold = var1.get(
         S.d("TmfdwKDf9vKOoOVT/7zXIRtT", 279534283),
         S.d("iT1gaXuk2s8PLK8FVFuFuvvVEsNzH44X8qU=", 1589472873),
         400,
         S.d(
            "QmBcwahJ4cHaagAAytMS+/RYebmBLLJHXnTFhiNuFmypczK/fa/xSPAU5Y1dD8AkIt/saCTQGqfDqkNxvEvKELW+zRH8lABOiLOviL5UvxNRYk6Bw7BXcMm05IpgObE5GFL8+ER9tRzAhMoQMtWPnHuSQpn9h/B48u/Y11WG4fkZOIb07udvcl2Emz1NUtz4wCi28PoUMAthASh5dlLsAD4jbU9xXIJD3Bm9QdxGeo8iI0oqzFDHzH6If9wV9Bt6jynO9/EN+Soi1VHaZlWl+QTW2803tZv2YJt90akayRqCq35Ko1gWuO1lgu/CDTidhhdFshqw/qIFUkPAUJMP2eOcDLtnRx6YxNysCjGoIBDbsINkHLwaQYQnHhjEA2tWrfKmAJEazjd23xKm",
            -1555515146
         ),
         50,
         500
      );
      ConfigCategory var2 = var1.getCategory(S.d("ZaIO3fhfCt7qkAJUNx0BS+sk", 1936010672));
      var2.remove(S.d("NOvRvrmu6/7NF94MkkxG8MEaRhO2q3m86cknnQ==", -220133969));
      var2.remove(S.d("/MlT1xMV3lY4y6haxhBwRFq4V8je6AF2NgCzWLrpr14SVQ==", 1712618710));
      var2.remove(S.d("sJ9P0HXxiv36PJTufmsADlmqimvBA9ehu08=", -246169688));
      var2.remove(S.d("9FPR/vOKrHtL79n5k3Nlkg==", 589700076));
      var2.remove(S.d("M/uWr8ou61xR7C6SOb717YDxNWcGMj3Oc10Dxe0jw3UU/2rw", 510085457));
      var2.remove(S.d("OBzA8zDWbQ/pjhNFdgWgBrNQ", -1816062972));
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
      c var0 = instance;
      Minecraft var1 = Minecraft.getMinecraft();
      EntityPlayerSP var2 = var1.thePlayer;
      if (var0 != null
         && var2 != null
         && var0.enabled.getBoolean()
         && var0.forceAnimation.getBoolean()
         && var0.engaged
         && !var2.isUsingItem()
         && holdingSword(var2)) {
         ItemStack var3 = var2.getHeldItem();
         var2.setItemInUse(var3, var3.getMaxItemUseDuration());
         animating = true;
      }
   }

   public static void afterFirstPerson() {
      if (animating) {
         animating = false;
         EntityPlayerSP var0 = Minecraft.getMinecraft().thePlayer;
         if (var0 != null) {
            var0.clearItemInUse();
         }
      }
   }

   public static void onVelocityHandled(S12PacketEntityVelocity var0) {
      c var1 = instance;
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1 != null
         && var1.enabled.getBoolean()
         && var1.notWhenKb.getBoolean()
         && var2.thePlayer != null
         && var0.getEntityID() == var2.thePlayer.getEntityId()
         && !OwnFireballs.pushingUs()
         && !Knockback.isEnvironmental(var0)) {
         var1.kbTicks = 5;
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.START) {
         this.tick++;
         Minecraft var2 = Minecraft.getMinecraft();
         if (this.confirmTick < 0 && this.landedId >= 0 && this.tick > this.landedTick && var2.theWorld != null) {
            Entity var3 = var2.theWorld.getEntityByID(this.landedId);
            if (var3 instanceof EntityPlayer && ((EntityPlayer)var3).maxHurtTime > 0 && ((EntityPlayer)var3).hurtTime == ((EntityPlayer)var3).maxHurtTime) {
               this.confirmTick = this.tick;
            }
         }
      }
   }

   public static void onAttackSent(C02PacketUseEntity var0) {
      c var1 = instance;
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1 != null && var2.theWorld != null && var0.getAction() == Action.ATTACK) {
         Entity var3 = var0.getEntityFromWorld(var2.theWorld);
         if (var3 instanceof EntityPlayer) {
            if (var3.getEntityId() != var1.landedId || var1.tick - var1.landedTick >= 10) {
               var1.landedId = var3.getEntityId();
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

      Entity var3 = var1.theWorld.getEntityByID(this.landedId);
      if (var3 instanceof EntityPlayer && !var3.isDead) {
         int var4 = this.landedTick + 10 - 2;
         if (this.tick >= var4 || this.confirmTick < 0) {
            return false;
         }

         if (this.enemyNear(var1, var2, this.range.getDouble(4.0)) && (!this.damaged.getBoolean() || var2.hurtTime != 0 && !Knockback.hurtByEnvironment(var2))) {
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
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.thePlayer) {
         EntityPlayerSP var3 = var2.thePlayer;
         boolean var4 = this.kbTicks > 0;
         if (this.kbTicks > 0) {
            this.kbTicks--;
         }

         if (this.enabled.getBoolean()
            && var2.theWorld != null
            && var2.currentScreen == null
            && holdingSword(var3)
            && (!this.holdingLeft.getBoolean() || Mouse.isButtonDown(0))
            && (!this.holdingRight.getBoolean() || Mouse.isButtonDown(1))
            && (!this.notWhileBreaking.getBoolean() || !breakingBlock(var2))
            && (!this.onlyWhenTargeting.getBoolean() || Recovered_0.hasTarget())) {
            long var5 = System.currentTimeMillis();
            boolean var7;
            if (S.d("ijGBFM4ZtUU=", -1725547456).equals(this.mode.getString())) {
               boolean var8 = this.enemyNear(var2, var3, this.spamRange.getDouble(3.0));
               boolean var9 = !this.damaged.getBoolean() || var3.hurtTime > 0 && !Knockback.hurtByEnvironment(var3);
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
            } else if (S.d("9138HHdlr3HehVCdokmTbECbS2o=", -1591729898).equals(this.mode.getString())) {
               var7 = this.hitWindow(var2, var3);
            } else {
               var7 = this.hurtTime(var2, var3, var5);
            }

            if (q.blocksSwordBlock()) {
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
            if (this.enabled.getBoolean() && var2.theWorld != null && var2.currentScreen == null) {
               this.keepUseUpWhileBothHeld(var2, var3);
            }
         }
      }
   }

   public static boolean blocksRightClick() {
      c var0 = instance;
      if (var0 != null && var0.enabled.getBoolean()) {
         Minecraft var1 = Minecraft.getMinecraft();
         return var1.thePlayer != null && var1.currentScreen == null && holdingSword(var1.thePlayer) && bothClicksHeld() && !var0.blockingNow;
      } else {
         return false;
      }
   }

   private static boolean bothClicksHeld() {
      return Mouse.isButtonDown(0) && Mouse.isButtonDown(1);
   }

   private void keepUseUpWhileBothHeld(Minecraft var1, EntityPlayerSP var2) {
      int var3 = var1.gameSettings.keyBindUseItem.getKeyCode();
      if (!bothClicksHeld() || !var2.isBlocking() && !this.useForcedUp) {
         if (this.useForcedUp) {
            this.useForcedUp = false;
            KeyBinding.setKeyBindState(var3, GameSettings.isKeyDown(var1.gameSettings.keyBindUseItem));
         }
      } else {
         KeyBinding.setKeyBindState(var3, false);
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
      int var5 = var2.hurtTime;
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

      double var4 = var3.posX - var2.posX;
      double var6 = var3.posZ - var2.posZ;
      double var8 = Math.sqrt(var4 * var4 + var6 * var6);
      if (var8 < 0.001) {
         return false;
      }

      var4 /= var8;
      var6 /= var8;
      float var10 = var2.rotationYaw * (float) (Math.PI / 180.0);
      if (-MathHelper.sin(var10) * var4 + MathHelper.cos(var10) * var6 <= 0.0) {
         return false;
      }

      int var11 = MathHelper.floor_double(var2.posY + var2.getEyeHeight());

      for (double var15 : WALL_STEPS) {
         BlockPos var17 = new BlockPos(MathHelper.floor_double(var2.posX - var4 * var15), var11, MathHelper.floor_double(var2.posZ - var6 * var15));
         if (var1.theWorld.getBlockState(var17).getBlock().getMaterial().blocksMovement()) {
            double var18 = Math.max(var17.getX(), Math.min(var3.posX, var17.getX() + 1.0)) - var3.posX;
            double var20 = Math.max(var17.getZ(), Math.min(var3.posZ, var17.getZ() + 1.0)) - var3.posZ;
            return Math.sqrt(var18 * var18 + var20 * var20) < 4.0;
         }
      }

      return false;
   }

   private EntityPlayer nearestEnemy(Minecraft var1, EntityPlayerSP var2, double var3) {
      EntityPlayer var5 = null;
      double var6 = Double.MAX_VALUE;

      for (Object var9 : var1.theWorld.playerEntities) {
         EntityPlayer var10 = (EntityPlayer)var9;
         if (var10 != var2
            && !var10.isDead
            && !(var10.getHealth() <= 0.0F)
            && !Bots.isBot(var1, var10)
            && (!this.ignoreTeammates.getBoolean() || !Teams.isTeammate(var1, var10))) {
            double var11 = var2.getDistanceToEntity(var10);
            if (var11 <= var3 && var11 < var6) {
               var5 = var10;
               var6 = var11;
            }
         }
      }

      return var5;
   }

   private static boolean runningAway(EntityPlayerSP var0, EntityPlayer var1) {
      double var2 = var1.posX - var0.posX;
      double var4 = var1.posZ - var0.posZ;
      double var6 = Math.sqrt(var2 * var2 + var4 * var4);
      if (var6 < 0.001) {
         return false;
      }

      double var8 = ((var1.posX - var1.lastTickPosX) * var2 + (var1.posZ - var1.lastTickPosZ) * var4) / var6;
      return var8 > 0.12;
   }

   private static boolean holdingSword(EntityPlayerSP var0) {
      ItemStack var1 = var0.getHeldItem();
      return var1 != null && var1.getItem() instanceof ItemSword;
   }

   private static boolean breakingBlock(Minecraft var0) {
      return Mouse.isButtonDown(0) && var0.objectMouseOver != null && var0.objectMouseOver.typeOfHit == MovingObjectType.BLOCK;
   }

   private void drive(Minecraft var1, boolean var2) {
      KeyBinding.setKeyBindState(var1.gameSettings.keyBindUseItem.getKeyCode(), var2);
      this.holding = true;
   }

   private void stop(Minecraft var1) {
      if (this.holding) {
         KeyBinding.setKeyBindState(var1.gameSettings.keyBindUseItem.getKeyCode(), GameSettings.isKeyDown(var1.gameSettings.keyBindUseItem));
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
