package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.util.Conditions;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_34399650;
import net.minecraft.unmapped.C_57778754;

public final class Recovered_9 {
   public static final String CAT = S.d("d+JapSXg9x5P8uGl", -1163657857);
   private static final long INTERVAL_MS = 500L;
   private static final long LEAVE_TIMEOUT_MS = 10000L;
   private static final long REJOIN_TIMEOUT_MS = 30000L;
   private final Property enabled;
   private final Property bedAlive;
   private final Property aboveVoid;
   private Recovered_9.Phase phase = Recovered_9.Phase.IDLE;
   private C_34399650 world;
   private long phaseStartedAt;
   private long startedAt;
   private long nextAt;

   public Recovered_9(Configuration var1) {
      this.enabled = var1.get(
         S.d("2wEqCFuP9/wnJcoG", -795705643),
         S.d("OX1ZA70pq9yWLVxT35k=", -472013429),
         true,
         S.d("5h+fVvcOMawOXBlnW/CFyrfbEPbw/xqXOiTiGMbPNFDj82gG8xmxjenBrK0popHBgEZB45GqBpE5x/rtoQr3cYjwAlpCYlg7KmrTm2Kh5HTXsg==", 235721398)
      );
      this.bedAlive = var1.get(
         S.d("O/4z95zFMT4NSKaF", -341083748),
         S.d("RXmLuPZkNbLsZ58U9gamyNzu", 1589131686),
         true,
         S.d("ZD+C8Cu8XzFytwx2qc36riDfzvSxu838UcC0BA1JKt2pU4uoPv6JSKgR5fhMMyV537qkytZpqzLp7g==", -877456377)
      );
      this.aboveVoid = var1.get(
         S.d("pGJhc2NdorxayKza", -634917209),
         S.d("w8sLopImivc+fWthM3FcfDrLwq4=", -193339307),
         true,
         S.d("iMKWCFp/UxvGny4x4gHLqdFh0sM2rZfMVjfVlUMYI7VkSkHq/ICF3eqwrG7zNShKY118vQ==", 2052716471)
      );
      var1.getCategory(S.d("jOlfCGbnAUCSwTKF", 2142455736)).remove(S.d("NKV5/T32ncP7HQs3fUfiEg2AINZTM5kmUbt4tJ02", 286188900));
      var1.getCategory(S.d("u1gMMdUarkCrwymm", 755619806)).remove(S.d("tRREJOH9sSvmZFSf2Bo2C2hCKkb/0sBmANkFIID5OD20v7bDnHixWA==", 1414475722));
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

   public void trigger() {
      Minecraft var1 = Minecraft.m_20213497();
      C_57778754 var2 = var1.f_28396371;
      if (this.enabled.getBoolean() && var2 != null && var1.f_26407825 != null && this.phase == Recovered_9.Phase.IDLE) {
         if (Conditions.check(S.d("EZl+5c28L9X9iZ3C", -549429464), this.bedAlive.getBoolean(), this.aboveVoid.getBoolean())) {
            var2.m_83442988(S.d("ixpGvQ==", -508795061));
            this.phase = Recovered_9.Phase.LEAVING;
            this.world = var1.f_26407825;
            this.phaseStartedAt = System.currentTimeMillis();
            this.startedAt = this.phaseStartedAt;
            this.nextAt = this.phaseStartedAt + 500L;
         }
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END && this.phase != Recovered_9.Phase.IDLE) {
         Minecraft var2 = Minecraft.m_20213497();
         long var3 = System.currentTimeMillis();
         if (var2.f_28396371 != null && var2.f_26407825 != null) {
            if (this.phase == Recovered_9.Phase.LEAVING) {
               if (var2.f_26407825 != this.world) {
                  this.phase = Recovered_9.Phase.REJOINING;
                  this.world = var2.f_26407825;
                  this.phaseStartedAt = var3;
               } else if (var3 - this.phaseStartedAt > 10000L) {
                  Conditions.message(
                     S.d("G3veRDUD+mIsoZAj", 140299003),
                     S.d("9GkvXdkRQ4x3LDy4Qj0W6s1X09HOJjN3RPzLwzk3snp1TeP48r3TDBIhhYBJ6j8UwC0bUmJ3oFF/QudHszqLBauuCrCjfE/g80n+taSSpsEVXKs13hb2AA==", 1924222082)
                  );
                  this.stop();
                  return;
               }
            }

            if (this.phase == Recovered_9.Phase.REJOINING && var2.f_26407825 != this.world) {
               this.stop();
            } else if (var3 - this.startedAt > 30000L) {
               Conditions.message(
                  S.d("rFE7DRXh2rS02J6c", 1019758847),
                  S.d("9W+IT3ipkGFyYbVy4SsPq9LuKzBJ5PdqQE6dvArPc1qQ+MDC/bTWSJ4bcG7x3pK28a5RCz8OSIX+/8J0WD94CKvIcNVVZTOtsw8hvdLLotSuIatt", -1384701379)
               );
               this.stop();
            } else {
               if (var3 >= this.nextAt) {
                  var2.f_28396371.m_83442988(S.d("W/OcZeVeJO2VckRhnx4=", -2029675897));
                  this.nextAt = var3 + 500L;
               }
            }
         } else {
            if (var3 - this.startedAt > 30000L) {
               this.stop();
            }
         }
      }
   }

   private void stop() {
      this.phase = Recovered_9.Phase.IDLE;
      this.world = null;
   }

   private enum Phase {
      IDLE,
      LEAVING,
      REJOINING;
   }
}
