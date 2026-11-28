package com.snowy.util;

import com.snowy.auth.S;
import com.snowy.core.event.ClientDisconnectEvent;
import com.snowy.core.event.SubscribeEvent;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S01PacketJoinGame;
import net.minecraft.network.play.server.S07PacketRespawn;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.network.play.server.S27PacketExplosion;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class InboundPackets {
   private static final Logger LOGGER = LogManager.getLogger(S.d("9ggQRGs2wLjimVYL", 1589732291));
   private static final List<InboundPackets.Hold> HOLDS = new CopyOnWriteArrayList<>();
   private static final List<InboundPackets.Watcher> WATCHERS = new CopyOnWriteArrayList<>();
   private static final List<InboundPackets.Filter> FILTERS = new CopyOnWriteArrayList<>();
   private static final InboundPackets.Rule ALL = new InboundPackets.Rule() {
      @Override
      public boolean matches(Packet<?> var1) {
         return true;
      }
   };
   private static final InboundPackets.Rule SELF_KNOCKBACK = new InboundPackets.Rule() {
      @Override
      public boolean matches(Packet<?> var1) {
         return BufferPackets.isSelfKnockback(var1);
      }
   };
   private static final InboundPackets.Rule ALL_BUT_CONNECTION = new InboundPackets.Rule() {
      @Override
      public boolean matches(Packet<?> var1) {
         return !BufferPackets.isConnection(var1);
      }
   };
   private static final InboundPackets.Rule ALL_BUT_LIVE = new InboundPackets.Rule() {
      @Override
      public boolean matches(Packet<?> var1) {
         return !BufferPackets.isLive(var1);
      }
   };
   private static volatile long intercepted;
   private static final Map<String, Integer> HANDLED_WHILE_HELD = new ConcurrentHashMap<>();

   private InboundPackets() {
   }

   public static InboundPackets.Rule of(final Class<? extends Packet> var0) {
      return new InboundPackets.Rule() {
         @Override
         public boolean matches(Packet<?> var1) {
            return var0.isInstance(var1);
         }
      };
   }

   public static void watch(InboundPackets.Watcher var0) {
      WATCHERS.add(var0);
   }

   public static void unwatch(InboundPackets.Watcher var0) {
      WATCHERS.remove(var0);
   }

   public static void filter(InboundPackets.Filter var0) {
      FILTERS.add(var0);
   }

   public static InboundPackets.Hold hold(String var0, InboundPackets.Rule var1) {
      return add(new InboundPackets.Hold(var0, var1, 0));
   }

   public static InboundPackets.Hold holdNext(String var0, InboundPackets.Rule var1) {
      return add(new InboundPackets.Hold(var0, var1, 1));
   }

   public static InboundPackets.Hold holdAll(String var0) {
      return add(new InboundPackets.Hold(var0, ALL, 0));
   }

   public static InboundPackets.Hold holdSelfKnockback(String var0) {
      return add(new InboundPackets.Hold(var0, SELF_KNOCKBACK, 0));
   }

   public static InboundPackets.Hold holdAllButConnection(String var0) {
      return add(new InboundPackets.Hold(var0, ALL_BUT_CONNECTION, 0));
   }

   public static InboundPackets.Hold holdAllButLive(String var0) {
      return add(new InboundPackets.Hold(var0, ALL_BUT_LIVE, 0));
   }

   public static InboundPackets.Hold holdAllExcept(String var0, final boolean var1, final boolean var2) {
      return add(new InboundPackets.Hold(var0, new InboundPackets.Rule() {
         @Override
         public boolean matches(Packet<?> var1x) {
            if (var1 && var1x instanceof S12PacketEntityVelocity) {
               Minecraft var2x = Minecraft.func_71410_x();
               if (var2x.field_71439_g != null && ((S12PacketEntityVelocity)var1x).func_149412_c() == var2x.field_71439_g.func_145782_y()) {
                  return false;
               }
            }

            return !var2 || !(var1x instanceof S27PacketExplosion);
         }
      }, 0));
   }

   private static InboundPackets.Hold add(InboundPackets.Hold var0) {
      HOLDS.add(var0);
      return var0;
   }

   public static boolean wouldHold(Packet<?> var0) {
      for (InboundPackets.Hold var2 : HOLDS) {
         if (var2.wouldTake(var0)) {
            return true;
         }
      }

      return false;
   }

   public static void dropAll() {
      for (InboundPackets.Hold var1 : HOLDS) {
         var1.drop();
      }
   }

   public static List<InboundPackets.Hold> active() {
      return HOLDS;
   }

   public static boolean intercept(Packet<?> var0) {
      intercepted++;
      if ((var0 instanceof S01PacketJoinGame || var0 instanceof S07PacketRespawn) && !HOLDS.isEmpty()) {
         dropAll();
      }

      for (InboundPackets.Watcher var2 : WATCHERS) {
         try {
            var2.seen(var0);
         } catch (Throwable var5) {
            LOGGER.warn(
               S.d("GohG7Ig5lJ4cAxXCzaZmNlRmwLDndi4ON2lGFZYJVOUlPko0VABI4hhyPVeFaZUkjUr6N6XAEtKGjiu0wMQRetNXXNFeNQ==", -1162533278),
               new Object[]{var0.getClass().getSimpleName(), var5}
            );
         }
      }

      for (InboundPackets.Filter var8 : FILTERS) {
         try {
            if (var8.drop(var0)) {
               return true;
            }
         } catch (Throwable var4) {
            LOGGER.warn(
               S.d("r/pWDV0JTZBODGiyfwk+O3Tz9/otoGVJLO8lb7vJ7QcXVrsRrj/SNJFniiwlx/zoKjL2Wmf9pZU46Nf5Z671Va7wO/E=", -1038928989),
               new Object[]{var0.getClass().getSimpleName(), var4}
            );
         }
      }

      for (InboundPackets.Hold var9 : HOLDS) {
         if (var9.offer(var0)) {
            return true;
         }
      }

      return false;
   }

   public static long interceptedCount() {
      return intercepted;
   }

   public static void noteHandled(Packet<?> var0) {
      for (InboundPackets.Hold var2 : HOLDS) {
         if (var2.has(var0)) {
            String var3 = var0.getClass().getSimpleName();
            int var4 = var3.indexOf(S.d("fGQA6In7YtDxjWTm", -1672550159));
            var3 = var4 > 0 ? var3.substring(0, var4) : var3;
            Integer var5 = HANDLED_WHILE_HELD.get(var3);
            HANDLED_WHILE_HELD.put(var3, var5 == null ? 1 : var5 + 1);
            return;
         }
      }
   }

   public static String takeHandledWhileHeld() {
      StringBuilder var0 = new StringBuilder();

      for (Entry var2 : HANDLED_WHILE_HELD.entrySet()) {
         var0.append(var0.length() == 0 ? "" : S.d("FjpInw==", -1336386937)).append((String)var2.getKey()).append('x').append(var2.getValue());
      }

      HANDLED_WHILE_HELD.clear();
      return var0.toString();
   }

   public interface Filter {
      boolean drop(Packet<?> var1);
   }

   public static final class Hold {
      private final String name;
      private final InboundPackets.Rule rule;
      private final int limit;
      private final Queue<Packet<?>> queue = new ConcurrentLinkedQueue<>();
      private final Queue<Long> times = new ConcurrentLinkedQueue<>();
      private final long startedAt = System.currentTimeMillis();
      private int taken;
      private boolean open = true;

      private Hold(String var1, InboundPackets.Rule var2, int var3) {
         this.name = var1;
         this.rule = var2;
         this.limit = var3;
      }

      private synchronized boolean offer(Packet<?> var1) {
         if (this.open && (this.limit <= 0 || this.taken < this.limit)) {
            boolean var2;
            try {
               var2 = this.rule.matches(var1);
            } catch (Throwable var4) {
               InboundPackets.LOGGER
                  .warn(
                     S.d("aDv305w2SvU1h0+bD1MNggtYjGKsrfJFdLhRPW9HD6b4e5P6MvCTTVM3lk85VIvuC6EMztKS", 1352363828),
                     new Object[]{this.name, var1.getClass().getSimpleName(), var4}
                  );
               return false;
            }

            if (!var2) {
               return false;
            }

            this.taken++;
            this.times.add(System.currentTimeMillis());
            this.queue.add(var1);
            return true;
         } else {
            return false;
         }
      }

      private synchronized boolean wouldTake(Packet<?> var1) {
         if (this.open && (this.limit <= 0 || this.taken < this.limit)) {
            try {
               return this.rule.matches(var1);
            } catch (Throwable var3) {
               return false;
            }
         } else {
            return false;
         }
      }

      public String name() {
         return this.name;
      }

      boolean has(Packet<?> var1) {
         return this.queue.contains(var1);
      }

      public int size() {
         return this.queue.size();
      }

      public long heldMillis() {
         return System.currentTimeMillis() - this.startedAt;
      }

      public synchronized boolean isActive() {
         return this.open;
      }

      public void release() {
         synchronized (this) {
            this.open = false;
         }

         InboundPackets.HOLDS.remove(this);
         this.handleKept();
      }

      public void flush() {
         this.handleKept();
      }

      public void drop() {
         synchronized (this) {
            this.open = false;
         }

         InboundPackets.HOLDS.remove(this);
         synchronized (this) {
            this.queue.clear();
            this.times.clear();
         }
      }

      public long oldestMillis() {
         Long var1 = this.times.peek();
         return var1 == null ? 0L : System.currentTimeMillis() - var1;
      }

      public void flushOlderThan(final long var1) {
         final Minecraft var3 = Minecraft.func_71410_x();
         var3.func_152344_a(
            new Runnable() {
               @Override
               public void run() {
                  NetHandlerPlayClient var1x = var3.func_147114_u();
                  long var2 = System.currentTimeMillis() - var1;

                  while (true) {
                     Packet var4;
                     synchronized (Hold.this) {
                        Long var6 = Hold.this.times.peek();
                        if (var6 == null || var6 > var2) {
                           return;
                        }

                        Hold.this.times.poll();
                        var4 = Hold.this.queue.poll();
                     }

                     if (var4 != null && var1x != null) {
                        try {
                           var4.func_148833_a(var1x);
                        } catch (Throwable var8) {
                           InboundPackets.LOGGER
                              .warn(
                                 S.d("3A8fi1YX1TCAu+LhaSVJNap1n/CfVpKQCovRdNBbOvuZaM5RKw/RE1qvNmA9CkqgN7mbgtvI9Zs=", -1286412554),
                                 new Object[]{var4.getClass().getSimpleName(), var8}
                              );
                        }
                     }
                  }
               }
            }
         );
      }

      private void handleKept() {
         final Minecraft var1 = Minecraft.func_71410_x();
         var1.func_152344_a(
            new Runnable() {
               @Override
               public void run() {
                  NetHandlerPlayClient var1x = var1.func_147114_u();

                  while (true) {
                     Packet var2;
                     synchronized (Hold.this) {
                        var2 = Hold.this.queue.poll();
                        Hold.this.times.poll();
                     }

                     if (var2 == null) {
                        return;
                     }

                     if (var1x != null) {
                        try {
                           var2.func_148833_a(var1x);
                        } catch (Throwable var5) {
                           InboundPackets.LOGGER
                              .warn(
                                 S.d("cgbuKAbS2lG7tA/h+lQFgGtQfnuEEPc7riYD0WaX+RrDNJ+ACs7iH0IOduwg1jccRCoQGelsMHo=", -1778992953),
                                 new Object[]{var2.getClass().getSimpleName(), var5}
                              );
                        }
                     }
                  }
               }
            }
         );
      }
   }

   public static final class Lifecycle {
      @SubscribeEvent
      public void onDisconnect(ClientDisconnectEvent var1) {
         InboundPackets.dropAll();
      }
   }

   public interface Rule {
      boolean matches(Packet<?> var1);
   }

   public interface Watcher {
      void seen(Packet<?> var1);
   }
}
