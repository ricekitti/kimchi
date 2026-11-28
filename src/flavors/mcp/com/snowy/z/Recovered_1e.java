package com.snowy.z;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAnvil;
import net.minecraft.block.BlockBed;
import net.minecraft.block.BlockButton;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.BlockFalling;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockLever;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.BlockTNT;
import net.minecraft.block.BlockTrapDoor;
import net.minecraft.block.BlockWorkbench;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;

public final class Recovered_1e {
   static final double[] POINTS = new double[]{0.5, 0.3, 0.7, 0.15, 0.85};

   private Recovered_1e() {
   }

   public static boolean building(ItemStack var0) {
      if (var0 != null && var0.stackSize > 0 && var0.getItem() instanceof ItemBlock) {
         Block var1 = ((ItemBlock)var0.getItem()).getBlock();
         return var1.isFullCube()
            && var1.getMaterial().isSolid()
            && !(var1 instanceof BlockTNT)
            && !(var1 instanceof BlockFalling)
            && !(var1 instanceof BlockContainer)
            && !(var1 instanceof BlockWorkbench);
      } else {
         return false;
      }
   }

   public static int count(EntityPlayerSP var0) {
      int var1 = 0;

      for (int var2 = 0; var2 < 9; var2++) {
         ItemStack var3 = var0.inventory.mainInventory[var2];
         if (building(var3)) {
            var1 += var3.stackSize;
         }
      }

      return var1;
   }

   public static int cheapestSlot(EntityPlayerSP var0) {
      int var1 = -1;
      int var2 = Integer.MAX_VALUE;

      for (int var3 = 0; var3 < 9; var3++) {
         ItemStack var4 = var0.inventory.mainInventory[var3];
         if (building(var4)) {
            int var5 = cost(((ItemBlock)var4.getItem()).getBlock());
            if (var5 < var2 || var5 == var2 && var4.stackSize > var0.inventory.mainInventory[var1].stackSize) {
               var1 = var3;
               var2 = var5;
            }
         }
      }

      return var1;
   }

   private static int cost(Block var0) {
      if (var0 == Blocks.wool) {
         return 0;
      } else if (var0 == Blocks.hardened_clay || var0 == Blocks.stained_hardened_clay) {
         return 1;
      } else if (var0 != Blocks.planks && var0 != Blocks.log && var0 != Blocks.log2) {
         return var0 == Blocks.obsidian ? 4 : 3;
      } else {
         return 2;
      }
   }

   public static int biggestSlot(EntityPlayerSP var0) {
      int var1 = -1;

      for (int var2 = 0; var2 < 9; var2++) {
         ItemStack var3 = var0.inventory.mainInventory[var2];
         if (building(var3) && (var1 < 0 || var3.stackSize > var0.inventory.mainInventory[var1].stackSize)) {
            var1 = var2;
         }
      }

      return var1;
   }

   public static boolean open(Minecraft var0, BlockPos var1) {
      Block var2 = var0.theWorld.getBlockState(var1).getBlock();
      return !(var2 instanceof BlockLiquid) && (var2.getMaterial() == Material.air || var2.isReplaceable(var0.theWorld, var1));
   }

   public static boolean support(Minecraft var0, BlockPos var1) {
      Block var2 = var0.theWorld.getBlockState(var1).getBlock();
      return var2.getMaterial() != Material.air && !var2.isReplaceable(var0.theWorld, var1) && !(var2 instanceof BlockLiquid) && !interactive(var2);
   }

   static boolean interactive(Block var0) {
      return var0 instanceof BlockContainer
         || var0 instanceof BlockWorkbench
         || var0 instanceof BlockBed
         || var0 instanceof BlockDoor
         || var0 instanceof BlockTrapDoor
         || var0 instanceof BlockFenceGate
         || var0 instanceof BlockButton
         || var0 instanceof BlockLever
         || var0 instanceof BlockAnvil;
   }

   static Vec3 facePoint(BlockPos var0, EnumFacing var1, double var2, double var4) {
      double var6 = var0.getX() + 0.5 + var1.getFrontOffsetX() * 0.5;
      double var8 = var0.getY() + 0.5 + var1.getFrontOffsetY() * 0.5;
      double var10 = var0.getZ() + 0.5 + var1.getFrontOffsetZ() * 0.5;
      switch (var1) {
         case UP:
         case DOWN:
            var6 = var0.getX() + var2;
            var10 = var0.getZ() + var4;
            break;
         case EAST:
         case WEST:
            var8 = var0.getY() + var2;
            var10 = var0.getZ() + var4;
            break;
         default:
            var6 = var0.getX() + var2;
            var8 = var0.getY() + var4;
      }

      return new Vec3(var6, var8, var10);
   }

   static MovingObjectPosition trace(Minecraft var0, Vec3 var1, float var2, float var3, double var4) {
      float var6 = MathHelper.cos(-var2 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var7 = MathHelper.sin(-var2 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var8 = -MathHelper.cos(-var3 * (float) (Math.PI / 180.0));
      float var9 = MathHelper.sin(-var3 * (float) (Math.PI / 180.0));
      Vec3 var10 = var1.addVector(var7 * var8 * var4, var9 * var4, var6 * var8 * var4);
      return var0.theWorld.rayTraceBlocks(var1, var10, false, false, false);
   }

   static boolean hits(MovingObjectPosition var0, BlockPos var1, EnumFacing var2) {
      return var0 != null && var0.typeOfHit == MovingObjectType.BLOCK && var1.equals(var0.getBlockPos()) && var0.sideHit == var2;
   }

   public static AxisAlignedBB nextBox(EntityPlayerSP var0) {
      float var1 = var0.movementInput.moveStrafe * 0.98F;
      float var2 = var0.movementInput.moveForward * 0.98F;
      if (var0.isUsingItem() && var0.ridingEntity == null) {
         var1 *= 0.2F;
         var2 *= 0.2F;
      }

      float var3;
      if (var0.onGround) {
         BlockPos var4 = new BlockPos(
            MathHelper.floor_double(var0.posX), MathHelper.floor_double(var0.getEntityBoundingBox().minY) - 1, MathHelper.floor_double(var0.posZ)
         );
         float var5 = var0.worldObj.getBlockState(var4).getBlock().slipperiness * 0.91F;
         var3 = var0.getAIMoveSpeed() * (0.16277136F / (var5 * var5 * var5));
      } else {
         var3 = var0.jumpMovementFactor;
      }

      double var15 = var0.motionX;
      double var6 = var0.motionZ;
      float var8 = var1 * var1 + var2 * var2;
      if (var8 >= 1.0E-4F) {
         var8 = Math.max(1.0F, MathHelper.sqrt_float(var8));
         var1 *= var3 / var8;
         var2 *= var3 / var8;
         float var9 = var0.rotationYaw * (float) Math.PI / 180.0F;
         var15 += var1 * MathHelper.cos(var9) - var2 * MathHelper.sin(var9);
         var6 += var2 * MathHelper.cos(var9) + var1 * MathHelper.sin(var9);
      }

      AxisAlignedBB var17 = var0.getEntityBoundingBox();
      List var10 = var0.worldObj.getCollidingBoundingBoxes(var0, var17.addCoord(var15, 0.0, var6));

      for (AxisAlignedBB var12 : var10) {
         var15 = var12.calculateXOffset(var17, var15);
      }

      var17 = var17.offset(var15, 0.0, 0.0);

      for (AxisAlignedBB var20 : var10) {
         var6 = var20.calculateZOffset(var17, var6);
      }

      return var17.offset(0.0, 0.0, var6);
   }

   public static double pastEdge(EntityPlayerSP var0, AxisAlignedBB var1) {
      AxisAlignedBB var2 = new AxisAlignedBB(var1.minX, var1.minY - 0.01, var1.minZ, var1.maxX, var1.minY, var1.maxZ);
      List var3 = var0.worldObj.getCollidingBoundingBoxes(var0, var2);
      if (var3.isEmpty()) {
         return Double.NaN;
      }

      double var4 = (var1.minX + var1.maxX) / 2.0;
      double var6 = (var1.minZ + var1.maxZ) / 2.0;
      double var8 = Double.POSITIVE_INFINITY;

      for (AxisAlignedBB var11 : var3) {
         double var12 = var4 < var11.minX ? var11.minX - var4 : (var4 > var11.maxX ? var4 - var11.maxX : 0.0);
         double var14 = var6 < var11.minZ ? var11.minZ - var6 : (var6 > var11.maxZ ? var6 - var11.maxZ : 0.0);
         var8 = Math.min(var8, Math.max(var12, var14));
      }

      return var8;
   }
}
