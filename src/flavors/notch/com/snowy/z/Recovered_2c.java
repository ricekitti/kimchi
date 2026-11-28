package com.snowy.z;

import com.snowy.auth.S;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentLinkedQueue;

public final class Recovered_2c {
   static final String FAST_MINE = S.d("laOIjn0AwE4pLCQwGK+Gfiea", 146378028);
   static final String NO_BREAK_DELAY = S.d("cVdvh2Bq3uOFEJ/qbBeVa0SWtgUn9sTILnmSbQ==", -1344374880);
   private static final double FAST_SHARE = 0.85;
   private static final int MIN_TICKS = 5;
   private static final long NO_DELAY_MS = 180L;
   private static final int QUICK_STARTS = 2;
   private final Queue<Recovered_2c.Seen> seen = new ConcurrentLinkedQueue<>();
   private final Map<Integer, Recovered_2c.Dig> digs = new HashMap<>();

   public void onPacket(ff<?> var1) {
      if (var1 instanceof fs || var1 instanceof gq && ((gq)var1).b() == 2001) {
         this.seen.add(new Recovered_2c.Seen(var1, System.currentTimeMillis()));
      }
   }

   void clear() {
      this.seen.clear();
      this.digs.clear();
   }

   public void process(ave var1, boolean var2, boolean var3, Recovered_2c.Flagger var4) {
      Recovered_2c.Seen var5;
      while ((var5 = this.seen.poll()) != null) {
         if (var1.f != null && var1.h != null) {
            if (var5.packet instanceof fs) {
               this.crack(var1, (fs)var5.packet, var5.at, var3, var4);
            } else {
               this.broken(var1, (gq)var5.packet, var5.at, var2, var4);
            }
         }
      }

      long var6 = System.currentTimeMillis();
      Iterator var8 = this.digs.values().iterator();

      while (var8.hasNext()) {
         if (var6 - ((Recovered_2c.Dig)var8.next()).lastAt > 10000L) {
            var8.remove();
         }
      }
   }

   private void crack(ave var1, fs var2, long var3, boolean var5, Recovered_2c.Flagger var6) {
      int var7 = var2.a();
      if (var7 != var1.h.F() && var2.c() >= 0 && var2.c() <= 9) {
         Recovered_2c.Dig var8 = this.digs.get(var7);
         if (var8 == null) {
            var8 = new Recovered_2c.Dig();
            this.digs.put(var7, var8);
         }

         var8.lastAt = var3;
         if (!var2.b().equals(var8.pos)) {
            if (var8.brokenAt >= 0L) {
               if (var3 - var8.brokenAt < 180L) {
                  var8.quickStarts++;
                  wn var9 = player(var1, var7);
                  if (var5 && var9 != null && var8.quickStarts >= 2) {
                     var6.flag(var9, S.d("um9kzahaoe/g+S+gMqrWYP5FOORxMupafe3ZwQ==", -433765133), 1);
                     var8.quickStarts = 0;
                  }
               } else {
                  var8.quickStarts = 0;
               }

               var8.brokenAt = -1L;
            }

            var8.pos = var2.b();
            var8.startedAt = var2.c() == 0 ? var3 : -1L;
         }
      }
   }

   private void broken(ave var1, gq var2, long var3, boolean var5, Recovered_2c.Flagger var6) {
      cj var7 = var2.d();

      for (Entry var9 : this.digs.entrySet()) {
         Recovered_2c.Dig var10 = (Recovered_2c.Dig)var9.getValue();
         if (var7.equals(var10.pos)) {
            var10.pos = null;
            var10.lastAt = var3;
            wn var11 = player(var1, (Integer)var9.getKey());
            int var12 = var11 == null ? -1 : leastTicks(var11, afh.d(var2.c()), var7);
            if (var5 && var12 >= 5) {
               boolean var13 = var10.startedAt >= 0L && (var3 - var10.startedAt) / 50.0 < var12 * 0.85;
               boolean var14 = var10.lastBrokeAt >= 0L && (var3 - var10.lastBrokeAt) / 50.0 < var12 * 0.85;
               if (var13 || var14) {
                  var6.flag(var11, S.d("y5fxWFzEnLP4jE00RQc2pN7S", 405557696), 2);
               }
            }

            var10.lastBrokeAt = var3;
            var10.brokenAt = var12 >= 5 ? var3 : -1L;
            return;
         }
      }
   }

   private static wn player(ave var0, int var1) {
      pk var2 = var0.f.a(var1);
      return var2 instanceof wn && var2 != var0.h ? (wn)var2 : null;
   }

   private static int leastTicks(wn var0, alz var1, cj var2) {
      afh var3 = var1.c();
      float var4 = var3.g(var0.o, var2);
      if (var4 <= 0.0F) {
         return -1;
      }

      zx var5 = var0.bA();
      float var6 = var5 == null ? 1.0F : var5.a(var3);
      int var7 = ack.c(var0);
      if (var6 > 1.0F && var7 > 0) {
         var6 += var7 * var7 + 1;
      }

      int var8;
      if (var0.a(pe.e)) {
         var8 = var0.b(pe.e).c();
      } else if (hasHiddenEffect(var0)) {
         var8 = 1;
      } else {
         var8 = -1;
      }

      var6 *= 1.0F + (var8 + 1) * 0.2F;
      boolean var9 = var3.t().l() || var5 != null && var5.b(var3);
      float var10 = var6 / var4 / (var9 ? 30.0F : 100.0F);
      return var10 >= 1.0F ? -1 : (int)Math.ceil(1.0F / var10);
   }

   private static boolean hasHiddenEffect(wn var0) {
      try {
         return var0.H().c(7) != 0;
      } catch (Throwable var2) {
         return false;
      }
   }

   private static final class Dig {
      cj pos;
      long startedAt;
      long lastAt;
      long brokenAt = -1L;
      int quickStarts;
      long lastBrokeAt = -1L;

      private Dig() {
      }
   }

   public interface Flagger {
      void flag(wn var1, String var2, int var3);
   }

   private static final class Seen {
      final ff<?> packet;
      final long at;

      Seen(ff<?> var1, long var2) {
         this.packet = var1;
         this.at = var2;
      }
   }
}
