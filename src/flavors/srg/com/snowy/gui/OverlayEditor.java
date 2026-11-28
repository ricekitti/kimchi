package com.snowy.gui;

import com.snowy.auth.S;
import com.snowy.z.Recovered_1w;
import com.snowy.z.g;
import java.io.IOException;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

public final class OverlayEditor extends GuiScreen {
   private final GuiScreen parent;
   private final Recovered_1w config;
   private boolean dragging;
   private int grabX;
   private int grabY;
   private float[] box = new float[4];

   OverlayEditor(GuiScreen var1, Recovered_1w var2) {
      this.parent = var1;
      this.config = var2;
   }

   public void func_73866_w_() {
      this.field_146292_n.clear();
      this.field_146292_n.add(new GuiButton(0, this.field_146294_l / 2 - 50, this.field_146295_m - 28, 100, 20, S.d("7HH/xvhpcWo=", -1077947190)));
      this.field_146292_n.add(new GuiButton(1, this.field_146294_l / 2 - 50, this.field_146295_m - 52, 100, 20, S.d("u/lWvqLXwLSldQ==", 1231582750)));
   }

   public void func_73863_a(int var1, int var2, float var3) {
      Gui.func_73734_a(0, 0, this.field_146294_l, this.field_146295_m, 1610612736);
      this.func_73732_a(
         this.field_146289_q,
         S.d("xbz8SDzN8zuHg6ZRw4clkFXeFFJo+vzqNutayHkTL+j39YOx8XxzUvLhDlEgFHinq0loOJ41K18VLzD9xr+zoPENilyjz7mwJMfwkw==", 1927488582),
         this.field_146294_l / 2,
         this.field_146295_m - 44,
         -1
      );
      this.box = g.renderPreview(this.config);
      boolean var4 = this.dragging || this.inBox(var1, var2);
      int var5 = var4 ? Theme.ACCENT : -1862270977;
      int var6 = (int)Math.floor(this.box[0]);
      int var7 = (int)Math.floor(this.box[1]);
      int var8 = (int)Math.ceil(this.box[2]);
      int var9 = (int)Math.ceil(this.box[3]);
      Gui.func_73734_a(var6 - 2, var7 - 2, var8 + 2, var7 - 1, var5);
      Gui.func_73734_a(var6 - 2, var9 + 1, var8 + 2, var9 + 2, var5);
      Gui.func_73734_a(var6 - 2, var7 - 1, var6 - 1, var9 + 1, var5);
      Gui.func_73734_a(var8 + 1, var7 - 1, var8 + 2, var9 + 1, var5);
      super.func_73863_a(var1, var2, var3);
   }

   private boolean inBox(int var1, int var2) {
      return var1 >= this.box[0] && var1 < this.box[2] && var2 >= this.box[1] && var2 < this.box[3];
   }

   protected void func_73864_a(int var1, int var2, int var3) throws IOException {
      if (var3 == 0 && this.inBox(var1, var2)) {
         this.dragging = true;
         this.grabX = var1 - this.config.getOverlayX();
         this.grabY = var2 - this.config.getOverlayY();
      } else {
         super.func_73864_a(var1, var2, var3);
      }
   }

   protected void func_146273_a(int var1, int var2, int var3, long var4) {
      if (this.dragging) {
         int var6 = Math.round(this.box[2] - this.box[0]);
         int var7 = Math.round(this.box[3] - this.box[1]);
         int var8 = Math.max(0, Math.min(this.field_146294_l - var6, var1 - this.grabX));
         int var9 = Math.max(0, Math.min(this.field_146295_m - var7, var2 - this.grabY));
         this.config.setOverlayPosition(var8, var9);
      }
   }

   protected void func_146286_b(int var1, int var2, int var3) {
      if (this.dragging) {
         this.dragging = false;
         ClickGui.markDirty();
      }

      super.func_146286_b(var1, var2, var3);
   }

   protected void func_146284_a(GuiButton var1) {
      if (var1.field_146127_k == 0) {
         this.field_146297_k.func_147108_a(this.parent);
      } else if (var1.field_146127_k == 1) {
         this.config.setOverlayPosition(12, 12);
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
