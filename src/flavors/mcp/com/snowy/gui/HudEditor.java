package com.snowy.gui;

import com.snowy.auth.S;
import java.io.IOException;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.input.Mouse;

public final class HudEditor extends GuiScreen {
   private final GuiScreen parent;
   private final HudMovable element;
   private final String name;
   private boolean dragging;
   private int grabX;
   private int grabY;

   HudEditor(GuiScreen var1, HudMovable var2, String var3) {
      this.parent = var1;
      this.element = var2;
      this.name = var3;
   }

   public void initGui() {
      this.buttonList.clear();
      this.buttonList.add(new GuiButton(0, this.width / 2 - 50, this.height - 28, 100, 20, S.d("88KZufv8XU4=", 1123841885)));
      this.buttonList.add(new GuiButton(1, this.width / 2 - 50, this.height - 52, 100, 20, S.d("c+6rAKFqwRLO4g==", -1541246282)));
   }

   public void drawScreen(int var1, int var2, float var3) {
      Gui.drawRect(0, 0, this.width, this.height, 1610612736);
      this.drawCenteredString(
         this.fontRendererObj,
         S.d("oVrhODmXga9q0IzZPmw=", 2028686718)
            + this.name
            + S.d("6I6A1z148tGtza48rsCFSobP9Z4/eYKiVXKDlsxLMKNSEMUSHg+Viw==", -1475374891)
            + (
               this.element.scalable()
                  ? S.d("cygXH18MOJRjk/QUQeXo/8A4fkLnV5KaiV0aYgcgfe89frIajGualHbq", -1054980144)
                     + Math.round(this.element.hudScale() * 100.0F)
                     + S.d("UDRJpQ==", 956959785)
                  : ""
            ),
         this.width / 2,
         12,
         -1
      );
      int[] var4 = this.box();
      float var5 = this.element.hudScale();
      GlStateManager.pushMatrix();
      GlStateManager.translate(var4[0], var4[1], 0.0F);
      GlStateManager.scale(var5, var5, 1.0F);
      this.element.drawPreview(this.fontRendererObj, 0, 0);
      GlStateManager.popMatrix();
      boolean var6 = this.dragging || Setting.inside(var1, var2, var4[0], var4[1], var4[2], var4[3]);
      int var7 = var6 ? Theme.ACCENT : -1862270977;
      Gui.drawRect(var4[0] - 1, var4[1] - 1, var4[0] + var4[2] + 1, var4[1], var7);
      Gui.drawRect(var4[0] - 1, var4[1] + var4[3], var4[0] + var4[2] + 1, var4[1] + var4[3] + 1, var7);
      Gui.drawRect(var4[0] - 1, var4[1], var4[0], var4[1] + var4[3], var7);
      Gui.drawRect(var4[0] + var4[2], var4[1], var4[0] + var4[2] + 1, var4[1] + var4[3], var7);
      super.drawScreen(var1, var2, var3);
   }

   private int[] box() {
      int[] var1 = this.element.previewSize(this.fontRendererObj);
      var1 = new int[]{Math.round(var1[0] * this.element.hudScale()), Math.round(var1[1] * this.element.hudScale())};
      int[] var2 = this.element.placeBox(this.width, this.height, var1[0], var1[1]);
      return new int[]{var2[0], var2[1], var1[0], var1[1]};
   }

   protected void mouseClicked(int var1, int var2, int var3) throws IOException {
      int[] var4 = this.box();
      if (var3 == 0 && Setting.inside(var1, var2, var4[0], var4[1], var4[2], var4[3])) {
         this.dragging = true;
         this.grabX = var1 - var4[0];
         this.grabY = var2 - var4[1];
      } else {
         super.mouseClicked(var1, var2, var3);
      }
   }

   protected void mouseClickMove(int var1, int var2, int var3, long var4) {
      if (this.dragging) {
         int[] var6 = this.box();
         int var7 = Math.max(0, Math.min(this.width - var6[2], var1 - this.grabX));
         int var8 = Math.max(0, Math.min(this.height - var6[3], var2 - this.grabY));
         this.element.moveBox(var7, var8, var6[2], var6[3], this.width, this.height);
      }
   }

   protected void mouseReleased(int var1, int var2, int var3) {
      if (this.dragging) {
         this.dragging = false;
         ClickGui.markDirty();
      }

      super.mouseReleased(var1, var2, var3);
   }

   public void handleMouseInput() throws IOException {
      super.handleMouseInput();
      int var1 = Mouse.getEventDWheel();
      if (var1 != 0 && this.element.scalable()) {
         float var2 = this.element.hudScale() + (var1 > 0 ? 0.1F : -0.1F);
         this.element.setHudScale(Math.max(0.5F, Math.min(2.0F, Math.round(var2 * 10.0F) / 10.0F)));
         ClickGui.markDirty();
      }
   }

   protected void actionPerformed(GuiButton var1) {
      if (var1.id == 0) {
         this.mc.displayGuiScreen(this.parent);
      } else if (var1.id == 1) {
         this.element.resetHud();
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
