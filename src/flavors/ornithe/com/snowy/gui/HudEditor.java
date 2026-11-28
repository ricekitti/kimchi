package com.snowy.gui;

import com.snowy.auth.S;
import java.io.IOException;
import net.minecraft.unmapped.C_29058632;
import net.minecraft.unmapped.C_37925375;
import net.minecraft.unmapped.C_85125467;
import net.minecraft.unmapped.C_85740840;
import org.lwjgl.input.Mouse;

public final class HudEditor extends C_85740840 {
   private final C_85740840 parent;
   private final HudMovable element;
   private final String name;
   private boolean dragging;
   private int grabX;
   private int grabY;

   HudEditor(C_85740840 var1, HudMovable var2, String var3) {
      this.parent = var1;
      this.element = var2;
      this.name = var3;
   }

   public void m_41805697() {
      this.f_78519977.clear();
      this.f_78519977.add(new C_85125467(0, this.f_05230747 / 2 - 50, this.f_07021018 - 28, 100, 20, S.d("Z5eX1XffnRQ=", -1445938943)));
      this.f_78519977.add(new C_85125467(1, this.f_05230747 / 2 - 50, this.f_07021018 - 52, 100, 20, S.d("lktZfO5nsr1aXw==", 1397192056)));
   }

   public void m_93956703(int var1, int var2, float var3) {
      C_29058632.m_57734177(0, 0, this.f_05230747, this.f_07021018, 1610612736);
      this.m_50067982(
         this.f_11884601,
         S.d("UQ9x3Km6Mw7n39f0V6E=", 258300730)
            + this.name
            + S.d("/LQJL8AdzJulqAkkwqhu6eyjy0tTg/UBiNpTRVmKlIXkUmdFI3SPyQ==", -11096270)
            + (
               this.element.scalable()
                  ? S.d("3WUUGXb7a2FOgqZFBhHtbJN7E343qRC5CasjsfYHgxUt2/WkstmpfzJc", 16752910)
                     + Math.round(this.element.hudScale() * 100.0F)
                     + S.d("QoFGRw==", 674625109)
                  : ""
            ),
         this.f_05230747 / 2,
         12,
         -1
      );
      int[] var4 = this.box();
      float var5 = this.element.hudScale();
      C_37925375.m_55305366();
      C_37925375.m_36201038(var4[0], var4[1], 0.0F);
      C_37925375.m_77345436(var5, var5, 1.0F);
      this.element.drawPreview(this.f_11884601, 0, 0);
      C_37925375.m_23590488();
      boolean var6 = this.dragging || Setting.inside(var1, var2, var4[0], var4[1], var4[2], var4[3]);
      int var7 = var6 ? Theme.ACCENT : -1862270977;
      C_29058632.m_57734177(var4[0] - 1, var4[1] - 1, var4[0] + var4[2] + 1, var4[1], var7);
      C_29058632.m_57734177(var4[0] - 1, var4[1] + var4[3], var4[0] + var4[2] + 1, var4[1] + var4[3] + 1, var7);
      C_29058632.m_57734177(var4[0] - 1, var4[1], var4[0], var4[1] + var4[3], var7);
      C_29058632.m_57734177(var4[0] + var4[2], var4[1], var4[0] + var4[2] + 1, var4[1] + var4[3], var7);
      super.m_93956703(var1, var2, var3);
   }

   private int[] box() {
      int[] var1 = this.element.previewSize(this.f_11884601);
      var1 = new int[]{Math.round(var1[0] * this.element.hudScale()), Math.round(var1[1] * this.element.hudScale())};
      int[] var2 = this.element.placeBox(this.f_05230747, this.f_07021018, var1[0], var1[1]);
      return new int[]{var2[0], var2[1], var1[0], var1[1]};
   }

   protected void m_23755539(int var1, int var2, int var3) throws IOException {
      int[] var4 = this.box();
      if (var3 == 0 && Setting.inside(var1, var2, var4[0], var4[1], var4[2], var4[3])) {
         this.dragging = true;
         this.grabX = var1 - var4[0];
         this.grabY = var2 - var4[1];
      } else {
         super.m_23755539(var1, var2, var3);
      }
   }

   protected void m_52921597(int var1, int var2, int var3, long var4) {
      if (this.dragging) {
         int[] var6 = this.box();
         int var7 = Math.max(0, Math.min(this.f_05230747 - var6[2], var1 - this.grabX));
         int var8 = Math.max(0, Math.min(this.f_07021018 - var6[3], var2 - this.grabY));
         this.element.moveBox(var7, var8, var6[2], var6[3], this.f_05230747, this.f_07021018);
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
      if (var1 != 0 && this.element.scalable()) {
         float var2 = this.element.hudScale() + (var1 > 0 ? 0.1F : -0.1F);
         this.element.setHudScale(Math.max(0.5F, Math.min(2.0F, Math.round(var2 * 10.0F) / 10.0F)));
         ClickGui.markDirty();
      }
   }

   protected void m_30778170(C_85125467 var1) {
      if (var1.f_92999450 == 0) {
         this.f_78495264.m_52715402(this.parent);
      } else if (var1.f_92999450 == 1) {
         this.element.resetHud();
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
