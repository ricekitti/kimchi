package com.snowy.gui;

import com.snowy.auth.S;
import com.snowy.z.s;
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

   public void func_73866_w_() {
      this.field_146292_n.clear();
      this.field_146292_n.add(new GuiButton(0, this.field_146294_l / 2 - 50, this.field_146295_m - 28, 100, 20, S.d("XTiI33S1Zi0=", -1502730840)));
      this.field_146292_n.add(new GuiButton(1, this.field_146294_l / 2 - 50, this.field_146295_m - 52, 100, 20, S.d("7nykwXt6kxTXzA==", 1150721554)));
   }

   private int anchorX() {
      return this.field_146294_l / 2;
   }

   private int anchorY() {
      return this.field_146295_m / 2 + 30;
   }

   public void func_73863_a(int var1, int var2, float var3) {
      Gui.func_73734_a(0, 0, this.field_146294_l, this.field_146295_m, 1610612736);
      this.func_73732_a(
         this.field_146289_q,
         S.d("mArw8AE+zUmtterfSOY5WG59JtDi1ZE+7dQRlIdxSXPjqcYfc+VANCZE2Zex73cKHGqQ2TSgp2k2brtZqRpLR32HZoHtGyQNaibXbBARqfZhY74DWFT43OwFKC6xpA==", -2008365675),
         this.field_146294_l / 2,
         18,
         -1
      );
      s var4 = s.get();
      if (var4 == null) {
         super.func_73863_a(var1, var2, var3);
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

         this.func_73732_a(this.field_146289_q, S.d("ZTPd5c2bsSE5xITn+hOYq5PP+aTBENBEFow=", 372102235), this.anchorX(), Math.round(var6) + 4, -1);
         this.box = var4.drawPreviewPanel(this.field_146297_k, this.anchorX(), this.anchorY());
         boolean var13 = this.dragging || this.inBox(var1, var2);
         int var14 = var13 ? Theme.ACCENT : -1862270977;
         int var15 = (int)Math.floor(this.box[0]);
         int var16 = (int)Math.floor(this.box[1]);
         int var11 = (int)Math.ceil(this.box[2]);
         int var12 = (int)Math.ceil(this.box[3]);
         Gui.func_73734_a(var15 - 2, var16 - 2, var11 + 2, var16 - 1, var14);
         Gui.func_73734_a(var15 - 2, var12 + 1, var11 + 2, var12 + 2, var14);
         Gui.func_73734_a(var15 - 2, var16 - 1, var15 - 1, var12 + 1, var14);
         Gui.func_73734_a(var11 + 1, var16 - 1, var11 + 2, var12 + 1, var14);
         this.func_73732_a(
            this.field_146289_q,
            S.d("oSDa02W/kOQwqmaFsZd01pn+4Jo9SA==", -1256095843)
               + var4.panelOffsetProp().getInt(0)
               + S.d("+zZZJ/OB4MQ/mz5742DUrV20AgcKx3iihWk=", 4399110)
               + String.format(S.d("BYfTmvP+WPc=", 886885952), var4.panelScaleProp().getDouble(1.0)),
            this.field_146294_l / 2,
            32,
            -1
         );
         super.func_73863_a(var1, var2, var3);
      }
   }

   private boolean inBox(int var1, int var2) {
      return var1 >= this.box[0] - 2.0F && var1 <= this.box[2] + 2.0F && var2 >= this.box[1] - 2.0F && var2 <= this.box[3] + 2.0F;
   }

   protected void func_73864_a(int var1, int var2, int var3) throws IOException {
      s var4 = s.get();
      if (var3 == 0 && var4 != null && this.inBox(var1, var2)) {
         this.dragging = true;
         this.grabMouseY = var2;
         this.grabOffset = var4.panelOffsetProp().getInt(0);
      } else {
         super.func_73864_a(var1, var2, var3);
      }
   }

   protected void func_146273_a(int var1, int var2, int var3, long var4) {
      s var6 = s.get();
      if (this.dragging && var6 != null) {
         int var7 = Math.max(-30, Math.min(120, this.grabOffset + (this.grabMouseY - var2)));
         var6.panelOffsetProp().set(var7);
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
      s var2 = s.get();
      if (var1 != 0 && var2 != null) {
         double var3 = var2.panelScaleProp().getDouble(1.0) + (var1 > 0 ? 0.05 : -0.05);
         var3 = Math.max(0.5, Math.min(2.0, Math.round(var3 * 100.0) / 100.0));
         var2.panelScaleProp().set(var3);
         ClickGui.markDirty();
      }
   }

   protected void func_146284_a(GuiButton var1) {
      s var2 = s.get();
      if (var1.field_146127_k == 0) {
         this.field_146297_k.func_147108_a(this.parent);
      } else if (var1.field_146127_k == 1 && var2 != null) {
         var2.panelOffsetProp().set(0);
         var2.panelScaleProp().set(1.0);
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
