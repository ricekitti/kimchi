from pathlib import Path
import re

root = Path(__file__).resolve().parents[1] / "src" / "flavors"
source = (root / "notch/com/snowy/gui/DropdownGui.java").read_text(encoding="utf-8")

for variant in ("mcp", "srg", "ornithe"):
    code = source
    if variant == "ornithe":
        code = code.replace("import net.minecraft.obf.axu;", "import net.minecraft.unmapped.C_85740840;")
        code = code.replace("import net.minecraft.obf.avn;", "import net.minecraft.unmapped.C_23014920;")
        code = code.replace("import net.minecraft.obf.avr;", "import net.minecraft.unmapped.C_43718703;")
        code = code.replace("import net.minecraft.obf.bfl;", "import net.minecraft.unmapped.C_37925375;")
        for a, b in [
            ("extends axu", "extends C_85740840"), ("private static avn font", "private static C_23014920 font"), ("private static avn boldFont", "private static C_23014920 boldFont"),
            ("private static avn font()", "private static C_23014920 font()"),
            ("private static avn boldFont()", "private static C_23014920 boldFont()"),
            ("this.j.e", "this.f_78495264.f_74192110"), ("this.j.d", "this.f_78495264.f_31800787"),
            ("this.l", "this.f_05230747"), ("this.m", "this.f_07021018"),
            ("new avr(this.j).e()", "new C_43718703(this.f_78495264).m_51467571()"),
            ("bfl.E()", "C_37925375.m_55305366()"), ("bfl.F()", "C_37925375.m_23590488()"),
            ("bfl.b(", "C_37925375.m_36201038("), ("bfl.a(", "C_37925375.m_77345436("),
            ("font().a(value)", "font().m_09235706(value)"), ("font().a(value,", "font().m_27673420(value,"),
            ("boldFont().a(title)", "boldFont().m_09235706(title)"), ("boldFont().a(value,", "boldFont().m_27673420(value,"),
            ("a(x, y, x + w, y + h, color)", "m_57734177(x, y, x + w, y + h, color)"),
            ("public void b()", "public void m_41805697()"), ("public void m()", "public void m_47002234()"),
            ("public boolean d()", "public boolean m_94022149()"), ("public void a(int mouseX, int mouseY, float partial)", "public void m_93956703(int mouseX, int mouseY, float partial)"),
            ("super.a(mouseX, mouseY, partial)", "super.m_93956703(mouseX, mouseY, partial)"),
            ("protected void a(int mouseX, int mouseY, int button)", "protected void m_23755539(int mouseX, int mouseY, int button)"),
            ("protected void a(int mouseX, int mouseY, int button, long elapsed)", "protected void m_52921597(int mouseX, int mouseY, int button, long elapsed)"),
            ("protected void b(int mouseX, int mouseY, int button)", "protected void m_47537840(int mouseX, int mouseY, int button)"),
            ("super.b(mouseX, mouseY, button)", "super.m_47537840(mouseX, mouseY, button)"),
            ("public void k()", "public void m_29921564()"), ("super.k()", "super.m_29921564()"),
            ("protected void a(char typed, int key)", "protected void m_29116903(char typed, int key)"),
            ("super.a(typed, key)", "super.m_29116903(typed, key)"),
            ("private void drawSearch", "private void drawSearch"),
        ]: code = re.sub(r"\bthis\.m\b", b, code) if a == "this.m" else code.replace(a, b)
        code = code.replace("public void m_41805697()", "public void m_05721067(boolean done, int progress) {}\n   public void m_41805697()", 1)
    else:
        code = code.replace("import net.minecraft.obf.axu;", "import net.minecraft.client.gui.GuiScreen;")
        code = code.replace("import net.minecraft.obf.avn;", "import net.minecraft.client.gui.FontRenderer;")
        code = code.replace("import net.minecraft.obf.avr;", "import net.minecraft.client.gui.ScaledResolution;")
        code = code.replace("import net.minecraft.obf.bfl;", "import net.minecraft.client.renderer.GlStateManager;")
        code = code.replace("extends axu", "extends GuiScreen").replace("private static avn font", "private static FontRenderer font").replace("private static avn boldFont", "private static FontRenderer boldFont")
        code = code.replace("private static FontRenderer font()", "private static FontRenderer font()")
        code = code.replace("private static avn boldFont()", "private static FontRenderer boldFont()")
        for a, b in [
            ("this.j.e", "this.mc.displayHeight"), ("this.j.d", "this.mc.displayWidth"),
            ("this.l", "this.width"), ("this.m", "this.height"),
            ("new avr(this.j).e()", "new ScaledResolution(this.mc).getScaleFactor()"),
            ("bfl.E()", "GlStateManager.pushMatrix()"), ("bfl.F()", "GlStateManager.popMatrix()"),
            ("bfl.b(", "GlStateManager.translate("), ("bfl.a(", "GlStateManager.scale("),
            ("font().a(value)", "font().getStringWidth(value)"), ("font().a(value,", "font().drawStringWithShadow(value,"),
            ("boldFont().a(title)", "boldFont().getStringWidth(title)"), ("boldFont().a(value,", "boldFont().drawStringWithShadow(value,"),
            ("a(x, y, x + w, y + h, color)", "drawRect(x, y, x + w, y + h, color)"),
        ]: code = re.sub(r"\bthis\.m\b", b, code) if a == "this.m" else code.replace(a, b)
        if variant == "mcp":
            methods = {"b()": "initGui()", "m()": "onGuiClosed()", "d()": "doesGuiPauseGame()", "a(int mouseX, int mouseY, float partial)": "drawScreen(int mouseX, int mouseY, float partial)", "a(int mouseX, int mouseY, int button)": "mouseClicked(int mouseX, int mouseY, int button)", "a(int mouseX, int mouseY, int button, long elapsed)": "mouseClickMove(int mouseX, int mouseY, int button, long elapsed)", "b(int mouseX, int mouseY, int button)": "mouseReleased(int mouseX, int mouseY, int button)", "k()": "handleMouseInput()", "a(char typed, int key)": "keyTyped(char typed, int key)"}
            supers = {"super.a(mouseX, mouseY, partial)": "super.drawScreen(mouseX, mouseY, partial)", "super.b(mouseX, mouseY, button)": "super.mouseReleased(mouseX, mouseY, button)", "super.k()": "super.handleMouseInput()", "super.a(typed, key)": "super.keyTyped(typed, key)"}
        else:
            methods = {"b()": "func_73866_w_()", "m()": "func_146281_b()", "d()": "func_73868_f()", "a(int mouseX, int mouseY, float partial)": "func_73863_a(int mouseX, int mouseY, float partial)", "a(int mouseX, int mouseY, int button)": "func_73864_a(int mouseX, int mouseY, int button)", "a(int mouseX, int mouseY, int button, long elapsed)": "func_146273_a(int mouseX, int mouseY, int button, long elapsed)", "b(int mouseX, int mouseY, int button)": "func_146286_b(int mouseX, int mouseY, int button)", "k()": "func_146274_d()", "a(char typed, int key)": "func_73869_a(char typed, int key)"}
            supers = {"super.a(mouseX, mouseY, partial)": "super.func_73863_a(mouseX, mouseY, partial)", "super.b(mouseX, mouseY, button)": "super.func_146286_b(mouseX, mouseY, button)", "super.k()": "super.func_146274_d()", "super.a(typed, key)": "super.func_73869_a(typed, key)"}
        for a, b in supers.items(): code = code.replace(a, b)
        for a, b in methods.items(): code = code.replace(" " + a, " " + b)
        if variant == "srg":
            for a, b in [
                ("drawRect(", "func_73734_a("),
                ("GlStateManager.pushMatrix()", "GlStateManager.func_179094_E()"),
                ("GlStateManager.popMatrix()", "GlStateManager.func_179121_F()"),
                ("GlStateManager.translate(", "GlStateManager.func_179109_b("),
                ("GlStateManager.scale(", "GlStateManager.func_179152_a("),
                ("font().drawStringWithShadow(", "font().func_175063_a("),
                ("font().getStringWidth(", "font().func_78256_a("),
                ("boldFont().drawStringWithShadow(", "boldFont().func_175063_a("),
                ("boldFont().getStringWidth(", "boldFont().func_78256_a("),
                ("this.mc.displayHeight", "this.field_146297_k.field_71440_d"),
                ("this.mc.displayWidth", "this.field_146297_k.field_71443_c"),
                ("this.mc", "this.field_146297_k"),
                ("this.width", "this.field_146294_l"),
                ("this.height", "this.field_146295_m"),
                (".getScaleFactor()", ".func_78325_e()"),
            ]: code = code.replace(a, b)
        if variant == "srg": code = code.replace("import java.util.ArrayList;", "import java.io.IOException;\nimport java.util.ArrayList;")
        else: code = code.replace("import java.util.ArrayList;", "import java.io.IOException;\nimport java.util.ArrayList;")
        code = code.replace("protected void " + ("mouseClicked" if variant == "mcp" else "func_73864_a"), "protected void " + ("mouseClicked" if variant == "mcp" else "func_73864_a"))
        for signature in ("handleMouseInput()", "keyTyped(char typed, int key)") if variant == "mcp" else ("func_146274_d()", "func_73869_a(char typed, int key)"):
            code = code.replace(signature + " {", signature + " throws IOException {", 1)
        code = code.replace("public void " + ("handleMouseInput()" if variant == "mcp" else "func_146274_d()") + " throws IOException", "public void " + ("handleMouseInput()" if variant == "mcp" else "func_146274_d()") + " throws IOException")
    (root / variant / "com/snowy/gui/DropdownGui.java").write_text(code, encoding="utf-8")
