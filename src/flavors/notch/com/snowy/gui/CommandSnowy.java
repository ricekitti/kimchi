package com.snowy.gui;

import com.snowy.Snowy;
import com.snowy.util.Conditions;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import net.minecraft.obf.i;
import net.minecraft.obf.k;
import net.minecraft.obf.m;


public final class CommandSnowy extends i {
   public int compareTo(k other) { return 0; }
   public String c() { return "rice"; }
   public List<String> b() { return Arrays.asList("bryce"); }
   public String c(m sender) { return "/rice [config binds]"; }
   public int a() { return 0; }
   public boolean a(m sender) { return true; }

   public void a(m sender, String[] args) {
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
