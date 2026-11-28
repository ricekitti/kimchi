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

public final class Recovered_38 extends Mod {
   private final Property delay = this.num(
      S.d("xGADvr99mxgZC/25VtY=", 274307564),
      S.d("8LsxtFrsBT1CuQ==", -597745964),
      0,
      0,
      9,
      S.d("6L129TTCi+sHCgng", 571370853),
      S.d(
         "wInpZ9LkfwGX3I3k9e/ePjvBcQzBcRAqHglJznTpOkCuSMc0J4uh49xQsAFMwy3jxbodKpGUlIi3dFz4JnGUS2eBWkS59QduaZSFEYvlCB9UNgFZV6TaikaGpKfbgWKmTrkNLTpi9rgl0cyPbdWy0w==",
         -1933009623
      )
   );
   private final Property onlyMoving = this.bool(
      S.d("lW2PRDjl8+30LM7Am/g=", 456566895),
      S.d("vdTFXgJHAH1osyLFvTBlzfBjZVlAwLfGZFSQGzK0Omm/SA==", 1162282396),
      false,
      S.d("cCPie73jfjDWiTYzc1J/D6kVQgfV2yxILF2ilgm4sDb1l/S7", -330336972)
   );

   public Recovered_38(Configuration var1) {
      super(
         var1,
         S.d("w1xQp3eRoeX9EFkKNiwZdrK8SCOOhxw2WZA=", 1792601888),
         S.d("Hr29XmtdjS+ZPbYG", 1542227852),
         S.d(
            "Jogjq5JXQAl8Q+x3FOq97Rw3i4QufdQy0yCF4AhjW43JYLioHc+K+Xyc5IBTf1s87lhUL3BsJ81LOQ69h78MvuUSFOss2Ni2GQKYtqQTLF0Zkb7VsL1PDrBgSka7PWmC3btRCg==",
            -140328381
         )
      );
   }

   @Override
   public String suffix() {
      return String.valueOf(this.delay.getInt(0));
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      EntityPlayerSP var3 = var2.field_71439_g;
      if (var1.phase == TickEvent.Phase.START && var1.player == var3 && var3 != null) {
         if (!this.onlyMoving.getBoolean()
            || var3.field_71158_b == null
            || var3.field_71158_b.field_78900_b != 0.0F
            || var3.field_71158_b.field_78902_a != 0.0F) {
            int var4 = this.delay.getInt(0) + 1;
            if (GameAccess.jumpTicks(var3) > var4) {
               GameAccess.setJumpTicks(var3, var4);
            }
         }
      }
   }
}
