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
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_37925375;
import net.minecraft.unmapped.C_40996800;
import net.minecraft.unmapped.C_82690114;
import net.minecraft.unmapped.C_90362304;
import net.minecraft.unmapped.C_93396801;
import net.minecraft.unmapped.C_96603444;
import net.minecraft.unmapped.C_97595263;
import org.lwjgl.opengl.GL11;

public final class Recovered_1v extends Mod {
   public static final String BOX = S.d("x96rAgM7", 961110884);
   public static final String TWO_D = S.d("yDH3GA==", 1552555239);
   public static final String CORNERS = S.d("7SZt4k/jPiyeXCcx4D8=", -501611453);
   public static final String RING = S.d("HgQa0mW1cmY=", -1031362928);
   public static final String OUTLINE = S.d("7w71WW8HSFgB1ne2wK4=", -569392363);
   public static final String THEME = S.d("qq+YmY+StCjkjg==", 1086432595);
   public static final String TEAM = S.d("YYbbdU1uqG0=", -1456481989);
   public static final String HEALTH = S.d("AzhhF7bSxzGVSIk1", 548123362);
   public static final String NONE = S.d("AfPJg51UxG8=", 89585044);
   public static final String THIN = S.d("YNX6rMEHB20=", -550072910);
   public static final String THICK = S.d("OdEzoSaOiOj2qw==", -696938803);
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
         S.d("G7Z7kO1o", 324441633),
         S.d("wN+ZDb9g/czc4rQN", -459834783),
         S.d("gJuI1SsQSymytitdfRbi/8mGQLB8GLIjKE6aiUxPoUzS69AlN6DWucCt9aYj8prFscaFdopCPlMMY0PZNBVR4P0L", 381182486)
      );
      this.mode = this.mode(
         S.d("MptSOZOHYUU=", -1443542977),
         S.d("fhqIasjDdTo=", 1992773741),
         S.d("Aw4ZsPJ1", 1203154594),
         new String[]{
            S.d("yqGPF4sgtlc=", 108515692),
            S.d("uVVGPuGm", 270053669),
            S.d("XfGLaQ==", -1627944521),
            S.d("fiAw+3KAzErv/DhTIw8=", -265025774),
            S.d("QHLU5r6K/zE=", -470294863),
            S.d("ZAi4P1Y2HGRkQdH2ONg=", -1259963134)
         },
         S.d(
            "WcmqamRCXH/g0lUxPFO1xR1kZ/DoywPo1MyE29vvXqy4XJvR7XHTe1N7APIAtONR+0D3+i0lQXKeD5g86cQQOzb+rPkF2N4Mq7iId880DBfIb6ewLsdOGRV/aHvEgK7EEnas5sofzwjAbZK2042Tj0DP+M2qEXccltPBgqG/FSTM7Z/AXMbvZ0g4wsipxr0siOZTCnnJo7JbXzdLf3yFqR+CXGr7p78Mmj6VkcoiFPoTX18EA6mUMQ0AaRIrbq3iyXLqcNjgHThppaauSx7cKgZ0zVCcdegn4OeJUcBZAQGbmd/bpLB05vMI3yUF5cQrJNf871UxNeLt2o7wvvaJwR5YRmJtNB3Va9/4g7cQu4fL0QXnu4mA9YQ127irWIaTXx/v+1Q9gWfeQK2hX9P0Lqgo+Xqn+CGGm6AMWqxJmumekCjm3HW/ItihCzUXbuSQjhUydPrR6ynuCeArKtWRZGenN4TTx7fsyaoce/ZG2aNsxq87",
            660156705
         )
      );
      this.colour = this.mode(
         S.d("j5/REQZul/Q=", -2117590643),
         S.d("kZZ9rDr+nxAEiQ3T", -1582535221),
         S.d("J4OWMtNBnGDF6g==", 818253722),
         new String[]{S.d("VZKFHZi7sZxBZw==", -2074523679), S.d("Vq4odNDOM8c=", 259751953), S.d("fh6GdI0p4as2O7k4", 72390513)},
         S.d(
            "5EwgsHYo435HeLQ0R21cqU7AWfJZKWgQ5w5dHjBeH+LgokU849G0r4A3Kyn8DG/Nlwxn3Vmxl0Qan2Jnw2iJFYSJvf3Zc53CiiIb9bm6BqMvK43+/jgGnNZyuwuii12y2m9cj7TJPn4X5ZSXBunHz8N3b++/qIOTi2dfuDgxwniKaoXzZZE5blJCmWMk9elchabgcYej/Kr3z5K5XZMGPiexthW1kpHe036TqLysWRA3JcvTnjSewPDq15cNmLeFJTb/p+r1l0KTRlJPf4Lu8A==",
            1736611328
         )
      );
      this.fill = this.num(
         S.d("A444nqUT4D0=", 67208772),
         S.d("DgFj71D4K3I=", 845898605),
         12,
         0,
         100,
         S.d("q/8=", -416972856),
         S.d("WiFD3e0qjopd31XdkYDg8XtwnJMHFJHw/VGi3iBVpl83ng==", 588825197)
      );
      this.shownWhen(this.fill, this.whenMode(this.mode, S.d("h9ZdY1C4", 228642037), S.d("QtPV6A==", -587915976)));
      if (var1.getCategory(this.cat).containsKey(S.d("6VJU3yS+KCgdlYAMwILXBOS9a1w=", 905278288))
         && var1.getCategory(this.cat).get(S.d("lG6/qbI1jiX1VfTRT/dz2H3Sht4=", -1389760173)).isBooleanValue()) {
         var1.getCategory(this.cat).remove(S.d("RRD+Py+m/tSTkLs5Be2hVP+c164=", -239933825));
      }

      this.healthBar = this.mode(
         S.d("Hh2ynLPh3kM=", -168817404),
         S.d("532bOgrruaBRbOV78+WmBgidHRI=", -1573818879),
         S.d("WYLZBQDHx50=", 1093372849),
         new String[]{S.d("mEqL4o+xgq0=", 1472486671), S.d("Z88yCno92nA=", -580010796), S.d("ByL9U76InuVEXw==", -1791135567)},
         S.d(
            "tjbMGEjy6PHy68kM1ZQoqwRUshmts+O0fwzQRsPxZi+g1qmB5Da/YSqklp1VzVv6MluPgiPGyn5IWzGPBSJjGjzs2i5Tm+G41Hu/vxUbi0tQQtKXEeLWn4m17oKV734BiZNttXatplkZMj8VjbuwNzWuZDn16eEA2GJX+FjwM5dQ1IvU8X+BPAEqKA0Le7j6hMlwH2MDBgYmvdRkdfqb5/y53U0=",
            1003403944
         )
      );
      this.glow = this.bool(
         S.d("quVYQCTsJaE=", -258512770),
         S.d("qWvf/i7j38k=", 1476055242),
         true,
         S.d("4dAp/xRePXVeyZDamoJa2D2SyYBxWT3/oMADtPhsNhQ1tyi4RuSPYs5TQvFFL7b5Z4YyLQ==", -1000191816)
      );
      this.outlineWidth = this.num(
         S.d("/KJJiWTLAlw=", -1786789810),
         S.d("byXH9PeASkUZ9rcgMfVWKs68VIW6mwseOqc=", -1013237617),
         2,
         1,
         6,
         S.d("JCPF2w==", 634568228),
         S.d("bZ9YKWiigPlIiJmu4lSOeKaZfIJXw83Uy3XgPpIXgd4IFZ/i0NgU24MMk9cx2R3DcfQ=", 1226943957)
      );
      this.shownWhen(this.outlineWidth, this.whenMode(this.mode, S.d("ovFYgMcVAxFOThfwauw=", 390171074)));
      this.teammates = this.bool(
         S.d("w9pbMMUfMbdIlaFYhFE=", -132702348),
         S.d("gNRu9XM4lfsVSHmxfWLbGUDO", 472087913),
         false,
         S.d("PBGLCa76bTbAz+2xx9zV7qSPyNtWwCOKSHBGXjRn9ytLcFikAOAu8ChjF3FcBoec", -1793861037)
      );
      this.range = this.num(
         S.d("chuG263HmtshKDReB3E=", -1075327360),
         S.d("PEghGIoSBWWQ5g==", -528523113),
         128,
         16,
         256,
         S.d("xrN/gawRxOpRU6GwzvI=", -1096963105),
         S.d("rV8ZZG16nvXixtwlBSFCsinK3CJALukNrAvoOXe/EuB3WLGCC4d7zAjxZSU=", -1052507801)
      );
   }

   private boolean shown(Minecraft var1, C_40996800 var2) {
      if (var2 == var1.f_28396371 || var2.f_42219270 || var2.f_74213954 > 0) {
         return false;
      } else if (var2.m_69151229() && !Snowy.instance.getAntiInvis().enabledProp().getBoolean()) {
         return false;
      } else if (Bots.isBot(var1, var2)) {
         return false;
      } else {
         return !this.teammates.getBoolean() && Teams.isTeammate(var1, var2) ? false : var1.f_28396371.m_22973163(var2) <= this.range.getInt(128);
      }
   }

   private int[] colours(Minecraft var1, C_40996800 var2) {
      String var3 = this.colour.getString();
      if (S.d("5+SyQTUlNS4=", 2097369334).equals(var3)) {
         int var4 = teamColour(var1, var2);
         if (var4 != 0) {
            return new int[]{WorldDraw.lighten(var4, 0.35F), var4};
         }
      } else if (S.d("76wMjENz9OmbBgqp", -645814378).equals(var3)) {
         float var6 = var2.m_42484344() <= 0.0F ? 0.0F : var2.m_09697920() / var2.m_42484344();
         int var5 = HudStyle.healthBlend(var6);
         return new int[]{WorldDraw.lighten(var5, 0.3F), var5};
      }

      return new int[]{WorldDraw.themeTop(), WorldDraw.themeBottom()};
   }

   public static int teamColour(Minecraft var0, C_40996800 var1) {
      if (!(var1.m_00786958() instanceof C_97595263)) {
         return 0;
      }

      String var2 = ((C_97595263)var1.m_00786958()).m_92719207();

      for (int var3 = var2.length() - 2; var3 >= 0; var3--) {
         if (var2.charAt(var3) == 167) {
            char var4 = Character.toLowerCase(var2.charAt(var3 + 1));
            if (S.d("6TYUoUUpt1Ypza9M4DFxfpTLHlmFGI2IEv2Qjb33Xbc=", -1704931265).indexOf(var4) >= 0) {
               return 0xFF000000 | var0.f_21497584.m_66924653(var4);
            }
         }
      }

      return 0;
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      this.boxes.clear();
      Minecraft var2 = Minecraft.m_20213497();
      if (this.on() && var2.f_26407825 != null && var2.f_28396371 != null) {
         String var3 = this.mode.getString();
         if (S.d("LM2aKZ6rvKhtWHZphd0=", -126662692).equals(var3) || S.d("CQuq3A==", 66655319).equals(var3)) {
            WorldDraw.capture(var1);

            for (C_40996800 var5 : var2.f_26407825.f_51003174) {
               if (this.shown(var2, var5)) {
                  float[] var6 = WorldDraw.projectBox(WorldDraw.box(var5, var1.partialTicks, 0.1));
                  if (var6 != null) {
                     this.boxes.add(new Object[]{var5, var6});
                  }
               }
            }
         }

         if (S.d("fZxq/6HYSG6sYe/KYwQ=", 179530638).equals(var3)) {
            ArrayList var14 = new ArrayList();

            for (C_40996800 var18 : var2.f_26407825.f_51003174) {
               if (this.shown(var2, var18)) {
                  var14.add(new Object[]{var18, this.colours(var2, var18)[0]});
               }
            }

            Recovered_3z.silhouette(var2, var14, var1.partialTicks);
         }

         String var15 = this.healthBar.getString();
         if (S.d("KjwCNmfs", 2015016619).equals(var3) || S.d("PB/skR63nhk=", 1476403953).equals(var3) || !S.d("s+qpLgUidFE=", -1510564946).equals(var15)) {
            boolean var17 = this.glow.getBoolean();
            WorldDraw.begin(true);

            try {
               for (C_40996800 var7 : var2.f_26407825.f_51003174) {
                  if (this.shown(var2, var7)) {
                     if (S.d("7/4qdsN7", -1800617317).equals(var3)) {
                        int[] var8 = this.colours(var2, var7);
                        C_82690114 var9 = WorldDraw.box(var7, var1.partialTicks, 0.1);
                        int var10 = Math.round(this.fill.getInt(12) * 2.55F);
                        if (var10 > 0) {
                           WorldDraw.fill(var9, WorldDraw.withAlpha(var8[0], var10), WorldDraw.withAlpha(var8[1], var10));
                        }

                        WorldDraw.box(var9, var8[0], var8[1], 1.0F, var17);
                     } else if (S.d("ApKew8z1Qxo=", -1926490145).equals(var3)) {
                        int[] var20 = this.colours(var2, var7);
                        double[] var21 = WorldDraw.at(var7, var1.partialTicks);
                        WorldDraw.ring(var21[0], var21[1] + 0.05, var21[2], 0.6, var20[0], 1.0F, var17);
                     }

                     if (!S.d("FSIXjKnJPwQ=", 111821185).equals(var15)) {
                        healthBar(var2, var7, var1.partialTicks, S.d("AhGMS6NiLLaSrA==", 704808501).equals(var15), var17);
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
      Minecraft var2 = Minecraft.m_20213497();
      if (this.on()) {
         if (S.d("OXwooTUWcGSmtP1KxTo=", 1274964383).equals(this.mode.getString())) {
            Recovered_3z.composite(var1.resolution.m_39119333(), var1.resolution.m_16103615(), this.glow.getBoolean(), this.outlineWidth.getInt(2), 1.0F);
         } else if (!this.boxes.isEmpty()) {
            boolean var3 = this.glow.getBoolean();
            boolean var4 = S.d("WC+XF7yK4JoUtDnAkas=", 1108606887).equals(this.mode.getString());
            int var5 = Math.round(this.fill.getInt(12) * 2.55F);

            for (Object[] var7 : this.boxes) {
               C_40996800 var8 = (C_40996800)var7[0];
               float[] var9 = (float[])var7[1];
               int[] var10 = this.colours(var2, var8);
               if (var4) {
                  corners(var9[0], var9[1], var9[2], var9[3], var10[0], var10[1], var3);
               } else {
                  rectangle(var9[0], var9[1], var9[2], var9[3], var10[0], var10[1], var5, var3);
               }
            }

            C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
         }
      }
   }

   private static void healthBar(Minecraft var0, C_40996800 var1, float var2, boolean var3, boolean var4) {
      float var5 = Math.max(0.0F, var1.m_09697920());
      float var6 = Math.max(0.0F, var1.m_25185826());
      float var7 = var1.m_42484344();
      float var8 = var7 + var6;
      float var9 = var8 <= 0.0F ? 0.0F : Math.min(1.0F, var5 / var8);
      float var10 = var8 <= 0.0F ? 0.0F : Math.min(1.0F, (var5 + var6) / var8);
      double[] var11 = WorldDraw.at(var1, var2);
      double var12 = -0.05;
      double var14 = var1.f_80245663 + 0.1;
      double var16 = 0.6;
      double var18 = var16 + (var3 ? 0.1 : 0.045);
      double var20 = var12 + (var14 - var12) * var9;
      double var22 = var12 + (var14 - var12) * var10;
      int var24 = HudStyle.healthBlend(var7 <= 0.0F ? 0.0F : var5 / var7);
      C_37925375.m_55305366();
      C_37925375.m_89474766(var11[0], var11[1], var11[2]);
      C_37925375.m_51248307(-var0.m_64046137().f_72637476, 0.0F, 1.0F, 0.0F);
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
         C_37925375.m_23590488();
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

         C_37925375.m_23590488();
      }
   }

   private static void line(double var0, double var2, double var4, int var6) {
      if (!(var4 <= var2)) {
         C_96603444 var7 = C_96603444.m_23865043();
         C_93396801 var8 = var7.m_74061400();
         var8.m_90389466(1, C_90362304.f_58409821);
         WorldDraw.col(var8, var0, var2, 0.0, var6);
         WorldDraw.col(var8, var0, var4, 0.0, var6);
         var7.m_70070273();
      }
   }

   private static void quad(double var0, double var2, double var4, double var6, int var8) {
      C_96603444 var9 = C_96603444.m_23865043();
      C_93396801 var10 = var9.m_74061400();
      var10.m_90389466(7, C_90362304.f_58409821);
      WorldDraw.col(var10, var0, var2, 0.0, var8);
      WorldDraw.col(var10, var4, var2, 0.0, var8);
      WorldDraw.col(var10, var4, var6, 0.0, var8);
      WorldDraw.col(var10, var0, var6, 0.0, var8);
      var9.m_70070273();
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
