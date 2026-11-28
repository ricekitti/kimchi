package com.snowy.z;

import com.snowy.auth.S;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;

public final class Recovered_3t extends CommandBase {
   private final Recovered_3x overlayManager;
   private final boolean byNick;

   public Recovered_3t(Recovered_3x var1, boolean var2) {
      this.overlayManager = var1;
      this.byNick = var2;
   }

   public String func_71517_b() {
      return this.byNick ? S.d("TroeDDDIkC3Pmo6g", 149976688) : S.d("UOVkfTD90TWlvdKGvEEcEw==", 563283201);
   }

   public int func_82362_a() {
      return 0;
   }

   public boolean func_71519_b(ICommandSender var1) {
      return true;
   }

   public String func_71518_a(ICommandSender var1) {
      return this.byNick ? S.d("J6WCKPCfgr7uByOSt/goPcNNKXc3bpWDQAX2LQ==", -1381136866) : S.d("OjFFXaLibTlDFd66Vkodg89Zm8ZH0S3Wl4o5W/awKf7O6PTC", 1475353792);
   }

   public void func_71515_b(ICommandSender var1, String[] var2) {
      if (var2.length < 1) {
         Recovered_2t.print(
            S.d("GfJcpgo/mjHrUFTcl1wLQStImBpblx4Hs8KHWhnsa481JjkOsDSbvueUIm+dwlz2sfcrwOxgqxnTQkK4kTgipr3h5mM=", 405656062)
               + this.func_71518_a(var1)
               + S.d("We/kgb9UlNAYAQ==", -1484890814)
               + (
                  this.byNick
                     ? S.d("R8/9WlqaGl7KPdcU+E0J8WE7BSELp3LeNUJmeRDtqMcXBtopRLg=", 1821671124)
                     : S.d("Eu3lOBwtB1+mZ/+57g41EZQXIKanwCF6wt75ZgFpJsICMTp12X5n3JkdqKdVoHQhX1qehecnqOVPNg==", 1656189076)
               )
               + S.d("FjHEK+ekNeSXDvZ9i6ym+zosFntB9A==", -455007075)
         );
      } else {
         Recovered_46.history(this.overlayManager.getConfig().getBedlifyKey(), this.byNick, var2[0]);
      }
   }
}
