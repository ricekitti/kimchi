package com.snowy.gui;

import com.snowy.auth.S;
import com.snowy.z.Recovered_35;
import com.snowy.z.Recovered_3p;
import java.io.IOException;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

public final class OverlayEditor extends GuiScreen {
   private final GuiScreen parent;
   private final Recovered_35 config;
   private boolean dragging;
   private int grabX;
   private int grabY;
   private float[] box = new float[4];

   OverlayEditor(GuiScreen var1, Recovered_35 var2) {
      this.parent = var1;
      this.config = var2;
   }

   public void initGui() {
      this.buttonList.clear();
      this.buttonList.add(new GuiButton(0, this.width / 2 - 50, this.height - 28, 100, 20, S.d("6PByIFd+NfM=", 1057099489)));
      this.buttonList.add(new GuiButton(1, this.width / 2 - 50, this.height - 52, 100, 20, S.d("w23MJKKUTOVJDw==", 552749857)));
   }

   public void drawScreen(int var1, int var2, float var3) {
      Gui.drawRect(0, 0, this.width, this.height, 1610612736);
      this.drawCenteredString(
         this.fontRendererObj,
         S.d("Ji8SB+HAmNdeTOTrjDSaDwrevF7BRiu0jxyvSZxAzTKbUE+U7UPSWDW4ZSIutY11DXs2XpkJ5L0WYM4PPWEhF85eKNB1lS7fvwMvRw==", 1862221211),
         this.width / 2,
         this.height - 44,
         -1
      );
      this.box = Recovered_3p.renderPreview(this.config);
      boolean var4 = this.dragging || this.inBox(var1, var2);
      int var5 = var4 ? Theme.ACCENT : -1862270977;
      int var6 = (int)Math.floor(this.box[0]);
      int var7 = (int)Math.floor(this.box[1]);
      int var8 = (int)Math.ceil(this.box[2]);
      int var9 = (int)Math.ceil(this.box[3]);
      Gui.drawRect(var6 - 2, var7 - 2, var8 + 2, var7 - 1, var5);
      Gui.drawRect(var6 - 2, var9 + 1, var8 + 2, var9 + 2, var5);
      Gui.drawRect(var6 - 2, var7 - 1, var6 - 1, var9 + 1, var5);
      Gui.drawRect(var8 + 1, var7 - 1, var8 + 2, var9 + 1, var5);
      super.drawScreen(var1, var2, var3);
   }

   private boolean inBox(int var1, int var2) {
      return var1 >= this.box[0] && var1 < this.box[2] && var2 >= this.box[1] && var2 < this.box[3];
   }

   protected void mouseClicked(int var1, int var2, int var3) throws IOException {
      if (var3 == 0 && this.inBox(var1, var2)) {
         this.dragging = true;
         this.grabX = var1 - this.config.getOverlayX();
         this.grabY = var2 - this.config.getOverlayY();
      } else {
         super.mouseClicked(var1, var2, var3);
      }
   }

   protected void mouseClickMove(int var1, int var2, int var3, long var4) {
      if (this.dragging) {
         int var6 = Math.round(this.box[2] - this.box[0]);
         int var7 = Math.round(this.box[3] - this.box[1]);
         int var8 = Math.max(0, Math.min(this.width - var6, var1 - this.grabX));
         int var9 = Math.max(0, Math.min(this.height - var7, var2 - this.grabY));
         this.config.setOverlayPosition(var8, var9);
      }
   }

   protected void mouseReleased(int var1, int var2, int var3) {
      if (this.dragging) {
         this.dragging = false;
         ClickGui.markDirty();
      }

      super.mouseReleased(var1, var2, var3);
   }

   protected void actionPerformed(GuiButton var1) {
      if (var1.id == 0) {
         this.mc.displayGuiScreen(this.parent);
      } else if (var1.id == 1) {
         this.config.setOverlayPosition(12, 12);
         ClickGui.markDirty();
      }
   }

   protected void keyTyped(char var1, int var2) {
      if (var2 == 1) {
         this.mc.displayGuiScreen(this.parent);
      }
   }

   public boolean doesGuiPauseGame() {
      return false;
   }
}
