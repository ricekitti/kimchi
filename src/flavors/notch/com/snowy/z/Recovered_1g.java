package com.snowy.z;

import java.util.List;

public final class Recovered_1g {
   static final double[] POINTS = new double[]{0.5, 0.3, 0.7, 0.15, 0.85};

   private Recovered_1g() {
   }

   public static boolean building(zx var0) {
      if (var0 != null && var0.b > 0 && var0.b() instanceof yo) {
         afh var1 = ((yo)var0.b()).d();
         return var1.d() && var1.t().a() && !(var1 instanceof ake) && !(var1 instanceof agr) && !(var1 instanceof afc) && !(var1 instanceof afy);
      } else {
         return false;
      }
   }

   public static int count(bew var0) {
      int var1 = 0;

      for (int var2 = 0; var2 < 9; var2++) {
         zx var3 = var0.bi.a[var2];
         if (building(var3)) {
            var1 += var3.b;
         }
      }

      return var1;
   }

   public static int cheapestSlot(bew var0) {
      int var1 = -1;
      int var2 = Integer.MAX_VALUE;

      for (int var3 = 0; var3 < 9; var3++) {
         zx var4 = var0.bi.a[var3];
         if (building(var4)) {
            int var5 = cost(((yo)var4.b()).d());
            if (var5 < var2 || var5 == var2 && var4.b > var0.bi.a[var1].b) {
               var1 = var3;
               var2 = var5;
            }
         }
      }

      return var1;
   }

   private static int cost(afh var0) {
      if (var0 == afi.L) {
         return 0;
      } else if (var0 == afi.cz || var0 == afi.cu) {
         return 1;
      } else if (var0 != afi.f && var0 != afi.r && var0 != afi.s) {
         return var0 == afi.Z ? 4 : 3;
      } else {
         return 2;
      }
   }

   public static int biggestSlot(bew var0) {
      int var1 = -1;

      for (int var2 = 0; var2 < 9; var2++) {
         zx var3 = var0.bi.a[var2];
         if (building(var3) && (var1 < 0 || var3.b > var0.bi.a[var1].b)) {
            var1 = var2;
         }
      }

      return var1;
   }

   public static boolean open(ave var0, cj var1) {
      afh var2 = var0.f.p(var1).c();
      return !(var2 instanceof ahv) && (var2.t() == arm.a || var2.a(var0.f, var1));
   }

   public static boolean support(ave var0, cj var1) {
      afh var2 = var0.f.p(var1).c();
      return var2.t() != arm.a && !var2.a(var0.f, var1) && !(var2 instanceof ahv) && !interactive(var2);
   }

   static boolean interactive(afh var0) {
      return var0 instanceof afc
         || var0 instanceof afy
         || var0 instanceof afg
         || var0 instanceof agh
         || var0 instanceof akh
         || var0 instanceof agu
         || var0 instanceof afn
         || var0 instanceof ahu
         || var0 instanceof aez;
   }

   static aui facePoint(cj var0, cq var1, double var2, double var4) {
      double var6 = var0.n() + 0.5 + var1.g() * 0.5;
      double var8 = var0.o() + 0.5 + var1.h() * 0.5;
      double var10 = var0.p() + 0.5 + var1.i() * 0.5;
      switch (var1) {
         case b:
         case a:
            var6 = var0.n() + var2;
            var10 = var0.p() + var4;
            break;
         case f:
         case e:
            var8 = var0.o() + var2;
            var10 = var0.p() + var4;
            break;
         default:
            var6 = var0.n() + var2;
            var8 = var0.o() + var4;
      }

      return new aui(var6, var8, var10);
   }

   static auh trace(ave var0, aui var1, float var2, float var3, double var4) {
      float var6 = ns.b(-var2 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var7 = ns.a(-var2 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var8 = -ns.b(-var3 * (float) (Math.PI / 180.0));
      float var9 = ns.a(-var3 * (float) (Math.PI / 180.0));
      aui var10 = var1.b(var7 * var8 * var4, var9 * var4, var6 * var8 * var4);
      return var0.f.a(var1, var10, false, false, false);
   }

   static boolean hits(auh var0, cj var1, cq var2) {
      return var0 != null && var0.a == auh.a.b && var1.equals(var0.a()) && var0.b == var2;
   }

   public static aug nextBox(bew var0) {
      float var1 = var0.b.a * 0.98F;
      float var2 = var0.b.b * 0.98F;
      if (var0.bS() && var0.m == null) {
         var1 *= 0.2F;
         var2 *= 0.2F;
      }

      float var3;
      if (var0.C) {
         cj var4 = new cj(ns.c(var0.s), ns.c(var0.aR().b) - 1, ns.c(var0.u));
         float var5 = var0.o.p(var4).c().L * 0.91F;
         var3 = var0.bI() * (0.16277136F / (var5 * var5 * var5));
      } else {
         var3 = var0.aM;
      }

      double var15 = var0.v;
      double var6 = var0.x;
      float var8 = var1 * var1 + var2 * var2;
      if (var8 >= 1.0E-4F) {
         var8 = Math.max(1.0F, ns.c(var8));
         var1 *= var3 / var8;
         var2 *= var3 / var8;
         float var9 = var0.y * (float) Math.PI / 180.0F;
         var15 += var1 * ns.b(var9) - var2 * ns.a(var9);
         var6 += var2 * ns.b(var9) + var1 * ns.a(var9);
      }

      aug var17 = var0.aR();
      List var10 = var0.o.a(var0, var17.a(var15, 0.0, var6));

      for (aug var12 : var10) {
         var15 = var12.a(var17, var15);
      }

      var17 = var17.c(var15, 0.0, 0.0);

      for (aug var20 : var10) {
         var6 = var20.c(var17, var6);
      }

      return var17.c(0.0, 0.0, var6);
   }

   public static double pastEdge(bew var0, aug var1) {
      aug var2 = new aug(var1.a, var1.b - 0.01, var1.c, var1.d, var1.b, var1.f);
      List var3 = var0.o.a(var0, var2);
      if (var3.isEmpty()) {
         return Double.NaN;
      }

      double var4 = (var1.a + var1.d) / 2.0;
      double var6 = (var1.c + var1.f) / 2.0;
      double var8 = Double.POSITIVE_INFINITY;

      for (aug var11 : var3) {
         double var12 = var4 < var11.a ? var11.a - var4 : (var4 > var11.d ? var4 - var11.d : 0.0);
         double var14 = var6 < var11.c ? var11.c - var6 : (var6 > var11.f ? var6 - var11.f : 0.0);
         var8 = Math.min(var8, Math.max(var12, var14));
      }

      return var8;
   }
}
