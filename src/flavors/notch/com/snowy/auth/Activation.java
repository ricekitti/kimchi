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
   private static final String CACHE = S.d("x8ZKiM3kFiVoRisdCzuJy5R++Kj/0g==", -100769034);
   private static final String KEY_FILE = S.d("7GxWOBeBJ2HvDbMqAUD8S+b+5nVLWQ==", -68689354);
   private static final String TOKEN_FILE = S.d("kgULkAI9pfo/H53P+MOXPQ1Yib7fkM4rXY0=", 431414564);

   private Activation() {
   }

   public static String licenseKey(File var0) {
      try {
         File var1 = new File(var0, S.d("Z6IIvk3A+aa8ErffNBGaqkwMR68I7A==", -1791365111));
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
         File var2 = new File(var0, S.d("wEgSKSnffacGDZU28eJIDK2DGA9Z7lBDLT0=", 1240317403));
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
            S.d("NY0z2CoqpKojVyRe615+Ig==", 1122778763) + esc(var1) + S.d("HTW34vQTM4FNvWF+MrqauZx+nqU=", -782876770) + var2 + S.d("3uhd0g==", 1246504982)
         );
         HttpURLConnection var4 = (HttpURLConnection)new URL(Keys.ACTIVATION_URL).openConnection();
         var4.setRequestMethod(S.d("Yyyr+vulV1w=", -1550288778));
         var4.setConnectTimeout(8000);
         var4.setReadTimeout(8000);
         var4.setDoOutput(true);
         var4.setRequestProperty(S.d("P1fpV5upaOZr5fGf0eYBiI66/iwJ15vJ", -1436404353), S.d("ANDEtvX3WTOUaa5lrKV7gGMjRIq7cv2K3IvZqlsS2YE=", 1306498801));
         var4.setRequestProperty(S.d("znIlHceUBHVVii5M2gk4d0T71FE=", -2114925448), S.d("dV+L2Phl+uucVg==", -840013701));

         try (OutputStream var5 = var4.getOutputStream()) {
            var5.write(var3);
         }

         if (var4.getResponseCode() != 200) {
            return null;
         }

         String var19 = read(var4.getInputStream());
         Activation.Result var20 = fromReply(var19, var2);
         if (var20 != null) {
            writeCache(var0, var2, field(var19, S.d("91AXtOfeLaTimA==", 1744831410)), field(var19, S.d("Kar7EQ==", 2077765201)));
         }

         return var20;
      } catch (Exception var18) {
         return null;
      }
   }

   public static Activation.Result loadCache(File var0, String var1) {
      try {
         File var2 = new File(var0, S.d("ZfJGTor+N7oH37x2ALkRC7AgXFig/A==", -849540676));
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
      return build(field(var0, S.d("VFg2nR0lrA+m1g==", 1238180136)), field(var0, S.d("CUl8CA==", -1491340355)), var1);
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

         byte[] var4 = Crypto.aesGcmSeal(cacheKey(var1), Crypto.utf8(var2 + S.d("jvk=", 615339440) + var3));
         Files.write(new File(var0, S.d("Zvgummb3b9hLUf/G5Z1ZC6uufyUEDQ==", 1267003775)).toPath(), var4);
      } catch (Exception var5) {
      }
   }

   private static byte[] cacheKey(String var0) {
      return Crypto.sha256(Crypto.utf8(S.d("1kz3/HDTVFysnwcCHa5UZP1DVVlk7WvoEsX8Bg==", -157198555)), Crypto.utf8(var0));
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
      return var0.replace(S.d("bMA=", 2120410723), S.d("ElEIfw==", 1661420157)).replace(S.d("ny4=", 144036660), S.d("dwYh/Q==", 1911473147));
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
