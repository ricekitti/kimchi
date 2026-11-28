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
   static final Charset UTF8 = Charset.forName("UTF-8");
   private static final SecureRandom RANDOM = new SecureRandom();

   private Crypto() {
   }

   private static void removeCryptoRestrictions() {
      try {
         Class<?> jceSecurity = Class.forName("javax.crypto.JceSecurity");
         Field isRestricted = jceSecurity.getDeclaredField("isRestricted");
         isRestricted.setAccessible(true);
         if (!isRestricted.getBoolean(null)) {
            return;
         }

         Field modifiers = Field.class.getDeclaredField("modifiers");
         modifiers.setAccessible(true);
         modifiers.setInt(isRestricted, isRestricted.getModifiers() & -17);
         isRestricted.setBoolean(null, false);
         Field defaultPolicyField = jceSecurity.getDeclaredField("defaultPolicy");
         defaultPolicyField.setAccessible(true);
         PermissionCollection defaultPolicy = (PermissionCollection)defaultPolicyField.get(null);
         Field perms = Class.forName("javax.crypto.CryptoPermissions").getDeclaredField("perms");
         perms.setAccessible(true);
         ((Map)perms.get(defaultPolicy)).clear();
         Field all = Class.forName("javax.crypto.CryptoAllPermission").getDeclaredField("INSTANCE");
         all.setAccessible(true);
         defaultPolicy.add((Permission)all.get(null));
      } catch (Throwable var7) {
      }
   }

   public static PublicKey ecPublicKey(byte[] x509Der) {
      try {
         return KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(x509Der));
      } catch (Exception e) {
         throw new IllegalArgumentException("bad public key", e);
      }
   }

   public static boolean verify(PublicKey key, byte[] data, byte[] signatureDer) {
      try {
         Signature s = Signature.getInstance("SHA256withECDSA");
         s.initVerify(key);
         s.update(data);
         return s.verify(signatureDer);
      } catch (Exception e) {
         return false;
      }
   }

   public static byte[] sha256(byte[]... parts) {
      try {
         MessageDigest md = MessageDigest.getInstance("SHA-256");

         for (byte[] part : parts) {
            md.update(part);
         }

         return md.digest();
      } catch (Exception e) {
         throw new IllegalStateException(e);
      }
   }

   public static byte[] aesGcmOpen(byte[] key, byte[] ivAndCipher) {
      try {
         if (ivAndCipher != null && ivAndCipher.length >= 28) {
            byte[] iv = Arrays.copyOfRange(ivAndCipher, 0, 12);
            Cipher c = Cipher.getInstance("AES/GCM/NoPadding");
            c.init(2, new SecretKeySpec(key, "AES"), new GCMParameterSpec(128, iv));
            return c.doFinal(ivAndCipher, 12, ivAndCipher.length - 12);
         } else {
            return null;
         }
      } catch (Exception e) {
         return null;
      }
   }

   public static byte[] aesGcmSeal(byte[] key, byte[] plain) {
      try {
         byte[] iv = new byte[12];
         RANDOM.nextBytes(iv);
         Cipher c = Cipher.getInstance("AES/GCM/NoPadding");
         c.init(1, new SecretKeySpec(key, "AES"), new GCMParameterSpec(128, iv));
         byte[] out = c.doFinal(plain);
         byte[] both = new byte[iv.length + out.length];
         System.arraycopy(iv, 0, both, 0, iv.length);
         System.arraycopy(out, 0, both, iv.length, out.length);
         return both;
      } catch (Exception e) {
         throw new IllegalStateException(e);
      }
   }

   public static String b64(byte[] data) {
      return Base64.getUrlEncoder().withoutPadding().encodeToString(data);
   }

   public static byte[] unb64(String s) {
      return Base64.getUrlDecoder().decode(s);
   }

   public static byte[] utf8(String s) {
      return s.getBytes(UTF8);
   }

   public static String hex(byte[] data) {
      StringBuilder sb = new StringBuilder(data.length * 2);

      for (byte b : data) {
         sb.append(Character.forDigit(b >> 4 & 15, 16)).append(Character.forDigit(b & 15, 16));
      }

      return sb.toString();
   }

   static {
      removeCryptoRestrictions();
   }
}
