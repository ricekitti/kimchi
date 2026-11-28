package com.snowy.util;

import com.snowy.z.b;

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
            running = b.inRunningGame();
         } catch (Throwable var3) {
            running = false;
         }
      }

      return running;
   }
}
