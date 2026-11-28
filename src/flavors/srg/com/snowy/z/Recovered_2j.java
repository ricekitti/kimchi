package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.init.Items;
import net.minecraft.inventory.ContainerChest;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemShears;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;

public final class Recovered_2j {
   public static final String CAT = S.d("KwRIw7yDjXjiOfMWN8FZy4oK", 770484853);
   private static Recovered_2j instance;
   private final Property enabled;
   private final Property speed;
   private final Property closeWhenDone;
   private final Property scrollWheel;
   private final Property depositKey;
   private final Property stealKey;
   private final Property blocks;
   private final Property fireballs;
   private final Property swords;
   private final Property emeralds;
   private final Property diamonds;
   private final Property iron;
   private final Property gold;
   private final Property other;
   private final Property depositAllKey;
   private final Property allWithShift;
   private Recovered_2j.Transfer transfer;
   private ContainerChest chest;
   private long nextClickAt;

   public Recovered_2j(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("w1adPpNmSrzGsglwkWnskBen", -276158555),
         S.d("ilhFrIXX9iVWjVcO9uk=", 1295323492),
         false,
         S.d(
            "HQmgzv45x1bI7f3IMTBXc9S4ewO3Z4rFIAZ+wtckJRPXSz2ufpSgHzdACUd1KeWqmeTIuwDSbix1bvV0kzQL4NQHWsgRkR9O4YdQNjRV21AnDf7clzh/zK5+Uh27osPuDCd+UMUV8Rfqb9amQb4L5w==",
            -1216902602
         )
      );
      this.speed = var1.get(
         S.d("++ncuCrTuFJbpVGD5jwrT3xT", 1150030027),
         S.d("L/lkqmmuwWfqFg==", -2130848165),
         100,
         S.d("b+jQMrXFnXEiTx3n5Z0NkxghpRcUXdjfnMipimsC3mMt+g+Z9wnsxHN3mvxEQggic88=", 1347603253),
         0,
         500
      );
      this.closeWhenDone = var1.get(
         S.d("XhmwXpqogWktqXb2AVSKGgQS", 597208099),
         S.d("t4CrjVZqgLJrtIQayiF64Sb/YeIy3f83uhIsrOQX", 855682413),
         false,
         S.d("8Tge59hYufDjssT6HdG7nosZ2TNdx/HZ7EgengLY7nUVlwx0pcqGP6natjd4mgrHgfvKg2sS", 1330243236)
      );
      this.scrollWheel = var1.get(
         S.d("kxmZm/utQ9x06kpXyq0NBqUr", -145213256),
         S.d("VzA7mokzk6DkIpdvlNucvbhsbZk93Nju", -713588202),
         true,
         S.d("LNtUTktFj+mLegkZlct3yY3mz++FNIpvKpV+9j2K6TzRzh8ou/FCFk2Rwkza+gqAmubtdj/mk5DZcX3qWwqvkA73cYXoX5l2o72AHafp", -2115662300)
      );
      this.depositKey = var1.get(
         S.d("pPVBjBVxNAR1b0HAVae6mQtn", -1527266481),
         S.d("e6b2WtumNU7R8SgL4XLB1FKW5ASAdw==", -764230841),
         0,
         S.d("QUJrRaIi3S29IC+03cbtJoxgkZmDKL4t/YrRb7TXQZkXDcIL1w8pWMQ4MJTeYb1zywqoJw==", 1065645819)
      );
      this.stealKey = var1.get(
         S.d("YPFS6sO9/Qk41qIOJ1lx4M7E", 1720315141),
         S.d("31USgvTYH5MdsfXkvTJPk9FG", 692321296),
         0,
         S.d("1thDHhgHXIWxx7gYg5P5eFhE/jTvWpGfohO9KVdpuhkEdwYoELDFmglyaYqk40fezSBL+ts+", -300711591)
      );
      this.blocks = var1.get(
         S.d("KI+lZFyub6mHEZ0AEzsx58IA", -535622587), S.d("iRk/e8a+ENon6rEA", 2052726585), true, S.d("aHsNjr593TriurJsQoS9kjbJZciiqWiPIsQ=", -836196714)
      );
      this.fireballs = var1.get(
         S.d("IPSjQEgb9OZdfdzs2QlKFU0O", 1459782660),
         S.d("hv9lQlP+J/G0YfDXyY6+pyPZ", -1025084638),
         true,
         S.d("sQUsbHB7ubXwu1t20OXL5ia/kQmpetq8lleIOrvMi14=", -1991145436)
      );
      this.swords = var1.get(
         S.d("ts8YtTmaz544620KJmFCN8bV", 1954823389),
         S.d("dsrz04hJj0s+Q0Xe", -1206191933),
         true,
         S.d("ZPxw/EHBZSqyXHWvgTiKn6xC/OaVVb/G8k7+IVfuyiUm/1zDtNfc4ESCpLNOejjn5fIgLDYrKr0aJgFt7CdGcAkgpJU=", -917371664)
      );
      this.emeralds = var1.get(
         S.d("Y+m4IvCK/TFOLQyor+nw89Nv", 385227465),
         S.d("4pZqHqKVGuiGKoZ/58Ww1w==", -2120250176),
         true,
         S.d("DLQSLc1m9vPR0L6yJKhfHZ/E+72KxDnIWLWHNcof", -1912528007)
      );
      this.diamonds = var1.get(
         S.d("VYQgoY9rq/WEeD/r3eyusswS", 553930478),
         S.d("19yqFF7hfZgdxiB+ftRW1A==", 1094716780),
         true,
         S.d("Vult2dzKfihNM4Pn/Eme1nzlgv1r3aQ0x6PhGDvJ", 2053803217)
      );
      this.iron = var1.get(
         S.d("B+8QZrYp5Lj3gNyw34glz/GL", -223382347), S.d("EfE1yyQ3YhI=", 801809718), true, S.d("e+OBt04GaKXai/el5pRxZg9MvFn5DA==", -371809416)
      );
      this.gold = var1.get(
         S.d("gWx8SnwMYpJmqmszp1o0xzwq", 99691117), S.d("Q+gEsh41gog=", -322420681), true, S.d("n2u4mpSaAslK3jNcQ7OMHsL59FeqCA==", 2097574122)
      );
      this.other = var1.get(
         S.d("ABqA8yE9ZNXVrAhQLdQIl60g", -1321913949),
         S.d("s3xdtc07iupDNg==", 654730506),
         true,
         S.d("teBVi7oof9Uem/8LWdT+NiLuiWCCrOH76jnAtvDY43NStXax29D4CDWCvlk=", -1049765965)
      );
      this.depositAllKey = var1.get(
         S.d("EECVhk9pHJ3wxwP805ykao8C", 1466740141),
         S.d("APtcABtkf42XFpQ5mliGrOSEFnYcA7UaHOS+oCTb", -757481393),
         0,
         S.d("CSDLfeEd7q6wqacZlL6/DZOxioeLyi4eVKWExd9bRQ25SgGae12hnwAQiFsRrVo9wHWgpwyF1EDviknEZ2dVbz5EllgqiDBYcuaKvw==", 1312115410)
      );
      this.allWithShift = var1.get(
         S.d("LBI9gE3n7EwR3xXwy+uQIy5s", 1262161364),
         S.d("6kMSDAFuastJ0IpukcW82g6Cmynu/5wWYM7R3A==", 1648052821),
         true,
         S.d("Ei/AJViLBsCc4GCRoZ+0yQqYUZTtTV3aZndJjXpDHYqNpgvRArj7OnLojwHR0MIFr+mgqkHcvzntt/p/12JtlTQ6+LgoIytgq9Wo3KQkU0D4LIIYHis=", 2010181683)
      );
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property speedProp() {
      return this.speed;
   }

   public Property closeWhenDoneProp() {
      return this.closeWhenDone;
   }

   public Property scrollWheelProp() {
      return this.scrollWheel;
   }

   public Property depositKeyProp() {
      return this.depositKey;
   }

   public Property stealKeyProp() {
      return this.stealKey;
   }

   public Property depositAllKeyProp() {
      return this.depositAllKey;
   }

   public Property allWithShiftProp() {
      return this.allWithShift;
   }

   public Property blocksProp() {
      return this.blocks;
   }

   public Property fireballsProp() {
      return this.fireballs;
   }

   public Property swordsProp() {
      return this.swords;
   }

   public Property emeraldsProp() {
      return this.emeralds;
   }

   public Property diamondsProp() {
      return this.diamonds;
   }

   public Property ironProp() {
      return this.iron;
   }

   public Property goldProp() {
      return this.gold;
   }

   public Property otherProp() {
      return this.other;
   }

   public static void onScroll(int var0) {
      Recovered_2j var1 = instance;
      if (var1 != null && var1.enabled.getBoolean() && var1.scrollWheel.getBoolean() && var0 != 0) {
         var1.begin(var0 > 0 ? Recovered_2j.Transfer.DEPOSIT : Recovered_2j.Transfer.STEAL);
      }
   }

   public static void onKey(int var0) {
      Recovered_2j var1 = instance;
      if (var1 != null && var1.enabled.getBoolean() && var0 != 0) {
         if (var0 == var1.depositAllKey.getInt()) {
            var1.begin(Recovered_2j.Transfer.DEPOSIT_ALL);
         } else if (var0 == var1.depositKey.getInt()) {
            var1.begin(Recovered_2j.Transfer.DEPOSIT);
         } else if (var0 == var1.stealKey.getInt()) {
            var1.begin(Recovered_2j.Transfer.STEAL);
         }
      }
   }

   private void begin(Recovered_2j.Transfer var1) {
      if (lootChestOpen()) {
         if (this.allWithShift.getBoolean() && GuiScreen.func_146272_n()) {
            var1 = var1 == Recovered_2j.Transfer.DEPOSIT
               ? Recovered_2j.Transfer.DEPOSIT_ALL
               : (var1 == Recovered_2j.Transfer.STEAL ? Recovered_2j.Transfer.STEAL_ALL : var1);
         }

         Minecraft var2 = Minecraft.func_71410_x();
         this.transfer = var1;
         this.chest = (ContainerChest)var2.field_71439_g.field_71070_bA;
         this.nextClickAt = 0L;
      }
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.field_71439_g && this.transfer != null) {
         if (this.enabled.getBoolean() && lootChestOpen() && var2.field_71439_g.field_71070_bA == this.chest) {
            long var3 = System.currentTimeMillis();
            if (var3 >= this.nextClickAt) {
               int var5 = this.slotToMove(this.chest, this.transfer);
               if (var5 >= 0) {
                  var2.field_71442_b.func_78753_a(this.chest.field_75152_c, var5, 0, 1, var2.field_71439_g);
                  this.nextClickAt = var3 + Math.max(0, this.speed.getInt(100));
               } else {
                  boolean var6 = this.closeWhenDone.getBoolean() && this.done(this.chest, this.transfer);
                  this.reset();
                  if (var6) {
                     var2.field_71439_g.func_71053_j();
                  }
               }
            }
         } else {
            this.reset();
         }
      }
   }

   private void reset() {
      this.transfer = null;
      this.chest = null;
      this.nextClickAt = 0L;
   }

   private boolean done(ContainerChest var1, Recovered_2j.Transfer var2) {
      int var3 = var1.func_85151_d().func_70302_i_();
      int var4 = steals(var2) ? 0 : var3;
      int var5 = steals(var2) ? var3 : var1.field_75151_b.size();

      for (int var6 = var4; var6 < var5; var6++) {
         Slot var7 = var1.func_75139_a(var6);
         if (var7 != null && var7.func_75216_d() && this.chosen(var7.func_75211_c(), var2)) {
            return false;
         }
      }

      return true;
   }

   private int slotToMove(final ContainerChest var1, Recovered_2j.Transfer var2) {
      IInventory var3 = var1.func_85151_d();
      int var4 = var3.func_70302_i_();
      int var5 = steals(var2) ? 0 : var4;
      int var6 = steals(var2) ? var4 : var1.field_75151_b.size();
      ArrayList var7 = new ArrayList();

      for (int var8 = var5; var8 < var6; var8++) {
         Slot var9 = var1.func_75139_a(var8);
         if (var9 != null && var9.func_75216_d()) {
            ItemStack var10 = var9.func_75211_c();
            if (this.chosen(var10, var2) && (!steals(var2) || fitsInInventory(var10)) && (steals(var2) || fitsIn(var3, var10))) {
               var7.add(var8);
            }
         }
      }

      Collections.sort(var7, new Comparator<Integer>() {
         public int compare(Integer var1x, Integer var2x) {
            int var3x = Recovered_2j.priority(var1.func_75139_a(var1x).func_75211_c());
            int var4x = Recovered_2j.priority(var1.func_75139_a(var2x).func_75211_c());
            return var3x != var4x ? Integer.compare(var3x, var4x) : Integer.compare(var1x, var2x);
         }
      });
      return var7.isEmpty() ? -1 : (Integer)var7.get(0);
   }

   private static boolean steals(Recovered_2j.Transfer var0) {
      return var0 == Recovered_2j.Transfer.STEAL || var0 == Recovered_2j.Transfer.STEAL_ALL;
   }

   private boolean chosen(ItemStack var1, Recovered_2j.Transfer var2) {
      if (var1 == null || kept(var1)) {
         return false;
      }

      if (var2 != Recovered_2j.Transfer.DEPOSIT_ALL && var2 != Recovered_2j.Transfer.STEAL_ALL) {
         Item var3 = var1.func_77973_b();
         if (var3 == Items.field_151166_bC) {
            return this.emeralds.getBoolean();
         } else if (var3 == Items.field_151045_i) {
            return this.diamonds.getBoolean();
         } else if (var3 == Items.field_151043_k) {
            return this.gold.getBoolean();
         } else if (var3 == Items.field_151042_j) {
            return this.iron.getBoolean();
         } else if (var3 == Items.field_151059_bz) {
            return this.fireballs.getBoolean();
         } else if (var3 instanceof ItemSword) {
            return this.swords.getBoolean();
         } else {
            return var3 instanceof ItemBlock ? this.blocks.getBoolean() : this.other.getBoolean();
         }
      } else {
         return true;
      }
   }

   private static boolean kept(ItemStack var0) {
      Item var1 = var0.func_77973_b();
      return var1 == Items.field_151041_m
         || var1 == Items.field_151111_aL
         || var1 instanceof ItemShears
         || var1 instanceof ItemPickaxe
         || var1 instanceof ItemAxe;
   }

   private static int priority(ItemStack var0) {
      if (var0 == null) {
         return 6;
      } else {
         Item var1 = var0.func_77973_b();
         if (var1 == Items.field_151166_bC) {
            return 0;
         } else if (var1 == Items.field_151045_i) {
            return 1;
         } else if (var1 == Items.field_151043_k) {
            return 3;
         } else if (var1 == Items.field_151042_j) {
            return 4;
         } else {
            return var1 instanceof ItemBlock ? 5 : 2;
         }
      }
   }

   private static boolean fitsInInventory(ItemStack var0) {
      Minecraft var1 = Minecraft.func_71410_x();
      if (var1.field_71439_g.field_71071_by.func_70447_i() != -1) {
         return true;
      }

      for (ItemStack var5 : var1.field_71439_g.field_71071_by.field_70462_a) {
         if (sameKind(var5, var0) && var5.field_77994_a < var5.func_77976_d()) {
            return true;
         }
      }

      return false;
   }

   private static boolean fitsIn(IInventory var0, ItemStack var1) {
      for (int var2 = 0; var2 < var0.func_70302_i_(); var2++) {
         ItemStack var3 = var0.func_70301_a(var2);
         if (var3 == null || sameKind(var3, var1) && var3.field_77994_a < var3.func_77976_d()) {
            return true;
         }
      }

      return false;
   }

   private static boolean sameKind(ItemStack var0, ItemStack var1) {
      return var0 != null && var1 != null && var0.func_77973_b() == var1.func_77973_b()
         ? (!var0.func_77981_g() || var0.func_77960_j() == var1.func_77960_j()) && ItemStack.func_77970_a(var0, var1)
         : false;
   }

   private static boolean lootChestOpen() {
      Minecraft var0 = Minecraft.func_71410_x();
      if (var0.field_71439_g != null
         && var0.field_71441_e != null
         && Recovered_8.ownBedAlive() != null
         && var0.field_71462_r instanceof GuiChest
         && var0.field_71439_g.field_71070_bA instanceof ContainerChest) {
         IInventory var1 = ((ContainerChest)var0.field_71439_g.field_71070_bA).func_85151_d();
         if (var1 != null && var1.func_145818_k_()) {
            String var2 = var1.func_145748_c_() == null ? "" : var1.func_145748_c_().func_150260_c();
            return var2 == null || var2.trim().isEmpty();
         } else {
            return true;
         }
      } else {
         return false;
      }
   }

   private enum Transfer {
      DEPOSIT,
      STEAL,
      DEPOSIT_ALL,
      STEAL_ALL;
   }
}
