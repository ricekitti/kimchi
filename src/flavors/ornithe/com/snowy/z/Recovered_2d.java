package com.snowy.z;

import com.snowy.auth.S;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_01281220;
import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_15815210;
import net.minecraft.unmapped.C_20396934;
import net.minecraft.unmapped.C_26934808;
import net.minecraft.unmapped.C_32594356;
import net.minecraft.unmapped.C_40996800;
import net.minecraft.unmapped.C_42232651;
import net.minecraft.unmapped.C_47465897;
import net.minecraft.unmapped.C_81592558;
import net.minecraft.unmapped.C_88708284;

public final class Recovered_2d {
   static final String FAST_MINE = S.d("jfIZMTDjeSljkDYngVCFLKoS", -1424261352);
   static final String NO_BREAK_DELAY = S.d("c1z6GC0Svj1ghaRSw82mZq7XpeWaW3HtcOaEyg==", 163367387);
   private static final double FAST_SHARE = 0.85;
   private static final int MIN_TICKS = 5;
   private static final long NO_DELAY_MS = 180L;
   private static final int QUICK_STARTS = 2;
   private final Queue<Recovered_2d.Seen> seen = new ConcurrentLinkedQueue<>();
   private final Map<Integer, Recovered_2d.Dig> digs = new HashMap<>();

   public void onPacket(C_03562565<?> var1) {
      if (var1 instanceof C_01281220 || var1 instanceof C_20396934 && ((C_20396934)var1).m_85641119() == 2001) {
         this.seen.add(new Recovered_2d.Seen(var1, System.currentTimeMillis()));
      }
   }

   void clear() {
      this.seen.clear();
      this.digs.clear();
   }

   public void process(Minecraft var1, boolean var2, boolean var3, Recovered_2d.Flagger var4) {
      Recovered_2d.Seen var5;
      while ((var5 = this.seen.poll()) != null) {
         if (var1.f_26407825 != null && var1.f_28396371 != null) {
            if (var5.packet instanceof C_01281220) {
               this.crack(var1, (C_01281220)var5.packet, var5.at, var3, var4);
            } else {
               this.broken(var1, (C_20396934)var5.packet, var5.at, var2, var4);
            }
         }
      }

      long var6 = System.currentTimeMillis();
      Iterator var8 = this.digs.values().iterator();

      while (var8.hasNext()) {
         if (var6 - ((Recovered_2d.Dig)var8.next()).lastAt > 10000L) {
            var8.remove();
         }
      }
   }

   private void crack(Minecraft var1, C_01281220 var2, long var3, boolean var5, Recovered_2d.Flagger var6) {
      int var7 = var2.m_76880707();
      if (var7 != var1.f_28396371.m_27036738() && var2.m_81877588() >= 0 && var2.m_81877588() <= 9) {
         Recovered_2d.Dig var8 = this.digs.get(var7);
         if (var8 == null) {
            var8 = new Recovered_2d.Dig();
            this.digs.put(var7, var8);
         }

         var8.lastAt = var3;
         if (!var2.m_72860129().equals(var8.pos)) {
            if (var8.brokenAt >= 0L) {
               if (var3 - var8.brokenAt < 180L) {
                  var8.quickStarts++;
                  C_40996800 var9 = player(var1, var7);
                  if (var5 && var9 != null && var8.quickStarts >= 2) {
                     var6.flag(var9, S.d("ofn8q5KHBS+wuYBeJVOla8Sj/aEQIdtmSePKwQ==", 1259126595), 1);
                     var8.quickStarts = 0;
                  }
               } else {
                  var8.quickStarts = 0;
               }

               var8.brokenAt = -1L;
            }

            var8.pos = var2.m_72860129();
            var8.startedAt = var2.m_81877588() == 0 ? var3 : -1L;
         }
      }
   }

   private void broken(Minecraft var1, C_20396934 var2, long var3, boolean var5, Recovered_2d.Flagger var6) {
      C_32594356 var7 = var2.m_00754364();

      for (Entry var9 : this.digs.entrySet()) {
         Recovered_2d.Dig var10 = (Recovered_2d.Dig)var9.getValue();
         if (var7.equals(var10.pos)) {
            var10.pos = null;
            var10.lastAt = var3;
            C_40996800 var11 = player(var1, (Integer)var9.getKey());
            int var12 = var11 == null ? -1 : leastTicks(var11, C_81592558.m_37333993(var2.m_21946084()), var7);
            if (var5 && var12 >= 5) {
               boolean var13 = var10.startedAt >= 0L && (var3 - var10.startedAt) / 50.0 < var12 * 0.85;
               boolean var14 = var10.lastBrokeAt >= 0L && (var3 - var10.lastBrokeAt) / 50.0 < var12 * 0.85;
               if (var13 || var14) {
                  var6.flag(var11, S.d("I061WbQv9sXFSJ4HKAdfQQ3H", -1666142470), 2);
               }
            }

            var10.lastBrokeAt = var3;
            var10.brokenAt = var12 >= 5 ? var3 : -1L;
            return;
         }
      }
   }

   private static C_40996800 player(Minecraft var0, int var1) {
      C_42232651 var2 = var0.f_26407825.m_99124674(var1);
      return var2 instanceof C_40996800 && var2 != var0.f_28396371 ? (C_40996800)var2 : null;
   }

   private static int leastTicks(C_40996800 var0, C_15815210 var1, C_32594356 var2) {
      C_81592558 var3 = var1.m_41958956();
      float var4 = var3.m_01230849(var0.f_94306729, var2);
      if (var4 <= 0.0F) {
         return -1;
      }

      C_88708284 var5 = var0.m_68650840();
      float var6 = var5 == null ? 1.0F : var5.m_37796960(var3);
      int var7 = C_47465897.m_36663327(var0);
      if (var6 > 1.0F && var7 > 0) {
         var6 += var7 * var7 + 1;
      }

      int var8;
      if (var0.m_27258118(C_26934808.f_17080843)) {
         var8 = var0.m_71815087(C_26934808.f_17080843).m_93377630();
      } else if (hasHiddenEffect(var0)) {
         var8 = 1;
      } else {
         var8 = -1;
      }

      var6 *= 1.0F + (var8 + 1) * 0.2F;
      boolean var9 = var3.m_80029306().m_84337147() || var5 != null && var5.m_23136780(var3);
      float var10 = var6 / var4 / (var9 ? 30.0F : 100.0F);
      return var10 >= 1.0F ? -1 : (int)Math.ceil(1.0F / var10);
   }

   private static boolean hasHiddenEffect(C_40996800 var0) {
      try {
         return var0.m_82885919().m_09089969(7) != 0;
      } catch (Throwable var2) {
         return false;
      }
   }

   private static final class Dig {
      C_32594356 pos;
      long startedAt;
      long lastAt;
      long brokenAt = -1L;
      int quickStarts;
      long lastBrokeAt = -1L;

      private Dig() {
      }
   }

   public interface Flagger {
      void flag(C_40996800 var1, String var2, int var3);
   }

   private static final class Seen {
      final C_03562565<?> packet;
      final long at;

      Seen(C_03562565<?> var1, long var2) {
         this.packet = var1;
         this.at = var2;
      }
   }
}
