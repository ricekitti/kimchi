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
         InjectLog.done(S.d("rtlInRH5W7AlURDBwvKDpCEcOziymNG9h0w8LwTgnYs=", -707665902));
      } else {
         installed = true;
         InjectLog.progress(11, S.d("HYwM6Qd5BQ+JyknEkn3rEjeYARAqm9VnL+1dmSZ6bKz9ntm0owOa9IXD", 1903489640));

         try {
            File var2;
            try {
               var2 = ave.A().v;
            } catch (Throwable var5) {
               var2 = Licensing.defaultGameDir();
            }

            Licensing.enforce(var2);
         } catch (Throwable var6) {
         }

         if (!Licensing.ok()) {
            InjectLog.err(
               S.d("6b6PhIHxFboXRa9UOmbTpugTVSbWspfdeFVdG1I93jmR3pBbq1qY5OibYGhpNin8Y21Z1FSgT5x69qz57Wetc74PwdK5SxQq/aKZh1+6PtTqzQ==", 956345245)
                  + Licensing.status()
            );
            InjectLog.failed(S.d("ITzaG8zk5cWjpsMBI1CErGuHX2iDxDCBGHBmTdFZ", 760635095) + Licensing.status());
         } else {
            InjectLog.progress(13, S.d("ps4BHIffD7qWhuKBjJmJVgTyb+1UT62DZhum90trGWQ=", -544658686));
            Names var7 = Names.detect();
            Names.useRuntime(var7);
            InjectLog.out(S.d("6jCMY3ogDiAA5kSMGLoTPFsdQYA0p37Q6xu1Ne3u2L8dpiclRGnaT4qz0AKInMtBRN3asYt7VAvWYg==", -164831675) + var7.describe());
            GameTransformer var3 = new GameTransformer(var7, HookTable.hooks(var7));
            var0.addTransformer(var3, true);
            List var4 = loadedTargets(var0, var3);
            if (var4.isEmpty()) {
               InjectLog.err(
                  S.d(
                     "PWyLCyUICgHun+PJ7VVK42L5n+ThYpHW5o+wfgzkGp/lDiRrKdnWXP/3DecNyxsIs6hAJZAZrRyR2AS2FdnzLiSSvhoaH4d3U8kf4fS/KOc5JFyDNmDFhOaw6GJF4NYWzhxEH/Ucg5tLUWY8EKlrDJXpJi91CXUiPdmPAvm07sS744a/cMejwaH+RAsaEyN4up6lym3ha7EY1fjr2QGLo/KlqLUPgD3ahDTa4gCW9vlbIjp7M0O1Lqxr7sTeexAbMfCNSq7WZtOp/EwTJ/gGhAGEHGdy9j9A36Y=",
                     2072285130
                  )
               );
               InjectLog.failed(
                  S.d(
                     "j7MfTzB7GJC0N+JxwPpw2GQpa3Az18qSS6bJj3ncLLPziI34T0z19mAAD2uryxyKO5Bck6wqq7njKIrwo2HlA/GhwRsFXYIAZHpFpDGyHhty1RiQw7d/m1GwQVSp/NDPZxM2vYR7TkYN7yxGAbl2yQm3o9cyrGUYdJ88XpfFJYX3cW+XRQE=",
                     -1613302199
                  )
               );
            } else {
               retransform(var0, var4);
               InjectLog.out(
                  S.d("Sq0m9V95OhC3fqHULw9207fgkQR8yC1KdjU2G2XK", 112752771)
                     + var3.appliedCount()
                     + S.d("2DuOZrxTpPiUm0Rzb3AKEQMXTDPtcMGajHiu9Po2iKUFNCzg", -1386772189)
                     + var4.size()
                     + S.d("XO7OJUJ9ve4j24MbK0fMikvUmtLk+Q==", -1029254424)
               );
               var3.report();
               InjectLog.progress(18, S.d("FixOQw1wILG19eh8piqUMTXKwsOfmfxiqahYEEHS", -811753235));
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
            S.d("V3X//1XBuCtI6aYc4+hB0NN5Hx3dp72jD3MuPsTg8/AopKq1sCZQnjgUpUYTj7YVxJVZHHb7fuzTvlKnGaQtM5xczuQ=", -1014798117)
               + var7
               + S.d("jpmTcW8JYS9kfdxgSb6eWvMo37kkUCSkGc8qhZIRdXT32xMpkpuRsB+V0n8siw==", -1630369703)
         );

         for (Class var4 : var1) {
            try {
               var0.retransformClasses(var4);
            } catch (Throwable var6) {
               InjectLog.err(
                  S.d("21cbJRZkJ7NN98yDukkK71yNobWvzUaJC1UM7Heg0QHG5xYlk4sKDzPInHu+Lu79nGWYBM/KupsEMHDy", -882355251)
                     + var4.getName()
                     + S.d("Q5zF5A==", 1873119120)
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
                  "epRoxoOgOx6YOnrx13U0YDNxXtC2RjVIdRJcQ2qVuEC3p+FzpBQPLn7EzbGQ9bnzhLJ72Rq4olyD2FjillYylXOXCdu3M04FPyFGT8LMzuq640B7DAIVoZSq4WPe4Zz6NexqUx8K",
                  1656184448
               )
               + var0.size()
               + S.d("u7fm9EaX0U3DXl7tWiZgIec+YPExww==", 2062095100)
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
            S.d("Q7KaIKdaeb1mE/EitHNYT5JTPXqw4OIhGkPlePlkETTiTVMCIYTvEgIe+i/O2cOEiidqppRRB8PKIZOQ7dU=", -1097292989)
               + var2.size()
               + S.d("USB86aC3UXtIQeLdfiVBMZBRbVRG4w==", -1326800143)
         );
         ave.A().a(new Runnable() {
            @Override
            public void run() {
               Uninject.restore();
               InjectLog.done(S.d("lHE04DKACksOopTIsER0C3atVww8oT9tl/5FEA==", 113847729));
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
      final ave var0 = ave.A();
      if (var0 == null) {
         InjectLog.err(
            S.d(
               "4Qr76UIWc4ukAVdDYWdxtyV+IComx3TMxV/CJicaGnUprjr+sLqQeM5DfACPho9s6Yk1anm9HmB9Q/oeEOM/hNFgHV9LZrljy4DXxos6DPgwjC0f6uxYRU/m3U522SJX92TOhQaV",
               -1170995933
            )
         );
         InjectLog.failed(
            S.d(
               "17Mj2dVwJXqdP23Wn7RzKy7ZnZLGKXzP74FU743+QW8o0icWi5yRB4kuXYorXMwdutnl74qbU5eFRo8rDKlajhfzDt87HlVIFwQ2KplnYYJmW77GmpesLeiI3jzkTx6U4FE5VbvFawLlvw==",
               1137907351
            )
         );
      } else {
         InjectLog.progress(20, S.d("jZo2WvgzlfEqxRRqpQuDFO9UfqNATFsIzV2fZZ5KKgZ1QEiJhXZWGA==", -1233417053));
         StartProgress.watch(new StartProgress.Sink() {
            @Override
            public void step(int var1, String var2) {
               InjectLog.progress(var1, var2);
            }
         });
         var0.a(
            new Runnable() {
               @Override
               public void run() {
                  try {
                     InjectLog.progress(22, S.d("jaBRVUfUKUTxw63USP3SxbAYrCDyRKKi+oGccA==", -705016544));
                     SnowyLunar.start(var0);
                     ModuleHud.injectWelcomePending = true;
                     InjectLog.out(
                        S.d(
                           "SQbLNBhccgR5iwUbv1RtjANk8TRyHQzL9/XAgDWf1NbuQgwQQetNTy8/sAzNHu+2sA3Fc+PJ3IxPSJHGCh+vxFjSctljBo7pTdQmgpb2utF0IEirdDqgQX5ONddCVXNxqs4U3GdhApawxo58bgWSpzuDUm+7jJl+E8px7g==",
                           1976957566
                        )
                     );
                     InjectLog.done(S.d("V3BgprzUjR81RXD4mpZ6lg==", 349169318));
                  } catch (Throwable var5) {
                     InjectLog.err(S.d("WAnCCBEAhSjVbNP8wSvrwxHFYEIOekEx9aAaxt5ESyOGHIXT2fj1bEeNcKIXoqiEErI=", 2031409471) + var5, var5);
                     InjectLog.failed(S.d("KawyL+xJdTBs1KjqBI8hcJt+BOwcH+qekfbZWt2NCzOdVU9FtcxJvFx3/t9sxQ==", 2132130142) + var5);
                  } finally {
                     StartProgress.watch(null);
                  }
               }
            }
         );
      }
   }
}
