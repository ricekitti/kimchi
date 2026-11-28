package com.snowy.auth;

import java.security.PublicKey;

public final class LicenseToken {
   public final String user;
   public final String hwid;
   public final long expiry;
   public final String tier;
   private final boolean signatureValid;

   private LicenseToken(String var1, String var2, long var3, String var5, boolean var6) {
      this.user = var1;
      this.hwid = var2;
      this.expiry = var3;
      this.tier = var5;
      this.signatureValid = var6;
   }

   public static LicenseToken parse(String var0, PublicKey var1) {
      if (var0 == null) {
         return null;
      }

      int var2 = var0.indexOf(46);
      if (var2 > 0 && var2 < var0.length() - 1) {
         try {
            byte[] var3 = Crypto.unb64(var0.substring(0, var2));
            byte[] var4 = Crypto.unb64(var0.substring(var2 + 1));
            boolean var5 = Crypto.verify(var1, var3, var4);
            String var6 = new String(var3, Crypto.UTF8);
            return new LicenseToken(
               str(var6, S.d("hPM=", -1472182953)),
               str(var6, S.d("tBCbQB56rcc=", 529120597)),
               num(var6, S.d("SwrYMsox", 2001950622)),
               str(var6, S.d("LgXv9LWa0lI=", 1336661133)),
               var5
            );
         } catch (Exception var7) {
            return null;
         }
      } else {
         return null;
      }
   }

   public boolean valid(String var1) {
      return this.signatureValid && this.hwid != null && this.hwid.equals(var1) && (this.expiry == 0L || this.expiry * 1000L > System.currentTimeMillis());
   }

   public boolean expired() {
      return this.expiry != 0L && this.expiry * 1000L <= System.currentTimeMillis();
   }

   private static String str(String var0, String var1) {
      int var2 = valueStart(var0, var1);
      if (var2 >= 0 && var0.charAt(var2) == '"') {
         StringBuilder var3 = new StringBuilder();

         for (int var4 = var2 + 1; var4 < var0.length(); var4++) {
            char var5 = var0.charAt(var4);
            if (var5 == '\\' && var4 + 1 < var0.length()) {
               var3.append(var0.charAt(++var4));
            } else {
               if (var5 == '"') {
                  return var3.toString();
               }

               var3.append(var5);
            }
         }

         return null;
      } else {
         return null;
      }
   }

   private static long num(String var0, String var1) {
      int var2 = valueStart(var0, var1);
      if (var2 < 0) {
         return 0L;
      }

      int var3 = var2;

      while (var3 < var0.length() && (Character.isDigit(var0.charAt(var3)) || var0.charAt(var3) == '-')) {
         var3++;
      }

      try {
         return Long.parseLong(var0.substring(var2, var3));
      } catch (NumberFormatException var5) {
         return 0L;
      }
   }

   private static int valueStart(String var0, String var1) {
      int var2 = var0.indexOf('"' + var1 + '"');
      if (var2 < 0) {
         return -1;
      }

      int var3 = var0.indexOf(58, var2 + var1.length() + 2);
      if (var3 < 0) {
         return -1;
      }

      var3++;

      while (var3 < var0.length() && (var0.charAt(var3) == ' ' || var0.charAt(var3) == '\t')) {
         var3++;
      }

      return var3;
   }
}
