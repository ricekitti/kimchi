package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.module.Mod;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_37925375;
import net.minecraft.unmapped.C_45510667;
import net.minecraft.unmapped.C_74425583;

public final class Recovered_1n extends Mod {
   private static Recovered_1n instance;
   private final Property intensity;

   public Recovered_1n(Configuration var1) {
      super(
         var1,
         S.d("T4y+k2cxix7DML0ML8M0bQ==", 1953531233),
         S.d("XB5jhPbwCroudqnH", -2112433489),
         S.d("bJV+2Ohrb2T9ffexbO05K19QsFfZuzZ5kZ9BI72KosM9kUelS6BQXhChLfP1fJyazJxpRESmSNMfctlfZnXvbEvRZsTKjGNk6ccib5Z7c+1ky/sE", -968394904)
      );
      instance = this;
      this.intensity = this.num(
         S.d("Y3+zv0rjma7XhQ==", -1217347156),
         S.d("BBuayBKIl1coHK56unvH2YQ8", -429675825),
         0,
         0,
         100,
         S.d("CEI=", 1152657747),
         S.d("74Iy0je0h10a8Sm5nF9XsouTYsh8kfs67VVfRSkAqYPY9XHtRJI/zJxPIUZMdsPTosDbclsWgDlLwBkMXbCzZwfYmJU+w1eb", 1270190236)
      );
   }

   @Override
   public String suffix() {
      return this.intensity.getInt(0) + S.d("960=", -1266808683);
   }

   public static boolean replace(float var0) {
      Recovered_1n var1 = instance;
      Minecraft var2 = Minecraft.m_20213497();
      if (var1 != null && var1.on() && var2.m_67314413() instanceof C_74425583) {
         C_74425583 var3 = (C_74425583)var2.m_67314413();
         if (var3.m_09697920() <= 0.0F) {
            float var4 = var3.f_74213954 + var0;
            C_37925375.m_51248307(40.0F - 8000.0F / (var4 + 200.0F), 0.0F, 0.0F, 1.0F);
         }

         float var7 = var1.intensity.getInt(0) / 100.0F;
         float var5 = var3.f_51635995 - var0;
         if (!(var5 < 0.0F) && !(var7 <= 0.0F) && var3.f_08273840 > 0) {
            var5 /= var3.f_08273840;
            var5 = C_45510667.m_61414107(var5 * var5 * var5 * var5 * (float) Math.PI);
            float var6 = var3.f_13392142;
            C_37925375.m_51248307(-var6, 0.0F, 1.0F, 0.0F);
            C_37925375.m_51248307(-var5 * 14.0F * var7, 0.0F, 0.0F, 1.0F);
            C_37925375.m_51248307(var6, 0.0F, 1.0F, 0.0F);
            return true;
         } else {
            return true;
         }
      } else {
         return false;
      }
   }
}
