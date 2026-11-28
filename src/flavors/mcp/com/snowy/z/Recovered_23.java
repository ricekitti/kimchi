package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderGameOverlayEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.gui.Draw;
import com.snowy.gui.HudEditor;
import com.snowy.gui.HudMovable;
import com.snowy.gui.HudStyle;
import com.snowy.module.Mod;
import com.snowy.util.Bots;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C02PacketUseEntity.Action;

public final class Recovered_23 extends Mod implements HudMovable {
   public static final String SNOWY = S.d("Ef70LVbSPLLEiVWr", -943364255);
   public static final String CLASSIC = S.d("71JXvN1hD96QB73Tfkc=", -1610883207);
   public static final String MINIMAL = S.d("PdIibUSSRAKq6QzTNcs=", -725643376);
   public static final String HEARTS = S.d("LAl/HD57Zk5SRWT9VIKi26BzVWLteg==", 465134911);
   public static final String HP = S.d("LbMDrN+AQy7rLGi5pGc=", 979073847);
   private final Property style;
   private final Property font;
   private final Property scale;
   private final Property head;
   private final Property healthUnit;
   private final Property heartIcon;
   private final Property difference;
   private final Property armour;
   private final Property glow;
   private final Property opacity;
   private final Property hudX;
   private final Property hudY;
   private EntityPlayer target;
   private int lastHitId = -1;
   private long lastHitAt;
   private float shown;
   private float barHealth = -1.0F;
   private float trailHealth = -1.0F;
   private long trailHold;
   private long lastFrame;

   public Recovered_23(Configuration var1) {
      super(
         var1,
         S.d("ZDHcWzVSuyM/lmBc30+XVMJWowM=", -1760460404),
         S.d("OwkDnTqREEc3e+W5", -1257508106),
         S.d(
            "0XCp17lD/gWSRLwjRflz+CAK9kxl/RxI4ta0rx3KeQUHxmfpd1IHCnZnbHZyLmG67ONg/c7o5VeQQtDs5c0uzCy1SMObh/p2xJNl0hIxe291+W9mcH6XpdALh8nzCdosLHjxTLZOk2SBn3Vz6BMsyLm7T1M8VLrKr+oGBOeBifIfYNL5",
            1164445820
         )
      );
      var1.getCategory(this.cat).remove(S.d("P7tbQURV/vq8vcAM1Nk=", 1851622321));
      this.style = this.mode(
         S.d("NpH9cGlRwc8=", 573261450),
         S.d("r/ad4Y8TJ7j1qA==", 512747596),
         S.d("tC9c0x2vHGJESC7m", 641458747),
         new String[]{S.d("cBwJqxfxJFUJqKea", -1648563554), S.d("60Xg/JuBd2brrJEh6A0=", 82376888), S.d("5NO/ux31OAC7lXkBoBM=", -2068144334)},
         S.d(
            "khVwSOoathHLgfIgiuiPykqYgtiR5VqzEJU1AEcacsRZdeWoxDylF8FMJXNbMiPO5B/tEE8dGvZFuokuWM/p15eajO0QA142VGqv4U9/Y08lftY0OWfCmrk2fY+duaLfmTz/poORcPyPQUdFxBAKLlZvkzgMjZTkaqB+8eWmGU175HEta1MHAD4A/p/WmtRzOTgt84rIFKFPLzrrFVPXdyhZNQoQdIXHSa+BKg==",
            -549299433
         )
      );
      this.font = this.mode(
         S.d("O8axHkDe6F4=", -622959821),
         S.d("S8Khjf77bQs=", 2122597298),
         S.d("0madzXffdz7vxNfGlDnDL3Nn", 205393069),
         HudStyle.fonts(),
         S.d("52CtlO8uhy+cZ6IPGW2uogei19c=", 1703309685)
      );
      this.scale = this.num(
         S.d("bDMwIw3ZfQ8=", -16041142),
         S.d("aC1sBJ3y9ONU2g==", 1852506118),
         100,
         50,
         200,
         S.d("Tic=", -733280256),
         S.d("WZRJLIWTVxx7pLK/p2URXXxl0CY=", -390922447)
      );
      this.glow = this.bool(
         S.d("7AyOAZh31Cg=", -125453236),
         S.d("cxNqmX5Y+Hs=", 1382451463),
         true,
         S.d("jyBt/FCL1Ubrz1MNhXb6djIw3Ka4TRf8etdiJvVz15UNpIUXDTvMySYpDTIFd5en+pc=", 2078100966)
      );
      this.opacity = this.num(
         S.d("FXmr//DPHIQ=", -636537462),
         S.d("qdqBySsTgP6gej8iWRonOzmcKKfeO5Ei5dCCr3/gG5MG9eLh", 2018978328),
         100,
         0,
         100,
         S.d("+5Q=", 209853408),
         S.d("KS8dh2PiVXLPXWf3sigq/KsL+BOyN71Ot7R8akq5NlQjEIP5YsJiiSCNmWDJtJ/9rxd1suaELWI4L8TS1Qx568OVcL4pHg==", 1554904091)
      );
      this.shownWhen(this.opacity, this.whenMode(this.style, S.d("WEFPacUgbwCqvLSY", -818781091), S.d("2U+K6BUXFi87p3fsW80=", -1178317784)));
      this.head = this.bool(
         S.d("REubTDXEdNY=", 672109547), S.d("UUOp9MfVKzA=", -1529147103), true, S.d("tfdnxOo5PzDQojIcg7wjlTrD5G5ppyLthiYriiCFMrVuRQ==", -1345290090)
      );
      this.healthUnit = this.mode(
         S.d("R6yUwQRD3YU=", 1310647542),
         S.d("rM8x4GynisUv4RNLbaQCMfYw", -1689577405),
         S.d("nBNjCYju+eUd1KAbZd86RWQmFR3bmA==", 872127552),
         new String[]{S.d("m9c3zo3abbzp9wIBU7MztDEy+Dq1IQ==", -1373364765), S.d("F/XJ3U6hEF6NTilehVo=", 1647098780)},
         S.d(
            "96KIoFb2FzblhQ/uiQDL685SjDff89AObdALagPftS71HpCuecubDCxCzUvWUl70O8P7oNIjlW8EPShP/NcWnrjqjt7LoMVmMWREIEVX5zPYIGtIKuXnLLQHEH4d/2vc2+O2e+bKF9nkpellZmcXI95sYA+lh9YB/fEQytdZFLLHL+yvYwuw1jGBYrn9h1sztGQ=",
            34836119
         )
      );
      this.heartIcon = this.bool(
         S.d("Je33Jg23IP0=", 105040333),
         S.d("EA+TaoDNcqo49dKh0xn8fisAgE0=", -1332621399),
         true,
         S.d("c35uZTnqE0qSZhIOQwy0olq/07yPAoyslzYvsLXq2RtqQuTal0dQNON1sb4=", 2059606970)
      );
      this.difference = this.bool(
         S.d("6aOEUBjiRwM=", 1060562753),
         S.d("6/7r3wT2Z8tJFa2gQcB1wsVVplrWfw==", -389650513),
         true,
         S.d("EbDYIi+1o4cERoM9rcLOXSUOHBdrMtvl/s7UPZ6ONMbO+0ZySp4VF2UxQ7awICBTP+fMTvq5HepDXnt/SvL3Tn7VHqVbdQcB", 208414011)
      );
      this.armour = this.bool(
         S.d("kGFJ+Bly0u4=", -1497370725),
         S.d("85gXOEdlMHHrU76i", -500263274),
         true,
         S.d("KkI480iNsXo9JguFzmFS31y2zdn390ErPuOWThgKbDOxmtHi76tMJOiBOgccCruVdVusbfCd3zPLLGbvlTOhj4aP", -785383906)
      );
      this.hudX = var1.get(
         this.cat,
         S.d("+Aeksjjdw6TLrCr/sXr6v/a3WLviUAt2OCQ8+g==", 746501449),
         0.5,
         S.d("JFBItL+44XsOeQNKn+DD+v5fac4HjDWSq1oMb6bYxgnN3AknbQaV8eq6YTXnt1TnDLmnw22r5gQle8F6vbFJkRABFqG5ap+YBa1JCg==", 2071451802),
         0.0,
         1.0
      );
      this.hudY = var1.get(
         this.cat,
         S.d("3IhHWvaTMOdGqn1DDypmnmiWrYNjek2VWHP6mA==", -1072050305),
         0.66,
         S.d("RJpkZ4S4wxLmEdk203sqyCUBatav2wSNK6WTS3Dns+DgSASMiLzJACx/uSVAAn30kQL3mZFc5IIoIPYh/hK8wrDXmfMwdiHN", 693680302),
         0.0,
         1.0
      );
      this.hudX.global = true;
      this.hudY.global = true;
   }

   @Override
   public String suffix() {
      return this.style.getString();
   }

   @Override
   protected boolean onSend(Packet<?> var1) {
      if (var1 instanceof C02PacketUseEntity && ((C02PacketUseEntity)var1).getAction() == Action.ATTACK) {
         Entity var2 = ((C02PacketUseEntity)var1).getEntityFromWorld(Minecraft.getMinecraft().theWorld);
         if (var2 instanceof EntityPlayer && !Bots.isBot(Minecraft.getMinecraft(), (EntityPlayer)var2)) {
            this.lastHitId = var2.getEntityId();
            this.lastHitAt = System.currentTimeMillis();
         }
      }

      return false;
   }

   private EntityPlayer pick(Minecraft var1) {
      EntityPlayer var2 = Recovered_0.target();
      if (var2 != null) {
         return var2;
      }

      if (this.lastHitId != -1 && System.currentTimeMillis() - this.lastHitAt < 4000L && var1.theWorld != null) {
         Entity var3 = var1.theWorld.getEntityByID(this.lastHitId);
         if (var3 instanceof EntityPlayer && !var3.isDead && var1.thePlayer.getDistanceToEntity(var3) < 8.0F) {
            return (EntityPlayer)var3;
         }
      }

      return null;
   }

   private int[] size(EntityPlayer var1) {
      String var2 = this.style.getString();
      int[] var3;
      if (S.d("a3URo3So0s0qfCIfB3Y=", 494529686).equals(var2)) {
         var3 = new int[]{this.head.getBoolean() ? 140 : 110, 42};
      } else if (S.d("Vd+TYS1x7OQGJLl7ycw=", 1614997954).equals(var2)) {
         var3 = new int[]{this.head.getBoolean() ? 118 : 96, this.armour.getBoolean() ? 30 : 22};
      } else {
         var3 = new int[]{this.head.getBoolean() ? 150 : 116, this.armour.getBoolean() ? 46 : 38};
      }

      if (var1 == null) {
         return var3;
      }

      FontRenderer var4 = HudStyle.font(this.font.getString());
      int var5 = var4.getStringWidth(HudStyle.displayName(var1));
      int var6;
      if (S.d("xOFS7tsrLrrenyCTpmc=", -712486072).equals(var2)) {
         int var7 = this.head.getBoolean() ? 3 + (var3[1] - 4 - 6) + 5 : 4;
         var6 = var7 + var5 + (this.difference.getBoolean() ? 24 : 0) + 4;
      } else if (S.d("eb8Q8qJf2HTU5ywMYKw=", -1731437684).equals(var2)) {
         var6 = (this.head.getBoolean() ? 24 : 0) + var5 + 34;
      } else {
         int var9 = this.head.getBoolean() ? 6 + (var3[1] - 12) + 7 : 7;
         int var8 = this.difference.getBoolean() ? var4.getStringWidth(S.d("WPXHPT0Ewl2KF6NoeTk=", 364942317)) + 6 : 0;
         var6 = var9 + var5 + 2 + var8 + 7;
      }

      return new int[]{Math.max(var3[0], var6), var3[1]};
   }

   @SubscribeEvent
   public void onOverlay(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      long var3 = System.currentTimeMillis();
      float var5 = this.lastFrame == 0L ? 0.0F : Math.min(0.1F, (float)(var3 - this.lastFrame) / 1000.0F);
      this.lastFrame = var3;
      if (this.on() && var2.thePlayer != null && !var2.gameSettings.hideGUI && !(var2.currentScreen instanceof HudEditor)) {
         EntityPlayer var6 = this.pick(var2);
         if (var6 != null) {
            if (var6 != this.target) {
               this.barHealth = -1.0F;
            }

            this.target = var6;
         }

         this.shown = Math.max(0.0F, Math.min(1.0F, this.shown + (var6 != null ? var5 * 6.0F : -var5 * 4.0F)));
         if (!(this.shown <= 0.0F) && this.target != null) {
            int[] var7 = this.size(this.target);
            float var8 = this.scale.getInt(100) / 100.0F;
            int[] var9 = this.placeBox(
               var1.resolution.getScaledWidth(), var1.resolution.getScaledHeight(), Math.round(var7[0] * var8), Math.round(var7[1] * var8)
            );
            float var10 = 1.0F - (1.0F - this.shown) * (1.0F - this.shown);
            GlStateManager.pushMatrix();
            GlStateManager.translate(var9[0] + var7[0] * var8 / 2.0F, var9[1] + var7[1] * var8 / 2.0F, 0.0F);
            GlStateManager.scale(var8 * (0.92F + 0.08F * var10), var8 * (0.92F + 0.08F * var10), 1.0F);
            GlStateManager.translate(-var7[0] / 2.0F, -var7[1] / 2.0F, 0.0F);
            this.draw(var2, this.target, var10, var5);
            GlStateManager.popMatrix();
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         } else {
            if (this.shown <= 0.0F) {
               this.target = null;
            }
         }
      } else {
         this.shown = 0.0F;
      }
   }

   private void draw(Minecraft var1, EntityPlayer var2, float var3, float var4) {
      FontRenderer var5 = HudStyle.font(this.font.getString());
      float var6 = Math.max(1.0F, var2.getMaxHealth());
      float var7 = Math.max(0.0F, var2.getHealth());
      if (this.barHealth < 0.0F) {
         this.barHealth = var7;
         this.trailHealth = var7;
      }

      this.barHealth = this.barHealth + (var7 - this.barHealth) * Math.min(1.0F, var4 * 12.0F);
      if (var7 < this.trailHealth - 0.01F && System.currentTimeMillis() > this.trailHold) {
         this.trailHealth = this.trailHealth + (var7 - this.trailHealth) * Math.min(1.0F, var4 * 3.0F);
      } else if (var7 >= this.trailHealth) {
         this.trailHealth = var7;
      }

      if (var2.hurtTime == var2.maxHurtTime - 1) {
         this.trailHold = System.currentTimeMillis() + 350L;
      }

      String var8 = this.style.getString();
      if (S.d("sY/DI40W8SxwBkbtFB0=", 474474676).equals(var8)) {
         this.classic(var1, var5, var2, var3, var6, var7);
      } else if (S.d("LoI83mAppmkcsoPDbOM=", -863901000).equals(var8)) {
         this.minimal(var1, var5, var2, var3, var6, var7);
      } else {
         this.snowy(var1, var5, var2, var3, var6, var7);
      }
   }

   private void snowy(Minecraft var1, FontRenderer var2, EntityPlayer var3, float var4, float var5, float var6) {
      int[] var7 = this.size(var3);
      int var8 = var7[0];
      int var9 = var7[1];
      boolean var10 = this.glow.getBoolean();
      HudStyle.card(0.0F, 0.0F, var8, var9, 6.0F, var4 * this.opacity.getInt(100) / 100.0F, var10);
      int var11 = 7;
      if (this.head.getBoolean()) {
         int var12 = var9 - 12;
         Draw.round(5.0F, 5.0F, var12 + 2, var12 + 2, 4.0F, Math.round(80.0F * var4) << 24);
         drawFace(var1, var3, 6, 6, var12, var4);
         hurtFlash(var3, 6, 6, var12, var4);
         var11 = 6 + var12 + 7;
      }

      int var19 = var8 - 7;
      String[] var13 = this.difference(var1, var3);
      float var14 = var13 != null ? Math.max(16, var2.getStringWidth(var13[0] + S.d("WVg=", -1020278522) + var13[1]) + 6) : 0.0F;
      var2.drawStringWithShadow(var2.trimStringToWidth(HudStyle.displayName(var3), Math.round(var19 - var11 - var14 - 2.0F)), var11, 7.0F, fade(-1, var4));
      if (var13 != null) {
         int var15 = Integer.parseInt(var13[2]);
         Draw.round(var19 - var14, 5.5F, var14, var2.FONT_HEIGHT + 2, 3.0F, fade(var15 & 16777215 | 1073741824, var4));
         String var16 = var13[0] + S.d("oBo=", 817054037) + var13[1];
         var2.drawStringWithShadow(var16, var19 - var14 / 2.0F - var2.getStringWidth(var16) / 2.0F, 7.0F, fade(var15, var4));
      }

      int var20 = HudStyle.healthBlend(var6 / var5);
      float var21 = 9 + var2.FONT_HEIGHT;
      this.healthText(var2, var3, var11, var21, var20, var4);
      float var17 = var21 + var2.FONT_HEIGHT + 2.0F;
      float var18 = var19 - var11;
      Draw.round(var11, var17, var18, 3.0F, 1.5F, Math.round(69.0F * var4) << 24);
      if (this.trailHealth > this.barHealth) {
         Draw.round(var11, var17, var18 * Math.min(1.0F, this.trailHealth / var5), 3.0F, 1.5F, fade(-1862270977, var4));
      }

      HudStyle.bar(var11, var17, var18, 3.0F, this.barHealth / var5, var20, var4, var10);
      if (this.armour.getBoolean()) {
         drawGear(var1, var3, var11, var17 + 5.0F);
      }
   }

   private void classic(Minecraft var1, FontRenderer var2, EntityPlayer var3, float var4, float var5, float var6) {
      int[] var7 = this.size(var3);
      int var8 = var7[0];
      int var9 = var7[1];
      Gui.drawRect(0, 0, var8, var9, Math.round(160.0F * var4 * this.opacity.getInt(100) / 100.0F) << 24);
      int var10 = 4;
      byte var11 = 4;
      if (this.head.getBoolean()) {
         int var12 = var9 - var11 - 6;
         drawFace(var1, var3, 3, 3, var12, var4);
         hurtFlash(var3, 3, 3, var12, var4);
         var10 = 3 + var12 + 5;
      }

      String[] var17 = this.difference(var1, var3);
      int var13 = var8 - 4;
      int var14 = var13 - var10 - (var17 != null ? 24 : 0);
      var2.drawStringWithShadow(var2.trimStringToWidth(HudStyle.displayName(var3), var14), var10, 4.0F, fade(-1, var4));
      int var15 = HudStyle.healthBlend(var6 / var5);
      this.healthText(var2, var3, var10, 6 + var2.FONT_HEIGHT, var15, var4);
      if (var17 != null) {
         int var16 = Integer.parseInt(var17[2]);
         var2.drawStringWithShadow(var17[0], var13 - var2.getStringWidth(var17[0]), 4.0F, fade(var16, var4));
         var2.drawStringWithShadow(var17[1], var13 - var2.getStringWidth(var17[1]), 6 + var2.FONT_HEIGHT, fade(var16, var4));
      }

      if (this.armour.getBoolean()) {
         drawGear(var1, var3, var10, var9 - var11 - 12);
      }

      Gui.drawRect(0, var9 - var11, var8, var9, Math.round(128.0F * var4) << 24);
      if (this.trailHealth > this.barHealth) {
         Gui.drawRect(0, var9 - var11, Math.round(var8 * Math.min(1.0F, this.trailHealth / var5)), var9, fade(-1862270977, var4));
      }

      Gui.drawRect(0, var9 - var11, Math.round(var8 * Math.min(1.0F, this.barHealth / var5)), var9, fade(var15, var4));
   }

   private void minimal(Minecraft var1, FontRenderer var2, EntityPlayer var3, float var4, float var5, float var6) {
      int[] var7 = this.size(var3);
      int var8 = var7[0];
      byte var9 = 0;
      if (this.head.getBoolean()) {
         drawFace(var1, var3, 0, 0, 20, var4);
         hurtFlash(var3, 0, 0, 20, var4);
         var9 = 24;
      }

      int var10 = HudStyle.healthBlend(var6 / var5);
      String[] var11 = this.difference(var1, var3);
      String var12 = HudStyle.displayName(var3);
      var2.drawStringWithShadow(var2.trimStringToWidth(var12, var8 - var9 - 30), var9, 1.0F, fade(-1, var4));
      String var13 = HudStyle.health(var6 + var3.getAbsorptionAmount(), S.d("Zzy2dm6uPA8r1qdj3Gx+7si0ons7gQ==", -784320307).equals(this.healthUnit.getString()));
      float var14 = var8 - var2.getStringWidth(var13) - (this.heartIcon.getBoolean() ? 9 : 0);
      if (this.heartIcon.getBoolean()) {
         Draw.icon(S.d("C3G7JhTjrEZifhj2y4SvuxH5", -1000088479), var14, 1.0F, 7.0F, fade(var10, var4));
         var14 += 9.0F;
      }

      var2.drawStringWithShadow(var13, var14, 1.0F, fade(var10, var4));
      float var15 = var2.FONT_HEIGHT + 4;
      HudStyle.bar(var9, var15, var8 - var9, 2.0F, this.barHealth / var5, var10, var4, this.glow.getBoolean());
      if (var11 != null) {
         int var16 = Integer.parseInt(var11[2]);
         var2.drawStringWithShadow(var11[0] + S.d("MMI=", 1196153680) + var11[1], var9, var15 + 4.0F, fade(var16, var4));
      }

      if (this.armour.getBoolean()) {
         drawGear(var1, var3, var8 - 52.5F, var15 + 4.0F);
      }
   }

   private void healthText(FontRenderer var1, EntityPlayer var2, float var3, float var4, int var5, float var6) {
      String var7 = HudStyle.health(
         var2.getHealth() + var2.getAbsorptionAmount(), S.d("NYxoh5IMhpdpY6V63CoaYkUMiMFwpA==", 2124753027).equals(this.healthUnit.getString())
      );
      if (S.d("uZ/nA9DsOW0O7XL+p8U=", 2095895687).equals(this.style.getString())) {
         var1.drawStringWithShadow(var7, var3, var4, fade(var5, var6));
         if (this.heartIcon.getBoolean()) {
            Draw.icon(
               S.d("88NxRkxlqyIuVfR0oLLN9s6M", 686748728),
               var3 + var1.getStringWidth(var7) + 1.0F,
               var4 + (var1.FONT_HEIGHT - 7) / 2.0F - 0.5F,
               7.0F,
               fade(-45734, var6)
            );
         }
      } else {
         float var8 = var3;
         if (this.heartIcon.getBoolean()) {
            Draw.icon(S.d("V+myHG+zLRUPYfo/HIMLTZ5F", 1061525124), var8, var4 + (var1.FONT_HEIGHT - 7) / 2.0F - 0.5F, 7.0F, fade(var5, var6));
            var8 += 9.0F;
         }

         var1.drawStringWithShadow(var7, var8, var4, fade(var5, var6));
      }
   }

   private String[] difference(Minecraft var1, EntityPlayer var2) {
      if (this.difference.getBoolean() && var1.thePlayer != null) {
         float var3 = var1.thePlayer.getHealth() + var1.thePlayer.getAbsorptionAmount();
         float var4 = var2.getHealth() + var2.getAbsorptionAmount();
         float var5 = var3 - var4;
         boolean var6 = S.d("txatELQvfy5k7bx+3XCGP9Z/EhEXgw==", -1385628017).equals(this.healthUnit.getString());
         float var7 = var6 ? var5 / 2.0F : var5;
         String var8 = HudStyle.oneDecimal(Math.abs(var7));
         if (Math.abs(var5) < 1.0F) {
            return new String[]{S.d("MfA=", 1402403103), var8, String.valueOf(-11654)};
         } else {
            return var5 > 0.0F
               ? new String[]{S.d("MTw=", 1215688807), S.d("1Nk=", 328791786) + var8, String.valueOf(-9506656)}
               : new String[]{S.d("7Go=", 1360782570), S.d("XUY=", 1048406136) + var8, String.valueOf(-41105)};
         }
      } else {
         return null;
      }
   }

   private static void hurtFlash(EntityPlayer var0, int var1, int var2, int var3, float var4) {
      if (var0.hurtTime > 0) {
         float var5 = (float)var0.hurtTime / Math.max(1, var0.maxHurtTime);
         Draw.round(var1, var2, var3, var3, 2.0F, Math.round(144.0F * var5 * var4) << 24 | 16724032);
      }
   }

   private static int fade(int var0, float var1) {
      return Math.max(4, Math.round((var0 >>> 24) * var1)) << 24 | var0 & 16777215;
   }

   private static void drawFace(Minecraft var0, EntityPlayer var1, int var2, int var3, int var4, float var5) {
      NetworkPlayerInfo var6 = var0.getNetHandler() == null ? null : var0.getNetHandler().getPlayerInfo(var1.getUniqueID());
      if (var6 != null) {
         var0.getTextureManager().bindTexture(var6.getLocationSkin());
         GlStateManager.enableBlend();
         GlStateManager.color(1.0F, 1.0F, 1.0F, var5);
         Gui.drawScaledCustomSizeModalRect(var2, var3, 8.0F, 8.0F, 8, 8, var4, var4, 64.0F, 64.0F);
         Gui.drawScaledCustomSizeModalRect(var2, var3, 40.0F, 8.0F, 8, 8, var4, var4, 64.0F, 64.0F);
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   private static void drawGear(Minecraft var0, EntityPlayer var1, float var2, float var3) {
      GlStateManager.pushMatrix();
      GlStateManager.translate(var2, var3, 0.0F);
      GlStateManager.scale(0.62F, 0.62F, 1.0F);
      HudStyle.beforeItems();
      RenderHelper.enableGUIStandardItemLighting();
      int var4 = 0;
      ItemStack var5 = var1.getHeldItem();
      if (var5 != null) {
         var0.getRenderItem().renderItemAndEffectIntoGUI(var5, 0, 0);
         var4++;
      }

      for (int var6 = 3; var6 >= 0; var6--) {
         ItemStack var7 = var1.inventory.armorInventory[var6];
         if (var7 != null) {
            var0.getRenderItem().renderItemAndEffectIntoGUI(var7, var4 * 17, 0);
            var4++;
         }
      }

      RenderHelper.disableStandardItemLighting();
      HudStyle.afterItems();
      GlStateManager.enableBlend();
      GlStateManager.popMatrix();
   }

   @Override
   public double hudX() {
      return this.hudX.getDouble(0.5);
   }

   @Override
   public double hudY() {
      return this.hudY.getDouble(0.66);
   }

   @Override
   public void setHud(double var1, double var3) {
      this.hudX.set(var1);
      this.hudY.set(var3);
   }

   @Override
   public int[] previewSize(FontRenderer var1) {
      int[] var2 = this.size(Minecraft.getMinecraft().thePlayer);
      float var3 = this.scale.getInt(100) / 100.0F;
      return new int[]{Math.round(var2[0] * var3), Math.round(var2[1] * var3)};
   }

   @Override
   public void drawPreview(FontRenderer var1, int var2, int var3) {
      Minecraft var4 = Minecraft.getMinecraft();
      int[] var5 = this.size(Minecraft.getMinecraft().thePlayer);
      float var6 = this.scale.getInt(100) / 100.0F;
      if (var4.thePlayer == null) {
         HudStyle.card(var2, var3, var5[0] * var6, var5[1] * var6, 6.0F, 1.0F);
      } else {
         GlStateManager.pushMatrix();
         GlStateManager.translate(var2, var3, 0.0F);
         GlStateManager.scale(var6, var6, 1.0F);
         this.barHealth = -1.0F;
         this.draw(var4, var4.thePlayer, 1.0F, 0.0F);
         this.barHealth = -1.0F;
         GlStateManager.popMatrix();
      }
   }

   @Override
   public boolean scalable() {
      return true;
   }

   @Override
   public float hudScale() {
      return this.scale.getInt(100) / 100.0F;
   }

   @Override
   public void setHudScale(float var1) {
      this.scale.set(Math.max(50, Math.min(200, Math.round(var1 * 100.0F))));
   }
}
