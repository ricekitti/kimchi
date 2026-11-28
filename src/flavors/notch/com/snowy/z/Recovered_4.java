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
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class Recovered_4 {
   private static final Logger LOGGER = LogManager.getLogger(S.d("VhfCw4EgkVSr0dyM", -361197003));
   private static final Queue<Recovered_4.Entry> INBOUND = new ConcurrentLinkedQueue<>();
   private static final Queue<Recovered_4.Entry> OUTBOUND = new ConcurrentLinkedQueue<>();
   private static final ScheduledExecutorService TIMER = Executors.newSingleThreadScheduledExecutor(new ThreadFactory() {
      @Override
      public Thread newThread(Runnable var1) {
         Thread var2 = new Thread(var1, S.d("dHQvLd6KiwBcVWj7bpCjs+OD/SWoyEDb3YlGuHrgD54jlw==", 1553149649));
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

   public static boolean inbound(ff<?> var0) {
      if (!on && INBOUND.isEmpty()) {
         return false;
      }

      hold(INBOUND, var0);
      return true;
   }

   public static boolean outbound(ff<?> var0) {
      if (!on && OUTBOUND.isEmpty()) {
         return false;
      }

      hold(OUTBOUND, var0);
      return true;
   }

   private static void hold(Queue<Recovered_4.Entry> var0, ff<?> var1) {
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
      final ave var1 = ave.A();
      var1.a(
         new Runnable() {
            @Override
            public void run() {
               long var1x = System.currentTimeMillis();
               bcy var3 = var1.u();
               ek var4 = var3 == null ? null : var3.a();

               Recovered_4.Entry var5;
               while ((var5 = Recovered_4.INBOUND.peek()) != null && (var0 || var5.due <= var1x)) {
                  Recovered_4.INBOUND.poll();
                  if (var3 != null) {
                     if (Recovered_4.repliesStraight(var5.packet)) {
                        Recovered_4.send(var4, var1x, true);
                     }

                     try {
                        var5.packet.a(var3);
                     } catch (Throwable var7) {
                        Recovered_4.LOGGER
                           .warn(
                              S.d("GhOrlJQnwrKz5PM/+1gff6KfRjYPI1dsMV7C7KX4btXbzRM3PYhrJyh6zZuujAhZaIdODLZ0aaiNtoLThBg=", -1075525628),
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

   private static void send(ek var0, long var1, boolean var3) {
      Recovered_4.Entry var4;
      while ((var4 = OUTBOUND.peek()) != null && (var3 || var4.due <= var1)) {
         OUTBOUND.poll();
         if (var0 != null) {
            var0.a(var4.packet);
         }
      }
   }

   private static boolean repliesStraight(ff<?> var0) {
      return var0 instanceof fi || var0 instanceof gt || var0 instanceof hd;
   }

   static boolean inLobby(ave var0) {
      if (var0.f != null && var0.D() != null && var0.D().b != null && var0.D().b.toLowerCase(Locale.ROOT).contains(S.d("IujfcwhJ9SktUQ7/kiU=", -1634109961))) {
         List var1 = Recovered_36.getScoreboardLines();
         if (var1 != null && !var1.isEmpty()) {
            String var2 = strip((String)var1.get(0));
            if (var2.contains(S.d("mQCrFz05q/Nd7BfgsslO7w==", 2005695048))
               && !var2.contains(S.d("cHytL9dJKadMnz6DKZQPLTEcFuwo+sEznEDKYKcM4mnWjQ==", 1086550916))
               && !var2.contains(S.d("28cMLMlPguLrT2Co", 418415772))) {
               for (int var3 = 1; var3 < var1.size(); var3++) {
                  String var4 = strip((String)var1.get(var3));
                  String[] var5 = var4.split(S.d("wwPGcg==", -1566482082));
                  if (var5.length > 1) {
                     return var5[1].startsWith(S.d("o8A=", 1611174031));
                  }

                  if (var4.equals(S.d("6NoSQegRQQ6JI9xLhE8CtXh7ljc=", -1748742646))
                     || var4.startsWith(S.d("6em6LvZZpuPwgHTLKskqKgwCxlJ3xQ==", -406866168))
                     || var4.startsWith(S.d("DnyyEpHDr7jJJSoy", 505961361))
                     || var4.startsWith(S.d("eGNuLbo5hGevDSWgRwc=", -1550749148))) {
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
      return a.a(var0).replaceAll(S.d("TGXMHQTgPZv+WAcGb0apAsoFl9MvFbxv", 1068585651), "");
   }

   private static final class Entry {
      final ff<?> packet;
      final long due;

      Entry(ff<?> var1, long var2) {
         this.packet = var1;
         this.due = var2;
      }
   }
}
