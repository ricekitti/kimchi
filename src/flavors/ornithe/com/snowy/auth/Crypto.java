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
   static final Charset UTF8 = Charset.forName(S.d("8zPKG6c3rxyl9Q==", 41653216));
   private static final SecureRandom RANDOM = new SecureRandom();

   private Crypto() {
   }

   private static void removeCryptoRestrictions() {
      try {
         Class var0 = Class.forName(S.d("QQ+aBqZVkXxRazOEfGr9Uu2mZxL28Tcfs7u0U45NYKfVPDGWj3V+cB6151bpd80L", 838701474));
         Field var1 = var0.getDeclaredField(S.d("Aq9xI7FyW3H73/G1wh7dZsiCn9Yu7Sgx", -1202857061));
         var1.setAccessible(true);
         if (!var1.getBoolean(null)) {
            return;
         }

         Field var2 = Field.class.getDeclaredField(S.d("oIV84Fk7YIXKBKSM6Nw0iHhJ", 1561372373));
         var2.setAccessible(true);
         var2.setInt(var1, var1.getModifiers() & -17);
         var1.setBoolean(null, false);
         Field var3 = var0.getDeclaredField(S.d("KVws+pqP/4V6t0Zv0zYcZmOHkVqeOm+bRW4=", -1698584733));
         var3.setAccessible(true);
         PermissionCollection var4 = (PermissionCollection)var3.get(null);
         Field var5 = Class.forName(S.d("FfX+sB3X4sc5elymzs+t+AxqSk3DaBNnczUWoANe+FaGB/90u90TOqe6vqSDEnfaN8D7fyynD3aEKG3F", 704664850))
            .getDeclaredField(S.d("Okozmp1iC8mv4w==", 696968991));
         var5.setAccessible(true);
         ((Map)var5.get(var4)).clear();
         Field var6 = Class.forName(S.d("r7QhsG6sGoOzAkoXIIoCKLf2cowXlxm05/3e9HhzF9udZphE1eCBfR4jzJbeC9KzWh8XEoaHkhtaZE21nA5n/A==", 1705835933))
            .getDeclaredField(S.d("JdgPY7DdKNsiwE5Qv9PIDw==", -1332812901));
         var6.setAccessible(true);
         var4.add((Permission)var6.get(null));
      } catch (Throwable var7) {
      }
   }

   public static PublicKey ecPublicKey(byte[] var0) {
      try {
         return KeyFactory.getInstance(S.d("toK7AQ==", 1327685335)).generatePublic(new X509EncodedKeySpec(var0));
      } catch (Exception var2) {
         throw new IllegalArgumentException(S.d("vI4wL5DN6NhksZn9/B5XTLwrgMhVhiCrQy/p/Q==", -1668908296), var2);
      }
   }

   public static boolean verify(PublicKey var0, byte[] var1, byte[] var2) {
      try {
         Signature var3 = Signature.getInstance(S.d("ifj0k/YYvOtJ58LIwICDrFEUXGKh2VPEYl6M4GY8", -1416725039));
         var3.initVerify(var0);
         var3.update(var1);
         return var3.verify(var2);
      } catch (Exception var4) {
         return false;
      }
   }

   public static byte[] sha256(byte[]... var0) {
      try {
         MessageDigest var1 = MessageDigest.getInstance(S.d("/Mbxn+toMkhDriS6Erc=", -1223592366));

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
            Cipher var3 = Cipher.getInstance(S.d("x/UVqlEhi0Gm/FOx37HRlAlpN0oWpQ4FsZIYg5n0gnluTg==", -1469591005));
            var3.init(2, new SecretKeySpec(var0, S.d("Jyz2iKfW", 1490641257)), new GCMParameterSpec(128, var2));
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
         Cipher var3 = Cipher.getInstance(S.d("w8Vh6YUNkoJd5iJWtyfUnUtDBqYmpFHzW4aSA0spjXUzEA==", 814317248));
         var3.init(1, new SecretKeySpec(var0, S.d("pQ4nLr+H", -192648352)), new GCMParameterSpec(128, var2));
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
