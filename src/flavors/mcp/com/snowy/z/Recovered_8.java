package com.snowy.z;

import net.minecraft.client.Minecraft;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.world.chunk.Chunk;

public final class Recovered_8 {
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
      return this.bed == null ? Double.MAX_VALUE : var1.distanceTo(this.bed);
   }

   public void tick(int var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (var2.thePlayer != null && var2.theWorld != null) {
         BlockPos var3 = new BlockPos(var2.thePlayer.posX, var2.thePlayer.posY, var2.thePlayer.posZ);
         if (!(var2.thePlayer.posY <= 0.0) && var2.theWorld.isBlockLoaded(var3)) {
            this.ticksInWorld++;
            if (this.bed == null && this.ticksInWorld <= 60) {
               this.anchor = new Vec3(var2.thePlayer.posX, var2.thePlayer.posY, var2.thePlayer.posZ);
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
         if (var1.thePlayer.getDistanceSq(this.bed.xCoord, this.bed.yCoord, this.bed.zCoord) > 2304.0) {
            return;
         }

         BlockPos var2 = new BlockPos(this.bed.xCoord, this.bed.yCoord, this.bed.zCoord);
         if (!var1.theWorld.isBlockLoaded(var2) || var1.theWorld.getBlockState(var2).getBlock() == Blocks.bed) {
            return;
         }

         this.bed = null;
      }

      Vec3 var4 = this.scan(var1, this.anchor, 20, 10);
      if (var4 == null) {
         Vec3 var3 = new Vec3(var1.thePlayer.posX, var1.thePlayer.posY, var1.thePlayer.posZ);
         var4 = this.scan(var1, var3, 10, 6);
      }

      this.bed = var4;
   }

   private Vec3 scan(Minecraft var1, Vec3 var2, int var3, int var4) {
      if (var2 == null) {
         return null;
      }

      int var5 = MathHelper.floor_double(var2.xCoord);
      int var6 = MathHelper.floor_double(var2.yCoord);
      int var7 = MathHelper.floor_double(var2.zCoord);
      double var8 = Double.MAX_VALUE;
      Vec3 var10 = null;

      for (int var11 = var5 - var3 >> 4; var11 <= var5 + var3 >> 4; var11++) {
         for (int var12 = var7 - var3 >> 4; var12 <= var7 + var3 >> 4; var12++) {
            Chunk var13 = var1.theWorld.getChunkFromChunkCoords(var11, var12);
            if (var13 != null && !var13.isEmpty()) {
               int var14 = Math.max(0, var6 - var4);
               int var15 = Math.min(var6 + var4, var13.getTopFilledSegment() + 15);
               if (var15 >= var14) {
                  int var16 = Math.max(var5 - var3, var11 << 4);
                  int var17 = Math.min(var5 + var3, (var11 << 4) + 15);
                  int var18 = Math.max(var7 - var3, var12 << 4);
                  int var19 = Math.min(var7 + var3, (var12 << 4) + 15);

                  for (int var20 = var16; var20 <= var17; var20++) {
                     for (int var21 = var18; var21 <= var19; var21++) {
                        for (int var22 = var14; var22 <= var15; var22++) {
                           BlockPos var23 = new BlockPos(var20, var22, var21);
                           if (var13.getBlock(var23) == Blocks.bed) {
                              double var24 = var20 + 0.5 - var2.xCoord;
                              double var26 = var22 + 0.5 - var2.yCoord;
                              double var28 = var21 + 0.5 - var2.zCoord;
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
