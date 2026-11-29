package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.module.Mod;
import com.snowy.util.GameAccess;
import com.snowy.util.Knockback;
import java.io.IOException;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.player.EntityPlayer.EnumChatVisibility;
import net.minecraft.network.play.client.C16PacketClientStatus;
import net.minecraft.network.play.client.C16PacketClientStatus.EnumState;
import net.minecraft.util.Timer;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public final class z extends Mod {
   private final Property speed;
   private final Property moving;
   private final Property falling;
   private final Property damaged;
   private final Property balance;
   private final Property payBack;
   private final Property resetOnInput;
   private final boolean[] keysDown = new boolean[256];
   private final boolean[] buttonsDown = new boolean[5];
   private boolean inputReady;
   private int previousSlot = -1;
   private long resetUntil;
   private long resetRearmAt;
   private double ahead;
   private long lastFrame;
   private long lastTick = System.nanoTime();

   public z(Configuration var1) {
      super(
         var1,
         S.d("x/leGrTf6j1iSw==", -1028258764),
         S.d("e/UL/Tgea5KRGtDj", 1119474683),
         S.d("1T5rC+wrxWVZmr2E9LsRWcfv8hMrkGeyJDPfR0cE3AU29bOnKTAfhMk2km6lW/QXhbPHc9JpK4yQAWCRd2wBl/lo6qq9V15t+anrDxe7", -278221689)
      );
      this.speed = this.dec(
         S.d("+eJTkZcKtIu3XA==", -1114274891),
         S.d("P+QrelRX794neQ==", 2013396555),
         1.5,
         0.0,
         5.0,
         S.d("n8Y=", -1453097624),
         S.d("2ODe7jq/8k/WswQFDqU6tfkGWe8YZrVInmXJ44gHKE9Nd9n4XAYRzhjvWxNwwZjXSLrpxvzSSoTj0tAW/tQZejRP4NwKZMUSb85ucxC0Vu49r8RR", -116608504)
      );
      this.moving = this.bool(
         S.d("auUG9uB1lw+SFmVL0YMACuA/is4=", -423309507),
         S.d("Z8Asa+pdnNz5QBEg8xHYaHlFBG/GUn50lCf1N6aUK8KqdA==", -642796032),
         false,
         S.d("tvJVV1VaruL6dkYvb91+rE8RKcDdumNB/77HMnkCk85j152dhMXk2rue0ObDVrJ28E4MYw==", 854785417)
      );
      this.falling = this.bool(
         S.d("b3fO2k8CFNmMAHgij0z1XCWVWxs=", -1519598770),
         S.d("Sf6Nh4SEOEOVoy3/J4dBVmHSGZ9yZxSZ", -1643549938),
         false,
         S.d("DLKTmuOHhvFBA5ATMM9SlXhBDMk4Vs7nL48p26VeHlLVmwF7OfQ=", -577321953)
      );
      this.damaged = this.bool(
         S.d("TirhEFxLoV8ecpMRLghlcxssuxk=", -1000390964),
         S.d("+IjxblDR7t0Zdig6a4PKXOdoBgQTpQXDhkbUftgfyzI=", -1815480533),
         false,
         S.d("fbI8IqDtqSA1KXLw9zdeUWTzTNLJotP5K6b+jX3LEd7fMO7iDq8ZY4lJbbEGWlcAgjcjWJV5l+YHsGIS8ufSE9HxK69FFFf2tRr1F5FjW8A=", -798145388)
      );
      this.balance = this.bool(
         S.d("tGJdGpWK1yr9gA==", 1219575001),
         S.d("YSqr9rq3wuJaS94h1VI=", -624402303),
         false,
         S.d(
            "f+6YCBFVlyg5cXE2TWuQd702Zx1aXjhthbn5+81B8kT/MbmIs6u+qaJEuFzFbJt/yHfnaBLXaxPZ/zm0u36VWUfT5bacDOiUmfIplFGfjk5hOqUWDcy5J0w/EKK/gn52nqeD+zuQ",
            1165104307
         )
      );
      this.payBack = this.dec(
         S.d("xFzz3n6wYLQvDA==", 237624050),
         S.d("qg5SoSX7f4pANRV1Fiv+0sJKy+P5yJj2zYZkug==", -658893297),
         0.7,
         0.3,
         0.95,
         S.d("v3U=", -763733552),
         S.d("fzE6Il0ZuxUBFfmZBoGYzctmW9LKRPyEsdWDZKDwooa88JpCdijLpiKDeFRVxXn+O67swJCQ7FeAip2X", -1992807135)
      );
      this.resetOnInput = this.bool("Reset on Input", "reset_on_input", false, "Set Timer to 1x for one second after a new key press, mouse click, or hotbar switch.");
      this.shownWhen(this.payBack, this.whenOn(this.balance));
   }

   @Override
   public String suffix() {
      return String.format(Locale.ROOT, S.d("8wXL/3m315S9wQ==", 1889180947), this.speed.getDouble(1.0));
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.START) {
         this.lastTick = System.nanoTime();
      }
   }

   @SubscribeEvent
   public void onRenderTick(TickEvent.RenderTickEvent var1) {
      if (var1.phase == TickEvent.Phase.START && this.on()) {
         Minecraft var2 = Minecraft.getMinecraft();
         Timer var3 = GameAccess.timer(var2);
         long var4 = System.nanoTime();
         double var6 = this.lastFrame == 0L ? 0.0 : Math.min(250.0, (var4 - this.lastFrame) / 1000000.0);
         this.lastFrame = var4;
         this.pollResetInput(var4, var2.thePlayer == null ? -1 : var2.thePlayer.inventory.currentItem);
         if (var3 != null) {
            if (var3.timerSpeed < 1.0F && var4 - this.lastTick > 50000000L) {
               input(var2);
            }

            float var8 = this.rate(var2);
            if (this.balance.getBoolean()) {
               this.ahead = this.ahead + (var3.timerSpeed - 1.0) * var6;
               this.ahead = Math.max(0.0, Math.min(this.ahead, 10000.0));
               if (var8 <= 1.0F && this.ahead > 0.0) {
                  var8 = (float)this.payBack.getDouble(0.7);
               }
            } else {
               this.ahead = 0.0;
            }

            if (this.resetOnInput.getBoolean() && var4 < this.resetUntil) var8 = 1.0F;
            var3.timerSpeed = var8;
         }
      }
   }

   private void pollResetInput(long now, int slot) {
      boolean active = this.resetOnInput.getBoolean();
      boolean changed = this.inputReady && this.previousSlot >= 0 && slot != this.previousSlot;
      this.previousSlot = slot;
      for (int key = 0; key < this.keysDown.length; key++) {
         boolean down = Keyboard.isKeyDown(key);
         if (this.inputReady && down && !this.keysDown[key]) changed = true;
         this.keysDown[key] = down;
      }
      for (int button = 0; button < this.buttonsDown.length; button++) {
         boolean down = Mouse.isButtonDown(button);
         if (this.inputReady && down && !this.buttonsDown[button]) changed = true;
         this.buttonsDown[button] = down;
      }
      this.inputReady = true;
      if (active && changed && now >= this.resetRearmAt) {
         this.resetUntil = now + 1000000000L;
         this.resetRearmAt = this.resetUntil + 1000000000L;
      }
   }

   private float rate(Minecraft var1) {
      EntityPlayerSP var2 = var1.thePlayer;
      if (var2 == null || var1.theWorld == null) {
         return 1.0F;
      } else if (this.moving.getBoolean() && var2.movementInput != null && var2.movementInput.moveForward == 0.0F && var2.movementInput.moveStrafe == 0.0F) {
         return 1.0F;
      } else if (!this.falling.getBoolean() || !var2.onGround && !(var2.motionY >= 0.0)) {
         return !this.damaged.getBoolean() || var2.hurtTime > 0 && !Knockback.hurtByEnvironment(var2) ? (float)this.speed.getDouble(1.0) : 1.0F;
      } else {
         return 1.0F;
      }
   }

   private static void input(Minecraft var0) {
      if (var0.currentScreen != null) {
         try {
            var0.currentScreen.handleInput();
         } catch (IOException var3) {
         }
      } else if (var0.thePlayer != null) {
         while (var0.currentScreen == null && Mouse.next()) {
            int var1 = Mouse.getEventButton();
            if (var1 >= 0) {
               boolean var2 = Mouse.getEventButtonState();
               KeyBinding.setKeyBindState(var1 - 100, var2);
               if (var2) {
                  KeyBinding.onTick(var1 - 100);
                  if (!var0.inGameHasFocus) {
                     var0.setIngameFocus();
                  }
               }
            }
         }

         while (var0.currentScreen == null && Keyboard.next()) {
            int var4 = Keyboard.getEventKey() == 0 ? Keyboard.getEventCharacter() + 256 : Keyboard.getEventKey();
            boolean var6 = Keyboard.getEventKeyState();
            KeyBinding.setKeyBindState(var4, var6);
            if (var6) {
               KeyBinding.onTick(var4);
               if (var4 == 1) {
                  var0.displayInGameMenu();
               }
            }
         }

         if (var0.currentScreen == null) {
            GameSettings var5 = var0.gameSettings;
            boolean var7 = var5.chatVisibility != EnumChatVisibility.HIDDEN;
            if (var5.keyBindInventory.isPressed()) {
               if (var0.playerController.isRidingHorse()) {
                  var0.thePlayer.sendHorseInventory();
               } else {
                  var0.getNetHandler().addToSendQueue(new C16PacketClientStatus(EnumState.OPEN_INVENTORY_ACHIEVEMENT));
                  var0.displayGuiScreen(new GuiInventory(var0.thePlayer));
               }
            } else if (var7 && var5.keyBindChat.isPressed()) {
               var0.displayGuiScreen(new GuiChat());
            } else if (var7 && var5.keyBindCommand.isPressed()) {
               var0.displayGuiScreen(new GuiChat(S.d("rKs=", -11194929)));
            }
         }
      }
   }

   @Override
   protected void onDisable() {
      Timer var1 = GameAccess.timer(Minecraft.getMinecraft());
      if (var1 != null) {
         var1.timerSpeed = 1.0F;
      }

      this.ahead = 0.0;
      this.lastFrame = 0L;
      this.resetUntil = 0L;
      this.resetRearmAt = 0L;
      this.inputReady = false;
      this.previousSlot = -1;
   }
}
