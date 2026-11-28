package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.util.Conditions;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;

public final class Recovered_1z extends CommandBase {
   public String func_71517_b() {
      return S.d("WijtAxpwB1RAvuDbddP+sAMP3z0=", -516343142);
   }

   public int func_82362_a() {
      return 0;
   }

   public boolean func_71519_b(ICommandSender var1) {
      return true;
   }

   public String func_71518_a(ICommandSender var1) {
      return S.d(
         "M9H3zCSgFUDqeQ6tecxacNx9gHaH8wW2xkR2RCWICBrkhpUZ4QuTq+yP7tV45R3LaesCKJMbR0WMe10/epmIrNolPQPA2freqBSjMVzO6+GIhtpLr8DDMPceZdDFwNPecv8=", -2043784722
      );
   }

   public void func_71515_b(ICommandSender var1, String[] var2) {
      String var3 = Recovered_33.currentMap();
      if (var2.length == 0) {
         int[] var9 = Recovered_33.currentLimits();
         Conditions.message(
            S.d("RGKdS5mXSU18v0pPkJ3Ic3oQImgOKQ==", -975315182),
            var3.isEmpty()
               ? S.d("OrcH1nPOsWwwf+mBngXkfpZnyvq5v3w6bLw+9wr161Plg8EHmawIuDMghHFb8Gh8X/8=", -1512766820)
               : S.d("voAMYA==", -1220538793)
                  + var3
                  + S.d("edV6N0fAe4c=", 1270279326)
                  + (
                     var9 == null
                        ? S.d("r5oUXzXrJ4zyZEn3BKPPq/LDBPUNQIs24iGRi1IHYHutV+a6Od4U+/QbVMcCGGetLcbupm2WMXsi+QWnFNoK+l84zRRBqkoZuq65yPEUIPbm8A==", 1658953346)
                        : S.d("5CZakA==", 239591749) + var9[0] + S.d("+xRyRK+E9c6AWpWJulO/tQ==", 1286886071) + var9[1]
                  )
         );
      } else if (S.d("o5n5w79C", 831722787).equalsIgnoreCase(var2[0]) && var2.length >= 3) {
         try {
            int var8 = Integer.parseInt(var2[1]);
            int var5 = Integer.parseInt(var2[2]);
            String var6 = var2.length > 3 ? join(var2, 3) : var3;
            if (Recovered_33.setLimits(var6, var8, var5)) {
               Conditions.message(
                  S.d("jVJmVElLqtaNxYxcfh0ke6EhcZGLHg==", -1924265790),
                  S.d("L56thw==", 542602944)
                     + var6
                     + S.d("nQ9mkSgPML+paVvrEbk9a3+dJdjt3oDI", 930327508)
                     + var8
                     + S.d("iPzmKAoC9O8Zq+eVT+586Q==", 2067162874)
                     + var5
                     + S.d("S16/kixY", 1095628919)
               );
            } else {
               Conditions.message(
                  S.d("i8dUHYJzJxZzrYYAvUFqpT1JPdc06Q==", 253554698),
                  S.d(
                     "Rl2yMUWPkc+z6n0ZP0lpvhwtTMhQ3JKcNiScjMrWepXZSFGXqfLOr8jtLz2dr/XoAXV2SO8IaGVY0PhjjXzX1A5DsmVKmyABgZ/Afl0IcoFerKiWtIhwB1LmUzA5e8RwVvSOQte1hts7fL7HZ5TgscIyr58psZq88JA=",
                     1020370483
                  )
               );
            }
         } catch (NumberFormatException var7) {
            Conditions.message(S.d("Bn4zrScCzlYWsNNhDlUweFkZy5O+Hg==", 276673413), S.d("UCsxGA==", 21063044) + this.func_71518_a(var1));
         }
      } else if (S.d("7TSpbV8+8oVbzg==", -1758759723).equalsIgnoreCase(var2[0])) {
         String var4 = var2.length > 1 ? join(var2, 1) : var3;
         Conditions.message(
            S.d("Gm6Iaio1eCYZOhUBb+wLaV58YpvOsw==", -823704318),
            Recovered_33.removeLimits(var4)
               ? S.d("Q/79zQ==", 1964029179) + var4 + S.d("76kaYk0ZZ++li9zLNvbd0caKQhDSq5gMypOVcuJg+aHqh3e3Femj3zf/kkENQ/yPhEPW4oPeZoNzGy0DqgU=", -2113024269)
               : S.d("13oM7iW7Mik+mDGhKzYD6+jX63pk9KtHftpdSarNXjxoqyiPbZEX1c0QgYB3bdb0XMs=", -232778341)
                  + (var4.isEmpty() ? S.d("QLvD7bsVDtcCtOpn/xqS9A==", -483284831) : var4)
                  + S.d("eKQ=", -1523090272)
         );
      } else {
         Conditions.message(S.d("glmGVf2IMgT2cJws6Z4uoKD1fbz1dA==", 586211100), S.d("ZhQ2qQ==", -1543895306) + this.func_71518_a(var1));
      }
   }

   private static String join(String[] var0, int var1) {
      StringBuilder var2 = new StringBuilder();

      for (int var3 = var1; var3 < var0.length; var3++) {
         var2.append(var3 > var1 ? S.d("sjo=", 803240291) : "").append(var0[var3]);
      }

      return var2.toString();
   }
}
