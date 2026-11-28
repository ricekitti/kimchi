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
         GuiScreen var2 = Minecraft.func_71410_x().field_71462_r;
         if (var2 != null && var2.getClass().getName().startsWith(S.d("NqBUsIQ4VaVlaaMBr7bKPZYoaCrJV1K1ynCrgA==", 1414229930))) {
            try {
               var2.func_146269_k();
            } catch (IOException var4) {
            }
         }
      }
   }
}
