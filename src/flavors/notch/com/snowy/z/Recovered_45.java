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

public final class Recovered_45 {
   private static final String NICK_URL = S.d(
      "YrurJJqUT5d5n//kNHMjWcnUigl34BOX/PaNDRjktQk9kWmCDoKHpdxzTtEz8waN5rXzAxAQ8Kute87xBh1q9Ng2+Zuoif0KkW407hKG7Fa9RxXd", -881557296
   );
   private static final String HISTORY_URL = S.d(
      "j2DTdIPBs66Pa/flavawMrTDV9f/lFEf4LaDGi+rzEa/dBVlA5UExVywYxAegO/LQXZ2DYZSrl0xrqiAEaqgxXl/fczj7Q==", -2124634106
   );
   private static volatile boolean reportedBadKey;

   private Recovered_45() {
   }

   public static void handleNick(String var0, String var1, String var2, String var3, int var4, Recovered_3y var5) {
      if (var0 != null && !var0.trim().isEmpty() && var3 != null && var3.matches(S.d("0ES+MrBGbqVjb3N/yzGUOilRDGIy54klAFVeNUVKOBVmnuMw", 1004126360))) {
         Recovered_2s.async(
            () -> {
               try {
                  String[] var6 = denick(var0.trim(), var3);
                  if (var6 != null) {
                     applyDenick(var1, var2, var3, var6, S.d("Qx4VyZG8lDkCMpzOi5GnRknK", -1162799448) + when(Long.parseLong(var6[2])), var4, var5);
                  }
               } catch (Exception var7) {
                  Recovered_2s.log(
                     S.d("xESkPMFOg+OqRJjxAoPS7tGckfUNDZE1VHM55Wb/n60hFjalzaqLZRkwbJHqKJX1ZLMs4sc7TpiQC30aUPE=", -1513324927)
                        + var3
                        + S.d("50o4vw==", 460095886)
                        + var7
                  );
               }
            }
         );
      }
   }

   public static void handleKnown(String var0, String var1, String var2, String[] var3, String var4, int var5, Recovered_3y var6) {
      Recovered_2s.async(
         () -> {
            try {
               applyDenick(var0, var1, var2, var3, var4, var5, var6);
            } catch (Exception var8) {
               Recovered_2s.log(
                  S.d("vsXmQiEDyszA2yCHfDImuSK83b0/PFFAB41EU7SvtDBAOIjV5tR+Ed4MirGnKg==", -1604401604)
                     + var2
                     + S.d("l+yk5zo4", -990213844)
                     + var3[0]
                     + S.d("qiIA5Q==", 311674175)
                     + var8
               );
            }
         }
      );
   }

   private static void applyDenick(String var0, String var1, String var2, String[] var3, String var4, int var5, Recovered_3y var6) {
      if (var6.isInOverlay(var1) && !var6.hasChangedEpoch(var5)) {
         Recovered_2s.print(
            S.d("wsDHpT+EdrwLP2VXkgmpHeCZ/hpzlNUPyQZwjIinGpnVxVS5hiYv9h+R6h4IBit+oxS6FXoJV88=", 1402735838)
               + var2
               + S.d("gPWGvXoUHq9NqWIsg+9VpA==", 497829874)
               + var3[0]
               + S.d("Yz5XsXmqruI=", 876836209)
               + var4
               + S.d("UEk=", 1431994529)
         );
         var6.linkReal(var3[1], var1);
         Map var7 = Recovered_2u.fetchStats(var0, var3[1], var6);
         if (var7 == null
            || Boolean.TRUE.equals(var7.get(S.d("4bLXjw43JjziSZTe", -1926427596)))
            || Boolean.TRUE.equals(var7.get(S.d("HpRqWmMDODdUMg==", 766425883)))) {
            Recovered_2s.log(
               var4
                  + S.d("iEecsw==", -1146172870)
                  + var2
                  + S.d("+ebOhBX6ZMs=", -69911264)
                  + var3[0]
                  + S.d("eESID8Rc+DxFu1p2SmPfTs7a9DRaVWOzTxjTwDyPxo/FFVqXtxNWFmmXAMdIyg==", 1011714640)
            );
            var7 = new ConcurrentHashMap();

            for (Recovered_32 var9 : var6.getColumns()) {
               if (!var9.key.equals(S.d("QOQdFwX7aWGN5iJz", 381964750))
                  && !var9.key.equals(S.d("lraeU4N1GW4=", 1724610125))
                  && !var9.key.equals(S.d("U2pZTZHMVxzmAuGnqWoMndAL6Nc=", -1885885659))) {
                  var7.put(var9.key, S.d("DwKWDUVk", -2089546292));
               }
            }
         }

         Object var10 = var7.get(S.d("wzrdosq+BRY/LV50uetQ3zlu2JjNsPKwLHgHDSwsb5sFTe+ehbqZ+9e4", -1144624328));
         String var11 = var10 instanceof String && ((String)var10).length() >= 2 ? ((String)var10).substring(0, 2) : S.d("wqDvcw==", 1040855804);
         var7.put(S.d("K5D+CYcR54hUC67Q", -2072704859), false);
         var7.put(S.d("Mt/MTCLkpFUB0+h94Xp2og==", 247946848), var11 + var3[0]);
         var7.put(S.d("RF2JZ0hx1R7iSCCWmpwlrq8SkothgpKw5TchOrAzlfE=", -1079738102), S.d("VFRO9A==", -313947981) + var2);
         var7.put(S.d("Scze43FZo5vqr9kqXHqYK4rsztpG1ZXwr/dOl7LVg1P2zQxei+ZWHATg", 1228173), S.d("vhxWKg==", 703009376) + var2);
         var7.put(
            S.d("2Yf7F93m83e6CEwCKnxiikEWzTs=", -392363853),
            S.d("UNzGbA+T9gEjep0x49L2BGXWvLAwdW8c4l0pKSZpsvtlk076HYgV52fuxLxXHUcKJZIJR0U4Sj9mzw==", 1780417046)
               + var3[1]
               + S.d("69/odEVE/x9u26sq8/oL2b+MKvhsLXB85YDpbThtyDv6jFo3t0YayA==", -936019430)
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
      Recovered_7.HttpResult var2 = Recovered_7.get(
         S.d("XdqfSkUOsy2f4+8UWnbo41+iwZpOlcIUMKxYnPTDW9MCJghaXqM7NJ+zy1OGRL2EcZodcfZJXQ++qD8Fo40pP2z2Piz6o6AwOre1rB6bPuzxxpl0", 1299247240)
            + var1
            + S.d("SX3ZqrDW46U+lg==", 1351484369)
            + var0,
         5000
      );
      if (var2.code != 401 && var2.code != 403) {
         if (var2.code == 200 && var2.json != null) {
            reportedBadKey = false;
            JsonArray var3 = Recovered_2i.jsonArray(var2.json, S.d("+FgzyErmT1Zb9QGiIPk=", 1627279400));
            if (var3 == null) {
               return null;
            }

            for (JsonElement var5 : var3) {
               if (var5.isJsonObject()) {
                  JsonObject var6 = var5.getAsJsonObject();
                  String var7 = Recovered_2i.jsonGet(var6, S.d("6YXuLq8lfao=", 615855943), null);
                  String var8 = Recovered_2i.jsonGet(var6, S.d("7D3mbxLe01I=", 1854910601), null);
                  if (var7 != null
                     && var8 != null
                     && !S.d("QzEMUq3E3Ng=", -379017916).equals(var7)
                     && !S.d("33LiZTbkoc4=", 780988680).equals(var8)
                     && var1.equalsIgnoreCase(Recovered_2i.jsonGet(var6, S.d("zmYQl09wBHM=", -1278133164), var1))) {
                     Recovered_2s.log(S.d("2diJD7B0NfQV3l90WSflNzEb", -620155600) + var1 + S.d("PL/savfYOV8=", -1529981611) + var7);
                     long var9 = var6.has(S.d("FtR0cjDcxo+C9NUFBKcRehYh", 1165466618))
                           && var6.get(S.d("4v4DX/IyH2TUTOS+PPmMO1Nh", 647543623)).isJsonPrimitive()
                        ? var6.get(S.d("SliHlwIRyQ1WAds4cwP/k2xE", -1392616731)).getAsLong()
                        : 0L;
                     return new String[]{var7, var8.replace(S.d("Ehc=", 1029044216), ""), String.valueOf(var9)};
                  }
               }
            }

            return null;
         } else {
            Recovered_2s.log(
               S.d("4HjukawqZurWpyblP5ahZocV7H8zXyKeTnjGbg==", -304862724)
                  + var2.code
                  + S.d("5S1PUlXtX8OoC0Zsm8YasEbnLB7WHpXfxy4xtU+rulxOrw==", 783588324)
                  + var1
            );
            return null;
         }
      } else {
         if (!reportedBadKey) {
            reportedBadKey = true;
            Recovered_2s.print(
               S.d(
                     "n+9pxz5k4xqRCKHlu6Cmq4yGSjuIaWOzI26Ni5vVMbut5J03QpRL4gcdfd/7kS9sBIyN5kTA6D8+26UTE11/0dZ4P9ngGMzPzff6M+RFLGfmU+t7daLFaOrskUcT+2Wrr+eollFmstKy9OWgaOa02PFqz4I=",
                     -1361187482
                  )
                  + var2.code
                  + S.d("O/vqp2TgED/sYX2DhO6EfoYU2URWzB0syPFo/9KBrrtFBZIED0pnLYG+1ao7vBQh/ffK6463Rjw=", -158243225)
            );
         }

         return null;
      }
   }

   public static void history(String var0, boolean var1, String var2) {
      if (var0 == null || var0.trim().isEmpty()) {
         Recovered_2s.print(
            S.d(
               "NnwOfGofrsRrB5a07ABd+1knvpvc1XbtWe/62Lz5bmAQk4L1ij/GFcnyJsYhoA1tM3Mw+uLK1B6DeA19qTgC8rnO4aL3ZZk3/cYHY3ckwxw0OnVCMgyxYzq/M4uvyqq8k3TL4q87e529y/ByKGO+DXKOzaseskydRMH0hQulUYj9ZZp6ySUqk/2ejfLp1JWsd8aq73aMYLiIhCMoMewS7ySLazl25r6c8AaIE9DKx8/aFXQgagzCgkWa",
               -15268703
            )
         );
      } else if (var2 != null && var2.matches(S.d("giMbRf+Yc1vH+XHFsRX9Im8+jYKHC+UENAkXDnws33hdaBKp", 2022517898))) {
         Recovered_2s.async(
            () -> {
               try {
                  Recovered_7.HttpResult var3 = Recovered_7.get(
                     S.d("nr5LTzU3lZYVbCBEpI3ViCuSm8e7RbYG8k9cbUVi5O95A92X44OtKDQ0vB2yyORds6y/+LgyLjzE5hS+HJ/oO1JuUnx0zTbq0oY=", -193394752)
                        + (var1 ? S.d("u14I2DISTmGFt8Dl", 1660883768) : S.d("7305iTIk4K0MLRIqKrS9Hw==", 1779547569))
                        + var2
                        + S.d("0xpJphjlP27Cmw==", -1361842711)
                        + var0.trim(),
                     8000
                  );
                  if (var3.code == 401 || var3.code == 403) {
                     Recovered_2s.print(
                        S.d(
                              "WxEXtyMyrH2M5dgv+Iuf0TnxtpIqwYWwjkqLxxxxz8R5suLXzKKh/BAOTgYQ1Zz3ZCi4QO7IP2KxTjk/SMRF+HFjLSpOJH3Jc7p1wNgV5G8NdmaY6i0qPOwWCRTbDN5B32MIBc9n9BVCgHLRTgH2l0tB+oQ=",
                              -1963081177
                           )
                           + var3.code
                           + S.d("wzOWZw==", -299745438)
                     );
                     return;
                  }

                  if (var3.code == 429) {
                     Recovered_2s.print(
                        S.d(
                           "nLtSBxVkRteKKxKgzL1RidHiFDKBXNJGo1xCYvkkZyQnflUsNeBj0yplLnqJ37ppXiCI8wKW+PYlh9064EBzOCec7vUe7g5KLyEFSdWY5PfYk6/sWVCtVZZORr2BIM8x340i89rlFQQh4lEI0YYT0kBQuMclLGHB6c3F6R0mPJWfFkyd+KoJGadxSW1+Ra0DUvduSUol0tbjzFyTiow=",
                           -2006904954
                        )
                     );
                     return;
                  }

                  if (var3.code != 200 || var3.json == null) {
                     Recovered_2s.print(
                        S.d("rwuhfRo2XMVk3nIFIZgXFCcBAwCn7KVw0b26DkO+9I9o4w1CuwYPWUusmra8IBl+LXAj1zI0QAjh5tNTvOf7DJb4DgG2RYMZUQDYeraibQTvxxaD", -640585955)
                           + var3.code
                           + S.d("7qL2V6myZ9FLEtUE4sHnk5uGbVfWqoJs", -2029910989)
                           + var2
                           + S.d("hEI=", -1546870544)
                     );
                     return;
                  }

                  JsonArray var4 = Recovered_2i.jsonArray(var3.json, S.d("+WCAgUo5tbCzNkapjKM=", -256805946));
                  int var5 = var3.json.has(S.d("9gq6pGPKNSGTxA==", -812360446)) && var3.json.get(S.d("0oSnF6j2QedmdQ==", 45203113)).isJsonPrimitive()
                     ? var3.json.get(S.d("At91tS6fGZpljw==", -1784159710)).getAsInt()
                     : (var4 == null ? 0 : var4.size());
                  if (var4 == null || var4.size() == 0) {
                     Recovered_2s.print(
                        S.d("4enczpiCPzFOiQtJ+BhAGzmAUpG4BwqQj1AzCf3oRSuhKwKr9VS3xMRAmk0e3cVABkU9Pw==", 1675087473)
                           + (
                              var1
                                 ? S.d(
                                    "Jn2OghMYwnpVJnbM6gt2MmYQnO0UXZ5/vSXeJH04BwpF21lOtetMfS6viSL3Bqcksqi6OdPAo/2yD+vEjficjGrlZSBKc4U2qYkv1jdqB5G2BSyK3g6fNt9mSqYnOEOj",
                                    1634432818
                                 )
                                 : S.d("uox40RA+Y28Oytopva7hd0+VC+ehqhVfMyxBfZnjNnTMXP6TqtiplFm8pmo82UcBWv0oCbqHj1cmJnxT1RnPmbU9CsyIzulxtuKAhuZu", 817492593)
                           )
                           + var2
                           + S.d("0ZnxikVj", -1465252720)
                     );
                     return;
                  }

                  Recovered_2s.print(
                     S.d("BdQhWJONw08dfZ1gZHW4CyqlIIdXL0WSB7+Uybu0uFFK3Y/2bnSpoF8ZsUAwg/UhXLEBoA==", -114157745)
                        + (
                           var1
                              ? S.d("YLKela6lkxQ0CiB58c5Eg5AGGIfzEpzVxU4SctdznLBjUig0aE2zuhyOCPSgUzdmEoJ8Gg==", -1510544232) + var2
                              : S.d("3txOLJZ634hzgAof/rXVs6rYRi/RPGdU3TIez/GcRrHslAjk", -1602320980) + var2
                        )
                        + S.d("ji9OxVX4KNw=", -1008659787)
                        + var5
                        + S.d("y/9aoDD9aeun0XLDAo3QWrE0bWBQR7GLf4oksz5MyNov+X4TwTSoUXqmX9uVotDYfgNPkQ==", 713983776)
                  );

                  for (JsonElement var7 : var4) {
                     if (var7.isJsonObject()) {
                        JsonObject var8 = var7.getAsJsonObject();
                        String var9 = Recovered_2i.jsonGet(var8, S.d("YS5huMtgxmo=", -2128391522), null);
                        String var10 = Recovered_2i.jsonGet(var8, S.d("Xkh9gM5Gjpk=", -1422928373), S.d("1o4=", 1636427185));
                        String var11 = Recovered_2i.jsonGet(var8, S.d("EPj3K6ac", 1497097240), null);
                        String var12 = Recovered_2i.jsonGet(var8, S.d("EtmaSXJjvy4=", 62548618), null);
                        long var13 = var8.has(S.d("frkxFUhEJNvxSkxK8ROUvIiJ", -436822946))
                              && var8.get(S.d("8QQh5niDwUpYHmMCufGRanKL", -1096350902)).isJsonPrimitive()
                           ? var8.get(S.d("bGWDTZOw5ARQUhptr6tgETOk", -1066557047)).getAsLong()
                           : 0L;
                        String var15 = var9 != null && !S.d("2WAuq5FldHY=", -428844763).equals(var9)
                           ? S.d("NQM7Pw==", 85514291) + var9
                           : S.d("o9mzDf0VrLmg/+wzz+C311vPFQp39DNBr6jGDMnO5oem/lk5aIbu42yHR/M=", -373164693);
                        Recovered_2s.print(
                           S.d("qH5H6agPfHKOxp4ABTPaLgLyFabSH1ONc06MzYWu7LslRRhkihWIp4ZXRWrUHl4U7YA14wg53k777uvlcvQ=", -728381726)
                              + (var1 ? var15 : S.d("PkpZRw==", 1771713693) + var10)
                              + S.d("SVu3lPwjEkg=", 497853441)
                              + when(var13)
                              + (var11 != null && !S.d("vVh6kM9i7g0=", -1266101615).equals(var11) ? S.d("PynBnA==", 318886359) + var11 : "")
                              + (var12 != null && !S.d("uDRKXha3aZM=", 1311050924).equals(var12) ? S.d("SwIZIQ==", 1655431244) + modeName(var12) : "")
                              + S.d("n28=", -1014161222)
                        );
                     }
                  }

                  if (var5 > var4.size()) {
                     Recovered_2s.print(
                        S.d("Ysqjtgf7s1SwPVnh4Q0ozbJ15sOxNSLBIFws1/AKi+lyn1wXeANfyGCGVFxBG4s5uDjWZrm1x/n0X/c/c6Kg5Go6gVYDTRAQ", 270993377)
                           + (var5 - var4.size())
                           + S.d("hkYYzDjthgZeJ8pD1mg=", 741527800)
                     );
                  }
               } catch (Exception var16) {
                  Recovered_2s.log(
                     S.d("/vDJcDL2eVwAjuK7Ctgz8I76HoF7fSPIPGFof0UrBgWY62mL2xLYAv/jCSoU6dDFMcolMQ==", 126568553) + var2 + S.d("rU2GgQ==", -58517441) + var16
                  );
                  Recovered_2s.print(
                     S.d(
                           "JYum+pfr3oo3qOiFH8D9kH6ipK1TkYUxmjnkC8Bhk+a8MGi8Dz9v2JpXhktsVy6QXWbECeQ9oEco97y9CpXypk7dlFrFhUqnO0N+xvss+0dAbEcPqSidYNN/wGHeX9wNbYVdo7lbWaD7g6+PfG0=",
                           -1461851415
                        )
                        + var2
                        + S.d("drY=", -2110473795)
                  );
               }
            }
         );
      } else {
         Recovered_2s.print(
            S.d(
                  "MwxHHxIq4Qzc275EWHK73LJuMcBs4qmo3Nz8a6YAuQgyP7EnjUefiDuIonOWqWeaB2aYjmbVQB76hTyHDD1ZFaLGSsTM6v/9rmnaO3evWWBKmuKMk3mpQKNm2ZFnfe1IbD2OBw==",
                  -1066743405
               )
               + var2
         );
      }
   }

   public static String when(long var0) {
      if (var0 <= 0L) {
         return S.d("mgO37YbcjD7m3TBXjPIio4M0oPLqs65N", -847933372);
      }

      String var2 = new SimpleDateFormat(S.d("V0JQesH7Tj4M7Hd7iRt3svevuRbftgsgx6ExPxvyGP8=", -729158924)).format(new Date(var0 * 1000L));
      long var3 = Math.max(0L, System.currentTimeMillis() / 1000L - var0);
      String var5;
      if (var3 < 3600L) {
         var5 = Math.max(1L, var3 / 60L) + S.d("IzbSbu/J542Vlw==", 182988043);
      } else if (var3 < 86400L) {
         var5 = var3 / 3600L + S.d("lPr+VpQCnLi3Zw==", 702041444);
      } else if (var3 < 5184000L) {
         var5 = var3 / 86400L + S.d("Usa4u9Kv8nSWzA==", -1131458443);
      } else {
         var5 = var3 / 2592000L + S.d("jej0zxn6Q4bNfPAS", -208968161);
      }

      return var2 + S.d("+VL7ZA==", 1297234259) + var5;
   }

   private static String modeName(String var0) {
      switch (var0) {
         case S.d("1sFmh+UbpDC3PHRcbde++YQNVVwStYpCtldVe+Rwp9/Nqg==", 112238142):
            return S.d("5BiyVMWJz9H5jg==", -1927770184);
         case S.d("+3635o6V4KRA5YVFongLWHU74ARAJJwtY1Xs1BIats/V8g==", 1286806820):
            return S.d("ONVt/YckxkCwhjsmDNY=", 1398233296);
         case S.d("bZS0UFtFndTtD7VAPVn7h9oFAMeTB4cO+6PrGEVIwvkr/XSl", -2119665242):
            return S.d("zvpwspjdsItJrh7q8u0=", -272791412);
         case S.d("vVgzTmsq5Mer6JnfcLP/mgCRJnZje4+UVOP2cvlvC7c8pA==", 887195094):
            return S.d("RRVWjJw+WAXBWt87wsY=", -757569459);
         case S.d("srrK6voD/6ZeQBwgGH5p3Sp/3TuP7cE+y36m3OJbJCc=", 1670048656):
            return S.d("Hjf4IhPs", 319958044);
         default:
            return var0.replace(S.d("20WI0/QOM4ZT7eSRk8YYNQ==", -944440254), "").replace('_', ' ').toLowerCase(Locale.ROOT);
      }
   }
}
