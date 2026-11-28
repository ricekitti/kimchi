package com.snowy.util;

import com.snowy.auth.S;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import org.lwjgl.input.Mouse;

public final class FriendClick {
   private boolean wasDown;

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.START) {
         Minecraft var2 = Minecraft.func_71410_x();
         boolean var3 = var2.field_71462_r == null && var2.field_71415_G && Mouse.getButtonCount() > 2 && Mouse.isButtonDown(2);
         if (var3 && !this.wasDown && var2.field_71439_g != null && var2.field_71441_e != null) {
            EntityPlayer var4 = target(var2);
            if (var4 != null) {
               String var5 = var4.func_70005_c_();
               if (Friends.isFriend(var5)) {
                  Friends.remove(var5);
                  Conditions.message(
                     S.d("Mg1WOQ8bOToDs0UGbvw=", 964599564),
                     S.d("dgtSrw==", 169613848) + var5 + S.d("MXS8cp1XvDn7ZC3vAY7a5QfMKqozYjrGQbArg7g7qP5/tMg83mTBooIdJMrab1PasA7lSM1qq4eo5w==", -1590612395)
                  );
               } else if (Friends.add(var5)) {
                  Conditions.message(
                     S.d("RQyQTSTsCkTviRf29Ic=", 1446751586),
                     S.d("UXI+jw==", -1766230911) + var5 + S.d("ZeRyH5J2L0S+GclUMNY2+vxITz8re9nYfsazWmSQU3AYcBtAf+3T0iWOxb0=", 1126069276)
                  );
               }
            }
         }

         this.wasDown = var3;
      }
   }

   private static EntityPlayer target(Minecraft var0) {
      return var0.field_71476_x != null && var0.field_71476_x.field_72308_g instanceof EntityPlayer ? (EntityPlayer)var0.field_71476_x.field_72308_g : null;
   }
}
