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
               S.d("r36EEpornbAK0Mn1xWIblgSzUj/n8xgGVbFhsGvtbd2XtAGsw8IJVVEyi9FhJUYVo6ndqbKD0E1XoBSxLQACzKLcuWLZP3NMwe41V0u/ONEXuDQW", -14534170)
                  + Licensing.status()
            );
            InjectLog.failed(S.d("QXOruIRYdeEueeSN7i1V9LXq2ojy3Sc2TD3vY+wV", -1705979643) + Licensing.status());
         } else {
            InjectLog.progress(13, S.d("o4PL4a8wJ8U2evG+PGIQVCuwfyS9wQuMzwIjq8JVYBg=", 255976020));
            Names var7 = Names.detect();
            Names.useRuntime(var7);
            InjectLog.out(S.d("R6ADjqcsvGsYJZQhLkQoXozFRBg5bA/GkVtbjS8NInxo4k752TdCr0SWBJC852QGDyapfa75LWE4wah9", 472266349) + var7.describe());
            GameTransformer var3 = new GameTransformer(var7, HookTable.hooks(var7));
            var0.addTransformer(var3, true);
            List var4 = loadedTargets(var0, var3);
            if (var4.isEmpty()) {
               InjectLog.err(
                  S.d(
                     "aq9uZabJZGylMLmXQU1KSrggEJtoSfSdN87Bfc+/imyKrtbhh/MsxDOiWfuTJFC32OB9hcHoDZ3lRXcJ7aINTJ9G8Dzk2QbSdCUEfrsJK7hyIDqKJufA+bVhX+H46CiVMZ01yRot0KDgsWcFa22YxszNrW4ztaXmlMmYMtsZBf8IEk/Itrx0xRQFTxxwMo0L369G7dnsMbQcEVVV7aXHNz5s+0H3weIr92Jg7CmMchnX60yVXGEbVY9vTpdU0n8/+edQN8cKKTTRRU0f5CTDq0YSZOdLKOiF2Hm8Og==",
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
                  S.d("DG46llvjxEG+IBRyMHlWIBbvskTLiVetHn3Q2zxAyZk=", -1670162293)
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
            S.d("ALSB4CuqPtHv95GzvzoZc7pGLtK+MJw0yiltloLv7BNs/j385gnq+LQCJLA1k4T6DgZUJKqHKdK+ur33EoP6DcTeaX4SBQ==", 1038810274)
               + var7
               + S.d("muQRjqi20TDaF1Gi9L/INk8hB2xlPOdp/7ROmPGlcle4slz/aJ6pn3f5BQlmzQ==", 114226067)
         );

         for (Class var4 : var1) {
            try {
               var0.retransformClasses(var4);
            } catch (Throwable var6) {
               InjectLog.err(
                  S.d("Q/fDPihpEJW9quOLFlAWDIzapQty4iGAIAMFRQpyIwm0oF7yog5QJL4gxD5+UMd06dPief//eAtsMJhKQdE=", 1969602619)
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
                  "nzWcGdJMvZgWWeA3IKV57tc7h4M2ulzIeWDLLy/pnxwuZpOLv6a5UMigV5YHgbcTX4ra08zYKhAh2yoglBSFxBjYWUaR0PZE3LFGz844fqvLy8AvilAx4qT12HT7l+51dTITSMdzCco=",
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
            S.d("pw2ZldisPW0X4W6hM30zA9Zcf5BiYvSrA4Mna8ucQjxg7zN7nUyDc0WyR0WJUgVW0H/ArLx27YvxK7gkVcA5cg==", -1126718383)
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
               "38ZDcuJtLNr5ljYYfu1Uz5G08xvs73sOXjvfntCLhrUowUHDhvW3XRofCB352bIKb9oA58rmE5A3BB14eDlhL5T965AMzk+NkipIudOCYhycSPOs0GakasfFKIf6G2hDw9SLgAdMTy4=",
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
                     InjectLog.progress(22, S.d("O+kZBcu4eFVQe9PO6gnMLfO1i4byu3tzWblSRMKg", 1729596320));
                     SnowyLunar.start(var0);
                     ModuleHud.injectWelcomePending = true;
                     InjectLog.out(
                        S.d(
                           "i6sVCjmsWlh+nUrHVC2ETc5VEOPDlxUbXI4y2jJwNaAkN1pCnpDPThJPSO4mlByPLFV6E4K5OvEewaANzmEK+In8/iqOnnhbm0TzdGZ6u2XnQ3WVjU3Wf5sG4ma5lYh0kpTpUeyecs36dsRqDJ1djBIU5BnLqi1BSL2OfJeWC4Q=",
                           -919744452
                        )
                     );
                     InjectLog.done(S.d("hJ80xa0lJh0/5dZrt0wpvQ==", -1239532332));
                  } catch (Throwable var5) {
                     InjectLog.err(S.d("FIrK9rbjUQpCxdbU3gYggs6jWcyDS5n9pNqbwnBb+mDzQ6z0RIg3/2SIAKBg9cJMuvsikw==", -1701857664) + var5, var5);
                     InjectLog.failed(S.d("8oaZ/IQn/fQFlcyMBbfD0pbER86h5dIsldazpivGEVdKxClH4pDKsIbziK8R3chd", 825180712) + var5);
                  } finally {
                     StartProgress.watch(null);
                  }
               }
            }
         );
      }
   }
}
