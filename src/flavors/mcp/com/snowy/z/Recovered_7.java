package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.core.event.RenderWorldLastEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import org.lwjgl.opengl.GL11;

public final class Recovered_7 {
   private final Recovered_4 config;
   private final Recovered_6 handler;

   public Recovered_7(Recovered_4 var1, Recovered_6 var2) {
      this.config = var1;
      this.handler = var2;
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      if (this.config.enabled() && this.config.landingMarker()) {
         Vec3 var2 = this.handler.getPearlTracker().getInterceptPoint();
         if (var2 != null) {
            this.drawBox(var2, this.handler.getPearlTracker().isStable() ? 5636095 : 16755251, var1.partialTicks);
         }
      }
   }

   private void drawBox(Vec3 var1, int var2, float var3) {
      Minecraft var4 = Minecraft.getMinecraft();
      double var5 = var4.getRenderManager().viewerPosX;
      double var7 = var4.getRenderManager().viewerPosY;
      double var9 = var4.getRenderManager().viewerPosZ;
      double var11 = MathHelper.floor_double(var1.xCoord) - var5;
      double var13 = MathHelper.floor_double(var1.yCoord) - var7;
      double var15 = MathHelper.floor_double(var1.zCoord) - var9;
      AxisAlignedBB var17 = new AxisAlignedBB(var11, var13, var15, var11 + 1.0, var13 + 1.0, var15 + 1.0);
      GlStateManager.pushMatrix();
      GlStateManager.enableBlend();
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      GlStateManager.disableTexture2D();
      GlStateManager.disableDepth();
      GlStateManager.depthMask(false);
      GL11.glLineWidth(2.0F);
      float var18 = (var2 >> 16 & 0xFF) / 255.0F;
      float var19 = (var2 >> 8 & 0xFF) / 255.0F;
      float var20 = (var2 & 0xFF) / 255.0F;
      GlStateManager.color(var18, var19, var20, 1.0F);
      Tessellator var21 = Tessellator.getInstance();
      WorldRenderer var22 = var21.getWorldRenderer();
      var22.begin(1, DefaultVertexFormats.POSITION);
      this.edges(var22, var17);
      var21.draw();
      GlStateManager.depthMask(true);
      GlStateManager.enableDepth();
      GlStateManager.enableTexture2D();
      GlStateManager.disableBlend();
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.popMatrix();
   }

   private void edges(WorldRenderer var1, AxisAlignedBB var2) {
      double[][] var3 = new double[][]{
         {var2.minX, var2.minY, var2.minZ},
         {var2.maxX, var2.minY, var2.minZ},
         {var2.maxX, var2.minY, var2.maxZ},
         {var2.minX, var2.minY, var2.maxZ},
         {var2.minX, var2.maxY, var2.minZ},
         {var2.maxX, var2.maxY, var2.minZ},
         {var2.maxX, var2.maxY, var2.maxZ},
         {var2.minX, var2.maxY, var2.maxZ}
      };
      int[][] var4 = new int[][]{{0, 1}, {1, 2}, {2, 3}, {3, 0}, {4, 5}, {5, 6}, {6, 7}, {7, 4}, {0, 4}, {1, 5}, {2, 6}, {3, 7}};

      for (int[] var8 : var4) {
         for (int var12 : var8) {
            var1.pos(var3[var12][0], var3[var12][1], var3[var12][2]).endVertex();
         }
      }
   }

   @SubscribeEvent
   public void onRenderTick(TickEvent.RenderTickEvent var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.phase == TickEvent.Phase.END
         && this.config.enabled()
         && this.config.statusHud()
         && var2.thePlayer != null
         && var2.theWorld != null
         && var2.currentScreen == null) {
         if (this.handler.inBedWarsGame() || this.config.debug()) {
            ScaledResolution var3 = new ScaledResolution(var2);
            float var4 = 4.0F;
            float var5 = var3.getScaledHeight() / 2.0F + 12.0F;
            var2.fontRendererObj
               .drawStringWithShadow(S.d("UnR9WrU9XYXzT1CSBIucBW3/6HB53A==", -1806842916) + this.handler.getStatus(), var4, var5, this.handler.getStatusColor());
            Vec3 var6 = this.handler.getPearlTracker().getInterceptPoint();
            String var7;
            if (var6 == null) {
               var7 = this.handler.fireballSlot() >= 0 ? S.d("mjs8Up5KGLnrkce1SLSmhg==", -726934658) : S.d("xQCPGRPkSVDt7C2o5nq0Z58mn0zOmQ==", 813404623);
            } else {
               double var8 = var6.distanceTo(new Vec3(var2.thePlayer.posX, var2.thePlayer.posY, var2.thePlayer.posZ));
               var7 = S.d("QNKvKg1Y+K24W0B9", -2063045841)
                  + Recovered_6.format(this.handler.getPearlTracker().getTicksToIntercept())
                  + S.d("0/i7KadRSoN/CQ==", -2087274745)
                  + Recovered_6.format(var8)
                  + S.d("4jSDgbFJ2qdEEBBecC/eSA==", 1117272682)
                  + this.handler.getModel().flightTicks(var8)
                  + S.d("FSg=", -1245744522)
                  + (this.handler.getModel().isMeasured() ? S.d("l855U8WALgpTUNxFtzxtihcxtCSjIg==", 1490150411) : "");
            }

            var2.fontRendererObj.drawStringWithShadow(var7, var4, var5 + 11.0F, -5592406);
            if (this.config.debug()) {
               String var13 = S.d("/zec2TgZnp4jWw1+", 644475852) + this.handler.getGate();
               String var9 = S.d("YfMGYrquqgBTfEb1i+orUA==", -69096981)
                  + this.handler.getPearlTracker().getPearlsSeen()
                  + S.d("bZoPqm6GjunMLkBJinSXUc6bmtI=", 116248900)
                  + this.handler.getPearlTracker().getAgreement()
                  + S.d("bLsfC6glT8wRiLYtQrFC/xf81Oq9p5E1Uj0=", 310292418)
                  + this.handler.getPearlTracker().getLastReject();
               var2.fontRendererObj
                  .drawStringWithShadow(var13, var4, var5 + 22.0F, S.d("qDci52brwLjZew==", 2050213357).equals(this.handler.getGate()) ? -11141291 : -21965);
               var2.fontRendererObj.drawStringWithShadow(var9, var4, var5 + 33.0F, -7829368);
               String var10 = S.d("58Z6j4OjsBg1sg==", -2095507862)
                  + (
                     this.handler.getBedTracker().hasBed()
                        ? (int)this.handler.getBedTracker().getBed().xCoord
                           + S.d("rqBFGA==", -14503381)
                           + (int)this.handler.getBedTracker().getBed().yCoord
                           + S.d("+Akfpg==", -1122014229)
                           + (int)this.handler.getBedTracker().getBed().zCoord
                           + S.d("r1gaxZwaWsg=", 1224131665)
                           + Recovered_6.format(
                              this.handler.getBedTracker().getBed().distanceTo(new Vec3(var2.thePlayer.posX, var2.thePlayer.posY, var2.thePlayer.posZ))
                           )
                           + S.d("R4yMU1g1lVZnix+fgRc=", 134646849)
                        : S.d("1dOOPj3ZuiAy3CYqTuE+8oc6", -357390984)
                  );
               var2.fontRendererObj.drawStringWithShadow(var10, var4, var5 + 44.0F, this.handler.getBedTracker().hasBed() ? -7829368 : -21965);
               String var11 = S.d("6rpTzUuoQjQS+8/9QzQ=", -916969537)
                  + (this.handler.getModel().isMeasured() ? S.d("GIdqaJK9GSkgq9+uO7SFjA==", -356866298) : S.d("hNjYM0RZNaWN9KsW", 601096046))
                  + S.d("lEQ8AVdNtBXsI694p5Q=", 1186826108)
                  + this.handler.getModel().getSpawnDelay()
                  + S.d("GhokHUaq/HwaXTpp26I=", 1513706730)
                  + this.handler.getModel().flightTicks(10.0)
                  + S.d("ZIZYTJMc75hKVxWeXOk=", -1044811384)
                  + this.handler.getModel().flightTicks(20.0)
                  + S.d("rM3D6YSbOwRzj1ZrQeU=", 921721475)
                  + this.handler.getModel().flightTicks(40.0)
                  + S.d("+54=", 456857198);
               var2.fontRendererObj.drawStringWithShadow(var11, var4, var5 + 55.0F, -7829368);
               var2.fontRendererObj.drawStringWithShadow(S.d("w5y58l562y9tQA==", -780766811) + this.handler.getAimReadout(), var4, var5 + 66.0F, -7829368);
               String var12 = this.handler.getMixinReadout();
               var2.fontRendererObj
                  .drawStringWithShadow(
                     S.d("QVA7Kq5D7WHjoEnt3FU=", 753126723) + var12,
                     var4,
                     var5 + 77.0F,
                     var12.startsWith(S.d("6kayzJzRK7yqUm6pDsXiMOoHVC31bG8QpFg=", -442496799)) ? -7829368 : -43691
                  );
               var2.fontRendererObj
                  .drawStringWithShadow(
                     S.d("MBt0XAzUDi2IQ+3ApD2ufGxp", 1621131919) + this.handler.getPearlTracker().getTargetThrower(), var4, var5 + 88.0F, -7829368
                  );
            }
         }
      }
   }
}
