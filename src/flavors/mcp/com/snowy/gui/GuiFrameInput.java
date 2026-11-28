package com.snowy.gui;

import com.snowy.auth.S;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;

public final class GuiFrameInput {
   @SubscribeEvent
   public void onRenderTick(TickEvent.RenderTickEvent var1) {
      if (var1.phase == TickEvent.Phase.START) {
         GuiScreen var2 = Minecraft.getMinecraft().currentScreen;
         if (var2 != null && var2.getClass().getName().startsWith(S.d("2wVeYHNAw0r3Bbrn0i6hf/i7MnDZAaCsDmG5Ng==", 1318691597))) {
            try {
               var2.handleInput();
            } catch (IOException var4) {
            }
         }
      }
   }
}
