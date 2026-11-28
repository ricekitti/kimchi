package com.snowy.z;

import com.google.gson.JsonObject;
import com.snowy.auth.S;

public final class Recovered_2y {
   private Recovered_2y() {
   }

   public static String[] convertPlayer(String var0) {
      boolean var1 = var0.length() == 32 && var0.charAt(12) == '4' || var0.length() == 36 && var0.charAt(14) == '4';
      String var2 = var1
         ? S.d(
               "Qs5eWczolbxInemZZMKebhPBJvEDolbaTeLHt8jk/Fk3RCFdg4ptigyeOFGwwq/4g6geckZQr168Fm29i5QuW7AjuHLcGlToRCKSiaEg6I2s86ior/BNeZ5DtB38d26+gxql8Mtr5Vt68Ab1bBBHAs3ZxM8P+g==",
               974962059
            )
            + var0
         : S.d("lHWnZgJqoudcVcGha/+PtYYeN5GcKPUE38eMTMs1f4Rc8jwtvMYHRmmTyHbb5bkT04R5qzn1ob0zg6j9umz+v5EVTymqE1WuDXlhbXY9XIe9xQqetADhpZF7Sfe4SvZt", 862465286)
            + var0;

      try {
         Recovered_2w.HttpResult var3 = Recovered_2w.get(var2, 3000);
         if (var3.code == 200) {
            JsonObject var4 = var3.json;
            String var5 = Recovered_3q.jsonGet(var4, S.d("0IOC2A==", -90669843), "");
            String var6 = Recovered_3q.jsonGet(var4, S.d("E6aMHZHkpfM=", 104733678), "");
            return new String[]{var5, var6};
         } else {
            Recovered_36.log(
               S.d("5noigruV2vz3VHNiQZkvxpFjguBaxw==", -900686013) + var3.code + S.d("v+fOz/ADHCIp+cZ06U3zZqP8qQ2rKmDMgVVSpSN6YMy+2Q==", -1065111525) + var0
            );
            return new String[]{"", ""};
         }
      } catch (Exception var7) {
         Recovered_36.print(
            S.d(
               "pmXcVuw0J38P1Xbgd8vU+9XTWCXR2AloMHcW0yjUXHd4ruYAOb4AGoTJ3EbwAn8/4iyWA05E9VYY9xlIjGql3DE3uSlIGcwPzomrwYonMHPPKySf1KITNpn9pPv9HU2SsgkmtFowyetWLS4ySCmdZqyLzTlAZt+kg2c=",
               1220230498
            )
         );
         Recovered_36.log(
            S.d("fpJm3IpAmp8khFVd8jzISdil8DznOY8J5r0xOW4Ucs1Ir7Ea8a17i5Des7/wE8041aqb+RcpBPdmKEL6", -683584493) + var0 + S.d("3+bIUA==", 473941211) + var7
         );
         return new String[]{"", ""};
      }
   }

   public static String[] convertPlayerPlayerdb(String var0) {
      String var1 = S.d("+EcwCtpixBNrVgMKj1a8kx692n305IixM4A3H37owBEYT902aJk76ZGZ0J8G+V30rAzjDv5muPjO/0+rm9OSEId0eNDC5URvrUEoj8yX11wtvA==", -465552487) + var0;

      try {
         Recovered_2w.HttpResult var2 = Recovered_2w.get(var1, 3000);
         if (var2.code == 200) {
            JsonObject var3 = Recovered_3q.jsonObject(var2.json, S.d("2MN7rp/h3Sc=", -159239655));
            JsonObject var4 = Recovered_3q.jsonObject(var3, S.d("ZLAsjxLnIkTUxOh+", -267658825));
            String var5 = Recovered_3q.jsonGet(var4, S.d("0/YrbDIRxxRZNFS2", -1197524881), "");
            String var6 = Recovered_3q.jsonGet(var4, S.d("NcsPE0FhyUNBjqKw9Qgh8Q==", 739506440), "");
            return new String[]{var5, var6};
         } else {
            Recovered_36.log(
               S.d("dYH2synIxY8rrW4yQ3VNl4F+CYavrg==", 635771061) + var2.code + S.d("1E5NcYh4/T+blNyjRaYwXwRYbKyXk3Z8g15arxHsn6gmWg==", 140996024) + var0
            );
            return new String[]{"", ""};
         }
      } catch (Exception var7) {
         Recovered_36.print(
            S.d(
               "qScUKyN8Xypqmyh8V75onGze3ztVoHxqiI+54f6SPHOBfP7zOfsTccFrNfODNhxf4g8XoFDg8seCjKWF37Cj5Pk5zY8llFyqkAEJy5znMHd6PkBLhhRmFGnRHPOQp+XVjECISAc4HDn97wjRlgVJsbhBE9GhwgLxJYM=",
               1356970841
            )
         );
         Recovered_36.log(
            S.d("zOCUiNU56hPJHJJvg6Z0ZYpRfIzgsYhguwKC8ptLuPHreIT5NitZp2S1xoh6nDoBmrlm3PcA9pTUf2cg", 1541879826) + var0 + S.d("QeafBA==", 728510740) + var7
         );
         return new String[]{"", ""};
      }
   }
}
