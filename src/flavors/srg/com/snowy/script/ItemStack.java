package com.snowy.script;

import com.snowy.auth.S;
import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;

public class ItemStack {
   public String type;
   public String name;
   public String displayName;
   public int stackSize;
   public int maxStackSize;
   public int durability;
   public int maxDurability;
   public boolean isBlock;
   public int meta;
   final net.minecraft.item.ItemStack stack;

   public ItemStack(String var1) {
      this(new net.minecraft.item.ItemStack(itemFor(var1)));
   }

   ItemStack(net.minecraft.item.ItemStack var1) {
      this.stack = var1;
      Item var2 = var1.func_77973_b();
      Object var3 = Item.field_150901_e.func_177774_c(var2);
      String var4 = var3 == null ? S.d("G7ZGZQFb", 586276838) : var3.toString();
      this.name = var4.startsWith(S.d("zhQLNfI8ZQv0xZJZefzCbAPfBNA=", -1200151529)) ? var4.substring(10) : var4;
      this.type = this.name;
      this.displayName = var1.func_82833_r();
      this.stackSize = var1.field_77994_a;
      this.maxStackSize = var1.func_77976_d();
      this.durability = var1.func_77984_f() ? var1.func_77952_i() : 0;
      this.maxDurability = var1.func_77984_f() ? var1.func_77958_k() : 0;
      this.isBlock = var2 instanceof ItemBlock;
      this.meta = var1.func_77960_j();
   }

   static ItemStack of(net.minecraft.item.ItemStack var0) {
      return var0 != null && var0.func_77973_b() != null ? new ItemStack(var0) : null;
   }

   private static Item itemFor(String var0) {
      Item var1 = Item.func_111206_d(var0.contains(S.d("ME0=", 817935251)) ? var0 : S.d("/o8DDPM+ckG54RxsoOwte8TBz/g=", -1816133184) + var0);
      if (var1 == null) {
         throw new IllegalArgumentException(S.d("AACPCQisu7NMec5TWMKlvK2yQj1uucWsU9wK8A==", -282121113) + var0);
      } else {
         return var1;
      }
   }

   public List<String> getTooltip() {
      Minecraft var1 = Minecraft.func_71410_x();
      return this.stack.func_82840_a(var1.field_71439_g, false);
   }

   public List<Object[]> getEnchantments() {
      ArrayList var1 = new ArrayList();

      for (Entry var3 : EnchantmentHelper.func_82781_a(this.stack).entrySet()) {
         Enchantment var4 = Enchantment.func_180306_c((Integer)var3.getKey());
         var1.add(new Object[]{var4 == null ? String.valueOf(var3.getKey()) : var4.func_77320_a(), var3.getValue()});
      }

      return var1;
   }

   @Override
   public String toString() {
      return this.name + S.d("jDfA4w==", 2081374877) + this.stackSize;
   }
}
