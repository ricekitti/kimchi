package com.snowy.core.event;

import net.minecraft.unmapped.C_42232651;
import net.minecraft.unmapped.C_64041439;

public final class EntityJoinWorldEvent extends Event {
   public final C_42232651 entity;
   public final C_64041439 world;

   public EntityJoinWorldEvent(C_42232651 var1, C_64041439 var2) {
      this.entity = var1;
      this.world = var2;
   }
}
