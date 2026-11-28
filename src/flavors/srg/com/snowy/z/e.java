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

public final class e extends Mod {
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
   public static final String HEARTS = S.d("vmmVHEOLCtt7RaswoU1xC0bHyCr1wQ==", 2144347037);
   public static final String HP = S.d("j9ocmfVZZKPkKXl3fGc=", 643308416);
   public static final String MINECRAFT = S.d("P5cWY0+JvNQbKGnFTOuuQrue", -1935616461);
   public static final String THEME = S.d("73nCuK3n5zpZLQ==", 1689551767);
   public static final String LEFT = S.d("57qz89r+45g=", 14590705);
   public static final String RIGHT = S.d("BvDNK18/U0gNBA==", 517546939);
   private final List<e.Anchor> anchors = new ArrayList<>();
   private int anchorCount;
   private final double[] atTmp = new double[3];
   private final float[] screenTmp = new float[2];
   private final List<ItemStack> gearTmp = new ArrayList<>();
   private static final Comparator<e.Anchor> FAR_FIRST = new Comparator<e.Anchor>() {
      public int compare(e.Anchor var1, e.Anchor var2) {
         return Double.compare(var2.dist, var1.dist);
      }
   };
   private static final float GEAR_SCALE = 0.75F;

   public e(Configuration var1) {
      super(
         var1,
         S.d("J7rDE2y+97G01zOdGM6Wgbja", 1962920792),
         S.d("wvJEl5dgT8iKOWSL", -772004183),
         S.d(
            "R4rz9Rj5GxPqZeG11O7vFRNRQLQ3wTCHtQylMwBofy6h4/EQY6UT9UZsffYz28pC1mRfp9DGrhYC+Khjk7MbZk9U7MUVd3IoUFCwJnXhBJJsn9zEg21ixX/dQ7xfzYk0JU5UnGY60fYRp3YEUNv0pnM0",
            -1548410422
         )
      );
      this.scale = this.num(
         S.d("jLoMgJgP", -279743535), S.d("hUkVYx/uPMDgMA==", 1664644631), 100, 25, 200, S.d("920=", -58137605), S.d("jD5BroGYDW7wJ/80XIOTKioP", 174690169)
      );
      this.distanceScale = this.bool(
         S.d("27Z2PHxC", 567550542),
         S.d("hpDHOXL6rXwRMX0E8FvZ1rhGKqvWQvLVIuiC8g==", 1781422793),
         true,
         S.d("EuqS5qdV3MtI1Euhlzs/sI23lusYBwB3H3R9wBBp2VLrV6fY53zC/Y5ggQPYILf17Yr63w==", -612101479)
      );
      this.range = this.num(
         S.d("Bi11w/8T", -112469600),
         S.d("i9T7kt2H57hcpw==", -1012403686),
         96,
         16,
         256,
         S.d("u2dcsHvP+XQ7zmVqauc=", 1817424140),
         S.d("E/ZeT8UNx08BtTOp6XbAkSotaU82WLxjYSTulwjhnFfc5w+yttfNFpqZVPk=", -937329769)
      );
      this.font = this.mode(
         S.d("Uy0PvdIC", -1750957717),
         S.d("8gwnRHGmvec=", -171263144),
         S.d("721hUWBioJHSR1hhCQHk4tXP", 1081912676),
         HudStyle.fonts(),
         S.d("FnshPO3WxNdTIzyC7FjjdWYO", -2073188675)
      );
      this.background = this.bool(
         S.d("8odpn8qx", 1868409892),
         S.d("vQ3F2iFzuVoZ1dmVvzKJYI2p9fQ=", 206136462),
         true,
         S.d("H4uxotf8kB7+AdPXYi3RmQjKl9xCNBHtpUuvEJiVrL6GGFFgMtMPL0vh0IjNZealklc0jzx2jyY=", -1512897732)
      );
      this.backgroundStyle = this.mode(
         S.d("Ih8yJfcH", 880528947),
         S.d("2YiYvLJ+RBEPZ2NX8ht7pMoBIYsP3gyOsUUF6GmU/3s=", -1869898024),
         S.d("S/Tc+Kho9+DDNHVgdzftks9g", -2128617612),
         new String[]{S.d("jnsAMj0BMhXR2zpTsbgd3XEL", 150012714), S.d("hW5Qao3KsEq9VQ==", -2033002120)},
         S.d(
            "Ki3oSI4dDN5H3nTlf+0kyvF6eYEDvzuMkGiacTggsgofFHVtU+SmAlzl6MLrPiLcDq3ujYPi8vqeplAmQf+dqI4F8Zwfn5Oau3Qe929a/zeU4bEqio8kZ+1jE52B1zEJ29dnEJkOvpT+pr0Ll4rXyiPdj8+HDT9rgWgdRuGR/UFe6uRZt8DdMZlQ2fFRt3oSdrCzFwRWOX2fsOlHjBj33NQ8S542+hZiZbCbu3MHu/Pg372dtR8sOClZnSI87g==",
            -1574514631
         )
      );
      this.shownWhen(this.backgroundStyle, this.whenOn(this.background));
      this.opacity = this.num(
         S.d("Z0FmyRjt", 1983487759),
         S.d("bqU9Y4hdno1QKKIWOWo=", 2056903031),
         85,
         0,
         100,
         S.d("a2A=", 1656394648),
         S.d("sACCnmSiiTRaUGPM/mO2MD4mEonHsUwHyJ89dcBZgB23vdBQBGI=", -2020035386)
      );
      final Mod.Shown var2 = this.whenOn(this.background);
      final Mod.Shown var3 = this.whenMode(this.backgroundStyle, S.d("P8Sfp7PAyvipPA==", 448453375));
      this.shownWhen(this.opacity, new Mod.Shown() {
         @Override
         public boolean shown() {
            return var2.shown() && var3.shown();
         }
      });
      this.rounding = this.num(
         S.d("osTESyGs", -1948733219),
         S.d("dsH6NruF2kraWNyzolE1aw==", -1620471650),
         55,
         0,
         100,
         S.d("wxU=", -1168463576),
         S.d("ixHgHf2yXQrGvPIb+mYce+TsZ2qncXoWu63XzgO3YDoTsjD4QAwMfqPaOW8vD0fZwagliXqDa4tYT7zps7+jHiZ/AkRidbx+quM=", 860501012)
      );
      this.shownWhen(this.rounding, new Mod.Shown() {
         @Override
         public boolean shown() {
            return var2.shown() && var3.shown();
         }
      });
      this.glow = this.bool(
         S.d("3tsOcA/c", -1884766830),
         S.d("LjnZFa5lMyI=", -1842907578),
         true,
         S.d("lEjttCmg8onlQ3JrD+iy+wYyjvGlyaElX/iQZa2anespQGQAbpGNCKYKT3p7grFSJMw=", -1177510177)
      );
      var1.getCategory(this.cat).remove(S.d("8kJPWuDQj7PDcQ==", -1871213018));
      this.face = this.bool(
         S.d("hX6lcuZ82QU=", 333739141), S.d("rhKdPmbXXJk=", 1652464631), true, S.d("+3zxHKGZpUtLKR3hXbUPuX3hbFRcIUk0ZyPeD4dw2jcf4g==", -2029031651)
      );
      this.health = this.bool(
         S.d("QxNYAMcfwnw=", 316027685), S.d("i/NsNaJ1Eu2V67Pq", -900042009), true, S.d("ZeBaUcvwivjR0Q3XvIINUTMtKgC1xNxX0SlST0NBQaPzReZrCm8=", -170707473)
      );
      this.healthUnit = this.mode(
         S.d("TISih5QMZxs=", -1325729806),
         S.d("ZNy8cOH0lLaMpDPcgrc1E6XB", -148008082),
         S.d("+SkqufCjJnkUkwZ+6HKx4BDYcMy9Xw==", -339027476),
         new String[]{S.d("KuFPdg3WMJVWKoTfra/lmPuTT/7XHQ==", 1181056959), S.d("wQHnwJ4U+az8PGqeZJI=", 222717864)},
         S.d(
            "OfszptNufumUpiN5+VNad6KL7heSfuVyAZEVuXX3esNdoUrmmqegUvnyfkgKJHFTywtYIy2QvB3OdKOiuyvVs8X/b4FqSYG4RB3m85G0osEy75eMJak3y1ebSOFegKLXvjzdxsbylWe3hXJr4t6tNY434rLhjqi8UDfI1JS+eHFqf64UL+851MkuBJP9MSDIS08=",
            394606432
         )
      );
      this.shownWhen(this.healthUnit, this.whenOn(this.health));
      this.heartIcon = this.bool(
         S.d("/9sfHpxTDpM=", -1317526830),
         S.d("M0wlqy8sCZU3sHiKHdt+bnFBu90=", 807901690),
         true,
         S.d(
            "imhW2l3hsxPZG/hdDIOEI5S/KQFgxfifrOiU5553HLrrUfYV7JFc0xLXbXPQKI2oZQF7Q2qXKwZKnQ54ckWTunuGI0Rxk9EtHguVptt/wclrfrzbnTQfCby7jRq4pKgmKOKriOnfsrHr/V0FCMa1iJSxi64=",
            -1901897104
         )
      );
      this.shownWhen(this.heartIcon, this.whenOn(this.health));
      this.healthSide = this.mode(
         S.d("eMHcmug2+/U=", -49957329),
         S.d("YcAuzXl1BP8QKaYZacW9yzbd0fZn+w==", 1931652898),
         S.d("af/4at5ryeniJA==", 791088937),
         new String[]{S.d("pFMoujcTzWM=", 1309847101), S.d("SgzbFtHoVPdNkQ==", -2081307145)},
         S.d("k8qSI6puwbdf0h5UpBLusxbELKcBw6Fdr9wR2P4ULqls2IY9uievlqHDW/e5zkDHtCxRU080Md6Dz5awHc8377LVmCkeiw2FJAg5cvtq2pqJBf52", 1727437109)
      );
      this.shownWhen(this.healthSide, this.whenOn(this.health));
      this.healthBar = this.bool(
         S.d("QCatrZaWTI4=", 1926575105),
         S.d("oTcM/sLGlUA/btTG+PbVVS0phJA=", -1894502161),
         true,
         S.d("YtPTmwMwzfoyw2wvnRtLtH6qFBScvo9dOmjgPjf7c8GIzAIy+nlYv9ns6z9jx9RzvPfcHdde3kFNuw92", 999799060)
      );
      this.distance = this.bool(
         S.d("vO9FaqKUnyY=", -748189447),
         S.d("MdOarPZAhiTcccRAiCFhtg==", -1233594665),
         false,
         S.d("Kl1UYBTQWgQyVBwZGKIFc7Q7mesNSABBUGdYmLfNcrQPLI2KyYqFGwo0", 1654688948)
      );
      this.armour = this.bool(
         S.d("WLslg7VeArY=", -112395088),
         S.d("GPXLGXfd36DnlqF5", -1603366668),
         true,
         S.d("H+Ekel6Aa2X9PsopRnowkBAwvst5YmXWB4S+RbS64G4P5rZUb9fi9M4SA22ILkLyb01EAh19tKBOuYUdMSLMMAi6", -456723885)
      );
      this.teammates = this.bool(
         S.d("MlslELagqIQ=", 1437275819),
         S.d("sZDXgWN4yL0gaI3HSNu2XdaO", 2089446556),
         true,
         S.d("nqslVCfObuS6zZCczueAKlpB4iD6V8ngWppfec01PQsHWBt8gnoEHGX8xERJWf6O", -900049015)
      );
      this.self = this.bool(
         S.d("n01lBFhHI9s=", 38229860),
         S.d("XNTlkh9IhV6krgOcsZ9W8U5F", -207658039),
         false,
         S.d("Cy2KzdBQAdvdrqt6RoLpnvNgYpNWlwHT+om3JRy2fiW+IS6yaP/6u1IRyx7rCkfiL/zX+pUh6eyTsVb9", -866545565)
      );
   }

   private boolean tagged(Minecraft var1, EntityPlayer var2) {
      if (var2 != var1.field_71439_g) {
         if (var2.field_70128_L || var2.field_70725_aQ > 0) {
            return false;
         } else if (var2.func_82150_aj() && !Snowy.instance.getAntiInvis().enabledProp().getBoolean()) {
            return false;
         } else if (Bots.isBot(var1, var2)) {
            return false;
         } else {
            return !this.teammates.getBoolean() && Teams.isTeammate(var1, var2) ? false : var1.field_71439_g.func_70032_d(var2) <= this.range.getInt(96);
         }
      } else {
         return this.self.getBoolean() && var1.field_71474_y.field_74320_O != 0 && !var2.field_70128_L;
      }
   }

   @Override
   protected boolean hidesName(EntityLivingBase var1) {
      return var1 instanceof EntityPlayer && this.tagged(Minecraft.func_71410_x(), (EntityPlayer)var1);
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      this.anchorCount = 0;
      Minecraft var2 = Minecraft.func_71410_x();
      if (this.on() && var2.field_71441_e != null && var2.field_71439_g != null) {
         WorldDraw.capture(var1);

         for (EntityPlayer var4 : var2.field_71441_e.field_73010_i) {
            if (this.tagged(var2, var4)) {
               WorldDraw.atInto(var4, var1.partialTicks, this.atTmp);
               double var5 = var4.field_70131_O + (var4.func_70093_af() ? 0.35 : 0.55);
               if (WorldDraw.projectInto(this.atTmp[0], this.atTmp[1] + var5, this.atTmp[2], this.screenTmp)) {
                  if (this.anchorCount == this.anchors.size()) {
                     this.anchors.add(new e.Anchor());
                  }

                  e.Anchor var7 = this.anchors.get(this.anchorCount++);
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
      Minecraft var2 = Minecraft.func_71410_x();
      if (this.on() && this.anchorCount != 0) {
         FontRenderer var3 = HudStyle.font(this.font.getString());

         for (int var4 = 0; var4 < this.anchorCount; var4++) {
            e.Anchor var5 = this.anchors.get(var4);
            EntityPlayer var6 = var5.player;
            double var7 = var5.dist;
            float var9 = (float)(10.0 / Math.max(var7, 0.001));
            float var10 = this.distanceScale.getBoolean() ? Math.max(0.25F, Math.min(1.0F, var9)) : Math.min(2.0F, Math.max(1.0F, var9));
            float var11 = var10 * this.scale.getInt(100) / 100.0F;
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(var5.sx, var5.sy, 0.0F);
            GlStateManager.func_179152_a(var11, var11, 1.0F);
            this.drawTag(var2, var3, var6, var7);
            GlStateManager.func_179121_F();
         }

         GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   private void drawTag(Minecraft var1, FontRenderer var2, EntityPlayer var3, double var4) {
      float var6 = this.opacity.getInt(85) / 100.0F;
      boolean var7 = this.glow.getBoolean();
      String var8 = HudStyle.displayName(var3);
      float var9 = var3.func_110143_aJ();
      float var10 = Math.max(0.0F, var3.func_110139_bj());
      float var11 = var3.func_110138_aP();
      boolean var12 = this.heartIcon.getBoolean();
      boolean var13 = S.d("6QM2wGywG4pnYGMZgNdWEt9/cU+npQ==", -190705542).equals(this.healthUnit.getString());
      String var14 = this.health.getBoolean() ? HudStyle.health(var9, var13) : null;
      String var15 = var14 != null && var10 > 0.0F ? S.d("r7I=", -1157266829) + HudStyle.health(var10, var13) : null;
      String var16 = this.distance.getBoolean() ? Math.round(var4) + S.d("70g=", -1641494528) : null;
      int var17 = var2.field_78288_b;
      int var18 = this.face.getBoolean() ? 10 : 0;
      int var19 = var2.func_78256_a(var8);
      int var20 = var14 != null ? (var12 ? 9 : 0) + var2.func_78256_a(var14) + (var15 != null ? var2.func_78256_a(var15) : 0) : 0;
      int var21 = var16 != null ? var2.func_78256_a(var16) : 0;
      boolean var22 = S.d("98OXr6LzJzq6oQ==", -1062201956).equals(this.backgroundStyle.getString());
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

      boolean var32 = S.d("gdaYe4Go6nk=", -1288697170).equals(this.healthSide.getString());
      int var33 = HudStyle.healthBlend(var11 <= 0.0F ? 0.0F : var9 / var11);
      if (var32 && var14 != null) {
         var30 = drawHealth(var2, var30, var31, var17, var14, var15, var12, var33);
         var30 += var24;
      }

      var2.func_175063_a(var8, var30, var31, -1);
      var30 += var19;
      if (!var32 && var14 != null) {
         var30 += var24;
         var30 = drawHealth(var2, var30, var31, var17, var14, var15, var12, var33);
      }

      if (var16 != null) {
         var30 += var24;
         var2.func_175063_a(var16, var30, var31, HudStyle.textDim());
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
         Gui.func_73734_a(var6, var7, var8, var7 + 1, var5);
         Gui.func_73734_a(var6, var9 - 1, var8, var9, var5);
         Gui.func_73734_a(var6, var7 + 1, var6 + 1, var9 - 1, var5);
         Gui.func_73734_a(var8 - 1, var7 + 1, var8, var9 - 1, var5);
      }
   }

   private static float drawHealth(FontRenderer var0, float var1, float var2, int var3, String var4, String var5, boolean var6, int var7) {
      var0.func_175063_a(var4, var1, var2, var7);
      var1 += var0.func_78256_a(var4);
      if (var5 != null) {
         var0.func_175063_a(var5, var1, var2, -22016);
         var1 += var0.func_78256_a(var5);
      }

      if (var6) {
         var1 += 2.0F;
         Draw.icon(S.d("z3GmCybRn4zgAldOgBrhpTAy", 995954650), var1, var2 + (var3 - 7) / 2.0F - 0.5F, 7.0F, var5 != null ? -22016 : var7);
         var1 += 7.0F;
      }

      return var1;
   }

   private static void drawFace(Minecraft var0, EntityPlayer var1, float var2, float var3) {
      NetworkPlayerInfo var4 = var0.func_147114_u().func_175102_a(var1.func_110124_au());
      if (var4 != null) {
         var0.func_110434_K().func_110577_a(var4.func_178837_g());
         GlStateManager.func_179147_l();
         GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.func_179094_E();
         GlStateManager.func_179109_b(var2, var3, 0.0F);
         Gui.func_152125_a(0, 0, 8.0F, 8.0F, 8, 8, 10, 10, 64.0F, 64.0F);
         Gui.func_152125_a(0, 0, 40.0F, 8.0F, 8, 8, 10, 10, 64.0F, 64.0F);
         GlStateManager.func_179121_F();
      }
   }

   private void drawGear(Minecraft var1, EntityPlayer var2, float var3) {
      List var4 = this.gearTmp;
      var4.clear();
      if (var2.func_70694_bm() != null) {
         var4.add(var2.func_70694_bm());
      }

      for (int var5 = 3; var5 >= 0; var5--) {
         ItemStack var6 = var2.field_71071_by.field_70460_b[var5];
         if (var6 != null) {
            var4.add(var6);
         }
      }

      if (!var4.isEmpty()) {
         float var7 = -var4.size() * 16 * 0.75F / 2.0F;
         GlStateManager.func_179094_E();
         GlStateManager.func_179109_b(var7, var3 - 12.0F, 0.0F);
         GlStateManager.func_179152_a(0.75F, 0.75F, 1.0F);
         HudStyle.beforeItems();
         RenderHelper.func_74520_c();

         for (int var8 = 0; var8 < var4.size(); var8++) {
            var1.func_175599_af().func_180450_b((ItemStack)var4.get(var8), var8 * 16, 0);
            var1.func_175599_af().func_175030_a(var1.field_71466_p, (ItemStack)var4.get(var8), var8 * 16, 0);
         }

         RenderHelper.func_74518_a();
         HudStyle.afterItems();
         GlStateManager.func_179147_l();
         GlStateManager.func_179121_F();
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
