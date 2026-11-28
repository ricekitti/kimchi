package com.snowy.core.event;

public final class EntityJoinWorldEvent extends Event {
   public final pk entity;
   public final adm world;

   public EntityJoinWorldEvent(pk var1, adm var2) {
      this.entity = var1;
      this.world = var2;
   }
}
