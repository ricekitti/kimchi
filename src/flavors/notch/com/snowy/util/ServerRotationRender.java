package com.snowy.util;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.EntityJoinWorldEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.rotation.RotationManager;

public final class ServerRotationRender {
   public static final String CAT = S.d("xDruwenU1fYUVl5MrKHHT/2TgVsfEt9kxIR75g==", 1995765415);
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
         S.d("po+ejWuTQSkys2XvSVPTCIL4AZZiQZAFOt6x5w==", 1643750273),
         S.d("obGwomEmpD3SW/om5BI=", -1996739565),
         true,
         S.d("m5qm7LT4FEQirUj2z9h/ENtpold6/hrStT0lhd0J+UqD3sFBx2tnC3OOG7dM1bNSAw1NGrQSmVj66PMIZbB10rn+n1SSqlJJ16e9zmbhUDV/WzRVXRuY6ha0rZk=", 219615704)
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
      ave var2 = ave.A();
      if (var1.phase == TickEvent.Phase.END && var2.h != null) {
         bew var3 = var2.h;
         RotationManager var4 = RotationManager.get();
         if (var2.f != this.lastWorld) {
            this.lastWorld = var2.f;
            var4.resetSent(var3.y, var3.z);
            this.yaw = this.prevYaw = var3.y;
            this.pitch = this.prevPitch = var3.z;
            this.body = this.prevBody = var3.aI;
            this.silent = this.wasSilent = false;
            this.drawing = false;
         } else {
            this.prevYaw = this.yaw;
            this.prevPitch = this.pitch;
            this.prevBody = this.body;
            this.wasSilent = this.silent;
            float var5 = var4.getSentYaw();
            float var6 = var4.getSentPitch();
            this.silent = Math.abs(ns.g(var5 - var3.y)) > 0.5F || Math.abs(var6 - var3.z) > 0.5F;
            this.yaw = this.prevYaw + ns.g(var5 - this.prevYaw);
            this.pitch = var6;
            if (!this.silent && !this.wasSilent) {
               this.body = var3.aI;
               this.prevBody = var3.aJ;
            } else {
               double var7 = var3.s - var3.p;
               double var9 = var3.u - var3.r;
               float var11 = this.body;
               if (var7 * var7 + var9 * var9 > 0.0025) {
                  var11 = (float)Math.toDegrees(Math.atan2(var9, var7)) - 90.0F;
               }

               float var12 = this.body + ns.g(var11 - this.body) * 0.3F;
               float var13 = ns.g(var12 - this.yaw);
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
      ave var2 = ave.A();
      if (var1.entity instanceof bew) {
         bew var3 = (bew)var1.entity;
         this.yaw = this.prevYaw = var3.y;
         this.pitch = this.prevPitch = var3.z;
         this.body = this.prevBody = var3.aI;
         this.silent = this.wasSilent = false;
         this.drawing = false;
      }
   }

   public static void beforeRender(pr var0) {
      ServerRotationRender var1 = instance;
      ave var2 = ave.A();
      if (var1 != null && var0 == var2.h) {
         if (var1.depth++ <= 0) {
            var1.drawing = var1.enabled.getBoolean()
               && var2.t.aB != 0
               && (var1.silent || var1.wasSilent)
               && !(var2.m instanceof ayl)
               && (var2.m == null || !S.d("GiOw8aLpvgOMPZaWvq2nEgjwm47CPp9pgzD0qgb4y+Ch/9Kn+HPjQlu1USR/xw==", 588966078).equals(var2.m.getClass().getName()));
         }
      }
   }

   public static void afterRender(pr var0) {
      ServerRotationRender var1 = instance;
      if (var1 != null && var0 == ave.A().h && var1.depth != 0) {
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

   public static float pitch(pr var0) {
      return look(var0) ? instance.pitch : var0.z;
   }

   public static float prevPitch(pr var0) {
      return look(var0) ? instance.prevPitch : var0.B;
   }

   public static float headYaw(pr var0) {
      return look(var0) ? instance.yaw : var0.aK;
   }

   public static float prevHeadYaw(pr var0) {
      return look(var0) ? instance.prevYaw : var0.aL;
   }

   public static float bodyYaw(pr var0) {
      return look(var0) ? instance.body : var0.aI;
   }

   public static float prevBodyYaw(pr var0) {
      return look(var0) ? instance.prevBody : var0.aJ;
   }

   private static boolean look(pr var0) {
      ServerRotationRender var1 = instance;
      return var1 != null && var1.drawing && var0 == ave.A().h;
   }
}
