package com.snowy.z;

import net.minecraft.obf.*;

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
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public final class Recovered_3c extends Mod {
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

   public Recovered_3c(Configuration var1) {
      super(
         var1,
         S.d("xRaQZlJRbOZYzA==", 1643173613),
         S.d("PAE88bMatAFNsGta", -352865013),
         S.d("OfgRMGBWA6VChURTNPix7ix10Z5lGVYkoWqRph2euN39/HO/kKlVDCQ/tR6Q956i8Fz35qzreuP0PZYdfxF3+eGWOrM72wxWlkmKEmVa", -1679743200)
      );
      this.speed = this.dec(
         S.d("PT1JaPITjkMlcg==", -505254380),
         S.d("Z5re7ZB+D3U1Vw==", -1987610714),
         1.5,
         0.0,
         5.0,
         S.d("ES4=", 827730013),
         S.d("0murQ6EO5LuYGk/5xGRwVORshGb3gT1RK1DGq29OWTicXNRxu48oSxP7hlB550BgWE2nNXd15R9CMEkZqzq3+lEKZpUmsmXOVhHwQls0PtsBb431", -433814862)
      );
      this.moving = this.bool(
         S.d("oXRDWZbHbyR0dUtGlWaSg6WjqmY=", -2130304715),
         S.d("S6qCSDmi6xhX/EbzOw7n/+mO5THHlOMt6VnKEzbQIR0pJw==", 855522801),
         false,
         S.d("toY3GnpwWiCrPHrxczJwwjYOhSpnejLIpIaZxbDuI6FF6TcPkCMNptarQ/1qLZofwpsCCQ==", -1220706167)
      );
      this.falling = this.bool(
         S.d("OkSuYsUkHZs7k6At71P5YcSOVJo=", -239966838),
         S.d("tLEsY73u0w9zQYObx9jO64zhjOu24oiz", 418011096),
         false,
         S.d("kQ00OoyZEIsBRa0fpOPfRDUCjolHCxs7FvG9EiNXDnnhy9XRs9k=", -1756664930)
      );
      this.damaged = this.bool(
         S.d("KXGNg0lrHllCmiLQdzjMC4bRoaw=", -1007568800),
         S.d("BiKg4095x2rdLpgBSppu40VVVpayAd0IHKuNCwIwTtM=", 1910341887),
         false,
         S.d("JbRxGnW1Bmf1EoIWK/2iJMQROIAyZVjnTYbHDw9EZYERicCyCGdDwLDt+C+qqhEH+Uw38DeG9vsQD2t4RSchgTyl9wM0iD07VCP82n2B1Qk=", -708408919)
      );
      this.balance = this.bool(
         S.d("1a2H7K2m3gIKlA==", 1456647496),
         S.d("dr+DwWxIUnaea4ZB+F8=", 759501280),
         false,
         S.d(
            "RAvDClQQA8t0UEsH7P9EZEie4iZhlB2sFua5O45ajvPC9au0asyfUM9oiWnRZTjkCgHABAe1zMpnB9nrHLeHZCsoGt2ADO2sRLUw4pany517Md6mq3GLTKIO6WKXzOZNHAjOFFQz",
            1484599157
         )
      );
      this.payBack = this.dec(
         S.d("23hMphuUbyFVnw==", -1978842212),
         S.d("2cD9HY/JERRRDkwyDQ4fjweIEnGewZTHBMaeQg==", 842233256),
         0.7,
         0.3,
         0.95,
         S.d("oo0=", 1995600126),
         S.d("EsP6qb+TvxFCG3plpfoZVJ9PI979BnV76nRJHwhxWDUdJJ31nnKOnLyw9MGDZYcpcuUD7+rNcRMpuPWd", 27406797)
      );
      this.resetOnInput = this.bool("Reset on Input", "reset_on_input", false, "Set Timer to 1x for one second after a new key press, mouse click, or hotbar switch.");
      this.shownWhen(this.payBack, this.whenOn(this.balance));
   }

   @Override
   public String suffix() {
      return String.format(Locale.ROOT, S.d("8S2Nk2novfMChA==", -343471532), this.speed.getDouble(1.0));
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
         ave var2 = ave.A();
         avl var3 = GameAccess.timer(var2);
         long var4 = System.nanoTime();
         double var6 = this.lastFrame == 0L ? 0.0 : Math.min(250.0, (var4 - this.lastFrame) / 1000000.0);
         this.lastFrame = var4;
         this.pollResetInput(var4, var2.h == null ? -1 : var2.h.bi.c);
         if (var3 != null) {
            if (var3.d < 1.0F && var4 - this.lastTick > 50000000L) {
               input(var2);
            }

            float var8 = this.rate(var2);
            if (this.balance.getBoolean()) {
               this.ahead = this.ahead + (var3.d - 1.0) * var6;
               this.ahead = Math.max(0.0, Math.min(this.ahead, 10000.0));
               if (var8 <= 1.0F && this.ahead > 0.0) {
                  var8 = (float)this.payBack.getDouble(0.7);
               }
            } else {
               this.ahead = 0.0;
            }

            if (this.resetOnInput.getBoolean() && var4 < this.resetUntil) var8 = 1.0F;
            var3.d = var8;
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

   private float rate(ave var1) {
      bew var2 = var1.h;
      if (var2 == null || var1.f == null) {
         return 1.0F;
      } else if (this.moving.getBoolean() && var2.b != null && var2.b.b == 0.0F && var2.b.a == 0.0F) {
         return 1.0F;
      } else if (!this.falling.getBoolean() || !var2.C && !(var2.w >= 0.0)) {
         return !this.damaged.getBoolean() || var2.au > 0 && !Knockback.hurtByEnvironment(var2) ? (float)this.speed.getDouble(1.0) : 1.0F;
      } else {
         return 1.0F;
      }
   }

   private static void input(ave var0) {
      if (var0.m != null) {
         try {
            var0.m.p();
         } catch (RuntimeException var3) {
         }
      } else if (var0.h != null) {
         while (var0.m == null && Mouse.next()) {
            int var1 = Mouse.getEventButton();
            if (var1 >= 0) {
               boolean var2 = Mouse.getEventButtonState();
               avb.a(var1 - 100, var2);
               if (var2) {
                  avb.a(var1 - 100);
                  if (!var0.w) {
                     var0.n();
                  }
               }
            }
         }

         while (var0.m == null && Keyboard.next()) {
            int var4 = Keyboard.getEventKey() == 0 ? Keyboard.getEventCharacter() + 256 : Keyboard.getEventKey();
            boolean var6 = Keyboard.getEventKeyState();
            avb.a(var4, var6);
            if (var6) {
               avb.a(var4);
               if (var4 == 1) {
                  var0.p();
               }
            }
         }

         if (var0.m == null) {
            avh var5 = var0.t;
            boolean var7 = var5.m != wn.b.c;
            if (var5.af.f()) {
               if (var0.c.j()) {
                  var0.h.u();
               } else {
                  var0.u().a(new ig(ig.a.c));
                  var0.a(new azc(var0.h));
               }
            } else if (var7 && var5.ak.f()) {
               var0.a(new awv());
            } else if (var7 && var5.am.f()) {
               var0.a(new awv(S.d("aww=", -1571735000)));
            }
         }
      }
   }

   @Override
   protected void onDisable() {
      avl var1 = GameAccess.timer(ave.A());
      if (var1 != null) {
         var1.d = 1.0F;
      }

      this.ahead = 0.0;
      this.lastFrame = 0L;
      this.resetUntil = 0L;
      this.resetRearmAt = 0L;
      this.inputReady = false;
      this.previousSlot = -1;
   }
}
