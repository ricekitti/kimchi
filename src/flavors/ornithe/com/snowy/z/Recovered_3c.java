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
import net.minecraft.unmapped.C_23708450;
import net.minecraft.unmapped.C_43232316;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_63704535;
import net.minecraft.unmapped.C_76792751;
import net.minecraft.unmapped.C_82837181;
import net.minecraft.unmapped.C_85589673;
import net.minecraft.unmapped.C_40996800.C_42934102;
import net.minecraft.unmapped.C_43232316.C_83211847;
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
         S.d("p9wuq2IOs3+Jjg==", -1562301885),
         S.d("ahNPGM0DKV36/skp", -621441360),
         S.d("6c9SC9yJAAQRKc593rQ5x4XvM3ntEgfHWqSAL+Wj0TEtlucvI8WKmBFFPxyGifmHSQR/Ew1+6HA8ZiR8pzcf2grvgsTqrcSbxxZIX0mJ", 1174144584)
      );
      this.speed = this.dec(
         S.d("xKyuhNI1zd+X0g==", 1726465536),
         S.d("L4a1Xqd/oYhlvQ==", -509575237),
         1.5,
         0.0,
         5.0,
         S.d("614=", -241680792),
         S.d("ZkrnU6OQIT+CXXjpF7l4b9daJMxstZhVAZ+JZhVX4P2hEBLGJLQCJBQr7RbyS+oh2TiAJu9p6lyOeAKjr/uFvLSN/r/2wvV7juDSPiM1qHZA1DKn", 1904364882)
      );
      this.moving = this.bool(
         S.d("MomqwrBTFNBflkGogq4TOZe7rrM=", -2074897500),
         S.d("wFBMBSyBB3i4Ywir9GTy16hCDVggDKxwhcrptoOt4uBxyQ==", 1766746668),
         false,
         S.d("BHGdKbxC7T7vPGRo6MVDYnsjgN6HMAOHY3mMdhdBOJkMhUftwLdiO+h6t3Y5zpJjUwmmMg==", -830981997)
      );
      this.falling = this.bool(
         S.d("He4PPEu1L5/bE0/G2S7ihVpBy5s=", -1273724301),
         S.d("hH/q8A/A00C2L7kYud2cPoJwTIkmgvXy", 1289265385),
         false,
         S.d("j72mVJiUSaeeI3+lZtI3jMORUap36NXV8gCL38ZolNukOug0mls=", -1927365358)
      );
      this.damaged = this.bool(
         S.d("I4ht7V12Qc65bMZX3xuox58/oj8=", -1379171186),
         S.d("xSYVXIzo8NWGfZqyYD2XNNvpmpT0cNTF+N6gvYRfrG0=", 1410379438),
         false,
         S.d("eTatHMdClJ3Q95BqNuux8pxhXAj+qyp2MBk2ZLOGlCqC6q/DunDfoPz7j7ryP+lsZLkXNh/pji18uBjvHNa+/NtQYgUomNuo8bsgz57RmkA=", -2021320278)
      );
      this.balance = this.bool(
         S.d("CAjtkNCtxPM0xw==", 1697825358),
         S.d("j3erDKW3EgXcGDhxsOE=", -857719397),
         false,
         S.d(
            "q4f/k0KPzBrTDk/04q4SMuZM8SasabWk2rLNn7fFKxlFBzS1Eyb+s6+fUaIpTCIutDhve4FKkQ9O/kUjoXhswkdsMRnuJEfHWDKoCapz0RXbUmAZ7VlUx+jjVSWtjykJdY+fApv7",
            1475509831
         )
      );
      this.payBack = this.dec(
         S.d("ZWvbe9aoqJt9Dg==", -1656343943),
         S.d("Sm0ogbdF6x+8KmRP6wTQXHL16WpTKhNoB5w38g==", -871608208),
         0.7,
         0.3,
         0.95,
         S.d("rWY=", 953034193),
         S.d("6NGB/UXfnPkxHODG0okylkQkyyeeHbOylGaGS9Ly2Fv9T5uEf2LtEQAQycEN11rOi7nTCxm61R4MCqEx", 585501353)
      );
      this.resetOnInput = this.bool("Reset on Input", "reset_on_input", false, "Set Timer to 1x for one second after a new key press, mouse click, or hotbar switch.");
      this.shownWhen(this.payBack, this.whenOn(this.balance));
   }

   @Override
   public String suffix() {
      return String.format(Locale.ROOT, S.d("+A7rUOg9pihQlA==", -84216142), this.speed.getDouble(1.0));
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
         Minecraft var2 = Minecraft.m_20213497();
         C_82837181 var3 = GameAccess.timer(var2);
         long var4 = System.nanoTime();
         double var6 = this.lastFrame == 0L ? 0.0 : Math.min(250.0, (var4 - this.lastFrame) / 1000000.0);
         this.lastFrame = var4;
         this.pollResetInput(var4, var2.f_28396371 == null ? -1 : var2.f_28396371.f_29439708.f_13682807);
         if (var3 != null) {
            if (var3.f_18308006 < 1.0F && var4 - this.lastTick > 50000000L) {
               input(var2);
            }

            float var8 = this.rate(var2);
            if (this.balance.getBoolean()) {
               this.ahead = this.ahead + (var3.f_18308006 - 1.0) * var6;
               this.ahead = Math.max(0.0, Math.min(this.ahead, 10000.0));
               if (var8 <= 1.0F && this.ahead > 0.0) {
                  var8 = (float)this.payBack.getDouble(0.7);
               }
            } else {
               this.ahead = 0.0;
            }

            if (this.resetOnInput.getBoolean() && var4 < this.resetUntil) var8 = 1.0F;
            var3.f_18308006 = var8;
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
      C_57778754 var2 = var1.f_28396371;
      if (var2 == null || var1.f_26407825 == null) {
         return 1.0F;
      } else if (this.moving.getBoolean() && var2.f_92990329 != null && var2.f_92990329.f_81168741 == 0.0F && var2.f_92990329.f_54482307 == 0.0F) {
         return 1.0F;
      } else if (!this.falling.getBoolean() || !var2.f_47825615 && !(var2.f_35148123 >= 0.0)) {
         return !this.damaged.getBoolean() || var2.f_51635995 > 0 && !Knockback.hurtByEnvironment(var2) ? (float)this.speed.getDouble(1.0) : 1.0F;
      } else {
         return 1.0F;
      }
   }

   private static void input(Minecraft var0) {
      if (var0.f_70816363 != null) {
         try {
            var0.f_70816363.m_28042391();
         } catch (RuntimeException var3) {
         }
      } else if (var0.f_28396371 != null) {
         while (var0.f_70816363 == null && Mouse.next()) {
            int var1 = Mouse.getEventButton();
            if (var1 >= 0) {
               boolean var2 = Mouse.getEventButtonState();
               C_23708450.m_57566831(var1 - 100, var2);
               if (var2) {
                  C_23708450.m_48437315(var1 - 100);
                  if (!var0.f_92501186) {
                     var0.m_57091929();
                  }
               }
            }
         }

         while (var0.f_70816363 == null && Keyboard.next()) {
            int var4 = Keyboard.getEventKey() == 0 ? Keyboard.getEventCharacter() + 256 : Keyboard.getEventKey();
            boolean var6 = Keyboard.getEventKeyState();
            C_23708450.m_57566831(var4, var6);
            if (var6) {
               C_23708450.m_48437315(var4);
               if (var4 == 1) {
                  var0.m_57085983();
               }
            }
         }

         if (var0.f_70816363 == null) {
            C_76792751 var5 = var0.f_58088711;
            boolean var7 = var5.f_29432737 != C_42934102.f_03841634;
            if (var5.f_09184409.m_37810647()) {
               if (var0.f_17639899.m_44004774()) {
                  var0.f_28396371.m_02937847();
               } else {
                  var0.m_55181026().m_43500316(new C_43232316(C_83211847.f_80764515));
                  var0.m_52715402(new C_85589673(var0.f_28396371));
               }
            } else if (var7 && var5.f_02302636.m_37810647()) {
               var0.m_52715402(new C_63704535());
            } else if (var7 && var5.f_38000340.m_37810647()) {
               var0.m_52715402(new C_63704535(S.d("1ag=", 1478852920)));
            }
         }
      }
   }

   @Override
   protected void onDisable() {
      C_82837181 var1 = GameAccess.timer(Minecraft.m_20213497());
      if (var1 != null) {
         var1.f_18308006 = 1.0F;
      }

      this.ahead = 0.0;
      this.lastFrame = 0L;
      this.resetUntil = 0L;
      this.resetRearmAt = 0L;
      this.inputReady = false;
      this.previousSlot = -1;
   }
}
