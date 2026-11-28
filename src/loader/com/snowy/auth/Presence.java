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
         Thread t = new Thread(new Runnable() {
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
         }, "Snowy-Presence");
         t.setDaemon(true);
         t.start();
      }
   }

   private static void beat() {
      if (Licensing.ok()) {
         Minecraft mc = Minecraft.getMinecraft();
         if (mc != null) {
            File dir = mc.mcDataDir;
            String key = SnowyName.key(dir);
            if (key != null && !key.isEmpty()) {
               String body = "{\"key\":\"" + esc(key) + "\",\"hwid\":\"" + esc(Hwid.get()) + "\",\"ver\":\"" + esc("1.13.56") + "\"}";

               try {
                  HttpURLConnection c = (HttpURLConnection)new URL(SnowyName.base() + "/beat").openConnection();
                  c.setRequestMethod("POST");
                  c.setConnectTimeout(8000);
                  c.setReadTimeout(8000);
                  c.setDoOutput(true);
                  c.setRequestProperty("Content-Type", "application/json");
                  c.setRequestProperty("User-Agent", "Snowy");
                  OutputStream out = c.getOutputStream();

                  try {
                     out.write(body.getBytes("UTF-8"));
                  } finally {
                     out.close();
                  }

                  int code = c.getResponseCode();
                  InputStream in = code >= 400 ? c.getErrorStream() : c.getInputStream();
                  String reply = in == null ? "" : read(in);
                  long iv = num(reply, "interval");
                  if (iv >= 15L && iv <= 3600L) {
                     intervalMs = iv * 1000L;
                  }
               } catch (Exception var14) {
               }
            }
         }
      }
   }

   private static long num(String json, String name) {
      Matcher m = Pattern.compile("\"" + Pattern.quote(name) + "\"\\s*:\\s*(\\d+)").matcher(json);
      return m.find() ? Long.parseLong(m.group(1)) : -1L;
   }

   private static String read(InputStream in) throws Exception {
      ByteArrayOutputStream buf = new ByteArrayOutputStream();
      byte[] chunk = new byte[2048];

      int n;
      try {
         while ((n = in.read(chunk)) != -1) {
            buf.write(chunk, 0, n);
         }
      } finally {
         in.close();
      }

      return new String(buf.toByteArray(), "UTF-8");
   }

   private static String esc(String s) {
      return s.replace("\\", "\\\\").replace("\"", "\\\"");
   }

   private static void sleep(long ms) {
      try {
         Thread.sleep(ms);
      } catch (InterruptedException e) {
         Thread.currentThread().interrupt();
      }
   }
}
