package com.snowy.z;

import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_14917579;
import net.minecraft.unmapped.C_32594356;
import net.minecraft.unmapped.C_45510667;
import net.minecraft.unmapped.C_53524147;
import net.minecraft.unmapped.C_94584382;

public final class Recovered_1k {
   private static final int RESCAN_TICKS = 40;
   private static final int SEARCH_TICKS = 20;
   private static final double VERIFY_RANGE = 48.0;
   private static final int ANCHOR_SETTLE_TICKS = 60;
   private static final int BASE_HORIZONTAL = 20;
   private static final int BASE_VERTICAL = 10;
   private static final int NEAR_HORIZONTAL = 10;
   private static final int NEAR_VERTICAL = 6;
   private C_94584382 anchor;
   private C_94584382 bed;
   private int ticksInWorld;
   private int scannedAt = -9999;

   public void reset() {
      this.anchor = null;
      this.bed = null;
      this.ticksInWorld = 0;
      this.scannedAt = -9999;
   }

   public C_94584382 getBed() {
      return this.bed;
   }

   public boolean hasBed() {
      return this.bed != null;
   }

   public double distanceTo(C_94584382 var1) {
      return this.bed == null ? Double.MAX_VALUE : var1.m_74339345(this.bed);
   }

   public void tick(int var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (var2.f_28396371 != null && var2.f_26407825 != null) {
         C_32594356 var3 = new C_32594356(var2.f_28396371.f_78826675, var2.f_28396371.f_31030949, var2.f_28396371.f_97691941);
         if (!(var2.f_28396371.f_31030949 <= 0.0) && var2.f_26407825.m_09893682(var3)) {
            this.ticksInWorld++;
            if (this.bed == null && this.ticksInWorld <= 60) {
               this.anchor = new C_94584382(var2.f_28396371.f_78826675, var2.f_28396371.f_31030949, var2.f_28396371.f_97691941);
            }

            int var4 = this.bed == null ? 20 : 40;
            if (var1 < this.scannedAt || var1 - this.scannedAt >= var4) {
               this.scannedAt = var1;
               this.refresh(var2);
            }
         }
      }
   }

   private void refresh(Minecraft var1) {
      if (this.bed != null) {
         if (var1.f_28396371.m_84092620(this.bed.f_96140729, this.bed.f_95060918, this.bed.f_88390642) > 2304.0) {
            return;
         }

         C_32594356 var2 = new C_32594356(this.bed.f_96140729, this.bed.f_95060918, this.bed.f_88390642);
         if (!var1.f_26407825.m_09893682(var2) || var1.f_26407825.m_77852500(var2).m_41958956() == C_53524147.f_43394770) {
            return;
         }

         this.bed = null;
      }

      C_94584382 var4 = this.scan(var1, this.anchor, 20, 10);
      if (var4 == null) {
         C_94584382 var3 = new C_94584382(var1.f_28396371.f_78826675, var1.f_28396371.f_31030949, var1.f_28396371.f_97691941);
         var4 = this.scan(var1, var3, 10, 6);
      }

      this.bed = var4;
   }

   private C_94584382 scan(Minecraft var1, C_94584382 var2, int var3, int var4) {
      if (var2 == null) {
         return null;
      }

      int var5 = C_45510667.m_80489169(var2.f_96140729);
      int var6 = C_45510667.m_80489169(var2.f_95060918);
      int var7 = C_45510667.m_80489169(var2.f_88390642);
      double var8 = Double.MAX_VALUE;
      C_94584382 var10 = null;

      for (int var11 = var5 - var3 >> 4; var11 <= var5 + var3 >> 4; var11++) {
         for (int var12 = var7 - var3 >> 4; var12 <= var7 + var3 >> 4; var12++) {
            C_14917579 var13 = var1.f_26407825.m_27928573(var11, var12);
            if (var13 != null && !var13.m_44951106()) {
               int var14 = Math.max(0, var6 - var4);
               int var15 = Math.min(var6 + var4, var13.m_53229737() + 15);
               if (var15 >= var14) {
                  int var16 = Math.max(var5 - var3, var11 << 4);
                  int var17 = Math.min(var5 + var3, (var11 << 4) + 15);
                  int var18 = Math.max(var7 - var3, var12 << 4);
                  int var19 = Math.min(var7 + var3, (var12 << 4) + 15);

                  for (int var20 = var16; var20 <= var17; var20++) {
                     for (int var21 = var18; var21 <= var19; var21++) {
                        for (int var22 = var14; var22 <= var15; var22++) {
                           C_32594356 var23 = new C_32594356(var20, var22, var21);
                           if (var13.m_16393782(var23) == C_53524147.f_43394770) {
                              double var24 = var20 + 0.5 - var2.f_96140729;
                              double var26 = var22 + 0.5 - var2.f_95060918;
                              double var28 = var21 + 0.5 - var2.f_88390642;
                              double var30 = var24 * var24 + var26 * var26 + var28 * var28;
                              if (var30 < var8) {
                                 var8 = var30;
                                 var10 = new C_94584382(var20 + 0.5, var22 + 0.5, var21 + 0.5);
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
