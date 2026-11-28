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
   public static final String CAT = S.d("TxayCtpcrRPwAzBS6Ptl060gb62NjOEKketSCA==", 2034326152);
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
         S.d("F6lIugTsr9UTaGyP24hkGRKOZD56TDLJbwvuIA==", 174035209),
         S.d("5xthrFnAFoJgMCMeYSE=", -118795375),
         true,
         S.d("BvKzjs2Ds4onO/rBo8M5tTenTpRDmh2IxF1JbLmnwyBOcghBG4ehQCEkn0IwvyJu1uwkX7XEmERJ9upUJ/5nma6VDahVE5yuuJWrVODOI/Vscc75CzZ7DmFfuLE=", -464285295)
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
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.phase == TickEvent.Phase.END && var2.field_71439_g != null) {
         EntityPlayerSP var3 = var2.field_71439_g;
         RotationManager var4 = RotationManager.get();
         if (var2.field_71441_e != this.lastWorld) {
            this.lastWorld = var2.field_71441_e;
            var4.resetSent(var3.field_70177_z, var3.field_70125_A);
            this.yaw = this.prevYaw = var3.field_70177_z;
            this.pitch = this.prevPitch = var3.field_70125_A;
            this.body = this.prevBody = var3.field_70761_aq;
            this.silent = this.wasSilent = false;
            this.drawing = false;
         } else {
            this.prevYaw = this.yaw;
            this.prevPitch = this.pitch;
            this.prevBody = this.body;
            this.wasSilent = this.silent;
            float var5 = var4.getSentYaw();
            float var6 = var4.getSentPitch();
            this.silent = Math.abs(MathHelper.func_76142_g(var5 - var3.field_70177_z)) > 0.5F || Math.abs(var6 - var3.field_70125_A) > 0.5F;
            this.yaw = this.prevYaw + MathHelper.func_76142_g(var5 - this.prevYaw);
            this.pitch = var6;
            if (!this.silent && !this.wasSilent) {
               this.body = var3.field_70761_aq;
               this.prevBody = var3.field_70760_ar;
            } else {
               double var7 = var3.field_70165_t - var3.field_70169_q;
               double var9 = var3.field_70161_v - var3.field_70166_s;
               float var11 = this.body;
               if (var7 * var7 + var9 * var9 > 0.0025) {
                  var11 = (float)Math.toDegrees(Math.atan2(var9, var7)) - 90.0F;
               }

               float var12 = this.body + MathHelper.func_76142_g(var11 - this.body) * 0.3F;
               float var13 = MathHelper.func_76142_g(var12 - this.yaw);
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
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.entity instanceof EntityPlayerSP) {
         EntityPlayerSP var3 = (EntityPlayerSP)var1.entity;
         this.yaw = this.prevYaw = var3.field_70177_z;
         this.pitch = this.prevPitch = var3.field_70125_A;
         this.body = this.prevBody = var3.field_70761_aq;
         this.silent = this.wasSilent = false;
         this.drawing = false;
      }
   }

   public static void beforeRender(EntityLivingBase var0) {
      ServerRotationRender var1 = instance;
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1 != null && var0 == var2.field_71439_g) {
         if (var1.depth++ <= 0) {
            var1.drawing = var1.enabled.getBoolean()
               && var2.field_71474_y.field_74320_O != 0
               && (var1.silent || var1.wasSilent)
               && !(var2.field_71462_r instanceof GuiContainer)
               && (
                  var2.field_71462_r == null
                     || !S.d("81IO+0MYi5lOmEEmdg2vv1hTIh65wtqR7tX0Bh9sWrQnZAP8ulIHRGp32zjHjw==", -1761813802).equals(var2.field_71462_r.getClass().getName())
               );
         }
      }
   }

   public static void afterRender(EntityLivingBase var0) {
      ServerRotationRender var1 = instance;
      if (var1 != null && var0 == Minecraft.func_71410_x().field_71439_g && var1.depth != 0) {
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
      return look(var0) ? instance.pitch : var0.field_70125_A;
   }

   public static float prevPitch(EntityLivingBase var0) {
      return look(var0) ? instance.prevPitch : var0.field_70127_C;
   }

   public static float headYaw(EntityLivingBase var0) {
      return look(var0) ? instance.yaw : var0.field_70759_as;
   }

   public static float prevHeadYaw(EntityLivingBase var0) {
      return look(var0) ? instance.prevYaw : var0.field_70758_at;
   }

   public static float bodyYaw(EntityLivingBase var0) {
      return look(var0) ? instance.body : var0.field_70761_aq;
   }

   public static float prevBodyYaw(EntityLivingBase var0) {
      return look(var0) ? instance.prevBody : var0.field_70760_ar;
   }

   private static boolean look(EntityLivingBase var0) {
      ServerRotationRender var1 = instance;
      return var1 != null && var1.drawing && var0 == Minecraft.func_71410_x().field_71439_g;
   }
}
