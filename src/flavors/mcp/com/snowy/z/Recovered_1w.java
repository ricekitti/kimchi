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

public final class Recovered_1w extends Mod {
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
   private final List<Recovered_1w.Heap> pool = new ArrayList<>();
   private int heapCount;
   private final List<Recovered_1w.Heap> shown = new ArrayList<>();
   private final double[] atTmp = new double[3];
   private static final int GOLD = -171;
   private static final Comparator<Recovered_1w.Heap> DRAW_ORDER = new Comparator<Recovered_1w.Heap>() {
      public int compare(Recovered_1w.Heap var1, Recovered_1w.Heap var2) {
         int var3 = Recovered_1w.worth(var1.stack.getItem()) - Recovered_1w.worth(var2.stack.getItem());
         return var3 != 0 ? var3 : Double.compare(var2.distSq(), var1.distSq());
      }
   };

   public Recovered_1w(Configuration var1) {
      super(
         var1,
         S.d("01GKWUe0XzN03Gtda1SoHA==", -1668229056),
         S.d("jzODzNMoxzYlNYs9", 2104624417),
         S.d("Gz05QAKGzScionjU/RdQgeFiBHGQ2d25PFijrwPbqEom3cofevQU5ImEmcL+ZJQu2XIW+s64zjB39KSlbfheP7tNUz7zTL/45So9bFkY", -1384610105)
      );
      var1.getCategory(this.cat).remove(S.d("fWfTnlXU", 1990016712));
      this.outline = this.bool(S.d("doI8L86q", -2100846771), S.d("cPbJHunmr/dvZ3Ml8YM=", 2144875301), true, S.d("g/6+smFQTx+7F03nRRTHtmnBW7TmsjGl", 427799999));
      this.fill = this.bool(S.d("oK/45wH0", -861423710), S.d("FrNbCeU9PJA=", -1447641625), true, S.d("DbmmE1e0e8W++fssaIh8iM6M", -1200904335));
      this.fillOpacity = this.num(
         S.d("PyJYIZjD", 547221633),
         S.d("4i4VdpTefk5xzzbABg5THTdFHOa4L6PE", -180973846),
         25,
         0,
         100,
         S.d("EV4=", 837086376),
         S.d("awaNU8vRPJHkl5KSehyaSjmRapQNoofjj2o=", -329213957)
      );
      this.shownWhen(this.fillOpacity, this.whenOn(this.fill));
      this.counter = this.bool(
         S.d("Unutz+cu", 128740651),
         S.d("MkxhPEnP+p/JCRNvGtA=", 22215225),
         true,
         S.d("BteJbqoAkWVgJtl6vQgsyyDF5xPPVYFbprMRPCVuRN3G7faWOAIKbN0nQTGiW+2pQjVExnm5sZuOyB0/HGuR2w==", -2054941249)
      );
      this.autoScale = this.bool(
         S.d("IXVQR0Fn", -1853519786),
         S.d("d7QY2ygjhcLbqOVMfdLfZayegKo=", -817659348),
         true,
         S.d("6vraEYy0Zn7v0KIBMvvtckc0KzwarFAzjJiGfW4viIbDA4AgWoE=", -1928315395)
      );
      this.glow = this.bool(
         S.d("nhplNHUQ", -1446678032), S.d("1Fj4ETKpq7Q=", 953498731), true, S.d("cap5iivK+o+SwXGInrOpqP8/TCVVhViVXnkF2bwTIZdGS1toIUA=", -1982024477)
      );
      var1.getCategory(this.cat).remove(S.d("sHWgpFeWB3lVOQ==", -1134345915));
      this.label = this.bool(
         S.d("NzdYXXUaN3mNEw==", -1260129825),
         S.d("yh5oXy1YUGZwOg==", 774414953),
         true,
         S.d("gTc36KxlxY7jx3yRBi8idV3dfCI/KcWANSqFPnhuPomDwE2StiPMSQ5H/675qf/4+FXPyykJekp2eA==", 2008321670)
      );
      this.resourcesOnly = this.bool(
         S.d("vsdNyySJnbS+TA==", -104920357),
         S.d("YnsFQ1xtubFvf4vf6HUI6D7NboedC0aKC0T25w==", 898987918),
         false,
         S.d(
            "DtrPSm20/kONbx+c+D6YvT2ji7utPVsgTRGpsB4Wk3Kyqc12fH9Mq5GY5CO5iLDoMW666ZrNmUt+TlAW+jx0JPi12HpNUrwmjfVnU1/c6poLSzHUtyb7tyZYVN+HMFIn7Gi08lwtNkOH/cDhozJ6kxRUSEK9xVCTZ0NjlQ==",
            -1161238535
         )
      );
      this.goldenApples = this.bool(
         S.d("9QGcSYrZBHmNag==", 1106926405),
         S.d("dFCiVtaFlZ6vVhdMob+AHaMbuMqMAu8FnYA=", 2085845911),
         false,
         S.d("Xa/T6HcBHx196TM7IVag60+Xm+1jtvuk22r0gPCS+Vxj8XA1X7cd4kVj/HdlcMHQxam53g==", 1419224100)
      );
      this.fireballs = this.bool(
         S.d("am+pMgDZ2kEzdw==", -1745801546),
         S.d("TWV4U19V589glgROZKNID2m4", 924465070),
         false,
         S.d("lZlJmAg8tmPG+ypXHeYqMx4ul0gmmCMcb7GgBp5cGOf4OUiCOMRoov7R", -1949509134)
      );
      this.pearls = this.bool(
         S.d("L4RZMnYa0o65pg==", -921354768),
         S.d("OZPRQOsr5Ki4yRNP", -1689087012),
         false,
         S.d("zTv9Vb3lnhbgX3z6ygivO0/u+P1jJQcRoI9fCL/S3V5ppd2itn8h/UBtwM+SGnwmc7Tmvg1N", -1882189741)
      );
      this.range = this.num(
         S.d("fM3UTWs090b+tw==", -565706023),
         S.d("k1c8KKUgoQQvYQ==", 418214572),
         48,
         8,
         128,
         S.d("+Do7nIqYTjeH60tG+jo=", 698646334),
         S.d("Ye1BCF61BY3NeDJn5UKs6QOBxKsnp5Te1O83IXB9HVCBSMDv8ivckGPp9Kg=", 1048082345)
      );
   }

   private int colour(Item var1) {
      if (var1 == Items.golden_apple && this.goldenApples.getBoolean()) {
         return -171;
      } else if (var1 == Items.fire_charge && this.fireballs.getBoolean()) {
         return -43691;
      } else {
         return var1 == Items.ender_pearl && this.pearls.getBoolean() ? -43521 : resourceColour(var1);
      }
   }

   private static int resourceColour(Item var0) {
      if (var0 == Items.diamond) {
         return -11141121;
      } else if (var0 == Items.emerald) {
         return -11141291;
      } else if (var0 == Items.gold_ingot) {
         return -171;
      } else {
         return var0 == Items.iron_ingot ? -1 : 0;
      }
   }

   private static int worth(Item var0) {
      if (var0 == Items.emerald) {
         return 4;
      } else if (var0 == Items.diamond) {
         return 3;
      } else if (var0 == Items.gold_ingot) {
         return 2;
      } else {
         return var0 == Items.iron_ingot ? 1 : 0;
      }
   }

   private AxisAlignedBB itemBox(Recovered_1w.Heap var1) {
      double var2 = Math.sqrt(var1.distSq());
      double var4 = 0.5 + 0.375 * ((Math.max(6.0, this.autoScale.getBoolean() ? var2 : 6.0) - 6.0) / 28.0);
      return new AxisAlignedBB(var1.atX - var4 / 2.0, var1.atY, var1.atZ - var4 / 2.0, var1.atX + var4 / 2.0, var1.atY + var4, var1.atZ + var4 / 2.0);
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      this.shown.clear();
      this.heapCount = 0;
      Minecraft var2 = Minecraft.getMinecraft();
      if (this.on() && var2.theWorld != null && var2.thePlayer != null) {
         double var3 = this.range.getInt(48);
         float var5 = var1.partialTicks;

         for (Entity var7 : var2.theWorld.loadedEntityList) {
            if (var7 instanceof EntityItem && !var7.isDead && var7.ticksExisted >= 3 && !(var2.thePlayer.getDistanceToEntity(var7) > var3)) {
               ItemStack var8 = ((EntityItem)var7).getEntityItem();
               if (var8 != null && var8.stackSize > 0 && (!this.resourcesOnly.getBoolean() || this.colour(var8.getItem()) != 0)) {
                  int var9 = MathHelper.floor_double(var7.posX);
                  int var10 = MathHelper.floor_double(var7.posY);
                  int var11 = MathHelper.floor_double(var7.posZ);
                  Recovered_1w.Heap var12 = null;

                  for (int var13 = 0; var13 < this.heapCount; var13++) {
                     Recovered_1w.Heap var14 = this.pool.get(var13);
                     if (var14.holds(var8, var9, var10, var11)) {
                        var12 = var14;
                        break;
                     }
                  }

                  if (var12 == null) {
                     if (this.heapCount == this.pool.size()) {
                        this.pool.add(new Recovered_1w.Heap());
                     }

                     var12 = this.pool.get(this.heapCount++);
                     var12.reset(var8, var9, var10, var11);
                     WorldDraw.atInto(var7, var5, this.atTmp);
                     var12.atX = this.atTmp[0];
                     var12.atY = this.atTmp[1];
                     var12.atZ = this.atTmp[2];
                  }

                  var12.count = var12.count + var8.stackSize;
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
                  Recovered_1w.Heap var24 = this.pool.get(var22);
                  int var26 = this.colour(var24.stack.getItem());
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
               Recovered_1w.Heap var25 = this.pool.get(var23);
               AxisAlignedBB var27 = var25.box;
               var25.hasRect = this.counter.getBoolean() && WorldDraw.projectBoxInto(var27, var25.rect);
               var25.genSecs = generatorCountdown(Minecraft.getMinecraft(), var25);
               var25.hasTop = (this.label.getBoolean() || var25.genSecs >= 0)
                  && WorldDraw.projectInto((var27.minX + var27.maxX) / 2.0, var27.maxY + 0.12, (var27.minZ + var27.maxZ) / 2.0, var25.top);
               if (var25.hasRect || var25.hasTop) {
                  this.shown.add(var25);
               }
            }
         }
      }
   }

   @SubscribeEvent
   public void onOverlay(RenderWorldOverlayEvent var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (this.on() && !this.shown.isEmpty()) {
         FontRenderer var3 = var2.fontRendererObj;

         for (Recovered_1w.Heap var5 : this.shown) {
            if (var5.hasRect) {
               float[] var6 = var5.rect;
               String var7 = String.valueOf(var5.count);
               int var8 = var5.colour;
               float var9 = Math.max(0.6F, (var6[3] - var6[1]) * 0.7F / var3.FONT_HEIGHT);
               GlStateManager.pushMatrix();
               GlStateManager.translate((var6[0] + var6[2]) / 2.0F, (var6[1] + var6[3]) / 2.0F, 0.0F);
               GlStateManager.scale(var9, var9, 1.0F);
               drawCountAtOrigin(var3, var7, var8);
               GlStateManager.popMatrix();
            }
         }

         FontRenderer var16 = HudStyle.font();
         boolean var17 = this.glow.getBoolean();

         for (Recovered_1w.Heap var19 : this.shown) {
            if (var19.hasTop) {
               int var20 = var19.genSecs;
               String var21;
               if (this.label.getBoolean()) {
                  var21 = (var20 >= 0 ? S.d("lx0=", 1679315907) + var20 + S.d("kkfADfIX", 1320581637) : "")
                     + var19.stack.getDisplayName()
                     + (!this.counter.getBoolean() && var19.count > 1 ? S.d("t8sWzQ==", 1568042365) + var19.count : "");
               } else {
                  if (var20 < 0) {
                     continue;
                  }

                  var21 = S.d("WX4=", 1912501810) + var20 + S.d("r585bg==", -918969851);
               }

               double var10 = Math.sqrt(var19.distSq());
               float var12 = (float)Math.max(0.6, Math.min(1.0, 8.0 / Math.max(var10, 0.001)));
               int var13 = var19.colour;
               int var14 = 19 + var16.getStringWidth(var21) + 5;
               byte var15 = 14;
               GlStateManager.pushMatrix();
               GlStateManager.translate(var19.top[0], var19.top[1], 0.0F);
               GlStateManager.scale(var12, var12, 1.0F);
               this.drawLabelAtOrigin(var2, var16, var19.stack, var21, var14, var15, var13, var17);
               GlStateManager.popMatrix();
            }
         }

         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   private static void drawCountAtOrigin(FontRenderer var0, String var1, int var2) {
      outlined(var0, var1, -var0.getStringWidth(var1) / 2.0F, -var0.FONT_HEIGHT / 2.0F + 0.5F, var2 != 0 ? var2 : -1);
   }

   private void drawLabelAtOrigin(Minecraft var1, FontRenderer var2, ItemStack var3, String var4, int var5, int var6, int var7, boolean var8) {
      float var9 = -var5 / 2.0F;
      float var10 = -var6;
      HudStyle.card(var9, var10, var5, var6, 4.0F, 0.85F, var8);
      GlStateManager.pushMatrix();
      GlStateManager.translate(var9 + 3.0F, var10 + 1.0F, 0.0F);
      GlStateManager.scale(0.75F, 0.75F, 1.0F);
      HudStyle.beforeItems();
      RenderHelper.enableGUIStandardItemLighting();
      var1.getRenderItem().renderItemAndEffectIntoGUI(var3, 0, 0);
      RenderHelper.disableStandardItemLighting();
      HudStyle.afterItems();
      GlStateManager.popMatrix();
      GlStateManager.enableBlend();
      var2.drawStringWithShadow(var4, var9 + 4.0F + 12.0F + 3.0F, var10 + 3.5F, var7 != 0 ? var7 : HudStyle.text());
   }

   private static int generatorCountdown(Minecraft var0, Recovered_1w.Heap var1) {
      Item var2 = var1.stack.getItem();
      Block var3;
      if (var2 == Items.diamond) {
         var3 = Blocks.diamond_block;
      } else {
         if (var2 != Items.emerald) {
            return -1;
         }

         var3 = Blocks.emerald_block;
      }

      return blockAt(var0, var1.bx, var1.by - 1, var1.bz) != var3 && blockAt(var0, var1.bx, var1.by, var1.bz) != var3 ? -1 : Recovered_2j.countdownFor(var2);
   }

   private static Block blockAt(Minecraft var0, int var1, int var2, int var3) {
      return var0.theWorld.getBlockState(new BlockPos(var1, var2, var3)).getBlock();
   }

   private static void outlined(FontRenderer var0, String var1, float var2, float var3, int var4) {
      for (int var5 = -1; var5 <= 1; var5++) {
         for (int var6 = -1; var6 <= 1; var6++) {
            if (var5 != 0 || var6 != 0) {
               var0.drawString(var1, var2 + var5 * 0.6F, var3 + var6 * 0.6F, -16777216, false);
            }
         }
      }

      var0.drawString(var1, var2, var3, var4 | 0xFF000000, false);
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
         return var2 == this.bx && var3 == this.by && var4 == this.bz && var1.isItemEqual(this.stack);
      }

      double distSq() {
         return this.atX * this.atX + this.atY * this.atY + this.atZ * this.atZ;
      }
   }
}
