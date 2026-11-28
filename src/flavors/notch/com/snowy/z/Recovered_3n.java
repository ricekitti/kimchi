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
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public final class Recovered_3n extends Mod {
   public static final String VANILLA = S.d("YZ5wBPP1YWUxLBoyAAs=", -1545068465);
   public static final String PAUSE = S.d("8j+tJx2hjwd44A==", -1753897131);
   public static final String LEGIT = S.d("cn6epxl2xvvsWg==", 1403695860);
   private static Recovered_3n instance;
   private final Property mode;
   private final Property pauseTicks;
   private final Property jump;
   private final Property inClickGui;
   private final Property arrowLook;
   private boolean active;
   private ff<?> heldOpen;
   private final List<ff<?>> heldClicks = new ArrayList<>();
   private boolean stopped;
   private int pauseLeft;
   private long lastFrame;

   public Recovered_3n(Configuration var1) {
      super(
         var1,
         S.d("v3eTdUoZ0phCIyLVqUpg9w==", -263776524),
         S.d("o7mNR6Grn4z/ZF7p", -1735816469),
         S.d(
            "6ZrkiiDZSw8c4WIIFxnyqF9W60K3FRdruI5S9vr/1Rn+xWrCqylMshlESaWNRxEhVCiWcQW+Tzc7aZYh2eHqYp7xwiXk8Eeh//6FPwMWD+r7kOFYb1K5a6WIg1pvUbEILkOzTPTlDHuBtbEmhNE=",
            873957026
         )
      );
      instance = this;
      this.mode = this.mode(
         S.d("fz1831lpYJpXoRIBqZM=", 1846618528),
         S.d("dyNH/yUbyqA=", -1391743051),
         S.d("sS39GaRvAAOn+w==", 1993569439),
         new String[]{S.d("EkiYwTRF2SGVhQ==", 1223632115), S.d("NbqmCaQ5LzwAcw==", 98075917), S.d("gVElDHkOGcoXay8Pujc=", 2134409355)},
         S.d(
            "dwwXT2uUeSx5sbm2wFdfCzYOweyoIPb4kfKIC5N3gZ9+IiR/iMYcCRt3XYBY1iZ4cb6lYAQvPBsjhKMH5jURfiRlTM98oDDjRdsVHayuLyB384JPr9OXdQKwvEtpjlrAw4qresGd5SSIXJLopqmUVqQWf36qKw5Nz72RLtuVvVhNdgpbMEl3B3YQK8sDDiecIAhuO1oMxeQVkjhpuA2sfqlOFY4gliSNHF2WekbwiVWcdZtAVqEpUiLkQI0epnLgTb5LXO1PNT+rxFr1EKy1dHlHMMf9VQI8h3ikV4u1qxcH5E5fmhCSmxZpDuxGSZtm4icAeY4/Zqhf6g4xrozGXzcYqLhKcM8Q2I/7r2Vf5k/9OAEEcshxKsbjdvgqj4oQE/+vwoxVdVS9blQJiVw2hvOAMvLNVM5o",
            1391986433
         )
      );
      this.pauseTicks = this.num(
         S.d("GN67A2ShWtd7lwO53nU=", 1374557128),
         S.d("GQlK4RdOJzMtWw==", -430704786),
         4,
         1,
         10,
         S.d("+VJkDjonn6kjoZ1F", -367344969),
         S.d("EJQAJ7vhK6njhRjNDarULjFEQ+CZBbYr8B2ree2xlJTpItSDuidUXSAhO3m8/qTySfDSHDdz1GigmEWmcC20W0+BdH8TYA==", -1158190409)
      );
      this.shownWhen(this.pauseTicks, this.whenMode(this.mode, S.d("NTaIXag8Z6AJAQ==", 117230745)));
      this.jump = this.bool(
         S.d("wxR228YQt2Q8xxwwLnw=", 1089741109), S.d("Gvk5/64uuh0=", 1821795105), true, S.d("6JuJg4idChgkRtq9so/iwty9ZmMB58ajIV2TdDb9FvaLtCZ1", 1726830326)
      );
      this.inClickGui = this.bool(
         S.d("mdHU2c2ip6/gQvt/n2k=", -1806690874),
         S.d("inXtnaVxXZFVuqSnlrHSyYOT9mWI5g==", -2095006084),
         true,
         S.d("46RwOG0Vi1nvv2j34qvhGLFXFj2lnfbLph0Z2XxRZPc6b49WtAnCciabZAA9SwbtOrkHEHrg5gRe/SojrhXdWmiL/borpUXBIhjBNaNeAZU=", 1964247984)
      );
      this.arrowLook = this.bool(
         S.d("avaslOm5pTr0XFqnW1g=", 1664909896),
         S.d("uI+M4r4zTuo8uSf5LLuBBaeZYOsIdgt9DbNhH7ZC", -2098717168),
         false,
         S.d("P83d6DL1XQcBkpHpmaF1RMx8wBlkjkhrQIK55Ts0OpLZdrHBgqt1AFNc5dmFHi0s7M/ys3roQRILZdYYl0DkBA==", 1844547438)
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
      ave var2 = ave.A();
      if (var1.phase == TickEvent.Phase.START && this.on() && var2.h != null) {
         axu var3 = var2.m;
         if (!this.heldClicks.isEmpty()) {
            if (this.heldOpen != null) {
               Mods.sendDirect(this.heldOpen);
               this.heldOpen = null;
            }

            for (ff var5 : this.heldClicks) {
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

   private void press(ave var1, boolean var2) {
      avb[] var3 = new avb[]{var1.t.Y, var1.t.aa, var1.t.Z, var1.t.ab, var1.t.ac};

      for (avb var7 : var3) {
         boolean var8 = var2 && physicallyDown(var7.i());
         if (var7 == var1.t.ac && !this.jump.getBoolean() && var1.m != null) {
            var8 = false;
         }

         avb.a(var7.i(), var8);
      }

      int var9 = var1.t.ae.i();
      boolean var10 = Mods.on(k.class);
      avb.a(var9, var2 && (var10 || physicallyDown(var9)));
   }

   private boolean allowed(axu var1) {
      if (var1 instanceof awv || var1 instanceof aze || var1 instanceof aym || var1 instanceof ayo || var1 instanceof ayu) {
         return false;
      } else if (ClickGui.isClickGui(var1)) {
         return this.inClickGui.getBoolean() && !ClickGui.typing(var1);
      } else {
         return S.d("HVxZKIQJFy6nGQ==", -1875513892).equals(this.mode.getString()) ? var1 instanceof azc : var1 instanceof ayl || var1 instanceof axp;
      }
   }

   @Override
   protected boolean onSend(ff<?> var1) {
      ave var2 = ave.A();
      String var3 = this.mode.getString();
      if (var1 instanceof ig && ((ig)var1).a() == ig.a.c) {
         if (S.d("AbrL2N2Mmb1dDA==", 2046417807).equals(var3)) {
            this.heldOpen = var1;
            this.stopped = false;
            return true;
         } else {
            return false;
         }
      } else if (!(var1 instanceof ik)) {
         if (var1 instanceof il
            && S.d("Y9f/6l00F9SCmA==", -1511796919).equals(var3)
            && this.heldOpen != null
            && this.heldClicks.isEmpty()
            && var2.h != null
            && var2.h.bk == var2.h.bj) {
            this.heldOpen = null;
            return true;
         } else {
            return false;
         }
      } else {
         if (S.d("DI1Mcy3y5goOng==", -132031670).equals(var3) && this.active) {
            this.pauseLeft = this.pauseTicks.getInt(4);
            this.press(var2, false);
            this.active = false;
         } else {
            if (S.d("kgF7UzHe/ZN+JQ==", -1260199195).equals(var3) && this.heldOpen != null) {
               this.stopped = true;
               this.press(var2, false);
               this.active = false;
               this.heldClicks.add(var1);
               return true;
            }

            if (S.d("bO65+w0Vs8lWxg==", 930488960).equals(var3) && !this.heldClicks.isEmpty()) {
               this.heldClicks.add(var1);
               return true;
            }
         }

         return false;
      }
   }

   @SubscribeEvent
   public void onRenderTick(TickEvent.RenderTickEvent var1) {
      ave var2 = ave.A();
      long var3 = System.nanoTime();
      float var5 = this.lastFrame == 0L ? 0.0F : Math.min(0.1F, (float)(var3 - this.lastFrame) / 1.0E9F);
      this.lastFrame = var3;
      if (var1.phase == TickEvent.Phase.START && this.on() && this.arrowLook.getBoolean() && this.active && var2.h != null) {
         float var6 = 160.0F * var5;
         if (Keyboard.isKeyDown(203)) {
            var2.h.y -= var6;
         }

         if (Keyboard.isKeyDown(205)) {
            var2.h.y += var6;
         }

         if (Keyboard.isKeyDown(200)) {
            var2.h.z = ns.a(var2.h.z - var6, -90.0F, 90.0F);
         }

         if (Keyboard.isKeyDown(208)) {
            var2.h.z = ns.a(var2.h.z + var6, -90.0F, 90.0F);
         }
      }
   }

   @Override
   protected void onDisable() {
      ave var1 = ave.A();
      if (this.heldOpen != null && var1.u() != null) {
         Mods.sendDirect(this.heldOpen);
      }

      for (ff var3 : this.heldClicks) {
         Mods.sendDirect(var3);
      }

      this.heldOpen = null;
      this.heldClicks.clear();
      this.stopped = false;
      this.pauseLeft = 0;
      if (this.active && var1.h != null) {
         this.press(var1, var1.m == null);
      }

      this.active = false;
   }
}
