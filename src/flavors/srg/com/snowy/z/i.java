package com.snowy.z;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.snowy.auth.S;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class i {
   private i() {
   }

   public static void handleAurora(String var0, String var1, int var2, Recovered_3x var3) {
      if (var0 != null && !var0.isEmpty()) {
         Recovered_2t.async(
            () -> {
               Map var4 = new ConcurrentHashMap();

               try {
                  String var5 = S.d("AulUXQLAYu8QbuBnQNNuQb4WjVtodzjcNcVduVLlOmZsCn3cq1Tp+ZCj3sSoAR0XPD6GvIDGQ/aRvHJn7Ehcc4qTlWyoSNd2", 213144268)
                     + var0
                     + S.d("ZRKanE1IziQ=", 649867784)
                     + var1;
                  Recovered_2t.log(
                     S.d("XOlRsjDEmkpz/hJcx1OnnGk1UvqJpoh/GJObCjt/K7B4x1cgVdIdzw==", -331348037) + var5.replace(var0, S.d("wmnQFchX", 1120718954))
                  );
                  Recovered_5.HttpResult var6 = Recovered_5.get(var5, 5000);
                  int var7 = var6.code;
                  if (var7 == 200) {
                     var4 = parseAurora(var6.json, var1, var3);
                  } else if (var7 == 404) {
                     Recovered_2t.log(
                        S.d("h/SpX7n2fU8rlrazmD1rOOmdMdPfip8wLIUsph84cYMNeP+Fqpo2GsVOUeu1qzAx0vq8vQ==", -385879295) + var1 + S.d("2uGuOUzqFm9IeK/T", 541695376)
                     );
                     var4.put(S.d("tLcVkkpIx1672RQm8qU=", 1596839308), true);
                  } else if (var7 != 401 && var7 != 403) {
                     Recovered_2t.print(
                        S.d("ly2MwirG+YwIMVaQNtN03t9SPAz1A+l71tAHZQ9NvHasskmdYfxCPhCfegd3ZtQPYw8cA2Vep6ux7PY6AR9SzPofZk/moWtGP+RvJefmH90LAQ==", 822316993)
                           + var7
                           + S.d("9h3halXPrzYtGK8sDedJS76ojRgN+XIHMXEjD+xA1opH01UGeEPajVeOZEu3FEH0Jm7ugf6HvRbpeg==", -1138871080)
                     );
                     Recovered_2t.log(
                        S.d("B+mxzAYdrh6zrvv4MKzklh+H12+oZA==", 67966894)
                           + var7
                           + S.d("mXVOEN4hUxpDK8hess+JDLNYxvqmHPjrjYLiXyNMNiycqU/aJzIWhurNsdd2Euao", 1220839207)
                           + var1
                     );
                     var4.put(S.d("/JE8HlKWEMtylQ==", -1612115610), true);
                  } else {
                     Recovered_2t.print(
                        S.d(
                              "HSN5seHsy5j6YtdznBbLM3sK4R5/PsD+4d7iXX2bJ2+kHolghPV7DldM5YnMd321giUHuPOiQZpUSRE7L9okcsLn0sz7fCdjNy2LdzZhivKV0i/wsQ+xwYQLFsW9YAyIaPc7MZYr/rxS01l8qqA1Yhe+VzUiyb7ES8T5V4gSLWvy2DGIpQgU4QiCN+mjG3X6WSE=",
                              -1082795648
                           )
                           + var7
                           + S.d("u4s=", 203562494)
                     );
                     Recovered_2t.log(S.d("5lfcDxftqrfxSqP7vsKPyorDHjmeUlbgBCg7LZKJUZq8A69sn0KOyCxbwcXZi8vl10koITC8SKnOTsMMfmUYNKfky4A=", 2100510482) + var7);
                     var4.put(S.d("D57jjES6lY+zig==", 931461008), true);
                  }

                  Map var8 = var3.getPlayerData(var1);
                  if (var8 != null && var8.containsKey(S.d("EJFpaLT2Ttro22QIldCJ9Os0lCFwM737LiYxWA==", -1988049058))) {
                     int var9 = (Integer)var8.get(S.d("33wofUWbvKxglShgAQ88F24lvtSf93yyv6+x2g==", 215756840));
                     if (var9 == 0) {
                        try {
                           String var10 = S.d(
                                 "7lLbBeKAmLgQuHhQzJKYVc+I1cggZdnJI8js8cQkey7iQaZjAL7IpDaQRaOH3g0vS1pq2SM3lULBsODC1m3gK2uDHs2UDi4uhQ4lRpU3hbsvCxf1aq2YBnYH3vPwkHv3hEJa9g==",
                                 941302627
                              )
                              + var0
                              + S.d("2smi6pkdmjdTMrdT", -1644549955)
                              + var1;
                           Recovered_2t.log(
                              S.d("zvB0cYSqoM8uua2VcpshSyrKn4rW9OAf1OruNTNewEi16wE40kDzEGmY0NwwBui4U0Q7ia8u3o3AnYNr", 711285664)
                                 + var10.replace(var0, S.d("BGqpQhw4", 1501373472))
                           );
                           Recovered_5.HttpResult var11 = Recovered_5.get(var10, 5000);
                           if (var11.code == 200) {
                              JsonObject var12 = var11.json;
                              if (S.d("Ymm4+RhYFsU=", 756084275)
                                 .equals(Recovered_2i.jsonGet(var12, S.d("heAlHpBnXtrfJSHQvOA=", -848663419), S.d("RR/WoZGbkhRcTQ==", -778917451)))) {
                                 JsonObject var13 = Recovered_2i.jsonObject(var12, S.d("A59G79RyZEI=", -1693733754));
                                 String var14 = var13 != null ? Recovered_2i.jsonGet(var13, S.d("xSC/qdKK2GiOuPpetgti0I1/", -537806908), null) : null;
                                 if (var14 != null) {
                                    int var15 = Integer.parseInt(var14);
                                    if (var15 > 0) {
                                       var4.put(S.d("ji/zf+k04ahrRiRhmApOY00oXEc=", 523080059), Recovered_3w.getWinstreakColor(String.valueOf(var15)));
                                       var4.put(S.d("3k3N1s2OK6b43Y+ym2AvafKl6dDfD+XLv07Wnw==", -751284297), var15);
                                       Recovered_2t.log(
                                          S.d("UvuFLto5PgeElWUc8z9tm/v5w4mzHLSK5oWi6MByy9AcX8oDVDGslYYj5bQRMlig7owGL/FnAsfL811v", 1913904459)
                                             + var1
                                             + S.d("WSQulSSdf6SstZZfwcpJWmX6k+0clg==", -433849309)
                                             + var15
                                       );
                                    }
                                 }
                              }
                           } else {
                              Recovered_2t.log(
                                 S.d("cG3heWmO87o8adO6LOjj6HAr2Q2A172lkQjPYLbcbm6ce4Y6DnBh3+LXHoyYZmhh+FRHs71HkSBocq4jCym5m4ciB738cLoBRq/bBQ==", -2028814028)
                                    + var11.code
                              );
                           }
                        } catch (Exception var16) {
                           Recovered_2t.log(
                              S.d("iuXyLQS1sGjsMO5Ym/rHFRoAQDOiffu+1e2XPWF94KGUf9dmzsZTEaODOpAJcxxlFuG+Rlxlv6fhuCRH9DgqTuBcf9TyhPRA", -939179502)
                                 + var1
                                 + S.d("7NCCpw==", -22214052)
                                 + var16
                           );
                        }
                     }
                  }
               } catch (Exception var17) {
                  Recovered_2t.print(
                     S.d(
                        "x/tAWmTnfiaEy5CE2+Xv6QqmJDuiKTFyNr5NE36+EeylBOVhJqMUt2xNsczGg55eh0Y/9hUPoYgJwOCLj9Roth/QOygPkbdbIDjrDK29Y2zDx4F1t8b7WubJBtGDkHDqE/Gtab05gsvTy/l72nolvsh3aXUgGJBg73WFER4AjsO3vhIlpHCISLOwR1a+zA==",
                        -532703450
                     )
                  );
                  Recovered_2t.log(
                     S.d("G2Klp5vWkfrYadFsazX8+z0fr43cxtEizYmGT7gDoRBE7CH3IpnMOC9aMqSjceAZzwZ740jFZdSH7m3gSjqiEwLI//JL3L77EFY=", -1891759571)
                        + var1
                        + S.d("fWRXMQ==", 486439934)
                        + var17
                  );
                  var4.put(S.d("iDiK43uExh7tkA==", 858359755), true);
               }

               if (!var3.hasChangedEpoch(var2)) {
                  var3.addToOverlay(var1, var4);
               }
            }
         );
      }
   }

   public static Map<String, Object> parseAurora(JsonObject var0, String var1, Recovered_3x var2) {
      ConcurrentHashMap var3 = new ConcurrentHashMap();

      try {
         Recovered_2t.log(S.d("xFzN/D3QG1j4QIEV746hET4fH+e4o0j1shoKUz538f+NWmxg3RcTSA==", -2072691399) + var1 + S.d("x7bdYQ==", -116229140) + var0);
         JsonArray var4 = Recovered_2i.jsonArray(var0, S.d("PqYHaSXEVoc=", 1362301462));
         if (var4 == null) {
            Recovered_2t.log(S.d("SKstJcW0s9SVY7OJR48slTpBPTBAsubfP/MMQsCEEEK9wOxz3psnREyfngtrbMFhZdbom1AxgD0TNYjDrWfZFg==", -97702714) + var1);
            return var3;
         }

         if (var4.size() == 0) {
            Recovered_2t.log(S.d("riyieoqzNbv1uI4JpdLo2B1CsPqL5Mez7g7ebY1Kb6DC1C7aNuG5z2sMFmP1kgIEfvlOJ9S1CFtx0Q==", -1542883247) + var1);
            return var3;
         }

         Integer var5 = null;
         String var6 = null;
         boolean var7 = false;
         int var8 = 0;

         for (int var9 = 0; var9 < var4.size(); var9++) {
            JsonObject var10 = var4.get(var9).getAsJsonObject();
            String var11 = Recovered_2i.jsonGet(var10, S.d("i7BYhELduX4=", -886226683), null);
            if (var11 != null) {
               String var12 = Recovered_2i.jsonGet(var10, S.d("SG+hYnDcVIhV1QqOssg=", -1469724825), var11);
               if (var11.contains(S.d("ACYClg==", -1331891628))) {
                  try {
                     String var13 = var11.replace(S.d("rb7Mlw==", -1455116503), "").trim();
                     var5 = Integer.parseInt(var13);
                     if (var12 != null && var12.contains(S.d("UWQ=", 1959572719))) {
                        try {
                           String var14 = var12.substring(var12.indexOf(S.d("fZ0=", -1990006981)) + 1);
                           var14 = var14.replace(S.d("2VMj2Q==", 717770214), "").trim();
                           int var15 = Integer.parseInt(var14);
                           if (var15 > 50) {
                              var7 = true;
                              var8 = Math.max(var8, var15);
                              Recovered_2t.log(
                                 S.d("Q3N09Xsw50cnzcJwicCDIyOChtMk6P0jq16fMBvvCqGJx0zCTK2oYPk2c6Wi/J0BKdvf7fe7a4AkjVXrXktlt4Zy", 430707161)
                                    + var1
                                    + S.d("1ppFFuua", 153572716)
                                    + var15
                                    + S.d("D3o+YA==", -1802665585)
                              );
                           }
                        } catch (Exception var16) {
                           Recovered_2t.log(
                              S.d(
                                    "Tn6NmfrmbtOS3nIlOFG/nIPzLtsuMmXRARUKuTvx4USsMXWJz8yKL7DsIviVRz7P4bB+wWEskYC1/MyI2WVzUfIWnuwaShuiEfNAtoZyOjkVBS9RF6DMhkYPEPWqriuFPO65rQ==",
                                    -336207932
                                 )
                                 + var12
                           );
                        }
                     }
                  } catch (Exception var17) {
                     Recovered_2t.log(
                        S.d("wn7Nt5RdOOzeAgn42VQZpOZ9UvfTJ43EhifPWZrd8B0vJzlJAq77ODSw7xg2DdRAuodwruoe9AiT5IxOqfhG47S7QOqPDw==", -1342276150) + var11
                     );
                  }
               } else if (var11.toLowerCase().matches(S.d("ePImHBm5FsYSvr0qcd+tFdnYtM2prt3bFq8=", 803675803))) {
                  var6 = var11;
               }
            }
         }

         if (var5 != null) {
            String var19 = Recovered_3w.getPingColor(String.valueOf(var5));
            var3.put(S.d("MTh6j6c2Okk=", -1135736726), var19);
            var3.put(S.d("DxeL4grWr91ulFW0lK3fyUMR", 980604356), var5);
            if (var7) {
               Recovered_3g.put(
                  var3,
                  S.d("HDZ6KYC108x2K3dZPv7TQdusPe0=", -883124546),
                  S.d("u4YuLPyLCnw=", 124111280),
                  S.d("MTelUBf415fNKrghdM5jNhy8M7okcg==", -1627473270),
                  S.d("ucaHjVffYOt2oQ==", 1480305443)
                     + var5
                     + S.d("hDDxOM1LIF/NdLN0dL2E6tHoyO11Ydzqnh1CxzbbIIw=", -622138350)
                     + var8
                     + S.d("98gYWJ65coxZTD2I07tuMQuGu5WkEb5YY1u1cQ==", -119422233)
               );
            }
         }

         if (var6 != null) {
            String var20 = Recovered_3w.getGapColor(var6);
            var3.put(S.d("nGnEKsRN", -882797505), Recovered_3w.color(var20 + var6));
            var3.put(S.d("348WlVRl/rdP13N6+rl3jw==", 1775276439), Recovered_3l.parseGapDays(var6));
         } else {
            var3.put(S.d("HkVIzrPM", -1290097081), S.d("I1s=", 691538613));
            var3.put(S.d("/xLVXjKBu0iEbb5zUHjq0w==", 1946806933), 0);
         }

         if (var5 != null) {
            Map var21 = var2.getPlayerData(var1);
            if (var21 != null
               && var21.containsKey(S.d("vR1JDRNzo/D5m1hFKvhytVjBjr5cBJeV41PY1oPc", -121710684))
               && var21.containsKey(S.d("FT1hC5H2xWKGUhIHFMjjwcBNIs4Pv+r5S3E=", -1047938882))) {
               String var22 = (String)var21.get(S.d("b1o5ml5Cyjp5u6LNbmRaS+84BmNrRpAJ3ImPKlgc", -792824256));
               String var23 = (String)var21.get(S.d("xU1wYcWsr4u4aPmp68g9S8eX6mYLBlK9Ly8=", -266201928));
               var3.remove(S.d("Qdev6K8/0PKxDHnxgK8SIQ==", 1042931758));
               Recovered_1u.performKnownSniperCheck(var22, var23, var5, var3, var21, Recovered_2t::print);
            }
         }
      } catch (Exception var18) {
         Recovered_2t.print(
            S.d(
               "q5i5ytkEjt9+HO3e5+zdW4hNOJdVn+S/05dXPwNOJHwprL+waZQtd7w68jNfRnAXsJM4oS/IESwKCe3475ymx+JdrmXJ1ux4HOmi3b46ucxlKFhymG7XlZ52dWN+EZZ/EvdV8+FlVYag1gEzx/veU5vNU1QUKUc+7J0KyVxnXkDnL3igCW6W1uyZMiGtzzgLfXOYxCTzLgBaGwCTXBKN+ifzLn2F0zgpWT8=",
               1815278530
            )
         );
         Recovered_2t.log(
            S.d("GA1EBz/AaFrsWCvnz7LpvpEyMKSVkCVt8rSSqCy/rG5KMlfQFeiqw8nVpPii5C+eNRZcd+C2ywwsSmuw", 245170961) + var1 + S.d("tn0lyQ==", 999802772) + var18
         );
         Recovered_2t.log(S.d("ROoOgr6VaIJEwvH8uyDj99jBmQcrgpWpmP0nnG8TxdhWLg==", 1127448399) + var0);
      }

      return var3;
   }
}
