package com.snowy.z;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.snowy.auth.S;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class Recovered_2u {
   private Recovered_2u() {
   }

   public static void handleAurora(String var0, String var1, int var2, Recovered_3b var3) {
      if (var0 != null && !var0.isEmpty()) {
         Recovered_36.async(
            () -> {
               Map var4 = new ConcurrentHashMap();

               try {
                  String var5 = S.d("WV2G0uJ8IqH5h+VimcoViDx/3DzFia+1QjxqG/YDC6zhbdWtkVI7/woaGe7Z+64unm0qUf4JTb6D/wcOJLgJIBWEFqznxQ17", -1386232257)
                     + var0
                     + S.d("KZdayaoLcJ8=", -1641565324)
                     + var1;
                  Recovered_36.log(S.d("PB/FtJaarEDG1nL+LPh1CbZLbQXqjlBkmY5KKO7wCa6uUye/kxvIeQ==", 668806592) + var5.replace(var0, S.d("Yv+XQEzA", 604199472)));
                  Recovered_2w.HttpResult var6 = Recovered_2w.get(var5, 5000);
                  int var7 = var6.code;
                  if (var7 == 200) {
                     var4 = parseAurora(var6.json, var1, var3);
                  } else if (var7 == 404) {
                     Recovered_36.log(
                        S.d("2khDMBFHEYKe3NeqWeG6XrK4CuATU6FKWGtxs2xJjL+5Uj5QR2E1MwiyF/1X8nRt/qdlfw==", -1227107570)
                           + var1
                           + S.d("amyjerxqPwkjhaJj", -721417323)
                     );
                     var4.put(S.d("hhcFyMHwhbbpxFyi7FI=", -1161629298), true);
                  } else if (var7 != 401 && var7 != 403) {
                     Recovered_36.print(
                        S.d("S5RCx1TVUHknRg7fIwvuS7J6EShOv3aFn+KDx4wYG8fn4uXFTX9sucUHBmY19m0lBUr677WtBlWZ2Ii7pb45YG3VeA3c1Y4sLcTvcxh9UnldXw==", -508347351)
                           + var7
                           + S.d("NPO7LLxdQwlJQiNI0sDflISa5S3a0T94hF9O1Slnogik9Hnp1GJcJ2+DnB/k1wM95zUDfOUVnlzXjw==", 541121936)
                     );
                     Recovered_36.log(
                        S.d("hY1nWZnTIpp3wivhd7xwBUgrtQX68A==", 1413507740)
                           + var7
                           + S.d("nyVTP+sL0WBYOu4MsIW2btw7spWXWjPy/OJJTcxmayUhvXuw26EuQctzAxi+7SAU", 530087642)
                           + var1
                     );
                     var4.put(S.d("6km9i55EBei0zw==", -465656261), true);
                  } else {
                     Recovered_36.print(
                        S.d(
                              "7E8xvkDgHvarGHWkEnQIBuXgxEdSAD8L+TLJBbmxukmfvq7LMiHCfb7aA+kqkbXE5PV+TIfsCV6kxBnj68DVJb+HOQTH/cBgs/wAHZQraoBCp+46ONBHPGr0MRGtRodKgRIReuqhNqkQr72UwKPLIj9nhpCELqaH5m9yKuOP+VHRsiQqqYgUaeCR7nCvOWIUqYQ=",
                              210638818
                           )
                           + var7
                           + S.d("OFk=", -1451178872)
                     );
                     Recovered_36.log(S.d("xwcAb+MJbDQFbEmIGinYKy6JajE5g2syA2XgUxyloTyIIGjJ216SkmKfUKQvtEmK/ujtTt54UyUrJMWxXvhXCfHnJ6c=", -1562702092) + var7);
                     var4.put(S.d("hVq85ehz7v0WwQ==", 415418855), true);
                  }

                  Map var8 = var3.getPlayerData(var1);
                  if (var8 != null && var8.containsKey(S.d("R7WcAx7fcnrtqT0NLoqVxAmr5LS+aoNKKa/WJw==", 1112493612))) {
                     int var9 = (Integer)var8.get(S.d("wSOdWVpaDBqRR7lG8Dfo5WsJfBiVCt03C8sLtg==", -1890167418));
                     if (var9 == 0) {
                        try {
                           String var10 = S.d(
                                 "V6haWQIMGqo0+wXifH/EUD+ZZ1FSEKFbnOCoa4KkwMJFjRtAJnLi79xGIrFEdozLBw3SE3hXzGFKJvAZZDlgkRYz7I+SzDfufjkXpu9ByzsrdhZb1o5ml6mEZYCBGDBNiBRlqA==",
                                 662472405
                              )
                              + var0
                              + S.d("gnnZ3XmvIUQpx2L5", 991830258)
                              + var1;
                           Recovered_36.log(
                              S.d("4hSVcPd2gV9joajBbefCfgwnb4foqg24Sp0PHturXIQt8SOUccA2p9WYsowpqkIgvHGZkvfTIIXxWFAZ", -81102451)
                                 + var10.replace(var0, S.d("kMGdz+er", 1859713103))
                           );
                           Recovered_2w.HttpResult var11 = Recovered_2w.get(var10, 5000);
                           if (var11.code == 200) {
                              JsonObject var12 = var11.json;
                              if (S.d("eusb/Q4ifog=", 2006378057)
                                 .equals(Recovered_3q.jsonGet(var12, S.d("8VqyglovX+BP2Twxxpw=", 543683484), S.d("q1wFxLXXjIZ6xg==", 1744181324)))) {
                                 JsonObject var13 = Recovered_3q.jsonObject(var12, S.d("oYg0UtyDKaY=", -1695278037));
                                 String var14 = var13 != null ? Recovered_3q.jsonGet(var13, S.d("0kbn7i9ORh6jp6C0s5nSYcjG", 1322116494), null) : null;
                                 if (var14 != null) {
                                    int var15 = Integer.parseInt(var14);
                                    if (var15 > 0) {
                                       var4.put(S.d("PBT6lMbGtLN2989gvf3utycmEC4=", -1090966514), Recovered_3j.getWinstreakColor(String.valueOf(var15)));
                                       var4.put(S.d("NUh7S+l+e1CclfmkUj7Md6txNRYeYWzahb0WBQ==", 215923446), var15);
                                       Recovered_36.log(
                                          S.d("uHtfGzN/ILQ2qdxGAcH+CTg69K5XwZmp9ngn7kKIIDyfEicRNlMiPi9yxpB0o1WMu6PMgXDSsUAspLcx", 898913561)
                                             + var1
                                             + S.d("/SQS/8BkGnUFgNRTIs6qT9xL21izOg==", 1848623363)
                                             + var15
                                       );
                                    }
                                 }
                              }
                           } else {
                              Recovered_36.log(
                                 S.d("LHvAP57cW3YzD1FbLCx/YDSJW7Q1qulFlKrpNVCO/ZaUbmThoBDnP2DxmQs7BtDp0YvXsm7Da5KSMXp0n6Awi7oIrREqZu9Qe+id2w==", -1360660993)
                                    + var11.code
                              );
                           }
                        } catch (Exception var16) {
                           Recovered_36.log(
                              S.d("trmyPyLELQ8CwPR7grlBDrmM4SxPEEZy6+xIYYBjIRR2yhoh84PHpiiq7/HBgvXkC1bUDVUkZ+beByJemvTQJ2TokKnNqfTr", 416575690)
                                 + var1
                                 + S.d("TS76hg==", 392436568)
                                 + var16
                           );
                        }
                     }
                  }
               } catch (Exception var17) {
                  Recovered_36.print(
                     S.d(
                        "jrRR0z/+2hEjsYyBsU+/ys0t+YFw5QqMJhcDnm8JAWLo4yaV7W4/ddPHoRjsY3v2NveetK+QxyYhD7QxqcpWz7hBx02sx5lTKuzUxLSIGslyqzPwg1u8SASthKAQPJZk+fca/1oAo2CAfe8llaMuwCfO9lkXwWIO/H8Qz+uPYZJAQdQcWsDoJU48cE/RBQ==",
                        -2071677063
                     )
                  );
                  Recovered_36.log(
                     S.d("GU4dm7dHi2yZLLG33mhpEPB1qwYgn+Pjbn4kvVRt84LOPhFSHTQxdkNL9jCtBM1Y2lNBBJiOKoA6CWUZVk9iTFMmtuTiImrOnpc=", -137915502)
                        + var1
                        + S.d("BVh3rg==", -293431616)
                        + var17
                  );
                  var4.put(S.d("iU3xy2jWq0Nr9A==", 352094232), true);
               }

               if (!var3.hasChangedEpoch(var2)) {
                  var3.addToOverlay(var1, var4);
               }
            }
         );
      }
   }

   public static Map<String, Object> parseAurora(JsonObject var0, String var1, Recovered_3b var2) {
      ConcurrentHashMap var3 = new ConcurrentHashMap();

      try {
         Recovered_36.log(S.d("xjdsuhT0w6FUFqlQjg6HGZtUq6o6+7nUz+wysbeYPbGpegMm8DB0Og==", 436044943) + var1 + S.d("7HOIjg==", 1311725485) + var0);
         JsonArray var4 = Recovered_3q.jsonArray(var0, S.d("Omx4Qt4/drY=", -203123358));
         if (var4 == null) {
            Recovered_36.log(S.d("7lEiYkawqDeFXgIcCZFZCEkOzDiXVnuJ6X41mE9TfbZLvLvmOcfyh4FqbJ3en2gIXvLyRB6nnx18OLm24OLvrA==", 1935618381) + var1);
            return var3;
         }

         if (var4.size() == 0) {
            Recovered_36.log(S.d("jQ7nYYj0s1ETZ2156FOLxmVMrgzPrfW7BWAIOooVlnKBNuty054Kw4rrOt77bqlTnbWkXgpamsjw+w==", -13628709) + var1);
            return var3;
         }

         Integer var5 = null;
         String var6 = null;
         boolean var7 = false;
         int var8 = 0;

         for (int var9 = 0; var9 < var4.size(); var9++) {
            JsonObject var10 = var4.get(var9).getAsJsonObject();
            String var11 = Recovered_3q.jsonGet(var10, S.d("wkcG5cLWysA=", 751286318), null);
            if (var11 != null) {
               String var12 = Recovered_3q.jsonGet(var10, S.d("BZ/7ltsEo/GxMNRgQYw=", -2383662), var11);
               if (var11.contains(S.d("XEOgcA==", 1838182686))) {
                  try {
                     String var13 = var11.replace(S.d("Nxvjnw==", 211599123), "").trim();
                     var5 = Integer.parseInt(var13);
                     if (var12 != null && var12.contains(S.d("ikU=", -2014634754))) {
                        try {
                           String var14 = var12.substring(var12.indexOf(S.d("8OE=", 1157190203)) + 1);
                           var14 = var14.replace(S.d("7QoAPA==", -194492785), "").trim();
                           int var15 = Integer.parseInt(var14);
                           if (var15 > 50) {
                              var7 = true;
                              var8 = Math.max(var8, var15);
                              Recovered_36.log(
                                 S.d("sJv1gyx8HWI1jmXms+FdEGiQYC9/ebcfEXQlY86OSEWCFMJCnuMVEqj2RYwnFUssCTzvZdE7WwMWxbwEWPI5BOvq", 1580961930)
                                    + var1
                                    + S.d("4m8QAyNk", -1709467525)
                                    + var15
                                    + S.d("wHOYMg==", 1033476922)
                              );
                           }
                        } catch (Exception var16) {
                           Recovered_36.log(
                              S.d(
                                    "iBCM5QZaMSquKtHTfetBBUsjrSI4GfAo2yIPbt2KFDwgx/LtSaNoqhbCYp8JDQv8pW3pnoo2D868asLEUuVY1NJYQW9tGLEHuwqai4kIlKguv1ZnJEsE4lzwNAKwsXyCK6RjSA==",
                                    1638621974
                                 )
                                 + var12
                           );
                        }
                     }
                  } catch (Exception var17) {
                     Recovered_36.log(
                        S.d("bTmConSWWLungrFUBTO15SqMccV/gpEwT0V011sdbIG4Km51RaIaqHbCP4Oo0Ga+rC1KENggkTmXG0XH4ippsVZARCF3/w==", -1382006446) + var11
                     );
                  }
               } else if (var11.toLowerCase().matches(S.d("9R7SeHTHvJYHZGHplspK6VAK+TZz+DSYhRA=", 2106857642))) {
                  var6 = var11;
               }
            }
         }

         if (var5 != null) {
            String var19 = Recovered_3j.getPingColor(String.valueOf(var5));
            var3.put(S.d("R9O6Bab4XLg=", -2099955934), var19);
            var3.put(S.d("YOXuYXOw01Eh+XEPyfNxOvCu", 37558341), var5);
            if (var7) {
               Recovered_3l.put(
                  var3,
                  S.d("6PRXEp6QZk6Ly6FfGbeH7WCz5kM=", 2030464443),
                  S.d("SuuK4xHnn9k=", 14168683),
                  S.d("Mc5u1e4XhLzZbMj0vcolOn7EC38s3A==", -365172701),
                  S.d("BuD8Qfa/g9a59g==", -1500923880)
                     + var5
                     + S.d("5+yo8qp8KLNgQ92IvgD5e/upyskpMo6Hl0gIs7bqHho=", -1197996006)
                     + var8
                     + S.d("sAw7xWT8V1CeHrfIctdXVC/DLS+mi2kiJDelAw==", 966323182)
               );
            }
         }

         if (var6 != null) {
            String var20 = Recovered_3j.getGapColor(var6);
            var3.put(S.d("nP/jA/3i", -636296537), Recovered_3j.color(var20 + var6));
            var3.put(S.d("OLqwdb6V1lvVypoIwcXvbw==", 1304831630), Recovered_3m.parseGapDays(var6));
         } else {
            var3.put(S.d("A7MNWYtU", 1907969227), S.d("yRg=", -453559707));
            var3.put(S.d("DlKGu746gh7EYUq5SQxZ7g==", -58455297), 0);
         }

         if (var5 != null) {
            Map var21 = var2.getPlayerData(var1);
            if (var21 != null
               && var21.containsKey(S.d("2K848AZSki99kr8/e6+pMuHHqtOGGWz8ZLEngSB8", -308383622))
               && var21.containsKey(S.d("FhRfQCHPOTyxIeeF/Xc6vSOTw6P7Dhtfy9Q=", 2068935288))) {
               String var22 = (String)var21.get(S.d("D2nExqbmwC5bjVcULKIP911HKkKiFZ2mH9SPgfeU", -1081858310));
               String var23 = (String)var21.get(S.d("SNlwPz0ziqA1e0yrebve7YcP7E/aaWJdQ8A=", -2117015234));
               var3.remove(S.d("l9u0JXkQxF7UOMZ2jhIhFA==", -147424358));
               Recovered_3d.performKnownSniperCheck(var22, var23, var5, var3, var21, Recovered_36::print);
            }
         }
      } catch (Exception var18) {
         Recovered_36.print(
            S.d(
               "dRdrncf7wClJAfYINEPHOTHeI3H4pUIXRhSdHeOw2OLJ/Ob/B953y4Lj19QJGoTG5AmZRy88GfIT80ZKgE4NlClDQgNMhjsWmNyYx2jOyG4CALeUUw2a1lfHxFCMKeDfUyi2ofSFAQMmw18G1hvXSgfI44cEyUDPxcnQbCcELEtHl0FMVnKBCVMO7GofVFHZwuYTRBMPMypNlu4ba3I2L0Dky4y+bFNlszI=",
               1740085914
            )
         );
         Recovered_36.log(
            S.d("bZTTHHzl2wXfeUqcqQYsSBtOilJa7/N7fl14G+TDRwIj9iF1P0eQKJaNhf3QUs8GLqRkIYZtAnwnKnEh", 820629251) + var1 + S.d("0FgdiQ==", 1432778597) + var18
         );
         Recovered_36.log(S.d("hKBF4Y0Q9YUiPwodrJAeOTfdMPNC1kw40nfuKDQaZz6tXw==", -50519064) + var0);
      }

      return var3;
   }
}
