package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.core.event.GuiScreenEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.util.Tooltips;
import java.util.ArrayList;
import java.util.Arrays;

public final class Recovered_8 {
   private static final int MAX_WIDTH = 260;

   @SubscribeEvent
   public void onDrawScreen(GuiScreenEvent.DrawScreenEvent.Post var1) {
      if (Recovered_2s.isChatScreen(var1.gui)) {
         for (j.TagHitbox var3 : j.getTagHitboxes()) {
            if (var1.mouseX >= var3.x && var1.mouseX < var3.x + var3.width && var1.mouseY >= var3.y && var1.mouseY < var3.y + var3.height) {
               ArrayList var4 = new ArrayList<>(Arrays.asList(var3.info.split(S.d("92s=", -1069146627))));
               ave var5 = ave.A();
               Tooltips.draw(var4, var1.mouseX, var1.mouseY, var1.gui.l, var1.gui.m, 260, var5.k);
               j.markEventTooltip();
               return;
            }
         }
      }
   }
}
