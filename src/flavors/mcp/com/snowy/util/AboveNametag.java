package com.snowy.util;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderWorldLastEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.z.Recovered_43;
import com.snowy.z.Recovered_45;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;

public final class AboveNametag {
   public static final String CAT = S.d("UkUNW18r/YzJ7MXLr1JP8WebVWi60A==", -499747577);
   private static final double RANGE_SQ = 4096.0;
   private static AboveNametag instance;
   private final Property height;
   private final Property scale;

   public AboveNametag(Configuration var1) {
      instance = this;
      this.height = var1.get(
         S.d("Us93qOzfyobPFN2n4zrgQ6kbxNDy4A==", 1141343374),
         S.d("zU8i6feBcracuuc2Ri1MW/guucyzTb6T", -678060338),
         80,
         S.d("JyRpMdVnXz3BBEoTvBlm8AsEQSeLj3LKqGMdHemqEMnZs6dmThmRzkdThxAtpGYwUmcAEND/eVIwix7s+/ALUJ3EZSbmzAxzjYJaYZO4Ce6lxQ3kYDaoORh5", -2008882085),
         0,
         200
      );
      this.scale = var1.get(
         S.d("9FudQl6u2lPN4/YCMLlp5pbkqHGHYg==", 786224993),
         S.d("RthreFvYCsNILa9QnUxtQ8bsYAidsA==", 311812962),
         100,
         S.d("w+JmVsjHs9ss23zlTgdYkVN4JasBp8bQu2a9GjmvQCsoLtJRP/TAFd6B+CQL9jMtWzOmaXuYjhvLhw==", 882027065),
         25,
         300
      );
   }

   public Property heightProp() {
      return this.height;
   }

   public Property scaleProp() {
      return this.scale;
   }

   public static float extraHeight() {
      return instance == null ? 0.8F : instance.height.getInt(80) / 100.0F;
   }

   public static float worldScale() {
      return 0.025F * (instance == null ? 1.0F : instance.scale.getInt(100) / 100.0F);
   }

   public static int heightValue() {
      return instance == null ? 80 : instance.height.getInt(80);
   }

   public static int scaleValue() {
      return instance == null ? 100 : instance.scale.getInt(100);
   }

   public static void setHeightValue(int var0) {
      if (instance != null) {
         instance.height.set(Math.max(0, Math.min(200, var0)));
      }
   }

   public static void setScaleValue(int var0) {
      if (instance != null) {
         instance.scale.set(Math.max(25, Math.min(300, var0)));
      }
   }

   private static List<AboveNametag.Part> collect(EntityPlayer var0, boolean var1) {
      ArrayList var2 = new ArrayList();
      if (var1 ? Recovered_45.showAbove() : Recovered_45.showInline()) {
         Recovered_45.aboveNametag(var0, var2);
      }

      if (var1 ? Recovered_43.showAbove() : Recovered_43.showInline()) {
         Recovered_43.aboveNametag(var0, var2);
      }

      return var2;
   }

   private static String render(List<AboveNametag.Part> var0, boolean var1) {
      StringBuilder var2 = new StringBuilder();
      boolean var3 = true;

      for (AboveNametag.Part var5 : var0) {
         if (!var3 || var1) {
            var2.append(' ');
         }

         var3 = false;
         if (var5.icon == Items.iron_chestplate) {
            var2.append(S.d("3CQomK9J86o=", 868537148)).append(var5.text);
         } else if (var5.icon == Items.diamond) {
            var2.append(S.d("psTihAk6", 143399042)).append(var5.text);
         } else if (var5.icon == Items.emerald) {
            var2.append(S.d("6h6Wt6lw", -339998194)).append(var5.text);
         } else {
            var2.append(var5.text);
         }
      }

      return var2.toString();
   }

   public static String inlineText(EntityPlayer var0) {
      Minecraft var1 = Minecraft.getMinecraft();
      if (var0 != null && var0 != var1.thePlayer) {
         List var2 = collect(var0, false);
         return var2.isEmpty() ? null : render(var2, true);
      } else {
         return null;
      }
   }

   public static String aboveText(EntityPlayer var0) {
      Minecraft var1 = Minecraft.getMinecraft();
      if (var0 != null && var0 != var1.thePlayer) {
         List var2 = collect(var0, true);
         return var2.isEmpty() ? null : render(var2, false);
      } else {
         return null;
      }
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (var2.theWorld != null && var2.thePlayer != null) {
         if (Recovered_45.showAbove() || Recovered_43.showAbove()) {
            RenderManager var3 = var2.getRenderManager();
            float var4 = var1.partialTicks;

            for (EntityPlayer var6 : var2.theWorld.playerEntities) {
               if (var6 != var2.thePlayer && !var6.isDead && !var6.isInvisible() && !(var6.getDistanceSqToEntity(var2.thePlayer) > 4096.0)) {
                  String var7 = aboveText(var6);
                  if (var7 != null && !var7.isEmpty()) {
                     double var8 = var6.lastTickPosX + (var6.posX - var6.lastTickPosX) * var4 - var3.viewerPosX;
                     double var10 = var6.lastTickPosY + (var6.posY - var6.lastTickPosY) * var4 - var3.viewerPosY;
                     double var12 = var6.lastTickPosZ + (var6.posZ - var6.lastTickPosZ) * var4 - var3.viewerPosZ;
                     float var14 = var6.height + (var6.isSneaking() ? extraHeight() - 0.4F : extraHeight());
                     GlStateManager.pushMatrix();

                     try {
                        GlStateManager.translate((float)var8, (float)var10 + var14, (float)var12);
                        GlStateManager.rotate(-var3.playerViewY, 0.0F, 1.0F, 0.0F);
                        GlStateManager.rotate(var3.playerViewX, 1.0F, 0.0F, 0.0F);
                        GlStateManager.scale(-worldScale(), -worldScale(), worldScale());
                        GlStateManager.disableLighting();
                        GlStateManager.disableDepth();
                        GlStateManager.depthMask(false);
                        GlStateManager.enableBlend();
                        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
                        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                        int var15 = var2.fontRendererObj.getStringWidth(var7) / 2;
                        Gui.drawRect(-var15 - 2, -2, var15 + 2, 9, -1879048192);
                        GlStateManager.enableBlend();
                        GlStateManager.enableTexture2D();
                        var2.fontRendererObj.drawString(var7, -var15, 0, -1);
                     } finally {
                        GlStateManager.enableDepth();
                        GlStateManager.depthMask(true);
                        GlStateManager.disableBlend();
                        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                        GlStateManager.popMatrix();
                     }
                  }
               }
            }
         }
      }
   }

   public static final class Part {
      final Item icon;
      final String text;

      public Part(Item var1, String var2) {
         this.icon = var1;
         this.text = var2;
      }
   }
}
