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
   public static final Pattern VALID = Pattern.compile(S.d("/BYx7dHofYfzzu7Znyslgf1PeSS9J84FzIJ6Q8oGUG3uww8Y", 533097678));

   private SnowyName() {
   }

   public static SnowyName.Result get(File var0) {
      return call(var0, null);
   }

   public static SnowyName.Result set(File var0, String var1) {
      return var1 != null && VALID.matcher(var1.trim()).matches()
         ? call(var0, var1.trim())
         : new SnowyName.Result(null, S.d("HlOMgCcS5uYVKOaFr6uC3ntUk8FdduhyspqXoEUD9e4eCn3DAbbYsw84B661xG8NXz0=", 507592081));
   }

   public static String key(File var0) {
      String var1 = Licensing.user();
      return var1 != null && !var1.isEmpty() ? var1 : Activation.licenseKey(new File(var0, S.d("bHxwbsQdAbjepQ==", -1282349947)));
   }

   private static SnowyName.Result call(File var0, String var1) {
      String var2 = key(var0);
      if (var2 == null) {
         return new SnowyName.Result(null, S.d("+151gQQNHIO24sOcRqFEJnu/v8PAkmxPVUUSoQ==", -218268569));
      }

      try {
         String var3 = S.d("hyQ54Z+BmR6fOUhA9Fbk1w==", 645121909)
            + esc(var2)
            + S.d("los1mT6Ts4Z2jHwRloFZ5nvcywU=", -1930656795)
            + esc(Hwid.get())
            + S.d("htE=", -444147258)
            + (var1 != null ? S.d("OXOuMxGEiRS/7eAiV0e6zXef", -1454138670) + esc(var1) + S.d("z/I=", 404431576) : "")
            + S.d("Y/I=", -707101204);
         HttpURLConnection var4 = (HttpURLConnection)new URL(base() + S.d("0bq6KAg8Zz27Wg==", 1967235547)).openConnection();
         var4.setRequestMethod(S.d("O5QXBHdikQQ=", 1041268591));
         var4.setConnectTimeout(8000);
         var4.setReadTimeout(8000);
         var4.setDoOutput(true);
         var4.setRequestProperty(S.d("DBjflCxa454nwu1aCu93GQpbxLrmSGfi", -1310623085), S.d("i+9+YJ5uO0CZGeQDlCQSqUvbKx8tyNrhEfoAb05ODdo=", -2011326385));
         var4.setRequestProperty(S.d("HluuWMho9iR8MxE3Suaui5p5oSs=", 607929326), S.d("0Lq/lGK1YPQgurnY", 1531631701));
         OutputStream var5 = var4.getOutputStream();

         try {
            var5.write(var3.getBytes(S.d("9VHPoyJerT0Vjw==", -858791327)));
         } finally {
            var5.close();
         }

         int var6 = var4.getResponseCode();
         InputStream var7 = var6 >= 400 ? var4.getErrorStream() : var4.getInputStream();
         String var8 = var7 == null ? "" : read(var7);
         String var9 = field(var8, S.d("/pM25ED8yA7j+w==", -1040872825));
         return var6 < 400 && var9 == null
            ? new SnowyName.Result(field(var8, S.d("VG1lMu4yX/c=", -1531894399)), null)
            : new SnowyName.Result(null, var9 != null ? var9 : S.d("XZyEXo1QIcCcET+i48ENu8lp1fpiv/lwAhc=", 720157525) + var6);
      } catch (Exception var13) {
         return new SnowyName.Result(null, S.d("CCMUj/S7OrfJ6r2yMWk=", -710982595));
      }
   }

   public static String base() {
      String var0 = System.getProperty(S.d("RtAehgC1WRtGK+lcPq6bvxnwEcV/OCtxDu1QDw==", 1542605731));
      if (var0 != null && !var0.isEmpty()) {
         return var0;
      }

      String var1 = Keys.ACTIVATION_URL;
      int var2 = var1.indexOf(S.d("8iwJJ0txU1/IIBVb2+YJu9eT", -1690417404));
      return var2 > 0 ? var1.substring(0, var2) : S.d("Iqnat4NVRonTdZAuLUsGJ7upUc+RnMkv5GpsizGqsFCZZl2v", 1609549122);
   }

   private static String field(String var0, String var1) {
      Matcher var2 = Pattern.compile(
            S.d("Fqc=", 1400733427)
               + Pattern.quote(var1)
               + S.d("9NS7yqAhznKTjpEOXaTX9MogzR2ze7nY+g4toCLgYIgQJspSgUuBZH5ena+xdAwLP6u9kUaiV2/B14ABBLbna5JBK/8=", -322236601)
         )
         .matcher(var0);
      return var2.find() && var2.group(2) != null
         ? var2.group(2).replace(S.d("PpkB/Q==", -501433277), S.d("wiM=", 524346071)).replace(S.d("O7wBfg==", 250436083), S.d("wgk=", 725192439))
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

      return new String(var1.toByteArray(), S.d("+xP7tiCAeayq8Q==", -128593760));
   }

   private static String esc(String var0) {
      return var0.replace(S.d("+Gs=", -1095095466), S.d("W+iMzg==", 915497576)).replace(S.d("Wjw=", 23733141), S.d("mffaTg==", 1576046374));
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
