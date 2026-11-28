package com.snowy.z;

import com.snowy.auth.S;
import java.util.ArrayList;
import java.util.Map;
import java.util.function.Consumer;

public final class Recovered_1u {
   private Recovered_1u() {
   }

   public static String checkTargetSniperQuickbuy(String var0, String var1, int var2) {
      if (var0 != null && !var0.isEmpty()) {
         String[] var3 = var0.split(S.d("qa8=", 1435481555));
         if (var3.length < 14) {
            return null;
         }

         String var4 = checkNerdyassPattern(var3, var1, var2);
         if (var4 != null) {
            return S.d("kbu7r2lIWRCjS4VqhNtlC0js", 1154818397) + var4;
         }

         String var5 = checkDuckyPattern(var3, var1, var2);
         if (var5 != null) {
            return S.d("PQFdea2UTL2V65yT", -1726703176) + var5;
         }

         String var6 = checkElapsePattern(var3, var1, var2);
         return var6 != null ? S.d("d5n5Iq0eKM1bDLYITKM=", -1970671576) + var6 : null;
      } else {
         return null;
      }
   }

   public static void performKnownSniperCheck(String var0, String var1, int var2, Map<String, Object> var3, Map<String, Object> var4, Consumer<String> var5) {
      String var6 = checkTargetSniperQuickbuy(var0, var1, var2);
      if (var6 != null) {
         String[] var7 = var6.split(S.d("Hkk=", 594979403));
         String var8 = var7[0];
         String var9 = var7.length > 1 ? var7[1] : "";
         Recovered_3i.put(
            var3,
            S.d("xdvBCUlD2vD2BMrG1MxtZQ==", -406232429),
            S.d("r8hNZNzK9Vs=", -2015336551),
            S.d("gqxPABrhbPDA6VwNeEQDN/5JZ78CbAWY", 1795884136),
            S.d("i1gLSSl9Btkj/aYquyPIircAeBJneNh0Jmmu7+GgDKf+Xb9IfFzNRHLK1RQNiVWW6ThRiQ==", -20853679)
               + var8
               + (var9.isEmpty() ? "" : S.d("D5BX2Q==", 2110999356) + var9 + S.d("jcw=", 43383027))
         );
         Object var10 = var4 != null ? var4.get(S.d("mRYiaro1TcjEyq8kPfFfarQCPHFr2yo0Pds=", -1149765988)) : null;
         if (var10 == null && var4 != null) {
            var10 = var4.get(S.d("5vM9/DCHELhFAaeqps6b9A==", -1690160698));
         }

         if (var10 == null) {
            var10 = S.d("AZKl5+gh8papNx7Ukhg=", 2128168399);
         }

         String var11 = var10.toString();
         var5.accept(
            S.d("QEx4J6lfjhYLiQCADrjBYmI4UwseCNBpQxxMJ+t5HC9i2gjVvAGSvz7uRJBr92m4wFERVNnn79BMlWX5bFZpole1E3bXrXcfO5WcrRFQu0gDyrK38xI4gqSd", -1561089217)
               + var8.toUpperCase()
               + S.d("SWDSG2396J4=", -423716430)
               + var11
               + S.d("cKLqe3LSnw8=", 846228675)
               + var9
               + S.d("0WE=", -732721023)
         );
      }
   }

   private static String checkNerdyassPattern(String[] var0, String var1, int var2) {
      ArrayList var3 = new ArrayList();
      if (checkNerdyassQuickbuy(var0)) {
         var3.add(S.d("x7EfQPGE3qn1nLl/0EcXZg==", -1344546843));
      }

      if (checkNerdyassHotbar(var1)) {
         var3.add(S.d("nzWLPhKlRLi14Uvf", 2140803718));
      }

      if (checkNerdyassPing(var2)) {
         var3.add(S.d("R8M9iM5D7eU=", 1740026519));
      }

      return var3.size() >= 2 ? String.join(S.d("gnE=", 463237630), var3) : null;
   }

   private static boolean checkNerdyassQuickbuy(String[] var0) {
      return var0.length < 21
         ? false
         : S.d("PpNJifqD2Nb8dHdYcmdT3ksF53E=", 382008543).equals(var0[17])
            && S.d("wMsrkZ+JLt8xyQr2V+lkOkif5qDajA==", -385385028).equals(var0[18])
            && S.d("BsGiK+xhIwr2wD7ak1ktMQ==", -2037911792).equals(var0[19])
            && S.d("5gUHkXwouF3uVFXPnDig8rttmFKxEIL/", -1950186155).equals(var0[20]);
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
         String[] var1 = var0.split(S.d("GiA=", -747549795));
         return var1.length < 9
            ? false
            : S.d("DpXq0+u8/ZLQ3w==", -604070193).equals(var1[0])
               && S.d("Wmo1ArqxjYDDsOFz", 499009529).equals(var1[1])
               && S.d("qQMy0kiTcgbc1D8+", -1130409677).equals(var1[2])
               && S.d("Ux6E8jExl8a7AEiqq+o=", 2085995048).equals(var1[3])
               && (S.d("0OiDctZWZkg=", 891153514).equals(var1[8]) || S.d("TLnUrO1Lt67yOA==", 1516229860).equals(var1[8]));
      } else {
         return false;
      }
   }

   private static String checkDuckyPattern(String[] var0, String var1, int var2) {
      ArrayList var3 = new ArrayList();
      if (checkDuckyQuickbuy(var0)) {
         var3.add(S.d("i54PkztTPZ4yd0jTxEUPsQ==", 1784913491));
      }

      if (checkDuckyPing(var2)) {
         var3.add(S.d("ztin4IJrnvM=", -436784502));
      }

      return var3.size() >= 2 ? String.join(S.d("bSY=", -1608872458), var3) : null;
   }

   private static boolean checkDuckyQuickbuy(String[] var0) {
      return var0.length < 21
         ? false
         : S.d("Zj3x8X90J2BQuF8q3Hxrobm/GvcgOg==", -1064267991).equals(var0[1])
            && S.d("l2f4MaYsC0QRJagbchvjOpOKXt0Cx35IELA9pt7I", 1307459892).equals(var0[2])
            && S.d("mxfssv5yjx5GLs/pGzyamP34O30=", 1124457580).equals(var0[8])
            && S.d("myIPQ9f0ASSSjmB1TH6AVcNDnNQ=", -356901260).equals(var0[9])
            && S.d("n5ckp+7dhNwe2ikBK+Z5VH/QUYNbMeh1", 1482997294).equals(var0[14])
            && S.d("f/9b9gV5mtVjXD4M4d89dg==", 106515213).equals(var0[15]);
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
         var3.add(S.d("XDEJilMIjDkKhLko", 677805311));
      }

      if (checkElapsePing(var2)) {
         var3.add(S.d("7rtO+VgKOHs=", 1059408012));
      }

      return var3.size() >= 2 ? String.join(S.d("L+k=", -172530712), var3) : null;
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
         String[] var1 = var0.split(S.d("fHA=", -696986114));
         return var1.length < 9
            ? false
            : S.d("+0hijtqKwkM2Fw==", -438175457).equals(var1[0])
               && S.d("O54fgEGN6xnnrA==", -893415452).equals(var1[1])
               && S.d("nGEHN/gYYf42NQ==", -1839436384).equals(var1[4])
               && S.d("14RaQfL+RjaumbWr", 279306375).equals(var1[8]);
      } else {
         return false;
      }
   }
}
