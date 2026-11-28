package com.snowy.util;

import com.snowy.Snowy;
import com.snowy.core.event.RenderWorldOverlayEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_37925375;
import net.minecraft.unmapped.C_43718703;

public final class WorldOverlay {
   public static void inHud(float var0, C_43718703 var1) {
      Snowy.EVENTS.post(new RenderWorldOverlayEvent(var0, var1));
   }

   @SubscribeEvent
   public void onRenderTick(TickEvent.RenderTickEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.phase == TickEvent.Phase.END && var2.f_26407825 != null && var2.f_28396371 != null && var2.f_58088711.f_06955029 && var2.f_70816363 == null) {
         GlSave var3 = GlSave.capture();

         try {
            var2.f_19113424.m_21822970();
            C_37925375.m_04437956();
            C_37925375.m_31619385();
            C_37925375.m_65692258();
            C_37925375.m_65380947(516, 0.1F);
            C_37925375.m_94088189();
            C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
            Snowy.EVENTS.post(new RenderWorldOverlayEvent(var1.renderTickTime, new C_43718703(var2)));
         } finally {
            var3.restore();
         }
      }
   }
}
