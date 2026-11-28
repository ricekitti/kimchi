package com.snowy.z;

import com.snowy.auth.S;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_25287165;
import net.minecraft.unmapped.C_30593188;
import net.minecraft.unmapped.C_73166169;
import net.minecraft.unmapped.C_97595263;

public final class Recovered_36 {
   private Recovered_36() {
   }

   public static List<String> getScoreboardLines() {
      Minecraft var0 = Minecraft.m_20213497();
      if (var0.f_26407825 == null) {
         return null;
      }

      C_73166169 var1 = var0.f_26407825.m_63054104();
      C_30593188 var2 = var1.m_63794212(1);
      if (var2 == null) {
         return null;
      }

      Collection var3 = var1.m_58722273(var2);
      ArrayList var4 = new ArrayList();

      for (C_25287165 var6 : var3) {
         if (var6.m_94164059() != null && !var6.m_94164059().startsWith(S.d("udU=", -2125842488))) {
            var4.add(var6);
         }
      }

      ArrayList var10;
      if (var4.size() > 15) {
         var10 = new ArrayList(var4.subList(var4.size() - 15, var4.size()));
      } else {
         var10 = var4;
      }

      Collections.reverse(var10);
      ArrayList var11 = new ArrayList();
      var11.add(var2.m_42112106());

      for (C_25287165 var8 : var10) {
         C_97595263 var9 = var1.m_42132668(var8.m_94164059());
         var11.add(C_97595263.m_12027240(var9, var8.m_94164059()));
      }

      return var11;
   }

   public static String getDimensionName() {
      Minecraft var0 = Minecraft.m_20213497();
      return var0.f_26407825 == null ? "" : var0.f_26407825.f_00524883.m_72284464();
   }
}
