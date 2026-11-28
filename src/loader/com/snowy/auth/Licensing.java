package com.snowy.auth;

import java.awt.GraphicsEnvironment;
import java.io.File;
import java.util.Locale;
import javax.swing.JOptionPane;

public final class Licensing {
   private static volatile boolean licensed;
   private static volatile String status = "Not activated";
   private static volatile String user;

   private Licensing() {
   }

   public static synchronized void enforce(File gameDir) {
      if (!licensed) {
         String hwid = Hwid.get();
         File primary = new File(gameDir, "snowy");
         File def = defaultGameDir();
         File fallback = sameDir(def, gameDir) ? null : new File(def, "snowy");
         if (!tryLocal(primary, hwid) && (fallback == null || !tryLocal(fallback, hwid))) {
            File keyDir = primary;
            String key = Activation.licenseKey(primary);
            if (key == null && fallback != null) {
               keyDir = fallback;
               key = Activation.licenseKey(fallback);
            }

            if (key != null) {
               Activation.Result fresh = Activation.activate(keyDir, key, hwid);
               if (fresh != null) {
                  accept(fresh);
               } else {
                  status = "Activation failed (key invalid, revoked, or offline)";
               }
            } else {
               status = "No licence key (put yours in snowy/license.key)";
            }
         }
      }
   }

   private static boolean tryLocal(File dir, String hwid) {
      Activation.Result offline = Activation.loadOfflineToken(dir, hwid);
      if (offline != null) {
         accept(offline);
         return true;
      }

      Activation.Result cached = Activation.loadCache(dir, hwid);
      if (cached != null) {
         accept(cached);
         String key = Activation.licenseKey(dir);
         if (key != null) {
            refreshLater(dir, key, hwid);
         }

         return true;
      } else {
         return false;
      }
   }

   private static boolean sameDir(File a, File b) {
      try {
         return a.getCanonicalFile().equals(b.getCanonicalFile());
      } catch (Exception e) {
         return a.getAbsoluteFile().equals(b.getAbsoluteFile());
      }
   }

   private static void accept(Activation.Result r) {
      Vault.unlock(r.contentKey);
      licensed = true;
      user = r.token.user;
      status = "Licensed to " + r.token.user + (r.token.tier != null ? " (" + r.token.tier + ")" : "");
   }

   private static void refreshLater(final File dir, final String key, final String hwid) {
      Thread t = new Thread(new Runnable() {
         @Override
         public void run() {
            Activation.activate(dir, key, hwid);
         }
      }, "snowy-licence-refresh");
      t.setDaemon(true);
      t.start();
   }

   public static boolean ok() {
      return licensed;
   }

   public static String status() {
      return status;
   }

   public static String user() {
      return user;
   }

   public static File defaultGameDir() {
      String os = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
      String home = System.getProperty("user.home", ".");
      if (os.contains("win")) {
         String appData = System.getenv("APPDATA");
         return new File(appData != null ? appData : home, ".minecraft");
      } else {
         return os.contains("mac") ? new File(home, "Library/Application Support/minecraft") : new File(home, ".minecraft");
      }
   }

   public static String machineId() {
      return Hwid.get();
   }

   public static boolean activateWithKey(File gameDir, String key) {
      if (key == null) {
         return ok();
      }

      key = key.trim();
      if (key.isEmpty()) {
         return ok();
      }

      File dir = new File(gameDir, "snowy");
      if (Activation.activate(dir, key, Hwid.get()) != null) {
         enforce(gameDir);
      }

      return ok();
   }

   public static boolean activateInteractively(File gameDir) {
      if (!ok() && !GraphicsEnvironment.isHeadless() && System.getProperty("snowy.shot") == null) {
         String hwid = Hwid.get();
         File dir = new File(gameDir, "snowy");

         for (int attempt = 0; attempt < 3; attempt++) {
            String key = JOptionPane.showInputDialog(
               null, "Enter your Snowy licence key to activate this computer:\n\n(machine id: " + hwid + ")", "Snowy activation", -1
            );
            if (key == null) {
               break;
            }

            key = key.trim();
            if (!key.isEmpty()) {
               if (Activation.activate(dir, key, hwid) != null) {
                  enforce(gameDir);
                  return ok();
               }

               JOptionPane.showMessageDialog(null, "That key did not work - wrong key, revoked, seat limit reached, or the server was unreachable.", "Snowy", 0);
            }
         }

         return ok();
      } else {
         return ok();
      }
   }
}
