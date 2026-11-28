package com.snowy.util;

public final class BufferPackets {
   private BufferPackets() {
   }

   public static boolean isConnection(ff<?> var0) {
      return var0 instanceof gn || var0 instanceof hd;
   }

   public static boolean isChat(ff<?> var0) {
      return var0 instanceof fy || var0 instanceof hv;
   }

   public static boolean isBlockChange(ff<?> var0) {
      return var0 instanceof go
         || var0 instanceof fz
         || var0 instanceof fv
         || var0 instanceof fu
         || var0 instanceof fs
         || var0 instanceof gp
         || var0 instanceof gq
         || var0 instanceof ft
         || var0 instanceof hw;
   }

   public static boolean isHealth(ff<?> var0) {
      return var0 instanceof hp || var0 instanceof hk || var0 instanceof ib || var0 instanceof hc || var0 instanceof ia || var0 instanceof gi;
   }

   public static boolean isEntity(ff<?> var0) {
      if (var0 instanceof hm) {
         bew var1 = ave.A().h;
         return var1 == null || ((hm)var0).a() != var1.F();
      } else {
         return var0 instanceof fp
            || var0 instanceof fn
            || var0 instanceof fk
            || var0 instanceof fo
            || var0 instanceof fl
            || var0 instanceof fm
            || var0 instanceof hb
            || var0 instanceof gv
            || var0 instanceof hz
            || var0 instanceof hf
            || var0 instanceof fq
            || var0 instanceof ha
            || var0 instanceof hl
            || var0 instanceof hk
            || var0 instanceof hn
            || var0 instanceof ib
            || var0 instanceof hc
            || var0 instanceof ia
            || var0 instanceof gi
            || var0 instanceof hy;
      }
   }

   public static boolean isScoreboard(ff<?> var0) {
      return var0 instanceof hq || var0 instanceof hs || var0 instanceof hj || var0 instanceof hr || var0 instanceof gz || var0 instanceof hx;
   }

   public static boolean isSound(ff<?> var0) {
      return var0 instanceof gs || var0 instanceof gq;
   }

   public static boolean isAnyTracked(ff<?> var0) {
      return isChat(var0) || isBlockChange(var0) || isHealth(var0) || isEntity(var0) || isScoreboard(var0) || isSound(var0);
   }

   public static boolean isLive(ff<?> var0) {
      return var0 instanceof gn
         || var0 instanceof gh
         || var0 instanceof hd
         || var0 instanceof gl
         || var0 instanceof hp
         || var0 instanceof ho
         || var0 instanceof he
         || var0 instanceof gm
         || var0 instanceof hu
         || var0 instanceof fy
         || var0 instanceof hv
         || var0 instanceof gs
         || var0 instanceof gq
         || var0 instanceof gr
         || var0 instanceof gi
         || var0 instanceof hn
         || var0 instanceof fq
         || var0 instanceof hy
         || var0 instanceof ib
         || var0 instanceof hc
         || var0 instanceof gz
         || var0 instanceof hq
         || var0 instanceof hs
         || var0 instanceof hj
         || var0 instanceof hr
         || var0 instanceof hx
         || var0 instanceof hg
         || var0 instanceof gu
         || var0 instanceof hw
         || var0 instanceof fr
         || var0 instanceof fw
         || var0 instanceof gy
         || var0 instanceof fm;
   }

   public static boolean isSelfKnockback(ff<?> var0) {
      if (!(var0 instanceof hm)) {
         return false;
      }

      hm var1 = (hm)var0;
      bew var2 = ave.A().h;
      return var2 != null && var1.a() == var2.F() && (var1.b() != 0 || var1.c() != 0 || var1.d() != 0) && !Knockback.isEnvironmental(var1);
   }

   public static boolean isSignificantExplosion(ff<?> var0) {
      if (!(var0 instanceof gk)) {
         return false;
      }

      gk var1 = (gk)var0;
      double var2 = var1.a();
      double var4 = var1.b();
      double var6 = var1.c();
      return var2 * var2 + var4 * var4 + var6 * var6 > 1.0E-6;
   }
}
