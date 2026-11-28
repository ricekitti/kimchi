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
   private static final int RED = 0xFF2429C6;
   private static final int VALUE = 0xFFA8ABFF;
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
   private boolean showingBinds;
   private boolean configurationTools;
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
   }

   private int x(int mouse) { return Math.round(mouse / this.scale); }
   private void eye(float cx, float cy, boolean open, int color) {
      iconLabel(open ? "d" : "e", Math.round(cx - 4), Math.round(cy - 5), color, 0.82F);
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
      float factor = new ScaledResolution(this.field_146297_k).func_78325_e();
      float pixelScale = Math.max(1.0F, Math.min(2.25F, this.field_146297_k.field_71443_c * 2.25F / 1861.0F))
         * Snowy.instance.getGuiConfig().scalePercent() / 80.0F;
      this.scale = Math.min(pixelScale / factor, (this.field_146294_l - 12.0F) / GROUP_WIDTH);
      this.screenW = Math.round(this.field_146294_l / this.scale);
      this.screenH = Math.round(this.field_146295_m / this.scale);
      long now = System.nanoTime();
      frameDelta = lastFrameNanos == 0 ? 0.016F : Math.min(0.05F, (now - lastFrameNanos) / 1.0E9F);
      lastFrameNanos = now;
      int left = Math.max(6, (this.screenW - GROUP_WIDTH) / 2);
      int[] slots = {0, 3, 2, 4, 1, 5};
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
      int sx = (screenW - 158) / 2;
      rectangle(sx, 13, 158, 12, searchFocus ? 0xBB343C77 : 0x7740485C);
      iconLabel("k", sx + 1, 14, 0xFF9DA6C2, 0.82F);
      if (search.isEmpty()) {
         label("Press ", sx + 10, 15, 0xFFB5B5B5, 0.72F);
         int enterX = sx + 10 + textWidth("Press ", 0.72F);
         label("ENTER", enterX, 15, 0xFFF2F2F2, 0.72F);
         label(" to search...", enterX + textWidth("ENTER", 0.72F), 15, 0xFFB5B5B5, 0.72F);
      } else {
         fit(search + (searchFocus && System.currentTimeMillis() / 500 % 2 == 0 ? "|" : ""), sx + 10, 15, 146, 0xFFF2F2F2, 0.72F);
      }
      hits.add(new Hit(sx, 13, 158, 12, null, null, "search"));
   }

   private void drawTooltip(int mx, int my) {
      Hit hovered = hit(mx, my);
      if (hovered == null) return;
      String value;
      if (hovered.kind.equals("module")) value = ((Tab.Module) hovered.target).name;
      else if (hovered.kind.equals("profile")) value = hovered.target + "  ·  Click load / Shift save / Right delete";
      else return;
      if (hovered.kind.equals("module") && textWidth(value, 0.82F) <= WIDTH - 12) return;
      int width = textWidth(value, 0.75F) + 8;
      int tx = Math.max(1, Math.min(mx + 5, screenW - width - 2));
      int ty = Math.max(26, Math.min(my + 5, screenH - 13));
      Draw.round(tx, ty, width, 11, 1, 0xF0161616);
      fit(value, tx + 4, ty + 2, width - 8, 0xFFF2F2F2, 0.75F);
   }

   private boolean matches(Tab.Module module) {
      return search.isEmpty() || module.name.toLowerCase(Locale.ROOT).contains(search.toLowerCase(Locale.ROOT));
   }

   private int settingsHeight(Tab.Module module) {
      if (!expanded.contains(module.name)) return 0;
      int height = 1;
      for (Tab.Section section : module.sections) {
         if (section.title != null) height += 9;
         if (section.open) for (Setting setting : section.settings)
            if (setting.shown()) height += setting instanceof Setting.Slider ? 14 : 9;
      }
      if (module.bind != null) height += 9;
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
      Draw.roundHorizontal(x, top, WIDTH, HEADER, 0, 0xFF82C9DC, 0xFF3E58BA);
      rectangle(x, top, WIDTH, 1, 0x64232323);
      int glow = Math.round(24.0F * ease("header|" + panel.title, inside(mx, my, x, top, WIDTH, HEADER), 9.0F));
      if (glow > 0) rectangle(x, top, WIDTH, HEADER, (glow << 24) | 0xFFFFFF);
      String title = panel.title;
      if (title.equals("Configuration")) {
         fit(title, x + 2, top + 1, WIDTH - 19, 0xFFFFFFFF, 0.70F);
         iconLabel("f", x + WIDTH - 17, top + 1, 0xFFE0E3FF, 0.72F);
         label("+", x + WIDTH - 7, top, 0xFFFFFFFF, 0.9F);
      } else {
         float size = 0.72F;
         boldLabel(title, x + Math.max(1, (WIDTH - textWidth(title, size)) / 2), top + 1, 0xFFFFFFFF, size);
      }
      hits.add(new Hit(x, top, WIDTH, HEADER, panel, null, "header"));
      if (title.equals("Configuration")) hits.add(new Hit(x + WIDTH - 17, top, 9, HEADER, panel, null, "tools"));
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
      if (hasSettings) label(expanded.contains(module.name) ? "−" : "+", panel.x + WIDTH - 6, y + 1, hovered ? 0xFFF8F8F8 : 0xFF9A9A9A, 0.84F);
      rowHit(panel, y, ROW, module, "module");
   }

   private int drawSettings(Panel panel, Tab.Module module, int y, int mx, int my) {
      for (Tab.Section section : module.sections) {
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
            int height = setting instanceof Setting.Slider ? 14 : 9;
            if (visibleRow(panel, y, height)) {
               drawSetting(panel, setting, y, height);
               rowHit(panel, y, height, setting, "setting");
            }
            y += height;
         }
      }
      if (module.bind != null) {
         if (visibleRow(panel, y, 9)) {
            drawSetting(panel, module.bind, y, 9);
            rowHit(panel, y, 9, module.bind, "setting");
         }
         y += 9;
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
      fit(label, x + 3, y + 1, 37, 0xFFCECECE, 0.7F);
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
      Map<String, Integer> bindings = showingBinds ? Snowy.instance.getBinds().activeBinds() : null;
      int content;
      if (!configurationTools) content = names.size() * ROW + (naming ? ROW : 0);
      else {
         content = ROW * 2;
         if (showingBinds) content += ROW + bindings.size() * ROW;
         else {
            content += names.size() * ROW + (naming ? ROW : 0) + ROW;
            for (Tab.Module module : panel.modules) if (matches(module)) content += ROW + settingsHeight(module);
         }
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
      if (!configurationTools) {
         for (String name : names) {
            if (visibleRow(panel, y, ROW)) {
               boolean active = name.equalsIgnoreCase(activeProfile);
               rectangle(panel.x, y, WIDTH, ROW, 0xAA131313);
               fit(name, panel.x + 2, y + 2, WIDTH - 4, active ? 0xF8FFFFFF : 0xC8BEBEBE, 0.72F);
               rowHit(panel, y, ROW, name, "profile");
            }
            y += ROW;
         }
         if (naming && visibleRow(panel, y, ROW)) {
            rectangle(panel.x, y, WIDTH, ROW, 0xCC171717);
            fit(newName.isEmpty() ? "New config..." : newName + "|", panel.x + 2, y + 2, WIDTH - 4, 0xFFDDDDDD, 0.75F);
            rowHit(panel, y, ROW, null, "name");
         }
         GL11.glDisable(GL11.GL_SCISSOR_TEST);
         return;
      }
      if (visibleRow(panel, y, ROW)) {
         rectangle(panel.x, y, WIDTH, ROW, 0xAA131313);
         label("Scale", panel.x + 2, y + 2, 0xFFE6E6E6, 0.74F);
         label("−", panel.x + 35, y + 1, 0xFFE6E6E6, 0.8F);
         fit(Snowy.instance.getGuiConfig().scalePercent() + "%", panel.x + 41, y + 2, 18, VALUE, 0.62F);
         label("+", panel.x + WIDTH - 6, y + 1, 0xFFE6E6E6, 0.8F);
         int hitTop = Math.max(panel.y + HEADER, y), hitBottom = Math.min(panel.y + panel.height, y + ROW);
         if (hitBottom > hitTop) {
            hits.add(new Hit(panel.x + 34, hitTop, 7, hitBottom - hitTop, panel, null, "scaleDown"));
            hits.add(new Hit(panel.x + WIDTH - 8, hitTop, 8, hitBottom - hitTop, panel, null, "scaleUp"));
         }
      }
      y += ROW;
      if (visibleRow(panel, y, ROW)) {
         rectangle(panel.x, y, WIDTH, ROW, 0xAA131313);
         fit(showingBinds ? "‹ Configs" : "Binds · " + Snowy.instance.getBinds().activeBinds().size(), panel.x + 2, y + 2, WIDTH - 4, VALUE, 0.75F);
         rowHit(panel, y, ROW, null, "bindList");
      }
      y += ROW;
      if (showingBinds) {
         String profile = Snowy.instance.getProfiles().lastLoaded();
         if (visibleRow(panel, y, ROW)) {
            rectangle(panel.x, y, WIDTH, ROW, 0xBB191919);
            fit(profile == null || profile.isEmpty() ? "Current config" : profile, panel.x + 2, y + 2, WIDTH - 4, 0xFFF0F0F0, 0.7F);
         }
         y += ROW;
         for (Map.Entry<String, Integer> binding : bindings.entrySet()) {
            if (visibleRow(panel, y, ROW)) {
               rectangle(panel.x, y, WIDTH, ROW, 0xAA131313);
               String key = Setting.Bind.keyName(binding.getValue());
               fit(binding.getKey(), panel.x + 2, y + 2, 38, 0xFFCECECE, 0.68F);
               fit(key, panel.x + 42, y + 2, 22, VALUE, 0.68F);
            }
            y += ROW;
         }
      } else {
         for (String name : names) {
            if (visibleRow(panel, y, ROW)) {
               boolean active = name.equalsIgnoreCase(activeProfile);
               rectangle(panel.x, y, WIDTH, ROW, active ? 0xCC2D2023 : 0xAA131313);
               fit(name, panel.x + 2, y + 2, WIDTH - 4, active ? 0xF8FFFFFF : 0xC8BEBEBE, 0.72F);
               rowHit(panel, y, ROW, name, "profile");
            }
            y += ROW;
         }
         if (naming) {
            if (visibleRow(panel, y, ROW)) {
               rectangle(panel.x, y, WIDTH, ROW, 0xCC171717);
               fit(newName.isEmpty() ? "New config..." : newName + "|", panel.x + 2, y + 2, WIDTH - 4, newName.isEmpty() ? 0xFF999999 : 0xFFFFFFFF, 0.75F);
               rowHit(panel, y, ROW, null, "name");
            }
            y += ROW;
         }
         if (visibleRow(panel, y, ROW)) {
            rectangle(panel.x, y, WIDTH, ROW, 0xBB242424);
            label("CLIENT", panel.x + 2, y + 2, 0xFFF1B4B7, 0.7F);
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
      if (hit.kind.equals("bindList")) { showingBinds = !showingBinds; scroll.put("Configuration", 0); smoothScroll.remove("Configuration"); return; }
      if (hit.kind.equals("tools")) { configurationTools = !configurationTools; showingBinds = false; scroll.put("Configuration", 0); smoothScroll.remove("Configuration"); return; }
      if (hit.kind.equals("add")) { configurationTools = false; showingBinds = false; naming = !naming; newName = ""; scroll.put("Configuration", 0); smoothScroll.remove("Configuration"); return; }
      if (hit.kind.equals("header")) { if (button == 1) { if (!closed.remove(hit.panel.title)) closed.add(hit.panel.title); } else if (button == 0) { draggingPanel = hit.panel; grabX = mx - hit.panel.x; grabY = my - hit.panel.y; } return; }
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
      if (hit.kind.equals("section")) {
         Tab.Section section = (Tab.Section)hit.target;
         section.open = !section.open;
         ClickGui.persist();
         return;
      }
      if (hit.kind.equals("module")) {
         Tab.Module module = (Tab.Module)hit.target;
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
   protected void func_146273_a(int mouseX, int mouseY, int button, long elapsed) { if (draggingPanel != null) { draggingPanel.x = Math.max(0, Math.min(screenW - WIDTH, x(mouseX) - grabX)); draggingPanel.y = Math.max(26, Math.min(screenH - HEADER, x(mouseY) - grabY)); draggingPanel.moved = true; } else if (dragging != null) updateSlider(dragging, x(mouseX)); }
   protected void func_146286_b(int mouseX, int mouseY, int button) { dragging = null; draggingPanel = null; ClickGui.persist(); super.func_146286_b(mouseX, mouseY, button); }
   public void func_146274_d() throws IOException {
      super.func_146274_d();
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
      if (key == Keyboard.KEY_RETURN) { searchFocus = !searchFocus; search = ""; scroll.clear(); smoothScroll.clear(); return; }
      if (searchFocus || !Character.isISOControl(typed) && !Keyboard.isKeyDown(Keyboard.KEY_LCONTROL) && !Keyboard.isKeyDown(Keyboard.KEY_RCONTROL)) {
         searchFocus = true;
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
