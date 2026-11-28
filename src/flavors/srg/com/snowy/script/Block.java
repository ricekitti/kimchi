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
      Minecraft var1 = Minecraft.func_71410_x();
      return var1.field_71441_e == null ? null : var1.field_71441_e.func_180495_p(var0.blockPos());
   }

   public Block(Vec3 var1, IBlockState var2) {
      Minecraft var3 = Minecraft.func_71410_x();
      BlockPos var4 = var1.blockPos();
      this.x = var4.func_177958_n();
      this.y = var4.func_177956_o();
      this.z = var4.func_177952_p();
      net.minecraft.block.Block var5 = var2 == null ? Blocks.field_150350_a : var2.func_177230_c();
      Object var6 = net.minecraft.block.Block.field_149771_c.func_177774_c(var5);
      String var7 = var6 == null ? S.d("a5o3hkVY", 851653682) : var6.toString();
      this.type = var7.startsWith(S.d("eofx/rR8GFmqBg2PNRcZ5u0LN0k=", -682571758)) ? var7.substring(10) : var7;
      this.name = var5.func_149732_F();
      this.variant = var2 == null ? 0 : var5.func_176201_c(var2);
      if (var3.field_71441_e != null) {
         var5.func_180654_a(var3.field_71441_e, var4);
      }

      this.width = var5.func_149753_y() - var5.func_149704_x();
      this.height = var5.func_149669_A() - var5.func_149665_z();
      this.length = var5.func_149693_C() - var5.func_149706_B();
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
      return this.type + S.d("DIBCmOZdzKk=", 1408091632) + (int)this.x + S.d("FRyKUA==", -457335668) + (int)this.y + S.d("xoq8OQ==", -1804550126) + (int)this.z;
   }
}
