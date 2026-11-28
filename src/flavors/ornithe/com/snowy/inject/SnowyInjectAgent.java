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
                  "UVMhXOrlF5rO0nUoT+NcTPamcBG4Zw76UBATL6mSNtbwBvr8RQAE1CjszkQd1NaNODtqSv/QLcJtyTPZ1afuf8Mtz5WAgQ1+JGKGhUhyM5mnui2glCNukYUKWs3FG47MEGXo8IDX",
                  1069772041
               )
            );
            InjectLog.done(S.d("D5Hx1iIjdzVAPB9ADwN3cHWz1sYy4MQ/5kALGkXbIcA=", 593907769));
         }
      } else {
         started = true;

         try {
            InjectLog.out(
               S.d("Zrxmf7yRinwBUdD2rGH84RukSqAJUFFImSEqnBeHdY7Oas7Pwaq4pcxQIuFGufxY707O1lXY/vy2zgwxNrZgqEddsdF+6qt8cpzvI9TI4NOpNQ==", -120898041)
                  + InjectLog.path()
            );
            InjectLog.progress(4, S.d("+rubKCqZiMdhMHYb6V3lMDTnWbNWxTHFaTWu1FxEZF/CQi19tMsTbA==", 457949627));
            ClassLoader var2 = findGameLoader(var1);
            if (var2 == null) {
               InjectLog.err(
                  S.d(
                     "vGUa1+4ypVQfCfpsaAfIc+2Yzto0z2kajrdGCJe5s19Zk4AvJbxewGqZGep1iC0RHTSqkCvb/uNg/lcffy595fVuRsnF0ML1BONW6IOgvpPVI8/RKdj+nU6prxsHdUwcjmpP0G5H/4oTLoU4ORPXV2KmVVe/bUcJuigUNaTeYyKURgdpMor4UJuflBBy6bvGjMsrFHM6TaUvHTs27wTtpu2YCw5c7xm1CpPS9Syp+6h4lGHWNOAKICd+gTBbNHI0enuM+V+HXNgh1lBiHHiosSbTQTsywYdl/LU=",
                     -1023504975
                  )
               );
               InjectLog.failed(
                  S.d(
                     "v0ZphgdWGIH2sDMRNutLIRN1wHeNWrHkZgQw0uYiG/WnLelmqC/jjRSocm3AvaCDIsUoqPwnzulVPUai+s0DF0KcV04P3ELc8G5/mRxs5oKva9PhRVPTfWnzfium1upCIskRwcJ1FwvJFt+zBWNaJs4JTvN61Q==",
                     -1102348952
                  )
               );
               started = false;
               return;
            }

            String var8 = detectFlavor(var1);
            InjectLog.out(S.d("8WHRS0XU22W6NDhUda9NnIZvr5CvnIxGiQuj81qKrSfDhyjUASP+bTc3qvixZE+GPEtsKSc69VVec9vP0sPQnPHj4lA=", 1876448737) + var8);
            InjectLog.progress(6, S.d("e1MdefVhKD2ewpYQ+la4yEnlb9IuhnY8IrsXGUNLYTE=", -129733899));
            File var4 = unpackFlavor(var8);
            addToLoader(var2, var4, var1);
            InjectLog.progress(9, S.d("oVSmlBFUo4PaQqfKwCYfHR//R9PlA8pBnYE=", -1835100999));
            Class var5 = Class.forName(S.d("fSJVxT4fcBQ6ZbKwZCsLc71wtROVTl+rK9ELdINixlyGmSaevRoGLIuHCflUasHncj5Q6KHKCzlG7fvU1esUyA==", 1516297088), true, var2);
            Method var6 = var5.getMethod(S.d("nqj9hG4j2A1nvA==", 2115519802), Instrumentation.class, String.class);
            var6.invoke(null, var1, var0 == null ? "" : var0);
         } catch (Throwable var7) {
            started = false;
            Throwable var3 = var7.getCause() == null ? var7 : var7.getCause();
            InjectLog.err(S.d("3307aiP0ijhaU3dK+zZKOVHIfeFjwxBSbaGTWoTScuxUStZyc4X68EZJlaGXtiAS9TZ0hA==", 625666230) + var7, var3);
            InjectLog.failed(S.d("v1xrYhzyyP+0dv1pSTSGf12n7pnqzm8VWBYZEoeB79DbNoQ1", -1375578487) + var3);
         }
      }
   }

   private static boolean injectAgain(Instrumentation var0, String var1) {
      try {
         ClassLoader var2 = findGameLoader(var0);
         if (var2 == null) {
            return false;
         }

         Class var3 = Class.forName(S.d("DMqsrGpu3GRHIQ39jQYVEd8x/RCEeVa/n2h0Im5rLV/GQvfUXEBS+l1vA9milFAvi4+sJuR3JgTQ5MMIV3FN0Q==", 508237812), true, var2);
         Object var4 = var3.getMethod(S.d("dbO9pzIETcQ+wmlT5UbGSg==", 724414589), Instrumentation.class, String.class)
            .invoke(null, var0, var1 == null ? "" : var1);
         return Boolean.TRUE.equals(var4);
      } catch (Throwable var5) {
         InjectLog.err(
            S.d("L0Jl+tQnoUu0uFoC6cVhvUmbzvEG28C12yGuFjGVCPjugKwdYMTaKv9UZAr4dGzvqMTL+jlgyIRS3FisAG5iBw==", -2063307039) + var5,
            var5.getCause() == null ? var5 : var5.getCause()
         );
         return false;
      }
   }

   private static String detectFlavor(Instrumentation var0) {
      for (Class var4 : var0.getAllLoadedClasses()) {
         if (var4.getName().startsWith(S.d("l/8iXqpkRoW4cpae3jAyunAL7v7Zv60b4liCHhwdfYnJgAnNkJP9lyfZMK5Xhw==", 1272502387))) {
            return S.d("c6ijKbKobfRW3FQ75Vg=", 51574352);
         }
      }

      for (Class var12 : var0.getAllLoadedClasses()) {
         if (var12.getName().equals(S.d("QfgadiODCoGPmRdo3xOU7us3OCxyx/7Mj7UjRy/9GCI8DKTwWNUeZUPRM277UzsSGEAayIMQ4aQl1PB4", -970946698))) {
            for (Method var8 : var12.getDeclaredMethods()) {
               if (var8.getName().equals(S.d("Qgvcs0k3jNEJtV1JBh0=", -810014360))) {
                  return S.d("YPCdwE41", 195496763);
               }
            }

            return S.d("sP/S2q0U", 2035831404);
         }
      }

      return S.d("F+VsrTjrFtxn/g==", 805350785);
   }

   private static ClassLoader findGameLoader(Instrumentation var0) {
      ClassLoader var1 = null;

      for (Class var5 : var0.getAllLoadedClasses()) {
         String var6 = var5.getName();
         if (var6.startsWith(S.d("4Lpk98nEfej8G5k6YXdJXhOqT1QHZYqnDUO+9w==", -1227805802)) && var5.getClassLoader() != null) {
            if (var6.equals(S.d("RWIdn4RKuRhJgSeqayTzMlpGLcZz6f9M+Nzdr+oqpUVs2YBya6opoSYwH65/iIL3HU0i94YLxm8EKbkc", 1250961880))) {
               return var5.getClassLoader();
            }

            var1 = var5.getClassLoader();
         }
      }

      return var1;
   }

   private static File unpackFlavor(String var0) throws Exception {
      String var1 = S.d("OLMNETpKvGGTt2cwd8VTfYq7jly5DHTb0M+OVs4t", -596209186) + var0 + S.d("Ar4Tv/caM9A=", -817332253);
      InputStream var2 = SnowyInjectAgent.class.getResourceAsStream(var1);
      if (var2 == null) {
         throw new IllegalStateException(
            S.d("ZBaXQtj+dhWZMYAOCEU8ZfN2h8/mRrZLvge7fvVlcUMwbpPDMtklvPPX2uBqJizuy1zN0ejjfGdU/dt2VX8kFCmzNshrhVEavahLxQ==", -1497399127) + var1
         );
      }

      File var3 = File.createTempFile(S.d("503JMgFh5tiuU3p+", -2055290756) + var0 + S.d("VXs=", 167393456), S.d("gsTeNv2bKas=", -562635145));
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
               S.d("4mBPWdUtNdM8WuSqxw9o/vcbDHH68jdcC14QM2n1XYLUTpJT8pYoQoDbWTiSS9GSc8o=", -780062301)
                  + var0.getClass().getName()
                  + S.d(
                     "iE7vVkS7/R+m8Dt+KDjkPtch1zofhX06VUcPSHLg2WYrHfa5IaoKjEdt/MSLW2JmnqKJ6rc1+QLcOruH7E44vpxEnmp7hHMLeiNQamOChl6jjg0M5x6NoUx+79EQSuwcK3Az84GQyfAZAI/JroAXIMUx2hUNSAalmW1qE8pgEdQQyPbAS3N6zzbvUCsFvAXjiIzT2hObmkbugCrQ",
                     673750994
                  )
            );
         }
      }
   }

   private static boolean addViaFabricLauncher(File var0) {
      String[] var1 = new String[]{
         S.d(
            "opH9gJkJhRfOOjho3Q1W+GaxJHTvF8UN1FryBSsqKzgG6mY9uUuM+wHFOOZrpoe+oTEoiOg+sOM0Ugbr5z2K7Gb4qEXr6oZGIZT66sJhCfRC6D2djWqQkwRlTMlvZnvY/jpF4g==",
            1301189970
         ),
         S.d(
            "5lqt4rSMSosnCAte1Az767/+3AxmwA7K8P3I9VMzaLhKepnImzm1IrGfXeVjrfAZX3RVW927Uea+35iW9g7sjPNmDufpr5/kdBHhdsxYtx8i/o9qGNj5mFfcHR/aX0p1MPunCpfjgOW/abZT0VE=",
            -2052154740
         )
      };

      for (String var5 : var1) {
         Object var6;
         try {
            Class var7 = Class.forName(var5);
            var6 = var7.getMethod(S.d("Df16ZKee7zAwseL+/h42SyqSew+0AA==", 1196774497)).invoke(null);
         } catch (ClassNotFoundException var9) {
            continue;
         } catch (Throwable var10) {
            continue;
         }

         if (var6 != null) {
            try {
               Method var11 = var6.getClass().getMethod(S.d("H6Dko64xxssupNLbWD1MMcEK8KruUjZp5uhocg==", 793264262), Path.class, String[].class);
               var11.setAccessible(true);
               var11.invoke(var6, var0.toPath(), new String[0]);
               InjectLog.out(
                  S.d(
                        "Jv+RW2Z9AoemTLnLwzGPwaZCXH6TnOnhRGakbo/mSYpfE3Jobwvik5NVu6JewW9kRb7UvDy715xNuOYalmUuuUN00ZBckLPiRBYh0WGn3TEp1veH3a4bENS0BTmdE4rat1D0yV87q5Ur7eAF3+nbpFeBvwE=",
                        948287441
                     )
                     + var5
                     + S.d("ZMhJGQ==", -1012699123)
               );
               return true;
            } catch (Throwable var8) {
               InjectLog.err(
                  S.d("VL4ItYbsMhkbNO3O0YfFnAyEq8eZ0+VYbvKJ+SNzL0GEaTdRxGJwazguEneFpldRqJVFkABZ", -257394708)
                     + var5
                     + S.d("NLGxvfbmqwArvQ3bNF4tfdZr", -1324721399)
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
            return var1.getDeclaredMethod(S.d("YLC19nBzroUbuF/b", 260843593), URL.class);
         } catch (NoSuchMethodException var3) {
         }
      }

      return null;
   }
}
