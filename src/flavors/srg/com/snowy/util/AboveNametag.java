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
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;

public final class AboveNametag {
   public static final String CAT = S.d("TGSeXFzVGLyjrNqjaKFt4OTcOZmcRA==", -256682042);
   private static final double RANGE_SQ = 4096.0;
   private static AboveNametag instance;
   private final Property height;
   private final Property scale;

   public AboveNametag(Configuration var1) {
      instance = this;
      this.height = var1.get(
         S.d("AKPM4ZDOGcRNQMyfu18D/YPZzHojHQ==", -434051576),
         S.d("fxZUt3imqTf6KcycPkUEF00mpX+IzGpA", -810753308),
         80,
         S.d("IhyVMBVxX4W806VnHQcjaKyqeuYpVn7t9V3LQlZGhGwtNhcLsi8171y3YAuaLkDkNXmjxleHjoQarOm2CF15LLL6yJPDkst2JRje7vI/5wQZVuVRC35D6jzt", -946446223),
         0,
         200
      );
      this.scale = var1.get(
         S.d("YlAe1TU1o5xVoLoxiVNRGWqNMSdmqA==", 398132139),
         S.d("HbOD2k4bhN3VoKi+TZ0P96uo8Es3Kg==", -862059388),
         100,
         S.d("xu9l2m/gSarZCAp9+7iTBqa8ETL3BhEDxm5HfBEtwHEDuIZfNgraxSEu4/dHjOO+GPp4IhLBG6TMYw==", 288588920),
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
         if (var5.icon == Items.field_151030_Z) {
            var2.append(S.d("wK7MdDGHbxM=", -133425996)).append(var5.text);
         } else if (var5.icon == Items.field_151045_i) {
            var2.append(S.d("zB1tZsi9", -850842386)).append(var5.text);
         } else if (var5.icon == Items.field_151166_bC) {
            var2.append(S.d("W+41f8W6", -1237432882)).append(var5.text);
         } else {
            var2.append(var5.text);
         }
      }

      return var2.toString();
   }

   public static String inlineText(EntityPlayer var0) {
      Minecraft var1 = Minecraft.func_71410_x();
      if (var0 != null && var0 != var1.field_71439_g) {
         List var2 = collect(var0, false);
         return var2.isEmpty() ? null : render(var2, true);
      } else {
         return null;
      }
   }

   public static String aboveText(EntityPlayer var0) {
      Minecraft var1 = Minecraft.func_71410_x();
      if (var0 != null && var0 != var1.field_71439_g) {
         List var2 = collect(var0, true);
         return var2.isEmpty() ? null : render(var2, false);
      } else {
         return null;
      }
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var2.field_71441_e != null && var2.field_71439_g != null) {
         if (Recovered_1d.showAbove() || Recovered_2p.showAbove()) {
            RenderManager var3 = var2.func_175598_ae();
            float var4 = var1.partialTicks;

            for (EntityPlayer var6 : var2.field_71441_e.field_73010_i) {
               if (var6 != var2.field_71439_g && !var6.field_70128_L && !var6.func_82150_aj() && !(var6.func_70068_e(var2.field_71439_g) > 4096.0)) {
                  String var7 = aboveText(var6);
                  if (var7 != null && !var7.isEmpty()) {
                     double var8 = var6.field_70142_S + (var6.field_70165_t - var6.field_70142_S) * var4 - var3.field_78730_l;
                     double var10 = var6.field_70137_T + (var6.field_70163_u - var6.field_70137_T) * var4 - var3.field_78731_m;
                     double var12 = var6.field_70136_U + (var6.field_70161_v - var6.field_70136_U) * var4 - var3.field_78728_n;
                     float var14 = var6.field_70131_O + (var6.func_70093_af() ? extraHeight() - 0.4F : extraHeight());
                     GlStateManager.func_179094_E();

                     try {
                        GlStateManager.func_179109_b((float)var8, (float)var10 + var14, (float)var12);
                        GlStateManager.func_179114_b(-var3.field_78735_i, 0.0F, 1.0F, 0.0F);
                        GlStateManager.func_179114_b(var3.field_78732_j, 1.0F, 0.0F, 0.0F);
                        GlStateManager.func_179152_a(-worldScale(), -worldScale(), worldScale());
                        GlStateManager.func_179140_f();
                        GlStateManager.func_179097_i();
                        GlStateManager.func_179132_a(false);
                        GlStateManager.func_179147_l();
                        GlStateManager.func_179120_a(770, 771, 1, 0);
                        GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
                        int var15 = var2.field_71466_p.func_78256_a(var7) / 2;
                        Gui.func_73734_a(-var15 - 2, -2, var15 + 2, 9, -1879048192);
                        GlStateManager.func_179147_l();
                        GlStateManager.func_179098_w();
                        var2.field_71466_p.func_78276_b(var7, -var15, 0, -1);
                     } finally {
                        GlStateManager.func_179126_j();
                        GlStateManager.func_179132_a(true);
                        GlStateManager.func_179084_k();
                        GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
                        GlStateManager.func_179121_F();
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
