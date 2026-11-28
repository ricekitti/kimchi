package com.snowy.script;

import com.snowy.auth.S;
import net.minecraft.block.BlockAnvil;
import net.minecraft.block.BlockBed;
import net.minecraft.block.BlockButton;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockLever;
import net.minecraft.block.BlockNote;
import net.minecraft.block.BlockTrapDoor;
import net.minecraft.block.BlockWorkbench;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;

public class Block {
   public String type;
   public String name;
   public boolean interactable;
   public int variant;
   public double height;
   public double width;
   public double length;
   public double x;
   public double y;
   public double z;

   public Block(int var1, int var2, int var3) {
      this(new Vec3(var1, var2, var3));
   }

   public Block(Vec3 var1) {
      this(var1, worldState(var1));
   }

   private static IBlockState worldState(Vec3 var0) {
      Minecraft var1 = Minecraft.getMinecraft();
      return var1.theWorld == null ? null : var1.theWorld.getBlockState(var0.blockPos());
   }

   public Block(Vec3 var1, IBlockState var2) {
      Minecraft var3 = Minecraft.getMinecraft();
      BlockPos var4 = var1.blockPos();
      this.x = var4.getX();
      this.y = var4.getY();
      this.z = var4.getZ();
      net.minecraft.block.Block var5 = var2 == null ? Blocks.air : var2.getBlock();
      Object var6 = net.minecraft.block.Block.blockRegistry.getNameForObject(var5);
      String var7 = var6 == null ? S.d("Rh9cCsag", 1704325055) : var6.toString();
      this.type = var7.startsWith(S.d("AAosL/nXciy8uTafdhNh4PKgJLg=", 1656782815)) ? var7.substring(10) : var7;
      this.name = var5.getLocalizedName();
      this.variant = var2 == null ? 0 : var5.getMetaFromState(var2);
      if (var3.theWorld != null) {
         var5.setBlockBoundsBasedOnState(var3.theWorld, var4);
      }

      this.width = var5.getBlockBoundsMaxX() - var5.getBlockBoundsMinX();
      this.height = var5.getBlockBoundsMaxY() - var5.getBlockBoundsMinY();
      this.length = var5.getBlockBoundsMaxZ() - var5.getBlockBoundsMinZ();
      this.interactable = var5 instanceof BlockContainer
         || var5 instanceof BlockDoor
         || var5 instanceof BlockTrapDoor
         || var5 instanceof BlockFenceGate
         || var5 instanceof BlockButton
         || var5 instanceof BlockLever
         || var5 instanceof BlockWorkbench
         || var5 instanceof BlockBed
         || var5 instanceof BlockAnvil
         || var5 instanceof BlockNote;
   }

   public Block(String var1) {
      this.type = var1;
      this.name = var1;
   }

   @Override
   public String toString() {
      return this.type + S.d("U1jrSDwbEkg=", -1790473814) + (int)this.x + S.d("ZaL/sQ==", 1486363619) + (int)this.y + S.d("nav9cg==", 276431634) + (int)this.z;
   }
}
