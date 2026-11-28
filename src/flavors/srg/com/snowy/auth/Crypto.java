package com.snowy.auth;

import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.Permission;
import java.security.PermissionCollection;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import java.util.Base64;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public final class Crypto {
   static final Charset UTF8 = Charset.forName(S.d("XFRojClNf4tuig==", 1970236556));
   private static final SecureRandom RANDOM = new SecureRandom();

   private Crypto() {
   }

   private static void removeCryptoRestrictions() {
      try {
         Class var0 = Class.forName(S.d("os5x77KXgKtaQmNUINbnDdgn4Q4BiP3YNn96ANgFhjlvpiVFvyGcr8cGG0LaKgd3", 918352639));
         Field var1 = var0.getDeclaredField(S.d("Va/ruqaK9fyICl1WSMT7K49talkNpsyK", -231639345));
         var1.setAccessible(true);
         if (!var1.getBoolean(null)) {
            return;
         }

         Field var2 = Field.class.getDeclaredField(S.d("WLYjiCW1oEUlPRsY7h8kDpQt", -1323761166));
         var2.setAccessible(true);
         var2.setInt(var1, var1.getModifiers() & -17);
         var1.setBoolean(null, false);
         Field var3 = var0.getDeclaredField(S.d("K/mfrzmHyQlzq605x10VcbLskf7boes9Cl4=", -1318438638));
         var3.setAccessible(true);
         PermissionCollection var4 = (PermissionCollection)var3.get(null);
         Field var5 = Class.forName(S.d("HlUHzNmY+VMFfnkf4GBjdjXMnJJ6a/pnpZfszSF467gYNxUVr/zueTzTyhfgtfDMrTDt0MywQJ3RJJQB", -688158151))
            .getDeclaredField(S.d("GC/iYUoyeRPleA==", -1571376652));
         var5.setAccessible(true);
         ((Map)var5.get(var4)).clear();
         Field var6 = Class.forName(S.d("uk4U012yoitIspzfxN8Z6o3x6U4bBH98ycY6X3Lz0yM8I+Ekn/zr9+SLGHQ6Okbtwc9QCiOFL+SkylzuSO4ojQ==", 1291182713))
            .getDeclaredField(S.d("hFSA5umfa8cfYHsIEU4fUw==", -1362033620));
         var6.setAccessible(true);
         var4.add((Permission)var6.get(null));
      } catch (Throwable var7) {
      }
   }

   public static PublicKey ecPublicKey(byte[] var0) {
      try {
         return KeyFactory.getInstance(S.d("OlDsmA==", 414628468)).generatePublic(new X509EncodedKeySpec(var0));
      } catch (Exception var2) {
         throw new IllegalArgumentException(S.d("McdWo32lm/yOxTHl4bctxTYxai0sQjnbKUdVmQ==", -1583710051), var2);
      }
   }

   public static boolean verify(PublicKey var0, byte[] var1, byte[] var2) {
      try {
         Signature var3 = Signature.getInstance(S.d("Xbo1aGkkv47q3MHwjYfyGvCtD0BJTQZnm5WQ182H", 514914673));
         var3.initVerify(var0);
         var3.update(var1);
         return var3.verify(var2);
      } catch (Exception var4) {
         return false;
      }
   }

   public static byte[] sha256(byte[]... var0) {
      try {
         MessageDigest var1 = MessageDigest.getInstance(S.d("ZJrfH2c+2tCAVqiMKRE=", -937584496));

         for (byte[] var5 : var0) {
            var1.update(var5);
         }

         return var1.digest();
      } catch (Exception var6) {
         throw new IllegalStateException(var6);
      }
   }

   public static byte[] aesGcmOpen(byte[] var0, byte[] var1) {
      try {
         if (var1 != null && var1.length >= 28) {
            byte[] var2 = Arrays.copyOfRange(var1, 0, 12);
            Cipher var3 = Cipher.getInstance(S.d("ssSPyH9wJRubbG/tNywuHb/QsCoZYdmbmZeNRDnWZaL7mQ==", 1695085409));
            var3.init(2, new SecretKeySpec(var0, S.d("yLhrMet/", -1588818840)), new GCMParameterSpec(128, var2));
            return var3.doFinal(var1, 12, var1.length - 12);
         } else {
            return null;
         }
      } catch (Exception var4) {
         return null;
      }
   }

   public static byte[] aesGcmSeal(byte[] var0, byte[] var1) {
      try {
         byte[] var2 = new byte[12];
         RANDOM.nextBytes(var2);
         Cipher var3 = Cipher.getInstance(S.d("yaJQBgLRAaDiDsXMh5TqJhYIRrypBWql6bXyJunlek1M/A==", 1788777342));
         var3.init(1, new SecretKeySpec(var0, S.d("jnEjUl2j", -838458884)), new GCMParameterSpec(128, var2));
         byte[] var4 = var3.doFinal(var1);
         byte[] var5 = new byte[var2.length + var4.length];
         System.arraycopy(var2, 0, var5, 0, var2.length);
         System.arraycopy(var4, 0, var5, var2.length, var4.length);
         return var5;
      } catch (Exception var6) {
         throw new IllegalStateException(var6);
      }
   }

   public static String b64(byte[] var0) {
      return Base64.getUrlEncoder().withoutPadding().encodeToString(var0);
   }

   public static byte[] unb64(String var0) {
      return Base64.getUrlDecoder().decode(var0);
   }

   public static byte[] utf8(String var0) {
      return var0.getBytes(UTF8);
   }

   public static String hex(byte[] var0) {
      StringBuilder var1 = new StringBuilder(var0.length * 2);

      for (byte var5 : var0) {
         var1.append(Character.forDigit(var5 >> 4 & 15, 16)).append(Character.forDigit(var5 & 15, 16));
      }

      return var1.toString();
   }

   static {
      removeCryptoRestrictions();
   }
}
