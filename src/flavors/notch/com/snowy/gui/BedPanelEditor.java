package com.snowy.gui;

import com.snowy.auth.S;
import com.snowy.z.t;
import java.io.IOException;
import org.lwjgl.input.Mouse;

public final class BedPanelEditor extends axu {
   private static final float BED_SCALE = 46.0F;
   private final axu parent;
   private boolean dragging;
   private int grabMouseY;
   private int grabOffset;
   private float[] box = new float[4];

   BedPanelEditor(axu var1) {
      this.parent = var1;
   }

   public void b() {
      this.n.clear();
      this.n.add(new avs(0, this.l / 2 - 50, this.m - 28, 100, 20, S.d("ZtLxol4WRqc=", 1998542100)));
      this.n.add(new avs(1, this.l / 2 - 50, this.m - 52, 100, 20, S.d("wDv/LauOo386oQ==", -723631934)));
   }

   private int anchorX() {
      return this.l / 2;
   }

   private int anchorY() {
      return this.m / 2 + 30;
   }

   public void a(int var1, int var2, float var3) {
      avp.a(0, 0, this.l, this.m, 1610612736);
      this.a(
         this.q,
         S.d("jm7zL9ConJO91di4Wcb3Wb/UxL5XSPalIaQD74olk73FZzK16JnJBd5C4Rf3c3udmSsr6QToQT5vyaE8PGIQfKXpp0XuqLf10osPxu4qIQr1RRCFZZgrFRw2PuG9bg==", -1768418110),
         this.l / 2,
         18,
         -1
      );
      t var4 = t.get();
      if (var4 == null) {
         super.a(var1, var2, var3);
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

         this.a(this.q, S.d("andrc9hIAlgWAD1Nh71rkow1Df0U+DkIHos=", -939535878), this.anchorX(), Math.round(var6) + 4, -1);
         this.box = var4.drawPreviewPanel(this.j, this.anchorX(), this.anchorY());
         boolean var13 = this.dragging || this.inBox(var1, var2);
         int var14 = var13 ? Theme.ACCENT : -1862270977;
         int var15 = (int)Math.floor(this.box[0]);
         int var16 = (int)Math.floor(this.box[1]);
         int var11 = (int)Math.ceil(this.box[2]);
         int var12 = (int)Math.ceil(this.box[3]);
         avp.a(var15 - 2, var16 - 2, var11 + 2, var16 - 1, var14);
         avp.a(var15 - 2, var12 + 1, var11 + 2, var12 + 2, var14);
         avp.a(var15 - 2, var16 - 1, var15 - 1, var12 + 1, var14);
         avp.a(var11 + 1, var16 - 1, var11 + 2, var12 + 1, var14);
         this.a(
            this.q,
            S.d("NCD3lXilg3ka9vXT/FZG298aiNHC/A==", -1194584081)
               + var4.panelOffsetProp().getInt(0)
               + S.d("iLQlo3qrin7oUl6sLEnU/6J2bc+od7KHhrc=", 642025658)
               + String.format(S.d("CfbLuS4i+vs=", -1137592484), var4.panelScaleProp().getDouble(1.0)),
            this.l / 2,
            32,
            -1
         );
         super.a(var1, var2, var3);
      }
   }

   private boolean inBox(int var1, int var2) {
      return var1 >= this.box[0] - 2.0F && var1 <= this.box[2] + 2.0F && var2 >= this.box[1] - 2.0F && var2 <= this.box[3] + 2.0F;
   }

   protected void a(int var1, int var2, int var3) throws IOException {
      t var4 = t.get();
      if (var3 == 0 && var4 != null && this.inBox(var1, var2)) {
         this.dragging = true;
         this.grabMouseY = var2;
         this.grabOffset = var4.panelOffsetProp().getInt(0);
      } else {
         super.a(var1, var2, var3);
      }
   }

   protected void a(int var1, int var2, int var3, long var4) {
      t var6 = t.get();
      if (this.dragging && var6 != null) {
         int var7 = Math.max(-30, Math.min(120, this.grabOffset + (this.grabMouseY - var2)));
         var6.panelOffsetProp().set(var7);
      }
   }

   protected void b(int var1, int var2, int var3) {
      if (this.dragging) {
         this.dragging = false;
         ClickGui.markDirty();
      }

      super.b(var1, var2, var3);
   }

   public void k() throws IOException {
      super.k();
      int var1 = Mouse.getEventDWheel();
      t var2 = t.get();
      if (var1 != 0 && var2 != null) {
         double var3 = var2.panelScaleProp().getDouble(1.0) + (var1 > 0 ? 0.05 : -0.05);
         var3 = Math.max(0.5, Math.min(2.0, Math.round(var3 * 100.0) / 100.0));
         var2.panelScaleProp().set(var3);
         ClickGui.markDirty();
      }
   }

   protected void a(avs var1) {
      t var2 = t.get();
      if (var1.k == 0) {
         this.j.a(this.parent);
      } else if (var1.k == 1 && var2 != null) {
         var2.panelOffsetProp().set(0);
         var2.panelScaleProp().set(1.0);
         ClickGui.markDirty();
      }
   }

   protected void a(char var1, int var2) {
      if (var2 == 1) {
         this.j.a(this.parent);
      }
   }

   public boolean d() {
      return false;
   }
}
