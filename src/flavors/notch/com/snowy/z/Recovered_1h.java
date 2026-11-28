package com.snowy.z;

public final class Recovered_1h {
   private static final int RESCAN_TICKS = 40;
   private static final int SEARCH_TICKS = 20;
   private static final double VERIFY_RANGE = 48.0;
   private static final int ANCHOR_SETTLE_TICKS = 60;
   private static final int BASE_HORIZONTAL = 20;
   private static final int BASE_VERTICAL = 10;
   private static final int NEAR_HORIZONTAL = 10;
   private static final int NEAR_VERTICAL = 6;
   private aui anchor;
   private aui bed;
   private int ticksInWorld;
   private int scannedAt = -9999;

   public void reset() {
      this.anchor = null;
      this.bed = null;
      this.ticksInWorld = 0;
      this.scannedAt = -9999;
   }

   public aui getBed() {
      return this.bed;
   }

   public boolean hasBed() {
      return this.bed != null;
   }

   public double distanceTo(aui var1) {
      return this.bed == null ? Double.MAX_VALUE : var1.f(this.bed);
   }

   public void tick(int var1) {
      ave var2 = ave.A();
      if (var2.h != null && var2.f != null) {
         cj var3 = new cj(var2.h.s, var2.h.t, var2.h.u);
         if (!(var2.h.t <= 0.0) && var2.f.e(var3)) {
            this.ticksInWorld++;
            if (this.bed == null && this.ticksInWorld <= 60) {
               this.anchor = new aui(var2.h.s, var2.h.t, var2.h.u);
            }

            int var4 = this.bed == null ? 20 : 40;
            if (var1 < this.scannedAt || var1 - this.scannedAt >= var4) {
               this.scannedAt = var1;
               this.refresh(var2);
            }
         }
      }
   }

   private void refresh(ave var1) {
      if (this.bed != null) {
         if (var1.h.e(this.bed.a, this.bed.b, this.bed.c) > 2304.0) {
            return;
         }

         cj var2 = new cj(this.bed.a, this.bed.b, this.bed.c);
         if (!var1.f.e(var2) || var1.f.p(var2).c() == afi.C) {
            return;
         }

         this.bed = null;
      }

      aui var4 = this.scan(var1, this.anchor, 20, 10);
      if (var4 == null) {
         aui var3 = new aui(var1.h.s, var1.h.t, var1.h.u);
         var4 = this.scan(var1, var3, 10, 6);
      }

      this.bed = var4;
   }

   private aui scan(ave var1, aui var2, int var3, int var4) {
      if (var2 == null) {
         return null;
      }

      int var5 = ns.c(var2.a);
      int var6 = ns.c(var2.b);
      int var7 = ns.c(var2.c);
      double var8 = Double.MAX_VALUE;
      aui var10 = null;

      for (int var11 = var5 - var3 >> 4; var11 <= var5 + var3 >> 4; var11++) {
         for (int var12 = var7 - var3 >> 4; var12 <= var7 + var3 >> 4; var12++) {
            amy var13 = var1.f.a(var11, var12);
            if (var13 != null && !var13.f()) {
               int var14 = Math.max(0, var6 - var4);
               int var15 = Math.min(var6 + var4, var13.g() + 15);
               if (var15 >= var14) {
                  int var16 = Math.max(var5 - var3, var11 << 4);
                  int var17 = Math.min(var5 + var3, (var11 << 4) + 15);
                  int var18 = Math.max(var7 - var3, var12 << 4);
                  int var19 = Math.min(var7 + var3, (var12 << 4) + 15);

                  for (int var20 = var16; var20 <= var17; var20++) {
                     for (int var21 = var18; var21 <= var19; var21++) {
                        for (int var22 = var14; var22 <= var15; var22++) {
                           cj var23 = new cj(var20, var22, var21);
                           if (var13.a(var23) == afi.C) {
                              double var24 = var20 + 0.5 - var2.a;
                              double var26 = var22 + 0.5 - var2.b;
                              double var28 = var21 + 0.5 - var2.c;
                              double var30 = var24 * var24 + var26 * var26 + var28 * var28;
                              if (var30 < var8) {
                                 var8 = var30;
                                 var10 = new aui(var20 + 0.5, var22 + 0.5, var21 + 0.5);
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      return var10;
   }
}
