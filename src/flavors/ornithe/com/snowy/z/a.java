package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.core.event.GuiScreenEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.util.Tooltips;
import java.util.ArrayList;
import java.util.Arrays;
import net.minecraft.client.Minecraft;

public final class a {
   private static final int MAX_WIDTH = 260;

   @SubscribeEvent
   public void onDrawScreen(GuiScreenEvent.DrawScreenEvent.Post var1) {
      if (Recovered_2s.isChatScreen(var1.gui)) {
         for (h.TagHitbox var3 : h.getTagHitboxes()) {
            if (var1.mouseX >= var3.x && var1.mouseX < var3.x + var3.width && var1.mouseY >= var3.y && var1.mouseY < var3.y + var3.height) {
               ArrayList var4 = new ArrayList<>(Arrays.asList(var3.info.split(S.d("vgk=", -1593633281))));
               Minecraft var5 = Minecraft.m_20213497();
               Tooltips.draw(var4, var1.mouseX, var1.mouseY, var1.gui.f_05230747, var1.gui.f_07021018, 260, var5.f_21497584);
               h.markEventTooltip();
               return;
            }
         }
      }
   }
}
