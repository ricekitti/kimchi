package com.snowy.gui;

import com.snowy.auth.S;
import net.minecraft.unmapped.C_04091279;
import net.minecraft.unmapped.C_23078083;

public final class CommandSnowy extends C_04091279 {
   public String m_72533879() {
      return S.d("bUVHHc2q50CaKHJS", 1786615941);
   }

   public String m_81771772(C_23078083 var1) {
      return S.d("U8tBtVIal8O7VQ1OICo=", 603958752);
   }

   public int m_09735553() {
      return 0;
   }

   public boolean m_52842527(C_23078083 var1) {
      return true;
   }

   public void m_57379810(C_23078083 var1, String[] var2) {
      GuiOpener.INSTANCE.open(ClickGui.create());
   }
}
