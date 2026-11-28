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
   private static final int WIDTH = 178;
   private static final int STEP = 181;
   private static final int GROUP_WIDTH = STEP * 5 + WIDTH + 4;
   private static final int HEADER = 29;
   private static final int ROW = 29;
   private static final int RED = 0xFFD9515A;
   private static final int VALUE = 0xFFE05A62;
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
   private final List<Panel> panels = new ArrayList<>();
   private final List<Hit> hits = new ArrayList<>();
   private final Set<String> expanded = new HashSet<>();
   private final Map<String, Integer> scroll = new HashMap<>();
   private final Set<String> closed = new HashSet<>();
   private String search = "";
   private boolean searchFocus;
   private boolean naming;
   private boolean showingBinds;
   private int bindScroll;
   private String newName = "";
   private String activeProfile = "";
   private String message = "";
   private Setting dragging;
   private int dragX;
   private float scale;
   private int screenW;
   private int screenH;

   private static FontRenderer font() {
      if (font == null) font = new SmoothFont(SmoothFont.sized("Verdana"));
      return font;
   }
   private static FontRenderer boldFont() {
      if (boldFont == null) boldFont = new SmoothFont(SmoothFont.sized(new java.awt.Font("Verdana", java.awt.Font.BOLD, 12)));
      return boldFont;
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

   private void rebuild() {
      this.panels.clear();
      Map<String, Tab.Module> modules = new HashMap<>();
      for (Tab tab : ClickGui.allTabs()) for (Tab.Module module : tab.modules) if (!module.config) modules.put(module.name.toLowerCase(Locale.ROOT), module);
      Set<Tab.Module> used = new HashSet<>();
      for (int i = 0; i < CATEGORIES.length; i++) {
         Panel panel = new Panel(CATEGORIES[i], 22 + i * STEP);
         for (String name : REFERENCE_ORDER[i].split(",")) {
            Tab.Module module = modules.get(name.toLowerCase(Locale.ROOT));
            if (module != null && used.add(module)) panel.modules.add(module);
         }
         this.panels.add(panel);
      }
      // Keep any live modules absent from the HTML reference accessible.
      for (Tab tab : ClickGui.allTabs()) for (Tab.Module module : tab.modules) {
         if (module.config || !used.add(module)) continue;
         String title = tab.title.toLowerCase(Locale.ROOT);
         int index = title.equals("combat") ? 0 : title.equals("player") ? 1 : title.equals("render") || title.equals("cosmetics") ? 3 : 4;
         this.panels.get(index).modules.add(module);
      }
      this.panels.add(new Panel("Configuration", 22 + 5 * STEP + 4));
   }

   private int x(int mouse) { return Math.round(mouse / this.scale); }
   private void eye(float cx, float cy, boolean open, int color) {
      Draw.line(cx - 6, cy, cx - 3, cy - 3, 1.4F, color);
      Draw.line(cx - 3, cy - 3, cx, cy - 4, 1.4F, color);
      Draw.line(cx, cy - 4, cx + 3, cy - 3, 1.4F, color);
      Draw.line(cx + 3, cy - 3, cx + 6, cy, 1.4F, color);
      Draw.line(cx - 6, cy, cx - 3, cy + 3, 1.4F, color);
      Draw.line(cx - 3, cy + 3, cx, cy + 4, 1.4F, color);
      Draw.line(cx, cy + 4, cx + 3, cy + 3, 1.4F, color);
      Draw.line(cx + 3, cy + 3, cx + 6, cy, 1.4F, color);
      if (open) Draw.circle(cx, cy, 2.1F, color);
      else Draw.line(cx - 6, cy + 5, cx + 6, cy - 5, 1.5F, color);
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
      this.scale = Math.min(Snowy.instance.getGuiConfig().scalePercent() / (100.0F * new ScaledResolution(this.field_146297_k).func_78325_e()), (this.field_146294_l - 24.0F) / GROUP_WIDTH);
      this.screenW = Math.round(this.field_146294_l / this.scale);
      this.screenH = Math.round(this.field_146295_m / this.scale);
      int left = Math.max(12, (this.screenW - GROUP_WIDTH) / 2);
      for (int i = 0; i < this.panels.size(); i++) this.panels.get(i).x = left + i * STEP + (i == 5 ? 4 : 0);
      int mx = x(mouseX), my = x(mouseY);
      this.hits.clear();
      GlStateManager.func_179094_E();
      GlStateManager.func_179152_a(this.scale, this.scale, 1);
      drawSearch(mx, my);
      for (Panel panel : this.panels) drawPanel(panel, mx, my);
      if (!message.isEmpty()) label(message, 22, screenH - 21, 0xFFFFFFFF, 1.25F);
      GlStateManager.func_179121_F();
      super.func_73863_a(mouseX, mouseY, partial);
   }

   private void drawSearch(int mx, int my) {
      int sx = (screenW - 360) / 2;
      Draw.round(sx, 10, 360, 26, 2, 0xCC1E1E1E);
      Draw.ring(sx + 16, 21, 4, 1.5F, 0xFF9A9A9A);
      Draw.line(sx + 19, 24, sx + 23, 28, 1.5F, 0xFF9A9A9A);
      label(search.isEmpty() ? "Search..." : search + (searchFocus && System.currentTimeMillis() / 500 % 2 == 0 ? "|" : ""), sx + 29, 15, search.isEmpty() ? 0xFF7A7A7A : 0xFFCFCFCF, 1.3F);
      hits.add(new Hit(sx, 10, 360, 26, null, null, "search"));
   }

   private void drawPanel(Panel panel, int mx, int my) {
      int x = panel.x, top = 46;
      if (!search.isEmpty() && !panel.title.equals("Configuration")) {
         boolean found = false;
         for (Tab.Module module : panel.modules) if (module.name.toLowerCase(Locale.ROOT).contains(search.toLowerCase(Locale.ROOT))) { found = true; break; }
         if (!found) return;
      }
      Draw.roundHorizontal(x, top, 62, HEADER, 0, 0xFFF3A0A0, RED);
      Draw.roundHorizontal(x + 62, top, WIDTH - 62, HEADER, 0, RED, 0xFFC42E38);
      if (panel.title.equals("Configuration")) {
         boldLabel(panel.title, x + 8, top + 6, 0xFFFFFFFF, 1.5F);
         eye(x + WIDTH - 30, top + 14, true, 0xFFE9E9E9);
         label("+", x + WIDTH - 14, top + 5, 0xFFFFDEDE, 1.6F);
      } else {
         String title = panel.title;
         boldLabel(title, x + (WIDTH - Math.round(boldFont().func_78256_a(title) * 1.6F)) / 2, top + 5, 0xFFFFFFFF, 1.6F);
      }
      hits.add(new Hit(x, top, WIDTH, HEADER, panel, null, "header"));
      if (panel.title.equals("Configuration")) hits.add(new Hit(x + WIDTH - 20, top, 20, HEADER, panel, null, "add"));
      if (closed.contains(panel.title)) return;
      if (panel.title.equals("Configuration")) { drawProfiles(panel, mx, my); return; }
      int y = top + HEADER - scroll.getOrDefault(panel.title, 0);
      int content = 0;
      clip(x, top + HEADER, WIDTH, Math.max(0, screenH - top - HEADER));
      for (Tab.Module module : panel.modules) {
         if (!module.name.toLowerCase(Locale.ROOT).contains(search.toLowerCase(Locale.ROOT))) continue;
         if (y + ROW >= top + HEADER && y < screenH) drawModule(panel, module, y, mx, my);
         y += ROW;
         if (expanded.contains(module.name)) y = drawSettings(panel, module, y, mx, my);
         content = y + scroll.getOrDefault(panel.title, 0) - top - HEADER;
      }
      GL11.glDisable(GL11.GL_SCISSOR_TEST);
      panel.maxScroll = Math.max(0, content - (screenH - top - HEADER));
      if (scroll.getOrDefault(panel.title, 0) > panel.maxScroll) scroll.put(panel.title, panel.maxScroll);
   }

   private void drawModule(Panel panel, Tab.Module module, int y, int mx, int my) {
      boolean on = module.getter == null || module.getter.get();
      rectangle(panel.x, y, WIDTH, ROW, 0xCC262626);
      if (inside(mx, my, panel.x, y, WIDTH, ROW)) rectangle(panel.x, y, WIDTH, ROW, 0x0DFFFFFF);
      fit(module.name, panel.x + 8, y + 6, WIDTH - 44, on ? 0xFFFFFFFF : 0xFF8C8C8C, 1.5F);
      if (module.listed != null && inside(mx, my, panel.x, y, WIDTH, ROW)) eye(panel.x + WIDTH - 38, y + 14, module.listed.getBoolean(), 0xFFEAEAEA);
      label(expanded.contains(module.name) ? "−" : "+", panel.x + WIDTH - 20, y + 5, expanded.contains(module.name) ? VALUE : 0xFF6D6D6D, 1.6F);
      hits.add(new Hit(panel.x, Math.max(75, y), WIDTH, Math.min(screenH, y + ROW) - Math.max(75, y), panel, module, "module"));
   }

   private int drawSettings(Panel panel, Tab.Module module, int y, int mx, int my) {
      List<Setting> settings = new ArrayList<>();
      for (Tab.Section section : module.sections) for (Setting setting : section.settings) if (setting.shown()) settings.add(setting);
      if (module.bind != null) settings.add(module.bind);
      for (Setting setting : settings) {
         int h = setting instanceof Setting.Slider ? 34 : 24;
         if (y + h > 75 && y < screenH) {
            drawSetting(panel, setting, y, h);
            hits.add(new Hit(panel.x, Math.max(75, y), WIDTH, Math.min(screenH, y + h) - Math.max(75, y), panel, setting, "setting"));
         }
         y += h;
      }
      return y + 5;
   }

   private void drawSetting(Panel panel, Setting setting, int y, int h) {
      int x = panel.x;
      rectangle(x, y, WIDTH, h, 0xAA111111);
      if (!(setting instanceof Setting.Toggle) && !(setting instanceof Setting.Slider) && !(setting instanceof Setting.Mode) && !(setting instanceof Setting.Bind)) {
         GlStateManager.func_179094_E(); GlStateManager.func_179109_b(x + 6, y + 2, 0); GlStateManager.func_179152_a(0.8F, 0.8F, 1);
         setting.draw(font(), 0, 0, 200, -1, -1);
         GlStateManager.func_179121_F();
         return;
      }
      fit(setting instanceof Setting.Bind ? "Keybind" : setting.label, x + 14, y + 4, 105, 0xFFB5B5B5, 1.25F);
      if (setting instanceof Setting.Toggle) {
         boolean on = ((Setting.Toggle)setting).on();
         rectangle(x + WIDTH - 24, y + 6, 11, 11, on ? RED : 0xFF666666);
         if (!on) rectangle(x + WIDTH - 23, y + 7, 9, 9, 0xAA111111);
      } else if (setting instanceof Setting.Slider && setting.property() != null) {
         Property prop = setting.property();
         fit(prop.getString(), x + WIDTH - 50, y + 4, 42, VALUE, 1.25F);
         rectangle(x + 14, y + 26, WIDTH - 28, 3, 0xFF666666);
         try {
            double min = Double.parseDouble(prop.getMinValue()), max = Double.parseDouble(prop.getMaxValue());
            int fill = (int)Math.round((WIDTH - 28) * (prop.getDouble() - min) / (max - min));
            rectangle(x + 14, y + 26, Math.max(0, Math.min(WIDTH - 28, fill)), 3, RED);
         } catch (RuntimeException ignored) { }
      } else if (setting instanceof Setting.Mode) {
         Setting.Mode mode = (Setting.Mode)setting;
         String value = mode.shown(mode.value());
         fit(value, x + WIDTH - 8 - Math.min(textWidth(value, 1.25F), 72), y + 4, 72, VALUE, 1.25F);
      } else if (setting instanceof Setting.Bind) {
         String value = ((Setting.Bind)setting).chipText();
         fit(value, x + WIDTH - 8 - Math.min(textWidth(value, 1.25F), 72), y + 4, 72, VALUE, 1.25F);
      }
   }

   private void drawProfiles(Panel panel, int mx, int my) {
      int y = 75;
      rectangle(panel.x, y, WIDTH, ROW, 0xD0202020);
      label("GUI scale", panel.x + 7, y + 6, 0xFFE5E5E5, 1.25F);
      int percent = Snowy.instance.getGuiConfig().scalePercent();
      label(Integer.toString(percent) + "%", panel.x + 112, y + 6, VALUE, 1.25F);
      label("−", panel.x + 96, y + 5, 0xFFFFFFFF, 1.5F);
      label("+", panel.x + WIDTH - 17, y + 5, 0xFFFFFFFF, 1.5F);
      hits.add(new Hit(panel.x + 90, y, 20, ROW, panel, null, "scaleDown"));
      hits.add(new Hit(panel.x + WIDTH - 23, y, 23, ROW, panel, null, "scaleUp"));
      y += ROW;
      rectangle(panel.x, y, WIDTH, ROW, 0xCC262626);
      fit(showingBinds ? "← Configurations" : "⌨ View active binds", panel.x + 7, y + 6, WIDTH - 14, VALUE, 1.35F);
      hits.add(new Hit(panel.x, y, WIDTH, ROW, panel, null, "bindList"));
      y += ROW;
      if (showingBinds) {
         Map<String, Integer> bindings = Snowy.instance.getBinds().activeBinds();
         String profile = Snowy.instance.getProfiles().lastLoaded();
         rectangle(panel.x, y, WIDTH, 23, 0xDC151515);
         fit((profile == null || profile.isEmpty() ? "Current config" : profile) + " · " + bindings.size() + " binds", panel.x + 6, y + 4, WIDTH - 12, 0xFFFFFFFF, 1.1F);
         y += 23;
         int top = y;
         clip(panel.x, top, WIDTH, Math.max(0, screenH - top));
         int index = 0;
         for (Map.Entry<String, Integer> binding : bindings.entrySet()) {
            int rowY = top + index++ * 25 - bindScroll;
            if (rowY + 25 < top || rowY >= screenH) continue;
            rectangle(panel.x, rowY, WIDTH, 25, 0xCC262626);
            String key = Setting.Bind.keyName(binding.getValue());
            fit(binding.getKey(), panel.x + 7, rowY + 5, WIDTH - Math.min(72, textWidth(key, 1.15F)) - 20, 0xFFD0D0D0, 1.15F);
            fit(key, panel.x + WIDTH - Math.min(72, textWidth(key, 1.15F)) - 7, rowY + 5, 72, VALUE, 1.15F);
         }
         GL11.glDisable(GL11.GL_SCISSOR_TEST);
         panel.maxScroll = Math.max(0, bindings.size() * 25 - (screenH - top));
         return;
      }
      List<String> names = new ArrayList<>();
      names.add("Default");
      for (String name : Snowy.instance.getProfiles().list()) if (!name.equalsIgnoreCase("Default")) names.add(name);
      for (String name : names) {
         boolean active = name.equalsIgnoreCase(activeProfile);
         rectangle(panel.x, y, WIDTH, ROW, active ? 0xE0343434 : 0xCC262626);
         if (active) rectangle(panel.x, y, 2, ROW, VALUE);
         fit(name, panel.x + 6, y + 6, WIDTH - 12, active ? 0xFFFFFFFF : 0xFFCFCFCF, 1.5F);
         hits.add(new Hit(panel.x, y, WIDTH, ROW, panel, name, "profile"));
         y += ROW;
      }
      if (naming) {
         rectangle(panel.x, y, WIDTH, ROW, 0xCC111111);
         fit(newName.isEmpty() ? "new config..." : newName + "|", panel.x + 6, y + 6, WIDTH - 12, newName.isEmpty() ? 0xFF888888 : 0xFFFFFFFF, 1.5F);
         hits.add(new Hit(panel.x, y, WIDTH, ROW, panel, null, "name"));
         y += ROW;
      }
      label("click: load · shift+click: save", panel.x + 6, y + 5, 0xFF9A9A9A, 1.0F);
      label("right-click: delete", panel.x + 6, y + 17, 0xFF9A9A9A, 1.0F);
   }

   private static boolean inside(int mx, int my, int x, int y, int w, int h) { return mx >= x && mx < x + w && my >= y && my < y + h; }
   private Hit hit(int mx, int my) {
      for (int i = hits.size() - 1; i >= 0; i--) if (hits.get(i).contains(mx, my)) return hits.get(i);
      return null;
   }

   protected void func_73864_a(int mouseX, int mouseY, int button) {
      int mx = x(mouseX), my = x(mouseY);
      Hit hit = hit(mx, my);
      if (hit == null) { searchFocus = false; naming = false; return; }
      if (hit.kind.equals("search")) { searchFocus = true; naming = false; return; }
      searchFocus = false;
      if (hit.kind.equals("scaleDown") || hit.kind.equals("scaleUp")) {
         Property value = Snowy.instance.getGuiConfig().scaleProp();
         value.set(Math.max(50, Math.min(200, value.getInt() + (hit.kind.equals("scaleUp") ? 10 : -10))));
         ClickGui.persist();
         return;
      }
      if (hit.kind.equals("bindList")) { showingBinds = !showingBinds; bindScroll = 0; return; }
      if (hit.kind.equals("add")) { naming = !naming; newName = ""; return; }
      if (hit.kind.equals("header")) { if (!closed.remove(hit.panel.title)) closed.add(hit.panel.title); return; }
      if (hit.kind.equals("name")) { naming = true; return; }
      if (hit.kind.equals("profile")) {
         String name = (String)hit.target;
         if (button == 1) message = Snowy.instance.getProfiles().delete(name);
         else if (Keyboard.isKeyDown(Keyboard.KEY_LSHIFT) || Keyboard.isKeyDown(Keyboard.KEY_RSHIFT)) message = Snowy.instance.getProfiles().save(name);
         else if (name.equals("Default")) { Snowy.instance.getProfiles().loadDefault(); message = ""; }
         else message = Snowy.instance.getProfiles().load(name);
         if (message == null) message = "";
         activeProfile = name;
         ClickGui.persist();
         return;
      }
      if (hit.kind.equals("module")) {
         Tab.Module module = (Tab.Module)hit.target;
         if (button == 1 || mx >= hit.x + WIDTH - 28) { if (!expanded.remove(module.name)) expanded.add(module.name); return; }
         if (module.listed != null && mx >= hit.x + WIDTH - 48) { module.listed.set(!module.listed.getBoolean()); ClickGui.markDirty(); return; }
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
         double value = min + Math.max(0, Math.min(1, (mx - dragX - 14) / (double)(WIDTH - 28))) * (max - min);
         if (prop.getType() == Property.Type.INTEGER) prop.set((int)Math.round(value)); else prop.set(value);
         setting.changed();
      } catch (RuntimeException ignored) { }
   }
   protected void func_146273_a(int mouseX, int mouseY, int button, long elapsed) { if (dragging != null) updateSlider(dragging, x(mouseX)); }
   protected void func_146286_b(int mouseX, int mouseY, int button) { dragging = null; ClickGui.persist(); super.func_146286_b(mouseX, mouseY, button); }
   public void func_146274_d() throws IOException {
      super.func_146274_d();
      int wheel = Mouse.getEventDWheel();
      if (wheel == 0) return;
      int mx = x(Mouse.getEventX() * this.field_146294_l / this.field_146297_k.field_71443_c), my = x(this.field_146295_m - Mouse.getEventY() * this.field_146295_m / this.field_146297_k.field_71440_d - 1);
      for (Panel panel : panels) if (inside(mx, my, panel.x, 46, WIDTH, screenH - 46)) {
         if (panel.title.equals("Configuration")) {
            if (showingBinds) bindScroll = Math.max(0, Math.min(panel.maxScroll, bindScroll + (wheel > 0 ? -58 : 58)));
            return;
         }
         int next = scroll.getOrDefault(panel.title, 0) + (wheel > 0 ? -58 : 58);
         scroll.put(panel.title, Math.max(0, Math.min(panel.maxScroll, next)));
         return;
      }
   }
   protected void func_73869_a(char typed, int key) throws IOException {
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
      if (key == Keyboard.KEY_ESCAPE && searchFocus) { search = ""; searchFocus = false; return; }
      if (searchFocus || !Character.isISOControl(typed) && !Keyboard.isKeyDown(Keyboard.KEY_LCONTROL) && !Keyboard.isKeyDown(Keyboard.KEY_RCONTROL)) {
         searchFocus = true;
         if (key == Keyboard.KEY_BACK && !search.isEmpty()) search = search.substring(0, search.length() - 1);
         else if (key == Keyboard.KEY_ESCAPE) { search = ""; searchFocus = false; }
         else if (!Character.isISOControl(typed) && search.length() < 40) search += typed;
         return;
      }
      super.func_73869_a(typed, key);
   }

   private static final class Panel {
      final String title; int x; final List<Tab.Module> modules = new ArrayList<>(); int maxScroll;
      Panel(String title, int x) { this.title = title; this.x = x; }
   }
   private static final class Hit {
      final int x, y, w, h; final Panel panel; final Object target; final String kind;
      Hit(int x, int y, int w, int h, Panel panel, Object target, String kind) { this.x=x; this.y=y; this.w=w; this.h=h; this.panel=panel; this.target=target; this.kind=kind; }
      boolean contains(int mx, int my) { return inside(mx, my, x, y, w, h); }
   }
}
