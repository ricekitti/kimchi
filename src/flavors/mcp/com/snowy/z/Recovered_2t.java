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

final class Recovered_2t {
   private Recovered_2t() {
   }

   static List<String> fetch(String var0, String var1) {
      String[] var2 = Recovered_2y.convertPlayer(var0);
      String var3 = var2 != null && var2[0] != null ? var2[0].replace(S.d("j9k=", 1534467259), "") : "";
      if (var3.isEmpty()) {
         return null;
      }

      HttpURLConnection var4 = null;

      try {
         var4 = (HttpURLConnection)new URL(
               S.d("FkpET64zJToijPcP0dNK87kJZZe6ecSsVpJQfNqrH0PDNt8g5hJR26CfkYhcvI/Qe/0w0pqUhqOefXgKqVHfRsRdpMdqhdaqdiLQuTa1", -825255104) + var3
            )
            .openConnection();
         var4.setConnectTimeout(5000);
         var4.setReadTimeout(5000);
         var4.setRequestProperty(S.d("GYu4b67sUwS9NtBM/eU=", 1610320141), var1);
         var4.setRequestProperty(S.d("aeUCCCx3RIYjTPJcqtGaEJQtI1k=", 606539509), S.d("DUSKCtlOA2cBRD9k", -1991266167));
         if (var4.getResponseCode() != 200) {
            return null;
         }

         JsonObject var5;
         try (InputStream var6 = var4.getInputStream()) {
            var5 = new JsonParser().parse(new InputStreamReader(var6, StandardCharsets.UTF_8)).getAsJsonObject();
         }

         JsonObject var31 = object(
            object(object(var5, S.d("AsJ0pWF30uaGPMo9", 674078792)), S.d("5YDLwxdm/Idc9A==", -1468871185)), S.d("06HPjcuytUJSHpdNpks=", 299328727)
         );
         JsonElement var32 = var31 == null
            ? null
            : (
               var31.has(S.d("cDLqh1EWZ6yAWJ/axMmAWaK377rwFS1m", -1207865356))
                  ? var31.get(S.d("/QCprWY+UQgJ2om5pyRvkZ7uuVZbWCO8", 1190629364))
                  : var31.get(S.d("B4ljp4qHqS2v/QeDbcWzOtfULGD1gQ==", -947936834))
            );
         if (var32 != null && !var32.isJsonNull()) {
            ArrayList var8 = new ArrayList();
            if (var32.isJsonArray()) {
               for (JsonElement var10 : var32.getAsJsonArray()) {
                  var8.add(clean(var10.isJsonNull() ? "" : var10.getAsString()));
               }
            } else {
               for (String var12 : var32.getAsString().split(S.d("Wh0=", 1982926304))) {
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
      return S.d("bfyBpYIXlzo=", -262312273).equals(var1) ? "" : var1;
   }
}
