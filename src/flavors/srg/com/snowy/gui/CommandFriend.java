package com.snowy.gui;

import com.snowy.auth.S;
import com.snowy.util.Conditions;
import com.snowy.util.Friends;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.BlockPos;

public final class CommandFriend extends CommandBase {
   public String func_71517_b() {
      return S.d("2eT3SfCZPa/EghjR", -1484276827);
   }

   public List<String> func_71514_a() {
      ArrayList var1 = new ArrayList();
      var1.add(S.d("c2Y29TrfV0Bm6HI+8Tw=", -2019909982));
      return var1;
   }

   public int func_82362_a() {
      return 0;
   }

   public boolean func_71519_b(ICommandSender var1) {
      return true;
   }

   public String func_71518_a(ICommandSender var1) {
      return S.d(
         "QfpNOrbPjGZgXOyZIezjWWE9YehS2REmgzNV3JE2QXeHDQQZGGnAEgUR47ld6tsEj1UgzQAQi8k+rOvMFZrRMKI59jC+6RTiR2IcRyBCXS5PISpb+JVC+JGbIUzTocvDSPCPKK+F5XIY6CTE01BLvAsAyf4Dn/O+Q08p3T82ZuUEPA==",
         -1051331842
      );
   }

   public void func_71515_b(ICommandSender var1, String[] var2) {
      String var3 = var2.length > 0 ? var2[0].toLowerCase(Locale.ROOT) : "";
      if (!S.d("hkBsHXX0OlQ=", -1153227459).equals(var3) && var2.length != 0) {
         if (var2.length >= 2
            && (S.d("Na3SLhmR", -281860882).equals(var3) || S.d("dd/ph890lFuMFn9t", -970976437).equals(var3) || S.d("13hmp+FG", -1002469485).equals(var3))) {
            String var5 = var2[1];
            if (S.d("tfTsvtdg", 1549254194).equals(var3)) {
               Conditions.message(
                  S.d("hlG9J7OT6h3phQNu27g=", -472057006),
                  Friends.add(var5)
                     ? S.d("0hNvDg==", -1575791876) + var5 + S.d("mEcC/33qucssgT/e8GcHsHpmm049/HUWuCWra+dwoV2D2ey2e781kQl+yCk=", 323786766)
                     : (
                        Friends.isFriend(var5)
                           ? S.d("jbHpDg==", 1614166683) + var5 + S.d("iKgLnUAvYWjm8z/zBOfpcqa1BAnnhRgfOpaKK1khGa2MH+5EBqwFQI4Wy+Aloe4os6+Pcg==", -1680609962)
                           : S.d("wfjzl9hMFSpptWLcyp2qHR8F5+NlTdFVG4gSf/iSZAwcqawhR61Qg2VsmGh/Xw==", 407573249) + var5
                     )
               );
            } else {
               Conditions.message(
                  S.d("NApWjE+fSgE9/wopLOw=", -465132948),
                  Friends.remove(var5)
                     ? S.d("DbXzpA==", -1226555392)
                        + var5
                        + S.d("9Ld4fcOVNwfVwq8wbuNLPQVUDRrUfjL2mzx2iJ643XBDm4z11hliZfavxd8zMfVmTOhmrON6a1Cp0Q==", -1395822341)
                     : S.d("Y0+pqA==", 257070491) + var5 + S.d("EFscjPr+HiJX0zu4gsSlzn4s0X7YelC1jIaIpfu+T7Y8vV8CSkY7EoKgy2vTlQ==", -717550501)
               );
            }
         } else {
            Conditions.message(S.d("QzckPqjwJiZ+wZi/YZg=", -1336816694), S.d("Ts4DnQ==", -1113789730) + this.func_71518_a(var1));
         }
      } else {
         List var4 = Friends.all();
         Conditions.message(
            S.d("AluTS6Oj4vNLOkUXegc=", -1012129336),
            var4.isEmpty()
               ? S.d("gCcIVGHMyJJXisM0DZPMda99QGyYTaeGUsHo7tIE71AMRJ4rCT/U9A==", 1978638955) + this.func_71518_a(var1)
               : S.d("vEeAlg==", 2068017646) + var4.size() + S.d("BNP6Z6QZIYHevoyt", -672986149) + joinNames(var4)
         );
      }
   }

   public List<String> func_180525_a(ICommandSender var1, String[] var2, BlockPos var3) {
      if (var2.length == 1) {
         return func_71530_a(var2, new String[]{S.d("SfG+drWw", -1524343153), S.d("lojyfsbnF1I2nT+B", 996403567), S.d("4VQ7OY4s+dg=", 139216529)});
      }

      if (var2.length == 2 && S.d("IQ1C6Tw2GKapQheD", -1177957381).equalsIgnoreCase(var2[0])) {
         return func_71530_a(var2, Friends.all().toArray(new String[0]));
      }

      if (var2.length == 2 && S.d("anDXicqF", 837422876).equalsIgnoreCase(var2[0])) {
         ArrayList var4 = new ArrayList();
         Minecraft var5 = Minecraft.func_71410_x();
         if (var5.func_147114_u() != null) {
            for (NetworkPlayerInfo var7 : var5.func_147114_u().func_175106_d()) {
               var4.add(var7.func_178845_a().getName());
            }
         }

         return func_71530_a(var2, var4.toArray(new String[0]));
      } else {
         return null;
      }
   }

   private static String joinNames(List<String> var0) {
      StringBuilder var1 = new StringBuilder();

      for (String var3 : var0) {
         var1.append(var1.length() == 0 ? "" : S.d("PXqk4rPtjXY5KPrA", -809890666)).append(var3);
      }

      return var1.toString();
   }
}
