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

public final class Recovered_3a {
   public static final String CAT = S.d("C+ILsxPQxx8CfeP5alEvuBv/DCA=", -223496174);
   private static Recovered_3a instance;
   public static final String[] KINDS = new String[]{
      S.d("V8H6uNj2rBA=", 1961944371),
      S.d("Cptj1coY9NF4SQ==", -83372519),
      S.d("xOZBBGp1WD8EoQdV", -1958060483),
      S.d("I1Xp7yExABdKDADKeu0=", 1629863798),
      S.d("+jWOWVas", -1607858555),
      S.d("a06xBhIPVtF6+wmh", 32913244),
      S.d("rZkcPd06W1hIOJwH", 11499828),
      S.d("coRKLtgs", -918841680),
      S.d("kb16lKyhaL2wguH9", 40641152),
      S.d("42tObLc2KEA=", 881380374),
      S.d("Ap+n3I2uz9n0Yw3xi3SaCVSZU70F8Q==", -466211210),
      S.d("/Si8JKrMkHCRT9KpaBa/kA==", 2023556905),
      S.d("/0OLAm5dBMAX78dPtSynAo6l7dCUJ87Z", -1599313524),
      S.d("GIFhVUFp3l+da+RDEkF1qTdnBYKAipHL", 1072255643),
      S.d("ot84iSxHcGNfil1VQWQOGJc/lCdpew==", -107021057),
      S.d("1xnDk9YSsIOtwJAwUsRVZDzx1hbmZg==", -1493306725),
      S.d("ZUbPy/cPDvM9Ryhn5Cq7N8guaWpTWEet", 1523340353),
      S.d("IpoRURw9ELKamF0Lof3uhw==", -1710088404),
      S.d("qb0vQTza", -2086818294),
      S.d("6sIpHzX59vi/O1qJi8Y=", -61677995),
      S.d("Ht3ucKXg+jEz1jdsfi8buvzrJxTUdexWdKDuGw==", -1957350703),
      S.d("BKJR14f+cLg2HXWknW6SuJIxhFTp/aqb", -562272171),
      S.d("jze+XKBEHmeGNxMddMADeOOWfM4EiA==", 1994503075),
      S.d("Hn+cuOggCe+JPrWcSZ1t3+qbdd5mahqmpLSl13qb", 1489645628),
      S.d("UXPluj2nUhE=", -786907196),
      S.d("oUp4pdhFJbdooZRjVxAIPIjoVQm64w2ahMBgz3x1", 1094481302),
      S.d("JiB0Zq7OH1tsHA==", 103636091)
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

   public Recovered_3a(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("sAXe4eixEFLW9h8DNwb8LOYtwJc=", 1144245605),
         S.d("6Fy+eAISS/aN0MHwowc=", -1693764524),
         false,
         S.d("aaCkb+F3qJProw+A3MebI2AShmQIWHXa8/u/y42L+hM3PqVxAjlC7kpuVDeDVo7QPbA8waBDachahWoyqDgrNL60/MfNPh3E+zcO6oeo6/8vrLLRZ9cxZFQNtYk=", -1079657904)
      );
      this.openDelay = var1.get(
         S.d("lRl8GKBaygpTtfciW9KQJrcF6gA=", -1420679512),
         S.d("Zxv8o6KD/tE3448q/veCxhj4ZYQ=", 1841344662),
         150,
         S.d("NIvF7gQFEyS/rwJLIojs7R0kOymy3bxcyhgDx7UYEA9pCA5NngAhmZfjbRPq5u4uZ/3xXWRspNHiGg7vY1zjO+tqkVOQ68F8jDZEoFJ2", -1525450265),
         0,
         1000
      );
      this.minDelay = var1.get(
         S.d("FKHlLCPpEWwFKEmjXddJaTC9iFw=", 378513450),
         S.d("SlJoRzy91pIZP1ELsjiA4xka", 71343601),
         80,
         S.d("f4iIMKbOH/bW43e6GfKEP95SuTr/QjebznsOIMGNOXAvQaEa2MGgzCvrHZGE1Wzxx5yvVXD2Odtcow==", -1396527042),
         0,
         500
      );
      this.maxDelay = var1.get(
         S.d("81EDMTuRlSJem46GgC5trEdkNR0=", 1942314126),
         S.d("JfDtcjT5P+0MSjSS74Cbpn/w", 292191095),
         120,
         S.d("PUeJCUuiL0z7JbdDtEd3hgCGoJVv3oSXSj/H1P5MURkH4lT0xwhGefKW3IIFtvtRASuik5NpJvcr1Q==", -1893529952),
         0,
         500
      );
      this.closeWhenDone = var1.get(
         S.d("vlpHJ3nlulHz9/RI6wwxIHjjUZQ=", 1425712864),
         S.d("mj8zHm2FgAg/jDAHeKlSzXbQ0xNiDHaNFWlIPBDl", 105234145),
         false,
         S.d("1CEb1V1bNgDf57O9PoRV6aszyPlylgLyjYXszNwOWhV9SSpO2a+dsX6bsnkR5JuZpMzrfoxa6c1Y6gWSM5Q=", 2096789329)
      );
      this.allowManual = var1.get(
         S.d("jeKwk/Py1wSxgDJRZwcs6aoe9yI=", 741849283),
         S.d("Df/wr8kMUI4un6wSfY4e8M4u4cwMGIhf", 1682216243),
         false,
         S.d("h22+648DGK34T0D6UgsUGVll8PXkP8gIXHc03kaOp2LZGIyyJmyRszjtZ1vRghh7K/zqx8dzvcPTCzaAzqgLGihGJ1k=", -179914442)
      );
      this.equipArmor = var1.get(
         S.d("REd370SYOGIGjm7R+gUvepfuS64=", 188519615),
         S.d("dPUyxWqBdDvRE18mSnK5rPj/NzQukg==", -612790186),
         true,
         S.d("T9dpj/rHDP/X9tXrJ6zyhs7Z9ytu33Y8FZXKi3j/4D+iADJmP0iXJUuC+GgDZA9J", -768448215)
      );
      this.dropWorseArmor = var1.get(
         S.d("emBZ8gM44k0AIo4RTogn8ybGWnk=", 1449913942),
         S.d("oMUXzeH7yanMXJveE9XAV0oxZuVpcfK51VpkmduZTOI=", 1999129435),
         false,
         S.d("mA5/nwZM0v7ackxANfhp6A2DGpldmH1hLqwuyXoXeV5WvfGBTOL0nPkNH11cIAi0OnDg7Ujc4mJ7+suhYtsZUVsRne655u4zPPqGvbRCYV5lol8R3wTdWw==", 1066775325)
      );
      this.sortHotbar = var1.get(
         S.d("MzHxuDOBjC4k0CCHv4MuUWiMVz8=", 1507701036),
         S.d("4UNFZ/Tbk/f5oi+sCVLXpsgRhHp6kQ==", 1280505715),
         true,
         S.d("+fIXxIIVJhlbHzDK8GlH2SP5a/fFd0YPFaqRHRc79HYDWolO6kUC5O8RcHoDS74+0AWwYFMIsXE4fhNJwBXVocdsOZRDzz13Yt7MKRGl+cqJKTqXMgI0TQ==", -2043494348)
      );
      this.fallback = var1.get(
         S.d("b4/ZF3xMSkj5Q9+fPCn/h798P/I=", 286744500),
         S.d("D+uoqwhkJhWz7b4ruc75HA==", 504020906),
         true,
         S.d("qW7DCxNV7UdViVLW5vNpiHDbhJo56betkdG/tzAohxzUPmFJa0vZZ0ArAvfABWkFriJP1MPzgBQOfc2knKooel2V7+Um6zE1sehLL9pnGSVH2+c7Gu5vK83b69uDakXM", -1323164839)
      );

      for (int var2 = 0; var2 < 9; var2++) {
         this.slots[var2] = var1.get(
            S.d("Anp+s24Qn2U09dpZ7bMAd5tG8CY=", -610566411),
            S.d("FBlsbGswBBLbxQ==", -375842332) + (var2 + 1),
            S.d("H2TlXCFM60E=", 274465491),
            S.d("oHvmreZhOvWCKA/P2BizPfWCwINu0HPGEnhHwIskXUtQng==", 149865700) + (var2 + 1) + S.d("7nsFSEYkobEUkN4p+9A=", 124330310),
            KINDS
         );

         for (int var3 = 0; var3 < 2; var3++) {
            this.slotBackups[var2][var3] = var1.get(
               S.d("9f3qRZVDd6llMd/Eaa9IOktY9bA=", -1410611145),
               S.d("svYN6feFhgKJLw==", 184325281)
                  + (var2 + 1)
                  + S.d("YoQiDYEc+yRfmBHQ0aM=", -395285327)
                  + (var3 == 0 ? "" : S.d("pXo=", -2004973455) + (var3 + 1)),
               S.d("FWrscOu10Hc=", -736520499),
               S.d("3IZAyD3avfOJs+GdBD99dy5HiPUafWXqzaVFX+E3WpGUO0y137XYyw==", 1830111000)
                  + (var2 + 1)
                  + S.d("LMksbGezk44bB0kVclzAtY5rVHkOQ+dtlKOmDHwKJ6TufjeM+vunvBVl+c8/XbEOf2v9hNDbSBh0qCXEcOPIkIY+bKoCXw==", 42723864),
               KINDS
            );
         }
      }

      this.mergeStacks = var1.get(
         S.d("tZIOqF0RM/aWosu57S839nS9KxQ=", -191394487),
         S.d("AoaLjHxic/t0EJ/YxY/wy3ZPu+5B2pcK", 1647555440),
         true,
         S.d("KuPwpycOPO13bEyWzqg2MkNDUm3YTuenK15qyhPgEgSzW90HDABmMG8qUGk=", -1513115441)
      );
      this.dropWorse = var1.get(
         S.d("EO/ivGe04UO9K82TLzygP/Fgmbw=", 395206489),
         S.d("Jn7Hnj0ZebcrV8Xg56uqnrFIQ5YZiYCHgsJ/sXK0pdY=", -1668920761),
         false,
         S.d("6naolZe3x2A+Q+H2cO4Df17GSa2dCfIkHCeBw3w9Tp4EGet+byi/ob+XIDESI/jeYj8XIbO/dcPgOecN50oBd0z3J5l0RlzlWTfO2XCgDiSaYEUOY1n9ZI35", 1782003430)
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
      Recovered_3a var1 = instance;
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1 != null && var2.field_71439_g != null && var2.field_71462_r == var0) {
         if (var1.enabled.getBoolean() && var0 instanceof GuiInventory && !var2.field_71442_b.func_78758_h()) {
            long var3 = System.currentTimeMillis();
            if (var0 != var1.seen) {
               var1.seen = var0;
               var1.done = false;
               var1.lastClick = "";
               var1.repeats = 0;
               var1.nextAt = var3 + Math.max(0, var1.openDelay.getInt(150));
            } else if (!var1.done && var3 >= var1.nextAt && var2.field_71439_g.field_71071_by.func_70445_o() == null) {
               int[] var5 = var1.next(var2.field_71439_g);
               String var6 = var5 == null ? "" : var5[0] + S.d("5jo=", 333381038) + var5[1] + S.d("dgI=", 2058237204) + var5[2];
               var1.repeats = var6.equals(var1.lastClick) ? var1.repeats + 1 : 0;
               var1.lastClick = var6;
               if (var1.repeats >= 3) {
                  var5 = null;
               }

               if (var5 == null) {
                  var1.done = true;
                  if (var1.closeWhenDone.getBoolean()) {
                     var2.field_71439_g.func_71053_j();
                  }
               } else {
                  var2.field_71442_b.func_78753_a(var2.field_71439_g.field_71069_bz.field_75152_c, var5[0], var5[1], var5[2], var2.field_71439_g);
                  var1.nextAt = var3 + var1.delay();
               }
            }
         } else {
            var1.seen = null;
         }
      }
   }

   public static void beforeManualClick() {
      Recovered_3a var0 = instance;
      Minecraft var1 = Minecraft.func_71410_x();
      if (var0 != null
         && var1.field_71439_g != null
         && var0.enabled.getBoolean()
         && var0.allowManual.getBoolean()
         && var1.field_71462_r instanceof GuiInventory) {
         ItemStack[] var2 = var1.field_71439_g.field_71071_by.field_70462_a;
         var0.beforeClick = new ItemStack[36];

         for (int var3 = 0; var3 < 36; var3++) {
            var0.beforeClick[var3] = var2[var3] == null ? null : var2[var3].func_77946_l();
         }
      }
   }

   public static void afterManualClick() {
      Recovered_3a var0 = instance;
      Minecraft var1 = Minecraft.func_71410_x();
      if (var0 != null && var0.beforeClick != null && var1.field_71439_g != null) {
         ItemStack[] var2 = var1.field_71439_g.field_71071_by.field_70462_a;
         var0.forgetOtherWorld(var1);

         for (int var3 = 0; var3 < 36; var3++) {
            ItemStack var4 = var0.beforeClick[var3];
            ItemStack var5 = var2[var3];
            if (var5 != null && (var4 == null || !sameItem(var4, var5) || var4.field_77994_a != var5.field_77994_a)) {
               var0.manual[var3] = var5.func_77973_b();
            }
         }

         var0.beforeClick = null;
         var0.nextAt = Math.max(var0.nextAt, System.currentTimeMillis() + var0.delay());
      }
   }

   private void forgetOtherWorld(Minecraft var1) {
      if (this.manualWorld != var1.field_71441_e) {
         this.manualWorld = var1.field_71441_e;
         Arrays.fill(this.manual, null);
      }
   }

   private void manualLocks(ItemStack[] var1, boolean[] var2, boolean[] var3) {
      this.forgetOtherWorld(Minecraft.func_71410_x());
      boolean var4 = this.allowManual.getBoolean();

      for (int var5 = 0; var5 < 36; var5++) {
         if (this.manual[var5] != null) {
            if (var4 && var1[var5] != null && var1[var5].func_77973_b() == this.manual[var5]) {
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
      ItemStack[] var2 = var1.field_71071_by.field_70462_a;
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
         ItemStack var6 = var1.field_71071_by.field_70460_b[3 - var4];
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
         var4[var5] = var3[var5] ? S.d("sYDrJOL3X0Y=", -1393007627) : this.slots[var5].getString();
      }

      for (int var17 = 0; var17 < 9; var17++) {
         String var6 = var4[var17];
         if (!S.d("Zr3oSlkYQP8=", -1152987257).equals(var6)) {
            float var7 = this.slotValue(var1[var17], var17);
            int var8 = -1;
            float var9 = var7;

            for (int var10 = 0; var10 < 36; var10++) {
               if (var10 != var17
                  && !var2[var10]
                  && var1[var10] != null
                  && (var10 >= 9 || !var3[var10])
                  && (var10 >= 9 || S.d("M0LQy8oyY7M=", -1598126088).equals(var4[var10]) || !(this.value(var1[var10], var4[var10]) > 0.0F))) {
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
            if (var18 != null && var7 > 0.0F && var18.func_77985_e() && var18.field_77994_a < var18.func_77976_d()) {
               int var19 = var18.func_77976_d() - var18.field_77994_a;
               int var12 = -1;
               boolean var13 = false;

               for (int var14 = 0; var14 < 36; var14++) {
                  if (var14 != var17
                     && !var2[var14]
                     && var1[var14] != null
                     && (var14 >= 9 || !var3[var14] && (S.d("yA817rnYI2A=", -254027522).equals(var4[var14]) || !(this.value(var1[var14], var4[var14]) > 0.0F)))
                     && sameItem(var18, var1[var14])) {
                     boolean var15 = var1[var14].field_77994_a <= var19;
                     boolean var16 = var12 < 0
                        || var15 && !var13
                        || var15 == var13 && var14 >= 9 && var12 < 9
                        || var15 == var13 && var14 >= 9 == var12 >= 9 && var1[var14].field_77994_a > var1[var12].field_77994_a;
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
         if (var5 != null && !var3[var4] && var5.func_77985_e() && var5.field_77994_a < var5.func_77976_d()) {
            for (int var6 = var4 + 1; var6 < 9; var6++) {
               ItemStack var7 = var1[var6];
               if (var7 != null && !var3[var6] && var7.field_77994_a < var7.func_77976_d() && sameItem(var5, var7)) {
                  return new int[]{window(var6), 0, 1};
               }
            }
         }
      }

      for (int var8 = 0; var8 < 9; var8++) {
         ItemStack var9 = var1[var8];
         if (var9 != null && !var3[var8] && var9.func_77985_e() && var9.field_77994_a < var9.func_77976_d()) {
            for (int var10 = 9; var10 < 36; var10++) {
               if (var1[var10] != null && !var2[var10] && sameItem(var9, var1[var10]) && var1[var10].field_77994_a <= var9.func_77976_d() - var9.field_77994_a) {
                  return new int[]{var10, 0, 1};
               }
            }
         }
      }

      return null;
   }

   private static boolean sameItem(ItemStack var0, ItemStack var1) {
      return var0.func_77973_b() == var1.func_77973_b()
         && (!var0.func_77981_g() || var0.func_77960_j() == var1.func_77960_j())
         && ItemStack.func_77970_a(var0, var1);
   }

   private int[] dropStep(ItemStack[] var1, boolean[] var2, boolean[] var3) {
      String[] var4 = new String[]{
         S.d("pAcJQ8CXL3DCMQ==", 2124280718),
         S.d("5eLUC+SLrO80T9tlZGE=", 2117861646),
         S.d("U0I4dU+h", 1934785931),
         S.d("4sCNFh8fyOLbvwUn", 1716728786),
         S.d("iDwKJ8v8", -368969754)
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
      if (S.d("CE93a9pHmik=", 678170035).equals(var3)) {
         return 0.0F;
      }

      float var4 = this.value(var1, var3);
      if (var4 > 0.0F) {
         return var4;
      }

      float var5 = 1.0E-4F;

      for (Property var9 : this.slotBackups[var2]) {
         String var10 = var9.getString();
         if (!S.d("SHtkbvwrrSg=", 1838617958).equals(var10)) {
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
         if (S.d("6rno3DqUQnHVQw==", -1443231100).equals(var2)) {
            return score(var1, S.d("8FxJFRWVQEVVUKCk", -1912704889)) * 0.01F;
         } else if (S.d("cFKO0Pw8nFMWnGqRYbxO+ykT2j0xVw==", 145349752).equals(var2)) {
            return score(var1, S.d("HcAtx8QSRUoHWm2O5Y1/7M88Q+3PnpJb", 416225644)) * 0.01F;
         } else {
            return S.d("2cWEM+87zx7iwXE/2BNSMKrOMnYop7gu", -978927940).equals(var2)
               ? score(var1, S.d("7r/f+PmnmshAUEHFVJ2NZUosA3gX6Q==", -105609444)) * 0.01F
               : 0.0F;
         }
      } else {
         return var3;
      }
   }

   private static float score(ItemStack var0, String var1) {
      if (var0 != null && var0.func_77973_b() != null) {
         Item var2 = var0.func_77973_b();
         int var3 = var0.field_77994_a;
         if (S.d("fCqUovBt9mBrlQ==", -78679869).equals(var1)) {
            return var2 instanceof ItemSword ? damage(var0) : 0.0F;
         }

         if (S.d("W2IwW9J6ngx6HJsO", 1667942503).equals(var1)) {
            return !(var2 instanceof ItemSword) && !(var2 instanceof ItemTool) ? 0.0F : damage(var0);
         }

         if (S.d("Im3IosgeuiItWsfDl4k=", 472785538).equals(var1)) {
            return var2 instanceof ItemPickaxe ? tool(var0, Blocks.field_150348_b) : 0.0F;
         }

         if (S.d("2UUPlgEp", 647195411).equals(var1)) {
            return var2 instanceof ItemAxe ? tool(var0, Blocks.field_150364_r) : 0.0F;
         }

         if (S.d("iXqUhJ7deeD9Bhms", 1001309996).equals(var1)) {
            return var2 instanceof ItemSpade ? tool(var0, Blocks.field_150346_d) : 0.0F;
         }

         if (S.d("BnIY523YioPw5z2n", -1611901874).equals(var1)) {
            return var2 == Items.field_151097_aZ ? 1.0F + level(Enchantment.field_77349_p, var0) + durability(var0) : 0.0F;
         }

         if (S.d("ZEtKNuhz", -1731308747).equals(var1)) {
            return var2 instanceof ItemBow
               ? 1.0F
                  + level(Enchantment.field_77345_t, var0)
                  + 0.5F * level(Enchantment.field_77344_u, var0)
                  + 0.5F * level(Enchantment.field_77343_v, var0)
                  + durability(var0)
               : 0.0F;
         }

         if (S.d("RUmRStvNpPijb7D5", 444515197).equals(var1)) {
            return placeable(var0) ? var3 : 0.0F;
         }

         if (S.d("Oa59tVjAHSI=", -1359795304).equals(var1)) {
            return block(var0) == Blocks.field_150325_L ? var3 : 0.0F;
         }

         if (S.d("2ovccqNnPJ6jr24xNxzPLW2PXaBF3w==", -1935703862).equals(var1)) {
            return var2 == Items.field_151079_bi ? var3 : 0.0F;
         }

         if (S.d("tHB3MDQFaUvsXVx9OGUvvQ==", -1971859519).equals(var1)) {
            return var2 == Items.field_151059_bz ? var3 : 0.0F;
         }

         if (S.d("V8A4IPqcRrT6g/kbIi9c2001KzpsT3eF", 2144328503).equals(var1)) {
            return var2 == Items.field_151153_ao ? var3 + (var0.func_77960_j() == 1 ? 100.0F : 0.0F) : 0.0F;
         }

         if (S.d("WumcLT0EpwjBBmu1dI1jqgsH33i3r7sX", -1820763002).equals(var1)) {
            return var2 == Items.field_151131_as ? 1.0F : 0.0F;
         }

         if (S.d("+82xX3c3oZXtwfEEha7tSDL+yKeczw==", -1790040586).equals(var1)) {
            return var2 == Items.field_151129_at ? 1.0F : 0.0F;
         }

         if (S.d("x69YpAnHM6kvH/2b2qA7amFfMEJDRg==", 1339375120).equals(var1)) {
            return var2 == Items.field_151112_aM ? 1.0F + durability(var0) : 0.0F;
         }

         if (!S.d("HgsZDeELGX2cxeO1xspxQnovff+Auc3M", 2130373455).equals(var1)) {
            if (S.d("g9jL+Mixabgy+9eg1QPe9w==", -113897560).equals(var1)) {
               return var2 == Items.field_151055_y ? 1.0F + 10.0F * level(Enchantment.field_180313_o, var0) : 0.0F;
            } else if (S.d("4RyLsGAD", -1032610970).equals(var1)) {
               return block(var0) == Blocks.field_150335_W ? var3 : 0.0F;
            } else if (S.d("mqqlnQq/UsMfn9hkhWk=", -2113563712).equals(var1)) {
               return block(var0) == Blocks.field_150468_ap ? var3 : 0.0F;
            } else if (S.d("s1fii8kGByqekoHhD5mn4U6JRSYiUryAprroCA==", -833345633).equals(var1)) {
               return potion(var0, Potion.field_76432_h.field_76415_H, Potion.field_76428_l.field_76415_H);
            } else if (S.d("SMR5Iniu330V6zCFlhf7lDwljLEEUQpF", 1629989813).equals(var1)) {
               return potion(var0, Potion.field_76424_c.field_76415_H, -1);
            } else if (S.d("2u20nyiDbUytGY/jHvo7ZsLDGBHOOQ==", -250785941).equals(var1)) {
               return potion(var0, Potion.field_76430_j.field_76415_H, -1);
            } else if (S.d("eKHCBKhVzkmEBfi/dxF/gJTBqhqD4I1EBD5aqWhY", -1962699241).equals(var1)) {
               return potion(var0, Potion.field_76420_g.field_76415_H, -1);
            } else if (S.d("zTT83iJxjmk=", 1174827454).equals(var1)) {
               return var2 == Items.field_151009_A ? 1.0F : 0.0F;
            } else if (S.d("GhJc7PBk1qwu9UQkOzTd2xG4vrNkfboJW1Iz3l8P", 71912317).equals(var1)) {
               return var2 == Items.field_151033_d ? 1.0F + durability(var0) : 0.0F;
            } else if (S.d("srPqOo2XVuQzuw==", -1958277484).equals(var1)) {
               return block(var0) == Blocks.field_150486_ae ? var3 : 0.0F;
            } else {
               return 0.0F;
            }
         } else {
            return var2 != Items.field_151126_ay && var2 != Items.field_151110_aK ? 0.0F : var3;
         }
      } else {
         return 0.0F;
      }
   }

   private static float damage(ItemStack var0) {
      float var1 = 0.0F;

      for (AttributeModifier var3 : var0.func_111283_C().get(SharedMonsterAttributes.field_111264_e.func_111108_a())) {
         var1 += (float)var3.func_111164_d();
      }

      return var1
         + 1.25F * level(Enchantment.field_180314_l, var0)
         + 0.5F * level(Enchantment.field_77334_n, var0)
         + 0.2F * level(Enchantment.field_180313_o, var0)
         + durability(var0);
   }

   private static float tool(ItemStack var0, Block var1) {
      float var2 = var0.func_150997_a(var1);
      int var3 = level(Enchantment.field_77349_p, var0);
      if (var2 > 1.0F && var3 > 0) {
         var2 += var3 * var3 + 1;
      }

      return var2 + durability(var0);
   }

   private static float armorScore(ItemStack var0, int var1) {
      if (var0 != null && var0.func_77973_b() instanceof ItemArmor && ((ItemArmor)var0.func_77973_b()).field_77881_a == var1) {
         ItemArmor var2 = (ItemArmor)var0.func_77973_b();
         return var2.field_77879_b
            + 1.25F * level(Enchantment.field_180310_c, var0)
            + 0.4F * (level(Enchantment.field_180308_g, var0) + level(Enchantment.field_77327_f, var0) + level(Enchantment.field_77329_d, var0))
            + 0.25F * level(Enchantment.field_92091_k, var0)
            + 0.1F * level(Enchantment.field_77347_r, var0)
            + durability(var0);
      } else {
         return 0.0F;
      }
   }

   private static float durability(ItemStack var0) {
      return !var0.func_77984_f() ? 0.0F : 0.01F * (1.0F - (float)var0.func_77952_i() / Math.max(1, var0.func_77958_k()));
   }

   private static int level(Enchantment var0, ItemStack var1) {
      return var0 == null ? 0 : EnchantmentHelper.func_77506_a(var0.field_77352_x, var1);
   }

   private static Block block(ItemStack var0) {
      return var0.func_77973_b() instanceof ItemBlock ? ((ItemBlock)var0.func_77973_b()).func_179223_d() : null;
   }

   private static boolean placeable(ItemStack var0) {
      Block var1 = block(var0);
      return var1 != null
         && var1.func_149686_d()
         && var1.func_149688_o().func_76220_a()
         && !(var1 instanceof BlockFalling)
         && var1 != Blocks.field_150335_W
         && var1 != Blocks.field_150486_ae
         && var1 != Blocks.field_150447_bR
         && var1 != Blocks.field_150477_bB
         && var1 != Blocks.field_150462_ai
         && var1 != Blocks.field_150460_al
         && var1 != Blocks.field_150470_am
         && var1 != Blocks.field_150483_bI
         && var1 != Blocks.field_150474_ac
         && var1 != Blocks.field_180399_cE;
   }

   private static float potion(ItemStack var0, int var1, int var2) {
      if (!(var0.func_77973_b() instanceof ItemPotion)) {
         return 0.0F;
      }

      List var3 = ((ItemPotion)var0.func_77973_b()).func_77832_l(var0);
      if (var3 == null) {
         return 0.0F;
      }

      float var4 = 0.0F;

      for (PotionEffect var6 : var3) {
         if (var6.func_76456_a() == var1 || var2 >= 0 && var6.func_76456_a() == var2) {
            float var7 = 10.0F * (var6.func_76458_c() + 1) + var6.func_76459_b() / 1200.0F - (ItemPotion.func_77831_g(var0.func_77960_j()) ? 0.5F : 0.0F);
            var4 = Math.max(var4, var7);
         }
      }

      return var4;
   }
}
