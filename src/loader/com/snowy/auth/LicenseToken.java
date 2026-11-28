package com.snowy.auth;

import java.security.PublicKey;

public final class LicenseToken {
   public final String user;
   public final String hwid;
   public final long expiry;
   public final String tier;
   private final boolean signatureValid;

   private LicenseToken(String user, String hwid, long expiry, String tier, boolean signatureValid) {
      this.user = user;
      this.hwid = hwid;
      this.expiry = expiry;
      this.tier = tier;
      this.signatureValid = signatureValid;
   }

   public static LicenseToken parse(String token, PublicKey key) {
      if (token == null) {
         return null;
      }

      int dot = token.indexOf(46);
      if (dot > 0 && dot < token.length() - 1) {
         try {
            byte[] payload = Crypto.unb64(token.substring(0, dot));
            byte[] sig = Crypto.unb64(token.substring(dot + 1));
            boolean ok = Crypto.verify(key, payload, sig);
            String json = new String(payload, Crypto.UTF8);
            return new LicenseToken(str(json, "u"), str(json, "hwid"), num(json, "exp"), str(json, "tier"), ok);
         } catch (Exception e) {
            return null;
         }
      } else {
         return null;
      }
   }

   public boolean valid(String thisHwid) {
      return this.signatureValid && this.hwid != null && this.hwid.equals(thisHwid) && (this.expiry == 0L || this.expiry * 1000L > System.currentTimeMillis());
   }

   public boolean expired() {
      return this.expiry != 0L && this.expiry * 1000L <= System.currentTimeMillis();
   }

   private static String str(String json, String field) {
      int v = valueStart(json, field);
      if (v >= 0 && json.charAt(v) == '"') {
         StringBuilder sb = new StringBuilder();

         for (int i = v + 1; i < json.length(); i++) {
            char c = json.charAt(i);
            if (c == '\\' && i + 1 < json.length()) {
               sb.append(json.charAt(++i));
            } else {
               if (c == '"') {
                  return sb.toString();
               }

               sb.append(c);
            }
         }

         return null;
      } else {
         return null;
      }
   }

   private static long num(String json, String field) {
      int v = valueStart(json, field);
      if (v < 0) {
         return 0L;
      }

      int end = v;

      while (end < json.length() && (Character.isDigit(json.charAt(end)) || json.charAt(end) == '-')) {
         end++;
      }

      try {
         return Long.parseLong(json.substring(v, end));
      } catch (NumberFormatException e) {
         return 0L;
      }
   }

   private static int valueStart(String json, String field) {
      int k = json.indexOf('"' + field + '"');
      if (k < 0) {
         return -1;
      }

      int i = json.indexOf(58, k + field.length() + 2);
      if (i < 0) {
         return -1;
      }

      i++;

      while (i < json.length() && (json.charAt(i) == ' ' || json.charAt(i) == '\t')) {
         i++;
      }

      return i;
   }
}
