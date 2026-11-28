package com.snowy.z;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.snowy.auth.S;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class Recovered_46 {
   private static final String NICK_URL = S.d(
      "AoPPRKEmcMKDll6bOhFXIRPUTjJ3l5EC3q2ypNtzdMiHwOMvipLWpglz/7xPkHxF24inDbCSkDyVwv5FKa9c/VE2BZ+T/LAD3jZjWADslh29aPVJ", -279807300
   );
   private static final String HISTORY_URL = S.d(
      "KnROZnsHUPjZntLOuj6BC1fBhCEVOsJUtV/3S4vbCaEuKAIUfRf1ltvVrTiCtqSKIcAU83yTTQowD4/ZfEAryAbRzvj75Q==", -1499885316
   );
   private static volatile boolean reportedBadKey;

   private Recovered_46() {
   }

   public static void handleNick(String var0, String var1, String var2, String var3, int var4, Recovered_3x var5) {
      if (var0 != null && !var0.trim().isEmpty() && var3 != null && var3.matches(S.d("is2q+tmsN4UcsC4+baWZONuE/v9NP692c2fB+rU++yxmp8Yx", 242061774))) {
         Recovered_2t.async(
            () -> {
               try {
                  String[] var6 = denick(var0.trim(), var3);
                  if (var6 != null) {
                     applyDenick(var1, var2, var3, var6, S.d("9UHmZ7UTR4mXAezzkGSAVY+G", -250020345) + when(Long.parseLong(var6[2])), var4, var5);
                  }
               } catch (Exception var7) {
                  Recovered_2t.log(
                     S.d("GkwlE2B6CrEYn0+GArP6Dz+KoAJrsvNaFMiqF/WVwv7GlimK/GF55TtS4knK3W4h9rmSE6TCsUs8z8jIy3Q=", 870164226)
                        + var3
                        + S.d("SPFP6g==", -119562)
                        + var7
                  );
               }
            }
         );
      }
   }

   public static void handleKnown(String var0, String var1, String var2, String[] var3, String var4, int var5, Recovered_3x var6) {
      Recovered_2t.async(
         () -> {
            try {
               applyDenick(var0, var1, var2, var3, var4, var5, var6);
            } catch (Exception var8) {
               Recovered_2t.log(
                  S.d("QlJfjZluPr8UyfxJ4sO5Knvj7YCQzRlDRztQH6tH9rfGCfWxRWF2JUPiszgdwQ==", 179131154)
                     + var2
                     + S.d("L+Pnv1pa", 694799889)
                     + var3[0]
                     + S.d("1HYx2A==", 1450137947)
                     + var8
               );
            }
         }
      );
   }

   private static void applyDenick(String var0, String var1, String var2, String[] var3, String var4, int var5, Recovered_3x var6) {
      if (var6.isInOverlay(var1) && !var6.hasChangedEpoch(var5)) {
         Recovered_2t.print(
            S.d("yCmOpxoyOGelpuBXqY2IbTrPZ8VLjm7I56T8FIMF8LzfPhQBwE5MNwDvJnEWWPxpv4V2XUuM2Y8=", 753281284)
               + var2
               + S.d("ELJAXkfYXL3zjaQlIOgxxA==", 1196986469)
               + var3[0]
               + S.d("msFIexFcJSI=", -481823633)
               + var4
               + S.d("aYY=", 1026765140)
         );
         var6.linkReal(var3[1], var1);
         Map var7 = Recovered_2v.fetchStats(var0, var3[1], var6);
         if (var7 == null
            || Boolean.TRUE.equals(var7.get(S.d("2Zvgzbm3b/mBnVsO", -698339822)))
            || Boolean.TRUE.equals(var7.get(S.d("BXkYYsw+vzANcw==", -1018696772)))) {
            Recovered_2t.log(
               var4
                  + S.d("YUJxbA==", -192140790)
                  + var2
                  + S.d("xwm+ORlIo4s=", 1825954510)
                  + var3[0]
                  + S.d("IAJhCFQMuJZ1c5VyOjO2TSHhetLUnq+JyeIYE+2SJk2eyg7lzVHTZAEY/byu6Q==", -109135961)
            );
            var7 = new ConcurrentHashMap();

            for (Recovered_34 var9 : var6.getColumns()) {
               if (!var9.key.equals(S.d("kTArq3joCUnxEOXs", 92110657))
                  && !var9.key.equals(S.d("T1XR6bUFgb0=", -477254080))
                  && !var9.key.equals(S.d("SCOnoDA7Mqmom2TAfT7WeCHfmP0=", 1980149965))) {
                  var7.put(var9.key, S.d("kbu5AYi5", -1033042975));
               }
            }
         }

         Object var10 = var7.get(S.d("yAkUAjBrVsyqZUl9OdHKKDw7eKuTLzZlJ57DgiPm5XfzQdZPEHCenryp", -319054495));
         String var11 = var10 instanceof String && ((String)var10).length() >= 2 ? ((String)var10).substring(0, 2) : S.d("CPXZVQ==", -283525554);
         var7.put(S.d("P8InHu1DQXtXdUb5", -1030795290), false);
         var7.put(S.d("pVxTEjD1sW2lmYOYT+wWSQ==", -1915939279), var11 + var3[0]);
         var7.put(S.d("bVboczgD4XNbX3nPUpk314EuUcI0GExBE266aoG0LFE=", -1893019958), S.d("qVJvWA==", -1860067981) + var2);
         var7.put(S.d("c/Pad+JuoCbYuBUFNePtENMSawENzLhaf86c7edd2TKbbgWB+InVb3FR", 647758517), S.d("rDVeHg==", -2084866806) + var2);
         var7.put(
            S.d("/Bvbl/o059aqExNXRyGZSPqwZOg=", -1898885110),
            S.d("G6E85VfGc5D5K1KRfHEScABKsMpjeJE2KCJrvfvND8FXWV7v77eowcJx01OumH+6wK7xJ2KhBMKUGQ==", -332633149)
               + var3[1]
               + S.d("86c0bSB0B6R6fmRc6fcw9G/L7xcWKsFVotq6shuY9lrWZ8OsuCvTBA==", -1532579292)
         );
         if (var1.equals(var6.rowOf(var3[1]))) {
            if (var6.isInOverlay(var1) && !var6.hasChangedEpoch(var5)) {
               var6.addToOverlay(var1, var7);
               var6.onDenicked(var3[1], var3[0], var1, var5);
            }
         }
      }
   }

   private static String[] denick(String var0, String var1) {
      Recovered_5.HttpResult var2 = Recovered_5.get(
         S.d("LB9MtJJTyL5uokDeX1QaKMXq/ME7SrZnqkKHN2G/C1yzN9ub/qO6qFWqb1+DoR1frjwFc9Tf23ak53y3+rVE6AcOxTS06AV0gRhbCYOY3Vd8UW/y", -1922789676)
            + var1
            + S.d("688f71iiGqF3ng==", -1907210890)
            + var0,
         5000
      );
      if (var2.code != 401 && var2.code != 403) {
         if (var2.code == 200 && var2.json != null) {
            reportedBadKey = false;
            JsonArray var3 = Recovered_2i.jsonArray(var2.json, S.d("Yl06ztG0Jq6J1D1EYoQ=", 363508755));
            if (var3 == null) {
               return null;
            }

            for (JsonElement var5 : var3) {
               if (var5.isJsonObject()) {
                  JsonObject var6 = var5.getAsJsonObject();
                  String var7 = Recovered_2i.jsonGet(var6, S.d("rxXH8H/cL6Y=", -2118588068), null);
                  String var8 = Recovered_2i.jsonGet(var6, S.d("G7kzsSOxY8Y=", 1975321909), null);
                  if (var7 != null
                     && var8 != null
                     && !S.d("J6HizeVl0x8=", -469157861).equals(var7)
                     && !S.d("NfgdCppxFzA=", -928848550).equals(var8)
                     && var1.equalsIgnoreCase(Recovered_2i.jsonGet(var6, S.d("MBTJbhHiQqI=", -2054346663), var1))) {
                     Recovered_2t.log(S.d("l5ZAWHXAipso59Vhv6wpCyb+", 526076038) + var1 + S.d("WOEpxDEnm6c=", -311861406) + var7);
                     long var9 = var6.has(S.d("pOTLSd17wgWrzAmak/NJYlJy", 1392707264))
                           && var6.get(S.d("TU39dLgvPWisArGk23m00Vwv", -1302357851)).isJsonPrimitive()
                        ? var6.get(S.d("gzlZaQmfnmx+sv4wnZfpe2oS", 265892075)).getAsLong()
                        : 0L;
                     return new String[]{var7, var8.replace(S.d("O7E=", 1390310007), ""), String.valueOf(var9)};
                  }
               }
            }

            return null;
         } else {
            Recovered_2t.log(
               S.d("1J0uQbWyxPlSOjqsRTyd4zWtkiw83dmx6moIZw==", -631834074)
                  + var2.code
                  + S.d("jS/VuPlqdZSjQ9nqQoZmpXAEfxwuWLuACaexyqAsu8KmyA==", 559008076)
                  + var1
            );
            return null;
         }
      } else {
         if (!reportedBadKey) {
            reportedBadKey = true;
            Recovered_2t.print(
               S.d(
                     "ciuFaWjRDkh4Y6ssWvlY4RBOuE9IOUl0EYXnyFxgA6pfF62BDXKKNSKDEDoVLLFsyXvcKWHtVpAIxNIPSlbHIwCBqJa3zJux9UAhS7qzPO0JvkW4xaBIyNxu9Egk5SIGxEKiU1/QT6PcNyZQ3SqtDCDlzWI=",
                     -955312582
                  )
                  + var2.code
                  + S.d("giFJ7hC677jvc/9cvBP4biJhctGewRDizpVafZ11/0PLRKmBdB7FZLyRQFw9Yq4aO5aXQ+5NXAw=", -2031479315)
            );
         }

         return null;
      }
   }

   public static void history(String var0, boolean var1, String var2) {
      if (var0 == null || var0.trim().isEmpty()) {
         Recovered_2t.print(
            S.d(
               "KgCAF0E05zbaSczIjt+RatyJiC0kXcrz1MhKwkYZuEVRpTO7EpfxjrM4imymAifkEqAwK+FjxiEegLUZlbhJlsqZnbkZgTyxy2bjbIrlNBqmUOok+tAZXDPmDTh2UUG/4D4fVC9QXTG4GBKb4IHuM90b3/S7caNUlPE3tNd51+Sg4BL1TKsMr/iAj/aMbN0xUJveZqUoCoG5Xt8rEX8oOWOCE18jNYn4sDDuYjP/lNccQRHyN6CcZ2G9",
               1289899694
            )
         );
      } else if (var2 != null && var2.matches(S.d("xV0eI6xFWB5cduC7nkkBxHQmB/E61rATLWTSQW0zbpx9PX2K", 806888292))) {
         Recovered_2t.async(
            () -> {
               try {
                  Recovered_5.HttpResult var3 = Recovered_5.get(
                     S.d("WD7IpTfZGVe7/BCmMi1CojstY1LhL/TUxSgajGPul69O7J2A5xaq900VFVlXTE5ckoSoshkZNZjhlQedmoWdUpbOohWh8bAjiFc=", 1759493449)
                        + (var1 ? S.d("sl9x72aT8MT9tFYr", -849668142) : S.d("ke7MMW35PhKfIYI8da2lkg==", 1596034822))
                        + var2
                        + S.d("wSQ8T6nu2AAD2A==", 1893820679)
                        + var0.trim(),
                     8000
                  );
                  if (var3.code == 401 || var3.code == 403) {
                     Recovered_2t.print(
                        S.d(
                              "4xEg1ikTE22OiAxXs7E5IbVa68gPuJu84z/MUIF3Wsex8N0FridZrKXJVcqmL82copSSNn1WqnXol9NQWF6JM7mjB2IJYHibnIiV4pzUGbZClRPdHqQSRiLF0AV6+mmbHakRoaGjUGL5l1uX0T79dhW+bMQ=",
                              -1136916082
                           )
                           + var3.code
                           + S.d("zZ8v8w==", 807870820)
                     );
                     return;
                  }

                  if (var3.code == 429) {
                     Recovered_2t.print(
                        S.d(
                           "qe2fC2MHiAc4/dkIJdrDsqySp7bk6vtoaXjGxiwOBz9ufzq/QGpZTrili3Vn8m2L5RZYvAqags33wEDiDtdIyUyyc9yfXCjC4+hyLlCGisMYAr+Zd77XOXAXO23s/royzNzciH3oSDBJm1f+6G3egAynhGQOmzh+nakr05U5fXurT8w3E5t+Y8wcryPdoJf12FLL2tPqLOEHBBg1dFw=",
                           308983543
                        )
                     );
                     return;
                  }

                  if (var3.code != 200 || var3.json == null) {
                     Recovered_2t.print(
                        S.d("GZ48hw/nDhwvqFYhbQ7dqVZJ7lIoCP01TdxUUl2z+TJ0DJ/1/78RdEHTq3wk3sx+SMsygqKIRSTD89WhMBD9KKMPNJo/qET4hcepAO0c5c6INEX4", -1686757637)
                           + var3.code
                           + S.d("QjJ8Z0vmWx25+KVa0YdLSqPea9TXAdWJ", 519772813)
                           + var2
                           + S.d("VuM=", -1147579547)
                     );
                     return;
                  }

                  JsonArray var4 = Recovered_2i.jsonArray(var3.json, S.d("ZDUAqvVcj0B7CLJWuaM=", 695693541));
                  int var5 = var3.json.has(S.d("hDA2eDS8tMtOmg==", -195855689)) && var3.json.get(S.d("I67tIHHa9aFcpg==", -196325125)).isJsonPrimitive()
                     ? var3.json.get(S.d("U7ppD0cMffLPeA==", -2136884918)).getAsInt()
                     : (var4 == null ? 0 : var4.size());
                  if (var4 == null || var4.size() == 0) {
                     Recovered_2t.print(
                        S.d("Oy2aD9rbVp7/phvyZNJ5GvjTZgdg4jd/M9bARYz98YcEI2iCP5tkRd2vLQbp1Hqc1Qz0dA==", -587271165)
                           + (
                              var1
                                 ? S.d(
                                    "3FkVYO30AOlGH5Vw2fwJ8u4YlO4tVhWN6tNJF/Iab542NWqSadk7pwjK8MjlmN2ISg7naBdkmIPN5RtNKMqDlQ6lgQKD0/14uPoDKznXxXdt2MJW/Yk8GSMlXl/+CXmH",
                                    1317288169
                                 )
                                 : S.d("JKSawBzvK7Hv2i10QWjfsWi5IHujVZMB17vpFLYm8TYb7jGCUPVpXRRi8yvaZp+4X1zOjopetFq3ZXPHfJuECD4m5K6LWMIW8UiQWzwK", 463128017)
                           )
                           + var2
                           + S.d("G9FQ9RNO", 1805002006)
                     );
                     return;
                  }

                  Recovered_2t.print(
                     S.d("wBQlzD7U6Aa6sa1udDCxrm+qML8PEKnJgevPvlXS7VPPky4lkgFx+52I3Ybq5P7B/jA6/Q==", -972966398)
                        + (
                           var1
                              ? S.d("iHIx+rhfJCPKQqmhYpBe3O0pNvUuqTxpXuZF6Tugg5ILUpqVQP0iIg68Gs3KAjEx41S9Rw==", -1572135034) + var2
                              : S.d("5xedD5KeGwt58iBJZYUw64Ne92szG6bjFkorRmW+Jti6tNL0", 52765264) + var2
                        )
                        + S.d("rMH7F1Ycvsc=", 916242703)
                        + var5
                        + S.d("AD5DIGZ4FdRcKPG3ERwT4wNgHJIX6EiD5PcaWeRwBi6UAYk2TnFBIHXzx99YJWDALEY4qQ==", 1040264372)
                  );

                  for (JsonElement var7 : var4) {
                     if (var7.isJsonObject()) {
                        JsonObject var8 = var7.getAsJsonObject();
                        String var9 = Recovered_2i.jsonGet(var8, S.d("5arkZXM0TVM=", -670447468), null);
                        String var10 = Recovered_2i.jsonGet(var8, S.d("Lw9bTh5FCws=", 971797573), S.d("sC4=", -977172300));
                        String var11 = Recovered_2i.jsonGet(var8, S.d("Y3BjMLR4", -138443277), null);
                        String var12 = Recovered_2i.jsonGet(var8, S.d("fY8iBkaRzrc=", 1330169414), null);
                        long var13 = var8.has(S.d("NaMnLUjqk0PtDDiYQStmkJVb", -653950322))
                              && var8.get(S.d("uSkpAa0y8LlnlWI8/x95UC4D", 1916132589)).isJsonPrimitive()
                           ? var8.get(S.d("QzioPEm9jLjufd8AOdfMr/6n", -530024000)).getAsLong()
                           : 0L;
                        String var15 = var9 != null && !S.d("ylaGnpUMSzA=", 1528132681).equals(var9)
                           ? S.d("CXA72g==", 1182312324) + var9
                           : S.d("u8yg/1qBwQAuAGjIAn52lc4kEBih16Nn2JjcoXjzjXXygO8DTdt9XUL27kU=", -1827904036);
                        Recovered_2t.print(
                           S.d("4OzWFZ5K+GR27Ozu4lrNOZLCQWmgKAnb4FuNNngyxZHn5Vyd3asNp6r45RAeZAqWyq3LTdqpxlswihYWonw=", 326277806)
                              + (var1 ? var15 : S.d("H6bRUg==", 1532693084) + var10)
                              + S.d("cBUveonDvuY=", -30250567)
                              + when(var13)
                              + (var11 != null && !S.d("znNU3vRScu4=", -434585132).equals(var11) ? S.d("7d6bnQ==", -157628288) + var11 : "")
                              + (var12 != null && !S.d("JMLiQLaIYXQ=", 1998701606).equals(var12) ? S.d("kqSffA==", 777681356) + modeName(var12) : "")
                              + S.d("EjU=", 1756009151)
                        );
                     }
                  }

                  if (var5 > var4.size()) {
                     Recovered_2t.print(
                        S.d("K/432WBHj8M+QTaGPnyGIKHW9tfaAHhHW5VZhTueLdYu/w3Mv9DAUeBlpMtclj9Cjl3sM4WmrzhBc5kra83MoCU9Yz7GiT/e", 1431415057)
                           + (var5 - var4.size())
                           + S.d("SeF2PFjmnkCfN1Svr2A=", -822595005)
                     );
                  }
               } catch (Exception var16) {
                  Recovered_2t.log(
                     S.d("AHpNDaJKv9/iIJ5AfvjT7hcu8d0DXlPlrb7TKW3ko+hu4Wg80ugsvcvxfNQYyrh1rYRQ6w==", -516382884) + var2 + S.d("BQk3sQ==", -1683679260) + var16
                  );
                  Recovered_2t.print(
                     S.d(
                           "MQ6PAWCAemWtABarm0/qJn6oryQC/Ls/s8KWgfgPYcPPkT+5lzBO6zj/xi1g1wVTOni8AvcZqni5H6SZD+hqbneO43XuaUQEnRKLNtoUBVbonScYmUP3B6QlZTp1r+nS36hTfhUeUZh5mwpBTxU=",
                           -1777513612
                        )
                        + var2
                        + S.d("wMw=", 645400735)
                  );
               }
            }
         );
      } else {
         Recovered_2t.print(
            S.d(
                  "itdVHz6zEBc2B8fhK0w65kePyz6NBvT0KcPJCv2MIdNEY2MdV6P4GHh4EY0xZLZ5tgQp7D6bne/VoHiL9CaqwjaYZ0Kzmfud/eArCkau5X+WTHDgGEYzijWlZqtBabuJendSFw==",
                  246658220
               )
               + var2
         );
      }
   }

   public static String when(long var0) {
      if (var0 <= 0L) {
         return S.d("JYH6hrNcZTCw7ill/5Uin8DQ3NR6OQwh", -1285297750);
      }

      String var2 = new SimpleDateFormat(S.d("AfwO6GL0tnMb8lQuhMwVf40UizOwMB100wG4Apilc44=", 1921263515)).format(new Date(var0 * 1000L));
      long var3 = Math.max(0L, System.currentTimeMillis() / 1000L - var0);
      String var5;
      if (var3 < 3600L) {
         var5 = Math.max(1L, var3 / 60L) + S.d("RSZqNrS3Kw/wGg==", -34880806);
      } else if (var3 < 86400L) {
         var5 = var3 / 3600L + S.d("eheUacA+79GjOg==", 1233758211);
      } else if (var3 < 5184000L) {
         var5 = var3 / 86400L + S.d("Cx+V5VvsclK0bg==", -371937366);
      } else {
         var5 = var3 / 2592000L + S.d("0w47zZiq46KXS/Vv", 695425954);
      }

      return var2 + S.d("ekBQ/g==", -1937438599) + var5;
   }

   private static String modeName(String var0) {
      switch (var0) {
         case S.d("kQYUE5l8Gaa0wxuQ8gEg3LcY6FOBJqJiFGZnhs7jevgKtw==", 1668572365):
            return S.d("zV/tA2CV0TethA==", 1241752247);
         case S.d("S9//+pnlNUAPR3uvKaI7tne4r64sDuaVWvjF6PkwLMr4rQ==", -297385690):
            return S.d("jW2qEmXAxgJ0mXa9CVU=", 2077260216);
         case S.d("sAuKHFNMz8kysckA0a3UqTipxEzSakNg8MSc6zptRKub1ZJy", -1242831538):
            return S.d("XytYNVgW3K7oXGduyNc=", -1567199861);
         case S.d("h3TgPNgEpZMWNXWzlb7znkOSTcKAdGfB5QplbURJ66Cw3w==", -383746277):
            return S.d("iDGouyV5xiz3Skk8jL8=", 842486614);
         case S.d("VPJ6Q5+2eC3lZMkI+MeW8kC68/7BtoAX2bpZkWSNzas=", -552158849):
            return S.d("43FOaCK6", 732385532);
         default:
            return var0.replace(S.d("6a7bBS/UPpS/lM4RFu46ag==", 1957044180), "").replace('_', ' ').toLowerCase(Locale.ROOT);
      }
   }
}
