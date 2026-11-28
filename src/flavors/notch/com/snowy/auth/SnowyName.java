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
   public static final Pattern VALID = Pattern.compile(S.d("WhM+9PcJ6x4Znnuch4Oad8w2XbHLhu0gN0219Fl9I0VVfBBQ", 1782250118));

   private SnowyName() {
   }

   public static SnowyName.Result get(File var0) {
      return call(var0, null);
   }

   public static SnowyName.Result set(File var0, String var1) {
      return var1 != null && VALID.matcher(var1.trim()).matches()
         ? call(var0, var1.trim())
         : new SnowyName.Result(null, S.d("lZsHDG+fitSyLm/wk/BpTt8gCAjnUjFuN6oEYTFtCzz6663O7CUOPRq/ZcKb3VSvX/Q=", 954903695));
   }

   public static String key(File var0) {
      String var1 = Licensing.user();
      return var1 != null && !var1.isEmpty() ? var1 : Activation.licenseKey(new File(var0, S.d("ggVUcGYSFHh8qA==", -1947551291)));
   }

   private static SnowyName.Result call(File var0, String var1) {
      String var2 = key(var0);
      if (var2 == null) {
         return new SnowyName.Result(null, S.d("tBakEHWCvkKka2juFd+OSrlCkFLbhRQbSyp4zg==", 527493718));
      }

      try {
         String var3 = S.d("N8bgx1OY0NkK7nQo5t70tg==", 1966730223)
            + esc(var2)
            + S.d("LMoY1UZ2YGzRPf8wE4ySlIAA8YE=", 795426829)
            + esc(Hwid.get())
            + S.d("ggM=", 1941518782)
            + (var1 != null ? S.d("3bfQO0RsZ8bIE0t377YXCorL", 671988925) + esc(var1) + S.d("8Lc=", -1499133678) : "")
            + S.d("lWE=", -2142972707);
         HttpURLConnection var4 = (HttpURLConnection)new URL(base() + S.d("ZlyJKxmEGkF4+A==", -1462295536)).openConnection();
         var4.setRequestMethod(S.d("xu1qufCC7XI=", 737831677));
         var4.setConnectTimeout(8000);
         var4.setReadTimeout(8000);
         var4.setDoOutput(true);
         var4.setRequestProperty(S.d("/PMt8SWm6NGnk78R4l9NvkRhJlL4lmaj", 213746235), S.d("Ik6BnAbbMDmzTOGA/Bmvbf7i+/k+U9Dcl5GpoDNuLPw=", 592898240));
         var4.setRequestProperty(S.d("jDreYeaaZubXv3MFDHi2sglTiJc=", 647626107), S.d("Ea94YpN7IY2+8bX9", -804354459));
         OutputStream var5 = var4.getOutputStream();

         try {
            var5.write(var3.getBytes(S.d("zd62OjiIhWfuxQ==", 1170323983)));
         } finally {
            var5.close();
         }

         int var6 = var4.getResponseCode();
         InputStream var7 = var6 >= 400 ? var4.getErrorStream() : var4.getInputStream();
         String var8 = var7 == null ? "" : read(var7);
         String var9 = field(var8, S.d("pASitdAAiBVyvQ==", -255021267));
         return var6 < 400 && var9 == null
            ? new SnowyName.Result(field(var8, S.d("1iU1d0FAV1M=", -1297589417)), null)
            : new SnowyName.Result(null, var9 != null ? var9 : S.d("V6tkNDLejKqT2HtWoKXul780NUXyur6bjcY=", 781857713) + var6);
      } catch (Exception var13) {
         return new SnowyName.Result(null, S.d("WCPZ6gsrZVjoGrvJDOg=", -1028448391));
      }
   }

   public static String base() {
      String var0 = System.getProperty(S.d("UbmBq4rHfWSCXy0Gvjsomnf0Y/EKwVWL6XKASw==", 1480379544));
      if (var0 != null && !var0.isEmpty()) {
         return var0;
      }

      String var1 = Keys.ACTIVATION_URL;
      int var2 = var1.indexOf(S.d("8QeyHYfqHCJi7tPE6ah2albJ", 1575153993));
      return var2 > 0 ? var1.substring(0, var2) : S.d("KLPrkqyyOhOXJjvu9bWrncVk0b84kQBZQvlaEvsdzkPZmjJF", 1718052908);
   }

   private static String field(String var0, String var1) {
      Matcher var2 = Pattern.compile(
            S.d("dj0=", 1639687358)
               + Pattern.quote(var1)
               + S.d("VoBg6QDWySDy+SV/tLhEPjhTCouCt56TeepCz55KpUTM+hxgtE6q7ox+cBE0Yza7R4AUw8Cet2yXMcET6bBATLq3Rng=", 1699152375)
         )
         .matcher(var0);
      return var2.find() && var2.group(2) != null
         ? var2.group(2).replace(S.d("AnWjNw==", -1363755783), S.d("kYM=", -1243816364)).replace(S.d("6SninA==", 428544973), S.d("yZI=", 629443713))
         : null;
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

      return new String(var1.toByteArray(), S.d("TyJCv+xvp8hE3g==", 379738116));
   }

   private static String esc(String var0) {
      return var0.replace(S.d("YSs=", -1872719422), S.d("MZWHIw==", -2025532453)).replace(S.d("/i8=", 850935224), S.d("Qz/V/Q==", 775589873));
   }

   public static final class Result {
      public final String name;
      public final String error;

      public Result(String var1, String var2) {
         this.name = var1;
         this.error = var2;
      }
   }
}
