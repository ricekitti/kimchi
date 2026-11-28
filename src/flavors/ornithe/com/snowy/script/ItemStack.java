package com.snowy.script;

import com.snowy.auth.S;
import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_24720596;
import net.minecraft.unmapped.C_47465897;
import net.minecraft.unmapped.C_71827890;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_98888256;

public class ItemStack {
   public String type;
   public String name;
   public String displayName;
   public int stackSize;
   public int maxStackSize;
   public int durability;
   public int maxDurability;
   public boolean isBlock;
   public int meta;
   final C_88708284 stack;

   public ItemStack(String var1) {
      this(new C_88708284(itemFor(var1)));
   }

   ItemStack(C_88708284 var1) {
      this.stack = var1;
      C_98888256 var2 = var1.m_23235460();
      Object var3 = C_98888256.f_01608225.m_55287479(var2);
      String var4 = var3 == null ? S.d("lu2hZCyE", -1647941312) : var3.toString();
      this.name = var4.startsWith(S.d("/YD/Xrvb0OcqvpKlgA3mwxYhSLc=", 42794259)) ? var4.substring(10) : var4;
      this.type = this.name;
      this.displayName = var1.m_33380262();
      this.stackSize = var1.f_60602012;
      this.maxStackSize = var1.m_02549920();
      this.durability = var1.m_47232453() ? var1.m_30227787() : 0;
      this.maxDurability = var1.m_47232453() ? var1.m_74550539() : 0;
      this.isBlock = var2 instanceof C_71827890;
      this.meta = var1.m_21098843();
   }

   static ItemStack of(C_88708284 var0) {
      return var0 != null && var0.m_23235460() != null ? new ItemStack(var0) : null;
   }

   private static C_98888256 itemFor(String var0) {
      C_98888256 var1 = C_98888256.m_57542431(var0.contains(S.d("tbQ=", 1997710222)) ? var0 : S.d("CRcVg/6aQqbGQxo/Zao6iKjRhIw=", -2130773301) + var0);
      if (var1 == null) {
         throw new IllegalArgumentException(S.d("W/uMLfPOvNpXPnenPefGxxnjHyWTsVvmEu49Wg==", -1134880334) + var0);
      } else {
         return var1;
      }
   }

   public List<String> getTooltip() {
      Minecraft var1 = Minecraft.m_20213497();
      return this.stack.m_01428935(var1.f_28396371, false);
   }

   public List<Object[]> getEnchantments() {
      ArrayList var1 = new ArrayList();

      for (Entry var3 : C_47465897.m_52619287(this.stack).entrySet()) {
         C_24720596 var4 = C_24720596.m_66456092((Integer)var3.getKey());
         var1.add(new Object[]{var4 == null ? String.valueOf(var3.getKey()) : var4.m_27822537(), var3.getValue()});
      }

      return var1;
   }

   @Override
   public String toString() {
      return this.name + S.d("cDwKhQ==", 1676408239) + this.stackSize;
   }
}
