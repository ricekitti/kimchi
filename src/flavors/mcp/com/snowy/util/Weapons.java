package com.snowy.util;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemFishingRod;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemSpade;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;

public final class Weapons {
   public static final String CAT = S.d("H5mDs9fLkmUs6Lv/mLI=", -1999223284);
   private static final long LIST_REFRESH_MS = 1000L;
   private static Property fist;
   private static Property swords;
   private static Property axes;
   private static Property sticks;
   private static Property knockback;
   private static Property pickaxes;
   private static Property shovels;
   private static Property rods;
   private static Property others;
   private static volatile Set<String> otherNames = new HashSet<>();
   private static volatile long otherReadAt;

   private Weapons() {
   }

   public static void init(Configuration var0) {
      fist = var0.get(
         S.d("FWUlgcokC0n0c+j50Yg=", -862490666),
         S.d("weDfqUBEN40=", -724472153),
         true,
         S.d("bw96cmzaMgsP3cd2VWloAdsOuMut4dlXN9+u4y9aafnCowM3CQTG5JIewAfxd+gfCfl1+NpN2Y9kDhTq7s1bbkaL", -1270949185)
      );
      swords = var0.get(
         S.d("gHUsgDaijgPKHQIjtwE=", 1669465350),
         S.d("fjzciMbR9ixr6IZk", 709083559),
         true,
         S.d("57bRiLJibVjqXaXCrKBuAMdddVwWgMrliVyV+u1oM6vOn5ucQhhJdeJDlFQRXOQV", 1764021970)
      );
      axes = var0.get(
         S.d("n260z1MZ3AjJ7jQ4EeQ=", 1730948893),
         S.d("hxTxPTGU+50=", -679686658),
         true,
         S.d("LrPe/ZE2ez+FDnyVZOfGtTsr6UOirUQH4+DA2HY//QrjqtyHOJnJxCpB05I=", 1551499472)
      );
      sticks = var0.get(
         S.d("t8HaaCbhsyVf2615BH4=", -1258389533),
         S.d("6Tqf3nrY/Pnq0M5W", 1489069290),
         true,
         S.d(
            "Cubws7zn/xzlaWNnA6sb8I/yXX5OvOvsbY5NCuobvCgEtxRV3wnpSc+Vo5BjNeQrFsY/nJ4BSQf7OLLlhP5KKFtHD1dHi7fO+7vNMAKX+jc9ijbBMz8DzqtAsPBksqy2d3NL+B/sW9g=",
            1413177093
         )
      );
      knockback = var0.get(
         S.d("8Tt0DVEppO7z2/79Sic=", -1532765982),
         S.d("P89M8VPuuTRdjEoriCn1hxvl2dtcI8wIf2wXJzfm", 443990878),
         true,
         S.d(
            "i7GV+Uz8vsmS4ThTd5lZKvJF1kVBR2o4c3Hk4bJw46wmTl+48hodEqSf3FG17DjqvMlRz3JmzTgwDpWqir1SwfwejFOH12mqw6AxtQ8VJ7CMcUuu1ZGLMgVpB5nRJ2LEVFI=", -1007485704
         )
      );
      pickaxes = var0.get(
         S.d("QwAAwAWSW2KgbiLDylk=", -1767562964),
         S.d("CSs1eZbJCnj4w24TSv/w2Q==", -1982339156),
         false,
         S.d("iCA6G3G2zCcAZ7UxUkRVY0J9Hen5cnJNdVnWN+EKS0DyM8OCHFoow98gGXTq1ITly/78gg==", 1386863010)
      );
      shovels = var0.get(
         S.d("TsQpsNPCpQ+9bEC5Aso=", 1043551989),
         S.d("EYzrLyA5BA513oldsIk=", -299600402),
         false,
         S.d("Z4fx5lpqCxtvQHWra/eqev10aCOFDKwoTx+FaEzhMWYkB1PNncCcI+C0BpOBDxscQBY=", -1571178236)
      );
      rods = var0.get(
         S.d("xedvjBL+j/7Zm6rlD7Q=", 1175987297),
         S.d("HojNCuofaxH6vFjI09SaKAFAYkHno7rY", -1773757232),
         false,
         S.d("z+I++SIhnA2yzhMMkXZc4bvXc9EpUT2E9qtY+dqLR0O6N34eraLlw4IvPvJvG5ualoUM/13UL1gl+D+K", 982370507)
      );
      others = var0.get(
         S.d("zDO1Upch5KvptTr20mU=", -717800761),
         S.d("c8+4xIXJ9NlElIpCV+9xiCyM5WKy5Q==", -560190389),
         new String[0],
         S.d(
            "YG26cUmLd8fkSzaBf3QhbDVWKJgqcNfCMJ5wClgicFWdFesCX85UeySOeytAy1u5Xl11iledkuRQ9wGt1Ph2FpEzA1r+YO9KN+4emYmWd5HYyrU2oL+0Y5W2Gg9P9bto6TeWatI5W3t1jOmfkF1S5ftibzruWnhW2KxSYES+i9E=",
            903839829
         )
      );
   }

   public static Property fistProp() {
      return fist;
   }

   public static Property swordsProp() {
      return swords;
   }

   public static Property axesProp() {
      return axes;
   }

   public static Property sticksProp() {
      return sticks;
   }

   public static Property knockbackProp() {
      return knockback;
   }

   public static Property pickaxesProp() {
      return pickaxes;
   }

   public static Property shovelsProp() {
      return shovels;
   }

   public static Property rodsProp() {
      return rods;
   }

   public static Property othersProp() {
      return others;
   }

   public static void listChanged() {
      otherReadAt = 0L;
   }

   public static boolean isWeapon(ItemStack var0) {
      if (var0 == null) {
         return fist != null && fist.getBoolean();
      }

      Item var1 = var0.getItem();
      if (var1 == null) {
         return false;
      }

      if (swords == null) {
         return var1 instanceof ItemSword || var1 instanceof ItemAxe || var1 == Items.stick;
      }

      if (var1 instanceof ItemSword && swords.getBoolean()) {
         return true;
      }

      if (var1 instanceof ItemAxe && axes.getBoolean()) {
         return true;
      }

      if (var1 == Items.stick && sticks.getBoolean()) {
         return true;
      }

      if (var1 instanceof ItemPickaxe && pickaxes.getBoolean()) {
         return true;
      }

      if (var1 instanceof ItemSpade && shovels.getBoolean()) {
         return true;
      }

      if (var1 instanceof ItemFishingRod && rods.getBoolean()) {
         return true;
      }

      if (knockback.getBoolean() && EnchantmentHelper.getEnchantmentLevel(Enchantment.knockback.effectId, var0) > 0) {
         return true;
      }

      Set var2 = otherNames();
      if (var2.isEmpty()) {
         return false;
      }

      Object var3 = Item.itemRegistry.getNameForObject(var1);
      return var3 != null && var2.contains(bare(var3.toString()));
   }

   private static Set<String> otherNames() {
      long var0 = System.nanoTime() / 1000000L;
      if (otherReadAt != 0L && var0 - otherReadAt < 1000L) {
         return otherNames;
      }

      HashSet var2 = new HashSet();

      for (String var6 : others.getStringList()) {
         if (var6 != null && !var6.trim().isEmpty()) {
            var2.add(bare(var6));
         }
      }

      otherNames = var2;
      otherReadAt = var0;
      return var2;
   }

   private static String bare(String var0) {
      String var1 = var0.trim().toLowerCase(Locale.ROOT).replace(' ', '_');
      return var1.startsWith(S.d("hBwHH5/eytx2G49SHS2ycO1rycE=", 1500358167)) ? var1.substring(S.d("01/b2GEJdp6cc0HTfmVqOuKZbFU=", -260379363).length()) : var1;
   }
}
