package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.core.event.RenderWorldLastEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_37925375;
import net.minecraft.unmapped.C_43718703;
import net.minecraft.unmapped.C_45510667;
import net.minecraft.unmapped.C_82690114;
import net.minecraft.unmapped.C_90362304;
import net.minecraft.unmapped.C_93396801;
import net.minecraft.unmapped.C_94584382;
import net.minecraft.unmapped.C_96603444;
import org.lwjgl.opengl.GL11;

public final class Recovered_3x {
   private final Recovered_2o config;
   private final Recovered_12 handler;

   public Recovered_3x(Recovered_2o var1, Recovered_12 var2) {
      this.config = var1;
      this.handler = var2;
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      if (this.config.enabled() && this.config.landingMarker()) {
         C_94584382 var2 = this.handler.getPearlTracker().getInterceptPoint();
         if (var2 != null) {
            this.drawBox(var2, this.handler.getPearlTracker().isStable() ? 5636095 : 16755251, var1.partialTicks);
         }
      }
   }

   private void drawBox(C_94584382 var1, int var2, float var3) {
      Minecraft var4 = Minecraft.m_20213497();
      double var5 = var4.m_64046137().f_38088493;
      double var7 = var4.m_64046137().f_85335818;
      double var9 = var4.m_64046137().f_51446732;
      double var11 = C_45510667.m_80489169(var1.f_96140729) - var5;
      double var13 = C_45510667.m_80489169(var1.f_95060918) - var7;
      double var15 = C_45510667.m_80489169(var1.f_88390642) - var9;
      C_82690114 var17 = new C_82690114(var11, var13, var15, var11 + 1.0, var13 + 1.0, var15 + 1.0);
      C_37925375.m_55305366();
      C_37925375.m_94088189();
      C_37925375.m_55656894(770, 771, 1, 0);
      C_37925375.m_52015173();
      C_37925375.m_21251773();
      C_37925375.m_94091499(false);
      GL11.glLineWidth(2.0F);
      float var18 = (var2 >> 16 & 0xFF) / 255.0F;
      float var19 = (var2 >> 8 & 0xFF) / 255.0F;
      float var20 = (var2 & 0xFF) / 255.0F;
      C_37925375.m_64365553(var18, var19, var20, 1.0F);
      C_96603444 var21 = C_96603444.m_23865043();
      C_93396801 var22 = var21.m_74061400();
      var22.m_90389466(1, C_90362304.f_63729920);
      this.edges(var22, var17);
      var21.m_70070273();
      C_37925375.m_94091499(true);
      C_37925375.m_62426402();
      C_37925375.m_33736929();
      C_37925375.m_72824863();
      C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
      C_37925375.m_23590488();
   }

   private void edges(C_93396801 var1, C_82690114 var2) {
      double[][] var3 = new double[][]{
         {var2.f_87518512, var2.f_80314167, var2.f_85940458},
         {var2.f_89130367, var2.f_80314167, var2.f_85940458},
         {var2.f_89130367, var2.f_80314167, var2.f_24562106},
         {var2.f_87518512, var2.f_80314167, var2.f_24562106},
         {var2.f_87518512, var2.f_98553650, var2.f_85940458},
         {var2.f_89130367, var2.f_98553650, var2.f_85940458},
         {var2.f_89130367, var2.f_98553650, var2.f_24562106},
         {var2.f_87518512, var2.f_98553650, var2.f_24562106}
      };
      int[][] var4 = new int[][]{{0, 1}, {1, 2}, {2, 3}, {3, 0}, {4, 5}, {5, 6}, {6, 7}, {7, 4}, {0, 4}, {1, 5}, {2, 6}, {3, 7}};

      for (int[] var8 : var4) {
         for (int var12 : var8) {
            var1.m_07150154(var3[var12][0], var3[var12][1], var3[var12][2]).m_27858740();
         }
      }
   }

   @SubscribeEvent
   public void onRenderTick(TickEvent.RenderTickEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.phase == TickEvent.Phase.END
         && this.config.enabled()
         && this.config.statusHud()
         && var2.f_28396371 != null
         && var2.f_26407825 != null
         && var2.f_70816363 == null) {
         if (this.handler.inBedWarsGame() || this.config.debug()) {
            C_43718703 var3 = new C_43718703(var2);
            float var4 = 4.0F;
            float var5 = var3.m_16103615() / 2.0F + 12.0F;
            var2.f_21497584
               .m_27673420(S.d("lNQqRsqcvtRYVVW4XnBdvp4Z4Jmalg==", 901111426) + this.handler.getStatus(), var4, var5, this.handler.getStatusColor());
            C_94584382 var6 = this.handler.getPearlTracker().getInterceptPoint();
            String var7;
            if (var6 == null) {
               var7 = this.handler.fireballSlot() >= 0 ? S.d("4RtzRGZCZHsLPnxfpEqL7Q==", 1897830670) : S.d("DyzgT4ELAvsrNZT092FWoAdICwA8OQ==", -1860146321);
            } else {
               double var8 = var6.m_74339345(new C_94584382(var2.f_28396371.f_78826675, var2.f_28396371.f_31030949, var2.f_28396371.f_97691941));
               var7 = S.d("Q7vUgDUkANB1cXq/", -1691080791)
                  + Recovered_12.format(this.handler.getPearlTracker().getTicksToIntercept())
                  + S.d("Cy6S/Qn5UFSAPg==", -668710127)
                  + Recovered_12.format(var8)
                  + S.d("k7AG+FmXBiNl41M086dO8g==", 1621059201)
                  + this.handler.getModel().flightTicks(var8)
                  + S.d("JaE=", 508088886)
                  + (this.handler.getModel().isMeasured() ? S.d("ejfxnSkCZOrhr6eLSAvfhq0QwRyWLQ==", -427139029) : "");
            }

            var2.f_21497584.m_27673420(var7, var4, var5 + 11.0F, -5592406);
            if (this.config.debug()) {
               String var13 = S.d("VtLWQrnc+/O7T7hF", 188911355) + this.handler.getGate();
               String var9 = S.d("qzBvZF9fuPLfSpGLitrYsg==", 423769351)
                  + this.handler.getPearlTracker().getPearlsSeen()
                  + S.d("A8cGFGgiao5n5wURkd3BvPe+APw=", 8852193)
                  + this.handler.getPearlTracker().getAgreement()
                  + S.d("tUktAWUnlh2qQo3xLDq6l4JxMjKh+AnRMXc=", 1303598146)
                  + this.handler.getPearlTracker().getLastReject();
               var2.f_21497584.m_27673420(var13, var4, var5 + 22.0F, S.d("+onLu+dWd7rZ/A==", 140232690).equals(this.handler.getGate()) ? -11141291 : -21965);
               var2.f_21497584.m_27673420(var9, var4, var5 + 33.0F, -7829368);
               String var10 = S.d("5bIGB7V0F+zbHw==", -1372383383)
                  + (
                     this.handler.getBedTracker().hasBed()
                        ? (int)this.handler.getBedTracker().getBed().f_96140729
                           + S.d("enJLJg==", 2141900864)
                           + (int)this.handler.getBedTracker().getBed().f_95060918
                           + S.d("SKG8+A==", 1463820837)
                           + (int)this.handler.getBedTracker().getBed().f_88390642
                           + S.d("xfSmw8rYkHQ=", -1151765450)
                           + Recovered_12.format(
                              this.handler
                                 .getBedTracker()
                                 .getBed()
                                 .m_74339345(new C_94584382(var2.f_28396371.f_78826675, var2.f_28396371.f_31030949, var2.f_28396371.f_97691941))
                           )
                           + S.d("AaMp2Mch1l4Ev+BUljg=", 1250108438)
                        : S.d("SFuM4Cw2mDwtsIVPvtUGJPSY", -600388713)
                  );
               var2.f_21497584.m_27673420(var10, var4, var5 + 44.0F, this.handler.getBedTracker().hasBed() ? -7829368 : -21965);
               String var11 = S.d("FoofYcOimmrjJx354Qw=", 594333931)
                  + (this.handler.getModel().isMeasured() ? S.d("dc4lI7/Oq7pCDOz4YliC9Q==", -1283135962) : S.d("qPTFFFHbiZkJjzN1", 1707975461))
                  + S.d("O3PO/cgAEjLvE//yzDo=", 79500360)
                  + this.handler.getModel().getSpawnDelay()
                  + S.d("nPtDP6mz/DR8ZOKoy0g=", -1993582548)
                  + this.handler.getModel().flightTicks(10.0)
                  + S.d("G4oXzNR8ukEpjj6Diys=", -1816928998)
                  + this.handler.getModel().flightTicks(20.0)
                  + S.d("KV8P1kyg1XN5kg8b2Rc=", 1408473242)
                  + this.handler.getModel().flightTicks(40.0)
                  + S.d("/ww=", -1247674670);
               var2.f_21497584.m_27673420(var11, var4, var5 + 55.0F, -7829368);
               var2.f_21497584.m_27673420(S.d("yUiwG5vAjWq9OQ==", 117112296) + this.handler.getAimReadout(), var4, var5 + 66.0F, -7829368);
               String var12 = this.handler.getMixinReadout();
               var2.f_21497584
                  .m_27673420(
                     S.d("p4h9UI6alrn8jtKdDcs=", -496674961) + var12,
                     var4,
                     var5 + 77.0F,
                     var12.startsWith(S.d("MS7vMAfy2jVgrEBSEUsnWXlmThGkzo2+s30=", -930140441)) ? -7829368 : -43691
                  );
               var2.f_21497584
                  .m_27673420(S.d("3qJ+EHkzYoZoG8klL88LeUyG", -861726982) + this.handler.getPearlTracker().getTargetThrower(), var4, var5 + 88.0F, -7829368);
            }
         }
      }
   }
}
