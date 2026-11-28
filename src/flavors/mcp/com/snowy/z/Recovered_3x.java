package com.snowy.z;

import com.snowy.auth.S;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.network.play.client.C01PacketChatMessage;

public final class Recovered_3x extends CommandBase {
   private static final String[][] MODES = new String[][]{
      {S.d("PNvNUw==", -832992073), S.d("KsI7ANgqhUAFA3zuTbrWexkRKAG61JWxa0YGNrlolTDPcw==", -1765189278)},
      {S.d("CtUQPw==", 412234783), S.d("kkt6RLzA1PykLpSbIINKV94xA8VaEmvwvJt5QOUkSnp/BA==", -292001748)},
      {S.d("S73cVw==", 1675767381), S.d("0tdFTesA97Rms9Mz0jIXIBy5zz9L4uAX8CrnIGUU0lPKQZ4z", 412932641)},
      {S.d("juZ5ug==", 2136170955), S.d("I8ixcVhp8vfrFp7k0AC+BrYQAnTmcSXSRDdxaEbDChKNgw==", -2000312416)},
      {S.d("aKCtOxKH", -2058899822), S.d("GAKpi5WYliBw6XT8Bkz2DFK2dQQHZ3AkccPvTNGo8/4=", -28472267)}
   };
   private static String last;
   private final String name;
   private final String mode;

   private Recovered_3x(String var1, String var2) {
      this.name = var1;
      this.mode = var2;
   }

   public static List<ICommand> commands() {
      ArrayList var0 = new ArrayList();

      for (String[] var4 : MODES) {
         var0.add(new Recovered_3x(var4[0], var4[1]));
      }

      var0.add(new Recovered_3x(S.d("QBQm+A==", 2098390994), null));
      return var0;
   }

   public String getCommandName() {
      return this.name;
   }

   public String getCommandUsage(ICommandSender var1) {
      return S.d("mvo=", 712744195) + this.name;
   }

   public int getRequiredPermissionLevel() {
      return 0;
   }

   public boolean canCommandSenderUseCommand(ICommandSender var1) {
      return true;
   }

   public void processCommand(ICommandSender var1, String[] var2) {
      Minecraft var3 = Minecraft.getMinecraft();
      if (var3.thePlayer != null) {
         String var4;
         if (this.mode != null) {
            var4 = S.d("B2X1pGpuUdsYI2ik", -695109620) + this.mode;
            last = var4;
         } else if (last != null) {
            var4 = last;
         } else {
            var4 = S.d("wLBcFG2c", 5581174);
         }

         var3.thePlayer.sendQueue.addToSendQueue(new C01PacketChatMessage(var4));
      }
   }
}
