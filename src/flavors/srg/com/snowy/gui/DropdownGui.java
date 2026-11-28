package com.snowy.gui;

import com.snowy.Snowy;
import com.snowy.auth.S;
import com.snowy.util.Gradient;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

final class DropdownGui extends GuiScreen {
   private static final int COL_W = 128;
   private static FontRenderer regularFont;

   private static FontRenderer regularFont() {
      if (regularFont == null) {
         try (java.io.InputStream stream = DropdownGui.class.getResourceAsStream("/assets/snowy/fonts/Poppins-Regular.ttf")) {
            if (stream != null) {
               regularFont = new com.snowy.util.font.SmoothFont(
                  com.snowy.util.font.SmoothFont.sized(java.awt.Font.createFont(java.awt.Font.TRUETYPE_FONT, stream))
               );
            }
         } catch (Exception ignored) {
         }
         if (regularFont == null) regularFont = com.snowy.util.font.Fonts.get(com.snowy.util.font.Fonts.POPPINS);
      }
      return regularFont;
   }

   private static final int COL_GAP = 6;
   private static final int MARGIN = 8;
   private static final int HEADER_H = 16;
   private static final int ROW_H = 14;
   private static final float ROW_SCALE = 0.7F;
   private static final int SETTING_W = Math.round(165.7143F);
   private static final int SECTION_H = 13;
   private static final float SECTION_SCALE = 0.84F;
   private static final float LIST_SCALE = 0.75F;
   private static final int OPT_H = 14;
   private static final float TIP_SCALE = 0.8F;
   private static final int TIP_W = 220;
   private static final long TIP_DELAY_MS = 350L;
   private static final int ROW_BG = -921694187;
   private static final int SETTING_BG = -603190255;
   private static final int SECTION_BG = -369098752;
   private float uiScale = 1.0F;
   private int uiW;
   private int uiH;
   private long lastFrame;
   private static final Map<String, Float> scroll = new HashMap<>();
   private static final Map<String, Integer> colX = new HashMap<>();
   private static final Map<String, Integer> colY = new HashMap<>();
   private static final Set<String> collapsed = new HashSet<>();
   private static final List<String> order = new ArrayList<>();
   private static boolean layoutLoaded;
   private static final Set<String> opened = new HashSet<>();
   private static final Map<Tab.Module, List<Setting>> extras = new WeakHashMap<>();
   private final Map<String, Float> scrollMax = new HashMap<>();
   private final List<DropdownGui.Col> cols = new ArrayList<>();
   private final List<DropdownGui.Row> rows = new ArrayList<>();
   private List<DropdownGui.Col> lastCols = new ArrayList<>();
   private Setting active;
   private int activeX;
   private String draggingCol;
   private int dragGrabX;
   private int dragGrabY;
   private Setting.Mode openMode;
   private float[] openBox;
   private float listScroll;
   private String listHover;
   private String search = "";
   private boolean searchFocused;
   private boolean configManageOpen;
   private Object tipFor;
   private long tipSince;

   private static GuiConfig config() {
      return Snowy.instance.getGuiConfig();
   }

   public void func_73866_w_() {
      Keyboard.enableRepeatEvents(true);
      ClickGui.allTabs();
      loadLayout();
   }

   public void func_146281_b() {
      Keyboard.enableRepeatEvents(false);
      this.releaseDrag();

      for (Tab var2 : ClickGui.allTabs()) {
         for (Setting var4 : var2.allSettings()) {
            var4.unfocus();
         }
      }

      saveLayout();
      ClickGui.persist();
   }

   public boolean func_73868_f() {
      return false;
   }

   public void func_73876_c() {
      if (!S.d("1DpmxhgWRkoTcVIAps7UIw==", 659218500).equals(config().style())) {
         this.field_146297_k.func_147108_a(ClickGui.create());
      }
   }

   private static void loadLayout() {
      if (!layoutLoaded) {
         layoutLoaded = true;
         String saved = config().dropdownLayoutProp().getString();
         if (!saved.startsWith("KIMCHI_LAYOUT_V2|")) return;

         for (String var3 : saved.substring("KIMCHI_LAYOUT_V2|".length()).split(S.d("N2Q=", -1294636227))) {
            String[] var4 = var3.split(S.d("Ht8=", -1591938398));
            if (var4.length == 4 && !var4[0].isEmpty() && !order.contains(var4[0])) {
               try {
                  int var5 = Integer.parseInt(var4[1]);
                  int var6 = Integer.parseInt(var4[2]);
                  if (var5 != Integer.MIN_VALUE && var6 != Integer.MIN_VALUE) {
                     colX.put(var4[0], var5);
                     colY.put(var4[0], var6);
                  }

                  if (S.d("7gs=", -803592478).equals(var4[3])) {
                     collapsed.add(var4[0]);
                  }

                  order.add(var4[0]);
               } catch (NumberFormatException var7) {
               }
            }
         }
      }
   }

   private static void saveLayout() {
      StringBuilder var0 = new StringBuilder();

      for (String var2 : order) {
         Integer var3 = colX.get(var2);
         Integer var4 = colY.get(var2);
         var0.append(var0.length() == 0 ? "" : S.d("g6E=", -1489806406))
            .append(var2)
            .append(',')
            .append(var3 == null ? Integer.MIN_VALUE : var3)
            .append(',')
            .append(var4 == null ? Integer.MIN_VALUE : var4)
            .append(',')
            .append(collapsed.contains(var2) ? 1 : 0);
      }

      String saved = "KIMCHI_LAYOUT_V2|" + var0;
      if (!saved.equals(config().dropdownLayoutProp().getString())) {
         config().dropdownLayoutProp().set(saved);
         ClickGui.markDirty();
      }
   }

   private static void toFront(String var0) {
      order.remove(var0);
      order.add(var0);
   }

   private static List<Tab> tabs() {
      String[] headings = {"Combat", "Exploits", "Movement", "Player", "Render", "Configuration"};
      ArrayList<Tab> columns = new ArrayList<>();
      for (String heading : headings) columns.add(new Tab(heading));
      for (Tab tab : ClickGui.allTabs()) {
         if ("Scripts".equalsIgnoreCase(tab.title)) continue;
         for (Tab.Module module : tab.modules) {
            String destination;
            if (module.config) destination = "Configuration";
            else if (isMovementModule(module.name)) destination = "Movement";
            else if ("Combat".equalsIgnoreCase(tab.title)) destination = "Combat";
            else if ("Player".equalsIgnoreCase(tab.title)) destination = "Player";
            else if ("Render".equalsIgnoreCase(tab.title) || "Cosmetics".equalsIgnoreCase(tab.title)) destination = "Render";
            else destination = "Exploits";
            for (Tab column : columns) {
               if (column.title.equals(destination)) {
                  column.modules.add(module);
                  break;
               }
            }
         }
      }
      return columns;
   }

   private static boolean isMovementModule(String name) {
      String n = name.toLowerCase(Locale.ROOT).replace(" ", "");
      return n.contains("speed") || n.contains("sprint") || n.contains("flight") || n.contains("fly")
         || n.contains("jump") || n.contains("step") || n.contains("scaffold") || n.contains("slowdown")
         || n.contains("jesus") || n.contains("safewalk") || n.contains("timer")
         || n.contains("movement");
   }

   private static List<Tab> drawOrder(List<Tab> var0) {
      int var1 = 0;

      for (Tab var3 : var0) {
         if (!order.contains(var3.title)) {
            order.add(var1++, var3.title);
         }
      }

      ArrayList var4 = new ArrayList(var0);
      Collections.sort(var4, new Comparator<Tab>() {
         public int compare(Tab var1, Tab var2) {
            return DropdownGui.order.indexOf(var1.title) - DropdownGui.order.indexOf(var2.title);
         }
      });
      return var4;
   }

   private void layout() {
      List var1 = tabs();
      float var2 = var1.size() * 134 - 6 + 16;
      this.uiScale = Math.max(0.4F, Math.min(1.6F, Math.min(this.field_146294_l * 0.52F / var2 * config().scalePercent() / 100.0F, this.field_146294_l * 0.88F / var2)));
      this.uiW = Math.round(this.field_146294_l / this.uiScale);
      this.uiH = Math.round(this.field_146295_m / this.uiScale);
   }

   private int searchX() {
      return (this.uiW - 260) / 2;
   }

   private int searchY() {
      return Math.max(8, Math.round(this.uiH * 0.05F));
   }

   private void drawSearch(FontRenderer font) {
      int x = this.searchX();
      int y = this.searchY();
      func_73734_a(x, y, x + 260, y + 18, Theme.guiWindow() & 0x00FFFFFF | 0x99000000);
      func_73734_a(x, y + 17, x + 260, y + 18, Theme.guiStops()[0] & 0x00FFFFFF | 0xAA000000);
      String label = this.search.isEmpty() ? (this.searchFocused ? "Search modules..." : "Press ENTER to search...") : this.search;
      font.func_175063_a(label + (this.searchFocused && System.currentTimeMillis() / 500L % 2L == 0L ? "_" : ""), x + 7, y + 5, this.search.isEmpty() ? Theme.TEXT_DIM : Theme.TEXT);
   }

   private boolean matches(Tab.Module module) {
      return this.search.isEmpty() || module.name.toLowerCase(Locale.ROOT).contains(this.search.toLowerCase(Locale.ROOT));
   }

   private int ui(int var1) {
      return (int)(var1 / this.uiScale);
   }

   private static float scroll(String var0) {
      Float var1 = scroll.get(var0);
      return var1 == null ? 0.0F : var1;
   }

   private int baseColumnX(int index) {
      int total = tabs().size() * 134 - 6;
      return Math.max(8, Math.min(Math.round(this.uiW * 0.16F), this.uiW - total - 8)) + index * 134;
   }

   private int baseColumnY() {
      return Math.max(this.searchY() + 26, Math.round(this.uiH * 0.22F));
   }

   private int columnX(String title, int index) {
      Integer offset = colX.get(title);
      int x = this.baseColumnX(index) + (offset == null ? 0 : offset);
      return Math.max(8, Math.min(Math.max(8, this.uiW - 128 - 8), x));
   }

   private int columnY(String title) {
      Integer offset = colY.get(title);
      int y = this.baseColumnY() + (offset == null ? 0 : offset);
      return Math.max(this.searchY() + 26, Math.min(Math.max(this.searchY() + 26, this.uiH - 20), y));
   }

   public void func_73863_a(int var1, int var2, float var3) {
      long var4 = System.nanoTime();
      Setting.frameDt = this.lastFrame == 0L ? 0.016F : Math.min(0.1F, (float)(var4 - this.lastFrame) / 1.0E9F);
      this.lastFrame = var4;
      this.field_146289_q = regularFont();
      Theme.apply(config());
      this.layout();
      func_73734_a(0, 0, this.field_146294_l, this.field_146295_m, Draw.fade(Theme.SCREEN_TINT, 1.0F));
      int var6 = this.ui(var1);
      int var7 = this.ui(var2);
      FontRenderer var8 = this.field_146289_q;
      DropdownGui.Col var9 = this.openMode == null && ColorPicker.active() == null ? colAt(this.lastCols, var6, var7) : null;
      GlStateManager.func_179094_E();
      GlStateManager.func_179152_a(this.uiScale, this.uiScale, 1.0F);
      this.drawSearch(var8);
      this.cols.clear();
      this.rows.clear();
      Setting.hoverHint = null;
      List<Tab> var10 = tabs();

      for (Tab var12 : drawOrder(var10)) {
         boolean var13 = var9 != null && var9.title.equals(var12.title);
         layer();
         if ("Configuration".equals(var12.title) && !this.configManageOpen) {
            this.drawConfigColumn(var8, this.columnX(var12.title, var10.indexOf(var12)), this.columnY(var12.title), var13 ? var6 : -10000, var13 ? var7 : -10000);
         } else {
            this.drawColumn(var8, var12, this.columnX(var12.title, var10.indexOf(var12)), this.columnY(var12.title), var13 ? var6 : -10000, var13 ? var7 : -10000);
         }
      }

      this.lastCols = new ArrayList<>(this.cols);
      this.listHover = null;
      if (this.openMode != null && this.openBox != null) {
         layer();
         this.drawModeList(var8, var6, var7);
      }

      if (ColorPicker.active() != null) {
         layer();
         ColorPicker.active().place(this.uiW, this.uiH);
         ColorPicker.active().draw(var8, var6, var7);
      }

      layer();
      this.drawTooltip(var8, var6, var7);
      GlStateManager.func_179121_F();
      super.func_73863_a(var1, var2, var3);
   }

   private static void layer() {
      GL11.glDisable(3089);
      GlStateManager.func_179086_m(256);
   }

   private static boolean visible(int var0, int var1, int var2, int var3) {
      return var0 + var1 > var2 && var0 < var3;
   }

   private List<String> configNames() {
      List<String> names = new ArrayList<>();
      names.add("Default");
      for (String name : Snowy.instance.getProfiles().list()) {
         if (!"Default".equalsIgnoreCase(name)) names.add(name);
      }
      return names;
   }

   private void drawConfigColumn(FontRenderer font, int x, int y, int mouseX, int mouseY) {
      DropdownGui.Col col = new DropdownGui.Col("Configuration", x, y);
      this.coverBelow(col);
      this.cols.add(col);
      func_73734_a(x, y, x + COL_W, y + HEADER_H, Theme.guiStops()[0] | 0xFF000000);
      String title = "\u00a7lConfiguration";
      font.func_175063_a(title, x + 5, y + 4, Theme.TEXT);
      font.func_175063_a("+", x + COL_W - 10, y + 4, Theme.TEXT_DIM);
      if (collapsed.contains(col.title)) return;
      int rowY = y + HEADER_H;
      for (String name : this.configNames()) {
         if (rowY + ROW_H > this.uiH - 8) break;
         func_73734_a(x, rowY, x + COL_W, rowY + ROW_H, ROW_BG);
         if (Setting.inside(mouseX, mouseY, x, rowY, COL_W, ROW_H)) {
            func_73734_a(x, rowY, x + COL_W, rowY + ROW_H, 419430399);
         }
         this.drawFit(font, name, x + 5, rowY + 3, COL_W - 10, Theme.TEXT);
         rowY += ROW_H;
      }
      col.bottom = rowY;
   }

   private void drawColumn(FontRenderer var1, Tab var2, int var3, int var4, int var5, int var6) {
      DropdownGui.Col var7 = new DropdownGui.Col(var2.title, var3, var4);
      this.coverBelow(var7);
      this.cols.add(var7);
      int var8 = this.uiH - 8;
      int var9 = var4 + 16;
      boolean var10 = collapsed.contains(var2.title);
      func_73734_a(var3, var4, var3 + 128, var4 + 16, Theme.guiStops()[0] | 0xFF000000);
      String title = "\u00a7l" + var2.title;
      var1.func_175063_a(title, var3 + (128 - var1.func_78256_a(title)) / 2, var4 + 4, Theme.TEXT);
      var1.func_175063_a(
         var10 ? S.d("C8w=", -131356315) : S.d("uJA=", 1117099481),
         var3 + 128 - 11,
         var4 + 4,
         Setting.inside(var5, var6, var3 + 128 - 14, var4, 14, 16) ? Theme.TEXT : Theme.TEXT_DIM
      );
      if (var10) {
         this.scrollMax.put(var2.title, 0.0F);
      } else {
         this.scissor(var3, var9, 128.0F, var8 - var9);
         float var11 = scroll(var2.title);
         int var12 = var9 + 2 - Math.round(var11);
         int[] var13 = Theme.guiStops();

         for (Tab.Module var15 : var2.modules) {
            if (this.matches(var15)) {
               var12 = this.drawModule(var1, var7, var15, var3, var12, var9, var8, var5, var6, var13);
            }
         }

         GL11.glDisable(3089);
         float var19 = var12 + var11 - (var9 + 2);
         float var20 = Math.max(0.0F, var19 - (var8 - var9 - 4));
         this.scrollMax.put(var2.title, var20);
         if (var11 > var20) {
            scroll.put(var2.title, var20);
         }

         var7.bottom = Math.max(var9, Math.min(var8, var12));
         if (var20 > 0.0F) {
            float var16 = var8 - var9 - 4;
            float var17 = Math.max(10.0F, var16 * var16 / (var16 + var20));
            float var18 = var9 + 2 + (var16 - var17) * Math.min(1.0F, scroll(var2.title) / var20);
            Draw.round(var3 + 128 - 3, var9 + 2, 2.0F, var16, 1.0F, 822083583);
            Draw.round(var3 + 128 - 3, var18, 2.0F, var17, 1.0F, var13[0] | 0xFF000000);
         }
      }
   }

   private void coverBelow(DropdownGui.Col var1) {
      int var2 = var1.top + 16;

      for (DropdownGui.Col var4 : this.lastCols) {
         if (var4.title.equals(var1.title)) {
            var2 = var4.bottom;
         }
      }

      for (DropdownGui.Col var10 : this.cols) {
         int var5 = Math.max(var1.x, var10.x);
         int var6 = Math.min(var1.x, var10.x) + 128;
         int var7 = Math.max(var1.top + 16, var10.top);
         int var8 = Math.min(var2, var10.bottom);
         if (var5 < var6 && var7 < var8) {
            func_73734_a(var5, var7, var6, var8, -15987697);
         }
      }
   }

   private int drawModule(FontRenderer var1, DropdownGui.Col var2, Tab.Module var3, int var4, int var5, int var6, int var7, int var8, int var9, int[] var10) {
      boolean var11 = var3.getter != null;
      boolean var12 = var11 && var3.getter.get();
      boolean var13 = opened.contains(openKey(var2, var3));
      if (visible(var5, 14, var6, var7)) {
         boolean var14 = Setting.inside(var8, var9, var4, var5, 128, 14);
         func_73734_a(var4, var5, var4 + 128, var5 + 14, ROW_BG);
         if (var14) {
            func_73734_a(var4, var5, var4 + 128, var5 + 14, 419430399);
         }

         boolean var18 = var11 && !var3.config && ClickGui.isFavorite(var3.name);
         this.drawFit(var1, var3.name, var4 + 5, var5 + 3, 108 - (var18 ? 9 : 0), var11 && !var12 ? Theme.TEXT_DIM : Theme.TEXT);
         if (var18) {
            Draw.icon(S.d("BRidir2Z8CwrN7kStX0m3msv", 533470362), var4 + 128 - 21, var5 + 3.5F, 7.0F, var10[0] | 0xFF000000);
         }

         if (hasContent(var3)) {
            boolean var16 = var14 && var8 >= var4 + 128 - 14;
            var1.func_175063_a(var13 ? S.d("9vw=", 1058782300) : S.d("TaE=", -1160105544), var4 + 128 - 10, var5 + 3, var16 ? Theme.TEXT : Theme.TEXT_DIM);
         }

         this.rows.add(new DropdownGui.Row(var2, var3, null, null, null, var4, var5, 14));
      }

      var5 += 14;
      if (var13) {
         var5 = this.drawSettings(var1, var2, var3, var4, var5, var6, var7, var8, var9) + 2;
      }

      return var5;
   }

   private int drawSettings(FontRenderer var1, DropdownGui.Col var2, Tab.Module var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      for (Setting var11 : extras(var3)) {
         var5 = this.drawSetting(var1, var2, var11, var4, var5, var6, var7, var8, var9);
      }

      boolean var18 = var3.stacked || titledSections(var3) > 1;
      boolean var19 = true;
      Iterator var12 = var3.sections.iterator();

      while (true) {
         Tab.Section var13;
         Setting.Toggle var15;
         while (true) {
            if (!var12.hasNext()) {
               return var5;
            }

            var13 = (Tab.Section)var12.next();
            boolean var14 = var3.stacked && var13.sub != null;
            var15 = null;
            if (var3.stacked && !var14) {
               var19 = var13.open;
               var15 = partSwitch(var13);
               var5 = this.drawPart(var1, var2, var13, var15, var4, var5, var6, var7, var8, var9);
               break;
            }

            if ((!var3.stacked || var19) && anyShown(var13, null)) {
               if (var18 && var13.title != null) {
                  if (visible(var5, 13, var6, var7)) {
                     drawHeading(var1, var14 ? var13.sub : var13.title, var4, var5, var14 ? 12 : 6, Theme.SECTION_TEXT);
                  }

                  var5 += 13;
               }
               break;
            }
         }

         if (!var3.stacked || var19) {
            for (Setting var17 : var13.settings) {
               if (var17 != var15 && var17.shown()) {
                  var5 = this.drawSetting(var1, var2, var17, var4, var5, var6, var7, var8, var9);
               }
            }
         }
      }
   }

   private int drawPart(
      FontRenderer var1, DropdownGui.Col var2, Tab.Section var3, Setting.Toggle var4, int var5, int var6, int var7, int var8, int var9, int var10
   ) {
      if (visible(var6, 13, var7, var8)) {
         boolean var11 = var4 == null || var4.on();
         boolean var12 = Setting.inside(var9, var10, var5, var6, 128, 13);
         drawHeading(var1, var3.title, var5, var6, 8, var11 ? Theme.TEXT : Theme.TEXT_DIM);
         if (var11 && var4 != null) {
            Theme.fill(var5 + 3, var6 + 2, var5 + 5, var6 + 13 - 2);
         }

         if (var12) {
            Draw.round(var5, var6, 128.0F, 13.0F, 0.0F, 419430399);
         }

         boolean var13 = var12 && var9 >= var5 + 128 - 14;
         var1.func_175063_a(var3.open ? S.d("HQk=", -1110176429) : S.d("wdc=", 1196257145), var5 + 128 - 10, var6 + 2, var13 ? Theme.TEXT : Theme.TEXT_DIM);
         this.rows.add(new DropdownGui.Row(var2, null, null, var3, var4, var5, var6, 13));
      }

      return var6 + 13;
   }

   private static void drawHeading(FontRenderer var0, String var1, int var2, int var3, int var4, int var5) {
      Draw.round(var2, var3, 128.0F, 13.0F, 0.0F, -369098752);
      GlStateManager.func_179094_E();
      GlStateManager.func_179109_b(var2 + var4, var3 + 3.14F + 0.5F, 0.0F);
      GlStateManager.func_179152_a(0.84F, 0.84F, 1.0F);
      var0.func_175063_a(Setting.fit(var0, var1, Math.round((128 - var4 - 14) / 0.84F)), 0.0F, 0.0F, var5);
      GlStateManager.func_179121_F();
   }

   private int drawSetting(FontRenderer var1, DropdownGui.Col var2, Setting var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      if (fontSetting(var3)) return var5;
      int var10 = Math.round(var3.modernHeight(SETTING_W) * 0.7F);
      if (visible(var5, var10, var6, var7)) {
         Draw.round(var4, var5, 128.0F, var10, 0.0F, -603190255);
         GlStateManager.func_179094_E();
         GlStateManager.func_179109_b(var4 + 6, var5, 0.0F);
         GlStateManager.func_179152_a(0.7F, 0.7F, 1.0F);
         var3.drawModern(var1, 0, 0, SETTING_W, Math.round((var8 - (var4 + 6)) / 0.7F), Math.round((var9 - var5) / 0.7F));
         GlStateManager.func_179121_F();
         this.rows.add(new DropdownGui.Row(var2, null, var3, null, null, var4, var5, var10));
      }

      return var5 + var10;
   }

   private static String openKey(DropdownGui.Col var0, Tab.Module var1) {
      return var0.title + S.d("Tow=", -1290689654) + var1.name;
   }

   private static List<Setting> extras(Tab.Module var0) {
      List var1 = extras.get(var0);
      if (var1 == null) {
         var1 = new ArrayList();
         if (var0.bind != null) {
            var1.add(new DropdownGui.BindRow(var0.bind));
         }

         if (var0.listed != null) {
            var1.add(Setting.Toggle.of(S.d("Tzin9U+GMIIjAO+X4jvQ3TsxtZNqFek4QYxy/xgPK0/yeg==", 1475048471), var0.listed, null));
         }

         extras.put(var0, var1);
      }

      return var1;
   }

   private static boolean hasContent(Tab.Module var0) {
      return var0.hasSettings() || !extras(var0).isEmpty();
   }

   private static int titledSections(Tab.Module var0) {
      int var1 = 0;

      for (Tab.Section var3 : var0.sections) {
         if (var3.title != null && anyShown(var3, null)) {
            var1++;
         }
      }

      return var1;
   }

   private static boolean fontSetting(Setting setting) {
      return setting.label != null && setting.label.toLowerCase(Locale.ROOT).contains("font");
   }

   private static boolean anyShown(Tab.Section var0, Setting var1) {
      for (Setting var3 : var0.settings) {
         if (var3 != var1 && var3.shown() && !fontSetting(var3)) return true;
      }
      return false;
   }

   private static Setting.Toggle partSwitch(Tab.Section var0) {
      return !var0.settings.isEmpty()
            && var0.settings.get(0) instanceof Setting.Toggle
            && S.d("FEY+uUG4PDH7HpeObbo=", 1584842496).equals(var0.settings.get(0).label)
         ? (Setting.Toggle)var0.settings.get(0)
         : null;
   }

   private void drawFit(FontRenderer var1, String var2, int var3, int var4, int var5, int var6) {
      int var7 = var1.func_78256_a(var2);
      if (var7 > var5 && var7 != 0) {
         float var8 = (float)var5 / var7;
         GlStateManager.func_179094_E();
         GlStateManager.func_179109_b(var3, var4 + 4.0F * (1.0F - var8), 0.0F);
         GlStateManager.func_179152_a(var8, var8, 1.0F);
         var1.func_175063_a(var2, 0.0F, 0.0F, var6);
         GlStateManager.func_179121_F();
      } else {
         var1.func_175063_a(var2, var3, var4, var6);
      }
   }

   private void drawTooltip(FontRenderer var1, int var2, int var3) {
      if (ColorPicker.active() == null && this.draggingCol == null && this.active == null) {
         String var4 = null;
         String var5 = null;
         String var6 = null;
         Object var7 = null;
         if (Setting.hoverHint != null) {
            var5 = Setting.hoverHint;
            var7 = var5;
         } else if (this.openMode != null) {
            if (this.listHover != null) {
               var7 = this.listHover;
               var5 = this.openMode.optionTip(this.listHover);
            }
         } else {
            DropdownGui.Row var8 = this.rowAt(var2, var3);
            if (var8 != null && var8.module != null) {
               Tab.Module var9 = var8.module;
               var7 = var9;
               var4 = var9.name;
               var5 = var9.description;
               var6 = var9.getter == null
                  ? S.d("RJ1gDWm+oXJXwOIWGE8JrfrFi44AL6bR/GM=", -1254084027)
                  : S.d(
                     "31SvBBzdCHR1khmOgpr8r4Qteqcdi+Q0lp5J1Ed394xXYn0vVEwibiT2UF4skblHkmKMGL4Xxm2XV/Wyg+IeTUrd8qNEs2Bz16GrAdRCrP7CfEX851QcnrOIuYp2QMs1",
                     1131479644
                  );
            } else if (var8 != null && var8.part != null) {
               var7 = var8.part;
               var4 = var8.part.title;
               var5 = var8.partSwitch != null ? var8.partSwitch.tooltip() : null;
               var6 = var8.partSwitch != null
                  ? S.d("zAh0Fe6uux0p/fSEh/7DbD3XiWcE9lIFQsSMI9LDJcNrNzWKs62ZCxZbjhVhaQawA6nJ3BVdP7vpstVpRGNg1HbKCx8W8jxei+utOj8/", -88319151)
                  : S.d("Z4wfYkHCtyHggMvXObE79KvaOJ3pV5b3Zqk=", -311421471);
            } else if (var8 != null && var8.setting != null) {
               var7 = var8.setting;
               var4 = var8.setting.label;
               var5 = var8.setting.tooltip();
               var6 = var8.setting.modified() ? S.d("AJg/vzILRQvb9QFt5z26T540trXQwEOlQ5sZazRxrHR/6mZl+tKFBCN4JVXIvQVjB63W81pW/VtMKw==", -719297015) : null;
            }
         }

         if (var7 != this.tipFor) {
            this.tipFor = var7;
            this.tipSince = System.currentTimeMillis();
         }

         if (var7 != null && (Setting.hoverHint != null || System.currentTimeMillis() - this.tipSince >= 350L)) {
            ArrayList<String> var16 = new ArrayList<>();
            ArrayList var17 = new ArrayList();
            if (var4 != null) {
               var16.add(var4);
               var17.add(Theme.TEXT);
            }

            if (var5 != null && !var5.isEmpty() && !var5.equals(var4)) {
               for (String var11 : wrap(var1, var5, 220)) {
                  var16.add(var11);
                  var17.add(var4 != null ? Theme.TEXT_DIM : Theme.TEXT);
               }
            }

            if (var6 != null) {
               var16.add(var6);
               var17.add(Theme.ACCENT_TEXT);
            }

            if (!var16.isEmpty() && (var16.size() != 1 || var4 == null || var6 != null)) {
               int var18 = 0;

               for (String var12 : var16) {
                  var18 = Math.max(var18, var1.func_78256_a(var12));
               }

               float var20 = (var18 + 8) * 0.8F;
               float var21 = (var16.size() * 10 + 4) * 0.8F;
               float var13 = var2 + 10;
               float var14 = var3 + 8;
               if (var13 + var20 > this.uiW - 2) {
                  var13 = var2 - 6 - var20;
               }

               if (var14 + var21 > this.uiH - 2) {
                  var14 = this.uiH - 2 - var21;
               }

               var13 = Math.max(2.0F, var13);
               var14 = Math.max(2.0F, var14);
               Draw.round(var13, var14, var20, var21, 3.0F, -266724838);
               Draw.roundOutline(var13, var14, var20, var21, 3.0F, 1.0F, 1442840575, Theme.guiStops());
               GlStateManager.func_179094_E();
               GlStateManager.func_179109_b(var13 + 3.2F, var14 + 2.4F, 0.0F);
               GlStateManager.func_179152_a(0.8F, 0.8F, 1.0F);

               for (int var15 = 0; var15 < var16.size(); var15++) {
                  var1.func_175063_a((String)var16.get(var15), 0.0F, var15 * 10, (Integer)var17.get(var15));
               }

               GlStateManager.func_179121_F();
            }
         }
      } else {
         this.tipFor = null;
      }
   }

   private static List<String> wrap(FontRenderer var0, String var1, int var2) {
      ArrayList var3 = new ArrayList();

      for (String var7 : var1.split(S.d("hUk=", -1698073369))) {
         String var8 = "";

         for (String var12 : var7.split(S.d("yg0=", 307446049))) {
            String var13 = var8.isEmpty() ? var12 : var8 + S.d("K9s=", 1126779119) + var12;
            if (!var8.isEmpty() && var0.func_78256_a(var13) > var2) {
               var3.add(var8);
               var8 = var12;
            } else {
               var8 = var13;
            }
         }

         if (!var8.isEmpty()) {
            var3.add(var8);
         }
      }

      return var3;
   }

   private float[] listBox(FontRenderer var1) {
      String[] var2 = this.openMode.options();
      float var3 = 10.5F;
      int var4 = 0;

      for (String var8 : var2) {
         var4 = Math.max(var4, var1.func_78256_a(this.openMode.shown(var8)));
      }

      float var10 = Math.max(this.openBox[2], var4 * 0.75F + 12.0F);
      float var11 = var2.length * var3 + 2.0F;
      float var12 = Math.min(var11, this.uiH - 4);
      float var13 = Math.max(2.0F, Math.min(this.openBox[0], this.uiW - 2 - var10));
      float var9 = this.openBox[1] + this.openBox[3];
      if (var9 + var12 > this.uiH - 2) {
         var9 = this.openBox[1] - var12;
         if (var9 < 2.0F) {
            var9 = Math.max(2.0F, this.uiH - 2 - var12);
         }
      }

      this.listScroll = Math.max(0.0F, Math.min(var11 - var12, this.listScroll));
      return new float[]{var13, var9, var10, var12, var3, var11};
   }

   private void drawModeList(FontRenderer var1, int var2, int var3) {
      float[] var4 = this.listBox(var1);
      String[] var5 = this.openMode.options();
      Draw.round(var4[0], var4[1], var4[2], var4[3], 3.0F, -233170406);
      Draw.roundOutline(var4[0], var4[1], var4[2], var4[3], 3.0F, 1.0F, 1442840575, Theme.guiStops());
      this.scissor(var4[0], var4[1] + 1.0F, var4[2], var4[3] - 2.0F);
      String var6 = this.openMode.value();
      boolean var7 = var2 >= var4[0] && var2 < var4[0] + var4[2] && var3 >= var4[1] && var3 < var4[1] + var4[3];

      for (int var8 = 0; var8 < var5.length; var8++) {
         float var9 = var4[1] + 1.0F + var8 * var4[4] - this.listScroll;
         if (!(var9 + var4[4] < var4[1]) && !(var9 > var4[1] + var4[3])) {
            boolean var10 = var7 && var3 >= var9 && var3 < var9 + var4[4];
            boolean var11 = var5[var8].equals(var6);
            if (var10 || var11) {
               Gradient.rect(var4[0] + 1.0F, var9, var4[0] + var4[2] - 1.0F, var9 + var4[4], Theme.guiStops(), var11 ? 102 : 58);
            }

            if (var10) {
               this.listHover = var5[var8];
            }

            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(var4[0] + 5.0F, var9 + (var4[4] - 6.0F) / 2.0F + 0.5F, 0.0F);
            GlStateManager.func_179152_a(0.75F, 0.75F, 1.0F);
            var1.func_175063_a(
               Setting.fit(var1, this.openMode.shown(var5[var8]), Math.round((var4[2] - 10.0F) / 0.75F)),
               0.0F,
               0.0F,
               !var11 && !var10 ? Theme.TEXT_DIM : Theme.TEXT
            );
            GlStateManager.func_179121_F();
         }
      }

      GL11.glDisable(3089);
      if (var4[5] > var4[3]) {
         float var12 = Math.max(8.0F, var4[3] * var4[3] / var4[5]);
         float var13 = var4[1] + (var4[3] - var12) * (this.listScroll / (var4[5] - var4[3]));
         Draw.round(var4[0] + var4[2] - 3.0F, var13, 2.0F, var12, 1.0F, Theme.guiStops()[0] | 0xFF000000);
      }
   }

   private void scissor(float var1, float var2, float var3, float var4) {
      float var5 = new ScaledResolution(this.field_146297_k).func_78325_e() * this.uiScale;
      GL11.glEnable(3089);
      GL11.glScissor(
         Math.round(var1 * var5),
         Math.round(this.field_146297_k.field_71440_d - (var2 + var4) * var5),
         Math.max(0, Math.round(var3 * var5)),
         Math.max(0, Math.round(var4 * var5))
      );
   }

   private static DropdownGui.Col colAt(List<DropdownGui.Col> var0, int var1, int var2) {
      for (int var3 = var0.size() - 1; var3 >= 0; var3--) {
         if (((DropdownGui.Col)var0.get(var3)).has(var1, var2)) {
            return (DropdownGui.Col)var0.get(var3);
         }
      }

      return null;
   }

   private DropdownGui.Row rowAt(int var1, int var2) {
      DropdownGui.Col var3 = colAt(this.cols, var1, var2);
      if (var3 != null && !var3.onHeader(var1, var2)) {
         for (int var4 = this.rows.size() - 1; var4 >= 0; var4--) {
            DropdownGui.Row var5 = this.rows.get(var4);
            if (var5.col == var3 && Setting.inside(var1, var2, var5.x, var5.y, 128, var5.h)) {
               return var5;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   protected void func_73864_a(int var1, int var2, int var3) throws IOException {
      for (Tab var5 : ClickGui.allTabs()) {
         for (Setting var7 : var5.allSettings()) {
            if (var7 instanceof Setting.Bind && ((Setting.Bind)var7).mousePressed(var3)) {
               return;
            }
         }
      }

      if (var3 >= 2 && Snowy.instance.getBinds().clickGui().getInt() == var3 - 100) {
         this.field_146297_k.func_147108_a(null);
      } else {
         this.layout();
         int var10 = this.ui(var1);
         int var11 = this.ui(var2);
         if (var3 == 0 && Setting.inside(var10, var11, this.searchX(), this.searchY(), 260, 18)) {
            this.searchFocused = true;
            return;
         }

         this.searchFocused = false;
         if (ColorPicker.active() != null) {
            if (ColorPicker.active().inside(var10, var11)) {
               ColorPicker.active().mouseClicked(var10, var11, var3);
            } else {
               ColorPicker.close();
            }
         } else if (this.openMode != null && this.openBox != null) {
            float[] var14 = this.listBox(this.field_146289_q);
            if (var10 >= var14[0] && var10 < var14[0] + var14[2] && var11 >= var14[1] && var11 < var14[1] + var14[3]) {
               int var17 = (int)((var11 - (var14[1] + 1.0F) + this.listScroll) / var14[4]);
               String[] var19 = this.openMode.options();
               if (var17 >= 0 && var17 < var19.length) {
                  this.openMode.choose(var19[var17]);
                  ClickGui.markDirty();
                  ClickGui.persist();
               }
            }

            this.openMode = null;
         } else {
            for (Tab var15 : ClickGui.allTabs()) {
               for (Setting var9 : var15.allSettings()) {
                  var9.unfocus();
               }
            }

            DropdownGui.Col var13 = colAt(this.cols, var10, var11);
            if (var13 != null) {
               toFront(var13.title);
               if ("Configuration".equals(var13.title) && var3 == 0) {
                  if (var13.onHeader(var10, var11) && var10 >= var13.x + COL_W - 14) {
                     this.configManageOpen = !this.configManageOpen;
                     collapsed.remove(var13.title);
                     return;
                  }
                  if (!this.configManageOpen && !var13.onHeader(var10, var11)) {
                     int index = (var11 - var13.top - HEADER_H) / ROW_H;
                     List<String> names = this.configNames();
                     if (index >= 0 && index < names.size()) {
                        String name = names.get(index);
                        if (Snowy.instance.getProfiles().list().contains(name)) {
                           Snowy.instance.getProfiles().load(name);
                           ClickGui.persist();
                        } else {
                           this.configManageOpen = true;
                        }
                     }
                     return;
                  }
               }
               if (var13.onHeader(var10, var11)) {
                  if (var3 != 1 && var10 < var13.x + 128 - 14) {
                     if (var3 == 0) {
                        this.draggingCol = var13.title;
                        this.dragGrabX = var10 - var13.x;
                        this.dragGrabY = var11 - var13.top;
                     }
                  } else if (!collapsed.remove(var13.title)) {
                     collapsed.add(var13.title);
                  }
               } else {
                  DropdownGui.Row var16 = this.rowAt(var10, var11);
                  if (var16 != null) {
                     boolean var18 = var10 >= var16.x + 128 - 14;
                     if (var16.setting != null) {
                        this.clickSetting(var16, var10, var11, var3);
                     } else if (var16.part != null) {
                        if (var18 || var3 == 1 || var16.partSwitch == null) {
                           var16.part.open = !var16.part.open;
                        } else if (var3 == 0) {
                           var16.partSwitch.clickModern(0, 0, 0, 0, 0, 0);
                           ClickGui.persist();
                        }
                     } else if (var16.module != null) {
                        Tab.Module var20 = var16.module;
                        if (var3 == 2) {
                           if (var20.getter != null && !var20.config) {
                              ClickGui.toggleFavorite(var20.name);
                           }
                        } else if (var18 || var3 == 1 || var20.getter == null) {
                           if (!opened.remove(openKey(var13, var20))) {
                              opened.add(openKey(var13, var20));
                           }
                        } else if (var3 == 0) {
                           var20.setter.set(!var20.getter.get());
                           ClickGui.markDirty();
                           ClickGui.persist();
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void clickSetting(DropdownGui.Row var1, int var2, int var3, int var4) {
      Setting var5 = var1.setting;
      if (var4 == 2) {
         if (var5.modified()) {
            var5.reset();
            ClickGui.persist();
         }
      } else {
         int var6 = var1.x + 6;
         if (!(var5 instanceof Setting.Mode)) {
            int var15 = Math.round((var2 - var6) / 0.7F);
            int var16 = Math.round((var3 - var1.y) / 0.7F);
            if (var5.clickModern(0, 0, SETTING_W, var15, var16, var4)) {
               this.active = var5;
               this.activeX = var6;
            }
         } else {
            Setting.Mode var7 = (Setting.Mode)var5;
            float[] var8 = var7.box;
            int var9 = var6 + Math.round(var8[0] * 0.7F);
            int var10 = var1.y + Math.round(var8[1] * 0.7F);
            int var11 = Math.max(1, Math.round(var8[2] * 0.7F));
            int var12 = Math.max(1, Math.round(var8[3] * 0.7F));
            if (Setting.inside(var2, var3, var9, var10, var11, var12)) {
               this.openMode = var7;
               this.openBox = new float[]{var9, var10, var11, var12};
               String[] var13 = var7.options();

               for (int var14 = 0; var14 < var13.length; var14++) {
                  if (var13[var14].equals(var7.value())) {
                     this.listScroll = Math.max(0.0F, (var14 - 3) * 14 * 0.75F);
                  }
               }
            }
         }
      }
   }

   protected void func_146273_a(int var1, int var2, int var3, long var4) {
      if (this.draggingCol != null) {
         int var6 = this.ui(var1) - this.dragGrabX;
         int var7 = this.ui(var2) - this.dragGrabY;
         int index = 0;
         for (Tab tab : tabs()) {
            if (tab.title.equals(this.draggingCol)) break;
            index++;
         }
         int x = Math.max(8, Math.min(this.uiW - 128 - 8, var6));
         int y = Math.max(this.searchY() + 26, Math.min(this.uiH - 20, var7));
         colX.put(this.draggingCol, x - this.baseColumnX(index));
         colY.put(this.draggingCol, y - this.baseColumnY());
      } else if (this.active != null) {
         this.active.dragModern(0, SETTING_W, Math.round((this.ui(var1) - this.activeX) / 0.7F));
      }
   }

   protected void func_146286_b(int var1, int var2, int var3) {
      this.releaseDrag();
      ClickGui.persist();
      super.func_146286_b(var1, var2, var3);
   }

   private void releaseDrag() {
      this.draggingCol = null;
      if (this.active != null) {
         this.active.mouseReleased();
         this.active = null;
      }
   }

   public void func_146274_d() throws IOException {
      super.func_146274_d();
      int var1 = Mouse.getEventDWheel();
      if (var1 != 0) {
         int var2 = this.ui(Mouse.getEventX() * this.field_146294_l / this.field_146297_k.field_71443_c);
         int var3 = this.ui(this.field_146295_m - Mouse.getEventY() * this.field_146295_m / this.field_146297_k.field_71440_d - 1);
         if (this.openMode != null && this.openBox != null) {
            float[] var4 = this.listBox(this.field_146289_q);
            if (var2 >= var4[0] && var2 < var4[0] + var4[2] && var3 >= var4[1] && var3 < var4[1] + var4[3]) {
               this.listScroll = this.listScroll + (var1 > 0 ? -var4[4] * 2.0F : var4[4] * 2.0F);
               return;
            }

            this.openMode = null;
         }

         DropdownGui.Col var7 = colAt(this.cols, var2, var3);
         if (var7 != null) {
            float var5 = this.scrollMax.containsKey(var7.title) ? this.scrollMax.get(var7.title) : 0.0F;
            float var6 = scroll(var7.title) + (var1 > 0 ? -24.0F : 24.0F);
            scroll.put(var7.title, Math.max(0.0F, Math.min(var5, var6)));
         }
      }
   }

   protected void func_73869_a(char var1, int var2) throws IOException {
      if (this.searchFocused) {
         if (var2 == 1 || var2 == 28) {
            this.searchFocused = false;
         } else if (var2 == 14 && !this.search.isEmpty()) {
            this.search = this.search.substring(0, this.search.length() - 1);
         } else if (!Character.isISOControl(var1) && this.search.length() < 40) {
            this.search += var1;
         }

         return;
      }

      if (ColorPicker.active() != null) {
         if (ColorPicker.active().keyTyped(var1, var2)) {
            return;
         }

         if (var2 == 1) {
            ColorPicker.close();
            return;
         }
      }

      for (Tab var4 : ClickGui.allTabs()) {
         for (Setting var6 : var4.allSettings()) {
            if (var6.isFocused() && var6.keyTyped(var1, var2)) {
               return;
            }
         }
      }

      if (var2 == 28) {
         this.searchFocused = true;
         return;
      }

      if (this.openMode != null && var2 == 1) {
         this.openMode = null;
      } else {
         super.func_73869_a(var1, var2);
      }
   }

   private static final class BindRow extends Setting {
      private final Setting.Bind bind;

      BindRow(Setting.Bind var1) {
         super(S.d("ZpyoUCK0Ko4=", -1340185828), var1.description, null);
         this.bind = var1;
      }

      @Override
      String tooltip() {
         return this.bind.tooltip();
      }

      @Override
      void draw(FontRenderer var1, int var2, int var3, int var4, int var5, int var6) {
         this.drawModern(var1, var2, var3, var4, var5, var6);
      }

      @Override
      int modernHeight() {
         return 22;
      }

      @Override
      void drawModern(FontRenderer var1, int var2, int var3, int var4, int var5, int var6) {
         String var7 = this.bind.chipText();
         int var8 = Math.max(50, var1.func_78256_a(var7) + 18);
         int var9 = var2 + var4 - var8;
         boolean var10 = !this.bind.clashes().isEmpty();
         modernLabel(var1, this.label, var2, var3, var9 - var2 - 6, Theme.TEXT);
         modernField(var9, var3 + 3, var8, 16.0F, this.bind.isListening(), inside(var5, var6, var9, var3 + 3, var8, 16));
         if (this.bind.isListening()) {
            float var11 = 0.5F + 0.5F * (float)Math.sin(System.currentTimeMillis() / 160.0);
            Draw.glow(var9, var3 + 3, var8, 16.0F, 5.0F, 5.0F, Math.round(80.0F * var11) << 24 | 16777215, Theme.guiStops());
         }

         var1.func_175063_a(
            var7,
            var9 + (var8 - var1.func_78256_a(var7)) / 2.0F,
            var3 + 7,
            this.bind.isListening() ? Theme.ACCENT_TEXT : (var10 ? -10166 : (S.d("DBXmaG+7CnU=", -1273833021).equals(var7) ? Theme.TEXT_DIM : Theme.TEXT))
         );
      }

      @Override
      boolean clickModern(int var1, int var2, int var3, int var4, int var5, int var6) {
         return this.bind.mouseClicked(var1, var2, var3, var4, var5, var6);
      }
   }

   private static final class Col {
      final String title;
      final int x;
      final int top;
      int bottom;

      Col(String var1, int var2, int var3) {
         this.title = var1;
         this.x = var2;
         this.top = var3;
         this.bottom = var3 + 16;
      }

      boolean has(int var1, int var2) {
         return Setting.inside(var1, var2, this.x, this.top, 128, this.bottom - this.top);
      }

      boolean onHeader(int var1, int var2) {
         return Setting.inside(var1, var2, this.x, this.top, 128, 16);
      }
   }

   private static final class Row {
      final DropdownGui.Col col;
      final Tab.Module module;
      final Setting setting;
      final Tab.Section part;
      final Setting.Toggle partSwitch;
      final int x;
      final int y;
      final int h;

      Row(DropdownGui.Col var1, Tab.Module var2, Setting var3, Tab.Section var4, Setting.Toggle var5, int var6, int var7, int var8) {
         this.col = var1;
         this.module = var2;
         this.setting = var3;
         this.part = var4;
         this.partSwitch = var5;
         this.x = var6;
         this.y = var7;
         this.h = var8;
      }
   }
}
