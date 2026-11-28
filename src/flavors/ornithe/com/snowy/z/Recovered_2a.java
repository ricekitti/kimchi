package com.snowy.z;

import java.util.Collection;
import java.util.Collections;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_95231345;
import net.minecraft.unmapped.C_97147141;
import net.minecraft.unmapped.C_97595263;

public final class Recovered_2a {
   private Recovered_2a() {
   }

   public static Collection<C_97147141> getNetworkPlayers() {
      Minecraft var0 = Minecraft.m_20213497();
      return var0.f_28396371 == null ? Collections.emptyList() : var0.f_28396371.f_92520382.m_14477822();
   }

   public static String getUuid(C_97147141 var0) {
      return var0.m_15269411().getId().toString();
   }

   public static String getName(C_97147141 var0) {
      return var0.m_15269411().getName();
   }

   public static int getPing(C_97147141 var0) {
      return var0.m_77971615();
   }

   public static String getDisplayName(C_97147141 var0) {
      C_95231345 var1 = var0.m_93267006();
      if (var1 != null) {
         return var1.m_42269114();
      }

      C_97595263 var2 = var0.m_04726704();
      return C_97595263.m_12027240(var2, var0.m_15269411().getName());
   }
}
