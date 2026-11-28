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
import net.minecraft.unmapped.C_87604186;
import net.minecraft.unmapped.C_97147141;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class v {
   public static final String CAT = S.d("UBhUM4/MaaPQamli87KST7FneFP7zF/S", -2107799041);
   static final Logger LOG = LogManager.getLogger(S.d("HIrRQRXrs6WmntVqpmE6ga+1LBdgW1IaQx7ooYQrySJDBYASxDA=", -1146440542));
   private static final String NAME = S.d("gWOWHYxo4urt+4AiZeDQkMqj187pfEcZN4c=", 1378003086);
   private static final long MIN_BACKOFF = 2000L;
   private static final long MAX_BACKOFF = 300000L;
   private static final long RECHECK_MS = 600000L;
   private static v instance;
   private final Property enabled;
   private final Property showLunarPlayers;
   private final Property debug;
   private final Map<UUID, Integer> onLunar = new ConcurrentHashMap<>();
   private final Map<UUID, Long> asked = new ConcurrentHashMap<>();
   private volatile int ownColour = -1;
   private volatile Recovered_2v session;
   private volatile UUID connectedAs;
   private Thread worker;
   private int ticks;
   private boolean announced;

   public v(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("I7GhBVZH0X0KzAJRQFvvTmltQxAUoBv7", 1063699407),
         S.d("ovtxtxPOlJk0sgRX7Jo=", -1204832475),
         false,
         S.d("r1AdhrKnx1/imfp6gsm7MfZk22tEGPQvJFUa1sE9o6NLhZvVIbgcoTjPv5NzcxwAdyTMp8KUJjr/PWDtG1brktOY", -307435688)
      );
      this.showLunarPlayers = var1.get(
         S.d("7XmDcJSpo+ICzJPqrxFmJF7Fzx1BDJKK", -1180197570),
         S.d("ZffXDwW/R4Am6c1zGdfirGRxaB4K8KGq/QcgKriPGOeUhYeX", -2106435689),
         true,
         S.d("wfpurccXkunEFlndQEjraK0vAwfDiEqU2S53gmvS3iu01f3Xq8lHueH6av7+W0mEFpN8j94OYdWgtMo74BcVusADMgk=", 2024285724)
      );
      var1.getCategory(S.d("gW+HIWR4JVvK5YXNZLY8cq7MhFd7NQYt", 164550403)).remove(S.d("9O19fOw6VpklxA==", 261248167));
      this.debug = Property.alwaysOff(S.d("5iFNs832XfrwIw==", -1253196570));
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
               v.this.connectLoop();
            }
         }, S.d("3d9JWi/YIT6gQy44jwOhBfDjzbhQQB+V/nPpuBQ1lh/o/dcGiCrhlg==", 1342877491));
         this.worker.setDaemon(true);
         this.worker.start();
      }
   }

   private void connectLoop() {
      f.load();
      long var1 = 2000L;

      while (this.enabled.getBoolean()) {
         long var3 = System.currentTimeMillis();
         final C_87604186 var5 = Minecraft.m_20213497().m_69521290();

         try {
            Recovered_2v var6 = new Recovered_2v(
               var5,
               new Recovered_2v.Answers() {
                  @Override
                  public void connected() {
                     v.LOG.info(S.d("WvwWi8pRRT/apMWDSgadPE/ydONC39Q2HWJQh571930Q3gaIFrsa5xzcNqPZ4OBO", 1076623096), new Object[]{var5.m_46001946()});
                     if (!v.this.announced) {
                        v.this.announced = true;
                        v.say(
                           S.d(
                              "oA+JJdraQqlIQ9uYxnXiF/7atb0kDN8gwjka48K/dkt+1+aatQ66SIDYa4uCicYCHI9ueGWZcL2Rheutq8mzQNPRfN+ceX/NokaPO0G6+fH2il9IT2D56oK7I4VX9K7vyPPrUKQtFgWcv+ajPL5xq4KgWp2SPwQWKafT5fYx31toTUZ4",
                              -26390141
                           )
                        );
                     }
                  }

                  @Override
                  public void ownLogo(int var1) {
                     v.this.ownColour = var1;
                  }

                  @Override
                  public void lunarPlayer(UUID var1, int var2) {
                     v.this.onLunar.put(var1, var2);
                  }
               }
            );
            this.onLunar.clear();
            this.asked.clear();
            this.ownColour = -1;
            this.session = var6;
            this.connectedAs = var5.m_57854410().getId();
            var6.run();
            LOG.info(S.d("UZ9FxwHl8uPXY4kmoscXIsrL2jSiP7qUFdrlVHEinBjA/brn67hR+xo9WSxNSA==", 1663835192));
            if (this.enabled.getBoolean() && this.debug.getBoolean()) {
               say(S.d("TSk+ET49OZnoJpkbeVXCaPcKR1smhAF8CMWl9CjhTKv28dnPgmL/QAJ2rMhN8pFAjnGyYF2x2ahiLTGOrTl6bZHnDb8DpCJoIFppL53Disg=", 306460273));
            }
         } catch (Exception var12) {
            LOG.warn(S.d("boiDdAT9SthCvk+hGo4GlxYcUHt++EF4w6D3hLUhgw9BJrBFbGc0b9Jrj+RSOFMep6lyluKSbYUfHG80", 1421308319), new Object[]{var12.toString()});
            if (this.debug.getBoolean()) {
               say(S.d("OrjuWzjqkvTp/zbV75P+SBK5ag1mepuNPXQRPN9UKQSPugbe+GYPnue4haHkaOoobLofzOZj1BF7Zztz5GoFXg==", 126965774) + var12);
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
         Recovered_2v var2 = this.session;
         if (!this.enabled.getBoolean()) {
            this.announced = false;
            if (var2 != null) {
               var2.close();
            }
         } else {
            this.startWorker();
            if (var2 != null) {
               Minecraft var3 = Minecraft.m_20213497();
               UUID var4 = this.connectedAs;
               UUID var5 = null;

               try {
                  var5 = var3.m_69521290().m_57854410().getId();
               } catch (RuntimeException var14) {
               }

               if (var4 != null && !var4.equals(var5)) {
                  var2.close();
               } else if (++this.ticks % 20 == 0 && var2.isReady() && var3.m_55181026() != null) {
                  long var6 = System.currentTimeMillis();
                  ArrayList var8 = new ArrayList();

                  for (C_97147141 var10 : var3.m_55181026().m_14477822()) {
                     GameProfile var11 = var10.m_15269411();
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

   public static String decorate(C_97147141 var0, String var1) {
      v var2 = instance;
      if (var2 != null && var1 != null && var0 != null && var0.m_15269411() != null && var2.enabled.getBoolean() && var2.showLunarPlayers.getBoolean()) {
         UUID var3 = var0.m_15269411().getId();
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
      Minecraft.m_20213497().m_78135006(new Runnable() {
         @Override
         public void run() {
            Conditions.message(S.d("nbPhdVm5jHLQUpGXoyf+xAvLyShkXKl+e0w=", -396053333), var0);
         }
      });
   }
}
