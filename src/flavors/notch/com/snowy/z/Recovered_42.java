package com.snowy.z;

import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.util.GameAccess;

public final class Recovered_42 {
   private static boolean cleared;

   public static boolean cancelPlaceWhileMining() {
      if (!Recovered_37.itemUseFixOn()) {
         return false;
      }

      ave var0 = ave.A();
      if (var0.h != null && var0.t != null && var0.m == null && var0.t.ai.d()) {
         zx var1 = var0.h.bA();
         if (var1 != null && var1.b() instanceof yo) {
            auh var2 = var0.s;
            return var2 != null && var2.a == auh.a.b;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static void before() {
      ave var0 = ave.A();
      if (var0.c != null) {
         if (cleared) {
            GameAccess.setHittingBlock(var0.c, true);
            cleared = false;
         }

         if (Recovered_37.itemUseFixOn() && GameAccess.hittingBlock(var0.c)) {
            GameAccess.setHittingBlock(var0.c, false);
            cleared = true;
         }
      }
   }

   public static void after() {
      if (cleared) {
         ave var0 = ave.A();
         if (var0.c != null) {
            GameAccess.setHittingBlock(var0.c, true);
         }

         cleared = false;
      }
   }

   public static boolean onPacketSend(ff<?> var0) {
      if (Recovered_37.itemUseFixOn() && var0 instanceof ja) {
         ave var1 = ave.A();
         return var1.h != null && var1.t != null && var1.m == null && var1.t.ai.d() ? ((ja)var0).b() != 255 : false;
      } else {
         return false;
      }
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.START) {
         after();
      }
   }
}
