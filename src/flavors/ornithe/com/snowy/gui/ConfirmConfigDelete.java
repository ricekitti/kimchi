package com.snowy.gui;

import net.minecraft.unmapped.C_29058632;
import net.minecraft.unmapped.C_85125467;
import net.minecraft.unmapped.C_85740840;

/** Requires a deliberate second action before deleting a saved config. */
final class ConfirmConfigDelete extends C_85740840 {
   private final C_85740840 parent;
   private final String config;
   private final Runnable delete;

   ConfirmConfigDelete(C_85740840 parent, String config, Runnable delete) {
      this.parent = parent;
      this.config = config;
      this.delete = delete;
   }

   public void m_05721067(boolean done, int progress) {}

   public void m_41805697() {
      this.f_78519977.clear();
      int y = this.f_07021018 / 2 + 13;
      this.f_78519977.add(new C_85125467(0, this.f_05230747 / 2 - 85, y, 80, 20, "Delete"));
      this.f_78519977.add(new C_85125467(1, this.f_05230747 / 2 + 5, y, 80, 20, "Cancel"));
   }

   public void m_93956703(int mouseX, int mouseY, float partial) {
      C_29058632.m_57734177(0, 0, this.f_05230747, this.f_07021018, 0xDD000000);
      this.m_50067982(this.f_11884601, "Delete config \"" + this.config + "\"?", this.f_05230747 / 2, this.f_07021018 / 2 - 23, -1);
      this.m_50067982(this.f_11884601, "This cannot be undone.", this.f_05230747 / 2, this.f_07021018 / 2 - 8, 0xFFB8B8B8);
      super.m_93956703(mouseX, mouseY, partial);
   }

   protected void m_30778170(C_85125467 button) {
      if (button.f_92999450 == 0) this.delete.run();
      this.f_78495264.m_52715402(this.parent);
   }

   protected void m_29116903(char typed, int key) {
      if (key == 1) this.f_78495264.m_52715402(this.parent);
   }

   public boolean m_94022149() { return false; }
}
