package com.snowy.z;

import com.snowy.auth.S;
import java.util.Map;

public final class Recovered_3g {
   private static final String SUFFIX = S.d("QVRaDE7GdQnG/A==", 1743913183);

   private Recovered_3g() {
   }

   public static String key(String var0) {
      return var0 + S.d("ff79UHCz101mPA==", 1232790871);
   }

   public static void put(Map<String, Object> var0, String var1, String var2, String var3, String var4) {
      var0.put(var1, var2);
      var0.put(key(var1), line(var3, var4));
   }

   public static String line(String var0, String var1) {
      return S.d("vOtlDA==", 409739607) + var0 + '§' + S.d("6iGAqCIg", 879560908) + '§' + S.d("m28=", 1522476583) + var1;
   }

   public static String seconds(long var0) {
      double var2 = Math.round(var0 / 100.0) / 10.0;
      return (var2 == Math.floor(var2) ? String.valueOf((long)var2) : String.valueOf(var2)) + S.d("QLM=", 365574835);
   }
}
