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

final class Recovered_38 {
   private Recovered_38() {
   }

   static List<String> fetch(String var0, String var1) {
      String[] var2 = Recovered_3u.convertPlayer(var0);
      String var3 = var2 != null && var2[0] != null ? var2[0].replace(S.d("RJI=", -482458492), "") : "";
      if (var3.isEmpty()) {
         return null;
      }

      HttpURLConnection var4 = null;

      try {
         var4 = (HttpURLConnection)new URL(
               S.d("JLPXZLBfKqR6Y88qMwR9aOJJrw8cFtRQtnKIgVIIl5w+eFYX+iftLD1j1gCywsp0vWxCyIE2a4gR7MLsRwET7qW8oY+gQuNgMcRBcPL0", -1063923797) + var3
            )
            .openConnection();
         var4.setConnectTimeout(5000);
         var4.setReadTimeout(5000);
         var4.setRequestProperty(S.d("b8UdecFrs81SfeFwVGo=", -1109687780), var1);
         var4.setRequestProperty(S.d("DU1lfIHJwJ5wRBxVe4oIb/BmCpI=", 287476362), S.d("z/CUKD+t5ecg48NH", -2038819539));
         if (var4.getResponseCode() != 200) {
            return null;
         }

         JsonObject var5;
         try (InputStream var6 = var4.getInputStream()) {
            var5 = new JsonParser().parse(new InputStreamReader(var6, StandardCharsets.UTF_8)).getAsJsonObject();
         }

         JsonObject var31 = object(
            object(object(var5, S.d("WOWewy7PtzCxzw7C", -884435363)), S.d("Z7/KDKIehqbvlw==", 1231117894)), S.d("Sf26k4nHcYmyX4ARa2E=", -1763172379)
         );
         JsonElement var32 = var31 == null
            ? null
            : (
               var31.has(S.d("MO9uHzhEJJ1mVm3QaYg2fC77ZsES0o1D", -291142237))
                  ? var31.get(S.d("Qxxb9qJ3ZrbYjXWpq0v7mm+6wT2enagy", 1723089036))
                  : var31.get(S.d("VJBByY7YJyfcotreUjgP/DVsSPLT+w==", 1606342917))
            );
         if (var32 != null && !var32.isJsonNull()) {
            ArrayList var8 = new ArrayList();
            if (var32.isJsonArray()) {
               for (JsonElement var10 : var32.getAsJsonArray()) {
                  var8.add(clean(var10.isJsonNull() ? "" : var10.getAsString()));
               }
            } else {
               for (String var12 : var32.getAsString().split(S.d("TGg=", 394079473))) {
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
      return S.d("ZZxq6YX4C2I=", -1448757917).equals(var1) ? "" : var1;
   }
}
