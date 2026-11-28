package com.snowy.auth;

import java.security.PublicKey;
import java.util.Base64;

public final class Keys {
   public static final String PUBLIC_KEY_B64 = S.d(
      "pATRuxUTdwsAKLisdmCQmqmniVJKAbzyqkULyQQFiCm47XLP3kHa8ZQHHiA2l++l8V6AkpRfk9/arPFjZ9oaAfWl2dDRAA3vh7AFvMXF5Zn69NJGoeJDOJklBzrXOxd+PBt6y/ilZW2+Ect54SSSKtISJT2QQX8h2CiCv/vqUjuMrTS+AR26ThV3fw8N/y36QsbNlhGf6WqnuZASkI396UfCQ5EQUUSpQZnQL4iwhHkSSSNv73oACncnuwaBRCIbkORHHkrDDwTz49du0jN/MWxuSi/MTRUmL4NfiWH0yBQVvs9p9IiTFhZUkn7ccbVBLc0Bj0bZMRs=",
      -942955288
   );
   public static final String ACTIVATION_URL = System.getProperty(
      S.d("wvTuzvWBt5bBiw02s5GJA1HE1ZdN75GIDrLQOA==", 803660687), S.d("wHVZz+o67Lviif3JVKgBN7X/NcEWG0KiV4RccEYQ5a++iNym3Bd9E5etyzu/w1bUM/6AC2rY", 1542326339)
   );
   private static PublicKey parsed;

   private Keys() {
   }

   public static PublicKey publicKey() {
      if (parsed == null) {
         parsed = Crypto.ecPublicKey(
            Base64.getDecoder()
               .decode(
                  S.d(
                     "9Fv4e5Zm8moStdxAKPze0l3RzIYGo1tD1vYYQ3TtKq1GjhADRJoU4VdjZyybbU5a0/hZrEMN91aE1ws6Osdy6a7xjGQzV+67Sk3IL32bzig7olDf2u7o32IrCN9do2yabGpi35kpqGaVI5W4N+8R1smpwGg8MNHjnT1HxRGflwdDydOCFNE69MmDfaTj/jhQKzHpYGpDmJjLN9WDWxJxGh+P3+fn3ZhjWquuZxxvqNamRaVOpRVGXRLVD0Lnvj+phNmfMUjwnGh3gxzjVhN718hc4YHiDluBJkhBr7maUfsnBHZ9yHGRCfbMxj7Lu7zRCZ5ehc370sc=",
                     1457523965
                  )
               )
         );
      }

      return parsed;
   }
}
