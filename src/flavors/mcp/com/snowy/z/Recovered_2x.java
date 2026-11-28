package com.snowy.z;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.snowy.auth.S;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class Recovered_2x {
   private static final String CACHE_PLAYER_URL = S.d(
      "Qnz+JTmhQAEPKsQSFFCAe3L9T1HSk2V4OcjVSV/FLQQnsvuI48SE4Ao5REJFfVj6cWeCrvJPtdHBTCiiGXg+La4iLpu23jJOP36NNQDS4kKc4hQQYPqt/2Xo", -727017663
   );

   private Recovered_2x() {
   }

   public static void handlePlayerStats(String var0, String var1, int var2, Recovered_3b var3) {
      if (var3.isKeylessMode() || var0 != null && !var0.isEmpty()) {
         Map var4 = var3.getStatsCache().get(var1);
         if (var4 != null && Recovered_36.time() <= (Long)var4.get(S.d("fUaSOhewUi5hHzJL0vwyjltk", -42288572))) {
            ConcurrentHashMap var5 = new ConcurrentHashMap(var4);
            long var6 = ((Number)var5.get(S.d("Yjgg+hP6ioDJUA==", -8276525))).longValue();
            long var8 = ((Number)var5.get(S.d("95gjgBT+oiAW3dWV", 1717193896))).longValue();
            boolean var10 = var6 != 0L;
            String var11 = S.d("fqr/fWc/mLVfbg==", 1595928905);
            if (var10) {
               if (var6 - var8 > -2000L && Recovered_36.time() - var6 < 43200000L) {
                  String var12 = Recovered_3m.calculateRelativeTimestamp(var6, Recovered_36.time());
                  var11 = Recovered_3j.getSessionColor(var6, Recovered_36.time(), var12);
               } else {
                  var11 = S.d("TgreXunbUmPnJXZ33n3dvDsN", -1956173831);
               }
            }

            if (Boolean.TRUE.equals(var5.get(S.d("6Op+pMQR1lZU+Z7pIBc=", -2142505955)))) {
               var11 = cachedSession(var6, var8, var11);
            }

            var5.put(S.d("89480LrTrCvYcGFFBtE=", -389503784), var11);
            var3.addToOverlay(var1, var5);
         } else {
            if (var4 != null) {
               var3.getStatsCache().remove(var1);
            }

            Recovered_36.async(() -> {
               Map var4x = fetchStats(var0, var1, var3);
               if (var3.isInOverlay(var1) && !var3.hasChangedEpoch(var2)) {
                  var3.addToOverlay(var1, var4x);
               }
            });
         }
      }
   }

   static Map<String, Object> fetchStats(String var0, String var1, Recovered_3b var2) {
      Map var3 = new ConcurrentHashMap();

      try {
         if (!var2.isKeylessMode() && var0 != null && !var0.isEmpty()) {
            String var4 = S.d("TPP8wozRhkkfaFlOKLbyvOTmKku25iDuo6lTUGKqA58TEKQ2jQX0iwJ5lWo2aFrbUMnVZWcPmuOkbX7wQl+TU+Di1pvnLrcGdkX72g==", -2023315786)
               + var0
               + S.d("3byrD120QdTUcY98", 1193564258)
               + var1;
            Recovered_2w.HttpResult var5 = Recovered_2w.get(var4, 3000);
            if (var5.code == 200) {
               return parseStats(var5.json, var1, var2, false);
            }

            if (var5.code != 403) {
               Recovered_36.print(
                  S.d("8AqQKwQ9p3ZYscIfZm3upKF9Fwg3wNFond2sqv69AKlypCDfKPEpCauYjDtP/bfoFL6GAXPdYv2jY2E93nUDEIBcF85khbVVz4cUZtsdRfC7mg==", 2130220102)
                     + var5.code
                     + S.d("cf4Cq55az3DNRVXEQTAoWJTYmjliN0tfDFf06G9hpZbowU4gioPSXvaUJIiG1w==", -243467233)
               );
               Recovered_36.log(
                  S.d("Wv3v+F69mO7lL1YVPt2CtqHv+CYhGw==", 1235449232) + var5.code + S.d("1OPLUZbxd4tGN1aSPsWTBu48vQS1Vec51iXZ/PTpXGG0WWiX", -116724852) + var1
               );
               var3.put(S.d("WOds+amYik+IJA==", 1523311574), true);
               return var3;
            }

            var2.enableKeylessAfter403();
         }

         String var7 = S.d(
               "ksUNm1B9cSK33yh/dAH9tJ+wtSxQLcgQaP4BFhBj/i/0MhbnqTLyyP14B6bY4232Y+j51n7PC3KBXum12JXAb5VPZlKM0PmhLYHB1jIXJiKfMdLnWdI3LkZ3", -1582631069
            )
            + var1.replace(S.d("IW0=", 876410095), "");
         Recovered_2w.HttpResult var8 = Recovered_2w.get(var7, 5000);
         if (var8.code == 200
            && S.d("FKQrAJ2NLb0=", 800059149)
               .equals(Recovered_3q.jsonGet(var8.json, S.d("Dkghe7hrjEqdOC7IXfE=", -2042086184), S.d("EBBjJLiU+qw5KA==", -1515291928)))) {
            var3 = parseStats(var8.json, var1, var2, true);
         } else if (var8.code == 404) {
            var3.put(S.d("bfiTqxCcWDpoyzbG", 549584446), true);
         } else {
            Recovered_36.print(
               S.d("gZrg6Pe/fTc97dw72FYXF/yXXzxd8QMfSyds7FZkyx8IPxnUJzwcQC+NoJkJjAxaxDM+e23xuVk53j7g9bN3fWqnGU/u28Uc4QMButOPLhgBEA==", -109296060)
                  + var8.code
                  + S.d("cR5USa5LftIEAVjS64AB5gCFxnu8v+I1aAJoDf5/fhsNLcwD7ZtlASAAdF5FofjnmPa01k/wekbthm8iMJi6vOILIzh/cIw+OZ3QP0F8bOc3UzgX4npK+w==", -1425898802)
            );
            Recovered_36.log(
               S.d("Pdk8AuBTDYcrwReDrDYFY4J+okrknA==", 666375741)
                  + var8.code
                  + S.d("XibW0mqHGI7excDXhaLqNFJzKQo4oBSt5IlkKG5PEV0XkAg045Tq2NElFV0aOChrjZWWrfgy5dhGbOBuhKBLqMzU", -1636666030)
                  + var1
            );
            var3.put(S.d("dPpU9CFisvWGlw==", -283389211), true);
         }
      } catch (Exception var6) {
         Recovered_36.print(
            S.d(
               "FBLoM8otBlaYYfGTTeO7OGRqYZShXO+y9fIWZQBvJdUW6sY73vfUiNuuppSOCHTkNU9zHbJJoBxCP4LVh+LKZ8x47Shf0aU01SMYm48G8OWz7a2OHGBbTRYAgi9ZX7oG3K21ozRrIPDmERFsWeIkU/UTJ4yH4UE51jiGtQ==",
               -888341788
            )
         );
         Recovered_36.log(
            S.d("Dhhej4ktw9YRZ7yh+7HnXJLadhPRn8S4kTPD5MHdcVAmQpvgUEZjwsa6n/tl+erW6NAd/9XWghzGpt2RLZY=", 1887029849) + var1 + S.d("6nGsIw==", 1996750270) + var6
         );
         var3.put(S.d("fUfMEFD/cvWnPw==", 2006458804), true);
      }

      return var3;
   }

   public static Map<String, Object> parseStats(JsonObject var0, String var1, Recovered_3b var2, boolean var3) {
      ConcurrentHashMap var4 = new ConcurrentHashMap();

      try {
         JsonObject var5 = Recovered_3q.jsonObject(var0, S.d("IvxPjIJlaL8iGy0O", 1950020457));
         if (var5 == null) {
            var4.put(S.d("o0eCQaB1W1NLvv7P", 2052558336), true);
            return var4;
         }

         JsonObject var6 = var5;
         String var7 = Recovered_3q.jsonGet(var6, S.d("8EicQSOYbiJmd5XCuMTffwirVtb/lA==", -1251200668), "");
         String var8 = Recovered_3k.getFormattedRank(var0);
         String var9 = var8.substring(0, 2);
         String var10 = var8.length() == 2 ? var8 + var7 : var8 + S.d("kxw=", 32153488) + var7;
         var4.put(S.d("oYKk+e2gxzqtBCPf/gDQM26Yp9onzI5R3rouQbkFtXg=", -156045702), var10);
         var4.put(S.d("EhJ358kOFtKKTif4wbTY0seaSRRaQebU4+QFUfGe+1qX8FepzXp/bNKg", -168741781), var9 + var7);
         String var11 = Recovered_3q.jsonGet(var6, S.d("LVakleULrhUNt3IFLjpMngAGGF0ioUkT", 1358900303), S.d("n69baiUmQ7LYF0Ud+ZM=", 302946994));
         if (!S.d("BUBN5Ibc7gazxy2fhGE=", 1164723199).equals(var11)) {
            Recovered_3l.put(
               var4,
               S.d("Tap9OvSfP94fymv77hznjg==", -1542350297),
               S.d("ZFw4Tpar", 1959428544),
               S.d("3NXE+7E4lpDo5GWTq3ytzA==", -1587833802),
               S.d("qBvfk5O/VWp315DN2nlLyVKHJt2U1UMwA+lT7KJlbOcK8O//p7Kml6xX", -1081053477) + Recovered_3n.capitalizeWords(var11.toLowerCase())
            );
         }

         JsonObject var12 = Recovered_3q.jsonObject(var6, S.d("z1RcDP8d8YsXUA==", -1016513475));
         JsonObject var13 = Recovered_3q.jsonObject(var12, S.d("HQT24NzUFJRP1QfWhh8=", 1761734278));
         if (var13 == null) {
            var13 = new JsonObject();
         }

         String var15 = Recovered_3q.jsonGet(var13, S.d("g7Wv4TrK5uE/Ox9nVpHkbuGN58U=", 1735697883), null);
         int var14;
         if (var15 != null) {
            var14 = (int)Math.floor(Recovered_3k.expToStars(intOf(var15)));
         } else {
            var14 = intOf(
               Recovered_3q.jsonGet(
                  Recovered_3q.jsonObject(var6, S.d("N76Y9Q268kn0xuxEU1ThhS7930Li1Gld", 478640479)),
                  S.d("KB1e+dkMmcuKc2l7OKlGGTPCCW5pBNp2exw=", 1312333202),
                  S.d("cgs=", 466902162)
               )
            );
         }

         var4.put(S.d("ny524MkiRS0=", 581042182), Recovered_3k.getPrestigeColor(var14));
         var4.put(S.d("5OrZXSQXH+Wlgsgadx5XpGwY", 1157250302), var14);
         double var16 = Double.parseDouble(
            Recovered_3q.jsonGet(var13, S.d("tYBFMoU03KZ7X4saR+LFi/eAHtlO22YoZWiKTCu6BylMmmcJ7Wc=", 930160272), S.d("DRk=", -1386935350))
         );
         double var18 = Double.parseDouble(
            Recovered_3q.jsonGet(var13, S.d("5snSpTba+BustKhfGUg/qI7cSZ7TD7J+UqpwtTR3GBuHwI+Wdkj0EQ==", 540394508), S.d("SJU=", 814508359))
         );
         if (var18 == 0.0) {
            Recovered_3l.put(
               var4,
               S.d("TIIlZMMp42rwLBfqQh5QC2+zTFvPiQo5eAw=", -166122746),
               S.d("4VXutI4U", -796003299),
               S.d("kd76preUbLw09GO+Walk+tJMSNx3gcQ0Oqc+G3qeN+k7mw==", -672285008),
               S.d("R460yoQ4RTd5V24KnsvO6uQ9ikcCA36bc9kAGZjN3zu3rCVNnQy4JsPvs5/Eplb3", 1169917455)
                  + (long)var16
                  + S.d("mqPEkAz6bVEvJpTc8Kr11hIn02zbnNEjzmA=", -752164276)
            );
         }

         double var20 = var18 == 0.0 ? var16 : var16 / var18;
         double var22 = var20 < 10.0 ? round(var20, 2) : round(var20, 1);
         var4.put(S.d("Tslon0jNJfw=", 932033751), Recovered_3j.getFkdrColor(Recovered_3j.formatDoubleStr(var22)));
         var4.put(S.d("51fAHFuKVHn+QVA45cvLsqS9", -329791766), var22);
         double var24 = var14 * Math.pow(var22, 2.0);
         var4.put(S.d("iDymn1N2zGyvcdlx4IqZayBLWNw=", 107963629), var24);
         double var26 = Double.parseDouble(Recovered_3q.jsonGet(var13, S.d("0kDeUPKj4KiQCQrXB8ye06Sa7Kf0ltfDwVE=", 1475517867), S.d("xAM=", 445949237)));
         double var28 = Double.parseDouble(Recovered_3q.jsonGet(var13, S.d("k3ckC96WqjFvJOqnSDB+FYst/1C5TEybmHcrpQ==", -698956566), S.d("5rg=", -1952729622)));
         double var30 = var28 == 0.0 ? var26 : var26 / var28;
         if (var30 > 1.5) {
            Recovered_3l.put(
               var4,
               S.d("dceFAVaHK7l0I/1q", 1264908539),
               S.d("TlS2/iI8jlI=", -1867916740),
               S.d("dbBD9t4YyulMZxa6mbg=", -1220369061),
               S.d("RAhch/NnlppfOS+HTMW5eBMG8xXvwuZFRxXYOwBq5i355i36WN0=", -333859975)
                  + Recovered_3j.formatDoubleStr(round(var30, 2))
                  + S.d("MvNefQ==", 708460940)
                  + (long)var26
                  + S.d("XH5xDvVL4ZFcTx3/7oEAFNRl", 1260008902)
                  + (long)var28
                  + S.d("Xki5yal7HvYxc0IKHIdf42ogKuHkdZaq4yW77jyHlpMIMJkuQ24=", -1812087572)
            );
         }

         double var32 = Double.parseDouble(Recovered_3q.jsonGet(var13, S.d("0k2rLUdt1kyddO8nX1q9FjXN99YsCVKC", -774104668), S.d("1Wc=", 1511485257)));
         double var34 = Double.parseDouble(Recovered_3q.jsonGet(var13, S.d("OhoxKzBLJKryvwYQQyDBbOdSDazTaHyfcuKRcA==", 317772509), S.d("n4k=", -1476501493)));
         double var36 = var34 == 0.0 ? var32 : var32 / var34;
         double var38 = var36 < 10.0 ? round(var36, 2) : round(var36, 1);
         var4.put(S.d("JopdVI2Y", 1410260104), Recovered_3j.getWlrColor(Recovered_3j.formatDoubleStr(var38)));
         double var40 = 0.0;
         JsonObject var42 = Recovered_3q.jsonObject(var13, S.d("YSElN2O2DkdLl40K+oDfdw==", 1374358554));
         if (var42 != null) {
            JsonObject var43 = Recovered_3q.jsonObject(var42, S.d("CiJEBWr52KitLyDmjMs=", 2023318347));
            if (var43 != null) {
               String var44 = S.d(
                  "N9IEQMfGR6SXE3eAaMH/szAG8Db9f/VOjhEysDmYb7rMUjnQREgUz2W7zaX93ZyGE4xMy0mT6wUtV7xW9jehLqbopXjsqBgvat6ExfhEWenmvYS6JqCbWwV4y+87uZTI6FRr93cT",
                  -1443646733
               );
               String var45 = Recovered_3q.jsonGet(var43, var44, null);
               if (var45 != null) {
                  var40 = intOf(var45);
                  if (var40 < 7000.0) {
                     Recovered_3l.put(
                        var4,
                        S.d("OJno3C+VfgPNw9BlVAnk157EEsowyDHM", 2144817667),
                        S.d("CqoKqKVU", 52866442),
                        S.d("zjfvttxkkikZQiLlhsmgJX7ovgeOOhZeJf8=", -1613606287),
                        S.d("brfJc0b4gINqM1xg5ggYG5vYO/EkvDnYJqwVD2Npv36wQ/Bspc0oCDuWsLYunDYAMtUEiUtaOmX0lYa2mucUAHpwy+M=", 546895337)
                           + Recovered_3l.seconds((long)var40)
                           + S.d("KcvsjfLW/sTa1663oeNRnP1ihnM=", -1820278101)
                     );
                  }
               }
            }
         }

         long var70 = longOf(Recovered_3q.jsonGet(var6, S.d("sXymeuWdnkI0vaEnZ7TN8CTI", 1323558058), S.d("ueY=", 773701975)));
         long var71 = longOf(Recovered_3q.jsonGet(var6, S.d("Y1hcTnLTF0DaDPEGPapt1VKmwlY=", 633000385), S.d("tdU=", -869493247)));
         long var47 = longOf(Recovered_3q.jsonGet(var6, S.d("wphFrzGy5gI4rdoAskOF8lnb3Dk=", -1181890508), S.d("Vnc=", -1388466172)));
         if (var47 != 0L && var70 == var47) {
            Recovered_3l.put(
               var4,
               S.d("vNXzRijTGEzci5wMohWf/MVlqsk=", -744068953),
               S.d("Tsx3nNe02O0=", 870092262),
               S.d("vUOM+T4lPGwxKsoqYAjC5qqlPEltag==", -1114211086),
               S.d(
                  "2xgY9yIN3tf2nlhb4CResj+rKMgq3bwl3ocNPmalwW8SHk9jSeXY0zJqarN/PimwQ2P4pIeS+W4GnMt/+c6tGW3OEmLd9CpWM8HDrKj1+FACzuWeb6DCnO10VPpiqwEMWO/8B/Rx7XLJ/NnVxWCt66UJRaE9Qg==",
                  1329129488
               )
            );
         }

         var4.put(S.d("8oMQvFz9V8PCgw==", -1099813093), var70);
         var4.put(S.d("h/ElfDNEV6G0IIAM", 1075889485), var71);
         boolean var49 = var70 != 0L;
         String var50 = S.d("oqz09KdeWW6p3Q==", -1806540704);
         if (var49) {
            if (var70 - var71 > -2000L) {
               var71 = Recovered_36.time();
               String var51 = Recovered_3m.calculateRelativeTimestamp(var70, var71);
               var50 = Recovered_3j.getSessionColor(var70, var71, var51);
            } else {
               var50 = S.d("rvUOTy3vVyAYADGY8x7ohljs", -483689353);
            }
         }

         if (var3) {
            var4.put(S.d("qyzRnxH3HRqp8/Xp2+w=", 856478013), true);
            var50 = cachedSession(var70, (Long)var4.get(S.d("mguKw3wX2/hXHr7D", 1612342833)), var50);
         }

         var4.put(S.d("2mAJ2Xa3CjVJ9PqHCOI=", 1904785808), var50);
         var4.put(S.d("WgN/7mrevMyBuXQJqES9cxhbLcBGkiMF", -83955025), var70 * -1L);
         if (var14 < 40 && var22 < 6.0 && !var49) {
            Recovered_3l.put(
               var4,
               S.d("XWAAstAQ9iPB5Q==", -234969014),
               S.d("EShXbKCS", 505367241),
               S.d("QDRdOJIk/h0lqg==", -1931209651),
               S.d("JbFGi3iigHlTOCODGfb013KA0NxtJg==", 525560059)
                  + var14
                  + S.d("3OE6dOkrZK2AGL+pheqS18LiRt3533VUj/A0pNSiM80+pA==", -275872666)
                  + Recovered_3j.formatDoubleStr(var22)
                  + S.d("42XdMG2XAIy0iaVdgvEmCSO4WSlcQBmi+xpA2xfGGEGn7IZe2pMtaNhWsxTeuYfwq+173D0Vq7A7xj80DLQmcrDqofL+am8LV7w=", -178651654)
            );
         }

         String var73 = Recovered_3q.jsonGet(var13, S.d("vKhcUY6rXUH1sEVof5DjqNdWBDoEeAMe", -630543741), null);
         if (var73 != null && !var73.isEmpty()) {
            String var52 = Recovered_3q.jsonGet(var13, S.d("gUu/WT9zoHnUcn1rNPjtEi3c6RBsoVyMb/RXWQ==", 1772375553), "");
            String[] var53 = var73.split(S.d("4hI=", -2034053477));
            String[] var54 = new String[]{
               S.d("Stv4L/aQx60=", -511389939),
               S.d("gb9WCoDyIhTKaE0dIYITbrQWueV26A==", -1832288291),
               S.d("6wjFWvg3y+yw4fVf8VHDM4tuv3QjYRCPTo1L8rBa", -1169654374),
               S.d("zCTAORINSIiL6cYLGE2KTRUYMacrLUdKXg2MgA==", -54245599),
               S.d("5wEac1uy", 1704324257),
               S.d("UKWrQxfYm/NN9avJPrZ9VmukYsHsvJ4LACScRtdoh94AvrgJTaZj4ba5fKfM5fNzzIPG/zmgjj8=", 465769392),
               S.d("I+KuF7cK", -644426007),
               S.d("+3Rh8KOvdborBDhqVQg5esVaj+ToLnxf2OhyEfvg", 783803359),
               S.d("gAsxF3zI/+n+z4Tr9X7LfMwXtwc=", -383927581),
               S.d("zPPApxvINrftLBiFg3ygALCDRlI=", 448580887),
               S.d("YYLXbbdTdzvTXmTD", 1450549166),
               S.d("q+Ib+VCKLzdO3w==", -1854303439),
               S.d("fXOckqJj95R+qFVA4Kbf3iUzOXCszSBUAI1QbdHqSsuVDuKqRmkUkayeqplU4w3UTdPm6y/PAD9r/uqRzbQNig==", -361244421),
               S.d("Yi4Nu3llX1ppsst7/H89nrf5HDR8WG4e", 2104788318)
            };
            int var55 = 0;

            for (int var56 = 0; var56 < Math.min(var53.length, 14); var56++) {
               if (var54[var56].equals(var53[var56])) {
                  var55++;
               }
            }

            boolean var78 = var53.length > 13
               && S.d("tBlXJm4+rcD6lL1OI018snb9nAriutDj", -1574156068).equals(var53[6])
               && S.d("xgWXIDxBtbxATSgh/iKcig==", 284813036).equals(var53[13]);
            boolean var57 = var53.length > 20
               && S.d("J6uhx79Ks2P6aqDpKGo/10NGcjYAqDk7", 1627556297).equals(var53[13])
               && S.d("welL8EIVkYnGAFdAw+upJQ==", -1315318621).equals(var53[20]);
            boolean var58 = var53.length > 20
               && S.d("YHjU5F+gHz0SLffgzw5ftnEe8xmT8RSR", 1454663784).equals(var53[19])
               && S.d("Xw3aCVNBhIeNxkeHleUtSg==", -392369250).equals(var53[20]);
            boolean var59 = var53.length > 15
               && S.d("HxeYt/ZGNS7crjANAGp/F86s6pXsO6En", 2107077584).equals(var53[14])
               && S.d("p4WAPqXCQG8DVJ8yJ4+SLw==", -1583545158).equals(var53[15]);
            boolean var60 = var53.length > 14
               && S.d("uDC7QNR9ZCCRtXvsZU872peDXpTGA0KC", 1799355491).equals(var53[7])
               && S.d("kX4TgURQJQDZcRFsKgiEEQ==", -820465639).equals(var53[14]);
            boolean var61 = var78 || var57 || var58 || var59 || var60;
            int var62 = 0;

            for (String var66 : var53) {
               if (var66 == null || var66.equals(S.d("c6Es6QdAV/A=", -1413747598))) {
                  var62++;
               }
            }

            boolean var82 = var62 >= 2;
            var4.put(S.d("eVjwMYFc3xnPNDVGB4v3uX5GZlpjQgyOWc1K3dWb", 96456273), var73);
            var4.put(S.d("XzpAguJJ2D/jkQy9oa6FLrXyIQaP3tBL6c4=", 1467501386), var52);
            int var83 = -1;
            Map var84 = var2.getPlayerData(var1);
            if (var84 != null && var84.containsKey(S.d("E9AGes1x51KeXUBEtP8zlhrl", 456540466))) {
               try {
                  var83 = ((Number)var84.get(S.d("f33Garriflo3xZPc1XBcKk/n", -1431420323))).intValue();
               } catch (Exception var67) {
                  var83 = -1;
               }
            }

            if (var83 != -1) {
               Recovered_3d.performKnownSniperCheck(var73, var52, var83, var4, var84, Recovered_36::print);
            }

            if (var55 >= 7 && var61 && var82) {
               Recovered_3l.put(
                  var4,
                  S.d("GetaPrvgM8+etcRCxFZksw==", 982664276),
                  S.d("fEJ2sI31wII=", 1515845020),
                  S.d("4G4Lj0X6rjwEW9S7x9lsyAUIKUyd6/6DFSABBf4S", 868228550),
                  var55
                     + S.d("TR92HS2isGF1s3fW8lzDGxaXVc5N+FqA+DSeWJ7V4vbudX6yFN66exPQIvu7/OChvM5v6SVJpgU=", -572998843)
                     + var62
                     + S.d(
                        "Ae2aZ9UnqXtoJFFPkDnGuDhL+TB6hXu4tbWnCO1jw0wzq2i2dmxpmRNnXOqfe0NJQmYxwj2LCaMZT70TKhPvxlzssgwk9E5gG8hyUWXYnKGQ8UyQ4iHaDOOLcKyuv1sMiyC/k+xZneXfrN2RhO7A6Y+sxU8=",
                        -876047982
                     )
               );
            }
         }

         String var74 = parseWinstreakMode(var2.getWinstreakMode());
         String var75 = Recovered_3q.jsonGet(var13, S.d("OjzSe4dr7nZv2c9gXRYQR7+X3C+jLUFckfafd4phdP3XLIkY6fhEhizNu5U=", -1429730131), null);
         String var76 = Recovered_3q.jsonGet(var13, var74 + S.d("4vfFNMfYbqG981LqQfSBCb8U", 1209362173), null);
         boolean var77 = var75 != null && intOf(var75) > 0 && var76 == null;
         int var79 = var77 ? 0 : (var76 != null ? intOf(var76) : 0);
         var4.put(S.d("bYq45e5+WVFaTqZZ/Mpc5oKPb0g=", -1752549165), Recovered_3j.getWinstreakColor(String.valueOf(var79)));
         var4.put(S.d("94Bt3mJqUc3HSd0mqKOf5Vwqiaz3rT2U9kRVFA==", -771986272), var79);
         boolean var80 = var79 > 50;
         long var81 = var80 ? 600000L : Math.max(300, Math.min(86400, 60 * 60 * ((int)var18 / 120))) * 1000L;
         var4.put(S.d("0w2ZUzQMhWfrplwuEobf7mwo", -1086766406), Recovered_36.time() + var81);
         var2.getStatsCache().put(var1, var4);
      } catch (Exception var68) {
         Recovered_36.log(S.d("O7k6c1itqfKNULmvGVVFKuN4nDAzjyDaV4gxnXWGOAdfKVPqbjQzAFfnoRYonw==", 411652306) + var1 + S.d("5J6c7g==", 1516222684) + var68);
         Recovered_36.print(
            S.d(
               "PPCg8v6xy/kuIOWBj46x4DN9mhTIFz9DizptGToWLokDH2dA4Ij9C6+Zt7ew5o70tsqYfLYYeZlF1hQF9qCDeosjp/6dPGjMlwURjau2b6ZpFKBr1YIv0hMLt4af/uwK8UQmiD+yu8mSuZG5M9XL4YZ7kP91f3GYH55Y18UvsmTLwRxmerFKpx7UlgW5q91J",
               -575183363
            )
         );
         var4.put(S.d("i2DO53PEF1/48A==", -461404100), true);
      }

      return var4;
   }

   public static void handleRecentGames(String var0, String var1, int var2, Recovered_3b var3) {
      if (!var3.isKeylessMode() && var0 != null && !var0.isEmpty()) {
         Recovered_36.async(
            () -> {
               Map var4 = new ConcurrentHashMap();

               try {
                  String var5 = S.d(
                        "B+zbPD1CNKKK8NGqUntDuh+C+xWBj8r8VQkuzoPM8RNGkXzhcoXBHf1lsPCY+hIBj0wGWZCQeqr8UTjCf4fqvosDAYwNdSAUyipYhARDdhU32pVWTrg=", -685348403
                     )
                     + var0
                     + S.d("06DcBbquszXqI1qM", 1674448939)
                     + var1;
                  Recovered_2w.HttpResult var6 = Recovered_2w.get(var5, 3000);
                  if (var6.code == 200) {
                     var4 = parseRecentGames(var6.json, var1, var3);
                  } else if (var6.code == 403) {
                     var3.enableKeylessAfter403();
                  } else {
                     Recovered_36.print(
                        S.d("s1YQ/XMhwBGnhlYfZIPfUvuv7NQn0NKYrPKNpQNDQWwAHOF0BCOiKrt/Kmd+PKx/iUKnRJ+C7q69BxWEY0jBc05557QjoS2uKWi6G8Z6DyHi0A==", -65262097)
                           + var6.code
                           + S.d("bVk+q/iCxiN4EIbwH60QGwwSAHVMbgxCbFUB4/aytcyPo1UOjl6ZcZhBb4p88zCiVJFeqPsPhh8cwA==", -862469769)
                     );
                     Recovered_36.log(
                        S.d("GoL76BrZSUUJ/o4HIXJc8OyvJfyJQg==", -172490215)
                           + var6.code
                           + S.d("xffKkwdvl868KIAHm3q3xNL/sREpEk1wMG6jkINciYVEl9ivLgtVIdG3el9P9iO8pco=", 1628639554)
                           + var1
                     );
                     var4.put(S.d("XSm9jPCLPKb3oA==", -976811370), true);
                  }
               } catch (Exception var7) {
                  Recovered_36.print(
                     S.d(
                        "mkzEpD8YEGHTlDi+klb/HBi/SjUJRB+ky83DRzsUjoo1HwmKQ5invgCi9jnUrg14jPyjQlPyl8+L4ETn4oVGZTWlok0dpvbfJa+J2gY/cjwEFxzy1xpGYAL5Zya+fN4zEWMUztOHaaU4u/Xg3oRRqn2dmYopZv0wIOiSDB5VtzdfYwN1g7E/hw==",
                        -565408688
                     )
                  );
                  Recovered_36.log(
                     S.d("/tr7cfL5ts9vZnIQEEK+4Evt2SbxDAJX/Sh+7ZmHKg68O8F39yfY9N2kubOXa02gKCQ4fkKrwOZN64qeOGKIi/7FPE5cAxQKBL43wQ==", 1039385379)
                        + var1
                        + S.d("VxMsdA==", -1261201979)
                        + var7
                  );
                  var4.put(S.d("t+kJrhcK+aHacg==", 523993566), true);
               }

               if (var3.isInOverlay(var1) && !var3.hasChangedEpoch(var2)) {
                  var3.addToOverlay(var1, var4);
               }
            }
         );
      }
   }

   public static Map<String, Object> parseRecentGames(JsonObject var0, String var1, Recovered_3b var2) {
      ConcurrentHashMap var3 = new ConcurrentHashMap();

      try {
         JsonArray var4 = Recovered_3q.jsonArray(var0, S.d("O9L6gf1ekTQWmQ==", 1646958290));
         if (var4 == null) {
            return var3;
         }

         ArrayList var5 = new ArrayList();
         int var6 = 0;
         int var7 = 0;

         for (int var8 = 0; var8 < Math.min(3, var4.size()); var8++) {
            JsonObject var9 = var4.get(var8).getAsJsonObject();
            if (S.d("K+bGthf7LhUnIWSlyGg=", -1932974890).equals(Recovered_3q.jsonGet(var9, S.d("rr5UNNS/jb4tR2sl+KNWjA==", -1873709961), ""))) {
               var6++;
               if (Recovered_3q.jsonGet(var9, S.d("ziWPBk69y43g5A==", 1792780929), null) == null) {
                  var7++;
               }

               var5.add(longOf(Recovered_3q.jsonGet(var9, S.d("OOJmcnbILOo=", 956758307), S.d("gjw=", 1103570055))));
            }
         }

         Map var23 = var2.getPlayerData(var1);
         Object var24 = var23 != null ? var23.get(S.d("F45w+i81NEQAPhKRK65O60G2MY+S1AB6KlA=", -167681076)) : null;
         if (var24 == null && var23 != null) {
            var24 = var23.get(S.d("Wf0xzfHfqsO5CZ6VtQiiJBs1GUTNP0hxp94kBHskv96iFVnXIAOUCcLa", -107755657));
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
            Recovered_3l.put(
               var3,
               S.d("e03d0sxUg4pVmmlzaoU=", 1790641607),
               S.d("ibyxKjTDgVU=", -509155330),
               S.d("yrm4MG1/5OlA7KXwR5w=", -634189421),
               S.d("/BNobNdXuC4aSWRf6Tflpk0lMVIVpwADNxhPY/juRM+0fsA+Pv69RdqQU7mhCf15DvAk3h/6etznD3eyStDNFnl45BQFEz72867yfJZL9iE1USeAPJDi4kIZ600=", 1700571850)
                  + Recovered_3l.seconds(Math.abs((Long)var5.get(0) - (Long)var5.get(1)))
                  + S.d("ozOo2NYZSoD2aA==", -1721847262)
                  + Recovered_3l.seconds(Math.abs((Long)var5.get(1) - (Long)var5.get(2)))
                  + S.d("Ca32QpgEBQJAOaWqhd9toAVa2Sv55tmJK8tWRg==", 811343047)
                  + Recovered_3l.seconds(60000L)
                  + S.d("O1Y=", 1913742428)
            );
            Recovered_36.print(
               S.d("YsTltsxZoq1p+KJ00pE9i1hDWe9C5VpAjwQq8BhS/Ow88Iv3IzQ+/zt8GJnDC4m7TuxsZa8oicz5OE76deP6LTahhwPEgVsslxM=", 1381197874)
                  + var10
                  + S.d("dqsjQ3BpShVA8Gb7i3HNvH1Nwmby+WlL+9AFmXkD28gcxjhgXDq8gQ==", -1864136519)
            );
         } else if (var6 == 2 && var7 == 2 && var13) {
            Recovered_3l.put(
               var3,
               S.d("JGl3khmR00PicXIFqDk=", 1818788441),
               S.d("74/hipSTJJU=", 124848406),
               S.d("BiIZ5rRncmEORSL95s0=", 675661573),
               S.d("cGYbR1vRRZN0JAbNsvo99NvyKgs5tMmJd7ZPMVrB64yhr2GgE8E4T2/z3zzsQM3hH/gWLszUM5EoCQNuuLYxrtBBkXtyxw1CjE2atUc0A2ZhASEXCJ8=", -553554116)
                  + Recovered_3l.seconds(Math.abs((Long)var5.get(0) - (Long)var5.get(1)))
                  + S.d("V4pawa71wJvlNo64kDSlbp6Q5Zeaz5akHO0Rgg==", -1136406061)
                  + Recovered_3l.seconds(60000L)
                  + S.d("VlU=", -1708555599)
            );
            Recovered_36.print(
               S.d("ugvnU8bzBXwGkvXdhajwpt6XloHtGfeLZwWDOkQROIpKDbDYnTSmTP3UBOn/rMZHLqee/Zi33hwWbE+17gksKwx9uJcoLjvBxHc=", 1960661779)
                  + var10
                  + S.d("FRuBtF35+tjYo/rwiwbejf+lVF2+NSgm+8c/17tS0dLTRyvhZO8oCQ0irXFQoQ==", -1407498042)
            );
         }

         if (var23 != null && var4.size() == 0) {
            Object var26 = var23.get(S.d("z/nLZKznAf2hRWLPDjJDcaLo", -2144473881));
            Object var15 = var23.get(S.d("y9ONPLKAAQ0c3y4tshdQlnqt", 1840416771));
            if (var26 instanceof Number && var15 instanceof Number) {
               int var28 = ((Number)var26).intValue();
               double var17 = ((Number)var15).doubleValue();
               if (var28 < 40 && var17 < 6.0) {
                  Recovered_3l.put(
                     var3,
                     S.d("nwij4hU527TE0g==", -601217358),
                     S.d("N1h5gB14", 2052388962),
                     S.d("oKz5EYGDQxuymw==", 1048610838),
                     S.d("prxqE68ao3/a++vgObqPgECy7B74Ug==", 113519599)
                        + var28
                        + S.d("PswHuyfYTisHeuuhhHee36VTbR4/DGfOuDnc375SSjUy+g==", -1706573289)
                        + Recovered_3j.formatDoubleStr(var17)
                        + S.d("pHC/crQq1iBHtRLpGqu4awTk7/RyBM7MDa6MnZonaa5L4kvt/rhNGDtGShXOK3Q4AgdiTud8WXPhoAgiPyNu+A==", -878147631)
                  );
                  Recovered_36.print(
                     S.d("1yHEnbc91UjYhM6amm3IcHtxvgqA0Bm7oTbOE96xs9CdfCgHAyddNQwH9By6zSHwGy0NhidYW0M+HCaSpin78vDzb7yVzsTV", 271893533)
                        + var10
                        + S.d("YcjpN9NghTKcnZNll6ypN5L2oLCukbXL3A0OTwGjr/1cRawP6aGzcg==", 1996975044)
                  );
               }
            }
         }
      } catch (Exception var22) {
         Recovered_36.log(
            S.d("/bU4b0lh6PF1mqG/xzaLuwHJ35h1ZwlUR4GCctoj+tvaB7cE3CqBuXjxLlSBjO202u3mXSeMGOJ5OgXfSO7RlbFDzXczN/AA+m3sS+4KO6LnA7h5vBk=", 1504150503) + var22
         );
         var3.put(S.d("46kJVtsmN3VA8A==", -933202295), true);
      }

      return var3;
   }

   private static String cachedSession(long var0, long var2, String var4) {
      if (var0 == 0L) {
         return var4;
      } else {
         return var0 - var2 > -2000L && Recovered_36.time() - var0 < 43200000L ? var4 : S.d("QeRmI30H", -1247515986);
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
            return S.d("VuQtGgJUZnSbIOi8/JQYk3LtkMM=", -573128734);
         case 2:
            return S.d("z4/Jq2zsIWyJw4RyynDS+yO81VU=", -1775134963);
         case 3:
            return S.d("1HU8lsHqCxBMYW38ENpausdSmbs7hw==", 557413633);
         case 4:
            return S.d("o/EcdYKI+Q+9g7T2y8RTucfuWu0=", -942292381);
         case 5:
            return S.d("izSvJUC5vb0FyJfwPj5F8ltb", -2098949469);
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
