package com.snowy.z;

import com.snowy.auth.S;
import java.util.List;
import java.util.Locale;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S01PacketJoinGame;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.network.play.server.S48PacketResourcePackSend;
import net.minecraft.util.EnumChatFormatting;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class Recovered_2s {
   private static final Logger LOGGER = LogManager.getLogger(S.d("BjDr6LOGp73m8f5W", -1478369153));
   private static final Queue<Recovered_2s.Entry> INBOUND = new ConcurrentLinkedQueue<>();
   private static final Queue<Recovered_2s.Entry> OUTBOUND = new ConcurrentLinkedQueue<>();
   private static final ScheduledExecutorService TIMER = Executors.newSingleThreadScheduledExecutor(new ThreadFactory() {
      @Override
      public Thread newThread(Runnable var1) {
         Thread var2 = new Thread(var1, S.d("R41J6ZMKXqrJR6F8/vNh26RkHdH/PB3ukBh80NDcmtT9aA==", -330284269));
         var2.setDaemon(true);
         return var2;
      }
   });
   private static volatile boolean on;
   private static volatile long delay;

   private Recovered_2s() {
   }

   static void set(boolean var0, long var1) {
      boolean var3 = on;
      delay = var1;
      on = var0;
      if (var3 && !var0) {
         release(true);
      }
   }

   static void clear() {
      on = false;
      INBOUND.clear();
      OUTBOUND.clear();
   }

   public static boolean inbound(Packet<?> var0) {
      if (!on && INBOUND.isEmpty()) {
         return false;
      }

      hold(INBOUND, var0);
      return true;
   }

   public static boolean outbound(Packet<?> var0) {
      if (!on && OUTBOUND.isEmpty()) {
         return false;
      }

      hold(OUTBOUND, var0);
      return true;
   }

   private static void hold(Queue<Recovered_2s.Entry> var0, Packet<?> var1) {
      long var2 = on ? delay : 0L;
      var0.add(new Recovered_2s.Entry(var1, System.currentTimeMillis() + var2));
      TIMER.schedule(new Runnable() {
         @Override
         public void run() {
            Recovered_2s.release(false);
         }
      }, var2, TimeUnit.MILLISECONDS);
   }

   private static void release(final boolean var0) {
      final Minecraft var1 = Minecraft.getMinecraft();
      var1.addScheduledTask(
         new Runnable() {
            @Override
            public void run() {
               long var1x = System.currentTimeMillis();
               NetHandlerPlayClient var3 = var1.getNetHandler();
               NetworkManager var4 = var3 == null ? null : var3.getNetworkManager();

               Recovered_2s.Entry var5;
               while ((var5 = Recovered_2s.INBOUND.peek()) != null && (var0 || var5.due <= var1x)) {
                  Recovered_2s.INBOUND.poll();
                  if (var3 != null) {
                     if (Recovered_2s.repliesStraight(var5.packet)) {
                        Recovered_2s.send(var4, var1x, true);
                     }

                     try {
                        var5.packet.processPacket(var3);
                     } catch (Throwable var7) {
                        Recovered_2s.LOGGER
                           .warn(
                              S.d("rYSmuFnVAqAS4Wfa+kJNJCuGOc77Vwa/GKGTaiybQ3TL/BTNSTa2AHaYtDE9najTJEFm4+R+94kuKr1khI4=", -454526805),
                              new Object[]{var5.packet.getClass().getSimpleName(), var7}
                           );
                     }
                  }
               }

               Recovered_2s.send(var4, var1x, var0);
            }
         }
      );
   }

   private static void send(NetworkManager var0, long var1, boolean var3) {
      Recovered_2s.Entry var4;
      while ((var4 = OUTBOUND.peek()) != null && (var3 || var4.due <= var1)) {
         OUTBOUND.poll();
         if (var0 != null) {
            var0.sendPacket(var4.packet);
         }
      }
   }

   private static boolean repliesStraight(Packet<?> var0) {
      return var0 instanceof S08PacketPlayerPosLook || var0 instanceof S01PacketJoinGame || var0 instanceof S48PacketResourcePackSend;
   }

   static boolean inLobby(Minecraft var0) {
      if (var0.theWorld != null
         && var0.getCurrentServerData() != null
         && var0.getCurrentServerData().serverIP != null
         && var0.getCurrentServerData().serverIP.toLowerCase(Locale.ROOT).contains(S.d("+D5rK5JHU1R4FXEDd30=", 855511109))) {
         List var1 = Recovered_3r.getScoreboardLines();
         if (var1 != null && !var1.isEmpty()) {
            String var2 = strip((String)var1.get(0));
            if (var2.contains(S.d("qKU/xwgELOo47rWtn62FyQ==", 262479425))
               && !var2.contains(S.d("ETFezZounh+wiulnW0HKttGzFcEQHtUVyjHKEFKrHWCgJQ==", -628762188))
               && !var2.contains(S.d("z5/Q55KmqTUQrfSB", 907595346))) {
               for (int var3 = 1; var3 < var1.size(); var3++) {
                  String var4 = strip((String)var1.get(var3));
                  String[] var5 = var4.split(S.d("+nHp8Q==", -77715637));
                  if (var5.length > 1) {
                     return var5[1].startsWith(S.d("HYM=", 356758828));
                  }

                  if (var4.equals(S.d("wBwJ1/7+ey30uqESVHvusz18Nx0=", 2082639332))
                     || var4.startsWith(S.d("GlZL/GvFoKOc3JU1MLk9b27NflrODA==", -986936968))
                     || var4.startsWith(S.d("Kd+TEYybnW0bHVRy", -1370322149))
                     || var4.startsWith(S.d("gNsgJu5POVOIazmb/aY=", 1765999232))) {
                     return false;
                  }
               }

               return false;
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static String strip(String var0) {
      return EnumChatFormatting.getTextWithoutFormattingCodes(var0).replaceAll(S.d("8nmvENpkGoAryRYx6nWbFnDkcAUnxBVa", -1980681551), "");
   }

   private static final class Entry {
      final Packet<?> packet;
      final long due;

      Entry(Packet<?> var1, long var2) {
         this.packet = var1;
         this.due = var2;
      }
   }
}
