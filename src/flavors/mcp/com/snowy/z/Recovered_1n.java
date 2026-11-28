package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.util.Conditions;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;

public final class Recovered_1n extends CommandBase {
   public String getCommandName() {
      return S.d("37EIhcyHmQL+YxAKf0ORWklSZjU=", -227842172);
   }

   public int getRequiredPermissionLevel() {
      return 0;
   }

   public boolean canCommandSenderUseCommand(ICommandSender var1) {
      return true;
   }

   public String getCommandUsage(ICommandSender var1) {
      return S.d(
         "6BLIX1A1xSvfgxbxivUp81Bh7MD3fqRrGvtdN7kxao47UHsbl9feDIEF1c4NYZ9xa0y70KJbVGbqpE3QKbVvkXtRytoAhJ5/xZiuE4gNBrUNbJPD6Sjwfeui62nYGpcVaXU=", 646261808
      );
   }

   public void processCommand(ICommandSender var1, String[] var2) {
      String var3 = Recovered_1m.currentMap();
      if (var2.length == 0) {
         int[] var9 = Recovered_1m.currentLimits();
         Conditions.message(
            S.d("Ik6XuYZE8BA8fTRI2vmuisqdk+jxRg==", -1151407022),
            var3.isEmpty()
               ? S.d("OCrAtGEhcyF1r1NDSUi4RNX4DOp7X6pot6pg9A0bqhyo1qtl2qK0EdFXj7OyDP2ZUVg=", -328791792)
               : S.d("Ok7/MQ==", -627776265)
                  + var3
                  + S.d("ul5rmGmDzwg=", -2090707676)
                  + (
                     var9 == null
                        ? S.d("Av8mdqh2raVMuZg3C07V7uPdp72kOGpHxPOwvDJABW8Xp7r2thMN0wJvwSsqUJo3Tg222UpmidHc91gioob/TxVLNnBkTeWNoLLxEtVGiBROpg==", -1764590320)
                        : S.d("ssfKPQ==", 1674099429) + var9[0] + S.d("hbU571JSDGPu6VeYynpk8w==", -1180130657) + var9[1]
                  )
         );
      } else if (S.d("2P0X0AyN", -545185312).equalsIgnoreCase(var2[0]) && var2.length >= 3) {
         try {
            int var8 = Integer.parseInt(var2[1]);
            int var5 = Integer.parseInt(var2[2]);
            String var6 = var2.length > 3 ? join(var2, 3) : var3;
            if (Recovered_1m.setLimits(var6, var8, var5)) {
               Conditions.message(
                  S.d("fqY0goyKCn+jeud/tXCZeAwmfeX4jg==", -1436776276),
                  S.d("erVKMA==", -124347216)
                     + var6
                     + S.d("cLv+ZRDXFCxjaX6JmttyGvkR7EJboiD5", -214217388)
                     + var8
                     + S.d("qIUJlFjX+SLn1zoVys+Dgg==", 1792026512)
                     + var5
                     + S.d("kUoTpYr3", -39721341)
               );
            } else {
               Conditions.message(
                  S.d("lEnTb9QqyjuDt/tYKqTm929rPawjBg==", -1309991064),
                  S.d(
                     "QGsetwVmSP2IBnMJ9n1vrdxo17+8h6zx1WaqUeP0K7ujanNclox+OMDSxGEHiMHt+PQpb7n0mwQnUn97KsutisSvCAnHDoHlcoycRC354x2E21e0RG2Msk7mKVtPA+nuYVlV6o1Sme6Nu/HMnky0M2tRjEJ6F8DzRyI=",
                     -115846994
                  )
               );
            }
         } catch (NumberFormatException var7) {
            Conditions.message(S.d("E7dQbZBNosw+SdhAEmYbFp19iWwJpw==", 1655237821), S.d("OtHutw==", 1162292554) + this.getCommandUsage(var1));
         }
      } else if (S.d("ADDgdThw6f3A8g==", -261930253).equalsIgnoreCase(var2[0])) {
         String var4 = var2.length > 1 ? join(var2, 1) : var3;
         Conditions.message(
            S.d("28dq2rbgMDFY2m0bLtaAOht7M9wKng==", 1715608267),
            Recovered_1m.removeLimits(var4)
               ? S.d("cq/Y7w==", 1048501182) + var4 + S.d("SPIuG5SSZ5GCXgClH7NVxp2Wr//xwA+gKq+qYgsuISgBP5rmV8w9fZM5Ot83Luab91iSZqrrhpDnbjvbsxM=", 842147445)
               : S.d("6fcpLCIEVeeStyNG63PLSc2owET3pR8DFupvUtcQrB7pftuHo/NYjmmk5LNRLp+nBPA=", 316182455)
                  + (var4.isEmpty() ? S.d("6Oykvik96WAOINeJ5GT/IQ==", -1530111922) : var4)
                  + S.d("pyg=", 728131693)
         );
      } else {
         Conditions.message(S.d("2ZsacoOBsd8uSI7cmY9K0i6p6N65Gg==", 1340380124), S.d("t8Kqhg==", 466130288) + this.getCommandUsage(var1));
      }
   }

   private static String join(String[] var0, int var1) {
      StringBuilder var2 = new StringBuilder();

      for (int var3 = var1; var3 < var0.length; var3++) {
         var2.append(var3 > var1 ? S.d("8YE=", 441412778) : "").append(var0[var3]);
      }

      return var2.toString();
   }
}
