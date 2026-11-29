package com.snowy.gui;

import com.snowy.Snowy;
import com.snowy.config.Property;
import com.snowy.util.font.SmoothFont;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

/** The ClickGUI mockup translated into the game's GUI, using live modules and profiles. */
final class DropdownGui extends GuiScreen {
   private static final int WIDTH = 66;
   private static final int STEP = WIDTH + 2;
   private static final int GROUP_WIDTH = STEP * 5 + WIDTH;
   private static final int HEADER = 11;
   private static final int ROW = 11;
   private static final int RED = 0xFF777777;
   private static final int VALUE = 0xFFC4C4C4;
   private static final String[] BED_GROUPS = {"Overview", "Alerts", "HUD", "Quick Buy", "Other"};
   private static final String[] CATEGORIES = {"Combat", "Player", "Movement", "Render", "Exploits"};
   private static final String[] REFERENCE_ORDER = {
      "Kill Aura,Velocity,Anti Bot,Auto Block,Criticals,More Knockback,Lag Break,Back Track,Hit Select,Displacement,Auto Heal,No Click Delay,Anti Fireball,Builder,Teams Detection,Reach,Hitboxes,Regen,Knockback Delay,Auto Clicker,Target Strafe,TP Aura",
      "Anti Cheat,Inventory,Anti Debuff,Game Speed,No Rotate,Blink,Block Swap,No Fall,Fast Use,Fast Place,Drop Confirm,Breaker,Auto Potion,Anti Aim,Spammer,Kill Event,Ghost Hand,Seasonal Simulator,Pixel Party,Guess The Build,Anti AFK,No Chat Close,Auto Hypixel,Zombies,Voice Chat",
      "Inventory Move,Pearl Assist,No Slowdown,Scaffold,Flight,Speed,Sprint,Step,Terrain,Long Jump,Jesus,Safe Walk,Movement Fix,Double Jump,Stasis,No Jump Delay,Anti Void",
      "Block Overlay,Atmosphere,Indicators,Crosshair,Hurtcam,Streamer,Item Animations,Freecam,ESP,HUD,X-Ray,Damage Particles,Skeleton,Block Places,Chams,Third Person,Motion Blur,Trails,Tweaks,Bed Plates,Item Physics,More Particles,Trajectories,True Sight,Barrier Reveal",
      "Player Detect,Chat Filter,Phase,Join Claim,Disabler,Murder Mystery,Anti Spleef,Client Spoofer,Plugin Scanner,Creative Tabs,Incognito"
   };
   private static FontRenderer font;
   private static FontRenderer boldFont;
   private static FontRenderer iconFont;
   private final List<Panel> panels = new ArrayList<>();
   private final List<Hit> hits = new ArrayList<>();
   private final Set<String> expanded = new HashSet<>();
   private final Map<String, Integer> scroll = new HashMap<>();
   private final Map<String, Float> smoothScroll = new HashMap<>();
   private final Map<String, Float> hoverFade = new HashMap<>();
   private final Set<String> closed = new HashSet<>();
   private String search = "";
   private boolean searchFocus;
   private boolean naming;
   private boolean configurationTools;
   private int bedGroup;
   private int bedItem;
   private final DropdownGui parent;
   private int editorGroup, editorSection, editorNavScroll, editorSettingScroll;
   private Setting editorDragging;

   DropdownGui() { this.parent = null; }
   private DropdownGui(DropdownGui parent) { this.parent = parent; }
   private Panel draggingPanel;
   private int grabX, grabY;
   private String newName = "";
   private String activeProfile = "";
   private String message = "";
   private Setting dragging;
   private int dragX;
   private float scale;
   private int screenW;
   private int screenH;
   private float frameDelta;
   private long lastFrameNanos;

   private static java.awt.Font adjustFont(String name, int style) {
      try (java.io.InputStream stream = DropdownGui.class.getResourceAsStream("/assets/rice/font/" + name)) {
         if (stream != null) return java.awt.Font.createFont(java.awt.Font.TRUETYPE_FONT, stream).deriveFont(style, 12.0F);
      } catch (Exception ignored) { }
      return new java.awt.Font("Tahoma", style, 12);
   }
   private static FontRenderer font() {
      if (font == null) font = new SmoothFont(SmoothFont.sized(adjustFont("Tahoma.ttf", java.awt.Font.PLAIN)));
      return font;
   }
   private static FontRenderer boldFont() {
      if (boldFont == null) boldFont = new SmoothFont(SmoothFont.sized(adjustFont("TahomaBD.otf", java.awt.Font.PLAIN)));
      return boldFont;
   }
   private static FontRenderer iconFont() {
      if (iconFont == null) iconFont = new SmoothFont(adjustFont("AdjustIcons.ttf", java.awt.Font.PLAIN).deriveFont(48.0F));
      return iconFont;
   }

   public void func_73866_w_() {
      Keyboard.enableRepeatEvents(true);
      this.rebuild();
      this.activeProfile = Snowy.instance.getProfiles().lastLoaded();
      if (this.activeProfile == null) this.activeProfile = "";
   }

   public void func_146281_b() {
      Keyboard.enableRepeatEvents(false);
      if (this.dragging != null) this.dragging.mouseReleased();
      ClickGui.persist();
   }

   public boolean func_73868_f() { return false; }

   private static boolean clientModule(String name) {
      String key = name.toLowerCase(Locale.ROOT).replace(" ", "");
      return key.equals("clickgui") || key.equals("uninject") || key.equals("managescripts")
         || key.equals("ricechat") || key.equals("tabstats") || key.equals("serverrotation")
         || key.equals("notifications");
   }

   private void rebuild() {
      this.panels.clear();
      Map<String, Tab.Module> modules = new HashMap<>();
      for (Tab tab : ClickGui.allTabs()) for (Tab.Module module : tab.modules)
         if (!module.config) modules.put(module.name.toLowerCase(Locale.ROOT), module);
      Set<String> usedNames = new HashSet<>();
      for (int i = 0; i < CATEGORIES.length; i++) {
         Panel panel = new Panel(CATEGORIES[i]);
         for (String name : REFERENCE_ORDER[i].split(",")) {
            Tab.Module module = modules.get(name.toLowerCase(Locale.ROOT));
            if (module != null && !clientModule(module.name) && usedNames.add(module.name.toLowerCase(Locale.ROOT))) panel.modules.add(module);
         }
         this.panels.add(panel);
      }
      this.panels.add(new Panel("Configuration"));
      for (Tab tab : ClickGui.allTabs()) for (Tab.Module module : tab.modules) {
         String key = module.name.toLowerCase(Locale.ROOT);
         if (module.config || module != modules.get(key) || !usedNames.add(key)) continue;
         String title = tab.title.toLowerCase(Locale.ROOT);
         int index = clientModule(module.name) ? 5 : title.equals("combat") ? 0 : title.equals("player") ? 1
            : title.equals("movement") ? 2 : title.equals("render") || title.equals("cosmetics") ? 3 : 4;
         this.panels.get(index).modules.add(module);
      }
      for (Panel panel : this.panels)
         panel.modules.sort((first, second) -> first.name.compareToIgnoreCase(second.name));
   }

   private int x(int mouse) { return Math.round(mouse / this.scale); }
   private Tab.Module editorBedModule() {
      for (Panel panel : this.panels)
         for (Tab.Module module : panel.modules)
            if (bedWars(module)) return module;
      return null;
   }

   private List<Tab.Section> editorSections(Tab.Module module) {
      List<Tab.Section> result = new ArrayList<>();
      if (module != null) for (Tab.Section section : module.sections)
         if (section != module.bedBrowse && bedSectionGroup(section) == this.editorGroup) result.add(section);
      return result;
   }

   private int[] editorBox() {
      int width = Math.min(850, this.screenW - 32);
      int height = Math.min(500, this.screenH - 24);
      return new int[]{(this.screenW - width) / 2, (this.screenH - height) / 2, width, height};
   }

   private int editorNavWidth(int width) { return Math.min(190, Math.max(156, width / 4)); }
   private int editorSectionY(int y) { return y + 309; }
   private int editorSectionH(int height) { return Math.max(0, height - 326); }
   private int editorRowHeight(Setting setting, int width) { return Math.max(42, setting.modernHeight(width) + 14); }

   private void drawBedEditor(int mx, int my) {
      int[] box = editorBox();
      int x = box[0], y = box[1], w = box[2], h = box[3];
      int navW = editorNavWidth(w), navX = x + 12;
      int contentX = x + navW + 32, contentW = w - navW - 48;
      int sectionY = editorSectionY(y), sectionH = editorSectionH(h);
      Tab.Module module = editorBedModule();
      boolean enabled = module != null && module.getter != null && module.getter.get();
      rectangle(0, 0, this.screenW, this.screenH, 0xE0000000);
      Draw.round(x - 7, y - 7, w + 14, h + 14, 17.0F, 0x77000000);
      Draw.round(x, y, w, h, 12.0F, 0xFF191D23);
      Draw.round(x + 12, y + 78, navW + 8, h - 90, 8.0F, 0xFF22272F);
      rectangle(x + navW + 25, y + 79, 1, h - 92, 0xFF343B46);
      fit("RICE  /  BED WARS", x + 23, y + 17, w - 200, 0xFF91B4F3, 0.73F);
      fit("Bed Wars settings", x + 23, y + 31, w - 205, 0xFFF5F7FB, 1.35F);
      fit("Configure alerts, overlays and quick buy", x + 23, y + 54, w - 205, 0xFF929DAC, 0.78F);
      Draw.round(x + w - 153, y + 27, 90, 30, 7.0F, enabled ? 0xFF294C42 : 0xFF343943);
      Draw.round(x + w - 145, y + 35, 14, 14, 7.0F, enabled ? 0xFF75D9A4 : 0xFF69717D);
      fit(enabled ? "Enabled" : "Disabled", x + w - 125, y + 37, 64, enabled ? 0xFFD5F6E2 : 0xFFC3C9D1, 0.78F);
      Draw.round(x + w - 54, y + 27, 38, 30, 7.0F, inside(mx, my, x + w - 54, y + 27, 38, 30) ? 0xFF475161 : 0xFF343B46);
      fit("X", x + w - 39, y + 37, 13, 0xFFE8EBF0, 0.9F);
      rectangle(x + 23, y + 75, w - 46, 1, 0xFF343B46);
      fit("CATEGORIES", navX + 14, y + 96, navW - 25, 0xFF8592A5, 0.72F);
      for (int i = 0; i < BED_GROUPS.length; i++) {
         int rowY = y + 113 + i * 33;
         boolean active = i == this.editorGroup;
         boolean hovered = inside(mx, my, navX + 6, rowY, navW - 4, 30);
         if (active || hovered) Draw.round(navX + 6, rowY, navW - 4, 30, 6.0F, active ? 0xFF32445D : 0xFF2B323C);
         if (active) Draw.round(navX + 6, rowY + 7, 3, 16, 1.5F, 0xFFA8C5FF);
         fit(BED_GROUPS[i], navX + 20, rowY + 10, navW - 38, active ? 0xFFF5F8FD : 0xFFB3BDCA, 0.85F);
      }
      rectangle(navX + 13, y + 287, navW - 18, 1, 0xFF3B424D);
      fit("SECTIONS", navX + 14, y + 296, navW - 25, 0xFF8592A5, 0.72F);
      if (module == null) {
         fit("Bed Wars settings are unavailable", contentX + 10, y + 110, contentW - 20, 0xFFB9C2CE, 0.85F);
         return;
      }
      List<Tab.Section> sections = editorSections(module);
      if (sections.isEmpty()) {
         fit("Nothing in this category yet", contentX + 10, y + 110, contentW - 20, 0xFFB9C2CE, 0.85F);
         return;
      }
      this.editorSection = Math.min(this.editorSection, sections.size() - 1);
      this.editorNavScroll = Math.min(this.editorNavScroll, Math.max(0, sections.size() * 29 - sectionH));
      if (sectionH > 0) {
         clip(navX + 6, sectionY, navW - 4, sectionH);
         for (int i = 0; i < sections.size(); i++) {
            int rowY = sectionY + i * 29 - this.editorNavScroll;
            if (rowY + 28 <= sectionY || rowY >= sectionY + sectionH) continue;
            boolean active = i == this.editorSection;
            boolean hovered = inside(mx, my, navX + 6, rowY, navW - 4, 27);
            if (active || hovered) Draw.round(navX + 6, rowY, navW - 4, 27, 5.0F, active ? 0xFF394453 : 0xFF2B323C);
            fit(sections.get(i).title == null ? "General" : sections.get(i).title, navX + 18, rowY + 9, navW - 31,
               active ? 0xFFF1F4FA : 0xFF9FAAB9, 0.78F);
         }
         GL11.glDisable(GL11.GL_SCISSOR_TEST);
      }
      Tab.Section selected = sections.get(this.editorSection);
      String title = selected.title == null ? "General" : selected.title;
      fit(BED_GROUPS[this.editorGroup] + "  /  " + title, contentX + 8, y + 96, contentW - 16, 0xFF91B4F3, 0.76F);
      fit(title, contentX + 8, y + 116, contentW - 16, 0xFFF5F7FB, 1.14F);
      rectangle(contentX + 8, y + 139, contentW - 16, 1, 0xFF343B46);
      int settingX = contentX + 4, settingW = contentW - 8, settingY = y + 151;
      int viewH = Math.max(0, h - 176), total = 0;
      for (Setting setting : selected.settings) if (setting.shown()) total += editorRowHeight(setting, settingW - 24);
      this.editorSettingScroll = Math.min(this.editorSettingScroll, Math.max(0, total - viewH));
      if (viewH > 0) {
         clip(contentX, settingY, contentW, viewH);
         int rowY = settingY - this.editorSettingScroll;
         for (Setting setting : selected.settings) if (setting.shown()) {
            int rowH = editorRowHeight(setting, settingW - 24);
            if (rowY + rowH > settingY && rowY < settingY + viewH) {
               if (inside(mx, my, settingX, rowY, settingW, rowH - 2))
                  Draw.round(settingX, rowY, settingW, rowH - 2, 5.0F, 0xFF242B35);
               rectangle(settingX + 10, rowY + rowH - 2, settingW - 20, 1, 0xFF2E3540);
               setting.drawModern(font(), settingX + 12, rowY + (rowH - setting.modernHeight(settingW - 24)) / 2,
                  settingW - 24, mx, my);
            }
            rowY += rowH;
         }
         GL11.glDisable(GL11.GL_SCISSOR_TEST);
      }
      fit("Scroll for more settings", contentX + 8, y + h - 20, contentW - 16, 0xFF738091, 0.7F);
   }

   private void clickBedEditor(int mx, int my, int button) {
      int[] box = editorBox();
      int x = box[0], y = box[1], w = box[2], h = box[3];
      if (button != 0) return;
      if (inside(mx, my, x + w - 54, y + 27, 38, 30)) { GuiOpener.INSTANCE.open(this.parent); return; }
      Tab.Module module = editorBedModule();
      if (module == null) return;
      if (inside(mx, my, x + w - 153, y + 27, 90, 30) && module.getter != null && module.setter != null) {
         module.setter.set(!module.getter.get()); ClickGui.persist(); return;
      }
      int navW = editorNavWidth(w), navX = x + 12;
      for (int i = 0; i < BED_GROUPS.length; i++) if (inside(mx, my, navX + 6, y + 113 + i * 33, navW - 4, 30)) {
         this.editorGroup = i; this.editorSection = 0; this.editorNavScroll = 0; this.editorSettingScroll = 0;
         return;
      }
      int sectionY = editorSectionY(y), sectionH = editorSectionH(h);
      List<Tab.Section> sections = editorSections(module);
      if (sectionH > 0 && inside(mx, my, navX + 6, sectionY, navW - 4, sectionH)) {
         int index = (my - sectionY + this.editorNavScroll) / 29;
         if (index >= 0 && index < sections.size()) { this.editorSection = index; this.editorSettingScroll = 0; }
         return;
      }
      if (sections.isEmpty()) return;
      Tab.Section selected = sections.get(Math.min(this.editorSection, sections.size() - 1));
      int contentX = x + navW + 32, contentW = w - navW - 48;
      int settingX = contentX + 4, settingW = contentW - 8, settingY = y + 151;
      int viewH = Math.max(0, h - 176);
      if (!inside(mx, my, contentX, settingY, contentW, viewH)) return;
      int rowY = settingY - this.editorSettingScroll;
      for (Setting setting : selected.settings) if (setting.shown()) {
         int rowH = editorRowHeight(setting, settingW - 24);
         if (inside(mx, my, settingX, rowY, settingW, rowH)) {
            int controlY = rowY + (rowH - setting.modernHeight(settingW - 24)) / 2;
            if (setting.clickModern(settingX + 12, controlY, settingW - 24, mx, my, button)) {
               this.editorDragging = setting; ClickGui.persist();
            }
            return;
         }
         rowY += rowH;
      }
   }

   private void scrollBedEditor(int mx, int my, int wheel) {
      int[] box = editorBox();
      int x = box[0], y = box[1], w = box[2], h = box[3];
      int navW = editorNavWidth(w), sectionY = editorSectionY(y), sectionH = editorSectionH(h);
      Tab.Module module = editorBedModule();
      if (module == null) return;
      if (sectionH > 0 && inside(mx, my, x + 18, sectionY, navW - 4, sectionH)) {
         int total = editorSections(module).size() * 29;
         this.editorNavScroll = Math.max(0, Math.min(Math.max(0, total - sectionH), this.editorNavScroll + (wheel > 0 ? -58 : 58)));
      } else if (inside(mx, my, x + navW + 32, y + 151, w - navW - 48, Math.max(0, h - 176))) {
         this.editorSettingScroll = Math.max(0, this.editorSettingScroll + (wheel > 0 ? -84 : 84));
      }
   }
   private void eye(float cx, float cy, boolean open, int color) {
      iconLabel(open ? "d" : "e", Math.round(cx - 4), Math.round(cy - 2), color, 0.68F);
   }
   private void iconLabel(String value, int x, int y, int color, float size) {
      GlStateManager.func_179094_E(); GlStateManager.func_179109_b(x, y, 0); GlStateManager.func_179152_a(size, size, 1);
      iconFont().func_175063_a(value, 0, 0, color);
      GlStateManager.func_179121_F();
   }
   private void rectangle(int x, int y, int w, int h, int color) { func_73734_a(x, y, x + w, y + h, color); }
   private void label(String value, int x, int y, int color, float size) {
      GlStateManager.func_179094_E();
      GlStateManager.func_179109_b(x, y, 0);
      GlStateManager.func_179152_a(size, size, 1);
      font().func_175063_a(value, 0, 0, color);
      GlStateManager.func_179121_F();
   }
   private void boldLabel(String value, int x, int y, int color, float size) {
      GlStateManager.func_179094_E(); GlStateManager.func_179109_b(x, y, 0); GlStateManager.func_179152_a(size, size, 1);
      boldFont().func_175063_a(value, 0, 0, color);
      GlStateManager.func_179121_F();
   }
   private int textWidth(String value, float size) { return Math.round(font().func_78256_a(value) * size); }
   private int boldWidth(String value, float size) { return Math.round(boldFont().func_78256_a(value) * size); }
   private void fit(String value, int x, int y, int available, int color, float size) {
      if (available <= 0) return;
      if (textWidth(value, size) > available) {
         while (!value.isEmpty() && textWidth(value + "…", size) > available) value = value.substring(0, value.length() - 1);
         value += "…";
      }
      label(value, x, y, color, size);
   }
   private void clip(int x, int y, int w, int h) {
      float factor = new ScaledResolution(this.field_146297_k).func_78325_e() * this.scale;
      GL11.glEnable(GL11.GL_SCISSOR_TEST);
      GL11.glScissor(Math.round(x * factor), Math.round(this.field_146297_k.field_71440_d - (y + h) * factor), Math.max(0, Math.round(w * factor)), Math.max(0, Math.round(h * factor)));
   }

   public void func_73863_a(int mouseX, int mouseY, float partial) {
      if (this.parent != null) {
         this.scale = Math.min(1.0F, Math.min(this.field_146294_l / 850.0F, this.field_146295_m / 500.0F));
         this.screenW = Math.round(this.field_146294_l / this.scale);
         this.screenH = Math.round(this.field_146295_m / this.scale);
         GL11.glPushMatrix();
         GL11.glScalef(this.scale, this.scale, 1.0F);
         this.drawBedEditor(x(mouseX), x(mouseY));
         GL11.glPopMatrix();
         return;
      }
      float factor = new ScaledResolution(this.field_146297_k).func_78325_e();
      float pixelScale = 2.25F * Snowy.instance.getGuiConfig().scalePercent() / 100.0F
         * Math.min(1.0F, this.field_146297_k.field_71443_c / 1861.0F);
      this.scale = Math.min(pixelScale / factor, (this.field_146294_l - 12.0F) / GROUP_WIDTH);
      this.screenW = Math.round(this.field_146294_l / this.scale);
      this.screenH = Math.round(this.field_146295_m / this.scale);
      long now = System.nanoTime();
      frameDelta = lastFrameNanos == 0 ? 0.016F : Math.min(0.05F, (now - lastFrameNanos) / 1.0E9F);
      lastFrameNanos = now;
      int left = Math.max(6, (this.screenW - GROUP_WIDTH) / 2);
      int[] slots = {0, 1, 2, 3, 4, 5};
      for (int i = 0; i < this.panels.size(); i++) {
         Panel panel = this.panels.get(i);
         if (!panel.moved) { panel.x = left + slots[i] * STEP; panel.y = Math.max(29, Math.round(screenH / 4.5F)); }
         else { panel.x = Math.max(0, Math.min(screenW - WIDTH, panel.x)); panel.y = Math.max(26, Math.min(screenH - HEADER, panel.y)); }
      }
      int mx = x(mouseX), my = x(mouseY);
      this.hits.clear();
      GlStateManager.func_179094_E();
      GlStateManager.func_179152_a(this.scale, this.scale, 1);
      rectangle(0, 0, screenW, screenH, searchFocus ? 0x50000000 : 0x2D000000);
      drawSearch(mx, my);
      for (Panel panel : this.panels) drawPanel(panel, mx, my);
      drawTooltip(mx, my);
      if (!message.isEmpty()) fit(message, 4, screenH - 11, screenW - 8, 0xFFFFFFFF, 0.8F);
      GlStateManager.func_179121_F();
      super.func_73863_a(mouseX, mouseY, partial);
   }

   private void scrollToMatches() { scroll.clear(); smoothScroll.clear(); }

   private float ease(String key, boolean active, float speed) {
      float current = hoverFade.getOrDefault(key, 0.0F);
      current += ((active ? 1.0F : 0.0F) - current) * Math.min(1.0F, frameDelta * speed);
      hoverFade.put(key, current);
      return current;
   }

   private int animatedScroll(Panel panel, int target) {
      float shown = smoothScroll.getOrDefault(panel.title, (float) target);
      shown += (target - shown) * Math.min(1.0F, frameDelta * 12.0F);
      smoothScroll.put(panel.title, shown);
      return Math.round(shown);
   }

   private void drawSearch(int mx, int my) {
      int sx = (screenW - 170) / 2;
      rectangle(sx, 13, 10, 10, 0xCC303030);
      rectangle(sx + 11, 13, 159, 10, searchFocus ? 0xDD3B3B3B : 0xAA303030);
      iconLabel("k", sx + 1, 16, 0xFFD2D2D2, 0.68F);
      if (search.isEmpty()) {
         label("Click to search...", sx + 13, 16, 0xFFB5B5B5, 0.72F);
      } else {
         fit(search + (searchFocus && System.currentTimeMillis() / 500 % 2 == 0 ? "|" : ""), sx + 13, 16, 155, 0xFFF2F2F2, 0.72F);
      }
      hits.add(new Hit(sx, 13, 170, 10, null, null, "search"));
      if (editorBedModule() != null) {
         int bx = Math.min(screenW - 70, sx + 174);
         rectangle(bx, 13, 66, 10, 0xDD454545);
         fit("Bed Wars", bx + 4, 15, 59, 0xFFFFFFFF, 0.72F);
         hits.add(new Hit(bx, 13, 66, 10, null, null, "bedEditor"));
      }
   }

   private void drawTooltip(int mx, int my) {
      Hit hovered = hit(mx, my);
      if (hovered == null) return;
      String value;
      if (hovered.kind.equals("module")) value = ((Tab.Module) hovered.target).name;
      else if (hovered.kind.equals("setting")) value = ((Setting) hovered.target).label;
      else if (hovered.kind.equals("section")) value = ((Tab.Section) hovered.target).title;
      else if (hovered.kind.equals("bedItem")) value = ((Tab.Section) hovered.target).title;
      else if (hovered.kind.equals("bedGroup")) value = "Click to switch Bed Wars category (right click for previous)";
      else if (hovered.kind.equals("profile")) value = hovered.target + "  ·  Click load / Shift save / Right delete";
      else return;
      if (hovered.kind.equals("module") && textWidth(value, 0.82F) <= WIDTH - 12) return;
      if (hovered.kind.equals("section") && (value == null || textWidth(value, 0.62F) <= WIDTH - 14)) return;
      if (hovered.kind.equals("setting") && textWidth(value, 0.7F) <= (hovered.target instanceof Setting.Toggle ? WIDTH - 15 : 37)) return;
      int width = textWidth(value, 0.75F) + 8;
      int tx = Math.max(1, Math.min(mx + 5, screenW - width - 2));
      int ty = Math.max(26, Math.min(my + 5, screenH - 13));
      Draw.round(tx, ty, width, 11, 1, 0xF0161616);
      fit(value, tx + 4, ty + 2, width - 8, 0xFFF2F2F2, 0.75F);
   }

   private boolean matches(Tab.Module module) {
      return search.isEmpty() || module.name.toLowerCase(Locale.ROOT).contains(search.toLowerCase(Locale.ROOT));
   }

   private boolean bedWars(Tab.Module module) { return "Bed Wars".equalsIgnoreCase(module.name); }

   private int bedSectionGroup(Tab.Section section) {
      String name = section.title == null ? "" : section.title;
      if (name.startsWith("Quick Buy -")) return 3;
      if (name.contains("Alert")) return 1;
      if (name.contains("HUD")) return 2;
      if (name.equals("Quick Buy") || name.equals("Quick Shop") || name.isEmpty()) return 0;
      return 4;
   }

   private int bedItemCount(Tab.Module module) {
      int count = 0;
      for (Tab.Section section : module.sections) if (bedSectionGroup(section) == 3) count++;
      return count;
   }

   private Tab.Section bedItem(Tab.Module module) {
      int count = bedItemCount(module), index = 0;
      if (count == 0) return null;
      for (Tab.Section section : module.sections)
         if (bedSectionGroup(section) == 3 && index++ == bedItem % count) return section;
      return null;
   }

   private boolean showBedSection(Tab.Module module, Tab.Section section) {
      if (!bedWars(module)) return true;
      return bedGroup == 3 ? section == bedItem(module) : bedSectionGroup(section) == bedGroup;
   }

   private void drawBedPicker(Panel panel, int y, String title, Object target, String kind) {
      rectangle(panel.x, y, WIDTH, 11, 0xCC292929);
      fit(title, panel.x + 4, y + 2, WIDTH - 14, 0xFFF1F1F1, 0.71F);
      label(">", panel.x + WIDTH - 9, y + 1, 0xFFBDBDBD, 0.75F);
      rowHit(panel, y, 11, target, kind);
   }

   private int settingHeight(Setting setting) {
      int base = setting instanceof Setting.Slider ? 14 : 9;
      String title = setting instanceof Setting.Bind ? "Keybind" : setting.label;
      int width = setting instanceof Setting.Toggle ? WIDTH - 15 : 37;
      return textWidth(title, 0.7F) > width ? base + 8 : base;
   }

   private int settingsHeight(Tab.Module module) {
      if (!expanded.contains(module.name)) return 0;
      int height = 1 + (bedWars(module) ? 11 + (bedGroup == 3 && bedItemCount(module) > 0 ? 11 : 0) : 0);
      for (Tab.Section section : module.sections) {
         if (!showBedSection(module, section)) continue;
         if (section.title != null) height += 9;
         if (section.open) for (Setting setting : section.settings)
            if (setting.shown()) height += settingHeight(setting);
      }
      return height;
   }

   private boolean visibleRow(Panel panel, int y, int height) {
      return y + height > panel.y + HEADER && y < panel.y + panel.height;
   }

   private void rowHit(Panel panel, int y, int height, Object target, String kind) {
      int top = Math.max(panel.y + HEADER, y), bottom = Math.min(panel.y + panel.height, y + height);
      if (bottom > top) hits.add(new Hit(panel.x, top, WIDTH, bottom - top, panel, target, kind));
   }

   private void drawPanel(Panel panel, int mx, int my) {
      int x = panel.x, top = panel.y;
      Draw.roundHorizontal(x, top, WIDTH, HEADER, 0, 0xFF424242, 0xFF292929);
      rectangle(x, top, WIDTH, 1, 0x64232323);
      int glow = Math.round(24.0F * ease("header|" + panel.title, inside(mx, my, x, top, WIDTH, HEADER), 9.0F));
      if (glow > 0) rectangle(x, top, WIDTH, HEADER, (glow << 24) | 0xFFFFFF);
      String title = panel.title;
      if (title.equals("Configuration")) {
         boldLabel(title, x + 2, top + 3, 0xFFFFFFFF, 0.64F);
         rectangle(x + WIDTH - 17, top + 1, 8, HEADER - 2, 0xAA242424);
         rectangle(x + WIDTH - 9, top + 1, 8, HEADER - 2, 0xAA242424);
         iconLabel("f", x + WIDTH - 17, top + 4, 0xFFE0E0E0, 0.64F);
         label("+", x + WIDTH - 8, top + 2, 0xFFFFFFFF, 0.8F);
      } else {
         float size = 0.72F;
         boldLabel(title, x + Math.max(1, (WIDTH - boldWidth(title, size)) / 2), top + 3, 0xFFFFFFFF, size);
      }
      hits.add(new Hit(x, top, WIDTH, HEADER, panel, null, "header"));
      if (title.equals("Configuration")) hits.add(new Hit(x + WIDTH - 17, top, 8, HEADER, panel, null, "tools"));
      if (title.equals("Configuration")) hits.add(new Hit(x + WIDTH - 9, top, 9, HEADER, panel, null, "add"));
      panel.height = HEADER;
      if (closed.contains(title)) return;
      if (title.equals("Configuration")) { drawProfiles(panel, mx, my); return; }
      int content = 0;
      for (Tab.Module module : panel.modules) if (matches(module)) content += ROW + settingsHeight(module);
      int room = Math.max(0, Math.min(Math.round(screenH / 1.75F) - HEADER, screenH - top - HEADER - 4));
      int viewport = Math.min(content, room);
      panel.height += viewport;
      panel.maxScroll = Math.max(0, content - viewport);
      int targetScroll = Math.min(scroll.getOrDefault(title, 0), panel.maxScroll);
      scroll.put(title, targetScroll);
      int scrollY = animatedScroll(panel, targetScroll);
      if (viewport <= 0) return;
      clip(x, top + HEADER, WIDTH, viewport);
      int y = top + HEADER - scrollY;
      for (Tab.Module module : panel.modules) {
         if (!matches(module)) continue;
         if (visibleRow(panel, y, ROW)) drawModule(panel, module, y, mx, my);
         y += ROW;
         if (expanded.contains(module.name)) y = drawSettings(panel, module, y, mx, my);
      }
      GL11.glDisable(GL11.GL_SCISSOR_TEST);
   }

   private void drawModule(Panel panel, Tab.Module module, int y, int mx, int my) {
      boolean on = module.getter == null || module.getter.get();
      boolean hovered = inside(mx, my, panel.x, y, WIDTH, ROW) && visibleRow(panel, y, ROW);
      rectangle(panel.x, y, WIDTH, ROW, 0xAA131313);
      int hoverAlpha = Math.round(69.0F * ease("module|" + panel.title + "|" + module.name, hovered, 14.0F));
      if (hoverAlpha > 0) rectangle(panel.x, y, WIDTH, ROW, (hoverAlpha << 24) | 0x353535);
      boolean hasSettings = !module.sections.isEmpty();
      int available = WIDTH - (hasSettings ? 11 : 5) - (module.listed != null && hovered ? 7 : 0);
      fit(module.name, panel.x + 2, y + 2, available, on ? 0xF8FFFFFF : 0xC8BEBEBE, 0.72F);
      if (module.listed != null && hovered) eye(panel.x + WIDTH - 12, y + 5, module.listed.getBoolean(), 0xFFDADADA);
      if (hasSettings) label(bedWars(module) ? ">" : expanded.contains(module.name) ? "−" : "+", panel.x + WIDTH - 6, y + 1, hovered ? 0xFFF8F8F8 : 0xFF9A9A9A, 0.84F);
      rowHit(panel, y, ROW, module, "module");
   }

   private int drawSettings(Panel panel, Tab.Module module, int y, int mx, int my) {
      if (bedWars(module)) {
         if (visibleRow(panel, y, 11)) drawBedPicker(panel, y, BED_GROUPS[bedGroup], module, "bedGroup");
         y += 11;
         if (bedGroup == 3) {
            Tab.Section item = bedItem(module);
            if (item != null) {
               String title = item.title.substring("Quick Buy -".length()).trim();
               if (visibleRow(panel, y, 11)) drawBedPicker(panel, y, title, item, "bedItem");
               y += 11;
            }
         }
      }
      for (Tab.Section section : module.sections) {
         if (!showBedSection(module, section)) continue;
         if (section.title != null) {
            if (visibleRow(panel, y, 9)) {
               rectangle(panel.x, y, WIDTH, 9, 0xAA101010);
               int titleWidth = textWidth(section.title, 0.62F);
               fit(section.title, panel.x + Math.max(3, (WIDTH - titleWidth) / 2), y + 1, WIDTH - 14, 0xFFD0D0D0, 0.62F);
               label(section.open ? "−" : "+", panel.x + WIDTH - 6, y, 0xFF999999, 0.72F);
               rowHit(panel, y, 9, section, "section");
            }
            y += 9;
         }
         if (section.open) for (Setting setting : section.settings) {
            if (!setting.shown()) continue;
            int height = settingHeight(setting);
            if (visibleRow(panel, y, height)) {
               drawSetting(panel, setting, y, height);
               rowHit(panel, y, height, setting, "setting");
            }
            y += height;
         }
      }
      return y + 1;
   }

   private void drawSetting(Panel panel, Setting setting, int y, int height) {
      int x = panel.x;
      rectangle(x, y, WIDTH, height, 0xAA101010);
      if (!(setting instanceof Setting.Toggle) && !(setting instanceof Setting.Slider) && !(setting instanceof Setting.Mode) && !(setting instanceof Setting.Bind)) {
         GlStateManager.func_179094_E(); GlStateManager.func_179109_b(x + 2, y + 1, 0); GlStateManager.func_179152_a(0.43F, 0.43F, 1);
         setting.draw(font(), 0, 0, 142, -1, -1);
         GlStateManager.func_179121_F();
         return;
      }
      String label = setting instanceof Setting.Bind ? "Keybind" : setting.label;
      int width = setting instanceof Setting.Toggle ? WIDTH - 15 : 37;
      if (textWidth(label, 0.7F) > width) {
         int split = label.lastIndexOf(' ');
         while (split > 0 && textWidth(label.substring(0, split), 0.7F) > width)
            split = label.lastIndexOf(' ', split - 1);
         if (split > 0) {
            fit(label.substring(0, split), x + 3, y + 1, width, 0xFFCECECE, 0.7F);
            fit(label.substring(split + 1), x + 3, y + 9, width, 0xFFCECECE, 0.7F);
         } else fit(label, x + 3, y + 1, width, 0xFFCECECE, 0.7F);
      } else fit(label, x + 3, y + 1, width, 0xFFCECECE, 0.7F);
      if (setting instanceof Setting.Toggle) {
         boolean on = ((Setting.Toggle)setting).on();
         rectangle(x + WIDTH - 9, y + 2, 6, 6, on ? RED : 0xFF777777);
         if (!on) rectangle(x + WIDTH - 8, y + 3, 4, 4, 0xFF171717);
      } else if (setting instanceof Setting.Slider && setting.property() != null) {
         Property prop = setting.property();
         fit(prop.getString(), x + 40, y + 1, 23, VALUE, 0.65F);
         rectangle(x + 3, y + height - 3, WIDTH - 6, 1, 0xFF666666);
         try {
            double min = Double.parseDouble(prop.getMinValue()), max = Double.parseDouble(prop.getMaxValue());
            int fill = (int)Math.round((WIDTH - 6) * (prop.getDouble() - min) / (max - min));
            rectangle(x + 3, y + height - 3, Math.max(0, Math.min(WIDTH - 6, fill)), 1, RED);
         } catch (RuntimeException ignored) { }
      } else if (setting instanceof Setting.Mode) {
         Setting.Mode mode = (Setting.Mode)setting;
         fit(mode.shown(mode.value()), x + 40, y + 1, 23, VALUE, 0.65F);
      } else if (setting instanceof Setting.Bind) {
         fit(((Setting.Bind)setting).chipText(), x + 40, y + 1, 23, VALUE, 0.65F);
      }
   }

   private void drawProfiles(Panel panel, int mx, int my) {
      List<String> names = new ArrayList<>();
      names.add("Default");
      for (String name : Snowy.instance.getProfiles().list()) if (!name.equalsIgnoreCase("Default")) names.add(name);
      int content = names.size() * ROW + (naming ? ROW : 0);
      if (configurationTools) {
         content += ROW;
         for (Tab.Module module : panel.modules) if (matches(module)) content += ROW + settingsHeight(module);
      }
      int room = Math.max(0, Math.min(Math.round(screenH / 1.75F) - HEADER, screenH - panel.y - HEADER - 4));
      int viewport = Math.min(content, room);
      panel.height = HEADER + viewport;
      panel.maxScroll = Math.max(0, content - viewport);
      int targetScroll = Math.min(scroll.getOrDefault(panel.title, 0), panel.maxScroll);
      scroll.put(panel.title, targetScroll);
      int scrollY = animatedScroll(panel, targetScroll);
      if (viewport <= 0) return;
      clip(panel.x, panel.y + HEADER, WIDTH, viewport);
      int y = panel.y + HEADER - scrollY;
      for (String name : names) {
         if (visibleRow(panel, y, ROW)) {
            boolean active = name.equalsIgnoreCase(activeProfile);
            rectangle(panel.x, y, WIDTH, ROW, 0xAA131313);
            fit(name, panel.x + 2, y + 2, WIDTH - 4, active ? 0xF8FFFFFF : 0xC8BEBEBE, 0.72F);
            rowHit(panel, y, ROW, name, "profile");
         }
         y += ROW;
      }
      if (naming) {
         if (visibleRow(panel, y, ROW)) {
            rectangle(panel.x, y, WIDTH, ROW, 0xCC171717);
            fit(newName.isEmpty() ? "New config..." : newName + "|", panel.x + 2, y + 2, WIDTH - 4, 0xFFDDDDDD, 0.75F);
            rowHit(panel, y, ROW, null, "name");
         }
         y += ROW;
      }
      if (configurationTools) {
         if (visibleRow(panel, y, ROW)) {
            rectangle(panel.x, y, WIDTH, ROW, 0xAA101010);
            fit("CLIENT", panel.x + 2, y + 2, WIDTH - 4, 0xFFD0D0D0, 0.68F);
         }
         y += ROW;
         for (Tab.Module module : panel.modules) {
            if (!matches(module)) continue;
            if (visibleRow(panel, y, ROW)) drawModule(panel, module, y, mx, my);
            y += ROW;
            if (expanded.contains(module.name)) y = drawSettings(panel, module, y, mx, my);
         }
      }
      GL11.glDisable(GL11.GL_SCISSOR_TEST);
   }

   private static boolean inside(int mx, int my, int x, int y, int w, int h) { return mx >= x && mx < x + w && my >= y && my < y + h; }
   private Hit hit(int mx, int my) {
      for (int i = hits.size() - 1; i >= 0; i--) if (hits.get(i).contains(mx, my)) return hits.get(i);
      return null;
   }

   protected void func_73864_a(int mouseX, int mouseY, int button) {
      if (this.parent != null) { this.clickBedEditor(x(mouseX), x(mouseY), button); return; }
      int mx = x(mouseX), my = x(mouseY);
      Hit hit = hit(mx, my);
      if (hit != null && hit.kind.equals("bedEditor")) { GuiOpener.INSTANCE.open(new DropdownGui(this)); return; }
      if (hit == null) { searchFocus = false; naming = false; return; }
      if (hit.kind.equals("search")) { searchFocus = true; naming = false; return; }
      searchFocus = false;
      if (hit.kind.equals("tools")) { configurationTools = !configurationTools; scroll.put("Configuration", 0); smoothScroll.remove("Configuration"); return; }
      if (hit.kind.equals("add")) { configurationTools = false; naming = !naming; newName = ""; scroll.put("Configuration", 0); smoothScroll.remove("Configuration"); return; }
      if (hit.kind.equals("header")) { if (button == 1) { if (!closed.remove(hit.panel.title)) closed.add(hit.panel.title); } else if (button == 0) { draggingPanel = hit.panel; grabX = mx - hit.panel.x; grabY = my - hit.panel.y; } return; }
      if (hit.kind.equals("name")) { naming = true; return; }
      if (hit.kind.equals("profile")) {
         String name = (String)hit.target;
         if (button == 1) {
            if (name.equalsIgnoreCase("Default")) {
               message = "Default is built in and cannot be deleted.";
               return;
            }
            this.field_146297_k.func_147108_a(new ConfirmConfigDelete(this, name, new Runnable() {
               @Override public void run() {
                  String result = Snowy.instance.getProfiles().delete(name);
                  message = result == null ? "Deleted config " + name : result;
                  if (name.equals(activeProfile) && result == null) activeProfile = "";
                  ClickGui.persist();
               }
            }));
            return;
         }
         final String selected = name;
         final boolean saving = Keyboard.isKeyDown(Keyboard.KEY_LSHIFT) || Keyboard.isKeyDown(Keyboard.KEY_RSHIFT);
         if (saving && selected.equalsIgnoreCase("Default")) {
            message = "Default cannot be overwritten.";
            return;
         }
         final Runnable apply = new Runnable() {
            @Override public void run() {
               message = saving ? Snowy.instance.getProfiles().save(selected) : Snowy.instance.getProfiles().load(selected);
               if (message == null) {
                  message = saving ? "Saved " + selected : "Loaded " + selected;
                  if (!saving) activeProfile = selected;
                  ClickGui.persist();
               }
            }
         };
         String current = Snowy.instance.getProfiles().lastLoaded();
         if (saving || current == null || !selected.equalsIgnoreCase(current)) {
            this.field_146297_k.func_147108_a(new ConfirmConfigChange(this, selected, saving, apply));
         } else {
            apply.run();
         }
         return;
      }
      if (hit.kind.equals("bedGroup")) {
         bedGroup = (bedGroup + (button == 1 ? BED_GROUPS.length - 1 : 1)) % BED_GROUPS.length;
         scroll.put(hit.panel.title, 0); smoothScroll.remove(hit.panel.title); return;
      }
      if (hit.kind.equals("bedItem")) {
         Tab.Module bed = (Tab.Module)hit.panel.modules.stream().filter(m -> bedWars(m)).findFirst().orElse(null);
         int count = bed == null ? 0 : bedItemCount(bed);
         if (count > 0) bedItem = (bedItem + (button == 1 ? count - 1 : 1)) % count;
         scroll.put(hit.panel.title, 0); smoothScroll.remove(hit.panel.title); return;
      }
      if (hit.kind.equals("section")) {
         Tab.Section section = (Tab.Section)hit.target;
         section.open = !section.open;
         ClickGui.persist();
         return;
      }
      if (hit.kind.equals("module")) {
         Tab.Module module = (Tab.Module)hit.target;
         if (button == 2 && module.setter != null) { GuiOpener.INSTANCE.open(new ModuleBindMenu(this, module.name, module.bind == null ? null : module.bind.property())); return; }
         if (bedWars(module)) { GuiOpener.INSTANCE.open(new DropdownGui(this)); return; }
         if (button == 1 || mx >= hit.x + WIDTH - 8) { if (module.bind != null || !module.sections.isEmpty()) { if (!expanded.remove(module.name)) expanded.add(module.name); } return; }
         if (module.listed != null && mx >= hit.x + WIDTH - 16) { module.listed.set(!module.listed.getBoolean()); ClickGui.markDirty(); return; }
         if (module.getter != null && module.setter != null) { module.setter.set(!module.getter.get()); ClickGui.markDirty(); ClickGui.persist(); }
         return;
      }
      if (hit.kind.equals("setting")) {
         Setting setting = (Setting)hit.target;
         if (setting instanceof Setting.Toggle) setting.mouseClicked(0, 0, WIDTH, mx - hit.x, my - hit.y, button);
         else if (setting instanceof Setting.Mode && button == 0) {
            Setting.Mode mode = (Setting.Mode)setting;
            String[] values = mode.options();
            for (int i = 0; i < values.length; i++) if (values[i].equals(mode.value())) { mode.choose(values[(i + 1) % values.length]); break; }
         } else if (setting instanceof Setting.Slider && button == 0) { dragging = setting; dragX = hit.x; updateSlider(setting, mx); }
         else if (setting instanceof Setting.Bind) setting.mouseClicked(0, 0, WIDTH, mx - hit.x, my - hit.y, button);
         else setting.mouseClicked(0, 0, WIDTH, mx - hit.x, my - hit.y, button);
         ClickGui.persist();
      }
   }

   private void updateSlider(Setting setting, int mx) {
      Property prop = setting.property();
      if (prop == null) return;
      try {
         double min = Double.parseDouble(prop.getMinValue()), max = Double.parseDouble(prop.getMaxValue());
         double value = min + Math.max(0, Math.min(1, (mx - dragX - 3) / (double)(WIDTH - 6))) * (max - min);
         if (prop.getType() == Property.Type.INTEGER) prop.set((int)Math.round(value)); else prop.set(value);
         setting.changed();
      } catch (RuntimeException ignored) { }
   }
   protected void func_146273_a(int mouseX, int mouseY, int button, long elapsed) { if (this.parent != null) { if (this.editorDragging != null) this.editorDragging.dragModern(0, 0, x(mouseX)); return; } if (draggingPanel != null) { draggingPanel.x = Math.max(0, Math.min(screenW - WIDTH, x(mouseX) - grabX)); draggingPanel.y = Math.max(26, Math.min(screenH - HEADER, x(mouseY) - grabY)); draggingPanel.moved = true; } else if (dragging != null) updateSlider(dragging, x(mouseX)); }
   protected void func_146286_b(int mouseX, int mouseY, int button) { if (this.parent != null) { if (this.editorDragging != null) this.editorDragging.mouseReleased(); this.editorDragging = null; ClickGui.persist(); return; } dragging = null; draggingPanel = null; ClickGui.persist(); super.func_146286_b(mouseX, mouseY, button); }
   public void func_146274_d() throws IOException {
      super.func_146274_d();
      if (this.parent != null) {
         int wheel = Mouse.getEventDWheel();
         if (wheel != 0) this.scrollBedEditor(Mouse.getEventX() * this.screenW / this.field_146297_k.field_71443_c, this.screenH - Mouse.getEventY() * this.screenH / this.field_146297_k.field_71440_d - 1, wheel);
         return;
      }
      int wheel = Mouse.getEventDWheel();
      if (wheel == 0) return;
      int mx = x(Mouse.getEventX() * this.field_146294_l / this.field_146297_k.field_71443_c), my = x(this.field_146295_m - Mouse.getEventY() * this.field_146295_m / this.field_146297_k.field_71440_d - 1);
      for (Panel panel : panels) if (inside(mx, my, panel.x, panel.y, WIDTH, panel.height) && !closed.contains(panel.title)) {
         int next = scroll.getOrDefault(panel.title, 0) + (wheel > 0 ? -ROW * 3 : ROW * 3);
         scroll.put(panel.title, Math.max(0, Math.min(panel.maxScroll, next)));
         return;
      }
   }
   protected void func_73869_a(char typed, int key) throws IOException {
      if (this.parent != null) {
         Tab.Module bed = editorBedModule();
         if (bed != null) for (Tab.Section section : bed.sections)
            for (Setting setting : section.settings)
               if (setting.isFocused() && setting.keyTyped(typed, key)) { ClickGui.persist(); return; }
         if (key == Keyboard.KEY_ESCAPE) GuiOpener.INSTANCE.open(this.parent);
         return;
      }
      for (Tab tab : ClickGui.allTabs()) for (Setting setting : tab.allSettings()) if (setting.isFocused() && setting.keyTyped(typed, key)) return;
      if (naming) {
         if (key == Keyboard.KEY_ESCAPE) { naming = false; return; }
         if (key == Keyboard.KEY_RETURN && !newName.trim().isEmpty()) {
            message = Snowy.instance.getProfiles().create(newName.trim());
            if (message == null) message = "";
            activeProfile = newName.trim(); naming = false; newName = ""; return;
         }
         if (key == Keyboard.KEY_BACK && !newName.isEmpty()) newName = newName.substring(0, newName.length() - 1);
         else if (!Character.isISOControl(typed) && newName.length() < 32) newName += typed;
         return;
      }
      if (key == Keyboard.KEY_ESCAPE && searchFocus) { search = ""; searchFocus = false; scroll.clear(); smoothScroll.clear(); return; }
      if (key == Keyboard.KEY_RETURN && searchFocus) { searchFocus = false; return; }
      if (searchFocus) {
         if (key == Keyboard.KEY_BACK && !search.isEmpty()) search = search.substring(0, search.length() - 1);
         else if (key == Keyboard.KEY_ESCAPE) { search = ""; searchFocus = false; }
         else if (!Character.isISOControl(typed) && search.length() < 40) search += typed;
         scrollToMatches();
         return;
      }
      super.func_73869_a(typed, key);
   }

   private static final class Panel {
      final String title; int x, y, height = HEADER, maxScroll; boolean moved;
      final List<Tab.Module> modules = new ArrayList<>();
      Panel(String title) { this.title = title; }
   }
   private static final class Hit {
      final int x, y, w, h; final Panel panel; final Object target; final String kind;
      Hit(int x, int y, int w, int h, Panel panel, Object target, String kind) { this.x=x; this.y=y; this.w=w; this.h=h; this.panel=panel; this.target=target; this.kind=kind; }
      boolean contains(int mx, int my) { return inside(mx, my, x, y, w, h); }
   }
}
