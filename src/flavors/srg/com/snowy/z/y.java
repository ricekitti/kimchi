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

public final class y extends Mod {
   private static y instance;
   private static final String[] SHOP_TITLES = new String[]{
      S.d("oMH+DYoDdAQfZyENZ/A2Xh7f", -217148954),
      S.d("W5cjPcSFZBTKiTTWJ2Y34rWae5j3FCBrdQDNQ7NiSpI=", 835259937),
      S.d("80/7RKU569W/XbCa", -1213615224),
      S.d("UdbQh37j76PkRQ==", 515097348),
      S.d("J7k8iFPUbF1nig==", 644685888),
      S.d("EEHT52kMeWrJ3g==", 450167324),
      S.d("e8ryON5etucRYNm8", -547502181),
      S.d("1dDvFfjJWdVMOxVaMqI=", -1438446942),
      S.d("HJ4uw3SS+kVE7ASjeSo=", 1269285712),
      S.d("uCoexeDcZ8Z2NphVB2xKzTEXkXZdqAvKmfXFkg==", -1066945077)
   };
   private static final String[] SLOTS = new String[]{
      S.d("8wVB/JekCN/jH/vO+OLGlg==", -1614100627),
      S.d("um0=", -1677038849),
      S.d("/fk=", -1288592277),
      S.d("nUo=", 1010515360),
      S.d("FJs=", -1110995165),
      S.d("1tk=", 1410874951),
      S.d("MJM=", 431884473),
      S.d("4K8=", 368300638),
      S.d("YOU=", 1474588924),
      S.d("Db8=", 744943738)
   };
   private final List<y.Entry> entries = new ArrayList<>();
   private final Property purchaseDelay;
   private long[] lastBuy;
   private boolean[] keyWas;
   private final Deque<int[]> queue = new ArrayDeque<>();
   private long nextClickAt;

   public y(Configuration var1) {
      super(
         var1,
         S.d("BzMNXLfc86pafsIpHF8JkG7r", 1198408586),
         S.d("zBGmBZGlHy3naZW/giM=", -1618534708),
         S.d("SE8SjR8kZ1yfji6hQ57GWZDlRYVDuaaLIgKRegLSSvyrJFaR/HmzbY/US2jX3066RclcKsI7bUVEg+9akRHKc6eCIoUq0t1ay+6Cx4/1", 544068996)
      );
      this.partOf(Recovered_1i.master(var1));
      instance = this;
      this.purchaseDelay = this.num(
         S.d("JyvhuzxQp72zROds", 1989723942),
         S.d("szB3uT/LOHTX6cCqPXCYHZhFZY+bTRcQDYY/8Q==", 595065307),
         100,
         50,
         400,
         S.d("lII+Og==", 1727732466),
         S.d("Y6pXG7LiqWNtWm3/vWwcpCSe1vLnYmOv6g9+cdawxSjUlDyBMsy1y5DoCuqCNOkzmKM/4JaiqRXSxfAbISEDp4ehhm95gg==", 1057880380)
      );
      this.add(S.d("g7v2F2poP3A=", -228120645), false, block(Blocks.field_150325_L));
      this.add(S.d("FvS13OY4pgnDxjsUiOk3PqoZoi5RaQ==", 879715830), false, Items.field_151052_q);
      this.add(S.d("73NnMd9fSNx5SVR4IxJDFqMNxzM=", -1130482548), false, Items.field_151040_l);
      this.add(S.d("3Apjt7wVz6pQmQugf5dVHbJayPbJh98Ykyk=", 116503271), false, Items.field_151048_u);
      this.add(S.d("5OY4gYApmCFvipRVGdIFffl7ixs56oLmnAV1TAHh", 850094435), false, Items.field_151055_y);
      this.add(S.d("CQ9kZCaRU2/6JIV3O5duT5llCNy4XFz1", -89218644), false, Items.field_151153_ao);
      this.add(S.d("xd6sg8cCIWkueaHoHwDFcQ==", 369643509), false, Items.field_151059_bz);
      this.add(S.d("pO5cxCb9", -1952894674), false, block(Blocks.field_150335_W));
      this.add(S.d("q4TBzHyzesLgsoQL3tXzdmJK7o48JQ==", 1512645561), false, Items.field_151079_bi);
      this.add(S.d("LiCAUYiwaZGDA1b4", -1610547717), false, Items.field_151032_g);
      this.add(
         S.d("uY6bMhcSviMXJqbm/TA=", -1114232179),
         false,
         Items.field_151039_o,
         Items.field_151050_s,
         Items.field_151035_b,
         Items.field_151005_D,
         Items.field_151046_w
      );
      this.add(S.d("5NcJFRyW", 1798580232), false, Items.field_151053_p, Items.field_151049_t, Items.field_151036_c, Items.field_151006_E, Items.field_151056_x);
      this.add(S.d("Nd6vz0WU2UxcWRBA", -837589900), false, Items.field_151097_aZ);
      this.add(S.d("Nw+65tfg9oKxE7QupzYRzr4oj1XNhyOPjaKJtcrc", 1010589144), false, Items.field_151029_X);
      this.add(S.d("SGO7ZELhKGtGaGZkQky+5OATQpY=", 1945180216), false, Items.field_151167_ab);
      this.add(S.d("77WvlrHNKWWuGl+T6iNEoUzUQnA6U2eD6ZE=", -929844456), false, Items.field_151175_af);
      this.add(S.d("4jPZNfOrj24Hk0w86K/a4PaE", 1604316159), true, Items.field_151040_l);
      this.add(S.d("VHpsO8tI0O091xKrvI5yQYk16uM=", 30341422), true, Items.field_151030_Z);
      this.add(S.d("T6uBPLk1AT79ByHVv1OT9L+bvPLP9wIhT2682w==", 89170956), true, Items.field_151035_b);
      this.add(S.d("4O0Sxr7UEOowzA==", 208501331), true, Items.field_151005_D);
      this.add(S.d("BBYWRcSfwkRwY5RvnqqvjxyaGSC3SOnv3eK9HLNo", -407298232), true, Items.field_151175_af);
      this.lastBuy = new long[this.entries.size()];
      this.keyWas = new boolean[this.entries.size()];
   }

   private static Item block(Block var0) {
      return Item.func_150898_a(var0);
   }

   private void add(String var1, boolean var2, Item... var3) {
      y.Entry var4 = new y.Entry(var1, var2, var3);
      var4.key = this.key(
         var1,
         var1 + S.d("sB4Dp4nIl6Y=", 792185894),
         0,
         S.d("Ij4upvkR/MY=", -664205243) + var1 + S.d("1JqGlJNohdbv+Y5g3Kt59EWEusVA5NKg+pJiWTzCXR6kpGC6hDa5RMiYqHQ0TqH1", 765066469)
      );
      var4.slot = this.mode(
         var1,
         var1 + S.d("ct0Q2dgQ30FczA==", -1023622440),
         S.d("gzqRDqQKzcxVJG5cInf1Lg==", -2063583575),
         SLOTS,
         S.d(
            "rDWN7kVt6eLKh+iqqW/QG9rfLK3wSwRTpke7FeOxdM1aNDjA2FmhVvvYVmewWt5X+Vb23K0ocmrNvr6pARg5xWps5Fu6bO6mCegvt8i2PqatYy3KGpjNQssczBoWQ3Zwp9Iqk0PQZa+k8ElI8BXyUxcsFUiAzqR6M9BFjMLAGaiOjNGYuVyzfHa2smnysupf",
            -189484676
         )
      );
      if (!var2) {
         var4.turbo = this.bool(
            var1,
            var1 + S.d("Q4nQ/XyNrXGAWmox", 1982998101),
            false,
            S.d(
               "qxnhNevYzIECDmL8ihBD0+9WkSm/eg+0aiMfu+F0H/5H4gpdERPr+qd7u2KKDLd5GWUrk31Vfq3FB0Ban5/lbgosRGl83IgoI+rueP4ZZStvlxfTr58uYZ5ESyC6cfQ9EL0cZTYs",
               142791459
            )
         );
      }

      this.entries.add(var4);
   }

   public static void onFrame(GuiContainer var0) {
      y var1 = instance;
      if (var1 != null) {
         Minecraft var2 = Minecraft.func_71410_x();
         boolean var3 = var1.on() && var2.field_71439_g != null && var0.field_147002_h instanceof ContainerChest && BedWarsGame.running();
         IInventory var4 = var3 ? ((ContainerChest)var0.field_147002_h).func_85151_d() : null;
         if (var3 && isShop(var4)) {
            ContainerChest var16 = (ContainerChest)var0.field_147002_h;
            boolean var6 = title(var4).contains(S.d("NgDuEm2vvcT9BGFmEooyeA==", -2077126622));
            int var7 = var4.func_70302_i_();
            long var8 = System.currentTimeMillis();

            for (int var10 = 0; var10 < var1.entries.size(); var10++) {
               y.Entry var11 = var1.entries.get(var10);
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
                  var2.field_71442_b.func_78753_a(var16.field_75152_c, var17[0], 2, 3, var2.field_71439_g);
               } else {
                  var2.field_71442_b.func_78753_a(var16.field_75152_c, var17[0], var17[1], 2, var2.field_71439_g);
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

   private static int findSlot(IInventory var0, int var1, y.Entry var2) {
      for (int var3 = 0; var3 < var1; var3++) {
         ItemStack var4 = var0.func_70301_a(var3);
         if (var4 != null && var2.icons.contains(var4.func_77973_b())) {
            return var3;
         }
      }

      return -1;
   }

   private static int quickslot(String var0) {
      if (var0 != null && !S.d("Gcl8DytsBL/jRbVO8uftLA==", 1844855064).equals(var0)) {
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
      return EnumChatFormatting.func_110646_a(var0.func_145748_c_().func_150260_c()).toLowerCase(Locale.ROOT);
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
