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
      File var1 = new File(var0.field_71412_D, S.d("EwgY+4/UqLDjjxUD", 1850427033));
      File var2 = new File(Licensing.defaultGameDir(), S.d("BcNSAZ3G6Z1qTJ+k", -38390071));
      if (new File(var2, S.d("r6/CgXnzpuYr8aj4+YC91xF8", -121782232)).isFile()) {
         return var2;
      } else {
         return new File(var1, S.d("rU5oPf9MldEUFK5B2iBM56uu", 1702640653)).isFile() ? var1 : var2;
      }
   }

   public static void start(Minecraft var0) {
      if (snowy == null) {
         snowy = new Snowy();
         snowy.preInit(configDir(var0));
         snowy.init();
         StartProgress.step(98, S.d("ZKiWGkxBIQdmiLeZd5haZjOCIBLBrS673gtejo1i", -1606287450));
         ChatCommands.register(snowy.prefixCommands(), snowy.commands());
      }
   }

   public static boolean onChatSent(String var0) {
      return ChatCommands.onChatSent(var0);
   }
}
