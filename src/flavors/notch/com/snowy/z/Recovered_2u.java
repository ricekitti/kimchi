package com.snowy.z;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.snowy.auth.S;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class Recovered_2u {
   private static final String CACHE_PLAYER_URL = S.d(
      "p9ll7z6GYS0CXkeTLZcJvCmg6iLXN2RkI83Ikljp+Sx08c7uz+2fStlKYERkbPmUWueBnn/DS5hrZw+pVT4F8g/hyY4xhRKOx5MzRQNKnzB+BvAodqlsyZ16", -360487311
   );

   private Recovered_2u() {
   }

   public static void handlePlayerStats(String var0, String var1, int var2, Recovered_3y var3) {
      if (var3.isKeylessMode() || var0 != null && !var0.isEmpty()) {
         Map var4 = var3.getStatsCache().get(var1);
         if (var4 != null && Recovered_2s.time() <= (Long)var4.get(S.d("4mxy9D8aJpNPyeFfxeslk1hg", -1369888641))) {
            ConcurrentHashMap var5 = new ConcurrentHashMap(var4);
            long var6 = ((Number)var5.get(S.d("0Szudmb/ghNekg==", -478424464))).longValue();
            long var8 = ((Number)var5.get(S.d("x9zKW5rtHveLhX7A", 1980124945))).longValue();
            boolean var10 = var6 != 0L;
            String var11 = S.d("owLCnqEgJjhryQ==", 819648800);
            if (var10) {
               if (var6 - var8 > -2000L && Recovered_2s.time() - var6 < 43200000L) {
                  String var12 = Recovered_3k.calculateRelativeTimestamp(var6, Recovered_2s.time());
                  var11 = Recovered_3w.getSessionColor(var6, Recovered_2s.time(), var12);
               } else {
                  var11 = S.d("YE+GNw/Ro6yowuDRt4tv66P+", -1872054842);
               }
            }

            if (Boolean.TRUE.equals(var5.get(S.d("3iCVjAeX9gShSfUKyKM=", 1397307893)))) {
               var11 = cachedSession(var6, var8, var11);
            }

            var5.put(S.d("xpiV5iy8UIff9loiJjs=", -1928246905), var11);
            var3.addToOverlay(var1, var5);
         } else {
            if (var4 != null) {
               var3.getStatsCache().remove(var1);
            }

            Recovered_2s.async(() -> {
               Map var4x = fetchStats(var0, var1, var3);
               if (var3.isInOverlay(var1) && !var3.hasChangedEpoch(var2)) {
                  var3.addToOverlay(var1, var4x);
               }
            });
         }
      }
   }

   static Map<String, Object> fetchStats(String var0, String var1, Recovered_3y var2) {
      Map var3 = new ConcurrentHashMap();

      try {
         if (!var2.isKeylessMode() && var0 != null && !var0.isEmpty()) {
            String var4 = S.d("17jwDPrMp5++kzyFKwUy7HAhFV/enOoq7ZpRwNAAAjHUa/tOQiEYaDb5ZwTn6/FgUv1lSEohEj0BfvlMZ0JaktsI70TxLdcDNiDtjg==", -1599828926)
               + var0
               + S.d("jy/gheiuZOSKJPn7", 39065307)
               + var1;
            Recovered_7.HttpResult var5 = Recovered_7.get(var4, 3000);
            if (var5.code == 200) {
               return parseStats(var5.json, var1, var2, false);
            }

            if (var5.code != 403) {
               Recovered_2s.print(
                  S.d("/ldQ3b4pXRS02KZZ46iRJ2g+X59E/H0bPUw0nEeVWSasQmZ7QFyAC1L/TdOOzbovOYEabxGkHHknKEiaLVgMOuXF4NeH4PF3ENjWpRasXWr0lg==", 108852100)
                     + var5.code
                     + S.d("tqh0wEEqzbusRAawEPjQTnezw93JKmdQW0t6iDHQQagFKUJ4h2ZI6EjdcnnKTg==", 1168943068)
               );
               Recovered_2s.log(
                  S.d("/iwHG+mGoB6w3T0Ep7PVY4/LW/U8Sg==", -485401690) + var5.code + S.d("5Zv/Q1qCa+s5RHztozDmr9az+W2n/lGEbMAgk5VmC2TjQDEn", 1151489294) + var1
               );
               var3.put(S.d("PbEr0XxaedwTcA==", 863677275), true);
               return var3;
            }

            var2.enableKeylessAfter403();
         }

         String var7 = S.d(
               "9jTQkgAcPnVBQQSOF7moy0LSoEGAEilfsfm0zTcIqDGj2270PRZ0DJ/lVefjE1zSp4R3N6FOmUhAkWaFmBetOts/QA0kVnYUySErJJ4UufPj3vOW4+Vjsnaf", 1625150688
            )
            + var1.replace(S.d("NdI=", 1695998131), "");
         Recovered_7.HttpResult var8 = Recovered_7.get(var7, 5000);
         if (var8.code == 200
            && S.d("hEbZxhXieNA=", -1932136753)
               .equals(Recovered_2i.jsonGet(var8.json, S.d("bFA9zrCwuO5hdarc7Ow=", 665963617), S.d("wcjUXndjnXuORw==", -409955704)))) {
            var3 = parseStats(var8.json, var1, var2, true);
         } else if (var8.code == 404) {
            var3.put(S.d("U2XVWAMUD0dc0TQt", 1225161295), true);
         } else {
            Recovered_2s.print(
               S.d("22NoPBXfF48OlQ05XuKslvX0JpqfSOp62Bu8jsqrv0hOZNLv7qKjTCQg8Uy7AfwS4zqWGvD4ZSKrrMLhJDDMgrvKxFlpN0o/Vp9KI/c6nFskaw==", 59277443)
                  + var8.code
                  + S.d("McktHIiRyE6Csf/dGn5SvrasDNh+VNDQusPRKwHAGfXK/drUjJRa8+dNf36QKAi8O3x2ZUe+JS8eU2Haplt2KyQ7P3EXC8+OKmeUsa8k2FOMMD6Gr/bG4w==", -825959830)
            );
            Recovered_2s.log(
               S.d("pvvj9OMCYHYnzaIaZStiSRCV8CINXg==", 1075937505)
                  + var8.code
                  + S.d("9ZN0HdC3Q+kRRVLxp+GAodeqjQ9eEuzPbnXf2qDe8H6p4Ig/M/QROEtL2/E+yLN2ElkywY9qKQTF69JPG9HQjr04", 146275020)
                  + var1
            );
            var3.put(S.d("mpnx9Mllv6tEOg==", 788768410), true);
         }
      } catch (Exception var6) {
         Recovered_2s.print(
            S.d(
               "issYopgTZzkjVoj0qDQOwC+eG1425DbjFPBdnn727jhKiITd4SKzSYY9ecrozzRmPnptJl66allexAzAeJLyeSrzNaFE3mPTHE5SVCUoeXLU8PRUNk3r456GjgQIsdoTQ8m2rzResQV3eI5lrYEJwkiwIolfbvtyH8sR9g==",
               1716890808
            )
         );
         Recovered_2s.log(
            S.d("zLSrlqQMPD8M4m99gpi1U1yTv/SvOjBBVf4pQEa8OlTgmRHY0SFJex8quSmuEHq3VppTO7WP8fbo03htg+Q=", -1567252415)
               + var1
               + S.d("wFvZ9g==", -266940416)
               + var6
         );
         var3.put(S.d("U+Tg32rVG/wW3A==", 748383457), true);
      }

      return var3;
   }

   public static Map<String, Object> parseStats(JsonObject var0, String var1, Recovered_3y var2, boolean var3) {
      ConcurrentHashMap var4 = new ConcurrentHashMap();

      try {
         JsonObject var5 = Recovered_2i.jsonObject(var0, S.d("Fyt7PqpZFzrSe4kH", -1560523580));
         if (var5 == null) {
            var4.put(S.d("aNhsKuP9rU4522/P", -158645568), true);
            return var4;
         }

         JsonObject var6 = var5;
         String var7 = Recovered_2i.jsonGet(var6, S.d("QmMdB1FYUzK7rdaQW3qkODLdFKMejQ==", 1150749109), "");
         String var8 = z.getFormattedRank(var0);
         String var9 = var8.substring(0, 2);
         String var10 = var8.length() == 2 ? var8 + var7 : var8 + S.d("tT4=", 1030741780) + var7;
         var4.put(S.d("+3MCQab6I7YFyz3HHQsN7bj4Mbr751jHRQbyMNRG5jM=", 654736702), var10);
         var4.put(S.d("wKNCyHQmA1e1VQKKg300lxho/EvxofEuLzQO5BvzVaNKoDJKdRZiE28E", 1707352294), var9 + var7);
         String var11 = Recovered_2i.jsonGet(var6, S.d("pnLgj5tGxdf1PpLBO6SwSeeIxNcC5eTq", -427171260), S.d("Pxyd3oNGTsd/ZhHV7l0=", -1721856329));
         if (!S.d("gTnFVgFaIaRGJ+SlIJ8=", -1996870317).equals(var11)) {
            Recovered_3i.put(
               var4,
               S.d("4My+EV+gS3ZbH52XsrSPTA==", -1880128091),
               S.d("6zHiI+n8", 513781115),
               S.d("mCUZAwsKKBKvBnzEwZ3oDQ==", -1641668059),
               S.d("AbJ2zcgZejPuCu+ZIV33HEYZMFLLeUMUr90gZ3vIFw1t+EzSZkk+bBTu", -1766499283) + Recovered_12.capitalizeWords(var11.toLowerCase())
            );
         }

         JsonObject var12 = Recovered_2i.jsonObject(var6, S.d("cW65sE6Gk+5RKA==", -78199415));
         JsonObject var13 = Recovered_2i.jsonObject(var12, S.d("9g7YZTowBW7euf8iWGI=", -2040573497));
         if (var13 == null) {
            var13 = new JsonObject();
         }

         String var15 = Recovered_2i.jsonGet(var13, S.d("c9vwBS4XngrL0b4NUJG0Z9tCga0=", 105595112), null);
         int var14;
         if (var15 != null) {
            var14 = (int)Math.floor(z.expToStars(intOf(var15)));
         } else {
            var14 = intOf(
               Recovered_2i.jsonGet(
                  Recovered_2i.jsonObject(var6, S.d("WLj4nboflQj6T1lDEJ9iJAwbG9aiq5q3", 380252351)),
                  S.d("xxThfQ7zjE5ZCJp3bQQBgVPEKMfRXVbfthM=", 964523309),
                  S.d("qm4=", 1547284367)
               )
            );
         }

         var4.put(S.d("Hlelhq/eNJ8=", 745501003), z.getPrestigeColor(var14));
         var4.put(S.d("6+ti6rZmHm8k/E1oMsKDXjNQ", 459164098), var14);
         double var16 = Double.parseDouble(
            Recovered_2i.jsonGet(var13, S.d("RAjmBigDyofLVKgEd8YfzeMWZl8cf5sN3KoDTwtAEhrMiFCyAF0=", 300552944), S.d("Tso=", -1922983203))
         );
         double var18 = Double.parseDouble(
            Recovered_2i.jsonGet(var13, S.d("XnYwHJi82BX21vvKsFQP9cL2PRQqRNDpp3Y3wOq+lji6VRScZFBeIA==", -1581270226), S.d("OyI=", 1782614522))
         );
         if (var18 == 0.0) {
            Recovered_3i.put(
               var4,
               S.d("kLKgCcwNz16HRDZ7bODDWjBFwNPaYhP0SRU=", -1486678039),
               S.d("540HubX+", -1493742781),
               S.d("4U75mewSZSpmGDFR7AsZKzRWcG9nZdtHgTeT6ly59JHhvg==", -1037425640),
               S.d("gQ69zR9HAoVwCcdIjur06OvNdkyYQy8ekgkXkOuJhkj4H8guka8G8/ba3myMexPW", 1582884029)
                  + (long)var16
                  + S.d("+UI27SgisUF2TTWqFzIgr07dtpZMrR2Pb5o=", -264788969)
            );
         }

         double var20 = var18 == 0.0 ? var16 : var16 / var18;
         double var22 = var20 < 10.0 ? round(var20, 2) : round(var20, 1);
         var4.put(S.d("pOIAAQLWNfY=", 799041020), Recovered_3w.getFkdrColor(Recovered_3w.formatDoubleStr(var22)));
         var4.put(S.d("ouL9Dt/I9IYmnnZPYPMNZFiT", 73816210), var22);
         double var24 = var14 * Math.pow(var22, 2.0);
         var4.put(S.d("mGl2NBhVsfnzW6G+0dftDFMzcNA=", -1249251659), var24);
         double var26 = Double.parseDouble(Recovered_2i.jsonGet(var13, S.d("ErZB/tDR/NYro0h76gSHKaaKVcPxFUwKdIc=", 1877621213), S.d("+Mo=", -2137782704)));
         double var28 = Double.parseDouble(Recovered_2i.jsonGet(var13, S.d("fOrPFKDLCYv1RC7Yoro2NCPLk5cEDNhHtNXPFg==", -1479600462), S.d("8SY=", -2074855708)));
         double var30 = var28 == 0.0 ? var26 : var26 / var28;
         if (var30 > 1.5) {
            Recovered_3i.put(
               var4,
               S.d("p5p/3Ovd9+LjDRSi", 185023660),
               S.d("VZvuNqJoGPo=", -1816893379),
               S.d("wmg1YYx9oSjsxWSTx4w=", 198127093),
               S.d("4Iva7MuuSYW/AMLZOkaRVS5/LhcqlwdTg57kReHGXHiTOKKyFW0=", 210217960)
                  + Recovered_3w.formatDoubleStr(round(var30, 2))
                  + S.d("Nn1ulA==", 609756929)
                  + (long)var26
                  + S.d("JOgs+/eQ1x4mo2ArCbi6KapP", -909764269)
                  + (long)var28
                  + S.d("y6tM5iSilbPHEFcXSZA0sX3ceKlMKp/tMSCeA7SR4vZ4kW2QofM=", 1971202130)
            );
         }

         double var32 = Double.parseDouble(Recovered_2i.jsonGet(var13, S.d("302yoHM8ijxf1WNz364Md+xaD8IxWx40", -682651264), S.d("Blg=", 1077914514)));
         double var34 = Double.parseDouble(Recovered_2i.jsonGet(var13, S.d("mBH/E1dvQDXJXgHo695QWmrZx+cQrFIqF12v/g==", -227617825), S.d("qZo=", -1388973941)));
         double var36 = var34 == 0.0 ? var32 : var32 / var34;
         double var38 = var36 < 10.0 ? round(var36, 2) : round(var36, 1);
         var4.put(S.d("mUElZMKh", 1858718286), Recovered_3w.getWlrColor(Recovered_3w.formatDoubleStr(var38)));
         double var40 = 0.0;
         JsonObject var42 = Recovered_2i.jsonObject(var13, S.d("1al3lPM83EjFRGg5T3FJ4g==", -283494973));
         if (var42 != null) {
            JsonObject var43 = Recovered_2i.jsonObject(var42, S.d("40QHNOlNxhmNg5ILw2w=", -844863413));
            if (var43 != null) {
               String var44 = S.d(
                  "7GbS+UAO2yLfeuYRR9pAJ709PSLb6MY43wqNYE8LnLQJAJtuoU4YPcanZhopYoBEmEjAEzdpLSWczE+laGVfFKENwZPUZn15z1R2p7wf4bpUxHFH96XVuS5aO0ERav1+0Xvkbqmy",
                  -1599338043
               );
               String var45 = Recovered_2i.jsonGet(var43, var44, null);
               if (var45 != null) {
                  var40 = intOf(var45);
                  if (var40 < 7000.0) {
                     Recovered_3i.put(
                        var4,
                        S.d("9L3EWjXCPL7m0FZHOszwx68i4oM9tpbj", -1625130530),
                        S.d("Fpjl9Z/u", 759266655),
                        S.d("tBKroe7XoV/qyUFnxpge4M4ej3lzKdaEPAc=", 1708546244),
                        S.d("W3WZlaXEqUrrvKBR/PoyQK3cx6XzJabHOeWJqWbmqaoZcJOhWMMEfLzkz0NcEpRE1Myrlq/vaWB7+J+rZFasKNe9P4A=", -609342373)
                           + Recovered_3i.seconds((long)var40)
                           + S.d("HStHlHL1dt6GBU1Qxgv98w+ijnw=", -1086766362)
                     );
                  }
               }
            }
         }

         long var70 = longOf(Recovered_2i.jsonGet(var6, S.d("rTS5PeuXktf/4gsd8WDOkMm4", 638132611), S.d("Znc=", 2040728349)));
         long var71 = longOf(Recovered_2i.jsonGet(var6, S.d("G3QXuXXUXggoISWlwXG9qwpXP5s=", 189488110), S.d("Gjk=", 627418575)));
         long var47 = longOf(Recovered_2i.jsonGet(var6, S.d("wmt1HM1quL19Fn+s1+Pt4gCLhtA=", -235569443), S.d("HJw=", 1301525747)));
         if (var47 != 0L && var70 == var47) {
            Recovered_3i.put(
               var4,
               S.d("53Wpd55TQC/lJxys2hHmqZCfFRM=", 170904256),
               S.d("rVXQHaAV+NE=", 1648640883),
               S.d("+krKwqaWLqPL6CTFqlZxkucw3vImug==", -1899154154),
               S.d(
                  "UL5zGVyUnOKuaEe7CMV0GyXsHvrODZgC1oBkiEDGsVlnaJ2ivBYiAYBITSFBBxXAOwU019cXNWICYkL3Csc6hIDvB5q2+iBORaimxgaT2JOsAGZATTvh0fUBxGF3Myo8aPhooqwk0yzGmVs0NsRGRbvKTU9/FA==",
                  -1469553136
               )
            );
         }

         var4.put(S.d("dkr7t0Dla9JbBg==", -359981502), var70);
         var4.put(S.d("0jNbkIZynflzwxcL", -372307928), var71);
         boolean var49 = var70 != 0L;
         String var50 = S.d("oCb5YoPJsE9Oyg==", -1254551668);
         if (var49) {
            if (var70 - var71 > -2000L) {
               var71 = Recovered_2s.time();
               String var51 = Recovered_3k.calculateRelativeTimestamp(var70, var71);
               var50 = Recovered_3w.getSessionColor(var70, var71, var51);
            } else {
               var50 = S.d("nB7xEHzDwQCbaT2keSKYUW7H", 288347412);
            }
         }

         if (var3) {
            var4.put(S.d("Q17eUhNmvpbp7uZuVlk=", -1489114901), true);
            var50 = cachedSession(var70, (Long)var4.get(S.d("M6UyyaQQDfCt4dpI", -2036432131)), var50);
         }

         var4.put(S.d("CVTK2VXt4XktCNzHN2Y=", 179127620), var50);
         var4.put(S.d("yrMm6DEvLLXlBrv8jF+WP+JsJ92OB3w1", 737989202), var70 * -1L);
         if (var14 < 40 && var22 < 6.0 && !var49) {
            Recovered_3i.put(
               var4,
               S.d("QD0Hcx81sR625Q==", 1149529418),
               S.d("DLJQ5Dmp", -598545085),
               S.d("1xh+wUZ9XBRMfQ==", 1787970591),
               S.d("dfSHe2uhuYmxbaNEtaqj7lqZFah3Tw==", -221936393)
                  + var14
                  + S.d("irzpqPM7aZ/wlrdATMlYhK7FfKKVseX9T/gnzRz8C8UijQ==", 757202526)
                  + Recovered_3w.formatDoubleStr(var22)
                  + S.d("blP5qSxpPJZ3R+5cxVUFo4naXAb5SrGoia5DnfD4ZxjEZgvrs1eqr0Qk9HbbE9SCa7eTTHpTHgnQnY5f7Aa+vM57YtyqpeDm1pE=", -1324898738)
            );
         }

         String var73 = Recovered_2i.jsonGet(var13, S.d("dAV8pFA5rcujA0mC8juvHLSx4H7gI9Dr", -28148918), null);
         if (var73 != null && !var73.isEmpty()) {
            String var52 = Recovered_2i.jsonGet(var13, S.d("RNQaJLMKAdcEIWzF6D/yTV56W3yzHboxRQ7Etw==", -1843997071), "");
            String[] var53 = var73.split(S.d("oeg=", 359764261));
            String[] var54 = new String[]{
               S.d("35KCOQK0MUA=", 178005885),
               S.d("0YhJRAWiVbLHyMh0XKSCq0b8jEGdKg==", -1403660037),
               S.d("iVjovlvBG47L0Wt1gvfzRLXqvPQ5MiyNI3KnuyYt", -1761038323),
               S.d("c6hq3j5yde35qaJ83Gqm9T47eT4h3SIG/aAFUw==", 116740978),
               S.d("RSTBDN5C", -3558282),
               S.d("I2SRx8QCzMFicKbe1qDV2VrjdDJI36BNL04QuZd1yKHTwb/QtDtYUdh/igcXI8bwaT4wiq9CdLM=", 290123609),
               S.d("eBfKSw1F", 1938157282),
               S.d("d0gWYbghh8gubWGZWnw7LQOxevB8YUQJ/f1rBcER", -431465469),
               S.d("pzdmoKQ6sdU3EwzjMEdZXoWX/aU=", -1901245514),
               S.d("9Int9o8zye6YB3imlX3Ro1V4ne8=", -123145029),
               S.d("LerRwtcrQjP3U2co", -507170323),
               S.d("u5QiV1HOsrL+pg==", -1745696814),
               S.d("Ptu33TJy+x2g4Pw2ob2VJ5e00CxDhYMUiusbeBb6BCaSd1NMBOl2oz8FETqQKlarwhtYdXUsaohs9LPyUeSRcg==", -1092510904),
               S.d("9pZoO7f6SwlIPdQdUjDw61IXscIsEVVv", -799730923)
            };
            int var55 = 0;

            for (int var56 = 0; var56 < Math.min(var53.length, 14); var56++) {
               if (var54[var56].equals(var53[var56])) {
                  var55++;
               }
            }

            boolean var78 = var53.length > 13
               && S.d("HP4GQmh5kQzqWmzWCojMaKOkcyiEbGEB", 2113791613).equals(var53[6])
               && S.d("lAGxTnbpozOYRGkyilimwQ==", 1070717099).equals(var53[13]);
            boolean var57 = var53.length > 20
               && S.d("t7BAzMs5qX9mUFRRRc6QmDrA+zN6VefD", -1262682668).equals(var53[13])
               && S.d("BiiuuFjG6sC13bQmxiUXbQ==", 1124645550).equals(var53[20]);
            boolean var58 = var53.length > 20
               && S.d("AMLPhv1EbEKxz5erQSEPStB+iddfuZWX", -935905583).equals(var53[19])
               && S.d("upP1olNMHIwCcER6VS+ocg==", 667609342).equals(var53[20]);
            boolean var59 = var53.length > 15
               && S.d("Fz3ubod/z7OEKQlFv/WzOpy+VKOvQCLa", 1375978459).equals(var53[14])
               && S.d("4dc7+UVn50K8yDbXjH6blw==", 1421732886).equals(var53[15]);
            boolean var60 = var53.length > 14
               && S.d("MQrsn2z/s1AHnQTEYppxWgfwpMPCXkXk", 1304739582).equals(var53[7])
               && S.d("Gf+1w0Tha0+pPvA7PnIJyA==", -291944202).equals(var53[14]);
            boolean var61 = var78 || var57 || var58 || var59 || var60;
            int var62 = 0;

            for (String var66 : var53) {
               if (var66 == null || var66.equals(S.d("3rHdFrMONXI=", 1050627392))) {
                  var62++;
               }
            }

            boolean var82 = var62 >= 2;
            var4.put(S.d("NPksp9X6raJVNalLco2ygNqFt8vIhPvq/UOz8GBI", -1757303465), var73);
            var4.put(S.d("OkT5deCTB+GdGoO8G2G1uAMTWZ327iLXXSo=", -992007146), var52);
            int var83 = -1;
            Map var84 = var2.getPlayerData(var1);
            if (var84 != null && var84.containsKey(S.d("ocduioLCmZAyddNn+u3Wz0C0", 1408522441))) {
               try {
                  var83 = ((Number)var84.get(S.d("QvA273mxtISE1eFYl4ekLXPX", 770619145))).intValue();
               } catch (Exception var67) {
                  var83 = -1;
               }
            }

            if (var83 != -1) {
               Recovered_1u.performKnownSniperCheck(var73, var52, var83, var4, var84, Recovered_2s::print);
            }

            if (var55 >= 7 && var61 && var82) {
               Recovered_3i.put(
                  var4,
                  S.d("CE3H8sZfljSoM1yeTtuIww==", 1381768810),
                  S.d("4WpQa0TFVOg=", -1694160506),
                  S.d("1dGF7NwZxodGvgJ8S3rJDurc2xs8tc2N2wDhjmRK", 2102162513),
                  var55
                     + S.d("7/cNpvC6193bP5fNFqlRcJJS6XetrzbIT4eAZNc6YUUzoA9uLxUeTJ4k81l4aXJtATY9c+QXJ0c=", 1666064742)
                     + var62
                     + S.d(
                        "cl8dzNAcWomfsfXsAQ/2D1QZ226pOeVQihftNZnsiV1fEzGw4IKl57IJAazOJtnDsu79mJwXtU3oc8lmBRPkkPUyps4Scql4T/7fX/8abAb1Y9OlBvyqkkWwtY9pqmfOZAYSiUx3BslAH7aPueo2aqFYpZI=",
                        2113986796
                     )
               );
            }
         }

         String var74 = parseWinstreakMode(var2.getWinstreakMode());
         String var75 = Recovered_2i.jsonGet(var13, S.d("xIkg+hfpQeLsQbL+yG04zN8lawFqKD1dT3C1Oxj+iBjfET+S6D6viWlGiKc=", -1431093056), null);
         String var76 = Recovered_2i.jsonGet(var13, var74 + S.d("wBy5hb0vm2KuGur/T848b5Ej", -349010980), null);
         boolean var77 = var75 != null && intOf(var75) > 0 && var76 == null;
         int var79 = var77 ? 0 : (var76 != null ? intOf(var76) : 0);
         var4.put(S.d("umTR6PeoUHlT4+wHCceUUi3MiRI=", -1765944845), Recovered_3w.getWinstreakColor(String.valueOf(var79)));
         var4.put(S.d("ilJgrcpG+QQ6HpFw3vYAjfuLNrpKYa2WOirDRg==", -722352367), var79);
         boolean var80 = var79 > 50;
         long var81 = var80 ? 600000L : Math.max(300, Math.min(86400, 60 * 60 * ((int)var18 / 120))) * 1000L;
         var4.put(S.d("Mm/ejbF0rIWesBaqS4udQmnQ", 885493529), Recovered_2s.time() + var81);
         var2.getStatsCache().put(var1, var4);
      } catch (Exception var68) {
         Recovered_2s.log(S.d("iiY+8nl4GKk4ykHrrNpCfEtsIDEYP0oI4mPlVKRf9X+c4hlUyana1jy34euXyw==", -1536735681) + var1 + S.d("ZGMEiw==", -1453148614) + var68);
         Recovered_2s.print(
            S.d(
               "X1K8y6U1I/E9zFJucFBwcM91ntqeawQ3zjmoDXryfl2GXWlPHqSojcF33o2ZVxJpH9xzdrYcCaKpC164jshvUNEq2xmToqmNbkqQnHLBfo7qLVTOwcsbr00EeoI0WDoOyJnuyX2fS0WkjJRnbcyZuSHsZgPt/w98LJhJ+JOKaEFDUVrYpnT3ZbXjf+EfOQTh",
               -295109160
            )
         );
         var4.put(S.d("nOkDrmxoaIwv1w==", -1345292813), true);
      }

      return var4;
   }

   public static void handleRecentGames(String var0, String var1, int var2, Recovered_3y var3) {
      if (!var3.isKeylessMode() && var0 != null && !var0.isEmpty()) {
         Recovered_2s.async(
            () -> {
               Map var4 = new ConcurrentHashMap();

               try {
                  String var5 = S.d(
                        "dYRf3zRFkOziG5C10JRTWQ9/LQYlWQezDaNYMQY2eOspPA6fJjiLvrt4a7vNRJwMUZpv4dx+IV6uKzHPsXe1fNq9DKKTdrCIPWp5SJ+Sn3A+OCMs+Eg=", -761052796
                     )
                     + var0
                     + S.d("56c5WJOg6uKcFKHs", 69502983)
                     + var1;
                  Recovered_7.HttpResult var6 = Recovered_7.get(var5, 3000);
                  if (var6.code == 200) {
                     var4 = parseRecentGames(var6.json, var1, var3);
                  } else if (var6.code == 403) {
                     var3.enableKeylessAfter403();
                  } else {
                     Recovered_2s.print(
                        S.d("ntFcnIOgfcW7F0zIf8Jq3+0sXju3oLs/ZAv11GE94UYeK2XCXBPg3fHKrcEU7GpIGPRvbqLo/mq4m37gk15QSkm1zXKozLvCECoEwfUjYvfIdw==", 121185540)
                           + var6.code
                           + S.d("JOrDbBLf1ecs/+ZNHIrTPbyId+rRAOoUP7Ynua1ysulY3weEXdIGrVOYPBHNuMv2KFMQrrJ9YqDSDQ==", -1285001620)
                     );
                     Recovered_2s.log(
                        S.d("re146RDJYGBSDyO9SYVp7SNUm9PxKA==", -496685941)
                           + var6.code
                           + S.d("Ymm05Z/K7Vs3hlPfQMEt4nJ7Mdyn/UAwsBmW2M1oZBGcrfgkIPjAfscCJcgIi3zuLkI=", -1124708087)
                           + var1
                     );
                     var4.put(S.d("XlVbDbCNYC61WA==", 1843401677), true);
                  }
               } catch (Exception var7) {
                  Recovered_2s.print(
                     S.d(
                        "Ce0aNyOqQDp4dNTnpHyy5pCJQns1nhgwhq/wweIp8WxxF2kqQCgPIIXOkTBGg9/ikEw96i39O0mMOVOOaUS9zNcujkZhG8m3RN2Y7s8yLo0RCrfZMiM1qCH3YRtDmmH32VyZAibvxp9QaNcRlsrQHNrgw8e8aKFEP98koIxed4h6yvwXXjmO7A==",
                        -395566059
                     )
                  );
                  Recovered_2s.log(
                     S.d("6pavp8tYl4uiDM7bHOITu/zKX0xkU9UtimBwloK6WtH4fWW+JBFwFolx81U6tAQ2efED2aQaFSQGEjok8fh4xP2AfsDt4YZEU4livg==", 146288804)
                        + var1
                        + S.d("CrGCaA==", 1741743539)
                        + var7
                  );
                  var4.put(S.d("7PKf4oKhOA+KEQ==", 1774930236), true);
               }

               if (var3.isInOverlay(var1) && !var3.hasChangedEpoch(var2)) {
                  var3.addToOverlay(var1, var4);
               }
            }
         );
      }
   }

   public static Map<String, Object> parseRecentGames(JsonObject var0, String var1, Recovered_3y var2) {
      ConcurrentHashMap var3 = new ConcurrentHashMap();

      try {
         JsonArray var4 = Recovered_2i.jsonArray(var0, S.d("9bNwr3yM43dHsg==", -976443343));
         if (var4 == null) {
            return var3;
         }

         ArrayList var5 = new ArrayList();
         int var6 = 0;
         int var7 = 0;

         for (int var8 = 0; var8 < Math.min(3, var4.size()); var8++) {
            JsonObject var9 = var4.get(var8).getAsJsonObject();
            if (S.d("5FwEdxMaPdk/QWpIFXI=", 489556603).equals(Recovered_2i.jsonGet(var9, S.d("Le94G48VwMG2C90pnQgTjg==", -2063653248), ""))) {
               var6++;
               if (Recovered_2i.jsonGet(var9, S.d("PLTsPY/LeK0Dyg==", -1043093218), null) == null) {
                  var7++;
               }

               var5.add(longOf(Recovered_2i.jsonGet(var9, S.d("fV9hxzTfNq0=", -1354449707), S.d("inY=", 59910318))));
            }
         }

         Map var23 = var2.getPlayerData(var1);
         Object var24 = var23 != null ? var23.get(S.d("vnVtEQOIXs4v5AQOvGM24O5gGByJgYs3PQ0=", -615181510)) : null;
         if (var24 == null && var23 != null) {
            var24 = var23.get(S.d("CUMc4oHc/XnVOPNrEbMNKRYigZ7ZvqO71qgaTcX3XYeh8IFu+AFDvO45", -1441972357));
         }

         if (var24 == null) {
            var24 = "";
         }

         String var10 = var24.toString();
         long var11 = 60000L;
         boolean var13 = false;
         if (var5.size() == 3) {
            long var25 = (Long)var5.get(0);
            long var27 = (Long)var5.get(1);
            long var18 = (Long)var5.get(2);
            boolean var20 = Math.abs(var25 - var27) <= 60000L;
            boolean var21 = Math.abs(var27 - var18) <= 60000L;
            var13 = var20 && var21;
         } else if (var5.size() == 2) {
            long var14 = (Long)var5.get(0);
            long var16 = (Long)var5.get(1);
            var13 = Math.abs(var14 - var16) <= 60000L;
         }

         if (var6 == 3 && var7 == 3 && var13) {
            Recovered_3i.put(
               var3,
               S.d("VC2pX6po7y3zjrLP+Hk=", 1110387608),
               S.d("8bmA/7rtHZQ=", 1627833288),
               S.d("czriPHFOxg8HEDtwSWg=", -2091902177),
               S.d("0J3NDdHMDOn+t5WXQOC82B0qHs1rnN9rhLjxDRqQDiStUiucIBxPPfo5SqHvBI6M2tHpjsOkhNjx6+NtXVecC5TMSh9vSpNJ7/Zx/hQCAqggnYK+JvNYRVvyJAg=", 1174186466)
                  + Recovered_3i.seconds(Math.abs((Long)var5.get(0) - (Long)var5.get(1)))
                  + S.d("N0PVak8QqpUUSg==", -1104067)
                  + Recovered_3i.seconds(Math.abs((Long)var5.get(1) - (Long)var5.get(2)))
                  + S.d("hKyH07O22WLwEAfiK0Z9ygYvCtrm1Kkkpo+b3w==", -1501621443)
                  + Recovered_3i.seconds(60000L)
                  + S.d("BKw=", -701286044)
            );
            Recovered_2s.print(
               S.d("/w+3XwxW6G6IuZfjjOHqTEB7iyIVAzuXQewH8PhQPTRubhsw8cZ5WlUg2YcTfuirMFedOtwyKkba3BFOgpnHwFL9dK+gpXckHjc=", -1576029115)
                  + var10
                  + S.d("bm2Iv83DE+Ihk7cn8qMfjLKPIcWkWjkRD2dJ7iJP+YxYwAENF1v49g==", -1963900363)
            );
         } else if (var6 == 2 && var7 == 2 && var13) {
            Recovered_3i.put(
               var3,
               S.d("68HYKt1qkRnZUUNIsLg=", 1930998470),
               S.d("pt23UjmZebc=", -909218869),
               S.d("IdmSacnJL1sFiOa4DVI=", -124127979),
               S.d("iRJ9Y4+U3/qq6ivR7/PKnOpBYqguxg/rcan7iz/v6nWh28zb0PoP4rsswvS1k5Xx/aMptJgi7bA6MfWnRCz/VjZWYXNjJf6tUMGWhnQmAtNa3dcVWSA=", -330714061)
                  + Recovered_3i.seconds(Math.abs((Long)var5.get(0) - (Long)var5.get(1)))
                  + S.d("A8jrGgViD3LZbu939q9UDzd57jepMWJ0BINJXw==", -411944348)
                  + Recovered_3i.seconds(60000L)
                  + S.d("ZNo=", -727645092)
            );
            Recovered_2s.print(
               S.d("yESSo8usNEkn/iSLQlYKw3RMDojxjZZpbD8iFLnqSVSlQWPzpHqLfaSKBVTCf+9i134QtADxufTsMM5ozKQmP8aKHGx6JfuzV0E=", 331960036)
                  + var10
                  + S.d("39EnKoN+GK6DnO7P0FBRVJC4PeNdZ/BAZWysPYp+xZJ3UwSwNP1egYmpxN3scg==", -1334254336)
            );
         }

         if (var23 != null && var4.size() == 0) {
            Object var26 = var23.get(S.d("yTiZO6gVTrtQFcRbaJ9wFy2Z", 1300550307));
            Object var15 = var23.get(S.d("WF0ighiE/D2JBrVzt0tIaLHI", -2023562667));
            if (var26 instanceof Number && var15 instanceof Number) {
               int var28 = ((Number)var26).intValue();
               double var17 = ((Number)var15).doubleValue();
               if (var28 < 40 && var17 < 6.0) {
                  Recovered_3i.put(
                     var3,
                     S.d("vKw8CxvtZjEYaQ==", 254699595),
                     S.d("puIXlZeD", 678252683),
                     S.d("tHJl/JAUv88epg==", 332155171),
                     S.d("4kgrwTEaL5MpjXRnwdGjqgBMLxIwfg==", -516700578)
                        + var28
                        + S.d("MCNfShVRBYGTT8aC7uz9FCCJ21Z6CQSl1WuSZc4F6g+3OA==", 1836727821)
                        + Recovered_3w.formatDoubleStr(var17)
                        + S.d("VHyXTNmtWZRV6hpbFgfUPRUDCmxnChob6Fr3H9kA7qwYHy7lpM2k8n8NzY+xEasAZ35dIhDxc4fz13Z5G3GByg==", -306767805)
                  );
                  Recovered_2s.print(
                     S.d("Yt3fR9h2Rz6yufOw2ZVz7h/Jk3W6/hSVaIo2LAYsicbgVK1HgvlCFUTuIUtljN3RGKX3tX6ThN+kL/NFta5tZOcfHLVPhpCp", 1027434835)
                        + var10
                        + S.d("z0g8zKzv/UFQ+pejWrsFduFn3EOpch2CyLorQFcfCTqwS9EeMPtU2g==", 468661760)
                  );
               }
            }
         }
      } catch (Exception var22) {
         Recovered_2s.log(
            S.d("fG7lKgDC8CExn6u022fj40qQ8qJyBfdx8Jko7y72lRRJjGJmeZNFO1D8T8sYdtGSmUTTPpcUulR4wf6f+2LnnfmTVrzKi4+jWZJhrNAApCBsYXW2bYY=", -1115671684) + var22
         );
         var3.put(S.d("Em+RBNAVoQ14Vg==", -749546071), true);
      }

      return var3;
   }

   private static String cachedSession(long var0, long var2, String var4) {
      if (var0 == 0L) {
         return var4;
      } else {
         return var0 - var2 > -2000L && Recovered_2s.time() - var0 < 43200000L ? var4 : S.d("M2uq+arC", -1723687552);
      }
   }

   private static int intOf(String var0) {
      return (int)longOf(var0);
   }

   private static long longOf(String var0) {
      try {
         return Long.parseLong(var0);
      } catch (NumberFormatException var2) {
         return (long)Double.parseDouble(var0);
      }
   }

   private static String parseWinstreakMode(int var0) {
      switch (var0) {
         case 0:
            return "";
         case 1:
            return S.d("Eu2cOH6tsKxYIOpSURjL9sA9Et0=", 1662427736);
         case 2:
            return S.d("jqloosjzQH1wBWUhpe8zJoKYufM=", -1600240357);
         case 3:
            return S.d("r2NtNVniZqLfMVoEG+HFy/0OJza88Q==", 615940640);
         case 4:
            return S.d("I9i/AuOCMhi9DYa4rjCcqR68dko=", -1007477746);
         case 5:
            return S.d("2a1RRCH52lpt4K/4ZcOjLyil", 816498183);
         default:
            return "";
      }
   }

   private static double round(double var0, int var2) {
      BigDecimal var3 = BigDecimal.valueOf(var0);
      var3 = var3.setScale(var2, RoundingMode.HALF_UP);
      return var3.doubleValue();
   }
}
