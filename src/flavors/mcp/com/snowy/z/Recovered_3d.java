package com.snowy.z;

import com.snowy.auth.S;
import java.util.ArrayList;
import java.util.Map;
import java.util.function.Consumer;

public final class Recovered_3d {
   private Recovered_3d() {
   }

   public static String checkTargetSniperQuickbuy(String var0, String var1, int var2) {
      if (var0 != null && !var0.isEmpty()) {
         String[] var3 = var0.split(S.d("cxM=", -1386881293));
         if (var3.length < 14) {
            return null;
         }

         String var4 = checkNerdyassPattern(var3, var1, var2);
         if (var4 != null) {
            return S.d("0inhrJPAx1A7DqVIeRYNmlTZ", -848141985) + var4;
         }

         String var5 = checkDuckyPattern(var3, var1, var2);
         if (var5 != null) {
            return S.d("RVP42iJQIFFDOYC9", -509663419) + var5;
         }

         String var6 = checkElapsePattern(var3, var1, var2);
         return var6 != null ? S.d("BdHk+RSxUgsaQyklUQg=", -289970915) + var6 : null;
      } else {
         return null;
      }
   }

   public static void performKnownSniperCheck(String var0, String var1, int var2, Map<String, Object> var3, Map<String, Object> var4, Consumer<String> var5) {
      String var6 = checkTargetSniperQuickbuy(var0, var1, var2);
      if (var6 != null) {
         String[] var7 = var6.split(S.d("xOg=", 1699483498));
         String var8 = var7[0];
         String var9 = var7.length > 1 ? var7[1] : "";
         Recovered_3l.put(
            var3,
            S.d("PID+ADSxmUeo2Pdm0kql7w==", 132177471),
            S.d("yWu7lSY4JXg=", -2051201716),
            S.d("SuPBdn01cUJAXxHqQCbbmYoz4nyaGkuD", -1421066569),
            S.d("1fPqxwihxp8S2bkfQ6MwX8opB/fklEYrChLN12vu6gTMC9TBRTrneXJR73kemmCGTjqxbw==", 674793775)
               + var8
               + (var9.isEmpty() ? "" : S.d("2axzdA==", 1523292636) + var9 + S.d("g/M=", 51132468))
         );
         Object var10 = var4 != null ? var4.get(S.d("oxhvx0yW9R3ASWo5eeU8rNZC3C9NmKX/evY=", -2027501863)) : null;
         if (var10 == null && var4 != null) {
            var10 = var4.get(S.d("1yme2LjzmX0RlU2bO061ow==", -560719588));
         }

         if (var10 == null) {
            var10 = S.d("Wy1pA3nvyfaBK66zvDI=", -1819894211);
         }

         String var11 = var10.toString();
         var5.accept(
            S.d("eRp3Fe8NGt0OhoaQRphXYi9CslNH47a76RFbxUhQ5+6tBGKwlAoQbz3wm5nKNLN8pkYvE3A7PJ5Zo+g73N2Aoyg96IzW0nraIKF0ODQlu80aMULabtB9FBhC", 1830842221)
               + var8.toUpperCase()
               + S.d("N5ofz2/SoWU=", -1672153761)
               + var11
               + S.d("Hvx8hHure54=", 2026301090)
               + var9
               + S.d("6ww=", 449355386)
         );
      }
   }

   private static String checkNerdyassPattern(String[] var0, String var1, int var2) {
      ArrayList var3 = new ArrayList();
      if (checkNerdyassQuickbuy(var0)) {
         var3.add(S.d("r6d1/VEONMQPklvkb1Zx1Q==", 1530648091));
      }

      if (checkNerdyassHotbar(var1)) {
         var3.add(S.d("LUM0+z/4vFIGMpM6", -1668377942));
      }

      if (checkNerdyassPing(var2)) {
         var3.add(S.d("Xmj8BJaHy10=", -215842855));
      }

      return var3.size() >= 2 ? String.join(S.d("UC0=", -949218506), var3) : null;
   }

   private static boolean checkNerdyassQuickbuy(String[] var0) {
      return var0.length < 21
         ? false
         : S.d("AfgvDiC/fx8N0o5OBNUtP2R+H7I=", -438948015).equals(var0[17])
            && S.d("4KtS5Vly/juvc1ZdWhQ1rJhN9wnWpQ==", 1325863364).equals(var0[18])
            && S.d("/3ouw1D7CZ9PCcuzhDHRRg==", -1016589607).equals(var0[19])
            && S.d("jXWTH1fJqLe/1NTTnJfJt702c06p9Nsg", -913892500).equals(var0[20]);
   }

   private static boolean checkNerdyassPing(int var0) {
      if (var0 == -1) {
         return false;
      }

      short var1 = 240;
      byte var2 = 30;
      return Math.abs(var0 - var1) <= var2;
   }

   private static boolean checkNerdyassHotbar(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         String[] var1 = var0.split(S.d("exA=", 1617412478));
         return var1.length < 9
            ? false
            : S.d("9U8wIAFGr7Xqeg==", 92301512).equals(var1[0])
               && S.d("lLKB0Vnu2ivyuPYo", -731355065).equals(var1[1])
               && S.d("uGOtI3GKaNN8KqcC", -518380177).equals(var1[2])
               && S.d("L3mjnxDWJx9wBboBKEA=", -716118745).equals(var1[3])
               && (S.d("ryWB0LqKLzY=", 235441024).equals(var1[8]) || S.d("5rYcLI/0GFJKWw==", 1997566770).equals(var1[8]));
      } else {
         return false;
      }
   }

   private static String checkDuckyPattern(String[] var0, String var1, int var2) {
      ArrayList var3 = new ArrayList();
      if (checkDuckyQuickbuy(var0)) {
         var3.add(S.d("iHE+UzBRkjq9zPxHeY76mg==", -1190026197));
      }

      if (checkDuckyPing(var2)) {
         var3.add(S.d("3WWi3iyt7vg=", 1629440726));
      }

      return var3.size() >= 2 ? String.join(S.d("kGk=", -515806129), var3) : null;
   }

   private static boolean checkDuckyQuickbuy(String[] var0) {
      return var0.length < 21
         ? false
         : S.d("pun3S258Q/NFbEgYhW2eqIYtMHbN0w==", 1376684575).equals(var0[1])
            && S.d("WMzr5hZt33pzcGmKNmNY4sYPixsjL0vsfxpFXQpK", 1482118320).equals(var0[2])
            && S.d("hfBcqUe5cQNjRCxUWnGpqX7mECY=", 1762470994).equals(var0[8])
            && S.d("aPh7gr416GdkU4SbGyHd6wjLph0=", 279816017).equals(var0[9])
            && S.d("vfs2onu5b84uhBTC+OrCgppntgGj32e6", -1217815198).equals(var0[14])
            && S.d("f6MWVpvW9mq2JcuyRzgakg==", 1534318577).equals(var0[15]);
   }

   private static boolean checkDuckyPing(int var0) {
      if (var0 == -1) {
         return false;
      }

      byte var1 = 70;
      byte var2 = 20;
      return Math.abs(var0 - var1) <= var2;
   }

   private static String checkElapsePattern(String[] var0, String var1, int var2) {
      ArrayList var3 = new ArrayList();
      if (checkElapseHotbar(var1)) {
         var3.add(S.d("Q1a1r9h4zG7C/yku", 228973839));
      }

      if (checkElapsePing(var2)) {
         var3.add(S.d("EYIz7z0WQPs=", -1283834944));
      }

      return var3.size() >= 2 ? String.join(S.d("vjM=", -752550225), var3) : null;
   }

   private static boolean checkElapsePing(int var0) {
      if (var0 == -1) {
         return false;
      }

      byte var1 = 25;
      byte var2 = 30;
      return Math.abs(var0 - var1) <= var2;
   }

   private static boolean checkElapseHotbar(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         String[] var1 = var0.split(S.d("4qI=", 1242145992));
         return var1.length < 9
            ? false
            : S.d("lVpJmtb2EQt6og==", -1723961881).equals(var1[0])
               && S.d("SH0ap/hWsT7g0w==", -723519591).equals(var1[1])
               && S.d("ViCKSCDOTz6d/g==", -1532981776).equals(var1[4])
               && S.d("tVrrG4grM0cA7cMG", 1484691004).equals(var1[8]);
      } else {
         return false;
      }
   }
}
