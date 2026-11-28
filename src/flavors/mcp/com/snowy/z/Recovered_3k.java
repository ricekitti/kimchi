package com.snowy.z;

import com.google.gson.JsonObject;
import com.snowy.auth.S;

public final class Recovered_3k {
   private Recovered_3k() {
   }

   public static double expToStars(int var0) {
      int var1 = var0 / 487000 * 100;
      int var2 = var0 % 487000;
      int[][] var3 = new int[][]{{7000, 4, 5000}, {3500, 3, 3500}, {1500, 2, 2000}, {500, 1, 1000}, {0, 0, 500}};

      for (int[] var7 : var3) {
         if (var2 >= var7[0]) {
            return var1 + var7[1] + (double)(var2 - var7[0]) / var7[2];
         }
      }

      return 0.0;
   }

   public static String getRank(JsonObject var0) {
      if (var0 == null) {
         return null;
      }

      JsonObject var1 = Recovered_3q.jsonObject(var0, S.d("4Z8tGbFn+ucsFU0c", -1158122084));
      if (var1 == null) {
         return null;
      }

      String var2 = Recovered_3q.jsonGet(var1, S.d("aiEVOPemEXVg/+AL", -1317982944), null);
      if (var2 != null && !var2.isEmpty()) {
         return var2;
      }

      String var3 = Recovered_3q.jsonGet(var1, S.d("BkXcVch5TjA=", 945775138), null);
      if (var3 != null) {
         if (S.d("rrEUIcki//yMQQ==", 1349942011).equals(var3)) {
            return S.d("JnM=", 644190795);
         }

         if (S.d("Bvn3HpvnYkTpft5rTAjLEQ==", 1568948633).equals(var3)) {
            return S.d("CMN/PvekL41Ms4/ek1I=", 1558873256);
         }

         if (!S.d("4e7BI9L8SrAiL630", -287552515).equals(var3)) {
            return var3;
         }
      }

      String var5 = Recovered_3q.jsonGet(var1, S.d("+MHL6uHpAh/XchQ5BsnTRjD6DuXT+1V09/tBOA==", 360022965), "");
      String var4;
      if (!var5.isEmpty()) {
         var4 = var5;
      } else {
         var4 = Recovered_3q.jsonGet(var1, S.d("vhPYk0wTiBcvX2BeSddecHXD2RuxEg==", -1401562058), null);
      }

      if (var4 == null || S.d("Kx+TwxzZhkw=", 1737436195).equals(var4)) {
         return null;
      }

      if (var4.startsWith(S.d("yF8vY4kn", 654189788))) {
         if (S.d("J002CY5SVTEmR93K+pPVpaiD", -633056854)
            .equals(Recovered_3q.jsonGet(var1, S.d("12nMZoYzeEbtXdKBiWO+NSXm6o8AMGp6yQRFgidMf/1oXto7", -865815928), ""))) {
            return S.d("UTM14pJWz6IY/Q==", -634245707);
         } else {
            return var4.length() == 3 ? var4 : S.d("H01jXTEp1is=", 1234019080);
         }
      } else if (var4.startsWith(S.d("P6mi6YuQ", -1130092441))) {
         return var4.length() == 3 ? var4 : S.d("WnCxXZW28os=", -1058135004);
      } else {
         return null;
      }
   }

   public static String getFormattedRank(JsonObject var0) {
      String var1 = Recovered_3j.color(S.d("bQmQmQ==", -1781427252));
      if (var0 == null) {
         return var1;
      }

      String var2 = getRank(var0);
      if (var2 == null) {
         return var1;
      }

      JsonObject var3 = Recovered_3q.jsonObject(var0, S.d("Zm6yfo28+0Z6WvNL", -378779092));
      String var4 = Recovered_3q.jsonGet(var3, S.d("+Vo64tHO0SyLoJeT/SRPcKwEXVqDUWm6WxQ=", -1198839253), S.d("usBklEuo", -1364496730));
      String var5;
      switch (var4) {
         case S.d("S/jTpW0/n90Hnw==", -415278117):
            var5 = S.d("GjFo4w==", 1821197972);
            break;
         case S.d("UsxHN7vSXc8+sYEi+x3+3Fz/", 126747095):
            var5 = S.d("x6yBIg==", -1049240133);
            break;
         case S.d("Ik9LzbNXjw4cTWBAM0SF15VDSf8=", -1248573942):
            var5 = S.d("/D7U/Q==", -1472544605);
            break;
         case S.d("MhvMrT55fCUy5U1nfu6n3Dt6", 562011640):
            var5 = S.d("XdL9gA==", -445586970);
            break;
         case S.d("5SmXtcNeJDGGosQ4/b/9Bg==", -220341427):
            var5 = S.d("E91zbQ==", 1993428063);
            break;
         case S.d("CXFIAER9MUYSkLEERIllgZv54K/Zzg==", -573355683):
            var5 = S.d("YpkXXA==", -1952186453);
            break;
         case S.d("LKqAQ0iJXiY=", 2125867008):
            var5 = S.d("u9+png==", 1679957456);
            break;
         case S.d("OTWguPWiUqY=", -1952596780):
            var5 = S.d("rlZavA==", 2076512887);
            break;
         case S.d("/b4rOPWfldFpsn3r/cjdhsnH", -1953955914):
            var5 = S.d("oo67Kw==", -1619985161);
            break;
         case S.d("fPLAO9YWQow=", 939017727):
            var5 = S.d("9cC1oA==", -1550141335);
            break;
         case S.d("xjDp64xK2LCydg==", -1477405112):
            var5 = S.d("hP29kg==", 1543749868);
            break;
         case S.d("J6cPg2RsV0Q=", -1281160825):
            var5 = S.d("fnD0TA==", 1136394737);
            break;
         case S.d("1W3zVET0", 1003937355):
            var5 = S.d("FcmYHA==", 1911993238);
            break;
         case S.d("+6XbA45B7RETFERGQKtnzxADbbpSvUKb", 1004801865):
            var5 = S.d("60iynQ==", -255365724);
            break;
         case S.d("Ep5wvA7cBeoH8Mq1", 987877358):
            var5 = S.d("PHkShA==", 1313526546);
            break;
         case S.d("SN2Mw6FlahWnIw==", -342281482):
            var5 = S.d("kPs+dw==", -1360874302);
            break;
         default:
            var5 = S.d("Azm4zA==", 1765327127);
      }

      switch (var2) {
         case S.d("sxSyM9O0", -1063336181):
            return Recovered_3j.color(S.d("66vQhPEeG1bdTRsy6kI=", 1493566813));
         case S.d("gNfPtfKikFg=", -44393011):
            return Recovered_3j.color(S.d("oT+Ta5H/hSyL5bL75i/gi+jsASSu/m7d", 664210631));
         case S.d("nZ4T9Ts1", -1507043129):
            return Recovered_3j.color(S.d("UTkqLuHSWBOnUJIFdAA=", 1877700417));
         case S.d("GMDfxH6rqhU=", -284206353):
            return Recovered_3j.color(S.d("q6BDfinVLqev2rJR", 189509195) + var5 + S.d("kX/USQ2W8a8=", -209916704));
         case S.d("fLh9plsPrsiJvQ==", -55401417):
            return Recovered_3j.color(S.d("VvDc5EioS4EjE3PI", 526614220) + var5 + S.d("jC2CpV3w0jmXyQ==", 1933466706));
         case S.d("l40WxdTd3ncqALY+5rQ=", 1476597046):
            return Recovered_3j.color(S.d("MwhEMcL/JwLeFfSCEeWi+b1P5ulln6DchNYK8eKU", 344398467));
         case S.d("rEw=", 437192650):
            return Recovered_3j.color(S.d("e0YQiWlVKHipGqepHJPHo9vr", 1795285737));
         default:
            return var2;
      }
   }

   public static String getPrestigeColor(int var0) {
      int var1 = var0 / 100 * 100;
      String var2 = "";
      if (var1 >= 1000) {
         var2 = String.format(S.d("7ZI2EpR3Pxg=", -107987097), var0);
      }

      String var3;
      switch (var1) {
         case 0:
            var3 = S.d("0qdxkW/r", -1349995242) + var0 + S.d("iZNQFA==", -894011483);
            break;
         case 100:
            var3 = S.d("Gi7ia9a4", -336596526) + var0 + S.d("txq09g==", -708472399);
            break;
         case 200:
            var3 = S.d("b8YaHE4R", -780881520) + var0 + S.d("f1xf9Q==", 834779494);
            break;
         case 300:
            var3 = S.d("5ZigkCnh", 1306508302) + var0 + S.d("fan6lw==", 774698970);
            break;
         case 400:
            var3 = S.d("63nx0G//", 1561918834) + var0 + S.d("9F9cTw==", -1746748481);
            break;
         case 500:
            var3 = S.d("MGgqHeWI", 845290144) + var0 + S.d("T7w8PA==", 1110631060);
            break;
         case 600:
            var3 = S.d("CjagVsN6", -1909178962) + var0 + S.d("ZjgCGw==", 91233009);
            break;
         case 700:
            var3 = S.d("F7QZluQC", 2015473360) + var0 + S.d("frgM6w==", -1364626767);
            break;
         case 800:
            var3 = S.d("tkYXggPh", 337828683) + var0 + S.d("GixVjg==", -332462135);
            break;
         case 900:
            var3 = S.d("wFBjAwR6", 203381532) + var0 + S.d("CMLynw==", -232574710);
            break;
         case 1000:
            var3 = S.d("im+Jy2Z3Gr8vcQ==", 736503676)
               + var2.charAt(0)
               + S.d("910W8w==", 1094163493)
               + var2.charAt(1)
               + S.d("gvzu1A==", 1971902317)
               + var2.charAt(2)
               + S.d("Uba3GA==", 2020008099)
               + var2.charAt(3)
               + S.d("2x+HZW5TH3CnXe+A", -2140066579);
            break;
         case 1100:
            var3 = S.d("n6qJgS1KHvXDMw==", -752127050) + var0 + S.d("PhJ6/xA6OTI=", 1692914826);
            break;
         case 1200:
            var3 = S.d("epIs8b6CpzX/ow==", 843829004) + var0 + S.d("P1xm9psfHPzE8InA", -1746877856);
            break;
         case 1300:
            var3 = S.d("gMAYffopEpbM7g==", -1539928826) + var0 + S.d("BcpoE26B5LYrNuOE", -1201970479);
            break;
         case 1400:
            var3 = S.d("BXq0rhZOcNZU5Q==", -1168095479) + var0 + S.d("E9ABbEYbHwTciACx", -527846792);
            break;
         case 1500:
            var3 = S.d("tcq2Q+YGHKIw6Q==", -1068583235) + var0 + S.d("rVbPFiNbaa5oBLkl", 1668583459);
            break;
         case 1600:
            var3 = S.d("+g90AFwFrNQviQ==", 2024933749) + var0 + S.d("lax8Hdj5hmKhuJj0", 874581205);
            break;
         case 1700:
            var3 = S.d("RUExeSotsGaXtA==", 1688603935) + var0 + S.d("VHFrq0LxgBbpqc5N", 1164603680);
            break;
         case 1800:
            var3 = S.d("dhgxldraHGjgww==", 724234338) + var0 + S.d("HYYKDIVCFm9FPuFR", -1091570592);
            break;
         case 1900:
            var3 = S.d("iuVDe22drFRk0A==", 159992792) + var0 + S.d("owiFH0VNBgxPZV+b", 1927874964);
            break;
         case 2000:
            var3 = S.d("5cj1l/qBeLmz6Q==", 443687045)
               + var2.charAt(0)
               + S.d("5uo08Q==", 373653223)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("v/4n3g==", -1272252421)
               + var2.charAt(3)
               + S.d("hJR12SZjuRQ=", -989738960);
            break;
         case 2100:
            var3 = S.d("cpgeX0Qj", 660892881)
               + var2.charAt(0)
               + S.d("EjZ4XQ==", 829323755)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("V/p2jg==", -563567032)
               + var2.charAt(3)
               + S.d("+wsgVaOAjCSrN2MBXKpRKw==", -2080667268);
            break;
         case 2200:
            var3 = S.d("6gPMnbae", -1187196831)
               + var2.charAt(0)
               + S.d("7HjyPQ==", 1151609017)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("ljhl8A==", -1079516755)
               + var2.charAt(3)
               + S.d("VfNWmKYWu/2+EygC/a6IV2+wCRQ=", -567585268);
            break;
         case 2300:
            var3 = S.d("TAC7trgx", -2102386022)
               + var2.charAt(0)
               + S.d("s0k1iw==", -622833737)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("5jrtpw==", 398226959)
               + var2.charAt(3)
               + S.d("b+9C9WjVIY7sQU0OIpAdB4ltyuI=", 400445425);
            break;
         case 2400:
            var3 = S.d("RoF/krV/", -1832031856)
               + var2.charAt(0)
               + S.d("zj81lA==", 999694591)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("N8EDbQ==", 329392969)
               + var2.charAt(3)
               + S.d("Bc68DSsaNktmb7+68g1EKg==", 1156612978);
            break;
         case 2500:
            var3 = S.d("rd1HId6d", 1470525096)
               + var2.charAt(0)
               + S.d("wOGn+w==", 1093983793)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("eZcTLQ==", 133168244)
               + var2.charAt(3)
               + S.d("/htemzuW1mHunDN6uujWvQ==", 506695420);
            break;
         case 2600:
            var3 = S.d("Iup+kGkK", 584743295)
               + var2.charAt(0)
               + S.d("tkwgiA==", 1850884996)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("4T1vWA==", -1634994327)
               + var2.charAt(3)
               + S.d("D4kNQSJ+3Z44n8mB/nST5w==", -1887218090);
            break;
         case 2700:
            var3 = S.d("rUBab3rM", -1923656438)
               + var2.charAt(0)
               + S.d("8JJE2A==", -962064354)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("/08VdA==", -2004258685)
               + var2.charAt(3)
               + S.d("tdRjF6ER7sNsd9L2WFi6Cw==", -829016808);
            break;
         case 2800:
            var3 = S.d("m9VnkD1W", 1447232254)
               + var2.charAt(0)
               + S.d("c2XH3A==", -940490842)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("c/s3Nw==", -1568299351)
               + var2.charAt(3)
               + S.d("A5jR7kSkxuxoMmURGQL3Rw==", -1183226787);
            break;
         case 2900:
            var3 = S.d("9JSU5oWE", 994230642)
               + var2.charAt(0)
               + S.d("inb6QQ==", -1167537898)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("aKSpFQ==", -578718838)
               + var2.charAt(3)
               + S.d("7tef0IyLHWRkJlaRDjIMPg==", 1837205431);
            break;
         case 3000:
            var3 = S.d("NICPBrP9", -461748543)
               + var2.charAt(0)
               + S.d("Hc9fBg==", 1786050261)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("LVHUmA==", -932723670)
               + var2.charAt(3)
               + S.d("tPzzD5MbVSJbJwtANCJIOg==", 931304803);
            break;
         case 3100:
            var3 = S.d("gn2IRqXV", -1897375819)
               + var2.charAt(0)
               + S.d("1UjKqA==", -2111329276)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("gmGfGQ==", -1419471458)
               + var2.charAt(3)
               + S.d("1B38SUHeiTwleY3IrfGGFw==", 1537314237);
            break;
         case 3200:
            var3 = S.d("RfU3AxgrYHZpKw==", 1114905569)
               + var2.charAt(0)
               + S.d("I7kT1A==", 183315223)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("F6ZH3g==", 774404627)
               + var2.charAt(3)
               + S.d("XccKndm/ErKejcy9xbuG2xDN+VQ=", -1589266955);
            break;
         case 3300:
            var3 = S.d("fmgpS7ue", 1481692237)
               + var2.charAt(0)
               + ""
               + var2.charAt(1)
               + S.d("x4rAyQ==", -750243416)
               + var2.charAt(2)
               + S.d("XQ6wVg==", 695265812)
               + var2.charAt(3)
               + S.d("P0TkIQI7Ggz4h4qewyjBEQ==", -438941181);
            break;
         case 3400:
            var3 = S.d("e2lFyfjEhp07og==", 143906904)
               + var2.charAt(0)
               + S.d("2OLLvA==", 1393786247)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("rcsbKA==", -1158814197)
               + var2.charAt(3)
               + S.d("4UQNu8larypFNEI+XS9Vsg==", 1112332760);
            break;
         case 3500:
            var3 = S.d("c3+0deXP", -315425574)
               + var2.charAt(0)
               + S.d("XY/ciQ==", 1336807189)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("cm5WKw==", -316560376)
               + var2.charAt(3)
               + S.d("hNm5ThMR+PbMeNiI9Xkv1hfos9I=", 192136661);
            break;
         case 3600:
            var3 = S.d("zACWHIxZ", -1822439032)
               + var2.charAt(0)
               + ""
               + var2.charAt(1)
               + S.d("nG+rlQ==", -1577534255)
               + var2.charAt(2)
               + S.d("7TEG1Q==", 996115905)
               + var2.charAt(3)
               + S.d("UATdKzSYNM0yIyGRMRv6Pg==", 1445695104);
            break;
         case 3700:
            var3 = S.d("ib/upJLP", -1533665124)
               + var2.charAt(0)
               + S.d("hcAiag==", -1621038029)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("mp3BfQ==", 685437657)
               + var2.charAt(3)
               + S.d("Tp5OGf4Z1mZ+iiY8l9ApaG75X48=", -678892683);
            break;
         case 3800:
            var3 = S.d("AM6BPFBx", 486227125)
               + var2.charAt(0)
               + S.d("qrsbLA==", 1587381176)
               + var2.charAt(1)
               + S.d("qnr5qQ==", -922176668)
               + var2.charAt(2)
               + var2.charAt(3)
               + S.d("IqldWrIUcFtETKZ/G/lgwuCjdcA=", 1330175386);
            break;
         case 3900:
            var3 = S.d("52LjIMyS", -954980101)
               + var2.charAt(0)
               + S.d("sJnjWQ==", 1300261438)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("IUhv1w==", -72911189)
               + var2.charAt(3)
               + S.d("Muctjluv1yVwT4SP/zj0Oza1mX0=", -113823594);
            break;
         case 4000:
            var3 = S.d("4tJXl/Vd", -1951852666)
               + var2.charAt(0)
               + S.d("hO3MKA==", -795859055)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("MX3L2w==", -941739476)
               + var2.charAt(3)
               + S.d("9gPWil+cvMGQ9sDKElU24Q==", 1257709442);
            break;
         case 4100:
            var3 = S.d("wc0U5+iE", 1914518016)
               + var2.charAt(0)
               + S.d("pgdfFA==", 1145207365)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("3MW6qw==", 2084201699)
               + var2.charAt(3)
               + S.d("hLRrjnnYflO2TME+kKrfeQ==", -26930975);
            break;
         case 4200:
            var3 = S.d("USP+VJGKwX3Thg==", -1210515320)
               + var2.charAt(0)
               + S.d("1qrKIQ==", 468317893)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("ZX3Vfg==", 1429785295)
               + var2.charAt(3)
               + S.d("Sw/myfkqVeeZ5ciY+bC2TtgtfJs=", -1060921907);
            break;
         case 4300:
            var3 = S.d("tic8SPetNiQCCg==", -1763777831)
               + var2.charAt(0)
               + S.d("MC269A==", -1057619028)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("v+jHqA==", 2108114095)
               + var2.charAt(3)
               + S.d("O9tLhW9l2P24MNeuyRJOrA==", -212510605);
            break;
         case 4400:
            var3 = S.d("k0si64yT", -92203093)
               + var2.charAt(0)
               + S.d("ieXR+w==", -1891252397)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("lI737g==", 1540814860)
               + var2.charAt(3)
               + S.d("4N1CT2cwjhIc0V1rSb8wGxfjQio=", -1909979711);
            break;
         case 4500:
            var3 = S.d("+Iv8tr9I", -273621415)
               + var2.charAt(0)
               + S.d("49EtQg==", -29107542)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("Y2SSpQ==", -1467880580)
               + var2.charAt(3)
               + S.d("pc+kuwjnHg8gJkz8riAYvA==", 820854365);
            break;
         case 4600:
            var3 = S.d("beg1h7wJ1U0zlA==", 1791377091)
               + var2.charAt(0)
               + S.d("2rL4rQ==", -343288501)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("i04toQ==", -1598577884)
               + var2.charAt(3)
               + S.d("iXZy7bLGdhRdDy2U+fBnDw==", -1157125416);
            break;
         case 4700:
            var3 = S.d("wSFvtb3P", -2127993995)
               + var2.charAt(0)
               + S.d("pNf8Hg==", -1607989556)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("7h7XZA==", 1733853566)
               + var2.charAt(3)
               + S.d("WaA+wCu3SLAijonkuvFTct3sRhI=", -760000733);
            break;
         case 4800:
            var3 = S.d("4e1rjuY3", 1345647112)
               + var2.charAt(0)
               + S.d("D1PQHg==", -1365315244)
               + var2.charAt(1)
               + S.d("MeRL5w==", 81784923)
               + var2.charAt(2)
               + S.d("Psx6Qw==", -1230857919)
               + var2.charAt(3)
               + S.d("WLY5o/Xwq10M2xRpa5wfUZ9uI0c=", -29686328);
            break;
         case 4900:
            var3 = S.d("gFzMbcVi+qiNSQ==", 576543088)
               + var2.charAt(0)
               + S.d("83xttw==", 1371117099)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("oLfZTA==", -1529796802)
               + var2.charAt(3)
               + S.d("1TWXx3BVzNOjdCma7Y68DA==", -183717738);
            break;
         case 5000:
            var3 = S.d("OJ0NVoBo", -1284571353)
               + var2.charAt(0)
               + S.d("zrBsXQ==", -396485764)
               + var2.charAt(1)
               + S.d("zjcapQ==", 1474852959)
               + var2.charAt(2)
               + var2.charAt(3)
               + S.d("N0XFLpI4vA7Qov9TG85AA2WhMa8=", 821962256);
            break;
         default:
            if (var1 > 5000) {
               var3 = S.d("VZ1J5dzQ", 657806411)
                  + var2.charAt(0)
                  + S.d("I7/P0A==", 892880064)
                  + var2.charAt(1)
                  + S.d("xiBlsg==", 1503788442)
                  + var2.charAt(2)
                  + var2.charAt(3)
                  + S.d("hii7D8mFvHV9pwi2pd2OH+qEhB4=", 845149422);
            } else {
               var3 = S.d("Z6pgxdaV", -1429945327) + var0 + S.d("Jgpnmw==", 320562258);
            }
      }

      return Recovered_3j.color(var3);
   }
}
