package com.snowy.core.event;

import net.minecraft.unmapped.C_85740840;

public abstract class GuiScreenEvent extends Event {
   public final C_85740840 gui;

   protected GuiScreenEvent(C_85740840 var1) {
      this.gui = var1;
   }

   public abstract static class DrawScreenEvent extends GuiScreenEvent {
      public final int mouseX;
      public final int mouseY;
      public final float renderPartialTicks;

      protected DrawScreenEvent(C_85740840 var1, int var2, int var3, float var4) {
         super(var1);
         this.mouseX = var2;
         this.mouseY = var3;
         this.renderPartialTicks = var4;
      }

      public static final class Post extends GuiScreenEvent.DrawScreenEvent {
         public Post(C_85740840 var1, int var2, int var3, float var4) {
            super(var1, var2, var3, var4);
         }
      }
   }
}
