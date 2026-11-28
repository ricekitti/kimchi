package com.snowy.core.event;

import net.minecraft.unmapped.C_64041439;

public abstract class WorldEvent extends Event {
   public final C_64041439 world;

   protected WorldEvent(C_64041439 var1) {
      this.world = var1;
   }

   public static final class Load extends WorldEvent {
      public Load(C_64041439 var1) {
         super(var1);
      }
   }
}
