package com.snowy.auth;

import java.io.File;
import java.util.Locale;

/** Development build: local injector use requires no activation or network license check. */
public final class Licensing {
   private Licensing() {}

   public static synchronized void enforce(File gameDir) {}
   public static boolean ok() { return true; }
   public static String status() { return "Development build"; }
   public static String user() { return "Dev"; }
   public static String machineId() { return "DEV"; }
   public static boolean activateWithKey(File gameDir, String key) { return true; }
   public static boolean activateInteractively(File gameDir) { return true; }

   public static File defaultGameDir() {
      String os = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
      String userHome = System.getProperty("user.home", ".");
      if (os.contains("win")) {
         String appData = System.getenv("APPDATA");
         return new File(appData != null ? appData : userHome, ".minecraft");
      }
      return os.contains("mac") ? new File(userHome, "Library/Application Support/minecraft") : new File(userHome, ".minecraft");
   }
}
