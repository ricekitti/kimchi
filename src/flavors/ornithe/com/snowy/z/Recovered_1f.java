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
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_06774341;
import net.minecraft.unmapped.C_14999373;
import net.minecraft.unmapped.C_23014920;
import net.minecraft.unmapped.C_32594356;
import net.minecraft.unmapped.C_37925375;
import net.minecraft.unmapped.C_42232651;
import net.minecraft.unmapped.C_45510667;
import net.minecraft.unmapped.C_53524147;
import net.minecraft.unmapped.C_81592558;
import net.minecraft.unmapped.C_82690114;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_97448347;
import net.minecraft.unmapped.C_98888256;

public final class Recovered_1f extends Mod {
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
   private final List<Recovered_1f.Heap> pool = new ArrayList<>();
   private int heapCount;
   private final List<Recovered_1f.Heap> shown = new ArrayList<>();
   private final double[] atTmp = new double[3];
   private static final int GOLD = -171;
   private static final Comparator<Recovered_1f.Heap> DRAW_ORDER = new Comparator<Recovered_1f.Heap>() {
      public int compare(Recovered_1f.Heap var1, Recovered_1f.Heap var2) {
         int var3 = Recovered_1f.worth(var1.stack.m_23235460()) - Recovered_1f.worth(var2.stack.m_23235460());
         return var3 != 0 ? var3 : Double.compare(var2.distSq(), var1.distSq());
      }
   };

   public Recovered_1f(Configuration var1) {
      super(
         var1,
         S.d("rkCs52BHGM+hbVRsXDDucg==", -849017780),
         S.d("eM6W02UymwHUcPam", 1421722535),
         S.d("qr9J2UmaE0O1+4O7FPFADTXjo4KxEs31RUSRn5AhfYdFQjXrWAuhvJ6bFCn4XIKsa5RaYsTKr33kl5nyWSSG8QCOCk6lCA5dl9hpiOk4", -1082469518)
      );
      var1.getCategory(this.cat).remove(S.d("mIkQhD3n", 531147641));
      this.outline = this.bool(S.d("jS6tEvKk", -612557705), S.d("F/uag710z/AkO68Xi1E=", 730682446), true, S.d("0W6ZGhuDSToYVwGQqibqAXsgrrcm+X2o", -1149477061));
      this.fill = this.bool(S.d("+mmdU19W", 2982145), S.d("0Mtjk69IdK0=", 1892124983), true, S.d("1Md8Q2sx9ZrsT9XyI+ROF16J", -130510821));
      this.fillOpacity = this.num(
         S.d("YcNoDZae", 187686662),
         S.d("Bz1nrwsb3Bu7fCbTloTGBtoObSZQMM5r", 198254108),
         25,
         0,
         100,
         S.d("knE=", 1053775095),
         S.d("aPBdJlAXeV8gcFQrjuCjNpq287kQLbCLQhc=", 2140092272)
      );
      this.shownWhen(this.fillOpacity, this.whenOn(this.fill));
      this.counter = this.bool(
         S.d("gLbTHr8y", 679759701),
         S.d("joq04AydLomadyUrloY=", 563525461),
         true,
         S.d("fi/2vwzzrz48ljUZtO/NXft6xfD5DxrjhiNDzMP4DXBqzj6yILou+rvZLC8u94x7Yr0FuDdssjFhnNgMpr5Fsw==", 784508044)
      );
      this.autoScale = this.bool(
         S.d("zkFedpCn", -1626023683),
         S.d("nanDetvT7BvYDunz4px2HHAEsts=", -1496408491),
         true,
         S.d("tfj7cixNDF2shmnzl7BfLo4en2Dq3l8m2ENOGmtuHJNsKLxgveQ=", 325599910)
      );
      this.glow = this.bool(
         S.d("m4juUjCJ", -1723306871), S.d("V06Ue9mPPs4=", 358121098), true, S.d("n2XphHIiwXRUXytpsbRnn8AG+nt4KPtV59iazYSbKRMRw4Krmmk=", -2113514670)
      );
      var1.getCategory(this.cat).remove(S.d("VEsFKLeY3kYijg==", -666108974));
      this.label = this.bool(
         S.d("M+noBDG9qZJobw==", -2140428336),
         S.d("fDEvHiEQoYTD3w==", 647225842),
         true,
         S.d("5w1o0mNRMg2VX2K2PjaurRSubg8A5ssSZspJy/h9rPksKwyNUK8otmoe8Odp9L2TJVju9LDoDVVIzg==", -1746880148)
      );
      this.resourcesOnly = this.bool(
         S.d("G+YgUXnvkInaiA==", -79475950),
         S.d("X/rRkPDy9ttzZJ/qGkCyZmH8itfQN+0OBoz3Xw==", -555031700),
         false,
         S.d(
            "Pm6ESwQhgZFPME7IF57Y0Ew7gqI/0YZmED0CKI/bi8a0rhAu+uHYdntAikcDzwApB+8sDlK/qBc1RCLzN7oyb70E6nsbDzhBXJCNno/hiXbTWOPxboa6S/fIYwi3TcI83upFeoa7WlhFGlGC0tO2oPDjnpN5mcJ8UtyPrw==",
            -1734709646
         )
      );
      this.goldenApples = this.bool(
         S.d("uUpRiolFEAnUqQ==", -899186293),
         S.d("/BTWUvJTQEOPdl1CysmdQ0PSSU0r7HcNlDo=", -1881214477),
         false,
         S.d("52s82AEDorNKizZkpDsrKelMFTIk7WmEXBG5nzLVmYoT6Lbc6h2G4Dv1sGs30ESul4FX0A==", 97792926)
      );
      this.fireballs = this.bool(
         S.d("9AtieegDzVn+XA==", -220163549),
         S.d("5I4Vq573uoaFRjBK69gsrJGK", 1946357648),
         false,
         S.d("H8T6/HUKAhr9oz7uIRmvMMnTClMBgv+dKngF6tUXDK5ApaGzCxYye1k/", 535732862)
      );
      this.pearls = this.bool(
         S.d("JMW6keBh4EbPAA==", 524478005),
         S.d("Nrw/5YDh5CvrFq0F", -722983995),
         false,
         S.d("nnf1UXdIJzzo2/XheqZ0VeSHWsMy58ZBgdDgWe5jUc97iepswdlR1/Ql0GgSRhnb64eLE+Rb", 1606411980)
      );
      this.range = this.num(
         S.d("Mx2QY8A7a9gxuQ==", 1399874713),
         S.d("G+SIYCRgTRUl6w==", -191527390),
         48,
         8,
         128,
         S.d("4SIMgoMIhwEruYiY4Lw=", -2031689539),
         S.d("cRQlqOvpODCZ+BFALhxi2EdUlX463juUOBIDc88p1YWR310tuYtGM+bwjLI=", -1726355019)
      );
   }

   private int colour(C_98888256 var1) {
      if (var1 == C_97448347.f_75193511 && this.goldenApples.getBoolean()) {
         return -171;
      } else if (var1 == C_97448347.f_46810376 && this.fireballs.getBoolean()) {
         return -43691;
      } else {
         return var1 == C_97448347.f_77023302 && this.pearls.getBoolean() ? -43521 : resourceColour(var1);
      }
   }

   private static int resourceColour(C_98888256 var0) {
      if (var0 == C_97448347.f_74174800) {
         return -11141121;
      } else if (var0 == C_97448347.f_23360342) {
         return -11141291;
      } else if (var0 == C_97448347.f_38743102) {
         return -171;
      } else {
         return var0 == C_97448347.f_80605201 ? -1 : 0;
      }
   }

   private static int worth(C_98888256 var0) {
      if (var0 == C_97448347.f_23360342) {
         return 4;
      } else if (var0 == C_97448347.f_74174800) {
         return 3;
      } else if (var0 == C_97448347.f_38743102) {
         return 2;
      } else {
         return var0 == C_97448347.f_80605201 ? 1 : 0;
      }
   }

   private C_82690114 itemBox(Recovered_1f.Heap var1) {
      double var2 = Math.sqrt(var1.distSq());
      double var4 = 0.5 + 0.375 * ((Math.max(6.0, this.autoScale.getBoolean() ? var2 : 6.0) - 6.0) / 28.0);
      return new C_82690114(var1.atX - var4 / 2.0, var1.atY, var1.atZ - var4 / 2.0, var1.atX + var4 / 2.0, var1.atY + var4, var1.atZ + var4 / 2.0);
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      this.shown.clear();
      this.heapCount = 0;
      Minecraft var2 = Minecraft.m_20213497();
      if (this.on() && var2.f_26407825 != null && var2.f_28396371 != null) {
         double var3 = this.range.getInt(48);
         float var5 = var1.partialTicks;

         for (C_42232651 var7 : var2.f_26407825.f_97717459) {
            if (var7 instanceof C_06774341 && !var7.f_42219270 && var7.f_41909716 >= 3 && !(var2.f_28396371.m_22973163(var7) > var3)) {
               C_88708284 var8 = ((C_06774341)var7).m_93160078();
               if (var8 != null && var8.f_60602012 > 0 && (!this.resourcesOnly.getBoolean() || this.colour(var8.m_23235460()) != 0)) {
                  int var9 = C_45510667.m_80489169(var7.f_78826675);
                  int var10 = C_45510667.m_80489169(var7.f_31030949);
                  int var11 = C_45510667.m_80489169(var7.f_97691941);
                  Recovered_1f.Heap var12 = null;

                  for (int var13 = 0; var13 < this.heapCount; var13++) {
                     Recovered_1f.Heap var14 = this.pool.get(var13);
                     if (var14.holds(var8, var9, var10, var11)) {
                        var12 = var14;
                        break;
                     }
                  }

                  if (var12 == null) {
                     if (this.heapCount == this.pool.size()) {
                        this.pool.add(new Recovered_1f.Heap());
                     }

                     var12 = this.pool.get(this.heapCount++);
                     var12.reset(var8, var9, var10, var11);
                     WorldDraw.atInto(var7, var5, this.atTmp);
                     var12.atX = this.atTmp[0];
                     var12.atY = this.atTmp[1];
                     var12.atZ = this.atTmp[2];
                  }

                  var12.count = var12.count + var8.f_60602012;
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
                  Recovered_1f.Heap var24 = this.pool.get(var22);
                  int var26 = this.colour(var24.stack.m_23235460());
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
               Recovered_1f.Heap var25 = this.pool.get(var23);
               C_82690114 var27 = var25.box;
               var25.hasRect = this.counter.getBoolean() && WorldDraw.projectBoxInto(var27, var25.rect);
               var25.genSecs = generatorCountdown(Minecraft.m_20213497(), var25);
               var25.hasTop = (this.label.getBoolean() || var25.genSecs >= 0)
                  && WorldDraw.projectInto(
                     (var27.f_87518512 + var27.f_89130367) / 2.0, var27.f_98553650 + 0.12, (var27.f_85940458 + var27.f_24562106) / 2.0, var25.top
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
      Minecraft var2 = Minecraft.m_20213497();
      if (this.on() && !this.shown.isEmpty()) {
         C_23014920 var3 = var2.f_21497584;

         for (Recovered_1f.Heap var5 : this.shown) {
            if (var5.hasRect) {
               float[] var6 = var5.rect;
               String var7 = String.valueOf(var5.count);
               int var8 = var5.colour;
               float var9 = Math.max(0.6F, (var6[3] - var6[1]) * 0.7F / var3.f_30706543);
               C_37925375.m_55305366();
               C_37925375.m_36201038((var6[0] + var6[2]) / 2.0F, (var6[1] + var6[3]) / 2.0F, 0.0F);
               C_37925375.m_77345436(var9, var9, 1.0F);
               drawCountAtOrigin(var3, var7, var8);
               C_37925375.m_23590488();
            }
         }

         C_23014920 var16 = HudStyle.font();
         boolean var17 = this.glow.getBoolean();

         for (Recovered_1f.Heap var19 : this.shown) {
            if (var19.hasTop) {
               int var20 = var19.genSecs;
               String var21;
               if (this.label.getBoolean()) {
                  var21 = (var20 >= 0 ? S.d("6cQ=", -683250260) + var20 + S.d("/5yTyTKo", -1933048757) : "")
                     + var19.stack.m_33380262()
                     + (!this.counter.getBoolean() && var19.count > 1 ? S.d("mVtD9Q==", -498579616) + var19.count : "");
               } else {
                  if (var20 < 0) {
                     continue;
                  }

                  var21 = S.d("7mc=", 1141858518) + var20 + S.d("GaXbdA==", 1988120198);
               }

               double var10 = Math.sqrt(var19.distSq());
               float var12 = (float)Math.max(0.6, Math.min(1.0, 8.0 / Math.max(var10, 0.001)));
               int var13 = var19.colour;
               int var14 = 19 + var16.m_09235706(var21) + 5;
               byte var15 = 14;
               C_37925375.m_55305366();
               C_37925375.m_36201038(var19.top[0], var19.top[1], 0.0F);
               C_37925375.m_77345436(var12, var12, 1.0F);
               this.drawLabelAtOrigin(var2, var16, var19.stack, var21, var14, var15, var13, var17);
               C_37925375.m_23590488();
            }
         }

         C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   private static void drawCountAtOrigin(C_23014920 var0, String var1, int var2) {
      outlined(var0, var1, -var0.m_09235706(var1) / 2.0F, -var0.f_30706543 / 2.0F + 0.5F, var2 != 0 ? var2 : -1);
   }

   private void drawLabelAtOrigin(Minecraft var1, C_23014920 var2, C_88708284 var3, String var4, int var5, int var6, int var7, boolean var8) {
      float var9 = -var5 / 2.0F;
      float var10 = -var6;
      HudStyle.card(var9, var10, var5, var6, 4.0F, 0.85F, var8);
      C_37925375.m_55305366();
      C_37925375.m_36201038(var9 + 3.0F, var10 + 1.0F, 0.0F);
      C_37925375.m_77345436(0.75F, 0.75F, 1.0F);
      HudStyle.beforeItems();
      C_14999373.m_28358909();
      var1.m_84598725().m_28591838(var3, 0, 0);
      C_14999373.m_94129982();
      HudStyle.afterItems();
      C_37925375.m_23590488();
      C_37925375.m_94088189();
      var2.m_27673420(var4, var9 + 4.0F + 12.0F + 3.0F, var10 + 3.5F, var7 != 0 ? var7 : HudStyle.text());
   }

   private static int generatorCountdown(Minecraft var0, Recovered_1f.Heap var1) {
      C_98888256 var2 = var1.stack.m_23235460();
      C_81592558 var3;
      if (var2 == C_97448347.f_74174800) {
         var3 = C_53524147.f_17806193;
      } else {
         if (var2 != C_97448347.f_23360342) {
            return -1;
         }

         var3 = C_53524147.f_28383203;
      }

      return blockAt(var0, var1.bx, var1.by - 1, var1.bz) != var3 && blockAt(var0, var1.bx, var1.by, var1.bz) != var3 ? -1 : Recovered_46.countdownFor(var2);
   }

   private static C_81592558 blockAt(Minecraft var0, int var1, int var2, int var3) {
      return var0.f_26407825.m_77852500(new C_32594356(var1, var2, var3)).m_41958956();
   }

   private static void outlined(C_23014920 var0, String var1, float var2, float var3, int var4) {
      for (int var5 = -1; var5 <= 1; var5++) {
         for (int var6 = -1; var6 <= 1; var6++) {
            if (var5 != 0 || var6 != 0) {
               var0.m_11445413(var1, var2 + var5 * 0.6F, var3 + var6 * 0.6F, -16777216, false);
            }
         }
      }

      var0.m_11445413(var1, var2, var3, var4 | 0xFF000000, false);
   }

   private static final class Heap {
      C_88708284 stack;
      int bx;
      int by;
      int bz;
      int count;
      int colour;
      double atX;
      double atY;
      double atZ;
      C_82690114 box;
      final float[] rect = new float[4];
      final float[] top = new float[2];
      boolean hasRect;
      boolean hasTop;
      int genSecs = -1;

      private Heap() {
      }

      void reset(C_88708284 var1, int var2, int var3, int var4) {
         this.stack = var1;
         this.bx = var2;
         this.by = var3;
         this.bz = var4;
         this.count = 0;
         this.box = null;
         this.hasRect = false;
         this.hasTop = false;
      }

      boolean holds(C_88708284 var1, int var2, int var3, int var4) {
         return var2 == this.bx && var3 == this.by && var4 == this.bz && var1.m_52048659(this.stack);
      }

      double distSq() {
         return this.atX * this.atX + this.atY * this.atY + this.atZ * this.atZ;
      }
   }
}
