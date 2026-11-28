package com.snowy.util;

import com.snowy.auth.S;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import org.lwjgl.input.Mouse;

public final class FriendClick {
   private boolean wasDown;

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.START) {
         ave var2 = ave.A();
         boolean var3 = var2.m == null && var2.w && Mouse.getButtonCount() > 2 && Mouse.isButtonDown(2);
         if (var3 && !this.wasDown && var2.h != null && var2.f != null) {
            wn var4 = target(var2);
            if (var4 != null) {
               String var5 = var4.e_();
               if (Friends.isFriend(var5)) {
                  Friends.remove(var5);
                  Conditions.message(
                     S.d("LbvjOmJ0dQVHXz4B+iw=", -1970366437),
                     S.d("8YLQ+w==", -385362563) + var5 + S.d("BlNIgaD7LaZbp9W2YaUEeo4YWEuPkCpGVdmh6VWMZtzPBieDBxmzVFazIuWsqadVNst7j6wR5NKOhA==", 2032757970)
                  );
               } else if (Friends.add(var5)) {
                  Conditions.message(
                     S.d("xgqzHvS9IVkdDLbBFSg=", 988873575),
                     S.d("cIe1iw==", 1405313189) + var5 + S.d("oNgJJ9jSGepgfhWDP/q/f/+BB4mYcL8r4Q0Cgl7Pt88utaTYgT/so1VVkoo=", 66201367)
                  );
               }
            }
         }

         this.wasDown = var3;
      }
   }

   private static wn target(ave var0) {
      return var0.s != null && var0.s.d instanceof wn ? (wn)var0.s.d : null;
   }
}
