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
      String var3 = var2 != null && var2[0] != null ? var2[0].replace(S.d("xFM=", -1933580155), "") : "";
      if (var3.isEmpty()) {
         return null;
      }

      HttpURLConnection var4 = null;

      try {
         var4 = (HttpURLConnection)new URL(
               S.d("jmiVCKhjhlfkcHtPmS/nUGfhGG8tFivFIK1+LsrgOALytPeDdrXt/90PtgsRIxajKdE+5RL9KaPkS0x2znD+NvajaibCqZddKKCb2fMS", -695178056) + var3
            )
            .openConnection();
         var4.setConnectTimeout(5000);
         var4.setReadTimeout(5000);
         var4.setRequestProperty(S.d("N0PdhgNj3MTs1IMbjSw=", -789945396), var1);
         var4.setRequestProperty(S.d("oAgAbKkx1qxmCe4EK4MFIdCCR30=", 151969162), S.d("VWPWb021g44vAw==", -394780316));
         if (var4.getResponseCode() != 200) {
            return null;
         }

         JsonObject var5;
         try (InputStream var6 = var4.getInputStream()) {
            var5 = new JsonParser().parse(new InputStreamReader(var6, StandardCharsets.UTF_8)).getAsJsonObject();
         }

         JsonObject var31 = object(
            object(object(var5, S.d("y4v8V/QdQu4pDm1W", 1048121421)), S.d("vp+5k0vwJbveWg==", 1220672721)), S.d("aL4t82jJahSx3/2CIP8=", 610984323)
         );
         JsonElement var32 = var31 == null
            ? null
            : (
               var31.has(S.d("4fTTgsNwEFIC72W6Q1I0ahYKMDC0QRLP", 1826418721))
                  ? var31.get(S.d("MulDh3RcWNui+ra1mtU7CSvIBG+de1oP", 842848547))
                  : var31.get(S.d("HAkxpBYBnJewSNOEunEk+XfQsmZmVQ==", -1904790389))
            );
         if (var32 != null && !var32.isJsonNull()) {
            ArrayList var8 = new ArrayList();
            if (var32.isJsonArray()) {
               for (JsonElement var10 : var32.getAsJsonArray()) {
                  var8.add(clean(var10.isJsonNull() ? "" : var10.getAsString()));
               }
            } else {
               for (String var12 : var32.getAsString().split(S.d("o6c=", -748301804))) {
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
      return S.d("HUSQclgwPUA=", 681386967).equals(var1) ? "" : var1;
   }
}
