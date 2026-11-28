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

public final class Recovered_36 {
   private Recovered_36() {
   }

   public static List<String> getScoreboardLines() {
      Minecraft var0 = Minecraft.func_71410_x();
      if (var0.field_71441_e == null) {
         return null;
      }

      Scoreboard var1 = var0.field_71441_e.func_96441_U();
      ScoreObjective var2 = var1.func_96539_a(1);
      if (var2 == null) {
         return null;
      }

      Collection var3 = var1.func_96534_i(var2);
      ArrayList var4 = new ArrayList();

      for (Score var6 : var3) {
         if (var6.func_96653_e() != null && !var6.func_96653_e().startsWith(S.d("BVk=", 1832505448))) {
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
      var11.add(var2.func_96678_d());

      for (Score var8 : var10) {
         ScorePlayerTeam var9 = var1.func_96509_i(var8.func_96653_e());
         var11.add(ScorePlayerTeam.func_96667_a(var9, var8.func_96653_e()));
      }

      return var11;
   }

   public static String getDimensionName() {
      Minecraft var0 = Minecraft.func_71410_x();
      return var0.field_71441_e == null ? "" : var0.field_71441_e.field_73011_w.func_80007_l();
   }
}
