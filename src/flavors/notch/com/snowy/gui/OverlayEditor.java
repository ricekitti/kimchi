package com.snowy.gui;

import com.snowy.auth.S;
import com.snowy.z.Recovered_1w;
import com.snowy.z.j;
import java.io.IOException;

public final class OverlayEditor extends axu {
   private final axu parent;
   private final Recovered_1w config;
   private boolean dragging;
   private int grabX;
   private int grabY;
   private float[] box = new float[4];

   OverlayEditor(axu var1, Recovered_1w var2) {
      this.parent = var1;
      this.config = var2;
   }

   public void b() {
      this.n.clear();
      this.n.add(new avs(0, this.l / 2 - 50, this.m - 28, 100, 20, S.d("Aj1u1L0+sxA=", 1429877416)));
      this.n.add(new avs(1, this.l / 2 - 50, this.m - 52, 100, 20, S.d("7ZochTq3JQnQ4g==", 1194685476)));
   }

   public void a(int var1, int var2, float var3) {
      avp.a(0, 0, this.l, this.m, 1610612736);
      this.a(
         this.q,
         S.d("d1POP+RFxNrFeidWzWdeE7B2AW+lXHvQSW/q46hwuVC8WYcc7O8WEtgrCRmxDmH9RfMVES0NbURuyfUeqUbDVWXRtXzTdCSaePAToA==", 767991985),
         this.l / 2,
         this.m - 44,
         -1
      );
      this.box = j.renderPreview(this.config);
      boolean var4 = this.dragging || this.inBox(var1, var2);
      int var5 = var4 ? Theme.ACCENT : -1862270977;
      int var6 = (int)Math.floor(this.box[0]);
      int var7 = (int)Math.floor(this.box[1]);
      int var8 = (int)Math.ceil(this.box[2]);
      int var9 = (int)Math.ceil(this.box[3]);
      avp.a(var6 - 2, var7 - 2, var8 + 2, var7 - 1, var5);
      avp.a(var6 - 2, var9 + 1, var8 + 2, var9 + 2, var5);
      avp.a(var6 - 2, var7 - 1, var6 - 1, var9 + 1, var5);
      avp.a(var8 + 1, var7 - 1, var8 + 2, var9 + 1, var5);
      super.a(var1, var2, var3);
   }

   private boolean inBox(int var1, int var2) {
      return var1 >= this.box[0] && var1 < this.box[2] && var2 >= this.box[1] && var2 < this.box[3];
   }

   protected void a(int var1, int var2, int var3) throws IOException {
      if (var3 == 0 && this.inBox(var1, var2)) {
         this.dragging = true;
         this.grabX = var1 - this.config.getOverlayX();
         this.grabY = var2 - this.config.getOverlayY();
      } else {
         super.a(var1, var2, var3);
      }
   }

   protected void a(int var1, int var2, int var3, long var4) {
      if (this.dragging) {
         int var6 = Math.round(this.box[2] - this.box[0]);
         int var7 = Math.round(this.box[3] - this.box[1]);
         int var8 = Math.max(0, Math.min(this.l - var6, var1 - this.grabX));
         int var9 = Math.max(0, Math.min(this.m - var7, var2 - this.grabY));
         this.config.setOverlayPosition(var8, var9);
      }
   }

   protected void b(int var1, int var2, int var3) {
      if (this.dragging) {
         this.dragging = false;
         ClickGui.markDirty();
      }

      super.b(var1, var2, var3);
   }

   protected void a(avs var1) {
      if (var1.k == 0) {
         this.j.a(this.parent);
      } else if (var1.k == 1) {
         this.config.setOverlayPosition(12, 12);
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
