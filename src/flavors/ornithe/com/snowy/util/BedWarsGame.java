package com.snowy.util;

import com.snowy.z.Recovered_8;

public final class BedWarsGame {
   private static long readAt;
   private static boolean running;

   private BedWarsGame() {
   }

   public static boolean running() {
      long var0 = System.currentTimeMillis();
      if (var0 - readAt >= 500L) {
         readAt = var0;

         try {
            running = Recovered_8.inRunningGame();
         } catch (Throwable var3) {
            running = false;
         }
      }

      return running;
   }
}
