package com.snowy.script;

import com.snowy.auth.S;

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

   private static alz worldState(Vec3 var0) {
      ave var1 = ave.A();
      return var1.f == null ? null : var1.f.p(var0.blockPos());
   }

   public Block(Vec3 var1, alz var2) {
      ave var3 = ave.A();
      cj var4 = var1.blockPos();
      this.x = var4.n();
      this.y = var4.o();
      this.z = var4.p();
      afh var5 = var2 == null ? afi.a : var2.c();
      Object var6 = afh.c.c(var5);
      String var7 = var6 == null ? S.d("KIpOwj73", -386636003) : var6.toString();
      this.type = var7.startsWith(S.d("iRdi3CU5CXtdxSMAxEjqQ7i6DnY=", -2045420823)) ? var7.substring(10) : var7;
      this.name = var5.f();
      this.variant = var2 == null ? 0 : var5.c(var2);
      if (var3.f != null) {
         var5.a(var3.f, var4);
      }

      this.width = var5.C() - var5.B();
      this.height = var5.E() - var5.D();
      this.length = var5.G() - var5.F();
      this.interactable = var5 instanceof afc
         || var5 instanceof agh
         || var5 instanceof akh
         || var5 instanceof agu
         || var5 instanceof afn
         || var5 instanceof ahu
         || var5 instanceof afy
         || var5 instanceof afg
         || var5 instanceof aez
         || var5 instanceof aii;
   }

   public Block(String var1) {
      this.type = var1;
      this.name = var1;
   }

   @Override
   public String toString() {
      return this.type + S.d("rf3tR5K8INk=", -117401134) + (int)this.x + S.d("Zu0ivw==", -571631783) + (int)this.y + S.d("C5AGdg==", -799623800) + (int)this.z;
   }
}
