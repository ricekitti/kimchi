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
      "ndc2RtdF9qADHHAFp1O7vG/XLZZyxgUh4n/xxHZUL+scaExK+C9HMcqTPedbr4dCnYmDKwO/ukwml3I6wGuWljsdl/BlOx49hzvby2BUEBl5hJKC", 976759157
   );
   private static final String HISTORY_URL = S.d("lGpwvfKW6dykeDlg3LzS2LOGU+f33HM9uqs1c5cXXf2AaQDsP3JQ4J32ztJrq9AzPC1oBZ2XSvvEEjJUik3ZCJ/Cv9cA7g==", 964298257);
   private static volatile boolean reportedBadKey;

   private Recovered_45() {
   }

   public static void handleNick(String var0, String var1, String var2, String var3, int var4, Recovered_41 var5) {
      if (var0 != null && !var0.trim().isEmpty() && var3 != null && var3.matches(S.d("CJtkIFykxIuP4b4b2TE4R9DVasSUAjlEvucl6ySyWySw2I/v", -95552494))) {
         Recovered_2s.async(
            () -> {
               try {
                  String[] var6 = denick(var0.trim(), var3);
                  if (var6 != null) {
                     applyDenick(var1, var2, var3, var6, S.d("XTeNLiThGaQ2OJnWpSaueCYa", 287654453) + when(Long.parseLong(var6[2])), var4, var5);
                  }
               } catch (Exception var7) {
                  Recovered_2s.log(
                     S.d("aSB4NgU3B1kyUhUbatLtTPwiiEIS9yQFCASvTRRPVXbF5uZCJuN5yd6wpykgh5MoyCUDvrsH876kx4vMGDQ=", -1374637280)
                        + var3
                        + S.d("sSzrSA==", -1622503635)
                        + var7
                  );
               }
            }
         );
      }
   }

   public static void handleKnown(String var0, String var1, String var2, String[] var3, String var4, int var5, Recovered_41 var6) {
      Recovered_2s.async(
         () -> {
            try {
               applyDenick(var0, var1, var2, var3, var4, var5, var6);
            } catch (Exception var8) {
               Recovered_2s.log(
                  S.d("mAiBDOJPPbGEQJOk9PIuh7i5Q/p+//5pXXxrPwM+LE5G9CRMPE+wRikBk7yTrQ==", -829753623)
                     + var2
                     + S.d("QF+Mle8R", 481604637)
                     + var3[0]
                     + S.d("9wAbHQ==", 1429975349)
                     + var8
               );
            }
         }
      );
   }

   private static void applyDenick(String var0, String var1, String var2, String[] var3, String var4, int var5, Recovered_41 var6) {
      if (var6.isInOverlay(var1) && !var6.hasChangedEpoch(var5)) {
         Recovered_2s.print(
            S.d("Eaabu3K+uAh4xYK3mRZ/a2IwGrJG5BslylyQqJm/FM1yRWx7QPhDuMQxtTW6va/aF8OBwMnjsL4=", -1767348720)
               + var2
               + S.d("LXfoMoaQVaU9Xl31vI2CXA==", 1768409668)
               + var3[0]
               + S.d("Ci149FcRnPg=", 1169895671)
               + var4
               + S.d("rr0=", 2017094956)
         );
         var6.linkReal(var3[1], var1);
         Map var7 = Recovered_2w.fetchStats(var0, var3[1], var6);
         if (var7 == null
            || Boolean.TRUE.equals(var7.get(S.d("+THB3wx/nt30ERQy", 502543538)))
            || Boolean.TRUE.equals(var7.get(S.d("BK/wua0j/U5hXA==", 1277540395)))) {
            Recovered_2s.log(
               var4
                  + S.d("C5wvCw==", -974296311)
                  + var2
                  + S.d("I1QMDRfTA/4=", 214442971)
                  + var3[0]
                  + S.d("r4/0GYbVVeT7vtKx6QeAJhmnzr5mdnpgsQ2pVECEKen9xAM8hZYaDX9rjt1SkA==", 965493703)
            );
            var7 = new ConcurrentHashMap();

            for (Recovered_33 var9 : var6.getColumns()) {
               if (!var9.key.equals(S.d("EexWRdTzPO6AljXv", 1666683533))
                  && !var9.key.equals(S.d("GJy8AJtqkrA=", 1939424688))
                  && !var9.key.equals(S.d("zzGPnNcp+DfRKoywmpk6ojZxRi4=", 47380918))) {
                  var7.put(var9.key, S.d("UGvN8qkc", -836338528));
               }
            }
         }

         Object var10 = var7.get(S.d("D7/s8jwdXFzhWFdacAQKOaTy9E729jgrJJuaczpuYJ3aY5xfxiOvMwnw", -176486166));
         String var11 = var10 instanceof String && ((String)var10).length() >= 2 ? ((String)var10).substring(0, 2) : S.d("gxVFOA==", -1448336266);
         var7.put(S.d("KbXxidmVesu8tL0F", -1531937967), false);
         var7.put(S.d("wCJzT40EP2X7NqQKTGfCyQ==", -568090762), var11 + var3[0]);
         var7.put(S.d("Iid1lmcf7dDDXgYbX2jkQkBIUOUAkV8owTUeUqJqjEI=", 1317932732), S.d("rmFVeA==", -901605311) + var2);
         var7.put(S.d("oNjprpJSB7JvA/UBY8o1q3AbOliv2eFYDCY2xTGp3BZd2V6v5x6CLXQk", 575779778), S.d("siB0wQ==", -126123362) + var2);
         var7.put(
            S.d("8wL2zayvtxRVgcZnlji5cuaBrH8=", -1755415404),
            S.d("Hv2yXXOhig92B16zMKEkmC+Rc7e344olrS0Ty6g8CUpu3QRm9bTpx9BqJ0tiftn/ZBg1YeTxmNgy1A==", 998658978)
               + var3[1]
               + S.d("dSufTvVIkLup8dpJo/7dYBpTFg9ETRb7CEDl16wEUt/gZxoTn4YVcw==", -1162367904)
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
         S.d("oi9OsyTT6bV5MzQ5vEQNSTmaOEAuhrXF3oL/O9cQK6HHoC0fgkK43l5W+jG9d3xamU/Yk4owY69UwL6LnNvFxtQoKlI4LqRhsm/bm89lHQzobNxu", 1255248123)
            + var1
            + S.d("bW1tTzCKeefj4Q==", 483401602)
            + var0,
         5000
      );
      if (var2.code != 401 && var2.code != 403) {
         if (var2.code == 200 && var2.json != null) {
            reportedBadKey = false;
            JsonArray var3 = Recovered_2k.jsonArray(var2.json, S.d("vRcymDTxDWJd1dBYN3s=", -1430734205));
            if (var3 == null) {
               return null;
            }

            for (JsonElement var5 : var3) {
               if (var5.isJsonObject()) {
                  JsonObject var6 = var5.getAsJsonObject();
                  String var7 = Recovered_2k.jsonGet(var6, S.d("xvvgwjpX7Lk=", -1358411977), null);
                  String var8 = Recovered_2k.jsonGet(var6, S.d("r2SWPQB3OuI=", 410080036), null);
                  if (var7 != null
                     && var8 != null
                     && !S.d("PQEN3zJPZ1E=", 492879731).equals(var7)
                     && !S.d("+B8UKaN1qsM=", -447187972).equals(var8)
                     && var1.equalsIgnoreCase(Recovered_2k.jsonGet(var6, S.d("8WlUAK09OiU=", 931749082), var1))) {
                     Recovered_2s.log(S.d("UTCKxzZbSCdBBbsbe5ud5DbF", -1554220263) + var1 + S.d("hekJ/ao5wNo=", 526532370) + var7);
                     long var9 = var6.has(S.d("/1sCuDUkXSzym0sA184acXCX", -1615116699))
                           && var6.get(S.d("9rutxR64KWEmA4itl1oD9jle", 1918617289)).isJsonPrimitive()
                        ? var6.get(S.d("2RSHM72Fl7ka5HoD0LKcN8P1", 945040952)).getAsLong()
                        : 0L;
                     return new String[]{var7, var8.replace(S.d("vno=", 1489820551), ""), String.valueOf(var9)};
                  }
               }
            }

            return null;
         } else {
            Recovered_2s.log(
               S.d("tF7AiUhB9JRgIm9KMUqAo81dbZycu6XmoPe4Zw==", 397294515)
                  + var2.code
                  + S.d("ulgfUEmhDzE6+lSYJkbDvsNPqLGiKs8WlOk/TE9oCkVu8w==", 745134777)
                  + var1
            );
            return null;
         }
      } else {
         if (!reportedBadKey) {
            reportedBadKey = true;
            Recovered_2s.print(
               S.d(
                     "c+njCjX8rxUxzF84wGOu6RBtbuuW+wET1I5CZFFbM6tN7RhP6NPTyEdVXFlpsSa5SfSm1GdA/w87Bud08jwt70ysQS1jU+LMEKiBYtBrH0t3XDt5XWU+IwUlRv3qzYNyByMRyCXoT/XInkwRCQy5D+6xHd4=",
                     -1702457238
                  )
                  + var2.code
                  + S.d("DvLTGTsc/btnSiFNJV3XlYzIQGdn4A862KgbSyCDJH6Bj4JW9TP7SiaNKefVKW6vCWGHzsVgMn8=", -909531954)
            );
         }

         return null;
      }
   }

   public static void history(String var0, boolean var1, String var2) {
      if (var0 == null || var0.trim().isEmpty()) {
         Recovered_2s.print(
            S.d(
               "jXHJBBc9EfIskEEB9b24we99KX6BtVWqMx4uHQrmG5Dj7/KDoTXJwV6ldChnCgsKpu2/Vu/Je6/Q2mscdAQXKoDp4KTi1MQ4poXOed244Nj7TRqV0a8N5FmIRa2oFt0IlvoIKm3Z474M0sxOusJN/iCcM2EupKHzFqPHiVf2D51EtYbh4Y/qYvhLdmWqX+WL/MBsyJc4/qt1nezR+WSBYGO/k3vXfWKq7zPsFvuyODnmjIyglbDObWZe",
               740136284
            )
         );
      } else if (var2 != null && var2.matches(S.d("7nqPoXyVV9SNaCuIGoLdwYSSs0q8nRUTTHjA5MjHCF20w33B", -1037320468))) {
         Recovered_2s.async(
            () -> {
               try {
                  Recovered_5.HttpResult var3 = Recovered_5.get(
                     S.d("lBbdJe/73MRTHyA4C/mieFe1zq183MZa34Y3b8GW0BzN991bsKBv1ZzdfVWssK/KAAv3jhaSiH9VWe4c01qSM2bypoedgUo5u00=", -295612583)
                        + (var1 ? S.d("t16uQYtEw4xFbKmT", 1541008875) : S.d("RB+UUvy2RVO9lH96krP9iA==", -107147100))
                        + var2
                        + S.d("IdgjOg7Jn1dZIw==", 160100728)
                        + var0.trim(),
                     8000
                  );
                  if (var3.code == 401 || var3.code == 403) {
                     Recovered_2s.print(
                        S.d(
                              "VdOdmJbB5R9JTmWtbmtMKHAcyMrrQB0NZH4XFMkLiZQGnbGiYMSWOmmWThxTS09hC5T8gz/Lo260eb/6aDH1B1YeUDH7OXrN8dtt7JbeUNXtf0BOPjNyfupKuL/loVTkauY2rd8t9H8bZ1N+sjN/zW8x+ds=",
                              1783046965
                           )
                           + var3.code
                           + S.d("f2fOaw==", 792749455)
                     );
                     return;
                  }

                  if (var3.code == 429) {
                     Recovered_2s.print(
                        S.d(
                           "85GYGqN4xXEZbIIItZhb1OUkl9T6djWu1kuvwQInwsiMyIdOj0Y8pksGkdyCTfHXPO8jjevCNJFtrQAeJ3b86Yalz685rnFIdK9BbAnq7R2EPJbXp8UqgslLWppWBYVm+M/OowU34lL5EOVAM4kLTqa6DYEmuqXzgpIO0xg+lkEu/EiIcQaRD7+K9rpYnu024U1yityAW5mliC+mgdg=",
                           -811756140
                        )
                     );
                     return;
                  }

                  if (var3.code != 200 || var3.json == null) {
                     Recovered_2s.print(
                        S.d("7dYwYB/D5rwoZCRuoQC2hcPfYJlH2rzmMlWigqAXRiNFlyhzxZSNXZkCZfHwtIkeyF0SMcCxvad/vO6eHd+JGNn/VhtjiISB1MPl9j3hpUBjeSYp", -1697248675)
                           + var3.code
                           + S.d("cOG2ZOkW6avAs9P4oZHclaMLCNYRcnxf", -1406884828)
                           + var2
                           + S.d("AL0=", 60529638)
                     );
                     return;
                  }

                  JsonArray var4 = Recovered_2k.jsonArray(var3.json, S.d("CqynRn51nYuXSYfxxO4=", -1192925113));
                  int var5 = var3.json.has(S.d("KHx43ygCLgnvQw==", -1189275366)) && var3.json.get(S.d("+xPO9JfBhZLBwg==", 1041694050)).isJsonPrimitive()
                     ? var3.json.get(S.d("IV+Kx3b01UuhnQ==", -688220905)).getAsInt()
                     : (var4 == null ? 0 : var4.size());
                  if (var4 == null || var4.size() == 0) {
                     Recovered_2s.print(
                        S.d("d2uu8WV4QVDfQfMqWiXcAp5IiERtOuzEaybam0fos+NHo+lGwT1gW/BvXhBDNX+JnJ5hWw==", 1751981185)
                           + (
                              var1
                                 ? S.d(
                                    "l6HsjFU5eWGawPMrLlSxZjkLxRhkgAOOnb3djaczlluQD0+/tMrQ1/8UtV9sVzg7C4UuAlVv0iYqWD2tqV9+O1dmiFFvZW5vgsuBW+FysPSSspejXvY6axFIIstX/9dC",
                                    -1083848145
                                 )
                                 : S.d("DE2ONlKczriJai5c0LC6BLLAlAQDlxv+fo+6y8XPA3q/U7fmGYzzVSJxWPHjBC659oPtp2LYnB6fPvVLkDEhcTjfL4JKUduQLtmT0jq5", 524682086)
                           )
                           + var2
                           + S.d("DdVpSdQD", -1811053202)
                     );
                     return;
                  }

                  Recovered_2s.print(
                     S.d("Z7jsUAWwaUhAQulZ9tfx6FpgVzSlyefX5lN5ZmaTMcRvq8gvKulvfOJCUISOneqh9Axltw==", -792655296)
                        + (
                           var1
                              ? S.d("We+6wQRPmFI+9xUc6ovw20VUjbnP93mx8d5ZcfHpv512S4ITbGDYeP6UrnjZCsXjfjM6bQ==", 174854835) + var2
                              : S.d("XjVLap2ZU/G9KgsSeEo/l2hyYd5HxV47ZWIBuc3QFlfgmfTv", -512285846) + var2
                        )
                        + S.d("gfKgsE23nos=", -225024876)
                        + var5
                        + S.d("W7f8TkbqTXh4omERyS6vXbSkQ1t8D4q6XIyt+ymasNrLXq8BXPMV2Pp16oFcT2gwNSbaWw==", -1541360934)
                  );

                  for (JsonElement var7 : var4) {
                     if (var7.isJsonObject()) {
                        JsonObject var8 = var7.getAsJsonObject();
                        String var9 = Recovered_2k.jsonGet(var8, S.d("pZGxH9qim4c=", 806262956), null);
                        String var10 = Recovered_2k.jsonGet(var8, S.d("GJ5gxwwdJIE=", -1386133718), S.d("XI8=", -1636630528));
                        String var11 = Recovered_2k.jsonGet(var8, S.d("1hnxjQG5", -1689463710), null);
                        String var12 = Recovered_2k.jsonGet(var8, S.d("cjV2+MJ519g=", -492254048), null);
                        long var13 = var8.has(S.d("KVxYb+PZ96ffy2Gt1YgCixzZ", -277565205))
                              && var8.get(S.d("l8ZPz3ozU6RyK3FGy9KjzoKa", -1542373203)).isJsonPrimitive()
                           ? var8.get(S.d("lu7RHBn29r5D1qFqrxKsaHsj", 1939394384)).getAsLong()
                           : 0L;
                        String var15 = var9 != null && !S.d("rBhpk5H2JdQ=", -1426290581).equals(var9)
                           ? S.d("7A7vaw==", 1895143437) + var9
                           : S.d("4GugP6o/nickInfjOibLVJ5zdwrB99T6E6KzknRGgMCVIRZy69J0oBEQz6A=", -1468656706);
                        Recovered_2s.print(
                           S.d("pUFXUPU5RNrydARQNX+9J/QAuu2VXwn+yYJemqE7r4CqivIB1IgrfsAynb8wjKhzdONmqy2YuRbWD1YsiyQ=", -151371168)
                              + (var1 ? var15 : S.d("IiLhgw==", -887732397) + var10)
                              + S.d("jYMQ8NOWEsE=", 494693381)
                              + when(var13)
                              + (var11 != null && !S.d("Mmcfqe8ABww=", -452540355).equals(var11) ? S.d("yZSEQQ==", 387711162) + var11 : "")
                              + (var12 != null && !S.d("9QeaZKmwrnM=", -273396903).equals(var12) ? S.d("b1QXqg==", 1305828406) + modeName(var12) : "")
                              + S.d("eZc=", 751926137)
                        );
                     }
                  }

                  if (var5 > var4.size()) {
                     Recovered_2s.print(
                        S.d("S6eXwt8thVR52F2+wAL9S4Km0M6orbydpxr3pwqTVk34r0eLb7ZFXr5bhsGuKwFdRru10C5agx82ZNhzZNc3DdR6Sdf7WMiI", -853031342)
                           + (var5 - var4.size())
                           + S.d("/SRrbkPAv5bqK3wprvY=", -1251327023)
                     );
                  }
               } catch (Exception var16) {
                  Recovered_2s.log(
                     S.d("5+isdONx4aowC5b4B/xmi20KrQlJbk9jZmfY4mxcFaFkL6KzDazvuamDIJ/hklq35nd8OQ==", -1823731233) + var2 + S.d("g6MKBw==", 1227448017) + var16
                  );
                  Recovered_2s.print(
                     S.d(
                           "wSgpHAySzQwci9Uk9PzePU8n/UJb4UrNfTRfh1+i6N+OOBB5sy/4tDXmZ3lWEDTOblWzRvlvPM4xd4+gDQvnRNUMwZhu6jIrn46Z4gWzDZVkL0WRhE1gSj/M+d8SV73IZovD30lwHA+YWBLDPfQ=",
                           1296846481
                        )
                        + var2
                        + S.d("hX0=", 675301685)
                  );
               }
            }
         );
      } else {
         Recovered_2s.print(
            S.d(
                  "acVxryAyyig9H9iSizQ+0oEC7Jxhgbv94kj63A2ym52KSw1sjioeXa3xirEEGRTwPFfeqNssw5OhofpyR9sMShydq33vIMe2WxzZS+CRKG/WkIpM75BuUUvbODElo4POHetfkw==",
                  -35060545
               )
               + var2
         );
      }
   }

   public static String when(long var0) {
      if (var0 <= 0L) {
         return S.d("q6OiE51aR1KgM0mKtgEzAo6GRCMQ60oa", -1088882185);
      }

      String var2 = new SimpleDateFormat(S.d("KtcZUuQjIyOvXaQazng3p6MM1T4U78RNxGL/gnoxAIg=", -1833720217)).format(new Date(var0 * 1000L));
      long var3 = Math.max(0L, System.currentTimeMillis() / 1000L - var0);
      String var5;
      if (var3 < 3600L) {
         var5 = Math.max(1L, var3 / 60L) + S.d("70Pj3GTvTd+4oA==", 100377932);
      } else if (var3 < 86400L) {
         var5 = var3 / 3600L + S.d("DcbRKZyb4HBxnA==", 1394750063);
      } else if (var3 < 5184000L) {
         var5 = var3 / 86400L + S.d("wNxOD6B1sXndbA==", -869680229);
      } else {
         var5 = var3 / 2592000L + S.d("bmg4aQR9RnSPGhl7", 304271876);
      }

      return var2 + S.d("WSR1Kw==", -985277042) + var5;
   }

   private static String modeName(String var0) {
      switch (var0) {
         case S.d("w/HduAy8LT//ED+cX8qHhl+wJg35Kl75ZxJrfYjSiGSlkQ==", -1264750649):
            return S.d("CFrchrGJl2swEw==", 1770519278);
         case S.d("eXOw4bRM3UFH6JBu7ZVhpsKCeLa2pGesW/8pdITfcV4a2Q==", -866647833):
            return S.d("iHaeZxiZGYjUSOVARLY=", -288136958);
         case S.d("tV406wNMJzjwzBZG5mxzTvkntDCDRTjGAuifKN42nFJz0261", 1546924543):
            return S.d("eTr1fELIctHAlyEJvFQ=", 2118379339);
         case S.d("lK0tYYVQhZoHzCmXSayPJY+vXbSPRaivd3RAFPZPTyDOTQ==", 505446588):
            return S.d("AuwX72a1PIPAM38lAxM=", 204855561);
         case S.d("gyzKN4yePTCWnToecDeWzKGC/hbtMaNzFdHoHBNBMxA=", 203932277):
            return S.d("mSxHL1ul", 1639706372);
         default:
            return var0.replace(S.d("C/Ci4uejqjp08XfxPL80AA==", 1065426802), "").replace('_', ' ').toLowerCase(Locale.ROOT);
      }
   }
}
