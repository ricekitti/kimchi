package com.snowy.z;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.snowy.auth.Licensing;
import com.snowy.auth.S;
import com.snowy.auth.SnowyName;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;

public final class Recovered_3r {
   private static final Recovered_3r INSTANCE = new Recovered_3r();
   private final Map<String, Recovered_1b.Loadout> cache = new ConcurrentHashMap<>();
   private volatile String selfId;
   private volatile String key;
   private volatile String localWire = "";
   private volatile String[] nearbyIds = new String[0];
   private volatile String lastSent;
   private int cyclesSincePush;
   private Thread poller;

   public static Recovered_3r get() {
      return INSTANCE;
   }

   private Recovered_3r() {
   }

   public Recovered_1b.Loadout forPlayer(UUID var1) {
      return var1 == null ? null : this.cache.get(var1.toString().toLowerCase());
   }

   public void update(String var1, String var2, String var3, String[] var4) {
      this.selfId = var1;
      this.key = var2;
      this.localWire = var3 == null ? "" : var3;
      this.nearbyIds = var4 == null ? new String[0] : var4;
      this.start();
   }

   private synchronized void start() {
      if (this.poller == null || !this.poller.isAlive()) {
         this.poller = new Thread(new Runnable() {
            @Override
            public void run() {
               while (true) {
                  try {
                     Recovered_3r.this.poll();
                     Thread.sleep(30000L);
                  } catch (InterruptedException var4) {
                     return;
                  } catch (Throwable var5) {
                     try {
                        Thread.sleep(8000L);
                     } catch (InterruptedException var3) {
                        return;
                     }
                  }
               }
            }
         }, S.d("7GKcMH8k1fDmxspTAH85wbCh+3A702r4GfrihIU+O8o=", -1526676473));
         this.poller.setDaemon(true);
         this.poller.start();
      }
   }

   private void poll() {
      if (Licensing.ok()) {
         String var1 = this.selfId;
         String var2 = this.key;
         String var3 = this.localWire;
         if (var1 != null && var2 != null) {
            boolean var4 = !var3.equals(this.lastSent);
            if (!var4 && this.cyclesSincePush < 120) {
               this.cyclesSincePush++;
            } else {
               JsonObject var5 = new JsonObject();
               var5.addProperty(S.d("ETV9OYg9", 995767027), var2);
               var5.addProperty(S.d("bI1xznYouYw=", 1058800312), var1);
               var5.addProperty(S.d("+yIRRxkkJki3mYT/puk=", 1774851140), var3);
               JsonObject var6 = post(S.d("fs07688lYTcFI5lJ6eGGYRHV1j8=", -1862235523), var5);
               if (var6 != null && var6.has(S.d("ucp8QQ==", 1094383117))) {
                  this.lastSent = var3;
                  this.cyclesSincePush = 0;
               }
            }
         }

         String[] var12 = this.nearbyIds;
         if (var12.length != 0) {
            StringBuilder var13 = new StringBuilder();

            for (String var9 : var12) {
               if (var9 != null && !var9.equals(var1)) {
                  if (var13.length() > 0) {
                     var13.append(',');
                  }

                  var13.append(var9);
               }
            }

            if (var13.length() != 0) {
               JsonObject var15;
               try {
                  var15 = get(
                     S.d("YfFoxntC9pnO5cqiUibM1ckF3jyngJgkwZNLs2fr", -163206861) + URLEncoder.encode(var13.toString(), S.d("36JPPPcKkhISLA==", 762764712))
                  );
               } catch (Exception var11) {
                  return;
               }

               if (var15 != null) {
                  for (Entry var17 : var15.entrySet()) {
                     try {
                        String var18 = ((JsonElement)var17.getValue()).isJsonNull() ? "" : ((JsonElement)var17.getValue()).getAsString();
                        if (var18.isEmpty()) {
                           this.cache.remove(((String)var17.getKey()).toLowerCase());
                        } else {
                           this.cache.put(((String)var17.getKey()).toLowerCase(), Recovered_1b.Loadout.fromWire(var18));
                        }
                     } catch (Throwable var10) {
                     }
                  }
               }
            }
         }
      }
   }

   private static String base() {
      return SnowyName.base();
   }

   private static JsonObject get(String var0) {
      try {
         HttpURLConnection var1 = (HttpURLConnection)new URL(base() + var0).openConnection();
         var1.setRequestMethod(S.d("N9mdC5gj", 1369956505));
         var1.setConnectTimeout(8000);
         var1.setReadTimeout(8000);
         var1.setRequestProperty(S.d("yeQA8ahDFoKGM5kdRAW6DRRKcCI=", 2039457601), S.d("uiIT4YX5PUgoUDM4", 1203654218));
         return read(var1);
      } catch (Exception var2) {
         return null;
      }
   }

   private static JsonObject post(String var0, JsonObject var1) {
      try {
         HttpURLConnection var2 = (HttpURLConnection)new URL(base() + var0).openConnection();
         var2.setRequestMethod(S.d("fVLsT3ZSZUE=", -1117384477));
         var2.setConnectTimeout(8000);
         var2.setReadTimeout(8000);
         var2.setDoOutput(true);
         var2.setRequestProperty(S.d("H36tb5equLh++Nc3Bc2UVZRAsJWNq4Od", -343010978), S.d("CRN6fprJ8Jp0GIQQXJfBEWUGsoEHt5yrcNg3WNSk2L0=", -1637376912));
         var2.setRequestProperty(S.d("d5Hf0l9HAw2+c5QeuFBx875cG98=", -1099738015), S.d("/2F/O4v8Sk1zvyGl", -1240453594));
         OutputStream var3 = var2.getOutputStream();

         try {
            var3.write(var1.toString().getBytes(StandardCharsets.UTF_8));
         } finally {
            var3.close();
         }

         return read(var2);
      } catch (Exception var8) {
         return null;
      }
   }

   private static JsonObject read(HttpURLConnection var0) throws Exception {
      int var1 = var0.getResponseCode();
      InputStream var2 = var1 >= 400 ? var0.getErrorStream() : var0.getInputStream();
      if (var2 == null) {
         return null;
      }

      ByteArrayOutputStream var3 = new ByteArrayOutputStream();
      byte[] var4 = new byte[4096];

      int var5;
      try {
         while ((var5 = var2.read(var4)) != -1) {
            var3.write(var4, 0, var5);
         }
      } finally {
         var2.close();
      }

      JsonElement var9 = new JsonParser().parse(new String(var3.toByteArray(), StandardCharsets.UTF_8));
      return var9.isJsonObject() ? var9.getAsJsonObject() : null;
   }
}
