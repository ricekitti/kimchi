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

public final class Recovered_3y {
   private final Recovered_2o config;
   private final z handler;

   public Recovered_3y(Recovered_2o var1, z var2) {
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
      Minecraft var4 = Minecraft.func_71410_x();
      double var5 = var4.func_175598_ae().field_78730_l;
      double var7 = var4.func_175598_ae().field_78731_m;
      double var9 = var4.func_175598_ae().field_78728_n;
      double var11 = MathHelper.func_76128_c(var1.field_72450_a) - var5;
      double var13 = MathHelper.func_76128_c(var1.field_72448_b) - var7;
      double var15 = MathHelper.func_76128_c(var1.field_72449_c) - var9;
      AxisAlignedBB var17 = new AxisAlignedBB(var11, var13, var15, var11 + 1.0, var13 + 1.0, var15 + 1.0);
      GlStateManager.func_179094_E();
      GlStateManager.func_179147_l();
      GlStateManager.func_179120_a(770, 771, 1, 0);
      GlStateManager.func_179090_x();
      GlStateManager.func_179097_i();
      GlStateManager.func_179132_a(false);
      GL11.glLineWidth(2.0F);
      float var18 = (var2 >> 16 & 0xFF) / 255.0F;
      float var19 = (var2 >> 8 & 0xFF) / 255.0F;
      float var20 = (var2 & 0xFF) / 255.0F;
      GlStateManager.func_179131_c(var18, var19, var20, 1.0F);
      Tessellator var21 = Tessellator.func_178181_a();
      WorldRenderer var22 = var21.func_178180_c();
      var22.func_181668_a(1, DefaultVertexFormats.field_181705_e);
      this.edges(var22, var17);
      var21.func_78381_a();
      GlStateManager.func_179132_a(true);
      GlStateManager.func_179126_j();
      GlStateManager.func_179098_w();
      GlStateManager.func_179084_k();
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.func_179121_F();
   }

   private void edges(WorldRenderer var1, AxisAlignedBB var2) {
      double[][] var3 = new double[][]{
         {var2.field_72340_a, var2.field_72338_b, var2.field_72339_c},
         {var2.field_72336_d, var2.field_72338_b, var2.field_72339_c},
         {var2.field_72336_d, var2.field_72338_b, var2.field_72334_f},
         {var2.field_72340_a, var2.field_72338_b, var2.field_72334_f},
         {var2.field_72340_a, var2.field_72337_e, var2.field_72339_c},
         {var2.field_72336_d, var2.field_72337_e, var2.field_72339_c},
         {var2.field_72336_d, var2.field_72337_e, var2.field_72334_f},
         {var2.field_72340_a, var2.field_72337_e, var2.field_72334_f}
      };
      int[][] var4 = new int[][]{{0, 1}, {1, 2}, {2, 3}, {3, 0}, {4, 5}, {5, 6}, {6, 7}, {7, 4}, {0, 4}, {1, 5}, {2, 6}, {3, 7}};

      for (int[] var8 : var4) {
         for (int var12 : var8) {
            var1.func_181662_b(var3[var12][0], var3[var12][1], var3[var12][2]).func_181675_d();
         }
      }
   }

   @SubscribeEvent
   public void onRenderTick(TickEvent.RenderTickEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.phase == TickEvent.Phase.END
         && this.config.enabled()
         && this.config.statusHud()
         && var2.field_71439_g != null
         && var2.field_71441_e != null
         && var2.field_71462_r == null) {
         if (this.handler.inBedWarsGame() || this.config.debug()) {
            ScaledResolution var3 = new ScaledResolution(var2);
            float var4 = 4.0F;
            float var5 = var3.func_78328_b() / 2.0F + 12.0F;
            var2.field_71466_p
               .func_175063_a(S.d("lauDwB+OztTy0b3Kz0ADrBvxvkmhRw==", 910774664) + this.handler.getStatus(), var4, var5, this.handler.getStatusColor());
            Vec3 var6 = this.handler.getPearlTracker().getInterceptPoint();
            String var7;
            if (var6 == null) {
               var7 = this.handler.fireballSlot() >= 0 ? S.d("o5JDq55Cw2uM8rsV3l67PQ==", 958922897) : S.d("hTw5qnetUoCVWFkUPm55qGAFyXQm1A==", 832882252);
            } else {
               double var8 = var6.func_72438_d(new Vec3(var2.field_71439_g.field_70165_t, var2.field_71439_g.field_70163_u, var2.field_71439_g.field_70161_v));
               var7 = S.d("rLg7B+nBPefxwtDT", -1913036677)
                  + z.format(this.handler.getPearlTracker().getTicksToIntercept())
                  + S.d("zaoadyuVoRaE+w==", 260549646)
                  + z.format(var8)
                  + S.d("j8At0JY4Fxq/TXrTwlwvDg==", 1233864835)
                  + this.handler.getModel().flightTicks(var8)
                  + S.d("eZU=", 296841476)
                  + (this.handler.getModel().isMeasured() ? S.d("zla1HTydUWi8wS8cKqLQjJx/F0QH/w==", -905113933) : "");
            }

            var2.field_71466_p.func_175063_a(var7, var4, var5 + 11.0F, -5592406);
            if (this.config.debug()) {
               String var13 = S.d("lWTCxXQHg43gWrLy", -1507503237) + this.handler.getGate();
               String var9 = S.d("mVyE1koI8XyqoRHNlLc6/Q==", 582716738)
                  + this.handler.getPearlTracker().getPearlsSeen()
                  + S.d("hkm/5/y7trfNMZAeIsBPx9kRu6w=", 1712933923)
                  + this.handler.getPearlTracker().getAgreement()
                  + S.d("LYJJvvMqIUDt7YXD5JVDzwTT2Uucskor5cY=", -1100209308)
                  + this.handler.getPearlTracker().getLastReject();
               var2.field_71466_p
                  .func_175063_a(var13, var4, var5 + 22.0F, S.d("gG0FBNARv5O7jw==", 1823944744).equals(this.handler.getGate()) ? -11141291 : -21965);
               var2.field_71466_p.func_175063_a(var9, var4, var5 + 33.0F, -7829368);
               String var10 = S.d("sb/QPa57lhqXhA==", 265385)
                  + (
                     this.handler.getBedTracker().hasBed()
                        ? (int)this.handler.getBedTracker().getBed().field_72450_a
                           + S.d("F34qQA==", 681873078)
                           + (int)this.handler.getBedTracker().getBed().field_72448_b
                           + S.d("f6KsAg==", -2145317505)
                           + (int)this.handler.getBedTracker().getBed().field_72449_c
                           + S.d("Q/2qOxlWtPg=", 180345311)
                           + z.format(
                              this.handler
                                 .getBedTracker()
                                 .getBed()
                                 .func_72438_d(new Vec3(var2.field_71439_g.field_70165_t, var2.field_71439_g.field_70163_u, var2.field_71439_g.field_70161_v))
                           )
                           + S.d("t6n8t2I5etEGz6veIPY=", 3222163)
                        : S.d("1q+xAy/8MgGowDL8FdndR4bL", -636817159)
                  );
               var2.field_71466_p.func_175063_a(var10, var4, var5 + 44.0F, this.handler.getBedTracker().hasBed() ? -7829368 : -21965);
               String var11 = S.d("cSoC6BVXbRU9SFq+IR8=", 945998372)
                  + (this.handler.getModel().isMeasured() ? S.d("RxgLjiI1NgTTVof17XOqAQ==", -782126362) : S.d("Pkp4F8chDRAqiBQv", 962300300))
                  + S.d("JSgnyMY59U0ky7WKpE4=", 1166993656)
                  + this.handler.getModel().getSpawnDelay()
                  + S.d("PZweanZ+wt9dRiAnN1c=", 89722492)
                  + this.handler.getModel().flightTicks(10.0)
                  + S.d("HnYCVsQljLov/YpMeyw=", 334049084)
                  + this.handler.getModel().flightTicks(20.0)
                  + S.d("DF7n5kumtXAfe6DKhQs=", 1384086218)
                  + this.handler.getModel().flightTicks(40.0)
                  + S.d("Xfw=", -1040347784);
               var2.field_71466_p.func_175063_a(var11, var4, var5 + 55.0F, -7829368);
               var2.field_71466_p.func_175063_a(S.d("/cSAoKL8FxV4Ow==", 1863891653) + this.handler.getAimReadout(), var4, var5 + 66.0F, -7829368);
               String var12 = this.handler.getMixinReadout();
               var2.field_71466_p
                  .func_175063_a(
                     S.d("nUwZhp7qvoVUNqYRyXM=", 891145250) + var12,
                     var4,
                     var5 + 77.0F,
                     var12.startsWith(S.d("qaCQuAvl42YrCzl2Mh4IW/jmLrm8VkwfYDQ=", -1828259490)) ? -7829368 : -43691
                  );
               var2.field_71466_p
                  .func_175063_a(S.d("pWVShOajtfTVaqlIZACO/IEL", 1930380054) + this.handler.getPearlTracker().getTargetThrower(), var4, var5 + 88.0F, -7829368);
            }
         }
      }
   }
}
