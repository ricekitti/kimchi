package com.snowy.auth;

import java.awt.GraphicsEnvironment;
import java.io.File;
import java.util.Locale;
import javax.swing.JOptionPane;

public final class Licensing {
   private static volatile boolean licensed;
   private static volatile String status = S.d("+wT6GovAMVzsLcKZrzTw5c9ZtHARf+At20s=", -1344755395);
   private static volatile String user;

   private Licensing() {
   }

   public static synchronized void enforce(File var0) {
      if (!licensed) {
         String var1 = Hwid.get();
         File var2 = new File(var0, S.d("uXRuhktxVvRnZA==", -233773170));
         File var3 = defaultGameDir();
         File var4 = sameDir(var3, var0) ? null : new File(var3, S.d("xO4gfLjv2U+wag==", 24331133));
         if (!tryLocal(var2, var1) && (var4 == null || !tryLocal(var4, var1))) {
            File var5 = var2;
            String var6 = Activation.licenseKey(var2);
            if (var6 == null && var4 != null) {
               var5 = var4;
               var6 = Activation.licenseKey(var4);
            }

            if (var6 != null) {
               Activation.Result var7 = Activation.activate(var5, var6, var1);
               if (var7 != null) {
                  accept(var7);
               } else {
                  status = S.d(
                     "fE8xjCM+yKw1PTsRiM4uzVVQ0GOwR/K8PYiPLEiUO8XxTXuYOW9ANNhmBpnCCYSHGVtkxGJhB2M7SeM1uVY1YvLNMvkzVwSTm011OhrtlC4oxUtYlD02fou1Ghm2eTJCUzqIJvC1mpM=",
                     1235320703
                  );
               }
            } else {
               status = S.d(
                  "nP4Gx1+2wQOCnCbo/QfOOG21VKqagWXA4edV6homnmKCYJ7GjXHnlzmdzttySQIZn/Igc/umVHDPb9wSviZactG28MjEG5bjooY8FXTKVBwnNzt+3ugxNDgWS+GRxA==",
                  1255933139
               );
            }
         }
      }
   }

   private static boolean tryLocal(File var0, String var1) {
      Activation.Result var2 = Activation.loadOfflineToken(var0, var1);
      if (var2 != null) {
         accept(var2);
         return true;
      }

      Activation.Result var3 = Activation.loadCache(var0, var1);
      if (var3 != null) {
         accept(var3);
         String var4 = Activation.licenseKey(var0);
         if (var4 != null) {
            refreshLater(var0, var4, var1);
         }

         return true;
      } else {
         return false;
      }
   }

   private static boolean sameDir(File var0, File var1) {
      try {
         return var0.getCanonicalFile().equals(var1.getCanonicalFile());
      } catch (Exception var3) {
         return var0.getAbsoluteFile().equals(var1.getAbsoluteFile());
      }
   }

   private static void accept(Activation.Result var0) {
      Vault.unlock(var0.contentKey);
      licensed = true;
      user = var0.token.user;
      status = S.d("SQiCLWVSv/AkgFioMO41vaq0prYH9yOi", 401391795)
         + var0.token.user
         + (var0.token.tier != null ? S.d("V+o89g==", 699621968) + var0.token.tier + S.d("PBs=", 1207056403) : "");
   }

   private static void refreshLater(final File var0, final String var1, final String var2) {
      Thread var3 = new Thread(new Runnable() {
         @Override
         public void run() {
            Activation.activate(var0, var1, var2);
         }
      }, S.d("7w6jifn8ayni3oydYjvMnQw6HhCHb8tBNfEPiXQvooUme8wSMv4RD0ts", 34823952));
      var3.setDaemon(true);
      var3.start();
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
      String var0 = System.getProperty(S.d("nSbwnVnJifTGbMwOAsc=", -538588024), "").toLowerCase(Locale.ROOT);
      String var1 = System.getProperty(S.d("6/G0/YgFT5wTKtuY3AzX1yB8", -1617334138), S.d("oMA=", 555859182));
      if (var0.contains(S.d("m6toZOxp", -1158676227))) {
         String var2 = System.getenv(S.d("Tmc1dheuiZt8ky0m714=", -1641067202));
         return new File(var2 != null ? var2 : var1, S.d("bAz95vhEd6IVFfrHmxLmdUUwhuo=", -1627798697));
      } else {
         return var0.contains(S.d("brbOChTp", -329937891))
            ? new File(var1, S.d("DOQL3ko9aX3PdHLyyahneF33aDP+x+DkkRQcxkHQ63xezZ03rTMnB1Or1WyUnzpqRUVpBJq/aXRaV4JU1LW4G3cQOUubYcO2NmY=", 392728087))
            : new File(var1, S.d("czfi5UwUizfV7Zeco9gOIWBDc9U=", -1266949580));
      }
   }

   public static String machineId() {
      return Hwid.get();
   }

   public static boolean activateWithKey(File var0, String var1) {
      if (var1 == null) {
         return ok();
      }

      var1 = var1.trim();
      if (var1.isEmpty()) {
         return ok();
      }

      File var2 = new File(var0, S.d("ZhLgYpOukw+yfA==", -1869105402));
      if (Activation.activate(var2, var1, Hwid.get()) != null) {
         enforce(var0);
      }

      return ok();
   }

   public static boolean activateInteractively(File var0) {
      if (!ok() && !GraphicsEnvironment.isHeadless() && System.getProperty(S.d("ibvzC9tXBIZcwJqQoVcLLm0GnpY=", 581713653)) == null) {
         String var1 = Hwid.get();
         File var2 = new File(var0, S.d("4q/39IJi9AQvgQ==", 184286708));

         for (int var3 = 0; var3 < 3; var3++) {
            String var4 = JOptionPane.showInputDialog(
               null,
               S.d(
                     "DEBIn0njjKxHIlLB5YGIdsHD/pwV3yMI6rVP+y6rsAwT0Qt0ARqab+QAR6On/Jax0q6AUyseFMGAKCbMpg0GxHUekI0sJ+VYA0GqHPwmClP0uvUmGbtdFxeBOR+Y4wXdN82SqFNuiEAr9HYQlK2WcuJBXCgpNZqLmSkwF0PcyewMOg7SqZaiDaRfNJ0=",
                     -543997251
                  )
                  + var1
                  + S.d("n3A=", -1117631402),
               S.d("4bg6ycwg0CUBMMV1fUFCQfsnvc/4yeT/FP1YyWaId7M=", 611503224),
               -1
            );
            if (var4 == null) {
               break;
            }

            var4 = var4.trim();
            if (!var4.isEmpty()) {
               if (Activation.activate(var2, var4, var1) != null) {
                  enforce(var0);
                  return ok();
               }

               JOptionPane.showMessageDialog(
                  null,
                  S.d(
                     "xghN3V+R5wf1ZIToqLbySUJVOVMkV8XE7ypc7lK1glm4jBvxfmGT1+zt6ZfUNo/lr1ihViS7vXhZhK6JSEdgVEVaVoF4iJsrjfMXJTXimSh7MBI8MoB8wxkbJUu4eQZZHM9XcyRL0Qw9sXGdJRe0OHx5bUa4IYvfpF1C7H+aqtOCvuqGG1WH2uzPaOVIYHEAXlMPAVFKXnU020X6fn1XBBT6Y9WN18Osyg3mGTJTlh+Q9aD+/I2aIgIn74Q=",
                     1479850207
                  ),
                  S.d("wbRnYdIWExAfUw==", 608330022),
                  0
               );
            }
         }

         return ok();
      } else {
         return ok();
      }
   }
}
