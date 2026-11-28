package com.snowy.z;

import com.snowy.auth.S;
import java.util.Map;

public final class Recovered_3l {
   private static final String SUFFIX = S.d("gU19o81f2jrN3g==", -637400379);

   private Recovered_3l() {
   }

   public static String key(String var0) {
      return var0 + S.d("OX3fNBoDq8+FyA==", -1757844627);
   }

   public static void put(Map<String, Object> var0, String var1, String var2, String var3, String var4) {
      var0.put(var1, var2);
      var0.put(key(var1), line(var3, var4));
   }

   public static String line(String var0, String var1) {
      return S.d("x0B9hQ==", 680104515) + var0 + '§' + S.d("8Cw2grTP", 204823644) + '§' + S.d("87I=", -502912558) + var1;
   }

   public static String seconds(long var0) {
      double var2 = Math.round(var0 / 100.0) / 10.0;
      return (var2 == Math.floor(var2) ? String.valueOf((long)var2) : String.valueOf(var2)) + S.d("Okw=", 529981737);
   }
}
