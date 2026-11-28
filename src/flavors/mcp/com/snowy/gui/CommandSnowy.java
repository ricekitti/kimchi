package com.snowy.gui;

import com.snowy.auth.S;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;

public final class CommandSnowy extends CommandBase {
   public String getCommandName() {
      return S.d("CaP6+FThx2s64C1o", 741615784);
   }

   public String getCommandUsage(ICommandSender var1) {
      return S.d("9m+MuDkAwG/QwkAdJqE=", -971569479);
   }

   public int getRequiredPermissionLevel() {
      return 0;
   }

   public boolean canCommandSenderUseCommand(ICommandSender var1) {
      return true;
   }

   public void processCommand(ICommandSender var1, String[] var2) {
      GuiOpener.INSTANCE.open(ClickGui.create());
   }
}
