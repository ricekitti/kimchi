package com.snowy.inject;

import java.io.File;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Consumer;

public final class SnowyLoader {
   private static final boolean COLOR = "1".equals(System.getenv("RICE_COLOR"));
   private static final String GOLD = "\u001b[38;2;243;190;92m";
   private static final String PINK = "\u001b[38;2;255;105;180m";
   private static final String GREEN = "\u001b[38;2;125;214;157m";
   private static final String RED = "\u001b[38;2;244;124;124m";
   private static final String DIM = "\u001b[38;2;150;154;162m";
   private static final String RESET = "\u001b[0m";

   private static String color(String value, String shade) {
      return COLOR ? shade + value + RESET : value;
   }

   private static String repeat(char character, int count) {
      StringBuilder result = new StringBuilder(count);
      for (int i = 0; i < count; i++) result.append(character);
      return result.toString();
   }

   public static void main(String[] args) {
      ConsoleView view = null;
      boolean failed = false;
      try {
         Map<String, String> options = parse(args);
         if (options.containsKey("--help") || options.containsKey("--list")) {
            System.out.println("Rice Injector | Minecraft 1.8.9\n");
            run(args, line -> System.out.println(line));
            return;
         }
         view = new ConsoleView();
         final ConsoleView display = view;
         Consumer<String> output = line -> display.note(line);
         view.status("Finding Minecraft...");
         view.progress(10);
         String nonce = options.containsKey("--nonce") ? options.get("--nonce") : newNonce();
         String[] effective = args;
         if (!options.containsKey("--nonce")) {
            effective = Arrays.copyOf(args, args.length + 2);
            effective[args.length] = "--nonce";
            effective[args.length + 1] = nonce;
         }
         InjectWatch watch = new InjectWatch(nonce);
         run(effective, output);
         view.status("Waiting for game confirmation...");
         view.progress(60);
         final int[] lastPercent = {-1};
         final String[] lastStep = {""};
         String result = watch.follow((fraction, step) -> {
            int percent = Math.max(0, Math.min(100, Math.round(fraction * 100)));
            if (!step.equals(lastStep[0]) || percent >= lastPercent[0] + 10) {
               display.progress(60 + percent * 35 / 100);
               display.detail(step);
               lastPercent[0] = percent;
               lastStep[0] = step;
            }
         });
         if (result == null) throw new IllegalStateException("No confirmation from the game. Check that Minecraft reached its title screen.");
         if (result.toLowerCase(Locale.ROOT).contains("already injected")) {
            throw new IllegalStateException("Rice is already injected into this Minecraft process.");
         }
         view.success();
      } catch (Exception e) {
         failed = true;
         if (view == null && COLOR) view = new ConsoleView();
         if (view == null) System.err.println("Rice could not connect: " + e.getMessage());
         else view.error(e.getMessage());
      } finally {
         if (view != null) view.close();
      }
      if (failed) System.exit(1);
   }

   private static final class ConsoleView {
      private static final String[] BANNER = {
         " ____  ___  ____  _____",
         "|  _ \\|_ _|/ ___|| ____|",
         "| |_) || || |    |  _|",
         "|  _ < | || |___ | |___",
         "|_| \\_\\___|\\____||_____|"
      };
      private final boolean animated = COLOR;
      private final int width = dimension("RICE_CONSOLE_WIDTH", 80);
      private final int height = dimension("RICE_CONSOLE_HEIGHT", 25);
      private final int top = Math.max(1, (this.height - 20) / 2 + 1);
      private int shownPercent;
      private String shownStatus = "";

      private static int dimension(String key, int fallback) {
         try { return Math.max(key.endsWith("HEIGHT") ? 20 : 40, Math.min(240, Integer.parseInt(System.getenv(key)))); }
         catch (RuntimeException invalid) { return fallback; }
      }

      ConsoleView() {
         if (!this.animated) {
            System.out.println("\n  R I C E  / INJECTOR\n  Minecraft 1.8.9\n");
            return;
         }
         System.out.print("\u001b[?25l\u001b[2J\u001b[H");
         for (int frame = 1; frame <= 8; frame++) {
            for (int line = 0; line < BANNER.length; line++) {
               int shade = Math.min(255, 30 + frame * 24 - line * 11);
               draw(this.top + line, BANNER[line], "\u001b[38;2;" + shade + ";" + Math.max(30, shade * 105 / 255) + ";" + Math.max(45, shade * 180 / 255) + "m");
            }
            sleep(18);
         }
         draw(this.top + 6, "M I N E C R A F T   1 . 8 . 9", DIM);
         progress(0);
      }

      private static void sleep(int milliseconds) {
         try { Thread.sleep(milliseconds); }
         catch (InterruptedException interrupted) { Thread.currentThread().interrupt(); }
      }

      private String center(String value) {
         return repeat(' ', Math.max(0, (this.width - value.length()) / 2)) + value;
      }

      private void draw(int row, String value, String shade) {
         System.out.print("\u001b[" + row + ";1H\u001b[2K" + shade + center(value) + RESET);
         System.out.flush();
      }

      void status(String value) {
         if (!this.animated) {
            System.out.println("  " + value);
            return;
         }
         if (value.equals(this.shownStatus)) return;
         this.shownStatus = value;
         for (int length = 1; length <= value.length(); length++) {
            draw(this.top + 10, value.substring(0, length), PINK);
            sleep(7);
         }
      }

      void progress(int percent) {
         percent = Math.max(0, Math.min(100, percent));
         if (!this.animated) {
            if (percent > this.shownPercent) System.out.println("  [" + repeat('#', percent / 5) + repeat('-', 20 - percent / 5) + "] " + percent + "%");
            this.shownPercent = percent;
            return;
         }
         int start = this.shownPercent;
         for (int frame = 1; frame <= 8; frame++) {
            int current = start + (percent - start) * frame / 8;
            int barWidth = Math.min(44, this.width - 12);
            int filled = current * barWidth / 100;
            String bar = "[" + repeat('=', filled) + repeat('-', barWidth - filled) + "] " + current + "%";
            draw(this.top + 13, bar, GREEN);
            sleep(12);
         }
         this.shownPercent = percent;
      }

      void detail(String value) {
         if (!this.animated) {
            System.out.println("  " + color("> ", GOLD) + value);
            return;
         }
         int limit = this.width - 4;
         String shortValue = value.length() > limit ? value.substring(0, limit - 3) + "..." : value;
         draw(this.top + 16, shortValue, DIM);
      }

      void note(String value) {
         if (value.startsWith("Found Minecraft:")) {
            status("Minecraft found");
            progress(30);
         } else if (value.startsWith("Connecting to PID")) {
            status("Connecting to Minecraft...");
            progress(45);
         } else if (value.startsWith("Native bridge could not connect")) {
            status("Trying another connection method...");
         }
         detail(value);
      }

      void success() {
         progress(100);
         status("Injected successfully");
         detail("Open Rice with your saved bind or /rice.");
         if (this.animated) {
            for (int seconds = 5; seconds >= 1; seconds--) {
               draw(this.top + 19, "Closing in " + seconds + "...", PINK);
               sleep(1000);
            }
            System.out.print("\u001b[2J\u001b[H");
         }
      }

      void error(String message) {
         if (this.animated) {
            draw(this.top + 10, message != null && message.contains("already injected") ? "Already injected" : "Injection failed", RED);
            detail(message == null ? "Unknown error" : message);
            for (int seconds = 5; seconds >= 1; seconds--) {
               draw(this.top + 19, "Closing in " + seconds + "...", PINK);
               sleep(1000);
            }
            System.out.print("\u001b[2J\u001b[H");
         } else {
            System.err.println("  " + color("COULD NOT CONNECT", RED));
            System.err.println("  " + message);
         }
      }

      void close() {
         if (this.animated) System.out.print("\u001b[?25h" + RESET + "\u001b[H");
         System.out.flush();
      }
   }

   static void run(String[] args, Consumer<String> log) throws Exception {
      Map<String, String> options = parse(args);
      if (options.containsKey("--help")) {
         log.accept(
            "  Usage\n" +
            "    Rice.exe                 Connect to Minecraft automatically\n" +
            "    Rice.exe --list          Show running Java processes\n" +
            "    Rice.exe --pid PID       Connect to a specific process\n" +
            "    Rice.exe --native        Use only the native bridge\n" +
            "    Rice.exe --help          Show this help\n\n" +
            "  Start Minecraft 1.8.9 and wait for its title screen before connecting."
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

         log.accept("Connecting to PID " + pid + " through the native bridge...");
         try {
            NativeBridge.attach(pid, agent, nonce, false, log);
         } catch (Exception nativeError) {
            if (forceNative || !isAttachable(pid)) throw nativeError;
            log.accept("Native bridge could not connect; trying JVM Attach...");
            Attach.loadAgent(pid, agent, nonce);
            log.accept("The game accepted Rice. Open the ClickGUI or type /rice to confirm it is in.");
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
