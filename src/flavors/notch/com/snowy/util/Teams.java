package com.snowy.util;

import com.snowy.auth.S;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public final class Teams {
   private static final String TEAM_COLOURS = S.d("wMT1wzq1+D9Q0XkPdNqr2A==", -2062199814);
   private static volatile Object rememberedWorld;
   private static volatile String rememberedOwn;
   private static final Map<UUID, String> remembered = new ConcurrentHashMap<>();

   private Teams() {
   }

   public static void rememberOwnColour(ave var0) {
      ownColour(var0);
   }

   private static void sameWorld(ave var0) {
      bdb var1 = var0.f;
      if (var1 != rememberedWorld) {
         rememberedWorld = var1;
         rememberedOwn = null;
         remembered.clear();
      }
   }

   private static boolean teamColour(String var0) {
      return var0 != null && var0.length() == 1 && S.d("Xxx/NgHBvUeMsLVSvz/CHw==", 569953457).indexOf(var0.charAt(0)) >= 0;
   }

   public static String ownColour(ave var0) {
      String var1 = null;

      try {
         sameWorld(var0);
         auq var2 = ownTeam(var0);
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

   private static String colourOf(ave var0, UUID var1, auq var2) {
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

   public static String colourOf(ave var0, wn var1) {
      try {
         return colourOf(var0, var1.aK(), var1.bO());
      } catch (Throwable var3) {
         return null;
      }
   }

   public static boolean isTeammate(ave var0, wn var1) {
      if (Friends.isFriend(var1)) {
         return true;
      }

      try {
         return teammate(var0, var1.bO(), colourOf(var0, var1.aK(), var1.bO()));
      } catch (Throwable var3) {
         return false;
      }
   }

   public static boolean isTeammate(ave var0, bdc var1) {
      if (var1 != null && var1.a() != null && Friends.isFriend(var1.a().getName())) {
         return true;
      }

      try {
         UUID var2 = var1.a() != null ? var1.a().getId() : null;
         return teammate(var0, var1.i(), colourOf(var0, var2, var1.i()));
      } catch (Throwable var3) {
         return false;
      }
   }

   private static boolean teammate(ave var0, auq var1, String var2) {
      String var3 = ownColour(var0);
      if (teamColour(var3) && teamColour(var2)) {
         return var3.equals(var2);
      } else {
         return !teamColour(var3) && !teamColour(var2) ? sameTeam(ownTeam(var0), var1) || var3 != null && var3.equals(var2) : false;
      }
   }

   public static bdc ownInfo(ave var0) {
      if (var0.h != null && var0.u() != null) {
         bdc var1 = var0.u().a(var0.h.aK());
         return var1 != null ? var1 : var0.u().a(var0.h.e_());
      } else {
         return null;
      }
   }

   public static boolean isSelf(ave var0, bdc var1) {
      if (var1 != null && var1.a() != null && var0.h != null) {
         bdc var2 = ownInfo(var0);
         return var1 == var2 || var0.h.aK().equals(var1.a().getId());
      } else {
         return false;
      }
   }

   public static auq ownTeam(ave var0) {
      bdc var1 = ownInfo(var0);
      aul var2 = var1 != null ? var1.i() : null;
      return (auq)(var2 != null ? var2 : var0.h.bO());
   }

   private static boolean sameTeam(auq var0, auq var1) {
      try {
         if (var0 == null || var1 == null) {
            return false;
         }

         if (var0.a(var1)) {
            return true;
         }

         String var2 = colourOf(var0);
         return var2 != null && var2.equals(colourOf(var1));
      } catch (Throwable var3) {
         return false;
      }
   }

   public static boolean isEnemyMob(ave var0, pk var1) {
      try {
         String var2 = ownColour(var0);
         if (!teamColour(var2)) {
            return false;
         }

         aul var3 = var0.f == null ? null : var0.f.Z().h(var1.aK().toString());
         String var4 = colourOf(var3);
         if (!teamColour(var4)) {
            var4 = teamColourInName(var1.f_() == null ? null : var1.f_().d());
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

   public static String colourOf(auq var0) {
      String var1;
      try {
         var1 = var0.d("");
      } catch (Throwable var4) {
         return null;
      }

      if (var1 == null) {
         return null;
      }

      for (int var2 = 0; var2 + 1 < var1.length(); var2++) {
         if (var1.charAt(var2) == 167) {
            char var3 = Character.toLowerCase(var1.charAt(var2 + 1));
            if (S.d("TZtyVxplqTM9Y/ai4M/oYt4TMSbyZg4tIUMIjdHUFeQ=", 1615268866).indexOf(var3) >= 0) {
               return String.valueOf(var3);
            }
         }
      }

      return null;
   }
}
