package com.snowy.gui;

import com.snowy.auth.S;
import com.snowy.util.AboveNametag;
import java.io.IOException;
import org.lwjgl.input.Mouse;

public final class NametagEditor extends axu {
   private final axu parent;
   private static final String SAMPLE = S.d("dxEkKhkNCpuV8nfKad3qFJPIvkGX4X9R0qT28503lww=", 1317883435);
   private static final int RANGE_PX = 90;
   private boolean dragging;

   NametagEditor(axu var1) {
      this.parent = var1;
   }

   public void b() {
      this.n.clear();
      this.n.add(new avs(0, this.l / 2 - 50, this.m - 28, 100, 20, S.d("Z9mfCM3Q2Jc=", -297967848)));
      this.n.add(new avs(1, this.l / 2 - 50, this.m - 52, 100, 20, S.d("GXbAT/p1IpZpjQ==", -1764092385)));
   }

   private int entityCx() {
      return this.l / 2;
   }

   private int entityFeetY() {
      return this.m / 2 + 60;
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

   public void a(int var1, int var2, float var3) {
      avp.a(0, 0, this.l, this.m, -1879048192);
      this.a(
         this.q,
         S.d("YP2fQyGCnz6xOEI9sPPUSUn2PEivQbGCt1pOLr50LgQpFC6I+VHQNYxDxOsmaRa836CYJD5GQwUaoAR1cCdjHg==", 1548944575)
            + AboveNametag.heightValue()
            + S.d("4CjyZxS6wDKVuI1TpL+NSTenkv7N55efYAMC1+nKinD7m2datYdIwgooP8wokaLi", 1014946155)
            + AboveNametag.scaleValue()
            + S.d("zvF4Yw==", 1317703643),
         this.l / 2,
         12,
         -1
      );
      if (this.j.h != null) {
         azc.a(this.entityCx(), this.entityFeetY(), this.entityScale(), this.entityCx() - var1, this.headY() - var2, this.j.h);
      }

      float var4 = this.textScale();
      int var5 = this.lineY();
      int var6 = Math.round(this.q.a(S.d("RJQ7JbXMJtngXmpHS70Tr72elTj6IwxP7xqNNNl69xw=", 432910566)) * var4);
      int var7 = this.entityCx() - var6 / 2;
      avp.a(var7 - 2, var5 - 2, var7 + var6 + 2, var5 + Math.round(9.0F * var4) + 1, -1879048192);
      bfl.E();
      bfl.b(this.entityCx(), var5, 0.0F);
      bfl.a(var4, var4, 1.0F);
      this.q
         .a(
            S.d("UiMmn5iVi1BMC4DBqGoUcEUMDsSwpmigw1ypt6YgASg=", 1152525417),
            -this.q.a(S.d("Ka4mV/sdFC5kRYCvpF/vkFk3/UAY6hyc5hFuxclul9Y=", 1287341034)) / 2.0F,
            0.0F,
            -1
         );
      bfl.F();
      int var8 = this.dragging ? Theme.ACCENT : -1862270977;
      avp.a(var7 - 3, var5 - 3, var7 + var6 + 3, var5 - 2, var8);
      avp.a(var7 - 3, var5 + Math.round(9.0F * var4) + 1, var7 + var6 + 3, var5 + Math.round(9.0F * var4) + 2, var8);
      super.a(var1, var2, var3);
   }

   protected void a(int var1, int var2, int var3) throws IOException {
      if (var3 == 0 && Math.abs(var2 - this.lineY()) <= 20) {
         this.dragging = true;
      } else {
         super.a(var1, var2, var3);
      }
   }

   protected void a(int var1, int var2, int var3, long var4) {
      if (this.dragging) {
         AboveNametag.setHeightValue(Math.round((this.headY() - var2) / 90.0F * 200.0F));
         ClickGui.markDirty();
      }
   }

   protected void b(int var1, int var2, int var3) {
      this.dragging = false;
      super.b(var1, var2, var3);
   }

   public void k() throws IOException {
      super.k();
      int var1 = Mouse.getEventDWheel();
      if (var1 != 0) {
         AboveNametag.setScaleValue(AboveNametag.scaleValue() + (var1 > 0 ? 5 : -5));
         ClickGui.markDirty();
      }
   }

   protected void a(avs var1) {
      if (var1.k == 0) {
         this.j.a(this.parent);
      } else if (var1.k == 1) {
         AboveNametag.setHeightValue(80);
         AboveNametag.setScaleValue(100);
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
