package com.snowy.gui;

import com.snowy.Snowy;
import com.snowy.util.Conditions;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;

public final class CommandSnowy extends CommandBase {
   public String getCommandName() { return "rice"; }
   public List<String> getCommandAliases() { return Arrays.asList("bryce"); }
   public String getCommandUsage(ICommandSender sender) { return "/rice [config binds]"; }
   public int getRequiredPermissionLevel() { return 0; }
   public boolean canCommandSenderUseCommand(ICommandSender sender) { return true; }

   public void processCommand(ICommandSender sender, String[] args) {
      if (args.length == 0) {
         GuiOpener.INSTANCE.open(ClickGui.create());
         return;
      }
      if (args.length == 2 && args[0].equalsIgnoreCase("config") && args[1].equalsIgnoreCase("binds")) {
         String profile = Snowy.instance.getProfiles().lastLoaded();
         if (profile == null || profile.isEmpty()) profile = "Default";
         Map<String, Integer> binds = Snowy.instance.getBinds().activeBinds();
         Conditions.message("Binds", profile + " · " + binds.size() + " binds");
         for (Map.Entry<String, Integer> bind : binds.entrySet())
            Conditions.message("Binds", bind.getKey() + ": " + Setting.Bind.keyName(bind.getValue()));
         return;
      }
      Conditions.message("Rice", "Usage: /rice config binds");
   }
}
