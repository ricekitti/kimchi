package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderGameOverlayEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.gui.Draw;
import com.snowy.gui.HudMovable;
import com.snowy.module.Mod;
import com.snowy.util.FallDamage;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.util.BlockPos.MutableBlockPos;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;

public final class Recovered_2z extends Mod implements HudMovable {
   private static final float MIN_FALL = 2.5F;
   private static final float RED_FALL = 20.0F;
   private static final String HEARTS = S.d("4Mx2VLvZIVNNT5oBujtGGwAONTCYFw==", 94085411);
   private static final String HP = S.d("ox77uX0olCFRHsuSuLs=", 893403358);
   private final Property damage;
   private final Property distance;
   private final Property units;
   private final Property threshold;
   private final Property onlySneaking;
   private final Property hideFlying;
   private final Property scale;
   private final Property hudX;
   private final Property hudY;
   private String damageText;
   private int damageColour = -1;
   private String distanceText;
   private int distanceColour = -1;
   private boolean visible;
   private float fade;
   private long lastFrame;

   public Recovered_2z(Configuration var1) {
      super(
         var1,
         S.d("eGkjJ3bA6+kGoWpy0oa4+oJ8", -934890045),
         S.d("DNrTbyL3aopivdc/", -823892059),
         S.d("M+c98Ocl/S8TKoVpALUBqS78ZQRpwliibXRuIZi/ipdxFzoCD9G7he6R5tc0BXSVK/B+BYmcGn0/z8Scoq5nlZOMyPU=", 555863588)
      );

      for (String var5 : new String[]{
         S.d("43RzJOVxJdCxI8CS", 1452192018),
         S.d("M3AZwCzzdbBqcOYThWZC6g==", 1779531952),
         S.d("8uu5xBAi6Eb33g==", 2045833669),
         S.d("3KJdZf0Yue6ldIWv7HjZPhS26W5j+K06", 1123452057)
      }) {
         var1.getCategory(this.cat).remove(var5);
      }

      this.damage = this.bool(
         S.d("bctY5Gd+Taw=", 675230341),
         S.d("74w7bAGDyYeVuujkWnrtEodGhg4SpQ==", -50548516),
         true,
         S.d("8KGSbkRd5haw+rdPwxz2Z4vj8XhNCT0NVcuoA1z6VtjvsveRHTc8AffSS8qgUTekOHKpHLkiIW8Nlg8f2PUQ4o1hJIHK9OVEFWiG8xy3HJrYJdE9tyXA1Q==", -1903443189)
      );
      this.units = this.mode(
         S.d("D319rfFzE5Q=", 1329934614),
         S.d("FsTzdnvlXStjHNPk5tYcAJCa", 778764412),
         S.d("MBo8aG3TpyyDK09mBtLq3tYDdFZyug==", -1345139436),
         new String[]{S.d("2UpFHjTT/rfqnOoJ7qi/iEVbbGnflQ==", 2130476427), S.d("eTxLgaWKMV8bWlbagk4=", 1160420171)},
         S.d(
            "ioEhGk6Jv7Cf+Q5F0mJlRkcPNtD+laLBWdGOeWl1uldj/mCzqw+pLz4EzMWQ6tsjw4tQkJ5QTdA7EVMtanfsbX9YiT4FrtiKj+eW/s4zr5ugYiKZumPvinAAJXFJHFE5GQFAMbwKcdGqeWINJ5lAFlyGZH4TuLK0sjs+RPp8gjsvDEeLYyNDJZxvVp8OxZL71h44im2u+6SpPbsPgMjSfg==",
            -1162226963
         )
      );
      this.distance = this.bool(
         S.d("zNXDOf/jBnE=", -436067367),
         S.d("mQX1TM2DzXTr+uOF819f5vfkfFIkPz5EZMQ=", -716528891),
         false,
         S.d("owDAG2QisHLFTF9+hnXbgusUYo2wZ4DHmhfQ/jTliYqDbJ4dzxsO86fcbVdDyIp+armRWFEu", 1974831297)
      );
      this.threshold = this.num(
         S.d("zRgW3SPot2A9ToRS1ptCrhP6SAQ=", 1490737650),
         S.d("/wpxkdg2NIFnHuT7rXhvkQXvmocniUhZi40Spm9BrYo=", -1663268488),
         0,
         0,
         100,
         S.d("H0E=", 647461735),
         S.d("9HtSZNw3LRueirDMxWrFoAgZ+pwpoi+UgC8M9cDZkYkwLnE4xoUHDxeoYPmNEAWZFb99CbB3q2ArQhJU+9WxeRAhrhjUtGvl3aRtUnMx8+YhXB0t0bpo7g==", -537363703)
      );
      this.onlySneaking = this.bool(
         S.d("Nbsj1pQnyCWga9hvQ3WZAYRzefg=", 1659204080),
         S.d("QJNnpW7S5qQjtPG9GYb3Gl1RVTls/vnKrEsQfL4b4tIOVZvSsjY=", -1010015401),
         false,
         S.d("ulX0E2vbDQLFSGYu6I24aDv9/tsek8wIvD6PJJSX3sMBCU/b17NLtoNg", -1823383658)
      );
      this.hideFlying = this.bool(
         S.d("DBRah99Z/a5pwk+MMRu1aFWeGLg=", -1061380808),
         S.d("P0FYl5TuxXvebe1qAzLUrQfz0cJz3LApi1YVoUoljnkCYGq4ZqRmLC2OtRFPfxkj", 1892578811),
         true,
         S.d("HiWmUjFy9YUtgDF5QeuWbOPHuN1fa4wCCwceJXkn4y4VnHupjWmYMRZ4IPlMYOZW", -981560176)
      );
      this.scale = var1.get(this.cat, S.d("NWDT4y/jMe06pqyyzOft9uCy", 1225419885), 100, S.d("rKdwvwDZjP9aUMWYxQVJ0eFo+M4K8WXUCPg=", 1064408210), 50, 200);
      this.hudX = var1.get(
         this.cat,
         S.d("3tSq1EIaph+iUL8BDrjEuCQ8W89Rw8Zo6qYknQ==", -302656391),
         0.5,
         S.d("VIddiQw/v3cCy+T2EBZ3Ql0kg3G9JjfozWYg+RxWTcZeIlI6EqReiY0b5gOgI9pdaDYs33U2CkPitP3B9t3EsbhfSUUicTU60vTvzw==", -1478090813),
         0.0,
         1.0
      );
      this.hudY = var1.get(
         this.cat,
         S.d("CAZvpKg+OatvrfHnksYB6f6FTI2r1fflnNXsZg==", 1859707397),
         0.56,
         S.d("sfOglykyohA8kLNlF3nvsxoujMv/YNJsAwG2cOnXmr2obGhE0nXDnVVNmPndmtqohAmdBatIh7WAgEYCUeB0UJE/aSwS5OdF", 1937582212),
         0.0,
         1.0
      );
      this.scale.global = true;
      this.hudX.global = true;
      this.hudY.global = true;
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END) {
         Minecraft var2 = Minecraft.func_71410_x();
         EntityPlayerSP var3 = var2.field_71439_g;
         if (this.on()
            && var3 != null
            && var2.field_71441_e != null
            && var2.field_71462_r == null
            && !var3.field_71075_bZ.field_75098_d
            && (!this.hideFlying.getBoolean() || !var3.field_71075_bZ.field_75101_c)
            && (!this.onlySneaking.getBoolean() || var3.func_70093_af())
            && (this.damage.getBoolean() || this.distance.getBoolean())) {
            float var4 = var3.field_70122_E ? lookDownFall(var2, var3) : fallAhead(var2, var3);
            if (var4 <= 2.5F) {
               this.visible = false;
            } else {
               String var5 = null;
               if (this.damage.getBoolean()) {
                  float[] var6 = FallDamage.of(var3, var4);
                  float var7 = var3.func_110143_aJ();
                  if (var6[0] > 0.0F && var7 > 0.0F && var6[0] * 100.0F / var7 > this.threshold.getInt(0)) {
                     var5 = oneDecimal(S.d("Bm5DJMUrwf6Ey4utwPEo3fB6Xd09Wg==", 1508264453).equals(this.units.getString()) ? var6[0] / 2.0F : var6[0]);
                     this.damageColour = damageColour(var6[0], var6[1], var7 + var3.func_110139_bj());
                  }
               }

               String var8 = this.distance.getBoolean() ? oneDecimal(var4) + S.d("O1g=", -503868889) : null;
               if (var5 == null && var8 == null) {
                  this.visible = false;
               } else {
                  this.damageText = var5;
                  this.distanceText = var8;
                  this.distanceColour = distanceColour(var4);
                  this.visible = true;
               }
            }
         } else {
            this.visible = false;
         }
      }
   }

   private static float fallAhead(Minecraft var0, EntityPlayerSP var1) {
      double var2 = groundBelow(var0, var1.field_70165_t, var1.field_70161_v, var1.field_70163_u);
      return var2 < 0.0 ? 0.0F : (float)(var1.field_70143_R + Math.max(0.0, var1.field_70163_u - var2) + riseLeft(var1.field_70181_x));
   }

   private static double riseLeft(double var0) {
      double var2 = 0.0;

      for (int var4 = 0; var4 < 200 && var0 > 0.0; var4++) {
         var2 += var0;
         var0 = (var0 - 0.08) * 0.98F;
      }

      return var2;
   }

   private static float lookDownFall(Minecraft var0, EntityPlayerSP var1) {
      if (var1.field_70125_A <= 0.0F) {
         return 0.0F;
      }

      Vec3 var2 = var1.func_70676_i(1.0F);
      Vec3 var3 = var1.func_174824_e(1.0F);
      MovingObjectPosition var4 = null;

      for (double var5 = 256.0; var5 > 0.0 && var4 == null; var5 -= 96.0) {
         double var7 = Math.min(var5, 96.0);
         Vec3 var9 = var3.func_72441_c(var2.field_72450_a * var7, var2.field_72448_b * var7, var2.field_72449_c * var7);
         var4 = var0.field_71441_e.func_147447_a(var3, var9, false, true, false);
         var3 = var9;
      }

      if (var4 != null && var4.field_72313_a == MovingObjectType.BLOCK && var4.func_178782_a() != null) {
         BlockPos var10 = var4.func_178782_a();
         double var6 = groundBelow(var0, var10.func_177958_n() + 0.5, var10.func_177952_p() + 0.5, var1.field_70163_u);
         return var6 < 0.0 ? 0.0F : (float)Math.max(0.0, var1.field_70163_u - var6);
      } else {
         return 0.0F;
      }
   }

   private static double groundBelow(Minecraft var0, double var1, double var3, double var5) {
      int var7 = MathHelper.func_76128_c(var1);
      int var8 = MathHelper.func_76128_c(var3);
      MutableBlockPos var9 = new MutableBlockPos();

      for (int var10 = MathHelper.func_76128_c(var5); var10 >= 0; var10--) {
         var9.func_181079_c(var7, var10, var8);
         Block var11 = var0.field_71441_e.func_180495_p(var9).func_177230_c();
         Material var12 = var11.func_149688_o();
         if (var12 == Material.field_151586_h) {
            return -1.0;
         }

         if (!var11.func_176200_f(var0.field_71441_e, var9) && var12 != Material.field_151587_i) {
            return var10 + 1.0;
         }
      }

      return -1.0;
   }

   private static int damageColour(float var0, float var1, float var2) {
      float var3 = var0 / var2;
      return var1 >= var2 ? -5636096 : (var3 >= 0.7F ? -43691 : (var3 >= 0.5F ? -22016 : (var3 >= 0.3F ? -171 : -11141291)));
   }

   private static String oneDecimal(float var0) {
      float var1 = Math.round(var0 * 10.0F) / 10.0F;
      return var1 == (int)var1 ? String.valueOf((int)var1) : String.valueOf(var1);
   }

   private static int distanceColour(float var0) {
      float var1 = MathHelper.func_76131_a((var0 - 2.5F) / 17.5F, 0.0F, 1.0F);
      return -65536 | Math.round(255.0F * (1.0F - var1)) << 8;
   }

   @SubscribeEvent
   public void onOverlay(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      long var3 = System.currentTimeMillis();
      float var5 = this.lastFrame == 0L ? 0.0F : Math.min(0.1F, (float)(var3 - this.lastFrame) / 1000.0F);
      this.lastFrame = var3;
      this.fade = Math.max(0.0F, Math.min(1.0F, this.fade + (this.visible && this.on() ? var5 : -var5) * 6.0F));
      if (!(this.fade <= 0.0F) && var2.field_71439_g != null && var2.field_71462_r == null && !var2.field_71474_y.field_74319_N) {
         FontRenderer var6 = font();
         int[] var7 = this.previewSize(var6);
         float var8 = this.hudScale();
         int[] var9 = this.placeBox(var1.resolution.func_78326_a(), var1.resolution.func_78328_b(), Math.round(var7[0] * var8), Math.round(var7[1] * var8));
         GlStateManager.func_179094_E();
         GlStateManager.func_179109_b(var9[0], var9[1], 0.0F);
         GlStateManager.func_179152_a(var8, var8, 1.0F);
         draw(var6, 0, 0, var7[0], this.damageText, this.damageColour, this.distanceText, this.distanceColour, this.fade);
         GlStateManager.func_179121_F();
      }
   }

   private static void draw(FontRenderer var0, int var1, int var2, int var3, String var4, int var5, String var6, int var7, float var8) {
      int var9 = Math.max(4, Math.round(var8 * 255.0F)) << 24;
      float var10 = var2;
      if (var4 != null) {
         float var11 = 9.0F;
         float var12 = var1 + (var3 - var11 - var0.func_78256_a(var4)) / 2.0F;
         Draw.icon(S.d("upKpA2SDC+o9FMZgEwOppdvl", -1765297354), var12, var10 + (var0.field_78288_b - 7) / 2.0F - 0.5F, 7.0F, var9 | var5 & 16777215);
         var0.func_175063_a(var4, var12 + var11, var10, var9 | var5 & 16777215);
         var10 += var0.field_78288_b + 2;
      }

      if (var6 != null) {
         var0.func_175063_a(var6, var1 + (var3 - var0.func_78256_a(var6)) / 2.0F, var10, var9 | var7 & 16777215);
      }
   }

   private static FontRenderer font() {
      return Minecraft.func_71410_x().field_71466_p;
   }

   @Override
   public double hudX() {
      return this.hudX.getDouble(0.5);
   }

   @Override
   public double hudY() {
      return this.hudY.getDouble(0.56);
   }

   @Override
   public void setHud(double var1, double var3) {
      this.hudX.set(var1);
      this.hudY.set(var3);
   }

   @Override
   public int[] previewSize(FontRenderer var1) {
      return new int[]{44, var1.field_78288_b * 2 + 2};
   }

   @Override
   public void drawPreview(FontRenderer var1, int var2, int var3) {
      draw(
         font(),
         var2,
         var3,
         44,
         S.d("vGS8D25KZJ2VRCrM3PHPQ2KY7XC+aw==", -1748437545).equals(this.units.getString()) ? S.d("xstxcxxA", -694458731) : S.d("3BE=", -850949150),
         -171,
         this.distance.getBoolean() ? S.d("Krf3V5lg", 306317662) : null,
         distanceColour(10.0F),
         1.0F
      );
   }

   @Override
   public boolean scalable() {
      return true;
   }

   @Override
   public float hudScale() {
      return this.scale.getInt(100) / 100.0F;
   }

   @Override
   public void setHudScale(float var1) {
      this.scale.set(Math.max(50, Math.min(200, Math.round(var1 * 100.0F))));
   }
}
