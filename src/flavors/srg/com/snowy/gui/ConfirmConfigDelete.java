package com.snowy.gui;

import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

/** Requires a deliberate second action before deleting a saved config. */
final class ConfirmConfigDelete extends GuiScreen {
   private final GuiScreen parent;
   private final String config;
   private final Runnable delete;

   ConfirmConfigDelete(GuiScreen parent, String config, Runnable delete) {
      this.parent = parent;
      this.config = config;
      this.delete = delete;
   }

   public void func_73866_w_() {
      this.field_146292_n.clear();
      int y = this.field_146295_m / 2 + 13;
      this.field_146292_n.add(new GuiButton(0, this.field_146294_l / 2 - 85, y, 80, 20, "Delete"));
      this.field_146292_n.add(new GuiButton(1, this.field_146294_l / 2 + 5, y, 80, 20, "Cancel"));
   }

   public void func_73863_a(int mouseX, int mouseY, float partial) {
      Gui.func_73734_a(0, 0, this.field_146294_l, this.field_146295_m, 0xDD000000);
      this.func_73732_a(this.field_146289_q, "Delete config \"" + this.config + "\"?", this.field_146294_l / 2, this.field_146295_m / 2 - 23, -1);
      this.func_73732_a(this.field_146289_q, "This cannot be undone.", this.field_146294_l / 2, this.field_146295_m / 2 - 8, 0xFFB8B8B8);
      super.func_73863_a(mouseX, mouseY, partial);
   }

   protected void func_146284_a(GuiButton button) {
      if (button.field_146127_k == 0) this.delete.run();
      this.field_146297_k.func_147108_a(this.parent);
   }

   protected void func_73869_a(char typed, int key) {
      if (key == 1) this.field_146297_k.func_147108_a(this.parent);
   }

   public boolean func_73868_f() { return false; }
}
