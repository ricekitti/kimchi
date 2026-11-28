package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.util.Conditions;
import net.minecraft.unmapped.C_04091279;
import net.minecraft.unmapped.C_23078083;

public final class Recovered_25 extends C_04091279 {
   public String m_72533879() {
      return S.d("ddJ0PHQvYL7YYlOgTacFhLaL", -306665683);
   }

   public int m_09735553() {
      return 0;
   }

   public boolean m_52842527(C_23078083 var1) {
      return true;
   }

   public String m_81771772(C_23078083 var1) {
      return S.d(
         "9Z3llqwQ/6Lhx5+YvkNoPtEcv6O2aoo+WVrq2JQlmHDwUqW9C5RvCIXZ4C5JAfWFOEuprUC/QUCrVC0egbdU/o3qGFIVc7tbNG2HiUqFU/xNbMov6Yag4OwjKaC6bvLWkqIfEo/mt6Krc63+yej5LylxyTXNWQ==",
         -661619559
      );
   }

   public void m_57379810(C_23078083 var1, String[] var2) {
      if (var2.length == 0) {
         Conditions.message(S.d("h7sjUnMV5raUcpqoZGjAjgGB", -1351499322), S.d("KVgiXg==", 1867175633) + this.m_81771772(var1));
      } else if ((
            S.d("tjkakBGRMUNIiJh6", -1534966952).equalsIgnoreCase(var2[0]) || S.d("scK9jLoDL2CCs/W6hFSH3PCr+IGBAA==", -867191447).equalsIgnoreCase(var2[0])
         )
         && var2.length >= 2) {
         String var5 = var2[1];
         if (Recovered_1.unblacklist(var5)) {
            Conditions.message(
               S.d("8haOBjtWDjlvyxDEHL/BuVOs", 1466650679),
               S.d("uGfrnQ==", 1243183610) + var5 + S.d("4F7ChcLUXbnusqB9eCdqhtovezbXhzJIqJ/Pzqcsf1X+VGl0sNeikeYoBYjaNJTYImiU0zS3x64Ie4GZ", -1479475257)
            );
         } else {
            Conditions.message(
               S.d("p1E9822ZKgOV4FpTne3UiwWy", -1594861673),
               S.d("DiGQZg==", 1777161519) + var5 + S.d("6X9jT58Rf+H95LCCOHNOWnnFgccnBnixNlEoPmYLq1Z5QI4VInTaJq20", 119124602)
            );
         }
      } else {
         String var3 = var2[0];
         String var4 = var2.length > 1 ? join(var2, 1) : S.d("L/9uFxO7fPAz9ouuZ+1eTw==", -1609890099);
         if (Recovered_1.blacklist(var3, var4)) {
            Conditions.message(
               S.d("J8NidXiUzVA7W4wRwfiEA/FU", -647028407),
               S.d("ESEBlg==", 245887002)
                  + var3
                  + S.d("K7/6ALqQhXSnZ9ajzMMAAKQOuGTfzEcMAcKbQbG3aEhVXqwCBXxrVw==", -1633253777)
                  + var4
                  + S.d("deqIlimWN3M=", -362490383)
            );
         } else {
            Conditions.message(
               S.d("lGI/XS6fJPXqa9Z78W+bRV/N", -1760678042),
               S.d("CLnqyWNNFFG09PCeFs1ZLp5uMtM3uRL9W72ssMDNVYev5gxanWcdtYEv9Hdkwqbn", -1782355123) + var3 + S.d("ffl6ebJv", -1443213082)
            );
         }
      }
   }

   private static String join(String[] var0, int var1) {
      StringBuilder var2 = new StringBuilder();

      for (int var3 = var1; var3 < var0.length; var3++) {
         if (var3 > var1) {
            var2.append(' ');
         }

         var2.append(var0[var3]);
      }

      return var2.toString();
   }
}
