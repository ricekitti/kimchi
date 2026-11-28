package com.snowy.z;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.snowy.auth.S;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class g {
   private g() {
   }

   public static void handleAurora(String var0, String var1, int var2, Recovered_41 var3) {
      if (var0 != null && !var0.isEmpty()) {
         Recovered_2s.async(
            () -> {
               Map var4 = new ConcurrentHashMap();

               try {
                  String var5 = S.d("yj65ehNDiMQabPbHGZQbCklSGL4/cvFwG6pinPt7Aa82VPPE1T1T8DR3Zab1mw/8oks1ucbMZVrT+D90XjGEzbhUZ9K3gRKo", -501361555)
                     + var0
                     + S.d("mQOcYU2RBmU=", 2078450628)
                     + var1;
                  Recovered_2s.log(S.d("KEPiGMzciHTAYJOiFWxs8k+0vxG2Ex+QrUnN+sKXkQMjhbhujG3d2w==", 404656429) + var5.replace(var0, S.d("q+mhuWA0", 1052036213)));
                  Recovered_5.HttpResult var6 = Recovered_5.get(var5, 5000);
                  int var7 = var6.code;
                  if (var7 == 200) {
                     var4 = parseAurora(var6.json, var1, var3);
                  } else if (var7 == 404) {
                     Recovered_2s.log(
                        S.d("T/ABKqxOGyyGJiEcv+fFq3s4la134prz4RN9y3/P+F/+Sh4Oq9Q+bQYXB3DEb+eKyychgQ==", -1190002126)
                           + var1
                           + S.d("gutRt/b1nm8XNXmC", 1633888620)
                     );
                     var4.put(S.d("D08m1Tha4VpQFNIZSPs=", -1868880220), true);
                  } else if (var7 != 401 && var7 != 403) {
                     Recovered_2s.print(
                        S.d("WsKtCiwUSMbjeqMLShKUODcERJd0rI+xSWO7vlSm9VYi62NxyDSXSIyn/9/OTSVHS5uZ72NkbTypIz8He67obpy2834ctniXBpdgvmaXEjeLoQ==", 1205151144)
                           + var7
                           + S.d("8PCOiRo5QadM6uLnf8JueXb2weLPHJk1ej9OOcT0SjRsCBoUYJjzNanai/k89P4aSQhF8vXV2p/nfg==", 1386293477)
                     );
                     Recovered_2s.log(
                        S.d("46CxpLufPYKHpOs+k8XFyM/kJgo1aA==", 1448286615)
                           + var7
                           + S.d("rrk5PAToaYVenPBFxQok6ATKCjRo3KUHKp1gDEItdJPLlfyi8ayOF59wGKdYsC7t", -2047594373)
                           + var1
                     );
                     var4.put(S.d("21weUscaew4Ubw==", -1850513550), true);
                  } else {
                     Recovered_2s.print(
                        S.d(
                              "CZGqOWH22EzUGMOR46yVn/ysGmDl60wq1pzS8HYzroK817TP4Atl4KYuAaievJDaYuUcGzuFlMvgT7orhybt9MbYathLFH9jAT/7JoDEnKzl/RpxwS3A/jNJgRuzCXHiFTo5fxddPE49f+fUzRQbRvN9VelEmhGE14tAQ8/RQRP0EPJCbmyOmBQOfnsEJvdXmnc=",
                              60463697
                           )
                           + var7
                           + S.d("kD4=", -390734095)
                     );
                     Recovered_2s.log(S.d("gFLW3PkMGfex7UdF0jXfdvynaQrXmAMWVvqrUg+DXDIYC5l5eZ0LEFBdurm0B18gQcAulV8LudWQ4sPaDG8mDBK4c7c=", 400519077) + var7);
                     var4.put(S.d("bEkYzu5lKVQ0Ng==", 2020522769), true);
                  }

                  Map var8 = var3.getPlayerData(var1);
                  if (var8 != null && var8.containsKey(S.d("slU5+Y2fC0AVmrJyJ6i4H5gYkpYgH2MhU2Ylog==", 451564862))) {
                     int var9 = (Integer)var8.get(S.d("PintR4TKahRDZEr0eS261Sn5+bZ1TOsu+7qZ3Q==", 401698466));
                     if (var9 == 0) {
                        try {
                           String var10 = S.d(
                                 "ZyDoE6oF4bzyptPiFgdAsLkiiCaF6yxrsT75xmzMpBe77Ur1TYGA9zHZ3/E1qdrQgLQBYvfQTVSKOaczviKugv4ebtUplBY9zF4nusGKxlcmxjakv8hbhyRl+E7288QBbCChcw==",
                                 -467870116
                              )
                              + var0
                              + S.d("L90lXAEs6qt8DhWl", -1327962568)
                              + var1;
                           Recovered_2s.log(
                              S.d("vYGWU/ZVadgBdu3jGDOQb4fwl/qy6KY5hKYaf5FSs+twfhRF+e3q5WdCRaDxlXFc/OC3tOzJ11JhFjtv", 741115373)
                                 + var10.replace(var0, S.d("StH7OfkO", -1527022174))
                           );
                           Recovered_5.HttpResult var11 = Recovered_5.get(var10, 5000);
                           if (var11.code == 200) {
                              JsonObject var12 = var11.json;
                              if (S.d("ax0m8wz9a4U=", -738415211)
                                 .equals(Recovered_2k.jsonGet(var12, S.d("Z01k2CTc3juZqGqkXuA=", -990718724), S.d("ZMZK+hFSjxMuBw==", -23689025)))) {
                                 JsonObject var13 = Recovered_2k.jsonObject(var12, S.d("VC30U54KsN8=", 1270788211));
                                 String var14 = var13 != null ? Recovered_2k.jsonGet(var13, S.d("SJIzfIE5xNC0y1KW6dSo158K", -1620607070), null) : null;
                                 if (var14 != null) {
                                    int var15 = Integer.parseInt(var14);
                                    if (var15 > 0) {
                                       var4.put(S.d("iIcVjKhyAw7PYqN6ijES6LXNs5M=", 828750933), Recovered_3w.getWinstreakColor(String.valueOf(var15)));
                                       var4.put(S.d("c/qdmYr5QLvS90u9nmKJOiEIoBGSbkAGsefvBw==", -2080230483), var15);
                                       Recovered_2s.log(
                                          S.d("H++B5hoI3MaRgqhDy2rsCo0djp7wuy8nR2hYb+zo8jcaT2yxZ/hjXbUKlWXij9BukOlxwe5bJG4FNuUb", -655715401)
                                             + var1
                                             + S.d("dXbZ401ud71aviErcXC+fcuYvxKCQg==", 128013582)
                                             + var15
                                       );
                                    }
                                 }
                              }
                           } else {
                              Recovered_2s.log(
                                 S.d("B6M5fud7Z2Np/NWfV9DsLQkZBjtAjquczKsjZgRhoQObFl7JSglKIEiMFL36xy45D5Mdc6YPPy4xXBTUjypPy4WSNyOsZYbSHY34PA==", 197792222)
                                    + var11.code
                              );
                           }
                        } catch (Exception var16) {
                           Recovered_2s.log(
                              S.d("5BxvlKLkgKI8PWFLtUaelIx2AYVNVE/wlpluQhRKL7lknjOR45wowyZIsbcgYUMQIfyyn/KqoYBzAx8UkOwvHdPkQ2c5+7tg", 1798615665)
                                 + var1
                                 + S.d("JuEdyQ==", -602614058)
                                 + var16
                           );
                        }
                     }
                  }
               } catch (Exception var17) {
                  Recovered_2s.print(
                     S.d(
                        "VNV1+XrBLHIw1ktXY7vBeRIE5lX5923pv6L1Sl6ADcwMV8C/JPsygCn0oE108XuppEAGCd/pkUP0uGYmiClyDW/UYGKbyBD1n3nwchc7xWi7pVq5RyCxzmVnwjfjKKA5NdN76U/Ij28ja72EyUYsEYVMeQPzm4s/0tOH6jFBGW/OsqxfINeii0M1h8475Q==",
                        -2059016407
                     )
                  );
                  Recovered_2s.log(
                     S.d("vH3p39T4ZMkAFGAeph7sKLSFcQK3Kji4EpZ1mNn5xeLGoyQUhmRmpXdGuszGhRPKZsFrknuYWpMOtT/CMfYcTVWySH/h6dDjeyU=", 797991377)
                        + var1
                        + S.d("QpzmwQ==", -1789028004)
                        + var17
                  );
                  var4.put(S.d("0SwBa0p678lzvg==", 221169734), true);
               }

               if (!var3.hasChangedEpoch(var2)) {
                  var3.addToOverlay(var1, var4);
               }
            }
         );
      }
   }

   public static Map<String, Object> parseAurora(JsonObject var0, String var1, Recovered_41 var2) {
      ConcurrentHashMap var3 = new ConcurrentHashMap();

      try {
         Recovered_2s.log(S.d("cxKuOvaMDQ+auzKvjRozUxhObY1rSnVxSmq3TTs93Qsllg3McML35Q==", 1902853816) + var1 + S.d("hohvFg==", 389859007) + var0);
         JsonArray var4 = Recovered_2k.jsonArray(var0, S.d("/LKroY6bj7A=", 880452853));
         if (var4 == null) {
            Recovered_2s.log(S.d("8uTXqmFrxVotmY6uhc7MLyFB89ypavN5E3AqnLup2TOSPS8qGcnqj3vd4LfxI3BzrviNZnTAFUtJqZ62zxqInA==", 56163465) + var1);
            return var3;
         }

         if (var4.size() == 0) {
            Recovered_2s.log(S.d("7ed2Iu5Dx3zGRAzq4+4pZdfjEGqyl1rIsuJieLMRpKMy5/bTAEvaxlLr6AL+n3RAZTZF7d654qrg/w==", -135544071) + var1);
            return var3;
         }

         Integer var5 = null;
         String var6 = null;
         boolean var7 = false;
         int var8 = 0;

         for (int var9 = 0; var9 < var4.size(); var9++) {
            JsonObject var10 = var4.get(var9).getAsJsonObject();
            String var11 = Recovered_2k.jsonGet(var10, S.d("TOgVlIz5slw=", 1576489565), null);
            if (var11 != null) {
               String var12 = Recovered_2k.jsonGet(var10, S.d("IP2atz3WyBwgHf2tWrs=", -1669111523), var11);
               if (var11.contains(S.d("oOz59g==", -478254764))) {
                  try {
                     String var13 = var11.replace(S.d("ltPQ1w==", 1654047038), "").trim();
                     var5 = Integer.parseInt(var13);
                     if (var12 != null && var12.contains(S.d("09g=", -433376412))) {
                        try {
                           String var14 = var12.substring(var12.indexOf(S.d("Lbk=", 1092338127)) + 1);
                           var14 = var14.replace(S.d("9h4Mjg==", 271847724), "").trim();
                           int var15 = Integer.parseInt(var14);
                           if (var15 > 50) {
                              var7 = true;
                              var8 = Math.max(var8, var15);
                              Recovered_2s.log(
                                 S.d("mOJ/ub+t/9N4SuvW2szQS57k4Hl99M8kx8sHGtT9HF39mBKux9m9MMsq3qrgIq11IpuB2cZMFjZilXmJDqeYbAgr", 1349635042)
                                    + var1
                                    + S.d("VjLL6uQS", 422947686)
                                    + var15
                                    + S.d("h/J9+w==", -2033982213)
                              );
                           }
                        } catch (Exception var16) {
                           Recovered_2s.log(
                              S.d(
                                    "wVBaWdmnzk0pJhYSQCEirKYSDC6q0faWLUvsktNHDYmLtOsQHk/ZLFk0MN+gxwh8qYlqytLDjPVb8MmbX5mySoZRaPJh47ek0G60sbc/tmmIx8zhTEuX7l3SC5d5gT4mphN38A==",
                                    -1617754802
                                 )
                                 + var12
                           );
                        }
                     }
                  } catch (Exception var17) {
                     Recovered_2s.log(
                        S.d("TMIBNuhVRiChn7ZTczsPzkK4vdS2ocmZIb2gHu2tHtEXU4VEB0Sg3OaJk65aHJPsjebHKEDF3Z+qcY4Ok8dSU0xgknKWdg==", -713023830) + var11
                     );
                  }
               } else if (var11.toLowerCase().matches(S.d("Q7PRoIAQW5i5uMr52LMu8zYBfz5TfKLGMD8=", -919556796))) {
                  var6 = var11;
               }
            }
         }

         if (var5 != null) {
            String var19 = Recovered_3w.getPingColor(String.valueOf(var5));
            var3.put(S.d("OAGlHyyMgyg=", 1058832703), var19);
            var3.put(S.d("riH63BofbFXaOLaQxX5NW+fq", -417451166), var5);
            if (var7) {
               Recovered_3h.put(
                  var3,
                  S.d("LOoUMxnWNpEUZtvG+1IRrIYv9qk=", -1219345383),
                  S.d("mAYA4QK4P8o=", 1242937843),
                  S.d("CFzgWNke0CHyuxJDXq8y92zQfEo42Q==", 734461272),
                  S.d("JfWZjDPmwjhCrg==", -1053910563)
                     + var5
                     + S.d("LAk+Cd4z8ITonbam8E+7K4VGj3jhC3RVF61zJmwdg9E=", 928660481)
                     + var8
                     + S.d("REx4MJDZD0jWy8RJqooZfHziAG/6UK1yXTTWzQ==", 447432066)
               );
            }
         }

         if (var6 != null) {
            String var20 = Recovered_3w.getGapColor(var6);
            var3.put(S.d("ljTdqd2r", -873788715), Recovered_3w.color(var20 + var6));
            var3.put(S.d("nJCuFXsAZXe73z90kDe5Xg==", -842801497), Recovered_3k.parseGapDays(var6));
         } else {
            var3.put(S.d("Ruyhatq9", 709031773), S.d("dO0=", 1836378203));
            var3.put(S.d("wEZJCq22xxqTF3mhRvIjUw==", -647055348), 0);
         }

         if (var5 != null) {
            Map var21 = var2.getPlayerData(var1);
            if (var21 != null
               && var21.containsKey(S.d("B4C8ojrC/zO59seU1Cdkuv/0yIfXbDrru5LwbV7w", 1215638525))
               && var21.containsKey(S.d("6/818MrjLoUwqb3x87K18xaJ6i4GEUYPZqk=", -802996898))) {
               String var22 = (String)var21.get(S.d("VmC2Ocl2N6UkAfZmzOUUlg5PoPNgtDr6w/LDLHA8", 1990123720));
               String var23 = (String)var21.get(S.d("wGldoCQM0/pC+JmPVBtLOQTAoyWSE/na7pE=", -364303022));
               var3.remove(S.d("Z0htZ26VGeP+StzyQoPNng==", -1835501673));
               Recovered_1u.performKnownSniperCheck(var22, var23, var5, var3, var21, Recovered_2s::print);
            }
         }
      } catch (Exception var18) {
         Recovered_2s.print(
            S.d(
               "Zf3JrfIQngj9n2henmlgTSxsd3C+Jc1noyJDlpZmkM8mP8KmLfNA1llmimLs4c9Is8hvMdCeWpRDhcYYy7zWQiMhdi6zjOa5veJjNOn1GMsrlhm1YAvfOm0UkPtpTBQzpkSUWnqhozmZCPPNeQJFarMGoqLm3m1ons0SYOAmkf8ZOPi6lXyXRJGGSePGSUeLvIlL91rngzvlNLLp3ItNI0507IdPczU4gYk=",
               -1101967933
            )
         );
         Recovered_2s.log(
            S.d("RXed21HlEmj3zBFdQH0RYsNfIp1wQDsa2dafoHSQpzekS9VMc1PIGfI6aXnpp+10Pqo3i8MsNss6ztdj", -1671321415) + var1 + S.d("SCXHDg==", -1943565979) + var18
         );
         Recovered_2s.log(S.d("hxTFT5pOUGxcsjH9pBJGVR8HC+gGw77EDIibs1kVp5mYRA==", -378234867) + var0);
      }

      return var3;
   }
}
