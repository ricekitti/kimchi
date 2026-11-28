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
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.phase == TickEvent.Phase.END && var2.theWorld != null && var2.thePlayer != null && var2.gameSettings.hideGUI && var2.currentScreen == null) {
         GlSave var3 = GlSave.capture();

         try {
            var2.entityRenderer.setupOverlayRendering();
            GlStateManager.disableLighting();
            GlStateManager.disableFog();
            GlStateManager.enableAlpha();
            GlStateManager.alphaFunc(516, 0.1F);
            GlStateManager.enableBlend();
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            Snowy.EVENTS.post(new RenderWorldOverlayEvent(var1.renderTickTime, new ScaledResolution(var2)));
         } finally {
            var3.restore();
         }
      }
   }
}
