package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.util.Conditions;
import net.minecraft.unmapped.C_04091279;
import net.minecraft.unmapped.C_23078083;

public final class Recovered_1z extends C_04091279 {
   public String m_72533879() {
      return S.d("v1AoHJ6kURVRRrqhJdFwnSFZyXU=", -1067187151);
   }

   public int m_09735553() {
      return 0;
   }

   public boolean m_52842527(C_23078083 var1) {
      return true;
   }

   public String m_81771772(C_23078083 var1) {
      return S.d(
         "VGql+H34GZYddprMLBHmFM311NKNpe9WO/RYn6MuJ+JaguIFoGaQv8sgAIjHg5ktX7CfgEcvKbIEPX2ggAvGLEFZc+eke54cG1q2BVdK+Z3WPh+2gzo4zfECtkGSNRCj/RU=", 432295623
      );
   }

   public void m_57379810(C_23078083 var1, String[] var2) {
      String var3 = Recovered_34.currentMap();
      if (var2.length == 0) {
         int[] var9 = Recovered_34.currentLimits();
         Conditions.message(
            S.d("aMqzKU/ndzxIEOcSxtl6ycOGPraaLA==", -1105148170),
            var3.isEmpty()
               ? S.d("JoIuuDQtGQdJCP9h7CbBpaA4I2I3gMCFSCGmZrqIIeFFOGvPqb86XxE4dD4dF5LchFk=", 721259913)
               : S.d("wJ3Kww==", 1038064795)
                  + var3
                  + S.d("1gLbbBEZ2H0=", 606005538)
                  + (
                     var9 == null
                        ? S.d("tpbUuiH0/IIK1otDTer36so85nmud5CEXMrhdgQWOC/4LNkKx0g3QgQ1gu/tBGESLOlrpc88KO1A05etk6UfT/KkoF1RP7c9+oqOJi4FX8dh+w==", 674150623)
                        : S.d("nGPDCw==", -402309641) + var9[0] + S.d("WOQvh+13Qz5pSJtGuH5fHg==", -1527873079) + var9[1]
                  )
         );
      } else if (S.d("Fx1rvMBA", -255276679).equalsIgnoreCase(var2[0]) && var2.length >= 3) {
         try {
            int var8 = Integer.parseInt(var2[1]);
            int var5 = Integer.parseInt(var2[2]);
            String var6 = var2.length > 3 ? join(var2, 3) : var3;
            if (Recovered_34.setLimits(var6, var8, var5)) {
               Conditions.message(
                  S.d("1scNCgfG8AeVTKxcLpOut1Ky9mYCLw==", -424916193),
                  S.d("NpqFrA==", 1248894003)
                     + var6
                     + S.d("iN8Jb/N8842qwui3XLh4EavroItNiFET", 2029508376)
                     + var8
                     + S.d("+wUqE126XDY4xMyN46p7SA==", 1507644620)
                     + var5
                     + S.d("u8Z3BcYV", -299360493)
               );
            } else {
               Conditions.message(
                  S.d("QmKYGYFw9QHGF4E2U2biBA1D0bGAyA==", -77397202),
                  S.d(
                     "d9opsHe/eCEN4hE2i9A5F6kmFyy5qhSYYkyWizVCO4QDkE1sI5RrZmLBudEmI0IWtwQnEUqMgLt0benEpXvvQo2cB/hH1/RrEgiMGx/c334HKZby0D6iy03AMcbL4PnlOgsJtv28Y5NpmVs/bIJNOn0EcC+fgjY+5eA=",
                     -1871390626
                  )
               );
            }
         } catch (NumberFormatException var7) {
            Conditions.message(S.d("vAqAp4BoZ8m3cdFtWm6TS5wP2s94lg==", -814855368), S.d("ZNieRA==", 1762237520) + this.m_81771772(var1));
         }
      } else if (S.d("IMQax4/bOIGoSw==", -1283166058).equalsIgnoreCase(var2[0])) {
         String var4 = var2.length > 1 ? join(var2, 1) : var3;
         Conditions.message(
            S.d("rDGzKelIV5I4d+tStup8Nhfp2Fq3qQ==", 1321099327),
            Recovered_34.removeLimits(var4)
               ? S.d("sUbEoA==", 1210741184) + var4 + S.d("wOKGIN47nCw1+syf8obgUEcgITZuVRsjWmHeAsQZ7xg/ZTreW10TPRYerJM24P1qpuOiKbtDWt9n/p4yomo=", -476294883)
               : S.d("jJ4z0wucrOihxpKOkLBEmADTmyfhGWqFRtOjMh0OhBBNIzA1UOV8iBEnqud7s/oUncw=", -1217278413)
                  + (var4.isEmpty() ? S.d("QPhZ+j2C3Z0YcKqkwZWi1Q==", -503578689) : var4)
                  + S.d("ogU=", -2084268976)
         );
      } else {
         Conditions.message(S.d("/ve1aZndGiX6Qrsj71X0z76vADsbIA==", -242457055), S.d("Ew3ajw==", -543298156) + this.m_81771772(var1));
      }
   }

   private static String join(String[] var0, int var1) {
      StringBuilder var2 = new StringBuilder();

      for (int var3 = var1; var3 < var0.length; var3++) {
         var2.append(var3 > var1 ? S.d("qBE=", -214664423) : "").append(var0[var3]);
      }

      return var2.toString();
   }
}
