package com.snowy.auth;

import java.security.PublicKey;
import java.util.Base64;

public final class Keys {
   public static final String PUBLIC_KEY_B64 = "MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAEZCdaoWt88Q857d269dK738t9fwqlm8d7LT2K/JNbh+HRjVK3F3HtjEDhQzBj0oYmsSWl8Er5mzYgaw3zwn4UTw==";
   public static final String ACTIVATION_URL = System.getProperty("snowy.auth.url", "https://snowy.love/activate");
   private static PublicKey parsed;

   private Keys() {
   }

   public static PublicKey publicKey() {
      if (parsed == null) {
         parsed = Crypto.ecPublicKey(
            Base64.getDecoder()
               .decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAEZCdaoWt88Q857d269dK738t9fwqlm8d7LT2K/JNbh+HRjVK3F3HtjEDhQzBj0oYmsSWl8Er5mzYgaw3zwn4UTw==")
         );
      }

      return parsed;
   }
}
