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

public final class Recovered_5 {
   private Recovered_5() {
   }

   public static Recovered_5.HttpResult get(String var0, int var1) {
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

         return new Recovered_5.HttpResult(var5, var4);
      } catch (Exception var11) {
         Recovered_3p.LOGGER.warn(S.d("Px+YVM0YxUnUDaZ0wzSMkhW+JUpai0WXNng=", -168025371) + var0 + S.d("hOw=", 1450055011), var11);
         return new Recovered_5.HttpResult(var2, 500);
      } finally {
         if (var3 != null) {
            var3.disconnect();
         }
      }
   }

   public static Recovered_5.HttpResult postJson(String var0, String var1, int var2) {
      JsonObject var3 = new JsonObject();
      HttpURLConnection var4 = null;

      try {
         var4 = openConnection(var0, var2);
         var4.setRequestMethod(S.d("48Yn7znXdGg=", -1126203139));
         var4.setDoOutput(true);
         var4.setRequestProperty(S.d("JSUwJjSJ4FRu65WncNnacOec55xlgQPn", 649347738), S.d("K9/iUjPq4xWE+BGkWa8xEPv/nDCaylx3q+IrsEkp0OQ=", -1836294825));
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
                  S.d("+XDAkJLDaRKtBg==", 274068194)
                     + var0.replaceAll(S.d("m8+nOReFVwIRsK3QNi2PwOrm", 1014558865), S.d("6rRfJfjpm2pFerKO5/o=", 1849929560))
                     + S.d("oP/z28mJIf0=", 934775724)
                     + var7
                     + S.d("Ns1hKg==", 1938622683)
                     + var8
               );
         }

         return new Recovered_5.HttpResult(var9, var7);
      } catch (Exception var19) {
         Recovered_3p.LOGGER
            .warn(
               S.d("cQix2zA6eQfyiD8Oa5vkdaF5D05DRkD0BTvdtCRrHkwsZ/rX", -1387930003)
                  + var0.replaceAll(S.d("T+ibsftmh+yKskXpS2VwbwfQ", 354207065), S.d("jmvtbSUCotCC/zqKs0g=", -932403799))
                  + S.d("WyI=", 1251516763),
               var19
            );
         return new Recovered_5.HttpResult(var3, 500);
      } finally {
         if (var4 != null) {
            var4.disconnect();
         }
      }
   }

   public static Recovered_5.RawResult getRaw(String var0, int var1) {
      HttpURLConnection var2 = null;

      try {
         var2 = openConnection(var0, var1);
         int var3 = var2.getResponseCode();
         String var4 = var3 == 200 ? readBody(var2) : "";
         return new Recovered_5.RawResult(var4, var3);
      } catch (Exception var9) {
         return new Recovered_5.RawResult("", 500);
      } finally {
         if (var2 != null) {
            var2.disconnect();
         }
      }
   }

   private static HttpURLConnection openConnection(String var0, int var1) throws IOException {
      HttpURLConnection var2 = (HttpURLConnection)new URL(var0).openConnection();
      var2.setRequestMethod(S.d("tNrqYnIq", -1253502434));
      var2.setConnectTimeout(var1);
      var2.setReadTimeout(var1);
      var2.setRequestProperty(
         S.d("/7HJXwyG3fl2BPYmAXuY711NsH4=", 1216539972),
         S.d(
            "KZRKRlrnPqkvcmIIP0Me2GJQDDCO/sajuBJT1oMU/jSv7rqRN4pLdC52OH0KvjkAm7go1+XmM5nbaVS3JJ45ItQNrS86qtw6Oyj1aekWuN1ndKOZVoiwbkvLFKqxsxVGWeFD1LxhOhudm1BIJRde7iZeqliPLasLRMYwSIpaDURKFzZsVg1eRIdoGxw+CQrQPiz0XOj/TNLDpm5p4Nko2i7XQpMYIFU3BqVL6KPsXXXFzb+2e84e21HkLAXoIRzLkn0o7nRR3EFM3MKDJcjP2SMlvrvWql1UYPsmIns/",
            1678281932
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
