package com.snowy.util;

import com.snowy.z.Recovered_6;
import com.snowy.z.e;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_26934808;
import net.minecraft.unmapped.C_32974152;
import net.minecraft.unmapped.C_39385348;
import net.minecraft.unmapped.C_40996800;
import net.minecraft.unmapped.C_42232651;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_74425583;
import net.minecraft.unmapped.C_94816707;
import net.minecraft.unmapped.C_97147141;
import net.minecraft.unmapped.C_39385348.C_47412649;
import net.minecraft.unmapped.C_94816707.C_11587539;

public final class ServerSprint {
   private static boolean spent;
   private static boolean stopThisTick;
   private static boolean startThisTick;
   private static int stoppedAt = Integer.MIN_VALUE;
   private static int landedOn = -1;
   private static int landedAt = Integer.MIN_VALUE;
   private static boolean landedCrit;

   private ServerSprint() {
   }

   static void sent(C_03562565<?> var0) {
      if (var0 instanceof C_39385348) {
         C_47412649 var7 = ((C_39385348)var0).m_16305494();
         if (var7 == C_47412649.f_67198469 || var7 == C_47412649.f_88255035) {
            spent = false;
         }
      } else if (var0 instanceof C_94816707 && ((C_94816707)var0).m_62746061() == C_11587539.f_13181237) {
         Minecraft var1 = Minecraft.m_20213497();
         C_57778754 var2 = var1.f_28396371;
         if (var2 != null && var1.f_26407825 != null) {
            C_42232651 var3 = ((C_94816707)var0).m_22189017(var1.f_26407825);
            if (var3 instanceof C_74425583 && !(var3 instanceof C_32974152)) {
               C_74425583 var4 = (C_74425583)var3;
               double var5 = var2.m_52308176(var4) ? 36.0 : 9.0;
               if (!(var4.m_09697920() <= 0.0F)
                  && var4.f_74213954 <= 0
                  && !(var2.m_10588239(var4) >= var5)
                  && (!(var4 instanceof C_40996800) || !Teams.isTeammate(var1, (C_40996800)var4))) {
                  if (lands(var2, var4) && !spent && GameAccess.serverSprinting(var2)) {
                     spent = true;
                  }
               }
            }
         }
      }
   }

   private static boolean lands(C_57778754 var0, C_74425583 var1) {
      int var2 = var0.f_41909716;
      boolean var3 = var0.f_80036488 > 0.0F
         && !var0.f_47825615
         && !var0.m_05676876()
         && !var0.m_26067036()
         && !var0.m_27258118(C_26934808.f_80991810)
         && var0.f_03824457 == null;
      if (var1.m_27036738() != landedOn || var2 - landedAt < 0 || var2 - landedAt >= 10) {
         landedOn = var1.m_27036738();
         landedAt = var2;
         landedCrit = var3;
         return true;
      } else if (var3 && !landedCrit) {
         landedCrit = true;
         return true;
      } else {
         return false;
      }
   }

   private static int roundTripTicks(Minecraft var0) {
      int var1 = e.roundTripTicks();
      if (var1 >= 0) {
         return var1;
      }

      C_97147141 var2 = var0.m_55181026() == null ? null : var0.m_55181026().m_00890679(var0.f_28396371.m_90846921());
      return var2 == null ? 0 : Math.max(0, Math.round(var2.m_77971615() / 50.0F)) + 1;
   }

   public static boolean sprinting(C_57778754 var0) {
      return var0 != null && GameAccess.serverSprinting(var0) && !spent;
   }

   public static boolean spent() {
      return spent;
   }

   public static boolean prepareStart(C_57778754 var0) {
      if (var0 != null && !var0.m_27780286() && canStart(var0) && !Recovered_6.blocksSprint()) {
         startThisTick = true;
         return true;
      } else {
         return false;
      }
   }

   public static void requestStop() {
      stopThisTick = true;
   }

   public static boolean stoppedThisTick(C_57778754 var0) {
      return var0 != null && stoppedAt == var0.f_41909716;
   }

   public static void beforeMove(C_57778754 var0) {
      if (stopThisTick) {
         var0.m_48388745(false);
         stoppedAt = var0.f_41909716;
      } else if (startThisTick && !var0.m_27780286() && canStart(var0) && var0.f_21699669 >= 0.8F && !Recovered_6.blocksSprint()) {
         var0.m_48388745(true);
      }

      stopThisTick = false;
      startThisTick = false;
   }

   public static boolean canStart(C_57778754 var0) {
      return (var0.m_78327552().m_29515665() > 6 || var0.f_77844715.f_77637162)
         && !var0.m_14571956()
         && !var0.m_27258118(C_26934808.f_80991810)
         && !var0.m_40164672()
         && !var0.f_76585361;
   }
}
