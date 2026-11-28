package com.snowy.gui;

import com.snowy.auth.S;
import com.snowy.util.AboveNametag;
import java.io.IOException;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.input.Mouse;

public final class NametagEditor extends GuiScreen {
   private final GuiScreen parent;
   private static final String SAMPLE = S.d("4S9cgk3HQu3ZCD5v8gK7uChI8ccH6MZ2gY6n99GupuY=", 767655503);
   private static final int RANGE_PX = 90;
   private boolean dragging;

   NametagEditor(GuiScreen var1) {
      this.parent = var1;
   }

   public void initGui() {
      this.buttonList.clear();
      this.buttonList.add(new GuiButton(0, this.width / 2 - 50, this.height - 28, 100, 20, S.d("9B7CZkJIzxA=", 2010120128)));
      this.buttonList.add(new GuiButton(1, this.width / 2 - 50, this.height - 52, 100, 20, S.d("+SYRDJZ+Q/8DLA==", -662606366)));
   }

   private int entityCx() {
      return this.width / 2;
   }

   private int entityFeetY() {
      return this.height / 2 + 60;
   }

   private int entityScale() {
      return 60;
   }

   private int headY() {
      return this.entityFeetY() - this.entityScale() * 2;
   }

   private int lineY() {
      return this.headY() - Math.round(AboveNametag.heightValue() / 200.0F * 90.0F);
   }

   private float textScale() {
      return AboveNametag.scaleValue() / 100.0F;
   }

   public void drawScreen(int var1, int var2, float var3) {
      Gui.drawRect(0, 0, this.width, this.height, -1879048192);
      this.drawCenteredString(
         this.fontRendererObj,
         S.d("snbC6PG5k9V6oHhbmY3qntb/2YvxYx+H5s14MBG2+No6C77FibLWhFFVNxHY1o0XNCMW/jyjQe2Iyz/2KJUw7Q==", 237327282)
            + AboveNametag.heightValue()
            + S.d("n1h6VqcACiJa5U+FYvvtpSwaaAZeCUizLzBFSmugIbzOwXkV8W4dVccTRCeQcbGc", 232156496)
            + AboveNametag.scaleValue()
            + S.d("zCOOpg==", 1206519980),
         this.width / 2,
         12,
         -1
      );
      if (this.mc.thePlayer != null) {
         GuiInventory.drawEntityOnScreen(
            this.entityCx(), this.entityFeetY(), this.entityScale(), this.entityCx() - var1, this.headY() - var2, this.mc.thePlayer
         );
      }

      float var4 = this.textScale();
      int var5 = this.lineY();
      int var6 = Math.round(this.fontRendererObj.getStringWidth(S.d("jmP6ktx2EIIkOGu5m7Yjsu7Dr/kYw6YsokXbST0eZEg=", 793509610)) * var4);
      int var7 = this.entityCx() - var6 / 2;
      Gui.drawRect(var7 - 2, var5 - 2, var7 + var6 + 2, var5 + Math.round(9.0F * var4) + 1, -1879048192);
      GlStateManager.pushMatrix();
      GlStateManager.translate(this.entityCx(), var5, 0.0F);
      GlStateManager.scale(var4, var4, 1.0F);
      this.fontRendererObj
         .drawStringWithShadow(
            S.d("7EFnA2vX9drJpFKLmHsvWNJv58TkUkf2/7NBFqBh/n8=", 564147465),
            -this.fontRendererObj.getStringWidth(S.d("OWVtTbafpkq00ke9aCoSSnW9zgS1fd6iGIYzL2QqlOc=", 22274888)) / 2.0F,
            0.0F,
            -1
         );
      GlStateManager.popMatrix();
      int var8 = this.dragging ? Theme.ACCENT : -1862270977;
      Gui.drawRect(var7 - 3, var5 - 3, var7 + var6 + 3, var5 - 2, var8);
      Gui.drawRect(var7 - 3, var5 + Math.round(9.0F * var4) + 1, var7 + var6 + 3, var5 + Math.round(9.0F * var4) + 2, var8);
      super.drawScreen(var1, var2, var3);
   }

   protected void mouseClicked(int var1, int var2, int var3) throws IOException {
      if (var3 == 0 && Math.abs(var2 - this.lineY()) <= 20) {
         this.dragging = true;
      } else {
         super.mouseClicked(var1, var2, var3);
      }
   }

   protected void mouseClickMove(int var1, int var2, int var3, long var4) {
      if (this.dragging) {
         AboveNametag.setHeightValue(Math.round((this.headY() - var2) / 90.0F * 200.0F));
         ClickGui.markDirty();
      }
   }

   protected void mouseReleased(int var1, int var2, int var3) {
      this.dragging = false;
      super.mouseReleased(var1, var2, var3);
   }

   public void handleMouseInput() throws IOException {
      super.handleMouseInput();
      int var1 = Mouse.getEventDWheel();
      if (var1 != 0) {
         AboveNametag.setScaleValue(AboveNametag.scaleValue() + (var1 > 0 ? 5 : -5));
         ClickGui.markDirty();
      }
   }

   protected void actionPerformed(GuiButton var1) {
      if (var1.id == 0) {
         this.mc.displayGuiScreen(this.parent);
      } else if (var1.id == 1) {
         AboveNametag.setHeightValue(80);
         AboveNametag.setScaleValue(100);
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
