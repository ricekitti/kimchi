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
         Recovered_3p.LOGGER.warn(S.d("y0o8ix7MnQGtOxbtYq8Qj6x1DPIHVc2H1Go=", 1883672667) + var0 + S.d("dIg=", -809150771), var11);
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
         var4.setRequestMethod(S.d("TzaM350qqsI=", -631926223));
         var4.setDoOutput(true);
         var4.setRequestProperty(S.d("JReeah5cCTGBANAyqX0HsPR2oEEGEVGA", -1729006346), S.d("trbUrT5ofULXTDfG5l9iawrRqqDFq2Qjb1S+BaLMBxA=", 458127718));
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
                  S.d("y78z7IOekFksFw==", 1441348108)
                     + var0.replaceAll(S.d("CedY/trpMysoAJJ1rbmZyXAc", 518187590), S.d("I8LoJ8bNKmYp/CdPW4Q=", -935509955))
                     + S.d("nqQar/BeGC4=", 1454383307)
                     + var7
                     + S.d("dySxpw==", 1165601605)
                     + var8
               );
         }

         return new Recovered_5.HttpResult(var9, var7);
      } catch (Exception var19) {
         Recovered_3p.LOGGER
            .warn(
               S.d("wvilKji/ltsY3K6rTmDB+hVbhXv3Wzzb6kyQKC+KnjnFXbtl", 1546321232)
                  + var0.replaceAll(S.d("BlFZHwMvQAXDzMnu0qUNwD4G", 1593917257), S.d("WFxCvttII8niUlExN0E=", -3413201))
                  + S.d("BiI=", 1266285735),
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
      var2.setRequestMethod(S.d("InB34VEL", 2001660039));
      var2.setConnectTimeout(var1);
      var2.setReadTimeout(var1);
      var2.setRequestProperty(
         S.d("rxnBic+JDe8S8P61jKQeaW5EjWs=", -906265373),
         S.d(
            "rM2ORb+elSaQDP8FSPDfyBkeiWhKd7g+FWrz+aPGGi5AvzZPc2/aqV71e0g7rJNg/nsp1sHtNQEqQ2N4ALiN2iN7sTaEgHSNC3q4M2E93sWfdQiV9ABu1Z1LIxnAFZkvWUT8YY5prZfAGRXXaJMBuiUwHRRG47ZpmSe1jE9VVNG/5nyylfjduNig8XT8embpUXgEVFrxllMl6gUGp6wzxofdSikgPXJ8L+snwWVxR3XJbcW5qQF4ExyPw1jkj0uJHu6Sak4XzVFSkgtB9mJlujSWj/6scFWDf66wzOkD",
            -1260360046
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
