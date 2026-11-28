package com.snowy.util;

import com.snowy.z.Recovered_5;
import com.snowy.z.f;
import is.a;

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

   static void sent(ff<?> var0) {
      if (var0 instanceof is) {
         a var7 = ((is)var0).b();
         if (var7 == a.d || var7 == a.e) {
            spent = false;
         }
      } else if (var0 instanceof in && ((in)var0).a() == in.a.b) {
         ave var1 = ave.A();
         bew var2 = var1.h;
         if (var2 != null && var1.f != null) {
            pk var3 = ((in)var0).a(var1.f);
            if (var3 instanceof pr && !(var3 instanceof um)) {
               pr var4 = (pr)var3;
               double var5 = var2.t(var4) ? 36.0 : 9.0;
               if (!(var4.bn() <= 0.0F) && var4.ax <= 0 && !(var2.h(var4) >= var5) && (!(var4 instanceof wn) || !Teams.isTeammate(var1, (wn)var4))) {
                  if (lands(var2, var4) && !spent && GameAccess.serverSprinting(var2)) {
                     spent = true;
                  }
               }
            }
         }
      }
   }

   private static boolean lands(bew var0, pr var1) {
      int var2 = var0.W;
      boolean var3 = var0.O > 0.0F && !var0.C && !var0.k_() && !var0.V() && !var0.a(pe.q) && var0.m == null;
      if (var1.F() != landedOn || var2 - landedAt < 0 || var2 - landedAt >= 10) {
         landedOn = var1.F();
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

   private static int roundTripTicks(ave var0) {
      int var1 = f.roundTripTicks();
      if (var1 >= 0) {
         return var1;
      }

      bdc var2 = var0.u() == null ? null : var0.u().a(var0.h.aK());
      return var2 == null ? 0 : Math.max(0, Math.round(var2.c() / 50.0F)) + 1;
   }

   public static boolean sprinting(bew var0) {
      return var0 != null && GameAccess.serverSprinting(var0) && !spent;
   }

   public static boolean spent() {
      return spent;
   }

   public static boolean prepareStart(bew var0) {
      if (var0 != null && !var0.aw() && canStart(var0) && !Recovered_5.blocksSprint()) {
         startThisTick = true;
         return true;
      } else {
         return false;
      }
   }

   public static void requestStop() {
      stopThisTick = true;
   }

   public static boolean stoppedThisTick(bew var0) {
      return var0 != null && stoppedAt == var0.W;
   }

   public static void beforeMove(bew var0) {
      if (stopThisTick) {
         var0.d(false);
         stoppedAt = var0.W;
      } else if (startThisTick && !var0.aw() && canStart(var0) && var0.ba >= 0.8F && !Recovered_5.blocksSprint()) {
         var0.d(true);
      }

      stopThisTick = false;
      startThisTick = false;
   }

   public static boolean canStart(bew var0) {
      return (var0.cl().a() > 6 || var0.bA.c) && !var0.bS() && !var0.a(pe.q) && !var0.av() && !var0.D;
   }
}
