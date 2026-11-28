package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.util.Conditions;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;

public final class Recovered_23 extends CommandBase {
   public String func_71517_b() {
      return S.d("iEHi87bUVWdwlfLBFNNs+nXq", 1374875757);
   }

   public int func_82362_a() {
      return 0;
   }

   public boolean func_71519_b(ICommandSender var1) {
      return true;
   }

   public String func_71518_a(ICommandSender var1) {
      return S.d(
         "+6cGtSmeevXs1V+Gzo8qipaji5/HguxlGpy6ySA6OHPCU5z4vxeriHhsGeWV5OrvGiKxn0XNxW/G1i8c3QAXjEL7+VkY9tZFeJOrEO+5PY8/VQLrSd5bkAscs/ReGg3lQKkZS3p/f9eA0lzb+ky1A2ZYdUbjfg==",
         -1560490694
      );
   }

   public void func_71515_b(ICommandSender var1, String[] var2) {
      if (var2.length == 0) {
         Conditions.message(S.d("uKSDqwThvVukvaWqVbCwB4Rt", 1280826460), S.d("mZnOGw==", -1206765482) + this.func_71518_a(var1));
      } else if ((
            S.d("hZqx2qmS+RzpRTot", -411813951).equalsIgnoreCase(var2[0]) || S.d("qoiKCwiSOj8wz168MLkDdN9OHpysyg==", -533161103).equalsIgnoreCase(var2[0])
         )
         && var2.length >= 2) {
         String var5 = var2[1];
         if (Recovered_1.unblacklist(var5)) {
            Conditions.message(
               S.d("RH3/33AS+QFS1EY60yrnzXM3", -2036332167),
               S.d("TJfFkg==", 1854161397) + var5 + S.d("mTvhVCAELu/yR0fwR/NQp3DCCunrlyfMu4tgIq213OI8QRvGaBdR6dxehhWa7gf1rEmOG1pc/8K1Mhku", 735678132)
            );
         } else {
            Conditions.message(
               S.d("n74RlyDoKfPOHOWOLnfI4PqF", -1058329470),
               S.d("m+wdOA==", 750901101) + var5 + S.d("XBe3tZwPWea5Ty4XQnFa4oVYdk+hM+SsyAPQO32VQZrQHFHN4n5PacKs", 1179406396)
            );
         }
      } else {
         String var3 = var2[0];
         String var4 = var2.length > 1 ? join(var2, 1) : S.d("uDadAOHclYEaGrGEGuiOWA==", 316799035);
         if (Recovered_1.blacklist(var3, var4)) {
            Conditions.message(
               S.d("cSUoKa2Ffxne+WmpJ8A2yj84", -1854040605),
               S.d("luX+LA==", 862616243)
                  + var3
                  + S.d("66IDspb5mOXl5pnipbJ6NZaXDSlWMDRgo5G9yCb6caSLrM57KeplpQ==", 1190943833)
                  + var4
                  + S.d("7HJGQevz8aM=", -1972876571)
            );
         } else {
            Conditions.message(
               S.d("tIODnsZVVbyb6dR2kerK99DF", -825733502),
               S.d("jKJIAehjPZrRWB85mQuNJ2bcAMvR9+kvzdH74GF3BSREKwD3Hl2njQulN8SIuWh1", 653072324) + var3 + S.d("uQ4XrG56", -130293080)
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
