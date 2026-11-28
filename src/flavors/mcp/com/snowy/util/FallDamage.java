package com.snowy.util;

import com.snowy.auth.S;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MathHelper;

public final class FallDamage {
   private FallDamage() {
   }

   public static float[] of(EntityPlayerSP var0, float var1) {
      return of(var0, var1, 1.0F);
   }

   public static float[] of(EntityPlayerSP var0, float var1, float var2) {
      PotionEffect var3 = var0.getActivePotionEffect(Potion.jump);
      PotionEffect var4 = var0.getActivePotionEffect(Potion.resistance);
      float var5 = MathHelper.ceiling_float_int((var1 - 3.0F - (var3 == null ? 0.0F : var3.getAmplifier() + 1.0F)) * var2);
      if (var5 <= 0.0F) {
         return new float[]{0.0F, 0.0F};
      }

      if (var4 != null) {
         var5 = var5 * (25 - (var4.getAmplifier() + 1) * 5) / 25.0F;
         if (var5 <= 0.0F) {
            return new float[]{0.0F, 0.0F};
         }
      }

      float[] var6 = enchantMultipliers(var0);
      return new float[]{var5 * var6[0], var5 * var6[1]};
   }

   public static float[] enchantMultipliers(EntityPlayerSP var0) {
      int var1 = 0;

      for (ItemStack var5 : var0.inventory.armorInventory) {
         NBTTagList var6 = var5 == null ? null : var5.getEnchantmentTagList();

         for (int var7 = 0; var6 != null && var7 < var6.tagCount(); var7++) {
            NBTTagCompound var8 = var6.getCompoundTagAt(var7);
            Enchantment var9 = Enchantment.getEnchantmentById(var8.getShort(S.d("sb+ofg==", -642261896)));
            if (var9 != null) {
               var1 += var9.calcModifierDamage(var8.getShort(S.d("1SD0Xz+l", 1580023962)), DamageSource.fall);
            }
         }
      }

      var1 = Math.max(0, Math.min(25, var1));
      if (var1 == 0) {
         return new float[]{1.0F, 1.0F};
      }

      int var11 = var1 + 1 >> 1;
      int var12 = var1 >> 1;
      float var13 = 0.0F;

      for (int var14 = 0; var14 <= var12; var14++) {
         var13 += (25 - Math.min(20, var11 + var14)) / 25.0F;
      }

      return new float[]{var13 / (var12 + 1), (25 - Math.min(20, var11)) / 25.0F};
   }
}
