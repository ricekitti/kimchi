package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.module.Mod;
import com.snowy.util.BedWarsGame;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.inventory.ContainerChest;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumChatFormatting;

public final class Recovered_3w extends Mod {
   private static Recovered_3w instance;
   private static final String[] SHOP_TITLES = new String[]{
      S.d("qDU2yFCzd16ltFBJIG1qp4NJ", -1922318047),
      S.d("bdMWQEF+pgKawQkP7K2gmhZ7CoqTruVe8QEbd0WGlR8=", 1780125035),
      S.d("o5ZQXi+qmJB2rrvh", -1623773152),
      S.d("txT3l7RO0zJJ7g==", -1512153606),
      S.d("ucujmqGkGST96w==", 1955232173),
      S.d("5yBTnbQkfAeWFA==", 1894740917),
      S.d("iWxNI8rA26raVPfT", 1550965852),
      S.d("CiaeSvafkALWtA/GfVc=", -2081909486),
      S.d("IOqee57+eLWfXd+M+7Q=", -1180289636),
      S.d("+ervNQndaBBGaHbOPI7kwRbuG0MUyHAPUrgeHg==", -1803395535)
   };
   private static final String[] SLOTS = new String[]{
      S.d("3KFLmO8cOFqcAYOtiVEweQ==", -942168277),
      S.d("HaA=", -1248697960),
      S.d("nsU=", -1401038715),
      S.d("wnQ=", -1744659632),
      S.d("Gxk=", -303219011),
      S.d("REs=", 1371206844),
      S.d("5Qw=", -899932307),
      S.d("P4Q=", 291157164),
      S.d("d3o=", -538314854),
      S.d("Gy4=", -1923860874)
   };
   private final List<Recovered_3w.Entry> entries = new ArrayList<>();
   private final Property purchaseDelay;
   private long[] lastBuy;
   private boolean[] keyWas;
   private final Deque<int[]> queue = new ArrayDeque<>();
   private long nextClickAt;

   public Recovered_3w(Configuration var1) {
      super(
         var1,
         S.d("KIwYHYhosLVUChOMLp8NfxlP", 1657833622),
         S.d("kUxSDAisZJHoPfOA1Aw=", -1036164897),
         S.d("7o2TgRHhFDLC3e7OaJJY1OvUOLt3EvDS5OBXKvk3AuMJ21f4JvX13vbWqTdmWjVWlI5hBbgbNyZCeq5tS1LTw+86T48RS6HPWxtKimDj", -1288604711)
      );
      this.partOf(Recovered_2b.master(var1));
      instance = this;
      this.purchaseDelay = this.num(
         S.d("YKg2/2Q4zh1F1Nhz", 911095824),
         S.d("0Nb1B6DG0lAnQVqzzxeSEWPPnsIKaPmFIovzjg==", -162698539),
         100,
         50,
         400,
         S.d("amLyVA==", 1444499815),
         S.d("Qb+UJKdS6VIUZu8GEFfORnJSpMMRzbQpy4yfF6xN3+UfNwbLCJa7sVSQYWKWKVt08yntp16YgCD1j7Ume7cunwxIdpNZRA==", -861271648)
      );
      this.add(S.d("uB2/Zjj9aws=", -1829116704), false, block(Blocks.wool));
      this.add(S.d("3baC2s78v5NP47DK9BgBGDNfq3UYaA==", 1090393342), false, Items.stone_sword);
      this.add(S.d("bviAcECcBMV0nAQsncZQ4qlAQeE=", 723515231), false, Items.iron_sword);
      this.add(S.d("Zl79QZdo5BNd4q5ra/y7rAYgWJY5p7UNCxI=", 1308775020), false, Items.diamond_sword);
      this.add(S.d("UBjyzA06jYdb2tkmS1f+90Jv0p1o6clKEpkaLUhp", -488106439), false, Items.stick);
      this.add(S.d("bbOQlMvQDKFz5twmyG54U5c5LLeyay7r", -2094617089), false, Items.golden_apple);
      this.add(S.d("nLZCdermUkgjKF6segV2+Q==", 110544731), false, Items.fire_charge);
      this.add(S.d("Tm5tLVqo", -1084939870), false, block(Blocks.tnt));
      this.add(S.d("zwtziChcOQnjUuS7mIU4MP4/ftCk0w==", 2112281731), false, Items.ender_pearl);
      this.add(S.d("wf27WMbqefTK8A95", 2135383485), false, Items.arrow);
      this.add(
         S.d("NEYvzZnR5XI4q1N0ds8=", -86634644),
         false,
         Items.wooden_pickaxe,
         Items.stone_pickaxe,
         Items.iron_pickaxe,
         Items.golden_pickaxe,
         Items.diamond_pickaxe
      );
      this.add(S.d("+D56DTtc", -2080687788), false, Items.wooden_axe, Items.stone_axe, Items.iron_axe, Items.golden_axe, Items.diamond_axe);
      this.add(S.d("QprWC549GKR6li80", 498496984), false, Items.shears);
      this.add(S.d("YRjQpqXRYcxdUbpDKYlF3k42hNivKn9tecQWta64", 1441923091), false, Items.chainmail_boots);
      this.add(S.d("VuUUT5z8koBCQ9hBUEWx1ka7sFQ=", 2144061401), false, Items.iron_boots);
      this.add(S.d("xDnvbR8IaezxmIDJeMjFdHdlvchhzdFVxuE=", 1336925928), false, Items.diamond_boots);
      this.add(S.d("ly3WmzjSDC5+2uQHrdtsxzHc", -614993962), true, Items.iron_sword);
      this.add(S.d("iUKgLWyMQ2Y5DR9iyPlpjB727jY=", 219776026), true, Items.iron_chestplate);
      this.add(S.d("li+ATx8L1/cClLMYdfvXy8Pr/UDOXQ5Sj27ASQ==", 705575695), true, Items.iron_pickaxe);
      this.add(S.d("Y4JW7AjqW4XeDg==", 1230476795), true, Items.golden_pickaxe);
      this.add(S.d("hI+oZ80UqZ2zHE7Kp1onvkdiqzVUNi6Njvrs3+SR", -1950117195), true, Items.diamond_boots);
      this.lastBuy = new long[this.entries.size()];
      this.keyWas = new boolean[this.entries.size()];
   }

   private static Item block(Block var0) {
      return Item.getItemFromBlock(var0);
   }

   private void add(String var1, boolean var2, Item... var3) {
      Recovered_3w.Entry var4 = new Recovered_3w.Entry(var1, var2, var3);
      var4.key = this.key(
         var1,
         var1 + S.d("LYrzAQtA+IE=", -60720214),
         0,
         S.d("MfADAI3M/fg=", 157071573) + var1 + S.d("Y+eB19MM6oaJk/3uqHaZEi5kL/1FVNe0gfOqYDau2S890z+8P9RqdqHBPms2+WJY", 884811138)
      );
      var4.slot = this.mode(
         var1,
         var1 + S.d("WYZnM9RJzjWiNw==", 1295149467),
         S.d("zn4N/PWY/XbOsmieR6M0nQ==", -1957126367),
         SLOTS,
         S.d(
            "vAD1CKgxnSfDDOjMDBm14+kEpVnJO+xmtBC92qZ80Lem2KBUuIiQ3rrxTjzzEfMM6OShSNC6rnBhYVOsf3zL2ZjRScjprwfjTeZ7kgOZa0CExtEGUTSuAIUL2Q/wpAvYEJICpqmDQDkhtvVWYCpalvRkEunFUjv75wLObgIGzkx3kq+SMmxF2GV9TemvfPt7",
            -1432631101
         )
      );
      if (!var2) {
         var4.turbo = this.bool(
            var1,
            var1 + S.d("qy3sGbxkRZ/90T3o", -80262350),
            false,
            S.d(
               "tIaRw5PSQ0k0sIw3243ZREz3v18aEzXGU59fm0NdDur1oSx1ZK5MU67kCpOX375ogKdlIBD6943UvindfYDYhlpKDLHlUBVbo2hIiALeMm0FdEuznbLr6kXoJ8e8yno1r/fvKZ/N",
               -1392018386
            )
         );
      }

      this.entries.add(var4);
   }

   public static void onFrame(GuiContainer var0) {
      Recovered_3w var1 = instance;
      if (var1 != null) {
         Minecraft var2 = Minecraft.getMinecraft();
         boolean var3 = var1.on() && var2.thePlayer != null && var0.inventorySlots instanceof ContainerChest && BedWarsGame.running();
         IInventory var4 = var3 ? ((ContainerChest)var0.inventorySlots).getLowerChestInventory() : null;
         if (var3 && isShop(var4)) {
            ContainerChest var16 = (ContainerChest)var0.inventorySlots;
            boolean var6 = title(var4).contains(S.d("UfhM4BpgZbgKR/Zt6ENhHw==", 1274104162));
            int var7 = var4.getSizeInventory();
            long var8 = System.currentTimeMillis();

            for (int var10 = 0; var10 < var1.entries.size(); var10++) {
               Recovered_3w.Entry var11 = var1.entries.get(var10);
               boolean var12 = Mod.keyDown(var11.key.getInt(0));
               boolean var13 = var12 && !var1.keyWas[var10];
               var1.keyWas[var10] = var12;
               if (var11.upgrade == var6 && var12) {
                  boolean var14 = var11.turbo != null && var11.turbo.getBoolean();
                  if ((var14 || var13) && var8 - var1.lastBuy[var10] >= (var11.upgrade ? 300L : 90L)) {
                     int var15 = findSlot(var4, var7, var11);
                     if (var15 >= 0) {
                        var1.lastBuy[var10] = var8;
                        var1.queue.offer(new int[]{var15, quickslot(var11.slot.getString())});
                     }
                  }
               }
            }

            if (var8 >= var1.nextClickAt && !var1.queue.isEmpty()) {
               int[] var17 = var1.queue.poll();
               if (var17[1] < 0) {
                  var2.playerController.windowClick(var16.windowId, var17[0], 2, 3, var2.thePlayer);
               } else {
                  var2.playerController.windowClick(var16.windowId, var17[0], var17[1], 2, var2.thePlayer);
               }

               var1.nextClickAt = var8 + var1.purchaseDelay.getInt(100);
            }
         } else {
            for (int var5 = 0; var5 < var1.entries.size(); var5++) {
               var1.keyWas[var5] = Mod.keyDown(var1.entries.get(var5).key.getInt(0));
            }

            var1.queue.clear();
         }
      }
   }

   private static int findSlot(IInventory var0, int var1, Recovered_3w.Entry var2) {
      for (int var3 = 0; var3 < var1; var3++) {
         ItemStack var4 = var0.getStackInSlot(var3);
         if (var4 != null && var2.icons.contains(var4.getItem())) {
            return var3;
         }
      }

      return -1;
   }

   private static int quickslot(String var0) {
      if (var0 != null && !S.d("V0afNfD3XDFuMjpJcmbdYg==", 1748865012).equals(var0)) {
         try {
            return Integer.parseInt(var0) - 1;
         } catch (NumberFormatException var2) {
            return -1;
         }
      } else {
         return -1;
      }
   }

   private static boolean isShop(IInventory var0) {
      if (var0 == null) {
         return false;
      }

      String var1 = title(var0);

      for (String var5 : SHOP_TITLES) {
         if (var1.contains(var5)) {
            return true;
         }
      }

      return false;
   }

   private static String title(IInventory var0) {
      return EnumChatFormatting.getTextWithoutFormattingCodes(var0.getDisplayName().getUnformattedText()).toLowerCase(Locale.ROOT);
   }

   private static final class Entry {
      final String name;
      final boolean upgrade;
      final Set<Item> icons;
      Property key;
      Property slot;
      Property turbo;

      Entry(String var1, boolean var2, Item... var3) {
         this.name = var1;
         this.upgrade = var2;
         this.icons = new HashSet<>(Arrays.asList(var3));
      }
   }
}
