package com.snowy.util;

import com.snowy.auth.S;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_34399650;
import net.minecraft.unmapped.C_40996800;
import net.minecraft.unmapped.C_42232651;
import net.minecraft.unmapped.C_72624737;
import net.minecraft.unmapped.C_97147141;
import net.minecraft.unmapped.C_97595263;

public final class Teams {
   private static final String TEAM_COLOURS = S.d("S2QvoaJb6JUhMIl5J81VJw==", -679116652);
   private static volatile Object rememberedWorld;
   private static volatile String rememberedOwn;
   private static final Map<UUID, String> remembered = new ConcurrentHashMap<>();

   private Teams() {
   }

   public static void rememberOwnColour(Minecraft var0) {
      ownColour(var0);
   }

   private static void sameWorld(Minecraft var0) {
      C_34399650 var1 = var0.f_26407825;
      if (var1 != rememberedWorld) {
         rememberedWorld = var1;
         rememberedOwn = null;
         remembered.clear();
      }
   }

   private static boolean teamColour(String var0) {
      return var0 != null && var0.length() == 1 && S.d("DawGpT8jLixY0S3L08YJFg==", -49778824).indexOf(var0.charAt(0)) >= 0;
   }

   public static String ownColour(Minecraft var0) {
      String var1 = null;

      try {
         sameWorld(var0);
         C_72624737 var2 = ownTeam(var0);
         var1 = var2 != null ? colourOf(var2) : null;
      } catch (Throwable var3) {
      }

      if (teamColour(var1)) {
         rememberedOwn = var1;
         return var1;
      } else {
         return rememberedOwn != null ? rememberedOwn : var1;
      }
   }

   private static String colourOf(Minecraft var0, UUID var1, C_72624737 var2) {
      sameWorld(var0);
      String var3 = var2 != null ? colourOf(var2) : null;
      if (teamColour(var3)) {
         if (var1 != null) {
            remembered.put(var1, var3);
         }

         return var3;
      } else {
         String var4 = var1 != null ? remembered.get(var1) : null;
         return var4 != null ? var4 : var3;
      }
   }

   public static String colourOf(Minecraft var0, C_40996800 var1) {
      try {
         return colourOf(var0, var1.m_90846921(), var1.m_00786958());
      } catch (Throwable var3) {
         return null;
      }
   }

   public static boolean isTeammate(Minecraft var0, C_40996800 var1) {
      if (Friends.isFriend(var1)) {
         return true;
      }

      try {
         return teammate(var0, var1.m_00786958(), colourOf(var0, var1.m_90846921(), var1.m_00786958()));
      } catch (Throwable var3) {
         return false;
      }
   }

   public static boolean isTeammate(Minecraft var0, C_97147141 var1) {
      if (var1 != null && var1.m_15269411() != null && Friends.isFriend(var1.m_15269411().getName())) {
         return true;
      }

      try {
         UUID var2 = var1.m_15269411() != null ? var1.m_15269411().getId() : null;
         return teammate(var0, var1.m_04726704(), colourOf(var0, var2, var1.m_04726704()));
      } catch (Throwable var3) {
         return false;
      }
   }

   private static boolean teammate(Minecraft var0, C_72624737 var1, String var2) {
      String var3 = ownColour(var0);
      if (teamColour(var3) && teamColour(var2)) {
         return var3.equals(var2);
      } else {
         return !teamColour(var3) && !teamColour(var2) ? sameTeam(ownTeam(var0), var1) || var3 != null && var3.equals(var2) : false;
      }
   }

   public static C_97147141 ownInfo(Minecraft var0) {
      if (var0.f_28396371 != null && var0.m_55181026() != null) {
         C_97147141 var1 = var0.m_55181026().m_00890679(var0.f_28396371.m_90846921());
         return var1 != null ? var1 : var0.m_55181026().m_86503790(var0.f_28396371.m_98997855());
      } else {
         return null;
      }
   }

   public static boolean isSelf(Minecraft var0, C_97147141 var1) {
      if (var1 != null && var1.m_15269411() != null && var0.f_28396371 != null) {
         C_97147141 var2 = ownInfo(var0);
         return var1 == var2 || var0.f_28396371.m_90846921().equals(var1.m_15269411().getId());
      } else {
         return false;
      }
   }

   public static C_72624737 ownTeam(Minecraft var0) {
      C_97147141 var1 = ownInfo(var0);
      C_97595263 var2 = var1 != null ? var1.m_04726704() : null;
      return (C_72624737)(var2 != null ? var2 : var0.f_28396371.m_00786958());
   }

   private static boolean sameTeam(C_72624737 var0, C_72624737 var1) {
      try {
         if (var0 == null || var1 == null) {
            return false;
         }

         if (var0.m_06445273(var1)) {
            return true;
         }

         String var2 = colourOf(var0);
         return var2 != null && var2.equals(colourOf(var1));
      } catch (Throwable var3) {
         return false;
      }
   }

   public static boolean isEnemyMob(Minecraft var0, C_42232651 var1) {
      try {
         String var2 = ownColour(var0);
         if (!teamColour(var2)) {
            return false;
         }

         C_97595263 var3 = var0.f_26407825 == null ? null : var0.f_26407825.m_63054104().m_42132668(var1.m_90846921().toString());
         String var4 = colourOf(var3);
         if (!teamColour(var4)) {
            var4 = teamColourInName(var1.m_33641726() == null ? null : var1.m_33641726().m_42269114());
         }

         return teamColour(var4) && !var2.equals(var4);
      } catch (Throwable var5) {
         return false;
      }
   }

   private static String teamColourInName(String var0) {
      if (var0 == null) {
         return null;
      }

      for (int var1 = 0; var1 + 1 < var0.length(); var1++) {
         if (var0.charAt(var1) == 167) {
            String var2 = String.valueOf(Character.toLowerCase(var0.charAt(var1 + 1)));
            if (teamColour(var2)) {
               return var2;
            }
         }
      }

      return null;
   }

   public static String colourOf(C_72624737 var0) {
      String var1;
      try {
         var1 = var0.m_37562640("");
      } catch (Throwable var4) {
         return null;
      }

      if (var1 == null) {
         return null;
      }

      for (int var2 = 0; var2 + 1 < var1.length(); var2++) {
         if (var1.charAt(var2) == 167) {
            char var3 = Character.toLowerCase(var1.charAt(var2 + 1));
            if (S.d("/0uYGzHkGArB7CgrNCW/PZHd+abr9TbEGyg2pD29liQ=", -842198119).indexOf(var3) >= 0) {
               return String.valueOf(var3);
            }
         }
      }

      return null;
   }
}
