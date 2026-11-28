package com.snowy.auth;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

public final class Vault {
   private static final String RESOURCE = "/assets/snowy/vault.bin";
   private static Map<String, byte[]> blobs;
   private static final Map<String, String> OPENED = new HashMap<>();
   private static volatile byte[] contentKey;

   private Vault() {
   }

   static void unlock(byte[] key) {
      contentKey = key;
   }

   static boolean unlocked() {
      return contentKey != null;
   }

   public static synchronized String get(String name, String fallback) {
      String cached = OPENED.get(name);
      if (cached != null) {
         return cached;
      } else {
         load();
         byte[] blob = blobs.get(name);
         if (blob != null && contentKey != null) {
            byte[] plain = Crypto.aesGcmOpen(contentKey, blob);
            String value = plain != null ? new String(plain, Crypto.UTF8) : fallback;
            OPENED.put(name, value);
            return value;
         } else {
            return fallback;
         }
      }
   }

   private static synchronized void load() {
      if (blobs == null) {
         blobs = new HashMap<>();

         try (InputStream in = Vault.class.getResourceAsStream("/assets/snowy/vault.bin")) {
            if (in != null) {
               BufferedReader r = new BufferedReader(new InputStreamReader(in, Crypto.UTF8));

               String line;
               while ((line = r.readLine()) != null) {
                  int eq = line.indexOf(61);
                  if (eq > 0) {
                     blobs.put(line.substring(0, eq), Crypto.unb64(line.substring(eq + 1)));
                  }
               }
            }
         } catch (Exception var16) {
         }
      }
   }
}
