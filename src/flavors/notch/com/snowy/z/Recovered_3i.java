package com.snowy.z;

import com.snowy.auth.S;
import java.util.Map;

public final class Recovered_3i {
   private static final String SUFFIX = S.d("a3Vy5zYwPe/swA==", -1547516717);

   private Recovered_3i() {
   }

   public static String key(String var0) {
      return var0 + S.d("5LCpRT6xKRJwsQ==", -625510689);
   }

   public static void put(Map<String, Object> var0, String var1, String var2, String var3, String var4) {
      var0.put(var1, var2);
      var0.put(key(var1), line(var3, var4));
   }

   public static String line(String var0, String var1) {
      return S.d("FVCuhg==", 1296289960) + var0 + '§' + S.d("OCLIPEpl", 457689704) + '§' + S.d("RCY=", 1943104441) + var1;
   }

   public static String seconds(long var0) {
      double var2 = Math.round(var0 / 100.0) / 10.0;
      return (var2 == Math.floor(var2) ? String.valueOf((long)var2) : String.valueOf(var2)) + S.d("cUo=", -944830376);
   }
}
