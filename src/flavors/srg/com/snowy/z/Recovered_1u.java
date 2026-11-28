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
         String[] var3 = var0.split(S.d("NMw=", -1197867130));
         if (var3.length < 14) {
            return null;
         }

         String var4 = checkNerdyassPattern(var3, var1, var2);
         if (var4 != null) {
            return S.d("pfx5T7fEguVgnJJ5bCX2Nq8c", -598851889) + var4;
         }

         String var5 = checkDuckyPattern(var3, var1, var2);
         if (var5 != null) {
            return S.d("lAT8BKVDL3nfroFT", -1448393568) + var5;
         }

         String var6 = checkElapsePattern(var3, var1, var2);
         return var6 != null ? S.d("jDjpMD9ZwU3/jv2J8wU=", -927172553) + var6 : null;
      } else {
         return null;
      }
   }

   public static void performKnownSniperCheck(String var0, String var1, int var2, Map<String, Object> var3, Map<String, Object> var4, Consumer<String> var5) {
      String var6 = checkTargetSniperQuickbuy(var0, var1, var2);
      if (var6 != null) {
         String[] var7 = var6.split(S.d("1U8=", -879584210));
         String var8 = var7[0];
         String var9 = var7.length > 1 ? var7[1] : "";
         Recovered_3g.put(
            var3,
            S.d("LVjJpJCvHFZK3tX3+gbbHQ==", -428461516),
            S.d("v73d3XMZ+zA=", -462012951),
            S.d("R5f1knNtjmkbLNUVZsL8iu1JyoToA6QQ", 550700892),
            S.d("OPo7DUA4OLhT1Ikn86PWT6x06ssD9bHWXoBjmaWmijub1AaUBIl8OgOa8JHedxqznffPDA==", 369026250)
               + var8
               + (var9.isEmpty() ? "" : S.d("u+4oWw==", 1307329380) + var9 + S.d("a/w=", 1381316269))
         );
         Object var10 = var4 != null ? var4.get(S.d("skHnU0miItSqMOct1N8KfWppQ5pJGGo4gIc=", -1392943354)) : null;
         if (var10 == null && var4 != null) {
            var10 = var4.get(S.d("X/yyHHGn4V5zJhBK2jPEOA==", -1331067328));
         }

         if (var10 == null) {
            var10 = S.d("GhwzjZyQf/j9vwBD74M=", -458089285);
         }

         String var11 = var10.toString();
         var5.accept(
            S.d("31cx76/gjmbK8AsgWmctCvrpi3YglpA04anNaX9LrmwpQJrZSjpJA+hgOwLv9G0dWsTXERXxzNolPyMXfA9uIgH6pxXrA0+uAKOzbYWiirSvGpSjjs/YRdzv", -639524739)
               + var8.toUpperCase()
               + S.d("IqyQYzaLQJc=", 1537700325)
               + var11
               + S.d("Q4E7DonjRx4=", -181064620)
               + var9
               + S.d("hhk=", 959624266)
         );
      }
   }

   private static String checkNerdyassPattern(String[] var0, String var1, int var2) {
      ArrayList var3 = new ArrayList();
      if (checkNerdyassQuickbuy(var0)) {
         var3.add(S.d("MCaIi9WmX7tLcNyHTqbEkA==", -1908860378));
      }

      if (checkNerdyassHotbar(var1)) {
         var3.add(S.d("PFGh5J4fu+WlS0N1", -1609414118));
      }

      if (checkNerdyassPing(var2)) {
         var3.add(S.d("L3CSNbkT/5o=", 435653181));
      }

      return var3.size() >= 2 ? String.join(S.d("uGs=", -55973160), var3) : null;
   }

   private static boolean checkNerdyassQuickbuy(String[] var0) {
      return var0.length < 21
         ? false
         : S.d("uBphFCvyHyrknxQXoQ6xc5d/V5c=", 1906949227).equals(var0[17])
            && S.d("7WQPFfsS0OM+3wrAWWPxpCcpiyil7A==", -261985833).equals(var0[18])
            && S.d("H6zeX1P6hHbT/hU8wH5oww==", 421779572).equals(var0[19])
            && S.d("HvmGCmanfAPxxTNqZ8csouUf3Mwf4jjB", 1958254378).equals(var0[20]);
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
         String[] var1 = var0.split(S.d("sCM=", 780795379));
         return var1.length < 9
            ? false
            : S.d("zgRmLCi8Wg7lVw==", 761074242).equals(var1[0])
               && S.d("0qU/6FZulBBjrvgg", -71377969).equals(var1[1])
               && S.d("whKZt46DkaeWDXNE", -2112388732).equals(var1[2])
               && S.d("wRzSvFEz5Ovfrt4Zc5s=", 353788549).equals(var1[3])
               && (S.d("QdP0y2pcwaU=", -2128571234).equals(var1[8]) || S.d("HL4y5yqGPzsiBg==", -438056498).equals(var1[8]));
      } else {
         return false;
      }
   }

   private static String checkDuckyPattern(String[] var0, String var1, int var2) {
      ArrayList var3 = new ArrayList();
      if (checkDuckyQuickbuy(var0)) {
         var3.add(S.d("ys3EOj610L5PciK6k9v22Q==", 343937903));
      }

      if (checkDuckyPing(var2)) {
         var3.add(S.d("jWOwO4MoqVE=", -2078381710));
      }

      return var3.size() >= 2 ? String.join(S.d("Eo4=", -1175318100), var3) : null;
   }

   private static boolean checkDuckyQuickbuy(String[] var0) {
      return var0.length < 21
         ? false
         : S.d("gQ3XXQ/LRXG7LidKj5sUpMuPYIZlNg==", -1031627211).equals(var0[1])
            && S.d("9loyYYId/+FnOYSlM4PdneLAzceo/MehmtbZr6yN", -2012627013).equals(var0[2])
            && S.d("0xRygtP/BbLDYNCXA1+8rsv/t1A=", -252874927).equals(var0[8])
            && S.d("AHtCUV/yEvxOL9zFvxBF2eB+XJA=", 220023630).equals(var0[9])
            && S.d("gQvtqZ+sPvQrruVd5biSVH9w2rKZ98IW", -835340838).equals(var0[14])
            && S.d("jV0BAukaXVQINLjG1rlftA==", 1051158215).equals(var0[15]);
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
         var3.add(S.d("9McFhvbsFybVY4Qk", 1349744369));
      }

      if (checkElapsePing(var2)) {
         var3.add(S.d("VyNaDctRQDY=", 1523412078));
      }

      return var3.size() >= 2 ? String.join(S.d("2Hc=", 1012253376), var3) : null;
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
         String[] var1 = var0.split(S.d("vDU=", 828390143));
         return var1.length < 9
            ? false
            : S.d("3ptf1XSTJhpyMw==", 729615755).equals(var1[0])
               && S.d("Mdg+/IMTHp5oIQ==", 2026892061).equals(var1[1])
               && S.d("bYxJsidArc2lpA==", -732926621).equals(var1[4])
               && S.d("sy80FrnLZfdcPdof", 1418979749).equals(var1[8]);
      } else {
         return false;
      }
   }
}
