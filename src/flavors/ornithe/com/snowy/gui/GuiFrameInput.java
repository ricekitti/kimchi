package com.snowy.gui;

import com.snowy.auth.S;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_85740840;

public final class GuiFrameInput {
   @SubscribeEvent
   public void onRenderTick(TickEvent.RenderTickEvent var1) {
      if (var1.phase == TickEvent.Phase.START) {
         C_85740840 var2 = Minecraft.m_20213497().f_70816363;
         if (var2 != null && var2.getClass().getName().startsWith(S.d("fIpBCuK78ubj/z/6VUii/Kgi/3VR78g8tTQ0tA==", 2018220110))) {
            try {
               var2.m_28042391();
            } catch (IOException var4) {
            }
         }
      }
   }
}
