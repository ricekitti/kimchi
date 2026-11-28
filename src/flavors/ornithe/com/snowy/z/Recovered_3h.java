package com.snowy.z;

import com.snowy.auth.S;
import java.util.Map;

public final class Recovered_3h {
   private static final String SUFFIX = S.d("+vCApAqai3KsXw==", 311283123);

   private Recovered_3h() {
   }

   public static String key(String var0) {
      return var0 + S.d("hkd4EYmMdvfMJQ==", -1615590581);
   }

   public static void put(Map<String, Object> var0, String var1, String var2, String var3, String var4) {
      var0.put(var1, var2);
      var0.put(key(var1), line(var3, var4));
   }

   public static String line(String var0, String var1) {
      return S.d("UsBYJw==", -1722633890) + var0 + '§' + S.d("x04Gor0g", -204070398) + '§' + S.d("6EI=", -2063603342) + var1;
   }

   public static String seconds(long var0) {
      double var2 = Math.round(var0 / 100.0) / 10.0;
      return (var2 == Math.floor(var2) ? String.valueOf((long)var2) : String.valueOf(var2)) + S.d("vLQ=", 36347493);
   }
}
