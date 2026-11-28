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

public final class Recovered_3 {
   private static final Logger LOGGER = LogManager.getLogger(S.d("raFXtM7Cp+KurHM8", -2135102432));
   private static final Queue<Recovered_3.Entry> INBOUND = new ConcurrentLinkedQueue<>();
   private static final Queue<Recovered_3.Entry> OUTBOUND = new ConcurrentLinkedQueue<>();
   private static final ScheduledExecutorService TIMER = Executors.newSingleThreadScheduledExecutor(new ThreadFactory() {
      @Override
      public Thread newThread(Runnable var1) {
         Thread var2 = new Thread(var1, S.d("eg3yfLPNdwomatq3xj0pxvFJcsUPr9FVPCM5XPalpnGdVw==", -92677681));
         var2.setDaemon(true);
         return var2;
      }
   });
   private static volatile boolean on;
   private static volatile long delay;

   private Recovered_3() {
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

   private static void hold(Queue<Recovered_3.Entry> var0, Packet<?> var1) {
      long var2 = on ? delay : 0L;
      var0.add(new Recovered_3.Entry(var1, System.currentTimeMillis() + var2));
      TIMER.schedule(new Runnable() {
         @Override
         public void run() {
            Recovered_3.release(false);
         }
      }, var2, TimeUnit.MILLISECONDS);
   }

   private static void release(final boolean var0) {
      final Minecraft var1 = Minecraft.func_71410_x();
      var1.func_152344_a(
         new Runnable() {
            @Override
            public void run() {
               long var1x = System.currentTimeMillis();
               NetHandlerPlayClient var3 = var1.func_147114_u();
               NetworkManager var4 = var3 == null ? null : var3.func_147298_b();

               Recovered_3.Entry var5;
               while ((var5 = Recovered_3.INBOUND.peek()) != null && (var0 || var5.due <= var1x)) {
                  Recovered_3.INBOUND.poll();
                  if (var3 != null) {
                     if (Recovered_3.repliesStraight(var5.packet)) {
                        Recovered_3.send(var4, var1x, true);
                     }

                     try {
                        var5.packet.func_148833_a(var3);
                     } catch (Throwable var7) {
                        Recovered_3.LOGGER
                           .warn(
                              S.d("+A+hjUyWTOg80iUwoP9a/FKBwAW8rI4FghIv4FdWGOIR9LPnlM8zFT1lRhglh6OjSggCTJLYR9ArjrSqMUc=", 1301191593),
                              new Object[]{var5.packet.getClass().getSimpleName(), var7}
                           );
                     }
                  }
               }

               Recovered_3.send(var4, var1x, var0);
            }
         }
      );
   }

   private static void send(NetworkManager var0, long var1, boolean var3) {
      Recovered_3.Entry var4;
      while ((var4 = OUTBOUND.peek()) != null && (var3 || var4.due <= var1)) {
         OUTBOUND.poll();
         if (var0 != null) {
            var0.func_179290_a(var4.packet);
         }
      }
   }

   private static boolean repliesStraight(Packet<?> var0) {
      return var0 instanceof S08PacketPlayerPosLook || var0 instanceof S01PacketJoinGame || var0 instanceof S48PacketResourcePackSend;
   }

   static boolean inLobby(Minecraft var0) {
      if (var0.field_71441_e != null
         && var0.func_147104_D() != null
         && var0.func_147104_D().field_78845_b != null
         && var0.func_147104_D().field_78845_b.toLowerCase(Locale.ROOT).contains(S.d("SiUBzAnM/USa0WmaA2U=", -814293540))) {
         List var1 = Recovered_36.getScoreboardLines();
         if (var1 != null && !var1.isEmpty()) {
            String var2 = strip((String)var1.get(0));
            if (var2.contains(S.d("foMyEbvsohZ63S7N4cjrSg==", 1855162925))
               && !var2.contains(S.d("ka5nmgaO+M9yhSrVbQg8dUl5Yf4AAYetLkRdDT4t/8MCnA==", 1327952837))
               && !var2.contains(S.d("HnQZfehw6vAvxvdz", 1491226242))) {
               for (int var3 = 1; var3 < var1.size(); var3++) {
                  String var4 = strip((String)var1.get(var3));
                  String[] var5 = var4.split(S.d("PuKy1A==", 960831668));
                  if (var5.length > 1) {
                     return var5[1].startsWith(S.d("ins=", 1028367071));
                  }

                  if (var4.equals(S.d("sCnOX4l6JU0HQKBKijdy7iUEt0Q=", 948762821))
                     || var4.startsWith(S.d("9En6ANj9dCFtJsNR7FT9m4nZKitWSQ==", -1071246082))
                     || var4.startsWith(S.d("lWRmuczF0uJIgMfn", 1924083969))
                     || var4.startsWith(S.d("bOiRkN7b0D4f+zfBElo=", 397162804))) {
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
      return EnumChatFormatting.func_110646_a(var0).replaceAll(S.d("MEPCMmQVQ+wQKu/+szYoHpaU98wz0j3D", 860481757), "");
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
