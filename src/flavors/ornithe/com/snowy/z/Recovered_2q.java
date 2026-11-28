package com.snowy.z;

import com.snowy.auth.S;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_04091279;
import net.minecraft.unmapped.C_16198061;
import net.minecraft.unmapped.C_23078083;
import net.minecraft.unmapped.C_53421322;

public final class Recovered_2q extends C_04091279 {
   private static final String[][] MODES = new String[][]{
      {S.d("QH3xFA==", 373640357), S.d("dMPVXaSzbwz69hA3OgL0j4v+nEJwfeYIQgfpisnuwqdaRQ==", 1648517435)},
      {S.d("qaWrsA==", 302306442), S.d("2PUx84mRrosaBsvfpivAAV+AI5ARUv/nN4/uOiTpuUcN0Q==", 1392256176)},
      {S.d("eKaCwA==", -851789368), S.d("UcrZ7a7Vr4vZRqSEMPgjjuSmvXcnBVbsDrnCxcGjtNw4czaD", 1356640108)},
      {S.d("Iux8gw==", -1645935851), S.d("2TMDD3cka+XgCio3ZNVpZHTKxSM/73GZMFsCd0AiNjVBZQ==", -997484249)},
      {S.d("Yg/rSSZA", 1516270447), S.d("1Pa61t3/qzPAMGe+AqwllHZ4N3BWfwGlegRNhJZexvs=", -444499183)}
   };
   private static String last;
   private final String name;
   private final String mode;

   private Recovered_2q(String var1, String var2) {
      this.name = var1;
      this.mode = var2;
   }

   public static List<C_53421322> commands() {
      ArrayList var0 = new ArrayList();

      for (String[] var4 : MODES) {
         var0.add(new Recovered_2q(var4[0], var4[1]));
      }

      var0.add(new Recovered_2q(S.d("B4nMKg==", 403259086), null));
      return var0;
   }

   public String m_72533879() {
      return this.name;
   }

   public String m_81771772(C_23078083 var1) {
      return S.d("UcA=", 120286211) + this.name;
   }

   public int m_09735553() {
      return 0;
   }

   public boolean m_52842527(C_23078083 var1) {
      return true;
   }

   public void m_57379810(C_23078083 var1, String[] var2) {
      Minecraft var3 = Minecraft.m_20213497();
      if (var3.f_28396371 != null) {
         String var4;
         if (this.mode != null) {
            var4 = S.d("8V0/CUuNx347IWYY", 860604402) + this.mode;
            last = var4;
         } else if (last != null) {
            var4 = last;
         } else {
            var4 = S.d("nAFrL9Dv", 1473127357);
         }

         var3.f_28396371.f_92520382.m_43500316(new C_16198061(var4));
      }
   }
}
