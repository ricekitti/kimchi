package com.snowy.auth;

import java.awt.GraphicsEnvironment;
import java.io.File;
import java.util.Locale;
import javax.swing.JOptionPane;

public final class Licensing {
   private static volatile boolean licensed;
   private static volatile String status = S.d("uFjKaaCkTG6iUC+P6fq7xxb7L6VVJOzvlBE=", -1701259946);
   private static volatile String user;

   private Licensing() {
   }

   public static synchronized void enforce(File var0) {
      if (!licensed) {
         String var1 = Hwid.get();
         File var2 = new File(var0, S.d("TDBDm0tfyUoazw==", -15167165));
         File var3 = defaultGameDir();
         File var4 = sameDir(var3, var0) ? null : new File(var3, S.d("X/Sth9o8syKcSA==", -1268810241));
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
                     "h9lhU0hEfzDPTInWdzgXIMscwFJCBiO0vRasRViAQVK8zktxNUiTwg7uu3JISesX8faRJOsqR2IyDQE3BEKGZ0WwBOs/gJZgXx49wGp/i192g9yNmyqBWXCtCAGJldIYClg+BU39R2k=",
                     -803610431
                  );
               }
            } else {
               status = S.d(
                  "XCiWTUqrmXAzdhYb5/3Ez7jIH4YZmx7nWWXn8KOOh7OoCl+SlMiCEKz7DlF47MAaxryNIaCjARINATn6zgiYd80MlYN82Tsd4IWNn8i1zIbj3PqJd9GXorkoHjjdiw==", 461247512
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
      status = S.d("NVBm1xSX/nvI8CsU+Vp9LWJa8AtaeVk7", 1885171303)
         + var0.token.user
         + (var0.token.tier != null ? S.d("km0ilQ==", -305752837) + var0.token.tier + S.d("xE0=", 1879957471) : "");
   }

   private static void refreshLater(final File var0, final String var1, final String var2) {
      Thread var3 = new Thread(new Runnable() {
         @Override
         public void run() {
            Activation.activate(var0, var1, var2);
         }
      }, S.d("KVuHtlHKALnQPjEKiO/Pje8iWxtRfV3qtugxQQ3eUELAnvujDay6VZJm", -1713218386));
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
      String var0 = System.getProperty(S.d("SfrHACFLdlrpgv8b4NU=", -410207902), "").toLowerCase(Locale.ROOT);
      String var1 = System.getProperty(S.d("zpVr49LnHuMTDaSEiqmSoXRU", -32989663), S.d("8rw=", 725608549));
      if (var0.contains(S.d("ZghXmCLD", -1372171480))) {
         String var2 = System.getenv(S.d("b0lrcmOlxX+FpewG2RM=", -697941147));
         return new File(var2 != null ? var2 : var1, S.d("gDn8zgLcDtZRxdk9Vdsyg2WxJnk=", 409691367));
      } else {
         return var0.contains(S.d("Vtgp8Q7O", -1866845804))
            ? new File(var1, S.d("w4X4RUOSHK11CzQEt9Jaj+ZwhxQROYlrR7wvU419XdrE/1pNf4WxbBFh7evL6kWVujiP1PgYMl5i6ZVdKCDngA/y4ZTP5p1zB1Y=", 1562414655))
            : new File(var1, S.d("E0jqHbycQyW2kVa8WhlujQ9Zf9U=", 1653657901));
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

      File var2 = new File(var0, S.d("Iqjyz4im8myNzw==", -316315396));
      if (Activation.activate(var2, var1, Hwid.get()) != null) {
         enforce(var0);
      }

      return ok();
   }

   public static boolean activateInteractively(File var0) {
      if (!ok() && !GraphicsEnvironment.isHeadless() && System.getProperty(S.d("iNfIEEvUHHDJYkpsmJrpuqkjINM=", -262385225)) == null) {
         String var1 = Hwid.get();
         File var2 = new File(var0, S.d("QcBQRnCWtqSquA==", -1094469676));

         for (int var3 = 0; var3 < 3; var3++) {
            String var4 = JOptionPane.showInputDialog(
               null,
               S.d(
                     "JwPcYbfY817TuKsphaiBMuRqffTVZdD1JhX0Zo8p51Z8aNFdQ++p5hxkD7PY0Dtezq4nWWNbovCv9V3RDMfK7voDXLcMz6+LpnZuL/qoJnkTS8C5vVToMEcpd4j7gkmJoxzNcUKsf/AcePMjDHdW8VNo3qLsCvA6Uky7JkFpSEvcnosm+t3GeFV8QC0=",
                     642080648
                  )
                  + var1
                  + S.d("5qI=", 864592505),
               S.d("CmS1nWMG04t614t9Jq1/hrqgy5YcWixrp+XzMyYgyeg=", -1824030656),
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
                     "Q7QA9yhG425eX6C77FfF9udBCRW/y7QJLQIYGTBjsU14s70s+mbc39WOonVC1frA8RQdy3haNt2agRb0yK/nbh4zsmmM/bOB5rI5Wnmcagnk+P3dkj/YISgeSxlWnA3VXXqf02SenOBq5hFvx/3SmLlqRkyLXjX9N7hMANsrq2d466pWuQAvMqavrOy+v5IQGHCjxaj8KqycdyhIaIn2mlX0nI3O8udVGkoQMaz2kj/CXGdstAbmBBj+YbQ=",
                     2037583430
                  ),
                  S.d("xHfILbT5mbZkmQ==", -1395938281),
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
