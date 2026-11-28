package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderGameOverlayEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.gui.HudEditor;
import com.snowy.gui.HudElement;
import com.snowy.util.Icons;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public final class Recovered_2j implements HudElement {
   public static final String CAT = S.d("OLIf58Bbqwov3Ns8fH/bzaSh", -921446794);
   public static final String HUD = S.d("8C9jdoSA", -2126118731);
   public static final String TAB = S.d("8ldh7w7lXFZHh8SdDZxSQw==", 1763969792);
   public static final String SCOREBOARD = S.d("GmJmOqohnozdH/gQfvbQz0jW9pI=", -479515420);
   private static final int EMERALD_FIRST = 31;
   private static final int DIAMOND_FIRST = 1;
   private static final int[] DIAMOND_UPGRADES = new int[]{360, 1080};
   private static final int[] EMERALD_UPGRADES = new int[]{720, 1440};
   private static final String[] STAGES = new String[]{
      S.d("ujd3dhseiLedGlWT5XYgL+RvOqI=", -886071651),
      S.d("6lpdiJ4VrsWRpUMCeZlEZ1OXfPQ=", -1917137910),
      S.d("UKoqC68prmD1DxpLakFNB6gw6dKptg==", -521412265),
      S.d("97Je5hH21HjDtO2nFwRKrujKuR+41A==", -1945370685),
      S.d("e1J1VFI7JmzBEFAE6TuqDQ==", 2067493889),
      S.d("6jYNIM5nJKyQbXjIfyas6QppDdngLG2S", 517893055),
      S.d("6USQUyGoQE2K25A382K+FA==", 457145412)
   };
   private static final int[] STAGE_TIMES = new int[]{360, 720, 1080, 1440, 1800, 2400, 3000};
   private static final Pattern COUNTDOWN = Pattern.compile(
      S.d("AQMc5tUKt3dnaHDzX/vpfSqpJ5vVvPiVjFg10jAuhxvOD/NYmMOI9BnxVVK3277KenEWJAabYP+M5xRJ2GQ=", -796015150)
   );
   private static final Logger LOGGER = LogManager.getLogger(S.d("FN+nlgxp7RwNJg==", -1864581520));
   private boolean reportedNoCountdown;
   private static final int REFRESH_TICKS = 5;
   private static Recovered_2j instance;
   private final Property enabled;
   private final Property display;
   private final Property showGameTime;
   private final Property showByItems;
   private final Property hudX;
   private final Property hudY;
   private boolean inGame;
   private boolean eightTeams;
   private int ticks;
   private int elapsed = -1;
   private int emeraldCount;
   private int emeraldNext;
   private int diamondCount;
   private int diamondNext;
   private String tabLine;
   private final List<char[]> tabIcons = new ArrayList<>();
   private final List<String> tabIconPrefixes = new ArrayList<>();
   private float[] tabDrawnAt;
   private static final FloatBuffer TAB_MATRIX = BufferUtils.createFloatBuffer(16);
   private boolean tabMatrixTaken;
   private int[] sidebarBox;

   public Recovered_2j(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("V3xn14v9lFyJPvyOteuEy0+7", -1118738768),
         S.d("OjEf4iappCXGoV0cjNk=", 407889001),
         false,
         S.d(
            "RgPevtewRcKNyLPzFLXUhgQbj8NCm6qEGTbY8g3mYTS5QPJqBXz8GezWSgDEqFD5S4eTJhnairr9pCA30j6FsIJVLuXY+X7zU9HhKpb0y13q48encMbpCsA7um2WCkD8xkFhdQroVEA=",
            -1332307334
         )
      );
      this.display = var1.get(
         S.d("q8+smuY74tetAX5KSrBrz0TA", -826504101),
         S.d("7k3mneMLIgdYwfIFEac=", 1921208186),
         S.d("oV4Nm4C4", 715635053),
         S.d(
            "nofkMyuVFm8d71uQzmgZUv8Z5HsAuuFPKF9WtAjpedvM6oNA93rqoMnE79bFXTFzm7J3X5LqVO+cJwVLnJA1Dbfv5MesTvYGNt803KPGrprLRfev1ZMHyKaAYXezC2MmeFUCQCewkyMh+TCYmMTtyCqbDxE29i/peKT7L1VEnylBm2Ncca8UqvtIizXPdVaxJmuYRd6kjrLGGfJCKSIDoeaR3NgiIh0MHAVv1CR3rSjS28+mfQ5AbFRma+LpJnpYxfxCPydZw4RPLodmNJ3/rW1WQuX933iH8k95nxC6rNMWPtrz",
            2106797350
         ),
         new String[]{S.d("C+qRUYGc", -1348524764), S.d("6l6c10CZvpWXYRrjuxezCw==", 572881088), S.d("4VhwG34ZBu2pZoxnfarEFe2cqsQ=", -84590268)}
      );
      this.showGameTime = var1.get(
         S.d("koUIQdvzip+0IIhBC8OGDw1J", 339780397),
         S.d("OA148YOQi+XUA6T5n1QdzA4eiTktc0Nhl1qrWw==", -215873149),
         false,
         S.d("dAW/ZxEDFiiVSv8AvaBSmPY2UUqyTfHzO7TPFH/mry4ItyvvsZ2DSE4gL1OgD4lM3DA=", -1729245745)
      );
      this.showByItems = var1.get(
         S.d("CJn040BDNrY/WBL7UdSt24xb", -48883175),
         S.d("NADAkBFIKmET9BvQOfeH3Q9+qy0uyw/kJsw=", 267320345),
         false,
         S.d(
            "QunWWxJoFOqXPwxSkXr7y8nguM7UR06z/mgwLgNcqW74m8DEO28u7pKGUqHcf1aN1yVEyczyP+9d9rEHCklQ3i5YUxEhdEduiyFV7580zWEbIdVol5uD9iId9qsMW9nF1xA15SuivX9+95ysCuMOB6/4mHkEyZ6XspsIPaKCIhuzZDGNz4yWWfqZ1sQgLrZD6hk48Y3BcH+9VAaW0gulWA33CRv3RrppofhMWniHAf6i9hbQBmXSshc8G1zvW8QLS7pFOEI4PoJxq9+aQWU8kI3eM3kBZCX1+sAhbPxAyWr8IQscL5BBuLxd8i3iFnCEOV4w/lvNkCLYTYU7ipCylCSm2B+IoJnxe3HxON0df1DQwndrmhs=",
            -1401138271
         )
      );
      this.hudX = var1.get(
         S.d("TaGzUGEQxMNIWko430LO14fj", 533005239),
         S.d("ab7EL83PT6Tl5fnY34E8ljtEmkVI4oGdJEn+bA==", -1741087703),
         0.01,
         S.d("uY5fxNwpBRGInKhWxUf3t8JkmKCqBpTqd0SufEpqnWr+bMKtFDMAn+YQKeI2y7BRJ6LF9DO4FZtvi1RUVyf9+0SVjnchBuUmEoTvKg==", -1623415948),
         0.0,
         1.0
      );
      this.hudY = var1.get(
         S.d("NznRUE3OozcUHPINZ4dp1MHE", 1714587241),
         S.d("t9xOk/JXb/XzhqKuhbgSHEgQG0L9lEWPEwqvLw==", -1085404846),
         0.45,
         S.d("yB7x8YQCqXa4xUPlNxHR6Hyq1Ytrs1YUYN7OrNRIAwSeXg7ijPoPoRyjMKdXKi6Al8QGc+szw41ZGFAoKjVVc8Y3Q3qqph23", 1373414258),
         0.0,
         1.0
      );
      this.hudX.global = true;
      this.hudY.global = true;
   }

   private boolean active() {
      return this.enabled.getBoolean() && Recovered_2b.on();
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property displayProp() {
      return this.display;
   }

   public Property showGameTimeProp() {
      return this.showGameTime;
   }

   public Property showByItemsProp() {
      return this.showByItems;
   }

   public static int countdownFor(Item var0) {
      Recovered_2j var1 = instance;
      if (var1 == null || !var1.showByItems.getBoolean() || !var1.showing()) {
         return -1;
      } else if (var0 == Items.diamond) {
         return var1.diamondNext;
      } else {
         return var0 == Items.emerald ? var1.emeraldNext : -1;
      }
   }

   private boolean onTab() {
      return S.d("m2aGYjfAb1/LFB2Nq6ATLw==", 1384352360).equals(this.display.getString());
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.phase == TickEvent.Phase.END) {
         boolean var3 = this.active() && var2.theWorld != null && Recovered_9.ownBedAlive() != null;
         if (!var3) {
            this.inGame = false;
            this.elapsed = -1;
            this.reportedNoCountdown = false;
         } else {
            if (!this.inGame || ++this.ticks >= 5) {
               this.inGame = true;
               this.ticks = 0;
               this.refresh();
            }
         }
      }
   }

   private void refresh() {
      List var1 = Recovered_9.sidebar();
      int var2 = 0;
      int var3 = -1;

      for (int var4 = 1; var4 < var1.size(); var4++) {
         String var5 = Recovered_9.strip((String)var1.get(var4));
         if (Recovered_9.isTeamRow(var5)) {
            var2++;
         } else {
            Matcher var6 = COUNTDOWN.matcher(var5.replaceAll(S.d("jO7II0Hl2xZc7DGc+pMGZ7BH6l9XFCa1", -423374758), "").trim());
            if (var6.find()) {
               for (int var7 = 0; var7 < STAGES.length; var7++) {
                  if (STAGES[var7].equalsIgnoreCase(var6.group(1).trim())) {
                     int var8 = Integer.parseInt(var6.group(2)) * 60 + Integer.parseInt(var6.group(3));
                     var3 = STAGE_TIMES[var7] - var8;
                  }
               }
            }
         }
      }

      this.eightTeams = var2 > 4;
      if (var3 >= 0) {
         this.elapsed = var3;
         int[] var10 = this.spawns(this.elapsed + 1, 31, EMERALD_UPGRADES, true);
         this.emeraldCount = var10[0];
         this.emeraldNext = var10[1];
         int[] var12 = this.spawns(this.elapsed + 1, 1, DIAMOND_UPGRADES, false);
         this.diamondCount = var12[0];
         this.diamondNext = var12[1];
      } else {
         if (!this.reportedNoCountdown && this.elapsed < 0) {
            this.reportedNoCountdown = true;
            StringBuilder var9 = new StringBuilder();

            for (String var13 : var1) {
               var9.append(S.d("bzZG1/gW", 455472004)).append(Recovered_9.strip(var13));
            }

            LOGGER.info(
               S.d(
                  "rx78vTlAO9OG0CcmjuL8IsZfvfJNn0KX+YGNPX0wZNMhH4mKA/SzYHbAAezglMnvUJReoWcYwcp91wecuJ3BHs2UV7kB6NahduhdPIALvSim+1fRS9Em9q4YCWHHWw==",
                  1559969962
               ),
               new Object[]{var9}
            );
         }
      }
   }

   private int interval(boolean var1, int var2) {
      if (!var1) {
         return var2 == 3 ? 12 : (var2 == 2 ? 23 : 30);
      } else if (this.eightTeams) {
         return var2 == 3 ? 35 : (var2 == 2 ? 50 : 65);
      } else {
         return var2 == 3 ? 27 : (var2 == 2 ? 40 : 55);
      }
   }

   private static int tier(int var0, int[] var1) {
      return var0 >= var1[1] ? 3 : (var0 >= var1[0] ? 2 : 1);
   }

   private int[] spawns(int var1, int var2, int[] var3, boolean var4) {
      if (var1 < var2) {
         return new int[]{0, var2 - var1};
      }

      int var5 = 1;
      int var6 = var2;
      int var7 = 0;

      while (true) {
         int var8 = var6 + this.interval(var4, tier(var6, var3));
         int var9 = var7 < var3.length ? var3[var7] : Integer.MAX_VALUE;
         if (var9 <= var1 && var9 < var8) {
            var5++;
            var6 = var9;
            var7++;
         } else {
            if (var8 > var1) {
               return new int[]{var5, Math.max(1, var8 - var1)};
            }

            var5++;
            var6 = var8;
         }
      }
   }

   private boolean showing() {
      return this.active() && this.inGame && this.elapsed >= 0;
   }

   private List<String[]> rows(boolean var1) {
      boolean var2 = this.showing();
      if (!var2 && !var1) {
         return new ArrayList<>();
      }

      int var3 = var2 ? this.elapsed : 754;
      ArrayList var4 = new ArrayList();
      if (this.showGameTime.getBoolean()) {
         var4.add(new String[]{String.valueOf('\ue002'), S.d("UFYLD8++", -238307419) + clock(var3)});
      }

      var4.add(
         new String[]{
            String.valueOf('\ue001'),
            S.d("xG0lA+Pa", -1805113443)
               + (var2 ? this.diamondNext : 22)
               + S.d("PfkW4lVB0Xrj7g==", -243275325)
               + (var2 ? this.diamondCount : 3)
               + S.d("scI=", -2019687054)
         }
      );
      var4.add(
         new String[]{
            String.valueOf('\ue000'),
            S.d("BqRYtqhA", 1820094855)
               + (var2 ? this.emeraldNext : 38)
               + S.d("3yyIMXiuQsqZ9A==", -1064594598)
               + (var2 ? this.emeraldCount : 2)
               + S.d("Zdg=", 1945425625)
         }
      );
      return var4;
   }

   private List<String> sidebarLines() {
      ArrayList var1 = new ArrayList();
      StringBuilder var2 = new StringBuilder();

      for (String[] var4 : this.rows(false)) {
         if (var4[0].charAt(0) == '\ue002') {
            var1.add(var4[0] + var4[1]);
         } else {
            if (var2.length() > 0) {
               var2.append(S.d("xTxxWQ==", -1865752629));
            }

            var2.append(var4[0]).append(var4[1]);
         }
      }

      if (var2.length() > 0) {
         var1.add(var2.toString());
      }

      return var1;
   }

   private static String clock(int var0) {
      return var0 / 60 + S.d("uu8=", 2096326262) + (var0 % 60 < 10 ? S.d("/Pc=", 295974470) : "") + var0 % 60;
   }

   @SubscribeEvent
   public void onRender(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL
         && S.d("lXkGk/PY", -1114185240).equals(this.display.getString())
         && this.showing()
         && !var2.gameSettings.showDebugInfo
         && !(var2.currentScreen instanceof HudEditor)) {
         List var3 = this.hudLines(false);
         HudElement.draw(var2.fontRendererObj, var3, HudElement.box(var2.fontRendererObj, var1.resolution, this, var3));
      }
   }

   @Override
   public List<String> hudLines(boolean var1) {
      ArrayList var2 = new ArrayList();

      for (String[] var4 : this.rows(var1)) {
         var2.add(var4[0] + var4[1]);
      }

      return var2;
   }

   @Override
   public double hudX() {
      return this.hudX.getDouble(0.01);
   }

   @Override
   public double hudY() {
      return this.hudY.getDouble(0.45);
   }

   @Override
   public void setHud(double var1, double var3) {
      this.hudX.set(var1);
      this.hudY.set(var3);
   }

   public static IChatComponent tabFooter(IChatComponent var0) {
      Recovered_2j var1 = instance;
      if (var1 != null) {
         var1.tabDrawnAt = null;
         var1.tabMatrixTaken = false;
      }

      if (var1 != null && var1.onTab() && var1.showing()) {
         StringBuilder var2 = new StringBuilder(S.d("Zha4BA==", -180832056));
         var1.tabIcons.clear();
         var1.tabIconPrefixes.clear();

         for (String[] var4 : var1.rows(false)) {
            if (var2.length() > 2) {
               var2.append(S.d("mgblIVUQ", 180058000));
            }

            var1.tabIconPrefixes.add(var2.toString());
            var1.tabIcons.add(var4[0].toCharArray());
            var2.append(S.d("AXRqNA==", -1782190464)).append(var4[1]);
         }

         var1.tabLine = var2.toString();
         ChatComponentText var5 = new ChatComponentText(var1.tabLine);
         if (var0 == null) {
            return var5;
         }

         ChatComponentText var6 = new ChatComponentText("");
         var6.appendSibling(var0.createCopy());
         var6.appendSibling(new ChatComponentText(S.d("ras=", -1932201042) + var1.tabLine));
         return var6;
      } else {
         return null;
      }
   }

   public static void onTabText(String var0, float var1, float var2) {
      Recovered_2j var3 = instance;
      if (var3 != null && var3.tabLine != null && var0 != null && var0.contains(var3.tabLine)) {
         var3.tabDrawnAt = new float[]{var1 + Minecraft.getMinecraft().fontRendererObj.getStringWidth(var0.substring(0, var0.indexOf(var3.tabLine))), var2};
         ((Buffer)TAB_MATRIX).clear();
         GL11.glGetFloat(2982, TAB_MATRIX);
         var3.tabMatrixTaken = true;
      }
   }

   public static void drawTabIcons() {
      Recovered_2j var0 = instance;
      if (var0 != null && var0.tabDrawnAt != null) {
         FontRenderer var1 = Minecraft.getMinecraft().fontRendererObj;
         GlStateManager.pushMatrix();

         try {
            if (var0.tabMatrixTaken) {
               ((Buffer)TAB_MATRIX).rewind();
               GL11.glLoadMatrix(TAB_MATRIX);
            }

            for (int var2 = 0; var2 < var0.tabIcons.size(); var2++) {
               float var3 = var0.tabDrawnAt[0] + var1.getStringWidth(var0.tabIconPrefixes.get(var2));
               Icons.drawItem(Icons.stack(var0.tabIcons.get(var2)[0]), var3, var0.tabDrawnAt[1]);
            }
         } finally {
            GlStateManager.popMatrix();
         }

         var0.tabDrawnAt = null;
         var0.tabMatrixTaken = false;
      }
   }

   public static boolean wantsSidebar() {
      Recovered_2j var0 = instance;
      return var0 != null && S.d("ByGwpp6W/K2DsqeAE73WVVd0+78=", 1369066117).equals(var0.display.getString()) && var0.showing();
   }

   public static void sidebarBegin() {
      if (instance != null) {
         instance.sidebarBox = null;
      }
   }

   public static void onSidebarRect(int var0, int var1, int var2, int var3) {
      Recovered_2j var4 = instance;
      if (var4 != null) {
         int[] var5 = var4.sidebarBox;
         if (var5 == null) {
            var4.sidebarBox = new int[]{var0, var1, var2, var3};
         } else {
            var5[0] = Math.min(var5[0], var0);
            var5[1] = Math.min(var5[1], var1);
            var5[2] = Math.max(var5[2], var2);
            var5[3] = Math.max(var5[3], var3);
         }
      }
   }

   public static void sidebarEnd() {
      Recovered_2j var0 = instance;
      if (var0 != null && var0.sidebarBox != null && S.d("RJO7J2bL5/X3wTp8UOXg/fmZs1U=", 361957765).equals(var0.display.getString()) && var0.showing()) {
         int[] var1 = var0.sidebarBox;
         var0.sidebarBox = null;
         FontRenderer var2 = Minecraft.getMinecraft().fontRendererObj;
         List var3 = var0.sidebarLines();
         int var4 = 0;

         for (String var6 : var3) {
            var4 = Math.max(var4, Icons.width(var2, var6));
         }

         int var9 = Math.min(var1[0], var1[2] - var4 - 4);
         if (var9 < var1[0]) {
            Gui.drawRect(var9, var1[1], var1[0], var1[1] + var2.FONT_HEIGHT, 1610612736);
            Gui.drawRect(var9, var1[1] + var2.FONT_HEIGHT, var1[0], var1[3], 1342177280);
         }

         int var10 = var1[3];

         for (String var8 : var3) {
            Gui.drawRect(var9, var10, var1[2], var10 + var2.FONT_HEIGHT, 1342177280);
            var10 += var2.FONT_HEIGHT;
         }

         var10 = var1[3];

         for (String var13 : var3) {
            Icons.draw(var2, var13, var9 + 2, var10, -1);
            var10 += var2.FONT_HEIGHT;
         }
      }
   }
}
