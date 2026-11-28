package com.snowy.gui;

import com.snowy.auth.S;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import java.io.IOException;

public final class GuiFrameInput {
   @SubscribeEvent
   public void onRenderTick(TickEvent.RenderTickEvent var1) {
      if (var1.phase == TickEvent.Phase.START) {
         axu var2 = ave.A().m;
         if (var2 != null && var2.getClass().getName().startsWith(S.d("IBNAAWyxdjZcLl/UE/FTUpxwINHqG3ktTuezrw==", -1678697499))) {
            try {
               var2.p();
            } catch (IOException var4) {
            }
         }
      }
   }
}
