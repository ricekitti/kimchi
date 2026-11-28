package com.snowy.util;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;

public final class OwnFireballs {
   private static final long CLAIM_MS = 700L;
   private static final double CLAIM_RANGE = 4.0;
   private static final long GONE_MS = 500L;
   private static final double NEAR = 6.0;
   private static long thrownAt;
   private static final Map<Integer, double[]> ours = new HashMap<>();

   private OwnFireballs() {
   }

   public static void onSend(Packet<?> var0) {
      if (var0 instanceof C08PacketPlayerBlockPlacement) {
         ItemStack var1 = ((C08PacketPlayerBlockPlacement)var0).func_149574_g();
         if (var1 != null && var1.func_77973_b() == Items.field_151059_bz) {
            thrownAt = System.currentTimeMillis();
         }
      }
   }

   public static void tick() {
      Minecraft var0 = Minecraft.func_71410_x();
      long var1 = System.currentTimeMillis();
      if (var0.field_71439_g != null && var0.field_71441_e != null) {
         for (Entity var4 : var0.field_71441_e.field_72996_f) {
            if (var4 instanceof EntityFireball) {
               double[] var5 = ours.get(var4.func_145782_y());
               if (var5 != null) {
                  if (!var4.field_70128_L) {
                     var5[0] = var4.field_70165_t;
                     var5[1] = var4.field_70163_u;
                     var5[2] = var4.field_70161_v;
                     var5[3] = var1;
                  }
               } else if (var1 - thrownAt <= 700L && var4.field_70173_aa <= 5 && var0.field_71439_g.func_70032_d(var4) <= 4.0) {
                  ours.put(var4.func_145782_y(), new double[]{var4.field_70165_t, var4.field_70163_u, var4.field_70161_v, var1});
               }
            }
         }

         Iterator var6 = ours.values().iterator();

         while (var6.hasNext()) {
            if (var1 - ((double[])var6.next())[3] > 3000.0) {
               var6.remove();
            }
         }
      } else {
         ours.clear();
      }
   }

   public static boolean isOurs(Entity var0) {
      return var0 != null && ours.containsKey(var0.func_145782_y());
   }

   public static boolean pushingUs() {
      EntityPlayerSP var0 = Minecraft.func_71410_x().field_71439_g;
      if (var0 == null) {
         return false;
      }

      long var1 = System.currentTimeMillis();
      if (var1 - thrownAt <= 300L) {
         return true;
      }

      for (double[] var4 : ours.values()) {
         double var5 = var4[0] - var0.field_70165_t;
         double var7 = var4[1] - var0.field_70163_u;
         double var9 = var4[2] - var0.field_70161_v;
         if (var1 - var4[3] <= 500.0 && var5 * var5 + var7 * var7 + var9 * var9 <= 36.0) {
            return true;
         }
      }

      return false;
   }
}
