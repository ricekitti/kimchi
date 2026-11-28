package com.snowy.z;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.snowy.auth.S;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class Recovered_31 {
   private Recovered_31() {
   }

   public static void handleSeraph(String var0, String var1, int var2, Recovered_3x var3) {
      if (var0 != null && !var0.isEmpty()) {
         Recovered_2t.async(
            () -> {
               Map var4 = new ConcurrentHashMap();

               try {
                  String var5 = var1;
                  if (var1.length() == 32 && !var1.contains(S.d("q/k=", -1859855940))) {
                     var5 = var1.substring(0, 8)
                        + S.d("7wk=", -1021762633)
                        + var1.substring(8, 12)
                        + S.d("VZQ=", 380855982)
                        + var1.substring(12, 16)
                        + S.d("aJE=", 1368109620)
                        + var1.substring(16, 20)
                        + S.d("PLI=", -805286361)
                        + var1.substring(20, 32);
                  }

                  String var6 = S.d(
                        "U2WoUPoQxFP2RBJTXUD1kUdlvC2K6S/1Y1QwgDC5UGCI0Ojfp7yHQDEqePT1sGBb9nz+n/u8oT9x96CZ+yD9kxJhvWV5ARhXuPlWAPFPwPR37pkRf7i0rUYemo6UKBwU",
                        -387068320
                     )
                     + var0
                     + S.d("+O0abD1dDvU=", -1606471382)
                     + var5;
                  Recovered_2t.log(S.d("NXhZXlpQvfRvtbhGGQ+2Ox4W1WIl24H6UoXehLGsS9KEq2+QkyzJ0g==", 344075626) + var6.replace(var0, S.d("ucJPLuET", 651918372)));
                  Recovered_5.HttpResult var7 = Recovered_5.get(var6, 5000);
                  int var8 = var7.code;
                  if (var8 == 200) {
                     var4 = parseSeraph(var7.json, var1);
                  } else if (var8 == 404) {
                     Recovered_2t.log(
                        S.d("QaSY4t+NupSoCj79s5KhQ1Y/vntUmqC13YDJ1EX0xtyCaZYnIdqUVWcCVboMedhc0oA9zpj+C2ABl2MvL1rV1rk7", -1160686350)
                           + var1
                           + S.d("BudPhVl4BmdL7lC8", 1630047143)
                     );
                     var4.put(S.d("Q1Mhv7lXRqbcy0Q0kqE=", 846742532), true);
                  } else if (var8 != 401 && var8 != 403) {
                     Recovered_2t.print(
                        S.d("VJMP1UWDIzKkP6iAWM39LtjrBFqLhfqapcfLsTubA0JRucKGLlHoGrVGbQyXe+ju3Q9DxYfnNwdhp6S6K9TfDbs6B68EaQ9im79JiiAzmPAcFQ==", 476198060)
                           + var8
                           + S.d("JFv1acfGxPx5rwQ9VpYEMb0oZOjSVlnwixtkzlOizjx0xbsMje09NmInBF4aFTP1HPPoqa6TUIqxhw==", 1258776146)
                     );
                     Recovered_2t.log(
                        S.d("ovLJIYdt/VtzKlwR4dp2f8drK6D3cA==", 356838423)
                           + var8
                           + S.d("bb41zADmG6tp30sGcYw2GWsFSUkfAJyVZGlgszvRPds+xkqRJ6/Oli2yuoj/Nedy", -283731463)
                           + var1
                     );
                     var4.put(S.d("iOh2RdWtdXpP9A==", -521263128), true);
                  } else {
                     Recovered_2t.print(
                        S.d(
                              "vAvue93ZnPgnewB9HpF6y3+5no9p6CVwUGD6U2de8Z7uHdsxWEiGcKar38KcsAhS0CaIqu3UoDE2NxH/I51RzhcuAJas9hrqosLCVDK/++bXwQPzZSG3NEeorqdC+c/RmICtWxAGXvv2VVMlzy1qefSvf8N4FC2TB/wP1U5Zh4Uqk298XWgQAYdGJcf0vi108D8=",
                              1878805223
                           )
                           + var8
                           + S.d("rZ0=", 1946258471)
                     );
                     Recovered_2t.log(S.d("Zc4fIY108Icrz3x6FcKteDMjQb/tUGYKfYhqt69LsS8T62doxGpy3PB8PtIjy345JvkP9ujO8SiIw8ne6OUgWOo6z2k=", 689360740) + var8);
                     var4.put(S.d("WNU+cGSUY42+oQ==", -1748563105), true);
                  }
               } catch (Exception var9) {
                  Recovered_2t.print(
                     S.d(
                        "BpmwNSjOJoTX8GIUK2cZjNdKvMXs4nSYvylLeC17hV2sh/CW2bZWROk8PaCYNto0oBeKsT+vHtbiRN0z2kXaGd2HpGqNIibPhQZnnv5Ge+5/7tK3yKGFpZLtbEjXM/nTAOn8qwjH+7QQvhR34Vlrvu14qjE/qHWmmrkMZ0dpaO9gnONp1NIzTb9Ge/1AZA==",
                        -1275687297
                     )
                  );
                  Recovered_2t.log(
                     S.d("sIPvmMjOpf1P/OX2aGxRVeNuUIzXeThdel+0+bP3BIUPbkTLnfeDmrpaBWLdoUGq89r2FnVUxs5RaXuPMbb87yH3vBown69mC1Q=", 673762882)
                        + var1
                        + S.d("R1ZLqQ==", -956034762)
                        + var9
                  );
                  var4.put(S.d("78nrXEFm+Ejhkw==", -477444159), true);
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
         Recovered_2t.log(S.d("9T8tB5BJtajtcRPw+W/eTl6NWfSnIJa+pLIRqo3I3IfwxTSQ/O6wQQ==", -405834279) + var1 + S.d("uWg2rQ==", -956756461) + var0);
         JsonArray var3 = Recovered_2i.jsonArray(var0, S.d("nxxQtclF6mU=", -210870472));
         if (var3 == null) {
            Recovered_2t.log(S.d("cF5TgZ14sERFeraBzw+73C8g0tM5QBn+ikYLCMeXQTWvX9xFj71VDiAFcJdhbtQ67Vn+ZqRynp4ZZ/ezyXgHGA==", 1850611048) + var1);
            return var2;
         }

         if (var3.size() == 0) {
            Recovered_2t.log(S.d("fGYmXKIT8Ebt49zX+uuzeIsqVbWRz8b8Q7y0ETdYqwjJVd90j8+wGDesBN9lP/yCoSJCNAIX915sKg==", -1282968092) + var1);
            return var2;
         }

         JsonObject var4 = var3.get(0).getAsJsonObject();
         String var5 = Recovered_2i.jsonGet(var4, S.d("wBSDUaRGfjNqooWGNq5qUw==", -880070815), null);
         if (var5 != null) {
            if (!var5.isEmpty()) {
               String var6 = var5.substring(0, 1).toUpperCase();
               String var7 = getClientColor(var6);
               var2.put(S.d("YWK0TZdGtcQh8B7D", -1280271836), var7);
            }
         } else {
            Recovered_2t.log(S.d("UKlW3TE282gA/xvzmPM8WjYtpb1Ag2WfJq4jSJesVTJfowp4QDVFtfdFZtavdeS3rYo+EuR9I1oSOSO952HnkvMS6RsBJv2rkIdpug==", -746676916) + var1);
         }
      } catch (Exception var8) {
         Recovered_2t.print(
            S.d(
               "y5lfoTh6RMB5kVfBhXvQGs6lHgJahmUZBwrYGupvL9z5yClhAbhwSB0gv62k5uPKbDQ8WI73DyFBuTMAMfkNY/f68Hh3YDaVhKaj+Xqe0hz2gsb2EQIVoIEQw8U3ooYqP2w1QWKysfyXGKqTrmeAit570+ZLfmGgJpjd1bBgjVkCDW3FiPxXoFen3armjjvEMDa2BjoSn2Y+/+z3QEvleEcZEk+OMIPT5BY=",
               1386317153
            )
         );
         Recovered_2t.log(
            S.d("E/jAPoTeN1Xc1eA/vS6MdvM3aBj+Z3lZL6gfkpTBFGQsaIgFCtbaLNJJNadKeHQjm4B2x6zTkvyKQUy+", 1387482385) + var1 + S.d("E3IN+w==", 472431793) + var8
         );
         Recovered_2t.log(S.d("S6Phr9ak3nnS+Od211qnkp0SY0bN+6m0cxPBjYM0//zvyA==", -1781487071) + var0);
      }

      return var2;
   }

   public static String getClientColor(String var0) {
      switch (var0) {
         case S.d("PaI=", 846768642):
            return S.d("vw9QiQ==", 1857195327) + var0;
         case S.d("tK4=", 272388989):
            return S.d("F/vkqQ==", -520497980) + var0;
         case S.d("j2A=", -2122415099):
            return S.d("1haE3A==", -680219412) + var0;
         case S.d("tWE=", -795459598):
            return S.d("UxAjCg==", 1012858974) + var0;
         default:
            return S.d("l6Byyg==", 1692141726) + var0;
      }
   }
}
