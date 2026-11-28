package com.snowy.z;

import com.snowy.auth.S;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;

public final class Recovered_32 extends CommandBase {
   private final Recovered_3b overlayManager;
   private final boolean byNick;

   public Recovered_32(Recovered_3b var1, boolean var2) {
      this.overlayManager = var1;
      this.byNick = var2;
   }

   public String getCommandName() {
      return this.byNick ? S.d("/3JQXbH6SRQpNTYF", 771626820) : S.d("fl+8nhI2/dK+8wZKpBROLg==", 1826134602);
   }

   public int getRequiredPermissionLevel() {
      return 0;
   }

   public boolean canCommandSenderUseCommand(ICommandSender var1) {
      return true;
   }

   public String getCommandUsage(ICommandSender var1) {
      return this.byNick ? S.d("qpHuMo7D88+9W8iGj7WbDIyq5fhMMjsdWB5V8Q==", 458477743) : S.d("c96CcxfkStLwlANAWSZU1xnUfMIkhvi7ZSRoKhFGFt47d/oa", 1701888346);
   }

   public void processCommand(ICommandSender var1, String[] var2) {
      if (var2.length < 1) {
         Recovered_36.print(
            S.d("QFxwLPnbhVZ4FGYEFIxLn0Ll8GzCfzj+CtNQy/M27aWHP5BPcaIKHjv/mqAWC+JfOKifDflJ6bJe8cUSPWdOC8ZvkVE=", -366376424)
               + this.getCommandUsage(var1)
               + S.d("MRR8WpNPp7zadw==", 989798659)
               + (
                  this.byNick
                     ? S.d("Uaq+8Ei70UDqZ+8s9UyzGjT4v4Lffovg1smrz1InG8g1MKa/50s=", 611672622)
                     : S.d("O5AN0deo7zJ4Q7833KAx3Fq/8/tqITFTsjV5o9AcKV5F9ZthZr9I931rhg7a5a0JPuZjsvIjtZ//Cw==", -1642483284)
               )
               + S.d("uaTfIaawRy0F31g2JCV5D0+9kyNrhA==", -2021734893)
         );
      } else {
         Recovered_2v.history(this.overlayManager.getConfig().getBedlifyKey(), this.byNick, var2[0]);
      }
   }
}
