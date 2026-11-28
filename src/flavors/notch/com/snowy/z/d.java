package com.snowy.z;

import com.snowy.Snowy;
import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderWorldLastEvent;
import com.snowy.core.event.RenderWorldOverlayEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.gui.Draw;
import com.snowy.gui.HudStyle;
import com.snowy.module.Mod;
import com.snowy.util.Bots;
import com.snowy.util.Friends;
import com.snowy.util.Teams;
import com.snowy.util.WorldDraw;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public final class d extends Mod {
   private final Property scale;
   private final Property distanceScale;
   private final Property range;
   private final Property health;
   private final Property healthBar;
   private final Property distance;
   private final Property face;
   private final Property armour;
   private final Property teammates;
   private final Property self;
   private final Property opacity;
   private final Property font;
   private final Property healthUnit;
   private final Property heartIcon;
   private final Property healthSide;
   private final Property background;
   private final Property backgroundStyle;
   private final Property rounding;
   private final Property glow;
   public static final String HEARTS = S.d("VvqvfBHUdb2hBd9LX2dZACz7lVQwIA==", 743354189);
   public static final String HP = S.d("myZllOxX/Ki1S/8CrZ4=", 1611173694);
   public static final String MINECRAFT = S.d("OnBZgcHT223aEIy6EjpoJC9z", -1569579575);
   public static final String THEME = S.d("3Dk/3Zy4niEGow==", -374651579);
   public static final String LEFT = S.d("17gqC150dCA=", 399520704);
   public static final String RIGHT = S.d("1+lDptCXNgFu0A==", -1001300288);
   private final List<d.Anchor> anchors = new ArrayList<>();
   private int anchorCount;
   private final double[] atTmp = new double[3];
   private final float[] screenTmp = new float[2];
   private final List<zx> gearTmp = new ArrayList<>();
   private static final Comparator<d.Anchor> FAR_FIRST = new Comparator<d.Anchor>() {
      public int compare(d.Anchor var1, d.Anchor var2) {
         return Double.compare(var2.dist, var1.dist);
      }
   };
   private static final float GEAR_SCALE = 0.75F;

   public d(Configuration var1) {
      super(
         var1,
         S.d("AtZSM8TgBq3v1NRw5Qjy5NjT", -1018098325),
         S.d("bvmTJmUKF4PTRil7", 1707824941),
         S.d(
            "HocoJh6p9QVLkJiFH5PDrK0lAf3X3pjV1Qzj9dD5nnCfMKSOiltwCfv1HnfgUr3mxnC+Xn2XkcpG6InB6wf3qWr9lqOyV0Kn0FzDHTXH0nThHcPhvwooeF50N8jLx+O6FyxOp1Q12Abl0PUHykNS189f",
            478438405
         )
      );
      this.scale = this.num(
         S.d("R3MQajSS", -792022718), S.d("SCvvtLN0diLVBQ==", 596668565), 100, 25, 200, S.d("6MQ=", 97794907), S.d("2XoWiA4diuQv2invdicEPuVO", 30996059)
      );
      this.distanceScale = this.bool(
         S.d("ke1f+EoM", -269708716),
         S.d("bbTwIvC/Mpmilg8wS9GKi+GVeZ3qgx6t0hIG6A==", -1370788685),
         true,
         S.d("hyNSlQ5y059Ebni/uigj1to1Tj5umI9Ol0EHlkHEkQ8JrSE2cOIyvQkzRRLQ+Yn1eMFISA==", 1416357127)
      );
      this.range = this.num(
         S.d("x+OdiP3k", 562223628),
         S.d("pcqOdU94MkEtkA==", 2052100033),
         96,
         16,
         256,
         S.d("aAR5fjkx2dYEi6+x3wU=", -2031737325),
         S.d("zz6CgjPV4ZySkibGO1RTuvhC8zqmCdXjB/RiHhc7NftqjceSQohIsvqbGxU=", -438324985)
      );
      this.font = this.mode(
         S.d("HgYJZNkQ", -1031173054),
         S.d("Dbt7n8Vvbj8=", 1910353314),
         S.d("ghiaoyS6F+3Op5vhZlLIeDAK", -1296293835),
         HudStyle.fonts(),
         S.d("x02p8xT7smJY9Nt0jg39hoJc", -1672422080)
      );
      this.background = this.bool(
         S.d("8OhcqHrc", 591034226),
         S.d("FnXoeBOIrdPEwK/mh+BgPezB5io=", 1482993202),
         true,
         S.d("0sDk+UVKmKFlG4f/lOINi6X/8B+mtFZBL3rnqDXZY1G6SdAHCzkfqOggDpdTndhCaYBUMGPKkto=", -1896605556)
      );
      this.backgroundStyle = this.mode(
         S.d("Eu+Bl85j", -836450796),
         S.d("AKzuToKmvk/VHs0x8RjqLrLN3QnZOTGsK30u6lj8bk8=", -317106751),
         S.d("AU916KcC+yNPuJ7QsGm/ZQN1", -242233766),
         new String[]{S.d("4HtHxxv0zUnmyYF7bSsBwOqj", -143636091), S.d("eXUc/nvCHOskYw==", -164165864)},
         S.d(
            "tOCdk8zMeRDy9Ude5cNRaKBwonEgEwBHT+oAXisLW0XOD8Kp4BQE6vE/ne9JcC9jk6h7M6lQoIoNh19gLEYykWuIRJoixZSTssjrrcsrEmwQLew6dX3nW9V98A2cgbe/uB0oWPbZqWsSJUMaDWk5K05I2SsDwpM6RoBXBFI30oDqVdPvFROg6oezEGa1ijuvYdvXrNr7GpNmdwcW+bn4mmVeiiZ6rMnxBmj23wp4/R3RmbrqRqL3I5I0usIXFv7y",
            -2121673310
         )
      );
      this.shownWhen(this.backgroundStyle, this.whenOn(this.background));
      this.opacity = this.num(
         S.d("SNXWL81e", 1345927047),
         S.d("ORa6ViGBubF3KYy78ck=", 1716607432),
         85,
         0,
         100,
         S.d("UtI=", 1279292170),
         S.d("BW7bCWIdLdU/ilvYezsKZrXy9ef/TYkNGOpv/YNZW5VDC2cGyb4=", -1923324733)
      );
      final Mod.Shown var2 = this.whenOn(this.background);
      final Mod.Shown var3 = this.whenMode(this.backgroundStyle, S.d("mtxViqmQLr3jkQ==", -371836221));
      this.shownWhen(this.opacity, new Mod.Shown() {
         @Override
         public boolean shown() {
            return var2.shown() && var3.shown();
         }
      });
      this.rounding = this.num(
         S.d("dtUreJxt", 1579318205),
         S.d("TKovpRO2us16WITMmBCq8w==", 597759745),
         55,
         0,
         100,
         S.d("foY=", -274578135),
         S.d("biycvmuXsswMIRxba+E305JSFAkjYfts4N37Sm/c75VMEcpPe/hQwfRX6qm+I9Z0n9vtaEbRMCf1AK6/9EtIzXSZRzuA5e/PUiw=", 519219459)
      );
      this.shownWhen(this.rounding, new Mod.Shown() {
         @Override
         public boolean shown() {
            return var2.shown() && var3.shown();
         }
      });
      this.glow = this.bool(
         S.d("LJ79CUnQ", -1658224303),
         S.d("j7E3urnRi8c=", -420823834),
         true,
         S.d("3PasmivjuXV5tmXtLjT1h5HiELu4k+dyi+ADnwpklPUuT+NpffcwIBnacJVle5ZPoO0=", 533418137)
      );
      var1.getCategory(this.cat).remove(S.d("sFhdTlf57wI0nw==", 1268309181));
      this.face = this.bool(
         S.d("MNuYXd7qXG8=", -1094850567), S.d("qSvAq3wLgA8=", -1972592350), true, S.d("gAwdPgjbdefeed/ug4iYETsh9NpQ9O1ATi7Qzx1BX10Saw==", 307367482)
      );
      this.health = this.bool(
         S.d("ZjLBkQn0lZo=", -348632898), S.d("TEGaC73seckumbzL", 741744886), true, S.d("MfWCFTL5emH341BmLO8/SodUpKx4G2bNj7sj/Jue6Rjp3d+gb08=", -422031464)
      );
      this.healthUnit = this.mode(
         S.d("1SaSNQCJ6eg=", 945880695),
         S.d("cmNtSkCj+3PTY73YgaZsKOTA", -1570398151),
         S.d("kJcWJZaxZ4VeuyZngiVl6xEkzSmksg==", 841652699),
         new String[]{S.d("/WFLjXnzJRl+xBGMTwq7KAgAAFQRow==", 1378016214), S.d("qptpO0tsysgD7dbsfUM=", -668581590)},
         S.d(
            "/Xonzka+fB5DicqcuoU9jkpuuo2tW4O+FxAoEzV5OjqdKwgwksxoroZKZSZNACu87aBl8RE/PJej3G12KiZTjU/3pvKgAR0Z0ml4bO3CrnKWGAT5I1IBpdnpLVcRtal7qgq8u4x7dsxEcdWO1jDuUI62FezSKUiWkIUwjxCissVeUR/WZmT3oH665ocKHXRURuE=",
            1659694114
         )
      );
      this.shownWhen(this.healthUnit, this.whenOn(this.health));
      this.heartIcon = this.bool(
         S.d("V/xbGqWI98Q=", 482494796),
         S.d("HDs/qnRn6fm4Aap/v7RJT34w7n8=", 793045126),
         true,
         S.d(
            "CKglMnXRrlytNg7rknLnt0XerQygl8ZbTfldeXBQz56C0p6SljwS2LA4oc1FDSVg84B6k+2LHHn1Fwr7sAs0eyG5c518K5c/CBMor8NUk8oktLTM3Ju4nvuNkRahzhndFqTIFSYd19O1w9efGdsaP4IbLoc=",
            1060698614
         )
      );
      this.shownWhen(this.heartIcon, this.whenOn(this.health));
      this.healthSide = this.mode(
         S.d("VqhZRM7aqqc=", 1029644732),
         S.d("DagYiCMGgoKWQfi41WZSGVjXcl/2xQ==", -827014137),
         S.d("se9oVVlpHgDcTQ==", -256953814),
         new String[]{S.d("CpHWJU3ntqM=", 2026247924), S.d("NYxemEMbCWvdXw==", -2083910031)},
         S.d("XXeNoFI0Dg1KHhcloVNy8Hsa8fN9ccnjZORaqzz5dFTUucRdXojNUuKiEiib1HlFa4g2ulMrpPiCTh8zQxn54qmfnaojKV38bNGkQzNKknWT6gml", 116006440)
      );
      this.shownWhen(this.healthSide, this.whenOn(this.health));
      this.healthBar = this.bool(
         S.d("WN/U60A7jAs=", 74486024),
         S.d("sl1R4D9b7+9uSO73Gg9KqfqpQ0M=", 1685085585),
         true,
         S.d("hXe9es3lMC+d4WX8c+gj566WN0hT6fTIFM/aHXic1kY33TYAH5yn6BIgAeHRq22Wjh4Sqg42on43+DMr", 1826794721)
      );
      this.distance = this.bool(
         S.d("McrVqxunrW0=", -1470030680),
         S.d("toE0ZAc2RDXXCAXFrvLrwA==", 1600497250),
         false,
         S.d("p3V2OvysmGMX6kKyjVIBE+/m5u2ENbenVO/JB4T4jVPc3SjZqdBiIFrC", -1825971787)
      );
      this.armour = this.bool(
         S.d("pR7LR4ZjHl4=", -1965607108),
         S.d("TP5TOFOi5o4T6fDw", -880248026),
         true,
         S.d("uoyKihnLUGq5Y8uBtpq2KlZWdWI/OJbMHv4P/kaaTStBvYYB9ki8LksjQoevoBGuzEhYCpIzLLHCdw2ivD3aYSkL", 1570351338)
      );
      this.teammates = this.bool(
         S.d("/6cLGDXftc4=", -620016856),
         S.d("LZE10WlrIObafvwIfLLjreWy", -696284460),
         true,
         S.d("7GHiIA1JT6DpCzcYrarh9SHSnuFJPsqdOKkfUMbgDwCiTD6uAjC/HEzrh+K8ofJE", 532695530)
      );
      this.self = this.bool(
         S.d("dOS3yif3DhQ=", -1534917516),
         S.d("xNY08OgelzBSnKoKL4YO7KgV", 1955564849),
         false,
         S.d("xzNAkjVf26gzTrTr1TUhbzBIciUpXU1m43e7Lb6pWg2NlvAO19URGp7eAku/TzALRL1Em2IPnitn+lPf", 1274523885)
      );
   }

   private boolean tagged(ave var1, wn var2) {
      if (var2 != var1.h) {
         if (var2.I || var2.ax > 0) {
            return false;
         } else if (var2.ax() && !Snowy.instance.getAntiInvis().enabledProp().getBoolean()) {
            return false;
         } else if (Bots.isBot(var1, var2)) {
            return false;
         } else {
            return !this.teammates.getBoolean() && Teams.isTeammate(var1, var2) ? false : var1.h.g(var2) <= this.range.getInt(96);
         }
      } else {
         return this.self.getBoolean() && var1.t.aB != 0 && !var2.I;
      }
   }

   @Override
   protected boolean hidesName(pr var1) {
      return var1 instanceof wn && this.tagged(ave.A(), (wn)var1);
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      this.anchorCount = 0;
      ave var2 = ave.A();
      if (this.on() && var2.f != null && var2.h != null) {
         WorldDraw.capture(var1);

         for (wn var4 : var2.f.j) {
            if (this.tagged(var2, var4)) {
               WorldDraw.atInto(var4, var1.partialTicks, this.atTmp);
               double var5 = var4.K + (var4.av() ? 0.35 : 0.55);
               if (WorldDraw.projectInto(this.atTmp[0], this.atTmp[1] + var5, this.atTmp[2], this.screenTmp)) {
                  if (this.anchorCount == this.anchors.size()) {
                     this.anchors.add(new d.Anchor());
                  }

                  d.Anchor var7 = this.anchors.get(this.anchorCount++);
                  var7.player = var4;
                  var7.sx = this.screenTmp[0];
                  var7.sy = this.screenTmp[1];
                  var7.dist = Math.sqrt(this.atTmp[0] * this.atTmp[0] + this.atTmp[1] * this.atTmp[1] + this.atTmp[2] * this.atTmp[2]);
               }
            }
         }

         Collections.sort(this.anchors.subList(0, this.anchorCount), FAR_FIRST);
      }
   }

   @SubscribeEvent(priority = -100)
   public void onOverlay(RenderWorldOverlayEvent var1) {
      ave var2 = ave.A();
      if (this.on() && this.anchorCount != 0) {
         avn var3 = HudStyle.font(this.font.getString());

         for (int var4 = 0; var4 < this.anchorCount; var4++) {
            d.Anchor var5 = this.anchors.get(var4);
            wn var6 = var5.player;
            double var7 = var5.dist;
            float var9 = (float)(10.0 / Math.max(var7, 0.001));
            float var10 = this.distanceScale.getBoolean() ? Math.max(0.25F, Math.min(1.0F, var9)) : Math.min(2.0F, Math.max(1.0F, var9));
            float var11 = var10 * this.scale.getInt(100) / 100.0F;
            bfl.E();
            bfl.b(var5.sx, var5.sy, 0.0F);
            bfl.a(var11, var11, 1.0F);
            this.drawTag(var2, var3, var6, var7);
            bfl.F();
         }

         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   private void drawTag(ave var1, avn var2, wn var3, double var4) {
      float var6 = this.opacity.getInt(85) / 100.0F;
      boolean var7 = this.glow.getBoolean();
      String var8 = HudStyle.displayName(var3);
      float var9 = var3.bn();
      float var10 = Math.max(0.0F, var3.bN());
      float var11 = var3.bu();
      boolean var12 = this.heartIcon.getBoolean();
      boolean var13 = S.d("Axd82Cwkr4BNQzgpVSAuSdD+T2I9OA==", 1803855909).equals(this.healthUnit.getString());
      String var14 = this.health.getBoolean() ? HudStyle.health(var9, var13) : null;
      String var15 = var14 != null && var10 > 0.0F ? S.d("2qE=", -952254227) + HudStyle.health(var10, var13) : null;
      String var16 = this.distance.getBoolean() ? Math.round(var4) + S.d("tbg=", -522128257) : null;
      int var17 = var2.a;
      int var18 = this.face.getBoolean() ? 10 : 0;
      int var19 = var2.a(var8);
      int var20 = var14 != null ? (var12 ? 9 : 0) + var2.a(var14) + (var15 != null ? var2.a(var15) : 0) : 0;
      int var21 = var16 != null ? var2.a(var16) : 0;
      boolean var22 = S.d("gWBgW6AXu4XWOQ==", -1172725545).equals(this.backgroundStyle.getString());
      int var23 = var22 ? 6 : 2;
      int var24 = var22 ? 5 : 4;
      int var25 = var23 + var18 + (var18 > 0 ? 4 : 0) + var19 + (var20 > 0 ? var24 + var20 : 0) + (var21 > 0 ? var24 + var21 : 0) + var23;
      int var26 = var22 ? Math.max(14, var17 + 6) : Math.max(var18, var17) + 2;
      int var27 = this.healthBar.getBoolean() ? var26 + 3 : var26;
      float var28 = -var25 / 2.0F;
      float var29 = -var27;
      if (this.background.getBoolean()) {
         if (!var22) {
            HudStyle.minecraft(var28, var29, var25, var27);
         } else if (var6 > 0.0F) {
            HudStyle.card(var28, var29, var25, var27, this.rounding.getInt(55) / 100.0F * (var27 / 2.0F), var6, var7);
         }
      }

      if (Friends.isFriend(var3)) {
         friendFrame(var28, var29, var25, var27, var22 ? this.rounding.getInt(55) / 100.0F * (var27 / 2.0F) : 0.0F);
      }

      float var30 = var28 + var23;
      float var31 = var29 + (var26 - var17) / 2.0F + 0.5F;
      if (var18 > 0) {
         drawFace(var1, var3, var30, var29 + (var26 - 10) / 2.0F);
         var30 += var18 + 4;
      }

      boolean var32 = S.d("iowGmdHADx8=", -1978442115).equals(this.healthSide.getString());
      int var33 = HudStyle.healthBlend(var11 <= 0.0F ? 0.0F : var9 / var11);
      if (var32 && var14 != null) {
         var30 = drawHealth(var2, var30, var31, var17, var14, var15, var12, var33);
         var30 += var24;
      }

      var2.a(var8, var30, var31, -1);
      var30 += var19;
      if (!var32 && var14 != null) {
         var30 += var24;
         var30 = drawHealth(var2, var30, var31, var17, var14, var15, var12, var33);
      }

      if (var16 != null) {
         var30 += var24;
         var2.a(var16, var30, var31, HudStyle.textDim());
      }

      if (this.healthBar.getBoolean()) {
         int var34 = var22 ? 4 : 2;
         HudStyle.healthBar(var28 + var34, var29 + var27 - 3.5F, var25 - 2 * var34, 1.5F, var9, var10, var11, 1.0F, var7);
      }

      if (this.armour.getBoolean()) {
         this.drawGear(var1, var3, var29 - 2.0F);
      }
   }

   private static void friendFrame(float var0, float var1, float var2, float var3, float var4) {
      int var5 = -11141291;
      if (var4 > 0.0F) {
         Draw.roundOutline(var0 - 1.0F, var1 - 1.0F, var2 + 2.0F, var3 + 2.0F, var4 + 1.0F, 1.0F, var5, null);
      } else {
         int var6 = Math.round(var0) - 1;
         int var7 = Math.round(var1) - 1;
         int var8 = Math.round(var0 + var2) + 1;
         int var9 = Math.round(var1 + var3) + 1;
         avp.a(var6, var7, var8, var7 + 1, var5);
         avp.a(var6, var9 - 1, var8, var9, var5);
         avp.a(var6, var7 + 1, var6 + 1, var9 - 1, var5);
         avp.a(var8 - 1, var7 + 1, var8, var9 - 1, var5);
      }
   }

   private static float drawHealth(avn var0, float var1, float var2, int var3, String var4, String var5, boolean var6, int var7) {
      var0.a(var4, var1, var2, var7);
      var1 += var0.a(var4);
      if (var5 != null) {
         var0.a(var5, var1, var2, -22016);
         var1 += var0.a(var5);
      }

      if (var6) {
         var1 += 2.0F;
         Draw.icon(S.d("r0qTYUOphLujJRCNFULh6a6+", -124722037), var1, var2 + (var3 - 7) / 2.0F - 0.5F, 7.0F, var5 != null ? -22016 : var7);
         var1 += 7.0F;
      }

      return var1;
   }

   private static void drawFace(ave var0, wn var1, float var2, float var3) {
      bdc var4 = var0.u().a(var1.aK());
      if (var4 != null) {
         var0.P().a(var4.g());
         bfl.l();
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         bfl.E();
         bfl.b(var2, var3, 0.0F);
         avp.a(0, 0, 8.0F, 8.0F, 8, 8, 10, 10, 64.0F, 64.0F);
         avp.a(0, 0, 40.0F, 8.0F, 8, 8, 10, 10, 64.0F, 64.0F);
         bfl.F();
      }
   }

   private void drawGear(ave var1, wn var2, float var3) {
      List var4 = this.gearTmp;
      var4.clear();
      if (var2.bA() != null) {
         var4.add(var2.bA());
      }

      for (int var5 = 3; var5 >= 0; var5--) {
         zx var6 = var2.bi.b[var5];
         if (var6 != null) {
            var4.add(var6);
         }
      }

      if (!var4.isEmpty()) {
         float var7 = -var4.size() * 16 * 0.75F / 2.0F;
         bfl.E();
         bfl.b(var7, var3 - 12.0F, 0.0F);
         bfl.a(0.75F, 0.75F, 1.0F);
         HudStyle.beforeItems();
         avc.c();

         for (int var8 = 0; var8 < var4.size(); var8++) {
            var1.ag().b((zx)var4.get(var8), var8 * 16, 0);
            var1.ag().a(var1.k, (zx)var4.get(var8), var8 * 16, 0);
         }

         avc.a();
         HudStyle.afterItems();
         bfl.l();
         bfl.F();
      }
   }

   private static final class Anchor {
      wn player;
      float sx;
      float sy;
      double dist;

      private Anchor() {
      }
   }
}
