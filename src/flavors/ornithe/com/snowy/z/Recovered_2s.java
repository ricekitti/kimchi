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
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_63704535;
import net.minecraft.unmapped.C_69136080;
import net.minecraft.unmapped.C_85740840;

public final class Recovered_2s {
   private static final ExecutorService ASYNC_POOL = Executors.newCachedThreadPool(var0 -> {
      Thread var1 = new Thread(var0, S.d("nr+tEQveW4AlJSxKUxvCGdK3BVi+W7OIihI=", 574057767));
      var1.setDaemon(true);
      return var1;
   });
   private static final ScheduledExecutorService SCHEDULER = new ScheduledThreadPoolExecutor(1, var0 -> {
      Thread var1 = new Thread(var0, S.d("GvngT5or20gut5XO/F6ve32kPgBX4Cum0sS8aSPaOFjimg==", 2076020613));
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
      if (var0.startsWith(S.d("6Q29UFagsvAJSwSaXLN7LZHmRO/zSzsF2xxuecb9TM07YCdHvp1icdlvqYqYlMxwZR6IIA==", -1493797102))) {
         var0 = Conditions.prefix(S.d("H8RWkji64TqmLWb7v7o=", -948596269))
            + var0.substring(S.d("UNeiLUiCA2unugVsXbGoVGL1pW0wYdBclHJCt3zj+GdCg9fP3xmUC5ZCOEL7Wm02dPB7/A==", 2061333118).length());
      }

      String var1 = Recovered_3w.color(var0);
      Minecraft var2 = Minecraft.m_20213497();
      var2.m_78135006(() -> {
         if (var2.f_28396371 != null) {
            var2.f_28396371.m_28323918(new C_69136080(var1));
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
      Minecraft var1 = Minecraft.m_20213497();
      var1.m_78135006(() -> {
         if (var1.f_28396371 != null) {
            var1.f_28396371.m_83442988(var0);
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
      Minecraft var0 = Minecraft.m_20213497();
      return var0.f_28396371 == null ? "" : var0.f_28396371.m_90846921().toString().replace(S.d("dag=", -1423198813), "");
   }

   public static String getScreenName() {
      Minecraft var0 = Minecraft.m_20213497();
      return var0.f_70816363 == null ? "" : var0.f_70816363.getClass().getSimpleName();
   }

   public static boolean isChatScreen() {
      return isChatScreen(Minecraft.m_20213497().f_70816363);
   }

   public static boolean isChatScreen(C_85740840 var0) {
      if (var0 == null) {
         return false;
      } else {
         return var0 instanceof C_63704535 ? true : var0.getClass().getSimpleName().toLowerCase(Locale.ROOT).contains(S.d("eG6JHzCM/Us=", -1626385123));
      }
   }
}
