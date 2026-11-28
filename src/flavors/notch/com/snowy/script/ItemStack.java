package com.snowy.script;

import com.snowy.auth.S;
import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;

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
   final zx stack;

   public ItemStack(String var1) {
      this(new zx(itemFor(var1)));
   }

   ItemStack(zx var1) {
      this.stack = var1;
      zw var2 = var1.b();
      Object var3 = zw.e.c(var2);
      String var4 = var3 == null ? S.d("hRUw01y2", 840890860) : var3.toString();
      this.name = var4.startsWith(S.d("S7pyYheQtQqFkv5WS3moqKNXuN0=", 109254018)) ? var4.substring(10) : var4;
      this.type = this.name;
      this.displayName = var1.q();
      this.stackSize = var1.b;
      this.maxStackSize = var1.c();
      this.durability = var1.e() ? var1.h() : 0;
      this.maxDurability = var1.e() ? var1.j() : 0;
      this.isBlock = var2 instanceof yo;
      this.meta = var1.i();
   }

   static ItemStack of(zx var0) {
      return var0 != null && var0.b() != null ? new ItemStack(var0) : null;
   }

   private static zw itemFor(String var0) {
      zw var1 = zw.d(var0.contains(S.d("00U=", -755472701)) ? var0 : S.d("DGy1rp2JkD1NWK/jUkePuaCNq5Q=", -779065242) + var0);
      if (var1 == null) {
         throw new IllegalArgumentException(S.d("Dkhb3GSSy9nOiZyq518xf4jXf/kH/ectB8DoYw==", -1850827341) + var0);
      } else {
         return var1;
      }
   }

   public List<String> getTooltip() {
      ave var1 = ave.A();
      return this.stack.a(var1.h, false);
   }

   public List<Object[]> getEnchantments() {
      ArrayList var1 = new ArrayList();

      for (Entry var3 : ack.a(this.stack).entrySet()) {
         aci var4 = aci.c((Integer)var3.getKey());
         var1.add(new Object[]{var4 == null ? String.valueOf(var3.getKey()) : var4.a(), var3.getValue()});
      }

      return var1;
   }

   @Override
   public String toString() {
      return this.name + S.d("PKWLVw==", 850657022) + this.stackSize;
   }
}
