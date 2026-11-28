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
import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_07273679;
import net.minecraft.unmapped.C_23708450;
import net.minecraft.unmapped.C_43232316;
import net.minecraft.unmapped.C_44132200;
import net.minecraft.unmapped.C_45510667;
import net.minecraft.unmapped.C_55401126;
import net.minecraft.unmapped.C_63704535;
import net.minecraft.unmapped.C_70699216;
import net.minecraft.unmapped.C_72410450;
import net.minecraft.unmapped.C_85589673;
import net.minecraft.unmapped.C_85740840;
import net.minecraft.unmapped.C_87711245;
import net.minecraft.unmapped.C_88033048;
import net.minecraft.unmapped.C_88380901;
import net.minecraft.unmapped.C_43232316.C_83211847;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public final class Recovered_3o extends Mod {
   public static final String VANILLA = S.d("fnwjdy4LK3iQ6Ihtl9c=", -1774143358);
   public static final String PAUSE = S.d("JjhhGur/bBwL7Q==", -1951710782);
   public static final String LEGIT = S.d("WOQ4VCoi6e5ctg==", -592167962);
   private static Recovered_3o instance;
   private final Property mode;
   private final Property pauseTicks;
   private final Property jump;
   private final Property inClickGui;
   private final Property arrowLook;
   private boolean active;
   private C_03562565<?> heldOpen;
   private final List<C_03562565<?>> heldClicks = new ArrayList<>();
   private boolean stopped;
   private int pauseLeft;
   private long lastFrame;

   public Recovered_3o(Configuration var1) {
      super(
         var1,
         S.d("hJMlWvOBXh8gG6Zvp0ZhCQ==", -371149703),
         S.d("sVQnth0phQASjTi2", -1530347091),
         S.d(
            "n7Esd0pMARqNslsnYT1PR7HUZXofrukZ9Q5XUL2t6ETWbp5PpvMGuLDwPxCHjGwLXB9OcMKuSuj2xcs/LFMp8oRAoy6Dyixr6+py16rOb2cj8v3ca9fJBGle4WEWgW9hRve4lMHuInBfa7/Unlg=",
            1278812904
         )
      );
      instance = this;
      this.mode = this.mode(
         S.d("P57ipY1dcUHx7GVm/hE=", 1771014301),
         S.d("s/pP9X14lzc=", -1675746142),
         S.d("KbMF757HCuY9HQ==", -522062941),
         new String[]{S.d("GVofX5Nhk0f5hQ==", 1112805719), S.d("X3Ru8eLhBUtqMw==", 2017615290), S.d("TJAzsErVKhYTrMds+eQ=", 885042780)},
         S.d(
            "Q6WXXj6gtvSfbit4IGbRMSleR4bMT9HQzXU42Ee0UeRhRo8jg2+kNB5YQpV62YukrLRE0d4DAfEnlVgESIKch5fjibOwGQ9x6VUuNu2lmeHHLGF2wUzK/eILg3cpIURtqYzt/2isu8k0qIf6n0QQb4WGBQl5TDa7kjDQZyvOw8P0EQu6Q/jXB5p3ie7oA+gXPFiSdTfKgFl9YvdEW5G2+wAXsSMIJPFUJhQVMVGsvy0hUNxdWQ+OnFGzg786TjDRhYFSB6InPVsQlsDsQ/Ek8VQbkEgSogaBM59G4NTjJjXkqNzB/NMxYLYHrXNAeuV85Mis3LK3LH/y+dKiZ7rlryBlrYDhcnepnO2sGxXseSvIFRv1yK9fmWAPy3SSKtTO1hXbP5rFNb/vxjwN/ml3C+fQOvqd+D4P",
            -856941476
         )
      );
      this.pauseTicks = this.num(
         S.d("QjXPMIM+/RGuGvZLKdk=", 1300872061),
         S.d("onqUwRcIBGAcIQ==", 1957015757),
         4,
         1,
         10,
         S.d("oLPs+s6d8oOBr2p7", -1715946610),
         S.d("kgM/CePdGLLJx7Ke08Z6clxizLauwO609lu3Pny2m0/n7OoHM/AW7E1qB9vx1i+g6iN7B1P81SLMj4YOWezt1olvaXxFYw==", 1229980673)
      );
      this.shownWhen(this.pauseTicks, this.whenMode(this.mode, S.d("ogqnWaoF4HeYdg==", 557456504)));
      this.jump = this.bool(
         S.d("QlkN0yfrLiaHfszsPBg=", 1917373334), S.d("cCE0F4Kc38M=", 1165029013), true, S.d("tBHHpwQPlb2ohLJIm/eOcqB9XKkZ/j8pLj8IqD3wg5j5Wb1t", 1474555325)
      );
      this.inClickGui = this.bool(
         S.d("02SCb45S2W1iMWL/P94=", 95609235),
         S.d("v1+p/8kpD4cKFe9QG9jlbgPNx1QF9g==", 438854408),
         true,
         S.d("U0GzI5f6XXWW6NMPFLiR9WsyV+wUMYaSA5UE5WWOUwxPuU2nXZHK0A1t2PoBKglQCmGattvW8Z7v1ClPi9F5jcrqxZ6J4E6g/h9q+WYTxk4=", 1730137411)
      );
      this.arrowLook = this.bool(
         S.d("7H3uNNRG2DpBLRdRbCY=", 1577517167),
         S.d("71mUsMeZvfyAEIF9RYkNZzvStZdjhRRmxbxZl+18", 1004320492),
         false,
         S.d("Od0n5rBVe/OH0NxPKaGScQ3CBZhu/PKJ6rfdSlgTnryNO5PEQthpdH2r+6DP0bS3Cr1SbdreGUmIKlZzZnVuAQ==", -1383886568)
      );
   }

   public static boolean walking() {
      Recovered_3o var0 = instance;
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
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.phase == TickEvent.Phase.START && this.on() && var2.f_28396371 != null) {
         C_85740840 var3 = var2.f_70816363;
         if (!this.heldClicks.isEmpty()) {
            if (this.heldOpen != null) {
               Mods.sendDirect(this.heldOpen);
               this.heldOpen = null;
            }

            for (C_03562565 var5 : this.heldClicks) {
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
      C_23708450[] var3 = new C_23708450[]{
         var1.f_58088711.f_15607202, var1.f_58088711.f_46759128, var1.f_58088711.f_20678369, var1.f_58088711.f_25268871, var1.f_58088711.f_94470987
      };

      for (C_23708450 var7 : var3) {
         boolean var8 = var2 && physicallyDown(var7.m_31350030());
         if (var7 == var1.f_58088711.f_94470987 && !this.jump.getBoolean() && var1.f_70816363 != null) {
            var8 = false;
         }

         C_23708450.m_57566831(var7.m_31350030(), var8);
      }

      int var9 = var1.f_58088711.f_50204069.m_31350030();
      boolean var10 = Mods.on(k.class);
      C_23708450.m_57566831(var9, var2 && (var10 || physicallyDown(var9)));
   }

   private boolean allowed(C_85740840 var1) {
      if (var1 instanceof C_63704535 || var1 instanceof C_72410450 || var1 instanceof C_44132200 || var1 instanceof C_88380901 || var1 instanceof C_70699216) {
         return false;
      } else if (ClickGui.isClickGui(var1)) {
         return this.inClickGui.getBoolean() && !ClickGui.typing(var1);
      } else {
         return S.d("SkpWHkQrJI+Qyg==", -1755670487).equals(this.mode.getString())
            ? var1 instanceof C_85589673
            : var1 instanceof C_87711245 || var1 instanceof C_55401126;
      }
   }

   @Override
   protected boolean onSend(C_03562565<?> var1) {
      Minecraft var2 = Minecraft.m_20213497();
      String var3 = this.mode.getString();
      if (var1 instanceof C_43232316 && ((C_43232316)var1).m_16524218() == C_83211847.f_80764515) {
         if (S.d("dSnrJvtDsRWqqA==", 1597900443).equals(var3)) {
            this.heldOpen = var1;
            this.stopped = false;
            return true;
         } else {
            return false;
         }
      } else if (!(var1 instanceof C_88033048)) {
         if (var1 instanceof C_07273679
            && S.d("IDmOrQ+3CifByA==", 1992800672).equals(var3)
            && this.heldOpen != null
            && this.heldClicks.isEmpty()
            && var2.f_28396371 != null
            && var2.f_28396371.f_25936683 == var2.f_28396371.f_67740326) {
            this.heldOpen = null;
            return true;
         } else {
            return false;
         }
      } else {
         if (S.d("AphG4aLN27lLxg==", 1398684247).equals(var3) && this.active) {
            this.pauseLeft = this.pauseTicks.getInt(4);
            this.press(var2, false);
            this.active = false;
         } else {
            if (S.d("LVzeUiCr9VOrAQ==", -1155131433).equals(var3) && this.heldOpen != null) {
               this.stopped = true;
               this.press(var2, false);
               this.active = false;
               this.heldClicks.add(var1);
               return true;
            }

            if (S.d("f27GBxawrPWRkw==", -278408679).equals(var3) && !this.heldClicks.isEmpty()) {
               this.heldClicks.add(var1);
               return true;
            }
         }

         return false;
      }
   }

   @SubscribeEvent
   public void onRenderTick(TickEvent.RenderTickEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      long var3 = System.nanoTime();
      float var5 = this.lastFrame == 0L ? 0.0F : Math.min(0.1F, (float)(var3 - this.lastFrame) / 1.0E9F);
      this.lastFrame = var3;
      if (var1.phase == TickEvent.Phase.START && this.on() && this.arrowLook.getBoolean() && this.active && var2.f_28396371 != null) {
         float var6 = 160.0F * var5;
         if (Keyboard.isKeyDown(203)) {
            var2.f_28396371.f_80130373 -= var6;
         }

         if (Keyboard.isKeyDown(205)) {
            var2.f_28396371.f_80130373 += var6;
         }

         if (Keyboard.isKeyDown(200)) {
            var2.f_28396371.f_03549461 = C_45510667.m_08389758(var2.f_28396371.f_03549461 - var6, -90.0F, 90.0F);
         }

         if (Keyboard.isKeyDown(208)) {
            var2.f_28396371.f_03549461 = C_45510667.m_08389758(var2.f_28396371.f_03549461 + var6, -90.0F, 90.0F);
         }
      }
   }

   @Override
   protected void onDisable() {
      Minecraft var1 = Minecraft.m_20213497();
      if (this.heldOpen != null && var1.m_55181026() != null) {
         Mods.sendDirect(this.heldOpen);
      }

      for (C_03562565 var3 : this.heldClicks) {
         Mods.sendDirect(var3);
      }

      this.heldOpen = null;
      this.heldClicks.clear();
      this.stopped = false;
      this.pauseLeft = 0;
      if (this.active && var1.f_28396371 != null) {
         this.press(var1, var1.f_70816363 == null);
      }

      this.active = false;
   }
}
