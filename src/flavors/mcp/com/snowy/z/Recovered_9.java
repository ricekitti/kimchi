package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.util.Teams;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.Team;

public final class Recovered_9 {
   private static final int SIDEBAR_SLOT = 1;
   private static final String TITLE = S.d("IomMfC9OpLjn3boLPxspCg==", -697870098);
   private static final int RECHECK_TICKS = 20;
   private static final int MAX_LINES = 15;
   private boolean inGame;
   private String reason = S.d("FIf/Iu7yweFlj2542mANpicQ5K58QAXhUYk6dq08/rdtcQ==", -521567897);
   private int checkedAt = -9999;

   public void reset() {
      this.inGame = false;
      this.reason = S.d("j3xaNjipcBqCpeBHZV8931yI544MKGfw4YA0wqzq4/CVFg==", -2134548833);
      this.checkedAt = -9999;
   }

   public boolean inGame() {
      return this.inGame;
   }

   public String getReason() {
      return this.reason;
   }

   public void tick(int var1) {
      if (var1 < this.checkedAt || var1 - this.checkedAt >= 20) {
         this.checkedAt = var1;
         this.refresh();
      }
   }

   private void refresh() {
      List var1 = sidebar();
      if (var1.isEmpty()) {
         this.inGame = false;
         this.reason = S.d("Cw/VOVPgJnKlTI6YiTNeWf3x0ME=", -712302971);
      } else {
         String var2 = strip((String)var1.get(0));
         if (!var2.startsWith(S.d("EE1sOI3TdQGfzdtqEu7QWw==", 550455327))) {
            this.inGame = false;
            this.reason = S.d("eEw9zvTe7azihPzOD4l7d/gpfhPyREzlz65pbrtM", -114572386) + var2 + S.d("ZFs=", 1303791752);
         } else {
            for (int var3 = 1; var3 < var1.size(); var3++) {
               String var4 = strip((String)var1.get(var3));
               if (S.d("9msaRoBH/BTiPdhU0I3v1U3IbqY=", -420959165).equals(var4) || var4.startsWith(S.d("kVbdHT79T7HS4Bfqr7cq3jG4zOHWeA==", -418002417))) {
                  this.inGame = false;
                  this.reason = S.d("3EgwKKXIPmiucE6BphAf1vekkVVVQIyoOr+4BM1OceqsiU+98e4hYg==", -191567908);
                  return;
               }
            }

            for (int var5 = 1; var5 < var1.size(); var5++) {
               if (isTeamRow(strip((String)var1.get(var5)))) {
                  this.inGame = true;
                  this.reason = S.d("z09uhAbmQ0ba2vkNCLBoZGPx", 348494395);
                  return;
               }
            }

            this.inGame = false;
            this.reason = S.d("zTljAWzM0dxGai6dPSSt6aontgMznSX0P7IjH9n/zGbjuCEmp5I8FTIA0lne9dXRpLokwVkBywtex0du5OtJ5lPvRzhpjRPJ", -1090042021);
         }
      }
   }

   public static boolean inRunningGame() {
      List var0 = sidebar();
      if (!var0.isEmpty() && strip((String)var0.get(0)).startsWith(S.d("p32YjnLn8FP1P11l17McXQ==", 233767203))) {
         for (int var1 = 1; var1 < var0.size(); var1++) {
            String var2 = strip((String)var0.get(var1));
            if (S.d("0dkRo6zvrS3SW2nYLKXIh88TKoI=", 825614376).equals(var2) || var2.startsWith(S.d("MD0vCdmAEenIThe3AqpK8pYKWXDmww==", -599287831))) {
               return false;
            }
         }

         for (int var3 = 1; var3 < var0.size(); var3++) {
            if (isTeamRow(strip((String)var0.get(var3)))) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public static Boolean ownBedAlive() {
      List var0 = sidebar();
      if (!var0.isEmpty() && strip((String)var0.get(0)).startsWith(S.d("ovegSx8OirhDVHUq4HHIHQ==", -86508177))) {
         for (int var1 = 1; var1 < var0.size(); var1++) {
            String var2 = strip((String)var0.get(var1));
            if (isTeamRow(var2) && var2.contains(S.d("yQ0A1MkM", 1109410958))) {
               return var2.indexOf(10004) >= 0 || var2.indexOf(10003) >= 0;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public static Set<Character> eliminatedTeams() {
      HashSet var0 = new HashSet();
      List var1 = sidebar();
      if (!var1.isEmpty() && strip((String)var1.get(0)).startsWith(S.d("e//2wc2gBBg2a7rkzU2lXw==", -1646583495))) {
         for (int var2 = 1; var2 < var1.size(); var2++) {
            String var3 = strip((String)var1.get(var2));
            if (isTeamRow(var3) && (var3.indexOf(10007) >= 0 || var3.indexOf(10008) >= 0)) {
               var0.add(var3.charAt(0));
            }
         }

         return var0;
      } else {
         return var0;
      }
   }

   public static boolean isTeamRow(String var0) {
      return var0.length() >= 4 && var0.charAt(1) == ' ' && Character.isLetter(var0.charAt(0)) ? var0.indexOf(58, 2) > 2 : false;
   }

   public static List<String> sidebar() {
      ArrayList var0 = new ArrayList();
      Minecraft var1 = Minecraft.getMinecraft();
      if (var1.theWorld != null && var1.thePlayer != null) {
         Scoreboard var2 = var1.theWorld.getScoreboard();
         if (var2 == null) {
            return var0;
         }

         ScoreObjective var3 = objectiveFor(var2, var1);
         if (var3 == null) {
            return var0;
         }

         var0.add(var3.getDisplayName());
         ArrayList var4 = new ArrayList();

         for (Score var6 : var2.getSortedScores(var3)) {
            String var7 = var6.getPlayerName();
            if (var7 != null && !var7.startsWith(S.d("HAA=", 1405912141))) {
               var4.add(var6);
            }
         }

         if (var4.size() > 15) {
            var4 = new ArrayList(var4.subList(var4.size() - 15, var4.size()));
         }

         for (int var8 = var4.size() - 1; var8 >= 0; var8--) {
            String var9 = ((Score)var4.get(var8)).getPlayerName();
            var0.add(ScorePlayerTeam.formatPlayerName(var2.getPlayersTeam(var9), var9));
         }

         return var0;
      } else {
         return var0;
      }
   }

   private static ScoreObjective objectiveFor(Scoreboard var0, Minecraft var1) {
      try {
         Team var2 = Teams.ownTeam(var1);
         ScorePlayerTeam var3 = var2 instanceof ScorePlayerTeam ? (ScorePlayerTeam)var2 : var0.getPlayersTeam(var1.thePlayer.getName());
         if (var3 != null && var3.getChatFormat() != null) {
            int var4 = var3.getChatFormat().getColorIndex();
            if (var4 >= 0) {
               ScoreObjective var5 = var0.getObjectiveInDisplaySlot(3 + var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }
      } catch (Throwable var6) {
      }

      return var0.getObjectiveInDisplaySlot(1);
   }

   public static String strip(String var0) {
      if (var0 == null) {
         return "";
      }

      StringBuilder var1 = new StringBuilder(var0.length());

      for (int var2 = 0; var2 < var0.length(); var2++) {
         char var3 = var0.charAt(var2);
         if (var3 == 167 && var2 + 1 < var0.length()) {
            var2++;
         } else {
            var1.append(var3);
         }
      }

      return var1.toString().trim();
   }
}
