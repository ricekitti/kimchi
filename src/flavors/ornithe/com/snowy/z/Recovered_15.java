package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.util.Conditions;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_97448347;
import net.minecraft.unmapped.C_98888256;

public final class Recovered_15 {
   public static final String CAT = S.d("JEjMvzwhv71z9vlL1MzQiDENle5mUCs5vjw=", -1249530912);
   private static final int MODE_THROW = 4;
   private static final int BUTTON_WHOLE_STACK = 1;
   private static final C_98888256[] RESOURCES = new C_98888256[]{C_97448347.f_80605201, C_97448347.f_38743102, C_97448347.f_74174800, C_97448347.f_23360342};
   private static volatile boolean blockingMovement;
   private Recovered_15.Phase phase = Recovered_15.Phase.IDLE;
   private int ticks;
   private final Property enabled;
   private final Property bedAlive;
   private final Property aboveVoid;

   public Recovered_15(Configuration var1) {
      this.enabled = var1.get(
         S.d("xeATGofAAM/adCevMTO1Xf7wto2ywHIXAm0=", -951325830),
         S.d("PoA61DD4HXRGZZ1S6ew=", -1575825847),
         true,
         S.d("guw1efkYR/WGQUit+ZwWAS9o+vEIQJkvL19LQ2i1dTQQ7ElWazKdLeGmW2hfnUDJQY1t7qQd1/SA+XxvJK9dFbUkU1cqHCCo0xi1zsx1pRbfah6e", 939470845)
      );
      this.bedAlive = var1.get(
         S.d("8TR2V3J5rtRYg0o+oXEVqbde557V0Cays9M=", -1769719596),
         S.d("A66WCUWC66Bik8elvnmzUKen", 1269424687),
         true,
         S.d("BoTdZoLdoyebOv6B8CJFt8r5i7ajHeQS7oACAYiZq/5aOABFw+tWeLMD3otEU6ir8Wf9cUPwcfWzvg==", -1063231066)
      );
      this.aboveVoid = var1.get(
         S.d("NlutFrzxDfnzU65h4HFi7qCoWpaGuJR8G60=", 36045275),
         S.d("8T9U/oTJOYPv2XtGJN1kDdVpvgw=", 1112752032),
         true,
         S.d("IVRxA0WKyAbkPHvYKH9+WkuH7Ik2S0xtzLpJh1ZXLhMeKuwvx3ZMpuuViOi/Sfu1Sn6heA==", -86748464)
      );
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property bedAliveProp() {
      return this.bedAlive;
   }

   public Property aboveVoidProp() {
      return this.aboveVoid;
   }

   public static boolean isBlockingMovement() {
      return blockingMovement;
   }

   public void trigger() {
      Minecraft var1 = Minecraft.m_20213497();
      C_57778754 var2 = var1.f_28396371;
      if (this.enabled.getBoolean() && var2 != null && var1.f_17639899 != null && this.phase == Recovered_15.Phase.IDLE) {
         if (Conditions.check(S.d("p+dQ/+DowCS68kPDy3Hod+8tpvz0rY3+XgTusw==", 1890057763), this.bedAlive.getBoolean(), this.aboveVoid.getBoolean())) {
            blockingMovement = true;
            this.phase = Recovered_15.Phase.SETTLING;
            this.ticks = 0;
         }
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END && this.phase != Recovered_15.Phase.IDLE) {
         Minecraft var2 = Minecraft.m_20213497();
         if (var2.f_28396371 != null && var2.f_17639899 != null) {
            this.ticks++;
            if (this.phase == Recovered_15.Phase.SETTLING) {
               if (this.ticks >= 2) {
                  throwResources(var2, var2.f_28396371);
                  this.phase = Recovered_15.Phase.RELEASING;
                  this.ticks = 0;
               }
            } else if (this.ticks >= 1) {
               this.finish();
            }
         } else {
            this.finish();
         }
      }
   }

   private void finish() {
      blockingMovement = false;
      this.phase = Recovered_15.Phase.IDLE;
   }

   private static void throwResources(Minecraft var0, C_57778754 var1) {
      int var2 = var1.f_67740326.f_66294390;

      for (int var3 = 0; var3 < var1.f_29439708.f_35249023.length; var3++) {
         C_88708284 var4 = var1.f_29439708.f_35249023[var3];
         if (var4 != null && isResource(var4.m_23235460())) {
            int var5 = var3 < 9 ? var3 + 36 : var3;
            var0.f_17639899.m_01117962(var2, var5, 1, 4, var1);
         }
      }
   }

   private static boolean isResource(C_98888256 var0) {
      for (C_98888256 var4 : RESOURCES) {
         if (var0 == var4) {
            return true;
         }
      }

      return false;
   }

   private enum Phase {
      IDLE,
      SETTLING,
      RELEASING;
   }
}
