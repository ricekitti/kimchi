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

public final class Recovered_10 {
   public static final String CAT = S.d("aQQ/TlamPjpOI6+yaLal1iuT", -1882082282);
   private static Recovered_10 instance;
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
   private Recovered_10.Transfer transfer;
   private ContainerChest chest;
   private long nextClickAt;

   public Recovered_10(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("7FEsXaUj3owMOW6zmGVF7/dZ", 1756361856),
         S.d("0hq0Hi6DYeS54AaecHg=", 1166530600),
         false,
         S.d(
            "wMomSghOXjtinzKSOTa0m6x09V2m6b5wxuBa/9PpKrTKTXsZjDi+IkMBBB+oN8G7b0jJ+xQ/mgxdaC4lfrzCgoHUKDU/mufzkkQtUWalbALgiXxF6R/WsZTvWTApATbXeGwHCHztnZqdMcLmKFkKyw==",
            1197283137
         )
      );
      this.speed = var1.get(
         S.d("pzXxY7YCFNoo1TSdZVx6ZmvX", -1182969531),
         S.d("hkBufC90b+uVlQ==", -1422694642),
         100,
         S.d("fpGq80x5tuPkWqPY8MTMQw8A7XZqSts4lHBd0071JUuzLLY9UHsNym7Zl/Yw40ZtFtA=", -139926987),
         0,
         500
      );
      this.closeWhenDone = var1.get(
         S.d("yMGl/DyoOs1oalEdxAH9htd/", -459882058),
         S.d("q3moZN41FCSTTcgCX0zPDcbuAV8ZlV1YNdYuhfxq", 585587533),
         false,
         S.d("ngd+IhptfgDvOwLXwV0+zPlbfSRyjiCUtXhT2hnOh7t+2g/ZdVVX9kvZU8ZDt7rfhFt1PUeX", 1871762877)
      );
      this.scrollWheel = var1.get(
         S.d("Z/HwUyrM8puZMJ3NzJ2usWaX", -183660435),
         S.d("P7qm2ERQbX781E+NANWwhfwb1hf81X+i", -719022558),
         true,
         S.d("5TrS/CaQnE5wxnRsBzD8lqkYBS/QX6Thpt4B3aYBpm/KHvZ9HkbvqPGvcy3MiCclj5iIEteHF7lICL9bg18ygLm8UJwWjm4ojr95WVT/", 1478921059)
      );
      this.depositKey = var1.get(
         S.d("Hsu3kCWaH08T/vd0oKfIDWvf", 1079659066),
         S.d("bNTm30CxhwEprcgik20l6KSZztu/2g==", 1917469866),
         0,
         S.d("sxYhwLDRQNbci9r6X9/Ph+XwkBoGVlD4v4+RsHx1IMZrcJRtIKPnKpT1BuHk/72ypi4WBw==", -285423751)
      );
      this.stealKey = var1.get(
         S.d("FS30gEQ28jY2V5DViLLZIMkb", -1667043153),
         S.d("9ChMw1OBRpGHaVKvMbMW67g3", 1669581857),
         0,
         S.d("Wwe512i3uaB0Xp5mKF5SJkJwuq/xg58vAi2UCtYJ+i0YodSBFxl7X3IkmOmEKtc/R9v3IkdW", 112869371)
      );
      this.blocks = var1.get(
         S.d("wdX2PwCCjYpzMCT4CiqHnDtq", -1834345178), S.d("w+XuRYNBJ67Ub5NT", -1104782613), true, S.d("X5CmWd25TCRQCggg+M0U+MOBoaEL/FEw2xQ=", 2012661461)
      );
      this.fireballs = var1.get(
         S.d("i7grzq8JZdFZC/0ems8GO6UH", -382831125),
         S.d("wva2h4ewEQ1yPtSh9fg0aHCC", 1312489210),
         true,
         S.d("yhUcNNrq2yCVvvYikvMEBwXunhyY6jsytbH6NRGcWM8=", -699291322)
      );
      this.swords = var1.get(
         S.d("CRH1S6ZwhYQ3hR+yNHi1mbqE", -1416267628),
         S.d("a3AiUwkm3G1R9oUj", -1012936696),
         true,
         S.d("g9Ml70uOndK47DCQECV2wMUbzbPBKbiyUuKbjubRBT5Xk2eektqxNwm1G0EJcinnY9NFtUsu5aNC9QgYPypegccr6Ow=", -561984415)
      );
      this.emeralds = var1.get(
         S.d("tLFK7Cma/C3raTWUBmOf850d", 920494987),
         S.d("q+cxW8GkDbQh/UhQzS8oRA==", -81936699),
         true,
         S.d("PZUqPM1h0kPqbk9TehsqlD69dRsCn5BZOHmyce8p", -540826205)
      );
      this.diamonds = var1.get(
         S.d("oKiZv0LEqk0DcG+BXFWQW6qy", -292490538),
         S.d("enCQCp5znzAe4pkfYVOz6A==", 950911362),
         true,
         S.d("+sLZAC0pBn2kYdE9VUu6JPykweNtEBr+AVl2hl+l", -998517868)
      );
      this.iron = var1.get(
         S.d("qFrPOsxn6m8xvSllPbw50OGu", -418812973), S.d("Rk0hDdQkVWk=", 2124183448), true, S.d("SSbQVCdpcL1nrR6Tf2yoEP39TE06KA==", -1254259562)
      );
      this.gold = var1.get(
         S.d("Eg1aOCXF8hEbyJXWV4EQj8nW", -1810706240), S.d("kyA16GGmB24=", -478879296), true, S.d("v4horo5oDiDqT4VpyC5jPfB4HCHsJw==", 189393053)
      );
      this.other = var1.get(
         S.d("zKZg6rNoNoid+AjXmogbnzUL", 1331120055),
         S.d("4zt0GMvGAttiZQ==", -1215689805),
         true,
         S.d("nKBOgbcqBtoE+Ik+fO8I19o0Ofk2LU8N8U5mw2JGOy++peFhmVGyJrRjlyo=", 2084060445)
      );
      this.depositAllKey = var1.get(
         S.d("Xcx3jiMJfeOkw6x8D6ZUrV1m", 1627973831),
         S.d("jb5E8VriNosK6dFyGeGNNnPR8Y8RhH37x0p/CQCx", -712136318),
         0,
         S.d("ywyJwfjsrCpdH83fRhgAYFU67f1qwtCfUmdE2yTI4jG7tZPAVD8uISoyhHHHnUeCi/Gahbtvr+T6D2Vr6VLrmzKC5XsU3h+V9bjxeg==", 1376493266)
      );
      this.allWithShift = var1.get(
         S.d("bG+SIY5VyaqRaJRszU/NWMoT", 891689718),
         S.d("P+NAHVX82ULdR9goZQbG4I1Bm4uwUDP+hQjXdQ==", -359281835),
         true,
         S.d("R1F8XwNFicjIbbQg3nJgNPnNBex8d9KOQw7ANw1fRCF1Y4268F7R1ZwKCQE5bvW2amBdM3WBJOrRHAwwu7+oFHj4jJ8HOdJDlwZhjozMwdi1w/4/ZVo=", -723585890)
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
      Recovered_10 var1 = instance;
      if (var1 != null && var1.enabled.getBoolean() && var1.scrollWheel.getBoolean() && var0 != 0) {
         var1.begin(var0 > 0 ? Recovered_10.Transfer.DEPOSIT : Recovered_10.Transfer.STEAL);
      }
   }

   public static void onKey(int var0) {
      Recovered_10 var1 = instance;
      if (var1 != null && var1.enabled.getBoolean() && var0 != 0) {
         if (var0 == var1.depositAllKey.getInt()) {
            var1.begin(Recovered_10.Transfer.DEPOSIT_ALL);
         } else if (var0 == var1.depositKey.getInt()) {
            var1.begin(Recovered_10.Transfer.DEPOSIT);
         } else if (var0 == var1.stealKey.getInt()) {
            var1.begin(Recovered_10.Transfer.STEAL);
         }
      }
   }

   private void begin(Recovered_10.Transfer var1) {
      if (lootChestOpen()) {
         if (this.allWithShift.getBoolean() && GuiScreen.isShiftKeyDown()) {
            var1 = var1 == Recovered_10.Transfer.DEPOSIT
               ? Recovered_10.Transfer.DEPOSIT_ALL
               : (var1 == Recovered_10.Transfer.STEAL ? Recovered_10.Transfer.STEAL_ALL : var1);
         }

         Minecraft var2 = Minecraft.getMinecraft();
         this.transfer = var1;
         this.chest = (ContainerChest)var2.thePlayer.openContainer;
         this.nextClickAt = 0L;
      }
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.thePlayer && this.transfer != null) {
         if (this.enabled.getBoolean() && lootChestOpen() && var2.thePlayer.openContainer == this.chest) {
            long var3 = System.currentTimeMillis();
            if (var3 >= this.nextClickAt) {
               int var5 = this.slotToMove(this.chest, this.transfer);
               if (var5 >= 0) {
                  var2.playerController.windowClick(this.chest.windowId, var5, 0, 1, var2.thePlayer);
                  this.nextClickAt = var3 + Math.max(0, this.speed.getInt(100));
               } else {
                  boolean var6 = this.closeWhenDone.getBoolean() && this.done(this.chest, this.transfer);
                  this.reset();
                  if (var6) {
                     var2.thePlayer.closeScreen();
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

   private boolean done(ContainerChest var1, Recovered_10.Transfer var2) {
      int var3 = var1.getLowerChestInventory().getSizeInventory();
      int var4 = steals(var2) ? 0 : var3;
      int var5 = steals(var2) ? var3 : var1.inventorySlots.size();

      for (int var6 = var4; var6 < var5; var6++) {
         Slot var7 = var1.getSlot(var6);
         if (var7 != null && var7.getHasStack() && this.chosen(var7.getStack(), var2)) {
            return false;
         }
      }

      return true;
   }

   private int slotToMove(final ContainerChest var1, Recovered_10.Transfer var2) {
      IInventory var3 = var1.getLowerChestInventory();
      int var4 = var3.getSizeInventory();
      int var5 = steals(var2) ? 0 : var4;
      int var6 = steals(var2) ? var4 : var1.inventorySlots.size();
      ArrayList var7 = new ArrayList();

      for (int var8 = var5; var8 < var6; var8++) {
         Slot var9 = var1.getSlot(var8);
         if (var9 != null && var9.getHasStack()) {
            ItemStack var10 = var9.getStack();
            if (this.chosen(var10, var2) && (!steals(var2) || fitsInInventory(var10)) && (steals(var2) || fitsIn(var3, var10))) {
               var7.add(var8);
            }
         }
      }

      Collections.sort(var7, new Comparator<Integer>() {
         public int compare(Integer var1x, Integer var2x) {
            int var3x = Recovered_10.priority(var1.getSlot(var1x).getStack());
            int var4x = Recovered_10.priority(var1.getSlot(var2x).getStack());
            return var3x != var4x ? Integer.compare(var3x, var4x) : Integer.compare(var1x, var2x);
         }
      });
      return var7.isEmpty() ? -1 : (Integer)var7.get(0);
   }

   private static boolean steals(Recovered_10.Transfer var0) {
      return var0 == Recovered_10.Transfer.STEAL || var0 == Recovered_10.Transfer.STEAL_ALL;
   }

   private boolean chosen(ItemStack var1, Recovered_10.Transfer var2) {
      if (var1 == null || kept(var1)) {
         return false;
      }

      if (var2 != Recovered_10.Transfer.DEPOSIT_ALL && var2 != Recovered_10.Transfer.STEAL_ALL) {
         Item var3 = var1.getItem();
         if (var3 == Items.emerald) {
            return this.emeralds.getBoolean();
         } else if (var3 == Items.diamond) {
            return this.diamonds.getBoolean();
         } else if (var3 == Items.gold_ingot) {
            return this.gold.getBoolean();
         } else if (var3 == Items.iron_ingot) {
            return this.iron.getBoolean();
         } else if (var3 == Items.fire_charge) {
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
      Item var1 = var0.getItem();
      return var1 == Items.wooden_sword || var1 == Items.compass || var1 instanceof ItemShears || var1 instanceof ItemPickaxe || var1 instanceof ItemAxe;
   }

   private static int priority(ItemStack var0) {
      if (var0 == null) {
         return 6;
      } else {
         Item var1 = var0.getItem();
         if (var1 == Items.emerald) {
            return 0;
         } else if (var1 == Items.diamond) {
            return 1;
         } else if (var1 == Items.gold_ingot) {
            return 3;
         } else if (var1 == Items.iron_ingot) {
            return 4;
         } else {
            return var1 instanceof ItemBlock ? 5 : 2;
         }
      }
   }

   private static boolean fitsInInventory(ItemStack var0) {
      Minecraft var1 = Minecraft.getMinecraft();
      if (var1.thePlayer.inventory.getFirstEmptyStack() != -1) {
         return true;
      }

      for (ItemStack var5 : var1.thePlayer.inventory.mainInventory) {
         if (sameKind(var5, var0) && var5.stackSize < var5.getMaxStackSize()) {
            return true;
         }
      }

      return false;
   }

   private static boolean fitsIn(IInventory var0, ItemStack var1) {
      for (int var2 = 0; var2 < var0.getSizeInventory(); var2++) {
         ItemStack var3 = var0.getStackInSlot(var2);
         if (var3 == null || sameKind(var3, var1) && var3.stackSize < var3.getMaxStackSize()) {
            return true;
         }
      }

      return false;
   }

   private static boolean sameKind(ItemStack var0, ItemStack var1) {
      return var0 != null && var1 != null && var0.getItem() == var1.getItem()
         ? (!var0.getHasSubtypes() || var0.getMetadata() == var1.getMetadata()) && ItemStack.areItemStackTagsEqual(var0, var1)
         : false;
   }

   private static boolean lootChestOpen() {
      Minecraft var0 = Minecraft.getMinecraft();
      if (var0.thePlayer != null
         && var0.theWorld != null
         && Recovered_9.ownBedAlive() != null
         && var0.currentScreen instanceof GuiChest
         && var0.thePlayer.openContainer instanceof ContainerChest) {
         IInventory var1 = ((ContainerChest)var0.thePlayer.openContainer).getLowerChestInventory();
         if (var1 != null && var1.hasCustomName()) {
            String var2 = var1.getDisplayName() == null ? "" : var1.getDisplayName().getUnformattedText();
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
