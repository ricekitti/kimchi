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
   public static final Pattern VALID = Pattern.compile(S.d("z3j9jEzNY3w9fCbSdjLbYk+XR1sdsc/ROK8kVv3CFLUwQ01Q", -944255058));

   private SnowyName() {
   }

   public static SnowyName.Result get(File var0) {
      return call(var0, null);
   }

   public static SnowyName.Result set(File var0, String var1) {
      return var1 != null && VALID.matcher(var1.trim()).matches()
         ? call(var0, var1.trim())
         : new SnowyName.Result(null, S.d("+qLbNdAtXp7YbGh8mu35tDSXIlzCX4CF4WuJsy4/JyvR4pEVBlRRH6WmYtQGTMjm3LA=", 1525031498));
   }

   public static String key(File var0) {
      String var1 = Licensing.user();
      return var1 != null && !var1.isEmpty() ? var1 : Activation.licenseKey(new File(var0, S.d("/O0l0+I2EnqXWg==", -653457537)));
   }

   private static SnowyName.Result call(File var0, String var1) {
      String var2 = key(var0);
      if (var2 == null) {
         return new SnowyName.Result(null, S.d("mxbowsyIC59UfuQeKq8HJsejxCMk2a/b4FOZsw==", -571368354));
      }

      try {
         String var3 = S.d("Bx/ld433lruY8tPRh4/Pww==", 106341051)
            + esc(var2)
            + S.d("1wbaxQ2TQ/X2n4H47eZO7Fz7Dak=", 1438495678)
            + esc(Hwid.get())
            + S.d("oHg=", -421330471)
            + (var1 != null ? S.d("2LuZdXx3pO7MMvSXKeOV8Nvt", 1043239373) + esc(var1) + S.d("zHc=", 1240741454) : "")
            + S.d("34s=", -1769074233);
         HttpURLConnection var4 = (HttpURLConnection)new URL(base() + S.d("8UVToSD60hrVAA==", 213261016)).openConnection();
         var4.setRequestMethod(S.d("sRC50COBSi0=", 847237482));
         var4.setConnectTimeout(8000);
         var4.setReadTimeout(8000);
         var4.setDoOutput(true);
         var4.setRequestProperty(S.d("Eg1jXoVk4TW5Zwsiqij6YQ6b6IBfAXs0", 1705542880), S.d("zSr8s0stVfAqjl2y4N8MCdZl3ST5/lZ7F4funefpXg0=", -1646331367));
         var4.setRequestProperty(S.d("qhI2lhyS9ObOxARQ4f1Zbk3L3FU=", -939044717), S.d("uyR2zuWl7NoR721P", 1594672899));
         OutputStream var5 = var4.getOutputStream();

         try {
            var5.write(var3.getBytes(S.d("Ytqtr50Z+SGU2A==", 1354511154)));
         } finally {
            var5.close();
         }

         int var6 = var4.getResponseCode();
         InputStream var7 = var6 >= 400 ? var4.getErrorStream() : var4.getInputStream();
         String var8 = var7 == null ? "" : read(var7);
         String var9 = field(var8, S.d("fNUPQcJ9hdQjIg==", 926892360));
         return var6 < 400 && var9 == null
            ? new SnowyName.Result(field(var8, S.d("xjBbwXOWKS0=", -463349440)), null)
            : new SnowyName.Result(null, var9 != null ? var9 : S.d("2bCf8svlwkFYg9Q2Z7aMkr2EAW7dQbsz5UU=", 963722858) + var6);
      } catch (Exception var13) {
         return new SnowyName.Result(null, S.d("fMfwD0Ay/JaoKHA4Zzo=", -69848899));
      }
   }

   public static String base() {
      String var0 = System.getProperty(S.d("nm3Gg1zUkUNJ5Viha9gliFmXheJj9nx4RjXAgw==", -624100282));
      if (var0 != null && !var0.isEmpty()) {
         return var0;
      }

      String var1 = Keys.ACTIVATION_URL;
      int var2 = var1.indexOf(S.d("Mv5Y17JRgbK+90mu8qs1PaRw", -1096916425));
      return var2 > 0 ? var1.substring(0, var2) : S.d("shgd3mSB3YuXJ5K5v8WnJ+buHXqSt6h1C77pnSfvBbG8dEWd", 325621951);
   }

   private static String field(String var0, String var1) {
      Matcher var2 = Pattern.compile(
            S.d("ogQ=", -1724767736)
               + Pattern.quote(var1)
               + S.d("Phc1iO4y5nlrhj0XxK8W5PQ6/EfgbPg1NBHdpA47I2wnC81mJS5LZdlF4W3aRb8Krx329tetvpULcYBIe2+HYwnuYxQ=", 760757802)
         )
         .matcher(var0);
      return var2.find() && var2.group(2) != null
         ? var2.group(2).replace(S.d("vTR4YA==", -1606287166), S.d("9oU=", 1351695744)).replace(S.d("nEwlOg==", -333276098), S.d("ANE=", 550334002))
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

      return new String(var1.toByteArray(), S.d("2M4w0KFYCnLAKw==", 743857530));
   }

   private static String esc(String var0) {
      return var0.replace(S.d("BWQ=", -1739843966), S.d("RY00gw==", -297597446)).replace(S.d("4Kw=", 903903755), S.d("PF2SeA==", -908445342));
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
