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

public final class Recovered_45 implements HudElement {
   public static final String CAT = S.d("ARZ5JP149tWnEkI57ZOL0AH/", -797183040);
   public static final String HUD = S.d("Fl6OWKym", 1486919128);
   public static final String TAB = S.d("iRdxeeMfoggZVbUoFIEKHA==", -1022396361);
   public static final String SCOREBOARD = S.d("X/tA6t/naNdIVvt2bXFH8mWz6RI=", 1123663878);
   private static final int EMERALD_FIRST = 31;
   private static final int DIAMOND_FIRST = 1;
   private static final int[] DIAMOND_UPGRADES = new int[]{360, 1080};
   private static final int[] EMERALD_UPGRADES = new int[]{720, 1440};
   private static final String[] STAGES = new String[]{
      S.d("+i1VvkVZ3TLrkJBa4kgoIt/Y+hY=", -41531614),
      S.d("9nU7E1h76f9yrqmUnWRnMZll6/g=", 1421811223),
      S.d("/qxvI1yCxOEdXHZV3xzHm20P+qu7XA==", 260418870),
      S.d("5Yd/tpS7csX77UHGAdWi9KLzH00iMQ==", -811068948),
      S.d("ShenfjzaJfsWKy/t6tE1HQ==", -2128170215),
      S.d("vAFqsbjEPKL28nv63Fi90WAmew0agy5N", 927183912),
      S.d("SDrLgewZgkd8wbNOjw9tDQ==", -1977359849)
   };
   private static final int[] STAGE_TIMES = new int[]{360, 720, 1080, 1440, 1800, 2400, 3000};
   private static final Pattern COUNTDOWN = Pattern.compile(
      S.d("phvc8Hdyu/6QOweConRZYc77x/ODFK1fWTvH6aeph54rhP2SrVfRuEYj/izE+UJS/LbtusOSlYCyKrbFfLk=", -1952426136)
   );
   private static final Logger LOGGER = LogManager.getLogger(S.d("g+Mnr+5nFQpg8A==", 1893348478));
   private boolean reportedNoCountdown;
   private static final int REFRESH_TICKS = 5;
   private static Recovered_45 instance;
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

   public Recovered_45(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("nqK5wkD2zVFiiutM72zb5uGH", -1791404538),
         S.d("cbRSZbLmTHUoKeT8eCg=", -1306618130),
         false,
         S.d(
            "Lnh8RaA1bskJbn8cluGH/Kzi1dvQZUFYJU5OrKUrj3+5czuHpBWnaHn6pKeJ0Cd/FyMw4bDA2fPYwr2fUgs7nOZVZpwH2CUgSzJcJ0Nhfv+P1hVk0zvlR17I5JHLZ4Jk0w0cJJBwt3A=",
            -1368842327
         )
      );
      this.display = var1.get(
         S.d("9AksW0oNQOJKdmSNCYaQpgvR", 1178709488),
         S.d("0+u/rCVsC+79fS2MPg4=", -1693939135),
         S.d("yIpI0qbP", -1048824984),
         S.d(
            "DmIC8m0MLGUEwnAA1W68p7ksC7x8uCUW9q4nLKQufMReoyQGi5kV0l5rzQOfa15a27KrBv9Eh2kCmZsBgB+I2LCYlAhWO4dtfTSf56q47GkXbLqOE29v+lcqPYJIj9G+fs1nnxbSfVMujbDvjHUM1zFIw984quqRmpoFPz5nWLLtPZCkPFBVWA4MAhQ61hcMGiyQ+TNUQh9oyoo2gJC/6UbnnqvIhufhrNYYQyCC2b0eTv4pNyZclfarlaSCHpEqQStQrAgfVep1U5045FSd7Fcd1Mv6hD09FzTF1TelV/AT4iGo",
            -650191531
         ),
         new String[]{S.d("pcKBpLtY", -515881450), S.d("d0VY1ZNHGYn1wnPIe8gseg==", -1324176416), S.d("dYrehpCWVXJhPLfeA2q3Y2TFUgs=", 1415326282)}
      );
      this.showGameTime = var1.get(
         S.d("J9Ncr7CXza1oaUzmgiQlLK2u", -1710982863),
         S.d("lQTRH8XNMWDUfqUtfZW040dfMwPBDUFpsYA01g==", -1229671499),
         false,
         S.d("aZxqqJ6CXqE21dHf2rol3LaDz8d2JFZcgTiE2mB1TMw4EAoX7Ca8nArdCdXUigPD7b8=", 1795762615)
      );
      this.showByItems = var1.get(
         S.d("MJmjMGEUs1ymJWIHlQ76qdxe", -775366800),
         S.d("gw0kacKZ+7h6JfQBYC0g+F9F8XTlY9FJrUk=", -1792659364),
         false,
         S.d(
            "OjffIp7Bbu2re6g7GgamtLlwa6/DzKC0zHCOrP18tJnaFFR5du8QcyJ/tsbsJYEEuEFEevQ2qUkL94/eUVjRuCiDOeDgxnXjevC/PBrfg5tho+SDmpRk/XQTIE7dWaKgD/67dJal6iB/Y5O5NS8nNCKtwvaLfhiAmvaJkWSXv46ijktRIhF+hukJcvuRhNT9+vUP7RqllVyWkXgvlzHUAvxaWA4NZ4qwuP/9QsPFApLVZ5zOlNUzca/wKI5IlCWFotC73gbInKwuBI59WPEg5zVz0FEwBO62KxtUHa4g/tUXMguC3P3E9kN+YPOU9PxXiPU9pOrzp4R1kqhdynkVKRMd3h7xeM3Ro2YiGU5EHey/llUNPgw=",
            1193856450
         )
      );
      this.hudX = var1.get(
         S.d("ZU4i2Mh51mEBh70R/BV3Zgq2", -1239302825),
         S.d("uayTTUEcw3hn4fVMvnbH19nGIYlamBLOSWmDvg==", -28276127),
         0.01,
         S.d("8doai9dcJJ5koU26U7PecVygyCLj1y7tURrRC8qjLNuOmcAkLLIi6kMCXokOOW80sP29BEvjrY35XyghGUMfpME4sS9ETc179/PHZg==", -1261026905),
         0.0,
         1.0
      );
      this.hudY = var1.get(
         S.d("9XhLKtgqEdgnHCjyS9KkZByg", -1920867506),
         S.d("AHYt4pL0NZNFbu5jPYh2VEvqmmDw6vPFFcFgMg==", -1557007729),
         0.45,
         S.d("8ukn6bUU5lCHmU1rO7pbyoZyLNGZmEsUA2Y5lABggHVkSJnO1mDLXahtWgFjbGiiAA+f74obEyXGor2zPkgE4H8l9nwylb5k", 724488572),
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

   public static int countdownFor(Item var0) {
      Recovered_45 var1 = instance;
      if (var1 == null || !var1.showByItems.getBoolean() || !var1.showing()) {
         return -1;
      } else if (var0 == Items.field_151045_i) {
         return var1.diamondNext;
      } else {
         return var0 == Items.field_151166_bC ? var1.emeraldNext : -1;
      }
   }

   private boolean onTab() {
      return S.d("KQDkUBpfzQwegcnJWrF99Q==", -1021138237).equals(this.display.getString());
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.phase == TickEvent.Phase.END) {
         boolean var3 = this.active() && var2.field_71441_e != null && Recovered_8.ownBedAlive() != null;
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
            Matcher var6 = COUNTDOWN.matcher(var5.replaceAll(S.d("Ag18GpbHLTYF2DFOeTnSxiKsK9fGof6O", -1218405418), "").trim());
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
               var9.append(S.d("nhDL7b9z", -1333976267)).append(Recovered_8.strip(var13));
            }

            LOGGER.info(
               S.d(
                  "HZzjbg4JeLOPFgCwrxEGRKtaS1hquTGCBDX1cxq+Fuv8lqBgdFHUPqUvQaQ99OFqPoofk3EEmnNHWGgtr18mK+6LUF+Mok/6fjc8qTtbFkKTEXJcFp/gR/l7dNUvGg==",
                  -1008548752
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
         var4.add(new String[]{String.valueOf('\ue002'), S.d("KF9P/sjN", -188279908) + clock(var3)});
      }

      var4.add(
         new String[]{
            String.valueOf('\ue001'),
            S.d("9OAFy+MV", -1842476839)
               + (var2 ? this.diamondNext : 22)
               + S.d("ujmLoeRbzo5XdQ==", -2105545946)
               + (var2 ? this.diamondCount : 3)
               + S.d("7eE=", 851116529)
         }
      );
      var4.add(
         new String[]{
            String.valueOf('\ue000'),
            S.d("3UsG+sVA", -123237377)
               + (var2 ? this.emeraldNext : 38)
               + S.d("fL65ViANEdjU6Q==", 1945091243)
               + (var2 ? this.emeraldCount : 2)
               + S.d("kQU=", 1982879882)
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
               var2.append(S.d("5ZfnzQ==", 1211585704));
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
      return var0 / 60 + S.d("M9k=", 1602682754) + (var0 % 60 < 10 ? S.d("q2g=", -565839223) : "") + var0 % 60;
   }

   @SubscribeEvent
   public void onRender(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL
         && S.d("q4/b7lFD", 282745948).equals(this.display.getString())
         && this.showing()
         && !var2.field_71474_y.field_74330_P
         && !(var2.field_71462_r instanceof HudEditor)) {
         List var3 = this.hudLines(false);
         HudElement.draw(var2.field_71466_p, var3, HudElement.box(var2.field_71466_p, var1.resolution, this, var3));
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
      Recovered_45 var1 = instance;
      if (var1 != null) {
         var1.tabDrawnAt = null;
         var1.tabMatrixTaken = false;
      }

      if (var1 != null && var1.onTab() && var1.showing()) {
         StringBuilder var2 = new StringBuilder(S.d("8/Zd+w==", 447427434));
         var1.tabIcons.clear();
         var1.tabIconPrefixes.clear();

         for (String[] var4 : var1.rows(false)) {
            if (var2.length() > 2) {
               var2.append(S.d("4pQnefni", 458654628));
            }

            var1.tabIconPrefixes.add(var2.toString());
            var1.tabIcons.add(var4[0].toCharArray());
            var2.append(S.d("6SM6ag==", 882136044)).append(var4[1]);
         }

         var1.tabLine = var2.toString();
         ChatComponentText var5 = new ChatComponentText(var1.tabLine);
         if (var0 == null) {
            return var5;
         }

         ChatComponentText var6 = new ChatComponentText("");
         var6.func_150257_a(var0.func_150259_f());
         var6.func_150257_a(new ChatComponentText(S.d("btg=", -298565847) + var1.tabLine));
         return var6;
      } else {
         return null;
      }
   }

   public static void onTabText(String var0, float var1, float var2) {
      Recovered_45 var3 = instance;
      if (var3 != null && var3.tabLine != null && var0 != null && var0.contains(var3.tabLine)) {
         var3.tabDrawnAt = new float[]{var1 + Minecraft.func_71410_x().field_71466_p.func_78256_a(var0.substring(0, var0.indexOf(var3.tabLine))), var2};
         ((Buffer)TAB_MATRIX).clear();
         GL11.glGetFloat(2982, TAB_MATRIX);
         var3.tabMatrixTaken = true;
      }
   }

   public static void drawTabIcons() {
      Recovered_45 var0 = instance;
      if (var0 != null && var0.tabDrawnAt != null) {
         FontRenderer var1 = Minecraft.func_71410_x().field_71466_p;
         GlStateManager.func_179094_E();

         try {
            if (var0.tabMatrixTaken) {
               ((Buffer)TAB_MATRIX).rewind();
               GL11.glLoadMatrix(TAB_MATRIX);
            }

            for (int var2 = 0; var2 < var0.tabIcons.size(); var2++) {
               float var3 = var0.tabDrawnAt[0] + var1.func_78256_a(var0.tabIconPrefixes.get(var2));
               Icons.drawItem(Icons.stack(var0.tabIcons.get(var2)[0]), var3, var0.tabDrawnAt[1]);
            }
         } finally {
            GlStateManager.func_179121_F();
         }

         var0.tabDrawnAt = null;
         var0.tabMatrixTaken = false;
      }
   }

   public static boolean wantsSidebar() {
      Recovered_45 var0 = instance;
      return var0 != null && S.d("Ne419rkxuNFXob6fmAKxoecmRhk=", 1653313708).equals(var0.display.getString()) && var0.showing();
   }

   public static void sidebarBegin() {
      if (instance != null) {
         instance.sidebarBox = null;
      }
   }

   public static void onSidebarRect(int var0, int var1, int var2, int var3) {
      Recovered_45 var4 = instance;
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
      Recovered_45 var0 = instance;
      if (var0 != null && var0.sidebarBox != null && S.d("C7LOJMUQ4/IEpaGAhImc/UViTcY=", -1951865806).equals(var0.display.getString()) && var0.showing()) {
         int[] var1 = var0.sidebarBox;
         var0.sidebarBox = null;
         FontRenderer var2 = Minecraft.func_71410_x().field_71466_p;
         List var3 = var0.sidebarLines();
         int var4 = 0;

         for (String var6 : var3) {
            var4 = Math.max(var4, Icons.width(var2, var6));
         }

         int var9 = Math.min(var1[0], var1[2] - var4 - 4);
         if (var9 < var1[0]) {
            Gui.func_73734_a(var9, var1[1], var1[0], var1[1] + var2.field_78288_b, 1610612736);
            Gui.func_73734_a(var9, var1[1] + var2.field_78288_b, var1[0], var1[3], 1342177280);
         }

         int var10 = var1[3];

         for (String var8 : var3) {
            Gui.func_73734_a(var9, var10, var1[2], var10 + var2.field_78288_b, 1342177280);
            var10 += var2.field_78288_b;
         }

         var10 = var1[3];

         for (String var13 : var3) {
            Icons.draw(var2, var13, var9 + 2, var10, -1);
            var10 += var2.field_78288_b;
         }
      }
   }
}
