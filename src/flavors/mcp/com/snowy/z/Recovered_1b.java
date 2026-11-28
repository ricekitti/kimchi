package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockFalling;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemSpade;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.item.ItemTool;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;

public final class Recovered_1b {
   public static final String CAT = S.d("K8iGv0NnBszEUFfl4WHOm6rwY5I=", 442732524);
   private static Recovered_1b instance;
   public static final String[] KINDS = new String[]{
      S.d("918Nacu0kjI=", 973823777),
      S.d("tFZG5zgH1vPeYA==", -767825074),
      S.d("wWBHe06ylav71Wdu", -2117130334),
      S.d("j2oX7cHAdZfADp84nBU=", -1147482687),
      S.d("DLf40nL6", -1365583201),
      S.d("upgSgqPl9jnTPJV+", 1516838665),
      S.d("9S70ZAi8tbbUoKIq", 1573745388),
      S.d("mYYIGqum", -398933131),
      S.d("r4EpLPYZdQnYBxd0", 1029588379),
      S.d("/eLqOTVlcr8=", -1224876408),
      S.d("+4InPp2cHUGvJR6FRGE1JQtst8fSaA==", -785671863),
      S.d("utumKe730/m99njZZEQyyA==", -867300978),
      S.d("G5vuVoXOYv3WDIGfb6tO+DfYPxJIHfxR", 1770764288),
      S.d("+ZxtQbStQku5PZTMgWz2B9jXL4173hs9", 1735104936),
      S.d("erXWbZYL+AnSxz0bPZ4Nx66tB1uezA==", -1563682248),
      S.d("Rs9m+7ZHszqY3UDCO9eAA1iYaunJSA==", 201172263),
      S.d("yQ7JOEKo0Rw9v3YKeb04+/FgqFZppfeF", 708051129),
      S.d("rUoHs/Qoy0O8av987C3GnA==", 209452660),
      S.d("2q3Z1HIo", -1037796245),
      S.d("f9oR6CnFzOJl/1hiajA=", 1096936148),
      S.d("enz6S/e9B/+m8Vq8MrFrkthv6HV285+12Ic1Rg==", 745918050),
      S.d("kzK/LWC9xhmkb8WIvGGh73R6Pjf6jgJd", 748357066),
      S.d("KSfNRunNXgeTCtV/DOXWuGq//h7HMg==", 1095763865),
      S.d("5w2JIt+Q5UCOZJadrMjjYcpFwDwO5r2TNjKte7tg", 1894389221),
      S.d("hSgIfrQpKCo=", -538038463),
      S.d("ZoVOj5+V6ybscGo/VfaHKtCrml67Y9wcEaOmt069", 530753085),
      S.d("gMUZW5MgPLR2Jw==", 1605617554)
   };
   public static final int BACKUPS = 2;
   private final Property enabled;
   private final Property openDelay;
   private final Property minDelay;
   private final Property maxDelay;
   private final Property closeWhenDone;
   private final Property allowManual;
   private final Property equipArmor;
   private final Property dropWorseArmor;
   private final Property sortHotbar;
   private final Property fallback;
   private final Property[] slots = new Property[9];
   private final Property[][] slotBackups = new Property[9][2];
   private final Property dropWorse;
   private final Property mergeStacks;
   private final Random random = new Random();
   private GuiContainer seen;
   private String lastClick = "";
   private int repeats;
   private long nextAt;
   private boolean done;
   private final Item[] manual = new Item[36];
   private Object manualWorld;
   private ItemStack[] beforeClick;

   public Recovered_1b(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("9VEHZfKaiuYScS2xWm4fOExtv6g=", -1790292128),
         S.d("+CqP52C8AGcbFTRjJYI=", 869858560),
         false,
         S.d("tcLEgG64Op9MA1AFobqOUjHxUkjWxFVlt0euPIpka/QUPhb7ogMmu0HZ5lqObR5H/wAQTEWRX2eulAUnYl/1pziCHJdF1lNbjPXinpVvU2/KehRh6xZK/iuPvuk=", -837565966)
      );
      this.openDelay = var1.get(
         S.d("RXqnYq/fsOfCWsJyC0cv1tbWhlA=", -773267178),
         S.d("W077UsCXfATiARXOyYhChE3EEWA=", 1506887847),
         150,
         S.d("FjSLmZwc8CB/p0qoe+tKGncL4rHa4YHQL70af0mC7v8/DM6/1KkHTFHMCdXsv5AMV34nxBMfDh1xlac3b10YocgIHejO5+KfFuISvQyr", -1212382274),
         0,
         1000
      );
      this.minDelay = var1.get(
         S.d("8bOvYgRiHGFkAAq9YgRcJekPpzc=", -1786353453),
         S.d("S1e76psnhTfcVNJMgJT7MyQC", -1309362280),
         80,
         S.d("MWRimKjn20ORKZLB9zGuOY0xFGUQ6qDoLhwrm0w+XNo60//oNS6ICCmLN98Nwsu51GuYjgNoB7qucg==", 767693186),
         0,
         500
      );
      this.maxDelay = var1.get(
         S.d("+K1mypfUudeA0sYvIVKywnwqCbQ=", -1255970472),
         S.d("/P4EBDiF2Ga7ecRpdqrgyuHg", 519838856),
         120,
         S.d("ynBZG97ySrMWAOVnjL6xxSPDGsSUBxxcXkNtWERWhfMjcd2KE7KSVgB+xNF3vVnXr4Z6ztJ4q3lwKQ==", -1507962738),
         0,
         500
      );
      this.closeWhenDone = var1.get(
         S.d("pNU2aHniI2JaqEhxdJapUyM8wdw=", -2007618184),
         S.d("PXLKML6jTRYizUNABTMsJG1O7HFZS0pa3QggTmnV", -1359115300),
         false,
         S.d("0+zZzYy+ee5Fd21/CjAs4N+fd7OpqinOhMOxiMZjMdlMm9EBt9atSzMdhznF5jKKIn/6fpKF9v1iI4Y9ok8=", 1881704596)
      );
      this.allowManual = var1.get(
         S.d("tn3YBn0OHubijZ7+atRHJMgI/Co=", 1202699162),
         S.d("sNFvsTWwRA6hTUQ7xAKBBEFj9dEObepK", 1632087078),
         false,
         S.d("WCClFnn5UDPHjBO0O+jd0lLABaxqc2k+mY42wQYCGZYazs4Lb4r06apQAWv0mzQRcg9kVgr5prQC4clONPvH3flTv/w=", -894486231)
      );
      this.equipArmor = var1.get(
         S.d("Zox6Oefs1sTyRSRufmZUNmOYrsI=", -553008913),
         S.d("SmaJciaiZ3069ZpMJcUtSKSuHNlxBQ==", -699718009),
         true,
         S.d("VR2bVafIPAhOPtF/bzdLB9tAOr7gIrBZlSSLvWSodXA/BiIB/1xsKjkSZznmbMYY", 113371784)
      );
      this.dropWorseArmor = var1.get(
         S.d("c9mBqoa9QlopNuHClIFIFRbTqqg=", 1474728166),
         S.d("G2i7rHbdg0RQBxvQ/BZcbQllhTpsKTfZNFfVnCPFTdI=", -2102120728),
         false,
         S.d("e+KKvrPJs1gBVj9+KkCSitGl1JsXcnOgOHCYSZgD8CGkjEEXBdo0XNI1gLkYzu9mj+BA8xycAcrx/IqTPQj3ZmIyQloE00bXGqJyyTb14DdwzkAjYjOqYQ==", -1883008427)
      );
      this.sortHotbar = var1.get(
         S.d("b4A3jnJG4RqMPqMQXmOf5rXOhvo=", 2110170231),
         S.d("RpbD3n11YxTWCmXvEq55Iv7yb07HCw==", 1192268214),
         true,
         S.d("ZhWB4dJ0Qs/eWVe8i7/WrvQJdWd6w/I0GQqP/BSqxJLIWuKRlLdwyTVTpuQLxBEVGxuAlJv7J6VigmIc7qBbluX2bl6F7x70FDaAXRC+MbwbTmPS1uDgtw==", 284551239)
      );
      this.fallback = var1.get(
         S.d("JjIciMsMOl4LhlhJ68I9Pn1Z530=", 1545815445),
         S.d("OuWDAOexBlgA4nJ8KnK6mA==", -921429390),
         true,
         S.d("9m4x7Z8lsktlt6V+m7lJ10GuNFKcHpet/Zpl99tb+jfYoXOzhc13MREnPzK1Gey3UsTwsRJxr9g/qslW7SHt1do2HJBC2YSsS54s7vHDac5wgJZ+hYo/T+pIlPqRpK4y", -403356247)
      );

      for (int var2 = 0; var2 < 9; var2++) {
         this.slots[var2] = var1.get(
            S.d("lFhT9+dNCohTjlIWWAJXWGOhbzk=", -373959503),
            S.d("u6wh4f7+MlXiAg==", 1358335991) + (var2 + 1),
            S.d("Ctn9Wd+tEAA=", -1608429664),
            S.d("eqrrizIlXuj14jq1kjd+p5NuOjFXgR34G0/HbzT61Fs3Ow==", 377864693) + (var2 + 1) + S.d("jlpYEAZNI8cdoHLRFx4=", 274023760),
            KINDS
         );

         for (int var3 = 0; var3 < 2; var3++) {
            this.slotBackups[var2][var3] = var1.get(
               S.d("IF/ujGmKa+/BTtmHqr7WnvoHG/I=", -1857637599),
               S.d("7vqLb179zo3Yhg==", -1248746475)
                  + (var2 + 1)
                  + S.d("1G5rshWJtFL0DuW7EOE=", 1163783653)
                  + (var3 == 0 ? "" : S.d("mkc=", 1050731186) + (var3 + 1)),
               S.d("zMk2dFFxbzw=", -635829055),
               S.d("fuoaUuYY1vvOmtdR2JptdEX2fgTfmW67JrUgOc2zyuSMGz5a8PZhJA==", 1792102228)
                  + (var2 + 1)
                  + S.d("y3Gg2CMSHm2zw2lCSndwqEgzivwQXcuocOxBOQb6mXO0BrdjhaNKX3n3sJDrwTb/YHkcHRwUYTulpO2vSObPJ62uwVhKzw==", -148421360),
               KINDS
            );
         }
      }

      this.mergeStacks = var1.get(
         S.d("nFxqcGRif5VpCdw4NEyvWy6hdt4=", 1850217713),
         S.d("eMXxrajrUpptUAy+sQc/TcvV+H2frk+T", -1962172955),
         true,
         S.d("qK68fhgbD6YjMxqh/D3JnotgPelH2hacCauXmMaEtM3bVAVrJnKV2/kkCnI=", 966819604)
      );
      this.dropWorse = var1.get(
         S.d("T1XRXGGI4hm1zhR3vhdIzTYnF4w=", 19466446),
         S.d("SN1s1ZOdMnutcPMiu/s2gzt1xXwO1ns9Pxo0zQitKkc=", -341816812),
         false,
         S.d("pKVXiBaorOJNf7czYb6mkMH8njmvIlhj2E9hVZqIC+ZGU04SzAxvIN6n5agyaMFc6Emiop4nHz2zqcu2IeieDK0mTAJNGU3iY+GmWaXvBLgG1Rq2KNL9xMka", -1327617143)
      );
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property openDelayProp() {
      return this.openDelay;
   }

   public Property minDelayProp() {
      return this.minDelay;
   }

   public Property maxDelayProp() {
      return this.maxDelay;
   }

   public Property closeWhenDoneProp() {
      return this.closeWhenDone;
   }

   public Property allowManualProp() {
      return this.allowManual;
   }

   public Property equipArmorProp() {
      return this.equipArmor;
   }

   public Property dropWorseArmorProp() {
      return this.dropWorseArmor;
   }

   public Property sortHotbarProp() {
      return this.sortHotbar;
   }

   public Property fallbackProp() {
      return this.fallback;
   }

   public Property slotProp(int var1) {
      return this.slots[var1];
   }

   public Property slotBackupProp(int var1, int var2) {
      return this.slotBackups[var1][var2];
   }

   public Property dropWorseProp() {
      return this.dropWorse;
   }

   public Property mergeStacksProp() {
      return this.mergeStacks;
   }

   public static void onFrame(GuiContainer var0) {
      Recovered_1b var1 = instance;
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1 != null && var2.thePlayer != null && var2.currentScreen == var0) {
         if (var1.enabled.getBoolean() && var0 instanceof GuiInventory && !var2.playerController.isInCreativeMode()) {
            long var3 = System.currentTimeMillis();
            if (var0 != var1.seen) {
               var1.seen = var0;
               var1.done = false;
               var1.lastClick = "";
               var1.repeats = 0;
               var1.nextAt = var3 + Math.max(0, var1.openDelay.getInt(150));
            } else if (!var1.done && var3 >= var1.nextAt && var2.thePlayer.inventory.getItemStack() == null) {
               int[] var5 = var1.next(var2.thePlayer);
               String var6 = var5 == null ? "" : var5[0] + S.d("v0Q=", -1133830586) + var5[1] + S.d("0ZM=", -450521880) + var5[2];
               var1.repeats = var6.equals(var1.lastClick) ? var1.repeats + 1 : 0;
               var1.lastClick = var6;
               if (var1.repeats >= 3) {
                  var5 = null;
               }

               if (var5 == null) {
                  var1.done = true;
                  if (var1.closeWhenDone.getBoolean()) {
                     var2.thePlayer.closeScreen();
                  }
               } else {
                  var2.playerController.windowClick(var2.thePlayer.inventoryContainer.windowId, var5[0], var5[1], var5[2], var2.thePlayer);
                  var1.nextAt = var3 + var1.delay();
               }
            }
         } else {
            var1.seen = null;
         }
      }
   }

   public static void beforeManualClick() {
      Recovered_1b var0 = instance;
      Minecraft var1 = Minecraft.getMinecraft();
      if (var0 != null && var1.thePlayer != null && var0.enabled.getBoolean() && var0.allowManual.getBoolean() && var1.currentScreen instanceof GuiInventory) {
         ItemStack[] var2 = var1.thePlayer.inventory.mainInventory;
         var0.beforeClick = new ItemStack[36];

         for (int var3 = 0; var3 < 36; var3++) {
            var0.beforeClick[var3] = var2[var3] == null ? null : var2[var3].copy();
         }
      }
   }

   public static void afterManualClick() {
      Recovered_1b var0 = instance;
      Minecraft var1 = Minecraft.getMinecraft();
      if (var0 != null && var0.beforeClick != null && var1.thePlayer != null) {
         ItemStack[] var2 = var1.thePlayer.inventory.mainInventory;
         var0.forgetOtherWorld(var1);

         for (int var3 = 0; var3 < 36; var3++) {
            ItemStack var4 = var0.beforeClick[var3];
            ItemStack var5 = var2[var3];
            if (var5 != null && (var4 == null || !sameItem(var4, var5) || var4.stackSize != var5.stackSize)) {
               var0.manual[var3] = var5.getItem();
            }
         }

         var0.beforeClick = null;
         var0.nextAt = Math.max(var0.nextAt, System.currentTimeMillis() + var0.delay());
      }
   }

   private void forgetOtherWorld(Minecraft var1) {
      if (this.manualWorld != var1.theWorld) {
         this.manualWorld = var1.theWorld;
         Arrays.fill(this.manual, null);
      }
   }

   private void manualLocks(ItemStack[] var1, boolean[] var2, boolean[] var3) {
      this.forgetOtherWorld(Minecraft.getMinecraft());
      boolean var4 = this.allowManual.getBoolean();

      for (int var5 = 0; var5 < 36; var5++) {
         if (this.manual[var5] != null) {
            if (var4 && var1[var5] != null && var1[var5].getItem() == this.manual[var5]) {
               var2[var5] = true;
               if (var5 < 9) {
                  var3[var5] = true;
               }
            } else {
               this.manual[var5] = null;
            }
         }
      }
   }

   private long delay() {
      int var1 = Math.min(this.minDelay.getInt(80), this.maxDelay.getInt(120));
      int var2 = Math.max(this.minDelay.getInt(80), this.maxDelay.getInt(120));
      return var1 + (var2 > var1 ? this.random.nextInt(var2 - var1 + 1) : 0);
   }

   private static int window(int var0) {
      return var0 < 9 ? 36 + var0 : var0;
   }

   private int[] next(EntityPlayer var1) {
      ItemStack[] var2 = var1.inventory.mainInventory;
      boolean[] var3 = new boolean[36];
      boolean[] var4 = new boolean[9];
      this.manualLocks(var2, var3, var4);
      if (this.equipArmor.getBoolean()) {
         int[] var5 = this.armorStep(var1, var2, var3);
         if (var5 != null) {
            return var5;
         }
      }

      if (this.sortHotbar.getBoolean()) {
         int[] var6 = this.hotbarStep(var2, var3, var4);
         if (var6 != null) {
            return var6;
         }
      }

      if (this.mergeStacks.getBoolean()) {
         int[] var7 = this.mergeStep(var2, var3, var4);
         if (var7 != null) {
            return var7;
         }
      }

      return this.dropWorse.getBoolean() ? this.dropStep(var2, var3, var4) : null;
   }

   private int[] armorStep(EntityPlayer var1, ItemStack[] var2, boolean[] var3) {
      for (int var4 = 0; var4 < 4; var4++) {
         int var5 = 5 + var4;
         ItemStack var6 = var1.inventory.armorInventory[3 - var4];
         float var7 = armorScore(var6, var4);
         int var8 = -1;
         float var9 = var7;

         for (int var10 = 0; var10 < 36; var10++) {
            float var11 = var3[var10] ? 0.0F : armorScore(var2[var10], var4);
            if (var11 > var9 + 1.0E-4F) {
               var9 = var11;
               var8 = var10;
            }
         }

         if (var8 >= 0) {
            if (var6 == null) {
               return new int[]{window(var8), 0, 1};
            }

            if (this.dropWorseArmor.getBoolean()) {
               return new int[]{var5, 1, 4};
            }

            if (hasEmptySlot(var2, var3)) {
               return new int[]{var5, 0, 1};
            }
         }
      }

      return null;
   }

   private static boolean hasEmptySlot(ItemStack[] var0, boolean[] var1) {
      for (int var2 = 9; var2 < 36; var2++) {
         if (var0[var2] == null && !var1[var2]) {
            return true;
         }
      }

      return false;
   }

   private int[] hotbarStep(ItemStack[] var1, boolean[] var2, boolean[] var3) {
      String[] var4 = new String[9];

      for (int var5 = 0; var5 < 9; var5++) {
         var4[var5] = var3[var5] ? S.d("TQlaFncS4J4=", -1595162955) : this.slots[var5].getString();
      }

      for (int var17 = 0; var17 < 9; var17++) {
         String var6 = var4[var17];
         if (!S.d("67wOcxurMHU=", -636308367).equals(var6)) {
            float var7 = this.slotValue(var1[var17], var17);
            int var8 = -1;
            float var9 = var7;

            for (int var10 = 0; var10 < 36; var10++) {
               if (var10 != var17
                  && !var2[var10]
                  && var1[var10] != null
                  && (var10 >= 9 || !var3[var10])
                  && (var10 >= 9 || S.d("5M62mQCzgH4=", -542668713).equals(var4[var10]) || !(this.value(var1[var10], var4[var10]) > 0.0F))) {
                  float var11 = this.slotValue(var1[var10], var17);
                  if (var11 > var9 + 1.0E-4F) {
                     var9 = var11;
                     var8 = var10;
                  }
               }
            }

            if (var8 >= 0) {
               return new int[]{window(var8), var17, 2};
            }

            ItemStack var18 = var1[var17];
            if (var18 != null && var7 > 0.0F && var18.isStackable() && var18.stackSize < var18.getMaxStackSize()) {
               int var19 = var18.getMaxStackSize() - var18.stackSize;
               int var12 = -1;
               boolean var13 = false;

               for (int var14 = 0; var14 < 36; var14++) {
                  if (var14 != var17
                     && !var2[var14]
                     && var1[var14] != null
                     && (var14 >= 9 || !var3[var14] && (S.d("c4iR4m2C6Mo=", 644598670).equals(var4[var14]) || !(this.value(var1[var14], var4[var14]) > 0.0F)))
                     && sameItem(var18, var1[var14])) {
                     boolean var15 = var1[var14].stackSize <= var19;
                     boolean var16 = var12 < 0
                        || var15 && !var13
                        || var15 == var13 && var14 >= 9 && var12 < 9
                        || var15 == var13 && var14 >= 9 == var12 >= 9 && var1[var14].stackSize > var1[var12].stackSize;
                     if (var16) {
                        var12 = var14;
                        var13 = var15;
                     }
                  }
               }

               if (var12 >= 0) {
                  return new int[]{window(var12), 0, 1};
               }
            }
         }
      }

      return null;
   }

   private int[] mergeStep(ItemStack[] var1, boolean[] var2, boolean[] var3) {
      for (int var4 = 0; var4 < 9; var4++) {
         ItemStack var5 = var1[var4];
         if (var5 != null && !var3[var4] && var5.isStackable() && var5.stackSize < var5.getMaxStackSize()) {
            for (int var6 = var4 + 1; var6 < 9; var6++) {
               ItemStack var7 = var1[var6];
               if (var7 != null && !var3[var6] && var7.stackSize < var7.getMaxStackSize() && sameItem(var5, var7)) {
                  return new int[]{window(var6), 0, 1};
               }
            }
         }
      }

      for (int var8 = 0; var8 < 9; var8++) {
         ItemStack var9 = var1[var8];
         if (var9 != null && !var3[var8] && var9.isStackable() && var9.stackSize < var9.getMaxStackSize()) {
            for (int var10 = 9; var10 < 36; var10++) {
               if (var1[var10] != null && !var2[var10] && sameItem(var9, var1[var10]) && var1[var10].stackSize <= var9.getMaxStackSize() - var9.stackSize) {
                  return new int[]{var10, 0, 1};
               }
            }
         }
      }

      return null;
   }

   private static boolean sameItem(ItemStack var0, ItemStack var1) {
      return var0.getItem() == var1.getItem()
         && (!var0.getHasSubtypes() || var0.getMetadata() == var1.getMetadata())
         && ItemStack.areItemStackTagsEqual(var0, var1);
   }

   private int[] dropStep(ItemStack[] var1, boolean[] var2, boolean[] var3) {
      String[] var4 = new String[]{
         S.d("GV8i9MXzO/iDVQ==", 313634019),
         S.d("YLq44vuyb+F4sYDBULM=", -1262131143),
         S.d("ypxweJPX", -1185502030),
         S.d("6eyzAKmSLjYWTM6S", 1627311245),
         S.d("z21gdaNZ", -433060535)
      };

      for (String var8 : var4) {
         int var9 = -1;
         float var10 = 0.0F;

         for (int var11 = 0; var11 < 36; var11++) {
            float var12 = this.value(var1[var11], var8);
            if (var12 > var10) {
               var10 = var12;
               var9 = var11;
            }
         }

         if (var9 >= 0) {
            for (int var13 = 0; var13 < 36; var13++) {
               if (var13 != var9 && !var2[var13] && (var13 >= 9 || !var3[var13])) {
                  float var14 = this.value(var1[var13], var8);
                  if (var14 > 0.0F && var14 < var10) {
                     return new int[]{window(var13), 1, 4};
                  }
               }
            }
         }
      }

      return null;
   }

   private float slotValue(ItemStack var1, int var2) {
      String var3 = this.slots[var2].getString();
      if (S.d("UgRlTdenfmw=", 1587530666).equals(var3)) {
         return 0.0F;
      }

      float var4 = this.value(var1, var3);
      if (var4 > 0.0F) {
         return var4;
      }

      float var5 = 1.0E-4F;

      for (Property var9 : this.slotBackups[var2]) {
         String var10 = var9.getString();
         if (!S.d("4LsPX34lYG4=", -597399928).equals(var10)) {
            float var11 = score(var1, var10);
            if (var11 > 0.0F) {
               return var11 * var5;
            }
         }

         var5 *= 0.01F;
      }

      return 0.0F;
   }

   private float value(ItemStack var1, String var2) {
      float var3 = score(var1, var2);
      if (!(var3 > 0.0F) && this.fallback.getBoolean() && var1 != null) {
         if (S.d("tSAtZc1bKThsNw==", 958753728).equals(var2)) {
            return score(var1, S.d("JzycOBFKA4jSk3bK", -1865607537)) * 0.01F;
         } else if (S.d("bto3KKyx/pNPgMOanoacNyjl4uMrxw==", 1020319310).equals(var2)) {
            return score(var1, S.d("IHLwr28uqNMkg/j5gn0OwALgPLmnhj3Z", -733016877)) * 0.01F;
         } else {
            return S.d("dT9Ftoa3ak7Z9ukAzaAni19IFzWDtWyD", -925492537).equals(var2)
               ? score(var1, S.d("BCPodgicw8AozSe0tx0Qu3gUXF4PPw==", 1827784448)) * 0.01F
               : 0.0F;
         }
      } else {
         return var3;
      }
   }

   private static float score(ItemStack var0, String var1) {
      if (var0 != null && var0.getItem() != null) {
         Item var2 = var0.getItem();
         int var3 = var0.stackSize;
         if (S.d("qI85WjKKXOWQuw==", 1206965573).equals(var1)) {
            return var2 instanceof ItemSword ? damage(var0) : 0.0F;
         }

         if (S.d("zfpgGftg+EN58p0u", 644447895).equals(var1)) {
            return !(var2 instanceof ItemSword) && !(var2 instanceof ItemTool) ? 0.0F : damage(var0);
         }

         if (S.d("5uiss0ICU/hjZSvLnWY=", -963954185).equals(var1)) {
            return var2 instanceof ItemPickaxe ? tool(var0, Blocks.stone) : 0.0F;
         }

         if (S.d("s81Cc7u4", 1008419948).equals(var1)) {
            return var2 instanceof ItemAxe ? tool(var0, Blocks.log) : 0.0F;
         }

         if (S.d("zqWs1er1pLXxEA/3", 801122138).equals(var1)) {
            return var2 instanceof ItemSpade ? tool(var0, Blocks.dirt) : 0.0F;
         }

         if (S.d("qRb2W8A91B8Q6apD", -1585762454).equals(var1)) {
            return var2 == Items.shears ? 1.0F + level(Enchantment.efficiency, var0) + durability(var0) : 0.0F;
         }

         if (S.d("qFmDAxY2", 962004113).equals(var1)) {
            return var2 instanceof ItemBow
               ? 1.0F + level(Enchantment.power, var0) + 0.5F * level(Enchantment.punch, var0) + 0.5F * level(Enchantment.flame, var0) + durability(var0)
               : 0.0F;
         }

         if (S.d("wQ4E8Gj/wo48se22", -1854058929).equals(var1)) {
            return placeable(var0) ? var3 : 0.0F;
         }

         if (S.d("9YQiiUaS880=", 571287120).equals(var1)) {
            return block(var0) == Blocks.wool ? var3 : 0.0F;
         }

         if (S.d("c7CnA2C8w82RczcnHztRer3en0h0Xg==", -1900677065).equals(var1)) {
            return var2 == Items.ender_pearl ? var3 : 0.0F;
         }

         if (S.d("Z5OHIYYQD3+bTWWsf8RnIw==", -1748136907).equals(var1)) {
            return var2 == Items.fire_charge ? var3 : 0.0F;
         }

         if (S.d("MTTcG7livXw5adVTBLylUbXl1V225qRH", -1703117262).equals(var1)) {
            return var2 == Items.golden_apple ? var3 + (var0.getMetadata() == 1 ? 100.0F : 0.0F) : 0.0F;
         }

         if (S.d("qh8YEWjdtmppJbYmqyv9TVwBCke5eTr0", 2013188482).equals(var1)) {
            return var2 == Items.water_bucket ? 1.0F : 0.0F;
         }

         if (S.d("zt+97yKjRccjCZeUFFmzjMUqHY8Mrw==", 674345022).equals(var1)) {
            return var2 == Items.lava_bucket ? 1.0F : 0.0F;
         }

         if (S.d("59HwNjQvy6Y4zzuGEi9WTEKO6fU+GQ==", -842106984).equals(var1)) {
            return var2 == Items.fishing_rod ? 1.0F + durability(var0) : 0.0F;
         }

         if (!S.d("nq0K/mk/d23PvenFVmc9yxyugGfltp5C", -1126550959).equals(var1)) {
            if (S.d("VtLGL7faCsuJjMKYPhuBoQ==", 180817322).equals(var1)) {
               return var2 == Items.stick ? 1.0F + 10.0F * level(Enchantment.knockback, var0) : 0.0F;
            } else if (S.d("/GTSZ9Je", 2107232862).equals(var1)) {
               return block(var0) == Blocks.tnt ? var3 : 0.0F;
            } else if (S.d("BkpqovXT4+ZWL7z+T0w=", -274761612).equals(var1)) {
               return block(var0) == Blocks.ladder ? var3 : 0.0F;
            } else if (S.d("pkVvMVrmc/1Vwt1K05suNoMjk5Qfjd2D/ddhhA==", -203293059).equals(var1)) {
               return potion(var0, Potion.heal.id, Potion.regeneration.id);
            } else if (S.d("je1av2cqCfqQIEVFimZvBnNuy5fCR11h", 2107149824).equals(var1)) {
               return potion(var0, Potion.moveSpeed.id, -1);
            } else if (S.d("F0yKDMnnZiXqqmxZIUFkt7c/byr7DA==", 398045846).equals(var1)) {
               return potion(var0, Potion.jump.id, -1);
            } else if (S.d("l3N2WZDGgEiT3mxn3o9fkLSwiZQJkNWb/7y2RNo9", -1570526016).equals(var1)) {
               return potion(var0, Potion.damageBoost.id, -1);
            } else if (S.d("2Q/E8dd1yXw=", 1082312515).equals(var1)) {
               return var2 == Items.mushroom_stew ? 1.0F : 0.0F;
            } else if (S.d("aL8eqOzzsbmlVaXj0g0yRZrDJG9koE702KWY8AZ0", -1008092538).equals(var1)) {
               return var2 == Items.flint_and_steel ? 1.0F + durability(var0) : 0.0F;
            } else if (S.d("waJg2DW/z5j7XQ==", 1800931273).equals(var1)) {
               return block(var0) == Blocks.chest ? var3 : 0.0F;
            } else {
               return 0.0F;
            }
         } else {
            return var2 != Items.snowball && var2 != Items.egg ? 0.0F : var3;
         }
      } else {
         return 0.0F;
      }
   }

   private static float damage(ItemStack var0) {
      float var1 = 0.0F;

      for (AttributeModifier var3 : var0.getAttributeModifiers().get(SharedMonsterAttributes.attackDamage.getAttributeUnlocalizedName())) {
         var1 += (float)var3.getAmount();
      }

      return var1
         + 1.25F * level(Enchantment.sharpness, var0)
         + 0.5F * level(Enchantment.fireAspect, var0)
         + 0.2F * level(Enchantment.knockback, var0)
         + durability(var0);
   }

   private static float tool(ItemStack var0, Block var1) {
      float var2 = var0.getStrVsBlock(var1);
      int var3 = level(Enchantment.efficiency, var0);
      if (var2 > 1.0F && var3 > 0) {
         var2 += var3 * var3 + 1;
      }

      return var2 + durability(var0);
   }

   private static float armorScore(ItemStack var0, int var1) {
      if (var0 != null && var0.getItem() instanceof ItemArmor && ((ItemArmor)var0.getItem()).armorType == var1) {
         ItemArmor var2 = (ItemArmor)var0.getItem();
         return var2.damageReduceAmount
            + 1.25F * level(Enchantment.protection, var0)
            + 0.4F * (level(Enchantment.projectileProtection, var0) + level(Enchantment.blastProtection, var0) + level(Enchantment.fireProtection, var0))
            + 0.25F * level(Enchantment.thorns, var0)
            + 0.1F * level(Enchantment.unbreaking, var0)
            + durability(var0);
      } else {
         return 0.0F;
      }
   }

   private static float durability(ItemStack var0) {
      return !var0.isItemStackDamageable() ? 0.0F : 0.01F * (1.0F - (float)var0.getItemDamage() / Math.max(1, var0.getMaxDamage()));
   }

   private static int level(Enchantment var0, ItemStack var1) {
      return var0 == null ? 0 : EnchantmentHelper.getEnchantmentLevel(var0.effectId, var1);
   }

   private static Block block(ItemStack var0) {
      return var0.getItem() instanceof ItemBlock ? ((ItemBlock)var0.getItem()).getBlock() : null;
   }

   private static boolean placeable(ItemStack var0) {
      Block var1 = block(var0);
      return var1 != null
         && var1.isFullCube()
         && var1.getMaterial().isSolid()
         && !(var1 instanceof BlockFalling)
         && var1 != Blocks.tnt
         && var1 != Blocks.chest
         && var1 != Blocks.trapped_chest
         && var1 != Blocks.ender_chest
         && var1 != Blocks.crafting_table
         && var1 != Blocks.furnace
         && var1 != Blocks.lit_furnace
         && var1 != Blocks.command_block
         && var1 != Blocks.mob_spawner
         && var1 != Blocks.slime_block;
   }

   private static float potion(ItemStack var0, int var1, int var2) {
      if (!(var0.getItem() instanceof ItemPotion)) {
         return 0.0F;
      }

      List var3 = ((ItemPotion)var0.getItem()).getEffects(var0);
      if (var3 == null) {
         return 0.0F;
      }

      float var4 = 0.0F;

      for (PotionEffect var6 : var3) {
         if (var6.getPotionID() == var1 || var2 >= 0 && var6.getPotionID() == var2) {
            float var7 = 10.0F * (var6.getAmplifier() + 1) + var6.getDuration() / 1200.0F - (ItemPotion.isSplash(var0.getMetadata()) ? 0.5F : 0.0F);
            var4 = Math.max(var4, var7);
         }
      }

      return var4;
   }
}
