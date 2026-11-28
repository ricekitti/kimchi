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
         InjectLog.done(S.d("h0QmB0FaNjGcnROvkaIgnwXi1JnwphV/3FuY/3U8OCY=", 215747498));
      } else {
         installed = true;
         InjectLog.progress(11, S.d("GXsiVGhliCTdq08x3nYLHN9e7GBn0SyqTxvNE9aln72u0MOMjZfsUSfT", 958779151));

         try {
            File var2;
            try {
               var2 = Minecraft.getMinecraft().mcDataDir;
            } catch (Throwable var5) {
               var2 = Licensing.defaultGameDir();
            }

            Licensing.enforce(var2);
         } catch (Throwable var6) {
         }

         if (!Licensing.ok()) {
            InjectLog.err(
               S.d("zK6Dciti7qEqNHOkEY+B+FBis/gVJiHtKq7QPE/HulkD8SH0pfQFW2EjXi4oH9CajnnfqKfsJP7MVjHqn9ymt6F8knb8RVbaCkyMJ9IP97OlVzpK", 2134040929)
                  + Licensing.status()
            );
            InjectLog.failed(S.d("VnatxMM2yZOuwdU4HfKRzlAtGLFvRFPWMPmySNu0", 1489143543) + Licensing.status());
         } else {
            InjectLog.progress(13, S.d("DobXITYfYMbsPrzhqFqKR7ECZzAriav7ht3LtvR3b4U=", -1826235475));
            Names var7 = Names.detect();
            Names.useRuntime(var7);
            InjectLog.out(S.d("pHqrqGctkyN/hEBVlv2DLdgB+8FNAKZK3ArReaarBFRRCFTeYtfdOGX8k+2NIRWq+Vhbcehjc0gO18ah", -1060335748) + var7.describe());
            GameTransformer var3 = new GameTransformer(var7, HookTable.hooks(var7));
            var0.addTransformer(var3, true);
            List var4 = loadedTargets(var0, var3);
            if (var4.isEmpty()) {
               InjectLog.err(
                  S.d(
                     "irreHboK7W/WNCa7rFs4JsTQHhc1JRRE+zGnwNfMN0nYPrQYmroHXWjsvHE94suhjkgIZbCZaaCYvm/bX1QEx2yucJMQl970pndIEO/Njwt65yF9LwueZmUthpqDqqRojGJfpj7QGkfUzlJx5ZJnZZmPxF0APzLEhhhBxKnOJOOy1fsGiQeVjSf9q90u3DnhLSxoPx8BFAQbJoncmycwP4FVFPepOCwCrO5OJ1iBL+MQWEiEqi9fL9qcOoXcLeeUZj074g97WXcN2ioDaBwFSjSeMYm2CJMu7A3wHw==",
                     -1178381316
                  )
               );
               InjectLog.failed(
                  S.d(
                     "4tV576jWKcUzpsmHicx9o9apdRFcjHDO8wyxgvYZQBBcgpMIJs9uyrMATxl8ghpI5cQKAXeOYLTfzPriBgoGFXtTpjXg8+YWy4tHEiEaRPvtAXbaPkmkEJyCopYLMAALefE1WJVok/2viXJD6z5pINeLCpvBcN6sf8qUBv5K3VKLFlAv+Vg=",
                     843965680
                  )
               );
            } else {
               retransform(var0, var4);
               InjectLog.out(
                  S.d("+2SUIpJeekPJ1CkaneHl0QcdJVcbsuf4MftVAw5m5e0=", -1503199066)
                     + var3.appliedCount()
                     + S.d("M/aporen92veU94csW9aFztaXvKtFaopieMcbDITt6AOtOax", -1760092674)
                     + var4.size()
                     + S.d("Gy+zwmreNOHXHBsfppAo7yZWiBUK5Q==", 343947663)
               );
               var3.report();
               InjectLog.progress(18, S.d("bSTH4Bb61aAHrUL+vaatmKOTRGzjon4jvZmaOXC2", 261567493));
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
            S.d("bVPzyihgQRVOwSSpqcQDxnz98V1BWFRbznFV/0OablwPbARQUPB3t7Ekt1h6atZxAWM2DUpytyPF5YxqY2JVTwPyNsCAhg==", -1709264286)
               + var7
               + S.d("I3RE7QKXMxuvpgEpiyl+xSpAmGZUkuwbuWU3WEYQyMf6TZGLNSKsmt4PotRcLw==", 1657538161)
         );

         for (Class var4 : var1) {
            try {
               var0.retransformClasses(var4);
            } catch (Throwable var6) {
               InjectLog.err(
                  S.d("+Zd7hwUzDgY+CPQJAiBJgS08aVipyl8fO9JZqrrOC0t900vbT2ozC5BP/gHCguFY/8pWtwirsvQivq/KNyA=", -1319309930)
                     + var4.getName()
                     + S.d("799H0A==", 419819216)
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
                  "D7MXRFj6e4647GuhmcbLBUC2ISnFdjpTyVXpkvbfl/2M+9orlS7wIenYuqZgGFtfbwqRGmlCore1mCavQfgMsPkBvb+HctDlqJtOr+wzMSzZlyJcp3heMA3nIEnflVSWr7FkHsn1+b0=",
                  -2895655
               )
               + var0.size()
               + S.d("F2J9G36t+1SzbM1yeGD+fcuIY6DsVA==", -1673259145)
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
            S.d("p7fBYxFIfP5imOJXbS4JgWGelVgUBIYS1+5acVkZb2W3QLW4dYSImy05+cBbw1zTJL3azvS0tWsrQwb9B21KJQ==", 1375373980)
               + var2.size()
               + S.d("Gn+FAgpsKfy8GsReo2+sXXK9naLW0A==", 691182827)
         );
         Minecraft.getMinecraft().addScheduledTask(new Runnable() {
            @Override
            public void run() {
               Uninject.restore();
               InjectLog.done(S.d("c/V4y1L6/f+J5mK6mv5ZNPVLMYtKwTCVlUrwAQ==", 765917092));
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
      final Minecraft var0 = Minecraft.getMinecraft();
      if (var0 == null) {
         InjectLog.err(
            S.d(
               "luuBUHUXUsKCCZbT3R0GCSCXsexLfNFtvXNn+PHiP4D/me3kKXHXdTn906NGHy/TtEa9SFsZYqU1DxKCNoNDYLIjfzA/6uAclbsaE6/+2DmCjpkzzWPbkByWOUCXNTSgmwRP/4p5ni0=",
               259994056
            )
         );
         InjectLog.failed(
            S.d(
               "Wo9NZmCg778WTBb2xyKaEP95rcwwBFbWjwqrT9sdf8YomflmFbY/J9p/3FNH0QmBznHPkxx/DJTCSr+9X14ZKK824rPLY6/qWyQgytzjnrUb2qXdzqeJ2vebdP14Y/8W9a4E/fiX7ra2ew==",
               1624269432
            )
         );
      } else {
         InjectLog.progress(20, S.d("chg6/uK2iPmCcllvuG1K1xA8XAluYIySkb0AtCjTBF4PEO+yNjvVaw==", 2043249648));
         StartProgress.watch(new StartProgress.Sink() {
            @Override
            public void step(int var1, String var2) {
               InjectLog.progress(var1, var2);
            }
         });
         var0.addScheduledTask(
            new Runnable() {
               @Override
               public void run() {
                  try {
                     InjectLog.progress(22, S.d("hANYgGuCI3eQF53+iwwEniJ81Q8WXEDl/SISdpTY", -109098685));
                     SnowyLunar.start(var0);
                     ModuleHud.injectWelcomePending = true;
                     InjectLog.out(
                        S.d(
                           "ZEWbe6IMV9r2bu35ZZV0OHJecuC3u0+nsWbkFL8WGjZdMOKLvOAerHAcWaDYRSDNUO9X0HDzkR/0jsYODrwuqwuo2NZSFXOZUQ2VEujjGi41lMLeV+gIan2qTppx4CnbHENhXCyGKn7YrQntYA8hs9Q0TY9g59Qp0AF62tCeJ7c=",
                           163526113
                        )
                     );
                     InjectLog.done(S.d("cuylieyaQ3r+3fAdrvLOxw==", -689445899));
                  } catch (Throwable var5) {
                     InjectLog.err(S.d("PDrY6X6sekQcHVaeqMuIzUzbXGn797XIa5JABij2PXecRytREwTroK8+VWjlsSjd/NalGg==", -148554725) + var5, var5);
                     InjectLog.failed(S.d("6NNyzpuTPqVChXLO5aYZyNeAwXdqOpkRQcXtcIco/dPfb4bu8XosxLGosMN7IxLF", -1100968794) + var5);
                  } finally {
                     StartProgress.watch(null);
                  }
               }
            }
         );
      }
   }
}
