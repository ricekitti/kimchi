package com.snowy.gui;

import com.snowy.Snowy;
import com.snowy.config.Property;
import net.minecraft.obf.avp;
import net.minecraft.obf.avs;
import net.minecraft.obf.axu;
import org.lwjgl.input.Keyboard;

/** Edits multiple regular or hold keys for one module. */
final class ModuleBindMenu extends axu {
   private final axu parent;
   private final String module;
   private final Property old;
   private int mode = -1;

   ModuleBindMenu(axu parent, String module, Property old) {
      this.parent = parent;
      this.module = module;
      this.old = old;
   }

   public void b() {
      Snowy.instance.getBinds().migrateBinding(this.module, this.old);
      this.n.clear();
      int x = this.l / 2 - 103, y = this.m / 2 - 35;
      this.n.add(new avs(0, x, y, 66, 20, "Regular"));
      this.n.add(new avs(1, x + 70, y, 66, 20, "Hold"));
      this.n.add(new avs(2, x + 140, y, 66, 20, "Back"));
   }

   public void a(int mouseX, int mouseY, float partial) {
      avp.a(0, 0, this.l, this.m, 0xDD000000);
      int x = this.l / 2 - 112, y = this.m / 2 - 69;
      avp.a(x, y, x + 224, y + 140, 0xF02B2B2B);
      avp.a(x, y, x + 224, y + 2, 0xFF777777);
      this.a(this.q, "Binds · " + this.module, this.l / 2, y + 10, 0xFFFFFFFF);
      this.a(this.q, this.mode < 0 ? "Choose Regular or Hold" : "Press a key for " + (this.mode == 0 ? "Regular" : "Hold"), this.l / 2, y + 24, 0xFFCCCCCC);
      String[] entries = Snowy.instance.getBinds().multiBindings(this.module);
      if (entries.length == 0) this.a(this.q, "No keys bound", this.l / 2, y + 68, 0xFFAAAAAA);
      for (int i = 0; i < entries.length && i < 4; i++) {
         String[] parts = entries[i].split(":", 2);
         if (parts.length != 2) continue;
         try {
            int code = Integer.parseInt(parts[0]);
            String name = code < 0 ? "Mouse " + (code + 101) : Keyboard.getKeyName(code);
            this.a(this.q, (name == null ? "Key " + code : name) + "  ·  " + (parts[1].equals("H") ? "Hold" : "Regular"), this.l / 2, y + 68 + i * 10, 0xFFE3E3E3);
         } catch (NumberFormatException ignored) { }
      }
      if (entries.length > 4) this.a(this.q, "+" + (entries.length - 4) + " more", this.l / 2, y + 108, 0xFFAAAAAA);
      this.a(this.q, "Press a bound key to remove", this.l / 2, y + 116, 0xFFBBBBBB);
      this.a(this.q, "Backspace clears all", this.l / 2, y + 126, 0xFFBBBBBB);
      super.a(mouseX, mouseY, partial);
   }

   protected void a(avs button) {
      if (button.k == 2) this.j.a(this.parent);
      else this.mode = button.k;
   }

   protected void a(char typed, int key) {
      if (key == Keyboard.KEY_ESCAPE) { this.j.a(this.parent); return; }
      if (key == Keyboard.KEY_BACK) { Snowy.instance.getBinds().clearMultiBindings(this.module, this.old); return; }
      if (key <= 0) return;
      boolean exists = false;
      for (String entry : Snowy.instance.getBinds().multiBindings(this.module)) if (entry.startsWith(key + ":")) exists = true;
      if (exists || this.mode >= 0) Snowy.instance.getBinds().toggleMultiBinding(this.module, key, this.mode == 1, this.old);
   }

   public boolean d() { return false; }
}
