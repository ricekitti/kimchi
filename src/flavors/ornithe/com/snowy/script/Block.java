package com.snowy.script;

import com.snowy.auth.S;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_03839261;
import net.minecraft.unmapped.C_15815210;
import net.minecraft.unmapped.C_19120995;
import net.minecraft.unmapped.C_23969718;
import net.minecraft.unmapped.C_32594356;
import net.minecraft.unmapped.C_41649100;
import net.minecraft.unmapped.C_53524147;
import net.minecraft.unmapped.C_62418920;
import net.minecraft.unmapped.C_66522575;
import net.minecraft.unmapped.C_69835601;
import net.minecraft.unmapped.C_70629407;
import net.minecraft.unmapped.C_73452336;
import net.minecraft.unmapped.C_75957563;
import net.minecraft.unmapped.C_81592558;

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

   private static C_15815210 worldState(Vec3 var0) {
      Minecraft var1 = Minecraft.m_20213497();
      return var1.f_26407825 == null ? null : var1.f_26407825.m_77852500(var0.blockPos());
   }

   public Block(Vec3 var1, C_15815210 var2) {
      Minecraft var3 = Minecraft.m_20213497();
      C_32594356 var4 = var1.blockPos();
      this.x = var4.m_32364273();
      this.y = var4.m_62825721();
      this.z = var4.m_23514936();
      C_81592558 var5 = var2 == null ? C_53524147.f_11276734 : var2.m_41958956();
      Object var6 = C_81592558.f_83036452.m_55287479(var5);
      String var7 = var6 == null ? S.d("eB5sS1sO", 1288964440) : var6.toString();
      this.type = var7.startsWith(S.d("llvpNXTV9ug3Ol+jCeoR7VBCNNY=", -332791360)) ? var7.substring(10) : var7;
      this.name = var5.m_72526337();
      this.variant = var2 == null ? 0 : var5.m_14593609(var2);
      if (var3.f_26407825 != null) {
         var5.m_98737217(var3.f_26407825, var4);
      }

      this.width = var5.m_00876361() - var5.m_48635736();
      this.height = var5.m_34246495() - var5.m_87001552();
      this.length = var5.m_61749209() - var5.m_31019677();
      this.interactable = var5 instanceof C_73452336
         || var5 instanceof C_23969718
         || var5 instanceof C_69835601
         || var5 instanceof C_19120995
         || var5 instanceof C_66522575
         || var5 instanceof C_03839261
         || var5 instanceof C_70629407
         || var5 instanceof C_75957563
         || var5 instanceof C_41649100
         || var5 instanceof C_62418920;
   }

   public Block(String var1) {
      this.type = var1;
      this.name = var1;
   }

   @Override
   public String toString() {
      return this.type + S.d("lcNClp9ZgXk=", 1859859183) + (int)this.x + S.d("idsLzQ==", 439443609) + (int)this.y + S.d("IYAOjQ==", -1314351158) + (int)this.z;
   }
}
