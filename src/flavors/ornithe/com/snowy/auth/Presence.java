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
         }, S.d("rEal+tGLGZgW96/Gw7uYAo8stn2fCx5fLQPEAg==", -1352711237));
         var0.setDaemon(true);
         var0.start();
      }
   }

   private static void beat() {
      if (Licensing.ok()) {
         Minecraft var0 = Minecraft.m_20213497();
         if (var0 != null) {
            File var1 = var0.f_25803373;
            String var2 = SnowyName.key(var1);
            if (var2 != null && !var2.isEmpty()) {
               String var3 = S.d("WUebvb7XbVRqeW6k0byGug==", 1983450052)
                  + esc(var2)
                  + S.d("JsQaAAhRuT08omMs4wA3/gGIFNg=", 1274351484)
                  + esc(Hwid.get())
                  + S.d("Le0yS6g/Jv8RbvoXJwNvReSM", 757014540)
                  + esc(S.d("sR87oQ4jzaSpIppjcGM=", 777905510))
                  + S.d("PSCjvA==", -826660368);

               try {
                  HttpURLConnection var4 = (HttpURLConnection)new URL(SnowyName.base() + S.d("xA3WbJFFxMF7lQ==", 1324274625)).openConnection();
                  var4.setRequestMethod(S.d("lI8+qqWzuiE=", 1866834314));
                  var4.setConnectTimeout(8000);
                  var4.setReadTimeout(8000);
                  var4.setDoOutput(true);
                  var4.setRequestProperty(S.d("NCDkYaVHqL+QGH0y1H7IBAuxqoolfY91", -1856998174), S.d("A65kALVj4HSj7de+gQTprSVk3VTUWcsgB1E/V/Oo70o=", -556072425));
                  var4.setRequestProperty(S.d("Fv6T+ZfAOGCOE84O+Vr9hmtGFw8=", -845556069), S.d("95RGCrw0/PDcfA==", -1151997160));
                  OutputStream var5 = var4.getOutputStream();

                  try {
                     var5.write(var3.getBytes(S.d("49oTtCzV7PJ0QA==", 1216337947)));
                  } finally {
                     var5.close();
                  }

                  int var6 = var4.getResponseCode();
                  InputStream var7 = var6 >= 400 ? var4.getErrorStream() : var4.getInputStream();
                  String var8 = var7 == null ? "" : read(var7);
                  long var9 = num(var8, S.d("NFRGkJC+/Zezm9wAa8gQcw==", 1729954345));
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
      Matcher var2 = Pattern.compile(S.d("ajg=", -1024904495) + Pattern.quote(var1) + S.d("XCPudsGSGNvR2VFFj8UKSyz0UtzrL2XF3xQ=", 1495593232)).matcher(var0);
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

      return new String(var1.toByteArray(), S.d("3rIiAUnau5gd3A==", -1428465829));
   }

   private static String esc(String var0) {
      return var0.replace(S.d("nlo=", -977052965), S.d("3Xm/Bw==", 58586498)).replace(S.d("0Bo=", -95136766), S.d("fp6K0Q==", -1468399922));
   }

   private static void sleep(long var0) {
      try {
         Thread.sleep(var0);
      } catch (InterruptedException var3) {
         Thread.currentThread().interrupt();
      }
   }
}
