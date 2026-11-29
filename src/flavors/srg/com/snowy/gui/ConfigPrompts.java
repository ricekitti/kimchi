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
         Minecraft.func_71410_x().func_147108_a(new ConfirmConfigChange(Minecraft.func_71410_x().field_71462_r, name, false, action));
      }
   }

   private ConfigPrompts() {}
}
