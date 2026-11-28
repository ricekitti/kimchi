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

public final class Recovered_1g {
   static final double[] POINTS = new double[]{0.5, 0.3, 0.7, 0.15, 0.85};

   private Recovered_1g() {
   }

   public static boolean building(ItemStack var0) {
      if (var0 != null && var0.field_77994_a > 0 && var0.func_77973_b() instanceof ItemBlock) {
         Block var1 = ((ItemBlock)var0.func_77973_b()).func_179223_d();
         return var1.func_149686_d()
            && var1.func_149688_o().func_76220_a()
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
         ItemStack var3 = var0.field_71071_by.field_70462_a[var2];
         if (building(var3)) {
            var1 += var3.field_77994_a;
         }
      }

      return var1;
   }

   public static int cheapestSlot(EntityPlayerSP var0) {
      int var1 = -1;
      int var2 = Integer.MAX_VALUE;

      for (int var3 = 0; var3 < 9; var3++) {
         ItemStack var4 = var0.field_71071_by.field_70462_a[var3];
         if (building(var4)) {
            int var5 = cost(((ItemBlock)var4.func_77973_b()).func_179223_d());
            if (var5 < var2 || var5 == var2 && var4.field_77994_a > var0.field_71071_by.field_70462_a[var1].field_77994_a) {
               var1 = var3;
               var2 = var5;
            }
         }
      }

      return var1;
   }

   private static int cost(Block var0) {
      if (var0 == Blocks.field_150325_L) {
         return 0;
      } else if (var0 == Blocks.field_150405_ch || var0 == Blocks.field_150406_ce) {
         return 1;
      } else if (var0 != Blocks.field_150344_f && var0 != Blocks.field_150364_r && var0 != Blocks.field_150363_s) {
         return var0 == Blocks.field_150343_Z ? 4 : 3;
      } else {
         return 2;
      }
   }

   public static int biggestSlot(EntityPlayerSP var0) {
      int var1 = -1;

      for (int var2 = 0; var2 < 9; var2++) {
         ItemStack var3 = var0.field_71071_by.field_70462_a[var2];
         if (building(var3) && (var1 < 0 || var3.field_77994_a > var0.field_71071_by.field_70462_a[var1].field_77994_a)) {
            var1 = var2;
         }
      }

      return var1;
   }

   public static boolean open(Minecraft var0, BlockPos var1) {
      Block var2 = var0.field_71441_e.func_180495_p(var1).func_177230_c();
      return !(var2 instanceof BlockLiquid) && (var2.func_149688_o() == Material.field_151579_a || var2.func_176200_f(var0.field_71441_e, var1));
   }

   public static boolean support(Minecraft var0, BlockPos var1) {
      Block var2 = var0.field_71441_e.func_180495_p(var1).func_177230_c();
      return var2.func_149688_o() != Material.field_151579_a
         && !var2.func_176200_f(var0.field_71441_e, var1)
         && !(var2 instanceof BlockLiquid)
         && !interactive(var2);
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
      double var6 = var0.func_177958_n() + 0.5 + var1.func_82601_c() * 0.5;
      double var8 = var0.func_177956_o() + 0.5 + var1.func_96559_d() * 0.5;
      double var10 = var0.func_177952_p() + 0.5 + var1.func_82599_e() * 0.5;
      switch (var1) {
         case UP:
         case DOWN:
            var6 = var0.func_177958_n() + var2;
            var10 = var0.func_177952_p() + var4;
            break;
         case EAST:
         case WEST:
            var8 = var0.func_177956_o() + var2;
            var10 = var0.func_177952_p() + var4;
            break;
         default:
            var6 = var0.func_177958_n() + var2;
            var8 = var0.func_177956_o() + var4;
      }

      return new Vec3(var6, var8, var10);
   }

   static MovingObjectPosition trace(Minecraft var0, Vec3 var1, float var2, float var3, double var4) {
      float var6 = MathHelper.func_76134_b(-var2 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var7 = MathHelper.func_76126_a(-var2 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var8 = -MathHelper.func_76134_b(-var3 * (float) (Math.PI / 180.0));
      float var9 = MathHelper.func_76126_a(-var3 * (float) (Math.PI / 180.0));
      Vec3 var10 = var1.func_72441_c(var7 * var8 * var4, var9 * var4, var6 * var8 * var4);
      return var0.field_71441_e.func_147447_a(var1, var10, false, false, false);
   }

   static boolean hits(MovingObjectPosition var0, BlockPos var1, EnumFacing var2) {
      return var0 != null && var0.field_72313_a == MovingObjectType.BLOCK && var1.equals(var0.func_178782_a()) && var0.field_178784_b == var2;
   }

   public static AxisAlignedBB nextBox(EntityPlayerSP var0) {
      float var1 = var0.field_71158_b.field_78902_a * 0.98F;
      float var2 = var0.field_71158_b.field_78900_b * 0.98F;
      if (var0.func_71039_bw() && var0.field_70154_o == null) {
         var1 *= 0.2F;
         var2 *= 0.2F;
      }

      float var3;
      if (var0.field_70122_E) {
         BlockPos var4 = new BlockPos(
            MathHelper.func_76128_c(var0.field_70165_t),
            MathHelper.func_76128_c(var0.func_174813_aQ().field_72338_b) - 1,
            MathHelper.func_76128_c(var0.field_70161_v)
         );
         float var5 = var0.field_70170_p.func_180495_p(var4).func_177230_c().field_149765_K * 0.91F;
         var3 = var0.func_70689_ay() * (0.16277136F / (var5 * var5 * var5));
      } else {
         var3 = var0.field_70747_aH;
      }

      double var15 = var0.field_70159_w;
      double var6 = var0.field_70179_y;
      float var8 = var1 * var1 + var2 * var2;
      if (var8 >= 1.0E-4F) {
         var8 = Math.max(1.0F, MathHelper.func_76129_c(var8));
         var1 *= var3 / var8;
         var2 *= var3 / var8;
         float var9 = var0.field_70177_z * (float) Math.PI / 180.0F;
         var15 += var1 * MathHelper.func_76134_b(var9) - var2 * MathHelper.func_76126_a(var9);
         var6 += var2 * MathHelper.func_76134_b(var9) + var1 * MathHelper.func_76126_a(var9);
      }

      AxisAlignedBB var17 = var0.func_174813_aQ();
      List var10 = var0.field_70170_p.func_72945_a(var0, var17.func_72321_a(var15, 0.0, var6));

      for (AxisAlignedBB var12 : var10) {
         var15 = var12.func_72316_a(var17, var15);
      }

      var17 = var17.func_72317_d(var15, 0.0, 0.0);

      for (AxisAlignedBB var20 : var10) {
         var6 = var20.func_72322_c(var17, var6);
      }

      return var17.func_72317_d(0.0, 0.0, var6);
   }

   public static double pastEdge(EntityPlayerSP var0, AxisAlignedBB var1) {
      AxisAlignedBB var2 = new AxisAlignedBB(
         var1.field_72340_a, var1.field_72338_b - 0.01, var1.field_72339_c, var1.field_72336_d, var1.field_72338_b, var1.field_72334_f
      );
      List var3 = var0.field_70170_p.func_72945_a(var0, var2);
      if (var3.isEmpty()) {
         return Double.NaN;
      }

      double var4 = (var1.field_72340_a + var1.field_72336_d) / 2.0;
      double var6 = (var1.field_72339_c + var1.field_72334_f) / 2.0;
      double var8 = Double.POSITIVE_INFINITY;

      for (AxisAlignedBB var11 : var3) {
         double var12 = var4 < var11.field_72340_a ? var11.field_72340_a - var4 : (var4 > var11.field_72336_d ? var4 - var11.field_72336_d : 0.0);
         double var14 = var6 < var11.field_72339_c ? var11.field_72339_c - var6 : (var6 > var11.field_72334_f ? var6 - var11.field_72334_f : 0.0);
         var8 = Math.min(var8, Math.max(var12, var14));
      }

      return var8;
   }
}
