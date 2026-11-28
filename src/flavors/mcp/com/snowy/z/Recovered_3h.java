package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.core.event.GuiScreenEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.util.Tooltips;
import java.util.ArrayList;
import java.util.Arrays;
import net.minecraft.client.Minecraft;

public final class Recovered_3h {
   private static final int MAX_WIDTH = 260;

   @SubscribeEvent
   public void onDrawScreen(GuiScreenEvent.DrawScreenEvent.Post var1) {
      if (Recovered_36.isChatScreen(var1.gui)) {
         for (Recovered_3p.TagHitbox var3 : Recovered_3p.getTagHitboxes()) {
            if (var1.mouseX >= var3.x && var1.mouseX < var3.x + var3.width && var1.mouseY >= var3.y && var1.mouseY < var3.y + var3.height) {
               ArrayList var4 = new ArrayList<>(Arrays.asList(var3.info.split(S.d("whs=", -518570090))));
               Minecraft var5 = Minecraft.getMinecraft();
               Tooltips.draw(var4, var1.mouseX, var1.mouseY, var1.gui.width, var1.gui.height, 260, var5.fontRendererObj);
               Recovered_3p.markEventTooltip();
               return;
            }
         }
      }
   }
}
