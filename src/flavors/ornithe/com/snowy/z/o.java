package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderWorldLastEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_05003382;
import net.minecraft.unmapped.C_23014920;
import net.minecraft.unmapped.C_24654288;
import net.minecraft.unmapped.C_28786548;
import net.minecraft.unmapped.C_29057998;
import net.minecraft.unmapped.C_29058632;
import net.minecraft.unmapped.C_31247841;
import net.minecraft.unmapped.C_32232284;
import net.minecraft.unmapped.C_32594356;
import net.minecraft.unmapped.C_32974152;
import net.minecraft.unmapped.C_34253829;
import net.minecraft.unmapped.C_37925375;
import net.minecraft.unmapped.C_42232651;
import net.minecraft.unmapped.C_45510667;
import net.minecraft.unmapped.C_54839583;
import net.minecraft.unmapped.C_55297509;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_74425583;
import net.minecraft.unmapped.C_75579916;
import net.minecraft.unmapped.C_76154632;
import net.minecraft.unmapped.C_82690114;
import net.minecraft.unmapped.C_87686542;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_89604096;
import net.minecraft.unmapped.C_90250117;
import net.minecraft.unmapped.C_90362304;
import net.minecraft.unmapped.C_92086655;
import net.minecraft.unmapped.C_93396801;
import net.minecraft.unmapped.C_94584382;
import net.minecraft.unmapped.C_96603444;
import net.minecraft.unmapped.C_98888256;
import net.minecraft.unmapped.C_24654288.C_25850426;
import net.minecraft.unmapped.C_28786548.C_08529626;
import org.lwjgl.opengl.GL11;

public final class o {
   public static final String CAT = S.d("CUd3ECrHrdTpGr+/8ALJRFZ2ZiSGRh0s", -1939024201);
   private static final int HIT_NONE = 0;
   private static final int HIT_ENTITY = 1;
   private static final int HIT_WALL = 2;
   private static final int HIT_GROUND = 3;
   private static final int FIREBALL = 0;
   private static final int PEARL = 1;
   private static final int ARROW = 2;
   private static final int EGG = 3;
   private static final int SNOWBALL = 4;
   private static final int POTION = 5;
   private static final int[] KIND_COLOURS = new int[]{-38339, -4956929, -1, -1, -1, -37930};
   private static final double ENTITY_EXPANSION = 0.3;
   private final Property enabled;
   private final Property fireballs;
   private final Property pearls;
   private final Property arrows;
   private final Property eggs;
   private final Property snowballs;
   private final Property thickness;
   private final Property entityLanding;
   private final Property wallLanding;
   private final Property groundLanding;
   private final Property landingPoint;
   private final Property collisionTimer;
   private final Property pathOpacity;
   private final Property explosion;
   private final Property explosionSize;
   private final Property explosionOpacity;
   private final Property heldItem;
   private final Map<C_42232651, o.Path> paths = new IdentityHashMap<>();
   private o.Path heldPath;
   private boolean heldKnown;
   private long heldAt;
   private float heldYaw;
   private float heldPitch;
   private double heldX;
   private double heldY;
   private double heldZ;
   private C_88708284 heldStack;
   private int heldUse;

   public o(Configuration var1) {
      this.enabled = var1.get(
         S.d("Jng2xo6N263JwBspihItW/PWLrHN23ql", -440861124),
         S.d("L2DkelR1Fslc2KoyZ2c=", 914629164),
         false,
         S.d("BZl3S1yaGM5FeshGd+TOA6tumuCIvsK7EaXimEmcJnEURep8pnZX+6UTIG2A7T8DQLCGJRa2UvqmZ+CXntWbKJsFc77cj1te7U0mJ71RSUFKBECRA0iJa3mLC1jjLQ==", 111560695)
      );
      this.fireballs = var1.get(
         S.d("ogZ5oGLFpjYi9hajOTEmaPHPbtu+hvqP", -1179730258),
         S.d("EKoO6+R/A69iXPgdgOchNydigIPEMKTv6JLPIph1Gvo=", -174098679),
         true,
         S.d("7uSdD8ynug7J5jue7RKuX0PqTLaAhqNp1SGHw5rETjM=", 515354207)
      );
      this.pearls = var1.get(
         S.d("rZHfzqXd6fl/LaVvNWn6UoOUooLY+IdS", 1148759233),
         S.d("F9bilJXLagftkRnprizAhz7YIyKgFCo7yBe2R8jrIzMKIE5cOu8=", 772370980),
         true,
         S.d("CkBU8P84Iq++hfMajq9ZunvAsLi+h9g+c/o2jkKJnbvCyR9C9Sc=", 541170656)
      );
      this.arrows = var1.get(
         S.d("l7tsx5XT4i/gh9umODILarWBfCbkB8Xt", 1159859006),
         S.d("slIomfVCoZNqhZCInN6+DBeywI7Q/DJ+Ntk=", 1156094025),
         true,
         S.d("fdUGquay8GPMcIstARjHRqnpEvtAqHbSSc8=", -1209653775)
      );
      this.eggs = var1.get(
         S.d("TVZf3eKOHIsqIp+09MVlsNh1AlzeP4Ms", 1062522228),
         S.d("SFwYAIBqH9W2p8iPYPbd7QOFNbm82w==", -1227596337),
         true,
         S.d("ZGLMiP8cKUJ+n+TTLLY3I+U1zLpc2g==", 1698903897)
      );
      this.snowballs = var1.get(
         S.d("q7qfB1DPv320qLrmZFno9viKdYUw4XE7", -771567089),
         S.d("bsRkmZWXEv6Lt9RbkicJE7J1rCLzA/kNeLqJQ5Iw1n8=", 1409140141),
         true,
         S.d("FkPDgdd1lhSffzUT/KavQtQXia4RL1snM9pYrYmM8QI=", 555268057)
      );

      for (String var5 : new String[]{
         S.d("cc6wEQlxv358q9D1bAaW+1R9", -1181395032),
         S.d("v7rD8F7LeBy9Mg==", 678297966),
         S.d("vu+aV2X/vwZ1rqO2EiI/18PRN9S5ZvZm/0KELQ==", -1365537109),
         S.d("xlg4jqtdS7H63PTRwOS3BbCn23OXzYQvUP/TAw==", 1283120278),
         S.d("PC3fFhIlE/DXr4XzYpZiNk2y/1V1uUT5", -1106190209),
         S.d("Ed4mlGr0MFQ0LILjWWK5M2jXwV8x6V3h/qYg1g==", -1169258561),
         S.d("rDF0vxwm1GiwuY949vMooQRFu1zwbobWB+0=", 899442185),
         S.d("u0ywM5ffkGNp3KRN1ug86WFw07dUi+HBDaGIyJ3k", 72096934),
         S.d("yEPkEH9g092WCoSy15Zy9ydnBDHNXg==", -1094798945),
         S.d("s2mgqj5FwMGBbjwKxlnpS/PLI7p1lYL4A+e92xCBTBgC3m2NWztGUQ==", 17842318),
         S.d("i6biUHx3Y6LBglaVdtPN1mm5niQCJVk0eh5VsyRCuArwWw==", -978907035),
         S.d("DpZ0vd+rf2d9MYm+RQzqJaS9CiUvHOcDxOOLrZhw58dS+g==", -1628144313),
         S.d("u0GhFySrrbUa2AgbrqHbo5xcQ5g3r+5fJ0yhAUwb", 120917089),
         S.d("AyKU5fAHxdIlJdhoSnoZKEwjhiF/1xSR/3aVtmd3N3/7SlpJ6wBGzQ==", 1219832726),
         S.d("L2jFz6nSPTHNRpwGoZNQ2zqCBitzc9qgtx+knDFb7qsuXC0s", -1593351904)
      }) {
         var1.getCategory(S.d("ax5kr9mg1YXPc6S7JiXwur14Xip+tDqN", 299015875)).remove(var5);
      }

      this.thickness = var1.get(
         S.d("aDfeA88wNRa8HB6aUXxjmh5nZ8Oj94MO", -1930892513),
         S.d("gJWMwacO2f7K4HJiLSXeg9KQrX8=", -1859421616),
         2.0,
         S.d("nctNGksbNzqqrxvJxQE/MgG8+9spLbIreqCDglq6", -1913324958),
         1.0,
         5.0
      );
      this.entityLanding = var1.get(
         S.d("CKovVnb+tQzJCQ7aFEbW6R05FdBb2iLE", -510716375),
         S.d("tgmRWkaAJMhhgyepLsX9uWBVmFtEWvXEdLs=", -281875758),
         S.d("Er/c8+utuG95G3tam5c=", -1786879283),
         S.d("whwAoSTOU6gTrWVlzsXbQpl2FCWVpbpy8ojkGGtqsQqR74PHql3y6Ze/ZNDuTPKvvS89o1eDQZLl+/tsgEM8UA==", -147355296)
      );
      this.wallLanding = var1.get(
         S.d("5UidiaPZTh2es2PHo7G+2n3EwBcHG2lq", 484388415),
         S.d("DrVl26YnSGxcyNloba5ePpdOuz1NnA==", -1366906116),
         S.d("XUYV+HNhYbfFiaWuW6s=", 750832581),
         S.d("WDgM71VE1zI3oXH1eSz9gDH8STHhS9Gf0F9oTaYSrvCxO7es6Z3ItGrXA4MUJ6An+VqUxvVn7Mdjh9zo", 18612961)
      );
      this.groundLanding = var1.get(
         S.d("fsLix79P799yahEHQvw8nX3ig5CEr7eI", -553761866),
         S.d("fX5ZBEd6YNMmoEHimdSZjeLIRMhJbybkPiVKeT+z", -622475320),
         S.d("TY39Pe7ayVVPkEEZv/w=", -1360124433),
         S.d("0PuMItZyd24nRS33Tm44oVsWOeT+5Ec+Hsr8qHiWawWrCfJmQMgqHcMdN7x1+uQ2TBM8JzFv/jX//Eki9g7SH7JvZoM=", -1310546947)
      );
      this.landingPoint = var1.get(
         S.d("td1oaJbJl+mTJg1gi72wvpOouQs66Zgt", 132395167),
         S.d("w5IL12JiKloQKJPsxlPEpbzqpnT/lwT2", 243651182),
         true,
         S.d("L6+BK61sarvSytRiHt9IDFDue3G6tpSux2GzxqfMYqdw1EfRMkyJOmh5", 2129594002)
      );
      this.collisionTimer = var1.get(
         S.d("Cx6APYM3o+laV3trX7u6QXOIuRtIHnAJ", -1325024473),
         S.d("6MuVr5g/qgbdKCWbjcQClSX6lmnZiAtBWEvLkg==", 229800734),
         true,
         S.d("Vu7ErBIj9DV4+3H3p+WucPd64ffLmLjXPSGX5eHobXqBwmYMUgWZzJae4G2VXv+CUIOyqK8N", -684528676)
      );
      this.pathOpacity = var1.get(
         S.d("4avVVX/xdnHuRzlw6O5JiWW1kOoqJv44", 1203001179),
         S.d("W2R7FVqn1/oMcEc6Dm51/JKuIVQAoVPg", -1472889490),
         100,
         S.d("1D9Bg+jFlpQhXH9xy6z2x2IPrxpMglwZKT1k6PuGfa6tcg==", 473512796),
         0,
         100
      );
      this.explosion = var1.get(
         S.d("t9Os3MSzGK2hCBRpSDuqUWGQsgmDTqtl", 493806994),
         S.d("CvqCEO0W5shbTfQBjC05NAoBGjRci4jdMwhzer+2kig=", -432722063),
         true,
         S.d("eubTxQWGVY/BBM53hy5dGX3SofDts98IgbYCdBg6Yjtde8c3ZqEWwTz2/WCtt1ywQsVnUHeKwiAQYxYo+/s25UH9+czvy4//", 1810197503)
      );
      this.explosionSize = var1.get(
         S.d("hEZucsyI2PLVJ1XOjNqClYjIltT6sZap", 1880091841),
         S.d("aaxYgHS4JVNIz091ax3UjYC64tI6enSPgd6/Lg==", 770116813),
         3.0,
         S.d("beMushI4iB+Ub35XHmatm3H+vwRuF3SYgfWhJtphD2wgxb65W5kFmOCcTWXcEY6mEjZeKwoJQ6SIQhDDlpv76A==", -1035425338),
         1.0,
         8.0
      );
      this.explosionOpacity = var1.get(
         S.d("N94zBaVy0Tjic3/isM1wcl0dXKVJJ2om", -200536594),
         S.d("m6Y520R6lW3Nriv2JGffcpwHz+ne3i4rE1Q2xRxosnBSug==", -1177706909),
         30,
         S.d("cbvolpTAydigwLKJFZwEyB4pDReoOwj/VI1vEKV75tFWlfteLydDCo1LMms=", -1227291673),
         0,
         100
      );
      this.heldItem = var1.get(
         S.d("7bliDTE60VpBGm74xXhuLuD/4oGztdD/", 1846955184),
         S.d("g6qLa6LH2wXhqcnT3vp2hgFM", 276693557),
         true,
         S.d("ZToafRqrCqZp6HxditKjQ9Ezf8BxmOp6GUUgzi9/3BIwOetMJSYiDE2np1HD0PHUyPBsZTT3hP7VbuRyLmWjYScHm5S23RB2yE6/scLasow+eHliVssVTxFHD+8E0TOJ", -827377991)
      );
   }

   public Property heldItemProp() {
      return this.heldItem;
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property fireballsProp() {
      return this.fireballs;
   }

   public Property pearlsProp() {
      return this.pearls;
   }

   public Property arrowsProp() {
      return this.arrows;
   }

   public Property eggsProp() {
      return this.eggs;
   }

   public Property snowballsProp() {
      return this.snowballs;
   }

   public Property thicknessProp() {
      return this.thickness;
   }

   public Property entityLandingProp() {
      return this.entityLanding;
   }

   public Property wallLandingProp() {
      return this.wallLanding;
   }

   public Property groundLandingProp() {
      return this.groundLanding;
   }

   public Property landingPointProp() {
      return this.landingPoint;
   }

   public Property collisionTimerProp() {
      return this.collisionTimer;
   }

   public Property pathOpacityProp() {
      return this.pathOpacity;
   }

   public Property explosionProp() {
      return this.explosion;
   }

   public Property explosionSizeProp() {
      return this.explosionSize;
   }

   public Property explosionOpacityProp() {
      return this.explosionOpacity;
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END) {
         this.paths.clear();
         Minecraft var2 = Minecraft.m_20213497();
         if (this.enabled.getBoolean() && var2.f_26407825 != null && var2.f_28396371 != null) {
            for (C_42232651 var4 : var2.f_26407825.f_97717459) {
               if (!var4.f_42219270) {
                  o.Path var5 = null;
                  if (var4 instanceof C_34253829) {
                     if (this.fireballs.getBoolean()) {
                        var5 = this.fireball(var2, (C_34253829)var4);
                     }
                  } else if (var4 instanceof C_29057998) {
                     if (this.arrows.getBoolean() && flying(var4)) {
                        var5 = this.falling(var2, var4, ((C_29057998)var4).f_51018179, 0.99, 0.6, 0.05, 200);
                     }
                  } else if (var4 instanceof C_05003382
                     ? this.pearls.getBoolean()
                     : (var4 instanceof C_90250117 ? this.eggs.getBoolean() : var4 instanceof C_31247841 && this.snowballs.getBoolean())) {
                     var5 = this.falling(var2, var4, ((C_55297509)var4).m_13116702(), 0.99, 0.8, 0.03, 200);
                     var5.kind = var4 instanceof C_05003382 ? 1 : (var4 instanceof C_90250117 ? 3 : 4);
                  }

                  if (var5 != null && var5.points.size() >= 2) {
                     this.paths.put(var4, var5);
                  }
               }
            }
         }
      }
   }

   private static boolean flying(C_42232651 var0) {
      return var0.f_41909716 < 2 || var0.f_78826675 != var0.f_59999765 || var0.f_31030949 != var0.f_90348373 || var0.f_97691941 != var0.f_88346412;
   }

   private o.Path falling(Minecraft var1, C_42232651 var2, C_42232651 var3, double var4, double var6, double var8, int var10) {
      o.Path var11 = new o.Path();
      double var12 = var2.f_78826675;
      double var14 = var2.f_31030949;
      double var16 = var2.f_97691941;
      double var18 = var2.f_24826402;
      double var20 = var2.f_35148123;
      double var22 = var2.f_21201587;
      int var24 = var2.f_41909716;
      var11.points.add(new C_94584382(var12, var14, var16));

      for (int var25 = 0; var25 < var10; var25++) {
         C_94584382 var26 = new C_94584382(var12, var14, var16);
         C_94584382 var27 = new C_94584382(var12 + var18, var14 + var20, var16 + var22);
         if (step(var1, var2, var3, var24, 5, var26, var27, 0.0, var11, var25)) {
            return var11;
         }

         var12 += var18;
         var14 += var20;
         var16 += var22;
         var11.points.add(new C_94584382(var12, var14, var16));
         boolean var28 = var1.f_26407825.m_77852500(new C_32594356(var12, var14, var16)).m_41958956().m_80029306() == C_89604096.f_99458234;
         double var29 = var28 ? var6 : var4;
         var18 *= var29;
         var20 = var20 * var29 - var8;
         var22 *= var29;
         var24++;
         if (var14 < -64.0) {
            break;
         }
      }

      var11.ticks = var10;
      return var11;
   }

   private o.Path held(Minecraft var1, float var2) {
      C_57778754 var3 = var1.f_28396371;
      C_88708284 var4 = var3.m_68650840();
      if (var4 == null) {
         return null;
      }

      C_98888256 var5 = var4.m_23235460();
      float var6 = var3.f_74900774 + (var3.f_80130373 - var3.f_74900774) * var2;
      float var7 = var3.f_45219594 + (var3.f_03549461 - var3.f_45219594) * var2;
      double var12 = 0.8;
      float var14 = 0.0F;
      double var8;
      double var10;
      int var15;
      if (var5 instanceof C_76154632) {
         if (!var3.m_14571956()) {
            return null;
         }

         float var16 = (var4.m_56605398() - var3.m_91163182()) / 20.0F;
         var16 = (var16 * var16 + var16 * 2.0F) / 3.0F;
         if (var16 < 0.1F) {
            return null;
         }

         var8 = Math.min(1.0F, var16) * 3.0;
         var10 = 0.05;
         var12 = 0.6;
         var15 = 2;
      } else if (!(var5 instanceof C_75579916) && !(var5 instanceof C_87686542) && !(var5 instanceof C_54839583)) {
         if (!(var5 instanceof C_92086655) || !C_92086655.m_30601251(var4.m_21098843())) {
            return null;
         }

         var8 = 0.5;
         var10 = 0.05;
         var14 = -20.0F;
         var15 = 5;
      } else {
         var8 = 1.5;
         var10 = 0.03;
         var15 = var5 instanceof C_75579916 ? 1 : (var5 instanceof C_54839583 ? 3 : 4);
      }

      double var39 = var3.f_09368719 + (var3.f_78826675 - var3.f_09368719) * var2 - C_45510667.m_64246150(var6 / 180.0F * (float) Math.PI) * 0.16F;
      double var18 = var3.f_93723721 + (var3.f_31030949 - var3.f_93723721) * var2 + var3.m_75246573() - 0.1;
      double var20 = var3.f_84066837 + (var3.f_97691941 - var3.f_84066837) * var2 - C_45510667.m_61414107(var6 / 180.0F * (float) Math.PI) * 0.16F;
      double var22 = -C_45510667.m_61414107(var6 / 180.0F * (float) Math.PI) * C_45510667.m_64246150(var7 / 180.0F * (float) Math.PI);
      double var24 = C_45510667.m_64246150(var6 / 180.0F * (float) Math.PI) * C_45510667.m_64246150(var7 / 180.0F * (float) Math.PI);
      double var26 = -C_45510667.m_61414107((var7 + var14) / 180.0F * (float) Math.PI);
      double var28 = Math.sqrt(var22 * var22 + var26 * var26 + var24 * var24);
      var22 = var22 / var28 * var8;
      var26 = var26 / var28 * var8;
      var24 = var24 / var28 * var8;
      o.Path var30 = new o.Path();
      var30.kind = var15;
      var30.points.add(new C_94584382(var39, var18, var20));
      int var31 = 0;

      for (int var32 = 0; var32 < 200; var32++) {
         C_94584382 var33 = new C_94584382(var39, var18, var20);
         C_94584382 var34 = new C_94584382(var39 + var22, var18 + var26, var20 + var24);
         if (step(var1, null, var3, var31, 5, var33, var34, 0.0, var30, var32)) {
            return var30;
         }

         var39 += var22;
         var18 += var26;
         var20 += var24;
         var30.points.add(new C_94584382(var39, var18, var20));
         boolean var35 = var1.f_26407825.m_77852500(new C_32594356(var39, var18, var20)).m_41958956().m_80029306() == C_89604096.f_99458234;
         double var36 = var35 ? var12 : 0.99;
         var22 *= var36;
         var26 = var26 * var36 - var10;
         var24 *= var36;
         var31++;
         if (var18 < -64.0) {
            break;
         }
      }

      var30.ticks = 200.0;
      return var30;
   }

   private o.Path fireball(Minecraft var1, C_34253829 var2) {
      o.Path var3 = new o.Path();
      var3.kind = 0;
      double var4 = var2.f_24826402;
      double var6 = var2.f_35148123;
      double var8 = var2.f_21201587;
      if (var4 * var4 + var6 * var6 + var8 * var8 <= 1.0E-7) {
         var4 = var2.f_87519826;
         var6 = var2.f_31040038;
         var8 = var2.f_87798774;
         if (var4 * var4 + var6 * var6 + var8 * var8 <= 1.0E-7) {
            return null;
         }
      }

      double var10 = var2.f_78826675;
      double var12 = var2.f_31030949;
      double var14 = var2.f_97691941;
      int var16 = var2.f_41909716;
      var3.points.add(new C_94584382(var10, var12, var14));

      for (int var17 = 0; var17 < 300; var17++) {
         C_94584382 var18 = new C_94584382(var10, var12, var14);
         C_94584382 var19 = new C_94584382(var10 + var4, var12 + var6, var14 + var8);
         if (step(var1, var2, var2.f_01790831, var16, 25, var18, var19, var2.f_89295741 * 0.5, var3, var17)) {
            return var3;
         }

         var10 += var4;
         var12 += var6;
         var14 += var8;
         var3.points.add(new C_94584382(var10, var12, var14));
         var16++;
         if (var12 < -64.0) {
            break;
         }
      }

      var3.ticks = 300.0;
      return var3;
   }

   private static boolean step(
      Minecraft var0, C_42232651 var1, C_42232651 var2, int var3, int var4, C_94584382 var5, C_94584382 var6, double var7, o.Path var9, int var10
   ) {
      C_24654288 var11 = var0.f_26407825.m_39818017(var5, var6, false, true, false);
      C_94584382 var12 = var11 != null && var11.f_94083482 != null ? var11.f_94083482 : var6;
      double var13 = var5.m_07468360(var12);
      C_42232651 var15 = null;
      C_94584382 var16 = null;
      C_82690114 var17 = new C_82690114(var5.f_96140729, var5.f_95060918, var5.f_88390642, var5.f_96140729, var5.f_95060918, var5.f_88390642)
         .m_92810883(var6.f_96140729 - var5.f_96140729, var6.f_95060918 - var5.f_95060918, var6.f_88390642 - var5.f_88390642)
         .m_76425512(1.0 + var7, 1.0 + var7, 1.0 + var7);

      for (C_42232651 var19 : var0.f_26407825.m_31939869(var1, var17)) {
         if (var19.m_23617273() && !(var19 instanceof C_32974152) && var19 instanceof C_74425583 && (var19 != var2 || var3 >= var4)) {
            double var20 = 0.3 + var7;
            C_82690114 var22 = var19.m_41837471().m_76425512(var20, var20, var20);
            C_24654288 var23 = var22.m_06512568(var5, var12);
            C_94584382 var24 = var23 != null ? var23.f_94083482 : (var22.m_95858943(var5) ? var5 : null);
            if (var24 != null) {
               double var25 = var5.m_07468360(var24);
               if (var25 + 1.0E-7 < var13) {
                  var13 = var25;
                  var15 = var19;
                  var16 = var24;
               }
            }
         }
      }

      if (var15 != null) {
         var9.points.add(var16);
         var9.hitType = 1;
         var9.hitEntity = var15;
         var9.landing = var16;
         var9.ticks = var10 + fraction(var5, var6, var16);
         return true;
      } else if (var11 != null && var11.f_92820457 == C_25850426.f_13890456 && var11.f_94083482 != null) {
         var9.points.add(var11.f_94083482);
         var9.face = var11.f_72698539;
         var9.hitType = var11.f_72698539.m_25426570() == C_08529626.f_23042298 ? 3 : 2;
         var9.landing = var11.f_94083482;
         var9.ticks = var10 + fraction(var5, var6, var11.f_94083482);
         return true;
      } else {
         return false;
      }
   }

   private static double fraction(C_94584382 var0, C_94584382 var1, C_94584382 var2) {
      double var3 = var0.m_07468360(var1);
      return var3 <= 1.0E-7 ? 0.0 : Math.max(0.0, Math.min(1.0, Math.sqrt(var0.m_07468360(var2) / var3)));
   }

   private o.Path heldPath(Minecraft var1, float var2) {
      C_57778754 var3 = var1.f_28396371;
      float var4 = var3.f_74900774 + (var3.f_80130373 - var3.f_74900774) * var2;
      float var5 = var3.f_45219594 + (var3.f_03549461 - var3.f_45219594) * var2;
      double var6 = var3.f_09368719 + (var3.f_78826675 - var3.f_09368719) * var2;
      double var8 = var3.f_93723721 + (var3.f_31030949 - var3.f_93723721) * var2;
      double var10 = var3.f_84066837 + (var3.f_97691941 - var3.f_84066837) * var2;
      C_88708284 var12 = var3.m_68650840();
      int var13 = var3.m_91163182();
      long var14 = System.nanoTime();
      long var16 = var14 - this.heldAt;
      boolean var18 = this.heldKnown
         && var4 == this.heldYaw
         && var5 == this.heldPitch
         && var6 == this.heldX
         && var8 == this.heldY
         && var10 == this.heldZ
         && var12 == this.heldStack
         && var13 == this.heldUse;
      if (!var18 || var16 >= 50000000L) {
         this.heldPath = this.held(var1, var2);
         this.heldKnown = true;
         this.heldAt = var14;
         this.heldYaw = var4;
         this.heldPitch = var5;
         this.heldX = var6;
         this.heldY = var8;
         this.heldZ = var10;
         this.heldStack = var12;
         this.heldUse = var13;
      }

      return this.heldPath;
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (this.enabled.getBoolean() && var2.f_26407825 != null && var2.f_28396371 != null) {
         C_32232284 var3 = var2.m_64046137();
         float var4 = var1.partialTicks;
         o.Path var5 = this.heldItem.getBoolean() ? this.heldPath(var2, var4) : null;
         if (!this.paths.isEmpty() || var5 != null && var5.points.size() >= 2) {
            Map var6 = this.paths;
            if (var5 != null && var5.points.size() >= 2) {
               var6 = new IdentityHashMap<>(this.paths);
               var6.put(var2.f_28396371, var5);
            }

            float var7 = this.pathOpacity.getInt(100) / 100.0F;
            float var8 = this.explosionOpacity.getInt(30) / 100.0F;
            C_37925375.m_55305366();
            C_37925375.m_52015173();
            GL11.glDisable(3553);
            C_37925375.m_04437956();
            GL11.glDisable(2896);
            C_37925375.m_96682108();
            C_37925375.m_21251773();
            C_37925375.m_94091499(false);
            C_37925375.m_94088189();
            C_37925375.m_34926523();
            C_37925375.m_55656894(770, 771, 1, 0);
            GL11.glEnable(2848);
            C_96603444 var9 = C_96603444.m_23865043();
            C_93396801 var10 = var9.m_74061400();
            ArrayList var11 = new ArrayList();

            try {
               for (Entry var13 : var6.entrySet()) {
                  C_42232651 var14 = (C_42232651)var13.getKey();
                  o.Path var15 = (o.Path)var13.getValue();
                  boolean var16 = var15 == var5;
                  double var17 = var16 ? var15.points.get(0).f_96140729 : var14.f_09368719 + (var14.f_78826675 - var14.f_09368719) * var4;
                  double var19 = var16 ? var15.points.get(0).f_95060918 : var14.f_93723721 + (var14.f_31030949 - var14.f_93723721) * var4;
                  double var21 = var16 ? var15.points.get(0).f_88390642 : var14.f_84066837 + (var14.f_97691941 - var14.f_84066837) * var4;
                  int var23 = withAlpha(KIND_COLOURS[var15.kind], var7);
                  GL11.glLineWidth((float)this.thickness.getDouble(2.0));
                  int var24 = var15.points.size();
                  var10.m_90389466(3, C_90362304.f_58409821);
                  vertex(var10, var17 - var3.f_38088493, var19 - var3.f_85335818, var21 - var3.f_51446732, var23);

                  for (int var25 = 1; var25 < var24; var25++) {
                     C_94584382 var26 = var15.points.get(var25);
                     float var27 = 1.0F - 0.7F * var25 / Math.max(1, var24 - 1);
                     vertex(
                        var10,
                        var26.f_96140729 - var3.f_38088493,
                        var26.f_95060918 - var3.f_85335818,
                        var26.f_88390642 - var3.f_51446732,
                        withAlpha(var23, var27)
                     );
                  }

                  var9.m_70070273();
                  if (this.landingPoint.getBoolean() && var15.landing != null) {
                     if (var15.hitType == 1 && var15.hitEntity != null) {
                        brackets(var10, var9, interpolatedBox(var15.hitEntity, var4).m_76425512(0.1, 0.1, 0.1), var3, colour(this.entityLanding, 16731501));
                     } else if (var15.hitType == 2 || var15.hitType == 3) {
                        mark(
                           var10,
                           var9,
                           var15.landing,
                           var15.face,
                           var3,
                           var15.hitType == 2 ? colour(this.wallLanding, 16765503) : colour(this.groundLanding, 8191851)
                        );
                     }
                  }

                  if (this.explosion.getBoolean() && var15.kind == 0 && var15.landing != null) {
                     blast(var10, var9, var15.landing, this.explosionSize.getDouble(3.0), var3, KIND_COLOURS[0], var8);
                  }

                  if (this.collisionTimer.getBoolean() && var15.landing != null) {
                     var11.add(new Object[]{var15.landing, Math.max(0.0, var15.ticks - (var16 ? 0.0F : var4)) / 20.0});
                  }
               }
            } finally {
               GL11.glLineWidth(1.0F);
               GL11.glDisable(2848);
               C_37925375.m_33736929();
               C_37925375.m_94091499(true);
               C_37925375.m_62426402();
               C_37925375.m_15324905();
               C_37925375.m_72824863();
               C_37925375.m_65692258();
               C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
               C_37925375.m_23590488();
            }

            for (Object[] var32 : var11) {
               label(var2, var3, (C_94584382)var32[0], String.format(S.d("LMK5pnNUxrbd7g==", -509522435), (Double)var32[1]));
            }
         }
      }
   }

   private static void vertex(C_93396801 var0, double var1, double var3, double var5, int var7) {
      var0.m_07150154(var1, var3, var5)
         .m_01677209((var7 >> 16 & 0xFF) / 255.0F, (var7 >> 8 & 0xFF) / 255.0F, (var7 & 0xFF) / 255.0F, (var7 >>> 24) / 255.0F)
         .m_27858740();
   }

   private static void blast(C_93396801 var0, C_96603444 var1, C_94584382 var2, double var3, C_32232284 var5, int var6, float var7) {
      double var8 = var2.f_96140729 - var5.f_38088493;
      double var10 = var2.f_95060918 - var5.f_85335818;
      double var12 = var2.f_88390642 - var5.f_51446732;
      byte var14 = 10;
      byte var15 = 20;
      int var16 = withAlpha(var6, var7 * 0.6F);
      var0.m_90389466(7, C_90362304.f_58409821);

      for (int var17 = 0; var17 < var14; var17++) {
         double var18 = Math.PI * var17 / var14 - (Math.PI / 2);
         double var20 = Math.PI * (var17 + 1) / var14 - (Math.PI / 2);

         for (int var22 = 0; var22 < var15; var22++) {
            double var23 = (Math.PI * 2) * var22 / var15;
            double var25 = (Math.PI * 2) * (var22 + 1) / var15;
            sphereVertex(var0, var8, var10, var12, var3, var18, var23, var16);
            sphereVertex(var0, var8, var10, var12, var3, var18, var25, var16);
            sphereVertex(var0, var8, var10, var12, var3, var20, var25, var16);
            sphereVertex(var0, var8, var10, var12, var3, var20, var23, var16);
         }
      }

      var1.m_70070273();
      int var27 = withAlpha(var6, Math.min(1.0F, var7 * 2.0F));
      var0.m_90389466(2, C_90362304.f_58409821);

      for (int var28 = 0; var28 < 48; var28++) {
         double var19 = (Math.PI * 2) * var28 / 48.0;
         vertex(var0, var8 + Math.cos(var19) * var3, var10, var12 + Math.sin(var19) * var3, var27);
      }

      var1.m_70070273();
   }

   private static void sphereVertex(C_93396801 var0, double var1, double var3, double var5, double var7, double var9, double var11, int var13) {
      double var14 = Math.cos(var9) * var7;
      vertex(var0, var1 + Math.cos(var11) * var14, var3 + Math.sin(var9) * var7, var5 + Math.sin(var11) * var14, var13);
   }

   private static int withAlpha(int var0, float var1) {
      int var2 = Math.round((var0 >>> 24) * Math.max(0.0F, Math.min(1.0F, var1)));
      return var2 << 24 | var0 & 16777215;
   }

   private static void mark(C_93396801 var0, C_96603444 var1, C_94584382 var2, C_28786548 var3, C_32232284 var4, int var5) {
      double var6 = var2.f_96140729 - var4.f_38088493 + var3.m_48689500() * 0.004;
      double var8 = var2.f_95060918 - var4.f_85335818 + var3.m_29389506() * 0.004;
      double var10 = var2.f_88390642 - var4.f_51446732 + var3.m_22521050() * 0.004;
      double var12;
      double var14;
      double var16;
      double var18;
      double var20;
      double var22;
      if (var3.m_25426570() == C_08529626.f_23042298) {
         var12 = 1.0;
         var14 = 0.0;
         var16 = 0.0;
         var18 = 0.0;
         var20 = 0.0;
         var22 = 1.0;
      } else if (var3.m_25426570() == C_08529626.f_01109032) {
         var12 = 0.0;
         var14 = 1.0;
         var16 = 0.0;
         var18 = 0.0;
         var20 = 0.0;
         var22 = 1.0;
      } else {
         var12 = 1.0;
         var14 = 0.0;
         var16 = 0.0;
         var18 = 0.0;
         var20 = 1.0;
         var22 = 0.0;
      }

      double var24 = 0.22;
      int var26 = withAlpha(var5, 0.3F);
      var0.m_90389466(7, C_90362304.f_58409821);
      vertex(var0, var6 - var12 * var24 - var18 * var24, var8 - var14 * var24 - var20 * var24, var10 - var16 * var24 - var22 * var24, var26);
      vertex(var0, var6 + var12 * var24 - var18 * var24, var8 + var14 * var24 - var20 * var24, var10 + var16 * var24 - var22 * var24, var26);
      vertex(var0, var6 + var12 * var24 + var18 * var24, var8 + var14 * var24 + var20 * var24, var10 + var16 * var24 + var22 * var24, var26);
      vertex(var0, var6 - var12 * var24 + var18 * var24, var8 - var14 * var24 + var20 * var24, var10 - var16 * var24 + var22 * var24, var26);
      var1.m_70070273();
      GL11.glLineWidth(2.0F);
      var0.m_90389466(1, C_90362304.f_58409821);
      double var27 = var24 * 1.4;
      vertex(var0, var6 - var12 * var27, var8 - var14 * var27, var10 - var16 * var27, var5);
      vertex(var0, var6 + var12 * var27, var8 + var14 * var27, var10 + var16 * var27, var5);
      vertex(var0, var6 - var18 * var27, var8 - var20 * var27, var10 - var22 * var27, var5);
      vertex(var0, var6 + var18 * var27, var8 + var20 * var27, var10 + var22 * var27, var5);
      var1.m_70070273();
   }

   private static void brackets(C_93396801 var0, C_96603444 var1, C_82690114 var2, C_32232284 var3, int var4) {
      double[] var5 = new double[]{var2.f_87518512 - var3.f_38088493, var2.f_89130367 - var3.f_38088493};
      double[] var6 = new double[]{var2.f_80314167 - var3.f_85335818, var2.f_98553650 - var3.f_85335818};
      double[] var7 = new double[]{var2.f_85940458 - var3.f_51446732, var2.f_24562106 - var3.f_51446732};
      double var8 = Math.min(0.25, (var2.f_89130367 - var2.f_87518512) * 0.35);
      GL11.glLineWidth(2.0F);
      var0.m_90389466(1, C_90362304.f_58409821);

      for (int var10 = 0; var10 < 2; var10++) {
         for (int var11 = 0; var11 < 2; var11++) {
            for (int var12 = 0; var12 < 2; var12++) {
               double var13 = var5[var10];
               double var15 = var6[var11];
               double var17 = var7[var12];
               double var19 = var10 == 0 ? var8 : -var8;
               double var21 = var11 == 0 ? var8 : -var8;
               double var23 = var12 == 0 ? var8 : -var8;
               vertex(var0, var13, var15, var17, var4);
               vertex(var0, var13 + var19, var15, var17, var4);
               vertex(var0, var13, var15, var17, var4);
               vertex(var0, var13, var15 + var21, var17, var4);
               vertex(var0, var13, var15, var17, var4);
               vertex(var0, var13, var15, var17 + var23, var4);
            }
         }
      }

      var1.m_70070273();
   }

   private static C_82690114 interpolatedBox(C_42232651 var0, float var1) {
      double var2 = var0.f_09368719 + (var0.f_78826675 - var0.f_09368719) * var1 - var0.f_78826675;
      double var4 = var0.f_93723721 + (var0.f_31030949 - var0.f_93723721) * var1 - var0.f_31030949;
      double var6 = var0.f_84066837 + (var0.f_97691941 - var0.f_84066837) * var1 - var0.f_97691941;
      return var0.m_41837471().m_64578311(var2, var4, var6);
   }

   private static void label(Minecraft var0, C_32232284 var1, C_94584382 var2, String var3) {
      C_23014920 var4 = var0.f_21497584;
      double var5 = var2.f_96140729 - var1.f_38088493;
      double var7 = var2.f_95060918 - var1.f_85335818 + 0.35;
      double var9 = var2.f_88390642 - var1.f_51446732;
      double var11 = Math.sqrt(var5 * var5 + var7 * var7 + var9 * var9);
      float var13 = (float)(0.016 * Math.max(1.0, var11 / 6.0));
      C_37925375.m_55305366();
      C_37925375.m_89474766(var5, var7, var9);
      C_37925375.m_51248307(-var1.f_72637476, 0.0F, 1.0F, 0.0F);
      C_37925375.m_51248307(var1.f_56957493, 1.0F, 0.0F, 0.0F);
      C_37925375.m_77345436(-var13, -var13, var13);
      C_37925375.m_04437956();
      C_37925375.m_21251773();
      C_37925375.m_94091499(false);
      C_37925375.m_94088189();
      int var14 = var4.m_09235706(var3) / 2;
      C_29058632.m_57734177(-var14 - 3, -2, var14 + 3, var4.f_30706543, -1609560048);
      C_37925375.m_94088189();
      C_37925375.m_33736929();
      var4.m_72964882(var3, -var14, 0, -1);
      C_37925375.m_94091499(true);
      C_37925375.m_62426402();
      C_37925375.m_72824863();
      C_37925375.m_23590488();
   }

   private static int colour(Property var0, int var1) {
      Integer var2 = Recovered_3w.parseColour(var0.getString(), 255);
      return var2 == null ? 0xFF000000 | var1 : var2;
   }

   private static final class Path {
      final List<C_94584382> points = new ArrayList<>();
      int hitType = 0;
      C_94584382 landing;
      C_28786548 face = C_28786548.f_59813843;
      C_42232651 hitEntity;
      double ticks;
      int kind = 2;

      private Path() {
      }
   }
}
