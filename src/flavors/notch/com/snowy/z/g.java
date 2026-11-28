package com.snowy.z;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.snowy.auth.S;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class g {
   private g() {
   }

   public static void handleAurora(String var0, String var1, int var2, Recovered_3y var3) {
      if (var0 != null && !var0.isEmpty()) {
         Recovered_2s.async(
            () -> {
               Map var4 = new ConcurrentHashMap();

               try {
                  String var5 = S.d("uL+VuVG6sFvK7yg0Dldow5mxyVuEXs3HuaIP+d9sEl37euDp6HAWLf6co3gReyLCi+k3wCR8fUQmeZESHbe1ZFw21Xlw8Pk2", -1441174180)
                     + var0
                     + S.d("XP8vRqnR9O4=", 838597596)
                     + var1;
                  Recovered_2s.log(S.d("MpjKSRQwzFQmvv8rWuB7LvpxrLBm13Ub6SGH7vciJExQQnqyCKBAQQ==", -2128711062) + var5.replace(var0, S.d("T1Wu+bP7", 4686009)));
                  Recovered_7.HttpResult var6 = Recovered_7.get(var5, 5000);
                  int var7 = var6.code;
                  if (var7 == 200) {
                     var4 = parseAurora(var6.json, var1, var3);
                  } else if (var7 == 404) {
                     Recovered_2s.log(
                        S.d("xJbjNkfDdbsPoCltmoJep4mATuPjGO8xKoGqOTKL+nBrWfp0W73RdlFX6WsCkT6O6uqPtA==", -1638587615)
                           + var1
                           + S.d("7zFA08L7UolNyXkl", 675056664)
                     );
                     var4.put(S.d("JL2CNIPhzTZIKpCp2ks=", 1554807188), true);
                  } else if (var7 != 401 && var7 != 403) {
                     Recovered_2s.print(
                        S.d("JwFb6H+EzV9aAhI3a2pq4l6C6F7VKpaPnrnIsPxfcT//mpbSayNC4e+RKoMAo+hnaVk7oSMMdB9/RxtvNnuCDIgitltkB/N5IoD5gtaQN7/T5g==", 1448866975)
                           + var7
                           + S.d("mJxO41boOfIbQBZG/yrah9/AzahgVr3AlboBDYUHKz/7Q0gDi/BdOdEyFeWgDtHDIHoTFTZhLFYlTA==", 1869658377)
                     );
                     Recovered_2s.log(
                        S.d("nPNEI8KPTaYZbeS7ZmXMqUTnL5ki9A==", 1663864364)
                           + var7
                           + S.d("+qf4LAiMwlbDAK4EZEKB+MstRmuAfureUi2j4unOmP2+SY9h3qxAJjeI44UaVqA5", -1065615729)
                           + var1
                     );
                     var4.put(S.d("GOfgUM1MoDU3Kg==", 2062860482), true);
                  } else {
                     Recovered_2s.print(
                        S.d(
                              "XtgMutiySnj8c+AIShK7+JLdUHpn1WChgHPaXhoA3GxbEBOGpijPsOOiPnaMH4p20SADtaw6r6EXprX2FI2G3N92B0h0D4RfxhW2zMoLPWuLaKf4V+P+2hVOnb/3r1w68FOs0btwcC3EYIItmOKFJpM7nyz0PYy7eON6TDcWkmRoFnO3viAFSYGXUSZk3l4qAMo=",
                              1974794280
                           )
                           + var7
                           + S.d("ruc=", -1847557023)
                     );
                     Recovered_2s.log(S.d("iMDSzYK2YzQf2Pro+uTt7SSSzyDORktpagXgnJkVW1b5IK1h9ztYVsjvMTXA0tuyzHG+GJ9kZh8W+INDYvOgV7xC+Ak=", 1879438700) + var7);
                     var4.put(S.d("iPt4DkRV+rJNaA==", 168794406), true);
                  }

                  Map var8 = var3.getPlayerData(var1);
                  if (var8 != null && var8.containsKey(S.d("jOQqQC3G5Giy6vnPCeAuglOZr+AYWgHNCEkTww==", -350867114))) {
                     int var9 = (Integer)var8.get(S.d("GnoO3rr2NuptdZXfZrzyMW1HEOwJtvdhv4Jmog==", -15803116));
                     if (var9 == 0) {
                        try {
                           String var10 = S.d(
                                 "SALN/EsZbR/yW16hrBgrs1+EiW6ninvkXdaZhYUwD35D+AnLCQXhcQDXwJseTKc+LD8T/tDOscpftQjDxo3acfpZZ9k9B0pNnSoA2NA+zjtdIoAAt2S3vLK9+LCuXDkJGredLA==",
                                 1281459053
                              )
                              + var0
                              + S.d("OLJBShMiPMD34XvC", -664704302)
                              + var1;
                           Recovered_2s.log(
                              S.d("0Jb2jXgblqJQ3PZno0I3dlVlddO2xL4xKgXtOBZTMBHNFs88gyvYMRn8vvY/DJsGVTd3PiCXN5zBdlva", 231527779)
                                 + var10.replace(var0, S.d("De2dwaLX", 271110984))
                           );
                           Recovered_7.HttpResult var11 = Recovered_7.get(var10, 5000);
                           if (var11.code == 200) {
                              JsonObject var12 = var11.json;
                              if (S.d("YuLPuStp7mI=", -689243840)
                                 .equals(Recovered_2i.jsonGet(var12, S.d("AmonDdlNGU5ZUhuq7X4=", -1328236460), S.d("7IXHNqXvx12WoA==", -181986813)))) {
                                 JsonObject var13 = Recovered_2i.jsonObject(var12, S.d("YUi4pNLKZ9o=", -1911414123));
                                 String var14 = var13 != null ? Recovered_2i.jsonGet(var13, S.d("zJmgrSLx5HY0JiUNV5/AwOop", 293207136), null) : null;
                                 if (var14 != null) {
                                    int var15 = Integer.parseInt(var14);
                                    if (var15 > 0) {
                                       var4.put(S.d("5d7ZQqi/WrDFnSlRfgrGCZahork=", 1744973812), Recovered_3w.getWinstreakColor(String.valueOf(var15)));
                                       var4.put(S.d("a7HAycaoTZPVMQaexAb2QBvPnlileRZCbuFvvw==", 718606032), var15);
                                       Recovered_2s.log(
                                          S.d("6Ms9MWe+OdXf9LrW9VtdCIxMbsfMcMBBl9RiGBe3DAzcOoj0bnapNrU4KsI57v5kT7YUSr/K+ICAGPWQ", -1995099140)
                                             + var1
                                             + S.d("m42K+0dv1PKi777aEfXF0+nD4qov1Q==", -1172798927)
                                             + var15
                                       );
                                    }
                                 }
                              }
                           } else {
                              Recovered_2s.log(
                                 S.d("tcwU02w57cYX/aov2Fw/qQXa5jvmow8tMvaDEBPpkJppuOrMSlx0X1rcDQ1gY5Ek11q3QfM5rcd6GSQpIqKlL/AwkxYnspPVB0NTwQ==", 489315750)
                                    + var11.code
                              );
                           }
                        } catch (Exception var16) {
                           Recovered_2s.log(
                              S.d("ov3gtxpMfLllH4p8GAk+YBvo66pUzFIyEAIx34S4QpBxVXqmHvoRxmPqrq0hm3oK8vdgg+BJ679fUvZxs9RlCln8UYldS+xw", 1246083459)
                                 + var1
                                 + S.d("peU0iw==", -1319075215)
                                 + var16
                           );
                        }
                     }
                  }
               } catch (Exception var17) {
                  Recovered_2s.print(
                     S.d(
                        "7cyoSFrUvuKkhO2+4PHyLmRBCE2Ar7/j0jtVt5mwWB0Zw0Q5XGkfSgmVq6ZplQRQ0aJ95KsC9acn75bxG47RXbf+OvxSpXP9W5pJAnDfL86iIgX8kixV4KWOhz8SR5FTjaBguLoIR9OegLPJcbayLt5qBAUfCqJuQo2qubtWwBmQQb32zKXvRyipdRPTFg==",
                        666408596
                     )
                  );
                  Recovered_2s.log(
                     S.d("qIzFMJjG/vwZIvPrBNx8A7IULYYlXPwIM2NM2PSwLfA8AoAav7Y54f3N4uS2JIxFLM+zzQWxTdsgMU0vcKcp7hYKTP4htaqo5XI=", -446384883)
                        + var1
                        + S.d("HuZTSA==", -1615703418)
                        + var17
                  );
                  var4.put(S.d("yqGz9vgfn1p4Gw==", 1470914015), true);
               }

               if (!var3.hasChangedEpoch(var2)) {
                  var3.addToOverlay(var1, var4);
               }
            }
         );
      }
   }

   public static Map<String, Object> parseAurora(JsonObject var0, String var1, Recovered_3y var2) {
      ConcurrentHashMap var3 = new ConcurrentHashMap();

      try {
         Recovered_2s.log(S.d("vW0ufthfsxE/9x8eqvwKeJidT7Dk8Pl0ukwvPpwGwwzEbcJjGtplLQ==", -31163640) + var1 + S.d("275DWw==", -1990308101) + var0);
         JsonArray var4 = Recovered_2i.jsonArray(var0, S.d("0eQC0ZeE8tU=", -1104986322));
         if (var4 == null) {
            Recovered_2s.log(S.d("vGoGkbIYo2nW3Zccijid2/q41DNuDrAummu+yYoIVumz2tHB8hAQ2gqn6FYOw68g9i4LnQPDMJNV3dsfzOxQPg==", 1171589513) + var1);
            return var3;
         }

         if (var4.size() == 0) {
            Recovered_2s.log(S.d("js3VCB0KV9qWeXSQ0CI1EgWJM5t8+EVKHmOB6aK9Aue73atcsl2Sy95PMeBRRsG/JQVSfkTSiYCyMQ==", 2030897057) + var1);
            return var3;
         }

         Integer var5 = null;
         String var6 = null;
         boolean var7 = false;
         int var8 = 0;

         for (int var9 = 0; var9 < var4.size(); var9++) {
            JsonObject var10 = var4.get(var9).getAsJsonObject();
            String var11 = Recovered_2i.jsonGet(var10, S.d("CyQyDMGHhuM=", 1232939888), null);
            if (var11 != null) {
               String var12 = Recovered_2i.jsonGet(var10, S.d("MnLtVVCQE4l6MmxGpZA=", -845906547), var11);
               if (var11.contains(S.d("tzgX0w==", 1295288962))) {
                  try {
                     String var13 = var11.replace(S.d("/vurzA==", 110196625), "").trim();
                     var5 = Integer.parseInt(var13);
                     if (var12 != null && var12.contains(S.d("hJg=", 614525557))) {
                        try {
                           String var14 = var12.substring(var12.indexOf(S.d("7eU=", 808015166)) + 1);
                           var14 = var14.replace(S.d("WBZb5A==", -1809504024), "").trim();
                           int var15 = Integer.parseInt(var14);
                           if (var15 > 50) {
                              var7 = true;
                              var8 = Math.max(var8, var15);
                              Recovered_2s.log(
                                 S.d("UONLN7La2fvnV1TmmM9zKXvJ/AfijmIcMy4nETPIMvrTWoWUW9QlrVulpcZg3temUqZri26jZVSF1oqeTWL+Dod8", -1862553203)
                                    + var1
                                    + S.d("72y5EuHj", 1262770768)
                                    + var15
                                    + S.d("CeWkIQ==", -1856242046)
                              );
                           }
                        } catch (Exception var16) {
                           Recovered_2s.log(
                              S.d(
                                    "+xSJ7h/PyBrVAJM7iyCZUBPca9n2YSypfK8RU9zKv+XaBbJrXL8dOrI9SQJpzXOzuizBTqq4NrrpG2tKaXRzB5oxO20Ap2H4TV0xiDvWRX/S9NzAkhZ0TWj4WHV9d3AfOa3BrA==",
                                    1189466222
                                 )
                                 + var12
                           );
                        }
                     }
                  } catch (Exception var17) {
                     Recovered_2s.log(
                        S.d("mR6yCb3PFNpVnDl3MzRZQiEndnyIAC2zsWXShfnC/cr3La8rjUCtSwQtiCEyAEL9sKczxFVBcy5Zy6hShsgdeJxjFgmWAA==", -19736176) + var11
                     );
                  }
               } else if (var11.toLowerCase().matches(S.d("WzfDzz8Cr52SreB8vmTS252FiSKR3N+2JNc=", 576231240))) {
                  var6 = var11;
               }
            }
         }

         if (var5 != null) {
            String var19 = Recovered_3w.getPingColor(String.valueOf(var5));
            var3.put(S.d("B/bZFxxLCBc=", 555845506), var19);
            var3.put(S.d("vspdhUiEqXwSacnukIZhBEwJ", 1356809147), var5);
            if (var7) {
               Recovered_3i.put(
                  var3,
                  S.d("LiNzKU3jbjLc2vdPpP8lwBQbXqw=", 689100782),
                  S.d("TYY9rhXaUcU=", -625637601),
                  S.d("qbBlbHuMJQA20fnJ/PiIpo6KeojnWA==", 1937179523),
                  S.d("Exv4bapT8yzw+g==", 1699217)
                     + var5
                     + S.d("7PLjiEaV0KiTf0krg7aR+H+WowYFWqECCYAwU1czmbA=", 1399635369)
                     + var8
                     + S.d("ZxrnIKACsS+8AjW6zbEXCCPM+udCyA+6GFfP+Q==", -736622369)
               );
            }
         }

         if (var6 != null) {
            String var20 = Recovered_3w.getGapColor(var6);
            var3.put(S.d("xND+VaIn", 104200535), Recovered_3w.color(var20 + var6));
            var3.put(S.d("D0xfDM6PhNk+SomgEZXw8w==", 1188896816), Recovered_3k.parseGapDays(var6));
         } else {
            var3.put(S.d("lfti95i+", 1480104451), S.d("9DQ=", -714285863));
            var3.put(S.d("+2SX4qbpCbeXpN4MovSQMQ==", -518208234), 0);
         }

         if (var5 != null) {
            Map var21 = var2.getPlayerData(var1);
            if (var21 != null
               && var21.containsKey(S.d("uB8331JjX5t1JmaZqV0Okyk6n3xQW38c5npl0XLk", -1862768900))
               && var21.containsKey(S.d("px9VkBRKmYga81k7NEKUzlNexbdliw27aGc=", -751397548))) {
               String var22 = (String)var21.get(S.d("TBYYNAk8qt7u+gKTGT5TkY12Nld/BpSKGC1W6wv+", 1385400554));
               String var23 = (String)var21.get(S.d("4OzPOuC/djyn13AzujTvNQC265UQIJVJ13w=", -913383154));
               var3.remove(S.d("IoesUuoDR3E+TAMHzND1+g==", 1730006621));
               Recovered_1u.performKnownSniperCheck(var22, var23, var5, var3, var21, Recovered_2s::print);
            }
         }
      } catch (Exception var18) {
         Recovered_2s.print(
            S.d(
               "XlzIMHfUquXgOTz02JZxEUyTqaBZLejJwJMr+cUPgRRM/LypIjY6RDmv+WO2irQDGYCkL52NRhbaXqwzT7it9w7HLn4zv6Rgq1K0ZwlQaKcN5+o3V10M31SwZQv6YL4wkc7Pu7DmIif1IZxkKMIQ7UtrWQGAPAsDIvcWVKKfUJelPDYlbIuESRjO6czqmx1kEWjL3va7AnOiv3V6Wpa3WacrdBg1o0VzOQ8=",
               -909744867
            )
         );
         Recovered_2s.log(
            S.d("W0XyuJKlAPel1ezGUrbEejCeh2iOr/pI4tqR/5XWGtDAOpI4jqHfb+cUE+qpVYOFr7lyFYxHXxpBJqhF", 951368960) + var1 + S.d("WVMP4g==", 56379895) + var18
         );
         Recovered_2s.log(S.d("M2Lu84M+WykL6CqOafVNKxOQ9KcdHs8uod08CzBXnITSEA==", 532563430) + var0);
      }

      return var3;
   }
}
