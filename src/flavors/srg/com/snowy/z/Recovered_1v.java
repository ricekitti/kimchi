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
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.util.AxisAlignedBB;
import org.lwjgl.opengl.GL11;

public final class Recovered_1v extends Mod {
   public static final String BOX = S.d("0hMLTpJb", 1454760556);
   public static final String TWO_D = S.d("MR2a9w==", -1323502796);
   public static final String CORNERS = S.d("E1qPrwqaKkQ4YX6zuA8=", -1212289410);
   public static final String RING = S.d("yGaXgRD9o0I=", 1697798125);
   public static final String OUTLINE = S.d("kfg/WyxmUmGtVzxdtWw=", 1043981350);
   public static final String THEME = S.d("SjVHl11Q3KOsvg==", 932488887);
   public static final String TEAM = S.d("aPvXzy82djI=", 560252442);
   public static final String HEALTH = S.d("u8khkT5RoTqbq22r", 1583179089);
   public static final String NONE = S.d("if4XLKr1lOw=", -351911637);
   public static final String THIN = S.d("VZ3kLxPYYfU=", -1255823827);
   public static final String THICK = S.d("w25FQ41i4ks+Cg==", -2071309953);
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
         S.d("gxj/ptUI", 1294767607),
         S.d("9mLRb4gW45psck/k", -1165822089),
         S.d("HE7+5YhOlEZBPM+WRHpEvrNXk0pEOBH6WI5yhcWzvhIlZbmo1ekFUkIz7ssiZ7Z4dPaKoFlo3N9h8OQKDOu/T/G6", -662916235)
      );
      this.mode = this.mode(
         S.d("EvNFIkssHdM=", 1901403446),
         S.d("AChvucGfrhM=", -1326649901),
         S.d("DeEXL1xT", -1815449372),
         new String[]{
            S.d("qcJuBGx4OTw=", -1121904744),
            S.d("5LchxkNG", -32730256),
            S.d("VzDfCw==", -1772437776),
            S.d("u9jqLDCJOrPyjmqAtgM=", 2040265888),
            S.d("P/DNezy30vs=", 647191262),
            S.d("gc0fVvY/ON6bFd5PfTc=", 1703890681)
         },
         S.d(
            "DztpCNAnWNxdnwRNAATtaemvPisxcTq4j1YwTCqRlY5R03ZN+b6dOhMjqNZ7deCwnbwmfK+yrvykw/LcwhvCOCXEQP0Hv4JZdXeuUujqlD3syUcx6ql6I3CcIhas6qtXWdqj/kzbRKbmpMqVrI1Fp3vrY73+QAif15D6EBgXnBxQogIfW8voEmOGrmvmoU4RDCdSRkACf8P1udcjAs9Kj0w1fJBvP6eEyaxfNUBFaYiva8M8ybpkJVoOxp+PdvGkUl9hEfh1m5BNhtuu2n33H/Z/689xopcrxbMo9wN4pYQEos0msi8BZQYKObNScEfZtDpBvkoeGDay+3lArmtZ956ScSTQ7/TAXVAnHR+0RrSACm7/wR9nIcZQx8EXPMFqTwnBIT4Xf792vQxjg/Nrikms56riD4d9Slcop/jhWLFSRwlFJJBbXFvGe9gl2yr5n7e5nV4WO25U4Egy1MBbQUVMqNnUfJrvHywYqx9usGKnQaSb",
            1578681557
         )
      );
      this.colour = this.mode(
         S.d("hnLK9frmpg0=", -255882672),
         S.d("TFMIVmvuS8T2OsW+", 536290150),
         S.d("tH8S9RNOi7uftg==", 917416098),
         new String[]{S.d("3ORJA0YWXqMlFA==", 158392035), S.d("VgiT+tCbYOM=", 1575628774), S.d("q72Bp2XlnfDQH/Eo", 1878812453)},
         S.d(
            "OK4YlMeLsitLmaXxFuTpDHUHOlEm3Z3doPAUg1AY+Mkp4KnKpW07jclqXu1O4F1L1NcQvYiri1AiXAuu5kY3XktYWjOiPsiq2H1mKd/Vt1grrF3ZvCZY5LZ26wDtCvHv8WdvoIC8uKTTkJYPUtD3bEpOtDTxapiyGzU7+VFMeJUkb+c+1V2V9AggUC9z1lfVWhm+NgKD6vSTZJeS6Cj8fwBuJNTZV7APX+kEe0n2wFz4rMwiiymlja+VHxm0IqiFyFBVUmAaQxsi8PJXvAGQEw==",
            -1883802378
         )
      );
      this.fill = this.num(
         S.d("v4qL/3GQD14=", -1766848035),
         S.d("UZtNtln0yyE=", 2026110666),
         12,
         0,
         100,
         S.d("bD0=", 1943530253),
         S.d("TAHK/fciqMYBIjzTKHQVulXooGkNCPbPS2XKBVurvSCR+g==", 162168460)
      );
      this.shownWhen(this.fill, this.whenMode(this.mode, S.d("BhwPBkh2", -2088112727), S.d("CsH72A==", -363235241)));
      if (var1.getCategory(this.cat).containsKey(S.d("vToh4PysOW3IAHiVy2+ufrRSiSE=", 1998721131))
         && var1.getCategory(this.cat).get(S.d("prIqyroIDFhI40DLUnVGdxNe+MU=", 1590808989)).isBooleanValue()) {
         var1.getCategory(this.cat).remove(S.d("6bBIVls3sflINpFUpDQFmfKs0eM=", -520027305));
      }

      this.healthBar = this.mode(
         S.d("l7atyUrSYBs=", -590654072),
         S.d("BGtWeobD+dSXBOQrnXaZKrQRw5c=", 17470608),
         S.d("NKY3gWUzbPA=", -1423528747),
         new String[]{S.d("2agaZv3pNVg=", 815568738), S.d("sU4CzG+87BM=", -1073310222), S.d("QUZaCygooMJ5pg==", 1427515059)},
         S.d(
            "GxyCZkFhd9vIQ2QwZbm5LChOwq8kVc7wo5UHvbStZrMCPSYqloK0ddgW80ARL0NcXlweWfo/JOuobHnRSGQSEwrck8EIFBtxgYg3n6K2YH2F9+3bWz53ofGjF60YTlmHMIVa7vPcUpot+iTWvTNoDvFs1CkIn/ci8sDNzz2+wpd0KYWFq+0/rcElaGUf+Bx4UnGPPoZhrkC8TVqzAQvqFicFwj0=",
            2011507565
         )
      );
      this.glow = this.bool(
         S.d("elDM4JOF3nY=", 528886838),
         S.d("cXx/1VqzuUU=", -1518728715),
         true,
         S.d("wmgkQsbJ/jIno2QRg6/DTDj0/IWLFgBpWu+pU+tHvIH9Mmx6/CQbQ46Qus46RcVC5fn82A==", 428144661)
      );
      this.outlineWidth = this.num(
         S.d("4h9YDCfEB9c=", -739771271),
         S.d("kvlCK4PByDG7pqzBArt+6aztb1QBAZRwD24=", 633078002),
         2,
         1,
         6,
         S.d("ugFrLw==", -1570911186),
         S.d("fxYGwkr5LVIkC7Llhk5MbX36iC4JlAndOfW0WDQ9T06Il+xokokm5oxSI3dYKRqqAeY=", -170939802)
      );
      this.shownWhen(this.outlineWidth, this.whenMode(this.mode, S.d("HfUW6gKffsC2YwDncbM=", -1992836226)));
      this.teammates = this.bool(
         S.d("W6iCBC2AY1fNQk5XKuw=", 505331822),
         S.d("jLhVzb860aVcz8bsMzQP507O", -1468768721),
         false,
         S.d("/+akTCR1MEPgLV+oAr3Xh3ZkI1FIZCu7R8BzMt1CVJPMJ5jP9g+bz+pskTaid4sb", -358989721)
      );
      this.range = this.num(
         S.d("TYHNgHgk5bJUp7IrTkg=", -488718777),
         S.d("WB8bRaMI5zsI2g==", 1677499519),
         128,
         16,
         256,
         S.d("Kkuzruc7EDmC+J6nPHE=", 796154994),
         S.d("E9unsQbloQQMKoJ7juAsEgHdLbdNTTi1mJn6zABNCGi+CJyIfyLzCkJLPUU=", -397216560)
      );
   }

   private boolean shown(Minecraft var1, EntityPlayer var2) {
      if (var2 == var1.field_71439_g || var2.field_70128_L || var2.field_70725_aQ > 0) {
         return false;
      } else if (var2.func_82150_aj() && !Snowy.instance.getAntiInvis().enabledProp().getBoolean()) {
         return false;
      } else if (Bots.isBot(var1, var2)) {
         return false;
      } else {
         return !this.teammates.getBoolean() && Teams.isTeammate(var1, var2) ? false : var1.field_71439_g.func_70032_d(var2) <= this.range.getInt(128);
      }
   }

   private int[] colours(Minecraft var1, EntityPlayer var2) {
      String var3 = this.colour.getString();
      if (S.d("VSf2ObFk7wU=", 1439394808).equals(var3)) {
         int var4 = teamColour(var1, var2);
         if (var4 != 0) {
            return new int[]{WorldDraw.lighten(var4, 0.35F), var4};
         }
      } else if (S.d("GkRkKmzLwLmiHYuT", -1273210503).equals(var3)) {
         float var6 = var2.func_110138_aP() <= 0.0F ? 0.0F : var2.func_110143_aJ() / var2.func_110138_aP();
         int var5 = HudStyle.healthBlend(var6);
         return new int[]{WorldDraw.lighten(var5, 0.3F), var5};
      }

      return new int[]{WorldDraw.themeTop(), WorldDraw.themeBottom()};
   }

   public static int teamColour(Minecraft var0, EntityPlayer var1) {
      if (!(var1.func_96124_cp() instanceof ScorePlayerTeam)) {
         return 0;
      }

      String var2 = ((ScorePlayerTeam)var1.func_96124_cp()).func_96668_e();

      for (int var3 = var2.length() - 2; var3 >= 0; var3--) {
         if (var2.charAt(var3) == 167) {
            char var4 = Character.toLowerCase(var2.charAt(var3 + 1));
            if (S.d("aqaf2FfJoAiVf5V1YW98Zq5wNYU9n+tc3lDTYBmJE5E=", 147127690).indexOf(var4) >= 0) {
               return 0xFF000000 | var0.field_71466_p.func_175064_b(var4);
            }
         }
      }

      return 0;
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      this.boxes.clear();
      Minecraft var2 = Minecraft.func_71410_x();
      if (this.on() && var2.field_71441_e != null && var2.field_71439_g != null) {
         String var3 = this.mode.getString();
         if (S.d("nlA2ZpAlzvdWa95Q0bw=", -1397941389).equals(var3) || S.d("7CLoyQ==", -107450013).equals(var3)) {
            WorldDraw.capture(var1);

            for (EntityPlayer var5 : var2.field_71441_e.field_73010_i) {
               if (this.shown(var2, var5)) {
                  float[] var6 = WorldDraw.projectBox(WorldDraw.box(var5, var1.partialTicks, 0.1));
                  if (var6 != null) {
                     this.boxes.add(new Object[]{var5, var6});
                  }
               }
            }
         }

         if (S.d("QGMzCkw+vgTURfcE7Uo=", -1905324555).equals(var3)) {
            ArrayList var14 = new ArrayList();

            for (EntityPlayer var18 : var2.field_71441_e.field_73010_i) {
               if (this.shown(var2, var18)) {
                  var14.add(new Object[]{var18, this.colours(var2, var18)[0]});
               }
            }

            Recovered_40.silhouette(var2, var14, var1.partialTicks);
         }

         String var15 = this.healthBar.getString();
         if (S.d("5guYazwo", 1797705882).equals(var3) || S.d("FLVocxbjayQ=", 2139517088).equals(var3) || !S.d("vNJHS4L2r/k=", -474782054).equals(var15)) {
            boolean var17 = this.glow.getBoolean();
            WorldDraw.begin(true);

            try {
               for (EntityPlayer var7 : var2.field_71441_e.field_73010_i) {
                  if (this.shown(var2, var7)) {
                     if (S.d("5A8Y8Xv+", -1162372397).equals(var3)) {
                        int[] var8 = this.colours(var2, var7);
                        AxisAlignedBB var9 = WorldDraw.box(var7, var1.partialTicks, 0.1);
                        int var10 = Math.round(this.fill.getInt(12) * 2.55F);
                        if (var10 > 0) {
                           WorldDraw.fill(var9, WorldDraw.withAlpha(var8[0], var10), WorldDraw.withAlpha(var8[1], var10));
                        }

                        WorldDraw.box(var9, var8[0], var8[1], 1.0F, var17);
                     } else if (S.d("RluwA+mHOys=", -8032501).equals(var3)) {
                        int[] var20 = this.colours(var2, var7);
                        double[] var21 = WorldDraw.at(var7, var1.partialTicks);
                        WorldDraw.ring(var21[0], var21[1] + 0.05, var21[2], 0.6, var20[0], 1.0F, var17);
                     }

                     if (!S.d("nKoiRnQmav0=", -137921845).equals(var15)) {
                        healthBar(var2, var7, var1.partialTicks, S.d("V7yu5oDddZPdCA==", -842024508).equals(var15), var17);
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
      Minecraft var2 = Minecraft.func_71410_x();
      if (this.on()) {
         if (S.d("hxvLZRYUWQK+GusxZL0=", -1176297598).equals(this.mode.getString())) {
            Recovered_40.composite(var1.resolution.func_78326_a(), var1.resolution.func_78328_b(), this.glow.getBoolean(), this.outlineWidth.getInt(2), 1.0F);
         } else if (!this.boxes.isEmpty()) {
            boolean var3 = this.glow.getBoolean();
            boolean var4 = S.d("8luL38fuWEm1pafvydI=", -1027205767).equals(this.mode.getString());
            int var5 = Math.round(this.fill.getInt(12) * 2.55F);

            for (Object[] var7 : this.boxes) {
               EntityPlayer var8 = (EntityPlayer)var7[0];
               float[] var9 = (float[])var7[1];
               int[] var10 = this.colours(var2, var8);
               if (var4) {
                  corners(var9[0], var9[1], var9[2], var9[3], var10[0], var10[1], var3);
               } else {
                  rectangle(var9[0], var9[1], var9[2], var9[3], var10[0], var10[1], var5, var3);
               }
            }

            GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
         }
      }
   }

   private static void healthBar(Minecraft var0, EntityPlayer var1, float var2, boolean var3, boolean var4) {
      float var5 = Math.max(0.0F, var1.func_110143_aJ());
      float var6 = Math.max(0.0F, var1.func_110139_bj());
      float var7 = var1.func_110138_aP();
      float var8 = var7 + var6;
      float var9 = var8 <= 0.0F ? 0.0F : Math.min(1.0F, var5 / var8);
      float var10 = var8 <= 0.0F ? 0.0F : Math.min(1.0F, (var5 + var6) / var8);
      double[] var11 = WorldDraw.at(var1, var2);
      double var12 = -0.05;
      double var14 = var1.field_70131_O + 0.1;
      double var16 = 0.6;
      double var18 = var16 + (var3 ? 0.1 : 0.045);
      double var20 = var12 + (var14 - var12) * var9;
      double var22 = var12 + (var14 - var12) * var10;
      int var24 = HudStyle.healthBlend(var7 <= 0.0F ? 0.0F : var5 / var7);
      GlStateManager.func_179094_E();
      GlStateManager.func_179137_b(var11[0], var11[1], var11[2]);
      GlStateManager.func_179114_b(-var0.func_175598_ae().field_78735_i, 0.0F, 1.0F, 0.0F);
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
         GlStateManager.func_179121_F();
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

         GlStateManager.func_179121_F();
      }
   }

   private static void line(double var0, double var2, double var4, int var6) {
      if (!(var4 <= var2)) {
         Tessellator var7 = Tessellator.func_178181_a();
         WorldRenderer var8 = var7.func_178180_c();
         var8.func_181668_a(1, DefaultVertexFormats.field_181706_f);
         WorldDraw.col(var8, var0, var2, 0.0, var6);
         WorldDraw.col(var8, var0, var4, 0.0, var6);
         var7.func_78381_a();
      }
   }

   private static void quad(double var0, double var2, double var4, double var6, int var8) {
      Tessellator var9 = Tessellator.func_178181_a();
      WorldRenderer var10 = var9.func_178180_c();
      var10.func_181668_a(7, DefaultVertexFormats.field_181706_f);
      WorldDraw.col(var10, var0, var2, 0.0, var8);
      WorldDraw.col(var10, var4, var2, 0.0, var8);
      WorldDraw.col(var10, var4, var6, 0.0, var8);
      WorldDraw.col(var10, var0, var6, 0.0, var8);
      var9.func_78381_a();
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
