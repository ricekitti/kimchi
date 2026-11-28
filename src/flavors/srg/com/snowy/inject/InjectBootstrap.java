package com.snowy.inject;

import com.snowy.auth.Licensing;
import com.snowy.auth.S;
import com.snowy.gui.ModuleHud;
import com.snowy.lunar.SnowyLunar;
import com.snowy.util.StartProgress;
import com.snowy.util.Uninject;
import java.io.File;
import java.lang.instrument.Instrumentation;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;

public final class InjectBootstrap {
   private static volatile boolean installed;
   private static Instrumentation instrumentation;
   private static GameTransformer hooks;
   private static boolean hooked;

   private InjectBootstrap() {
   }

   public static synchronized void start(Instrumentation var0, String var1) {
      InjectLog.session(var1);
      if (installed) {
         InjectLog.done(S.d("O91zUxlJO8Ck03BQOio37UF0ZZmfS/tq+PsPx6IT4qE=", 1688981169));
      } else {
         installed = true;
         InjectLog.progress(11, S.d("g65rtdO0QTcUT/XdGtljtipyCyuLUGwTCSdOJKiFUZasznz74dLAyyyg", 1847517519));

         try {
            File var2;
            try {
               var2 = Minecraft.func_71410_x().field_71412_D;
            } catch (Throwable var5) {
               var2 = Licensing.defaultGameDir();
            }

            Licensing.enforce(var2);
         } catch (Throwable var6) {
         }

         if (!Licensing.ok()) {
            InjectLog.err(
               S.d("r36EC5ornb4K1snAxSsbpQT8UiXnvBgeVfhhv2vhbdCXogGnw9UJEFF7i9FhZkZao7PdrrKe0EtXrhT/LQ4CgqLfuWnZNnNdweg1R0v0OJU=", -14534170)
                  + Licensing.status()
            );
            InjectLog.failed(S.d("QXOruIRYdeEueeSN7i1V9LXq2ojy3Sc2TD3vY+wV", -1705979643) + Licensing.status());
         } else {
            InjectLog.progress(13, S.d("o4PL4a8wJ8U2evG+PGIQVCuwfyS9wQuMzwIjq8JVYBg=", 255976020));
            Names var7 = Names.detect();
            Names.useRuntime(var7);
            InjectLog.out(S.d("R6ADl6csvGUYI5QULg0oaoyLRBs5Zw/PkUpbhy8XInJot06+2WJC7kSVBJS8qmQQD2Opeq6mLTU=", 472266349) + var7.describe());
            GameTransformer var3 = new GameTransformer(var7, HookTable.hooks(var7));
            var0.addTransformer(var3, true);
            List var4 = loadedTargets(var0, var3);
            if (var4.isEmpty()) {
               InjectLog.err(
                  S.d(
                     "aq9ufKbJZGKlNrmiQQRKebhvENVoTvTSN8nBec/winOK79bnh/Us0zOxWb6TM1D72OJ9msH6DYvlRXdM7bANHp9C8G7k0AaddCgEdbsNK7hyZTqXJqLA9LU/X7X4pyjdMYw1gRov0OHgu2cBayCYzsyMrXoz9KXxlIaYKNtWBekIV0+Ktr90hBQRT11wJY1F36VG9tnkMakcVlVU7evHKj5t+xX33eJ/93Bg6imZch7X70zOXDEbNY8gTq1U1X8i+eFQOcdEKTrRC00c5C/DokYDZOFLOOjO",
                     -63452344
                  )
               );
               InjectLog.failed(
                  S.d(
                     "qFiqkhnZplYE9E++JYCyRkAU/skAK5bAIgOUsyHijlxJpYA0qnabbQ/fzt89sDXMwwATYOIOwJoG7l5vPfEGTrf/aeS2AWsBaXptPQ+/aCJ36OWI+ddAjAvwvKI850i2Wnu0OsJ1pH4pBG0G7WVQgj8LO98GUyYyfqoX2sBeesJL4qTWI+Y=",
                     956798675
                  )
               );
            } else {
               retransform(var0, var4);
               InjectLog.out(
                  S.d("DG46j1vjxE++JhRHMDBWFRagskPLjVenHnLQng==", -1670162293)
                     + var3.appliedCount()
                     + S.d("7h/fgZOw94I+mQXIHOC12G4E1tSvUmJ0wuH8qI9GrIvfMezK", -1248216316)
                     + var4.size()
                     + S.d("TxdP88TePN++S8prECGgkuT7PajZSg==", -1753499882)
               );
               var3.report();
               InjectLog.progress(18, S.d("ADl6HNAqkcz0vv9DzCLz5thiKeQrpIPmQJPsO0jp", 532135746));
               instrumentation = var0;
               hooks = var3;
               hooked = true;
               Uninject.install(new Uninject.Unhooker() {
                  @Override
                  public void unhook() {
                     InjectBootstrap.unhook();
                  }
               });
               startSnowyOnClientThread();
            }
         }
      }
   }

   private static void retransform(Instrumentation var0, List<Class<?>> var1) {
      try {
         var0.retransformClasses(var1.toArray(new Class[0]));
      } catch (Throwable var7) {
         InjectLog.err(
            S.d("ALSB+SuqPt/v8ZGGv3MZTLoHLsS+MpwoymptjIKq7BVs6T3p5hXq6rQKJKw1h4T4DlRUL6rGKd2+t737Eov6SMSS", 1038810274)
               + var7
               + S.d("muQRjqi20TDaF1Gi9L/INk8hB2xlPOdp/7ROmPGlcle4slz/aJ6pn3f5BQlmzQ==", 114226067)
         );

         for (Class var4 : var1) {
            try {
               var0.retransformClasses(var4);
            } catch (Throwable var6) {
               InjectLog.err(
                  S.d("Q/fDJyhpEJu9rOO+FhkWMoyVpR1y4SGRIE8FTwo9IxO07170oktQIr43xCt+TMdm6dviZf/reAlsYg==", 1969602619)
                     + var4.getName()
                     + S.d("xJaexg==", -161667191)
                     + var6,
                  var6
               );
            }
         }
      }
   }

   static synchronized void unhook() {
      if (hooks != null) {
         List var0 = loadedTargets(instrumentation, hooks);
         instrumentation.removeTransformer(hooks);
         hooked = false;
         retransform(instrumentation, var0);
         InjectLog.out(
            S.d(
                  "nzWcANJMvZYWX+ACIOx5xtd1h582ulzLeWvLJi/4nxoudpPUv+K5HsjoV4cHybcRX8va2czcKlohzSonlAiFkxjZWRGR3fYL3LZGxc58fqfLmMBmikExo6T02H771O53dXwTAQ==",
                  -935698886
               )
               + var0.size()
               + S.d("yzg+R4EZgledGilMiuV4KhOyhid+OA==", 1436501935)
         );
      }
   }

   public static synchronized boolean reinject(Instrumentation var0, String var1) {
      InjectLog.session(var1);
      if (hooks != null && !hooked) {
         hooked = true;
         instrumentation = var0;
         var0.addTransformer(hooks, true);
         List var2 = loadedTargets(var0, hooks);
         retransform(var0, var2);
         InjectLog.out(
            S.d("pw2ZjNisPWMX526UMzQzN9YSf5NiafSiA5InbcuMQnlg6jM8nUyDfUW9RxaJHAUE0DDAq7xy7YHxJLhh", -1126718383)
               + var2.size()
               + S.d("rVvJ4WPWAkZP4cVyYjQb4gUwomXjMA==", 321032261)
         );
         Minecraft.func_71410_x().func_152344_a(new Runnable() {
            @Override
            public void run() {
               Uninject.restore();
               InjectLog.done(S.d("LsTtzwOb3SyvbegrtYU/n6wB6wsAk4nWcMBZzw==", -14339950));
            }
         });
         return true;
      } else {
         return false;
      }
   }

   private static List<Class<?>> loadedTargets(Instrumentation var0, GameTransformer var1) {
      ArrayList var2 = new ArrayList();

      for (Class var6 : var0.getAllLoadedClasses()) {
         if (var0.isModifiableClass(var6) && (var1.handles(var6.getName().replace('.', '/')) || var1.handlesSubclass(var6))) {
            var2.add(var6);
         }
      }

      return var2;
   }

   private static void startSnowyOnClientThread() {
      final Minecraft var0 = Minecraft.func_71410_x();
      if (var0 == null) {
         InjectLog.err(
            S.d(
               "38ZDa+JtLNT5kDYtfqRU35H98zjs43sDXizfnNCfhqAoh0Hehru3RxoFCA/5w7IIb9EApMrtE983Hh03eD9hapTu65EM1k/SknNI4dPDYhGcR/Ot0HykJcfCKNP6CWhFw8GL3A==",
               151901840
            )
         );
         InjectLog.failed(
            S.d(
               "szLq37BPqFcflG+io1Pm9tX0qx0WKB2K8AL6EuYrAClMhYJVWxHm70mXzSfJMb07/0MnYzCjAc0Rkctj3vWusEVEU2Q2NHafR3zuCxDcvC6eHN+kXRdq/QCvzfwS63TlY5f1bTOEWLd56w==",
               -1527162894
            )
         );
      } else {
         InjectLog.progress(20, S.d("X106zFhtU9WOIfYNWIfpuuG17F0nT9ieG95ui5qP9e0uMjDPNcvItA==", 1143467147));
         StartProgress.watch(new StartProgress.Sink() {
            @Override
            public void step(int var1, String var2) {
               InjectLog.progress(var1, var2);
            }
         });
         var0.func_152344_a(
            new Runnable() {
               @Override
               public void run() {
                  try {
                     InjectLog.progress(22, S.d("O+kZBcu4eFVQe9PO6gnMLfO1i5/yu3t9Wb8=", 1729596320));
                     SnowyLunar.start(var0);
                     ModuleHud.injectWelcomePending = true;
                     InjectLog.out(
                        S.d(
                           "i6sVEzmsWlZ+m0ryVGSEY84BEPHDkRUOXJkyyjI7NeQkVloSnrrPUBIKSPQm3ByeLB16NYL1OtsezqAPzkUKxony/l+OoHgSm0fzdWYuu2TnF3WPjRnWZ5tD4nS5kohkkpjpXOzQcsb6JMQlDMBd3hJS5BHLpi0C",
                           -919744452
                        )
                     );
                     InjectLog.done(S.d("hJ80xa0lJh0/5dZrt0wpvQ==", -1239532332));
                  } catch (Throwable var5) {
                     InjectLog.err(S.d("FIrK77bjUQRCw9bh3k8guc7iWcODRpnxpNKbh3BL+i/zF6zoRNw37WSOALVgvcIY", -1701857664) + var5, var5);
                     InjectLog.failed(S.d("8p+Z/IQp/fIF3cyDBfbD3ZbJR8Kh7dJplcaz6SuSEUtKkClV4pbKpYa7iPs=", 825180712) + var5);
                  } finally {
                     StartProgress.watch(null);
                  }
               }
            }
         );
      }
   }
}
