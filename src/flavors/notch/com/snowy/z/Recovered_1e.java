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
         int var3 = Recovered_1e.worth(var1.stack.b()) - Recovered_1e.worth(var2.stack.b());
         return var3 != 0 ? var3 : Double.compare(var2.distSq(), var1.distSq());
      }
   };

   public Recovered_1e(Configuration var1) {
      super(
         var1,
         S.d("gK3m03NlzcXiIzJ2twAnQg==", -772700225),
         S.d("Ey7mhXbelmyUuLwI", -370169116),
         S.d("IO/Sb+Ot3KRlI/A2KrvMdlnKOSn1G5Ei2K0zFP0MMuyb3ythtfZ5K4dJk67moUN6pOYc56EHWMMmUG0uVPOxznH62wtzpQb2Uf0/2mpX", -76041941)
      );
      var1.getCategory(this.cat).remove(S.d("4abNPU7d", -397159599));
      this.outline = this.bool(
         S.d("if4sv2sP", -680597362), S.d("Yvmr/uQMQznLbl5zivg=", -1475111612), true, S.d("frfzhQNoNs/HoVziUygAwMEfd3YM+W8K", -1143187389)
      );
      this.fill = this.bool(S.d("vzOcq9hz", -650987376), S.d("qdQUDyR/yCw=", 1538319752), true, S.d("ecs01aNOji8bo/p7oPHkkqD8", 603228671));
      this.fillOpacity = this.num(
         S.d("h4IAiVNW", -760521823),
         S.d("2Ah1el44DhN1C23SHqiTyYSKL+9L0XCk", 1846485454),
         25,
         0,
         100,
         S.d("nfY=", -823672785),
         S.d("FhUKNiNrsYNZNW/ZWMqU7hgTjNQ55Q+Nzt0=", -715127140)
      );
      this.shownWhen(this.fillOpacity, this.whenOn(this.fill));
      this.counter = this.bool(
         S.d("r3bgmrAi", -311418027),
         S.d("CsPoUJDr9PGbRnsTGSU=", 439111250),
         true,
         S.d("T5Ao/zAxY5poD5xVFWq+9i+vOzsQr3DoxFryAURgfjHE91JdxLrcPthWaau1X6aK+HaNhkF6xZR4ZlNzXuk+nw==", 1939825296)
      );
      this.autoScale = this.bool(
         S.d("PhjVYYs1", 1600343512),
         S.d("iuopSYEJ6yqvNYF0GUNKAEA2AfM=", 1736160121),
         true,
         S.d("hEfDFFoUenlOVyTtehsWlR3QVygz8hW9sBag1T7Sr5PfNdry8mI=", 1499564429)
      );
      this.glow = this.bool(
         S.d("Oy9+A3rO", 1910567881), S.d("uDQsFDLM7zo=", 1119239132), true, S.d("YhF2pgCMktxxD9yFmmwKysdVh+twJkg4TwmoOrPWzyAXBGnQBCk=", -201867695)
      );
      var1.getCategory(this.cat).remove(S.d("4USzU040jiUqgQ==", 766852205));
      this.label = this.bool(
         S.d("WH7kpLXAdArpEg==", 1966780620),
         S.d("CmqHUsAJKJGBfQ==", 8563122),
         true,
         S.d("RtFKR8mULAunpwg0c6pbaRcURSH/I62RqIMUm71JZJynDgToo6eX2Iaa9vtU6rD4wOw7pykSUIfGKg==", -686410578)
      );
      this.resourcesOnly = this.bool(
         S.d("uDXaEaNnzyOX8A==", 143081458),
         S.d("pFPEO9hP2rkqzdA1f0GqWyrRyH8oY8g8QQ0tng==", 1919290721),
         false,
         S.d(
            "+UpCmtE+zi8T1zDMglUdpATyeuISZvCwiVAWrABIikW3bIufJtSOP5uWgmtX0NfwZQ258bHGAW/tUA/u+Wpk8SQZVUcxPwvEp/gW33/xKNoBppg8ckqRZ2FdPU9svkc/MIOfXZFZNWKUgBrLKnMEmClaaAYoNid1j8AJjw==",
            1803162613
         )
      );
      this.goldenApples = this.bool(
         S.d("jxmH2oOj3OleAA==", -1510016878),
         S.d("LPcPjJO9caCHDjqMVhaYPuQB3jI06/lhp2I=", -126532352),
         false,
         S.d("Nxu6+oBxsHGEWOfxep/Os69OMduMUjGu+vddRpEV6Zn4agv6K+RmlkLawJzp/HKFdo8dYA==", -163552911)
      );
      this.fireballs = this.bool(
         S.d("sieh0zWo/Q1Kdg==", 1712486600),
         S.d("Witb+s3ehZArGtQaFV76LKtC", 722703897),
         false,
         S.d("lvsDpg50KFYXN3EHUZuvjS0RxxUGostSPQWwp9f33EaoX2P8cq3jUD/q", -595761801)
      );
      this.pearls = this.bool(
         S.d("OEAYoXF77PxA4w==", 273327744),
         S.d("Mez87dC0Z1xs5h62", -1394695927),
         false,
         S.d("1Q1YdZ9PV4IWtVCPro2XpfArA3pDckmPwrieGFx2AKjzBMTvVO08FQRD2jHAJzbXmHNu0S9K", 1933256342)
      );
      this.range = this.num(
         S.d("Hh1Bd5QOqy1pQw==", -661638528),
         S.d("PnkGReqjEOGuJw==", 992545147),
         48,
         8,
         128,
         S.d("ThyvrD7scMPW8ZFNZG4=", -897234747),
         S.d("iYH5kNwLMWTA1RSEWQo9aBA8XRC9I2lzaaPcJcIvU4s6gRk2JibtIibZuX0=", -1620655620)
      );
   }

   private int colour(zw var1) {
      if (var1 == zy.ao && this.goldenApples.getBoolean()) {
         return -171;
      } else if (var1 == zy.bL && this.fireballs.getBoolean()) {
         return -43691;
      } else {
         return var1 == zy.bu && this.pearls.getBoolean() ? -43521 : resourceColour(var1);
      }
   }

   private static int resourceColour(zw var0) {
      if (var0 == zy.i) {
         return -11141121;
      } else if (var0 == zy.bO) {
         return -11141291;
      } else if (var0 == zy.k) {
         return -171;
      } else {
         return var0 == zy.j ? -1 : 0;
      }
   }

   private static int worth(zw var0) {
      if (var0 == zy.bO) {
         return 4;
      } else if (var0 == zy.i) {
         return 3;
      } else if (var0 == zy.k) {
         return 2;
      } else {
         return var0 == zy.j ? 1 : 0;
      }
   }

   private aug itemBox(Recovered_1e.Heap var1) {
      double var2 = Math.sqrt(var1.distSq());
      double var4 = 0.5 + 0.375 * ((Math.max(6.0, this.autoScale.getBoolean() ? var2 : 6.0) - 6.0) / 28.0);
      return new aug(var1.atX - var4 / 2.0, var1.atY, var1.atZ - var4 / 2.0, var1.atX + var4 / 2.0, var1.atY + var4, var1.atZ + var4 / 2.0);
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      this.shown.clear();
      this.heapCount = 0;
      ave var2 = ave.A();
      if (this.on() && var2.f != null && var2.h != null) {
         double var3 = this.range.getInt(48);
         float var5 = var1.partialTicks;

         for (pk var7 : var2.f.f) {
            if (var7 instanceof uz && !var7.I && var7.W >= 3 && !(var2.h.g(var7) > var3)) {
               zx var8 = ((uz)var7).l();
               if (var8 != null && var8.b > 0 && (!this.resourcesOnly.getBoolean() || this.colour(var8.b()) != 0)) {
                  int var9 = ns.c(var7.s);
                  int var10 = ns.c(var7.t);
                  int var11 = ns.c(var7.u);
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

                  var12.count = var12.count + var8.b;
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
                  int var26 = this.colour(var24.stack.b());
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
               aug var27 = var25.box;
               var25.hasRect = this.counter.getBoolean() && WorldDraw.projectBoxInto(var27, var25.rect);
               var25.genSecs = generatorCountdown(ave.A(), var25);
               var25.hasTop = (this.label.getBoolean() || var25.genSecs >= 0)
                  && WorldDraw.projectInto((var27.a + var27.d) / 2.0, var27.e + 0.12, (var27.c + var27.f) / 2.0, var25.top);
               if (var25.hasRect || var25.hasTop) {
                  this.shown.add(var25);
               }
            }
         }
      }
   }

   @SubscribeEvent
   public void onOverlay(RenderWorldOverlayEvent var1) {
      ave var2 = ave.A();
      if (this.on() && !this.shown.isEmpty()) {
         avn var3 = var2.k;

         for (Recovered_1e.Heap var5 : this.shown) {
            if (var5.hasRect) {
               float[] var6 = var5.rect;
               String var7 = String.valueOf(var5.count);
               int var8 = var5.colour;
               float var9 = Math.max(0.6F, (var6[3] - var6[1]) * 0.7F / var3.a);
               bfl.E();
               bfl.b((var6[0] + var6[2]) / 2.0F, (var6[1] + var6[3]) / 2.0F, 0.0F);
               bfl.a(var9, var9, 1.0F);
               drawCountAtOrigin(var3, var7, var8);
               bfl.F();
            }
         }

         avn var16 = HudStyle.font();
         boolean var17 = this.glow.getBoolean();

         for (Recovered_1e.Heap var19 : this.shown) {
            if (var19.hasTop) {
               int var20 = var19.genSecs;
               String var21;
               if (this.label.getBoolean()) {
                  var21 = (var20 >= 0 ? S.d("+88=", -922430422) + var20 + S.d("nwwejnjx", 1306743987) : "")
                     + var19.stack.q()
                     + (!this.counter.getBoolean() && var19.count > 1 ? S.d("jV2x3w==", -484582675) + var19.count : "");
               } else {
                  if (var20 < 0) {
                     continue;
                  }

                  var21 = S.d("Aco=", -308206977) + var20 + S.d("mIbeLg==", 1047989812);
               }

               double var10 = Math.sqrt(var19.distSq());
               float var12 = (float)Math.max(0.6, Math.min(1.0, 8.0 / Math.max(var10, 0.001)));
               int var13 = var19.colour;
               int var14 = 19 + var16.a(var21) + 5;
               byte var15 = 14;
               bfl.E();
               bfl.b(var19.top[0], var19.top[1], 0.0F);
               bfl.a(var12, var12, 1.0F);
               this.drawLabelAtOrigin(var2, var16, var19.stack, var21, var14, var15, var13, var17);
               bfl.F();
            }
         }

         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   private static void drawCountAtOrigin(avn var0, String var1, int var2) {
      outlined(var0, var1, -var0.a(var1) / 2.0F, -var0.a / 2.0F + 0.5F, var2 != 0 ? var2 : -1);
   }

   private void drawLabelAtOrigin(ave var1, avn var2, zx var3, String var4, int var5, int var6, int var7, boolean var8) {
      float var9 = -var5 / 2.0F;
      float var10 = -var6;
      HudStyle.card(var9, var10, var5, var6, 4.0F, 0.85F, var8);
      bfl.E();
      bfl.b(var9 + 3.0F, var10 + 1.0F, 0.0F);
      bfl.a(0.75F, 0.75F, 1.0F);
      HudStyle.beforeItems();
      avc.c();
      var1.ag().b(var3, 0, 0);
      avc.a();
      HudStyle.afterItems();
      bfl.F();
      bfl.l();
      var2.a(var4, var9 + 4.0F + 12.0F + 3.0F, var10 + 3.5F, var7 != 0 ? var7 : HudStyle.text());
   }

   private static int generatorCountdown(ave var0, Recovered_1e.Heap var1) {
      zw var2 = var1.stack.b();
      afh var3;
      if (var2 == zy.i) {
         var3 = afi.ah;
      } else {
         if (var2 != zy.bO) {
            return -1;
         }

         var3 = afi.bT;
      }

      return blockAt(var0, var1.bx, var1.by - 1, var1.bz) != var3 && blockAt(var0, var1.bx, var1.by, var1.bz) != var3 ? -1 : Recovered_46.countdownFor(var2);
   }

   private static afh blockAt(ave var0, int var1, int var2, int var3) {
      return var0.f.p(new cj(var1, var2, var3)).c();
   }

   private static void outlined(avn var0, String var1, float var2, float var3, int var4) {
      for (int var5 = -1; var5 <= 1; var5++) {
         for (int var6 = -1; var6 <= 1; var6++) {
            if (var5 != 0 || var6 != 0) {
               var0.a(var1, var2 + var5 * 0.6F, var3 + var6 * 0.6F, -16777216, false);
            }
         }
      }

      var0.a(var1, var2, var3, var4 | 0xFF000000, false);
   }

   private static final class Heap {
      zx stack;
      int bx;
      int by;
      int bz;
      int count;
      int colour;
      double atX;
      double atY;
      double atZ;
      aug box;
      final float[] rect = new float[4];
      final float[] top = new float[2];
      boolean hasRect;
      boolean hasTop;
      int genSecs = -1;

      private Heap() {
      }

      void reset(zx var1, int var2, int var3, int var4) {
         this.stack = var1;
         this.bx = var2;
         this.by = var3;
         this.bz = var4;
         this.count = 0;
         this.box = null;
         this.hasRect = false;
         this.hasTop = false;
      }

      boolean holds(zx var1, int var2, int var3, int var4) {
         return var2 == this.bx && var3 == this.by && var4 == this.bz && var1.a(this.stack);
      }

      double distSq() {
         return this.atX * this.atX + this.atY * this.atY + this.atZ * this.atZ;
      }
   }
}
