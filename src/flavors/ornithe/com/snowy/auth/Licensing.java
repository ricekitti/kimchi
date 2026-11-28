package com.snowy.auth;

import java.awt.GraphicsEnvironment;
import java.io.File;
import java.util.Locale;
import javax.swing.JOptionPane;

public final class Licensing {
   private static volatile boolean licensed;
   private static volatile String status = S.d("/bPpPq6IxM9IPhpfBrwCGJKEHmVt10xWxa4=", -1003633838);
   private static volatile String user;

   private Licensing() {
   }

   public static synchronized void enforce(File var0) {
      if (!licensed) {
         String var1 = Hwid.get();
         File var2 = new File(var0, S.d("sFeMy1uyInqjSA==", -992816510));
         File var3 = defaultGameDir();
         File var4 = sameDir(var3, var0) ? null : new File(var3, S.d("0QRP5kiYHGmEBg==", -1686697725));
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
                     "ZiMthHkhxxVzSlIUuIngvyu3N9EZc3HKesvckjYak5ou0As/p3xGKwJkSQe2t0wA3FSghMmdkjqTFHFNIQIcj7nXHJzuaSMT7ziYPz/6+PmvgmyA8U81YwV1VVjBGKSV6YwsvJUe94w=",
                     -1158942298
                  );
               }
            } else {
               status = S.d(
                  "8zmYP6HuUmElUlFmy42Hrgrso1rXabS9mduC7RjjUZpbKfkatnsbhwy61bFgYNhFnzLsk3rUeCGSRGDY4dRaj50tVCvnTAy45Dbbu+bYuDLJcEbQLL1o8+0+CaBeUg==", 645517467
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
      status = S.d("3OFeBEvHJIZV3+Kzf4+wBRQOg/BpS+rt", 1405975061)
         + var0.token.user
         + (var0.token.tier != null ? S.d("sBwRbA==", -522470) + var0.token.tier + S.d("2X4=", -1238451378) : "");
   }

   private static void refreshLater(final File var0, final String var1, final String var2) {
      Thread var3 = new Thread(new Runnable() {
         @Override
         public void run() {
            Activation.activate(var0, var1, var2);
         }
      }, S.d("9NiufKpDfkvvr2NVmfhuDGKVu+s4r7S8TgEdT+GdhDyF1bMR3FXYPz4W", -697131470));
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
      String var0 = System.getProperty(S.d("Htq3EvOSo/fGnidx+2Q=", 59451940), "").toLowerCase(Locale.ROOT);
      String var1 = System.getProperty(S.d("mWLR/k8pIck9hsvyaFvhq2wB", 1572067329), S.d("v24=", 914910480));
      if (var0.contains(S.d("PKVvcBuI", 2006958565))) {
         String var2 = System.getenv(S.d("POJEy2mt1wxkuJ93RR8=", -1998032826));
         return new File(var2 != null ? var2 : var1, S.d("GR1RqIiadQeubsMeE2/UBxwOBCA=", 1575917013));
      } else {
         return var0.contains(S.d("TfdEYcUG", 697861434))
            ? new File(var1, S.d("TQ+lXhcB08EGdjF/uQCI4c3v+BDtfjwFzFI/7iReHS/h8KytLzZdRO9bUt5FMsqC5xPUnK3w9euyHeXEGPw/nmODrGvzbw43B18=", -1967619866))
            : new File(var1, S.d("AbZ67Ty3Qag1NnwETX1dxJaHyzo=", -1350787705));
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

      File var2 = new File(var0, S.d("9jtgKcItKVmF1w==", 1639384238));
      if (Activation.activate(var2, var1, Hwid.get()) != null) {
         enforce(var0);
      }

      return ok();
   }

   public static boolean activateInteractively(File var0) {
      if (!ok() && !GraphicsEnvironment.isHeadless() && System.getProperty(S.d("2eMLeHt7tSpvxy1O/NPg1OJGMdI=", 601044808)) == null) {
         String var1 = Hwid.get();
         File var2 = new File(var0, S.d("Igx2R8A1Sd1zuw==", 368038550));

         for (int var3 = 0; var3 < 3; var3++) {
            String var4 = JOptionPane.showInputDialog(
               null,
               S.d(
                     "22fadguYloVSQVQ3jtzYHSXz8fzD/Umiwl46cagcyWA87miU24gfvC2YwycohNEAZK2qJ1wp/s6wy/LU4M+QcDaQFYzToV0wdhvcEgLWXvsKTyvWICa5BUhXYDdHd6FO25uEg0bgr+/W8+lhj6p70lBcon06qsps7r/nNI2peNKr5ZiqMESe3G0dJvQ=",
                     1971921258
                  )
                  + var1
                  + S.d("KWk=", -767169700),
               S.d("9vjIgDu/7D4YxoW4JfFkoxjo0+8ZTpSCCoOMRu2YjG8=", 549185670),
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
                     "4GKarDzapvLE/oBmrmDAgSdI3ya/8c9cRRr9rBpRfoNCJiewFsyQp9r/9uLh4InmCvT5AH8MXrnL3n4Nnzr8jb8j3AQDecUNy5Oc0i0vTfG4oHysoYUWJCrAT/BsA6Gfp+FsnEQkUd4y5zEjfaJpodeONhXuQxNwYeYqPVMbrSE5AONsZwb+cvttvBW7wDxcPDaNUS6fKjvPs8VJNkpdiMZfxfEejLBLoV3nSTDg6Atgbp+ec3XILn8zHNI=",
                     688310875
                  ),
                  S.d("aHT7zZbfs3NrfQ==", 978653490),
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
