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
               S.d("6b6PnIH2FbgXUa9FOlLT2+hdVSfWqZeJeBldHlI33j+R1ZBGq0yY5ejfYGVpOymyY2xZz1S8T5168azw7SCtOr4Iwda5RBQs/bWZll+7Pp7qw9JA", 956345245)
                  + Licensing.status()
            );
            InjectLog.failed(S.d("ITzaG8zk5cWjpsMBI1CErGuHX2iDxDCBGHBmTdFZ", 760635095) + Licensing.status());
         } else {
            InjectLog.progress(13, S.d("ps4BHIffD7qWhuKBjJmJVgTyb+1UT62DZhum90trGWQ=", -544658686));
            Names var7 = Names.detect();
            Names.useRuntime(var7);
            InjectLog.out(S.d("6jCMe3onDiIA8kSdGI4TQVtUQYc0o37f6x21Iu3z2Lgdryd5RHLaAYq80A6IlMsERI7ap4tqVEXWeIgv", -164831675) + var7.describe());
            GameTransformer var3 = new GameTransformer(var7, HookTable.hooks(var7));
            var0.addTransformer(var3, true);
            List var4 = loadedTargets(var0, var3);
            if (var4.isEmpty()) {
               InjectLog.err(
                  S.d(
                     "PWyLEyUPCgPui+PY7WFKnmK3n+XhLZGe5oiwfgzgGtTlWiR+KcrWSf/1DfYNnxtLs6dAKJALrRyRzgSgFYrzbySBvg0aWoc7U8of7/S6KOY5JVzHNjnFmOah6C1F+9ZCzgBEEvVZg9xLV2YwEKFrSZWkJiN1EXV7PZePA/mv7pC7oYa4cIKjh6H5RBgaQSM9upWly237a6MY2vij2UiLpPK/qK4Pzz2JhDPa9wCF9v9bIzp+Mx21IKwF7uXeYBAHMfGNTa7fZpSptUwUJ/wGiwGCHHBy5z9B3+wnMA==",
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
                  S.d("Sq0m7V9+OhK3aqHFLzt2rreokQN8yC1Odjs2GmWOYzg=", 112752771)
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
            S.d("V3X/51XGuClI/aYN49xBrdM7Hx7dsr20D3gudsSy8+cotaqzsDVQkTgJpVMThrYIxIpZUXa9fuvTtlKiGa0tMpwYzuwfgA==", -1014798117)
               + var7
               + S.d("jpmTcW8JYS9kfdxgSb6eWvMo37kkUCSkGc8qhZIRdXT32xMpkpuRsB+V0n8siw==", -1630369703)
         );

         for (Class var4 : var1) {
            try {
               var0.retransformClasses(var4);
            } catch (Throwable var6) {
               InjectLog.err(
                  S.d("21cbPRZjJ7FN48ySun0KklzOobmv10aQC10MqHfu0QDG/BZxk9kKGDPZnH2+Pe7ynHiYEc/DuoYEL3C/rH8=", -882355251)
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
                  "epRo3oOnOxyYLnrg10E0HTMkXsu2QTVPdRZcTGqTuFe3tuFypEoPNH6Qza2Q+Lm2hPV73xq0olSDmli2lgUy2nOPCcK3fU5GPy1GRMLNzq+6qkBhDFEV45Sp4WHe6ZyxNaVqVB9ENPI=",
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
            S.d("Q7KaOKddeb9mB/EztEdYMpIaPX2w5OIuGkXlb/l1ETXiCVNDIYLvFAIW+ijOjcOeim9qoZRRB8fKL5OR7ZHemQ==", -1097292989)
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
               "4Qr78UIRc4mkFVdSYVNxyiUTIA4mwHTHxVnCNycJGnIpvDqqsPOQf85efAePk49j6YQ1bHn4Hi59QvoFELc/1tF3HVtLY7l+y8LX3Yt5DPowgy0f6u1YXk+y3R123iJC93fOgwbPapU=",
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
                     InjectLog.progress(22, S.d("jaBRVUfUKUTxw63USP3SxbAYrDjyQ6Kg+pWcYfUs", -705016544));
                     SnowyLunar.start(var0);
                     ModuleHud.injectWelcomePending = true;
                     InjectLog.out(
                        S.d(
                           "SQbLLBhbcgZ5nwUKv2Bt8QM38TNyCAzY9/PAkTWe1JzuTAx/QdRNWi80sELNSu+qsADFNuOq3KNPTZHMChev6FjAcsVjb46+Tcomn5bqupl0aUi2dD2gEn4FNdlCSXNqqsUU22drAtKwiY5hbleSqDvfUmq7iplkE9BxqFE7Pts=",
                           1976957566
                        )
                     );
                     InjectLog.done(S.d("V3BgprzUjR81RXD4mpZ6lg==", 349169318));
                  } catch (Throwable var5) {
                     InjectLog.err(S.d("WAnCEBEHhSrVeNPtwR/rvhGDYEUOckE09akax94AS3eGB4Wc2av1a0eYcLEXpKjKEqj8VA==", 2031409471) + var5, var5);
                     InjectLog.failed(S.d("KbQyKOxLdSRsxaijBMkhd5t2BOkcFuqfkbLZDt2WC3ydBk9CtdlJr1xx/pFs3y8o", 2132130142) + var5);
                  } finally {
                     StartProgress.watch(null);
                  }
               }
            }
         );
      }
   }
}
