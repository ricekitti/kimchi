package com.snowy.z;

import com.snowy.auth.S;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public final class Recovered_36 {
   private Recovered_36() {
   }

   public static List<String> getScoreboardLines() {
      ave var0 = ave.A();
      if (var0.f == null) {
         return null;
      }

      auo var1 = var0.f.Z();
      auk var2 = var1.a(1);
      if (var2 == null) {
         return null;
      }

      Collection var3 = var1.i(var2);
      ArrayList var4 = new ArrayList();

      for (aum var6 : var3) {
         if (var6.e() != null && !var6.e().startsWith(S.d("1rk=", 2066749563))) {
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
      var11.add(var2.d());

      for (aum var8 : var10) {
         aul var9 = var1.h(var8.e());
         var11.add(aul.a(var9, var8.e()));
      }

      return var11;
   }

   public static String getDimensionName() {
      ave var0 = ave.A();
      return var0.f == null ? "" : var0.f.t.k();
   }
}
