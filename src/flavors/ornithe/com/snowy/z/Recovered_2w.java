package com.snowy.z;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.snowy.auth.S;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class Recovered_2w {
   private static final String CACHE_PLAYER_URL = S.d(
      "nMtw9nhtHzjPLf4N08AOHtGxcUTNjSSOfgebFeB7rLiqrLmWknzxGEVoAJmZzJ1IjDk/GPO6iZGVQ0zwCo/3Gbn/STvpQNYS/Ovvm2/oQ1f+E8deNOwCd8y/", -548660475
   );

   private Recovered_2w() {
   }

   public static void handlePlayerStats(String var0, String var1, int var2, Recovered_41 var3) {
      if (var3.isKeylessMode() || var0 != null && !var0.isEmpty()) {
         Map var4 = var3.getStatsCache().get(var1);
         if (var4 != null && Recovered_2s.time() <= (Long)var4.get(S.d("1DqhsXZzTrO+GN/mfCfzXhDW", 1217945753))) {
            ConcurrentHashMap var5 = new ConcurrentHashMap(var4);
            long var6 = ((Number)var5.get(S.d("nXlDEWq0UfLl7A==", -1417569641))).longValue();
            long var8 = ((Number)var5.get(S.d("xj6lWuit5P7clE/S", -1683024562))).longValue();
            boolean var10 = var6 != 0L;
            String var11 = S.d("zH7MBOHTCWhx3A==", -1329659087);
            if (var10) {
               if (var6 - var8 > -2000L && Recovered_2s.time() - var6 < 43200000L) {
                  String var12 = Recovered_3k.calculateRelativeTimestamp(var6, Recovered_2s.time());
                  var11 = Recovered_3w.getSessionColor(var6, Recovered_2s.time(), var12);
               } else {
                  var11 = S.d("9k3VFTadCMwZXI9daiDcDleH", 358412958);
               }
            }

            if (Boolean.TRUE.equals(var5.get(S.d("ytaL6f8n+YTyIt+NxQQ=", -1048211269)))) {
               var11 = cachedSession(var6, var8, var11);
            }

            var5.put(S.d("uoobH+g68ohlAKGzdx8=", 352510840), var11);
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

   static Map<String, Object> fetchStats(String var0, String var1, Recovered_41 var2) {
      Map var3 = new ConcurrentHashMap();

      try {
         if (!var2.isKeylessMode() && var0 != null && !var0.isEmpty()) {
            String var4 = S.d("bDlIf0kfpsh+MufT0lzFed/7fZCaa+hcrf4MeU1wYxVajGVLaAQ2we3xHV7qQeMFEZsvULylcjqDid8B0o/D6cmz1e5Vw2sz22+loA==", -340100328)
               + var0
               + S.d("ShlBUIEkWDnHequk", -757634820)
               + var1;
            Recovered_5.HttpResult var5 = Recovered_5.get(var4, 3000);
            if (var5.code == 200) {
               return parseStats(var5.json, var1, var2, false);
            }

            if (var5.code != 403) {
               Recovered_2s.print(
                  S.d("G7v0ORu2KmWuphFJuf5OCc1kJnpwShFjiW/71l7XRXTRhs42bQLrE7fYasg36DBR+aUZJ4hf520SX+Wbz1Z8RxIdnmTFoeKaSPKRUzgRTio0gw==", -1818000974)
                     + var5.code
                     + S.d("pkPoVt8CXWDSDUGKS06jqE/pXzU31PKlG9I1T1Se0e96yzP1ZnsyT4l7JQlVBw==", 1123078126)
               );
               Recovered_2s.log(
                  S.d("IMXi8GNsINiEGeHpGWYtPTMTcPvjnw==", -579160557) + var5.code + S.d("xryCdQHlQdeQFef5whOZ7zQhclGIcHMy9IejtdWhzkkWeZSN", -275252763) + var1
               );
               var3.put(S.d("cx2tAMO+zyLN9w==", -1089301211), true);
               return var3;
            }

            var2.enableKeylessAfter403();
         }

         String var7 = S.d(
               "yJrHhvvOjg4xYSAR37uGHGcFNdmkC/KROdsI4M1oI38Zjf2NJuMbJN/A7JBYaqzjzZFjBnHeGsVUa3aaWqONQzOC8/Qp6i79QqRcfEm3r4XYPkWfhp+IfnFU", 453278308
            )
            + var1.replace(S.d("2Is=", -157483574), "");
         Recovered_5.HttpResult var8 = Recovered_5.get(var7, 5000);
         if (var8.code == 200
            && S.d("gLpPQa1IoU4=", 141800829)
               .equals(Recovered_2k.jsonGet(var8.json, S.d("1SS2i8gTtjZTogihyEQ=", 1271142311), S.d("Yqq18LXicATFRQ==", 1786936487)))) {
            var3 = parseStats(var8.json, var1, var2, true);
         } else if (var8.code == 404) {
            var3.put(S.d("k8xUibT/9r+NbBKF", -1457456307), true);
         } else {
            Recovered_2s.print(
               S.d("lb6Spi/HGfgJRl+QUrGHzgWFXX9Z4GtqhTDjc79vaP7Qa8uIvaoz1+fZxBqK1aKLF16PZDFe/qSMy3i4kdy/fwNhIMJOfzjJIngxhdzDCwkZbQ==", -1868879884)
                  + var8.code
                  + S.d("kb/kM03gyytL6+MJV8fvap9CHeKC4cetoOV1gSov5RiCxxzSJ0XU5wJ1xxhzFL+gg31H083Ju3TecD6iTwGxbZ1uLfDqIqI62gLqad/Ny/5BK0jHtK144Q==", 1444181306)
            );
            Recovered_2s.log(
               S.d("u585YQR8V2JZoy9DFEY/7jYq1EjT4g==", -2121945907)
                  + var8.code
                  + S.d("Tsj8qbKqrYIz7iivG3P/jzoUAaBBM6yCJNlJBwmus3HPXyplfSfWJppyEHX3Am/n7aenfxa8HxS/+oYJ1WIfYqda", -1387749579)
                  + var1
            );
            var3.put(S.d("uRy7SStogKtuNQ==", -2001696554), true);
         }
      } catch (Exception var6) {
         Recovered_2s.print(
            S.d(
               "M2oieFx2sHwQ9VOfhdhxtAXEHiX59AF5OZuW1y6stCCCVlrqeIxUqD4TR34zk8hWLNwEhYy+LMfkDZ3oPzSMmqQjyKQjBC3bl3iXJZqxCZAk3mzldDMClT72qB26jD/3CO/S68mtiyYrjYqQeuArXD5lgYZOz65nUBEyQQ==",
               1798494231
            )
         );
         Recovered_2s.log(
            S.d("S5KIa5cxyKg11eTCUQ28/1cPLWQeXK0M8GIFsn44AMMQSzCw0a8g98nzoTKSHLb3mWpPf1zxDO5XlDgMYcQ=", -126759251) + var1 + S.d("AWZKrA==", 1305208841) + var6
         );
         var3.put(S.d("fx8wgR2ygCKkqA==", 289475489), true);
      }

      return var3;
   }

   public static Map<String, Object> parseStats(JsonObject var0, String var1, Recovered_41 var2, boolean var3) {
      ConcurrentHashMap var4 = new ConcurrentHashMap();

      try {
         JsonObject var5 = Recovered_2k.jsonObject(var0, S.d("NVgn37qd9WfpXgg8", -2053279826));
         if (var5 == null) {
            var4.put(S.d("xPsWo1w+NB3EqRaL", -933533551), true);
            return var4;
         }

         JsonObject var6 = var5;
         String var7 = Recovered_2k.jsonGet(var6, S.d("rEhabxpxfI5CPJTX2UjebS1+rEtGOA==", 1125657314), "");
         String var8 = y.getFormattedRank(var0);
         String var9 = var8.substring(0, 2);
         String var10 = var8.length() == 2 ? var8 + var7 : var8 + S.d("n6o=", -819321449) + var7;
         var4.put(S.d("ogYTXZNLLoFFfjnX3xVYkWvop6fVqIPfRw1gwRbSEoI=", 7119851), var10);
         var4.put(S.d("a36IFSWVOXR8185QMfzkI8mStSzji7eLVd2yRAL2YutH5XnDW5yYOilg", -1395937494), var9 + var7);
         String var11 = Recovered_2k.jsonGet(var6, S.d("ssFnXUSarLOxJC9/mMMn2gvUImm+Q/h+", 1990771280), S.d("FKvfcQZVkLKZKRdUtgY=", -1213408043));
         if (!S.d("G2vclqT0OacRvxvOvSo=", 319273146).equals(var11)) {
            Recovered_3h.put(
               var4,
               S.d("zsMJWzOnlicPfoeNI6qrIw==", 1346550980),
               S.d("cSJdvIh0", -268351617),
               S.d("nyJaXVOU4YqpXSk320rr7g==", -1417775963),
               S.d("LYl39/5qzrs+CUuh8BF7Lthu+xXU3pCjiVKPl12wCk8+ZSxj7S0NswtK", -2021546547) + Recovered_13.capitalizeWords(var11.toLowerCase())
            );
         }

         JsonObject var12 = Recovered_2k.jsonObject(var6, S.d("hRRoewzu9P6u5Q==", 1011451834));
         JsonObject var13 = Recovered_2k.jsonObject(var12, S.d("NmAgzVATzSslGbRvXYk=", -89146987));
         if (var13 == null) {
            var13 = new JsonObject();
         }

         String var15 = Recovered_2k.jsonGet(var13, S.d("N2pnrRliCRRiACSagcHlEWXf58g=", -1656288497), null);
         int var14;
         if (var15 != null) {
            var14 = (int)Math.floor(y.expToStars(intOf(var15)));
         } else {
            var14 = intOf(
               Recovered_2k.jsonGet(
                  Recovered_2k.jsonObject(var6, S.d("S3XU8aDQBg5NPNUlTIhY8y2Uv87VSMiC", 2089100956)),
                  S.d("5ar/Npt41mv89VrF9ErJ+eQse5eeVgmQz+E=", -1123529685),
                  S.d("0GA=", -1170262178)
               )
            );
         }

         var4.put(S.d("nINojF2BOR0=", -34341963), y.getPrestigeColor(var14));
         var4.put(S.d("aJqOazeaM91f4T9tiZ6AyggC", 2091075245), var14);
         double var16 = Double.parseDouble(
            Recovered_2k.jsonGet(var13, S.d("B+tJxKGKciqMuMtsiRPCPFXD03Qm8sA484PpqOv2n0u7OZz69s0=", -1502782227), S.d("W4g=", 879374123))
         );
         double var18 = Double.parseDouble(
            Recovered_2k.jsonGet(var13, S.d("f4nMB1jsNmpy7ioLNT8HJosCbWUc2ccKrGw5BHUXZGou3is5p+RdJg==", 156048352), S.d("yTc=", -397939179))
         );
         if (var18 == 0.0) {
            Recovered_3h.put(
               var4,
               S.d("CyBFAVLddzU+ij31tw4AROLagF7Q/obtibg=", 691769281),
               S.d("NgcNvVgb", -714790666),
               S.d("xSnAheFTDbD8rghMsJ7iwQzYDDtI4omK2bKbOPaHAqutOQ==", -593943595),
               S.d("/vt0Rv5LfMc8SRAU12Wm8uwc/aFB7A9ppEO/EK4gr02A+aeBXoPqIuyqwO8fpLLA", 1103901245)
                  + (long)var16
                  + S.d("WwbJeaGZmbPbCQ9IGsX3pOI/SEUOM8R9IP0=", 404142280)
            );
         }

         double var20 = var18 == 0.0 ? var16 : var16 / var18;
         double var22 = var20 < 10.0 ? round(var20, 2) : round(var20, 1);
         var4.put(S.d("ofYZUXhJy3Q=", 1946783434), Recovered_3w.getFkdrColor(Recovered_3w.formatDoubleStr(var22)));
         var4.put(S.d("TWUOi2INbStlerjzs9whSvP9", 554621293), var22);
         double var24 = var14 * Math.pow(var22, 2.0);
         var4.put(S.d("R006qb4WGyUtOrSSdbZwSYNJz+g=", 72773353), var24);
         double var26 = Double.parseDouble(Recovered_2k.jsonGet(var13, S.d("vPdTig/bDIf6ebyq+xMePvMO8Kz9e61FM7A=", 1125640502), S.d("fzg=", 1715083105)));
         double var28 = Double.parseDouble(Recovered_2k.jsonGet(var13, S.d("jUT8RqtFxNslQ67ffo6/dJdNDbFuNMBzRDCdAw==", 2039861220), S.d("jbg=", 984902518)));
         double var30 = var28 == 0.0 ? var26 : var26 / var28;
         if (var30 > 1.5) {
            Recovered_3h.put(
               var4,
               S.d("fkSw6co+8PO60Cth", 47867204),
               S.d("E/B3nXWbfgY=", -1353664754),
               S.d("KumDuetvMfBr38+232E=", -667758352),
               S.d("j6sL9jxSPTD7ldjnH0+/Q+BtbGmHbdUoV9YdxTnsQq/u3ncVYjU=", 2069631074)
                  + Recovered_3w.formatDoubleStr(round(var30, 2))
                  + S.d("pnrPpw==", -175274645)
                  + (long)var26
                  + S.d("akk7TJj7OUEQu3OeM0B4NagI", 1157642973)
                  + (long)var28
                  + S.d("axlGoNeuHBe/W3EkGlT7MELZfCcQ3QjJQy/zecyMFUFykJzGrAI=", -1062649067)
            );
         }

         double var32 = Double.parseDouble(Recovered_2k.jsonGet(var13, S.d("EeKIYkHwI3eYtsw9vmGIAzdKH567VyDy", 1988325649), S.d("9Bw=", 279377614)));
         double var34 = Double.parseDouble(Recovered_2k.jsonGet(var13, S.d("8l4LL2Tc5gqnrl3bYEd0DjMg5Apx6PwrlFqrMg==", -1055788552), S.d("hAM=", 1016865079)));
         double var36 = var34 == 0.0 ? var32 : var32 / var34;
         double var38 = var36 < 10.0 ? round(var36, 2) : round(var36, 1);
         var4.put(S.d("QDhvWlER", 453586382), Recovered_3w.getWlrColor(Recovered_3w.formatDoubleStr(var38)));
         double var40 = 0.0;
         JsonObject var42 = Recovered_2k.jsonObject(var13, S.d("Fs2nwXyd5djdJ0Cq0vzopg==", -208400649));
         if (var42 != null) {
            JsonObject var43 = Recovered_2k.jsonObject(var42, S.d("OphPhtNgQkDno4K5l6k=", 705300812));
            if (var43 != null) {
               String var44 = S.d(
                  "bKfrN917xCh0EN8M6yB25zbDQfy7JwwZFoclTYiU0d27htSo7E3WAwHEqPu3WvBzrWVi7k+R9zAvSzvuD5IwNKubwiEuvASqNdqz9UUesPCWCzlJU7EhVY7CPiHTgnnmlQ6+tBee",
                  -1492232336
               );
               String var45 = Recovered_2k.jsonGet(var43, var44, null);
               if (var45 != null) {
                  var40 = intOf(var45);
                  if (var40 < 7000.0) {
                     Recovered_3h.put(
                        var4,
                        S.d("ydv/YEfRqUWZ/KQcJk2nqxH+3AUKQZaX", -84774385),
                        S.d("C7hbCrqh", 1115694790),
                        S.d("KhcZ9+nXTX1Wdo5XX+Y5X227Q3FBjOp4K8Y=", 1078164843),
                        S.d("oRovaBtXAznw8YAgTU3yTmyaDMb2EOn6zO9OMGEVKZcBzJEzPO6g/G1ttL7gAtj6bJcNyxAiUXOmtn0p2GtjRShQFEU=", 1389074724)
                           + Recovered_3h.seconds((long)var40)
                           + S.d("Hz9bwUGkU0iXByS/RV8r9mkGtYI=", 148116221)
                     );
                  }
               }
            }
         }

         long var70 = longOf(Recovered_2k.jsonGet(var6, S.d("nHZguuRmAHZewx1Jlb6qDsln", 1462841509), S.d("Nt0=", -1967208781)));
         long var71 = longOf(Recovered_2k.jsonGet(var6, S.d("lkP/hGBcL6Iz7heINe5LUElRu/M=", -1774189487), S.d("6wg=", -925855182)));
         long var47 = longOf(Recovered_2k.jsonGet(var6, S.d("nDi5Dbe3fXdgurR1xyUvlXxMGo0=", -665125376), S.d("oCs=", 887923632)));
         if (var47 != 0L && var70 == var47) {
            Recovered_3h.put(
               var4,
               S.d("M5ocIpK2W3JBLgD49NHKaDIHU08=", -1193925077),
               S.d("42wxLXHijT4=", 1781336259),
               S.d("+FiJ273NX+aRNUjzC1/GxO7yrqgNLw==", -1998788620),
               S.d(
                  "NsNSBpSPnTTdN9HklNufGZod/XN/VVG6dFt6LZ8U1nVP0tm/v3HlIdzNEWgpGyHXjLsxBlUu0uV4nHngtKGdmF55hvFFN7cduI2o7cQ+BiINR/GFaGWXWHxC7HGG2ysHsnpoHZcYCbX+0oPgBCbwJyMZj4Q5Mg==",
                  1332782526
               )
            );
         }

         var4.put(S.d("zpJsacy2nHxFbw==", 794309863), var70);
         var4.put(S.d("aSE0HBEvHXW2aE4H", -31768959), var71);
         boolean var49 = var70 != 0L;
         String var50 = S.d("UDVu0IA3jxapBg==", -1755001019);
         if (var49) {
            if (var70 - var71 > -2000L) {
               var71 = Recovered_2s.time();
               String var51 = Recovered_3k.calculateRelativeTimestamp(var70, var71);
               var50 = Recovered_3w.getSessionColor(var70, var71, var51);
            } else {
               var50 = S.d("gNizlc29xKToOXQ17BHihNEq", -1217567758);
            }
         }

         if (var3) {
            var4.put(S.d("HQITMJ2yUWOUfUUzHhg=", 793416407), true);
            var50 = cachedSession(var70, (Long)var4.get(S.d("ZGm4kF+pa8RndBqT", -1250463364)), var50);
         }

         var4.put(S.d("RBKVCZaUYyWXAgzUvps=", -819091563), var50);
         var4.put(S.d("114dkdoNS8zYf2SP4SEH1oEftAb+WrbT", 1957066811), var70 * -1L);
         if (var14 < 40 && var22 < 6.0 && !var49) {
            Recovered_3h.put(
               var4,
               S.d("06SDQyD//pH3fA==", -503124298),
               S.d("VYWNa0KA", 236753352),
               S.d("PHvUXCGRBuoVDw==", -1556151853),
               S.d("Jh+06+06pt2De8sQkKrJNe178L8BxA==", -723342653)
                  + var14
                  + S.d("4TCv5yUrXAloFybZvuf11kwV70iaktfMgy3DJXsiBhsNfg==", -123693755)
                  + Recovered_3w.formatDoubleStr(var22)
                  + S.d("Gmqs+wje9epDfY+3fnMMe8lom62FppH0PlRB/k/drXc7uD7+P7wL+Mhp1A7o4NLueYz0rUHWCYW2GncfPgNd5AuegzKGOY40PXE=", 2035938691)
            );
         }

         String var73 = Recovered_2k.jsonGet(var13, S.d("jhs92poELJaaIdubhWyc5cE/gfCounzk", 972442097), null);
         if (var73 != null && !var73.isEmpty()) {
            String var52 = Recovered_2k.jsonGet(var13, S.d("i9mFensK2O+Ya19qX1ODF8qudJzCv3NSWTn7YQ==", -1665470566), "");
            String[] var53 = var73.split(S.d("qS4=", 2000668694));
            String[] var54 = new String[]{
               S.d("xydYHLOBles=", -465450731),
               S.d("GL+PYia5/XxbzZ41ECAFrBloL6z+HQ==", 1710861273),
               S.d("xonY6k+zrWulpBcCkzv073gqOHKCdrHaZ3pikQXb", -374793578),
               S.d("5jOmWWOEozN6nR/JCUWucQCQOg9JqEJHSDnw0g==", -1190449753),
               S.d("qKhJTL5j", -935870535),
               S.d("vr2zHMkJscY5YYS6PDUV8/LQaTUWOWopjSZ8F9aNasHBzO70PnLQyrTB4/7Fqa0viGb74F4cQKw=", 390058913),
               S.d("tkha/qY1", -1863094924),
               S.d("rzOpNYYi1DmUCkAXhU/iF+1HcUYv/SwgQwc/HZxD", -1117016399),
               S.d("5v7UFadcYtLDH2WeRyZpDopt0R0=", -358889411),
               S.d("usZ000tUrwbruJl6LwYfSFh8dZ8=", -237568772),
               S.d("T1BwdsGQseDqm5QV", 20997186),
               S.d("j/JKguaRP4trpA==", 566777026),
               S.d("QwvotiyxWfWXvXVZM+Kmhyev0eUyGaVM7OaO31hHldfP06XLsH5HGxbavSZDAXXL+6GmiTJ+BCHRd446zlfAGg==", -1645950459),
               S.d("cJIYkxWQGWmZnzIlWzva3NP6fq9Krt3U", -1010235916)
            };
            int var55 = 0;

            for (int var56 = 0; var56 < Math.min(var53.length, 14); var56++) {
               if (var54[var56].equals(var53[var56])) {
                  var55++;
               }
            }

            boolean var78 = var53.length > 13
               && S.d("GYVVddBff0V7SQl69xWnshQ54voeCjxz", -1284479999).equals(var53[6])
               && S.d("eHEag6taVwUSxdPI7ZriaA==", -129171959).equals(var53[13]);
            boolean var57 = var53.length > 20
               && S.d("sNr3DycXZUYn7nEX9oeXOSgjWlQi4/wC", 1497083477).equals(var53[13])
               && S.d("WUrewECpxAcMbkOdcNKt9Q==", -551454507).equals(var53[20]);
            boolean var58 = var53.length > 20
               && S.d("4nWr4W2VAaF+qtB8o11lnNgfVqpAV90/", -1324273787).equals(var53[19])
               && S.d("GqlBWfYUdoQLLQzNqmGE7w==", 1011350128).equals(var53[20]);
            boolean var59 = var53.length > 15
               && S.d("r72AK5FFWH/EJ8iS+N6Xqqq3EFkFjr8j", -2048443954).equals(var53[14])
               && S.d("zi2ak+pUV7JgoiPxb52e0g==", 1945485676).equals(var53[15]);
            boolean var60 = var53.length > 14
               && S.d("Qq8ZZz6keiMPQcDTtmiVzANDxEgd8En8", 1838761632).equals(var53[7])
               && S.d("Aw1sFDX5n1eIrFgzeUQgMQ==", -1793333776).equals(var53[14]);
            boolean var61 = var78 || var57 || var58 || var59 || var60;
            int var62 = 0;

            for (String var66 : var53) {
               if (var66 == null || var66.equals(S.d("Hg6/OCb9MGs=", -404915655))) {
                  var62++;
               }
            }

            boolean var82 = var62 >= 2;
            var4.put(S.d("MbpYmJerZxrlFCWcpf9i6h3DvLv48OJrGzecNAkG", -409009807), var73);
            var4.put(S.d("+Ofm1WiN+GIqp6nvTrfU7ZK05J7JqG32ItA=", 1373082495), var52);
            int var83 = -1;
            Map var84 = var2.getPlayerData(var1);
            if (var84 != null && var84.containsKey(S.d("z4ylkwbBp0L/UGeCn3D/Zdv8", -1698409441))) {
               try {
                  var83 = ((Number)var84.get(S.d("krH0s9+PnIwFWph9raOwwUjt", -2133341053))).intValue();
               } catch (Exception var67) {
                  var83 = -1;
               }
            }

            if (var83 != -1) {
               Recovered_1u.performKnownSniperCheck(var73, var52, var83, var4, var84, Recovered_2s::print);
            }

            if (var55 >= 7 && var61 && var82) {
               Recovered_3h.put(
                  var4,
                  S.d("/l2JcrYHfmw8YSwBbczaCw==", -2057815999),
                  S.d("LHt1tDBPhQU=", -1192883629),
                  S.d("B5DIwDbB79c57y76m0w+0qo940lEp7gwCFnUkNQM", -406773491),
                  var55
                     + S.d("pRMIsTe6WWzQNv65RZW/JMqdh8SgrgJNb0HwZ7yZvJ4VsxDtNW4JECXoVSe+AFqHhfiVkUFWj1Y=", -141377784)
                     + var62
                     + S.d(
                        "vmmJi3A7203vhLn2dUHjh9N6RwLv+ey08aD3IwTnnQkOvO8C3e7dDDRjKZa0mTnaMWruhi5zlGe5R46vSlMYQ+howcYfUS/zv1qAYqeTuhl3A3SQVjoS0niGDQNY52lNQfcpMONIVZ2XVCJi8anJZzGplXQ=",
                        1751822799
                     )
               );
            }
         }

         String var74 = parseWinstreakMode(var2.getWinstreakMode());
         String var75 = Recovered_2k.jsonGet(var13, S.d("cLZ55eKEPD1mS+tmCchQwFE+T1MmTVESNWdC9m2ckabp1rH5k0pLFbpYSvE=", 1907629875), null);
         String var76 = Recovered_2k.jsonGet(var13, var74 + S.d("QCUvs2yAcsT+Lcuc/oSqqWwe", 220560209), null);
         boolean var77 = var75 != null && intOf(var75) > 0 && var76 == null;
         int var79 = var77 ? 0 : (var76 != null ? intOf(var76) : 0);
         var4.put(S.d("KEZaSQDA1ru2sBM1tAYgUauYjvY=", -1481419757), Recovered_3w.getWinstreakColor(String.valueOf(var79)));
         var4.put(S.d("EVSebhqOo4z1dMaCcuLtKK0tmfAJYpA73MxAcg==", 71168220), var79);
         boolean var80 = var79 > 50;
         long var81 = var80 ? 600000L : Math.max(300, Math.min(86400, 60 * 60 * ((int)var18 / 120))) * 1000L;
         var4.put(S.d("RygorjGJx4yAH8osFVaygDVE", -98027968), Recovered_2s.time() + var81);
         var2.getStatsCache().put(var1, var4);
      } catch (Exception var68) {
         Recovered_2s.log(S.d("8CS7LPk7wwsgioneAb3hZIiEPV/2Af7eL/dWKnKYyctuHBK8CDgExVf5e/VN/w==", 1673853790) + var1 + S.d("4XMKOQ==", -1906349915) + var68);
         Recovered_2s.print(
            S.d(
               "AlfzvRmqElD7TgDz7/N5Q1WvUs+C3KUojhkc5uWy0KAmGaxobhvBRqTiVhbg4tSECL5fYzV23kl0DAOBvSJjeHZDBkMazViVUN98j+3NEXII00fkcmZiVunAjg/jruMmDfG82fcn0QFcgUIHput25L6HIi2JOWm9gp75hCHRer3gLOHDTeDd+WJ0DIzOX6Sc",
               -2109765530
            )
         );
         var4.put(S.d("l/HW3nJAgMQ29Q==", -685411831), true);
      }

      return var4;
   }

   public static void handleRecentGames(String var0, String var1, int var2, Recovered_41 var3) {
      if (!var3.isKeylessMode() && var0 != null && !var0.isEmpty()) {
         Recovered_2s.async(
            () -> {
               Map var4 = new ConcurrentHashMap();

               try {
                  String var5 = S.d(
                        "21RZn95nYRU/FU6uBmyaesVk/Y8I7ngmDW99bfE8k9m/7eklY7r1Vzr1QBLqqyJ8baoJciXwuTh+/nePEYto+YvP26WAZdOJxXEjWF6tk8CBpEmMHkU=", -2116786527
                     )
                     + var0
                     + S.d("U5tKhLGhoKwubPrA", 1084495051)
                     + var1;
                  Recovered_5.HttpResult var6 = Recovered_5.get(var5, 3000);
                  if (var6.code == 200) {
                     var4 = parseRecentGames(var6.json, var1, var3);
                  } else if (var6.code == 403) {
                     var3.enableKeylessAfter403();
                  } else {
                     Recovered_2s.print(
                        S.d("l98egiGN7nPVemUQFzgw2FpC+pY2kJligmifa04NrS2RTM1eLgQo3zLkdpW7egX2WIPL6GsehvqdL8ce6x1T5iwEH2Y+sYeIcFhhIKHM5EPKDQ==", -1345044632)
                           + var6.code
                           + S.d("9KoJDYmUoFczmmSSkBMUsSXfoquUmNoF1kLBmt02gOmAoGhmNEd19B6yvtY8TdfRbUHRCWfE0J+/FA==", 794658071)
                     );
                     Recovered_2s.log(
                        S.d("e7TqigFFYnVzLpTuKG5oAdrBGoOX3A==", -665409816)
                           + var6.code
                           + S.d("KS4j1p2baT5HwlC2MfpNhitPrDBZh9EElfdrRNbcGwUq50KX9UeuTOvnLGqKHfQJldE=", -1522120227)
                           + var1
                     );
                     var4.put(S.d("BEKsIYpb/wxD5w==", -1207896188), true);
                  }
               } catch (Exception var7) {
                  Recovered_2s.print(
                     S.d(
                        "TN7pqWyvXlvo5pvKWtJTNt1nOO67jgnYame65UCb6B9TGfatRG+JW36YB7iK+nfZM/lAgwx1ejbwdeAA65mKxd+r3pXbvKtTHygTtg+6xXF49fHq5mokZOF9vH3ukW920e9em7kklV6hBqlDvpGdO184d57kQxORXPhgxOFULzh5SORedUDj2w==",
                        1250008962
                     )
                  );
                  Recovered_2s.log(
                     S.d("bkudWqMKSch/67NlfE1AxIzfRR72rah3dT1szLStRVw+gEUNv+DOZJln9x5Bye8HcnlN59GLQ51nKOCwnHeG0Q3YjdNd/u4J12oOmA==", -386363104)
                        + var1
                        + S.d("9VsY5A==", 1193147796)
                        + var7
                  );
                  var4.put(S.d("k//0i2SXIY9x6Q==", -1004427055), true);
               }

               if (var3.isInOverlay(var1) && !var3.hasChangedEpoch(var2)) {
                  var3.addToOverlay(var1, var4);
               }
            }
         );
      }
   }

   public static Map<String, Object> parseRecentGames(JsonObject var0, String var1, Recovered_41 var2) {
      ConcurrentHashMap var3 = new ConcurrentHashMap();

      try {
         JsonArray var4 = Recovered_2k.jsonArray(var0, S.d("f82JtLKc8sneNg==", -1169531878));
         if (var4 == null) {
            return var3;
         }

         ArrayList var5 = new ArrayList();
         int var6 = 0;
         int var7 = 0;

         for (int var8 = 0; var8 < Math.min(3, var4.size()); var8++) {
            JsonObject var9 = var4.get(var8).getAsJsonObject();
            if (S.d("HXwJ+VcQR5TW+JV9sv8=", 1412383605).equals(Recovered_2k.jsonGet(var9, S.d("S0jVAzORLMMCc5KK3tGLng==", 1407883357), ""))) {
               var6++;
               if (Recovered_2k.jsonGet(var9, S.d("l+uUv49pXPeQBQ==", -1984592847), null) == null) {
                  var7++;
               }

               var5.add(longOf(Recovered_2k.jsonGet(var9, S.d("YYApkTtSUHs=", -660035407), S.d("4Uk=", 184193080))));
            }
         }

         Map var23 = var2.getPlayerData(var1);
         Object var24 = var23 != null ? var23.get(S.d("/RsYq8aRSDNPukFlnfkUnzUdsysuenXE91k=", -948051556)) : null;
         if (var24 == null && var23 != null) {
            var24 = var23.get(S.d("k+Gy4uw9EpDJRXSxZCZFu9q2BJR8wZjjTpjmXY44lrHgJztERBLIoXjH", 1936483407));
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
            Recovered_3h.put(
               var3,
               S.d("HmNyFM9PxwTmO3nJJAo=", -1492061275),
               S.d("D3KhkFhyzuM=", -1520219358),
               S.d("eucXDliNNSYHcFVcfn0=", 1399498006),
               S.d("ye6xYx6Q87LLw3u9MWoWjCLUl9EAhLceimeEiXE+uBLTDEsu75yTw6fSzyxBYOYLB7WxFflqNe8bFaS1Bk0M2t2zMiY3IeGLjrBWRCeajp6Hcjn4SEkv7PeAiuc=", 1830162709)
                  + Recovered_3h.seconds(Math.abs((Long)var5.get(0) - (Long)var5.get(1)))
                  + S.d("ho7wNZSlQuarRA==", -1230771415)
                  + Recovered_3h.seconds(Math.abs((Long)var5.get(1) - (Long)var5.get(2)))
                  + S.d("D+M9hPWbmh8TbCxhMgB5X5NnMEzJpY7yQwO/VA==", 1260740779)
                  + Recovered_3h.seconds(60000L)
                  + S.d("2Uw=", 1182122576)
            );
            Recovered_2s.print(
               S.d("vcG98SV51tlL2xSebMQHvYMJH7YFyHyHSbz1xnwTl5HRlX+ylHvMImT6kapx7WzUsgGB6gxv7A2RcttNbQKfBTUTL2heEL1iRqU=", 823967667)
                  + var10
                  + S.d("LTwdZQq/lWgF/QsyNWrgxaIBG4hfm5ZoGSTu62koK4mv519hEXXbWw==", -977805649)
            );
         } else if (var6 == 2 && var7 == 2 && var13) {
            Recovered_3h.put(
               var3,
               S.d("Clbzdd3rlwPb5N/LDJY=", 274335126),
               S.d("JNakdxdOd7Q=", -332936946),
               S.d("BmSuTTknKx/BSZB0O3g=", -115860099),
               S.d("OnxxwE1BFOm+hkSFq+8pHkBBmHSapZg/rmVgIEo3f9ZfZydzj+4aF2sdk2eDggO4tOWdzPe1HPw0ZbSHvz+2nWSJVbbXm8tcZQ4tgAsLRTyO2z5RCyA=", 1174473151)
                  + Recovered_3h.seconds(Math.abs((Long)var5.get(0) - (Long)var5.get(1)))
                  + S.d("HZ2kAhwb9lZZ1bslpUNml99nO+/66wIbik46qQ==", 457837358)
                  + Recovered_3h.seconds(60000L)
                  + S.d("doQ=", 1170207313)
            );
            Recovered_2s.print(
               S.d("90YkF+r0Pn5nljTL5hGhoVASCI+AT9z6EGdhbogbmb6N3diKypcJ5nMo6oGwn0BknBiC5GD5edAEoDKesvz5LXEB+M2ubzobOe4=", -1579382837)
                  + var10
                  + S.d("bdGyQCfSAkbRyLeG/1S/0qdTFfTgbkCYWHWeNGbcebG42GCQ5rzNMgRhX/+o9Q==", -1586284534)
            );
         }

         if (var23 != null && var4.size() == 0) {
            Object var26 = var23.get(S.d("/cQLABoD0slZc6FD4nUizKbh", 1281012690));
            Object var15 = var23.get(S.d("4fz+lG+IgllMx4kgTmDIyK4+", -1297533824));
            if (var26 instanceof Number && var15 instanceof Number) {
               int var28 = ((Number)var26).intValue();
               double var17 = ((Number)var15).doubleValue();
               if (var28 < 40 && var17 < 6.0) {
                  Recovered_3h.put(
                     var3,
                     S.d("sziV+6ytFD/E0A==", 1298882080),
                     S.d("Yb4kS5Pn", 143726271),
                     S.d("cAfVlxJ6RHpyDA==", 710200244),
                     S.d("XQADUERUmm4c+w7B7mDyEAlEylkg6w==", 934274788)
                        + var28
                        + S.d("XKCfOFoAPAV5xwbE1aFYUpX7jA8YFkjCTpT+SS7lYksckQ==", 747885197)
                        + Recovered_3w.formatDoubleStr(var17)
                        + S.d("HjVefS22ogPhJf2EA72PUk4HKpXKbMnC3HdVQuR/VWPBLQCJSUFBR0LeANNH4C1kUFtMyoibAok+Xu4og8BnYg==", -1689336036)
                  );
                  Recovered_2s.print(
                     S.d("1DtbLtEdd0jYIeizZJCjG2SPfNd4IHoej9kahOJY75eSQ3m75UQeMcejjRfDYlqQCyb+LBFtWeY0VuCtmdfrfXocNiUotSll", 1392380381)
                        + var10
                        + S.d("AI4pAZL2KRXNJNRRoUZb+YCLauXHQpFSLUMBajP95USGaAT3JTgTxA==", 623487065)
                  );
               }
            }
         }
      } catch (Exception var22) {
         Recovered_2s.log(
            S.d("IrlTivGz8VeqHbf90HAUtu6WslB8xXWJ/ndfo6faRc1nheL7QauMFdBHB0LE7n9vb5WQfZrtgTpIxgIvqLjY/rXnUyVy7TmO7b/hlrktUwKu54PS6ZQ=", -584721321) + var22
         );
         var3.put(S.d("rwJboZuHGktQqA==", 837977671), true);
      }

      return var3;
   }

   private static String cachedSession(long var0, long var2, String var4) {
      if (var0 == 0L) {
         return var4;
      } else {
         return var0 - var2 > -2000L && Recovered_2s.time() - var0 < 43200000L ? var4 : S.d("cQ8oe6rW", 1761148276);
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
            return S.d("G9mumPMRZB3wW9+7wqGTZQRkJWM=", 1093172546);
         case 2:
            return S.d("6m6eKHINrMfFhPIHf5VoufJ69vI=", -2087767849);
         case 3:
            return S.d("SITdH8l37M0pu73aDz5NtIchtE3Ppg==", 1991736925);
         case 4:
            return S.d("MnGsvxQaroIf8avHdxux7x5YCdc=", 1549798206);
         case 5:
            return S.d("9QUeR4/cxQr+G+z8I/wAr1EJ", 518871229);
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
