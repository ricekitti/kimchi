package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;

public final class Recovered_1k {
   public static final String CAT = S.d("eDhJX3jIiuv0MWzbG6c=", 876561578);
   public static final String NAME = S.d("P0OJL1vJ8YFc196Xzv5nww==", 2049680430);
   public static final String DESCRIPTION = S.d("Z0UKr58ErqtOVey9yLO7jV5g6pdSD4Vy/bnq510xU9+EEjeYX2ei4Y2WilGzkgEHhywNa5bNFHrGFUe6bHnCRA==", 1437089806);
   private static Property master;

   private Recovered_1k() {
   }

   public static Property master(Configuration var0) {
      if (master == null) {
         master = var0.get(
            S.d("YaDK4WRNDoATKIG8dso=", 1190657518),
            S.d("iXiHBdZB/l4cRF98fIg=", 564395409),
            true,
            S.d("1gpJZ1MDnpZOk5xIk0FtDiu4DMDXT7j8rVYoKa4zkGq8d9HX5TtBGA0RBuTEgkIKRgeZUj/6jJnWIxuLEQOOWw==", -913146822)
         );
      }

      return master;
   }

   public static boolean on() {
      return master == null || master.getBoolean();
   }
}
