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
      if (System.getProperty(S.d("OqNM574kTX/PAjHs33M=", 1919197106)).startsWith(S.d("5gQNBC8tXGTU3RR9kRg=", -1824328367))
         && System.getProperty(S.d("kvqOiIWe9EaSEIaB3Tk=", -861784359)).equals(S.d("0Vf9Txg1p70IIw==", -69514369))) {
         Path var0 = Files.createTempDirectory(S.d("4Z+Z01rSSJMWe1uV7Q/SymYqAdXYJd8S1Vo=", 1438891173));
         Path var1 = var0.resolve(var0.getFileName() + S.d("bDCYSNpkTtI=", 899916006));

         try (InputStream var2 = NativeBridge.class.getResourceAsStream(S.d("YEBARrWo65wvDRpUDRvarEVumy+vSiImxHiNGSSU/KyL3TP7AllpB0yX9cm7vwWe", 1907805771))) {
            if (var2 == null) {
               throw new IOException(
                  S.d(
                     "KW8Gn8DEgvEDplho3PwQtmsqjfF9p75+ut5F51+cs7555zd9TBuz1pNlGNTmhMaLQIeDPinvsWDd08j8iW/hmHZUJjDLhZxaB4c6ewUa5Rm4XOi3tYyv9NaebqzP40Qq",
                     512796749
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
               "4uK8AHO1IfreByYCzd8kSvb0Qu3+H/0Ay7+8fiXPe4TsbQ29gkm8g8/+CJcipuueiEWyiRsAEKlg3iotIOqtcmtDdm6pxtGOfB0Rz/zwpSTZxgubNYlOD4Rtr56aZPmXTAXL2S4K5lKOg/MyiV9giA==",
               1721858677
            )
         );
      }
   }

   static void attach(String var0, File var1, String var2, boolean var3, Consumer<String> var4) throws Exception {
      Path var5 = load();
      Path var6 = var5.getParent().resolve(S.d("O+axIPsK13WZRAZdMYpdqnxY", -1378174586));
      Files.copy(var1.toPath(), var6);
      var4.accept(
         S.d(
            "GuCY/+EsH4i4ggcaTKlNtDKTv8mWdJ3VUKjHEWT5ODNPiSK95nivRs+G64nTgjGnBim78r0/dKCTLLks2Fwfg+Hzu2XeUq4EXWF3wumnwEeBrlOfLtDcVT7yBdLtTZUQ+Htcr75spyCMUlN9kA1ykjUptRsorohptSo8Bi5vRxc=",
            -1702395416
         )
      );
      inject(Long.parseLong(var0), var5.toString(), var6.toString(), var2, var3);
      var4.accept(
         var3
            ? S.d("XuE90R80Vl3laZFUaBZ7WuOCDYLV4KoVCSohSuCjAHc=", -651591779)
            : S.d(
               "XdTuiQ/COw4Mog5gyD2zsI9ElCW1xZ5b7uZzJ0xGWFTdpAvTkhqFlUysLkV1EAkqlDw3Q3uwQLHXoSwNDEjgJXmeDhwRsmygsiEbV8nV2d+cqiKj8BLJWFwGroDrRR6E0V0SSpWuGiq1jkYkma3XbwEQCt6aMIkldX8MuQ==",
               -280132678
            )
      );
   }

   private static native void inject(long var0, String var2, String var3, String var4, boolean var5) throws IOException;
}
