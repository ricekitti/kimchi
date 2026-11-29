package com.snowy.gui;

import com.snowy.Binds;
import com.snowy.Snowy;
import com.snowy.auth.S;
import com.snowy.config.Property;
import com.snowy.gui.render.GuiRender;
import com.snowy.gui.render.RenderSupport;
import com.snowy.module.Mod;
import com.snowy.module.Mods;
import com.snowy.util.Gradient;
import com.snowy.util.font.SmoothFont;
import com.snowy.z.Recovered_1c;
import com.snowy.z.Recovered_1n;
import com.snowy.z.Recovered_26;
import com.snowy.z.g;
import com.snowy.z.s;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.block.BlockStainedGlass;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Blocks;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.util.ChatAllowedCharacters;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

final class ModernGui extends GuiScreen {
   private static final int BASE_W = 580;
   private static final int BASE_H = 350;
   private static final int HEADER = 36;
   private static final int CATS = 24;
   private static final int PAD = 12;
   private static final int SIDEBAR = 172;
   private static final int ROW = 30;
   private static final int CARD_TITLE = 24;
   private static final int CARD_PAD = 8;
   private static final int ROW_GAP = 4;
   private static final int GAP = 8;
   private static final int MODULE_CARD = 34;
   private static final int OPTION_H = 18;
   private static final float RADIUS = 14.0F;
   private static final int PREVIEW_H = 92;
   private static final int MODEL_PREVIEW_H = 150;
   private static final int DEFENDER_PREVIEW_H = 200;
   private static final int BEDESP_PREVIEW_H = 190;
   static final float PANEL_ANCHOR_Y = 1.15F;
   private static final String SCENE = S.d("c8TJ0qk8UCa5hAiRRqnm+AsZwMaXiV8a4/y/dlwyzROPiES7PaBByIuMKZdKgkHbaiyPMk5e", -1678177915);
   private static final String SCENE_GREY = S.d("L8p1+G3jkh9LGzoXVPgTdOvanrkW3XbD7OJ6LdHk6X7QPcTUS7da/SSxpYMdV3WTpndrQBLa", 1530820553);
   private static final String BACKDROP = S.d("i94b+YfpxL63WCvj2fthl6D/hIbK3JY92AjGDrK6Xc1qTNApbJOKNNNbPsblnQYEkoX+xOSu/FkRAQ==", 874652329);
   private static final String BACKDROP_GREY = S.d("JESf0ExPo+cDm1d2hmh4zHwkmpigftj/QUEustK1ZxUM0aWYN3GCWS9Y1kEXqVtNzYKsBkuxDVnDZA==", -1995355347);
   private static final float SCENE_ASPECT = 0.7569444F;
   private static final float BACKDROP_ASPECT = 8.682927F;
   private static final float HOVER = 0.04F;
   private static final float SLIDE = 0.06F;
   private static final float SCROLL = 0.07F;
   private static int selectedTab;
   private static final Map<String, String> chosen = new HashMap<>();
   private static final Map<String, Integer> scrolls = new HashMap<>();
   private static int sidebarScroll;
   private static final Snowfall SNOWFALL = new Snowfall();
   private static final Petals PETALS = new Petals();
   private float uiScale = 1.0F;
   private int uiW;
   private int uiH;
   private int wx;
   private int wy;
   private int ww;
   private int wh;
   private int sideX;
   private int sideY;
   private int sideH;
   private int panelX;
   private int panelY;
   private int panelW;
   private int panelH;
   private int contentX;
   private int contentY;
   private int contentW;
   private int contentH;
   private int[] searchBox;
   private int[] closeBox;
   private String search = "";
   private boolean searchFocused;
   private Setting.Mode dropdown;
   private String dropHover;
   private float[] dropBox;
   private float[] dropList;
   private Setting active;
   private int activeX;
   private int activeW;
   private float dragScale = 1.0F;
   private long openedAt;
   private long moduleShownAt;
   private Setting hovered;
   private long hoveredSince;
   private boolean blurred;
   private boolean glass;
   private long lastFrame;
   private long lastScrolled;
   private String listKey = "";
   private float moduleKnob = -1.0F;
   private Tab.Module knobFor;
   private int[] bindBox;
   private int[] eyeBox;
   private int[] switchBox;
   private int[] heartBox;
   private float rowScale = 1.0F;
   private float activeScale = 1.0F;
   private Setting resetHover;
   private final Map<Setting, int[]> rows = new HashMap<>();
   private final Map<Tab.Section, int[]> heads = new HashMap<>();
   private static float modelYaw = 20.0F;
   private static final float modelZoom = 52.0F;
   private boolean turningModel;
   private int turnFromX;
   private int[] modelBox;
   private int[] descBox;
   private Tab.Module descOf;
   private final Map<String, float[]> anims = new HashMap<>();
   static String menuToOpen;
   private float[] clip;
   private static final String CONFIG_CARD = S.d("N/1w2jn1Xf4VXo6hGNw=", -1323375200);
   private float pageScale = 1.0F;
   private static final int STACK_HEAD = 28;
   private static final int STACK_COL_GAP = 16;
   private static final int STACK_SUB = 16;
   private static final float MIN_PAGE_SCALE = 0.92F;
   private static final Set<String> REPORTED = new HashSet<>();
   private static final int DROP_ROWS = 8;
   private static final int DROP_SEARCH_H = 18;
   private String dropQuery = "";
   private int dropScroll;
   private float[] dropOptions;
   private List<String> dropShown = new ArrayList<>();
   private boolean dropCycle;
   private boolean dropAwaitKey;
   private float[] dropKeyChip;
   private Object hoveredKey;

   static void scrollToEnd(String var0) {
      scrolls.put(var0, 9999);
   }

   static void scrollToTop(String var0) {
      scrolls.put(var0, 0);
   }

   static void showPage(String var0, String var1) {
      List var2 = ClickGui.allTabs();

      for (int var3 = 0; var3 < var2.size(); var3++) {
         if (((Tab)var2.get(var3)).title.equals(var0)) {
            selectedTab = var3;
            if (var1 != null) {
               chosen.put(var0, var1);
            }
         }
      }
   }

   public void func_73866_w_() {
      Keyboard.enableRepeatEvents(true);
      ClickGui.allTabs();
      this.openedAt = System.nanoTime();
      this.moduleShownAt = this.openedAt;
      this.updateBlur();
      this.layout();
   }

   private void updateBlur() {
      boolean var1 = config().blur();
      this.glass = var1 && RenderSupport.available();
      boolean var2 = var1 && !this.glass;
      if (var2 && !this.blurred && OpenGlHelper.field_148824_g && this.field_146297_k.field_71460_t.func_147706_e() == null) {
         try {
            this.field_146297_k
               .field_71460_t
               .func_175069_a(new ResourceLocation(S.d("x9vY0nAeiXgVXnYmjTvcWVQwqnIAZkp5e2332Rhwwg8gaJsjFRnOgnqsOQ8=", -111211640)));
            this.blurred = this.field_146297_k.field_71460_t.func_147706_e() != null;
         } catch (Throwable var4) {
            this.blurred = false;
         }
      } else if (!var2 && this.blurred) {
         this.field_146297_k.field_71460_t.func_181022_b();
         this.blurred = false;
      }
   }

   public void func_146281_b() {
      Keyboard.enableRepeatEvents(false);
      this.releaseDrag();

      for (Tab var2 : ClickGui.allTabs()) {
         for (Setting var4 : var2.allSettings()) {
            var4.unfocus();
         }
      }

      if (this.blurred) {
         this.field_146297_k.field_71460_t.func_181022_b();
         this.blurred = false;
      }

      ClickGui.persist();
   }

   public boolean func_73868_f() {
      return false;
   }

   public void func_73876_c() {
      if (S.d("O/h7pcNFT5SwYxg/uIZwGA==", 1587824660).equals(config().style())) {
         this.field_146297_k.func_147108_a(ClickGui.create());
      }
   }

   private static GuiConfig config() {
      return Snowy.instance.getGuiConfig();
   }

   private void layout() {
      int var1 = new ScaledResolution(this.field_146297_k).func_78325_e();
      double var2 = Math.min(this.field_146294_l * 0.86 / 580.0, this.field_146295_m * 0.86 / 350.0);
      float var4 = this.field_146289_q == this.field_146297_k.field_71466_p
         ? Math.max(1.0F, (float)Math.floor(var2 * var1 + 1.0E-4) / var1)
         : (float)Math.max(0.5, var2);
      this.uiScale = Math.max(0.25F, var4 * config().scalePercent() / 100.0F);
      this.uiW = (int)(this.field_146294_l / this.uiScale);
      this.uiH = (int)(this.field_146295_m / this.uiScale);
      this.ww = Math.min(580, this.uiW - 16);
      this.wh = Math.min(350, this.uiH - 16);
      this.wx = (this.uiW - this.ww) / 2;
      this.wy = (this.uiH - this.wh) / 2;
      this.sideX = this.wx + 12;
      this.sideY = this.wy + 36 + 24 + 12;
      this.sideH = this.wy + this.wh - 12 - this.sideY;
      this.panelX = this.sideX + 172 + 8;
      this.panelY = this.sideY - 2;
      this.panelW = this.wx + this.ww - 12 - this.panelX;
      this.panelH = this.wy + this.wh - 12 - this.panelY;
      this.contentX = this.panelX + 12;
      this.contentY = this.panelY + 12;
      this.contentW = this.panelW - 24 - 4;
      this.contentH = this.panelH - 24;
      this.searchBox = new int[]{this.wx + this.ww - 12 - 26 - 150, this.wy + 9, 150, 18};
      this.closeBox = new int[]{this.wx + this.ww - 12 - 18, this.wy + 9, 18, 18};
   }

   private int ui(int var1) {
      return (int)(var1 / this.uiScale);
   }

   private float ease(String var1, float var2, float var3) {
      float[] var4 = this.anims.get(var1);
      if (var4 == null) {
         this.anims.put(var1, new float[]{var2});
         return var2;
      } else {
         var4[0] = Setting.approach(var4[0], var2, var3);
         return var4[0];
      }
   }

   private void snap(String var1, float var2) {
      this.anims.put(var1, new float[]{var2});
   }

   private List<Tab> tabs() {
      return ClickGui.allTabs();
   }

   private Tab tab() {
      List var1 = this.tabs();
      selectedTab = Math.max(0, Math.min(selectedTab, var1.size() - 1));
      return (Tab)var1.get(selectedTab);
   }

   private String query() {
      return this.search.trim().toLowerCase(Locale.ROOT);
   }

   private List<Tab.Module> listed() {
      ArrayList var1 = new ArrayList();
      String var2 = this.query();
      if (var2.isEmpty()) {
         var1.addAll(this.tab().modules);
         return var1;
      }

      for (Tab var4 : this.tabs()) {
         if (!var4.aggregate) {
            for (Tab.Module var6 : var4.modules) {
               if (var6.name.toLowerCase(Locale.ROOT).contains(var2)) {
                  var1.add(var6);
               }
            }
         }
      }

      return var1;
   }

   private Tab.Module module() {
      List var1 = this.listed();
      if (var1.isEmpty()) {
         return null;
      }

      String var2 = chosen.get(this.choiceKey());

      for (Object item : var1) {
         Tab.Module var4 = (Tab.Module)item;
         if (var4.name.equals(var2)) {
            return var4;
         }
      }

      return (Tab.Module)var1.get(0);
   }

   private String choiceKey() {
      return this.query().isEmpty() ? this.tab().title : S.d("Ty2yTdWmIVlBgMOPJTM=", -919123209);
   }

   private void choose(Tab.Module var1) {
      if (!var1.name.equals(chosen.get(this.choiceKey()))) {
         this.moduleShownAt = System.nanoTime();
      }

      chosen.put(this.choiceKey(), var1.name);
      this.dropdown = null;
   }

   private static int accentText() {
      int[] var0 = Theme.guiStops();
      return Theme.trans() ? -1011777 : Gradient.mix(var0[0] | 0xFF000000, -1, 0.12F);
   }

   private static boolean wornOnModel(Tab.Module var0) {
      String var1 = var0.name;
      return S.d("mRyrt1wgiHc=", 107395772).equals(var1)
         || S.d("J5sieTniqCBg27TntcOS0hNH1uxSGQ==", 1268564069).equals(var1)
         || S.d("Gwy7faWXHXlqK7DilPg/Eg==", 122170581).equals(var1)
         || S.d("kPcuvNdT", 143691186).equals(var1);
   }

   private static int previewHeight(Tab.Module var0) {
      if (hudOf(var0) != null) {
         return 92;
      } else if (S.d("OS/MwSoQEJ9UVg3h1oDl2E0uM+i3nXII", 972085406).equals(var0.name)) {
         return 200;
      } else if (S.d("7AdqzGch+wg16Dr4", 585518101).equals(var0.name)) {
         return 190;
      } else {
         return !wornOnModel(var0) && !S.d("nux/tW94IM7XVWCauO+mMkJFKr8=", -494785462).equals(var0.name) ? 0 : 150;
      }
   }

   private static HudMovable hudOf(Tab.Module var0) {
      Snowy var1 = Snowy.instance;
      String var2 = var0.name;
      if (S.d("nFOKPTlQ5EENtEm2v5QQRFO7", -170438407).equals(var2)) {
         return var1.getModuleHud().LIST;
      }

      if (S.d("BjIUdVqYUrqcPuTRG8RlRDQ9s6wG8vKn/p0=", 516366515).equals(var2)) {
         return var1.getModuleHud().NOTICES;
      }

      if (S.d("cs0Pi9AJbe7G+vSivrx6V66DpBlxOQ==", 1492571039).equals(var2)) {
         return var1.getBuildLimit();
      }

      if (S.d("TzgzHEzopz8ngqQMD1iEFqFYBVc=", -837389112).equals(var2)) {
         return var1.getPotionHud();
      }

      if (S.d("PmBcdaygS3wI6Y1C3lyOF9IQ", 1141471387).equals(var2)) {
         return var1.getAnticheat();
      }

      if (S.d("s2f/AFKzTk5xp8qQoNSZwTxn6u3g7gx2Q2bpNdxA4313T/1K", -1543802939).equals(var2)) {
         return var1.getPacketLossDetect();
      }

      if (S.d("RNjC0RNtle0Pb4X5/3A759W5n+/9eGc1XE/kMg==", 293367961).equals(var2)) {
         return var1.getStatusTracker();
      }

      for (Mod var4 : Mods.all()) {
         if (var4.name.equals(var2) && var4 instanceof HudMovable) {
            return (HudMovable)var4;
         }
      }

      return null;
   }

   public void func_73863_a(int var1, int var2, float var3) {
      long var4 = System.nanoTime();
      Setting.frameDt = this.lastFrame == 0L ? 0.016F : Math.min(0.1F, (float)(var4 - this.lastFrame) / 1.0E9F);
      this.lastFrame = var4;
      this.field_146289_q = config().guiFont();
      Theme.apply(config());
      this.updateBlur();
      this.layout();
      if (this.glass) {
         GuiRender.blurBackground();
         GuiRender.frostedPanel(-2.0F, -2.0F, this.field_146294_l + 4, this.field_146295_m + 4, 0.0F, 0);
      }

      func_73734_a(0, 0, this.field_146294_l, this.field_146295_m, Draw.fade(Theme.SCREEN_TINT, !this.blurred && !this.glass ? 1.0F : 0.55F));
      int[] var6 = Theme.guiStops();
      int var7 = var6[0] & 16777215;
      int var8 = var6[Math.min(2, var6.length - 1)] & 16777215;
      float var9 = Math.max(this.field_146294_l, this.field_146295_m);
      Draw.softCircle(this.field_146294_l * 0.42F, this.field_146295_m * 0.26F, var9 * 0.7F, 570425344 | var7);
      Draw.softCircle(this.field_146294_l * 0.8F, this.field_146295_m * 0.3F, var9 * 0.46F, 369098752 | var8);
      Draw.softCircle(this.field_146294_l * 0.86F, this.field_146295_m * 0.88F, var9 * 0.4F, 301989888 | var7);
      if (config().snow()) {
         SNOWFALL.draw(this.field_146289_q, this.field_146294_l, this.field_146295_m);
      }

      if (this.glass) {
         GuiRender.blurBackground();
      }

      int var10 = this.ui(var1);
      int var11 = this.ui(var2);
      FontRenderer var12 = this.field_146289_q;
      FontRenderer var13 = config().headingFont();
      float var14 = Math.min(1.0F, (float)(var4 - this.openedAt) / 2.2E8F);
      float var15 = 1.0F - (1.0F - var14) * (1.0F - var14) * (1.0F - var14);
      GlStateManager.func_179094_E();
      GlStateManager.func_179152_a(this.uiScale, this.uiScale, 1.0F);
      float var16 = 0.96F + 0.04F * var15;
      GlStateManager.func_179109_b(this.uiW / 2.0F, this.uiH / 2.0F, 0.0F);
      GlStateManager.func_179152_a(var16, var16, 1.0F);
      GlStateManager.func_179109_b(-this.uiW / 2.0F, -this.uiH / 2.0F, 0.0F);
      this.drawWindow();
      this.drawHeader(var12, var13, var10, var11);
      this.drawCategories(var12, var10, var11);
      if (config().petals()) {
         this.scissor(this.wx + 2, this.wy + 2, this.ww - 4, this.wh - 4);
         PETALS.draw(this.wx, this.wy, this.ww, this.wh, Theme.guiStops()[0]);
         GL11.glDisable(3089);
      }

      this.drawPanel();
      this.drawSidebar(var12, var10, var11);
      Tab.Module var17 = this.module();
      this.rows.clear();
      this.resetHover = null;
      Setting.hoverHint = null;
      Setting var18 = null;
      if (var17 != null) {
         var18 = this.drawContent(var12, var13, var17, var10, var11);
      } else {
         this.drawNothingFound(var12, var13);
      }

      if (menuToOpen != null) {
         for (Entry var20 : this.rows.entrySet()) {
            if (var20.getKey() instanceof Setting.Mode && ((Setting)var20.getKey()).label.equals(menuToOpen)) {
               int[] var21 = (int[])var20.getValue();
               float[] var22 = ((Setting.Mode)var20.getKey()).box;
               this.dropBox = new float[]{
                  var21[0] + var22[0] * this.rowScale, var21[1] + var22[1] * this.rowScale, var22[2] * this.rowScale, var22[3] * this.rowScale
               };
               this.openDropdown((Setting.Mode)var20.getKey());
            }
         }

         menuToOpen = null;
      }

      if (this.dropdown != null) {
         this.dropHover = null;
         this.drawDropdown(var12, var10, var11);
         Setting.hoverHint = this.dropHover == null ? null : this.dropdown.optionTip(this.dropHover);
         this.drawTooltip(var12, null, var10, var11);
      } else {
         this.drawTooltip(var12, var18, var10, var11);
      }

      if (ColorPicker.active() != null) {
         ColorPicker.active().place(this.ui(this.field_146294_l), this.ui(this.field_146295_m));
         ColorPicker.active().draw(var12, var10, var11);
      }

      GlStateManager.func_179121_F();
      if (var17 != null && var17 == ClickGui.overlay()) {
         g.renderPreview(Snowy.instance.getOverlayManager().getConfig());
      }

      super.func_73863_a(var1, var2, var3);
   }

   private void drawWindow() {
      int[] var1 = Theme.edgeStops();
      Draw.glow(this.wx, this.wy, this.ww, this.wh, 14.0F, 26.0F, 2013265920, null);
      Draw.glow(this.wx, this.wy, this.ww, this.wh, 14.0F, 7.0F, 520093695, var1);
      if (this.glass && GuiRender.blurReady()) {
         GuiRender.frostedPanel(this.wx, this.wy, this.ww, this.wh, 14.0F, Theme.guiWindow() & 16777215 | 1375731712);
      } else {
         int var2 = Theme.guiWindow() & 16777215 | (this.blurred ? 200 : 234) << 24;
         Draw.round(this.wx, this.wy, this.ww, this.wh, 14.0F, var2);
      }

      Draw.roundGradient(this.wx, this.wy, this.ww, this.wh, 14.0F, var1, 22);
      Draw.roundVertical(this.wx, this.wy, this.ww, this.wh * 0.5F, 14.0F, 251658239, 16777215);
      this.scissor(this.wx + 1, this.wy + 1, this.ww - 2, this.wh - 2);
      Draw.softCircle(this.wx + this.ww * 0.12F, this.wy + this.wh * 0.05F, 190.0F, 301989888 | var1[0] & 16777215);
      GL11.glDisable(3089);
      int var5 = Theme.sceneTint();
      float var3 = 236.0F;
      float var4 = var3 * 0.7569444F;
      Draw.picture(
         Draw.picture(
            var5 == 0
               ? S.d("ZwiiTVVhgVAChtcc/oKj2ade+TVDLIr5eyqTWeuugpP6H3Tkln7edpEqnjrH0QFihTmzY1bN", 946859919)
               : S.d("tzeo8av8hf+KyJcTRb+l6bLQWoL9V2mCLEujrXeOiUWgwH3p/RKhZ9OatjF4g21f1g8yGIGr", -1687102956)
         ),
         this.wx,
         this.wy + this.wh - var4,
         var3,
         var4,
         14.0F,
         0.0F,
         0.0F,
         1.0F,
         1.0F,
         var5 == 0 ? -1 : var5 | 0xFF000000
      );
      Draw.roundOutline(this.wx, this.wy, this.ww, this.wh, 14.0F, 1.2F, 1023410175, var1);
      Draw.roundOutline(this.wx + 1.2F, this.wy + 1.2F, this.ww - 2.4F, this.wh - 2.4F, 12.8F, 0.8F, 352321535, null);
   }

   private void drawHeader(FontRenderer var1, FontRenderer var2, int var3, int var4) {
      int var5 = this.wy + 9;
      int[] var6 = Theme.guiStops();
      int[] var7 = Theme.edgeStops();
      int var8 = Theme.trans() ? -875575 : Gradient.mix(Theme.guiStops()[0] | 0xFF000000, -1, 0.3F);
      int var9 = Theme.trans() ? -5710341 : Gradient.mix(var7[var7.length - 1] | 0xFF000000, -1, 0.45F);
      float var10 = 1.75F;
      float var11 = this.wx + 12 + 22;
      float var12 = var5 + 2.0F;
      float var13 = var12 + 3.5F * var10;
      float var14 = 16.0F;
      Draw.icon(S.d("Ji1FATd13+l9kA==", 294092186), this.wx + 12, var13 - var14 / 2.0F, var14, -1, var9);
      String var15 = S.d("PTpe/vIuDyg=", 1486094827);
      GlStateManager.func_179094_E();
      GlStateManager.func_179109_b(var11, var12, 0.0F);
      GlStateManager.func_179152_a(var10, var10, 1.0F);

      for (int var16 = 0; var16 < var15.length(); var16++) {
         String var17 = var15.substring(0, var16);
         float var18 = var2 instanceof SmoothFont ? ((SmoothFont)var2).exactWidth(var17) : var2.func_78256_a(var17);
         float var19 = Math.max(0.0F, Math.min(1.0F, (var16 / (var15.length() - 1.0F) - 0.38F) / 0.5F));
         var2.func_175065_a(var15.substring(var16, var16 + 1), var18, 0.0F, Gradient.mix(-1, var8, var19 * var19 * (3.0F - 2.0F * var19)), false);
      }

      GlStateManager.func_179121_F();
      int var29 = Math.round(var2.func_78256_a(S.d("I4427C2gi3I=", 1167604802)) * var10);
      var1.func_175063_a(S.d("91N/jgnfyB0Pgh13fD3plg==", -1978432275), var11 + var29 + 7.0F, var5 + 7, Theme.TEXT_DIM);
      int var30 = this.searchBox[0];
      int var31 = this.searchBox[1];
      int var32 = this.searchBox[2];
      int var20 = this.searchBox[3];
      boolean var21 = Setting.inside(var3, var4, var30, var31, var32, var20);
      float var22 = this.ease(S.d("tIq0MxJwGi5FRmwodTu1dxReUiN8cQ==", -1118468214), !var21 && !this.searchFocused ? 0.0F : 1.0F, 0.04F);
      float var23 = this.ease(S.d("FXqFbSZ5ItosT50AIi1lPFODWNJQBg==", -1725250344), this.searchFocused ? 1.0F : 0.0F, 0.04F);
      if (var23 > 0.01F) {
         Draw.glow(var30, var31, var32, var20, var20 / 2.0F, 4.0F, Math.round(36.0F * var23) << 24 | 16777215, var6);
      }

      Draw.round(var30, var31, var32, var20, var20 / 2.0F, Math.round(72.0F + 24.0F * var22) << 24);
      Draw.roundVertical(var30, var31, var32, var20, var20 / 2.0F, 251658239, 16777215);
      Draw.roundOutline(var30, var31, var32, var20, var20 / 2.0F, 1.0F, Math.round(36.0F + 28.0F * var22) << 24 | 16777215, null);
      if (var23 > 0.01F) {
         Draw.roundOutline(var30, var31, var32, var20, var20 / 2.0F, 1.0F, Math.round(156.0F * var23) << 24 | 16777215, var6);
      }

      Draw.icon(S.d("Ozz4VlVMd7zSzdMf", 1844408211), var30 + 8, var31 + 5, 8.0F, Theme.TEXT_DIM);
      String var24 = this.search.isEmpty() && !this.searchFocused
         ? S.d("zCx5JyqPRbY5EoU4IsYlRNkituhpqN2QfqQAc3sGnVFQyQ==", 322284898)
         : this.search + (this.searchFocused && System.currentTimeMillis() / 500L % 2L == 0L ? S.d("TcE=", 1703972944) : "");

      while (var1.func_78256_a(var24) > var32 - 30 && var24.length() > 1) {
         var24 = var24.substring(1);
      }

      var1.func_175063_a(var24, var30 + 21, var31 + 5, this.search.isEmpty() && !this.searchFocused ? Theme.TEXT_DIM : Theme.TEXT);
      int var25 = this.closeBox[0];
      int var26 = this.closeBox[1];
      boolean var27 = Setting.inside(var3, var4, var25, var26, this.closeBox[2], this.closeBox[3]);
      float var28 = this.ease(S.d("tFccuUYbNBBl66O9BdmpGsHYpgw=", -638453185), var27 ? 1.0F : 0.0F, 0.04F);
      if (var28 > 0.01F) {
         Draw.glow(var25, var26, 18.0F, 18.0F, 6.0F, 4.0F, Math.round(80.0F * var28) << 24 | 16732240, null);
         Draw.round(var25, var26, 18.0F, 18.0F, 6.0F, Math.round(80.0F * var28) << 24 | 16728128);
      }

      Draw.icon(S.d("1kIe0IYy4k5tUw==", -1424717507), var25 + 5, var26 + 5, 8.0F, Gradient.mix(Theme.TEXT_DIM | 0xFF000000, -1, var28));
   }

   private int[][] categoryBoxes() {
      List var1 = this.tabs();
      FontRenderer var2 = this.field_146289_q;
      int var3 = Math.max(1, var1.size());
      float var4 = this.ww - 24 - 6;
      float[] var5 = new float[var1.size()];
      float var6 = 0.0F;

      for (int var7 = 0; var7 < var1.size(); var7++) {
         var5[var7] = var2.func_78256_a(((Tab)var1.get(var7)).title) + 14 + 12;
         var6 += var5[var7];
      }

      float var15 = (var4 - var6) / var3;
      float var8 = var6 > var4 ? var4 / var6 : 1.0F;
      int[][] var9 = new int[var1.size()][];
      float var10 = this.wx + 12 + 3;

      for (int var11 = 0; var11 < var1.size(); var11++) {
         float var12 = var6 > var4 ? var5[var11] * var8 : var5[var11] + var15;
         int var13 = Math.round(var10);
         int var14 = Math.round(var10 + var12);
         var9[var11] = new int[]{var13 + 1, var14 - var13 - 2};
         var10 += var12;
      }

      return var9;
   }

   private void drawCategories(FontRenderer var1, int var2, int var3) {
      List var4 = this.tabs();
      int[][] var5 = this.categoryBoxes();
      int[] var6 = Theme.guiStops();
      int var7 = this.wy + 36;
      Draw.round(this.wx + 12, var7, this.ww - 24, 24.0F, 9.0F, 872415232);
      Draw.roundOutline(this.wx + 12, var7, this.ww - 24, 24.0F, 9.0F, 1.0F, 385875967, null);
      boolean var8 = !this.query().isEmpty();
      int var9 = var7 + 3;
      byte var10 = 18;
      int[] var11 = var5[Math.max(0, Math.min(selectedTab, var5.length - 1))];
      float var12 = this.ease(S.d("2EV9S2tWTns=", -46326460), var11[0], 0.06F);
      float var13 = this.ease(S.d("/PBHsXrv0Kc=", 2081966372), var11[1], 0.06F);
      float var14 = this.ease(S.d("CQmec85p9v4e9Wp/wAaJNg==", 932256797), var8 ? 0.0F : 1.0F, 0.04F);
      if (var14 > 0.01F) {
         Draw.glow(var12, var9, var13, var10, 7.0F, 4.0F, Math.round(32.0F * var14) << 24 | 16777215, var6);
         Draw.roundGradient(var12, var9, var13, var10, 7.0F, var6, Math.round(58.0F * var14));
         Draw.roundVertical(var12, var9, var13, var10, 7.0F, Math.round(20.0F * var14) << 24 | 16777215, 16777215);
         Draw.roundOutline(var12, var9, var13, var10, 7.0F, 1.0F, Math.round(70.0F * var14) << 24 | 16777215, var6);
      }

      for (int var15 = 0; var15 < var4.size(); var15++) {
         int var16 = var5[var15][0];
         int var17 = var5[var15][1];
         boolean var18 = var15 == selectedTab && !var8;
         boolean var19 = Setting.inside(var2, var3, var16, var9, var17, var10);
         float var20 = this.ease(S.d("XTZ1YMrk/68kC+oG78MwrA==", 1762317623) + var15, var19 && !var18 ? 1.0F : 0.0F, 0.04F);
         if (var20 > 0.01F) {
            Draw.round(var16, var9, var17, var10, 7.0F, Math.round(22.0F * var20) << 24 | 16777215);
         }

         String var21 = ((Tab)var4.get(var15)).title;
         float var22 = this.ease(S.d("m89+XCAPHbs1V9Mw", -941600991) + var15, var18 ? 1.0F : var20, 0.04F);
         int var23 = Gradient.mix(Theme.TEXT_DIM | 0xFF000000, -1, var22);
         int var24 = var1.func_78256_a(var21) + 14;
         float var25 = var16 + (var17 - var24) / 2.0F;
         Draw.icon(Draw.categoryIcon(var21), var25, var9 + 5, 9.0F, var23);
         var1.func_175063_a(var21, var25 + 14.0F, var9 + 5, var23);
      }
   }

   private void clip(float var1, float var2, float var3, float var4) {
      this.clip = null;
      this.scissor(var1, var2, var3, var4);
      this.clip = new float[]{var1, var2, var3, var4};
   }

   private void unclip() {
      this.clip = null;
      GL11.glDisable(3089);
   }

   private void scissor(float var1, float var2, float var3, float var4) {
      if (this.clip != null) {
         float var5 = Math.min(var1 + var3, this.clip[0] + this.clip[2]);
         float var6 = Math.min(var2 + var4, this.clip[1] + this.clip[3]);
         var1 = Math.max(var1, this.clip[0]);
         var2 = Math.max(var2, this.clip[1]);
         var3 = Math.max(0.0F, var5 - var1);
         var4 = Math.max(0.0F, var6 - var2);
      }

      float var7 = new ScaledResolution(this.field_146297_k).func_78325_e() * this.uiScale;
      GL11.glEnable(3089);
      GL11.glScissor(
         Math.round(var1 * var7),
         Math.round(this.field_146297_k.field_71440_d - (var2 + var4) * var7),
         Math.max(0, Math.round(var3 * var7)),
         Math.max(0, Math.round(var4 * var7))
      );
   }

   private static void moduleIcon(FontRenderer var0, String var1, float var2, float var3, float var4, int var5, float var6) {
      if (var6 > 0.01F) {
         Draw.softCircle(var2 + var4 / 2.0F, var3 + var4 / 2.0F, var4 * 0.45F + 7.0F, Math.round(42.0F * var6) << 24 | var5 & 16777215);
      }

      String var7 = Draw.moduleIcon(var1);
      if (S.d("+XDxqnCuyw8=", -2011039736).equals(var7)) {
         var0.func_175065_a(
            S.d("CexBxQ==", 847734613), var2 + var4 / 2.0F - var0.func_78256_a(S.d("eiQTag==", 1236773926)) / 2.0F, var3 + var4 / 2.0F - 4.0F, var5, false
         );
      } else {
         Draw.icon(var7, var2, var3, var4, var5);
      }
   }

   private void drawPanel() {
      int[] var1 = Theme.edgeStops();
      Draw.glow(this.panelX, this.panelY, this.panelW, this.panelH, 12.0F, 8.0F, 1073741824, null);
      Draw.round(this.panelX, this.panelY, this.panelW, this.panelH, 12.0F, Draw.lerp(Theme.guiWindow(), -16777216, 0.3F) & 16777215 | -268435456);
      Draw.roundGradient(this.panelX, this.panelY, this.panelW, this.panelH, 12.0F, var1, 10);
      Draw.roundVertical(this.panelX, this.panelY, this.panelW, this.panelH * 0.4F, 12.0F, 184549375, 16777215);
      Draw.roundOutline(this.panelX, this.panelY, this.panelW, this.panelH, 12.0F, 1.0F, 520093695, null);
   }

   private void drawSidebar(FontRenderer var1, int var2, int var3) {
      int[] var4 = Theme.guiStops();
      List var5 = this.listed();
      Tab.Module var6 = this.module();
      sidebarScroll = Math.max(0, Math.min(sidebarScroll, Math.max(0, var5.size() * 30 + 10 - this.sideH)));
      String var7 = this.choiceKey() + S.d("ZQQ=", -427190367) + var5.size();
      boolean var8 = !var7.equals(this.listKey);
      this.listKey = var7;
      if (var8) {
         this.snap(S.d("mcvV1abtULBp1GVaOrRD4BACnRs=", -103747742), sidebarScroll);
      }

      float var9 = this.ease(S.d("7q/yscEf/nFwsBDN4kJkqQw5sik=", 1458945459), sidebarScroll, 0.07F);
      this.scissor(this.sideX, this.sideY + 2, 172.0F, this.sideH - 4);
      byte var10 = 27;
      float var11 = this.sideX + 5;
      float var12 = 162.0F;
      int var13 = var6 == null ? -1 : var5.indexOf(var6);
      if (var13 >= 0) {
         float var14 = this.sideY + 5 + var13 * 30;
         if (var8) {
            this.snap(S.d("LXO3B9/lVAI=", -896055534), var14);
         }

         float var15 = this.ease(S.d("eq1fzvWpfUI=", 108593458), var14, 0.06F) - var9;
         int var16 = var4[0] & 16777215;
         Draw.round(var11, var15, var12, var10, 7.0F, 1207959552);
         Draw.roundHorizontal(var11, var15, var12, var10, 7.0F, 570425344 | var16, 0 | var16);
         Draw.roundVertical(var11, var15, var12, var10, 7.0F, 285212671, 16777215);
         Draw.roundOutline(var11, var15, var12, var10, 7.0F, 1.0F, 587202559, null);
         Draw.round(var11 + 1.0F, var15 + 4.0F, 2.5F, var10 - 8, 1.25F, 0xFF000000 | var16);
      }

      String var32 = this.query();
      float var33 = this.sideY + 5 - var9;

      for (Object item : var5) {
         Tab.Module var17 = (Tab.Module)item;
         boolean var18 = var17 == var6;
         boolean var19 = Setting.inside(var2, var3, (int)var11, (int)var33, (int)var12, var10)
            && Setting.inside(var2, var3, this.sideX, this.sideY, 172, this.sideH);
         float var20 = this.ease(S.d("9pd7pryCHCWjws0ogtJZnCdFXOA=", 623274698) + var17.name, var19 && !var18 ? 1.0F : 0.0F, 0.04F);
         if (var20 > 0.01F) {
            Draw.round(var11, var33, var12, var10, 7.0F, Math.round(28.0F * var20) << 24 | 16777215);
         }

         boolean var21 = var17.getter != null && var17.getter.get();
         float var22 = this.ease(S.d("RygaLsaKXGyxJm8gXT8HEg==", 9839662) + var17.name, var18 ? 1.0F : 0.0F, 0.04F);
         int var23 = var21 ? Theme.TEXT | 0xFF000000 : Theme.TEXT_DIM | 0xFF000000;
         int var24 = Gradient.mix(Gradient.mix(var23, -1, var20 * 0.6F), -1, var22);
         short var25 = 136;
         float var26 = Math.max(0.8F, Math.min(1.15F, (float)var25 / Math.max(1, var1.func_78256_a(var17.name))));
         GlStateManager.func_179094_E();
         GlStateManager.func_179109_b(var11 + 12.0F, var33 + var10 / 2.0F - 4.0F * var26, 0.0F);
         GlStateManager.func_179152_a(var26, var26, 1.0F);
         String var27 = Setting.fit(var1, var17.name, Math.round(var25 / var26));
         int var28 = var32.isEmpty() ? -1 : var27.toLowerCase(Locale.ROOT).indexOf(var32);
         if (var28 >= 0) {
            float var29 = var1.func_78256_a(var27.substring(0, var28));
            float var30 = var1.func_78256_a(var27.substring(var28, Math.min(var27.length(), var28 + var32.length())));
            Draw.round(var29 - 1.5F, -1.5F, var30 + 3.0F, 11.0F, 3.0F, 1426063360 | var4[0] & 16777215);
         }

         var1.func_175063_a(var27, 0.0F, 0.0F, var24);
         GlStateManager.func_179121_F();
         if (var17.getter != null) {
            float var39 = this.sideX + 172 - 14;
            float var40 = var33 + var10 / 2.0F;
            float var31 = this.ease(S.d("OdOEIdFCHaW2ctm/vtM=", 1866373724) + var17.name, var21 ? 1.0F : 0.0F, 0.04F);
            if (var31 > 0.01F) {
               Draw.softCircle(var39, var40, 7.0F, Math.round(112.0F * var31) << 24 | 4906624);
               Draw.circle(var39, var40, 2.8F, Math.round(255.0F * var31) << 24 | 4906624);
            }

            if (var31 < 0.99F) {
               Draw.ring(var39, var40, 2.8F, 1.0F, Draw.fade(Theme.TEXT_DIM | 0xFF000000, 0.8F * (1.0F - var31)));
            }
         }

         var33 += 30.0F;
      }

      GL11.glDisable(3089);
      if (var5.isEmpty()) {
         float var35 = this.sideX + 86.0F;
         float var36 = this.sideY + 40;
         Draw.softCircle(var35, var36, 22.0F, 805306368 | var4[0] & 16777215);
         Draw.icon(S.d("6NpP4rJQJm++YTNy", 1135984103), var35 - 9.0F, var36 - 9.0F, 18.0F, Theme.TEXT_DIM);
         String var37 = S.d("NR5lJ+ZWMBJCMF0HlfG8Y5n9rVH/KjJtRZv012Yk2LU=", 1867638053);
         var1.func_175063_a(var37, var35 - var1.func_78256_a(var37) / 2.0F, var36 + 18.0F, Theme.TEXT);
         String var38 = S.d("bmMe+ok938vAqToQ+8T3eXMxxP+bMgYyuUjMQrYTYyo=", -2051645075);
         var1.func_175063_a(var38, var35 - var1.func_78256_a(var38) / 2.0F, var36 + 30.0F, Theme.TEXT_DIM);
      }
   }

   private void drawNothingFound(FontRenderer var1, FontRenderer var2) {
      float var3 = this.panelX + this.panelW / 2.0F;
      float var4 = this.panelY + this.panelH / 2.0F - 16.0F;
      int[] var5 = Theme.guiStops();
      Draw.softCircle(var3, var4, 40.0F, 805306368 | var5[0] & 16777215);
      Draw.icon(S.d("BtDXCvvZuR5PRg7/", -768906257), var3 - 14.0F, var4 - 14.0F, 28.0F, Theme.TEXT_DIM);
      String var6 = S.d("BERW36fLJ3jMtHMByjqMyYDML1YeHIz8OEV+1a60KJibK0Mn", -712354915) + this.search.trim() + S.d("IZc=", 946355186);
      GlStateManager.func_179094_E();
      GlStateManager.func_179109_b(var3 - var2.func_78256_a(var6) * 0.6F, var4 + 26.0F, 0.0F);
      GlStateManager.func_179152_a(1.2F, 1.2F, 1.0F);
      var2.func_175065_a(var6, 0.0F, 0.0F, -1, false);
      GlStateManager.func_179121_F();
      String var7 = S.d("RMwgfIt7WkyqXJaU1jvV9sa+35AL8BTh1USY+dAYFNAnMF10BU+uQf28", -1386250100);
      var1.func_175063_a(var7, var3 - var1.func_78256_a(var7) / 2.0F, var4 + 42.0F, Theme.TEXT_DIM);
   }

   private float scaleFor(List<Setting> var1, int var2) {
      FontRenderer var3 = this.field_146289_q;
      float var4 = 1.0F;

      for (Setting var6 : var1) {
         int var7 = var3.func_78256_a(var6.label);

         while (var4 > 0.6F && var6.labelRoom(Math.round(var2 / var4)) < var7) {
            var4 -= 0.02F;
         }
      }

      return var4;
   }

   private List<ModernGui.Card> cards(Tab.Module var1, int var2) {
      if (var1.stacked) {
         return this.stackedCards(var1, var2);
      }

      ArrayList var3 = new ArrayList();

      for (Tab.Section var5 : var1.sections) {
         ModernGui.Card var6 = new ModernGui.Card(var5);

         for (Setting var8 : var5.settings) {
            if (var8.shown()) {
               var6.shown.add(var8);
            }
         }

         if (!var6.shown.isEmpty()) {
            var3.add(var6);
         }
      }

      boolean var14 = this.contentW >= 330 && var3.size() > 1;
      int var15 = var14 ? (this.contentW - 8) / 2 : this.contentW;
      float var16 = 1.0F;

      for (Object item : var3) {
         ModernGui.Card var20 = (ModernGui.Card)item;
         var20.wide = !var14;
         var20.w = var15;
         var16 = Math.min(var16, this.scaleFor(var20.shown, var20.w - 26));
      }

      if (var16 < 1.0F && System.getProperty(S.d("bxApnOPnaSNzTaVAz5+URkXg864=", -138209098)) != null) {
         this.reportTight(var1, var3, var15 - 26);
      }

      var16 = Math.max(0.92F, var16);
      this.pageScale = var16;
      int[] var19 = new int[]{var2, var2};

      for (Object item : var3) {
         ModernGui.Card var9 = (ModernGui.Card)item;
         int var10 = 28;
         int var11 = Math.round((var9.w - 26) / var16);

         for (Setting var13 : var9.shown) {
            var10 += Math.round(var13.modernHeight(var11) * var16) + 4;
         }

         var9.h = var10;
         int var22 = var14 && var19[1] < var19[0] ? 1 : 0;
         var9.x = this.contentX + var22 * (var15 + 8);
         var9.y = var19[var22];
         var19[var22] += var10 + 8;
      }

      return var3;
   }

   private List<ModernGui.Card> stackedCards(Tab.Module var1, int var2) {
      ArrayList var3 = new ArrayList();
      ArrayList var4 = new ArrayList();
      ModernGui.Card var5 = null;

      for (Tab.Section var7 : var1.sections) {
         if (var5 == null || var7.sub == null) {
            var5 = new ModernGui.Card(var7);
            var5.stack = true;
            var5.x = this.contentX;
            var5.w = this.contentW;
            var3.add(var5);
            var4.add(new ArrayList());
         }

         ArrayList var8 = new ArrayList();

         for (Setting var10 : var7.settings) {
            if (var10.shown()) {
               if (var5.toggle == null
                  && var7 == var5.section
                  && var8.isEmpty()
                  && var10 instanceof Setting.Toggle
                  && S.d("SeLSjHvkLcKO5OAkccQ=", -380311969).equals(var10.label)) {
                  var5.toggle = (Setting.Toggle)var10;
               } else {
                  var8.add(var10);
                  var5.shown.add(var10);
               }
            }
         }

         var5.subs.add(new Object[]{var7.sub, var8});
         ((List)var4.get(var4.size() - 1)).add(var8);
      }

      int var22 = (this.contentW - 28 - 16) / 2;
      float var23 = 1.0F;

      for (Object item : var3) {
         ModernGui.Card var27 = (ModernGui.Card)item;
         var23 = Math.min(var23, this.scaleFor(var27.shown, var22));
      }

      var23 = Math.max(0.92F, var23);
      this.pageScale = var23;
      int var26 = Math.round(var22 / var23);
      int var28 = var2;

      for (int var29 = 0; var29 < var3.size(); var29++) {
         ModernGui.Card var11 = (ModernGui.Card)var3.get(var29);
         var11.y = var28;
         ArrayList var12 = new ArrayList<>(var11.subs);
         var11.subs.clear();
         int var13 = var28 + 28 + 4;

         for (Object item : var12) {
            Object[] var15 = (Object[])item;
            List var16 = (List)var15[1];
            if (!var16.isEmpty()) {
               if (var15[0] != null) {
                  var11.subs.add(new Object[]{var15[0], var11.x + 14, var13});
                  var13 += 16;
               }

               for (byte var17 = 0; var17 < var16.size(); var17 += 2) {
                  Setting var18 = (Setting)var16.get(var17);
                  Setting var19 = var17 + 1 < var16.size() ? (Setting)var16.get(var17 + 1) : null;
                  int var20 = Math.round(var18.modernHeight(var26) * var23);
                  int var21 = var19 == null ? 0 : Math.round(var19.modernHeight(var26) * var23);
                  var11.at.add(new int[]{var11.x + 14, var13, var22, var20});
                  if (var19 != null) {
                     var11.at.add(new int[]{var11.x + 14 + var22 + 16, var13, var22, var21});
                  }

                  var13 += Math.max(var20, var21) + 4;
               }
            }
         }

         int var30 = var11.at.isEmpty() ? 28 : var13 - 4 + 8 - var28;
         var11.h = Math.round(28.0F + (var30 - 28) * var11.section.openness);
         var28 += var11.h + 8;
      }

      return var3;
   }

   private Setting drawStackedCard(FontRenderer var1, FontRenderer var2, ModernGui.Card var3, boolean var4, int var5, int var6, float var7, int var8) {
      Setting var9 = null;
      Draw.glow(var3.x, var3.y + 1.5F, var3.w, var3.h, 10.0F, 6.0F, 939524096, null);
      Draw.roundVertical(var3.x, var3.y, var3.w, var3.h, 10.0F, 738197504, 1174405120);
      Draw.roundVertical(var3.x, var3.y, var3.w, Math.min(var3.h, 28), 10.0F, 285212671, 16777215);
      Draw.roundOutline(var3.x, var3.y, var3.w, var3.h, 10.0F, 1.0F, 318767103, null);
      float var10 = var3.section.openness;
      boolean var11 = var3.toggle == null || var3.toggle.on();
      boolean var12 = var4 && Setting.inside(var5, var6, var3.x, var3.y, var3.w, 28);
      float var13 = this.ease(S.d("OVi+eKjJVaFPCQ==", 1964585955) + var3.section.title, var12 ? 1.0F : 0.0F, 0.04F);
      if (var13 > 0.01F) {
         Draw.round(var3.x + 3, var3.y + 3, var3.w - 6, 22.0F, 8.0F, Math.round(20.0F * var13) << 24 | 16777215);
      }

      int var14 = var3.y + 14;
      int var15 = var11 ? var8 : Theme.TEXT_DIM;
      Draw.softCircle(var3.x + 16, var14, 10.0F, 603979776 | var15 & 16777215);
      Draw.icon(Draw.moduleIcon(var3.section.title), var3.x + 11, var14 - 5, 10.0F, var15);
      var2.func_175065_a(var3.section.title, var3.x + 26, var14 - 4, var11 ? -1 : Theme.TEXT_DIM, false);
      float var16 = 9.0F;
      float var17 = var3.x + var3.w - 14 - var16 / 2.0F;
      GlStateManager.func_179094_E();
      GlStateManager.func_179109_b(var17, var14, 0.0F);
      GlStateManager.func_179114_b(-90.0F * (1.0F - var10), 0.0F, 0.0F, 1.0F);
      Draw.icon(S.d("oYyvMFLdZ7WF12K3s2w=", -953402337), -var16 / 2.0F, -var16 / 2.0F, var16, var12 ? Theme.TEXT : Theme.TEXT_DIM);
      GlStateManager.func_179121_F();
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
      this.heads.put(var3.section, new int[]{var3.x, var3.y, var3.w, 28});
      if (var3.toggle != null) {
         float var18 = var17 - var16 / 2.0F - 10.0F - 26.0F;
         float var19 = var14 - 7.0F;
         var3.toggle.drawSwitch(var18, var19);
         int[] var20 = new int[]{Math.round(var18), var3.y + 4, Math.round(26.0F), 20, var3.x};
         this.rows.put(var3.toggle, var20);
         if (var4 && Setting.inside(var5, var6, var20[0] - 6, var20[1], var20[2] + 12, var20[3])) {
            var9 = var3.toggle;
         }
      }

      if (!(var10 <= 0.01F) && !var3.at.isEmpty()) {
         this.scissor(var3.x, var3.y, var3.w, var3.h);
         int var25 = var3.y + var3.h;
         Draw.round(var3.x + 12, var3.y + 28, var3.w - 24, 1.0F, 0.0F, Math.round(20.0F * var10) << 24 | 16777215);

         for (Object[] var28 : var3.subs) {
            var1.func_175063_a((String)var28[0], ((Integer)var28[1]).intValue(), (Integer)var28[2] + 4, var8);
         }

         for (int var27 = 0; var27 < var3.shown.size(); var27++) {
            Setting var29 = var3.shown.get(var27);
            int[] var21 = var3.at.get(var27);
            if (var21[1] < var25) {
               boolean var22 = var21[1] + var21[3] <= var25;
               boolean var23 = var22 && var4 && Setting.inside(var5, var6, var21[0] - 6, var21[1], var21[2] + 12, var21[3]);
               float var24 = this.ease(S.d("2pM9jHkwy44=", 947109197) + System.identityHashCode(var29), var23 ? 1.0F : 0.0F, 0.04F);
               if (var24 > 0.01F) {
                  Draw.round(var21[0] - 6, var21[1], var21[2] + 12, var21[3], 6.0F, Math.round(28.0F * var24) << 24 | 16777215);
               }

               if (var23) {
                  var9 = var29;
               }

               GlStateManager.func_179094_E();
               GlStateManager.func_179109_b(var21[0], var21[1], 0.0F);
               GlStateManager.func_179152_a(var7, var7, 1.0F);
               var29.drawModern(
                  var1,
                  0,
                  0,
                  Math.round(var21[2] / var7),
                  var4 ? Math.round((var5 - var21[0]) / var7) : -1000,
                  var4 ? Math.round((var6 - var21[1]) / var7) : -1000
               );
               GlStateManager.func_179121_F();
               if (var22) {
                  this.rows.put(var29, new int[]{var21[0], var21[1], var21[2], var21[3], var3.x});
               }
            }
         }

         this.scissor(this.clip[0], this.clip[1], this.clip[2], this.clip[3]);
         return var9;
      } else {
         return var9;
      }
   }

   private void reportTight(Tab.Module var1, List<ModernGui.Card> var2, int var3) {
      for (ModernGui.Card var5 : var2) {
         for (Setting var7 : var5.shown) {
            if (var7.labelRoom(var3) < this.field_146289_q.func_78256_a(var7.label) && REPORTED.add(var1.name + S.d("PDY=", -1155054325) + var7.label)) {
               System.out
                  .println(
                     S.d("5P89LXskSr5rdLSAnFNqIkHqGR2Oaak36dZiXF+E", -715115857)
                        + var1.name
                        + S.d("y4o7cVIN", 317494646)
                        + var7.label
                        + S.d("1D4OrA==", -973949446)
                        + var7.getClass().getSimpleName()
                        + S.d("J+yzpol8mpE2HrSQOSwyjw==", 88644661)
                        + this.field_146289_q.func_78256_a(var7.label)
                        + S.d("Z+ZwiCMLEgUce64L", 1738949158)
                        + var7.labelRoom(var3)
                        + S.d("GjU=", -212526046)
                  );
            }
         }
      }
   }

   private int contentHeight(Tab.Module var1) {
      int var2 = this.cardsBottom(var1, 42);
      if (previewHeight(var1) > 0) {
         var2 += 8 + previewHeight(var1);
      }

      return var2 + 4;
   }

   private int cardsBottom(Tab.Module var1, int var2) {
      int var3 = var2 - 8;

      for (ModernGui.Card var5 : this.cards(var1, var2)) {
         var3 = Math.max(var3, var5.y + var5.h);
      }

      return var3;
   }

   private void previewBackdrop(FontRenderer var1, int var2, int var3, int var4, int var5) {
      int var6 = accentText();
      int var7 = Theme.sceneTint();
      float var8 = Math.min(1.0F, (float)var4 / var5 / 8.682927F);
      float var9 = Math.max(0.0F, Math.min(1.0F - var8, 0.32F - var8 / 2.0F));
      int[] var10 = new int[]{var7 | 0xFF000000, var7 | 0xFF000000};
      if (var7 == 0) {
         int[] var11 = Theme.edgeStops();
         var10 = new int[var11.length];

         for (int var12 = 0; var12 < var11.length; var12++) {
            var10[var12] = var11[var12] | 0xFF000000;
         }
      }

      Draw.picture(
         Draw.picture(S.d("NwbvsrUIiyo7s8A9oti6SJPL+hsvVBiZnYOYaMiw9H0yArmYyaneiMZeQ82/NIER2NMYy29KRBIdcQ==", 533637598)),
         var2,
         var3,
         var4,
         var5,
         10.0F,
         var9,
         0.0F,
         var9 + var8,
         1.0F,
         var10
      );
      Draw.roundVertical(var2, var3, var4, var5, 10.0F, 1610612736, 134217728);
      Draw.roundOutline(var2, var3, var4, var5, 10.0F, 1.0F, 520093695, null);
      Draw.icon(S.d("/sDjXeRn", 1147466570), var2 + 12, var3 + 9, 11.0F, var6);
      var1.func_175065_a(S.d("tkhuwqUoIlGBekU0deU=", -526864251), var2 + 28, var3 + 9, -1, false);
   }

   private void drawModelPreview(FontRenderer var1, Tab.Module var2, int var3, int var4, int var5, int var6, int var7) {
      short var8 = 150;
      this.previewBackdrop(var1, var3, var4, var5, var8);
      if (this.field_146297_k.field_71439_g != null) {
         this.modelBox = new int[]{var3, var4, var5, var8};
         String var9 = S.d("YlAu09FWKfeL/Hck59+S0Ia07A05gGNJ", -35870280);
         this.field_146289_q.func_175063_a(var9, var3 + var5 - 10 - this.field_146289_q.func_78256_a(var9), var4 + 10, Theme.TEXT_DIM);
         float var10 = this.ease(S.d("G0gs1k8YPxDeDv1JVlZoXA==", 473601383), modelYaw, 0.06F);
         float var11 = this.ease(S.d("709Tg5rCWMJkDCQVIswYb5v3", 475322360), 52.0F, 0.06F);
         int var12 = var3 + var5 / 2;
         int var13 = var4 + var8 - 12;
         Recovered_1c.previewing = var2.name;

         try {
            this.drawModel(var12, var13, var11, var10, this.field_146297_k.field_71439_g);
         } finally {
            Recovered_1c.previewing = null;
         }

         GlStateManager.func_179086_m(256);
         GlStateManager.func_179140_f();
         GlStateManager.func_179147_l();
         GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   private void drawModel(int var1, int var2, float var3, float var4, EntityLivingBase var5) {
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.func_179126_j();
      GlStateManager.func_179142_g();
      GlStateManager.func_179094_E();
      GlStateManager.func_179109_b(var1, var2, 50.0F);
      GlStateManager.func_179152_a(-var3, var3, var3);
      GlStateManager.func_179114_b(180.0F, 0.0F, 0.0F, 1.0F);
      float var6 = var5.field_70761_aq;
      float var7 = var5.field_70177_z;
      float var8 = var5.field_70125_A;
      float var9 = var5.field_70758_at;
      float var10 = var5.field_70759_as;
      GlStateManager.func_179114_b(135.0F, 0.0F, 1.0F, 0.0F);
      RenderHelper.func_74519_b();
      GlStateManager.func_179114_b(-135.0F, 0.0F, 1.0F, 0.0F);
      GlStateManager.func_179114_b(var4, 0.0F, 1.0F, 0.0F);
      var5.field_70761_aq = 0.0F;
      var5.field_70177_z = 0.0F;
      var5.field_70125_A = 0.0F;
      var5.field_70759_as = 0.0F;
      var5.field_70758_at = 0.0F;
      RenderManager var11 = this.field_146297_k.func_175598_ae();
      var11.func_178631_a(180.0F);
      var11.func_178633_a(false);
      var11.func_147940_a(var5, 0.0, 0.0, 0.0, 0.0F, 1.0F);
      var11.func_178633_a(true);
      var5.field_70761_aq = var6;
      var5.field_70177_z = var7;
      var5.field_70125_A = var8;
      var5.field_70758_at = var9;
      var5.field_70759_as = var10;
      GlStateManager.func_179121_F();
      RenderHelper.func_74518_a();
      GlStateManager.func_179101_C();
      GlStateManager.func_179138_g(OpenGlHelper.field_77476_b);
      GlStateManager.func_179090_x();
      GlStateManager.func_179138_g(OpenGlHelper.field_77478_a);
   }

   private void drawNickPreview(FontRenderer var1, int var2, int var3, int var4, int var5, int var6) {
      short var7 = 150;
      this.previewBackdrop(var1, var2, var3, var4, var7);
      if (this.field_146297_k.field_71439_g != null) {
         this.modelBox = new int[]{var2, var3, var4, var7};
         String var8 = S.d("rilLKaczaUQ301r4JbhRNuvPeE8SZ+Yx", -1604787701);
         this.field_146289_q.func_175063_a(var8, var2 + var4 - 10 - this.field_146289_q.func_78256_a(var8), var3 + 10, Theme.TEXT_DIM);
         float var9 = this.ease(S.d("9viugXwb8WwGGOX30BoQWA==", -1294756396), modelYaw, 0.06F);
         float var10 = this.ease(S.d("XlmfigiMrBzizQ3GwV1h37F0", -1906669560), 52.0F, 0.06F);
         int var11 = var2 + var4 / 2;
         int var12 = var3 + var7 - 12;
         Recovered_1n.previewing = true;

         try {
            this.drawModel(var11, var12, var10, var9, this.field_146297_k.field_71439_g);
         } finally {
            Recovered_1n.previewing = false;
         }

         GlStateManager.func_179086_m(256);
         GlStateManager.func_179140_f();
         GlStateManager.func_179147_l();
         GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   private static BlockScene scene(float[] var0, int var1, int var2, int var3, int var4, float var5) {
      float var6 = var5 * BlockScene.fit(var0, var3 - 24, var4 - var2);
      return BlockScene.centred(var1 + var3 / 2.0F, (var2 + var4) / 2.0F, var6, var0);
   }

   private void drawBedPreview(FontRenderer var1, int var2, int var3, int var4) {
      short var5 = 190;
      this.previewBackdrop(var1, var2, var3, var4, var5);
      s var6 = Snowy.instance.getBedESP();
      boolean var7 = var6.panelProp().getBoolean();
      float[] var8 = new float[]{0.0F, 2.0F, 0.0F, var7 ? 1.15F : 0.5625F, 0.0F, 1.0F};
      BlockScene var9 = scene(var8, var2, var3 + (var7 ? 58 : 24), var4, var3 + var5 - 12, var7 ? 0.8F : 0.62F);
      var9.begin();
      var9.bed();
      var6.drawSampleBox();
      var9.end();
      if (var7) {
         float[] var10 = var9.project(1.0F, 1.15F, 0.5F);
         var6.drawPreviewPanel(this.field_146297_k, var10[0], var10[1]);
      }

      GlStateManager.func_179147_l();
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
   }

   private void drawDefenderPreview(FontRenderer var1, int var2, int var3, int var4) {
      short var5 = 200;
      this.previewBackdrop(var1, var2, var3, var4, var5);
      Recovered_26 var6 = Snowy.instance.getBedDefender();
      Object[][] var7 = var6.previewPattern();
      List var8 = var6.previewOrder();
      float var9 = 0.0F;
      float var10 = 2.0F;
      float var11 = 1.0F;
      float var12 = 0.0F;
      float var13 = 1.0F;

      for (Object[] var17 : var7) {
         int var18 = (Integer)var17[1];
         int var19 = (Integer)var17[2];
         int var20 = (Integer)var17[3];
         var9 = Math.min(var9, var20);
         var10 = Math.max(var10, var20 + 1);
         var11 = Math.max(var11, var19 + 1);
         var12 = Math.min(var12, var18);
         var13 = Math.max(var13, var18 + 1);
      }

      BlockScene var30 = scene(new float[]{var9, var10, 0.0F, var11, var12, var13}, var2, var3 + 24, var4, var3 + var5 - 10, 0.95F);
      var30.begin();
      var30.bed();
      long var31 = 150L;
      long var32 = var31 * var8.size() + 200L;
      long var33 = System.currentTimeMillis() % (var32 + 1400L);
      ArrayList var21 = new ArrayList();

      for (int var22 = 0; var22 < var8.size(); var22++) {
         long var23 = var33 - var22 * var31;
         if (var23 < 0L) {
            break;
         }

         float var25 = Math.min(1.0F, 0.55F + 0.45F * (float)var23 / 140.0F);
         Object[] var26 = var7[(Integer)var8.get(var22)];
         int var27 = (Integer)var26[1];
         int var28 = (Integer)var26[2];
         int var29 = (Integer)var26[3];
         if (S.d("O9XPO90tBHMLRRzh8by4vJpLktt5tZe0qSE=", 321510349).equals(var26[0])) {
            var21.add(new int[]{var29, var28, var27, Math.round(var25 * 1000.0F)});
         } else {
            var30.block(previewState((String)var26[0]), var29, var28, var27, var25);
         }
      }

      for (Object item : var21) {
         int[] var35 = (int[])item;
         var30.block(previewState(S.d("pc2mp5FZlXHOTb7fWggq0SpJrnw28q+X7VU=", -1696651316)), var35[0], var35[1], var35[2], var35[3] / 1000.0F);
      }

      var30.end();
   }

   private static IBlockState previewState(String var0) {
      if (S.d("m746eDw+JxY=", 535537248).equals(var0)) {
         return Blocks.field_150325_L.func_176223_P();
      } else if (S.d("pHVdSRdI4rsBr9OD", 313657644).equals(var0)) {
         return Blocks.field_150344_f.func_176223_P();
      } else {
         return S.d("JdXms1TD2oZhtVUDNRQFuGZq/cyhjdO6wv4=", 1943193630).equals(var0)
            ? Blocks.field_150399_cn.func_176223_P().func_177226_a(BlockStainedGlass.field_176547_a, EnumDyeColor.LIGHT_BLUE)
            : Blocks.field_150377_bs.func_176223_P();
      }
   }

   private void drawPreview(FontRenderer var1, FontRenderer var2, HudMovable var3, int var4, int var5, int var6) {
      byte var7 = 92;
      this.previewBackdrop(var2, var4, var5, var6, var7);
      int[] var8 = var3.previewSize(var1);
      float var9 = Math.min(1.0F, Math.min((var6 - 24.0F) / Math.max(1, var8[0]), (var7 - 30.0F) / Math.max(1, var8[1])));
      GlStateManager.func_179094_E();
      GlStateManager.func_179109_b(var4 + var6 - 12 - var8[0] * var9, var5 + 24 + (var7 - 30 - var8[1] * var9) / 2.0F, 0.0F);
      GlStateManager.func_179152_a(var9, var9, 1.0F);
      var3.drawPreview(var1, 0, 0);
      GlStateManager.func_179121_F();
      GlStateManager.func_179147_l();
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
   }

   private int scrollOf(Tab.Module var1) {
      Integer var2 = scrolls.get(var1.name);
      int var3 = Math.max(0, this.contentHeight(var1) - this.contentH);
      int var4 = var2 == null ? 0 : Math.max(0, Math.min(var2, var3));
      scrolls.put(var1.name, var4);
      return var4;
   }

   private Setting drawContent(FontRenderer var1, FontRenderer var2, Tab.Module var3, int var4, int var5) {
      this.heads.clear();
      if (var3.stacked) {
         for (Tab.Section var7 : var3.sections) {
            var7.openness = this.ease(S.d("oNxHR71d+8b7xg==", -323768380) + var3.name + S.d("z9I=", 85475350) + var7.title, var7.open ? 1.0F : 0.0F, 0.06F);
         }
      }

      float var25 = this.ease(S.d("92oXr8jpbtIgiWPw66E=", 1608472679) + var3.name, this.scrollOf(var3), 0.07F);
      int var26 = Math.round(this.contentY - var25);
      this.clip(this.panelX + 1, this.panelY + 1, this.panelW - 2, this.panelH - 2);
      this.drawModuleCard(var1, var2, var3, this.contentX, var26, var4, var5);
      Setting var8 = null;
      boolean var9 = Setting.inside(var4, var5, this.contentX, this.contentY, this.contentW, this.contentH);
      int var10 = accentText();
      List var11 = this.cards(var3, var26 + 34 + 8);
      float var12 = this.pageScale;
      int[] var13 = Theme.guiStops();

      for (Object item : var11) {
         ModernGui.Card var15 = (ModernGui.Card)item;
         if (var15.stack) {
            Setting var29 = this.drawStackedCard(var1, var2, var15, var9, var4, var5, var12, var10);
            var8 = var29 != null ? var29 : var8;
         } else {
            Draw.glow(var15.x, var15.y + 1.5F, var15.w, var15.h, 10.0F, 6.0F, 939524096, null);
            Draw.roundVertical(var15.x, var15.y, var15.w, var15.h, 10.0F, 738197504, 1174405120);
            Draw.roundVertical(var15.x, var15.y, var15.w, var15.h * 0.5F, 10.0F, 285212671, 16777215);
            Draw.roundOutline(var15.x, var15.y, var15.w, var15.h, 10.0F, 1.0F, 318767103, null);
            String var16 = var15.section.title != null
               ? var15.section.title
               : (var11.size() > 1 ? S.d("s1WGUFXC4VzLteyrUgY=", 829729834) : S.d("Ha8jyduCu2P03RyIZ1gsjA==", -339877330));
            Draw.softCircle(var15.x + 16, var15.y + 12, 10.0F, 603979776 | var10 & 16777215);
            Draw.icon(
               var3.config
                  ? (var15.section == var3.sections.get(0) ? S.d("HGifLx7s5te6sM6yK3g=", 740465474) : S.d("GOltCRlTlIg=", 1422785774))
                  : Draw.sectionIcon(var15.section.title),
               var15.x + 11,
               var15.y + 7,
               10.0F,
               var10
            );
            var2.func_175065_a(var16, var15.x + 26, var15.y + 8, var10, false);
            int var17 = var15.y + 24;

            for (Setting var19 : var15.shown) {
               int var20 = var15.x + 14;
               int var21 = var15.w - 26;
               int var22 = Math.round(var19.modernHeight(Math.round(var21 / var12)) * var12);
               boolean var23 = var9 && Setting.inside(var4, var5, var15.x + 6, var17, var15.w - 12, var22);
               float var24 = this.ease(S.d("+aTKc1Tfxok=", 918825342) + System.identityHashCode(var19), var23 ? 1.0F : 0.0F, 0.04F);
               if (var24 > 0.01F) {
                  Draw.round(var15.x + 6, var17, var15.w - 12, var22, 6.0F, Math.round(28.0F * var24) << 24 | 16777215);
               }

               if (var23) {
                  var8 = var19;
               }

               GlStateManager.func_179094_E();
               GlStateManager.func_179109_b(var20, var17, 0.0F);
               GlStateManager.func_179152_a(var12, var12, 1.0F);
               var19.drawModern(
                  var1, 0, 0, Math.round(var21 / var12), var9 ? Math.round((var4 - var20) / var12) : -1000, var9 ? Math.round((var5 - var17) / var12) : -1000
               );
               GlStateManager.func_179121_F();
               this.rows.put(var19, new int[]{var20, var17, var21, var22, var15.x});
               this.rowScale = var12;
               var17 += var22 + 4;
            }
         }
      }

      HudMovable var27 = hudOf(var3);
      int var28 = this.cardsBottom(var3, var26 + 34 + 8) + 8;
      if (var27 != null) {
         this.drawPreview(var1, var2, var27, this.contentX, var28, this.contentW);
      } else if (wornOnModel(var3)) {
         this.drawModelPreview(var2, var3, this.contentX, var28, this.contentW, var4, var5);
      } else if (S.d("Qc1ijw595+PlITbbAN6vNztWSoc=", 1327218710).equals(var3.name)) {
         this.drawNickPreview(var2, this.contentX, var28, this.contentW, var4, var5);
      } else if (S.d("YAG6ceXdUGgdTvYy", 1724252364).equals(var3.name)) {
         this.drawBedPreview(var2, this.contentX, var28, this.contentW);
      } else if (S.d("RyFOD2qJXCz58l7tbvHsCpgTuhe7Rh14", 1094604873).equals(var3.name)) {
         this.drawDefenderPreview(var2, this.contentX, var28, this.contentW);
      }

      this.unclip();
      int var30 = this.contentHeight(var3);
      if (var30 > this.contentH) {
         boolean var31 = System.currentTimeMillis() - this.lastScrolled < 900L
            || Setting.inside(var4, var5, this.panelX, this.panelY, this.panelW, this.panelH);
         float var32 = this.ease(S.d("D+vz1Fd1", 1803330202), var31 ? 1.0F : 0.0F, 0.12F);
         if (var32 > 0.01F) {
            float var33 = Math.max(18.0F, (float)(this.contentH * this.contentH) / var30);
            float var34 = this.contentY + (this.contentH - var33) * var25 / Math.max(1.0F, var30 - this.contentH);
            Draw.roundGradient(this.contentX + this.contentW + 6, var34, 2.5F, var33, 1.25F, var13, Math.round(176.0F * var32));
         }
      }

      return var8;
   }

   private void drawModuleCard(FontRenderer var1, FontRenderer var2, Tab.Module var3, int var4, int var5, int var6, int var7) {
      int var8 = this.contentW;
      byte var9 = 34;
      int[] var10 = Theme.guiStops();
      int[] var11 = Theme.edgeStops();
      Draw.round(var4, var5, var8, var9, 11.0F, 1073741824);
      Draw.roundGradient(var4, var5, var8, var9, 11.0F, var11, 22);
      Draw.roundVertical(var4, var5, var8, var9, 11.0F, 318767103, 16777215);
      Draw.roundOutline(var4, var5, var8, var9, 11.0F, 1.0F, 452984831, null);
      boolean var12 = var3.getter != null && var3.getter.get();
      int var13 = var10[0] | 0xFF000000;
      int var14 = var4 + var8 - 10;
      int var15 = var5 + var9 / 2;
      if (var3.getter != null) {
         String var16 = var12 ? S.d("+sK3KVhzdac6oK85AtI=", -839379155) : S.d("Vnzxr1ia4D1sBW24CR/hFQ==", 1105482613);
         int var17 = var1.func_78256_a(var16) + 26 + 22;
         int var18 = var14 - var17;
         int var19 = var15 - 11;
         float var20 = this.ease(S.d("1gv4Zv4/WuSWXLahqGQ=", -383307706) + var3.name, var12 ? 1.0F : 0.0F, 0.053F);
         Draw.round(var18, var19, var17, 22.0F, 11.0F, 1207959552);
         Draw.roundOutline(var18, var19, var17, 22.0F, 11.0F, 1.0F, 587202559, null);
         if (var20 > 0.01F) {
            Draw.roundOutline(var18, var19, var17, 22.0F, 11.0F, 1.0F, Math.round(64.0F * var20) << 24 | 16777215, var10);
         }

         var1.func_175063_a(var16, var18 + 10, var19 + 7, Gradient.mix(Theme.TEXT_DIM | 0xFF000000, -1, var20));
         this.moduleKnob = Setting.ModernSwitch.draw(var18 + var17 - 6 - 26.0F, var19 + 4, var12, var3 == this.knobFor ? this.moduleKnob : -1.0F);
         this.knobFor = var3;
         this.switchBox = new int[]{var18, var19, var17, 22};
         var14 = var18 - 8;
      } else {
         this.switchBox = null;
      }

      if (false && var3.bind != null) {
         String var26 = var3.bind.chipText();
         int var30 = Math.max(40, var1.func_78256_a(var26) + 16);
         var14 -= var30;
         Setting.modernField(var14, var15 - 9, var30, 18.0F, var3.bind.isListening(), Setting.inside(var6, var7, var14, var15 - 9, var30, 18));
         if (var3.bind.isListening()) {
            float var34 = 0.5F + 0.5F * (float)Math.sin(System.currentTimeMillis() / 160.0);
            Draw.glow(var14, var15 - 9, var30, 18.0F, 5.0F, 5.0F, Math.round(80.0F * var34) << 24 | 16777215, var10);
         }

         var1.func_175063_a(var26, var14 + (var30 - var1.func_78256_a(var26)) / 2.0F, var15 - 4, var3.bind.isListening() ? Theme.ACCENT_TEXT : Theme.TEXT);
         this.bindBox = new int[]{var14, var15 - 9, var30, 18};
         var14 -= 8;
      } else {
         this.bindBox = null;
      }

      if (!var3.config && var3.getter != null) {
         var14 -= 14;
         boolean var27 = ClickGui.isFavorite(var3.name);
         boolean var31 = Setting.inside(var6, var7, var14 - 3, var15 - 8, 18, 16);
         float var35 = this.ease(S.d("GzSYH1+AobYvCIiI", -1949749292) + var3.name, var31 ? 1.0F : 0.0F, 0.04F);
         int var38 = var27 ? var13 : Gradient.mix(Draw.fade(Theme.TEXT_DIM | 0xFF000000, 0.6F), -1, var35 * 0.5F);
         Draw.icon(var27 ? S.d("v8NQjSyteV71EAJMrT7CF1Ur", -1653629220) : S.d("SoMAmKEqR0Uadg==", -1633457824), var14, var15 - 5, 12.0F, var38);
         this.heartBox = new int[]{var14 - 3, var15 - 8, 18, 16};
         var14 -= 8;
      } else {
         this.heartBox = null;
      }

      if (var3.listed != null) {
         var14 -= 14;
         boolean var28 = var3.listed.getBoolean();
         boolean var32 = Setting.inside(var6, var7, var14 - 3, var15 - 8, 18, 16);
         float var36 = this.ease(S.d("T0qdXQB/", 307323952), var32 ? 1.0F : 0.0F, 0.04F);
         int var39 = var28 ? -1 : Gradient.mix(Draw.fade(Theme.TEXT_DIM | 0xFF000000, 0.6F), -1, var36 * 0.5F);
         Draw.icon(S.d("gJmNPgTI", 2085453436), var14, var15 - 5, 12.0F, var39);
         if (!var28) {
            Draw.line(var14, var15 + 6, var14 + 12, var15 - 6, 1.2F, Theme.TEXT_DIM);
         }

         this.eyeBox = new int[]{var14 - 3, var15 - 8, 18, 16};
         var14 -= 8;
      } else {
         this.eyeBox = null;
      }

      int var29 = var4 + 12;
      int var33 = var14 - var29;
      float var37 = 1.0F;
      String var40 = Setting.fit(var2, var3.name, Math.round(var33 / var37));
      float var41 = (var2 instanceof SmoothFont ? ((SmoothFont)var2).exactWidth(var40) : var2.func_78256_a(var40)) * var37;
      float var21 = 9.0F * var37;
      float var22 = var5 + (var9 - var21) / 2.0F - 1.0F;
      GlStateManager.func_179094_E();
      GlStateManager.func_179109_b(var29, var22, 0.0F);
      GlStateManager.func_179152_a(var37, var37, 1.0F);
      var2.func_175065_a(var40, 0.0F, 0.0F, -1, false);
      GlStateManager.func_179121_F();
      this.descBox = new int[]{var29, Math.round(var22) - 2, Math.round(Math.max(var41, 24.0F)), Math.round(var21) + 5};
      this.descOf = var3;
   }

   private static List<String> wrap(FontRenderer var0, String var1, int var2) {
      ArrayList var3 = new ArrayList();
      StringBuilder var4 = new StringBuilder();

      for (String var8 : var1.split(S.d("4Ek=", 503468699))) {
         String var9 = var4.length() == 0 ? var8 : var4 + S.d("9Yw=", -2142766636) + var8;
         if (var4.length() > 0 && var0.func_78256_a(var9) > var2) {
            var3.add(var4.toString());
            var4 = new StringBuilder(var8);
         } else {
            var4 = new StringBuilder(var9);
         }
      }

      if (var4.length() > 0) {
         var3.add(var4.toString());
      }

      return var3;
   }

   private List<String> dropFiltered() {
      ArrayList var1 = new ArrayList();
      String var2 = this.dropQuery.trim().toLowerCase(Locale.ROOT);

      for (String var6 : this.dropdown.options()) {
         if (var2.isEmpty() || this.dropdown.shown(var6).toLowerCase(Locale.ROOT).contains(var2) || var6.toLowerCase(Locale.ROOT).contains(var2)) {
            var1.add(var6);
         }
      }

      return var1;
   }

   boolean typing() {
      return this.searchFocused || this.dropdown != null && (this.dropSearchable() || this.dropCycle);
   }

   private boolean dropSearchable() {
      return this.dropdown.options().length > 8;
   }

   private void drawDropdown(FontRenderer var1, int var2, int var3) {
      List var4 = this.dropFiltered();
      this.dropShown = var4;
      boolean var5 = !this.dropCycle && this.dropSearchable();
      Property var6 = this.dropCycle ? Snowy.instance.getBinds().cycleOptions(this.dropdown.property()) : null;
      this.dropKeyChip = null;
      boolean var7 = S.d("yNQ3R7MPexmMOQ==", 81609025).equals(this.dropdown.property().getName());
      int var8 = 0;

      for (String var12 : this.dropdown.options()) {
         var8 = Math.max(var8, var1.func_78256_a(this.dropdown.shown(var12)) + 30 + (var7 ? 27 : 0) + (this.dropCycle ? 15 : 0));
      }

      if (this.dropCycle) {
         Property var34 = Snowy.instance.getBinds().cycleKey(this.dropdown.property());
         var8 = Math.max(var8, var1.func_78256_a(S.d("xZGJvWSJ0ztq6ymmKl37V1aRnbyc/w==", 1069219392) + Setting.Bind.keyName(var34.getInt())) + 30);
      }

      float var35 = this.dropBox[0];
      float var37 = Math.max(this.dropBox[2], var8);
      int var38 = Math.max(1, Math.min(8, var5 ? 8 : var4.size()));
      float var39 = var38 * 18;
      float var13 = !var5 && !this.dropCycle ? 0.0F : 21.0F;
      float var14 = var13 + var39 + 6.0F;
      float var15 = this.dropBox[1] + this.dropBox[3] + 3.0F;
      if (var15 + var14 > this.wy + this.wh - 4) {
         var15 = Math.max(this.wy + 4, this.dropBox[1] - var14 - 3.0F);
      }

      var35 = Math.max(this.wx + 4, Math.min(var35, this.wx + this.ww - 4 - var37));
      float var16 = this.ease(S.d("0NWCnAv56oo=", 51355010), 1.0F, 0.045F);
      float var17 = Math.max(6.0F, var14 * var16);
      int[] var18 = Theme.guiStops();
      Draw.glow(var35, var15, var37, var17, 7.0F, 10.0F, Math.round(128.0F * var16) << 24, null);
      Draw.glow(var35, var15, var37, var17, 7.0F, 4.0F, Math.round(34.0F * var16) << 24 | 16777215, var18);
      Draw.round(var35, var15, var37, var17, 7.0F, Theme.TOOLTIP_BG & 16777215 | -201326592);
      Draw.roundGradient(var35, var15, var37, var17, 7.0F, var18, 16);
      Draw.roundOutline(var35, var15, var37, var17, 7.0F, 1.0F, 1224736767, var18);
      this.scissor(var35, var15, var37, var17);
      int var19 = var18[0] | 0xFF000000;
      if (var5) {
         float var20 = var35 + 4.0F;
         float var21 = var15 + 4.0F;
         float var22 = var37 - 8.0F;
         Draw.round(var20, var21, var22, 16.0F, 5.0F, 1342177280);
         Draw.roundOutline(var20, var21, var22, 16.0F, 5.0F, 1.0F, this.dropQuery.isEmpty() ? 620756991 : -1862270977, this.dropQuery.isEmpty() ? null : var18);
         Draw.icon(S.d("lI4j3NqJ2x07uoU1", -273996992), var20 + 6.0F, var21 + 4.0F, 8.0F, Theme.TEXT_DIM);
         String var23 = this.dropQuery.isEmpty()
            ? S.d("4N83ryRfQ8nRe2tSoO2W/avfEklcHf3N6WWZPA==", -26989996)
            : this.dropQuery + (System.currentTimeMillis() / 500L % 2L == 0L ? S.d("vwM=", -356450094) : "");
         var1.func_175063_a(Setting.fit(var1, var23, (int)var22 - 24), var20 + 18.0F, var21 + 4.0F, this.dropQuery.isEmpty() ? Theme.TEXT_DIM : Theme.TEXT);
      } else if (this.dropCycle) {
         Property var40 = Snowy.instance.getBinds().cycleKey(this.dropdown.property());
         float var42 = var35 + 4.0F;
         float var44 = var15 + 4.0F;
         var1.func_175063_a(S.d("9Evzjb8BdZpEgC6vPk33MzcbYWo=", 1337010975), var42 + 2.0F, var44 + 4.0F, Theme.TEXT_DIM);
         String var46 = this.dropAwaitKey ? S.d("d3s1IkkmVc79+t7lLTtSUq9nmMdd5A==", -1754018434) : Setting.Bind.keyName(var40.getInt());
         int var24 = var1.func_78256_a(S.d("KEdC6n/wEaNyCkmNXEDWV1VJZUU=", -748648738)) + 8;
         int var25 = var1.func_78256_a(var46) + 12;
         float var26 = var42 + var24;
         Draw.round(var26, var44, var25, 16.0F, 5.0F, this.dropAwaitKey ? 1073741824 | var19 & 16777215 : 1342177280);
         Draw.roundOutline(var26, var44, var25, 16.0F, 5.0F, 1.0F, this.dropAwaitKey ? -1056964609 : -2130706433, this.dropAwaitKey ? var18 : null);
         var1.func_175063_a(var46, var26 + 6.0F, var44 + 4.0F, this.dropAwaitKey ? Theme.ACCENT : Theme.TEXT);
         this.dropKeyChip = new float[]{var26, var44, var25, 16.0F};
      }

      float var41 = var15 + 3.0F + var13;
      int var43 = Math.max(0, var4.size() * 18 - (int)var39);
      this.dropScroll = Math.max(0, Math.min(this.dropScroll, var43));
      float var45 = this.ease(S.d("aiOdzvYKkULVHgKQP1+0voWxRZI=", -1628655673), this.dropScroll, 0.07F);
      this.scissor(var35, var41, var37, Math.min(var39, Math.max(0.0F, var15 + var17 - var41)));

      for (int var47 = 0; var47 < var4.size(); var47++) {
         float var49 = var41 + var47 * 18 - var45;
         if (!(var49 + 18.0F < var41) && !(var49 > var41 + var39)) {
            boolean var51 = ((String)var4.get(var47)).equals(this.dropdown.value());
            boolean var52 = var2 >= var35 && var2 < var35 + var37 && var3 >= Math.max(var49, var41) && var3 < Math.min(var49 + 18.0F, var41 + var39);
            if (var52) {
               this.dropHover = (String)var4.get(var47);
            }

            float var27 = this.ease(S.d("s0q8Jmj598c=", -986615414) + (String)var4.get(var47), var52 ? 1.0F : 0.0F, 0.04F);
            if (var51) {
               Draw.roundGradient(var35 + 3.0F, var49, var37 - 9.0F, 18.0F, 5.0F, var18, 48);
            }

            if (var27 > 0.01F) {
               Draw.round(var35 + 3.0F, var49, var37 - 9.0F, 18.0F, 5.0F, Math.round(30.0F * var27) << 24 | 16777215);
            }

            float var28 = var35 + 10.0F;
            if (this.dropCycle) {
               boolean var29 = this.cycleIncludes(var6, (String)var4.get(var47));
               float var30 = 9.0F;
               float var31 = var35 + 9.0F;
               float var32 = var49 + 4.5F;
               Draw.round(var31, var32, var30, var30, 3.0F, var29 ? -2147483648 | var19 & 16777215 : 1073741824);
               Draw.roundOutline(var31, var32, var30, var30, 3.0F, 1.0F, var29 ? -1056964609 : 1358954495, var29 ? var18 : null);
               if (var29) {
                  Draw.icon(S.d("8ygNrSbJ4bg=", -284332964), var31 + 1.5F, var32 + 1.5F, Math.round(var30 - 3.0F), -1);
               }

               var28 = var31 + var30 + 7.0F;
            } else if (var7) {
               float var53 = 20.0F;
               float var54 = 9.0F;
               float var55 = var35 + 9.0F;
               float var56 = var49 + 4.5F;
               int[] var33 = Theme.previewStops((String)var4.get(var47));
               Draw.roundGradient(var55, var56, var53, var54, 3.0F, var33, 255, var55, var56, var55 + var53, var56);
               Draw.roundOutline(var55, var56, var53, var54, 3.0F, 1.0F, var51 ? -1593835521 : 1627389951, null);
               var28 = var55 + var53 + 7.0F;
            }

            var1.func_175063_a(this.dropdown.shown((String)var4.get(var47)), var28, var49 + 5.0F, var51 ? -1 : Gradient.mix(Theme.TEXT | 0xFF000000, -1, var27));
            if (var51) {
               Draw.icon(S.d("y/PggAKz7qE=", -1229902561), var35 + var37 - 20.0F, var49 + 5.0F, 8.0F, var19);
            }
         }
      }

      if (var4.isEmpty()) {
         var1.func_175063_a(S.d("0XwNBc9E5dxb1C2hErPlOA==", -1896350526), var35 + 10.0F, var41 + 5.0F, Theme.TEXT_DIM);
      }

      GL11.glDisable(3089);
      if (var43 > 0) {
         float var48 = Math.max(12.0F, var39 * var39 / (var4.size() * 18));
         float var50 = var41 + (var39 - var48) * var45 / var43;
         Draw.roundGradient(var35 + var37 - 4.5F, var50, 2.0F, var48, 1.0F, var18, 176);
      }

      this.dropList = new float[]{var35, var15, var37, var14};
      this.dropOptions = new float[]{var41, var39, var45};
   }

   private void openDropdown(Setting.Mode var1) {
      this.dropdown = var1;
      this.dropCycle = false;
      this.dropAwaitKey = false;
      this.dropKeyChip = null;
      this.dropQuery = "";
      this.dropList = null;
      this.dropOptions = null;
      this.snap(S.d("3OvMuJ5GBWo=", 1033390263), 0.0F);
      String[] var2 = var1.options();
      int var3 = 0;

      for (int var4 = 0; var4 < var2.length; var4++) {
         if (var2[var4].equals(var1.value())) {
            var3 = var4;
         }
      }

      this.dropScroll = Math.max(0, (var3 - 4) * 18);
      this.snap(S.d("WiLVlKwYP1vMAtLaiMwb47gGRNs=", 1911154263), this.dropScroll);
   }

   private boolean cycleIncludes(Property var1, String var2) {
      if (var1 == null) {
         return true;
      }

      String[] var3 = var1.getStringList();
      if (var3.length == 0) {
         return true;
      }

      for (String var7 : var3) {
         if (var7.equals(var2)) {
            return true;
         }
      }

      return false;
   }

   private void toggleCycleOption(Setting.Mode var1, String var2) {
      Property var3 = Snowy.instance.getBinds().cycleOptions(var1.property());
      String[] var4 = var1.options();
      String[] var5 = var3.getStringList();
      LinkedHashSet var6 = new LinkedHashSet();
      if (var5.length == 0) {
         for (String var10 : var4) {
            var6.add(var10);
         }
      } else {
         for (String var21 : var4) {
            for (String var14 : var5) {
               if (var21.equals(var14)) {
                  var6.add(var21);
               }
            }
         }
      }

      if (var6.contains(var2)) {
         var6.remove(var2);
      } else {
         var6.add(var2);
      }

      if (!var6.isEmpty() && var6.size() != var4.length) {
         ArrayList<String> var16 = new ArrayList<>();

         for (String var23 : var4) {
            if (var6.contains(var23)) {
               var16.add(var23);
            }
         }

         var3.set(var16.toArray(new String[0]));
      } else {
         var3.set(new String[0]);
      }

      ClickGui.markDirty();
   }

   private void setCycleKey(int var1) {
      Snowy.instance.getBinds().cycleKey(this.dropdown.property()).set(var1);
      ClickGui.markDirty();
      this.dropAwaitKey = false;
   }

   private void drawTooltip(FontRenderer var1, Setting var2, int var3, int var4) {
      boolean var5 = this.descBox != null
         && this.descOf != null
         && Setting.inside(var3, var4, this.descBox[0], this.descBox[1], this.descBox[2], this.descBox[3]);
      String var6 = Setting.hoverHint;
      String var7 = this.resetHover != null
         ? S.d("vvCy9nBxx6xrKyItWP6BaW619vBvDxV3muouxoQoESs=", -1431520365)
         : (var6 != null ? var6 : (var5 ? this.descOf.description : (var2 == null ? "" : var2.tooltip())));
      Object var8 = this.resetHover != null
         ? this.resetHover.label + S.d("L7FXy19tdeiiPVak", -1789595695)
         : (var6 != null ? var6 : (var5 ? this.descOf : var2));
      if (var8 == null ? this.hovered != null : !var8.equals(this.hoveredKey)) {
         this.hoveredKey = var8;
         this.hovered = var2;
         this.hoveredSince = System.currentTimeMillis();
         this.snap(S.d("J0S9G23h", -375839989), 0.0F);
      }

      boolean var9 = var8 != null && !var7.isEmpty() && System.currentTimeMillis() - this.hoveredSince >= (this.resetHover == null && var6 == null ? 500 : 250);
      float var10 = this.ease(S.d("0aZcXhi9", -2060147799), var9 ? 1.0F : 0.0F, 0.05F);
      if (!(var10 < 0.01F) && !var7.isEmpty()) {
         List var11 = var1.func_78271_c(var7, 220);
         int var12 = 0;

         for (Object item : var11) {
            String var14 = (String)item;
            var12 = Math.max(var12, var1.func_78256_a(var14));
         }

         int var19 = var11.size() * 10;
         int var20 = var3 + 12;
         float var15 = var4 + 12 + (1.0F - var10) * 4.0F;
         if (var20 + var12 + 10 > this.uiW) {
            var20 = var3 - var12 - 16;
         }

         if (var15 + var19 + 10.0F > this.uiH) {
            var15 = this.uiH - var19 - 10;
         }

         int[] var16 = Theme.guiStops();
         Draw.glow(var20 - 7, var15 - 6.0F, var12 + 14, var19 + 11, 7.0F, 8.0F, Math.round(112.0F * var10) << 24, null);
         Draw.round(var20 - 7, var15 - 6.0F, var12 + 14, var19 + 11, 7.0F, Math.round(240.0F * var10) << 24 | Theme.TOOLTIP_BG & 16777215);
         Draw.roundOutline(var20 - 7, var15 - 6.0F, var12 + 14, var19 + 11, 7.0F, 1.0F, Math.round(128.0F * var10) << 24 | 16777215, var16);
         int var17 = Math.max(8, Math.round(255.0F * var10));

         for (int var18 = 0; var18 < var11.size(); var18++) {
            var1.func_175063_a((String)var11.get(var18), var20, var15 + var18 * 10, var17 << 24 | Theme.TEXT & 16777215);
         }
      }
   }

   protected void func_73864_a(int var1, int var2, int var3) throws IOException {
      for (Tab var5 : this.tabs()) {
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
         int var14 = this.ui(var1);
         int var15 = this.ui(var2);
         if (ColorPicker.active() != null) {
            if (ColorPicker.active().inside(var14, var15)) {
               ColorPicker.active().mouseClicked(var14, var15, var3);
            } else {
               ColorPicker.close();
            }
         } else if (this.dropdown == null) {
            for (Tab var19 : this.tabs()) {
               for (Setting var9 : var19.allSettings()) {
                  var9.unfocus();
               }
            }

            this.searchFocused = false;
            if (Setting.inside(var14, var15, this.searchBox[0], this.searchBox[1], this.searchBox[2], this.searchBox[3])) {
               this.searchFocused = true;
               if (var3 == 1) {
                  this.search = "";
               }
            } else if (Setting.inside(var14, var15, this.closeBox[0], this.closeBox[1], this.closeBox[2], this.closeBox[3])) {
               this.field_146297_k.func_147108_a(null);
            } else {
               int[][] var17 = this.categoryBoxes();

               for (int var20 = 0; var20 < var17.length; var20++) {
                  if (Setting.inside(var14, var15, var17[var20][0], this.wy + 36, var17[var20][1], 24)) {
                     this.switchTab(var20);
                     return;
                  }
               }

               if (Setting.inside(var14, var15, this.sideX, this.sideY, 172, this.sideH)) {
                  float var22 = this.anims.containsKey(S.d("VHPLDAy9h7B6uMfbDAiIB7GIX8M=", 2106365359))
                     ? this.anims.get(S.d("LWbkhdYiAVPkOfY+SkCDDkmcJas=", -625674218))[0]
                     : sidebarScroll;
                  int var26 = (int)Math.floor((var15 - (this.sideY + 5 - var22)) / 30.0F);
                  List var29 = this.listed();
                  if (var26 >= 0 && var26 < var29.size()) {
                     Tab.Module var31 = (Tab.Module)var29.get(var26);
                     if (var3 == 2 && var31.setter != null) { GuiOpener.INSTANCE.open(new ModuleBindMenu(this, var31.name, var31.bind == null ? null : var31.bind.property())); return; }
                     boolean var32 = var14 >= this.sideX + 172 - 24;
                     if (var31.getter != null && (var3 == 1 || var3 == 0 && var32)) {
                        var31.setter.set(!var31.getter.get());
                        ClickGui.markDirty();
                        ClickGui.persist();
                     } else if (var3 == 0) {
                        this.choose(var31);
                     }
                  }
               } else {
                  Tab.Module var21 = this.module();
                  if (var21 != null && Setting.inside(var14, var15, this.contentX, this.contentY, this.contentW, this.contentH)) {
                     if (var3 == 2 && var21.setter != null) { GuiOpener.INSTANCE.open(new ModuleBindMenu(this, var21.name, var21.bind == null ? null : var21.bind.property())); return; }
                     if (this.modelBox != null
                        && (wornOnModel(var21) || S.d("6u4lgihHYISUONQ0UNisupnoBtc=", 1507048241).equals(var21.name))
                        && var3 == 0
                        && Setting.inside(var14, var15, this.modelBox[0], this.modelBox[1], this.modelBox[2], this.modelBox[3])) {
                        this.turningModel = true;
                        this.turnFromX = var14;
                     } else if (this.switchBox != null
                        && Setting.inside(var14, var15, this.switchBox[0], this.switchBox[1], this.switchBox[2], this.switchBox[3])
                        && var3 == 0) {
                        var21.setter.set(!var21.getter.get());
                        ClickGui.markDirty();
                        ClickGui.persist();
                     } else if (this.bindBox != null && Setting.inside(var14, var15, this.bindBox[0], this.bindBox[1], this.bindBox[2], this.bindBox[3])) {
                        var21.bind.mouseClicked(0, 0, 0, var14, var15, var3);
                     } else if (this.heartBox != null
                        && Setting.inside(var14, var15, this.heartBox[0], this.heartBox[1], this.heartBox[2], this.heartBox[3])
                        && var3 == 0) {
                        ClickGui.toggleFavorite(var21.name);
                     } else if (this.eyeBox != null
                        && Setting.inside(var14, var15, this.eyeBox[0], this.eyeBox[1], this.eyeBox[2], this.eyeBox[3])
                        && var3 == 0) {
                        var21.listed.set(!var21.listed.getBoolean());
                        ClickGui.markDirty();
                     } else {
                        for (Entry var27 : this.rows.entrySet()) {
                           int[] var10 = (int[])var27.getValue();
                           Setting var11 = (Setting)var27.getKey();
                           if (Setting.inside(var14, var15, var10[0] - 6, var10[1], var10[2] + 12, var10[3])) {
                              float var12 = this.rowScale;
                              if (!(var11 instanceof Setting.Mode)) {
                                 if (var11.clickModern(
                                    0, 0, Math.round(var10[2] / var12), Math.round((var14 - var10[0]) / var12), Math.round((var15 - var10[1]) / var12), var3
                                 )) {
                                    this.active = var11;
                                    this.activeX = var10[0];
                                    this.activeW = var10[2];
                                    this.activeScale = var12;
                                    this.dragScale = this.uiScale;
                                 }

                                 return;
                              }

                              if (var3 == 0 || var3 == 1) {
                                 float[] var13 = ((Setting.Mode)var11).box;
                                 this.dropBox = new float[]{var10[0] + var13[0] * var12, var10[1] + var13[1] * var12, var13[2] * var12, var13[3] * var12};
                                 this.openDropdown((Setting.Mode)var11);
                                 this.dropCycle = var3 == 1;
                              }

                              return;
                           }
                        }

                        for (Entry var28 : this.heads.entrySet()) {
                           int[] var30 = (int[])var28.getValue();
                           if (var3 == 0 && Setting.inside(var14, var15, var30[0], var30[1], var30[2], var30[3])) {
                              ((Tab.Section)var28.getKey()).open = !((Tab.Section)var28.getKey()).open;
                              return;
                           }
                        }
                     }
                  }
               }
            }
         } else if (this.dropCycle && this.dropAwaitKey) {
            if (var3 != 0) {
               this.setCycleKey(-100 + var3);
            } else {
               this.dropAwaitKey = false;
            }
         } else {
            boolean var18 = this.dropList != null
               && var14 >= this.dropList[0]
               && var14 < this.dropList[0] + this.dropList[2]
               && var15 >= this.dropList[1]
               && var15 < this.dropList[1] + this.dropList[3];
            if (this.dropCycle
               && this.dropKeyChip != null
               && Setting.inside(var14, var15, (int)this.dropKeyChip[0], (int)this.dropKeyChip[1], (int)this.dropKeyChip[2], (int)this.dropKeyChip[3])) {
               this.dropAwaitKey = true;
            } else if (var18 && this.dropOptions != null) {
               if (var15 >= this.dropOptions[0] && var15 < this.dropOptions[0] + this.dropOptions[1]) {
                  int var23 = (int)Math.floor((var15 - this.dropOptions[0] + this.dropOptions[2]) / 18.0F);
                  if (var23 >= 0 && var23 < this.dropShown.size()) {
                     if (this.dropCycle) {
                        this.toggleCycleOption(this.dropdown, this.dropShown.get(var23));
                     } else {
                        this.dropdown.choose(this.dropShown.get(var23));
                        ClickGui.markDirty();
                        this.dropdown = null;
                     }
                  }
               }
            } else {
               this.dropdown = null;
            }
         }
      }
   }

   private void switchTab(int var1) {
      selectedTab = Math.max(0, Math.min(var1, this.tabs().size() - 1));
      this.search = "";
      sidebarScroll = 0;
      this.moduleShownAt = System.nanoTime();
      this.dropdown = null;
   }

   protected void func_146273_a(int var1, int var2, int var3, long var4) {
      if (this.turningModel) {
         int var6 = this.ui(var1);
         modelYaw = modelYaw + (var6 - this.turnFromX) * 1.6F;
         this.turnFromX = var6;
      } else {
         if (this.active != null) {
            this.active.dragModern(0, Math.round(this.activeW / this.activeScale), Math.round((var1 / this.dragScale - this.activeX) / this.activeScale));
         }
      }
   }

   protected void func_146286_b(int var1, int var2, int var3) {
      this.turningModel = false;
      this.releaseDrag();
      ClickGui.persist();
      super.func_146286_b(var1, var2, var3);
   }

   private void releaseDrag() {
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
         int var4 = var1 > 0 ? -30 : 30;
         if (this.dropdown != null) {
            if (this.dropList != null && Setting.inside(var2, var3, (int)this.dropList[0], (int)this.dropList[1], (int)this.dropList[2], (int)this.dropList[3])
               )
             {
               this.dropScroll += var1 > 0 ? -36 : 36;
               return;
            }

            this.dropdown = null;
         }

         this.lastScrolled = System.currentTimeMillis();
         Tab.Module var5 = this.module();
         if (Setting.inside(var2, var3, this.sideX, this.sideY, 172, this.sideH)) {
            sidebarScroll += var4;
         } else {
            Tab.Module var6 = this.module();
            if (var6 != null) {
               Integer var7 = scrolls.get(var6.name);
               scrolls.put(var6.name, (var7 == null ? 0 : var7) + var4);
               this.dropdown = null;
            }
         }
      }
   }

   private void moveChoice(int var1) {
      List var2 = this.listed();
      if (!var2.isEmpty()) {
         int var3 = Math.max(0, var2.indexOf(this.module()));
         int var4 = Math.max(0, Math.min(var2.size() - 1, var3 + var1));
         this.choose((Tab.Module)var2.get(var4));
         int var5 = 5 + var4 * 30;
         int var6 = var5 + 30;
         if (var5 < sidebarScroll) {
            sidebarScroll = var5 - 5;
         } else if (var6 > sidebarScroll + this.sideH - 8) {
            sidebarScroll = var6 - this.sideH + 8;
         }
      }
   }

   protected void func_73869_a(char var1, int var2) throws IOException {
      if (ColorPicker.active() != null) {
         if (ColorPicker.active().keyTyped(var1, var2)) {
            return;
         }

         if (var2 == 1) {
            ColorPicker.close();
            return;
         }
      }

      if (this.dropdown != null) {
         if (this.dropCycle && this.dropAwaitKey) {
            if (var2 == 211) {
               this.setCycleKey(0);
            } else if (var2 != 0 && var2 != 1) {
               this.setCycleKey(var2);
            } else {
               this.dropAwaitKey = false;
            }

            return;
         }

         if (var2 == 1) {
            if (!this.dropQuery.isEmpty()) {
               this.dropQuery = "";
            } else {
               this.dropdown = null;
            }

            return;
         }

         if (!this.dropCycle && this.dropSearchable()) {
            if (var2 == 28) {
               List var8 = this.dropFiltered();
               if (!var8.isEmpty()) {
                  this.dropdown.choose((String)var8.get(0));
                  ClickGui.markDirty();
               }

               this.dropdown = null;
            } else if (var2 == 14) {
               this.dropQuery = !func_146271_m() && !this.dropQuery.isEmpty() ? this.dropQuery.substring(0, this.dropQuery.length() - 1) : "";
               this.dropScroll = 0;
            } else if (ChatAllowedCharacters.func_71566_a(var1) && this.dropQuery.length() < 24) {
               this.dropQuery = this.dropQuery + var1;
               this.dropScroll = 0;
            }

            return;
         }

         if (this.dropCycle) {
            return;
         }
      }

      for (Tab var4 : this.tabs()) {
         for (Setting var6 : var4.allSettings()) {
            if (var6.isFocused() && var6.keyTyped(var1, var2)) {
               return;
            }
         }
      }

      if (func_146271_m() && var2 == 33) {
         this.searchFocused = true;
      } else if (this.searchFocused) {
         if (var2 == 1) {
            if (this.search.isEmpty()) {
               this.searchFocused = false;
            } else {
               this.search = "";
            }
         } else if (var2 == 28 || var2 == 208) {
            this.searchFocused = false;
         } else if (var2 == 14) {
            this.search = !func_146271_m() && !this.search.isEmpty() ? this.search.substring(0, this.search.length() - 1) : "";
         } else if (ChatAllowedCharacters.func_71566_a(var1) && this.search.length() < 32) {
            this.search = this.search + var1;
         }

         sidebarScroll = 0;
      } else {
         int var7 = Snowy.instance.getBinds().clickGui().getInt();
         if (var2 != 0 && var2 == var7) {
            Binds.swallowNextGuiKey();
            this.field_146297_k.func_147108_a(null);
         } else if (var2 == 200 || var2 == 208) {
            this.moveChoice(var2 == 200 ? -1 : 1);
         } else if ((var2 == 203 || var2 == 205) && this.query().isEmpty()) {
            int var10 = this.tabs().size();
            this.switchTab((selectedTab + (var2 == 203 ? var10 - 1 : 1)) % var10);
         } else if (var2 == 28) {
            Tab.Module var9 = this.module();
            if (var9 != null && var9.getter != null) {
               var9.setter.set(!var9.getter.get());
               ClickGui.markDirty();
               ClickGui.persist();
            }
         } else if (var2 == 1 && !this.search.isEmpty()) {
            this.search = "";
         } else if (var2 != 1 && ChatAllowedCharacters.func_71566_a(var1) && var1 != ' ') {
            this.searchFocused = true;
            this.search = this.search + var1;
            sidebarScroll = 0;
         } else {
            super.func_73869_a(var1, var2);
         }
      }
   }

   private static final class Card {
      final Tab.Section section;
      final List<Setting> shown = new ArrayList<>();
      int x;
      int y;
      int w;
      int h;
      boolean wide;
      Setting.Toggle toggle;
      final List<int[]> at = new ArrayList<>();
      final List<Object[]> subs = new ArrayList<>();
      boolean stack;

      Card(Tab.Section var1) {
         this.section = var1;
      }
   }
}
