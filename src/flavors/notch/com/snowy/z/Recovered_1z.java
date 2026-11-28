package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.util.Conditions;

public final class Recovered_1z extends i {
   public String c() {
      return S.d("pp9OrQmK2s9RTj3Kx9egG/1462c=", 421532515);
   }

   public int a() {
      return 0;
   }

   public boolean a(m var1) {
      return true;
   }

   public String c(m var1) {
      return S.d(
         "6CR7R0fMWHafIk5oLelU2JLr9bGlrZ2PP/Vbk/ZXNcJUH2opNAJR/3ulRYgvWo0Ddz99A9+fOuzQBpE2h+AxFDhUC5qVxOOQNLobNL3/Kr5ovBaf9uyGHsJaMurV+n1uHCE=", -101667439
      );
   }

   public void a(m var1, String[] var2) {
      String var3 = Recovered_33.currentMap();
      if (var2.length == 0) {
         int[] var9 = Recovered_33.currentLimits();
         Conditions.message(
            S.d("E6rDmTX2O9Vy5600BwKNPjwb7NaFTA==", -353570025),
            var3.isEmpty()
               ? S.d("zDMhhzzDWkB/QvMCOHnB8nNpNYwc+iYpAW9U3L1ULNj1OYZZ5XaGmR0PPww5O6dBwEU=", -523972804)
               : S.d("343cZQ==", -438047803)
                  + var3
                  + S.d("YrGEX+E7IeY=", -1752217469)
                  + (
                     var9 == null
                        ? S.d("5WEbMaNyrr1v6hSfRwThet1Hz7RycwfCzOsMmj365zTIaw4Swk5oEioOiA66TX7XztnML6XEL/Lp3mhGTzia24WTjrvtoNTxHJGReLUfbLXUUg==", -498794521)
                        : S.d("8GfMCA==", 576267561) + var9[0] + S.d("eFzQVe9fnT8JCKx1ltMxPQ==", -1389438475) + var9[1]
                  )
         );
      } else if (S.d("va+rHCyw", -1731721682).equalsIgnoreCase(var2[0]) && var2.length >= 3) {
         try {
            int var8 = Integer.parseInt(var2[1]);
            int var5 = Integer.parseInt(var2[2]);
            String var6 = var2.length > 3 ? join(var2, 3) : var3;
            if (Recovered_33.setLimits(var6, var8, var5)) {
               Conditions.message(
                  S.d("1pL9HhvkCJ+VaA9J6KcJ3WdYmsOFZA==", -955999181),
                  S.d("dfyrzA==", -1156405580)
                     + var6
                     + S.d("+TzUJQTq+gKQhO6EyJOxcIrBueQvy+kE", 1407832309)
                     + var8
                     + S.d("xYMrP1nTS4j0165BeGVdtw==", -2014817989)
                     + var5
                     + S.d("2QYTPGE6", -67695318)
               );
            } else {
               Conditions.message(
                  S.d("+CFrftWu+E1guhPVnXGyHcpKuJ45lQ==", -1757398603),
                  S.d(
                     "yjI09b0Q5w36m/VYlcY4zNaLU6f+5myCgUcJpOpOIh9ObepUjBlaakm8rzRpBR3idX1+6JxNEWMXcHBqBKPiP2uXdJ3KFat5aHXxpn3dX+tQ+A+Co8QSBXyL5q3gpw0HlbA8ToGwoGdc5Vo1/NFwqPw/6/GJkLGRviE=",
                     -1685744916
                  )
               );
            }
         } catch (NumberFormatException var7) {
            Conditions.message(S.d("lQtATBWAYK2rHnf+4ShG/mnPzoig3g==", 2115393605), S.d("AlIuXw==", -800393123) + this.c(var1));
         }
      } else if (S.d("ahD/fy8h7mEWyQ==", 1685617061).equalsIgnoreCase(var2[0])) {
         String var4 = var2.length > 1 ? join(var2, 1) : var3;
         Conditions.message(
            S.d("qzXUSnjKtNClyJt6mJtSPAfUl3FL9w==", -2075060439),
            Recovered_33.removeLimits(var4)
               ? S.d("88S1YQ==", 628233608) + var4 + S.d("ZM4mKeMqg0zsaQCqT5LRXtiVfcmmJsGt0evUYpe9PMYPF3GI+ZmQOKpXcOYU7ZZ11VBsZTEY7SPDNlRPsgw=", 1182688090)
               : S.d("tLNvk9jeGRbWjGVtYpwn9WXLLmYlG588A5u1fUsjOk/xiqnxkRaG0XeScfiGMVcwOzM=", 787671153)
                  + (var4.isEmpty() ? S.d("F0Esq6/zsi34TRz+wqf2qw==", 1237437542) : var4)
                  + S.d("b2k=", 504536535)
         );
      } else {
         Conditions.message(S.d("hkx1d8oOxx5NxD+sBT7Nsgn5sserFg==", 169380250), S.d("6gtt5A==", -570238832) + this.c(var1));
      }
   }

   private static String join(String[] var0, int var1) {
      StringBuilder var2 = new StringBuilder();

      for (int var3 = var1; var3 < var0.length; var3++) {
         var2.append(var3 > var1 ? S.d("U/g=", -209241264) : "").append(var0[var3]);
      }

      return var2.toString();
   }
}
