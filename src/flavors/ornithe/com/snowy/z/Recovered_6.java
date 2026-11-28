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
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_24654288;
import net.minecraft.unmapped.C_28786548;
import net.minecraft.unmapped.C_32594356;
import net.minecraft.unmapped.C_45510667;
import net.minecraft.unmapped.C_48895263;
import net.minecraft.unmapped.C_54206210;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_82690114;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_94584382;
import net.minecraft.unmapped.C_24654288.C_25850426;
import org.lwjgl.input.Mouse;

public final class Recovered_6 extends Mod {
   public static final int PRIORITY = 80;
   public static final String DEFAULT = S.d("Z2UhwEP65OjUcO1OThY=", 34357850);
   public static final String BACKWARDS = S.d("FlhuMZBL4D+y5wTIqCuR9vN7", -1420554867);
   public static final String SIDEWAYS = S.d("SGyaEiSF2Rzo095V9b3upA==", 735402839);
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
   private static Recovered_6 instance;
   private int returnLeft;
   private int previousSlot = -1;
   private int heldSlot = -1;
   private boolean swapArmed;
   private boolean placedThisTick;
   private C_32594356 spot;
   private float driftYaw;
   private float driftPitch;
   private float driftYawTo;
   private float driftPitchTo;
   private int driftLeft;

   public static boolean blocksSprint() {
      Recovered_6 var0 = instance;
      return var0 != null && var0.aiming && !var0.sprint.getBoolean() && !var0.tellying;
   }

   public Recovered_6(Configuration var1) {
      super(
         var1,
         S.d("pgB7lj0VdjYbUpgaxC7mAA==", -1459394268),
         S.d("7ZO+I2rPBWBNuxfd", 1836412408),
         S.d("q2DNq/CbDPaljOf1kkyakoJ8ttd8MB1gOaoURwmA6w1V8poocoOi2yWcazdH72ALWeq5nCrQtTn5DrYHNgOpRVYF+4UvXX8u", 177004785)
      );
      instance = this;
      Claims.register(this, 80, new Claims.Holder() {
         @Override
         public boolean holds(Claims.Resource var1) {
            return Recovered_6.this.aiming && var1 != Claims.Resource.ATTACK;
         }
      });
      var1.getCategory(this.cat).remove(S.d("tSgNJwCjVLe716xQk4uRM4xzU4w=", 1658344899));
      var1.getCategory(this.cat).remove(S.d("WTt1zLiuh9OGWA==", 490127053));
      var1.getCategory(this.cat).remove(S.d("wrOY7UfN66K6RQ==", 389296562));
      this.rotation = this.mode(
         S.d("7wVFumTJ6b5ftFGXFzJV0Q==", -776837877),
         S.d("eEdC1oP1/GA=", 1993162274),
         S.d("J/NDMhUQ5DaaMjmqRwwteM6K", 277826072),
         new String[]{S.d("8kzCOKmrG+/ik4upWUk=", 1170213219), S.d("gJIFuC0wXwCw5QfeftJSQc8f", -1964128654), S.d("qaYqa3N2vqgsMR9gvwSKCg==", 615102807)},
         S.d(
            "sC5azpWmceGHXPvpBbRAb3EBKz1QcYm8e+XKwYEiX4gN9Xm6AipRMh0tan7zDzltr17V9rzHXg9SJNGkLIj/pwJV1UrfC5T3dMgErNSjywKUGtKqadw39LBoYuRrF3qcgDSvx6CdeQubXUNZL93zFX9e/90sBKovqt1wB1n/wrnLfv/D6I6NDHPixnoelC0u9kMHzqDA0Ffs/tR6KxTRhgaxkbQ1rZhgpmM310hXQ7w+ub8eHE9M/a3o1bqmzzOXAYnEic7/HpWa0ymJx/jLylT1shh1fXDmR4MMIADiCT4UROGRqtkGNle1b6uUXXtwR8IQRRHogQre1ZiZzjBMTkqMFRrstUqa",
            1862073601
         )
      );
      this.keepY = this.bool(
         S.d("PAKELEYW5gWQu/r5FstGjw==", 1934681547),
         S.d("506imyKETfi8z4pN", 892252799),
         false,
         S.d(
            "qFphLzxXNHDQG1k+TXz1Lh4IwhA3RcYs+rLa8mJx7avDNVBgsKV7n+IeAixRClkQ3Fd+LdtovoKA1chCpOsyzYdvusH9mhjydWb6IU0hlOdu4ZUmvMRi2u8wr026XKbEZOjvNJRhYkE68Ts6oS+/OzQI",
            1329234697
         )
      );
      this.keepYOnUse = this.bool(
         S.d("f+6z/ZqYjtk+uqR23u4uLw==", 1170267362),
         S.d("+0yR3WXY6E3zUHqr2d2g5OD9jUAv8PZk+iZj8H7PbFPgTBQcK9tf0PFU", 965990257),
         false,
         S.d("r9PcNB5fDzZA7vaD+JV+DvtJsT/kdzdl9Y4xJumPPYDzwFoBILBNCx6IVIRaaEF5Nj++dyMB8rGtyRO7CL+M9TJR5n45f5fBOh0ZcQ==", -1006673441)
      );
      this.shownWhen(this.keepYOnUse, this.whenOn(this.keepY));
      this.tower = this.bool(
         S.d("juKdgDLI3JoOOC2AUsPVbQ==", 1464608795),
         S.d("0VUR1XVDPJj32A==", -465013768),
         false,
         S.d("Bu0m27BlgjtWp4aBk7mNZC6EpXnOSsUW162hCCrl+r2tpMVzGwVcqmOjO1MM8g4iUr43cfFndcIWgYP1", -1798898729)
      );
      this.multiPlace = this.bool(
         S.d("H60n2yJcaVs+4BiR2Apocw==", -1921691717),
         S.d("l+3f+VLdjrIqrw/XtIvzww7CISTPqg==", 1021532413),
         true,
         S.d("ju0ly1i4ffGo7jX8FkYd14ErKFRYG/xdBNMhs94hLGsSz+S3/akRYQqFjojg/vZrnD3X+f0CK/ODGZsjCHTD2pn/jnFPT+Zta7IDdVcjiJMdYWdA", 1485854495)
      );
      this.swing = this.bool(
         S.d("JnkqCV+mpwZrObkOPaI=", -1500870161),
         S.d("y5m88DMmI9Br6Q==", 559136537),
         true,
         S.d("SVU+9kcgSiwL/7hqYrQ4KxAMZmwf2NQIBZKqN62mRwKO4lZi1CkdobfrYgyx4Cx3OjIHbMFc6rVsXBrMSqqIoj+1tt2E4g==", -319320769)
      );
      this.autoSwitch = this.bool(
         S.d("KHd6Fekzvtw8fcFwmiQ=", 1526907872),
         S.d("A+0rnTJkqML3j/vgE5IVpcSHmgCUQw==", 1230090702),
         true,
         S.d("FTXN3ByKtRQE9XJaVNVSk5/1r52Kw/suymWrWn8o2qvmzpXuUt0yC5fzHPKGFbYixNxAfZ3j10EUTNWDC+n2LuprQZMV8QPb4P2wEZLfCNBodgUhaTluXAZwcan0Yw==", -888753535)
      );
      this.sprint = this.bool(
         S.d("WShEIEBC6BRxiGifpeefOg==", -1761883034),
         S.d("YnUtQP3sfxdoZRhk", -1718379859),
         false,
         S.d("c5JLGo0YVSUCliMA7bLBbDjW+5MAul6/GJrQsC7lmCp0xXig+oxBsQ8uGd7J7Dw+/Zzt/dNZbEFHNk4yIam/cwUYqvPzx3QfbKCMGfrmUaNxUiednlVzRg==", -590003297)
      );
      this.counter = this.bool(
         S.d("En1mmetABHtHcwy2jWI=", 560151011),
         S.d("jKiWczdCP7gf9fT6V/XTFrv5SebMFw==", 770355203),
         true,
         S.d("EH3kCI9doOh/vRZb0JDIiObY3ZCtDen3P7fQtNxZzWKhiAlNH1128jS6802s+4H3hekiRnjhsPWaFwTEUeucPKwaYv9dI0nN1pcJaS0lCVCOiwNsSJo=", -1238681238)
      );
      this.showTarget = this.bool(
         S.d("KGQJysf5wwRGgiargAY=", -2087366183),
         S.d("D2b3mCjpHpNOyrwTBxc3UHKoVFzxng==", 1317288632),
         true,
         S.d("WwcnMGSHMa2uo0dDNfZe/i9tXcV9/2mKo9il3p1hk/EcCDvGjP0+amADySBAJcFp9Et6fRp+iBIFZKtnBzeYhw==", 373814016)
      );
      this.glow = this.bool(
         S.d("H8sAZFStBO4EwC0gwco=", -1115293137),
         S.d("mFJ3L09oULU=", 1620460212),
         true,
         S.d("xTQ3AYiHzgTscJ85C/MbL4nrJ/ptPBVQaSVyTkY3iPiJT4gPEKvr1bFcGYY0gxQuY7punHC6w2KXFQ==", -437709210)
      );
   }

   @Override
   public String suffix() {
      return this.rotation.getString();
   }

   @Override
   protected void onEnable() {
      Minecraft var1 = Minecraft.m_20213497();
      this.startY = var1.f_28396371 != null ? C_45510667.m_80489169(var1.f_28396371.f_31030949) : 256;
      this.lastX = var1.f_28396371 != null ? var1.f_28396371.f_78826675 : 0.0;
      this.lastZ = var1.f_28396371 != null ? var1.f_28396371.f_97691941 : 0.0;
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
      Minecraft var2 = Minecraft.m_20213497();
      C_57778754 var3 = var2.f_28396371;
      if (var1.phase == TickEvent.Phase.START && var1.player == var3 && var3 != null && var2.f_26407825 != null) {
         boolean var4 = this.aiming;
         this.aiming = false;
         this.spot = null;
         this.placedThisTick = false;
         RotationManager var5 = RotationManager.get();
         if (this.on()
            && var2.f_70816363 == null
            && !Claims.blocked(this, Claims.Resource.LOOK)
            && !var3.f_77844715.f_86452611
            && Recovered_1g.count(var3) > 0
            && this.holdBlocks(var2, var3)) {
            this.returnLeft = 0;
            if (this.rotationDelay > 0) {
               this.rotationDelay--;
            }

            float var6 = var5.getSentYaw();
            float var7 = var5.getSentPitch();
            boolean var8 = moveKeys(var2);
            boolean var9 = var2.f_58088711.f_94470987.m_70603120();
            if (var3.f_47825615) {
               if (this.stage > 0) {
                  this.stage--;
               }

               if (this.stage == 0
                  && this.keepY.getBoolean()
                  && !var9
                  && (!this.keepYOnUse.getBoolean() || Mouse.isButtonDown(1) || var2.f_58088711.f_49149367.m_70603120())) {
                  this.stage = 1;
               }

               this.startY = C_45510667.m_80489169(var3.f_31030949);
            }

            int var10 = C_45510667.m_80489169(var3.f_31030949);
            int var11 = (this.stage > 0 ? Math.min(this.startY, var10) : var10) - 1;
            boolean var12 = var3.f_47825615 && var8 && hasHeadroom(var2, var3) && (this.stage > 0 || this.tower.getBoolean() && var9);
            boolean var13 = this.tellying && !var3.f_47825615;
            double var14 = var3.f_78826675 + (var3.f_78826675 - this.lastX);
            double var16 = var3.f_97691941 + (var3.f_97691941 - this.lastZ);
            double var18 = var3.f_31030949 + (var3.f_47825615 ? 0.0 : var3.f_35148123);
            this.lastX = var3.f_78826675;
            this.lastZ = var3.f_97691941;
            double var20 = var2.f_17639899.m_36718273();
            boolean var22 = false;
            Recovered_6.Target var23 = null;
            C_32594356 var24 = openSpot(var2, var3.f_78826675, var3.f_97691941, var11);
            if (var24 != null && this.rotationDelay <= 0 && !var12 && !var13 && var4) {
               C_24654288 var25 = Recovered_1g.trace(var2, var3.m_53162711(1.0F), var6, var7, var20);

               for (Recovered_6.Target var27 : locate(var2, var24, var3.f_78826675, var3.f_31030949, var3.f_97691941)) {
                  if (landsInside(var25, var27, 0.1)) {
                     var27.hit = var25.f_94083482;
                     var22 = this.place(var2, var3, var27);
                     var23 = var22 ? var27 : null;
                     break;
                  }
               }
            }

            if (var22 && this.multiPlace.getBoolean()) {
               C_32594356 var42 = new C_32594356(C_45510667.m_80489169(var14), var11, C_45510667.m_80489169(var16));
               if (Recovered_1g.open(var2, var42)) {
                  C_24654288 var44 = Recovered_1g.trace(var2, var3.m_53162711(1.0F), var6, var7, var20);
                  if (var44 != null
                     && var44.f_92820457 == C_25850426.f_13890456
                     && var42.equals(var44.m_76126067().m_39481470(var44.f_72698539))
                     && var44.f_72698539 != C_28786548.f_49145803) {
                     Recovered_6.Target var46 = new Recovered_6.Target(var44.m_76126067(), var44.f_72698539);
                     var46.hit = var44.f_94083482;
                     this.place(var2, var3, var46);
                  }
               }
            }

            C_94584382 var43 = var13 ? var3.m_53162711(1.0F) : new C_94584382(var14, var18 + var3.m_75246573(), var16);
            C_32594356 var45 = var13 ? var24 : openSpot(var2, var14, var16, var11);
            if (var45 == null && !var13) {
               var45 = openSpot(var2, var3.f_78826675, var3.f_97691941, var11);
            }

            String var47 = this.rotation.getString();
            float var28 = movementYaw(var2, var3);
            float var29 = near(var28 - 180.0F, var6);
            float var30 = diagonal(var28) ? var29 : near(var28 - 135.0F * ((var28 + 180.0F) % 90.0F < 45.0F ? 1.0F : -1.0F), var6);
            float var31 = S.d("qdLIP0MTd8NNxRbes4AFPOTI", -153411011).equals(var47) ? var29 : var30;
            if (!this.looked) {
               this.yaw = var31;
               this.pitch = 85.0F;
               this.looked = true;
            } else if (!this.found) {
               this.yaw = var31;
            }

            Recovered_6.Target var32 = null;
            if (var45 != null) {
               for (Recovered_6.Target var34 : var13
                  ? locate(var2, var45, var3.f_78826675, var3.f_31030949, var3.f_97691941)
                  : locate(var2, var45, var14, var18, var16)) {
                  var32 = this.aim(
                     var2, var34, var43, near(this.yaw, var6), this.pitch, S.d("fK9EaYF7/Xxm7NNaXIE=", -507094452).equals(var47) ? var28 : Float.NaN
                  );
                  if (var32 != null) {
                     break;
                  }
               }
            }

            boolean var48 = var23 != null && !this.tellying;
            if (var32 != null && var48 && !onFace(var3.m_53162711(1.0F), var32.yaw, var32.pitch, var20, var23)) {
               var32 = null;
            }

            if (var32 != null) {
               this.yaw = var32.yaw;
               this.pitch = var32.pitch;
               this.found = true;
               boolean var49 = var3.f_92990329 != null && (var3.f_92990329.f_81168741 != 0.0F || var3.f_92990329.f_54482307 != 0.0F);
               if (var49
                  && !S.d("m6HwjUvGrgu2psmfFPM=", -967244584).equals(var47)
                  && Math.abs(C_45510667.m_83449261(var31 - this.yaw)) < 90.0F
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

               var50 = var6 + C_45510667.m_83449261(var3.f_80130373 - var6) * (0.98F + this.random.nextFloat() * 0.01F);
               var35 = this.tellyPitch;
               this.rotationDelay = 3;
               this.tellying = true;
            } else if (this.tellying && (var3.f_35148123 > 0.0 || var3.f_31030949 > this.startY + 1)) {
               float var36 = C_45510667.m_83449261(var50 - var6);
               float var37 = this.rotationDelay >= 2 ? 90.0F + this.random.nextFloat() * 5.0F : 30.0F + this.random.nextFloat() * 5.0F;
               if (Math.abs(var36) > var37) {
                  var50 = var6 + C_45510667.m_08389758(var36, -var37, var37);
                  this.rotationDelay = Math.max(this.rotationDelay, 1);
               }
            } else if (var3.f_47825615) {
               this.tellying = false;
            }

            if (var32 != null && !var13 && !this.tellying && var3.f_47825615) {
               this.stepDrift();
               float var51 = near(var50 + this.driftYaw, var6);
               float var53 = AngleUtils.clampPitch(var35 + this.driftPitch);
               boolean var38 = landsInside(Recovered_1g.trace(var2, var43, var51, var53, var20), var32, 0.15)
                  && (!var48 || onFace(var3.m_53162711(1.0F), var51, var53, var20, var23));
               if (var38) {
                  var50 = var51;
                  var35 = var53;
               }
            }

            float var52 = var2.f_58088711.f_92231362;
            float var54 = AngleUtils.quantize(var50, var6, var52, true);
            float var55 = AngleUtils.clampPitch(AngleUtils.quantize(var35, var7, var52, false));
            if (var48 && !onFace(var3.m_53162711(1.0F), var54, var55, var20, var23)) {
               var54 = var6;
               var55 = var7;
            }

            if (var5.aim(this, 80, var54, var55, true)) {
               this.aiming = true;
               u.ensurePlaced();
               if (var13 && var24 != null && this.rotationDelay <= 0) {
                  C_24654288 var39 = Recovered_1g.trace(var2, var3.m_53162711(1.0F), var54, var55, var20);

                  for (Recovered_6.Target var41 : locate(var2, var24, var3.f_78826675, var3.f_31030949, var3.f_97691941)) {
                     if (landsInside(var39, var41, 0.1)) {
                        var41.hit = var39.f_94083482;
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

   private boolean holdBlocks(Minecraft var1, C_57778754 var2) {
      if (this.heldSlot >= 0 && var2.f_29439708.f_13682807 != this.heldSlot) {
         this.previousSlot = var2.f_29439708.f_13682807;
         var2.f_29439708.f_13682807 = this.heldSlot;
      }

      if (Recovered_1g.building(var2.m_68650840())) {
         this.heldSlot = var2.f_29439708.f_13682807;
         return true;
      } else {
         return !this.autoSwitch.getBoolean() ? false : Recovered_1g.biggestSlot(var2) >= 0;
      }
   }

   @SubscribeEvent
   public void onBuildTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      C_57778754 var3 = var2.f_28396371;
      if (var1.phase == TickEvent.Phase.END
         && this.on()
         && this.aiming
         && var3 != null
         && var2.f_26407825 != null
         && var2.f_70816363 == null
         && this.autoSwitch.getBoolean()) {
         if (this.swapArmed && this.placedThisTick) {
            this.switchToBlocks(var2, var3);
            this.swapArmed = false;
         }

         C_88708284 var4 = var3.m_68650840();
         if (Recovered_1g.building(var4)) {
            if (var4.f_60602012 <= 1) {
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

   private void switchToBlocks(Minecraft var1, C_57778754 var2) {
      int var3 = Recovered_1g.biggestSlot(var2);
      if (var3 >= 0 && var3 != var2.f_29439708.f_13682807) {
         if (this.previousSlot < 0) {
            this.previousSlot = var2.f_29439708.f_13682807;
         }

         var2.f_29439708.f_13682807 = var3;
         GameAccess.syncHeldItem(var1.f_17639899);
         this.heldSlot = var3;
      }
   }

   private static boolean onFace(C_94584382 var0, float var1, float var2, double var3, Recovered_6.Target var5) {
      float var6 = C_45510667.m_64246150(-var1 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var7 = C_45510667.m_61414107(-var1 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var8 = -C_45510667.m_64246150(-var2 * (float) (Math.PI / 180.0));
      float var9 = C_45510667.m_61414107(-var2 * (float) (Math.PI / 180.0));
      C_94584382 var10 = var0.m_88858529(var7 * var8 * var3, var9 * var3, var6 * var8 * var3);
      C_24654288 var11 = new C_82690114(var5.against, var5.against.m_78204897(1, 1, 1)).m_06512568(var0, var10);
      return var11 != null && var11.f_72698539 == var5.face && inside(var11.f_94083482, var5.against, var5.face, 0.1);
   }

   private static boolean landsInside(C_24654288 var0, Recovered_6.Target var1, double var2) {
      return Recovered_1g.hits(var0, var1.against, var1.face) && inside(var0.f_94083482, var1.against, var1.face, var2);
   }

   private static boolean inside(C_94584382 var0, C_32594356 var1, C_28786548 var2, double var3) {
      double var5 = var0.f_96140729 - var1.m_32364273();
      double var7 = var0.f_95060918 - var1.m_62825721();
      double var9 = var0.f_88390642 - var1.m_23514936();
      double var11;
      double var13;
      switch (var2.m_25426570()) {
         case f_01109032:
            var11 = var7;
            var13 = var9;
            break;
         case f_23042298:
            var11 = var5;
            var13 = var9;
            break;
         default:
            var11 = var5;
            var13 = var7;
      }

      return var11 >= var3 && var11 <= 1.0 - var3 && var13 >= var3 && var13 <= 1.0 - var3;
   }

   private static float movementYaw(Minecraft var0, C_57778754 var1) {
      float var2 = var1.f_80130373;
      float var3 = (var0.f_58088711.f_15607202.m_70603120() ? 1 : 0) - (var0.f_58088711.f_46759128.m_70603120() ? 1 : 0);
      float var4 = (var0.f_58088711.f_20678369.m_70603120() ? 1 : 0) - (var0.f_58088711.f_25268871.m_70603120() ? 1 : 0);
      if (var3 < 0.0F) {
         var2 += 180.0F;
      }

      float var5 = var3 < 0.0F ? -0.5F : (var3 > 0.0F ? 0.5F : 1.0F);
      if (var4 > 0.0F) {
         var2 -= 90.0F * var5;
      } else if (var4 < 0.0F) {
         var2 += 90.0F * var5;
      }

      return C_45510667.m_83449261(var2);
   }

   private static boolean moveKeys(Minecraft var0) {
      return var0.f_58088711.f_15607202.m_70603120() != var0.f_58088711.f_46759128.m_70603120()
         || var0.f_58088711.f_20678369.m_70603120() != var0.f_58088711.f_25268871.m_70603120();
   }

   private static boolean diagonal(float var0) {
      float var1 = Math.abs(var0 % 90.0F);
      return var1 > 20.0F && var1 < 70.0F;
   }

   private static float near(float var0, float var1) {
      return var1 + C_45510667.m_83449261(var0 - var1);
   }

   private static boolean hasHeadroom(Minecraft var0, C_57778754 var1) {
      return var0.f_26407825.m_96987242(var1, var1.m_41837471().m_64578311(0.0, 1.0, 0.0)).isEmpty();
   }

   private static C_32594356 openSpot(Minecraft var0, double var1, double var3, int var5) {
      C_32594356 var6 = new C_32594356(C_45510667.m_80489169(var1), var5, C_45510667.m_80489169(var3));
      return Recovered_1g.open(var0, var6) ? var6 : null;
   }

   private static List<Recovered_6.Target> locate(Minecraft var0, final C_32594356 var1, double var2, double var4, double var6) {
      double var8 = var0.f_17639899.m_36718273();
      ArrayList var10 = new ArrayList();

      for (int var11 = -4; var11 <= 4; var11++) {
         for (int var12 = -4; var12 <= 0; var12++) {
            for (int var13 = -4; var13 <= 4; var13++) {
               C_32594356 var14 = var1.m_78204897(var11, var12, var13);
               double var15 = var14.m_32364273() + 0.5 - var2;
               double var17 = var14.m_62825721() + 0.5 - var4;
               double var19 = var14.m_23514936() + 0.5 - var6;
               if (Recovered_1g.support(var0, var14) && !(Math.sqrt(var15 * var15 + var17 * var17 + var19 * var19) > var8)) {
                  for (C_28786548 var24 : C_28786548.values()) {
                     if (var24 != C_28786548.f_49145803 && Recovered_1g.open(var0, var14.m_39481470(var24))) {
                        var10.add(var14);
                        break;
                     }
                  }
               }
            }
         }
      }

      Collections.sort(
         var10,
         new Comparator<C_32594356>() {
            public int compare(C_32594356 var1x, C_32594356 var2x) {
               return Double.compare(
                  var1x.m_23389521(var1.m_32364273() + 0.5, var1.m_62825721() + 0.5, var1.m_23514936() + 0.5),
                  var2x.m_23389521(var1.m_32364273() + 0.5, var1.m_62825721() + 0.5, var1.m_23514936() + 0.5)
               );
            }
         }
      );
      ArrayList var25 = new ArrayList();

      for (C_32594356 var27 : var10) {
         C_28786548 var28 = bestFace(var27, var1);
         if (var28 != null) {
            var25.add(new Recovered_6.Target(var27, var28));
         }

         if (var25.size() >= 4) {
            break;
         }
      }

      return var25;
   }

   private static C_28786548 bestFace(C_32594356 var0, C_32594356 var1) {
      C_28786548 var2 = null;
      double var3 = 0.0;

      for (C_28786548 var8 : C_28786548.values()) {
         if (var8 != C_28786548.f_49145803) {
            C_32594356 var9 = var0.m_39481470(var8);
            if (var9.m_62825721() <= var1.m_62825721()) {
               double var10 = var9.m_23389521(var1.m_32364273() + 0.5, var1.m_62825721() + 0.5, var1.m_23514936() + 0.5);
               if (var2 == null || var10 < var3 || var10 == var3 && var8 == C_28786548.f_59813843) {
                  var2 = var8;
                  var3 = var10;
               }
            }
         }
      }

      return var2;
   }

   private Recovered_6.Target aim(Minecraft var1, Recovered_6.Target var2, C_94584382 var3, float var4, float var5, float var6) {
      if (!Float.isNaN(var6)) {
         Recovered_6.Target var7 = this.aimAt(var1, var2, var3, var4, var5, var6);
         if (var7 != null) {
            return var7;
         }
      }

      return this.aimAt(var1, var2, var3, var4, var5, Float.NaN);
   }

   private Recovered_6.Target aimAt(Minecraft var1, Recovered_6.Target var2, C_94584382 var3, float var4, float var5, float var6) {
      C_32594356 var7 = var2.against;
      C_28786548 var8 = var2.face;
      double[] var9 = INNER;
      double[] var10 = INNER;
      double[] var11 = INNER;
      switch (var8) {
         case f_85894169:
            var11 = new double[]{0.0};
            break;
         case f_69435489:
            var11 = new double[]{1.0};
            break;
         case f_22873477:
            var9 = new double[]{0.0};
            break;
         case f_13837784:
            var9 = new double[]{1.0};
            break;
         case f_59813843:
            var10 = new double[]{1.0};
            break;
         default:
            var10 = new double[]{0.0};
      }

      double var12 = var1.f_17639899.m_36718273();
      Recovered_6.Target var14 = null;
      float var15 = 0.0F;

      for (double var19 : var9) {
         for (double var24 : var10) {
            for (double var29 : var11) {
               float[] var31 = this.turn(
                  var7.m_32364273() + var19 - var3.f_96140729,
                  var7.m_62825721() + var24 - var3.f_95060918,
                  var7.m_23514936() + var29 - var3.f_88390642,
                  var4,
                  var5
               );
               if (!Float.isNaN(var6)) {
                  var31[0] = near(var6 + Math.round(C_45510667.m_83449261(var31[0] - var6) / 45.0F) * 45.0F, var4);
               }

               C_24654288 var32 = Recovered_1g.trace(var1, var3, var31[0], var31[1], var12);
               if (landsInside(var32, var2, 0.15)) {
                  float var33 = Math.abs(var31[0] - var4) + Math.abs(var31[1] - var5);
                  if (var14 == null || var33 < var15) {
                     var15 = var33;
                     var14 = new Recovered_6.Target(var7, var8);
                     var14.hit = var32.f_94083482;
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
      float var11 = C_45510667.m_83449261((float)(Math.atan2(var5, var1) * 180.0 / Math.PI) - 90.0F - var7);
      float var12 = C_45510667.m_83449261((float)(-Math.atan2(var3, var9) * 180.0 / Math.PI) - var8);
      var11 = Math.abs(var11) <= 1.0F ? 0.0F : var11 * this.share();
      var12 = Math.abs(var12) <= 1.0F ? 0.0F : var12 * this.share();
      return new float[]{grid(var7 + var11), grid(var8 + var12)};
   }

   private float share() {
      return 0.5F + 0.5F * (1.0F - C_45510667.m_08389758(this.random.nextFloat() * 0.2F - 0.1F, 0.0F, 1.0F));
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

   private boolean place(Minecraft var1, C_57778754 var2, Recovered_6.Target var3) {
      if (Recovered_1g.building(var2.m_68650840()) && Recovered_1g.open(var1, var3.against.m_39481470(var3.face))) {
         if (GameAccess.hittingBlock(var1.f_17639899)) {
            var1.f_17639899.m_43278352();
         }

         u.notePlacementLook(RotationManager.get().getYaw(), RotationManager.get().getPitch());
         if (!var1.f_17639899.m_10759796(var2, var1.f_26407825, var2.m_68650840(), var3.against, var3.face, var3.hit)) {
            return false;
         }

         if (this.swing.getBoolean()) {
            var2.m_68509015();
         } else {
            var1.m_55181026().m_43500316(new C_48895263());
         }

         PlaceWatch.placed(S.d("UZ0ygIxf8CR4QBb1FlEoQg==", -1855073560), var3.against.m_39481470(var3.face));
         Recovered_35.notePlacedBlock();
         this.placedThisTick = true;
         return true;
      } else {
         return false;
      }
   }

   private void turnBack(C_57778754 var1, RotationManager var2, boolean var3) {
      if (var3) {
         this.returnLeft = 3;
         this.restoreSlot(Minecraft.m_20213497());
      }

      if (this.returnLeft > 0 && !var2.takenOver(this)) {
         float var4 = var2.getSentYaw();
         float var5 = var2.getSentPitch();
         float var6 = 1.0F / this.returnLeft--;
         float var7 = var4 + (var1.f_80130373 - var4) * var6;
         float var8 = var5 + (var1.f_03549461 - var5) * var6;
         if (this.returnLeft > 0) {
            var2.aim(this, 10, var7, var8, true);
         }
      } else {
         this.returnLeft = 0;
      }
   }

   private void restoreSlot(Minecraft var1) {
      if (this.previousSlot >= 0 && var1.f_28396371 != null) {
         var1.f_28396371.f_29439708.f_13682807 = this.previousSlot;
         GameAccess.syncHeldItem(var1.f_17639899);
      }

      this.previousSlot = -1;
      this.heldSlot = -1;
   }

   @Override
   protected void onInput(C_54206210 var1) {
      C_57778754 var2 = Minecraft.m_20213497().f_28396371;
      if (var2 != null && this.aiming && this.stage > 0 && var2.f_47825615 && (var1.f_81168741 != 0.0F || var1.f_54482307 != 0.0F)) {
         var1.f_92317429 = true;
      }
   }

   @Override
   protected void onPreMove(C_57778754 var1) {
      if (this.aiming && !this.sprint.getBoolean() && !this.tellying && var1.m_27780286()) {
         var1.m_48388745(false);
      }
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      C_32594356 var2 = this.spot;
      if (this.on() && this.showTarget.getBoolean() && var2 != null) {
         C_82690114 var3 = WorldDraw.relative(new C_82690114(var2, var2.m_78204897(1, 1, 1)));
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
      Minecraft var2 = Minecraft.m_20213497();
      if (var2.f_28396371 != null && !var2.f_58088711.f_06955029) {
         this.blocks.draw(var2, var1.resolution, this.on() && this.counter.getBoolean(), this.glow.getBoolean());
      }
   }

   @Override
   protected void onDisable() {
      this.spot = null;
      this.restoreSlot(Minecraft.m_20213497());
   }

   private static final class Target {
      final C_32594356 against;
      final C_28786548 face;
      C_94584382 hit;
      float yaw;
      float pitch;

      Target(C_32594356 var1, C_28786548 var2) {
         this.against = var1;
         this.face = var2;
      }

      C_32594356 spot() {
         return this.against.m_39481470(this.face);
      }
   }
}
