package com.snowy.util;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.EntityJoinWorldEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.rotation.RotationManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.MathHelper;

public final class ServerRotationRender {
   public static final String CAT = S.d("aNv5Beip1hinJ48R2aNXxNC12YdLikEBF9CU+Q==", 265761859);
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
         S.d("sSMXP8Nf6LN/HHMfCAgisZRHAbGDINX/1AmqMg==", 1101965997),
         S.d("RehzFFmiVJTN0mrZp0o=", 1823504012),
         true,
         S.d("OWEkFsUuqDaVSDwkhP0QpiiZPSOuysshxX2zxwgjdTGYxGyIY9cXtg6T34Ait73bJV0lS/p+Dfw0ceg10bTxhm+Fl2Kg89F4ue/G4ysVmQcF7wedLTvXiviJsuQ=", -1354610124)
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
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.phase == TickEvent.Phase.END && var2.thePlayer != null) {
         EntityPlayerSP var3 = var2.thePlayer;
         RotationManager var4 = RotationManager.get();
         if (var2.theWorld != this.lastWorld) {
            this.lastWorld = var2.theWorld;
            var4.resetSent(var3.rotationYaw, var3.rotationPitch);
            this.yaw = this.prevYaw = var3.rotationYaw;
            this.pitch = this.prevPitch = var3.rotationPitch;
            this.body = this.prevBody = var3.renderYawOffset;
            this.silent = this.wasSilent = false;
            this.drawing = false;
         } else {
            this.prevYaw = this.yaw;
            this.prevPitch = this.pitch;
            this.prevBody = this.body;
            this.wasSilent = this.silent;
            float var5 = var4.getSentYaw();
            float var6 = var4.getSentPitch();
            this.silent = Math.abs(MathHelper.wrapAngleTo180_float(var5 - var3.rotationYaw)) > 0.5F || Math.abs(var6 - var3.rotationPitch) > 0.5F;
            this.yaw = this.prevYaw + MathHelper.wrapAngleTo180_float(var5 - this.prevYaw);
            this.pitch = var6;
            if (!this.silent && !this.wasSilent) {
               this.body = var3.renderYawOffset;
               this.prevBody = var3.prevRenderYawOffset;
            } else {
               double var7 = var3.posX - var3.prevPosX;
               double var9 = var3.posZ - var3.prevPosZ;
               float var11 = this.body;
               if (var7 * var7 + var9 * var9 > 0.0025) {
                  var11 = (float)Math.toDegrees(Math.atan2(var9, var7)) - 90.0F;
               }

               float var12 = this.body + MathHelper.wrapAngleTo180_float(var11 - this.body) * 0.3F;
               float var13 = MathHelper.wrapAngleTo180_float(var12 - this.yaw);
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
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.entity instanceof EntityPlayerSP) {
         EntityPlayerSP var3 = (EntityPlayerSP)var1.entity;
         this.yaw = this.prevYaw = var3.rotationYaw;
         this.pitch = this.prevPitch = var3.rotationPitch;
         this.body = this.prevBody = var3.renderYawOffset;
         this.silent = this.wasSilent = false;
         this.drawing = false;
      }
   }

   public static void beforeRender(EntityLivingBase var0) {
      ServerRotationRender var1 = instance;
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1 != null && var0 == var2.thePlayer) {
         if (var1.depth++ <= 0) {
            var1.drawing = var1.enabled.getBoolean()
               && var2.gameSettings.thirdPersonView != 0
               && (var1.silent || var1.wasSilent)
               && !(var2.currentScreen instanceof GuiContainer)
               && (
                  var2.currentScreen == null
                     || !S.d("dSdyqn312tquXeda4pTvtt+KuTkwRsLD0o6Yv+lZ+rk69hX9jrd926SfyXe7Vg==", -815722464).equals(var2.currentScreen.getClass().getName())
               );
         }
      }
   }

   public static void afterRender(EntityLivingBase var0) {
      ServerRotationRender var1 = instance;
      if (var1 != null && var0 == Minecraft.getMinecraft().thePlayer && var1.depth != 0) {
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

   public static float pitch(EntityLivingBase var0) {
      return look(var0) ? instance.pitch : var0.rotationPitch;
   }

   public static float prevPitch(EntityLivingBase var0) {
      return look(var0) ? instance.prevPitch : var0.prevRotationPitch;
   }

   public static float headYaw(EntityLivingBase var0) {
      return look(var0) ? instance.yaw : var0.rotationYawHead;
   }

   public static float prevHeadYaw(EntityLivingBase var0) {
      return look(var0) ? instance.prevYaw : var0.prevRotationYawHead;
   }

   public static float bodyYaw(EntityLivingBase var0) {
      return look(var0) ? instance.body : var0.renderYawOffset;
   }

   public static float prevBodyYaw(EntityLivingBase var0) {
      return look(var0) ? instance.prevBody : var0.prevRenderYawOffset;
   }

   private static boolean look(EntityLivingBase var0) {
      ServerRotationRender var1 = instance;
      return var1 != null && var1.drawing && var0 == Minecraft.getMinecraft().thePlayer;
   }
}
