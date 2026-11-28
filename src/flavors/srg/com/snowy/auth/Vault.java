package com.snowy.auth;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

public final class Vault {
   private static final String RESOURCE = S.d("ZQe0nCJ9Heg42UwtCtQlfIQ/OlFHk94Ysa/AJ+ulLlrhM+YUVYT+t3qi/tychQ==", -2107104008);
   private static Map<String, byte[]> blobs;
   private static final Map<String, String> OPENED = new HashMap<>();
   private static volatile byte[] contentKey;

   private Vault() {
   }

   static void unlock(byte[] var0) {
      contentKey = var0;
   }

   static boolean unlocked() {
      return contentKey != null;
   }

   public static synchronized String get(String var0, String var1) {
      String var2 = OPENED.get(var0);
      if (var2 != null) {
         return var2;
      } else {
         load();
         byte[] var3 = blobs.get(var0);
         if (var3 != null && contentKey != null) {
            byte[] var4 = Crypto.aesGcmOpen(contentKey, var3);
            String var5 = var4 != null ? new String(var4, Crypto.UTF8) : var1;
            OPENED.put(var0, var5);
            return var5;
         } else {
            return var1;
         }
      }
   }

   private static synchronized void load() {
      if (blobs == null) {
         blobs = new HashMap<>();

         try (InputStream var0 = Vault.class.getResourceAsStream(S.d("T/wuASp59YE23iJ2gsV+7cS0FiVrosjs1u4IfbgjtprQ6uyXeNFQb3lZARfIkQ==", 693117778))) {
            if (var0 != null) {
               BufferedReader var2 = new BufferedReader(new InputStreamReader(var0, Crypto.UTF8));

               String var3;
               while ((var3 = var2.readLine()) != null) {
                  int var4 = var3.indexOf(61);
                  if (var4 > 0) {
                     blobs.put(var3.substring(0, var4), Crypto.unb64(var3.substring(var4 + 1)));
                  }
               }
            }
         } catch (Exception var16) {
         }
      }
   }
}
