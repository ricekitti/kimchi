"""Add an OpenAdjust-style target panel and a Render module toggle in each mapping."""
from pathlib import Path
import re

ROOT = Path(__file__).resolve().parents[1] / "src/flavors"
FACE_SOURCE = {"notch": "z/d.java", "mcp": "z/Recovered_1y.java", "srg": "z/e.java", "ornithe": "z/d.java"}
BED_DECL = {"notch": "final t var100", "mcp": "final Recovered_1l var100", "srg": "final s var100", "ornithe": "final s var100"}
PLAYER = {"notch": "wn", "mcp": "EntityPlayer", "srg": "EntityPlayer", "ornithe": "C_40996800"}
GAME = {"notch": "ave", "mcp": "Minecraft", "srg": "Minecraft", "ornithe": "Minecraft"}
FONT = {"notch": "avn", "mcp": "FontRenderer", "srg": "FontRenderer", "ornithe": "C_23014920"}
WIDTH = {"notch": "a", "mcp": "getStringWidth", "srg": "func_78256_a", "ornithe": "m_09235706"}
TEXT = {"notch": "a", "mcp": "drawStringWithShadow", "srg": "func_175063_a", "ornithe": "m_27673420"}
HEALTH = {"notch": "bn", "mcp": "getHealth", "srg": "func_110143_aJ", "ornithe": "m_09697920"}
MAX_HEALTH = {"notch": "bu", "mcp": "getMaxHealth", "srg": "func_110138_aP", "ornithe": "m_42484344"}
MOUSE = {
    "notch": "mc.s != null && mc.s.d instanceof wn ? (wn)mc.s.d : null",
    "mcp": "mc.objectMouseOver != null && mc.objectMouseOver.entityHit instanceof EntityPlayer ? (EntityPlayer)mc.objectMouseOver.entityHit : null",
    "srg": "mc.field_71476_x != null && mc.field_71476_x.field_72308_g instanceof EntityPlayer ? (EntityPlayer)mc.field_71476_x.field_72308_g : null",
    "ornithe": "mc.f_81460813 != null && mc.f_81460813.f_38514196 instanceof C_40996800 ? (C_40996800)mc.f_81460813.f_38514196 : null",
}


def method(src, signature):
    start = src.index(signature)
    begin = src.index("{", start)
    end, depth = begin + 1, 1
    while depth:
        depth += (src[end] == "{") - (src[end] == "}")
        end += 1
    return src[start:end]


for variant in PLAYER:
    root = ROOT / variant / "com/snowy"
    hud_path = root / "gui/ModuleHud.java"
    gui_path = root / "gui/ClickGui.java"
    source = (root / FACE_SOURCE[variant]).read_text(encoding="utf-8")
    hud = hud_path.read_text(encoding="utf-8")
    face = method(source, "private static void drawFace(").replace("drawFace(", "drawTargetFace(", 1)
    gear = method(source, "private void drawGear(").replace("drawGear(", "drawTargetItems(", 1)
    gear = gear.replace("float var3)", "float x, float y)")
    gear = gear.replace("this.gearTmp", "this.adjustItems")
    gear = gear.replace("float var7 = -var4.size() * 16 * 0.75F / 2.0F;", "float var7 = x;")
    gear = gear.replace("var3 - 12.0F", "y")
    gear = gear.replace("0.75F, 0.75F", "0.5F, 0.5F")
    # Import only the Minecraft types used by the copied face and item drawing.
    for line in source.splitlines():
        if line.startswith("import net.minecraft.") and line not in hud:
            hud = hud.replace("package com.snowy.gui;", "package com.snowy.gui;\n" + line, 1)
    if variant == "mcp": item = "net.minecraft.item.ItemStack"
    elif variant == "srg": item = "net.minecraft.item.ItemStack"
    elif variant == "ornithe": item = "net.minecraft.unmapped.C_88708284"
    else: item = "zx"
    hud = hud.replace("private final Property noticesEnabled;", "private final Property noticesEnabled;\n   private final Property targetHudEnabled;", 1)
    hud = hud.replace("private final List<ModuleHud.Notice> notices = new ArrayList<>();", "private final List<ModuleHud.Notice> notices = new ArrayList<>();\n   private " + PLAYER[variant] + " adjustTarget;\n   private long adjustTargetSeen;\n   private float adjustHealth;\n   private final List<" + item + "> adjustItems = new ArrayList<>();", 1)
    hud = hud.replace("this.configuration = var1;", "this.configuration = var1;\n      this.targetHudEnabled = var1.get(\"HUD\", \"Target HUD\", false, \"Show the OpenAdjust target panel.\");", 1)
    hud = hud.replace("public final class ModuleHud {", "public final class ModuleHud {\n   public Property targetHudProp() { return this.targetHudEnabled; }", 1)
    resolution = {"notch": ("var6.a()", "var6.b()"), "mcp": ("var6.getScaledWidth()", "var6.getScaledHeight()"), "srg": ("var6.func_78326_a()", "var6.func_78328_b()"), "ornithe": ("var6.m_39119333()", "var6.m_16103615()")}[variant]
    render_part = method(hud, "public void onRender(")
    insertion = f"\n         if (this.targetHudEnabled.getBoolean()) this.drawTargetHud(var2, {resolution[0]}, {resolution[1]});"
    closing = render_part.rfind("\n      }\n   }")
    if closing < 0: raise RuntimeError("Could not locate HUD render body: " + variant)
    updated = render_part[:closing] + insertion + render_part[closing:]
    hud = hud.replace(render_part, updated, 1)
    panel = f'''
   private void drawTargetHud({GAME[variant]} mc, int screenWidth, int screenHeight) {{
      {PLAYER[variant]} selected = {MOUSE[variant]};
      long now = System.currentTimeMillis();
      if (selected != null) {{ this.adjustTarget = selected; this.adjustTargetSeen = now; }}
      if (this.adjustTarget == null || now - this.adjustTargetSeen > 1200L || this.adjustTarget.{HEALTH[variant]}() <= 0.0F) return;
      {PLAYER[variant]} target = this.adjustTarget;
      {FONT[variant]} font = adjustNoticeFont();
      String name = HudStyle.displayName(target);
      int width = Math.max(80, Math.min(165, font.{WIDTH[variant]}(name) + 24));
      int x = screenWidth / 2 + 18, y = screenHeight / 2 + 18;
      int accent = Theme.stops()[0] | 0xFF000000;
      Draw.round(x, y, width, 24, 0, 0xAA131313);
      float health = Math.max(0.0F, Math.min(1.0F, target.{HEALTH[variant]}() / Math.max(1.0F, target.{MAX_HEALTH[variant]}())));
      this.adjustHealth += (health - this.adjustHealth) * 0.2F;
      Draw.round(x + 2, y + 19, width - 4, 3, 0, 0x8027272A);
      Draw.round(x + 2, y + 19, (width - 4) * Math.max(0.0F, this.adjustHealth), 3, 0, (accent & 0xFFFFFF) | 0x88000000);
      Draw.round(x + 2, y + 19, (width - 4) * health, 3, 0, accent);
      this.drawTargetFace(mc, target, x + 3, y + 4);
      font.{TEXT[variant]}(name, x + 20, y + 3, 0xFFE6E6EC);
      this.drawTargetItems(mc, target, x + 20, y + 10);
   }}

   {face}

   {gear}
'''
    hud = hud[:hud.rfind("}")] + panel + hud[hud.rfind("}"):]
    hud_path.write_text(hud, encoding="utf-8")

    gui = gui_path.read_text(encoding="utf-8")
    module = '''Tab.Module adjustTarget = var72.module("Target HUD", "Show the OpenAdjust style target panel.", new Setting.BoolGetter() {
         @Override public boolean get() { return var95.targetHudProp().getBoolean(); }
      }, new Setting.BoolSetter() {
         @Override public void set(boolean enabled) { var95.targetHudProp().set(enabled); }
      });
      '''
    if BED_DECL[variant] not in gui: raise RuntimeError("Bed module anchor not found: " + variant)
    gui = gui.replace(BED_DECL[variant], module + BED_DECL[variant], 1)
    gui_path.write_text(gui, encoding="utf-8")
