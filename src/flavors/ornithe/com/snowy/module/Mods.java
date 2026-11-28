package com.snowy.module;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.util.StartProgress;
import com.snowy.z.Recovered_10;
import com.snowy.z.Recovered_19;
import com.snowy.z.Recovered_1f;
import com.snowy.z.Recovered_1m;
import com.snowy.z.Recovered_1n;
import com.snowy.z.Recovered_1o;
import com.snowy.z.Recovered_1s;
import com.snowy.z.Recovered_1v;
import com.snowy.z.Recovered_2;
import com.snowy.z.Recovered_24;
import com.snowy.z.Recovered_27;
import com.snowy.z.Recovered_2b;
import com.snowy.z.Recovered_2l;
import com.snowy.z.Recovered_2z;
import com.snowy.z.Recovered_30;
import com.snowy.z.Recovered_39;
import com.snowy.z.Recovered_3b;
import com.snowy.z.Recovered_3c;
import com.snowy.z.Recovered_3f;
import com.snowy.z.Recovered_3m;
import com.snowy.z.Recovered_3o;
import com.snowy.z.Recovered_3q;
import com.snowy.z.Recovered_3y;
import com.snowy.z.Recovered_3z;
import com.snowy.z.Recovered_44;
import com.snowy.z.Recovered_6;
import com.snowy.z.d;
import com.snowy.z.k;
import com.snowy.z.m;
import com.snowy.z.t;
import com.snowy.z.x;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_54206210;
import net.minecraft.unmapped.C_74425583;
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
         add(new Recovered_39(var0));
         add(new Recovered_3o(var0));
         add(new Recovered_3c(var0));
         add(new Recovered_2l(var0));
         add(new Recovered_44(var0));
         add(new Recovered_3y(var0));
         add(new Recovered_6(var0));
         add(new Recovered_1o(var0));
         add(new Recovered_3m(var0));
         add(new Recovered_1m(var0));
         add(new x(var0));
         add(new Recovered_1s(var0));
         add(new m(var0));
         add(new Recovered_1v(var0));
         add(new Recovered_30(var0));
         add(new Recovered_2b(var0));
         add(new Recovered_1f(var0));
         add(new d(var0));
         add(new Recovered_3f(var0));
         add(new t(var0));
         add(new Recovered_1n(var0));
         add(new Recovered_24(var0));
         add(new Recovered_3b(var0));
         add(new Recovered_2(var0));
         add(new Recovered_3q(var0));
         add(new Recovered_19(var0));
         add(new Recovered_10(var0));
         add(new Recovered_2z(var0));
         add(new Recovered_27(var0));
      }
   }

   public static <T extends Mod> T add(T var0) {
      ALL.add(var0);
      StartProgress.step(55 + Math.min(20, ALL.size() * 20 / 29), S.d("KcOYN7HacNsYurefzDJVlhaGR12MBEwueBtfLGMg", 112252804));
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

   public static boolean onSend(C_03562565<?> var0) {
      for (Mod var2 : ALL) {
         if (var2.on() && var2.send(var0)) {
            return true;
         }
      }

      return false;
   }

   public static boolean holdsAttackClick() {
      Minecraft var0 = Minecraft.m_20213497();
      if (var0.f_28396371 == null) {
         return false;
      }

      for (Mod var2 : ALL) {
         if (var2.on()) {
            try {
               if (var2.onAttackClick(var0)) {
                  return true;
               }
            } catch (RuntimeException var4) {
               LogManager.getLogger(S.d("XfT18SpeB2pKcg==", -1447004614))
                  .error(S.d("/vSgCvtaiy+z3olEIXo7sHBreJYE2XJKjp2bG5cgosM94EH1VOFokw==", -75227256), new Object[]{var2.name, var4});
            }
         }
      }

      return false;
   }

   public static boolean holdsUseClick() {
      Minecraft var0 = Minecraft.m_20213497();
      if (var0.f_28396371 == null) {
         return false;
      }

      for (Mod var2 : ALL) {
         if (var2.on()) {
            try {
               if (var2.onUseClick(var0)) {
                  return true;
               }
            } catch (RuntimeException var4) {
               LogManager.getLogger(S.d("OrxM3m7FiD49Sg==", 396393026))
                  .error(S.d("o0uz8vW7gnO/eYipaNC4uG9zKEvWUHAYVC2xCuqKT5dDJJKP214T6F6sqxTFzM5cUj7NHw==", 1674946630), new Object[]{var2.name, var4});
            }
         }
      }

      return false;
   }

   public static void adjustInput(C_54206210 var0) {
      for (Mod var2 : ALL) {
         if (var2.on()) {
            try {
               var2.onInput(var0);
            } catch (RuntimeException var4) {
               LogManager.getLogger(S.d("GbF0Xb6LmxfKkw==", 1637984651))
                  .error(S.d("OwHdO0RdpGjnB60mxybqqHDhBPQn2ia4W8lBMYfxoY8g/O1E", -233769008), new Object[]{var2.name, var4});
            }
         }
      }
   }

   public static void beforeRenderLiving(Object var0) {
      if (var0 instanceof C_74425583) {
         for (Mod var2 : ALL) {
            if (var2.on()) {
               try {
                  var2.beforeRenderLiving((C_74425583)var0);
               } catch (RuntimeException var4) {
                  LogManager.getLogger(S.d("GUSE2hnBn0YHkg==", -1786782819))
                     .error(S.d("+8z7sdJXz0m3RDlVq1qd3cd5oKKIaSdiFKQHDLvHirQqeQ==", 1236580127), new Object[]{var2.name, var4});
               }
            }
         }
      }
   }

   public static void afterRenderLiving(Object var0) {
      if (var0 instanceof C_74425583) {
         for (Mod var2 : ALL) {
            try {
               var2.afterRenderLiving((C_74425583)var0);
            } catch (RuntimeException var4) {
               LogManager.getLogger(S.d("vGlCtx/ziQhBmQ==", -128779392))
                  .error(S.d("3tQx+5Dwln9fOcoKaFQo9hzKLMLSzLhnZElIYEFnP38w2vOLc+WDDTiqPMeMIA==", 504319654), new Object[]{var2.name, var4});
            }
         }
      }
   }

   public static boolean hidesName(Object var0) {
      if (Recovered_3z.drawingSilhouette()) {
         return true;
      }

      if (!(var0 instanceof C_74425583)) {
         return false;
      }

      for (Mod var2 : ALL) {
         if (var2.on() && var2.hidesName((C_74425583)var0)) {
            return true;
         }
      }

      return false;
   }

   public static void beforeMove(Object var0) {
      Minecraft var1 = Minecraft.m_20213497();
      if (var0 == var1.f_28396371 && var1.f_28396371 != null) {
         for (Mod var3 : ALL) {
            if (var3.on()) {
               try {
                  var3.onPreMove(var1.f_28396371);
               } catch (RuntimeException var5) {
                  LogManager.getLogger(S.d("uki4NYhtOUzDag==", -1978307062))
                     .error(S.d("9WobhnV178FDN3zmFzGG1pAQmzWNQ6LbG8bEyNmcS9mdxEg9xGlJTaFd4ZPlkQ==", -2129326906), new Object[]{var3.name, var5});
               }
            }
         }
      }
   }

   public static void afterMove(Object var0) {
      Minecraft var1 = Minecraft.m_20213497();
      if (var0 == var1.f_28396371 && var1.f_28396371 != null) {
         for (Mod var3 : ALL) {
            try {
               var3.onPostMove(var1.f_28396371);
            } catch (RuntimeException var5) {
               LogManager.getLogger(S.d("OteVUwOgB9MtTQ==", 938418069))
                  .error(S.d("blvCnduZtRzE/s8AaAXQw5qUzCtmubFrC2Q8FZYQGD76UOv6m0ip5E/vxpo=", 829575231), new Object[]{var3.name, var5});
            }
         }
      }
   }

   public static void sendDirect(C_03562565<?> var0) {
      Minecraft var1 = Minecraft.m_20213497();
      if (var1.m_55181026() != null) {
         var1.m_55181026().m_35397109().m_48086380(var0);
      }
   }
}
