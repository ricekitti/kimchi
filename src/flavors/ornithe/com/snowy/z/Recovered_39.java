package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.module.Mod;
import com.snowy.util.GameAccess;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_57778754;

public final class Recovered_39 extends Mod {
   private final Property delay = this.num(
      S.d("eytfGQYucyhnhYtpNWc=", -1774477420),
      S.d("kU9X1Q8sWb4E2g==", -1397605737),
      0,
      0,
      9,
      S.d("/vSHElhW7OCKUm7v", 528902800),
      S.d(
         "GHZWoYiuFPht5Y3EC0hiFnHp9tTSenWOjwEZX/UVCnX/1lwDwT6BAsOLx86hd++xd2cq51IyLvKYfvih82z1lTQi7oJMwI+/eQ+f5JKh2Ja+g2RP9syNxRRNDyZHyqMGtsb2FoymOGqGNpmJkQ8HhQ==",
         1673387290
      )
   );
   private final Property onlyMoving = this.bool(
      S.d("aaQeR7ktm+V9twhmCE0=", 1078856036),
      S.d("GlecdlEVp4vWIrOzart0hiYDYPOiV6jjQj2nzCJ8UHM/cA==", 1612032295),
      false,
      S.d("+U6h7oQr5LVCu81bB3h0Z5PN5TAUGDMjhNZaghhhmFaJXKFV", 47473796)
   );

   public Recovered_39(Configuration var1) {
      super(
         var1,
         S.d("TqNy9lBjWL6c03UUiZQX/3YkeYx9YwyJmRk=", -1737466388),
         S.d("697sBG+/bPJk9XWm", -1137905583),
         S.d(
            "yuKXrdJOCdxETNyAW2khP8GgDdIuIfBkC1LA3/0+K190ElMGDF4pI9PzAkWpwgQIzosTeLKRvVecFgBM+ZhVW8VBLUhdaAM7BOLjhIqfzv13q2KK48rPmkfU6kIIcA8RcLaRLg==",
            -650584481
         )
      );
   }

   @Override
   public String suffix() {
      return String.valueOf(this.delay.getInt(0));
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      C_57778754 var3 = var2.f_28396371;
      if (var1.phase == TickEvent.Phase.START && var1.player == var3 && var3 != null) {
         if (!this.onlyMoving.getBoolean() || var3.f_92990329 == null || var3.f_92990329.f_81168741 != 0.0F || var3.f_92990329.f_54482307 != 0.0F) {
            int var4 = this.delay.getInt(0) + 1;
            if (GameAccess.jumpTicks(var3) > var4) {
               GameAccess.setJumpTicks(var3, var4);
            }
         }
      }
   }
}
