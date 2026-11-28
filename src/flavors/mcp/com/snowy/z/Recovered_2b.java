package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;

public final class Recovered_2b {
   public static final String CAT = S.d("8SeVsbaoxtZl7lQGvpc=", -1711722018);
   public static final String NAME = S.d("9kZcRwwH7Mpnj0AOr32BYg==", 1151343343);
   public static final String DESCRIPTION = S.d("PFuQIVUdOFddTJKw3OpCjENRfQTK4QrlvgTv4vavsneq5X1qmTvTHvD/LXGUpiLjIuzQRm7ZFhE6bQXfodesGg==", 1651052518);
   private static Property master;

   private Recovered_2b() {
   }

   public static Property master(Configuration var0) {
      if (master == null) {
         master = var0.get(
            S.d("vTZSpLuyv/Qqvzb8l7o=", 2016985823),
            S.d("kICjWu9NdvwASJgkBkY=", -263345170),
            true,
            S.d("IgPPPV3J8uamwWM9EE+Hue7+AvK0gcAbbWHP5Vb00cigN80iZ9ZAJvC3t+aCNzxPEjUrn2I8itsN5UQ+iuln4g==", -648808033)
         );
      }

      return master;
   }

   public static boolean on() {
      return master == null || master.getBoolean();
   }
}
