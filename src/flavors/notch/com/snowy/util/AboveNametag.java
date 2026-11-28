package com.snowy.util;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderWorldLastEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.z.Recovered_1d;
import com.snowy.z.Recovered_2p;
import java.util.ArrayList;
import java.util.List;

public final class AboveNametag {
   public static final String CAT = S.d("ST97DbVENjfkZO5hWBRSLmhgG7Kisg==", 869185859);
   private static final double RANGE_SQ = 4096.0;
   private static AboveNametag instance;
   private final Property height;
   private final Property scale;

   public AboveNametag(Configuration var1) {
      instance = this;
      this.height = var1.get(
         S.d("DQEMPBPTQEsShX08OqkHjzcE7FsJpQ==", -1590025177),
         S.d("bR2Y1VvnMrPaRIVEeQYA5a6nl+jxaV5F", 642182327),
         80,
         S.d("GkLMyCWRjPAUwIB3HCkYlo0EO7QfafCdj84w1GIY9+o1hG24eo8UvpQAQ+JDIYwLiM1Tfdzn9udU62PKp2hSwwOp4aNI+8i1IneyuilsNISif/HBpYh0ejNr", 1757370978),
         0,
         200
      );
      this.scale = var1.get(
         S.d("ipUvCyxhHI6LrgcPbrE9FXSh1z7cXw==", 1338021649),
         S.d("BmTx7sEPEXATnMXuQl8UAv9UMzE/0Q==", -1007282493),
         100,
         S.d("wAezjZRVn9quloAIVfWL02o6Z9JrjtdQ+pAnk9GWDf0T94Lvm2iLZCiN2GmcCncQBoQqzdNZxseyEw==", -1236406287),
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

   private static List<AboveNametag.Part> collect(wn var0, boolean var1) {
      ArrayList var2 = new ArrayList();
      if (var1 ? Recovered_1d.showAbove() : Recovered_1d.showInline()) {
         Recovered_1d.aboveNametag(var0, var2);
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
         if (var5.icon == zy.Z) {
            var2.append(S.d("u6byNQIh900=", 1973315028)).append(var5.text);
         } else if (var5.icon == zy.i) {
            var2.append(S.d("LEJ87WDX", 606107843)).append(var5.text);
         } else if (var5.icon == zy.bO) {
            var2.append(S.d("Nqvtxm7w", -394279055)).append(var5.text);
         } else {
            var2.append(var5.text);
         }
      }

      return var2.toString();
   }

   public static String inlineText(wn var0) {
      ave var1 = ave.A();
      if (var0 != null && var0 != var1.h) {
         List var2 = collect(var0, false);
         return var2.isEmpty() ? null : render(var2, true);
      } else {
         return null;
      }
   }

   public static String aboveText(wn var0) {
      ave var1 = ave.A();
      if (var0 != null && var0 != var1.h) {
         List var2 = collect(var0, true);
         return var2.isEmpty() ? null : render(var2, false);
      } else {
         return null;
      }
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      ave var2 = ave.A();
      if (var2.f != null && var2.h != null) {
         if (Recovered_1d.showAbove() || Recovered_2p.showAbove()) {
            biu var3 = var2.af();
            float var4 = var1.partialTicks;

            for (wn var6 : var2.f.j) {
               if (var6 != var2.h && !var6.I && !var6.ax() && !(var6.h(var2.h) > 4096.0)) {
                  String var7 = aboveText(var6);
                  if (var7 != null && !var7.isEmpty()) {
                     double var8 = var6.P + (var6.s - var6.P) * var4 - var3.h;
                     double var10 = var6.Q + (var6.t - var6.Q) * var4 - var3.i;
                     double var12 = var6.R + (var6.u - var6.R) * var4 - var3.j;
                     float var14 = var6.K + (var6.av() ? extraHeight() - 0.4F : extraHeight());
                     bfl.E();

                     try {
                        bfl.b((float)var8, (float)var10 + var14, (float)var12);
                        bfl.b(-var3.e, 0.0F, 1.0F, 0.0F);
                        bfl.b(var3.f, 1.0F, 0.0F, 0.0F);
                        bfl.a(-worldScale(), -worldScale(), worldScale());
                        bfl.f();
                        bfl.i();
                        bfl.a(false);
                        bfl.l();
                        bfl.a(770, 771, 1, 0);
                        bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
                        int var15 = var2.k.a(var7) / 2;
                        avp.a(-var15 - 2, -2, var15 + 2, 9, -1879048192);
                        bfl.l();
                        bfl.w();
                        var2.k.a(var7, -var15, 0, -1);
                     } finally {
                        bfl.j();
                        bfl.a(true);
                        bfl.k();
                        bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
                        bfl.F();
                     }
                  }
               }
            }
         }
      }
   }

   public static final class Part {
      final zw icon;
      final String text;

      public Part(zw var1, String var2) {
         this.icon = var1;
         this.text = var2;
      }
   }
}
