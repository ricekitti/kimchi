package com.snowy.gui;

import com.snowy.Snowy;
import com.snowy.config.Property;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import org.lwjgl.input.Keyboard;

/** Edits multiple regular or hold keys for one module. */
final class ModuleBindMenu extends GuiScreen {
   private final GuiScreen parent;
   private final String module;
   private final Property old;
   private int mode = -1;

   ModuleBindMenu(GuiScreen parent, String module, Property old) {
      this.parent = parent;
      this.module = module;
      this.old = old;
   }

   public void func_73866_w_() {
      Snowy.instance.getBinds().migrateBinding(this.module, this.old);
      this.field_146292_n.clear();
      int x = this.field_146294_l / 2 - 103, y = this.field_146295_m / 2 - 35;
      this.field_146292_n.add(new GuiButton(0, x, y, 66, 20, "Regular"));
      this.field_146292_n.add(new GuiButton(1, x + 70, y, 66, 20, "Hold"));
      this.field_146292_n.add(new GuiButton(2, x + 140, y, 66, 20, "Back"));
   }

   public void func_73863_a(int mouseX, int mouseY, float partial) {
      Gui.func_73734_a(0, 0, this.field_146294_l, this.field_146295_m, 0xDD000000);
      int x = this.field_146294_l / 2 - 112, y = this.field_146295_m / 2 - 69;
      Gui.func_73734_a(x, y, x + 224, y + 140, 0xF02B2B2B);
      Gui.func_73734_a(x, y, x + 224, y + 2, 0xFF777777);
      this.func_73732_a(this.field_146289_q, "Binds · " + this.module, this.field_146294_l / 2, y + 10, 0xFFFFFFFF);
      this.func_73732_a(this.field_146289_q, this.mode < 0 ? "Choose Regular or Hold" : "Press a key for " + (this.mode == 0 ? "Regular" : "Hold"), this.field_146294_l / 2, y + 24, 0xFFCCCCCC);
      String[] entries = Snowy.instance.getBinds().multiBindings(this.module);
      if (entries.length == 0) this.func_73732_a(this.field_146289_q, "No keys bound", this.field_146294_l / 2, y + 68, 0xFFAAAAAA);
      for (int i = 0; i < entries.length && i < 4; i++) {
         String[] parts = entries[i].split(":", 2);
         if (parts.length != 2) continue;
         try {
            int code = Integer.parseInt(parts[0]);
            String name = code < 0 ? "Mouse " + (code + 101) : Keyboard.getKeyName(code);
            this.func_73732_a(this.field_146289_q, (name == null ? "Key " + code : name) + "  ·  " + (parts[1].equals("H") ? "Hold" : "Regular"), this.field_146294_l / 2, y + 68 + i * 10, 0xFFE3E3E3);
         } catch (NumberFormatException ignored) { }
      }
      if (entries.length > 4) this.func_73732_a(this.field_146289_q, "+" + (entries.length - 4) + " more", this.field_146294_l / 2, y + 108, 0xFFAAAAAA);
      this.func_73732_a(this.field_146289_q, "Press a bound key to remove", this.field_146294_l / 2, y + 116, 0xFFBBBBBB);
      this.func_73732_a(this.field_146289_q, "Backspace clears all", this.field_146294_l / 2, y + 126, 0xFFBBBBBB);
      super.func_73863_a(mouseX, mouseY, partial);
   }

   protected void func_146284_a(GuiButton button) {
      if (button.field_146127_k == 2) this.field_146297_k.func_147108_a(this.parent);
      else this.mode = button.field_146127_k;
   }

   protected void func_73869_a(char typed, int key) {
      if (key == Keyboard.KEY_ESCAPE) { this.field_146297_k.func_147108_a(this.parent); return; }
      if (key == Keyboard.KEY_BACK) { Snowy.instance.getBinds().clearMultiBindings(this.module, this.old); return; }
      if (key <= 0) return;
      boolean exists = false;
      for (String entry : Snowy.instance.getBinds().multiBindings(this.module)) if (entry.startsWith(key + ":")) exists = true;
      if (exists || this.mode >= 0) Snowy.instance.getBinds().toggleMultiBinding(this.module, key, this.mode == 1, this.old);
   }

   public boolean func_73868_f() { return false; }
}
