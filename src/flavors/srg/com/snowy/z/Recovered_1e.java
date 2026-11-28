package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderWorldLastEvent;
import com.snowy.core.event.RenderWorldOverlayEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.gui.HudStyle;
import com.snowy.module.Mod;
import com.snowy.util.WorldDraw;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;

public final class Recovered_1e extends Mod {
   private final Property outline;
   private final Property fill;
   private final Property fillOpacity;
   private final Property counter;
   private final Property autoScale;
   private final Property label;
   private final Property glow;
   private final Property resourcesOnly;
   private final Property goldenApples;
   private final Property fireballs;
   private final Property pearls;
   private final Property range;
   private final List<Recovered_1e.Heap> pool = new ArrayList<>();
   private int heapCount;
   private final List<Recovered_1e.Heap> shown = new ArrayList<>();
   private final double[] atTmp = new double[3];
   private static final int GOLD = -171;
   private static final Comparator<Recovered_1e.Heap> DRAW_ORDER = new Comparator<Recovered_1e.Heap>() {
      public int compare(Recovered_1e.Heap var1, Recovered_1e.Heap var2) {
         int var3 = Recovered_1e.worth(var1.stack.func_77973_b()) - Recovered_1e.worth(var2.stack.func_77973_b());
         return var3 != 0 ? var3 : Double.compare(var2.distSq(), var1.distSq());
      }
   };

   public Recovered_1e(Configuration var1) {
      super(
         var1,
         S.d("DWI/nPTtNwMuVqWb4dZSIQ==", -2134314338),
         S.d("a3UzHfFnCsuI0MxD", -292754046),
         S.d("8kZNeFngGM/d9msO37EHd8HUr86fgHwwuL4a3LmG3It08MMFhxHYJ1ZdKOs60dpK8wBWUcLcOGqghYcMSWsE+3J6DDf4fvZD8UNQJDGU", 1495158109)
      );
      var1.getCategory(this.cat).remove(S.d("C7Ydr4Ca", 377182223));
      this.outline = this.bool(S.d("Xr9ryQMw", 994161160), S.d("KZ9fwYuT6HCjNByx7tc=", 1175528694), true, S.d("6sMCmrF9gW2Alvz4KWoxv/L/U3nnRtbo", -715171345));
      this.fill = this.bool(S.d("O2GYFejl", 1997964370), S.d("sfPAIfP3750=", -604514646), true, S.d("OvFnGF6hn2vFNGctJTAGbASV", -1346273157));
      this.fillOpacity = this.num(
         S.d("nyEuNeFN", 1139815036),
         S.d("knK8Ry/e0AGhHZAfMM8yAX4UGBMMdqYj", 351822814),
         25,
         0,
         100,
         S.d("3u8=", -1211152613),
         S.d("+kiVgD0xbXWf9zhHfmUBRlQ9UDlc7a9e9z8=", 364132552)
      );
      this.shownWhen(this.fillOpacity, this.whenOn(this.fill));
      this.counter = this.bool(
         S.d("5R6AThrR", 201709803),
         S.d("2HKlchFFpEuJjeQpLDU=", -546252271),
         true,
         S.d("E4bXqC5F+Aow7NrZJgoq2R/WenRgsurJxSb+6rXgXkT8RXaLTWuaj56QpIPvwVch6DJVaNtaH5fx+FIkt23ygw==", 514741548)
      );
      this.autoScale = this.bool(
         S.d("QF4MnBjH", 1303820039),
         S.d("0gw80eJh0rDaEfyvddU8zAynxjI=", 1662745526),
         true,
         S.d("qiOQl5KLSy/ERf9kzse0dtObTds/NXQ/jXR9SSbQdJL3egwT1vM=", -804312563)
      );
      this.glow = this.bool(
         S.d("U0lt4Zjk", 1155092777), S.d("8dGe329JVxw=", 1984585928), true, S.d("ng8ipAl2XMHlIbArae0pEy3KRsLYZ1tjgSbCentmT2hP7KO1ePU=", -1597864756)
      );
      var1.getCategory(this.cat).remove(S.d("NVqzQqzdXhpc+w==", -104258097));
      this.label = this.bool(
         S.d("tN5rztjl5abSSg==", -1453486753),
         S.d("kRBXRHZMCJI/9A==", 1829613369),
         true,
         S.d("20+n5B92e6TIHnYzirPgHWecyLIaecMQA+86HKKZtIRDr4YXToc7rLRamSjvaujw6qpnu7G5MM7k5g==", -1876282697)
      );
      this.resourcesOnly = this.bool(
         S.d("xCJaQifW3qbgDg==", 2021505664),
         S.d("tvInHdZt9yuyrEPMGEZIVI8GS+/sdy8ZKtC+uw==", -1876257314),
         false,
         S.d(
            "JiowHgfTvtUGMEPPrU6g6SMoorg9rcbQsH61jHBu9oS6u2Yv8ZqEOc8VgCiEnVJq4teI8IHSJbjcID6yHNi20CNXbe7vryK6UtwCZuMQR+g5dpobZBAd2CrO0w5zidmtr/K+00r9xF58RDykSuUPqtNIWWeo96VxUxoj2w==",
            -733805164
         )
      );
      this.goldenApples = this.bool(
         S.d("O91O8qXvP71hnw==", 975511553),
         S.d("VhVL5CNf6DIlYo2BTV8Cuzlio/cVrtBtloM=", -182227445),
         false,
         S.d("BaZyqMoSoQTUW/Y4ziPhBhS57ko6i2LJRtK23EEpl219iYxrzOouiXKEX3VqgjIf4uupxA==", 723558528)
      );
      this.fireballs = this.bool(
         S.d("H8ydBSSicmKLYQ==", 1112144600),
         S.d("9OuGZLQA7cWeKxjctWSMIQJ5", 502619348),
         false,
         S.d("kCLfP9uSE1+/466KubUkccGWrJizs+wu8Wm/Nk3Y6bIUmlZsyUNTrGWX", 250126831)
      );
      this.pearls = this.bool(
         S.d("hSNwFER6N/KIGw==", -867731159),
         S.d("1Zqe7Z+msjdbxRy3", -1040774469),
         false,
         S.d("0ongXG9gQA0YekpZGc08akRxRDA2+8miQx4tNv9YTY72VsZSiQHWUI/h93yelfjQHlMo0ERY", 1485700832)
      );
      this.range = this.num(
         S.d("/S+B4u11xCIzMA==", 1469362005),
         S.d("RkbuMoEVt/A91w==", -724472241),
         48,
         8,
         128,
         S.d("vxrWx2TThBR6XvBGLnE=", -1191124514),
         S.d("ivFxD7TeNsNjSc6tIqSikorgAQEZe1T+I3frsMACJqSKX5bAo1crgPgVcvI=", 1266895744)
      );
   }

   private int colour(Item var1) {
      if (var1 == Items.field_151153_ao && this.goldenApples.getBoolean()) {
         return -171;
      } else if (var1 == Items.field_151059_bz && this.fireballs.getBoolean()) {
         return -43691;
      } else {
         return var1 == Items.field_151079_bi && this.pearls.getBoolean() ? -43521 : resourceColour(var1);
      }
   }

   private static int resourceColour(Item var0) {
      if (var0 == Items.field_151045_i) {
         return -11141121;
      } else if (var0 == Items.field_151166_bC) {
         return -11141291;
      } else if (var0 == Items.field_151043_k) {
         return -171;
      } else {
         return var0 == Items.field_151042_j ? -1 : 0;
      }
   }

   private static int worth(Item var0) {
      if (var0 == Items.field_151166_bC) {
         return 4;
      } else if (var0 == Items.field_151045_i) {
         return 3;
      } else if (var0 == Items.field_151043_k) {
         return 2;
      } else {
         return var0 == Items.field_151042_j ? 1 : 0;
      }
   }

   private AxisAlignedBB itemBox(Recovered_1e.Heap var1) {
      double var2 = Math.sqrt(var1.distSq());
      double var4 = 0.5 + 0.375 * ((Math.max(6.0, this.autoScale.getBoolean() ? var2 : 6.0) - 6.0) / 28.0);
      return new AxisAlignedBB(var1.atX - var4 / 2.0, var1.atY, var1.atZ - var4 / 2.0, var1.atX + var4 / 2.0, var1.atY + var4, var1.atZ + var4 / 2.0);
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      this.shown.clear();
      this.heapCount = 0;
      Minecraft var2 = Minecraft.func_71410_x();
      if (this.on() && var2.field_71441_e != null && var2.field_71439_g != null) {
         double var3 = this.range.getInt(48);
         float var5 = var1.partialTicks;

         for (Entity var7 : var2.field_71441_e.field_72996_f) {
            if (var7 instanceof EntityItem && !var7.field_70128_L && var7.field_70173_aa >= 3 && !(var2.field_71439_g.func_70032_d(var7) > var3)) {
               ItemStack var8 = ((EntityItem)var7).func_92059_d();
               if (var8 != null && var8.field_77994_a > 0 && (!this.resourcesOnly.getBoolean() || this.colour(var8.func_77973_b()) != 0)) {
                  int var9 = MathHelper.func_76128_c(var7.field_70165_t);
                  int var10 = MathHelper.func_76128_c(var7.field_70163_u);
                  int var11 = MathHelper.func_76128_c(var7.field_70161_v);
                  Recovered_1e.Heap var12 = null;

                  for (int var13 = 0; var13 < this.heapCount; var13++) {
                     Recovered_1e.Heap var14 = this.pool.get(var13);
                     if (var14.holds(var8, var9, var10, var11)) {
                        var12 = var14;
                        break;
                     }
                  }

                  if (var12 == null) {
                     if (this.heapCount == this.pool.size()) {
                        this.pool.add(new Recovered_1e.Heap());
                     }

                     var12 = this.pool.get(this.heapCount++);
                     var12.reset(var8, var9, var10, var11);
                     WorldDraw.atInto(var7, var5, this.atTmp);
                     var12.atX = this.atTmp[0];
                     var12.atY = this.atTmp[1];
                     var12.atZ = this.atTmp[2];
                  }

                  var12.count = var12.count + var8.field_77994_a;
               }
            }
         }

         if (this.heapCount != 0) {
            Collections.sort(this.pool.subList(0, this.heapCount), DRAW_ORDER);
            int var18 = WorldDraw.themeTop();
            int var19 = WorldDraw.themeBottom();
            boolean var20 = this.glow.getBoolean();
            int var21 = Math.round(this.fillOpacity.getInt(25) * 2.55F);
            WorldDraw.capture(var1);
            WorldDraw.begin(true);

            try {
               for (int var22 = 0; var22 < this.heapCount; var22++) {
                  Recovered_1e.Heap var24 = this.pool.get(var22);
                  int var26 = this.colour(var24.stack.func_77973_b());
                  var24.colour = var26;
                  int var28 = var26 != 0 ? WorldDraw.lighten(var26, 0.3F) : var18;
                  int var29 = var26 != 0 ? var26 : var19;
                  var24.box = this.itemBox(var24);
                  if (this.fill.getBoolean() && var21 > 0) {
                     WorldDraw.fill(var24.box, WorldDraw.withAlpha(var28, var21), WorldDraw.withAlpha(var29, var21));
                  }

                  if (this.outline.getBoolean()) {
                     WorldDraw.box(var24.box, var28, var29, 0.95F, var20);
                  }
               }
            } finally {
               WorldDraw.end();
            }

            for (int var23 = 0; var23 < this.heapCount; var23++) {
               Recovered_1e.Heap var25 = this.pool.get(var23);
               AxisAlignedBB var27 = var25.box;
               var25.hasRect = this.counter.getBoolean() && WorldDraw.projectBoxInto(var27, var25.rect);
               var25.genSecs = generatorCountdown(Minecraft.func_71410_x(), var25);
               var25.hasTop = (this.label.getBoolean() || var25.genSecs >= 0)
                  && WorldDraw.projectInto(
                     (var27.field_72340_a + var27.field_72336_d) / 2.0,
                     var27.field_72337_e + 0.12,
                     (var27.field_72339_c + var27.field_72334_f) / 2.0,
                     var25.top
                  );
               if (var25.hasRect || var25.hasTop) {
                  this.shown.add(var25);
               }
            }
         }
      }
   }

   @SubscribeEvent
   public void onOverlay(RenderWorldOverlayEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (this.on() && !this.shown.isEmpty()) {
         FontRenderer var3 = var2.field_71466_p;

         for (Recovered_1e.Heap var5 : this.shown) {
            if (var5.hasRect) {
               float[] var6 = var5.rect;
               String var7 = String.valueOf(var5.count);
               int var8 = var5.colour;
               float var9 = Math.max(0.6F, (var6[3] - var6[1]) * 0.7F / var3.field_78288_b);
               GlStateManager.func_179094_E();
               GlStateManager.func_179109_b((var6[0] + var6[2]) / 2.0F, (var6[1] + var6[3]) / 2.0F, 0.0F);
               GlStateManager.func_179152_a(var9, var9, 1.0F);
               drawCountAtOrigin(var3, var7, var8);
               GlStateManager.func_179121_F();
            }
         }

         FontRenderer var16 = HudStyle.font();
         boolean var17 = this.glow.getBoolean();

         for (Recovered_1e.Heap var19 : this.shown) {
            if (var19.hasTop) {
               int var20 = var19.genSecs;
               String var21;
               if (this.label.getBoolean()) {
                  var21 = (var20 >= 0 ? S.d("59Q=", 1054224485) + var20 + S.d("gabXKwNJ", -1396571716) : "")
                     + var19.stack.func_82833_r()
                     + (!this.counter.getBoolean() && var19.count > 1 ? S.d("M8kjnw==", 158972226) + var19.count : "");
               } else {
                  if (var20 < 0) {
                     continue;
                  }

                  var21 = S.d("O9Q=", -858726369) + var20 + S.d("HC/jHw==", 1713113812);
               }

               double var10 = Math.sqrt(var19.distSq());
               float var12 = (float)Math.max(0.6, Math.min(1.0, 8.0 / Math.max(var10, 0.001)));
               int var13 = var19.colour;
               int var14 = 19 + var16.func_78256_a(var21) + 5;
               byte var15 = 14;
               GlStateManager.func_179094_E();
               GlStateManager.func_179109_b(var19.top[0], var19.top[1], 0.0F);
               GlStateManager.func_179152_a(var12, var12, 1.0F);
               this.drawLabelAtOrigin(var2, var16, var19.stack, var21, var14, var15, var13, var17);
               GlStateManager.func_179121_F();
            }
         }

         GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   private static void drawCountAtOrigin(FontRenderer var0, String var1, int var2) {
      outlined(var0, var1, -var0.func_78256_a(var1) / 2.0F, -var0.field_78288_b / 2.0F + 0.5F, var2 != 0 ? var2 : -1);
   }

   private void drawLabelAtOrigin(Minecraft var1, FontRenderer var2, ItemStack var3, String var4, int var5, int var6, int var7, boolean var8) {
      float var9 = -var5 / 2.0F;
      float var10 = -var6;
      HudStyle.card(var9, var10, var5, var6, 4.0F, 0.85F, var8);
      GlStateManager.func_179094_E();
      GlStateManager.func_179109_b(var9 + 3.0F, var10 + 1.0F, 0.0F);
      GlStateManager.func_179152_a(0.75F, 0.75F, 1.0F);
      HudStyle.beforeItems();
      RenderHelper.func_74520_c();
      var1.func_175599_af().func_180450_b(var3, 0, 0);
      RenderHelper.func_74518_a();
      HudStyle.afterItems();
      GlStateManager.func_179121_F();
      GlStateManager.func_179147_l();
      var2.func_175063_a(var4, var9 + 4.0F + 12.0F + 3.0F, var10 + 3.5F, var7 != 0 ? var7 : HudStyle.text());
   }

   private static int generatorCountdown(Minecraft var0, Recovered_1e.Heap var1) {
      Item var2 = var1.stack.func_77973_b();
      Block var3;
      if (var2 == Items.field_151045_i) {
         var3 = Blocks.field_150484_ah;
      } else {
         if (var2 != Items.field_151166_bC) {
            return -1;
         }

         var3 = Blocks.field_150475_bE;
      }

      return blockAt(var0, var1.bx, var1.by - 1, var1.bz) != var3 && blockAt(var0, var1.bx, var1.by, var1.bz) != var3 ? -1 : Recovered_45.countdownFor(var2);
   }

   private static Block blockAt(Minecraft var0, int var1, int var2, int var3) {
      return var0.field_71441_e.func_180495_p(new BlockPos(var1, var2, var3)).func_177230_c();
   }

   private static void outlined(FontRenderer var0, String var1, float var2, float var3, int var4) {
      for (int var5 = -1; var5 <= 1; var5++) {
         for (int var6 = -1; var6 <= 1; var6++) {
            if (var5 != 0 || var6 != 0) {
               var0.func_175065_a(var1, var2 + var5 * 0.6F, var3 + var6 * 0.6F, -16777216, false);
            }
         }
      }

      var0.func_175065_a(var1, var2, var3, var4 | 0xFF000000, false);
   }

   private static final class Heap {
      ItemStack stack;
      int bx;
      int by;
      int bz;
      int count;
      int colour;
      double atX;
      double atY;
      double atZ;
      AxisAlignedBB box;
      final float[] rect = new float[4];
      final float[] top = new float[2];
      boolean hasRect;
      boolean hasTop;
      int genSecs = -1;

      private Heap() {
      }

      void reset(ItemStack var1, int var2, int var3, int var4) {
         this.stack = var1;
         this.bx = var2;
         this.by = var3;
         this.bz = var4;
         this.count = 0;
         this.box = null;
         this.hasRect = false;
         this.hasTop = false;
      }

      boolean holds(ItemStack var1, int var2, int var3, int var4) {
         return var2 == this.bx && var3 == this.by && var4 == this.bz && var1.func_77969_a(this.stack);
      }

      double distSq() {
         return this.atX * this.atX + this.atY * this.atY + this.atZ * this.atZ;
      }
   }
}
