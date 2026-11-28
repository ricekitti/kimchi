package com.snowy.util;

import com.snowy.Snowy;
import com.snowy.core.event.RenderWorldOverlayEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;

public final class WorldOverlay {
   public static void inHud(float var0, avr var1) {
      Snowy.EVENTS.post(new RenderWorldOverlayEvent(var0, var1));
   }

   @SubscribeEvent
   public void onRenderTick(TickEvent.RenderTickEvent var1) {
      ave var2 = ave.A();
      if (var1.phase == TickEvent.Phase.END && var2.f != null && var2.h != null && var2.t.aA && var2.m == null) {
         GlSave var3 = GlSave.capture();

         try {
            var2.o.j();
            bfl.f();
            bfl.n();
            bfl.d();
            bfl.a(516, 0.1F);
            bfl.l();
            bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
            Snowy.EVENTS.post(new RenderWorldOverlayEvent(var1.renderTickTime, new avr(var2)));
         } finally {
            var3.restore();
         }
      }
   }
}
