package com.snowy.util;

import com.snowy.auth.S;
import net.minecraft.unmapped.C_24720596;
import net.minecraft.unmapped.C_26934808;
import net.minecraft.unmapped.C_30281404;
import net.minecraft.unmapped.C_45510667;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_74087615;
import net.minecraft.unmapped.C_79370641;
import net.minecraft.unmapped.C_83334639;
import net.minecraft.unmapped.C_88708284;

public final class FallDamage {
   private FallDamage() {
   }

   public static float[] of(C_57778754 var0, float var1) {
      return of(var0, var1, 1.0F);
   }

   public static float[] of(C_57778754 var0, float var1, float var2) {
      C_30281404 var3 = var0.m_71815087(C_26934808.f_92758341);
      C_30281404 var4 = var0.m_71815087(C_26934808.f_65877322);
      float var5 = C_45510667.m_16134950((var1 - 3.0F - (var3 == null ? 0.0F : var3.m_93377630() + 1.0F)) * var2);
      if (var5 <= 0.0F) {
         return new float[]{0.0F, 0.0F};
      }

      if (var4 != null) {
         var5 = var5 * (25 - (var4.m_93377630() + 1) * 5) / 25.0F;
         if (var5 <= 0.0F) {
            return new float[]{0.0F, 0.0F};
         }
      }

      float[] var6 = enchantMultipliers(var0);
      return new float[]{var5 * var6[0], var5 * var6[1]};
   }

   public static float[] enchantMultipliers(C_57778754 var0) {
      int var1 = 0;

      for (C_88708284 var5 : var0.f_29439708.f_52412003) {
         C_79370641 var6 = var5 == null ? null : var5.m_89329324();

         for (int var7 = 0; var6 != null && var7 < var6.m_89439680(); var7++) {
            C_74087615 var8 = var6.m_41419071(var7);
            C_24720596 var9 = C_24720596.m_66456092(var8.m_03599456(S.d("sYoyyg==", -177404123)));
            if (var9 != null) {
               var1 += var9.m_43595178(var8.m_03599456(S.d("YoiWxch/", 684535320)), C_83334639.f_04318827);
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
