package com.snowy.gui;

import net.minecraft.obf.avp;
import net.minecraft.obf.avs;
import net.minecraft.obf.axu;

/** Requires a deliberate second action before deleting a saved config. */
final class ConfirmConfigDelete extends axu {
   private final axu parent;
   private final String config;
   private final Runnable delete;

   ConfirmConfigDelete(axu parent, String config, Runnable delete) {
      this.parent = parent;
      this.config = config;
      this.delete = delete;
   }

   public void b() {
      this.n.clear();
      int y = this.m / 2 + 13;
      this.n.add(new avs(0, this.l / 2 - 85, y, 80, 20, "Delete"));
      this.n.add(new avs(1, this.l / 2 + 5, y, 80, 20, "Cancel"));
   }

   public void a(int mouseX, int mouseY, float partial) {
      avp.a(0, 0, this.l, this.m, 0xDD000000);
      this.a(this.q, "Delete config \"" + this.config + "\"?", this.l / 2, this.m / 2 - 23, -1);
      this.a(this.q, "This cannot be undone.", this.l / 2, this.m / 2 - 8, 0xFFB8B8B8);
      super.a(mouseX, mouseY, partial);
   }

   protected void a(avs button) {
      if (button.k == 0) this.delete.run();
      this.j.a(this.parent);
   }

   protected void a(char typed, int key) {
      if (key == 1) this.j.a(this.parent);
   }

   public boolean d() { return false; }
}
