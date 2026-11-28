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
               "Ch8KYGoLOAgRvlW+X5HXEAtR6UCcZB1ZruPMdoEbmtUiWFfN79ddEYaAsIOLd5MYm+vwkeFyxQI3gUEC0Q7QBkF+XlkLp09WdN/4NrG8k+XNib67ceXYa7PrrdUH+pnNOXGSwQ3669+3MqShd5+y9C0XksFgng==",
               -901753997
            )
            + var0
         : S.d("mTRbORrcXFdAdHxfxdGuAm+3kNyy8Ul3+Boo4foeHtYHwtRRIXmO9jHN8NlyU60Aqrc4rvpjJGRTT9nIxMUrPdgvgv/JeH5LdBHlaiihUGEGRcEmtmP5nj1JSXTh5s4S", 2071683490)
            + var0;

      try {
         Recovered_5.HttpResult var3 = Recovered_5.get(var2, 3000);
         if (var3.code == 200) {
            JsonObject var4 = var3.json;
            String var5 = Recovered_2i.jsonGet(var4, S.d("gnFGUQ==", -1390271983), "");
            String var6 = Recovered_2i.jsonGet(var4, S.d("DPtNwJ/OsqQ=", -920322536), "");
            return new String[]{var5, var6};
         } else {
            Recovered_2t.log(
               S.d("S9fAuLuKewK52kgAoXEV3c0wZXuVXg==", -80175188) + var3.code + S.d("I57TDY/BPGT9SIGCEs5mC/V8nSrlXQ7PWAsW6xwhH7LsfA==", -1878322984) + var0
            );
            return new String[]{"", ""};
         }
      } catch (Exception var7) {
         Recovered_2t.print(
            S.d(
               "x7Xgcz7uqZ9nOy2xwSReyMs27UYbhe6/o6Rn9/QKl2PPZx6s6Maug3XLUjoYSEU+A8ZZUgDQjiTj0bI+o7JN4sX+m0wUExJ/lCdZLV9zlMktH8Xj1Cqmnmh85VzuytY4O/XT0OjVwCzidC0yITz6TNaOz2aiaa4OO44=",
               -330883532
            )
         );
         Recovered_2t.log(
            S.d("j3bnz+CnSt9UdI9BFWm6rIWmSSkbD3RLlCFn0fKrE6ys00SMZQFBmfV+DB0GzjBq26QHwzY4LPQoyT9I", -1630329933) + var0 + S.d("FQTUTg==", -1366523882) + var7
         );
         return new String[]{"", ""};
      }
   }

   public static String[] convertPlayerPlayerdb(String var0) {
      String var1 = S.d("wmGUNr+U8foUs65+OR1ueMJLsZBiOtGyGZH0faTOE8L8EP+jnV76Yc4w3PH+pyPERrub688EKQsJnHQkQ0z6vpAWN7PStg+8EZcXSIbwRs7KzQ==", 690033700) + var0;

      try {
         Recovered_5.HttpResult var2 = Recovered_5.get(var1, 3000);
         if (var2.code == 200) {
            JsonObject var3 = Recovered_2i.jsonObject(var2.json, S.d("rLgYvnrT1VQ=", 1527538177));
            JsonObject var4 = Recovered_2i.jsonObject(var3, S.d("9QpY3PYhG0MXnSxE", 226578569));
            String var5 = Recovered_2i.jsonGet(var4, S.d("Cs4zMOnLvsY/2cpX", -800142448), "");
            String var6 = Recovered_2i.jsonGet(var4, S.d("q63m3HX/ls++pUElvk/ICA==", 634117247), "");
            return new String[]{var5, var6};
         } else {
            Recovered_2t.log(
               S.d("i+I4Xvu0o/eL6jLd5hi4siTe9IpUkA==", 543313795) + var2.code + S.d("bUoHjGAQVzZESzZZIAFJOTTbVq4ejqJwpFMgHHsTYBpnvQ==", -1833362419) + var0
            );
            return new String[]{"", ""};
         }
      } catch (Exception var7) {
         Recovered_2t.print(
            S.d(
               "fFKJ82CDVv9k5gxVQsEDl5QLAYHXpvdfEGHUskAvVObx0PSpfRBXNQfKPuEzVvqyWAT5XuDRlRzuJG9YPtvr2OqpToobSZqbsyc7AY9iJsfMIcuk5baRc+VxLDXh9DX9QFZKMSh2nUYGq25xA2iyus/GD8R9Q8Ui1uI=",
               -942040969
            )
         );
         Recovered_2t.log(
            S.d("5sFGsGLBnEkVD/g0hsCXCvJYAC6r8K+hCcSfvdX0UDSPiDJ/Z5HHlRDhDdKNfOJr8UPs/7tLqKy66XxI", 1803846729) + var0 + S.d("E3ZkCw==", -410702534) + var7
         );
         return new String[]{"", ""};
      }
   }
}
