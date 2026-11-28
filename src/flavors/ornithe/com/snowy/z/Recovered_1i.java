package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;

public final class Recovered_1i {
   public static final String CAT = S.d("en5jkhtx7JptTBUYT6I=", -1536180351);
   public static final String NAME = S.d("2ZZm6lZcB9fPXZC05TscIQ==", -1343033910);
   public static final String DESCRIPTION = S.d("yabW9/5yQZzOiVHS5oR/Z/9aXHdkRTOrEQFfNoYA255mrCElkyGZNj4xpqcFCXoy2fOpxj9l/eiYA134dqJ1vQ==", -497246267);
   private static Property master;

   private Recovered_1i() {
   }

   public static Property master(Configuration var0) {
      if (master == null) {
         master = var0.get(
            S.d("MGfDnyuySF2/rNrax04=", 1229581734),
            S.d("mQWm/9Qkh3QNwMJZavI=", -1632867065),
            true,
            S.d("WFADoVQmaPOQxIO2dxkr86KbR+wKs3jNwMt3DhO6N+q/JRbbcDAtcjt9iRMGW1JDx4nCZGmPqlg1BUM17Bk5jQ==", 368868239)
         );
      }

      return master;
   }

   public static boolean on() {
      return master == null || master.getBoolean();
   }
}
