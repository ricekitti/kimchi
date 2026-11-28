package com.snowy.gui;

import com.snowy.auth.S;
import com.snowy.z.Recovered_1w;
import com.snowy.z.h;
import java.io.IOException;
import net.minecraft.unmapped.C_29058632;
import net.minecraft.unmapped.C_85125467;
import net.minecraft.unmapped.C_85740840;

public final class OverlayEditor extends C_85740840 {
   private final C_85740840 parent;
   private final Recovered_1w config;
   private boolean dragging;
   private int grabX;
   private int grabY;
   private float[] box = new float[4];

   OverlayEditor(C_85740840 var1, Recovered_1w var2) {
      this.parent = var1;
      this.config = var2;
   }

   public void m_41805697() {
      this.f_78519977.clear();
      this.f_78519977.add(new C_85125467(0, this.f_05230747 / 2 - 50, this.f_07021018 - 28, 100, 20, S.d("LgSTy/Mw6qE=", -86463056)));
      this.f_78519977.add(new C_85125467(1, this.f_05230747 / 2 - 50, this.f_07021018 - 52, 100, 20, S.d("6lkLq+AazI9D4g==", -227018624)));
   }

   public void m_93956703(int var1, int var2, float var3) {
      C_29058632.m_57734177(0, 0, this.f_05230747, this.f_07021018, 1610612736);
      this.m_50067982(
         this.f_11884601,
         S.d("qyHOpoGZVnyafUGzyUOD8p9bNdxxnwG1OxnL8KKfWX3oN3kvY1VLvwV3LrzXDABi0OqrbY3tiC/Aiyr52zrH2wJoTQCNeVUauv/XkQ==", -1847273863),
         this.f_05230747 / 2,
         this.f_07021018 - 44,
         -1
      );
      this.box = h.renderPreview(this.config);
      boolean var4 = this.dragging || this.inBox(var1, var2);
      int var5 = var4 ? Theme.ACCENT : -1862270977;
      int var6 = (int)Math.floor(this.box[0]);
      int var7 = (int)Math.floor(this.box[1]);
      int var8 = (int)Math.ceil(this.box[2]);
      int var9 = (int)Math.ceil(this.box[3]);
      C_29058632.m_57734177(var6 - 2, var7 - 2, var8 + 2, var7 - 1, var5);
      C_29058632.m_57734177(var6 - 2, var9 + 1, var8 + 2, var9 + 2, var5);
      C_29058632.m_57734177(var6 - 2, var7 - 1, var6 - 1, var9 + 1, var5);
      C_29058632.m_57734177(var8 + 1, var7 - 1, var8 + 2, var9 + 1, var5);
      super.m_93956703(var1, var2, var3);
   }

   private boolean inBox(int var1, int var2) {
      return var1 >= this.box[0] && var1 < this.box[2] && var2 >= this.box[1] && var2 < this.box[3];
   }

   protected void m_23755539(int var1, int var2, int var3) throws IOException {
      if (var3 == 0 && this.inBox(var1, var2)) {
         this.dragging = true;
         this.grabX = var1 - this.config.getOverlayX();
         this.grabY = var2 - this.config.getOverlayY();
      } else {
         super.m_23755539(var1, var2, var3);
      }
   }

   protected void m_52921597(int var1, int var2, int var3, long var4) {
      if (this.dragging) {
         int var6 = Math.round(this.box[2] - this.box[0]);
         int var7 = Math.round(this.box[3] - this.box[1]);
         int var8 = Math.max(0, Math.min(this.f_05230747 - var6, var1 - this.grabX));
         int var9 = Math.max(0, Math.min(this.f_07021018 - var7, var2 - this.grabY));
         this.config.setOverlayPosition(var8, var9);
      }
   }

   protected void m_47537840(int var1, int var2, int var3) {
      if (this.dragging) {
         this.dragging = false;
         ClickGui.markDirty();
      }

      super.m_47537840(var1, var2, var3);
   }

   protected void m_30778170(C_85125467 var1) {
      if (var1.f_92999450 == 0) {
         this.f_78495264.m_52715402(this.parent);
      } else if (var1.f_92999450 == 1) {
         this.config.setOverlayPosition(12, 12);
         ClickGui.markDirty();
      }
   }

   protected void m_29116903(char var1, int var2) {
      if (var2 == 1) {
         this.f_78495264.m_52715402(this.parent);
      }
   }

   public boolean m_94022149() {
      return false;
   }
}
