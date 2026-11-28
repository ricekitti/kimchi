package com.snowy.util;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderWorldLastEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.z.Recovered_1e;
import com.snowy.z.Recovered_2p;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_29058632;
import net.minecraft.unmapped.C_32232284;
import net.minecraft.unmapped.C_37925375;
import net.minecraft.unmapped.C_40996800;
import net.minecraft.unmapped.C_97448347;
import net.minecraft.unmapped.C_98888256;

public final class AboveNametag {
   public static final String CAT = S.d("iiqVjbF2bOdLv1yyNQvWsXwjtPauWg==", 1053693585);
   private static final double RANGE_SQ = 4096.0;
   private static AboveNametag instance;
   private final Property height;
   private final Property scale;

   public AboveNametag(Configuration var1) {
      instance = this;
      this.height = var1.get(
         S.d("vNBaL0S/5XCwEGUuKHqFsBmYAUEykA==", -489076646),
         S.d("FzFhnpjIFAKmEWob9aGEWaYF/4O/bTkb", -1878396884),
         80,
         S.d("ot5kXvzkdvip70DslqR2fR4SJHl3vAsMY0aHpS7cMpj8+7jGexyiVp1TaMN+sgX8NUhJD6S7iOyMCqb18qqjMtHtpEIEQNH4f39XuhVsUuNi4QaE/z6/8t/g", -1609825552),
         0,
         200
      );
      this.scale = var1.get(
         S.d("SKJ/plv0x+YUCteYN/9VEpzzySgWuA==", -396515549),
         S.d("BTmhX1Icu4TrnbQJ9HWTSy+eRvpsMg==", 508142364),
         100,
         S.d("0ieUfbh59kDta6sffMkQHkQp5fRCVNP3hWLhuDt3HnMpOSWQChewwrIgpWFBZ6KZVdq6lLiMnX7XQQ==", 1120458459),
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

   private static List<AboveNametag.Part> collect(C_40996800 var0, boolean var1) {
      ArrayList var2 = new ArrayList();
      if (var1 ? Recovered_1e.showAbove() : Recovered_1e.showInline()) {
         Recovered_1e.aboveNametag(var0, var2);
      }

      if (var1 ? Recovered_2p.showAbove() : Recovered_2p.showInline()) {
         Recovered_2p.aboveNametag(var0, var2);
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
         if (var5.icon == C_97448347.f_58688586) {
            var2.append(S.d("23+vX7q/noo=", 179014393)).append(var5.text);
         } else if (var5.icon == C_97448347.f_74174800) {
            var2.append(S.d("UQtlkUw8", 936054328)).append(var5.text);
         } else if (var5.icon == C_97448347.f_23360342) {
            var2.append(S.d("MHS9/Gvj", -1379802495)).append(var5.text);
         } else {
            var2.append(var5.text);
         }
      }

      return var2.toString();
   }

   public static String inlineText(C_40996800 var0) {
      Minecraft var1 = Minecraft.m_20213497();
      if (var0 != null && var0 != var1.f_28396371) {
         List var2 = collect(var0, false);
         return var2.isEmpty() ? null : render(var2, true);
      } else {
         return null;
      }
   }

   public static String aboveText(C_40996800 var0) {
      Minecraft var1 = Minecraft.m_20213497();
      if (var0 != null && var0 != var1.f_28396371) {
         List var2 = collect(var0, true);
         return var2.isEmpty() ? null : render(var2, false);
      } else {
         return null;
      }
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (var2.f_26407825 != null && var2.f_28396371 != null) {
         if (Recovered_1e.showAbove() || Recovered_2p.showAbove()) {
            C_32232284 var3 = var2.m_64046137();
            float var4 = var1.partialTicks;

            for (C_40996800 var6 : var2.f_26407825.f_51003174) {
               if (var6 != var2.f_28396371 && !var6.f_42219270 && !var6.m_69151229() && !(var6.m_10588239(var2.f_28396371) > 4096.0)) {
                  String var7 = aboveText(var6);
                  if (var7 != null && !var7.isEmpty()) {
                     double var8 = var6.f_09368719 + (var6.f_78826675 - var6.f_09368719) * var4 - var3.f_38088493;
                     double var10 = var6.f_93723721 + (var6.f_31030949 - var6.f_93723721) * var4 - var3.f_85335818;
                     double var12 = var6.f_84066837 + (var6.f_97691941 - var6.f_84066837) * var4 - var3.f_51446732;
                     float var14 = var6.f_80245663 + (var6.m_40164672() ? extraHeight() - 0.4F : extraHeight());
                     C_37925375.m_55305366();

                     try {
                        C_37925375.m_36201038((float)var8, (float)var10 + var14, (float)var12);
                        C_37925375.m_51248307(-var3.f_72637476, 0.0F, 1.0F, 0.0F);
                        C_37925375.m_51248307(var3.f_56957493, 1.0F, 0.0F, 0.0F);
                        C_37925375.m_77345436(-worldScale(), -worldScale(), worldScale());
                        C_37925375.m_04437956();
                        C_37925375.m_21251773();
                        C_37925375.m_94091499(false);
                        C_37925375.m_94088189();
                        C_37925375.m_55656894(770, 771, 1, 0);
                        C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
                        int var15 = var2.f_21497584.m_09235706(var7) / 2;
                        C_29058632.m_57734177(-var15 - 2, -2, var15 + 2, 9, -1879048192);
                        C_37925375.m_94088189();
                        C_37925375.m_33736929();
                        var2.f_21497584.m_72964882(var7, -var15, 0, -1);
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

   public static final class Part {
      final C_98888256 icon;
      final String text;

      public Part(C_98888256 var1, String var2) {
         this.icon = var1;
         this.text = var2;
      }
   }
}
