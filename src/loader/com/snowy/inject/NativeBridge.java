package com.snowy.inject;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.function.Consumer;

final class NativeBridge {
   private static boolean loaded;

   private static synchronized Path load() throws IOException {
      if (System.getProperty("os.name").startsWith("Windows") && System.getProperty("os.arch").equals("amd64")) {
         Path directory = Files.createTempDirectory("snowy-bridge-");
         Path library = directory.resolve(directory.getFileName() + ".dll");

         try (InputStream input = NativeBridge.class.getResourceAsStream("/native/snowy-bridge.dll")) {
            if (input == null) {
               throw new IOException("This loader was built without the native bridge.");
            }

            Files.copy(input, library);
         }

         if (!loaded) {
            System.load(library.toString());
            loaded = true;
         }

         return library;
      } else {
         throw new IOException("Native attachment requires Windows x64 and a 64-bit JDK.");
      }
   }

   static void attach(String pid, File jar, String nonce, boolean status, Consumer<String> log) throws Exception {
      Path library = load();
      Path snapshot = library.getParent().resolve("snowy.jar");
      Files.copy(jar.toPath(), snapshot);
      log.accept("JVM attachment is disabled; loading through the native bridge...");
      inject(Long.parseLong(pid), library.toString(), snapshot.toString(), nonce, status);
      log.accept(status ? "Kimchi is ready." : "JVM accepted the agent. Check the game log for startup status.");
   }

   private static native void inject(long var0, String var2, String var3, String var4, boolean var5) throws IOException;
}
