package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.core.event.GuiScreenEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.util.Tooltips;
import java.util.ArrayList;
import java.util.Arrays;
import net.minecraft.client.Minecraft;

public final class c {
   private static final int MAX_WIDTH = 260;

   @SubscribeEvent
   public void onDrawScreen(GuiScreenEvent.DrawScreenEvent.Post var1) {
      if (Recovered_2t.isChatScreen(var1.gui)) {
         for (g.TagHitbox var3 : g.getTagHitboxes()) {
            if (var1.mouseX >= var3.x && var1.mouseX < var3.x + var3.width && var1.mouseY >= var3.y && var1.mouseY < var3.y + var3.height) {
               ArrayList var4 = new ArrayList<>(Arrays.asList(var3.info.split(S.d("Omg=", 22512107))));
               Minecraft var5 = Minecraft.func_71410_x();
               Tooltips.draw(var4, var1.mouseX, var1.mouseY, var1.gui.field_146294_l, var1.gui.field_146295_m, 260, var5.field_71466_p);
               g.markEventTooltip();
               return;
            }
         }
      }
   }
}
