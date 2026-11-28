package com.snowy.lunar;

import com.snowy.Snowy;
import com.snowy.auth.Licensing;
import com.snowy.auth.S;
import com.snowy.util.ChatCommands;
import com.snowy.util.StartProgress;
import java.io.File;
import net.minecraft.client.Minecraft;

public final class SnowyLunar {
   private static Snowy snowy;

   private SnowyLunar() {
   }

   private static File configDir(Minecraft var0) {
      File var1 = new File(var0.mcDataDir, S.d("0IyWXn63uMLx3KLw", 1412693853));
      File var2 = new File(Licensing.defaultGameDir(), S.d("eRkPg8Z9vFhpqpQE", -1354104483));
      if (new File(var2, S.d("ZOmgvVlUViPY6xmreOqiqsK/", 848195575)).isFile()) {
         return var2;
      } else {
         return new File(var1, S.d("Z9W4jNEIANpwb7A2CdV72+eq", 1509560791)).isFile() ? var1 : var2;
      }
   }

   public static void start(Minecraft var0) {
      if (snowy == null) {
         snowy = new Snowy();
         snowy.preInit(configDir(var0));
         snowy.init();
         StartProgress.step(98, S.d("4QGjU3ALIs3dFZdccLOP710FIIQdGqz//0pfHRXy", 1202264919));
         ChatCommands.register(snowy.prefixCommands(), snowy.commands());
      }
   }

   public static boolean onChatSent(String var0) {
      return ChatCommands.onChatSent(var0);
   }
}
