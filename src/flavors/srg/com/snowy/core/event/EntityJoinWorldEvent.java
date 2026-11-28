package com.snowy.core.event;

import net.minecraft.entity.Entity;
import net.minecraft.world.World;

public final class EntityJoinWorldEvent extends Event {
   public final Entity entity;
   public final World world;

   public EntityJoinWorldEvent(Entity var1, World var2) {
      this.entity = var1;
      this.world = var2;
   }
}
