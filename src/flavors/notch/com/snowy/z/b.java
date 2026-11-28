package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.util.Teams;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class b {
   private static final int SIDEBAR_SLOT = 1;
   private static final String TITLE = S.d("nMyhcmpTsc6OJ/lx2s9LWA==", 445763033);
   private static final int RECHECK_TICKS = 20;
   private static final int MAX_LINES = 15;
   private boolean inGame;
   private String reason = S.d("Z1JymvZCobSInbUHQSVOKD6FgNotuy903slQENJONcSq6w==", -1835453493);
   private int checkedAt = -9999;

   public void reset() {
      this.inGame = false;
      this.reason = S.d("WtOjo8+y7MhqAfpzT2+yM1AR4UOhXiYRJb7swZRl2MXehg==", 423238071);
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
         this.reason = S.d("LUBldxgOowaqrWaXgg90d8zLf9U=", -822443942);
      } else {
         String var2 = strip((String)var1.get(0));
         if (!var2.startsWith(S.d("Yt7JDX1M+4meHCU4LLv2dA==", -804534256))) {
            this.inGame = false;
            this.reason = S.d("VC11PJm7EtJlV6OMfqyjH/RxVC0xsw+3Jr/BcFcu", 2077782467) + var2 + S.d("QyI=", -866942823);
         } else {
            for (int var3 = 1; var3 < var1.size(); var3++) {
               String var4 = strip((String)var1.get(var3));
               if (S.d("qVa7Lwsbl9OAQY1m1/XFDVEU6Yk=", -24024026).equals(var4) || var4.startsWith(S.d("00Eug4gjeCfv4DB3jp2dv8fpbTfQuw==", 2529240))) {
                  this.inGame = false;
                  this.reason = S.d("ojC++0MM0i9X9VBjf8JChob2q6zJAwza7JkHjGltqTmuX5Rt7SAFLg==", 109216774);
                  return;
               }
            }

            for (int var5 = 1; var5 < var1.size(); var5++) {
               if (isTeamRow(strip((String)var1.get(var5)))) {
                  this.inGame = true;
                  this.reason = S.d("rX5Ln64DkE0IsW6XO7M8Fd+x", 822666127);
                  return;
               }
            }

            this.inGame = false;
            this.reason = S.d("e7Fd/47AH7hU/XaL2E7eU8VisWu/+Jv65zNRsnE7VPUNCEwzOFHicEbZwctH8hmcVFKnBxhEaI8rpWe4p07b5TCyNh0tnfTR", -1293265292);
         }
      }
   }

   public static boolean inRunningGame() {
      List var0 = sidebar();
      if (!var0.isEmpty() && strip((String)var0.get(0)).startsWith(S.d("8b9jGP/+vokz6CmFchQrEw==", 193928623))) {
         for (int var1 = 1; var1 < var0.size(); var1++) {
            String var2 = strip((String)var0.get(var1));
            if (S.d("i16MuL49rsKEaBh9TSAvTjQa4is=", -1284390984).equals(var2) || var2.startsWith(S.d("al0C64PlYWHifbGsHxDkrTXUDMXRmA==", -2014123595))) {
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
      if (!var0.isEmpty() && strip((String)var0.get(0)).startsWith(S.d("KFRsXiKlUMqr1gVGf387lQ==", -1102246238))) {
         for (int var1 = 1; var1 < var0.size(); var1++) {
            String var2 = strip((String)var0.get(var1));
            if (isTeamRow(var2) && var2.contains(S.d("6muzqpMv", -1384476402))) {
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
      if (!var1.isEmpty() && strip((String)var1.get(0)).startsWith(S.d("qJT9eHbcJ/qrJMENap3miA==", 514289698))) {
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
      ave var1 = ave.A();
      if (var1.f != null && var1.h != null) {
         auo var2 = var1.f.Z();
         if (var2 == null) {
            return var0;
         }

         auk var3 = objectiveFor(var2, var1);
         if (var3 == null) {
            return var0;
         }

         var0.add(var3.d());
         ArrayList var4 = new ArrayList();

         for (aum var6 : var2.i(var3)) {
            String var7 = var6.e();
            if (var7 != null && !var7.startsWith(S.d("gYw=", 440237958))) {
               var4.add(var6);
            }
         }

         if (var4.size() > 15) {
            var4 = new ArrayList(var4.subList(var4.size() - 15, var4.size()));
         }

         for (int var8 = var4.size() - 1; var8 >= 0; var8--) {
            String var9 = ((aum)var4.get(var8)).e();
            var0.add(aul.a(var2.h(var9), var9));
         }

         return var0;
      } else {
         return var0;
      }
   }

   private static auk objectiveFor(auo var0, ave var1) {
      try {
         auq var2 = Teams.ownTeam(var1);
         aul var3 = var2 instanceof aul ? (aul)var2 : var0.h(var1.h.e_());
         if (var3 != null && var3.l() != null) {
            int var4 = var3.l().b();
            if (var4 >= 0) {
               auk var5 = var0.a(3 + var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }
      } catch (Throwable var6) {
      }

      return var0.a(1);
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
