package com.snowy.script;

import fz.a;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.HashSet;

public final class Packets {
   private Packets() {
   }

   static CPacket sent(ff<?> var0) {
      CPacket var1;
      if (var0 instanceof ie) {
         var1 = new C01(((ie)var0).a());
      } else if (var0 instanceof in) {
         in var2 = (in)var0;
         ave var3 = ave.A();
         var1 = new C02(Entity.of(var3.f == null ? null : var2.a(var3.f)), var2.a().name(), Vec3.of(var2.b()));
      } else if (var0 instanceof ip) {
         ip var4 = (ip)var0;
         C03 var10 = new C03(var4.f());
         if (var4.g()) {
            var10.position = new Vec3(var4.a(), var4.b(), var4.c());
         }

         if (var4.h()) {
            var10.yaw = var4.d();
            var10.pitch = var4.e();
         }

         var1 = var10;
      } else if (var0 instanceof ir) {
         ir var5 = (ir)var0;
         var1 = new C07(Vec3.of(var5.a()), var5.c().name(), var5.b() == null ? null : var5.b().name());
      } else if (var0 instanceof ja) {
         ja var6 = (ja)var0;
         boolean var11 = var6.b() == 255;
         var1 = new C08(ItemStack.of(var6.c()), var11 ? null : Vec3.of(var6.a()), var6.b(), new Vec3(var6.d(), var6.e(), var6.f()));
      } else if (var0 instanceof iv) {
         var1 = new C09(((iv)var0).a());
      } else if (var0 instanceof iy) {
         var1 = new C0A();
      } else if (var0 instanceof is) {
         is var7 = (is)var0;
         var1 = new C0B(var7.b().name(), var7.c());
      } else if (var0 instanceof il) {
         var1 = new C0D(intField(var0));
      } else if (var0 instanceof ik) {
         ik var8 = (ik)var0;
         C0E var12 = new C0E(var8.a(), var8.b(), var8.c(), var8.f(), ItemStack.of(var8.e()));
         var12.action = var8.d();
         var1 = var12;
      } else if (var0 instanceof ii) {
         ii var9 = (ii)var0;
         var1 = new C0F(var9.a(), var9.b());
      } else if (var0 instanceof ig) {
         var1 = new C16(((ig)var0).a().name());
      } else {
         var1 = new CPacket();
      }

      var1.name = var0.getClass().getSimpleName();
      var1.original = var0;
      return var1;
   }

   public static SPacket received(ff<?> var0) {
      SPacket var1;
      if (var0 instanceof fy) {
         fy var2 = (fy)var0;
         var1 = new S02(var2.c(), var2.a() == null ? "" : var2.a().d());
      } else if (var0 instanceof hn) {
         hn var7 = (hn)var0;
         var1 = new S04(var7.b(), var7.c(), ItemStack.of(var7.a()));
      } else if (var0 instanceof hp) {
         hp var8 = (hp)var0;
         var1 = new S06(var8.a(), var8.c(), var8.b());
      } else if (var0 instanceof fi) {
         fi var9 = (fi)var0;
         HashSet var3 = new HashSet();

         for (Object var5 : var9.f()) {
            var3.add(var5.toString());
         }

         var1 = new S08(new Vec3(var9.a(), var9.b(), var9.c()), var9.d(), var9.e(), var3);
      } else if (var0 instanceof fq) {
         fq var10 = (fq)var0;
         var1 = new S0B(var10.a(), var10.b());
      } else if (var0 instanceof hm) {
         hm var11 = (hm)var0;
         var1 = new S12(var11.a(), new Vec3(var11.b() / 8000.0, var11.c() / 8000.0, var11.d() / 8000.0));
      } else if (var0 instanceof gi) {
         gi var12 = (gi)var0;
         ave var19 = ave.A();
         pk var22 = var19.f == null ? null : var12.a(var19.f);
         var1 = new S19(var12.a(), var22 == null ? -1 : var22.F());
      } else if (var0 instanceof fz) {
         ArrayList var13 = new ArrayList();

         for (a var6 : ((fz)var0).a()) {
            var13.add(new Block(Vec3.of(var6.a()), var6.c()));
         }

         var1 = new S22(var13);
      } else if (var0 instanceof fv) {
         fv var14 = (fv)var0;
         var1 = new S23(Vec3.of(var14.b()), var14.a());
      } else if (var0 instanceof gk) {
         gk var15 = (gk)var0;
         ArrayList var21 = new ArrayList();

         for (cj var26 : var15.h()) {
            var21.add(Vec3.of(var26));
         }

         var1 = new S27(var15.g(), new Vec3(var15.d(), var15.e(), var15.f()), new Vec3(var15.a(), var15.b(), var15.c()), var21);
      } else if (var0 instanceof gs) {
         gs var16 = (gs)var0;
         var1 = new S29(var16.a(), new Vec3(var16.b(), var16.c(), var16.d()), var16.e(), var16.f());
      } else if (var0 instanceof gf) {
         gf var17 = (gf)var0;
         var1 = new S2F(var17.a(), var17.b(), ItemStack.of(var17.c()));
      } else if (var0 instanceof hv) {
         hv var18 = (hv)var0;
         var1 = new S45(var18.a().name(), var18.b() == null ? "" : var18.b().d(), var18.c(), var18.d(), var18.e());
      } else {
         var1 = new SPacket();
      }

      var1.name = var0.getClass().getSimpleName();
      return var1;
   }

   private static int intField(Object var0) {
      for (Field var4 : var0.getClass().getDeclaredFields()) {
         if (var4.getType() == int.class && !Modifier.isStatic(var4.getModifiers())) {
            try {
               var4.setAccessible(true);
               return var4.getInt(var0);
            } catch (Exception var6) {
               return 0;
            }
         }
      }

      return 0;
   }
}
