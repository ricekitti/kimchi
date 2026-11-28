package com.snowy.core.event;

import net.minecraft.client.gui.GuiScreen;

public abstract class GuiScreenEvent extends Event {
   public final GuiScreen gui;

   protected GuiScreenEvent(GuiScreen var1) {
      this.gui = var1;
   }

   public abstract static class DrawScreenEvent extends GuiScreenEvent {
      public final int mouseX;
      public final int mouseY;
      public final float renderPartialTicks;

      protected DrawScreenEvent(GuiScreen var1, int var2, int var3, float var4) {
         super(var1);
         this.mouseX = var2;
         this.mouseY = var3;
         this.renderPartialTicks = var4;
      }

      public static final class Post extends GuiScreenEvent.DrawScreenEvent {
         public Post(GuiScreen var1, int var2, int var3, float var4) {
            super(var1, var2, var3, var4);
         }
      }
   }
}
