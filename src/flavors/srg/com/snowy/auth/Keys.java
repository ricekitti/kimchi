package com.snowy.auth;

import java.security.PublicKey;
import java.util.Base64;

public final class Keys {
   public static final String PUBLIC_KEY_B64 = S.d(
      "0CWqDQv9euxTkQ0aySd9gp9QacPjEtSHS0kM2CE/nhq5XFuf9sA3OjSWzuhhWxkWPecRkhEZlaKoNjudp+V+n7o3+rDJQwTZ56Zr4tqk5IcZjLJkMKNXh2/wnPAcwO1/5Q/xprK25/eGLT74h2TP3n8Jm1BkD/V/SODNx7wvi56Fc5I6dYVLAlmSnYD5BfW2OLFJkLFS9tY0TQhpvBF6reD68B3BSFh+0xs3f7cONxQkdMqlR6Bq1GZwwBazeq3vlY2j2QaKzxIJ6zWC/u828te9AXmwnHNMDTssAehSTz3aIfQTKnQvYFVC06r48TzJF1lG8CGqP/g=",
      2090743032
   );
   public static final String ACTIVATION_URL = System.getProperty(
      S.d("ji0B6Dr8izh6WIf9YFwjupYMBaMu0NHnWCB1PA==", -1408793280), S.d("ufstbbssq9JNbrLhlhsXxYIr5uv1YMMNCOmVpNmmlx/3KGRvweS+jNXh4Y+0ARM6oxCsuW/f", 1821292861)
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
                     "FOlZlfMf35vgvbq7wT1ZeK6VRmqxaSk91xIvr01gwPAiMVMOhTh7GbPBqnGZpIDVOwScBNHfq4tgdcnc0PGS0iQuiZnRkuyETurtINV26v4Ysi4odhE7y9JK9gLaPk1V/N9wNOgZX1eXCqEZlG1HWBzme0+sanj4s2R1y31H2LJKnkBYG63Ag+JpJvuxb7YAHZPgOQFNXRYawyI80jnzIe4xPr7KtT/VJI4cF37d7I3Uk9/bFxmk5xgyq3OaL8SB9WFsDDxJNJMyFPltZ4pQj0r3Nv4GyPvRQ6Ck/M2QobOcBvsPvhKDIu2TgFa6962wIGIFooCjYO0=",
                     -2047031635
                  )
               )
         );
      }

      return parsed;
   }
}
