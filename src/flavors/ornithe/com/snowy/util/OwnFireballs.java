package com.snowy.util;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_18902094;
import net.minecraft.unmapped.C_34253829;
import net.minecraft.unmapped.C_42232651;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_97448347;

public final class OwnFireballs {
   private static final long CLAIM_MS = 700L;
   private static final double CLAIM_RANGE = 4.0;
   private static final long GONE_MS = 500L;
   private static final double NEAR = 6.0;
   private static long thrownAt;
   private static final Map<Integer, double[]> ours = new HashMap<>();

   private OwnFireballs() {
   }

   public static void onSend(C_03562565<?> var0) {
      if (var0 instanceof C_18902094) {
         C_88708284 var1 = ((C_18902094)var0).m_52538235();
         if (var1 != null && var1.m_23235460() == C_97448347.f_46810376) {
            thrownAt = System.currentTimeMillis();
         }
      }
   }

   public static void tick() {
      Minecraft var0 = Minecraft.m_20213497();
      long var1 = System.currentTimeMillis();
      if (var0.f_28396371 != null && var0.f_26407825 != null) {
         for (C_42232651 var4 : var0.f_26407825.f_97717459) {
            if (var4 instanceof C_34253829) {
               double[] var5 = ours.get(var4.m_27036738());
               if (var5 != null) {
                  if (!var4.f_42219270) {
                     var5[0] = var4.f_78826675;
                     var5[1] = var4.f_31030949;
                     var5[2] = var4.f_97691941;
                     var5[3] = var1;
                  }
               } else if (var1 - thrownAt <= 700L && var4.f_41909716 <= 5 && var0.f_28396371.m_22973163(var4) <= 4.0) {
                  ours.put(var4.m_27036738(), new double[]{var4.f_78826675, var4.f_31030949, var4.f_97691941, var1});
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

   public static boolean isOurs(C_42232651 var0) {
      return var0 != null && ours.containsKey(var0.m_27036738());
   }

   public static boolean pushingUs() {
      C_57778754 var0 = Minecraft.m_20213497().f_28396371;
      if (var0 == null) {
         return false;
      }

      long var1 = System.currentTimeMillis();
      if (var1 - thrownAt <= 300L) {
         return true;
      }

      for (double[] var4 : ours.values()) {
         double var5 = var4[0] - var0.f_78826675;
         double var7 = var4[1] - var0.f_31030949;
         double var9 = var4[2] - var0.f_97691941;
         if (var1 - var4[3] <= 500.0 && var5 * var5 + var7 * var7 + var9 * var9 <= 36.0) {
            return true;
         }
      }

      return false;
   }
}
