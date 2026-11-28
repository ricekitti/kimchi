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
   private static final String CACHE = S.d("S3/7ReIhvwwUPqLDXtWUq+xmfzGlcw==", 1700206007);
   private static final String KEY_FILE = S.d("H4IPlWR/JqV0RAhFr9aaks0HJdWN9A==", -1016728384);
   private static final String TOKEN_FILE = S.d("S+GabxRPpb+sz3LpabKi6u5RHksiUAvWYWA=", -260224856);

   private Activation() {
   }

   public static String licenseKey(File var0) {
      try {
         File var1 = new File(var0, S.d("axg8WSAWtxiX86R/mPeCHQWuIGvcBw==", 591606946));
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
         File var2 = new File(var0, S.d("at5rr5LGYUfOYDVxZNXStCUGkK/nWPDH0/g=", -1933617888));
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
            S.d("WvnjaT6TqDKsw9VkSPRfMA==", 1751812149) + esc(var1) + S.d("axXn9adGsPh3HWUn0JR9WUKji0Y=", -1942078938) + var2 + S.d("4JK/wA==", -366837750)
         );
         HttpURLConnection var4 = (HttpURLConnection)new URL(Keys.ACTIVATION_URL).openConnection();
         var4.setRequestMethod(S.d("Sj6h9QgYhho=", -1658445105));
         var4.setConnectTimeout(8000);
         var4.setReadTimeout(8000);
         var4.setDoOutput(true);
         var4.setRequestProperty(S.d("SSPa336jim6DzuGKiJsmwcRHmHsKu3qi", 1754429309), S.d("L5ypHHJAqR/6pcuKzLZ2G9iQMgY7lrVofTDTm837WQw=", -192659672));
         var4.setRequestProperty(S.d("prQabwCEml+n8PvoR4zDPJ1sqjg=", -672826431), S.d("lecZZcEVFhUs9R1M", -334758977));

         try (OutputStream var5 = var4.getOutputStream()) {
            var5.write(var3);
         }

         if (var4.getResponseCode() != 200) {
            return null;
         }

         String var19 = read(var4.getInputStream());
         Activation.Result var20 = fromReply(var19, var2);
         if (var20 != null) {
            writeCache(var0, var2, field(var19, S.d("TCKZq04Qu2Vgag==", -140615229)), field(var19, S.d("wY1YNw==", 1828725290)));
         }

         return var20;
      } catch (Exception var18) {
         return null;
      }
   }

   public static Activation.Result loadCache(File var0, String var1) {
      try {
         File var2 = new File(var0, S.d("MNl1QXxHSgyyjnQ7ev02VAxvsLnDCQ==", 1468774813));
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
      return build(field(var0, S.d("eAHuwd/hPSoWwg==", -1316855074)), field(var0, S.d("IfFVWQ==", -111871699)), var1);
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

         byte[] var4 = Crypto.aesGcmSeal(cacheKey(var1), Crypto.utf8(var2 + S.d("LsU=", -1176410904) + var3));
         Files.write(new File(var0, S.d("8gzRm+swzAoKvPBbdUcaYRLSEiaMpQ==", 1332163544)).toPath(), var4);
      } catch (Exception var5) {
      }
   }

   private static byte[] cacheKey(String var0) {
      return Crypto.sha256(Crypto.utf8(S.d("zom+X5yM3ETLmEF8WrdNgRskbXsblyM7er8vEQ==", 493248329)), Crypto.utf8(var0));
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
      return var0.replace(S.d("d5g=", -1057641603), S.d("s4e7bw==", -5072641)).replace(S.d("sO8=", -1241839849), S.d("gFDEjg==", -922400767));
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
