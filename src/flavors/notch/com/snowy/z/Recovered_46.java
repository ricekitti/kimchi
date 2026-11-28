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
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public final class Recovered_46 implements HudElement {
   public static final String CAT = S.d("NshrKFBrx+snkjScbhyEck++", 609566506);
   public static final String HUD = S.d("FXr7uXsE", 269209304);
   public static final String TAB = S.d("Qmnojp4oxwV3h79jwY74+Q==", 1021563109);
   public static final String SCOREBOARD = S.d("GwcGl1C2sZHrvCYjR45vAY6dCss=", -620118424);
   private static final int EMERALD_FIRST = 31;
   private static final int DIAMOND_FIRST = 1;
   private static final int[] DIAMOND_UPGRADES = new int[]{360, 1080};
   private static final int[] EMERALD_UPGRADES = new int[]{720, 1440};
   private static final String[] STAGES = new String[]{
      S.d("r70ZlFfBm5h+JK3b8SxK2cLzwXk=", 538572589),
      S.d("PlabjWF0Gq1CFqyohtWwvZjj6Jw=", -2121352109),
      S.d("TxgoJoa/L61tGrjDtMeW5FJ2Px1mKg==", 1880419240),
      S.d("cx/5NmFjaAG5jKDvg6B+CsZGhy4dxg==", 583089866),
      S.d("SSy5tmBddPRuV13nsnqdRw==", -1197584706),
      S.d("dUagPsa8ZRQbzx1NYVgucIAzi7G0UBUA", 43815736),
      S.d("vgmXXSYOnp9hxCxVpOxXpA==", 682870778)
   };
   private static final int[] STAGE_TIMES = new int[]{360, 720, 1080, 1440, 1800, 2400, 3000};
   private static final Pattern COUNTDOWN = Pattern.compile(
      S.d("bnUhBKwQJi8AyQQ+mf8YlB196gfsbktxfxcS+8h/JqvKnqguhEUXGfrE7Mb2h5SzP1WOBN3cW64/qMTQt0c=", 1916652718)
   );
   private static final Logger LOGGER = LogManager.getLogger(S.d("Jv3qfHVi9NTZCw==", 900544254));
   private boolean reportedNoCountdown;
   private static final int REFRESH_TICKS = 5;
   private static Recovered_46 instance;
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

   public Recovered_46(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("cFyOanxMXdZZ7bNCz4gMIUOg", 289065356),
         S.d("XgPHGOcA7/EoPuA4cLw=", -143086757),
         false,
         S.d(
            "jw+jV/WYo+/NGnyEEaM5nBKVbgO5pXUSOhnnLliP5gnrTyBchqlsPdfbzm5sMKte7F8l6bHriBHMomjBscIQPac3IIGguO03Fe0+GIFIx+PAaIS97jDP3Kj6fRRkrTPcjvNDsDSsGEs=",
            2128622381
         )
      );
      this.display = var1.get(
         S.d("a0E3bQm7YVTnIPblhdCVDonL", 1332266277),
         S.d("f/1STlZFGXqoJ7fIqbo=", -674804781),
         S.d("/Y6mbO7V", 1523685306),
         S.d(
            "9b2nv4f59pXTNJ3esO0A+2JiRs6QqPy5gjqbpklPPTpt4ZhugRnwHb6hSgQhn7HKODSYMhPU7c2zH5i3YUhRXj9viSqpawpPFQriN1P4Jdn0wyuv749Vo6yr3Z1FtJc8L51Il/EE18KN/bfTNS98pBDbR6bm580CZhoi50iEQANZ62MkIFCyocYMob5AyAjQUaPjal3uLEr7wSml1SV13cBrXGO06w4zb9nyOsKVzzS5Fe4glbIBPtRYEppls7J6r351hqNdEuvM5ajgu7Gv+pCul8sEgLOGQEzFbGIAXNwHHS2I",
            1092114179
         ),
         new String[]{S.d("itewz7it", -1654860145), S.d("vlfEv6260dTqFhfhGgHUoQ==", -758504740), S.d("9z4qu9Zofl3Kp+8dwheUd0WzxBU=", 1573975322)}
      );
      this.showGameTime = var1.get(
         S.d("2GX5ssJUjCGA6K1oWcJGlZOa", -1731337569),
         S.d("MRkgSOj/N8nAv61po3RpxPPPx9FKyw1tYEnyJg==", -1109750708),
         false,
         S.d("7VWnv4kuk5QQ1jL46K1EpPd80MiiVhevn5gMSvGmNGlHyfb/brx1m77U2SpX5SVeuUU=", 334568594)
      );
      this.showByItems = var1.get(
         S.d("due99RvlL/LyslShnWv/3lAn", -875957513),
         S.d("WCkK5Jp/ODYgbijHsn0tIy0k2RRRIusVYoY=", 244253021),
         false,
         S.d(
            "L0tbtVnxumc4eOv79do47u7mmbTLQE3OGaeBvvZ6sG7YB1m0ZAHiOPZtorjBgLupWocW8EO15ztmF7KFuXJuMTucZE0KsY2oIHdfRXRPLvXRNGIr9HgT1imNrUkjxVwcbw3n991useejUM/w2511Bk3sQ/cKeNYeDunRMvie50bsLS7kaHGKbC3u98g89TUuqoVOlD9QZCtz1foIJMiM7T7dN7W/Uyv0G0/tcbakgCR+ADHsWKhPwP4W0QWTBYpsZVdTO8hGeZkkIMbuKQm4aDSNvE4H1vSaeeqoj3VQ7Q3W+vYDr1a/w+vGvO25gEBvgSBmejERFa+j2uHtelVC4bAMjZE3NPEYWNRhEtMYYO4Ee1G2aJ8=",
            -1118394338
         )
      );
      this.hudX = var1.get(
         S.d("HiteKBk/kTf2BlTzb+aJyt4I", 802362200),
         S.d("npBF15RJk0gI5n2l3RvRESbpd0TOJqa5pomJ7A==", -1797711490),
         0.01,
         S.d("dMehHmgIP6htZeSduFMnd41XEOAqYEHzd63b72icTv2qA8uf2ZxX3XqNmO6iPL+2mDRZ4QNOY+at7zhSuDSC3WpMP7qOniWcREb08w==", 823438953),
         0.0,
         1.0
      );
      this.hudY = var1.get(
         S.d("UHxcYEJWfHUa8qWlIQBIxYXy", -393589300),
         S.d("olCxrFHSPFvFBJfGYIA1oLpuw3bUOsT3lh5Bww==", -1299425967),
         0.45,
         S.d("SCvwaUmDgPe/gu1Clqo2xlmYmaxOqUW1HAtuHZPhulTKCDLFRGfOzfAFUCF7kxKBK3THL8L/gFtI7jnmvc6CVmQwynCIXYLF", 603150724),
         0.0,
         1.0
      );
      this.hudX.global = true;
      this.hudY.global = true;
   }

   private boolean active() {
      return this.enabled.getBoolean() && Recovered_1k.on();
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

   public static int countdownFor(zw var0) {
      Recovered_46 var1 = instance;
      if (var1 == null || !var1.showByItems.getBoolean() || !var1.showing()) {
         return -1;
      } else if (var0 == zy.i) {
         return var1.diamondNext;
      } else {
         return var0 == zy.bO ? var1.emeraldNext : -1;
      }
   }

   private boolean onTab() {
      return S.d("wHu1Yi7IE0JW0vHN/fijjw==", 250722216).equals(this.display.getString());
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      ave var2 = ave.A();
      if (var1.phase == TickEvent.Phase.END) {
         boolean var3 = this.active() && var2.f != null && b.ownBedAlive() != null;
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
      List var1 = b.sidebar();
      int var2 = 0;
      int var3 = -1;

      for (int var4 = 1; var4 < var1.size(); var4++) {
         String var5 = b.strip((String)var1.get(var4));
         if (b.isTeamRow(var5)) {
            var2++;
         } else {
            Matcher var6 = COUNTDOWN.matcher(var5.replaceAll(S.d("J/1tXa5JgrCGfW4P8hNZQA0QBREk0A7N", 985667126), "").trim());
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
               var9.append(S.d("QN+5n7gz", 1143192538)).append(b.strip(var13));
            }

            LOGGER.info(
               S.d(
                  "AMqoJ8ezzP1uG6qKxOj1al5Ruo9kuKXkV3h/T7AOsH4o9zLH6lRW4OkPApeXGk98zEEzQD+ktRfuSYRsCtYAKWjZkBYmlnADnbENV+Egb7rM9FE02rd2PwSuyKYhnQ==",
                  -691951687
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
         var4.add(new String[]{String.valueOf('\ue002'), S.d("Aq36IQjg", -1200321832) + clock(var3)});
      }

      var4.add(
         new String[]{
            String.valueOf('\ue001'),
            S.d("RmuuqK3j", -562643030)
               + (var2 ? this.diamondNext : 22)
               + S.d("uq3e/hFc6jdt0Q==", -39110821)
               + (var2 ? this.diamondCount : 3)
               + S.d("XmU=", 1254004509)
         }
      );
      var4.add(
         new String[]{
            String.valueOf('\ue000'),
            S.d("nkwNP8qG", -1460260619)
               + (var2 ? this.emeraldNext : 38)
               + S.d("qwjp9g5w4dobXQ==", 1913524085)
               + (var2 ? this.emeraldCount : 2)
               + S.d("75s=", 1173803839)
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
               var2.append(S.d("we6lUQ==", -261183823));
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
      return var0 / 60 + S.d("xew=", -980214818) + (var0 % 60 < 10 ? S.d("17A=", 1348974779) : "") + var0 % 60;
   }

   @SubscribeEvent
   public void onRender(RenderGameOverlayEvent.Post var1) {
      ave var2 = ave.A();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL
         && S.d("BzZ1Z4ea", -252611008).equals(this.display.getString())
         && this.showing()
         && !var2.t.aC
         && !(var2.m instanceof HudEditor)) {
         List var3 = this.hudLines(false);
         HudElement.draw(var2.k, var3, HudElement.box(var2.k, var1.resolution, this, var3));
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

   public static eu tabFooter(eu var0) {
      Recovered_46 var1 = instance;
      if (var1 != null) {
         var1.tabDrawnAt = null;
         var1.tabMatrixTaken = false;
      }

      if (var1 != null && var1.onTab() && var1.showing()) {
         StringBuilder var2 = new StringBuilder(S.d("aWndhw==", -1109182862));
         var1.tabIcons.clear();
         var1.tabIconPrefixes.clear();

         for (String[] var4 : var1.rows(false)) {
            if (var2.length() > 2) {
               var2.append(S.d("/mUTkyvf", 1878043192));
            }

            var1.tabIconPrefixes.add(var2.toString());
            var1.tabIcons.add(var4[0].toCharArray());
            var2.append(S.d("I3fjBA==", 1370446987)).append(var4[1]);
         }

         var1.tabLine = var2.toString();
         fa var5 = new fa(var1.tabLine);
         if (var0 == null) {
            return var5;
         }

         fa var6 = new fa("");
         var6.a(var0.f());
         var6.a(new fa(S.d("4Nw=", 1866916583) + var1.tabLine));
         return var6;
      } else {
         return null;
      }
   }

   public static void onTabText(String var0, float var1, float var2) {
      Recovered_46 var3 = instance;
      if (var3 != null && var3.tabLine != null && var0 != null && var0.contains(var3.tabLine)) {
         var3.tabDrawnAt = new float[]{var1 + ave.A().k.a(var0.substring(0, var0.indexOf(var3.tabLine))), var2};
         ((Buffer)TAB_MATRIX).clear();
         GL11.glGetFloat(2982, TAB_MATRIX);
         var3.tabMatrixTaken = true;
      }
   }

   public static void drawTabIcons() {
      Recovered_46 var0 = instance;
      if (var0 != null && var0.tabDrawnAt != null) {
         avn var1 = ave.A().k;
         bfl.E();

         try {
            if (var0.tabMatrixTaken) {
               ((Buffer)TAB_MATRIX).rewind();
               GL11.glLoadMatrix(TAB_MATRIX);
            }

            for (int var2 = 0; var2 < var0.tabIcons.size(); var2++) {
               float var3 = var0.tabDrawnAt[0] + var1.a(var0.tabIconPrefixes.get(var2));
               Icons.drawItem(Icons.stack(var0.tabIcons.get(var2)[0]), var3, var0.tabDrawnAt[1]);
            }
         } finally {
            bfl.F();
         }

         var0.tabDrawnAt = null;
         var0.tabMatrixTaken = false;
      }
   }

   public static boolean wantsSidebar() {
      Recovered_46 var0 = instance;
      return var0 != null && S.d("0DDxPHwBU4O2+33PlmUlvaWAHfc=", 675501954).equals(var0.display.getString()) && var0.showing();
   }

   public static void sidebarBegin() {
      if (instance != null) {
         instance.sidebarBox = null;
      }
   }

   public static void onSidebarRect(int var0, int var1, int var2, int var3) {
      Recovered_46 var4 = instance;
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
      Recovered_46 var0 = instance;
      if (var0 != null && var0.sidebarBox != null && S.d("WaAu3R6y33Tq4dNMqiJd3m+PkO0=", -1199798894).equals(var0.display.getString()) && var0.showing()) {
         int[] var1 = var0.sidebarBox;
         var0.sidebarBox = null;
         avn var2 = ave.A().k;
         List var3 = var0.sidebarLines();
         int var4 = 0;

         for (String var6 : var3) {
            var4 = Math.max(var4, Icons.width(var2, var6));
         }

         int var9 = Math.min(var1[0], var1[2] - var4 - 4);
         if (var9 < var1[0]) {
            avp.a(var9, var1[1], var1[0], var1[1] + var2.a, 1610612736);
            avp.a(var9, var1[1] + var2.a, var1[0], var1[3], 1342177280);
         }

         int var10 = var1[3];

         for (String var8 : var3) {
            avp.a(var9, var10, var1[2], var10 + var2.a, 1342177280);
            var10 += var2.a;
         }

         var10 = var1[3];

         for (String var13 : var3) {
            Icons.draw(var2, var13, var9 + 2, var10, -1);
            var10 += var2.a;
         }
      }
   }
}
