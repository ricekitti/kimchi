package com.snowy.auth;

import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.file.Files;

public final class Activation {
   private static final String CACHE = "license.dat";
   private static final String KEY_FILE = "license.key";
   private static final String TOKEN_FILE = "license.token";

   private Activation() {
   }

   public static String licenseKey(File dir) {
      try {
         File f = new File(dir, "license.key");
         if (!f.isFile()) {
            return null;
         }

         String key = new String(Files.readAllBytes(f.toPath()), Crypto.UTF8).trim();
         return key.isEmpty() ? null : key;
      } catch (Exception e) {
         return null;
      }
   }

   public static Activation.Result loadOfflineToken(File dir, String hwid) {
      try {
         File f = new File(dir, "license.token");
         if (!f.isFile()) {
            return null;
         }

         String text = new String(Files.readAllBytes(f.toPath()), Crypto.UTF8).trim();
         int nl = text.indexOf(10);
         return nl < 0 ? null : build(text.substring(0, nl).trim(), text.substring(nl + 1).trim(), hwid);
      } catch (Exception e) {
         return null;
      }
   }

   public static Activation.Result activate(File dir, String key, String hwid) {
      try {
         byte[] body = Crypto.utf8("{\"key\":\"" + esc(key) + "\",\"hwid\":\"" + hwid + "\"}");
         HttpURLConnection c = (HttpURLConnection)new URL(Keys.ACTIVATION_URL).openConnection();
         c.setRequestMethod("POST");
         c.setConnectTimeout(8000);
         c.setReadTimeout(8000);
         c.setDoOutput(true);
         c.setRequestProperty("Content-Type", "application/json");
         c.setRequestProperty("User-Agent", "Snowy");

         try (OutputStream out = c.getOutputStream()) {
            out.write(body);
         }

         if (c.getResponseCode() != 200) {
            return null;
         }

         String reply = read(c.getInputStream());
         Activation.Result r = fromReply(reply, hwid);
         if (r != null) {
            writeCache(dir, hwid, field(reply, "token"), field(reply, "ck"));
         }

         return r;
      } catch (Exception e) {
         return null;
      }
   }

   public static Activation.Result loadCache(File dir, String hwid) {
      try {
         File f = new File(dir, "license.dat");
         if (!f.isFile()) {
            return null;
         }

         byte[] plain = Crypto.aesGcmOpen(cacheKey(hwid), Files.readAllBytes(f.toPath()));
         if (plain == null) {
            return null;
         }

         String text = new String(plain, Crypto.UTF8);
         int nl = text.indexOf(10);
         return nl < 0 ? null : build(text.substring(0, nl), text.substring(nl + 1), hwid);
      } catch (Exception e) {
         return null;
      }
   }

   private static Activation.Result fromReply(String reply, String hwid) {
      return build(field(reply, "token"), field(reply, "ck"), hwid);
   }

   private static Activation.Result build(String token, String ckB64, String hwid) {
      if (token != null && ckB64 != null) {
         LicenseToken t = LicenseToken.parse(token, Keys.publicKey());
         return t != null && t.valid(hwid) ? new Activation.Result(t, Crypto.unb64(ckB64)) : null;
      } else {
         return null;
      }
   }

   private static void writeCache(File dir, String hwid, String token, String ckB64) {
      try {
         if (!dir.isDirectory()) {
            dir.mkdirs();
         }

         byte[] sealed = Crypto.aesGcmSeal(cacheKey(hwid), Crypto.utf8(token + "\n" + ckB64));
         Files.write(new File(dir, "license.dat").toPath(), sealed);
      } catch (Exception var5) {
      }
   }

   private static byte[] cacheKey(String hwid) {
      return Crypto.sha256(Crypto.utf8("snowy-cache-v1"), Crypto.utf8(hwid));
   }

   private static String field(String json, String name) {
      if (json == null) {
         return null;
      }

      int k = json.indexOf('"' + name + '"');
      if (k < 0) {
         return null;
      }

      int q = json.indexOf(34, json.indexOf(58, k) + 1);
      if (q < 0) {
         return null;
      }

      StringBuilder sb = new StringBuilder();

      for (int i = q + 1; i < json.length(); i++) {
         char ch = json.charAt(i);
         if (ch == '\\' && i + 1 < json.length()) {
            sb.append(json.charAt(++i));
         } else {
            if (ch == '"') {
               return sb.toString();
            }

            sb.append(ch);
         }
      }

      return null;
   }

   private static String read(InputStream in) throws Exception {
      StringBuilder sb = new StringBuilder();
      BufferedReader r = new BufferedReader(new InputStreamReader(in, Crypto.UTF8));

      int ch;
      while ((ch = r.read()) >= 0) {
         sb.append((char)ch);
      }

      return sb.toString();
   }

   private static String esc(String s) {
      return s.replace("\\", "\\\\").replace("\"", "\\\"");
   }

   public static final class Result {
      public final LicenseToken token;
      public final byte[] contentKey;

      Result(LicenseToken token, byte[] contentKey) {
         this.token = token;
         this.contentKey = contentKey;
      }
   }
}
