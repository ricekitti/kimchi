package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.ConfigCategory;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.rotation.RotationManager;
import com.snowy.util.GameAccess;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.inventory.Slot;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;
import org.lwjgl.input.Mouse;

public final class d {
   public static final String CAT = S.d("k7Y72/ITnC06nW5PE0sJLFQkbgzXfQ==", 606101125);
   public static final String JITTER = S.d("r17pybxvB1BhJccw", 1982275196);
   public static final String BUTTERFLY = S.d("WEH3No1DaqtnOe3okrFlgemO", 1319954497);
   private static d instance;
   private final Property enabled;
   private final Property cps;
   private final Property pattern;
   private final Property randomize;
   private final Property exhaust;
   private final Property aimDelay;
   private final Property holdingLeft;
   private final Property whilstTargeting;
   private final Property notUsingItem;
   private final Property breakBlocks;
   private final Property noHitDelay;
   private final Property clickInInventory;
   private float lastYaw;
   private float lastPitch;
   private boolean haveLast;
   private boolean butterflyQuick;
   private final Random random = new Random();
   private final double phaseSlow = Math.random() * Math.PI * 2.0;
   private final double phaseMed = Math.random() * Math.PI * 2.0;
   private final double phaseFast = Math.random() * Math.PI * 2.0;
   private long nextClickAt;
   private boolean leftWasDown;
   private long nextInventoryClickAt;
   private int lastInventorySlot = -1;
   private boolean inventoryWasPressed;
   private long shopHeldSince;
   private static final long SHOP_HOLD_MS = 200L;
   private int inventoryClickTick = -1;
   private static final int MAX_DUE = 3;

   public d(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("w2lEzH3/x2eXVi0L1vIGi8dNj18Hyw==", -1115809345),
         S.d("nT0aAoGcR4Ct6PEHQ1g=", -501034204),
         false,
         S.d("q7pKXkH17IO6Un8zUPZ4W10+Dr30oX/84zAJubcDYQtZfioIvzz4rcm1hBw1F9GGolZni/8zaTz+hGemZr6WPHQ8GoVG5ZITle7KvzncjkHFag==", 202849937)
      );
      this.cps = var1.get(
         S.d("27kwCOBELkgIKYoNT3oGjbkU+BfhfA==", 309145639),
         S.d("8gbnIJ49", 1254793879),
         10,
         S.d("3saNBCkM3Z8LKlXmCeSynJakio94//hfgA6TbGiiP6i/0f21", 2048538641),
         1,
         20
      );
      this.pattern = var1.get(
         S.d("SMBJMk3jFZVsKcBfY1dEf+WtMX8YKA==", 1347703500),
         S.d("KhvT4SoOr9lVHbwG1Rc=", 132577889),
         S.d("l6a0Q9rTWUo9ZCGL", 375805728),
         S.d(
            "EX0gKm3+rPjk0+FMeCdeyEe4vA58E0CgTysCjyob4Lwdb9PQqc/VmnPvNh1fNnUHr4JjWIY4LN1btty7OBjSaTNHBCGkhHX/PBmpOdlmrdM/LzgdOMINWWi2NQtwnB2DdYm+VwXGlNK+DgF0",
            838205276
         ),
         new String[]{S.d("v949mC2+Q0GuJr/9", -724185859), S.d("7M4LXfbaMuNeOV2Qs1aqZlZN", 101943036)}
      );
      this.randomize = var1.get(
         S.d("AdqIMyYDWxg7M/7qnR+/JOOqmm+L+w==", -12593487),
         S.d("nMxnAExy9tvzS2014hmRPhUt", -1525365480),
         false,
         S.d("Wjrv9xZg/Wdt/mJVzDHe3ZVgncwp49KfnIAFjCt1JDwE2ypGW3C8nDNKnSU0/xehk8UkC73SCEL2bpD+Njw5oxLt", 2139486310)
      );
      this.exhaust = var1.get(
         S.d("nCuhn3aWgtlDumD1OLS9NM1gIxGqBg==", -234026428),
         S.d("4dgd3aNqp17P9b+yX8o=", 1498288030),
         false,
         S.d("+AlvbLXF/tGUxiPTUXol87PdSWWz6QY7v3VSROnyJSkzW0riX5oGQw+ubK8Wk2/n+k9XohBT1LqOHLXg57GH1aaVQum8Zx9WgIRsHmf4W1tUOQ==", -1973393347)
      );
      this.aimDelay = var1.get(
         S.d("/p5+kc8Lci2YV9A0uxXveCYYbYYqkA==", -2056953792),
         S.d("azFNlqlrspHbldaa020F2AZ+", 492909020),
         50,
         S.d(
            "RZ8A3bXyjSZK5mqE57nxW2B998DAXxHZCKL2J+tKYhm/dZDS4+UIQSdLNp3A+YvHz3q22QMzhE+f2jXWhQlnMIBy5QvILnSmU5Sv8o1RjDMiId+oPHmND0X6NIvNKrVRX/8vtHedh54Go48iJT0wohoJlkcaE0Do1aglFOJqxYxJ1GTUVPXLqgBFMicn06CojP6L1gYlTdCrOGUA4Vx/V8bKQoVhmhXZmSddJx1/Tx7A3g38BnfzBGYSGxuAgw==",
            -394278212
         ),
         0,
         100
      );
      this.holdingLeft = var1.get(
         S.d("DmEAA3sfi2H0+vnvvMmyTNjXhbZyxQ==", -648738337),
         S.d("o463BLXOoMwxeE8ZS4pR2tmejVQkNXF0", -742510373),
         true,
         S.d("0T0X5JVCawvilvlof1BoDnK0GRpl+9aJt2DSeGT09LRddZVGxyi1zX8lWX6+8QBE1Fv6ep9GtBl44UzhSR8=", -9971435)
      );
      this.whilstTargeting = var1.get(
         S.d("ssdihVat1FpDA6eLerJArDMVsMw2/w==", -971379931),
         S.d("g88idaK9aG2YjIGQxLiJW03TsN2jSj79a08TvwboczM=", -518239325),
         false,
         S.d("Eda1v5zi30gBmCyKWQ40gBDij9L7RFJ+2OK9RUZWKDLa2DWqI/IxNOccWToioTMF9WOcs/lvDRmkvIV1CvNZCnnUuvy8YKfLeF7fR2n8Xnhi6n+t", -1949694199)
      );
      this.notUsingItem = var1.get(
         S.d("DLvhqH+z3toxK6V3T9Sv2Ns7FAZNHA==", -1151324542),
         S.d("0lrLx3BbtWQEYWuO+lrONa4sZ+6eq6IbgKzRHg==", -1487706568),
         true,
         S.d("aCic1Zl/QxC4iM9rcWAFw1WuOWGr1LIscOmQKNsb0hZ8zj41/VsC0cK+n53M2UBc2J/+b9BaAMo1exohYR3UBCfAHLBbqlPAAEOy5rwKAMDOA8Ke23ptCA==", -1787199123)
      );
      this.breakBlocks = var1.get(
         S.d("x831vXOjf/ZlpsUxnH3CJWzwWTqCnA==", -505753155),
         S.d("ld4p26rVn/77rwnTSNbiwZ8sEohGRxdH", 448929483),
         false,
         S.d(
            "HAKUKQb5uncEABU/2pwVVrspl4JxlWEz31PucM6RMhZkiQR61/CkcMLcKO39xqCZb75Tyl+28kHML54Xlu/JlLkV0kwQ0wqPKKKuUk6JidJBCPuATsuv4LeINrkGoImmcXkn5jll0+5n3w==",
            -345360413
         )
      );
      this.noHitDelay = var1.get(
         S.d("rJT2EWuoL+5zqyVCkRgctoWdRSu7FQ==", -2015704482),
         S.d("L6APjIdiX5TvWVdPVK1Aq85OIpSlDmzk", 519940590),
         true,
         S.d(
            "knnJHwS32JnYg6/zlBG2KTNAXDJKJNXDcEd7AOufWY6wa4+y2jIBPZWkGlz/HA7jw6EZ+K75D5l6YFWgJo1++d4yqmHnPukshZsLE58iIQGZY6Avqytz2RfQKmlL/we49Kz/UqFPX3HKm+G8",
            1270552769
         )
      );
      this.clickInInventory = var1.get(
         S.d("xGH4Vq7wsVIFCTUEXp76oM9MUCGjVw==", -379791580),
         S.d("pRqTxLDKF84nsj43whHF1/eksXddQBBdyoqN5RQ1xjK8c7Ja", 2142127357),
         false,
         S.d(
            "gKcHqQPUy7itXIgPn4T4HHU4IDihliUBOjjI98XblTCwtm6+Jfet0/72ZO8XJxdF2icbjlyL1/XjEd0rzk3UUVgPlJNry/DHp/epFYQ3Yjk6tqGjlzM3aBLYz0TitcyP5C4dyWXxeMZJqL0ht5GjJEATNBZIEHaA/cmYK0CfIBbLlXK8+GBjF5RZ6JA7i5c2L0aH/2ln6X6AocZT9AHnM2gt37YXxmfd/lDO2FYkQPgb+xioFaC2hzSFK3kLAfTuESF0UNurm3iQyZtKdMzYbdX3UjMRJUqm5RiXxENwl0m0/ORli1MjlNqXAFIcTwUpVh/cskGN38qkKailC4sgOOgNO00qRLdg0SL2QIGtpdg5k+2q2Ah7TQTU0xs=",
            1108919489
         )
      );
      if (var1.hasCategory(S.d("X+U7u2QvlPkXFHhlXLVRVjfpwm/FFacySSNQCmtm3rg=", -743801165))) {
         ConfigCategory var2 = var1.getCategory(S.d("njWjzzuMuE56boZ7M8gmHwI6j+oLCuTcqJFFG7QWVwQ=", 1311239884));
         if (var2.containsKey(S.d("t7mZ1fwQLEml6q/jfz0=", 1532613299)) && var2.get(S.d("nMGvxlPUYZqoPEAsSlk=", 703849446)).getBoolean()) {
            this.clickInInventory.set(true);
         }

         var1.removeCategory(var2);
      }
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property cpsProp() {
      return this.cps;
   }

   public Property patternProp() {
      return this.pattern;
   }

   public Property exhaustProp() {
      return this.exhaust;
   }

   public Property aimDelayProp() {
      return this.aimDelay;
   }

   public Property randomizeProp() {
      return this.randomize;
   }

   public Property holdingLeftProp() {
      return this.holdingLeft;
   }

   public Property whilstTargetingProp() {
      return this.whilstTargeting;
   }

   public Property notUsingItemProp() {
      return this.notUsingItem;
   }

   public Property breakBlocksProp() {
      return this.breakBlocks;
   }

   public Property noHitDelayProp() {
      return this.noHitDelay;
   }

   public Property clickInInventoryProp() {
      return this.clickInInventory;
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (!this.enabled.getBoolean() || var2.thePlayer == null || var2.theWorld == null) {
         this.nextClickAt = 0L;
      } else if (var1.phase == TickEvent.Phase.END) {
         if (this.noHitDelay.getBoolean() && var2.inGameHasFocus && var2.currentScreen == null) {
            GameAccess.setLeftClickCounter(var2, 0);
         }
      } else {
         boolean var3 = Mouse.isButtonDown(0);
         boolean var4 = var3 && !this.leftWasDown;
         this.leftWasDown = var3;
         if (!this.canClick(var2)) {
            this.nextClickAt = 0L;
         } else {
            int var5 = var2.gameSettings.keyBindAttack.getKeyCode();
            long var6 = System.currentTimeMillis();
            if (this.nextClickAt == 0L) {
               if (!var4) {
                  KeyBinding.onTick(var5);
               }

               this.nextClickAt = var6 + this.intervalMs();
            } else {
               int var8;
               for (var8 = 0; this.nextClickAt <= var6 && var8 < 3; this.nextClickAt = this.nextClickAt + this.intervalMs()) {
                  var8++;
               }

               if (this.nextClickAt <= var6) {
                  this.nextClickAt = var6 + this.intervalMs();
               }

               for (int var9 = 0; var9 < var8; var9++) {
                  KeyBinding.onTick(var5);
               }
            }
         }
      }
   }

   public static void beforeClick(Minecraft var0) {
      d var1 = instance;
      if (var1 != null && var1.enabled.getBoolean() && var1.noHitDelay.getBoolean()) {
         if (var0.objectMouseOver != null && var0.objectMouseOver.typeOfHit != MovingObjectType.MISS) {
            GameAccess.setLeftClickCounter(var0, 0);
         }
      }
   }

   public static void inventoryFrame(GuiContainer var0, Slot var1) {
      inventoryStep(var0, var1, Mouse.isButtonDown(0), GuiScreen.isShiftKeyDown());
   }

   public static void inventoryStep(GuiContainer var0, Slot var1, boolean var2, boolean var3) {
      d var4 = instance;
      Minecraft var5 = Minecraft.getMinecraft();
      if (var4 != null && var4.enabled.getBoolean() && var4.clickInInventory.getBoolean() && var5.thePlayer != null && var5.currentScreen == var0) {
         if (!var2 || !var4.inventoryWasPressed) {
            var4.inventoryWasPressed = var2;
            var4.lastInventorySlot = var2 && var1 != null ? var1.slotNumber : -1;
            var4.shopHeldSince = System.currentTimeMillis();
         } else if (Recovered_3y.itemShopSlot(var0, var1)) {
            if (var3) {
               var4.shopStep(var5, var0, var1);
            }
         } else if (var3 && var1 != null && var1.slotNumber != var4.lastInventorySlot && var5.thePlayer.inventory.getItemStack() == null) {
            long var6 = System.currentTimeMillis();
            int var8 = var5.thePlayer.ticksExisted;
            if (var6 >= var4.nextInventoryClickAt && var8 != var4.inventoryClickTick) {
               var4.lastInventorySlot = var1.slotNumber;
               if (var1.getHasStack()) {
                  var5.playerController.windowClick(var5.thePlayer.openContainer.windowId, var1.slotNumber, 0, 1, var5.thePlayer);
                  var4.nextInventoryClickAt = var6 + var4.inventoryDelayMs();
                  var4.inventoryClickTick = var8;
               }
            }
         }
      }
   }

   private void shopStep(Minecraft var1, GuiContainer var2, Slot var3) {
      long var4 = System.currentTimeMillis();
      int var6 = var1.thePlayer.ticksExisted;
      if (var4 - this.shopHeldSince >= 200L
         && var4 >= this.nextInventoryClickAt
         && var6 != this.inventoryClickTick
         && var3.getHasStack()
         && var1.thePlayer.inventory.getItemStack() == null) {
         if (!Recovered_3y.onClick(var2, var3.slotNumber, 0, 0)) {
            var1.playerController.windowClick(var1.thePlayer.openContainer.windowId, var3.slotNumber, 0, 0, var1.thePlayer);
         }

         double var7 = Math.max(1.0, this.cps.getInt(10));
         this.nextInventoryClickAt = var4 + (long)Math.max(30.0, 1000.0 / var7 + (this.random.nextInt(21) - 10));
         this.inventoryClickTick = var6;
      }
   }

   private long inventoryDelayMs() {
      if (!this.randomize.getBoolean()) {
         return 30L;
      } else {
         return this.random.nextFloat() < 0.12F ? 70L + this.random.nextInt(50) : 20L + this.random.nextInt(31);
      }
   }

   private boolean canClick(Minecraft var1) {
      EntityPlayerSP var2 = var1.thePlayer;
      if (var1.currentScreen == null && var1.inGameHasFocus) {
         boolean var3 = Mouse.isButtonDown(0);
         boolean var4 = Recovered_0.hasTarget();
         if (this.whilstTargeting.getBoolean() && !var4) {
            return false;
         } else if (!this.holdingLeft.getBoolean() || var3 || this.whilstTargeting.getBoolean() && var4) {
            return this.notUsingItem.getBoolean() && var2.isUsingItem()
               ? false
               : !this.breakBlocks.getBoolean() || var1.objectMouseOver == null || var1.objectMouseOver.typeOfHit != MovingObjectType.BLOCK;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private long intervalMs() {
      double var1 = Math.max(1.0, this.cps.getInt(10));
      if (this.randomize.getBoolean()) {
         double var3 = System.nanoTime() / 1.0E9;
         double var5 = 0.12 * Math.sin(var3 * 0.6 + this.phaseSlow)
            + 0.07 * Math.sin(var3 * 2.1 + this.phaseMed)
            + 0.04 * Math.sin(var3 * 4.7 + this.phaseFast);
         var1 *= 1.0 + var5;
      }

      var1 = Math.max(1.0, var1);
      double var8;
      if (S.d("KWdZNVxfm4t7aAqNO7QH1HWg", 1575180543).equals(this.pattern.getString())) {
         if (this.butterflyQuick) {
            var8 = 2.0 + this.random.nextInt(3);
         } else {
            var8 = 2000.0 / var1 - 3.0;
         }

         this.butterflyQuick = !this.butterflyQuick;
      } else if (this.randomize.getBoolean()) {
         var8 = 1000.0 / var1 + this.random.nextGaussian() * 10.0;
      } else {
         var8 = 1000.0 / var1 + (this.random.nextInt(21) - 10);
      }

      var8 += this.turnWait();
      if (this.exhaust.getBoolean() && this.random.nextFloat() < 0.06F) {
         var8 += 40.0 + this.random.nextInt(120);
      }

      return (long)Math.max(2.0, Math.min(400.0, var8));
   }

   private double turnWait() {
      int var1 = this.aimDelay.getInt(50);
      RotationManager var4 = RotationManager.get();
      float var2;
      float var3;
      if (var4.isActive()) {
         var2 = var4.getYaw();
         var3 = var4.getPitch();
      } else {
         EntityPlayerSP var5 = Minecraft.getMinecraft().thePlayer;
         if (var5 == null) {
            return 0.0;
         }

         var2 = var5.rotationYaw;
         var3 = var5.rotationPitch;
      }

      double var11 = 0.0;
      if (this.haveLast && var1 > 0) {
         float var7 = MathHelper.wrapAngleTo180_float(var2 - this.lastYaw);
         float var8 = var3 - this.lastPitch;
         double var9 = Math.sqrt(var7 * var7 + var8 * var8);
         var11 = Math.min(120.0, var9 * (var1 / 100.0) * 0.8);
      }

      this.lastYaw = var2;
      this.lastPitch = var3;
      this.haveLast = true;
      return var11;
   }
}
