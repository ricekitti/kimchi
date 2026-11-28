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

public final class Recovered_2f {
   private static final Recovered_2f INSTANCE = new Recovered_2f();
   private final Map<String, Recovered_2e.Loadout> cache = new ConcurrentHashMap<>();
   private volatile String selfId;
   private volatile String key;
   private volatile String localWire = "";
   private volatile String[] nearbyIds = new String[0];
   private volatile String lastSent;
   private int cyclesSincePush;
   private Thread poller;

   public static Recovered_2f get() {
      return INSTANCE;
   }

   private Recovered_2f() {
   }

   public Recovered_2e.Loadout forPlayer(UUID var1) {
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
                     Recovered_2f.this.poll();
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
         }, S.d("iY+1Y0HXapoowTKCW51VjzH8K14HQiTmCa26SFdzg0k=", 2024626649));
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
               var5.addProperty(S.d("IYXwL/Yj", 924073721), var2);
               var5.addProperty(S.d("ViqSPOhoEdA=", -1666875553), var1);
               var5.addProperty(S.d("RXjnL/J3zxdxfw14NX8=", -78138507), var3);
               JsonObject var6 = post(S.d("1yDYWV7OxrVKEpsjCupeMlHtsHM=", 1792300748), var5);
               if (var6 != null && var6.has(S.d("axpxKw==", -742758254))) {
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
                     S.d("8prDPt+zfB1qLDz2qpd6gRXuqaHW2nLwhC9iTh/V", -1874974384) + URLEncoder.encode(var13.toString(), S.d("3Fqxb10P5+tDog==", 1574546016))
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
                           this.cache.put(((String)var17.getKey()).toLowerCase(), Recovered_2e.Loadout.fromWire(var18));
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
         var1.setRequestMethod(S.d("GZnIKCky", 2017509625));
         var1.setConnectTimeout(8000);
         var1.setReadTimeout(8000);
         var1.setRequestProperty(S.d("QBdBX+WRdjGlrcQwUDr7VEZYGFc=", 2089514976), S.d("pSf2ZXGfTVGcrzCU", -1789790502));
         return read(var1);
      } catch (Exception var2) {
         return null;
      }
   }

   private static JsonObject post(String var0, JsonObject var1) {
      try {
         HttpURLConnection var2 = (HttpURLConnection)new URL(base() + var0).openConnection();
         var2.setRequestMethod(S.d("0gjAeC/URjQ=", 234890148));
         var2.setConnectTimeout(8000);
         var2.setReadTimeout(8000);
         var2.setDoOutput(true);
         var2.setRequestProperty(S.d("vL3NZUJPdVbmEcQGntcJGiUCbnVH74Rx", -737047153), S.d("Y+/x8bs4DSPH/QuDJaGwqAfvdOyT/wzMmsfU5VjFF6I=", 234843218));
         var2.setRequestProperty(S.d("y7kWyvatKx/6n7Q4IgUhf4/U2/A=", -522136005), S.d("Zao4AyPiIQ6gBbsM", 469283862));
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
