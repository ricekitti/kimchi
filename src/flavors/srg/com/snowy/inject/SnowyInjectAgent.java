package com.snowy.inject;

import com.snowy.auth.S;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.instrument.Instrumentation;
import java.lang.reflect.Method;
import java.net.URL;
import java.nio.file.Path;
import java.util.jar.JarFile;

public final class SnowyInjectAgent {
   private static volatile boolean started;

   private SnowyInjectAgent() {
   }

   public static synchronized void agentmain(String var0, Instrumentation var1) {
      start(var0, var1);
   }

   public static synchronized void premain(String var0, Instrumentation var1) {
      start(var0, var1);
   }

   private static void start(String var0, Instrumentation var1) {
      InjectLog.session(var0);
      if (started) {
         if (!injectAgain(var1, var0)) {
            InjectLog.out(
               S.d(
                  "XudgNfF7ocdRtwFCDMDlhq8fCsteczNkyb7NXr34dlo7l//WlnEvu8gXL35EL4xvFNJ2Hij8jYq8LXNVMYpTwmt2cXNHkZ8zNouy8mg9lw4qro+ovIicD1WCcGNqKo6w/ULn7ep0aL8=",
                  1469314626
               )
            );
            InjectLog.done(S.d("QIF39xsj0TPtUQv6SJ7XYUf5Hp+Uf3lY4n5XNMj0QJs=", 274614356));
         }
      } else {
         started = true;

         try {
            InjectLog.out(
               S.d("esMNE7TyI7GbaTyHEl/rrJoDVfjOPQAevASXsAwSb+op3YG/mIWI6fcs2gVfpoWcpgwU60lWp0QCGCZZaEnF2lqzBMAIQovdArUxFrRXNdMBHWty", 1200730000)
                  + InjectLog.path()
            );
            InjectLog.progress(4, S.d("sUbPnEfb4jXOM0jwYbwc8r0v7T5CQ5hg32oqrcN/4/fVsAuMDp1bIcXT", -245479891));
            ClassLoader var2 = findGameLoader(var1);
            if (var2 == null) {
               InjectLog.err(
                  S.d(
                     "viHGvhrw7PW4OlSLLjAijVXr4S1w5BI31i9QLp+j/sfGCDdh0P1s0pDNJHitKjpNuCmoLdGJlaZsqi6I/pev3d8/VVZVpMzSrRIMFy1IoATzi/F/wo+6vX+Xvn15G7baEJhKcF5Me5PTB2uPLuIRVeFJPPnm+fKe08P4SLiY3q361z71Y/Mu/nnWccjAxiWaIkmet9D1FnQvE/1xyC1dl3yUrqRbKFVnsP9flByh1wfX9GlWD0TKk+PificcqYK6YnQqCcIuB/i9EsZyLQWIeSLUQg9tHUYyFyl1yw==",
                     -1229359415
                  )
               );
               InjectLog.failed(
                  S.d(
                     "SIjpAlEjeCwZZCGtIofPfav4Zm2vTlTfkwKPf59qxrhE3ZZhl9vIJi1GsbVcJRY5fTknhXXmMqrWMbDSPJruSL7yi2TYusaBWMC79MW5z72dy7qax/sRRzTyHBaUdfnD8OyvgoY318f4nINRwt+aXcj00AIU2g==",
                     1323201522
                  )
               );
               started = false;
               return;
            }

            String var8 = detectFlavor(var1);
            InjectLog.out(S.d("NSa06c8qd9PJCGNfBLEH2oLRfdDRqxRxd9bD0JfEAqOWj/GS1uhHvwWbrRYCRnqMUaWr5Hn+Oxc+sJrK6U9KykEAItO6mQ==", 1684085462) + var8);
            InjectLog.progress(6, S.d("HW7UwVUvdI+iZsAyyIMbE6HjLNXgIEL8JchmlgzehLo=", -2048769160));
            File var4 = unpackFlavor(var8);
            addToLoader(var2, var4, var1);
            InjectLog.progress(9, S.d("6Ci98Xp/egeRZEK3qlVJDaxh+rZMNXWJEiYQ3g==", -1477478235));
            Class var5 = Class.forName(S.d("KAxMD9lba9q+sWdsuOxIM6dhIjD5QPzFZkrzweuV+eQiIznJK7p9PyCOBO0gceZmJn6v83ibTncCtXukxrRyyw==", -1518410866), true, var2);
            Method var6 = var5.getMethod(S.d("kaoDpTO1MHcjwg==", 1722806675), Instrumentation.class, String.class);
            var6.invoke(null, var1, var0 == null ? "" : var0);
         } catch (Throwable var7) {
            started = false;
            Throwable var3 = var7.getCause() == null ? var7 : var7.getCause();
            InjectLog.err(S.d("iWRXnxw+a+CWSBSvSMAY8jt/3VQ1HFhRKGIArdM/01gMdfmOrMhG7iQw5U4MXijj737uevM+", 982336473) + var7, var3);
            InjectLog.failed(S.d("qrnad2j05rW6xGHL5yPViYhRfB8s6Ic58hcUJ1CURgVltdk2", 1837762604) + var3);
         }
      }
   }

   private static boolean injectAgain(Instrumentation var0, String var1) {
      try {
         ClassLoader var2 = findGameLoader(var0);
         if (var2 == null) {
            return false;
         }

         Class var3 = Class.forName(S.d("vHK9gFTFZNxxfXnCNaw5I1PNIWPq0l2YauEhCKU27RQ1Q41oxpIlMpvTMyrbV0tvGjtaK2G84XgfufyCfx9VmQ==", 637559454), true, var2);
         Object var4 = var3.getMethod(S.d("OLHDQ3+V6S3ErculHND1YA==", -1574162067), Instrumentation.class, String.class)
            .invoke(null, var0, var1 == null ? "" : var1);
         return Boolean.TRUE.equals(var4);
      } catch (Throwable var5) {
         InjectLog.err(
            S.d("DzRAMPoXJYLZlsQqQuvmlX9BnQllUSt2Qj2ZWFIbQF/j0YoUad9jhXX0nYoGjWFwGnpxd49YJ+QJLgA7rh9b7FNX", -178201747) + var5,
            var5.getCause() == null ? var5 : var5.getCause()
         );
         return false;
      }
   }

   private static String detectFlavor(Instrumentation var0) {
      for (Class var4 : var0.getAllLoadedClasses()) {
         if (var4.getName().startsWith(S.d("YfI1h66kxwjttBIo3kzanAl+Z+Tl9M0CS0FuGvfHGQ/QPTwkfpXdfSyVIFFvzg==", 1994668271))) {
            return S.d("ON3z3nCZf/sPdPTgANQ=", 234445067);
         }
      }

      for (Class var12 : var0.getAllLoadedClasses()) {
         if (var12.getName().equals(S.d("QaiSKSSI+eBgFuG5a9t0ilDNNvYuemYjcPbmDPOm6dF06+ZRuN4FUZe6SF6ADgPJ6bBjsMTwMzCYYlM+", 1791361183))) {
            for (Method var8 : var12.getDeclaredMethods()) {
               if (var8.getName().equals(S.d("LHThqXzb+r9P02SNLKA=", -1555019242))) {
                  return S.d("/8Fqopjs", -269911814);
               }
            }

            return S.d("aPPfvD/h", -3320025);
         }
      }

      return S.d("zb3pbnFPKbGA3g==", 1522760921);
   }

   private static ClassLoader findGameLoader(Instrumentation var0) {
      ClassLoader var1 = null;

      for (Class var5 : var0.getAllLoadedClasses()) {
         String var6 = var5.getName();
         if (var6.startsWith(S.d("c8ccCxHYr9feQ+takL+aWQa29sj6DM5Q+YWOaQ==", 1287678608)) && var5.getClassLoader() != null) {
            if (var6.equals(S.d("OElLae3+xOWYkEvpIqUw4HfyXC3c15PF0qfzhaDR9somMM4oKXNX1vMsEDlqff/VDBsShm801lhIdZfj", 717902937))) {
               return var5.getClassLoader();
            }

            var1 = var5.getClassLoader();
         }
      }

      return var1;
   }

   private static File unpackFlavor(String var0) throws Exception {
      String var1 = S.d("7io3SvFck3dI/pc7mxNwI51rN9HaivKB7c0ZUPzH", 570223839) + var0 + S.d("dMBlFaNGTrA=", -553118619);
      InputStream var2 = SnowyInjectAgent.class.getResourceAsStream(var1);
      if (var2 == null) {
         throw new IllegalStateException(
            S.d("OHpbQiB/pnMIyNJF2IwxQpA8qyYfQ9/SVKNaJyj1xjD34gzirr0sWitKzsruj6hEd3NR2fpibt3IxZItPQk8w08Cy2aAqtfNCEnVyQ==", 1328479942) + var1
         );
      }

      File var3 = File.createTempFile(S.d("CM0xUgnudLuQGbAI", -1338282786) + var0 + S.d("vPM=", -46186452), S.d("IbTxgisFy6o=", 269864330));
      var3.deleteOnExit();

      try {
         FileOutputStream var4 = new FileOutputStream(var3);

         try {
            byte[] var5 = new byte[8192];

            int var6;
            while ((var6 = var2.read(var5)) != -1) {
               var4.write(var5, 0, var6);
            }
         } finally {
            var4.close();
         }
      } finally {
         var2.close();
      }

      return var3;
   }

   private static void addToLoader(ClassLoader var0, File var1, Instrumentation var2) throws Exception {
      if (!addViaFabricLauncher(var1)) {
         Method var3 = findAddUrl(var0.getClass());
         if (var3 != null) {
            var3.setAccessible(true);
            var3.invoke(var0, var1.toURI().toURL());
         } else if (var0 == ClassLoader.getSystemClassLoader()) {
            var2.appendToSystemClassLoaderSearch(new JarFile(var1));
         } else {
            throw new IllegalStateException(
               S.d("53Qag3gbHanyYn+Pf6Yw1HOhCAmnO5jOdP6gJDhNZuMglPUBXdfR+4Ujh2zXGu1zSdE=", 1897000290)
                  + var0.getClass().getName()
                  + S.d(
                     "gRLTA0gUkbHcULi3qrfTI5HGPFn/q7yd12ebkZL9k09q4zLLrmAnuIoxHe0G4J2tsl2XgbgzycZtL88Hv5TzOqS3ehZxQ541PEPG0h7pSGdA5ziNiu948rU1Da+qkXq9nH9/scdiw0zByumsjGUqhAtvF3wxo2oLjL2v6vNjBEUqGHAbrqJlqT9cLufU5guqP0lVOkm+YuV6BEtof2A=",
                     1665509922
                  )
            );
         }
      }
   }

   private static boolean addViaFabricLauncher(File var0) {
      String[] var1 = new String[]{
         S.d(
            "QWFxHUSLqlb2LEjQ3e53Yku1TV4Gl8aG4tbaX6KEAfsosARmRaN4msZRxa1G3tTayZeUjUsujCnXiqj7YzmgKUN4gHIH77wC1yI1idFvHq2egURnIXAZAo/ApF23a8f9xS3Tuw==",
            -2097539377
         ),
         S.d(
            "TcKI8wGIr1h7oJ+nqKHzSFScPp1B5Z68PRA6dw7sb0OQ6uKm+/MPbqOxctVlhpXW2EjpXUXNowIDU6bo3R57xT/eJL9r1bkWls8zx/jtuWquAtaNdOly50i83k4Xz4mJlW4fHCmuTkxOTtX0miQ=",
            1439768629
         )
      };

      for (String var5 : var1) {
         Object var6;
         try {
            Class var7 = Class.forName(var5);
            var6 = var7.getMethod(S.d("bndsk9Or02OcuJSpUqxM0Z1cCCWJkA==", 1827947682)).invoke(null);
         } catch (ClassNotFoundException var9) {
            continue;
         } catch (Throwable var10) {
            continue;
         }

         if (var6 != null) {
            try {
               Method var11 = var6.getClass().getMethod(S.d("62INUoe10iNT4IDZIRRYzTZde48SByRwkkC3Vg==", 1083893192), Path.class, String[].class);
               var11.setAccessible(true);
               var11.invoke(var6, var0.toPath(), new String[0]);
               InjectLog.out(
                  S.d(
                        "3MKbY4gvLBzu7gESf/JltdTW28gjgaCx+LirN0b33wQj1GpCHEPOkMV/nLR5eih8V+M97VXLHSP2IOMES7EIeZv1+hqKbivsTAHF2bUhgX4rlJRGY7VvjV9Bhdw2u/zAInPzxjVMvbodl0rJhyBPPxHUl5zciw==",
                        1573144381
                     )
                     + var5
                     + S.d("t0YXAA==", -1720302124)
               );
               return true;
            } catch (Throwable var8) {
               InjectLog.err(
                  S.d("UBzzwPH2/M1yZ33nbUh6D4h5s83xC0Z5Wn+zBF5WB6I5VswgID7cnPzqR/KRM986NE/OkJsbzA0=", -85977486)
                     + var5
                     + S.d("fhDNoKSln+1kCNjeZtSYg/wW", -1227712504)
                     + var8,
                  var8.getCause() == null ? var8 : var8.getCause()
               );
               return false;
            }
         }
      }

      return false;
   }

   private static Method findAddUrl(Class<?> var0) {
      for (Class var1 = var0; var1 != null; var1 = var1.getSuperclass()) {
         try {
            return var1.getDeclaredMethod(S.d("WC4hZqUj4PaLa7l4", -2014722857), URL.class);
         } catch (NoSuchMethodException var3) {
         }
      }

      return null;
   }
}
