package com.snowy.gui;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.network.NetworkPlayerInfo;

import com.snowy.Snowy;
import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderGameOverlayEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.module.Mod;
import com.snowy.module.Mods;
import com.snowy.util.Gradient;
import com.snowy.util.font.SmoothFont;
import com.snowy.z.Recovered_3w;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.input.Keyboard;

public final class ModuleHud {
   public Property targetHudProp() { return this.targetHudEnabled; }
   private static FontRenderer adjustNoticeFont;
   private static FontRenderer adjustNoticeFont() {
      if (adjustNoticeFont == null) adjustNoticeFont = new SmoothFont(SmoothFont.sized("Tahoma"));
      return adjustNoticeFont;
   }
   public static final String CAT_ARRAYLIST = S.d("9VYmnAoq26TDjYP4tBf9+zpX", -1132448539);
   public static final String CAT_SHOWN = S.d("PnJbnFgcwaBQFG7Gu/RsNX2B/5SZnvit3V2oNGJQNlnskA==", 487217627);
   public static final String CAT_NOTIFICATIONS = S.d("K4aEGEs1EME4ytOj0qmttL5egQsveHqMYYk=", 1895731779);
   public static final String ARRAYLIST = S.d("TwCcoligZIDjvbPjLVkbQviq", 762766986);
   public static final String NOTIFICATIONS = S.d("8p/ThhL1XkzGzrqVQRhPm/jSH313nrljs08=", 131881916);
   public static volatile boolean injectWelcomePending;
   private static final int LINE = 11;
   private static final float SLIDE = 0.2F;
   private static final int NOTICE_W = 120;
   private static final int NOTICE_H = 26;
   private static final int SIMPLE_W = 80;
   private static final int SIMPLE_H = 14;
   private static final int NOTICE_GAP = 4;
   private static final int MAX_NOTICES = 5;
   private static final List<String> SAMPLE = Arrays.asList(
      S.d("r28c8l9yCf8jo5Z0htt09hxiOxqq4g==", 1855229009), S.d("RZjgznexLAF+FMcPjsXxhQ==", 2063858300), S.d("YQ34KQMRFIfpfECrN2W/Xg==", -1946906873)
   );
   private final Configuration configuration;
   private final Property listEnabled;
   private final Property listColour;
   private final Property listCustomColours;
   private final Property listRounded;
   private final Property listRounding;
   private final Property listStyle;
   private final Property listSuffix;
   private final Property listSpeed;
   private final Property listScale;
   private final Property listBgOpacity;
   private final Property listSpacing;
   private final Property listGlow;
   private final Property lowercase;
   private final Property listX;
   private final Property listY;
   private final Property noticesEnabled;
   private final Property targetHudEnabled;
   private final Property noticesDuration;
   private final Property noticesStyle;
   private final Property noticesBackground;
   private final Property noticesScale;
   private final Property toggleChat;
   private final Property noticesFollowList;
   private final Property noticesX;
   private final Property noticesY;
   private final Map<String, Property> shown = new HashMap<>();
   private final Map<String, Boolean> lastState = new HashMap<>();
   private final Map<String, Float> slid = new LinkedHashMap<>();
   private final List<ModuleHud.Notice> notices = new ArrayList<>();
   private EntityPlayer adjustTarget;
   private long adjustTargetSeen;
   private float adjustHealth;
   private final List<net.minecraft.item.ItemStack> adjustItems = new ArrayList<>();
   private long lastFrame;
   private boolean quiet;
   private final Property chatPrefix;
   private static final Set<String> NO_MODE = new HashSet<>(
      Arrays.asList(
         S.d("tv0dCo4COl1T7GooZDw=", 834484420), S.d("6f9/wsGaGh1oRgimVB4rf/usYu323w==", -1539238208), S.d("vQYpsoMbYeVK+PoWHoblhOY/WeQ=", -729871656)
      )
   );
   private float noticeEdgeL;
   private float noticeEdgeR;
   private final Map<String, String> suffixMemo = new HashMap<>();
   private final Map<String, Integer> widthMemo = new HashMap<>();
   private final List<String> listNames = new ArrayList<>();
   private final Map<String, Boolean> slideWanted = new HashMap<>();
   final HudMovable LIST = new HudMovable() {
      @Override
      public double hudX() {
         return ModuleHud.this.listX.getDouble(1.0);
      }

      @Override
      public double hudY() {
         return ModuleHud.this.listY.getDouble(0.0);
      }

      @Override
      public void setHud(double var1, double var3) {
         ModuleHud.this.listX.set(var1);
         ModuleHud.this.listY.set(var3);
      }

      @Override
      public int[] previewSize(FontRenderer var1) {
         int[] var2 = ModuleHud.this.listSize(var1, ModuleHud.this.previewNames(var1));
         float var3 = ModuleHud.this.listScale();
         return new int[]{Math.round(var2[0] * var3), Math.round(var2[1] * var3)};
      }

      @Override
      public int[] placeBox(int var1, int var2, int var3, int var4) {
         double var5 = HudElement.clamp(this.hudX());
         double var7 = HudElement.clamp(this.hudY());
         int var9 = (int)Math.round(var5 * var1);
         int var10 = (int)Math.round(var7 * var2);
         int var11 = var5 > 0.5 ? var9 - var3 : var9;
         int var12 = var7 > 0.5 ? var10 - var4 : var10;
         return new int[]{Math.max(0, Math.min(var1 - var3, var11)), Math.max(0, Math.min(var2 - var4, var12))};
      }

      @Override
      public void moveBox(int var1, int var2, int var3, int var4, int var5, int var6) {
         boolean var7 = var1 + var3 / 2.0 > var5 / 2.0;
         boolean var8 = var2 + var4 / 2.0 > var6 / 2.0;
         this.setHud(
            HudElement.clamp((double)(var7 ? var1 + var3 : var1) / Math.max(1, var5)),
            HudElement.clamp((double)(var8 ? var2 + var4 : var2) / Math.max(1, var6))
         );
      }

      @Override
      public void drawPreview(FontRenderer var1, int var2, int var3) {
         Minecraft var4 = Minecraft.func_71410_x();
         ScaledResolution var5 = new ScaledResolution(var4);
         Theme.apply(Snowy.instance.getGuiConfig());
         ModuleHud.this.drawList(var1, var5.func_78326_a(), var5.func_78328_b(), ModuleHud.this.previewNames(var1), null, var2, var3);
      }
   };
   final HudMovable NOTICES = new HudMovable() {
      @Override
      public double hudX() {
         return ModuleHud.this.noticesX.getDouble(1.0);
      }

      @Override
      public double hudY() {
         return ModuleHud.this.noticesY.getDouble(0.85);
      }

      @Override
      public void setHud(double var1, double var3) {
         ModuleHud.this.noticesX.set(var1);
         ModuleHud.this.noticesY.set(var3);
      }

      @Override
      public int[] previewSize(FontRenderer var1) {
         float var2 = ModuleHud.this.noticesScale();
         return new int[]{Math.round(ModuleHud.this.noticeW() * var2), Math.round(ModuleHud.this.noticeH() * var2)};
      }

      @Override
      public void drawPreview(FontRenderer var1, int var2, int var3) {
         Theme.apply(Snowy.instance.getGuiConfig());
         int var4 = new ScaledResolution(Minecraft.func_71410_x()).func_78326_a();
         float var5 = ModuleHud.this.noticesScale();
         GlStateManager.func_179094_E();
         GlStateManager.func_179109_b(var2, var3, 0.0F);
         GlStateManager.func_179152_a(var5, var5, 1.0F);
         ModuleHud.this.noticeEdgeL = -var2 / var5;
         ModuleHud.this.noticeEdgeR = (var4 - var2) / var5;
         ModuleHud.this.drawNotice(var1, var4, new ModuleHud.Notice(S.d("5hlPjPjebVJtSeX3gN+yQw==", -1595376872), true), 0, 0.0F, this.hudX() > 0.5, 1.0F, 0.6F);
         GlStateManager.func_179121_F();
      }
   };

   public void pushCard(String var1, String var2, boolean var3) {
      if (this.noticesEnabled.getBoolean()) {
         this.notices.add(new ModuleHud.Notice(var1, var3, var2));

         while (this.notices.size() > 5) {
            this.notices.remove(0);
         }
      }
   }

   private void showInjectWelcome() {
      int var1 = Snowy.instance.getBinds().clickGui().getInt();
      String var2 = var1 == 0 ? null : Keyboard.getKeyName(var1);
      String var3 = var2 == null
         ? S.d("9EaaiDvd4+hBpy2Mht9dkGFHyK47oloRV+EtOcsn", 1490161389)
         : S.d("k4a18XnKMB0YuZw4GI9F92preh0=", -808298050) + var2 + S.d("hvA=", 1788751790);
      this.notices.add(new ModuleHud.Notice(S.d("oKkmsCLckXyht22pXfJx20niq702Oz7rbWY=", 1246046238), true, var3));

      while (this.notices.size() > 5) {
         this.notices.remove(0);
      }
   }

   public void quietly() {
      this.quiet = true;
   }

   public void configLoaded(String var1) {
      this.quiet = true;
      this.pushCard(S.d("8GKoOjDZ7yNOLq3d6uqGipnsZWzrRwqo5tc=", 2021129853), var1 == null ? "" : var1, true);
   }

   public ModuleHud(Configuration var1) {
      this.configuration = var1;
      this.targetHudEnabled = var1.get("HUD", "Target HUD", false, "Show the OpenAdjust target panel.");
      this.listEnabled = var1.get(
         S.d("Yn0QOVmSgh+Cffybvr7OQ4Ih", 1942555494),
         S.d("9GzlOux1Heu/vGL9aKk=", 1093341270),
         true,
         S.d("IKsFy/p7OTiHMLBHfs7ydHFHC3ChLPzZVnasfk5hl0s3L7mqQfAU8VVsWKfDzypFMoiayA==", 188234536)
      );
      this.listColour = var1.get(
         S.d("7nUGGvJHVP+82DZmeQDR9J/s", 1258835761),
         S.d("Q5klYz/AwMNDvJMC", -1502915732),
         S.d("gz6VeX92id64aBW5kUc=", 72601122),
         S.d(
            "R0Xa03mG7cqri/Pxw+CFJvVPgwLbH3wVmW+MaXTCHJKGFk0vK7BQzfxvu14W4RMMLf9EZSpq5UqFursL2+9QUW+O+04sahExNEe0t2vpiMw2+zHeMXLCO0zwkLlWA54Q0ud+GuzCMjqEfAAeYdnCX0bGOZXM03XJ2HnAF/3Z2WZIexsczifNZPrRTnm7XpsnV/rDSLdN4Eyb1qgt1UUTHKzwD7vubp6BTL/Clgncqqq+5mb0GqYY5MEv8lvVR1NeT4NMT47bItwcpVrepoEZ6ELPFUFkuZ279BAZZnsLpseoRjYGVGaxfyLbvEXCBbfUi37V5HQ75TY2/z3hJwIBfQEfzGBRhQ==",
            89283781
         ),
         new String[]{
            S.d("fpNK6U1+TrVYllKdIUg=", -1950999706),
            S.d("Eb59B44re9GEHA==", 846579350),
            S.d("loGigy7aeO4QnA==", -1872277255),
            S.d("ntr4JPrZGR+5+rth", 175098644)
         }
      );
      this.listCustomColours = var1.get(
         S.d("XGyigEo1tiqc7jXKXBJ6qqSk", -1722091341),
         S.d("fjqmY22OPWdeAcjToDmbGfAhar9nYBqbLaeRhw==", 1045074896),
         new String[]{S.d("mTJySBFozOR9h2c9q1I=", -177903881), S.d("tkH95D6XCkWW5TZiBdU=", 1662420683), S.d("iRVxedvCe/CGI9HZ+t4=", 1756694386)},
         S.d(
            "Ff0Qp5p39l49iUj4FBAg0eJrtfjO8X/Itrbj3uVjI0A9wzncMQUNE6n+50tBU9LceQfVAc7J7VPRP7iz0Fi3FQXyNOi+NfX+M37tXyDUo3i1XkCfc2S56q93KrwS/6gV/EJ1mVdb8wFSSiCqg6r4KNXicXBMbNI1eobD0QGRPdnw4fDdKRRrjxf0",
            -134301854
         )
      );
      var1.getCategory(S.d("TPJp0WWDuNk8+nIdC7s6ACqy1cIPBBt0T4gDDajT6QS3MA==", -527545968)).remove(S.d("rHmgFXhlWEa5G8+hEp0wU1m3YuQGkSdI", -1486857326));
      var1.getCategory(S.d("e+lnlRT+qai5Sh4V4pgqGMJ1lYgsyDO+yh+2i3HZ6NBmrQ==", -1460144513)).remove(S.d("q9cIqQ+XWttXyw6ntuHNqTQpiBvIxA==", -517296795));
      var1.getCategory(S.d("3Pi86YdZcfz9va7gNx638sOf9NtIt6IEQhRwM3Zimukppw==", 2139279611)).remove(S.d("Ej2CqlijVFlZJAFDiLo=", 2047646094));

      for (String var5 : new String[]{S.d("SqFF4hdjXFvmegUIchwOJErdQJs=", -1014759617), S.d("5KHYLfVXHWwVGmLZ", -504408205)}) {
         if (var1.hasCategory(var5)) {
            var1.removeCategory(var1.getCategory(var5));
         }
      }

      Property var6 = var1.getCategory(S.d("61HOXaif8iTuRla6KOYk42Dn", -643171891)).remove(S.d("IRw/9zQUGlZ/sC+O+rGsOFILOus=", 972772411));
      Property var7 = var1.getCategory(S.d("AsGGIIz8mHzUZrzXxG1DUJw8", -347988508))
         .remove(S.d("XBHpLzaZZQ5dGaPLY905UI7aghoTDI+VU5y9R/kwvuSPQB4Y", -2072573539));
      this.listRounded = var1.get(
         S.d("mAWNlemx1o0PuaY4BGm5tnFm", -1598643997),
         S.d("H/Uvps6nTXp7uWsnP+8=", -534955394),
         var7 != null && var7.getBoolean(false),
         S.d("ZMBA1KRoQStcfDazQmMRKlTZG6KYw3R6lyhRsG1ut/4=", -1571485202)
      );
      this.listRounding = var1.get(
         S.d("f9HhK6P7nC34oqeKI2m9EQHt", 1917186721),
         S.d("FgJuFAH3L4uwG5ulMJ0qIw==", -244147835),
         55,
         S.d("2ZHFcOaz8b4tNy3fD7KWLP8lTPE4CV14qn1PLvCtRMgLODhDHfR2djSQj3hAjGxzwLHhwMJf4zXba5IsN+MkS4bglDQygo30RziWCg==", 754998266),
         0,
         100
      );
      this.listStyle = var1.get(
         S.d("D5z6ZxwENzDusQCvFl0XdQPU", 1505932020),
         S.d("wG1T2bS1tn3C3w==", -1305717924),
         S.d("GVYFF5Bq9j0pQA==", 144867783),
         S.d(
            "3FrLxUzJTrxrrOJvWlQT5nigLTp+BtZEBW3QGsELqAIuZVjCgeOtk3tYBsePWcwHsgSBA9MeSZtc3lr70TMKIFAHtCsIk495IT5ML0mRH31t8fkita5VxMrWPch+ZrCKhyCsgfjb6CKvF2M1kcDoPocM38yLzG29cMQkOzjlc7xnMv7k+1iI8XSVI+v1OYX7Mn256CMs3V/3kM2CPvD/pANLk8f1mmxdmH/mBkd8DhpjlIuRzdoYzp0wFTKxv+rAZG+MpPdYH/UqTuPB4PZ6L7tPSCoOazEZr8k+4Mq0JlSGmxo2jnWw+RQPtul1N4bmkKfxnEEuyPyiIq0VwUyQArBimmCt10fX",
            -489459806
         ),
         new String[]{
            S.d("Y8pO8aBApa0+KA==", 2125612451), S.d("zHBOPGui/MM=", 467679613), S.d("kihJcRixtjx1Aw==", -819463886), S.d("upnfttrcQOAqnQ==", -1002541170)
         }
      );
      if (var6 != null && !var6.getBoolean(true) && S.d("m3jFJuvmom4QOg==", 404159751).equals(this.listStyle.getString())) {
         this.listStyle.set(S.d("nNAP0sKETwg=", -731139717));
      }

      this.listSuffix = var1.get(
         S.d("Rocl6UVO1MfIsOC/5jdel9UO", 2059279780),
         S.d("P+uupt3/vbMupnCk+6qOmLJ/", 923311634),
         true,
         S.d("NF166udl4bo4wo/N+u73uTQ12JIPUolYdwguvv/0CoxVL7D6XCy+TGRFpyo9OaVBYD+luiT7d50rmwtK9mbegweNN9nduJf0UFI=", 912278537)
      );
      this.listSpeed = var1.get(
         S.d("ova96vrO5WW/o+JvqPJbJZfK", 2012718024),
         S.d("sTrkFuDUn40C4tyWi39zyGr5F3g=", -1610190220),
         100,
         S.d("vLPf/xCpyBn0y2zKptzoSqbu+T7ZfiudiciFoEf49K5d/PmYgZDRsHRNtNQKnjpzrZOPJ3sKSzBUwJcG", -663664627),
         10,
         400
      );
      this.listScale = var1.get(
         S.d("6vMKslZ+9Y/ubTnevqItn/Tj", -649336008),
         S.d("DhNk15/bve/tDQ==", 1498075462),
         100,
         S.d("9ktYEblYYz9VfLssgUIlCbaszRailbqPhyeX7w==", -1520790055),
         50,
         250
      );
      this.listBgOpacity = var1.get(
         S.d("00nfy6Lgk9qmYps3mU+P8soq", -1180575618),
         S.d("RqZ9CymzwnlA9AKxWMQ9NQkPNDD1exUP6CwdF7d6R0+8Hyj3", -1904249141),
         100,
         S.d("sPUBWeQQYSkP/zJRsbLnjhNhJs9jHms7NVDnniEFj5YTKGeA9OURyYPmWsB51gNzLb45ygNocte/rKLNkgbyW/rsHP7dBOM5zLWstbHY", 685220602),
         0,
         100
      );
      this.listSpacing = var1.get(
         S.d("mWRvO3TuAjP6XVlAtce23jQF", -566663029),
         S.d("4aAXRbGa2laRP6EXFh4q8FE5oo0f/DkN", -504032932),
         0,
         S.d("g6nAlGDXZFmCaNesb8Dy3oVCXpohp/apItmJPonzsuMQ0z6v+9Vqe2DtmtTblY519KAed+SQUS1WmTo5", 576309478),
         0,
         10
      );
      this.listGlow = var1.get(
         S.d("BiZIIcWPYeMgutmREeTyzibI", -1951743745),
         S.d("SXW8Dx1B0k8=", -345207894),
         true,
         S.d(
            "AO+VH2CQ29lcE7uNRZuzZp9uaX5D6gIFBxZ4ZISPcJG/euozz1OxX6UEo9gZf1rArAvZaA2Fry6g3z5ukK9tWFJcPgFub+mh6zriD2YGWRDO3vrwFE/N8TOhlEZT4QEHipA=", -1271366235
         )
      );
      this.lowercase = var1.get(
         S.d("nvCimjsmH7+8JKohbPz95xpQ", 197045276),
         S.d("dQE762jDef5SKI7vI5zixx57", 154641596),
         false,
         S.d(
            "+4nHyrWbLuRE7iJpqambE4BhHd4CH6vJFkqJ8g5nlDb0Rt6uwEmeJQdEwiumR5bSstiONGDAsRuxkRgW44bg1WPSMHX9DBWHnpyvmT/C+E1kwGNQ9tX7/3DNQQJCxw8z8QxQLsN1VEc=",
            -1502783265
         )
      );
      double[] var8 = corner(var1.getCategory(S.d("+jX8U0ooMLRT0HDAyIy7e/sc", -657821513)).remove(S.d("uqyES0t1IgJf1zt4nbX7zA==", 1202848309)), 1.0, 0.0, 1.0);
      this.listX = var1.get(
         S.d("yRNT7QMW1VlBTClNqwCIiN1P", 220174937),
         S.d("JBjXpoqqhDH1fQTBe9tWJ4t4JoOroF12O5fATw==", -1654736703),
         var8[0],
         S.d("f6vj20pPhxKU+2GPfVHR8VauXqcUkmsA+a0gVH9Tg4Ga+XRSfitYtNorhHyWFwcJeLGMT7M79qCPaGT1va9Pv3ntuM/wEmmoy+wSPg==", -641194273),
         0.0,
         1.0
      );
      this.listY = var1.get(
         S.d("kMoM3xIBfw1v9LxuameadvhA", -1431266512),
         S.d("RAvh8jmQUnh49rRidx97CdhrWX1YrG2mp5XZvA==", 182642030),
         var8[1],
         S.d("yqwn5GSo7HvXckZXcMytAa9kHJS+7xCzKhlq5OOncu+RRT6naPc4W/iVy/KLwxSMzOg1rnDWrg5fywfuklzirW5x7WUpKq4c", 1516469113),
         0.0,
         1.0
      );
      this.listX.global = true;
      this.listY.global = true;
      this.noticesEnabled = var1.get(
         S.d("9TUBwH37pDWYuKHDEdNGlwgGjPGjvubTq84=", 94690095),
         S.d("xzdD3zzIq4WDM2QKAhM=", 269547659),
         true,
         S.d("e5AV7OiqMzdGqn7Hvwt2KXm5a4Vj9AclkvWJGYeOso/9CggpGa+Sc3S5igCte5LimIuC14zlQqywWrX+uBDBbybB", -1808597763)
      );
      this.noticesStyle = var1.get(
         S.d("qkt8/NnZ8GK12P92WefJHglwa1rgurFk6Fg=", -1553000537),
         S.d("ePgaOEXI1M9ZPg==", -658774380),
         S.d("iaEaFrZdB7kb3G0u", -1818853183),
         S.d(
            "gKVwEl+crPhWKrCKpxxsx3RvYE8grAvV2B7qfwpAX2Yr2HLddjAquwaelDCHCMbZdnEZWC703vKgK/RUnmI7qL7Y8YAm2HilWt9hEDFAIqOsopTGuPnV7RW1styBWNB6Wr6zLaLNDWrprSmjpVbEm9X3uKPjGLcKqFDnI8VE7iCGu6t+vhCOtpvlIN4=",
            311956130
         ),
         new String[]{S.d("k+JINC7PpyR5UbA8", -114756729), S.d("wsTZCu0q9Qc=", -587383769)}
      );
      this.noticesBackground = var1.get(
         S.d("gBVUwyC1Joblu3rNTRYDsP3ZrqqTgZwJERU=", 990242579),
         S.d("YFbQp+jPIWx/LPksqJ/tlg0Epjo=", -242525944),
         true,
         S.d("bWffX4ImGdx6hMWdVhzvEG9CnEsO6vjsGXjLlTVD+UDZYlE9EL1cQM00aYoRRzCFeLjZ/znwGBTzUw==", -1437033393)
      );
      this.noticesScale = var1.get(
         S.d("gq6mDjhlUyjaBspi8CGejanqeETiIGo/Ovo=", -252389693),
         S.d("pQMye9sEJatH4g==", 1026673547),
         100,
         S.d("R1rChxhOVyDUUHr9mhYpsgq2xDgfb+CB68HJ6N5R8qtzNTnc3dlOvXLXSZw=", 843759007),
         50,
         250
      );
      this.noticesDuration = var1.get(
         S.d("x1lBJiZjTae8Vy5C8bDckMkFwYCSXnVleI4=", 1205047260),
         S.d("7wy9W6O7M+yHXGm9IP1Nf/HxxM01ju/mWdG+fq/rbUr67JEx", 1650650071),
         2.0,
         S.d("e9X+QSh31FX1Kg+HMnlIj4tJLsXV1O62YgYlWbeWXR2ulEx8HfLkd6aZxR3gx3EpOikzqmHBYrVrHTkq", -974989507),
         0.5,
         6.0
      );
      this.noticesFollowList = var1.get(
         S.d("A+SYr905iJH82xOeJE65bsG9Fi0KJ6uSlNQ=", 1707215243),
         S.d("4OY7JQdc/hEdRr4+xUeEICkis0CyuG4fcjQe0nAb1XAFuZ7MAEhhe7mTgQHb8F+kZXZZo4lizLan6p67zpmmWOmZoMg=", 2034990220),
         true,
         S.d("ox+KdLnsJFTApc5w2+uJn2AARLPeFVwLDYMEZYwlGn92FWYfUd107Mjgtdq3guqrpkYh9u/UEI+rZs9eBacRdK1dnxEsPazlBCPMRWiO/3e922PaQ2nUf9IjGU5Riw==", 1973679996)
      );
      double[] var9 = corner(
         var1.getCategory(S.d("voB+lNwdPzdrOmaw6oZelbDJe/HdxPyjmcQ=", -1838229297)).remove(S.d("S1mrEcpDHVjLALbc0kMkrQ==", -567239201)), 1.0, 0.85, 0.85
      );
      this.noticesX = var1.get(
         S.d("Azk2RjLFtTGznGoAOzASzkaUJOAVrmH2C+g=", -1612309651),
         S.d("q04+L20rXz59lBLys2SOhk1sqUf4hLW6/3sTVg==", 1602549193),
         var9[0],
         S.d("yimw6UBOB+VPLl7tHxr0V35NS/e5HWhlG7g4JFa2/pBEmX28dBj4g6I8IeLdbtxBab+eAPN4g5r3o4/Kzo7ix9jcvcbLOSEuG09smA==", -1375296196),
         0.0,
         1.0
      );
      this.noticesY = var1.get(
         S.d("VMys55yGL1YVrFOoFALPgHXvVFhET5HaKoQ=", 15875850),
         S.d("WSATyRdw1rO2zXxA3GxAApRWstGlu5ZZluVw6g==", 913705110),
         var9[1],
         S.d("1UOAo8ltv27N5rFfAxoerRqNKajgaIO4tExjUSqO54cqgsdf9+7C0jQediYMNeLoRj1CzbwQbkYv6xltSKdzmIm5PRxjJmcg", -2079236762),
         0.0,
         1.0
      );
      this.noticesX.global = true;
      this.noticesY.global = true;
      this.chatPrefix = var1.get(
         S.d("qfYg6h4LkFKNaIX20tP4VMVd3qldezEFOBQ=", -1761951532),
         S.d("Ycb3LyZjg1OCY0VSSPPOxEsQxAXFoA==", 474260369),
         S.d("b6sna25v+gc=", -88195627),
         S.d(
            "GTkKw3hWwR3hniZO7N1g0CwHnvicEWJADwbzMDFmpLuSnlbNDOmr281jHZP9KjWIEtKEb3uru6aR/XbvQFlOiIR3klYgBiQ9qko3G3/iCBlL/cVCBJFToWf8wEB4PfDbCdYFn4BWa6CzrGpOi6io3oWYb2JqcVxFbTlHoi4HcmAxMH73SU+8aw3fME8bywohWJBU/Wr0hD80Ept+tRkbKjTpoik=",
            -273830049
         ),
         new String[]{S.d("RFAxiJ4CQvE=", 464721030), S.d("TGU0n6y9N6oi2w==", 474659326), S.d("5HMxLvq5zeY=", 94376842)}
      );
      this.toggleChat = var1.get(
         S.d("zN67LgzsNQscf6emVNKzfvYIRuJxBrydyQ0=", -2119520198),
         S.d("yvTczjPHYIkyIPWuhutJ/0Wxxejp/Q==", -1223281823),
         true,
         S.d(
            "3mM8xB49imjiD7U5KEV9G8ThWNEbTLkG++kjU0IXHlffPJEK56nj+fwqhwrJu9YFBKj64j8C9c4OulEfx2Al7frLLI1zGbzc5ZQPWNEl6AXUGmsOp23a/w+9FfOOGonrw3gHljZs8CJ9DhYYTpmkn1c6mZJMIw==",
            959044119
         )
      );
   }

   public Property chatPrefixProp() {
      return this.chatPrefix;
   }

   private static double[] corner(Property var0, double var1, double var3, double var5) {
      if (var0 == null) {
         return new double[]{var1, var3};
      }

      String var7 = var0.getString();
      return new double[]{var7.endsWith(S.d("1/FRLYKZXhg=", -1683100718)) ? 0.0 : 1.0, var7.startsWith(S.d("DtQJVYYKuEVxxiqX", 2108333643)) ? var5 : 0.0};
   }

   public Property listEnabledProp() {
      return this.listEnabled;
   }

   public Property noticesEnabledProp() {
      return this.noticesEnabled;
   }

   Property listColourProp() {
      return this.listColour;
   }

   Property listCustomColoursProp() {
      return this.listCustomColours;
   }

   Property listRoundedProp() {
      return this.listRounded;
   }

   Property listRoundingProp() {
      return this.listRounding;
   }

   Property listStyleProp() {
      return this.listStyle;
   }

   Property listSuffixProp() {
      return this.listSuffix;
   }

   Property listScaleProp() {
      return this.listScale;
   }

   Property listBgOpacityProp() {
      return this.listBgOpacity;
   }

   private int listBgAlpha(int var1) {
      return Math.round(var1 * Math.max(0, Math.min(100, this.listBgOpacity.getInt(100))) / 100.0F);
   }

   Property listSpacingProp() {
      return this.listSpacing;
   }

   Property listGlowProp() {
      return this.listGlow;
   }

   private int line() {
      return 11 + Math.max(0, Math.min(10, this.listSpacing.getInt(0)));
   }

   private float listScale() {
      return Math.max(0.5F, Math.min(2.5F, this.listScale.getInt(100) / 100.0F));
   }

   Property listSpeedProp() {
      return this.listSpeed;
   }

   private String suffix(String var1) {
      if (this.suffixMemo.containsKey(var1)) {
         return this.suffixMemo.get(var1);
      }

      String var2 = this.suffixUncached(var1);
      this.suffixMemo.put(var1, var2);
      return var2;
   }

   private String suffixUncached(String var1) {
      if (this.listSuffix.getBoolean() && !NO_MODE.contains(var1)) {
         Snowy var2 = Snowy.instance;
         if (var2 != null && S.d("kraYYfdFjpCVSV9940349zwU", 1424028760).equals(var1)) {
            return speedText(var2.getFastMine().speedProp().getDouble(1.5));
         }

         if (var2 != null && S.d("xvYv3YQwfKDKWQILQgDUBrYcZVj0fmv7", -47426221).equals(var1)) {
            return var2.getAutoClicker().cpsProp().getInt(10) + S.d("sqKhjAtOLfo=", -1701123097);
         }

         if (var2 != null && S.d("WLdj72z/d+8RlDP2I8LQ3GrG", 619903301).equals(var1)) {
            return var2.getBedNuker().modeProp().getString().toLowerCase(Locale.ENGLISH);
         }

         for (Mod var4 : Mods.all()) {
            if (var4.name.equals(var1) && var4.suffix() != null) {
               return var4.suffix();
            }
         }

         for (Tab.Module var11 : ClickGui.switchableModules()) {
            if (var11.name.equals(var1)) {
               for (Tab.Section var6 : var11.sections) {
                  for (Setting var8 : var6.settings) {
                     if (var8 instanceof Setting.Mode) {
                        String var9 = ((Setting.Mode)var8).value();
                        if (S.d("IOg35SoOhHrRCQVj", 1731683397).equals(var1) && S.d("RmgwQhX6co/lhteYzXRtZ+igBJSIAmNI", 1083710089).equals(var9)) {
                           return S.d("rlWSrmpxV84=", -1935513659);
                        }

                        return var9;
                     }
                  }
               }

               return null;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   private static String speedText(double var0) {
      String var2 = var0 == Math.floor(var0) ? String.valueOf((int)var0) : String.valueOf(var0);
      return var2 + S.d("YI4=", 1465560852);
   }

   private int labelWidth(FontRenderer var1, String var2) {
      Integer var3 = this.widthMemo.get(var2);
      if (var3 != null) {
         return var3;
      }

      String var4 = this.suffix(var2);
      String var5 = this.display(var2);
      String var6 = this.display(var4);
      int var7 = var1.func_78256_a(var6 == null ? var5 : var5 + S.d("UbM=", -1815849936) + var6);
      this.widthMemo.put(var2, var7);
      return var7;
   }

   private String display(String var1) {
      return var1 != null && this.lowercase.getBoolean() ? var1.toLowerCase(Locale.ROOT) : var1;
   }

   Property lowercaseProp() {
      return this.lowercase;
   }

   Property noticesDurationProp() {
      return this.noticesDuration;
   }

   Property noticesStyleProp() {
      return this.noticesStyle;
   }

   Property noticesBackgroundProp() {
      return this.noticesBackground;
   }

   Property noticesScaleProp() {
      return this.noticesScale;
   }

   Property toggleChatProp() {
      return this.toggleChat;
   }

   private float noticesScale() {
      return Math.max(0.5F, Math.min(2.5F, this.noticesScale.getInt(100) / 100.0F));
   }

   private boolean simpleNotices() {
      return !S.d("E7ewio5MFZw=", 1486840042).equals(this.noticesStyle.getString());
   }

   private int noticeW() {
      return 145;
   }

   private int noticeH() {
      return 24;
   }

   Property noticesFollowListProp() {
      return this.noticesFollowList;
   }

   Property shownProp(String var1) {
      Property var2 = this.shown.get(var1);
      if (var2 == null) {
         boolean var3 = !S.d("DNBJbiLNHXNhFEn2nmcdgbFJ", 260563985).equals(var1)
            && !S.d("3QHpkdn9fOW5t5WNfXoAM9gFhaXPaf5DbQo=", -433208854).equals(var1)
            && !Arrays.asList(
                  S.d("3o+UIiE49pA=", -129169456),
                  S.d("azPAP0B56k36scSUgzTuecBsaBA3Gw==", 1388088881),
                  S.d("/64F0eFwYZk3tJrX/iLeMg==", -75836874),
                  S.d("OTn5z1Vr", 1734130584)
               )
               .contains(var1);
         var2 = this.configuration
            .get(
               S.d("zC9GZVCNL5NkK0L95rqhOiXG0PogK6L5Z21VytXQn+Istg==", -520959919),
               var1,
               var3,
               S.d("pn3WEAAjaHfoiA==", -1121334248)
                  + var1
                  + S.d("EI3LuPu7iJxGvuOjnEjGjhic8139CJenbfT4devzw65cTm5PgR47DWbhVuwqN4KjpvruEhq+RPK+tlNqczMsNg==", -1925748015)
            );
         this.shown.put(var1, var2);
      }

      return var2;
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END) {
         if (injectWelcomePending && Minecraft.func_71410_x().field_71439_g != null) {
            injectWelcomePending = false;
            this.showInjectWelcome();
         }

         for (Tab.Module var3 : ClickGui.switchableModules()) {
            boolean var4;
            try {
               var4 = var3.getter.get();
            } catch (Throwable var7) {
               continue;
            }

            Boolean var5 = this.lastState.put(var3.name, var4);
            boolean var6 = this.noticesFollowList.getBoolean() && !this.shownProp(var3.name).getBoolean();
            if (var5 != null
               && var5 != var4
               && this.noticesEnabled.getBoolean()
               && !this.quiet
               && !S.d("wPK9b+N0RLlLZYEWgzZdvk18e5Vrk2Ddbwg=", -1243643362).equals(var3.name)
               && !var6) {
               this.notices.add(new ModuleHud.Notice(var3.name, var4));

               while (this.notices.size() > 5) {
                  this.notices.remove(0);
               }
            }
         }

         this.quiet = false;
      }
   }

   @SubscribeEvent
   public void onRender(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL
         && var2.field_71439_g != null
         && !var2.field_71474_y.field_74330_P
         && !(var2.field_71462_r instanceof HudEditor) && !(var2.field_71462_r instanceof DropdownGui)) {
         long var3 = System.nanoTime();
         float var5 = this.lastFrame == 0L ? 0.0F : Math.min(0.1F, (float)(var3 - this.lastFrame) / 1.0E9F);
         this.lastFrame = var3;
         Theme.apply(Snowy.instance.getGuiConfig());
         ScaledResolution var6 = var1.resolution;
         if (this.listEnabled.getBoolean()) {
            this.slide(var5);
            FontRenderer var7 = Snowy.instance.getGuiConfig().listFont();
            List var8 = this.listNames;
            var8.clear();
            var8.addAll(this.slid.keySet());
            this.drawList(var7, var6.func_78326_a(), var6.func_78328_b(), this.sorted(var7, var8), this.slid, -1, -1);
         } else {
            this.slid.clear();
         }

         if (!this.noticesEnabled.getBoolean() && this.notices.isEmpty()) {
            this.notices.clear();
         } else {
            this.drawNotices(Snowy.instance.getGuiConfig().noticeFont(), var6.func_78326_a(), var6.func_78328_b(), var3);
         }
         if (this.targetHudEnabled.getBoolean()) this.drawTargetHud(var2, var6.func_78326_a(), var6.func_78328_b());
      }
   }

   private void slide(float var1) {
      Map var2 = this.slideWanted;
      var2.clear();

      for (Tab.Module var4 : ClickGui.switchableModules()) {
         Boolean var5 = this.lastState.get(var4.name);
         var2.put(var4.name, var5 != null && var5 && this.shownProp(var4.name).getBoolean());
      }

      for (Entry var9 : (Set<Entry>)var2.entrySet()) {
         if ((Boolean)var9.getValue() && !this.slid.containsKey(var9.getKey())) {
            this.slid.put((String)var9.getKey(), 0.0F);
         }
      }

      Iterator var8 = this.slid.entrySet().iterator();

      while (var8.hasNext()) {
         Entry var10 = (Entry)var8.next();
         boolean var11 = Boolean.TRUE.equals(var2.get(var10.getKey()));
         float var6 = (Float)var10.getValue() + (var11 ? var1 : -var1) / 0.2F;
         if (var6 <= 0.0F && !var11) {
            var8.remove();
         } else {
            var10.setValue(Math.max(0.0F, Math.min(1.0F, var6)));
         }
      }
   }

   private List<String> sorted(final FontRenderer var1, List<String> var2) {
      this.suffixMemo.clear();
      this.widthMemo.clear();
      Collections.sort(var2, new Comparator<String>() {
         public int compare(String var1x, String var2x) {
            int var3 = ModuleHud.this.labelWidth(var1, var2x) - ModuleHud.this.labelWidth(var1, var1x);
            return var3 != 0 ? var3 : var1x.compareTo(var2x);
         }
      });
      return var2;
   }

   private int[] listSize(FontRenderer var1, List<String> var2) {
      int var3 = 0;

      for (String var5 : var2) {
         var3 = Math.max(var3, this.labelWidth(var1, var5) + 6);
      }

      return new int[]{var3, var2.size() * this.line()};
   }

   private void drawList(FontRenderer var1, int var2, int var3, List<String> var4, Map<String, Float> var5, int var6, int var7) {
      if (!var4.isEmpty()) {
         float var8 = this.listScale();
         int var9 = this.listSize(var1, var4)[0];
         float var10 = 0.0F;

         for (String var12 : var4) {
            var10 += this.line() * ease(var5 == null ? 1.0F : (Float)var5.get(var12));
         }

         int[] var43 = var6 >= 0 ? new int[]{var6, var7} : this.LIST.placeBox(var2, var3, Math.round(var9 * var8), Math.round(var10 * var8));
         GlStateManager.func_179094_E();
         GlStateManager.func_179109_b(var43[0], var43[1], 0.0F);
         GlStateManager.func_179152_a(var8, var8, 1.0F);
         float var44 = -var43[0] / var8;
         float var13 = (var2 - var43[0]) / var8;
         boolean var14 = this.listX.getDouble(1.0) > 0.5;
         boolean var15 = this.listY.getDouble(0.0) > 0.5;
         String var16 = this.listStyle.getString();
         boolean var17 = S.d("FA4zNO35MT3xEQ==", -1917558953).equals(var16);
         boolean var18 = S.d("nMK7FZ7Jr8I=", -214433523).equals(var16);
         boolean var19 = S.d("ADCKaBu6jlC1dA==", 1752189518).equals(var16);
         boolean var20 = var17;
         boolean var21 = Snowy.instance.getGuiConfig().glow() && this.listGlow.getBoolean();
         int var22 = this.line();
         float var23 = (var22 - 7) / 2.0F;
         SmoothFont var24 = var1 instanceof SmoothFont ? (SmoothFont)var1 : null;
         long var25 = Math.round(System.currentTimeMillis() * (this.listSpeed.getInt(100) / 100.0));
         float[] var27 = new float[var4.size()];
         int[] var28 = new int[var4.size()];
         float var29 = var15 ? var10 - this.line() : 0.0F;

         for (int var30 = 0; var30 < var4.size(); var30++) {
            String var31 = (String)var4.get(var30);
            float var32 = ease(var5 == null ? 1.0F : (Float)var5.get(var31));
            String var33 = this.suffix(var31);
            int var34 = this.labelWidth(var1, var31) + 6;
            var31 = this.display(var31);
            var33 = this.display(var33);
            int var35 = var14 ? var9 - var34 : 0;
            float var36 = var14 ? var13 - var35 : var44 - var34 - var35;
            float var37 = var35 + var36 * (1.0F - var32);
            float var38 = var29;
            int var39 = this.colour(var30, var25);
            var27[var30] = var38;
            var28[var30] = !S.d("ugARGEWDsVut3w==", 2056806789).equals(this.listColour.getString()) || !var17 && !var18 ? var39 : Theme.listEdge(var30, var25);
            float var40 = this.listRounded.getBoolean() ? this.listRounding.getInt(55) / 100.0F * (this.line() / 2.0F) : 0.0F;
            if (var20) {
               if (this.listBgAlpha(154) > 0) {
                  if (var21) {
                     int var41 = this.listBgAlpha(154) << 24;
                     int var42 = this.listBgAlpha(80) << 24;
                     Draw.roundHorizontal(var37, var38, var34, this.line(), var40, var14 ? var42 : var41, var14 ? var41 : var42);
                  } else {
                     Draw.round(var37, var38, var34, this.line(), var40, this.listBgAlpha(144) << 24);
                  }
               }
            } else if (var19 && this.listBgAlpha(85) > 0) {
               Draw.round(var37, var38, var34, this.line(), var40, this.listBgAlpha(85) << 24);
            }

            if (var21 && var24 != null) {
               var24.drawGlow(var31, var37 + 3.0F, var38 + var23, -2013265920 | var39 & 16777215);
               if (var33 != null) {
                  var24.drawGlow(var33, var37 + 3.0F + var1.func_78256_a(var31 + S.d("emY=", 1566424642)), var38 + var23, 1157627903);
               }

               var24.func_175065_a(var31, var37 + 3.0F, var38 + var23, var39, false);
               if (var33 != null) {
                  var24.func_175065_a(var33, var37 + 3.0F + var1.func_78256_a(var31 + S.d("Td4=", -531619802)), var38 + var23, -855310, false);
               }
            } else if (var21) {
               Draw.textGlow(var1, var31, var37 + 3.0F, var38 + var23, -2013265920 | var39 & 16777215);
               var1.func_175065_a(var31, var37 + 3.0F, var38 + var23, var39, false);
               if (var33 != null) {
                  float var60 = var37 + 3.0F + var1.func_78256_a(var31 + S.d("iJk=", 438481875));
                  Draw.textGlow(var1, var33, var60, var38 + var23, 1157627903);
                  var1.func_175065_a(var33, var60, var38 + var23, -855310, false);
               }
            } else {
               var1.func_175063_a(var31, var37 + 3.0F, var38 + var23, var39);
               if (var33 != null) {
                  var1.func_175063_a(var33, var37 + 3.0F + var1.func_78256_a(var31 + S.d("ARE=", -1065525525)), var38 + var23, -855310);
               }
            }

            var29 += (var15 ? -this.line() : this.line()) * var32;
         }

         if (var17 || var18) {
            int var45 = var4.size();
            Integer[] var47 = new Integer[var45];

            for (int var48 = 0; var48 < var45; var48++) {
               var47[var48] = var48;
            }

            final float[] var49 = var27;
            Arrays.sort(var47, new Comparator<Integer>() {
               public int compare(Integer var1, Integer var2x) {
                  return Float.compare(var49[var1], var49[var2x]);
               }
            });
            float var51 = var14 ? var9 - 1.5F : 0.0F;
            float var52 = var27[var47[0]];
            float var53 = var27[var47[var45 - 1]] + this.line();
            int[] var54 = new int[var45];

            for (int var55 = 0; var55 < var45; var55++) {
               var54[var55] = var28[var47[var55]] | 0xFF000000;
            }

            if (var21) {
               Draw.glow(var51, var52, 1.5F, var53 - var52, 0.75F, 5.0F, -1862270977, var45 > 1 ? var54 : new int[]{var54[0], var54[0]});
            }

            for (int var56 = 0; var56 < var45; var56++) {
               int var57 = var47[var56];
               int var58 = var28[var57] | 0xFF000000;
               int var59 = var56 + 1 < var45 ? var28[var47[var56 + 1]] | 0xFF000000 : var58;
               float var61 = var56 == 0 ? var52 : var27[var57];
               float var62 = var56 + 1 < var45 ? var27[var47[var56 + 1]] : var53;
               Draw.roundVertical(var51, var61, 1.5F, Math.max(0.0F, var62 - var61), 0.0F, var58, var59);
            }
         }

         GlStateManager.func_179121_F();
      }
   }

   private int colour(int var1, long var2) {
      String var4 = this.listColour.getString();
      if (S.d("60A1cBdxWBu11Q==", -231451213).equals(var4)) {
         return -1;
      }

      if (S.d("F13UWDNFH0RCvQ==", -1717238703).equals(var4)) {
         return Theme.listText(var1, var2);
      }

      if (S.d("1+kvzHykFEjGXKRe", -2144231844).equals(var4)) {
         return this.customColour(var1, var2);
      }

      float var5 = ((float)(var2 % 6000L) / 6000.0F + var1 * 0.04F) % 1.0F;
      return Color.HSBtoRGB(var5, 0.55F, 1.0F) | 0xFF000000;
   }

   private int customColour(int var1, long var2) {
      String[] var4 = this.listCustomColours.getStringList();
      int[] var5 = new int[var4.length];
      int var6 = 0;

      for (String var10 : var4) {
         Integer var11 = Recovered_3w.parseColour(var10, 255);
         if (var11 != null) {
            var5[var6++] = var11;
         }
      }

      if (var6 == 0) {
         return -1;
      }

      if (var6 == 1) {
         return var5[0] | 0xFF000000;
      }

      float var12 = ((float)(var2 % 6000L) / 6000.0F + var1 * 0.04F) % 1.0F;
      float var13 = var12 * var6;
      int var14 = (int)var13 % var6;
      return mix(var5[var14], var5[(var14 + 1) % var6], var13 - (int)var13);
   }

   private static int mix(int var0, int var1, float var2) {
      int var3 = var0 >> 16 & 0xFF;
      int var4 = var0 >> 8 & 0xFF;
      int var5 = var0 & 0xFF;
      int var6 = var1 >> 16 & 0xFF;
      int var7 = var1 >> 8 & 0xFF;
      int var8 = var1 & 0xFF;
      return 0xFF000000
         | Math.round(var3 + (var6 - var3) * var2) << 16
         | Math.round(var4 + (var7 - var4) * var2) << 8
         | Math.round(var5 + (var8 - var5) * var2);
   }

   private List<String> previewNames(FontRenderer var1) {
      ArrayList var2 = new ArrayList();

      for (Tab.Module var4 : ClickGui.switchableModules()) {
         if (Boolean.TRUE.equals(this.lastState.get(var4.name)) && this.shownProp(var4.name).getBoolean()) {
            var2.add(var4.name);
         }
      }

      return this.sorted(var1, var2.isEmpty() ? new ArrayList<>(SAMPLE) : var2);
   }

   private void drawNotices(FontRenderer var1, int var2, int var3, long var4) {
      float var6 = (float)this.noticesDuration.getDouble(2.0);
      float var7 = this.noticesScale();
      int[] var8 = HudElement.place(this.NOTICES, var2, var3, Math.round(this.noticeW() * var7), Math.round(this.noticeH() * var7));
      boolean var9 = this.noticesX.getDouble(1.0) > 0.5;
      boolean var10 = this.noticesY.getDouble(0.85) > 0.5;
      GlStateManager.func_179094_E();
      GlStateManager.func_179109_b(var8[0], var8[1], 0.0F);
      GlStateManager.func_179152_a(var7, var7, 1.0F);
      this.noticeEdgeL = -var8[0] / var7;
      this.noticeEdgeR = (var2 - var8[0]) / var7;
      float var11 = 0.0F;

      for (int var12 = this.notices.size() - 1; var12 >= 0; var12--) {
         ModuleHud.Notice var13 = this.notices.get(var12);
         float var14 = (float)(var4 - var13.born) / 1.0E9F;
         if (var14 > var6 + 0.2F) {
            this.notices.remove(var12);
         } else {
            float var15 = var14 < 0.2F ? ease(var14 / 0.2F) : (var14 > var6 ? 1.0F - ease((var14 - var6) / 0.2F) : 1.0F);
            this.drawNotice(var1, var2, var13, 0, var11, var9, var15, Math.max(0.0F, 1.0F - var14 / var6));
            var11 += (var10 ? -(this.noticeH() + 4) : this.noticeH() + 4) * var15;
         }
      }

      GlStateManager.func_179121_F();
   }

   private void drawNotice(FontRenderer var1, int var2, ModuleHud.Notice var3, int var4, float var5, boolean var6, float var7, float var8) {
      var1 = adjustNoticeFont();
      String title = this.display(var3.name);
      String detail = this.display(var3.customSub != null ? var3.customSub : (var3.on ? "Enabled" : "Disabled"));
      int width = Math.max(120, Math.max(var1.func_78256_a(title), var1.func_78256_a(detail)) + 12);
      int base = var6 ? var4 + 145 - width : var4;
      float slide = var6 ? this.noticeEdgeR - base : this.noticeEdgeL - (base + width);
      int left = Math.round(base + slide * (1.0F - var7));
      int top = Math.round(var5);
      int alpha = Math.max(0, Math.min(255, Math.round(var7 * 255.0F)));
      int accent = Theme.stops()[0] & 0x00FFFFFF | alpha << 24;
      int darkAccent = ((accent >> 16 & 255) * 7 / 10 << 16) | ((accent >> 8 & 255) * 7 / 10 << 8) | (accent & 255) * 7 / 10 | alpha << 24;
      Draw.round(left, top, width, 24, 0, (alpha * 130 / 255 << 24) | 0x19191C);
      Draw.roundOutline(left, top, width, 24, 0, 0.5F, (alpha * 190 / 255 << 24) | 0x19191C, null);
      Draw.roundHorizontal(left, top, width, 1.0F, 0, accent, darkAccent);
      var1.func_175063_a("\u00a7l" + title, left + 3, top + 4, accent);
      var1.func_175063_a(detail, left + 3, top + 13, (alpha << 24) | 0xE6E6EC);
   }

   private static float ease(float var0) {
      float var1 = 1.0F - Math.max(0.0F, Math.min(1.0F, var0));
      return 1.0F - var1 * var1 * var1;
   }

   private static final class Notice {
      final String name;
      final boolean on;
      final String customSub;
      final long born = System.nanoTime();

      Notice(String var1, boolean var2) {
         this(var1, var2, null);
      }

      Notice(String var1, boolean var2, String var3) {
         this.name = var1;
         this.on = var2;
         this.customSub = var3;
      }
   }

   private void drawTargetHud(Minecraft mc, int screenWidth, int screenHeight) {
      EntityPlayer selected = mc.field_71476_x != null && mc.field_71476_x.field_72308_g instanceof EntityPlayer ? (EntityPlayer)mc.field_71476_x.field_72308_g : null;
      long now = System.currentTimeMillis();
      if (selected != null) { this.adjustTarget = selected; this.adjustTargetSeen = now; }
      if (this.adjustTarget == null || now - this.adjustTargetSeen > 1200L || this.adjustTarget.func_110143_aJ() <= 0.0F) return;
      EntityPlayer target = this.adjustTarget;
      FontRenderer font = adjustNoticeFont();
      String name = HudStyle.displayName(target);
      int width = Math.max(80, Math.min(165, font.func_78256_a(name) + 24));
      int x = screenWidth / 2 + 18, y = screenHeight / 2 + 18;
      int accent = Theme.stops()[0] | 0xFF000000;
      Draw.round(x, y, width, 24, 0, 0xAA131313);
      float health = Math.max(0.0F, Math.min(1.0F, target.func_110143_aJ() / Math.max(1.0F, target.func_110138_aP())));
      this.adjustHealth += (health - this.adjustHealth) * 0.2F;
      Draw.round(x + 2, y + 19, width - 4, 3, 0, 0x8027272A);
      Draw.round(x + 2, y + 19, (width - 4) * Math.max(0.0F, this.adjustHealth), 3, 0, (accent & 0xFFFFFF) | 0x88000000);
      Draw.round(x + 2, y + 19, (width - 4) * health, 3, 0, accent);
      this.drawTargetFace(mc, target, x + 3, y + 4);
      font.func_175063_a(name, x + 20, y + 3, 0xFFE6E6EC);
      this.drawTargetItems(mc, target, x + 20, y + 10);
   }

   private static void drawTargetFace(Minecraft var0, EntityPlayer var1, float var2, float var3) {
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

   private void drawTargetItems(Minecraft var1, EntityPlayer var2, float x, float y) {
      List var4 = this.adjustItems;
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
         float var7 = x;
         GlStateManager.func_179094_E();
         GlStateManager.func_179109_b(var7, y, 0.0F);
         GlStateManager.func_179152_a(0.5F, 0.5F, 1.0F);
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
}
