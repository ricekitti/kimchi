package com.snowy.gui;

import com.snowy.auth.S;
import com.snowy.z.s;
import java.io.IOException;
import net.minecraft.unmapped.C_29058632;
import net.minecraft.unmapped.C_85125467;
import net.minecraft.unmapped.C_85740840;
import org.lwjgl.input.Mouse;

public final class BedPanelEditor extends C_85740840 {
   private static final float BED_SCALE = 46.0F;
   private final C_85740840 parent;
   private boolean dragging;
   private int grabMouseY;
   private int grabOffset;
   private float[] box = new float[4];

   BedPanelEditor(C_85740840 var1) {
      this.parent = var1;
   }

   public void m_41805697() {
      this.f_78519977.clear();
      this.f_78519977.add(new C_85125467(0, this.f_05230747 / 2 - 50, this.f_07021018 - 28, 100, 20, S.d("pNsVQ1r6eR4=", 1165812195)));
      this.f_78519977.add(new C_85125467(1, this.f_05230747 / 2 - 50, this.f_07021018 - 52, 100, 20, S.d("kxdaQEDTP99gYg==", 948534490)));
   }

   private int anchorX() {
      return this.f_05230747 / 2;
   }

   private int anchorY() {
      return this.f_07021018 / 2 + 30;
   }

   public void m_93956703(int var1, int var2, float var3) {
      C_29058632.m_57734177(0, 0, this.f_05230747, this.f_07021018, 1610612736);
      this.m_50067982(
         this.f_11884601,
         S.d("8l5YS+dPYRQwlaMaYr61DaMQBj/Pq6uOX9LUqiIUL972XchD2jM7kv8TNeR9/cV0pCh0+A4WW9eG6cfGnHibLT78Gs0Vr8BPx/OMpW72oFHnIyIn7GQcEBOMfk0zig==", -1988064667),
         this.f_05230747 / 2,
         18,
         -1
      );
      s var4 = s.get();
      if (var4 == null) {
         super.m_93956703(var1, var2, var3);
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

         this.m_50067982(this.f_11884601, S.d("zJR40jLVUOzXEvgQ4ax/6Pf9gxh/XSV/EdA=", 2017094527), this.anchorX(), Math.round(var6) + 4, -1);
         this.box = var4.drawPreviewPanel(this.f_78495264, this.anchorX(), this.anchorY());
         boolean var13 = this.dragging || this.inBox(var1, var2);
         int var14 = var13 ? Theme.ACCENT : -1862270977;
         int var15 = (int)Math.floor(this.box[0]);
         int var16 = (int)Math.floor(this.box[1]);
         int var11 = (int)Math.ceil(this.box[2]);
         int var12 = (int)Math.ceil(this.box[3]);
         C_29058632.m_57734177(var15 - 2, var16 - 2, var11 + 2, var16 - 1, var14);
         C_29058632.m_57734177(var15 - 2, var12 + 1, var11 + 2, var12 + 2, var14);
         C_29058632.m_57734177(var15 - 2, var16 - 1, var15 - 1, var12 + 1, var14);
         C_29058632.m_57734177(var11 + 1, var16 - 1, var11 + 2, var12 + 1, var14);
         this.m_50067982(
            this.f_11884601,
            S.d("WMYjiRAyxXtRuD3wwq80M/N2St1M7w==", 302262043)
               + var4.panelOffsetProp().getInt(0)
               + S.d("cqKmo0oJuKFY4JSi1bVOBHHsGWGysF/YT1E=", -2044445714)
               + String.format(S.d("/Og4Fx5uNz8=", 126446129), var4.panelScaleProp().getDouble(1.0)),
            this.f_05230747 / 2,
            32,
            -1
         );
         super.m_93956703(var1, var2, var3);
      }
   }

   private boolean inBox(int var1, int var2) {
      return var1 >= this.box[0] - 2.0F && var1 <= this.box[2] + 2.0F && var2 >= this.box[1] - 2.0F && var2 <= this.box[3] + 2.0F;
   }

   protected void m_23755539(int var1, int var2, int var3) throws IOException {
      s var4 = s.get();
      if (var3 == 0 && var4 != null && this.inBox(var1, var2)) {
         this.dragging = true;
         this.grabMouseY = var2;
         this.grabOffset = var4.panelOffsetProp().getInt(0);
      } else {
         super.m_23755539(var1, var2, var3);
      }
   }

   protected void m_52921597(int var1, int var2, int var3, long var4) {
      s var6 = s.get();
      if (this.dragging && var6 != null) {
         int var7 = Math.max(-30, Math.min(120, this.grabOffset + (this.grabMouseY - var2)));
         var6.panelOffsetProp().set(var7);
      }
   }

   protected void m_47537840(int var1, int var2, int var3) {
      if (this.dragging) {
         this.dragging = false;
         ClickGui.markDirty();
      }

      super.m_47537840(var1, var2, var3);
   }

   public void m_29921564() throws IOException {
      super.m_29921564();
      int var1 = Mouse.getEventDWheel();
      s var2 = s.get();
      if (var1 != 0 && var2 != null) {
         double var3 = var2.panelScaleProp().getDouble(1.0) + (var1 > 0 ? 0.05 : -0.05);
         var3 = Math.max(0.5, Math.min(2.0, Math.round(var3 * 100.0) / 100.0));
         var2.panelScaleProp().set(var3);
         ClickGui.markDirty();
      }
   }

   protected void m_30778170(C_85125467 var1) {
      s var2 = s.get();
      if (var1.f_92999450 == 0) {
         this.f_78495264.m_52715402(this.parent);
      } else if (var1.f_92999450 == 1 && var2 != null) {
         var2.panelOffsetProp().set(0);
         var2.panelScaleProp().set(1.0);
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
