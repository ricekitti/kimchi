package com.snowy.z;

import com.google.gson.JsonObject;
import com.snowy.auth.S;

public final class w {
   private w() {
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

      JsonObject var1 = Recovered_2i.jsonObject(var0, S.d("wYDtzV+BJnChZWRC", -693415347));
      if (var1 == null) {
         return null;
      }

      String var2 = Recovered_2i.jsonGet(var1, S.d("WyqTeEs2AZ3I8nmA", -326831909), null);
      if (var2 != null && !var2.isEmpty()) {
         return var2;
      }

      String var3 = Recovered_2i.jsonGet(var1, S.d("kpSnPqXBn50=", -1250366988), null);
      if (var3 != null) {
         if (S.d("bfm2KkGTjr7CXA==", 1504982396).equals(var3)) {
            return S.d("t88=", -559306005);
         }

         if (S.d("Ax1jg2h75cLfud135hWo8g==", -336206180).equals(var3)) {
            return S.d("vbQddoeWzox0FD4DsSo=", 236825264);
         }

         if (!S.d("QZrCN+wqN0Eo4LxQ", -787477306).equals(var3)) {
            return var3;
         }
      }

      String var5 = Recovered_2i.jsonGet(var1, S.d("aSZY7lIW/69lscvBVKMMxx8gGtzOm38TH8DzAw==", -1219057845), "");
      String var4;
      if (!var5.isEmpty()) {
         var4 = var5;
      } else {
         var4 = Recovered_2i.jsonGet(var1, S.d("RrG//uKWfJ98APdffTq71L/dspxW8w==", -1027292472), null);
      }

      if (var4 == null || S.d("iJUwiOq1ceY=", 165887097).equals(var4)) {
         return null;
      }

      if (var4.startsWith(S.d("uN7RfmOY", 714849900))) {
         if (S.d("dXOP4vIeH/gQ/PSVCOobE46p", 826784291)
            .equals(Recovered_2i.jsonGet(var1, S.d("PuR1N9Qzv1JzqFSQWCCkrE3sT6yjJ8ZGeHVk5SyZr03XFgiF", -2020690820), ""))) {
            return S.d("fUPipAQX8vC4ZA==", 1830442274);
         } else {
            return var4.length() == 3 ? var4 : S.d("Us9JVzbMNXc=", 1949457935);
         }
      } else if (var4.startsWith(S.d("2QvKAyTD", -266914852))) {
         return var4.length() == 3 ? var4 : S.d("76TpmVKQNsE=", -13981594);
      } else {
         return null;
      }
   }

   public static String getFormattedRank(JsonObject var0) {
      String var1 = Recovered_3w.color(S.d("5dHCKA==", -925664696));
      if (var0 == null) {
         return var1;
      }

      String var2 = getRank(var0);
      if (var2 == null) {
         return var1;
      }

      JsonObject var3 = Recovered_2i.jsonObject(var0, S.d("WsJ2XsYTQ905k4dL", 1878863345));
      String var4 = Recovered_2i.jsonGet(var3, S.d("PBoPDIRMosnVCSHl683SVP9CWy8d7/n1vp0=", 822183248), S.d("tt8AYNQS", -62206417));
      String var5;
      switch (var4) {
         case S.d("mwkzjaE1HDyWvA==", -277148747):
            var5 = S.d("qvLviw==", -1310576810);
            break;
         case S.d("+r8JMORYO6v2HbUNN1eo43JJ", -1201020029):
            var5 = S.d("ncyxSA==", -637523802);
            break;
         case S.d("iPkT3foml0GXM9tk3ly9Fy29tFg=", -322082091):
            var5 = S.d("utIdPg==", 1616678762);
            break;
         case S.d("OnEbNWDEkHLnMnzsi9XOcFHF", -2052292299):
            var5 = S.d("I3bvoA==", 1629292260);
            break;
         case S.d("Jnlz4F0tKWpTb0El2oA9mw==", -532606967):
            var5 = S.d("Rv3fbg==", -471690686);
            break;
         case S.d("C2qwKGq4I4yPE1vBOt8exbTN3nMyuA==", 476586300):
            var5 = S.d("9YKuqA==", -2997757);
            break;
         case S.d("Vuxbwn2tou8=", -2132982918):
            var5 = S.d("dA2XkA==", 534613555);
            break;
         case S.d("hPIHCIFo/h8=", -778991491):
            var5 = S.d("R4Nrfw==", 798651090);
            break;
         case S.d("jIDCbRcBnt0OSyKSARdNTsTx", 1444849559):
            var5 = S.d("kzg7+g==", -318005401);
            break;
         case S.d("c8BawtClcUg=", 203700651):
            var5 = S.d("v8ZAuA==", -781712732);
            break;
         case S.d("qlXVQlbpnrZ4Mg==", -194504560):
            var5 = S.d("djiHuw==", 1430774851);
            break;
         case S.d("jfoOp4aItag=", 1635312104):
            var5 = S.d("7ACa1A==", 1434883780);
            break;
         case S.d("pXgEKeSk", 134564236):
            var5 = S.d("EnvlWA==", -1174190654);
            break;
         case S.d("tbc+Md14McclQDeA4R81ydL/d7DeJC51", -213741617):
            var5 = S.d("WIbVww==", 1854838659);
            break;
         case S.d("kILr/oHzYfuRn2RF", 1639782763):
            var5 = S.d("ZA9ZzA==", 285085605);
            break;
         case S.d("o7pK/TaZZzXCBw==", -2051240797):
            var5 = S.d("M8/PCg==", 1119497390);
            break;
         default:
            var5 = S.d("t3jcrA==", 1326793378);
      }

      switch (var2) {
         case S.d("O1wvXYY8", 1269387884):
            return Recovered_3w.color(S.d("FK7c8eTXtP0ZyLKplCM=", 274438851));
         case S.d("+dRzHcGpghE=", -221562111):
            return Recovered_3w.color(S.d("yZYjGXk7vRZ2S90YFFj0pYDn8as57OEU", -1042032169));
         case S.d("irnQkCVQ", -443861801):
            return Recovered_3w.color(S.d("vgN/k6bH6Kl0oKUzt3M=", -520805619));
         case S.d("ZkzZS21sRD0=", 1599213638):
            return Recovered_3w.color(S.d("FI/M7JJ0tSF8jfbB", -1293950048) + var5 + S.d("dZKGy9UUoKE=", 88989483));
         case S.d("MjoPlrPda4w/Ew==", -1955291697):
            return Recovered_3w.color(S.d("DL5bP/yEvYGcYxBU", -2057865542) + var5 + S.d("uKQkn0Ax8dcLUw==", -634061658));
         case S.d("1gLSq0MTRaZJCsaoHZ0=", 677742296):
            return Recovered_3w.color(S.d("/mbe8KupEhRBlQSLJDe3QXbvETjnNiy1tzIXhmjY", 563007555));
         case S.d("eZA=", -1731641393):
            return Recovered_3w.color(S.d("TpqZFJX13XptDPrkrsMkNrQp", -2123376405));
         default:
            return var2;
      }
   }

   public static String getPrestigeColor(int var0) {
      int var1 = var0 / 100 * 100;
      String var2 = "";
      if (var1 >= 1000) {
         var2 = String.format(S.d("B3QNCU2eqzo=", -1184243630), var0);
      }

      String var3;
      switch (var1) {
         case 0:
            var3 = S.d("liDTxUXz", -641072173) + var0 + S.d("IA86Kw==", -2136328363);
            break;
         case 100:
            var3 = S.d("OLxtAiMK", -1489280651) + var0 + S.d("0WAi/Q==", -614002963);
            break;
         case 200:
            var3 = S.d("bJsrMK81", 62541360) + var0 + S.d("0jsECg==", -2108851446);
            break;
         case 300:
            var3 = S.d("kE9w4gV6", 1074849310) + var0 + S.d("8A0IAA==", -445918880);
            break;
         case 400:
            var3 = S.d("kQo/9bHP", 1304271175) + var0 + S.d("riyAaQ==", 655710305);
            break;
         case 500:
            var3 = S.d("KFeM8f5U", -287958968) + var0 + S.d("dJxZVg==", 124200034);
            break;
         case 600:
            var3 = S.d("dCGQKPUf", -759893672) + var0 + S.d("nhdJ2w==", 2090205337);
            break;
         case 700:
            var3 = S.d("cwFHTs9x", 1913453507) + var0 + S.d("65RXnQ==", 2114530070);
            break;
         case 800:
            var3 = S.d("kh0/eAKe", -1976598437) + var0 + S.d("C2o6eA==", 1653921251);
            break;
         case 900:
            var3 = S.d("eTA8OXdR", -1964837008) + var0 + S.d("koqqOw==", 206609641);
            break;
         case 1000:
            var3 = S.d("FiIxMzNLYCc7NA==", 834586949)
               + var2.charAt(0)
               + S.d("x+6KLg==", 735362904)
               + var2.charAt(1)
               + S.d("NfIAmw==", 76401703)
               + var2.charAt(2)
               + S.d("B5BQUw==", -165626722)
               + var2.charAt(3)
               + S.d("fZQT3bVukoQeIBUT", -650325110);
            break;
         case 1100:
            var3 = S.d("P1t0wJ/AnC9GsQ==", -121681875) + var0 + S.d("hQSdINjJe7k=", 474387930);
            break;
         case 1200:
            var3 = S.d("ioTP5P5v19BOjA==", 240594086) + var0 + S.d("5Lf7XF3nbLUB+vS1", 340462307);
            break;
         case 1300:
            var3 = S.d("6OR1s3Qu0XfeQg==", 136576548) + var0 + S.d("3yYSjrvbSAxpNA3r", 2089892602);
            break;
         case 1400:
            var3 = S.d("70+b+gt1ZVpDww==", 1249522868) + var0 + S.d("qQZI6mTMsWa4aBiN", -361179311);
            break;
         case 1500:
            var3 = S.d("+9bwPnI23u/jpg==", 1072350021) + var0 + S.d("ulBDTNTBYVeuhPUp", 276885017);
            break;
         case 1600:
            var3 = S.d("5WC0tLOSqWK6gA==", -24294255) + var0 + S.d("QoPlOmuzZiqyaB48", 418197856);
            break;
         case 1700:
            var3 = S.d("36ts+dlZahpP6A==", 606930638) + var0 + S.d("cWU/lcCp7N/wYLrN", -74406448);
            break;
         case 1800:
            var3 = S.d("47g/hhjRXLglaA==", 505610284) + var0 + S.d("m2+zAUVHuhWkT/PG", 1952364208);
            break;
         case 1900:
            var3 = S.d("NHS4tkIoA3CYFw==", -772466329) + var0 + S.d("ZNw4ZcdFiBaGUTty", -89084190);
            break;
         case 2000:
            var3 = S.d("+yy1IVhNuq0yQg==", -1314881292)
               + var2.charAt(0)
               + S.d("I4Z3Yg==", 1557791408)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("bM5Klg==", 1260523673)
               + var2.charAt(3)
               + S.d("vePNZe4qFAQ=", -1181172575);
            break;
         case 2100:
            var3 = S.d("bNB+vuXR", -1189578646)
               + var2.charAt(0)
               + S.d("DqoDwQ==", 1720602541)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("Bkt6vA==", 367127937)
               + var2.charAt(3)
               + S.d("RF1rH5hbCJJgm7aklHgkOg==", 1048583056);
            break;
         case 2200:
            var3 = S.d("UqrwPv61", 1852305393)
               + var2.charAt(0)
               + S.d("9TRCsQ==", 131376139)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("B8jX7A==", 2065365696)
               + var2.charAt(3)
               + S.d("51BVVFTgJuuwjYy2Y9IgJlM4WeM=", 1549003337);
            break;
         case 2300:
            var3 = S.d("IkK6g/EB", -946249240)
               + var2.charAt(0)
               + S.d("qjdobQ==", 891686865)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("FqmPcA==", 1463326133)
               + var2.charAt(3)
               + S.d("YfJtGUJOFry5YhnovmlMARFAWX8=", 714964128);
            break;
         case 2400:
            var3 = S.d("QCbvy++F", 507463674)
               + var2.charAt(0)
               + S.d("c4NlCQ==", 200916586)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("Ut5RLQ==", -1218521362)
               + var2.charAt(3)
               + S.d("oBJ8kxNktlF4EE+oNEONiA==", 1086934281);
            break;
         case 2500:
            var3 = S.d("NHb/hEd+", 1773714100)
               + var2.charAt(0)
               + S.d("OMXu4w==", -1110712151)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("9G/0gQ==", 1431031258)
               + var2.charAt(3)
               + S.d("vfjm9o/S7B+jKDz76Y0tJw==", -224321482);
            break;
         case 2600:
            var3 = S.d("BmaLfJ8o", -832047529)
               + var2.charAt(0)
               + S.d("/0XQaA==", -786779379)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("POrUmA==", 1432634308)
               + var2.charAt(3)
               + S.d("aTplSMpKcfGvNEmKnKlYbQ==", 64110340);
            break;
         case 2700:
            var3 = S.d("6vv0XWlk", -1140074257)
               + var2.charAt(0)
               + S.d("x5zsGA==", 121054278)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("MauKlg==", -1881851396)
               + var2.charAt(3)
               + S.d("XUxO+QTduLJMiTm/9sBrZA==", 1384311447);
            break;
         case 2800:
            var3 = S.d("a3FYG54q", 518696355)
               + var2.charAt(0)
               + S.d("SM47DQ==", 127590391)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("WH0ipg==", -1231906986)
               + var2.charAt(3)
               + S.d("DJJKqBD9kOTf+ZnNrF/fXg==", 1401450179);
            break;
         case 2900:
            var3 = S.d("FnBM27Hw", -2087855793)
               + var2.charAt(0)
               + S.d("UOK/pg==", -1538408003)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("jxJPQw==", 428783832)
               + var2.charAt(3)
               + S.d("lFCxHL1Fb9sNm+5pYxzWZQ==", 134313645);
            break;
         case 3000:
            var3 = S.d("yasVlcvJ", -1867301809)
               + var2.charAt(0)
               + S.d("W0bDiQ==", -1426000784)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("LwQ24A==", -670180946)
               + var2.charAt(3)
               + S.d("YIyEZ5sWzxOaye5dPVxyiA==", 1512998834);
            break;
         case 3100:
            var3 = S.d("PSzVvaXz", 269639069)
               + var2.charAt(0)
               + S.d("UNKmVw==", -735690328)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("Kai4YA==", 1689486945)
               + var2.charAt(3)
               + S.d("Op2XC53Q6wo3BIuFd6mi+g==", -1197685114);
            break;
         case 3200:
            var3 = S.d("Rp9rSiV4T0i6SA==", 1642115870)
               + var2.charAt(0)
               + S.d("8MIG5Q==", 1353602434)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("BnO4FA==", 1092063048)
               + var2.charAt(3)
               + S.d("L7u8d0fepSK4YSi5yEVeM9o0ELE=", -514495840);
            break;
         case 3300:
            var3 = S.d("iEGL8CSm", -1176397000)
               + var2.charAt(0)
               + ""
               + var2.charAt(1)
               + S.d("2AYaNQ==", -1870595420)
               + var2.charAt(2)
               + S.d("UjL+mQ==", 1351822910)
               + var2.charAt(3)
               + S.d("O6MtJOya46TMfCyP5pGRFg==", 1292272597);
            break;
         case 3400:
            var3 = S.d("0ZjACYMX+PERbA==", -863773785)
               + var2.charAt(0)
               + S.d("nWAnzg==", 997102205)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("tJggLA==", -1613868140)
               + var2.charAt(3)
               + S.d("5fXtPknBwsL8w6KycBAJFw==", -1572866493);
            break;
         case 3500:
            var3 = S.d("wycZsT5s", -1739081327)
               + var2.charAt(0)
               + S.d("/+gAzg==", -1668657711)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("DYp2iQ==", -1163899319)
               + var2.charAt(3)
               + S.d("36WbDgK9pQ13rQr6p0xiSM+gcjk=", 1160368240);
            break;
         case 3600:
            var3 = S.d("rfMN0xYj", 155582167)
               + var2.charAt(0)
               + ""
               + var2.charAt(1)
               + S.d("zyjZ7Q==", 1355868532)
               + var2.charAt(2)
               + S.d("llbiXA==", -749321352)
               + var2.charAt(3)
               + S.d("w4dnKBtXQ3ATMLzoAz3E6g==", 382164914);
            break;
         case 3700:
            var3 = S.d("9afuG5gn", 815890605)
               + var2.charAt(0)
               + S.d("ux39/A==", 1308095317)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("wWp/JQ==", -123393775)
               + var2.charAt(3)
               + S.d("WurlRp4MI+s8UYl4Fk3WNGvVl/0=", 170698448);
            break;
         case 3800:
            var3 = S.d("s6UcM7FU", 1823603564)
               + var2.charAt(0)
               + S.d("8MLGTg==", -109192258)
               + var2.charAt(1)
               + S.d("9QJ5OA==", 968112075)
               + var2.charAt(2)
               + var2.charAt(3)
               + S.d("1rRXxMlp+o0STTJPIaDLRmzeshk=", -2076042519);
            break;
         case 3900:
            var3 = S.d("YT5UuUIV", -454010970)
               + var2.charAt(0)
               + S.d("NdL+dg==", 986928857)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("BGYBNw==", -318240679)
               + var2.charAt(3)
               + S.d("IIB+B3Wh4ZSXF4lcCvAgm/ElMNw=", -838022508);
            break;
         case 4000:
            var3 = S.d("7dxRrenA", 1394191483)
               + var2.charAt(0)
               + S.d("17/vwA==", 704303733)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("b7qjiw==", -689582117)
               + var2.charAt(3)
               + S.d("Fr8zWlO7yJwgBg6AIg3Peg==", -399551672);
            break;
         case 4100:
            var3 = S.d("2wces6lk", -574647510)
               + var2.charAt(0)
               + S.d("4kcCnw==", 780338186)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("XdVgXA==", -649498729)
               + var2.charAt(3)
               + S.d("qOoZqPMWK3kb58p9ZQ9prQ==", 448415998);
            break;
         case 4200:
            var3 = S.d("J9aCrPndqx/xfQ==", 1414635498)
               + var2.charAt(0)
               + S.d("+UpjpQ==", 1301140218)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("BSqF9w==", 1375751144)
               + var2.charAt(3)
               + S.d("h9VEZBESHqAWVSaxITZNoAJ83N0=", -458689516);
            break;
         case 4300:
            var3 = S.d("1Dt6wkgm+uQb2g==", 332794)
               + var2.charAt(0)
               + S.d("i6UIDA==", -924507367)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("uEKVjg==", -1373233546)
               + var2.charAt(3)
               + S.d("FhkZw3bMYyAq1uWa/vkOXw==", -858683020);
            break;
         case 4400:
            var3 = S.d("kumyeoUc", 1706892535)
               + var2.charAt(0)
               + S.d("JdBz0g==", -1858911377)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("8z5jnA==", -731891802)
               + var2.charAt(3)
               + S.d("4FJDUvcvzf4Uvj98xHKHynHkCzg=", -924958475);
            break;
         case 4500:
            var3 = S.d("VDb9pfoI", 1147614573)
               + var2.charAt(0)
               + S.d("7DpQlA==", -225639108)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("FMW8yg==", 1543955284)
               + var2.charAt(3)
               + S.d("pplAmEW/u45Zjwyr7rlEjA==", -665391616);
            break;
         case 4600:
            var3 = S.d("f79kNHCl369Lhg==", 644119215)
               + var2.charAt(0)
               + S.d("81FY+Q==", 416792379)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("dap7xQ==", -1909201729)
               + var2.charAt(3)
               + S.d("qWoxmT2V2gEgGDEBhJy5bw==", 1478033014);
            break;
         case 4700:
            var3 = S.d("eS4Ln5Ns", 1825704938)
               + var2.charAt(0)
               + S.d("PNJreA==", -512376533)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("O2eYbw==", -1851245116)
               + var2.charAt(3)
               + S.d("o3rcnNg97Morl7KxmhnpwZ+qqho=", -535428143);
            break;
         case 4800:
            var3 = S.d("gvzs3He0", -1911568776)
               + var2.charAt(0)
               + S.d("L5NPiw==", -45614198)
               + var2.charAt(1)
               + S.d("9c5c0A==", 48936271)
               + var2.charAt(2)
               + S.d("tIFlSg==", 993929)
               + var2.charAt(3)
               + S.d("Lo4lY9cTFROx6Lw/LW8+r+aBJy0=", -1492782223);
            break;
         case 4900:
            var3 = S.d("FdtBVoerFKJfmA==", -1044652125)
               + var2.charAt(0)
               + S.d("WvmObA==", 1780732174)
               + var2.charAt(1)
               + var2.charAt(2)
               + S.d("KKuARg==", 1518748600)
               + var2.charAt(3)
               + S.d("N0WW6IKXq/6xtMAkzZUf1g==", -1650476408);
            break;
         case 5000:
            var3 = S.d("NqBZ9azJ", -1920418869)
               + var2.charAt(0)
               + S.d("eHNBSg==", 1196635750)
               + var2.charAt(1)
               + S.d("PEEwSA==", -981252864)
               + var2.charAt(2)
               + var2.charAt(3)
               + S.d("/f/xjw+LKMqnQ1vu2yAZzHIJi8g=", 603549203);
            break;
         default:
            if (var1 > 5000) {
               var3 = S.d("avRF/LMt", 909121511)
                  + var2.charAt(0)
                  + S.d("ucPd6g==", -960125270)
                  + var2.charAt(1)
                  + S.d("pCaI2w==", -1185455444)
                  + var2.charAt(2)
                  + var2.charAt(3)
                  + S.d("0d3/tdgGgcqELQsHdx32DT+loDE=", 2082407531);
            } else {
               var3 = S.d("9HMisvA3", 847828528) + var0 + S.d("4Wijng==", 175245962);
            }
      }

      return Recovered_3w.color(var3);
   }
}
