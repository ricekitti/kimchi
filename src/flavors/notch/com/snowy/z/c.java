package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.module.Mods;
import com.snowy.rotation.AngleUtils;
import com.snowy.rotation.RotationManager;
import com.snowy.util.Claims;
import com.snowy.util.GameAccess;
import com.snowy.util.Knockback;
import com.snowy.util.PlaceWatch;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.lwjgl.input.Mouse;

public final class c {
   public static final String CAT = S.d("2dlRaom8UAUrXzZyKyFHKpxYwRvHGzJy", 952000206);
   private static final double REACH = 4.5;
   private static final double[] POINTS = new double[]{0.5, 0.35, 0.65};
   private static final cq[] SIDES = new cq[]{cq.c, cq.d, cq.e, cq.f};
   private static c instance;
   private final Property enabled;
   private final Property fov;
   private final Property maxRotationSpeed;
   private final Property minimumFall;
   private final Property ladder;
   private final Property swapSlot;
   private final Property holdingBlocks;
   private final Property damaged;
   private final Property inAir;
   private final Property holdingRightClick;
   private final Property instantOnJump;
   private final Property simulateFuture;
   private final Property debug;
   private c.Placement target;
   private boolean clutching;
   private boolean returning;
   private boolean turnedAway;
   private static final int SNAPBACK_DELAY = 2;
   private static final int SNAPBACK_DURATION = 2;
   private int delayLeft;
   private int returnLeft;
   private int clutchPhaseLeft;
   private static final int CLUTCH_PHASE_TICKS = 10;
   private boolean placedThisTick;
   private int placed;
   private int placedTick = -1000;
   private cj lastPlaced;
   private cj lastAgainst;
   private boolean damagedInAir;
   private int knockbackTicks;
   private boolean knockbackAirborne;
   private int previousHurtTime;
   private boolean wasInAir;
   private int previousSlot = -1;
   private int useCooldown;
   private int useCooldownTick = -1;
   private boolean clutchingLastTick;
   private int tickId;
   private int lastUserRmbTick = -1000;
   private boolean returningLastTick;
   private boolean holdClicks;
   private int steerTick = -1000;
   private cj steerSpot;
   private static final int KNOCKBACK_TICKS = 30;
   private static final int AIM_OUT = 5;
   private static final int AIM_DOWN = 4;
   private static final double GRID_STEP = 0.2;
   private static final double INSET = 0.05;
   private static final double HALF_WIDTH = 0.3;
   private static final int RESCUE_TICKS = 14;
   private static final int RESCUE_BUILD_TICKS = 6;
   private static final int RESCUE_BLOCKS = 4;
   private static final int RESCUE_RANGE = 6;
   private static final double LADDER_DEPTH = 0.125;

   public c(Configuration var1) {
      Claims.register(this, 95, new Claims.Holder() {
         @Override
         public boolean holds(Claims.Resource var1) {
            return var1 == Claims.Resource.CLICKS ? c.this.clutching || c.this.returning : c.this.clutching;
         }
      });
      instance = this;

      for (String var5 : new String[]{
         S.d("7+Ic+35hrrzDDw==", -410493860),
         S.d("12nSRQh7eWolLs6Sc7qqvmyy9LtfWUOx2woNg7lrDIM=", 375281338),
         S.d("nSwV3z7pQsz9M+dfSkrU1p4yVXc=", 1061796896),
         S.d("DQkKEYNBUmphiSjt5rVb3CziPiN6vgzNHCg=", -1524543557),
         S.d("AvBd5AhtXltOYsR8H6FuDFWXXsw=", 1214960034),
         S.d("l9nkGTQEJ6jP96kCn0YfRLImbuQDDA==", -1830483975),
         S.d("tCnOS4FDNtOWzYJqUKoTbrpJ7Wn1sqGkGTIE4A==", -2044219917),
         S.d("8Uql/Qfe68mKst55T/cvFGO+C86ADUoFq54n0UHV4zlCZA==", 240038804),
         S.d("iTsQiv5QrfyQfH+7ofEgvQWj30zPwUZN1sE3CsgypaCYiymm6F8=", 1602288325),
         S.d("pmg1FhRTmFrFsHNC5zIGBgMr4e8IbQ==", -1359337074),
         S.d("zwrHrN8jRf8tooF6dQdXsWCMNzYxipg3hZY=", 723625663),
         S.d("B+6Ma/W93GjJbanpU61AShGf", -1703130193),
         S.d("12LDwaqiDulmxPa/kGuwTunXkUSskbv14Cl6mQ==", -1352001915),
         S.d("zp1D6mCn+IP2fxIrCoY+a6KV0C0gwAWYPEYds9HenvlG9DoFo2c=", -1403338649),
         S.d("jl9kbK4HumNh6eIpRDcWI+5bPuv7gv3go8s=", 1349343494),
         S.d("2l+hXRg7B7b3oUQ19PefWvgMWeQ=", 1773526057),
         S.d("SI0k/Znx9GG9RwreLEQUaRpG0L6fNrsW", 1018356237),
         S.d("iAApocy7QqgmzMdge8tJS4zVADCOCX6xrTyijIw9jY8ZarQa2VYZQ5DI", 700638985),
         S.d("DqRT/t6WryVXkQ==", 791776301),
         S.d("fun3mMU/seOcorBdv7DjMA==", 691465386),
         S.d("HyBbK+GYr6CJB8EAYzSl6NqvYYUVTTQ1kQOX84HyMJUxqTUIj2A=", -1695372424),
         S.d("WWynPQKTZCmv6vmx13+dt7i94blRYboj4cR58f42R+1iBQiT", 1621182401),
         S.d("iZNrhFxbnDfY3tkOc8nlkvM5mvQ=", 1554767014),
         S.d("rw2RJohcSIBruHBEwp2ch9fSikZTwu7DpAOk75jPVlGJuFKKcmE=", -934416459),
         S.d("5tjWPqO0yS1XQM7n0N4GTt2a81Zcv/HBNrI=", 541624471),
         S.d("9j9PsXNlV09xcOOBSZr//tfxM5XcK0w6cEMpbEYzUs2B+A==", 88835615),
         S.d("DOROtU09uMffPboOT/PRO/RvE1A=", 640670289),
         S.d("c5VqU4rYTvEFXQl5c+LvVpIb6IMTmO6QAyNSMElrlhM4Rw==", -1787163840),
         S.d("Pp/+9CklkYg1q5A11YAKFcRlWEsSXtPKhz1z45AidnC6ElQl", 1303295473),
         S.d("OXid9RBKq3DtbHgDQiLak/zbhT6QDczz9M/hKHWP", -1450488924),
         S.d("Oh2feIegi+CXf+tI56yE1pt8Xcc3+tMoqPLEyZSl3ALSs+6p", 244263199),
         S.d("AgEh2HeVXicNNxQHrTXUsfgDPDK25ZBFchO2ZMOwSuH7TjCA88UxjB0+", -2143005049)
      }) {
         var1.getCategory(S.d("GXcFaFyAtcGBkTyWAUjlZrTXBaSNSUmQ", -579444214)).remove(var5);
      }

      this.enabled = var1.get(
         S.d("j4+SWgZpfjaKAA8A7nIEKu9ZweYnJ4cI", 2057497530),
         S.d("WGUiA1PWzwZslxh//4I=", -1638889480),
         false,
         S.d("7RME/qI1gqNqfjZpVY/tFY4LYODlR3lfBa3whV3Ip+DMsX99oFaSplfoTlpovcSe0orVOKgWv1A6/BiObxR+6hG1hsSC95YHMGm63vxx", 1125032220)
      );
      this.fov = var1.get(
         S.d("9W0xw90GnN7MrRFx/Ww28XlXvg9ieONC", 899573992),
         S.d("pg/wIv8/", 845402852),
         360,
         S.d(
            "haloUKZ8HqYZNplssWnKE/eEvDevPEG+xEq1O8Bot8mXStZ53FGlcX8sxpGJb3ged5X8lJlPocRakLf4ttXb9BI+I6eGocsXkTF8ygj6kf4Q2d4iIaW99mq1Nq5sCiaJxoF16XTFhIZ+WBAd4/lA5RCo/HQ4XcAxX7cGcZjMxs8PYxiRe9J6YKKaPez9Kcj28fSmF7o/tQnfn8LgvwSPjzxmTyE7qIMMzg2uERrAsJEx0lCVfcV8te1JFykXgI6VpxvCCv6crfVneaI17aF3bRTFqBpqSWGTQfHL5Ba7",
            -837426722
         ),
         1,
         360
      );
      this.maxRotationSpeed = var1.get(
         S.d("4o7SjqQvWO71VER9dA1a2LURECw+gTHF", 1763645250),
         S.d("UzdcUXxxXKIBY6ifHG/jmJ/7ppTbh6M1/vVNBBnAz216vwfN", -975453230),
         180,
         S.d("wnKxvJtXprV7kfZ8jWKGNRcbTx9j9tzpFhOs1oKJbCQ+oEdlD9PIIIaZFgcCqFTkjsFujJu9Pw3+/0peQ5CHLoQhMqs=", -1243597515),
         1,
         180
      );
      this.minimumFall = var1.get(
         S.d("gdDifiHSw7hy8xw5X8Cst2DEMXCpmLPN", -1511010990),
         S.d("c1GN76nU8/LRUJ0UJ4MYusBxi1pUrGQT", 1372673916),
         4,
         S.d(
            "ZCc31H6n1iHYILzuZz0eQDIOazCds9FjnMICSjr0Mj59dpuio2n4XXs+MPBm8SHuoQBDeDXwX+KTnYnJYhBzBwooJe+W+21ItczhSElnY8ggGqiVTa4w9zgrOr3l/ad1TUKKHi0kUPrwehq7",
            -1185762982
         ),
         1,
         20
      );
      this.ladder = var1.get(
         S.d("hSsj5hqaw584qr2qsaADQr6jtRZwb2gK", 1994698758),
         S.d("OoAEna6/JYIbae7l", 794762742),
         false,
         S.d(
            "nHRUAtQNe7FeGI8/ONJm7zHn/0HMC2QWOQu6/e3DXtoHVLBXdXjP5vUasUKe82UHDyFI4TxpKKbFvXeaPNZR6N3KieB0GO9XWmBr0uhn3TeXoh4UI5bFC/UfEdE3wPyOMjVRpU1Wz4rzrws+L5wDCVN1so+Hm2xgwQ3hQ65yGmaBDs3uu+cuNhW1TbR6ytTcJC8GoBY+IFHgDMoLAdYjJ89txprjxBIWGxNqVb4EVmpF+KX+B0gtWqhZyP3GML/laMHLBBRT4oIGjzUc3RinzX8QeHZMqoagPhvZ5E5Hv8FVEJcBM+L+qqkh",
            524995936
         )
      );
      this.swapSlot = var1.get(
         S.d("5BRLCpSzL0G/THbdxO8xPnogvgEfE34n", 913037726),
         S.d("VUgUEVRMoKno1vn1X0HXbarc", -2030185758),
         true,
         S.d("QDGIwZkGGsoR9wJI9jYkb+PJyGNL105wFhPgCqlgGRUKrEdKhXssyus+xANfkNLp1yG7b4dRnEta9EdtdEs/leWxR8Ro6euduIuvd+pOa7HR6wSmdw46843Sj9tFJg==", 1621847155)
      );
      this.holdingBlocks = var1.get(
         S.d("GNSSWvVLyiop4xkhNKUYWIaf6Bjssfxx", -1499896400),
         S.d("gfTRPwekMAKXp5Wdj69mWvRPdGIhQywIHG3Fhg==", -1943997750),
         true,
         S.d("m2opZg+tvqOLilqvuwbavgiKjpky6UjGuJItEyemZrRPuTFSTCFeOcELAwvvYmQN+eWRPCIhtCFNlvi/tnXd76UDIg5ssj0mUqFoFoXwwHpJT1QslheAN41oGXQ=", -560413755)
      );
      this.damaged = var1.get(
         S.d("LbdSEcooneznIP6nmMF91+WpYk3RIGsU", 826259612),
         S.d("VbsB0jjl100QGmXBgFY=", 100724650),
         false,
         S.d("Dna3q5qdqAOUb4WZZ7JI1bys/Y6N1ddxc7sqGfT5YJGhh3Q6rhspdEhVWPWOKFq4qvfk19BiJ9g=", 1204857312)
      );
      this.inAir = var1.get(
         S.d("dkhRKe2XkAv7fNROHQSHjHXloh/lHdHD", -1743949178),
         S.d("9LXHfmG2k3REnOAw", -299071021),
         true,
         S.d("GHVTeG2WCgwLHfMdZpKnYRsREurshCDoBxKtfNXEx2tBdHy0GLapXD4Z0Eo=", 497860510)
      );
      this.holdingRightClick = var1.get(
         S.d("0hX2/miEPoNax/YeGcmpjtP6SXNZTQP1", 1768018875),
         S.d("8HG20kq9HjqQ5pQoBtIUz2qCm8dMTlHZNIndwz67eSGlB6teFYc=", 1750339472),
         false,
         S.d("Bah3yjc/MURHmzlOqJl4etdeWDFgXjq6LYigwZYBklgmlgx84snUj/5BG7UkZTsy/Zh6fQbyXiTxGc4lZ9V7qg==", 771830187)
      );
      this.instantOnJump = var1.get(
         S.d("RDbQQnLYG16dM1gAGjBwzLNJhm3j+vOv", 1010853569),
         S.d("xoflbcGLZ6JAmU5ojnQ8To+oW9lAEQxxZU4e3bTE", 830089808),
         true,
         S.d(
            "HYygEt1UfFH2TTb1r71QPhIKyj7N5bdTY3BwD9tKfC1KKNH3sm8pvYAideL6yoUb3hq6CgcqGLvw0fMjQATb9gEDPEFOF8IsP7SvgsXrDxeeOdLSaGE0JweJ2HRfH8+4qneir+i1M2IX8aHUQyVwGzBDwZv1ISXZQt6bl8yqrOpke426MzJvdnFNay2g+HzDkManzs3Jdsflk8KJyjAkw+5Isz6MkcMaN+oRcKAnE3sJq7kpBM+XRbYcRNch9dmaqhXV1sF7W2XbcVK6KpIQG000WRP5G0i4+Km/1Fpe1kH3j5OxZGkpP3Flzo3NpvALYIC1OzrTuZJI5/PHGhhWzdQof1hK18X/WkJCtuulgZGLHStMxpIHRUlezFChkApLjOJFH0D/zy5RwgoVssIkuDUEqRY/RDGMjnskshe0UjvJ+XR5ypPZM8I42JRvPmTo6iyZ1agh+dA6eLSuBmlrurAXw3/sbYQ487eSdUFKcyUg1+FLctzR2KQkSY9GBaZ1ufWkfnt/QaxxSUcwQ1QLft1KBo6wyxL9slAk7g==",
            219068888
         )
      );
      this.simulateFuture = var1.get(
         S.d("5MZTWngMDV4gDOin7SXBnhogEPxCXwbL", 1378096335),
         S.d("W93KRC3Q9tTX8oRhabJeyXmpIKDLXQuN1DdyAiJZjK6gTc25VQDjxNWylPiySwk/", 1830523969),
         true,
         S.d(
            "wXSu/45ggl9IQi8yiT+ajmatl5yAwwxk6OR9qyvJR/YYO8JCn9nsNprAGXflYkgNQ9HqpBDJuT2Ifsayu39j5IPhwOo+jPX+fkCEPMY6We0A/5nyXlIqz0J51y3bhSo24JO9ckaxyOXWmJPyVGe6nBlY6murHrDJGb00WDPrpE5KjmxoETBV1tnPuF573TO04BQ=",
            1192041015
         )
      );
      var1.getCategory(S.d("jP8qWrt4qx88z+PmowLUQFHABoptoTId", -2069129206)).remove(S.d("6tDP0duiffTUOA==", 1676418593));
      this.debug = Property.alwaysOff(S.d("jmpB+p/3ylqtEw==", -690850919));
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property fovProp() {
      return this.fov;
   }

   public Property maxRotationSpeedProp() {
      return this.maxRotationSpeed;
   }

   public Property minimumFallProp() {
      return this.minimumFall;
   }

   public Property ladderProp() {
      return this.ladder;
   }

   public Property swapSlotProp() {
      return this.swapSlot;
   }

   public Property holdingBlocksProp() {
      return this.holdingBlocks;
   }

   public Property damagedProp() {
      return this.damaged;
   }

   public Property inAirProp() {
      return this.inAir;
   }

   public Property holdingRightClickProp() {
      return this.holdingRightClick;
   }

   public Property instantOnJumpProp() {
      return this.instantOnJump;
   }

   public Property simulateFutureProp() {
      return this.simulateFuture;
   }

   public Property debugProp() {
      return this.debug;
   }

   public static boolean isRotating() {
      c var0 = instance;
      return var0 != null && (var0.clutching || var0.returning);
   }

   public static boolean holdsClicks() {
      c var0 = instance;
      return var0 != null && var0.holdClicks;
   }

   public static boolean blocksLeftClick() {
      c var0 = instance;
      ave var1 = ave.A();
      return var0 != null && var0.clutching && var1.h != null && !var1.h.C;
   }

   public static void steerPlacement(ave var0) {
      c var1 = instance;
      if (var1 != null && var1.clutching && var0.h != null) {
         c.Placement var2 = var1.target;
         if (var2 != null && var2.point != null) {
            var0.s = new auh(var2.point, var2.face, var2.against);
            var1.steerTick = var1.tickId;
            var1.steerSpot = var2.spot();
         }
      }
   }

   public static boolean forcesLook() {
      c var0 = instance;
      return var0 != null && (var0.clutching || var0.returning) && RotationManager.get().isOwner(var0);
   }

   @SubscribeEvent
   public void onClutchTickStart(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.START) {
         this.tickId++;
         this.clutchingLastTick = this.clutching;
         this.returningLastTick = this.returning;
         this.placedThisTick = false;
         this.holdClicks = this.clutching || this.returning || this.tickId - this.placedTick <= 1;
      } else if (var1.phase == TickEvent.Phase.END && this.lastUserRmbTick == this.tickId && RotationManager.get().spoofedLastPacket()) {
         ave var2 = ave.A();
         float var3 = var2.h != null ? var2.h.y : 0.0F;
         float var4 = var2.h != null ? var2.h.z : 0.0F;
         chat(
            String.format(
               S.d(
                  "fMLyCbMKME/Q97NwT5M4eDcJQJUJYMvStLW1FEMxtOSFTMP20z1WfOKACWubVDYEUn5+X40pT/aDpvoDm15DJfY+cK5yM1E0cd+8mmqSv8UGimQ7jYW83mCgfL6LeLAPh1jKgX/ZGSzdm0so589uivYcO9lJ0S9BO/BWtiAwgHAl8kaPcrYUD8YCI9Fj+12NeCg61A==",
                  -489986967
               ),
               this.tickId,
               RotationManager.get().getSentYaw(),
               RotationManager.get().getSentPitch(),
               var3,
               var4
            )
         );
      }
   }

   public static void noteLagback(Object var0) {
      c var1 = instance;
      if (var1 != null && var1.debug.getBoolean() && var0 instanceof fi) {
         ave var2 = ave.A();
         bew var3 = var2.h;
         if (var3 != null) {
            fi var4 = (fi)var0;
            double var5 = var4.a() - var3.s;
            double var7 = var4.b() - var3.t;
            double var9 = var4.c() - var3.u;
            double var11 = Math.sqrt(var5 * var5 + var7 * var7 + var9 * var9);
            double var13 = Math.sqrt(var4.a() * var4.a() + var4.b() * var4.b() + var4.c() * var4.c());
            double var15 = Math.min(var11, var13);
            if (!(var15 < 0.3)) {
               chat(
                  String.format(
                     S.d(
                        "ui6v3McVewtUddmZZBmDn45ZZbdvaO7Fg+9RtNfhIqxeLpWWaceut+MbDIhoJc1a66Cb98wNumIxXAmX6IB1VzHHAkV4ZXsV+zTRkf7N6byvspcxH+TXCBebt+At+ld24c2QZqRTAYnkd1jtK6k06BAWy1fddhVfr0f/VlD6Zv967DeMi5rAhqoTCpupzay3uNk/QbKxnwLlBfGktERMa9VUcAs4sBx6d5mf1VQ7OrtE/UUjQjNXhJI1",
                        -252522235
                     ),
                     var1.tickId,
                     var15,
                     var1.placedTick,
                     var1.tickId - var1.placedTick,
                     var1.clutching,
                     var1.returning,
                     var3.w,
                     var3.C
                  )
               );
            }
         }
      }
   }

   public static void noteBlockChange(Object var0) {
      c var1 = instance;
      if (var1 != null && var1.debug.getBoolean()) {
         ave var2 = ave.A();
         if (var2.h != null && var1.tickId - var1.placedTick <= 20) {
            if (var0 instanceof fv) {
               fv var3 = (fv)var0;
               var1.logBlockChange(var2, var3.b(), var3.a());
            } else if (var0 instanceof fz) {
               fz var9 = (fz)var0;
               fz.a[] var4 = var9.a();
               if (var4 != null) {
                  for (fz.a var8 : var4) {
                     var1.logBlockChange(var2, var8.a(), var8.c());
                  }
               }
            }
         }
      }
   }

   private void logBlockChange(ave var1, cj var2, alz var3) {
      bew var4 = var1.h;
      double var5 = var4.s - (var2.n() + 0.5);
      double var7 = var4.t - (var2.o() + 0.5);
      double var9 = var4.u - (var2.p() + 0.5);
      double var11 = Math.sqrt(var5 * var5 + var7 * var7 + var9 * var9);
      boolean var13 = var3 == null || var3.c() == afi.a;
      boolean var14 = var2.equals(this.lastPlaced);
      if (var14 || var13 && var11 <= 4.0) {
         chat(
            String.format(
               S.d(
                  "lhONvJWqHm+DgnVeJWnvXLc/VpYSPR9VZM3dMKjypX9JRCNrW8eW4V8zIn0//2EC/p2NfHpCKGD2nliRWoiJdfYcZ/lLfhJroQwPFWh4Eck8+FxQJLPlXPyGCCVtOGfy2wIR4EQdVdOsxdfMxQT4o7ZHv46M1x6EvdOHc/nb176v0Bdxkhth5mShkdo=",
                  -1153712090
               ),
               this.tickId,
               var2,
               var13,
               var14,
               var11,
               this.tickId - this.placedTick
            )
         );
      }
   }

   public static void noteUserRightClick() {
      c var0 = instance;
      if (var0 != null) {
         var0.lastUserRmbTick = var0.tickId;
         if (var0.debug.getBoolean()) {
            ave var1 = ave.A();
            bew var2 = var1.h;
            RotationManager var3 = RotationManager.get();
            chat(
               String.format(
                  S.d(
                     "PFLxy18EpB123OWoh6LP5O6Yoa7Jsebos3gwWg7wyeTBY/s1Guyd7r0nYe4ujSu1CSxc5qUaqkuy2WTg54LWo2rD17CaqzINRNFLtC9IgTHeHkN1MstNsmdTEc2SWyQTnfa4nKU72QDHQRaFjZFZgmOwuUWiccOnGco1RXBFxQHmxZwXCK6OqKuhenrqMN5wORp+TlahqB2HHjQzBIa0k7ia/vGUDQGHay20xiITwi6hapgHVeVvTDsqM8t5WXqfDkcMxhE1+GYNfPckI4lMm7CoBlTsiGGpJr9O54nqrqLFYL1LT0Bc7gE+p52abWwbrk+TX8TSFg3Brp6EEbK5puLm9ci0VxVFS/1QmZQ3My6POCmE",
                     -291693531
                  ),
                  var0.tickId,
                  var0.clutching,
                  var0.returning,
                  var0.steerTick == var0.tickId,
                  describeMouseOver(),
                  var2 != null && var2.C,
                  var2 != null ? var2.w : 0.0,
                  var1.t.ac.d(),
                  var3.spoofedLastPacket(),
                  var3.getSentYaw(),
                  var3.getSentPitch(),
                  var2 != null ? var2.y : 0.0F,
                  var2 != null ? var2.z : 0.0F
               )
            );
         }
      }
   }

   public static void noteRightClickBlocked(String var0) {
      c var1 = instance;
      if (var1 != null && var1.debug.getBoolean()) {
         chat(
            String.format(
               S.d(
                  "f0VQxYGaG7MknlKNKnZI8UEZ8dsYW8fPE77oPzML16KYS9Jt+C5EEz9H0lfuS52u5dJCh/ymhV6htrrISCIAaa9btiq6vsHYJhuB2nlHEekoY0ditH/Ha0Ui0ni3lzLJsiixITDoNtQlWSoaQKf1frhSU4A=",
                  138713163
               ),
               var1.tickId,
               var0,
               var1.clutching,
               var1.returning,
               var1.target != null ? var1.target.spot() : S.d("Rv4Ox0dEe0c=", -241756278)
            )
         );
      }
   }

   private static void log(String var0) {
      System.out.println(S.d("JVSpeY0W3R18MLY8w9QdSUVvudAb7HOP/8v+OQ==", 1300244640) + var0);
   }

   private static void chat(String var0) {
      c var1 = instance;
      if (var1 != null && var1.debug.getBoolean()) {
         System.out.println(S.d("amEf42mQWOTlUC2/3Jjh59mCiYiQRPGOJLM4qQ==", 915793400) + var0);
         ave var2 = ave.A();
         if (var2.h != null) {
            var2.h.a(new fa(S.d("SNGTKT2krQSkaR/X+N44Kaw0Jg1+Ko/7ZC4=", -1843942933) + var0));
         }
      }
   }

   private static String describeMouseOver() {
      auh var0 = ave.A().s;
      if (var0 == null) {
         return S.d("nLUlG6rj7Jw=", -90784465);
      } else {
         return var0.a != auh.a.b ? String.valueOf(var0.a) : var0.a() + S.d("dHY=", -1124234628) + var0.b;
      }
   }

   public static boolean placedThisTick() {
      c var0 = instance;
      return var0 != null && var0.placedThisTick;
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      ave var2 = ave.A();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.h && var2.f != null) {
         bew var3 = var2.h;
         this.noteKnockback(var3);
         this.clutching = false;
         this.returning = false;
         if (this.enabled.getBoolean()
            && var2.m == null
            && !Recovered_2g.isFrozen()
            && !Claims.blocked(this, Claims.Resource.LOOK)
            && !Claims.blocked(this, Claims.Resource.SLOT)
            && !Mods.on(Recovered_5.class)) {
            float var4 = RotationManager.get().getSentYaw();
            float var5 = RotationManager.get().getSentPitch();
            if (!this.canStart(var2)) {
               this.target = null;
               this.afterClutch(var2, var3);
            } else {
               c.Placement var6 = blockCount(var3) > 0 ? this.clutchAim(var2, var4, var5) : null;
               if (this.ladder.getBoolean() && ladderSlot(var3) >= 0 && !this.catchesFall(var3, var6)) {
                  c.Placement var7 = this.rescue(var2, var4, var5);
                  if (var7 != null) {
                     var6 = var7;
                  }
               }

               if (var6 == null) {
                  this.target = null;
                  this.afterClutch(var2, var3);
               } else if (!this.clutchingLastTick && this.lastUserRmbTick == this.tickId) {
                  this.target = null;
                  if (this.debug.getBoolean()) {
                     chat(
                        String.format(
                           S.d(
                              "6/4cYj3gZgskWZ61um8HHbIYydlt5MF8keRxR0FoxUp7CvZnfEvd5i6BApPhPS3XQX/Ad7SQk7VdgqyBRKdfLujgrpRBxyqYCA7UR7l0Ps4TqbOTXngwCtUPmnvcmQRMbtYetviEsDQ=",
                              566736877
                           ),
                           this.tickId
                        )
                     );
                  }
               } else {
                  this.target = this.step(var2, var6, var4, var5);
                  this.clutching = true;
                  this.turnedAway = true;
                  this.delayLeft = 0;
                  this.returnLeft = 0;
                  if (!RotationManager.get().aim(this, 95, this.target.yaw, this.target.pitch, true)) {
                     this.target = null;
                     this.clutching = false;
                  } else {
                     s.ensurePlaced();
                     this.clutchPhaseLeft = 10;
                     if (!this.target.hold) {
                        if (!this.target.onIt) {
                           if (this.debug.getBoolean()) {
                              chat(
                                 String.format(
                                    S.d(
                                       "poC884lZmqoM322AxDecizr3TsAeSgWCj35e9aHe5tXgVur6INPQNZTfOL+a5TtpElLluyn7jU1k5bhSfcUQ9CNmUdwvJlNkZfXQxuCab1YkrP+3pcypIPze0e9FCtonjY0RXVN7NJi0VA==",
                                       2023762056
                                    ),
                                    this.tickId,
                                    this.target.spot(),
                                    this.clutchingLastTick,
                                    this.returningLastTick
                                 )
                              );
                           }
                        } else if (var3.C && var2.t.ac.d()) {
                           if (this.debug.getBoolean()) {
                              chat(
                                 String.format(
                                    S.d(
                                       "CUg0bvIwCRer6A6mVhQfAlHU4QHqCbbFhQrt74mQ5646Kza+kF5VQlmyoESNUiwR7eZJFbg2o1X8CPbJlciuQczpjHHgdK0lM1FjyJyhdASpoAu4q5woXH3uRM7F20OfrUcZsdnwrfy+7g7Z6sOxVIiRGzWOnasbV88ONi0J",
                                       -995721063
                                    ),
                                    this.tickId,
                                    this.target.spot(),
                                    var3.w
                                 )
                              );
                           }
                        } else {
                           this.place(var2, this.target);
                        }
                     }
                  }
               }
            }
         } else {
            this.target = null;
         }
      }
   }

   private void afterClutch(ave var1, bew var2) {
      if (this.clutchPhaseLeft > 0) {
         this.clutchPhaseLeft--;
      }

      if (this.turnedAway) {
         this.turnedAway = false;
         this.delayLeft = 2;
         this.returnLeft = 2;
      }

      if (this.delayLeft > 0 || this.returnLeft > 0) {
         RotationManager var3 = RotationManager.get();
         if (var3.takenOver(this)) {
            this.delayLeft = 0;
            this.returnLeft = 0;
         } else if (this.instantOnJump.getBoolean() && var2.C && this.clutchPhaseLeft > 0 && Recovered_3n.physicallyDown(var1.t.ac.i())) {
            if (var3.aim(this, 10, var3.getSentYaw(), var3.getSentPitch(), true)) {
               this.returning = true;
               s.ensurePlaced();
            }

            if (this.debug.getBoolean()) {
               chat(
                  String.format(
                     S.d(
                        "8kKW0grjjyG/3JdMJkYQti1u3mRjkoeZCUcaeUagayglLLS7o7TzjNVvxEHInnH9jLlm9AGo9KqtZSiVap522fmUM5NNKVNxbNRX7Ya+dNBqHSLw+mS0yn3Sy3zl8pdkvzxYr4aiPX/vzl0NNxk=",
                        1534829038
                     ),
                     this.tickId,
                     var3.getSentYaw(),
                     var3.getSentPitch(),
                     var2.C,
                     this.placedTick
                  )
               );
            }
         } else {
            float var4 = var3.getSentYaw();
            float var5 = var3.getSentPitch();
            if (this.delayLeft > 0) {
               this.delayLeft--;
               if (var3.aim(this, 10, var4, var5, true)) {
                  this.returning = true;
                  s.ensurePlaced();
               }
            } else {
               float var6 = 1.0F / this.returnLeft--;
               float var7 = var4 + (var2.y - var4) * var6;
               float var8 = var5 + (var2.z - var5) * var6;
               if (this.returnLeft > 0 && var3.aim(this, 10, var7, var8, true)) {
                  this.returning = true;
                  s.ensurePlaced();
               }
            }
         }
      }
   }

   private void noteKnockback(bew var1) {
      if (var1.au > this.previousHurtTime && !Knockback.hurtByEnvironment(var1)) {
         this.knockbackTicks = 30;
         this.knockbackAirborne = false;
      } else if (this.knockbackTicks > 0) {
         this.knockbackTicks--;
         if (!var1.C) {
            this.knockbackAirborne = true;
         } else if (this.knockbackAirborne && !slidingBack(var1)) {
            this.knockbackTicks = 0;
         }
      }

      this.previousHurtTime = var1.au;
   }

   private static boolean slidingBack(bew var0) {
      double var1 = var0.v * var0.v + var0.x * var0.x;
      if (var1 < 0.0025) {
         return false;
      }

      float var3 = var0.y * (float) Math.PI / 180.0F;
      double var4 = -ns.a(var3);
      double var6 = ns.b(var3);
      return var0.v * var4 + var0.x * var6 < 0.0;
   }

   private boolean canStart(ave var1) {
      bew var2 = var1.h;
      if (this.itemUseBlocked(var2)) {
         return false;
      }

      if (var2.V() || var2.ab()) {
         return false;
      }

      if (this.inAir.getBoolean() && var2.C) {
         return false;
      }

      if (this.holdingRightClick.getBoolean() && !Mouse.isButtonDown(1)) {
         return false;
      }

      boolean var3 = this.knockbackTicks > 0;
      if (this.damaged.getBoolean() && !this.damagedInAir && !var3) {
         return false;
      }

      if (!this.swapSlot.getBoolean() && this.holdingBlocks.getBoolean() && !placeable(var2.bA())) {
         return false;
      }

      if (blockCount(var2) > 0 || this.ladder.getBoolean() && ladderSlot(var2) >= 0) {
         if (var3) {
            return c.Prediction.of(var2).fallsFar(this.minimumFall.getInt(4));
         } else if (!(var2.w >= 0.0) && !this.landsSoon(var1)) {
            int var4 = fallToGround(var1);
            return var4 == -1 || var4 >= this.minimumFall.getInt(4);
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean itemUseBlocked(bew var1) {
      if (this.useCooldownTick != var1.W) {
         this.useCooldownTick = var1.W;
         if (var1.bS() || var1.bW()) {
            this.useCooldown = 3;
         } else if (this.useCooldown > 0) {
            this.useCooldown--;
         }
      }

      return var1.bS() || var1.bW() || this.useCooldown > 0;
   }

   private static int fallToGround(ave var0) {
      bew var1 = var0.h;
      int var2 = ns.c(var1.s);
      int var3 = ns.c(var1.u);
      int var4 = ns.c(var1.t) - 1;

      for (int var5 = var4; var5 >= 0; var5--) {
         afh var6 = var0.f.p(new cj(var2, var5, var3)).c();
         if (var6.t() != arm.a && !(var6 instanceof ahv)) {
            return var4 - var5;
         }
      }

      return -1;
   }

   private boolean landsSoon(ave var1) {
      bew var2 = var1.h;
      double var3 = var2.t;
      double var5 = var2.w;

      for (int var7 = 1; var7 <= 8; var7++) {
         double var8 = var2.s + var2.v * var7;
         double var10 = var2.u + var2.x * var7;
         var3 += var5;
         var5 = (var5 - 0.08) * 0.98;
         cj var12 = new cj(ns.c(var8), ns.c(var3) - 1, ns.c(var10));
         if (var12.equals(this.lastPlaced) || landing(var1, var12)) {
            return true;
         }
      }

      return false;
   }

   private static boolean landing(ave var0, cj var1) {
      afh var2 = var0.f.p(var1).c();
      return var2.t() != arm.a && !(var2 instanceof ahv) && !var2.a(var0.f, var1);
   }

   private c.Placement clutchAim(ave var1, float var2, float var3) {
      bew var4 = var1.h;
      aui var5 = new aui(var4.s, var4.t, var4.u);
      aui var6 = this.simulateFuture.getBoolean() ? c.Prediction.of(var4).fallTo(var5.b) : var5;
      int var7 = ns.c(var5.a);
      int var8 = ns.c(var5.b);
      int var9 = ns.c(var5.c);
      ArrayList var10 = new ArrayList();

      for (int var11 = var8 - 1; var11 >= Math.max(0, var8 - 4); var11--) {
         for (int var12 = var7 - 5; var12 < var7 + 5; var12++) {
            for (int var13 = var9 - 5; var13 < var9 + 5; var13++) {
               cj var14 = new cj(var12, var11, var13);
               if (support(var1, var14)) {
                  double var15 = this.simulateFuture.getBoolean() ? distToBlock(var5, var14) * 0.3 + distToBlock(var6, var14) * 0.7 : distToBlock(var5, var14);
                  if (var14.equals(this.lastAgainst)) {
                     var15 *= 0.95;
                  }

                  var10.add(new Object[]{var15, var14});
               }
            }
         }
      }

      Collections.sort(var10, new Comparator<Object[]>() {
         public int compare(Object[] var1, Object[] var2x) {
            return Double.compare((Double)var1[0], (Double)var2x[0]);
         }
      });
      int var17 = biggestBlockSlot(var4);
      zx var18 = this.swapSlot.getBoolean() && var17 >= 0 ? var4.bi.a[var17] : var4.bA();

      for (Object[] var20 : var10) {
         cj var21 = (cj)var20[1];
         c.Placement var16 = this.bestRotation(var1, var18, var21, underYou(var21, var5), var2, var3);
         if (var16 != null) {
            return var16;
         }
      }

      return null;
   }

   private c.Placement bestRotation(ave var1, zx var2, cj var3, boolean var4, float var5, float var6) {
      bew var7 = var1.h;
      aui var8 = eyesSent(var7);
      boolean var9 = Math.abs(var8.c - (var3.p() + 1)) < Math.abs(var8.c - var3.p());
      boolean var10 = Math.abs(var8.a - (var3.n() + 1)) < Math.abs(var8.a - var3.n());
      double var11 = 0.020000000000000004;
      int var13 = (int)Math.round(5.0);
      ArrayList var14 = new ArrayList();
      var14.add(new float[]{0.0F, var5, var6});

      for (int var15 = 0; var15 <= var13; var15++) {
         double var16 = clamp01(var15 * 0.2 + (Math.random() * 2.0 - 1.0) * var11);

         for (int var18 = 0; var18 <= var13; var18++) {
            double var19 = clamp01(var18 * 0.2 + (Math.random() * 2.0 - 1.0) * var11);
            if (var4) {
               addLook(var14, var8, var3.n() + var19, var3.o() + 1 - 0.05, var3.p() + var16, var5, var6);
            }

            addLook(var14, var8, var3.n() + var19, var3.o() + var16, var9 ? var3.p() + 1 - 0.05 : var3.p() + 0.05, var5, var6);
            addLook(var14, var8, var10 ? var3.n() + 1 - 0.05 : var3.n() + 0.05, var3.o() + var16, var3.p() + var19, var5, var6);
         }
      }

      Collections.sort(var14, new Comparator<float[]>() {
         public int compare(float[] var1, float[] var2x) {
            return Float.compare(var1[0], var2x[0]);
         }
      });
      float var21 = this.fov.getInt(360);

      for (float[] var17 : var14) {
         if (AngleUtils.inFov(var21, var17[1], var17[2], var5, var6)) {
            auh var23 = trace(var1, var8, var17[1], var17[2], false);
            if (var23 != null && var23.a == auh.a.b && var3.equals(var23.a())) {
               cq var24 = var23.b;
               if (var24 != cq.a && (var24 != cq.b || var4) && var2 != null && var2.b() instanceof yo && ((yo)var2.b()).a(var1.f, var3, var24, var7, var2)) {
                  return new c.Placement(var3, var24, var23.c, var17[1], var17[2], true, false);
               }
            }
         }
      }

      return null;
   }

   private static void addLook(List<float[]> var0, aui var1, double var2, double var4, double var6, float var8, float var9) {
      double var10 = var2 - var1.a;
      double var12 = var4 - var1.b;
      double var14 = var6 - var1.c;
      float var16 = var8 + ns.g((float)Math.toDegrees(Math.atan2(var14, var10)) - 90.0F - var8);
      float var17 = ns.a((float)(-Math.toDegrees(Math.atan2(var12, Math.sqrt(var10 * var10 + var14 * var14)))), -90.0F, 90.0F);
      float var18 = Math.abs(var16 - var8) + Math.abs(var17 - var9);
      var0.add(new float[]{var18, var16, var17});
   }

   private static boolean underYou(cj var0, aui var1) {
      if (var0.o() >= ns.c(var1.b)) {
         return false;
      }

      for (int var2 = 0; var2 < 4; var2++) {
         int var3 = ns.c(var1.a + (var2 % 2 == 0 ? -0.3 : 0.3));
         int var4 = ns.c(var1.c + (var2 < 2 ? -0.3 : 0.3));
         if (var0.n() == var3 && var0.p() == var4) {
            return true;
         }
      }

      return false;
   }

   private boolean catchesFall(bew var1, c.Placement var2) {
      return var2 != null && underYou(var2.spot(), new aui(var1.s, var1.t, var1.u));
   }

   private static double distToBlock(aui var0, cj var1) {
      double var2 = Math.max(Math.max(var1.n() - var0.a, 0.0), var0.a - (var1.n() + 1));
      double var4 = Math.max(Math.max(var1.o() - var0.b, 0.0), var0.b - (var1.o() + 1));
      double var6 = Math.max(Math.max(var1.p() - var0.c, 0.0), var0.c - (var1.p() + 1));
      return var2 * var2 + var4 * var4 + var6 * var6;
   }

   private static double clamp01(double var0) {
      return var0 < 0.0 ? 0.0 : (var0 > 1.0 ? 1.0 : var0);
   }

   private c.Placement rescue(ave var1, float var2, float var3) {
      bew var4 = var1.h;
      int var5 = biggestBlockSlot(var4);
      int var6 = blockCount(var4);
      boolean var7 = var5 >= 0 && ((yo)var4.bi.a[var5].b()).d().v();
      List var8 = fallPath(var1, var4, 14);
      float var9 = var4.aS();
      HashMap var10 = new HashMap();
      HashMap var11 = new HashMap();
      HashMap var12 = new HashMap();
      ArrayList var13 = new ArrayList();
      cj var14 = new cj(var4.s, var4.t + var9, var4.u);

      for (int var15 = -6; var15 <= 6; var15++) {
         for (int var16 = -8; var16 <= 3; var16++) {
            for (int var17 = -6; var17 <= 6; var17++) {
               cj var18 = var14.a(var15, var16, var17);
               if (support(var1, var18)) {
                  var10.put(var18, 0);
                  var11.put(var18, 0);
                  var13.add(var18);
               }
            }
         }
      }

      int var32 = Math.min(4, var6);

      for (int var33 = 1; var33 <= 6 && var33 - 1 < var8.size() && var32 > 0; var33++) {
         aui var35 = eyesAt((aug)var8.get(var33 - 1), var9);
         ArrayList var37 = new ArrayList();

         for (cj var20 : var13) {
            int var21 = (Integer)var11.get(var20);
            if (var21 < var32) {
               for (cq var25 : cq.values()) {
                  cj var26 = var20.a(var25);
                  if (!var10.containsKey(var26)
                     && var26.o() >= 0
                     && var26.o() <= 255
                     && open(var1, var26)
                     && !inPath(var8, var33, var26)
                     && inReach(var35, var20, var25)) {
                     var10.put(var26, var33);
                     var11.put(var26, var21 + 1);
                     var12.put(var26, var20);
                     var37.add(var26);
                  }
               }
            }
         }

         var13.addAll(var37);
      }

      ArrayList var34 = new ArrayList();
      HashSet var36 = new HashSet();

      for (int var38 = 0; var38 < var8.size(); var38++) {
         aug var40 = (aug)var8.get(var38);
         if (var38 <= 0 || !(var40.b >= ((aug)var8.get(var38 - 1)).b)) {
            cj var42 = feetCell(var40);
            if (var36.add(var42) && var42.o() >= 0) {
               cj var44 = var42.b();
               if (var38 >= 1 && var10.containsKey(var44) && (Integer)var11.get(var44) > 0 && (Integer)var10.get(var44) <= var38 + 1) {
                  c.Rescue var45 = new c.Rescue();
                  var45.wall = var44;
                  var45.blocks = (Integer)var11.get(var44);
                  var45.cost = var38 + var45.blocks * 3.0 - 1.0;
                  var34.add(var45);
               }

               if (open(var1, var42)) {
                  for (cq var49 : SIDES) {
                     cj var50 = var42.a(var49);
                     cq var27 = var49.d();
                     int var28;
                     int var29;
                     if (support(var1, var50) && var1.f.p(var50).c().v()) {
                        var28 = 0;
                        var29 = 0;
                     } else {
                        if (!var7 || !var10.containsKey(var50) || (Integer)var11.get(var50) <= 0) {
                           continue;
                        }

                        var28 = (Integer)var10.get(var50);
                        var29 = (Integer)var11.get(var50);
                     }

                     int var30 = ladderTick(var8, var38, var42, var50, var27, var28, var9);
                     if (var30 >= 0) {
                        c.Rescue var31 = new c.Rescue();
                        var31.wall = var50;
                        var31.face = var27;
                        var31.ladder = true;
                        var31.blocks = var29;
                        var31.ladderTick = var30;
                        var31.cost = var38 + var29 * 3.0 + (var30 == var38 && var38 > 0 ? 2.0 : 0.0);
                        var34.add(var31);
                     }
                  }
               }
            }
         }
      }

      Collections.sort(var34, new Comparator<c.Rescue>() {
         public int compare(c.Rescue var1, c.Rescue var2x) {
            return Double.compare(var1.cost, var2x.cost);
         }
      });

      for (c.Rescue var41 : var34) {
         c.Placement var43 = this.firstClick(var1, var41, var10, var12, var2, var3);
         if (var43 != null) {
            return var43;
         }
      }

      return null;
   }

   private static int ladderTick(List<aug> var0, int var1, cj var2, cj var3, cq var4, int var5, float var6) {
      for (int var7 = var5; var7 < var1; var7++) {
         if (inReach(eyesAt((aug)var0.get(var7), var6), var3, var4)) {
            return var7;
         }
      }

      return var1 >= var5 && clearOfPlates((aug)var0.get(var1), var2) && inReach(eyesAt((aug)var0.get(var1), var6), var3, var4) ? var1 : -1;
   }

   private c.Placement firstClick(ave var1, c.Rescue var2, Map<cj, Integer> var3, Map<cj, cj> var4, float var5, float var6) {
      cj var7;
      cq var8;
      boolean var9;
      int var10;
      if (var2.blocks <= 0) {
         if (!var2.ladder) {
            return null;
         }

         var7 = var2.wall;
         var8 = var2.face;
         var9 = true;
         var10 = var2.ladderTick;
      } else {
         cj var11 = var2.wall;

         while (var4.containsKey(var11) && var3.get(var4.get(var11)) > 0) {
            var11 = (cj)var4.get(var11);
         }

         var7 = (cj)var4.get(var11);
         var8 = facing(var7, var11);
         if (var7 == null || var8 == null) {
            return null;
         }

         var9 = false;
         var10 = (Integer)var3.get(var11) - 1;
      }

      bew var28 = var1.h;
      c.Placement var12 = null;
      float var13 = Float.MAX_VALUE;

      for (double var17 : POINTS) {
         for (double var22 : POINTS) {
            aui var24 = facePoint(var7, var8, var17, var22);
            float[] var25 = angles(var28, var24, var5);
            if (var25 != null) {
               boolean var26 = hits(trace(var1, eyesSent(var28), var25[0], var25[1], false), var7, var8);
               if (var10 != 0 || var26) {
                  float var27 = Math.abs(ns.g(var25[0] - var5)) + Math.abs(var25[1] - var6);
                  if (var27 < var13) {
                     var13 = var27;
                     var12 = new c.Placement(var7, var8, var24, var25[0], var25[1], true, var9, !var9, var10 > 0);
                  }
               }
            }
         }
      }

      if (var12 == null && var10 > 0) {
         aui var29 = facePoint(var7, var8, 0.5, 0.5);
         aui var30 = eyesSent(var28);
         double var31 = var29.a - var30.a;
         double var18 = var29.b - var30.b;
         double var32 = var29.c - var30.c;
         double var33 = Math.sqrt(var31 * var31 + var32 * var32);
         float var34 = var33 < 1.0E-4 ? var5 : var5 + ns.g((float)Math.toDegrees(Math.atan2(var32, var31)) - 90.0F - var5);
         float var35 = ns.a((float)(-Math.toDegrees(Math.atan2(var18, var33))), -90.0F, 90.0F);
         var12 = new c.Placement(var7, var8, var29, var34, var35, false, var9, !var9, true);
      }

      return var12;
   }

   private static cq facing(cj var0, cj var1) {
      if (var0 != null && var1 != null) {
         for (cq var5 : cq.values()) {
            if (var0.a(var5).equals(var1)) {
               return var5;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   private static List<aug> fallPath(ave var0, bew var1, int var2) {
      ArrayList var3 = new ArrayList();
      aug var4 = var1.aR();
      double var5 = var1.v;
      double var7 = var1.w;
      double var9 = var1.x;
      float var11 = var1.aZ;
      float var12 = var1.ba;
      float var13 = var1.aw() ? 0.026F : 0.02F;
      float var14 = RotationManager.get().lastMoveYaw(var1.y) * (float) Math.PI / 180.0F;
      float var15 = ns.a(var14);
      float var16 = ns.b(var14);

      for (int var17 = 0; var17 <= var2; var17++) {
         var3.add(var4);
         if (var17 == var2 || var4.b < -4.0) {
            break;
         }

         float var18 = var11 * var11 + var12 * var12;
         if (var18 >= 1.0E-4F) {
            var18 = Math.max(1.0F, ns.c(var18));
            float var19 = var11 * var13 / var18;
            float var20 = var12 * var13 / var18;
            var5 += var19 * var16 - var20 * var15;
            var9 += var20 * var16 + var19 * var15;
         }

         afh var32 = var0.f.p(feetCell(var4)).c();
         if (var32 == afi.au || var32 == afi.bn) {
            var5 = ns.a(var5, -0.15, 0.15);
            var9 = ns.a(var9, -0.15, 0.15);
            if (var7 < -0.15) {
               var7 = -0.15;
            }

            if (var1.av() && var7 < 0.0) {
               var7 = 0.0;
            }
         }

         List var33 = var0.f.a(var1, var4.a(var5, var7, var9));
         double var21 = var7;

         for (aug var24 : var33) {
            var21 = var24.b(var4, var21);
         }

         var4 = var4.c(0.0, var21, 0.0);
         double var34 = var5;

         for (aug var26 : var33) {
            var34 = var26.a(var4, var34);
         }

         var4 = var4.c(var34, 0.0, 0.0);
         double var35 = var9;

         for (aug var28 : var33) {
            var35 = var28.c(var4, var35);
         }

         var4 = var4.c(0.0, 0.0, var35);
         if (var7 < 0.0 && var21 != var7) {
            var3.add(var4);
            break;
         }

         if (var34 != var5) {
            var5 = 0.0;
         }

         if (var35 != var9) {
            var9 = 0.0;
         }

         var7 = (var7 - 0.08) * 0.98F;
         var5 *= 0.91;
         var9 *= 0.91;
      }

      return var3;
   }

   private static cj feetCell(aug var0) {
      return new cj(ns.c((var0.a + var0.d) / 2.0), ns.c(var0.b), ns.c((var0.c + var0.f) / 2.0));
   }

   private static aui eyesAt(aug var0, float var1) {
      return new aui((var0.a + var0.d) / 2.0, var0.b + var1, (var0.c + var0.f) / 2.0);
   }

   private static boolean inReach(aui var0, cj var1, cq var2) {
      for (double var6 : POINTS) {
         for (double var11 : POINTS) {
            if (facePoint(var1, var2, var6, var11).g(var0) <= 20.25) {
               return true;
            }
         }
      }

      return false;
   }

   private static boolean inPath(List<aug> var0, int var1, cj var2) {
      aug var3 = cellBox(var2);

      for (int var4 = 0; var4 < var1 && var4 < var0.size(); var4++) {
         if (((aug)var0.get(var4)).b(var3)) {
            return true;
         }
      }

      return false;
   }

   private static aug cellBox(cj var0) {
      return new aug(var0, var0.a(1, 1, 1));
   }

   private static boolean clearOfPlates(aug var0, cj var1) {
      for (cq var5 : SIDES) {
         double var6 = var1.n();
         double var8 = var1.p();
         double var10 = var6 + 1.0;
         double var12 = var8 + 1.0;
         switch (var5) {
            case c:
               var12 = var8 + 0.125;
               break;
            case d:
               var8 = var12 - 0.125;
               break;
            case e:
               var10 = var6 + 0.125;
               break;
            default:
               var6 = var10 - 0.125;
         }

         if (var0.b(new aug(var6, var1.o(), var8, var10, var1.o() + 1.0, var12))) {
            return false;
         }
      }

      return true;
   }

   private static aui eyesSent(bew var0) {
      return var0.e(1.0F);
   }

   private c.Placement step(ave var1, c.Placement var2, float var3, float var4) {
      float var5 = ns.g(var2.yaw - var3);
      float var6 = var2.pitch - var4;
      float var7 = Math.abs(var5) < 0.1F ? var3 : var3 + var5;
      float var8 = Math.abs(var6) < 0.1F ? var4 : var2.pitch;
      float var9 = Math.abs(var5) + Math.abs(var6);
      float var10 = this.maxRotationSpeed.getInt(180) * (1.0F - (float)Math.random() * 0.2F);
      if (var9 > var10 && var10 > 0.0F) {
         float var11 = var10 / var9;
         var7 = var3 + var5 * var11;
         var8 = var4 + var6 * var11;
      }

      float var16 = var1.t.a;
      var7 = AngleUtils.quantize(var7, var3, var16, true);
      var8 = AngleUtils.clampPitch(AngleUtils.quantize(var8, var4, var16, false));
      auh var12 = trace(var1, eyesSent(var1.h), var7, var8, false);
      boolean var13 = hits(var12, var2.against, var2.face);
      return new c.Placement(var2.against, var2.face, var13 ? var12.c : var2.point, var7, var8, var13, var2.isLadder, var2.chain, var2.hold);
   }

   public static void beforeMovementPacket() {
      c var0 = instance;
      ave var1 = ave.A();
      if (var0 != null && var1.h != null && var1.f != null) {
         var0.afterMove(var1);
      }
   }

   public static void afterMovementPacket() {
   }

   private void afterMove(ave var1) {
      bew var2 = var1.h;
      if (var2.au > 0 && !var2.C && !Knockback.hurtByEnvironment(var2)) {
         this.damagedInAir = true;
      }

      if (var2.C) {
         if (this.wasInAir) {
            this.placed = 0;
            this.damagedInAir = false;
            this.clutching = false;
         }

         this.wasInAir = false;
      } else {
         this.wasInAir = true;
      }

      if (!this.clutching && this.previousSlot != -1) {
         setSlot(var1, this.previousSlot);
         this.previousSlot = -1;
      }
   }

   private void place(ave var1, c.Placement var2) {
      bew var3 = var1.h;
      if (var2 != null && this.enabled.getBoolean() && RotationManager.get().isOwner(this)) {
         if (this.itemUseBlocked(var3)) {
            this.clutching = false;
         } else {
            cj var4 = var2.spot();
            if (open(var1, var4)
               && (var2.isLadder || var2.chain || !inOrAboveYou(var3, var4))
               && (!var2.chain || !var3.aR().b(cellBox(var4)))
               && support(var1, var2.against)
               && var2.onIt) {
               if (var2.isLadder ? this.equip(var1, true, true) : blockCount(var3) > 0 && this.equip(var1, false, var2.chain)) {
                  aui var5 = var2.point;
                  boolean var6 = var1.t.ai.d() || GameAccess.hittingBlock(var1.c) || GameAccess.blockDamage(var1.c) > 0.0F;
                  stopMining(var1);
                  if (!var6) {
                     s.notePlacementLook(RotationManager.get().getYaw(), RotationManager.get().getPitch());
                     boolean var7 = var1.c.a(var3, var1.f, var3.bA(), var2.against, var2.face, var5);
                     if (var7) {
                        var3.bw();
                        this.placed++;
                        this.placedThisTick = true;
                        this.placedTick = this.tickId;
                        this.lastPlaced = var4;
                        this.lastAgainst = var2.against;
                        PlaceWatch.placed(S.d("dcYG9EdeSInoMgxP+Y9uZg1urgVlxbfLHE0=", 1066050300), var4);
                        Recovered_35.notePlacedBlock();
                     }

                     if (this.debug.getBoolean()) {
                        float var8 = RotationManager.get().getSentYaw();
                        float var9 = RotationManager.get().getSentPitch();
                        auh var10 = trace(var1, var3.e(1.0F), var8, var9, true);
                        String var11 = var10 != null && var10.a == auh.a.b ? var10.a() + S.d("JU0=", -2057184937) + var10.b : S.d("By5lsuv9esI=", 62819049);
                        chat(
                           String.format(
                              S.d(
                                 "xXM3F5vMLoQlHdUMRU3BJb1/72Fa3qSyRJyFzkLPf4PstFQbyYfTfgD3V7AOf+notvyBf6zZhf+LGDWLstTOMAMOMYlSxJlA381tSxKPsbKKUYV5Ld7Q8TPNyWFgwkxV+btcGTQS4m/SmzMI5FOgdfzyGQLmQDH7m9MXJDUH3opsZgcsX05hjbA5EPcbb4vwdrOWT8MsbjAWdTMfigX270p7cu6/ZWvRZGzT9Gj+FpfknjQzQPS8we4VmcLrq4ld8Al+Umor6oqwk2d7nyD9+nOG7bzHjMpBx8qcaLTikeNOzYERYUm7mjzd",
                                 -822880550
                              ),
                              this.tickId,
                              var4,
                              var2.face,
                              var7,
                              var2.yaw,
                              var2.pitch,
                              var8,
                              var9,
                              var11,
                              this.clutchingLastTick,
                              var3.C,
                              var3.w,
                              var1.t.ac.d()
                           )
                        );
                     }
                  }
               }
            }
         }
      }
   }

   private static void stopMining(ave var0) {
      avb.a(var0.t.ai.i(), false);
      if (GameAccess.hittingBlock(var0.c)) {
         var0.c.c();
      }

      GameAccess.setBlockDamage(var0.c, 0.0F);
      GameAccess.setHitDelay(var0.c, 0);
   }

   private boolean equip(ave var1, boolean var2, boolean var3) {
      bew var4 = var1.h;
      int var5 = var2 ? ladderSlot(var4) : biggestBlockSlot(var4);
      if (var5 < 0) {
         return false;
      }

      if (this.previousSlot == -1) {
         this.previousSlot = var4.bi.c;
      }

      if (var3 || this.swapSlot.getBoolean()) {
         setSlot(var1, var5);
      }

      zx var6 = var4.bA();
      return var2 ? isLadder(var6) : buildingBlock(var6);
   }

   private static void setSlot(ave var0, int var1) {
      if (var1 >= 0 && var1 <= 8 && var0.h.bi.c != var1) {
         var0.h.bi.c = var1;
         GameAccess.syncHeldItem(var0.c);
      }
   }

   private static boolean inOrAboveYou(bew var0, cj var1) {
      aug var2 = var0.aR();
      return var1.o() >= ns.c(var2.b) ? true : var2.b(new aug(var1, var1.a(1, 1, 1)));
   }

   private static boolean open(ave var0, cj var1) {
      afh var2 = var0.f.p(var1).c();
      return !(var2 instanceof ahv) && (var2.t() == arm.a || var2.a(var0.f, var1));
   }

   private static boolean support(ave var0, cj var1) {
      afh var2 = var0.f.p(var1).c();
      return var2.t() != arm.a && !var2.a(var0.f, var1) && !(var2 instanceof ahv) && !interactive(var2);
   }

   private static boolean interactive(afh var0) {
      return var0 instanceof afc
         || var0 instanceof afy
         || var0 instanceof afg
         || var0 instanceof agh
         || var0 instanceof akh
         || var0 instanceof agu
         || var0 instanceof afn
         || var0 instanceof ahu
         || var0 instanceof aez;
   }

   private static aui facePoint(cj var0, cq var1, double var2, double var4) {
      double var6 = var0.n() + 0.5 + var1.g() * 0.5;
      double var8 = var0.o() + 0.5 + var1.h() * 0.5;
      double var10 = var0.p() + 0.5 + var1.i() * 0.5;
      switch (var1) {
         case e:
         case f:
            var8 = var0.o() + var2;
            var10 = var0.p() + var4;
            break;
         case b:
         case a:
            var6 = var0.n() + var2;
            var10 = var0.p() + var4;
            break;
         default:
            var6 = var0.n() + var2;
            var8 = var0.o() + var4;
      }

      return new aui(var6, var8, var10);
   }

   private static float[] angles(bew var0, aui var1, float var2) {
      aui var3 = eyesSent(var0);
      double var4 = var1.a - var3.a;
      double var6 = var1.b - var3.b;
      double var8 = var1.c - var3.c;
      if (var4 * var4 + var6 * var6 + var8 * var8 > 20.25) {
         return null;
      }

      double var10 = var4 * var4 + var8 * var8;
      float var12 = var10 < 1.0E-8 ? var2 : var2 + ns.g((float)Math.toDegrees(Math.atan2(var8, var4)) - 90.0F - var2);
      float var13 = ns.a((float)(-Math.toDegrees(Math.atan2(var6, Math.sqrt(var10)))), -90.0F, 90.0F);
      return new float[]{var12, var13};
   }

   private static auh trace(ave var0, aui var1, float var2, float var3, boolean var4) {
      float var5 = ns.b(-var2 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var6 = ns.a(-var2 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var7 = -ns.b(-var3 * (float) (Math.PI / 180.0));
      float var8 = ns.a(-var3 * (float) (Math.PI / 180.0));
      aui var9 = var1.b(var6 * var7 * 4.5, var8 * 4.5, var5 * var7 * 4.5);
      return var0.f.a(var1, var9, false, var4, false);
   }

   private static boolean hits(auh var0, cj var1, cq var2) {
      return var0 != null && var0.a == auh.a.b && var1.equals(var0.a()) && var0.b == var2;
   }

   private static boolean placeable(zx var0) {
      return isLadder(var0) || buildingBlock(var0);
   }

   private static int blockCount(bew var0) {
      int var1 = 0;

      for (int var2 = 0; var2 < 9; var2++) {
         zx var3 = var0.bi.a[var2];
         if (buildingBlock(var3)) {
            var1 += var3.b;
         }
      }

      return var1;
   }

   private static int biggestBlockSlot(bew var0) {
      int var1 = -1;

      for (int var2 = 0; var2 < 9; var2++) {
         zx var3 = var0.bi.a[var2];
         if (buildingBlock(var3) && (var1 < 0 || var3.b > var0.bi.a[var1].b)) {
            var1 = var2;
         }
      }

      return var1;
   }

   private static int ladderSlot(bew var0) {
      int var1 = -1;

      for (int var2 = 0; var2 < 9; var2++) {
         zx var3 = var0.bi.a[var2];
         if (isLadder(var3) && (var1 < 0 || var3.b > var0.bi.a[var1].b)) {
            var1 = var2;
         }
      }

      return var1;
   }

   private static boolean isLadder(zx var0) {
      return var0 != null && var0.b > 0 && var0.b() instanceof yo && ((yo)var0.b()).d() == afi.au;
   }

   private static boolean buildingBlock(zx var0) {
      if (var0 != null && var0.b > 0 && var0.b() instanceof yo) {
         afh var1 = ((yo)var0.b()).d();
         return var1.d() && var1.t().a() && !(var1 instanceof ake) && !(var1 instanceof agr) && !(var1 instanceof afc) && !(var1 instanceof afy);
      } else {
         return false;
      }
   }

   private static final class Placement {
      final cj against;
      final cq face;
      final aui point;
      final float yaw;
      final float pitch;
      final boolean onIt;
      final boolean isLadder;
      final boolean chain;
      final boolean hold;

      Placement(cj var1, cq var2, aui var3, float var4, float var5, boolean var6, boolean var7) {
         this(var1, var2, var3, var4, var5, var6, var7, false, false);
      }

      Placement(cj var1, cq var2, aui var3, float var4, float var5, boolean var6, boolean var7, boolean var8, boolean var9) {
         this.against = var1;
         this.face = var2;
         this.point = var3;
         this.yaw = var4;
         this.pitch = var5;
         this.onIt = var6;
         this.isLadder = var7;
         this.chain = var8;
         this.hold = var9;
      }

      cj spot() {
         return this.against.a(this.face);
      }
   }

   private static final class Prediction {
      private aug box;
      private double motionX;
      private double motionY;
      private double motionZ;
      private boolean onGround;

      static c.Prediction of(bew var0) {
         c.Prediction var1 = new c.Prediction();
         var1.box = var0.aR();
         var1.motionX = var0.v;
         var1.motionY = var0.w;
         var1.motionZ = var0.x;
         var1.onGround = var0.C;
         return var1;
      }

      boolean fallsFar(double var1) {
         double var3 = this.box.b;
         boolean var5 = !this.onGround;

         for (int var6 = 0; var6 < 60; var6++) {
            this.tick();
            if (this.onGround) {
               if (var5 || Math.abs(this.motionX) + Math.abs(this.motionZ) < 0.003) {
                  return false;
               }
            } else {
               var5 = true;
               if (var3 - this.box.b > var1 || this.box.b < 0.0) {
                  return true;
               }
            }
         }

         return false;
      }

      aui fallTo(double var1) {
         for (int var3 = 0; var3 < 20; var3++) {
            this.tick();
            if (this.box.b < var1 - 2.0 || this.onGround) {
               break;
            }
         }

         return new aui((this.box.a + this.box.d) / 2.0, this.box.b, (this.box.c + this.box.f) / 2.0);
      }

      private void tick() {
         double var1 = this.onGround ? 0.546 : 0.91;
         this.motionY -= 0.08;
         double var3 = this.motionX;
         double var5 = this.motionY;
         double var7 = this.motionZ;
         List var9 = ave.A().f.a(ave.A().h, this.box.a(var3, var5, var7));

         for (aug var11 : var9) {
            var5 = var11.b(this.box, var5);
         }

         this.box = this.box.c(0.0, var5, 0.0);

         for (aug var14 : var9) {
            var3 = var14.a(this.box, var3);
         }

         this.box = this.box.c(var3, 0.0, 0.0);

         for (aug var15 : var9) {
            var7 = var15.c(this.box, var7);
         }

         this.box = this.box.c(0.0, 0.0, var7);
         this.onGround = this.motionY != var5 && this.motionY < 0.0;
         if (this.motionX != var3) {
            this.motionX = 0.0;
         }

         if (this.motionY != var5) {
            this.motionY = 0.0;
         }

         if (this.motionZ != var7) {
            this.motionZ = 0.0;
         }

         this.motionY *= 0.98F;
         this.motionX *= var1;
         this.motionZ *= var1;
      }
   }

   private static final class Rescue {
      cj wall;
      cq face;
      boolean ladder;
      int blocks;
      int ladderTick;
      double cost;

      private Rescue() {
      }
   }
}
