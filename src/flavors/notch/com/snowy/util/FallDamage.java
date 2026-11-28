package com.snowy.util;

import com.snowy.auth.S;

public final class FallDamage {
   private FallDamage() {
   }

   public static float[] of(bew var0, float var1) {
      return of(var0, var1, 1.0F);
   }

   public static float[] of(bew var0, float var1, float var2) {
      pf var3 = var0.b(pe.j);
      pf var4 = var0.b(pe.m);
      float var5 = ns.f((var1 - 3.0F - (var3 == null ? 0.0F : var3.c() + 1.0F)) * var2);
      if (var5 <= 0.0F) {
         return new float[]{0.0F, 0.0F};
      }

      if (var4 != null) {
         var5 = var5 * (25 - (var4.c() + 1) * 5) / 25.0F;
         if (var5 <= 0.0F) {
            return new float[]{0.0F, 0.0F};
         }
      }

      float[] var6 = enchantMultipliers(var0);
      return new float[]{var5 * var6[0], var5 * var6[1]};
   }

   public static float[] enchantMultipliers(bew var0) {
      int var1 = 0;

      for (zx var5 : var0.bi.b) {
         du var6 = var5 == null ? null : var5.p();

         for (int var7 = 0; var6 != null && var7 < var6.c(); var7++) {
            dn var8 = var6.b(var7);
            aci var9 = aci.c(var8.e(S.d("tt+M3A==", -1940717050)));
            if (var9 != null) {
               var1 += var9.a(var8.e(S.d("kEGmHGlR", -1299822180)), ow.i);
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
