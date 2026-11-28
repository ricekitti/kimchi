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
            vmClass = Class.forName(S.d("oxRoZCrSTVF66I1E1mVuKiXLztWkLeA/8pPRHFqpxj+g1nBF0K8VF+CunWKt8fYZP8SrJUAz9z/wSH5OwjlyYkGBWff6ig==", 1760257172));
         } catch (ClassNotFoundException var5) {
            File var1 = findToolsJar();
            if (var1 == null) {
               throw new IllegalStateException(
                  S.d(
                     "7cWuRpBUKG6im2BByNh6jbR/ECopVdrERgUT5LBHHlxFcmKHy9jJCaL3cCtmnsAMv3w27JzSv7rng0QX3DyE53kzUUlyt+4wZASbWF4ZyKnq9pmP6gt2LbbZmJJ77PUWtu3wIVg/rB+Xa0AU+n76VN/hoJMHf+9285G0H3KmNlRM3hKdYInQpHR1lbinBTfjBMLM7UdOvAeH4s5KmNX90FLlfGHy69/VImUAcebKDfECDhV5QwyW5BSov63DgQNfqsqjvqAcHPG7LpBlarcGV+cXz2wPdhI6TkKhm65vUQ0=",
                     -1452951186
                  )
               );
            }

            try {
               addToSystemClassLoader(var1);
               vmClass = Class.forName(S.d("AFYha6DZp0IA33kMzHaOSETHi927YfTpORBYxM53D+ZjW/yvzZRdXL791dnviIKVnTcIvVSoA/nhZ104fYZZAfSaF+56Bg==", -1070130391));
            } catch (Exception var4) {
               throw new IllegalStateException(
                  S.d("NVpI+LuQ2+p4pIc3T6VfLEUc6liHBzLWpDJp9+vqJ7ANSExGH7wXyJLI45oUVKFcMA/KcCbdtHqCgsmVnnasADRrJUjMYA==", -547216625)
                     + var1
                     + S.d("Y1M89w==", 932322020)
                     + var4
               );
            }
         }

         try {
            descriptorClass = Class.forName(
               S.d("zYhIl8GSXjvC/olkUKnAQCdWC2RoZR6BC6FU/jsh1UyM52+0xGGydE9MRShqUy8ndW7WcTrC8yC6wBi9o2OsWQ9ghJA2CeKI4KS7NVLK+aUyb00eyAAKs++A", -138762668)
            );
         } catch (ClassNotFoundException var3) {
            throw new IllegalStateException(S.d("0T9kCkUvu5D2xTLRLvhn7wKcb8ZlWouQSf6RaAoWNB4+s4E9t0lL2Mo6ihwO3011sRYj2Q==", -125497553) + var3);
         }
      }
   }

   static List<Attach.Vm> list() {
      ensureAvailable();

      try {
         Method var0 = vmClass.getMethod(S.d("fGeg7cPbEtA=", -1849994136));
         Method var1 = descriptorClass.getMethod(S.d("eHAtjQ==", -1913367608));
         Method var2 = descriptorClass.getMethod(S.d("iaGPnYW1cLIeBR8aGjq9rFt/zdYJBg==", -466611951));
         List var3 = (List)var0.invoke(null);
         ArrayList var4 = new ArrayList();

         for (Object var6 : var3) {
            var4.add(new Attach.Vm((String)var1.invoke(var6), (String)var2.invoke(var6)));
         }

         return var4;
      } catch (Exception var7) {
         throw new IllegalStateException(
            S.d("FibCXvvRlbfMhHGNNxc/2AfxJkWxYTmafPeWF4SlqNVePNCA55mFHxguKznGJ8fhop2YgNsWIJdChg==", -197365435) + unwrap(var7), var7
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
            Method var4 = vmClass.getMethod(S.d("Nsy4vvT2mH9tv8YN", -1010319670), String.class);
            Method var20 = vmClass.getMethod(S.d("wmyStJ59CVZoZCcP4H7hiEUu", -1105581657), String.class, String.class);
            Method var6 = vmClass.getMethod(S.d("eQaJUBOcPPWJkGEH", -324650114));
            var3 = var4.invoke(null, var0);
            var20.invoke(var3, var1.getPath(), var2);
            var6.invoke(var3);
            var3 = null;
            var14 = false;
            break label99;
         } catch (Exception var18) {
            Throwable var5 = var18 instanceof InvocationTargetException && var18.getCause() != null ? var18.getCause() : var18;
            if (!var5.getClass().getSimpleName().equals(S.d("3LqiFB3QkOGP2augeZpzBmq67owlVkB4CrrkhhvS0u4vRj41", -265264401))
               || !S.d("WlU=", 1998532624).equals(var5.getMessage())) {
               throw new IllegalStateException(S.d("lOQx/tR6nq96/10h9IOdE/ffz+igZPrX11D3JHwC", 1552491229) + unwrap(var18), var18);
            }

            var14 = false;
         } finally {
            if (var14) {
               if (var3 != null) {
                  try {
                     vmClass.getMethod(S.d("y/RvCaQPJeAz+IXu", -1141359612)).invoke(var3);
                  } catch (Exception var15) {
                  }
               }
            }
         }

         if (var3 != null) {
            try {
               vmClass.getMethod(S.d("3o+8N/Sr8PSY7wM3", -2017646824)).invoke(var3);
            } catch (Exception var16) {
            }
         }

         return;
      }

      if (var3 != null) {
         try {
            vmClass.getMethod(S.d("N04NaNzwlMwEjEIY", 1376885049)).invoke(var3);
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
      return var1.getClass().getSimpleName() + S.d("Yux3FA==", 420148734) + var1.getMessage();
   }

   private static File findToolsJar() {
      String var0 = System.getProperty(S.d("gcUxCz6RRDXFITiEUcxleTS/", 1807557618));
      if (var0 == null) {
         return null;
      }

      File var1 = new File(var0);
      File[] var2 = new File[]{
         new File(var1, S.d("g4DLKgUKBkUjkrGFsVvc5gexeDC/dBtP6a4=", -1940126745)),
         new File(var1.getParentFile(), S.d("ui/ZMdSwq2BGAnVeDg3OnSjKZqpjOmmyhck=", 1291086273))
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
         Method var2 = URLClassLoader.class.getDeclaredMethod(S.d("q49JKjp7tdonr4oP", -1640437668), URL.class);
         var2.setAccessible(true);
         var2.invoke(var1, var0.toURI().toURL());
      } else {
         throw new IllegalStateException(
            S.d(
               "2GUnJdkhldMROBX25f6Ros+V2/GMX9syeuTmT3yQ+46FgBINx+JXhkRrHSnUWimxitnU6BxBrMBvZonxF7i2d42r7b7GOcQDKsgWbVACdwc6ZJT6vHieGmNHFWKPDWnTaimgp+HICp02CIN9z6sKhOEONJXfIL+I9wELFy66bipo0oqITpTfvJ/mCI+Q3cWmjmtYQULECSXLYB0HmLDGtvDujP35y43eRrszucdq33Y6W3UrLLzlNXlhhwKueUGUJ9cWWCU3+es=",
               -1895507219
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
