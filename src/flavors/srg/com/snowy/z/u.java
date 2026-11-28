package com.snowy.z;

import com.mojang.authlib.GameProfile;
import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.util.Conditions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.util.Session;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class u {
   public static final String CAT = S.d("kvcXFuBuZakaMxHw1Un0SKK7/dbf2rxv", -1541086735);
   static final Logger LOG = LogManager.getLogger(S.d("woOKPPBYItto9dVMAkQTDhQjXQ0eOipbq+3K2Y91uSVGBfEz18M=", -1422377774));
   private static final String NAME = S.d("zZR2flCfnHSHPEgSKZIP4DQknqmwqOKYBNw=", -1444679555);
   private static final long MIN_BACKOFF = 2000L;
   private static final long MAX_BACKOFF = 300000L;
   private static final long RECHECK_MS = 600000L;
   private static u instance;
   private final Property enabled;
   private final Property showLunarPlayers;
   private final Property debug;
   private final Map<UUID, Integer> onLunar = new ConcurrentHashMap<>();
   private final Map<UUID, Long> asked = new ConcurrentHashMap<>();
   private volatile int ownColour = -1;
   private volatile Recovered_2y session;
   private volatile UUID connectedAs;
   private Thread worker;
   private int ticks;
   private boolean announced;

   public u(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("wVIraDxpOKLH7fERete+s4WcRXUdPyYM", -2123874695),
         S.d("EJu54iWPzeGBtKJh+bI=", -266043247),
         false,
         S.d("0dudz3OOmmVIlAWbl7eX1na9LeoPuhINaDLsfFwnXifYKJSa9tOKA4SzGPP8yh3kfzCYd3t/ZJ3opuD1OpOnVr8J", -539543616)
      );
      this.showLunarPlayers = var1.get(
         S.d("fXuKVH9/2dAg4U+buOI2LFWasaLS41re", 1914894222),
         S.d("ugNSXSvXe0rmibVF3mITv9yHwt13F/I3g5xDo8ENodZ1iPIr", 1498178961),
         true,
         S.d("Lq6D56CKDKwbiAAPOIPOjr31nM+BG8ghW4JrRVXga6g6465cVonUwCTUiztpOHU1QzjjgZ9IAOcdhxubPnC4d0H/AYU=", 960903433)
      );
      var1.getCategory(S.d("fkKdxOP0DP5ui/Mi62R3WD1Gk6BXtIiB", -1392291517)).remove(S.d("wALsFS7R0sViRQ==", 445682416));
      this.debug = Property.alwaysOff(S.d("9rOZCyw+2hlFCQ==", 716682557));
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property showLunarPlayersProp() {
      return this.showLunarPlayers;
   }

   public Property debugProp() {
      return this.debug;
   }

   private synchronized void startWorker() {
      if (this.worker == null || !this.worker.isAlive()) {
         this.worker = new Thread(new Runnable() {
            @Override
            public void run() {
               u.this.connectLoop();
            }
         }, S.d("8BJp7QUyZWK19QT+n0WISgeFmeEsxfkljj/OXyTfFq5FeQbRmn8ErA==", 303005123));
         this.worker.setDaemon(true);
         this.worker.start();
      }
   }

   private void connectLoop() {
      d.load();
      long var1 = 2000L;

      while (this.enabled.getBoolean()) {
         long var3 = System.currentTimeMillis();
         final Session var5 = Minecraft.func_71410_x().func_110432_I();

         try {
            Recovered_2y var6 = new Recovered_2y(
               var5,
               new Recovered_2y.Answers() {
                  @Override
                  public void connected() {
                     u.LOG.info(S.d("YaKh9Y6bwxvYp9GAHKeSIAH/3g6J5bdKDEjn8CCJyb04HM2onwPz7qmqn+NRJOh4", -1682609735), new Object[]{var5.func_111285_a()});
                     if (!u.this.announced) {
                        u.this.announced = true;
                        u.say(
                           S.d(
                              "1HWz3UjecwIfYDGjbongP+PJU+/JuyCzW6lZcm0msM8eq01Y2oLa9i1f34fR50OzI5+CjE8VX4fIxmbfxwYGc/eS0sDRJceOBXyGtLMED3gx7Qt6mAsYCvuFojyaInRCfiZd9caQ1LMjbsoNVy7YlOs2kB1o0EyjQsHveeWySdJWNgSM",
                              -1141558479
                           )
                        );
                     }
                  }

                  @Override
                  public void ownLogo(int var1) {
                     u.this.ownColour = var1;
                  }

                  @Override
                  public void lunarPlayer(UUID var1, int var2) {
                     u.this.onLunar.put(var1, var2);
                  }
               }
            );
            this.onLunar.clear();
            this.asked.clear();
            this.ownColour = -1;
            this.session = var6;
            this.connectedAs = var5.func_148256_e().getId();
            var6.run();
            LOG.info(S.d("FVKCPDSLkpIqhmEz2jU42TYnX6PA2H1lDn4bF+KdgzbsSMJ8VsqhGYoFOWrkrQ==", 682981070));
            if (this.enabled.getBoolean() && this.debug.getBoolean()) {
               say(S.d("EVKPYCsjJb5RmopBHYttL08fMxfTDYC+chMfV4Cdj8MG0brNcKo16kwGbuRPOgNSlelNMfcWmdAOZi4a84ny6bwXWiuvlyEvIcxAi5mFF14=", 260178935));
            }
         } catch (Exception var12) {
            LOG.warn(S.d("H5db42i931jUEY+t2tzLq3A37VjMxftFl6NICw3QRgJITGYrB+2N8iCadTFsiqOACguQ4myWfVlfbGMQ", -968580946), new Object[]{var12.toString()});
            if (this.debug.getBoolean()) {
               say(S.d("/KuA261aYsckfFIlPqLwl5B/zbCkQTGYZP14t+9s5yb12aOqFW7UztyFTIwv8ffqBFAqK4/TlWvJ+19/Kf+Slw==", 412043100) + var12);
            }
         } finally {
            this.session = null;
            this.connectedAs = null;
         }

         if (!this.enabled.getBoolean()) {
            break;
         }

         var1 = System.currentTimeMillis() - var3 > 60000L ? 2000L : Math.min(var1 * 2L, 300000L);

         try {
            Thread.sleep(var1);
         } catch (InterruptedException var11) {
            return;
         }
      }

      this.onLunar.clear();
      this.asked.clear();
      this.ownColour = -1;
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END) {
         Recovered_2y var2 = this.session;
         if (!this.enabled.getBoolean()) {
            this.announced = false;
            if (var2 != null) {
               var2.close();
            }
         } else {
            this.startWorker();
            if (var2 != null) {
               Minecraft var3 = Minecraft.func_71410_x();
               UUID var4 = this.connectedAs;
               UUID var5 = null;

               try {
                  var5 = var3.func_110432_I().func_148256_e().getId();
               } catch (RuntimeException var14) {
               }

               if (var4 != null && !var4.equals(var5)) {
                  var2.close();
               } else if (++this.ticks % 20 == 0 && var2.isReady() && var3.func_147114_u() != null) {
                  long var6 = System.currentTimeMillis();
                  ArrayList var8 = new ArrayList();

                  for (NetworkPlayerInfo var10 : var3.func_147114_u().func_175106_d()) {
                     GameProfile var11 = var10.func_178845_a();
                     UUID var12 = var11 == null ? null : var11.getId();
                     if (var12 != null && var12.version() == 4) {
                        Long var13 = this.asked.get(var12);
                        if (var13 == null || var6 - var13 > 600000L) {
                           this.asked.put(var12, var6);
                           var8.add(var12);
                        }
                     }
                  }

                  if (!var8.isEmpty()) {
                     var2.askLogos(var8);
                  }

                  if (this.asked.size() > 600) {
                     Iterator var15 = this.asked.entrySet().iterator();

                     while (var15.hasNext()) {
                        Entry var16 = (Entry)var15.next();
                        if (var6 - (Long)var16.getValue() > 600000L) {
                           var15.remove();
                           this.onLunar.remove(var16.getKey());
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public static String decorate(NetworkPlayerInfo var0, String var1) {
      u var2 = instance;
      if (var2 != null && var1 != null && var0 != null && var0.func_178845_a() != null && var2.enabled.getBoolean() && var2.showLunarPlayers.getBoolean()) {
         UUID var3 = var0.func_178845_a().getId();
         Integer var4 = var3 == null ? null : var2.onLunar.get(var3);
         if (var4 == null && var2.session != null && var2.session.isReady() && var3 != null && var3.equals(var2.connectedAs)) {
            var4 = var2.ownColour >= 0 ? var2.ownColour : 16777215;
         }

         return var4 == null ? var1 : Recovered_16.mark(var1, var4);
      } else {
         return var1;
      }
   }

   public static void tabBegin() {
      Recovered_16.beginFrame();
   }

   public static void tabText(String var0, float var1, float var2) {
      Recovered_16.drawn(var0, var1, var2);
   }

   public static void tabEnd() {
      Recovered_16.drawPending();
   }

   private static void say(final String var0) {
      Minecraft.func_71410_x().func_152344_a(new Runnable() {
         @Override
         public void run() {
            Conditions.message(S.d("t1oHeYkcu20HEYCRSIscKCSqv4ETD3h8CQ4=", 1984345977), var0);
         }
      });
   }
}
