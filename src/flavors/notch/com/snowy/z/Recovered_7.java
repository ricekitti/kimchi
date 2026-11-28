package com.snowy.z;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.snowy.auth.S;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public final class Recovered_7 {
   private Recovered_7() {
   }

   public static Recovered_7.HttpResult get(String var0, int var1) {
      JsonObject var2 = new JsonObject();
      HttpURLConnection var3 = null;

      try {
         var3 = openConnection(var0, var1);
         int var4 = var3.getResponseCode();
         JsonObject var5 = var2;
         if (var4 == 200) {
            String var6 = readBody(var3);
            JsonElement var7 = new JsonParser().parse(var6);
            if (var7 != null && var7.isJsonObject()) {
               var5 = var7.getAsJsonObject();
            }
         }

         return new Recovered_7.HttpResult(var5, var4);
      } catch (Exception var11) {
         Recovered_3p.LOGGER.warn(S.d("tUf278TBY2mG5mh0sqlqFiJaHTrJMhz4OO4=", 2059089733) + var0 + S.d("OFA=", -1767927828), var11);
         return new Recovered_7.HttpResult(var2, 500);
      } finally {
         if (var3 != null) {
            var3.disconnect();
         }
      }
   }

   public static Recovered_7.HttpResult postJson(String var0, String var1, int var2) {
      JsonObject var3 = new JsonObject();
      HttpURLConnection var4 = null;

      try {
         var4 = openConnection(var0, var2);
         var4.setRequestMethod(S.d("vHi9IqzD494=", -1630102828));
         var4.setDoOutput(true);
         var4.setRequestProperty(S.d("hwZsRYxHNT55KIJWSkDCu8o8XYX9XJg9", 579332521), S.d("UJR2upnq8RwX0ztqYj7pJN+6Fkl/vd6g0vEdletsEn0=", 2136931832));
         byte[] var5 = var1.getBytes(StandardCharsets.UTF_8);
         var4.setFixedLengthStreamingMode(var5.length);
         OutputStream var6 = var4.getOutputStream();

         try {
            var6.write(var5);
         } finally {
            var6.close();
         }

         int var7 = var4.getResponseCode();
         String var8 = readBody(var4);
         JsonObject var9 = var3;
         if (var7 == 200) {
            JsonElement var10 = new JsonParser().parse(var8);
            if (var10 != null && var10.isJsonObject()) {
               var9 = var10.getAsJsonObject();
            }
         } else {
            Recovered_3p.LOGGER
               .warn(
                  S.d("+t1lQj5c87J4Nw==", -541593766)
                     + var0.replaceAll(S.d("d48z/DExRjl/es3K+EeTAWji", 256368700), S.d("KMSKY/cOOiAuTlJI6As=", 435401114))
                     + S.d("3X/K9JxUHu4=", 2095294135)
                     + var7
                     + S.d("RnSZFg==", -1453191672)
                     + var8
               );
         }

         return new Recovered_7.HttpResult(var9, var7);
      } catch (Exception var19) {
         Recovered_3p.LOGGER
            .warn(
               S.d("jRgc7qEu5GxcSI4R52Fqxn4zI9Gq7N+xzesAm91Ht2+a88h4", -353905889)
                  + var0.replaceAll(S.d("dSWmPnRIxUs+0uNqtiV1zDuP", 452691054), S.d("7QUaEoJlqJOwnZOoMPE=", -1273333469))
                  + S.d("oow=", 925850088),
               var19
            );
         return new Recovered_7.HttpResult(var3, 500);
      } finally {
         if (var4 != null) {
            var4.disconnect();
         }
      }
   }

   public static Recovered_7.RawResult getRaw(String var0, int var1) {
      HttpURLConnection var2 = null;

      try {
         var2 = openConnection(var0, var1);
         int var3 = var2.getResponseCode();
         String var4 = var3 == 200 ? readBody(var2) : "";
         return new Recovered_7.RawResult(var4, var3);
      } catch (Exception var9) {
         return new Recovered_7.RawResult("", 500);
      } finally {
         if (var2 != null) {
            var2.disconnect();
         }
      }
   }

   private static HttpURLConnection openConnection(String var0, int var1) throws IOException {
      HttpURLConnection var2 = (HttpURLConnection)new URL(var0).openConnection();
      var2.setRequestMethod(S.d("e40oX51I", 1706597564));
      var2.setConnectTimeout(var1);
      var2.setReadTimeout(var1);
      var2.setRequestProperty(
         S.d("ictzCHtCyQh326PVXA/o4sdfiAs=", -1657114326),
         S.d(
            "EU+DChCP7I/PdBtDIalJi/iGj/UJIpjVq+IzixX/FTbjocpn0lxSEwSRCB5n1/09S4fFAOnaGPTpczsHgAR/BuoO3sZ6RlRFr3VSyVXNwxewlH1sSq0jV26vlSKvszHg3q4nHflQ7FOYII56ZCRRw3EgLRkixgXUGhf2GtCS7os6mzZMkQpCpT/E+b3o6Jxg/Ag6rCIcJ3xe6L9Cw/klDtPdNydHhXiHHCLllYg6rOj1dtul4UMW7siUNzX4Jpbi2SNG+fB9e5Svwn3Yy9OL3SSCakMHYfUlyDvKN2Jj",
            -894544489
         )
      );
      return var2;
   }

   private static String readBody(HttpURLConnection var0) throws IOException {
      int var1 = var0.getResponseCode();
      InputStream var2 = var1 >= 400 ? var0.getErrorStream() : var0.getInputStream();
      if (var2 == null) {
         return "";
      }

      ByteArrayOutputStream var3 = new ByteArrayOutputStream();
      byte[] var4 = new byte[4096];

      int var5;
      while ((var5 = var2.read(var4)) != -1) {
         var3.write(var4, 0, var5);
      }

      var2.close();
      return new String(var3.toByteArray(), StandardCharsets.UTF_8);
   }

   public static final class HttpResult {
      public final JsonObject json;
      public final int code;

      public HttpResult(JsonObject var1, int var2) {
         this.json = var1;
         this.code = var2;
      }
   }

   public static final class RawResult {
      public final String body;
      public final int code;

      public RawResult(String var1, int var2) {
         this.body = var1;
         this.code = var2;
      }
   }
}
