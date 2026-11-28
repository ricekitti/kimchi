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
         }, S.d("SWS+8lddAu0GdOjoKEAnRYoN/1gX6uqULIpV9g==", 2090700418));
         var0.setDaemon(true);
         var0.start();
      }
   }

   private static void beat() {
      if (Licensing.ok()) {
         Minecraft var0 = Minecraft.func_71410_x();
         if (var0 != null) {
            File var1 = var0.field_71412_D;
            String var2 = SnowyName.key(var1);
            if (var2 != null && !var2.isEmpty()) {
               String var3 = S.d("jTIIi08fF5FryW5MA1csHA==", 342156586)
                  + esc(var2)
                  + S.d("B84l6eMQoapY+EI1JA+0r926oJ4=", 297598733)
                  + esc(Hwid.get())
                  + S.d("kSeyhNOdxo0Ju5zoKyCithic", 427578892)
                  + esc(S.d("zTGIhrXBkQ/z3ONqQ10=", -1538955234))
                  + S.d("gWfLSg==", -1849218473);

               try {
                  HttpURLConnection var4 = (HttpURLConnection)new URL(SnowyName.base() + S.d("WVyaaYOLHxLYBw==", 1001102748)).openConnection();
                  var4.setRequestMethod(S.d("0LNUfBpnqpo=", -1766332752));
                  var4.setConnectTimeout(8000);
                  var4.setReadTimeout(8000);
                  var4.setDoOutput(true);
                  var4.setRequestProperty(S.d("4/iJwILavIoMll6G/u9muXhvt1kbEZFe", -993766579), S.d("Dz+Cbfa/1g11M358Su1IsxpHtIP9YT1AGP1E9rFwfqA=", -1982172966));
                  var4.setRequestProperty(S.d("FrUUnWjjJpVNaNZt5hSwHF641pw=", -462605970), S.d("LsntsK8hOpUyuA==", 927990069));
                  OutputStream var5 = var4.getOutputStream();

                  try {
                     var5.write(var3.getBytes(S.d("nqVfKhYuPwNE9Q==", -1455409069)));
                  } finally {
                     var5.close();
                  }

                  int var6 = var4.getResponseCode();
                  InputStream var7 = var6 >= 400 ? var4.getErrorStream() : var4.getInputStream();
                  String var8 = var7 == null ? "" : read(var7);
                  long var9 = num(var8, S.d("PBZTias1S1lF84tFzYftHw==", 1487956687));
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
      Matcher var2 = Pattern.compile(S.d("xWg=", -394784153) + Pattern.quote(var1) + S.d("ogO02puGVYgOfx94kC6sJJCPs4PvKc1Yhkg=", 1581071268)).matcher(var0);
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

      return new String(var1.toByteArray(), S.d("TmPC4AHGY8bd3Q==", -552240898));
   }

   private static String esc(String var0) {
      return var0.replace(S.d("k1Y=", -931630347), S.d("QhbV+A==", -749602857)).replace(S.d("OJw=", 2077278691), S.d("6KT8vw==", 1566635072));
   }

   private static void sleep(long var0) {
      try {
         Thread.sleep(var0);
      } catch (InterruptedException var3) {
         Thread.currentThread().interrupt();
      }
   }
}
