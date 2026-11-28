package com.snowy.inject;

import com.snowy.auth.S;
import java.io.File;
import java.lang.management.ManagementFactory;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.ArrayList;
import java.util.List;

final class Attach {
   private static Class<?> vmClass;
   private static Class<?> descriptorClass;

   private Attach() {
   }

   static synchronized void ensureAvailable() {
      if (vmClass == null) {
         try {
            vmClass = Class.forName(S.d("isXu7OFLhMJrfym65TjntbpVlJv68Rlzrmoi4odEFLvMmAsp6BhSb/zhpgoUuI1sEimm1aMKdeE3YKZklldowFSPFdmegw==", 1082409496));
         } catch (ClassNotFoundException var5) {
            File var1 = findToolsJar();
            if (var1 == null) {
               throw new IllegalStateException(
                  S.d(
                     "KnIT9RKO9usUrBrZI0HS+3/bt5739BzssQ7sc4IKGkPZCUPHppW117uEbmvHDPsMMCWgTIo86zx5dprH4Ev/3/NxVtUrXKlRzBqUyypdx0E7FZGpQAoH2rDpd1CAncEaHx0j6Lg51YPRtZ0yrngc5ebsFLlRyPpYEhoh6n+t3wgc2xoNNG0qOZiwkxvZcS2k+xGy7FAGFsPVyKchY+9p/frrfMrita5Ud5FS0cYyWQ9zofRdCE8P+Y0/oTtX0ZaKgcIiekVg/EhoVpKQy3co15uK8ROqetXEz5ctm/WT7is=",
                     -1564784823
                  )
               );
            }

            try {
               addToSystemClassLoader(var1);
               vmClass = Class.forName(S.d("mhtrv3V0TU18HxsfmQ9ItOYvevS7OGxLHovMerfUy2k1ZaLU161AQLF5LvCMeNh3zm4paCX9QiO4oVb2qRZkoAJsYWOt3Q==", -1907083988));
            } catch (Exception var4) {
               throw new IllegalStateException(
                  S.d("NPDgpBnYiWS62uE+NNUEmpaPKYZHv07BH7BwkxupGIJ2LcK/vL+7Gx4/vYf4kj41y0esv3A/OnO7cpNDPZFVhL0pZCkhig==", 855537151)
                     + var1
                     + S.d("M6o7YQ==", -501070226)
                     + var4
               );
            }
         }

         try {
            descriptorClass = Class.forName(
               S.d("eqB7WTYkggksIOZBKR/mCOIesWVuvnxd2Wi5YPG6vS2bK+qBiWdLiWZQitq2thkYJFEIWZLH+qH40Iv0axuF0AcmdzEwleL+immLcszsAhouyTkQxVf42gsM", 769525158)
            );
         } catch (ClassNotFoundException var3) {
            throw new IllegalStateException(S.d("hnt3fNCETvhxQ3i2BOVSJn/+BZS+aP0Tp0rtyA0jA1Z5su1CmspPxDzZf1nGPKBVPYNwPg==", 972929) + var3);
         }
      }
   }

   static List<Attach.Vm> list() {
      ensureAvailable();

      try {
         Method var0 = vmClass.getMethod(S.d("1sCmx4l8rVg=", 1083266225));
         Method var1 = descriptorClass.getMethod(S.d("9jc44w==", 514568103));
         Method var2 = descriptorClass.getMethod(S.d("esucDJzjU7pz+wEx2G3a6S8hffn2OQ==", -1470439453));
         List var3 = (List)var0.invoke(null);
         ArrayList var4 = new ArrayList();

         for (Object var6 : var3) {
            var4.add(new Attach.Vm((String)var1.invoke(var6), (String)var2.invoke(var6)));
         }

         return var4;
      } catch (Exception var7) {
         throw new IllegalStateException(
            S.d("t5AROwhdV1pvu0n05q/VcxZLGHiS0n+Hu6ozMAjMSUSCL1258Db5wziK96XYrrryxwNE/NfOyE9XdQ==", -1119006589) + unwrap(var7), var7
         );
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static void loadAgent(String var0, File var1, String var2) {
      ensureAvailable();
      Object var3 = null;
      boolean var14 = false /* VF: Semaphore variable */;

      label99: {
         try {
            var14 = true;
            Method var4 = vmClass.getMethod(S.d("EIx342dQyDa1ByOG", -242282375), String.class);
            Method var20 = vmClass.getMethod(S.d("Wm5OQiAENZG/L68UClkGSXsi", 1715105218), String.class, String.class);
            Method var6 = vmClass.getMethod(S.d("YFMq0rwBsbVx/FDe", 1918417304));
            var3 = var4.invoke(null, var0);
            var20.invoke(var3, var1.getPath(), var2);
            var6.invoke(var3);
            var3 = null;
            var14 = false;
            break label99;
         } catch (Exception var18) {
            Throwable var5 = var18 instanceof InvocationTargetException && var18.getCause() != null ? var18.getCause() : var18;
            if (!var5.getClass().getSimpleName().equals(S.d("F5akph6GrWtBdYgfUHfuTrgHs0ep+Z76N2FGWBAYY+F3gJ+Y", 654476393))
               || !S.d("Pig=", -1200348611).equals(var5.getMessage())) {
               throw new IllegalStateException(S.d("dwaveXGdR+jORRHbOEm5+DI8qBqzD2VFOpHOMlNB", 1585194409) + unwrap(var18), var18);
            }

            var14 = false;
         } finally {
            if (var14) {
               if (var3 != null) {
                  try {
                     vmClass.getMethod(S.d("0dDf77HxcwfVRx1h", -575100562)).invoke(var3);
                  } catch (Exception var15) {
                  }
               }
            }
         }

         if (var3 != null) {
            try {
               vmClass.getMethod(S.d("9D0yg7cVTaIUWhAn", 704227783)).invoke(var3);
            } catch (Exception var16) {
            }
         }

         return;
      }

      if (var3 != null) {
         try {
            vmClass.getMethod(S.d("Qq1AjCXGZ3U+2mUu", 1189383515)).invoke(var3);
         } catch (Exception var17) {
         }
      }
   }

   static String ownPid() {
      String var0 = ManagementFactory.getRuntimeMXBean().getName();
      int var1 = var0.indexOf(64);
      return var1 > 0 ? var0.substring(0, var1) : var0;
   }

   private static String unwrap(Exception var0) {
      Throwable var1 = var0 instanceof InvocationTargetException && var0.getCause() != null ? var0.getCause() : var0;
      return var1.getClass().getSimpleName() + S.d("8vTWow==", 2000507795) + var1.getMessage();
   }

   private static File findToolsJar() {
      String var0 = System.getProperty(S.d("siGMHUiUPWvpReFucRmXAcAF", 1470136844));
      if (var0 == null) {
         return null;
      }

      File var1 = new File(var0);
      File[] var2 = new File[]{
         new File(var1, S.d("mcmPFXumxuFao/DH26SPlk4eh0IYzPoeo+w=", -1819172951)),
         new File(var1.getParentFile(), S.d("KrePT2hLd+gJntFrU+XjB0O8Go3o9xWe4Wg=", -779283807))
      };

      for (File var6 : var2) {
         if (var6.isFile()) {
            return var6;
         }
      }

      return null;
   }

   private static void addToSystemClassLoader(File var0) throws Exception {
      ClassLoader var1 = ClassLoader.getSystemClassLoader();
      if (var1 instanceof URLClassLoader) {
         Method var2 = URLClassLoader.class.getDeclaredMethod(S.d("8QeB/CXhBOvwFhVG", 460182789), URL.class);
         var2.setAccessible(true);
         var2.invoke(var1, var0.toURI().toURL());
      } else {
         throw new IllegalStateException(
            S.d(
               "SRMYdavBS5vgCyxDY6Y+85PdzcbT4HWu+ERBUWazjoBykLtUc9pBkSHPdoAMTqDF2AcqDEOxvtiyqOicouYbI8bw/+cF9awD4fxvAsCkvdqLTbwEPOwfaTV0wQw9src7ZgcS/jFpZ+hp/DltH56zY9K8VVE+98AX2uqyg+mKt4YZvBN0Zrmv5yJViTAWiRKIfNyNOSF+cuPftHhFl/Ee/gmlJW+vlodQNcavQOMkyEytHv6IFHvyVBBhsjNCMcM7Z0YUOEp5Oo4=",
               346756370
            )
         );
      }
   }

   static final class Vm {
      final String id;
      final String display;

      Vm(String var1, String var2) {
         this.id = var1;
         this.display = var2;
      }
   }
}
