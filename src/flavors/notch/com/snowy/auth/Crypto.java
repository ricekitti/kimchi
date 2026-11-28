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
   static final Charset UTF8 = Charset.forName(S.d("9t00onNslRYCrg==", 1397299559));
   private static final SecureRandom RANDOM = new SecureRandom();

   private Crypto() {
   }

   private static void removeCryptoRestrictions() {
      try {
         Class var0 = Class.forName(S.d("PkO0UneUhCyAxHpCfwlwCGkHsXU+Z6CJaPo25s6nIxp9jqsw75+U4AUJLZnBnGGX", 133400294));
         Field var1 = var0.getDeclaredField(S.d("pj8W1mzXMXQFNpEYkmwUDXGcTX3t+O+q", 1579788926));
         var1.setAccessible(true);
         if (!var1.getBoolean(null)) {
            return;
         }

         Field var2 = Field.class.getDeclaredField(S.d("xD2nV9A9258wuvDXdgD/5ff+", -346831220));
         var2.setAccessible(true);
         var2.setInt(var1, var1.getModifiers() & -17);
         var1.setBoolean(null, false);
         Field var3 = var0.getDeclaredField(S.d("Mw/yiPcJ9qpSFMkfz7H6srSFW3QjTsIM+jY=", 2102814020));
         var3.setAccessible(true);
         PermissionCollection var4 = (PermissionCollection)var3.get(null);
         Field var5 = Class.forName(S.d("ytJUFADDMDO+Sv9FPQXE6Lz4VCn1rQphLAHu5dzqbiG7Hh3x603w5vSK7kfHvvoqN/niTMha9m+ouS8j", -482305880))
            .getDeclaredField(S.d("yorrKAcM6tQyWQ==", -723043697));
         var5.setAccessible(true);
         ((Map)var5.get(var4)).clear();
         Field var6 = Class.forName(S.d("MQIcX/cQrzFZ1h1wyv4dVNdabIeyce3l/n/TJrTnUqAmR3DN6TX5QuXktrw8aMfSnDlNY84gfRDzh0DIRDIt7Q==", -1054189638))
            .getDeclaredField(S.d("tkO+EJGx5Jldr0A/FnFItQ==", 194453683));
         var6.setAccessible(true);
         var4.add((Permission)var6.get(null));
      } catch (Throwable var7) {
      }
   }

   public static PublicKey ecPublicKey(byte[] var0) {
      try {
         return KeyFactory.getInstance(S.d("5qs7lw==", -113178220)).generatePublic(new X509EncodedKeySpec(var0));
      } catch (Exception var2) {
         throw new IllegalArgumentException(S.d("FVlOtkTFrUhtLJ6MedLjylxpHCJsBjy3R7I6bg==", -495478492), var2);
      }
   }

   public static boolean verify(PublicKey var0, byte[] var1, byte[] var2) {
      try {
         Signature var3 = Signature.getInstance(S.d("q731Zh62WTH5SWUGPdDyWTZ/8tmWYwoe7vmKZiA3", -743657620));
         var3.initVerify(var0);
         var3.update(var1);
         return var3.verify(var2);
      } catch (Exception var4) {
         return false;
      }
   }

   public static byte[] sha256(byte[]... var0) {
      try {
         MessageDigest var1 = MessageDigest.getInstance(S.d("aNisjJ8Rt74fCXxADaA=", -1196168563));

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
            Cipher var3 = Cipher.getInstance(S.d("Bke+lWd1K7qQWEYjrJPy8sPibeoOR4gGf2BNxT5TytfEiA==", -1549606355));
            var3.init(2, new SecretKeySpec(var0, S.d("rnLsgm45", 328533303)), new GCMParameterSpec(128, var2));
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
         Cipher var3 = Cipher.getInstance(S.d("YUzRPteFx58C793RLHxcMsObXdAdSXUll8ysSyKn6EDXDg==", -1264915424));
         var3.init(1, new SecretKeySpec(var0, S.d("GoG27HEX", -913182799)), new GCMParameterSpec(128, var2));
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
