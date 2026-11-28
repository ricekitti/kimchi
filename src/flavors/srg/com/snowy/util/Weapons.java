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
   public static final String CAT = S.d("BUya3hPuwz8Qxo3I5xo=", -1088551060);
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
         S.d("7kyIQhM/IlTF+JwMoLw=", 1552527335),
         S.d("F9XLXDL5grE=", -739497016),
         true,
         S.d("Ok3lhvzf1A/xga0+CO4/KLALcbn3AhcVrO+C8R1VKJ2kiJsnLunTBFt24oQSSJhAQaXluEo2NDtSxVSMvcSeMLw8", -1922271455)
      );
      swords = var0.get(
         S.d("u2LmHH9QctQGubpFRiw=", 100544122),
         S.d("E67+z3F1HGu30b6U", -704821026),
         true,
         S.d("QgARPm0+oPet6k4H2acm+3I2hwtUkpSzLiKsZJzS5Z+LeVw/FpCuiDfGybd5ooeV", 1867891174)
      );
      axes = var0.get(
         S.d("OPJZewUhrfC0+t3Galc=", 1638521762),
         S.d("mLJkk9pUO5U=", -1823107963),
         true,
         S.d("lg8C4eG7rNUAqIblI2hDfxiKUa0K1nRvWeHF6RPnuIbXxgmNieV+AAhZukI=", -846058963)
      );
      sticks = var0.get(
         S.d("bu7LQ98Ng8K99TxIKVM=", -1351346297),
         S.d("dkYU7GPSBphueqqq", -460326500),
         true,
         S.d(
            "fwfOZSqciMCpol6EjW8gAn9cCb1L7nFOvl8NQrbvoCNMayM5TEUjbw9qv1mltSyC2AyaBCuwAwo3t2WwPKQKOtyJ0gXEjWS4s+zkGQvsPAkpmXmhB+JNKiqqdB6CUKIqKxF13IsQm+U=",
            2091995366
         )
      );
      knockback = var0.get(
         S.d("iSyj0MoRM32RVTJKMOw=", -89772687),
         S.d("TGbYMRNOgrz/nw98wvSnNMpVtmWGbQT/+3oTc4N1", -200626258),
         true,
         S.d(
            "0AkNkPU8PEKnINVooetJwfiQdlbjmSlyyxTmApwkFsMzxXTdgWwyP158NDEK4HTIiuIbU3cFuHQSuiiL65B+ZAHbqW5qNb7ygrFZJ0LVlkRKE1ybbq44RFWJJZzt/RYbp1w=", -1016157644
         )
      );
      pickaxes = var0.get(
         S.d("ISNnScfKmUjwW6j4QO8=", 1360255485),
         S.d("++acEhRfI9BotmG+PvtneQ==", -152937598),
         false,
         S.d("VTWRtB3JiW0ExLmLb2FuHFJDwXKNRwDKU7alzuj512bUThzS29g0rmBfjhxyEBwEkgHcGQ==", -1906619510)
      );
      shovels = var0.get(
         S.d("JCzynQimTzzBwz1GbNc=", 2145157318),
         S.d("hprrj6FhxQTiH/Pbm7w=", -2106807103),
         false,
         S.d("jRHYtJpz1BdU1oJXEWTW2fynfvaUm9P+twXxuHFe150rgo+i9gGdXrDgcfTVIMLj9lw=", 697318392)
      );
      rods = var0.get(
         S.d("xJnpj0JvmShU1zEuTdA=", 1603886499),
         S.d("PsgIRdwrsvF9i5qyf2IhixmHI1gQhkEx", -330330103),
         false,
         S.d("6IChQOttTlwRZFx2vkJ9dmlqkWIfVQV1CeM+LrewPXVVeI4lsvwQG1rxTOooyPh5OUcHv4ZEDo7Bo1aI", -1460497129)
      );
      others = var0.get(
         S.d("LifqZksCmMyx0JjOPy0=", 393615600),
         S.d("SBMCY0XPddqSCIbRqfT0AVDW97906g==", 793050192),
         new String[0],
         S.d(
            "weEeW+jZBG+lWZcx9oW5yUEAVQibGeS2gkeD581TB0ciIV+C4ckZ6zjD2orsTvYFlG3Gh6GOifo+8SJQpijPL8mRnAYqiYDL30WzM1mxK7boSMXFCUjxMNr5PWoKixTFaqWM88snOD3e7aw4EU1vwc4lSddwOL3bFg4VdtDwm8A=",
            -1046815375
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

      Item var1 = var0.func_77973_b();
      if (var1 == null) {
         return false;
      }

      if (swords == null) {
         return var1 instanceof ItemSword || var1 instanceof ItemAxe || var1 == Items.field_151055_y;
      }

      if (var1 instanceof ItemSword && swords.getBoolean()) {
         return true;
      }

      if (var1 instanceof ItemAxe && axes.getBoolean()) {
         return true;
      }

      if (var1 == Items.field_151055_y && sticks.getBoolean()) {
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

      if (knockback.getBoolean() && EnchantmentHelper.func_77506_a(Enchantment.field_180313_o.field_77352_x, var0) > 0) {
         return true;
      }

      Set var2 = otherNames();
      if (var2.isEmpty()) {
         return false;
      }

      Object var3 = Item.field_150901_e.func_177774_c(var1);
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
      return var1.startsWith(S.d("o7MAa5Ju3ssq4rlT33gmOQtJHfA=", -144070808)) ? var1.substring(S.d("OdtFm/xEZN1fyz74k7sLc/4nzAo=", 793590544).length()) : var1;
   }
}
