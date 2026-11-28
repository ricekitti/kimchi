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
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.ChatComponentText;

public final class Recovered_2t {
   private static final ExecutorService ASYNC_POOL = Executors.newCachedThreadPool(var0 -> {
      Thread var1 = new Thread(var0, S.d("O9DhB4XKRihMuLRlWW511rjDzh+XVUOdJtA=", -2023338852));
      var1.setDaemon(true);
      return var1;
   });
   private static final ScheduledExecutorService SCHEDULER = new ScheduledThreadPoolExecutor(1, var0 -> {
      Thread var1 = new Thread(var0, S.d("lboNc9TJLNkHDt+YPwIT367dsGo8nWhoFBtT5jzxKAwhCQ==", -350741126));
      var1.setDaemon(true);
      return var1;
   });

   private Recovered_2t() {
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
      if (var0.startsWith(S.d("tiVdjRQNwkXf5hheXOERYPCTcmbOf1s7cMCWenn4ZzJMWeSU4LLpI4HcxH6oKppqKHTzkQ==", -547388954))) {
         var0 = Conditions.prefix(S.d("WzRkM58WirmQudoN/3s=", -1333714684))
            + var0.substring(S.d("BVuRDZ8j6VkdZmgj/GlrLuhsyPOKZhfTxcBj0I/pIKMhBvvVYSZk5npqU3KHtnI9w5rOog==", 670355800).length());
      }

      String var1 = Recovered_3w.color(var0);
      Minecraft var2 = Minecraft.func_71410_x();
      var2.func_152344_a(() -> {
         if (var2.field_71439_g != null) {
            var2.field_71439_g.func_145747_a(new ChatComponentText(var1));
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
      Minecraft var1 = Minecraft.func_71410_x();
      var1.func_152344_a(() -> {
         if (var1.field_71439_g != null) {
            var1.field_71439_g.func_71165_d(var0);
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
      Minecraft var0 = Minecraft.func_71410_x();
      return var0.field_71439_g == null ? "" : var0.field_71439_g.func_110124_au().toString().replace(S.d("AFk=", -277236584), "");
   }

   public static String getScreenName() {
      Minecraft var0 = Minecraft.func_71410_x();
      return var0.field_71462_r == null ? "" : var0.field_71462_r.getClass().getSimpleName();
   }

   public static boolean isChatScreen() {
      return isChatScreen(Minecraft.func_71410_x().field_71462_r);
   }

   public static boolean isChatScreen(GuiScreen var0) {
      if (var0 == null) {
         return false;
      } else {
         return var0 instanceof GuiChat ? true : var0.getClass().getSimpleName().toLowerCase(Locale.ROOT).contains(S.d("a32f3SbYqDA=", 268703436));
      }
   }
}
