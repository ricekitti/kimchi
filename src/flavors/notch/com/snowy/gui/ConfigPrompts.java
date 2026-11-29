package com.snowy.gui;

import com.snowy.Snowy;
import com.snowy.config.Profiles;
import com.snowy.util.Conditions;
import net.minecraft.obf.ave;

public final class ConfigPrompts {
   public static void load(final String name) {
      final Profiles profiles = Snowy.instance.getProfiles();
      Runnable action = new Runnable() {
         @Override public void run() {
            String result = profiles.load(name);
            Conditions.message("Configs", result == null ? "Loaded " + name : result);
         }
      };
      String active = profiles.lastLoaded();
      if (active != null && active.equalsIgnoreCase(name)) {
         action.run();
      } else {
         ave.A().a(new ConfirmConfigChange(ave.A().m, name, false, action));
      }
   }

   private ConfigPrompts() {}
}
