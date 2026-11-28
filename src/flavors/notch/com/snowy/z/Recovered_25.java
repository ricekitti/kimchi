package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.util.Conditions;

public final class Recovered_25 extends i {
   public String c() {
      return S.d("m0YSGEID8YnA9+7NI/J9eMFL", -1220090113);
   }

   public int a() {
      return 0;
   }

   public boolean a(m var1) {
      return true;
   }

   public String c(m var1) {
      return S.d(
         "BregbMyyE/cPaGRA98tcnJiZlApxqE92kV79Vj9Z6mKkBAOxUsreFk5q5pR3KY+vY1H383iogjPTHozuUfFA16+Ec0iNPh4yG/cegrS9keTKge4QvBsn9hyl2tPZzW92BzvUfrjmnz+WR6j2A9YexrqONtNHPg==",
         123647704
      );
   }

   public void a(m var1, String[] var2) {
      if (var2.length == 0) {
         Conditions.message(S.d("fB43zTXwrHrulYCeVxmJ0Vl9", -1815178053), S.d("HeDtlA==", -1538984166) + this.c(var1));
      } else if ((S.d("GT6b1vDo1hx96HcN", 275795948).equalsIgnoreCase(var2[0]) || S.d("CT7+RwHMpDoV+fUpyUm+2ns24UI2Sg==", -974995856).equalsIgnoreCase(var2[0]))
         && var2.length >= 2) {
         String var5 = var2[1];
         if (Recovered_0.unblacklist(var5)) {
            Conditions.message(
               S.d("hZxCf6u3G9lgvzEhHq0iyS5Z", 1308056522),
               S.d("C34Osg==", 1009499318) + var5 + S.d("4pQaZeGdDwb1p3FIuedoyhUAyJf46nJvSkWMUAq3v9yiE7vUBvhsh07nXj9Piwj6WsyUJn/KY6nW4aKS", -139699763)
            );
         } else {
            Conditions.message(
               S.d("J12xm3rJ3LXkFvcCDxkk3/E+", -552810002),
               S.d("G/wzEQ==", 1163640858) + var5 + S.d("zmyfOM1wiWZwgXQf+Luce70hX4UL05zwrIJf5DpDlC9O9bN+d5o36LfS", -501133200)
            );
         }
      } else {
         String var3 = var2[0];
         String var4 = var2.length > 1 ? join(var2, 1) : S.d("keApGuYOkHuGEZYkJ7EWkA==", -2106045290);
         if (Recovered_0.blacklist(var3, var4)) {
            Conditions.message(
               S.d("aXBWRv1yIkKzE9DaNTZuoyIF", 1659733976),
               S.d("e51MtQ==", 519526892)
                  + var3
                  + S.d("3Mz+xUuZdAXT96VdtiOugeq9zdEh1OylNKYqsDxdMV756ahro6Powg==", -174456126)
                  + var4
                  + S.d("MGQlFUOUgT8=", 1755161550)
            );
         } else {
            Conditions.message(
               S.d("x3hQOG9n1/l57EclsoK4uCPE", -757713761),
               S.d("M6ikbQcdPsrZtDrhKxi7KRo5I0Aa+qBLRXqFMVs+buQk/xPvzbpBmqXVsV7JtcbK", -836597203) + var3 + S.d("qqgz8gjh", 1883736609)
            );
         }
      }
   }

   private static String join(String[] var0, int var1) {
      StringBuilder var2 = new StringBuilder();

      for (int var3 = var1; var3 < var0.length; var3++) {
         if (var3 > var1) {
            var2.append(' ');
         }

         var2.append(var0[var3]);
      }

      return var2.toString();
   }
}
