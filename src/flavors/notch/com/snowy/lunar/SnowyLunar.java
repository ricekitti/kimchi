package com.snowy.lunar;

import com.snowy.Snowy;
import com.snowy.auth.Licensing;
import com.snowy.auth.S;
import com.snowy.util.ChatCommands;
import com.snowy.util.StartProgress;
import java.io.File;

public final class SnowyLunar {
   private static Snowy snowy;

   private SnowyLunar() {
   }

   private static File configDir(ave var0) {
      File var1 = new File(var0.v, S.d("wL5H5yl0ke7UJIy0", 288107434));
      File var2 = new File(Licensing.defaultGameDir(), S.d("CrC0AmN0vex7/K3M", 1353289802));
      if (new File(var2, S.d("smh7fzSSMo7vR8PlfujHUlsv", 1909055070)).isFile()) {
         return var2;
      } else {
         return new File(var1, S.d("Sjl9VfaS5kLGgtzkqBwbiCWl", 638407338)).isFile() ? var1 : var2;
      }
   }

   public static void start(ave var0) {
      if (snowy == null) {
         snowy = new Snowy();
         snowy.preInit(configDir(var0));
         snowy.init();
         StartProgress.step(98, S.d("u6uO06fX1Ln0ZNYf9btCx9vLoHjoLFod8W1KPz7+", -1249586447));
         ChatCommands.register(snowy.prefixCommands(), snowy.commands());
      }
   }

   public static boolean onChatSent(String var0) {
      return ChatCommands.onChatSent(var0);
   }
}
