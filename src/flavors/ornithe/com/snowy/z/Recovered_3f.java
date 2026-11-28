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
import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_14999373;
import net.minecraft.unmapped.C_23014920;
import net.minecraft.unmapped.C_29058632;
import net.minecraft.unmapped.C_37925375;
import net.minecraft.unmapped.C_40996800;
import net.minecraft.unmapped.C_42232651;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_94816707;
import net.minecraft.unmapped.C_97147141;
import net.minecraft.unmapped.C_94816707.C_11587539;

public final class Recovered_3f extends Mod implements HudMovable {
   public static final String SNOWY = S.d("Ujns9bMkN/ph4//T", -812036766);
   public static final String CLASSIC = S.d("aVOnfNbKTDQGiyKbEZ8=", -1317729313);
   public static final String MINIMAL = S.d("MeDeYKsr1b1vrYN+kXw=", 247061782);
   public static final String HEARTS = S.d("AZ0tXd7Nhn++Mol5q/+KMVY0RAciNA==", -727109557);
   public static final String HP = S.d("Sceh5KXJYpgwxILU5qY=", 1142152873);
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
   private C_40996800 target;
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
         S.d("TrwgNV/+CRMLYm1ypVZt/FY/k14=", 231928027),
         S.d("gzywK+ACcBbuAcYM", 656513687),
         S.d(
            "dIc+EAzINd6YkqgJdA0fX2qER1qAJqryCumvSoHYgRoBPm3tMDSkjI5Dw31oUpD+naI4J8i4AebDN+EoUuBsemErWr+r9J3SGpEPBRP5wU8JASeciXo1h4u5sQl8ml7BvNlui44A/y3lAtO04fOcdrpgSubQVdgpUh9yAaukjQtWPEyf",
            1845756336
         )
      );
      var1.getCategory(this.cat).remove(S.d("i6j3bLkTr6ttsYdmdLA=", 1497334515));
      this.style = this.mode(
         S.d("xB9NNEruS8o=", -1657925575),
         S.d("hvEdB4NOEBSq2Q==", -1951385297),
         S.d("577TtV+StpzU5pjQ", -1940921583),
         new String[]{S.d("jX0JK/wUOW15wlU2", -834035614), S.d("UmrNDFubnkhNPCE/LIY=", 1673592279), S.d("s8RVN85CL/2NOalTlgY=", 630974530)},
         S.d(
            "v+bdUdWCSk+Ap7x5Fzg5h528PCI8B2WcmKnXTUclqfS3QkHXo3LwgXM9cfG5Vg00IJasNRs7kV5gFkes+84Z4DkrmnUZcvenQ9XBsRiGnZAy5ckwrFjnunkXqIqto/O6TQLm1knRW4Wm6YhBhSwLTD0qWJpX1U4feFXga8YYLzorIu2JNv9PoK0i27c+2S53I1VkxV1eu4ll9t5tO3sYj2a1/wEEsct+ZqmuPQ==",
            -1159072171
         )
      );
      this.font = this.mode(
         S.d("Uq07ZqqTrMU=", 1508541054),
         S.d("ldiPzPBV4xY=", 1125062567),
         S.d("CIG7oiWqGnzf8ROWchIH/qZY", 109707535),
         HudStyle.fonts(),
         S.d("NSFzZIcLJV9Z4rkABoHPo4KPHjc=", -1391936895)
      );
      this.scale = this.num(
         S.d("RrhoKjrXi5s=", -375670366),
         S.d("500UyjKBRxqWxg==", 602812924),
         100,
         50,
         200,
         S.d("tec=", 1288813904),
         S.d("+CNCw+gO4/nmJ4wBtVEi+j0fAmM=", 1617755799)
      );
      this.glow = this.bool(
         S.d("Q2md8ix+2t0=", 1774762293),
         S.d("W1diyUF4Wbs=", -605637299),
         true,
         S.d("1b1SK4Lw+WFZ8UonhZCW2PQ1Q3yTEihKtYW+Z86FDJne7JpfoaZubP4RWmjYtRqeb7Q=", -1864959059)
      );
      this.opacity = this.num(
         S.d("dLpYanYdvco=", -327696652),
         S.d("U7D8yLPbRMCiAzoX4yDWeOsONpt9JSz5OuwB+c2beJ3YS4vs", 1731588927),
         100,
         0,
         100,
         S.d("fwg=", 1297175609),
         S.d("NAPukssqlp1EUY5UaonSCcMy5cGBDrZHz6f4tozcDNaBzHbFaa3yoYon2pGeN/lcCUGUTdrMI5fFMzt6qeE3grSG7uhyZw==", -2031593611)
      );
      this.shownWhen(this.opacity, this.whenMode(this.style, S.d("TLHKPD7+M4doeu0C", -386534151), S.d("1VE0ToqsuZUW1EZswP8=", -1819961026)));
      this.head = this.bool(
         S.d("T/GIuJHoXeI=", -1265918517), S.d("NeLqyj3fzjo=", -390428789), true, S.d("yLGF0lxT0MJoVvJucNjpDWlHgAhWaDjeCn6mpTOE6/BCJw==", -806929171)
      );
      this.healthUnit = this.mode(
         S.d("yb30z5o+8rw=", -2046355910),
         S.d("cNv8Ji3U4jlDWqjfnAGtdaNA", 174911486),
         S.d("OtFTQVPlx+Ggwv2Q3Qwxx8NI6DGqWQ==", 2093365406),
         new String[]{S.d("yirc1MecLTLkLbadlfZOXZcjIm+3Gg==", -1301383646), S.d("rshITQMlp3OweBWMn5g=", -818178537)},
         S.d(
            "zVQBGSaKINHmJ8i5q7P3BnvLMTOeGsmYsluR/lc2aUrHZMUKCo1qChfIDYpL+ILvkP8JrMNBQ9qFM10JnQGFNE3AJhklXvl33yLNSlvBbl1aPLUq4tbIFPLuRDvkp7ZcOUFjU+m7hhxq35OjQq8+ent9tcvosGTcl2r77U9n35FlKQSTiT/bgyIM1oj8olIW5rE=",
            -21393789
         )
      );
      this.heartIcon = this.bool(
         S.d("NQmf+iDTIf0=", 342677148),
         S.d("roi8zfbbnrjAlmg3GW3yE2nKgiY=", -899038891),
         true,
         S.d("mnhaxueip4XCv1n5576AGrLk4Te9r5sCCrn6Q7nzqfjVFPQQcVxjzW58BEc=", -1052037591)
      );
      this.difference = this.bool(
         S.d("1xaBPboDy5A=", 1424613825),
         S.d("ySurpPddApvCkzFU0rL5COze09M5YQ==", -1625556633),
         true,
         S.d("9E72mOhr79rMdluXds8Kz1rflU6dWjU9ZyelpX+CByTXb4P+y4FmtP8Lc0BXsBOxMcGsi0oFnVgALJNYTnFGtjyGRySyy8qg", -1037991590)
      );
      this.armour = this.bool(
         S.d("HY0xfp/h1/M=", -11830515),
         S.d("6M9R49tbXXhpL0ZI", -1367858660),
         true,
         S.d("xiRyqZSj6hU2tDTgci36UYxCcRNGyKVZzRJws9Bw1NZSlWswGgV1Cn3yy4MNpB3e90s0yH5Msmtjr6dq5Yu9yTjn", -269588279)
      );
      this.hudX = var1.get(
         this.cat,
         S.d("BUgu7g7cmtYI9s3cUWdK9VSPDXOOW6bjPhgXZg==", -1068219912),
         0.5,
         S.d("7R/8fv58+eT9DvLIf1HANwpo2tSeGtH/xpTq/KPoxPCcXGI7sxbbzPCZSZWPzp82mHJRXTRBgjaAXsnAKhD4sTTNH+LFj+ZXZJdChA==", -504248394),
         0.0,
         1.0
      );
      this.hudY = var1.get(
         this.cat,
         S.d("NqQU/92ePghGyikPAmQnmPEZjlaKDoaLoDMIUQ==", -666438791),
         0.66,
         S.d("w1ZgbGO8fquyxyPdUtD7KVrsjhzGQWcdb4OYBecbMSnDgIvRQdE9uL4C02KiJMn5XjsKeGqiSUqBt0frubGRsZ2wW3ktcGI1", -1211831387),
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
   protected boolean onSend(C_03562565<?> var1) {
      if (var1 instanceof C_94816707 && ((C_94816707)var1).m_62746061() == C_11587539.f_13181237) {
         C_42232651 var2 = ((C_94816707)var1).m_22189017(Minecraft.m_20213497().f_26407825);
         if (var2 instanceof C_40996800 && !Bots.isBot(Minecraft.m_20213497(), (C_40996800)var2)) {
            this.lastHitId = var2.m_27036738();
            this.lastHitAt = System.currentTimeMillis();
         }
      }

      return false;
   }

   private C_40996800 pick(Minecraft var1) {
      C_40996800 var2 = Recovered_22.target();
      if (var2 != null) {
         return var2;
      }

      if (this.lastHitId != -1 && System.currentTimeMillis() - this.lastHitAt < 4000L && var1.f_26407825 != null) {
         C_42232651 var3 = var1.f_26407825.m_99124674(this.lastHitId);
         if (var3 instanceof C_40996800 && !var3.f_42219270 && var1.f_28396371.m_22973163(var3) < 8.0F) {
            return (C_40996800)var3;
         }
      }

      return null;
   }

   private int[] size(C_40996800 var1) {
      String var2 = this.style.getString();
      int[] var3;
      if (S.d("kqm7SJz2jeQsUr9FYwY=", 1256171793).equals(var2)) {
         var3 = new int[]{this.head.getBoolean() ? 140 : 110, 42};
      } else if (S.d("cR8etmYO1ZDxvTUf+1U=", 1196954054).equals(var2)) {
         var3 = new int[]{this.head.getBoolean() ? 118 : 96, this.armour.getBoolean() ? 30 : 22};
      } else {
         var3 = new int[]{this.head.getBoolean() ? 150 : 116, this.armour.getBoolean() ? 46 : 38};
      }

      if (var1 == null) {
         return var3;
      }

      C_23014920 var4 = HudStyle.font(this.font.getString());
      int var5 = var4.m_09235706(HudStyle.displayName(var1));
      int var6;
      if (S.d("gTKe1D5BpBhg7362Mj4=", 416789762).equals(var2)) {
         int var7 = this.head.getBoolean() ? 3 + (var3[1] - 4 - 6) + 5 : 4;
         var6 = var7 + var5 + (this.difference.getBoolean() ? 24 : 0) + 4;
      } else if (S.d("qSwUshL9zWZ2PBDxxuU=", 515921520).equals(var2)) {
         var6 = (this.head.getBoolean() ? 24 : 0) + var5 + 34;
      } else {
         int var9 = this.head.getBoolean() ? 6 + (var3[1] - 12) + 7 : 7;
         int var8 = this.difference.getBoolean() ? var4.m_09235706(S.d("8uyeutenhtR4/Hr8IVg=", 866440710)) + 6 : 0;
         var6 = var9 + var5 + 2 + var8 + 7;
      }

      return new int[]{Math.max(var3[0], var6), var3[1]};
   }

   @SubscribeEvent
   public void onOverlay(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.m_20213497();
      long var3 = System.currentTimeMillis();
      float var5 = this.lastFrame == 0L ? 0.0F : Math.min(0.1F, (float)(var3 - this.lastFrame) / 1000.0F);
      this.lastFrame = var3;
      if (this.on() && var2.f_28396371 != null && !var2.f_58088711.f_06955029 && !(var2.f_70816363 instanceof HudEditor)) {
         C_40996800 var6 = this.pick(var2);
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
            int[] var9 = this.placeBox(var1.resolution.m_39119333(), var1.resolution.m_16103615(), Math.round(var7[0] * var8), Math.round(var7[1] * var8));
            float var10 = 1.0F - (1.0F - this.shown) * (1.0F - this.shown);
            C_37925375.m_55305366();
            C_37925375.m_36201038(var9[0] + var7[0] * var8 / 2.0F, var9[1] + var7[1] * var8 / 2.0F, 0.0F);
            C_37925375.m_77345436(var8 * (0.92F + 0.08F * var10), var8 * (0.92F + 0.08F * var10), 1.0F);
            C_37925375.m_36201038(-var7[0] / 2.0F, -var7[1] / 2.0F, 0.0F);
            this.draw(var2, this.target, var10, var5);
            C_37925375.m_23590488();
            C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
         } else {
            if (this.shown <= 0.0F) {
               this.target = null;
            }
         }
      } else {
         this.shown = 0.0F;
      }
   }

   private void draw(Minecraft var1, C_40996800 var2, float var3, float var4) {
      C_23014920 var5 = HudStyle.font(this.font.getString());
      float var6 = Math.max(1.0F, var2.m_42484344());
      float var7 = Math.max(0.0F, var2.m_09697920());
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

      if (var2.f_51635995 == var2.f_08273840 - 1) {
         this.trailHold = System.currentTimeMillis() + 350L;
      }

      String var8 = this.style.getString();
      if (S.d("UlCKowg3Lv+Yr0IUOFk=", 1176338206).equals(var8)) {
         this.classic(var1, var5, var2, var3, var6, var7);
      } else if (S.d("fMNETUlSKd0Q4MfLMmU=", 1529841958).equals(var8)) {
         this.minimal(var1, var5, var2, var3, var6, var7);
      } else {
         this.snowy(var1, var5, var2, var3, var6, var7);
      }
   }

   private void snowy(Minecraft var1, C_23014920 var2, C_40996800 var3, float var4, float var5, float var6) {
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
      float var14 = var13 != null ? Math.max(16, var2.m_09235706(var13[0] + S.d("jLo=", -1465283362) + var13[1]) + 6) : 0.0F;
      var2.m_27673420(var2.m_62332220(HudStyle.displayName(var3), Math.round(var19 - var11 - var14 - 2.0F)), var11, 7.0F, fade(-1, var4));
      if (var13 != null) {
         int var15 = Integer.parseInt(var13[2]);
         Draw.round(var19 - var14, 5.5F, var14, var2.f_30706543 + 2, 3.0F, fade(var15 & 16777215 | 1073741824, var4));
         String var16 = var13[0] + S.d("jkI=", -196553895) + var13[1];
         var2.m_27673420(var16, var19 - var14 / 2.0F - var2.m_09235706(var16) / 2.0F, 7.0F, fade(var15, var4));
      }

      int var20 = HudStyle.healthBlend(var6 / var5);
      float var21 = 9 + var2.f_30706543;
      this.healthText(var2, var3, var11, var21, var20, var4);
      float var17 = var21 + var2.f_30706543 + 2.0F;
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

   private void classic(Minecraft var1, C_23014920 var2, C_40996800 var3, float var4, float var5, float var6) {
      int[] var7 = this.size(var3);
      int var8 = var7[0];
      int var9 = var7[1];
      C_29058632.m_57734177(0, 0, var8, var9, Math.round(160.0F * var4 * this.opacity.getInt(100) / 100.0F) << 24);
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
      var2.m_27673420(var2.m_62332220(HudStyle.displayName(var3), var14), var10, 4.0F, fade(-1, var4));
      int var15 = HudStyle.healthBlend(var6 / var5);
      this.healthText(var2, var3, var10, 6 + var2.f_30706543, var15, var4);
      if (var17 != null) {
         int var16 = Integer.parseInt(var17[2]);
         var2.m_27673420(var17[0], var13 - var2.m_09235706(var17[0]), 4.0F, fade(var16, var4));
         var2.m_27673420(var17[1], var13 - var2.m_09235706(var17[1]), 6 + var2.f_30706543, fade(var16, var4));
      }

      if (this.armour.getBoolean()) {
         drawGear(var1, var3, var10, var9 - var11 - 12);
      }

      C_29058632.m_57734177(0, var9 - var11, var8, var9, Math.round(128.0F * var4) << 24);
      if (this.trailHealth > this.barHealth) {
         C_29058632.m_57734177(0, var9 - var11, Math.round(var8 * Math.min(1.0F, this.trailHealth / var5)), var9, fade(-1862270977, var4));
      }

      C_29058632.m_57734177(0, var9 - var11, Math.round(var8 * Math.min(1.0F, this.barHealth / var5)), var9, fade(var15, var4));
   }

   private void minimal(Minecraft var1, C_23014920 var2, C_40996800 var3, float var4, float var5, float var6) {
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
      var2.m_27673420(var2.m_62332220(var12, var8 - var9 - 30), var9, 1.0F, fade(-1, var4));
      String var13 = HudStyle.health(var6 + var3.m_25185826(), S.d("mWm2P3l6f3x+RPFLiZPCJzG5Bqq1qQ==", 530585784).equals(this.healthUnit.getString()));
      float var14 = var8 - var2.m_09235706(var13) - (this.heartIcon.getBoolean() ? 9 : 0);
      if (this.heartIcon.getBoolean()) {
         Draw.icon(S.d("uZi+FQI++EZaeZqnfCz9Ycx1", 1119246819), var14, 1.0F, 7.0F, fade(var10, var4));
         var14 += 9.0F;
      }

      var2.m_27673420(var13, var14, 1.0F, fade(var10, var4));
      float var15 = var2.f_30706543 + 4;
      HudStyle.bar(var9, var15, var8 - var9, 2.0F, this.barHealth / var5, var10, var4, this.glow.getBoolean());
      if (var11 != null) {
         int var16 = Integer.parseInt(var11[2]);
         var2.m_27673420(var11[0] + S.d("H2s=", -278172961) + var11[1], var9, var15 + 4.0F, fade(var16, var4));
      }

      if (this.armour.getBoolean()) {
         drawGear(var1, var3, var8 - 52.5F, var15 + 4.0F);
      }
   }

   private void healthText(C_23014920 var1, C_40996800 var2, float var3, float var4, int var5, float var6) {
      String var7 = HudStyle.health(
         var2.m_09697920() + var2.m_25185826(), S.d("dkhSmENM3yL9y6Sb468I6xInCJUaHA==", -195559789).equals(this.healthUnit.getString())
      );
      if (S.d("iCqQkdStZWhbpUJilEA=", 1788272307).equals(this.style.getString())) {
         var1.m_27673420(var7, var3, var4, fade(var5, var6));
         if (this.heartIcon.getBoolean()) {
            Draw.icon(
               S.d("TI/QVRP0E3LsiNJjmlMwYWHt", -1756668601),
               var3 + var1.m_09235706(var7) + 1.0F,
               var4 + (var1.f_30706543 - 7) / 2.0F - 0.5F,
               7.0F,
               fade(-45734, var6)
            );
         }
      } else {
         float var8 = var3;
         if (this.heartIcon.getBoolean()) {
            Draw.icon(S.d("bddKHFZzgX3/kzkZjZNZGIkd", -1198667572), var8, var4 + (var1.f_30706543 - 7) / 2.0F - 0.5F, 7.0F, fade(var5, var6));
            var8 += 9.0F;
         }

         var1.m_27673420(var7, var8, var4, fade(var5, var6));
      }
   }

   private String[] difference(Minecraft var1, C_40996800 var2) {
      if (this.difference.getBoolean() && var1.f_28396371 != null) {
         float var3 = var1.f_28396371.m_09697920() + var1.f_28396371.m_25185826();
         float var4 = var2.m_09697920() + var2.m_25185826();
         float var5 = var3 - var4;
         boolean var6 = S.d("I3ajV+Ew/zpcaeUagjXA/xbD+Qxo8w==", 744327783).equals(this.healthUnit.getString());
         float var7 = var6 ? var5 / 2.0F : var5;
         String var8 = HudStyle.oneDecimal(Math.abs(var7));
         if (Math.abs(var5) < 1.0F) {
            return new String[]{S.d("AH8=", -735016529), var8, String.valueOf(-11654)};
         } else {
            return var5 > 0.0F
               ? new String[]{S.d("ql8=", 847175219), S.d("4D4=", -304083235) + var8, String.valueOf(-9506656)}
               : new String[]{S.d("j0Q=", -840007913), S.d("8w4=", -1555264165) + var8, String.valueOf(-41105)};
         }
      } else {
         return null;
      }
   }

   private static void hurtFlash(C_40996800 var0, int var1, int var2, int var3, float var4) {
      if (var0.f_51635995 > 0) {
         float var5 = (float)var0.f_51635995 / Math.max(1, var0.f_08273840);
         Draw.round(var1, var2, var3, var3, 2.0F, Math.round(144.0F * var5 * var4) << 24 | 16724032);
      }
   }

   private static int fade(int var0, float var1) {
      return Math.max(4, Math.round((var0 >>> 24) * var1)) << 24 | var0 & 16777215;
   }

   private static void drawFace(Minecraft var0, C_40996800 var1, int var2, int var3, int var4, float var5) {
      C_97147141 var6 = var0.m_55181026() == null ? null : var0.m_55181026().m_00890679(var1.m_90846921());
      if (var6 != null) {
         var0.m_65924382().m_69671809(var6.m_29959732());
         C_37925375.m_94088189();
         C_37925375.m_64365553(1.0F, 1.0F, 1.0F, var5);
         C_29058632.m_83816474(var2, var3, 8.0F, 8.0F, 8, 8, var4, var4, 64.0F, 64.0F);
         C_29058632.m_83816474(var2, var3, 40.0F, 8.0F, 8, 8, var4, var4, 64.0F, 64.0F);
         C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   private static void drawGear(Minecraft var0, C_40996800 var1, float var2, float var3) {
      C_37925375.m_55305366();
      C_37925375.m_36201038(var2, var3, 0.0F);
      C_37925375.m_77345436(0.62F, 0.62F, 1.0F);
      HudStyle.beforeItems();
      C_14999373.m_28358909();
      int var4 = 0;
      C_88708284 var5 = var1.m_68650840();
      if (var5 != null) {
         var0.m_84598725().m_28591838(var5, 0, 0);
         var4++;
      }

      for (int var6 = 3; var6 >= 0; var6--) {
         C_88708284 var7 = var1.f_29439708.f_52412003[var6];
         if (var7 != null) {
            var0.m_84598725().m_28591838(var7, var4 * 17, 0);
            var4++;
         }
      }

      C_14999373.m_94129982();
      HudStyle.afterItems();
      C_37925375.m_94088189();
      C_37925375.m_23590488();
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
   public int[] previewSize(C_23014920 var1) {
      int[] var2 = this.size(Minecraft.m_20213497().f_28396371);
      float var3 = this.scale.getInt(100) / 100.0F;
      return new int[]{Math.round(var2[0] * var3), Math.round(var2[1] * var3)};
   }

   @Override
   public void drawPreview(C_23014920 var1, int var2, int var3) {
      Minecraft var4 = Minecraft.m_20213497();
      int[] var5 = this.size(Minecraft.m_20213497().f_28396371);
      float var6 = this.scale.getInt(100) / 100.0F;
      if (var4.f_28396371 == null) {
         HudStyle.card(var2, var3, var5[0] * var6, var5[1] * var6, 6.0F, 1.0F);
      } else {
         C_37925375.m_55305366();
         C_37925375.m_36201038(var2, var3, 0.0F);
         C_37925375.m_77345436(var6, var6, 1.0F);
         this.barHealth = -1.0F;
         this.draw(var4, var4.f_28396371, 1.0F, 0.0F);
         this.barHealth = -1.0F;
         C_37925375.m_23590488();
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
