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

   public void func_73866_w_() {
      this.field_146292_n.clear();
      this.field_146292_n.add(new GuiButton(0, this.field_146294_l / 2 - 50, this.field_146295_m - 28, 100, 20, S.d("MdMurHY/OQ8=", -1734608197)));
      this.field_146292_n.add(new GuiButton(1, this.field_146294_l / 2 - 50, this.field_146295_m - 52, 100, 20, S.d("nK0ddbEcOv/3gQ==", 1335953586)));
   }

   public void func_73863_a(int var1, int var2, float var3) {
      Gui.func_73734_a(0, 0, this.field_146294_l, this.field_146295_m, 1610612736);
      this.func_73732_a(
         this.field_146289_q,
         S.d("CZpnlmPQaVSmWZOeiew=", -132028602)
            + this.name
            + S.d("2iC8BuXQsjXnRKI8R9nmZiQzhnjNjdKMZBW8PczvNOywFSeGIBV3Hg==", -196137830)
            + (
               this.element.scalable()
                  ? S.d("0qrjVM5xrJg766NulevCcfrNnyiA6z7XYdQOfqnwcjuG4tXnLF2xf+iM", 412135320)
                     + Math.round(this.element.hudScale() * 100.0F)
                     + S.d("Ddy3OQ==", -368856697)
                  : ""
            ),
         this.field_146294_l / 2,
         12,
         -1
      );
      int[] var4 = this.box();
      float var5 = this.element.hudScale();
      GlStateManager.func_179094_E();
      GlStateManager.func_179109_b(var4[0], var4[1], 0.0F);
      GlStateManager.func_179152_a(var5, var5, 1.0F);
      this.element.drawPreview(this.field_146289_q, 0, 0);
      GlStateManager.func_179121_F();
      boolean var6 = this.dragging || Setting.inside(var1, var2, var4[0], var4[1], var4[2], var4[3]);
      int var7 = var6 ? Theme.ACCENT : -1862270977;
      Gui.func_73734_a(var4[0] - 1, var4[1] - 1, var4[0] + var4[2] + 1, var4[1], var7);
      Gui.func_73734_a(var4[0] - 1, var4[1] + var4[3], var4[0] + var4[2] + 1, var4[1] + var4[3] + 1, var7);
      Gui.func_73734_a(var4[0] - 1, var4[1], var4[0], var4[1] + var4[3], var7);
      Gui.func_73734_a(var4[0] + var4[2], var4[1], var4[0] + var4[2] + 1, var4[1] + var4[3], var7);
      super.func_73863_a(var1, var2, var3);
   }

   private int[] box() {
      int[] var1 = this.element.previewSize(this.field_146289_q);
      var1 = new int[]{Math.round(var1[0] * this.element.hudScale()), Math.round(var1[1] * this.element.hudScale())};
      int[] var2 = this.element.placeBox(this.field_146294_l, this.field_146295_m, var1[0], var1[1]);
      return new int[]{var2[0], var2[1], var1[0], var1[1]};
   }

   protected void func_73864_a(int var1, int var2, int var3) throws IOException {
      int[] var4 = this.box();
      if (var3 == 0 && Setting.inside(var1, var2, var4[0], var4[1], var4[2], var4[3])) {
         this.dragging = true;
         this.grabX = var1 - var4[0];
         this.grabY = var2 - var4[1];
      } else {
         super.func_73864_a(var1, var2, var3);
      }
   }

   protected void func_146273_a(int var1, int var2, int var3, long var4) {
      if (this.dragging) {
         int[] var6 = this.box();
         int var7 = Math.max(0, Math.min(this.field_146294_l - var6[2], var1 - this.grabX));
         int var8 = Math.max(0, Math.min(this.field_146295_m - var6[3], var2 - this.grabY));
         this.element.moveBox(var7, var8, var6[2], var6[3], this.field_146294_l, this.field_146295_m);
      }
   }

   protected void func_146286_b(int var1, int var2, int var3) {
      if (this.dragging) {
         this.dragging = false;
         ClickGui.markDirty();
      }

      super.func_146286_b(var1, var2, var3);
   }

   public void func_146274_d() throws IOException {
      super.func_146274_d();
      int var1 = Mouse.getEventDWheel();
      if (var1 != 0 && this.element.scalable()) {
         float var2 = this.element.hudScale() + (var1 > 0 ? 0.1F : -0.1F);
         this.element.setHudScale(Math.max(0.5F, Math.min(2.0F, Math.round(var2 * 10.0F) / 10.0F)));
         ClickGui.markDirty();
      }
   }

   protected void func_146284_a(GuiButton var1) {
      if (var1.field_146127_k == 0) {
         this.field_146297_k.func_147108_a(this.parent);
      } else if (var1.field_146127_k == 1) {
         this.element.resetHud();
         ClickGui.markDirty();
      }
   }

   protected void func_73869_a(char var1, int var2) {
      if (var2 == 1) {
         this.field_146297_k.func_147108_a(this.parent);
      }
   }

   public boolean func_73868_f() {
      return false;
   }
}
