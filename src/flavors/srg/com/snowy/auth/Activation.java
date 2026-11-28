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
   private static final String CACHE = S.d("zUfBKSRYAsrLyMubuZXbN33fnrgjQA==", -1595777531);
   private static final String KEY_FILE = S.d("yrxRx/XeR45OwyC1c/PTm4WOptosMQ==", -1730790573);
   private static final String TOKEN_FILE = S.d("eS5UF3tkLOGN7k7Pd2KbI5P3rj67+wWJYSI=", 1782358312);

   private Activation() {
   }

   public static String licenseKey(File var0) {
      try {
         File var1 = new File(var0, S.d("GmzjrE0xynxlaXhYtq6w3hFiHkUv8w==", 1303150374));
         if (!var1.isFile()) {
            return null;
         }

         String var2 = new String(Files.readAllBytes(var1.toPath()), Crypto.UTF8).trim();
         return var2.isEmpty() ? null : var2;
      } catch (Exception var3) {
         return null;
      }
   }

   public static Activation.Result loadOfflineToken(File var0, String var1) {
      try {
         File var2 = new File(var0, S.d("hQDY0hfXrdQk9BmWOs4ViUdja1R/i3Wj67E=", 2026225283));
         if (!var2.isFile()) {
            return null;
         }

         String var3 = new String(Files.readAllBytes(var2.toPath()), Crypto.UTF8).trim();
         int var4 = var3.indexOf(10);
         return var4 < 0 ? null : build(var3.substring(0, var4).trim(), var3.substring(var4 + 1).trim(), var1);
      } catch (Exception var5) {
         return null;
      }
   }

   public static Activation.Result activate(File var0, String var1, String var2) {
      try {
         byte[] var3 = Crypto.utf8(
            S.d("+IlwDe5BOweEYiIzok9vvQ==", -1062788329) + esc(var1) + S.d("V9RHBCk2a6dM8QkfvXBL5tJSsJM=", 219826818) + var2 + S.d("br0TCA==", 684961284)
         );
         HttpURLConnection var4 = (HttpURLConnection)new URL(Keys.ACTIVATION_URL).openConnection();
         var4.setRequestMethod(S.d("gN0+719LzvQ=", 1672927866));
         var4.setConnectTimeout(8000);
         var4.setReadTimeout(8000);
         var4.setDoOutput(true);
         var4.setRequestProperty(S.d("wwuxlSs6CsZQlhNeZGbwCDcP+mTdaK/K", -1862755680), S.d("F9bQcEcA7LJKRt1ZK12hKsl5xoMp0MtuwvF4M8oNHHs=", 174227224));
         var4.setRequestProperty(S.d("J3nKBy/Iss+mCtLe9XTF7/b/HN4=", 1530457709), S.d("eODFmBI3kOvOzg==", 2107096868));

         try (OutputStream var5 = var4.getOutputStream()) {
            var5.write(var3);
         }

         if (var4.getResponseCode() != 200) {
            return null;
         }

         String var19 = read(var4.getInputStream());
         Activation.Result var20 = fromReply(var19, var2);
         if (var20 != null) {
            writeCache(var0, var2, field(var19, S.d("1W59p7bh8d1Etw==", -1571280993)), field(var19, S.d("bcjNVQ==", 437461822)));
         }

         return var20;
      } catch (Exception var18) {
         return null;
      }
   }

   public static Activation.Result loadCache(File var0, String var1) {
      try {
         File var2 = new File(var0, S.d("Gb7hOYgIbTLuDEqEv6xtqi3XjUtYgA==", -894579261));
         if (!var2.isFile()) {
            return null;
         }

         byte[] var3 = Crypto.aesGcmOpen(cacheKey(var1), Files.readAllBytes(var2.toPath()));
         if (var3 == null) {
            return null;
         }

         String var4 = new String(var3, Crypto.UTF8);
         int var5 = var4.indexOf(10);
         return var5 < 0 ? null : build(var4.substring(0, var5), var4.substring(var5 + 1), var1);
      } catch (Exception var6) {
         return null;
      }
   }

   private static Activation.Result fromReply(String var0, String var1) {
      return build(field(var0, S.d("fNGaXnPOS1S+CA==", 345758223)), field(var0, S.d("bYISPQ==", 1767777253)), var1);
   }

   private static Activation.Result build(String var0, String var1, String var2) {
      if (var0 != null && var1 != null) {
         LicenseToken var3 = LicenseToken.parse(var0, Keys.publicKey());
         return var3 != null && var3.valid(var2) ? new Activation.Result(var3, Crypto.unb64(var1)) : null;
      } else {
         return null;
      }
   }

   private static void writeCache(File var0, String var1, String var2, String var3) {
      try {
         if (!var0.isDirectory()) {
            var0.mkdirs();
         }

         byte[] var4 = Crypto.aesGcmSeal(cacheKey(var1), Crypto.utf8(var2 + S.d("q/k=", -2047533021) + var3));
         Files.write(new File(var0, S.d("0YS3DC7zsSr4UCRmW+HgdbZ/iMEXkw==", 1461505092)).toPath(), var4);
      } catch (Exception var5) {
      }
   }

   private static byte[] cacheKey(String var0) {
      return Crypto.sha256(Crypto.utf8(S.d("XsFCPNXWXZEUJN0W9+KoVZOg71r2KEcqsW99Yg==", -477352250)), Crypto.utf8(var0));
   }

   private static String field(String var0, String var1) {
      if (var0 == null) {
         return null;
      }

      int var2 = var0.indexOf('"' + var1 + '"');
      if (var2 < 0) {
         return null;
      }

      int var3 = var0.indexOf(34, var0.indexOf(58, var2) + 1);
      if (var3 < 0) {
         return null;
      }

      StringBuilder var4 = new StringBuilder();

      for (int var5 = var3 + 1; var5 < var0.length(); var5++) {
         char var6 = var0.charAt(var5);
         if (var6 == '\\' && var5 + 1 < var0.length()) {
            var4.append(var0.charAt(++var5));
         } else {
            if (var6 == '"') {
               return var4.toString();
            }

            var4.append(var6);
         }
      }

      return null;
   }

   private static String read(InputStream var0) throws Exception {
      StringBuilder var1 = new StringBuilder();
      BufferedReader var2 = new BufferedReader(new InputStreamReader(var0, Crypto.UTF8));

      int var3;
      while ((var3 = var2.read()) >= 0) {
         var1.append((char)var3);
      }

      return var1.toString();
   }

   private static String esc(String var0) {
      return var0.replace(S.d("MiU=", -1160576802), S.d("IvwrWw==", 1713366930)).replace(S.d("Wcs=", 944646487), S.d("wbsmDg==", 60149402));
   }

   public static final class Result {
      public final LicenseToken token;
      public final byte[] contentKey;

      Result(LicenseToken var1, byte[] var2) {
         this.token = var1;
         this.contentKey = var2;
      }
   }
}
