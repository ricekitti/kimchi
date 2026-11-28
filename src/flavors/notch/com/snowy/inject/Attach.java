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
            vmClass = Class.forName(S.d("HDGr9ZEkI2WafhgJV24sQAEN6Oq7TqVoEpZ+kU605F1gystWfvg3dm+cbbN+ikmqy4kqv4waGwrl6aXxO9rBJVQ+xLKV0g==", 1215127999));
         } catch (ClassNotFoundException var5) {
            File var1 = findToolsJar();
            if (var1 == null) {
               throw new IllegalStateException(
                  S.d(
                     "tg8GpM9lar2uLlJE86IGOzSub8TFHnlaAknx9E/T0JuDk6CnT2KM6PFrJe+B3dq4vR3nYSwipkDfenkor67Y2wVQP7iui2UeUaTdlbmCJTDRkF6JOyBKPPiNwoSuMRAVKljmll1Wb/hGCtIyg/H6GUbtY+rURiH/xgPGPCApa94CJkDoTec0fBqYUzYI7wBORo2ske1+L0IerscrgxiVIRnGIkHkQGAdHqwvb4FsRMJlNyGjcyh/Rk274met5hCtbIAimcFr9kvOKrpLCu7U4eFA1VQU/2rhvcXBYI0/1rY=",
                     -994458723
                  )
               );
            }

            try {
               addToSystemClassLoader(var1);
               vmClass = Class.forName(S.d("8dpxv/pcqpOcq5b5GTSA8EjOIeCEfpRij3YCfkADZn7w6F5SyTinT2OVBQchGhUTytAAUmevH7RWvKBhHCYNA9m1VzuGpw==", 634948982));
            } catch (Exception var4) {
               throw new IllegalStateException(
                  S.d("1ZlJqJ0S/SS8kbo1PNRSSZ9n3l8ofITTQLs2IXwZs7tagLWkU572PONAhX6EHHcLKfG2sbjV1kWDo7n6cmGzatV5Q6xPTQ==", 245084854)
                     + var1
                     + S.d("1dvg0A==", 536277369)
                     + var4
               );
            }
         }

         try {
            descriptorClass = Class.forName(
               S.d("jEDT8kZOhMOECNiTOL8QCTqKrlj9lwXFBqyCNAoOc8seXDCXV9VSmxLWNkFvaCr62xBAZHcddD9zLwWJNaSZkM317Lb/gfLD6J+UoxWIB5Y5N53r7wFSurrH", 2016463450)
            );
         } catch (ClassNotFoundException var3) {
            throw new IllegalStateException(S.d("Zzm6mC+JdQe2RsN19Wsp7vk3foJJWGYL3e+/+Pa+IpUVgkfJEEAPy5HqwHakqfMcBM5zHg==", -362363989) + var3);
         }
      }
   }

   static List<Attach.Vm> list() {
      ensureAvailable();

      try {
         Method var0 = vmClass.getMethod(S.d("fnXsdxRXc4g=", 598442393));
         Method var1 = descriptorClass.getMethod(S.d("WYCdnQ==", 168156656));
         Method var2 = descriptorClass.getMethod(S.d("ZAPzvzZjHdtSCJAtOLgFsBbqCkfoZQ==", 1559333476));
         List var3 = (List)var0.invoke(null);
         ArrayList var4 = new ArrayList();

         for (Object var6 : var3) {
            var4.add(new Attach.Vm((String)var1.invoke(var6), (String)var2.invoke(var6)));
         }

         return var4;
      } catch (Exception var7) {
         throw new IllegalStateException(
            S.d("+R5+0ZBAIKCtzZtq31umGUanmmigtPkkWTLjfrhcPKE4fT203hNEW2tLG7ER552KJcgO6t82k1ylyw==", 1931869585) + unwrap(var7), var7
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
            Method var4 = vmClass.getMethod(S.d("wEoZUxV19+swHW0o", 495715296), String.class);
            Method var20 = vmClass.getMethod(S.d("ui4colpcPEBBb8bc0aKJ6eye", -527396217), String.class, String.class);
            Method var6 = vmClass.getMethod(S.d("xLrssrO75G/+ZRJQ", 1963935976));
            var3 = var4.invoke(null, var0);
            var20.invoke(var3, var1.getPath(), var2);
            var6.invoke(var3);
            var3 = null;
            var14 = false;
            break label99;
         } catch (Exception var18) {
            Throwable var5 = var18 instanceof InvocationTargetException && var18.getCause() != null ? var18.getCause() : var18;
            if (!var5.getClass().getSimpleName().equals(S.d("81Ke+5WphsAmNTjfDGjaZ+f+Civ1jE+tFhUz50nVSUnWpOPn", 713810515))
               || !S.d("2eY=", 769326689).equals(var5.getMessage())) {
               throw new IllegalStateException(S.d("8e8ZVYyGn1zLomvj21KsJGQPhFjbAk5DGj+OugHg", 1712697310) + unwrap(var18), var18);
            }

            var14 = false;
         } finally {
            if (var14) {
               if (var3 != null) {
                  try {
                     vmClass.getMethod(S.d("SBoofTAsnV31qDRD", -1723954478)).invoke(var3);
                  } catch (Exception var15) {
                  }
               }
            }
         }

         if (var3 != null) {
            try {
               vmClass.getMethod(S.d("/roaQ+dc10k+F469", 1761903547)).invoke(var3);
            } catch (Exception var16) {
            }
         }

         return;
      }

      if (var3 != null) {
         try {
            vmClass.getMethod(S.d("A+4Y4ASQEEzjOSTD", -559173802)).invoke(var3);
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
      return var1.getClass().getSimpleName() + S.d("6BdiMw==", -615732261) + var1.getMessage();
   }

   private static File findToolsJar() {
      String var0 = System.getProperty(S.d("YUy4w8k0WmGPPZSDtJrMEPYJ", 2007731341));
      if (var0 == null) {
         return null;
      }

      File var1 = new File(var0);
      File[] var2 = new File[]{
         new File(var1, S.d("9HdQ73uOBsvoYgN9BHJ7V5Ur7/4G0RM7uFk=", 289736167)),
         new File(var1.getParentFile(), S.d("V62dSgO9AvLhkLpi6aCnqFXbPgO8fwtJ6Ws=", -1090264918))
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
         Method var2 = URLClassLoader.class.getDeclaredMethod(S.d("Wp8hm3XquR/17z0f", -1491973027), URL.class);
         var2.setAccessible(true);
         var2.invoke(var1, var0.toURI().toURL());
      } else {
         throw new IllegalStateException(
            S.d(
               "zOZIHipvDGeIjb38rr2p3jF+Jb8ow065XN0sQipoItOc8R7l38svfhtIqXkeH0gr2PxxbkBkTgGVmmA0IW7a86ffqPsQ0M/Tjbs07LRfw+II/x3vERUMfN7NXfKesc0ohGTMwod6bV8yevL5jtf004fTtPaivtZJOyJD+wLGH0VT2tOEHExEZGeHYDtdB/dhq+v/xn4fm5lq8acshkPBQ/UvkQ+O+mkKVBdzWJyBs9LylEdQwjiYrOExb4DCuDddboURQ83TFMg=",
               -2142690467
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
