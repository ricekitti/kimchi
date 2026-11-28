package com.snowy.auth;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.Minecraft;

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
         }, S.d("UFG4OU+QN7Wv5hBzbcGle2Sb6JXd4WEahTgQPw==", -652980467));
         var0.setDaemon(true);
         var0.start();
      }
   }

   private static void beat() {
      if (Licensing.ok()) {
         Minecraft var0 = Minecraft.getMinecraft();
         if (var0 != null) {
            File var1 = var0.mcDataDir;
            String var2 = SnowyName.key(var1);
            if (var2 != null && !var2.isEmpty()) {
               String var3 = S.d("jR7v7Opqzn9DwKkEOibzFg==", -1788156780)
                  + esc(var2)
                  + S.d("qyQW7OOu2GWesdewTtSTpmaDuyo=", -1324724167)
                  + esc(Hwid.get())
                  + S.d("kfdAhzTuJi+g75FJ/LuueMGe", -1301536372)
                  + esc(S.d("HO44QaIpDcZdS82GXD0=", -137347878))
                  + S.d("NxN0zQ==", 1381526268);

               try {
                  HttpURLConnection var4 = (HttpURLConnection)new URL(SnowyName.base() + S.d("4CWHNUw0rPEPBA==", 72696500)).openConnection();
                  var4.setRequestMethod(S.d("5+sEevQpIR0=", 1686781541));
                  var4.setConnectTimeout(8000);
                  var4.setReadTimeout(8000);
                  var4.setDoOutput(true);
                  var4.setRequestProperty(
                     S.d("mWFL425/KVpe7EmSbXiiVLklfVh2bdwi", -1675837711), S.d("BGgRLQh7LQZd4KIRT8+IcMQ1UyEu5c8DNLWDCPUwzog=", -1262531552)
                  );
                  var4.setRequestProperty(S.d("XeuvOp8lysRBFcbtSdesW4EibBo=", 832897931), S.d("oCT44PO6qn/0yg==", -897769920));
                  OutputStream var5 = var4.getOutputStream();

                  try {
                     var5.write(var3.getBytes(S.d("/Vg26Hp0PIWqiA==", 1671453450)));
                  } finally {
                     var5.close();
                  }

                  int var6 = var4.getResponseCode();
                  InputStream var7 = var6 >= 400 ? var4.getErrorStream() : var4.getInputStream();
                  String var8 = var7 == null ? "" : read(var7);
                  long var9 = num(var8, S.d("Y2geAaIKaoBJBb+1l/saKQ==", -301317802));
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
      Matcher var2 = Pattern.compile(S.d("GLY=", 1043929286) + Pattern.quote(var1) + S.d("4aftt19e7EaD11bSSM6BheTVmE5UyPDQFz4=", 507749917)).matcher(var0);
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

      return new String(var1.toByteArray(), S.d("Igi9eF2nplNapg==", -440740844));
   }

   private static String esc(String var0) {
      return var0.replace(S.d("hyE=", 1742642791), S.d("Gesjnw==", 1523013375)).replace(S.d("C5Y=", -400124739), S.d("Xr23ZA==", 2017189244));
   }

   private static void sleep(long var0) {
      try {
         Thread.sleep(var0);
      } catch (InterruptedException var3) {
         Thread.currentThread().interrupt();
      }
   }
}
