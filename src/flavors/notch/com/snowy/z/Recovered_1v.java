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
import com.snowy.util.Teams;
import com.snowy.util.WorldDraw;
import java.util.ArrayList;
import java.util.List;
import org.lwjgl.opengl.GL11;

public final class Recovered_1v extends Mod {
   public static final String BOX = S.d("DlKIebdo", 464697669);
   public static final String TWO_D = S.d("yOPwww==", 1961202518);
   public static final String CORNERS = S.d("FxSvQ8Ki+ZL5bu3YI9Q=", 529310091);
   public static final String RING = S.d("SdF6l1YxItM=", 850351116);
   public static final String OUTLINE = S.d("qFm/DwfimlgNhlfiBoU=", 1877170228);
   public static final String THEME = S.d("2We4LCtPCoWx6A==", 969855179);
   public static final String TEAM = S.d("541kp1mZD9s=", -388534357);
   public static final String HEALTH = S.d("CpBVF4+c2HHW7EMq", -1985826042);
   public static final String NONE = S.d("P+ILG6+suEc=", -935942659);
   public static final String THIN = S.d("bX5DctXG/PE=", -768494468);
   public static final String THICK = S.d("FKB5fk9tZ2STlA==", 1497320722);
   private final Property mode;
   private final Property colour;
   private final Property fill;
   private final Property healthBar;
   private final Property glow;
   private final Property teammates;
   private final Property range;
   private final Property outlineWidth;
   private final List<Object[]> boxes = new ArrayList<>();

   public Recovered_1v(Configuration var1) {
      super(
         var1,
         S.d("XJf34w8X", 1136142521),
         S.d("1kmdtqHfqWM2bpaP", 1347660561),
         S.d("oewfkNncnHY/E7ojtm9xhKMVRUliNzmEGCO29xPFrGFTsxs5+iuBvLkcjWZzn41lUe8BFvvEVS8hiwghjfvjT1PR", 1822510957)
      );
      this.mode = this.mode(
         S.d("4lJctZZHv2Q=", -1844193806),
         S.d("PvckZfu5BGk=", -289656306),
         S.d("/OORvc4o", 1545407383),
         new String[]{
            S.d("IZNItJkM/rU=", -643079916),
            S.d("nVodqNOJ", -1823337233),
            S.d("CAvxTw==", -273631160),
            S.d("wTi52QsADUUj68mGP5Y=", 1381620029),
            S.d("Kd9eiZuE4lU=", 1613673488),
            S.d("R5dWsrkxt5j9Mcmdv+U=", 1612089177)
         },
         S.d(
            "qEm8Rk6z/UWFGask8PMU9Z6z3JtIE734hkWjYL2Qz3JrBfsA2n13qOF/L6wOCC4YyvRamo8Ry88rt5L3C6DQarUIcCyP1RNdVO5ldwRgR16A9Emvij7D+2dN3LIw95JdMNzoMCObv7c5jGheWYVventKTJJ1FPxDThMQMbAgEcAMKw5LBBDkgKb2vqZ40sdfMpQp/Ar/FCldtOwTEuGDqgCv9XZXMLN5QC56z+CS84xWwFsYGxBxZ4W6DoToo4uck0Uc+h4a/YNj13/Ck7/t2/ibpefOJCrONWRb7QIQanjmCu2r1BmdWm098QECPI1Y+eIg1ttfnKcdxVy8+ncHGMDVWcRkPKjUPIwJ4iexHYDnUaD6eotBDvSUqfT8cAk0rxZHtXWkqgb3zKrVqTYzFapVyC/JDQcKO2bIl3j4UHxCQfvEDfMXshRcfYaGPcgXircEEXmAeGR/QJsIiBh8ErlMCC9PeFq5XDyOYKlnSY3RVdbV",
            -1419429878
         )
      );
      this.colour = this.mode(
         S.d("tOsuk6yUI6M=", 1213069268),
         S.d("1dQf8HMpH/2ErNIN", -681751244),
         S.d("VSjkhlfH0adMGQ==", 1083922185),
         new String[]{S.d("fE+2NHCCLsZdhQ==", 1260613105), S.d("YS17zLqliyI=", 1360957795), S.d("5NOG9J0G9Lxy2+yS", -47898456)},
         S.d(
            "62EQ6wMCF1X1McaE/3t2Wos7VwTIQFJ4brqtxsF6SgRK57zeDqIXNVDYxPP4PwJjU4/T9bA4Scjl/jtMEAjQmLoZlg1FdvHuIVaYSO92baVbWx+5Wnizead5y1HFtF0MmT3QqMNXi0mJICLN7ZqmHCTlpqH5RHKmneWsv/FVNMuaohLB73zGI//TTMxmt1JrZZNVd5BEFNfU0799sp6k4jWuBvElcFHPxLt7EReEgMciYlB/tKq6yx1vOsLMBmUQx3raYpfhGgCNo8rMZFBWxg==",
            -948536993
         )
      );
      this.fill = this.num(
         S.d("zn3JqSXB+lI=", -2038729259),
         S.d("yFuKkr7ZEdY=", -1736278506),
         12,
         0,
         100,
         S.d("GV0=", -1113486139),
         S.d("kgcKC6oWmZ7pWCrFZvCfM55xwaI8MzF7XqilhGpAR7Nugw==", 864279122)
      );
      this.shownWhen(this.fill, this.whenMode(this.mode, S.d("1V3r8rtt", -988014002), S.d("xsjykw==", -386091146)));
      if (var1.getCategory(this.cat).containsKey(S.d("5o8o1NEoxo62UN4Xdf/3R1P8mo4=", 695148355))
         && var1.getCategory(this.cat).get(S.d("HkePx4Id7ggYXoXjJP6AcXIg7n4=", -1981897529)).isBooleanValue()) {
         var1.getCategory(this.cat).remove(S.d("pt/xt4uSiiqvfaq4GzEOt+x0IqQ=", -1436411782));
      }

      this.healthBar = this.mode(
         S.d("Wz5I38hk3zg=", 1064192730),
         S.d("zUYz064JxxuPyJD6/GbMd1VX3LU=", -2053896042),
         S.d("jBc1xQ2TAK4=", 1270234151),
         new String[]{S.d("yS4cOZfWOEY=", 1169251324), S.d("gYxDkzQ1+4E=", 1487961885), S.d("FLHxfY4lvHVQFQ==", -302915180)},
         S.d(
            "lKjsrN5KwVRzFc73XrNF06h0FoHSy+Jivv1qZ8yUJfklCrsc8Kt2dXBC4wbsswyWBaBohY1sB/c5j/rwAds1ZLdg7zlg/Ptwzq8QJL84iOX2dZO9ZBVKhFVEIG6BUXUcDD9qKO3YN4a2gindiOFHwRCpLucUAUjQoPfNWa3Da2o+IaMBgK3sxxDVihb6siMMIZU0acfYDGEhKNCJQhBVEBHbShQ=",
            1132509995
         )
      );
      this.glow = this.bool(
         S.d("KYMEfxCjEqw=", -1839761593),
         S.d("iBoZQGRhAJ8=", 1941905808),
         true,
         S.d("9ydd4ERUtvNKAz4yQGy/8s7t6M3P4rS/zpFwSooapOuQ2e1xss/bgoMoXO9U7ebuam+2jw==", -1956927654)
      );
      this.outlineWidth = this.num(
         S.d("uUjeCC1Byp0=", 987106297),
         S.d("GB8QSk1nxn7IrAReubebjGgZIQEs7Tl9W7Y=", 1206311963),
         2,
         1,
         6,
         S.d("jVb+PQ==", -1895420366),
         S.d("mGHgZ7Wp+LRp/c+HrjsZzEpRzHkXFov9jjoPZ9/qg2ecAg8CO3cGx7VYMqGeXeo3WSk=", -1699409552)
      );
      this.shownWhen(this.outlineWidth, this.whenMode(this.mode, S.d("hoOlI9K8hDyGXK3xqu0=", -883167884)));
      this.teammates = this.bool(
         S.d("8RowvZxLpRXPo5bDWwM=", -1662085041),
         S.d("tZC5X06IztoM+SS/N94GCBSf", 1625638686),
         false,
         S.d("zBcVxjcVHZdxwalZXPw0ea+o3mUhvzXf1xLJJ6TbF8c9BKWn8FMPcWY/Q6e/719I", 288269867)
      );
      this.range = this.num(
         S.d("0U+IFfeNxAQE/J/61v4=", -891520561),
         S.d("Xr0LaVem7SyVsw==", -236283183),
         128,
         16,
         256,
         S.d("/b2CBlB76ih3y4G9ky8=", 363769668),
         S.d("+JCMjEPlxtYkJJupNfO7v4UyIvocXUVrb2R1s7zBraEhtO0bj3UyuDSM2J0=", -855363245)
      );
   }

   private boolean shown(ave var1, wn var2) {
      if (var2 == var1.h || var2.I || var2.ax > 0) {
         return false;
      } else if (var2.ax() && !Snowy.instance.getAntiInvis().enabledProp().getBoolean()) {
         return false;
      } else if (Bots.isBot(var1, var2)) {
         return false;
      } else {
         return !this.teammates.getBoolean() && Teams.isTeammate(var1, var2) ? false : var1.h.g(var2) <= this.range.getInt(128);
      }
   }

   private int[] colours(ave var1, wn var2) {
      String var3 = this.colour.getString();
      if (S.d("b7ZX2lIyMFU=", -1037696413).equals(var3)) {
         int var4 = teamColour(var1, var2);
         if (var4 != 0) {
            return new int[]{WorldDraw.lighten(var4, 0.35F), var4};
         }
      } else if (S.d("nGBXhE1qdWY6JSTm", 226804971).equals(var3)) {
         float var6 = var2.bu() <= 0.0F ? 0.0F : var2.bn() / var2.bu();
         int var5 = HudStyle.healthBlend(var6);
         return new int[]{WorldDraw.lighten(var5, 0.3F), var5};
      }

      return new int[]{WorldDraw.themeTop(), WorldDraw.themeBottom()};
   }

   public static int teamColour(ave var0, wn var1) {
      if (!(var1.bO() instanceof aul)) {
         return 0;
      }

      String var2 = ((aul)var1.bO()).e();

      for (int var3 = var2.length() - 2; var3 >= 0; var3--) {
         if (var2.charAt(var3) == 167) {
            char var4 = Character.toLowerCase(var2.charAt(var3 + 1));
            if (S.d("7aWPN00EPCB/ghDR3uimD5NUttEb9sfhjU2F1W3ACZY=", 1334754395).indexOf(var4) >= 0) {
               return 0xFF000000 | var0.k.b(var4);
            }
         }
      }

      return 0;
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      this.boxes.clear();
      ave var2 = ave.A();
      if (this.on() && var2.f != null && var2.h != null) {
         String var3 = this.mode.getString();
         if (S.d("0fKkmRqASsr4FYn/Ge4=", 542736644).equals(var3) || S.d("OPReFQ==", 955012291).equals(var3)) {
            WorldDraw.capture(var1);

            for (wn var5 : var2.f.j) {
               if (this.shown(var2, var5)) {
                  float[] var6 = WorldDraw.projectBox(WorldDraw.box(var5, var1.partialTicks, 0.1));
                  if (var6 != null) {
                     this.boxes.add(new Object[]{var5, var6});
                  }
               }
            }
         }

         if (S.d("tKQXPChh0nHn4BVE3to=", -704689209).equals(var3)) {
            ArrayList var14 = new ArrayList();

            for (wn var18 : var2.f.j) {
               if (this.shown(var2, var18)) {
                  var14.add(new Object[]{var18, this.colours(var2, var18)[0]});
               }
            }

            Recovered_40.silhouette(var2, var14, var1.partialTicks);
         }

         String var15 = this.healthBar.getString();
         if (S.d("DRxsVjtm", 170128406).equals(var3) || S.d("cdAY8oozyvs=", 1730907353).equals(var3) || !S.d("pYdXEOKuv0g=", -2083472116).equals(var15)) {
            boolean var17 = this.glow.getBoolean();
            WorldDraw.begin(true);

            try {
               for (wn var7 : var2.f.j) {
                  if (this.shown(var2, var7)) {
                     if (S.d("vNwpH6I9", 975515188).equals(var3)) {
                        int[] var8 = this.colours(var2, var7);
                        aug var9 = WorldDraw.box(var7, var1.partialTicks, 0.1);
                        int var10 = Math.round(this.fill.getInt(12) * 2.55F);
                        if (var10 > 0) {
                           WorldDraw.fill(var9, WorldDraw.withAlpha(var8[0], var10), WorldDraw.withAlpha(var8[1], var10));
                        }

                        WorldDraw.box(var9, var8[0], var8[1], 1.0F, var17);
                     } else if (S.d("g89Ib6R0kJo=", 1532971157).equals(var3)) {
                        int[] var20 = this.colours(var2, var7);
                        double[] var21 = WorldDraw.at(var7, var1.partialTicks);
                        WorldDraw.ring(var21[0], var21[1] + 0.05, var21[2], 0.6, var20[0], 1.0F, var17);
                     }

                     if (!S.d("EBhbdXOUblk=", -267752634).equals(var15)) {
                        healthBar(var2, var7, var1.partialTicks, S.d("tO/Rjb4tTT6sCA==", -566797952).equals(var15), var17);
                     }
                  }
               }
            } finally {
               WorldDraw.end();
            }
         }
      }
   }

   @SubscribeEvent
   public void onOverlay(RenderWorldOverlayEvent var1) {
      ave var2 = ave.A();
      if (this.on()) {
         if (S.d("HLHAJoDz/omJcZfI8xs=", 1051050666).equals(this.mode.getString())) {
            Recovered_40.composite(var1.resolution.a(), var1.resolution.b(), this.glow.getBoolean(), this.outlineWidth.getInt(2), 1.0F);
         } else if (!this.boxes.isEmpty()) {
            boolean var3 = this.glow.getBoolean();
            boolean var4 = S.d("0EUFUna7t9bFYZn/L1E=", -926472162).equals(this.mode.getString());
            int var5 = Math.round(this.fill.getInt(12) * 2.55F);

            for (Object[] var7 : this.boxes) {
               wn var8 = (wn)var7[0];
               float[] var9 = (float[])var7[1];
               int[] var10 = this.colours(var2, var8);
               if (var4) {
                  corners(var9[0], var9[1], var9[2], var9[3], var10[0], var10[1], var3);
               } else {
                  rectangle(var9[0], var9[1], var9[2], var9[3], var10[0], var10[1], var5, var3);
               }
            }

            bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         }
      }
   }

   private static void healthBar(ave var0, wn var1, float var2, boolean var3, boolean var4) {
      float var5 = Math.max(0.0F, var1.bn());
      float var6 = Math.max(0.0F, var1.bN());
      float var7 = var1.bu();
      float var8 = var7 + var6;
      float var9 = var8 <= 0.0F ? 0.0F : Math.min(1.0F, var5 / var8);
      float var10 = var8 <= 0.0F ? 0.0F : Math.min(1.0F, (var5 + var6) / var8);
      double[] var11 = WorldDraw.at(var1, var2);
      double var12 = -0.05;
      double var14 = var1.K + 0.1;
      double var16 = 0.6;
      double var18 = var16 + (var3 ? 0.1 : 0.045);
      double var20 = var12 + (var14 - var12) * var9;
      double var22 = var12 + (var14 - var12) * var10;
      int var24 = HudStyle.healthBlend(var7 <= 0.0F ? 0.0F : var5 / var7);
      bfl.E();
      bfl.b(var11[0], var11[1], var11[2]);
      bfl.b(-var0.af().e, 0.0F, 1.0F, 0.0F);
      if (!var3) {
         GL11.glLineWidth(1.5F);
         line(var16, var22, var14, Integer.MIN_VALUE);
         if (var9 > 0.0F) {
            line(var16, var12, var20, var24);
         }

         if (var22 > var20) {
            line(var16, var20, var22, -22016);
         }

         GL11.glLineWidth(1.0F);
         bfl.F();
      } else {
         if (var4 && var10 > 0.0F) {
            for (int var25 = 3; var25 >= 1; var25--) {
               double var26 = 0.024 * var25;
               if (var9 > 0.0F) {
                  quad(var16 - var26, var12 - var26, var18 + var26, var20 + (var22 > var20 ? 0.0 : var26), WorldDraw.withAlpha(var24, 24));
               }

               if (var22 > var20) {
                  quad(var16 - var26, var20, var18 + var26, var22 + var26, WorldDraw.withAlpha(-22016, 24));
               }
            }
         }

         if (var3) {
            quad(var16 - 0.025, var12 - 0.025, var18 + 0.025, var14 + 0.025, -1342177280);
         }

         quad(var16, var12, var18, var14, 1610612736);
         if (var9 > 0.0F) {
            quad(var16, var12, var18, var20, var24);
         }

         if (var22 > var20) {
            quad(var16, var20, var18, var22, -22016);
         }

         bfl.F();
      }
   }

   private static void line(double var0, double var2, double var4, int var6) {
      if (!(var4 <= var2)) {
         bfx var7 = bfx.a();
         bfd var8 = var7.c();
         var8.a(1, bms.f);
         WorldDraw.col(var8, var0, var2, 0.0, var6);
         WorldDraw.col(var8, var0, var4, 0.0, var6);
         var7.b();
      }
   }

   private static void quad(double var0, double var2, double var4, double var6, int var8) {
      bfx var9 = bfx.a();
      bfd var10 = var9.c();
      var10.a(7, bms.f);
      WorldDraw.col(var10, var0, var2, 0.0, var8);
      WorldDraw.col(var10, var4, var2, 0.0, var8);
      WorldDraw.col(var10, var4, var6, 0.0, var8);
      WorldDraw.col(var10, var0, var6, 0.0, var8);
      var9.b();
   }

   private static void rectangle(float var0, float var1, float var2, float var3, int var4, int var5, int var6, boolean var7) {
      float var8 = 1.5F;
      if (var6 > 0) {
         Draw.roundVertical(var0, var1, var2 - var0, var3 - var1, 0.0F, WorldDraw.withAlpha(var4, var6), WorldDraw.withAlpha(var5, var6));
      }

      float[][] var9 = new float[][]{
         {var0, var1, var2 - var0, var8}, {var0, var3 - var8, var2 - var0, var8}, {var0, var1, var8, var3 - var1}, {var2 - var8, var1, var8, var3 - var1}
      };

      for (float[] var13 : var9) {
         Draw.round(var13[0] - 0.5F, var13[1] - 0.5F, var13[2] + 1.0F, var13[3] + 1.0F, 1.0F, 1879048192);
      }

      if (var7) {
         int var14 = WorldDraw.mix(var4, var5, 0.5F);

         for (int var15 = 0; var15 < var9.length; var15++) {
            float[] var16 = var9[var15];
            int var17 = var15 == 0 ? var4 : (var15 == 1 ? var5 : var14);
            Draw.glow(var16[0], var16[1], var16[2], var16[3], 0.75F, 3.5F, -2147483648 | var17 & 16777215, null);
         }
      }

      Draw.round(var9[0][0], var9[0][1], var9[0][2], var9[0][3], 0.75F, var4);
      Draw.round(var9[1][0], var9[1][1], var9[1][2], var9[1][3], 0.75F, var5);
      Draw.roundVertical(var9[2][0], var9[2][1], var9[2][2], var9[2][3], 0.75F, var4, var5);
      Draw.roundVertical(var9[3][0], var9[3][1], var9[3][2], var9[3][3], 0.75F, var4, var5);
   }

   private static void corners(float var0, float var1, float var2, float var3, int var4, int var5, boolean var6) {
      float var7 = Math.max(3.0F, Math.min(var2 - var0, var3 - var1) * 0.28F);
      float var8 = 1.5F;
      float[][] var9 = new float[][]{
         {var0, var1, var7, var8},
         {var0, var1, var8, var7},
         {var2 - var7, var1, var7, var8},
         {var2 - var8, var1, var8, var7},
         {var0, var3 - var8, var7, var8},
         {var0, var3 - var7, var8, var7},
         {var2 - var7, var3 - var8, var7, var8},
         {var2 - var8, var3 - var7, var8, var7}
      };

      for (int var10 = 0; var10 < var9.length; var10++) {
         float[] var11 = var9[var10];
         int var12 = var10 < 4 ? var4 : var5;
         if (var6) {
            Draw.glow(var11[0], var11[1], var11[2], var11[3], 0.75F, 3.5F, -2147483648 | var12 & 16777215, null);
         }

         Draw.round(var11[0] - 0.5F, var11[1] - 0.5F, var11[2] + 1.0F, var11[3] + 1.0F, 1.0F, 1879048192);
         Draw.round(var11[0], var11[1], var11[2], var11[3], 0.75F, var12);
      }
   }
}
