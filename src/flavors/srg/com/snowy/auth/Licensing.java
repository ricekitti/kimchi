package com.snowy.auth;

import java.awt.GraphicsEnvironment;
import java.io.File;
import java.util.Locale;
import javax.swing.JOptionPane;

public final class Licensing {
   private static volatile boolean licensed;
   private static volatile String status = S.d("sn1yMGtIo1pRPyBboN1gVgWuSK2TPbW8j0w=", -1178778746);
   private static volatile String user;

   private Licensing() {
   }

   public static synchronized void enforce(File var0) {
      if (!licensed) {
         String var1 = Hwid.get();
         File var2 = new File(var0, S.d("ig6Uklw+qa1u8w==", 963185470));
         File var3 = defaultGameDir();
         File var4 = sameDir(var3, var0) ? null : new File(var3, S.d("+BorC+qVETxhIA==", 2038507013));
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
                     "OJxlMwpN/YAKBCdGVAqsnTWyiTtQjdfLPc7mNS//OzZOgB9+IObpLNbs0hRyGOYBQ0i29MtMYoAkodCDIpXvaaUGZSSnUtdhWtAKvH8zo9Dfbrk3WedcWaw2GrhnO7Bpo4gM3tnx1yg=",
                     -409047786
                  );
               }
            } else {
               status = S.d(
                  "gQ4maH/TJ0hlTtFPVa69OOgQpvLlenlSoQNQFPXRWHI6yk5OdqROREBXkBYmLf3glEvqk3sSiu0aTYHKUCnoJtSHuRV7Lzt/uH1gEF79wiRHUNeOFYnAzMTvWx3yjw==",
                  2034696450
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
      status = S.d("aF6M/eX4CHcKmlgbfAIIqF468/D0GU2k", 1135225671)
         + var0.token.user
         + (var0.token.tier != null ? S.d("I9vYyA==", -135417787) + var0.token.tier + S.d("Ly0=", 809067032) : "");
   }

   private static void refreshLater(final File var0, final String var1, final String var2) {
      Thread var3 = new Thread(new Runnable() {
         @Override
         public void run() {
            Activation.activate(var0, var1, var2);
         }
      }, S.d("XmouSP6AtztJY7z6hcf64Ys/8RcVbz1ziGHzEYgYEjellrWj9fpbvvuT", 523207531));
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
      String var0 = System.getProperty(S.d("rgBD1Ywttady5UdY74E=", 548161708), "").toLowerCase(Locale.ROOT);
      String var1 = System.getProperty(S.d("4uddI6XB0XjcysF4VDiCrhCR", -1953658701), S.d("lck=", 105343955));
      if (var0.contains(S.d("TmNcBiEW", 872587481))) {
         String var2 = System.getenv(S.d("T0Hh8HlPKqlMSaeqkT8=", -2075360945));
         return new File(var2 != null ? var2 : var1, S.d("ma1SofPetBJ1+T61e6kICq2zpto=", 27892570));
      } else {
         return var0.contains(S.d("PpEqfWs7", -865720999))
            ? new File(var1, S.d("8eIIqTgKVHsJzWRUQoo+ZH6+1FJRM8rZZ6xC+KoHQdsExraeo+TusraYBSeh0b3MWr7nErJll1Bx36g6PzA8XOn+i1e4nDmXWEU=", -196800637))
            : new File(var1, S.d("VqEkGYZ0UkprrkQcWAJFqWIbFeI=", 144412727));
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

      File var2 = new File(var0, S.d("OQ7lAnTu/5WOYA==", 396250675));
      if (Activation.activate(var2, var1, Hwid.get()) != null) {
         enforce(var0);
      }

      return ok();
   }

   public static boolean activateInteractively(File var0) {
      if (!ok() && !GraphicsEnvironment.isHeadless() && System.getProperty(S.d("wAA2q554Clm4CIp5wNPUt+3LGbs=", -1088813033)) == null) {
         String var1 = Hwid.get();
         File var2 = new File(var0, S.d("zACiIChPUBnZLA==", -906763967));

         for (int var3 = 0; var3 < 3; var3++) {
            String var4 = JOptionPane.showInputDialog(
               null,
               S.d(
                     "c1IqUDzzRYcBsMyn0OgKXWsD5FzaLp0vTSWkt7qMVV/tyMf8ssukh1QUgBEu8kALb1uHtjXBlIjDiqHejtvFfFEQIIrrpSWBSrUzS1Ptr/nvCax7a1xhUFxP6/Jfoh39NY410zJ0dLUYulnFRIkLxheckpV8jsqVMQTmiMrrzzN2I+8nSSQHDnde6RY=",
                     1415779218
                  )
                  + var1
                  + S.d("3pQ=", -1573787429),
               S.d("MIPzM3Uh98SgMT3oyIuwxcCkAmdxgaQCpmUw+gkckR0=", 129256319),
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
                     "fsEClpQM3BsEaojdoD3JfNbiHX8f3LQ1KBAYMf0HFqWEnjfh6ptnc2E10qC9PvVdCVVP24PuHp0uPKtBCy3Qcn5k5PNGp5ZZOfOVQqbu1M2WK8PYrzvFKBipkQoG3cGx9cW8ABxPez2Kls1KyEcwLTej25jtYbEmI6EI8rqt5vXO3oaeGZ16KzR4qrex7r2cyhMoHkJtaKkJEZEBgpe4rrLxMJ3vjaUhG1KPR9CTu2Fiij3oZ2eqYm8UC3w=",
                     1115821153
                  ),
                  S.d("Pfc3r8LqFqBFPA==", 61517565),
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
