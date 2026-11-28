package com.snowy.core.event;

public abstract class WorldEvent extends Event {
   public final adm world;

   protected WorldEvent(adm var1) {
      this.world = var1;
   }

   public static final class Load extends WorldEvent {
      public Load(adm var1) {
         super(var1);
      }
   }
}
