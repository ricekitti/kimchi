package com.snowy.module;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.util.StartProgress;
import com.snowy.z.Recovered_11;
import com.snowy.z.Recovered_12;
import com.snowy.z.Recovered_16;
import com.snowy.z.Recovered_18;
import com.snowy.z.Recovered_1f;
import com.snowy.z.Recovered_1i;
import com.snowy.z.Recovered_1o;
import com.snowy.z.Recovered_1q;
import com.snowy.z.Recovered_1r;
import com.snowy.z.Recovered_1s;
import com.snowy.z.Recovered_1t;
import com.snowy.z.Recovered_1u;
import com.snowy.z.Recovered_1v;
import com.snowy.z.Recovered_1w;
import com.snowy.z.Recovered_1y;
import com.snowy.z.Recovered_22;
import com.snowy.z.Recovered_23;
import com.snowy.z.Recovered_25;
import com.snowy.z.Recovered_26;
import com.snowy.z.Recovered_2d;
import com.snowy.z.Recovered_2k;
import com.snowy.z.Recovered_3;
import com.snowy.z.Recovered_3w;
import com.snowy.z.Recovered_3y;
import com.snowy.z.e;
import com.snowy.z.k;
import com.snowy.z.q;
import com.snowy.z.w;
import com.snowy.z.x;
import com.snowy.z.y;
import com.snowy.z.z;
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
         add(new y(var0));
         add(new x(var0));
         add(new w(var0));
         add(new z(var0));
         add(new Recovered_18(var0));
         add(new Recovered_12(var0));
         add(new Recovered_16(var0));
         add(new Recovered_1f(var0));
         add(new Recovered_11(var0));
         add(new Recovered_1i(var0));
         add(new k(var0));
         add(new q(var0));
         add(new e(var0));
         add(new Recovered_3(var0));
         add(new Recovered_1q(var0));
         add(new Recovered_22(var0));
         add(new Recovered_1o(var0));
         add(new Recovered_1w(var0));
         add(new Recovered_1y(var0));
         add(new Recovered_23(var0));
         add(new Recovered_1u(var0));
         add(new Recovered_1v(var0));
         add(new Recovered_2k(var0));
         add(new Recovered_2d(var0));
         add(new Recovered_1t(var0));
         add(new Recovered_25(var0));
         add(new Recovered_3y(var0));
         add(new Recovered_3w(var0));
         add(new Recovered_1s(var0));
         add(new Recovered_26(var0));
      }
   }

   public static <T extends Mod> T add(T var0) {
      ALL.add(var0);
      StartProgress.step(55 + Math.min(20, ALL.size() * 20 / 29), S.d("CfSRupWXcsefhE3z+kmKus2/026KRGMswEreedQS", -276736965));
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
      Minecraft var0 = Minecraft.getMinecraft();
      if (var0.thePlayer == null) {
         return false;
      }

      for (Mod var2 : ALL) {
         if (var2.on()) {
            try {
               if (var2.onAttackClick(var0)) {
                  return true;
               }
            } catch (RuntimeException var4) {
               LogManager.getLogger(S.d("Ld/D/8AtWMFZ0w==", -856717618))
                  .error(S.d("pAqVOUyt8mElyBx8x3KKmZunijaD6hlIThSaS39vp53FuoSCEUP+vw==", -773473741), new Object[]{var2.name, var4});
            }
         }
      }

      return false;
   }

   public static boolean holdsUseClick() {
      Minecraft var0 = Minecraft.getMinecraft();
      if (var0.thePlayer == null) {
         return false;
      }

      for (Mod var2 : ALL) {
         if (var2.on()) {
            try {
               if (var2.onUseClick(var0)) {
                  return true;
               }
            } catch (RuntimeException var4) {
               LogManager.getLogger(S.d("fYiyZGqNTUyLAw==", -1958766077))
                  .error(S.d("dCXq37g9g+6jg5R/yqV4GmyKGzamMrO8MjAJ6paLgXDrFIZQhH+sailQvbkHg9fqxH4HxA==", 48136656), new Object[]{var2.name, var4});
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
               LogManager.getLogger(S.d("DV4d4Y7pMKLemg==", -522431622))
                  .error(S.d("wp2DekvHbEN2pO0WS46l6HyVL7i5XAft8LlsIoG/kr7QhyZa", 392642170), new Object[]{var2.name, var4});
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
                  LogManager.getLogger(S.d("u1r9cn1zQM4i+Q==", 219259614))
                     .error(S.d("yHH4GWTXlkfvsiqaEWDVoYxenI9qK9V64lEL/GRHLYeh1g==", -584970682), new Object[]{var2.name, var4});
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
               LogManager.getLogger(S.d("tiB5FUsdgnUncA==", -860061584))
                  .error(S.d("M6q6BrWs94x1GyYyGkwCJlumkqlOp6ZzkGxFNp33wU0kHMTuJDYb08ZKMSZ+RQ==", 1041392106), new Object[]{var2.name, var4});
            }
         }
      }
   }

   public static boolean hidesName(Object var0) {
      if (Recovered_1r.drawingSilhouette()) {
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
      Minecraft var1 = Minecraft.getMinecraft();
      if (var0 == var1.thePlayer && var1.thePlayer != null) {
         for (Mod var3 : ALL) {
            if (var3.on()) {
               try {
                  var3.onPreMove(var1.thePlayer);
               } catch (RuntimeException var5) {
                  LogManager.getLogger(S.d("tr2+3wQvt9xi6Q==", -774000305))
                     .error(S.d("U7eatA8MAtT05VfR/M1Co5RjOWP0Whm9XR4bXAsyJ5Y6Opd09+aCgk0iLa6OYw==", -216779310), new Object[]{var3.name, var5});
               }
            }
         }
      }
   }

   public static void afterMove(Object var0) {
      Minecraft var1 = Minecraft.getMinecraft();
      if (var0 == var1.thePlayer && var1.thePlayer != null) {
         for (Mod var3 : ALL) {
            try {
               var3.onPostMove(var1.thePlayer);
            } catch (RuntimeException var5) {
               LogManager.getLogger(S.d("mxBsTThEFiv06g==", -359454233))
                  .error(S.d("zh82T3dSF6MwmQP4zTo8gZfI4fTTlCcQKQT8euZGTX/fd16jtRxRSps2EFw=", 1927903406), new Object[]{var3.name, var5});
            }
         }
      }
   }

   public static void sendDirect(Packet<?> var0) {
      Minecraft var1 = Minecraft.getMinecraft();
      if (var1.getNetHandler() != null) {
         var1.getNetHandler().getNetworkManager().sendPacket(var0);
      }
   }
}
