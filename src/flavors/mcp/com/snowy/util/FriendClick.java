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
         Minecraft var2 = Minecraft.getMinecraft();
         boolean var3 = var2.currentScreen == null && var2.inGameHasFocus && Mouse.getButtonCount() > 2 && Mouse.isButtonDown(2);
         if (var3 && !this.wasDown && var2.thePlayer != null && var2.theWorld != null) {
            EntityPlayer var4 = target(var2);
            if (var4 != null) {
               String var5 = var4.getName();
               if (Friends.isFriend(var5)) {
                  Friends.remove(var5);
                  Conditions.message(
                     S.d("j7GEOpjlxc4gyo8KOLA=", -494884933),
                     S.d("m5wLZQ==", -1662818497) + var5 + S.d("KFHsWkYi0aZED/sP7hLeAzLRjGC48ECM9DSaCDaFGl9p5FSHn3ynaHUiUA1zRmwUkrI8G598kH3oWA==", 1556726542)
                  );
               } else if (Friends.add(var5)) {
                  Conditions.message(
                     S.d("pdLzfo7TAUguYK/XNBw=", -1298869895),
                     S.d("8d+P7w==", 26990968) + var5 + S.d("ZICtxC+oUeqdnauCaoXzJdhk8kVlYvz7ezLWslIMjnZk8S3+i+n67Elu4Qs=", -101625438)
                  );
               }
            }
         }

         this.wasDown = var3;
      }
   }

   private static EntityPlayer target(Minecraft var0) {
      return var0.objectMouseOver != null && var0.objectMouseOver.entityHit instanceof EntityPlayer ? (EntityPlayer)var0.objectMouseOver.entityHit : null;
   }
}
