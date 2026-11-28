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
               S.d("r36ECposnbIKxMnkxVYb6wT9Uj7n6BhSVf1htWvnbduXvwGxw9QJVFF2i9xhKEZbo6jdsrKf0ExXpxS4LUcChaLbuWbZMHNKwfk1Rku+OJsXtg==", -14534170)
                  + Licensing.status()
            );
            InjectLog.failed(S.d("QXOruIRYdeEueeSN7i1V9LXq2ojy3Sc2TD3vY+wV", -1705979643) + Licensing.status());
         } else {
            InjectLog.progress(13, S.d("o4PL4a8wJ8U2evG+PGIQVCuwfyS9wQuMzwIjq8JVYBg=", 255976020));
            Names var7 = Names.detect();
            Names.useRuntime(var7);
            InjectLog.out(S.d("R6ADlqcrvGkYMZQwLnAoI4yMRB85aA/JkV1bmi8QInto606l2SxC4USZBJy872RDD3Wpa67oLS842w==", 472266349) + var7.describe());
            GameTransformer var3 = new GameTransformer(var7, HookTable.hooks(var7));
            var0.addTransformer(var3, true);
            List var4 = loadedTargets(var0, var3);
            if (var4.isEmpty()) {
               InjectLog.err(
                  S.d(
                     "aq9ufabOZG6lJLmGQXlKN7huEJpoBvTVN8nBfc+7iieK+tb0h+As0TOgWeqTcFD02O99iMH6DZ3lU3cf7fENDZ9V8CvknAaedCYEcLsMK7lyITrOJr7A5bVwX6748yjBMYE1xBpo0Ofgt2cJa2WYg8yArWIzraW/lIeYM9sCBasIUE/Ptvl0gxQCTw9wYI1O36RG7Nn2MaYcHlUd7ezHMD52+1r3juJ492Vg+Smfch/X6kyQXD8bW48BTrZUyX8j+eZQMMcDKXPRDE0Y5CDDpEYUZPBLOeiE2DM=",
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
                  S.d("DG46jlvkxEO+NBRjME1WXRanskPLiVepHnPQ2jwE", -1670162293)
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
            S.d("ALSB+CutPtPv45Givw4ZDroELtG+JZwjyiJt3oK97ARs7z365hrq97QfJKU1moTnDhlUaarBKdW+sr3yEor6DMSaaXY=", 1038810274)
               + var7
               + S.d("muQRjqi20TDaF1Gi9L/INk8hB2xlPOdp/7ROmPGlcle4slz/aJ6pn3f5BQlmzQ==", 114226067)
         );

         for (Class var4 : var1) {
            try {
               var0.retransformClasses(var4);
            } catch (Throwable var6) {
               InjectLog.err(
                  S.d("Q/fDJihuEJe9vuOaFmQWcYyZpQdy+CGZIAsFAQo8Iwi0u16molxQM74xxDh+Q8d76c7ibP/2eBZsL5gH", 1969602619)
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
                  "nzWcAdJLvZoWTeAmIJF5k9duh5g2vVzPeWTLIC/vnwsud5OKv/i5Ssj0V4oHjLdWX83a1czUKhghmSp0lEeFixjAWV+RnvYH3L1GxM45fu7LgsA1igMxoKT22Hb7n+4+dXsTT8c9",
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
            S.d("pw2ZjdirPW8X9W6wM0kzftYVf5diZvSkA4UnfMuNQj1gqzM6nUqDdUW6R0KJBgVM0DfAq7x27Y/xJbglVYQ=", -1126718383)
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
               "38ZDauJqLNj5gjYJftlUspHZ8z/s6HsFXj3fj9CYhrIo00GXhry3WhoCCBr5zLIFb9cA4cqjE943BR1jeG1hfZTq65QMy0+QkmhIotPBYh6cR/Os0GekcceRKNT6HGhWw8eLhgcW",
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
                     InjectLog.progress(22, S.d("O+kZBcu4eFVQe9PO6gnMLfO1i57yvHtxWa1SVQ==", 1729596320));
                     SnowyLunar.start(var0);
                     ModuleHud.injectWelcomePending = true;
                     InjectLog.out(
                        S.d(
                           "i6sVEjmrWlp+iUrWVBmEMM4GEOTDghUIXIgyyzJxNeokOVotnq/PWxJESKAmwByTLFh6VoLaOt4exKAHzmkK1Inu/jaO93gMm1rzaWZmuy3nCnWIjUrWLJtN4mi5iYhvkp/pVuyUcon6OcR3DM9dgxJI5BzLrC1bSKeOOg==",
                           -919744452
                        )
                     );
                     InjectLog.done(S.d("hJ80xa0lJh0/5dZrt0wpvQ==", -1239532332));
                  } catch (Throwable var5) {
                     InjectLog.err(S.d("FIrK7rbkUQhC0dbF3jIg/87lWcuDQ5n4pNObw3Af+jTzWKy7RNs3+GSdALNg88ICuuE=", -1701857664) + var5, var5);
                     InjectLog.failed(S.d("8p6Z+4Ql/eAFhMzFBfHD1ZbMR8uh7NItlZKz8ivdERhKlylA4oXKo4b1iOERxw==", 825180712) + var5);
                  } finally {
                     StartProgress.watch(null);
                  }
               }
            }
         );
      }
   }
}
