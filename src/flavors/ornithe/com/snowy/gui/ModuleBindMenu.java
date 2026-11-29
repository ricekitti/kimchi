package com.snowy.gui;

import com.snowy.Snowy;
import com.snowy.config.Property;
import net.minecraft.unmapped.C_29058632;
import net.minecraft.unmapped.C_85125467;
import net.minecraft.unmapped.C_85740840;
import org.lwjgl.input.Keyboard;

/** Edits multiple regular or hold keys for one module. */
final class ModuleBindMenu extends C_85740840 {
   public void m_05721067(boolean done, int progress) {}
   private final C_85740840 parent;
   private final String module;
   private final Property old;
   private int mode = -1;

   ModuleBindMenu(C_85740840 parent, String module, Property old) {
      this.parent = parent;
      this.module = module;
      this.old = old;
   }

   public void m_41805697() {
      Snowy.instance.getBinds().migrateBinding(this.module, this.old);
      this.f_78519977.clear();
      int x = this.f_05230747 / 2 - 103, y = this.f_07021018 / 2 - 35;
      this.f_78519977.add(new C_85125467(0, x, y, 66, 20, "Regular"));
      this.f_78519977.add(new C_85125467(1, x + 70, y, 66, 20, "Hold"));
      this.f_78519977.add(new C_85125467(2, x + 140, y, 66, 20, "Back"));
   }

   public void m_93956703(int mouseX, int mouseY, float partial) {
      C_29058632.m_57734177(0, 0, this.f_05230747, this.f_07021018, 0xDD000000);
      int x = this.f_05230747 / 2 - 112, y = this.f_07021018 / 2 - 69;
      C_29058632.m_57734177(x, y, x + 224, y + 140, 0xF02B2B2B);
      C_29058632.m_57734177(x, y, x + 224, y + 2, 0xFF777777);
      this.m_50067982(this.f_11884601, "Binds · " + this.module, this.f_05230747 / 2, y + 10, 0xFFFFFFFF);
      this.m_50067982(this.f_11884601, this.mode < 0 ? "Choose Regular or Hold" : "Press a key for " + (this.mode == 0 ? "Regular" : "Hold"), this.f_05230747 / 2, y + 24, 0xFFCCCCCC);
      String[] entries = Snowy.instance.getBinds().multiBindings(this.module);
      if (entries.length == 0) this.m_50067982(this.f_11884601, "No keys bound", this.f_05230747 / 2, y + 68, 0xFFAAAAAA);
      for (int i = 0; i < entries.length && i < 4; i++) {
         String[] parts = entries[i].split(":", 2);
         if (parts.length != 2) continue;
         try {
            int code = Integer.parseInt(parts[0]);
            String name = code < 0 ? "Mouse " + (code + 101) : Keyboard.getKeyName(code);
            this.m_50067982(this.f_11884601, (name == null ? "Key " + code : name) + "  ·  " + (parts[1].equals("H") ? "Hold" : "Regular"), this.f_05230747 / 2, y + 68 + i * 10, 0xFFE3E3E3);
         } catch (NumberFormatException ignored) { }
      }
      if (entries.length > 4) this.m_50067982(this.f_11884601, "+" + (entries.length - 4) + " more", this.f_05230747 / 2, y + 108, 0xFFAAAAAA);
      this.m_50067982(this.f_11884601, "Press a bound key to remove", this.f_05230747 / 2, y + 116, 0xFFBBBBBB);
      this.m_50067982(this.f_11884601, "Backspace clears all", this.f_05230747 / 2, y + 126, 0xFFBBBBBB);
      super.m_93956703(mouseX, mouseY, partial);
   }

   protected void m_30778170(C_85125467 button) {
      if (button.f_92999450 == 2) this.f_78495264.m_52715402(this.parent);
      else this.mode = button.f_92999450;
   }

   protected void m_29116903(char typed, int key) {
      if (key == Keyboard.KEY_ESCAPE) { this.f_78495264.m_52715402(this.parent); return; }
      if (key == Keyboard.KEY_BACK) { Snowy.instance.getBinds().clearMultiBindings(this.module, this.old); return; }
      if (key <= 0) return;
      boolean exists = false;
      for (String entry : Snowy.instance.getBinds().multiBindings(this.module)) if (entry.startsWith(key + ":")) exists = true;
      if (exists || this.mode >= 0) Snowy.instance.getBinds().toggleMultiBinding(this.module, key, this.mode == 1, this.old);
   }

   public boolean m_94022149() { return false; }
}
