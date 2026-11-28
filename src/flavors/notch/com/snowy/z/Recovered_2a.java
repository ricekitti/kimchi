package com.snowy.z;

import java.util.Collection;
import java.util.Collections;

public final class Recovered_2a {
   private Recovered_2a() {
   }

   public static Collection<bdc> getNetworkPlayers() {
      ave var0 = ave.A();
      return var0.h == null ? Collections.emptyList() : var0.h.a.d();
   }

   public static String getUuid(bdc var0) {
      return var0.a().getId().toString();
   }

   public static String getName(bdc var0) {
      return var0.a().getName();
   }

   public static int getPing(bdc var0) {
      return var0.c();
   }

   public static String getDisplayName(bdc var0) {
      eu var1 = var0.k();
      if (var1 != null) {
         return var1.d();
      }

      aul var2 = var0.i();
      return aul.a(var2, var0.a().getName());
   }
}
