package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.module.Mod;
import com.snowy.util.GameAccess;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;

public final class x extends Mod {
   private final Property delay = this.num(
      S.d("D/nFUpUuRVZfnd3zhdo=", 833606462),
      S.d("jYu4h55p8xDtCA==", -368997462),
      0,
      0,
      9,
      S.d("q4I4La8iQU93IFQj", -1342981681),
      S.d(
         "OAfwp4kcN+bo2QMK9FOsG2pqhrEqTdG6DCrxcWDbuiCv6j89XyBnt9LdVKIqLdy8SG5oNJTb7HxFPCLTAp57Y+55NNNbPiRcHxRwZNW1O1wWhB7Jgo7UwfGT2uAfYchjpDQRbcgJyZwWuXSkC3yVrQ==",
         -1052306665
      )
   );
   private final Property onlyMoving = this.bool(
      S.d("NB/25pmcG2JmtuwQtWM=", -425180764),
      S.d("bWbux/2KBXHPpdI2IFKMoKAEmpr+8aLGICH5vBQpsxgO8g==", 2106592780),
      false,
      S.d("bdtbpBWa8Zzo0MKMxE1xG6tC2TD5Dwwcg8UhFfzmc79kamWW", -819838069)
   );

   public x(Configuration var1) {
      super(
         var1,
         S.d("ZCb/XOtt1PPLnIuIJmCzJkcGPYbdH8JcGHQ=", 1101268587),
         S.d("uXed8pVV8pC1goGf", 1520380213),
         S.d(
            "Etqg5XTbSk44MVg1XbIA06yxWZYLEkqgBve6pxGTuL/XMdTbsnolg43tqmI70ACrLjfGXhsQreMxdGdyDL8fGz3rlvbbNzFHHRnN+Fl3JhxBb/csddNiyQ6sau45f9QfT/m/dw==",
            -1093493638
         )
      );
   }

   @Override
   public String suffix() {
      return String.valueOf(this.delay.getInt(0));
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      EntityPlayerSP var3 = var2.thePlayer;
      if (var1.phase == TickEvent.Phase.START && var1.player == var3 && var3 != null) {
         if (!this.onlyMoving.getBoolean() || var3.movementInput == null || var3.movementInput.moveForward != 0.0F || var3.movementInput.moveStrafe != 0.0F) {
            int var4 = this.delay.getInt(0) + 1;
            if (GameAccess.jumpTicks(var3) > var4) {
               GameAccess.setJumpTicks(var3, var4);
            }
         }
      }
   }
}
