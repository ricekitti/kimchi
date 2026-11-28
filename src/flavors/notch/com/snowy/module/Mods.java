package com.snowy.module;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.util.StartProgress;
import com.snowy.z.Recovered_1a;
import com.snowy.z.Recovered_1e;
import com.snowy.z.Recovered_1m;
import com.snowy.z.Recovered_1n;
import com.snowy.z.Recovered_1q;
import com.snowy.z.Recovered_1t;
import com.snowy.z.Recovered_1v;
import com.snowy.z.Recovered_2;
import com.snowy.z.Recovered_24;
import com.snowy.z.Recovered_29;
import com.snowy.z.Recovered_2b;
import com.snowy.z.Recovered_2l;
import com.snowy.z.Recovered_2y;
import com.snowy.z.Recovered_31;
import com.snowy.z.Recovered_3a;
import com.snowy.z.Recovered_3b;
import com.snowy.z.Recovered_3c;
import com.snowy.z.Recovered_3f;
import com.snowy.z.Recovered_3m;
import com.snowy.z.Recovered_3n;
import com.snowy.z.Recovered_3q;
import com.snowy.z.Recovered_3v;
import com.snowy.z.Recovered_40;
import com.snowy.z.Recovered_44;
import com.snowy.z.Recovered_5;
import com.snowy.z.d;
import com.snowy.z.k;
import com.snowy.z.m;
import com.snowy.z.u;
import com.snowy.z.x;
import com.snowy.z.y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.apache.logging.log4j.LogManager;

public final class Mods {
   private static final List<Mod> ALL = new ArrayList<>();
   private static final int MADE = 29;
   public static final Object WATCHER = new Object() {
      @SubscribeEvent
      public void onClientTick(TickEvent.ClientTickEvent var1) {
         if (var1.phase == TickEvent.Phase.START) {
            for (Mod var3 : Mods.ALL) {
               var3.checkSwitch();
            }
         }
      }

      @SubscribeEvent
      public void onRenderTick(TickEvent.RenderTickEvent var1) {
         if (var1.phase == TickEvent.Phase.START) {
            for (Mod var3 : Mods.ALL) {
               var3.checkSwitch();
            }
         }
      }
   };

   private Mods() {
   }

   public static void makeAll(Configuration var0) {
      if (ALL.isEmpty()) {
         add(new k(var0));
         add(new Recovered_3a(var0));
         add(new Recovered_3n(var0));
         add(new Recovered_3c(var0));
         add(new Recovered_2l(var0));
         add(new Recovered_44(var0));
         add(new Recovered_3v(var0));
         add(new Recovered_5(var0));
         add(new Recovered_1n(var0));
         add(new Recovered_3m(var0));
         add(new Recovered_1q(var0));
         add(new x(var0));
         add(new Recovered_1t(var0));
         add(new m(var0));
         add(new Recovered_1v(var0));
         add(new Recovered_31(var0));
         add(new Recovered_2b(var0));
         add(new Recovered_1e(var0));
         add(new d(var0));
         add(new Recovered_3f(var0));
         add(new u(var0));
         add(new Recovered_1m(var0));
         add(new Recovered_24(var0));
         add(new Recovered_3b(var0));
         add(new Recovered_2(var0));
         add(new Recovered_3q(var0));
         add(new Recovered_1a(var0));
         add(new y(var0));
         add(new Recovered_2y(var0));
         add(new Recovered_29(var0));
      }
   }

   public static <T extends Mod> T add(T var0) {
      ALL.add(var0);
      StartProgress.step(55 + Math.min(20, ALL.size() * 20 / 29), S.d("pysOgpLqcmX8vXh2Z6m2j2jxN2XnGnPCelnpfG6w", -376198828));
      return (T)var0;
   }

   public static List<Mod> all() {
      return Collections.unmodifiableList(ALL);
   }

   public static <T extends Mod> T get(Class<T> var0) {
      for (Mod var2 : ALL) {
         if (var0.isInstance(var2)) {
            return (T)var0.cast(var2);
         }
      }

      return null;
   }

   public static boolean on(Class<? extends Mod> var0) {
      Mod var1 = get(var0);
      return var1 != null && var1.on();
   }

   public static boolean onSend(ff<?> var0) {
      for (Mod var2 : ALL) {
         if (var2.on() && var2.send(var0)) {
            return true;
         }
      }

      return false;
   }

   public static boolean holdsAttackClick() {
      ave var0 = ave.A();
      if (var0.h == null) {
         return false;
      }

      for (Mod var2 : ALL) {
         if (var2.on()) {
            try {
               if (var2.onAttackClick(var0)) {
                  return true;
               }
            } catch (RuntimeException var4) {
               LogManager.getLogger(S.d("o3nQUVxESuI8gQ==", 607971936))
                  .error(S.d("vRHjtnsE7+iVis9ErI1oB0VmyKcp0t6fxq3aqLLaYaYlG/VIE0l21A==", -1258287182), new Object[]{var2.name, var4});
            }
         }
      }

      return false;
   }

   public static boolean holdsUseClick() {
      ave var0 = ave.A();
      if (var0.h == null) {
         return false;
      }

      for (Mod var2 : ALL) {
         if (var2.on()) {
            try {
               if (var2.onUseClick(var0)) {
                  return true;
               }
            } catch (RuntimeException var4) {
               LogManager.getLogger(S.d("bjEByPRLz2S/tw==", -661148936))
                  .error(S.d("/5A4CLW0jCF4KAJGk0j+N7zT91/ZfnuBA2mOcC/Cw54hhH1eU8IXnPjH6KYdc0tisg5D+Q==", -843624392), new Object[]{var2.name, var4});
            }
         }
      }

      return false;
   }

   public static void adjustInput(beu var0) {
      for (Mod var2 : ALL) {
         if (var2.on()) {
            try {
               var2.onInput(var0);
            } catch (RuntimeException var4) {
               LogManager.getLogger(S.d("u/YR9TXHdIuvrg==", 1860661648))
                  .error(S.d("4Z3KNcJ3nRxHJXZ0hSN0LAZorH2xU5hPm8JbFW7w3O2zaVyD", 1092322225), new Object[]{var2.name, var4});
            }
         }
      }
   }

   public static void beforeRenderLiving(Object var0) {
      if (var0 instanceof pr) {
         for (Mod var2 : ALL) {
            if (var2.on()) {
               try {
                  var2.beforeRenderLiving((pr)var0);
               } catch (RuntimeException var4) {
                  LogManager.getLogger(S.d("BT4OZvzYnaYoIg==", 941818228))
                     .error(S.d("0wurVKh3rwkk4lOixjnhtlq571pPgkUH/sbv4DCAkBDQgg==", -406488643), new Object[]{var2.name, var4});
               }
            }
         }
      }
   }

   public static void afterRenderLiving(Object var0) {
      if (var0 instanceof pr) {
         for (Mod var2 : ALL) {
            try {
               var2.afterRenderLiving((pr)var0);
            } catch (RuntimeException var4) {
               LogManager.getLogger(S.d("I2S98nCIrGePJQ==", -64986260))
                  .error(S.d("3OACoZH0Uwo5RFErmVX6fwyxp6ZGsmiERzxeW79NCK9dJQtpc1u3PIfA6NejKQ==", -1632973579), new Object[]{var2.name, var4});
            }
         }
      }
   }

   public static boolean hidesName(Object var0) {
      if (Recovered_40.drawingSilhouette()) {
         return true;
      }

      if (!(var0 instanceof pr)) {
         return false;
      }

      for (Mod var2 : ALL) {
         if (var2.on() && var2.hidesName((pr)var0)) {
            return true;
         }
      }

      return false;
   }

   public static void beforeMove(Object var0) {
      ave var1 = ave.A();
      if (var0 == var1.h && var1.h != null) {
         for (Mod var3 : ALL) {
            if (var3.on()) {
               try {
                  var3.onPreMove(var1.h);
               } catch (RuntimeException var5) {
                  LogManager.getLogger(S.d("VPRVQiGxLPJGdQ==", 166817245))
                     .error(S.d("rUTYcJUNaH1uV4vnMY4RBXLJl1/q1diB4Ldmxk+/n5Km6kpycHN0pi7367pIkg==", 680627964), new Object[]{var3.name, var5});
               }
            }
         }
      }
   }

   public static void afterMove(Object var0) {
      ave var1 = ave.A();
      if (var0 == var1.h && var1.h != null) {
         for (Mod var3 : ALL) {
            try {
               var3.onPostMove(var1.h);
            } catch (RuntimeException var5) {
               LogManager.getLogger(S.d("3CmQ9EXK00hNKQ==", 1011149522))
                  .error(S.d("l6rH1Hgx+AkIMyO1OL7HUtHdsNDnxJjQuRi1bIsA2TkcYUsEMMlxN70FNnk=", -1138325819), new Object[]{var3.name, var5});
            }
         }
      }
   }

   public static void sendDirect(ff<?> var0) {
      ave var1 = ave.A();
      if (var1.u() != null) {
         var1.u().a().a(var0);
      }
   }
}
