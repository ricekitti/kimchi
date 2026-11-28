package com.snowy.core.event;

import net.minecraft.client.gui.ScaledResolution;

public abstract class RenderGameOverlayEvent extends Event {
   public final float partialTicks;
   public final ScaledResolution resolution;
   public final RenderGameOverlayEvent.ElementType type;

   protected RenderGameOverlayEvent(float var1, ScaledResolution var2, RenderGameOverlayEvent.ElementType var3) {
      this.partialTicks = var1;
      this.resolution = var2;
      this.type = var3;
   }

   public enum ElementType {
      ALL;
   }

   public static final class Post extends RenderGameOverlayEvent {
      public Post(float var1, ScaledResolution var2, RenderGameOverlayEvent.ElementType var3) {
         super(var1, var2, var3);
      }
   }

   public static final class Pre extends RenderGameOverlayEvent {
      public Pre(float var1, ScaledResolution var2, RenderGameOverlayEvent.ElementType var3) {
         super(var1, var2, var3);
      }
   }
}
