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
      Item var2 = var1.getItem();
      Object var3 = Item.itemRegistry.getNameForObject(var2);
      String var4 = var3 == null ? S.d("KWxDZd0R", 1354430488) : var3.toString();
      this.name = var4.startsWith(S.d("VQb0wdmpc9DSN/qZ2CwdVtK5RpA=", 2120765672)) ? var4.substring(10) : var4;
      this.type = this.name;
      this.displayName = var1.getDisplayName();
      this.stackSize = var1.stackSize;
      this.maxStackSize = var1.getMaxStackSize();
      this.durability = var1.isItemStackDamageable() ? var1.getItemDamage() : 0;
      this.maxDurability = var1.isItemStackDamageable() ? var1.getMaxDamage() : 0;
      this.isBlock = var2 instanceof ItemBlock;
      this.meta = var1.getMetadata();
   }

   static ItemStack of(net.minecraft.item.ItemStack var0) {
      return var0 != null && var0.getItem() != null ? new ItemStack(var0) : null;
   }

   private static Item itemFor(String var0) {
      Item var1 = Item.getByNameOrId(var0.contains(S.d("GYE=", 1653660445)) ? var0 : S.d("V+KDCNhBaoM0ZO39SVq8SAAM8iw=", 915709612) + var0);
      if (var1 == null) {
         throw new IllegalArgumentException(S.d("5365gSz8wrx/0Gt8/N5CusHMNgAlg5x353+iAg==", 804691415) + var0);
      } else {
         return var1;
      }
   }

   public List<String> getTooltip() {
      Minecraft var1 = Minecraft.getMinecraft();
      return this.stack.getTooltip(var1.thePlayer, false);
   }

   public List<Object[]> getEnchantments() {
      ArrayList var1 = new ArrayList();

      for (Entry var3 : EnchantmentHelper.getEnchantments(this.stack).entrySet()) {
         Enchantment var4 = Enchantment.getEnchantmentById((Integer)var3.getKey());
         var1.add(new Object[]{var4 == null ? String.valueOf(var3.getKey()) : var4.getName(), var3.getValue()});
      }

      return var1;
   }

   @Override
   public String toString() {
      return this.name + S.d("562zrg==", 500983923) + this.stackSize;
   }
}
