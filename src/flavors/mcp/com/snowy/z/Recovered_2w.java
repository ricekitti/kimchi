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

public final class Recovered_2w {
   private Recovered_2w() {
   }

   public static Recovered_2w.HttpResult get(String var0, int var1) {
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

         return new Recovered_2w.HttpResult(var5, var4);
      } catch (Exception var11) {
         Recovered_3a.LOGGER.warn(S.d("18mn1d4xA7TkUx4u3DFxcE8ZN65U9/LdkLU=", -10751473) + var0 + S.d("N60=", 471049588), var11);
         return new Recovered_2w.HttpResult(var2, 500);
      } finally {
         if (var3 != null) {
            var3.disconnect();
         }
      }
   }

   public static Recovered_2w.HttpResult postJson(String var0, String var1, int var2) {
      JsonObject var3 = new JsonObject();
      HttpURLConnection var4 = null;

      try {
         var4 = openConnection(var0, var2);
         var4.setRequestMethod(S.d("rWgUMKWhNy4=", -1949404876));
         var4.setDoOutput(true);
         var4.setRequestProperty(S.d("o/DRd74Bl7yNta3UJNzwUEckd4lK/ui9", 649792877), S.d("j9NoNM2JojvKStaopn0oGKN5ywMZ+NKEduSGo3fAUD4=", 175879549));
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
            Recovered_3a.LOGGER
               .warn(
                  S.d("U1Sa0DS/8/hr5w==", 1714153192)
                     + var0.replaceAll(S.d("Zot6W9fashu98ZLR3HFuXt/0", 832527606), S.d("d0nqd7pqUc+1K+vzRA4=", -1744781211))
                     + S.d("KOlvyGclwDs=", -117536112)
                     + var7
                     + S.d("MD7AqQ==", -1970717591)
                     + var8
               );
         }

         return new Recovered_2w.HttpResult(var9, var7);
      } catch (Exception var19) {
         Recovered_3a.LOGGER
            .warn(
               S.d("lQDX1SHR4DnBLVKudg83GtBuhnFXxy78bC/e69LZ4UUFO/ma", 559449134)
                  + var0.replaceAll(S.d("CYS4GCWIix7573e6xyUOT1mZ", -1549408348), S.d("PrbMzXOSblRqVCg+zl0=", 1583332145))
                  + S.d("Vcs=", 800883049),
               var19
            );
         return new Recovered_2w.HttpResult(var3, 500);
      } finally {
         if (var4 != null) {
            var4.disconnect();
         }
      }
   }

   public static Recovered_2w.RawResult getRaw(String var0, int var1) {
      HttpURLConnection var2 = null;

      try {
         var2 = openConnection(var0, var1);
         int var3 = var2.getResponseCode();
         String var4 = var3 == 200 ? readBody(var2) : "";
         return new Recovered_2w.RawResult(var4, var3);
      } catch (Exception var9) {
         return new Recovered_2w.RawResult("", 500);
      } finally {
         if (var2 != null) {
            var2.disconnect();
         }
      }
   }

   private static HttpURLConnection openConnection(String var0, int var1) throws IOException {
      HttpURLConnection var2 = (HttpURLConnection)new URL(var0).openConnection();
      var2.setRequestMethod(S.d("Qt7KIBks", -969940683));
      var2.setConnectTimeout(var1);
      var2.setReadTimeout(var1);
      var2.setRequestProperty(
         S.d("bNVReagEUHX4oaqjOZ+HTiTISpI=", 1527413513),
         S.d(
            "vplZxRsiEDd3qSzj877eLEZ2l3qVbOiHEnXe7Gsv4tzDBPAoIDPq+OxCauoO+PVVrppygN9gaFulD14vlvQIrf0HLCsaNdPZxVARfzJB8ByDBpXYUxnFUlB0QbZQmkWbFsLWyWOc8s4+/05I5GVr5FhhCaAnOjhaVaq5kdViKYdpgvQZJVNIRbSH3gO8oPYJRxEivyTv1bSS1WizYgWCWEUoctwrIzyswmcoixPEoBlqbkRurlpLzTkWSyE07qz/fUBx2Vs/LILFvFQ2a1BLnPs+2qnBwwf3T+9QWy7r",
            -1444419857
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
