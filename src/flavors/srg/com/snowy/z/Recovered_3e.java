package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.util.Bots;
import com.snowy.util.Teams;
import com.snowy.util.Weapons;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemBucket;
import net.minecraft.item.ItemFlintAndSteel;
import net.minecraft.item.ItemHoe;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemShears;
import net.minecraft.item.ItemSpade;
import net.minecraft.item.ItemStack;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;

public final class Recovered_3e {
   public static final String CAT = S.d("nA9iwMdFfe5t4F3+wau+Zh1X", 221799582);
   public static final String[] CATS = new String[]{
      S.d("xpae+iJlFUnOvReFnV64K/eJ", -1617820226),
      S.d("PEHOhV66SsA=", -1730618718),
      S.d("ZkMdRYcNrs4DMHmEL+A=", 1600516595),
      S.d("0JsaqvYyo3r7QbHqUMZjwZpwf6Y+ILzU", 96471097)
   };
   private static final String[] CAT_IDS = new String[]{
      S.d("odJscM/cHzoA8NAUNq8jhOLSEQT4V7LUQ7qSNZkhI7h52HT7exQ=", -1137741424),
      S.d("LDCenrVxpQSjkU0Pj0CCH3rsBX3kdJpIxxwxTA==", 816067054),
      S.d("k0pGa5NBDJlHBQdWmiyqi9tDBy517NYv+sGmOf6lAZyoHg==", -1756342538),
      S.d("5Ppu+1QP8lbCl8aeEhs+u38KtFFzrfxIGyxLBtawq5DkCpPxNXUsOMzX", 1513518973)
   };
   private static final int TEAMMATES = 0;
   private static final int BOTS = 1;
   private static final int ENEMIES = 2;
   private static final int ARMORSTANDS = 3;
   public static final String[] ITEMS = new String[]{
      S.d("5C54Ol19hONeUdUk", 1813897073),
      S.d("kIxCcE2g7pc=", 1823778284),
      S.d("6LUAAWKIlgM=", 169139511),
      S.d("0IejrVxZXuDSGpzL", -118357228),
      S.d("OYrk4V4XAYO/9OnCReK3ACoYgji28LpEC4o=", -1219570822),
      S.d("Lcul9dKug0SQ+7LP", 1373768209),
      S.d("3R6kb+F871blrw==", 720318229)
   };
   private static final int WEAPON = 0;
   private static final int TOOL = 1;
   private static final int FIST = 2;
   private static final int BUCKET = 3;
   private static final int FLINT = 4;
   private static final int COBWEB = 5;
   private static final int OTHER = 6;
   private static Recovered_3e instance;
   private final Property enabled;
   private final Property requireUse;
   private final Property[][] gate = new Property[CATS.length][ITEMS.length];

   public Recovered_3e(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("WTHXgdRcIxG3HFQ4w5zIg6R7", 781650376),
         S.d("CdJZGK3+UgoMukEiUBw=", 1713521203),
         false,
         S.d(
            "gVKLBWf9B1c/zli0DztHdRVSy1BMzVgO3MdviRa7FLdckwR4SHxXDLE3qarQtT2vJwhZVnheOpeDOOD4TCqojhYji/U5yY99+NUGS9vnZM+1WvVXSN740+pVlr4uYZBqxHQTeLkzzyo=",
            -1660254457
         )
      );
      this.requireUse = var1.get(
         S.d("cxyGUWKmDCog9boyHjCcNaJP", 1555477743),
         S.d("zLnLYGFc+BT6TNN6cG630/s9yYRxC5WQR5Qcg+0XZv8=", 1283482737),
         false,
         S.d("RXTRDiPtLwvEu+Q24YzSw9o9h0UivZhNpxHPSykC3Y9xoP5WktAnA9Hm970AqeDSTJbplLEsDLCV1/ATHw0=", 1613526514)
      );
      var1.getCategory(S.d("6MT6gJEbOOWd7DaA9w/K80mM", -1862763180)).remove(S.d("2O4Rwms/o53/cI4TdM2yoBrM", -1809679540));

      for (int var2 = 0; var2 < CATS.length; var2++) {
         Property var3 = var1.getCategory(CAT_IDS[var2]).remove(S.d("jCB8iyPMn0nL/A==", -1196310493));

         for (int var4 = 0; var4 < ITEMS.length; var4++) {
            this.gate[var2][var4] = var1.get(
               CAT_IDS[var2],
               ITEMS[var4],
               var4 != 0 || var3 == null || var3.getBoolean(),
               S.d("tJzdS+sJtUlb4LV9kd8cgM0q6BW2PipWqO7pn63Pe4g=", 1501198788)
                  + CATS[var2].toLowerCase()
                  + S.d("M4ZwTL6zBaC2bTX97rn8ZowwgcLocemV718TdYg2", -760555513)
                  + article(ITEMS[var4])
                  + (var4 == 0 ? S.d("0MHsn221o7ELjAlA6pr8K9tAnst8nGZACfzasxiR08zGNZ98lsSv9+yJ44Y=", -1574107317) : S.d("LwQ=", -324824189))
            );
         }
      }
   }

   private static String article(String var0) {
      if (S.d("gqi/Jlcpwj0=", -485470132).equals(var0)) {
         return S.d("RC0n+54B6gHrWZQAz8g=", -1817301567);
      }

      char var1 = Character.toLowerCase(var0.charAt(0));
      boolean var2 = var1 == 'a' || var1 == 'e' || var1 == 'i' || var1 == 'o' || var1 == 'u';
      return (var2 ? S.d("2YDYgPi+", 465131596) : S.d("nPYBjA==", -1224770438)) + var0.toLowerCase();
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property requireUseProp() {
      return this.requireUse;
   }

   public Property[][] gates() {
      return this.gate;
   }

   private static int itemIndex(ItemStack var0) {
      if (var0 == null) {
         return 2;
      } else {
         Item var1 = var0.func_77973_b();
         if (Weapons.isWeapon(var0)) {
            return 0;
         } else if (var1 instanceof ItemPickaxe
            || var1 instanceof ItemAxe
            || var1 instanceof ItemSpade
            || var1 instanceof ItemHoe
            || var1 instanceof ItemShears) {
            return 1;
         } else if (var1 instanceof ItemBucket) {
            return 3;
         } else if (var1 instanceof ItemFlintAndSteel) {
            return 4;
         } else {
            return var1 instanceof ItemBlock && ((ItemBlock)var1).func_179223_d() == Blocks.field_150321_G ? 5 : 6;
         }
      }
   }

   private static int catIndex(Minecraft var0, EntityPlayer var1) {
      if (Bots.isBot(var0, var1)) {
         return 1;
      } else {
         return Teams.isTeammate(var0, var1) ? 0 : 2;
      }
   }

   public static void afterMouseOver(Minecraft var0) {
      Recovered_3e var1 = instance;
      if (var1 != null && var1.enabled.getBoolean()) {
         if (var0 != null && var0.field_71439_g != null && var0.field_71441_e != null) {
            MovingObjectPosition var2 = var0.field_71476_x;
            if (var2 != null && var2.field_72313_a == MovingObjectType.ENTITY && var2.field_72308_g != null) {
               boolean var3 = var2.field_72308_g instanceof EntityArmorStand;
               if (var2.field_72308_g instanceof EntityPlayer || var3) {
                  if (!var1.requireUse.getBoolean() || var0.field_71474_y.field_74313_G.func_151470_d()) {
                     int var4 = var3 ? 3 : catIndex(var0, (EntityPlayer)var2.field_72308_g);
                     int var5 = itemIndex(var0.field_71439_g.func_70694_bm());
                     if (var1.gate[var4][var5].getBoolean()) {
                        EntityPlayerSP var6 = var0.field_71439_g;
                        float var7 = var0.field_71442_b.func_78757_d();
                        Vec3 var8 = var6.func_174824_e(1.0F);
                        Vec3 var9 = var6.func_70676_i(1.0F);
                        Vec3 var10 = var8.func_72441_c(var9.field_72450_a * var7, var9.field_72448_b * var7, var9.field_72449_c * var7);
                        MovingObjectPosition var11 = var0.field_71441_e.func_147447_a(var8, var10, false, true, false);
                        if (var11 == null) {
                           var11 = var0.field_71441_e.func_147447_a(var8, var10, false, false, true);
                        }

                        var0.field_71476_x = var11;
                        var0.field_147125_j = null;
                     }
                  }
               }
            }
         }
      }
   }
}
