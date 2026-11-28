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

public final class Recovered_2v {
   private static final String NICK_URL = S.d(
      "KHhBkZX6nAtvD0kfC5mSzGWUTQvuo5jbFYTSKvLfObFiJ5yejxdVQerxVPuwUEKWFR00JT8tH8zGz+LPmnp+aFC/8DyQ9rXyKjK+eJR1mNLa1uSr", -1768543156
   );
   private static final String HISTORY_URL = S.d(
      "kNjjyVeevbgZYS9PIvOdePw70UQejLdU5iChYHDcUkk+BQShW48CHbubKztPPJ5bnZRSKqw2hLw30CuvdZ/48jcOZuwgLQ==", -1386918652
   );
   private static volatile boolean reportedBadKey;

   private Recovered_2v() {
   }

   public static void handleNick(String var0, String var1, String var2, String var3, int var4, Recovered_3b var5) {
      if (var0 != null && !var0.trim().isEmpty() && var3 != null && var3.matches(S.d("Bo+f8aAcOfG/hVpbDhE//zT46LSQcv0ri5+NZNPlpvZS6FCr", 1421354380))) {
         Recovered_36.async(
            () -> {
               try {
                  String[] var6 = denick(var0.trim(), var3);
                  if (var6 != null) {
                     applyDenick(var1, var2, var3, var6, S.d("YF2b+tgg8mMSohIyseWjqcbt", -763740208) + when(Long.parseLong(var6[2])), var4, var5);
                  }
               } catch (Exception var7) {
                  Recovered_36.log(
                     S.d("yZh14rJ0kIhm1w5ELWGNOQSNjFMvw2uC7QsUW9yOxo2eNQtr6BUlwXi9BlKIpFosxN0pXqNhE7vrhH01fT4=", -281336471)
                        + var3
                        + S.d("2Vrzcg==", -740940881)
                        + var7
                  );
               }
            }
         );
      }
   }

   public static void handleKnown(String var0, String var1, String var2, String[] var3, String var4, int var5, Recovered_3b var6) {
      Recovered_36.async(
         () -> {
            try {
               applyDenick(var0, var1, var2, var3, var4, var5, var6);
            } catch (Exception var8) {
               Recovered_36.log(
                  S.d("cJqNMmmGvYPsK4zjfhZ2a/s+EjDU2ZNlCcYju8lXkGGxCasUgEEH9Sx+ab13bQ==", -762676957)
                     + var2
                     + S.d("uK4egCgc", -1840841776)
                     + var3[0]
                     + S.d("V1yVSw==", 947065344)
                     + var8
               );
            }
         }
      );
   }

   private static void applyDenick(String var0, String var1, String var2, String[] var3, String var4, int var5, Recovered_3b var6) {
      if (var6.isInOverlay(var1) && !var6.hasChangedEpoch(var5)) {
         Recovered_36.print(
            S.d("nI+R3Nb/5EKidnLmf3oIOi5B+mA9ozQWd22sBWht1uNhBYtDV0lA5TATuIfK1R38GGQyjAG6ZZ4=", 1590055146)
               + var2
               + S.d("hnXZ2Ird3vLtI5xevyqPmw==", -1046829990)
               + var3[0]
               + S.d("sn0c47dJEek=", 700610967)
               + var4
               + S.d("2WU=", 1963058964)
         );
         var6.linkReal(var3[1], var1);
         Map var7 = Recovered_2x.fetchStats(var0, var3[1], var6);
         if (var7 == null
            || Boolean.TRUE.equals(var7.get(S.d("Y4BqSmrFhIjdvF+h", -1785291468)))
            || Boolean.TRUE.equals(var7.get(S.d("iwpoenJ8U6AyKQ==", -1848479253)))) {
            Recovered_36.log(
               var4
                  + S.d("PVzb8w==", -311916425)
                  + var2
                  + S.d("zWqAv4mLv5k=", 94262474)
                  + var3[0]
                  + S.d("nkkHnWJwvP8OT+mob/bdXlxfLtw62Szh2gAjuexIuru4RqyCj/2fs8UZyHdkyw==", 1030190567)
            );
            var7 = new ConcurrentHashMap();

            for (Recovered_37 var9 : var6.getColumns()) {
               if (!var9.key.equals(S.d("93QC/Bm0mAYUm8X8", 950321173))
                  && !var9.key.equals(S.d("R86EWdO9F30=", -738823291))
                  && !var9.key.equals(S.d("YlKKGcI9xQ5aUMf/+PB8QA8SjGU=", -330212902))) {
                  var7.put(var9.key, S.d("yhA1DGSy", -1280019982));
               }
            }
         }

         Object var10 = var7.get(S.d("FMG2xDSdjjSaiz4RNSsQyJY5+ZWgibVpn8M3XVksyXkr7RnCcMl0aZt+", 1795571369));
         String var11 = var10 instanceof String && ((String)var10).length() >= 2 ? ((String)var10).substring(0, 2) : S.d("uSGDpA==", -1897001696);
         var7.put(S.d("7x0slPaH1++tHkLJ", -1969573519), false);
         var7.put(S.d("jGhJ2hZYkqMYRiXooqAa4w==", -108269086), var11 + var3[0]);
         var7.put(S.d("2ZFjGji429CKRF2VKd0og92+M0PN6HLmrhsyq3KXzxA=", 556527633), S.d("zSwevg==", 1713236175) + var2);
         var7.put(S.d("PsSfZwp21myqxaI46tEQ04qMyrbiZc+j4iMm4XivoUvNvTuDwpOqRjpQ", -915538305), S.d("bDFT2A==", -151300526) + var2);
         var7.put(
            S.d("tI+IsTdrWqXBC/+DXWP+Yt5K+D4=", 1333432500),
            S.d("otMXHBkANMuGdrCmwmm534W/VRJBc2VT2Tuxeqv5/LZ9gdKnlRljW2GA5qz0wYUN6tioaG8CNI4ACg==", 346306782)
               + var3[1]
               + S.d("5sgK2FTvfsPQrvHbTS3cS8tAypPAOw1bmmI+ieDHCgIzf6YL+tLHfw==", 1659771838)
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
      Recovered_2w.HttpResult var2 = Recovered_2w.get(
         S.d("6P+2Vt/ZnK7kzDInaybV2JMN2ppQDERLLBugAY3cY3ZsI9AhQaD7uBZ9mONButyBKTFFIg2Il75eHIYjuHrsk9UiTFojaCZ9+6iN+Y+1Kiz4N9e2", 1701030305)
            + var1
            + S.d("Eo6asIAmY0MEIQ==", 1190826143)
            + var0,
         5000
      );
      if (var2.code != 401 && var2.code != 403) {
         if (var2.code == 200 && var2.json != null) {
            reportedBadKey = false;
            JsonArray var3 = Recovered_3q.jsonArray(var2.json, S.d("setI95CrFfwYNXv+WfU=", 1986118467));
            if (var3 == null) {
               return null;
            }

            for (JsonElement var5 : var3) {
               if (var5.isJsonObject()) {
                  JsonObject var6 = var5.getAsJsonObject();
                  String var7 = Recovered_3q.jsonGet(var6, S.d("eqGz1lVW2Qg=", -1594813839), null);
                  String var8 = Recovered_3q.jsonGet(var6, S.d("C9B6Ynfn1ys=", -968386528), null);
                  if (var7 != null
                     && var8 != null
                     && !S.d("YlBQoKhTzDw=", -130274763).equals(var7)
                     && !S.d("LZMM1r5jM5s=", 448907177).equals(var8)
                     && var1.equalsIgnoreCase(Recovered_3q.jsonGet(var6, S.d("jTxSS9P5Kko=", 1136634853), var1))) {
                     Recovered_36.log(S.d("TlBeV7KLEKRBxZTYdBXkGBv0", -716591695) + var1 + S.d("lZOMQvAu20A=", 1927969894) + var7);
                     long var9 = var6.has(S.d("gbgxlEUGEEfqwVfUnqnLVZGw", -45881227))
                           && var6.get(S.d("nWyrZd+59+SUbAA1ZNBlYHhc", -577798320)).isJsonPrimitive()
                        ? var6.get(S.d("OyzDiE/hk8oDBC2byvGsrjW/", 1076551949)).getAsLong()
                        : 0L;
                     return new String[]{var7, var8.replace(S.d("oMg=", 1765888495), ""), String.valueOf(var9)};
                  }
               }
            }

            return null;
         } else {
            Recovered_36.log(
               S.d("IPXckKWalrgIfIt+Cv+f95ON3jLjC9/2b96JrQ==", -1593659163)
                  + var2.code
                  + S.d("GrAb4LchFR8CPhqCqkU93ozxJ7g14vP7fl0+XCajuNqThw==", 1256162145)
                  + var1
            );
            return null;
         }
      } else {
         if (!reportedBadKey) {
            reportedBadKey = true;
            Recovered_36.print(
               S.d(
                     "Q+XLflbCHAVrPqc3e1mmGJoMaeQDyRNAg3nNsExc38iI839KldG7clKEdf9nLvoCqJDF4dKvirzTT9pisQNPbQvdbAp4uWdWxYysInyPb14utDoj70zRQN35yHTc035+hWEWYSw62SluJzzEvfiycNxpTuA=",
                     1741254956
                  )
                  + var2.code
                  + S.d("K5leFnhwq+O4v9mDHW0qeHsaBwRw4+9IOfAGwqFQNBCzyI4zFL/Df5yWL3Ht10DdqutWji8wroM=", -415307791)
            );
         }

         return null;
      }
   }

   public static void history(String var0, boolean var1, String var2) {
      if (var0 == null || var0.trim().isEmpty()) {
         Recovered_36.print(
            S.d(
               "WAz2EyVtbaZTvZqDIIPhl/UMfsrm6UeGFQxrPjbizBKxbch7EVIp4trLFjOFQtCD5mcuGlki+YdRdDkVQX6kiJqeo7XYzJKKWUXwjhJp/fekGsry3XVUsNweREWvLETvTORg8OwAfaQv3ia3bDl5YbrhZ1uKgTJG5l3pNACrZhNj+ulIYVNhV64a2knd1b/Am/noqFN4SV1zcRpi7fY9oCJ0oksnYrVHJclz3BrtDpaMlEP2eZtH/QJ6",
               -417242844
            )
         );
      } else if (var2 != null && var2.matches(S.d("vTusACrLxMRAjP5PpRPdddv8AgrgXJRkiu9KxFe+SovXzsis", -1038321840))) {
         Recovered_36.async(
            () -> {
               try {
                  Recovered_2w.HttpResult var3 = Recovered_2w.get(
                     S.d("myEhP5V0jwP7pFEcgi0sl+L+7iXSCP7nrzAh2razOCDhKxupWsp5n23116j2m8v2SH4YfoE9ZU4wSS0LVtSqnOcdsvIxpxs3biA=", 1016035426)
                        + (var1 ? S.d("cEmYRIzJBlB751nk", 1655301702) : S.d("TuNzBGaI3incFWR84dgDZA==", 1247598860))
                        + var2
                        + S.d("kvPzCvWmpCgp1g==", -1098888137)
                        + var0.trim(),
                     8000
                  );
                  if (var3.code == 401 || var3.code == 403) {
                     Recovered_36.print(
                        S.d(
                              "FDzEOk6dBt96Rak6NBHJ59/XyXQpQOqPYGGsE4hM2J6LyATrGbLn/95alXQ5geNu/hcwQROdGex9WH6RTgTQ/QeDEnNHMnAm9lxJ6xYWotxVb0foIANM8H/Cjf5xjwqf9lqpcbkZ3sm/ip1zJ7vd5V7u3nQ=",
                              -1865084029
                           )
                           + var3.code
                           + S.d("UDyftw==", -1268190645)
                     );
                     return;
                  }

                  if (var3.code == 429) {
                     Recovered_36.print(
                        S.d(
                           "aygbSCO3kq0qhDRKmvSf+1yIKkvFlJa5gaHScyVpLtgSHwddMNsi/w9l3uEhULta4rYjeoKzFgdzfEeFaOJUbmHNwXu4klkEZ0Fv6KLudmCU7ZQrfLRp9W+QPdwDRVcRcJbiQ0LaXpN6EPvsOCKnyI34XBxd7TIfa4fEGjq1aNkwcO2s0yJ3RnpxBlyj4gsQbzJ5VAtLSWfrRyRwU5o=",
                           -2099881466
                        )
                     );
                     return;
                  }

                  if (var3.code != 200 || var3.json == null) {
                     Recovered_36.print(
                        S.d("uFzf+CxbZIHNtu/c7DLCZv4Lu62JmXo5gw/AIXA8ekdUMj3k04YaWKuVMHWRFURB2yRVp6veQ8Wikun0hCYkaCIqOS4pAehq9QUqjlt182TXzrhQ", 2006435941)
                           + var3.code
                           + S.d("q5UNpAhhiOlVcmWpKIevJLALMtw5NsFW", 328708468)
                           + var2
                           + S.d("U2s=", 1243099981)
                     );
                     return;
                  }

                  JsonArray var4 = Recovered_3q.jsonArray(var3.json, S.d("FQVRigrGh9UzupyPoIg=", -897434970));
                  int var5 = var3.json.has(S.d("T35LlJwvBUGOPg==", 1567693433)) && var3.json.get(S.d("W/c3zF8DJonPbw==", 1393155397)).isJsonPrimitive()
                     ? var3.json.get(S.d("l6sqSSrFiUv8wg==", -1172034479)).getAsInt()
                     : (var4 == null ? 0 : var4.size());
                  if (var4 == null || var4.size() == 0) {
                     Recovered_36.print(
                        S.d("tPJcoOpgbe04oTUazJUP5vytQYBlUMXcMThEMOzvIMaSD1DfldQ16sC+ZXgVfHQG/M2QVQ==", -2089572545)
                           + (
                              var1
                                 ? S.d(
                                    "N3JspG8ayyPWREJi9XIHM/1jzVgorFfOm71WnGIVK65HqdVRFQeTWeh0mcFMqPWfoxvuINmrpM5y6+VPEFnx+Jq5/ZjZlo4ImP6zz0j26/864DcW4bpKXllS9LbPJpWc",
                                    2098704645
                                 )
                                 : S.d("4JML2jIKXxy7ANLU4pJm/M4ZRRiEZ60shnOjm7R6/mZL0HPf5gPvj98yOzFfdyITbqqwMnnBwFPqKMzPKYDV9Xk4ANfsPDgHxRInPz3X", 1686735943)
                           )
                           + var2
                           + S.d("8nTuJib0", 346445623)
                     );
                     return;
                  }

                  Recovered_36.print(
                     S.d("ZUbJ8eFgWNiy3phgza8BneHOP1+OnE4tgkgzPCHeaapOOV5voPMEJE1dnpUOcF8ZZUbf8Q==", 936043265)
                        + (
                           var1
                              ? S.d("U+3Fvp4vBfoE4u+jbRnGYVYjp9t7q2sRKZUqPhVeJUfccq1p1OpgP8p2TfWXnj5/05fHPQ==", 1214565125) + var2
                              : S.d("10UnfDIJ9/XIgH+YabrVqRxNd0qSq7Qt/ccNVW/GT061DMI+", 1418697166) + var2
                        )
                        + S.d("Lp4y6vMI54o=", -968954065)
                        + var5
                        + S.d("xjD6UHNgN3/e6Nl1rXp8KZe2skzbBp8/FNOgKSc3VwKJalTOQK4PEQcF+lPU2vbeGmqxVQ==", 390378326)
                  );

                  for (JsonElement var7 : var4) {
                     if (var7.isJsonObject()) {
                        JsonObject var8 = var7.getAsJsonObject();
                        String var9 = Recovered_3q.jsonGet(var8, S.d("rLBrI6RWYuk=", -1631843977), null);
                        String var10 = Recovered_3q.jsonGet(var8, S.d("1fSLLgzihmg=", -701187272), S.d("4KI=", 849112683));
                        String var11 = Recovered_3q.jsonGet(var8, S.d("CAqh1QAN", 2009767311), null);
                        String var12 = Recovered_3q.jsonGet(var8, S.d("qY7ijSDOYmI=", 755435057), null);
                        long var13 = var8.has(S.d("VbfNnf3X1ZBXL3q6rQjNzotk", 239284270))
                              && var8.get(S.d("p32i6iJqPVGU9m6qE1aux+Gj", -2045725930)).isJsonPrimitive()
                           ? var8.get(S.d("33K/OnrL6ZPoO4tYrgr91VQm", -1172907329)).getAsLong()
                           : 0L;
                        String var15 = var9 != null && !S.d("4ADYrNzG3cY=", -1563229202).equals(var9)
                           ? S.d("fUdASQ==", -1088487548) + var9
                           : S.d("/gKg6RF7ltahz4WhehiCXZoZRFy0BOL4/MUY4KtD0bd9yeh9yqAFjk4CiKg=", -2021870807);
                        Recovered_36.print(
                           S.d("xStuGw5ow4UeUGfaSoh3cLEeJ/uAXyawvoJ4aq3GpJ0ozVzvEx8gq7Qn6yj0yPL3c2DslulnJ4b40MSTqck=", 927540711)
                              + (var1 ? var15 : S.d("8pWy3w==", -854520919) + var10)
                              + S.d("fXpqYFxVBu0=", 305163832)
                              + when(var13)
                              + (var11 != null && !S.d("C4IH9kmTJiM=", 938297770).equals(var11) ? S.d("9hrvVw==", 1786234963) + var11 : "")
                              + (var12 != null && !S.d("pZ8xeVmGZsc=", -1104540882).equals(var12) ? S.d("G6Q1RQ==", 1890908159) + modeName(var12) : "")
                              + S.d("44U=", 1731628495)
                        );
                     }
                  }

                  if (var5 > var4.size()) {
                     Recovered_36.print(
                        S.d("XZRujK1ECgtEYy4Cr23yg5db99byxGceS4uquFSJlOpn5+DpwVGOvwb7cCY2xHogf6wufZB6T29I/+6jE1MPf3QIe4RADjik", 605718595)
                           + (var5 - var4.size())
                           + S.d("4xk0W90sqnPNNQXmbGQ=", -65156883)
                     );
                  }
               } catch (Exception var16) {
                  Recovered_36.log(
                     S.d("g1w8zYI2mnP6LKFJh24IBW/xLG/voOvNHxsap0w+rtzViVUm8PJYfQPEzxOXNXYJIAKusA==", 1763089666) + var2 + S.d("Gc89dw==", -2147280765) + var16
                  );
                  Recovered_36.print(
                     S.d(
                           "rTx4Prc1Ubti+ssG8hPInQpkvzAFNCXT1il7SvhO6hPRb+iC8ynlrIw1X0mnKv5eXWN9eQ4EamezDoqXkUoIr+LjnivY4BExco9voqxpHWw+ctG0qUMaDr2sDNQ8ohFeyJqkiinZIAXPEwzioLY=",
                           -488415796
                        )
                        + var2
                        + S.d("lks=", -2122530544)
                  );
               }
            }
         );
      } else {
         Recovered_36.print(
            S.d(
                  "8mCqhMifVNz77z21KmKXNc4xl9IJUADFXpGQ0N8K337b/BpXxo93/FTsNoxFG+RTDBWlclNePMMPq7NtgvPthsJnKCSLp4ohUPqMT6bghKXX8R+HV8uIOrnDy0AVSVFNQGzpMg==",
                  1603729582
               )
               + var2
         );
      }
   }

   public static String when(long var0) {
      if (var0 <= 0L) {
         return S.d("8rNzNT9Xy/eW4Eh4aRq/tJwvG9jicqxY", 1302828129);
      }

      String var2 = new SimpleDateFormat(S.d("xyvfkMfIcZEKPdDL7FxUUG5jUV2mF/mT9izQrREG0rA=", 1312483245)).format(new Date(var0 * 1000L));
      long var3 = Math.max(0L, System.currentTimeMillis() / 1000L - var0);
      String var5;
      if (var3 < 3600L) {
         var5 = Math.max(1L, var3 / 60L) + S.d("x8ZyBd2GoCymaA==", -1916693597);
      } else if (var3 < 86400L) {
         var5 = var3 / 3600L + S.d("QA5mg31yG+hicQ==", 371962699);
      } else if (var3 < 5184000L) {
         var5 = var3 / 86400L + S.d("DeUN3wC00YHytw==", 732895753);
      } else {
         var5 = var3 / 2592000L + S.d("uBHziB+m/xE9HNpO", 1872384722);
      }

      return var2 + S.d("HJEfUg==", 395064046) + var5;
   }

   private static String modeName(String var0) {
      switch (var0) {
         case S.d("vLKmbwhmp8lT3x//fe/Vn9btILw5s7WZ6tqhZQvRrU+eVw==", 799361096):
            return S.d("Wucy4f0A94JE5w==", -990113178);
         case S.d("9DFfNvUuZ7V5CxzzrZQXfuZlFHM9JNk76QzKrngB854lRQ==", 744460113):
            return S.d("ATYxn6CkC6p+W3FNcNA=", 1763870905);
         case S.d("rtwHo33R/52L9XuhcKnf7ICOjHe0yZ3Gnbil3hwzX5aP7Lkr", -784870984):
            return S.d("KA8gs+pCKaUefK/KFKI=", -1768245314);
         case S.d("O0Vm74+Oo3nl7xXxrdErCG/3/nA5LGN2c+lqrTXG0hrU/Q==", 1989391545):
            return S.d("4E6VpnLWdZnszmcdwHc=", -119097376);
         case S.d("pnjsiRE3esGy19mQuiiRSQZtdZEN+uAphKzAvFv3Te4=", 913177455):
            return S.d("4Rw2PgKi", 588539163);
         default:
            return var0.replace(S.d("GiUDJWm5JrRAKXKVvIR3kA==", -908744839), "").replace('_', ' ').toLowerCase(Locale.ROOT);
      }
   }
}
