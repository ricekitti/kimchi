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

public final class Recovered_2p {
   public static final String CAT = S.d("CtYpmS+4nIJn95w4MY8xZbiiCxvY71Fj", -1370250900);
   static final Logger LOG = LogManager.getLogger(S.d("DOK5gtN+mPfBsNy++KGM+IN//EAshythgIC85Fhq/mjnrvqHklg=", -1317578230));
   private static final String NAME = S.d("xJoov9T4dR08JhAM7MZt7qIC8zQxZwvKllQ=", -442922994);
   private static final long MIN_BACKOFF = 2000L;
   private static final long MAX_BACKOFF = 300000L;
   private static final long RECHECK_MS = 600000L;
   private static Recovered_2p instance;
   private final Property enabled;
   private final Property showLunarPlayers;
   private final Property debug;
   private final Map<UUID, Integer> onLunar = new ConcurrentHashMap<>();
   private final Map<UUID, Long> asked = new ConcurrentHashMap<>();
   private volatile int ownColour = -1;
   private volatile Recovered_2o session;
   private volatile UUID connectedAs;
   private Thread worker;
   private int ticks;
   private boolean announced;

   public Recovered_2p(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("K/gqAsXOXzSjB3i+k9m2bj/LSKk2z4UH", -865285625),
         S.d("ojZRmEs7snm7REBCVgE=", -304408795),
         false,
         S.d("qQP0GSXEnh731wJhhyv+MHM7bI/dnnsmbZ2xcnzPeOxLKHWeQRzponItacY0TIuJUzlK28wPYNJ6li9pqxcIfp7n", 1210421479)
      );
      this.showLunarPlayers = var1.get(
         S.d("OD14PLImyv1xDsu8Uzoh5jrpEnN8VmXo", -168055809),
         S.d("5l/q6rawSMhbqE7HPTSx2lgRaLcUKeBg6Or5B8ByfcF5T2Ot", -2120688534),
         true,
         S.d("tHUXDmEBa+2dzYaRFgyuYWctQh4YSr78pZRXbNDoF+kbgxmGgeUhSjjYMgc4NLEk/E2+QTEnVP0nGHgwFdvJORGaYtQ=", -511053822)
      );
      var1.getCategory(S.d("CdCIQdthTE4ZqjBCAK7A6RBXYMNqT5YC", -1135750722)).remove(S.d("0ILv3mt8OFFsXg==", -196084054));
      this.debug = Property.alwaysOff(S.d("xd2skZrOvIM6ug==", -1692188637));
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
               Recovered_2p.this.connectLoop();
            }
         }, S.d("Bml15ud5bWGl5Ssrrv319+c9NuvtlN1/L/V38Yeo/1zFajfUDVj1Xw==", 452781216));
         this.worker.setDaemon(true);
         this.worker.start();
      }
   }

   private void connectLoop() {
      Recovered_2l.load();
      long var1 = 2000L;

      while (this.enabled.getBoolean()) {
         long var3 = System.currentTimeMillis();
         final Session var5 = Minecraft.getMinecraft().getSession();

         try {
            Recovered_2o var6 = new Recovered_2o(
               var5,
               new Recovered_2o.Answers() {
                  @Override
                  public void connected() {
                     Recovered_2p.LOG
                        .info(S.d("pAb1keAbZWcuXAlAzZiGwaPjK9JRwAWHvmiqF1zozMgfCrxf01Pq3i+HRKdVwwZB", 1712556042), new Object[]{var5.getUsername()});
                     if (!Recovered_2p.this.announced) {
                        Recovered_2p.this.announced = true;
                        Recovered_2p.say(
                           S.d(
                              "/+wengtPtQuLRA0KyRbqXXUBaP0at+lGCGmhoxpSrrF+Md+QDnDSjmMABZljFEKencN8/ECEzl4W+cwexBvJNBI3RGnlIYyuxXYYy60xhQA8Ca85NKBaKz19CWE+njIZ4E/zlbi3MlYHqEzB8LJwRncr6ne4Q2YDBSSsxp4rioQrAb5m",
                              1860629694
                           )
                        );
                     }
                  }

                  @Override
                  public void ownLogo(int var1) {
                     Recovered_2p.this.ownColour = var1;
                  }

                  @Override
                  public void lunarPlayer(UUID var1, int var2) {
                     Recovered_2p.this.onLunar.put(var1, var2);
                  }
               }
            );
            this.onLunar.clear();
            this.asked.clear();
            this.ownColour = -1;
            this.session = var6;
            this.connectedAs = var5.getProfile().getId();
            var6.run();
            LOG.info(S.d("NdofAV+xVNGvuZ8uNfdyu/VEkQQg5zsg07M+U+v8Bc4kjXG4mQMyI1/yArSiwQ==", -837236582));
            if (this.enabled.getBoolean() && this.debug.getBoolean()) {
               say(S.d("zwwv89gDc+PDmMf2uBmJFDZy4XqIjz9/XssyOBc+PofLulekpzelNLfWkoLtGfhgrJxruZ1IQN42v48zatIhCplWPL2YT/rpCGrOvYA3HeE=", 289659948));
            }
         } catch (Exception var12) {
            LOG.warn(S.d("jiEUSoNtSVmdD/Bhvfqd4Zgow2S6Yp6Wmx9yNf8ZHwPRVAj7r5T0AjzeSieV3If1+v9uPIsGM3ISQZKq", -1083625465), new Object[]{var12.toString()});
            if (this.debug.getBoolean()) {
               say(S.d("qjC03YrHgBzKckTgzb5e6NjO8HRQ3fA6qYTQ34GfIV4c/KoCu/aKVfG7IXMoD3G9muXFtRLEAg64dQqAXTT7cg==", -870021106) + var12);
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
         Recovered_2o var2 = this.session;
         if (!this.enabled.getBoolean()) {
            this.announced = false;
            if (var2 != null) {
               var2.close();
            }
         } else {
            this.startWorker();
            if (var2 != null) {
               Minecraft var3 = Minecraft.getMinecraft();
               UUID var4 = this.connectedAs;
               UUID var5 = null;

               try {
                  var5 = var3.getSession().getProfile().getId();
               } catch (RuntimeException var14) {
               }

               if (var4 != null && !var4.equals(var5)) {
                  var2.close();
               } else if (++this.ticks % 20 == 0 && var2.isReady() && var3.getNetHandler() != null) {
                  long var6 = System.currentTimeMillis();
                  ArrayList var8 = new ArrayList();

                  for (NetworkPlayerInfo var10 : var3.getNetHandler().getPlayerInfoMap()) {
                     GameProfile var11 = var10.getGameProfile();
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
      Recovered_2p var2 = instance;
      if (var2 != null && var1 != null && var0 != null && var0.getGameProfile() != null && var2.enabled.getBoolean() && var2.showLunarPlayers.getBoolean()) {
         UUID var3 = var0.getGameProfile().getId();
         Integer var4 = var3 == null ? null : var2.onLunar.get(var3);
         if (var4 == null && var2.session != null && var2.session.isReady() && var3 != null && var3.equals(var2.connectedAs)) {
            var4 = var2.ownColour >= 0 ? var2.ownColour : 16777215;
         }

         return var4 == null ? var1 : Recovered_2m.mark(var1, var4);
      } else {
         return var1;
      }
   }

   public static void tabBegin() {
      Recovered_2m.beginFrame();
   }

   public static void tabText(String var0, float var1, float var2) {
      Recovered_2m.drawn(var0, var1, var2);
   }

   public static void tabEnd() {
      Recovered_2m.drawPending();
   }

   private static void say(final String var0) {
      Minecraft.getMinecraft().addScheduledTask(new Runnable() {
         @Override
         public void run() {
            Conditions.message(S.d("RmbfIP0fVZsVMkKYRaWzFWMTiP4wVC7ZeXw=", 1460479020), var0);
         }
      });
   }
}
