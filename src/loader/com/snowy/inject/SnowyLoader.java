package com.snowy.inject;

import com.snowy.auth.Licensing;
import java.awt.GraphicsEnvironment;
import java.io.File;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public final class SnowyLoader {
   public static void main(String[] args) {
      String injshot = System.getProperty("snowy.injshot");
      if (injshot != null) {
         try {
            LoaderWindow.shot(new File(injshot));
         } catch (Exception e) {
            e.printStackTrace();
         }
      } else if (args.length == 0 && !GraphicsEnvironment.isHeadless()) {
         LoaderWindow.open();
      } else {
         try {
            run(args, new Consumer<String>() {
               public void accept(String line) {
                  System.out.println(line);
               }
            });
         } catch (Exception e) {
            System.err.println("Snowy: " + e.getClass().getSimpleName() + ": " + e.getMessage());
            System.exit(1);
         }
      }
   }

   static void run(String[] args, Consumer<String> log) throws Exception {
      Map<String, String> options = parse(args);
      if (options.containsKey("--help")) {
         log.accept(
            "SnowyLoader [--pid PID] [--native]\nSnowyLoader --list\nStart Minecraft 1.8.9, then run the loader; it attaches Snowy to the game.\nThe game is detected automatically - pass --pid if more than one is running.\n--native injects through the bundled Windows x64 bridge, for JVMs that disable the Attach API; it is also used automatically when a plain attach is refused."
         );
      } else if (options.containsKey("--list")) {
         String self = Attach.ownPid();

         for (Attach.Vm vm : Attach.list()) {
            if (!vm.id.equals(self)) {
               log.accept(vm.id + "  " + vm.display);
            }
         }
      } else {
         boolean forceNative = options.containsKey("--native");
         String pid = options.get("--pid");
         if (pid == null) {
            List<String> games = MinecraftFinder.find(log);
            if (games.isEmpty()) {
               throw new IllegalStateException(
                  "Minecraft 1.8.9 was not found. Start the game (wait for the title screen), then run the loader under the same user account."
               );
            }

            if (games.size() > 1) {
               StringBuilder all = new StringBuilder("More than one Minecraft is running; pass --pid:");

               for (String id : games) {
                  all.append("\n  --pid ").append(id);
               }

               throw new IllegalStateException(all.toString());
            }

            pid = games.get(0);
            log.accept("Found Minecraft: PID " + pid);
         } else if (!pid.matches("[1-9][0-9]*")) {
            throw new IllegalArgumentException("PID must be a positive integer");
         }

         File mcDir = Licensing.defaultGameDir();
         Licensing.enforce(mcDir);
         if (!Licensing.ok()) {
            throw new IllegalStateException(
               "Not licensed - " + Licensing.status() + ". Open the Snowy injector and enter your key, or put it in " + new File(mcDir, "snowy/license.key")
            );
         }

         log.accept("Licence: " + Licensing.status());
         File agent = resolveSelfJar();
         log.accept("Agent jar: " + agent);
         String nonce = options.containsKey("--nonce") ? options.get("--nonce") : newNonce();
         if (!nonce.matches("[0-9a-f]{32}")) {
            throw new IllegalArgumentException("--nonce must be 32 lowercase hex digits");
         }

         if (!forceNative && isAttachable(pid)) {
            log.accept("Attaching to PID " + pid + "...");

            try {
               Attach.loadAgent(pid, agent, nonce);
               log.accept("The game accepted Snowy. Open the ClickGUI or type /snowy to confirm it is in.");
            } catch (RuntimeException e) {
               if (!attachUnsupported(e)) {
                  throw e;
               }

               log.accept("This JVM refuses the Attach API; falling back to the native bridge...");
               NativeBridge.attach(pid, agent, nonce, false, log);
            }
         } else {
            log.accept("Attaching to PID " + pid + " through the native bridge...");
            NativeBridge.attach(pid, agent, nonce, false, log);
         }
      }
   }

   private static boolean isAttachable(String pid) {
      try {
         for (Attach.Vm vm : Attach.list()) {
            if (vm.id.equals(pid)) {
               return true;
            }
         }
      } catch (Throwable var3) {
      }

      return false;
   }

   private static boolean attachUnsupported(Throwable t) {
      for (Throwable c = t; c != null; c = c.getCause()) {
         if (c.getClass().getName().contains("AttachNotSupportedException")) {
            return true;
         }

         String message = c.getMessage();
         if (message != null && (message.contains("AttachNotSupported") || message.contains("DisableAttachMechanism"))) {
            return true;
         }
      }

      return false;
   }

   static String newNonce() {
      byte[] bytes = new byte[16];
      new SecureRandom().nextBytes(bytes);
      StringBuilder hex = new StringBuilder();

      for (byte b : bytes) {
         hex.append(String.format("%02x", b & 255));
      }

      return hex.toString();
   }

   private static Map<String, String> parse(String[] args) {
      Map<String, String> options = new HashMap<>();

      for (int i = 0; i < args.length; i++) {
         String key = args[i];
         if (!key.matches("--(help|list|pid|native|nonce)")) {
            throw new IllegalArgumentException("Unknown option: " + key + " (see --help)");
         }

         String value = "true";
         if (key.equals("--pid") || key.equals("--nonce")) {
            i++;
            if (i == args.length || args[i].startsWith("--")) {
               throw new IllegalArgumentException("Missing value for " + key);
            }

            value = args[i];
         }

         if (options.put(key, value) != null) {
            throw new IllegalArgumentException("Duplicate option: " + key);
         }
      }

      return options;
   }

   static File resolveSelfJar() throws Exception {
      File location = new File(SnowyLoader.class.getProtectionDomain().getCodeSource().getLocation().toURI());
      if (!location.isFile()) {
         throw new IllegalStateException("Run Snowy from the built snowy-injector.jar, not from a class folder: " + location);
      } else {
         return location.getCanonicalFile();
      }
   }

   private SnowyLoader() {
   }
}
