package com.snowy.auth;

import java.util.Base64;
import java.util.concurrent.ConcurrentHashMap;

public final class S {
   private static final ConcurrentHashMap<String, S.Done> DONE = new ConcurrentHashMap<>(8192);

   private S() {
   }

   public static String d(String enc, int seed) {
      S.Done done = DONE.get(enc);
      if (done != null && done.seed == seed) {
         return done.value;
      }

      String value = decode(enc, seed).intern();
      if (done == null) {
         DONE.putIfAbsent(enc, new S.Done(seed, value));
      }

      return value;
   }

   private static String decode(String enc, int seed) {
      byte[] b = Base64.getDecoder().decode(enc);
      int n = b.length / 2;
      char[] out = new char[n];

      for (int i = 0; i < n; i++) {
         int c = (b[2 * i] & 255) << 8 | b[2 * i + 1] & 255;
         out[i] = (char)(c ^ mix(seed, i));
      }

      return new String(out);
   }

   static int mix(int seed, int i) {
      int m = seed + i * -1640531527;
      m ^= m >>> 15;
      m *= 739982445;
      m ^= m >>> 13;
      return m & 65535;
   }

   private static final class Done {
      final int seed;
      final String value;

      Done(int seed, String value) {
         this.seed = seed;
         this.value = value;
      }
   }
}
