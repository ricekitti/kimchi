package com.snowy.core.event;

import net.minecraft.world.World;

public abstract class WorldEvent extends Event {
   public final World world;

   protected WorldEvent(World var1) {
      this.world = var1;
   }

   public static final class Load extends WorldEvent {
      public Load(World var1) {
         super(var1);
      }
   }
}
