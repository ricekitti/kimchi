package com.snowy.module;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.util.StartProgress;
import com.snowy.z.Recovered_11;
import com.snowy.z.Recovered_19;
import com.snowy.z.Recovered_1e;
import com.snowy.z.Recovered_1l;
import com.snowy.z.Recovered_1m;
import com.snowy.z.Recovered_1o;
import com.snowy.z.Recovered_1t;
import com.snowy.z.Recovered_1v;
import com.snowy.z.Recovered_2;
import com.snowy.z.Recovered_24;
import com.snowy.z.Recovered_28;
import com.snowy.z.Recovered_2b;
import com.snowy.z.Recovered_2m;
import com.snowy.z.Recovered_2z;
import com.snowy.z.Recovered_30;
import com.snowy.z.Recovered_38;
import com.snowy.z.Recovered_3b;
import com.snowy.z.Recovered_3c;
import com.snowy.z.Recovered_3h;
import com.snowy.z.Recovered_3m;
import com.snowy.z.Recovered_3n;
import com.snowy.z.Recovered_3r;
import com.snowy.z.Recovered_3z;
import com.snowy.z.Recovered_40;
import com.snowy.z.Recovered_43;
import com.snowy.z.Recovered_7;
import com.snowy.z.e;
import com.snowy.z.k;
import com.snowy.z.m;
import com.snowy.z.v;
import com.snowy.z.y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.network.Packet;
import net.minecraft.util.MovementInput;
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
         add(new m(var0));
         add(new Recovered_38(var0));
         add(new Recovered_3n(var0));
         add(new Recovered_3b(var0));
         add(new Recovered_2m(var0));
         add(new Recovered_43(var0));
         add(new Recovered_3z(var0));
         add(new Recovered_7(var0));
         add(new Recovered_1o(var0));
         add(new Recovered_3m(var0));
         add(new Recovered_1m(var0));
         add(new Recovered_11(var0));
         add(new Recovered_1t(var0));
         add(new k(var0));
         add(new Recovered_1v(var0));
         add(new Recovered_30(var0));
         add(new Recovered_2b(var0));
         add(new Recovered_1e(var0));
         add(new e(var0));
         add(new Recovered_3h(var0));
         add(new v(var0));
         add(new Recovered_1l(var0));
         add(new Recovered_24(var0));
         add(new Recovered_3c(var0));
         add(new Recovered_2(var0));
         add(new Recovered_3r(var0));
         add(new Recovered_19(var0));
         add(new y(var0));
         add(new Recovered_2z(var0));
         add(new Recovered_28(var0));
      }
   }

   public static <T extends Mod> T add(T var0) {
      ALL.add(var0);
      StartProgress.step(55 + Math.min(20, ALL.size() * 20 / 29), S.d("z7Lb5zFmRnxsDDwu10e1HLykFLmgsa30JJKaR6Cv", -12657439));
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

   public static boolean onSend(Packet<?> var0) {
      for (Mod var2 : ALL) {
         if (var2.on() && var2.send(var0)) {
            return true;
         }
      }

      return false;
   }

   public static boolean holdsAttackClick() {
      Minecraft var0 = Minecraft.func_71410_x();
      if (var0.field_71439_g == null) {
         return false;
      }

      for (Mod var2 : ALL) {
         if (var2.on()) {
            try {
               if (var2.onAttackClick(var0)) {
                  return true;
               }
            } catch (RuntimeException var4) {
               LogManager.getLogger(S.d("5q96UvAhpAG0RMDL", -479721867))
                  .error(S.d("Im5uQ+edx/ZvCEaoMddtoaOkGP82nJnPXldyON5wj6w090fwEe4fUA==", -1477335612), new Object[]{var2.name, var4});
            }
         }
      }

      return false;
   }

   public static boolean holdsUseClick() {
      Minecraft var0 = Minecraft.func_71410_x();
      if (var0.field_71439_g == null) {
         return false;
      }

      for (Mod var2 : ALL) {
         if (var2.on()) {
            try {
               if (var2.onUseClick(var0)) {
                  return true;
               }
            } catch (RuntimeException var4) {
               LogManager.getLogger(S.d("bYrtU36ypwzxLAdt", -204279811))
                  .error(S.d("/o6QtLlYTYawcGQ3kTJwomOUWjUH+j7S7tkTpKuL50oWIlTtcKAUlbFZfWSDWyLTNk5X2A==", -611235482), new Object[]{var2.name, var4});
            }
         }
      }

      return false;
   }

   public static void adjustInput(MovementInput var0) {
      for (Mod var2 : ALL) {
         if (var2.on()) {
            try {
               var2.onInput(var0);
            } catch (RuntimeException var4) {
               LogManager.getLogger(S.d("RPEB/zF72skWZIy4", 1220048172))
                  .error(S.d("5bhSoHUurujCJEUW07P1QS7TxpKX1uls9wuf5M74nWVfUF+k", -1996380473), new Object[]{var2.name, var4});
            }
         }
      }
   }

   public static void beforeRenderLiving(Object var0) {
      if (var0 instanceof EntityLivingBase) {
         for (Mod var2 : ALL) {
            if (var2.on()) {
               try {
                  var2.beforeRenderLiving((EntityLivingBase)var0);
               } catch (RuntimeException var4) {
                  LogManager.getLogger(S.d("SN1KtuymfHBWIBDJ", -1707918615))
                     .error(S.d("JGlYVCQm2o95k9nNMDLaNveQslE1DAmT8UenEEXpN+l9Qw==", 1260402656), new Object[]{var2.name, var4});
               }
            }
         }
      }
   }

   public static void afterRenderLiving(Object var0) {
      if (var0 instanceof EntityLivingBase) {
         for (Mod var2 : ALL) {
            try {
               var2.afterRenderLiving((EntityLivingBase)var0);
            } catch (RuntimeException var4) {
               LogManager.getLogger(S.d("UUikH8CgLlAylOE0", 1352141735))
                  .error(S.d("4asmwlHb8O98a0axMueCX5SHbgVo1hlUWxPPIcd+4MDWaJPvmtgimpcNWYqG/Q==", -142989586), new Object[]{var2.name, var4});
            }
         }
      }
   }

   public static boolean hidesName(Object var0) {
      if (Recovered_40.drawingSilhouette()) {
         return true;
      }

      if (!(var0 instanceof EntityLivingBase)) {
         return false;
      }

      for (Mod var2 : ALL) {
         if (var2.on() && var2.hidesName((EntityLivingBase)var0)) {
            return true;
         }
      }

      return false;
   }

   public static void beforeMove(Object var0) {
      Minecraft var1 = Minecraft.func_71410_x();
      if (var0 == var1.field_71439_g && var1.field_71439_g != null) {
         for (Mod var3 : ALL) {
            if (var3.on()) {
               try {
                  var3.onPreMove(var1.field_71439_g);
               } catch (RuntimeException var5) {
                  LogManager.getLogger(S.d("gVkCMhjimlYcNfNn", -210753739))
                     .error(S.d("8HGp0LWQLBXbrpJCvYnTvVBuAhPdIo/tNxixeEV99BC4vDNBOvOZ+zFhpZ4wQw==", -714337401), new Object[]{var3.name, var5});
               }
            }
         }
      }
   }

   public static void afterMove(Object var0) {
      Minecraft var1 = Minecraft.func_71410_x();
      if (var0 == var1.field_71439_g && var1.field_71439_g != null) {
         for (Mod var3 : ALL) {
            try {
               var3.onPostMove(var1.field_71439_g);
            } catch (RuntimeException var5) {
               LogManager.getLogger(S.d("fhEtbngWsHc1WSda", -1666318049))
                  .error(S.d("LActaQwDj5KPM+HQWXg/POjYLkFrSo2i92kU7/SqAQaff4acuasoLxL1Sfs=", 1222167334), new Object[]{var3.name, var5});
            }
         }
      }
   }

   public static void sendDirect(Packet<?> var0) {
      Minecraft var1 = Minecraft.func_71410_x();
      if (var1.func_147114_u() != null) {
         var1.func_147114_u().func_147298_b().func_179290_a(var0);
      }
   }
}
