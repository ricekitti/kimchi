package com.snowy.inject;

import com.snowy.auth.S;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.function.Consumer;

final class NativeBridge {
   private static boolean loaded;

   private static synchronized Path load() throws IOException {
      if (System.getProperty(S.d("EDCdbA7bMYB4jz+1lMQ=", -1807234050)).startsWith(S.d("Y6jpQ02EM1YedwTaxoM=", -616046724))
         && System.getProperty(S.d("XlRSh7U3Y9y7wigARYY=", -2073929218)).equals(S.d("dg4KVxbyP1mWuA==", -48002415))) {
         Path var0 = Files.createTempDirectory(S.d("QSXlStgLeMMruq9rwi/IKt27nR71MfJYg7k=", -1304113881));
         Path var1 = var0.resolve(var0.getFileName() + S.d("g571HC0UTN8=", 1595440563));

         try (InputStream var2 = NativeBridge.class.getResourceAsStream(S.d("88eCpooXC4ThnUNmk1MAtHYmull74OFnb9Zf/Ah0EloccAJh/m77M2bYWKWc4bsr", 2011463788))) {
            if (var2 == null) {
               throw new IOException(
                  S.d(
                     "ggE1q23Rla/YwV6SCwA7t9udVaD9L7VfkM9yVaCGVGPIZKRdwRrJKw0CcVJZP5sER+90LN5aqUBobzgAldGpviA9hqWp1AVN9iRXHVcn9HzR2SEtT9ROf/Vz3fAx+JTr",
                     1426267305
                  )
               );
            }

            Files.copy(var2, var1);
         }

         if (!loaded) {
            System.load(var1.toString());
            loaded = true;
         }

         return var1;
      } else {
         throw new IOException(
            S.d(
               "DUErC864RNhh+t5tUU7Kxdh1bmXyYqJyI6DqEUruKXqxwQux4rP7po8FLfUBTOIHJ9X0n5MI0w6uYsvrb4dABlJpzUMGv1puy6hJ338h2wS+jnFjs1T5nSLJoA0dwPxUZRwz7ooFZ8HuhzWjcrHQrA==",
               931905590
            )
         );
      }
   }

   static void attach(String var0, File var1, String var2, boolean var3, Consumer<String> var4) throws Exception {
      Path var5 = load();
      Path var6 = var5.getParent().resolve(S.d("lggk8vtKMtXAzxyC1CF5fSjv", 1620354962));
      Files.copy(var1.toPath(), var6);
      var4.accept(
         S.d(
            "RWVvH0VAaBW7/utvgYd83CRnMGCbH4ht/n4dOU1gb8b9O8UnypnYBPwmNYnl6H/l9rEEMae0CQVqQlvR3MbMPxoW8xkmZwIHMdImUqZyRXAOxE2zFGX1AsYBI9o5zx9h5xNHMiN+ZN7fF0bAkecRhoDw8h106GPkufXDLDNbW0o=",
            -1064712124
         )
      );
      inject(Long.parseLong(var0), var5.toString(), var6.toString(), var2, var3);
      var4.accept(
         var3
            ? S.d("9VsXqH7VN4nmSgZ/W1H44DRy/XBUexDaNyPVJYv6fwU=", 135873274)
            : S.d(
               "KhHimQfpN/CtTcv1hV8j+Xd25A3AeHTGB7PzuNgHZlKKmjqMIw5vMWpY60xGzTohDF1QeatVYxPj6Q8rMtXGNrDUuMp11zj2MZHjPAi/XiJH3FH35Ggpsl33RHgyUq8Yx6pUXYpfwFIWn/GpclPXB8LfTZdNb74qh70V/w==",
               1829165840
            )
      );
   }

   private static native void inject(long var0, String var2, String var3, String var4, boolean var5) throws IOException;
}
