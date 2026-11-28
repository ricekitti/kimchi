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
import com.snowy.z.Recovered_3j;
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
   public static final String CAT_ARRAYLIST = S.d("ggioQYh7JOiqJ2OTsTPerjer", 976158844);
   public static final String CAT_SHOWN = S.d("Esej+uiy+tLKjQiFIy/i5E5svpLfZ+BEgWj9jxqaSz0m8w==", -152962385);
   public static final String CAT_NOTIFICATIONS = S.d("5ppEWxUpk+Ug2l7prrL+/C1QoSmEObIi65c=", 531118958);
   public static final String ARRAYLIST = S.d("bbU09C3ECLOilTvS7zSBxciu", 582768893);
   public static final String NOTIFICATIONS = S.d("WvVtsWe1y6K9OXAFZOtbaCancOTqOq5g62E=", 1519324000);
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
      S.d("XsWzDlitLDFjxlXrokMzyHkY9+rCdg==", 163394301), S.d("LKHQXTUwkx1Qvgt8ovokrw==", 1659991206), S.d("Ys7uTE0p6ikd51i/QnNQgw==", -2025883743)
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
         S.d("hlRq8Dz5CJalaaRmX0A=", 341728204), S.d("jUXlLx8LzCRQhSCFmfjBhfW4QJtZ/Q==", -240702856), S.d("nNCxz3PyAEUKeh2OaYGmjpedznk=", -156419441)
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
         Minecraft var4 = Minecraft.getMinecraft();
         ScaledResolution var5 = new ScaledResolution(var4);
         Theme.apply(Snowy.instance.getGuiConfig());
         ModuleHud.this.drawList(var1, var5.getScaledWidth(), var5.getScaledHeight(), ModuleHud.this.previewNames(var1), null, var2, var3);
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
         int var4 = new ScaledResolution(Minecraft.getMinecraft()).getScaledWidth();
         float var5 = ModuleHud.this.noticesScale();
         GlStateManager.pushMatrix();
         GlStateManager.translate(var2, var3, 0.0F);
         GlStateManager.scale(var5, var5, 1.0F);
         ModuleHud.this.noticeEdgeL = -var2 / var5;
         ModuleHud.this.noticeEdgeR = (var4 - var2) / var5;
         ModuleHud.this.drawNotice(var1, var4, new ModuleHud.Notice(S.d("e16YEZmLGbBBVDU9QPiUfQ==", -1826757053), true), 0, 0.0F, this.hudX() > 0.5, 1.0F, 0.6F);
         GlStateManager.popMatrix();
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
         ? S.d("vS/bx1ECHZbWiS036+OEoWSvtc3VJe/2LcVV19fI", -1332454857)
         : S.d("w4Od/8Guk3GRiD7qWPdYG8Naeqk=", 1191937494) + var2 + S.d("V4Y=", 321397648);
      this.notices.add(new ModuleHud.Notice(S.d("jEdJVtGxCbA/JqCCM7Ph899wZAWMcEB+wnw=", -314310691), true, var3));

      while (this.notices.size() > 5) {
         this.notices.remove(0);
      }
   }

   public void quietly() {
      this.quiet = true;
   }

   public void configLoaded(String var1) {
      this.quiet = true;
      this.pushCard(S.d("hHbwqQorftqywd/8MA3QUwD3iIJj8Sl2eSU=", 1941139001), var1 == null ? "" : var1, true);
   }

   public ModuleHud(Configuration var1) {
      this.configuration = var1;
      this.targetHudEnabled = var1.get("HUD", "Target HUD", false, "Show the OpenAdjust target panel.");
      this.listEnabled = var1.get(
         S.d("LnM2wb0lcywbRKpaB5mEuvyj", 699446415),
         S.d("XlWReqqD2kUmLQTUmPc=", -87549324),
         true,
         S.d("ZEEqmf4GiHXmbb0EedjSCSeqgEt2U2cAqRzrRhbsAoroLzIsxHL3BseN/i4+Bkos+yWwrw==", -422331081)
      );
      this.listColour = var1.get(
         S.d("lUHmHVxBCg5SIU+WQu36D6cH", -711176756),
         S.d("yKWceDv2s1ZeR4ga", -1665709229),
         S.d("jVwz8HYJpXQLyxs0jO0=", -422369378),
         S.d(
            "w0MHT1PlTX5ySMMHOFOQW1bYVB2BW2xg5zvwZtrIXOiC5/3seYnlbIIC6v3x3uoD9/YJv2sfRIUHaS23ScSVXCh4txOX/nniCDYC2epntwCOWKUshYRrf8+YdTapNHKxbRHH8AT8YGtenJFqXzHVMiIkR73H02sngq7tWgyL7JwHB38zSz8odinoKODOU3+/MdX9oTtEVYykQhsKpLYPT924r4twRciZbQz13bIBlwJdDftM3SmU6ooHOs8ekbzUoFRsOAmypTPvQxWOR8JlNnMm6kSu2Jv0JYkKxQWU9/Qmygsq6Z0OHLIipHS9OBvGNvwgfpf+zpY1TA0ycquzDanHrJwtDw==",
            174792681
         ),
         new String[]{
            S.d("AGpLJRu5TZpHT0P14SA=", -429405470),
            S.d("47dbsgSey11K5Q==", -2101378408),
            S.d("7EyZaScmzgx9qg==", -1897765237),
            S.d("wDPbMBIG1NI5Kyf3", 1134001185)
         }
      );
      this.listCustomColours = var1.get(
         S.d("5cCBWG0Pssqa+UfBvafN7JIb", 1572371211),
         S.d("kHyqZas0Yt2VtEDcWnNs/4KcSAmWo/yOhaqYzA==", -867687351),
         new String[]{S.d("I+5hZowb58QCNcLjLBo=", -1347661132), S.d("6S++8GHVJ1S3CqVCKUA=", 678844730), S.d("s5y6QIZ0xuCVRAsunh0=", -1430959095)},
         S.d(
            "e7RyBGMuP7G7s0lVQXKx3M880Qo1vKo7LrIRsyGvUuza6HdVdbkvIAUpymKyc3GDD0Y9AKCeMGiF6/OP76TmXxQUblk1+n6Z20ISLZSeyWYKHJUYMHS3xRCr/WK7JN6Ai7IjKom74p6OX/FB2F/kkV97tcwPByaq/8AF+7+y2NhGneXudssWP0UN",
            -1219705140
         )
      );
      var1.getCategory(S.d("PTB35ixZYdk0V8+a+EXBV+FGA44S5YR1z/FFr2OFhUESTA==", 706314311)).remove(S.d("7od9j7EETdRrgP4BIbc6EImjTcPvOmNb", 829017699));
      var1.getCategory(S.d("hy7oTxrHo6GUIrD1cO4FW/AWRr0rAxA4+0Mwa+xu3v3RLQ==", 1447054755)).remove(S.d("8LiDTn01W5DeS51JVjcA+D44wqcm8g==", -1050790848));
      var1.getCategory(S.d("+Kewmqz8wMKTO9y7mm48vXy8o4RIuqz287MmWoAognV5RA==", 790604825)).remove(S.d("zgweyVAYgRtN6VTYpjY=", -2103212674));

      for (String var5 : new String[]{S.d("eVTII94k6SlI4mc7gVareKOxdZc=", 435143865), S.d("CS9tEBxP5IfBfLwD", 625181190)}) {
         if (var1.hasCategory(var5)) {
            var1.removeCategory(var1.getCategory(var5));
         }
      }

      Property var6 = var1.getCategory(S.d("X6BIn7uI6szwDBVFcpQzgZux", -1641457958)).remove(S.d("mbzhENt7CVV1p+JEnci7dTHqpn4=", 1604487241));
      Property var7 = var1.getCategory(S.d("ysGpat3sDAzEEH2Enwon5lwy", 1746721688)).remove(S.d("0MxPE83n/g+qFZeCltqnP/k9KY2rkxP378M61yRWdNTxoqVG", 1628871811));
      this.listRounded = var1.get(
         S.d("6K0cxse3ptUsSo46dkXxjvM3", -1786814583),
         S.d("6r2mzXuwwtbmiKBIY04=", -2082587709),
         var7 != null && var7.getBoolean(false),
         S.d("Y/jkYpFIMyoodz5gemg50tr9GG8v1hvcR8TsxVX2h4I=", 1119650703)
      );
      this.listRounding = var1.get(
         S.d("dKprViW7eWTJOdtQZ1/RLJgL", -675853533),
         S.d("YgaQFGLDBXc3ozl5sWtMCA==", -1316138710),
         55,
         S.d("9q4+aBJlCzUx7CmoyE8Ysb2Or2HJA2wSztwznRlHSd1zoihocRdB/l6PJsFg2trJmktyqaYNoNeUONUpSCIVyGj19G56K+lNEJdnJQ==", 714812872),
         0,
         100
      );
      this.listStyle = var1.get(
         S.d("V3oxWSquGIhmRIBMwzWUX+67", -1930667070),
         S.d("oIkZ0ibWjqk30w==", -996413280),
         S.d("XjcY5z7N0xM9Gw==", -1607444554),
         S.d(
            "mDBf+uvtXz2sRmbvAv++rJ2qfSYv7vK9nPGhbGeGIYLd115k+SyUO3hu7Chvzvaxh/oLqx1aAOqpzBEFidrv6SPHqLj0A5FnPP4RgQnNQHmsdysXGBn/T+jbrHI/Sh/sUeSJQVajYLhXqAxqt79LDDr4nQtJWDt13kS3v8WSjcCTtM47qyIve9Osei14CxOa8omeFdgAWsjYRKYc9Kjv9wfk10LyEQik2iKheNBB9zzFvHDh1Xwv37jaY/1mtmdIDcZ/LSo8mE74389nTBLJrr+lMb9COKxfpQgqYm7erXt5YvgOd/aBBXzGh/4NhI0kTmN+GNhgUwrFBY/uYJLOia8DP8KDY+x3",
            546085118
         ),
         new String[]{
            S.d("Z+MQHpHhc8MmzQ==", -144264899), S.d("E1heiXMaWEw=", -1950905469), S.d("TKLWZGeXnU1v5Q==", -1144254381), S.d("noTzQuNxNBxIVA==", -2035301644)
         }
      );
      if (var6 != null && !var6.getBoolean(true) && S.d("ry/eqVhRWg97fQ==", 263056460).equals(this.listStyle.getString())) {
         this.listStyle.set(S.d("clk74NCbirQ=", -727663894));
      }

      this.listSuffix = var1.get(
         S.d("MaqjUo+iDYiW29lolWQeyVRJ", 98543813),
         S.d("US18/hHzsrB6SpR3OQBim6fd", 352098439),
         true,
         S.d("sPXW8jLu7bpMHZhixWJf/HR6OjuEzrWmNNJozbm1HI9CTEU7e3BDP3r6ZpqvjASTYHMf6pWz9eDdWBb6bm/1FLHCwnxAYzvABdA=", 904986377)
      );
      this.listSpeed = var1.get(
         S.d("eVfk8eNi16R1brQkpiuM+Ak2", -1063400564),
         S.d("0c2BR+iYlTCJ+/5ptO2gaqIzPXk=", 1971913251),
         100,
         S.d("q4dAlsuAQlWOZ946l7mnjPt+tY5zHX/T3qyxLgvFwS/EYlPvXmvy6h1vDoBxYyVUt98v7ZqnvuGpk4yi", 1868115080),
         10,
         400
      );
      this.listScale = var1.get(
         S.d("4Duf7ORq+ynxelbGRrw9QA2f", -2085639883),
         S.d("hrOzx3DRPj2epw==", 318116090),
         100,
         S.d("JIBP5pGKCWhzAgTrh4opzH7HAw2rlJ3VY1XV6w==", 2064304845),
         50,
         250
      );
      this.listBgOpacity = var1.get(
         S.d("oXx+zJNguYBRJliChduXYM1t", 636746907),
         S.d("5S1VYxyUh6KdQENxkyQP89c+z6vU/PJqUx8+krEWFpbzDU3r", 1178510667),
         100,
         S.d("kJsSRcvlMKz7dvhf6wXvSKyCE+xDr643geHOAu0BMTfxP1AdjG1H8Ty3VkCFJDgydJDoGxkMwS3CFrYHyNntpQgAaxvFyFJQQX6qdiSk", 36245287),
         0,
         100
      );
      this.listSpacing = var1.get(
         S.d("QZtos+CpFiG2y7KCELw8pXwJ", 1631962013),
         S.d("uLmo7HwO6VAfk0kOEJloYpKXs2RDNZhJ", 235085921),
         0,
         S.d("hOW9bWnSMxPdRuxZsiOj/E47v/0t8aXff3nDd0On7uA8p/vlvfh9vhosMnTOjLIkHSlBJfF12FkPwZl+", 968430290),
         0,
         10
      );
      this.listGlow = var1.get(
         S.d("2+ZVoMp7yREcbXPhUw+FtNNk", 330315818),
         S.d("c6tKzVAHWuU=", -664492964),
         true,
         S.d("6P5Z98a45vGgDZfDwKg4JlEKfGO5p9zasqyVUkp7orAScHabE7p4WD+9dIziX9O20uyjuqVR62S0VBMVXp8RVXfkWUcrDri3yAx+OhhW1LjaoGgydaYa4/MZy+Akh6eVmOU=", -282802471)
      );
      this.lowercase = var1.get(
         S.d("JpV5h1FXcHDvPdmo4ZtNPu0a", 1542304242),
         S.d("DYgmAEdI8fjDni9HTmdAw3qw", 1392001601),
         false,
         S.d(
            "jKY9bf5vIVuvr+SDMuTZz9byIMI6d6uoCcdBbQUjJwqfDL1SX2plFVdTLcrj9qOSiIY4uiSooZLFbcYItXnT/asX2uDUQkfI10xFuhACwhT4BpfqzMTQmNCNfi6kapCzF1WcpXI8bL4=",
            620581751
         )
      );
      double[] var8 = corner(var1.getCategory(S.d("Gelbew2NAbCCHJa19aJc82/W", -562059773)).remove(S.d("MizBqK9iZBIJM9pMjKlEcA==", 11256906)), 1.0, 0.0, 1.0);
      this.listX = var1.get(
         S.d("7/04LbTBn+CcoyJcV4DJ2RTq", 596335129),
         S.d("5l/kmGZTwZU+EaWZZACCPhCGNsQ3pLNjpm2HgA==", -740203279),
         var8[0],
         S.d("g1KlZtSZCY0M76lr0+UZ4H5q7I/KP2CdwXtDufFGKRdW/ruJeRxi/vAlMWyPc4E6igqTkzcZTVFh/REvxTfU0X08vjMC/XgIXD8DMQ==", -1048035130),
         0.0,
         1.0
      );
      this.listY = var1.get(
         S.d("qjZ2xtAX2bY1fIvTOj3I++iT", -490952960),
         S.d("Kb8UU/nyRGa+ukYcPIupB9zqvIroX13S3FeCdQ==", 506836300),
         var8[1],
         S.d("65VlxxFAv5Fc8eXpz6TP0WNgfTjs39vgLwBaI/tJ+BnCOg1DWuU8M5YwYu0/YIGel8m7SxJvIUOAd2mNXR3q+cGMAlm6GLSX", 1208161435),
         0.0,
         1.0
      );
      this.listX.global = true;
      this.listY.global = true;
      this.noticesEnabled = var1.get(
         S.d("yqur+RJXCv9MlTZ5X3r8+0/ei2vy9gELtO0=", 825894674),
         S.d("C+hQvkG6cjaoy4kFAyg=", -1407944167),
         true,
         S.d("Y4BqvIyvCyrnLp/9YDsrMuRC9ZSzzNNepaG/RtdVZhPd41cChP1ZXqHH2EFNe+pg03kNsNwxDY70wghnpt5Uv0zb", -578664150)
      );
      this.noticesStyle = var1.get(
         S.d("PVGtJpCTV+ONOAaIZyTmDDUq77M4JwhfRlk=", 1282617219),
         S.d("syAytuaoClobOQ==", -1847421879),
         S.d("4BQ0Gi20xVjZKG+y", -577410806),
         S.d(
            "5P+ps9dZYjcwK4g8Jvnvq711RUFHRasFTNZ8bcKZlrdpze5bZoJSYijUM8KSFiZgKDdE4E7NezWrNV83Ul5vzcMS7OTtdowFP1S4OwukqU1SQvLoBp8k1HtMxuOg6+4M/sM9zR1PyTDRZ4LaUvyWHr+Bz3HWQlgrYEGk/9LnO8CUTxjwq6bKUYt+PNE=",
            1602595259
         ),
         new String[]{S.d("ITAQMJaN/dvFVexu", 198156457), S.d("vfMKlJ6JFaU=", -1920200742)}
      );
      this.noticesBackground = var1.get(
         S.d("y6fhzea82bOfyh04ec2UCeZcSH81GB1SC4I=", -261724018),
         S.d("NOfdnVPKemJ287UGA87WU+LDnwc=", -37137148),
         true,
         S.d("fFTVzlRX1vLdsspYDA8iMT1udnjbWmrhs/1UH/Zrw8nWitl4qFkwOYvP2xmwwblRlB3tYKwONDVXew==", 1606522104)
      );
      this.noticesScale = var1.get(
         S.d("kkhf88EHG2IelEpuZY6Y8PpkpeY66cec5SQ=", -34540497),
         S.d("mh05cF0rPR3HPw==", -375947847),
         100,
         S.d("FzCNp1HKCgZDjmfJQ+fyZ2WthRV6cGg7D0v6kuw31CYpAt5BAnrvnBfZ0Qk=", -1064702327),
         50,
         250
      );
      this.noticesDuration = var1.get(
         S.d("vqJGinHvWeA04HbVZBdb/ZeZNV53RBLYCYI=", -2119865740),
         S.d("sKAtzd/VBcPc41LoiMQrWXsaWHdSWswAPn4in73fWr0v9M3q", -1596653623),
         2.0,
         S.d("fqfOsd2MOVm2LHJkYgtTY1CYJkV8JEjxTO799gerOUGP5/h3LDWgIOJIe61auoiEfPZyRH4YOLhR36/i", -1579490740),
         0.5,
         6.0
      );
      this.noticesFollowList = var1.get(
         S.d("tpa4u5JV2s51xAEVDGxg4Q5r24s8yLXRIPo=", -1801507053),
         S.d("dRejPyWFMtHBLz+w6Tndd7WUnXFC0eGRm+7G3/OkPwIyfebduRva7WdtJVqUczWZIeqwHkpy9MfVNfpZPFp8kJUmZvY=", 1617288879),
         true,
         S.d("A6gtpy7V50UBGylDE9DGVs4h3LK5/Pshyv7dY/tm9Z3GNOGSGLjqdC1x5SZRshHcIqXVAEVlMQrYZPCFxBk2cRracRg6nreMTEHAcPDGiLx/uD6ZslZatHMPKBQE0A==", -50047832)
      );
      double[] var9 = corner(
         var1.getCategory(S.d("Dx70IzrjJytpOiOzeWvDee639sOY50xcm6A=", -2017748405)).remove(S.d("jWTnbr2cAY5dsF7BC9ji0w==", 1133284531)), 1.0, 0.85, 0.85
      );
      this.noticesX = var1.get(
         S.d("VLIAiPkIpWHObf116QLKY4oEYXmq9Bt1JAA=", -1841876863),
         S.d("U7G/Zt/Og7ImdAStDKWvLlYD4PW3ls0EP2JN6w==", -1724347921),
         var9[0],
         S.d("qLbRu3HwJvPET4kmys0yP6j+npWa00nqV79fnzuMsynoSAG/YFjn5dfV/4z121a9APTKlJcrWJQr4ouwpVsUJ0wREiz7ZWcXj8JKtQ==", 1211059917),
         0.0,
         1.0
      );
      this.noticesY = var1.get(
         S.d("pwFyRcEtWjsgS1lELegN1ujeZVecRcmwxrs=", -676995322),
         S.d("cNy8Ua1WVpevnAEbA20MfJ2TgQfVkEufkm51mg==", 1249257719),
         var9[1],
         S.d("/tRrWn7+9nw00nZe5n5SlhFT32kvSFZJieG+NDJlA/5Bbk948AAJsMq/fM20FEq3o50eILbhZHxFybXEGkSMqs3l+9B/3mCc", -418729016),
         0.0,
         1.0
      );
      this.noticesX.global = true;
      this.noticesY.global = true;
      this.chatPrefix = var1.get(
         S.d("nYV+UmgMlBStMfMyEcEw0zsK+2VpBInK2u4=", 1223328274),
         S.d("mQ6UgES635aotSI82r/IewGVyUvhoQ==", -1289518151),
         S.d("rx7+R3N9ORc=", 1740259211),
         S.d(
            "l4+N3CJ9A7ePuWWm4C2OxYiaVhiZIKXmcI4bz2xzQa39AFIKMFTIccBfl5z4NHwjEE/lvSK7FEnH7KZrebLG+VtIeoc11pmuh0CBbYkhopjXEG6opLCpCf3I4dAny9fcx7jNoM8h4yaSVg41p15n/mP2vZRbHJN0n+BEaUBwQpeHqOCPY7hWiyd7q6yaXTXY0+39xQhJ5AJoZKbrPWkjYSmrbpI=",
            86214021
         ),
         new String[]{S.d("p2ArdYOnaaM=", 1186689242), S.d("CrvQJ60LWSUZCA==", 884328271), S.d("/TgxCcx5zK8=", -2090250859)}
      );
      this.toggleChat = var1.get(
         S.d("pLZZi4bnN2eJmnLEIT+k3dCNBP6IkGJIExk=", 457765383),
         S.d("ngZNPtSmZvNlPOJbPerDmz+nU86cAw==", 1503737076),
         true,
         S.d(
            "1ECbZ4zfbjrybP556QQ+/KFznJqhtY0KUd0uqQG3Za43gg7YDweG2Q4OH8ZpenvSxFxspYfzQuvt+ranPra68INe7hP1eQARkTwxodp7CYsXgtk9JXDMFT3NpegH9NwUUV9dX6esWxjDeN66AZvinlwR6whwBg==",
            1994364449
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
      return new double[]{var7.endsWith(S.d("E3bAiTqtOeQ=", -1911651071)) ? 0.0 : 1.0, var7.startsWith(S.d("G2quI6rRzRUtpEzt", -1829048733)) ? var5 : 0.0};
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
         if (var2 != null && S.d("85x0kHQ57O100kxRTRgh0lvP", -1919288044).equals(var1)) {
            return speedText(var2.getFastMine().speedProp().getDouble(1.5));
         }

         if (var2 != null && S.d("K5eESty8ZzLEDENim/tohp7M54Q/quE9", -178472538).equals(var1)) {
            return var2.getAutoClicker().cpsProp().getInt(10) + S.d("nDkOmjCwthI=", -1986159038);
         }

         if (var2 != null && S.d("d/M96EyR9vMFztBpnKvjAj4g", -1236845887).equals(var1)) {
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
                        if (S.d("P2siXi2xEuB72Wv3", -1283691031).equals(var1) && S.d("zC0HC6RNJ+8hFG20EPteXQ5XZ0W4dTFL", -1655167500).equals(var9)) {
                           return S.d("NrSxnRqax4s=", 669413766);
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
      return var2 + S.d("A34=", 1452692872);
   }

   private int labelWidth(FontRenderer var1, String var2) {
      Integer var3 = this.widthMemo.get(var2);
      if (var3 != null) {
         return var3;
      }

      String var4 = this.suffix(var2);
      String var5 = this.display(var2);
      String var6 = this.display(var4);
      int var7 = var1.getStringWidth(var6 == null ? var5 : var5 + S.d("hgs=", -438468497) + var6);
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
      return !S.d("7WuWBchlEpI=", -1233446010).equals(this.noticesStyle.getString());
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
         boolean var3 = !S.d("f2XVTp4eonL+Mn5qYoAon8Ht", -1223921877).equals(var1)
            && !S.d("lfWr0WKhBncFmjkMtOU2lCmSbZbkm6i6kpg=", 1957821623).equals(var1)
            && !Arrays.asList(
                  S.d("xftzIsOyJUo=", -330993279),
                  S.d("TwRKKZFu2eTqdHA/xn9nMr0jS7nXsQ==", -467263169),
                  S.d("2tOV/geLW19lL00H55WbnA==", -887575695),
                  S.d("NTjyjnlm", -1939349099)
               )
               .contains(var1);
         var2 = this.configuration
            .get(
               S.d("7VxjsDjLOhNpNUxT9mh00Ks0amtcXfkDsnvWdUjFAav3SQ==", 1879807665),
               var1,
               var3,
               S.d("eXa7VQvbtDqB9w==", 867244719)
                  + var1
                  + S.d("ggUtuTWlCTcNwAgzy5GoLsRSQR/vUoahJLsoj2aTmBrgLyu7SQ87khlBRNMn7S7JwqsJg21Nx867/NHfsNDRqw==", 1643409776)
            );
         this.shown.put(var1, var2);
      }

      return var2;
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END) {
         if (injectWelcomePending && Minecraft.getMinecraft().thePlayer != null) {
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
               && !S.d("DYFJEZbCPG1SgIzoThwS6exmmWf9scLpEg0=", 389116557).equals(var3.name)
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
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL
         && var2.thePlayer != null
         && !var2.gameSettings.showDebugInfo
         && !(var2.currentScreen instanceof HudEditor) && !(var2.currentScreen instanceof DropdownGui)) {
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
            this.drawList(var7, var6.getScaledWidth(), var6.getScaledHeight(), this.sorted(var7, var8), this.slid, -1, -1);
         } else {
            this.slid.clear();
         }

         if (!this.noticesEnabled.getBoolean() && this.notices.isEmpty()) {
            this.notices.clear();
         } else {
            this.drawNotices(Snowy.instance.getGuiConfig().noticeFont(), var6.getScaledWidth(), var6.getScaledHeight(), var3);
         }
         if (this.targetHudEnabled.getBoolean()) this.drawTargetHud(var2, var6.getScaledWidth(), var6.getScaledHeight());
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
         GlStateManager.pushMatrix();
         GlStateManager.translate(var43[0], var43[1], 0.0F);
         GlStateManager.scale(var8, var8, 1.0F);
         float var44 = -var43[0] / var8;
         float var13 = (var2 - var43[0]) / var8;
         boolean var14 = this.listX.getDouble(1.0) > 0.5;
         boolean var15 = this.listY.getDouble(0.0) > 0.5;
         String var16 = this.listStyle.getString();
         boolean var17 = S.d("+if+3ywQiBmv1w==", 861547611).equals(var16);
         boolean var18 = S.d("E8CxnC3KuZE=", 1184890516).equals(var16);
         boolean var19 = S.d("wl6IqF0XQ623Cg==", -242904757).equals(var16);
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
            var28[var30] = !S.d("XPQsn3Nc7ipYug==", 745791314).equals(this.listColour.getString()) || !var17 && !var18 ? var39 : Theme.listEdge(var30, var25);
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
                  var24.drawGlow(var33, var37 + 3.0F + var1.getStringWidth(var31 + S.d("Ckw=", -648515336)), var38 + var23, 1157627903);
               }

               var24.drawString(var31, var37 + 3.0F, var38 + var23, var39, false);
               if (var33 != null) {
                  var24.drawString(var33, var37 + 3.0F + var1.getStringWidth(var31 + S.d("D1I=", 1787687330)), var38 + var23, -855310, false);
               }
            } else if (var21) {
               Draw.textGlow(var1, var31, var37 + 3.0F, var38 + var23, -2013265920 | var39 & 16777215);
               var1.drawString(var31, var37 + 3.0F, var38 + var23, var39, false);
               if (var33 != null) {
                  float var60 = var37 + 3.0F + var1.getStringWidth(var31 + S.d("RuA=", 1971641765));
                  Draw.textGlow(var1, var33, var60, var38 + var23, 1157627903);
                  var1.drawString(var33, var60, var38 + var23, -855310, false);
               }
            } else {
               var1.drawStringWithShadow(var31, var37 + 3.0F, var38 + var23, var39);
               if (var33 != null) {
                  var1.drawStringWithShadow(var33, var37 + 3.0F + var1.getStringWidth(var31 + S.d("NX4=", 1501150026)), var38 + var23, -855310);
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

         GlStateManager.popMatrix();
      }
   }

   private int colour(int var1, long var2) {
      String var4 = this.listColour.getString();
      if (S.d("a+uqk4BA/wa1DQ==", -1886740049).equals(var4)) {
         return -1;
      }

      if (S.d("wbwuGYgAAKX7NA==", 610847110).equals(var4)) {
         return Theme.listText(var1, var2);
      }

      if (S.d("KtKIGEx1Kp7bfMwK", 1866107987).equals(var4)) {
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
         Integer var11 = Recovered_3j.parseColour(var10, 255);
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
      GlStateManager.pushMatrix();
      GlStateManager.translate(var8[0], var8[1], 0.0F);
      GlStateManager.scale(var7, var7, 1.0F);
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

      GlStateManager.popMatrix();
   }

   private void drawNotice(FontRenderer var1, int var2, ModuleHud.Notice var3, int var4, float var5, boolean var6, float var7, float var8) {
      var1 = adjustNoticeFont();
      String title = this.display(var3.name);
      String detail = this.display(var3.customSub != null ? var3.customSub : (var3.on ? "Enabled" : "Disabled"));
      int width = Math.max(120, Math.max(var1.getStringWidth(title), var1.getStringWidth(detail)) + 12);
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
      var1.drawStringWithShadow("\u00a7l" + title, left + 3, top + 4, accent);
      var1.drawStringWithShadow(detail, left + 3, top + 13, (alpha << 24) | 0xE6E6EC);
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
      EntityPlayer selected = mc.objectMouseOver != null && mc.objectMouseOver.entityHit instanceof EntityPlayer ? (EntityPlayer)mc.objectMouseOver.entityHit : null;
      long now = System.currentTimeMillis();
      if (selected != null) { this.adjustTarget = selected; this.adjustTargetSeen = now; }
      if (this.adjustTarget == null || now - this.adjustTargetSeen > 1200L || this.adjustTarget.getHealth() <= 0.0F) return;
      EntityPlayer target = this.adjustTarget;
      FontRenderer font = adjustNoticeFont();
      String name = HudStyle.displayName(target);
      int width = Math.max(80, Math.min(165, font.getStringWidth(name) + 24));
      int x = screenWidth / 2 + 18, y = screenHeight / 2 + 18;
      int accent = Theme.stops()[0] | 0xFF000000;
      Draw.round(x, y, width, 24, 0, 0xAA131313);
      float health = Math.max(0.0F, Math.min(1.0F, target.getHealth() / Math.max(1.0F, target.getMaxHealth())));
      this.adjustHealth += (health - this.adjustHealth) * 0.2F;
      Draw.round(x + 2, y + 19, width - 4, 3, 0, 0x8027272A);
      Draw.round(x + 2, y + 19, (width - 4) * Math.max(0.0F, this.adjustHealth), 3, 0, (accent & 0xFFFFFF) | 0x88000000);
      Draw.round(x + 2, y + 19, (width - 4) * health, 3, 0, accent);
      this.drawTargetFace(mc, target, x + 3, y + 4);
      font.drawStringWithShadow(name, x + 20, y + 3, 0xFFE6E6EC);
      this.drawTargetItems(mc, target, x + 20, y + 10);
   }

   private static void drawTargetFace(Minecraft var0, EntityPlayer var1, float var2, float var3) {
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

   private void drawTargetItems(Minecraft var1, EntityPlayer var2, float x, float y) {
      List var4 = this.adjustItems;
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
         float var7 = x;
         GlStateManager.pushMatrix();
         GlStateManager.translate(var7, y, 0.0F);
         GlStateManager.scale(0.5F, 0.5F, 1.0F);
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
}
