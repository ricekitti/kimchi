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
                  "B266ihWd2DHCuYJ07sXpO+w9dT/NkierXYPtH5Pgmlx3qPBYgIO4Ie3y2byUCAGGGgj/X27oSnIGBLt8cYxib5+DvEc7O3gH0F3kIq1j9fIAwyZ9Px0GYdG2M7PF1Gifd744WW0LaIk=",
                  -1165305034
               )
            );
            InjectLog.done(S.d("QLeLVGXibYpKn4tW4KUfz63aEElDsPikosIoQVlT24s=", 1223085010));
         }
      } else {
         started = true;

         try {
            InjectLog.out(
               S.d("zGcpPIY/Fx7P0FLHyfAcuaf55Ljmv05Hwt1LuSD1b3weDYGn/6N3NA+/hox0giyeQ/LmCVUA1lrOzFn++V2+Ha4r07xbrEud9dWUwjU7toKWjOg0", 127123324)
                  + InjectLog.path()
            );
            InjectLog.progress(4, S.d("oo7leoctZEvw9gRNwh8+pKDTqO1ZQBJNMhTsbqKPuOv46miTKk3MrCNv", 632029220));
            ClassLoader var2 = findGameLoader(var1);
            if (var2 == null) {
               InjectLog.err(
                  S.d(
                     "Wpg2cX1gKyArrC1XglcOpz6E7nqN3RTcQ8hs1oQSKkRtFI3TUx5RsNX2UfxkoDyY83xcrBpix/+TzjqFa39yFD4QOqcxQxHomNp+m2aRIZFisFr3wW/ZyMII2QkDC4prEsShw4hN3d+ief9vneaEUgvSqKqBjGYcQTavObANovr6JQyMBhyaDswV5sXDdieDD+cW3etMAeVcFCiWH3pri2oaGZ1v5GcxXI+M77+ZMBvpisnl/iJdr8Njn99B8lFpnXMxGShtnAjliXzaqTD+G22M6358LbryEROlIw==",
                     2034212761
                  )
               );
               InjectLog.failed(
                  S.d(
                     "ii4pWByxSYGkfrtKyqFKLYV4AmNQNTbX6xeT/h3uyGTwmX3vcsCIdCkIJ/MniDFDHbIJIJtkIO8sSH76qXm4c873TlQPzsGcQRMY+9/eynn3bttO1AxLnLMqJ06zcLyWZ5QtO2vUkx9W5PlfYrAZNFU3ftMWZA==",
                     -975018791
                  )
               );
               started = false;
               return;
            }

            String var8 = detectFlavor(var1);
            InjectLog.out(S.d("HD4pU6VTTg0H+wkUFqBhxiePkoFDe68uTpwn1hBf7n4QFR2vdGHEqmHKVPq5xosvrfqdQSJJCjh+tN/9r2j0IfJI2/AXxw==", 366567883) + var8);
            InjectLog.progress(6, S.d("Go0NxEBc3JCIeQkTB78CGl+OBL21Bq1JJC+Xp3FdU9M=", 275414478));
            File var4 = unpackFlavor(var8);
            addToLoader(var2, var4, var1);
            InjectLog.progress(9, S.d("jGUHoTgoflK2/V3LqlomuBJ+i0kh6Em1vTSZiA==", -1770399633));
            Class var5 = Class.forName(S.d("9moqIsfKQWxwnxc8pGhDTmKI+hjJu47/mP+NxPF3bTOfgKZG0pLcwUR2x4SXJswZ3Jyxc27cAKk1LoGrZ26Ynw==", 1322531036), true, var2);
            Method var6 = var5.getMethod(S.d("vJ9nXpXtbmEp6Q==", 1762811124), Instrumentation.class, String.class);
            var6.invoke(null, var1, var0 == null ? "" : var0);
         } catch (Throwable var7) {
            started = false;
            Throwable var3 = var7.getCause() == null ? var7 : var7.getCause();
            InjectLog.err(S.d("XO6FmW6YFTLkFtKc4L3/PIuN8qpdr5net+dJS9iDaBGstnwokq9eebh4V3XpO8Hz8K+KqS+q", -797882030) + var7, var3);
            InjectLog.failed(S.d("P4m4nktiCPUWYqpHgfOstaEYHOfPtzBPu3v+zO40gWkHpdQa", 1487921671) + var3);
         }
      }
   }

   private static boolean injectAgain(Instrumentation var0, String var1) {
      try {
         ClassLoader var2 = findGameLoader(var0);
         if (var2 == null) {
            return false;
         }

         Class var3 = Class.forName(S.d("Eoc7SFX0FOBeTQYf18bcfnSP+uzkWOqbkciyN65FrVxQpOGF6SxIwLlmNSwX8h7UsM6tXYygiL34tOtZCD2zrQ==", 1696300213), true, var2);
         Object var4 = var3.getMethod(S.d("lvg/Fk/b3+Gia6RCExZktA==", 1626285602), Instrumentation.class, String.class)
            .invoke(null, var0, var1 == null ? "" : var1);
         return Boolean.TRUE.equals(var4);
      } catch (Throwable var5) {
         InjectLog.err(
            S.d("18QpS4aC3j4qnAs/wtsvrXJLp9a/kEmDT3e12rEXWT6bLAXhOm7rc2Scm2+A9NYwLLM3uKUCPeVYhtujSn1QGJxs", 1449721548) + var5,
            var5.getCause() == null ? var5 : var5.getCause()
         );
         return false;
      }
   }

   private static String detectFlavor(Instrumentation var0) {
      for (Class var4 : var0.getAllLoadedClasses()) {
         if (var4.getName().startsWith(S.d("hqs6o6H/ip9X41We271XM35SAsuTlf6wPIWZMsAHHVGr2dWLijLMHef3f4yfXw==", 2084239328))) {
            return S.d("zMjN/19dMUs9nrfiPYE=", 1748026950);
         }
      }

      for (Class var12 : var0.getAllLoadedClasses()) {
         if (var12.getName().equals(S.d("XSP23OLbbbyVtyRGd2RXm2vKRLZJLLFiw3wKYpS1TGRSWyhWilvWcu1t0I+huO0IhLPBCQms7+CCEgrj", 855482314))) {
            for (Method var8 : var12.getDeclaredMethods()) {
               if (var8.getName().equals(S.d("QVp6plGq/143LTmhvDw=", -161122188))) {
                  return S.d("cVFiCcqS", 1281560432);
               }
            }

            return S.d("eUTX6WsR", -1964094991);
         }
      }

      return S.d("Pzyw2BmbMJ1r0w==", -2137949168);
   }

   private static ClassLoader findGameLoader(Instrumentation var0) {
      ClassLoader var1 = null;

      for (Class var5 : var0.getAllLoadedClasses()) {
         String var6 = var5.getName();
         if (var6.startsWith(S.d("e2yFTSg22sDNfIDSUhVAW72EQINlSDKUUIxPGA==", 1886227251)) && var5.getClassLoader() != null) {
            if (var6.equals(S.d("FgjRYUewjcuMDiV/ArNZuf7HvlNlm49SZBrGaRY6gncyiSc0yOfrLPA77JZegJUxOWqhD1YvzOTQUT/+", 1762073377))) {
               return var5.getClassLoader();
            }

            var1 = var5.getClassLoader();
         }
      }

      return var1;
   }

   private static File unpackFlavor(String var0) throws Exception {
      String var1 = S.d("iKi79Ohy5hH9T7vJA9ss2zqSboqnz/X/BnxPb43B", 1746533198) + var0 + S.d("I8X5wj0NwcA=", -320478870);
      InputStream var2 = SnowyInjectAgent.class.getResourceAsStream(var1);
      if (var2 == null) {
         throw new IllegalStateException(
            S.d("ZESzjoXKHY91H6KaPWg3qBj76nlcyyPR1SZcYnR/iGomC0T6v4fOLKVC9GN/mPOT/bgzRE5tnDI4eL03zkwitzGWx352qgcRk1ehKQ==", 367622265) + var1
         );
      }

      File var3 = File.createTempFile(S.d("8LMUq1C4+7wh9ZZB", -1202194021) + var0 + S.d("MHE=", 1822721303), S.d("WcrPjO4yDIs=", 430060930));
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
               S.d("vfsGPtdU9wRZFLsez2BYcSLtbtbUFUmy7ghIwwLBuE2Gqs8yfaygtkAgdCbzBxQq1vI=", 1587947853)
                  + var0.getClass().getName()
                  + S.d(
                     "pr9qwU/sVXo7bpU1VPF89HuA0B6D52sMgHYcR1B6Dg5JrzsCRPqm8RNZMP2j3iiWKq2LLgALaTjjoP751TB6Clc/9VjMpAYhlObQVUUxHhthVybiGbRr65xfgtQDbJm5yR56VtFTR+hE5BxJBy09ihXfBeL8phbHjMJyPH0xCPTF8gVM3gPgoBrmJ+dKhHRuR/m0cSZnZrRyq1TaZYU=",
                     -1900243640
                  )
            );
         }
      }
   }

   private static boolean addViaFabricLauncher(File var0) {
      String[] var1 = new String[]{
         S.d(
            "q2CT+KG0UDwUjSwA9kQLhj3C7+P5KDctj/nzgWgXHXlVEoHNF1qqkF28lXrgV7jBarpy44MjmcRbs4TvqBBP/BnAukfVKFGgXCoovikIQwUGWoTGbBqRG7x1qx229hwLHWPxkA==",
            1305168999
         ),
         S.d(
            "t0f2cD4H5tbtL3QqmSsU7Y6RqYZMb/XaJyQbBvvs3v219UvBoElXD+fQVwSG+UKOwmlz+5gJGGOSB5te9yH6L7rrkH5LyKxAzYu9I90COw3lQzxtE94AJ0gtLSVKRAOJGGgW3O/akuBIpuLcfZw=",
            -1910099359
         )
      };

      for (String var5 : var1) {
         Object var6;
         try {
            Class var7 = Class.forName(var5);
            var6 = var7.getMethod(S.d("M7KdxbjQF/vm6P1aROwfhbqKUJzJcg==", 1953007269)).invoke(null);
         } catch (ClassNotFoundException var9) {
            continue;
         } catch (Throwable var10) {
            continue;
         }

         if (var6 != null) {
            try {
               Method var11 = var6.getClass().getMethod(S.d("3qoS1ixQapH3do3N208OfGCWrOWXA8yHQL1TvA==", -1017513964), Path.class, String[].class);
               var11.setAccessible(true);
               var11.invoke(var6, var0.toPath(), new String[0]);
               InjectLog.out(
                  S.d(
                        "OQ6bmANvP+Iry8sXotCc0LIVfg/9PrNSuhPXpEe41PKU50WziQNf8gE/yI28Tz/btXaEA2d22ES6I43VIw+tYI6PVt7fa7m7VShdvY+cZBlS8+9ZhuEUWJwh4UIi/MluVMbNSpaK+lyyPlD+hYQlv9EeuZJaHA==",
                        964358947
                     )
                     + var5
                     + S.d("th9LIg==", -1382045239)
               );
               return true;
            } catch (Throwable var8) {
               InjectLog.err(
                  S.d("9A2HuPtg81IN08gT+eQUf+PySCCYJCetomuS73XZjwGUP1dsVHX+ZycZ4AgPu+RXFnLgYA+wpHc=", 1609401079)
                     + var5
                     + S.d("oRrMzefExqbV5UBN4qW2q6CQ", 237131636)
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
            return var1.getDeclaredMethod(S.d("VuSZL2JdpqdSWRLm", -214757960), URL.class);
         } catch (NoSuchMethodException var3) {
         }
      }

      return null;
   }
}
