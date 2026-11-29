package com.snowy.gui;

import com.snowy.Snowy;
import com.snowy.config.Profiles;
import com.snowy.util.Conditions;
import net.minecraft.client.Minecraft;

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
         Minecraft.m_20213497().m_52715402(new ConfirmConfigChange(Minecraft.m_20213497().f_70816363, name, false, action));
      }
   }

   private ConfigPrompts() {}
}
