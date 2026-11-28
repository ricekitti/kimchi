package com.snowy.z;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.snowy.auth.S;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class Recovered_30 {
   private Recovered_30() {
   }

   public static void handleSeraph(String var0, String var1, int var2, Recovered_3y var3) {
      if (var0 != null && !var0.isEmpty()) {
         Recovered_2s.async(
            () -> {
               Map var4 = new ConcurrentHashMap();

               try {
                  String var5 = var1;
                  if (var1.length() == 32 && !var1.contains(S.d("dxU=", 2125704917))) {
                     var5 = var1.substring(0, 8)
                        + S.d("ls4=", 601930090)
                        + var1.substring(8, 12)
                        + S.d("p+c=", -849699133)
                        + var1.substring(12, 16)
                        + S.d("ZLM=", 1836677575)
                        + var1.substring(16, 20)
                        + S.d("YiU=", 1736974874)
                        + var1.substring(20, 32);
                  }

                  String var6 = S.d(
                        "pv/hyUuZyxMZzHSqZJZvEdHLqfuc/f0FU9aNK7c32Y59bdP4wgdgwt3gOjee4veKxipFSg0W3+Cf+H+MRsm1vXDBe67Cw4NFzI2XG2hK9kQG6Uopuv26gdJVopjrRJT4",
                        -1605117165
                     )
                     + var0
                     + S.d("SJA9BFwbDVQ=", 309333960)
                     + var5;
                  Recovered_2s.log(S.d("pCCbrZ0MadqD915SRxwhAZqYWM4m+EP+m/Ufs/J2kh6uA9VWUiHu+Q==", 353766983) + var6.replace(var0, S.d("M5ZRZbhC", 566823458)));
                  Recovered_7.HttpResult var7 = Recovered_7.get(var6, 5000);
                  int var8 = var7.code;
                  if (var8 == 200) {
                     var4 = parseSeraph(var7.json, var1);
                  } else if (var8 == 404) {
                     Recovered_2s.log(
                        S.d("Jj22ZQI1LfJYd6sstEe3nWHT5Syx5kWwbwckvQk0SZe07GtUaSLlFVtENAk6FQ/J6or+uMrXLaB1uQFhKGI9Yhna", 972975735)
                           + var1
                           + S.d("ayNmUXesbyDI63uk", -2071678140)
                     );
                     var4.put(S.d("GETOr6HMqxPq0D0+LKA=", 603387697), true);
                  } else if (var8 != 401 && var8 != 403) {
                     Recovered_2s.print(
                        S.d("+ARx86hdGm96HixoI9j3wJdNlcixPDv9oX15Lk95Cg5+g+mlLSjGo8qf5alolBRfyheaHrUkt8Y5WyQs++TmLs/EkIHB/CkuEEAzGL3nBIBScg==", -1514844564)
                           + var8
                           + S.d("pl67XSyJC0sCRA+5dlt8muQUda6XrBcuOaC0cL6KC4CDN+zsMqlsXQhYZ37Ib6soYPHc6fLJMk373w==", 1482443199)
                     );
                     Recovered_2s.log(
                        S.d("vvRGzPx5008d+426/FHThhlkcWUE/Q==", -612164769)
                           + var8
                           + S.d("CV7kdG4o4c1L2418pKVlfGs38jnbETsgLUlhKpJ/30G/KFW3px3iEDvuHcm/4/z/", 417712143)
                           + var1
                     );
                     var4.put(S.d("TE1I0PR2ISMONQ==", -380920981), true);
                  } else {
                     Recovered_2s.print(
                        S.d(
                              "GeZfbwgH8qCTFK45YvZ7UAy8h3etwzmsGsVE5USkxtw3AGaaa4rbytz07rgNQROTNQcszUFZ1bohP/J2n+nxSZOFbFlR1dKzxBT+AleVC66ysn9tR+HPu0l7s/jkCcxUvCKI4YqNnqoNLn1Pw6QJ+S+/IC/qca8ErH8Lg3/qAmdYknZ4P5MC7o87ixhJGLkCcY0=",
                              1272236673
                           )
                           + var8
                           + S.d("NN8=", 1630328535)
                     );
                     Recovered_2s.log(S.d("VhpwVkqIEsGvTYX0iv4v0gguPLdWFobUp/POBKJhSYCJI1xbAI6pTIr9RH892sJjXVkTPcOy+HspOUow3o5fg7HFKjo=", -2001291917) + var8);
                     var4.put(S.d("XqUHUenfudXt9g==", -1035018031), true);
                  }
               } catch (Exception var9) {
                  Recovered_2s.print(
                     S.d(
                        "A/Z1YTDSx7s7l7aFn7OFcgn4FFQ0jN96SdrlBouhcWWWAXC/Abq0oy6+5wfyyYUQRRp3zKuxg/acDmABRafWMtE9zAAAbTnBc+n11CwaJRsV1IQRBMysl45oHhwJ5Y23e14YTLzi2PPXM4JwlzB8s6ms+oI/OXtRFuA6F1ONsARkO+D/McsmE8Z3o/YQIA==",
                        -1165623889
                     )
                  );
                  Recovered_2s.log(
                     S.d("3DEwEDAuLTDOLaHfGEeHI9DtIV+TqqvvRz6fQUfVclr73HkqLSchv0rRiJLxVeO77Zyjs6Uhgj58PZrfoC0rhc7cqeIsninpyuU=", -2116028743)
                        + var1
                        + S.d("kF771A==", 591496108)
                        + var9
                  );
                  var4.put(S.d("JK9l/goUzSWu4A==", 865426252), true);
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
         Recovered_2s.log(S.d("danrV01t9gT6BX3rGJFVIiWwN0PSCziiodXeiZuxlSZXCbzzLIESVw==", 247790056) + var1 + S.d("XzB4Ng==", -41937942) + var0);
         JsonArray var3 = Recovered_2i.jsonArray(var0, S.d("FkOqqNdYygI=", 1974709930));
         if (var3 == null) {
            Recovered_2s.log(S.d("Y//fjcexB/YldA3ZEzOnZCPtVlCahx7xdtJlgzMIr2ReWMeZfxYDafKtw55tP71L3Jlj5VS1G8Ci17+2ZGJJBg==", 1065936918) + var1);
            return var2;
         }

         if (var3.size() == 0) {
            Recovered_2s.log(S.d("P0tsPw9EekA4YJghv14baT33mfk89hGH3zTz4W/+71kJjJAxjpUbq8PCoZUJ3ySjblJWBdIEhekziw==", 1910267259) + var1);
            return var2;
         }

         JsonObject var4 = var3.get(0).getAsJsonObject();
         String var5 = Recovered_2i.jsonGet(var4, S.d("uhM0sadeV0svC9bA1L2RRg==", 897261076), null);
         if (var5 != null) {
            if (!var5.isEmpty()) {
               String var6 = var5.substring(0, 1).toUpperCase();
               String var7 = getClientColor(var6);
               var2.put(S.d("is/47o4py8Mc/Bsf", 1944378624), var7);
            }
         } else {
            Recovered_2s.log(S.d("sZHtv/ovmqgHj2yAVh9uNAMJF0DiInsHuh4a/+G2CPEGOPd97uKqUBD9N7bCzm2tSCy3aYCnADwZ+8lN3EStcyax917qJIv7xpwecw==", 1042355724) + var1);
         }
      } catch (Exception var8) {
         Recovered_2s.print(
            S.d(
               "NYgeSG3MRCNVkPTmFlES5IQ+/dTNz8WrrAyCCxdZ2ZNk5FcJkHLMUDm4cwACKFtHoi+KCaTKlA4bCDyM68DoUz4WpDqj7KhH/cgaxy49n91cyGmgpZXqQZpacMUhs4ZEgyLeoqqFzEx+N20EU+wNkkxCEW75jLg8JhsYpPueiQ+bvXkyxYj3sgrBPNVBSRzgBfO8i13aZLDyR2w3epCr1mJyGEAl1QH9pOQ=",
               424849602
            )
         );
         Recovered_2s.log(
            S.d("axgZPcEoSdh8fV4YhNOnGaLdL/sb+E+riOGDXC3gbMfrcpyOloZD1R7B0waWqcMir18l7cnPfy5yNNyE", 396169807) + var1 + S.d("4v49fw==", 1941142656) + var8
         );
         Recovered_2s.log(S.d("cJsZzmQMt2hbBR6ls/nWzap7OBK/0VuCJZD+SxXo3seb2A==", 1887315739) + var0);
      }

      return var2;
   }

   public static String getClientColor(String var0) {
      switch (var0) {
         case S.d("FGY=", 2073159949):
            return S.d("i3ePwQ==", -1391212051) + var0;
         case S.d("4Sk=", 1449144544):
            return S.d("Y+gkWA==", 1057113320) + var0;
         case S.d("Dsc=", 403951038):
            return S.d("5Ie52A==", -73651160) + var0;
         case S.d("qNg=", -424498922):
            return S.d("wEYcKQ==", 162115129) + var0;
         default:
            return S.d("DTuHIQ==", 800301303) + var0;
      }
   }
}
