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
import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_05587068;
import net.minecraft.unmapped.C_24866764;
import net.minecraft.unmapped.C_47909326;
import net.minecraft.unmapped.C_49122968;
import net.minecraft.unmapped.C_88014908;
import net.minecraft.unmapped.C_89996999;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class Recovered_4 {
   private static final Logger LOGGER = LogManager.getLogger(S.d("/pp/I8AWr5F8/Q/S", -1772520994));
   private static final Queue<Recovered_4.Entry> INBOUND = new ConcurrentLinkedQueue<>();
   private static final Queue<Recovered_4.Entry> OUTBOUND = new ConcurrentLinkedQueue<>();
   private static final ScheduledExecutorService TIMER = Executors.newSingleThreadScheduledExecutor(new ThreadFactory() {
      @Override
      public Thread newThread(Runnable var1) {
         Thread var2 = new Thread(var1, S.d("h4LjYmnjMqRkt3rjqo1jHwmt2VpjJV4PGxzm9s9sfsuSkQ==", 393010626));
         var2.setDaemon(true);
         return var2;
      }
   });
   private static volatile boolean on;
   private static volatile long delay;

   private Recovered_4() {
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

   public static boolean inbound(C_03562565<?> var0) {
      if (!on && INBOUND.isEmpty()) {
         return false;
      }

      hold(INBOUND, var0);
      return true;
   }

   public static boolean outbound(C_03562565<?> var0) {
      if (!on && OUTBOUND.isEmpty()) {
         return false;
      }

      hold(OUTBOUND, var0);
      return true;
   }

   private static void hold(Queue<Recovered_4.Entry> var0, C_03562565<?> var1) {
      long var2 = on ? delay : 0L;
      var0.add(new Recovered_4.Entry(var1, System.currentTimeMillis() + var2));
      TIMER.schedule(new Runnable() {
         @Override
         public void run() {
            Recovered_4.release(false);
         }
      }, var2, TimeUnit.MILLISECONDS);
   }

   private static void release(final boolean var0) {
      final Minecraft var1 = Minecraft.m_20213497();
      var1.m_78135006(
         new Runnable() {
            @Override
            public void run() {
               long var1x = System.currentTimeMillis();
               C_88014908 var3 = var1.m_55181026();
               C_05587068 var4 = var3 == null ? null : var3.m_35397109();

               Recovered_4.Entry var5;
               while ((var5 = Recovered_4.INBOUND.peek()) != null && (var0 || var5.due <= var1x)) {
                  Recovered_4.INBOUND.poll();
                  if (var3 != null) {
                     if (Recovered_4.repliesStraight(var5.packet)) {
                        Recovered_4.send(var4, var1x, true);
                     }

                     try {
                        var5.packet.m_04853589(var3);
                     } catch (Throwable var7) {
                        Recovered_4.LOGGER
                           .warn(
                              S.d("LYNyXBz50CojJKOWdiAxVqVLp499dOgTpQJaUI+5NdolbHK9ozrURYHM+ybk8gFO5SBUJwFa+3APcyW0hU0=", 1608880560),
                              new Object[]{var5.packet.getClass().getSimpleName(), var7}
                           );
                     }
                  }
               }

               Recovered_4.send(var4, var1x, var0);
            }
         }
      );
   }

   private static void send(C_05587068 var0, long var1, boolean var3) {
      Recovered_4.Entry var4;
      while ((var4 = OUTBOUND.peek()) != null && (var3 || var4.due <= var1)) {
         OUTBOUND.poll();
         if (var0 != null) {
            var0.m_48086380(var4.packet);
         }
      }
   }

   private static boolean repliesStraight(C_03562565<?> var0) {
      return var0 instanceof C_24866764 || var0 instanceof C_47909326 || var0 instanceof C_89996999;
   }

   static boolean inLobby(Minecraft var0) {
      if (var0.f_26407825 != null
         && var0.m_73689431() != null
         && var0.m_73689431().f_01631523 != null
         && var0.m_73689431().f_01631523.toLowerCase(Locale.ROOT).contains(S.d("V6RS4j2zvO0BIynGUmw=", -2094805016))) {
         List var1 = Recovered_36.getScoreboardLines();
         if (var1 != null && !var1.isEmpty()) {
            String var2 = strip((String)var1.get(0));
            if (var2.contains(S.d("DdTuPGu/liTmOKlqPPmyXw==", 1824867558))
               && !var2.contains(S.d("jY/cCU0ekDSdRNxW9jjEL+xwyzuNDLo9+wc1gEnw84zYSg==", 1854744474))
               && !var2.contains(S.d("rcbWZ26/746jc2Ur", 1747156163))) {
               for (int var3 = 1; var3 < var1.size(); var3++) {
                  String var4 = strip((String)var1.get(var3));
                  String[] var5 = var4.split(S.d("Y5Jxhg==", -569824185));
                  if (var5.length > 1) {
                     return var5[1].startsWith(S.d("VGo=", 1556291414));
                  }

                  if (var4.equals(S.d("jddKHRzXcxImhvtAxmHKx1dBxtw=", -247947588))
                     || var4.startsWith(S.d("CEIEVMhPYF3+RCHs4VS1Elkciark/A==", -824438842))
                     || var4.startsWith(S.d("Mjwo/1W5551ErWnd", -449277979))
                     || var4.startsWith(S.d("phaNnXZwqH99n8T9Q3I=", 276908235))) {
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
      return C_49122968.m_43649046(var0).replaceAll(S.d("BmRjLhWu9a2oT5sXT9a2aCFi7f8dwz3G", 151884117), "");
   }

   private static final class Entry {
      final C_03562565<?> packet;
      final long due;

      Entry(C_03562565<?> var1, long var2) {
         this.packet = var1;
         this.due = var2;
      }
   }
}
