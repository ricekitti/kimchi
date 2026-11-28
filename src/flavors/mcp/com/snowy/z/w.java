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

public final class w extends Mod {
   public static final String VANILLA = S.d("H3qC7H3u5P/rYHd9tWo=", 1750423625);
   public static final String PAUSE = S.d("qNzbQIQ9IZctkw==", -2098909680);
   public static final String LEGIT = S.d("uY2Z/4/6ZCiYUw==", 152318198);
   private static w instance;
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

   public w(Configuration var1) {
      super(
         var1,
         S.d("yaLFcTZv8Kn+1nECklt5xw==", 1650102039),
         S.d("gtkchGYXmdwLqXmB", -1722400430),
         S.d(
            "J6DIHkvoakUbjlcTIfXgawPBqQDR6Piu6BbFhX/aqqTdk8KX4UmnTXfXznJgh9LHO1qD0mhpthvsp96onVJp/vSAw59BSeUZ8T+bkXeUbSr+XC7n01NsC76UPgMdAtCojfTxeFfbQ+V8bQX7+24=",
            -1198857971
         )
      );
      instance = this;
      this.mode = this.mode(
         S.d("we8yJx/Uvy+KbTXoQZc=", 1631855447),
         S.d("GRNxtkLl2T8=", 1731050007),
         S.d("SYBxFhKZWYMi0Q==", -1786728235),
         new String[]{S.d("K/l1SVizoCZ00Q==", 1312971291), S.d("gnqlGQz8uGMyFg==", 1251292305), S.d("5/s2a7mjMKyMZhO3DdA=", 1241111392)},
         S.d(
            "oftPuKMLrJ7trlbSYYBoW3pffZBOjWXmkU4MllTpAFAIFoh1XYFRCS1eahK50zSLADNaA5CyqKevA/TKWKWaD5b2za10cUrfbT1gnTD6kY3E7MnXc2uquov9zLS7zrBObzgVmEBi+8tjbnEe/dpxiRyCjz5Tpntcx7h3eZwD0K7Tids+dluFjNdOSCKRypj7dVuM0e/qJ3ySWznA5KYcuNnWxuwtgsO0wmyBK+H47mJXPmkA1fO7j0aTpqyn+5UY06b0/cle/IiHxR/Ow1vhOOTznGJyq9eoap5HVRaP/95tHytP5wPcSVEs+mg9Hm62wP++2dhaQomypgGSpSlkO1T5eorCLLvTTxKo7z8vAcBg0gOirUcAdedikzgFf5gNFtrD7/mZPPwN29vJaf2O72PuS/IPn7rr",
            365111255
         )
      );
      this.pauseTicks = this.num(
         S.d("8/y5p4gLomXOF3K2eL0=", 1128350655),
         S.d("dO75jxTAoqLOdA==", -1442053972),
         4,
         1,
         10,
         S.d("PD72De1wxw/xs6LP", -492152683),
         S.d("9VOZ6ArN+7hLlS1u1s0d1w5SA/9qV5zLy32EhvbT2aerWWspOkZJrDQZjpPtbD3We6WJVdps9BJTLCwG5leZxzCPfk/b1Q==", -1713470066)
      );
      this.shownWhen(this.pauseTicks, this.whenMode(this.mode, S.d("/RLfYaZ4w7g0dQ==", -282185423)));
      this.jump = this.bool(
         S.d("OTsglslaVSkX2Xx+lGk=", 1941945684), S.d("L8ZwPlKB050=", -1995485298), true, S.d("qNTvqUiGggeS2m2COGEO5tCDPlZw5IClnap3Kj7GeSHh67qf", -216004366)
      );
      this.inClickGui = this.bool(
         S.d("WEnCgSpI5urA0qEPpzA=", -565621351),
         S.d("FXpZdyzGkLa7UF66BD53qSFfjx/EWw==", -355443161),
         true,
         S.d("ik+musJTdpo7treNjT7Q4yLkWc33CiE5G9vjLobBwoh2UdHfUq88dYy0V3Lrs1XSne2QmlJIZrzcl3qOaM8Sao93PtKc5nLXKashy/crmoA=", -1505788582)
      );
      this.arrowLook = this.bool(
         S.d("WHalqO7wUM7lJAhYcOY=", -1873918613),
         S.d("Ipp5WF2j0bZutzbX5U/jGhXuHfJZfTDRSJIijBL8", -1223015247),
         false,
         S.d("j2aJlh/uzyFNv+g5dbdLBXx01WjNbb46jHuqfj39q/O+qLt0atwC291OteMLRt5PFLqib13fpMyom13vLuxv8w==", 1520827016)
      );
   }

   public static boolean walking() {
      w var0 = instance;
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
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.phase == TickEvent.Phase.START && this.on() && var2.thePlayer != null) {
         GuiScreen var3 = var2.currentScreen;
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
         var1.gameSettings.keyBindForward,
         var1.gameSettings.keyBindBack,
         var1.gameSettings.keyBindLeft,
         var1.gameSettings.keyBindRight,
         var1.gameSettings.keyBindJump
      };

      for (KeyBinding var7 : var3) {
         boolean var8 = var2 && physicallyDown(var7.getKeyCode());
         if (var7 == var1.gameSettings.keyBindJump && !this.jump.getBoolean() && var1.currentScreen != null) {
            var8 = false;
         }

         KeyBinding.setKeyBindState(var7.getKeyCode(), var8);
      }

      int var9 = var1.gameSettings.keyBindSprint.getKeyCode();
      boolean var10 = Mods.on(y.class);
      KeyBinding.setKeyBindState(var9, var2 && (var10 || physicallyDown(var9)));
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
         return S.d("SxWisam9s3SPYw==", 1099108743).equals(this.mode.getString())
            ? var1 instanceof GuiInventory
            : var1 instanceof GuiContainer || var1 instanceof GuiIngameMenu;
      }
   }

   @Override
   protected boolean onSend(Packet<?> var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      String var3 = this.mode.getString();
      if (var1 instanceof C16PacketClientStatus && ((C16PacketClientStatus)var1).getStatus() == EnumState.OPEN_INVENTORY_ACHIEVEMENT) {
         if (S.d("uFD8wXcv0YM5/A==", 841232075).equals(var3)) {
            this.heldOpen = var1;
            this.stopped = false;
            return true;
         } else {
            return false;
         }
      } else if (!(var1 instanceof C0EPacketClickWindow)) {
         if (var1 instanceof C0DPacketCloseWindow
            && S.d("e2n0Yo0ZoMFZbQ==", 182218877).equals(var3)
            && this.heldOpen != null
            && this.heldClicks.isEmpty()
            && var2.thePlayer != null
            && var2.thePlayer.openContainer == var2.thePlayer.inventoryContainer) {
            this.heldOpen = null;
            return true;
         } else {
            return false;
         }
      } else {
         if (S.d("O5aLxQCHaHwzlA==", 1015124392).equals(var3) && this.active) {
            this.pauseLeft = this.pauseTicks.getInt(4);
            this.press(var2, false);
            this.active = false;
         } else {
            if (S.d("DTzE1vH66JRQRA==", -144687950).equals(var3) && this.heldOpen != null) {
               this.stopped = true;
               this.press(var2, false);
               this.active = false;
               this.heldClicks.add(var1);
               return true;
            }

            if (S.d("vaQ3u/GTig206g==", 1812066720).equals(var3) && !this.heldClicks.isEmpty()) {
               this.heldClicks.add(var1);
               return true;
            }
         }

         return false;
      }
   }

   @SubscribeEvent
   public void onRenderTick(TickEvent.RenderTickEvent var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      long var3 = System.nanoTime();
      float var5 = this.lastFrame == 0L ? 0.0F : Math.min(0.1F, (float)(var3 - this.lastFrame) / 1.0E9F);
      this.lastFrame = var3;
      if (var1.phase == TickEvent.Phase.START && this.on() && this.arrowLook.getBoolean() && this.active && var2.thePlayer != null) {
         float var6 = 160.0F * var5;
         if (Keyboard.isKeyDown(203)) {
            var2.thePlayer.rotationYaw -= var6;
         }

         if (Keyboard.isKeyDown(205)) {
            var2.thePlayer.rotationYaw += var6;
         }

         if (Keyboard.isKeyDown(200)) {
            var2.thePlayer.rotationPitch = MathHelper.clamp_float(var2.thePlayer.rotationPitch - var6, -90.0F, 90.0F);
         }

         if (Keyboard.isKeyDown(208)) {
            var2.thePlayer.rotationPitch = MathHelper.clamp_float(var2.thePlayer.rotationPitch + var6, -90.0F, 90.0F);
         }
      }
   }

   @Override
   protected void onDisable() {
      Minecraft var1 = Minecraft.getMinecraft();
      if (this.heldOpen != null && var1.getNetHandler() != null) {
         Mods.sendDirect(this.heldOpen);
      }

      for (Packet var3 : this.heldClicks) {
         Mods.sendDirect(var3);
      }

      this.heldOpen = null;
      this.heldClicks.clear();
      this.stopped = false;
      this.pauseLeft = 0;
      if (this.active && var1.thePlayer != null) {
         this.press(var1, var1.currentScreen == null);
      }

      this.active = false;
   }
}
