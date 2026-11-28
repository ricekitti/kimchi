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
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_14999373;
import net.minecraft.unmapped.C_23014920;
import net.minecraft.unmapped.C_29058632;
import net.minecraft.unmapped.C_37925375;
import net.minecraft.unmapped.C_40996800;
import net.minecraft.unmapped.C_74425583;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_97147141;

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
   public static final String HEARTS = S.d("+ti/JbnBPySvNe2mVjsmXbqXPzdK5Q==", 598544474);
   public static final String HP = S.d("S+IoDAL+Ejg5+Guohws=", 1291046961);
   public static final String MINECRAFT = S.d("UlF3Xhdudtnjc2HVD8wuLX4t", -1455303481);
   public static final String THEME = S.d("ktYdVlnXiyCfsw==", -864974604);
   public static final String LEFT = S.d("6p0pjWAeZFE=", -1550464148);
   public static final String RIGHT = S.d("WmXXdAMNcCOX1g==", 2033513533);
   private final List<d.Anchor> anchors = new ArrayList<>();
   private int anchorCount;
   private final double[] atTmp = new double[3];
   private final float[] screenTmp = new float[2];
   private final List<C_88708284> gearTmp = new ArrayList<>();
   private static final Comparator<d.Anchor> FAR_FIRST = new Comparator<d.Anchor>() {
      public int compare(d.Anchor var1, d.Anchor var2) {
         return Double.compare(var2.dist, var1.dist);
      }
   };
   private static final float GEAR_SCALE = 0.75F;

   public d(Configuration var1) {
      super(
         var1,
         S.d("CD8L+xji21F9xh4UL0Kf/nWg", 1803570932),
         S.d("8shhnKUf0mXMlxr3", -1044640003),
         S.d(
            "dY9ZpiQkdgr83O3+aDI0Jn+6Bzj/eP3qJb6+kUjR025cGlk/Jt2TitXwmn40BKKC2D05eqT5HVLgo9gzV4WFJ+/w9F6u9W4Cu0TC9Cu9HLMvlR8FMH31R5AV8iqSyH68wY0vywl6A8z9cCKWIR2JAYiD",
            -372519907
         )
      );
      this.scale = this.num(
         S.d("AioBq+X5", 637962978), S.d("+99oeAv5vgCSDA==", -504318610), 100, 25, 200, S.d("72w=", 1119427753), S.d("4iQ7tv/H6nJ4iHHQLnadnp3/", -961314474)
      );
      this.distanceScale = this.bool(
         S.d("Ab7XPh9P", -1218295846),
         S.d("YTPOaccz8psKPVO21Ecs+E/2alCagtuzRhGw+g==", -214364584),
         true,
         S.d("zyOs1KVB7PG2ii6YMTydEiJYhY21cSaDqln+74sV5hMpiL3UGkpJOSnXFtoVDr6xZro5/A==", -1117623280)
      );
      this.range = this.num(
         S.d("9nbctBF1", -1894046127),
         S.d("4QFGtS+2FMfjSw==", -178158532),
         96,
         16,
         256,
         S.d("Klsnxh7wrXuilEOhdqY=", 2135892760),
         S.d("02wrduZkcUfrXbbPxWwvlR/6FkB3/sVxRxcNOrSozS4AJCkOdsiolrHFKc4=", 1614745285)
      );
      this.font = this.mode(
         S.d("8o82SZWR", -471221599),
         S.d("524UuDwVXxs=", 1284877728),
         S.d("R4mXG0pgX4NvTxXp5NtzOg2L", -2071787257),
         HudStyle.fonts(),
         S.d("Xm2wErIqbxf/PNvDWw9xM2Az", -152799090)
      );
      this.background = this.bool(
         S.d("OzR9+Igq", 1780422955),
         S.d("3e6O3EbyG4OK0m4iHvqNwZgSDH0=", 8681765),
         true,
         S.d("Lpf8AgE+Yz1n7yc2DkITg1VjL+9AG/7rbPYtcyyWgNGfzB7gjMsHOPOreeEHo+lrhU2VGD8wr+U=", -1145044800)
      );
      this.backgroundStyle = this.mode(
         S.d("UOjE8UkC", -2065914025),
         S.d("C5Cx2Ywfd0tg8g/DGGdKF4Vi5r+5xiD4CNC0bc1esIM=", -207080693),
         S.d("uCMsZM0Ygmu7yAxYXr0pDW1F", 1025363588),
         new String[]{S.d("zkJlrh7slcvaLxy8qhVa+qKU", 124093850), S.d("3PTXsf5S77CkUA==", 1102206568)},
         S.d(
            "fzCVtk0qMhOZJ8qWoq6kQbx9I+kN3HHfAQyozdOvTQpMZsHx2my1oow/6FJpRu1ZG9e1qJRg67phPPBY9J3Lm7DKW028qp6L5c7RZ4kRA5MBARGJ38i+ft98ypmCQIw46ZAUURG+hVWIefblK/3cZSnv/am0y6+4b/We0QmFZMIwx0rd9zUpXUbIWCmnXlBndN2+XOw06ke6W8oz2ux3jT3LXKfy6DVmAykFwWlM4jb+0umcJ40i+8L1h7GCsivH",
            310482103
         )
      );
      this.shownWhen(this.backgroundStyle, this.whenOn(this.background));
      this.opacity = this.num(
         S.d("xwK119+F", -1254305695),
         S.d("EffUoTDEYgRKnwX+qvY=", 1663258994),
         85,
         0,
         100,
         S.d("37c=", -709840678),
         S.d("q1J4z+e0ObFR49SPWgNEXGLh2qMZ1mK8sk2F+AaoGWMp0hrcJMw=", 1268423013)
      );
      final Mod.Shown var2 = this.whenOn(this.background);
      final Mod.Shown var3 = this.whenMode(this.backgroundStyle, S.d("NO1reoxV7hQMXQ==", -2050976284));
      this.shownWhen(this.opacity, new Mod.Shown() {
         @Override
         public boolean shown() {
            return var2.shown() && var3.shown();
         }
      });
      this.rounding = this.num(
         S.d("Mg7bwvq2", 950753453),
         S.d("QlO8BhtQuc4lVfXYP1qpSA==", 499595079),
         55,
         0,
         100,
         S.d("EAM=", 422441130),
         S.d("NaFnGO0IQn4/A3WBH3nKGofuYZkJB1ZH05+Fa5Z7FSveDMo26qhbDkcaEk/quE/89MIM0usvgG4lBJjVyRXXEg15hnsIFoXlSOo=", 679373192)
      );
      this.shownWhen(this.rounding, new Mod.Shown() {
         @Override
         public boolean shown() {
            return var2.shown() && var3.shown();
         }
      });
      this.glow = this.bool(
         S.d("B5g/CkuD", 951648892),
         S.d("OjSNpWIMnN0=", -421933888),
         true,
         S.d("xkJ56fQ40IaOZgolrc4anFQ497dr38G7naU4CNfki8lmKBtLbZHyEH+cA03p7kKMrXc=", 543840867)
      );
      var1.getCategory(this.cat).remove(S.d("qrA2eEaHwDuoEQ==", -736583374));
      this.face = this.bool(
         S.d("5OwccGeqF54=", -1172496030), S.d("/XsAf+gVjTE=", -1194320125), true, S.d("8721wQpSaiAfi2OSLwOGAqAl58IJT4TC4yWBv7dpNkKLew==", -1500463912)
      );
      this.health = this.bool(
         S.d("PEA976eW+kY=", 48391045), S.d("hrrRjo0uyyJ3ZKR2", -1921880077), true, S.d("7FUifc1C7jmKsCSDhUrEFJSI48MHgasXb5lhWUvI3KnwlUHFspA=", 523689453)
      );
      this.healthUnit = this.mode(
         S.d("lrDeNxwFK8I=", 207288605),
         S.d("AMUumOpjQNti5dI35ztkdchI", -458625420),
         S.d("KPifGJOdxvu2vEQnqvGeJt+oDHWdGA==", -1810459171),
         new String[]{S.d("zyMqA8uDdtWepzo9gkA092R8iMWyHA==", -1015515603), S.d("VbXuLi1vbNn+F7p53RA=", 634462651)},
         S.d(
            "1RhxyWC9Cssm9AkC0rKBHjhygsCyjxdTjhYdhvi6AoxM7y5pNlUWI105ExzGMsOKd04WYSW25JNw1wWJdfpNVuefnJMSqp6MM5khse8lNaJScLxH9p229JTdBesVue/xT+Vtz/hznSDxJ88BV0a6qvE3ELHZH3Mu73rvn10IFVY6/V7v2uf+Cz3A0hUDsPT7+ME=",
            -355978472
         )
      );
      this.shownWhen(this.healthUnit, this.whenOn(this.health));
      this.heartIcon = this.bool(
         S.d("k0SX/i5S5+E=", -398460628),
         S.d("uL5lWZGf9mZ8203TPYOaJaDR9pQ=", -86359238),
         true,
         S.d(
            "AM9JegeVWt6cNleAd5guFBeuDyuRYaX4Z0aD0emVEqmS9kLv3HeDV2tQUo1QeLfIP72htUkisjY8llRaWCUfN63tGEI6wSrMD+DiFcnF2hmuVBCnJIiDxGQmX+73OjSxJiPrRlyOzcrhHiS3NW5gJdw+n0U=",
            -823593072
         )
      );
      this.shownWhen(this.heartIcon, this.whenOn(this.health));
      this.healthSide = this.mode(
         S.d("87jQPOu7JYw=", 879614659),
         S.d("ZG8SO5fHf7JlWKeQgI/taoVWRxBifA==", 852025289),
         S.d("IUsqPR+fP7koHg==", 734424198),
         new String[]{S.d("9LYq3nVMSD4=", 1822806259), S.d("eo3NyO5X0ZFibA==", -2146236076)},
         S.d("3vx6EMQTMpXfhboLOuaOHARdD2ZkYZrv+0dRlEFVbSoqCndKN3K38+VHbbARRbWHHiEbpJhE+TnskFujoQcKlRIdD7yoBgSwUT+8lG+sqouk0Ic/", -573790909)
      );
      this.shownWhen(this.healthSide, this.whenOn(this.health));
      this.healthBar = this.bool(
         S.d("PdJSgzmMGRs=", 565830131),
         S.d("N41TyJARxw0VX6IzPKVGvIKiokQ=", -852668645),
         true,
         S.d("hsF4CR8QtPgA1AanOQvV3BKcnTS+46mfPzalYrrxWYFmlZmPd82+0rVby5vVMyUl8SifiFNdVfCDH7pi", 527462604)
      );
      this.distance = this.bool(
         S.d("/3BR0juSw40=", 565971153),
         S.d("HqnEtGIPmMMTkCHnWvzthw==", 1085352838),
         false,
         S.d("X8cAJKFZmPoLpetESGhX6+XRaN9mo3RlZPQq5kp9+CYY2tJtDcMFMwC7", 1638368705)
      );
      this.armour = this.bool(
         S.d("AEwHr2xt/2A=", -1027765727),
         S.d("UDnFFETogMr8y7jG", -1319512169),
         true,
         S.d("NY64lqwXbcoWirZAIr8H8S7E6fRNNtipOeqR3dyBetkdEK3/wsx84nhjLUtEweWu0R0VjNlB2AYEZGn5wAzPq9+k", -1352269734)
      );
      this.teammates = this.bool(
         S.d("G9cSFfNfWLg=", 1359444226),
         S.d("fxGLgUnR1+WKnnhHcDZLgvT5", 1599670098),
         true,
         S.d("PLcABk8fjeUr8+vFjrzxYavSvvbezrdfuzlNjWKbzKBnru2Vnk/4PpePRwgtkMPe", -933136600)
      );
      this.self = this.bool(
         S.d("QdMajreFqRY=", 1583012054),
         S.d("dO+MD/La/6TcyGjZIfVUxxS0", -1119677046),
         false,
         S.d("5ZsJHth72BP5Sq3C2qVWfWL1NUUv/qHbmY6CgmNnjdeCA9zxEggPLttNbDSqtZahlNsldHcMbKng63lI", -356658501)
      );
   }

   private boolean tagged(Minecraft var1, C_40996800 var2) {
      if (var2 != var1.f_28396371) {
         if (var2.f_42219270 || var2.f_74213954 > 0) {
            return false;
         } else if (var2.m_69151229() && !Snowy.instance.getAntiInvis().enabledProp().getBoolean()) {
            return false;
         } else if (Bots.isBot(var1, var2)) {
            return false;
         } else {
            return !this.teammates.getBoolean() && Teams.isTeammate(var1, var2) ? false : var1.f_28396371.m_22973163(var2) <= this.range.getInt(96);
         }
      } else {
         return this.self.getBoolean() && var1.f_58088711.f_33865429 != 0 && !var2.f_42219270;
      }
   }

   @Override
   protected boolean hidesName(C_74425583 var1) {
      return var1 instanceof C_40996800 && this.tagged(Minecraft.m_20213497(), (C_40996800)var1);
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      this.anchorCount = 0;
      Minecraft var2 = Minecraft.m_20213497();
      if (this.on() && var2.f_26407825 != null && var2.f_28396371 != null) {
         WorldDraw.capture(var1);

         for (C_40996800 var4 : var2.f_26407825.f_51003174) {
            if (this.tagged(var2, var4)) {
               WorldDraw.atInto(var4, var1.partialTicks, this.atTmp);
               double var5 = var4.f_80245663 + (var4.m_40164672() ? 0.35 : 0.55);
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
      Minecraft var2 = Minecraft.m_20213497();
      if (this.on() && this.anchorCount != 0) {
         C_23014920 var3 = HudStyle.font(this.font.getString());

         for (int var4 = 0; var4 < this.anchorCount; var4++) {
            d.Anchor var5 = this.anchors.get(var4);
            C_40996800 var6 = var5.player;
            double var7 = var5.dist;
            float var9 = (float)(10.0 / Math.max(var7, 0.001));
            float var10 = this.distanceScale.getBoolean() ? Math.max(0.25F, Math.min(1.0F, var9)) : Math.min(2.0F, Math.max(1.0F, var9));
            float var11 = var10 * this.scale.getInt(100) / 100.0F;
            C_37925375.m_55305366();
            C_37925375.m_36201038(var5.sx, var5.sy, 0.0F);
            C_37925375.m_77345436(var11, var11, 1.0F);
            this.drawTag(var2, var3, var6, var7);
            C_37925375.m_23590488();
         }

         C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   private void drawTag(Minecraft var1, C_23014920 var2, C_40996800 var3, double var4) {
      float var6 = this.opacity.getInt(85) / 100.0F;
      boolean var7 = this.glow.getBoolean();
      String var8 = HudStyle.displayName(var3);
      float var9 = var3.m_09697920();
      float var10 = Math.max(0.0F, var3.m_25185826());
      float var11 = var3.m_42484344();
      boolean var12 = this.heartIcon.getBoolean();
      boolean var13 = S.d("5MxuVhObLUO7XIAT4DvokFZUavtBOg==", 481104971).equals(this.healthUnit.getString());
      String var14 = this.health.getBoolean() ? HudStyle.health(var9, var13) : null;
      String var15 = var14 != null && var10 > 0.0F ? S.d("p/o=", 399568930) + HudStyle.health(var10, var13) : null;
      String var16 = this.distance.getBoolean() ? Math.round(var4) + S.d("qus=", -2091907345) : null;
      int var17 = var2.f_30706543;
      int var18 = this.face.getBoolean() ? 10 : 0;
      int var19 = var2.m_09235706(var8);
      int var20 = var14 != null ? (var12 ? 9 : 0) + var2.m_09235706(var14) + (var15 != null ? var2.m_09235706(var15) : 0) : 0;
      int var21 = var16 != null ? var2.m_09235706(var16) : 0;
      boolean var22 = S.d("yICTNf9Bjtw4Vg==", -1644679254).equals(this.backgroundStyle.getString());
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

      boolean var32 = S.d("id1+/Jz7HbA=", 852064770).equals(this.healthSide.getString());
      int var33 = HudStyle.healthBlend(var11 <= 0.0F ? 0.0F : var9 / var11);
      if (var32 && var14 != null) {
         var30 = drawHealth(var2, var30, var31, var17, var14, var15, var12, var33);
         var30 += var24;
      }

      var2.m_27673420(var8, var30, var31, -1);
      var30 += var19;
      if (!var32 && var14 != null) {
         var30 += var24;
         var30 = drawHealth(var2, var30, var31, var17, var14, var15, var12, var33);
      }

      if (var16 != null) {
         var30 += var24;
         var2.m_27673420(var16, var30, var31, HudStyle.textDim());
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
         C_29058632.m_57734177(var6, var7, var8, var7 + 1, var5);
         C_29058632.m_57734177(var6, var9 - 1, var8, var9, var5);
         C_29058632.m_57734177(var6, var7 + 1, var6 + 1, var9 - 1, var5);
         C_29058632.m_57734177(var8 - 1, var7 + 1, var8, var9 - 1, var5);
      }
   }

   private static float drawHealth(C_23014920 var0, float var1, float var2, int var3, String var4, String var5, boolean var6, int var7) {
      var0.m_27673420(var4, var1, var2, var7);
      var1 += var0.m_09235706(var4);
      if (var5 != null) {
         var0.m_27673420(var5, var1, var2, -22016);
         var1 += var0.m_09235706(var5);
      }

      if (var6) {
         var1 += 2.0F;
         Draw.icon(S.d("JPW1VSbkOxNmztXrVcHOz6nP", 93874390), var1, var2 + (var3 - 7) / 2.0F - 0.5F, 7.0F, var5 != null ? -22016 : var7);
         var1 += 7.0F;
      }

      return var1;
   }

   private static void drawFace(Minecraft var0, C_40996800 var1, float var2, float var3) {
      C_97147141 var4 = var0.m_55181026().m_00890679(var1.m_90846921());
      if (var4 != null) {
         var0.m_65924382().m_69671809(var4.m_29959732());
         C_37925375.m_94088189();
         C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
         C_37925375.m_55305366();
         C_37925375.m_36201038(var2, var3, 0.0F);
         C_29058632.m_83816474(0, 0, 8.0F, 8.0F, 8, 8, 10, 10, 64.0F, 64.0F);
         C_29058632.m_83816474(0, 0, 40.0F, 8.0F, 8, 8, 10, 10, 64.0F, 64.0F);
         C_37925375.m_23590488();
      }
   }

   private void drawGear(Minecraft var1, C_40996800 var2, float var3) {
      List var4 = this.gearTmp;
      var4.clear();
      if (var2.m_68650840() != null) {
         var4.add(var2.m_68650840());
      }

      for (int var5 = 3; var5 >= 0; var5--) {
         C_88708284 var6 = var2.f_29439708.f_52412003[var5];
         if (var6 != null) {
            var4.add(var6);
         }
      }

      if (!var4.isEmpty()) {
         float var7 = -var4.size() * 16 * 0.75F / 2.0F;
         C_37925375.m_55305366();
         C_37925375.m_36201038(var7, var3 - 12.0F, 0.0F);
         C_37925375.m_77345436(0.75F, 0.75F, 1.0F);
         HudStyle.beforeItems();
         C_14999373.m_28358909();

         for (int var8 = 0; var8 < var4.size(); var8++) {
            var1.m_84598725().m_28591838((C_88708284)var4.get(var8), var8 * 16, 0);
            var1.m_84598725().m_87954625(var1.f_21497584, (C_88708284)var4.get(var8), var8 * 16, 0);
         }

         C_14999373.m_94129982();
         HudStyle.afterItems();
         C_37925375.m_94088189();
         C_37925375.m_23590488();
      }
   }

   private static final class Anchor {
      C_40996800 player;
      float sx;
      float sy;
      double dist;

      private Anchor() {
      }
   }
}
