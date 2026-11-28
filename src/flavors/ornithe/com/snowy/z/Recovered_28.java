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
import net.minecraft.unmapped.C_29058632;
import net.minecraft.unmapped.C_32232284;
import net.minecraft.unmapped.C_37925375;
import net.minecraft.unmapped.C_40996800;
import net.minecraft.unmapped.C_42232651;
import net.minecraft.unmapped.C_60973827;

public final class Recovered_28 {
   public static final String CAT = S.d("pFZgr1Nv5MDe98Ua2LvOkvyc", -1170365544);
   private static Recovered_28 instance;
   private final Property enabled;
   private final Set<C_42232651> revealed = new HashSet<>();

   public Recovered_28(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("H/1Y0Y/AcDVP5C4IoZbEdmvs", -117281004),
         S.d("Ikjl364M1iFCSrcSK1Y=", 814332785),
         false,
         S.d("dTdpCzFW43KOsusEj2dvjGpKVOa/w+OeK46233Zaur0gqTyzDMJ6oVYbkk9Lhp4p", -304966324)
      );
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public static void beforeRender(C_42232651 var0) {
      Recovered_28 var1 = instance;
      Minecraft var2 = Minecraft.m_20213497();
      if (var1 != null && var1.enabled.getBoolean() && var0 instanceof C_40996800 && var0 != var2.f_28396371 && var0.m_69151229()) {
         var0.m_73397844(false);
         var1.revealed.add(var0);
      }
   }

   public static void afterRender(C_42232651 var0) {
      Recovered_28 var1 = instance;
      if (!Recovered_2b.ghostPass()) {
         if (var1 != null && var1.revealed.remove(var0)) {
            var0.m_73397844(true);
         }
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.START && !this.revealed.isEmpty()) {
         for (C_42232651 var3 : this.revealed) {
            var3.m_73397844(true);
         }

         this.revealed.clear();
      }
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (this.enabled.getBoolean() && var2.f_26407825 != null && var2.f_28396371 != null) {
         C_32232284 var3 = var2.m_64046137();
         C_60973827 var4 = null;
         float var5 = var1.partialTicks;

         for (C_40996800 var7 : var2.f_26407825.f_51003174) {
            if (var7 != var2.f_28396371 && var7.m_69151229() && !var7.f_42219270 && var7.f_74213954 <= 0 && !Bots.isBot(var2, var7)) {
               if (var4 == null) {
                  var4 = new C_60973827();
                  var4.m_17202372(var3.f_38088493, var3.f_85335818, var3.f_51446732);
               }

               if (var4.m_81792172(var7.m_41837471().m_76425512(0.5, 1.5, 0.5))) {
                  double var8 = var7.f_09368719 + (var7.f_78826675 - var7.f_09368719) * var5 - var3.f_38088493;
                  double var10 = var7.f_93723721 + (var7.f_31030949 - var7.f_93723721) * var5 - var3.f_85335818;
                  double var12 = var7.f_84066837 + (var7.f_97691941 - var7.f_84066837) * var5 - var3.f_51446732;
                  float var14 = var7.f_80245663 + (var7.m_40164672() ? 0.85F : 1.05F);
                  C_37925375.m_55305366();

                  try {
                     C_37925375.m_36201038((float)var8, (float)var10 + var14, (float)var12);
                     C_37925375.m_51248307(-var3.f_72637476, 0.0F, 1.0F, 0.0F);
                     C_37925375.m_51248307(var3.f_56957493, 1.0F, 0.0F, 0.0F);
                     C_37925375.m_77345436(-0.025F, -0.025F, 0.025F);
                     C_37925375.m_04437956();
                     C_37925375.m_21251773();
                     C_37925375.m_94091499(false);
                     C_37925375.m_33736929();
                     C_37925375.m_94088189();
                     C_37925375.m_55656894(770, 771, 1, 0);
                     C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
                     String var15 = S.d("g1JJdKvtn4LzWfPdvT8goGgW", -2128031747);
                     int var16 = var2.f_21497584.m_09235706(var15) / 2;
                     C_29058632.m_57734177(-var16 - 4, -6, var16 + 4, 6, -1877999592);
                     C_29058632.m_57734177(-var16 - 4, 5, var16 + 4, 6, -4883457);
                     C_37925375.m_94088189();
                     C_37925375.m_33736929();
                     var2.f_21497584.m_72964882(var15, -var16, -4, -3100417);
                  } finally {
                     C_37925375.m_62426402();
                     C_37925375.m_94091499(true);
                     C_37925375.m_72824863();
                     C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
                     C_37925375.m_23590488();
                  }
               }
            }
         }
      }
   }
}
