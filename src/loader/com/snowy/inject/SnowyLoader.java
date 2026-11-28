package com.snowy.inject;

import java.io.File;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public final class SnowyLoader {
   public static void main(String[] args) {
      System.out.println("Rice Injector  |  Minecraft 1.8.9");
      System.out.println("--------------------------------");
      try {
         Map<String, String> options = parse(args);
         Consumer<String> output = line -> System.out.println(line);
         if (options.containsKey("--help") || options.containsKey("--list")) {
            run(args, output);
            return;
         }
         String nonce = options.containsKey("--nonce") ? options.get("--nonce") : newNonce();
         String[] effective = args;
         if (!options.containsKey("--nonce")) {
            effective = Arrays.copyOf(args, args.length + 2);
            effective[args.length] = "--nonce";
            effective[args.length + 1] = nonce;
         }
         InjectWatch watch = new InjectWatch(nonce);
         run(effective, output);
         final int[] lastPercent = {-1};
         final String[] lastStep = {""};
         String result = watch.follow((fraction, step) -> {
            int percent = Math.round(fraction * 100);
            if (!step.equals(lastStep[0]) || percent >= lastPercent[0] + 10) {
               System.out.println(String.format("[%3d%%] %s", percent, step));
               lastPercent[0] = percent;
               lastStep[0] = step;
            }
         });
         if (result == null) throw new IllegalStateException("No confirmation from the game. Check that Minecraft reached its title screen.");
         System.out.println("Rice is ready. Open it with your saved bind or /rice.");
      } catch (Exception e) {
         System.err.println("Rice could not connect: " + e.getMessage());
         System.exit(1);
      }
   }

   static void run(String[] args, Consumer<String> log) throws Exception {
      Map<String, String> options = parse(args);
      if (options.containsKey("--help")) {
         log.accept(
            "Rice injector [--pid PID] [--native]\nRice injector --list\nStart Minecraft 1.8.9, then run the loader to attach the client.\nThe game is detected automatically - pass --pid if more than one is running.\n--native uses the bundled Windows x64 bridge when the Attach API is unavailable.\nThis development build requires no license key."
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

         File agent = resolveSelfJar();
         String nonce = options.containsKey("--nonce") ? options.get("--nonce") : newNonce();
         if (!nonce.matches("[0-9a-f]{32}")) {
            throw new IllegalArgumentException("--nonce must be 32 lowercase hex digits");
         }

         if (!forceNative && isAttachable(pid)) {
            log.accept("Attaching to PID " + pid + "...");

            try {
               Attach.loadAgent(pid, agent, nonce);
               log.accept("The game accepted Rice. Open the ClickGUI or type /rice to confirm it is in.");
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
         throw new IllegalStateException("Run Rice from the built injector JAR, not from a class folder: " + location);
      } else {
         return location.getCanonicalFile();
      }
   }

   private SnowyLoader() {
   }
}
