package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderWorldLastEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.util.Bots;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;

public final class Recovered_1j {
   public static final String CAT = S.d("xc6V3C1OMRyy84f930oSoIf7", 1292569013);
   private static Recovered_1j instance;
   private final Property enabled;
   private final Set<Entity> revealed = new HashSet<>();

   public Recovered_1j(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("E080QovmZn8pxjiFtSlZegJn", -2046754780),
         S.d("kNZkDPCSDmHIsHvTNF4=", -1899561028),
         false,
         S.d("a8ngJN1Q8OKkh4oxqoxCWVQlUdx0HJ7IQfe+A8cn02aUH7+UNsDvrN9AECRyTqK1", 1685668581)
      );
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public static void beforeRender(Entity var0) {
      Recovered_1j var1 = instance;
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1 != null && var1.enabled.getBoolean() && var0 instanceof EntityPlayer && var0 != var2.thePlayer && var0.isInvisible()) {
         var0.setInvisible(false);
         var1.revealed.add(var0);
      }
   }

   public static void afterRender(Entity var0) {
      Recovered_1j var1 = instance;
      if (!Recovered_1o.ghostPass()) {
         if (var1 != null && var1.revealed.remove(var0)) {
            var0.setInvisible(true);
         }
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.START && !this.revealed.isEmpty()) {
         for (Entity var3 : this.revealed) {
            var3.setInvisible(true);
         }

         this.revealed.clear();
      }
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (this.enabled.getBoolean() && var2.theWorld != null && var2.thePlayer != null) {
         RenderManager var3 = var2.getRenderManager();
         Frustum var4 = null;
         float var5 = var1.partialTicks;

         for (EntityPlayer var7 : var2.theWorld.playerEntities) {
            if (var7 != var2.thePlayer && var7.isInvisible() && !var7.isDead && var7.deathTime <= 0 && !Bots.isBot(var2, var7)) {
               if (var4 == null) {
                  var4 = new Frustum();
                  var4.setPosition(var3.viewerPosX, var3.viewerPosY, var3.viewerPosZ);
               }

               if (var4.isBoundingBoxInFrustum(var7.getEntityBoundingBox().expand(0.5, 1.5, 0.5))) {
                  double var8 = var7.lastTickPosX + (var7.posX - var7.lastTickPosX) * var5 - var3.viewerPosX;
                  double var10 = var7.lastTickPosY + (var7.posY - var7.lastTickPosY) * var5 - var3.viewerPosY;
                  double var12 = var7.lastTickPosZ + (var7.posZ - var7.lastTickPosZ) * var5 - var3.viewerPosZ;
                  float var14 = var7.height + (var7.isSneaking() ? 0.85F : 1.05F);
                  GlStateManager.pushMatrix();

                  try {
                     GlStateManager.translate((float)var8, (float)var10 + var14, (float)var12);
                     GlStateManager.rotate(-var3.playerViewY, 0.0F, 1.0F, 0.0F);
                     GlStateManager.rotate(var3.playerViewX, 1.0F, 0.0F, 0.0F);
                     GlStateManager.scale(-0.025F, -0.025F, 0.025F);
                     GlStateManager.disableLighting();
                     GlStateManager.disableDepth();
                     GlStateManager.depthMask(false);
                     GlStateManager.enableTexture2D();
                     GlStateManager.enableBlend();
                     GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
                     GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                     String var15 = S.d("xsMQyUZkdyiIIKrTwEvOzTpB", 1324300557);
                     int var16 = var2.fontRendererObj.getStringWidth(var15) / 2;
                     Gui.drawRect(-var16 - 4, -6, var16 + 4, 6, -1877999592);
                     Gui.drawRect(-var16 - 4, 5, var16 + 4, 6, -4883457);
                     GlStateManager.enableBlend();
                     GlStateManager.enableTexture2D();
                     var2.fontRendererObj.drawString(var15, -var16, -4, -3100417);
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
