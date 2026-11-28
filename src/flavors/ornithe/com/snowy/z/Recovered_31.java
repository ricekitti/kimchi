package com.snowy.z;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.snowy.auth.S;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class Recovered_31 {
   private Recovered_31() {
   }

   public static void handleSeraph(String var0, String var1, int var2, Recovered_41 var3) {
      if (var0 != null && !var0.isEmpty()) {
         Recovered_2s.async(
            () -> {
               Map var4 = new ConcurrentHashMap();

               try {
                  String var5 = var1;
                  if (var1.length() == 32 && !var1.contains(S.d("LxA=", -239919345))) {
                     var5 = var1.substring(0, 8)
                        + S.d("khQ=", -905960029)
                        + var1.substring(8, 12)
                        + S.d("/ik=", 417130380)
                        + var1.substring(12, 16)
                        + S.d("noM=", 126435569)
                        + var1.substring(16, 20)
                        + S.d("6VI=", 918665)
                        + var1.substring(20, 32);
                  }

                  String var6 = S.d(
                        "OKMi5EZ3Ks2P97LsS+6adSNy4dW/q09SBegYwio2ZidJLreo/jjIo7dERaomVDImvdvkBuk8/inzEGWqfLtTb2Avw4RHPg5y5Pl/CBrN0rgEb6LSZYYCJs4pPmOKVGtR",
                        593609515
                     )
                     + var0
                     + S.d("WqbkmUr1IyM=", -729865265)
                     + var5;
                  Recovered_2s.log(
                     S.d("5gGoISIj/oI+MLe69TtbH8G19HpeCtVhpR9qNWgR3iTIQx/qFJin/Q==", -787892392) + var6.replace(var0, S.d("ka8allio", 1760794324))
                  );
                  Recovered_5.HttpResult var7 = Recovered_5.get(var6, 5000);
                  int var8 = var7.code;
                  if (var8 == 200) {
                     var4 = parseSeraph(var7.json, var1);
                  } else if (var8 == 404) {
                     Recovered_2s.log(
                        S.d("kbfcEutK3Xh6aL2CGmBV+jn2QutrnBjCOmLUpQPq99Rr6c243J/BzVZFlUBfPAC0Mvv/IOGKXgD3j1zF2FpMAgRs", -371563015)
                           + var1
                           + S.d("Ax05qXwip2QnUloM", -1980492513)
                     );
                     var4.put(S.d("XrdO85TEPRfaNIVyR5s=", -1683262254), true);
                  } else if (var8 != 401 && var8 != 403) {
                     Recovered_2s.print(
                        S.d("Xnfp0lL/+4h/uwT+V/zHDBRkjq9A8UsLje0qI2zhYUUzfSvB3d0g7AMM7t9cSHL8SvkZ77TEXyvzCM3y+dgqEEU+zuvwZf8ldMA/e0ak21KThA==", -1022619345)
                           + var8
                           + S.d("crE1fPEiO4zskP5A1FUPOCAH4ykj9RxmmgknjqPItH/AyCquanQzDWxbYsUAr+90BleIpKzAw/95AQ==", -1473027510)
                     );
                     Recovered_2s.log(
                        S.d("cMYpKLWaeRiHcOyTZJ4tCCtTNFrh9A==", -758443353)
                           + var8
                           + S.d("tFJpJsTMHhIQGePCUascDIuVXsBTfOapPi3PkUL81R0ryUudxOXOfJl4z+1ZGdZd", -723785085)
                           + var1
                     );
                     var4.put(S.d("Hd5kW0Tp9I93SA==", 1386122230), true);
                  } else {
                     Recovered_2s.print(
                        S.d(
                              "8mii1DF/Kr8IE+aeOXcX7gf0ydRf5PSaq3KiPJK/3FqZVomHKD7O4KSRcma1PZ+HctO2H7pnRxHVM3nShyEolZxXhjiAooqdOGSUu8TwWvgDxGAUk+zmWTtw31o5gbhFEadTMg5zyfAVnEJMbMiVStrHiuQGUXbvft9aDl9JPvY8s74c/4UiQsD5vCHsnEuCS74=",
                              -705926392
                           )
                           + var8
                           + S.d("fzw=", 868680943)
                     );
                     Recovered_2s.log(S.d("LN/4yEwzYBNS1qBh/vYR4HMU4ODB1yT4V1ANMOF/Bk8spDAGPuntkJPItOu6wGHcR3VFEBnxpCGpZJnh3EDyQir3s1k=", -294164155) + var8);
                     var4.put(S.d("7OfLgAzkIaB/QA==", -493749066), true);
                  }
               } catch (Exception var9) {
                  Recovered_2s.print(
                     S.d(
                        "2XAsIZhNTBEiCZ0PgREZ4y3IsfrDS7wWOSA4TgyExU9NF0kHzJ2EIqvn2uYby0wlvz99Hv4cRRrIsaZcr17FVOjtgYdAchMTrqNbAMhPUVeomCuBQ/u08kCABzNkDHylevpaLdd5AlIAZMMFOzvpDV/68QwWxAFcfYv8CxLWmNTuM8uQ9ax8gnYOX6B4Dg==",
                        -349062325
                     )
                  );
                  Recovered_2s.log(
                     S.d("ozN5Tyr3cSCmVe6BygR7T00i6244ks0Fp/uGzzkhY48kg5TsZIZC6cwrPYVjXVJIh5Gxk/bX+NxLdfogofLTwkI1FKaMl4SoVFo=", 797600037)
                        + var1
                        + S.d("WaGgEw==", 1609983012)
                        + var9
                  );
                  var4.put(S.d("GsK7bjRbEGwdQg==", -100069471), true);
               }

               if (!var3.hasChangedEpoch(var2)) {
                  var3.addToOverlay(var1, var4);
               }
            }
         );
      }
   }

   public static Map<String, Object> parseSeraph(JsonObject var0, String var1) {
      ConcurrentHashMap var2 = new ConcurrentHashMap();

      try {
         Recovered_2s.log(S.d("71I2ajlaMGouwYbD1JNQrmPKmGYBgrPC6X33ere9ewnSrJJcvMSDZg==", -1330966408) + var1 + S.d("0SAvqA==", 1049378450) + var0);
         JsonArray var3 = Recovered_2k.jsonArray(var0, S.d("NFDtQjRvM48=", 842785293));
         if (var3 == null) {
            Recovered_2s.log(S.d("NIE/BTkpPTXioH7L4rPPZYj2DbMzkRQmHjc4G/qPdCdYHLvb8uVAlz84jW78WfkuvTY7GJ50ZjxZiYwnpGQrtA==", 1557437961) + var1);
            return var2;
         }

         if (var3.size() == 0) {
            Recovered_2s.log(S.d("79xZpfifAa0u6QbIq1hUS7FuDipldVvwzcbrPcYueTFqArj5cFYdQGPGJqoWUzbK7kzCh1XZeiCIvQ==", 1448710197) + var1);
            return var2;
         }

         JsonObject var4 = var3.get(0).getAsJsonObject();
         String var5 = Recovered_2k.jsonGet(var4, S.d("vEonQ5MOV0JhbMGBYUAKdA==", -1830026358), null);
         if (var5 != null) {
            if (!var5.isEmpty()) {
               String var6 = var5.substring(0, 1).toUpperCase();
               String var7 = getClientColor(var6);
               var2.put(S.d("NAsG1kVnOMKe1G4S", 752921033), var7);
            }
         } else {
            Recovered_2s.log(S.d("nPrhpyUdsY4ZGFQzBOhfpjkjBZQwa1ZMtuPXB28pBFmm7keVcUkmlR7YW8BAy8eB84cIu48JBh0W2CSomUaSf+GE2tv1qzFJgS/dEg==", 702894626) + var1);
         }
      } catch (Exception var8) {
         Recovered_2s.print(
            S.d(
               "5X50GyyWNbWBbGevxkWv6CY91WZOw9NonurEoBMTHwTLcvppjRR04uC4CJUgeEjSsQ1fTkOjF3D92SO3EU7TwdGFbnEXZjYNOB/E/MhKa75cuKwZgpbVdloyY2PcdTw534+v+1TxmXWC9Q9Ztu+qCvnVGQuCGcTFoVKSVtt5pwh8CZFD5Reyhwfsbm6fL8NzApBTdXGz1AdpmAV+b9RTnscv0AONMfBa4Nc=",
               -1156174101
            )
         );
         Recovered_2s.log(
            S.d("lSjJyO+6F8qsM9t6T9vtgIifRKjbuQXyjnuRqgjhtCREihONizpy7cGdkicS6JfFjFNhft2gJTcfaPHr", 732513720) + var1 + S.d("ngnEHw==", -1922307834) + var8
         );
         Recovered_2s.log(S.d("Iy0spxu020wAUSpU6Cv19yewrsRbVHbdEf6w6nkMDu7UtA==", 1119530587) + var0);
      }

      return var2;
   }

   public static String getClientColor(String var0) {
      switch (var0) {
         case S.d("YwI=", -1168856943):
            return S.d("ij8sMA==", 1928964337) + var0;
         case S.d("83k=", 984592724):
            return S.d("jIGjcA==", 200353733) + var0;
         case S.d("1ew=", 485946791):
            return S.d("US1OnA==", 308520060) + var0;
         case S.d("hNs=", 721689088):
            return S.d("wFYTtw==", -1438090339) + var0;
         default:
            return S.d("9ILlzw==", 754126954) + var0;
      }
   }
}
