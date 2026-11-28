package com.snowy.z;

import com.google.gson.JsonObject;
import com.snowy.auth.S;

public final class z {
   private z() {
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

      JsonObject var1 = Recovered_2i.jsonObject(var0, S.d("EFR/blsQv7wCPkEl", -125981634));
      if (var1 == null) {
         return null;
      }

      String var2 = Recovered_2i.jsonGet(var1, S.d("S4WNZFHdJSCYMmYy", 1004409913), null);
      if (var2 != null && !var2.isEmpty()) {
         return var2;
      }

      String var3 = Recovered_2i.jsonGet(var1, S.d("H/jT7kDqfHs=", 485590522), null);
      if (var3 != null) {
         if (S.d("cEzrZGvsfUmllQ==", -67491220).equals(var3)) {
            return S.d("CGM=", 263386503);
         }

         if (S.d("2R8fJB7eSlm8bckron2a7A==", -1884406402).equals(var3)) {
            return S.d("3ZMqIXMpfbwmv7bFTAg=", 1380061100);
         }

         if (!S.d("EkqCmtoZh3+aMHHE", -415191295).equals(var3)) {
            return var3;
         }
      }

      String var5 = Recovered_2i.jsonGet(var1, S.d("YO3Gg1ow0xx9pBenlNQ+1hkp7WRaa3FLfutSbQ==", -1427059133), "");
      String var4;
      if (!var5.isEmpty()) {
         var4 = var5;
      } else {
         var4 = Recovered_2i.jsonGet(var1, S.d("6TT8ZyrBw5fy3xFeiE4dcmmNDECuEQ==", 1758410557), null);
      }

      if (var4 == null || S.d("HoJzY47wv0A=", 1265262939).equals(var4)) {
         return null;
      }

      if (var4.startsWith(S.d("9WQlNAEf", -301557390))) {
         if (S.d("oNYorFQQztrYOwWi4mM90eJ8", 1386924921)
            .equals(Recovered_2i.jsonGet(var1, S.d("Uo0hwy/14jAvKGqky35PvE2xv+rPwpUV9mXd5e20IEItkPGN", -119381637), ""))) {
            return S.d("DIYE3/3piMDd3A==", -1043042630);
         } else {
            return var4.length() == 3 ? var4 : S.d("KLvfyWuT44s=", -529141519);
         }
      } else if (var4.startsWith(S.d("RI4363yW", -1823057436))) {
         return var4.length() == 3 ? var4 : S.d("d6hPxfEMwkc=", -1694354893);
      } else {
         return null;
      }
   }

   public static String getFormattedRank(JsonObject var0) {
      String var1 = Recovered_3w.color(S.d("XmH28w==", -1450143825));
      if (var0 == null) {
         return var1;
      }

      String var2 = getRank(var0);
      if (var2 == null) {
         return var1;
      }

      JsonObject var3 = Recovered_2i.jsonObject(var0, S.d("SJVnZis8EZgpTXv6", 374764036));
      String var4 = Recovered_2i.jsonGet(var3, S.d("nlOmPCN08SHSZdPYSK3isviKK5uk/vBGZfM=", 600440771), S.d("3WH8gg8P", 1189459102));
      String var5;
      switch (var4) {
         case S.d("oJA+6FxTW91n1w==", 1719257158):
            var5 = S.d("/u2H0Q==", -954437700);
            break;
         case S.d("UY4Fua1xhlpFNZYSFRzjMeYm", -1793758872):
            var5 = S.d("P3rPVQ==", 464333587);
            break;
         case S.d("5KFpQHcIbnI6O0nUTchYqHm4OP8=", -1485936659):
            var5 = S.d("+/ahTQ==", -1240461636);
            break;
         case S.d("mEZFPqsWwljxply1Q6TNLzwS", -567920459):
            var5 = S.d("0pLrlA==", -1569629869);
            break;
         case S.d("3MkGrFIwJy1auejFQ5B8sg==", -1807606808):
            var5 = S.d("vztA9A==", 155593431);
            break;
         case S.d("h+SbmQ2K6ijDC91bSbPrzXY99BUwGg==", 464902451):
            var5 = S.d("h6flDA==", 1256644173);
            break;
         case S.d("htuI3dmE8yc=", -99841497):
            var5 = S.d("R7dIcw==", 865354484);
            break;
         case S.d("nyWqmf66/ss=", -1330514189):
            var5 = S.d("rq2L/A==", -831094477);
            break;
         case S.d("JK1mOBZgcuT03PCCCkDc2I4j", 1528061899):
            var5 = S.d("Yzkkqw==", -754674693);
            break;
         case S.d("NZB6scFo2bQ=", 700140600):
            var5 = S.d("7wToxw==", -1253421549);
            break;
         case S.d("GYEslVOPxbR0rA==", -1276803911):
            var5 = S.d("8oojpA==", -180165382);
            break;
         case S.d("/tTNAUikyLU=", 350137439):
            var5 = S.d("PmVL0Q==", -1068514634);
            break;
         case S.d("vPHh7spV", 861683884):
            var5 = S.d("RbyNpw==", 1059163127);
            break;
         case S.d("cK8DiU80Tk1zG08veSGeou1d2fekwxL+", 1784937390):
            var5 = S.d("bprhdw==", 72924810);
            break;
         case S.d("/v4Ts0R0mkEW5Smr", -92931265):
            var5 = S.d("1n/vOQ==", -1289435385);
            break;
         case S.d("lLBaa4GCGvALqQ==", 356217545):
            var5 = S.d("XZ1vCA==", -119988601);
            break;
         default:
            var5 = S.d("cSc2XQ==", 1808860258);
      }

      switch (var2) {
         case S.d("6QPxqMbu", 570334258):
            return Recovered_3w.color(S.d("ZCDcCgRnyL9v1hgmU7M=", 1533779774));
         case S.d("PlzH2U+K60g=", 337864077):
            return Recovered_3w.color(S.d("rLWfcS4No4VFGlq/N50wqVRb68TN2S7/", -109440045));
         case S.d("rYsdpkzC", 1506639665):
            return Recovered_3w.color(S.d("ooCfvLkckrE4ELBYOL8=", 1133034530));
         case S.d("Ue0VKDzhvuk=", 1317731534):
            return Recovered_3w.color(S.d("NdtIgMmZ06mE9kIA", -2137676432) + var5 + S.d("riRBfCe5Ags=", 487862228));
         case S.d("tbIHBDk8lvJJ9g==", -909049085):
            return Recovered_3w.color(S.d("/T6lsPlfMbjqDBMB", -993346566) + var5 + S.d("zYEpvWQ2FHUfIg==", 375267176));
         case S.d("opaj3orIVJV936m77AQ=", -1714042485):
            return Recovered_3w.color(S.d("0awAmVB27US1EaxaDyRDYVZLWbyiMMZPhbg70e+E", -1548545375));
         case S.d("KuA=", 483036897):
            return Recovered_3w.color(S.d("Vn0SmC0KCcOlySGPBUmjcIZ4", -1568750642));
         default:
            return var2;
      }
   }

   public static String getPrestigeColor(int var0) {
      int var1 = var0 / 100 * 100;
      String var2 = "";
      if (var1 >= 1000) {
         var2 = String.format(S.d("USxlC2IZZ1E=", -1875979465), var0);
      }

      String var3;
      switch (var1) {
         case 0:
            var3 = S.d("n64G1Qgi", -1714913156) + var0 + S.d("qBmrFQ==", -1934538586);
            break;
         case 100:
            var3 = S.d("aqAGmSgK", 954332083) + var0 + S.d("XWjViw==", 682275797);
            break;
         case 200:
            var3 = S.d("4sp8BW5v", 1583691482) + var0 + S.d("gGh8Qw==", 1184738025);
            break;
         case 300:
            var3 = S.d("xDoeX2CA", 266403017) + var0 + S.d("mc6sHw==", 1498919177);
            break;
         case 400:
            var3 = S.d("kE89lShF", 1384686832) + var0 + S.d("nh802A==", -1020197624);
            break;
         case 500:
            var3 = S.d("zH2E3vid", -1458043447) + var0 + S.d("pgjh8Q==", -574156898);
            break;
         case 600:
            var3 = S.d("weAj/tpB", 1358261745) + var0 + S.d("ZTa51g==", -1331827168);
            break;
         case 700:
            var3 = S.d("M5Lqy9X3", -925140267) + var0 + S.d("3PnRuQ==", 755590355);
            break;
         case 800:
            var3 = S.d("5LzjNWXI", 1685107944) + var0 + S.d("6qBZJQ==", -288646067);
            break;
         case 900:
            var3 = S.d("7KkPtlyp", -1342393175) + var0 + S.d("cdMltw==", -57507965);
            break;
         case 1000:
            var3 = S.d("w5cZKcSQGbTAJw==", 1802680591)
               + var2.charAt(0)
               + S.d("/SBc6g==", -479466383)
               + var2.charAt(1)
               + S.d("cHbKPw==", -724213999)
               + var2.charAt(2)
               + S.d("pzppgA==", 1393573766)
               + var2.charAt(3)
               + S.d("rE+maw5HGMErccIm", 1800692577);
            break;
         case 1100:
            var3 = S.d("Y5PuOsPjV2Jyuw==", -1375493579) + var0 + S.d("KeDeYVwmtb4=", -268545382);
            break;
         case 1200:
            var3 = S.d("RRHjqjNOeINKig==", 63766359) + var0 + S.d("TEXP4zyqSPcmz9CN", 525310317);
            break;
         case 1300:
            var3 = S.d("JKP+kqe4sSyecw==", -1998052275) + var0 + S.d("OEBjeUFL5YGamyzB", -970074740);
            break;
         case 1400:
            var3 = S.d("Sodg5b4/rB/oHA==", -912493578) + var0 + S.d("tvRjuw1nPk77lkRw", 1588685164);
            break;
         case 1500:
            var3 = S.d("iRtqAWm+eGGwQg==", 1520843007) + var0 + S.d("mK9AsjKiSu6VfkqA", -1610319850);
            break;
         case 1600:
            var3 = S.d("bd7d42BHEYxQ3Q==", 1859921680) + var0 + S.d("KqYK5bxjRrPptTa7", 1677353877);
            break;
         case 1700:
            var3 = S.d("VU1OpKyl1chlmw==", 1081706213) + var0 + S.d("9Q2ImaKk4UWJP26S", 1229914059);
            break;
         case 1800:
            var3 = S.d("gjesIJYu+r+Pgw==", 1560211292) + var0 + S.d("ZUJQre/BNTmoyVnY", -308628304);
            break;
         case 1900:
            var3 = S.d("x9WMFsMtXC3sBQ==", 1454693872) + var0 + S.d("tWFlXE5kYkw7a6IR", -558426547);
            break;
         case 2000:
            var3 = S.d("RXN+x7x5jwxgrA==", 330107719)
               + var2.charAt(0)
               + S.d("No/+Rw==", -1782786583)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("WOk/BA==", 595037361)
               + var2.charAt(3)
               + S.d("ji542fqwdiY=", -1169969337);
            break;
         case 2100:
            var3 = S.d("+JY9uNTM", -872889902)
               + var2.charAt(0)
               + S.d("uXWCMw==", -1570052634)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("dLwjIA==", 990660051)
               + var2.charAt(3)
               + S.d("TA9fZeGB0lyNTBQgYtRijA==", -1079682656);
            break;
         case 2200:
            var3 = S.d("928AaIu2", 2042736059)
               + var2.charAt(0)
               + S.d("0oacqA==", 1334312731)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("cCQvNQ==", 806509035)
               + var2.charAt(3)
               + S.d("cg7pD0sQlIrtc8CuWWt6ha4pjgg=", -530976788);
            break;
         case 2300:
            var3 = S.d("wfIfpxI3", 1650398938)
               + var2.charAt(0)
               + S.d("Pg1+Tg==", 567811932)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("FpHUCg==", -598062732)
               + var2.charAt(3)
               + S.d("HlTFkMXwH6rtGcvBWMKMuGmjI0Y=", 1618369574);
            break;
         case 2400:
            var3 = S.d("jf9yiSxs", 776732110)
               + var2.charAt(0)
               + S.d("T4g3zg==", -219777869)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("h9Kq0g==", 107672340)
               + var2.charAt(3)
               + S.d("93gaHw8LcMkKhf1rS1KlYA==", -1768136036);
            break;
         case 2500:
            var3 = S.d("ZgW8XAgQ", 706067928)
               + var2.charAt(0)
               + S.d("jmsJiQ==", -230481037)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("OaiVug==", 1530192420)
               + var2.charAt(3)
               + S.d("p56W7iJF/DFlzi/jfRCZ+w==", 797812778);
            break;
         case 2600:
            var3 = S.d("CBd3nI9M", -210212602)
               + var2.charAt(0)
               + S.d("BNQZjw==", -24192627)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("aPxBdg==", 1741521263)
               + var2.charAt(3)
               + S.d("4qdomSrkAc7O+6Z2Ole4OQ==", 1999398826);
            break;
         case 2700:
            var3 = S.d("5xJ0Ufcj", 279069331)
               + var2.charAt(0)
               + S.d("pyZvSg==", 962315041)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("CfR1PA==", 2086942264)
               + var2.charAt(3)
               + S.d("lIHGgdNkevoa18Lw/9fBYw==", -1865577814);
            break;
         case 2800:
            var3 = S.d("g69rnKcD", -1958085747)
               + var2.charAt(0)
               + S.d("Gp462Q==", 693154904)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("Sqgi9w==", 876586881)
               + var2.charAt(3)
               + S.d("TkKIKjpqagXY+GDxZvb+DA==", -1765336736);
            break;
         case 2900:
            var3 = S.d("+TE2JeEL", 635016632)
               + var2.charAt(0)
               + S.d("Pb1ucA==", -948659088)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("iZoQCA==", 1454486922)
               + var2.charAt(3)
               + S.d("sj7ARsUKFhsrNT2qs5obzQ==", 945894874);
            break;
         case 3000:
            var3 = S.d("wxmpml1U", -928378702)
               + var2.charAt(0)
               + S.d("cd7QBw==", 1951766040)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("/fSX+Q==", 919922071)
               + var2.charAt(3)
               + S.d("3zgXtyE0wMTfnyEIhyKtTA==", -50391431);
            break;
         case 3100:
            var3 = S.d("g6Pn1t1+", 1718240599)
               + var2.charAt(0)
               + S.d("tAJ0QQ==", -1725945603)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("vGqTTQ==", -70367754)
               + var2.charAt(3)
               + S.d("3dY3SjeU95D7ghuSFtvUeQ==", -424103009);
            break;
         case 3200:
            var3 = S.d("U6NIMQ9YSi0fCQ==", -2087873690)
               + var2.charAt(0)
               + S.d("WKshzw==", 217092260)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("y5EsMQ==", -310702528)
               + var2.charAt(3)
               + S.d("PiEjG2ySlred2ERhieJseaNhwGA=", -856351577);
            break;
         case 3300:
            var3 = S.d("hAVnETYQ", 1531266404)
               + var2.charAt(0)
               + ""
               + var2.charAt(1)
               + S.d("j3YLGg==", -1326375814)
               + var2.charAt(2)
               + S.d("rd0Wtg==", 572620766)
               + var2.charAt(3)
               + S.d("Pvo6DKVWeIaImzDOgyr1TA==", -1407145963);
            break;
         case 3400:
            var3 = S.d("tLlXQZnJFDavpA==", 122801856)
               + var2.charAt(0)
               + S.d("ZqBxDA==", -478806744)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("KgI83Q==", -1657746737)
               + var2.charAt(3)
               + S.d("jhyHJc6dKQdfRPZKqfgRgA==", 26833678);
            break;
         case 3500:
            var3 = S.d("7avgCgz4", 891766839)
               + var2.charAt(0)
               + S.d("+WpucA==", -864546004)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("Y4PoeA==", -40633689)
               + var2.charAt(3)
               + S.d("wIq1Th0ZG2pl1ZUBv2jNnofob24=", 2107630602);
            break;
         case 3600:
            var3 = S.d("1Fhxn7k7", -1800221062)
               + var2.charAt(0)
               + ""
               + var2.charAt(1)
               + S.d("NylI8g==", 1372951205)
               + var2.charAt(2)
               + S.d("Yi0UrQ==", 1876439002)
               + var2.charAt(3)
               + S.d("KRDsUUQNISLQf7cNZwj0mw==", 935339207);
            break;
         case 3700:
            var3 = S.d("q9qc0WBk", -238770419)
               + var2.charAt(0)
               + S.d("Lke32Q==", 14192749)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("O0urig==", 1705421114)
               + var2.charAt(3)
               + S.d("mYjdndHqJGNA9PsBfSrf2Icy95w=", -1341864064);
            break;
         case 3800:
            var3 = S.d("Fge09TJn", -1694675087)
               + var2.charAt(0)
               + S.d("xbZTLw==", 166775916)
               + var2.charAt(1)
               + S.d("vVxqFQ==", 219636158)
               + var2.charAt(2)
               + var2.charAt(3)
               + S.d("A+Wo/G/sEFjON0//7k5mrcMJ5eg=", 1066535774);
            break;
         case 3900:
            var3 = S.d("8RZA8IBY", -2040931707)
               + var2.charAt(0)
               + S.d("dEqzIQ==", -1131459285)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("7cs88A==", 526993028)
               + var2.charAt(3)
               + S.d("XnigWmICMriE0on7LOsHTVYVL6g=", -515083217);
            break;
         case 4000:
            var3 = S.d("ESNS0Gxv", 1583235112)
               + var2.charAt(0)
               + S.d("9RUVjg==", -924344153)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("DLucpg==", 469322008)
               + var2.charAt(3)
               + S.d("iVOJXSREIUrOktx//aIA9A==", 371501397);
            break;
         case 4100:
            var3 = S.d("SxxUV3s7", 27427619)
               + var2.charAt(0)
               + S.d("AQqmFw==", 88331879)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("ol6IFw==", -1574841866)
               + var2.charAt(3)
               + S.d("YnHylmkN+KV7KZsQ2pWvTw==", -204615680);
            break;
         case 4200:
            var3 = S.d("QQmqpINixtnsdA==", -613297850)
               + var2.charAt(0)
               + S.d("TsfCBQ==", -103446832)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("yBsXJQ==", 1598052173)
               + var2.charAt(3)
               + S.d("+UI7wklXtIMH4xsGznvsFlXPeJ0=", 2000868511);
            break;
         case 4300:
            var3 = S.d("LxYFEkNtfDjQzg==", 360251856)
               + var2.charAt(0)
               + S.d("u+iRDA==", 163543992)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("hcLSaw==", -172549115)
               + var2.charAt(3)
               + S.d("//Bc9r90OA6+34MhAiqEqQ==", 30562195);
            break;
         case 4400:
            var3 = S.d("buiznLbl", -629926381)
               + var2.charAt(0)
               + S.d("eIjB/A==", -2017931720)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("dDBr3g==", -1432528125)
               + var2.charAt(3)
               + S.d("OpnhWXiYKTuWJxm9vYmNLNQ+iaE=", 1857040677);
            break;
         case 4500:
            var3 = S.d("kmAVNCKM", 2124456024)
               + var2.charAt(0)
               + S.d("M9AfLA==", 1231261126)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("LCmY7Q==", 1513120427)
               + var2.charAt(3)
               + S.d("Bs8iwwvlMj/4yoLMZCbh4w==", -1685667654);
            break;
         case 4600:
            var3 = S.d("ji7y83GAFjaL9w==", 1320498431)
               + var2.charAt(0)
               + S.d("PJqEzA==", -1686223742)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("H91bXA==", -1019452250)
               + var2.charAt(3)
               + S.d("CNSH2xEQU1goQhGlh6moLg==", 795966277);
            break;
         case 4700:
            var3 = S.d("wSKBYT1K", 1333545450)
               + var2.charAt(0)
               + S.d("XQXXWw==", -1548161841)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("32Yhag==", 1071381988)
               + var2.charAt(3)
               + S.d("FyU9dd8jvr/ZZrXD4JtbHa/CF+Y=", 879586556);
            break;
         case 4800:
            var3 = S.d("X/AvfdF8", 1362307100)
               + var2.charAt(0)
               + S.d("dOzB/A==", -395629531)
               + var2.charAt(1)
               + S.d("DI5vag==", 1515829988)
               + var2.charAt(2)
               + S.d("B0zjOQ==", -18636211)
               + var2.charAt(3)
               + S.d("obhIL7RXb5fXvMrw155/nZtPyaA=", 951309212);
            break;
         case 4900:
            var3 = S.d("/stjCVXr3v1OHQ==", -1678579932)
               + var2.charAt(0)
               + S.d("qkBb8Q==", -1209066445)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("jm8+Pg==", 1622977555)
               + var2.charAt(3)
               + S.d("yu4feqeF+LwTwMhH1XbD4w==", 1065029023);
            break;
         case 5000:
            var3 = S.d("ydW/bzys", 1985970925)
               + var2.charAt(0)
               + S.d("UVW/7g==", -1261379791)
               + var2.charAt(1)
               + S.d("7ALODA==", 816558853)
               + var2.charAt(2)
               + var2.charAt(3)
               + S.d("BBq24TaaMSSezWoL1aXptfi2NLY=", -1995844379);
            break;
         default:
            if (var1 > 5000) {
               var3 = S.d("zDpiVmts", -41982035)
                  + var2.charAt(0)
                  + S.d("Rk8ezQ==", -307196134)
                  + var2.charAt(1)
                  + S.d("A5diuw==", 1716702830)
                  + var2.charAt(2)
                  + var2.charAt(3)
                  + S.d("EPEwSImTEH/t+2FmUHT1Dp612EA=", -902559645);
            } else {
               var3 = S.d("KLjVtS3n", -1901422470) + var0 + S.d("rVcBEw==", 1054319172);
            }
      }

      return Recovered_3w.color(var3);
   }
}
