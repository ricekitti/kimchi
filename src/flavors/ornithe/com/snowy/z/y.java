package com.snowy.z;

import com.google.gson.JsonObject;
import com.snowy.auth.S;

public final class y {
   private y() {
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

      JsonObject var1 = Recovered_2k.jsonObject(var0, S.d("rvm7moOD4gWy5uMy", 1525018274));
      if (var1 == null) {
         return null;
      }

      String var2 = Recovered_2k.jsonGet(var1, S.d("P98HbFeG+Fg/E6Av", 278868485), null);
      if (var2 != null && !var2.isEmpty()) {
         return var2;
      }

      String var3 = Recovered_2k.jsonGet(var1, S.d("8/+6SHpwi+8=", 480011435), null);
      if (var3 != null) {
         if (S.d("1OyBnqyquMeS8g==", 1561414070).equals(var3)) {
            return S.d("Wqw=", -475878539);
         }

         if (S.d("2qSvD3Hi9wNn3+zKkdyv4g==", -235454667).equals(var3)) {
            return S.d("vk2HbVFo15qThU9bOnw=", -315095583);
         }

         if (!S.d("opy09NuuFpRv6Cmm", 752612606).equals(var3)) {
            return var3;
         }
      }

      String var5 = Recovered_2k.jsonGet(var1, S.d("9Ad8GyuFCUnffns2PtyIqz+jE63dSVq6blKU3w==", -201610339), "");
      String var4;
      if (!var5.isEmpty()) {
         var4 = var5;
      } else {
         var4 = Recovered_2k.jsonGet(var1, S.d("3P570q+mV26aCRemw7Tpui2OtiBoHw==", 1475896317), null);
      }

      if (var4 == null || S.d("EYfO7pRe8Kc=", -1135499480).equals(var4)) {
         return null;
      }

      if (var4.startsWith(S.d("yRv1AHP6", 2087222920))) {
         if (S.d("uSziKlwDdrJr3WbybNs/ZFQY", 969552693)
            .equals(Recovered_2k.jsonGet(var1, S.d("vZya0fLnWG8UF3zuZKVrVtDiV1ZylVeX1qReLqJqfv7xgQ/f", 753287752), ""))) {
            return S.d("/9DAbu8nDFtUDA==", -454505077);
         } else {
            return var4.length() == 3 ? var4 : S.d("peIXcGJKTvE=", 390264838);
         }
      } else if (var4.startsWith(S.d("KeZ2aQoV", 1772340689))) {
         return var4.length() == 3 ? var4 : S.d("c0CDQPdrmL4=", 1686932404);
      } else {
         return null;
      }
   }

   public static String getFormattedRank(JsonObject var0) {
      String var1 = Recovered_3w.color(S.d("r58Twg==", 969259240));
      if (var0 == null) {
         return var1;
      }

      String var2 = getRank(var0);
      if (var2 == null) {
         return var1;
      }

      JsonObject var3 = Recovered_2k.jsonObject(var0, S.d("0dkL/2kUMJFL1JNf", -291838929));
      String var4 = Recovered_2k.jsonGet(var3, S.d("J0vMPvokm3978tcxsHvytg5R+tzEskCK4xY=", 345423297), S.d("VxWnW6WR", -668827257));
      String var5;
      switch (var4) {
         case S.d("15xBHgy/fBL/rQ==", -1757669677):
            var5 = S.d("1tWGvA==", 1597597280);
            break;
         case S.d("VqRh5rTguJTYHYQNex13nccV", -1206765101):
            var5 = S.d("oKeapA==", -665113531);
            break;
         case S.d("1P9rJKfnkCYr4X5vy8NyvPHwNyc=", 1904382871):
            var5 = S.d("5BkpyQ==", 1617149390);
            break;
         case S.d("jzM7CA/akySRB3Js/fwUYU87", -1227751457):
            var5 = S.d("bM9G8g==", -721653412);
            break;
         case S.d("3rEgvk4pyCoDYFyoYQ+2oQ==", -1934917702):
            var5 = S.d("rPypqg==", -2134216067);
            break;
         case S.d("ObOyW3YChcJ0YXOsXMQop783Wl5iZw==", 521208879):
            var5 = S.d("2JJnAw==", -270224404);
            break;
         case S.d("UqVGW65NI80=", 623811045):
            var5 = S.d("2SIhwQ==", -696897036);
            break;
         case S.d("uSXlIYeahBk=", 885491757):
            var5 = S.d("SIhy9A==", -1436979736);
            break;
         case S.d("BoyVzqPBmJHF4wtKBj9PXlCD", -1968692664):
            var5 = S.d("MbSTAw==", -1295652878);
            break;
         case S.d("T3nPPVGo2wA=", -1371392894):
            var5 = S.d("g52mEQ==", 903142881);
            break;
         case S.d("/JPglTU51wTReg==", 1563046218):
            var5 = S.d("kWXmBw==", 1538500359);
            break;
         case S.d("wAe1v1JZ35I=", -686555421):
            var5 = S.d("5SsmlA==", -459047784);
            break;
         case S.d("0Nmb6+X0", -59227890):
            var5 = S.d("gKcgjw==", -1398138305);
            break;
         case S.d("0tk0+Y5qk6pCx9qgOGs0wAbMiOZHNsxZ", 1947433183):
            var5 = S.d("aXK8DQ==", 668800213);
            break;
         case S.d("wcAOBXAk+4IEf3X9", -1733445456):
            var5 = S.d("ksMy7A==", -1319315255);
            break;
         case S.d("B0rsMD/+dtGDjg==", -1979707284):
            var5 = S.d("XKqYuQ==", -685127622);
            break;
         default:
            var5 = S.d("Vx3beA==", -1174199622);
      }

      switch (var2) {
         case S.d("XeXQsw6+", 441285936):
            return Recovered_3w.color(S.d("I1corI4tP1LM/YBGP2c=", -1304395304));
         case S.d("p0oC4L/h1nQ=", -1318386083):
            return Recovered_3w.color(S.d("5eS+Ie/ABFEaSXsXgTaW63GjM8CCP8yv", 942801825));
         case S.d("6b07oEDq", -166796006):
            return Recovered_3w.color(S.d("OFySov4yLmlo6yMa06o=", 1675103550));
         case S.d("l57iZxYT5N4=", 1883553715):
            return Recovered_3w.color(S.d("ixYd+YiYQi4z7cbT", 390807831) + var5 + S.d("PQM26hZmzbI=", 252111835));
         case S.d("v3ty3EDG1l0FKg==", 1367560044):
            return Recovered_3w.color(S.d("ZdcNw1ewQMTD2G4z", 1792746075) + var5 + S.d("paW6KUakBB5hpA==", -1242198314));
         case S.d("DoA8bmnSNVtSq6wXX8c=", 1696849930):
            return Recovered_3w.color(S.d("Itmb5+KbyvOz7cnROCJrMpOcbvbeo+yawsxZuCOi", 1609385095));
         case S.d("0G4=", -2087508625):
            return Recovered_3w.color(S.d("3yKSpl5gALgHjTlupCiiPyBH", 1170761809));
         default:
            return var2;
      }
   }

   public static String getPrestigeColor(int var0) {
      int var1 = var0 / 100 * 100;
      String var2 = "";
      if (var1 >= 1000) {
         var2 = String.format(S.d("xciSUEWGUlE=", 1639042739), var0);
      }

      String var3;
      switch (var1) {
         case 0:
            var3 = S.d("1ZcybgM/", 996639132) + var0 + S.d("wcZOoA==", -1937179908);
            break;
         case 100:
            var3 = S.d("swgogUZh", -1036699171) + var0 + S.d("RjJNyw==", 811883933);
            break;
         case 200:
            var3 = S.d("+l1upxvh", -875494128) + var0 + S.d("K60G2w==", -1516222474);
            break;
         case 300:
            var3 = S.d("xjE1dLAG", 2066336141) + var0 + S.d("/uHIbQ==", 538414717);
            break;
         case 400:
            var3 = S.d("jTJT5OWW", -70694293) + var0 + S.d("JJYWFg==", -857267226);
            break;
         case 500:
            var3 = S.d("iy2vUiU0", -1570310269) + var0 + S.d("/HppqA==", -1467729664);
            break;
         case 600:
            var3 = S.d("vDp1nFwD", -266661920) + var0 + S.d("SxL9bA==", -759549915);
            break;
         case 700:
            var3 = S.d("5Tms+eI9", -840150569) + var0 + S.d("+QyoLg==", 1793164329);
            break;
         case 800:
            var3 = S.d("SBfmite0", -1083569116) + var0 + S.d("WieyGA==", -36301272);
            break;
         case 900:
            var3 = S.d("8qkXCrul", -1669048900) + var0 + S.d("8NqfNw==", -1991050582);
            break;
         case 1000:
            var3 = S.d("OFe06M5HjFnFEg==", 667225649)
               + var2.charAt(0)
               + S.d("b3Hvzw==", -473356814)
               + var2.charAt(1)
               + S.d("BWnBWw==", -1653530911)
               + var2.charAt(2)
               + S.d("0lJBOw==", -650964875)
               + var2.charAt(3)
               + S.d("mrzZZBwgxhZc+/Hf", 1758713157);
            break;
         case 1100:
            var3 = S.d("3t2GJcsMB6BVcA==", 440133577) + var0 + S.d("sX/qo4WSXV4=", 1764370713);
            break;
         case 1200:
            var3 = S.d("x7A0VZNAcx0F4A==", -1559761519) + var0 + S.d("ZM/cdLznNvXkqJHI", -1061427920);
            break;
         case 1300:
            var3 = S.d("5/dtAfox5pyJgQ==", -1580952276) + var0 + S.d("ZgIGBQYE5eyZ/iSP", 889325629);
            break;
         case 1400:
            var3 = S.d("NB58bOkTChPMGQ==", -1585868239) + var0 + S.d("CG6b8ZtorwEXZeMT", -1178084657);
            break;
         case 1500:
            var3 = S.d("jebbuKdcdLhWLw==", -1379619581) + var0 + S.d("rKOrkADcQx5TbEFO", -1214956976);
            break;
         case 1600:
            var3 = S.d("mXZvAFjSgt8yfQ==", -964843519) + var0 + S.d("Av/jRHonpk4u2kia", 1301349587);
            break;
         case 1700:
            var3 = S.d("hFhrJkP7T00o7g==", -921757928) + var0 + S.d("t9SG8btNGKKK9iwd", 1313961956);
            break;
         case 1800:
            var3 = S.d("Kh+CbRnX4lY86g==", -1671523133) + var0 + S.d("lWrArOJKr7FlgMbj", 136529095);
            break;
         case 1900:
            var3 = S.d("xyPe+GP17+sEsw==", -267875643) + var0 + S.d("JwVIFjT6HGqROmQz", -8968515);
            break;
         case 2000:
            var3 = S.d("Muvqwqxk3F/XvQ==", 1418240538)
               + var2.charAt(0)
               + S.d("V4Uqxg==", 915373136)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("2A3CEA==", -1512362769)
               + var2.charAt(3)
               + S.d("GUCT1Ptb+F0=", 367841971);
            break;
         case 2100:
            var3 = S.d("oECiT+1f", 1231113894)
               + var2.charAt(0)
               + S.d("BQYX/A==", -1193211211)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("FUgACw==", 376543538)
               + var2.charAt(3)
               + S.d("hXciEGUfOOfwdANW0fatYg==", -1219047204);
            break;
         case 2200:
            var3 = S.d("kRoxvJYF", -1072030640)
               + var2.charAt(0)
               + S.d("NAZ1bg==", -72409439)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("vBgxeA==", 1098697309)
               + var2.charAt(3)
               + S.d("begh9DNdEVcCELkwzdLoeHay4VE=", 1734570218);
            break;
         case 2300:
            var3 = S.d("LmZobjrQ", -2068746266)
               + var2.charAt(0)
               + S.d("+39png==", -1580539864)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("HEZWWQ==", -418671072)
               + var2.charAt(3)
               + S.d("kgQDf3bpLxvM0X9XFPgAP+LKA3M=", -10592048);
            break;
         case 2400:
            var3 = S.d("qbWD1Mo1", -764848663)
               + var2.charAt(0)
               + S.d("zBJ1mw==", 2132260615)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("qCv5lg==", 1668395012)
               + var2.charAt(3)
               + S.d("zXr/pQb+Wwh/HgiLryzN6w==", 757343915);
            break;
         case 2500:
            var3 = S.d("N6pxpyml", 925188261)
               + var2.charAt(0)
               + S.d("L7HGAg==", 850080047)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("1UM6rg==", -240687206)
               + var2.charAt(3)
               + S.d("D1pqFdAfTKy3xfU3s+5Bxw==", 716756192);
            break;
         case 2600:
            var3 = S.d("A3IRLjHb", 1839010690)
               + var2.charAt(0)
               + S.d("/4k2Mw==", 874925444)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("cnXiog==", 2016056823)
               + var2.charAt(3)
               + S.d("teYPeBcRagDhyt9FHu/iOA==", -1907139455);
            break;
         case 2700:
            var3 = S.d("9FGuhBOq", -899346534)
               + var2.charAt(0)
               + S.d("I3wmJg==", -820891935)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("PMlj3g==", 1476161119)
               + var2.charAt(3)
               + S.d("qgA/maYnaP0RVYt2Xe2moA==", -203349516);
            break;
         case 2800:
            var3 = S.d("4/0r+r/y", -542149237)
               + var2.charAt(0)
               + S.d("jS8Q7g==", -618235041)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("9Hdreg==", -421583297)
               + var2.charAt(3)
               + S.d("gR/pzHd97jOJi5LJfMD/yA==", -618940458);
            break;
         case 2900:
            var3 = S.d("SYFluOgs", -1801064307)
               + var2.charAt(0)
               + S.d("UWLEhQ==", 301984727)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("8bGhIA==", -1196316576)
               + var2.charAt(3)
               + S.d("io5lLjFCBXK+X1BHd52Qmg==", -1836784612);
            break;
         case 3000:
            var3 = S.d("XoSmPMPv", -1803149626)
               + var2.charAt(0)
               + S.d("qor0lA==", -2043555932)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("rPo88A==", 2130102106)
               + var2.charAt(3)
               + S.d("leSXl63EZAZWba5lhVW9Qw==", -163884165);
            break;
         case 3100:
            var3 = S.d("nEKBkKsr", -1064449316)
               + var2.charAt(0)
               + S.d("LG5wMA==", -855275347)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("G2crOA==", -1535597754)
               + var2.charAt(3)
               + S.d("lGIrmy+M3Zytpvv9YmJ4/w==", 1541185289);
            break;
         case 3200:
            var3 = S.d("uuEK+tO7E4lLMQ==", 460892876)
               + var2.charAt(0)
               + S.d("T4YcWQ==", -1621086)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("lv8d1g==", 1825584822)
               + var2.charAt(3)
               + S.d("nRXNqtxoMVBySuddjSufnXUVvhk=", 1355778084);
            break;
         case 3300:
            var3 = S.d("TgHQ54l6", 1864022010)
               + var2.charAt(0)
               + ""
               + var2.charAt(1)
               + S.d("33hTwg==", 1957654660)
               + var2.charAt(2)
               + S.d("eipkXw==", -6013207)
               + var2.charAt(3)
               + S.d("+7wcDBnB2P7Y3mkUuxqCeg==", 278630034);
            break;
         case 3400:
            var3 = S.d("1zVgankAYu/KdA==", 29324424)
               + var2.charAt(0)
               + S.d("zeq2vg==", 1357692779)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("WSADSA==", -1796082885)
               + var2.charAt(3)
               + S.d("uG7T4hGAEQ69+O1V1/EjIw==", 1805731049);
            break;
         case 3500:
            var3 = S.d("Bho1+o5S", -223890966)
               + var2.charAt(0)
               + S.d("hS0MGQ==", 1414178179)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("30DcVA==", -706396198)
               + var2.charAt(3)
               + S.d("oWC8tJicHAPOGdU/CzsjDFofoZ8=", 2111375153);
            break;
         case 3600:
            var3 = S.d("He8eJKM/", -125522758)
               + var2.charAt(0)
               + ""
               + var2.charAt(1)
               + S.d("DPG0pA==", 225226327)
               + var2.charAt(2)
               + S.d("ge2D9A==", 1273853886)
               + var2.charAt(3)
               + S.d("YVtZqLadNYeHDAgNM6lfjA==", 930346951);
            break;
         case 3700:
            var3 = S.d("V/CQwdsh", 191402440)
               + var2.charAt(0)
               + S.d("bcuMHg==", 1398218065)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("LegxiQ==", 1897312730)
               + var2.charAt(3)
               + S.d("0O2cCx7cKjmQN/cthK1qw/Qi1P8=", -1600821628);
            break;
         case 3800:
            var3 = S.d("8AQR36gw", 445759605)
               + var2.charAt(0)
               + S.d("3Ce1Pg==", 1208066945)
               + var2.charAt(1)
               + S.d("Hw2I3g==", 545211791)
               + var2.charAt(2)
               + var2.charAt(3)
               + S.d("QPYo7qPwhnrPsDIS4W7jRm+NiMc=", -1676081635);
            break;
         case 3900:
            var3 = S.d("POPVgyiv", -17342912)
               + var2.charAt(0)
               + S.d("33AiOQ==", 1329147293)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("lQSe1A==", -146531743)
               + var2.charAt(3)
               + S.d("Igr9EPglwPitF7ed7jIzA3AvUQs=", 230462412);
            break;
         case 4000:
            var3 = S.d("tDaZ80+r", -355266655)
               + var2.charAt(0)
               + S.d("vS1jHQ==", -2084434360)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("AyjvlQ==", -726286612)
               + var2.charAt(3)
               + S.d("PP8mwOT7Vb79bdmYCtzToA==", -464923344);
            break;
         case 4100:
            var3 = S.d("l2zkPLHD", 1036839445)
               + var2.charAt(0)
               + S.d("1QZ0ZQ==", 201066647)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("PcB2IA==", 1867741976)
               + var2.charAt(3)
               + S.d("uH/6SscB8Oulc3pRScwZ/w==", -87551887);
            break;
         case 4200:
            var3 = S.d("G6r+niAGsn/PRA==", -768871558)
               + var2.charAt(0)
               + S.d("1qOPNA==", -1017250096)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("xwiMTw==", -1305947765)
               + var2.charAt(3)
               + S.d("Fyq+uMsomzyMDkKZbRHbOaeRZY4=", -896900441);
            break;
         case 4300:
            var3 = S.d("UkZ/VUs1IrMEPg==", 180273820)
               + var2.charAt(0)
               + S.d("Shberw==", -2026419852)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("20K5nQ==", -822270881)
               + var2.charAt(3)
               + S.d("VWcFeBj2kkUmzWCrw0Z16Q==", -446523268);
            break;
         case 4400:
            var3 = S.d("5QShQnlV", 2018841871)
               + var2.charAt(0)
               + S.d("inDPxg==", -545195393)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("8jES7g==", 478966036)
               + var2.charAt(3)
               + S.d("80BkhIwNqtb3/4MRPUb0x7kd0ks=", 1771465999);
            break;
         case 4500:
            var3 = S.d("tNxsCwEz", 1104965182)
               + var2.charAt(0)
               + S.d("zmFNVg==", 141136109)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("TvdhLQ==", -1610917944)
               + var2.charAt(3)
               + S.d("SogpPnmEK1CPNbKLQ/wDCg==", -2102439141);
            break;
         case 4600:
            var3 = S.d("uBGnmo9rb7a2qA==", 1354699716)
               + var2.charAt(0)
               + S.d("ZAcYwg==", -1561730944)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("0QSL2Q==", -1524112987)
               + var2.charAt(3)
               + S.d("3/Km33/GrPQt8VC/I1/vKg==", 1629170776);
            break;
         case 4700:
            var3 = S.d("4AFQ/Ok/", -314180870)
               + var2.charAt(0)
               + S.d("L+O54A==", -1571147328)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("oz3UHg==", -576996710)
               + var2.charAt(3)
               + S.d("/CivDfpManUtBuE9UawHnXUOc4Y=", 1360433952);
            break;
         case 4800:
            var3 = S.d("0cywixD2", 431193040)
               + var2.charAt(0)
               + S.d("KiU/2Q==", -957686205)
               + var2.charAt(1)
               + S.d("ytqbIg==", -386149812)
               + var2.charAt(2)
               + S.d("UessMA==", 364878422)
               + var2.charAt(3)
               + S.d("6rDt+IK3sFrzCc8l4Hm+TIomWgA=", -808067872);
            break;
         case 4900:
            var3 = S.d("vwfKqMBd+XttxA==", -111940306)
               + var2.charAt(0)
               + S.d("CYODQQ==", -417556401)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("ZLakpw==", -507893885)
               + var2.charAt(3)
               + S.d("G++gTIuEWZWRX0dsBbaS7w==", -651293504);
            break;
         case 5000:
            var3 = S.d("0KTMJ574", -817662981)
               + var2.charAt(0)
               + S.d("vBSiLg==", 849430416)
               + var2.charAt(1)
               + S.d("l1isTQ==", 297618241)
               + var2.charAt(2)
               + var2.charAt(3)
               + S.d("eLBeBzoRVjzHtdH6kRPj2tPKYDc=", 1857559703);
            break;
         default:
            if (var1 > 5000) {
               var3 = S.d("s1V0pys9", 172670844)
                  + var2.charAt(0)
                  + S.d("++8gAA==", -964692714)
                  + var2.charAt(1)
                  + S.d("ATQDVA==", -1326236708)
                  + var2.charAt(2)
                  + var2.charAt(3)
                  + S.d("5i6JcnKUKtlA0MUdRdHRs+KstZ8=", 405295090);
            } else {
               var3 = S.d("5FfhVKSV", -259618530) + var0 + S.d("kGWbGw==", 808146409);
            }
      }

      return Recovered_3w.color(var3);
   }
}
