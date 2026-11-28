package com.snowy.gui;

import com.snowy.auth.S;
import com.snowy.z.Recovered_1l;
import java.io.IOException;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import org.lwjgl.input.Mouse;

public final class BedPanelEditor extends GuiScreen {
   private static final float BED_SCALE = 46.0F;
   private final GuiScreen parent;
   private boolean dragging;
   private int grabMouseY;
   private int grabOffset;
   private float[] box = new float[4];

   BedPanelEditor(GuiScreen var1) {
      this.parent = var1;
   }

   public void initGui() {
      this.buttonList.clear();
      this.buttonList.add(new GuiButton(0, this.width / 2 - 50, this.height - 28, 100, 20, S.d("0SJpZg/a0Qw=", -1994997620)));
      this.buttonList.add(new GuiButton(1, this.width / 2 - 50, this.height - 52, 100, 20, S.d("QC9H+PJi9212iQ==", -1347129563)));
   }

   private int anchorX() {
      return this.width / 2;
   }

   private int anchorY() {
      return this.height / 2 + 30;
   }

   public void drawScreen(int var1, int var2, float var3) {
      Gui.drawRect(0, 0, this.width, this.height, 1610612736);
      this.drawCenteredString(
         this.fontRendererObj,
         S.d("nn5UVoGGr1PW+wX1/L0PKGdvo/Sx+NVg8zI0c7lrERyHPQO1q4ZX1KvgPAsnomyMyBS65/VuMC8WlRsZZs+8R4dhv1KOOP/2odpspWpM7r7w5tTBuehuP62tj78QEA==", -1923169873),
         this.width / 2,
         18,
         -1
      );
      Recovered_1l var4 = Recovered_1l.get();
      if (var4 == null) {
         super.drawScreen(var1, var2, var3);
      } else {
         BlockScene var5 = new BlockScene(0.0F, 0.0F, 46.0F, 1.0F, 0.28F, 0.5F).pinned(1.0F, 1.15F, 0.5F, this.anchorX(), this.anchorY());
         var5.begin();
         var5.bed();
         var4.drawSampleBox();
         var5.end();
         float var6 = this.anchorY();

         for (float[] var10 : new float[][]{{0.0F, 0.0F, 0.0F}, {2.0F, 0.0F, 0.0F}, {0.0F, 0.0F, 1.0F}, {2.0F, 0.0F, 1.0F}}) {
            var6 = Math.max(var6, var5.project(var10[0], var10[1], var10[2])[1]);
         }

         this.drawCenteredString(this.fontRendererObj, S.d("1tMGO+30VTZdVC6A+rNppRG+IybrG2jhzvk=", 1909061959), this.anchorX(), Math.round(var6) + 4, -1);
         this.box = var4.drawPreviewPanel(this.mc, this.anchorX(), this.anchorY());
         boolean var13 = this.dragging || this.inBox(var1, var2);
         int var14 = var13 ? Theme.ACCENT : -1862270977;
         int var15 = (int)Math.floor(this.box[0]);
         int var16 = (int)Math.floor(this.box[1]);
         int var11 = (int)Math.ceil(this.box[2]);
         int var12 = (int)Math.ceil(this.box[3]);
         Gui.drawRect(var15 - 2, var16 - 2, var11 + 2, var16 - 1, var14);
         Gui.drawRect(var15 - 2, var12 + 1, var11 + 2, var12 + 2, var14);
         Gui.drawRect(var15 - 2, var16 - 1, var15 - 1, var12 + 1, var14);
         Gui.drawRect(var11 + 1, var16 - 1, var11 + 2, var12 + 1, var14);
         this.drawCenteredString(
            this.fontRendererObj,
            S.d("gk7DVddtwj+DTkSmJKpgD/PcCrbXKw==", -395353445)
               + var4.panelOffsetProp().getInt(0)
               + S.d("xKSTJBGRfLwmqRLf8hufS3x+eN1AE5ZfZ50=", -1477887448)
               + String.format(S.d("g5H/+YoDXek=", 879152903), var4.panelScaleProp().getDouble(1.0)),
            this.width / 2,
            32,
            -1
         );
         super.drawScreen(var1, var2, var3);
      }
   }

   private boolean inBox(int var1, int var2) {
      return var1 >= this.box[0] - 2.0F && var1 <= this.box[2] + 2.0F && var2 >= this.box[1] - 2.0F && var2 <= this.box[3] + 2.0F;
   }

   protected void mouseClicked(int var1, int var2, int var3) throws IOException {
      Recovered_1l var4 = Recovered_1l.get();
      if (var3 == 0 && var4 != null && this.inBox(var1, var2)) {
         this.dragging = true;
         this.grabMouseY = var2;
         this.grabOffset = var4.panelOffsetProp().getInt(0);
      } else {
         super.mouseClicked(var1, var2, var3);
      }
   }

   protected void mouseClickMove(int var1, int var2, int var3, long var4) {
      Recovered_1l var6 = Recovered_1l.get();
      if (this.dragging && var6 != null) {
         int var7 = Math.max(-30, Math.min(120, this.grabOffset + (this.grabMouseY - var2)));
         var6.panelOffsetProp().set(var7);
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
      Recovered_1l var2 = Recovered_1l.get();
      if (var1 != 0 && var2 != null) {
         double var3 = var2.panelScaleProp().getDouble(1.0) + (var1 > 0 ? 0.05 : -0.05);
         var3 = Math.max(0.5, Math.min(2.0, Math.round(var3 * 100.0) / 100.0));
         var2.panelScaleProp().set(var3);
         ClickGui.markDirty();
      }
   }

   protected void actionPerformed(GuiButton var1) {
      Recovered_1l var2 = Recovered_1l.get();
      if (var1.id == 0) {
         this.mc.displayGuiScreen(this.parent);
      } else if (var1.id == 1 && var2 != null) {
         var2.panelOffsetProp().set(0);
         var2.panelScaleProp().set(1.0);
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
