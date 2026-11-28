package com.snowy.z;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.snowy.auth.S;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

final class Recovered_39 {
   private Recovered_39() {
   }

   static List<String> fetch(String var0, String var1) {
      String[] var2 = Recovered_3u.convertPlayer(var0);
      String var3 = var2 != null && var2[0] != null ? var2[0].replace(S.d("zsY=", 515555986), "") : "";
      if (var3.isEmpty()) {
         return null;
      }

      HttpURLConnection var4 = null;

      try {
         var4 = (HttpURLConnection)new URL(
               S.d("sYuZudoz9IfqAHH4GNL5dRZqjAovjnSA+SD0gv5JXeIWKKgpGl7Ue7SQglUEv74T9hOwlTMVipP0wFSiqDECet25S/mAkP4BLVx9S0ZP", 1684887759) + var3
            )
            .openConnection();
         var4.setConnectTimeout(5000);
         var4.setReadTimeout(5000);
         var4.setRequestProperty(S.d("ws4YNg72ahqV5/67xHU=", 1731514243), var1);
         var4.setRequestProperty(S.d("AK6uE0aXbzdC+1nQyUF1sstOLog=", -1899272769), S.d("4vJNigMfPDFwcg==", 2012663993));
         if (var4.getResponseCode() != 200) {
            return null;
         }

         JsonObject var5;
         try (InputStream var6 = var4.getInputStream()) {
            var5 = new JsonParser().parse(new InputStreamReader(var6, StandardCharsets.UTF_8)).getAsJsonObject();
         }

         JsonObject var31 = object(
            object(object(var5, S.d("giV3r6/3ZMx7vm1J", 954964249)), S.d("czHUFHZc6J+toA==", 1985667220)), S.d("vbN5X2McLh/RfKsB7IQ=", -1496536982)
         );
         JsonElement var32 = var31 == null
            ? null
            : (
               var31.has(S.d("JWN+6YtYV9o8DdldUjZwL1zhBRV6m2AR", 1068469399))
                  ? var31.get(S.d("NirK9aNFPQbSbN6+ldkyTqNxzuTv6Y4u", 1031915504))
                  : var31.get(S.d("sqHVaR4BVn/qCz354psJ6ircdWVDdw==", 1974432253))
            );
         if (var32 != null && !var32.isJsonNull()) {
            ArrayList var8 = new ArrayList();
            if (var32.isJsonArray()) {
               for (JsonElement var10 : var32.getAsJsonArray()) {
                  var8.add(clean(var10.isJsonNull() ? "" : var10.getAsString()));
               }
            } else {
               for (String var12 : var32.getAsString().split(S.d("B3c=", -979077327))) {
                  var8.add(clean(var12));
               }
            }

            while (var8.size() < 21) {
               var8.add("");
            }

            return var8.size() > 21 ? new ArrayList<>(var8.subList(0, 21)) : var8;
         } else {
            return null;
         }
      } catch (Exception var29) {
         return null;
      } finally {
         if (var4 != null) {
            var4.disconnect();
         }
      }
   }

   private static JsonObject object(JsonObject var0, String var1) {
      return var0 != null && var0.has(var1) && var0.get(var1).isJsonObject() ? var0.getAsJsonObject(var1) : null;
   }

   private static String clean(String var0) {
      String var1 = var0 == null ? "" : var0.trim().toLowerCase(Locale.ROOT);
      return S.d("WulE7O80+wY=", -880133503).equals(var1) ? "" : var1;
   }
}
