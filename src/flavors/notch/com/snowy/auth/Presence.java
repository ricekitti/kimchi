package com.snowy.auth;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class Presence {
   private static volatile boolean started;
   private static volatile long intervalMs = 60000L;

   private Presence() {
   }

   public static synchronized void start() {
      if (!started) {
         started = true;
         Thread var0 = new Thread(new Runnable() {
            @Override
            public void run() {
               Presence.sleep(15000L);

               for (; !Thread.currentThread().isInterrupted(); Presence.sleep(Presence.intervalMs)) {
                  try {
                     Presence.beat();
                  } catch (Throwable var2) {
                  }
               }
            }
         }, S.d("B9vqEwDyYU3v6uKoKyUj44bciW7LwaweCLFE8g==", -184320848));
         var0.setDaemon(true);
         var0.start();
      }
   }

   private static void beat() {
      if (Licensing.ok()) {
         ave var0 = ave.A();
         if (var0 != null) {
            File var1 = var0.v;
            String var2 = SnowyName.key(var1);
            if (var2 != null && !var2.isEmpty()) {
               String var3 = S.d("z/DTZccv7Uj0gmplHyVmtA==", 535460887)
                  + esc(var2)
                  + S.d("t0FoHbaFR1Z323gwivG0ult3bDs=", 45254634)
                  + esc(Hwid.get())
                  + S.d("Y/b8/rqdSckwVQ3XXR2OVgKu", -1023914013)
                  + esc(S.d("05mqr4btAPXBAAx/LYo=", 788183192))
                  + S.d("WuXc7A==", 1176195797);

               try {
                  HttpURLConnection var4 = (HttpURLConnection)new URL(SnowyName.base() + S.d("rLrLS8XdqnKc0Q==", 1401451320)).openConnection();
                  var4.setRequestMethod(S.d("YZ1HWG5C8as=", 1837777889));
                  var4.setConnectTimeout(8000);
                  var4.setReadTimeout(8000);
                  var4.setDoOutput(true);
                  var4.setRequestProperty(S.d("Ny2ajsaX/AMa7a9rIWVeb7Su2LhA/iBb", 641769345), S.d("/rYbudikJHrDCQJDqOv3GuJbdDVvTpLfQenL3l7ll90=", -407642230));
                  var4.setRequestProperty(S.d("2jbVzDfMsExfvksLCPEEJCw76CU=", -347240268), S.d("p3ZUNoiC91H76A==", -1958276564));
                  OutputStream var5 = var4.getOutputStream();

                  try {
                     var5.write(var3.getBytes(S.d("S/Av3F4Tbuu8eA==", 347493126)));
                  } finally {
                     var5.close();
                  }

                  int var6 = var4.getResponseCode();
                  InputStream var7 = var6 >= 400 ? var4.getErrorStream() : var4.getInputStream();
                  String var8 = var7 == null ? "" : read(var7);
                  long var9 = num(var8, S.d("QuSC04HqoHVZIuzxdCkKdQ==", -383627577));
                  if (var9 >= 15L && var9 <= 3600L) {
                     intervalMs = var9 * 1000L;
                  }
               } catch (Exception var14) {
               }
            }
         }
      }
   }

   private static long num(String var0, String var1) {
      Matcher var2 = Pattern.compile(S.d("V2I=", -1031793320) + Pattern.quote(var1) + S.d("AeM9rKWzjWMlUc3MTHE+Q38a1lNKdXdsxFU=", 1457404932)).matcher(var0);
      return var2.find() ? Long.parseLong(var2.group(1)) : -1L;
   }

   private static String read(InputStream var0) throws Exception {
      ByteArrayOutputStream var1 = new ByteArrayOutputStream();
      byte[] var2 = new byte[2048];

      int var3;
      try {
         while ((var3 = var0.read(var2)) != -1) {
            var1.write(var2, 0, var3);
         }
      } finally {
         var0.close();
      }

      return new String(var1.toByteArray(), S.d("VzwmT6ugFVvL9g==", 529443790));
   }

   private static String esc(String var0) {
      return var0.replace(S.d("5aA=", 1221371205), S.d("9lmVXQ==", 2101411597)).replace(S.d("MtA=", -357542905), S.d("tgrqsA==", -1101097694));
   }

   private static void sleep(long var0) {
      try {
         Thread.sleep(var0);
      } catch (InterruptedException var3) {
         Thread.currentThread().interrupt();
      }
   }
}
