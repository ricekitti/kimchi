package com.snowy.auth;

import java.util.Base64;
import java.util.concurrent.ConcurrentHashMap;

public final class S {
   private static final ConcurrentHashMap<String, S.Done> DONE = new ConcurrentHashMap<>(8192);

   private S() {
   }

   public static String d(String var0, int var1) {
      S.Done var2 = DONE.get(var0);
      if (var2 != null && var2.seed == var1) {
         return var2.value;
      }

      String var3 = decode(var0, var1).intern();
      if (var2 == null) {
         DONE.putIfAbsent(var0, new S.Done(var1, var3));
      }

      return var3;
   }

   private static String decode(String var0, int var1) {
      byte[] var2 = Base64.getDecoder().decode(var0);
      int var3 = var2.length / 2;
      char[] var4 = new char[var3];

      for (int var5 = 0; var5 < var3; var5++) {
         int var6 = (var2[2 * var5] & 255) << 8 | var2[2 * var5 + 1] & 255;
         var4[var5] = (char)(var6 ^ mix(var1, var5));
      }

      return new String(var4);
   }

   static int mix(int var0, int var1) {
      int var2 = var0 + var1 * -1640531527;
      var2 ^= var2 >>> 15;
      var2 *= 739982445;
      var2 ^= var2 >>> 13;
      return var2 & 65535;
   }

   private static final class Done {
      final int seed;
      final String value;

      Done(int var1, String var2) {
         this.seed = var1;
         this.value = var2;
      }
   }
}
