package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.rotation.AngleUtils;
import com.snowy.rotation.RotationManager;
import com.snowy.util.Bots;
import com.snowy.util.Claims;
import com.snowy.util.GameAccess;
import com.snowy.util.Teams;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_24654288;
import net.minecraft.unmapped.C_40996800;
import net.minecraft.unmapped.C_45510667;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_71021207;
import net.minecraft.unmapped.C_82690114;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_90405103;
import net.minecraft.unmapped.C_94584382;
import net.minecraft.unmapped.C_97147141;
import org.lwjgl.input.Mouse;

public final class Recovered_2r {
   public static final String CAT = S.d("tX83X9gT2SOf2ra8LMyYewvs", 1297921549);
   public static final String MANUAL = S.d("HiuY1VXQb6s8EV5e", 693244034);
   public static final String AUTOMATIC = S.d("SHwc7Kjx6TAumZxMC7vvXvQd", 1202446827);
   private static final String[] MODES = new String[]{S.d("ICXAEA2vYLEtJ7Y0", -522878966), S.d("Biu5+WqK3HDO/O+WYjjoZwy/", 1169276975)};
   private static final double SWITCH_MARGIN = 1.25;
   private static final double HOOK_SPEED = 0.6000000000000001;
   private static final double HOOK_DRAG = 0.92;
   private static final double HOOK_GRAVITY = 0.03;
   private static final int CAST_TIMEOUT = 12;
   private final Property enabled;
   private final Property mode;
   private final Property fov;
   private final Property minRange;
   private final Property maxRange;
   private final Property turnSpeed;
   private final Property cooldown;
   private final Property autoSwitch;
   private final Property notWhileLeft;
   private final Property opponentLooking;
   private final Property ignoreTeammates;
   private C_40996800 target;
   private float aimYaw;
   private float aimPitch;
   private boolean easing;
   private float easedYaw;
   private float easedPitch;
   private int aimedStreak;
   private double latencyMillis;
   private int tick;
   private int castedTick = -1000;
   private int cooldownUntil;
   private int previousSlot = -1;
   private boolean castOut;

   public Recovered_2r(Configuration var1) {
      Claims.register(this, 50, new Claims.Holder() {
         @Override
         public boolean holds(Claims.Resource var1) {
            return var1 == Claims.Resource.LOOK && Recovered_2r.this.target != null;
         }
      });
      this.enabled = var1.get(
         S.d("NaP3T5BYUp9b/IriLj8NGKXL", -184965099),
         S.d("ygf5SFbjDbBDjDdyXMY=", 124560172),
         false,
         S.d(
            "4wTjBJ/EuoayBDCtfFxMFrecd9XqmNK+HpyDkrH520ytm/APs9lqpvzOwAXF6V9Cq5Sd+hzvgww0X98PDvmgZRb8k9yFXyuU19Rd0uYQVSSwaYqvIXM+QidFPElBf26KpqqPsUgfqWF5tlsHwa0z8hn/9csK/wVM9zTRqabpdZkWUDe0oykPyg==",
            1095134867
         )
      );
      this.mode = var1.get(
         S.d("LBGQOdl/CgQfRr+O0HrQ5REb", 187542088),
         S.d("jBgiu5/FLuOtrt+joTg4OA==", -435593929),
         S.d("6taqVW/PHh23vFn0", 1339184931),
         S.d(
            "agbbF53JATOPGWsvYJRmROHmGFateNBTFABDBQKmDVuLA2gPQjMhHbzPZvQgC6eZF6MrnEJUCJqLnu5VttTFhuiRidEGeaVO7WB100aF2cKFtcBn1Xfv712z3d+LEB1IMLo0PIoJyGhsvWrHRjM2nAp4dEU9GPxmj55qXDzlBv5sLcPBCM00mDLag1ZxHztDb7ZXnSlmzes5QY0XiiiCYslDM8Qf8I/RfyTuOnLB3OUi/Q==",
            618518992
         ),
         MODES
      );
      this.fov = var1.get(
         S.d("auxVFZ55Dl4JnI8I+hbNIdcE", -1557637853),
         S.d("qSGsPUlZ", -1136939102),
         60,
         S.d(
            "yBu2eXywvwQfUo+NYAEL7lh2lbJPG0zzGqg9gAlfchtsPS5ewCKdELSZGYS8ouN7V4+7ilyKryDti36Ob8Usju4X2RUjOP3cbaXGtk2R00pAlL9fw39YQ712W3pkvJTemMqNKbgV49LOXA2/ZhiEiQDdc+OOmmY0E3jG1Yn1xF8rv6wvClBlPyJLfwvNhDmcks1pmqiGy+6JMMKpQ7kO0ga2E0jrED9Lp8ldzu5D",
            1745032198
         ),
         1,
         360
      );
      this.minRange = var1.get(
         S.d("dwGa2TqjJMV97WYlrWUhSphW", 1287143180),
         S.d("DbNQHvc2SE44RONyC86o1gKvp+sdJO2S7vI=", -391998829),
         2.0,
         S.d(
            "cOo0KH5xQl9a9vpLKm1GaaMNEvWGTlZqt95Zia2EY1vhnOYAFyU8cYQM1wDBR360AbUGFlWBBD7/WROeu526l62uliudjQm6v+BrNdhP6IOrZUqiBIaGCiLuCRDxU251Ujex1c/GxB5GGJAzYO3VCUNjskQ=",
            1648088074
         ),
         1.0,
         10.0
      );
      this.maxRange = var1.get(
         S.d("Yj7FCRKPgyoKdmuz3TmjhkLu", -499957029),
         S.d("1bwCPQ5HXdkyCIW0MSNiNz26oh586RK0gDc=", 624869136),
         5.0,
         S.d(
            "/HU+T4BYtHIP6PI28WmSqqzmYkPRZV4p8xckovhfUfbZGfxi3zfzyYSjAmbWVStyzoDVMKd8M8gVgvLkU5nPfjyFqR1KO9Rturw46NZy9p/zwK/CvKBTh2DXYhb43oXz6k4+3XbX8yFsLayLwQamV+onxiiqj564xRo5MyiTz+hwoux1Qv+Yj+CA",
            -763806058
         ),
         1.0,
         12.0
      );
      this.turnSpeed = var1.get(
         S.d("u9/4EHjhH7KlKZdQ19Cxn2im", -1557292970),
         S.d("ND3JctauImN2p2BJqB0lMuMJsSc=", 155220329),
         55,
         S.d("AgQnSN7dA1xBzewY3DVrvtDcIcL0WB4E9vGoi2wS4ooSLffEQIM9clY1/CtSzLSS", 317021075),
         20,
         100
      );
      this.cooldown = var1.get(
         S.d("wA/tLfEWNWGbf2F4RyGM695a", -245102568),
         S.d("bNko0LvAlxEhPcv/QOUYGg==", 1372347048),
         0.5,
         S.d("4b9o5qLthMqetZCqQ11Gtdr4BxU5EUguGD6qpk+mY6A5Cmb54Npxt4eH5njgf+c8dwKT3yebkG7jcNxpJCSvi4BXuIELxWfiEKfOYDOfLPo=", -1971437846),
         0.05,
         1.5
      );
      this.autoSwitch = var1.get(
         S.d("Tc7X3vC+DbSrwUlpAnCxBbTU", 621047774),
         S.d("dAH4R2VCIG+kJxnpYMaGYDUsIb+Jgw==", 1747003085),
         true,
         S.d(
            "jYTjUcywP6ArJV5WQWbZ+UIeiAOCXUo25e2ywsDF/Fa/bJXK3k3V8gDz9GKvuNjcYCMEatDrGqge9rLZHiETu++pXO1ruyKCIPSf6RFGJtBI7iHyi60sujc/uZWWLq/vylNE1PcLZub21lHlGSPE7dr2owZyBZSSj/SOc8P5",
            -1345065830
         )
      );
      this.notWhileLeft = var1.get(
         S.d("/W43bOodAKuCVSGWiCjkV3hb", 876472319),
         S.d("lXdNnatsYrJ2M3bgI1A9q0g2bGROcDoJN8zPicgM1yRBFjvgc9RR3w==", -1572958286),
         true,
         S.d(
            "6Sn3IVBjieiBXmsoAiaMN3jjBGSVRooe4zcJvXnjdY3YQzfUrmeKHTlsdAlOj9FcaFxm9AuYcaTIL4DQdYn5CIA6vS6BqtfuvQGBw6kNfvGd2+S6lCQAfhw/4jsttTOlIgufjTR2HYMmQ+M+JkE=",
            1799756353
         )
      );
      this.opponentLooking = var1.get(
         S.d("MInpvyfLpBy3Idu1QEG/rQnk", -469899573),
         S.d("xMl+AjMRfmywPotQnKp+WC8yFViWqDAiTWg9q6Wu6m8=", 1097055715),
         false,
         S.d(
            "7r67QOwMTvplw4npmhD3HA71jW7P2Yt+qyJdGun2gfy3oiiRRozNoUjJhL9th9g6ybDDrXNkL0XzgGcwMWIWH5trsUnnj2Yxb7YBzNqS6nMxDNdeRdH+8hSiRRLDCjNoyC2GY7/CdPRTgcoY3MJZ42GncFEwb078OVw=",
            1948971113
         )
      );
      this.ignoreTeammates = var1.get(
         S.d("fA7cpkz7qST9YBctmFFjwyGM", 1484047916),
         S.d("Abj7G54mePmCj5gHX5trpn28jJNn4CZMUKoFUGlCz+Y=", -2004733799),
         true,
         S.d("fBWcT+Jiv3jHmtFPlNVD8/eYlkmYdwiHFpBZJM8LyrUOuOg7hEH1XSqX", -1597315869)
      );
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property modeProp() {
      return this.mode;
   }

   public Property fovProp() {
      return this.fov;
   }

   public Property minRangeProp() {
      return this.minRange;
   }

   public Property maxRangeProp() {
      return this.maxRange;
   }

   public Property turnSpeedProp() {
      return this.turnSpeed;
   }

   public Property cooldownProp() {
      return this.cooldown;
   }

   public Property autoSwitchProp() {
      return this.autoSwitch;
   }

   public Property notWhileLeftProp() {
      return this.notWhileLeft;
   }

   public Property opponentLookingProp() {
      return this.opponentLooking;
   }

   public Property ignoreTeammatesProp() {
      return this.ignoreTeammates;
   }

   private boolean automatic() {
      return S.d("ed5IxzYDAR7RPAYy5A59Uv+w", 1490731098).equals(this.mode.getString());
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.f_28396371) {
         C_57778754 var3 = var2.f_28396371;
         if (this.enabled.getBoolean() && var3 != null && var2.f_26407825 != null && !var3.f_42219270) {
            this.tick++;
            this.updateLatency(var2);
            boolean var4 = var2.f_70816363 == null && var2.f_92501186 && !Claims.blocked(this, Claims.Resource.LOOK) && !Recovered_2g.isFrozen();
            boolean var5 = holdingRod(var3) || this.automatic() && this.autoSwitch.getBoolean() && rodSlot(var3) >= 0;
            if (var4 && var5) {
               this.target = this.pickTarget(var2, this.target);
               if (this.target == null) {
                  this.aimedStreak = 0;
                  this.easeBack(var3);
                  if (this.castOut || this.previousSlot != -1) {
                     this.reelAndRestore(var2, var3);
                  }
               } else {
                  float[] var6 = this.aimAt(var2, var3, this.target);
                  this.aimYaw = var6[0];
                  this.aimPitch = var6[1];
                  this.easeToward(var3, this.aimYaw, this.aimPitch);
                  boolean var7 = Math.abs(C_45510667.m_83449261(this.easedYaw - this.aimYaw)) < 2.0F
                     && Math.abs(this.easedPitch - this.aimPitch) < 2.0F
                     && RotationManager.get().sentBy(this);
                  this.aimedStreak = var7 ? this.aimedStreak + 1 : 0;
                  if (this.automatic()) {
                     this.runAutomatic(var2, var3);
                  }
               }
            } else {
               this.target = null;
               this.easeBack(var3);
               if (this.castOut || this.previousSlot != -1) {
                  this.reelAndRestore(var2, var3);
               }
            }
         } else {
            this.reset(var2);
         }
      }
   }

   private void runAutomatic(Minecraft var1, C_57778754 var2) {
      C_71021207 var3 = var2.f_99754174;
      if (var3 != null && !var3.f_42219270) {
         this.castOut = true;
         if (this.hookDone(var1, var2, var3)) {
            this.reelAndRestore(var1, var2);
         }
      } else if (this.castOut) {
         this.reelAndRestore(var1, var2);
      } else {
         double var4 = var2.m_22973163(this.target);
         boolean var6 = var4 >= this.minRange.getDouble(2.0) && var4 <= this.maxRange.getDouble(5.0);
         boolean var7 = this.notWhileLeft.getBoolean() && Mouse.isButtonDown(0);
         if (this.tick >= this.cooldownUntil
            && var6
            && !var7
            && this.aimedStreak >= 2
            && (!this.opponentLooking.getBoolean() || facingUs(var2, this.target))
            && this.reaches(var1, var2)) {
            if (this.autoSwitch.getBoolean() && !holdingRod(var2)) {
               int var8 = rodSlot(var2);
               if (var8 < 0) {
                  return;
               }

               if (this.previousSlot == -1) {
                  this.previousSlot = var2.f_29439708.f_13682807;
               }

               setSlot(var1, var8);
            }

            if (holdingRod(var2)) {
               this.use(var1, var2);
               this.castedTick = this.tick;
               this.castOut = true;
            }
         }
      }
   }

   private boolean hookDone(Minecraft var1, C_57778754 var2, C_71021207 var3) {
      if (var3.f_55417985 == this.target) {
         return true;
      }

      C_82690114 var4 = this.target.m_41837471().m_76425512(0.35, 0.35, 0.35);
      if (var4.m_95858943(new C_94584382(var3.f_78826675, var3.f_31030949, var3.f_97691941))) {
         return true;
      }

      int var5 = this.tick - this.castedTick;
      return var5 > 12 + (int)Math.ceil(this.latencyMillis / 50.0);
   }

   private void reelAndRestore(Minecraft var1, C_57778754 var2) {
      if (var2.f_99754174 != null && holdingRod(var2)) {
         this.use(var1, var2);
      }

      if (this.autoSwitch.getBoolean() && this.previousSlot != -1) {
         setSlot(var1, this.previousSlot);
      }

      this.previousSlot = -1;
      this.castOut = false;
      this.cooldownUntil = this.tick + Math.max(1, (int)Math.round(this.cooldown.getDouble(0.5) * 20.0));
   }

   private void use(Minecraft var1, C_57778754 var2) {
      var1.f_17639899.m_85917970(var2, var1.f_26407825, var2.m_68650840());
   }

   private void reset(Minecraft var1) {
      this.target = null;
      this.aimedStreak = 0;
      this.easing = false;
      if (this.castOut || this.previousSlot != -1) {
         if (var1.f_28396371 != null && this.autoSwitch.getBoolean() && this.previousSlot != -1 && this.previousSlot <= 8) {
            var1.f_28396371.f_29439708.f_13682807 = this.previousSlot;
         }

         this.previousSlot = -1;
         this.castOut = false;
      }
   }

   private C_40996800 pickTarget(Minecraft var1, C_40996800 var2) {
      double var3 = this.fov.getInt(60) >= 360 ? 180.0 : this.fov.getInt(60) / 2.0;
      boolean var5 = var2 != null && this.valid(var1, var2, var3);
      double var6 = var5 ? crosshairAngle(var1, var2) : Double.MAX_VALUE;
      C_40996800 var8 = null;
      double var9 = var3;

      for (C_40996800 var12 : var1.f_26407825.f_51003174) {
         if (this.valid(var1, var12, var3)) {
            double var13 = crosshairAngle(var1, var12);
            if (var13 < var9) {
               var9 = var13;
               var8 = var12;
            }
         }
      }

      return var5 && var8 != var2 && !(var9 + 1.25 < var6) ? var2 : var8;
   }

   private boolean valid(Minecraft var1, C_40996800 var2, double var3) {
      if (var2 == null
         || var2 == var1.f_28396371
         || var2.f_42219270
         || var2.f_74213954 != 0
         || var2.m_09697920() <= 0.0F
         || var1.f_26407825.m_99124674(var2.m_27036738()) != var2
         || Bots.isBot(var1, var2)) {
         return false;
      }

      if (this.ignoreTeammates.getBoolean() && Teams.isTeammate(var1, var2)) {
         return false;
      }

      double var5 = this.maxRange.getDouble(5.0) + 1.0;
      return var1.f_28396371.m_10588239(var2) <= var5 * var5 && var1.f_28396371.m_52308176(var2) && crosshairAngle(var1, var2) <= var3;
   }

   private static double crosshairAngle(Minecraft var0, C_40996800 var1) {
      double var2 = var1.f_78826675 - var0.f_28396371.f_78826675;
      double var4 = var1.f_97691941 - var0.f_28396371.f_97691941;
      double var6 = var1.f_31030949 + var1.m_75246573() * 0.7 - (var0.f_28396371.f_31030949 + var0.f_28396371.m_75246573());
      float var8 = (float)Math.toDegrees(Math.atan2(var4, var2)) - 90.0F;
      float var9 = (float)(-Math.toDegrees(Math.atan2(var6, Math.sqrt(var2 * var2 + var4 * var4))));
      return AngleUtils.between(var0.f_28396371.f_80130373, var0.f_28396371.f_03549461, var8, var9);
   }

   private static boolean facingUs(C_57778754 var0, C_40996800 var1) {
      double var2 = var0.f_78826675 - var1.f_78826675;
      double var4 = var0.f_97691941 - var1.f_97691941;
      float var6 = (float)Math.toDegrees(Math.atan2(var4, var2)) - 90.0F;
      return Math.abs(C_45510667.m_83449261(var1.f_80130373 - var6)) <= 80.0F;
   }

   private float[] aimAt(Minecraft var1, C_57778754 var2, C_40996800 var3) {
      double var4 = this.latencyMillis / 50.0 + 1.0;
      double var6 = var3.f_78826675 + (var3.f_78826675 - var3.f_59999765) * var4;
      double var8 = var3.f_31030949 + (var3.f_31030949 - var3.f_90348373) * var4 + var3.f_80245663 * 0.55;
      double var10 = var3.f_97691941 + (var3.f_97691941 - var3.f_88346412) * var4;
      C_94584382 var12 = var2.m_53162711(1.0F);
      double var13 = var6 - var12.f_96140729;
      double var15 = var8 - var12.f_95060918;
      double var17 = var10 - var12.f_88390642;
      float var19 = (float)Math.toDegrees(Math.atan2(var17, var13)) - 90.0F;
      float var20 = (float)(-Math.toDegrees(Math.atan2(var15, Math.sqrt(var13 * var13 + var17 * var17))));
      return new float[]{var19, C_45510667.m_08389758(var20, -90.0F, 90.0F)};
   }

   private boolean reaches(Minecraft var1, C_57778754 var2) {
      float var3 = RotationManager.get().getSentYaw();
      float var4 = RotationManager.get().getSentPitch();
      double var5 = Math.toRadians(var3);
      double var7 = Math.toRadians(var4);
      double var9 = -Math.sin(var5) * Math.cos(var7) * 0.6000000000000001;
      double var11 = -Math.sin(var7) * 0.6000000000000001;
      double var13 = Math.cos(var5) * Math.cos(var7) * 0.6000000000000001;
      C_94584382 var15 = var2.m_53162711(1.0F);
      double var16 = var15.f_96140729;
      double var18 = var15.f_95060918;
      double var20 = var15.f_88390642;
      C_82690114 var22 = this.target.m_41837471().m_76425512(0.35, 0.35, 0.35);
      double var23 = (this.maxRange.getDouble(5.0) + 0.5) * (this.maxRange.getDouble(5.0) + 0.5);

      for (int var25 = 0; var25 < 20; var25++) {
         C_94584382 var26 = new C_94584382(var16, var18, var20);
         C_94584382 var27 = new C_94584382(var16 + var9, var18 + var11, var20 + var13);
         if (var22.m_06512568(var26, var27) != null || var22.m_95858943(var26)) {
            return true;
         }

         C_24654288 var28 = var1.f_26407825.m_39818017(var26, var27, false, true, false);
         if (var28 != null) {
            return false;
         }

         var16 += var9;
         var18 += var11;
         var20 += var13;
         if (var2.m_84092620(var16, var18, var20) > var23) {
            return false;
         }

         var9 *= 0.92;
         var11 = var11 * 0.92 - 0.03;
         var13 *= 0.92;
      }

      return false;
   }

   private void easeToward(C_57778754 var1, float var2, float var3) {
      if (!this.easing || !RotationManager.get().sentBy(this)) {
         this.easedYaw = RotationManager.get().getSentYaw();
         this.easedPitch = RotationManager.get().getSentPitch();
         this.easing = true;
      }

      float var4 = this.turnSpeed.getInt(55) / 100.0F;
      this.easedYaw = this.easedYaw + step(C_45510667.m_83449261(var2 - this.easedYaw), 55.0F, var4);
      this.easedPitch = C_45510667.m_08389758(this.easedPitch + step(var3 - this.easedPitch, 25.0F, var4), -90.0F, 90.0F);
      RotationManager.get().aim(this, 50, this.easedYaw, this.easedPitch, true);
   }

   private void easeBack(C_57778754 var1) {
      if (this.easing) {
         if (RotationManager.get().takenOver(this)) {
            this.easing = false;
         } else {
            this.easedYaw = RotationManager.get().getSentYaw();
            this.easedPitch = RotationManager.get().getSentPitch();
            float var2 = var1.f_80130373 - this.easedYaw;
            float var3 = var1.f_03549461 - this.easedPitch;
            if (Math.abs(var2) < 1.0F && Math.abs(var3) < 1.0F) {
               this.easing = false;
            } else {
               this.easedYaw = this.easedYaw + step(var2, 55.0F, 0.5F);
               this.easedPitch = C_45510667.m_08389758(this.easedPitch + step(var3, 25.0F, 0.5F), -90.0F, 90.0F);
               RotationManager.get().aim(this, 10, this.easedYaw, this.easedPitch, true);
            }
         }
      }
   }

   private static float step(float var0, float var1, float var2) {
      return Math.abs(var0) <= 0.08F ? var0 : C_45510667.m_08389758(var0 * var2, -var1, var1);
   }

   private static boolean holdingRod(C_57778754 var0) {
      C_88708284 var1 = var0.m_68650840();
      return var1 != null && var1.m_23235460() instanceof C_90405103;
   }

   private static int rodSlot(C_57778754 var0) {
      for (int var1 = 0; var1 < 9; var1++) {
         C_88708284 var2 = var0.f_29439708.f_35249023[var1];
         if (var2 != null && var2.m_23235460() instanceof C_90405103) {
            return var1;
         }
      }

      return -1;
   }

   private static void setSlot(Minecraft var0, int var1) {
      if (var1 >= 0 && var1 <= 8 && var0.f_28396371.f_29439708.f_13682807 != var1) {
         var0.f_28396371.f_29439708.f_13682807 = var1;
         GameAccess.syncHeldItem(var0.f_17639899);
      }
   }

   private void updateLatency(Minecraft var1) {
      C_97147141 var2 = var1.m_55181026() == null ? null : var1.m_55181026().m_00890679(var1.f_28396371.m_90846921());
      if (var2 != null && var2.m_77971615() >= 0) {
         double var3 = Math.min(1000.0, var2.m_77971615());
         this.latencyMillis = this.latencyMillis == 0.0 ? var3 : this.latencyMillis * 0.85 + var3 * 0.15;
      }
   }
}
