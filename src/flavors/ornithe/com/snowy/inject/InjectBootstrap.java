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
         InjectLog.done(S.d("cVaPmhQ6Ju0eqDsrAvROIV7cNDxG7gdzkhvciS437R4=", -2031415076));
      } else {
         installed = true;
         InjectLog.progress(11, S.d("X4OD/UMwBRcUDMkqOV3qTsteGpje4YI8WfPpUsUEI/bB8Owwegx1dErr", -796122313));

         try {
            File var2;
            try {
               var2 = Minecraft.m_20213497().f_25803373;
            } catch (Throwable var5) {
               var2 = Licensing.defaultGameDir();
            }

            Licensing.enforce(var2);
         } catch (Throwable var6) {
         }

         if (!Licensing.ok()) {
            InjectLog.err(
               S.d("FmG85Ji8KrZWZ+Jus3kuoAFNdhlKURAep4TBzy5Apm2XvNdGFuxIdpbyE64WAWwI6wgRcW74TGVHk6j6Cfa+51D9rvtCxXn8xqM7pO9D6oA=", -1839696737)
                  + Licensing.status()
            );
            InjectLog.failed(S.d("Kw046abIIJfTkOPAjIMZ6PZzdUTZs60wPFVwZK62", 835282514) + Licensing.status());
         } else {
            InjectLog.progress(13, S.d("dGGIeHwym7G1Pavmah4cJVVgRAQ1Qrjq4cni7yt86/o=", -664631981));
            Names var7 = Names.detect();
            Names.useRuntime(var7);
            InjectLog.out(S.d("xay8PumlKP91WZ4X46NpOVtmfzzuXUVgSfv51o/5kYp8RQfn/82BNpY8bfdgrOts04bMycmlIkA=", 1241997832) + var7.describe());
            GameTransformer var3 = new GameTransformer(var7, HookTable.hooks(var7));
            var0.addTransformer(var3, true);
            List var4 = loadedTargets(var0, var3);
            if (var4.isEmpty()) {
               InjectLog.err(
                  S.d(
                     "fnhFrW7esJokkYHADMcJRL+vG0yOJ1VxNYfk/v6MxwU3/FDwWMLejwIG23XtRqaTG+VmlwNIFAGQA6eMP6K/ANzxp/HtaHJoaYjkS8sK2ny+xkWSFjzmVy7getvy33by1IZeg37/1zezQ4C5tRfZ4ybrdsMJHfgnf8AWdqo+8OQ+DHTmenTje94yLswFXPBHvQuACMrYxzgT7kDZNQwpRFmSV9n2iCxhe71e0n8MseF2MEZcOxKgSBWBaYN+NCb29psnDJ6r98lEArXZ2cL45/ZmrjyF+sCH",
                     1838785334
                  )
               );
               InjectLog.failed(
                  S.d(
                     "shvkA9oyXbv5kEcOTJBBBX7uFgnvs5yR0e26b/SGe6tfG5cSkLNbdmq+4dajjw88ltQlj8tkcu4NbWvXZvsQUDtNZ+UX022QJijaXK9vWREmIjILuquOs9jDmaXy/Ra+C2eIuQVSEFJN3X4z69f+dRpOdB+wAyqBkcjUMXbRvv0KsN/9aGs=",
                     -1402124803
                  )
               );
            } else {
               retransform(var0, var4);
               InjectLog.out(
                  S.d("uJzM81SC04yD7j3XLGsLY332mhZen8bfSiU0Eg==", -1135977033)
                     + var3.appliedCount()
                     + S.d("dngZlxvJ58+TWuZI0Y9JmK+0MXgKHhRbbSM8AuSvQAOFmcWg", -197205584)
                     + var4.size()
                     + S.d("vtPLBZyZsUOxNyjva/mKr6/udTW8Mg==", 1732250157)
               );
               var3.report();
               InjectLog.progress(18, S.d("TNXupxagRIUzCBfTBB/owrvcNTPTywtoLReS1Vtx", 1654504869));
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
            S.d("qeiDivqyJjo7qN3tmIzCX4M6JCz3DtskwC/L6k575KF8ztCgG2M6V7zl7s1K0JVoCEuEdgBrVoidnmeLqUFYi+Xd", -519846242)
               + var7
               + S.d("Tsu5//WjVMAlyC08uqjX7IG5hwy7G3FvfR9ioDT6M9dxW8ZTk04YpPY2EcBEXA==", 5497870)
         );

         for (Class var4 : var1) {
            try {
               var0.retransformClasses(var4);
            } catch (Throwable var6) {
               InjectLog.err(
                  S.d("XBXkYvggaYUA3ANI7of9t6PqMC2o4LGHOfPf91NEew/LxPsaLEVT9VY0SP66mmjjODok8tUTj7Kygg==", -1891872807)
                     + var4.getName()
                     + S.d("N8ph9g==", 1876099764)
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
                  "0OnI9XZTqzggGTcbunO1mDzNcERMJnwr1Sd8KIEuCvGFtWMr5jY9RArpVBNXfGiK4n0SzXBzfbWT5SZZAtCsxVcIFfkH31ymKH8VAoEgKKSAtoELjlgrAQtvP9rKSSac+uMNAA==",
                  -1280977044
               )
               + var0.size()
               + S.d("1w881D5V4WwweL0zQwTqCNMcVfrAuw==", -158856219)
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
            S.d("OnLRDfvziinuPC+q9q1ZmCSx/mzR7/w2EjCK7ytDM/iAWY5AJOLgGn8v/3insv+VKtC0saXLrB+vAuIT", -1488949952)
               + var2.size()
               + S.d("NDXZ0Gjmz6JvzakpQtjZFOjUWjBEzA==", -1037176139)
         );
         Minecraft.m_20213497().m_78135006(new Runnable() {
            @Override
            public void run() {
               Uninject.restore();
               InjectLog.done(S.d("YDrqoL5F1NqzJ7xF+uC6mID1JujgKt2mmOne8w==", -92931782));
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
      final Minecraft var0 = Minecraft.m_20213497();
      if (var0 == null) {
         InjectLog.err(
            S.d(
               "KgQSZMbiu376RdtGg8UWfTo2JS0K0z7ZKoAnYe7lf/QCwjcNPfZgq+ajsv29ThNODA+HF+f7QuBqcNkeode4U3MtMABnKhVzXjqW729L5xoXFroz25ISnbJ4VO0giomkWGKHoQ==",
               1367697892
            )
         );
         InjectLog.failed(
            S.d(
               "TV8J3q1OO3+eYDh7u40dXewP5gWZlIrS8p8Xrhum+9RJMviIBYdXT8qazVtBTNDetn2rV1nf4hcjaeDvNaWjme8R5oIZVoNxKAhaLawwOQtJzqTS0u9KIjQV8Up97u1vYZ9s70RiPin8ng==",
               -1389158690
            )
         );
      } else {
         InjectLog.progress(20, S.d("bqn2a5x7efjcyNDxsCz7XA4NioeGcYr7ginR1U9fDGp9J5uq0TcQZg==", 1768088011));
         StartProgress.watch(new StartProgress.Sink() {
            @Override
            public void step(int var1, String var2) {
               InjectLog.progress(var1, var2);
            }
         });
         var0.m_78135006(
            new Runnable() {
               @Override
               public void run() {
                  try {
                     InjectLog.progress(22, S.d("EjedSsI7lff43cXyU2jIKJUWWEJXCc96Dn0=", -1446079935));
                     SnowyLunar.start(var0);
                     ModuleHud.injectWelcomePending = true;
                     InjectLog.out(
                        S.d(
                           "6OhDxUgULb3HQJYm3VmweyNPfRXOm/u6o4QgKDRbjldGigi2MZXWHEAfZ/7QVtJxdwjtmxQbvNNuUi2VUXlXZt9meoLABa8QT44WbUTf7K+3rcKq771AU24plcfqUw9FxbQPNSW0h37TcEeYYgVEA7Pw4v+uy4Wq",
                           -932507620
                        )
                     );
                     InjectLog.done(S.d("2SJO6WLTXSe+MOGDtWdfTg==", 1819434258));
                  } catch (Throwable var5) {
                     InjectLog.err(S.d("yUarwRC5ri3OBkFseaARDVqNntLd5Xdv7vjh8i9ebIr7/JbIlXVhHSn4m4cMa1jC", -270418172) + var5, var5);
                     InjectLog.failed(S.d("Edg99zhqOD/AMIHcxORnCdjl5x6gCV5TaAF4dCV0/COhi/kzInb0ghqBWUo=", -1890946182) + var5);
                  } finally {
                     StartProgress.watch(null);
                  }
               }
            }
         );
      }
   }
}
