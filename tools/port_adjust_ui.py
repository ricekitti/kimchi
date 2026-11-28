"""Apply the OpenAdjust notification and Bed Plates presentation to each mapping."""
from pathlib import Path
import re

ROOT = Path(__file__).resolve().parents[1] / "src/flavors"
BED_FILES = {"notch": "z/t.java", "mcp": "z/Recovered_1l.java", "srg": "z/s.java", "ornithe": "z/s.java"}
FONT = {"notch": "avn", "mcp": "FontRenderer", "srg": "FontRenderer", "ornithe": "C_23014920"}
WIDTH = {"notch": "a", "mcp": "getStringWidth", "srg": "func_78256_a", "ornithe": "m_09235706"}
DRAW = {"notch": "a", "mcp": "drawStringWithShadow", "srg": "func_175063_a", "ornithe": "m_27673420"}


def body_bounds(src, signature):
    start = src.index(signature)
    begin = src.index("{", start)
    depth = 1
    end = begin + 1
    while depth:
        depth += (src[end] == "{") - (src[end] == "}")
        end += 1
    return begin, end


def replace_body(src, signature, body):
    begin, end = body_bounds(src, signature)
    return src[:begin + 1] + "\n" + body.rstrip() + "\n   " + src[end - 1:]


for variant in FONT:
    hud_path = ROOT / variant / "com/snowy/gui/ModuleHud.java"
    hud = hud_path.read_text(encoding="utf-8")
    font_type = FONT[variant]
    width = WIDTH[variant]
    draw = DRAW[variant]
    hud = hud.replace("public final class ModuleHud {", "public final class ModuleHud {\n   private static " + font_type + " adjustNoticeFont;\n   private static " + font_type + " adjustNoticeFont() {\n      if (adjustNoticeFont == null) adjustNoticeFont = new SmoothFont(SmoothFont.sized(\"Tahoma\"));\n      return adjustNoticeFont;\n   }", 1)
    hud = replace_body(hud, "private int noticeW()", "      return 145;")
    hud = replace_body(hud, "private int noticeH()", "      return 24;")
    notice_body = f'''      var1 = adjustNoticeFont();
      String title = this.display(var3.name);
      String detail = this.display(var3.customSub != null ? var3.customSub : (var3.on ? "Enabled" : "Disabled"));
      int width = Math.max(120, Math.max(var1.{width}(title), var1.{width}(detail)) + 12);
      int base = var6 ? var4 + 145 - width : var4;
      float slide = var6 ? this.noticeEdgeR - base : this.noticeEdgeL - (base + width);
      int left = Math.round(base + slide * (1.0F - var7));
      int top = Math.round(var5);
      int alpha = Math.max(0, Math.min(255, Math.round(var7 * 255.0F)));
      int accent = Theme.stops()[0] & 0x00FFFFFF | alpha << 24;
      int darkAccent = ((accent >> 16 & 255) * 7 / 10 << 16) | ((accent >> 8 & 255) * 7 / 10 << 8) | (accent & 255) * 7 / 10 | alpha << 24;
      Draw.round(left, top, width, 24, 0, (alpha * 130 / 255 << 24) | 0x19191C);
      Draw.roundOutline(left, top, width, 24, 0, 0.5F, (alpha * 190 / 255 << 24) | 0x19191C, null);
      Draw.roundHorizontal(left, top, width, 1.0F, 0, accent, darkAccent);
      var1.{draw}("\\u00a7l" + title, left + 3, top + 4, accent);
      var1.{draw}(detail, left + 3, top + 13, (alpha << 24) | 0xE6E6EC);'''
    hud = replace_body(hud, "private void drawNotice(", notice_body)
    hud_path.write_text(hud, encoding="utf-8")

    bed_path = ROOT / variant / "com/snowy" / BED_FILES[variant]
    bed = bed_path.read_text(encoding="utf-8")
    start, end = body_bounds(bed, "private float[] drawPanel(")
    method = bed[start + 1:end - 1]
    method = method.replace("byte var4 = 18;", "byte var4 = 8;").replace("byte var5 = 4;", "byte var5 = 2;")
    method = method.replace("int var10 = -var7 - 6 - this.panelOffset.getInt(0);", "int var10 = -var7 / 2 - this.panelOffset.getInt(0);")
    p0, p1 = body_bounds(method, "if (this.panelBackground.getBoolean())")
    method = method[:p0 + 1] + '''
            Draw.round(var9, var10, var6, var7, 0, 0x8219191C);
            Draw.roundOutline(var9, var10, var6, var7, 0, 0.5F, (0xA8 << 24) | (Theme.stops()[0] & 0xFFFFFF), null);
         ''' + method[p1 - 1:]
    method = re.sub(r"this\.drawIcon\(var22, (.+?), var12, var13\);", r"GL11.glPushMatrix();\n            GL11.glScalef(0.5F, 0.5F, 0.5F);\n            this.drawIcon(var22, \1, var12 * 2, var13 * 2);\n            GL11.glPopMatrix();", method, count=1)
    p0, p1 = body_bounds(method, "if (this.showCount.getBoolean())")
    method = method[:method.rfind("         ", 0, p0)] + method[p1:]
    bed = bed[:start + 1] + method + bed[end - 1:]
    bed_path.write_text(bed, encoding="utf-8")
