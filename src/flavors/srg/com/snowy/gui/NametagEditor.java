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
   private static final String SAMPLE = S.d("ypHh2gg4KcnUTKJJP+v+KuC60N8zS1oQsemhNgWlaac=", -626075149);
   private static final int RANGE_PX = 90;
   private boolean dragging;

   NametagEditor(GuiScreen var1) {
      this.parent = var1;
   }

   public void func_73866_w_() {
      this.field_146292_n.clear();
      this.field_146292_n.add(new GuiButton(0, this.field_146294_l / 2 - 50, this.field_146295_m - 28, 100, 20, S.d("BEg03Va6Jb4=", -1748883618)));
      this.field_146292_n.add(new GuiButton(1, this.field_146294_l / 2 - 50, this.field_146295_m - 52, 100, 20, S.d("FHyw5mthFgyjUA==", 1755493057)));
   }

   private int entityCx() {
      return this.field_146294_l / 2;
   }

   private int entityFeetY() {
      return this.field_146295_m / 2 + 60;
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

   public void func_73863_a(int var1, int var2, float var3) {
      Gui.func_73734_a(0, 0, this.field_146294_l, this.field_146295_m, -1879048192);
      this.func_73732_a(
         this.field_146289_q,
         S.d("qqCfsf/OHya7DcH6FBM+Ve5tpBLeaI/YqtpXAf/bghSbe9LPmeimxDZv5y7BPMFPOHDla5TBnwY/x8Mmws+DeQ==", -855015615)
            + AboveNametag.heightValue()
            + S.d("LNPSXEn6AdTicPrkNg9C9F51UJKmnsqIGbjB3epCdvKjy5iDoYXXzIw4MOvoEGs6", -1474353303)
            + AboveNametag.scaleValue()
            + S.d("XUweqQ==", 999919),
         this.field_146294_l / 2,
         12,
         -1
      );
      if (this.field_146297_k.field_71439_g != null) {
         GuiInventory.func_147046_a(
            this.entityCx(), this.entityFeetY(), this.entityScale(), this.entityCx() - var1, this.headY() - var2, this.field_146297_k.field_71439_g
         );
      }

      float var4 = this.textScale();
      int var5 = this.lineY();
      int var6 = Math.round(this.field_146289_q.func_78256_a(S.d("ZeKk7K4ET6odknQWVTcxdCQ+Ia6ClhkCO4gk5YbkVOY=", 1953895695)) * var4);
      int var7 = this.entityCx() - var6 / 2;
      Gui.func_73734_a(var7 - 2, var5 - 2, var7 + var6 + 2, var5 + Math.round(9.0F * var4) + 1, -1879048192);
      GlStateManager.func_179094_E();
      GlStateManager.func_179109_b(this.entityCx(), var5, 0.0F);
      GlStateManager.func_179152_a(var4, var4, 1.0F);
      this.field_146289_q
         .func_175063_a(
            S.d("I8zSuNUf1MIap9+qfFGXPftTFT14jgmxsEQC1CdnDHQ=", 1589843399),
            -this.field_146289_q.func_78256_a(S.d("DcJXjW2wiak2PyzLQB5S5p9tWT8aWQ/29s+L+p6HQs4=", 1221797372)) / 2.0F,
            0.0F,
            -1
         );
      GlStateManager.func_179121_F();
      int var8 = this.dragging ? Theme.ACCENT : -1862270977;
      Gui.func_73734_a(var7 - 3, var5 - 3, var7 + var6 + 3, var5 - 2, var8);
      Gui.func_73734_a(var7 - 3, var5 + Math.round(9.0F * var4) + 1, var7 + var6 + 3, var5 + Math.round(9.0F * var4) + 2, var8);
      super.func_73863_a(var1, var2, var3);
   }

   protected void func_73864_a(int var1, int var2, int var3) throws IOException {
      if (var3 == 0 && Math.abs(var2 - this.lineY()) <= 20) {
         this.dragging = true;
      } else {
         super.func_73864_a(var1, var2, var3);
      }
   }

   protected void func_146273_a(int var1, int var2, int var3, long var4) {
      if (this.dragging) {
         AboveNametag.setHeightValue(Math.round((this.headY() - var2) / 90.0F * 200.0F));
         ClickGui.markDirty();
      }
   }

   protected void func_146286_b(int var1, int var2, int var3) {
      this.dragging = false;
      super.func_146286_b(var1, var2, var3);
   }

   public void func_146274_d() throws IOException {
      super.func_146274_d();
      int var1 = Mouse.getEventDWheel();
      if (var1 != 0) {
         AboveNametag.setScaleValue(AboveNametag.scaleValue() + (var1 > 0 ? 5 : -5));
         ClickGui.markDirty();
      }
   }

   protected void func_146284_a(GuiButton var1) {
      if (var1.field_146127_k == 0) {
         this.field_146297_k.func_147108_a(this.parent);
      } else if (var1.field_146127_k == 1) {
         AboveNametag.setHeightValue(80);
         AboveNametag.setScaleValue(100);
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
