package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.util.Bots;
import com.snowy.util.GameAccess;
import com.snowy.util.Teams;
import com.snowy.util.TickActions;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_24654288;
import net.minecraft.unmapped.C_27971442;
import net.minecraft.unmapped.C_40996800;
import net.minecraft.unmapped.C_42232651;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_74425583;
import net.minecraft.unmapped.C_94816707;
import net.minecraft.unmapped.C_94816707.C_11587539;

final class Recovered_2f {
   private final Property reduce;
   private int window;
   private boolean attacking;
   private static final int WINDOW_TICKS = 3;

   boolean isAttacking() {
      return this.attacking;
   }

   Recovered_2f(Configuration var1, String var2) {
      this.reduce = var1.get(
         var2,
         S.d("Xdn1g4t4DS6d44RB", 630741342),
         true,
         S.d(
            "Ilc3H9OPgzPcWFFNrRBsjgrCwKPV2XHfrPiL3dq8Cy2nInFB0s0VWO4msoY+30HIrK6NTFud0XmkSbjMPb4w7MQmR5Vid3d3kgJ9456vTE4k3lNAuZmqtwbkL4PSUXpISmP8/35BJ/SEwF12xBybyA4acCrNPEbnrAcTpKy1Vnh7M068F3iGTdD+MnsOpqsbM5MOomxJF9CdAQ==",
            2012775900
         )
      );

      for (String var6 : new String[]{
         S.d("KX/87udTi3MtET10RaR3Dai2oYJKLVQpgt8CG8Qpv/Bdxwzk/C8=", 331303088),
         S.d("7H5+/tXvvj2xwpT255nn9ltX1NRJ6IoXEPRmjn7B6pgrAdVOmQ16fm08Zdwyu18qEp5jrg==", 230167002),
         S.d("UNQ63qtLKmBH5WnlfUXZpihbNOWqK/Poaj57xzpKml2JrdC9i0PWPh5jXTxua0xmq8mYkXxlA1E=", 1760163338),
         S.d("8H6q8NfbNkA5D8V/LLhydV0Qp5mxcV1uWgsq8c/lAUMXmzZyoZ0=", -184042968),
         S.d("wQtGUDwNa0UgpxEmjdgVtsBGPyDbY3hvzvvyHA==", -1446151299),
         S.d("yp1jvyyLgDjYwNq294HOQu3NVtr+/zbjfA6mNwk6i89nGQ==", 2137361623),
         S.d("rzmwdiXBJdmDe7q8bZvPB8vw6cY=", -1833706564),
         S.d("4mL35ZHeqCh40TGgkzGyBeEvmBJK4NSsuYKwuQ==", 1345711245)
      }) {
         var1.getCategory(var2).remove(var6);
      }
   }

   Property reduceProp() {
      return this.reduce;
   }

   void reset() {
      this.window = 0;
   }

   void closeWindow() {
      this.window = 0;
   }

   void onVelocity(C_27971442 var1) {
      if (this.reduce.getBoolean()) {
         this.window = 3;
      }
   }

   void onPreUpdate() {
      Minecraft var1 = Minecraft.m_20213497();
      if (var1.f_28396371 == null || var1.f_26407825 == null || var1.f_28396371.f_42219270) {
         this.reset();
      } else if (this.window > 0 && var1.f_70816363 == null) {
         this.window--;
         if (!TickActions.busy()) {
            C_40996800 var2 = crosshairTarget(3.0);
            if (this.isValidReductionTarget(var2)) {
               this.attacking = true;

               try {
                  var1.f_28396371.m_68509015();
                  var1.f_17639899.m_41462154(var1.f_28396371, var2);
               } finally {
                  this.attacking = false;
               }
            }
         }
      }
   }

   private boolean isValidReductionTarget(C_74425583 var1) {
      Minecraft var2 = Minecraft.m_20213497();
      C_57778754 var3 = var2.f_28396371;
      if (var1 == null || var1 == var3 || var1.f_42219270 || var1.f_74213954 != 0) {
         return false;
      } else if (var3.m_14571956()) {
         return false;
      } else if (GameAccess.isInWeb(var3)) {
         return false;
      } else {
         return var3.f_21699669 == 0.0F && var3.f_33223369 == 0.0F ? false : var3.m_27780286();
      }
   }

   private static C_40996800 crosshairTarget(double var0) {
      Minecraft var2 = Minecraft.m_20213497();
      C_24654288 var3 = var2.f_81460813;
      C_42232651 var4 = var3 != null ? var3.f_38514196 : null;
      if (!(var4 instanceof C_40996800)) {
         return null;
      }

      C_40996800 var5 = (C_40996800)var4;
      return isValidTarget(var5) && withinRange(var5, var0) ? var5 : null;
   }

   private static boolean isValidTarget(C_40996800 var0) {
      Minecraft var1 = Minecraft.m_20213497();
      return var0 != null && var0 != var1.f_28396371 && !var0.f_42219270 && var0.f_74213954 == 0 && !Teams.isTeammate(var1, var0) && !Bots.isBot(var1, var0);
   }

   private static boolean withinRange(C_40996800 var0, double var1) {
      return Minecraft.m_20213497().f_28396371.m_10588239(var0) <= var1 * var1;
   }

   static boolean isAttack(C_03562565<?> var0) {
      return var0 instanceof C_94816707 && ((C_94816707)var0).m_62746061() == C_11587539.f_13181237;
   }
}
