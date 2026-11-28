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

public final class Recovered_1f extends Mod {
   public static final int PRIORITY = 80;
   public static final String DEFAULT = S.d("6uAy2IvF6l4wbjH0wHE=", 1419512062);
   public static final String BACKWARDS = S.d("rEzvNwgqbHiAllWomUdvnhDG", -951189180);
   public static final String SIDEWAYS = S.d("Vyp1RfKmcgiyohA51K6pWw==", -888541442);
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
   private final Recovered_1d blocks = new Recovered_1d();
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
   private static Recovered_1f instance;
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
      Recovered_1f var0 = instance;
      return var0 != null && var0.aiming && !var0.sprint.getBoolean() && !var0.tellying;
   }

   public Recovered_1f(Configuration var1) {
      super(
         var1,
         S.d("NFfCVPFd4+vLeEo6zw4LGQ==", -1137092759),
         S.d("kJlIDJtpIkujAYri", -468701109),
         S.d("00jlBaETXz9PQTTu1o7Yp04srzC4VJY3/S5LuQGY7o8rMI0UUY11OhVNWm2q4IxB16g7WdC6xjshfcCWSDaLVcICs7dHk29A", -298793998)
      );
      instance = this;
      Claims.register(this, 80, new Claims.Holder() {
         @Override
         public boolean holds(Claims.Resource var1) {
            return Recovered_1f.this.aiming && var1 != Claims.Resource.ATTACK;
         }
      });
      var1.getCategory(this.cat).remove(S.d("h/KvS33ZRTSXjNryqHbeo7oTAoQ=", 944606078));
      var1.getCategory(this.cat).remove(S.d("kKH8Wvo1GvGssg==", 1280496077));
      var1.getCategory(this.cat).remove(S.d("6eCYjnGDybUb5w==", 1953156369));
      this.rotation = this.mode(
         S.d("1edWOOlqzheyNvfpTPw6nw==", -2003942560),
         S.d("RHqqVPgjXrE=", -553173678),
         S.d("XArytMiEUSJGuk61NMVaJRd0", 1652198336),
         new String[]{S.d("SJ6us0xDVbl+nGKoGDs=", -252540972), S.d("m49oIk4GRsd//mZl8GQwbxqC", 1792399968), S.d("0oAbNoHSxdX5Ina59jf54A==", -1336983799)},
         S.d(
            "HUsAQy8XXLHl8lJN8nKYmpUiRF2RsheFKr34edT1RNok7reS4/bjGvuKiqOTBBWyC8S2Dg9c+5Q8DhNNmYlw0AXEY94GzI2Z6PdOqwPUtlgWmQHwZgpK2mt6kKUt3lf/zm37Gr3HWVdCtld6oDaOXLMX4l6ZMEZUVQQN8BISlEMct9zHPDgu5v1dWGhYUKR+/3vLsL1LEfBeMe5zxrtTnBl9sgWcY2TvStaFPk9XXdnVdtCd0bG7k4qnsYJYNElpc1aUrRxC//5GeLZmGiL6sOugqF/zQloTO2sLBwN790o3Qq3h/cDMQk5x7SvaLKUv+UggYwUzq9FwS+nx+CaB8mmy3ecegRQ7",
            -1074209693
         )
      );
      this.keepY = this.bool(
         S.d("3QKo0S6GZ4B1oeta3JAHpg==", 1614463404),
         S.d("e64AVxR+Fb+VQTw+", -16114354),
         false,
         S.d(
            "skIUJgxWa4pBl+eqRLTHVb2xLthIn1QtTLXUUygio7zpgOhar2QGDOBVZJj+N5MHMRfTRO3LbvHd2jvGM68iVl7P7hmSWrD1wsFLQxcr22lK54n40q8AxsmSeac3tVbMUihDz4Fz5YWdqcoad/GqXkZS",
            1448918073
         )
      );
      this.keepYOnUse = this.bool(
         S.d("IJNA8wKf58s6fYV2ovcYyA==", 501463595),
         S.d("kZaiQtU8hXj9e6elihm3BEVjn7Cu2GAZFGwZf0rcvlFIp+4hKRqleA3q", -1662144315),
         false,
         S.d("EqZEr8Oxc2RqRUdK/AdcbDq4JO2a1LggEVrT8uHVcyJp+I+Go3owz2EnO4PQ8M4abE4vCQrEI74fkyS5Hg4mIKBcI45ltnsZ4AeV2w==", 976561499)
      );
      this.shownWhen(this.keepYOnUse, this.whenOn(this.keepY));
      this.tower = this.bool(
         S.d("ym+GyMc+/5M646VLSL+0eQ==", 1395603946),
         S.d("UaxedDoZIZSHug==", -556869969),
         false,
         S.d("T6Me73PQ2tsUjYkAbbVuOVHcNRzh9IIO8I4k76fvYclJRAvrQkjlCBjPmGfgd8TDKK0fXxiqg4Ob79pE", -1237798486)
      );
      this.multiPlace = this.bool(
         S.d("xkLgGK/OsW6JthPyP9om6g==", -566607236),
         S.d("c+ZGRzNaWit7dytWzikBKrqNc97SXg==", 296260473),
         true,
         S.d("dkRS4OCWhM6FQqlKZAqkgd0VeDwPTq7ztrdveAA8nAfDyrZPl0t/+TUAPhxM0kky6BfpD0WyAdQ6sxvJ19e+0YlN6Hoi6xoSA3/KBW1xvcBCcLDA", -1975442494)
      );
      this.swing = this.bool(
         S.d("5kllOL+KE78X8qpCqtk=", 483780805),
         S.d("MX6EWC8y7zuGIA==", -1413719899),
         true,
         S.d("xFf0pqm234icrH/0hMHknEDyClTr45bN5bz9dVFutmPRVEbbFTl5tSd2NxEI1bDJTrWd+8ugoxRZNTYByq0Jkrym8yzSeQ==", 542073278)
      );
      this.autoSwitch = this.bool(
         S.d("9emUnNFBAzWt0RiKb6Q=", -950725180),
         S.d("HsKOtZXz0A9n9N3h/X2R0K29J7PnBg==", 1380972582),
         true,
         S.d("M/uTSMTaBPpL7303x6+TY3mitmlRtRwkwJ7P/zc+dA3rC4aQx481XReD+s99Uygbg7Ti4QDHONTLFN6eKTQZ2gjo86fRvn2sUXCAs9E9gci09gayYCfRb+L29YHOVw==", 1609587767)
      );
      this.sprint = this.bool(
         S.d("8oKi7JTcQHsD57UBdRjL8g==", -1297207183),
         S.d("qdgFCfbJcU3YFyTv", -328583371),
         false,
         S.d("m1XVwUC8p63rQmwLY3+y2xALMX8bMeJJjMInqPr1CuFrI8CmEUzkKQ2dtWVBmU8iLz+aj6GbiVWi36bvbKdzYAxPrfSA4unDJXtrkDUkyARFq8aWtzkICw==", 111463811)
      );
      this.counter = this.bool(
         S.d("21lxpCXijHRS/wBC3cI=", -71917130),
         S.d("8nth8kHW2fcHGN4v81yLgOphMasHsA==", 916858313),
         true,
         S.d("uqOfqgYwxD97y91daOoFpR+93KueKPnmTrowqlwDXheYMFaqmEpubm/bRHUgn+hhqnR1ZxUhcVgJFQtPhtnmTax8ZlLV86ZjX5ugTaXQJxDBzN5Upy4=", -1725701750)
      );
      this.showTarget = this.bool(
         S.d("EYI+oxeJiuO10XZAdtc=", -1086796673),
         S.d("vUMN0NHIB+lmvvK37TVvge7l+/VHHQ==", 1070396606),
         true,
         S.d("TAuAVpZW4FWkL59+J3oNqTkur+pRoUwzhfWUyan98Itf7U2mz1u392afYUP10GG6wxs7FKyZBZJdPUrb7BPp7w==", -145620891)
      );
      this.glow = this.bool(
         S.d("8lm/PPZfovIzbLEuuvU=", -950390973),
         S.d("iVXfvRMvECw=", 157014319),
         true,
         S.d("uMP/RPHdEO+NWGgvwcVnZ19ErsjmH1CS9w31zQ4+RpOywwMoHwYq64vAFVmqtQaZQhOVmA7e5rSb4A==", -526996937)
      );
   }

   @Override
   public String suffix() {
      return this.rotation.getString();
   }

   @Override
   protected void onEnable() {
      Minecraft var1 = Minecraft.getMinecraft();
      this.startY = var1.thePlayer != null ? MathHelper.floor_double(var1.thePlayer.posY) : 256;
      this.lastX = var1.thePlayer != null ? var1.thePlayer.posX : 0.0;
      this.lastZ = var1.thePlayer != null ? var1.thePlayer.posZ : 0.0;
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
      Minecraft var2 = Minecraft.getMinecraft();
      EntityPlayerSP var3 = var2.thePlayer;
      if (var1.phase == TickEvent.Phase.START && var1.player == var3 && var3 != null && var2.theWorld != null) {
         boolean var4 = this.aiming;
         this.aiming = false;
         this.spot = null;
         this.placedThisTick = false;
         RotationManager var5 = RotationManager.get();
         if (this.on()
            && var2.currentScreen == null
            && !Claims.blocked(this, Claims.Resource.LOOK)
            && !var3.capabilities.isFlying
            && Recovered_1e.count(var3) > 0
            && this.holdBlocks(var2, var3)) {
            this.returnLeft = 0;
            if (this.rotationDelay > 0) {
               this.rotationDelay--;
            }

            float var6 = var5.getSentYaw();
            float var7 = var5.getSentPitch();
            boolean var8 = moveKeys(var2);
            boolean var9 = var2.gameSettings.keyBindJump.isKeyDown();
            if (var3.onGround) {
               if (this.stage > 0) {
                  this.stage--;
               }

               if (this.stage == 0
                  && this.keepY.getBoolean()
                  && !var9
                  && (!this.keepYOnUse.getBoolean() || Mouse.isButtonDown(1) || var2.gameSettings.keyBindUseItem.isKeyDown())) {
                  this.stage = 1;
               }

               this.startY = MathHelper.floor_double(var3.posY);
            }

            int var10 = MathHelper.floor_double(var3.posY);
            int var11 = (this.stage > 0 ? Math.min(this.startY, var10) : var10) - 1;
            boolean var12 = var3.onGround && var8 && hasHeadroom(var2, var3) && (this.stage > 0 || this.tower.getBoolean() && var9);
            boolean var13 = this.tellying && !var3.onGround;
            double var14 = var3.posX + (var3.posX - this.lastX);
            double var16 = var3.posZ + (var3.posZ - this.lastZ);
            double var18 = var3.posY + (var3.onGround ? 0.0 : var3.motionY);
            this.lastX = var3.posX;
            this.lastZ = var3.posZ;
            double var20 = var2.playerController.getBlockReachDistance();
            boolean var22 = false;
            Recovered_1f.Target var23 = null;
            BlockPos var24 = openSpot(var2, var3.posX, var3.posZ, var11);
            if (var24 != null && this.rotationDelay <= 0 && !var12 && !var13 && var4) {
               MovingObjectPosition var25 = Recovered_1e.trace(var2, var3.getPositionEyes(1.0F), var6, var7, var20);

               for (Recovered_1f.Target var27 : locate(var2, var24, var3.posX, var3.posY, var3.posZ)) {
                  if (landsInside(var25, var27, 0.1)) {
                     var27.hit = var25.hitVec;
                     var22 = this.place(var2, var3, var27);
                     var23 = var22 ? var27 : null;
                     break;
                  }
               }
            }

            if (var22 && this.multiPlace.getBoolean()) {
               BlockPos var42 = new BlockPos(MathHelper.floor_double(var14), var11, MathHelper.floor_double(var16));
               if (Recovered_1e.open(var2, var42)) {
                  MovingObjectPosition var44 = Recovered_1e.trace(var2, var3.getPositionEyes(1.0F), var6, var7, var20);
                  if (var44 != null
                     && var44.typeOfHit == MovingObjectType.BLOCK
                     && var42.equals(var44.getBlockPos().offset(var44.sideHit))
                     && var44.sideHit != EnumFacing.DOWN) {
                     Recovered_1f.Target var46 = new Recovered_1f.Target(var44.getBlockPos(), var44.sideHit);
                     var46.hit = var44.hitVec;
                     this.place(var2, var3, var46);
                  }
               }
            }

            Vec3 var43 = var13 ? var3.getPositionEyes(1.0F) : new Vec3(var14, var18 + var3.getEyeHeight(), var16);
            BlockPos var45 = var13 ? var24 : openSpot(var2, var14, var16, var11);
            if (var45 == null && !var13) {
               var45 = openSpot(var2, var3.posX, var3.posZ, var11);
            }

            String var47 = this.rotation.getString();
            float var28 = movementYaw(var2, var3);
            float var29 = near(var28 - 180.0F, var6);
            float var30 = diagonal(var28) ? var29 : near(var28 - 135.0F * ((var28 + 180.0F) % 90.0F < 45.0F ? 1.0F : -1.0F), var6);
            float var31 = S.d("U3MIkZKKrFvHJ/wiQpp3ZFDn", -914321553).equals(var47) ? var29 : var30;
            if (!this.looked) {
               this.yaw = var31;
               this.pitch = 85.0F;
               this.looked = true;
            } else if (!this.found) {
               this.yaw = var31;
            }

            Recovered_1f.Target var32 = null;
            if (var45 != null) {
               for (Recovered_1f.Target var34 : var13 ? locate(var2, var45, var3.posX, var3.posY, var3.posZ) : locate(var2, var45, var14, var18, var16)) {
                  var32 = this.aim(
                     var2, var34, var43, near(this.yaw, var6), this.pitch, S.d("0kKBIOGEb2vyJTBJIaA=", 1012890429).equals(var47) ? var28 : Float.NaN
                  );
                  if (var32 != null) {
                     break;
                  }
               }
            }

            boolean var48 = var23 != null && !this.tellying;
            if (var32 != null && var48 && !onFace(var3.getPositionEyes(1.0F), var32.yaw, var32.pitch, var20, var23)) {
               var32 = null;
            }

            if (var32 != null) {
               this.yaw = var32.yaw;
               this.pitch = var32.pitch;
               this.found = true;
               boolean var49 = var3.movementInput != null && (var3.movementInput.moveForward != 0.0F || var3.movementInput.moveStrafe != 0.0F);
               if (var49
                  && !S.d("J09eDmxO8toK5Ll3oI0=", 1588987609).equals(var47)
                  && Math.abs(MathHelper.wrapAngleTo180_float(var31 - this.yaw)) < 90.0F
                  && landsInside(Recovered_1e.trace(var2, var43, var31, this.pitch, var20), var32, 0.15)) {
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

               var50 = var6 + MathHelper.wrapAngleTo180_float(var3.rotationYaw - var6) * (0.98F + this.random.nextFloat() * 0.01F);
               var35 = this.tellyPitch;
               this.rotationDelay = 3;
               this.tellying = true;
            } else if (this.tellying && (var3.motionY > 0.0 || var3.posY > this.startY + 1)) {
               float var36 = MathHelper.wrapAngleTo180_float(var50 - var6);
               float var37 = this.rotationDelay >= 2 ? 90.0F + this.random.nextFloat() * 5.0F : 30.0F + this.random.nextFloat() * 5.0F;
               if (Math.abs(var36) > var37) {
                  var50 = var6 + MathHelper.clamp_float(var36, -var37, var37);
                  this.rotationDelay = Math.max(this.rotationDelay, 1);
               }
            } else if (var3.onGround) {
               this.tellying = false;
            }

            if (var32 != null && !var13 && !this.tellying && var3.onGround) {
               this.stepDrift();
               float var51 = near(var50 + this.driftYaw, var6);
               float var53 = AngleUtils.clampPitch(var35 + this.driftPitch);
               boolean var38 = landsInside(Recovered_1e.trace(var2, var43, var51, var53, var20), var32, 0.15)
                  && (!var48 || onFace(var3.getPositionEyes(1.0F), var51, var53, var20, var23));
               if (var38) {
                  var50 = var51;
                  var35 = var53;
               }
            }

            float var52 = var2.gameSettings.mouseSensitivity;
            float var54 = AngleUtils.quantize(var50, var6, var52, true);
            float var55 = AngleUtils.clampPitch(AngleUtils.quantize(var35, var7, var52, false));
            if (var48 && !onFace(var3.getPositionEyes(1.0F), var54, var55, var20, var23)) {
               var54 = var6;
               var55 = var7;
            }

            if (var5.aim(this, 80, var54, var55, true)) {
               this.aiming = true;
               j.ensurePlaced();
               if (var13 && var24 != null && this.rotationDelay <= 0) {
                  MovingObjectPosition var39 = Recovered_1e.trace(var2, var3.getPositionEyes(1.0F), var54, var55, var20);

                  for (Recovered_1f.Target var41 : locate(var2, var24, var3.posX, var3.posY, var3.posZ)) {
                     if (landsInside(var39, var41, 0.1)) {
                        var41.hit = var39.hitVec;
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
      if (this.heldSlot >= 0 && var2.inventory.currentItem != this.heldSlot) {
         this.previousSlot = var2.inventory.currentItem;
         var2.inventory.currentItem = this.heldSlot;
      }

      if (Recovered_1e.building(var2.getHeldItem())) {
         this.heldSlot = var2.inventory.currentItem;
         return true;
      } else {
         return !this.autoSwitch.getBoolean() ? false : Recovered_1e.biggestSlot(var2) >= 0;
      }
   }

   @SubscribeEvent
   public void onBuildTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      EntityPlayerSP var3 = var2.thePlayer;
      if (var1.phase == TickEvent.Phase.END
         && this.on()
         && this.aiming
         && var3 != null
         && var2.theWorld != null
         && var2.currentScreen == null
         && this.autoSwitch.getBoolean()) {
         if (this.swapArmed && this.placedThisTick) {
            this.switchToBlocks(var2, var3);
            this.swapArmed = false;
         }

         ItemStack var4 = var3.getHeldItem();
         if (Recovered_1e.building(var4)) {
            if (var4.stackSize <= 1) {
               this.swapArmed = true;
            }
         } else if (Recovered_1e.biggestSlot(var3) >= 0) {
            this.switchToBlocks(var2, var3);
            this.swapArmed = false;
         }
      } else {
         this.swapArmed = false;
      }
   }

   private void switchToBlocks(Minecraft var1, EntityPlayerSP var2) {
      int var3 = Recovered_1e.biggestSlot(var2);
      if (var3 >= 0 && var3 != var2.inventory.currentItem) {
         if (this.previousSlot < 0) {
            this.previousSlot = var2.inventory.currentItem;
         }

         var2.inventory.currentItem = var3;
         GameAccess.syncHeldItem(var1.playerController);
         this.heldSlot = var3;
      }
   }

   private static boolean onFace(Vec3 var0, float var1, float var2, double var3, Recovered_1f.Target var5) {
      float var6 = MathHelper.cos(-var1 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var7 = MathHelper.sin(-var1 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var8 = -MathHelper.cos(-var2 * (float) (Math.PI / 180.0));
      float var9 = MathHelper.sin(-var2 * (float) (Math.PI / 180.0));
      Vec3 var10 = var0.addVector(var7 * var8 * var3, var9 * var3, var6 * var8 * var3);
      MovingObjectPosition var11 = new AxisAlignedBB(var5.against, var5.against.add(1, 1, 1)).calculateIntercept(var0, var10);
      return var11 != null && var11.sideHit == var5.face && inside(var11.hitVec, var5.against, var5.face, 0.1);
   }

   private static boolean landsInside(MovingObjectPosition var0, Recovered_1f.Target var1, double var2) {
      return Recovered_1e.hits(var0, var1.against, var1.face) && inside(var0.hitVec, var1.against, var1.face, var2);
   }

   private static boolean inside(Vec3 var0, BlockPos var1, EnumFacing var2, double var3) {
      double var5 = var0.xCoord - var1.getX();
      double var7 = var0.yCoord - var1.getY();
      double var9 = var0.zCoord - var1.getZ();
      double var11;
      double var13;
      switch (var2.getAxis()) {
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
      float var2 = var1.rotationYaw;
      float var3 = (var0.gameSettings.keyBindForward.isKeyDown() ? 1 : 0) - (var0.gameSettings.keyBindBack.isKeyDown() ? 1 : 0);
      float var4 = (var0.gameSettings.keyBindLeft.isKeyDown() ? 1 : 0) - (var0.gameSettings.keyBindRight.isKeyDown() ? 1 : 0);
      if (var3 < 0.0F) {
         var2 += 180.0F;
      }

      float var5 = var3 < 0.0F ? -0.5F : (var3 > 0.0F ? 0.5F : 1.0F);
      if (var4 > 0.0F) {
         var2 -= 90.0F * var5;
      } else if (var4 < 0.0F) {
         var2 += 90.0F * var5;
      }

      return MathHelper.wrapAngleTo180_float(var2);
   }

   private static boolean moveKeys(Minecraft var0) {
      return var0.gameSettings.keyBindForward.isKeyDown() != var0.gameSettings.keyBindBack.isKeyDown()
         || var0.gameSettings.keyBindLeft.isKeyDown() != var0.gameSettings.keyBindRight.isKeyDown();
   }

   private static boolean diagonal(float var0) {
      float var1 = Math.abs(var0 % 90.0F);
      return var1 > 20.0F && var1 < 70.0F;
   }

   private static float near(float var0, float var1) {
      return var1 + MathHelper.wrapAngleTo180_float(var0 - var1);
   }

   private static boolean hasHeadroom(Minecraft var0, EntityPlayerSP var1) {
      return var0.theWorld.getCollidingBoundingBoxes(var1, var1.getEntityBoundingBox().offset(0.0, 1.0, 0.0)).isEmpty();
   }

   private static BlockPos openSpot(Minecraft var0, double var1, double var3, int var5) {
      BlockPos var6 = new BlockPos(MathHelper.floor_double(var1), var5, MathHelper.floor_double(var3));
      return Recovered_1e.open(var0, var6) ? var6 : null;
   }

   private static List<Recovered_1f.Target> locate(Minecraft var0, final BlockPos var1, double var2, double var4, double var6) {
      double var8 = var0.playerController.getBlockReachDistance();
      ArrayList var10 = new ArrayList();

      for (int var11 = -4; var11 <= 4; var11++) {
         for (int var12 = -4; var12 <= 0; var12++) {
            for (int var13 = -4; var13 <= 4; var13++) {
               BlockPos var14 = var1.add(var11, var12, var13);
               double var15 = var14.getX() + 0.5 - var2;
               double var17 = var14.getY() + 0.5 - var4;
               double var19 = var14.getZ() + 0.5 - var6;
               if (Recovered_1e.support(var0, var14) && !(Math.sqrt(var15 * var15 + var17 * var17 + var19 * var19) > var8)) {
                  for (EnumFacing var24 : EnumFacing.values()) {
                     if (var24 != EnumFacing.DOWN && Recovered_1e.open(var0, var14.offset(var24))) {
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
                  var1x.distanceSqToCenter(var1.getX() + 0.5, var1.getY() + 0.5, var1.getZ() + 0.5),
                  var2x.distanceSqToCenter(var1.getX() + 0.5, var1.getY() + 0.5, var1.getZ() + 0.5)
               );
            }
         }
      );
      ArrayList var25 = new ArrayList();

      for (BlockPos var27 : var10) {
         EnumFacing var28 = bestFace(var27, var1);
         if (var28 != null) {
            var25.add(new Recovered_1f.Target(var27, var28));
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
            BlockPos var9 = var0.offset(var8);
            if (var9.getY() <= var1.getY()) {
               double var10 = var9.distanceSqToCenter(var1.getX() + 0.5, var1.getY() + 0.5, var1.getZ() + 0.5);
               if (var2 == null || var10 < var3 || var10 == var3 && var8 == EnumFacing.UP) {
                  var2 = var8;
                  var3 = var10;
               }
            }
         }
      }

      return var2;
   }

   private Recovered_1f.Target aim(Minecraft var1, Recovered_1f.Target var2, Vec3 var3, float var4, float var5, float var6) {
      if (!Float.isNaN(var6)) {
         Recovered_1f.Target var7 = this.aimAt(var1, var2, var3, var4, var5, var6);
         if (var7 != null) {
            return var7;
         }
      }

      return this.aimAt(var1, var2, var3, var4, var5, Float.NaN);
   }

   private Recovered_1f.Target aimAt(Minecraft var1, Recovered_1f.Target var2, Vec3 var3, float var4, float var5, float var6) {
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

      double var12 = var1.playerController.getBlockReachDistance();
      Recovered_1f.Target var14 = null;
      float var15 = 0.0F;

      for (double var19 : var9) {
         for (double var24 : var10) {
            for (double var29 : var11) {
               float[] var31 = this.turn(var7.getX() + var19 - var3.xCoord, var7.getY() + var24 - var3.yCoord, var7.getZ() + var29 - var3.zCoord, var4, var5);
               if (!Float.isNaN(var6)) {
                  var31[0] = near(var6 + Math.round(MathHelper.wrapAngleTo180_float(var31[0] - var6) / 45.0F) * 45.0F, var4);
               }

               MovingObjectPosition var32 = Recovered_1e.trace(var1, var3, var31[0], var31[1], var12);
               if (landsInside(var32, var2, 0.15)) {
                  float var33 = Math.abs(var31[0] - var4) + Math.abs(var31[1] - var5);
                  if (var14 == null || var33 < var15) {
                     var15 = var33;
                     var14 = new Recovered_1f.Target(var7, var8);
                     var14.hit = var32.hitVec;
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
      float var11 = MathHelper.wrapAngleTo180_float((float)(Math.atan2(var5, var1) * 180.0 / Math.PI) - 90.0F - var7);
      float var12 = MathHelper.wrapAngleTo180_float((float)(-Math.atan2(var3, var9) * 180.0 / Math.PI) - var8);
      var11 = Math.abs(var11) <= 1.0F ? 0.0F : var11 * this.share();
      var12 = Math.abs(var12) <= 1.0F ? 0.0F : var12 * this.share();
      return new float[]{grid(var7 + var11), grid(var8 + var12)};
   }

   private float share() {
      return 0.5F + 0.5F * (1.0F - MathHelper.clamp_float(this.random.nextFloat() * 0.2F - 0.1F, 0.0F, 1.0F));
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

   private boolean place(Minecraft var1, EntityPlayerSP var2, Recovered_1f.Target var3) {
      if (Recovered_1e.building(var2.getHeldItem()) && Recovered_1e.open(var1, var3.against.offset(var3.face))) {
         if (GameAccess.hittingBlock(var1.playerController)) {
            var1.playerController.resetBlockRemoving();
         }

         j.notePlacementLook(RotationManager.get().getYaw(), RotationManager.get().getPitch());
         if (!var1.playerController.onPlayerRightClick(var2, var1.theWorld, var2.getHeldItem(), var3.against, var3.face, var3.hit)) {
            return false;
         }

         if (this.swing.getBoolean()) {
            var2.swingItem();
         } else {
            var1.getNetHandler().addToSendQueue(new C0APacketAnimation());
         }

         PlaceWatch.placed(S.d("P3iw0memKQ0s+1QcmMpjbw==", -2112413241), var3.against.offset(var3.face));
         f.notePlacedBlock();
         this.placedThisTick = true;
         return true;
      } else {
         return false;
      }
   }

   private void turnBack(EntityPlayerSP var1, RotationManager var2, boolean var3) {
      if (var3) {
         this.returnLeft = 3;
         this.restoreSlot(Minecraft.getMinecraft());
      }

      if (this.returnLeft > 0 && !var2.takenOver(this)) {
         float var4 = var2.getSentYaw();
         float var5 = var2.getSentPitch();
         float var6 = 1.0F / this.returnLeft--;
         float var7 = var4 + (var1.rotationYaw - var4) * var6;
         float var8 = var5 + (var1.rotationPitch - var5) * var6;
         if (this.returnLeft > 0) {
            var2.aim(this, 10, var7, var8, true);
         }
      } else {
         this.returnLeft = 0;
      }
   }

   private void restoreSlot(Minecraft var1) {
      if (this.previousSlot >= 0 && var1.thePlayer != null) {
         var1.thePlayer.inventory.currentItem = this.previousSlot;
         GameAccess.syncHeldItem(var1.playerController);
      }

      this.previousSlot = -1;
      this.heldSlot = -1;
   }

   @Override
   protected void onInput(MovementInput var1) {
      EntityPlayerSP var2 = Minecraft.getMinecraft().thePlayer;
      if (var2 != null && this.aiming && this.stage > 0 && var2.onGround && (var1.moveForward != 0.0F || var1.moveStrafe != 0.0F)) {
         var1.jump = true;
      }
   }

   @Override
   protected void onPreMove(EntityPlayerSP var1) {
      if (this.aiming && !this.sprint.getBoolean() && !this.tellying && var1.isSprinting()) {
         var1.setSprinting(false);
      }
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      BlockPos var2 = this.spot;
      if (this.on() && this.showTarget.getBoolean() && var2 != null) {
         AxisAlignedBB var3 = WorldDraw.relative(new AxisAlignedBB(var2, var2.add(1, 1, 1)));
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
      Minecraft var2 = Minecraft.getMinecraft();
      if (var2.thePlayer != null && !var2.gameSettings.hideGUI) {
         this.blocks.draw(var2, var1.resolution, this.on() && this.counter.getBoolean(), this.glow.getBoolean());
      }
   }

   @Override
   protected void onDisable() {
      this.spot = null;
      this.restoreSlot(Minecraft.getMinecraft());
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
         return this.against.offset(this.face);
      }
   }
}
