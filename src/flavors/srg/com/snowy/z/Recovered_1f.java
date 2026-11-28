package com.snowy.z;

import net.minecraft.client.Minecraft;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.world.chunk.Chunk;

public final class Recovered_1f {
   private static final int RESCAN_TICKS = 40;
   private static final int SEARCH_TICKS = 20;
   private static final double VERIFY_RANGE = 48.0;
   private static final int ANCHOR_SETTLE_TICKS = 60;
   private static final int BASE_HORIZONTAL = 20;
   private static final int BASE_VERTICAL = 10;
   private static final int NEAR_HORIZONTAL = 10;
   private static final int NEAR_VERTICAL = 6;
   private Vec3 anchor;
   private Vec3 bed;
   private int ticksInWorld;
   private int scannedAt = -9999;

   public void reset() {
      this.anchor = null;
      this.bed = null;
      this.ticksInWorld = 0;
      this.scannedAt = -9999;
   }

   public Vec3 getBed() {
      return this.bed;
   }

   public boolean hasBed() {
      return this.bed != null;
   }

   public double distanceTo(Vec3 var1) {
      return this.bed == null ? Double.MAX_VALUE : var1.func_72438_d(this.bed);
   }

   public void tick(int var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var2.field_71439_g != null && var2.field_71441_e != null) {
         BlockPos var3 = new BlockPos(var2.field_71439_g.field_70165_t, var2.field_71439_g.field_70163_u, var2.field_71439_g.field_70161_v);
         if (!(var2.field_71439_g.field_70163_u <= 0.0) && var2.field_71441_e.func_175667_e(var3)) {
            this.ticksInWorld++;
            if (this.bed == null && this.ticksInWorld <= 60) {
               this.anchor = new Vec3(var2.field_71439_g.field_70165_t, var2.field_71439_g.field_70163_u, var2.field_71439_g.field_70161_v);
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
         if (var1.field_71439_g.func_70092_e(this.bed.field_72450_a, this.bed.field_72448_b, this.bed.field_72449_c) > 2304.0) {
            return;
         }

         BlockPos var2 = new BlockPos(this.bed.field_72450_a, this.bed.field_72448_b, this.bed.field_72449_c);
         if (!var1.field_71441_e.func_175667_e(var2) || var1.field_71441_e.func_180495_p(var2).func_177230_c() == Blocks.field_150324_C) {
            return;
         }

         this.bed = null;
      }

      Vec3 var4 = this.scan(var1, this.anchor, 20, 10);
      if (var4 == null) {
         Vec3 var3 = new Vec3(var1.field_71439_g.field_70165_t, var1.field_71439_g.field_70163_u, var1.field_71439_g.field_70161_v);
         var4 = this.scan(var1, var3, 10, 6);
      }

      this.bed = var4;
   }

   private Vec3 scan(Minecraft var1, Vec3 var2, int var3, int var4) {
      if (var2 == null) {
         return null;
      }

      int var5 = MathHelper.func_76128_c(var2.field_72450_a);
      int var6 = MathHelper.func_76128_c(var2.field_72448_b);
      int var7 = MathHelper.func_76128_c(var2.field_72449_c);
      double var8 = Double.MAX_VALUE;
      Vec3 var10 = null;

      for (int var11 = var5 - var3 >> 4; var11 <= var5 + var3 >> 4; var11++) {
         for (int var12 = var7 - var3 >> 4; var12 <= var7 + var3 >> 4; var12++) {
            Chunk var13 = var1.field_71441_e.func_72964_e(var11, var12);
            if (var13 != null && !var13.func_76621_g()) {
               int var14 = Math.max(0, var6 - var4);
               int var15 = Math.min(var6 + var4, var13.func_76625_h() + 15);
               if (var15 >= var14) {
                  int var16 = Math.max(var5 - var3, var11 << 4);
                  int var17 = Math.min(var5 + var3, (var11 << 4) + 15);
                  int var18 = Math.max(var7 - var3, var12 << 4);
                  int var19 = Math.min(var7 + var3, (var12 << 4) + 15);

                  for (int var20 = var16; var20 <= var17; var20++) {
                     for (int var21 = var18; var21 <= var19; var21++) {
                        for (int var22 = var14; var22 <= var15; var22++) {
                           BlockPos var23 = new BlockPos(var20, var22, var21);
                           if (var13.func_177428_a(var23) == Blocks.field_150324_C) {
                              double var24 = var20 + 0.5 - var2.field_72450_a;
                              double var26 = var22 + 0.5 - var2.field_72448_b;
                              double var28 = var21 + 0.5 - var2.field_72449_c;
                              double var30 = var24 * var24 + var26 * var26 + var28 * var28;
                              if (var30 < var8) {
                                 var8 = var30;
                                 var10 = new Vec3(var20 + 0.5, var22 + 0.5, var21 + 0.5);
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
