package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderWorldLastEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.util.Bots;
import java.util.HashSet;
import java.util.Set;

public final class Recovered_27 {
   public static final String CAT = S.d("8sfSeOBFOWzVvzuAO3DPzZ2U", -447532016);
   private static Recovered_27 instance;
   private final Property enabled;
   private final Set<pk> revealed = new HashSet<>();

   public Recovered_27(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("3G7l5ncVaWmIBIYg8NfGV/Z+", 1890969788),
         S.d("uhruSGpAJKdk78Y20M0=", -1385846136),
         false,
         S.d("CwnHvjWurNsIQSaY8hBB4NA41aZySVmVpcsPd/q2QFdOe0YTI8VvUj5/H0N43L2L", -1670375663)
      );
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public static void beforeRender(pk var0) {
      Recovered_27 var1 = instance;
      ave var2 = ave.A();
      if (var1 != null && var1.enabled.getBoolean() && var0 instanceof wn && var0 != var2.h && var0.ax()) {
         var0.e(false);
         var1.revealed.add(var0);
      }
   }

   public static void afterRender(pk var0) {
      Recovered_27 var1 = instance;
      if (!Recovered_2b.ghostPass()) {
         if (var1 != null && var1.revealed.remove(var0)) {
            var0.e(true);
         }
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.START && !this.revealed.isEmpty()) {
         for (pk var3 : this.revealed) {
            var3.e(true);
         }

         this.revealed.clear();
      }
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      ave var2 = ave.A();
      if (this.enabled.getBoolean() && var2.f != null && var2.h != null) {
         biu var3 = var2.af();
         bic var4 = null;
         float var5 = var1.partialTicks;

         for (wn var7 : var2.f.j) {
            if (var7 != var2.h && var7.ax() && !var7.I && var7.ax <= 0 && !Bots.isBot(var2, var7)) {
               if (var4 == null) {
                  var4 = new bic();
                  var4.a(var3.h, var3.i, var3.j);
               }

               if (var4.a(var7.aR().b(0.5, 1.5, 0.5))) {
                  double var8 = var7.P + (var7.s - var7.P) * var5 - var3.h;
                  double var10 = var7.Q + (var7.t - var7.Q) * var5 - var3.i;
                  double var12 = var7.R + (var7.u - var7.R) * var5 - var3.j;
                  float var14 = var7.K + (var7.av() ? 0.85F : 1.05F);
                  bfl.E();

                  try {
                     bfl.b((float)var8, (float)var10 + var14, (float)var12);
                     bfl.b(-var3.e, 0.0F, 1.0F, 0.0F);
                     bfl.b(var3.f, 1.0F, 0.0F, 0.0F);
                     bfl.a(-0.025F, -0.025F, 0.025F);
                     bfl.f();
                     bfl.i();
                     bfl.a(false);
                     bfl.w();
                     bfl.l();
                     bfl.a(770, 771, 1, 0);
                     bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
                     String var15 = S.d("lZy2Kv0Ct7Q1JtMEqJQFLYxl", 881751579);
                     int var16 = var2.k.a(var15) / 2;
                     avp.a(-var16 - 4, -6, var16 + 4, 6, -1877999592);
                     avp.a(-var16 - 4, 5, var16 + 4, 6, -4883457);
                     bfl.l();
                     bfl.w();
                     var2.k.a(var15, -var16, -4, -3100417);
                  } finally {
                     bfl.j();
                     bfl.a(true);
                     bfl.k();
                     bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
                     bfl.F();
                  }
               }
            }
         }
      }
   }
}
