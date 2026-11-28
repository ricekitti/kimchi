package com.snowy.z;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.snowy.auth.S;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class Recovered_2z {
   private Recovered_2z() {
   }

   public static void handleSeraph(String var0, String var1, int var2, Recovered_3b var3) {
      if (var0 != null && !var0.isEmpty()) {
         Recovered_36.async(
            () -> {
               Map var4 = new ConcurrentHashMap();

               try {
                  String var5 = var1;
                  if (var1.length() == 32 && !var1.contains(S.d("AQA=", 844930069))) {
                     var5 = var1.substring(0, 8)
                        + S.d("ReY=", -217251494)
                        + var1.substring(8, 12)
                        + S.d("e1s=", 445831556)
                        + var1.substring(12, 16)
                        + S.d("LqU=", 1449173606)
                        + var1.substring(16, 20)
                        + S.d("jbg=", -1294865509)
                        + var1.substring(20, 32);
                  }

                  String var6 = S.d(
                        "EXr5jdoIXVyUPGs3Ft0VjqaqPcYWwOstJ7zAuPHoT/ZSyOx4CL4L285NMxKsiFVEfIcZIoQyXxpEw6fYyY4S0kNClPGyurCkWK22V3/jbSCpFFoDOm1WhOBMpY1Lb/mg",
                        656035282
                     )
                     + var0
                     + S.d("BvsFb+toXbA=", -1262470984)
                     + var5;
                  Recovered_36.log(
                     S.d("ruFqNaYmAkbyxfMx5Xwcc/8ttQnv2etzQd2skDarv8dhhZZofX9wxg==", -696696750) + var6.replace(var0, S.d("NpBZIVeR", -1429118388))
                  );
                  Recovered_2w.HttpResult var7 = Recovered_2w.get(var6, 5000);
                  int var8 = var7.code;
                  if (var8 == 200) {
                     var4 = parseSeraph(var7.json, var1);
                  } else if (var8 == 404) {
                     Recovered_36.log(
                        S.d("XLof5ILgYITIDon2s4T2CcQv43fwjOMzMgqmbIbztbjY263yrEp4ic7g5eWOeEDi/iCeT3P7+EuKtPlDI9O9plIx", -796294338)
                           + var1
                           + S.d("89sfrcXbu/UzgGPP", -328305222)
                     );
                     var4.put(S.d("2ruB1njwULDoma9M1MU=", 269559186), true);
                  } else if (var8 != 401 && var8 != 403) {
                     Recovered_36.print(
                        S.d("QanmMDI4wBy1ti2HIBel644GZucn2tapWegln/n6IyOEJmqE2TJHRC451G2R7X8VuiKyG7KFEW5BK2H2A86DmPaqWjo5rTqRfgU0NewrPUjjYw==", -2088276315)
                           + var8
                           + S.d("GZNo5rDe7M2TNjIegJCwEEF2UgYefrO92yDU7Io20PgHX2kEs7z8LqTvbxuocBupqUUuJ0J41PmLQQ==", -705091350)
                     );
                     Recovered_36.log(
                        S.d("6K/9SSUfcRLK/L8fCF04ojYawh3Jpw==", 646417042)
                           + var8
                           + S.d("D4NABiNv/y3a9smNpieA+T2b4LLwreVy9YJFjXkcvxdZakV2d5cpAfSepcCB9Hsi", -847512103)
                           + var1
                     );
                     var4.put(S.d("mPaBE7llhA0qOA==", -1028016753), true);
                  } else {
                     Recovered_36.print(
                        S.d(
                              "DKZItG53YmyXVA/sipxd5pD2rVNeBPEQucvd0SXNSZ0610Sa9jTENN/EvhbfTDRWGJ9bMA5iRPIrqXxjRf/QkQ6RRTleKmsFvVImROza4CPmLIQrVBh4kMiUI8jJYT/DjJoekJP1RW9hhRHwvXpZFctya5S/8FgCb3EqgzLmOQTYemnQk8GyZLJrEPeNzAiN3ds=",
                              750171212
                           )
                           + var8
                           + S.d("yYY=", 776093828)
                     );
                     Recovered_36.log(S.d("yu5FCmcpXxW4D+NPXB4IEFBf3aehEZweJBJrZr2OXYMVZ9kARwcpE4Hoi7iaKa1IzWr/rRPq66y42bQj1WrWpyKWpJU=", 1562201715) + var8);
                     var4.put(S.d("LHJ8S01leVyk0g==", 1207497932), true);
                  }
               } catch (Exception var9) {
                  Recovered_36.print(
                     S.d(
                        "ek2e8gEfNrvObxvXSXd92gXryLBPrbQzUAa5xS5OgAfkkW0zrThEFkwhFgtlcppNij6K80HFCAO8avg1c9jHg8Fk1/+lpqjzKEHnb39QXRjWlAxAvXdnhaOUcABvQfEC4rRePTozYr4mRcAmdB2n274L4Nx6s9LEtaVUlaObn9hu4ZJ6HKKOntgOfIRYpA==",
                        -646971629
                     )
                  );
                  Recovered_36.log(
                     S.d("s/Db3OSjTTS+gN4YsaB79XbRYR2Krku9OP+0rk2N5DwQH8KtxmCl9TUHvlRr33Sia67PZ9wEtuq8tsV3GvCAMxpg6+I4PqLjpGg=", -770331288)
                        + var1
                        + S.d("nsI3Zw==", 1849218012)
                        + var9
                  );
                  var4.put(S.d("b0AJ7F7h5x2XFg==", 1655841521), true);
               }

               if (!var3.hasChangedEpoch(var2)) {
                  var3.addToOverlay(var1, var4);
               }
            }
         );
      }
   }

   public static Map<String, Object> parseSeraph(JsonObject var0, String var1) {
      ConcurrentHashMap var2 = new ConcurrentHashMap();

      try {
         Recovered_36.log(S.d("hzHlYwl2szSipkxoqLct/6CWkDigqLIMV5lkE7eVqEFRSJMCVluGLg==", -1083112748) + var1 + S.d("cId3GA==", 656011217) + var0);
         JsonArray var3 = Recovered_3q.jsonArray(var0, S.d("HmbtynMGo5o=", -331730575));
         if (var3 == null) {
            Recovered_36.log(S.d("L8IKIP96SbCQbJfk29hETvEMGpBvCKzM6W5ViBKM7Wwa0P1SvePvd9CS64sIt83x3iRvty6+ItGAT/WaCL+Tbw==", -684801301) + var1);
            return var2;
         }

         if (var3.size() == 0) {
            Recovered_36.log(S.d("MGz93n3YWMpy1QsiC22969Y2jqUnWJ6mCsRPvchy/w4duxMneAOKcOtsIvHbYZJAP6KY4ZcnovRIDQ==", 1814582134) + var1);
            return var2;
         }

         JsonObject var4 = var3.get(0).getAsJsonObject();
         String var5 = Recovered_3q.jsonGet(var4, S.d("1qDBXoIQwhvBzxHclQXTZA==", -218771235), null);
         if (var5 != null) {
            if (!var5.isEmpty()) {
               String var6 = var5.substring(0, 1).toUpperCase();
               String var7 = getClientColor(var6);
               var2.put(S.d("wF6+o0nQQ36TipdE", 1947305024), var7);
            }
         } else {
            Recovered_36.log(S.d("pF46co9qEx6xGkTOcaSU+UcxMx2jrmE9Z1N0Ggl5Rrc8OpbtHft7WGTb0Fh5ZUs1qc99s4uKe435RsXiUYYQRv/eh4OWW3cCWKFGxA==", -150464226) + var1);
         }
      } catch (Exception var8) {
         Recovered_36.print(
            S.d(
               "meuZXsuL5Qwci3Ohs5/qJZA39AUAHCTQ04OHy9U0KlDJxw+pLgYzZ1b5HY0rT/OYlZvnmSVfHsVKikUa/+0hvtvG82LeM+ye+fVpw8eiDmieXLzkSVeQvpONI121Lw8B091obmlLwuSVfoHgSAnM4AzzEhiPCFZpLWQDLx7xi1UWUwlpu3hYwo45H9ngxYVLws+Xavi61PM83QNNVTJIqIUNzblqANRVy0o=",
               -106999280
            )
         );
         Recovered_36.log(
            S.d("H8rRctdE86Q1t4u/wdADPKCgaTy/6Nx3GncvSyQD5eoPRN2RgNfDs9pxm1mBDGlLBdx/TjhEF38KJZkA", -1965432777) + var1 + S.d("CDkSHg==", 1061802876) + var8
         );
         Recovered_36.log(S.d("OgsHmt090UEub8OJt9KtVA6w/DmcEbAJ/A7AS2ytX9UBQw==", 1325600066) + var0);
      }

      return var2;
   }

   public static String getClientColor(String var0) {
      switch (var0) {
         case S.d("9hc=", -306850902):
            return S.d("RrlGtg==", 1848822860) + var0;
         case S.d("UvE=", -1339004237):
            return S.d("VMBI9A==", 1318745725) + var0;
         case S.d("It8=", -1166320986):
            return S.d("nUr4Pg==", -1623724129) + var0;
         case S.d("yco=", -879035888):
            return S.d("O7yoHA==", -1986885550) + var0;
         default:
            return S.d("priDGQ==", -805488245) + var0;
      }
   }
}
