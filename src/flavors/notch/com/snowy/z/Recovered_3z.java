package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.core.event.RenderWorldLastEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import org.lwjgl.opengl.GL11;

public final class Recovered_3z {
   private final Recovered_2o config;
   private final Recovered_13 handler;

   public Recovered_3z(Recovered_2o var1, Recovered_13 var2) {
      this.config = var1;
      this.handler = var2;
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      if (this.config.enabled() && this.config.landingMarker()) {
         aui var2 = this.handler.getPearlTracker().getInterceptPoint();
         if (var2 != null) {
            this.drawBox(var2, this.handler.getPearlTracker().isStable() ? 5636095 : 16755251, var1.partialTicks);
         }
      }
   }

   private void drawBox(aui var1, int var2, float var3) {
      ave var4 = ave.A();
      double var5 = var4.af().h;
      double var7 = var4.af().i;
      double var9 = var4.af().j;
      double var11 = ns.c(var1.a) - var5;
      double var13 = ns.c(var1.b) - var7;
      double var15 = ns.c(var1.c) - var9;
      aug var17 = new aug(var11, var13, var15, var11 + 1.0, var13 + 1.0, var15 + 1.0);
      bfl.E();
      bfl.l();
      bfl.a(770, 771, 1, 0);
      bfl.x();
      bfl.i();
      bfl.a(false);
      GL11.glLineWidth(2.0F);
      float var18 = (var2 >> 16 & 0xFF) / 255.0F;
      float var19 = (var2 >> 8 & 0xFF) / 255.0F;
      float var20 = (var2 & 0xFF) / 255.0F;
      bfl.c(var18, var19, var20, 1.0F);
      bfx var21 = bfx.a();
      bfd var22 = var21.c();
      var22.a(1, bms.e);
      this.edges(var22, var17);
      var21.b();
      bfl.a(true);
      bfl.j();
      bfl.w();
      bfl.k();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      bfl.F();
   }

   private void edges(bfd var1, aug var2) {
      double[][] var3 = new double[][]{
         {var2.a, var2.b, var2.c},
         {var2.d, var2.b, var2.c},
         {var2.d, var2.b, var2.f},
         {var2.a, var2.b, var2.f},
         {var2.a, var2.e, var2.c},
         {var2.d, var2.e, var2.c},
         {var2.d, var2.e, var2.f},
         {var2.a, var2.e, var2.f}
      };
      int[][] var4 = new int[][]{{0, 1}, {1, 2}, {2, 3}, {3, 0}, {4, 5}, {5, 6}, {6, 7}, {7, 4}, {0, 4}, {1, 5}, {2, 6}, {3, 7}};

      for (int[] var8 : var4) {
         for (int var12 : var8) {
            var1.b(var3[var12][0], var3[var12][1], var3[var12][2]).d();
         }
      }
   }

   @SubscribeEvent
   public void onRenderTick(TickEvent.RenderTickEvent var1) {
      ave var2 = ave.A();
      if (var1.phase == TickEvent.Phase.END && this.config.enabled() && this.config.statusHud() && var2.h != null && var2.f != null && var2.m == null) {
         if (this.handler.inBedWarsGame() || this.config.debug()) {
            avr var3 = new avr(var2);
            float var4 = 4.0F;
            float var5 = var3.b() / 2.0F + 12.0F;
            var2.k.a(S.d("s2Bf2hqQ4RODrfYa+Y4j9ZYWLROV9g==", -203377929) + this.handler.getStatus(), var4, var5, this.handler.getStatusColor());
            aui var6 = this.handler.getPearlTracker().getInterceptPoint();
            String var7;
            if (var6 == null) {
               var7 = this.handler.fireballSlot() >= 0 ? S.d("bU6W1/IVbUl7M97cv22ppQ==", 1118381088) : S.d("XvFC0jpFQo47irv1hOxq2Vwbaq/Ohg==", -1980131608);
            } else {
               double var8 = var6.f(new aui(var2.h.s, var2.h.t, var2.h.u));
               var7 = S.d("PSpBDAc3EmTGFfKQ", -18357761)
                  + Recovered_13.format(this.handler.getPearlTracker().getTicksToIntercept())
                  + S.d("GY627gBUgD8vmw==", -1500477273)
                  + Recovered_13.format(var8)
                  + S.d("ChahgOH7GohoyyChaIaPVg==", -517117052)
                  + this.handler.getModel().flightTicks(var8)
                  + S.d("rVI=", -1355743874)
                  + (this.handler.getModel().isMeasured() ? S.d("BWGgQwqCfghEn4q/q3L0jtxwzefi5Q==", 306122926) : "");
            }

            var2.k.a(var7, var4, var5 + 11.0F, -5592406);
            if (this.config.debug()) {
               String var13 = S.d("5Sal0GY9cqJLN4Tu", -842139877) + this.handler.getGate();
               String var9 = S.d("stmar4gHsrUVT+ohDtHweg==", 588438010)
                  + this.handler.getPearlTracker().getPearlsSeen()
                  + S.d("QLTtTmu3/wM0267aufdAHN4hB0A=", 1830832817)
                  + this.handler.getPearlTracker().getAgreement()
                  + S.d("G8CSM8HQsnNf/fqfpgeq98RK+/7INY7r54E=", -2013087020)
                  + this.handler.getPearlTracker().getLastReject();
               var2.k.a(var13, var4, var5 + 22.0F, S.d("0b5M8kLNkMfGzw==", -566922925).equals(this.handler.getGate()) ? -11141291 : -21965);
               var2.k.a(var9, var4, var5 + 33.0F, -7829368);
               String var10 = S.d("MhS5M7KmQreS7Q==", 951124106)
                  + (
                     this.handler.getBedTracker().hasBed()
                        ? (int)this.handler.getBedTracker().getBed().a
                           + S.d("Y9TjSg==", 195179539)
                           + (int)this.handler.getBedTracker().getBed().b
                           + S.d("/7uHaw==", 953884471)
                           + (int)this.handler.getBedTracker().getBed().c
                           + S.d("KRbdMjLD3oo=", -1914656034)
                           + Recovered_13.format(this.handler.getBedTracker().getBed().f(new aui(var2.h.s, var2.h.t, var2.h.u)))
                           + S.d("xJcy0aQxyPvv6mIvpCE=", 494726513)
                        : S.d("dYYKRCg5byDBKDn3nsCFI6fU", 1695441725)
                  );
               var2.k.a(var10, var4, var5 + 44.0F, this.handler.getBedTracker().hasBed() ? -7829368 : -21965);
               String var11 = S.d("PqjcnEZXiwzYLcsZdbs=", 1092944073)
                  + (this.handler.getModel().isMeasured() ? S.d("QEWWtgwghgzEHlHLU8+XQQ==", 1896459352) : S.d("26agBEJov2U6Sqiv", 798457946))
                  + S.d("IPq09KF2TQ6UEbuxpQQ=", 90834930)
                  + this.handler.getModel().getSpawnDelay()
                  + S.d("BkE9eOA0ZAySeEO3ATw=", -585353223)
                  + this.handler.getModel().flightTicks(10.0)
                  + S.d("kbw9/t9ivK2sOKK9uQE=", -936629196)
                  + this.handler.getModel().flightTicks(20.0)
                  + S.d("mOolGRa65sjOxvay30I=", -1234154037)
                  + this.handler.getModel().flightTicks(40.0)
                  + S.d("66Y=", 487385220);
               var2.k.a(var11, var4, var5 + 55.0F, -7829368);
               var2.k.a(S.d("cA8bmhH1smJYvQ==", -636648123) + this.handler.getAimReadout(), var4, var5 + 66.0F, -7829368);
               String var12 = this.handler.getMixinReadout();
               var2.k
                  .a(
                     S.d("4vkMGjHKTnkmipNVkfQ=", -304271429) + var12,
                     var4,
                     var5 + 77.0F,
                     var12.startsWith(S.d("P8kAOC832GKyXkaUdKgxDu8oRYpDiW03QZQ=", 1240384993)) ? -7829368 : -43691
                  );
               var2.k.a(S.d("zpBI2vK5tHCXaFL/nLA4petv", 735876214) + this.handler.getPearlTracker().getTargetThrower(), var4, var5 + 88.0F, -7829368);
            }
         }
      }
   }
}
