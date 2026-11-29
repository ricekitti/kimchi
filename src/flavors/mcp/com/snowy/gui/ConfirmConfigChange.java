package com.snowy.gui;

import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

/** Confirms changes that replace the current settings or a saved profile. */
final class ConfirmConfigChange extends GuiScreen {
   private final GuiScreen parent;
   private final String name;
   private final boolean saving;
   private final Runnable confirm;

   ConfirmConfigChange(GuiScreen parent, String name, boolean saving, Runnable confirm) {
      this.parent = parent;
      this.name = name;
      this.saving = saving;
      this.confirm = confirm;
   }

   public void initGui() {
      this.buttonList.clear();
      int y = this.height / 2 + 14;
      this.buttonList.add(new GuiButton(0, this.width / 2 - 90, y, 85, 20, saving ? "Overwrite" : "Load"));
      this.buttonList.add(new GuiButton(1, this.width / 2 + 5, y, 85, 20, "Cancel"));
   }

   public void drawScreen(int mouseX, int mouseY, float partial) {
      Gui.drawRect(0, 0, this.width, this.height, 0xDD000000);
      this.drawCenteredString(this.fontRendererObj, (saving ? "Overwrite saved config " : "Load config ") + "\"" + this.name + "\"?", this.width / 2, this.height / 2 - 23, -1);
      this.drawCenteredString(this.fontRendererObj, saving ? "The saved settings will be replaced." : "Current settings will be replaced.", this.width / 2, this.height / 2 - 8, 0xFFB8B8B8);
      super.drawScreen(mouseX, mouseY, partial);
   }

   protected void actionPerformed(GuiButton button) {
      if (button.id == 0) this.confirm.run();
      this.mc.displayGuiScreen(this.parent);
   }

   protected void keyTyped(char typed, int key) {
      if (key == 1) this.mc.displayGuiScreen(this.parent);
   }

   public boolean doesGuiPauseGame() { return false; }
}
