package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.gui.ClickGui;
import com.snowy.module.Mod;
import com.snowy.module.Mods;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.GuiIngameMenu;
import net.minecraft.client.gui.GuiRepair;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiScreenBook;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.gui.inventory.GuiContainerCreative;
import net.minecraft.client.gui.inventory.GuiEditSign;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C0DPacketCloseWindow;
import net.minecraft.network.play.client.C0EPacketClickWindow;
import net.minecraft.network.play.client.C16PacketClientStatus;
import net.minecraft.network.play.client.C16PacketClientStatus.EnumState;
import net.minecraft.util.MathHelper;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public final class Recovered_3n extends Mod {
   public static final String VANILLA = S.d("7+J9xQsljpG2Pw/FE7U=", -861965514);
   public static final String PAUSE = S.d("Qumwm8AWYtX9Qw==", -1898483939);
   public static final String LEGIT = S.d("xfPpJiAzYgeLew==", -953684839);
   private static Recovered_3n instance;
   private final Property mode;
   private final Property pauseTicks;
   private final Property jump;
   private final Property inClickGui;
   private final Property arrowLook;
   private boolean active;
   private Packet<?> heldOpen;
   private final List<Packet<?>> heldClicks = new ArrayList<>();
   private boolean stopped;
   private int pauseLeft;
   private long lastFrame;

   public Recovered_3n(Configuration var1) {
      super(
         var1,
         S.d("cMCN30uLSveIyWI1U1a1hw==", 379031972),
         S.d("rd5lzzOfZFzJXcRJ", -1027601347),
         S.d(
            "DybBoUekdmRzPr6DbUtka4R8r3iMLIjahfMC/vaBYh4E2kc3wg7rmWGvXEvbzItH5GDb/VFU7pn8GrEc0gT2+FTqX30nxsXw/vHAqC2gUrr6vp4pzaeiQa0+bj7WZrG2SkrwI3E/stRqHP7NXVA=",
            -1347478625
         )
      );
      instance = this;
      this.mode = this.mode(
         S.d("WyMIfb0+M6wAKPfRzIM=", -550217289),
         S.d("mwOU7iCpGXs=", 1743493815),
         S.d("qnXZgeE7MAxtiw==", -1419794153),
         new String[]{S.d("1qPL8MFGj3nUVw==", 1320032090), S.d("XApRAWQi0J7WQA==", -719826369), S.d("Viau8RgeqHnpgOR5/y4=", -425311219)},
         S.d(
            "8VzOd74SSawhh3Rnrzt3GurW4RK5mYDOCIeZssS4PNGs0QtwE2pH3H95lUbfZW4WACiCBLx+jpL7Fs3sR4jHSGcBBFnW/QLOn7/KqtA1o3r+SynaTFfETGRY5X6C9M4dG3/khQumKIQMr3Xp8iyHR7o4AEulkTyNOuCNSVMiGMJQrprzte2bWTi5RqxEcTA0zv7EKj9ZGEcSJ+ih24xyDMjEWhEjZ+FmpWXrJw8mu/wlNJknuKfDFSaJD/53qCC6E6BhMr+YYOTsv3uCnZAsDT3COTCl29IVbNqte1hNwvwFnVUsw/TvCRl6olCjy6/7210fA4en+fToQtcjoxF4fTcLQU/sYfyLZ0aOjgTskEXt2XCrO8OKnqNLkaVkU5ss7R3NxRtTM0OwWsm3mgOF6XkNR9auHM4Q",
            -1506576775
         )
      );
      this.pauseTicks = this.num(
         S.d("x/I3Z4Kn9NrIAYBbaG8=", -2015494930),
         S.d("rJnNS6VLjyg4JA==", 741884002),
         4,
         1,
         10,
         S.d("41uh29/JKw/dxFWK", -24665059),
         S.d("0TRw01fE7PvlwLuZlAZvtjCoNHp0BRqiLsS5blIWgA/R1XHrwxza9BeLJ4ZN15jVIQJIfJ3WZdUnU9jt+ErJ7D3vW4/ZxQ==", 105941269)
      );
      this.shownWhen(this.pauseTicks, this.whenMode(this.mode, S.d("1v0V3UFeFB72Tw==", 1572484027)));
      this.jump = this.bool(
         S.d("7p5eL+cUkcA0jOoIajA=", 3936779), S.d("fFf0+KNwXg0=", 1914991195), true, S.d("+syA2WJTusLyJ2AUCe2kZQK26KaPisqTROv0HDVl9tPtzXRV", -2013126011)
      );
      this.inClickGui = this.bool(
         S.d("z3QdUSSMPPEptCklS3U=", 2044069146),
         S.d("fcwp2tGzWvAqnhoMF/DkOKPD0Lm//Q==", 561850495),
         true,
         S.d("xb2wvcFhX2zi8gzwJnUjvCrxkEeOqb2QePF+MQjBYpFLyLPOwQFDFNKFaqo8sP+oKaNdHNpvNiSmMSZMJrchtEdJY01w8mKQJh3TzmUyKn4=", 1560851133)
      );
      this.arrowLook = this.bool(
         S.d("3jQen2XfA6E/dBZiyAo=", -178958212),
         S.d("35uezi0uJNojdwHWrdm5RFiZY9GYjm/EZT66rrVv", -1991762562),
         false,
         S.d("cE8lCh/mroTsOv7ktex9/J/FZlKvhnLEVUgpyuW4ydMfFamzK3NxZ/0eyZR0eruahAxcDx9jpt42CASP2z0agg==", 1241689261)
      );
   }

   public static boolean walking() {
      Recovered_3n var0 = instance;
      return var0 != null && var0.on() && var0.active;
   }

   public static boolean physicallyDown(int var0) {
      if (var0 < 0) {
         int var1 = var0 + 100;
         return var1 >= 0 && var1 < Mouse.getButtonCount() && Mouse.isButtonDown(var1);
      } else {
         return var0 > 0 && var0 < 256 && Keyboard.isKeyDown(var0);
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.phase == TickEvent.Phase.START && this.on() && var2.field_71439_g != null) {
         GuiScreen var3 = var2.field_71462_r;
         if (!this.heldClicks.isEmpty()) {
            if (this.heldOpen != null) {
               Mods.sendDirect(this.heldOpen);
               this.heldOpen = null;
            }

            for (Packet var5 : this.heldClicks) {
               Mods.sendDirect(var5);
            }

            this.heldClicks.clear();
         }

         if (var3 == null) {
            this.heldOpen = null;
            this.stopped = false;
            this.pauseLeft = 0;
         }

         if (this.pauseLeft > 0) {
            this.pauseLeft--;
         }

         boolean var6 = var3 != null && this.allowed(var3) && !this.stopped && this.pauseLeft <= 0;
         if (var6) {
            this.press(var2, true);
            this.active = true;
         } else if (this.active) {
            this.press(var2, var3 == null);
            this.active = false;
         }
      }
   }

   private void press(Minecraft var1, boolean var2) {
      KeyBinding[] var3 = new KeyBinding[]{
         var1.field_71474_y.field_74351_w,
         var1.field_71474_y.field_74368_y,
         var1.field_71474_y.field_74370_x,
         var1.field_71474_y.field_74366_z,
         var1.field_71474_y.field_74314_A
      };

      for (KeyBinding var7 : var3) {
         boolean var8 = var2 && physicallyDown(var7.func_151463_i());
         if (var7 == var1.field_71474_y.field_74314_A && !this.jump.getBoolean() && var1.field_71462_r != null) {
            var8 = false;
         }

         KeyBinding.func_74510_a(var7.func_151463_i(), var8);
      }

      int var9 = var1.field_71474_y.field_151444_V.func_151463_i();
      boolean var10 = Mods.on(m.class);
      KeyBinding.func_74510_a(var9, var2 && (var10 || physicallyDown(var9)));
   }

   private boolean allowed(GuiScreen var1) {
      if (var1 instanceof GuiChat
         || var1 instanceof GuiEditSign
         || var1 instanceof GuiRepair
         || var1 instanceof GuiScreenBook
         || var1 instanceof GuiContainerCreative) {
         return false;
      } else if (ClickGui.isClickGui(var1)) {
         return this.inClickGui.getBoolean() && !ClickGui.typing(var1);
      } else {
         return S.d("W7WAIzdk3gsE2Q==", 207295866).equals(this.mode.getString())
            ? var1 instanceof GuiInventory
            : var1 instanceof GuiContainer || var1 instanceof GuiIngameMenu;
      }
   }

   @Override
   protected boolean onSend(Packet<?> var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      String var3 = this.mode.getString();
      if (var1 instanceof C16PacketClientStatus && ((C16PacketClientStatus)var1).func_149435_c() == EnumState.OPEN_INVENTORY_ACHIEVEMENT) {
         if (S.d("WsEXHqCJwTIDrw==", 1818413886).equals(var3)) {
            this.heldOpen = var1;
            this.stopped = false;
            return true;
         } else {
            return false;
         }
      } else if (!(var1 instanceof C0EPacketClickWindow)) {
         if (var1 instanceof C0DPacketCloseWindow
            && S.d("J8WF6O9OSeiLpw==", -1682716847).equals(var3)
            && this.heldOpen != null
            && this.heldClicks.isEmpty()
            && var2.field_71439_g != null
            && var2.field_71439_g.field_71070_bA == var2.field_71439_g.field_71069_bz) {
            this.heldOpen = null;
            return true;
         } else {
            return false;
         }
      } else {
         if (S.d("SeO/VD0t0Wd+/A==", 854227926).equals(var3) && this.active) {
            this.pauseLeft = this.pauseTicks.getInt(4);
            this.press(var2, false);
            this.active = false;
         } else {
            if (S.d("/FO3VpeT3eYiNg==", -805415734).equals(var3) && this.heldOpen != null) {
               this.stopped = true;
               this.press(var2, false);
               this.active = false;
               this.heldClicks.add(var1);
               return true;
            }

            if (S.d("t7QqHiB+Ll6WfQ==", -1812984044).equals(var3) && !this.heldClicks.isEmpty()) {
               this.heldClicks.add(var1);
               return true;
            }
         }

         return false;
      }
   }

   @SubscribeEvent
   public void onRenderTick(TickEvent.RenderTickEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      long var3 = System.nanoTime();
      float var5 = this.lastFrame == 0L ? 0.0F : Math.min(0.1F, (float)(var3 - this.lastFrame) / 1.0E9F);
      this.lastFrame = var3;
      if (var1.phase == TickEvent.Phase.START && this.on() && this.arrowLook.getBoolean() && this.active && var2.field_71439_g != null) {
         float var6 = 160.0F * var5;
         if (Keyboard.isKeyDown(203)) {
            var2.field_71439_g.field_70177_z -= var6;
         }

         if (Keyboard.isKeyDown(205)) {
            var2.field_71439_g.field_70177_z += var6;
         }

         if (Keyboard.isKeyDown(200)) {
            var2.field_71439_g.field_70125_A = MathHelper.func_76131_a(var2.field_71439_g.field_70125_A - var6, -90.0F, 90.0F);
         }

         if (Keyboard.isKeyDown(208)) {
            var2.field_71439_g.field_70125_A = MathHelper.func_76131_a(var2.field_71439_g.field_70125_A + var6, -90.0F, 90.0F);
         }
      }
   }

   @Override
   protected void onDisable() {
      Minecraft var1 = Minecraft.func_71410_x();
      if (this.heldOpen != null && var1.func_147114_u() != null) {
         Mods.sendDirect(this.heldOpen);
      }

      for (Packet var3 : this.heldClicks) {
         Mods.sendDirect(var3);
      }

      this.heldOpen = null;
      this.heldClicks.clear();
      this.stopped = false;
      this.pauseLeft = 0;
      if (this.active && var1.field_71439_g != null) {
         this.press(var1, var1.field_71462_r == null);
      }

      this.active = false;
   }
}
