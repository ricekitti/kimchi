package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;

public final class Recovered_1i {
   public static final String CAT = S.d("ACNPs6+NWX2jVNcg4L0=", 784522137);
   public static final String NAME = S.d("PGtAE+67rd9/sAfBI8sWEA==", 425359394);
   public static final String DESCRIPTION = S.d("lVLACxLNpl+TtTmoqH2fgAuhXMKe+j9OZUBzv1luwJEVSoYVvXXMBQ/KnLJ4KTZjEmWhD13QIKKaEOHBoQuwkA==", -109354860);
   private static Property master;

   private Recovered_1i() {
   }

   public static Property master(Configuration var0) {
      if (master == null) {
         master = var0.get(
            S.d("PxBZ3X5t0M84x48PyqA=", -1696321048),
            S.d("5W6qwQ3jH6eKJASa7xU=", 2048346388),
            true,
            S.d("lt7YDBVhqYniu/O4cHGqcvbKbtJ+Kj7hvyD7MdEE/Kv8ZJbe/ioZQOTtTJ1JmxE85SBCitKdE1Xi1CTwxprUlg==", -874548112)
         );
      }

      return master;
   }

   public static boolean on() {
      return master == null || master.getBoolean();
   }
}
