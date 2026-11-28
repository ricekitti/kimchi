package com.snowy.gui;

import com.snowy.Snowy;
import com.snowy.util.Conditions;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;

public final class CommandSnowy extends CommandBase {
   public String func_71517_b() { return "rice"; }
   public List<String> func_71514_a() { return Arrays.asList("bryce"); }
   public String func_71518_a(ICommandSender sender) { return "/rice [config binds]"; }
   public int func_82362_a() { return 0; }
   public boolean func_71519_b(ICommandSender sender) { return true; }

   public void func_71515_b(ICommandSender sender, String[] args) {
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
