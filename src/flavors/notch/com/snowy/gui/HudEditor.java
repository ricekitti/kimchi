package com.snowy.gui;

import com.snowy.auth.S;
import java.io.IOException;
import org.lwjgl.input.Mouse;

public final class HudEditor extends axu {
   private final axu parent;
   private final HudMovable element;
   private final String name;
   private boolean dragging;
   private int grabX;
   private int grabY;

   HudEditor(axu var1, HudMovable var2, String var3) {
      this.parent = var1;
      this.element = var2;
      this.name = var3;
   }

   public void b() {
      this.n.clear();
      this.n.add(new avs(0, this.l / 2 - 50, this.m - 28, 100, 20, S.d("RY4iM4c0i3M=", 1685094077)));
      this.n.add(new avs(1, this.l / 2 - 50, this.m - 52, 100, 20, S.d("icPkOuXTr/iODQ==", 1986544073)));
   }

   public void a(int var1, int var2, float var3) {
      avp.a(0, 0, this.l, this.m, 1610612736);
      this.a(
         this.q,
         S.d("loaDB+1vLTHotPpMij0=", -739397127)
            + this.name
            + S.d("BnrytH2hIqvDlME+MzRJiT/5oCpr/126vREhEi8Fwdn8aY8McJDLLg==", 583621778)
            + (
               this.element.scalable()
                  ? S.d("EoOg8oa5YJJnIUF03Nav+mog3rIeIAGT+96iNat+lOzc3xSLgkWxe1jA", 2030725924)
                     + Math.round(this.element.hudScale() * 100.0F)
                     + S.d("oW08tg==", 582956570)
                  : ""
            ),
         this.l / 2,
         12,
         -1
      );
      int[] var4 = this.box();
      float var5 = this.element.hudScale();
      bfl.E();
      bfl.b(var4[0], var4[1], 0.0F);
      bfl.a(var5, var5, 1.0F);
      this.element.drawPreview(this.q, 0, 0);
      bfl.F();
      boolean var6 = this.dragging || Setting.inside(var1, var2, var4[0], var4[1], var4[2], var4[3]);
      int var7 = var6 ? Theme.ACCENT : -1862270977;
      avp.a(var4[0] - 1, var4[1] - 1, var4[0] + var4[2] + 1, var4[1], var7);
      avp.a(var4[0] - 1, var4[1] + var4[3], var4[0] + var4[2] + 1, var4[1] + var4[3] + 1, var7);
      avp.a(var4[0] - 1, var4[1], var4[0], var4[1] + var4[3], var7);
      avp.a(var4[0] + var4[2], var4[1], var4[0] + var4[2] + 1, var4[1] + var4[3], var7);
      super.a(var1, var2, var3);
   }

   private int[] box() {
      int[] var1 = this.element.previewSize(this.q);
      var1 = new int[]{Math.round(var1[0] * this.element.hudScale()), Math.round(var1[1] * this.element.hudScale())};
      int[] var2 = this.element.placeBox(this.l, this.m, var1[0], var1[1]);
      return new int[]{var2[0], var2[1], var1[0], var1[1]};
   }

   protected void a(int var1, int var2, int var3) throws IOException {
      int[] var4 = this.box();
      if (var3 == 0 && Setting.inside(var1, var2, var4[0], var4[1], var4[2], var4[3])) {
         this.dragging = true;
         this.grabX = var1 - var4[0];
         this.grabY = var2 - var4[1];
      } else {
         super.a(var1, var2, var3);
      }
   }

   protected void a(int var1, int var2, int var3, long var4) {
      if (this.dragging) {
         int[] var6 = this.box();
         int var7 = Math.max(0, Math.min(this.l - var6[2], var1 - this.grabX));
         int var8 = Math.max(0, Math.min(this.m - var6[3], var2 - this.grabY));
         this.element.moveBox(var7, var8, var6[2], var6[3], this.l, this.m);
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
      if (var1 != 0 && this.element.scalable()) {
         float var2 = this.element.hudScale() + (var1 > 0 ? 0.1F : -0.1F);
         this.element.setHudScale(Math.max(0.5F, Math.min(2.0F, Math.round(var2 * 10.0F) / 10.0F)));
         ClickGui.markDirty();
      }
   }

   protected void a(avs var1) {
      if (var1.k == 0) {
         this.j.a(this.parent);
      } else if (var1.k == 1) {
         this.element.resetHud();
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
