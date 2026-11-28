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
   public static final Pattern VALID = Pattern.compile(S.d("VXUlTX/Nfoa6p7+NK58isOljK5xD12ER/kHEYl1SH9e8I8x+", 1759910976));

   private SnowyName() {
   }

   public static SnowyName.Result get(File var0) {
      return call(var0, null);
   }

   public static SnowyName.Result set(File var0, String var1) {
      return var1 != null && VALID.matcher(var1.trim()).matches()
         ? call(var0, var1.trim())
         : new SnowyName.Result(null, S.d("Nc0UuL18oAz2WlfTeQ224ms6Ojyw/jJbcMC7AYFPZ0osDGOQAAApM4jaOUzQnFXdV8I=", -1693020042));
   }

   public static String key(File var0) {
      String var1 = Licensing.user();
      return var1 != null && !var1.isEmpty() ? var1 : Activation.licenseKey(new File(var0, S.d("oY7rYCUPW85BNA==", 172382493)));
   }

   private static SnowyName.Result call(File var0, String var1) {
      String var2 = key(var0);
      if (var2 == null) {
         return new SnowyName.Result(null, S.d("N3V6jDpMNe0lzxmIYkbNPy5VOfl2jYsMQtbBtw==", 565674818));
      }

      try {
         String var3 = S.d("+uC3ZhrnAZ9lScI/2acJ1g==", 815074737)
            + esc(var2)
            + S.d("wYdDI0gI9t6wfPya8KUHKj/1fLY=", 2105284377)
            + esc(Hwid.get())
            + S.d("wWA=", 98511716)
            + (var1 != null ? S.d("ADeqZSiaWgjBlL9eghV0255J", -1354607759) + esc(var1) + S.d("H2A=", 1611632984) : "")
            + S.d("t9s=", 2133320969);
         HttpURLConnection var4 = (HttpURLConnection)new URL(base() + S.d("D57nJM7uRwT0fg==", -1184477519)).openConnection();
         var4.setRequestMethod(S.d("8MK5nRp1NUg=", -855408359));
         var4.setConnectTimeout(8000);
         var4.setReadTimeout(8000);
         var4.setDoOutput(true);
         var4.setRequestProperty(S.d("mFsKYKrBV8dEGdxMbXbcI3veP123nesV", -610287275), S.d("oTBy3gy1LQHqHMwWFCASkPkl9PqPVSjQXKLlPc0C6uY=", -806708802));
         var4.setRequestProperty(S.d("4eU1EbjVwkuHKAc9PgLj0BrMQO8=", -1293975580), S.d("HmxuhXB6UbwFbw==", 1716559052));
         OutputStream var5 = var4.getOutputStream();

         try {
            var5.write(var3.getBytes(S.d("aV+LQ7+HMLEg6g==", -742763252)));
         } finally {
            var5.close();
         }

         int var6 = var4.getResponseCode();
         InputStream var7 = var6 >= 400 ? var4.getErrorStream() : var4.getInputStream();
         String var8 = var7 == null ? "" : read(var7);
         String var9 = field(var8, S.d("kIn6JdlaAS3o+g==", 1290255968));
         return var6 < 400 && var9 == null
            ? new SnowyName.Result(field(var8, S.d("dpl55TAoNNk=", 1236923113)), null)
            : new SnowyName.Result(null, var9 != null ? var9 : S.d("9go6gNJjxZQ2Sd4lE2LcPPXHMLIcDeus5UM=", 1351308647) + var6);
      } catch (Exception var13) {
         return new SnowyName.Result(null, S.d("ujnPQE/5GXANHtqlTXc=", -1082085763));
      }
   }

   public static String base() {
      String var0 = System.getProperty(S.d("nQtt0FXJhb1KGlngqiOTVLELdPdzwvCfrK+UHA==", -225982327));
      if (var0 != null && !var0.isEmpty()) {
         return var0;
      }

      String var1 = Keys.ACTIVATION_URL;
      int var2 = var1.indexOf(S.d("zwspIb5wL9TLUmq8s5P3GkBI", 941524134));
      return var2 > 0 ? var1.substring(0, var2) : S.d("/sMpDV8MnED1BUCVotUHE/Eja3i9QKJe9AzUZVIbawyaRh8Z", 854152697);
   }

   private static String field(String var0, String var1) {
      Matcher var2 = Pattern.compile(
            S.d("lt0=", 111337179)
               + Pattern.quote(var1)
               + S.d("MBR81R7LKlh/te58d845G4+JCLxcKNWZ2tsYQJM/ulv4quCheopSv3ovSYZ620Ujo8wiLiSAhKx31TpIa61BY8ZdbSE=", -767490737)
         )
         .matcher(var0);
      return var2.find() && var2.group(2) != null
         ? var2.group(2).replace(S.d("nXeK2g==", -1608283458), S.d("2xE=", 1689824092)).replace(S.d("9Lqw/g==", -1098588068), S.d("pbQ=", 886419585))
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

      return new String(var1.toByteArray(), S.d("7bp1cALtE7/IiQ==", 402762868));
   }

   private static String esc(String var0) {
      return var0.replace(S.d("CPE=", -1424875996), S.d("bTS0Hw==", -2036524721)).replace(S.d("L4Y=", -2033861585), S.d("mgUTRg==", -748715672));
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
