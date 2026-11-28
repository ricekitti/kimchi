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

public final class Recovered_3z extends Mod {
   public static final String SELECT_NONE = S.d("TnHXm2XYOvw=", 775875775);
   public static final String SELECT_DEPLETION = S.d("T+PAfHL+IVVsxjTnBsXtspVMiansIreU", 2021890210);
   public static final String SELECT_ALWAYS = S.d("0qKDHEJeO0VbVdX7", 355831943);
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
   private final Recovered_22 blocks = new Recovered_22();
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
   private static Recovered_3z instance;
   private boolean inputGate;
   private boolean actionGate;
   private float edgeRandom;
   private float delayRandom;

   public Recovered_3z(Configuration var1) {
      super(
         var1,
         S.d("C6zwv+9cRvGONpdeU/eIdXnzgHyFcl+APko=", -1814856903),
         S.d("bDnYdzT1e6Sbt00w", 2127667792),
         S.d("yu5jYYmqq9Z6WNrXZgK/v78FbVbDFPOXi6mls9m97OAdiD76K2yzmhp1b6k5mlf/EG6kM0cqbD4devDlIolIBvAaKEcZtfhH", 17969339)
      );
      instance = this;
      var1.getCategory(this.cat).remove(S.d("vHjHauX/pj4YoWJ8qO+saiiqTWP177SR6UNeYm+cJTxTKECKFdE=", -1278990552));
      var1.getCategory(this.cat).remove(S.d("Ejj72WynSJht73RCIhmuoJwvM/z3M9/fAVYmKQ==", -718367885));
      this.edgeOffset = this.dec(
         S.d("6Rzi4aGQN4Y=", -1515259239),
         S.d("lF8wHwtVhWI7lB3m+XoyIERilfgbXg==", -1155033943),
         0.0,
         0.0,
         0.3,
         S.d("kuSlLgXHAOfLWfmkBUc=", 172152813),
         S.d("XJv7c9LZU55kunIWZWgpUoqiyD/FiZbF5Z6cuKHZ0lTCNtNxFnM22r0uOl/xck9MVSOj+mok/EnYUIKwLBeyoMrBuHqIqotUYyp39+pMSSRLZS3WCGstuhX3GoHDXsIP", -1722571379)
      );
      this.unsneakDelay = this.num(
         S.d("xrtSacUMRwU=", 405827330),
         S.d("i+3mqUSiW4lBb57yo7hiRxk0lKScKlHBfPc=", 1658009873),
         50,
         50,
         500,
         S.d("AUqPog==", -800918591),
         S.d("yZU6Cf2hBAus8i2DND9cRRRHkHw7hbJYM2n4ZTOLCjIfbJvzTawdqM52weNmu1om2d23FlJ59CCTuVdccRCd5A==", -240738187)
      );
      if (this.unsneakDelay.getInt(50) < 50) {
         this.unsneakDelay.set(50);
      }

      this.speedCheck = this.bool(
         S.d("LPnIb5tDD34=", 1425782592),
         S.d("UIrmDOTp7HIcZYrWqSz1ln7q1mXZcQ==", 1915673284),
         false,
         S.d(
            "tsPHUu9E848wWA7hSddeim8msFo+wqp3XwF4wjy1Bw3MqPCz+8pSFAvHO+Z6K/O/Vrx9pUbeVFNdHF68Sw622PAIHMJKAIt0XRm1rpv2G7zeTRieZMQjPdkNRhfcYjKmAULqrnvIgAIXs3458ztdWStVQj/L9R1Gdsvx/oB0FkshzCd6eduZ0kuGnh+6GCsoiiMqMuyEgquq6NiLOcQyUJV10J/5QC56bNeJHn54f9UZj7gTDIvTk0NfOLEQyG2TlvPPFy9z",
            -1294249671
         )
      );
      this.selectBlocks = this.mode(
         S.d("Hix8T/Bm1RE=", 15310029),
         S.d("KirIf5O96xBfRDug5OHpk1SjQ8N8lab51h8=", -1176623951),
         S.d("I0RCfw4nPp4=", 1166829160),
         new String[]{S.d("9mECZ6p71rM=", 804882702), S.d("VwvBSJNFM4rFhLYmoNadHGdShtjk3P8C", 780188415), S.d("JctU0yRXEedGt6Oq", 1671964901)},
         S.d(
            "M9Eg5jNlKP6o6se/qZV1dV7IZ0MxBFRSYOIJfDPU9tlFwWLAyeQktu1lsisHmDIp7DNAQ9XXQ/adziFCzzYtz6gmuwZGYTOeKLmt+vZOMgyJF1UQC6qQJ6Eqba+uYrtyR+RdfGb44o3zofDxep9izz9Kt4gRsZDiA+zNIG4GK5G/yoAh+XZpLWJvKupGEFi8cORM17TGHWYVN+fSB3pUCiOvrY4w708EJPku0wwy/NoYbI3dkOYFdn14c4HYFfb8ARiqCUdpY7qYQ6dZBJzWuGNbCBtIvlpfd2p4uMhyqsjZbJmXQMtBDrKutAMq0uBEocrHe1wmCUYllpBAlItvQ5dEIGffE4YjlI4DlyOAFdQSaCdDLtTbeJ4Z",
            544790194
         )
      );
      this.randomize = this.bool(
         S.d("wnWHbYzm3hE=", 1009601095),
         S.d("X3NgCtB2/CzgFFyyNioa5HOs", 885870228),
         false,
         S.d("RneLUuK0DMmmq2eKAivIT1AJS6cZEHDJBJa4fpBkSRQNHs7SgzF5uoKFtpzBvn3NXx4XhaYZ8B8TWHSR04CJjXx8DefNiQ==", -44285856)
      );
      this.sneakOnJump = this.bool(
         S.d("6+PF23JljVg=", -263044653),
         S.d("jqXZBIIxN8AX9z67N2v5M84WM1hA3MKrc4c=", -342733673),
         false,
         S.d("1vL91i70qJXLWhlmmB6vont5g/gim+rLuPx0GaGtDq3uodA5fc3+K1RMtNckm0mK+3PWdrX77asNVpqHQXkfX3KR2jo13Q==", 1757407942)
      );
      this.avoidDoubleSneak = this.bool(
         S.d("ALsi6zYkIt0=", 1629177244),
         S.d("LIDN0hQk8J7omyvqaw+CBT2aOeWn0Kb3UZAEp2oQVsAC1RvH", 590137906),
         false,
         S.d(
            "/p2FDzKild3bOvlgcfQl+k9xx+ZlP2vpY8jkQEHjFBuwJf5Bio/t1YKIpV0pPRtU4Ge4aNArxi9Yy7lVUZwwdlg1WiWw3t4icd5FQgnbSowOslfp8Vt31VBF1Q0JfPUkc12vGssUj0/rIw==",
            -1619229437
         )
      );
      this.requireSneak = this.bool(
         S.d("7BSLl8AH1LdKMabvbMZFd2foGMQ=", -1566170029),
         S.d("ydSFbZDWOtOZkwx1u5t/+6h0ONRFYxpoO/M=", 458518612),
         false,
         S.d("hHQ5PGXMKlwW3O3alnLYrpyj7IbctOgQY73xtrufo+vPftDTKz7SwhPjdjFc71yAy1icerf/UgEELBsP/3xqoVE3wRYWM11u", -313956772)
      );
      this.holdingBlocks = this.bool(
         S.d("AofYGD8xwujlwPUfrJItUb4J3Hs=", 1050706119),
         S.d("agExCaFuT7R/vZ2Cf6rzR5hu89ALYtsq2TcOsg==", -349037421),
         true,
         S.d("gMWLntW+2TCUmNpkDC6xpNJwg8Jm5STm2nLcnRet9CM8e2HI5KreEoFvQ9fC0mBmUdNq1w==", 1818199295)
      );
      this.lookingDown = this.bool(
         S.d("HMBfUwndBXLN/d9vmQW7AG30YME=", -1004751816),
         S.d("+tTN3d9wMrBVC2WVYJKrt2VmkFIm/bNj", -2069099910),
         true,
         S.d("Ts2xGilnPo4MaBAdR4KBW9uyYxQcUSh1KZK44xs+EkBESmG+mguh+cTIrTWdIVw+", -116971060)
      );
      this.notForward = this.bool(
         S.d("pDB/zAzlfbo0m7mKq2UbSRXqAt0=", 571209882),
         S.d("0gd8t73cd0Q1SCfhnfYyz5jP9fzB8BEKrr+iNUrecf6s1oTD", -1961669761),
         false,
         S.d("eKuDFcCSBi3sbk36PLntK86IVMZfegI7p2Hbxsxgn3CUUD7QH9IlAuLR7tVmdzJGPEyy6A==", 249658736)
      );
      this.counter = this.bool(
         S.d("jFm2+hsPjv4kNlfwHvA=", -1275580219),
         S.d("LWI38tntj65uZOtR/4D2DW4RMYvSvQ==", 1779961002),
         true,
         S.d("M1rotz/IYs29KxsOJcWbegFV46QyHyZFd121JdSF2xfrBvk0CfK5N+5zBIC3hxeNYqx/u5lEV0CI8KHQ0Rx0g5S+SZVUROIC2miklJhEOYpZ60xWI0w=", 2133082986)
      );
      this.glow = this.bool(
         S.d("UuPWnZznWiYNobKypCs=", -1484100769),
         S.d("u4DhY2BudnA=", 1087996824),
         true,
         S.d("h+rn/d5cayVuthfbUfRkL2o78jwfQ9deJS4SoOamq40d2H5PZB4Qw6CxsJI=", -1406195839)
      );
      this.shownWhen(this.glow, this.whenOn(this.counter));
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      EntityPlayerSP var3 = var2.field_71439_g;
      if (var1.phase == TickEvent.Phase.START && var1.player == var3 && var3 != null && var2.field_71441_e != null) {
         this.inputGate = false;
         this.actionGate = false;
         if (this.on() && var2.field_71462_r == null) {
            if (this.placementCooldown > 0) {
               this.placementCooldown--;
            }

            KeyBinding var4 = var2.field_71474_y.field_74311_E;
            boolean var5 = physicallyDown(var4.func_151463_i());
            if (this.requireSneak.getBoolean() != var5) {
               this.reject(var4, var5);
            } else if (this.lookingDown.getBoolean() && var3.field_70125_A < 70.0F) {
               this.reject(var4, var5);
            } else if (this.notForward.getBoolean() && var3.field_71158_b != null && var3.field_71158_b.field_78900_b > 0.0F) {
               this.reject(var4, var5);
            } else {
               this.actionGate = !S.d("Qu3EOt1izeY=", -501620820).equals(this.selectBlocks.getString());
               boolean var6 = this.selectSlot(var3) >= 0;
               if (this.holdingBlocks.getBoolean()) {
                  ItemStack var7 = var3.func_70694_bm();
                  if ((var7 == null || !(var7.func_77973_b() instanceof ItemBlock)) && !var6) {
                     if (this.heldBlockGrace-- <= 0) {
                        this.reject(var4, var5);
                        return;
                     }
                  } else {
                     this.heldBlockGrace = 2;
                  }
               }

               this.sneakOwned = true;
               boolean var10 = var4.func_151470_d();
               if (!var10) {
                  if (var3.field_70122_E || this.sneakOnJump.getBoolean() && !(var3.field_70181_x < 0.0)) {
                     if (this.footprintIsAir(var2, var3)) {
                        KeyBinding.func_74510_a(var4.func_151463_i(), true);
                        this.inputGate = this.avoidDoubleSneak.getBoolean();
                     }
                  }
               } else {
                  boolean var8 = false;
                  if (this.requireSneak.getBoolean()) {
                     float var9 = var3.field_71158_b != null ? var3.field_71158_b.field_78900_b : 0.0F;
                     if (var9 >= 0.0F || this.placementCooldown <= 0) {
                        this.inputGate = this.avoidDoubleSneak.getBoolean();
                        return;
                     }
                  } else if (!var3.field_70122_E) {
                     var8 = !this.sneakOnJump.getBoolean() || var3.field_70181_x < 0.0;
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
         KeyBinding.func_74510_a(var1.func_151463_i(), false);
         float var2;
         if (this.speedForced(Minecraft.func_71410_x().field_71439_g)) {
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
      return this.speedCheck.getBoolean() && var1 != null && var1.func_70644_a(Potion.field_76424_c);
   }

   private void reject(KeyBinding var1, boolean var2) {
      if (this.sneakOwned) {
         KeyBinding.func_74510_a(var1.func_151463_i(), var2);
      }

      this.sneakOwned = false;
   }

   private boolean footprintIsAir(Minecraft var1, EntityPlayerSP var2) {
      AxisAlignedBB var3 = var2.func_174813_aQ();
      double var4 = (var3.field_72340_a + var3.field_72336_d) * 0.5;
      double var6 = var3.field_72338_b - 0.5;
      double var8 = (var3.field_72339_c + var3.field_72334_f) * 0.5;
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

      float var12 = (var1.field_71474_y.field_74351_w.func_151470_d() ? 1.0F : 0.0F) - (var1.field_71474_y.field_74368_y.func_151470_d() ? 1.0F : 0.0F);
      float var13 = (var1.field_71474_y.field_74370_x.func_151470_d() ? 1.0F : 0.0F) - (var1.field_71474_y.field_74366_z.func_151470_d() ? 1.0F : 0.0F);
      float var14 = var2.field_70122_E ? var2.func_70689_ay() : var2.field_70747_aH;
      double var15 = var2.field_70159_w;
      double var17 = var2.field_70179_y;
      float var19 = var13 * var13 + var12 * var12;
      if (var19 >= 1.0E-4F) {
         var19 = Math.max(1.0F, MathHelper.func_76129_c(var19));
         float var20 = var13 * var14 / var19;
         float var21 = var12 * var14 / var19;
         float var22 = var2.field_70177_z * (float) Math.PI / 180.0F;
         var15 += var20 * MathHelper.func_76134_b(var22) - var21 * MathHelper.func_76126_a(var22);
         var17 += var21 * MathHelper.func_76134_b(var22) + var20 * MathHelper.func_76126_a(var22);
      }

      var4 += var15;
      var8 += var17;
      int var30 = MathHelper.func_76128_c(var6);
      int var31 = MathHelper.func_76128_c(var4 - var10);
      int var32 = MathHelper.func_76128_c(var4 + var10);
      int var23 = MathHelper.func_76128_c(var8 - var10);
      int var24 = MathHelper.func_76128_c(var8 + var10);

      for (int var25 = var31; var25 <= var32; var25++) {
         for (int var26 = var23; var26 <= var24; var26++) {
            if (!var1.field_71441_e.func_175623_d(new BlockPos(var25, var30, var26))) {
               return false;
            }
         }
      }

      return true;
   }

   private void selectForPlacement(Minecraft var1, EntityPlayerSP var2) {
      boolean var3 = this.lastClickTick != var2.field_70173_aa;
      this.lastClickTick = var2.field_70173_aa;
      if (this.swapArmed && var3) {
         this.depletionSwap(var1, var2);
      } else {
         int var4 = this.selectSlot(var2);
         if (var4 >= 0 && var3) {
            var2.field_71071_by.field_70461_c = var4;
            GameAccess.syncHeldItem(var1.field_71442_b);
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
      ItemStack var2 = var1.func_70694_bm();
      if (S.d("1vjWwKU43uh0iOCWXVB8aFU8RcrCIg3n", -2009302972).equals(this.selectBlocks.getString()) && var2 != null && Recovered_1g.building(var2)) {
         int var3 = var1.field_71071_by.field_70461_c;
         if (var3 != this.remainingSlot) {
            this.remaining = var2.field_77994_a;
            this.remainingSlot = var3;
         }

         this.preSlot = var3;
         this.preSize = var2.field_77994_a;
      } else {
         this.remaining = -1;
         this.remainingSlot = -1;
      }
   }

   public static void afterPlacement() {
      Recovered_3z var0 = instance;
      if (var0 != null) {
         int var1 = var0.preSlot;
         int var2 = var0.preSize;
         var0.preSlot = -1;
         var0.preSize = -1;
         Minecraft var3 = Minecraft.func_71410_x();
         if (var2 >= 0 && var0.remaining >= 0 && var0.on() && var3.field_71439_g != null && var3.field_71462_r == null) {
            EntityPlayerSP var4 = var3.field_71439_g;
            ItemStack var5 = var1 >= 0 && var1 < 9 ? var4.field_71071_by.field_70462_a[var1] : null;
            int var6 = var5 != null && Recovered_1g.building(var5) ? var5.field_77994_a : 0;
            int var7 = var2 - var6;
            if (var7 > 0) {
               var0.remaining -= var7;
               if (var0.remaining <= 0) {
                  var0.remaining = -1;
                  var0.remainingSlot = -1;
                  var0.swapArmed = true;
                  var0.depletedTick = var4.field_70173_aa;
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
      int var3 = Recovered_1g.cheapestSlot(var2);
      if (var3 >= 0 && var3 != var2.field_71071_by.field_70461_c) {
         var2.field_71071_by.field_70461_c = var3;
         GameAccess.syncHeldItem(var1.field_71442_b);
      }

      this.recordBeforePlace(var2);
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      EntityPlayerSP var3 = var2.field_71439_g;
      if (var1.phase == TickEvent.Phase.END && this.on() && var3 != null && var2.field_71441_e != null && var2.field_71462_r == null) {
         if (this.swapArmed) {
            if (var3.field_70173_aa > this.depletedTick) {
               this.depletionSwap(var2, var3);
            }
         } else {
            int var4 = this.selectSlot(var3);
            if (var4 < 0) {
               this.depletedTick = Integer.MIN_VALUE;
            } else if (this.depletedTick == Integer.MIN_VALUE) {
               this.depletedTick = var3.field_70173_aa;
            } else if (var3.field_70173_aa > this.depletedTick) {
               var3.field_71071_by.field_70461_c = var4;
               GameAccess.syncHeldItem(var2.field_71442_b);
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

      ItemStack var2 = var1.func_70694_bm();
      boolean var3 = var2 != null && var2.func_77973_b() instanceof ItemBlock;
      if (Recovered_1g.building(var2)) {
         this.wasHoldingBlocks = true;
         return -1;
      }

      if (S.d("kTgjbipI75NDOnmYFpYActUHKNJ/OpSk", -2070849076).equals(this.selectBlocks.getString())) {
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

      int var4 = Recovered_1g.cheapestSlot(var1);
      return var4 >= 0 && var4 != var1.field_71071_by.field_70461_c ? var4 : -1;
   }

   @Override
   protected boolean onUseClick(Minecraft var1) {
      this.selectForPlacement(var1, var1.field_71439_g);
      if (this.placementCooldown == 20) {
         return false;
      }

      if (this.inputGate && doubleSneak(var1)) {
         return true;
      }

      ItemStack var2 = var1.field_71439_g.func_70694_bm();
      if (var2 != null && var2.func_77973_b() instanceof ItemBlock) {
         this.placementCooldown = 20;
      }

      return false;
   }

   private static boolean doubleSneak(Minecraft var0) {
      EntityPlayerSP var1 = var0.field_71439_g;
      MovingObjectPosition var2 = var0.field_71476_x;
      boolean var3 = var0.field_71474_y.field_74351_w.func_151470_d();
      boolean var4 = var0.field_71474_y.field_74368_y.func_151470_d();
      if (var1 != null
         && var2 != null
         && var2.field_72313_a == MovingObjectType.BLOCK
         && var2.field_178784_b != EnumFacing.UP
         && var2.field_178784_b != EnumFacing.DOWN
         && var2.field_72307_f != null
         && var1.field_70122_E
         && var3 != var4
         && !var0.field_71474_y.field_74370_x.func_151470_d()
         && !var0.field_71474_y.field_74366_z.func_151470_d()) {
         double var5 = Math.abs(Math.IEEEremainder(var1.field_70177_z, 90.0));
         if (var5 < 20.0) {
            return false;
         } else {
            BlockPos var7 = var2.func_178782_a();
            double var8 = var2.field_72307_f.field_72450_a - var1.field_70165_t;
            double var10 = var2.field_72307_f.field_72448_b - var1.field_70163_u;
            double var12 = var2.field_72307_f.field_72449_c - var1.field_70161_v;
            if (!(Math.abs(var8) > 1.0) && !(Math.abs(var12) > 1.0) && !(var10 > 0.0) && !(var10 < -1.5)) {
               boolean var14 = var7.func_177958_n() < var1.field_70165_t
                  && var1.field_70165_t < var7.func_177958_n() + 1
                  && var7.func_177952_p() < var1.field_70161_v
                  && var1.field_70161_v < var7.func_177952_p() + 1;
               double var15 = var14 ? 0.1 : 0.3;
               double var17 = var2.field_178784_b.func_176740_k() == Axis.X
                  ? var2.field_72307_f.field_72449_c - var7.func_177952_p()
                  : var2.field_72307_f.field_72450_a - var7.func_177958_n();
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
      return Recovered_3n.physicallyDown(var0);
   }

   @SubscribeEvent
   public void onOverlay(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var2.field_71439_g != null && !var2.field_71474_y.field_74319_N) {
         ItemStack var3 = var2.field_71439_g.func_70694_bm();
         boolean var4 = this.on() && this.sneakOwned && var3 != null && var3.func_77973_b() instanceof ItemBlock;
         this.blocks.draw(var2, var1.resolution, this.counter.getBoolean() && var4, this.glow.getBoolean());
      }
   }

   @Override
   protected void onDisable() {
      Minecraft var1 = Minecraft.func_71410_x();
      if (this.sneakOwned) {
         int var2 = var1.field_71474_y.field_74311_E.func_151463_i();
         KeyBinding.func_74510_a(var2, physicallyDown(var2));
      }

      this.sneakOwned = false;
      this.unsneakCountdown = 0.0F;
      this.swapArmed = false;
      this.depletedTick = Integer.MIN_VALUE;
      this.remaining = -1;
      this.remainingSlot = -1;
   }
}
