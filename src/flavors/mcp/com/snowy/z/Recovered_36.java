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

public final class Recovered_36 {
   private static final ExecutorService ASYNC_POOL = Executors.newCachedThreadPool(var0 -> {
      Thread var1 = new Thread(var0, S.d("9E98PDG5c8Op+OM4tXy0nuJNWHgkSvD6wos=", -1532281273));
      var1.setDaemon(true);
      return var1;
   });
   private static final ScheduledExecutorService SCHEDULER = new ScheduledThreadPoolExecutor(1, var0 -> {
      Thread var1 = new Thread(var0, S.d("OEU9zD7K15vY/mY4H6VOp5wd1DtCUZtPHte0F5gKfORfIA==", 1024725445));
      var1.setDaemon(true);
      return var1;
   });

   private Recovered_36() {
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
      if (var0.startsWith(S.d("4DG7FZApzgAQGNNpRA+99VSOklsbGnrSIWwn05keebdjQhH7r9l0ozR23gCwv5H2ceTndQ==", 153585360))) {
         var0 = Conditions.prefix(S.d("fFesqHokJhZFqEofn04=", -563246422))
            + var0.substring(S.d("aSkv59icuw3FR7SZvU2LXBjY2eqmXb24oW6+zeJYM5HpKe+U03sVoj9GWrzs4wbL87VQvA==", -15210308).length());
      }

      String var1 = Recovered_3j.color(var0);
      Minecraft var2 = Minecraft.getMinecraft();
      var2.addScheduledTask(() -> {
         if (var2.thePlayer != null) {
            var2.thePlayer.addChatMessage(new ChatComponentText(var1));
         }
      });
   }

   public static void log(String var0) {
      Recovered_3a.LOGGER.info(var0);
   }

   public static void log(String var0, Throwable var1) {
      Recovered_3a.LOGGER.warn(var0, var1);
   }

   public static void chat(String var0) {
      Minecraft var1 = Minecraft.getMinecraft();
      var1.addScheduledTask(() -> {
         if (var1.thePlayer != null) {
            var1.thePlayer.sendChatMessage(var0);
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
      Minecraft var0 = Minecraft.getMinecraft();
      return var0.thePlayer == null ? "" : var0.thePlayer.getUniqueID().toString().replace(S.d("bHM=", -1072936088), "");
   }

   public static String getScreenName() {
      Minecraft var0 = Minecraft.getMinecraft();
      return var0.currentScreen == null ? "" : var0.currentScreen.getClass().getSimpleName();
   }

   public static boolean isChatScreen() {
      return isChatScreen(Minecraft.getMinecraft().currentScreen);
   }

   public static boolean isChatScreen(GuiScreen var0) {
      if (var0 == null) {
         return false;
      } else {
         return var0 instanceof GuiChat ? true : var0.getClass().getSimpleName().toLowerCase(Locale.ROOT).contains(S.d("9GDGgMl37mU=", -708207876));
      }
   }
}
