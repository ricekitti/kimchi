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

public final class Recovered_3h extends Mod implements HudMovable {
   public static final String SNOWY = S.d("lkZH25AEfatIQaVD", -134259876);
   public static final String CLASSIC = S.d("3RkRaf5R3FH9j/6Ytrg=", -324608626);
   public static final String MINIMAL = S.d("AhjKoEm4xFzruwECH9Y=", 685400209);
   public static final String HEARTS = S.d("WgGbzlat8lluKdD7sob4dIR4ei4RjA==", -1359708909);
   public static final String HP = S.d("IEn6gPLnIps5mwuYVEE=", 695731264);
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

   public Recovered_3h(Configuration var1) {
      super(
         var1,
         S.d("SyIopf9s0xUOVjTwLTganaRXYT0=", 116687204),
         S.d("3igqLJyf1Z72bwNv", -1558349606),
         S.d(
            "bhyH3HF+ARre7+Cuj7PqpjPb2iQsgf0h2Dx80mPVRxkU0NDN26dxhGPg9k2brvgxGaxKBXohcj6oircUZ/j/R2Niou5E1QYLHNSfRcHmxKrsLQ5INVB3LOL+wsmSPtng6LTW6bqDUHs2SsEFRtgEQobvSZ0aMn2OggRRIXkxqqNG5m8K",
            1315079032
         )
      );
      var1.getCategory(this.cat).remove(S.d("mUOP8CoUTJ7xnzUAzmo=", 765860511));
      this.style = this.mode(
         S.d("gL3xxCELy8g=", 1933403795),
         S.d("8wSiLFxV6Vd/8Q==", 874003046),
         S.d("iR16VLSt9CvhOPKn", -21248339),
         new String[]{S.d("qQczGhPRxXA3o5Hp", -904404927), S.d("zsr+rSsfBuiWC91eru8=", -1210366291), S.d("dSDYn+1ckqSs1ixyXUw=", 1733704708)},
         S.d(
            "dDpKNHieEhoHlJbftjTIkqh0jpTbEyA+9T4uvdH8YqTou18FH+yz6mwGv5BCBj9AKkFSGkngPFpORDZGMOlm8dgOTmrFAvbZXoa6k/W+pT01v1DiaTbnbSh+kc6wC6FMZgApiZYhMcUr0BwanUt/llQGQTHnxKveOx3/XUIt49i6qKZYyzpG6l7gEWiGsaX03J5F5x1N/tMgOL9kJ/8u+nu9QTLAyFwzanQGgw==",
            2111452434
         )
      );
      this.font = this.mode(
         S.d("shqGGybjSCM=", 2123553378),
         S.d("e1LXCUb3xTY=", 1072079089),
         S.d("3N7TsVMkKnNBDwDwTm7kFSIc", 1197057523),
         HudStyle.fonts(),
         S.d("UB8YtUEBVD3HE3FLeg/oAaTJEWE=", -1149502088)
      );
      this.scale = this.num(
         S.d("YKpqenqoc+I=", 822573861),
         S.d("U0IYBWsaO7mZOg==", -1370865065),
         100,
         50,
         200,
         S.d("2io=", 1113473379),
         S.d("xfFH1VN/9YKF5rILDxHMyQbIdeM=", 1975673280)
      );
      this.glow = this.bool(
         S.d("vWn3e1ARSU4=", 1393211639),
         S.d("YXM9usXvy50=", 657096916),
         true,
         S.d("3gk3VA7lJbEibY9+4XOUCvkRgur9F1KqV/sVEj7lquw1hEiwUrZIhxfhdiPzLDwcMvA=", -985871248)
      );
      this.opacity = this.num(
         S.d("NyHXANGT2DA=", 1717153218),
         S.d("hb5f/EEuMAUV4hSIf5JyCnJUJ/ZjNvyJ5EDFYcppCxcVmBzM", 1440417179),
         100,
         0,
         100,
         S.d("tY0=", 1248749276),
         S.d("75JeaXWSZyE4tsnI6TeL6LE7Auv4zRldIKURVfvQbcY14tAQtze3RjcLqe5AyAOVdV6QWTV1QE4ww65Sgnh5asMwAkV2Ug==", -1164240565)
      );
      this.shownWhen(this.opacity, this.whenMode(this.style, S.d("72wreBSKUKChzGeL", -2115028880), S.d("EJjMFPQLZO9TKAKOhUg=", -103472510)));
      this.head = this.bool(
         S.d("wzNNirOYAvg=", -1800301784), S.d("w2jwcVBWimw=", 1638034617), true, S.d("snmzVYI0OFh3c8xMnOSFtufxI9Nu7ZykWsAlI0OAX17oOg==", -408693958)
      );
      this.healthUnit = this.mode(
         S.d("c1xFdFhDKHU=", 2054252127),
         S.d("o9ptoIR3VGIySUiZiVG0pxdQ", 588107961),
         S.d("oA7oj7zYeAf48Jikzi2A68pugf3o4w==", 1696124865),
         new String[]{S.d("mpa8gtr9NJpfZsHy0covb+vS1H7PYA==", -534033484), S.d("e/INe1uRQ/pXk8C31vM=", 945244155)},
         S.d(
            "71SgeuP4FYnuoBeuyKc0YQsxBQ3efFgUTwaNeLVv9p7PqUJTIB+PBHUUA3EJG3iwdeycMFCi5GsotBdA8aK422HeQYQGw5YFacnsd2tzZW0cBDygGncaxqDwEXHavmIrr5fD4XuuebaQSag3TevbLXI5ur2n0Rt6oYmacobWlCWb3O67V6nEi4icY5anHLn6eUA=",
            2140646171
         )
      );
      this.heartIcon = this.bool(
         S.d("JhYuHTsodbI=", -2142156639),
         S.d("WoASjqoSNBQB54uAyD3tV3QIXw4=", 70247286),
         true,
         S.d("pw2E5w48VsDLZhtm8nkG3dLtJjDqFdbwfpoTS2GtChVKlzWpAH0aearbmBA=", -1382137275)
      );
      this.difference = this.bool(
         S.d("w1JMoTsurvc=", -2007399698),
         S.d("g+ZKX5ZEtBv8VTt8n4+Jt4xVkurttw==", -835571967),
         true,
         S.d("q1Dsff5cF8nvVp1kR+M324V3kL+HYKsdBTVjzzPfa4oCfTRc3bDpFqDWrBBP1jWioqH1IhM0JJ0/dgp/Lb6Pq1j1WF9wAx3x", 1234887236)
      );
      this.armour = this.bool(
         S.d("urRGsU12qDg=", 976250284),
         S.d("uVxVFQQhybKJOOq6", -716380510),
         true,
         S.d("cTK0Zp+dSnDyu9d/GUaC2lz4awBLn/gr3S64h6vAF91YCfWsZX5TvtotUagt3JjrJo01NON16bUBjMAGwR588jR4", 114298731)
      );
      this.hudX = var1.get(
         this.cat,
         S.d("CWy4LR+NcT6XFkt+SNsDMJX3qztTe/TBRbA4AA==", -1378769299),
         0.5,
         S.d("q2Yrf5InnYP5/v9e4+dFaDtIw1sMUy6Mi6QzJu/IpSj69dVy/ajHbuJJdxFfcl52X17T+jvyNJ87p1g5QHxL7n0kfVpiCxY/KMU1fQ==", 1353984689),
         0.0,
         1.0
      );
      this.hudY = var1.get(
         this.cat,
         S.d("1pkv/m3mrgGy/M+6j1Yuc4eXMxo9RfSZ0BHILA==", 1670001537),
         0.66,
         S.d("a/dAlc707zxWp4dZHppwshbbFub8Z4XtPOWq0WEWDu0TURg2AetZ/GDaGVEUwfdYnU17ZfFdwb5GrvxR9MXUeyWp+GdgIlMI", 353292793),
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
      if (var1 instanceof C02PacketUseEntity && ((C02PacketUseEntity)var1).func_149565_c() == Action.ATTACK) {
         Entity var2 = ((C02PacketUseEntity)var1).func_149564_a(Minecraft.func_71410_x().field_71441_e);
         if (var2 instanceof EntityPlayer && !Bots.isBot(Minecraft.func_71410_x(), (EntityPlayer)var2)) {
            this.lastHitId = var2.func_145782_y();
            this.lastHitAt = System.currentTimeMillis();
         }
      }

      return false;
   }

   private EntityPlayer pick(Minecraft var1) {
      EntityPlayer var2 = Recovered_25.target();
      if (var2 != null) {
         return var2;
      }

      if (this.lastHitId != -1 && System.currentTimeMillis() - this.lastHitAt < 4000L && var1.field_71441_e != null) {
         Entity var3 = var1.field_71441_e.func_73045_a(this.lastHitId);
         if (var3 instanceof EntityPlayer && !var3.field_70128_L && var1.field_71439_g.func_70032_d(var3) < 8.0F) {
            return (EntityPlayer)var3;
         }
      }

      return null;
   }

   private int[] size(EntityPlayer var1) {
      String var2 = this.style.getString();
      int[] var3;
      if (S.d("9gppakhvxiSQ9DfdTas=", 2047399799).equals(var2)) {
         var3 = new int[]{this.head.getBoolean() ? 140 : 110, 42};
      } else if (S.d("bWlZesdUt91sfzGghtg=", 883448247).equals(var2)) {
         var3 = new int[]{this.head.getBoolean() ? 118 : 96, this.armour.getBoolean() ? 30 : 22};
      } else {
         var3 = new int[]{this.head.getBoolean() ? 150 : 116, this.armour.getBoolean() ? 46 : 38};
      }

      if (var1 == null) {
         return var3;
      }

      FontRenderer var4 = HudStyle.font(this.font.getString());
      int var5 = var4.func_78256_a(HudStyle.displayName(var1));
      int var6;
      if (S.d("fBwqtQu0klfGKRjrrDs=", 685949682).equals(var2)) {
         int var7 = this.head.getBoolean() ? 3 + (var3[1] - 4 - 6) + 5 : 4;
         var6 = var7 + var5 + (this.difference.getBoolean() ? 24 : 0) + 4;
      } else if (S.d("EEybE3P/30mk8+Wc0vE=", 648157263).equals(var2)) {
         var6 = (this.head.getBoolean() ? 24 : 0) + var5 + 34;
      } else {
         int var9 = this.head.getBoolean() ? 6 + (var3[1] - 12) + 7 : 7;
         int var8 = this.difference.getBoolean() ? var4.func_78256_a(S.d("lb34W1g6cQkYx1zi+AE=", -1664770308)) + 6 : 0;
         var6 = var9 + var5 + 2 + var8 + 7;
      }

      return new int[]{Math.max(var3[0], var6), var3[1]};
   }

   @SubscribeEvent
   public void onOverlay(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      long var3 = System.currentTimeMillis();
      float var5 = this.lastFrame == 0L ? 0.0F : Math.min(0.1F, (float)(var3 - this.lastFrame) / 1000.0F);
      this.lastFrame = var3;
      if (this.on() && var2.field_71439_g != null && !var2.field_71474_y.field_74319_N && !(var2.field_71462_r instanceof HudEditor)) {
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
            int[] var9 = this.placeBox(var1.resolution.func_78326_a(), var1.resolution.func_78328_b(), Math.round(var7[0] * var8), Math.round(var7[1] * var8));
            float var10 = 1.0F - (1.0F - this.shown) * (1.0F - this.shown);
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(var9[0] + var7[0] * var8 / 2.0F, var9[1] + var7[1] * var8 / 2.0F, 0.0F);
            GlStateManager.func_179152_a(var8 * (0.92F + 0.08F * var10), var8 * (0.92F + 0.08F * var10), 1.0F);
            GlStateManager.func_179109_b(-var7[0] / 2.0F, -var7[1] / 2.0F, 0.0F);
            this.draw(var2, this.target, var10, var5);
            GlStateManager.func_179121_F();
            GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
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
      float var6 = Math.max(1.0F, var2.func_110138_aP());
      float var7 = Math.max(0.0F, var2.func_110143_aJ());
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

      if (var2.field_70737_aN == var2.field_70738_aO - 1) {
         this.trailHold = System.currentTimeMillis() + 350L;
      }

      String var8 = this.style.getString();
      if (S.d("qc++tVrjKLMs5CK0Wwg=", 1505106973).equals(var8)) {
         this.classic(var1, var5, var2, var3, var6, var7);
      } else if (S.d("ce1QjnAZy7cgFslns8I=", 2073700347).equals(var8)) {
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
      float var14 = var13 != null ? Math.max(16, var2.func_78256_a(var13[0] + S.d("GLY=", 1893795531) + var13[1]) + 6) : 0.0F;
      var2.func_175063_a(var2.func_78269_a(HudStyle.displayName(var3), Math.round(var19 - var11 - var14 - 2.0F)), var11, 7.0F, fade(-1, var4));
      if (var13 != null) {
         int var15 = Integer.parseInt(var13[2]);
         Draw.round(var19 - var14, 5.5F, var14, var2.field_78288_b + 2, 3.0F, fade(var15 & 16777215 | 1073741824, var4));
         String var16 = var13[0] + S.d("CCU=", 1388252110) + var13[1];
         var2.func_175063_a(var16, var19 - var14 / 2.0F - var2.func_78256_a(var16) / 2.0F, 7.0F, fade(var15, var4));
      }

      int var20 = HudStyle.healthBlend(var6 / var5);
      float var21 = 9 + var2.field_78288_b;
      this.healthText(var2, var3, var11, var21, var20, var4);
      float var17 = var21 + var2.field_78288_b + 2.0F;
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
      Gui.func_73734_a(0, 0, var8, var9, Math.round(160.0F * var4 * this.opacity.getInt(100) / 100.0F) << 24);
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
      var2.func_175063_a(var2.func_78269_a(HudStyle.displayName(var3), var14), var10, 4.0F, fade(-1, var4));
      int var15 = HudStyle.healthBlend(var6 / var5);
      this.healthText(var2, var3, var10, 6 + var2.field_78288_b, var15, var4);
      if (var17 != null) {
         int var16 = Integer.parseInt(var17[2]);
         var2.func_175063_a(var17[0], var13 - var2.func_78256_a(var17[0]), 4.0F, fade(var16, var4));
         var2.func_175063_a(var17[1], var13 - var2.func_78256_a(var17[1]), 6 + var2.field_78288_b, fade(var16, var4));
      }

      if (this.armour.getBoolean()) {
         drawGear(var1, var3, var10, var9 - var11 - 12);
      }

      Gui.func_73734_a(0, var9 - var11, var8, var9, Math.round(128.0F * var4) << 24);
      if (this.trailHealth > this.barHealth) {
         Gui.func_73734_a(0, var9 - var11, Math.round(var8 * Math.min(1.0F, this.trailHealth / var5)), var9, fade(-1862270977, var4));
      }

      Gui.func_73734_a(0, var9 - var11, Math.round(var8 * Math.min(1.0F, this.barHealth / var5)), var9, fade(var15, var4));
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
      var2.func_175063_a(var2.func_78269_a(var12, var8 - var9 - 30), var9, 1.0F, fade(-1, var4));
      String var13 = HudStyle.health(var6 + var3.func_110139_bj(), S.d("BzmIWhiTKemRFMqkQq5mpUVyvFft6g==", 1743424142).equals(this.healthUnit.getString()));
      float var14 = var8 - var2.func_78256_a(var13) - (this.heartIcon.getBoolean() ? 9 : 0);
      if (this.heartIcon.getBoolean()) {
         Draw.icon(S.d("K2KG2OdW8IzQvwQ+QZk5LTq4", -1573437177), var14, 1.0F, 7.0F, fade(var10, var4));
         var14 += 9.0F;
      }

      var2.func_175063_a(var13, var14, 1.0F, fade(var10, var4));
      float var15 = var2.field_78288_b + 4;
      HudStyle.bar(var9, var15, var8 - var9, 2.0F, this.barHealth / var5, var10, var4, this.glow.getBoolean());
      if (var11 != null) {
         int var16 = Integer.parseInt(var11[2]);
         var2.func_175063_a(var11[0] + S.d("T50=", -1687098117) + var11[1], var9, var15 + 4.0F, fade(var16, var4));
      }

      if (this.armour.getBoolean()) {
         drawGear(var1, var3, var8 - 52.5F, var15 + 4.0F);
      }
   }

   private void healthText(FontRenderer var1, EntityPlayer var2, float var3, float var4, int var5, float var6) {
      String var7 = HudStyle.health(
         var2.func_110143_aJ() + var2.func_110139_bj(), S.d("huzK+Y6e1ay7b5RBjraV8ojrVmTkqA==", -942668959).equals(this.healthUnit.getString())
      );
      if (S.d("KKAq1NWoMC81dUDZNA8=", 1640647831).equals(this.style.getString())) {
         var1.func_175063_a(var7, var3, var4, fade(var5, var6));
         if (this.heartIcon.getBoolean()) {
            Draw.icon(
               S.d("VBqYKZoouayS8QtUBBEtq9b9", 531505641),
               var3 + var1.func_78256_a(var7) + 1.0F,
               var4 + (var1.field_78288_b - 7) / 2.0F - 0.5F,
               7.0F,
               fade(-45734, var6)
            );
         }
      } else {
         float var8 = var3;
         if (this.heartIcon.getBoolean()) {
            Draw.icon(S.d("cY6iMjcUm4hjPg3hngbXVzEo", 168657231), var8, var4 + (var1.field_78288_b - 7) / 2.0F - 0.5F, 7.0F, fade(var5, var6));
            var8 += 9.0F;
         }

         var1.func_175063_a(var7, var8, var4, fade(var5, var6));
      }
   }

   private String[] difference(Minecraft var1, EntityPlayer var2) {
      if (this.difference.getBoolean() && var1.field_71439_g != null) {
         float var3 = var1.field_71439_g.func_110143_aJ() + var1.field_71439_g.func_110139_bj();
         float var4 = var2.func_110143_aJ() + var2.func_110139_bj();
         float var5 = var3 - var4;
         boolean var6 = S.d("IA62mBDPEqW4OOAFX4+Nc5ZZwTIsIA==", -1999870614).equals(this.healthUnit.getString());
         float var7 = var6 ? var5 / 2.0F : var5;
         String var8 = HudStyle.oneDecimal(Math.abs(var7));
         if (Math.abs(var5) < 1.0F) {
            return new String[]{S.d("3tM=", -1387848327), var8, String.valueOf(-11654)};
         } else {
            return var5 > 0.0F
               ? new String[]{S.d("NnA=", 1689262624), S.d("y3c=", -1268721) + var8, String.valueOf(-9506656)}
               : new String[]{S.d("h+Q=", -2028845629), S.d("Avk=", 684214848) + var8, String.valueOf(-41105)};
         }
      } else {
         return null;
      }
   }

   private static void hurtFlash(EntityPlayer var0, int var1, int var2, int var3, float var4) {
      if (var0.field_70737_aN > 0) {
         float var5 = (float)var0.field_70737_aN / Math.max(1, var0.field_70738_aO);
         Draw.round(var1, var2, var3, var3, 2.0F, Math.round(144.0F * var5 * var4) << 24 | 16724032);
      }
   }

   private static int fade(int var0, float var1) {
      return Math.max(4, Math.round((var0 >>> 24) * var1)) << 24 | var0 & 16777215;
   }

   private static void drawFace(Minecraft var0, EntityPlayer var1, int var2, int var3, int var4, float var5) {
      NetworkPlayerInfo var6 = var0.func_147114_u() == null ? null : var0.func_147114_u().func_175102_a(var1.func_110124_au());
      if (var6 != null) {
         var0.func_110434_K().func_110577_a(var6.func_178837_g());
         GlStateManager.func_179147_l();
         GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, var5);
         Gui.func_152125_a(var2, var3, 8.0F, 8.0F, 8, 8, var4, var4, 64.0F, 64.0F);
         Gui.func_152125_a(var2, var3, 40.0F, 8.0F, 8, 8, var4, var4, 64.0F, 64.0F);
         GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   private static void drawGear(Minecraft var0, EntityPlayer var1, float var2, float var3) {
      GlStateManager.func_179094_E();
      GlStateManager.func_179109_b(var2, var3, 0.0F);
      GlStateManager.func_179152_a(0.62F, 0.62F, 1.0F);
      HudStyle.beforeItems();
      RenderHelper.func_74520_c();
      int var4 = 0;
      ItemStack var5 = var1.func_70694_bm();
      if (var5 != null) {
         var0.func_175599_af().func_180450_b(var5, 0, 0);
         var4++;
      }

      for (int var6 = 3; var6 >= 0; var6--) {
         ItemStack var7 = var1.field_71071_by.field_70460_b[var6];
         if (var7 != null) {
            var0.func_175599_af().func_180450_b(var7, var4 * 17, 0);
            var4++;
         }
      }

      RenderHelper.func_74518_a();
      HudStyle.afterItems();
      GlStateManager.func_179147_l();
      GlStateManager.func_179121_F();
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
      int[] var2 = this.size(Minecraft.func_71410_x().field_71439_g);
      float var3 = this.scale.getInt(100) / 100.0F;
      return new int[]{Math.round(var2[0] * var3), Math.round(var2[1] * var3)};
   }

   @Override
   public void drawPreview(FontRenderer var1, int var2, int var3) {
      Minecraft var4 = Minecraft.func_71410_x();
      int[] var5 = this.size(Minecraft.func_71410_x().field_71439_g);
      float var6 = this.scale.getInt(100) / 100.0F;
      if (var4.field_71439_g == null) {
         HudStyle.card(var2, var3, var5[0] * var6, var5[1] * var6, 6.0F, 1.0F);
      } else {
         GlStateManager.func_179094_E();
         GlStateManager.func_179109_b(var2, var3, 0.0F);
         GlStateManager.func_179152_a(var6, var6, 1.0F);
         this.barHealth = -1.0F;
         this.draw(var4, var4.field_71439_g, 1.0F, 0.0F);
         this.barHealth = -1.0F;
         GlStateManager.func_179121_F();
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
