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

public final class Recovered_8 {
   private static final int SIDEBAR_SLOT = 1;
   private static final String TITLE = S.d("U0HcKgN0dvQSfYTd+SLa9Q==", -717470989);
   private static final int RECHECK_TICKS = 20;
   private static final int MAX_LINES = 15;
   private boolean inGame;
   private String reason = S.d("H42ngpB4+XJs4TTczQRDTn3T7RkeIpIFvpDXIsXpJ49IAg==", 1148628564);
   private int checkedAt = -9999;

   public void reset() {
      this.inGame = false;
      this.reason = S.d("svZpF7X6yeUbYxEXkdrQ+8ISlYxR4bvGGmbEuYgpffGNfA==", -571909267);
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
         this.reason = S.d("3AsuXNdswkG1Eu8NP24bTMV01kY=", -1853588793);
      } else {
         String var2 = strip((String)var1.get(0));
         if (!var2.startsWith(S.d("G0MMgFKaPy3IVmx/J8Qnwg==", 145326913))) {
            this.inGame = false;
            this.reason = S.d("YDX/Km7jhHmM1JhoUfA0bOay2eTeJFOGDKBIp+As", -156528456) + var2 + S.d("x/s=", 1316207114);
         } else {
            for (int var3 = 1; var3 < var1.size(); var3++) {
               String var4 = strip((String)var1.get(var3));
               if (S.d("0Jr4dVSschMsXt7hB+ooiQHPFlk=", -917598617).equals(var4) || var4.startsWith(S.d("6ogz0jZrfMhXAojnql03U94aHcexAw==", 257445437))) {
                  this.inGame = false;
                  this.reason = S.d("5kjaDFVbtk82s5f0sIlz5Bkw1PGG+vUZ6BFoUp4GTXkiyoYpPQ+KdQ==", 1547075058);
                  return;
               }
            }

            for (int var5 = 1; var5 < var1.size(); var5++) {
               if (isTeamRow(strip((String)var1.get(var5)))) {
                  this.inGame = true;
                  this.reason = S.d("ofa69Ri+35DQjZPIb3xK1M8n", 1159595287);
                  return;
               }
            }

            this.inGame = false;
            this.reason = S.d("vW4WiQj1USdsKICIekuwq1NIiEAUthQ/fMTiSWEDGkZOEC7l5gJD85IvTufpBbrgjRVGmpBYSaYAW1PMV+fWukWS+CPaMO1z", 1181017742);
         }
      }
   }

   public static boolean inRunningGame() {
      List var0 = sidebar();
      if (!var0.isEmpty() && strip((String)var0.get(0)).startsWith(S.d("O2FBrw2C+sWPswqQjAJ+GA==", -741372058))) {
         for (int var1 = 1; var1 < var0.size(); var1++) {
            String var2 = strip((String)var0.get(var1));
            if (S.d("dXNK6shS27S/rVItDD6sc8Av5Io=", 649394423).equals(var2) || var2.startsWith(S.d("Wr50PE/3tGuBmpMlajVnPc/DV2UtdA==", 321676620))) {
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
      if (!var0.isEmpty() && strip((String)var0.get(0)).startsWith(S.d("oDAeUXkILr7aZulLYEmTqA==", -899724819))) {
         for (int var1 = 1; var1 < var0.size(); var1++) {
            String var2 = strip((String)var0.get(var1));
            if (isTeamRow(var2) && var2.contains(S.d("ZB1jF/Hk", 1086625830))) {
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
      if (!var1.isEmpty() && strip((String)var1.get(0)).startsWith(S.d("wDHVoUjZ1bvFVPyXoG3ZdQ==", -2116682060))) {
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
      Minecraft var1 = Minecraft.func_71410_x();
      if (var1.field_71441_e != null && var1.field_71439_g != null) {
         Scoreboard var2 = var1.field_71441_e.func_96441_U();
         if (var2 == null) {
            return var0;
         }

         ScoreObjective var3 = objectiveFor(var2, var1);
         if (var3 == null) {
            return var0;
         }

         var0.add(var3.func_96678_d());
         ArrayList var4 = new ArrayList();

         for (Score var6 : var2.func_96534_i(var3)) {
            String var7 = var6.func_96653_e();
            if (var7 != null && !var7.startsWith(S.d("GiM=", -1909399043))) {
               var4.add(var6);
            }
         }

         if (var4.size() > 15) {
            var4 = new ArrayList(var4.subList(var4.size() - 15, var4.size()));
         }

         for (int var8 = var4.size() - 1; var8 >= 0; var8--) {
            String var9 = ((Score)var4.get(var8)).func_96653_e();
            var0.add(ScorePlayerTeam.func_96667_a(var2.func_96509_i(var9), var9));
         }

         return var0;
      } else {
         return var0;
      }
   }

   private static ScoreObjective objectiveFor(Scoreboard var0, Minecraft var1) {
      try {
         Team var2 = Teams.ownTeam(var1);
         ScorePlayerTeam var3 = var2 instanceof ScorePlayerTeam ? (ScorePlayerTeam)var2 : var0.func_96509_i(var1.field_71439_g.func_70005_c_());
         if (var3 != null && var3.func_178775_l() != null) {
            int var4 = var3.func_178775_l().func_175746_b();
            if (var4 >= 0) {
               ScoreObjective var5 = var0.func_96539_a(3 + var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }
      } catch (Throwable var6) {
      }

      return var0.func_96539_a(1);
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
