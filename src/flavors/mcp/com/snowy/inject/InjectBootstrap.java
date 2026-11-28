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
               S.d("zK6Dayti7q8qMnOREcaBy1Ats+IVaSH1KufQM0/LulQD5yH/peMFHmFqXi4oXNDVjmPfr6fxJPjMWDGkn9Km+aF/kn38TFbLCkqMN9JE9/c=", 2134040929)
                  + Licensing.status()
            );
            InjectLog.failed(S.d("VnatxMM2yZOuwdU4HfKRzlAtGLFvRFPWMPmySNu0", 1489143543) + Licensing.status());
         } else {
            InjectLog.progress(13, S.d("DobXITYfYMbsPrzhqFqKR7ECZzAriav7ht3LtvR3b4U=", -1826235475));
            Names var7 = Names.detect();
            Names.useRuntime(var7);
            InjectLog.out(S.d("pHqrsWctky1/gkBglrSDGdhP+8JNC6ZD3BvRc6axBFpRXVSZYoLdeWX/k+mNbBW8+R1bdug8cxw=", -1060335748) + var7.describe());
            GameTransformer var3 = new GameTransformer(var7, HookTable.hooks(var7));
            var0.addTransformer(var3, true);
            List var4 = loadedTargets(var0, var3);
            if (var4.isEmpty()) {
               InjectLog.err(
                  S.d(
                     "irreBLoK7WHWMiaOrBI4FcSfHlk1IhQL+zanxNeDN1bYf7QemrwHSmj/vDQ99cvtjkoIerCLabaYvm+eX0YElWyqcMEQnt67pnpIG+/Jjwt6oiFgL06ea2Vzhs6D5aQgjHNf7j7SGgbUxFJ15d9nbZnOxEkAfjLThldB3qmBJPWykPtEiQSVzCfpq5wuyzmvLSZoJB8JFBkbYYndm2kwIoFUFKOpJCxWrPxOIViUL+QQXEjfqn9fT9rTOr/cKueJZjs77A81WXkNlCoAaBcFQzSPMY+2GJNl",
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
                  S.d("+2SUO5Jeek3J0ikvnajl5AdSJVAbtufyMfRVRg==", -1503199066)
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
            S.d("bVPz0yhgQRtOxyScqY0D+Xy88UtBWlRHzjJV5UPfbloPewRFUOx3pbEst0R6ftZzATE2BkoztyzF6IxmY2pVCgO+", -1709264286)
               + var7
               + S.d("I3RE7QKXMxuvpgEpiyl+xSpAmGZUkuwbuWU3WEYQyMf6TZGLNSKsmt4PotRcLw==", 1657538161)
         );

         for (Class var4 : var1) {
            try {
               var0.retransformClasses(var4);
            } catch (Throwable var6) {
               InjectLog.err(
                  S.d("+Zd7ngUzDgg+DvQ8AmlJvy1zaU6pyV8OO55ZoLqBC1F9nEvdTy8zDZBY/hTCnuFK/8JWqwi/svYi7A==", -1319309930)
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
                  "D7MXXVj6e4C46muUmY/LLUD4ITXFdjpQyV7pm/bOl/uM69p0lWrwb+mQurdgUFtdb0uREGlGov21jiaoQeQM5/kAveiHf9CqqJxOpex3MSDZxCIVp2lecQ3mIEPf1lSUr/9kVw==",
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
            S.d("p7fBehFIfPBinuJibWcJtWHQlVsUD4Yb1/9ad1kJbyC3RbX/dYSIlS02+ZNbjVyBJPLayfSwtWErTAa4", 1375373980)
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
               "luuBSXUXUsyCD5bm3VQGGSDesc9LcNFgvWRn+vH2P5X/3+35KT/Xbznn07FGBS/RtE29C1sSYuo1FRLNNoVDJbIwfzE/8uBDleIaS6+/2DSCgZkyzXnb3xyRORSXJzSmmxFPow==",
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
                     InjectLog.progress(22, S.d("hANYgGuCI3eQF53+iwwEniJ81RYWXEDr/SQ=", -109098685));
                     SnowyLunar.start(var0);
                     ModuleHud.injectWelcomePending = true;
                     InjectLog.out(
                        S.d(
                           "ZEWbYqIMV9T2aO3MZdx0FnIKcvK3vU+ysXHkBL9dGnJdUeLbvMoesnBZWbrYDSDcUKdX9nC/kTX0gcYMDpgulQum2KNSK3PQUQ6VE+i3Gi81wMLEV7wIcn3vTohx5ynLHE9hUSzIKnXY/wmiYFIh4dRyTYdg69Rq",
                           163526113
                        )
                     );
                     InjectLog.done(S.d("cuylieyaQ3r+3fAdrvLOxw==", -689445899));
                  } catch (Throwable var5) {
                     InjectLog.err(S.d("PDrY8H6sekocG1arqIKI9kyaXGb7+rXEa5pAQyjmPTicEytNE1Drsq84VX3l+SiJ", -148554725) + var5, var5);
                     InjectLog.failed(S.d("6MpyzpudPqNCzXLB5ecZx9eNwXtqMplUQdXtP4d8/c/fO4b88Xws0bHgsJc=", -1100968794) + var5);
                  } finally {
                     StartProgress.watch(null);
                  }
               }
            }
         );
      }
   }
}
