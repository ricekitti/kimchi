package com.snowy.z;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.snowy.auth.S;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class Recovered_2v {
   private static final String CACHE_PLAYER_URL = S.d(
      "heilyVrBWAiiVap8VqfomMEjZD8N9SRQ+OWE9niwd2osiX9Ca+POFNnne3TbuDtM1n5R4CQC7QYrlw/X63NKq62m/vAmcPjZgRbbVgNO0NXVuv6Iys5N/E7a", 453624449
   );

   private Recovered_2v() {
   }

   public static void handlePlayerStats(String var0, String var1, int var2, Recovered_3x var3) {
      if (var3.isKeylessMode() || var0 != null && !var0.isEmpty()) {
         Map var4 = var3.getStatsCache().get(var1);
         if (var4 != null && Recovered_2t.time() <= (Long)var4.get(S.d("ZxbFjihGjudRLKrJwnN+fo0O", 1780418883))) {
            ConcurrentHashMap var5 = new ConcurrentHashMap(var4);
            long var6 = ((Number)var5.get(S.d("sMgHkRyWfDg+xw==", -609196823))).longValue();
            long var8 = ((Number)var5.get(S.d("DugFNbsbpaq74mC5", -1937364360))).longValue();
            boolean var10 = var6 != 0L;
            String var11 = S.d("hG2XuQckHjo5rQ==", -1735795146);
            if (var10) {
               if (var6 - var8 > -2000L && Recovered_2t.time() - var6 < 43200000L) {
                  String var12 = Recovered_3l.calculateRelativeTimestamp(var6, Recovered_2t.time());
                  var11 = Recovered_3w.getSessionColor(var6, Recovered_2t.time(), var12);
               } else {
                  var11 = S.d("K9qu+J104uK3Hyu7IrH/MG67", 891317768);
               }
            }

            if (Boolean.TRUE.equals(var5.get(S.d("qeMlwlNIbRvDraMs2JI=", -1065517622)))) {
               var11 = cachedSession(var6, var8, var11);
            }

            var5.put(S.d("joftB17mt0B27qH9afc=", 674652630), var11);
            var3.addToOverlay(var1, var5);
         } else {
            if (var4 != null) {
               var3.getStatsCache().remove(var1);
            }

            Recovered_2t.async(() -> {
               Map var4x = fetchStats(var0, var1, var3);
               if (var3.isInOverlay(var1) && !var3.hasChangedEpoch(var2)) {
                  var3.addToOverlay(var1, var4x);
               }
            });
         }
      }
   }

   static Map<String, Object> fetchStats(String var0, String var1, Recovered_3x var2) {
      Map var3 = new ConcurrentHashMap();

      try {
         if (!var2.isKeylessMode() && var0 != null && !var0.isEmpty()) {
            String var4 = S.d("xm9AFVk/dKpfhCmLZfUQQydHqYhjHRQsVKoFf06sLaViWTyh0bfsYyste7JH3kSrPYCeMQNH2pilAYkaYmjvz6N/QxSXNX2ZrsiT3g==", 734391806)
               + var0
               + S.d("iSvp2LJNXde4mGq0", -1116595644)
               + var1;
            Recovered_5.HttpResult var5 = Recovered_5.get(var4, 3000);
            if (var5.code == 200) {
               return parseStats(var5.json, var1, var2, false);
            }

            if (var5.code != 403) {
               Recovered_2t.print(
                  S.d("2zMfpvOtvtUs8t03qTaskSgNjAWVQ4FNT0iExGFm+5tbk/IhuxuuanRepkB73DVj8Ylt8G9DmhtRzxOrqfgnxm0lC7tHgqHUkEWP5jHBNw+Lsw==", -1135819684)
                     + var5.code
                     + S.d("k7OQbBO8ghf0N9elSW2Hs9uiU0i/2uVZ1P8e+aW+LL1uNvNMQRSprjZ3cpk82w==", 1440753538)
               );
               Recovered_2t.log(
                  S.d("7Vi1T4c1idua4UAymUMu0+6M6yOyTw==", 70083794) + var5.code + S.d("BcGxcIlsavmF8cpYGZ4NhoxLZi+tu4ld5uE8JVAN6ZePLBso", 8752627) + var1
               );
               var3.put(S.d("0pmzcJUsKzOpDQ==", 1018185149), true);
               return var3;
            }

            var2.enableKeylessAfter403();
         }

         String var7 = S.d(
               "n4tzLMBB1eOwwKES0kLge462D/82OT2NyJCoYNXMnXGKSbEL2dMZNYXEeY061A5+YRKRJ70BgCIZ12tYAntPWjtU8XnCOyGmB/xtllxWrcxCzUrOHEanr2S7", -2087561417
            )
            + var1.replace(S.d("sck=", 105790797), "");
         Recovered_5.HttpResult var8 = Recovered_5.get(var7, 5000);
         if (var8.code == 200
            && S.d("TNpfgEEaUQI=", 2116398551)
               .equals(Recovered_2i.jsonGet(var8.json, S.d("SjpcsRpFFdsBdHZT8A0=", -734181353), S.d("nqxj12JRiahMew==", -628241491)))) {
            var3 = parseStats(var8.json, var1, var2, true);
         } else if (var8.code == 404) {
            var3.put(S.d("zy86r1FAvL4A7vrB", -2080673336), true);
         } else {
            Recovered_2t.print(
               S.d("6O5P17PVdo1LnJJkKdztoEJTVQeSPUJLgLAUkl9s4PZJUj5/la175dpZ5mSqDXJba2ZzERoOVj6zY/R8E+6p3uKbw5M1yDuEQqm+pBSSu8uuXw==", -705895560)
                  + var8.code
                  + S.d("JINe+HDpF/s4jnCAObFyO8qk6l5pjsUMOdfY0MTOgQwvuS5BSPn+jVkd5PP8QkzKFayWntrimMMVkVrh1Ur9JC56W8iwaSHdrCd0EN5yG2ht5Qosj8gAkQ==", 1649116248)
            );
            Recovered_2t.log(
               S.d("0w9l5MMYLhY0y/l7HeTiqJNUNMVdng==", 1131980863)
                  + var8.code
                  + S.d("SW4tu4nTir2Dx/m2kmYOtaJ3ziW9s1qNZVmC9HCnzrX2kxSAAJSYMpRtVE752Vp/YWzLrfLTxoty8OC13yJYuewb", 897363763)
                  + var1
            );
            var3.put(S.d("w4H0SL2oeM5OZA==", 1856944492), true);
         }
      } catch (Exception var6) {
         Recovered_2t.print(
            S.d(
               "zEdjvwLVva2B0411MIbJaGnpYuFNPl+O0tkUNacXhSP1141/894AploRoy9OXrfxYvzvGJqqQU3mgnh42hKgeMeLd/h27reBa7h6n1CHwtkLGVwSG0ZDo/0EsGMzhEIZly7vtILVqJc12rvN/N1YHRttOW4KTcYPVW9n/A==",
               1140967208
            )
         );
         Recovered_2t.log(
            S.d("8/rWlDXqUGZ/hR61x1knQBKYRG2b8RNOtZ7zTm0F8fx6escLaBBU4p/+J3qruyiW/pOeQ81oR+UwSp2XAcE=", -1706420019)
               + var1
               + S.d("rKoe/w==", -1048190680)
               + var6
         );
         var3.put(S.d("dgBbjCycRLOYjA==", 1026062296), true);
      }

      return var3;
   }

   public static Map<String, Object> parseStats(JsonObject var0, String var1, Recovered_3x var2, boolean var3) {
      ConcurrentHashMap var4 = new ConcurrentHashMap();

      try {
         JsonObject var5 = Recovered_2i.jsonObject(var0, S.d("OCxxT6oPP39EG7cT", 1540828439));
         if (var5 == null) {
            var4.put(S.d("c88RpKNYIiWu5Z5a", -1806193693), true);
            return var4;
         }

         JsonObject var6 = var5;
         String var7 = Recovered_2i.jsonGet(var6, S.d("FuqXADsRSk1NltxUuwf/KwzpxikVjw==", 18017085), "");
         String var8 = w.getFormattedRank(var0);
         String var9 = var8.substring(0, 2);
         String var10 = var8.length() == 2 ? var8 + var7 : var8 + S.d("zXw=", -1031764682) + var7;
         var4.put(S.d("k7cwS9WdMZYWwKg7xbNVWYndT+LRhiaPOkxkvjck69U=", 191852054), var10);
         var4.put(S.d("ehiGEY92iRs/nlqhJRnP2WZ/xUhMCOquhtIjqYp0VCYehjULWihf9GxS", 903588634), var9 + var7);
         String var11 = Recovered_2i.jsonGet(var6, S.d("xGaWqNPLii1Rk+NFnScF4c7/HAossTMw", -248175719), S.d("zoczVjsR9yoxCOMUyx4=", -179007656));
         if (!S.d("g8N9tkaORXkZ/TAdN4E=", 1865149481).equals(var11)) {
            Recovered_3g.put(
               var4,
               S.d("rWBuWtZm7TUUeaJCVEwTBg==", 668865982),
               S.d("6xAxEKZZ", -542809399),
               S.d("gWPdvRaKV7EzuMmsUPY5iw==", -443367253),
               S.d("J8thYjtgpxd2AFbU8fNql+UUVgW0gNAgav2ZMtj3Q0AaiwNc7qFJ0qB3", 1513257305) + Recovered_13.capitalizeWords(var11.toLowerCase())
            );
         }

         JsonObject var12 = Recovered_2i.jsonObject(var6, S.d("CaA1BkCZ4P2Qwg==", 836772273));
         JsonObject var13 = Recovered_2i.jsonObject(var12, S.d("yINdn4TsujwhQ5nXpiA=", -658064172));
         if (var13 == null) {
            var13 = new JsonObject();
         }

         String var15 = Recovered_2i.jsonGet(var13, S.d("CwI0oI+hd4yQDoR4Oh23gUdDAxY=", -61176384), null);
         int var14;
         if (var15 != null) {
            var14 = (int)Math.floor(w.expToStars(intOf(var15)));
         } else {
            var14 = intOf(
               Recovered_2i.jsonGet(
                  Recovered_2i.jsonObject(var6, S.d("tvHU5HEKcMqmPP6k82Ty9sk1lILd6QkF", 138807534)),
                  S.d("dJukvlQHbUVUd8E3Dj+z/83f9uLLbcn0Wd8=", 373581454),
                  S.d("mTQ=", 334706572)
               )
            );
         }

         var4.put(S.d("7YtrqrwuSBw=", -236607736), w.getPrestigeColor(var14));
         var4.put(S.d("PhKRdOZA4g33Bx3d5A9AUGX+", -136527907), var14);
         double var16 = Double.parseDouble(
            Recovered_2i.jsonGet(var13, S.d("OH3EBXRi/1gBdOAnVs9ekc5DEqapH0tqDL7HL0x3KbQj8Rf6Y5Q=", 57415440), S.d("SUQ=", -22212058))
         );
         double var18 = Double.parseDouble(
            Recovered_2i.jsonGet(var13, S.d("kB/AkZ1jI8Q0+85UJlKLJ7r4XIZNhhQOmzl5HHTXqXPea43O2+x+hg==", 742570719), S.d("OCY=", 1436686463))
         );
         if (var18 == 0.0) {
            Recovered_3g.put(
               var4,
               S.d("hDOW/evZuqdK+iyBr4/ENOe9Zsc4irXJb/0=", 1210313909),
               S.d("/54oJ8XK", 1575252493),
               S.d("THMKQiUkx++10zB2E74cDbx0Zi+L6F2TMpnOxj/UEIdm0w==", -1363790901),
               S.d("P9x2IZekeIBp/RgNHQUE21X+rqAJ0d2gewTLurULhyxYMnLd0LhQ23doCf630wgs", 977997188)
                  + (long)var16
                  + S.d("z4kFINynRxWU/MF0k/Uq6pxwK+yZvBR5gEg=", 1988209054)
            );
         }

         double var20 = var18 == 0.0 ? var16 : var16 / var18;
         double var22 = var20 < 10.0 ? round(var20, 2) : round(var20, 1);
         var4.put(S.d("CTq9yvW/zIo=", -1624602382), Recovered_3w.getFkdrColor(Recovered_3w.formatDoubleStr(var22)));
         var4.put(S.d("O0QVyqD93m5ygqfNfJ6VtOsb", 321359620), var22);
         double var24 = var14 * Math.pow(var22, 2.0);
         var4.put(S.d("ViwGnpjVwp/GbJyuGc1f2D6qWYE=", 1334673446), var24);
         double var26 = Double.parseDouble(Recovered_2i.jsonGet(var13, S.d("n5wDQd5YC76lwY00nVMOoTQxOS9kFbcTNx0=", 922571961), S.d("WN8=", 262703143)));
         double var28 = Double.parseDouble(Recovered_2i.jsonGet(var13, S.d("WuAos8ndK5srEQZYPnLlZ5bgr0+8fW5rPR0SKw==", -111909065), S.d("K2A=", 1349209504)));
         double var30 = var28 == 0.0 ? var26 : var26 / var28;
         if (var30 > 1.5) {
            Recovered_3g.put(
               var4,
               S.d("NpGziJ3zWqrvE2qv", -1130392543),
               S.d("BrSt+GrRLBU=", 88208685),
               S.d("NHSDax//DeerYHlbyIk=", -1294241914),
               S.d("k4yrfjCioGmWQQUD68QWbfyIeBzJopQi2QJRbkndOaW3kxiEIAI=", 118802401)
                  + Recovered_3w.formatDoubleStr(round(var30, 2))
                  + S.d("3N7DMA==", -1261385276)
                  + (long)var26
                  + S.d("VrLz95DfaWpmbVwOkCHZb8jz", -1397804149)
                  + (long)var28
                  + S.d("DWLKs0R9+JVuf/32cwBaTCT9MgRq8KvMj2wmvuPFngOfjJFi4IM=", -1009935661)
            );
         }

         double var32 = Double.parseDouble(Recovered_2i.jsonGet(var13, S.d("pfNQSxMmBWxAsHkdbfAovHjQr2yPvRIs", -1632795267), S.d("5pY=", 938137157)));
         double var34 = Double.parseDouble(Recovered_2i.jsonGet(var13, S.d("lfTfW9JA+FLkVWyIr8BEm54EhQP8PlpmQCiOIg==", -824813599), S.d("9Jw=", -1517030594)));
         double var36 = var34 == 0.0 ? var32 : var32 / var34;
         double var38 = var36 < 10.0 ? round(var36, 2) : round(var36, 1);
         var4.put(S.d("gVB5wRV6", 1148828899), Recovered_3w.getWlrColor(Recovered_3w.formatDoubleStr(var38)));
         double var40 = 0.0;
         JsonObject var42 = Recovered_2i.jsonObject(var13, S.d("H9ALYd1pvAFzfx3RnnalkQ==", 1432987172));
         if (var42 != null) {
            JsonObject var43 = Recovered_2i.jsonObject(var42, S.d("nTPc1NZwEtH9VPRPJQM=", 1970640956));
            if (var43 != null) {
               String var44 = S.d(
                  "SaqWm3YzD8hIEJ0gZ1/7kvD2XAVJ2j4anh77hg5u5HhD10BXPtx+Xh9dvbTL/v2tzBjRAwvJNKp4ea6cNCNXUaD7HKpdLm+UV0/G1CHfgu2ZQp3ASQX1Cc3CCEFqa4YGIFPxeBIS",
                  1776084459
               );
               String var45 = Recovered_2i.jsonGet(var43, var44, null);
               if (var45 != null) {
                  var40 = intOf(var45);
                  if (var40 < 7000.0) {
                     Recovered_3g.put(
                        var4,
                        S.d("MvB4c3JmMoz9aX4iyhTVX7eP4CuxgNuy", -1985372459),
                        S.d("QwAI8eFF", 1706355996),
                        S.d("iB1uvisdLFtcuL//Hpt/TRQE2wdM07xFkDQ=", 1955851690),
                        S.d("cktM9R69ODout73mMMO76PKWCDOb3q6im9Qzjt4YungzxX7FN68CNTbDLULb96ctYSnM6MwKKsMgSd/vVkkX2hqyt9g=", -1121188088)
                           + Recovered_3g.seconds((long)var40)
                           + S.d("PlvkLvd0tR/d2tuUdNo4r8aMEJA=", -799316972)
                     );
                  }
               }
            }
         }

         long var70 = longOf(Recovered_2i.jsonGet(var6, S.d("PMehVB1yv4ZuiKs0itflF0vA", 104838092), S.d("K5M=", -396248303)));
         long var71 = longOf(Recovered_2i.jsonGet(var6, S.d("dIHcTIkN78p2O7kAlpwUYKUioZs=", -120352242), S.d("re8=", 1388577370)));
         long var47 = longOf(Recovered_2i.jsonGet(var6, S.d("gbePafo2u/8QN7SrurMFqSTBgtM=", 559979417), S.d("+JU=", 662474044)));
         if (var47 != 0L && var70 == var47) {
            Recovered_3g.put(
               var4,
               S.d("l0RCub7OIeBiK+cEm9aTUZORNO4=", -1831916986),
               S.d("0bEKLflTRes=", 1039776908),
               S.d("dvXAZJIsMynAfORDiZ2WFPmS6eMBHA==", 1544551634),
               S.d(
                  "2FcS4O1yUfbK/VwgWv/S159On21MY9T1B9P4i+Ku8iVCAQcgLvxnbz5QGAUqij1Mzz7oWFAgCcnvBJPHcyjpnPL6VtvT3kKgK6KsgkJqJ4dKdFE/swtVRcm/lQbUHz9bXdzuVwGER8rNptcTwr+q1iNqlFAPYA==",
                  1294354486
               )
            );
         }

         var4.put(S.d("1U2bPaMh3EDYHQ==", 728473486), var70);
         var4.put(S.d("nwaSBT3w3EGKkGHN", -1713700305), var71);
         boolean var49 = var70 != 0L;
         String var50 = S.d("gBNoiSdGL/Z5eA==", -689487084);
         if (var49) {
            if (var70 - var71 > -2000L) {
               var71 = Recovered_2t.time();
               String var51 = Recovered_3l.calculateRelativeTimestamp(var70, var71);
               var50 = Recovered_3w.getSessionColor(var70, var71, var51);
            } else {
               var50 = S.d("+TyxsOfP1HElEoew+sHX8Kvg", -1221503525);
            }
         }

         if (var3) {
            var4.put(S.d("usvDeD4vggo1IKjKX74=", -1524647076), true);
            var50 = cachedSession(var70, (Long)var4.get(S.d("XtX/VXBqLThR9irW", -1338027492)), var50);
         }

         var4.put(S.d("txXBLmqmUk6eAOukIEY=", 529476591), var50);
         var4.put(S.d("kam6jhsme+BCf2Ccu2omvQQRDd4o8bvn", -714561109), var70 * -1L);
         if (var14 < 40 && var22 < 6.0 && !var49) {
            Recovered_3g.put(
               var4,
               S.d("plQ9ERB+MCpN9w==", 1186355715),
               S.d("hoy4ggG+", -1371073425),
               S.d("oSclX9iKh0043g==", 578866121),
               S.d("CEKjeUxayYWevJlDmAppgLPI95Zp+Q==", -1118589471)
                  + var14
                  + S.d("yyYpc3d0kZErpwizXz23kvCoDXzYa1nFbLKdPI+vQ5ghFQ==", -1825942475)
                  + Recovered_3w.formatDoubleStr(var22)
                  + S.d("Xrl4CWpWg9MR5fLv5MBm5JFSDeHW7mig0geI5rzOqbzK+etSj54t4WtMNeGgDAktTumGMBPRKVGlYeYXf31xkrRSDS/JR2sK+4Q=", -562389051)
            );
         }

         String var73 = Recovered_2i.jsonGet(var13, S.d("QhVkj+06lH3A0QNyqGuuMy37VYCNNzS8", -1395163902), null);
         if (var73 != null && !var73.isEmpty()) {
            String var52 = Recovered_2i.jsonGet(var13, S.d("qpOr/Lt8vYONFh4nE+H0dRnzLH2lCmXkkozruw==", -1163694653), "");
            String[] var53 = var73.split(S.d("UjQ=", -1181156152));
            String[] var54 = new String[]{
               S.d("spzNyJtx5d0=", 414703013),
               S.d("DjNYKIbLMmFBZSPXpUkLzcrgL2RtMg==", -919593640),
               S.d("LKJS7BNQs6r5en8x63JgA94dvb4XEYhnyNdi2dD3", -1147694789),
               S.d("kRmHSMc4y/YfPdcWBp62zb8HyZfcpud0VKMEyQ==", -1162332483),
               S.d("O376NDbo", -1863237058),
               S.d("gReOieuSsCXzsZCDuT7oTxaqpjeB8Wvbn4G/jZGKVgCwFTYVounfhg+rZV4HD/s/GV+stfEa1i8=", -881574515),
               S.d("U/hF01mf", 108985767),
               S.d("vXn3Z1zPpv8EH+PVwmlNwPMqGgS6G+MNENdDn4fb", 1552508797),
               S.d("sW7BUaLA+EZYHNTNSlugt+hFD64=", -1363670190),
               S.d("sFMqQ9xiW8Xp0TVlHM2sGE+vjhg=", -331995321),
               S.d("4TGSrK2VPagPnUKA", 862007277),
               S.d("f3FxjW3hzY486w==", 13814116),
               S.d("grf+i1emMoKoCxBZGVR6aPE05vhpF2NdXgPMkMXT6+IZeUOGpMcrdJub3es+yvF7A+cYL9tylB0CoUG+jN6R7g==", -390661518),
               S.d("0biLjz9OhPWsqI5G7tLpM4+cOTN9snDN", -1087578826)
            };
            int var55 = 0;

            for (int var56 = 0; var56 < Math.min(var53.length, 14); var56++) {
               if (var54[var56].equals(var53[var56])) {
                  var55++;
               }
            }

            boolean var78 = var53.length > 13
               && S.d("Zfx6RHObHZ/K4J7faKxb4yZ2yaIWZlTP", 1612358609).equals(var53[6])
               && S.d("EldKwo6eurFuxtVR48W7Pg==", 1937564291).equals(var53[13]);
            boolean var57 = var53.length > 20
               && S.d("cqx9RcHvrBbk3NyXK4Zc0BJgS62Wexy4", 266468971).equals(var53[13])
               && S.d("KmTal0/Su6y0fEqo75zvvg==", -676497029).equals(var53[20]);
            boolean var58 = var53.length > 20
               && S.d("8xC6nWXv+yoNqTan85Sviwp4Ak5A/O92", -16262006).equals(var53[19])
               && S.d("6bBuCrV7+pGUGgLxnKsD5g==", -745921631).equals(var53[20]);
            boolean var59 = var53.length > 15
               && S.d("5Q862LIdzVEgRzNkRrftRVFYSsxjyDkM", 158498816).equals(var53[14])
               && S.d("zRHGXGbbVAimUdMzk0azcg==", 1945210440).equals(var53[15]);
            boolean var60 = var53.length > 14
               && S.d("HQJ87sWKZg8+z4t4Wq7IGrQZLV7jSimR", 1308615313).equals(var53[7])
               && S.d("tyq/OImJ1t5IjNoWpl0Nhg==", 540734339).equals(var53[14]);
            boolean var61 = var78 || var57 || var58 || var59 || var60;
            int var62 = 0;

            for (String var66 : var53) {
               if (var66 == null || var66.equals(S.d("TeJ3NGO9dnI=", -1542502952))) {
                  var62++;
               }
            }

            boolean var82 = var62 >= 2;
            var4.put(S.d("jOPRxfXa43Zi10h6JMobAz6F3//HpgCLxvL63R/R", -758092605), var73);
            var4.put(S.d("EIGF8Cy+98W8o7AH9y2aHCutxo6K1mXiDk4=", 1578650300), var52);
            int var83 = -1;
            Map var84 = var2.getPlayerData(var1);
            if (var84 != null && var84.containsKey(S.d("g92X95Rz0pBAMf+iGLHQAjXp", -2075088275))) {
               try {
                  var83 = ((Number)var84.get(S.d("mu/dNYk3/pmyg0JltxNATqY1", 653927354))).intValue();
               } catch (Exception var67) {
                  var83 = -1;
               }
            }

            if (var83 != -1) {
               Recovered_1u.performKnownSniperCheck(var73, var52, var83, var4, var84, Recovered_2t::print);
            }

            if (var55 >= 7 && var61 && var82) {
               Recovered_3g.put(
                  var4,
                  S.d("ff2uJRF0LgZOP9LJfASClg==", -779389393),
                  S.d("sBWBbP04Yxc=", -642114933),
                  S.d("3aOcbSonSvYskoAhWRupXsPSvCRvLBkeSHnqOxCA", -947502616),
                  var55
                     + S.d("p5hgF/zS4hMKXdH4ZlzafiiLZboH2Qjf/w2NxBbM5psuqofgYOPhjJteegsKWzMI1aZSj+zzpGc=", 286058743)
                     + var62
                     + S.d(
                        "g44vVjx8pLu0r1UjZ6eymAWO4eHQ4Uu8sKLwbQH1ZV6NoU5UWgcVQwDNmuSLMvyj3WN5IUpOz4dqLfit4WGquiwG5yxjow+JS/DKeDgULuYyMfC3IzfgXxBM5tF5C3tT6B4mYxr/YYq7B6127Ab2Jj1VVok=",
                        -424944819
                     )
               );
            }
         }

         String var74 = parseWinstreakMode(var2.getWinstreakMode());
         String var75 = Recovered_2i.jsonGet(var13, S.d("FRRSFgSPHq01emv6/gjMeFshzokhBQzERoUTvxTVTqN9zUmuZEGCcRTRHbg=", 925900226), null);
         String var76 = Recovered_2i.jsonGet(var13, var74 + S.d("ZI6UgyR/DEW/DrvcpYt/i06S", -226640700), null);
         boolean var77 = var75 != null && intOf(var75) > 0 && var76 == null;
         int var79 = var77 ? 0 : (var76 != null ? intOf(var76) : 0);
         var4.put(S.d("6roQ63wXUhAxiPI3JBoTIbtOlTQ=", -1947057626), Recovered_3w.getWinstreakColor(String.valueOf(var79)));
         var4.put(S.d("qVs56vGSwhZuUl861/3xW8DPEz3cSnh6ygU5VQ==", 1978822143), var79);
         boolean var80 = var79 > 50;
         long var81 = var80 ? 600000L : Math.max(300, Math.min(86400, 60 * 60 * ((int)var18 / 120))) * 1000L;
         var4.put(S.d("2VAdzW46fxk/N3oBO/xsk58j", 1733067063), Recovered_2t.time() + var81);
         var2.getStatsCache().put(var1, var4);
      } catch (Exception var68) {
         Recovered_2t.log(S.d("M7HewUOGCBuFURBqtxSsfIsyEUuA3o3zV01Nt9nyhF63NNmZUxUsxsg/jyFBYQ==", 130911072) + var1 + S.d("Jsiqfw==", -1516338666) + var68);
         Recovered_2t.print(
            S.d(
               "7537ukdqfjRLhjFEZ86hzyb/v4hebn7fiVlbUx140Z9GiqwnEdgPBl990xbtLgIv6aE9Lurm4Fp5wFpMVzYSFFS3zmidiVH1cPcWgLNgBvPuY2jZnvzI3vtwaTw0ifB3DMBI3A7JD+hUE+QYkoYp5ZhqLubRNrQ54NDFAzGlPQ/xO3ZJv1zXCvGuJn+FnBiC",
               -1505728209
            )
         );
         var4.put(S.d("F17kZTFipU1bJQ==", 189581037), true);
      }

      return var4;
   }

   public static void handleRecentGames(String var0, String var1, int var2, Recovered_3x var3) {
      if (!var3.isKeylessMode() && var0 != null && !var0.isEmpty()) {
         Recovered_2t.async(
            () -> {
               Map var4 = new ConcurrentHashMap();

               try {
                  String var5 = S.d(
                        "AtFQMnHlxjoGIWBBmiaEvoaZm48xkZKoG8w2iMIjdhLTttYI4gAZU42/cRFsfH+2L9tCdwyxXy8emJUaY6K8TWAi9w5jJsh2SEbTQnW4Aw9e/QhP5sU=", 849884753
                     )
                     + var0
                     + S.d("FGMw/FD6El2eul7u", -1489052013)
                     + var1;
                  Recovered_5.HttpResult var6 = Recovered_5.get(var5, 3000);
                  if (var6.code == 200) {
                     var4 = parseRecentGames(var6.json, var1, var3);
                  } else if (var6.code == 403) {
                     var3.enableKeylessAfter403();
                  } else {
                     Recovered_2t.print(
                        S.d("mhCYi3pHVRM3/qB9cF5PKlJu+EDibUsQPH8VJ5t7ujW26O0QNby2a5Oj96yf9Uq2MeCElOEGCBqlt22tC42UyKQSnPgIWKj+wwhyrHDdJiOqSg==", -1152724305)
                           + var6.code
                           + S.d("r4e4QCoU94aE5UeiSRrnrUR5aMOcbWZhrGfJsCdYAcm/CjrkuHA/wZx3RPOV5iaTndfCR5RoszX9Fg==", 1481101114)
                     );
                     Recovered_2t.log(
                        S.d("qwNsMzcSJjUP1htEuA0khJhT2fLHXw==", 417590437)
                           + var6.code
                           + S.d("Rtd+kw4eV7baI1Akvtv69Xewjt42RS+IRj6iOj+wLp3n2Qpx7JOa6UomSssI26vYjTI=", -1112944192)
                           + var1
                     );
                     var4.put(S.d("k4Q+jMAByXdVOg==", 1002560383), true);
                  }
               } catch (Exception var7) {
                  Recovered_2t.print(
                     S.d(
                        "BiWIouLFUN0OaH1aXUL8g0pNa4rWiHZSiUFm+dEqAamySzMYLUqf4+lV7hRmvs60/ATxPoRcleU37uW8cS4PBOGIwDTrIn96GUXeXU1GzSGRW5wIn0LFWR7C1tq99fdgVjeWcd7IlpxalhbuqwVrZXYxqHEPC43FPI0P2yQwZLuy6EIEMsAxmg==",
                        516992921
                     )
                  );
                  Recovered_2t.log(
                     S.d("l8fjLKS4AVrvu9RNGGn8s2l+noj8ydXbmSm/IIqNgqFfVSBimedpNgLqi+Tv3JJcMPWr9EX8IlFkOSYeKP+7WBWj79nGQELA9m3fmA==", 958408573)
                        + var1
                        + S.d("dGu1eg==", 388727820)
                        + var7
                  );
                  var4.put(S.d("8ssB0iMYdpjocw==", 1175739323), true);
               }

               if (var3.isInOverlay(var1) && !var3.hasChangedEpoch(var2)) {
                  var3.addToOverlay(var1, var4);
               }
            }
         );
      }
   }

   public static Map<String, Object> parseRecentGames(JsonObject var0, String var1, Recovered_3x var2) {
      ConcurrentHashMap var3 = new ConcurrentHashMap();

      try {
         JsonArray var4 = Recovered_2i.jsonArray(var0, S.d("XsP33RUpjii1lQ==", 499740712));
         if (var4 == null) {
            return var3;
         }

         ArrayList var5 = new ArrayList();
         int var6 = 0;
         int var7 = 0;

         for (int var8 = 0; var8 < Math.min(3, var4.size()); var8++) {
            JsonObject var9 = var4.get(var8).getAsJsonObject();
            if (S.d("MaJxalfWUGxRtJ5Vy4U=", -371751424).equals(Recovered_2i.jsonGet(var9, S.d("X3GiCbV3Vhxuuk8+ioNZPA==", 1332368110), ""))) {
               var6++;
               if (Recovered_2i.jsonGet(var9, S.d("m/Nt2WIkkEnMNA==", -536844448), null) == null) {
                  var7++;
               }

               var5.add(longOf(Recovered_2i.jsonGet(var9, S.d("yzxvaZcrV6M=", 1146529886), S.d("Q9s=", 1725573372))));
            }
         }

         Map var23 = var2.getPlayerData(var1);
         Object var24 = var23 != null ? var23.get(S.d("q7m3x7l2RipnX0WupK/FEeJ+XINdvZc5/2M=", -1588306721)) : null;
         if (var24 == null && var23 != null) {
            var24 = var23.get(S.d("BxdoCRrmN5Bln5Dynz7PSJaJv9XEm+88ns+Dr8+AnwKTd3f/pP39P4EP", -140004318));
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
            Recovered_3g.put(
               var3,
               S.d("ELWyJqWv63cWoiK/nco=", -1596760803),
               S.d("2aJ5TqwH5Ws=", 639564470),
               S.d("zHZlckcSoKmzvuzWiRo=", -775297322),
               S.d("hRHaAmpJ4O40Bon7mJIbmMThUx0MxY8v4r7EVJDmmBJydDh/xbwgRDikEwUWjhKbqjseFlkELxCDZ+Tj284VlkKRuQESZpBOUkuLvbpkf2x799fgxSom3PqTMvw=", 88461222)
                  + Recovered_3g.seconds(Math.abs((Long)var5.get(0) - (Long)var5.get(1)))
                  + S.d("l5lvZ+3ICoO9tw==", 1947574427)
                  + Recovered_3g.seconds(Math.abs((Long)var5.get(1) - (Long)var5.get(2)))
                  + S.d("JUk21oxSqZ6jQnKgM1Z+YSaIfv6Pxkqz99Lh1A==", 1143418209)
                  + Recovered_3g.seconds(60000L)
                  + S.d("pOE=", 1366820795)
            );
            Recovered_2t.print(
               S.d("xOZAgpZI097yipb43AMgkUQhfETWkmxMFgJnHK/THdDMFyCNKUtKi0Eh0AHujtTqLwafTIoMP23o5sl6jrByK0esJmp17BgHgFs=", -327561637)
                  + var10
                  + S.d("ovcQcQGSVq9u/HNHzm8AlsOT3RZumqEH3CpzhAMCsKdFqr3rGsvaGQ==", 1141275566)
            );
         } else if (var6 == 2 && var7 == 2 && var13) {
            Recovered_3g.put(
               var3,
               S.d("JyXtwT366rgv8joVRYI=", -480907542),
               S.d("tQrzP7LlBpk=", -863158092),
               S.d("dOcmbPdQSLAcrqutsQ8=", -576695044),
               S.d("0AWD2SIsbo7PdU2CS1+SAh1SFK1oxxEsQAM2d523rTT92FWnCMDtsCxfvSAuwKCDB6Pz9AWNCocZXbrhGULYxz7lruE5ENbWQexNj5KHc8eSq8kIx5o=", -677261423)
                  + Recovered_3g.seconds(Math.abs((Long)var5.get(0) - (Long)var5.get(1)))
                  + S.d("xvM+EW7GmX7uOQLJZrhgv452lnEMT0uwlAL43g==", 1969856881)
                  + Recovered_3g.seconds(60000L)
                  + S.d("ItU=", -16859517)
            );
            Recovered_2t.print(
               S.d("sWWpXNO+9kFmf8Gakb6xpdOZ9yG1LOiG3Y2wG3XyNtdxAE65s6h20ciTlWwIiYDgWfLPlMfzd/aUw888Mhc8PiZeb7kuT3UDsic=", -264222682)
                  + var10
                  + S.d("SGdeRAtB013jkYBuaDPwsrWsZ2YAGfDjubg+cwfjpwqxIUmMUaWRiBRG/aigzQ==", -781447193)
            );
         }

         if (var23 != null && var4.size() == 0) {
            Object var26 = var23.get(S.d("Ts9Db7/4opze+sF9tSKSSsBS", 946579188));
            Object var15 = var23.get(S.d("bNnFiXEURC/SE5X7vFKBM5JF", 966118700));
            if (var26 instanceof Number && var15 instanceof Number) {
               int var28 = ((Number)var26).intValue();
               double var17 = ((Number)var15).doubleValue();
               if (var28 < 40 && var17 < 6.0) {
                  Recovered_3g.put(
                     var3,
                     S.d("+MuuQsJFdbMIWA==", -1294311126),
                     S.d("Lw4pjXda", 1979390207),
                     S.d("HfsQpUeQ5ZGP8g==", 774157389),
                     S.d("ssJzd7lQ6E6ysnAUhU6rCtF+HhCjKA==", 1374577114)
                        + var28
                        + S.d("VndubaWJliHORr2cAlWBgT1CfClXQqZim6ezemMlA3Ul7Q==", -530793436)
                        + Recovered_3w.formatDoubleStr(var17)
                        + S.d("I/8zN5DgRFJPlqlSjNkPanx9QaSgfKqDMOyCCsAsLIyUaQaY+y6GXQ9x7R0SLULPkE3E/OB/ywyTJejX4k4r5w==", 306161240)
                  );
                  Recovered_2t.print(
                     S.d("Kqlvh2GUBOEuvKYOsDWQGsrL6xH9CD6Jusf18h2cavZl3wd/Jk0ZX4v7zU332dENkWyuPqRYi+jF/xmhKhq6m5EK6UrwnW+5", 1670307678)
                        + var10
                        + S.d("1TZhf7qgnRdbwyw6tuPEgVV4x+aT4H3rcanDvOSt5ea/UzNjtQfjmg==", -1229332734)
                  );
               }
            }
         }
      } catch (Exception var22) {
         Recovered_2t.log(
            S.d("hTOL5dlWcUqwpITTCGA5e127PbuSIEOYgkjHbYN9ooAXYwl274U53lN5oHTxqfHiJfmUraLtVPwwowTG/0DevctXkav6K+XjeDjemRwCx4pANHq+CzM=", 100184908) + var22
         );
         var3.put(S.d("/eosf8J8w+dvdg==", -1005507224), true);
      }

      return var3;
   }

   private static String cachedSession(long var0, long var2, String var4) {
      if (var0 == 0L) {
         return var4;
      } else {
         return var0 - var2 > -2000L && Recovered_2t.time() - var0 < 43200000L ? var4 : S.d("HejkCLZP", -1617044343);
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
            return S.d("fJvcQ7/6ViKGq7bU0snrtHr9JIY=", 19363528);
         case 2:
            return S.d("gs3hJ+n4cZ4F+8DN7Mh+ALpzrRs=", -1591043189);
         case 3:
            return S.d("A4GoTQ++GzHJg5S7t7ODLkex6YTsoQ==", 1733697689);
         case 4:
            return S.d("T6+lRBwPNCLWUaaoS74K2SUAx+o=", -917954714);
         case 5:
            return S.d("TBT/dWoDS6f3obZS/C1+hG5n", -1098526814);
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
