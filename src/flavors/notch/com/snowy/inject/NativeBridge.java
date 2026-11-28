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
      if (System.getProperty(S.d("+upjuYeIa/rJSR9ArGw=", -1338296155)).startsWith(S.d("Ydthk9LZ3ra5ZJ5R0Rk=", 602908467))
         && System.getProperty(S.d("+o7kYO+I4TWx3vhAF+M=", 473707391)).equals(S.d("lAV2rT6QA+z7Hg==", -811969151))) {
         Path var0 = Files.createTempDirectory(S.d("5XnPoqiRqEBWISri3lWXFeL3XnuSfc/bQbw=", 1213342340));
         Path var1 = var0.resolve(var0.getFileName() + S.d("KY0cVmqg+h8=", 1834510256));

         try (InputStream var2 = NativeBridge.class.getResourceAsStream(S.d("bNQ0TULHj55LcnaqkJbq/S2Z/6j51ZAityYpufcyk/EuQrLSBxXtLfaNnZgN7y25", -313073218))) {
            if (var2 == null) {
               throw new IOException(
                  S.d(
                     "loNFrj0O0s096ZXgmwZojbDubpe89a8Ety7gX3fjHNrcSsgYu6k5oYLoYqfsSkF29+N84mlK6x354goPM80qH1Ng3pg/xWL/21sHagyizEJptsq8r+zlBBFyKzv11jyy",
                     -1962690769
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
               "AimeMyHZNczWWAGVor/fZA3GHsQ4BV51xP/pgUve8swcdhWfSDM588bZOGeQgOTndjMOVswx+q5P+PgwQPQ0uYxRAcSs/wpi9CW89icoGs9346/dNGV8MwyUzzUqQnzyyNdp+Vt4Uj5Xa7o5srJCiw==",
               -970013752
            )
         );
      }
   }

   static void attach(String var0, File var1, String var2, boolean var3, Consumer<String> var4) throws Exception {
      Path var5 = load();
      Path var6 = var5.getParent().resolve(S.d("oPsD4Eb8Jm7V8zsjdFzuVJ/0", -1151431977));
      Files.copy(var1.toPath(), var6);
      var4.accept(
         S.d(
            "40ULWpLLRkBL+oySxywQucDNfw+YNguPVGaCw/KeBoQqnexTTMbBGMffZxugr8W4EqMA22ZfKggPSSoes3Om/o9nMTUViiPnVScjYojGIN3EEyOUCQBSNqUCy9v/lwHwbEiKyYwWfktzll8c/SgRiI3tDb7DaV/RTsuRv5TPS+4=",
            -1202836777
         )
      );
      inject(Long.parseLong(var0), var5.toString(), var6.toString(), var2, var3);
      var4.accept(
         var3
            ? S.d("31SUi5EGN/+Hpi32az34nKPXzLdLmb97A+M+f7R9/js=", -101127742)
            : S.d(
               "81KWtG2nKEg2++31WhE84e+bFlTKUyagi246/V9/zwVHKOwXouDzSwgu1nYRHu1st4ZdC0PYg7a9gJmygKjuVYMqBlu/marZbhCpUbUGkZwuSSHQNwoOZXtPDxZrtBBJQ8NyBE62+HU9SZBnCDZerODq+0f6zfc8D9neiw==",
               61784885
            )
      );
   }

   private static native void inject(long var0, String var2, String var3, String var4, boolean var5) throws IOException;
}
