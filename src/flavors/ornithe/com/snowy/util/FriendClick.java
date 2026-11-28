package com.snowy.util;

import com.snowy.auth.S;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_40996800;
import org.lwjgl.input.Mouse;

public final class FriendClick {
   private boolean wasDown;

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.START) {
         Minecraft var2 = Minecraft.m_20213497();
         boolean var3 = var2.f_70816363 == null && var2.f_92501186 && Mouse.getButtonCount() > 2 && Mouse.isButtonDown(2);
         if (var3 && !this.wasDown && var2.f_28396371 != null && var2.f_26407825 != null) {
            C_40996800 var4 = target(var2);
            if (var4 != null) {
               String var5 = var4.m_98997855();
               if (Friends.isFriend(var5)) {
                  Friends.remove(var5);
                  Conditions.message(
                     S.d("VOKggCzZsm7nkBxgL/U=", -952658298),
                     S.d("UNUeTw==", 421300730) + var5 + S.d("dxf1RZ6ztLD4MMTqFnZy2KAGYERs1kH96Vy+/a9BtBfRK4leLNCaRmNn3eDWlUQSyT9ZnritzZnIow==", -2071231193)
                  );
               } else if (Friends.add(var5)) {
                  Conditions.message(
                     S.d("x5P4wkq7ECBtkrWvG14=", -1915142994),
                     S.d("tFk1QA==", -1592926498) + var5 + S.d("hdODay8kPCVsB5QwnHcNxrrAEV/nNODkiU4yHm9iuJEoI0SiUkN+ms59M2g=", 101205611)
                  );
               }
            }
         }

         this.wasDown = var3;
      }
   }

   private static C_40996800 target(Minecraft var0) {
      return var0.f_81460813 != null && var0.f_81460813.f_38514196 instanceof C_40996800 ? (C_40996800)var0.f_81460813.f_38514196 : null;
   }
}
