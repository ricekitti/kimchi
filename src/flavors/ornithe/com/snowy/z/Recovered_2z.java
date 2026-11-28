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
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_23014920;
import net.minecraft.unmapped.C_24654288;
import net.minecraft.unmapped.C_32594356;
import net.minecraft.unmapped.C_37925375;
import net.minecraft.unmapped.C_45510667;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_81592558;
import net.minecraft.unmapped.C_89604096;
import net.minecraft.unmapped.C_94584382;
import net.minecraft.unmapped.C_24654288.C_25850426;
import net.minecraft.unmapped.C_32594356.C_55814880;

public final class Recovered_2z extends Mod implements HudMovable {
   private static final float MIN_FALL = 2.5F;
   private static final float RED_FALL = 20.0F;
   private static final String HEARTS = S.d("0DULNT+AeNn5Ecm140AOI4eZQa87EQ==", 11433928);
   private static final String HP = S.d("7X3RM9Yw6nrT6XQ8oxw=", -2131826363);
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
         S.d("18Bl8V/y1F87GXKdP1/sMkpF", -1249212635),
         S.d("fgX3d1Xoh/SorQbI", 1166654959),
         S.d("j1sD8B80Tm4CNaK/74Pg7znlk1xNC5zQcb5W+RCuu9DM9cx2AEpUUHUak2NAeqAxQT/IRe5ZQJH5cSZz9QceWMFWyD0=", 1218884185)
      );

      for (String var5 : new String[]{
         S.d("4jvRROhssNeuryD1", -238002763),
         S.d("zKnWZkAh7ahEoU1E9fljUA==", -1051501325),
         S.d("jfCZUBu0+2qx1Q==", 806239371),
         S.d("o7YeuLZxKGEggaih4KBgcc+JbAyqqIMt", 1897623990)
      }) {
         var1.getCategory(this.cat).remove(var5);
      }

      this.damage = this.bool(
         S.d("hoa3Mwzw4BM=", -1897948129),
         S.d("L6eum4PICZ6782bANsV3giPKTvmpFQ==", 488556475),
         true,
         S.d("LOGJr0A6sfQBkuDAQ8E1y1TpVtnLd2fZgK6i9XdL8uDSu3p9vhqcmSWOfBGZ6eFEg9wCT+UJ1PkLLm2PWoNusVRo+JiL2IBqxgq6XoW/XXGLFmYRw1+JXg==", 1610046665)
      );
      this.units = this.mode(
         S.d("gfSq2GVf4vw=", -189327109),
         S.d("2A3XslGXCHj2RLg4bSWrP2lq", 2012067165),
         S.d("oykOf9wBBtV11gQEhy03K6CFb0JerA==", 715014788),
         new String[]{S.d("itUv+T8z5q6d/n6JxMBJ4GV/oFBQ/w==", -1411152717), S.d("S+RJAn4Ta96hyM1tEFo=", -77792355)},
         S.d(
            "6bF9J2NPKXdx2Y4Zzu5LXG5uV/T4M0MYiUs23anMu9RIZSfgTHKdJDfevNX0YSsrwBLns+540zmXKSBfEP0LFCQRjzsZavGeWDHygVQfOlZrXxOla3oKWilLTTSyItdUutnkpEx+bNgxy3pk8xftH74fJEe3V2BQdceUP+fvabrEXqrq21Qs/sAASE8GQ/jtxaFU3cMtSMPWKnVjdfnaZA==",
            -1489344755
         )
      );
      this.distance = this.bool(
         S.d("efPE+esawQ0=", 595007785),
         S.d("he7Ud96agRrVQguD2AskpK39+Jj0X4OHt8M=", 1113005183),
         false,
         S.d("rTceYFZXKL0X8lpXIOLWzIGKlofKShjrzDAnp6nMd4fMOP5TanJUsrSyVLQCTL1qS9V4Xywk", -2127481603)
      );
      this.threshold = this.num(
         S.d("xVXn++YmvKk8HtJmNF1HH2srpZY=", 1504314121),
         S.d("vr4mr4UC3Re8nmWY+C7mA7ypwQlYJE9+sLoEntxUaEw=", -2071479017),
         0,
         0,
         100,
         S.d("lwU=", -1122386431),
         S.d("P+luWowm1N6PYIPfV1H31pXHe56YzNMEeUVpC2TtOGI3R7A5fcol0Z3RMFT0SKAb0ApBRSfCzX69C2hO60eywIkFjYZn6miX769RQ7JANVEqb0ZWtf50sw==", -1529342777)
      );
      this.onlySneaking = this.bool(
         S.d("AnO3wwsHFjObM9hYTgxh+5M67PE=", -10981892),
         S.d("Mgsi/ta7UjIHbmjO0j4jTXkm2m/vzTe4cp4vkoe3LuwBv9Xhybg=", -1784208813),
         false,
         S.d("JzHQdRidGYGUMUUY0lHjecm/uJhF+W0kQfOEI9y/LCX5vCjvRF1H3oK2", 317876064)
      );
      this.hideFlying = this.bool(
         S.d("OucjuJWVccrqtdDWtyhBbeRtsL0=", -2146079332),
         S.d("DAw8oEPNOqd9cfFm+oPihQxdO8gzb7JuHjYvUEQ37Wucuw7RMvLPNsNdSq3Ater/", 1329918776),
         true,
         S.d("L1TDh3cvYKA5GryWmVmg/tLcwgY+/vop5kQKk/GapTUblI7fVwy+qifrJkS1Ef/j", 1234069698)
      );
      this.scale = var1.get(this.cat, S.d("jfYHSKqEcbTfnrdbbnDVP3fN", -555244276), 100, S.d("/k2EzPIk6JDLNpCuoSduaj2F6hGe1QawLIs=", 1757391344), 50, 200);
      this.hudX = var1.get(
         this.cat,
         S.d("c5vKdeBnLU4gUG9GF30L3pYqouSzJrqfliBavw==", 1304887751),
         0.5,
         S.d("yubxzac66lrnbWXvLE8ni34Hgt0OfKiHJwrcyLrjS0iAZwkghjmYR1HqSryPtBDaC8hQMkLkVbLyEG0xfHsH/8FfGNeJUeFUSiUBTA==", -2049092188),
         0.0,
         1.0
      );
      this.hudY = var1.get(
         this.cat,
         S.d("XqC3MNh2IjVtSKxA7r5TD+z2NW9pDDrTBpntHQ==", -1929124113),
         0.56,
         S.d("Y+iBhKQAvomEBu1XjyJCbizttIzWMvW9FE8bdcNKXWRWHiWaOl53yWIbmTUI9eB8Tn00yKM3D4SZcBxHmCzJazR9DkDO3X6K", 148163380),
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
         Minecraft var2 = Minecraft.m_20213497();
         C_57778754 var3 = var2.f_28396371;
         if (this.on()
            && var3 != null
            && var2.f_26407825 != null
            && var2.f_70816363 == null
            && !var3.f_77844715.f_63336874
            && (!this.hideFlying.getBoolean() || !var3.f_77844715.f_77637162)
            && (!this.onlySneaking.getBoolean() || var3.m_40164672())
            && (this.damage.getBoolean() || this.distance.getBoolean())) {
            float var4 = var3.f_47825615 ? lookDownFall(var2, var3) : fallAhead(var2, var3);
            if (var4 <= 2.5F) {
               this.visible = false;
            } else {
               String var5 = null;
               if (this.damage.getBoolean()) {
                  float[] var6 = FallDamage.of(var3, var4);
                  float var7 = var3.m_09697920();
                  if (var6[0] > 0.0F && var7 > 0.0F && var6[0] * 100.0F / var7 > this.threshold.getInt(0)) {
                     var5 = oneDecimal(S.d("SplNJht5Fp9rs+Vs6/U7z6lcNtAkxA==", -672586049).equals(this.units.getString()) ? var6[0] / 2.0F : var6[0]);
                     this.damageColour = damageColour(var6[0], var6[1], var7 + var3.m_25185826());
                  }
               }

               String var8 = this.distance.getBoolean() ? oneDecimal(var4) + S.d("y10=", -751935135) : null;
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

   private static float fallAhead(Minecraft var0, C_57778754 var1) {
      double var2 = groundBelow(var0, var1.f_78826675, var1.f_97691941, var1.f_31030949);
      return var2 < 0.0 ? 0.0F : (float)(var1.f_80036488 + Math.max(0.0, var1.f_31030949 - var2) + riseLeft(var1.f_35148123));
   }

   private static double riseLeft(double var0) {
      double var2 = 0.0;

      for (int var4 = 0; var4 < 200 && var0 > 0.0; var4++) {
         var2 += var0;
         var0 = (var0 - 0.08) * 0.98F;
      }

      return var2;
   }

   private static float lookDownFall(Minecraft var0, C_57778754 var1) {
      if (var1.f_03549461 <= 0.0F) {
         return 0.0F;
      }

      C_94584382 var2 = var1.m_95361306(1.0F);
      C_94584382 var3 = var1.m_53162711(1.0F);
      C_24654288 var4 = null;

      for (double var5 = 256.0; var5 > 0.0 && var4 == null; var5 -= 96.0) {
         double var7 = Math.min(var5, 96.0);
         C_94584382 var9 = var3.m_88858529(var2.f_96140729 * var7, var2.f_95060918 * var7, var2.f_88390642 * var7);
         var4 = var0.f_26407825.m_39818017(var3, var9, false, true, false);
         var3 = var9;
      }

      if (var4 != null && var4.f_92820457 == C_25850426.f_13890456 && var4.m_76126067() != null) {
         C_32594356 var10 = var4.m_76126067();
         double var6 = groundBelow(var0, var10.m_32364273() + 0.5, var10.m_23514936() + 0.5, var1.f_31030949);
         return var6 < 0.0 ? 0.0F : (float)Math.max(0.0, var1.f_31030949 - var6);
      } else {
         return 0.0F;
      }
   }

   private static double groundBelow(Minecraft var0, double var1, double var3, double var5) {
      int var7 = C_45510667.m_80489169(var1);
      int var8 = C_45510667.m_80489169(var3);
      C_55814880 var9 = new C_55814880();

      for (int var10 = C_45510667.m_80489169(var5); var10 >= 0; var10--) {
         var9.m_53471696(var7, var10, var8);
         C_81592558 var11 = var0.f_26407825.m_77852500(var9).m_41958956();
         C_89604096 var12 = var11.m_80029306();
         if (var12 == C_89604096.f_99458234) {
            return -1.0;
         }

         if (!var11.m_46234029(var0.f_26407825, var9) && var12 != C_89604096.f_70482856) {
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
      float var1 = C_45510667.m_08389758((var0 - 2.5F) / 17.5F, 0.0F, 1.0F);
      return -65536 | Math.round(255.0F * (1.0F - var1)) << 8;
   }

   @SubscribeEvent
   public void onOverlay(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.m_20213497();
      long var3 = System.currentTimeMillis();
      float var5 = this.lastFrame == 0L ? 0.0F : Math.min(0.1F, (float)(var3 - this.lastFrame) / 1000.0F);
      this.lastFrame = var3;
      this.fade = Math.max(0.0F, Math.min(1.0F, this.fade + (this.visible && this.on() ? var5 : -var5) * 6.0F));
      if (!(this.fade <= 0.0F) && var2.f_28396371 != null && var2.f_70816363 == null && !var2.f_58088711.f_06955029) {
         C_23014920 var6 = font();
         int[] var7 = this.previewSize(var6);
         float var8 = this.hudScale();
         int[] var9 = this.placeBox(var1.resolution.m_39119333(), var1.resolution.m_16103615(), Math.round(var7[0] * var8), Math.round(var7[1] * var8));
         C_37925375.m_55305366();
         C_37925375.m_36201038(var9[0], var9[1], 0.0F);
         C_37925375.m_77345436(var8, var8, 1.0F);
         draw(var6, 0, 0, var7[0], this.damageText, this.damageColour, this.distanceText, this.distanceColour, this.fade);
         C_37925375.m_23590488();
      }
   }

   private static void draw(C_23014920 var0, int var1, int var2, int var3, String var4, int var5, String var6, int var7, float var8) {
      int var9 = Math.max(4, Math.round(var8 * 255.0F)) << 24;
      float var10 = var2;
      if (var4 != null) {
         float var11 = 9.0F;
         float var12 = var1 + (var3 - var11 - var0.m_09235706(var4)) / 2.0F;
         Draw.icon(S.d("3LPGQIRpxcdM9kIJnqySNums", -1215262), var12, var10 + (var0.f_30706543 - 7) / 2.0F - 0.5F, 7.0F, var9 | var5 & 16777215);
         var0.m_27673420(var4, var12 + var11, var10, var9 | var5 & 16777215);
         var10 += var0.f_30706543 + 2;
      }

      if (var6 != null) {
         var0.m_27673420(var6, var1 + (var3 - var0.m_09235706(var6)) / 2.0F, var10, var9 | var7 & 16777215);
      }
   }

   private static C_23014920 font() {
      return Minecraft.m_20213497().f_21497584;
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
   public int[] previewSize(C_23014920 var1) {
      return new int[]{44, var1.f_30706543 * 2 + 2};
   }

   @Override
   public void drawPreview(C_23014920 var1, int var2, int var3) {
      draw(
         font(),
         var2,
         var3,
         44,
         S.d("WiTr9sLnVJA+UcZUUIzoMvTX9+ITzQ==", 1488828214).equals(this.units.getString()) ? S.d("HbhbZoD1", -1178019622) : S.d("2v8=", -113812088),
         -171,
         this.distance.getBoolean() ? S.d("f3z7ho+e", -475744670) : null,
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
