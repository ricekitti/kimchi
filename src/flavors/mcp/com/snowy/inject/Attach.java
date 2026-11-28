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
            vmClass = Class.forName(S.d("nQ22dHhDiaRz6lKIvZP0f/yggvhBcN4TvMkTF1bZQraD0Us21tWbkKgy3CF0RsmwQIJcriDKzHRx0xheeIa2IQY8MTH6Hg==", -118874450));
         } catch (ClassNotFoundException var5) {
            File var1 = findToolsJar();
            if (var1 == null) {
               throw new IllegalStateException(
                  S.d(
                     "NKxLYzcqw00CsJGzrKHeAm6H+U7jLw5ZivWd6YrnGxuGWJJX4BNM5X9AyFRRbl3KKwMGTm2ZaCtuI8ig9S4cWcV0wHmBZsMkD3oATsC/U13ytoKnGJTE38/kn7nk/190ynlFNZ0N3dELo8JTqHXKHxTk6g1/NodeHjn8LpD84ZGb07C1gHiSvB3v0CLETIl3EjLS0FVEp0w3Ufp1rVpI1bsemd/yfvLwChPowziI+hCsSIFvbqddY/3PSPMvil178biXftvngS02Rh8DxJXuPYDE4R2Zq7DITmHFyHE8cWk=",
                     -386154357
                  )
               );
            }

            try {
               addToSystemClassLoader(var1);
               vmClass = Class.forName(S.d("o4PcG3MzR3H7PP3IKULPxQl8otPn99BXGilTRZS4NdA9BtV6/CCKnR+SglWsm7j4dH5fP7XlViuxzmD6xaXnDF7N72ihrQ==", 932674700));
            } catch (Exception var4) {
               throw new IllegalStateException(
                  S.d("cPNibsE8SxYAQtlgSKlE7Qb58mRC2aypsud5glHsMXTamLIUdl17FISvN74F/V1RSTmxzZCTCgqxLxlIPVUMA+1epnQk8A==", -1727254505)
                     + var1
                     + S.d("iSodhA==", -1304834499)
                     + var4
               );
            }
         }

         try {
            descriptorClass = Class.forName(
               S.d("TZm926oGPVjDACwIwhv3z1qq+/+cK4p9qDvp05VHT6EUCIsB0drigQ6bR7Sme9N0NZYOk02F8rFA2tpExSUnDwxKYw61q/YBmPDrjSwN2g85eeoDJ/sJLdr8", -936231546)
            );
         } catch (ClassNotFoundException var3) {
            throw new IllegalStateException(S.d("ZmD3kYOj28h7e5S4OwrBg5eTPR1gnm6s8Vv5J7gEXclYV+bbziOUbFq9P5tWupKoPNOGtg==", -2003201036) + var3);
         }
      }
   }

   static List<Attach.Vm> list() {
      ensureAvailable();

      try {
         Method var0 = vmClass.getMethod(S.d("PRA+Qs4636M=", 491714560));
         Method var1 = descriptorClass.getMethod(S.d("G5d/aw==", -289453434));
         Method var2 = descriptorClass.getMethod(S.d("sjWrEoXSSWCrZ+6OOJI9iWdD2riP8Q==", 165954997));
         List var3 = (List)var0.invoke(null);
         ArrayList var4 = new ArrayList();

         for (Object var6 : var3) {
            var4.add(new Attach.Vm((String)var1.invoke(var6), (String)var2.invoke(var6)));
         }

         return var4;
      } catch (Exception var7) {
         throw new IllegalStateException(
            S.d("ByabtBxWpMDB/31322A29AU+JWy+mLZVSWzhoq7G7NbjWquQ4Nifi3q89+27GXMIipqfebzr7EPq8w==", -1539704621) + unwrap(var7), var7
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
            Method var4 = vmClass.getMethod(S.d("knZVc02c36nSVny0", -759293689), String.class);
            Method var20 = vmClass.getMethod(S.d("5abcbzOvZO3EnuyfbPLSSupK", -1284435490), String.class, String.class);
            Method var6 = vmClass.getMethod(S.d("QVoC99V9TKU5m1Qv", -65474947));
            var3 = var4.invoke(null, var0);
            var20.invoke(var3, var1.getPath(), var2);
            var6.invoke(var3);
            var3 = null;
            var14 = false;
            break label99;
         } catch (Exception var18) {
            Throwable var5 = var18 instanceof InvocationTargetException && var18.getCause() != null ? var18.getCause() : var18;
            if (!var5.getClass().getSimpleName().equals(S.d("M8oSLKO+Dl4PhixXkFjiabi+r/KHRzts5YGsb+crEXKF5Z0A", 920835458))
               || !S.d("A00=", -1831674838).equals(var5.getMessage())) {
               throw new IllegalStateException(S.d("RKTQLvd0GrMxjuDwRawGvVX7NY27REUFOm9NKbOW", -924549081) + unwrap(var18), var18);
            }

            var14 = false;
         } finally {
            if (var14) {
               if (var3 != null) {
                  try {
                     vmClass.getMethod(S.d("kXvpgJEwBSA8EE97", -1156246582)).invoke(var3);
                  } catch (Exception var15) {
                  }
               }
            }
         }

         if (var3 != null) {
            try {
               vmClass.getMethod(S.d("/0+/jxBJTsZA9qs4", 2083219761)).invoke(var3);
            } catch (Exception var16) {
            }
         }

         return;
      }

      if (var3 != null) {
         try {
            vmClass.getMethod(S.d("tIRvZ3atGWiLcEJD", 139153611)).invoke(var3);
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
      return var1.getClass().getSimpleName() + S.d("VLk24Q==", -1599030365) + var1.getMessage();
   }

   private static File findToolsJar() {
      String var0 = System.getProperty(S.d("cx4MxaGh7lOSSSyZQ0WR2ZYD", 160960129));
      if (var0 == null) {
         return null;
      }

      File var1 = new File(var0);
      File[] var2 = new File[]{
         new File(var1, S.d("P/iIF29vj0mFJ7FdJuw9btkCEXToMLJikw0=", -253181376)),
         new File(var1.getParentFile(), S.d("AQmrbCES6OPTl70QPaf73zOCCbkukK1katk=", 1485281476))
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
         Method var2 = URLClassLoader.class.getDeclaredMethod(S.d("2W/1EpmF5OXyO90q", -798685731), URL.class);
         var2.setAccessible(true);
         var2.invoke(var1, var0.toURI().toURL());
      } else {
         throw new IllegalStateException(
            S.d(
               "nyyN7N/diRHdyJB5LVEpYmzzvrN6A9DBuhVr7kvz+QsD5A4zQ9ZWp1OyVt4Ag7M50vczQ1fEiACOjFzeAuMGkT5+bT3WpPxawNuYHasIV5ZmwzDmC1qQy6tEkvNWbCX/xB7mfcZKPcwO9uvCzCMEc8QCoFmiNmJLWELQYFi4VxmAr+vLZdVFVoT9qwUUPYWZuYI6r2UQiZ7V5r4lq0XrwXvGK8HQxV1nMNesSwMGkHKKMuhSyX46+nfiaqvFy0BMcxcZdktT3GY=",
               13249840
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
