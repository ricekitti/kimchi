package com.snowy.core.event;

import net.minecraft.entity.player.EntityPlayer;

public abstract class TickEvent extends Event {
   public final TickEvent.Phase phase;

   protected TickEvent(TickEvent.Phase var1) {
      this.phase = var1;
   }

   public static final class ClientTickEvent extends TickEvent {
      public ClientTickEvent(TickEvent.Phase var1) {
         super(var1);
      }
   }

   public enum Phase {
      START,
      END;
   }

   public static final class PlayerTickEvent extends TickEvent {
      public final EntityPlayer player;

      public PlayerTickEvent(TickEvent.Phase var1, EntityPlayer var2) {
         super(var1);
         this.player = var2;
      }
   }

   public static final class RenderTickEvent extends TickEvent {
      public final float renderTickTime;

      public RenderTickEvent(TickEvent.Phase var1, float var2) {
         super(var1);
         this.renderTickTime = var2;
      }
   }
}
