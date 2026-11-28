package com.snowy.gui;

import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;

public final class GuiOpener {
   public static final GuiOpener INSTANCE = new GuiOpener();
   private GuiScreen pending;

   private GuiOpener() {
   }

   public void open(GuiScreen var1) {
      this.pending = var1;
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END && this.pending != null) {
         GuiScreen var2 = this.pending;
         this.pending = null;
         Minecraft.getMinecraft().displayGuiScreen(var2);
      }
   }
}
