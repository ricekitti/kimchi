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
import net.minecraft.unmapped.C_23014920;
import net.minecraft.unmapped.C_29058632;
import net.minecraft.unmapped.C_37925375;
import net.minecraft.unmapped.C_69136080;
import net.minecraft.unmapped.C_95231345;
import net.minecraft.unmapped.C_97448347;
import net.minecraft.unmapped.C_98888256;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public final class Recovered_46 implements HudElement {
   public static final String CAT = S.d("MsFHroWKdDwV21Z1+ZuM2BKy", -769112006);
   public static final String HUD = S.d("lxoaeTjj", -959346809);
   public static final String TAB = S.d("FsROOZJ6maPoNfezmBVKEQ==", -372511415);
   public static final String SCOREBOARD = S.d("W6ilCb1AJhbt5Yrer8+bQfN+QEw=", 740800141);
   private static final int EMERALD_FIRST = 31;
   private static final int DIAMOND_FIRST = 1;
   private static final int[] DIAMOND_UPGRADES = new int[]{360, 1080};
   private static final int[] EMERALD_UPGRADES = new int[]{720, 1440};
   private static final String[] STAGES = new String[]{
      S.d("IMMBlVkrZlvM9WLsCeHKRfbhdgc=", 372540807),
      S.d("TvD99dZJDhT6G9qGZBdIT4gb6J4=", -1865397086),
      S.d("d4ruV1pkuCUQs9XS0ZaxD6NDxbzlxQ==", 1087910006),
      S.d("Bp0l+Mn2OEYYTkOausVfOylQ5/7svg==", 1931338583),
      S.d("kPr8hXJEbqcArw8ZRV3llQ==", -309787714),
      S.d("v28VV+pnBlR70/lVLOvLKHXMf32twCHX", -700642861),
      S.d("0iBpGvTsAQLAJ/W5QdVLXA==", -1595458934)
   };
   private static final int[] STAGE_TIMES = new int[]{360, 720, 1080, 1440, 1800, 2400, 3000};
   private static final Pattern COUNTDOWN = Pattern.compile(
      S.d("yGQCSAn7Rc77Jmctqm/BhcNQhlA/0XVeVYIXsUEvODImpTghaqGMed99G2x8Oa0zhwVycbgPlzUb2wke6SE=", -161390568)
   );
   private static final Logger LOGGER = LogManager.getLogger(S.d("UraxEsHa6vW81fpd", 272648947));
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
         S.d("gydCGDldZH9YsEg5yQu7nqej", 1399556065),
         S.d("t5aPM1TjPwULgg8/s40=", 1179642742),
         false,
         S.d(
            "YZBxJwTPVPHO7Xc1zpvcRnzpnievuEYy92W6ONzUgGts6A1nOrD33Wp36evzURfg6ENMkdmns4QUz7QG/L6qnTvlbeR6DGu0VCJk2+UaKY46P68kzZxDcT0SIQe88ez+N3CRkSmFlOc=",
            1146943492
         )
      );
      this.display = var1.get(
         S.d("VJWiXqcgv53+hxIPRJNsb8pK", -1573145694),
         S.d("KtAzD3rlI7YMHtLTask=", -208858676),
         S.d("p6cLOy8w", -235138523),
         S.d(
            "yMBdKcsRxqkC0ewZPAEj09YO1D3nvp18gOY8d3/dksyHAAo1KzlZqe0c4FTzNQSUcFgFLWgkJecO6t5ZiEUz2vDl+AUeyPVj6COeXJoXSZqyjONVQQoG2o14bn954QlwsWZCX6EwfWIFSa6t8jeYA6rup1wx9JldQHIx57ahA3Q6BZxbDHqOq04ignuEzkC47xKZk03inCy3KBTQ4/3mx8fswx69MA9S8KDpcxXtuBhx7Ru8xw1iAl6HhylxqNdxl4ITce2Y480jGpEWyO6X0n9KdjQXEoxkexpbscmyBK6AqwDH",
            -876674020
         ),
         new String[]{S.d("UZFSv/SX", 14828364), S.d("2ucKyJzA4STuRI3OBhoHaw==", 930976854), S.d("TfmDH2ug/5ADhsBLsucNBGYv5fg=", -1893670841)}
      );
      this.showGameTime = var1.get(
         S.d("S8dTZBOh2p4bpXkkNpxiJt2k", 655409300),
         S.d("hBja2RwdEpSVagr47xl5cDErNjs2gTdPifnA8g==", 616829174),
         false,
         S.d("VBuKEjSnqPydCvWI+Fi/KYmuurPxbf6cA6v3Mcyt8ptXkZmKSUnkMgiJcGbHFQdIMfM=", 2103403798)
      );
      this.showByItems = var1.get(
         S.d("+Td/+IDi2rx5mHoIGLJLO8/I", 608955569),
         S.d("rgNRoKemfAj6cMTCl59a5bWNQ3DmMo8/rL8=", -2036426817),
         false,
         S.d(
            "Oz7ORPNIgaOA+z4RpuDEmF3mTyRPU2RIOlMwzFMfzF55ji627SrPIEPUzWgLzKfnU4wgVkDqkVCSDPQ11OHfJTocJUNk7EgWpUw7cR0cQ0EBSgdeXlpuTYdo+UstySSl7GsZ90JXticsEbmyMAUgvtWrCI1aBWTmoFPnHdh1OV6uzbgi/n71bAkwKZvLWkymIc4MN/M5hewzdhLLauKQmyI7G9s7q/vLCWLOjw6aYmKAOfU3mebpgKCnlMTODMWn5oyT77sWBIIMsVdX5ciz9gKxqBjr2wwlK8KFTfZVgcRzAcdmmIpNgnhDWcfVYkxbtlmNA2M21uzDQgVCfKNNOCiYNxddUS06FIT9Ucggri0AGedT3H8=",
            -33433303
         )
      );
      this.hudX = var1.get(
         S.d("aCYSHNNCbSAYHUxYe1c2pYgs", 1130159512),
         S.d("VO+6gnM1TN8/T7Swfm4ojtXsg4Zpoux7GlEaCw==", -1639092517),
         0.01,
         S.d("WF2YubKU6bZ3/n/LQtPJSrE6Gb7PqGvYQ0+PxWeKOX/43/AqSm0Q8xQ5MMqNpqyu8CeVTeo6F3XGu9BHV6nuhgA9RCWIOHXsIm2qGg==", 1285444011),
         0.0,
         1.0
      );
      this.hudY = var1.get(
         S.d("nSC6YGYbv8SWp2VSviSWSpuZ", 1903066282),
         S.d("+wc9MSFI6ugsHCSV9NZG8FixhKMOccaKgSs86w==", 1832458680),
         0.45,
         S.d("AIPjTxwQZkU0CfDtldSHb2w4GNTeR+uw/ijAw4n6X6gZB0fGeXmLM+9S0V+6YZtqpxYzAvdHQtzdAZxMFQa2Vt4BF8LWOYtO", -951533410),
         0.0,
         1.0
      );
      this.hudX.global = true;
      this.hudY.global = true;
   }

   private boolean active() {
      return this.enabled.getBoolean() && Recovered_1i.on();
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

   public static int countdownFor(C_98888256 var0) {
      Recovered_46 var1 = instance;
      if (var1 == null || !var1.showByItems.getBoolean() || !var1.showing()) {
         return -1;
      } else if (var0 == C_97448347.f_74174800) {
         return var1.diamondNext;
      } else {
         return var0 == C_97448347.f_23360342 ? var1.emeraldNext : -1;
      }
   }

   private boolean onTab() {
      return S.d("toPR0WSy0ebYZQng3j9kyA==", -1401131883).equals(this.display.getString());
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.phase == TickEvent.Phase.END) {
         boolean var3 = this.active() && var2.f_26407825 != null && Recovered_8.ownBedAlive() != null;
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
      List var1 = Recovered_8.sidebar();
      int var2 = 0;
      int var3 = -1;

      for (int var4 = 1; var4 < var1.size(); var4++) {
         String var5 = Recovered_8.strip((String)var1.get(var4));
         if (Recovered_8.isTeamRow(var5)) {
            var2++;
         } else {
            Matcher var6 = COUNTDOWN.matcher(var5.replaceAll(S.d("4tbAdIATyNcsSF9diZ/nTKi5lmDEUd9o", -857349670), "").trim());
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
               var9.append(S.d("VnfiYPeE", 1543358259)).append(Recovered_8.strip(var13));
            }

            LOGGER.info(
               S.d(
                  "SeK68W+Q+bdmNuWQ0I0aW9ottfLDlsOFiEpvX01laz0ft3mFw2+iNcZdXDcNkx0qoIKH8spJAwt64IKra1PD3m7f1ZXyPDtz8pKA+I5TM0JIk7JetInOdTK+gvPyxw==", 950319167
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
         var4.add(new String[]{String.valueOf('\ue002'), S.d("oJuxmKo3", 314706079) + clock(var3)});
      }

      var4.add(
         new String[]{
            String.valueOf('\ue001'),
            S.d("yZ99+qup", -135919521)
               + (var2 ? this.diamondNext : 22)
               + S.d("f2EI2ddeTxyTxw==", 2046679674)
               + (var2 ? this.diamondCount : 3)
               + S.d("wwA=", -233234773)
         }
      );
      var4.add(
         new String[]{
            String.valueOf('\ue000'),
            S.d("ZLa/ANld", -1933485377)
               + (var2 ? this.emeraldNext : 38)
               + S.d("kZiyU9FmHPQe5w==", 406008578)
               + (var2 ? this.emeraldCount : 2)
               + S.d("85A=", 680410314)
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
               var2.append(S.d("GRhKWg==", 1344718340));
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
      return var0 / 60 + S.d("cJw=", -677258502) + (var0 % 60 < 10 ? S.d("Eo4=", -1686484006) : "") + var0 % 60;
   }

   @SubscribeEvent
   public void onRender(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL
         && S.d("KLscjdBo", 1230161784).equals(this.display.getString())
         && this.showing()
         && !var2.f_58088711.f_63869242
         && !(var2.f_70816363 instanceof HudEditor)) {
         List var3 = this.hudLines(false);
         HudElement.draw(var2.f_21497584, var3, HudElement.box(var2.f_21497584, var1.resolution, this, var3));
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

   public static C_95231345 tabFooter(C_95231345 var0) {
      Recovered_46 var1 = instance;
      if (var1 != null) {
         var1.tabDrawnAt = null;
         var1.tabMatrixTaken = false;
      }

      if (var1 != null && var1.onTab() && var1.showing()) {
         StringBuilder var2 = new StringBuilder(S.d("rAAnzA==", 891028572));
         var1.tabIcons.clear();
         var1.tabIconPrefixes.clear();

         for (String[] var4 : var1.rows(false)) {
            if (var2.length() > 2) {
               var2.append(S.d("rzocqO9f", 38052306));
            }

            var1.tabIconPrefixes.add(var2.toString());
            var1.tabIcons.add(var4[0].toCharArray());
            var2.append(S.d("3uykPA==", 275965610)).append(var4[1]);
         }

         var1.tabLine = var2.toString();
         C_69136080 var5 = new C_69136080(var1.tabLine);
         if (var0 == null) {
            return var5;
         }

         C_69136080 var6 = new C_69136080("");
         var6.m_17670681(var0.m_92888947());
         var6.m_17670681(new C_69136080(S.d("t48=", 739188881) + var1.tabLine));
         return var6;
      } else {
         return null;
      }
   }

   public static void onTabText(String var0, float var1, float var2) {
      Recovered_46 var3 = instance;
      if (var3 != null && var3.tabLine != null && var0 != null && var0.contains(var3.tabLine)) {
         var3.tabDrawnAt = new float[]{var1 + Minecraft.m_20213497().f_21497584.m_09235706(var0.substring(0, var0.indexOf(var3.tabLine))), var2};
         ((Buffer)TAB_MATRIX).clear();
         GL11.glGetFloat(2982, TAB_MATRIX);
         var3.tabMatrixTaken = true;
      }
   }

   public static void drawTabIcons() {
      Recovered_46 var0 = instance;
      if (var0 != null && var0.tabDrawnAt != null) {
         C_23014920 var1 = Minecraft.m_20213497().f_21497584;
         C_37925375.m_55305366();

         try {
            if (var0.tabMatrixTaken) {
               ((Buffer)TAB_MATRIX).rewind();
               GL11.glLoadMatrix(TAB_MATRIX);
            }

            for (int var2 = 0; var2 < var0.tabIcons.size(); var2++) {
               float var3 = var0.tabDrawnAt[0] + var1.m_09235706(var0.tabIconPrefixes.get(var2));
               Icons.drawItem(Icons.stack(var0.tabIcons.get(var2)[0]), var3, var0.tabDrawnAt[1]);
            }
         } finally {
            C_37925375.m_23590488();
         }

         var0.tabDrawnAt = null;
         var0.tabMatrixTaken = false;
      }
   }

   public static boolean wantsSidebar() {
      Recovered_46 var0 = instance;
      return var0 != null && S.d("noTCa35QNStx4DJfbu7GXspK/E8=", -1583376705).equals(var0.display.getString()) && var0.showing();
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
      if (var0 != null && var0.sidebarBox != null && S.d("2ahurPB+jgyQ2ndwg7I8K3m8qWQ=", -401823491).equals(var0.display.getString()) && var0.showing()) {
         int[] var1 = var0.sidebarBox;
         var0.sidebarBox = null;
         C_23014920 var2 = Minecraft.m_20213497().f_21497584;
         List var3 = var0.sidebarLines();
         int var4 = 0;

         for (String var6 : var3) {
            var4 = Math.max(var4, Icons.width(var2, var6));
         }

         int var9 = Math.min(var1[0], var1[2] - var4 - 4);
         if (var9 < var1[0]) {
            C_29058632.m_57734177(var9, var1[1], var1[0], var1[1] + var2.f_30706543, 1610612736);
            C_29058632.m_57734177(var9, var1[1] + var2.f_30706543, var1[0], var1[3], 1342177280);
         }

         int var10 = var1[3];

         for (String var8 : var3) {
            C_29058632.m_57734177(var9, var10, var1[2], var10 + var2.f_30706543, 1342177280);
            var10 += var2.f_30706543;
         }

         var10 = var1[3];

         for (String var13 : var3) {
            Icons.draw(var2, var13, var9 + 2, var10, -1);
            var10 += var2.f_30706543;
         }
      }
   }
}
