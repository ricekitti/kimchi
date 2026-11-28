package com.snowy.z;

import com.snowy.auth.S;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Scoreboard;

public final class Recovered_3r {
   private Recovered_3r() {
   }

   public static List<String> getScoreboardLines() {
      Minecraft var0 = Minecraft.getMinecraft();
      if (var0.theWorld == null) {
         return null;
      }

      Scoreboard var1 = var0.theWorld.getScoreboard();
      ScoreObjective var2 = var1.getObjectiveInDisplaySlot(1);
      if (var2 == null) {
         return null;
      }

      Collection var3 = var1.getSortedScores(var2);
      ArrayList var4 = new ArrayList();

      for (Score var6 : var3) {
         if (var6.getPlayerName() != null && !var6.getPlayerName().startsWith(S.d("kXQ=", 2010226926))) {
            var4.add(var6);
         }
      }

      ArrayList var10;
      if (var4.size() > 15) {
         var10 = new ArrayList(var4.subList(var4.size() - 15, var4.size()));
      } else {
         var10 = var4;
      }

      Collections.reverse(var10);
      ArrayList var11 = new ArrayList();
      var11.add(var2.getDisplayName());

      for (Score var8 : var10) {
         ScorePlayerTeam var9 = var1.getPlayersTeam(var8.getPlayerName());
         var11.add(ScorePlayerTeam.formatPlayerName(var9, var8.getPlayerName()));
      }

      return var11;
   }

   public static String getDimensionName() {
      Minecraft var0 = Minecraft.getMinecraft();
      return var0.theWorld == null ? "" : var0.theWorld.provider.getDimensionName();
   }
}
