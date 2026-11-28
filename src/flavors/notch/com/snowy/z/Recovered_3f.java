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

public final class Recovered_3f extends Mod implements HudMovable {
   public static final String SNOWY = S.d("AtOESYKKJHneAJCr", -298512615);
   public static final String CLASSIC = S.d("hdpUZ8/NQKSap8xApyk=", -1910757214);
   public static final String MINIMAL = S.d("jnoZrR2WgxxW4W9Hn9E=", 1696385236);
   public static final String HEARTS = S.d("J3qTv/b3vs/Y+Lc3SEyZl3UP6LsgJA==", -901845508);
   public static final String HP = S.d("7wpL8E+PD8VaAVSPQeY=", -589290690);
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
   private wn target;
   private int lastHitId = -1;
   private long lastHitAt;
   private float shown;
   private float barHealth = -1.0F;
   private float trailHealth = -1.0F;
   private long trailHold;
   private long lastFrame;

   public Recovered_3f(Configuration var1) {
      super(
         var1,
         S.d("zRUcQ1eqIlJWFJ3PiBToQHwNm8Q=", -313182094),
         S.d("WwCAmOty/1JAZwBk", -1316144215),
         S.d(
            "dRQNvDq9Iqm+AT+dBhkq32UcfthV3EvaKxZnsac8OY3CddZc+m2e8f9ETfoOZ7oGHjUCcJccshqiqTCNuMasfLa6ZrA6Iy1e93zhsAnMkzYeQaKfQqZJWU//CGpPj902sU94ZFUjNt/TEmTZ/CVN4iMfku6cgszLDLYyWdOVbjvzBW+6",
            -2043715890
         )
      );
      var1.getCategory(this.cat).remove(S.d("Nr4tCz1fHqCvkc/29YE=", -1227676352));
      this.style = this.mode(
         S.d("zGMQ0k2yRBE=", 1302057),
         S.d("yC8F/XLa39Z+lA==", 299684709),
         S.d("vnWA8ajgyFdGbeGb", -1241189164),
         new String[]{S.d("yooocItR1Qe4OFD/", -1301213190), S.d("GYpHzNiqDnOwouWazfQ=", -1788726258), S.d("omy5XdNte/3jFljWwuM=", 766878285)},
         S.d(
            "s3gxmJ/Ueo4g1+zNqAKDxVUYUxvlvg37KVS2RgMx31i5ldyn2hVhNW8z4nlwrfPBIu363/OxbimxnPtKllQ3HkWnOsbfTgUYHUdDKmTsTt4k7juM3XiSUOyhoHiw9HIMYVqa19xH8IqItdeeh8EkbBW3oi/Gr7svecT/0zcISBkeoEQ+owzJt8iHiGUt0O7rX8+pB2M4x0lzLkugoRfneVgNVAa+m+VulF8zEQ==",
            -1536089779
         )
      );
      this.font = this.mode(
         S.d("vDvk7zdgg9Y=", -198178946),
         S.d("TzQYkS0VAWk=", -179301359),
         S.d("pHDPjqZ+bU7SGL9wqliNCKnE", -1078917317),
         HudStyle.fonts(),
         S.d("7J5AcpU8nRc63oQx8AP4CwA8I1c=", 1043939802)
      );
      this.scale = this.num(
         S.d("9UkZ2GYqaSc=", -2129659565),
         S.d("hL/Rz9XHaQjLDg==", 668378697),
         100,
         50,
         200,
         S.d("RF8=", -1914816520),
         S.d("gtRRr6YKPzECJym4i2FC5Pl5QkA=", 242822007)
      );
      this.glow = this.bool(
         S.d("VbTyLfsF05c=", 2122535841),
         S.d("X8pDmrpC67c=", -1889028361),
         true,
         S.d("i0IWNCWLV6YVARpFZ3J7hEmY2Vwra5BPkZZM2lIbWF3Pwwt88J/AFIhclGMYH0x7Nl0=", -1010730768)
      );
      this.opacity = this.num(
         S.d("t9dbkfAZWss=", 1313446439),
         S.d("63cFnFngmV8hNGj0oKKsXm+uhOnZFGQEeWy6DTNTnrcRRkw1", -2016811513),
         100,
         0,
         100,
         S.d("iW4=", 34465988),
         S.d("WIY4BbH1qy/8JEis/tlGxIJk3GVnOcAAx8OXwE7H5IKVSH/9xY6u7smFRhC9xRTBpR5DNeOSXdhstxr06u5MFU32MxSfqQ==", -522019799)
      );
      this.shownWhen(this.opacity, this.whenMode(this.style, S.d("kYqIPhbbtuph+ZN5", 510359248), S.d("k2BDCN81JmjN4DABAmc=", 1121483691)));
      this.head = this.bool(
         S.d("/EUKceQms+I=", -1494792371), S.d("tc221/yT7jo=", -1353712783), true, S.d("YvmX1oE5wqdtdvUP5Jkv3E3FvPS6W5cuQPmTpAs3h9iOpA==", -372828317)
      );
      this.healthUnit = this.mode(
         S.d("Htn0a4Um43c=", -44596590),
         S.d("/kLd28cGCH083NUQTcocU56P", -1302856223),
         S.d("smI+cajb6BjephXrxVRT7HrY0DRbuw==", 1780113879),
         new String[]{S.d("6LbsDWxmCaMbhsinTEEOQmHULQ1/Bw==", -354624193), S.d("r74V0bshnqBoEgioItE=", 1746162736)},
         S.d(
            "PujSIqoqUeiKEw+mhMlEJtvHGaBQaTIEn3Y8LvIyn8K54nMrbfJ4s+d7LHoccHmcclbWW0nsj2EDjksHr3cSKRNBQQsr2oilQ8n7k4DIhWvGJ6e3xoY/bIzm2UQK4r6ceghfX/bLuE+zbAOD848cQZ7cSqDE5xRWsxGwaJgLbQ6M6Xv5MFM3mxhzAySQiU0nScQ=",
            1022047880
         )
      );
      this.heartIcon = this.bool(
         S.d("8YN4/J4uclA=", 1394710619),
         S.d("7dxCMDGWtkFDdAocicFlSYSrGE0=", -2009672233),
         true,
         S.d("XVcJEhdc1RinuPM9AIA3tc5QWMlV8ACxua323bOQZ8WQfLfnVVRSM5cs9HE=", 1491465026)
      );
      this.difference = this.bool(
         S.d("0duQc4ns4e8=", 733242695),
         S.d("O4+qRmOVXoaEljxWNc+QcTd4lutwug==", 1758497256),
         true,
         S.d("RT2liNpIKMZ2eueJCBz+VJbHMHBPGZm7xp8anNN04t/tZgwNR8Oim7OkPZLC2NPUYhTIRh+W6VWLGPUM2BbAtkDDZmVqGFtd", 2059485585)
      );
      this.armour = this.bool(
         S.d("Bsv9c5Godvw=", -1178643748),
         S.d("GIaEHKNZfW4rmM4w", 1164149667),
         true,
         S.d("sb6r7c8ca+4jYBV2DuP62GIL88rteodE0Y2wXDYjfHQl0kdvA7xZqYgDqlpK1hvd+BwUxT72eb5ts6yO47kR3aX4", -488426878)
      );
      this.hudX = var1.get(
         this.cat,
         S.d("pf7rRLbGlZCIAe4OjTqS3zLF/5Xpo5TKuiwvPw==", 1592403185),
         0.5,
         S.d("hq5pvDOAZP36b5krljCGiCj4ewivDHEfhVeaEoNLAx93BR17tntGQzHhJYgGVTbxBgQM5h15W/eUObI9FTc5TehWEVeMiHNVadGjkA==", -1263109443),
         0.0,
         1.0
      );
      this.hudY = var1.get(
         this.cat,
         S.d("Be8NqgO/7xGiqhQRjQqTP2BF2ubGoO3+TR7Ttw==", -1318911902),
         0.66,
         S.d("Bm9gNGxJ+S4ks/yxqjf3WjIYNSxHIkAMhtvfXnxhHgNJ+Zbx0oeAGcvcQ755JwxvkEqk5mrkQnJtoc2eXHEWsls4yzB0Khbk", 943705531),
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
   protected boolean onSend(ff<?> var1) {
      if (var1 instanceof in && ((in)var1).a() == in.a.b) {
         pk var2 = ((in)var1).a(ave.A().f);
         if (var2 instanceof wn && !Bots.isBot(ave.A(), (wn)var2)) {
            this.lastHitId = var2.F();
            this.lastHitAt = System.currentTimeMillis();
         }
      }

      return false;
   }

   private wn pick(ave var1) {
      wn var2 = Recovered_20.target();
      if (var2 != null) {
         return var2;
      }

      if (this.lastHitId != -1 && System.currentTimeMillis() - this.lastHitAt < 4000L && var1.f != null) {
         pk var3 = var1.f.a(this.lastHitId);
         if (var3 instanceof wn && !var3.I && var1.h.g(var3) < 8.0F) {
            return (wn)var3;
         }
      }

      return null;
   }

   private int[] size(wn var1) {
      String var2 = this.style.getString();
      int[] var3;
      if (S.d("I3Dn+SPbY+f6dyO6g5M=", -1127856138).equals(var2)) {
         var3 = new int[]{this.head.getBoolean() ? 140 : 110, 42};
      } else if (S.d("o2khtEFtgFkNktd/S6M=", -1855382294).equals(var2)) {
         var3 = new int[]{this.head.getBoolean() ? 118 : 96, this.armour.getBoolean() ? 30 : 22};
      } else {
         var3 = new int[]{this.head.getBoolean() ? 150 : 116, this.armour.getBoolean() ? 46 : 38};
      }

      if (var1 == null) {
         return var3;
      }

      avn var4 = HudStyle.font(this.font.getString());
      int var5 = var4.a(HudStyle.displayName(var1));
      int var6;
      if (S.d("VN+x3njM85nT8aJBcew=", -696359016).equals(var2)) {
         int var7 = this.head.getBoolean() ? 3 + (var3[1] - 4 - 6) + 5 : 4;
         var6 = var7 + var5 + (this.difference.getBoolean() ? 24 : 0) + 4;
      } else if (S.d("FblMZfxl8CzKwlwmJ7o=", 42989675).equals(var2)) {
         var6 = (this.head.getBoolean() ? 24 : 0) + var5 + 34;
      } else {
         int var9 = this.head.getBoolean() ? 6 + (var3[1] - 12) + 7 : 7;
         int var8 = this.difference.getBoolean() ? var4.a(S.d("zw4FNghqlw1sd8/3ugw=", -1367586876)) + 6 : 0;
         var6 = var9 + var5 + 2 + var8 + 7;
      }

      return new int[]{Math.max(var3[0], var6), var3[1]};
   }

   @SubscribeEvent
   public void onOverlay(RenderGameOverlayEvent.Post var1) {
      ave var2 = ave.A();
      long var3 = System.currentTimeMillis();
      float var5 = this.lastFrame == 0L ? 0.0F : Math.min(0.1F, (float)(var3 - this.lastFrame) / 1000.0F);
      this.lastFrame = var3;
      if (this.on() && var2.h != null && !var2.t.aA && !(var2.m instanceof HudEditor)) {
         wn var6 = this.pick(var2);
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
            int[] var9 = this.placeBox(var1.resolution.a(), var1.resolution.b(), Math.round(var7[0] * var8), Math.round(var7[1] * var8));
            float var10 = 1.0F - (1.0F - this.shown) * (1.0F - this.shown);
            bfl.E();
            bfl.b(var9[0] + var7[0] * var8 / 2.0F, var9[1] + var7[1] * var8 / 2.0F, 0.0F);
            bfl.a(var8 * (0.92F + 0.08F * var10), var8 * (0.92F + 0.08F * var10), 1.0F);
            bfl.b(-var7[0] / 2.0F, -var7[1] / 2.0F, 0.0F);
            this.draw(var2, this.target, var10, var5);
            bfl.F();
            bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         } else {
            if (this.shown <= 0.0F) {
               this.target = null;
            }
         }
      } else {
         this.shown = 0.0F;
      }
   }

   private void draw(ave var1, wn var2, float var3, float var4) {
      avn var5 = HudStyle.font(this.font.getString());
      float var6 = Math.max(1.0F, var2.bu());
      float var7 = Math.max(0.0F, var2.bn());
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

      if (var2.au == var2.av - 1) {
         this.trailHold = System.currentTimeMillis() + 350L;
      }

      String var8 = this.style.getString();
      if (S.d("SZbNo5MoJxNYvnStClg=", 1033662585).equals(var8)) {
         this.classic(var1, var5, var2, var3, var6, var7);
      } else if (S.d("ECJv0cfFjW0v2jQk0dU=", -1191377183).equals(var8)) {
         this.minimal(var1, var5, var2, var3, var6, var7);
      } else {
         this.snowy(var1, var5, var2, var3, var6, var7);
      }
   }

   private void snowy(ave var1, avn var2, wn var3, float var4, float var5, float var6) {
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
      float var14 = var13 != null ? Math.max(16, var2.a(var13[0] + S.d("98Q=", 1709029791) + var13[1]) + 6) : 0.0F;
      var2.a(var2.a(HudStyle.displayName(var3), Math.round(var19 - var11 - var14 - 2.0F)), var11, 7.0F, fade(-1, var4));
      if (var13 != null) {
         int var15 = Integer.parseInt(var13[2]);
         Draw.round(var19 - var14, 5.5F, var14, var2.a + 2, 3.0F, fade(var15 & 16777215 | 1073741824, var4));
         String var16 = var13[0] + S.d("vec=", -316891518) + var13[1];
         var2.a(var16, var19 - var14 / 2.0F - var2.a(var16) / 2.0F, 7.0F, fade(var15, var4));
      }

      int var20 = HudStyle.healthBlend(var6 / var5);
      float var21 = 9 + var2.a;
      this.healthText(var2, var3, var11, var21, var20, var4);
      float var17 = var21 + var2.a + 2.0F;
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

   private void classic(ave var1, avn var2, wn var3, float var4, float var5, float var6) {
      int[] var7 = this.size(var3);
      int var8 = var7[0];
      int var9 = var7[1];
      avp.a(0, 0, var8, var9, Math.round(160.0F * var4 * this.opacity.getInt(100) / 100.0F) << 24);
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
      var2.a(var2.a(HudStyle.displayName(var3), var14), var10, 4.0F, fade(-1, var4));
      int var15 = HudStyle.healthBlend(var6 / var5);
      this.healthText(var2, var3, var10, 6 + var2.a, var15, var4);
      if (var17 != null) {
         int var16 = Integer.parseInt(var17[2]);
         var2.a(var17[0], var13 - var2.a(var17[0]), 4.0F, fade(var16, var4));
         var2.a(var17[1], var13 - var2.a(var17[1]), 6 + var2.a, fade(var16, var4));
      }

      if (this.armour.getBoolean()) {
         drawGear(var1, var3, var10, var9 - var11 - 12);
      }

      avp.a(0, var9 - var11, var8, var9, Math.round(128.0F * var4) << 24);
      if (this.trailHealth > this.barHealth) {
         avp.a(0, var9 - var11, Math.round(var8 * Math.min(1.0F, this.trailHealth / var5)), var9, fade(-1862270977, var4));
      }

      avp.a(0, var9 - var11, Math.round(var8 * Math.min(1.0F, this.barHealth / var5)), var9, fade(var15, var4));
   }

   private void minimal(ave var1, avn var2, wn var3, float var4, float var5, float var6) {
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
      var2.a(var2.a(var12, var8 - var9 - 30), var9, 1.0F, fade(-1, var4));
      String var13 = HudStyle.health(var6 + var3.bN(), S.d("UmOS47DVsdULBSr8uUelepdycsxgWw==", -629185107).equals(this.healthUnit.getString()));
      float var14 = var8 - var2.a(var13) - (this.heartIcon.getBoolean() ? 9 : 0);
      if (this.heartIcon.getBoolean()) {
         Draw.icon(S.d("ulUeEN0kjI+7QFG63VHz+bfN", -183758358), var14, 1.0F, 7.0F, fade(var10, var4));
         var14 += 9.0F;
      }

      var2.a(var13, var14, 1.0F, fade(var10, var4));
      float var15 = var2.a + 4;
      HudStyle.bar(var9, var15, var8 - var9, 2.0F, this.barHealth / var5, var10, var4, this.glow.getBoolean());
      if (var11 != null) {
         int var16 = Integer.parseInt(var11[2]);
         var2.a(var11[0] + S.d("O8M=", 776185553) + var11[1], var9, var15 + 4.0F, fade(var16, var4));
      }

      if (this.armour.getBoolean()) {
         drawGear(var1, var3, var8 - 52.5F, var15 + 4.0F);
      }
   }

   private void healthText(avn var1, wn var2, float var3, float var4, int var5, float var6) {
      String var7 = HudStyle.health(var2.bn() + var2.bN(), S.d("iGyZuMZXp66b1n6QNaUnam/hcYNESg==", 756532613).equals(this.healthUnit.getString()));
      if (S.d("NAafnFkmClHjtIksQ4M=", -288127165).equals(this.style.getString())) {
         var1.a(var7, var3, var4, fade(var5, var6));
         if (this.heartIcon.getBoolean()) {
            Draw.icon(S.d("+BugsZRL+EDwJqa2vrilcKUA", 1711803190), var3 + var1.a(var7) + 1.0F, var4 + (var1.a - 7) / 2.0F - 0.5F, 7.0F, fade(-45734, var6));
         }
      } else {
         float var8 = var3;
         if (this.heartIcon.getBoolean()) {
            Draw.icon(S.d("ShQVcUe6evoa2rKvXiClZ/Qm", -1963026599), var8, var4 + (var1.a - 7) / 2.0F - 0.5F, 7.0F, fade(var5, var6));
            var8 += 9.0F;
         }

         var1.a(var7, var8, var4, fade(var5, var6));
      }
   }

   private String[] difference(ave var1, wn var2) {
      if (this.difference.getBoolean() && var1.h != null) {
         float var3 = var1.h.bn() + var1.h.bN();
         float var4 = var2.bn() + var2.bN();
         float var5 = var3 - var4;
         boolean var6 = S.d("iUSYMOMuERf0QAa/LjKg3YdEVDiM9g==", -1292773971).equals(this.healthUnit.getString());
         float var7 = var6 ? var5 / 2.0F : var5;
         String var8 = HudStyle.oneDecimal(Math.abs(var7));
         if (Math.abs(var5) < 1.0F) {
            return new String[]{S.d("3Wc=", -1380836085), var8, String.valueOf(-11654)};
         } else {
            return var5 > 0.0F
               ? new String[]{S.d("42M=", -1645382369), S.d("VzQ=", -803038429) + var8, String.valueOf(-9506656)}
               : new String[]{S.d("QlY=", -387626481), S.d("zms=", -1897372743) + var8, String.valueOf(-41105)};
         }
      } else {
         return null;
      }
   }

   private static void hurtFlash(wn var0, int var1, int var2, int var3, float var4) {
      if (var0.au > 0) {
         float var5 = (float)var0.au / Math.max(1, var0.av);
         Draw.round(var1, var2, var3, var3, 2.0F, Math.round(144.0F * var5 * var4) << 24 | 16724032);
      }
   }

   private static int fade(int var0, float var1) {
      return Math.max(4, Math.round((var0 >>> 24) * var1)) << 24 | var0 & 16777215;
   }

   private static void drawFace(ave var0, wn var1, int var2, int var3, int var4, float var5) {
      bdc var6 = var0.u() == null ? null : var0.u().a(var1.aK());
      if (var6 != null) {
         var0.P().a(var6.g());
         bfl.l();
         bfl.c(1.0F, 1.0F, 1.0F, var5);
         avp.a(var2, var3, 8.0F, 8.0F, 8, 8, var4, var4, 64.0F, 64.0F);
         avp.a(var2, var3, 40.0F, 8.0F, 8, 8, var4, var4, 64.0F, 64.0F);
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   private static void drawGear(ave var0, wn var1, float var2, float var3) {
      bfl.E();
      bfl.b(var2, var3, 0.0F);
      bfl.a(0.62F, 0.62F, 1.0F);
      HudStyle.beforeItems();
      avc.c();
      int var4 = 0;
      zx var5 = var1.bA();
      if (var5 != null) {
         var0.ag().b(var5, 0, 0);
         var4++;
      }

      for (int var6 = 3; var6 >= 0; var6--) {
         zx var7 = var1.bi.b[var6];
         if (var7 != null) {
            var0.ag().b(var7, var4 * 17, 0);
            var4++;
         }
      }

      avc.a();
      HudStyle.afterItems();
      bfl.l();
      bfl.F();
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
   public int[] previewSize(avn var1) {
      int[] var2 = this.size(ave.A().h);
      float var3 = this.scale.getInt(100) / 100.0F;
      return new int[]{Math.round(var2[0] * var3), Math.round(var2[1] * var3)};
   }

   @Override
   public void drawPreview(avn var1, int var2, int var3) {
      ave var4 = ave.A();
      int[] var5 = this.size(ave.A().h);
      float var6 = this.scale.getInt(100) / 100.0F;
      if (var4.h == null) {
         HudStyle.card(var2, var3, var5[0] * var6, var5[1] * var6, 6.0F, 1.0F);
      } else {
         bfl.E();
         bfl.b(var2, var3, 0.0F);
         bfl.a(var6, var6, 1.0F);
         this.barHealth = -1.0F;
         this.draw(var4, var4.h, 1.0F, 0.0F);
         this.barHealth = -1.0F;
         bfl.F();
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
