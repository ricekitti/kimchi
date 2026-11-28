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
import net.minecraft.unmapped.C_12356698;
import net.minecraft.unmapped.C_23708450;
import net.minecraft.unmapped.C_45510667;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_85740840;
import net.minecraft.unmapped.C_87711245;
import net.minecraft.unmapped.C_24654288.C_25850426;
import org.lwjgl.input.Mouse;

public final class Recovered_40 {
   public static final String CAT = S.d("WHVnx7ubKmcrs5baZXSe7DLJ6sruBA==", -911522455);
   public static final String JITTER = S.d("q2PJR1W4voQCyjBy", -325786570);
   public static final String BUTTERFLY = S.d("oK+PIr3bGuE8h3Q7xToAdH57", -849814787);
   private static Recovered_40 instance;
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

   public Recovered_40(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("GM/RwT1yqlDvFHI4AvCwEn4llzkcQg==", -1686789145),
         S.d("8mEV2DQRsQXyzUNTSgM=", -326423227),
         false,
         S.d("oXPriNZNWXMLqj9gEn28uI6SxhihN/GxD5c7DUc7Zx0Vzpm/3EKr3JyCUlDSXyog7Ttje7wRZQUTcnx2IuWRX4ZVFEjbMxGimdZH2DHKZC60pg==", 363102471)
      );
      this.cps = var1.get(
         S.d("3r6odnqBxviLxX+iNto6fBWj6PXDGg==", -1486891335),
         S.d("iDduS3C7", -410017106),
         10,
         S.d("Cb6+DTpRu1xbUlt6mQHxcT0qdtmKvA4xB544Xk/OlRaOYOy6", 1305007926),
         1,
         20
      );
      this.pattern = var1.get(
         S.d("HlMQBmTvUlbjazLUZciqsOew06sVjw==", -699122685),
         S.d("xW8Ubv3ZtgOz5pcwAZ4=", 1008814230),
         S.d("OsVZvhgRsRLbiR88", 317766366),
         S.d(
            "e4PdZsi1pMuJJpDEVxYJwxz98JU2J2/QDN+99chzRUOhzfOUJdii0TRTiCNsE+3QvNLetsD6qphgMZfTSe2VoZkruP2qgWViC//MfgRfASJnYE/GqsgtsLZVsZ34alpRYN8Hscq779tSFVaW",
            -1199345954
         ),
         new String[]{S.d("r3Eja6QUJGTowcGL", 762384142), S.d("xiIN8ZA+4fSywOLj7lJ/Meph", 2040209065)}
      );
      this.randomize = var1.get(
         S.d("pY7dHIE80usdIfhLHmCZqcaUx9gU2g==", 998022697),
         S.d("FBFPZN3w8SBcdIdluh4iiskd", -1419923495),
         false,
         S.d("b/ydOdk5gAtrZ4Xi2YDKbiAvzoDXYqrfXUY4hXv5hGPbwBCJg9Ax40cHHwHLR539jip5Vz4GXsMoSYP1l9UasHVy", -367962744)
      );
      this.exhaust = var1.get(
         S.d("6Ud1IFY/sxYa6k5ei4n1JpCdWCMQ3A==", -230436552),
         S.d("XIpv+I/p3YgFbCy+MSY=", -1907488667),
         false,
         S.d("o+SYGDfv2cZ05ezM16sFfbJJQM0hRDDMYwKfquuHVlqUCgN9LQZhyqa0St6Q0O1ZR9p/qlcUgUNo6Rdpr25OSheg9eQkaSMU2YpOuPNqUXi6AA==", -1687078737)
      );
      this.aimDelay = var1.get(
         S.d("Tq97cmCTptAWW/XKJgg86GTvxuNGMw==", -1982071249),
         S.d("VOPKUipkFDRep6qu1l9M6qRq", 1189758253),
         50,
         S.d(
            "aB0TySVZahUFU03g8NZaEtH2TiOPN7fIcgTE2Zl7GBr/n/UdWNCmRQCZvV12hf7ydoP1Hd05sATw2ygFAnXF4jVzxZLqAAb9Omvj7pRBdzPPlkwlRS886bsRPWUJiF8zMZh3yQSCuDelqiXeSESQIcEgzCqkvUGCNlCqYXZPxoCP8WSzfgURAq0CpEdtEljgj8/PJMe/S0M3tncYlywNrcOfl9JRO0ccsOZ2mRwNmX2Ct7ysUn5/YlmBie5aIw==",
            -1714798
         ),
         0,
         100
      );
      this.holdingLeft = var1.get(
         S.d("f0u/rOFNDaiJNd+oeRHmmlfZGspaaQ==", 1909621388),
         S.d("r+Yy7P6V0SV3oB+7n5Z9b4EpDwe9SyD8", -1397441851),
         true,
         S.d("10a0/lpkExSIxbtFPX1RDUXjcGKOam3x5/RQ/mmhpBkpMTDW3/ueFakfPu4ArklOBvp2XbT7bHy0B8RXC10=", 1023634662)
      );
      this.whilstTargeting = var1.get(
         S.d("3i6PSdO+VCJvkqvkFHUoX6d2BGwiDQ==", -1524173797),
         S.d("UGbx3Z8CUpLjt5nlxglCRyK+VuwJUHZftLVHzoo0kFY=", 422584374),
         false,
         S.d("XLltm25KrTo7DWzXRmcWFx42k84gRJ8Xy94sxn2lCci+zON0kkqMfOMCZprr4e/9Yrw4xRcaXqsO/5wwhMc8+/olvdsP+/eDf3W4BvGJHYhXpoQm", 352912880)
      );
      this.notUsingItem = var1.get(
         S.d("zVEAv6b/7vGApSX+nfJvLCrGFcAODw==", 955294280),
         S.d("gNCYnhQLkS04v+XwNefAb0SUdm5baYOMvFbc6g==", 1521006428),
         true,
         S.d("+ewh0iuL/Nj4tDrXNW6nv4JhUH1QKRuHqx5jhgXajpeO6TmCxP2yJugK1/bJI2mVw901hO4CSo6uljlzVvg0wbJ2BdArJHli7GkD2A0lnYB9wDmKq1tDeg==", 1001551930)
      );
      this.breakBlocks = var1.get(
         S.d("5Af6f9mOSm8Jhotz0eEdUVfLnIgh0Q==", 1095574368),
         S.d("fvK254x5xl7eXQ65ODVxdEbokBoXOKMR", 1065946650),
         false,
         S.d(
            "UqhhpU6eysSra1twMXChksAAxalx4FsFRBOhqir1mW1KgMS3uGrD7fRlk7vQlLR4dH1ckM6nYUbzcp4dH92Sxe6cJOt1JsyuwEyjhsl5KoTYgUCzd8QY8EjUz/PXbcqNFZBcF9RAbDCkHw==",
            -126005660
         )
      );
      this.noHitDelay = var1.get(
         S.d("8KlPM0+Flp1tmDAcTUKNX1TPn/MNmg==", 299921001),
         S.d("wNA63D+T5ynDPsYRuMRNvCSyTKpfzU+L", -1031373258),
         true,
         S.d(
            "VY0gbhCSAYKm5pyyox3lgxdEoqPC2XnmWPquA0zbBchSKApDvWvauN7S1/eMGjH1hgPHzU3dWMStkX5RGIm/Dypgii6ZUDa8fVSotOWYnn68+KyJKI3sKaMa1/Wvy+ExZjY9FL5zC6uEpPjh",
            -603869041
         )
      );
      this.clickInInventory = var1.get(
         S.d("O72ZXqIYhaIBKItYpyIaV6zO1Jfq6A==", -299736325),
         S.d("s5jKJMmflNXN9rP3egW1lFPOuhTlBXI32CLXB/md730/FR/Z", 111194242),
         false,
         S.d(
            "8zxY6Dt8q7YgtPf7W4Je1Es1IYVWcc9B7+00PXUWVbu87q5tLV5kmTR+iGMXiiA3zYIfN+R6w+dmhixKag/8Lzqydm1XPQESVQNMASS4kDzHGxC6USoMZuvbIJ+gwt2SbvUpMuVh7bzi2opKtFv9Buh0rAcKmD/hBdc2gswA9wwlDKlx12xDWX2OrmKd6vYqbIWXYd+a9JQyrFMTxYs/A+H4SUDSPZgGfHVZs1hqODOOXaZ8VZHCnYi9GqWwHFK3wnZHZEEopHA0Q3FTS1w8pg3DxMbYsmZ3dj6m3bEvsh2y3eBKuCDhg18KUbBUBTB8OGJ5SiY8NG2Ea+WhYDgDJIY5iJ853hbqIOdN3616AI8W5uFkvg33OIkCnjs=",
            162728356
         )
      );
      if (var1.hasCategory(S.d("AkizoqjmilTttWBrhdYbSbIrr24XzHaIVEuREvDtuHo=", -990585052))) {
         ConfigCategory var2 = var1.getCategory(S.d("WdE6+jT+ICzbwALL2AYncSx++DPiXcsiWGiNpo/MNm0=", 422454502));
         if (var2.containsKey(S.d("2ic3I2qrw7EzPO7lgaM=", -239691216)) && var2.get(S.d("52N49ltt+g5AXHPkYak=", 1085507536)).getBoolean()) {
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
      Minecraft var2 = Minecraft.m_20213497();
      if (!this.enabled.getBoolean() || var2.f_28396371 == null || var2.f_26407825 == null) {
         this.nextClickAt = 0L;
      } else if (var1.phase == TickEvent.Phase.END) {
         if (this.noHitDelay.getBoolean() && var2.f_92501186 && var2.f_70816363 == null) {
            GameAccess.setLeftClickCounter(var2, 0);
         }
      } else {
         boolean var3 = Mouse.isButtonDown(0);
         boolean var4 = var3 && !this.leftWasDown;
         this.leftWasDown = var3;
         if (!this.canClick(var2)) {
            this.nextClickAt = 0L;
         } else {
            int var5 = var2.f_58088711.f_16700522.m_31350030();
            long var6 = System.currentTimeMillis();
            if (this.nextClickAt == 0L) {
               if (!var4) {
                  C_23708450.m_48437315(var5);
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
                  C_23708450.m_48437315(var5);
               }
            }
         }
      }
   }

   public static void beforeClick(Minecraft var0) {
      Recovered_40 var1 = instance;
      if (var1 != null && var1.enabled.getBoolean() && var1.noHitDelay.getBoolean()) {
         if (var0.f_81460813 != null && var0.f_81460813.f_92820457 != C_25850426.f_05942551) {
            GameAccess.setLeftClickCounter(var0, 0);
         }
      }
   }

   public static void inventoryFrame(C_87711245 var0, C_12356698 var1) {
      inventoryStep(var0, var1, Mouse.isButtonDown(0), C_85740840.m_31868779());
   }

   public static void inventoryStep(C_87711245 var0, C_12356698 var1, boolean var2, boolean var3) {
      Recovered_40 var4 = instance;
      Minecraft var5 = Minecraft.m_20213497();
      if (var4 != null && var4.enabled.getBoolean() && var4.clickInInventory.getBoolean() && var5.f_28396371 != null && var5.f_70816363 == var0) {
         if (!var2 || !var4.inventoryWasPressed) {
            var4.inventoryWasPressed = var2;
            var4.lastInventorySlot = var2 && var1 != null ? var1.f_00184299 : -1;
            var4.shopHeldSince = System.currentTimeMillis();
         } else if (Recovered_19.itemShopSlot(var0, var1)) {
            if (var3) {
               var4.shopStep(var5, var0, var1);
            }
         } else if (var3 && var1 != null && var1.f_00184299 != var4.lastInventorySlot && var5.f_28396371.f_29439708.m_54140007() == null) {
            long var6 = System.currentTimeMillis();
            int var8 = var5.f_28396371.f_41909716;
            if (var6 >= var4.nextInventoryClickAt && var8 != var4.inventoryClickTick) {
               var4.lastInventorySlot = var1.f_00184299;
               if (var1.m_66326040()) {
                  var5.f_17639899.m_01117962(var5.f_28396371.f_25936683.f_66294390, var1.f_00184299, 0, 1, var5.f_28396371);
                  var4.nextInventoryClickAt = var6 + var4.inventoryDelayMs();
                  var4.inventoryClickTick = var8;
               }
            }
         }
      }
   }

   private void shopStep(Minecraft var1, C_87711245 var2, C_12356698 var3) {
      long var4 = System.currentTimeMillis();
      int var6 = var1.f_28396371.f_41909716;
      if (var4 - this.shopHeldSince >= 200L
         && var4 >= this.nextInventoryClickAt
         && var6 != this.inventoryClickTick
         && var3.m_66326040()
         && var1.f_28396371.f_29439708.m_54140007() == null) {
         if (!Recovered_19.onClick(var2, var3.f_00184299, 0, 0)) {
            var1.f_17639899.m_01117962(var1.f_28396371.f_25936683.f_66294390, var3.f_00184299, 0, 0, var1.f_28396371);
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
      C_57778754 var2 = var1.f_28396371;
      if (var1.f_70816363 == null && var1.f_92501186) {
         boolean var3 = Mouse.isButtonDown(0);
         boolean var4 = Recovered_22.hasTarget();
         if (this.whilstTargeting.getBoolean() && !var4) {
            return false;
         } else if (!this.holdingLeft.getBoolean() || var3 || this.whilstTargeting.getBoolean() && var4) {
            return this.notUsingItem.getBoolean() && var2.m_14571956()
               ? false
               : !this.breakBlocks.getBoolean() || var1.f_81460813 == null || var1.f_81460813.f_92820457 != C_25850426.f_13890456;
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
      if (S.d("PGYMH8GHN4ms0K2/l7opHcy/", -972862548).equals(this.pattern.getString())) {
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
         C_57778754 var5 = Minecraft.m_20213497().f_28396371;
         if (var5 == null) {
            return 0.0;
         }

         var2 = var5.f_80130373;
         var3 = var5.f_03549461;
      }

      double var11 = 0.0;
      if (this.haveLast && var1 > 0) {
         float var7 = C_45510667.m_83449261(var2 - this.lastYaw);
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
