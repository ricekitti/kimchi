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
   static final Charset UTF8 = Charset.forName(S.d("0u86gNlzkFtepQ==", -1115878609));
   private static final SecureRandom RANDOM = new SecureRandom();

   private Crypto() {
   }

   private static void removeCryptoRestrictions() {
      try {
         Class var0 = Class.forName(S.d("nwc6nIeEKJXhL/yvvlsAYDPxRVlb3YubXSsSAuGWEuXxajjDi6jcBXORiczMdqce", -1921911225));
         Field var1 = var0.getDeclaredField(S.d("KbWDXA45WeXdjodxlK623EeFiJs9wi7Q", 855780301));
         var1.setAccessible(true);
         if (!var1.getBoolean(null)) {
            return;
         }

         Field var2 = Field.class.getDeclaredField(S.d("uz3M83aaidwJUY8pBbNpej4H", 1099044699));
         var2.setAccessible(true);
         var2.setInt(var1, var1.getModifiers() & -17);
         var1.setBoolean(null, false);
         Field var3 = var0.getDeclaredField(S.d("uu7jRVY6MoDDtUR/pON6yj9YlzEPBXg92ok=", 2138342696));
         var3.setAccessible(true);
         PermissionCollection var4 = (PermissionCollection)var3.get(null);
         Field var5 = Class.forName(S.d("QztpiQf/cyoEXmPgEtrSVTjZs/wN7TzFjjAwfK6iGiccgKtxY50/vp8nZF+WyHFoZaBWjrTUhUSzH2lt", 1577218892))
            .getDeclaredField(S.d("Izwo6OdRNCALHA==", 347974959));
         var5.setAccessible(true);
         ((Map)var5.get(var4)).clear();
         Field var6 = Class.forName(S.d("zrEL6HW/Rf/fsgHZ0x1miLAOcISJl93KzR+M+HBkW9VXnX8EyHKqLRXDn4KC3x5PVYg3qkD2QXf/5Jau+mNCQA==", 148075291))
            .getDeclaredField(S.d("0V1lY4HTcm+DjQHPBgQM6A==", 347238279));
         var6.setAccessible(true);
         var4.add((Permission)var6.get(null));
      } catch (Throwable var7) {
      }
   }

   public static PublicKey ecPublicKey(byte[] var0) {
      try {
         return KeyFactory.getInstance(S.d("XYmRtA==", -1815800505)).generatePublic(new X509EncodedKeySpec(var0));
      } catch (Exception var2) {
         throw new IllegalArgumentException(S.d("byxX3MIufQCZ7w6N1+wfJBdD1usHh8upCa8aPQ==", 2146890478), var2);
      }
   }

   public static boolean verify(PublicKey var0, byte[] var1, byte[] var2) {
      try {
         Signature var3 = Signature.getInstance(S.d("CcRCU5Py7+TLuRXrOPBC2coC1l2ukbw64RS4DEcD", 1150560762));
         var3.initVerify(var0);
         var3.update(var1);
         return var3.verify(var2);
      } catch (Exception var4) {
         return false;
      }
   }

   public static byte[] sha256(byte[]... var0) {
      try {
         MessageDigest var1 = MessageDigest.getInstance(S.d("O3viMPxepGZI8nYouaU=", -1879163722));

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
            Cipher var3 = Cipher.getInstance(S.d("A7xD/NT3ZQ/8jClnaEj/9MzvfnUiZcu/P7TSKWA7yA0TUQ==", 339583065));
            var3.init(2, new SecretKeySpec(var0, S.d("LSIe7msi", 333830320)), new GCMParameterSpec(128, var2));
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
         Cipher var3 = Cipher.getInstance(S.d("Xx6XqOHF/VkrzuvYDZCdLLCDcn8RXdyUUOwjdeaenFkYVg==", -2136311894));
         var3.init(1, new SecretKeySpec(var0, S.d("8Kx4DSwZ", -2098657508)), new GCMParameterSpec(128, var2));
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
