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

public final class Recovered_3b extends Mod {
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

   public Recovered_3b(Configuration var1) {
      super(
         var1,
         S.d("uUGSucVofp58bw==", -34666294),
         S.d("Z/5g2C8dmVWjbhQK", 1982491592),
         S.d("Do0zjcwVllNz1BSlxkTEAqlthQxmxnz0+xg8NNuJBv5OcqSaLkcfTLo9ZrurYvVdQkok7MwHmteTuIEiUQehzdJKlgiZWvTGuiLckbJJ", -1115320462)
      );
      this.speed = this.dec(
         S.d("xYPGKjkJdWKg3Q==", -721332136),
         S.d("lQ6knQCHZJZ99w==", -1397532535),
         1.5,
         0.0,
         5.0,
         S.d("66A=", -550966284),
         S.d("Bcj6VrQMnCPX5kzj/MbTiJvo2Jw+q5rzd93tyBVASYSU3eC4c1u/aJuG3PlOVo5jChfksILBKnLqDILfb6tcaVALvosbKK+7I1hIZ17/5zRhqy5U", 946837909)
      );
      this.moving = this.bool(
         S.d("Vts319Yv3S3vQROHiu4NJbFa+Lo=", 2023333493),
         S.d("ZYccdum8mOC4phHudQoLYvRVYlhZi5zyHRHojnYE0/xoFQ==", 1080122168),
         false,
         S.d("6XxhOGx2UscHaNQW9zStFcZcI2qEXQ1aXahghV9Z1WztGqK9Z9wJ5nHd2zCfiNQgDy8lxg==", -892125202)
      );
      this.falling = this.bool(
         S.d("1ejumyNCeDrEfkJVPiifJ0bo/Kk=", -1151467936),
         S.d("tqZ6xKqh1FTKCv8YlB1M6WKVUjgH9F/A", -176254684),
         false,
         S.d("DJMy+80TIlCGoEvjLIiZqp5+eBEEgPVbm3g4ormS1MZc1JG5fZc=", 1419606679)
      );
      this.damaged = this.bool(
         S.d("Z6ATGENCyDcKIqpbACwSjxGn22o=", 680888445),
         S.d("Qfzo7dYa2gAZ2ITzTYTxbmwKPw26smLDONpzkxcfSho=", 1746085927),
         false,
         S.d("G5lcf3LuOE7Yzk3ozAKbSOi9JgGB/wuUpBIsxMv/f8xhjhN8bkBy8hbH2bJNL3oQarYhvZ7iIQDSrbCK+QqUxwFCCfM+nMnWbUvz0NbAjDM=", 962913517)
      );
      this.balance = this.bool(
         S.d("jKAdDA3OGdO6Bg==", -728101643),
         S.d("FSI4ZIPdiNt81BwpY0k=", 983211937),
         false,
         S.d(
            "DGmSPGq2LLIFtjAcGfyM5iTE7rW0WRiSPYxiuMADMoTgW5133JcFv2k9/sbrMhRFoAzdf/RpEBL9VY2dCyJU2/kLw4I+IPl9XcekP5JiUEiOlaABoHE8daO7bg0NsVFOI8OCHReZ",
            -564330175
         )
      );
      this.payBack = this.dec(
         S.d("RQltqKGTKK5Mnw==", -483430783),
         S.d("3ibY8nmKVrZkEPku2mIW7s5rrQoWZbS5LOqsyQ==", 949561774),
         0.7,
         0.3,
         0.95,
         S.d("WMk=", -860738367),
         S.d("Exjo9gWgnXbUjb0CtUSXlyzQvBwZeIQ9SSr9J0vhKHAv3ypQ+Urym3jgz3QqVcJoA7HO8hW9TYZ9VO0S", 170018355)
      );
      this.resetOnInput = this.bool("Reset on Input", "reset_on_input", false, "Set Timer to 1x for one second after a new key press, mouse click, or hotbar switch.");
      this.shownWhen(this.payBack, this.whenOn(this.balance));
   }

   @Override
   public String suffix() {
      return String.format(Locale.ROOT, S.d("d8yUfeL2njgpgQ==", -409504754), this.speed.getDouble(1.0));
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
         Minecraft var2 = Minecraft.func_71410_x();
         Timer var3 = GameAccess.timer(var2);
         long var4 = System.nanoTime();
         double var6 = this.lastFrame == 0L ? 0.0 : Math.min(250.0, (var4 - this.lastFrame) / 1000000.0);
         this.lastFrame = var4;
         this.pollResetInput(var4, var2.field_71439_g == null ? -1 : var2.field_71439_g.field_71071_by.field_70461_c);
         if (var3 != null) {
            if (var3.field_74278_d < 1.0F && var4 - this.lastTick > 50000000L) {
               input(var2);
            }

            float var8 = this.rate(var2);
            if (this.balance.getBoolean()) {
               this.ahead = this.ahead + (var3.field_74278_d - 1.0) * var6;
               this.ahead = Math.max(0.0, Math.min(this.ahead, 10000.0));
               if (var8 <= 1.0F && this.ahead > 0.0) {
                  var8 = (float)this.payBack.getDouble(0.7);
               }
            } else {
               this.ahead = 0.0;
            }

            if (this.resetOnInput.getBoolean() && var4 < this.resetUntil) var8 = 1.0F;
            var3.field_74278_d = var8;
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
      EntityPlayerSP var2 = var1.field_71439_g;
      if (var2 == null || var1.field_71441_e == null) {
         return 1.0F;
      } else if (this.moving.getBoolean() && var2.field_71158_b != null && var2.field_71158_b.field_78900_b == 0.0F && var2.field_71158_b.field_78902_a == 0.0F
         )
       {
         return 1.0F;
      } else if (!this.falling.getBoolean() || !var2.field_70122_E && !(var2.field_70181_x >= 0.0)) {
         return !this.damaged.getBoolean() || var2.field_70737_aN > 0 && !Knockback.hurtByEnvironment(var2) ? (float)this.speed.getDouble(1.0) : 1.0F;
      } else {
         return 1.0F;
      }
   }

   private static void input(Minecraft var0) {
      if (var0.field_71462_r != null) {
         try {
            var0.field_71462_r.func_146269_k();
         } catch (IOException var3) {
         }
      } else if (var0.field_71439_g != null) {
         while (var0.field_71462_r == null && Mouse.next()) {
            int var1 = Mouse.getEventButton();
            if (var1 >= 0) {
               boolean var2 = Mouse.getEventButtonState();
               KeyBinding.func_74510_a(var1 - 100, var2);
               if (var2) {
                  KeyBinding.func_74507_a(var1 - 100);
                  if (!var0.field_71415_G) {
                     var0.func_71381_h();
                  }
               }
            }
         }

         while (var0.field_71462_r == null && Keyboard.next()) {
            int var4 = Keyboard.getEventKey() == 0 ? Keyboard.getEventCharacter() + 256 : Keyboard.getEventKey();
            boolean var6 = Keyboard.getEventKeyState();
            KeyBinding.func_74510_a(var4, var6);
            if (var6) {
               KeyBinding.func_74507_a(var4);
               if (var4 == 1) {
                  var0.func_71385_j();
               }
            }
         }

         if (var0.field_71462_r == null) {
            GameSettings var5 = var0.field_71474_y;
            boolean var7 = var5.field_74343_n != EnumChatVisibility.HIDDEN;
            if (var5.field_151445_Q.func_151468_f()) {
               if (var0.field_71442_b.func_110738_j()) {
                  var0.field_71439_g.func_175163_u();
               } else {
                  var0.func_147114_u().func_147297_a(new C16PacketClientStatus(EnumState.OPEN_INVENTORY_ACHIEVEMENT));
                  var0.func_147108_a(new GuiInventory(var0.field_71439_g));
               }
            } else if (var7 && var5.field_74310_D.func_151468_f()) {
               var0.func_147108_a(new GuiChat());
            } else if (var7 && var5.field_74323_J.func_151468_f()) {
               var0.func_147108_a(new GuiChat(S.d("cXM=", -1407663628)));
            }
         }
      }
   }

   @Override
   protected void onDisable() {
      Timer var1 = GameAccess.timer(Minecraft.func_71410_x());
      if (var1 != null) {
         var1.field_74278_d = 1.0F;
      }

      this.ahead = 0.0;
      this.lastFrame = 0L;
      this.resetUntil = 0L;
      this.resetRearmAt = 0L;
      this.inputReady = false;
      this.previousSlot = -1;
   }
}
