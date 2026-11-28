package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.util.Teams;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_25287165;
import net.minecraft.unmapped.C_30593188;
import net.minecraft.unmapped.C_72624737;
import net.minecraft.unmapped.C_73166169;
import net.minecraft.unmapped.C_97595263;

public final class Recovered_8 {
   private static final int SIDEBAR_SLOT = 1;
   private static final String TITLE = S.d("ACy3c8ZDhL3PHIqGv4ltcg==", -719307458);
   private static final int RECHECK_TICKS = 20;
   private static final int MAX_LINES = 15;
   private boolean inGame;
   private String reason = S.d("HIhqFKNYjfPkF8a6Vp9WTRb+7VGNfxqdqsQOapTNlbte7g==", -1285086109);
   private int checkedAt = -9999;

   public void reset() {
      this.inGame = false;
      this.reason = S.d("12WTHAEquRtijo6cy+vMyxjeRRcl53vIhHCG4xczyWUcwQ==", 761056622);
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
         this.reason = S.d("aRuDhmOQg6jsaduc/hnxXxTX7zA=", 419174803);
      } else {
         String var2 = strip((String)var1.get(0));
         if (!var2.startsWith(S.d("ajZW9vg3AJZSVAkYwfDzvg==", -1591483299))) {
            this.inGame = false;
            this.reason = S.d("AT6B470muSmKlAMfh6+BFyf5xjIJw6YCcI5IiL4j", 592197843) + var2 + S.d("hKQ=", -1478267966);
         } else {
            for (int var3 = 1; var3 < var1.size(); var3++) {
               String var4 = strip((String)var1.get(var3));
               if (S.d("M1aO4r7j55VCcxlDi8NCObHTW30=", 220441198).equals(var4) || var4.startsWith(S.d("8u1KVx5eYx7vzapXlHxfs2JKEdmkhw==", 1894377116))) {
                  this.inGame = false;
                  this.reason = S.d("NdHUBVf4xNHwhv36wRXzAMtN5MuF+kE4iPtzrjI+6u/V2quklE3UVQ==", 47044976);
                  return;
               }
            }

            for (int var5 = 1; var5 < var1.size(); var5++) {
               if (isTeamRow(strip((String)var1.get(var5)))) {
                  this.inGame = true;
                  this.reason = S.d("Xco2IpTd9i6CuZXQhVvh7/iP", -43106903);
                  return;
               }
            }

            this.inGame = false;
            this.reason = S.d("1424p+0KUn8uqMtrcMU08dQT3vorlBY7JHRfUoHra4Jlwuc6sFnXOo53LmLdyVlykBvef+SMuao5yDaAvFMSE9S0ESk/aKYQ", -1810002125);
         }
      }
   }

   public static boolean inRunningGame() {
      List var0 = sidebar();
      if (!var0.isEmpty() && strip((String)var0.get(0)).startsWith(S.d("8+hbmHAXlXlqPG4R8vTcFQ==", 200148301))) {
         for (int var1 = 1; var1 < var0.size(); var1++) {
            String var2 = strip((String)var0.get(var1));
            if (S.d("PahAlxAi/m3YvD3aW0lU+e5nGDA=", 489676171).equals(var2) || var2.startsWith(S.d("HWXgVXKmJ31J1JFrMCK6j72HfzErnw==", 163524766))) {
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
      if (!var0.isEmpty() && strip((String)var0.get(0)).startsWith(S.d("b/X0nzLNxNLeldWxR525Sg==", -1153450070))) {
         for (int var1 = 1; var1 < var0.size(); var1++) {
            String var2 = strip((String)var0.get(var1));
            if (isTeamRow(var2) && var2.contains(S.d("qptIUc6P", -2082669924))) {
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
      if (!var1.isEmpty() && strip((String)var1.get(0)).startsWith(S.d("UXOTeVz8+3+JcaY1+/w64g==", -1747436997))) {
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
      Minecraft var1 = Minecraft.m_20213497();
      if (var1.f_26407825 != null && var1.f_28396371 != null) {
         C_73166169 var2 = var1.f_26407825.m_63054104();
         if (var2 == null) {
            return var0;
         }

         C_30593188 var3 = objectiveFor(var2, var1);
         if (var3 == null) {
            return var0;
         }

         var0.add(var3.m_42112106());
         ArrayList var4 = new ArrayList();

         for (C_25287165 var6 : var2.m_58722273(var3)) {
            String var7 = var6.m_94164059();
            if (var7 != null && !var7.startsWith(S.d("5lc=", 201050592))) {
               var4.add(var6);
            }
         }

         if (var4.size() > 15) {
            var4 = new ArrayList(var4.subList(var4.size() - 15, var4.size()));
         }

         for (int var8 = var4.size() - 1; var8 >= 0; var8--) {
            String var9 = ((C_25287165)var4.get(var8)).m_94164059();
            var0.add(C_97595263.m_12027240(var2.m_42132668(var9), var9));
         }

         return var0;
      } else {
         return var0;
      }
   }

   private static C_30593188 objectiveFor(C_73166169 var0, Minecraft var1) {
      try {
         C_72624737 var2 = Teams.ownTeam(var1);
         C_97595263 var3 = var2 instanceof C_97595263 ? (C_97595263)var2 : var0.m_42132668(var1.f_28396371.m_98997855());
         if (var3 != null && var3.m_88062935() != null) {
            int var4 = var3.m_88062935().m_13275291();
            if (var4 >= 0) {
               C_30593188 var5 = var0.m_63794212(3 + var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }
      } catch (Throwable var6) {
      }

      return var0.m_63794212(1);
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
