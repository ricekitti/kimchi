package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.MathHelper;

public final class i {
   public static final String CAT = S.d("ZHI9yXlbV+IP0PkFbZJaThOs", -652729042);
   private static final int SPEED_TICKS = 3;
   private static i instance;
   private final Property enabled;
   private final Property facingAway;
   private final Property facingAngle;
   private final Property runningAway;
   private final Property runningSpeed;
   private final Property ignoreTeammates;
   private final Property hasKnockback;
   private final Property voidSwitch;
   private final Map<Integer, double[][]> history = new HashMap<>();
   private final Map<Integer, Integer> historyCount = new HashMap<>();

   public i(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("PvrJdGbo1r5+I0qSDLae6iQ/", -346068731),
         S.d("85gxPtyKDMYZfsGBeXk=", -714974991),
         false,
         S.d(
            "KgDKJGN1ZleDEBiuqikdugqE2Y4WSh4AdOHE8MoVa/81HoWL203d1eQqJeKRoADfGiUUKzTfs/zuNfKrfLxqeCxpozknZ3UVZBHJTzW9Ru7CrHw1frm1TxK0yCO8UcqGretJ1Zx4PIrYcQSg",
            -39294428
         )
      );
      var1.getCategory(S.d("WBGfkJM2vvyFGloCRE1cjZYw", 832854286)).remove(S.d("6T5il/RvW8b9HO7QvJv39wnR+xsVWg==", 22731137));
      var1.getCategory(S.d("ghZMPZfaFnFeNuYcW1Ijhkdd", 1210943436)).remove(S.d("V7+dGn0tGACpElXplM6hUwMdgGLFl2wm", -620619946));
      this.facingAway = var1.get(
         S.d("+R8vS5RwXIKEppMFLFBWAjQ5", 1503533815),
         S.d("Uhu1G41Z1UN4qWiuR5TTgGP00hP+f3SULDaV4Wlk8QC8kgLoiWE6hRnn", -302193157),
         false,
         S.d("5f8VJDyB+OGE8o936aszrz3fH3rR4cyV515QuSAsh777NbPCLcSAbYJFPKpTjYLfJSOLBIbJtE1oIPljN7iFG7TRAnwWP+S6pUB78w==", 468276901)
      );
      this.facingAngle = var1.get(
         S.d("OM8HtyixbU5suvHdcW2gr3nF", -1512322253),
         S.d("gzvJgKr17VfSg1asruWhXjH9YpKPLlDmJyCqliWflmiLrA==", 1624088458),
         120,
         S.d(
            "SUsyi8u8pinjmsnOQYVUNudFdemzOOQ6ykufDXtqldZcF4pKwjOxDihOMAU+ngnbRkqL37sT2nSdv+CL3wliypdc3yG5gzoECg9q68nootXeMr4j0RL6cYQBonQ1WGuPNWWfK7qGH32qy+M+j2LrfJ6IEAw=",
            -910147649
         ),
         30,
         180
      );
      this.runningAway = var1.get(
         S.d("LzUa88sJzlTtIcvTGBjWPq9R", 41390496),
         S.d("IyHsjLZ4wj/HiOWiRm2VqcU4TqxGOyFCz+fwFh5fhhonWUoKhjIVhz1keEY=", 461286980),
         false,
         S.d("E2Rlz7Rjt5Gt815pohE44fXhbCm7XcRq7Hfoc23iCSZgaM9QWeUqaGPkGppmxNX57pGZuxxrphUPQ+vnkNUnBvsGEMMAPP80vwE=", 1674873101)
      );
      this.runningSpeed = var1.get(
         S.d("xlWVytXastczBjBZaoRsWZSc", -1641985272),
         S.d("XZtzYEsgeTAiO3VAl16RJiem/LUCykMVk0wD6sB5hkXYxxGe", 1597116076),
         0.15,
         S.d(
            "7z3V+PxvoLftiTgKDdcYU271joPS2/HWTM2BldG1LU+A61Z6xvljBNHggg5zCirzfH7aSJbH7+POusxHrk9CMY/s4RMYncv/utKdeOnGwqGd4GhNvc7NEceiJh96QrOA+C3n++nfZPf37SFtt0ggGupu",
            -352604136
         ),
         0.05,
         0.6
      );
      this.ignoreTeammates = var1.get(
         S.d("We+Alg9S772JgzryBVmly/7s", -1893044571),
         S.d("UuU5kVsfjbaEXjk8+Z2df4aI7/YNgjtLEEkoiRc8Iq8=", 1177253319),
         true,
         S.d("DZsUZ//cyxP/iiu3JeDJV6+5iQJLl5ovgCQJXY6BiS8cnZeny37MCKoR", -742607113)
      );
      this.hasKnockback = var1.get(
         S.d("RdwlJp4KVQV01wOrZ0NpYaZe", -1375222352),
         S.d("3JBxURjXXPPiHuoPMqVgUOF13IWxbPaekjI=", 824263911),
         false,
         S.d("izDw3clYpjvJQBBiugqdVpJYIxIr2RhawnA6D6WXWuBXpVW9ElrHdiFDogh6/0d7CegrbpAPzLIhcBMo3rm5pbtfFINkpkub", -792807773)
      );
      this.voidSwitch = var1.get(
         S.d("R/DqxE3Wdd+Wx5tscjYDkBRD", 392836004),
         S.d("lTyT8lptHqE=", 1609771549),
         false,
         S.d(
            "MedaLU7Hc2JWaQQAtvi5TN4dxIMoA7pl+24FAtTvtYeCqvQ/EafQhLJT3epZOr6/x7Sg7kstz2iKRp4grpZuWKVgSpb218iKImDGkuVDqGbK+58Jah89jq4bOW+OryXLG03kCHFxRPe36glUNLZnKB6+FgN13t54zKQOWj6XBWVa9+rI1Rl3pUGsrwsoNmVBu18KTky/Ci+0tGUd9Sn0lIXJk9v/BwqIdv5l4cqeBqWInfpBCrVt9wWugfIo7I5YesxHXw==",
            1416575918
         )
      );
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property facingAwayProp() {
      return this.facingAway;
   }

   public Property facingAngleProp() {
      return this.facingAngle;
   }

   public Property runningAwayProp() {
      return this.runningAway;
   }

   public Property runningSpeedProp() {
      return this.runningSpeed;
   }

   public Property ignoreTeammatesProp() {
      return this.ignoreTeammates;
   }

   public Property hasKnockbackProp() {
      return this.hasKnockback;
   }

   public Property voidProp() {
      return this.voidSwitch;
   }

   static boolean voidOn() {
      return instance != null && instance.voidSwitch.getBoolean();
   }

   static boolean isEnabled() {
      return instance != null && instance.enabled.getBoolean();
   }

   static boolean ignoresTeammates() {
      return instance == null || instance.ignoreTeammates.getBoolean();
   }

   static boolean needsKnockbackItem() {
      return instance != null && instance.hasKnockback.getBoolean();
   }

   static float pullYaw(Minecraft var0, EntityPlayer var1) {
      double var2 = var0.thePlayer.posX - var1.posX;
      double var4 = var0.thePlayer.posZ - var1.posZ;
      return (float)Math.toDegrees(Math.atan2(-var2, var4));
   }

   static String whyNot(Minecraft var0, EntityPlayer var1) {
      i var2 = instance;
      if (var2 == null) {
         return S.d("iD+/naXa", -2113963967);
      }

      if (var2.facingAway.getBoolean()) {
         float var3 = var2.lookAway(var0, var1);
         if (var3 < var2.facingAngle.getInt(120)) {
            return String.format(
               S.d("8GjKWzTj7tiihiCjkEAV7yIkV26yijSSXzrgCPw7y8aLVttenBMUlbnYKm0lrthNu3Cavanym2vxcgeHIR+TMTgZ8LL9A+dVNs/blsJrriw=", -68013637), var3
            );
         }
      }

      if (var2.runningAway.getBoolean()) {
         double var5 = var2.speedAway(var0, var1);
         if (var5 < var2.runningSpeed.getDouble(0.15)) {
            return String.format(
               S.d("RwMj0ECQaZCJPWOhvWVerErYF+pRuxptm6GfKamL8iaMQseb1Z/RkyzM+lU/hsQtPc7jhgOT5bYR5PyqWTLwCPXVcuAxO63QxVxa0/4w", 1564575080), var5
            );
         }
      }

      return null;
   }

   private float lookAway(Minecraft var1, EntityPlayer var2) {
      double var3 = var1.thePlayer.posX - var2.posX;
      double var5 = var1.thePlayer.posZ - var2.posZ;
      float var7 = (float)Math.toDegrees(Math.atan2(-var3, var5));
      return Math.abs(MathHelper.wrapAngleTo180_float(var2.rotationYawHead - var7));
   }

   private double speedAway(Minecraft var1, EntityPlayer var2) {
      double[][] var3 = this.history.get(var2.getEntityId());
      Integer var4 = this.historyCount.get(var2.getEntityId());
      double var5;
      double var7;
      if (var3 != null && var4 != null && var4 >= 2) {
         int var9 = Math.min(var4, 4);
         double[] var10 = var3[3];
         double[] var11 = var3[4 - var9];
         var5 = (var10[0] - var11[0]) / (var9 - 1);
         var7 = (var10[1] - var11[1]) / (var9 - 1);
      } else {
         var5 = var2.posX - var2.prevPosX;
         var7 = var2.posZ - var2.prevPosZ;
      }

      double var15 = var2.posX - var1.thePlayer.posX;
      double var16 = var2.posZ - var1.thePlayer.posZ;
      double var13 = Math.hypot(var15, var16);
      return var13 < 1.0E-4 ? 0.0 : (var5 * var15 + var7 * var16) / var13;
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.phase == TickEvent.Phase.END) {
         if (this.enabled.getBoolean() && var2.thePlayer != null && var2.theWorld != null) {
            HashMap var3 = new HashMap();

            for (EntityPlayer var5 : var2.theWorld.playerEntities) {
               if (var5 != var2.thePlayer && !(var5.getDistanceSqToEntity(var2.thePlayer) > 144.0)) {
                  int var6 = var5.getEntityId();
                  var3.put(var6, Boolean.TRUE);
                  double[][] var7 = this.history.get(var6);
                  if (var7 == null) {
                     var7 = new double[4][];
                     this.history.put(var6, var7);
                  }

                  System.arraycopy(var7, 1, var7, 0, 3);
                  var7[3] = new double[]{var5.posX, var5.posZ};
                  Integer var8 = this.historyCount.get(var6);
                  this.historyCount.put(var6, var8 == null ? 1 : var8 + 1);
               }
            }

            Iterator var9 = this.history.keySet().iterator();

            while (var9.hasNext()) {
               Integer var10 = (Integer)var9.next();
               if (!var3.containsKey(var10)) {
                  var9.remove();
                  this.historyCount.remove(var10);
               }
            }
         } else {
            this.history.clear();
            this.historyCount.clear();
         }
      }
   }
}
