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

public final class Recovered_1q extends Mod {
   public static final String BOX = S.d("kMV/ZGD9", 345709915);
   public static final String TWO_D = S.d("YKQ6qg==", -1769714833);
   public static final String CORNERS = S.d("F5BtZzN32ZD9G9EYcqk=", 1797431173);
   public static final String RING = S.d("lGS/ZKicpyA=", -213288979);
   public static final String OUTLINE = S.d("q1UmdKwIoW+vmcm4njc=", 784672289);
   public static final String THEME = S.d("qyvHsRd1zsbBCQ==", 714348873);
   public static final String TEAM = S.d("I/T4iTms9Xk=", -225447477);
   public static final String HEALTH = S.d("ydwS4nL1JMX13Q6h", 683312639);
   public static final String NONE = S.d("1BWj6ldgpdI=", 389794687);
   public static final String THIN = S.d("DOcpYDJf+1A=", 1539466284);
   public static final String THICK = S.d("vLQJXM4PYfonjw==", 1935384752);
   private final Property mode;
   private final Property colour;
   private final Property fill;
   private final Property healthBar;
   private final Property glow;
   private final Property teammates;
   private final Property range;
   private final Property outlineWidth;
   private final List<Object[]> boxes = new ArrayList<>();

   public Recovered_1q(Configuration var1) {
      super(
         var1,
         S.d("NLm90+Kl", -1027184917),
         S.d("14IKmIxarYCaqui8", 1482665754),
         S.d("OThPNVtDv1bIQJqSVk4oMQyJ/JSNBkjgXB+/DjTaWks0VwkvFgMpRGLm2i8xQ0GKiYllSfwJapGQENh7OCohTC6J", 696452713)
      );
      this.mode = this.mode(
         S.d("VXe5QpgHDOk=", 1134621765),
         S.d("OL9pbARcP34=", -271463674),
         S.d("SAEx6f1E", -367755077),
         new String[]{
            S.d("ZsU1pZmK6PI=", -250981882),
            S.d("HRZyI4WU", 499543156),
            S.d("H7wf3w==", -1955305609),
            S.d("kIGKZzSIN05+T5tWeEY=", 599667479),
            S.d("cupg0ChOgKo=", 1166969268),
            S.d("A5EdGL6jLJz9a7n4lK0=", -1523744402)
         },
         S.d(
            "j0AblEFZsidjvD69OYDnp5C1ohV79oMs7i5U9anF0pE4qk/5SpYfLKI8Z5zP1gsAuUoEfjRPSge8U+b9/vw55Qba9CAYPCNZqewx1GwAB+IRJ0D7ZdHjQq3+xVB54fN/rVb9soGxmsZIL/tG3tpNnUj+HgR6uhcl0GyqQYxOB1zNocQiIwZg9ZOqVy84NbVZo0qZW5VtJ9fTvlnEEcxH5tpKO0HYcE2IYJIPlCjcIKxwVxAQienTS/8Jiyg6xmNtAIoGseFeDs8cilA83itbXi/GrrFxSuVilNrkFwLrRvzBpYjSPior9MHiDQfid3SEc0FoilNDifR5NQXMnCrCgSNZs2cuhz91QwO7B0ETVIfRlsJIsSBp4Dl/ABWK/zKdia2vehS+PwYScfDUmXgE5t1yHzc5F+iqxbnEnuKEVldzFKWDAQ17vIu6YQk32ogAJ54bBuAWpfzsrRdjVMt2FC6A3E53gTkn0W7n6aTGGEoV1D/q",
            1458095455
         )
      );
      this.colour = this.mode(
         S.d("6EY3s9oPeys=", -947585521),
         S.d("mxikrTJoDypKVpi/", 1730985629),
         S.d("kzbLsDo4n2B+fA==", 2114803310),
         new String[]{S.d("J9HFoECaTb0GVw==", -950927958), S.d("gBSR8wYZcZg=", 1976312241), S.d("zJeiLHNLxeuc+IXU", -495265804)},
         S.d(
            "upwSLQDDnsd7lrseemoR/fJ8H6ZtspvZ6N2KcK4zb9zTrukmkfjzMRPBw+YH7f/3s/REHA45jdLAp3IifoFLlaE2cyMGj8STYdGUD6V+iug+nEVXH92MKcusj8HkwIdA1jgOye5ckzosZS7OykwA1Nv4jd+UNEgN+I28s9nWjXDBURP+48gr8vgr8xOAuB3rGMD5vwRaVvTB+ubgHQ4wxf6bTNNLDOaGlcWLmsaLXgk+/cRbm5MCKmlFy2/BPK7S6uPXc3NerXnmyp3DI3NVuQ==",
            -1069724423
         )
      );
      this.fill = this.num(
         S.d("te3r088f0us=", -1795726241),
         S.d("AYICQ7Siyd4=", 251089154),
         12,
         0,
         100,
         S.d("hpg=", -198041494),
         S.d("6eSGIIGSMlUWF3V5wSPBSQWw+Ab+ogjy95x8XInZnjyaFw==", -1596360892)
      );
      this.shownWhen(this.fill, this.whenMode(this.mode, S.d("GON2jDdr", -515959495), S.d("2DY2Yg==", -371882755)));
      if (var1.getCategory(this.cat).containsKey(S.d("TSpzAvs6PMNeQ8Q0jOkDj4iUKJo=", -1376733467))
         && var1.getCategory(this.cat).get(S.d("EyJgarXtKXUGKuLhljiME/FU2kA=", -506377006)).isBooleanValue()) {
         var1.getCategory(this.cat).remove(S.d("lYNWJzOqagS1l7RqmaHD/oTC000=", -1410583177));
      }

      this.healthBar = this.mode(
         S.d("3ojm8IYopTA=", 901217244),
         S.d("zOw7DZ2ewOaw0qRGm2eogCotsHI=", 987027059),
         S.d("0adzAoP+6JI=", 2006615393),
         new String[]{S.d("/PUSBPlEwNk=", -1826685200), S.d("rs3itTeXt7U=", 1389914261), S.d("6aIjOUphcGWHpA==", -680515204)},
         S.d(
            "RYiHUH/+3DOXSg19mMsWTR9vLbEFXS6+6GtGLZp6Vw8nGarvVvSedhIC2vR2Yt8Owr/7H2Q8iXWheZv26ttr8Mho88iMOz2aomkdrGs90UgCytGpApaXGbNTmXqhGp4SBSDgunbr2C6swyyG0xwy0ISaGLNJMsGE0MHisn9RM6OxJmrRNX3pzqEe8upotSmMnzFA5jaLiR1mX6n7vetrrFhxl0I=",
            -2072232442
         )
      );
      this.glow = this.bool(
         S.d("5pQBoiYW3fg=", -891164567),
         S.d("cuPaj0KYfuc=", 287544999),
         true,
         S.d("5+HOoVOkYc6ETuRbkryIdD1AgS/ombKEY9fslH5WEB3y1F7uP1SH80Qd+NSgMKH122w5Sg==", 230726711)
      );
      this.outlineWidth = this.num(
         S.d("pPTjknxub4o=", 159698070),
         S.d("Z9LoohmVS0YY/SBL/rFW+Gj6y60fzudAcQg=", -370114774),
         2,
         1,
         6,
         S.d("/LSCvA==", 1959396885),
         S.d("D1T8To4pL69/BtzBzz4sCVeH5ytzb9tC2QYyIdRwNs9Q64CmS688Vw7yk3Hz+GtXGlw=", 515859039)
      );
      this.shownWhen(this.outlineWidth, this.whenMode(this.mode, S.d("Lc8RXwAgkPZkLz1ym9U=", -1317083832)));
      this.teammates = this.bool(
         S.d("bQ8ge3CKNG9pZ5hNPC8=", 2132395470),
         S.d("q2X2tHw7adKvcbJ7t21/4OUx", -171490382),
         false,
         S.d("2VnwYVTBpYVK1s2BAJbX8QUnnOdwB6lxSrC46VoiAwFtE/IQcsjP9AEZwk23oTSc", -1091689435)
      );
      this.range = this.num(
         S.d("PsnNci1XAtr0CGltMgU=", -127863144),
         S.d("LfE6vYhGQwXvbg==", 1449733211),
         128,
         16,
         256,
         S.d("Q7i2QUiL29KyalRbDM0=", -878378593),
         S.d("E/2mfVQ2AeEJhUWviTTRLCZShFXARfAnkLqq3zJxkX/ZgTDjhS6c/byhIfQ=", 626361960)
      );
   }

   private boolean shown(Minecraft var1, EntityPlayer var2) {
      if (var2 == var1.thePlayer || var2.isDead || var2.deathTime > 0) {
         return false;
      } else if (var2.isInvisible() && !Snowy.instance.getAntiInvis().enabledProp().getBoolean()) {
         return false;
      } else if (Bots.isBot(var1, var2)) {
         return false;
      } else {
         return !this.teammates.getBoolean() && Teams.isTeammate(var1, var2) ? false : var1.thePlayer.getDistanceToEntity(var2) <= this.range.getInt(128);
      }
   }

   private int[] colours(Minecraft var1, EntityPlayer var2) {
      String var3 = this.colour.getString();
      if (S.d("ajIsQLNnID8=", -470032531).equals(var3)) {
         int var4 = teamColour(var1, var2);
         if (var4 != 0) {
            return new int[]{WorldDraw.lighten(var4, 0.35F), var4};
         }
      } else if (S.d("gsc/FBK28mYEhLeL", 878605714).equals(var3)) {
         float var6 = var2.getMaxHealth() <= 0.0F ? 0.0F : var2.getHealth() / var2.getMaxHealth();
         int var5 = HudStyle.healthBlend(var6);
         return new int[]{WorldDraw.lighten(var5, 0.3F), var5};
      }

      return new int[]{WorldDraw.themeTop(), WorldDraw.themeBottom()};
   }

   public static int teamColour(Minecraft var0, EntityPlayer var1) {
      if (!(var1.getTeam() instanceof ScorePlayerTeam)) {
         return 0;
      }

      String var2 = ((ScorePlayerTeam)var1.getTeam()).getColorPrefix();

      for (int var3 = var2.length() - 2; var3 >= 0; var3--) {
         if (var2.charAt(var3) == 167) {
            char var4 = Character.toLowerCase(var2.charAt(var3 + 1));
            if (S.d("GCsnr/sFRmVkWWGOAl35t18WnHAK7KoWY20Sh+Z/Lmk=", 499201042).indexOf(var4) >= 0) {
               return 0xFF000000 | var0.fontRendererObj.getColorCode(var4);
            }
         }
      }

      return 0;
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      this.boxes.clear();
      Minecraft var2 = Minecraft.getMinecraft();
      if (this.on() && var2.theWorld != null && var2.thePlayer != null) {
         String var3 = this.mode.getString();
         if (S.d("NYvNFrZlsoz9vFc/Y4A=", 333939234).equals(var3) || S.d("ztb7VA==", 660366205).equals(var3)) {
            WorldDraw.capture(var1);

            for (EntityPlayer var5 : var2.theWorld.playerEntities) {
               if (this.shown(var2, var5)) {
                  float[] var6 = WorldDraw.projectBox(WorldDraw.box(var5, var1.partialTicks, 0.1));
                  if (var6 != null) {
                     this.boxes.add(new Object[]{var5, var6});
                  }
               }
            }
         }

         if (S.d("PhOP9vfoBgeBui6m/O8=", 2033065351).equals(var3)) {
            ArrayList var14 = new ArrayList();

            for (EntityPlayer var18 : var2.theWorld.playerEntities) {
               if (this.shown(var2, var18)) {
                  var14.add(new Object[]{var18, this.colours(var2, var18)[0]});
               }
            }

            Recovered_1r.silhouette(var2, var14, var1.partialTicks);
         }

         String var15 = this.healthBar.getString();
         if (S.d("vyLl2T69", 1246934616).equals(var3) || S.d("s8wSqD7fe0E=", -664060123).equals(var3) || !S.d("Cfmg3s2Jvso=", 598016496).equals(var15)) {
            boolean var17 = this.glow.getBoolean();
            WorldDraw.begin(true);

            try {
               for (EntityPlayer var7 : var2.theWorld.playerEntities) {
                  if (this.shown(var2, var7)) {
                     if (S.d("vb7bpgC2", 1267275123).equals(var3)) {
                        int[] var8 = this.colours(var2, var7);
                        AxisAlignedBB var9 = WorldDraw.box(var7, var1.partialTicks, 0.1);
                        int var10 = Math.round(this.fill.getInt(12) * 2.55F);
                        if (var10 > 0) {
                           WorldDraw.fill(var9, WorldDraw.withAlpha(var8[0], var10), WorldDraw.withAlpha(var8[1], var10));
                        }

                        WorldDraw.box(var9, var8[0], var8[1], 1.0F, var17);
                     } else if (S.d("+UgB3NOZGoI=", -1885029348).equals(var3)) {
                        int[] var20 = this.colours(var2, var7);
                        double[] var21 = WorldDraw.at(var7, var1.partialTicks);
                        WorldDraw.ring(var21[0], var21[1] + 0.05, var21[2], 0.6, var20[0], 1.0F, var17);
                     }

                     if (!S.d("gGwVCeGUIzc=", 624911880).equals(var15)) {
                        healthBar(var2, var7, var1.partialTicks, S.d("cpjXH4spp/+RFA==", -312733117).equals(var15), var17);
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
      Minecraft var2 = Minecraft.getMinecraft();
      if (this.on()) {
         if (S.d("Ky/VJ6TBIWdfOI59ado=", 1661200584).equals(this.mode.getString())) {
            Recovered_1r.composite(
               var1.resolution.getScaledWidth(), var1.resolution.getScaledHeight(), this.glow.getBoolean(), this.outlineWidth.getInt(2), 1.0F
            );
         } else if (!this.boxes.isEmpty()) {
            boolean var3 = this.glow.getBoolean();
            boolean var4 = S.d("24prtxKe/nT+SJVKU64=", 1807848169).equals(this.mode.getString());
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

            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         }
      }
   }

   private static void healthBar(Minecraft var0, EntityPlayer var1, float var2, boolean var3, boolean var4) {
      float var5 = Math.max(0.0F, var1.getHealth());
      float var6 = Math.max(0.0F, var1.getAbsorptionAmount());
      float var7 = var1.getMaxHealth();
      float var8 = var7 + var6;
      float var9 = var8 <= 0.0F ? 0.0F : Math.min(1.0F, var5 / var8);
      float var10 = var8 <= 0.0F ? 0.0F : Math.min(1.0F, (var5 + var6) / var8);
      double[] var11 = WorldDraw.at(var1, var2);
      double var12 = -0.05;
      double var14 = var1.height + 0.1;
      double var16 = 0.6;
      double var18 = var16 + (var3 ? 0.1 : 0.045);
      double var20 = var12 + (var14 - var12) * var9;
      double var22 = var12 + (var14 - var12) * var10;
      int var24 = HudStyle.healthBlend(var7 <= 0.0F ? 0.0F : var5 / var7);
      GlStateManager.pushMatrix();
      GlStateManager.translate(var11[0], var11[1], var11[2]);
      GlStateManager.rotate(-var0.getRenderManager().playerViewY, 0.0F, 1.0F, 0.0F);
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
         GlStateManager.popMatrix();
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

         GlStateManager.popMatrix();
      }
   }

   private static void line(double var0, double var2, double var4, int var6) {
      if (!(var4 <= var2)) {
         Tessellator var7 = Tessellator.getInstance();
         WorldRenderer var8 = var7.getWorldRenderer();
         var8.begin(1, DefaultVertexFormats.POSITION_COLOR);
         WorldDraw.col(var8, var0, var2, 0.0, var6);
         WorldDraw.col(var8, var0, var4, 0.0, var6);
         var7.draw();
      }
   }

   private static void quad(double var0, double var2, double var4, double var6, int var8) {
      Tessellator var9 = Tessellator.getInstance();
      WorldRenderer var10 = var9.getWorldRenderer();
      var10.begin(7, DefaultVertexFormats.POSITION_COLOR);
      WorldDraw.col(var10, var0, var2, 0.0, var8);
      WorldDraw.col(var10, var4, var2, 0.0, var8);
      WorldDraw.col(var10, var4, var6, 0.0, var8);
      WorldDraw.col(var10, var0, var6, 0.0, var8);
      var9.draw();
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
