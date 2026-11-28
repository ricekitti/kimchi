package com.snowy.z;

import com.google.gson.JsonObject;
import com.snowy.auth.S;

public final class Recovered_3u {
   private Recovered_3u() {
   }

   public static String[] convertPlayer(String var0) {
      boolean var1 = var0.length() == 32 && var0.charAt(12) == '4' || var0.length() == 36 && var0.charAt(14) == '4';
      String var2 = var1
         ? S.d(
               "tBrRf24v9WQbUhaFjn4plBarCTDaOAJrATX8BESAWsKCyhp1u7sxoN1QGHf3xRSCCmlBJQVxgZ3MxO+Fa6iXiOmu4z17WPvRYq9iLHh+M9g+jyK5vfKXH7Dw2xlYPVxEhQ7xDOAZh/AlscMOnVOvC3e5p/kRUA==",
               -630485745
            )
            + var0
         : S.d("7hrZ3GJzU5WQ27CLz8sL0epUlTlpVm4BvJRoEjON58R9h9D88stLu39kKGKWFUcDIP4LW5seGWCPjhM33KK+FpJ1wRCsj5Hu8NfttMiHm8Ei4AnTs7oppk7DQl3F3l1L", -547347727)
            + var0;

      try {
         Recovered_7.HttpResult var3 = Recovered_7.get(var2, 3000);
         if (var3.code == 200) {
            JsonObject var4 = var3.json;
            String var5 = Recovered_2i.jsonGet(var4, S.d("fvyMPw==", -819651673), "");
            String var6 = Recovered_2i.jsonGet(var4, S.d("8+JbOahOtJk=", -1430738753), "");
            return new String[]{var5, var6};
         } else {
            Recovered_2s.log(
               S.d("aHfQaVq63tvmBf8G06IB/j3si/0THA==", -433677633) + var3.code + S.d("C5+QjhOOLdoVQ3eA87rtWmhZq8+MVyJq/za2Wy2BTaslug==", 894214134) + var0
            );
            return new String[]{"", ""};
         }
      } catch (Exception var7) {
         Recovered_2s.print(
            S.d(
               "6M1oZlj6Lc6TdyXcCAsfZtVrGOFjG2iyWlPqljZwTET3ZFhAxugyWsZ5rOiOYieBNGCfHscSlwY2qRScvKZv4vbUlllkSQyqbUkuDvNXEc9iyrXrE8LhUrlrhAzhNjDNDA5yWWqwH3UJE3xHADWKqBaJUdrMcMN1QIU=",
               -416262038
            )
         );
         Recovered_2s.log(
            S.d("SZb/a2ptAgkRDdA7i10gPetjuphwKrlcKey9N+mINFmkcOhf93anQLKS/wm58z8PMfdbXNZth9f16Ihv", 1284353502) + var0 + S.d("Y7z5Gw==", 1482469517) + var7
         );
         return new String[]{"", ""};
      }
   }

   public static String[] convertPlayerPlayerdb(String var0) {
      String var1 = S.d("pwVLMP9bem4uKCoroFYwO7Ml1eHhRQ9/FCKKXqm61OJo9pKGLCosX8KhC61NarbNbdN9N4jH6pDhpyy6XHAajVBRpyW+L2YswRHn3Q8TO4IotQ==", -182363271) + var0;

      try {
         Recovered_7.HttpResult var2 = Recovered_7.get(var1, 3000);
         if (var2.code == 200) {
            JsonObject var3 = Recovered_2i.jsonObject(var2.json, S.d("k3v7p5uvTtE=", -1162900671));
            JsonObject var4 = Recovered_2i.jsonObject(var3, S.d("Es8lbc9wR6GDIxFQ", 1649695394));
            String var5 = Recovered_2i.jsonGet(var4, S.d("P2KUsd8rrTcUqmcS", -1137920764), "");
            String var6 = Recovered_2i.jsonGet(var4, S.d("b54K59NfYhksaSkghIAc0A==", 493952070), "");
            return new String[]{var5, var6};
         } else {
            Recovered_2s.log(
               S.d("MlpzqNlShdXyJV/wMP1SOcZpBZ1Bqw==", 2040542361) + var2.code + S.d("x0QOSV/iKOGpYyDMcSr8GfLE+eeN7p+hY00SVjmLQlt7Lw==", -1344429091) + var0
            );
            return new String[]{"", ""};
         }
      } catch (Exception var7) {
         Recovered_2s.print(
            S.d(
               "6HpJqWdfAu+6S6cHsxqJZEx37Msef9G2zMprgyWzjUGnupwC693Zfk/ElJUL5XwRdc1XhOHgVUXPMLp+SXnvB1vJllJkMggCEmUnoU+1MIm1XgeHTbseRQxVc/ry9mSMogz7Q3Ps6Bn0TOjKJDI1dg78FqYL3GB8F94=",
               1177557905
            )
         );
         Recovered_2s.log(
            S.d("GEOyyAhR4FeSVfL8t8+XgjhoGCsBdYoO6mfE4qNBYirZecBmVjg4/woPJ2ioBwa+3XZaPlrVXap/BNzH", 1706427534) + var0 + S.d("qvzvIg==", -700683836) + var7
         );
         return new String[]{"", ""};
      }
   }
}
