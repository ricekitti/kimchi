package com.snowy.gui;

import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;

public final class GuiOpener {
   public static final GuiOpener INSTANCE = new GuiOpener();
   private axu pending;

   private GuiOpener() {
   }

   public void open(axu var1) {
      this.pending = var1;
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END && this.pending != null) {
         axu var2 = this.pending;
         this.pending = null;
         ave.A().a(var2);
      }
   }
}
