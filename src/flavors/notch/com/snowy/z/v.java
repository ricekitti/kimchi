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
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class v {
   public static final String CAT = S.d("JjIb9nGAIi3/Y/cRJdXs+hzgWbQlzdWn", -422355076);
   static final Logger LOG = LogManager.getLogger(S.d("wItgoNDOje0mz/vuFRdURgG87Q/4lAAopFfS52PYbgCjR4zTUcM=", -1318569263));
   private static final String NAME = S.d("0h0tZs8Nbphgh/tcpSoBD8KMQlTEKmTMuOE=", 1626771579);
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
         S.d("dgOANZeJtqr08YTV/VW2XpBr91V2SZ4y", -722132908),
         S.d("VhplCFvdfh8YnbVGceg=", -1822201472),
         false,
         S.d("evsCoCTFJNe60PQd0rYTiluPP14whCAPZXfEszM5vf+NplBsdlYCRonVqqDvZNX2ldI8HNcjFSs+e1sbyqZrk09P", 1861676429)
      );
      this.showLunarPlayers = var1.get(
         S.d("/nCDJy7H0Krb6ODUxh72pfSzXCjxP/K5", 1040905391),
         S.d("jNK7FUGEfF/p46m2/6FnFGxCh5gwJi8LnwGddXwuVrynhKQW", -1827507778),
         true,
         S.d("62aJm0QtvQK9yy8wY+LYrRJtwrgbeCBcsGWtrDkJgv30AovN70oUw7hSH1T8djLJrdTHsvTQUMwUwBp7BzF52s50xHc=", -1932793669)
      );
      var1.getCategory(S.d("mN91DHwY4uvy2VIBLADITAMpTHaoDQNf", 644955164)).remove(S.d("shcj8KlwlEv3Tw==", -1465974974));
      this.debug = Property.alwaysOff(S.d("e4bUyOxVB1dsgg==", -1721448367));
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
         }, S.d("BUAJPEaVIqwu2bXbXVAmwwufyMX7Fji27lvYmIhriEeoRawJh9bDCg==", 383541175));
         this.worker.setDaemon(true);
         this.worker.start();
      }
   }

   private void connectLoop() {
      e.load();
      long var1 = 2000L;

      while (this.enabled.getBoolean()) {
         long var3 = System.currentTimeMillis();
         final avm var5 = ave.A().L();

         try {
            Recovered_2v var6 = new Recovered_2v(
               var5,
               new Recovered_2v.Answers() {
                  @Override
                  public void connected() {
                     v.LOG.info(S.d("aGEWU+ZaD9rf3Ezh2md5el5o0PyA/zrAkLoRX9ty1fMRh3+6PUdrv8B0D8hywHYC", 560867182), new Object[]{var5.c()});
                     if (!v.this.announced) {
                        v.this.announced = true;
                        v.say(
                           S.d(
                              "fYw0XDbKs2iZv+M4NxsuxSsVe9F8MK1K44GG7E9oA/kCbh2EShCIWUBTOht7JZN0tMgdRRoT9Pi/2BzZ64AH9kNewuIk3jEQfBItI3ncSDbWnTY4ynGQL8cq425iP+TjS0s8gZBGRNnO5DJVQXjf1jCzykcizv61C6PNCdzmPyMAotlK",
                              757996985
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
            this.connectedAs = var5.e().getId();
            var6.run();
            LOG.info(S.d("7D6hJfKNET9oY5rpkqZcWpQBxbUyFBxJWO/oXLdQH8tFDLzokAWc/+6blwfHqg==", 1581952472));
            if (this.enabled.getBoolean() && this.debug.getBoolean()) {
               say(S.d("mcDmD2bQr1j0N3oD6DnCn7eRmWj5I0tSf7NZqhLRHapo9HnwkSJ2EYFgoBTKqilT5TE+DOsqrBRDtbKG2fb0pKT9PBnU/asOqXQ+lLLybhE=", -909885045));
            }
         } catch (Exception var12) {
            LOG.warn(S.d("RjaspTbavD1SCCj8qXL6hQhle49ON4FoygqKf0HvEiGulczOPv3FzSbkkO0IfakyGRj2AFlvGtJAcDhF", -1219915466), new Object[]{var12.toString()});
            if (this.debug.getBoolean()) {
               say(S.d("g6jvGLJS00EbLqsI02NHEJ1qkyNZRxkodmh4bmttgqe3aSB8RU5nBWpUgMgNrWBzC1YJDZuICwzPh6alnSp4Pg==", 1195026269) + var12);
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
               ave var3 = ave.A();
               UUID var4 = this.connectedAs;
               UUID var5 = null;

               try {
                  var5 = var3.L().e().getId();
               } catch (RuntimeException var14) {
               }

               if (var4 != null && !var4.equals(var5)) {
                  var2.close();
               } else if (++this.ticks % 20 == 0 && var2.isReady() && var3.u() != null) {
                  long var6 = System.currentTimeMillis();
                  ArrayList var8 = new ArrayList();

                  for (bdc var10 : var3.u().d()) {
                     GameProfile var11 = var10.a();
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

   public static String decorate(bdc var0, String var1) {
      v var2 = instance;
      if (var2 != null && var1 != null && var0 != null && var0.a() != null && var2.enabled.getBoolean() && var2.showLunarPlayers.getBoolean()) {
         UUID var3 = var0.a().getId();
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
      ave.A().a(new Runnable() {
         @Override
         public void run() {
            Conditions.message(S.d("FX1mgZNWsz7e81cyzureu0QmpkQ3JuC88JY=", -1413626374), var0);
         }
      });
   }
}
