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
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public final class Recovered_1y extends Mod {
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
   public static final String HEARTS = S.d("tefewyYytTxDlqTGOjbpFSFIYMJLPA==", -1528839058);
   public static final String HP = S.d("/xTvCtgrGrQLGsR5QTQ=", -1781505568);
   public static final String MINECRAFT = S.d("AgenOMQRRxHCI2rWdmaxYdUO", -1214687384);
   public static final String THEME = S.d("PxSSS75soJV88w==", -688272087);
   public static final String LEFT = S.d("61sOaBs0k0c=", 1608049252);
   public static final String RIGHT = S.d("yihjGl+c36bTnw==", 465078375);
   private final List<Recovered_1y.Anchor> anchors = new ArrayList<>();
   private int anchorCount;
   private final double[] atTmp = new double[3];
   private final float[] screenTmp = new float[2];
   private final List<ItemStack> gearTmp = new ArrayList<>();
   private static final Comparator<Recovered_1y.Anchor> FAR_FIRST = new Comparator<Recovered_1y.Anchor>() {
      public int compare(Recovered_1y.Anchor var1, Recovered_1y.Anchor var2) {
         return Double.compare(var2.dist, var1.dist);
      }
   };
   private static final float GEAR_SCALE = 0.75F;

   public Recovered_1y(Configuration var1) {
      super(
         var1,
         S.d("PIg/QEnj9JnfebsjlRFwrNRA", -1079608113),
         S.d("kNjVVMnfUGwZsrwz", -564452889),
         S.d(
            "RuvwDSgT9TVjIE2vl+0qSUAIqTNsCIJbb1JIm/Bw/fDRfXo8YTItfcY6DwsKDcz45Ll3k0olwmPSf/vFZSZ7XHADUC7sYj9saa3u+jf04rGkSfJE0yv4+wFHJucUxbRyF+o6pA/CA3/Znh/9fWAsmNtD",
            1707386456
         )
      );
      this.scale = this.num(
         S.d("6WvH1V7k", -2109720684), S.d("6op1qzSLyfJdEQ==", 1797285460), 100, 25, 200, S.d("jxQ=", 40931704), S.d("bejttT/U4uTNL4VlDgBf9Lny", -468889935)
      );
      this.distanceScale = this.bool(
         S.d("6Ttlhd4J", 1862260061),
         S.d("rhGNskQ78wKSYcoq/lRxjVzIjoGnde9OeiGYOQ==", 449671993),
         true,
         S.d("eAWk7tjetUr/UOg4yZbLqqLeZYLqUgP8hYkW2iihUoqSZGQjuUOfhs1XpBurchiWKysJUQ==", 347601951)
      );
      this.range = this.num(
         S.d("zFSC6bb9", 908217067),
         S.d("8WgsQQPI7e0cOA==", 1824882118),
         96,
         16,
         256,
         S.d("Yp/AnLIFZOYAQzi74v8=", 1357023531),
         S.d("3z/I+ChbsVxXJWDEJcL3y+UYGq2xDfAJbOOyc7ycVKhuYTPRSxEsJXlHTCE=", 1278868208)
      );
      this.font = this.mode(
         S.d("FiG7yLOh", -1549264652),
         S.d("K/SwFFwAvFs=", -1387379013),
         S.d("7mkHCrUo8KgTooO73KffSqMo", -2145905552),
         HudStyle.fonts(),
         S.d("NDyhajRTK5H91Ir9Iu5C3++s", -825802925)
      );
      this.background = this.bool(
         S.d("Tnrr8gbI", -1014014550),
         S.d("0R0E/v0NM5CBv6VYYpZHEcARVKs=", -879460148),
         true,
         S.d("SrLSIQAJgAkRZtRXMAHIAAVWOUaf4qXS+714Fny20K/M9bVjXUZ/6MF05/qtlKYHym/3ig5hhhE=", -1967132373)
      );
      this.backgroundStyle = this.mode(
         S.d("FXMAOGRD", 2140142838),
         S.d("hKSv9QyG5Lw+evU/sbL4oGOia1MjJjQ2cSjtjnmy6xw=", -1062323771),
         S.d("y6Kn3y5uEQn0Gva+d/9RKkfG", -1114786748),
         new String[]{S.d("yC/DFl4vhoP8xA+IOioQ0pvS", 142222558), S.d("8xDPtfpH/3aW6Q==", -1988919548)},
         S.d(
            "vUb52g0IROf8eLgovUGsDf/dXO8ai0pjiY8cTLg5ewjprkyLx+Z1fcrzoOosjnNLOi/0XJ6L2Z+VFW3CnUkO+RPwH1Vwp4+cXxMJ5PJ1zBVtkDyxcEjb+gpdKYY372C9uhHIkldbugdQKImKpqfBFvvNUMmA4cmJUMHUKd+j9y5kWcEZX6Hk+TLd0tC50zvVEgfgFsZwPvX0eYL5qxFVBd19nQSRH876SuRyDspfNSlZmPnLX8oY1pj+qTy4HA==",
            1637845235
         )
      );
      this.shownWhen(this.backgroundStyle, this.whenOn(this.background));
      this.opacity = this.num(
         S.d("+d1l43JW", 774036346),
         S.d("86MCFySayk+EOLPdy9E=", 918367279),
         85,
         0,
         100,
         S.d("cBo=", -409510761),
         S.d("gL6XidTCVxTBufZIZK/4paDObQjwfUxmdrNtLMFrWKMRKyxUrFU=", -46895292)
      );
      final Mod.Shown var2 = this.whenOn(this.background);
      final Mod.Shown var3 = this.whenMode(this.backgroundStyle, S.d("smX8Rffh0F9zfQ==", -1497272730));
      this.shownWhen(this.opacity, new Mod.Shown() {
         @Override
         public boolean shown() {
            return var2.shown() && var3.shown();
         }
      });
      this.rounding = this.num(
         S.d("wPBINJOC", 7266542),
         S.d("MmX1CPgeYLC9S0JNztPmCw==", -2082930582),
         55,
         0,
         100,
         S.d("JwU=", -1566123832),
         S.d("XNl4bM3EbVOflOS63196i5c5O4g92O8xJ4jINOTVCr3V/kFFT6wyT3Ofqkn1G4b0o8iCqfoaQZZbjnm5TwD3228QE9YM5QKNnt4=", -289860746)
      );
      this.shownWhen(this.rounding, new Mod.Shown() {
         @Override
         public boolean shown() {
            return var2.shown() && var3.shown();
         }
      });
      this.glow = this.bool(
         S.d("b7PJ15Ux", -1592312746),
         S.d("226gQJfz+nw=", 1554216914),
         true,
         S.d("SF1Kd8iNOp2yaevzfGl9WX+qUwGBz/0T8W+tA/l3dbobpgwcR0lTfH9xTK4KJRQN1Aw=", -1367224459)
      );
      var1.getCategory(this.cat).remove(S.d("zZalUCPqvwiqJw==", 360909218));
      this.face = this.bool(
         S.d("4mGnK35fBEo=", 1359378834), S.d("yh086hN/sns=", 1574878446), true, S.d("zrQlFOkf86A2xeol9/DFIkWaH4rih5F9B98HHnCRXUTzIg==", -1524708530)
      );
      this.health = this.bool(
         S.d("qMeMzbNP/JI=", 692953021), S.d("hnXNJKJRekRvl9qw", 626809987), true, S.d("3wck9XkJODjo8FoFuwY3tCvvhMa6GWkx0JXy6W62yvGEPamPlh4=", -2108887011)
      );
      this.healthUnit = this.mode(
         S.d("7fnkLHdNOus=", -1209704254),
         S.d("CsOs+0z0aYYh0SdmYxchtzOz", -1510519538),
         S.d("Q4iHmcxpMejHST6IWP7et8o4Qx74PA==", -378101568),
         new String[]{S.d("EHcJYLXuGnaB3FMet29dq3WQY68xqA==", 1862087856), S.d("oxhwSTrGI621bZyZ81M=", -1251151535)},
         S.d(
            "coJBG9jjN6/vLW3fmzXziekdRVcFSO1lEJeQNGrDucXCGzD9OJg0dIRNvmMVLqSvwAuqdovt9+dR/8Yj3Hur+3TP82ESX5lFLzLixzoUJGI3yIu116b4Wi/wnn3ybX4G5YtaCbJanP79Sn9+Mq0Qw0iSyqvYsd5+BTTWMRiOXAzu5KFN94ev/Rb1++f9GGiqEag=",
            122306335
         )
      );
      this.shownWhen(this.healthUnit, this.whenOn(this.health));
      this.heartIcon = this.bool(
         S.d("sJm2UdMcAKo=", 2066273502),
         S.d("mMBaNnHM+ZjLu56YRDaYBWwlWSk=", 12788960),
         true,
         S.d(
            "MzUNyUqM0CHHCJAr29368bd+roF17nmMf9XIs0499frutRwMWtVRLIIVX4FnEGRTrmGis4CKe+BKWQ3Ljx55RGNb1mtjEBwHDh7/vug9WBTioFM9PfyH02iB8hwSTdgZhtYxz4q81WxDFskEzozM/pdAaaw=",
            343294581
         )
      );
      this.shownWhen(this.heartIcon, this.whenOn(this.health));
      this.healthSide = this.mode(
         S.d("M2NnbxDe3Qc=", -2063437612),
         S.d("r7D/22aYiolh1BhCkzJUtzLQJ4cGuA==", -260037136),
         S.d("xm+DlEgax+iRLA==", 1595740418),
         new String[]{S.d("2Qc2+lTmB1M=", 950869695), S.d("j1Qiy37BHB6+uQ==", 355835582)},
         S.d("WdnU/4vpArD2lGPQieQ0stXsvWk+IQ8rIuf6frn+UIWqqtevX16kbtjXzrlZqj598zX7k8ioibSg2UT17eo7nF4UOa7SzwobXkakJDw3lLfts/h6", 419028817)
      );
      this.shownWhen(this.healthSide, this.whenOn(this.health));
      this.healthBar = this.bool(
         S.d("0ZmpkUnlwQk=", -1209893384),
         S.d("z+JqFIMggcLNCZ7KVhv8/1jW06w=", 1283482943),
         true,
         S.d("2ErHyK8rLfsR99MUB6cHM4Ngwa2S+lwUYcarcZjvKTJpNFjRstEUveMLxbx+qjmlRMoyMDuZ6O2CeDmn", 861252785)
      );
      this.distance = this.bool(
         S.d("Ap8fhlksEc8=", 1564189344),
         S.d("qJRFCbZ6enRmcF5U49gmUA==", 515348202),
         false,
         S.d("URWgs5XQeVUpihl3kptWE2CuTEYXCBLmMdytPRRJlIj/3tYOO5uo0CBA", 123808553)
      );
      this.armour = this.bool(
         S.d("OyTsc9kpM5w=", 1014714515),
         S.d("7EYLX7BX004NAEzg", 1942526987),
         true,
         S.d("luHgMs6YUy+DCmy9hAP07rFRyvuCCKz7hueZ5m7UVG5Wn1DKh4OsL0hejQn+SAxJwaEcTTx5/909yZDaTD143IdD", 1910081078)
      );
      this.teammates = this.bool(
         S.d("+7w9DIDS+w8=", 1235211188),
         S.d("7VBbYo/p/WtDd2tnoFJ7bILD", 774903415),
         true,
         S.d("d0oBLp+u19MiJ2GdVkdep4UWjNY2AY4mP48nc/l8YcALBIC2NM7YSObZYGdhJWwA", 924792528)
      );
      this.self = this.bool(
         S.d("RvISd26516I=", 379775396),
         S.d("faeV5UDJP8Lwm3u7fBEBYOWi", -1725414843),
         false,
         S.d("BIWWpFpsJ3Wwm/75UsmYfDRXDrwvjwbaGuh+bAsnCklGDIpj5ZMFCFsIjjwBl1UGXTTEA9XgrvLrPM6Q", 1221333481)
      );
   }

   private boolean tagged(Minecraft var1, EntityPlayer var2) {
      if (var2 != var1.thePlayer) {
         if (var2.isDead || var2.deathTime > 0) {
            return false;
         } else if (var2.isInvisible() && !Snowy.instance.getAntiInvis().enabledProp().getBoolean()) {
            return false;
         } else if (Bots.isBot(var1, var2)) {
            return false;
         } else {
            return !this.teammates.getBoolean() && Teams.isTeammate(var1, var2) ? false : var1.thePlayer.getDistanceToEntity(var2) <= this.range.getInt(96);
         }
      } else {
         return this.self.getBoolean() && var1.gameSettings.thirdPersonView != 0 && !var2.isDead;
      }
   }

   @Override
   protected boolean hidesName(EntityLivingBase var1) {
      return var1 instanceof EntityPlayer && this.tagged(Minecraft.getMinecraft(), (EntityPlayer)var1);
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      this.anchorCount = 0;
      Minecraft var2 = Minecraft.getMinecraft();
      if (this.on() && var2.theWorld != null && var2.thePlayer != null) {
         WorldDraw.capture(var1);

         for (EntityPlayer var4 : var2.theWorld.playerEntities) {
            if (this.tagged(var2, var4)) {
               WorldDraw.atInto(var4, var1.partialTicks, this.atTmp);
               double var5 = var4.height + (var4.isSneaking() ? 0.35 : 0.55);
               if (WorldDraw.projectInto(this.atTmp[0], this.atTmp[1] + var5, this.atTmp[2], this.screenTmp)) {
                  if (this.anchorCount == this.anchors.size()) {
                     this.anchors.add(new Recovered_1y.Anchor());
                  }

                  Recovered_1y.Anchor var7 = this.anchors.get(this.anchorCount++);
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
      Minecraft var2 = Minecraft.getMinecraft();
      if (this.on() && this.anchorCount != 0) {
         FontRenderer var3 = HudStyle.font(this.font.getString());

         for (int var4 = 0; var4 < this.anchorCount; var4++) {
            Recovered_1y.Anchor var5 = this.anchors.get(var4);
            EntityPlayer var6 = var5.player;
            double var7 = var5.dist;
            float var9 = (float)(10.0 / Math.max(var7, 0.001));
            float var10 = this.distanceScale.getBoolean() ? Math.max(0.25F, Math.min(1.0F, var9)) : Math.min(2.0F, Math.max(1.0F, var9));
            float var11 = var10 * this.scale.getInt(100) / 100.0F;
            GlStateManager.pushMatrix();
            GlStateManager.translate(var5.sx, var5.sy, 0.0F);
            GlStateManager.scale(var11, var11, 1.0F);
            this.drawTag(var2, var3, var6, var7);
            GlStateManager.popMatrix();
         }

         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   private void drawTag(Minecraft var1, FontRenderer var2, EntityPlayer var3, double var4) {
      float var6 = this.opacity.getInt(85) / 100.0F;
      boolean var7 = this.glow.getBoolean();
      String var8 = HudStyle.displayName(var3);
      float var9 = var3.getHealth();
      float var10 = Math.max(0.0F, var3.getAbsorptionAmount());
      float var11 = var3.getMaxHealth();
      boolean var12 = this.heartIcon.getBoolean();
      boolean var13 = S.d("j+4FJdaOv0JeEa6IC2fINV7dvzpu5w==", 1180636673).equals(this.healthUnit.getString());
      String var14 = this.health.getBoolean() ? HudStyle.health(var9, var13) : null;
      String var15 = var14 != null && var10 > 0.0F ? S.d("OP0=", -899230242) + HudStyle.health(var10, var13) : null;
      String var16 = this.distance.getBoolean() ? Math.round(var4) + S.d("ABc=", -1697871156) : null;
      int var17 = var2.FONT_HEIGHT;
      int var18 = this.face.getBoolean() ? 10 : 0;
      int var19 = var2.getStringWidth(var8);
      int var20 = var14 != null ? (var12 ? 9 : 0) + var2.getStringWidth(var14) + (var15 != null ? var2.getStringWidth(var15) : 0) : 0;
      int var21 = var16 != null ? var2.getStringWidth(var16) : 0;
      boolean var22 = S.d("gLj0k2AaMv9T4w==", 585945227).equals(this.backgroundStyle.getString());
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

      boolean var32 = S.d("FQFZ+l0bFJ4=", 625956231).equals(this.healthSide.getString());
      int var33 = HudStyle.healthBlend(var11 <= 0.0F ? 0.0F : var9 / var11);
      if (var32 && var14 != null) {
         var30 = drawHealth(var2, var30, var31, var17, var14, var15, var12, var33);
         var30 += var24;
      }

      var2.drawStringWithShadow(var8, var30, var31, -1);
      var30 += var19;
      if (!var32 && var14 != null) {
         var30 += var24;
         var30 = drawHealth(var2, var30, var31, var17, var14, var15, var12, var33);
      }

      if (var16 != null) {
         var30 += var24;
         var2.drawStringWithShadow(var16, var30, var31, HudStyle.textDim());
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
         Gui.drawRect(var6, var7, var8, var7 + 1, var5);
         Gui.drawRect(var6, var9 - 1, var8, var9, var5);
         Gui.drawRect(var6, var7 + 1, var6 + 1, var9 - 1, var5);
         Gui.drawRect(var8 - 1, var7 + 1, var8, var9 - 1, var5);
      }
   }

   private static float drawHealth(FontRenderer var0, float var1, float var2, int var3, String var4, String var5, boolean var6, int var7) {
      var0.drawStringWithShadow(var4, var1, var2, var7);
      var1 += var0.getStringWidth(var4);
      if (var5 != null) {
         var0.drawStringWithShadow(var5, var1, var2, -22016);
         var1 += var0.getStringWidth(var5);
      }

      if (var6) {
         var1 += 2.0F;
         Draw.icon(S.d("lV5FEq4C4UOdNtLwA74rJ1cZ", 1261706526), var1, var2 + (var3 - 7) / 2.0F - 0.5F, 7.0F, var5 != null ? -22016 : var7);
         var1 += 7.0F;
      }

      return var1;
   }

   private static void drawFace(Minecraft var0, EntityPlayer var1, float var2, float var3) {
      NetworkPlayerInfo var4 = var0.getNetHandler().getPlayerInfo(var1.getUniqueID());
      if (var4 != null) {
         var0.getTextureManager().bindTexture(var4.getLocationSkin());
         GlStateManager.enableBlend();
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.pushMatrix();
         GlStateManager.translate(var2, var3, 0.0F);
         Gui.drawScaledCustomSizeModalRect(0, 0, 8.0F, 8.0F, 8, 8, 10, 10, 64.0F, 64.0F);
         Gui.drawScaledCustomSizeModalRect(0, 0, 40.0F, 8.0F, 8, 8, 10, 10, 64.0F, 64.0F);
         GlStateManager.popMatrix();
      }
   }

   private void drawGear(Minecraft var1, EntityPlayer var2, float var3) {
      List var4 = this.gearTmp;
      var4.clear();
      if (var2.getHeldItem() != null) {
         var4.add(var2.getHeldItem());
      }

      for (int var5 = 3; var5 >= 0; var5--) {
         ItemStack var6 = var2.inventory.armorInventory[var5];
         if (var6 != null) {
            var4.add(var6);
         }
      }

      if (!var4.isEmpty()) {
         float var7 = -var4.size() * 16 * 0.75F / 2.0F;
         GlStateManager.pushMatrix();
         GlStateManager.translate(var7, var3 - 12.0F, 0.0F);
         GlStateManager.scale(0.75F, 0.75F, 1.0F);
         HudStyle.beforeItems();
         RenderHelper.enableGUIStandardItemLighting();

         for (int var8 = 0; var8 < var4.size(); var8++) {
            var1.getRenderItem().renderItemAndEffectIntoGUI((ItemStack)var4.get(var8), var8 * 16, 0);
            var1.getRenderItem().renderItemOverlays(var1.fontRendererObj, (ItemStack)var4.get(var8), var8 * 16, 0);
         }

         RenderHelper.disableStandardItemLighting();
         HudStyle.afterItems();
         GlStateManager.enableBlend();
         GlStateManager.popMatrix();
      }
   }

   private static final class Anchor {
      EntityPlayer player;
      float sx;
      float sy;
      double dist;

      private Anchor() {
      }
   }
}
