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
         String[] var3 = var0.split(S.d("sJ8=", -358132542));
         if (var3.length < 14) {
            return null;
         }

         String var4 = checkNerdyassPattern(var3, var1, var2);
         if (var4 != null) {
            return S.d("mKTXvNgr1IiBImIxojFmIMOK", 1126123740) + var4;
         }

         String var5 = checkDuckyPattern(var3, var1, var2);
         if (var5 != null) {
            return S.d("C3LYgYe3l9e/Y//U", -1728404319) + var5;
         }

         String var6 = checkElapsePattern(var3, var1, var2);
         return var6 != null ? S.d("KhxOaju9cpnHWyfz0Xc=", 1952812214) + var6 : null;
      } else {
         return null;
      }
   }

   public static void performKnownSniperCheck(String var0, String var1, int var2, Map<String, Object> var3, Map<String, Object> var4, Consumer<String> var5) {
      String var6 = checkTargetSniperQuickbuy(var0, var1, var2);
      if (var6 != null) {
         String[] var7 = var6.split(S.d("2aw=", -1554893305));
         String var8 = var7[0];
         String var9 = var7.length > 1 ? var7[1] : "";
         Recovered_3h.put(
            var3,
            S.d("UtKyqvfTQWtcPOR0dHAT9Q==", -1733432340),
            S.d("hoHl3XGhqOM=", 239172315),
            S.d("StDSmB2sFgtyoGsKHXNgDrr0xqACRVyR", -1295347229),
            S.d("IIlSj0e8whCNV6z8KGTnufVVFkhw9idRFeiVKtWVTrO7oWGPGgolgaT9DQaHAB82K9SpLQ==", 2049105353)
               + var8
               + (var9.isEmpty() ? "" : S.d("UxyRcw==", -730515988) + var9 + S.d("m2Q=", 1863586335))
         );
         Object var10 = var4 != null ? var4.get(S.d("wSQd8Vgb+s8iNFOXMNq7YxdrxlPxnqtWZrc=", -1924099104)) : null;
         if (var10 == null && var4 != null) {
            var10 = var4.get(S.d("XwDa4hqzN3BYjQRP9NPsRQ==", -1294116477));
         }

         if (var10 == null) {
            var10 = S.d("jlzzSIbO5ow0H9U1uvA=", -107666983);
         }

         String var11 = var10.toString();
         var5.accept(
            S.d("wnCl+BUOAUohKZIYsyXHTKRPC12VhOJ1PG4lEtYJUGtzm3mbblzINIAYRqg6wCxatx16OcmXpVJjJ949sCMoOBDDfXpiV8TubXFOPRDhoAbBh82Oo4+i8svW", 1957839692)
               + var8.toUpperCase()
               + S.d("7QatcxYeT+U=", 2075971374)
               + var11
               + S.d("zG6XQpmA0DA=", 1338360466)
               + var9
               + S.d("RFk=", -1148839659)
         );
      }
   }

   private static String checkNerdyassPattern(String[] var0, String var1, int var2) {
      ArrayList var3 = new ArrayList();
      if (checkNerdyassQuickbuy(var0)) {
         var3.add(S.d("hmCEAMmYcwf8mxdK/Z0F9Q==", -791702749));
      }

      if (checkNerdyassHotbar(var1)) {
         var3.add(S.d("RDMD8bHHAGgRZFaM", 1921112979));
      }

      if (checkNerdyassPing(var2)) {
         var3.add(S.d("mhuyxLXDA/o=", -41905401));
      }

      return var3.size() >= 2 ? String.join(S.d("FRI=", -2075948626), var3) : null;
   }

   private static boolean checkNerdyassQuickbuy(String[] var0) {
      return var0.length < 21
         ? false
         : S.d("08fnKuxOwa2LLPgIsLYc+rBQgxg=", -1889123014).equals(var0[17])
            && S.d("dWdBraUVcSFSxVf4ZXNqgkUcgwPxYQ==", 1033238009).equals(var0[18])
            && S.d("IBz0U1d/lxgZe2q9N7hwUg==", 484635581).equals(var0[19])
            && S.d("aynPAD6kDq7nBBPFU4mw2X3XNY/TuxaG", 445848806).equals(var0[20]);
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
         String[] var1 = var0.split(S.d("oNA=", -1749800394));
         return var1.length < 9
            ? false
            : S.d("oT8L05QtpxCu0Q==", -1119255403).equals(var1[0])
               && S.d("5py6poBMMhW//gRB", 1848727470).equals(var1[1])
               && S.d("YjAHtVxzuxP3b3i+", -727035409).equals(var1[2])
               && S.d("9inTErjD1LmNWIxi1W4=", -1434870472).equals(var1[3])
               && (S.d("pmXTs+H+NRI=", -37799605).equals(var1[8]) || S.d("WOzvYSxej2y2Vg==", 1784412290).equals(var1[8]));
      } else {
         return false;
      }
   }

   private static String checkDuckyPattern(String[] var0, String var1, int var2) {
      ArrayList var3 = new ArrayList();
      if (checkDuckyQuickbuy(var0)) {
         var3.add(S.d("zh4uvnH84qQFoOaGfEQ5qw==", 525107445));
      }

      if (checkDuckyPing(var2)) {
         var3.add(S.d("Op/BLXW5dW4=", 539387031));
      }

      return var3.size() >= 2 ? String.join(S.d("jAg=", -1076267440), var3) : null;
   }

   private static boolean checkDuckyQuickbuy(String[] var0) {
      return var0.length < 21
         ? false
         : S.d("+uQpoRzLsah670esSlgrPUMUoxsgMw==", -676460440).equals(var0[1])
            && S.d("N+PfPoKxpIraXVF1lBXLiyvc6BV2Dwc/P+W06lOA", -90731934).equals(var0[2])
            && S.d("PQ9rOEG0C85MKWKG9/fsg/apKzw=", 2082957776).equals(var0[8])
            && S.d("Mmi1o6SOZnSrFZx+CcM55/0fE6Q=", 830920976).equals(var0[9])
            && S.d("dddH/MzMC2VkkwxoNpNxJ2UWkNRJu97p", -916607703).equals(var0[14])
            && S.d("x9jQy/1h1jdXbUs2awL1GA==", -195709347).equals(var0[15]);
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
         var3.add(S.d("B71oPloR9c0ChJry", 373521594));
      }

      if (checkElapsePing(var2)) {
         var3.add(S.d("EF4msHDKSpo=", 1838288722));
      }

      return var3.size() >= 2 ? String.join(S.d("DGo=", 2042108026), var3) : null;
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
         String[] var1 = var0.split(S.d("XDE=", -267417454));
         return var1.length < 9
            ? false
            : S.d("tgk3zTL94QWcmQ==", 2133104125).equals(var1[0])
               && S.d("EiSkUL32mHfITw==", 1991727770).equals(var1[1])
               && S.d("8TmizGe3aBJGKQ==", 1585861009).equals(var1[4])
               && S.d("VofyihKKgWVgBIkB", -1887400904).equals(var1[8]);
      } else {
         return false;
      }
   }
}
