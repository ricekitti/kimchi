package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderGameOverlayEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.module.Mod;
import com.snowy.util.GameAccess;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.EnumFacing.Axis;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;

public final class Recovered_16 extends Mod {
   public static final String SELECT_NONE = S.d("JKBk45NcN24=", -1216497304);
   public static final String SELECT_DEPLETION = S.d("obcZA5om7acdVQhf81jy4+lLK3B+5Ejg", 2141808311);
   public static final String SELECT_ALWAYS = S.d("oiQUGmoJSa34eH5i", 665660083);
   private static final float TICK_MS = 50.0F;
   private static final float LOOKING_DOWN = 70.0F;
   private static final double DIAGONAL_FROM = 20.0;
   private final Property edgeOffset;
   private final Property unsneakDelay;
   private final Property speedCheck;
   private final Property selectBlocks;
   private static final double SPEED_EDGE = 0.1;
   private static final int SPEED_UNSNEAK_MS = 150;
   private final Property randomize;
   private final Property sneakOnJump;
   private final Property avoidDoubleSneak;
   private final Property requireSneak;
   private final Property holdingBlocks;
   private final Property lookingDown;
   private final Property notForward;
   private final Property counter;
   private final Property glow;
   private final Recovered_1d blocks = new Recovered_1d();
   private final Random random = new Random();
   private boolean sneakOwned;
   private float unsneakCountdown;
   private int placementCooldown;
   private int heldBlockGrace;
   private boolean wasHoldingBlocks;
   private int lastClickTick = Integer.MIN_VALUE;
   private int depletedTick = Integer.MIN_VALUE;
   private boolean swapArmed;
   private int remaining = -1;
   private int remainingSlot = -1;
   private int preSlot = -1;
   private int preSize = -1;
   private static Recovered_16 instance;
   private boolean inputGate;
   private boolean actionGate;
   private float edgeRandom;
   private float delayRandom;

   public Recovered_16(Configuration var1) {
      super(
         var1,
         S.d("PZAq+Ov46V3jh2Y+H8Mn1Y1NphlIoDE88YQ=", -812401878),
         S.d("x4n90Fx4m5COx8CB", 1837753415),
         S.d("MIn7jFuY9eiW/9f7SDWqyZ4do+z58BgPIpLuFC7+lOyrykZAASXMPLgJVHCME8Y2dZjmXcyUw3HvIdeS315ODiguJYzlzSJc", -1005881146)
      );
      instance = this;
      var1.getCategory(this.cat).remove(S.d("OcQb38oW9tpV5YdIoL+N6N1ZV5UkXUltQDv8d0UkNVorjKRGOC8=", 229567563));
      var1.getCategory(this.cat).remove(S.d("DUs+DltAStkLdGV3aNzcvFzAs+F5fgmCY3kpPQ==", -1507521857));
      this.edgeOffset = this.dec(
         S.d("Lf8UMIZtN5M=", -1602322023),
         S.d("r/rZRPNuMd0YHx5uTVbGm3E/gLKT7Q==", -1114837990),
         0.0,
         0.0,
         0.3,
         S.d("07mcjxnKyyMZX3yg6PU=", 747727810),
         S.d("9w3+B3QgrEJbz7Du1UEyy/we1+Nubqmxj4g3hKD64O1gZijkQv8YsvqCj5ST4VK5zAUQuS41cbqgwcjPa16HKg2fQ/jdOokwLa7FAhS6tbRVAVqxRXOXQDEBV13jOoN3", -2140836296)
      );
      this.unsneakDelay = this.num(
         S.d("3yUewYllN8s=", -1321657569),
         S.d("Fj9g+l7KHnQwGA5LMXJdsRxuW9jybILBsr4=", -617289312),
         50,
         50,
         500,
         S.d("aVfAoQ==", -1462401120),
         S.d("fYoezAkAX7nyD1CytwSQqVqZ/FCRMuJWkhGHgMb9fQx02Bx/ebiBiYdgiTFMQI+fdST0qOK1N5TCg22YrxM1eQ==", 1774954023)
      );
      if (this.unsneakDelay.getInt(50) < 50) {
         this.unsneakDelay.set(50);
      }

      this.speedCheck = this.bool(
         S.d("3nBOcmBWJtw=", 1662890036),
         S.d("ZWXbRm7Cd9AaXbKXo/nMRBh/Y/6bQA==", 1506646586),
         false,
         S.d(
            "tKEqrfsj/gWWU4MPxQMUpVhTI6GawXOi3JOQyI3hYeZTPOlNko2QpZK3UnprrKEpg2b0Y7lqFzolulUPbuWUoQMqhubiLVPF3lAYQafY81MRaVfIl//74ywBu1JgpBXBriMmq7ivcY/0sQD82wyuqtjNZM48EQmBXCCb/ntcUHwV0lsJCZV5DCOmNahuNDGGmzDzbekfMFIb1RbTi9jzydJjfcxyyXP7HALCDam4RaCGcoVCs2+kFgKNkWeBZfga3QgkD6ej",
            965866228
         )
      );
      this.selectBlocks = this.mode(
         S.d("DKPPK3M4vxg=", -105457059),
         S.d("l1vokaHE541qSqXL9r5GAAHZF9aVp3SFWpg=", -571484553),
         S.d("rYFJoCzEfnE=", -2047603439),
         new String[]{S.d("rpk+kqgY4dk=", -1526147342), S.d("xWynwUucLSlCy7v7vLd+FtY3e0bs15fM", 607995075), S.d("3Nzgj7sSe1zW5BzM", -1766068713)},
         S.d(
            "zlOxZaBRfxuMX4YPxYyJ8xJakQVnPdzJ0KlaV8UOotkFtG4j9lF8UYDJGy4hlGy3APWdHPPTBzj5OetredK/YyZs63m8R/JFAYEUG1EQuPS+AM/w4kPt4+lgeahOTJcWYeAqy3DiokYxcqWAz4QCvlYjJ5sADIDxYmSYbCmT2F6vy4CktvgGIexkG3zSGegzjmiDSCWvnJhv0DdCOf2/Ohdf2ijhGipQbcWxV03YqUJ8fBj8D9Y/Ysj47gHpeP8jPzAVYnqXIwGiycDWS63RiXvZknsSiGsmeTBoPRvAmbfjiJNFRzE00+rOox3yz+pMtyR1Dpwc46fzVbb/7VVqftlAJsnrIsIP6WZ3S7+t6iHdRrnIzCpwp9BO",
            -1828155264
         )
      );
      this.randomize = this.bool(
         S.d("T5NGMhRcl68=", -841422127),
         S.d("Ht44MVo4+MJMzMxKrTItAgbm", -1313196693),
         false,
         S.d("Bbr7mfKDSpLXwVDuybJm4ATjjdzW4FttSpOKfefRG14ae0J/mtYic0cGzsksUfFTWtELU6YqPTae1jvUDmh0JULJlqGyzQ==", -379005360)
      );
      this.sneakOnJump = this.bool(
         S.d("A4u01RBGlPU=", -938006957),
         S.d("GeqOmuPe1jAlnf7204KNP2syAYumiZZoYnA=", -498227722),
         false,
         S.d("UDmCtiTAQDQEvLbykqzUeI2CMxXlX3yOuazNgyXQ6h/h138wp8oTvPZS3ldMPdHoUqkv53ZO25L0ERSaefysLaUt9JF2JA==", -500186143)
      );
      this.avoidDoubleSneak = this.bool(
         S.d("YSjoF2qK+Kk=", -1072568780),
         S.d("gy22b6E5miP8a4EjA++jHcBBdzjy3CfmEx49b1aA93srlEqV", -480868560),
         false,
         S.d(
            "LhAf5lc3LZxkMNb55QKUwlaqAdbT8vS/DIWQdtS6O7x65mG0NSoaAUVcbleR1uCfeW7rAaya8nbTXhOOpcG0LQdo0i3kqIm4rr88AKXR4dOVh7ULrSthnDrA/S7NyU1amuEc27IWjufeCg==",
            -1652690862
         )
      );
      this.requireSneak = this.bool(
         S.d("j70pz1M+fJBdKkZDu8ucqXwA2eU=", 234996167),
         S.d("lSt0DKmcTQzZBYUGKgMyVNWP+iew++bNf6M=", -251581010),
         false,
         S.d("6Sv9/H5d2zcvBzTSDEdHgptYs2DmcLIvHin8kvAOqDPIruvJuww2lMIJ64vGnm1dnc2lFLMvQh9wI0fmUr4GCeJmctB3LsFN", 1540319573)
      );
      this.holdingBlocks = this.bool(
         S.d("tX7hXT6kiWsYKKFPZA7JW7nCdFY=", -889522937),
         S.d("iqJ2eWPdGtHGIZ6rdgRS3JVnKA1meoG9LxcvWg==", 802472608),
         true,
         S.d("1KdSqIiw2D6Srj55bOv+lrI6maSyafgNI7CeP6wtWmd8EyTgZVmdlQGJYSeWzuqLldvM9Q==", 1662927555)
      );
      this.lookingDown = this.bool(
         S.d("2Apg60qXBvjgdYZ1QVDbBSqA0wU=", -1549468029),
         S.d("QV+reFRqeWkUx9r9gAZNrRdbDzXAHi6V", 1439103825),
         true,
         S.d("Y2spYndSXbLAf6uCBG/FJnjEIHFkAtDFOQ01ZiuR48OQA3Sgk617a+B+qXf5V0lQ", -1263186709)
      );
      this.notForward = this.bool(
         S.d("TT3haMY4c8aMi2Z4713A6et2Fts=", 2066095899),
         S.d("xLrRogrUBntJNqDU/3aOq4GHPAQhmdyQz1rBgCkavhFO0fE1", -2020418247),
         false,
         S.d("EDeWEb+LQWVb4UQ6BQ/OJnGqF2NfHGtye2rQ5wOkoW6qTK1+8IQIONNeaVCLhEdXrAbqWg==", 610691491)
      );
      this.counter = this.bool(
         S.d("eR6WqH7viCIIEelrKJo=", -1789360012),
         S.d("Ji2YVN/cJX2LQfR2+Xx6UJcUdTqz9A==", -2042310208),
         true,
         S.d("vPLktET2q16wjk/3ANDUvT7xfEIQw1LuJ7sxxLkEUblwnZcJZhbOaRP+TaMfvHK/EKcOekkHG2M2Z/914vtMqOhOn9SINRZE9EkSYSGYIIi2QAbSm7M=", -2134652635)
      );
      this.glow = this.bool(
         S.d("48j6E6oqpg+2Pq6tqCc=", 1281054480),
         S.d("E71KqULJwHM=", 109641189),
         true,
         S.d("96kvmn4SaXo49uXh1rhKV0nXR4GaUoDYlVaTgwFtGxKC/gALnFSyxxQyFcs=", -2131621596)
      );
      this.shownWhen(this.glow, this.whenOn(this.counter));
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      EntityPlayerSP var3 = var2.thePlayer;
      if (var1.phase == TickEvent.Phase.START && var1.player == var3 && var3 != null && var2.theWorld != null) {
         this.inputGate = false;
         this.actionGate = false;
         if (this.on() && var2.currentScreen == null) {
            if (this.placementCooldown > 0) {
               this.placementCooldown--;
            }

            KeyBinding var4 = var2.gameSettings.keyBindSneak;
            boolean var5 = physicallyDown(var4.getKeyCode());
            if (this.requireSneak.getBoolean() != var5) {
               this.reject(var4, var5);
            } else if (this.lookingDown.getBoolean() && var3.rotationPitch < 70.0F) {
               this.reject(var4, var5);
            } else if (this.notForward.getBoolean() && var3.movementInput != null && var3.movementInput.moveForward > 0.0F) {
               this.reject(var4, var5);
            } else {
               this.actionGate = !S.d("Spfy7BGBfYg=", 946343639).equals(this.selectBlocks.getString());
               boolean var6 = this.selectSlot(var3) >= 0;
               if (this.holdingBlocks.getBoolean()) {
                  ItemStack var7 = var3.getHeldItem();
                  if ((var7 == null || !(var7.getItem() instanceof ItemBlock)) && !var6) {
                     if (this.heldBlockGrace-- <= 0) {
                        this.reject(var4, var5);
                        return;
                     }
                  } else {
                     this.heldBlockGrace = 2;
                  }
               }

               this.sneakOwned = true;
               boolean var10 = var4.isKeyDown();
               if (!var10) {
                  if (var3.onGround || this.sneakOnJump.getBoolean() && !(var3.motionY < 0.0)) {
                     if (this.footprintIsAir(var2, var3)) {
                        KeyBinding.setKeyBindState(var4.getKeyCode(), true);
                        this.inputGate = this.avoidDoubleSneak.getBoolean();
                     }
                  }
               } else {
                  boolean var8 = false;
                  if (this.requireSneak.getBoolean()) {
                     float var9 = var3.movementInput != null ? var3.movementInput.moveForward : 0.0F;
                     if (var9 >= 0.0F || this.placementCooldown <= 0) {
                        this.inputGate = this.avoidDoubleSneak.getBoolean();
                        return;
                     }
                  } else if (!var3.onGround) {
                     var8 = !this.sneakOnJump.getBoolean() || var3.motionY < 0.0;
                  }

                  if (!var8 && this.footprintIsAir(var2, var3)) {
                     this.inputGate = this.avoidDoubleSneak.getBoolean();
                  } else {
                     this.unsneak(var4);
                  }
               }
            }
         }
      }
   }

   private void unsneak(KeyBinding var1) {
      this.unsneakCountdown -= 50.0F;
      if (this.unsneakCountdown > 0.0F) {
         this.inputGate = this.avoidDoubleSneak.getBoolean();
      } else {
         KeyBinding.setKeyBindState(var1.getKeyCode(), false);
         float var2;
         if (this.speedForced(Minecraft.getMinecraft().thePlayer)) {
            var2 = 150.0F;
         } else {
            var2 = Math.max(50, this.unsneakDelay.getInt(50));
            if (this.randomize.getBoolean()) {
               this.delayRandom = this.delayRandom + (this.random.nextFloat() * 40.0F - this.delayRandom) * 0.35F;
               var2 += this.delayRandom;
               if (this.random.nextFloat() < 0.15F) {
                  var2 += this.random.nextFloat() * 60.0F;
               }
            }
         }

         this.unsneakCountdown += var2;
      }
   }

   private boolean speedForced(EntityPlayerSP var1) {
      return this.speedCheck.getBoolean() && var1 != null && var1.isPotionActive(Potion.moveSpeed);
   }

   private void reject(KeyBinding var1, boolean var2) {
      if (this.sneakOwned) {
         KeyBinding.setKeyBindState(var1.getKeyCode(), var2);
      }

      this.sneakOwned = false;
   }

   private boolean footprintIsAir(Minecraft var1, EntityPlayerSP var2) {
      AxisAlignedBB var3 = var2.getEntityBoundingBox();
      double var4 = (var3.minX + var3.maxX) * 0.5;
      double var6 = var3.minY - 0.5;
      double var8 = (var3.minZ + var3.maxZ) * 0.5;
      double var10;
      if (this.speedForced(var2)) {
         var10 = 0.1;
      } else {
         var10 = this.edgeOffset.getDouble(0.0);
         if (this.randomize.getBoolean()) {
            this.edgeRandom = this.edgeRandom + (this.random.nextFloat() * 0.06F - this.edgeRandom) * 0.25F;
            var10 = Math.max(0.0, var10 - this.edgeRandom);
         }
      }

      float var12 = (var1.gameSettings.keyBindForward.isKeyDown() ? 1.0F : 0.0F) - (var1.gameSettings.keyBindBack.isKeyDown() ? 1.0F : 0.0F);
      float var13 = (var1.gameSettings.keyBindLeft.isKeyDown() ? 1.0F : 0.0F) - (var1.gameSettings.keyBindRight.isKeyDown() ? 1.0F : 0.0F);
      float var14 = var2.onGround ? var2.getAIMoveSpeed() : var2.jumpMovementFactor;
      double var15 = var2.motionX;
      double var17 = var2.motionZ;
      float var19 = var13 * var13 + var12 * var12;
      if (var19 >= 1.0E-4F) {
         var19 = Math.max(1.0F, MathHelper.sqrt_float(var19));
         float var20 = var13 * var14 / var19;
         float var21 = var12 * var14 / var19;
         float var22 = var2.rotationYaw * (float) Math.PI / 180.0F;
         var15 += var20 * MathHelper.cos(var22) - var21 * MathHelper.sin(var22);
         var17 += var21 * MathHelper.cos(var22) + var20 * MathHelper.sin(var22);
      }

      var4 += var15;
      var8 += var17;
      int var30 = MathHelper.floor_double(var6);
      int var31 = MathHelper.floor_double(var4 - var10);
      int var32 = MathHelper.floor_double(var4 + var10);
      int var23 = MathHelper.floor_double(var8 - var10);
      int var24 = MathHelper.floor_double(var8 + var10);

      for (int var25 = var31; var25 <= var32; var25++) {
         for (int var26 = var23; var26 <= var24; var26++) {
            if (!var1.theWorld.isAirBlock(new BlockPos(var25, var30, var26))) {
               return false;
            }
         }
      }

      return true;
   }

   private void selectForPlacement(Minecraft var1, EntityPlayerSP var2) {
      boolean var3 = this.lastClickTick != var2.ticksExisted;
      this.lastClickTick = var2.ticksExisted;
      if (this.swapArmed && var3) {
         this.depletionSwap(var1, var2);
      } else {
         int var4 = this.selectSlot(var2);
         if (var4 >= 0 && var3) {
            var2.inventory.currentItem = var4;
            GameAccess.syncHeldItem(var1.playerController);
            this.remaining = -1;
            this.remainingSlot = -1;
         } else if (var3) {
            this.recordBeforePlace(var2);
         }
      }
   }

   private void recordBeforePlace(EntityPlayerSP var1) {
      this.preSlot = -1;
      this.preSize = -1;
      ItemStack var2 = var1.getHeldItem();
      if (S.d("4UUJk3KkGPAwxbsz5lLhVrSbSH0GQl6m", -780251412).equals(this.selectBlocks.getString()) && var2 != null && Recovered_1e.building(var2)) {
         int var3 = var1.inventory.currentItem;
         if (var3 != this.remainingSlot) {
            this.remaining = var2.stackSize;
            this.remainingSlot = var3;
         }

         this.preSlot = var3;
         this.preSize = var2.stackSize;
      } else {
         this.remaining = -1;
         this.remainingSlot = -1;
      }
   }

   public static void afterPlacement() {
      Recovered_16 var0 = instance;
      if (var0 != null) {
         int var1 = var0.preSlot;
         int var2 = var0.preSize;
         var0.preSlot = -1;
         var0.preSize = -1;
         Minecraft var3 = Minecraft.getMinecraft();
         if (var2 >= 0 && var0.remaining >= 0 && var0.on() && var3.thePlayer != null && var3.currentScreen == null) {
            EntityPlayerSP var4 = var3.thePlayer;
            ItemStack var5 = var1 >= 0 && var1 < 9 ? var4.inventory.mainInventory[var1] : null;
            int var6 = var5 != null && Recovered_1e.building(var5) ? var5.stackSize : 0;
            int var7 = var2 - var6;
            if (var7 > 0) {
               var0.remaining -= var7;
               if (var0.remaining <= 0) {
                  var0.remaining = -1;
                  var0.remainingSlot = -1;
                  var0.swapArmed = true;
                  var0.depletedTick = var4.ticksExisted;
               }
            }
         }
      }
   }

   private void depletionSwap(Minecraft var1, EntityPlayerSP var2) {
      this.swapArmed = false;
      this.depletedTick = Integer.MIN_VALUE;
      this.remaining = -1;
      this.remainingSlot = -1;
      int var3 = Recovered_1e.cheapestSlot(var2);
      if (var3 >= 0 && var3 != var2.inventory.currentItem) {
         var2.inventory.currentItem = var3;
         GameAccess.syncHeldItem(var1.playerController);
      }

      this.recordBeforePlace(var2);
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      EntityPlayerSP var3 = var2.thePlayer;
      if (var1.phase == TickEvent.Phase.END && this.on() && var3 != null && var2.theWorld != null && var2.currentScreen == null) {
         if (this.swapArmed) {
            if (var3.ticksExisted > this.depletedTick) {
               this.depletionSwap(var2, var3);
            }
         } else {
            int var4 = this.selectSlot(var3);
            if (var4 < 0) {
               this.depletedTick = Integer.MIN_VALUE;
            } else if (this.depletedTick == Integer.MIN_VALUE) {
               this.depletedTick = var3.ticksExisted;
            } else if (var3.ticksExisted > this.depletedTick) {
               var3.inventory.currentItem = var4;
               GameAccess.syncHeldItem(var2.playerController);
               this.depletedTick = Integer.MIN_VALUE;
               this.remaining = -1;
               this.remainingSlot = -1;
            }
         }
      }
   }

   private int selectSlot(EntityPlayerSP var1) {
      if (!this.actionGate) {
         return -1;
      }

      ItemStack var2 = var1.getHeldItem();
      boolean var3 = var2 != null && var2.getItem() instanceof ItemBlock;
      if (Recovered_1e.building(var2)) {
         this.wasHoldingBlocks = true;
         return -1;
      }

      if (S.d("C5qJbSkjY2F4U5CyBgGF1e0EX2QNeXd3", 1156004771).equals(this.selectBlocks.getString())) {
         if (var3) {
            this.wasHoldingBlocks = true;
            return -1;
         }

         if (var2 != null) {
            this.wasHoldingBlocks = false;
            return -1;
         }

         if (!this.wasHoldingBlocks) {
            return -1;
         }
      }

      int var4 = Recovered_1e.cheapestSlot(var1);
      return var4 >= 0 && var4 != var1.inventory.currentItem ? var4 : -1;
   }

   @Override
   protected boolean onUseClick(Minecraft var1) {
      this.selectForPlacement(var1, var1.thePlayer);
      if (this.placementCooldown == 20) {
         return false;
      }

      if (this.inputGate && doubleSneak(var1)) {
         return true;
      }

      ItemStack var2 = var1.thePlayer.getHeldItem();
      if (var2 != null && var2.getItem() instanceof ItemBlock) {
         this.placementCooldown = 20;
      }

      return false;
   }

   private static boolean doubleSneak(Minecraft var0) {
      EntityPlayerSP var1 = var0.thePlayer;
      MovingObjectPosition var2 = var0.objectMouseOver;
      boolean var3 = var0.gameSettings.keyBindForward.isKeyDown();
      boolean var4 = var0.gameSettings.keyBindBack.isKeyDown();
      if (var1 != null
         && var2 != null
         && var2.typeOfHit == MovingObjectType.BLOCK
         && var2.sideHit != EnumFacing.UP
         && var2.sideHit != EnumFacing.DOWN
         && var2.hitVec != null
         && var1.onGround
         && var3 != var4
         && !var0.gameSettings.keyBindLeft.isKeyDown()
         && !var0.gameSettings.keyBindRight.isKeyDown()) {
         double var5 = Math.abs(Math.IEEEremainder(var1.rotationYaw, 90.0));
         if (var5 < 20.0) {
            return false;
         } else {
            BlockPos var7 = var2.getBlockPos();
            double var8 = var2.hitVec.xCoord - var1.posX;
            double var10 = var2.hitVec.yCoord - var1.posY;
            double var12 = var2.hitVec.zCoord - var1.posZ;
            if (!(Math.abs(var8) > 1.0) && !(Math.abs(var12) > 1.0) && !(var10 > 0.0) && !(var10 < -1.5)) {
               boolean var14 = var7.getX() < var1.posX && var1.posX < var7.getX() + 1 && var7.getZ() < var1.posZ && var1.posZ < var7.getZ() + 1;
               double var15 = var14 ? 0.1 : 0.3;
               double var17 = var2.sideHit.getAxis() == Axis.X ? var2.hitVec.zCoord - var7.getZ() : var2.hitVec.xCoord - var7.getX();
               return var17 >= var15 && var17 <= 1.0 - var15;
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   private static boolean physicallyDown(int var0) {
      return w.physicallyDown(var0);
   }

   @SubscribeEvent
   public void onOverlay(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (var2.thePlayer != null && !var2.gameSettings.hideGUI) {
         ItemStack var3 = var2.thePlayer.getHeldItem();
         boolean var4 = this.on() && this.sneakOwned && var3 != null && var3.getItem() instanceof ItemBlock;
         this.blocks.draw(var2, var1.resolution, this.counter.getBoolean() && var4, this.glow.getBoolean());
      }
   }

   @Override
   protected void onDisable() {
      Minecraft var1 = Minecraft.getMinecraft();
      if (this.sneakOwned) {
         int var2 = var1.gameSettings.keyBindSneak.getKeyCode();
         KeyBinding.setKeyBindState(var2, physicallyDown(var2));
      }

      this.sneakOwned = false;
      this.unsneakCountdown = 0.0F;
      this.swapArmed = false;
      this.depletedTick = Integer.MIN_VALUE;
      this.remaining = -1;
      this.remainingSlot = -1;
   }
}
