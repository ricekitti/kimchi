package com.snowy.gui;

import com.snowy.auth.S;
import com.snowy.util.AboveNametag;
import java.io.IOException;
import net.minecraft.unmapped.C_29058632;
import net.minecraft.unmapped.C_37925375;
import net.minecraft.unmapped.C_85125467;
import net.minecraft.unmapped.C_85589673;
import net.minecraft.unmapped.C_85740840;
import org.lwjgl.input.Mouse;

public final class NametagEditor extends C_85740840 {
   private final C_85740840 parent;
   private static final String SAMPLE = S.d("OQwSCLXmCyd8H6Xi3eRkaHE+6ZXxR8mvY7ajm5vZbgU=", -974050129);
   private static final int RANGE_PX = 90;
   private boolean dragging;

   NametagEditor(C_85740840 var1) {
      this.parent = var1;
   }

   public void m_41805697() {
      this.f_78519977.clear();
      this.f_78519977.add(new C_85125467(0, this.f_05230747 / 2 - 50, this.f_07021018 - 28, 100, 20, S.d("Hl1/uXck1RQ=", 1610978540)));
      this.f_78519977.add(new C_85125467(1, this.f_05230747 / 2 - 50, this.f_07021018 - 52, 100, 20, S.d("9nckBy2A1ZGFcw==", -342785115)));
   }

   private int entityCx() {
      return this.f_05230747 / 2;
   }

   private int entityFeetY() {
      return this.f_07021018 / 2 + 60;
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

   public void m_93956703(int var1, int var2, float var3) {
      C_29058632.m_57734177(0, 0, this.f_05230747, this.f_07021018, -1879048192);
      this.m_50067982(
         this.f_11884601,
         S.d("EoF8eVTFNzv1rD0U8GR7FLbLOhM1SPFR4HTC8w0AZwcO2BbiYyy3QCdrRmvgb12AJOK3RU/EPSx0I1OjaL2Jwg==", -1545858822)
            + AboveNametag.heightValue()
            + S.d("Bjtov9PTeNdf+DDjzLpjSOZ8MROIKx+4SfqzsN5qUVGWd3+6S10MGkW2bgORWy8K", 2065065818)
            + AboveNametag.scaleValue()
            + S.d("mUECEA==", -504061047),
         this.f_05230747 / 2,
         12,
         -1
      );
      if (this.f_78495264.f_28396371 != null) {
         C_85589673.m_99423889(this.entityCx(), this.entityFeetY(), this.entityScale(), this.entityCx() - var1, this.headY() - var2, this.f_78495264.f_28396371);
      }

      float var4 = this.textScale();
      int var5 = this.lineY();
      int var6 = Math.round(this.f_11884601.m_09235706(S.d("oaISq7OXdRuyJ/qq0qAYsBZuxxexO+5vvegRCh/7w+8=", 582119251)) * var4);
      int var7 = this.entityCx() - var6 / 2;
      C_29058632.m_57734177(var7 - 2, var5 - 2, var7 + var6 + 2, var5 + Math.round(9.0F * var4) + 1, -1879048192);
      C_37925375.m_55305366();
      C_37925375.m_36201038(this.entityCx(), var5, 0.0F);
      C_37925375.m_77345436(var4, var4, 1.0F);
      this.f_11884601
         .m_27673420(
            S.d("vCJ3CK/mkZfq/9uVQXBHDE9XWsRfqzfzoWh6JEWC7PE=", 1986677474),
            -this.f_11884601.m_09235706(S.d("zJeFFuKLan0mBMNViZ3qk4HnutUIzilb/3+T+/JCais=", -256499575)) / 2.0F,
            0.0F,
            -1
         );
      C_37925375.m_23590488();
      int var8 = this.dragging ? Theme.ACCENT : -1862270977;
      C_29058632.m_57734177(var7 - 3, var5 - 3, var7 + var6 + 3, var5 - 2, var8);
      C_29058632.m_57734177(var7 - 3, var5 + Math.round(9.0F * var4) + 1, var7 + var6 + 3, var5 + Math.round(9.0F * var4) + 2, var8);
      super.m_93956703(var1, var2, var3);
   }

   protected void m_23755539(int var1, int var2, int var3) throws IOException {
      if (var3 == 0 && Math.abs(var2 - this.lineY()) <= 20) {
         this.dragging = true;
      } else {
         super.m_23755539(var1, var2, var3);
      }
   }

   protected void m_52921597(int var1, int var2, int var3, long var4) {
      if (this.dragging) {
         AboveNametag.setHeightValue(Math.round((this.headY() - var2) / 90.0F * 200.0F));
         ClickGui.markDirty();
      }
   }

   protected void m_47537840(int var1, int var2, int var3) {
      this.dragging = false;
      super.m_47537840(var1, var2, var3);
   }

   public void m_29921564() throws IOException {
      super.m_29921564();
      int var1 = Mouse.getEventDWheel();
      if (var1 != 0) {
         AboveNametag.setScaleValue(AboveNametag.scaleValue() + (var1 > 0 ? 5 : -5));
         ClickGui.markDirty();
      }
   }

   protected void m_30778170(C_85125467 var1) {
      if (var1.f_92999450 == 0) {
         this.f_78495264.m_52715402(this.parent);
      } else if (var1.f_92999450 == 1) {
         AboveNametag.setHeightValue(80);
         AboveNametag.setScaleValue(100);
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
