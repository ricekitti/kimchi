package com.snowy.auth;

import java.security.PublicKey;
import java.util.Base64;

public final class Keys {
   public static final String PUBLIC_KEY_B64 = S.d(
      "qO9IjyYEwMj+LDvwIaHjtiAM1yjGjLJJzlMvWbAyy88OSOGI1W7u7XZTCOqgENIkq4M42bOM7kSi69uNxl/6CN09FA6qp8nBGog24B9A6O3Cb33Qnz+pdqTB97c6b5eiiFB81zlAxrCtiUHE6keU1ruTQURlAXtYTOSrn/S9XyJRbzy/2aiFjgHhMxsxjhaDcikCENxvTmkBds/xibWZ50ZTpEyqLU33qEfFHXWcCIDOP5VAsoir6ohi2QMbELKxLY+MikrU+sNJJVHKy9NqpPvz0yrQMz602Y/tYM4IuFPkl2JXPCYSgfgpnYaQVUdq6qczXT/tfsI=",
      1360084481
   );
   public static final String ACTIVATION_URL = System.getProperty(
      S.d("NDVOrKANvvuDoMdRXOSjQdE+gmtUcgwxgBs0zw==", -728622674), S.d("+l4Iukx2gTumGhN0cCCfoFvuDFu68rN4uFBgjdrNNMczLKgSz+tMdqKV8C9aD53j7+FWQ+zr", -1058778151)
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
                     "LIpCCMse70+dOKInO3QfdpqlvjKbMxrcoDGe3oVTXdU5QE7b+OmJk8rqw6TVzGCMBGCermOl6JaS7jdr03HBqH6bfn15cINJiQJEHpTDfev7qv6Z+BVvNLRnA80H6Ce61fKdzjDYOWdauUSp1a8HBLEdVXW53hn+XfPJPs2aCNh56hC4oI+7h/tPV/4TmZ6/6p3tnQbjYN8gIOzE7PFIyk7YrVp9WSzAEVXgzGMw7ZpQ1wFopPcnuePYaLrSjD8g3LTj7gdyC5STNxPnwcWf9ziSNyEWjGNZnRNLOXjWARM9shBfWcNPGdt+VFp3gFFVNO56+/Iic/4=",
                     -1659295670
                  )
               )
         );
      }

      return parsed;
   }
}
