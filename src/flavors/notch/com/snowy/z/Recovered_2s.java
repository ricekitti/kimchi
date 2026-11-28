package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.util.Conditions;
import java.awt.Toolkit;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class Recovered_2s {
   private static final ExecutorService ASYNC_POOL = Executors.newCachedThreadPool(var0 -> {
      Thread var1 = new Thread(var0, S.d("mDPgMdM5TAL6y3y4rsm5eHKsYWjEkVb28gg=", 2060700611));
      var1.setDaemon(true);
      return var1;
   });
   private static final ScheduledExecutorService SCHEDULER = new ScheduledThreadPoolExecutor(1, var0 -> {
      Thread var1 = new Thread(var0, S.d("rZvBRYkG78rBNhVYSWqnoLqkWThfsEOq5karZufiV3KyKw==", -419245320));
      var1.setDaemon(true);
      return var1;
   });

   private Recovered_2s() {
   }

   public static void async(Runnable var0) {
      ASYNC_POOL.submit(var0);
   }

   public static void scheduleDelayed(Runnable var0, long var1) {
      SCHEDULER.schedule(var0, var1, TimeUnit.MILLISECONDS);
   }

   public static long time() {
      return System.currentTimeMillis();
   }

   public static void print(String var0) {
      if (var0.startsWith(S.d("8igPj33d5L8Li8M2Q90Io2RbSB5M9Q1ssMkpj5Pr/rBZrh1ie8l6f/ZO8/ZpRP2N1m8+ow==", 468634094))) {
         var0 = Conditions.prefix(S.d("ZkygoB+JN0Qk9A9bEHs=", -2064435150))
            + var0.substring(S.d("aMMu6AryOljdcmJvJ922CDdHlIjooq6YrH5My+WoGLSGnuY4ajKVBI1d/nKY3+dVqdJWAg==", 177647546).length());
      }

      String var1 = Recovered_3w.color(var0);
      ave var2 = ave.A();
      var2.a(() -> {
         if (var2.h != null) {
            var2.h.a(new fa(var1));
         }
      });
   }

   public static void log(String var0) {
      Recovered_3p.LOGGER.info(var0);
   }

   public static void log(String var0, Throwable var1) {
      Recovered_3p.LOGGER.warn(var0, var1);
   }

   public static void chat(String var0) {
      ave var1 = ave.A();
      var1.a(() -> {
         if (var1.h != null) {
            var1.h.e(var0);
         }
      });
   }

   public static void ping() {
      try {
         Toolkit.getDefaultToolkit().beep();
      } catch (Exception var1) {
      }
   }

   public static String getPlayerUuidNoDashes() {
      ave var0 = ave.A();
      return var0.h == null ? "" : var0.h.aK().toString().replace(S.d("J3A=", -1217208164), "");
   }

   public static String getScreenName() {
      ave var0 = ave.A();
      return var0.m == null ? "" : var0.m.getClass().getSimpleName();
   }

   public static boolean isChatScreen() {
      return isChatScreen(ave.A().m);
   }

   public static boolean isChatScreen(axu var0) {
      if (var0 == null) {
         return false;
      } else {
         return var0 instanceof awv ? true : var0.getClass().getSimpleName().toLowerCase(Locale.ROOT).contains(S.d("EkuWh14nR/A=", 226194150));
      }
   }
}
