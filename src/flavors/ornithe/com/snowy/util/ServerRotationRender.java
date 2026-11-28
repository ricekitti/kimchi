package com.snowy.util;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.EntityJoinWorldEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.rotation.RotationManager;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_45510667;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_74425583;
import net.minecraft.unmapped.C_87711245;

public final class ServerRotationRender {
   public static final String CAT = S.d("fYnSw+VhErDJveW/wIYCypThsoZVIWwi4hmoeA==", -775386186);
   private static final float NECK = 75.0F;
   private static ServerRotationRender instance;
   private final Property enabled;
   private float yaw;
   private float pitch;
   private float prevYaw;
   private float prevPitch;
   private float body;
   private float prevBody;
   private boolean silent;
   private boolean wasSilent;
   private Object lastWorld;
   private boolean drawing;
   private int depth;

   public ServerRotationRender(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("rYtV5q0GWNOqLlOfBd2OO9aZh5o9axUrdfLNIw==", -1279255790),
         S.d("9pBsPAYbUFLKgAX5UKs=", -923818296),
         true,
         S.d("2Jf+nYbyG/Z10FSb0E5bS4/YX0+RjyoDj5GCgXZ8WWhbZ9nANMSta9+6HrRAn29RYvLuUOVHk3xS/rJjeWLtpx6KXYCu4oEPIzk53GC9caScHmjvODZFVqGbmlU=", 2042812950)
      );
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public static boolean showing() {
      return instance != null && instance.drawing;
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.phase == TickEvent.Phase.END && var2.f_28396371 != null) {
         C_57778754 var3 = var2.f_28396371;
         RotationManager var4 = RotationManager.get();
         if (var2.f_26407825 != this.lastWorld) {
            this.lastWorld = var2.f_26407825;
            var4.resetSent(var3.f_80130373, var3.f_03549461);
            this.yaw = this.prevYaw = var3.f_80130373;
            this.pitch = this.prevPitch = var3.f_03549461;
            this.body = this.prevBody = var3.f_21972499;
            this.silent = this.wasSilent = false;
            this.drawing = false;
         } else {
            this.prevYaw = this.yaw;
            this.prevPitch = this.pitch;
            this.prevBody = this.body;
            this.wasSilent = this.silent;
            float var5 = var4.getSentYaw();
            float var6 = var4.getSentPitch();
            this.silent = Math.abs(C_45510667.m_83449261(var5 - var3.f_80130373)) > 0.5F || Math.abs(var6 - var3.f_03549461) > 0.5F;
            this.yaw = this.prevYaw + C_45510667.m_83449261(var5 - this.prevYaw);
            this.pitch = var6;
            if (!this.silent && !this.wasSilent) {
               this.body = var3.f_21972499;
               this.prevBody = var3.f_14416847;
            } else {
               double var7 = var3.f_78826675 - var3.f_59999765;
               double var9 = var3.f_97691941 - var3.f_88346412;
               float var11 = this.body;
               if (var7 * var7 + var9 * var9 > 0.0025) {
                  var11 = (float)Math.toDegrees(Math.atan2(var9, var7)) - 90.0F;
               }

               float var12 = this.body + C_45510667.m_83449261(var11 - this.body) * 0.3F;
               float var13 = C_45510667.m_83449261(var12 - this.yaw);
               if (var13 > 75.0F) {
                  var12 = this.yaw + 75.0F;
               } else if (var13 < -75.0F) {
                  var12 = this.yaw - 75.0F;
               }

               this.body = var12;
            }
         }
      }
   }

   @SubscribeEvent
   public void onJoinWorld(EntityJoinWorldEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.entity instanceof C_57778754) {
         C_57778754 var3 = (C_57778754)var1.entity;
         this.yaw = this.prevYaw = var3.f_80130373;
         this.pitch = this.prevPitch = var3.f_03549461;
         this.body = this.prevBody = var3.f_21972499;
         this.silent = this.wasSilent = false;
         this.drawing = false;
      }
   }

   public static void beforeRender(C_74425583 var0) {
      ServerRotationRender var1 = instance;
      Minecraft var2 = Minecraft.m_20213497();
      if (var1 != null && var0 == var2.f_28396371) {
         if (var1.depth++ <= 0) {
            var1.drawing = var1.enabled.getBoolean()
               && var2.f_58088711.f_33865429 != 0
               && (var1.silent || var1.wasSilent)
               && !(var2.f_70816363 instanceof C_87711245)
               && (
                  var2.f_70816363 == null
                     || !S.d("POtwfvqTeQPUj4l/BD0tuemWJiFKYm43lysQJb4VQ8X6cZloV5nmIBUMHxNjTA==", -1334467982).equals(var2.f_70816363.getClass().getName())
               );
         }
      }
   }

   public static void afterRender(C_74425583 var0) {
      ServerRotationRender var1 = instance;
      if (var1 != null && var0 == Minecraft.m_20213497().f_28396371 && var1.depth != 0) {
         if (--var1.depth == 0) {
            var1.drawing = false;
         }
      }
   }

   @SubscribeEvent
   public void onRenderTick(TickEvent.RenderTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END) {
         this.depth = 0;
         this.drawing = false;
      }
   }

   public static float pitch(C_74425583 var0) {
      return look(var0) ? instance.pitch : var0.f_03549461;
   }

   public static float prevPitch(C_74425583 var0) {
      return look(var0) ? instance.prevPitch : var0.f_45219594;
   }

   public static float headYaw(C_74425583 var0) {
      return look(var0) ? instance.yaw : var0.f_50412996;
   }

   public static float prevHeadYaw(C_74425583 var0) {
      return look(var0) ? instance.prevYaw : var0.f_28781883;
   }

   public static float bodyYaw(C_74425583 var0) {
      return look(var0) ? instance.body : var0.f_21972499;
   }

   public static float prevBodyYaw(C_74425583 var0) {
      return look(var0) ? instance.prevBody : var0.f_14416847;
   }

   private static boolean look(C_74425583 var0) {
      ServerRotationRender var1 = instance;
      return var1 != null && var1.drawing && var0 == Minecraft.m_20213497().f_28396371;
   }
}
