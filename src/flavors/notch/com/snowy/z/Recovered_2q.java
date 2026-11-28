package com.snowy.z;

import com.snowy.auth.S;
import java.util.ArrayList;
import java.util.List;

public final class Recovered_2q extends i {
   private static final String[][] MODES = new String[][]{
      {S.d("qNBM3g==", 1173723195), S.d("GxAqJ26ACXZ5DrDyAJD401K0Lwtp8R2x9NXRqIytmYk84A==", 1068883498)},
      {S.d("/+abjg==", 1342762604), S.d("nvtFJNVvkE3MCaFAl8VGbX/xdOiigDt08GYSjFNER0cNbA==", 569857763)},
      {S.d("0uh41A==", -1796688482), S.d("sjfZZP0EiCyf9H8cak4GP52e9ynl5o9eoLNczh+ymQ/87uTf", 1169582250)},
      {S.d("Z3/8TA==", 45599410), S.d("qZHfBHBB6SjCK5YJnhEAlfrcLoLxpNXYTik55xt9KSvBXw==", -842889221)},
      {S.d("HnIaEqyW", -2056024234), S.d("Vwqxcqmv0OI9vicWWUR4eDqGgz3gt0wcqIYWP4v0Od4=", 1529384898)}
   };
   private static String last;
   private final String name;
   private final String mode;

   private Recovered_2q(String var1, String var2) {
      this.name = var1;
      this.mode = var2;
   }

   public static List<k> commands() {
      ArrayList var0 = new ArrayList();

      for (String[] var4 : MODES) {
         var0.add(new Recovered_2q(var4[0], var4[1]));
      }

      var0.add(new Recovered_2q(S.d("+tKoag==", 1799894916), null));
      return var0;
   }

   public String c() {
      return this.name;
   }

   public String c(m var1) {
      return S.d("JfA=", -895031975) + this.name;
   }

   public int a() {
      return 0;
   }

   public boolean a(m var1) {
      return true;
   }

   public void a(m var1, String[] var2) {
      ave var3 = ave.A();
      if (var3.h != null) {
         String var4;
         if (this.mode != null) {
            var4 = S.d("xvE9RP8/FHYy13ZM", -2072589222) + this.mode;
            last = var4;
         } else if (last != null) {
            var4 = last;
         } else {
            var4 = S.d("zRqBu3kE", -1146526066);
         }

         var3.h.a.a(new ie(var4));
      }
   }
}
