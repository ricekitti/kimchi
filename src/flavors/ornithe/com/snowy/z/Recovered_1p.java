package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.util.Conditions;
import net.minecraft.unmapped.C_04091279;
import net.minecraft.unmapped.C_23078083;

public final class Recovered_1p extends C_04091279 {
   private final Recovered_41 overlay;

   public Recovered_1p(Recovered_41 var1) {
      this.overlay = var1;
   }

   public String m_72533879() {
      return S.d("bYEc2OZIIwvFkPu0eYEk+Q==", 197945951);
   }

   public int m_09735553() {
      return 0;
   }

   public boolean m_52842527(C_23078083 var1) {
      return true;
   }

   public String m_81771772(C_23078083 var1) {
      return S.d("hB5BUW9+6qbDApMxW65ogcWS2iQdzdY43MIrQk83EzoODkMC", -1642693053);
   }

   public void m_57379810(C_23078083 var1, String[] var2) {
      if (var2.length == 0) {
         Conditions.message(S.d("5eakA954RC81C1mBV7Q=", -1487284541), S.d("Zgg15g==", -851105009) + this.m_81771772(var1));
      } else {
         String var3 = var2[0];
         if (this.overlay.addToSafelist(var3)) {
            Conditions.message(
               S.d("LoHAKljw4tBVSO68xe0=", -392232595), S.d("4/Zm9A==", 1242194625) + var3 + S.d("SHNNHpMIlAxO551/02rB5V/+KqazNdnhApDsa5cBxko=", -1727772903)
            );
         } else {
            Conditions.message(
               S.d("/Id8nOmpsNw9/CMsbE4=", 1509215495),
               S.d("x+Y8KAbNe2NTY0h4k4bYO/eQjAZUmi+xzqjLNTrN8+1Ar4O9Knk=", -1119703383)
                  + var3
                  + S.d("cEgB1qZ87B/4qEIOwiBOhfhTDOXP3wtLvpJ28QKpN15ctWpASwwof5yNGguzr47j82evOYM8heMtA7ZKVZwTPGPhMNs=", -1469196661)
            );
         }
      }
   }
}
