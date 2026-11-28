package com.snowy.util;

import com.snowy.Snowy;
import com.snowy.core.event.RenderWorldOverlayEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;

public final class WorldOverlay {
   public static void inHud(float var0, ScaledResolution var1) {
      Snowy.EVENTS.post(new RenderWorldOverlayEvent(var0, var1));
   }

   @SubscribeEvent
   public void onRenderTick(TickEvent.RenderTickEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.phase == TickEvent.Phase.END
         && var2.field_71441_e != null
         && var2.field_71439_g != null
         && var2.field_71474_y.field_74319_N
         && var2.field_71462_r == null) {
         GlSave var3 = GlSave.capture();

         try {
            var2.field_71460_t.func_78478_c();
            GlStateManager.func_179140_f();
            GlStateManager.func_179106_n();
            GlStateManager.func_179141_d();
            GlStateManager.func_179092_a(516, 0.1F);
            GlStateManager.func_179147_l();
            GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
            Snowy.EVENTS.post(new RenderWorldOverlayEvent(var1.renderTickTime, new ScaledResolution(var2)));
         } finally {
            var3.restore();
         }
      }
   }
}
