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

   public void initGui() {
      this.buttonList.clear();
      int y = this.height / 2 + 13;
      this.buttonList.add(new GuiButton(0, this.width / 2 - 85, y, 80, 20, "Delete"));
      this.buttonList.add(new GuiButton(1, this.width / 2 + 5, y, 80, 20, "Cancel"));
   }

   public void drawScreen(int mouseX, int mouseY, float partial) {
      Gui.drawRect(0, 0, this.width, this.height, 0xDD000000);
      this.drawCenteredString(this.fontRendererObj, "Delete config \"" + this.config + "\"?", this.width / 2, this.height / 2 - 23, -1);
      this.drawCenteredString(this.fontRendererObj, "This cannot be undone.", this.width / 2, this.height / 2 - 8, 0xFFB8B8B8);
      super.drawScreen(mouseX, mouseY, partial);
   }

   protected void actionPerformed(GuiButton button) {
      if (button.id == 0) this.delete.run();
      this.mc.displayGuiScreen(this.parent);
   }

   protected void keyTyped(char typed, int key) {
      if (key == 1) this.mc.displayGuiScreen(this.parent);
   }

   public boolean doesGuiPauseGame() { return false; }
}
