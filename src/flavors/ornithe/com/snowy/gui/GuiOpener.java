package com.snowy.gui;

import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_85740840;

public final class GuiOpener {
   public static final GuiOpener INSTANCE = new GuiOpener();
   private C_85740840 pending;

   private GuiOpener() {
   }

   public void open(C_85740840 var1) {
      this.pending = var1;
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END && this.pending != null) {
         C_85740840 var2 = this.pending;
         this.pending = null;
         Minecraft.m_20213497().m_52715402(var2);
      }
   }
}
