package com.snowy.gui;

import com.snowy.auth.S;
import com.snowy.gui.render.GuiRender;
import net.minecraft.unmapped.C_85740840;

public final class RenderTest extends C_85740840 {
   private static final int BG = -15856618;
   private static final int BLUE = -10701825;
   private static final int PINK = -34627;
   private static final int ICE = -9058049;
   private static final int LAV = -4611585;
   private static final int GOLD = -8090;
   private static final int MINT = -8585296;

   public void m_93956703(int var1, int var2, float var3) {
      m_57734177(0, 0, this.f_05230747, this.f_07021018, -15856618);
      byte var4 = 10;
      byte var5 = 66;
      byte var6 = 44;
      byte var7 = 12;
      this.f_11884601.m_27673420(S.d("IENUOdGvP5E=", 1384671241), var4, 6.0F, -4213034);
      this.f_11884601.m_27673420(S.d("ybQwQY1s", 1868370411), var5, 6.0F, -4213034);
      Draw.round(var4, 18.0F, var6, var6, var7, -10701825);
      GuiRender.fill(var5, 18.0F, var6, var6, var7, -10701825);
      Draw.roundVertical(var4, 70.0F, var6, var6, var7, -34627, -9058049);
      GuiRender.gradient(var5, 70.0F, var6, var6, var7, -34627, -9058049, false);
      Draw.roundOutline(var4, 122.0F, var6, var6, var7, 1.5F, -4611585, null);
      GuiRender.border(var5, 122.0F, var6, var6, var7, 1.5F, -4611585);

      for (int var8 = 0; var8 < 5; var8++) {
         Draw.round(var4 + var8 * 20, 176.0F, 16.0F, 16.0F, 4.0F, -10701825);
         GuiRender.fill(var5 + var8 * 20, 176.0F, 16.0F, 16.0F, 4.0F, -10701825);
      }

      this.f_11884601
         .m_27673420(S.d("5cqhI4QKhO2opjzAr/4JPnsgP95/Uw==", 1945113731) + GuiRender.shaderPath(), var4, 198.0F, GuiRender.shaderPath() ? -8585314 : -39836);
      short var12 = 210;
      byte var9 = 24;
      short var10 = 150;
      short var11 = 150;
      this.f_11884601.m_27673420(S.d("4Qyz0KPBmP3oROqLtm55r9CiLCo=", 1857687221), var12, var9 - 14, -4213034);
      GuiRender.gradient(var12, var9, var10, var11, 14.0F, -34627, -9058049, false);
      Draw.circle(var12 + 40, var9 + 42, 26.0F, -8090);
      Draw.circle(var12 + 112, var9 + 104, 30.0F, -8585296);
      Draw.circle(var12 + 72, var9 + 120, 18.0F, -4611585);
      GuiRender.blurBackground();
      GuiRender.frostedPanel(var12 + 18, var9 + 44, var10 - 36, var11 - 70, 16.0F, 956301311);
      GuiRender.border(var12 + 18, var9 + 44, var10 - 36, var11 - 70, 16.0F, 1.2F, -2130706433);
      this.f_11884601
         .m_27673420(
            S.d("8cxPVt9K9nCcT8uUqrsaTzhjKCXsK4l3tRTk1ogDGTZCKHg4+u0nUihKkjP2pxzSW8AxZw==", 460706701) + GuiRender.blurReady() + S.d("ptY=", 1749006038),
            var12,
            var9 + var11 + 6,
            GuiRender.blurReady() ? -8585314 : -39836
         );
   }

   public boolean m_94022149() {
      return false;
   }
}
