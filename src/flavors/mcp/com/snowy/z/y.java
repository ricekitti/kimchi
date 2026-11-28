package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.module.Mod;
import com.snowy.util.ServerSprint;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.potion.Potion;

public final class y extends Mod {
   public static final String LEGIT = S.d("i+1jZ/sQSr57dQ==", -55278227);
   public static final String OMNI = S.d("kzTjU7dmyqI=", -1406507408);
   private final Property mode = this.mode(
      S.d("+H20ZM+u17z3kaxljT3ffXcp", 429184335),
      S.d("3MpLrz7u7rI=", -1118061049),
      S.d("cO60z+P1ADpSwA==", 1360929154),
      new String[]{S.d("k92n/o8kAeG2jQ==", -1029818791), S.d("aT7M3ozSxNo=", 2052660204)},
      S.d(
         "28Ucw0EHCNBikIvNnyzQ2Dl0nLsP6o9yGvjUD1yZAgC/cX9sYcHNSanE5qKwfWvMLx+lmFKSlUJwbA6UGEfzEpqakgxQMive4X0eWnD80mocCE0FsDvpfyag93JNSm1u8dLbS1ynW2jgFVBgaCwDLjO5mZqiAPMMIfHqIXlBt0fzvZJ3++uInEzoYhVTxfkOT0Vh76pn59g8cNaa+NBKjrDtwDg9IKb207yMc0Bw1rCS2ZwtgBoz0RJaZSK9azgpaDWK5HDWeej3fuCPJ7wxyNoMLk/hYUttjvE+irqVWQ3mobs1bT/ooZ/t",
         -1257245861
      )
   );
   private final Property usingItem = this.bool(
      S.d("nD2uW2NCO2CkYdaz7cSp0VQP", 1732590009),
      S.d("eu7FrxYPuPttMLc+S/vM8XVBOgpG7QgTFsl3eJK3Gn0=", 1514024870),
      false,
      S.d(
         "MJ6ggyLOByYnzBDDv195ZZOSE/tbIXeuVLtgILPTFJngcpg12s9ypKTgKTC5VUhe6qtZze3dUlfki+0rngML59nT9hSmVdjQ+FV7C4P702/GC2PMUVVcAGb4N1lHtrgnST5RfIImxvS3KXNT+dOnFw==",
         1993537201
      )
   );
   private boolean holding;

   public y(Configuration var1) {
      super(
         var1,
         S.d("Hvk6Rjn3AJRaXg6n", 1672999302),
         S.d("YkBiDI7qWGLgGSpa", -118264627),
         S.d("jYtamuhRXRi1VWGrPCUBhaLr2BQvxDXvkAZxJMVIOwIgAxvDBKS6h6XDNq7OWKlhYkxhetm/vqE=", -1373429324)
      );
      this.shownWhen(this.usingItem, this.whenMode(this.mode, S.d("KbgLTGojv7A=", 1396431321)));
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.phase == TickEvent.Phase.START && this.on() && var2.thePlayer != null) {
         boolean var3 = var2.currentScreen == null && var2.inGameHasFocus || w.walking();
         int var4 = var2.gameSettings.keyBindSprint.getKeyCode();
         if (var3) {
            KeyBinding.setKeyBindState(var4, true);
            this.holding = true;
         } else if (this.holding) {
            KeyBinding.setKeyBindState(var4, false);
            this.holding = false;
         }
      }
   }

   @Override
   protected void onPreMove(EntityPlayerSP var1) {
      if (S.d("2OiHB5sp6hw=", 650125317).equals(this.mode.getString()) && !ServerSprint.stoppedThisTick(var1)) {
         boolean var2 = var1.moveForward != 0.0F || var1.moveStrafing != 0.0F;
         boolean var3 = var1.getFoodStats().getFoodLevel() > 6 || var1.capabilities.allowFlying;
         if (var2
            && var3
            && !var1.isSneaking()
            && !var1.isCollidedHorizontally
            && !var1.isPotionActive(Potion.blindness)
            && (this.usingItem.getBoolean() || !var1.isUsingItem())
            && !var1.isSprinting()) {
            var1.setSprinting(true);
         }
      }
   }

   @Override
   protected void onDisable() {
      Minecraft var1 = Minecraft.getMinecraft();
      if (this.holding) {
         int var2 = var1.gameSettings.keyBindSprint.getKeyCode();
         KeyBinding.setKeyBindState(var2, w.physicallyDown(var2));
         this.holding = false;
      }
   }
}
