package com.snowy.inject;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

final class MinecraftFinder {
   private MinecraftFinder() {
   }

   static List<String> find(Consumer<String> log) throws Exception {
      if (!System.getProperty("os.name", "").startsWith("Windows")) {
         throw new IllegalStateException("Automatic detection needs Windows; pass --pid on other systems.");
      }

      InputStream input = MinecraftFinder.class.getResourceAsStream("/find-minecraft.ps1");
      if (input == null) {
         throw new IOException("The loader was built without the game detector.");
      }

      String script;
      try {
         script = readAll(input);
      } finally {
         input.close();
      }

      String encoded = Base64.getEncoder().encodeToString(script.getBytes(StandardCharsets.UTF_16LE));
      String powershell = System.getenv("SystemRoot") + "\\System32\\WindowsPowerShell\\v1.0\\powershell.exe";
      Process process = new ProcessBuilder(powershell, "-NoProfile", "-NonInteractive", "-WindowStyle", "Hidden", "-EncodedCommand", encoded)
         .redirectErrorStream(true)
         .start();
      final ByteArrayOutputStream output = new ByteArrayOutputStream();
      final InputStream processOut = process.getInputStream();
      Thread reader = new Thread(new Runnable() {
         @Override
         public void run() {
            try {
               byte[] buffer = new byte[4096];

               int n;
               while ((n = processOut.read(buffer)) != -1) {
                  output.write(buffer, 0, n);
               }
            } catch (IOException var3) {
            }
         }
      }, "snowy-game-detection");
      reader.setDaemon(true);
      reader.start();

      try {
         if (!process.waitFor(20L, TimeUnit.SECONDS)) {
            throw new IOException("Game detection timed out; wait for the title screen and try again.");
         }

         reader.join(2000L);
         Set<String> pids = new LinkedHashSet<>();

         for (String line : new String(output.toByteArray(), StandardCharsets.UTF_8).split("\\R")) {
            if (line.matches("PID [1-9][0-9]*")) {
               pids.add(line.substring(4));
            } else if (line.startsWith("INFO ")) {
               log.accept(line.substring(5));
            }
         }

         return new ArrayList<>(pids);
      } finally {
         if (process.isAlive()) {
            process.destroyForcibly();
         }
      }
   }

   private static String readAll(InputStream input) throws IOException {
      ByteArrayOutputStream out = new ByteArrayOutputStream();
      byte[] buffer = new byte[4096];

      int n;
      while ((n = input.read(buffer)) != -1) {
         out.write(buffer, 0, n);
      }

      return new String(out.toByteArray(), StandardCharsets.UTF_8);
   }
}
