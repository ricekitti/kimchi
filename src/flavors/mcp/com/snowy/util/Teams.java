package com.snowy.util;

import com.snowy.auth.S;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Team;

public final class Teams {
   private static final String TEAM_COLOURS = S.d("ONRIgQzFckT2thFgsMJF9Q==", 14455533);
   private static volatile Object rememberedWorld;
   private static volatile String rememberedOwn;
   private static final Map<UUID, String> remembered = new ConcurrentHashMap<>();

   private Teams() {
   }

   public static void rememberOwnColour(Minecraft var0) {
      ownColour(var0);
   }

   private static void sameWorld(Minecraft var0) {
      WorldClient var1 = var0.theWorld;
      if (var1 != rememberedWorld) {
         rememberedWorld = var1;
         rememberedOwn = null;
         remembered.clear();
      }
   }

   private static boolean teamColour(String var0) {
      return var0 != null && var0.length() == 1 && S.d("Mxj1Lw3CiR9oIbJNzN3fug==", -68958989).indexOf(var0.charAt(0)) >= 0;
   }

   public static String ownColour(Minecraft var0) {
      String var1 = null;

      try {
         sameWorld(var0);
         Team var2 = ownTeam(var0);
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

   private static String colourOf(Minecraft var0, UUID var1, Team var2) {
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

   public static String colourOf(Minecraft var0, EntityPlayer var1) {
      try {
         return colourOf(var0, var1.getUniqueID(), var1.getTeam());
      } catch (Throwable var3) {
         return null;
      }
   }

   public static boolean isTeammate(Minecraft var0, EntityPlayer var1) {
      if (Friends.isFriend(var1)) {
         return true;
      }

      try {
         return teammate(var0, var1.getTeam(), colourOf(var0, var1.getUniqueID(), var1.getTeam()));
      } catch (Throwable var3) {
         return false;
      }
   }

   public static boolean isTeammate(Minecraft var0, NetworkPlayerInfo var1) {
      if (var1 != null && var1.getGameProfile() != null && Friends.isFriend(var1.getGameProfile().getName())) {
         return true;
      }

      try {
         UUID var2 = var1.getGameProfile() != null ? var1.getGameProfile().getId() : null;
         return teammate(var0, var1.getPlayerTeam(), colourOf(var0, var2, var1.getPlayerTeam()));
      } catch (Throwable var3) {
         return false;
      }
   }

   private static boolean teammate(Minecraft var0, Team var1, String var2) {
      String var3 = ownColour(var0);
      if (teamColour(var3) && teamColour(var2)) {
         return var3.equals(var2);
      } else {
         return !teamColour(var3) && !teamColour(var2) ? sameTeam(ownTeam(var0), var1) || var3 != null && var3.equals(var2) : false;
      }
   }

   public static NetworkPlayerInfo ownInfo(Minecraft var0) {
      if (var0.thePlayer != null && var0.getNetHandler() != null) {
         NetworkPlayerInfo var1 = var0.getNetHandler().getPlayerInfo(var0.thePlayer.getUniqueID());
         return var1 != null ? var1 : var0.getNetHandler().getPlayerInfo(var0.thePlayer.getName());
      } else {
         return null;
      }
   }

   public static boolean isSelf(Minecraft var0, NetworkPlayerInfo var1) {
      if (var1 != null && var1.getGameProfile() != null && var0.thePlayer != null) {
         NetworkPlayerInfo var2 = ownInfo(var0);
         return var1 == var2 || var0.thePlayer.getUniqueID().equals(var1.getGameProfile().getId());
      } else {
         return false;
      }
   }

   public static Team ownTeam(Minecraft var0) {
      NetworkPlayerInfo var1 = ownInfo(var0);
      ScorePlayerTeam var2 = var1 != null ? var1.getPlayerTeam() : null;
      return (Team)(var2 != null ? var2 : var0.thePlayer.getTeam());
   }

   private static boolean sameTeam(Team var0, Team var1) {
      try {
         if (var0 == null || var1 == null) {
            return false;
         }

         if (var0.isSameTeam(var1)) {
            return true;
         }

         String var2 = colourOf(var0);
         return var2 != null && var2.equals(colourOf(var1));
      } catch (Throwable var3) {
         return false;
      }
   }

   public static boolean isEnemyMob(Minecraft var0, Entity var1) {
      try {
         String var2 = ownColour(var0);
         if (!teamColour(var2)) {
            return false;
         }

         ScorePlayerTeam var3 = var0.theWorld == null ? null : var0.theWorld.getScoreboard().getPlayersTeam(var1.getUniqueID().toString());
         String var4 = colourOf(var3);
         if (!teamColour(var4)) {
            var4 = teamColourInName(var1.getDisplayName() == null ? null : var1.getDisplayName().getFormattedText());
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

   public static String colourOf(Team var0) {
      String var1;
      try {
         var1 = var0.formatString("");
      } catch (Throwable var4) {
         return null;
      }

      if (var1 == null) {
         return null;
      }

      for (int var2 = 0; var2 + 1 < var1.length(); var2++) {
         if (var1.charAt(var2) == 167) {
            char var3 = Character.toLowerCase(var1.charAt(var2 + 1));
            if (S.d("SCBU77kDa6D57xA8zSrRrpT9LgYumMXdYh6d2hzP2vY=", -1829216121).indexOf(var3) >= 0) {
               return String.valueOf(var3);
            }
         }
      }

      return null;
   }
}
