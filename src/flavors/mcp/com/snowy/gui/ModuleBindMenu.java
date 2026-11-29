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

   public void initGui() {
      Snowy.instance.getBinds().migrateBinding(this.module, this.old);
      this.buttonList.clear();
      int x = this.width / 2 - 103, y = this.height / 2 - 35;
      this.buttonList.add(new GuiButton(0, x, y, 66, 20, "Regular"));
      this.buttonList.add(new GuiButton(1, x + 70, y, 66, 20, "Hold"));
      this.buttonList.add(new GuiButton(2, x + 140, y, 66, 20, "Back"));
   }

   public void drawScreen(int mouseX, int mouseY, float partial) {
      Gui.drawRect(0, 0, this.width, this.height, 0xDD000000);
      int x = this.width / 2 - 112, y = this.height / 2 - 69;
      Gui.drawRect(x, y, x + 224, y + 140, 0xF02B2B2B);
      Gui.drawRect(x, y, x + 224, y + 2, 0xFF777777);
      this.drawCenteredString(this.fontRendererObj, "Binds · " + this.module, this.width / 2, y + 10, 0xFFFFFFFF);
      this.drawCenteredString(this.fontRendererObj, this.mode < 0 ? "Choose Regular or Hold" : "Press a key for " + (this.mode == 0 ? "Regular" : "Hold"), this.width / 2, y + 24, 0xFFCCCCCC);
      String[] entries = Snowy.instance.getBinds().multiBindings(this.module);
      if (entries.length == 0) this.drawCenteredString(this.fontRendererObj, "No keys bound", this.width / 2, y + 68, 0xFFAAAAAA);
      for (int i = 0; i < entries.length && i < 4; i++) {
         String[] parts = entries[i].split(":", 2);
         if (parts.length != 2) continue;
         try {
            int code = Integer.parseInt(parts[0]);
            String name = code < 0 ? "Mouse " + (code + 101) : Keyboard.getKeyName(code);
            this.drawCenteredString(this.fontRendererObj, (name == null ? "Key " + code : name) + "  ·  " + (parts[1].equals("H") ? "Hold" : "Regular"), this.width / 2, y + 68 + i * 10, 0xFFE3E3E3);
         } catch (NumberFormatException ignored) { }
      }
      if (entries.length > 4) this.drawCenteredString(this.fontRendererObj, "+" + (entries.length - 4) + " more", this.width / 2, y + 108, 0xFFAAAAAA);
      this.drawCenteredString(this.fontRendererObj, "Press a bound key to remove", this.width / 2, y + 116, 0xFFBBBBBB);
      this.drawCenteredString(this.fontRendererObj, "Backspace clears all", this.width / 2, y + 126, 0xFFBBBBBB);
      super.drawScreen(mouseX, mouseY, partial);
   }

   protected void actionPerformed(GuiButton button) {
      if (button.id == 2) this.mc.displayGuiScreen(this.parent);
      else this.mode = button.id;
   }

   protected void keyTyped(char typed, int key) {
      if (key == Keyboard.KEY_ESCAPE) { this.mc.displayGuiScreen(this.parent); return; }
      if (key == Keyboard.KEY_BACK) { Snowy.instance.getBinds().clearMultiBindings(this.module, this.old); return; }
      if (key <= 0) return;
      boolean exists = false;
      for (String entry : Snowy.instance.getBinds().multiBindings(this.module)) if (entry.startsWith(key + ":")) exists = true;
      if (exists || this.mode >= 0) Snowy.instance.getBinds().toggleMultiBinding(this.module, key, this.mode == 1, this.old);
   }

   public boolean doesGuiPauseGame() { return false; }
}
