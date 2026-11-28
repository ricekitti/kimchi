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
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovementInput;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;
import org.lwjgl.input.Mouse;

public final class Recovered_7 extends Mod {
   public static final int PRIORITY = 80;
   public static final String DEFAULT = S.d("id+xmnj9UKRO5FJfFWQ=", 395818761);
   public static final String BACKWARDS = S.d("1jLxguI1LBQ8Q5WhuBW+WXWZ", -1880781251);
   public static final String SIDEWAYS = S.d("iBJUxR+YN4iEXw2Ot4Zd9w==", 488467206);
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
   private final Recovered_22 blocks = new Recovered_22();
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
   private static Recovered_7 instance;
   private int returnLeft;
   private int previousSlot = -1;
   private int heldSlot = -1;
   private boolean swapArmed;
   private boolean placedThisTick;
   private BlockPos spot;
   private float driftYaw;
   private float driftPitch;
   private float driftYawTo;
   private float driftPitchTo;
   private int driftLeft;

   public static boolean blocksSprint() {
      Recovered_7 var0 = instance;
      return var0 != null && var0.aiming && !var0.sprint.getBoolean() && !var0.tellying;
   }

   public Recovered_7(Configuration var1) {
      super(
         var1,
         S.d("xpEa23TYDmgO7wkwz70sTQ==", -873732543),
         S.d("qbQ8VRUJsvoUEO9h", -1555625128),
         S.d("rwlseXu4s3pX1TMaH2CzpQDaJtByN3KReERPdiOEAbhqLNZmRArz+cqZLu77bP9p7VzMJEMogtVHMOxu3EogQuOga+XlT4iA", 1403444559)
      );
      instance = this;
      Claims.register(this, 80, new Claims.Holder() {
         @Override
         public boolean holds(Claims.Resource var1) {
            return Recovered_7.this.aiming && var1 != Claims.Resource.ATTACK;
         }
      });
      var1.getCategory(this.cat).remove(S.d("S47hd8jvYDokmczjf04xHZmztVE=", 1023028059));
      var1.getCategory(this.cat).remove(S.d("W9SQMq/KZUy/8A==", 1277512741));
      var1.getCategory(this.cat).remove(S.d("7rzDfRzCR/2PlQ==", 988478002));
      this.rotation = this.mode(
         S.d("rl7ganTe+gXjmdhR06TRKA==", 229271336),
         S.d("lJftKVbYLqY=", -1282786224),
         S.d("EmRsIw2scILp8BGvmRwMsS7h", -317157836),
         new String[]{S.d("P6qVRtQL45YyMAVqjOg=", 1663844912), S.d("rIRKIU7cV4PvLlhG/LcWD0Sh", 1410795746), S.d("1GcG7dlu8uAA7oOOYsBseQ==", 633177670)},
         S.d(
            "hW+YWDcWYfbqJKc08o3RYhfRdo5Zp3zenk5kspw8wccgT0+7J7MnrtSGjokGr2GV+gi788H33OtwXGBwy0BOOxWoXsPY2zt7HaJs4JhJt3y/oA1HJeIhdqO+gp4D8UWech1ji6u7s9Hbg+JGQmlejfAMpc2dECDa+1KneAhB1Qnbq8O5IwMcKSxAluye051ChK1F8ys2DCQEYKgQNU2/toOyf61M+GgQYQ78U5Oh+s6k/kzyR/MHUdE8HL51mMv+Jd/r5UE2WLAMXP48g+0JDLGdqjMCLhA/euJDhvR+3i51/SVAqlURIWGX0thBnfKWcuG58mdJJ8oIDjEZ71fRv+26bFfj04iu",
            -356305451
         )
      );
      this.keepY = this.bool(
         S.d("RpblAsQYwVyTpWjxHxMZoQ==", 498005238),
         S.d("xORBBdn1q7TwqJbN", -1754162153),
         false,
         S.d(
            "I+QITVF+NiGbVFNIUNN05DZlNVCd9qUej6HoB+ILf5SKRpVaqmxlbHImRNBji3Tw38SZQALSEAghNJLTmlyMgzxTPFbyIydm1zojG+vj7aduin9CyZo6jpajNqZbPqz3dmcbVC3xbEYUjlqSMJ2h1JgT",
            1497047708
         )
      );
      this.keepYOnUse = this.bool(
         S.d("UnDSNi/T0bY0JC7rH9mU7A==", -366475762),
         S.d("5z2mkw0954P+q80R/ntEr6iXxPJKvQelhdfFnEb1Op/y6FesQwmcZvHP", 743548642),
         false,
         S.d("oMU4EGAiivcgVYzoA2/uf9d2BObqGqSkwTfckPDyuCLX8TvyaNmHb7lrHNH3uYNNifVHhS36vEqJVpIVHc1x6jVGidWNIsRTwGjtlA==", -658776167)
      );
      this.shownWhen(this.keepYOnUse, this.whenOn(this.keepY));
      this.tower = this.bool(
         S.d("hzAq8U+Fe3IHNZZE2SKvpA==", -469952003),
         S.d("iamYmlAwWJvfWw==", -1622143670),
         false,
         S.d("P7/fjzpT5THRU6OTD8SkZRmU+Odfo6uk2s/ho8v/HonJFncVx2Ud1HvkBd6v3I0mXwJ8nAPD8+YOGjxu", 239605634)
      );
      this.multiPlace = this.bool(
         S.d("mEKNCIaAE5R150eQ3z3fng==", 1142319324),
         S.d("Yz7PXaZU2vJUXDAm9m5yiCviiHJ43Q==", -1034681354),
         true,
         S.d("GpqSfLX0LaNtGPbK9R2Qyg3SU1OxqMRs848k3vW8IGh1clAJ45KZksr/klXTlZgNuip+RncuIjNLpty9jf1tXZBdvaX67dwxDEqpPDgi/BpKNFxp", 1654951772)
      );
      this.swing = this.bool(
         S.d("7abkkLAgnIkJc4s7y5M=", -1823249082),
         S.d("BSCsEi3Lj+AcjA==", -2025470059),
         true,
         S.d("+R7anUa15Dflimxc4uBXTH0JBnZo3VIKRK9RJAy/wXf4Y0NlCL0dr9+p/YbPlOfENi9nFMG2fxQQDv/5h6Nt999ceFGizQ==", -557020216)
      );
      this.autoSwitch = this.bool(
         S.d("UcQiIMhygkqlcJAXwnM=", -1905325117),
         S.d("WoxU/5gzQSw2JgF6qIrROuu7uVSCIg==", 1872099446),
         true,
         S.d("kekaG9uI08CwqDDHiWGLOQD+XNlqZn7KBM6yOKMJ4x7gTcAfqUqqvVBs2YWStk5n4biIkUL59pS1MXKFQbqHBrPMyGruHSX2XTZ6Dq8qCf84gQgMPFbAy/fKf2HG6Q==", 1425260446)
      );
      this.sprint = this.bool(
         S.d("r8QobtIRC8+Io20ALbUHBw==", -1524109697),
         S.d("uHYIID2THcmtT5/2", -430119889),
         false,
         S.d("fKYqzndjSgApFAnAF/15ZvHerKV3ZsGr0Dl71QmYiDHOPFZklUpmFKLiVoUu0FkCUn1gV5El6dnz0W8ud6r6bcyx9MmLrs1MI/HWtM8VyZNBw/sOiRJZxw==", -1880379035)
      );
      this.counter = this.bool(
         S.d("6bA4ve47W+aOA/8Rx1U=", 1068481820),
         S.d("GRzyEBbaZnGuGgUIhmvVxwdzwns9mQ==", -216676798),
         true,
         S.d("4i0HAUG3YTKGb9KHi54TeJf/7n4xDvYtg/83FMGOa0q+8B7u92VJhbQzhFG1jylHgY6xXGf5i2YpxDSPJE90ngw9jc30YWCj9M15qYRnXOItCpVN4yo=", 1287153475)
      );
      this.showTarget = this.bool(
         S.d("GqcsY7kgOfzWm+SuhqQ=", 1737483751),
         S.d("YXnREM/6RU6VvtPNMPpmntSRjQC/OA==", 574613219),
         true,
         S.d("irqGNaY0XBI0grJY3glYjIBNq0vSBbOfO3U/VEL06kpm72spxIyHhQMWSEE76a+OIGNdsZ+4avHQHEGPzKUjcw==", 91141869)
      );
      this.glow = this.bool(
         S.d("K2RXQAYBXTQvufgY+ZQ=", -337558627),
         S.d("LoQLT3zW6Ko=", 1332464127),
         true,
         S.d("YlLs7AF2pskyh709ztFApcxXdEvYLm7Oz6yaqmtF8iW97e9kAMd6OsN5Hzlmdm0yyL3oH4ZwISGZJw==", -939101416)
      );
   }

   @Override
   public String suffix() {
      return this.rotation.getString();
   }

   @Override
   protected void onEnable() {
      Minecraft var1 = Minecraft.func_71410_x();
      this.startY = var1.field_71439_g != null ? MathHelper.func_76128_c(var1.field_71439_g.field_70163_u) : 256;
      this.lastX = var1.field_71439_g != null ? var1.field_71439_g.field_70165_t : 0.0;
      this.lastZ = var1.field_71439_g != null ? var1.field_71439_g.field_70161_v : 0.0;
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
      Minecraft var2 = Minecraft.func_71410_x();
      EntityPlayerSP var3 = var2.field_71439_g;
      if (var1.phase == TickEvent.Phase.START && var1.player == var3 && var3 != null && var2.field_71441_e != null) {
         boolean var4 = this.aiming;
         this.aiming = false;
         this.spot = null;
         this.placedThisTick = false;
         RotationManager var5 = RotationManager.get();
         if (this.on()
            && var2.field_71462_r == null
            && !Claims.blocked(this, Claims.Resource.LOOK)
            && !var3.field_71075_bZ.field_75100_b
            && Recovered_1g.count(var3) > 0
            && this.holdBlocks(var2, var3)) {
            this.returnLeft = 0;
            if (this.rotationDelay > 0) {
               this.rotationDelay--;
            }

            float var6 = var5.getSentYaw();
            float var7 = var5.getSentPitch();
            boolean var8 = moveKeys(var2);
            boolean var9 = var2.field_71474_y.field_74314_A.func_151470_d();
            if (var3.field_70122_E) {
               if (this.stage > 0) {
                  this.stage--;
               }

               if (this.stage == 0
                  && this.keepY.getBoolean()
                  && !var9
                  && (!this.keepYOnUse.getBoolean() || Mouse.isButtonDown(1) || var2.field_71474_y.field_74313_G.func_151470_d())) {
                  this.stage = 1;
               }

               this.startY = MathHelper.func_76128_c(var3.field_70163_u);
            }

            int var10 = MathHelper.func_76128_c(var3.field_70163_u);
            int var11 = (this.stage > 0 ? Math.min(this.startY, var10) : var10) - 1;
            boolean var12 = var3.field_70122_E && var8 && hasHeadroom(var2, var3) && (this.stage > 0 || this.tower.getBoolean() && var9);
            boolean var13 = this.tellying && !var3.field_70122_E;
            double var14 = var3.field_70165_t + (var3.field_70165_t - this.lastX);
            double var16 = var3.field_70161_v + (var3.field_70161_v - this.lastZ);
            double var18 = var3.field_70163_u + (var3.field_70122_E ? 0.0 : var3.field_70181_x);
            this.lastX = var3.field_70165_t;
            this.lastZ = var3.field_70161_v;
            double var20 = var2.field_71442_b.func_78757_d();
            boolean var22 = false;
            Recovered_7.Target var23 = null;
            BlockPos var24 = openSpot(var2, var3.field_70165_t, var3.field_70161_v, var11);
            if (var24 != null && this.rotationDelay <= 0 && !var12 && !var13 && var4) {
               MovingObjectPosition var25 = Recovered_1g.trace(var2, var3.func_174824_e(1.0F), var6, var7, var20);

               for (Recovered_7.Target var27 : locate(var2, var24, var3.field_70165_t, var3.field_70163_u, var3.field_70161_v)) {
                  if (landsInside(var25, var27, 0.1)) {
                     var27.hit = var25.field_72307_f;
                     var22 = this.place(var2, var3, var27);
                     var23 = var22 ? var27 : null;
                     break;
                  }
               }
            }

            if (var22 && this.multiPlace.getBoolean()) {
               BlockPos var42 = new BlockPos(MathHelper.func_76128_c(var14), var11, MathHelper.func_76128_c(var16));
               if (Recovered_1g.open(var2, var42)) {
                  MovingObjectPosition var44 = Recovered_1g.trace(var2, var3.func_174824_e(1.0F), var6, var7, var20);
                  if (var44 != null
                     && var44.field_72313_a == MovingObjectType.BLOCK
                     && var42.equals(var44.func_178782_a().func_177972_a(var44.field_178784_b))
                     && var44.field_178784_b != EnumFacing.DOWN) {
                     Recovered_7.Target var46 = new Recovered_7.Target(var44.func_178782_a(), var44.field_178784_b);
                     var46.hit = var44.field_72307_f;
                     this.place(var2, var3, var46);
                  }
               }
            }

            Vec3 var43 = var13 ? var3.func_174824_e(1.0F) : new Vec3(var14, var18 + var3.func_70047_e(), var16);
            BlockPos var45 = var13 ? var24 : openSpot(var2, var14, var16, var11);
            if (var45 == null && !var13) {
               var45 = openSpot(var2, var3.field_70165_t, var3.field_70161_v, var11);
            }

            String var47 = this.rotation.getString();
            float var28 = movementYaw(var2, var3);
            float var29 = near(var28 - 180.0F, var6);
            float var30 = diagonal(var28) ? var29 : near(var28 - 135.0F * ((var28 + 180.0F) % 90.0F < 45.0F ? 1.0F : -1.0F), var6);
            float var31 = S.d("ontQCJyA74bsk6whRlhrcv7n", 1955909596).equals(var47) ? var29 : var30;
            if (!this.looked) {
               this.yaw = var31;
               this.pitch = 85.0F;
               this.looked = true;
            } else if (!this.found) {
               this.yaw = var31;
            }

            Recovered_7.Target var32 = null;
            if (var45 != null) {
               for (Recovered_7.Target var34 : var13
                  ? locate(var2, var45, var3.field_70165_t, var3.field_70163_u, var3.field_70161_v)
                  : locate(var2, var45, var14, var18, var16)) {
                  var32 = this.aim(
                     var2, var34, var43, near(this.yaw, var6), this.pitch, S.d("cZeWF2l0qW4aCBxz7cs=", 1252697874).equals(var47) ? var28 : Float.NaN
                  );
                  if (var32 != null) {
                     break;
                  }
               }
            }

            boolean var48 = var23 != null && !this.tellying;
            if (var32 != null && var48 && !onFace(var3.func_174824_e(1.0F), var32.yaw, var32.pitch, var20, var23)) {
               var32 = null;
            }

            if (var32 != null) {
               this.yaw = var32.yaw;
               this.pitch = var32.pitch;
               this.found = true;
               boolean var49 = var3.field_71158_b != null && (var3.field_71158_b.field_78900_b != 0.0F || var3.field_71158_b.field_78902_a != 0.0F);
               if (var49
                  && !S.d("WhOyMxRkUmVPQQkwZv8=", -1930371107).equals(var47)
                  && Math.abs(MathHelper.func_76142_g(var31 - this.yaw)) < 90.0F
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

               var50 = var6 + MathHelper.func_76142_g(var3.field_70177_z - var6) * (0.98F + this.random.nextFloat() * 0.01F);
               var35 = this.tellyPitch;
               this.rotationDelay = 3;
               this.tellying = true;
            } else if (this.tellying && (var3.field_70181_x > 0.0 || var3.field_70163_u > this.startY + 1)) {
               float var36 = MathHelper.func_76142_g(var50 - var6);
               float var37 = this.rotationDelay >= 2 ? 90.0F + this.random.nextFloat() * 5.0F : 30.0F + this.random.nextFloat() * 5.0F;
               if (Math.abs(var36) > var37) {
                  var50 = var6 + MathHelper.func_76131_a(var36, -var37, var37);
                  this.rotationDelay = Math.max(this.rotationDelay, 1);
               }
            } else if (var3.field_70122_E) {
               this.tellying = false;
            }

            if (var32 != null && !var13 && !this.tellying && var3.field_70122_E) {
               this.stepDrift();
               float var51 = near(var50 + this.driftYaw, var6);
               float var53 = AngleUtils.clampPitch(var35 + this.driftPitch);
               boolean var38 = landsInside(Recovered_1g.trace(var2, var43, var51, var53, var20), var32, 0.15)
                  && (!var48 || onFace(var3.func_174824_e(1.0F), var51, var53, var20, var23));
               if (var38) {
                  var50 = var51;
                  var35 = var53;
               }
            }

            float var52 = var2.field_71474_y.field_74341_c;
            float var54 = AngleUtils.quantize(var50, var6, var52, true);
            float var55 = AngleUtils.clampPitch(AngleUtils.quantize(var35, var7, var52, false));
            if (var48 && !onFace(var3.func_174824_e(1.0F), var54, var55, var20, var23)) {
               var54 = var6;
               var55 = var7;
            }

            if (var5.aim(this, 80, var54, var55, true)) {
               this.aiming = true;
               t.ensurePlaced();
               if (var13 && var24 != null && this.rotationDelay <= 0) {
                  MovingObjectPosition var39 = Recovered_1g.trace(var2, var3.func_174824_e(1.0F), var54, var55, var20);

                  for (Recovered_7.Target var41 : locate(var2, var24, var3.field_70165_t, var3.field_70163_u, var3.field_70161_v)) {
                     if (landsInside(var39, var41, 0.1)) {
                        var41.hit = var39.field_72307_f;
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

   private boolean holdBlocks(Minecraft var1, EntityPlayerSP var2) {
      if (this.heldSlot >= 0 && var2.field_71071_by.field_70461_c != this.heldSlot) {
         this.previousSlot = var2.field_71071_by.field_70461_c;
         var2.field_71071_by.field_70461_c = this.heldSlot;
      }

      if (Recovered_1g.building(var2.func_70694_bm())) {
         this.heldSlot = var2.field_71071_by.field_70461_c;
         return true;
      } else {
         return !this.autoSwitch.getBoolean() ? false : Recovered_1g.biggestSlot(var2) >= 0;
      }
   }

   @SubscribeEvent
   public void onBuildTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      EntityPlayerSP var3 = var2.field_71439_g;
      if (var1.phase == TickEvent.Phase.END
         && this.on()
         && this.aiming
         && var3 != null
         && var2.field_71441_e != null
         && var2.field_71462_r == null
         && this.autoSwitch.getBoolean()) {
         if (this.swapArmed && this.placedThisTick) {
            this.switchToBlocks(var2, var3);
            this.swapArmed = false;
         }

         ItemStack var4 = var3.func_70694_bm();
         if (Recovered_1g.building(var4)) {
            if (var4.field_77994_a <= 1) {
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

   private void switchToBlocks(Minecraft var1, EntityPlayerSP var2) {
      int var3 = Recovered_1g.biggestSlot(var2);
      if (var3 >= 0 && var3 != var2.field_71071_by.field_70461_c) {
         if (this.previousSlot < 0) {
            this.previousSlot = var2.field_71071_by.field_70461_c;
         }

         var2.field_71071_by.field_70461_c = var3;
         GameAccess.syncHeldItem(var1.field_71442_b);
         this.heldSlot = var3;
      }
   }

   private static boolean onFace(Vec3 var0, float var1, float var2, double var3, Recovered_7.Target var5) {
      float var6 = MathHelper.func_76134_b(-var1 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var7 = MathHelper.func_76126_a(-var1 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var8 = -MathHelper.func_76134_b(-var2 * (float) (Math.PI / 180.0));
      float var9 = MathHelper.func_76126_a(-var2 * (float) (Math.PI / 180.0));
      Vec3 var10 = var0.func_72441_c(var7 * var8 * var3, var9 * var3, var6 * var8 * var3);
      MovingObjectPosition var11 = new AxisAlignedBB(var5.against, var5.against.func_177982_a(1, 1, 1)).func_72327_a(var0, var10);
      return var11 != null && var11.field_178784_b == var5.face && inside(var11.field_72307_f, var5.against, var5.face, 0.1);
   }

   private static boolean landsInside(MovingObjectPosition var0, Recovered_7.Target var1, double var2) {
      return Recovered_1g.hits(var0, var1.against, var1.face) && inside(var0.field_72307_f, var1.against, var1.face, var2);
   }

   private static boolean inside(Vec3 var0, BlockPos var1, EnumFacing var2, double var3) {
      double var5 = var0.field_72450_a - var1.func_177958_n();
      double var7 = var0.field_72448_b - var1.func_177956_o();
      double var9 = var0.field_72449_c - var1.func_177952_p();
      double var11;
      double var13;
      switch (var2.func_176740_k()) {
         case X:
            var11 = var7;
            var13 = var9;
            break;
         case Y:
            var11 = var5;
            var13 = var9;
            break;
         default:
            var11 = var5;
            var13 = var7;
      }

      return var11 >= var3 && var11 <= 1.0 - var3 && var13 >= var3 && var13 <= 1.0 - var3;
   }

   private static float movementYaw(Minecraft var0, EntityPlayerSP var1) {
      float var2 = var1.field_70177_z;
      float var3 = (var0.field_71474_y.field_74351_w.func_151470_d() ? 1 : 0) - (var0.field_71474_y.field_74368_y.func_151470_d() ? 1 : 0);
      float var4 = (var0.field_71474_y.field_74370_x.func_151470_d() ? 1 : 0) - (var0.field_71474_y.field_74366_z.func_151470_d() ? 1 : 0);
      if (var3 < 0.0F) {
         var2 += 180.0F;
      }

      float var5 = var3 < 0.0F ? -0.5F : (var3 > 0.0F ? 0.5F : 1.0F);
      if (var4 > 0.0F) {
         var2 -= 90.0F * var5;
      } else if (var4 < 0.0F) {
         var2 += 90.0F * var5;
      }

      return MathHelper.func_76142_g(var2);
   }

   private static boolean moveKeys(Minecraft var0) {
      return var0.field_71474_y.field_74351_w.func_151470_d() != var0.field_71474_y.field_74368_y.func_151470_d()
         || var0.field_71474_y.field_74370_x.func_151470_d() != var0.field_71474_y.field_74366_z.func_151470_d();
   }

   private static boolean diagonal(float var0) {
      float var1 = Math.abs(var0 % 90.0F);
      return var1 > 20.0F && var1 < 70.0F;
   }

   private static float near(float var0, float var1) {
      return var1 + MathHelper.func_76142_g(var0 - var1);
   }

   private static boolean hasHeadroom(Minecraft var0, EntityPlayerSP var1) {
      return var0.field_71441_e.func_72945_a(var1, var1.func_174813_aQ().func_72317_d(0.0, 1.0, 0.0)).isEmpty();
   }

   private static BlockPos openSpot(Minecraft var0, double var1, double var3, int var5) {
      BlockPos var6 = new BlockPos(MathHelper.func_76128_c(var1), var5, MathHelper.func_76128_c(var3));
      return Recovered_1g.open(var0, var6) ? var6 : null;
   }

   private static List<Recovered_7.Target> locate(Minecraft var0, final BlockPos var1, double var2, double var4, double var6) {
      double var8 = var0.field_71442_b.func_78757_d();
      ArrayList var10 = new ArrayList();

      for (int var11 = -4; var11 <= 4; var11++) {
         for (int var12 = -4; var12 <= 0; var12++) {
            for (int var13 = -4; var13 <= 4; var13++) {
               BlockPos var14 = var1.func_177982_a(var11, var12, var13);
               double var15 = var14.func_177958_n() + 0.5 - var2;
               double var17 = var14.func_177956_o() + 0.5 - var4;
               double var19 = var14.func_177952_p() + 0.5 - var6;
               if (Recovered_1g.support(var0, var14) && !(Math.sqrt(var15 * var15 + var17 * var17 + var19 * var19) > var8)) {
                  for (EnumFacing var24 : EnumFacing.values()) {
                     if (var24 != EnumFacing.DOWN && Recovered_1g.open(var0, var14.func_177972_a(var24))) {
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
         new Comparator<BlockPos>() {
            public int compare(BlockPos var1x, BlockPos var2x) {
               return Double.compare(
                  var1x.func_177957_d(var1.func_177958_n() + 0.5, var1.func_177956_o() + 0.5, var1.func_177952_p() + 0.5),
                  var2x.func_177957_d(var1.func_177958_n() + 0.5, var1.func_177956_o() + 0.5, var1.func_177952_p() + 0.5)
               );
            }
         }
      );
      ArrayList var25 = new ArrayList();

      for (BlockPos var27 : var10) {
         EnumFacing var28 = bestFace(var27, var1);
         if (var28 != null) {
            var25.add(new Recovered_7.Target(var27, var28));
         }

         if (var25.size() >= 4) {
            break;
         }
      }

      return var25;
   }

   private static EnumFacing bestFace(BlockPos var0, BlockPos var1) {
      EnumFacing var2 = null;
      double var3 = 0.0;

      for (EnumFacing var8 : EnumFacing.values()) {
         if (var8 != EnumFacing.DOWN) {
            BlockPos var9 = var0.func_177972_a(var8);
            if (var9.func_177956_o() <= var1.func_177956_o()) {
               double var10 = var9.func_177957_d(var1.func_177958_n() + 0.5, var1.func_177956_o() + 0.5, var1.func_177952_p() + 0.5);
               if (var2 == null || var10 < var3 || var10 == var3 && var8 == EnumFacing.UP) {
                  var2 = var8;
                  var3 = var10;
               }
            }
         }
      }

      return var2;
   }

   private Recovered_7.Target aim(Minecraft var1, Recovered_7.Target var2, Vec3 var3, float var4, float var5, float var6) {
      if (!Float.isNaN(var6)) {
         Recovered_7.Target var7 = this.aimAt(var1, var2, var3, var4, var5, var6);
         if (var7 != null) {
            return var7;
         }
      }

      return this.aimAt(var1, var2, var3, var4, var5, Float.NaN);
   }

   private Recovered_7.Target aimAt(Minecraft var1, Recovered_7.Target var2, Vec3 var3, float var4, float var5, float var6) {
      BlockPos var7 = var2.against;
      EnumFacing var8 = var2.face;
      double[] var9 = INNER;
      double[] var10 = INNER;
      double[] var11 = INNER;
      switch (var8) {
         case NORTH:
            var11 = new double[]{0.0};
            break;
         case SOUTH:
            var11 = new double[]{1.0};
            break;
         case WEST:
            var9 = new double[]{0.0};
            break;
         case EAST:
            var9 = new double[]{1.0};
            break;
         case UP:
            var10 = new double[]{1.0};
            break;
         default:
            var10 = new double[]{0.0};
      }

      double var12 = var1.field_71442_b.func_78757_d();
      Recovered_7.Target var14 = null;
      float var15 = 0.0F;

      for (double var19 : var9) {
         for (double var24 : var10) {
            for (double var29 : var11) {
               float[] var31 = this.turn(
                  var7.func_177958_n() + var19 - var3.field_72450_a,
                  var7.func_177956_o() + var24 - var3.field_72448_b,
                  var7.func_177952_p() + var29 - var3.field_72449_c,
                  var4,
                  var5
               );
               if (!Float.isNaN(var6)) {
                  var31[0] = near(var6 + Math.round(MathHelper.func_76142_g(var31[0] - var6) / 45.0F) * 45.0F, var4);
               }

               MovingObjectPosition var32 = Recovered_1g.trace(var1, var3, var31[0], var31[1], var12);
               if (landsInside(var32, var2, 0.15)) {
                  float var33 = Math.abs(var31[0] - var4) + Math.abs(var31[1] - var5);
                  if (var14 == null || var33 < var15) {
                     var15 = var33;
                     var14 = new Recovered_7.Target(var7, var8);
                     var14.hit = var32.field_72307_f;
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
      float var11 = MathHelper.func_76142_g((float)(Math.atan2(var5, var1) * 180.0 / Math.PI) - 90.0F - var7);
      float var12 = MathHelper.func_76142_g((float)(-Math.atan2(var3, var9) * 180.0 / Math.PI) - var8);
      var11 = Math.abs(var11) <= 1.0F ? 0.0F : var11 * this.share();
      var12 = Math.abs(var12) <= 1.0F ? 0.0F : var12 * this.share();
      return new float[]{grid(var7 + var11), grid(var8 + var12)};
   }

   private float share() {
      return 0.5F + 0.5F * (1.0F - MathHelper.func_76131_a(this.random.nextFloat() * 0.2F - 0.1F, 0.0F, 1.0F));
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

   private boolean place(Minecraft var1, EntityPlayerSP var2, Recovered_7.Target var3) {
      if (Recovered_1g.building(var2.func_70694_bm()) && Recovered_1g.open(var1, var3.against.func_177972_a(var3.face))) {
         if (GameAccess.hittingBlock(var1.field_71442_b)) {
            var1.field_71442_b.func_78767_c();
         }

         t.notePlacementLook(RotationManager.get().getYaw(), RotationManager.get().getPitch());
         if (!var1.field_71442_b.func_178890_a(var2, var1.field_71441_e, var2.func_70694_bm(), var3.against, var3.face, var3.hit)) {
            return false;
         }

         if (this.swing.getBoolean()) {
            var2.func_71038_i();
         } else {
            var1.func_147114_u().func_147297_a(new C0APacketAnimation());
         }

         PlaceWatch.placed(S.d("B7PCLbkk6W8WgClhysSvjQ==", 2119508503), var3.against.func_177972_a(var3.face));
         Recovered_35.notePlacedBlock();
         this.placedThisTick = true;
         return true;
      } else {
         return false;
      }
   }

   private void turnBack(EntityPlayerSP var1, RotationManager var2, boolean var3) {
      if (var3) {
         this.returnLeft = 3;
         this.restoreSlot(Minecraft.func_71410_x());
      }

      if (this.returnLeft > 0 && !var2.takenOver(this)) {
         float var4 = var2.getSentYaw();
         float var5 = var2.getSentPitch();
         float var6 = 1.0F / this.returnLeft--;
         float var7 = var4 + (var1.field_70177_z - var4) * var6;
         float var8 = var5 + (var1.field_70125_A - var5) * var6;
         if (this.returnLeft > 0) {
            var2.aim(this, 10, var7, var8, true);
         }
      } else {
         this.returnLeft = 0;
      }
   }

   private void restoreSlot(Minecraft var1) {
      if (this.previousSlot >= 0 && var1.field_71439_g != null) {
         var1.field_71439_g.field_71071_by.field_70461_c = this.previousSlot;
         GameAccess.syncHeldItem(var1.field_71442_b);
      }

      this.previousSlot = -1;
      this.heldSlot = -1;
   }

   @Override
   protected void onInput(MovementInput var1) {
      EntityPlayerSP var2 = Minecraft.func_71410_x().field_71439_g;
      if (var2 != null && this.aiming && this.stage > 0 && var2.field_70122_E && (var1.field_78900_b != 0.0F || var1.field_78902_a != 0.0F)) {
         var1.field_78901_c = true;
      }
   }

   @Override
   protected void onPreMove(EntityPlayerSP var1) {
      if (this.aiming && !this.sprint.getBoolean() && !this.tellying && var1.func_70051_ag()) {
         var1.func_70031_b(false);
      }
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      BlockPos var2 = this.spot;
      if (this.on() && this.showTarget.getBoolean() && var2 != null) {
         AxisAlignedBB var3 = WorldDraw.relative(new AxisAlignedBB(var2, var2.func_177982_a(1, 1, 1)));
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
      Minecraft var2 = Minecraft.func_71410_x();
      if (var2.field_71439_g != null && !var2.field_71474_y.field_74319_N) {
         this.blocks.draw(var2, var1.resolution, this.on() && this.counter.getBoolean(), this.glow.getBoolean());
      }
   }

   @Override
   protected void onDisable() {
      this.spot = null;
      this.restoreSlot(Minecraft.func_71410_x());
   }

   private static final class Target {
      final BlockPos against;
      final EnumFacing face;
      Vec3 hit;
      float yaw;
      float pitch;

      Target(BlockPos var1, EnumFacing var2) {
         this.against = var1;
         this.face = var2;
      }

      BlockPos spot() {
         return this.against.func_177972_a(this.face);
      }
   }
}
