package com.snowy.auth;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class SnowyName {
   public static final Pattern VALID = Pattern.compile("[A-Za-z0-9_]{3,16}");

   private SnowyName() {
   }

   public static SnowyName.Result get(File gameDir) {
      return call(gameDir, null);
   }

   public static SnowyName.Result set(File gameDir, String name) {
      return name != null && VALID.matcher(name.trim()).matches() ? call(gameDir, name.trim()) : new SnowyName.Result(null, "3-16 letters, digits or _");
   }

   public static String key(File gameDir) {
      String user = Licensing.user();
      return user != null && !user.isEmpty() ? user : Activation.licenseKey(new File(gameDir, "snowy"));
   }

   private static SnowyName.Result call(File gameDir, String name) {
      String key = key(gameDir);
      if (key == null) {
         return new SnowyName.Result(null, "no licence key");
      }

      try {
         String body = "{\"key\":\"" + esc(key) + "\",\"hwid\":\"" + esc(Hwid.get()) + "\"" + (name != null ? ",\"name\":\"" + esc(name) + "\"" : "") + "}";
         HttpURLConnection c = (HttpURLConnection)new URL(base() + "/name").openConnection();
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
         String error = field(reply, "error");
         return code < 400 && error == null
            ? new SnowyName.Result(field(reply, "name"), null)
            : new SnowyName.Result(null, error != null ? error : "server error " + code);
      } catch (Exception e) {
         return new SnowyName.Result(null, "offline");
      }
   }

   public static String base() {
      String chat = System.getProperty("snowy.chat.url");
      if (chat != null && !chat.isEmpty()) {
         return chat;
      }

      String activate = Keys.ACTIVATION_URL;
      int at = activate.indexOf("/activate");
      return at > 0 ? activate.substring(0, at) : "https://snowy.love";
   }

   private static String field(String json, String name) {
      Matcher m = Pattern.compile("\"" + Pattern.quote(name) + "\"\\s*:\\s*(null|\"((?:[^\"\\\\]|\\\\.)*)\")").matcher(json);
      return m.find() && m.group(2) != null ? m.group(2).replace("\\\"", "\"").replace("\\\\", "\\") : null;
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

   public static final class Result {
      public final String name;
      public final String error;

      public Result(String name, String error) {
         this.name = name;
         this.error = error;
      }
   }
}
