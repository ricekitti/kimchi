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
      File var1 = new File(var0.f_25803373, S.d("8ZMpzbN3pul8QVq2", 946631278));
      File var2 = new File(Licensing.defaultGameDir(), S.d("uY6XDxN1qH/6/QHw", -133892355));
      if (new File(var2, S.d("TvoA+rAZSCkRJVT/WX4jwjKO", 2128200554)).isFile()) {
         return var2;
      } else {
         return new File(var1, S.d("f4+3Aezi3afw3/Vbz0YmOAg7", -1303247733)).isFile() ? var1 : var2;
      }
   }

   public static void start(Minecraft var0) {
      if (snowy == null) {
         snowy = new Snowy();
         snowy.preInit(configDir(var0));
         snowy.init();
         StartProgress.step(98, S.d("Qykx6ouoVI3k0RcwZcRELv+TcfTRoApkp6NgPd38", -629941076));
         ChatCommands.register(snowy.prefixCommands(), snowy.commands());
      }
   }

   public static boolean onChatSent(String var0) {
      return ChatCommands.onChatSent(var0);
   }
}
