package com.snowy.gui;

import com.snowy.Snowy;
import com.snowy.util.Conditions;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import net.minecraft.unmapped.C_04091279;
import net.minecraft.unmapped.C_23078083;
import net.minecraft.unmapped.C_32594356;

public final class CommandSnowy extends C_04091279 {
   public boolean m_73851468(String[] args, int index) { return false; }
   public List<String> m_74370043(C_23078083 sender, String[] args, C_32594356 pos) { return java.util.Collections.emptyList(); }
   public String m_72533879() { return "rice"; }
   public List<String> m_19041456() { return Arrays.asList("bryce"); }
   public String m_81771772(C_23078083 sender) { return "/rice [config binds]"; }
   public int m_09735553() { return 0; }
   public boolean m_52842527(C_23078083 sender) { return true; }

   public void m_57379810(C_23078083 sender, String[] args) {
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
